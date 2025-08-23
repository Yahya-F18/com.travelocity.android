package nj3;

import aj3.InterfaceC1146k;
import ak3.C1263h;
import ak3.C1279x;
import bj3.AbstractC6657h;
import bj3.EnumC6659j;
import com.fasterxml.jackson.databind.JsonMappingException;
import ij3.AbstractC34818g;
import ij3.AbstractC34822k;
import ij3.InterfaceC34815d;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashSet;
import java.util.TimeZone;
import jj3.InterfaceC37005a;
import kj3.EnumC40596b;
import lj3.InterfaceC44136i;
import zj3.EnumC87919f;

/* compiled from: DateDeserializers.java */
/* renamed from: nj3.j */
/* loaded from: classes10.dex */
public class C55330j {

    /* renamed from: a */
    public static final HashSet<String> f219075a;

    /* compiled from: DateDeserializers.java */
    /* renamed from: nj3.j$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f219076a;

        static {
            int[] iArr = new int[EnumC40596b.values().length];
            f219076a = iArr;
            try {
                iArr[EnumC40596b.AsEmpty.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f219076a[EnumC40596b.AsNull.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f219076a[EnumC40596b.TryConvert.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: DateDeserializers.java */
    @InterfaceC37005a
    /* renamed from: nj3.j$d */
    public static class d extends c<Date> {

        /* renamed from: j */
        public static final d f219080j = new d();

        public d() {
            super(Date.class);
        }

        @Override // nj3.C55330j.c, lj3.InterfaceC44136i
        /* renamed from: a */
        public /* bridge */ /* synthetic */ AbstractC34822k mo34140a(AbstractC34818g abstractC34818g, InterfaceC34815d interfaceC34815d) throws JsonMappingException {
            return super.mo34140a(abstractC34818g, interfaceC34815d);
        }

        @Override // ij3.AbstractC34822k
        public Object getEmptyValue(AbstractC34818g abstractC34818g) {
            return new Date(0L);
        }

        @Override // nj3.C55330j.c, nj3.AbstractC55323f0, ij3.AbstractC34822k
        public /* bridge */ /* synthetic */ EnumC87919f logicalType() {
            return super.logicalType();
        }

        @Override // ij3.AbstractC34822k
        /* renamed from: u0, reason: merged with bridge method [inline-methods] */
        public Date deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
            return mo172130K(abstractC6657h, abstractC34818g);
        }

        @Override // nj3.C55330j.c
        /* renamed from: v0, reason: merged with bridge method [inline-methods] */
        public d mo172258t0(DateFormat dateFormat, String str) {
            return new d(this, dateFormat, str);
        }

