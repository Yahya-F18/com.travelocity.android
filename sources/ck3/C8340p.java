package ck3;

import aj3.InterfaceC1146k;
import bj3.AbstractC6657h;
import bj3.EnumC6659j;
import bk3.C6679a;
import ck3.C8340p;
import ij3.AbstractC34818g;
import ij3.EnumC34819h;
import ij3.InterfaceC34815d;
import java.io.IOException;
import java.math.BigDecimal;
import java.time.DateTimeException;
import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.Temporal;
import java.time.temporal.TemporalAccessor;
import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: InstantDeserializer.java */
/* renamed from: ck3.p */
/* loaded from: classes10.dex */
public class C8340p<T extends Temporal> extends AbstractC8341q<T> {
    private static final long serialVersionUID = 1;

    /* renamed from: k */
    public final Function<b, T> f42665k;

    /* renamed from: l */
    public final Function<a, T> f42666l;

    /* renamed from: m */
    public final Function<TemporalAccessor, T> f42667m;

    /* renamed from: n */
    public final BiFunction<T, ZoneId, T> f42668n;

    /* renamed from: o */
    public final boolean f42669o;

    /* renamed from: p */
    public final Boolean f42670p;

    /* renamed from: q */
    public static final Pattern f42660q = Pattern.compile("\\+00:?(00)?$");

    /* renamed from: r */
    public static final Pattern f42661r = Pattern.compile("[+-][0-9]{4}(?=\\[|$)");

