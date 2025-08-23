package p037b6;

import androidx.media3.common.util.C4176a;
import com.expedia.bookings.data.SuggestionResultType;

/* compiled from: VorbisBitArray.java */
/* renamed from: b6.p0 */
/* loaded from: classes12.dex */
public final class C6090p0 {

    /* renamed from: a */
    public final byte[] f31890a;

    /* renamed from: b */
    public final int f31891b;

    /* renamed from: c */
    public int f31892c;

    /* renamed from: d */
    public int f31893d;

    public C6090p0(byte[] bArr) {
        this.f31890a = bArr;
        this.f31891b = bArr.length;
    }

    /* renamed from: a */
    public final void m27031a() {
        int i14;
        int i15 = this.f31892c;
        C4176a.m19076g(i15 >= 0 && (i15 < (i14 = this.f31891b) || (i15 == i14 && this.f31893d == 0)));
    }

    /* renamed from: b */
    public int m27032b() {
        return (this.f31892c * 8) + this.f31893d;
    }

    /* renamed from: c */
    public boolean m27033c() {
        boolean z14 = (((this.f31890a[this.f31892c] & 255) >> this.f31893d) & 1) == 1;
        m27035e(1);
        return z14;
    }

    /* renamed from: d */
    public int m27034d(int i14) {
        int i15 = this.f31892c;
        int iMin = Math.min(i14, 8 - this.f31893d);
        int i16 = i15 + 1;
        int i17 = ((this.f31890a[i15] & 255) >> this.f31893d) & (SuggestionResultType.REGION >> (8 - iMin));
        while (iMin < i14) {
            i17 |= (this.f31890a[i16] & 255) << iMin;
            iMin += 8;
            i16++;
        }
        int i18 = i17 & ((-1) >>> (32 - i14));
        m27035e(i14);
        return i18;
    }

    /* renamed from: e */
    public void m27035e(int i14) {
        int i15 = i14 / 8;
        int i16 = this.f31892c + i15;
        this.f31892c = i16;
        int i17 = this.f31893d + (i14 - (i15 * 8));
        this.f31893d = i17;
        if (i17 > 7) {
            this.f31892c = i16 + 1;
            this.f31893d = i17 - 8;
        }
        m27031a();
    }
}
