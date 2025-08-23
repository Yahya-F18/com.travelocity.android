package cp3;

import com.google.protobuf.AbstractC19458a;
import com.google.protobuf.AbstractC19527x;
import com.google.protobuf.C19492l0;
import com.google.protobuf.C19495m0;
import com.google.protobuf.C19523v1;
import com.google.protobuf.C19531z;
import com.google.protobuf.InterfaceC19463b1;
import com.google.protobuf.InterfaceC19516t0;
import java.util.List;
import java.util.Map;

/* compiled from: NetworkRequestMetric.java */
/* renamed from: cp3.h */
/* loaded from: classes10.dex */
public final class C20435h extends AbstractC19527x<C20435h, b> implements InterfaceC19516t0 {
    public static final int CLIENT_START_TIME_US_FIELD_NUMBER = 7;
    public static final int CUSTOM_ATTRIBUTES_FIELD_NUMBER = 12;
    private static final C20435h DEFAULT_INSTANCE;
    public static final int HTTP_METHOD_FIELD_NUMBER = 2;
    public static final int HTTP_RESPONSE_CODE_FIELD_NUMBER = 5;
    public static final int NETWORK_CLIENT_ERROR_REASON_FIELD_NUMBER = 11;
    private static volatile InterfaceC19463b1<C20435h> PARSER = null;
    public static final int PERF_SESSIONS_FIELD_NUMBER = 13;
    public static final int REQUEST_PAYLOAD_BYTES_FIELD_NUMBER = 3;
    public static final int RESPONSE_CONTENT_TYPE_FIELD_NUMBER = 6;
    public static final int RESPONSE_PAYLOAD_BYTES_FIELD_NUMBER = 4;
    public static final int TIME_TO_REQUEST_COMPLETED_US_FIELD_NUMBER = 8;
    public static final int TIME_TO_RESPONSE_COMPLETED_US_FIELD_NUMBER = 10;
    public static final int TIME_TO_RESPONSE_INITIATED_US_FIELD_NUMBER = 9;
    public static final int URL_FIELD_NUMBER = 1;
    private int bitField0_;
    private long clientStartTimeUs_;
    private int httpMethod_;
    private int httpResponseCode_;
    private int networkClientErrorReason_;
    private long requestPayloadBytes_;
    private long responsePayloadBytes_;
    private long timeToRequestCompletedUs_;
    private long timeToResponseCompletedUs_;
    private long timeToResponseInitiatedUs_;
    private C19495m0<String, String> customAttributes_ = C19495m0.m54634e();
    private String url_ = "";
    private String responseContentType_ = "";
    private C19531z.i<C20438k> perfSessions_ = AbstractC19527x.emptyProtobufList();

    /* compiled from: NetworkRequestMetric.java */
    /* renamed from: cp3.h$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f70212a;

        static {
            int[] iArr = new int[AbstractC19527x.f.values().length];
            f70212a = iArr;
            try {
                iArr[AbstractC19527x.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f70212a[AbstractC19527x.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f70212a[AbstractC19527x.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f70212a[AbstractC19527x.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f70212a[AbstractC19527x.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f70212a[AbstractC19527x.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f70212a[AbstractC19527x.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* compiled from: NetworkRequestMetric.java */
    /* renamed from: cp3.h$b */
    public static final class b extends AbstractC19527x.a<C20435h, b> implements InterfaceC19516t0 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        /* renamed from: A */
        public b m59543A(long j14) {
            copyOnWrite();
            ((C20435h) this.instance).m59537e0(j14);
            return this;
        }

        /* renamed from: B */
        public b m59544B(String str) {
            copyOnWrite();
            ((C20435h) this.instance).m59538f0(str);
            return this;
        }

        /* renamed from: h */
        public b m59545h(Iterable<? extends C20438k> iterable) {
            copyOnWrite();
            ((C20435h) this.instance).m59539v(iterable);
            return this;
        }

        /* renamed from: i */
        public b m59546i() {
            copyOnWrite();
            ((C20435h) this.instance).m59491C().clear();
            return this;
        }

        /* renamed from: j */
        public b m59547j() {
            copyOnWrite();
            ((C20435h) this.instance).m59540w();
            return this;
        }

        /* renamed from: k */
        public long m59548k() {
            return ((C20435h) this.instance).m59518J();
        }

