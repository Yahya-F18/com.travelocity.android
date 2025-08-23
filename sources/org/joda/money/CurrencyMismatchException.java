package org.joda.money;

/* loaded from: classes11.dex */
public class CurrencyMismatchException extends IllegalArgumentException {
    private static final long serialVersionUID = 1;
    private final CurrencyUnit firstCurrency;
    private final CurrencyUnit secondCurrency;

    public CurrencyMismatchException(CurrencyUnit currencyUnit, CurrencyUnit currencyUnit2) {
        StringBuilder sb4 = new StringBuilder();
        sb4.append("Currencies differ: ");
        sb4.append(currencyUnit != null ? currencyUnit.m182426b() : "null");
        sb4.append('/');
        sb4.append(currencyUnit2 != null ? currencyUnit2.m182426b() : "null");
        super(sb4.toString());
        this.firstCurrency = currencyUnit;
        this.secondCurrency = currencyUnit2;
    }
}
