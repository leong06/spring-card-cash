package hu.pte.mik.cashcard;

import org.springframework.data.annotation.Id;

// @ID tells Spring that this is the primary key of the entity
record CashCard(@Id Long id, Double amount) {
}
