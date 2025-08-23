package p037b6;

import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import p037b6.InterfaceC6078j0;

/* compiled from: IndexSeekMap.java */
/* renamed from: b6.f0 */
/* loaded from: classes12.dex */
public final class C6070f0 implements InterfaceC6078j0 {

    /* renamed from: a */
    public final long[] f31783a;

    /* renamed from: b */
    public final long[] f31784b;

    /* renamed from: c */
    public final long f31785c;

    /* renamed from: d */
    public final boolean f31786d;

    public C6070f0(long[] jArr, long[] jArr2, long j14) {
        C4176a.m19070a(jArr.length == jArr2.length);
        int length = jArr2.length;
        boolean z14 = length > 0;
        this.f31786d = z14;
        if (!z14 || jArr2[0] <= 0) {
            this.f31783a = jArr;
            this.f31784b = jArr2;
        } else {
            int i14 = length + 1;
            long[] jArr3 = new long[i14];
            this.f31783a = jArr3;
            long[] jArr4 = new long[i14];
            this.f31784b = jArr4;
            System.arraycopy(jArr, 0, jArr3, 1, length);
            System.arraycopy(jArr2, 0, jArr4, 1, length);
        }
        this.f31785c = j14;
    }

    @Override // p037b6.InterfaceC6078j0
    /* renamed from: c */
    public InterfaceC6078j0.a mo26900c(long j14) {
        if (!this.f31786d) {
            return new InterfaceC6078j0.a(C6080k0.f31826c);
        }
        int iM19257h = C4197k0.m19257h(this.f31784b, j14, true, true);
        C6080k0 c6080k0 = new C6080k0(this.f31784b[iM19257h], this.f31783a[iM19257h]);
        if (c6080k0.f31827a == j14 || iM19257h == this.f31784b.length - 1) {
            return new InterfaceC6078j0.a(c6080k0);
        }
        int i14 = iM19257h + 1;
        return new InterfaceC6078j0.a(c6080k0, new C6080k0(this.f31784b[i14], this.f31783a[i14]));
    }

    @Override // p037b6.InterfaceC6078j0
    /* renamed from: f */
    public boolean mo26901f() {
        return this.f31786d;
    }

    @Override // p037b6.InterfaceC6078j0
    /* renamed from: j */
    public long mo21257j() {
        return this.f31785c;
    }
}
