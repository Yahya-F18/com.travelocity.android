package androidx.media3.exoplayer.audio;

import androidx.media3.common.util.C4197k0;
import androidx.media3.exoplayer.audio.DefaultAudioSink;
import com.expedia.bookings.androidcommon.snackbar.SnackbarViewModelKt;
import qm3.C62655e;

/* compiled from: DefaultAudioTrackBufferSizeProvider.java */
/* renamed from: androidx.media3.exoplayer.audio.j0 */
/* loaded from: classes.dex */
public class C4280j0 implements DefaultAudioSink.InterfaceC4252e {

    /* renamed from: b */
    public final int f23435b;

    /* renamed from: c */
    public final int f23436c;

    /* renamed from: d */
    public final int f23437d;

    /* renamed from: e */
    public final int f23438e;

    /* renamed from: f */
    public final int f23439f;

    /* renamed from: g */
    public final int f23440g;

    /* renamed from: h */
    public final int f23441h;

    /* compiled from: DefaultAudioTrackBufferSizeProvider.java */
    /* renamed from: androidx.media3.exoplayer.audio.j0$a */
    public static class a {

        /* renamed from: a */
        public int f23442a = 250000;

        /* renamed from: b */
        public int f23443b = 750000;

        /* renamed from: c */
        public int f23444c = 4;

        /* renamed from: d */
        public int f23445d = 250000;

        /* renamed from: e */
        public int f23446e = 50000000;

        /* renamed from: f */
        public int f23447f = 2;

        /* renamed from: g */
        public int f23448g = 4;

        /* renamed from: h */
        public C4280j0 m19776h() {
            return new C4280j0(this);
        }
    }

    public C4280j0(a aVar) {
        this.f23435b = aVar.f23442a;
        this.f23436c = aVar.f23443b;
        this.f23437d = aVar.f23444c;
        this.f23438e = aVar.f23445d;
        this.f23439f = aVar.f23446e;
        this.f23440g = aVar.f23447f;
        this.f23441h = aVar.f23448g;
    }

    /* renamed from: b */
    public static int m19763b(int i14, int i15, int i16) {
        return C62655e.m194980d(((i14 * i15) * i16) / 1000000);
    }

    /* renamed from: d */
    public static int m19764d(int i14) {
        switch (i14) {
            case 5:
                return 80000;
            case 6:
            case 18:
                return 768000;
            case 7:
                return 192000;
            case 8:
                return 2250000;
            case 9:
                return 40000;
            case 10:
                return 100000;
            case 11:
                return 16000;
            case 12:
                return 7000;
            case 13:
            case 19:
            default:
                throw new IllegalArgumentException();
            case 14:
                return 3062500;
            case 15:
                return SnackbarViewModelKt.EGDS_TOAST_DURATION_LONG;
            case 16:
                return 256000;
            case 17:
                return 336000;
            case 20:
                return 63750;
        }
    }

    @Override // androidx.media3.exoplayer.audio.DefaultAudioSink.InterfaceC4252e
    /* renamed from: a */
    public int mo19684a(int i14, int i15, int i16, int i17, int i18, int i19, double d14) {
        return (((Math.max(i14, (int) (m19765c(i14, i15, i16, i17, i18, i19) * d14)) + i17) - 1) / i17) * i17;
    }

    /* renamed from: c */
    public int m19765c(int i14, int i15, int i16, int i17, int i18, int i19) {
        if (i16 == 0) {
            return m19768g(i14, i18, i17);
        }
        if (i16 == 1) {
            return m19766e(i15);
        }
        if (i16 == 2) {
            return m19767f(i15, i19);
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: e */
    public int m19766e(int i14) {
        return C62655e.m194980d((this.f23439f * m19764d(i14)) / 1000000);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x001a  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int m19767f(int r4, int r5) {
        /*
            r3 = this;
            int r0 = r3.f23438e
            r1 = 5
            r2 = 8
            if (r4 != r1) goto Lb
            int r3 = r3.f23440g
        L9:
            int r0 = r0 * r3
            goto L10
        Lb:
            if (r4 != r2) goto L10
            int r3 = r3.f23441h
            goto L9
        L10:
            r3 = -1
            if (r5 == r3) goto L1a
            java.math.RoundingMode r3 = java.math.RoundingMode.CEILING
            int r3 = pm3.C60600c.m189237a(r5, r2, r3)
            goto L1e
        L1a:
            int r3 = m19764d(r4)
        L1e:
            long r4 = (long) r0
            long r0 = (long) r3
            long r4 = r4 * r0
            r0 = 1000000(0xf4240, double:4.940656E-318)
            long r4 = r4 / r0
            int r3 = qm3.C62655e.m194980d(r4)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.audio.C4280j0.m19767f(int, int):int");
    }

    /* renamed from: g */
    public int m19768g(int i14, int i15, int i16) {
        return C4197k0.m19281p(i14 * this.f23437d, m19763b(this.f23435b, i15, i16), m19763b(this.f23436c, i15, i16));
    }
}
