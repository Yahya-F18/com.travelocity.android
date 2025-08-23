package com.google.android.material.carousel;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.C18818R;
import com.google.android.material.carousel.C18890a;
import ll3.AbstractC44343b;
import ll3.InterfaceC44342a;
import p259g3.C28834a;

/* compiled from: MultiBrowseCarouselStrategy.java */
/* renamed from: com.google.android.material.carousel.c */
/* loaded from: classes10.dex */
public final class C18892c extends AbstractC44343b {

    /* renamed from: b */
    public static final int[] f61787b = {1};

    /* renamed from: c */
    public static final int[] f61788c = {1, 0};

    /* renamed from: d */
    public static final int[] f61789d = {0};

    /* renamed from: a */
    public final boolean f61790a;

    /* compiled from: MultiBrowseCarouselStrategy.java */
    /* renamed from: com.google.android.material.carousel.c$a */
    public static final class a {

        /* renamed from: a */
        public final int f61791a;

        /* renamed from: b */
        public float f61792b;

        /* renamed from: c */
        public final int f61793c;

        /* renamed from: d */
        public final int f61794d;

        /* renamed from: e */
        public float f61795e;

        /* renamed from: f */
        public float f61796f;

        /* renamed from: g */
        public final int f61797g;

        /* renamed from: h */
        public final float f61798h;

        public a(int i14, float f14, float f15, float f16, int i15, float f17, int i16, float f18, int i17, float f19) {
            this.f61791a = i14;
            this.f61792b = C28834a.m85882a(f14, f15, f16);
            this.f61793c = i15;
            this.f61795e = f17;
            this.f61794d = i16;
            this.f61796f = f18;
            this.f61797g = i17;
            m50410c(f19, f15, f16, f18);
            this.f61798h = m50409b(f18);
        }

        /* renamed from: a */
        public final float m50408a(float f14, int i14, float f15, int i15, int i16) {
            if (i14 <= 0) {
                f15 = 0.0f;
            }
            float f16 = i14;
            float f17 = i15 / 2.0f;
            return (f14 - ((f16 + f17) * f15)) / (i16 + f17);
        }

        /* renamed from: b */
        public final float m50409b(float f14) {
            if (m50412e()) {
                return Math.abs(f14 - this.f61796f) * this.f61791a;
            }
            return Float.MAX_VALUE;
        }

        /* renamed from: c */
        public final void m50410c(float f14, float f15, float f16, float f17) {
            float fM50411d = f14 - m50411d();
            int i14 = this.f61793c;
            if (i14 > 0 && fM50411d > 0.0f) {
                float f18 = this.f61792b;
                this.f61792b = f18 + Math.min(fM50411d / i14, f16 - f18);
            } else if (i14 > 0 && fM50411d < 0.0f) {
                float f19 = this.f61792b;
                this.f61792b = f19 + Math.max(fM50411d / i14, f15 - f19);
            }
            float fM50408a = m50408a(f14, this.f61793c, this.f61792b, this.f61794d, this.f61797g);
            this.f61796f = fM50408a;
            float f24 = (this.f61792b + fM50408a) / 2.0f;
            this.f61795e = f24;
            int i15 = this.f61794d;
            if (i15 <= 0 || fM50408a == f17) {
                return;
            }
            float f25 = (f17 - fM50408a) * this.f61797g;
            float fMin = Math.min(Math.abs(f25), f24 * 0.1f * i15);
            if (f25 > 0.0f) {
                this.f61795e -= fMin / this.f61794d;
                this.f61796f += fMin / this.f61797g;
            } else {
                this.f61795e += fMin / this.f61794d;
                this.f61796f -= fMin / this.f61797g;
            }
        }

        /* renamed from: d */
        public final float m50411d() {
            return (this.f61796f * this.f61797g) + (this.f61795e * this.f61794d) + (this.f61792b * this.f61793c);
        }

        /* renamed from: e */
        public final boolean m50412e() {
            int i14 = this.f61797g;
            if (i14 <= 0 || this.f61793c <= 0 || this.f61794d <= 0) {
                return i14 <= 0 || this.f61793c <= 0 || this.f61796f > this.f61792b;
            }
            float f14 = this.f61796f;
            float f15 = this.f61795e;
            return f14 > f15 && f15 > this.f61792b;
        }

        @NonNull
        public String toString() {
            return "Arrangement [priority=" + this.f61791a + ", smallCount=" + this.f61793c + ", smallSize=" + this.f61792b + ", mediumCount=" + this.f61794d + ", mediumSize=" + this.f61795e + ", largeCount=" + this.f61797g + ", largeSize=" + this.f61796f + ", cost=" + this.f61798h + "]";
        }
    }

    public C18892c() {
        this(false);
    }

