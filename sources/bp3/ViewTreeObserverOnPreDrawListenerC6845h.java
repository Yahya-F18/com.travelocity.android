package bp3;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: PreDrawListener.java */
/* renamed from: bp3.h */
/* loaded from: classes10.dex */
public class ViewTreeObserverOnPreDrawListenerC6845h implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d */
    @SuppressLint({"ThreadPoolCreation"})
    public final Handler f35754d = new Handler(Looper.getMainLooper());

    /* renamed from: e */
    public final AtomicReference<View> f35755e;

    /* renamed from: f */
    public final Runnable f35756f;

    /* renamed from: g */
    public final Runnable f35757g;

    public ViewTreeObserverOnPreDrawListenerC6845h(View view, Runnable runnable, Runnable runnable2) {
        this.f35755e = new AtomicReference<>(view);
        this.f35756f = runnable;
        this.f35757g = runnable2;
    }

    /* renamed from: a */
    public static void m29487a(View view, Runnable runnable, Runnable runnable2) {
        view.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserverOnPreDrawListenerC6845h(view, runnable, runnable2));
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        View andSet = this.f35755e.getAndSet(null);
        if (andSet == null) {
            return true;
        }
        andSet.getViewTreeObserver().removeOnPreDrawListener(this);
        this.f35754d.post(this.f35756f);
        this.f35754d.postAtFrontOfQueue(this.f35757g);
        return true;
    }
}
