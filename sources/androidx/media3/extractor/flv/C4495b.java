package androidx.media3.extractor.flv;

import androidx.media3.common.C4165a;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.C4212y;
import androidx.media3.extractor.flv.TagPayloadReader;
import p037b6.C6065d;
import p037b6.InterfaceC6086n0;
import p279h5.C31361a;

/* compiled from: VideoTagPayloadReader.java */
/* renamed from: androidx.media3.extractor.flv.b */
/* loaded from: classes12.dex */
public final class C4495b extends TagPayloadReader {

    /* renamed from: b */
    public final C4212y f25041b;

    /* renamed from: c */
    public final C4212y f25042c;

    /* renamed from: d */
    public int f25043d;

    /* renamed from: e */
    public boolean f25044e;

    /* renamed from: f */
    public boolean f25045f;

    /* renamed from: g */
    public int f25046g;

    public C4495b(InterfaceC6086n0 interfaceC6086n0) {
        super(interfaceC6086n0);
        this.f25041b = new C4212y(C31361a.f117454a);
        this.f25042c = new C4212y(4);
    }

    @Override // androidx.media3.extractor.flv.TagPayloadReader
    /* renamed from: b */
    public boolean mo21591b(C4212y c4212y) throws TagPayloadReader.UnsupportedFormatException {
        int iM19388H = c4212y.m19388H();
        int i14 = (iM19388H >> 4) & 15;
        int i15 = iM19388H & 15;
        if (i15 == 7) {
            this.f25046g = i14;
            return i14 != 5;
        }
        throw new TagPayloadReader.UnsupportedFormatException("Video format not supported: " + i15);
    }

    @Override // androidx.media3.extractor.flv.TagPayloadReader
    /* renamed from: c */
    public boolean mo21592c(C4212y c4212y, long j14) throws ParserException {
        int iM19388H = c4212y.m19388H();
        long jM19421r = j14 + (c4212y.m19421r() * 1000);
        if (iM19388H == 0 && !this.f25044e) {
            C4212y c4212y2 = new C4212y(new byte[c4212y.m19404a()]);
            c4212y.m19415l(c4212y2.m19408e(), 0, c4212y.m19404a());
            C6065d c6065dM26912b = C6065d.m26912b(c4212y2);
            this.f25043d = c6065dM26912b.f31738b;
            this.f25036a.mo21330f(new C4165a.b().m18931i0("video/avc").m18908L(c6065dM26912b.f31747k).m18938p0(c6065dM26912b.f31739c).m18917U(c6065dM26912b.f31740d).m18927e0(c6065dM26912b.f31746j).m18920X(c6065dM26912b.f31737a).m18904H());
            this.f25044e = true;
            return false;
        }
        if (iM19388H != 1 || !this.f25044e) {
            return false;
        }
        int i14 = this.f25046g == 1 ? 1 : 0;
        if (!this.f25045f && i14 == 0) {
            return false;
        }
        byte[] bArrM19408e = this.f25042c.m19408e();
        bArrM19408e[0] = 0;
        bArrM19408e[1] = 0;
        bArrM19408e[2] = 0;
        int i15 = 4 - this.f25043d;
        int i16 = 0;
        while (c4212y.m19404a() > 0) {
            c4212y.m19415l(this.f25042c.m19408e(), i15, this.f25043d);
            this.f25042c.m19401U(0);
            int iM19392L = this.f25042c.m19392L();
            this.f25041b.m19401U(0);
            this.f25036a.m27025b(this.f25041b, 4);
            this.f25036a.m27025b(c4212y, iM19392L);
            i16 = i16 + 4 + iM19392L;
        }
        this.f25036a.mo21329e(jM19421r, i14, i16, 0, null);
        this.f25045f = true;
        return true;
    }
}
