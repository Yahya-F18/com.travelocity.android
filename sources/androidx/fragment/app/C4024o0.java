package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;
import p308i3.C33546d;

/* compiled from: FragmentTransitionCompat21.java */
/* renamed from: androidx.fragment.app.o0 */
/* loaded from: classes.dex */
public class C4024o0 extends AbstractC4026p0 {

    /* compiled from: FragmentTransitionCompat21.java */
    /* renamed from: androidx.fragment.app.o0$a */
    public class a extends Transition.EpicenterCallback {

        /* renamed from: a */
        public final /* synthetic */ Rect f22258a;

        public a(Rect rect) {
            this.f22258a = rect;
        }

        @Override // android.transition.Transition.EpicenterCallback
        public Rect onGetEpicenter(Transition transition) {
            return this.f22258a;
        }
    }

    /* compiled from: FragmentTransitionCompat21.java */
    /* renamed from: androidx.fragment.app.o0$e */
    public class e extends Transition.EpicenterCallback {

        /* renamed from: a */
        public final /* synthetic */ Rect f22272a;

        public e(Rect rect) {
            this.f22272a = rect;
        }

        @Override // android.transition.Transition.EpicenterCallback
        public Rect onGetEpicenter(Transition transition) {
            Rect rect = this.f22272a;
            if (rect == null || rect.isEmpty()) {
                return null;
            }
            return this.f22272a;
        }
    }

    /* renamed from: C */
    public static boolean m18399C(Transition transition) {
        return (AbstractC4026p0.m18420l(transition.getTargetIds()) && AbstractC4026p0.m18420l(transition.getTargetNames()) && AbstractC4026p0.m18420l(transition.getTargetTypes())) ? false : true;
    }

    @Override // androidx.fragment.app.AbstractC4026p0
    /* renamed from: A */
    public void mo18400A(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        TransitionSet transitionSet = (TransitionSet) obj;
        if (transitionSet != null) {
            transitionSet.getTargets().clear();
            transitionSet.getTargets().addAll(arrayList2);
            m18402D(transitionSet, arrayList, arrayList2);
        }
    }

