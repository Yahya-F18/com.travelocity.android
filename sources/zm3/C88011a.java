package zm3;

import com.google.crypto.tink.shaded.protobuf.AbstractC19241i;
import com.google.crypto.tink.shaded.protobuf.AbstractC19284y;
import com.google.crypto.tink.shaded.protobuf.C19262p;
import com.google.crypto.tink.shaded.protobuf.InterfaceC19269r0;
import com.google.crypto.tink.shaded.protobuf.InterfaceC19285y0;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;

/* compiled from: AesCmacKey.java */
/* renamed from: zm3.a */
/* loaded from: classes10.dex */
public final class C88011a extends AbstractC19284y<C88011a, b> implements InterfaceC19269r0 {
    private static final C88011a DEFAULT_INSTANCE;
    public static final int KEY_VALUE_FIELD_NUMBER = 2;
    public static final int PARAMS_FIELD_NUMBER = 3;
    private static volatile InterfaceC19285y0<C88011a> PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private AbstractC19241i keyValue_ = AbstractC19241i.f63507e;
    private C88015c params_;
    private int version_;

    /* compiled from: AesCmacKey.java */
    /* renamed from: zm3.a$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f364196a;

        static {
            int[] iArr = new int[AbstractC19284y.f.values().length];
            f364196a = iArr;
            try {
                iArr[AbstractC19284y.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f364196a[AbstractC19284y.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f364196a[AbstractC19284y.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f364196a[AbstractC19284y.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f364196a[AbstractC19284y.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f364196a[AbstractC19284y.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f364196a[AbstractC19284y.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* compiled from: AesCmacKey.java */
    /* renamed from: zm3.a$b */
    public static final class b extends AbstractC19284y.a<C88011a, b> implements InterfaceC19269r0 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        /* renamed from: o */
        public b m276791o(AbstractC19241i abstractC19241i) {
            m53214i();
            ((C88011a) this.f63766e).m276788L(abstractC19241i);
            return this;
        }

        /* renamed from: p */
        public b m276792p(C88015c c88015c) {
            m53214i();
            ((C88011a) this.f63766e).m276789M(c88015c);
            return this;
        }

        /* renamed from: q */
        public b m276793q(int i14) {
            m53214i();
            ((C88011a) this.f63766e).m276790N(i14);
            return this;
        }

        public b() {
            super(C88011a.DEFAULT_INSTANCE);
        }
    }

    static {
        C88011a c88011a = new C88011a();
        DEFAULT_INSTANCE = c88011a;
        AbstractC19284y.m53189A(C88011a.class, c88011a);
    }

    /* renamed from: J */
    public static b m276783J() {
        return DEFAULT_INSTANCE.m53204i();
    }

    /* renamed from: K */
    public static C88011a m276784K(AbstractC19241i abstractC19241i, C19262p c19262p) throws InvalidProtocolBufferException {
        return (C88011a) AbstractC19284y.m53197v(DEFAULT_INSTANCE, abstractC19241i, c19262p);
    }

    /* renamed from: G */
    public AbstractC19241i m276785G() {
        return this.keyValue_;
    }

    /* renamed from: H */
    public C88015c m276786H() {
        C88015c c88015c = this.params_;
        return c88015c == null ? C88015c.m276815D() : c88015c;
    }

    /* renamed from: I */
    public int m276787I() {
        return this.version_;
    }

    /* renamed from: L */
    public final void m276788L(AbstractC19241i abstractC19241i) {
        abstractC19241i.getClass();
        this.keyValue_ = abstractC19241i;
    }

    /* renamed from: M */
    public final void m276789M(C88015c c88015c) {
        c88015c.getClass();
        this.params_ = c88015c;
    }

    /* renamed from: N */
    public final void m276790N(int i14) {
        this.version_ = i14;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19284y
    /* renamed from: l */
    public final Object mo53207l(AbstractC19284y.f fVar, Object obj, Object obj2) {
        InterfaceC19285y0 bVar;
        int i14 = a.f364196a[fVar.ordinal()];
        a aVar = null;
        switch (i14) {
            case 1:
                return new C88011a();
            case 2:
                return new b(aVar);
            case 3:
                return AbstractC19284y.m53196u(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\n\u0003\t", new Object[]{"version_", "keyValue_", "params_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC19285y0<C88011a> interfaceC19285y0 = PARSER;
                if (interfaceC19285y0 != null) {
                    return interfaceC19285y0;
                }
                synchronized (C88011a.class) {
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
