package com.google.android.material.tabs;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.NonNull;
import com.google.android.material.internal.C18977o;
import com.google.android.material.tabs.TabLayout;
import hl3.C32369a;

/* compiled from: TabIndicatorInterpolator.java */
/* renamed from: com.google.android.material.tabs.a */
/* loaded from: classes10.dex */
public class C19048a {
    /* renamed from: a */
    public static RectF m51711a(TabLayout tabLayout, View view) {
        return view == null ? new RectF() : (tabLayout.m51614E() || !(view instanceof TabLayout.TabView)) ? new RectF(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()) : m51712b((TabLayout.TabView) view, 24);
    }

    /* renamed from: b */
    public static RectF m51712b(@NonNull TabLayout.TabView tabView, int i14) {
        int contentWidth = tabView.getContentWidth();
        int contentHeight = tabView.getContentHeight();
        int iM51119c = (int) C18977o.m51119c(tabView.getContext(), i14);
        if (contentWidth < iM51119c) {
            contentWidth = iM51119c;
        }
        int left = (tabView.getLeft() + tabView.getRight()) / 2;
        int top = (tabView.getTop() + tabView.getBottom()) / 2;
        int i15 = contentWidth / 2;
        return new RectF(left - i15, top - (contentHeight / 2), i15 + left, top + (left / 2));
    }

    /* renamed from: c */
    public void m51713c(TabLayout tabLayout, View view, @NonNull Drawable drawable) {
        RectF rectFM51711a = m51711a(tabLayout, view);
        drawable.setBounds((int) rectFM51711a.left, drawable.getBounds().top, (int) rectFM51711a.right, drawable.getBounds().bottom);
    }

    /* renamed from: d */
    public void mo29142d(TabLayout tabLayout, View view, View view2, float f14, @NonNull Drawable drawable) {
        RectF rectFM51711a = m51711a(tabLayout, view);
        RectF rectFM51711a2 = m51711a(tabLayout, view2);
        drawable.setBounds(C32369a.m95830c((int) rectFM51711a.left, (int) rectFM51711a2.left, f14), drawable.getBounds().top, C32369a.m95830c((int) rectFM51711a.right, (int) rectFM51711a2.right, f14), drawable.getBounds().bottom);
    }
}
