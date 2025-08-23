package cp3;

import com.google.protobuf.AbstractC19527x;
import com.google.protobuf.C19531z;
import com.google.protobuf.InterfaceC19463b1;
import com.google.protobuf.InterfaceC19516t0;

/* compiled from: TransportInfo.java */
/* renamed from: cp3.n */
/* loaded from: classes10.dex */
public final class C20441n extends AbstractC19527x<C20441n, b> implements InterfaceC19516t0 {
    private static final C20441n DEFAULT_INSTANCE;
    public static final int DISPATCH_DESTINATION_FIELD_NUMBER = 1;
    private static volatile InterfaceC19463b1<C20441n> PARSER;
    private int bitField0_;
    private int dispatchDestination_;

    /* compiled from: TransportInfo.java */
    /* renamed from: cp3.n$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f70245a;

        static {
            int[] iArr = new int[AbstractC19527x.f.values().length];
            f70245a = iArr;
            try {
                iArr[AbstractC19527x.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f70245a[AbstractC19527x.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f70245a[AbstractC19527x.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f70245a[AbstractC19527x.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f70245a[AbstractC19527x.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f70245a[AbstractC19527x.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f70245a[AbstractC19527x.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* compiled from: TransportInfo.java */
    /* renamed from: cp3.n$b */
    public static final class b extends AbstractC19527x.a<C20441n, b> implements InterfaceC19516t0 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b() {
            super(C20441n.DEFAULT_INSTANCE);
        }
    }

    /* compiled from: TransportInfo.java */
    /* renamed from: cp3.n$c */
    public enum c implements C19531z.c {
        SOURCE_UNKNOWN(0),
        FL_LEGACY_V1(1);


        /* renamed from: g */
        public static final C19531z.d<c> f70248g = new a();

        /* renamed from: d */
        public final int f70250d;

        /* compiled from: TransportInfo.java */
        /* renamed from: cp3.n$c$a */
        public class a implements C19531z.d<c> {
            @Override // com.google.protobuf.C19531z.d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public c findValueByNumber(int i14) {
                return c.m59655b(i14);
            }
        }

        /* compiled from: TransportInfo.java */
        /* renamed from: cp3.n$c$b */
        public static final class b implements C19531z.e {

            /* renamed from: a */
            public static final C19531z.e f70251a = new b();

            @Override // com.google.protobuf.C19531z.e
            public boolean isInRange(int i14) {
                return c.m59655b(i14) != null;
            }
        }

        c(int i14) {
            this.f70250d = i14;
        }

        /* renamed from: b */
        public static c m59655b(int i14) {
            if (i14 == 0) {
                return SOURCE_UNKNOWN;
            }
            if (i14 != 1) {
                return null;
            }
            return FL_LEGACY_V1;
        }

        /* renamed from: i */
        public static C19531z.e m59656i() {
            return b.f70251a;
        }

        @Override // com.google.protobuf.C19531z.c
        public final int getNumber() {
            return this.f70250d;
        }
    }

    static {
        C20441n c20441n = new C20441n();
        DEFAULT_INSTANCE = c20441n;
        AbstractC19527x.registerDefaultInstance(C20441n.class, c20441n);
    }

    public static InterfaceC19463b1<C20441n> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    @Override // com.google.protobuf.AbstractC19527x
    public final Object dynamicMethod(AbstractC19527x.f fVar, Object obj, Object obj2) {
        InterfaceC19463b1 bVar;
        int i14 = a.f70245a[fVar.ordinal()];
        a aVar = null;
        switch (i14) {
            case 1:
                return new C20441n();
            case 2:
                return new b(aVar);
            case 3:
                return AbstractC19527x.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"bitField0_", "dispatchDestination_", c.m59656i()});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC19463b1<C20441n> interfaceC19463b1 = PARSER;
                if (interfaceC19463b1 != null) {
                    return interfaceC19463b1;
                }
                synchronized (C20441n.class) {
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
}
