package zm3;

import com.google.crypto.tink.shaded.protobuf.AbstractC19241i;
import com.google.crypto.tink.shaded.protobuf.AbstractC19284y;
import com.google.crypto.tink.shaded.protobuf.C19262p;
import com.google.crypto.tink.shaded.protobuf.InterfaceC19269r0;
import com.google.crypto.tink.shaded.protobuf.InterfaceC19285y0;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;

/* compiled from: AesGcmSivKey.java */
/* renamed from: zm3.n */
/* loaded from: classes10.dex */
public final class C88036n extends AbstractC19284y<C88036n, b> implements InterfaceC19269r0 {
    private static final C88036n DEFAULT_INSTANCE;
    public static final int KEY_VALUE_FIELD_NUMBER = 3;
    private static volatile InterfaceC19285y0<C88036n> PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private AbstractC19241i keyValue_ = AbstractC19241i.f63507e;
    private int version_;

    /* compiled from: AesGcmSivKey.java */
    /* renamed from: zm3.n$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f364229a;

        static {
            int[] iArr = new int[AbstractC19284y.f.values().length];
            f364229a = iArr;
            try {
                iArr[AbstractC19284y.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f364229a[AbstractC19284y.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f364229a[AbstractC19284y.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f364229a[AbstractC19284y.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f364229a[AbstractC19284y.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f364229a[AbstractC19284y.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f364229a[AbstractC19284y.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* compiled from: AesGcmSivKey.java */
    /* renamed from: zm3.n$b */
    public static final class b extends AbstractC19284y.a<C88036n, b> implements InterfaceC19269r0 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        /* renamed from: o */
        public b m277018o(AbstractC19241i abstractC19241i) {
            m53214i();
            ((C88036n) this.f63766e).m277014J(abstractC19241i);
            return this;
        }

        /* renamed from: p */
        public b m277019p(int i14) {
            m53214i();
            ((C88036n) this.f63766e).m277015K(i14);
            return this;
        }

        public b() {
            super(C88036n.DEFAULT_INSTANCE);
        }
    }

    static {
        C88036n c88036n = new C88036n();
        DEFAULT_INSTANCE = c88036n;
        AbstractC19284y.m53189A(C88036n.class, c88036n);
    }

    /* renamed from: H */
    public static b m277012H() {
        return DEFAULT_INSTANCE.m53204i();
    }

    /* renamed from: I */
    public static C88036n m277013I(AbstractC19241i abstractC19241i, C19262p c19262p) throws InvalidProtocolBufferException {
        return (C88036n) AbstractC19284y.m53197v(DEFAULT_INSTANCE, abstractC19241i, c19262p);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J */
    public void m277014J(AbstractC19241i abstractC19241i) {
        abstractC19241i.getClass();
        this.keyValue_ = abstractC19241i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K */
    public void m277015K(int i14) {
        this.version_ = i14;
    }

    /* renamed from: F */
    public AbstractC19241i m277016F() {
        return this.keyValue_;
    }

    /* renamed from: G */
    public int m277017G() {
        return this.version_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19284y
    /* renamed from: l */
    public final Object mo53207l(AbstractC19284y.f fVar, Object obj, Object obj2) {
        InterfaceC19285y0 bVar;
        int i14 = a.f364229a[fVar.ordinal()];
        a aVar = null;
        switch (i14) {
            case 1:
                return new C88036n();
            case 2:
                return new b(aVar);
            case 3:
                return AbstractC19284y.m53196u(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0003\u0002\u0000\u0000\u0000\u0001\u000b\u0003\n", new Object[]{"version_", "keyValue_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC19285y0<C88036n> interfaceC19285y0 = PARSER;
                if (interfaceC19285y0 != null) {
                    return interfaceC19285y0;
                }
                synchronized (C88036n.class) {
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
