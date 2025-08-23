package com.google.android.material.appbar;

import android.R;
import android.animation.AnimatorInflater;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.annotation.NonNull;
import com.google.android.material.C18818R;
import com.google.android.material.internal.C18975m;

/* compiled from: ViewUtilsLollipop.java */
/* renamed from: com.google.android.material.appbar.h */
/* loaded from: classes10.dex */
public class C18844h {

    /* renamed from: a */
    public static final int[] f61420a = {R.attr.stateListAnimator};

    /* renamed from: a */
    public static void m49887a(@NonNull View view) {
        view.setOutlineProvider(ViewOutlineProvider.BOUNDS);
    }

    /* renamed from: b */
    public static void m49888b(@NonNull View view, float f14) throws Resources.NotFoundException {
        int integer = view.getResources().getInteger(C18818R.integer.app_bar_elevation_anim_duration);
        StateListAnimator stateListAnimator = new StateListAnimator();
        long j14 = integer;
        stateListAnimator.addState(new int[]{R.attr.state_enabled, C18818R.attr.state_liftable, -C18818R.attr.state_lifted}, ObjectAnimator.ofFloat(view, "elevation", 0.0f).setDuration(j14));
        stateListAnimator.addState(new int[]{R.attr.state_enabled}, ObjectAnimator.ofFloat(view, "elevation", f14).setDuration(j14));
        stateListAnimator.addState(new int[0], ObjectAnimator.ofFloat(view, "elevation", 0.0f).setDuration(0L));
        view.setStateListAnimator(stateListAnimator);
    }

    /* renamed from: c */
    public static void m49889c(@NonNull View view, AttributeSet attributeSet, int i14, int i15) {
        Context context = view.getContext();
        TypedArray typedArrayM51108i = C18975m.m51108i(context, attributeSet, f61420a, i14, i15, new int[0]);
        try {
            if (typedArrayM51108i.hasValue(0)) {
                view.setStateListAnimator(AnimatorInflater.loadStateListAnimator(context, typedArrayM51108i.getResourceId(0, 0)));
            }
            typedArrayM51108i.recycle();
        } catch (Throwable th4) {
            typedArrayM51108i.recycle();
            throw th4;
        }
    }
}
