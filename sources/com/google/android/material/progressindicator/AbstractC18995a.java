package com.google.android.material.progressindicator;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import androidx.annotation.NonNull;
import ul3.AbstractC75962b;

/* compiled from: DrawingDelegate.java */
/* renamed from: com.google.android.material.progressindicator.a */
/* loaded from: classes10.dex */
public abstract class AbstractC18995a<S extends AbstractC75962b> {

    /* renamed from: a */
    public S f62499a;

    /* renamed from: b */
    public DrawableWithAnimatedVisibilityChange f62500b;

    public AbstractC18995a(S s14) {
        this.f62499a = s14;
    }

    /* renamed from: a */
    public abstract void mo51223a(@NonNull Canvas canvas, @NonNull Rect rect, float f14);

    /* renamed from: b */
    public abstract void mo51224b(@NonNull Canvas canvas, @NonNull Paint paint, float f14, float f15, int i14);

    /* renamed from: c */
    public abstract void mo51225c(@NonNull Canvas canvas, @NonNull Paint paint);

    /* renamed from: d */
    public abstract int mo51226d();

    /* renamed from: e */
    public abstract int mo51227e();

    /* renamed from: f */
    public void m51228f(@NonNull DrawableWithAnimatedVisibilityChange drawableWithAnimatedVisibilityChange) {
        this.f62500b = drawableWithAnimatedVisibilityChange;
    }

    /* renamed from: g */
    public void m51229g(@NonNull Canvas canvas, @NonNull Rect rect, float f14) {
        this.f62499a.mo238005e();
        mo51223a(canvas, rect, f14);
    }
}
