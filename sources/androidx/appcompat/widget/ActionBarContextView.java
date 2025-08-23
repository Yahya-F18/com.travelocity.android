package androidx.appcompat.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.C1533R;
import androidx.appcompat.view.menu.C1594e;
import p330j.AbstractC35845b;
import p423m3.C46023c1;
import p423m3.C46063m1;

/* loaded from: classes.dex */
public class ActionBarContextView extends AbsActionBarView {

    /* renamed from: l */
    public CharSequence f7886l;

    /* renamed from: m */
    public CharSequence f7887m;

    /* renamed from: n */
    public View f7888n;

    /* renamed from: o */
    public View f7889o;

    /* renamed from: p */
    public View f7890p;

    /* renamed from: q */
    public LinearLayout f7891q;

    /* renamed from: r */
    public TextView f7892r;

    /* renamed from: s */
    public TextView f7893s;

    /* renamed from: t */
    public int f7894t;

    /* renamed from: u */
    public int f7895u;

    /* renamed from: v */
    public boolean f7896v;

    /* renamed from: w */
    public int f7897w;

    /* renamed from: androidx.appcompat.widget.ActionBarContextView$a */
    public class ViewOnClickListenerC1605a implements View.OnClickListener {

        /* renamed from: d */
        public final /* synthetic */ AbstractC35845b f7898d;

        public ViewOnClickListenerC1605a(AbstractC35845b abstractC35845b) {
            this.f7898d = abstractC35845b;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f7898d.mo5130c();
        }
    }

    public ActionBarContextView(@NonNull Context context) {
        this(context, null);
    }

    @Override // androidx.appcompat.widget.AbsActionBarView
    /* renamed from: f */
    public /* bridge */ /* synthetic */ C46063m1 mo5332f(int i14, long j14) {
        return super.mo5332f(i14, j14);
    }

    /* renamed from: g */
    public void m5339g() {
        if (this.f7888n == null) {
            m5343k();
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    @Override // androidx.appcompat.widget.AbsActionBarView
    public /* bridge */ /* synthetic */ int getAnimatedVisibility() {
        return super.getAnimatedVisibility();
    }

    @Override // androidx.appcompat.widget.AbsActionBarView
    public /* bridge */ /* synthetic */ int getContentHeight() {
        return super.getContentHeight();
    }

    public CharSequence getSubtitle() {
        return this.f7887m;
    }

    public CharSequence getTitle() {
        return this.f7886l;
    }

    /* renamed from: h */
    public void m5340h(AbstractC35845b abstractC35845b) {
        View view = this.f7888n;
        if (view == null) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(this.f7897w, (ViewGroup) this, false);
            this.f7888n = viewInflate;
            addView(viewInflate);
        } else if (view.getParent() == null) {
            addView(this.f7888n);
        }
        View viewFindViewById = this.f7888n.findViewById(C1533R.id.action_mode_close_button);
        this.f7889o = viewFindViewById;
        viewFindViewById.setOnClickListener(new ViewOnClickListenerC1605a(abstractC35845b));
        C1594e c1594e = (C1594e) abstractC35845b.mo5132e();
        ActionMenuPresenter actionMenuPresenter = this.f7867g;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.m5386y();
        }
        ActionMenuPresenter actionMenuPresenter2 = new ActionMenuPresenter(getContext());
        this.f7867g = actionMenuPresenter2;
        actionMenuPresenter2.m5384J(true);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        c1594e.m5255c(this.f7867g, this.f7865e);
        ActionMenuView actionMenuView = (ActionMenuView) this.f7867g.mo5190o(this);
        this.f7866f = actionMenuView;
        actionMenuView.setBackground(null);
        addView(this.f7866f, layoutParams);
    }

