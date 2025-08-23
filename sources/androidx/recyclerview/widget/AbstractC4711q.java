package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: OrientationHelper.java */
/* renamed from: androidx.recyclerview.widget.q */
/* loaded from: classes12.dex */
public abstract class AbstractC4711q {

    /* renamed from: a */
    public final RecyclerView.AbstractC4678p f26019a;

    /* renamed from: b */
    public int f26020b;

    /* renamed from: c */
    public final Rect f26021c;

    /* compiled from: OrientationHelper.java */
    /* renamed from: androidx.recyclerview.widget.q$a */
    public class a extends AbstractC4711q {
        public a(RecyclerView.AbstractC4678p abstractC4678p) {
            super(abstractC4678p, null);
        }

        @Override // androidx.recyclerview.widget.AbstractC4711q
        /* renamed from: d */
        public int mo22573d(View view) {
            return this.f26019a.getDecoratedRight(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.C4679q) view.getLayoutParams())).rightMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC4711q
        /* renamed from: e */
        public int mo22574e(View view) {
            RecyclerView.C4679q c4679q = (RecyclerView.C4679q) view.getLayoutParams();
            return this.f26019a.getDecoratedMeasuredWidth(view) + ((ViewGroup.MarginLayoutParams) c4679q).leftMargin + ((ViewGroup.MarginLayoutParams) c4679q).rightMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC4711q
        /* renamed from: f */
        public int mo22575f(View view) {
            RecyclerView.C4679q c4679q = (RecyclerView.C4679q) view.getLayoutParams();
            return this.f26019a.getDecoratedMeasuredHeight(view) + ((ViewGroup.MarginLayoutParams) c4679q).topMargin + ((ViewGroup.MarginLayoutParams) c4679q).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC4711q
        /* renamed from: g */
        public int mo22576g(View view) {
            return this.f26019a.getDecoratedLeft(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.C4679q) view.getLayoutParams())).leftMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC4711q
        /* renamed from: h */
        public int mo22577h() {
            return this.f26019a.getWidth();
        }

        @Override // androidx.recyclerview.widget.AbstractC4711q
        /* renamed from: i */
        public int mo22578i() {
            return this.f26019a.getWidth() - this.f26019a.getPaddingRight();
        }

        @Override // androidx.recyclerview.widget.AbstractC4711q
        /* renamed from: j */
        public int mo22579j() {
            return this.f26019a.getPaddingRight();
        }

        @Override // androidx.recyclerview.widget.AbstractC4711q
        /* renamed from: k */
        public int mo22580k() {
            return this.f26019a.getWidthMode();
        }

        @Override // androidx.recyclerview.widget.AbstractC4711q
        /* renamed from: l */
        public int mo22581l() {
            return this.f26019a.getHeightMode();
        }

        @Override // androidx.recyclerview.widget.AbstractC4711q
        /* renamed from: m */
        public int mo22582m() {
            return this.f26019a.getPaddingLeft();
        }

        @Override // androidx.recyclerview.widget.AbstractC4711q
        /* renamed from: n */
        public int mo22583n() {
            return (this.f26019a.getWidth() - this.f26019a.getPaddingLeft()) - this.f26019a.getPaddingRight();
        }

        @Override // androidx.recyclerview.widget.AbstractC4711q
        /* renamed from: p */
        public int mo22585p(View view) {
            this.f26019a.getTransformedBoundingBox(view, true, this.f26021c);
            return this.f26021c.right;
        }

        @Override // androidx.recyclerview.widget.AbstractC4711q
        /* renamed from: q */
        public int mo22586q(View view) {
            this.f26019a.getTransformedBoundingBox(view, true, this.f26021c);
            return this.f26021c.left;
        }

        @Override // androidx.recyclerview.widget.AbstractC4711q
        /* renamed from: r */
        public void mo22587r(int i14) {
            this.f26019a.offsetChildrenHorizontal(i14);
        }
    }

    /* compiled from: OrientationHelper.java */
    /* renamed from: androidx.recyclerview.widget.q$b */
    public class b extends AbstractC4711q {
        public b(RecyclerView.AbstractC4678p abstractC4678p) {
            super(abstractC4678p, null);
        }