        /* renamed from: l */
        public String m59549l() {
            return ((C20435h) this.instance).m59519K();
        }

        /* renamed from: m */
        public boolean m59550m() {
            return ((C20435h) this.instance).m59520L();
        }

        /* renamed from: n */
        public boolean m59551n() {
            return ((C20435h) this.instance).m59522N();
        }

        /* renamed from: o */
        public boolean m59552o() {
            return ((C20435h) this.instance).m59526R();
        }

        /* renamed from: p */
        public b m59553p(Map<String, String> map) {
            copyOnWrite();
            ((C20435h) this.instance).m59491C().putAll(map);
            return this;
        }

        /* renamed from: q */
        public b m59554q(long j14) {
            copyOnWrite();
            ((C20435h) this.instance).m59528V(j14);
            return this;
        }

        /* renamed from: r */
        public b m59555r(d dVar) {
            copyOnWrite();
            ((C20435h) this.instance).m59529W(dVar);
            return this;
        }

        /* renamed from: t */
        public b m59556t(int i14) {
            copyOnWrite();
            ((C20435h) this.instance).m59530X(i14);
            return this;
        }

        /* renamed from: u */
        public b m59557u(e eVar) {
            copyOnWrite();
            ((C20435h) this.instance).m59531Y(eVar);
            return this;
        }

        /* renamed from: v */
        public b m59558v(long j14) {
            copyOnWrite();
            ((C20435h) this.instance).m59532Z(j14);
            return this;
        }

        /* renamed from: w */
        public b m59559w(String str) {
            copyOnWrite();
            ((C20435h) this.instance).m59533a0(str);
            return this;
        }

        /* renamed from: x */
        public b m59560x(long j14) {
            copyOnWrite();
            ((C20435h) this.instance).m59534b0(j14);
            return this;
        }

        /* renamed from: y */
        public b m59561y(long j14) {
            copyOnWrite();
            ((C20435h) this.instance).m59535c0(j14);
            return this;
        }

        /* renamed from: z */
        public b m59562z(long j14) {
            copyOnWrite();
            ((C20435h) this.instance).m59536d0(j14);
            return this;
        }

