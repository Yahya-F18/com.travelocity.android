package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.appcompat.C1533R;
import p423m3.C46023c1;
import p423m3.C46063m1;
import p423m3.InterfaceC46067n1;

/* loaded from: classes.dex */
abstract class AbsActionBarView extends ViewGroup {

    /* renamed from: d */
    public final C1602a f7864d;

    /* renamed from: e */
    public final Context f7865e;

    /* renamed from: f */
    public ActionMenuView f7866f;

    /* renamed from: g */
    public ActionMenuPresenter f7867g;

    /* renamed from: h */
    public int f7868h;

    /* renamed from: i */
    public C46063m1 f7869i;

    /* renamed from: j */
    public boolean f7870j;

    /* renamed from: k */
    public boolean f7871k;

    /* renamed from: androidx.appcompat.widget.AbsActionBarView$a */
    public class C1602a implements InterfaceC46067n1 {

        /* renamed from: a */
        public boolean f7872a = false;

        /* renamed from: b */
        public int f7873b;

        public C1602a() {
        }

        @Override // p423m3.InterfaceC46067n1
        /* renamed from: a */
        public void mo5333a(View view) {
            this.f7872a = true;
        }

        @Override // p423m3.InterfaceC46067n1
        /* renamed from: b */
        public void mo4978b(View view) {
            if (this.f7872a) {
                return;
            }
            AbsActionBarView absActionBarView = AbsActionBarView.this;
            absActionBarView.f7869i = null;
            AbsActionBarView.super.setVisibility(this.f7873b);
        }

        @Override // p423m3.InterfaceC46067n1
        /* renamed from: c */
        public void mo4979c(View view) {
            AbsActionBarView.super.setVisibility(0);
            this.f7872a = false;
        }

        /* renamed from: d */
        public C1602a m5334d(C46063m1 c46063m1, int i14) {
            AbsActionBarView.this.f7869i = c46063m1;
            this.f7873b = i14;
            return this;
        }
    }

    public AbsActionBarView(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: d */
    public static int m5329d(int i14, int i15, boolean z14) {
        return z14 ? i14 - i15 : i14 + i15;
    }

    /* renamed from: c */
    public int m5330c(View view, int i14, int i15, int i16) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i14, Integer.MIN_VALUE), i15);
        return Math.max(0, (i14 - view.getMeasuredWidth()) - i16);
    }

    /* renamed from: e */
    public int m5331e(View view, int i14, int i15, int i16, boolean z14) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i17 = i15 + ((i16 - measuredHeight) / 2);
        if (z14) {
            view.layout(i14 - measuredWidth, i17, i14, measuredHeight + i17);
        } else {
            view.layout(i14, i17, i14 + measuredWidth, measuredHeight + i17);
        }
        return z14 ? -measuredWidth : measuredWidth;
    }

    /* renamed from: f */
    public C46063m1 mo5332f(int i14, long j14) {
        C46063m1 c46063m1 = this.f7869i;
        if (c46063m1 != null) {
            c46063m1.m145332c();
        }
        if (i14 != 0) {
            C46063m1 c46063m1M145331b = C46023c1.m145002e(this).m145331b(0.0f);
            c46063m1M145331b.m145334e(j14);
            c46063m1M145331b.m145336g(this.f7864d.m5334d(c46063m1M145331b, i14));
            return c46063m1M145331b;
        }
        if (getVisibility() != 0) {
            setAlpha(0.0f);
        }
        C46063m1 c46063m1M145331b2 = C46023c1.m145002e(this).m145331b(1.0f);
        c46063m1M145331b2.m145334e(j14);
        c46063m1M145331b2.m145336g(this.f7864d.m5334d(c46063m1M145331b2, i14));
        return c46063m1M145331b2;
    }

    public int getAnimatedVisibility() {
        return this.f7869i != null ? this.f7864d.f7873b : getVisibility();
    }

    public int getContentHeight() {
        return this.f7868h;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, C1533R.styleable.ActionBar, C1533R.attr.actionBarStyle, 0);
        setContentHeight(typedArrayObtainStyledAttributes.getLayoutDimension(C1533R.styleable.ActionBar_height, 0));
        typedArrayObtainStyledAttributes.recycle();
        ActionMenuPresenter actionMenuPresenter = this.f7867g;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.m5380F(configuration);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f7871k = false;
        }
        if (!this.f7871k) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f7871k = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f7871k = false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f7870j = false;
        }
        if (!this.f7870j) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f7870j = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f7870j = false;
        }
        return true;
    }

    public void setContentHeight(int i14) {
        this.f7868h = i14;
        requestLayout();
    }

    @Override // android.view.View
    public void setVisibility(int i14) {
        if (i14 != getVisibility()) {
            C46063m1 c46063m1 = this.f7869i;
            if (c46063m1 != null) {
                c46063m1.m145332c();
            }
            super.setVisibility(i14);
        }
    }

    public AbsActionBarView(@NonNull Context context, AttributeSet attributeSet, int i14) {
        super(context, attributeSet, i14);
        this.f7864d = new C1602a();
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(C1533R.attr.actionBarPopupTheme, typedValue, true) || typedValue.resourceId == 0) {
            this.f7865e = context;
        } else {
            this.f7865e = new ContextThemeWrapper(context, typedValue.resourceId);
        }
    }
}