        @Override // androidx.recyclerview.widget.AbstractC4711q
        /* renamed from: d */
        public int mo22573d(View view) {
            return this.f26019a.getDecoratedBottom(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.C4679q) view.getLayoutParams())).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC4711q
        /* renamed from: e */
        public int mo22574e(View view) {
            RecyclerView.C4679q c4679q = (RecyclerView.C4679q) view.getLayoutParams();
            return this.f26019a.getDecoratedMeasuredHeight(view) + ((ViewGroup.MarginLayoutParams) c4679q).topMargin + ((ViewGroup.MarginLayoutParams) c4679q).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC4711q
        /* renamed from: f */
        public int mo22575f(View view) {
            RecyclerView.C4679q c4679q = (RecyclerView.C4679q) view.getLayoutParams();
            return this.f26019a.getDecoratedMeasuredWidth(view) + ((ViewGroup.MarginLayoutParams) c4679q).leftMargin + ((ViewGroup.MarginLayoutParams) c4679q).rightMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC4711q
        /* renamed from: g */
        public int mo22576g(View view) {
            return this.f26019a.getDecoratedTop(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.C4679q) view.getLayoutParams())).topMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC4711q
        /* renamed from: h */
        public int mo22577h() {
            return this.f26019a.getHeight();
        }

        @Override // androidx.recyclerview.widget.AbstractC4711q
        /* renamed from: i */
        public int mo22578i() {
            return this.f26019a.getHeight() - this.f26019a.getPaddingBottom();
        }

        @Override // androidx.recyclerview.widget.AbstractC4711q
        /* renamed from: j */
        public int mo22579j() {
            return this.f26019a.getPaddingBottom();
        }

        @Override // androidx.recyclerview.widget.AbstractC4711q
        /* renamed from: k */
        public int mo22580k() {
            return this.f26019a.getHeightMode();
        }

        @Override // androidx.recyclerview.widget.AbstractC4711q
        /* renamed from: l */
        public int mo22581l() {
            return this.f26019a.getWidthMode();
        }

        @Override // androidx.recyclerview.widget.AbstractC4711q
        /* renamed from: m */
        public int mo22582m() {
            return this.f26019a.getPaddingTop();
        }

        @Override // androidx.recyclerview.widget.AbstractC4711q
        /* renamed from: n */
        public int mo22583n() {
            return (this.f26019a.getHeight() - this.f26019a.getPaddingTop()) - this.f26019a.getPaddingBottom();
        }

        @Override // androidx.recyclerview.widget.AbstractC4711q
        /* renamed from: p */
        public int mo22585p(View view) {
            this.f26019a.getTransformedBoundingBox(view, true, this.f26021c);
            return this.f26021c.bottom;
        }

        @Override // androidx.recyclerview.widget.AbstractC4711q
        /* renamed from: q */
        public int mo22586q(View view) {
            this.f26019a.getTransformedBoundingBox(view, true, this.f26021c);
            return this.f26021c.top;
        }

        @Override // androidx.recyclerview.widget.AbstractC4711q
        /* renamed from: r */
        public void mo22587r(int i14) {
            this.f26019a.offsetChildrenVertical(i14);
        }
    }

    public /* synthetic */ AbstractC4711q(RecyclerView.AbstractC4678p abstractC4678p, a aVar) {
        this(abstractC4678p);
    }

    /* renamed from: a */
    public static AbstractC4711q m22570a(RecyclerView.AbstractC4678p abstractC4678p) {
        return new a(abstractC4678p);
    }

    /* renamed from: b */
    public static AbstractC4711q m22571b(RecyclerView.AbstractC4678p abstractC4678p, int i14) {
        if (i14 == 0) {
            return m22570a(abstractC4678p);
        }
        if (i14 == 1) {
            return m22572c(abstractC4678p);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    /* renamed from: c */
    public static AbstractC4711q m22572c(RecyclerView.AbstractC4678p abstractC4678p) {
        return new b(abstractC4678p);
    }

    /* renamed from: d */
    public abstract int mo22573d(View view);

    /* renamed from: e */
    public abstract int mo22574e(View view);

    /* renamed from: f */
    public abstract int mo22575f(View view);

    /* renamed from: g */
    public abstract int mo22576g(View view);

    /* renamed from: h */
    public abstract int mo22577h();

    /* renamed from: i */
    public abstract int mo22578i();

    /* renamed from: j */
    public abstract int mo22579j();

    /* renamed from: k */
    public abstract int mo22580k();

    /* renamed from: l */
    public abstract int mo22581l();

    /* renamed from: m */
    public abstract int mo22582m();

    /* renamed from: n */
    public abstract int mo22583n();

    /* renamed from: o */
    public int m22584o() {
        if (Integer.MIN_VALUE == this.f26020b) {
            return 0;
        }
        return mo22583n() - this.f26020b;
    }

    /* renamed from: p */
    public abstract int mo22585p(View view);

    /* renamed from: q */
    public abstract int mo22586q(View view);

    /* renamed from: r */
    public abstract void mo22587r(int i14);

    /* renamed from: s */
    public void m22588s() {
        this.f26020b = mo22583n();
    }

    public AbstractC4711q(RecyclerView.AbstractC4678p abstractC4678p) {
        this.f26020b = Integer.MIN_VALUE;
        this.f26021c = new Rect();
        this.f26019a = abstractC4678p;
    }
}
