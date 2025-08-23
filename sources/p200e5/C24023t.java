package p200e5;

import android.net.Uri;
import android.os.Bundle;
import androidx.media3.common.C4171b;
import androidx.media3.common.StreamKey;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import nm3.AbstractC55507l0;
import nm3.AbstractC55510m0;

/* compiled from: MediaItem.java */
/* renamed from: e5.t */
/* loaded from: classes.dex */
public final class C24023t {

    /* renamed from: i */
    public static final C24023t f84556i = new c().m70689a();

    /* renamed from: j */
    public static final String f84557j = C4197k0.m19193E0(0);

    /* renamed from: k */
    public static final String f84558k = C4197k0.m19193E0(1);

    /* renamed from: l */
    public static final String f84559l = C4197k0.m19193E0(2);

    /* renamed from: m */
    public static final String f84560m = C4197k0.m19193E0(3);

    /* renamed from: n */
    public static final String f84561n = C4197k0.m19193E0(4);

    /* renamed from: o */
    public static final String f84562o = C4197k0.m19193E0(5);

    /* renamed from: p */
    @Deprecated
    public static final InterfaceC24009h<C24023t> f84563p = new C23997b();

    /* renamed from: a */
    public final String f84564a;

    /* renamed from: b */
    public final h f84565b;

    /* renamed from: c */
    @Deprecated
    public final h f84566c;

    /* renamed from: d */
    public final g f84567d;

    /* renamed from: e */
    public final C4171b f84568e;

    /* renamed from: f */
    public final d f84569f;

    /* renamed from: g */
    @Deprecated
    public final e f84570g;

    /* renamed from: h */
    public final i f84571h;

    /* compiled from: MediaItem.java */
    /* renamed from: e5.t$b */
    public static final class b {
    }

    /* compiled from: MediaItem.java */
    /* renamed from: e5.t$c */
    public static final class c {

        /* renamed from: a */
        public String f84572a;

        /* renamed from: b */
        public Uri f84573b;

        /* renamed from: c */
        public String f84574c;

        /* renamed from: d */
        public d.a f84575d;

        /* renamed from: e */
        public f.a f84576e;

        /* renamed from: f */
        public List<StreamKey> f84577f;

        /* renamed from: g */
        public String f84578g;

        /* renamed from: h */
        public AbstractC55507l0<k> f84579h;

        /* renamed from: i */
        public Object f84580i;

        /* renamed from: j */
        public long f84581j;

        /* renamed from: k */
        public C4171b f84582k;

        /* renamed from: l */
        public g.a f84583l;

        /* renamed from: m */
        public i f84584m;

        /* renamed from: a */
        public C24023t m70689a() {
            h hVar;
            C4176a.m19076g(this.f84576e.f84628b == null || this.f84576e.f84627a != null);
            Uri uri = this.f84573b;
            if (uri != null) {
                hVar = new h(uri, this.f84574c, this.f84576e.f84627a != null ? this.f84576e.m70716i() : null, null, this.f84577f, this.f84578g, this.f84579h, this.f84580i, this.f84581j);
            } else {
                hVar = null;
            }
            String str = this.f84572a;
            if (str == null) {
                str = "";
            }
            String str2 = str;
            e eVarM70704g = this.f84575d.m70704g();
            g gVarM70723f = this.f84583l.m70723f();
            C4171b c4171b = this.f84582k;
            if (c4171b == null) {
                c4171b = C4171b.f22859G;
            }
            return new C24023t(str2, eVarM70704g, hVar, gVarM70723f, c4171b, this.f84584m);
        }

        /* renamed from: b */
        public c m70690b(d dVar) {
            this.f84575d = dVar.m70697a();
            return this;
        }

        /* renamed from: c */
        public c m70691c(g gVar) {
            this.f84583l = gVar.m70717a();
            return this;
        }

        /* renamed from: d */
        public c m70692d(String str) {
            this.f84572a = (String) C4176a.m19074e(str);
            return this;
        }

        /* renamed from: e */
        public c m70693e(List<k> list) {
            this.f84579h = AbstractC55507l0.m172900u(list);
            return this;
        }

