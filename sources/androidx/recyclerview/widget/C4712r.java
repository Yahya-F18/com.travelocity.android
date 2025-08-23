package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: PagerSnapHelper.java */
/* renamed from: androidx.recyclerview.widget.r */
/* loaded from: classes12.dex */
public class C4712r extends AbstractC4716v {

    /* renamed from: d */
    public AbstractC4711q f26022d;

    /* renamed from: e */
    public AbstractC4711q f26023e;

    /* compiled from: PagerSnapHelper.java */
    /* renamed from: androidx.recyclerview.widget.r$a */
    public class a extends C4707m {
        public a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.C4707m
        public float calculateSpeedPerPixel(@NonNull DisplayMetrics displayMetrics) {
            return 100.0f / displayMetrics.densityDpi;
        }

        @Override // androidx.recyclerview.widget.C4707m
        public int calculateTimeForScrolling(int i14) {
            return Math.min(100, super.calculateTimeForScrolling(i14));
        }

        @Override // androidx.recyclerview.widget.C4707m, androidx.recyclerview.widget.RecyclerView.AbstractC4688z
        public void onTargetFound(@NonNull View view, @NonNull RecyclerView.C4659a0 c4659a0, @NonNull RecyclerView.AbstractC4688z.a aVar) {
            C4712r c4712r = C4712r.this;
            int[] iArrMo22589c = c4712r.mo22589c(c4712r.f26029a.getLayoutManager(), view);
            int i14 = iArrMo22589c[0];
            int i15 = iArrMo22589c[1];
            int iCalculateTimeForDeceleration = calculateTimeForDeceleration(Math.max(Math.abs(i14), Math.abs(i15)));
            if (iCalculateTimeForDeceleration > 0) {
                aVar.m22330d(i14, i15, iCalculateTimeForDeceleration, this.mDecelerateInterpolator);
            }
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC4716v
    /* renamed from: c */
    public int[] mo22589c(@NonNull RecyclerView.AbstractC4678p abstractC4678p, @NonNull View view) {
        int[] iArr = new int[2];
        if (abstractC4678p.canScrollHorizontally()) {
            iArr[0] = m22593k(view, m22595m(abstractC4678p));
        } else {
            iArr[0] = 0;
        }
        if (abstractC4678p.canScrollVertically()) {
            iArr[1] = m22593k(view, m22597o(abstractC4678p));
            return iArr;
        }
        iArr[1] = 0;
        return iArr;
    }

    @Override // androidx.recyclerview.widget.AbstractC4716v
    /* renamed from: d */
    public RecyclerView.AbstractC4688z mo22590d(@NonNull RecyclerView.AbstractC4678p abstractC4678p) {
        if (abstractC4678p instanceof RecyclerView.AbstractC4688z.b) {
            return new a(this.f26029a.getContext());
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.AbstractC4716v
    @SuppressLint({"UnknownNullness"})
    /* renamed from: f */
    public View mo22591f(RecyclerView.AbstractC4678p abstractC4678p) {
        if (abstractC4678p.canScrollVertically()) {
            return m22594l(abstractC4678p, m22597o(abstractC4678p));
        }
        if (abstractC4678p.canScrollHorizontally()) {
            return m22594l(abstractC4678p, m22595m(abstractC4678p));
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.AbstractC4716v
    @SuppressLint({"UnknownNullness"})
    /* renamed from: g */
    public int mo22592g(RecyclerView.AbstractC4678p abstractC4678p, int i14, int i15) {
        AbstractC4711q abstractC4711qM22596n;
        int itemCount = abstractC4678p.getItemCount();
        if (itemCount == 0 || (abstractC4711qM22596n = m22596n(abstractC4678p)) == null) {
            return -1;
        }
        int childCount = abstractC4678p.getChildCount();
        View view = null;
        int i16 = Integer.MAX_VALUE;
        int i17 = Integer.MIN_VALUE;
        View view2 = null;
        for (int i18 = 0; i18 < childCount; i18++) {
            View childAt = abstractC4678p.getChildAt(i18);
            if (childAt != null) {
                int iM22593k = m22593k(childAt, abstractC4711qM22596n);
                if (iM22593k <= 0 && iM22593k > i17) {
                    view2 = childAt;
                    i17 = iM22593k;
                }
                if (iM22593k >= 0 && iM22593k < i16) {
                    view = childAt;
                    i16 = iM22593k;
                }
            }
        }
        boolean zM22598p = m22598p(abstractC4678p, i14, i15);
        if (zM22598p && view != null) {
            return abstractC4678p.getPosition(view);
        }
        if (!zM22598p && view2 != null) {
            return abstractC4678p.getPosition(view2);
        }
        if (zM22598p) {
            view = view2;
        }
        if (view == null) {
            return -1;
        }
        int position = abstractC4678p.getPosition(view) + (m22599q(abstractC4678p) == zM22598p ? -1 : 1);
        if (position < 0 || position >= itemCount) {
            return -1;
        }
        return position;
    }

    /* renamed from: k */
    public final int m22593k(@NonNull View view, AbstractC4711q abstractC4711q) {
        return (abstractC4711q.mo22576g(view) + (abstractC4711q.mo22574e(view) / 2)) - (abstractC4711q.mo22582m() + (abstractC4711q.mo22583n() / 2));
    }

    /* renamed from: l */
    public final View m22594l(RecyclerView.AbstractC4678p abstractC4678p, AbstractC4711q abstractC4711q) {
        int childCount = abstractC4678p.getChildCount();
        View view = null;
        if (childCount == 0) {
            return null;
        }
        int iMo22582m = abstractC4711q.mo22582m() + (abstractC4711q.mo22583n() / 2);
        int i14 = Integer.MAX_VALUE;
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt = abstractC4678p.getChildAt(i15);
            int iAbs = Math.abs((abstractC4711q.mo22576g(childAt) + (abstractC4711q.mo22574e(childAt) / 2)) - iMo22582m);
            if (iAbs < i14) {
                view = childAt;
                i14 = iAbs;
            }
        }
        return view;
    }

    @NonNull
    /* renamed from: m */
    public final AbstractC4711q m22595m(@NonNull RecyclerView.AbstractC4678p abstractC4678p) {
        AbstractC4711q abstractC4711q = this.f26023e;
        if (abstractC4711q == null || abstractC4711q.f26019a != abstractC4678p) {
            this.f26023e = AbstractC4711q.m22570a(abstractC4678p);
        }
        return this.f26023e;
    }

    /* renamed from: n */
    public final AbstractC4711q m22596n(RecyclerView.AbstractC4678p abstractC4678p) {
        if (abstractC4678p.canScrollVertically()) {
            return m22597o(abstractC4678p);
        }
        if (abstractC4678p.canScrollHorizontally()) {
            return m22595m(abstractC4678p);
        }
        return null;
    }

    @NonNull
    /* renamed from: o */
    public final AbstractC4711q m22597o(@NonNull RecyclerView.AbstractC4678p abstractC4678p) {
        AbstractC4711q abstractC4711q = this.f26022d;
        if (abstractC4711q == null || abstractC4711q.f26019a != abstractC4678p) {
            this.f26022d = AbstractC4711q.m22572c(abstractC4678p);
        }
        return this.f26022d;
    }

    /* renamed from: p */
    public final boolean m22598p(RecyclerView.AbstractC4678p abstractC4678p, int i14, int i15) {
        return abstractC4678p.canScrollHorizontally() ? i14 > 0 : i15 > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: q */
    public final boolean m22599q(RecyclerView.AbstractC4678p abstractC4678p) {
        PointF pointFComputeScrollVectorForPosition;
        int itemCount = abstractC4678p.getItemCount();
        if (!(abstractC4678p instanceof RecyclerView.AbstractC4688z.b) || (pointFComputeScrollVectorForPosition = ((RecyclerView.AbstractC4688z.b) abstractC4678p).computeScrollVectorForPosition(itemCount - 1)) == null) {
            return false;
        }
        return pointFComputeScrollVectorForPosition.x < 0.0f || pointFComputeScrollVectorForPosition.y < 0.0f;
    }
}
