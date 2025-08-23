package nj3;

import ak3.C1263h;
import ak3.C1266k;
import ak3.C1280y;
import bj3.AbstractC6657h;
import com.salesforce.marketingcloud.storage.InterfaceC20301b;
import ej3.C24967h;
import ij3.AbstractC34818g;
import ij3.AbstractC34822k;
import ij3.AbstractC34826o;
import ij3.EnumC34819h;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.util.Calendar;
import java.util.Currency;
import java.util.Date;
import java.util.Locale;
import java.util.UUID;
import jj3.InterfaceC37005a;
import pj3.C60353k;

/* compiled from: StdKeyDeserializer.java */
@InterfaceC37005a
/* renamed from: nj3.c0 */
/* loaded from: classes10.dex */
public class C55317c0 extends AbstractC34826o implements Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: d */
    public final int f219018d;

    /* renamed from: e */
    public final Class<?> f219019e;

    /* renamed from: f */
    public final AbstractC55340o<?> f219020f;

    /* compiled from: StdKeyDeserializer.java */
    /* renamed from: nj3.c0$a */
    public static final class a extends AbstractC34826o implements Serializable {
        private static final long serialVersionUID = 1;

        /* renamed from: d */
        public final Class<?> f219021d;

        /* renamed from: e */
        public final AbstractC34822k<?> f219022e;

        public a(Class<?> cls, AbstractC34822k<?> abstractC34822k) {
            this.f219021d = cls;
            this.f219022e = abstractC34822k;
        }

        @Override // ij3.AbstractC34826o
        /* renamed from: a */
        public final Object mo65110a(String str, AbstractC34818g abstractC34818g) throws IOException {
            if (str == null) {
                return null;
            }
            C1280y c1280yM104009x = abstractC34818g.m104009x();
            c1280yM104009x.mo4094s1(str);
            try {
                AbstractC6657h abstractC6657hM4054J1 = c1280yM104009x.m4054J1();
                abstractC6657hM4054J1.mo4128l1();
                Object objDeserialize = this.f219022e.deserialize(abstractC6657hM4054J1, abstractC34818g);
                return objDeserialize != null ? objDeserialize : abstractC34818g.m103994m0(this.f219021d, str, "not a valid representation", new Object[0]);
            } catch (Exception e14) {
                return abstractC34818g.m103994m0(this.f219021d, str, "not a valid representation: %s", e14.getMessage());
            }
        }
    }

    /* compiled from: StdKeyDeserializer.java */
    @InterfaceC37005a
    /* renamed from: nj3.c0$b */
    public static final class b extends C55317c0 {
        private static final long serialVersionUID = 1;

        /* renamed from: g */
        public final C1266k f219023g;

        /* renamed from: h */
        public final C60353k f219024h;

        /* renamed from: i */
        public C1266k f219025i;

        /* renamed from: j */
        public final Enum<?> f219026j;

        public b(C1266k c1266k, C60353k c60353k) {
            super(-1, c1266k.m3952p());
            this.f219023g = c1266k;
            this.f219024h = c60353k;
            this.f219026j = c1266k.m3951o();
        }

        @Override // nj3.C55317c0
        /* renamed from: b */
        public Object mo172184b(String str, AbstractC34818g abstractC34818g) throws IOException {
            C60353k c60353k = this.f219024h;
            if (c60353k != null) {
                try {
                    return c60353k.mo188384t(str);
                } catch (Exception e14) {
                    C1263h.m3903l0(e14);
                }
            }
            C1266k c1266kM172189h = abstractC34818g.m104002t0(EnumC34819h.READ_ENUMS_USING_TO_STRING) ? this.m172189h(abstractC34818g) : this.f219023g;
            Enum<?> enumM3950n = c1266kM172189h.m3950n(str);
            return enumM3950n == null ? (this.f219026j == null || !abstractC34818g.m104002t0(EnumC34819h.READ_UNKNOWN_ENUM_VALUES_USING_DEFAULT_VALUE)) ? !abstractC34818g.m104002t0(EnumC34819h.READ_UNKNOWN_ENUM_VALUES_AS_NULL) ? abstractC34818g.m103994m0(this.f219019e, str, "not one of the values accepted for Enum class: %s", c1266kM172189h.m3953q()) : enumM3950n : this.f219026j : enumM3950n;
        }

        /* renamed from: h */
        public final C1266k m172189h(AbstractC34818g abstractC34818g) {
            C1266k c1266kM3947m;
            C1266k c1266k = this.f219025i;
            if (c1266k != null) {
                return c1266k;
            }
            synchronized (this) {
                c1266kM3947m = C1266k.m3947m(abstractC34818g.mo103761l(), this.f219023g.m3952p());
                this.f219025i = c1266kM3947m;
            }
            return c1266kM3947m;
        }
    }

    /* compiled from: StdKeyDeserializer.java */
    /* renamed from: nj3.c0$c */
    public static final class c extends C55317c0 {
        private static final long serialVersionUID = 1;

        /* renamed from: g */
        public final Constructor<?> f219027g;

        public c(Constructor<?> constructor) {
            super(-1, constructor.getDeclaringClass());
            this.f219027g = constructor;
        }

        @Override // nj3.C55317c0
        /* renamed from: b */
        public Object mo172184b(String str, AbstractC34818g abstractC34818g) throws Exception {
            return this.f219027g.newInstance(str);
        }
    }

    /* compiled from: StdKeyDeserializer.java */
    /* renamed from: nj3.c0$d */
    public static final class d extends C55317c0 {
        private static final long serialVersionUID = 1;

        /* renamed from: g */
        public final Method f219028g;

        public d(Method method) {
            super(-1, method.getDeclaringClass());
            this.f219028g = method;
        }

        @Override // nj3.C55317c0
        /* renamed from: b */
        public Object mo172184b(String str, AbstractC34818g abstractC34818g) throws Exception {
            return this.f219028g.invoke(null, str);
        }
    }

    public C55317c0(int i14, Class<?> cls) {
        this(i14, cls, null);
    }

    /* renamed from: g */
    public static C55317c0 m172183g(Class<?> cls) {
        int i14;
        if (cls == String.class || cls == Object.class || cls == CharSequence.class || cls == Serializable.class) {
            return e.m172190h(cls);
        }
        if (cls == UUID.class) {
            i14 = 12;
        } else if (cls == Integer.class) {
            i14 = 5;
        } else if (cls == Long.class) {
            i14 = 6;
        } else if (cls == Date.class) {
            i14 = 10;
        } else if (cls == Calendar.class) {
            i14 = 11;
        } else if (cls == Boolean.class) {
            i14 = 1;
        } else if (cls == Byte.class) {
            i14 = 2;
        } else if (cls == Character.class) {
            i14 = 4;
        } else if (cls == Short.class) {
            i14 = 3;
        } else if (cls == Float.class) {
            i14 = 7;
        } else if (cls == Double.class) {
            i14 = 8;
        } else if (cls == URI.class) {
            i14 = 13;
        } else if (cls == URL.class) {
            i14 = 14;
        } else if (cls == Class.class) {
            i14 = 15;
        } else {
            if (cls == Locale.class) {
                return new C55317c0(9, cls, AbstractC55340o.m172318z0(Locale.class));
            }
            if (cls == Currency.class) {
                return new C55317c0(16, cls, AbstractC55340o.m172318z0(Currency.class));
            }
            if (cls != byte[].class) {
                return null;
            }
            i14 = 17;
        }
        return new C55317c0(i14, cls);
    }

    @Override // ij3.AbstractC34826o
    /* renamed from: a */
    public Object mo65110a(String str, AbstractC34818g abstractC34818g) throws IOException {
        if (str == null) {
            return null;
        }
        try {
            Object objMo172184b = mo172184b(str, abstractC34818g);
            if (objMo172184b != null) {
                return objMo172184b;
            }
            if (C1263h.m3865L(this.f219019e) && abstractC34818g.mo103761l().m103929r0(EnumC34819h.READ_UNKNOWN_ENUM_VALUES_AS_NULL)) {
                return null;
            }
            return abstractC34818g.m103994m0(this.f219019e, str, "not a valid representation", new Object[0]);
        } catch (Exception e14) {
            return abstractC34818g.m103994m0(this.f219019e, str, "not a valid representation, problem: (%s) %s", e14.getClass().getName(), C1263h.m3908o(e14));
        }
    }

    /* renamed from: b */
    public Object mo172184b(String str, AbstractC34818g abstractC34818g) throws Exception {
        switch (this.f219018d) {
            case 1:
                return InterfaceC20301b.a.f69438p.equals(str) ? Boolean.TRUE : "false".equals(str) ? Boolean.FALSE : abstractC34818g.m103994m0(this.f219019e, str, "value not 'true' or 'false'", new Object[0]);
            case 2:
                int iM172186d = m172186d(str);
                return (iM172186d < -128 || iM172186d > 255) ? abstractC34818g.m103994m0(this.f219019e, str, "overflow, value cannot be represented as 8-bit value", new Object[0]) : Byte.valueOf((byte) iM172186d);
            case 3:
                int iM172186d2 = m172186d(str);
                return (iM172186d2 < -32768 || iM172186d2 > 32767) ? abstractC34818g.m103994m0(this.f219019e, str, "overflow, value cannot be represented as 16-bit value", new Object[0]) : Short.valueOf((short) iM172186d2);
            case 4:
                return str.length() == 1 ? Character.valueOf(str.charAt(0)) : abstractC34818g.m103994m0(this.f219019e, str, "can only convert 1-character Strings", new Object[0]);
            case 5:
                return Integer.valueOf(m172186d(str));
            case 6:
                return Long.valueOf(m172187e(str));
            case 7:
                return Float.valueOf((float) m172185c(str));
            case 8:
                return Double.valueOf(m172185c(str));
            case 9:
                try {
                    return this.f219020f.mo172296t0(str, abstractC34818g);
                } catch (IllegalArgumentException e14) {
                    return this.m172188f(abstractC34818g, str, e14);
                }
            case 10:
                return abstractC34818g.m104012y0(str);
            case 11:
                return abstractC34818g.m103934A(abstractC34818g.m104012y0(str));
            case 12:
                try {
                    return UUID.fromString(str);
                } catch (Exception e15) {
                    return this.m172188f(abstractC34818g, str, e15);
                }
            case 13:
                try {
                    return URI.create(str);
                } catch (Exception e16) {
                    return this.m172188f(abstractC34818g, str, e16);
                }
            case 14:
                try {
                    return new URL(str);
                } catch (MalformedURLException e17) {
                    return m172188f(abstractC34818g, str, e17);
                }
            case 15:
                try {
                    return abstractC34818g.m103944F(str);
                } catch (Exception unused) {
                    return abstractC34818g.m103994m0(this.f219019e, str, "unable to parse key as Class", new Object[0]);
                }
            case 16:
                try {
                    return this.f219020f.mo172296t0(str, abstractC34818g);
                } catch (IllegalArgumentException e18) {
                    return this.m172188f(abstractC34818g, str, e18);
                }
            case 17:
                try {
                    return abstractC34818g.mo103761l().m121998h().m28827f(str);
                } catch (IllegalArgumentException e19) {
                    return this.m172188f(abstractC34818g, str, e19);
                }
            default:
                throw new IllegalStateException("Internal error: unknown key type " + this.f219019e);
        }
    }

    /* renamed from: c */
    public double m172185c(String str) throws IllegalArgumentException {
        return C24967h.m74203h(str);
    }

    /* renamed from: d */
    public int m172186d(String str) throws IllegalArgumentException {
        return Integer.parseInt(str);
    }

    /* renamed from: e */
    public long m172187e(String str) throws IllegalArgumentException {
        return Long.parseLong(str);
    }

    /* renamed from: f */
    public Object m172188f(AbstractC34818g abstractC34818g, String str, Exception exc) throws IOException {
        return abstractC34818g.m103994m0(this.f219019e, str, "problem: %s", C1263h.m3908o(exc));
    }

    public C55317c0(int i14, Class<?> cls, AbstractC55340o<?> abstractC55340o) {
        this.f219018d = i14;
        this.f219019e = cls;
        this.f219020f = abstractC55340o;
    }

    /* compiled from: StdKeyDeserializer.java */
    @InterfaceC37005a
    /* renamed from: nj3.c0$e */
    public static final class e extends C55317c0 {

        /* renamed from: g */
        public static final e f219029g = new e(String.class);

        /* renamed from: h */
        public static final e f219030h = new e(Object.class);
        private static final long serialVersionUID = 1;

        public e(Class<?> cls) {
            super(-1, cls);
        }

        /* renamed from: h */
        public static e m172190h(Class<?> cls) {
            return cls == String.class ? f219029g : cls == Object.class ? f219030h : new e(cls);
        }

        @Override // nj3.C55317c0, ij3.AbstractC34826o
        /* renamed from: a */
        public Object mo65110a(String str, AbstractC34818g abstractC34818g) throws IOException {
            return str;
        }
    }
}
