package com.google.android.material.floatingactionbutton;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.C18818R;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.internal.C18965c;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import hl3.C32376h;
import java.util.List;
import p423m3.C46023c1;

/* loaded from: classes10.dex */
public class ExtendedFloatingActionButton extends MaterialButton implements CoordinatorLayout.InterfaceC3721b {

    /* renamed from: C */
    public static final int f62136C = C18818R.style.Widget_MaterialComponents_ExtendedFloatingActionButton_Icon;

    /* renamed from: D */
    public static final Property<View, Float> f62137D = new C18946a(Float.class, OTUXParamsKeys.OT_UX_WIDTH);

    /* renamed from: E */
    public static final Property<View, Float> f62138E = new C18947b(Float.class, OTUXParamsKeys.OT_UX_HEIGHT);

    /* renamed from: F */
    public static final Property<View, Float> f62139F = new C18948c(Float.class, "paddingStart");

    /* renamed from: G */
    public static final Property<View, Float> f62140G = new C18949d(Float.class, "paddingEnd");

    /* renamed from: A */
    public boolean f62141A;

    /* renamed from: B */
    @NonNull
    public ColorStateList f62142B;

    /* renamed from: u */
    public final int f62143u;

    /* renamed from: v */
    public int f62144v;

    /* renamed from: w */
    public int f62145w;

    /* renamed from: x */
    @NonNull
    public final CoordinatorLayout.AbstractC3722c<ExtendedFloatingActionButton> f62146x;

    /* renamed from: y */
    public boolean f62147y;

