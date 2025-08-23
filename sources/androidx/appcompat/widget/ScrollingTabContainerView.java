package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import androidx.appcompat.C1533R;
import androidx.appcompat.app.AbstractC1559a;
import androidx.appcompat.widget.LinearLayoutCompat;
import p330j.C35844a;

/* loaded from: classes.dex */
public class ScrollingTabContainerView extends HorizontalScrollView implements AdapterView.OnItemSelectedListener {

    /* renamed from: m */
    public static final Interpolator f8089m = new DecelerateInterpolator();

    /* renamed from: d */
    public Runnable f8090d;

    /* renamed from: e */
    public ViewOnClickListenerC1647c f8091e;

    /* renamed from: f */
    public LinearLayoutCompat f8092f;

    /* renamed from: g */
    public Spinner f8093g;

    /* renamed from: h */
    public boolean f8094h;

    /* renamed from: i */
    public int f8095i;

    /* renamed from: j */
    public int f8096j;

    /* renamed from: k */
    public int f8097k;

    /* renamed from: l */
    public int f8098l;

    public class TabView extends LinearLayout {

        /* renamed from: d */
        public final int[] f8099d;

        /* renamed from: e */
        public AbstractC1559a.c f8100e;

        /* renamed from: f */
        public TextView f8101f;

        /* renamed from: g */
        public ImageView f8102g;

        /* renamed from: h */
        public View f8103h;

        public TabView(Context context, AbstractC1559a.c cVar, boolean z14) {
            super(context, null, C1533R.attr.actionBarTabStyle);
            int[] iArr = {R.attr.background};
            this.f8099d = iArr;
            this.f8100e = cVar;
            C1689f0 c1689f0M5657v = C1689f0.m5657v(context, null, iArr, C1533R.attr.actionBarTabStyle, 0);
            if (c1689f0M5657v.m5676s(0)) {
                setBackgroundDrawable(c1689f0M5657v.m5664g(0));
            }
            c1689f0M5657v.m5678x();
            if (z14) {
                setGravity(8388627);
            }
            m5509c();
        }

        /* renamed from: a */
        public void m5507a(AbstractC1559a.c cVar) {
            this.f8100e = cVar;
            m5509c();
        }

        /* renamed from: b */
        public AbstractC1559a.c m5508b() {
            return this.f8100e;
        }

