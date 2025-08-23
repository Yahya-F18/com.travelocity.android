package p423m3;

import android.R;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.inputmethod.InputMethodManager;
import androidx.annotation.NonNull;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: SoftwareKeyboardControllerCompat.java */
/* renamed from: m3.q0 */
/* loaded from: classes.dex */
public final class C46078q0 {

    /* renamed from: a */
    public final c f185042a;

    /* compiled from: SoftwareKeyboardControllerCompat.java */
    /* renamed from: m3.q0$a */
    public static class a extends c {

        /* renamed from: a */
        public final View f185043a;

        public a(View view) {
            this.f185043a = view;
        }

        @Override // p423m3.C46078q0.c
        /* renamed from: a */
        public void mo145376a() {
            View view = this.f185043a;
            if (view != null) {
                ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.f185043a.getWindowToken(), 0);
            }
        }

        @Override // p423m3.C46078q0.c
        /* renamed from: b */
        public void mo145377b() {
            final View viewFindViewById = this.f185043a;
            if (viewFindViewById == null) {
                return;
            }
            if (viewFindViewById.isInEditMode() || viewFindViewById.onCheckIsTextEditor()) {
                viewFindViewById.requestFocus();
            } else {
                viewFindViewById = viewFindViewById.getRootView().findFocus();
            }
            if (viewFindViewById == null) {
                viewFindViewById = this.f185043a.getRootView().findViewById(R.id.content);
            }
            if (viewFindViewById == null || !viewFindViewById.hasWindowFocus()) {
                return;
            }
            viewFindViewById.post(new Runnable() { // from class: m3.p0
                @Override // java.lang.Runnable
                public final void run() {
                    View view = viewFindViewById;
                    ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
                }
            });
        }
    }

    /* compiled from: SoftwareKeyboardControllerCompat.java */
    /* renamed from: m3.q0$c */
    public static class c {
        /* renamed from: a */
        public void mo145376a() {
            throw null;
        }

        /* renamed from: b */
        public void mo145377b() {
            throw null;
        }
    }

    public C46078q0(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f185042a = new b(view);
        } else {
            this.f185042a = new a(view);
        }
    }

    /* renamed from: a */
    public void m145373a() {
        this.f185042a.mo145376a();
    }

    /* renamed from: b */
    public void m145374b() {
        this.f185042a.mo145377b();
    }

    /* compiled from: SoftwareKeyboardControllerCompat.java */
    /* renamed from: m3.q0$b */
    public static class b extends a {

        /* renamed from: b */
        public View f185044b;

        /* renamed from: c */
        public WindowInsetsController f185045c;

        public b(@NonNull View view) {
            super(view);
            this.f185044b = view;
        }

        @Override // p423m3.C46078q0.a, p423m3.C46078q0.c
        /* renamed from: a */
        public void mo145376a() {
            View view;
            WindowInsetsController windowInsetsController = this.f185045c;
            if (windowInsetsController == null) {
                View view2 = this.f185044b;
                windowInsetsController = view2 != null ? view2.getWindowInsetsController() : null;
            }
            if (windowInsetsController == null) {
                super.mo145376a();
                return;
            }
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            WindowInsetsController.OnControllableInsetsChangedListener onControllableInsetsChangedListener = new WindowInsetsController.OnControllableInsetsChangedListener() { // from class: m3.x0
                @Override // android.view.WindowInsetsController.OnControllableInsetsChangedListener
                public final void onControllableInsetsChanged(WindowInsetsController windowInsetsController2, int i14) {
                    atomicBoolean.set((i14 & 8) != 0);
                }
            };
            windowInsetsController.addOnControllableInsetsChangedListener(onControllableInsetsChangedListener);
            if (!atomicBoolean.get() && (view = this.f185044b) != null) {
                ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.f185044b.getWindowToken(), 0);
            }
            windowInsetsController.removeOnControllableInsetsChangedListener(onControllableInsetsChangedListener);
            windowInsetsController.hide(WindowInsets.Type.ime());
        }

        @Override // p423m3.C46078q0.a, p423m3.C46078q0.c
        /* renamed from: b */
        public void mo145377b() {
            View view = this.f185044b;
            if (view != null && Build.VERSION.SDK_INT < 33) {
                ((InputMethodManager) view.getContext().getSystemService("input_method")).isActive();
            }
            WindowInsetsController windowInsetsController = this.f185045c;
            if (windowInsetsController == null) {
                View view2 = this.f185044b;
                windowInsetsController = view2 != null ? view2.getWindowInsetsController() : null;
            }
            if (windowInsetsController != null) {
                windowInsetsController.show(WindowInsets.Type.ime());
            }
            super.mo145377b();
        }

        public b(WindowInsetsController windowInsetsController) {
            super(null);
            this.f185045c = windowInsetsController;
        }
    }

    @Deprecated
    public C46078q0(@NonNull WindowInsetsController windowInsetsController) {
        this.f185042a = new b(windowInsetsController);
    }
}
