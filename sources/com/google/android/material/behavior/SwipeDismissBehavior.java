package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.customview.widget.C3858c;
import com.expedia.bookings.utils.Constants;
import p423m3.C46023c1;
import p438n3.C53645j;
import p438n3.InterfaceC53648m;

/* loaded from: classes10.dex */
public class SwipeDismissBehavior<V extends View> extends CoordinatorLayout.AbstractC3722c<V> {

    /* renamed from: a */
    public C3858c f61488a;

    /* renamed from: b */
    public InterfaceC18852c f61489b;

    /* renamed from: c */
    public boolean f61490c;

    /* renamed from: d */
    public boolean f61491d;

    /* renamed from: f */
    public boolean f61493f;

    /* renamed from: e */
    public float f61492e = 0.0f;

    /* renamed from: g */
    public int f61494g = 2;

    /* renamed from: h */
    public float f61495h = 0.5f;

    /* renamed from: i */
    public float f61496i = 0.0f;

    /* renamed from: j */
    public float f61497j = 0.5f;

    /* renamed from: k */
    public final C3858c.c f61498k = new C18850a();

    /* renamed from: com.google.android.material.behavior.SwipeDismissBehavior$a */
    public class C18850a extends C3858c.c {

        /* renamed from: c */
        public int f61499c;

        /* renamed from: d */
        public int f61500d = -1;

        public C18850a() {
        }

