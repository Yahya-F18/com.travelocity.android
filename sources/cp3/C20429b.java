package cp3;

import com.google.protobuf.AbstractC19527x;
import com.google.protobuf.InterfaceC19463b1;
import com.google.protobuf.InterfaceC19516t0;

/* compiled from: AndroidMemoryReading.java */
/* renamed from: cp3.b */
/* loaded from: classes10.dex */
public final class C20429b extends AbstractC19527x<C20429b, b> implements InterfaceC19516t0 {
    public static final int CLIENT_TIME_US_FIELD_NUMBER = 1;
    private static final C20429b DEFAULT_INSTANCE;
    private static volatile InterfaceC19463b1<C20429b> PARSER = null;
    public static final int USED_APP_JAVA_HEAP_MEMORY_KB_FIELD_NUMBER = 2;
    private int bitField0_;
    private long clientTimeUs_;
    private int usedAppJavaHeapMemoryKb_;

    /* compiled from: AndroidMemoryReading.java */
    /* renamed from: cp3.b$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f70198a;

        static {
            int[] iArr = new int[AbstractC19527x.f.values().length];
            f70198a = iArr;
            try {
                iArr[AbstractC19527x.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f70198a[AbstractC19527x.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f70198a[AbstractC19527x.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f70198a[AbstractC19527x.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f70198a[AbstractC19527x.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f70198a[AbstractC19527x.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f70198a[AbstractC19527x.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* compiled from: AndroidMemoryReading.java */
    /* renamed from: cp3.b$b */
    public static final class b extends AbstractC19527x.a<C20429b, b> implements InterfaceC19516t0 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        /* renamed from: h */
        public b m59414h(long j14) {
            copyOnWrite();
            ((C20429b) this.instance).m59412k(j14);
            return this;
        }

        /* renamed from: i */
        public b m59415i(int i14) {
            copyOnWrite();
            ((C20429b) this.instance).m59413l(i14);
            return this;
        }

        public b() {
            super(C20429b.DEFAULT_INSTANCE);
        }
    }

    static {
        C20429b c20429b = new C20429b();
        DEFAULT_INSTANCE = c20429b;
        AbstractC19527x.registerDefaultInstance(C20429b.class, c20429b);
    }

    /* renamed from: j */
    public static b m59411j() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static InterfaceC19463b1<C20429b> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    @Override // com.google.protobuf.AbstractC19527x
    public final Object dynamicMethod(AbstractC19527x.f fVar, Object obj, Object obj2) {
        InterfaceC19463b1 bVar;
        int i14 = a.f70198a[fVar.ordinal()];
        a aVar = null;
        switch (i14) {
            case 1:
                return new C20429b();
            case 2:
                return new b(aVar);
            case 3:
                return AbstractC19527x.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002င\u0001", new Object[]{"bitField0_", "clientTimeUs_", "usedAppJavaHeapMemoryKb_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC19463b1<C20429b> interfaceC19463b1 = PARSER;
                if (interfaceC19463b1 != null) {
                    return interfaceC19463b1;
                }
                synchronized (C20429b.class) {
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

    /* renamed from: k */
    public final void m59412k(long j14) {
        this.bitField0_ |= 1;
        this.clientTimeUs_ = j14;
    }

    /* renamed from: l */
    public final void m59413l(int i14) {
        this.bitField0_ |= 2;
        this.usedAppJavaHeapMemoryKb_ = i14;
    }
}
