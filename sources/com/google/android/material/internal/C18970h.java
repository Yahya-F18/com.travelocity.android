package com.google.android.material.internal;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import java.util.ArrayList;

/* compiled from: StateListAnimator.java */
/* renamed from: com.google.android.material.internal.h */
/* loaded from: classes10.dex */
public final class C18970h {

    /* renamed from: a */
    public final ArrayList<b> f62375a = new ArrayList<>();

    /* renamed from: b */
    public b f62376b = null;

    /* renamed from: c */
    public ValueAnimator f62377c = null;

    /* renamed from: d */
    public final Animator.AnimatorListener f62378d = new a();

    /* compiled from: StateListAnimator.java */
    /* renamed from: com.google.android.material.internal.h$a */
    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C18970h c18970h = C18970h.this;
            if (c18970h.f62377c == animator) {
                c18970h.f62377c = null;
            }
        }
    }

    /* compiled from: StateListAnimator.java */
    /* renamed from: com.google.android.material.internal.h$b */
    public static class b {

        /* renamed from: a */
        public final int[] f62380a;

        /* renamed from: b */
        public final ValueAnimator f62381b;

        public b(int[] iArr, ValueAnimator valueAnimator) {
            this.f62380a = iArr;
            this.f62381b = valueAnimator;
        }
    }

    /* renamed from: a */
    public void m51079a(int[] iArr, ValueAnimator valueAnimator) {
        b bVar = new b(iArr, valueAnimator);
        valueAnimator.addListener(this.f62378d);
        this.f62375a.add(bVar);
    }
}
