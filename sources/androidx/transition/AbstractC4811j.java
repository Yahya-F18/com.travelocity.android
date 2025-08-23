package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.transition.AbstractC4806e;
import p172d8.C21342i;
import p172d8.C21346m;
import p172d8.C21349p;

/* compiled from: Visibility.java */
/* renamed from: androidx.transition.j */
/* loaded from: classes12.dex */
public abstract class AbstractC4811j extends AbstractC4806e {

    /* renamed from: M */
    public static final String[] f26529M = {"android:visibility:visibility", "android:visibility:parent"};

    /* renamed from: L */
    public int f26530L = 3;

    /* compiled from: Visibility.java */
    /* renamed from: androidx.transition.j$a */
    public class a extends C4807f {

        /* renamed from: d */
        public final /* synthetic */ ViewGroup f26531d;

        /* renamed from: e */
        public final /* synthetic */ View f26532e;

        /* renamed from: f */
        public final /* synthetic */ View f26533f;

        public a(ViewGroup viewGroup, View view, View view2) {
            this.f26531d = viewGroup;
            this.f26532e = view;
            this.f26533f = view2;
        }

        @Override // androidx.transition.C4807f, androidx.transition.AbstractC4806e.g
        /* renamed from: a */
        public void mo22961a(@NonNull AbstractC4806e abstractC4806e) {
            if (this.f26532e.getParent() == null) {
                C21346m.m62718a(this.f26531d).mo62716c(this.f26532e);
            } else {
                AbstractC4811j.this.cancel();
            }
        }

        @Override // androidx.transition.C4807f, androidx.transition.AbstractC4806e.g
        /* renamed from: c */
        public void mo22962c(@NonNull AbstractC4806e abstractC4806e) {
            C21346m.m62718a(this.f26531d).mo62717d(this.f26532e);
        }

        @Override // androidx.transition.AbstractC4806e.g
        /* renamed from: d */
        public void mo22963d(@NonNull AbstractC4806e abstractC4806e) {
            this.f26533f.setTag(C4801R.id.save_overlay_view, null);
            C21346m.m62718a(this.f26531d).mo62717d(this.f26532e);
            abstractC4806e.mo22996S(this);
        }
    }

    /* compiled from: Visibility.java */
    /* renamed from: androidx.transition.j$c */
    public static class c {

        /* renamed from: a */
        public boolean f26541a;

        /* renamed from: b */
        public boolean f26542b;

        /* renamed from: c */
        public int f26543c;

        /* renamed from: d */
        public int f26544d;

        /* renamed from: e */
        public ViewGroup f26545e;

        /* renamed from: f */
        public ViewGroup f26546f;
    }

    /* renamed from: f0 */
    private void m23058f0(C21342i c21342i) {
        c21342i.f73629a.put("android:visibility:visibility", Integer.valueOf(c21342i.f73630b.getVisibility()));
        c21342i.f73629a.put("android:visibility:parent", c21342i.f73630b.getParent());
        int[] iArr = new int[2];
        c21342i.f73630b.getLocationOnScreen(iArr);
        c21342i.f73629a.put("android:visibility:screenLocation", iArr);
    }

    @Override // androidx.transition.AbstractC4806e
    /* renamed from: G */
    public String[] mo22943G() {
        return f26529M;
    }

    @Override // androidx.transition.AbstractC4806e
    /* renamed from: I */
    public boolean mo22987I(C21342i c21342i, C21342i c21342i2) {
        if (c21342i == null && c21342i2 == null) {
            return false;
        }
        if (c21342i != null && c21342i2 != null && c21342i2.f73629a.containsKey("android:visibility:visibility") != c21342i.f73629a.containsKey("android:visibility:visibility")) {
            return false;
        }
        c cVarM23059g0 = m23059g0(c21342i, c21342i2);
        return cVarM23059g0.f26541a && (cVarM23059g0.f26543c == 0 || cVarM23059g0.f26544d == 0);
    }

