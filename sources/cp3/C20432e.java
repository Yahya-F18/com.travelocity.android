package cp3;

import com.google.protobuf.AbstractC19527x;
import com.google.protobuf.InterfaceC19463b1;
import com.google.protobuf.InterfaceC19516t0;

/* compiled from: CpuMetricReading.java */
/* renamed from: cp3.e */
/* loaded from: classes10.dex */
public final class C20432e extends AbstractC19527x<C20432e, b> implements InterfaceC19516t0 {
    public static final int CLIENT_TIME_US_FIELD_NUMBER = 1;
    private static final C20432e DEFAULT_INSTANCE;
    private static volatile InterfaceC19463b1<C20432e> PARSER = null;
    public static final int SYSTEM_TIME_US_FIELD_NUMBER = 3;
    public static final int USER_TIME_US_FIELD_NUMBER = 2;
    private int bitField0_;
    private long clientTimeUs_;
    private long systemTimeUs_;
    private long userTimeUs_;

    /* compiled from: CpuMetricReading.java */
    /* renamed from: cp3.e$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f70209a;

        static {
            int[] iArr = new int[AbstractC19527x.f.values().length];
            f70209a = iArr;
            try {
                iArr[AbstractC19527x.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f70209a[AbstractC19527x.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f70209a[AbstractC19527x.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f70209a[AbstractC19527x.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f70209a[AbstractC19527x.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f70209a[AbstractC19527x.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f70209a[AbstractC19527x.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* compiled from: CpuMetricReading.java */
    /* renamed from: cp3.e$b */
    public static final class b extends AbstractC19527x.a<C20432e, b> implements InterfaceC19516t0 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        /* renamed from: h */
        public b m59453h(long j14) {
            copyOnWrite();
            ((C20432e) this.instance).m59450l(j14);
            return this;
        }

        /* renamed from: i */
        public b m59454i(long j14) {
            copyOnWrite();
            ((C20432e) this.instance).m59451m(j14);
            return this;
        }

        /* renamed from: j */
        public b m59455j(long j14) {
            copyOnWrite();
            ((C20432e) this.instance).m59452n(j14);
            return this;
        }

        public b() {
            super(C20432e.DEFAULT_INSTANCE);
        }
    }

    static {
        C20432e c20432e = new C20432e();
        DEFAULT_INSTANCE = c20432e;
        AbstractC19527x.registerDefaultInstance(C20432e.class, c20432e);
    }

    /* renamed from: k */
    public static b m59449k() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public void m59450l(long j14) {
        this.bitField0_ |= 1;
        this.clientTimeUs_ = j14;
    }

    public static InterfaceC19463b1<C20432e> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    @Override // com.google.protobuf.AbstractC19527x
    public final Object dynamicMethod(AbstractC19527x.f fVar, Object obj, Object obj2) {
        InterfaceC19463b1 bVar;
        int i14 = a.f70209a[fVar.ordinal()];
        a aVar = null;
        switch (i14) {
            case 1:
                return new C20432e();
            case 2:
                return new b(aVar);
            case 3:
                return AbstractC19527x.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003ဂ\u0002", new Object[]{"bitField0_", "clientTimeUs_", "userTimeUs_", "systemTimeUs_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC19463b1<C20432e> interfaceC19463b1 = PARSER;
                if (interfaceC19463b1 != null) {
                    return interfaceC19463b1;
                }
                synchronized (C20432e.class) {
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
    public final void m59451m(long j14) {
        this.bitField0_ |= 4;
        this.systemTimeUs_ = j14;
    }

    /* renamed from: n */
    public final void m59452n(long j14) {
        this.bitField0_ |= 2;
        this.userTimeUs_ = j14;
    }
}
