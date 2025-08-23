package zm3;

import com.google.crypto.tink.shaded.protobuf.AbstractC19241i;
import com.google.crypto.tink.shaded.protobuf.AbstractC19284y;
import com.google.crypto.tink.shaded.protobuf.C19262p;
import com.google.crypto.tink.shaded.protobuf.InterfaceC19269r0;
import com.google.crypto.tink.shaded.protobuf.InterfaceC19285y0;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;

/* compiled from: AesSivKeyFormat.java */
/* renamed from: zm3.q */
/* loaded from: classes10.dex */
public final class C88039q extends AbstractC19284y<C88039q, b> implements InterfaceC19269r0 {
    private static final C88039q DEFAULT_INSTANCE;
    public static final int KEY_SIZE_FIELD_NUMBER = 1;
    private static volatile InterfaceC19285y0<C88039q> PARSER;
    private int keySize_;

    /* compiled from: AesSivKeyFormat.java */
    /* renamed from: zm3.q$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f364232a;

        static {
            int[] iArr = new int[AbstractC19284y.f.values().length];
            f364232a = iArr;
            try {
                iArr[AbstractC19284y.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f364232a[AbstractC19284y.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f364232a[AbstractC19284y.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f364232a[AbstractC19284y.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f364232a[AbstractC19284y.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f364232a[AbstractC19284y.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f364232a[AbstractC19284y.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* compiled from: AesSivKeyFormat.java */
    /* renamed from: zm3.q$b */
    public static final class b extends AbstractC19284y.a<C88039q, b> implements InterfaceC19269r0 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        /* renamed from: o */
        public b m277040o(int i14) {
            m53214i();
            ((C88039q) this.f63766e).m277038H(i14);
            return this;
        }

        public b() {
            super(C88039q.DEFAULT_INSTANCE);
        }
    }

    static {
        C88039q c88039q = new C88039q();
        DEFAULT_INSTANCE = c88039q;
        AbstractC19284y.m53189A(C88039q.class, c88039q);
    }

    /* renamed from: F */
    public static b m277036F() {
        return DEFAULT_INSTANCE.m53204i();
    }

    /* renamed from: G */
    public static C88039q m277037G(AbstractC19241i abstractC19241i, C19262p c19262p) throws InvalidProtocolBufferException {
        return (C88039q) AbstractC19284y.m53197v(DEFAULT_INSTANCE, abstractC19241i, c19262p);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H */
    public void m277038H(int i14) {
        this.keySize_ = i14;
    }

    /* renamed from: E */
    public int m277039E() {
        return this.keySize_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19284y
    /* renamed from: l */
    public final Object mo53207l(AbstractC19284y.f fVar, Object obj, Object obj2) {
        InterfaceC19285y0 bVar;
        int i14 = a.f364232a[fVar.ordinal()];
        a aVar = null;
        switch (i14) {
            case 1:
                return new C88039q();
            case 2:
                return new b(aVar);
            case 3:
                return AbstractC19284y.m53196u(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u000b", new Object[]{"keySize_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC19285y0<C88039q> interfaceC19285y0 = PARSER;
                if (interfaceC19285y0 != null) {
                    return interfaceC19285y0;
                }
                synchronized (C88039q.class) {
                    try {
                        bVar = PARSER;
                        if (bVar == null) {
                            bVar = new AbstractC19284y.b(DEFAULT_INSTANCE);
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