        public b() {
            super(C20435h.DEFAULT_INSTANCE);
        }
    }

    /* compiled from: NetworkRequestMetric.java */
    /* renamed from: cp3.h$c */
    public static final class c {

        /* renamed from: a */
        public static final C19492l0<String, String> f70213a;

        static {
            C19523v1.b bVar = C19523v1.b.f64700n;
            f70213a = C19492l0.m54570d(bVar, "", bVar, "");
        }
    }

    /* compiled from: NetworkRequestMetric.java */
    /* renamed from: cp3.h$d */
    public enum d implements C19531z.c {
        HTTP_METHOD_UNKNOWN(0),
        GET(1),
        PUT(2),
        POST(3),
        DELETE(4),
        HEAD(5),
        PATCH(6),
        OPTIONS(7),
        TRACE(8),
        CONNECT(9);


        /* renamed from: o */
        public static final C19531z.d<d> f70224o = new a();

        /* renamed from: d */
        public final int f70226d;

        /* compiled from: NetworkRequestMetric.java */
        /* renamed from: cp3.h$d$a */
        public class a implements C19531z.d<d> {
            @Override // com.google.protobuf.C19531z.d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public d findValueByNumber(int i14) {
                return d.m59564b(i14);
            }
        }

        /* compiled from: NetworkRequestMetric.java */
        /* renamed from: cp3.h$d$b */
        public static final class b implements C19531z.e {

            /* renamed from: a */
            public static final C19531z.e f70227a = new b();

            @Override // com.google.protobuf.C19531z.e
            public boolean isInRange(int i14) {
                return d.m59564b(i14) != null;
            }
        }

        d(int i14) {
            this.f70226d = i14;
        }

        /* renamed from: b */
        public static d m59564b(int i14) {
            switch (i14) {
                case 0:
                    return HTTP_METHOD_UNKNOWN;
                case 1:
                    return GET;
                case 2:
                    return PUT;
                case 3:
                    return POST;
                case 4:
                    return DELETE;
                case 5:
                    return HEAD;
                case 6:
                    return PATCH;
                case 7:
                    return OPTIONS;
                case 8:
                    return TRACE;
                case 9:
                    return CONNECT;
                default:
                    return null;
            }
        }

        /* renamed from: i */
        public static C19531z.e m59565i() {
            return b.f70227a;
        }

        @Override // com.google.protobuf.C19531z.c
        public final int getNumber() {
            return this.f70226d;
        }
    }

    /* compiled from: NetworkRequestMetric.java */
    /* renamed from: cp3.h$e */
    public enum e implements C19531z.c {
        NETWORK_CLIENT_ERROR_REASON_UNKNOWN(0),
        GENERIC_CLIENT_ERROR(1);


        /* renamed from: g */
        public static final C19531z.d<e> f70230g = new a();

        /* renamed from: d */
        public final int f70232d;

        /* compiled from: NetworkRequestMetric.java */
        /* renamed from: cp3.h$e$a */
        public class a implements C19531z.d<e> {
            @Override // com.google.protobuf.C19531z.d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public e findValueByNumber(int i14) {
                return e.m59568b(i14);
            }
        }

        /* compiled from: NetworkRequestMetric.java */
        /* renamed from: cp3.h$e$b */
        public static final class b implements C19531z.e {

            /* renamed from: a */
            public static final C19531z.e f70233a = new b();

            @Override // com.google.protobuf.C19531z.e
            public boolean isInRange(int i14) {
                return e.m59568b(i14) != null;
            }
        }

        e(int i14) {
            this.f70232d = i14;
        }

        /* renamed from: b */
        public static e m59568b(int i14) {
            if (i14 == 0) {
                return NETWORK_CLIENT_ERROR_REASON_UNKNOWN;
            }
            if (i14 != 1) {
                return null;
            }
            return GENERIC_CLIENT_ERROR;
        }

        /* renamed from: i */
        public static C19531z.e m59569i() {
            return b.f70233a;
        }

        @Override // com.google.protobuf.C19531z.c
        public final int getNumber() {
            return this.f70232d;
        }
    }

    static {
        C20435h c20435h = new C20435h();
        DEFAULT_INSTANCE = c20435h;
        AbstractC19527x.registerDefaultInstance(C20435h.class, c20435h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: C */
    public Map<String, String> m59491C() {
        return m59492T();
    }

    /* renamed from: T */
    private C19495m0<String, String> m59492T() {
        if (!this.customAttributes_.m54638j()) {
            this.customAttributes_ = this.customAttributes_.m54641p();
        }
        return this.customAttributes_;
    }

    /* renamed from: U */
    public static b m59493U() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static InterfaceC19463b1<C20435h> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* renamed from: z */
    public static C20435h m59509z() {
        return DEFAULT_INSTANCE;
    }

    /* renamed from: A */
    public d m59510A() {
        d dVarM59564b = d.m59564b(this.httpMethod_);
        return dVarM59564b == null ? d.HTTP_METHOD_UNKNOWN : dVarM59564b;
    }

    /* renamed from: B */
    public int m59511B() {
        return this.httpResponseCode_;
    }

    /* renamed from: D */
    public List<C20438k> m59512D() {
        return this.perfSessions_;
    }

    /* renamed from: E */
    public long m59513E() {
        return this.requestPayloadBytes_;
    }

    /* renamed from: F */
    public String m59514F() {
        return this.responseContentType_;
    }

    /* renamed from: G */
    public long m59515G() {
        return this.responsePayloadBytes_;
    }

    /* renamed from: H */
    public long m59516H() {
        return this.timeToRequestCompletedUs_;
    }

    /* renamed from: I */
    public long m59517I() {
        return this.timeToResponseCompletedUs_;
    }

    /* renamed from: J */
    public long m59518J() {
        return this.timeToResponseInitiatedUs_;
    }

    /* renamed from: K */
    public String m59519K() {
        return this.url_;
    }

    /* renamed from: L */
    public boolean m59520L() {
        return (this.bitField0_ & 128) != 0;
    }

    /* renamed from: M */
    public boolean m59521M() {
        return (this.bitField0_ & 2) != 0;
    }

    /* renamed from: N */
    public boolean m59522N() {
        return (this.bitField0_ & 32) != 0;
    }

    /* renamed from: O */
    public boolean m59523O() {
        return (this.bitField0_ & 4) != 0;
    }

    /* renamed from: P */
    public boolean m59524P() {
        return (this.bitField0_ & 8) != 0;
    }

    /* renamed from: Q */
    public boolean m59525Q() {
        return (this.bitField0_ & 256) != 0;
    }

    /* renamed from: R */
    public boolean m59526R() {
        return (this.bitField0_ & 1024) != 0;
    }

    /* renamed from: S */
    public boolean m59527S() {
        return (this.bitField0_ & 512) != 0;
    }

    /* renamed from: V */
    public final void m59528V(long j14) {
        this.bitField0_ |= 128;
        this.clientStartTimeUs_ = j14;
    }

    /* renamed from: W */
    public final void m59529W(d dVar) {
        this.httpMethod_ = dVar.getNumber();
        this.bitField0_ |= 2;
    }

    /* renamed from: X */
    public final void m59530X(int i14) {
        this.bitField0_ |= 32;
        this.httpResponseCode_ = i14;
    }

    /* renamed from: Y */
    public final void m59531Y(e eVar) {
        this.networkClientErrorReason_ = eVar.getNumber();
        this.bitField0_ |= 16;
    }

    /* renamed from: Z */
    public final void m59532Z(long j14) {
        this.bitField0_ |= 4;
        this.requestPayloadBytes_ = j14;
    }

    /* renamed from: a0 */
    public final void m59533a0(String str) {
        str.getClass();
        this.bitField0_ |= 64;
        this.responseContentType_ = str;
    }

    /* renamed from: b0 */
    public final void m59534b0(long j14) {
        this.bitField0_ |= 8;
        this.responsePayloadBytes_ = j14;
    }

    /* renamed from: c0 */
    public final void m59535c0(long j14) {
        this.bitField0_ |= 256;
        this.timeToRequestCompletedUs_ = j14;
    }

    /* renamed from: d0 */
    public final void m59536d0(long j14) {
        this.bitField0_ |= 1024;
        this.timeToResponseCompletedUs_ = j14;
    }

    @Override // com.google.protobuf.AbstractC19527x
    public final Object dynamicMethod(AbstractC19527x.f fVar, Object obj, Object obj2) {
        InterfaceC19463b1 bVar;
        a aVar = null;
        switch (a.f70212a[fVar.ordinal()]) {
            case 1:
                return new C20435h();
            case 2:
                return new b(aVar);
            case 3:
                return AbstractC19527x.newMessageInfo(DEFAULT_INSTANCE, "\u0001\r\u0000\u0001\u0001\r\r\u0001\u0001\u0000\u0001ဈ\u0000\u0002᠌\u0001\u0003ဂ\u0002\u0004ဂ\u0003\u0005င\u0005\u0006ဈ\u0006\u0007ဂ\u0007\bဂ\b\tဂ\t\nဂ\n\u000b᠌\u0004\f2\r\u001b", new Object[]{"bitField0_", "url_", "httpMethod_", d.m59565i(), "requestPayloadBytes_", "responsePayloadBytes_", "httpResponseCode_", "responseContentType_", "clientStartTimeUs_", "timeToRequestCompletedUs_", "timeToResponseInitiatedUs_", "timeToResponseCompletedUs_", "networkClientErrorReason_", e.m59569i(), "customAttributes_", c.f70213a, "perfSessions_", C20438k.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC19463b1<C20435h> interfaceC19463b1 = PARSER;
                if (interfaceC19463b1 != null) {
                    return interfaceC19463b1;
                }
                synchronized (C20435h.class) {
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

    /* renamed from: e0 */
    public final void m59537e0(long j14) {
        this.bitField0_ |= 512;
        this.timeToResponseInitiatedUs_ = j14;
    }

    /* renamed from: f0 */
    public final void m59538f0(String str) {
        str.getClass();
        this.bitField0_ |= 1;
        this.url_ = str;
    }

    /* renamed from: v */
    public final void m59539v(Iterable<? extends C20438k> iterable) {
        m59541x();
        AbstractC19458a.addAll((Iterable) iterable, (List) this.perfSessions_);
    }

    /* renamed from: w */
    public final void m59540w() {
        this.bitField0_ &= -65;
        this.responseContentType_ = m59509z().m59514F();
    }

    /* renamed from: x */
    public final void m59541x() {
        C19531z.i<C20438k> iVar = this.perfSessions_;
        if (iVar.mo54176g()) {
            return;
        }
        this.perfSessions_ = AbstractC19527x.mutableCopy(iVar);
    }

    /* renamed from: y */
    public long m59542y() {
        return this.clientStartTimeUs_;
    }
}