        /* renamed from: f */
        public c m70694f(Object obj) {
            this.f84580i = obj;
            return this;
        }

        /* renamed from: g */
        public c m70695g(Uri uri) {
            this.f84573b = uri;
            return this;
        }

        /* renamed from: h */
        public c m70696h(String str) {
            return m70695g(str == null ? null : Uri.parse(str));
        }

        public c() {
            this.f84575d = new d.a();
            this.f84576e = new f.a();
            this.f84577f = Collections.EMPTY_LIST;
            this.f84579h = AbstractC55507l0.m172888A();
            this.f84583l = new g.a();
            this.f84584m = i.f84670d;
            this.f84581j = -9223372036854775807L;
        }

        public c(C24023t c24023t) {
            f.a aVar;
            this();
            this.f84575d = c24023t.f84569f.m70697a();
            this.f84572a = c24023t.f84564a;
            this.f84582k = c24023t.f84568e;
            this.f84583l = c24023t.f84567d.m70717a();
            this.f84584m = c24023t.f84571h;
            h hVar = c24023t.f84565b;
            if (hVar != null) {
                this.f84578g = hVar.f84665e;
                this.f84574c = hVar.f84662b;
                this.f84573b = hVar.f84661a;
                this.f84577f = hVar.f84664d;
                this.f84579h = hVar.f84666f;
                this.f84580i = hVar.f84668h;
                f fVar = hVar.f84663c;
                if (fVar != null) {
                    aVar = fVar.m70706b();
                } else {
                    aVar = new f.a();
                }
                this.f84576e = aVar;
                this.f84581j = hVar.f84669i;
            }
        }
    }

    /* compiled from: MediaItem.java */
    /* renamed from: e5.t$d */
    public static class d {

        /* renamed from: h */
        public static final d f84585h = new a().m70703f();

        /* renamed from: i */
        public static final String f84586i = C4197k0.m19193E0(0);

        /* renamed from: j */
        public static final String f84587j = C4197k0.m19193E0(1);

        /* renamed from: k */
        public static final String f84588k = C4197k0.m19193E0(2);

        /* renamed from: l */
        public static final String f84589l = C4197k0.m19193E0(3);

        /* renamed from: m */
        public static final String f84590m = C4197k0.m19193E0(4);

        /* renamed from: n */
        public static final String f84591n = C4197k0.m19193E0(5);

        /* renamed from: o */
        public static final String f84592o = C4197k0.m19193E0(6);

        /* renamed from: p */
        @Deprecated
        public static final InterfaceC24009h<e> f84593p = new C23997b();

        /* renamed from: a */
        public final long f84594a;

        /* renamed from: b */
        public final long f84595b;

        /* renamed from: c */
        public final long f84596c;

        /* renamed from: d */
        public final long f84597d;

        /* renamed from: e */
        public final boolean f84598e;

        /* renamed from: f */
        public final boolean f84599f;

        /* renamed from: g */
        public final boolean f84600g;

        /* compiled from: MediaItem.java */
        /* renamed from: e5.t$d$a */
        public static final class a {

            /* renamed from: a */
            public long f84601a;

            /* renamed from: b */
            public long f84602b;

            /* renamed from: c */
            public boolean f84603c;

            /* renamed from: d */
            public boolean f84604d;

            /* renamed from: e */
            public boolean f84605e;

            /* renamed from: f */
            public d m70703f() {
                return new d(this);
            }

            @Deprecated
            /* renamed from: g */
            public e m70704g() {
                return new e(this);
            }

            public a() {
                this.f84602b = Long.MIN_VALUE;
            }

            public a(d dVar) {
                this.f84601a = dVar.f84595b;
                this.f84602b = dVar.f84597d;
                this.f84603c = dVar.f84598e;
                this.f84604d = dVar.f84599f;
                this.f84605e = dVar.f84600g;
            }
        }

        /* renamed from: a */
        public a m70697a() {
            return new a();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return this.f84595b == dVar.f84595b && this.f84597d == dVar.f84597d && this.f84598e == dVar.f84598e && this.f84599f == dVar.f84599f && this.f84600g == dVar.f84600g;
        }

