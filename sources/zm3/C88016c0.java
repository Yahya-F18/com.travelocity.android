package zm3;

import com.google.crypto.tink.shaded.protobuf.AbstractC19284y;
import com.google.crypto.tink.shaded.protobuf.C19218a0;
import com.google.crypto.tink.shaded.protobuf.C19262p;
import com.google.crypto.tink.shaded.protobuf.InterfaceC19269r0;
import com.google.crypto.tink.shaded.protobuf.InterfaceC19285y0;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import java.util.Collections;
import java.util.List;

/* compiled from: Keyset.java */
/* renamed from: zm3.c0 */
/* loaded from: classes10.dex */
public final class C88016c0 extends AbstractC19284y<C88016c0, b> implements InterfaceC19269r0 {
    private static final C88016c0 DEFAULT_INSTANCE;
    public static final int KEY_FIELD_NUMBER = 2;
    private static volatile InterfaceC19285y0<C88016c0> PARSER = null;
    public static final int PRIMARY_KEY_ID_FIELD_NUMBER = 1;
    private C19218a0.i<c> key_ = AbstractC19284y.m53191m();
    private int primaryKeyId_;

    /* compiled from: Keyset.java */
    /* renamed from: zm3.c0$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f364201a;

        static {
            int[] iArr = new int[AbstractC19284y.f.values().length];
            f364201a = iArr;
            try {
                iArr[AbstractC19284y.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f364201a[AbstractC19284y.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f364201a[AbstractC19284y.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f364201a[AbstractC19284y.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f364201a[AbstractC19284y.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f364201a[AbstractC19284y.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f364201a[AbstractC19284y.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* compiled from: Keyset.java */
    /* renamed from: zm3.c0$b */
    public static final class b extends AbstractC19284y.a<C88016c0, b> implements InterfaceC19269r0 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        /* renamed from: o */
        public b m276829o(c cVar) {
            m53214i();
            ((C88016c0) this.f63766e).m276822F(cVar);
            return this;
        }

        /* renamed from: p */
        public c m276830p(int i14) {
            return ((C88016c0) this.f63766e).m276824H(i14);
        }

        /* renamed from: q */
        public int m276831q() {
            return ((C88016c0) this.f63766e).m276825I();
        }

        /* renamed from: r */
        public List<c> m276832r() {
            return Collections.unmodifiableList(((C88016c0) this.f63766e).m276826J());
        }

        /* renamed from: t */
        public b m276833t(int i14) {
            m53214i();
            ((C88016c0) this.f63766e).m276828N(i14);
            return this;
        }