    /* renamed from: i */
    public final void m5341i() {
        if (this.f7891q == null) {
            LayoutInflater.from(getContext()).inflate(C1533R.layout.abc_action_bar_title_item, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f7891q = linearLayout;
            this.f7892r = (TextView) linearLayout.findViewById(C1533R.id.action_bar_title);
            this.f7893s = (TextView) this.f7891q.findViewById(C1533R.id.action_bar_subtitle);
            if (this.f7894t != 0) {
                this.f7892r.setTextAppearance(getContext(), this.f7894t);
            }
            if (this.f7895u != 0) {
                this.f7893s.setTextAppearance(getContext(), this.f7895u);
            }
        }
        this.f7892r.setText(this.f7886l);
        this.f7893s.setText(this.f7887m);
        boolean zIsEmpty = TextUtils.isEmpty(this.f7886l);
        boolean zIsEmpty2 = TextUtils.isEmpty(this.f7887m);
        this.f7893s.setVisibility(!zIsEmpty2 ? 0 : 8);
        this.f7891q.setVisibility((zIsEmpty && zIsEmpty2) ? 8 : 0);
        if (this.f7891q.getParent() == null) {
            addView(this.f7891q);
        }
    }

    /* renamed from: j */
    public boolean m5342j() {
        return this.f7896v;
    }

    /* renamed from: k */
    public void m5343k() {
        removeAllViews();
        this.f7890p = null;
        this.f7866f = null;
        this.f7867g = null;
        View view = this.f7889o;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    /* renamed from: l */
    public boolean m5344l() {
        ActionMenuPresenter actionMenuPresenter = this.f7867g;
        if (actionMenuPresenter != null) {
            return actionMenuPresenter.m5385K();
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ActionMenuPresenter actionMenuPresenter = this.f7867g;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.m5376B();
            this.f7867g.m5377C();
        }
    }

    @Override // androidx.appcompat.widget.AbsActionBarView, android.view.View
    public /* bridge */ /* synthetic */ boolean onHoverEvent(MotionEvent motionEvent) {
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z14, int i14, int i15, int i16, int i17) {
        boolean zM5752b = C1703m0.m5752b(this);
        int paddingRight = zM5752b ? (i16 - i14) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i17 - i15) - getPaddingTop()) - getPaddingBottom();
        View view = this.f7888n;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f7888n.getLayoutParams();
            int i18 = zM5752b ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i19 = zM5752b ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int iM5329d = AbsActionBarView.m5329d(paddingRight, i18, zM5752b);
            paddingRight = AbsActionBarView.m5329d(iM5329d + m5331e(this.f7888n, iM5329d, paddingTop, paddingTop2, zM5752b), i19, zM5752b);
        }
        int iM5331e = paddingRight;
        LinearLayout linearLayout = this.f7891q;
        if (linearLayout != null && this.f7890p == null && linearLayout.getVisibility() != 8) {
            iM5331e += m5331e(this.f7891q, iM5331e, paddingTop, paddingTop2, zM5752b);
        }
        View view2 = this.f7890p;
        if (view2 != null) {
            m5331e(view2, iM5331e, paddingTop, paddingTop2, zM5752b);
        }
        int paddingLeft = zM5752b ? getPaddingLeft() : (i16 - i14) - getPaddingRight();
        ActionMenuView actionMenuView = this.f7866f;
        if (actionMenuView != null) {
            m5331e(actionMenuView, paddingLeft, paddingTop, paddingTop2, !zM5752b);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i14, int i15) {
        if (View.MeasureSpec.getMode(i14) != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_width=\"match_parent\" (or fill_parent)");
        }
        if (View.MeasureSpec.getMode(i15) == 0) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_height=\"wrap_content\"");
        }
        int size = View.MeasureSpec.getSize(i14);
        int size2 = this.f7868h;
        if (size2 <= 0) {
            size2 = View.MeasureSpec.getSize(i15);
        }
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int iMin = size2 - paddingTop;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, Integer.MIN_VALUE);
        View view = this.f7888n;
        if (view != null) {
            int iM5330c = m5330c(view, paddingLeft, iMakeMeasureSpec, 0);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f7888n.getLayoutParams();
            paddingLeft = iM5330c - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
        ActionMenuView actionMenuView = this.f7866f;
        if (actionMenuView != null && actionMenuView.getParent() == this) {
            paddingLeft = m5330c(this.f7866f, paddingLeft, iMakeMeasureSpec, 0);
        }
        LinearLayout linearLayout = this.f7891q;
        if (linearLayout != null && this.f7890p == null) {
            if (this.f7896v) {
                this.f7891q.measure(View.MeasureSpec.makeMeasureSpec(0, 0), iMakeMeasureSpec);
                int measuredWidth = this.f7891q.getMeasuredWidth();
                boolean z14 = measuredWidth <= paddingLeft;
                if (z14) {
                    paddingLeft -= measuredWidth;
                }
                this.f7891q.setVisibility(z14 ? 0 : 8);
            } else {
                paddingLeft = m5330c(linearLayout, paddingLeft, iMakeMeasureSpec, 0);
            }
        }
        View view2 = this.f7890p;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            int i16 = layoutParams.width;
            int i17 = i16 != -2 ? 1073741824 : Integer.MIN_VALUE;
            if (i16 >= 0) {
                paddingLeft = Math.min(i16, paddingLeft);
            }
            int i18 = layoutParams.height;
            int i19 = i18 == -2 ? Integer.MIN_VALUE : 1073741824;
            if (i18 >= 0) {
                iMin = Math.min(i18, iMin);
            }
            this.f7890p.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i17), View.MeasureSpec.makeMeasureSpec(iMin, i19));
        }
        if (this.f7868h > 0) {
            setMeasuredDimension(size, size2);
            return;
        }
        int childCount = getChildCount();
        int i24 = 0;
        for (int i25 = 0; i25 < childCount; i25++) {
            int measuredHeight = getChildAt(i25).getMeasuredHeight() + paddingTop;
            if (measuredHeight > i24) {
                i24 = measuredHeight;
            }
        }
        setMeasuredDimension(size, i24);
    }

    @Override // androidx.appcompat.widget.AbsActionBarView, android.view.View
    public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.appcompat.widget.AbsActionBarView
    public void setContentHeight(int i14) {
        this.f7868h = i14;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f7890p;
        if (view2 != null) {
            removeView(view2);
        }
        this.f7890p = view;
        if (view != null && (linearLayout = this.f7891q) != null) {
            removeView(linearLayout);
            this.f7891q = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f7887m = charSequence;
        m5341i();
    }

    public void setTitle(CharSequence charSequence) {
        this.f7886l = charSequence;
        m5341i();
        C46023c1.m145027q0(this, charSequence);
    }

    public void setTitleOptional(boolean z14) {
        if (z14 != this.f7896v) {
            requestLayout();
        }
        this.f7896v = z14;
    }

    @Override // androidx.appcompat.widget.AbsActionBarView, android.view.View
    public /* bridge */ /* synthetic */ void setVisibility(int i14) {
        super.setVisibility(i14);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public ActionBarContextView(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C1533R.attr.actionModeStyle);
    }

    public ActionBarContextView(@NonNull Context context, AttributeSet attributeSet, int i14) {
        super(context, attributeSet, i14);
        C1689f0 c1689f0M5657v = C1689f0.m5657v(context, attributeSet, C1533R.styleable.ActionMode, i14, 0);
        setBackground(c1689f0M5657v.m5664g(C1533R.styleable.ActionMode_background));
        this.f7894t = c1689f0M5657v.m5671n(C1533R.styleable.ActionMode_titleTextStyle, 0);
        this.f7895u = c1689f0M5657v.m5671n(C1533R.styleable.ActionMode_subtitleTextStyle, 0);
        this.f7868h = c1689f0M5657v.m5670m(C1533R.styleable.ActionMode_height, 0);
        this.f7897w = c1689f0M5657v.m5671n(C1533R.styleable.ActionMode_closeItemLayout, C1533R.layout.abc_action_mode_close_item_material);
        c1689f0M5657v.m5678x();
    }
}
