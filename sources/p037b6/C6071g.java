package p037b6;

import androidx.media3.common.util.C4197k0;
import java.util.Arrays;
import p037b6.InterfaceC6078j0;

/* compiled from: ChunkIndex.java */
/* renamed from: b6.g */
/* loaded from: classes12.dex */
public final class C6071g implements InterfaceC6078j0 {

    /* renamed from: a */
    public final int f31787a;

    /* renamed from: b */
    public final int[] f31788b;

    /* renamed from: c */
    public final long[] f31789c;

    /* renamed from: d */
    public final long[] f31790d;

    /* renamed from: e */
    public final long[] f31791e;

    /* renamed from: f */
    public final long f31792f;

    public C6071g(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.f31788b = iArr;
        this.f31789c = jArr;
        this.f31790d = jArr2;
        this.f31791e = jArr3;
        int length = iArr.length;
        this.f31787a = length;
        if (length > 0) {
            this.f31792f = jArr2[length - 1] + jArr3[length - 1];
        } else {
            this.f31792f = 0L;
        }
    }

    /* renamed from: a */
    public int m26958a(long j14) {
        return C4197k0.m19257h(this.f31791e, j14, true, true);
    }

    @Override // p037b6.InterfaceC6078j0
    /* renamed from: c */
    public InterfaceC6078j0.a mo26900c(long j14) {
        int iM26958a = m26958a(j14);
        C6080k0 c6080k0 = new C6080k0(this.f31791e[iM26958a], this.f31789c[iM26958a]);
        if (c6080k0.f31827a >= j14 || iM26958a == this.f31787a - 1) {
            return new InterfaceC6078j0.a(c6080k0);
        }
        int i14 = iM26958a + 1;
        return new InterfaceC6078j0.a(c6080k0, new C6080k0(this.f31791e[i14], this.f31789c[i14]));
    }

    @Override // p037b6.InterfaceC6078j0
    /* renamed from: f */
    public boolean mo26901f() {
        return true;
    }

    @Override // p037b6.InterfaceC6078j0
    /* renamed from: j */
    public long mo21257j() {
        return this.f31792f;
    }

    public String toString() {
        return "ChunkIndex(length=" + this.f31787a + ", sizes=" + Arrays.toString(this.f31788b) + ", offsets=" + Arrays.toString(this.f31789c) + ", timeUs=" + Arrays.toString(this.f31791e) + ", durationsUs=" + Arrays.toString(this.f31790d) + ")";
    }
}
