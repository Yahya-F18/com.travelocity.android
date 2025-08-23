package bm3;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.NonNull;
import com.google.android.material.tabs.C19048a;
import com.google.android.material.tabs.TabLayout;
import hl3.C32369a;

/* compiled from: FadeTabIndicatorInterpolator.java */
/* renamed from: bm3.b */
/* loaded from: classes10.dex */
public class C6740b extends C19048a {
    @Override // com.google.android.material.tabs.C19048a
    /* renamed from: d */
    public void mo29142d(TabLayout tabLayout, View view, View view2, float f14, @NonNull Drawable drawable) {
        if (f14 >= 0.5f) {
            view = view2;
        }
        RectF rectFM51711a = C19048a.m51711a(tabLayout, view);
        float fM95829b = f14 < 0.5f ? C32369a.m95829b(1.0f, 0.0f, 0.0f, 0.5f, f14) : C32369a.m95829b(0.0f, 1.0f, 0.5f, 1.0f, f14);
        drawable.setBounds((int) rectFM51711a.left, drawable.getBounds().top, (int) rectFM51711a.right, drawable.getBounds().bottom);
        drawable.setAlpha((int) (fM95829b * 255.0f));
    }
}
