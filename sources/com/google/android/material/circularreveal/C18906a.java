package com.google.android.material.circularreveal;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.util.Property;
import android.view.View;
import android.view.ViewAnimationUtils;
import androidx.annotation.NonNull;
import com.google.android.material.circularreveal.InterfaceC18908c;

/* compiled from: CircularRevealCompat.java */
/* renamed from: com.google.android.material.circularreveal.a */
/* loaded from: classes10.dex */
public final class C18906a {

    /* compiled from: CircularRevealCompat.java */
    /* renamed from: com.google.android.material.circularreveal.a$a */
    public class a extends AnimatorListenerAdapter {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC18908c f61921d;

        public a(InterfaceC18908c interfaceC18908c) {
            this.f61921d = interfaceC18908c;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f61921d.mo50603a();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f61921d.mo50604b();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    /* renamed from: a */
    public static Animator m50605a(@NonNull InterfaceC18908c interfaceC18908c, float f14, float f15, float f16) {
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(interfaceC18908c, (Property<InterfaceC18908c, V>) InterfaceC18908c.c.f61925a, (TypeEvaluator) InterfaceC18908c.b.f61923b, (Object[]) new InterfaceC18908c.e[]{new InterfaceC18908c.e(f14, f15, f16)});
        InterfaceC18908c.e revealInfo = interfaceC18908c.getRevealInfo();
        if (revealInfo == null) {
            throw new IllegalStateException("Caller must set a non-null RevealInfo before calling this.");
        }
        Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal((View) interfaceC18908c, (int) f14, (int) f15, revealInfo.f61929c, f16);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfObject, animatorCreateCircularReveal);
        return animatorSet;
    }

    @NonNull
    /* renamed from: b */
    public static Animator.AnimatorListener m50606b(@NonNull InterfaceC18908c interfaceC18908c) {
        return new a(interfaceC18908c);
    }
}
