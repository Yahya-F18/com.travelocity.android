package org.joda.money;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Currency;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.regex.Pattern;
import nx3.AbstractC56394b;
import nx3.C56395c;
import nx3.C56396d;
import org.joda.convert.FromString;
import org.joda.convert.ToString;

/* loaded from: classes11.dex */
public final class CurrencyUnit implements Comparable<CurrencyUnit>, Serializable {

    /* renamed from: d */
    public static final Pattern f231926d = Pattern.compile("[A-Z][A-Z][A-Z]");

    /* renamed from: e */
    public static final ConcurrentMap<String, CurrencyUnit> f231927e = new ConcurrentHashMap();

    /* renamed from: f */
    public static final ConcurrentMap<Integer, CurrencyUnit> f231928f = new ConcurrentHashMap();

    /* renamed from: g */
    public static final ConcurrentMap<String, CurrencyUnit> f231929g = new ConcurrentHashMap();

    /* renamed from: h */
    public static final CurrencyUnit f231930h;

    /* renamed from: i */
    public static final CurrencyUnit f231931i;

    /* renamed from: j */
    public static final CurrencyUnit f231932j;

    /* renamed from: k */
    public static final CurrencyUnit f231933k;

    /* renamed from: l */
    public static final CurrencyUnit f231934l;

    /* renamed from: m */
    public static final CurrencyUnit f231935m;

    /* renamed from: n */
    public static final CurrencyUnit f231936n;
    private static final long serialVersionUID = 327835287287L;
    private final String code;
    private final short decimalPlaces;
    private final short numericCode;

    static {
        try {
            try {
                ((AbstractC56394b) CurrencyUnit.class.getClassLoader().loadClass(System.getProperty("org.joda.money.CurrencyUnitDataProvider", "org.joda.money.DefaultCurrencyUnitDataProvider")).asSubclass(AbstractC56394b.class).newInstance()).mo175689a();
            } catch (SecurityException unused) {
                new C56395c().mo175689a();
            }
            f231930h = m182423q("USD");
            f231931i = m182423q("EUR");
            f231932j = m182423q("JPY");
            f231933k = m182423q("GBP");
            f231934l = m182423q("CHF");
            f231935m = m182423q("AUD");
            f231936n = m182423q("CAD");
        } catch (RuntimeException e14) {
            throw e14;
        } catch (Exception e15) {
            throw new RuntimeException(e15.toString(), e15);
        }
    }

    public CurrencyUnit(String str, short s14, short s15) {
        this.code = str;
        this.numericCode = s14;
        this.decimalPlaces = s15;
    }

    @FromString
    /* renamed from: q */
    public static CurrencyUnit m182423q(String str) {
        C56396d.m175692a(str, "Currency code must not be null");
        CurrencyUnit currencyUnit = f231927e.get(str);
        if (currencyUnit != null) {
            return currencyUnit;
        }
        throw new IllegalCurrencyException("Unknown currency '" + str + '\'');
    }

    /* renamed from: r */
    public static synchronized CurrencyUnit m182424r(String str, int i14, int i15, List<String> list, boolean z14) {
        try {
            C56396d.m175692a(str, "Currency code must not be null");
            if (str.length() != 3) {
                throw new IllegalArgumentException("Invalid string code, must be length 3");
            }
            if (!f231926d.matcher(str).matches()) {
                throw new IllegalArgumentException("Invalid string code, must be ASCII upper-case letters");
            }
            if (i14 < -1 || i14 > 999) {
                throw new IllegalArgumentException("Invalid numeric code");
            }
            if (i15 < -1 || i15 > 9) {
                throw new IllegalArgumentException("Invalid number of decimal places");
            }
            C56396d.m175692a(list, "Country codes must not be null");
            CurrencyUnit currencyUnit = new CurrencyUnit(str, (short) i14, (short) i15);
            if (z14) {
                f231927e.remove(str);
                f231928f.remove(Integer.valueOf(i14));
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    f231929g.remove(it.next());
                }
            } else {
                if (f231927e.containsKey(str) || f231928f.containsKey(Integer.valueOf(i14))) {
                    throw new IllegalArgumentException("Currency already registered: " + str);
                }
                for (String str2 : list) {
                    if (f231929g.containsKey(str2)) {
                        throw new IllegalArgumentException("Currency already registered for country: " + str2);
                    }
                }
            }
            f231927e.putIfAbsent(str, currencyUnit);
            if (i14 >= 0) {
                f231928f.putIfAbsent(Integer.valueOf(i14), currencyUnit);
            }
            Iterator<String> it4 = list.iterator();
            while (it4.hasNext()) {
                f231929g.put(it4.next(), currencyUnit);
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return f231927e.get(str);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Serialization delegate required");
    }

    private Object writeReplace() {
        return new Ser((byte) 67, this);
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(CurrencyUnit currencyUnit) {
        return this.code.compareTo(currencyUnit.code);
    }

    /* renamed from: b */
    public String m182426b() {
        return this.code;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CurrencyUnit) {
            return this.code.equals(((CurrencyUnit) obj).code);
        }
        return false;
    }

    public int hashCode() {
        return this.code.hashCode();
    }

    /* renamed from: i */
    public int m182427i() {
        short s14 = this.decimalPlaces;
        if (s14 < 0) {
            return 0;
        }
        return s14;
    }

    /* renamed from: l */
    public int m182428l() {
        return this.decimalPlaces;
    }

    /* renamed from: m */
    public int m182429m() {
        return this.numericCode;
    }

    /* renamed from: p */
    public String m182430p(Locale locale) {
        C56396d.m175692a(locale, "Locale must not be null");
        try {
            return Currency.getInstance(this.code).getSymbol(locale);
        } catch (IllegalArgumentException unused) {
            return this.code;
        }
    }

    @ToString
    public String toString() {
        return this.code;
    }
}
