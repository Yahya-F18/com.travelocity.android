package com.google.android.material.snackbar;

import am3.InterfaceC1372a;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.expedia.bookings.utils.Constants;
import com.google.android.material.C18818R;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.Snackbar;

/* loaded from: classes10.dex */
public class Snackbar extends BaseTransientBottomBar<Snackbar> {

    /* renamed from: J */
    public static final int[] f62782J;

    /* renamed from: K */
    public static final int[] f62783K;

    /* renamed from: H */
    public final AccessibilityManager f62784H;

    /* renamed from: I */
    public boolean f62785I;

    public static final class SnackbarLayout extends BaseTransientBottomBar.SnackbarBaseLayout {
        public SnackbarLayout(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.SnackbarBaseLayout, android.widget.FrameLayout, android.view.View
        public void onMeasure(int i14, int i15) {
            super.onMeasure(i14, i15);
            int childCount = getChildCount();
            int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
            for (int i16 = 0; i16 < childCount; i16++) {
                View childAt = getChildAt(i16);
                if (childAt.getLayoutParams().width == -1) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getMeasuredHeight(), 1073741824));
                }
            }
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.SnackbarBaseLayout, android.view.View
        public /* bridge */ /* synthetic */ void setBackground(Drawable drawable) {
            super.setBackground(drawable);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.SnackbarBaseLayout, android.view.View
        public /* bridge */ /* synthetic */ void setBackgroundDrawable(Drawable drawable) {
            super.setBackgroundDrawable(drawable);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.SnackbarBaseLayout, android.view.View
        public /* bridge */ /* synthetic */ void setBackgroundTintList(ColorStateList colorStateList) {
            super.setBackgroundTintList(colorStateList);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.SnackbarBaseLayout, android.view.View
        public /* bridge */ /* synthetic */ void setBackgroundTintMode(PorterDuff.Mode mode) {
            super.setBackgroundTintMode(mode);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.SnackbarBaseLayout, android.view.View
        public /* bridge */ /* synthetic */ void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
            super.setLayoutParams(layoutParams);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.SnackbarBaseLayout, android.view.View
        public /* bridge */ /* synthetic */ void setOnClickListener(View.OnClickListener onClickListener) {
            super.setOnClickListener(onClickListener);
        }
    }

    static {
        int i14 = C18818R.attr.snackbarButtonStyle;
        f62782J = new int[]{i14};
        f62783K = new int[]{i14, C18818R.attr.snackbarTextViewStyle};
    }

    public Snackbar(@NonNull Context context, @NonNull ViewGroup viewGroup, @NonNull View view, @NonNull InterfaceC1372a interfaceC1372a) {
        super(context, viewGroup, view, interfaceC1372a);
        this.f62784H = (AccessibilityManager) viewGroup.getContext().getSystemService(Constants.HOTEL_FILTER_ACCESSIBILITY);
    }

    /* renamed from: i0 */
    public static /* synthetic */ void m51572i0(Snackbar snackbar, View.OnClickListener onClickListener, View view) {
        snackbar.getClass();
        onClickListener.onClick(view);
        snackbar.m51519B(1);
    }

    /* renamed from: j0 */
    public static ViewGroup m51573j0(View view) {
        ViewGroup viewGroup = null;
        while (!(view instanceof CoordinatorLayout)) {
            if (view instanceof FrameLayout) {
                if (view.getId() == 16908290) {
                    return (ViewGroup) view;
                }
                viewGroup = (ViewGroup) view;
            }
            if (view != null) {
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            if (view == null) {
                return viewGroup;
            }
        }
        return (ViewGroup) view;
    }

    /* renamed from: n0 */
    public static boolean m51574n0(@NonNull Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(f62783K);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, -1);
        typedArrayObtainStyledAttributes.recycle();
        return (resourceId == -1 || resourceId2 == -1) ? false : true;
    }

    @NonNull
    /* renamed from: o0 */
    public static Snackbar m51575o0(@NonNull View view, @NonNull CharSequence charSequence, int i14) {
        return m51576p0(null, view, charSequence, i14);
    }

    @NonNull
    /* renamed from: p0 */
    public static Snackbar m51576p0(Context context, @NonNull View view, @NonNull CharSequence charSequence, int i14) {
        ViewGroup viewGroupM51573j0 = m51573j0(view);
        if (viewGroupM51573j0 == null) {
            throw new IllegalArgumentException("No suitable parent found from the given view. Please provide a valid view.");
        }
        if (context == null) {
            context = viewGroupM51573j0.getContext();
        }
        SnackbarContentLayout snackbarContentLayout = (SnackbarContentLayout) LayoutInflater.from(context).inflate(m51574n0(context) ? C18818R.layout.mtrl_layout_snackbar_include : C18818R.layout.design_layout_snackbar_include, viewGroupM51573j0, false);
        Snackbar snackbar = new Snackbar(context, viewGroupM51573j0, snackbarContentLayout, snackbarContentLayout);
        snackbar.m51581r0(charSequence);
        snackbar.m51540W(i14);
        return snackbar;
    }

    @Override // com.google.android.material.snackbar.BaseTransientBottomBar
    /* renamed from: A */
    public void mo51518A() {
        super.mo51518A();
    }

    @Override // com.google.android.material.snackbar.BaseTransientBottomBar
    /* renamed from: E */
    public int mo51522E() {
        int iMo51522E = super.mo51522E();
        if (iMo51522E == -2) {
            return -2;
        }
        return this.f62784H.getRecommendedTimeoutMillis(iMo51522E, (this.f62785I ? 4 : 0) | 3);
    }

    @Override // com.google.android.material.snackbar.BaseTransientBottomBar
    /* renamed from: a0 */
    public void mo51544a0() {
        super.mo51544a0();
    }

    /* renamed from: k0 */
    public final Button m51577k0() {
        return m51578l0().getActionView();
    }

    /* renamed from: l0 */
    public final SnackbarContentLayout m51578l0() {
        return (SnackbarContentLayout) this.f62728i.getChildAt(0);
    }

    /* renamed from: m0 */
    public final TextView m51579m0() {
        return m51578l0().getMessageView();
    }

    @NonNull
    /* renamed from: q0 */
    public Snackbar m51580q0(CharSequence charSequence, final View.OnClickListener onClickListener) {
        Button buttonM51577k0 = m51577k0();
        if (TextUtils.isEmpty(charSequence) || onClickListener == null) {
            buttonM51577k0.setVisibility(8);
            buttonM51577k0.setOnClickListener(null);
            this.f62785I = false;
            return this;
        }
        this.f62785I = true;
        buttonM51577k0.setVisibility(0);
        buttonM51577k0.setText(charSequence);
        buttonM51577k0.setOnClickListener(new View.OnClickListener() { // from class: am3.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Snackbar.m51572i0(this.f6862d, onClickListener, view);
            }
        });
        return this;
    }

    @NonNull
    /* renamed from: r0 */
    public Snackbar m51581r0(@NonNull CharSequence charSequence) {
        m51579m0().setText(charSequence);
        return this;
    }
}
