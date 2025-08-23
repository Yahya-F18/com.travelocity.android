package org.joda.money.format;

import java.io.Serializable;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* loaded from: classes11.dex */
public final class MoneyAmountStyle implements Serializable {

    /* renamed from: d */
    public static final MoneyAmountStyle f231941d;

    /* renamed from: e */
    public static final MoneyAmountStyle f231942e;

    /* renamed from: f */
    public static final MoneyAmountStyle f231943f;

    /* renamed from: g */
    public static final MoneyAmountStyle f231944g;

    /* renamed from: h */
    public static final MoneyAmountStyle f231945h;

    /* renamed from: i */
    public static final MoneyAmountStyle f231946i;

    /* renamed from: j */
    public static final MoneyAmountStyle f231947j;

    /* renamed from: k */
    public static final MoneyAmountStyle f231948k;

    /* renamed from: l */
    public static final ConcurrentMap<Locale, MoneyAmountStyle> f231949l;
    private static final long serialVersionUID = 1;
    private final boolean absValue;
    private final int decimalPointCharacter;
    private final int extendedGroupingSize;
    private final boolean forceDecimalPoint;
    private final int groupingCharacter;
    private final int groupingSize;
    private final GroupingStyle groupingStyle;
    private final int negativeCharacter;
    private final int positiveCharacter;
    private final int zeroCharacter;

    static {
        GroupingStyle groupingStyle = GroupingStyle.FULL;
        f231941d = new MoneyAmountStyle(48, 43, 45, 46, groupingStyle, 44, 3, 0, false, false);
        f231942e = new MoneyAmountStyle(48, 43, 45, 46, groupingStyle, 32, 3, 0, false, false);
        GroupingStyle groupingStyle2 = GroupingStyle.NONE;
        f231943f = new MoneyAmountStyle(48, 43, 45, 46, groupingStyle2, 44, 3, 0, false, false);
        f231944g = new MoneyAmountStyle(48, 43, 45, 44, groupingStyle, 46, 3, 0, false, false);
        f231945h = new MoneyAmountStyle(48, 43, 45, 44, groupingStyle, 32, 3, 0, false, false);
        f231946i = new MoneyAmountStyle(48, 43, 45, 44, groupingStyle2, 46, 3, 0, false, false);
        f231947j = new MoneyAmountStyle(-1, -1, -1, -1, groupingStyle, -1, -1, -1, false, false);
        f231948k = new MoneyAmountStyle(-1, -1, -1, -1, groupingStyle2, -1, -1, -1, false, false);
        f231949l = new ConcurrentHashMap();
    }

    public MoneyAmountStyle(int i14, int i15, int i16, int i17, GroupingStyle groupingStyle, int i18, int i19, int i24, boolean z14, boolean z15) {
        this.zeroCharacter = i14;
        this.positiveCharacter = i15;
        this.negativeCharacter = i16;
        this.decimalPointCharacter = i17;
        this.groupingStyle = groupingStyle;
        this.groupingCharacter = i18;
        this.groupingSize = i19;
        this.extendedGroupingSize = i24;
        this.forceDecimalPoint = z14;
        this.absValue = z15;
    }

    /* renamed from: f */
    public static MoneyAmountStyle m182444f(Locale locale) {
        DecimalFormatSymbols decimalFormatSymbols;
        MoneyAmountStyle moneyAmountStyle = f231949l.get(locale);
        if (moneyAmountStyle != null) {
            return moneyAmountStyle;
        }
        try {
            decimalFormatSymbols = (DecimalFormatSymbols) DecimalFormatSymbols.class.getMethod("getInstance", Locale.class).invoke(null, locale);
        } catch (Exception unused) {
            decimalFormatSymbols = new DecimalFormatSymbols(locale);
        }
        NumberFormat currencyInstance = NumberFormat.getCurrencyInstance(locale);
        MoneyAmountStyle moneyAmountStyle2 = new MoneyAmountStyle(decimalFormatSymbols.getZeroDigit(), 43, decimalFormatSymbols.getMinusSign(), decimalFormatSymbols.getMonetaryDecimalSeparator(), GroupingStyle.FULL, decimalFormatSymbols.getGroupingSeparator(), currencyInstance instanceof DecimalFormat ? ((DecimalFormat) currencyInstance).getGroupingSize() : 3, 0, false, false);
        f231949l.putIfAbsent(locale, moneyAmountStyle2);
        return moneyAmountStyle2;
    }

    /* renamed from: n */
    public static MoneyAmountStyle m182445n(Locale locale) {
        return m182444f(locale);
    }

