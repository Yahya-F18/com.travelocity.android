package cp3;

import com.google.protobuf.AbstractC19458a;
import com.google.protobuf.AbstractC19527x;
import com.google.protobuf.C19492l0;
import com.google.protobuf.C19495m0;
import com.google.protobuf.C19523v1;
import com.google.protobuf.C19531z;
import com.google.protobuf.InterfaceC19463b1;
import com.google.protobuf.InterfaceC19516t0;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* compiled from: TraceMetric.java */
/* renamed from: cp3.m */
/* loaded from: classes10.dex */
public final class C20440m extends AbstractC19527x<C20440m, b> implements InterfaceC19516t0 {
    public static final int CLIENT_START_TIME_US_FIELD_NUMBER = 4;
    public static final int COUNTERS_FIELD_NUMBER = 6;
    public static final int CUSTOM_ATTRIBUTES_FIELD_NUMBER = 8;
    private static final C20440m DEFAULT_INSTANCE;
    public static final int DURATION_US_FIELD_NUMBER = 5;
    public static final int IS_AUTO_FIELD_NUMBER = 2;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile InterfaceC19463b1<C20440m> PARSER = null;
    public static final int PERF_SESSIONS_FIELD_NUMBER = 9;
    public static final int SUBTRACES_FIELD_NUMBER = 7;
    private int bitField0_;
    private long clientStartTimeUs_;
    private long durationUs_;
    private boolean isAuto_;
    private C19495m0<String, Long> counters_ = C19495m0.m54634e();
    private C19495m0<String, String> customAttributes_ = C19495m0.m54634e();
    private String name_ = "";
    private C19531z.i<C20440m> subtraces_ = AbstractC19527x.emptyProtobufList();
    private C19531z.i<C20438k> perfSessions_ = AbstractC19527x.emptyProtobufList();

    /* compiled from: TraceMetric.java */
    /* renamed from: cp3.m$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f70242a;

        static {
            int[] iArr = new int[AbstractC19527x.f.values().length];
            f70242a = iArr;
            try {
                iArr[AbstractC19527x.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f70242a[AbstractC19527x.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f70242a[AbstractC19527x.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f70242a[AbstractC19527x.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f70242a[AbstractC19527x.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f70242a[AbstractC19527x.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f70242a[AbstractC19527x.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* compiled from: TraceMetric.java */
    /* renamed from: cp3.m$b */
    public static final class b extends AbstractC19527x.a<C20440m, b> implements InterfaceC19516t0 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        /* renamed from: h */
        public b m59642h(Iterable<? extends C20438k> iterable) {
            copyOnWrite();
            ((C20440m) this.instance).m59623q(iterable);
            return this;
        }

        /* renamed from: i */
        public b m59643i(Iterable<? extends C20440m> iterable) {
            copyOnWrite();
            ((C20440m) this.instance).m59634r(iterable);
            return this;
        }

        /* renamed from: j */
        public b m59644j(C20438k c20438k) {
            copyOnWrite();
            ((C20440m) this.instance).m59635s(c20438k);
            return this;
        }

        /* renamed from: k */
        public b m59645k(C20440m c20440m) {
            copyOnWrite();
            ((C20440m) this.instance).m59636t(c20440m);
            return this;
        }

        /* renamed from: l */
        public b m59646l(Map<String, Long> map) {
            copyOnWrite();
            ((C20440m) this.instance).m59626C().putAll(map);
            return this;
        }

        /* renamed from: m */
        public b m59647m(Map<String, String> map) {
            copyOnWrite();
            ((C20440m) this.instance).m59609D().putAll(map);
            return this;
        }

        /* renamed from: n */
        public b m59648n(String str, long j14) {
            str.getClass();
            copyOnWrite();
            ((C20440m) this.instance).m59626C().put(str, Long.valueOf(j14));
            return this;
        }

        /* renamed from: o */
        public b m59649o(String str, String str2) {
            str.getClass();
            str2.getClass();
            copyOnWrite();
            ((C20440m) this.instance).m59609D().put(str, str2);
            return this;
        }

        /* renamed from: p */
        public b m59650p(long j14) {
            copyOnWrite();
            ((C20440m) this.instance).m59612M(j14);
            return this;
        }

        /* renamed from: q */
        public b m59651q(long j14) {
            copyOnWrite();
            ((C20440m) this.instance).m59633N(j14);
            return this;
        }

        /* renamed from: r */
        public b m59652r(String str) {
            copyOnWrite();
            ((C20440m) this.instance).setName(str);
            return this;
        }

