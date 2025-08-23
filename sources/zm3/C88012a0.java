package zm3;

import com.google.crypto.tink.shaded.protobuf.AbstractC19241i;
import com.google.crypto.tink.shaded.protobuf.AbstractC19284y;
import com.google.crypto.tink.shaded.protobuf.InterfaceC19269r0;
import com.google.crypto.tink.shaded.protobuf.InterfaceC19285y0;

/* compiled from: KeyTemplate.java */
/* renamed from: zm3.a0 */
/* loaded from: classes10.dex */
public final class C88012a0 extends AbstractC19284y<C88012a0, b> implements InterfaceC19269r0 {
    private static final C88012a0 DEFAULT_INSTANCE;
    public static final int OUTPUT_PREFIX_TYPE_FIELD_NUMBER = 3;
    private static volatile InterfaceC19285y0<C88012a0> PARSER = null;
    public static final int TYPE_URL_FIELD_NUMBER = 1;
    public static final int VALUE_FIELD_NUMBER = 2;
    private int outputPrefixType_;
    private String typeUrl_ = "";
    private AbstractC19241i value_ = AbstractC19241i.f63507e;

    /* compiled from: KeyTemplate.java */
    /* renamed from: zm3.a0$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f364197a;

        static {
            int[] iArr = new int[AbstractC19284y.f.values().length];
            f364197a = iArr;
            try {
                iArr[AbstractC19284y.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f364197a[AbstractC19284y.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f364197a[AbstractC19284y.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f364197a[AbstractC19284y.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f364197a[AbstractC19284y.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f364197a[AbstractC19284y.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f364197a[AbstractC19284y.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* compiled from: KeyTemplate.java */
    /* renamed from: zm3.a0$b */
    public static final class b extends AbstractC19284y.a<C88012a0, b> implements InterfaceC19269r0 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        /* renamed from: o */
        public b m276806o(EnumC88028i0 enumC88028i0) {
            m53214i();
            ((C88012a0) this.f63766e).m276805L(enumC88028i0);
            return this;
        }

        /* renamed from: p */
        public b m276807p(String str) {
            m53214i();
            ((C88012a0) this.f63766e).m276800M(str);
            return this;
        }

        /* renamed from: q */
        public b m276808q(AbstractC19241i abstractC19241i) {
            m53214i();
            ((C88012a0) this.f63766e).m276801N(abstractC19241i);
            return this;
        }

        public b() {
            super(C88012a0.DEFAULT_INSTANCE);
        }
    }

    static {
        C88012a0 c88012a0 = new C88012a0();
        DEFAULT_INSTANCE = c88012a0;
        AbstractC19284y.m53189A(C88012a0.class, c88012a0);
    }

    /* renamed from: G */
    public static C88012a0 m276798G() {
        return DEFAULT_INSTANCE;
    }

    /* renamed from: K */
    public static b m276799K() {
        return DEFAULT_INSTANCE.m53204i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M */
    public void m276800M(String str) {
        str.getClass();
        this.typeUrl_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N */
    public void m276801N(AbstractC19241i abstractC19241i) {
        abstractC19241i.getClass();
        this.value_ = abstractC19241i;
    }

    /* renamed from: H */
    public EnumC88028i0 m276802H() {
        EnumC88028i0 enumC88028i0M276967a = EnumC88028i0.m276967a(this.outputPrefixType_);
        return enumC88028i0M276967a == null ? EnumC88028i0.UNRECOGNIZED : enumC88028i0M276967a;
    }

    /* renamed from: I */
    public String m276803I() {
        return this.typeUrl_;
    }

    /* renamed from: J */
    public AbstractC19241i m276804J() {
        return this.value_;
    }

    /* renamed from: L */
    public final void m276805L(EnumC88028i0 enumC88028i0) {
        this.outputPrefixType_ = enumC88028i0.getNumber();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19284y
    /* renamed from: l */
    public final Object mo53207l(AbstractC19284y.f fVar, Object obj, Object obj2) {
        InterfaceC19285y0 bVar;
        int i14 = a.f364197a[fVar.ordinal()];
        a aVar = null;
        switch (i14) {
            case 1:
                return new C88012a0();
            case 2:
                return new b(aVar);
            case 3:
                return AbstractC19284y.m53196u(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\n\u0003\f", new Object[]{"typeUrl_", "value_", "outputPrefixType_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC19285y0<C88012a0> interfaceC19285y0 = PARSER;
                if (interfaceC19285y0 != null) {
                    return interfaceC19285y0;
                }
                synchronized (C88012a0.class) {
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