    @Override // androidx.transition.AbstractC4806e
    /* renamed from: g */
    public void mo22945g(@NonNull C21342i c21342i) {
        m23058f0(c21342i);
    }

    /* renamed from: g0 */
    public final c m23059g0(C21342i c21342i, C21342i c21342i2) {
        c cVar = new c();
        cVar.f26541a = false;
        cVar.f26542b = false;
        if (c21342i == null || !c21342i.f73629a.containsKey("android:visibility:visibility")) {
            cVar.f26543c = -1;
            cVar.f26545e = null;
        } else {
            cVar.f26543c = ((Integer) c21342i.f73629a.get("android:visibility:visibility")).intValue();
            cVar.f26545e = (ViewGroup) c21342i.f73629a.get("android:visibility:parent");
        }
        if (c21342i2 == null || !c21342i2.f73629a.containsKey("android:visibility:visibility")) {
            cVar.f26544d = -1;
            cVar.f26546f = null;
        } else {
            cVar.f26544d = ((Integer) c21342i2.f73629a.get("android:visibility:visibility")).intValue();
            cVar.f26546f = (ViewGroup) c21342i2.f73629a.get("android:visibility:parent");
        }
        if (c21342i != null && c21342i2 != null) {
            int i14 = cVar.f26543c;
            int i15 = cVar.f26544d;
            if (i14 != i15 || cVar.f26545e != cVar.f26546f) {
                if (i14 != i15) {
                    if (i14 == 0) {
                        cVar.f26542b = false;
                        cVar.f26541a = true;
                        return cVar;
                    }
                    if (i15 == 0) {
                        cVar.f26542b = true;
                        cVar.f26541a = true;
                        return cVar;
                    }
                } else {
                    if (cVar.f26546f == null) {
                        cVar.f26542b = false;
                        cVar.f26541a = true;
                        return cVar;
                    }
                    if (cVar.f26545e == null) {
                        cVar.f26542b = true;
                        cVar.f26541a = true;
                        return cVar;
                    }
                }
            }
        } else {
            if (c21342i == null && cVar.f26544d == 0) {
                cVar.f26542b = true;
                cVar.f26541a = true;
                return cVar;
            }
            if (c21342i2 == null && cVar.f26543c == 0) {
                cVar.f26542b = false;
                cVar.f26541a = true;
            }
        }
        return cVar;
    }

    /* renamed from: h0 */
    public abstract Animator mo22969h0(ViewGroup viewGroup, View view, C21342i c21342i, C21342i c21342i2);

    /* renamed from: i0 */
    public Animator m23060i0(ViewGroup viewGroup, C21342i c21342i, int i14, C21342i c21342i2, int i15) {
        if ((this.f26530L & 1) != 1 || c21342i2 == null) {
            return null;
        }
        if (c21342i == null) {
            View view = (View) c21342i2.f73630b.getParent();
            if (m23059g0(m23025w(view, false), m22986H(view, false)).f26541a) {
                return null;
            }
        }
        return mo22969h0(viewGroup, c21342i2.f73630b, c21342i, c21342i2);
    }

    @Override // androidx.transition.AbstractC4806e
    /* renamed from: j */
    public void mo22947j(@NonNull C21342i c21342i) {
        m23058f0(c21342i);
    }

    /* renamed from: j0 */
    public abstract Animator mo22970j0(ViewGroup viewGroup, View view, C21342i c21342i, C21342i c21342i2);