        public b() {
            super(C20440m.DEFAULT_INSTANCE);
        }
    }

    /* compiled from: TraceMetric.java */
    /* renamed from: cp3.m$c */
    public static final class c {

        /* renamed from: a */
        public static final C19492l0<String, Long> f70243a = C19492l0.m54570d(C19523v1.b.f64700n, "", C19523v1.b.f64694h, 0L);
    }

    /* compiled from: TraceMetric.java */
    /* renamed from: cp3.m$d */
    public static final class d {

        /* renamed from: a */
        public static final C19492l0<String, String> f70244a;

        static {
            C19523v1.b bVar = C19523v1.b.f64700n;
            f70244a = C19492l0.m54570d(bVar, "", bVar, "");
        }
    }

    static {
        C20440m c20440m = new C20440m();
        DEFAULT_INSTANCE = c20440m;
        AbstractC19527x.registerDefaultInstance(C20440m.class, c20440m);
    }

    /* renamed from: A */
    public static C20440m m59608A() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: D */
    public Map<String, String> m59609D() {
        return m59610K();
    }

    /* renamed from: K */
    private C19495m0<String, String> m59610K() {
        if (!this.customAttributes_.m54638j()) {
            this.customAttributes_ = this.customAttributes_.m54641p();
        }
        return this.customAttributes_;
    }

    /* renamed from: L */
    public static b m59611L() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M */
    public void m59612M(long j14) {
        this.bitField0_ |= 4;
        this.clientStartTimeUs_ = j14;
    }

    public static InterfaceC19463b1<C20440m> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public void m59623q(Iterable<? extends C20438k> iterable) {
        m59624v();
        AbstractC19458a.addAll((Iterable) iterable, (List) this.perfSessions_);
    }

    /* renamed from: v */
    private void m59624v() {
        C19531z.i<C20438k> iVar = this.perfSessions_;
        if (iVar.mo54176g()) {
            return;
        }
        this.perfSessions_ = AbstractC19527x.mutableCopy(iVar);
    }

    /* renamed from: B */
    public long m59625B() {
        return this.durationUs_;
    }

    /* renamed from: C */
    public final Map<String, Long> m59626C() {
        return m59632J();
    }

    /* renamed from: E */
    public List<C20438k> m59627E() {
        return this.perfSessions_;
    }

    /* renamed from: F */
    public List<C20440m> m59628F() {
        return this.subtraces_;
    }

    /* renamed from: G */
    public boolean m59629G() {
        return (this.bitField0_ & 4) != 0;
    }

    /* renamed from: H */
    public final C19495m0<String, Long> m59630H() {
        return this.counters_;
    }

    /* renamed from: I */
    public final C19495m0<String, String> m59631I() {
        return this.customAttributes_;
    }

    /* renamed from: J */
    public final C19495m0<String, Long> m59632J() {
        if (!this.counters_.m54638j()) {
            this.counters_ = this.counters_.m54641p();
        }
        return this.counters_;
    }

    /* renamed from: N */
    public final void m59633N(long j14) {
        this.bitField0_ |= 8;
        this.durationUs_ = j14;
    }

    @Override // com.google.protobuf.AbstractC19527x
    public final Object dynamicMethod(AbstractC19527x.f fVar, Object obj, Object obj2) {
        InterfaceC19463b1 bVar;
        int i14 = a.f70242a[fVar.ordinal()];
        a aVar = null;
        switch (i14) {
            case 1:
                return new C20440m();
            case 2:
                return new b(aVar);
            case 3:
                return AbstractC19527x.newMessageInfo(DEFAULT_INSTANCE, "\u0001\b\u0000\u0001\u0001\t\b\u0002\u0002\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0004ဂ\u0002\u0005ဂ\u0003\u00062\u0007\u001b\b2\t\u001b", new Object[]{"bitField0_", "name_", "isAuto_", "clientStartTimeUs_", "durationUs_", "counters_", c.f70243a, "subtraces_", C20440m.class, "customAttributes_", d.f70244a, "perfSessions_", C20438k.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC19463b1<C20440m> interfaceC19463b1 = PARSER;
                if (interfaceC19463b1 != null) {
                    return interfaceC19463b1;
                }
                synchronized (C20440m.class) {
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

    public String getName() {
        return this.name_;
    }

    /* renamed from: r */
    public final void m59634r(Iterable<? extends C20440m> iterable) {
        m59638w();
        AbstractC19458a.addAll((Iterable) iterable, (List) this.subtraces_);
    }

    /* renamed from: s */
    public final void m59635s(C20438k c20438k) {
        c20438k.getClass();
        m59624v();
        this.perfSessions_.add(c20438k);
    }

    public final void setName(String str) {
        str.getClass();
        this.bitField0_ |= 1;
        this.name_ = str;
    }

    /* renamed from: t */
    public final void m59636t(C20440m c20440m) {
        c20440m.getClass();
        m59638w();
        this.subtraces_.add(c20440m);
    }

    /* renamed from: u */
    public boolean m59637u(String str) {
        str.getClass();
        return m59631I().containsKey(str);
    }

    /* renamed from: w */
    public final void m59638w() {
        C19531z.i<C20440m> iVar = this.subtraces_;
        if (iVar.mo54176g()) {
            return;
        }
        this.subtraces_ = AbstractC19527x.mutableCopy(iVar);
    }

    /* renamed from: x */
    public int m59639x() {
        return m59630H().size();
    }

    /* renamed from: y */
    public Map<String, Long> m59640y() {
        return Collections.unmodifiableMap(m59630H());
    }

    /* renamed from: z */
    public Map<String, String> m59641z() {
        return Collections.unmodifiableMap(m59631I());
    }
}
