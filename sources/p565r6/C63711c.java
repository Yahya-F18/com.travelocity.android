package p565r6;

import android.util.Pair;
import androidx.media3.common.util.C4197k0;
import androidx.media3.extractor.metadata.id3.MlltFrame;
import com.expedia.p125lx.common.MapConstants;
import p037b6.C6080k0;
import p037b6.InterfaceC6078j0;

/* compiled from: MlltSeeker.java */
/* renamed from: r6.c */
/* loaded from: classes12.dex */
public final class C63711c implements InterfaceC63715g {

    /* renamed from: a */
    public final long[] f254152a;

    /* renamed from: b */
    public final long[] f254153b;

    /* renamed from: c */
    public final long f254154c;

    public C63711c(long[] jArr, long[] jArr2, long j14) {
        this.f254152a = jArr;
        this.f254153b = jArr2;
        this.f254154c = j14 == -9223372036854775807L ? C4197k0.m19219R0(jArr2[jArr2.length - 1]) : j14;
    }

    /* renamed from: a */
    public static C63711c m198295a(long j14, MlltFrame mlltFrame, long j15) {
        int length = mlltFrame.f25106h.length;
        int i14 = length + 1;
        long[] jArr = new long[i14];
        long[] jArr2 = new long[i14];
        jArr[0] = j14;
        long j16 = 0;
        jArr2[0] = 0;
        for (int i15 = 1; i15 <= length; i15++) {
            int i16 = i15 - 1;
            j14 += mlltFrame.f25104f + mlltFrame.f25106h[i16];
            j16 += mlltFrame.f25105g + mlltFrame.f25107i[i16];
            jArr[i15] = j14;
            jArr2[i15] = j16;
        }
        return new C63711c(jArr, jArr2, j15);
    }

    /* renamed from: b */
    public static Pair<Long, Long> m198296b(long j14, long[] jArr, long[] jArr2) {
        int iM19257h = C4197k0.m19257h(jArr, j14, true, true);
        long j15 = jArr[iM19257h];
        long j16 = jArr2[iM19257h];
        int i14 = iM19257h + 1;
        if (i14 == jArr.length) {
            return Pair.create(Long.valueOf(j15), Long.valueOf(j16));
        }
        return Pair.create(Long.valueOf(j14), Long.valueOf(((long) ((jArr[i14] == j15 ? MapConstants.DEFAULT_COORDINATE : (j14 - j15) / (r6 - j15)) * (jArr2[i14] - j16))) + j16));
    }

    @Override // p037b6.InterfaceC6078j0
    /* renamed from: c */
    public InterfaceC6078j0.a mo26900c(long j14) {
        Pair<Long, Long> pairM198296b = m198296b(C4197k0.m19307x1(C4197k0.m19284q(j14, 0L, this.f254154c)), this.f254153b, this.f254152a);
        return new InterfaceC6078j0.a(new C6080k0(C4197k0.m19219R0(((Long) pairM198296b.first).longValue()), ((Long) pairM198296b.second).longValue()));
    }

    @Override // p037b6.InterfaceC6078j0
    /* renamed from: f */
    public boolean mo26901f() {
        return true;
    }

    @Override // p565r6.InterfaceC63715g
    /* renamed from: h */
    public long mo198290h() {
        return -1L;
    }

    @Override // p565r6.InterfaceC63715g
    /* renamed from: i */
    public long mo198291i(long j14) {
        return C4197k0.m19219R0(((Long) m198296b(j14, this.f254152a, this.f254153b).second).longValue());
    }

    @Override // p037b6.InterfaceC6078j0
    /* renamed from: j */
    public long mo21257j() {
        return this.f254154c;
    }
}
