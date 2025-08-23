package p260g4;

import androidx.datastore.preferences.protobuf.AbstractC3929x;
import androidx.datastore.preferences.protobuf.InterfaceC3914q0;
import androidx.datastore.preferences.protobuf.InterfaceC3930x0;
import com.expedia.p125lx.common.MapConstants;
import p260g4.C28863g;

/* compiled from: PreferencesProto.java */
/* renamed from: g4.h */
/* loaded from: classes.dex */
public final class C28864h extends AbstractC3929x<C28864h, a> implements InterfaceC3914q0 {
    public static final int BOOLEAN_FIELD_NUMBER = 1;
    private static final C28864h DEFAULT_INSTANCE;
    public static final int DOUBLE_FIELD_NUMBER = 7;
    public static final int FLOAT_FIELD_NUMBER = 2;
    public static final int INTEGER_FIELD_NUMBER = 3;
    public static final int LONG_FIELD_NUMBER = 4;
    private static volatile InterfaceC3930x0<C28864h> PARSER = null;
    public static final int STRING_FIELD_NUMBER = 5;
    public static final int STRING_SET_FIELD_NUMBER = 6;
    private int bitField0_;
    private int valueCase_ = 0;
    private Object value_;

    /* compiled from: PreferencesProto.java */
    /* renamed from: g4.h$a */
    public static final class a extends AbstractC3929x.a<C28864h, a> implements InterfaceC3914q0 {
        public /* synthetic */ a(C28861e c28861e) {
            this();
        }

        /* renamed from: p */
        public a m85983p(boolean z14) {
            m17852k();
            ((C28864h) this.f21807e).m85976U(z14);
            return this;
        }

        /* renamed from: q */
        public a m85984q(double d14) {
            m17852k();
            ((C28864h) this.f21807e).m85977V(d14);
            return this;
        }

        /* renamed from: r */
        public a m85985r(float f14) {
            m17852k();
            ((C28864h) this.f21807e).m85978W(f14);
            return this;
        }

        /* renamed from: t */
        public a m85986t(int i14) {
            m17852k();
            ((C28864h) this.f21807e).m85979X(i14);
            return this;
        }

        /* renamed from: u */
        public a m85987u(long j14) {
            m17852k();
            ((C28864h) this.f21807e).m85980Y(j14);
            return this;
        }

        /* renamed from: v */
        public a m85988v(String str) {
            m17852k();
            ((C28864h) this.f21807e).m85981Z(str);
            return this;
        }

        /* renamed from: w */
        public a m85989w(C28863g.a aVar) {
            m17852k();
            ((C28864h) this.f21807e).m85982a0(aVar);
            return this;
        }

        public a() {
            super(C28864h.DEFAULT_INSTANCE);
        }
    }

    /* compiled from: PreferencesProto.java */
    /* renamed from: g4.h$b */
    public enum b {
        BOOLEAN(1),
        FLOAT(2),
        INTEGER(3),
        LONG(4),
        STRING(5),
        STRING_SET(6),
        DOUBLE(7),
        VALUE_NOT_SET(0);


        /* renamed from: d */
        public final int f107049d;

        b(int i14) {
            this.f107049d = i14;
        }

        /* renamed from: a */
        public static b m85990a(int i14) {
            switch (i14) {
                case 0:
                    return VALUE_NOT_SET;
                case 1:
                    return BOOLEAN;
                case 2:
                    return FLOAT;
                case 3:
                    return INTEGER;
                case 4:
                    return LONG;
                case 5:
                    return STRING;
                case 6:
                    return STRING_SET;
                case 7:
                    return DOUBLE;
                default:
                    return null;
            }
        }
    }

    static {
        C28864h c28864h = new C28864h();
        DEFAULT_INSTANCE = c28864h;
        AbstractC3929x.m17830A(C28864h.class, c28864h);
    }

    /* renamed from: L */
    public static C28864h m85966L() {
        return DEFAULT_INSTANCE;
    }

    /* renamed from: T */
    public static a m85967T() {
        return DEFAULT_INSTANCE.m17842l();
    }

    /* renamed from: K */
    public boolean m85968K() {
        if (this.valueCase_ == 1) {
            return ((Boolean) this.value_).booleanValue();
        }
        return false;
    }

    /* renamed from: M */
    public double m85969M() {
        return this.valueCase_ == 7 ? ((Double) this.value_).doubleValue() : MapConstants.DEFAULT_COORDINATE;
    }

    /* renamed from: N */
    public float m85970N() {
        if (this.valueCase_ == 2) {
            return ((Float) this.value_).floatValue();
        }
        return 0.0f;
    }

    /* renamed from: O */
    public int m85971O() {
        if (this.valueCase_ == 3) {
            return ((Integer) this.value_).intValue();
        }
        return 0;
    }

    /* renamed from: P */
    public long m85972P() {
        if (this.valueCase_ == 4) {
            return ((Long) this.value_).longValue();
        }
        return 0L;
    }

    /* renamed from: Q */
    public String m85973Q() {
        return this.valueCase_ == 5 ? (String) this.value_ : "";
    }

    /* renamed from: R */
    public C28863g m85974R() {
        return this.valueCase_ == 6 ? (C28863g) this.value_ : C28863g.m85952G();
    }

    /* renamed from: S */
    public b m85975S() {
        return b.m85990a(this.valueCase_);
    }

    /* renamed from: U */
    public final void m85976U(boolean z14) {
        this.valueCase_ = 1;
        this.value_ = Boolean.valueOf(z14);
    }

    /* renamed from: V */
    public final void m85977V(double d14) {
        this.valueCase_ = 7;
        this.value_ = Double.valueOf(d14);
    }

    /* renamed from: W */
    public final void m85978W(float f14) {
        this.valueCase_ = 2;
        this.value_ = Float.valueOf(f14);
    }

    /* renamed from: X */
    public final void m85979X(int i14) {
        this.valueCase_ = 3;
        this.value_ = Integer.valueOf(i14);
    }

    /* renamed from: Y */
    public final void m85980Y(long j14) {
        this.valueCase_ = 4;
        this.value_ = Long.valueOf(j14);
    }

    /* renamed from: Z */
    public final void m85981Z(String str) {
        str.getClass();
        this.valueCase_ = 5;
        this.value_ = str;
    }

    /* renamed from: a0 */
    public final void m85982a0(C28863g.a aVar) {
        this.value_ = aVar.build();
        this.valueCase_ = 6;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3929x
    /* renamed from: o */
    public final Object mo17845o(AbstractC3929x.f fVar, Object obj, Object obj2) {
        InterfaceC3930x0 bVar;
        int i14 = C28861e.f107038a[fVar.ordinal()];
        C28861e c28861e = null;
        switch (i14) {
            case 1:
                return new C28864h();
            case 2:
                return new a(c28861e);
            case 3:
                return AbstractC3929x.m17837x(DEFAULT_INSTANCE, "\u0001\u0007\u0001\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001:\u0000\u00024\u0000\u00037\u0000\u00045\u0000\u0005;\u0000\u0006<\u0000\u00073\u0000", new Object[]{"value_", "valueCase_", "bitField0_", C28863g.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3930x0<C28864h> interfaceC3930x0 = PARSER;
                if (interfaceC3930x0 != null) {
                    return interfaceC3930x0;
                }
                synchronized (C28864h.class) {
                    try {
                        bVar = PARSER;
                        if (bVar == null) {
                            bVar = new AbstractC3929x.b(DEFAULT_INSTANCE);
                            PARSER = bVar;
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
                return bVar;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }
}
