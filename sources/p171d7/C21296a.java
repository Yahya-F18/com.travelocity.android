package p171d7;

import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4212y;
import androidx.media3.common.util.InterfaceC4190h;
import java.util.ArrayList;
import java.util.Collections;
import p261g5.C28880a;
import p664v6.C77296e;
import p664v6.InterfaceC77309r;

/* compiled from: Mp4WebvttParser.java */
/* renamed from: d7.a */
/* loaded from: classes12.dex */
public final class C21296a implements InterfaceC77309r {

    /* renamed from: a */
    public final C4212y f73414a = new C4212y();

    /* renamed from: e */
    public static C28880a m62526e(C4212y c4212y, int i14) {
        CharSequence charSequenceM62585q = null;
        C28880a.b bVarM62583o = null;
        while (i14 > 0) {
            C4176a.m19071b(i14 >= 8, "Incomplete vtt cue box header found.");
            int iM19420q = c4212y.m19420q();
            int iM19420q2 = c4212y.m19420q();
            int i15 = iM19420q - 8;
            String strM19200I = C4197k0.m19200I(c4212y.m19408e(), c4212y.m19409f(), i15);
            c4212y.m19402V(i15);
            i14 = (i14 - 8) - i15;
            if (iM19420q2 == 1937011815) {
                bVarM62583o = C21300e.m62583o(strM19200I);
            } else if (iM19420q2 == 1885436268) {
                charSequenceM62585q = C21300e.m62585q(null, strM19200I.trim(), Collections.EMPTY_LIST);
            }
        }
        if (charSequenceM62585q == null) {
            charSequenceM62585q = "";
        }
        return bVarM62583o != null ? bVarM62583o.m86031o(charSequenceM62585q).m86017a() : C21300e.m62580l(charSequenceM62585q);
    }

    @Override // p664v6.InterfaceC77309r
    /* renamed from: a */
    public void mo881a(byte[] bArr, int i14, int i15, InterfaceC77309r.b bVar, InterfaceC4190h<C77296e> interfaceC4190h) {
        this.f73414a.m19399S(bArr, i15 + i14);
        this.f73414a.m19401U(i14);
        ArrayList arrayList = new ArrayList();
        while (this.f73414a.m19404a() > 0) {
            C4176a.m19071b(this.f73414a.m19404a() >= 8, "Incomplete Mp4Webvtt Top Level box header found.");
            int iM19420q = this.f73414a.m19420q();
            if (this.f73414a.m19420q() == 1987343459) {
                arrayList.add(m62526e(this.f73414a, iM19420q - 8));
            } else {
                this.f73414a.m19402V(iM19420q - 8);
            }
        }
        interfaceC4190h.accept(new C77296e(arrayList, -9223372036854775807L, -9223372036854775807L));
    }

    @Override // p664v6.InterfaceC77309r
    /* renamed from: b */
    public int mo882b() {
        return 2;
    }
}
