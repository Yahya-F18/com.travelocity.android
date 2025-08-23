package p612t6;

import androidx.media3.common.C4165a;
import androidx.media3.common.Metadata;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4212y;
import java.util.Arrays;
import java.util.List;
import nm3.AbstractC55507l0;
import p037b6.C6074h0;
import p037b6.C6092q0;
import p612t6.AbstractC71836i;

/* compiled from: OpusReader.java */
/* renamed from: t6.h */
/* loaded from: classes12.dex */
public final class C71835h extends AbstractC71836i {

    /* renamed from: o */
    public static final byte[] f287955o = {79, 112, 117, 115, 72, 101, 97, 100};

    /* renamed from: p */
    public static final byte[] f287956p = {79, 112, 117, 115, 84, 97, 103, 115};

    /* renamed from: n */
    public boolean f287957n;

    /* renamed from: n */
    public static boolean m224220n(C4212y c4212y, byte[] bArr) {
        if (c4212y.m19404a() < bArr.length) {
            return false;
        }
        int iM19409f = c4212y.m19409f();
        byte[] bArr2 = new byte[bArr.length];
        c4212y.m19415l(bArr2, 0, bArr.length);
        c4212y.m19401U(iM19409f);
        return Arrays.equals(bArr2, bArr);
    }

    /* renamed from: o */
    public static boolean m224221o(C4212y c4212y) {
        return m224220n(c4212y, f287955o);
    }

    @Override // p612t6.AbstractC71836i
    /* renamed from: f */
    public long mo224202f(C4212y c4212y) {
        return m224224c(C6074h0.m26980e(c4212y.m19408e()));
    }

    @Override // p612t6.AbstractC71836i
    /* renamed from: h */
    public boolean mo224203h(C4212y c4212y, long j14, AbstractC71836i.b bVar) throws ParserException {
        if (m224220n(c4212y, f287955o)) {
            byte[] bArrCopyOf = Arrays.copyOf(c4212y.m19408e(), c4212y.m19410g());
            int iM26978c = C6074h0.m26978c(bArrCopyOf);
            List<byte[]> listM26976a = C6074h0.m26976a(bArrCopyOf);
            if (bVar.f287971a != null) {
                return true;
            }
            bVar.f287971a = new C4165a.b().m18931i0("audio/opus").m18907K(iM26978c).m18932j0(48000).m18920X(listM26976a).m18904H();
            return true;
        }
        byte[] bArr = f287956p;
        if (!m224220n(c4212y, bArr)) {
            C4176a.m19078i(bVar.f287971a);
            return false;
        }
        C4176a.m19078i(bVar.f287971a);
        if (this.f287957n) {
            return true;
        }
        this.f287957n = true;
        c4212y.m19402V(bArr.length);
        Metadata metadataM27040d = C6092q0.m27040d(AbstractC55507l0.m172901v(C6092q0.m27047k(c4212y, false, false).f31895b));
        if (metadataM27040d == null) {
            return true;
        }
        bVar.f287971a = bVar.f287971a.m18866a().m18924b0(metadataM27040d.m18842b(bVar.f287971a.f22774j)).m18904H();
        return true;
    }

    @Override // p612t6.AbstractC71836i
    /* renamed from: l */
    public void mo224204l(boolean z14) {
        super.mo224204l(z14);
        if (z14) {
            this.f287957n = false;
        }
    }
}
