package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;

/* compiled from: BatchingListUpdateCallback.java */
/* renamed from: androidx.recyclerview.widget.e */
/* loaded from: classes12.dex */
public class C4699e implements InterfaceC4709o {

    /* renamed from: a */
    public final InterfaceC4709o f25881a;

    /* renamed from: b */
    public int f25882b = 0;

    /* renamed from: c */
    public int f25883c = -1;

    /* renamed from: d */
    public int f25884d = -1;

    /* renamed from: e */
    public Object f25885e = null;

    public C4699e(@NonNull InterfaceC4709o interfaceC4709o) {
        this.f25881a = interfaceC4709o;
    }

    @Override // androidx.recyclerview.widget.InterfaceC4709o
    /* renamed from: a */
    public void mo22457a(int i14, int i15) {
        int i16;
        if (this.f25882b == 1 && i14 >= (i16 = this.f25883c)) {
            int i17 = this.f25884d;
            if (i14 <= i16 + i17) {
                this.f25884d = i17 + i15;
                this.f25883c = Math.min(i14, i16);
                return;
            }
        }
        m22473e();
        this.f25883c = i14;
        this.f25884d = i15;
        this.f25882b = 1;
    }

    @Override // androidx.recyclerview.widget.InterfaceC4709o
    /* renamed from: b */
    public void mo22458b(int i14, int i15) {
        int i16;
        if (this.f25882b == 2 && (i16 = this.f25883c) >= i14 && i16 <= i14 + i15) {
            this.f25884d += i15;
            this.f25883c = i14;
        } else {
            m22473e();
            this.f25883c = i14;
            this.f25884d = i15;
            this.f25882b = 2;
        }
    }

    @Override // androidx.recyclerview.widget.InterfaceC4709o
    @SuppressLint({"UnknownNullness"})
    /* renamed from: c */
    public void mo22459c(int i14, int i15, Object obj) {
        int i16;
        if (this.f25882b == 3) {
            int i17 = this.f25883c;
            int i18 = this.f25884d;
            if (i14 <= i17 + i18 && (i16 = i14 + i15) >= i17 && this.f25885e == obj) {
                this.f25883c = Math.min(i14, i17);
                this.f25884d = Math.max(i18 + i17, i16) - this.f25883c;
                return;
            }
        }
        m22473e();
        this.f25883c = i14;
        this.f25884d = i15;
        this.f25885e = obj;
        this.f25882b = 3;
    }

    @Override // androidx.recyclerview.widget.InterfaceC4709o
    /* renamed from: d */
    public void mo22460d(int i14, int i15) {
        m22473e();
        this.f25881a.mo22460d(i14, i15);
    }

    /* renamed from: e */
    public void m22473e() {
        int i14 = this.f25882b;
        if (i14 == 0) {
            return;
        }
        if (i14 == 1) {
            this.f25881a.mo22457a(this.f25883c, this.f25884d);
        } else if (i14 == 2) {
            this.f25881a.mo22458b(this.f25883c, this.f25884d);
        } else if (i14 == 3) {
            this.f25881a.mo22459c(this.f25883c, this.f25884d, this.f25885e);
        }
        this.f25885e = null;
        this.f25882b = 0;
    }
}
