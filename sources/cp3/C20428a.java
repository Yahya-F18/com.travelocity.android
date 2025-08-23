package cp3;

import com.google.protobuf.AbstractC19527x;
import com.google.protobuf.InterfaceC19463b1;
import com.google.protobuf.InterfaceC19516t0;

/* compiled from: AndroidApplicationInfo.java */
/* renamed from: cp3.a */
/* loaded from: classes10.dex */
public final class C20428a extends AbstractC19527x<C20428a, b> implements InterfaceC19516t0 {
    private static final C20428a DEFAULT_INSTANCE;
    public static final int PACKAGE_NAME_FIELD_NUMBER = 1;
    private static volatile InterfaceC19463b1<C20428a> PARSER = null;
    public static final int SDK_VERSION_FIELD_NUMBER = 2;
    public static final int VERSION_NAME_FIELD_NUMBER = 3;
    private int bitField0_;
    private String packageName_ = "";
    private String sdkVersion_ = "";
    private String versionName_ = "";

    /* compiled from: AndroidApplicationInfo.java */
    /* renamed from: cp3.a$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f70197a;

        static {
            int[] iArr = new int[AbstractC19527x.f.values().length];
            f70197a = iArr;
            try {
                iArr[AbstractC19527x.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f70197a[AbstractC19527x.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f70197a[AbstractC19527x.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f70197a[AbstractC19527x.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f70197a[AbstractC19527x.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f70197a[AbstractC19527x.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f70197a[AbstractC19527x.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* compiled from: AndroidApplicationInfo.java */
    /* renamed from: cp3.a$b */
    public static final class b extends AbstractC19527x.a<C20428a, b> implements InterfaceC19516t0 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        /* renamed from: h */
        public b m59405h(String str) {
            copyOnWrite();
            ((C20428a) this.instance).m59402o(str);
            return this;
        }

        /* renamed from: i */
        public b m59406i(String str) {
            copyOnWrite();
            ((C20428a) this.instance).m59403p(str);
            return this;
        }

        /* renamed from: j */
        public b m59407j(String str) {
            copyOnWrite();
            ((C20428a) this.instance).m59404q(str);
            return this;
        }

        public b() {
            super(C20428a.DEFAULT_INSTANCE);
        }
    }

    static {
        C20428a c20428a = new C20428a();
        DEFAULT_INSTANCE = c20428a;
        AbstractC19527x.registerDefaultInstance(C20428a.class, c20428a);
    }

    /* renamed from: k */
    public static C20428a m59398k() {
        return DEFAULT_INSTANCE;
    }

    /* renamed from: n */
    public static b m59399n() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static InterfaceC19463b1<C20428a> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    @Override // com.google.protobuf.AbstractC19527x
    public final Object dynamicMethod(AbstractC19527x.f fVar, Object obj, Object obj2) {
        InterfaceC19463b1 bVar;
        int i14 = a.f70197a[fVar.ordinal()];
        a aVar = null;
        switch (i14) {
            case 1:
                return new C20428a();
            case 2:
                return new b(aVar);
            case 3:
                return AbstractC19527x.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002", new Object[]{"bitField0_", "packageName_", "sdkVersion_", "versionName_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC19463b1<C20428a> interfaceC19463b1 = PARSER;
                if (interfaceC19463b1 != null) {
                    return interfaceC19463b1;
                }
                synchronized (C20428a.class) {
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
    public boolean m59400l() {
        return (this.bitField0_ & 1) != 0;
    }

    /* renamed from: m */
    public boolean m59401m() {
        return (this.bitField0_ & 2) != 0;
    }

    /* renamed from: o */
    public final void m59402o(String str) {
        str.getClass();
        this.bitField0_ |= 1;
        this.packageName_ = str;
    }

    /* renamed from: p */
    public final void m59403p(String str) {
        str.getClass();
        this.bitField0_ |= 2;
        this.sdkVersion_ = str;
    }

    /* renamed from: q */
    public final void m59404q(String str) {
        str.getClass();
        this.bitField0_ |= 4;
        this.versionName_ = str;
    }
}
