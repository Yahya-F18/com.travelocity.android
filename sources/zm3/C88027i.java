package zm3;

import com.google.crypto.tink.shaded.protobuf.AbstractC19241i;
import com.google.crypto.tink.shaded.protobuf.AbstractC19284y;
import com.google.crypto.tink.shaded.protobuf.C19262p;
import com.google.crypto.tink.shaded.protobuf.InterfaceC19269r0;
import com.google.crypto.tink.shaded.protobuf.InterfaceC19285y0;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;

/* compiled from: AesEaxKey.java */
/* renamed from: zm3.i */
/* loaded from: classes10.dex */
public final class C88027i extends AbstractC19284y<C88027i, b> implements InterfaceC19269r0 {
    private static final C88027i DEFAULT_INSTANCE;
    public static final int KEY_VALUE_FIELD_NUMBER = 3;
    public static final int PARAMS_FIELD_NUMBER = 2;
    private static volatile InterfaceC19285y0<C88027i> PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private AbstractC19241i keyValue_ = AbstractC19241i.f63507e;
    private C88031k params_;
    private int version_;

    /* compiled from: AesEaxKey.java */
    /* renamed from: zm3.i$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f364212a;

        static {
            int[] iArr = new int[AbstractC19284y.f.values().length];
            f364212a = iArr;
            try {
                iArr[AbstractC19284y.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f364212a[AbstractC19284y.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f364212a[AbstractC19284y.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f364212a[AbstractC19284y.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f364212a[AbstractC19284y.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f364212a[AbstractC19284y.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f364212a[AbstractC19284y.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* compiled from: AesEaxKey.java */
    /* renamed from: zm3.i$b */
    public static final class b extends AbstractC19284y.a<C88027i, b> implements InterfaceC19269r0 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        /* renamed from: o */
        public b m276964o(AbstractC19241i abstractC19241i) {
            m53214i();
            ((C88027i) this.f63766e).m276958L(abstractC19241i);
            return this;
        }

        /* renamed from: p */
        public b m276965p(C88031k c88031k) {
            m53214i();
            ((C88027i) this.f63766e).m276963M(c88031k);
            return this;
        }

        /* renamed from: q */
        public b m276966q(int i14) {
            m53214i();
            ((C88027i) this.f63766e).m276959N(i14);
            return this;
        }

        public b() {
            super(C88027i.DEFAULT_INSTANCE);
        }
    }

    static {
        C88027i c88027i = new C88027i();
        DEFAULT_INSTANCE = c88027i;
        AbstractC19284y.m53189A(C88027i.class, c88027i);
    }

    /* renamed from: J */
    public static b m276956J() {
        return DEFAULT_INSTANCE.m53204i();
    }

    /* renamed from: K */
    public static C88027i m276957K(AbstractC19241i abstractC19241i, C19262p c19262p) throws InvalidProtocolBufferException {
        return (C88027i) AbstractC19284y.m53197v(DEFAULT_INSTANCE, abstractC19241i, c19262p);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L */
    public void m276958L(AbstractC19241i abstractC19241i) {
        abstractC19241i.getClass();
        this.keyValue_ = abstractC19241i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N */
    public void m276959N(int i14) {
        this.version_ = i14;
    }

    /* renamed from: G */
    public AbstractC19241i m276960G() {
        return this.keyValue_;
    }

    /* renamed from: H */
    public C88031k m276961H() {
        C88031k c88031k = this.params_;
        return c88031k == null ? C88031k.m276976D() : c88031k;
    }

    /* renamed from: I */
    public int m276962I() {
        return this.version_;
    }

    /* renamed from: M */
    public final void m276963M(C88031k c88031k) {
        c88031k.getClass();
        this.params_ = c88031k;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19284y
    /* renamed from: l */
    public final Object mo53207l(AbstractC19284y.f fVar, Object obj, Object obj2) {
        InterfaceC19285y0 bVar;
        int i14 = a.f364212a[fVar.ordinal()];
        a aVar = null;
        switch (i14) {
            case 1:
                return new C88027i();
            case 2:
                return new b(aVar);
            case 3:
                return AbstractC19284y.m53196u(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\n", new Object[]{"version_", "params_", "keyValue_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC19285y0<C88027i> interfaceC19285y0 = PARSER;
                if (interfaceC19285y0 != null) {
                    return interfaceC19285y0;
                }
                synchronized (C88027i.class) {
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
