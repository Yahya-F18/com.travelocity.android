package p171d7;

import android.text.TextUtils;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.C4212y;
import androidx.media3.common.util.InterfaceC4190h;
import java.util.ArrayList;
import p664v6.C77296e;
import p664v6.C77300i;
import p664v6.InterfaceC77309r;

/* compiled from: WebvttParser.java */
/* renamed from: d7.g */
/* loaded from: classes12.dex */
public final class C21302g implements InterfaceC77309r {

    /* renamed from: a */
    public final C4212y f73463a = new C4212y();

    /* renamed from: b */
    public final C21297b f73464b = new C21297b();

    /* renamed from: e */
    public static int m62606e(C4212y c4212y) {
        int i14 = -1;
        int iM19409f = 0;
        while (i14 == -1) {
            iM19409f = c4212y.m19409f();
            String strM19422s = c4212y.m19422s();
            i14 = strM19422s == null ? 0 : "STYLE".equals(strM19422s) ? 2 : strM19422s.startsWith("NOTE") ? 1 : 3;
        }
        c4212y.m19401U(iM19409f);
        return i14;
    }

    /* renamed from: f */
    public static void m62607f(C4212y c4212y) {
        while (!TextUtils.isEmpty(c4212y.m19422s())) {
        }
    }

    @Override // p664v6.InterfaceC77309r
    /* renamed from: a */
    public void mo881a(byte[] bArr, int i14, int i15, InterfaceC77309r.b bVar, InterfaceC4190h<C77296e> interfaceC4190h) {
        C21299d c21299dM62581m;
        this.f73463a.m19399S(bArr, i15 + i14);
        this.f73463a.m19401U(i14);
        ArrayList arrayList = new ArrayList();
        try {
            C21303h.m62612e(this.f73463a);
            while (!TextUtils.isEmpty(this.f73463a.m19422s())) {
            }
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                int iM62606e = m62606e(this.f73463a);
                if (iM62606e == 0) {
                    C77300i.m242589c(new C21305j(arrayList2), bVar, interfaceC4190h);
                    return;
                }
                if (iM62606e == 1) {
                    m62607f(this.f73463a);
                } else if (iM62606e == 2) {
                    if (!arrayList2.isEmpty()) {
                        throw new IllegalArgumentException("A style block was found after the first cue.");
                    }
                    this.f73463a.m19422s();
                    arrayList.addAll(this.f73464b.m62540d(this.f73463a));
                } else if (iM62606e == 3 && (c21299dM62581m = C21300e.m62581m(this.f73463a, arrayList)) != null) {
                    arrayList2.add(c21299dM62581m);
                }
            }
        } catch (ParserException e14) {
            throw new IllegalArgumentException(e14);
        }
    }

    @Override // p664v6.InterfaceC77309r
    /* renamed from: b */
    public int mo882b() {
        return 1;
    }
}
