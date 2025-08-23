package org.joda.money;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.RoundingMode;
import nx3.C56396d;
import nx3.InterfaceC56393a;
import org.joda.convert.ToString;

/* loaded from: classes11.dex */
public final class Money implements InterfaceC56393a, Comparable<InterfaceC56393a>, Serializable {
    private static final long serialVersionUID = 1;
    private final BigMoney money;

    private Money() {
        this.money = null;
    }

    /* renamed from: m */
    public static Money m182431m(CurrencyUnit currencyUnit, BigDecimal bigDecimal, RoundingMode roundingMode) {
        C56396d.m175692a(currencyUnit, "CurrencyUnit must not be null");
        C56396d.m175692a(bigDecimal, "Amount must not be null");
        C56396d.m175692a(roundingMode, "RoundingMode must not be null");
        return new Money(BigMoney.m182413u(currencyUnit, bigDecimal.setScale(currencyUnit.m182427i(), roundingMode)));
    }

    /* renamed from: p */
    public static Money m182432p(CurrencyUnit currencyUnit, long j14) {
        return m182431m(currencyUnit, BigDecimal.valueOf(j14), RoundingMode.UNNECESSARY);
    }

    /* renamed from: q */
    public static Money m182433q(CurrencyUnit currencyUnit, long j14) {
        return new Money(BigMoney.m182414v(currencyUnit, j14));
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Serialization delegate required");
    }

    private Object writeReplace() {
        return new Ser((byte) 77, this);
    }

    @Override // nx3.InterfaceC56393a
    /* renamed from: a */
    public BigMoney mo175688a() {
        return this.money;
    }

    @Override // java.lang.Comparable
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(InterfaceC56393a interfaceC56393a) {
        return this.money.compareTo(interfaceC56393a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Money) {
            return this.money.equals(((Money) obj).money);
        }
        return false;
    }

    public int hashCode() {
        return this.money.hashCode() + 3;
    }

    /* renamed from: i */
    public BigDecimal m182435i() {
        return this.money.m182417l();
    }

    /* renamed from: l */
    public boolean m182436l() {
        return this.money.m182421r();
    }

    @ToString
    public String toString() {
        return this.money.toString();
    }

    public Money(BigMoney bigMoney) {
        this.money = bigMoney;
    }
}
