package p766y6;

import android.graphics.Bitmap;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4212y;
import androidx.media3.common.util.InterfaceC4190h;
import com.expedia.bookings.data.SuggestionResultType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.zip.Inflater;
import p261g5.C28880a;
import p664v6.C77296e;
import p664v6.InterfaceC77309r;

/* compiled from: PgsParser.java */
/* renamed from: y6.a */
/* loaded from: classes12.dex */
public final class C84873a implements InterfaceC77309r {

    /* renamed from: a */
    public final C4212y f349533a = new C4212y();

    /* renamed from: b */
    public final C4212y f349534b = new C4212y();

    /* renamed from: c */
    public final a f349535c = new a();

    /* renamed from: d */
    public Inflater f349536d;

    /* compiled from: PgsParser.java */
    /* renamed from: y6.a$a */
    public static final class a {

        /* renamed from: a */
        public final C4212y f349537a = new C4212y();

        /* renamed from: b */
        public final int[] f349538b = new int[256];

        /* renamed from: c */
        public boolean f349539c;

        /* renamed from: d */
        public int f349540d;

        /* renamed from: e */
        public int f349541e;

        /* renamed from: f */
        public int f349542f;

        /* renamed from: g */
        public int f349543g;

        /* renamed from: h */
        public int f349544h;

        /* renamed from: i */
        public int f349545i;

        /* renamed from: d */
        public C28880a m267076d() {
            int iM19388H;
            if (this.f349540d == 0 || this.f349541e == 0 || this.f349544h == 0 || this.f349545i == 0 || this.f349537a.m19410g() == 0 || this.f349537a.m19409f() != this.f349537a.m19410g() || !this.f349539c) {
                return null;
            }
            this.f349537a.m19401U(0);
            int i14 = this.f349544h * this.f349545i;
            int[] iArr = new int[i14];
            int i15 = 0;
            while (i15 < i14) {
                int iM19388H2 = this.f349537a.m19388H();
                if (iM19388H2 != 0) {
                    iM19388H = i15 + 1;
                    iArr[i15] = this.f349538b[iM19388H2];
                } else {
                    int iM19388H3 = this.f349537a.m19388H();
                    if (iM19388H3 != 0) {
                        iM19388H = ((iM19388H3 & 64) == 0 ? iM19388H3 & 63 : ((iM19388H3 & 63) << 8) | this.f349537a.m19388H()) + i15;
                        Arrays.fill(iArr, i15, iM19388H, (iM19388H3 & 128) == 0 ? 0 : this.f349538b[this.f349537a.m19388H()]);
                    }
                }
                i15 = iM19388H;
            }
            return new C28880a.b().m86022f(Bitmap.createBitmap(iArr, this.f349544h, this.f349545i, Bitmap.Config.ARGB_8888)).m86027k(this.f349542f / this.f349540d).m86028l(0).m86024h(this.f349543g / this.f349541e, 0).m86025i(0).m86030n(this.f349544h / this.f349540d).m86023g(this.f349545i / this.f349541e).m86017a();
        }

        /* renamed from: e */
        public final void m267077e(C4212y c4212y, int i14) {
            int iM19391K;
            if (i14 < 4) {
                return;
            }
            c4212y.m19402V(3);
            int i15 = i14 - 4;
            if ((c4212y.m19388H() & 128) != 0) {
                if (i15 < 7 || (iM19391K = c4212y.m19391K()) < 4) {
                    return;
                }
                this.f349544h = c4212y.m19394N();
                this.f349545i = c4212y.m19394N();
                this.f349537a.m19397Q(iM19391K - 4);
                i15 = i14 - 11;
            }
            int iM19409f = this.f349537a.m19409f();
            int iM19410g = this.f349537a.m19410g();
            if (iM19409f >= iM19410g || i15 <= 0) {
                return;
            }
            int iMin = Math.min(i15, iM19410g - iM19409f);
            c4212y.m19415l(this.f349537a.m19408e(), iM19409f, iMin);
            this.f349537a.m19401U(iM19409f + iMin);
        }

