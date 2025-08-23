package p056c7;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4203p;
import androidx.media3.common.util.C4212y;
import androidx.media3.common.util.InterfaceC4190h;
import com.expedia.bookings.data.SuggestionResultType;
import java.nio.charset.Charset;
import java.util.List;
import mm3.C52597e;
import nm3.AbstractC55507l0;
import p261g5.C28880a;
import p664v6.C77296e;
import p664v6.InterfaceC77309r;

/* compiled from: Tx3gParser.java */
/* renamed from: c7.a */
/* loaded from: classes12.dex */
public final class C7578a implements InterfaceC77309r {

    /* renamed from: a */
    public final C4212y f39017a = new C4212y();

    /* renamed from: b */
    public final boolean f39018b;

    /* renamed from: c */
    public final int f39019c;

    /* renamed from: d */
    public final int f39020d;

    /* renamed from: e */
    public final String f39021e;

    /* renamed from: f */
    public final float f39022f;

    /* renamed from: g */
    public final int f39023g;

    public C7578a(List<byte[]> list) {
        if (list.size() != 1 || (list.get(0).length != 48 && list.get(0).length != 53)) {
            this.f39019c = 0;
            this.f39020d = -1;
            this.f39021e = "sans-serif";
            this.f39018b = false;
            this.f39022f = 0.85f;
            this.f39023g = -1;
            return;
        }
        byte[] bArr = list.get(0);
        this.f39019c = bArr[24];
        this.f39020d = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
        this.f39021e = "Serif".equals(C4197k0.m19200I(bArr, 43, bArr.length - 43)) ? "serif" : "sans-serif";
        int i14 = bArr[25] * 20;
        this.f39023g = i14;
        boolean z14 = (bArr[0] & 32) != 0;
        this.f39018b = z14;
        if (z14) {
            this.f39022f = C4197k0.m19278o(((bArr[11] & 255) | ((bArr[10] & 255) << 8)) / i14, 0.0f, 0.95f);
        } else {
            this.f39022f = 0.85f;
        }
    }

    /* renamed from: f */
    public static void m31598f(SpannableStringBuilder spannableStringBuilder, int i14, int i15, int i16, int i17, int i18) {
        if (i14 != i15) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i14 >>> 8) | ((i14 & SuggestionResultType.REGION) << 24)), i16, i17, i18 | 33);
        }
    }

    /* renamed from: g */
    public static void m31599g(SpannableStringBuilder spannableStringBuilder, int i14, int i15, int i16, int i17, int i18) {
        if (i14 != i15) {
            int i19 = i18 | 33;
            boolean z14 = (i14 & 1) != 0;
            boolean z15 = (i14 & 2) != 0;
            if (z14) {
                if (z15) {
                    spannableStringBuilder.setSpan(new StyleSpan(3), i16, i17, i19);
                } else {
                    spannableStringBuilder.setSpan(new StyleSpan(1), i16, i17, i19);
                }
            } else if (z15) {
                spannableStringBuilder.setSpan(new StyleSpan(2), i16, i17, i19);
            }
            boolean z16 = (i14 & 4) != 0;
            if (z16) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i16, i17, i19);
            }
            if (z16 || z14 || z15) {
                return;
            }
            spannableStringBuilder.setSpan(new StyleSpan(0), i16, i17, i19);
        }
    }

    /* renamed from: h */
    public static void m31600h(SpannableStringBuilder spannableStringBuilder, String str, int i14, int i15) {
        if (str != "sans-serif") {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), i14, i15, 16711713);
        }
    }

    /* renamed from: i */
    public static String m31601i(C4212y c4212y) {
        C4176a.m19070a(c4212y.m19404a() >= 2);
        int iM19394N = c4212y.m19394N();
        if (iM19394N == 0) {
            return "";
        }
        int iM19409f = c4212y.m19409f();
        Charset charsetM19396P = c4212y.m19396P();
        int iM19409f2 = iM19394N - (c4212y.m19409f() - iM19409f);
        if (charsetM19396P == null) {
            charsetM19396P = C52597e.f210590c;
        }
        return c4212y.m19386F(iM19409f2, charsetM19396P);
    }

    @Override // p664v6.InterfaceC77309r
    /* renamed from: a */
    public void mo881a(byte[] bArr, int i14, int i15, InterfaceC77309r.b bVar, InterfaceC4190h<C77296e> interfaceC4190h) {
        this.f39017a.m19399S(bArr, i15 + i14);
        this.f39017a.m19401U(i14);
        String strM31601i = m31601i(this.f39017a);
        if (strM31601i.isEmpty()) {
            interfaceC4190h.accept(new C77296e(AbstractC55507l0.m172888A(), -9223372036854775807L, -9223372036854775807L));
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strM31601i);
        m31599g(spannableStringBuilder, this.f39019c, 0, 0, spannableStringBuilder.length(), 16711680);
        m31598f(spannableStringBuilder, this.f39020d, -1, 0, spannableStringBuilder.length(), 16711680);
        m31600h(spannableStringBuilder, this.f39021e, 0, spannableStringBuilder.length());
        float fM19278o = this.f39022f;
        while (this.f39017a.m19404a() >= 8) {
            int iM19409f = this.f39017a.m19409f();
            int iM19420q = this.f39017a.m19420q();
            int iM19420q2 = this.f39017a.m19420q();
            if (iM19420q2 == 1937013100) {
                C4176a.m19070a(this.f39017a.m19404a() >= 2);
                int iM19394N = this.f39017a.m19394N();
                for (int i16 = 0; i16 < iM19394N; i16++) {
                    m31602e(this.f39017a, spannableStringBuilder);
                }
            } else if (iM19420q2 == 1952608120 && this.f39018b) {
                C4176a.m19070a(this.f39017a.m19404a() >= 2);
                fM19278o = C4197k0.m19278o(this.f39017a.m19394N() / this.f39023g, 0.0f, 0.95f);
            }
            this.f39017a.m19401U(iM19409f + iM19420q);
        }
        interfaceC4190h.accept(new C77296e(AbstractC55507l0.m172889B(new C28880a.b().m86031o(spannableStringBuilder).m86024h(fM19278o, 0).m86025i(0).m86017a()), -9223372036854775807L, -9223372036854775807L));
    }

    @Override // p664v6.InterfaceC77309r
    /* renamed from: b */
    public int mo882b() {
        return 2;
    }

    /* renamed from: e */
    public final void m31602e(C4212y c4212y, SpannableStringBuilder spannableStringBuilder) {
        C4176a.m19070a(c4212y.m19404a() >= 12);
        int iM19394N = c4212y.m19394N();
        int iM19394N2 = c4212y.m19394N();
        c4212y.m19402V(2);
        int iM19388H = c4212y.m19388H();
        c4212y.m19402V(1);
        int iM19420q = c4212y.m19420q();
        if (iM19394N2 > spannableStringBuilder.length()) {
            C4203p.m19342h("Tx3gParser", "Truncating styl end (" + iM19394N2 + ") to cueText.length() (" + spannableStringBuilder.length() + ").");
            iM19394N2 = spannableStringBuilder.length();
        }
        int i14 = iM19394N2;
        if (iM19394N < i14) {
            m31599g(spannableStringBuilder, iM19388H, this.f39019c, iM19394N, i14, 0);
            m31598f(spannableStringBuilder, iM19420q, this.f39020d, iM19394N, i14, 0);
            return;
        }
        C4203p.m19342h("Tx3gParser", "Ignoring styl with start (" + iM19394N + ") >= end (" + i14 + ").");
    }
}
