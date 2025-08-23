package zm3;

import com.google.crypto.tink.shaded.protobuf.AbstractC19241i;
import com.google.crypto.tink.shaded.protobuf.AbstractC19284y;
import com.google.crypto.tink.shaded.protobuf.C19262p;
import com.google.crypto.tink.shaded.protobuf.InterfaceC19269r0;
import com.google.crypto.tink.shaded.protobuf.InterfaceC19285y0;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;

/* compiled from: EncryptedKeyset.java */
/* renamed from: zm3.t */
/* loaded from: classes10.dex */
public final class C88042t extends AbstractC19284y<C88042t, b> implements InterfaceC19269r0 {
    private static final C88042t DEFAULT_INSTANCE;
    public static final int ENCRYPTED_KEYSET_FIELD_NUMBER = 2;
    public static final int KEYSET_INFO_FIELD_NUMBER = 3;
    private static volatile InterfaceC19285y0<C88042t> PARSER;
    private AbstractC19241i encryptedKeyset_ = AbstractC19241i.f63507e;
    private C88018d0 keysetInfo_;

    /* compiled from: EncryptedKeyset.java */
    /* renamed from: zm3.t$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f364235a;

        static {
            int[] iArr = new int[AbstractC19284y.f.values().length];
            f364235a = iArr;
            try {
                iArr[AbstractC19284y.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f364235a[AbstractC19284y.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f364235a[AbstractC19284y.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f364235a[AbstractC19284y.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f364235a[AbstractC19284y.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f364235a[AbstractC19284y.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f364235a[AbstractC19284y.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* compiled from: EncryptedKeyset.java */
    /* renamed from: zm3.t$b */
    public static final class b extends AbstractC19284y.a<C88042t, b> implements InterfaceC19269r0 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        /* renamed from: o */
        public b m277062o(AbstractC19241i abstractC19241i) {
            m53214i();
            ((C88042t) this.f63766e).m277060I(abstractC19241i);
            return this;
        }

        /* renamed from: p */
        public b m277063p(C88018d0 c88018d0) {
            m53214i();
            ((C88042t) this.f63766e).m277061J(c88018d0);
            return this;
        }

        public b() {
            super(C88042t.DEFAULT_INSTANCE);
        }
    }

    static {
        C88042t c88042t = new C88042t();
        DEFAULT_INSTANCE = c88042t;
        AbstractC19284y.m53189A(C88042t.class, c88042t);
    }

    /* renamed from: G */
    public static b m277057G() {
        return DEFAULT_INSTANCE.m53204i();
    }

    /* renamed from: H */
    public static C88042t m277058H(byte[] bArr, C19262p c19262p) throws InvalidProtocolBufferException {
        return (C88042t) AbstractC19284y.m53198w(DEFAULT_INSTANCE, bArr, c19262p);
    }

    /* renamed from: F */
    public AbstractC19241i m277059F() {
        return this.encryptedKeyset_;
    }

    /* renamed from: I */
    public final void m277060I(AbstractC19241i abstractC19241i) {
        abstractC19241i.getClass();
        this.encryptedKeyset_ = abstractC19241i;
    }

    /* renamed from: J */
    public final void m277061J(C88018d0 c88018d0) {
        c88018d0.getClass();
        this.keysetInfo_ = c88018d0;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19284y
    /* renamed from: l */
    public final Object mo53207l(AbstractC19284y.f fVar, Object obj, Object obj2) {
        InterfaceC19285y0 bVar;
        int i14 = a.f364235a[fVar.ordinal()];
        a aVar = null;
        switch (i14) {
            case 1:
                return new C88042t();
            case 2:
                return new b(aVar);
            case 3:
                return AbstractC19284y.m53196u(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0002\u0003\u0002\u0000\u0000\u0000\u0002\n\u0003\t", new Object[]{"encryptedKeyset_", "keysetInfo_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC19285y0<C88042t> interfaceC19285y0 = PARSER;
                if (interfaceC19285y0 != null) {
                    return interfaceC19285y0;
                }
                synchronized (C88042t.class) {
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