        /* renamed from: c */
        public void m5509c() {
            AbstractC1559a.c cVar = this.f8100e;
            View viewM5027b = cVar.m5027b();
            if (viewM5027b != null) {
                ViewParent parent = viewM5027b.getParent();
                if (parent != this) {
                    if (parent != null) {
                        ((ViewGroup) parent).removeView(viewM5027b);
                    }
                    addView(viewM5027b);
                }
                this.f8103h = viewM5027b;
                TextView textView = this.f8101f;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.f8102g;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.f8102g.setImageDrawable(null);
                    return;
                }
                return;
            }
            View view = this.f8103h;
            if (view != null) {
                removeView(view);
                this.f8103h = null;
            }
            Drawable drawableM5028c = cVar.m5028c();
            CharSequence charSequenceM5029d = cVar.m5029d();
            if (drawableM5028c != null) {
                if (this.f8102g == null) {
                    AppCompatImageView appCompatImageView = new AppCompatImageView(getContext());
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 16;
                    appCompatImageView.setLayoutParams(layoutParams);
                    addView(appCompatImageView, 0);
                    this.f8102g = appCompatImageView;
                }
                this.f8102g.setImageDrawable(drawableM5028c);
                this.f8102g.setVisibility(0);
            } else {
                ImageView imageView2 = this.f8102g;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    this.f8102g.setImageDrawable(null);
                }
            }
            boolean zIsEmpty = TextUtils.isEmpty(charSequenceM5029d);
            if (zIsEmpty) {
                TextView textView2 = this.f8101f;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                    this.f8101f.setText((CharSequence) null);
                }
            } else {
                if (this.f8101f == null) {
                    AppCompatTextView appCompatTextView = new AppCompatTextView(getContext(), null, C1533R.attr.actionBarTabTextStyle);
                    appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams2.gravity = 16;
                    appCompatTextView.setLayoutParams(layoutParams2);
                    addView(appCompatTextView);
                    this.f8101f = appCompatTextView;
                }
                this.f8101f.setText(charSequenceM5029d);
                this.f8101f.setVisibility(0);
            }
            ImageView imageView3 = this.f8102g;
            if (imageView3 != null) {
                imageView3.setContentDescription(cVar.m5026a());
            }
            C1699k0.m5742a(this, zIsEmpty ? cVar.m5026a() : null);
        }

        @Override // android.view.View
        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setClassName("androidx.appcompat.app.ActionBar$Tab");
        }

        @Override // android.view.View
        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setClassName("androidx.appcompat.app.ActionBar$Tab");
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i14, int i15) {
            super.onMeasure(i14, i15);
            if (ScrollingTabContainerView.this.f8095i > 0) {
                int measuredWidth = getMeasuredWidth();
                int i16 = ScrollingTabContainerView.this.f8095i;
                if (measuredWidth > i16) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(i16, 1073741824), i15);
                }
            }
        }

        @Override // android.view.View
        public void setSelected(boolean z14) {
            boolean z15 = isSelected() != z14;
            super.setSelected(z14);
            if (z15 && z14) {
                sendAccessibilityEvent(4);
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.ScrollingTabContainerView$a */
    public class RunnableC1645a implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ View f8105d;

        public RunnableC1645a(View view) {
            this.f8105d = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            ScrollingTabContainerView.this.smoothScrollTo(this.f8105d.getLeft() - ((ScrollingTabContainerView.this.getWidth() - this.f8105d.getWidth()) / 2), 0);
            ScrollingTabContainerView.this.f8090d = null;
        }
    }

    /* renamed from: androidx.appcompat.widget.ScrollingTabContainerView$b */
    public class C1646b extends BaseAdapter {
        public C1646b() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return ScrollingTabContainerView.this.f8092f.getChildCount();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i14) {
            return ((TabView) ScrollingTabContainerView.this.f8092f.getChildAt(i14)).m5508b();
        }

        @Override // android.widget.Adapter
        public long getItemId(int i14) {
            return i14;
        }

        @Override // android.widget.Adapter
        public View getView(int i14, View view, ViewGroup viewGroup) {
            if (view == null) {
                return ScrollingTabContainerView.this.m5503c((AbstractC1559a.c) getItem(i14), true);
            }
            ((TabView) view).m5507a((AbstractC1559a.c) getItem(i14));
            return view;
        }
    }

    /* renamed from: androidx.appcompat.widget.ScrollingTabContainerView$c */
    public class ViewOnClickListenerC1647c implements View.OnClickListener {
        public ViewOnClickListenerC1647c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((TabView) view).m5508b().m5030e();
            int childCount = ScrollingTabContainerView.this.f8092f.getChildCount();
            for (int i14 = 0; i14 < childCount; i14++) {
                View childAt = ScrollingTabContainerView.this.f8092f.getChildAt(i14);
                childAt.setSelected(childAt == view);
            }
        }
    }

    /* renamed from: a */
    public void m5501a(int i14) {
        View childAt = this.f8092f.getChildAt(i14);
        Runnable runnable = this.f8090d;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        RunnableC1645a runnableC1645a = new RunnableC1645a(childAt);
        this.f8090d = runnableC1645a;
        post(runnableC1645a);
    }

    /* renamed from: b */
    public final Spinner m5502b() {
        AppCompatSpinner appCompatSpinner = new AppCompatSpinner(getContext(), null, C1533R.attr.actionDropDownStyle);
        appCompatSpinner.setLayoutParams(new LinearLayoutCompat.C1642a(-2, -1));
        appCompatSpinner.setOnItemSelectedListener(this);
        return appCompatSpinner;
    }

    /* renamed from: c */
    public TabView m5503c(AbstractC1559a.c cVar, boolean z14) {
        TabView tabView = new TabView(getContext(), cVar, z14);
        if (z14) {
            tabView.setBackgroundDrawable(null);
            tabView.setLayoutParams(new AbsListView.LayoutParams(-1, this.f8097k));
            return tabView;
        }
        tabView.setFocusable(true);
        if (this.f8091e == null) {
            this.f8091e = new ViewOnClickListenerC1647c();
        }
        tabView.setOnClickListener(this.f8091e);
        return tabView;
    }

    /* renamed from: d */
    public final boolean m5504d() {
        Spinner spinner = this.f8093g;
        return spinner != null && spinner.getParent() == this;
    }

    /* renamed from: e */
    public final void m5505e() {
        if (m5504d()) {
            return;
        }
        if (this.f8093g == null) {
            this.f8093g = m5502b();
        }
        removeView(this.f8092f);
        addView(this.f8093g, new ViewGroup.LayoutParams(-2, -1));
        if (this.f8093g.getAdapter() == null) {
            this.f8093g.setAdapter((SpinnerAdapter) new C1646b());
        }
        Runnable runnable = this.f8090d;
        if (runnable != null) {
            removeCallbacks(runnable);
            this.f8090d = null;
        }
        this.f8093g.setSelection(this.f8098l);
    }

    /* renamed from: f */
    public final boolean m5506f() {
        if (!m5504d()) {
            return false;
        }
        removeView(this.f8093g);
        addView(this.f8092f, new ViewGroup.LayoutParams(-2, -1));
        setTabSelected(this.f8093g.getSelectedItemPosition());
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Runnable runnable = this.f8090d;
        if (runnable != null) {
            post(runnable);
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        C35844a c35844aM107168b = C35844a.m107168b(getContext());
        setContentHeight(c35844aM107168b.m107173f());
        this.f8096j = c35844aM107168b.m107172e();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable runnable = this.f8090d;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView<?> adapterView, View view, int i14, long j14) {
        ((TabView) view).m5508b().m5030e();
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i14, int i15) {
        int mode = View.MeasureSpec.getMode(i14);
        boolean z14 = mode == 1073741824;
        setFillViewport(z14);
        int childCount = this.f8092f.getChildCount();
        if (childCount <= 1 || !(mode == 1073741824 || mode == Integer.MIN_VALUE)) {
            this.f8095i = -1;
        } else {
            if (childCount > 2) {
                this.f8095i = (int) (View.MeasureSpec.getSize(i14) * 0.4f);
            } else {
                this.f8095i = View.MeasureSpec.getSize(i14) / 2;
            }
            this.f8095i = Math.min(this.f8095i, this.f8096j);
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.f8097k, 1073741824);
        if (z14 || !this.f8094h) {
            m5506f();
        } else {
            this.f8092f.measure(0, iMakeMeasureSpec);
            if (this.f8092f.getMeasuredWidth() > View.MeasureSpec.getSize(i14)) {
                m5505e();
            } else {
                m5506f();
            }
        }
        int measuredWidth = getMeasuredWidth();
        super.onMeasure(i14, iMakeMeasureSpec);
        int measuredWidth2 = getMeasuredWidth();
        if (!z14 || measuredWidth == measuredWidth2) {
            return;
        }
        setTabSelected(this.f8098l);
    }

    public void setAllowCollapse(boolean z14) {
        this.f8094h = z14;
    }

    public void setContentHeight(int i14) {
        this.f8097k = i14;
        requestLayout();
    }

    public void setTabSelected(int i14) {
        this.f8098l = i14;
        int childCount = this.f8092f.getChildCount();
        int i15 = 0;
        while (i15 < childCount) {
            View childAt = this.f8092f.getChildAt(i15);
            boolean z14 = i15 == i14;
            childAt.setSelected(z14);
            if (z14) {
                m5501a(i14);
            }
            i15++;
        }
        Spinner spinner = this.f8093g;
        if (spinner == null || i14 < 0) {
            return;
        }
        spinner.setSelection(i14);
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView<?> adapterView) {
    }
}
