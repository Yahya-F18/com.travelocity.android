package zm3;

import com.google.crypto.tink.shaded.protobuf.AbstractC19241i;
import com.google.crypto.tink.shaded.protobuf.AbstractC19284y;
import com.google.crypto.tink.shaded.protobuf.C19262p;
import com.google.crypto.tink.shaded.protobuf.InterfaceC19269r0;
import com.google.crypto.tink.shaded.protobuf.InterfaceC19285y0;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;

/* compiled from: AesCtrKey.java */
/* renamed from: zm3.f */
/* loaded from: classes10.dex */
public final class C88021f extends AbstractC19284y<C88021f, b> implements InterfaceC19269r0 {
    private static final C88021f DEFAULT_INSTANCE;
    public static final int KEY_VALUE_FIELD_NUMBER = 3;
    public static final int PARAMS_FIELD_NUMBER = 2;
    private static volatile InterfaceC19285y0<C88021f> PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private AbstractC19241i keyValue_ = AbstractC19241i.f63507e;
    private C88025h params_;
    private int version_;

    /* compiled from: AesCtrKey.java */
    /* renamed from: zm3.f$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f364206a;

        static {
            int[] iArr = new int[AbstractC19284y.f.values().length];
            f364206a = iArr;
            try {
                iArr[AbstractC19284y.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f364206a[AbstractC19284y.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f364206a[AbstractC19284y.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f364206a[AbstractC19284y.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f364206a[AbstractC19284y.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f364206a[AbstractC19284y.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f364206a[AbstractC19284y.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* compiled from: AesCtrKey.java */
    /* renamed from: zm3.f$b */
    public static final class b extends AbstractC19284y.a<C88021f, b> implements InterfaceC19269r0 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        /* renamed from: o */
        public b m276921o(AbstractC19241i abstractC19241i) {
            m53214i();
            ((C88021f) this.f63766e).m276915M(abstractC19241i);
            return this;
        }

        /* renamed from: p */
        public b m276922p(C88025h c88025h) {
            m53214i();
            ((C88021f) this.f63766e).m276920N(c88025h);
            return this;
        }

        /* renamed from: q */
        public b m276923q(int i14) {
            m53214i();
            ((C88021f) this.f63766e).m276916O(i14);
            return this;
        }

        public b() {
            super(C88021f.DEFAULT_INSTANCE);
        }
    }

    static {
        C88021f c88021f = new C88021f();
        DEFAULT_INSTANCE = c88021f;
        AbstractC19284y.m53189A(C88021f.class, c88021f);
    }

    /* renamed from: G */
    public static C88021f m276912G() {
        return DEFAULT_INSTANCE;
    }

    /* renamed from: K */
    public static b m276913K() {
        return DEFAULT_INSTANCE.m53204i();
    }

    /* renamed from: L */
    public static C88021f m276914L(AbstractC19241i abstractC19241i, C19262p c19262p) throws InvalidProtocolBufferException {
        return (C88021f) AbstractC19284y.m53197v(DEFAULT_INSTANCE, abstractC19241i, c19262p);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M */
    public void m276915M(AbstractC19241i abstractC19241i) {
        abstractC19241i.getClass();
        this.keyValue_ = abstractC19241i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O */
    public void m276916O(int i14) {
        this.version_ = i14;
    }

    /* renamed from: H */
    public AbstractC19241i m276917H() {
        return this.keyValue_;
    }

    /* renamed from: I */
    public C88025h m276918I() {
        C88025h c88025h = this.params_;
        return c88025h == null ? C88025h.m276945D() : c88025h;
    }

    /* renamed from: J */
    public int m276919J() {
        return this.version_;
    }

    /* renamed from: N */
    public final void m276920N(C88025h c88025h) {
        c88025h.getClass();
        this.params_ = c88025h;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19284y
    /* renamed from: l */
    public final Object mo53207l(AbstractC19284y.f fVar, Object obj, Object obj2) {
        InterfaceC19285y0 bVar;
        int i14 = a.f364206a[fVar.ordinal()];
        a aVar = null;
        switch (i14) {
            case 1:
                return new C88021f();
            case 2:
                return new b(aVar);
            case 3:
                return AbstractC19284y.m53196u(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\n", new Object[]{"version_", "params_", "keyValue_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC19285y0<C88021f> interfaceC19285y0 = PARSER;
                if (interfaceC19285y0 != null) {
                    return interfaceC19285y0;
                }
                synchronized (C88021f.class) {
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
