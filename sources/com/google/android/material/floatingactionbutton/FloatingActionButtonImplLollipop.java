package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.util.Property;
import android.view.View;
import androidx.annotation.NonNull;
import com.google.android.material.C18818R;
import com.google.android.material.shape.C19006a;
import com.google.android.material.shape.MaterialShapeDrawable;
import java.util.ArrayList;
import p005a3.C0149a;
import p397l3.C42826i;
import wl3.C80033a;
import xl3.InterfaceC83223b;

/* loaded from: classes10.dex */
public class FloatingActionButtonImplLollipop extends C18955a {

    /* renamed from: O */
    public StateListAnimator f62176O;

    public static class AlwaysStatefulMaterialShapeDrawable extends MaterialShapeDrawable {
        public AlwaysStatefulMaterialShapeDrawable(C19006a c19006a) {
            super(c19006a);
        }

        @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
        public boolean isStateful() {
            return true;
        }
    }

    public FloatingActionButtonImplLollipop(FloatingActionButton floatingActionButton, InterfaceC83223b interfaceC83223b) {
        super(floatingActionButton, interfaceC83223b);
    }

    @Override // com.google.android.material.floatingactionbutton.C18955a
    /* renamed from: B */
    public void mo50878B() {
        m50921e0();
    }

    @Override // com.google.android.material.floatingactionbutton.C18955a
    /* renamed from: E */
    public void mo50880E(float f14, float f15, float f16) {
        if (this.f62213w.getStateListAnimator() == this.f62176O) {
            StateListAnimator stateListAnimatorM50886i0 = m50886i0(f14, f15, f16);
            this.f62176O = stateListAnimatorM50886i0;
            this.f62213w.setStateListAnimator(stateListAnimatorM50886i0);
        }
        if (mo50883Y()) {
            m50921e0();
        }
    }

    @Override // com.google.android.material.floatingactionbutton.C18955a
    /* renamed from: J */
    public boolean mo50881J() {
        return false;
    }

    @Override // com.google.android.material.floatingactionbutton.C18955a
    /* renamed from: U */
    public void mo50882U(ColorStateList colorStateList) {
        Drawable drawable = this.f62193c;
        if (drawable instanceof RippleDrawable) {
            ((RippleDrawable) drawable).setColor(C80033a.m252421d(colorStateList));
        } else {
            super.mo50882U(colorStateList);
        }
    }

    @Override // com.google.android.material.floatingactionbutton.C18955a
    /* renamed from: Y */
    public boolean mo50883Y() {
        return this.f62214x.mo50875c() || !m50917a0();
    }

    @NonNull
    /* renamed from: h0 */
    public BorderDrawable m50885h0(int i14, ColorStateList colorStateList) {
        Context context = this.f62213w.getContext();
        BorderDrawable borderDrawable = new BorderDrawable((C19006a) C42826i.m135060g(this.f62191a));
        borderDrawable.m50821e(C0149a.getColor(context, C18818R.color.design_fab_stroke_top_outer_color), C0149a.getColor(context, C18818R.color.design_fab_stroke_top_inner_color), C0149a.getColor(context, C18818R.color.design_fab_stroke_end_inner_color), C0149a.getColor(context, C18818R.color.design_fab_stroke_end_outer_color));
        borderDrawable.m50820d(i14);
        borderDrawable.m50819c(colorStateList);
        return borderDrawable;
    }

    @NonNull
    /* renamed from: i0 */
    public final StateListAnimator m50886i0(float f14, float f15, float f16) {
        StateListAnimator stateListAnimator = new StateListAnimator();
        stateListAnimator.addState(C18955a.f62182I, m50887j0(f14, f16));
        stateListAnimator.addState(C18955a.f62183J, m50887j0(f14, f15));
        stateListAnimator.addState(C18955a.f62184K, m50887j0(f14, f15));
        stateListAnimator.addState(C18955a.f62185L, m50887j0(f14, f15));
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofFloat(this.f62213w, "elevation", f14).setDuration(0L));
        arrayList.add(ObjectAnimator.ofFloat(this.f62213w, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, 0.0f).setDuration(100L));
        animatorSet.playSequentially((Animator[]) arrayList.toArray(new Animator[0]));
        animatorSet.setInterpolator(C18955a.f62177D);
        stateListAnimator.addState(C18955a.f62186M, animatorSet);
        stateListAnimator.addState(C18955a.f62187N, m50887j0(0.0f, 0.0f));
        return stateListAnimator;
    }

    @NonNull
    /* renamed from: j0 */
    public final Animator m50887j0(float f14, float f15) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(ObjectAnimator.ofFloat(this.f62213w, "elevation", f14).setDuration(0L)).with(ObjectAnimator.ofFloat(this.f62213w, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, f15).setDuration(100L));
        animatorSet.setInterpolator(C18955a.f62177D);
        return animatorSet;
    }

    @NonNull
    /* renamed from: k0 */
    public MaterialShapeDrawable m50888k0() {
        return new AlwaysStatefulMaterialShapeDrawable((C19006a) C42826i.m135060g(this.f62191a));
    }

    @Override // com.google.android.material.floatingactionbutton.C18955a
    /* renamed from: m */
    public float mo50889m() {
        return this.f62213w.getElevation();
    }

    @Override // com.google.android.material.floatingactionbutton.C18955a
    /* renamed from: r */
    public void mo50890r(@NonNull Rect rect) {
        if (this.f62214x.mo50875c()) {
            super.mo50890r(rect);
        } else if (m50917a0()) {
            rect.set(0, 0, 0, 0);
        } else {
            int sizeDimension = (this.f62201k - this.f62213w.getSizeDimension()) / 2;
            rect.set(sizeDimension, sizeDimension, sizeDimension, sizeDimension);
        }
    }

    @Override // com.google.android.material.floatingactionbutton.C18955a
    /* renamed from: w */
    public void mo50891w(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i14) {
        Drawable layerDrawable;
        MaterialShapeDrawable materialShapeDrawableM50888k0 = m50888k0();
        this.f62192b = materialShapeDrawableM50888k0;
        materialShapeDrawableM50888k0.setTintList(colorStateList);
        if (mode != null) {
            this.f62192b.setTintMode(mode);
        }
        this.f62192b.m51275Q(this.f62213w.getContext());
        if (i14 > 0) {
            this.f62194d = m50885h0(i14, colorStateList);
            layerDrawable = new LayerDrawable(new Drawable[]{(Drawable) C42826i.m135060g(this.f62194d), (Drawable) C42826i.m135060g(this.f62192b)});
        } else {
            this.f62194d = null;
            layerDrawable = this.f62192b;
        }
        RippleDrawable rippleDrawable = new RippleDrawable(C80033a.m252421d(colorStateList2), layerDrawable, null);
        this.f62193c = rippleDrawable;
        this.f62195e = rippleDrawable;
    }

    @Override // com.google.android.material.floatingactionbutton.C18955a
    /* renamed from: c0 */
    public void mo50884c0() {
    }

    @Override // com.google.android.material.floatingactionbutton.C18955a
    /* renamed from: z */
    public void mo50892z() {
    }

    @Override // com.google.android.material.floatingactionbutton.C18955a
    /* renamed from: D */
    public void mo50879D(int[] iArr) {
    }
}
