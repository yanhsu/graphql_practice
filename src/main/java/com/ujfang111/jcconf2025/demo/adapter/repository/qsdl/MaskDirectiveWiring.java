package com.ujfang111.jcconf2025.demo.adapter.repository.qsdl;

import com.ujfang111.jcconf2025.demo.common.mask.MaskProcessor;
import com.ujfang111.jcconf2025.demo.common.mask.MaskType;
import graphql.schema.DataFetcher;
import graphql.schema.FieldCoordinates;
import graphql.schema.GraphQLFieldDefinition;
import graphql.schema.idl.SchemaDirectiveWiring;
import graphql.schema.idl.SchemaDirectiveWiringEnvironment;
import org.springframework.context.annotation.Configuration;

import java.util.*;

@Configuration
public class MaskDirectiveWiring implements SchemaDirectiveWiring {

    @Override
    public GraphQLFieldDefinition onField(SchemaDirectiveWiringEnvironment<GraphQLFieldDefinition> env) {
        GraphQLFieldDefinition field = env.getElement();

        var applied = field.getAppliedDirectives();
        MaskType strategy;

        if (!applied.isEmpty()) {
            var argStrategy = field.getAppliedDirectives("mask").getFirst().getArgument("strategy");
            if (argStrategy != null && argStrategy.getValue() != null) {
                strategy = safeMaskType(argStrategy.getValue().toString());
            } else {
                strategy = MaskType.NONE;
            }
        } else {
            strategy = MaskType.NONE;
        }

        DataFetcher<?> original = env.getFieldDataFetcher();
        DataFetcher<Object> masking = dfe -> {
            Object v = original.get(dfe);
            return maskValue(v, strategy);
        };

        var coords = FieldCoordinates.coordinates(env.getFieldsContainer(), field);
        env.getCodeRegistry().dataFetcher(coords, masking);
        return field;
    }

    private static MaskType safeMaskType(String name) {
        if (name == null) return MaskType.NONE;
        try {
            return MaskType.valueOf(name.trim().toUpperCase());
        } catch (IllegalArgumentException ex) {
            return MaskType.NONE;
        }
    }

    private static Object maskValue(Object v, MaskType strategy) {
        switch (v) {
            case null -> {
                return null;
            }

            case java.util.concurrent.CompletableFuture<?> f -> {
                return f.thenApply(x -> maskValue(x, strategy));
            }
            case String s -> {
                return MaskProcessor.process(s, strategy);
            }
            case Optional<?> opt -> {
                return opt.map(x -> maskValue(x, strategy));
            }
            default -> {
            }
        }

        if (v.getClass().isArray()) {
            int len = java.lang.reflect.Array.getLength(v);
            Object[] out = new Object[len];
            for (int i = 0; i < len; i++) {
                out[i] = maskValue(java.lang.reflect.Array.get(v, i), strategy);
            }
            return out;
        }
        if (v instanceof Collection<?> c) {
            return c.stream().map(x -> maskValue(x, strategy)).toList();
        }
        if (v instanceof Map<?, ?> m) {
            return m.entrySet().stream()
                    .collect(java.util.stream.Collectors.toMap(
                            Map.Entry::getKey,
                            e -> maskValue(e.getValue(), strategy)
                    ));
        }

        return v;
    }
}

