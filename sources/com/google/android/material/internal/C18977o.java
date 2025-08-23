package com.google.android.material.internal;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;
import androidx.annotation.NonNull;
import p005a3.C0149a;
import p423m3.C46023c1;
import p423m3.C46032e2;
import p423m3.C46084r2;
import p423m3.InterfaceC46050j0;

/* compiled from: ViewUtils.java */
/* renamed from: com.google.android.material.internal.o */
/* loaded from: classes10.dex */
public class C18977o {

    /* compiled from: ViewUtils.java */
    /* renamed from: com.google.android.material.internal.o$a */
    public class a implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ View f62406d;

        public a(View view) {
            this.f62406d = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            ((InputMethodManager) this.f62406d.getContext().getSystemService("input_method")).showSoftInput(this.f62406d, 1);
        }
    }

    /* compiled from: ViewUtils.java */
    /* renamed from: com.google.android.material.internal.o$b */
    public class b implements InterfaceC46050j0 {

        /* renamed from: d */
        public final /* synthetic */ d f62407d;

        /* renamed from: e */
        public final /* synthetic */ e f62408e;

        public b(d dVar, e eVar) {
            this.f62407d = dVar;
            this.f62408e = eVar;
        }

        @Override // p423m3.InterfaceC46050j0
        public C46032e2 onApplyWindowInsets(View view, C46032e2 c46032e2) {
            return this.f62407d.mo50169a(view, c46032e2, new e(this.f62408e));
        }
    }

    /* compiled from: ViewUtils.java */
    /* renamed from: com.google.android.material.internal.o$d */
    public interface d {
        /* renamed from: a */
        C46032e2 mo50169a(View view, C46032e2 c46032e2, e eVar);
    }

    /* renamed from: a */
    public static void m51117a(View view, @NonNull ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        if (view != null) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(onGlobalLayoutListener);
        }
    }

    /* renamed from: b */
    public static void m51118b(@NonNull View view, @NonNull d dVar) {
        C46023c1.m144960C0(view, new b(dVar, new e(C46023c1.m144963E(view), view.getPaddingTop(), C46023c1.m144961D(view), view.getPaddingBottom())));
        m51129m(view);
    }

    /* renamed from: c */
    public static float m51119c(@NonNull Context context, int i14) {
        return TypedValue.applyDimension(1, i14, context.getResources().getDisplayMetrics());
    }

    /* renamed from: d */
    public static Integer m51120d(@NonNull View view) {
        if (view.getBackground() instanceof ColorDrawable) {
            return Integer.valueOf(((ColorDrawable) view.getBackground()).getColor());
        }
        return null;
    }

    /* renamed from: e */
    public static InputMethodManager m51121e(@NonNull View view) {
        return (InputMethodManager) C0149a.getSystemService(view.getContext(), InputMethodManager.class);
    }

    /* renamed from: f */
    public static float m51122f(@NonNull View view) {
        float fM145034u = 0.0f;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            fM145034u += C46023c1.m145034u((View) parent);
        }
        return fM145034u;
    }

    /* renamed from: g */
    public static void m51123g(@NonNull View view) {
        m51124h(view, true);
    }

    /* renamed from: h */
    public static void m51124h(@NonNull View view, boolean z14) {
        C46084r2 c46084r2M144973J;
        if (z14 && (c46084r2M144973J = C46023c1.m144973J(view)) != null) {
            c46084r2M144973J.m145421a(C46032e2.l.m145237d());
            return;
        }
        InputMethodManager inputMethodManagerM51121e = m51121e(view);
        if (inputMethodManagerM51121e != null) {
            inputMethodManagerM51121e.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    /* renamed from: i */
    public static boolean m51125i(View view) {
        return C46023c1.m145044z(view) == 1;
    }

    /* renamed from: j */
    public static PorterDuff.Mode m51126j(int i14, PorterDuff.Mode mode) {
        if (i14 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i14 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i14 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i14) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    /* renamed from: k */
    public static void m51127k(View view, @NonNull ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        if (view != null) {
            m51128l(view.getViewTreeObserver(), onGlobalLayoutListener);
        }
    }

    /* renamed from: l */
    public static void m51128l(@NonNull ViewTreeObserver viewTreeObserver, @NonNull ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        viewTreeObserver.removeOnGlobalLayoutListener(onGlobalLayoutListener);
    }

    /* renamed from: m */
    public static void m51129m(@NonNull View view) {
        if (C46023c1.m144985R(view)) {
            C46023c1.m145015k0(view);
        } else {
            view.addOnAttachStateChangeListener(new c());
        }
    }

    /* renamed from: n */
    public static void m51130n(@NonNull View view) {
        view.requestFocus();
        view.post(new a(view));
    }

    /* compiled from: ViewUtils.java */
    /* renamed from: com.google.android.material.internal.o$e */
    public static class e {

        /* renamed from: a */
        public int f62409a;

        /* renamed from: b */
        public int f62410b;

        /* renamed from: c */
        public int f62411c;

        /* renamed from: d */
        public int f62412d;

        public e(int i14, int i15, int i16, int i17) {
            this.f62409a = i14;
            this.f62410b = i15;
            this.f62411c = i16;
            this.f62412d = i17;
        }

        public e(@NonNull e eVar) {
            this.f62409a = eVar.f62409a;
            this.f62410b = eVar.f62410b;
            this.f62411c = eVar.f62411c;
            this.f62412d = eVar.f62412d;
        }
    }

    /* compiled from: ViewUtils.java */
    /* renamed from: com.google.android.material.internal.o$c */
    public class c implements View.OnAttachStateChangeListener {
        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(@NonNull View view) {
            view.removeOnAttachStateChangeListener(this);
            C46023c1.m145015k0(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }
}
