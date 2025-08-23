package zm3;

import com.google.crypto.tink.shaded.protobuf.AbstractC19241i;
import com.google.crypto.tink.shaded.protobuf.AbstractC19284y;
import com.google.crypto.tink.shaded.protobuf.C19262p;
import com.google.crypto.tink.shaded.protobuf.InterfaceC19269r0;
import com.google.crypto.tink.shaded.protobuf.InterfaceC19285y0;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;

/* compiled from: KmsEnvelopeAeadKey.java */
/* renamed from: zm3.g0 */
/* loaded from: classes10.dex */
public final class C88024g0 extends AbstractC19284y<C88024g0, b> implements InterfaceC19269r0 {
    private static final C88024g0 DEFAULT_INSTANCE;
    public static final int PARAMS_FIELD_NUMBER = 2;
    private static volatile InterfaceC19285y0<C88024g0> PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private C88026h0 params_;
    private int version_;

    /* compiled from: KmsEnvelopeAeadKey.java */
    /* renamed from: zm3.g0$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f364209a;

        static {
            int[] iArr = new int[AbstractC19284y.f.values().length];
            f364209a = iArr;
            try {
                iArr[AbstractC19284y.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f364209a[AbstractC19284y.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f364209a[AbstractC19284y.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f364209a[AbstractC19284y.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f364209a[AbstractC19284y.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f364209a[AbstractC19284y.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f364209a[AbstractC19284y.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* compiled from: KmsEnvelopeAeadKey.java */
    /* renamed from: zm3.g0$b */
    public static final class b extends AbstractC19284y.a<C88024g0, b> implements InterfaceC19269r0 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        /* renamed from: o */
        public b m276942o(C88026h0 c88026h0) {
            m53214i();
            ((C88024g0) this.f63766e).m276941J(c88026h0);
            return this;
        }

        /* renamed from: p */
        public b m276943p(int i14) {
            m53214i();
            ((C88024g0) this.f63766e).m276938K(i14);
            return this;
        }

        public b() {
            super(C88024g0.DEFAULT_INSTANCE);
        }
    }

    static {
        C88024g0 c88024g0 = new C88024g0();
        DEFAULT_INSTANCE = c88024g0;
        AbstractC19284y.m53189A(C88024g0.class, c88024g0);
    }

    /* renamed from: H */
    public static b m276936H() {
        return DEFAULT_INSTANCE.m53204i();
    }

    /* renamed from: I */
    public static C88024g0 m276937I(AbstractC19241i abstractC19241i, C19262p c19262p) throws InvalidProtocolBufferException {
        return (C88024g0) AbstractC19284y.m53197v(DEFAULT_INSTANCE, abstractC19241i, c19262p);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K */
    public void m276938K(int i14) {
        this.version_ = i14;
    }

    /* renamed from: F */
    public C88026h0 m276939F() {
        C88026h0 c88026h0 = this.params_;
        return c88026h0 == null ? C88026h0.m276948D() : c88026h0;
    }

    /* renamed from: G */
    public int m276940G() {
        return this.version_;
    }

    /* renamed from: J */
    public final void m276941J(C88026h0 c88026h0) {
        c88026h0.getClass();
        this.params_ = c88026h0;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19284y
    /* renamed from: l */
    public final Object mo53207l(AbstractC19284y.f fVar, Object obj, Object obj2) {
        InterfaceC19285y0 bVar;
        int i14 = a.f364209a[fVar.ordinal()];
        a aVar = null;
        switch (i14) {
            case 1:
                return new C88024g0();
            case 2:
                return new b(aVar);
            case 3:
                return AbstractC19284y.m53196u(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\t", new Object[]{"version_", "params_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC19285y0<C88024g0> interfaceC19285y0 = PARSER;
                if (interfaceC19285y0 != null) {
                    return interfaceC19285y0;
                }
                synchronized (C88024g0.class) {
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
