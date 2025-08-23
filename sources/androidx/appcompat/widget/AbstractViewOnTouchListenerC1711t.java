package androidx.appcompat.widget;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import p365k.InterfaceC38512e;

/* compiled from: ForwardingListener.java */
/* renamed from: androidx.appcompat.widget.t */
/* loaded from: classes.dex */
public abstract class AbstractViewOnTouchListenerC1711t implements View.OnTouchListener, View.OnAttachStateChangeListener {

    /* renamed from: d */
    public final float f8377d;

    /* renamed from: e */
    public final int f8378e;

    /* renamed from: f */
    public final int f8379f;

    /* renamed from: g */
    public final View f8380g;

    /* renamed from: h */
    public Runnable f8381h;

    /* renamed from: i */
    public Runnable f8382i;

    /* renamed from: j */
    public boolean f8383j;

    /* renamed from: k */
    public int f8384k;

    /* renamed from: l */
    public final int[] f8385l = new int[2];

    /* compiled from: ForwardingListener.java */
    /* renamed from: androidx.appcompat.widget.t$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewParent parent = AbstractViewOnTouchListenerC1711t.this.f8380g.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }
    }

    /* compiled from: ForwardingListener.java */
    /* renamed from: androidx.appcompat.widget.t$b */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractViewOnTouchListenerC1711t.this.m5832e();
        }
    }

    public AbstractViewOnTouchListenerC1711t(View view) {
        this.f8380g = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f8377d = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.f8378e = tapTimeout;
        this.f8379f = (tapTimeout + ViewConfiguration.getLongPressTimeout()) / 2;
    }

    /* renamed from: h */
    public static boolean m5830h(View view, float f14, float f15, float f16) {
        float f17 = -f16;
        return f14 >= f17 && f15 >= f17 && f14 < ((float) (view.getRight() - view.getLeft())) + f16 && f15 < ((float) (view.getBottom() - view.getTop())) + f16;
    }

    /* renamed from: a */
    public final void m5831a() {
        Runnable runnable = this.f8382i;
        if (runnable != null) {
            this.f8380g.removeCallbacks(runnable);
        }
        Runnable runnable2 = this.f8381h;
        if (runnable2 != null) {
            this.f8380g.removeCallbacks(runnable2);
        }
    }

    /* renamed from: b */
    public abstract InterfaceC38512e mo5155b();

    /* renamed from: c */
    public abstract boolean mo5156c();

    /* renamed from: d */
    public boolean mo5388d() {
        InterfaceC38512e interfaceC38512eMo5155b = mo5155b();
        if (interfaceC38512eMo5155b == null || !interfaceC38512eMo5155b.mo5200c()) {
            return true;
        }
        interfaceC38512eMo5155b.dismiss();
        return true;
    }

    /* renamed from: e */
    public void m5832e() {
        m5831a();
        View view = this.f8380g;
        if (view.isEnabled() && !view.isLongClickable() && mo5156c()) {
            view.getParent().requestDisallowInterceptTouchEvent(true);
            long jUptimeMillis = SystemClock.uptimeMillis();
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
            view.onTouchEvent(motionEventObtain);
            motionEventObtain.recycle();
            this.f8383j = true;
        }
    }

    /* renamed from: f */
    public final boolean m5833f(MotionEvent motionEvent) throws IllegalAccessException, IllegalArgumentException {
        DropDownListView dropDownListView;
        View view = this.f8380g;
        InterfaceC38512e interfaceC38512eMo5155b = mo5155b();
        if (interfaceC38512eMo5155b != null && interfaceC38512eMo5155b.mo5200c() && (dropDownListView = (DropDownListView) interfaceC38512eMo5155b.mo5202k()) != null && dropDownListView.isShown()) {
            MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
            m5835i(view, motionEventObtainNoHistory);
            m5836j(dropDownListView, motionEventObtainNoHistory);
            boolean zMo5456e = dropDownListView.mo5456e(motionEventObtainNoHistory, this.f8384k);
            motionEventObtainNoHistory.recycle();
            int actionMasked = motionEvent.getActionMasked();
            boolean z14 = (actionMasked == 1 || actionMasked == 3) ? false : true;
            if (zMo5456e && z14) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003d  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m5834g(android.view.MotionEvent r6) {
        /*
            r5 = this;
            android.view.View r0 = r5.f8380g
            boolean r1 = r0.isEnabled()
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            int r1 = r6.getActionMasked()
            if (r1 == 0) goto L41
            r3 = 1
            if (r1 == r3) goto L3d
            r4 = 2
            if (r1 == r4) goto L1a
            r6 = 3
            if (r1 == r6) goto L3d
            goto L6d
        L1a:
            int r1 = r5.f8384k
            int r1 = r6.findPointerIndex(r1)
            if (r1 < 0) goto L6d
            float r4 = r6.getX(r1)
            float r6 = r6.getY(r1)
            float r1 = r5.f8377d
            boolean r6 = m5830h(r0, r4, r6, r1)
            if (r6 != 0) goto L6d
            r5.m5831a()
            android.view.ViewParent r5 = r0.getParent()
            r5.requestDisallowInterceptTouchEvent(r3)
            return r3
        L3d:
            r5.m5831a()
            goto L6d
        L41:
            int r6 = r6.getPointerId(r2)
            r5.f8384k = r6
            java.lang.Runnable r6 = r5.f8381h
            if (r6 != 0) goto L52
            androidx.appcompat.widget.t$a r6 = new androidx.appcompat.widget.t$a
            r6.<init>()
            r5.f8381h = r6
        L52:
            java.lang.Runnable r6 = r5.f8381h
            int r1 = r5.f8378e
            long r3 = (long) r1
            r0.postDelayed(r6, r3)
            java.lang.Runnable r6 = r5.f8382i
            if (r6 != 0) goto L65
            androidx.appcompat.widget.t$b r6 = new androidx.appcompat.widget.t$b
            r6.<init>()
            r5.f8382i = r6
        L65:
            java.lang.Runnable r6 = r5.f8382i
            int r5 = r5.f8379f
            long r3 = (long) r5
            r0.postDelayed(r6, r3)
        L6d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.AbstractViewOnTouchListenerC1711t.m5834g(android.view.MotionEvent):boolean");
    }

    /* renamed from: i */
    public final boolean m5835i(View view, MotionEvent motionEvent) {
        view.getLocationOnScreen(this.f8385l);
        motionEvent.offsetLocation(r1[0], r1[1]);
        return true;
    }

    /* renamed from: j */
    public final boolean m5836j(View view, MotionEvent motionEvent) {
        view.getLocationOnScreen(this.f8385l);
        motionEvent.offsetLocation(-r1[0], -r1[1]);
        return true;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z14;
        boolean z15 = this.f8383j;
        if (z15) {
            z14 = m5833f(motionEvent) || !mo5388d();
        } else {
            z14 = m5834g(motionEvent) && mo5156c();
            if (z14) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                this.f8380g.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
            }
        }
        this.f8383j = z14;
        return z14 || z15;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        this.f8383j = false;
        this.f8384k = -1;
        Runnable runnable = this.f8381h;
        if (runnable != null) {
            this.f8380g.removeCallbacks(runnable);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }
}
