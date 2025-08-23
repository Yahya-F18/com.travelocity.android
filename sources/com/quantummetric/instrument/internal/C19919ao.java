package com.quantummetric.instrument.internal;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;

/* renamed from: com.quantummetric.instrument.internal.ao */
/* loaded from: classes11.dex */
public class C19919ao extends Drawable {

    /* renamed from: a */
    protected int f66768a;

    /* renamed from: b */
    private final WeakReference<View> f66769b;

    public C19919ao(View view) {
        this.f66769b = new WeakReference<>(view);
        mo56310a(view);
    }

    /* renamed from: a */
    public void mo56310a(View view) {
        setBounds(0, 0, view.getWidth(), view.getHeight());
    }

    /* renamed from: b */
    public final View m56311b() {
        return this.f66769b.get();
    }

    /* renamed from: c */
    public final int m56312c() {
        return this.f66768a;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        try {
            View view = this.f66769b.get();
            if (view == null || view.getWidth() * view.getHeight() <= 0) {
                return;
            }
            view.draw(canvas);
        } catch (Throwable unused) {
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return getBounds().height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return getBounds().width();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return 0;
    }

    /* renamed from: a */
    public static boolean m56309a(Drawable drawable) {
        return drawable instanceof C19921aq;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i14) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
