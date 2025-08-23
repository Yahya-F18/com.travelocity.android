package p465o5;

import android.net.Uri;
import android.os.Handler;
import android.util.SparseIntArray;
import androidx.media3.common.C4165a;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.Metadata;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4203p;
import androidx.media3.common.util.C4212y;
import androidx.media3.datasource.HttpDataSource$InvalidResponseCodeException;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.C4350h1;
import androidx.media3.exoplayer.C4373k1;
import androidx.media3.exoplayer.C4382m2;
import androidx.media3.exoplayer.drm.InterfaceC4327b;
import androidx.media3.exoplayer.drm.InterfaceC4328c;
import androidx.media3.exoplayer.source.C4442t;
import androidx.media3.exoplayer.source.InterfaceC4435m;
import androidx.media3.exoplayer.source.InterfaceC4443u;
import androidx.media3.exoplayer.upstream.InterfaceC4462b;
import androidx.media3.exoplayer.upstream.Loader;
import androidx.media3.extractor.metadata.emsg.EventMessage;
import androidx.media3.extractor.metadata.id3.PrivFrame;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import nm3.AbstractC55507l0;
import nm3.C55528s0;
import p037b6.C6089p;
import p037b6.InterfaceC6078j0;
import p037b6.InterfaceC6086n0;
import p037b6.InterfaceC6095s;
import p200e5.C24000c0;
import p200e5.C24025v;
import p200e5.InterfaceC24014k;
import p400l6.C43068a;
import p465o5.C56989f;
import p632u5.C74788i0;
import p632u5.C74793n;
import p632u5.C74794o;
import p632u5.InterfaceC74776c0;
import p663v5.AbstractC77264b;
import p728x5.C81578c0;
import p765y5.InterfaceC84841b;
import qm3.C62655e;

/* compiled from: HlsSampleStreamWrapper.java */
/* renamed from: o5.r */
/* loaded from: classes.dex */
public final class C57001r implements Loader.InterfaceC4455b<AbstractC77264b>, Loader.InterfaceC4459f, InterfaceC4443u, InterfaceC6095s, C4442t.d {