    @Override // androidx.fragment.app.AbstractC4026p0
    /* renamed from: B */
    public Object mo18401B(Object obj) {
        if (obj == null) {
            return null;
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.addTransition((Transition) obj);
        return transitionSet;
    }

    /* renamed from: D */
    public void m18402D(@NonNull Object obj, @SuppressLint({"UnknownNullness"}) ArrayList<View> arrayList, @SuppressLint({"UnknownNullness"}) ArrayList<View> arrayList2) {
        List<View> targets;
        Transition transition = (Transition) obj;
        int i14 = 0;
        if (transition instanceof TransitionSet) {
            TransitionSet transitionSet = (TransitionSet) transition;
            int transitionCount = transitionSet.getTransitionCount();
            while (i14 < transitionCount) {
                m18402D(transitionSet.getTransitionAt(i14), arrayList, arrayList2);
                i14++;
            }
            return;
        }
        if (m18399C(transition) || (targets = transition.getTargets()) == null || targets.size() != arrayList.size() || !targets.containsAll(arrayList)) {
            return;
        }
        int size = arrayList2 == null ? 0 : arrayList2.size();
        while (i14 < size) {
            transition.addTarget(arrayList2.get(i14));
            i14++;
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            transition.removeTarget(arrayList.get(size2));
        }
    }

    @Override // androidx.fragment.app.AbstractC4026p0
    /* renamed from: a */
    public void mo18403a(@NonNull Object obj, @NonNull View view) {
        if (obj != null) {
            ((Transition) obj).addTarget(view);
        }
    }

    @Override // androidx.fragment.app.AbstractC4026p0
    /* renamed from: b */
    public void mo18404b(@NonNull Object obj, @NonNull ArrayList<View> arrayList) {
        Transition transition = (Transition) obj;
        if (transition == null) {
            return;
        }
        int i14 = 0;
        if (transition instanceof TransitionSet) {
            TransitionSet transitionSet = (TransitionSet) transition;
            int transitionCount = transitionSet.getTransitionCount();
            while (i14 < transitionCount) {
                mo18404b(transitionSet.getTransitionAt(i14), arrayList);
                i14++;
            }
            return;
        }
        if (m18399C(transition) || !AbstractC4026p0.m18420l(transition.getTargets())) {
            return;
        }
        int size = arrayList.size();
        while (i14 < size) {
            transition.addTarget(arrayList.get(i14));
            i14++;
        }
    }

    @Override // androidx.fragment.app.AbstractC4026p0
    /* renamed from: e */
    public void mo18405e(@NonNull ViewGroup viewGroup, Object obj) {
        TransitionManager.beginDelayedTransition(viewGroup, (Transition) obj);
    }

    @Override // androidx.fragment.app.AbstractC4026p0
    /* renamed from: g */
    public boolean mo18406g(@NonNull Object obj) {
        return obj instanceof Transition;
    }

    @Override // androidx.fragment.app.AbstractC4026p0
    /* renamed from: h */
    public Object mo18407h(Object obj) {
        if (obj != null) {
            return ((Transition) obj).clone();
        }
        return null;
    }

    @Override // androidx.fragment.app.AbstractC4026p0
    /* renamed from: m */
    public boolean mo18408m() {
        if (!FragmentManager.m18064R0(4)) {
            return false;
        }
        Log.i("FragmentManager", "Predictive back not available using Framework Transitions. Please switch to AndroidX Transition 1.5.0 or higher to enable seeking.");
        return false;
    }

    @Override // androidx.fragment.app.AbstractC4026p0
    /* renamed from: n */
    public boolean mo18409n(@NonNull Object obj) {
        if (!FragmentManager.m18064R0(2)) {
            return false;
        }
        Log.v("FragmentManager", "Predictive back not available for framework transition " + obj + ". Please switch to AndroidX Transition 1.5.0 or higher to enable seeking.");
        return false;
    }

    @Override // androidx.fragment.app.AbstractC4026p0
    /* renamed from: o */
    public Object mo18410o(Object obj, Object obj2, Object obj3) {
        Transition ordering = (Transition) obj;
        Transition transition = (Transition) obj2;
        Transition transition2 = (Transition) obj3;
        if (ordering != null && transition != null) {
            ordering = new TransitionSet().addTransition(ordering).addTransition(transition).setOrdering(1);
        } else if (ordering == null) {
            ordering = transition != null ? transition : null;
        }
        if (transition2 == null) {
            return ordering;
        }
        TransitionSet transitionSet = new TransitionSet();
        if (ordering != null) {
            transitionSet.addTransition(ordering);
        }
        transitionSet.addTransition(transition2);
        return transitionSet;
    }

    @Override // androidx.fragment.app.AbstractC4026p0
    /* renamed from: p */
    public Object mo18411p(Object obj, Object obj2, Object obj3) {
        TransitionSet transitionSet = new TransitionSet();
        if (obj != null) {
            transitionSet.addTransition((Transition) obj);
        }
        if (obj2 != null) {
            transitionSet.addTransition((Transition) obj2);
        }
        if (obj3 != null) {
            transitionSet.addTransition((Transition) obj3);
        }
        return transitionSet;
    }

    @Override // androidx.fragment.app.AbstractC4026p0
    /* renamed from: r */
    public void mo18412r(@NonNull Object obj, @NonNull View view, @NonNull ArrayList<View> arrayList) {
        ((Transition) obj).addListener(new b(view, arrayList));
    }

    @Override // androidx.fragment.app.AbstractC4026p0
    /* renamed from: s */
    public void mo18413s(@NonNull Object obj, Object obj2, ArrayList<View> arrayList, Object obj3, ArrayList<View> arrayList2, Object obj4, ArrayList<View> arrayList3) {
        ((Transition) obj).addListener(new c(obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    @Override // androidx.fragment.app.AbstractC4026p0
    /* renamed from: u */
    public void mo18414u(@NonNull Object obj, @NonNull Rect rect) {
        if (obj != null) {
            ((Transition) obj).setEpicenterCallback(new e(rect));
        }
    }

    @Override // androidx.fragment.app.AbstractC4026p0
    /* renamed from: v */
    public void mo18415v(@NonNull Object obj, View view) {
        if (view != null) {
            Rect rect = new Rect();
            m18424k(view, rect);
            ((Transition) obj).setEpicenterCallback(new a(rect));
        }
    }

    @Override // androidx.fragment.app.AbstractC4026p0
    /* renamed from: w */
    public void mo18416w(@NonNull Fragment fragment, @NonNull Object obj, @NonNull C33546d c33546d, @NonNull Runnable runnable) {
        ((Transition) obj).addListener(new d(runnable));
    }

    @Override // androidx.fragment.app.AbstractC4026p0
    /* renamed from: z */
    public void mo18417z(@NonNull Object obj, @NonNull View view, @NonNull ArrayList<View> arrayList) {
        TransitionSet transitionSet = (TransitionSet) obj;
        List<View> targets = transitionSet.getTargets();
        targets.clear();
        int size = arrayList.size();
        for (int i14 = 0; i14 < size; i14++) {
            AbstractC4026p0.m18418f(targets, arrayList.get(i14));
        }
        targets.add(view);
        arrayList.add(view);
        mo18404b(transitionSet, arrayList);
    }

    /* compiled from: FragmentTransitionCompat21.java */
    /* renamed from: androidx.fragment.app.o0$b */
    public class b implements Transition.TransitionListener {

        /* renamed from: a */
        public final /* synthetic */ View f22260a;

        /* renamed from: b */
        public final /* synthetic */ ArrayList f22261b;

        public b(View view, ArrayList arrayList) {
            this.f22260a = view;
            this.f22261b = arrayList;
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionEnd(Transition transition) {
            transition.removeListener(this);
            this.f22260a.setVisibility(8);
            int size = this.f22261b.size();
            for (int i14 = 0; i14 < size; i14++) {
                ((View) this.f22261b.get(i14)).setVisibility(0);
            }
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionStart(Transition transition) {
            transition.removeListener(this);
            transition.addListener(this);
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionCancel(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionPause(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionResume(Transition transition) {
        }
    }

    /* compiled from: FragmentTransitionCompat21.java */
    /* renamed from: androidx.fragment.app.o0$c */
    public class c implements Transition.TransitionListener {

        /* renamed from: a */
        public final /* synthetic */ Object f22263a;

        /* renamed from: b */
        public final /* synthetic */ ArrayList f22264b;

        /* renamed from: c */
        public final /* synthetic */ Object f22265c;

        /* renamed from: d */
        public final /* synthetic */ ArrayList f22266d;

        /* renamed from: e */
        public final /* synthetic */ Object f22267e;

        /* renamed from: f */
        public final /* synthetic */ ArrayList f22268f;

        public c(Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
            this.f22263a = obj;
            this.f22264b = arrayList;
            this.f22265c = obj2;
            this.f22266d = arrayList2;
            this.f22267e = obj3;
            this.f22268f = arrayList3;
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionEnd(Transition transition) {
            transition.removeListener(this);
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionStart(Transition transition) {
            Object obj = this.f22263a;
            if (obj != null) {
                C4024o0.this.m18402D(obj, this.f22264b, null);
            }
            Object obj2 = this.f22265c;
            if (obj2 != null) {
                C4024o0.this.m18402D(obj2, this.f22266d, null);
            }
            Object obj3 = this.f22267e;
            if (obj3 != null) {
                C4024o0.this.m18402D(obj3, this.f22268f, null);
            }
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionCancel(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionPause(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionResume(Transition transition) {
        }
    }

    /* compiled from: FragmentTransitionCompat21.java */
    /* renamed from: androidx.fragment.app.o0$d */
    public class d implements Transition.TransitionListener {

        /* renamed from: a */
        public final /* synthetic */ Runnable f22270a;

        public d(Runnable runnable) {
            this.f22270a = runnable;
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionEnd(Transition transition) {
            this.f22270a.run();
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionCancel(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionPause(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionResume(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionStart(Transition transition) {
        }
    }
}
