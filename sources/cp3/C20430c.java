package cp3;

import com.google.protobuf.AbstractC19527x;
import com.google.protobuf.C19492l0;
import com.google.protobuf.C19495m0;
import com.google.protobuf.C19523v1;
import com.google.protobuf.InterfaceC19463b1;
import com.google.protobuf.InterfaceC19516t0;
import cp3.C20428a;
import java.util.Map;

/* compiled from: ApplicationInfo.java */
/* renamed from: cp3.c */
/* loaded from: classes10.dex */
public final class C20430c extends AbstractC19527x<C20430c, b> implements InterfaceC19516t0 {
    public static final int ANDROID_APP_INFO_FIELD_NUMBER = 3;
    public static final int APPLICATION_PROCESS_STATE_FIELD_NUMBER = 5;
    public static final int APP_INSTANCE_ID_FIELD_NUMBER = 2;
    public static final int CUSTOM_ATTRIBUTES_FIELD_NUMBER = 6;
    private static final C20430c DEFAULT_INSTANCE;
    public static final int GOOGLE_APP_ID_FIELD_NUMBER = 1;
    private static volatile InterfaceC19463b1<C20430c> PARSER;
    private C20428a androidAppInfo_;
    private int applicationProcessState_;
    private int bitField0_;
    private C19495m0<String, String> customAttributes_ = C19495m0.m54634e();
    private String googleAppId_ = "";
    private String appInstanceId_ = "";

    /* compiled from: ApplicationInfo.java */
    /* renamed from: cp3.c$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f70199a;

        static {
            int[] iArr = new int[AbstractC19527x.f.values().length];
            f70199a = iArr;
            try {
                iArr[AbstractC19527x.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f70199a[AbstractC19527x.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f70199a[AbstractC19527x.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f70199a[AbstractC19527x.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f70199a[AbstractC19527x.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f70199a[AbstractC19527x.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f70199a[AbstractC19527x.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* compiled from: ApplicationInfo.java */
    /* renamed from: cp3.c$b */
    public static final class b extends AbstractC19527x.a<C20430c, b> implements InterfaceC19516t0 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        /* renamed from: h */
        public boolean m59435h() {
            return ((C20430c) this.instance).m59427q();
        }

        /* renamed from: i */
        public b m59436i(Map<String, String> map) {
            copyOnWrite();
            ((C20430c) this.instance).m59425o().putAll(map);
            return this;
        }

        /* renamed from: j */
        public b m59437j(C20428a.b bVar) {
            copyOnWrite();
            ((C20430c) this.instance).m59431v(bVar.build());
            return this;
        }

        /* renamed from: k */
        public b m59438k(String str) {
            copyOnWrite();
            ((C20430c) this.instance).m59432w(str);
            return this;
        }

        /* renamed from: l */
        public b m59439l(EnumC20431d enumC20431d) {
            copyOnWrite();
            ((C20430c) this.instance).m59433x(enumC20431d);
            return this;
        }

        /* renamed from: m */
        public b m59440m(String str) {
            copyOnWrite();
            ((C20430c) this.instance).m59434y(str);
            return this;
        }

        public b() {
            super(C20430c.DEFAULT_INSTANCE);
        }
    }

    /* compiled from: ApplicationInfo.java */
    /* renamed from: cp3.c$c */
    public static final class c {

        /* renamed from: a */
        public static final C19492l0<String, String> f70200a;

        static {
            C19523v1.b bVar = C19523v1.b.f64700n;
            f70200a = C19492l0.m54570d(bVar, "", bVar, "");
        }
    }

    static {
        C20430c c20430c = new C20430c();
        DEFAULT_INSTANCE = c20430c;
        AbstractC19527x.registerDefaultInstance(C20430c.class, c20430c);
    }

    /* renamed from: n */
    public static C20430c m59422n() {
        return DEFAULT_INSTANCE;
    }

    public static InterfaceC19463b1<C20430c> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* renamed from: u */
    public static b m59423u() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    @Override // com.google.protobuf.AbstractC19527x
    public final Object dynamicMethod(AbstractC19527x.f fVar, Object obj, Object obj2) {
        InterfaceC19463b1 bVar;
        int i14 = a.f70199a[fVar.ordinal()];
        a aVar = null;
        switch (i14) {
            case 1:
                return new C20430c();
            case 2:
                return new b(aVar);
            case 3:
                return AbstractC19527x.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0005\u0000\u0001\u0001\u0006\u0005\u0001\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဉ\u0002\u0005᠌\u0003\u00062", new Object[]{"bitField0_", "googleAppId_", "appInstanceId_", "androidAppInfo_", "applicationProcessState_", EnumC20431d.m59443i(), "customAttributes_", c.f70200a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC19463b1<C20430c> interfaceC19463b1 = PARSER;
                if (interfaceC19463b1 != null) {
                    return interfaceC19463b1;
                }
                synchronized (C20430c.class) {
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

    /* renamed from: m */
    public C20428a m59424m() {
        C20428a c20428a = this.androidAppInfo_;
        return c20428a == null ? C20428a.m59398k() : c20428a;
    }

    /* renamed from: o */
    public final Map<String, String> m59425o() {
        return m59430t();
    }

    /* renamed from: p */
    public boolean m59426p() {
        return (this.bitField0_ & 4) != 0;
    }

    /* renamed from: q */
    public boolean m59427q() {
        return (this.bitField0_ & 2) != 0;
    }

    /* renamed from: r */
    public boolean m59428r() {
        return (this.bitField0_ & 8) != 0;
    }

    /* renamed from: s */
    public boolean m59429s() {
        return (this.bitField0_ & 1) != 0;
    }

    /* renamed from: t */
    public final C19495m0<String, String> m59430t() {
        if (!this.customAttributes_.m54638j()) {
            this.customAttributes_ = this.customAttributes_.m54641p();
        }
        return this.customAttributes_;
    }

    /* renamed from: v */
    public final void m59431v(C20428a c20428a) {
        c20428a.getClass();
        this.androidAppInfo_ = c20428a;
        this.bitField0_ |= 4;
    }

    /* renamed from: w */
    public final void m59432w(String str) {
        str.getClass();
        this.bitField0_ |= 2;
        this.appInstanceId_ = str;
    }

    /* renamed from: x */
    public final void m59433x(EnumC20431d enumC20431d) {
        this.applicationProcessState_ = enumC20431d.getNumber();
        this.bitField0_ |= 8;
    }

    /* renamed from: y */
    public final void m59434y(String str) {
        str.getClass();
        this.bitField0_ |= 1;
        this.googleAppId_ = str;
    }
}