        /* renamed from: f */
        public final void m267078f(C4212y c4212y, int i14) {
            if (i14 < 19) {
                return;
            }
            this.f349540d = c4212y.m19394N();
            this.f349541e = c4212y.m19394N();
            c4212y.m19402V(11);
            this.f349542f = c4212y.m19394N();
            this.f349543g = c4212y.m19394N();
        }

        /* renamed from: g */
        public final void m267079g(C4212y c4212y, int i14) {
            if (i14 % 5 != 2) {
                return;
            }
            c4212y.m19402V(2);
            Arrays.fill(this.f349538b, 0);
            int i15 = i14 / 5;
            for (int i16 = 0; i16 < i15; i16++) {
                int iM19388H = c4212y.m19388H();
                int iM19388H2 = c4212y.m19388H();
                int iM19388H3 = c4212y.m19388H();
                int iM19388H4 = c4212y.m19388H();
                double d14 = iM19388H2;
                double d15 = iM19388H3 - 128;
                double d16 = iM19388H4 - 128;
                this.f349538b[iM19388H] = (C4197k0.m19281p((int) ((d14 - (0.34414d * d16)) - (d15 * 0.71414d)), 0, SuggestionResultType.REGION) << 8) | (c4212y.m19388H() << 24) | (C4197k0.m19281p((int) ((1.402d * d15) + d14), 0, SuggestionResultType.REGION) << 16) | C4197k0.m19281p((int) (d14 + (d16 * 1.772d)), 0, SuggestionResultType.REGION);
            }
            this.f349539c = true;
        }

        /* renamed from: h */
        public void m267080h() {
            this.f349540d = 0;
            this.f349541e = 0;
            this.f349542f = 0;
            this.f349543g = 0;
            this.f349544h = 0;
            this.f349545i = 0;
            this.f349537a.m19397Q(0);
            this.f349539c = false;
        }
    }

    /* renamed from: f */
    public static C28880a m267071f(C4212y c4212y, a aVar) {
        int iM19410g = c4212y.m19410g();
        int iM19388H = c4212y.m19388H();
        int iM19394N = c4212y.m19394N();
        int iM19409f = c4212y.m19409f() + iM19394N;
        C28880a c28880aM267076d = null;
        if (iM19409f > iM19410g) {
            c4212y.m19401U(iM19410g);
            return null;
        }
        if (iM19388H != 128) {
            switch (iM19388H) {
                case 20:
                    aVar.m267079g(c4212y, iM19394N);
                    break;
                case 21:
                    aVar.m267077e(c4212y, iM19394N);
                    break;
                case 22:
                    aVar.m267078f(c4212y, iM19394N);
                    break;
            }
        } else {
            c28880aM267076d = aVar.m267076d();
            aVar.m267080h();
        }
        c4212y.m19401U(iM19409f);
        return c28880aM267076d;
    }

    @Override // p664v6.InterfaceC77309r
    /* renamed from: a */
    public void mo881a(byte[] bArr, int i14, int i15, InterfaceC77309r.b bVar, InterfaceC4190h<C77296e> interfaceC4190h) {
        this.f349533a.m19399S(bArr, i15 + i14);
        this.f349533a.m19401U(i14);
        m267072e(this.f349533a);
        this.f349535c.m267080h();
        ArrayList arrayList = new ArrayList();
        while (this.f349533a.m19404a() >= 3) {
            C28880a c28880aM267071f = m267071f(this.f349533a, this.f349535c);
            if (c28880aM267071f != null) {
                arrayList.add(c28880aM267071f);
            }
        }
        interfaceC4190h.accept(new C77296e(arrayList, -9223372036854775807L, -9223372036854775807L));
    }

    @Override // p664v6.InterfaceC77309r
    /* renamed from: b */
    public int mo882b() {
        return 2;
    }

    /* renamed from: e */
    public final void m267072e(C4212y c4212y) {
        if (c4212y.m19404a() <= 0 || c4212y.m19413j() != 120) {
            return;
        }
        if (this.f349536d == null) {
            this.f349536d = new Inflater();
        }
        if (C4197k0.m19191D0(c4212y, this.f349534b, this.f349536d)) {
            c4212y.m19399S(this.f349534b.m19408e(), this.f349534b.m19410g());
        }
    }
}
