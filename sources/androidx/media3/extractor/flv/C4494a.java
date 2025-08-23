package androidx.media3.extractor.flv;

import androidx.media3.common.C4165a;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.C4212y;
import androidx.media3.extractor.flv.TagPayloadReader;
import com.expedia.bookings.androidcommon.snackbar.SnackbarViewModelKt;
import java.util.Collections;
import p037b6.C6059a;
import p037b6.InterfaceC6086n0;

/* compiled from: AudioTagPayloadReader.java */
/* renamed from: androidx.media3.extractor.flv.a */
/* loaded from: classes12.dex */
public final class C4494a extends TagPayloadReader {

    /* renamed from: e */
    public static final int[] f25037e = {5512, 11025, 22050, 44100};

    /* renamed from: b */
    public boolean f25038b;

    /* renamed from: c */
    public boolean f25039c;

    /* renamed from: d */
    public int f25040d;

    public C4494a(InterfaceC6086n0 interfaceC6086n0) {
        super(interfaceC6086n0);
    }

    @Override // androidx.media3.extractor.flv.TagPayloadReader
    /* renamed from: b */
    public boolean mo21591b(C4212y c4212y) throws TagPayloadReader.UnsupportedFormatException {
        if (this.f25038b) {
            c4212y.m19402V(1);
        } else {
            int iM19388H = c4212y.m19388H();
            int i14 = (iM19388H >> 4) & 15;
            this.f25040d = i14;
            if (i14 == 2) {
                this.f25036a.mo21330f(new C4165a.b().m18931i0("audio/mpeg").m18907K(1).m18932j0(f25037e[(iM19388H >> 2) & 3]).m18904H());
                this.f25039c = true;
            } else if (i14 == 7 || i14 == 8) {
                this.f25036a.mo21330f(new C4165a.b().m18931i0(i14 == 7 ? "audio/g711-alaw" : "audio/g711-mlaw").m18907K(1).m18932j0(SnackbarViewModelKt.EGDS_TOAST_DURATION_LONG).m18904H());
                this.f25039c = true;
            } else if (i14 != 10) {
                throw new TagPayloadReader.UnsupportedFormatException("Audio format not supported: " + this.f25040d);
            }
            this.f25038b = true;
        }
        return true;
    }

    @Override // androidx.media3.extractor.flv.TagPayloadReader
    /* renamed from: c */
    public boolean mo21592c(C4212y c4212y, long j14) throws ParserException {
        if (this.f25040d == 2) {
            int iM19404a = c4212y.m19404a();
            this.f25036a.m27025b(c4212y, iM19404a);
            this.f25036a.mo21329e(j14, 1, iM19404a, 0, null);
            return true;
        }
        int iM19388H = c4212y.m19388H();
        if (iM19388H != 0 || this.f25039c) {
            if (this.f25040d == 10 && iM19388H != 1) {
                return false;
            }
            int iM19404a2 = c4212y.m19404a();
            this.f25036a.m27025b(c4212y, iM19404a2);
            this.f25036a.mo21329e(j14, 1, iM19404a2, 0, null);
            return true;
        }
        int iM19404a3 = c4212y.m19404a();
        byte[] bArr = new byte[iM19404a3];
        c4212y.m19415l(bArr, 0, iM19404a3);
        C6059a.b bVarM26878e = C6059a.m26878e(bArr);
        this.f25036a.mo21330f(new C4165a.b().m18931i0("audio/mp4a-latm").m18908L(bVarM26878e.f31712c).m18907K(bVarM26878e.f31711b).m18932j0(bVarM26878e.f31710a).m18920X(Collections.singletonList(bArr)).m18904H());
        this.f25039c = true;
        return false;
    }
}