    /* renamed from: c */
    public static a m50402c(float f14, float f15, float f16, float f17, int[] iArr, float f18, int[] iArr2, float f19, int[] iArr3) {
        a aVar = null;
        int i14 = 1;
        for (int i15 : iArr3) {
            int length = iArr2.length;
            int i16 = 0;
            while (i16 < length) {
                int i17 = iArr2[i16];
                int length2 = iArr.length;
                int i18 = 0;
                while (i18 < length2) {
                    int i19 = length;
                    int i24 = i16;
                    int i25 = i14;
                    int i26 = length2;
                    int i27 = i18;
                    a aVar2 = new a(i25, f15, f16, f17, iArr[i18], f18, i17, f19, i15, f14);
                    if (aVar == null || aVar2.f61798h < aVar.f61798h) {
                        if (aVar2.f61798h == 0.0f) {
                            return aVar2;
                        }
                        aVar = aVar2;
                    }
                    int i28 = i25 + 1;
                    i18 = i27 + 1;
                    i16 = i24;
                    i14 = i28;
                    length = i19;
                    length2 = i26;
                }
                i16++;
                i14 = i14;
                length = length;
            }
        }
        return aVar;
    }

    /* renamed from: g */
    public static int m50403g(int[] iArr) {
        int i14 = Integer.MIN_VALUE;
        for (int i15 : iArr) {
            if (i15 > i14) {
                i14 = i15;
            }
        }
        return i14;
    }

    @Override // ll3.AbstractC44343b
    @NonNull
    /* renamed from: b */
    public C18890a mo50404b(@NonNull InterfaceC44342a interfaceC44342a, @NonNull View view) {
        float fMo50358g = interfaceC44342a.mo50358g();
        RecyclerView.C4679q c4679q = (RecyclerView.C4679q) view.getLayoutParams();
        float f14 = ((ViewGroup.MarginLayoutParams) c4679q).leftMargin + ((ViewGroup.MarginLayoutParams) c4679q).rightMargin;
        float fM50407f = m50407f(view.getContext()) + f14;
        float fM50406e = m50406e(view.getContext()) + f14;
        float measuredWidth = view.getMeasuredWidth();
        float fMin = Math.min(measuredWidth + f14, fMo50358g);
        float fM85882a = C28834a.m85882a((measuredWidth / 3.0f) + f14, m50407f(view.getContext()) + f14, m50406e(view.getContext()) + f14);
        float f15 = (fMin + fM85882a) / 2.0f;
        int[] iArr = f61787b;
        int[] iArr2 = this.f61790a ? f61789d : f61788c;
        int iMax = (int) Math.max(1.0d, Math.floor(((fMo50358g - (m50403g(iArr2) * f15)) - (m50403g(iArr) * fM50406e)) / fMin));
        int iCeil = (int) Math.ceil(fMo50358g / fMin);
        int i14 = (iCeil - iMax) + 1;
        int[] iArr3 = new int[i14];
        for (int i15 = 0; i15 < i14; i15++) {
            iArr3[i15] = iCeil - i15;
        }
        a aVarM50402c = m50402c(fMo50358g, fM85882a, fM50407f, fM50406e, iArr, f15, iArr2, fMin, iArr3);
        float fM50405d = m50405d(view.getContext()) + f14;
        float f16 = fM50405d / 2.0f;
        float f17 = 0.0f - f16;
        float f18 = (aVarM50402c.f61796f / 2.0f) + 0.0f;
        float fMax = Math.max(0, aVarM50402c.f61797g - 1);
        float f19 = aVarM50402c.f61796f;
        float f24 = f18 + (fMax * f19);
        float f25 = (f19 / 2.0f) + f24;
        int i16 = aVarM50402c.f61794d;
        if (i16 > 0) {
            f24 = (aVarM50402c.f61795e / 2.0f) + f25;
        }
        if (i16 > 0) {
            f25 = (aVarM50402c.f61795e / 2.0f) + f24;
        }
        float f26 = aVarM50402c.f61793c > 0 ? f25 + (aVarM50402c.f61792b / 2.0f) : f24;
        float fMo50358g2 = interfaceC44342a.mo50358g() + f16;
        float fM139661a = AbstractC44343b.m139661a(fM50405d, aVarM50402c.f61796f, f14);
        float fM139661a2 = AbstractC44343b.m139661a(aVarM50402c.f61792b, aVarM50402c.f61796f, f14);
        float fM139661a3 = AbstractC44343b.m139661a(aVarM50402c.f61795e, aVarM50402c.f61796f, f14);
        C18890a.b bVarM50383d = new C18890a.b(aVarM50402c.f61796f).m50380a(f17, fM139661a, fM50405d).m50383d(f18, 0.0f, aVarM50402c.f61796f, aVarM50402c.f61797g, true);
        if (aVarM50402c.f61794d > 0) {
            bVarM50383d.m50380a(f24, fM139661a3, aVarM50402c.f61795e);
        }
        int i17 = aVarM50402c.f61793c;
        if (i17 > 0) {
            bVarM50383d.m50382c(f26, fM139661a2, aVarM50402c.f61792b, i17);
        }
        bVarM50383d.m50380a(fMo50358g2, fM139661a, fM50405d);
        return bVarM50383d.m50384e();
    }

    /* renamed from: d */
    public final float m50405d(@NonNull Context context) {
        return context.getResources().getDimension(C18818R.dimen.m3_carousel_gone_size);
    }

    /* renamed from: e */
    public final float m50406e(@NonNull Context context) {
        return context.getResources().getDimension(C18818R.dimen.m3_carousel_small_item_size_max);
    }

    /* renamed from: f */
    public final float m50407f(@NonNull Context context) {
        return context.getResources().getDimension(C18818R.dimen.m3_carousel_small_item_size_min);
    }

    public C18892c(boolean z14) {
        this.f61790a = z14;
    }
}
