package com.example.task8.t2;

import java.util.Arrays;
import java.util.stream.Stream;

public class TaxPayment {
    private String name;
    private Double tax;
    private static final double TAX_FOR_CHILD=1000;

    public static TaxPayment[] calculateTaxes(Employee[] employees) {
        return Arrays.stream(employees)
                .map(employee -> {
                    String name = employee.getName();
                    double salary = employee.getSalary();
                    int children = employee.getCountOfChildren();

                    double taxableSalary = salary - (TAX_FOR_CHILD * children);
                    if (taxableSalary < 0) taxableSalary = 0;

                    double taxRate;
                    if (taxableSalary > 10_000) {
                        taxRate = 0.23;
                    } else if (taxableSalary > 5_000) {
                        taxRate = 0.18;
                    } else {
                        taxRate = 0.13;
                    }

                    // Налог = налогооблагаемая база × ставка
                    double tax = taxableSalary * taxRate;
                    return new TaxPayment(name, tax);
                })
                .toArray(TaxPayment[]::new);
    }

    public TaxPayment(String name, double tax) {
        this.name = name;
        this.tax = tax;
    }

    @Override
    public String toString() {
        return "TaxPayment{" +
                "name='" + name + '\'' +
                ", tax=" + tax +
                '}';
    }
}
