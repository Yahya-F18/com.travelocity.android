package zm3;

import com.google.crypto.tink.shaded.protobuf.AbstractC19241i;
import com.google.crypto.tink.shaded.protobuf.AbstractC19284y;
import com.google.crypto.tink.shaded.protobuf.C19218a0;
import com.google.crypto.tink.shaded.protobuf.InterfaceC19269r0;
import com.google.crypto.tink.shaded.protobuf.InterfaceC19285y0;

/* compiled from: KeyData.java */
/* renamed from: zm3.y */
/* loaded from: classes10.dex */
public final class C88047y extends AbstractC19284y<C88047y, b> implements InterfaceC19269r0 {
    private static final C88047y DEFAULT_INSTANCE;
    public static final int KEY_MATERIAL_TYPE_FIELD_NUMBER = 3;
    private static volatile InterfaceC19285y0<C88047y> PARSER = null;
    public static final int TYPE_URL_FIELD_NUMBER = 1;
    public static final int VALUE_FIELD_NUMBER = 2;
    private int keyMaterialType_;
    private String typeUrl_ = "";
    private AbstractC19241i value_ = AbstractC19241i.f63507e;

    /* compiled from: KeyData.java */
    /* renamed from: zm3.y$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f364248a;

        static {
            int[] iArr = new int[AbstractC19284y.f.values().length];
            f364248a = iArr;
            try {
                iArr[AbstractC19284y.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f364248a[AbstractC19284y.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f364248a[AbstractC19284y.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f364248a[AbstractC19284y.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f364248a[AbstractC19284y.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f364248a[AbstractC19284y.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f364248a[AbstractC19284y.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* compiled from: KeyData.java */
    /* renamed from: zm3.y$b */
    public static final class b extends AbstractC19284y.a<C88047y, b> implements InterfaceC19269r0 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        /* renamed from: o */
        public b m277103o(c cVar) {
            m53214i();
            ((C88047y) this.f63766e).m277100L(cVar);
            return this;
        }

        /* renamed from: p */
        public b m277104p(String str) {
            m53214i();
            ((C88047y) this.f63766e).m277101M(str);
            return this;
        }

        /* renamed from: q */
        public b m277105q(AbstractC19241i abstractC19241i) {
            m53214i();
            ((C88047y) this.f63766e).m277102N(abstractC19241i);
            return this;
        }

        public b() {
            super(C88047y.DEFAULT_INSTANCE);
        }
    }

    /* compiled from: KeyData.java */
    /* renamed from: zm3.y$c */
    public enum c implements C19218a0.c {
        UNKNOWN_KEYMATERIAL(0),
        SYMMETRIC(1),
        ASYMMETRIC_PRIVATE(2),
        ASYMMETRIC_PUBLIC(3),
        REMOTE(4),
        UNRECOGNIZED(-1);


        /* renamed from: k */
        public static final C19218a0.d<c> f364255k = new a();

        /* renamed from: d */
        public final int f364257d;

        /* compiled from: KeyData.java */
        /* renamed from: zm3.y$c$a */
        public class a implements C19218a0.d<c> {
            @Override // com.google.crypto.tink.shaded.protobuf.C19218a0.d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public c findValueByNumber(int i14) {
                return c.m277106a(i14);
            }
        }

        c(int i14) {
            this.f364257d = i14;
        }

        /* renamed from: a */
        public static c m277106a(int i14) {
            if (i14 == 0) {
                return UNKNOWN_KEYMATERIAL;
            }
            if (i14 == 1) {
                return SYMMETRIC;
            }
            if (i14 == 2) {
                return ASYMMETRIC_PRIVATE;
            }
            if (i14 == 3) {
                return ASYMMETRIC_PUBLIC;
            }
            if (i14 != 4) {
                return null;
            }
            return REMOTE;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C19218a0.c
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.f364257d;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }
    }

    static {
        C88047y c88047y = new C88047y();
        DEFAULT_INSTANCE = c88047y;
        AbstractC19284y.m53189A(C88047y.class, c88047y);
    }

    /* renamed from: G */
    public static C88047y m277095G() {
        return DEFAULT_INSTANCE;
    }

    /* renamed from: K */
    public static b m277096K() {
        return DEFAULT_INSTANCE.m53204i();
    }

    /* renamed from: H */
    public c m277097H() {
        c cVarM277106a = c.m277106a(this.keyMaterialType_);
        return cVarM277106a == null ? c.UNRECOGNIZED : cVarM277106a;
    }

    /* renamed from: I */
    public String m277098I() {
        return this.typeUrl_;
    }

    /* renamed from: J */
    public AbstractC19241i m277099J() {
        return this.value_;
    }

    /* renamed from: L */
    public final void m277100L(c cVar) {
        this.keyMaterialType_ = cVar.getNumber();
    }

    /* renamed from: M */
    public final void m277101M(String str) {
        str.getClass();
        this.typeUrl_ = str;
    }

    /* renamed from: N */
    public final void m277102N(AbstractC19241i abstractC19241i) {
        abstractC19241i.getClass();
        this.value_ = abstractC19241i;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19284y
    /* renamed from: l */
    public final Object mo53207l(AbstractC19284y.f fVar, Object obj, Object obj2) {
        InterfaceC19285y0 bVar;
        int i14 = a.f364248a[fVar.ordinal()];
        a aVar = null;
        switch (i14) {
            case 1:
                return new C88047y();
            case 2:
                return new b(aVar);
            case 3:
                return AbstractC19284y.m53196u(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\n\u0003\f", new Object[]{"typeUrl_", "value_", "keyMaterialType_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC19285y0<C88047y> interfaceC19285y0 = PARSER;
                if (interfaceC19285y0 != null) {
                    return interfaceC19285y0;
                }
                synchronized (C88047y.class) {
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
