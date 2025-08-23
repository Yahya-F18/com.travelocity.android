package zm3;

import com.google.crypto.tink.shaded.protobuf.AbstractC19284y;
import com.google.crypto.tink.shaded.protobuf.C19218a0;
import com.google.crypto.tink.shaded.protobuf.InterfaceC19269r0;
import com.google.crypto.tink.shaded.protobuf.InterfaceC19285y0;

/* compiled from: KeysetInfo.java */
/* renamed from: zm3.d0 */
/* loaded from: classes10.dex */
public final class C88018d0 extends AbstractC19284y<C88018d0, b> implements InterfaceC19269r0 {
    private static final C88018d0 DEFAULT_INSTANCE;
    public static final int KEY_INFO_FIELD_NUMBER = 2;
    private static volatile InterfaceC19285y0<C88018d0> PARSER = null;
    public static final int PRIMARY_KEY_ID_FIELD_NUMBER = 1;
    private C19218a0.i<c> keyInfo_ = AbstractC19284y.m53191m();
    private int primaryKeyId_;

    /* compiled from: KeysetInfo.java */
    /* renamed from: zm3.d0$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f364203a;

        static {
            int[] iArr = new int[AbstractC19284y.f.values().length];
            f364203a = iArr;
            try {
                iArr[AbstractC19284y.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f364203a[AbstractC19284y.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f364203a[AbstractC19284y.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f364203a[AbstractC19284y.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f364203a[AbstractC19284y.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f364203a[AbstractC19284y.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f364203a[AbstractC19284y.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* compiled from: KeysetInfo.java */
    /* renamed from: zm3.d0$b */
    public static final class b extends AbstractC19284y.a<C88018d0, b> implements InterfaceC19269r0 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        /* renamed from: o */
        public b m276876o(c cVar) {
            m53214i();
            ((C88018d0) this.f63766e).m276873F(cVar);
            return this;
        }

        /* renamed from: p */
        public b m276877p(int i14) {
            m53214i();
            ((C88018d0) this.f63766e).m276872J(i14);
            return this;
        }

        public b() {
            super(C88018d0.DEFAULT_INSTANCE);
        }
    }

    /* compiled from: KeysetInfo.java */
    /* renamed from: zm3.d0$c */
    public static final class c extends AbstractC19284y<c, a> implements InterfaceC19269r0 {
        private static final c DEFAULT_INSTANCE;
        public static final int KEY_ID_FIELD_NUMBER = 3;
        public static final int OUTPUT_PREFIX_TYPE_FIELD_NUMBER = 4;
        private static volatile InterfaceC19285y0<c> PARSER = null;
        public static final int STATUS_FIELD_NUMBER = 2;
        public static final int TYPE_URL_FIELD_NUMBER = 1;
        private int keyId_;
        private int outputPrefixType_;
        private int status_;
        private String typeUrl_ = "";

        /* compiled from: KeysetInfo.java */
        /* renamed from: zm3.d0$c$a */
        public static final class a extends AbstractC19284y.a<c, a> implements InterfaceC19269r0 {
            public /* synthetic */ a(a aVar) {
                this();
            }

            /* renamed from: o */
            public a m276889o(int i14) {
                m53214i();
                ((c) this.f63766e).m276884J(i14);
                return this;
            }

            /* renamed from: p */
            public a m276890p(EnumC88028i0 enumC88028i0) {
                m53214i();
                ((c) this.f63766e).m276885K(enumC88028i0);
                return this;
            }

            /* renamed from: q */
            public a m276891q(EnumC88048z enumC88048z) {
                m53214i();
                ((c) this.f63766e).m276886L(enumC88048z);
                return this;
            }

            /* renamed from: r */
            public a m276892r(String str) {
                m53214i();
                ((c) this.f63766e).m276887M(str);
                return this;
            }

            public a() {
                super(c.DEFAULT_INSTANCE);
            }
        }

        static {
            c cVar = new c();
            DEFAULT_INSTANCE = cVar;
            AbstractC19284y.m53189A(c.class, cVar);
        }

        /* renamed from: I */
        public static a m276883I() {
            return DEFAULT_INSTANCE.m53204i();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: J */
        public void m276884J(int i14) {
            this.keyId_ = i14;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: K */
        public void m276885K(EnumC88028i0 enumC88028i0) {
            this.outputPrefixType_ = enumC88028i0.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: L */
        public void m276886L(EnumC88048z enumC88048z) {
            this.status_ = enumC88048z.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: M */
        public void m276887M(String str) {
            str.getClass();
            this.typeUrl_ = str;
        }

        /* renamed from: H */
        public int m276888H() {
            return this.keyId_;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19284y
        /* renamed from: l */
        public final Object mo53207l(AbstractC19284y.f fVar, Object obj, Object obj2) {
            InterfaceC19285y0 bVar;
            int i14 = a.f364203a[fVar.ordinal()];
            a aVar = null;
            switch (i14) {
                case 1:
                    return new c();
                case 2:
                    return new a(aVar);
                case 3:
                    return AbstractC19284y.m53196u(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002\f\u0003\u000b\u0004\f", new Object[]{"typeUrl_", "status_", "keyId_", "outputPrefixType_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    InterfaceC19285y0<c> interfaceC19285y0 = PARSER;
                    if (interfaceC19285y0 != null) {
                        return interfaceC19285y0;
                    }
                    synchronized (c.class) {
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

    static {
        C88018d0 c88018d0 = new C88018d0();
        DEFAULT_INSTANCE = c88018d0;
        AbstractC19284y.m53189A(C88018d0.class, c88018d0);
    }

    /* renamed from: I */
    public static b m276871I() {
        return DEFAULT_INSTANCE.m53204i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J */
    public void m276872J(int i14) {
        this.primaryKeyId_ = i14;
    }

    /* renamed from: F */
    public final void m276873F(c cVar) {
        cVar.getClass();
        m276874G();
        this.keyInfo_.add(cVar);
    }

    /* renamed from: G */
    public final void m276874G() {
        if (this.keyInfo_.mo52424g()) {
            return;
        }
        this.keyInfo_ = AbstractC19284y.m53195s(this.keyInfo_);
    }

    /* renamed from: H */
    public c m276875H(int i14) {
        return this.keyInfo_.get(i14);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19284y
    /* renamed from: l */
    public final Object mo53207l(AbstractC19284y.f fVar, Object obj, Object obj2) {
        InterfaceC19285y0 bVar;
        int i14 = a.f364203a[fVar.ordinal()];
        a aVar = null;
        switch (i14) {
            case 1:
                return new C88018d0();
            case 2:
                return new b(aVar);
            case 3:
                return AbstractC19284y.m53196u(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"primaryKeyId_", "keyInfo_", c.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC19285y0<C88018d0> interfaceC19285y0 = PARSER;
                if (interfaceC19285y0 != null) {
                    return interfaceC19285y0;
                }
                synchronized (C88018d0.class) {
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