        public int hashCode() {
            long j14 = this.f84595b;
            int i14 = ((int) (j14 ^ (j14 >>> 32))) * 31;
            long j15 = this.f84597d;
            return ((((((i14 + ((int) ((j15 >>> 32) ^ j15))) * 31) + (this.f84598e ? 1 : 0)) * 31) + (this.f84599f ? 1 : 0)) * 31) + (this.f84600g ? 1 : 0);
        }

        public d(a aVar) {
            this.f84594a = C4197k0.m19307x1(aVar.f84601a);
            this.f84596c = C4197k0.m19307x1(aVar.f84602b);
            this.f84595b = aVar.f84601a;
            this.f84597d = aVar.f84602b;
            this.f84598e = aVar.f84603c;
            this.f84599f = aVar.f84604d;
            this.f84600g = aVar.f84605e;
        }
    }

    /* compiled from: MediaItem.java */
    @Deprecated
    /* renamed from: e5.t$e */
    public static final class e extends d {

        /* renamed from: q */
        public static final e f84606q = new d.a().m70704g();

        public e(d.a aVar) {
            super(aVar);
        }
    }

    /* compiled from: MediaItem.java */
    /* renamed from: e5.t$f */
    public static final class f {

        /* renamed from: l */
        public static final String f84607l = C4197k0.m19193E0(0);

        /* renamed from: m */
        public static final String f84608m = C4197k0.m19193E0(1);

        /* renamed from: n */
        public static final String f84609n = C4197k0.m19193E0(2);

        /* renamed from: o */
        public static final String f84610o = C4197k0.m19193E0(3);

        /* renamed from: p */
        public static final String f84611p = C4197k0.m19193E0(4);

        /* renamed from: q */
        public static final String f84612q = C4197k0.m19193E0(5);

        /* renamed from: r */
        public static final String f84613r = C4197k0.m19193E0(6);

        /* renamed from: s */
        public static final String f84614s = C4197k0.m19193E0(7);

        /* renamed from: t */
        @Deprecated
        public static final InterfaceC24009h<f> f84615t = new C23997b();

        /* renamed from: a */
        public final UUID f84616a;

        /* renamed from: b */
        @Deprecated
        public final UUID f84617b;

        /* renamed from: c */
        public final Uri f84618c;

        /* renamed from: d */
        @Deprecated
        public final AbstractC55510m0<String, String> f84619d;

        /* renamed from: e */
        public final AbstractC55510m0<String, String> f84620e;

        /* renamed from: f */
        public final boolean f84621f;

        /* renamed from: g */
        public final boolean f84622g;

        /* renamed from: h */
        public final boolean f84623h;

        /* renamed from: i */
        @Deprecated
        public final AbstractC55507l0<Integer> f84624i;

        /* renamed from: j */
        public final AbstractC55507l0<Integer> f84625j;

        /* renamed from: k */
        public final byte[] f84626k;

        /* renamed from: b */
        public a m70706b() {
            return new a();
        }

        /* renamed from: c */
        public byte[] m70707c() {
            byte[] bArr = this.f84626k;
            if (bArr != null) {
                return Arrays.copyOf(bArr, bArr.length);
            }
            return null;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            return this.f84616a.equals(fVar.f84616a) && C4197k0.m19242c(this.f84618c, fVar.f84618c) && C4197k0.m19242c(this.f84620e, fVar.f84620e) && this.f84621f == fVar.f84621f && this.f84623h == fVar.f84623h && this.f84622g == fVar.f84622g && this.f84625j.equals(fVar.f84625j) && Arrays.equals(this.f84626k, fVar.f84626k);
        }

        public int hashCode() {
            int iHashCode = this.f84616a.hashCode() * 31;
            Uri uri = this.f84618c;
            return ((((((((((((iHashCode + (uri != null ? uri.hashCode() : 0)) * 31) + this.f84620e.hashCode()) * 31) + (this.f84621f ? 1 : 0)) * 31) + (this.f84623h ? 1 : 0)) * 31) + (this.f84622g ? 1 : 0)) * 31) + this.f84625j.hashCode()) * 31) + Arrays.hashCode(this.f84626k);
        }

        /* compiled from: MediaItem.java */
        /* renamed from: e5.t$f$a */
        public static final class a {

