package cp3;

import com.google.protobuf.AbstractC19527x;
import com.google.protobuf.C19531z;
import com.google.protobuf.InterfaceC19463b1;
import com.google.protobuf.InterfaceC19516t0;

/* compiled from: GaugeMetric.java */
/* renamed from: cp3.g */
/* loaded from: classes10.dex */
public final class C20434g extends AbstractC19527x<C20434g, b> implements InterfaceC19516t0 {
    public static final int ANDROID_MEMORY_READINGS_FIELD_NUMBER = 4;
    public static final int CPU_METRIC_READINGS_FIELD_NUMBER = 2;
    private static final C20434g DEFAULT_INSTANCE;
    public static final int GAUGE_METADATA_FIELD_NUMBER = 3;
    private static volatile InterfaceC19463b1<C20434g> PARSER = null;
    public static final int SESSION_ID_FIELD_NUMBER = 1;
    private int bitField0_;
    private C20433f gaugeMetadata_;
    private String sessionId_ = "";
    private C19531z.i<C20432e> cpuMetricReadings_ = AbstractC19527x.emptyProtobufList();
    private C19531z.i<C20429b> androidMemoryReadings_ = AbstractC19527x.emptyProtobufList();

    /* compiled from: GaugeMetric.java */
    /* renamed from: cp3.g$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f70211a;

        static {
            int[] iArr = new int[AbstractC19527x.f.values().length];
            f70211a = iArr;
            try {
                iArr[AbstractC19527x.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f70211a[AbstractC19527x.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f70211a[AbstractC19527x.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f70211a[AbstractC19527x.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f70211a[AbstractC19527x.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f70211a[AbstractC19527x.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f70211a[AbstractC19527x.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* compiled from: GaugeMetric.java */
    /* renamed from: cp3.g$b */
    public static final class b extends AbstractC19527x.a<C20434g, b> implements InterfaceC19516t0 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        /* renamed from: h */
        public b m59487h(C20429b c20429b) {
            copyOnWrite();
            ((C20434g) this.instance).m59476l(c20429b);
            return this;
        }

        /* renamed from: i */
        public b m59488i(C20432e c20432e) {
            copyOnWrite();
            ((C20434g) this.instance).m59477m(c20432e);
            return this;
        }

        /* renamed from: j */
        public b m59489j(C20433f c20433f) {
            copyOnWrite();
            ((C20434g) this.instance).m59485w(c20433f);
            return this;
        }

        /* renamed from: k */
        public b m59490k(String str) {
            copyOnWrite();
            ((C20434g) this.instance).m59486x(str);
            return this;
        }

        public b() {
            super(C20434g.DEFAULT_INSTANCE);
        }
    }

    static {
        C20434g c20434g = new C20434g();
        DEFAULT_INSTANCE = c20434g;
        AbstractC19527x.registerDefaultInstance(C20434g.class, c20434g);
    }

    public static InterfaceC19463b1<C20434g> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* renamed from: r */
    public static C20434g m59474r() {
        return DEFAULT_INSTANCE;
    }

    /* renamed from: v */
    public static b m59475v() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    @Override // com.google.protobuf.AbstractC19527x
    public final Object dynamicMethod(AbstractC19527x.f fVar, Object obj, Object obj2) {
        InterfaceC19463b1 bVar;
        int i14 = a.f70211a[fVar.ordinal()];
        a aVar = null;
        switch (i14) {
            case 1:
                return new C20434g();
            case 2:
                return new b(aVar);
            case 3:
                return AbstractC19527x.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဈ\u0000\u0002\u001b\u0003ဉ\u0001\u0004\u001b", new Object[]{"bitField0_", "sessionId_", "cpuMetricReadings_", C20432e.class, "gaugeMetadata_", "androidMemoryReadings_", C20429b.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC19463b1<C20434g> interfaceC19463b1 = PARSER;
                if (interfaceC19463b1 != null) {
                    return interfaceC19463b1;
                }
                synchronized (C20434g.class) {
                    try {
                        bVar = PARSER;
                        if (bVar == null) {
                            bVar = new AbstractC19527x.b(DEFAULT_INSTANCE);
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

    /* renamed from: l */
    public final void m59476l(C20429b c20429b) {
        c20429b.getClass();
        m59478n();
        this.androidMemoryReadings_.add(c20429b);
    }

    /* renamed from: m */
    public final void m59477m(C20432e c20432e) {
        c20432e.getClass();
        m59479o();
        this.cpuMetricReadings_.add(c20432e);
    }

    /* renamed from: n */
    public final void m59478n() {
        C19531z.i<C20429b> iVar = this.androidMemoryReadings_;
        if (iVar.mo54176g()) {
            return;
        }
        this.androidMemoryReadings_ = AbstractC19527x.mutableCopy(iVar);
    }

    /* renamed from: o */
    public final void m59479o() {
        C19531z.i<C20432e> iVar = this.cpuMetricReadings_;
        if (iVar.mo54176g()) {
            return;
        }
        this.cpuMetricReadings_ = AbstractC19527x.mutableCopy(iVar);
    }

    /* renamed from: p */
    public int m59480p() {
        return this.androidMemoryReadings_.size();
    }

    /* renamed from: q */
    public int m59481q() {
        return this.cpuMetricReadings_.size();
    }

    /* renamed from: s */
    public C20433f m59482s() {
        C20433f c20433f = this.gaugeMetadata_;
        return c20433f == null ? C20433f.m59460k() : c20433f;
    }

    /* renamed from: t */
    public boolean m59483t() {
        return (this.bitField0_ & 2) != 0;
    }

    /* renamed from: u */
    public boolean m59484u() {
        return (this.bitField0_ & 1) != 0;
    }

    /* renamed from: w */
    public final void m59485w(C20433f c20433f) {
        c20433f.getClass();
        this.gaugeMetadata_ = c20433f;
        this.bitField0_ |= 2;
    }

    /* renamed from: x */
    public final void m59486x(String str) {
        str.getClass();
        this.bitField0_ |= 1;
        this.sessionId_ = str;
    }
}
