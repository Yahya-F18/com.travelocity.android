package cp3;

import com.google.protobuf.AbstractC19527x;
import com.google.protobuf.C19531z;
import com.google.protobuf.InterfaceC19459a0;
import com.google.protobuf.InterfaceC19463b1;
import com.google.protobuf.InterfaceC19516t0;

/* compiled from: PerfSession.java */
/* renamed from: cp3.k */
/* loaded from: classes10.dex */
public final class C20438k extends AbstractC19527x<C20438k, c> implements InterfaceC19516t0 {
    private static final C20438k DEFAULT_INSTANCE;
    private static volatile InterfaceC19463b1<C20438k> PARSER = null;
    public static final int SESSION_ID_FIELD_NUMBER = 1;
    public static final int SESSION_VERBOSITY_FIELD_NUMBER = 2;
    private static final InterfaceC19459a0<Integer, EnumC20439l> sessionVerbosity_converter_ = new a();
    private int bitField0_;
    private String sessionId_ = "";
    private C19531z.g sessionVerbosity_ = AbstractC19527x.emptyIntList();

    /* compiled from: PerfSession.java */
    /* renamed from: cp3.k$a */
    public class a implements InterfaceC19459a0<Integer, EnumC20439l> {
    }

    /* compiled from: PerfSession.java */
    /* renamed from: cp3.k$b */
    public static /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f70235a;

        static {
            int[] iArr = new int[AbstractC19527x.f.values().length];
            f70235a = iArr;
            try {
                iArr[AbstractC19527x.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f70235a[AbstractC19527x.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f70235a[AbstractC19527x.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f70235a[AbstractC19527x.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f70235a[AbstractC19527x.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f70235a[AbstractC19527x.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f70235a[AbstractC19527x.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* compiled from: PerfSession.java */
    /* renamed from: cp3.k$c */
    public static final class c extends AbstractC19527x.a<C20438k, c> implements InterfaceC19516t0 {
        public /* synthetic */ c(a aVar) {
            this();
        }

        /* renamed from: h */
        public c m59602h(EnumC20439l enumC20439l) {
            copyOnWrite();
            ((C20438k) this.instance).m59598j(enumC20439l);
            return this;
        }

        /* renamed from: i */
        public c m59603i(String str) {
            copyOnWrite();
            ((C20438k) this.instance).m59597o(str);
            return this;
        }

        public c() {
            super(C20438k.DEFAULT_INSTANCE);
        }
    }

    static {
        C20438k c20438k = new C20438k();
        DEFAULT_INSTANCE = c20438k;
        AbstractC19527x.registerDefaultInstance(C20438k.class, c20438k);
    }

    /* renamed from: n */
    public static c m59596n() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public void m59597o(String str) {
        str.getClass();
        this.bitField0_ |= 1;
        this.sessionId_ = str;
    }

    public static InterfaceC19463b1<C20438k> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    @Override // com.google.protobuf.AbstractC19527x
    public final Object dynamicMethod(AbstractC19527x.f fVar, Object obj, Object obj2) {
        InterfaceC19463b1 bVar;
        int i14 = b.f70235a[fVar.ordinal()];
        a aVar = null;
        switch (i14) {
            case 1:
                return new C20438k();
            case 2:
                return new c(aVar);
            case 3:
                return AbstractC19527x.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဈ\u0000\u0002ࠞ", new Object[]{"bitField0_", "sessionId_", "sessionVerbosity_", EnumC20439l.m59606i()});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC19463b1<C20438k> interfaceC19463b1 = PARSER;
                if (interfaceC19463b1 != null) {
                    return interfaceC19463b1;
                }
                synchronized (C20438k.class) {
                    try {
                        bVar = PARSER;
                        if (bVar == null) {
                            bVar = new AbstractC19527x.b(DEFAULT_INSTANCE);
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

    /* renamed from: j */
    public final void m59598j(EnumC20439l enumC20439l) {
        enumC20439l.getClass();
        m59599k();
        this.sessionVerbosity_.mo55051C0(enumC20439l.getNumber());
    }

    /* renamed from: k */
    public final void m59599k() {
        C19531z.g gVar = this.sessionVerbosity_;
        if (gVar.mo54176g()) {
            return;
        }
        this.sessionVerbosity_ = AbstractC19527x.mutableCopy(gVar);
    }

    /* renamed from: l */
    public EnumC20439l m59600l(int i14) {
        EnumC20439l enumC20439lM59605b = EnumC20439l.m59605b(this.sessionVerbosity_.getInt(i14));
        return enumC20439lM59605b == null ? EnumC20439l.SESSION_VERBOSITY_NONE : enumC20439lM59605b;
    }

    /* renamed from: m */
    public int m59601m() {
        return this.sessionVerbosity_.size();
    }
}
