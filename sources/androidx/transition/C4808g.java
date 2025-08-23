package androidx.transition;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;
import androidx.collection.C1737a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import p172d8.C21335b;
import p423m3.C46023c1;

/* compiled from: TransitionManager.java */
/* renamed from: androidx.transition.g */
/* loaded from: classes12.dex */
public class C4808g {

    /* renamed from: a */
    public static AbstractC4806e f26514a = new C21335b();

    /* renamed from: b */
    public static ThreadLocal<WeakReference<C1737a<ViewGroup, ArrayList<AbstractC4806e>>>> f26515b = new ThreadLocal<>();

    /* renamed from: c */
    public static ArrayList<ViewGroup> f26516c = new ArrayList<>();

    /* renamed from: a */
    public static void m23032a(@NonNull ViewGroup viewGroup, AbstractC4806e abstractC4806e) {
        if (f26516c.contains(viewGroup) || !C46023c1.m144986S(viewGroup)) {
            return;
        }
        f26516c.add(viewGroup);
        if (abstractC4806e == null) {
            abstractC4806e = f26514a;
        }
        AbstractC4806e abstractC4806eClone = abstractC4806e.clone();
        m23035d(viewGroup, abstractC4806eClone);
        C4805d.m22976c(viewGroup, null);
        m23034c(viewGroup, abstractC4806eClone);
    }

    /* renamed from: b */
    public static C1737a<ViewGroup, ArrayList<AbstractC4806e>> m23033b() {
        C1737a<ViewGroup, ArrayList<AbstractC4806e>> c1737a;
        WeakReference<C1737a<ViewGroup, ArrayList<AbstractC4806e>>> weakReference = f26515b.get();
        if (weakReference != null && (c1737a = weakReference.get()) != null) {
            return c1737a;
        }
        C1737a<ViewGroup, ArrayList<AbstractC4806e>> c1737a2 = new C1737a<>();
        f26515b.set(new WeakReference<>(c1737a2));
        return c1737a2;
    }

    /* renamed from: c */
    public static void m23034c(ViewGroup viewGroup, AbstractC4806e abstractC4806e) {
        if (abstractC4806e == null || viewGroup == null) {
            return;
        }
        a aVar = new a(abstractC4806e, viewGroup);
        viewGroup.addOnAttachStateChangeListener(aVar);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(aVar);
    }

    /* renamed from: d */
    public static void m23035d(ViewGroup viewGroup, AbstractC4806e abstractC4806e) {
        ArrayList<AbstractC4806e> arrayList = m23033b().get(viewGroup);
        if (arrayList != null && arrayList.size() > 0) {
            Iterator<AbstractC4806e> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().mo22994Q(viewGroup);
            }
        }
        if (abstractC4806e != null) {
            abstractC4806e.m23015k(viewGroup, true);
        }
        C4805d c4805dM22975b = C4805d.m22975b(viewGroup);
        if (c4805dM22975b != null) {
            c4805dM22975b.m22977a();
        }
    }

    /* compiled from: TransitionManager.java */
    /* renamed from: androidx.transition.g$a */
    public static class a implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

        /* renamed from: d */
        public AbstractC4806e f26517d;

        /* renamed from: e */
        public ViewGroup f26518e;

        /* compiled from: TransitionManager.java */
        /* renamed from: androidx.transition.g$a$a, reason: collision with other inner class name */
        public class C89277a extends C4807f {

            /* renamed from: d */
            public final /* synthetic */ C1737a f26519d;

            public C89277a(C1737a c1737a) {
                this.f26519d = c1737a;
            }

            @Override // androidx.transition.AbstractC4806e.g
            /* renamed from: d */
            public void mo22963d(@NonNull AbstractC4806e abstractC4806e) {
                ((ArrayList) this.f26519d.get(a.this.f26518e)).remove(abstractC4806e);
                abstractC4806e.mo22996S(this);
            }
        }

        public a(AbstractC4806e abstractC4806e, ViewGroup viewGroup) {
            this.f26517d = abstractC4806e;
            this.f26518e = viewGroup;
        }

        /* renamed from: a */
        public final void m23036a() {
            this.f26518e.getViewTreeObserver().removeOnPreDrawListener(this);
            this.f26518e.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            m23036a();
            if (!C4808g.f26516c.remove(this.f26518e)) {
                return true;
            }
            C1737a<ViewGroup, ArrayList<AbstractC4806e>> c1737aM23033b = C4808g.m23033b();
            ArrayList<AbstractC4806e> arrayList = c1737aM23033b.get(this.f26518e);
            ArrayList arrayList2 = null;
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                c1737aM23033b.put(this.f26518e, arrayList);
            } else if (arrayList.size() > 0) {
                arrayList2 = new ArrayList(arrayList);
            }
            arrayList.add(this.f26517d);
            this.f26517d.mo23004a(new C89277a(c1737aM23033b));
            this.f26517d.m23015k(this.f26518e, false);
            if (arrayList2 != null) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((AbstractC4806e) it.next()).mo22998U(this.f26518e);
                }
            }
            this.f26517d.m22995R(this.f26518e);
            return true;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            m23036a();
            C4808g.f26516c.remove(this.f26518e);
            ArrayList<AbstractC4806e> arrayList = C4808g.m23033b().get(this.f26518e);
            if (arrayList != null && arrayList.size() > 0) {
                Iterator<AbstractC4806e> it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next().mo22998U(this.f26518e);
                }
            }
            this.f26517d.m23016l(true);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }
    }
}
