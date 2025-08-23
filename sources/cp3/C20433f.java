package cp3;

import com.google.protobuf.AbstractC19527x;
import com.google.protobuf.InterfaceC19463b1;
import com.google.protobuf.InterfaceC19516t0;

/* compiled from: GaugeMetadata.java */
/* renamed from: cp3.f */
/* loaded from: classes10.dex */
public final class C20433f extends AbstractC19527x<C20433f, b> implements InterfaceC19516t0 {
    public static final int CPU_CLOCK_RATE_KHZ_FIELD_NUMBER = 2;
    public static final int CPU_PROCESSOR_COUNT_FIELD_NUMBER = 6;
    private static final C20433f DEFAULT_INSTANCE;
    public static final int DEVICE_RAM_SIZE_KB_FIELD_NUMBER = 3;
    public static final int MAX_APP_JAVA_HEAP_MEMORY_KB_FIELD_NUMBER = 4;
    public static final int MAX_ENCOURAGED_APP_JAVA_HEAP_MEMORY_KB_FIELD_NUMBER = 5;
    private static volatile InterfaceC19463b1<C20433f> PARSER = null;
    public static final int PROCESS_NAME_FIELD_NUMBER = 1;
    private int bitField0_;
    private int cpuClockRateKhz_;
    private int cpuProcessorCount_;
    private int deviceRamSizeKb_;
    private int maxAppJavaHeapMemoryKb_;
    private int maxEncouragedAppJavaHeapMemoryKb_;
    private String processName_ = "";

    /* compiled from: GaugeMetadata.java */
    /* renamed from: cp3.f$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f70210a;

        static {
            int[] iArr = new int[AbstractC19527x.f.values().length];
            f70210a = iArr;
            try {
                iArr[AbstractC19527x.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f70210a[AbstractC19527x.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f70210a[AbstractC19527x.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f70210a[AbstractC19527x.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f70210a[AbstractC19527x.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f70210a[AbstractC19527x.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f70210a[AbstractC19527x.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* compiled from: GaugeMetadata.java */
    /* renamed from: cp3.f$b */
    public static final class b extends AbstractC19527x.a<C20433f, b> implements InterfaceC19516t0 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        /* renamed from: h */
        public b m59466h(int i14) {
            copyOnWrite();
            ((C20433f) this.instance).m59463n(i14);
            return this;
        }

        /* renamed from: i */
        public b m59467i(int i14) {
            copyOnWrite();
            ((C20433f) this.instance).m59464o(i14);
            return this;
        }

        /* renamed from: j */
        public b m59468j(int i14) {
            copyOnWrite();
            ((C20433f) this.instance).m59465p(i14);
            return this;
        }

        public b() {
            super(C20433f.DEFAULT_INSTANCE);
        }
    }

    static {
        C20433f c20433f = new C20433f();
        DEFAULT_INSTANCE = c20433f;
        AbstractC19527x.registerDefaultInstance(C20433f.class, c20433f);
    }

    /* renamed from: k */
    public static C20433f m59460k() {
        return DEFAULT_INSTANCE;
    }

    /* renamed from: m */
    public static b m59461m() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static InterfaceC19463b1<C20433f> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    @Override // com.google.protobuf.AbstractC19527x
    public final Object dynamicMethod(AbstractC19527x.f fVar, Object obj, Object obj2) {
        InterfaceC19463b1 bVar;
        int i14 = a.f70210a[fVar.ordinal()];
        a aVar = null;
        switch (i14) {
            case 1:
                return new C20433f();
            case 2:
                return new b(aVar);
            case 3:
                return AbstractC19527x.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဈ\u0000\u0002င\u0001\u0003င\u0003\u0004င\u0004\u0005င\u0005\u0006င\u0002", new Object[]{"bitField0_", "processName_", "cpuClockRateKhz_", "deviceRamSizeKb_", "maxAppJavaHeapMemoryKb_", "maxEncouragedAppJavaHeapMemoryKb_", "cpuProcessorCount_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC19463b1<C20433f> interfaceC19463b1 = PARSER;
                if (interfaceC19463b1 != null) {
                    return interfaceC19463b1;
                }
                synchronized (C20433f.class) {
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
    public boolean m59462l() {
        return (this.bitField0_ & 16) != 0;
    }

    /* renamed from: n */
    public final void m59463n(int i14) {
        this.bitField0_ |= 8;
        this.deviceRamSizeKb_ = i14;
    }

    /* renamed from: o */
    public final void m59464o(int i14) {
        this.bitField0_ |= 16;
        this.maxAppJavaHeapMemoryKb_ = i14;
    }

    /* renamed from: p */
    public final void m59465p(int i14) {
        this.bitField0_ |= 32;
        this.maxEncouragedAppJavaHeapMemoryKb_ = i14;
    }
}