    /* renamed from: s */
    public static final C8340p<Instant> f42662s = new C8340p<>(Instant.class, DateTimeFormatter.ISO_INSTANT, new Function() { // from class: ck3.c
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return Instant.from((TemporalAccessor) obj);
        }
    }, new Function() { // from class: ck3.h
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return Instant.ofEpochMilli(((C8340p.b) obj).f42674a);
        }
    }, new Function() { // from class: ck3.i
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return Instant.ofEpochSecond(((C8340p.a) obj).f42671a, r1.f42672b);
        }
    }, null, true);

    /* renamed from: t */
    public static final C8340p<OffsetDateTime> f42663t = new C8340p<>(OffsetDateTime.class, DateTimeFormatter.ISO_OFFSET_DATE_TIME, new Function() { // from class: ck3.j
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return OffsetDateTime.from((TemporalAccessor) obj);
        }
    }, new Function() { // from class: ck3.k
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            C8340p.b bVar = (C8340p.b) obj;
            return OffsetDateTime.ofInstant(Instant.ofEpochMilli(bVar.f42674a), bVar.f42675b);
        }
    }, new Function() { // from class: ck3.l
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            C8340p.a aVar = (C8340p.a) obj;
            return OffsetDateTime.ofInstant(Instant.ofEpochSecond(aVar.f42671a, aVar.f42672b), aVar.f42673c);
        }
    }, new BiFunction() { // from class: ck3.m
        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            return C8340p.m34142I0((OffsetDateTime) obj, (ZoneId) obj2);
        }
    }, true);

    /* renamed from: u */
    public static final C8340p<ZonedDateTime> f42664u = new C8340p<>(ZonedDateTime.class, DateTimeFormatter.ISO_ZONED_DATE_TIME, new Function() { // from class: ck3.n
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ZonedDateTime.from((TemporalAccessor) obj);
        }
    }, new Function() { // from class: ck3.o
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            C8340p.b bVar = (C8340p.b) obj;
            return ZonedDateTime.ofInstant(Instant.ofEpochMilli(bVar.f42674a), bVar.f42675b);
        }
    }, new Function() { // from class: ck3.d
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            C8340p.a aVar = (C8340p.a) obj;
            return ZonedDateTime.ofInstant(Instant.ofEpochSecond(aVar.f42671a, aVar.f42672b), aVar.f42673c);
        }
    }, new BiFunction() { // from class: ck3.g
        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            return ((ZonedDateTime) obj).withZoneSameInstant((ZoneId) obj2);
        }
    }, false);

    /* compiled from: InstantDeserializer.java */
    /* renamed from: ck3.p$a */
    public static class a {

        /* renamed from: a */
        public final long f42671a;

        /* renamed from: b */
        public final int f42672b;

        /* renamed from: c */
        public final ZoneId f42673c;

        public a(long j14, int i14, ZoneId zoneId) {
            this.f42671a = j14;
            this.f42672b = i14;
            this.f42673c = zoneId;
        }
    }

    /* compiled from: InstantDeserializer.java */
    /* renamed from: ck3.p$b */
    public static class b {

        /* renamed from: a */
        public final long f42674a;

        /* renamed from: b */
        public final ZoneId f42675b;

        public b(long j14, ZoneId zoneId) {
            this.f42674a = j14;
            this.f42675b = zoneId;
        }
    }

    public C8340p(Class<T> cls, DateTimeFormatter dateTimeFormatter, Function<TemporalAccessor, T> function, Function<b, T> function2, Function<a, T> function3, BiFunction<T, ZoneId, T> biFunction, boolean z14) {
        super(cls, dateTimeFormatter);
        this.f42667m = function;
        this.f42665k = function2;
        this.f42666l = function3;
        this.f42668n = biFunction == null ? new BiFunction() { // from class: ck3.e
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return C8340p.m34147N0((Temporal) obj, (ZoneId) obj2);
            }
        } : biFunction;
        this.f42669o = z14;
        this.f42670p = null;
    }

    /* renamed from: I0 */
    public static /* synthetic */ OffsetDateTime m34142I0(OffsetDateTime offsetDateTime, ZoneId zoneId) {
        return (offsetDateTime.isEqual(OffsetDateTime.MIN) || offsetDateTime.isEqual(OffsetDateTime.MAX)) ? offsetDateTime : offsetDateTime.withOffsetSameInstant(zoneId.getRules().getOffset(offsetDateTime.toLocalDateTime()));
    }

    /* renamed from: K0 */
    public static /* synthetic */ a m34144K0(C8340p c8340p, AbstractC34818g abstractC34818g, Long l14, Integer num) {
        c8340p.getClass();
        return new a(l14.longValue(), num.intValue(), c8340p.m34160W0(abstractC34818g));
    }

    @Override // ck3.AbstractC8341q
    /* renamed from: C0 */
    public AbstractC8341q<?> mo34150C0(AbstractC34818g abstractC34818g, InterfaceC34815d interfaceC34815d, InterfaceC1146k.d dVar) {
        C8340p c8340p = (C8340p) super.mo34150C0(abstractC34818g, interfaceC34815d, dVar);
        Boolean boolM3657e = dVar.m3657e(InterfaceC1146k.a.ADJUST_DATES_TO_CONTEXT_TIME_ZONE);
        return !Objects.equals(boolM3657e, c8340p.f42670p) ? new C8340p(c8340p, boolM3657e) : c8340p;
    }

    /* renamed from: Q0 */
    public int m34154Q0(String str) {
        int length = str.length();
        int i14 = 0;
        for (int i15 = 0; i15 < length; i15++) {
            char cCharAt = str.charAt(i15);
            if (cCharAt < '0' || cCharAt > '9') {
                if (cCharAt != '.') {
                    return -1;
                }
                i14++;
            }
        }
        return i14;
    }

    /* renamed from: R0 */
    public T m34155R0(final AbstractC34818g abstractC34818g, BigDecimal bigDecimal) {
        return this.f42666l.apply((a) C6679a.m29005a(bigDecimal, new BiFunction() { // from class: ck3.f
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return C8340p.m34144K0(this.f42658a, abstractC34818g, (Long) obj, (Integer) obj2);
            }
        }));
    }

    /* renamed from: S0 */
    public T m34156S0(AbstractC34818g abstractC34818g, long j14) {
        return abstractC34818g.m104002t0(EnumC34819h.READ_DATE_TIMESTAMPS_AS_NANOSECONDS) ? this.f42666l.apply(new a(j14, 0, m34160W0(abstractC34818g))) : this.f42665k.apply(new b(j14, m34160W0(abstractC34818g)));
    }

    /* renamed from: T0 */
    public T m34157T0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, String str) throws IOException {
        String strTrim = str.trim();
        if (strTrim.length() == 0) {
            return m34170u0(abstractC6657h, abstractC34818g, strTrim);
        }
        DateTimeFormatter dateTimeFormatter = this.f42676i;
        if (dateTimeFormatter == DateTimeFormatter.ISO_INSTANT || dateTimeFormatter == DateTimeFormatter.ISO_OFFSET_DATE_TIME || dateTimeFormatter == DateTimeFormatter.ISO_ZONED_DATE_TIME) {
            int iM34154Q0 = m34154Q0(strTrim);
            if (iM34154Q0 >= 0) {
                try {
                    if (iM34154Q0 == 0) {
                        return (T) m34156S0(abstractC34818g, Long.parseLong(strTrim));
                    }
                    if (iM34154Q0 == 1) {
                        return (T) m34155R0(abstractC34818g, new BigDecimal(strTrim));
                    }
                } catch (NumberFormatException unused) {
                }
            }
            strTrim = m34161X0(strTrim);
        }
        DateTimeFormatter dateTimeFormatter2 = this.f42676i;
        if (dateTimeFormatter2 == DateTimeFormatter.ISO_OFFSET_DATE_TIME || dateTimeFormatter2 == DateTimeFormatter.ISO_ZONED_DATE_TIME) {
            strTrim = m34158U0(strTrim);
        }
        try {
            T tApply = this.f42667m.apply(this.f42676i.parse(strTrim));
            return m34162Y0(abstractC34818g) ? this.f42668n.apply(tApply, m34160W0(abstractC34818g)) : tApply;
        } catch (DateTimeException e14) {
            return (T) m34171v0(abstractC34818g, e14, strTrim);
        }
    }

    /* renamed from: U0 */
    public final String m34158U0(String str) {
        Matcher matcher = f42661r.matcher(str);
        if (!matcher.find()) {
            return str;
        }
        StringBuilder sb4 = new StringBuilder(matcher.group(0));
        sb4.insert(3, ":");
        return matcher.replaceFirst(sb4.toString());
    }

    @Override // ij3.AbstractC34822k
    /* renamed from: V0, reason: merged with bridge method [inline-methods] */
    public T deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        int iMo28931h = abstractC6657h.mo28931h();
        return iMo28931h != 1 ? iMo28931h != 3 ? iMo28931h != 12 ? iMo28931h != 6 ? iMo28931h != 7 ? iMo28931h != 8 ? (T) m34173x0(abstractC34818g, abstractC6657h, EnumC6659j.VALUE_STRING, EnumC6659j.VALUE_NUMBER_INT, EnumC6659j.VALUE_NUMBER_FLOAT) : (T) m34155R0(abstractC34818g, abstractC6657h.mo4105I()) : (T) m34156S0(abstractC34818g, abstractC6657h.mo4113Z()) : (T) m34157T0(abstractC6657h, abstractC34818g, abstractC6657h.mo4132q0()) : (T) abstractC6657h.mo4107O() : mo138753o(abstractC6657h, abstractC34818g) : (T) m34157T0(abstractC6657h, abstractC34818g, abstractC34818g.m103942E(abstractC6657h, this, handledType()));
    }

    /* renamed from: W0 */
    public final ZoneId m34160W0(AbstractC34818g abstractC34818g) {
        if (this.f219015d == Instant.class) {
            return null;
        }
        return abstractC34818g.m103981Z().toZoneId();
    }

    /* renamed from: X0 */
    public final String m34161X0(String str) {
        return this.f42669o ? f42660q.matcher(str).replaceFirst("Z") : str;
    }

    /* renamed from: Y0 */
    public boolean m34162Y0(AbstractC34818g abstractC34818g) {
        Boolean bool = this.f42670p;
        return bool != null ? bool.booleanValue() : abstractC34818g.m104002t0(EnumC34819h.ADJUST_DATES_TO_CONTEXT_TIME_ZONE);
    }

    @Override // ck3.AbstractC8341q
    /* renamed from: Z0, reason: merged with bridge method [inline-methods] */
    public C8340p<T> mo34151E0(DateTimeFormatter dateTimeFormatter) {
        return dateTimeFormatter == this.f42676i ? this : new C8340p<>(this, dateTimeFormatter);
    }

    @Override // ck3.AbstractC8341q
    /* renamed from: a1, reason: merged with bridge method [inline-methods] */
    public C8340p<T> mo34152F0(Boolean bool) {
        return new C8340p<>(this, this.f42676i, bool);
    }

    public C8340p(C8340p<T> c8340p, DateTimeFormatter dateTimeFormatter) {
        super(c8340p.handledType(), dateTimeFormatter);
        this.f42667m = c8340p.f42667m;
        this.f42665k = c8340p.f42665k;
        this.f42666l = c8340p.f42666l;
        this.f42668n = c8340p.f42668n;
        this.f42669o = this.f42676i == DateTimeFormatter.ISO_INSTANT;
        this.f42670p = c8340p.f42670p;
    }

    public C8340p(C8340p<T> c8340p, Boolean bool) {
        super(c8340p.handledType(), c8340p.f42676i);
        this.f42667m = c8340p.f42667m;
        this.f42665k = c8340p.f42665k;
        this.f42666l = c8340p.f42666l;
        this.f42668n = c8340p.f42668n;
        this.f42669o = c8340p.f42669o;
        this.f42670p = bool;
    }

    public C8340p(C8340p<T> c8340p, DateTimeFormatter dateTimeFormatter, Boolean bool) {
        super(c8340p.handledType(), dateTimeFormatter, bool);
        this.f42667m = c8340p.f42667m;
        this.f42665k = c8340p.f42665k;
        this.f42666l = c8340p.f42666l;
        this.f42668n = c8340p.f42668n;
        this.f42669o = this.f42676i == DateTimeFormatter.ISO_INSTANT;
        this.f42670p = c8340p.f42670p;
    }

    @Override // ck3.AbstractC8341q
    /* renamed from: b1, reason: merged with bridge method [inline-methods] */
    public C8340p<T> mo34153G0(InterfaceC1146k.c cVar) {
        return this;
    }

    /* renamed from: N0 */
    public static /* synthetic */ Temporal m34147N0(Temporal temporal, ZoneId zoneId) {
        return temporal;
    }
}