            /* renamed from: a */
            public UUID f84627a;

            /* renamed from: b */
            public Uri f84628b;

            /* renamed from: c */
            public AbstractC55510m0<String, String> f84629c;

            /* renamed from: d */
            public boolean f84630d;

            /* renamed from: e */
            public boolean f84631e;

            /* renamed from: f */
            public boolean f84632f;

            /* renamed from: g */
            public AbstractC55507l0<Integer> f84633g;

            /* renamed from: h */
            public byte[] f84634h;

            /* renamed from: i */
            public f m70716i() {
                return new f(this);
            }

            @Deprecated
            public a() {
                this.f84629c = AbstractC55510m0.m172918o();
                this.f84631e = true;
                this.f84633g = AbstractC55507l0.m172888A();
            }

            public a(f fVar) {
                this.f84627a = fVar.f84616a;
                this.f84628b = fVar.f84618c;
                this.f84629c = fVar.f84620e;
                this.f84630d = fVar.f84621f;
                this.f84631e = fVar.f84622g;
                this.f84632f = fVar.f84623h;
                this.f84633g = fVar.f84625j;
                this.f84634h = fVar.f84626k;
            }
        }

        public f(a aVar) {
            C4176a.m19076g((aVar.f84632f && aVar.f84628b == null) ? false : true);
            UUID uuid = (UUID) C4176a.m19074e(aVar.f84627a);
            this.f84616a = uuid;
            this.f84617b = uuid;
            this.f84618c = aVar.f84628b;
            this.f84619d = aVar.f84629c;
            this.f84620e = aVar.f84629c;
            this.f84621f = aVar.f84630d;
            this.f84623h = aVar.f84632f;
            this.f84622g = aVar.f84631e;
            this.f84624i = aVar.f84633g;
            this.f84625j = aVar.f84633g;
            this.f84626k = aVar.f84634h != null ? Arrays.copyOf(aVar.f84634h, aVar.f84634h.length) : null;
        }
    }

    /* compiled from: MediaItem.java */
    /* renamed from: e5.t$g */
    public static final class g {

        /* renamed from: f */
        public static final g f84635f = new a().m70723f();

        /* renamed from: g */
        public static final String f84636g = C4197k0.m19193E0(0);

        /* renamed from: h */
        public static final String f84637h = C4197k0.m19193E0(1);

        /* renamed from: i */
        public static final String f84638i = C4197k0.m19193E0(2);

        /* renamed from: j */
        public static final String f84639j = C4197k0.m19193E0(3);

        /* renamed from: k */
        public static final String f84640k = C4197k0.m19193E0(4);

        /* renamed from: l */
        @Deprecated
        public static final InterfaceC24009h<g> f84641l = new C23997b();

        /* renamed from: a */
        public final long f84642a;

        /* renamed from: b */
        public final long f84643b;

        /* renamed from: c */
        public final long f84644c;

        /* renamed from: d */
        public final float f84645d;

        /* renamed from: e */
        public final float f84646e;

        /* compiled from: MediaItem.java */
        /* renamed from: e5.t$g$a */
        public static final class a {

            /* renamed from: a */
            public long f84647a;

            /* renamed from: b */
            public long f84648b;

            /* renamed from: c */
            public long f84649c;

            /* renamed from: d */
            public float f84650d;

            /* renamed from: e */
            public float f84651e;

            /* renamed from: f */
            public g m70723f() {
                return new g(this);
            }

            /* renamed from: g */
            public a m70724g(long j14) {
                this.f84649c = j14;
                return this;
            }

            /* renamed from: h */
            public a m70725h(float f14) {
                this.f84651e = f14;
                return this;
            }

            /* renamed from: i */
            public a m70726i(long j14) {
                this.f84648b = j14;
                return this;
            }

            /* renamed from: j */
            public a m70727j(float f14) {
                this.f84650d = f14;
                return this;
            }

            /* renamed from: k */
            public a m70728k(long j14) {
                this.f84647a = j14;
                return this;
            }

            public a() {
                this.f84647a = -9223372036854775807L;
                this.f84648b = -9223372036854775807L;
                this.f84649c = -9223372036854775807L;
                this.f84650d = -3.4028235E38f;
                this.f84651e = -3.4028235E38f;
            }