    /* JADX WARN: Removed duplicated region for block: B:23:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0069 A[PHI: r2
  0x0069: PHI (r2v3 android.view.View) = 
  (r2v2 android.view.View)
  (r2v2 android.view.View)
  (r2v2 android.view.View)
  (r2v2 android.view.View)
  (r2v2 android.view.View)
  (r2v2 android.view.View)
  (r2v6 android.view.View)
 binds: [B:26:0x003e, B:31:0x004d, B:37:0x0076, B:39:0x0079, B:41:0x007f, B:43:0x0083, B:34:0x0065] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: k0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.animation.Animator m23061k0(android.view.ViewGroup r10, p172d8.C21342i r11, int r12, p172d8.C21342i r13, int r14) {
        /*
            Method dump skipped, instructions count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.AbstractC4811j.m23061k0(android.view.ViewGroup, d8.i, int, d8.i, int):android.animation.Animator");
    }

    /* renamed from: l0 */
    public void m23062l0(int i14) {
        if ((i14 & (-4)) != 0) {
            throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
        }
        this.f26530L = i14;
    }

    @Override // androidx.transition.AbstractC4806e
    /* renamed from: n */
    public Animator mo22948n(@NonNull ViewGroup viewGroup, C21342i c21342i, C21342i c21342i2) {
        c cVarM23059g0 = m23059g0(c21342i, c21342i2);
        if (!cVarM23059g0.f26541a) {
            return null;
        }
        if (cVarM23059g0.f26545e == null && cVarM23059g0.f26546f == null) {
            return null;
        }
        return cVarM23059g0.f26542b ? m23060i0(viewGroup, c21342i, cVarM23059g0.f26543c, c21342i2, cVarM23059g0.f26544d) : m23061k0(viewGroup, c21342i, cVarM23059g0.f26543c, c21342i2, cVarM23059g0.f26544d);
    }

    /* compiled from: Visibility.java */
    /* renamed from: androidx.transition.j$b */
    public static class b extends AnimatorListenerAdapter implements AbstractC4806e.g {

        /* renamed from: d */
        public final View f26535d;

        /* renamed from: e */
        public final int f26536e;

        /* renamed from: f */
        public final ViewGroup f26537f;

        /* renamed from: g */
        public final boolean f26538g;

        /* renamed from: h */
        public boolean f26539h;

        /* renamed from: i */
        public boolean f26540i = false;

        public b(View view, int i14, boolean z14) {
            this.f26535d = view;
            this.f26536e = i14;
            this.f26537f = (ViewGroup) view.getParent();
            this.f26538g = z14;
            m23064g(true);
        }

        @Override // androidx.transition.AbstractC4806e.g
        /* renamed from: a */
        public void mo22961a(@NonNull AbstractC4806e abstractC4806e) {
            m23064g(true);
        }

        @Override // androidx.transition.AbstractC4806e.g
        /* renamed from: c */
        public void mo22962c(@NonNull AbstractC4806e abstractC4806e) {
            m23064g(false);
        }

        @Override // androidx.transition.AbstractC4806e.g
        /* renamed from: d */
        public void mo22963d(@NonNull AbstractC4806e abstractC4806e) {
            m23063f();
            abstractC4806e.mo22996S(this);
        }

        /* renamed from: f */
        public final void m23063f() {
            if (!this.f26540i) {
                C21349p.m62727h(this.f26535d, this.f26536e);
                ViewGroup viewGroup = this.f26537f;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            m23064g(false);
        }

        /* renamed from: g */
        public final void m23064g(boolean z14) {
            ViewGroup viewGroup;
            if (!this.f26538g || this.f26539h == z14 || (viewGroup = this.f26537f) == null) {
                return;
            }
            this.f26539h = z14;
            C21346m.m62719b(viewGroup, z14);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f26540i = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            m23063f();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            if (this.f26540i) {
                return;
            }
            C21349p.m62727h(this.f26535d, this.f26536e);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            if (this.f26540i) {
                return;
            }
            C21349p.m62727h(this.f26535d, 0);
        }

        @Override // androidx.transition.AbstractC4806e.g
        /* renamed from: b */
        public void mo22974b(@NonNull AbstractC4806e abstractC4806e) {
        }

        @Override // androidx.transition.AbstractC4806e.g
        /* renamed from: e */
        public void mo22964e(@NonNull AbstractC4806e abstractC4806e) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }
}
