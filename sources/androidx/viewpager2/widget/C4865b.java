package androidx.viewpager2.widget;

import androidx.annotation.NonNull;
import androidx.viewpager2.widget.ViewPager2;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;

/* compiled from: CompositeOnPageChangeCallback.java */
/* renamed from: androidx.viewpager2.widget.b */
/* loaded from: classes12.dex */
public final class C4865b extends ViewPager2.AbstractC4859i {

    /* renamed from: a */
    @NonNull
    public final List<ViewPager2.AbstractC4859i> f26720a;

    public C4865b(int i14) {
        this.f26720a = new ArrayList(i14);
    }

    /* renamed from: a */
    public void m23233a(ViewPager2.AbstractC4859i abstractC4859i) {
        this.f26720a.add(abstractC4859i);
    }

    /* renamed from: b */
    public void m23234b(ViewPager2.AbstractC4859i abstractC4859i) {
        this.f26720a.remove(abstractC4859i);
    }

    /* renamed from: c */
    public final void m23235c(ConcurrentModificationException concurrentModificationException) {
        throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", concurrentModificationException);
    }

    @Override // androidx.viewpager2.widget.ViewPager2.AbstractC4859i
    public void onPageScrollStateChanged(int i14) {
        try {
            Iterator<ViewPager2.AbstractC4859i> it = this.f26720a.iterator();
            while (it.hasNext()) {
                it.next().onPageScrollStateChanged(i14);
            }
        } catch (ConcurrentModificationException e14) {
            m23235c(e14);
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.AbstractC4859i
    public void onPageScrolled(int i14, float f14, int i15) {
        try {
            Iterator<ViewPager2.AbstractC4859i> it = this.f26720a.iterator();
            while (it.hasNext()) {
                it.next().onPageScrolled(i14, f14, i15);
            }
        } catch (ConcurrentModificationException e14) {
            m23235c(e14);
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.AbstractC4859i
    public void onPageSelected(int i14) {
        try {
            Iterator<ViewPager2.AbstractC4859i> it = this.f26720a.iterator();
            while (it.hasNext()) {
                it.next().onPageSelected(i14);
            }
        } catch (ConcurrentModificationException e14) {
            m23235c(e14);
        }
    }
}