            public a(g gVar) {
                this.f84647a = gVar.f84642a;
                this.f84648b = gVar.f84643b;
                this.f84649c = gVar.f84644c;
                this.f84650d = gVar.f84645d;
                this.f84651e = gVar.f84646e;
            }
        }

        /* renamed from: a */
        public a m70717a() {
            return new a();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            return this.f84642a == gVar.f84642a && this.f84643b == gVar.f84643b && this.f84644c == gVar.f84644c && this.f84645d == gVar.f84645d && this.f84646e == gVar.f84646e;
        }

        public int hashCode() {
            long j14 = this.f84642a;
            long j15 = this.f84643b;
            int i14 = ((((int) (j14 ^ (j14 >>> 32))) * 31) + ((int) (j15 ^ (j15 >>> 32)))) * 31;
            long j16 = this.f84644c;
            int i15 = (i14 + ((int) ((j16 >>> 32) ^ j16))) * 31;
            float f14 = this.f84645d;
            int iFloatToIntBits = (i15 + (f14 != 0.0f ? Float.floatToIntBits(f14) : 0)) * 31;
            float f15 = this.f84646e;
            return iFloatToIntBits + (f15 != 0.0f ? Float.floatToIntBits(f15) : 0);
        }

        public g(a aVar) {
            this(aVar.f84647a, aVar.f84648b, aVar.f84649c, aVar.f84650d, aVar.f84651e);
        }

        @Deprecated
        public g(long j14, long j15, long j16, float f14, float f15) {
            this.f84642a = j14;
            this.f84643b = j15;
            this.f84644c = j16;
            this.f84645d = f14;
            this.f84646e = f15;
        }
    }

    /* compiled from: MediaItem.java */
    /* renamed from: e5.t$h */
    public static final class h {

        /* renamed from: j */
        public static final String f84652j = C4197k0.m19193E0(0);

        /* renamed from: k */
        public static final String f84653k = C4197k0.m19193E0(1);

        /* renamed from: l */
        public static final String f84654l = C4197k0.m19193E0(2);

        /* renamed from: m */
        public static final String f84655m = C4197k0.m19193E0(3);

        /* renamed from: n */
        public static final String f84656n = C4197k0.m19193E0(4);

        /* renamed from: o */
        public static final String f84657o = C4197k0.m19193E0(5);

        /* renamed from: p */
        public static final String f84658p = C4197k0.m19193E0(6);

        /* renamed from: q */
        public static final String f84659q = C4197k0.m19193E0(7);

        /* renamed from: r */
        @Deprecated
        public static final InterfaceC24009h<h> f84660r = new C23997b();

        /* renamed from: a */
        public final Uri f84661a;

        /* renamed from: b */
        public final String f84662b;

        /* renamed from: c */
        public final f f84663c;

        /* renamed from: d */
        public final List<StreamKey> f84664d;

        /* renamed from: e */
        public final String f84665e;

        /* renamed from: f */
        public final AbstractC55507l0<k> f84666f;

        /* renamed from: g */
        @Deprecated
        public final List<j> f84667g;

        /* renamed from: h */
        public final Object f84668h;

        /* renamed from: i */
        public final long f84669i;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            return this.f84661a.equals(hVar.f84661a) && C4197k0.m19242c(this.f84662b, hVar.f84662b) && C4197k0.m19242c(this.f84663c, hVar.f84663c) && C4197k0.m19242c(null, null) && this.f84664d.equals(hVar.f84664d) && C4197k0.m19242c(this.f84665e, hVar.f84665e) && this.f84666f.equals(hVar.f84666f) && C4197k0.m19242c(this.f84668h, hVar.f84668h) && C4197k0.m19242c(Long.valueOf(this.f84669i), Long.valueOf(hVar.f84669i));
        }