        public b() {
            super(C88016c0.DEFAULT_INSTANCE);
        }
    }

    /* compiled from: Keyset.java */
    /* renamed from: zm3.c0$c */
    public static final class c extends AbstractC19284y<c, a> implements InterfaceC19269r0 {
        private static final c DEFAULT_INSTANCE;
        public static final int KEY_DATA_FIELD_NUMBER = 1;
        public static final int KEY_ID_FIELD_NUMBER = 3;
        public static final int OUTPUT_PREFIX_TYPE_FIELD_NUMBER = 4;
        private static volatile InterfaceC19285y0<c> PARSER = null;
        public static final int STATUS_FIELD_NUMBER = 2;
        private C88047y keyData_;
        private int keyId_;
        private int outputPrefixType_;
        private int status_;

        /* compiled from: Keyset.java */
        /* renamed from: zm3.c0$c$a */
        public static final class a extends AbstractC19284y.a<c, a> implements InterfaceC19269r0 {
            public /* synthetic */ a(a aVar) {
                this();
            }

            /* renamed from: o */
            public a m276849o(C88047y c88047y) {
                m53214i();
                ((c) this.f63766e).m276846N(c88047y);
                return this;
            }

            /* renamed from: p */
            public a m276850p(int i14) {
                m53214i();
                ((c) this.f63766e).m276847O(i14);
                return this;
            }

            /* renamed from: q */
            public a m276851q(EnumC88028i0 enumC88028i0) {
                m53214i();
                ((c) this.f63766e).m276840P(enumC88028i0);
                return this;
            }

            /* renamed from: r */
            public a m276852r(EnumC88048z enumC88048z) {
                m53214i();
                ((c) this.f63766e).m276848Q(enumC88048z);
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

        /* renamed from: M */
        public static a m276839M() {
            return DEFAULT_INSTANCE.m53204i();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: P */
        public void m276840P(EnumC88028i0 enumC88028i0) {
            this.outputPrefixType_ = enumC88028i0.getNumber();
        }

        /* renamed from: H */
        public C88047y m276841H() {
            C88047y c88047y = this.keyData_;
            return c88047y == null ? C88047y.m277095G() : c88047y;
        }

        /* renamed from: I */
        public int m276842I() {
            return this.keyId_;
        }

        /* renamed from: J */
        public EnumC88028i0 m276843J() {
            EnumC88028i0 enumC88028i0M276967a = EnumC88028i0.m276967a(this.outputPrefixType_);
            return enumC88028i0M276967a == null ? EnumC88028i0.UNRECOGNIZED : enumC88028i0M276967a;
        }

        /* renamed from: K */
        public EnumC88048z m276844K() {
            EnumC88048z enumC88048zM277108a = EnumC88048z.m277108a(this.status_);
            return enumC88048zM277108a == null ? EnumC88048z.UNRECOGNIZED : enumC88048zM277108a;
        }

        /* renamed from: L */
        public boolean m276845L() {
            return this.keyData_ != null;
        }

        /* renamed from: N */
        public final void m276846N(C88047y c88047y) {
            c88047y.getClass();
            this.keyData_ = c88047y;
        }

        /* renamed from: O */
        public final void m276847O(int i14) {
            this.keyId_ = i14;
        }

        /* renamed from: Q */
        public final void m276848Q(EnumC88048z enumC88048z) {
            this.status_ = enumC88048z.getNumber();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19284y
        /* renamed from: l */
        public final Object mo53207l(AbstractC19284y.f fVar, Object obj, Object obj2) {
            InterfaceC19285y0 bVar;
            int i14 = a.f364201a[fVar.ordinal()];
            a aVar = null;
            switch (i14) {
                case 1:
                    return new c();
                case 2:
                    return new a(aVar);
                case 3:
                    return AbstractC19284y.m53196u(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\t\u0002\f\u0003\u000b\u0004\f", new Object[]{"keyData_", "status_", "keyId_", "outputPrefixType_"});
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
        C88016c0 c88016c0 = new C88016c0();
        DEFAULT_INSTANCE = c88016c0;
        AbstractC19284y.m53189A(C88016c0.class, c88016c0);
    }

    /* renamed from: L */
    public static b m276820L() {
        return DEFAULT_INSTANCE.m53204i();
    }

    /* renamed from: M */
    public static C88016c0 m276821M(byte[] bArr, C19262p c19262p) throws InvalidProtocolBufferException {
        return (C88016c0) AbstractC19284y.m53198w(DEFAULT_INSTANCE, bArr, c19262p);
    }

    /* renamed from: F */
    public final void m276822F(c cVar) {
        cVar.getClass();
        m276823G();
        this.key_.add(cVar);
    }

    /* renamed from: G */
    public final void m276823G() {
        if (this.key_.mo52424g()) {
            return;
        }
        this.key_ = AbstractC19284y.m53195s(this.key_);
    }

    /* renamed from: H */
    public c m276824H(int i14) {
        return this.key_.get(i14);
    }

    /* renamed from: I */
    public int m276825I() {
        return this.key_.size();
    }

    /* renamed from: J */
    public List<c> m276826J() {
        return this.key_;
    }

    /* renamed from: K */
    public int m276827K() {
        return this.primaryKeyId_;
    }

    /* renamed from: N */
    public final void m276828N(int i14) {
        this.primaryKeyId_ = i14;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19284y
    /* renamed from: l */
    public final Object mo53207l(AbstractC19284y.f fVar, Object obj, Object obj2) {
        InterfaceC19285y0 bVar;
        int i14 = a.f364201a[fVar.ordinal()];
        a aVar = null;
        switch (i14) {
            case 1:
                return new C88016c0();
            case 2:
                return new b(aVar);
            case 3:
                return AbstractC19284y.m53196u(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"primaryKeyId_", "key_", c.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC19285y0<C88016c0> interfaceC19285y0 = PARSER;
                if (interfaceC19285y0 != null) {
                    return interfaceC19285y0;
                }
                synchronized (C88016c0.class) {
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
