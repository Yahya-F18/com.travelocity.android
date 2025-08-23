package com.airbnb.lottie;

import androidx.collection.C1740b;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p315ia.C33942f;
import p397l3.C42822e;

/* compiled from: PerformanceTracker.java */
/* renamed from: com.airbnb.lottie.p0 */
/* loaded from: classes12.dex */
public class C8636p0 {

    /* renamed from: a */
    public boolean f43723a = false;

    /* renamed from: b */
    public final Set<b> f43724b = new C1740b();

    /* renamed from: c */
    public final Map<String, C33942f> f43725c = new HashMap();

    /* renamed from: d */
    public final Comparator<C42822e<String, Float>> f43726d = new a();

    /* compiled from: PerformanceTracker.java */
    /* renamed from: com.airbnb.lottie.p0$a */
    public class a implements Comparator<C42822e<String, Float>> {
        public a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(C42822e<String, Float> c42822e, C42822e<String, Float> c42822e2) {
            float fFloatValue = c42822e.f170660b.floatValue();
            float fFloatValue2 = c42822e2.f170660b.floatValue();
            if (fFloatValue2 > fFloatValue) {
                return 1;
            }
            return fFloatValue > fFloatValue2 ? -1 : 0;
        }
    }

    /* compiled from: PerformanceTracker.java */
    /* renamed from: com.airbnb.lottie.p0$b */
    public interface b {
        /* renamed from: a */
        void m34889a(float f14);
    }

    /* renamed from: a */
    public void m34886a(String str, float f14) {
        if (this.f43723a) {
            C33942f c33942f = this.f43725c.get(str);
            if (c33942f == null) {
                c33942f = new C33942f();
                this.f43725c.put(str, c33942f);
            }
            c33942f.m100992a(f14);
            if (str.equals("__container")) {
                Iterator<b> it = this.f43724b.iterator();
                while (it.hasNext()) {
                    it.next().m34889a(f14);
                }
            }
        }
    }

    /* renamed from: b */
    public void m34887b(boolean z14) {
        this.f43723a = z14;
    }
}
