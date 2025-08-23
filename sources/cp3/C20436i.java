package cp3;

import com.google.protobuf.AbstractC19527x;
import com.google.protobuf.InterfaceC19463b1;
import cp3.C20430c;

/* compiled from: PerfMetric.java */
/* renamed from: cp3.i */
/* loaded from: classes10.dex */
public final class C20436i extends AbstractC19527x<C20436i, b> implements InterfaceC20437j {
    public static final int APPLICATION_INFO_FIELD_NUMBER = 1;
    private static final C20436i DEFAULT_INSTANCE;
    public static final int GAUGE_METRIC_FIELD_NUMBER = 4;
    public static final int NETWORK_REQUEST_METRIC_FIELD_NUMBER = 3;
    private static volatile InterfaceC19463b1<C20436i> PARSER = null;
    public static final int TRACE_METRIC_FIELD_NUMBER = 2;
    public static final int TRANSPORT_INFO_FIELD_NUMBER = 5;
    private C20430c applicationInfo_;
    private int bitField0_;
    private C20434g gaugeMetric_;
    private C20435h networkRequestMetric_;
    private C20440m traceMetric_;
    private C20441n transportInfo_;

    /* compiled from: PerfMetric.java */
    /* renamed from: cp3.i$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f70234a;

        static {
            int[] iArr = new int[AbstractC19527x.f.values().length];
            f70234a = iArr;
            try {
                iArr[AbstractC19527x.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f70234a[AbstractC19527x.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f70234a[AbstractC19527x.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f70234a[AbstractC19527x.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f70234a[AbstractC19527x.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f70234a[AbstractC19527x.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f70234a[AbstractC19527x.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* compiled from: PerfMetric.java */
    /* renamed from: cp3.i$b */
    public static final class b extends AbstractC19527x.a<C20436i, b> implements InterfaceC20437j {
        public /* synthetic */ b(a aVar) {
            this();
        }

        @Override // cp3.InterfaceC20437j
        /* renamed from: a */
        public C20435h mo59577a() {
            return ((C20436i) this.instance).mo59577a();
        }

        @Override // cp3.InterfaceC20437j
        /* renamed from: c */
        public C20434g mo59578c() {
            return ((C20436i) this.instance).mo59578c();
        }

        @Override // cp3.InterfaceC20437j
        /* renamed from: d */
        public boolean mo59579d() {
            return ((C20436i) this.instance).mo59579d();
        }

        @Override // cp3.InterfaceC20437j
        /* renamed from: e */
        public boolean mo59580e() {
            return ((C20436i) this.instance).mo59580e();
        }

        @Override // cp3.InterfaceC20437j
        /* renamed from: f */
        public boolean mo59581f() {
            return ((C20436i) this.instance).mo59581f();
        }

        @Override // cp3.InterfaceC20437j
        /* renamed from: g */
        public C20440m mo59582g() {
            return ((C20436i) this.instance).mo59582g();
        }

        /* renamed from: h */
        public b m59589h(C20430c.b bVar) {
            copyOnWrite();
            ((C20436i) this.instance).m59585o(bVar.build());
            return this;
        }

        /* renamed from: i */
        public b m59590i(C20434g c20434g) {
            copyOnWrite();
            ((C20436i) this.instance).m59586p(c20434g);
            return this;
        }

        /* renamed from: j */
        public b m59591j(C20435h c20435h) {
            copyOnWrite();
            ((C20436i) this.instance).m59587q(c20435h);
            return this;
        }

        /* renamed from: k */
        public b m59592k(C20440m c20440m) {
            copyOnWrite();
            ((C20436i) this.instance).m59588r(c20440m);
            return this;
        }

        public b() {
            super(C20436i.DEFAULT_INSTANCE);
        }
    }

    static {
        C20436i c20436i = new C20436i();
        DEFAULT_INSTANCE = c20436i;
        AbstractC19527x.registerDefaultInstance(C20436i.class, c20436i);
    }

    /* renamed from: n */
    public static b m59576n() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static InterfaceC19463b1<C20436i> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    @Override // cp3.InterfaceC20437j
    /* renamed from: a */
    public C20435h mo59577a() {
        C20435h c20435h = this.networkRequestMetric_;
        return c20435h == null ? C20435h.m59509z() : c20435h;
    }

    @Override // cp3.InterfaceC20437j
    /* renamed from: c */
    public C20434g mo59578c() {
        C20434g c20434g = this.gaugeMetric_;
        return c20434g == null ? C20434g.m59474r() : c20434g;
    }

    @Override // cp3.InterfaceC20437j
    /* renamed from: d */
    public boolean mo59579d() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // com.google.protobuf.AbstractC19527x
    public final Object dynamicMethod(AbstractC19527x.f fVar, Object obj, Object obj2) {
        InterfaceC19463b1 bVar;
        int i14 = a.f70234a[fVar.ordinal()];
        a aVar = null;
        switch (i14) {
            case 1:
                return new C20436i();
            case 2:
                return new b(aVar);
            case 3:
                return AbstractC19527x.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003\u0005ဉ\u0004", new Object[]{"bitField0_", "applicationInfo_", "traceMetric_", "networkRequestMetric_", "gaugeMetric_", "transportInfo_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC19463b1<C20436i> interfaceC19463b1 = PARSER;
                if (interfaceC19463b1 != null) {
                    return interfaceC19463b1;
                }
                synchronized (C20436i.class) {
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

    @Override // cp3.InterfaceC20437j
    /* renamed from: e */
    public boolean mo59580e() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // cp3.InterfaceC20437j
    /* renamed from: f */
    public boolean mo59581f() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // cp3.InterfaceC20437j
    /* renamed from: g */
    public C20440m mo59582g() {
        C20440m c20440m = this.traceMetric_;
        return c20440m == null ? C20440m.m59608A() : c20440m;
    }

    /* renamed from: l */
    public C20430c m59583l() {
        C20430c c20430c = this.applicationInfo_;
        return c20430c == null ? C20430c.m59422n() : c20430c;
    }

    /* renamed from: m */
    public boolean m59584m() {
        return (this.bitField0_ & 1) != 0;
    }

    /* renamed from: o */
    public final void m59585o(C20430c c20430c) {
        c20430c.getClass();
        this.applicationInfo_ = c20430c;
        this.bitField0_ |= 1;
    }

    /* renamed from: p */
    public final void m59586p(C20434g c20434g) {
        c20434g.getClass();
        this.gaugeMetric_ = c20434g;
        this.bitField0_ |= 8;
    }

    /* renamed from: q */
    public final void m59587q(C20435h c20435h) {
        c20435h.getClass();
        this.networkRequestMetric_ = c20435h;
        this.bitField0_ |= 4;
    }

    /* renamed from: r */
    public final void m59588r(C20440m c20440m) {
        c20440m.getClass();
        this.traceMetric_ = c20440m;
        this.bitField0_ |= 2;
    }
}
