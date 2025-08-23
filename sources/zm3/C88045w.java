package zm3;

import com.google.crypto.tink.shaded.protobuf.AbstractC19241i;
import com.google.crypto.tink.shaded.protobuf.AbstractC19284y;
import com.google.crypto.tink.shaded.protobuf.C19262p;
import com.google.crypto.tink.shaded.protobuf.InterfaceC19269r0;
import com.google.crypto.tink.shaded.protobuf.InterfaceC19285y0;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;

/* compiled from: HmacKeyFormat.java */
/* renamed from: zm3.w */
/* loaded from: classes10.dex */
public final class C88045w extends AbstractC19284y<C88045w, b> implements InterfaceC19269r0 {
    private static final C88045w DEFAULT_INSTANCE;
    public static final int KEY_SIZE_FIELD_NUMBER = 2;
    public static final int PARAMS_FIELD_NUMBER = 1;
    private static volatile InterfaceC19285y0<C88045w> PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 3;
    private int keySize_;
    private C88046x params_;
    private int version_;

    /* compiled from: HmacKeyFormat.java */
    /* renamed from: zm3.w$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f364246a;

        static {
            int[] iArr = new int[AbstractC19284y.f.values().length];
            f364246a = iArr;
            try {
                iArr[AbstractC19284y.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f364246a[AbstractC19284y.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f364246a[AbstractC19284y.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f364246a[AbstractC19284y.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f364246a[AbstractC19284y.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f364246a[AbstractC19284y.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f364246a[AbstractC19284y.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* compiled from: HmacKeyFormat.java */
    /* renamed from: zm3.w$b */
    public static final class b extends AbstractC19284y.a<C88045w, b> implements InterfaceC19269r0 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b() {
            super(C88045w.DEFAULT_INSTANCE);
        }
    }

    static {
        C88045w c88045w = new C88045w();
        DEFAULT_INSTANCE = c88045w;
        AbstractC19284y.m53189A(C88045w.class, c88045w);
    }

    /* renamed from: D */
    public static C88045w m277083D() {
        return DEFAULT_INSTANCE;
    }

    /* renamed from: G */
    public static C88045w m277084G(AbstractC19241i abstractC19241i, C19262p c19262p) throws InvalidProtocolBufferException {
        return (C88045w) AbstractC19284y.m53197v(DEFAULT_INSTANCE, abstractC19241i, c19262p);
    }

    /* renamed from: E */
    public int m277085E() {
        return this.keySize_;
    }

    /* renamed from: F */
    public C88046x m277086F() {
        C88046x c88046x = this.params_;
        return c88046x == null ? C88046x.m277088D() : c88046x;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC19284y
    /* renamed from: l */
    public final Object mo53207l(AbstractC19284y.f fVar, Object obj, Object obj2) {
        InterfaceC19285y0 bVar;
        int i14 = a.f364246a[fVar.ordinal()];
        a aVar = null;
        switch (i14) {
            case 1:
                return new C88045w();
            case 2:
                return new b(aVar);
            case 3:
                return AbstractC19284y.m53196u(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\t\u0002\u000b\u0003\u000b", new Object[]{"params_", "keySize_", "version_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC19285y0<C88045w> interfaceC19285y0 = PARSER;
                if (interfaceC19285y0 != null) {
                    return interfaceC19285y0;
                }
                synchronized (C88045w.class) {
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