        /* renamed from: b */
        public final boolean m50018b(@NonNull View view, float f14) {
            if (f14 == 0.0f) {
                return Math.abs(view.getLeft() - this.f61499c) >= Math.round(((float) view.getWidth()) * SwipeDismissBehavior.this.f61495h);
            }
            boolean z14 = C46023c1.m145044z(view) == 1;
            int i14 = SwipeDismissBehavior.this.f61494g;
            if (i14 == 2) {
                return true;
            }
            if (i14 == 0) {
                return z14 ? f14 < 0.0f : f14 > 0.0f;
            }
            if (i14 == 1) {
                if (z14) {
                    return f14 > 0.0f;
                }
                if (f14 < 0.0f) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.customview.widget.C3858c.c
        public int clampViewPositionHorizontal(@NonNull View view, int i14, int i15) {
            int width;
            int width2;
            int width3;
            boolean z14 = C46023c1.m145044z(view) == 1;
            int i16 = SwipeDismissBehavior.this.f61494g;
            if (i16 == 0) {
                if (z14) {
                    width = this.f61499c - view.getWidth();
                    width2 = this.f61499c;
                } else {
                    width = this.f61499c;
                    width3 = view.getWidth();
                    width2 = width3 + width;
                }
            } else if (i16 != 1) {
                width = this.f61499c - view.getWidth();
                width2 = this.f61499c + view.getWidth();
            } else if (z14) {
                width = this.f61499c;
                width3 = view.getWidth();
                width2 = width3 + width;
            } else {
                width = this.f61499c - view.getWidth();
                width2 = this.f61499c;
            }
            return SwipeDismissBehavior.m50009d(width, i14, width2);
        }

        @Override // androidx.customview.widget.C3858c.c
        public int clampViewPositionVertical(@NonNull View view, int i14, int i15) {
            return view.getTop();
        }

        @Override // androidx.customview.widget.C3858c.c
        public int getViewHorizontalDragRange(@NonNull View view) {
            return view.getWidth();
        }

        @Override // androidx.customview.widget.C3858c.c
        public void onViewCaptured(@NonNull View view, int i14) {
            this.f61500d = i14;
            this.f61499c = view.getLeft();
            ViewParent parent = view.getParent();
            if (parent != null) {
                SwipeDismissBehavior.this.f61491d = true;
                parent.requestDisallowInterceptTouchEvent(true);
                SwipeDismissBehavior.this.f61491d = false;
            }
        }

        @Override // androidx.customview.widget.C3858c.c
        public void onViewDragStateChanged(int i14) {
            InterfaceC18852c interfaceC18852c = SwipeDismissBehavior.this.f61489b;
            if (interfaceC18852c != null) {
                interfaceC18852c.mo50020b(i14);
            }
        }

        @Override // androidx.customview.widget.C3858c.c
        public void onViewPositionChanged(@NonNull View view, int i14, int i15, int i16, int i17) {
            float width = view.getWidth() * SwipeDismissBehavior.this.f61496i;
            float width2 = view.getWidth() * SwipeDismissBehavior.this.f61497j;
            float fAbs = Math.abs(i14 - this.f61499c);
            if (fAbs <= width) {
                view.setAlpha(1.0f);
            } else if (fAbs >= width2) {
                view.setAlpha(0.0f);
            } else {
                view.setAlpha(SwipeDismissBehavior.m50008c(0.0f, 1.0f - SwipeDismissBehavior.m50010f(width, width2, fAbs), 1.0f));
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x001d  */
        @Override // androidx.customview.widget.C3858c.c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void onViewReleased(@androidx.annotation.NonNull android.view.View r3, float r4, float r5) {
            /*
                r2 = this;
                r5 = -1
                r2.f61500d = r5
                int r5 = r3.getWidth()
                boolean r0 = r2.m50018b(r3, r4)
                if (r0 == 0) goto L23
                r0 = 0
                int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
                if (r4 < 0) goto L1d
                int r4 = r3.getLeft()
                int r0 = r2.f61499c
                if (r4 >= r0) goto L1b
                goto L1d
            L1b:
                int r0 = r0 + r5
                goto L21
            L1d:
                int r4 = r2.f61499c
                int r0 = r4 - r5
            L21:
                r4 = 1
                goto L26
            L23:
                int r0 = r2.f61499c
                r4 = 0
            L26:
                com.google.android.material.behavior.SwipeDismissBehavior r5 = com.google.android.material.behavior.SwipeDismissBehavior.this
                androidx.customview.widget.c r5 = r5.f61488a
                int r1 = r3.getTop()
                boolean r5 = r5.m16908L(r0, r1)
                if (r5 == 0) goto L3f
                com.google.android.material.behavior.SwipeDismissBehavior$d r5 = new com.google.android.material.behavior.SwipeDismissBehavior$d
                com.google.android.material.behavior.SwipeDismissBehavior r2 = com.google.android.material.behavior.SwipeDismissBehavior.this
                r5.<init>(r3, r4)
                p423m3.C46023c1.m145005f0(r3, r5)
                return
            L3f:
                if (r4 == 0) goto L4a
                com.google.android.material.behavior.SwipeDismissBehavior r2 = com.google.android.material.behavior.SwipeDismissBehavior.this
                com.google.android.material.behavior.SwipeDismissBehavior$c r2 = r2.f61489b
                if (r2 == 0) goto L4a
                r2.mo50019a(r3)
            L4a:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.behavior.SwipeDismissBehavior.C18850a.onViewReleased(android.view.View, float, float):void");
        }

        @Override // androidx.customview.widget.C3858c.c
        public boolean tryCaptureView(View view, int i14) {
            int i15 = this.f61500d;
            return (i15 == -1 || i15 == i14) && SwipeDismissBehavior.this.mo50011b(view);
        }
    }

    /* renamed from: com.google.android.material.behavior.SwipeDismissBehavior$b */
    public class C18851b implements InterfaceC53648m {
        public C18851b() {
        }

        @Override // p438n3.InterfaceC53648m
        /* renamed from: a */
        public boolean mo23227a(@NonNull View view, InterfaceC53648m.a aVar) {
            if (!SwipeDismissBehavior.this.mo50011b(view)) {
                return false;
            }
            boolean z14 = C46023c1.m145044z(view) == 1;
            int i14 = SwipeDismissBehavior.this.f61494g;
            C46023c1.m144991X(view, (!(i14 == 0 && z14) && (i14 != 1 || z14)) ? view.getWidth() : -view.getWidth());
            view.setAlpha(0.0f);
            InterfaceC18852c interfaceC18852c = SwipeDismissBehavior.this.f61489b;
            if (interfaceC18852c != null) {
                interfaceC18852c.mo50019a(view);
            }
            return true;
        }
    }

    /* renamed from: com.google.android.material.behavior.SwipeDismissBehavior$c */
    public interface InterfaceC18852c {
        /* renamed from: a */
        void mo50019a(View view);

        /* renamed from: b */
        void mo50020b(int i14);
    }

    /* renamed from: com.google.android.material.behavior.SwipeDismissBehavior$d */
    public class RunnableC18853d implements Runnable {

        /* renamed from: d */
        public final View f61503d;

        /* renamed from: e */
        public final boolean f61504e;

        public RunnableC18853d(View view, boolean z14) {
            this.f61503d = view;
            this.f61504e = z14;
        }

        @Override // java.lang.Runnable
        public void run() {
            InterfaceC18852c interfaceC18852c;
            C3858c c3858c = SwipeDismissBehavior.this.f61488a;
            if (c3858c != null && c3858c.m16924m(true)) {
                C46023c1.m145005f0(this.f61503d, this);
            } else {
                if (!this.f61504e || (interfaceC18852c = SwipeDismissBehavior.this.f61489b) == null) {
                    return;
                }
                interfaceC18852c.mo50019a(this.f61503d);
            }
        }
    }

    /* renamed from: c */
    public static float m50008c(float f14, float f15, float f16) {
        return Math.min(Math.max(f14, f15), f16);
    }

    /* renamed from: d */
    public static int m50009d(int i14, int i15, int i16) {
        return Math.min(Math.max(i14, i15), i16);
    }

    /* renamed from: f */
    public static float m50010f(float f14, float f15, float f16) {
        return (f16 - f14) / (f15 - f14);
    }

    /* renamed from: b */
    public boolean mo50011b(@NonNull View view) {
        return true;
    }

    /* renamed from: e */
    public final void m50012e(ViewGroup viewGroup) {
        if (this.f61488a == null) {
            this.f61488a = this.f61493f ? C3858c.m16895n(viewGroup, this.f61492e, this.f61498k) : C3858c.m16896o(viewGroup, this.f61498k);
        }
    }

    /* renamed from: g */
    public void m50013g(float f14) {
        this.f61497j = m50008c(0.0f, f14, 1.0f);
    }

    /* renamed from: h */
    public void m50014h(InterfaceC18852c interfaceC18852c) {
        this.f61489b = interfaceC18852c;
    }

    /* renamed from: i */
    public void m50015i(float f14) {
        this.f61496i = m50008c(0.0f, f14, 1.0f);
    }

    /* renamed from: j */
    public void m50016j(int i14) {
        this.f61494g = i14;
    }

    /* renamed from: k */
    public final void m50017k(View view) {
        C46023c1.m145009h0(view, Constants.DEFAULT_MAX_CACHE_SIZE);
        if (mo50011b(view)) {
            C46023c1.m145013j0(view, C53645j.a.f214901y, null, new C18851b());
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3722c
    public boolean onInterceptTouchEvent(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v14, @NonNull MotionEvent motionEvent) {
        boolean zM16172v = this.f61490c;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            zM16172v = coordinatorLayout.m16172v(v14, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.f61490c = zM16172v;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f61490c = false;
        }
        if (zM16172v) {
            m50012e(coordinatorLayout);
            if (!this.f61491d && this.f61488a.m16909M(motionEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3722c
    public boolean onLayoutChild(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v14, int i14) {
        boolean zOnLayoutChild = super.onLayoutChild(coordinatorLayout, v14, i14);
        if (C46023c1.m145040x(v14) == 0) {
            C46023c1.m145043y0(v14, 1);
            m50017k(v14);
        }
        return zOnLayoutChild;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3722c
    public boolean onTouchEvent(CoordinatorLayout coordinatorLayout, V v14, MotionEvent motionEvent) {
        if (this.f61488a == null) {
            return false;
        }
        if (this.f61491d && motionEvent.getActionMasked() == 3) {
            return true;
        }
        this.f61488a.m16901E(motionEvent);
        return true;
    }
}
