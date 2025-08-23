package p612t6;

import androidx.media3.common.C4165a;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4212y;
import com.expedia.bookings.data.SuggestionResultType;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import nm3.AbstractC55507l0;
import p037b6.C6092q0;
import p612t6.AbstractC71836i;

/* compiled from: VorbisReader.java */
/* renamed from: t6.j */
/* loaded from: classes12.dex */
public final class C71837j extends AbstractC71836i {

    /* renamed from: n */
    public a f287973n;

    /* renamed from: o */
    public int f287974o;

    /* renamed from: p */
    public boolean f287975p;

    /* renamed from: q */
    public C6092q0.c f287976q;

    /* renamed from: r */
    public C6092q0.a f287977r;

    /* compiled from: VorbisReader.java */
    /* renamed from: t6.j$a */
    public static final class a {

        /* renamed from: a */
        public final C6092q0.c f287978a;

        /* renamed from: b */
        public final C6092q0.a f287979b;

        /* renamed from: c */
        public final byte[] f287980c;

        /* renamed from: d */
        public final C6092q0.b[] f287981d;

        /* renamed from: e */
        public final int f287982e;

        public a(C6092q0.c cVar, C6092q0.a aVar, byte[] bArr, C6092q0.b[] bVarArr, int i14) {
            this.f287978a = cVar;
            this.f287979b = aVar;
            this.f287980c = bArr;
            this.f287981d = bVarArr;
            this.f287982e = i14;
        }
    }

    /* renamed from: n */
    public static void m224232n(C4212y c4212y, long j14) {
        if (c4212y.m19405b() < c4212y.m19410g() + 4) {
            c4212y.m19398R(Arrays.copyOf(c4212y.m19408e(), c4212y.m19410g() + 4));
        } else {
            c4212y.m19400T(c4212y.m19410g() + 4);
        }
        byte[] bArrM19408e = c4212y.m19408e();
        bArrM19408e[c4212y.m19410g() - 4] = (byte) (j14 & 255);
        bArrM19408e[c4212y.m19410g() - 3] = (byte) ((j14 >>> 8) & 255);
        bArrM19408e[c4212y.m19410g() - 2] = (byte) ((j14 >>> 16) & 255);
        bArrM19408e[c4212y.m19410g() - 1] = (byte) ((j14 >>> 24) & 255);
    }

    /* renamed from: o */
    public static int m224233o(byte b14, a aVar) {
        return !aVar.f287981d[m224234p(b14, aVar.f287982e, 1)].f31897a ? aVar.f287978a.f31907g : aVar.f287978a.f31908h;
    }

    /* renamed from: p */
    public static int m224234p(byte b14, int i14, int i15) {
        return (b14 >> i15) & (SuggestionResultType.REGION >>> (8 - i14));
    }

    /* renamed from: r */
    public static boolean m224235r(C4212y c4212y) {
        try {
            return C6092q0.m27051o(1, c4212y, true);
        } catch (ParserException unused) {
            return false;
        }
    }

    @Override // p612t6.AbstractC71836i
    /* renamed from: e */
    public void mo224226e(long j14) {
        super.mo224226e(j14);
        this.f287975p = j14 != 0;
        C6092q0.c cVar = this.f287976q;
        this.f287974o = cVar != null ? cVar.f31907g : 0;
    }

    @Override // p612t6.AbstractC71836i
    /* renamed from: f */
    public long mo224202f(C4212y c4212y) {
        if ((c4212y.m19408e()[0] & 1) == 1) {
            return -1L;
        }
        int iM224233o = m224233o(c4212y.m19408e()[0], (a) C4176a.m19078i(this.f287973n));
        long j14 = this.f287975p ? (this.f287974o + iM224233o) / 4 : 0;
        m224232n(c4212y, j14);
        this.f287975p = true;
        this.f287974o = iM224233o;
        return j14;
    }

    @Override // p612t6.AbstractC71836i
    /* renamed from: h */
    public boolean mo224203h(C4212y c4212y, long j14, AbstractC71836i.b bVar) throws IOException {
        if (this.f287973n != null) {
            C4176a.m19074e(bVar.f287971a);
            return false;
        }
        a aVarM224236q = m224236q(c4212y);
        this.f287973n = aVarM224236q;
        if (aVarM224236q == null) {
            return true;
        }
        C6092q0.c cVar = aVarM224236q.f287978a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(cVar.f31910j);
        arrayList.add(aVarM224236q.f287980c);
        bVar.f287971a = new C4165a.b().m18931i0("audio/vorbis").m18906J(cVar.f31905e).m18926d0(cVar.f31904d).m18907K(cVar.f31902b).m18932j0(cVar.f31903c).m18920X(arrayList).m18924b0(C6092q0.m27040d(AbstractC55507l0.m172901v(aVarM224236q.f287979b.f31895b))).m18904H();
        return true;
    }

    @Override // p612t6.AbstractC71836i
    /* renamed from: l */
    public void mo224204l(boolean z14) {
        super.mo224204l(z14);
        if (z14) {
            this.f287973n = null;
            this.f287976q = null;
            this.f287977r = null;
        }
        this.f287974o = 0;
        this.f287975p = false;
    }

    /* renamed from: q */
    public a m224236q(C4212y c4212y) throws IOException {
        C6092q0.c cVar = this.f287976q;
        if (cVar == null) {
            this.f287976q = C6092q0.m27048l(c4212y);
            return null;
        }
        C6092q0.a aVar = this.f287977r;
        if (aVar == null) {
            this.f287977r = C6092q0.m27046j(c4212y);
            return null;
        }
        byte[] bArr = new byte[c4212y.m19410g()];
        System.arraycopy(c4212y.m19408e(), 0, bArr, 0, c4212y.m19410g());
        return new a(cVar, aVar, bArr, C6092q0.m27049m(c4212y, cVar.f31902b), C6092q0.m27038b(r4.length - 1));
    }
}
