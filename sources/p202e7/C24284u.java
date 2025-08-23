package p202e7;

import androidx.media3.common.util.C4176a;
import java.util.Arrays;

/* compiled from: NalUnitTargetBuffer.java */
/* renamed from: e7.u */
/* loaded from: classes12.dex */
public final class C24284u {

    /* renamed from: a */
    public final int f86123a;

    /* renamed from: b */
    public boolean f86124b;

    /* renamed from: c */
    public boolean f86125c;

    /* renamed from: d */
    public byte[] f86126d;

    /* renamed from: e */
    public int f86127e;

    public C24284u(int i14, int i15) {
        this.f86123a = i14;
        byte[] bArr = new byte[i15 + 3];
        this.f86126d = bArr;
        bArr[2] = 1;
    }

    /* renamed from: a */
    public void m71679a(byte[] bArr, int i14, int i15) {
        if (this.f86124b) {
            int i16 = i15 - i14;
            byte[] bArr2 = this.f86126d;
            int length = bArr2.length;
            int i17 = this.f86127e;
            if (length < i17 + i16) {
                this.f86126d = Arrays.copyOf(bArr2, (i17 + i16) * 2);
            }
            System.arraycopy(bArr, i14, this.f86126d, this.f86127e, i16);
            this.f86127e += i16;
        }
    }

    /* renamed from: b */
    public boolean m71680b(int i14) {
        if (!this.f86124b) {
            return false;
        }
        this.f86127e -= i14;
        this.f86124b = false;
        this.f86125c = true;
        return true;
    }

    /* renamed from: c */
    public boolean m71681c() {
        return this.f86125c;
    }

    /* renamed from: d */
    public void m71682d() {
        this.f86124b = false;
        this.f86125c = false;
    }

    /* renamed from: e */
    public void m71683e(int i14) {
        C4176a.m19076g(!this.f86124b);
        boolean z14 = i14 == this.f86123a;
        this.f86124b = z14;
        if (z14) {
            this.f86127e = 3;
            this.f86125c = false;
        }
    }
}