        public int hashCode() {
            int iHashCode = this.f84661a.hashCode() * 31;
            String str = this.f84662b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            f fVar = this.f84663c;
            int iHashCode3 = (((iHashCode2 + (fVar == null ? 0 : fVar.hashCode())) * 961) + this.f84664d.hashCode()) * 31;
            String str2 = this.f84665e;
            int iHashCode4 = (((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f84666f.hashCode()) * 31;
            return (int) (((iHashCode4 + (this.f84668h != null ? r1.hashCode() : 0)) * 31) + this.f84669i);
        }

        public h(Uri uri, String str, f fVar, b bVar, List<StreamKey> list, String str2, AbstractC55507l0<k> abstractC55507l0, Object obj, long j14) {
            this.f84661a = uri;
            this.f84662b = C24025v.m70767s(str);
            this.f84663c = fVar;
            this.f84664d = list;
            this.f84665e = str2;
            this.f84666f = abstractC55507l0;
            AbstractC55507l0.a aVarM172898s = AbstractC55507l0.m172898s();
            for (int i14 = 0; i14 < abstractC55507l0.size(); i14++) {
                aVarM172898s.mo172869a(abstractC55507l0.get(i14).m70733a().m70743j());
            }
            this.f84667g = aVarM172898s.m172910k();
            this.f84668h = obj;
            this.f84669i = j14;
        }
    }

    /* compiled from: MediaItem.java */
    /* renamed from: e5.t$i */
    public static final class i {

        /* renamed from: d */
        public static final i f84670d = new a().m70732d();

        /* renamed from: e */
        public static final String f84671e = C4197k0.m19193E0(0);

        /* renamed from: f */
        public static final String f84672f = C4197k0.m19193E0(1);

        /* renamed from: g */
        public static final String f84673g = C4197k0.m19193E0(2);

        /* renamed from: h */
        @Deprecated
        public static final InterfaceC24009h<i> f84674h = new C23997b();

        /* renamed from: a */
        public final Uri f84675a;

        /* renamed from: b */
        public final String f84676b;

        /* renamed from: c */
        public final Bundle f84677c;

        /* compiled from: MediaItem.java */
        /* renamed from: e5.t$i$a */
        public static final class a {

            /* renamed from: a */
            public Uri f84678a;

            /* renamed from: b */
            public String f84679b;

            /* renamed from: c */
            public Bundle f84680c;

            /* renamed from: d */
            public i m70732d() {
                return new i(this);
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof i)) {
                return false;
            }
            i iVar = (i) obj;
            if (C4197k0.m19242c(this.f84675a, iVar.f84675a) && C4197k0.m19242c(this.f84676b, iVar.f84676b)) {
                if ((this.f84677c == null) == (iVar.f84677c == null)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            Uri uri = this.f84675a;
            int iHashCode = (uri == null ? 0 : uri.hashCode()) * 31;
            String str = this.f84676b;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.f84677c != null ? 1 : 0);
        }

        public i(a aVar) {
            this.f84675a = aVar.f84678a;
            this.f84676b = aVar.f84679b;
            this.f84677c = aVar.f84680c;
        }
    }

    /* compiled from: MediaItem.java */
    @Deprecated
    /* renamed from: e5.t$j */
    public static final class j extends k {
        public j(k.a aVar) {
            super(aVar);
        }
    }

    /* compiled from: MediaItem.java */
    /* renamed from: e5.t$k */
    public static class k {

        /* renamed from: h */
        public static final String f84681h = C4197k0.m19193E0(0);

        /* renamed from: i */
        public static final String f84682i = C4197k0.m19193E0(1);

        /* renamed from: j */
        public static final String f84683j = C4197k0.m19193E0(2);

        /* renamed from: k */
        public static final String f84684k = C4197k0.m19193E0(3);

        /* renamed from: l */
        public static final String f84685l = C4197k0.m19193E0(4);

        /* renamed from: m */
        public static final String f84686m = C4197k0.m19193E0(5);

        /* renamed from: n */
        public static final String f84687n = C4197k0.m19193E0(6);

        /* renamed from: o */
        @Deprecated
        public static final InterfaceC24009h<k> f84688o = new C23997b();

        /* renamed from: a */
        public final Uri f84689a;

        /* renamed from: b */
        public final String f84690b;

        /* renamed from: c */
        public final String f84691c;

        /* renamed from: d */
        public final int f84692d;

        /* renamed from: e */
        public final int f84693e;

        /* renamed from: f */
        public final String f84694f;

        /* renamed from: g */
        public final String f84695g;

        /* compiled from: MediaItem.java */
        /* renamed from: e5.t$k$a */
        public static final class a {

            /* renamed from: a */
            public Uri f84696a;

            /* renamed from: b */
            public String f84697b;

            /* renamed from: c */
            public String f84698c;

            /* renamed from: d */
            public int f84699d;

            /* renamed from: e */
            public int f84700e;

            /* renamed from: f */
            public String f84701f;

            /* renamed from: g */
            public String f84702g;

            /* renamed from: i */
            public k m70742i() {
                return new k(this);
            }

            /* renamed from: j */
            public final j m70743j() {
                return new j(this);
            }

            /* renamed from: k */
            public a m70744k(String str) {
                this.f84698c = str;
                return this;
            }

            /* renamed from: l */
            public a m70745l(String str) {
                this.f84697b = C24025v.m70767s(str);
                return this;
            }

            /* renamed from: m */
            public a m70746m(int i14) {
                this.f84699d = i14;
                return this;
            }

            public a(Uri uri) {
                this.f84696a = uri;
            }

            public a(k kVar) {
                this.f84696a = kVar.f84689a;
                this.f84697b = kVar.f84690b;
                this.f84698c = kVar.f84691c;
                this.f84699d = kVar.f84692d;
                this.f84700e = kVar.f84693e;
                this.f84701f = kVar.f84694f;
                this.f84702g = kVar.f84695g;
            }
        }

        /* renamed from: a */
        public a m70733a() {
            return new a();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof k)) {
                return false;
            }
            k kVar = (k) obj;
            return this.f84689a.equals(kVar.f84689a) && C4197k0.m19242c(this.f84690b, kVar.f84690b) && C4197k0.m19242c(this.f84691c, kVar.f84691c) && this.f84692d == kVar.f84692d && this.f84693e == kVar.f84693e && C4197k0.m19242c(this.f84694f, kVar.f84694f) && C4197k0.m19242c(this.f84695g, kVar.f84695g);
        }

