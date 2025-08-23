package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: SnapHelper.java */
/* renamed from: androidx.recyclerview.widget.v */
/* loaded from: classes12.dex */
public abstract class AbstractC4716v extends RecyclerView.AbstractC4681s {

    /* renamed from: a */
    public RecyclerView f26029a;

    /* renamed from: b */
    public Scroller f26030b;

    /* renamed from: c */
    public final RecyclerView.AbstractC4683u f26031c = new a();

    /* compiled from: SnapHelper.java */
    /* renamed from: androidx.recyclerview.widget.v$a */
    public class a extends RecyclerView.AbstractC4683u {

        /* renamed from: c */
        public boolean f26032c = false;

        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4683u
        public void onScrollStateChanged(RecyclerView recyclerView, int i14) {
            super.onScrollStateChanged(recyclerView, i14);
            if (i14 == 0 && this.f26032c) {
                this.f26032c = false;
                AbstractC4716v.this.m22611j();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4683u
        public void onScrolled(RecyclerView recyclerView, int i14, int i15) {
            if (i14 == 0 && i15 == 0) {
                return;
            }
            this.f26032c = true;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4681s
    /* renamed from: a */
    public boolean mo22265a(int i14, int i15) {
        RecyclerView.AbstractC4678p layoutManager = this.f26029a.getLayoutManager();
        if (layoutManager == null || this.f26029a.getAdapter() == null) {
            return false;
        }
        int minFlingVelocity = this.f26029a.getMinFlingVelocity();
        return (Math.abs(i15) > minFlingVelocity || Math.abs(i14) > minFlingVelocity) && m22610i(layoutManager, i14, i15);
    }

    /* renamed from: b */
    public void m22607b(RecyclerView recyclerView) throws IllegalStateException {
        RecyclerView recyclerView2 = this.f26029a;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            m22608e();
        }
        this.f26029a = recyclerView;
        if (recyclerView != null) {
            m22609h();
            this.f26030b = new Scroller(this.f26029a.getContext(), new DecelerateInterpolator());
            m22611j();
        }
    }

    /* renamed from: c */
    public abstract int[] mo22589c(@NonNull RecyclerView.AbstractC4678p abstractC4678p, @NonNull View view);

    /* renamed from: d */
    public abstract RecyclerView.AbstractC4688z mo22590d(@NonNull RecyclerView.AbstractC4678p abstractC4678p);

    /* renamed from: e */
    public final void m22608e() {
        this.f26029a.removeOnScrollListener(this.f26031c);
        this.f26029a.setOnFlingListener(null);
    }

    @SuppressLint({"UnknownNullness"})
    /* renamed from: f */
    public abstract View mo22591f(RecyclerView.AbstractC4678p abstractC4678p);

    @SuppressLint({"UnknownNullness"})
    /* renamed from: g */
    public abstract int mo22592g(RecyclerView.AbstractC4678p abstractC4678p, int i14, int i15);

    /* renamed from: h */
    public final void m22609h() throws IllegalStateException {
        if (this.f26029a.getOnFlingListener() != null) {
            throw new IllegalStateException("An instance of OnFlingListener already set.");
        }
        this.f26029a.addOnScrollListener(this.f26031c);
        this.f26029a.setOnFlingListener(this);
    }

    /* renamed from: i */
    public final boolean m22610i(@NonNull RecyclerView.AbstractC4678p abstractC4678p, int i14, int i15) {
        RecyclerView.AbstractC4688z abstractC4688zMo22590d;
        int iMo22592g;
        if (!(abstractC4678p instanceof RecyclerView.AbstractC4688z.b) || (abstractC4688zMo22590d = mo22590d(abstractC4678p)) == null || (iMo22592g = mo22592g(abstractC4678p, i14, i15)) == -1) {
            return false;
        }
        abstractC4688zMo22590d.setTargetPosition(iMo22592g);
        abstractC4678p.startSmoothScroll(abstractC4688zMo22590d);
        return true;
    }

    /* renamed from: j */
    public void m22611j() {
        RecyclerView.AbstractC4678p layoutManager;
        View viewMo22591f;
        RecyclerView recyclerView = this.f26029a;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null || (viewMo22591f = mo22591f(layoutManager)) == null) {
            return;
        }
        int[] iArrMo22589c = mo22589c(layoutManager, viewMo22591f);
        int i14 = iArrMo22589c[0];
        if (i14 == 0 && iArrMo22589c[1] == 0) {
            return;
        }
        this.f26029a.smoothScrollBy(i14, iArrMo22589c[1]);
    }
}