    /* renamed from: v0 */
    public static final Set<Integer> f225875v0 = Collections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));

    /* renamed from: A */
    public Set<Integer> f225876A;

    /* renamed from: B */
    public SparseIntArray f225877B;

    /* renamed from: C */
    public InterfaceC6086n0 f225878C;

    /* renamed from: D */
    public int f225879D;

    /* renamed from: E */
    public int f225880E;

    /* renamed from: F */
    public boolean f225881F;

    /* renamed from: G */
    public boolean f225882G;

    /* renamed from: H */
    public int f225883H;

    /* renamed from: I */
    public C4165a f225884I;

    /* renamed from: J */
    public C4165a f225885J;

    /* renamed from: K */
    public boolean f225886K;

    /* renamed from: L */
    public C74788i0 f225887L;

    /* renamed from: M */
    public Set<C24000c0> f225888M;

    /* renamed from: N */
    public int[] f225889N;

    /* renamed from: O */
    public int f225890O;

    /* renamed from: P */
    public boolean f225891P;

    /* renamed from: Q */
    public boolean[] f225892Q;

    /* renamed from: R */
    public boolean[] f225893R;

    /* renamed from: S */
    public long f225894S;

    /* renamed from: T */
    public long f225895T;

    /* renamed from: U */
    public boolean f225896U;

    /* renamed from: V */
    public boolean f225897V;

    /* renamed from: W */
    public boolean f225898W;

    /* renamed from: X */
    public boolean f225899X;

    /* renamed from: Y */
    public long f225900Y;

    /* renamed from: Z */
    public DrmInitData f225901Z;

    /* renamed from: d */
    public final String f225902d;

    /* renamed from: e */
    public final int f225903e;

    /* renamed from: f */
    public final b f225904f;

    /* renamed from: g */
    public final C56989f f225905g;

    /* renamed from: h */
    public final InterfaceC84841b f225906h;

    /* renamed from: i */
    public final C4165a f225907i;

    /* renamed from: j */
    public final InterfaceC4328c f225908j;

    /* renamed from: k */
    public final InterfaceC4327b.a f225909k;

    /* renamed from: l */
    public final InterfaceC4462b f225910l;

    /* renamed from: n */
    public final InterfaceC4435m.a f225912n;

    /* renamed from: o */
    public final int f225913o;

    /* renamed from: q */
    public final ArrayList<C56993j> f225915q;

    /* renamed from: r */
    public final List<C56993j> f225916r;

    /* renamed from: s */
    public final Runnable f225917s;

    /* renamed from: t */
    public final Runnable f225918t;

    /* renamed from: u */
    public final Handler f225919u;

    /* renamed from: u0 */
    public C56993j f225920u0;

    /* renamed from: v */
    public final ArrayList<C56997n> f225921v;

    /* renamed from: w */
    public final Map<String, DrmInitData> f225922w;

    /* renamed from: x */
    public AbstractC77264b f225923x;

    /* renamed from: y */
    public d[] f225924y;

    /* renamed from: m */
    public final Loader f225911m = new Loader("Loader:HlsSampleStreamWrapper");

    /* renamed from: p */
    public final C56989f.b f225914p = new C56989f.b();

    /* renamed from: z */
    public int[] f225925z = new int[0];

    /* compiled from: HlsSampleStreamWrapper.java */
    /* renamed from: o5.r$b */
    public interface b extends InterfaceC4443u.a<C57001r> {
        /* renamed from: a */
        void mo177736a();

        /* renamed from: k */
        void mo177738k(Uri uri);
    }

    /* compiled from: HlsSampleStreamWrapper.java */
    /* renamed from: o5.r$c */
    public static class c implements InterfaceC6086n0 {

        /* renamed from: g */
        public static final C4165a f225926g = new C4165a.b().m18931i0("application/id3").m18904H();

        /* renamed from: h */
        public static final C4165a f225927h = new C4165a.b().m18931i0("application/x-emsg").m18904H();

        /* renamed from: a */
        public final C43068a f225928a = new C43068a();

        /* renamed from: b */
        public final InterfaceC6086n0 f225929b;

        /* renamed from: c */
        public final C4165a f225930c;

        /* renamed from: d */
        public C4165a f225931d;

        /* renamed from: e */
        public byte[] f225932e;

        /* renamed from: f */
        public int f225933f;

        public c(InterfaceC6086n0 interfaceC6086n0, int i14) {
            this.f225929b = interfaceC6086n0;
            if (i14 == 1) {
                this.f225930c = f225926g;
            } else {
                if (i14 != 3) {
                    throw new IllegalArgumentException("Unknown metadataType: " + i14);
                }
                this.f225930c = f225927h;
            }
            this.f225932e = new byte[0];
            this.f225933f = 0;
        }

        @Override // p037b6.InterfaceC6086n0
        /* renamed from: a */
        public void mo21324a(C4212y c4212y, int i14, int i15) {
            m177795h(this.f225933f + i14);
            c4212y.m19415l(this.f225932e, this.f225933f, i14);
            this.f225933f += i14;
        }

        @Override // p037b6.InterfaceC6086n0
        /* renamed from: c */
        public int mo21327c(InterfaceC24014k interfaceC24014k, int i14, boolean z14, int i15) throws IOException {
            m177795h(this.f225933f + i14);
            int i16 = interfaceC24014k.read(this.f225932e, this.f225933f, i14);
            if (i16 != -1) {
                this.f225933f += i16;
                return i16;
            }
            if (z14) {
                return -1;
            }
            throw new EOFException();
        }

        @Override // p037b6.InterfaceC6086n0
        /* renamed from: e */
        public void mo21329e(long j14, int i14, int i15, int i16, InterfaceC6086n0.a aVar) {
            C4176a.m19074e(this.f225931d);
            C4212y c4212yM177796i = m177796i(i15, i16);
            if (!C4197k0.m19242c(this.f225931d.f22776l, this.f225930c.f22776l)) {
                if (!"application/x-emsg".equals(this.f225931d.f22776l)) {
                    C4203p.m19342h("HlsSampleStreamWrapper", "Ignoring sample for unsupported format: " + this.f225931d.f22776l);
                    return;
                }
                EventMessage eventMessageM135798c = this.f225928a.m135798c(c4212yM177796i);
                if (!m177794g(eventMessageM135798c)) {
                    C4203p.m19342h("HlsSampleStreamWrapper", String.format("Ignoring EMSG. Expected it to contain wrapped %s but actual wrapped format: %s", this.f225930c.f22776l, eventMessageM135798c.mo18848Z()));
                    return;
                }
                c4212yM177796i = new C4212y((byte[]) C4176a.m19074e(eventMessageM135798c.mo18847J()));
            }
            int iM19404a = c4212yM177796i.m19404a();
            this.f225929b.m27025b(c4212yM177796i, iM19404a);
            this.f225929b.mo21329e(j14, i14, iM19404a, i16, aVar);
        }

        @Override // p037b6.InterfaceC6086n0
        /* renamed from: f */
        public void mo21330f(C4165a c4165a) {
            this.f225931d = c4165a;
            this.f225929b.mo21330f(this.f225930c);
        }

        /* renamed from: g */
        public final boolean m177794g(EventMessage eventMessage) {
            C4165a c4165aMo18848Z = eventMessage.mo18848Z();
            return c4165aMo18848Z != null && C4197k0.m19242c(this.f225930c.f22776l, c4165aMo18848Z.f22776l);
        }

        /* renamed from: h */
        public final void m177795h(int i14) {
            byte[] bArr = this.f225932e;
            if (bArr.length < i14) {
                this.f225932e = Arrays.copyOf(bArr, i14 + (i14 / 2));
            }
        }

        /* renamed from: i */
        public final C4212y m177796i(int i14, int i15) {
            int i16 = this.f225933f - i15;
            C4212y c4212y = new C4212y(Arrays.copyOfRange(this.f225932e, i16 - i14, i16));
            byte[] bArr = this.f225932e;
            System.arraycopy(bArr, i16, bArr, 0, i15);
            this.f225933f = i15;
            return c4212y;
        }
    }

    /* compiled from: HlsSampleStreamWrapper.java */
    /* renamed from: o5.r$d */
    public static final class d extends C4442t {

        /* renamed from: H */
        public final Map<String, DrmInitData> f225934H;

        /* renamed from: I */
        public DrmInitData f225935I;

        /* renamed from: d0 */
        public final Metadata m177797d0(Metadata metadata) {
            if (metadata == null) {
                return null;
            }
            int iM18845e = metadata.m18845e();
            int i14 = 0;
            int i15 = 0;
            while (true) {
                if (i15 >= iM18845e) {
                    i15 = -1;
                    break;
                }
                Metadata.Entry entryM18844d = metadata.m18844d(i15);
                if ((entryM18844d instanceof PrivFrame) && "com.apple.streaming.transportStreamTimestamp".equals(((PrivFrame) entryM18844d).f25108e)) {
                    break;
                }
                i15++;
            }
            if (i15 == -1) {
                return metadata;
            }
            if (iM18845e == 1) {
                return null;
            }
            Metadata.Entry[] entryArr = new Metadata.Entry[iM18845e - 1];
            while (i14 < iM18845e) {
                if (i14 != i15) {
                    entryArr[i14 < i15 ? i14 : i14 - 1] = metadata.m18844d(i14);
                }
                i14++;
            }
            return new Metadata(entryArr);
        }

        @Override // androidx.media3.exoplayer.source.C4442t, p037b6.InterfaceC6086n0
        /* renamed from: e */
        public void mo21329e(long j14, int i14, int i15, int i16, InterfaceC6086n0.a aVar) {
            super.mo21329e(j14, i14, i15, i16, aVar);
        }

        /* renamed from: e0 */
        public void m177798e0(DrmInitData drmInitData) {
            this.f225935I = drmInitData;
            m21303F();
        }

        /* renamed from: f0 */
        public void m177799f0(C56993j c56993j) {
            m21326b0(c56993j.f225826k);
        }

        @Override // androidx.media3.exoplayer.source.C4442t
        /* renamed from: u */
        public C4165a mo21343u(C4165a c4165a) {
            DrmInitData drmInitData;
            DrmInitData drmInitData2 = this.f225935I;
            if (drmInitData2 == null) {
                drmInitData2 = c4165a.f22779o;
            }
            if (drmInitData2 != null && (drmInitData = this.f225934H.get(drmInitData2.f22690f)) != null) {
                drmInitData2 = drmInitData;
            }
            Metadata metadataM177797d0 = m177797d0(c4165a.f22774j);
            if (drmInitData2 != c4165a.f22779o || metadataM177797d0 != c4165a.f22774j) {
                c4165a = c4165a.m18866a().m18913Q(drmInitData2).m18924b0(metadataM177797d0).m18904H();
            }
            return super.mo21343u(c4165a);
        }

        public d(InterfaceC84841b interfaceC84841b, InterfaceC4328c interfaceC4328c, InterfaceC4327b.a aVar, Map<String, DrmInitData> map) {
            super(interfaceC84841b, interfaceC4328c, aVar);
            this.f225934H = map;
        }
    }

    public C57001r(String str, int i14, b bVar, C56989f c56989f, Map<String, DrmInitData> map, InterfaceC84841b interfaceC84841b, long j14, C4165a c4165a, InterfaceC4328c interfaceC4328c, InterfaceC4327b.a aVar, InterfaceC4462b interfaceC4462b, InterfaceC4435m.a aVar2, int i15) {
        this.f225902d = str;
        this.f225903e = i14;
        this.f225904f = bVar;
        this.f225905g = c56989f;
        this.f225922w = map;
        this.f225906h = interfaceC84841b;
        this.f225907i = c4165a;
        this.f225908j = interfaceC4328c;
        this.f225909k = aVar;
        this.f225910l = interfaceC4462b;
        this.f225912n = aVar2;
        this.f225913o = i15;
        Set<Integer> set = f225875v0;
        this.f225876A = new HashSet(set.size());
        this.f225877B = new SparseIntArray(set.size());
        this.f225924y = new d[0];
        this.f225893R = new boolean[0];
        this.f225892Q = new boolean[0];
        ArrayList<C56993j> arrayList = new ArrayList<>();
        this.f225915q = arrayList;
        this.f225916r = Collections.unmodifiableList(arrayList);
        this.f225921v = new ArrayList<>();
        this.f225917s = new Runnable() { // from class: o5.o
            @Override // java.lang.Runnable
            public final void run() {
                this.f225872d.m177762S();
            }
        };
        this.f225918t = new Runnable() { // from class: o5.p
            @Override // java.lang.Runnable
            public final void run() {
                this.f225873d.m177771b0();
            }
        };
        this.f225919u = C4197k0.m19184A();
        this.f225894S = j14;
        this.f225895T = j14;
    }

    /* renamed from: B */
    public static C6089p m177742B(int i14, int i15) {
        C4203p.m19342h("HlsSampleStreamWrapper", "Unmapped track with id " + i14 + " of type " + i15);
        return new C6089p();
    }

    /* renamed from: E */
    public static C4165a m177743E(C4165a c4165a, C4165a c4165a2, boolean z14) {
        String strM70752d;
        String strM70755g;
        if (c4165a == null) {
            return c4165a2;
        }
        int iM70759k = C24025v.m70759k(c4165a2.f22776l);
        if (C4197k0.m19214P(c4165a.f22773i, iM70759k) == 1) {
            strM70752d = C4197k0.m19216Q(c4165a.f22773i, iM70759k);
            strM70755g = C24025v.m70755g(strM70752d);
        } else {
            strM70752d = C24025v.m70752d(c4165a.f22773i, c4165a2.f22776l);
            strM70755g = c4165a2.f22776l;
        }
        C4165a.b bVarM18908L = c4165a2.m18866a().m18919W(c4165a.f22765a).m18921Y(c4165a.f22766b).m18922Z(c4165a.f22767c).m18933k0(c4165a.f22768d).m18929g0(c4165a.f22769e).m18906J(z14 ? c4165a.f22770f : -1).m18926d0(z14 ? c4165a.f22771g : -1).m18908L(strM70752d);
        if (iM70759k == 2) {
            bVarM18908L.m18938p0(c4165a.f22781q).m18917U(c4165a.f22782r).m18916T(c4165a.f22783s);
        }
        if (strM70755g != null) {
            bVarM18908L.m18931i0(strM70755g);
        }
        int i14 = c4165a.f22789y;
        if (i14 != -1 && iM70759k == 1) {
            bVarM18908L.m18907K(i14);
        }
        Metadata metadataM18842b = c4165a.f22774j;
        if (metadataM18842b != null) {
            Metadata metadata = c4165a2.f22774j;
            if (metadata != null) {
                metadataM18842b = metadata.m18842b(metadataM18842b);
            }
            bVarM18908L.m18924b0(metadataM18842b);
        }
        return bVarM18908L.m18904H();
    }

    /* renamed from: I */
    public static boolean m177744I(C4165a c4165a, C4165a c4165a2) {
        String str = c4165a.f22776l;
        String str2 = c4165a2.f22776l;
        int iM70759k = C24025v.m70759k(str);
        if (iM70759k != 3) {
            return iM70759k == C24025v.m70759k(str2);
        }
        if (C4197k0.m19242c(str, str2)) {
            return !("application/cea-608".equals(str) || "application/cea-708".equals(str)) || c4165a.f22759D == c4165a2.f22759D;
        }
        return false;
    }

    /* renamed from: L */
    public static int m177745L(int i14) {
        if (i14 == 1) {
            return 2;
        }
        if (i14 != 2) {
            return i14 != 3 ? 0 : 1;
        }
        return 3;
    }

    /* renamed from: N */
    public static boolean m177746N(AbstractC77264b abstractC77264b) {
        return abstractC77264b instanceof C56993j;
    }

    /* renamed from: A */
    public void m177749A() {
        if (this.f225882G) {
            return;
        }
        mo21067d(new C4373k1.b().m20598f(this.f225894S).m20596d());
    }

    /* renamed from: C */
    public final C4442t m177750C(int i14, int i15) {
        int length = this.f225924y.length;
        boolean z14 = true;
        if (i15 != 1 && i15 != 2) {
            z14 = false;
        }
        d dVar = new d(this.f225906h, this.f225908j, this.f225909k, this.f225922w);
        dVar.m21321X(this.f225894S);
        if (z14) {
            dVar.m177798e0(this.f225901Z);
        }
        dVar.m21320W(this.f225900Y);
        C56993j c56993j = this.f225920u0;
        if (c56993j != null) {
            dVar.m177799f0(c56993j);
        }
        dVar.m21323Z(this);
        int i16 = length + 1;
        int[] iArrCopyOf = Arrays.copyOf(this.f225925z, i16);
        this.f225925z = iArrCopyOf;
        iArrCopyOf[length] = i14;
        this.f225924y = (d[]) C4197k0.m19225U0(this.f225924y, dVar);
        boolean[] zArrCopyOf = Arrays.copyOf(this.f225893R, i16);
        this.f225893R = zArrCopyOf;
        zArrCopyOf[length] = z14;
        this.f225891P |= z14;
        this.f225876A.add(Integer.valueOf(i15));
        this.f225877B.append(i15, length);
        if (m177745L(i15) > m177745L(this.f225879D)) {
            this.f225880E = length;
            this.f225879D = i15;
        }
        this.f225892Q = Arrays.copyOf(this.f225892Q, i16);
        return dVar;
    }

    /* renamed from: D */
    public final C74788i0 m177751D(C24000c0[] c24000c0Arr) {
        for (int i14 = 0; i14 < c24000c0Arr.length; i14++) {
            C24000c0 c24000c0 = c24000c0Arr[i14];
            C4165a[] c4165aArr = new C4165a[c24000c0.f84345a];
            for (int i15 = 0; i15 < c24000c0.f84345a; i15++) {
                C4165a c4165aM70547a = c24000c0.m70547a(i15);
                c4165aArr[i15] = c4165aM70547a.m18867b(this.f225908j.mo20042c(c4165aM70547a));
            }
            c24000c0Arr[i14] = new C24000c0(c24000c0.f84346b, c4165aArr);
        }
        return new C74788i0(c24000c0Arr);
    }

    /* renamed from: F */
    public final void m177752F(int i14) {
        C4176a.m19076g(!this.f225911m.m21379i());
        while (true) {
            if (i14 >= this.f225915q.size()) {
                i14 = -1;
                break;
            } else if (m177793z(i14)) {
                break;
            } else {
                i14++;
            }
        }
        if (i14 == -1) {
            return;
        }
        long j14 = m177755J().f313982h;
        C56993j c56993jM177753G = m177753G(i14);
        if (this.f225915q.isEmpty()) {
            this.f225895T = this.f225894S;
        } else {
            ((C56993j) C55528s0.m173034e(this.f225915q)).m177714m();
        }
        this.f225898W = false;
        this.f225912n.m21178w(this.f225879D, c56993jM177753G.f313981g, j14);
    }

    /* renamed from: G */
    public final C56993j m177753G(int i14) {
        C56993j c56993j = this.f225915q.get(i14);
        ArrayList<C56993j> arrayList = this.f225915q;
        C4197k0.m19241b1(arrayList, i14, arrayList.size());
        for (int i15 = 0; i15 < this.f225924y.length; i15++) {
            this.f225924y[i15].m21340r(c56993j.m177712k(i15));
        }
        return c56993j;
    }

    /* renamed from: H */
    public final boolean m177754H(C56993j c56993j) {
        int i14 = c56993j.f225826k;
        int length = this.f225924y.length;
        for (int i15 = 0; i15 < length; i15++) {
            if (this.f225892Q[i15] && this.f225924y[i15].m21310M() == i14) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: J */
    public final C56993j m177755J() {
        return this.f225915q.get(r1.size() - 1);
    }

    /* renamed from: K */
    public final InterfaceC6086n0 m177756K(int i14, int i15) {
        C4176a.m19070a(f225875v0.contains(Integer.valueOf(i15)));
        int i16 = this.f225877B.get(i15, -1);
        if (i16 == -1) {
            return null;
        }
        if (this.f225876A.add(Integer.valueOf(i15))) {
            this.f225925z[i16] = i14;
        }
        return this.f225925z[i16] == i14 ? this.f225924y[i16] : m177742B(i14, i15);
    }

    /* renamed from: M */
    public final void m177757M(C56993j c56993j) {
        this.f225920u0 = c56993j;
        this.f225884I = c56993j.f313978d;
        this.f225895T = -9223372036854775807L;
        this.f225915q.add(c56993j);
        AbstractC55507l0.a aVarM172898s = AbstractC55507l0.m172898s();
        for (d dVar : this.f225924y) {
            aVarM172898s.mo172869a(Integer.valueOf(dVar.m21301D()));
        }
        c56993j.m177713l(this, aVarM172898s.m172910k());
        for (d dVar2 : this.f225924y) {
            dVar2.m177799f0(c56993j);
            if (c56993j.f225829n) {
                dVar2.m21328c0();
            }
        }
    }

    /* renamed from: O */
    public final boolean m177758O() {
        return this.f225895T != -9223372036854775807L;
    }

    /* renamed from: P */
    public boolean m177759P(int i14) {
        return !m177758O() && this.f225924y[i14].m21305H(this.f225898W);
    }

    /* renamed from: Q */
    public boolean m177760Q() {
        return this.f225879D == 2;
    }

    /* renamed from: R */
    public final void m177761R() {
        int i14 = this.f225887L.f302374a;
        int[] iArr = new int[i14];
        this.f225889N = iArr;
        Arrays.fill(iArr, -1);
        for (int i15 = 0; i15 < i14; i15++) {
            int i16 = 0;
            while (true) {
                d[] dVarArr = this.f225924y;
                if (i16 >= dVarArr.length) {
                    break;
                }
                if (m177744I((C4165a) C4176a.m19078i(dVarArr[i16].m21300C()), this.f225887L.m235076b(i15).m70547a(0))) {
                    this.f225889N[i15] = i16;
                    break;
                }
                i16++;
            }
        }
        Iterator<C56997n> it = this.f225921v.iterator();
        while (it.hasNext()) {
            it.next().m177739d();
        }
    }

    /* renamed from: S */
    public final void m177762S() {
        if (!this.f225886K && this.f225889N == null && this.f225881F) {
            for (d dVar : this.f225924y) {
                if (dVar.m21300C() == null) {
                    return;
                }
            }
            if (this.f225887L != null) {
                m177761R();
                return;
            }
            m177792y();
            m177781k0();
            this.f225904f.mo177736a();
        }
    }

    /* renamed from: T */
    public void m177763T() throws IOException {
        this.f225911m.m21380j();
        this.f225905g.m177691o();
    }

    /* renamed from: U */
    public void m177764U(int i14) throws IOException {
        m177763T();
        this.f225924y[i14].m21307J();
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.InterfaceC4455b
    /* renamed from: V, reason: merged with bridge method [inline-methods] */
    public void mo20503n(AbstractC77264b abstractC77264b, long j14, long j15, boolean z14) {
        this.f225923x = null;
        C74793n c74793n = new C74793n(abstractC77264b.f313975a, abstractC77264b.f313976b, abstractC77264b.m242529e(), abstractC77264b.m242528d(), j14, j15, abstractC77264b.m242526a());
        this.f225910l.m21398a(abstractC77264b.f313975a);
        this.f225912n.m21166k(c74793n, abstractC77264b.f313977c, this.f225903e, abstractC77264b.f313978d, abstractC77264b.f313979e, abstractC77264b.f313980f, abstractC77264b.f313981g, abstractC77264b.f313982h);
        if (z14) {
            return;
        }
        if (m177758O() || this.f225883H == 0) {
            m177775f0();
        }
        if (this.f225883H > 0) {
            this.f225904f.mo20298j(this);
        }
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.InterfaceC4455b
    /* renamed from: W, reason: merged with bridge method [inline-methods] */
    public void mo20504s(AbstractC77264b abstractC77264b, long j14, long j15) {
        this.f225923x = null;
        this.f225905g.m177693q(abstractC77264b);
        C74793n c74793n = new C74793n(abstractC77264b.f313975a, abstractC77264b.f313976b, abstractC77264b.m242529e(), abstractC77264b.m242528d(), j14, j15, abstractC77264b.m242526a());
        this.f225910l.m21398a(abstractC77264b.f313975a);
        this.f225912n.m21169n(c74793n, abstractC77264b.f313977c, this.f225903e, abstractC77264b.f313978d, abstractC77264b.f313979e, abstractC77264b.f313980f, abstractC77264b.f313981g, abstractC77264b.f313982h);
        if (this.f225882G) {
            this.f225904f.mo20298j(this);
        } else {
            mo21067d(new C4373k1.b().m20598f(this.f225894S).m20596d());
        }
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.InterfaceC4455b
    /* renamed from: X, reason: merged with bridge method [inline-methods] */
    public Loader.C4456c mo20502f(AbstractC77264b abstractC77264b, long j14, long j15, IOException iOException, int i14) {
        Loader.C4456c c4456cM21375g;
        int i15;
        boolean zM177746N = m177746N(abstractC77264b);
        if (zM177746N && !((C56993j) abstractC77264b).m177716p() && (iOException instanceof HttpDataSource$InvalidResponseCodeException) && ((i15 = ((HttpDataSource$InvalidResponseCodeException) iOException).f23108g) == 410 || i15 == 404)) {
            return Loader.f24798d;
        }
        long jM242526a = abstractC77264b.m242526a();
        C74793n c74793n = new C74793n(abstractC77264b.f313975a, abstractC77264b.f313976b, abstractC77264b.m242529e(), abstractC77264b.m242528d(), j14, j15, jM242526a);
        InterfaceC4462b.c cVar = new InterfaceC4462b.c(c74793n, new C74794o(abstractC77264b.f313977c, this.f225903e, abstractC77264b.f313978d, abstractC77264b.f313979e, abstractC77264b.f313980f, C4197k0.m19307x1(abstractC77264b.f313981g), C4197k0.m19307x1(abstractC77264b.f313982h)), iOException, i14);
        InterfaceC4462b.b bVarMo21394b = this.f225910l.mo21394b(C81578c0.m258310c(this.f225905g.m177687k()), cVar);
        boolean zM177690n = (bVarMo21394b == null || bVarMo21394b.f24823a != 2) ? false : this.f225905g.m177690n(abstractC77264b, bVarMo21394b.f24824b);
        if (zM177690n) {
            if (zM177746N && jM242526a == 0) {
                ArrayList<C56993j> arrayList = this.f225915q;
                C4176a.m19076g(arrayList.remove(arrayList.size() - 1) == abstractC77264b);
                if (this.f225915q.isEmpty()) {
                    this.f225895T = this.f225894S;
                } else {
                    ((C56993j) C55528s0.m173034e(this.f225915q)).m177714m();
                }
            }
            c4456cM21375g = Loader.f24800f;
        } else {
            long jMo21395c = this.f225910l.mo21395c(cVar);
            c4456cM21375g = jMo21395c != -9223372036854775807L ? Loader.m21375g(false, jMo21395c) : Loader.f24801g;
        }
        Loader.C4456c c4456c = c4456cM21375g;
        boolean zM21387c = c4456c.m21387c();
        this.f225912n.m21171p(c74793n, abstractC77264b.f313977c, this.f225903e, abstractC77264b.f313978d, abstractC77264b.f313979e, abstractC77264b.f313980f, abstractC77264b.f313981g, abstractC77264b.f313982h, iOException, !zM21387c);
        if (!zM21387c) {
            this.f225923x = null;
            this.f225910l.m21398a(abstractC77264b.f313975a);
        }
        if (zM177690n) {
            if (!this.f225882G) {
                mo21067d(new C4373k1.b().m20598f(this.f225894S).m20596d());
                return c4456c;
            }
            this.f225904f.mo20298j(this);
        }
        return c4456c;
    }

    /* renamed from: Y */
    public void m177768Y() {
        this.f225876A.clear();
    }

    /* renamed from: Z */
    public boolean m177769Z(Uri uri, InterfaceC4462b.c cVar, boolean z14) {
        InterfaceC4462b.b bVarMo21394b;
        if (!this.f225905g.m177692p(uri)) {
            return true;
        }
        long j14 = (z14 || (bVarMo21394b = this.f225910l.mo21394b(C81578c0.m258310c(this.f225905g.m177687k()), cVar)) == null || bVarMo21394b.f24823a != 2) ? -9223372036854775807L : bVarMo21394b.f24824b;
        return this.f225905g.m177694r(uri, j14) && j14 != -9223372036854775807L;
    }

    /* renamed from: a0 */
    public void m177770a0() {
        if (this.f225915q.isEmpty()) {
            return;
        }
        C56993j c56993j = (C56993j) C55528s0.m173034e(this.f225915q);
        int iM177682c = this.f225905g.m177682c(c56993j);
        if (iM177682c == 1) {
            c56993j.m177721u();
        } else if (iM177682c == 2 && !this.f225898W && this.f225911m.m21379i()) {
            this.f225911m.m21376e();
        }
    }

    /*  JADX ERROR: NullPointerException in pass: LoopRegionVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.use(jadx.core.dex.instructions.args.RegisterArg)" because "ssaVar" is null
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:493)
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:496)
        */
    @Override // androidx.media3.exoplayer.source.InterfaceC4443u
    /* renamed from: b */
    public long mo21065b() {
        /*
            r6 = this;
            boolean r0 = r6.f225898W
            if (r0 == 0) goto L7
            r0 = -9223372036854775808
            return r0
        L7:
            boolean r0 = r6.m177758O()
            if (r0 == 0) goto L10
            long r0 = r6.f225895T
            return r0
        L10:
            long r0 = r6.f225894S
            o5.j r2 = r6.m177755J()
            boolean r3 = r2.m177715o()
            if (r3 == 0) goto L1d
            goto L36
        L1d:
            java.util.ArrayList<o5.j> r2 = r6.f225915q
            int r2 = r2.size()
            r3 = 1
            if (r2 <= r3) goto L35
            java.util.ArrayList<o5.j> r2 = r6.f225915q
            int r3 = r2.size()
            int r3 = r3 + (-2)
            java.lang.Object r2 = r2.get(r3)
            o5.j r2 = (p465o5.C56993j) r2
            goto L36
        L35:
            r2 = 0
        L36:
            if (r2 == 0) goto L3e
            long r2 = r2.f313982h
            long r0 = java.lang.Math.max(r0, r2)
        L3e:
            boolean r2 = r6.f225881F
            if (r2 == 0) goto L55
            o5.r$d[] r6 = r6.f225924y
            int r2 = r6.length
            r3 = 0
        L46:
            if (r3 >= r2) goto L55
            r4 = r6[r3]
            long r4 = r4.m21345w()
            long r0 = java.lang.Math.max(r0, r4)
            int r3 = r3 + 1
            goto L46
        L55:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p465o5.C57001r.mo21065b():long");
    }

    /* renamed from: b0 */
    public final void m177771b0() {
        this.f225881F = true;
        m177762S();
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4443u
    /* renamed from: c */
    public void mo21066c(long j14) {
        if (this.f225911m.m21378h() || m177758O()) {
            return;
        }
        if (this.f225911m.m21379i()) {
            C4176a.m19074e(this.f225923x);
            if (this.f225905g.m177699w(j14, this.f225923x, this.f225916r)) {
                this.f225911m.m21376e();
                return;
            }
            return;
        }
        int size = this.f225916r.size();
        while (size > 0 && this.f225905g.m177682c(this.f225916r.get(size - 1)) == 2) {
            size--;
        }
        if (size < this.f225916r.size()) {
            m177752F(size);
        }
        int iM177685h = this.f225905g.m177685h(j14, this.f225916r);
        if (iM177685h < this.f225915q.size()) {
            m177752F(iM177685h);
        }
    }

    /* renamed from: c0 */
    public void m177772c0(C24000c0[] c24000c0Arr, int i14, int... iArr) {
        this.f225887L = m177751D(c24000c0Arr);
        this.f225888M = new HashSet();
        for (int i15 : iArr) {
            this.f225888M.add(this.f225887L.m235076b(i15));
        }
        this.f225890O = i14;
        Handler handler = this.f225919u;
        final b bVar = this.f225904f;
        Objects.requireNonNull(bVar);
        handler.post(new Runnable() { // from class: o5.q
            @Override // java.lang.Runnable
            public final void run() {
                bVar.mo177736a();
            }
        });
        m177781k0();
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4443u
    /* renamed from: d */
    public boolean mo21067d(C4373k1 c4373k1) {
        List<C56993j> list;
        long jMax;
        if (this.f225898W || this.f225911m.m21379i() || this.f225911m.m21378h()) {
            return false;
        }
        if (m177758O()) {
            list = Collections.EMPTY_LIST;
            jMax = this.f225895T;
            for (d dVar : this.f225924y) {
                dVar.m21321X(this.f225895T);
            }
        } else {
            list = this.f225916r;
            C56993j c56993jM177755J = m177755J();
            jMax = c56993jM177755J.m177715o() ? c56993jM177755J.f313982h : Math.max(this.f225894S, c56993jM177755J.f313981g);
        }
        List<C56993j> list2 = list;
        long j14 = jMax;
        this.f225914p.m177703a();
        this.f225905g.m177683e(c4373k1, j14, list2, this.f225882G || !list2.isEmpty(), this.f225914p);
        C56989f.b bVar = this.f225914p;
        boolean z14 = bVar.f225799b;
        AbstractC77264b abstractC77264b = bVar.f225798a;
        Uri uri = bVar.f225800c;
        if (z14) {
            this.f225895T = -9223372036854775807L;
            this.f225898W = true;
            return true;
        }
        if (abstractC77264b == null) {
            if (uri != null) {
                this.f225904f.mo177738k(uri);
            }
            return false;
        }
        if (m177746N(abstractC77264b)) {
            m177757M((C56993j) abstractC77264b);
        }
        this.f225923x = abstractC77264b;
        this.f225912n.m21175t(new C74793n(abstractC77264b.f313975a, abstractC77264b.f313976b, this.f225911m.m21384n(abstractC77264b, this, this.f225910l.mo21396d(abstractC77264b.f313977c))), abstractC77264b.f313977c, this.f225903e, abstractC77264b.f313978d, abstractC77264b.f313979e, abstractC77264b.f313980f, abstractC77264b.f313981g, abstractC77264b.f313982h);
        return true;
    }

    /* renamed from: d0 */
    public int m177773d0(int i14, C4350h1 c4350h1, DecoderInputBuffer decoderInputBuffer, int i15) {
        if (m177758O()) {
            return -3;
        }
        int i16 = 0;
        if (!this.f225915q.isEmpty()) {
            int i17 = 0;
            while (i17 < this.f225915q.size() - 1 && m177754H(this.f225915q.get(i17))) {
                i17++;
            }
            C4197k0.m19241b1(this.f225915q, 0, i17);
            C56993j c56993j = this.f225915q.get(0);
            C4165a c4165a = c56993j.f313978d;
            if (!c4165a.equals(this.f225885J)) {
                this.f225912n.m21163h(this.f225903e, c4165a, c56993j.f313979e, c56993j.f313980f, c56993j.f313981g);
            }
            this.f225885J = c4165a;
        }
        if (!this.f225915q.isEmpty() && !this.f225915q.get(0).m177716p()) {
            return -3;
        }
        int iM21312O = this.f225924y[i14].m21312O(c4350h1, decoderInputBuffer, i15, this.f225898W);
        if (iM21312O == -5) {
            C4165a c4165aM18870f = (C4165a) C4176a.m19074e(c4350h1.f23928b);
            if (i14 == this.f225880E) {
                int iM194980d = C62655e.m194980d(this.f225924y[i14].m21310M());
                while (i16 < this.f225915q.size() && this.f225915q.get(i16).f225826k != iM194980d) {
                    i16++;
                }
                c4165aM18870f = c4165aM18870f.m18870f(i16 < this.f225915q.size() ? this.f225915q.get(i16).f313978d : (C4165a) C4176a.m19074e(this.f225884I));
            }
            c4350h1.f23928b = c4165aM18870f;
        }
        return iM21312O;
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4443u
    /* renamed from: e */
    public long mo21068e() {
        if (m177758O()) {
            return this.f225895T;
        }
        if (this.f225898W) {
            return Long.MIN_VALUE;
        }
        return m177755J().f313982h;
    }

    /* renamed from: e0 */
    public void m177774e0() {
        if (this.f225882G) {
            for (d dVar : this.f225924y) {
                dVar.m21311N();
            }
        }
        this.f225911m.m21383m(this);
        this.f225919u.removeCallbacksAndMessages(null);
        this.f225886K = true;
        this.f225921v.clear();
    }

    /* renamed from: f0 */
    public final void m177775f0() {
        for (d dVar : this.f225924y) {
            dVar.m21316S(this.f225896U);
        }
        this.f225896U = false;
    }

    /* renamed from: g */
    public long m177776g(long j14, C4382m2 c4382m2) {
        return this.f225905g.m177681b(j14, c4382m2);
    }

    /* renamed from: g0 */
    public final boolean m177777g0(long j14, C56993j c56993j) {
        int length = this.f225924y.length;
        for (int i14 = 0; i14 < length; i14++) {
            d dVar = this.f225924y[i14];
            if (!(c56993j != null ? dVar.m21318U(c56993j.m177712k(i14)) : dVar.m21319V(j14, false)) && (this.f225893R[i14] || !this.f225891P)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: h0 */
    public boolean m177778h0(long j14, boolean z14) {
        C56993j c56993j;
        this.f225894S = j14;
        if (m177758O()) {
            this.f225895T = j14;
            return true;
        }
        if (this.f225905g.m177688l()) {
            for (int i14 = 0; i14 < this.f225915q.size(); i14++) {
                c56993j = this.f225915q.get(i14);
                if (c56993j.f313981g == j14) {
                    break;
                }
            }
            c56993j = null;
        } else {
            c56993j = null;
        }
        if (this.f225881F && !z14 && m177777g0(j14, c56993j)) {
            return false;
        }
        this.f225895T = j14;
        this.f225898W = false;
        this.f225915q.clear();
        if (this.f225911m.m21379i()) {
            if (this.f225881F) {
                for (d dVar : this.f225924y) {
                    dVar.m21338p();
                }
            }
            this.f225911m.m21376e();
        } else {
            this.f225911m.m21377f();
            m177775f0();
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0118  */
    /* renamed from: i0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean m177779i0(p728x5.InterfaceC81602y[] r14, boolean[] r15, p632u5.InterfaceC74776c0[] r16, boolean[] r17, long r18, boolean r20) {
        /*
            Method dump skipped, instructions count: 301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p465o5.C57001r.m177779i0(x5.y[], boolean[], u5.c0[], boolean[], long, boolean):boolean");
    }

    @Override // androidx.media3.exoplayer.source.InterfaceC4443u
    public boolean isLoading() {
        return this.f225911m.m21379i();
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.InterfaceC4459f
    /* renamed from: j */
    public void mo21253j() {
        for (d dVar : this.f225924y) {
            dVar.m21313P();
        }
    }

    /* renamed from: j0 */
    public void m177780j0(DrmInitData drmInitData) {
        if (C4197k0.m19242c(this.f225901Z, drmInitData)) {
            return;
        }
        this.f225901Z = drmInitData;
        int i14 = 0;
        while (true) {
            d[] dVarArr = this.f225924y;
            if (i14 >= dVarArr.length) {
                return;
            }
            if (this.f225893R[i14]) {
                dVarArr[i14].m177798e0(drmInitData);
            }
            i14++;
        }
    }

    @Override // p037b6.InterfaceC6095s
    /* renamed from: k */
    public void mo21254k() {
        this.f225899X = true;
        this.f225919u.post(this.f225918t);
    }

    /* renamed from: k0 */
    public final void m177781k0() {
        this.f225882G = true;
    }

    /* renamed from: l */
    public C74788i0 m177782l() {
        m177790w();
        return this.f225887L;
    }

    /* renamed from: l0 */
    public void m177783l0(boolean z14) {
        this.f225905g.m177697u(z14);
    }

    @Override // p037b6.InterfaceC6095s
    /* renamed from: m */
    public InterfaceC6086n0 mo21255m(int i14, int i15) {
        InterfaceC6086n0 interfaceC6086n0M177750C;
        if (!f225875v0.contains(Integer.valueOf(i15))) {
            int i16 = 0;
            while (true) {
                InterfaceC6086n0[] interfaceC6086n0Arr = this.f225924y;
                if (i16 >= interfaceC6086n0Arr.length) {
                    interfaceC6086n0M177750C = null;
                    break;
                }
                if (this.f225925z[i16] == i14) {
                    interfaceC6086n0M177750C = interfaceC6086n0Arr[i16];
                    break;
                }
                i16++;
            }
        } else {
            interfaceC6086n0M177750C = m177756K(i14, i15);
        }
        if (interfaceC6086n0M177750C == null) {
            if (this.f225899X) {
                return m177742B(i14, i15);
            }
            interfaceC6086n0M177750C = m177750C(i14, i15);
        }
        if (i15 != 5) {
            return interfaceC6086n0M177750C;
        }
        if (this.f225878C == null) {
            this.f225878C = new c(interfaceC6086n0M177750C, this.f225913o);
        }
        return this.f225878C;
    }

    /* renamed from: m0 */
    public void m177784m0(long j14) {
        if (this.f225900Y != j14) {
            this.f225900Y = j14;
            for (d dVar : this.f225924y) {
                dVar.m21320W(j14);
            }
        }
    }

    /* renamed from: n0 */
    public int m177785n0(int i14, long j14) throws Throwable {
        if (m177758O()) {
            return 0;
        }
        d dVar = this.f225924y[i14];
        int iM21299B = dVar.m21299B(j14, this.f225898W);
        C56993j c56993j = (C56993j) C55528s0.m173035f(this.f225915q, null);
        if (c56993j != null && !c56993j.m177716p()) {
            iM21299B = Math.min(iM21299B, c56993j.m177712k(i14) - dVar.m21348z());
        }
        dVar.m21325a0(iM21299B);
        return iM21299B;
    }

    @Override // androidx.media3.exoplayer.source.C4442t.d
    /* renamed from: o */
    public void mo21256o(C4165a c4165a) {
        this.f225919u.post(this.f225917s);
    }

    /* renamed from: o0 */
    public void m177786o0(int i14) {
        m177790w();
        C4176a.m19074e(this.f225889N);
        int i15 = this.f225889N[i14];
        C4176a.m19076g(this.f225892Q[i15]);
        this.f225892Q[i15] = false;
    }

    /* renamed from: p0 */
    public final void m177787p0(InterfaceC74776c0[] interfaceC74776c0Arr) {
        this.f225921v.clear();
        for (InterfaceC74776c0 interfaceC74776c0 : interfaceC74776c0Arr) {
            if (interfaceC74776c0 != null) {
                this.f225921v.add((C56997n) interfaceC74776c0);
            }
        }
    }

    /* renamed from: q */
    public void m177788q() throws IOException {
        m177763T();
        if (this.f225898W && !this.f225882G) {
            throw ParserException.m18851a("Loading finished before preparation is complete.", null);
        }
    }

    /* renamed from: t */
    public void m177789t(long j14, boolean z14) {
        if (!this.f225881F || m177758O()) {
            return;
        }
        int length = this.f225924y.length;
        for (int i14 = 0; i14 < length; i14++) {
            this.f225924y[i14].m21337o(j14, z14, this.f225892Q[i14]);
        }
    }

    /* renamed from: w */
    public final void m177790w() {
        C4176a.m19076g(this.f225882G);
        C4176a.m19074e(this.f225887L);
        C4176a.m19074e(this.f225888M);
    }

    /* renamed from: x */
    public int m177791x(int i14) {
        m177790w();
        C4176a.m19074e(this.f225889N);
        int i15 = this.f225889N[i14];
        if (i15 == -1) {
            return this.f225888M.contains(this.f225887L.m235076b(i14)) ? -3 : -2;
        }
        boolean[] zArr = this.f225892Q;
        if (zArr[i15]) {
            return -2;
        }
        zArr[i15] = true;
        return i15;
    }

    /* renamed from: y */
    public final void m177792y() {
        C4165a c4165a;
        int length = this.f225924y.length;
        int i14 = -2;
        int i15 = -1;
        int i16 = 0;
        while (true) {
            if (i16 >= length) {
                break;
            }
            String str = ((C4165a) C4176a.m19078i(this.f225924y[i16].m21300C())).f22776l;
            int i17 = C24025v.m70766r(str) ? 2 : C24025v.m70763o(str) ? 1 : C24025v.m70765q(str) ? 3 : -2;
            if (m177745L(i17) > m177745L(i14)) {
                i15 = i16;
                i14 = i17;
            } else if (i17 == i14 && i15 != -1) {
                i15 = -1;
            }
            i16++;
        }
        C24000c0 c24000c0M177686j = this.f225905g.m177686j();
        int i18 = c24000c0M177686j.f84345a;
        this.f225890O = -1;
        this.f225889N = new int[length];
        for (int i19 = 0; i19 < length; i19++) {
            this.f225889N[i19] = i19;
        }
        C24000c0[] c24000c0Arr = new C24000c0[length];
        int i24 = 0;
        while (i24 < length) {
            C4165a c4165a2 = (C4165a) C4176a.m19078i(this.f225924y[i24].m21300C());
            if (i24 == i15) {
                C4165a[] c4165aArr = new C4165a[i18];
                for (int i25 = 0; i25 < i18; i25++) {
                    C4165a c4165aM70547a = c24000c0M177686j.m70547a(i25);
                    if (i14 == 1 && (c4165a = this.f225907i) != null) {
                        c4165aM70547a = c4165aM70547a.m18870f(c4165a);
                    }
                    c4165aArr[i25] = i18 == 1 ? c4165a2.m18870f(c4165aM70547a) : m177743E(c4165aM70547a, c4165a2, true);
                }
                c24000c0Arr[i24] = new C24000c0(this.f225902d, c4165aArr);
                this.f225890O = i24;
            } else {
                C4165a c4165a3 = (i14 == 2 && C24025v.m70763o(c4165a2.f22776l)) ? this.f225907i : null;
                StringBuilder sb4 = new StringBuilder();
                sb4.append(this.f225902d);
                sb4.append(":muxed:");
                sb4.append(i24 < i15 ? i24 : i24 - 1);
                c24000c0Arr[i24] = new C24000c0(sb4.toString(), m177743E(c4165a3, c4165a2, false));
            }
            i24++;
        }
        this.f225887L = m177751D(c24000c0Arr);
        C4176a.m19076g(this.f225888M == null);
        this.f225888M = Collections.EMPTY_SET;
    }

    /* renamed from: z */
    public final boolean m177793z(int i14) {
        for (int i15 = i14; i15 < this.f225915q.size(); i15++) {
            if (this.f225915q.get(i15).f225829n) {
                return false;
            }
        }
        C56993j c56993j = this.f225915q.get(i14);
        for (int i16 = 0; i16 < this.f225924y.length; i16++) {
            if (this.f225924y[i16].m21348z() > c56993j.m177712k(i16)) {
                return false;
            }
        }
        return true;
    }

    @Override // p037b6.InterfaceC6095s
    /* renamed from: a */
    public void mo21244a(InterfaceC6078j0 interfaceC6078j0) {
    }
}
