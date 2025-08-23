package androidx.constraintlayout.motion.widget;

import android.graphics.Rect;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.motion.widget.C3705c;
import androidx.constraintlayout.widget.C3714c;
import androidx.constraintlayout.widget.C3716e;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: ViewTransitionController.java */
/* renamed from: androidx.constraintlayout.motion.widget.d */
/* loaded from: classes.dex */
public class C3706d {

    /* renamed from: a */
    public final MotionLayout f20653a;

    /* renamed from: c */
    public HashSet<View> f20655c;

    /* renamed from: e */
    public ArrayList<C3705c.b> f20657e;

    /* renamed from: b */
    public ArrayList<C3705c> f20654b = new ArrayList<>();

    /* renamed from: d */
    public String f20656d = "ViewTransitionController";

    /* renamed from: f */
    public ArrayList<C3705c.b> f20658f = new ArrayList<>();

    /* compiled from: ViewTransitionController.java */
    /* renamed from: androidx.constraintlayout.motion.widget.d$a */
    public class a implements C3716e.a {

        /* renamed from: a */
        public final /* synthetic */ C3705c f20659a;

        /* renamed from: b */
        public final /* synthetic */ int f20660b;

        /* renamed from: c */
        public final /* synthetic */ boolean f20661c;

        /* renamed from: d */
        public final /* synthetic */ int f20662d;

        public a(C3705c c3705c, int i14, boolean z14, int i15) {
            this.f20659a = c3705c;
            this.f20660b = i14;
            this.f20661c = z14;
            this.f20662d = i15;
        }
    }

    public C3706d(MotionLayout motionLayout) {
        this.f20653a = motionLayout;
    }

    /* renamed from: a */
    public void m16010a(C3705c c3705c) {
        this.f20654b.add(c3705c);
        this.f20655c = null;
        if (c3705c.m16000i() == 4) {
            m16014e(c3705c, true);
        } else if (c3705c.m16000i() == 5) {
            m16014e(c3705c, false);
        }
    }

    /* renamed from: b */
    public void m16011b(C3705c.b bVar) {
        if (this.f20657e == null) {
            this.f20657e = new ArrayList<>();
        }
        this.f20657e.add(bVar);
    }

    /* renamed from: c */
    public void m16012c() {
        ArrayList<C3705c.b> arrayList = this.f20657e;
        if (arrayList == null) {
            return;
        }
        Iterator<C3705c.b> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().m16005a();
        }
        this.f20657e.removeAll(this.f20658f);
        this.f20658f.clear();
        if (this.f20657e.isEmpty()) {
            this.f20657e = null;
        }
    }

    /* renamed from: d */
    public void m16013d() {
        this.f20653a.invalidate();
    }

    /* renamed from: e */
    public final void m16014e(C3705c c3705c, boolean z14) {
        ConstraintLayout.getSharedValues().m16125a(c3705c.m15999h(), new a(c3705c, c3705c.m15999h(), z14, c3705c.m15998g()));
    }

    /* renamed from: f */
    public void m16015f(C3705c.b bVar) {
        this.f20658f.add(bVar);
    }

    /* renamed from: g */
    public void m16016g(MotionEvent motionEvent) {
        C3706d c3706d;
        int currentState = this.f20653a.getCurrentState();
        if (currentState == -1) {
            return;
        }
        if (this.f20655c == null) {
            this.f20655c = new HashSet<>();
            Iterator<C3705c> it = this.f20654b.iterator();
            while (it.hasNext()) {
                C3705c next = it.next();
                int childCount = this.f20653a.getChildCount();
                for (int i14 = 0; i14 < childCount; i14++) {
                    View childAt = this.f20653a.getChildAt(i14);
                    if (next.m16001j(childAt)) {
                        childAt.getId();
                        this.f20655c.add(childAt);
                    }
                }
            }
        }
        float x14 = motionEvent.getX();
        float y14 = motionEvent.getY();
        Rect rect = new Rect();
        int action = motionEvent.getAction();
        ArrayList<C3705c.b> arrayList = this.f20657e;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator<C3705c.b> it4 = this.f20657e.iterator();
            while (it4.hasNext()) {
                it4.next().m16008d(action, x14, y14);
            }
        }
        if (action == 0 || action == 1) {
            C3714c c3714cM15840n = this.f20653a.m15840n(currentState);
            Iterator<C3705c> it5 = this.f20654b.iterator();
            while (it5.hasNext()) {
                C3705c next2 = it5.next();
                if (next2.m16003l(action)) {
                    Iterator<View> it6 = this.f20655c.iterator();
                    while (it6.hasNext()) {
                        View next3 = it6.next();
                        if (next2.m16001j(next3)) {
                            next3.getHitRect(rect);
                            if (rect.contains((int) x14, (int) y14)) {
                                View[] viewArr = {next3};
                                c3706d = this;
                                next2.m15994c(c3706d, this.f20653a, currentState, c3714cM15840n, viewArr);
                            } else {
                                c3706d = this;
                            }
                            this = c3706d;
                        }
                    }
                }
                this = this;
            }
        }
    }

    /* renamed from: h */
    public void m16017h(int i14, View... viewArr) {
        ArrayList arrayList = new ArrayList();
        Iterator<C3705c> it = this.f20654b.iterator();
        C3705c c3705c = null;
        while (it.hasNext()) {
            C3705c next = it.next();
            if (next.m15996e() == i14) {
                for (View view : viewArr) {
                    if (next.m15995d(view)) {
                        arrayList.add(view);
                    }
                }
                if (!arrayList.isEmpty()) {
                    m16018i(next, (View[]) arrayList.toArray(new View[0]));
                    arrayList.clear();
                }
                c3705c = next;
            }
        }
        if (c3705c == null) {
            Log.e(this.f20656d, " Could not find ViewTransition");
        }
    }

    /* renamed from: i */
    public final void m16018i(C3705c c3705c, View... viewArr) {
        int currentState = this.f20653a.getCurrentState();
        if (c3705c.f20619e == 2) {
            c3705c.m15994c(this, this.f20653a, currentState, null, viewArr);
            return;
        }
        if (currentState != -1) {
            C3714c c3714cM15840n = this.f20653a.m15840n(currentState);
            if (c3714cM15840n == null) {
                return;
            }
            c3705c.m15994c(this, this.f20653a, currentState, c3714cM15840n, viewArr);
            return;
        }
        Log.w(this.f20656d, "No support for ViewTransition within transition yet. Currently: " + this.f20653a.toString());
    }
}
