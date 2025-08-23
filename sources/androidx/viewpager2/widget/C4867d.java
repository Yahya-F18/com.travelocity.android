package androidx.viewpager2.widget;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.viewpager2.widget.ViewPager2;
import java.util.Locale;

/* compiled from: PageTransformerAdapter.java */
/* renamed from: androidx.viewpager2.widget.d */
/* loaded from: classes12.dex */
public final class C4867d extends ViewPager2.AbstractC4859i {

    /* renamed from: a */
    public final LinearLayoutManager f26724a;

    /* renamed from: b */
    public ViewPager2.InterfaceC4861k f26725b;

    public C4867d(LinearLayoutManager linearLayoutManager) {
        this.f26724a = linearLayoutManager;
    }

    /* renamed from: a */
    public ViewPager2.InterfaceC4861k m23237a() {
        return this.f26725b;
    }

    /* renamed from: b */
    public void m23238b(ViewPager2.InterfaceC4861k interfaceC4861k) {
        this.f26725b = interfaceC4861k;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.AbstractC4859i
    public void onPageScrolled(int i14, float f14, int i15) {
        if (this.f26725b == null) {
            return;
        }
        float f15 = -f14;
        for (int i16 = 0; i16 < this.f26724a.getChildCount(); i16++) {
            View childAt = this.f26724a.getChildAt(i16);
            if (childAt == null) {
                throw new IllegalStateException(String.format(Locale.US, "LayoutManager returned a null child at pos %d/%d while transforming pages", Integer.valueOf(i16), Integer.valueOf(this.f26724a.getChildCount())));
            }
            this.f26725b.transformPage(childAt, (this.f26724a.getPosition(childAt) - i14) + f15);
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.AbstractC4859i
    public void onPageScrollStateChanged(int i14) {
    }

    @Override // androidx.viewpager2.widget.ViewPager2.AbstractC4859i
    public void onPageSelected(int i14) {
    }
}
