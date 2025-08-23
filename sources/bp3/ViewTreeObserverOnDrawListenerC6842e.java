package bp3;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: FirstDrawDoneListener.java */
/* renamed from: bp3.e */
/* loaded from: classes10.dex */
public class ViewTreeObserverOnDrawListenerC6842e implements ViewTreeObserver.OnDrawListener {

    /* renamed from: d */
    @SuppressLint({"ThreadPoolCreation"})
    public final Handler f35748d = new Handler(Looper.getMainLooper());

    /* renamed from: e */
    public final AtomicReference<View> f35749e;

    /* renamed from: f */
    public final Runnable f35750f;

    public ViewTreeObserverOnDrawListenerC6842e(View view, Runnable runnable) {
        this.f35749e = new AtomicReference<>(view);
        this.f35750f = runnable;
    }

    /* renamed from: a */
    public static /* synthetic */ void m29475a(ViewTreeObserverOnDrawListenerC6842e viewTreeObserverOnDrawListenerC6842e, View view) {
        viewTreeObserverOnDrawListenerC6842e.getClass();
        view.getViewTreeObserver().removeOnDrawListener(viewTreeObserverOnDrawListenerC6842e);
    }

    /* renamed from: b */
    public static void m29476b(View view, Runnable runnable) {
        view.getViewTreeObserver().addOnDrawListener(new ViewTreeObserverOnDrawListenerC6842e(view, runnable));
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public void onDraw() {
        final View andSet = this.f35749e.getAndSet(null);
        if (andSet == null) {
            return;
        }
        andSet.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: bp3.d
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                ViewTreeObserverOnDrawListenerC6842e.m29475a(this.f35746d, andSet);
            }
        });
        this.f35748d.postAtFrontOfQueue(this.f35750f);
    }
}
