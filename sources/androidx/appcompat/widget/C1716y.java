package androidx.appcompat.widget;

/* compiled from: RtlSpacingHelper.java */
/* renamed from: androidx.appcompat.widget.y */
/* loaded from: classes.dex */
public class C1716y {

    /* renamed from: a */
    public int f8438a = 0;

    /* renamed from: b */
    public int f8439b = 0;

    /* renamed from: c */
    public int f8440c = Integer.MIN_VALUE;

    /* renamed from: d */
    public int f8441d = Integer.MIN_VALUE;

    /* renamed from: e */
    public int f8442e = 0;

    /* renamed from: f */
    public int f8443f = 0;

    /* renamed from: g */
    public boolean f8444g = false;

    /* renamed from: h */
    public boolean f8445h = false;

    /* renamed from: a */
    public int m5901a() {
        return this.f8444g ? this.f8438a : this.f8439b;
    }

    /* renamed from: b */
    public int m5902b() {
        return this.f8438a;
    }

    /* renamed from: c */
    public int m5903c() {
        return this.f8439b;
    }

    /* renamed from: d */
    public int m5904d() {
        return this.f8444g ? this.f8439b : this.f8438a;
    }

    /* renamed from: e */
    public void m5905e(int i14, int i15) {
        this.f8445h = false;
        if (i14 != Integer.MIN_VALUE) {
            this.f8442e = i14;
            this.f8438a = i14;
        }
        if (i15 != Integer.MIN_VALUE) {
            this.f8443f = i15;
            this.f8439b = i15;
        }
    }

    /* renamed from: f */
    public void m5906f(boolean z14) {
        if (z14 == this.f8444g) {
            return;
        }
        this.f8444g = z14;
        if (!this.f8445h) {
            this.f8438a = this.f8442e;
            this.f8439b = this.f8443f;
            return;
        }
        if (z14) {
            int i14 = this.f8441d;
            if (i14 == Integer.MIN_VALUE) {
                i14 = this.f8442e;
            }
            this.f8438a = i14;
            int i15 = this.f8440c;
            if (i15 == Integer.MIN_VALUE) {
                i15 = this.f8443f;
            }
            this.f8439b = i15;
            return;
        }
        int i16 = this.f8440c;
        if (i16 == Integer.MIN_VALUE) {
            i16 = this.f8442e;
        }
        this.f8438a = i16;
        int i17 = this.f8441d;
        if (i17 == Integer.MIN_VALUE) {
            i17 = this.f8443f;
        }
        this.f8439b = i17;
    }

    /* renamed from: g */
    public void m5907g(int i14, int i15) {
        this.f8440c = i14;
        this.f8441d = i15;
        this.f8445h = true;
        if (this.f8444g) {
            if (i15 != Integer.MIN_VALUE) {
                this.f8438a = i15;
            }
            if (i14 != Integer.MIN_VALUE) {
                this.f8439b = i14;
                return;
            }
            return;
        }
        if (i14 != Integer.MIN_VALUE) {
            this.f8438a = i14;
        }
        if (i15 != Integer.MIN_VALUE) {
            this.f8439b = i15;
        }
    }
}