    /* renamed from: a */
    public Character m182446a() {
        int i14 = this.decimalPointCharacter;
        if (i14 < 0) {
            return null;
        }
        return Character.valueOf((char) i14);
    }

    /* renamed from: b */
    public Integer m182447b() {
        int i14 = this.extendedGroupingSize;
        if (i14 < 0) {
            return null;
        }
        return Integer.valueOf(i14);
    }

    /* renamed from: c */
    public Character m182448c() {
        int i14 = this.groupingCharacter;
        if (i14 < 0) {
            return null;
        }
        return Character.valueOf((char) i14);
    }

    /* renamed from: d */
    public Integer m182449d() {
        int i14 = this.groupingSize;
        if (i14 < 0) {
            return null;
        }
        return Integer.valueOf(i14);
    }

    /* renamed from: e */
    public GroupingStyle m182450e() {
        return this.groupingStyle;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MoneyAmountStyle)) {
            return false;
        }
        MoneyAmountStyle moneyAmountStyle = (MoneyAmountStyle) obj;
        return this.zeroCharacter == moneyAmountStyle.zeroCharacter && this.positiveCharacter == moneyAmountStyle.positiveCharacter && this.negativeCharacter == moneyAmountStyle.negativeCharacter && this.decimalPointCharacter == moneyAmountStyle.decimalPointCharacter && this.groupingStyle == moneyAmountStyle.groupingStyle && this.groupingCharacter == moneyAmountStyle.groupingCharacter && this.groupingSize == moneyAmountStyle.groupingSize && this.forceDecimalPoint == moneyAmountStyle.forceDecimalPoint && this.absValue == moneyAmountStyle.absValue;
    }

    /* renamed from: g */
    public Character m182451g() {
        int i14 = this.negativeCharacter;
        if (i14 < 0) {
            return null;
        }
        return Character.valueOf((char) i14);
    }

    /* renamed from: h */
    public Character m182452h() {
        int i14 = this.positiveCharacter;
        if (i14 < 0) {
            return null;
        }
        return Character.valueOf((char) i14);
    }

    public int hashCode() {
        return (this.zeroCharacter * 17) + 13 + (this.positiveCharacter * 17) + (this.negativeCharacter * 17) + (this.decimalPointCharacter * 17) + (this.groupingStyle.hashCode() * 17) + (this.groupingCharacter * 17) + (this.groupingSize * 17) + (this.forceDecimalPoint ? 2 : 4) + (this.absValue ? 3 : 9);
    }

    /* renamed from: i */
    public Character m182453i() {
        int i14 = this.zeroCharacter;
        if (i14 < 0) {
            return null;
        }
        return Character.valueOf((char) i14);
    }

    /* renamed from: j */
    public boolean m182454j() {
        return this.absValue;
    }

    /* renamed from: l */
    public boolean m182455l() {
        return this.forceDecimalPoint;
    }

    /* renamed from: m */
    public MoneyAmountStyle m182456m(Locale locale) {
        MoneyAmountStyle moneyAmountStyleM182444f;
        MoneyAmountStyle moneyAmountStyleM182460r;
        MoneyFormatter.m182464a(locale, "Locale must not be null");
        if (this.zeroCharacter < 0) {
            moneyAmountStyleM182444f = m182444f(locale);
            moneyAmountStyleM182460r = m182463u(moneyAmountStyleM182444f.m182453i());
        } else {
            moneyAmountStyleM182444f = null;
            moneyAmountStyleM182460r = this;
        }
        if (this.positiveCharacter < 0) {
            moneyAmountStyleM182444f = m182444f(locale);
            moneyAmountStyleM182460r = moneyAmountStyleM182460r.m182462t(moneyAmountStyleM182444f.m182452h());
        }
        if (this.negativeCharacter < 0) {
            moneyAmountStyleM182444f = m182444f(locale);
            moneyAmountStyleM182460r = moneyAmountStyleM182460r.m182461s(moneyAmountStyleM182444f.m182451g());
        }
        if (this.decimalPointCharacter < 0) {
            if (moneyAmountStyleM182444f == null) {
                moneyAmountStyleM182444f = m182444f(locale);
            }
            moneyAmountStyleM182460r = moneyAmountStyleM182460r.m182457o(moneyAmountStyleM182444f.m182446a());
        }
        if (this.groupingCharacter < 0) {
            if (moneyAmountStyleM182444f == null) {
                moneyAmountStyleM182444f = m182444f(locale);
            }
            moneyAmountStyleM182460r = moneyAmountStyleM182460r.m182459q(moneyAmountStyleM182444f.m182448c());
        }
        if (this.groupingSize < 0) {
            if (moneyAmountStyleM182444f == null) {
                moneyAmountStyleM182444f = m182444f(locale);
            }
            moneyAmountStyleM182460r = moneyAmountStyleM182460r.m182460r(moneyAmountStyleM182444f.m182449d());
        }
        if (this.extendedGroupingSize >= 0) {
            return moneyAmountStyleM182460r;
        }
        if (moneyAmountStyleM182444f == null) {
            moneyAmountStyleM182444f = m182444f(locale);
        }
        return moneyAmountStyleM182460r.m182458p(moneyAmountStyleM182444f.m182447b());
    }

    /* renamed from: o */
    public MoneyAmountStyle m182457o(Character ch4) {
        char cCharValue = ch4 == null ? (char) 65535 : ch4.charValue();
        return cCharValue == this.decimalPointCharacter ? this : new MoneyAmountStyle(this.zeroCharacter, this.positiveCharacter, this.negativeCharacter, cCharValue, this.groupingStyle, this.groupingCharacter, this.groupingSize, this.extendedGroupingSize, this.forceDecimalPoint, this.absValue);
    }

    /* renamed from: p */
    public MoneyAmountStyle m182458p(Integer num) {
        int iIntValue = num == null ? -1 : num.intValue();
        if (num == null || iIntValue >= 0) {
            return iIntValue == this.extendedGroupingSize ? this : new MoneyAmountStyle(this.zeroCharacter, this.positiveCharacter, this.negativeCharacter, this.decimalPointCharacter, this.groupingStyle, this.groupingCharacter, this.groupingSize, iIntValue, this.forceDecimalPoint, this.absValue);
        }
        throw new IllegalArgumentException("Extended grouping size must not be negative");
    }

    /* renamed from: q */
    public MoneyAmountStyle m182459q(Character ch4) {
        char cCharValue = ch4 == null ? (char) 65535 : ch4.charValue();
        return cCharValue == this.groupingCharacter ? this : new MoneyAmountStyle(this.zeroCharacter, this.positiveCharacter, this.negativeCharacter, this.decimalPointCharacter, this.groupingStyle, cCharValue, this.groupingSize, this.extendedGroupingSize, this.forceDecimalPoint, this.absValue);
    }

    /* renamed from: r */
    public MoneyAmountStyle m182460r(Integer num) {
        int iIntValue = num == null ? -1 : num.intValue();
        if (num == null || iIntValue > 0) {
            return iIntValue == this.groupingSize ? this : new MoneyAmountStyle(this.zeroCharacter, this.positiveCharacter, this.negativeCharacter, this.decimalPointCharacter, this.groupingStyle, this.groupingCharacter, iIntValue, this.extendedGroupingSize, this.forceDecimalPoint, this.absValue);
        }
        throw new IllegalArgumentException("Grouping size must be greater than zero");
    }

    /* renamed from: s */
    public MoneyAmountStyle m182461s(Character ch4) {
        char cCharValue = ch4 == null ? (char) 65535 : ch4.charValue();
        return cCharValue == this.negativeCharacter ? this : new MoneyAmountStyle(this.zeroCharacter, this.positiveCharacter, cCharValue, this.decimalPointCharacter, this.groupingStyle, this.groupingCharacter, this.groupingSize, this.extendedGroupingSize, this.forceDecimalPoint, this.absValue);
    }

    /* renamed from: t */
    public MoneyAmountStyle m182462t(Character ch4) {
        char cCharValue = ch4 == null ? (char) 65535 : ch4.charValue();
        return cCharValue == this.positiveCharacter ? this : new MoneyAmountStyle(this.zeroCharacter, cCharValue, this.negativeCharacter, this.decimalPointCharacter, this.groupingStyle, this.groupingCharacter, this.groupingSize, this.extendedGroupingSize, this.forceDecimalPoint, this.absValue);
    }

    public String toString() {
        return "MoneyAmountStyle['" + m182453i() + "','" + m182452h() + "','" + m182451g() + "','" + m182446a() + "','" + m182450e() + "," + m182448c() + "','" + m182449d() + "'," + m182455l() + "'," + m182454j() + "]";
    }

    /* renamed from: u */
    public MoneyAmountStyle m182463u(Character ch4) {
        char cCharValue = ch4 == null ? (char) 65535 : ch4.charValue();
        return cCharValue == this.zeroCharacter ? this : new MoneyAmountStyle(cCharValue, this.positiveCharacter, this.negativeCharacter, this.decimalPointCharacter, this.groupingStyle, this.groupingCharacter, this.groupingSize, this.extendedGroupingSize, this.forceDecimalPoint, this.absValue);
    }
}
