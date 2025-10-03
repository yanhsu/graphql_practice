package com.ujfang111.jcconf2025.demo.config.qdsl.support.graphql;

import com.ujfang111.jcconf2025.demo.config.qdsl.Operator;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record Criterion(@NotNull String field,@NotNull String value,@NotNull List<Operator> operations) {

}