        public d(d dVar, DateFormat dateFormat, String str) {
            super(dVar, dateFormat, str);
        }
    }

    static {
        HashSet<String> hashSet = new HashSet<>();
        f219075a = hashSet;
        hashSet.add("java.util.Calendar");
        hashSet.add("java.util.GregorianCalendar");
        hashSet.add("java.util.Date");
    }

    /* renamed from: a */
    public static AbstractC34822k<?> m172257a(Class<?> cls, String str) {
        if (!f219075a.contains(str)) {
            return null;
        }
        if (cls == Calendar.class) {
            return new b();
        }
        if (cls == Date.class) {
            return d.f219080j;
        }
        if (cls == GregorianCalendar.class) {
            return new b(GregorianCalendar.class);
        }
        return null;
    }

    /* compiled from: DateDeserializers.java */
    @InterfaceC37005a
    /* renamed from: nj3.j$b */
    public static class b extends c<Calendar> {

        /* renamed from: j */
        public final Constructor<Calendar> f219077j;

        public b() {
            super(Calendar.class);
            this.f219077j = null;
        }

        @Override // nj3.C55330j.c, lj3.InterfaceC44136i
        /* renamed from: a */
        public /* bridge */ /* synthetic */ AbstractC34822k mo34140a(AbstractC34818g abstractC34818g, InterfaceC34815d interfaceC34815d) throws JsonMappingException {
            return super.mo34140a(abstractC34818g, interfaceC34815d);
        }

        @Override // ij3.AbstractC34822k
        public Object getEmptyValue(AbstractC34818g abstractC34818g) {
            GregorianCalendar gregorianCalendar = new GregorianCalendar();
            gregorianCalendar.setTimeInMillis(0L);
            return gregorianCalendar;
        }

        @Override // nj3.C55330j.c, nj3.AbstractC55323f0, ij3.AbstractC34822k
        public /* bridge */ /* synthetic */ EnumC87919f logicalType() {
            return super.logicalType();
        }

        @Override // ij3.AbstractC34822k
        /* renamed from: u0, reason: merged with bridge method [inline-methods] */
        public Calendar deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IllegalAccessException, InstantiationException, IOException, IllegalArgumentException, InvocationTargetException {
            Date dateMo172130K = mo172130K(abstractC6657h, abstractC34818g);
            if (dateMo172130K == null) {
                return null;
            }
            Constructor<Calendar> constructor = this.f219077j;
            if (constructor == null) {
                return abstractC34818g.m103934A(dateMo172130K);
            }
            try {
                Calendar calendarNewInstance = constructor.newInstance(null);
                calendarNewInstance.setTimeInMillis(dateMo172130K.getTime());
                TimeZone timeZoneM103981Z = abstractC34818g.m103981Z();
                if (timeZoneM103981Z == null) {
                    return calendarNewInstance;
                }
                calendarNewInstance.setTimeZone(timeZoneM103981Z);
                return calendarNewInstance;
            } catch (Exception e14) {
                return (Calendar) abstractC34818g.m103983b0(handledType(), dateMo172130K, e14);
            }
        }

        @Override // nj3.C55330j.c
        /* renamed from: v0, reason: merged with bridge method [inline-methods] */
        public b mo172258t0(DateFormat dateFormat, String str) {
            return new b(this, dateFormat, str);
        }

        public b(Class<? extends Calendar> cls) {
            super(cls);
            this.f219077j = C1263h.m3911q(cls, false);
        }

        public b(b bVar, DateFormat dateFormat, String str) {
            super(bVar, dateFormat, str);
            this.f219077j = bVar.f219077j;
        }
    }

    /* compiled from: DateDeserializers.java */
    /* renamed from: nj3.j$c */
    public static abstract class c<T> extends AbstractC55323f0<T> implements InterfaceC44136i {

        /* renamed from: h */
        public final DateFormat f219078h;

        /* renamed from: i */
        public final String f219079i;

        public c(Class<?> cls) {
            super(cls);
            this.f219078h = null;
            this.f219079i = null;
        }

        @Override // nj3.AbstractC55315b0
        /* renamed from: K */
        public Date mo172130K(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
            Date date;
            if (this.f219078h == null || !abstractC6657h.mo28923b1(EnumC6659j.VALUE_STRING)) {
                return super.mo172130K(abstractC6657h, abstractC34818g);
            }
            String strTrim = abstractC6657h.mo4132q0().trim();
            if (strTrim.isEmpty()) {
                if (a.f219076a[m172157h(abstractC34818g, strTrim).ordinal()] != 1) {
                    return null;
                }
                return new Date(0L);
            }
            synchronized (this.f219078h) {
                try {
                    try {
                        date = this.f219078h.parse(strTrim);
                    } catch (ParseException unused) {
                        return (Date) abstractC34818g.m103997p0(this.handledType(), strTrim, "expected format \"%s\"", this.f219079i);
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
            return date;
        }

        /* renamed from: a */
        public AbstractC34822k<?> mo34140a(AbstractC34818g abstractC34818g, InterfaceC34815d interfaceC34815d) throws JsonMappingException {
            DateFormat dateFormat;
            DateFormat dateFormatM4038x;
            InterfaceC1146k.d dVarM172163k0 = m172163k0(abstractC34818g, interfaceC34815d, handledType());
            if (dVarM172163k0 == null) {
                return this;
            }
            TimeZone timeZoneM3662j = dVarM172163k0.m3662j();
            Boolean boolM3658f = dVarM172163k0.m3658f();
            if (dVarM172163k0.m3665n()) {
                String strM3660h = dVarM172163k0.m3660h();
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(strM3660h, dVarM172163k0.m3664m() ? dVarM172163k0.m3659g() : abstractC34818g.m103978W());
                if (timeZoneM3662j == null) {
                    timeZoneM3662j = abstractC34818g.m103981Z();
                }
                simpleDateFormat.setTimeZone(timeZoneM3662j);
                if (boolM3658f != null) {
                    simpleDateFormat.setLenient(boolM3658f.booleanValue());
                }
                return mo172258t0(simpleDateFormat, strM3660h);
            }
            if (timeZoneM3662j != null) {
                DateFormat dateFormatM122001l = abstractC34818g.mo103761l().m122001l();
                if (dateFormatM122001l.getClass() == C1279x.class) {
                    C1279x c1279xM4039y = ((C1279x) dateFormatM122001l).m4040z(timeZoneM3662j).m4039y(dVarM172163k0.m3664m() ? dVarM172163k0.m3659g() : abstractC34818g.m103978W());
                    dateFormatM4038x = c1279xM4039y;
                    if (boolM3658f != null) {
                        dateFormatM4038x = c1279xM4039y.m4038x(boolM3658f);
                    }
                } else {
                    DateFormat dateFormat2 = (DateFormat) dateFormatM122001l.clone();
                    dateFormat2.setTimeZone(timeZoneM3662j);
                    dateFormatM4038x = dateFormat2;
                    if (boolM3658f != null) {
                        dateFormat2.setLenient(boolM3658f.booleanValue());
                        dateFormatM4038x = dateFormat2;
                    }
                }
                return mo172258t0(dateFormatM4038x, this.f219079i);
            }
            if (boolM3658f == null) {
                return this;
            }
            DateFormat dateFormatM122001l2 = abstractC34818g.mo103761l().m122001l();
            String strM4036v = this.f219079i;
            if (dateFormatM122001l2.getClass() == C1279x.class) {
                C1279x c1279xM4038x = ((C1279x) dateFormatM122001l2).m4038x(boolM3658f);
                strM4036v = c1279xM4038x.m4036v();
                dateFormat = c1279xM4038x;
            } else {
                DateFormat dateFormat3 = (DateFormat) dateFormatM122001l2.clone();
                dateFormat3.setLenient(boolM3658f.booleanValue());
                boolean z14 = dateFormat3 instanceof SimpleDateFormat;
                dateFormat = dateFormat3;
                if (z14) {
                    ((SimpleDateFormat) dateFormat3).toPattern();
                    dateFormat = dateFormat3;
                }
            }
            if (strM4036v == null) {
                strM4036v = "[unknown]";
            }
            return mo172258t0(dateFormat, strM4036v);
        }

        @Override // nj3.AbstractC55323f0, ij3.AbstractC34822k
        public EnumC87919f logicalType() {
            return EnumC87919f.DateTime;
        }

        /* renamed from: t0 */
        public abstract c<T> mo172258t0(DateFormat dateFormat, String str);

        public c(c<T> cVar, DateFormat dateFormat, String str) {
            super(cVar.f219015d);
            this.f219078h = dateFormat;
            this.f219079i = str;
        }
    }
}
