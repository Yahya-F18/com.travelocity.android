package bm3;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.NonNull;
import com.google.android.material.tabs.C19048a;
import com.google.android.material.tabs.TabLayout;
import hl3.C32369a;

/* compiled from: ElasticTabIndicatorInterpolator.java */
/* renamed from: bm3.a */
/* loaded from: classes10.dex */
public class C6739a extends C19048a {
    /* renamed from: e */
    public static float m29140e(float f14) {
        return (float) (1.0d - Math.cos((f14 * 3.141592653589793d) / 2.0d));
    }

    /* renamed from: f */
    public static float m29141f(float f14) {
        return (float) Math.sin((f14 * 3.141592653589793d) / 2.0d);
    }

    @Override // com.google.android.material.tabs.C19048a
    /* renamed from: d */
    public void mo29142d(TabLayout tabLayout, View view, View view2, float f14, @NonNull Drawable drawable) {
        float fM29141f;
        float fM29140e;
        RectF rectFM51711a = C19048a.m51711a(tabLayout, view);
        RectF rectFM51711a2 = C19048a.m51711a(tabLayout, view2);
        if (rectFM51711a.left < rectFM51711a2.left) {
            fM29141f = m29140e(f14);
            fM29140e = m29141f(f14);
        } else {
            fM29141f = m29141f(f14);
            fM29140e = m29140e(f14);
        }
        drawable.setBounds(C32369a.m95830c((int) rectFM51711a.left, (int) rectFM51711a2.left, fM29141f), drawable.getBounds().top, C32369a.m95830c((int) rectFM51711a.right, (int) rectFM51711a2.right, fM29140e), drawable.getBounds().bottom);
    }
}