    /* renamed from: z */
    public boolean f62148z;

    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$a */
    public class C18946a extends Property<View, Float> {
        public C18946a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        @NonNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(@NonNull View view) {
            return Float.valueOf(view.getLayoutParams().width);
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(@NonNull View view, @NonNull Float f14) {
            view.getLayoutParams().width = f14.intValue();
            view.requestLayout();
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$b */
    public class C18947b extends Property<View, Float> {
        public C18947b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        @NonNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(@NonNull View view) {
            return Float.valueOf(view.getLayoutParams().height);
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(@NonNull View view, @NonNull Float f14) {
            view.getLayoutParams().height = f14.intValue();
            view.requestLayout();
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$c */
    public class C18948c extends Property<View, Float> {
        public C18948c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        @NonNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(@NonNull View view) {
            return Float.valueOf(C46023c1.m144963E(view));
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(@NonNull View view, @NonNull Float f14) {
            C46023c1.m144962D0(view, f14.intValue(), view.getPaddingTop(), C46023c1.m144961D(view), view.getPaddingBottom());
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$d */
    public class C18949d extends Property<View, Float> {
        public C18949d(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        @NonNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(@NonNull View view) {
            return Float.valueOf(C46023c1.m144961D(view));
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(@NonNull View view, @NonNull Float f14) {
            C46023c1.m144962D0(view, C46023c1.m144963E(view), view.getPaddingTop(), f14.intValue(), view.getPaddingBottom());
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton$e */
    public static abstract class AbstractC18950e {
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.InterfaceC3721b
    @NonNull
    public CoordinatorLayout.AbstractC3722c<ExtendedFloatingActionButton> getBehavior() {
        return this.f62146x;
    }

    public int getCollapsedPadding() {
        return (getCollapsedSize() - getIconSize()) / 2;
    }

    public int getCollapsedSize() {
        int i14 = this.f62143u;
        return i14 < 0 ? (Math.min(C46023c1.m144963E(this), C46023c1.m144961D(this)) * 2) + getIconSize() : i14;
    }

    public C32376h getExtendMotionSpec() {
        throw null;
    }

    public C32376h getHideMotionSpec() {
        throw null;
    }

    public C32376h getShowMotionSpec() {
        throw null;
    }

    public C32376h getShrinkMotionSpec() {
        throw null;
    }

    /* renamed from: k */
    public final void m50824k(int i14, AbstractC18950e abstractC18950e) {
        if (i14 == 0 || i14 == 1 || i14 == 2 || i14 == 3) {
            throw null;
        }
        throw new IllegalStateException("Unknown strategy type: " + i14);
    }

    /* renamed from: l */
    public final void m50825l() {
        this.f62142B = getTextColors();
    }

    @Override // com.google.android.material.button.MaterialButton, android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f62147y && TextUtils.isEmpty(getText()) && getIcon() != null) {
            this.f62147y = false;
            throw null;
        }
    }

    public void setAnimateShowBeforeLayout(boolean z14) {
        this.f62141A = z14;
    }

    public void setExtendMotionSpec(C32376h c32376h) {
        throw null;
    }

    public void setExtendMotionSpecResource(int i14) {
        setExtendMotionSpec(C32376h.m95842c(getContext(), i14));
    }

    public void setExtended(boolean z14) {
        if (this.f62147y != z14) {
            throw null;
        }
    }

    public void setHideMotionSpec(C32376h c32376h) {
        throw null;
    }

    public void setHideMotionSpecResource(int i14) {
        setHideMotionSpec(C32376h.m95842c(getContext(), i14));
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int i14, int i15, int i16, int i17) {
        super.setPadding(i14, i15, i16, i17);
        if (!this.f62147y || this.f62148z) {
            return;
        }
        this.f62144v = C46023c1.m144963E(this);
        this.f62145w = C46023c1.m144961D(this);
    }

    @Override // android.widget.TextView, android.view.View
    public void setPaddingRelative(int i14, int i15, int i16, int i17) {
        super.setPaddingRelative(i14, i15, i16, i17);
        if (!this.f62147y || this.f62148z) {
            return;
        }
        this.f62144v = i14;
        this.f62145w = i16;
    }

    public void setShowMotionSpec(C32376h c32376h) {
        throw null;
    }

    public void setShowMotionSpecResource(int i14) {
        setShowMotionSpec(C32376h.m95842c(getContext(), i14));
    }

    public void setShrinkMotionSpec(C32376h c32376h) {
        throw null;
    }

    public void setShrinkMotionSpecResource(int i14) {
        setShrinkMotionSpec(C32376h.m95842c(getContext(), i14));
    }

    @Override // android.widget.TextView
    public void setTextColor(int i14) {
        super.setTextColor(i14);
        m50825l();
    }

    public static class ExtendedFloatingActionButtonBehavior<T extends ExtendedFloatingActionButton> extends CoordinatorLayout.AbstractC3722c<T> {

        /* renamed from: a */
        public Rect f62149a;

        /* renamed from: b */
        public boolean f62150b;

        /* renamed from: c */
        public boolean f62151c;

        public ExtendedFloatingActionButtonBehavior() {
            this.f62150b = false;
            this.f62151c = true;
        }

        /* renamed from: c */
        public static boolean m50826c(@NonNull View view) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.C3725f) {
                return ((CoordinatorLayout.C3725f) layoutParams).m16185f() instanceof BottomSheetBehavior;
            }
            return false;
        }

        /* renamed from: a */
        public void m50827a(@NonNull ExtendedFloatingActionButton extendedFloatingActionButton) {
            extendedFloatingActionButton.m50824k(this.f62151c ? 3 : 0, null);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3722c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public boolean getInsetDodgeRect(@NonNull CoordinatorLayout coordinatorLayout, @NonNull ExtendedFloatingActionButton extendedFloatingActionButton, @NonNull Rect rect) {
            return super.getInsetDodgeRect(coordinatorLayout, extendedFloatingActionButton, rect);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3722c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout, @NonNull ExtendedFloatingActionButton extendedFloatingActionButton, View view) {
            if (view instanceof AppBarLayout) {
                m50833h(coordinatorLayout, (AppBarLayout) view, extendedFloatingActionButton);
                return false;
            }
            if (!m50826c(view)) {
                return false;
            }
            m50834i(view, extendedFloatingActionButton);
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3722c
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public boolean onLayoutChild(@NonNull CoordinatorLayout coordinatorLayout, @NonNull ExtendedFloatingActionButton extendedFloatingActionButton, int i14) {
            List<View> listM16162l = coordinatorLayout.m16162l(extendedFloatingActionButton);
            int size = listM16162l.size();
            for (int i15 = 0; i15 < size; i15++) {
                View view = listM16162l.get(i15);
                if (!(view instanceof AppBarLayout)) {
                    if (m50826c(view) && m50834i(view, extendedFloatingActionButton)) {
                        break;
                    }
                } else {
                    if (m50833h(coordinatorLayout, (AppBarLayout) view, extendedFloatingActionButton)) {
                        break;
                    }
                }
            }
            coordinatorLayout.m16142C(extendedFloatingActionButton, i14);
            return true;
        }

        /* renamed from: f */
        public final boolean m50831f(@NonNull View view, @NonNull ExtendedFloatingActionButton extendedFloatingActionButton) {
            return (this.f62150b || this.f62151c) && ((CoordinatorLayout.C3725f) extendedFloatingActionButton.getLayoutParams()).m16184e() == view.getId();
        }

        /* renamed from: g */
        public void m50832g(@NonNull ExtendedFloatingActionButton extendedFloatingActionButton) {
            extendedFloatingActionButton.m50824k(this.f62151c ? 2 : 1, null);
        }

        /* renamed from: h */
        public final boolean m50833h(CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout, @NonNull ExtendedFloatingActionButton extendedFloatingActionButton) {
            if (!m50831f(appBarLayout, extendedFloatingActionButton)) {
                return false;
            }
            if (this.f62149a == null) {
                this.f62149a = new Rect();
            }
            Rect rect = this.f62149a;
            C18965c.m51065a(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.getMinimumHeightForVisibleOverlappingContent()) {
                m50832g(extendedFloatingActionButton);
                return true;
            }
            m50827a(extendedFloatingActionButton);
            return true;
        }

        /* renamed from: i */
        public final boolean m50834i(@NonNull View view, @NonNull ExtendedFloatingActionButton extendedFloatingActionButton) {
            if (!m50831f(view, extendedFloatingActionButton)) {
                return false;
            }
            if (view.getTop() < (extendedFloatingActionButton.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.C3725f) extendedFloatingActionButton.getLayoutParams())).topMargin) {
                m50832g(extendedFloatingActionButton);
                return true;
            }
            m50827a(extendedFloatingActionButton);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3722c
        public void onAttachedToLayoutParams(@NonNull CoordinatorLayout.C3725f c3725f) {
            if (c3725f.f21006h == 0) {
                c3725f.f21006h = 80;
            }
        }

        public ExtendedFloatingActionButtonBehavior(@NonNull Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C18818R.styleable.ExtendedFloatingActionButton_Behavior_Layout);
            this.f62150b = typedArrayObtainStyledAttributes.getBoolean(C18818R.styleable.ExtendedFloatingActionButton_Behavior_Layout_behavior_autoHide, false);
            this.f62151c = typedArrayObtainStyledAttributes.getBoolean(C18818R.styleable.ExtendedFloatingActionButton_Behavior_Layout_behavior_autoShrink, true);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.widget.TextView
    public void setTextColor(@NonNull ColorStateList colorStateList) {
        super.setTextColor(colorStateList);
        m50825l();
    }
}
