package p423m3;

import android.view.View;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;

/* compiled from: OneShotPreDrawListener.java */
/* renamed from: m3.m0 */
/* loaded from: classes.dex */
public final class ViewTreeObserverOnPreDrawListenerC46062m0 implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* renamed from: d */
    private final View f185022d;

    /* renamed from: e */
    public ViewTreeObserver f185023e;

    /* renamed from: f */
    private final Runnable f185024f;

    public ViewTreeObserverOnPreDrawListenerC46062m0(View view, Runnable runnable) {
        this.f185022d = view;
        this.f185023e = view.getViewTreeObserver();
        this.f185024f = runnable;
    }

    @NonNull
    /* renamed from: a */
    public static ViewTreeObserverOnPreDrawListenerC46062m0 m145328a(@NonNull View view, @NonNull Runnable runnable) {
        if (view == null) {
            throw new NullPointerException("view == null");
        }
        if (runnable == null) {
            throw new NullPointerException("runnable == null");
        }
        ViewTreeObserverOnPreDrawListenerC46062m0 viewTreeObserverOnPreDrawListenerC46062m0 = new ViewTreeObserverOnPreDrawListenerC46062m0(view, runnable);
        view.getViewTreeObserver().addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC46062m0);
        view.addOnAttachStateChangeListener(viewTreeObserverOnPreDrawListenerC46062m0);
        return viewTreeObserverOnPreDrawListenerC46062m0;
    }

    /* renamed from: b */
    public void m145329b() {
        if (this.f185023e.isAlive()) {
            this.f185023e.removeOnPreDrawListener(this);
        } else {
            this.f185022d.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        this.f185022d.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        m145329b();
        this.f185024f.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(@NonNull View view) {
        this.f185023e = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(@NonNull View view) {
        m145329b();
    }
}
