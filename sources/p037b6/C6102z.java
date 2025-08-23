package p037b6;

import androidx.media3.common.C4165a;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4211x;
import androidx.media3.extractor.metadata.flac.PictureFrame;
import com.expedia.bookings.androidcommon.snackbar.SnackbarViewModelKt;
import java.util.Collections;
import java.util.List;

/* compiled from: FlacStreamMetadata.java */
/* renamed from: b6.z */
/* loaded from: classes12.dex */
public final class C6102z {

    /* renamed from: a */
    public final int f31917a;

    /* renamed from: b */
    public final int f31918b;

    /* renamed from: c */
    public final int f31919c;

    /* renamed from: d */
    public final int f31920d;

    /* renamed from: e */
    public final int f31921e;

    /* renamed from: f */
    public final int f31922f;

    /* renamed from: g */
    public final int f31923g;

    /* renamed from: h */
    public final int f31924h;

    /* renamed from: i */
    public final int f31925i;

    /* renamed from: j */
    public final long f31926j;

    /* renamed from: k */
    public final a f31927k;

    /* renamed from: l */
    public final Metadata f31928l;

    /* compiled from: FlacStreamMetadata.java */
    /* renamed from: b6.z$a */
    public static class a {

        /* renamed from: a */
        public final long[] f31929a;

        /* renamed from: b */
        public final long[] f31930b;

        public a(long[] jArr, long[] jArr2) {
            this.f31929a = jArr;
            this.f31930b = jArr2;
        }
    }

    public C6102z(byte[] bArr, int i14) {
        C4211x c4211x = new C4211x(bArr);
        c4211x.m19377p(i14 * 8);
        this.f31917a = c4211x.m19369h(16);
        this.f31918b = c4211x.m19369h(16);
        this.f31919c = c4211x.m19369h(24);
        this.f31920d = c4211x.m19369h(24);
        int iM19369h = c4211x.m19369h(20);
        this.f31921e = iM19369h;
        this.f31922f = m27081j(iM19369h);
        this.f31923g = c4211x.m19369h(3) + 1;
        int iM19369h2 = c4211x.m19369h(5) + 1;
        this.f31924h = iM19369h2;
        this.f31925i = m27080e(iM19369h2);
        this.f31926j = c4211x.m19371j(36);
        this.f31927k = null;
        this.f31928l = null;
    }

    /* renamed from: e */
    public static int m27080e(int i14) {
        if (i14 == 8) {
            return 1;
        }
        if (i14 == 12) {
            return 2;
        }
        if (i14 == 16) {
            return 4;
        }
        if (i14 != 20) {
            return i14 != 24 ? -1 : 6;
        }
        return 5;
    }

    /* renamed from: j */
    public static int m27081j(int i14) {
        switch (i14) {
            case SnackbarViewModelKt.EGDS_TOAST_DURATION_LONG /* 8000 */:
                return 4;
            case 16000:
                return 5;
            case 22050:
                return 6;
            case 24000:
                return 7;
            case 32000:
                return 8;
            case 44100:
                return 9;
            case 48000:
                return 10;
            case 88200:
                return 1;
            case 96000:
                return 11;
            case 176400:
                return 2;
            case 192000:
                return 3;
            default:
                return -1;
        }
    }

    /* renamed from: a */
    public C6102z m27082a(List<PictureFrame> list) {
        return new C6102z(this.f31917a, this.f31918b, this.f31919c, this.f31920d, this.f31921e, this.f31923g, this.f31924h, this.f31926j, this.f31927k, m27088h(new Metadata(list)));
    }

    /* renamed from: b */
    public C6102z m27083b(a aVar) {
        return new C6102z(this.f31917a, this.f31918b, this.f31919c, this.f31920d, this.f31921e, this.f31923g, this.f31924h, this.f31926j, aVar, this.f31928l);
    }

    /* renamed from: c */
    public C6102z m27084c(List<String> list) {
        return new C6102z(this.f31917a, this.f31918b, this.f31919c, this.f31920d, this.f31921e, this.f31923g, this.f31924h, this.f31926j, this.f31927k, m27088h(C6092q0.m27040d(list)));
    }

    /* renamed from: d */
    public long m27085d() {
        long j14;
        long j15;
        int i14 = this.f31920d;
        if (i14 > 0) {
            j14 = (i14 + this.f31919c) / 2;
            j15 = 1;
        } else {
            int i15 = this.f31917a;
            j14 = ((((i15 != this.f31918b || i15 <= 0) ? 4096L : i15) * this.f31923g) * this.f31924h) / 8;
            j15 = 64;
        }
        return j14 + j15;
    }

    /* renamed from: f */
    public long m27086f() {
        long j14 = this.f31926j;
        if (j14 == 0) {
            return -9223372036854775807L;
        }
        return (j14 * 1000000) / this.f31921e;
    }

    /* renamed from: g */
    public C4165a m27087g(byte[] bArr, Metadata metadata) {
        bArr[4] = Byte.MIN_VALUE;
        int i14 = this.f31920d;
        if (i14 <= 0) {
            i14 = -1;
        }
        return new C4165a.b().m18931i0("audio/flac").m18923a0(i14).m18907K(this.f31923g).m18932j0(this.f31921e).m18925c0(C4197k0.m19264j0(this.f31924h)).m18920X(Collections.singletonList(bArr)).m18924b0(m27088h(metadata)).m18904H();
    }

    /* renamed from: h */
    public Metadata m27088h(Metadata metadata) {
        Metadata metadata2 = this.f31928l;
        return metadata2 == null ? metadata : metadata2.m18842b(metadata);
    }

    /* renamed from: i */
    public long m27089i(long j14) {
        return C4197k0.m19284q((j14 * this.f31921e) / 1000000, 0L, this.f31926j - 1);
    }

    public C6102z(int i14, int i15, int i16, int i17, int i18, int i19, int i24, long j14, a aVar, Metadata metadata) {
        this.f31917a = i14;
        this.f31918b = i15;
        this.f31919c = i16;
        this.f31920d = i17;
        this.f31921e = i18;
        this.f31922f = m27081j(i18);
        this.f31923g = i19;
        this.f31924h = i24;
        this.f31925i = m27080e(i24);
        this.f31926j = j14;
        this.f31927k = aVar;
        this.f31928l = metadata;
    }
}