        public int hashCode() {
            int iHashCode = this.f84689a.hashCode() * 31;
            String str = this.f84690b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f84691c;
            int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f84692d) * 31) + this.f84693e) * 31;
            String str3 = this.f84694f;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.f84695g;
            return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
        }

        public k(a aVar) {
            this.f84689a = aVar.f84696a;
            this.f84690b = aVar.f84697b;
            this.f84691c = aVar.f84698c;
            this.f84692d = aVar.f84699d;
            this.f84693e = aVar.f84700e;
            this.f84694f = aVar.f84701f;
            this.f84695g = aVar.f84702g;
        }
    }

    /* renamed from: b */
    public static C24023t m70687b(String str) {
        return new c().m70696h(str).m70689a();
    }

    /* renamed from: a */
    public c m70688a() {
        return new c();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C24023t)) {
            return false;
        }
        C24023t c24023t = (C24023t) obj;
        return C4197k0.m19242c(this.f84564a, c24023t.f84564a) && this.f84569f.equals(c24023t.f84569f) && C4197k0.m19242c(this.f84565b, c24023t.f84565b) && C4197k0.m19242c(this.f84567d, c24023t.f84567d) && C4197k0.m19242c(this.f84568e, c24023t.f84568e) && C4197k0.m19242c(this.f84571h, c24023t.f84571h);
    }

    public int hashCode() {
        int iHashCode = this.f84564a.hashCode() * 31;
        h hVar = this.f84565b;
        return ((((((((iHashCode + (hVar != null ? hVar.hashCode() : 0)) * 31) + this.f84567d.hashCode()) * 31) + this.f84569f.hashCode()) * 31) + this.f84568e.hashCode()) * 31) + this.f84571h.hashCode();
    }

    public C24023t(String str, e eVar, h hVar, g gVar, C4171b c4171b, i iVar) {
        this.f84564a = str;
        this.f84565b = hVar;
        this.f84566c = hVar;
        this.f84567d = gVar;
        this.f84568e = c4171b;
        this.f84569f = eVar;
        this.f84570g = eVar;
        this.f84571h = iVar;
    }
}
