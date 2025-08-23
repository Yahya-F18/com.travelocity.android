package org.joda.money;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.regex.Pattern;
import nx3.C56396d;
import nx3.InterfaceC56393a;
import org.joda.convert.ToString;

/* loaded from: classes11.dex */
public final class BigMoney implements InterfaceC56393a, Comparable<InterfaceC56393a>, Serializable {

    /* renamed from: d */
    public static final Pattern f231925d = Pattern.compile("[+-]?[0-9]*[.]?[0-9]*");
    private static final long serialVersionUID = 1;
    private final BigDecimal amount;
    private final CurrencyUnit currency;

    private BigMoney() {
        this.currency = null;
        this.amount = null;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Serialization delegate required");
    }

    /* renamed from: t */
    public static BigMoney m182412t(InterfaceC56393a interfaceC56393a) {
        C56396d.m175692a(interfaceC56393a, "BigMoneyProvider must not be null");
        BigMoney bigMoneyMo175688a = interfaceC56393a.mo175688a();
        C56396d.m175692a(bigMoneyMo175688a, "BigMoneyProvider must not return null");
        return bigMoneyMo175688a;
    }

    /* renamed from: u */
    public static BigMoney m182413u(CurrencyUnit currencyUnit, BigDecimal bigDecimal) {
        C56396d.m175692a(currencyUnit, "Currency must not be null");
        C56396d.m175692a(bigDecimal, "Amount must not be null");
        if (bigDecimal.getClass() != BigDecimal.class) {
            BigInteger bigIntegerUnscaledValue = bigDecimal.unscaledValue();
            if (bigIntegerUnscaledValue == null) {
                throw new IllegalArgumentException("Illegal BigDecimal subclass");
            }
            if (bigIntegerUnscaledValue.getClass() != BigInteger.class) {
                bigIntegerUnscaledValue = new BigInteger(bigIntegerUnscaledValue.toString());
            }
            bigDecimal = new BigDecimal(bigIntegerUnscaledValue, bigDecimal.scale());
        }
        return new BigMoney(currencyUnit, bigDecimal);
    }

    /* renamed from: v */
    public static BigMoney m182414v(CurrencyUnit currencyUnit, long j14) {
        C56396d.m175692a(currencyUnit, "CurrencyUnit must not be null");
        return m182413u(currencyUnit, BigDecimal.valueOf(j14, currencyUnit.m182427i()));
    }

    private Object writeReplace() {
        return new Ser((byte) 66, this);
    }

    /* renamed from: b */
    public BigMoney m182415b() {
        return m182420q() ? m182422s() : this;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BigMoney) {
            BigMoney bigMoney = (BigMoney) obj;
            if (this.currency.equals(bigMoney.m182418m()) && this.amount.equals(bigMoney.amount)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.amount.hashCode() ^ this.currency.hashCode();
    }

    @Override // java.lang.Comparable
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public int compareTo(InterfaceC56393a interfaceC56393a) {
        BigMoney bigMoneyM182412t = m182412t(interfaceC56393a);
        if (this.currency.equals(bigMoneyM182412t.currency)) {
            return this.amount.compareTo(bigMoneyM182412t.amount);
        }
        throw new CurrencyMismatchException(m182418m(), bigMoneyM182412t.m182418m());
    }

    /* renamed from: l */
    public BigDecimal m182417l() {
        return this.amount;
    }

    /* renamed from: m */
    public CurrencyUnit m182418m() {
        return this.currency;
    }

    /* renamed from: p */
    public int m182419p() {
        return this.amount.scale();
    }

    /* renamed from: q */
    public boolean m182420q() {
        return this.amount.compareTo(BigDecimal.ZERO) < 0;
    }

    /* renamed from: r */
    public boolean m182421r() {
        return this.amount.compareTo(BigDecimal.ZERO) == 0;
    }

    /* renamed from: s */
    public BigMoney m182422s() {
        return m182421r() ? this : m182413u(this.currency, this.amount.negate());
    }

    @ToString
    public String toString() {
        return this.currency.m182426b() + ' ' + this.amount.toPlainString();
    }

    public BigMoney(CurrencyUnit currencyUnit, BigDecimal bigDecimal) {
        this.currency = currencyUnit;
        this.amount = bigDecimal.scale() < 0 ? bigDecimal.setScale(0) : bigDecimal;
    }

    @Override // nx3.InterfaceC56393a
    /* renamed from: a */
    public BigMoney mo175688a() {
        return this;
    }
}
