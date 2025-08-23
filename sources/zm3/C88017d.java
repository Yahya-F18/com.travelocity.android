package zm3;

import com.google.crypto.tink.shaded.protobuf.AbstractC19241i;
import com.google.crypto.tink.shaded.protobuf.AbstractC19284y;
import com.google.crypto.tink.shaded.protobuf.C19262p;
import com.google.crypto.tink.shaded.protobuf.InterfaceC19269r0;
import com.google.crypto.tink.shaded.protobuf.InterfaceC19285y0;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;

/* compiled from: AesCtrHmacAeadKey.java */
/* renamed from: zm3.d */
/* loaded from: classes10.dex */
public final class C88017d extends AbstractC19284y<C88017d, b> implements InterfaceC19269r0 {
    public static final int AES_CTR_KEY_FIELD_NUMBER = 2;
    private static final C88017d DEFAULT_INSTANCE;
    public static final int HMAC_KEY_FIELD_NUMBER = 3;
    private static volatile InterfaceC19285y0<C88017d> PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private C88021f aesCtrKey_;
    private C88044v hmacKey_;
    private int version_;

    /* compiled from: AesCtrHmacAeadKey.java */
    /* renamed from: zm3.d$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f364202a;

        static {
            int[] iArr = new int[AbstractC19284y.f.values().length];
            f364202a = iArr;
            try {
                iArr[AbstractC19284y.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f364202a[AbstractC19284y.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f364202a[AbstractC19284y.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f364202a[AbstractC19284y.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f364202a[AbstractC19284y.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f364202a[AbstractC19284y.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f364202a[AbstractC19284y.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* compiled from: AesCtrHmacAeadKey.java */
    /* renamed from: zm3.d$b */
    public static final class b extends AbstractC19284y.a<C88017d, b> implements InterfaceC19269r0 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        /* renamed from: o */
        public b m276865o(C88021f c88021f) {
            m53214i();
            ((C88017d) this.f63766e).m276863L(c88021f);
            return this;
        }

        /* renamed from: p */
        public b m276866p(C88044v c88044v) {
            m53214i();
            ((C88017d) this.f63766e).m276864M(c88044v);
            return this;
        }

        /* renamed from: q */
        public b m276867q(int i14) {
            m53214i();
            ((C88017d) this.f63766e).m276859N(i14);
            return this;
        }

        public b() {
            super(C88017d.DEFAULT_INSTANCE);
        }
    }

    static {
        C88017d c88017d = new C88017d();
        DEFAULT_INSTANCE = c88017d;
        AbstractC19284y.m53189A(C88017d.class, c88017d);
    }

    /* renamed from: J */
    public static b m276857J() {
        return DEFAULT_INSTANCE.m53204i();
    }

    /* renamed from: K */
    public static C88017d m276858K(AbstractC19241i abstractC19241i, C19262p c19262p) throws InvalidProtocolBufferException {
        return (C88017d) AbstractC19284y.m53197v(DEFAULT_INSTANCE, abstractC19241i, c19262p);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N */
    public void m276859N(int i14) {
        this.version_ = i14;
    }

    /* renamed from: G */
    public C88021f m276860G() {
        C88021f c88021f = this.aesCtrKey_;
        return c88021f == null ? C88021f.m276912G() : c88021f;
    }

    /* renamed from: H */
    public C88044v m276861H() {
        C88044v c88044v = this.hmacKey_;
        return c88044v == null ? C88044v.m277070G() : c88044v;
    }

    /* renamed from: I */
    public int m276862I() {
        return this.version_;
    }

    /* renamed from: L */
    public final void m276863L(C88021f c88021f) {
        c88021f.getClass();
        this.aesCtrKey_ = c88021f;
    }

    /* renamed from: M */
    public final void m276864M(C88044v c88044v) {
        c88044v.getClass();
        this.hmacKey_ = c88044v;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19284y
    /* renamed from: l */
    public final Object mo53207l(AbstractC19284y.f fVar, Object obj, Object obj2) {
        InterfaceC19285y0 bVar;
        int i14 = a.f364202a[fVar.ordinal()];
        a aVar = null;
        switch (i14) {
            case 1:
                return new C88017d();
            case 2:
                return new b(aVar);
            case 3:
                return AbstractC19284y.m53196u(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\t", new Object[]{"version_", "aesCtrKey_", "hmacKey_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC19285y0<C88017d> interfaceC19285y0 = PARSER;
                if (interfaceC19285y0 != null) {
                    return interfaceC19285y0;
                }
                synchronized (C88017d.class) {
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
