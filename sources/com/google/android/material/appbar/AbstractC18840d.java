package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import p259g3.C28834a;
import p423m3.C46023c1;

/* compiled from: HeaderBehavior.java */
/* renamed from: com.google.android.material.appbar.d */
/* loaded from: classes10.dex */
public abstract class AbstractC18840d<V extends View> extends C18842f<V> {
    private static final int INVALID_POINTER = -1;
    private int activePointerId;
    private Runnable flingRunnable;
    private boolean isBeingDragged;
    private int lastMotionY;
    OverScroller scroller;
    private int touchSlop;
    private VelocityTracker velocityTracker;

    /* compiled from: HeaderBehavior.java */
    /* renamed from: com.google.android.material.appbar.d$a */
    public class a implements Runnable {

        /* renamed from: d */
        public final CoordinatorLayout f61406d;

        /* renamed from: e */
        public final V f61407e;

        public a(CoordinatorLayout coordinatorLayout, V v14) {
            this.f61406d = coordinatorLayout;
            this.f61407e = v14;
        }

        @Override // java.lang.Runnable
        public void run() {
            OverScroller overScroller;
            if (this.f61407e == null || (overScroller = AbstractC18840d.this.scroller) == null) {
                return;
            }
            if (!overScroller.computeScrollOffset()) {
                AbstractC18840d.this.onFlingFinished(this.f61406d, this.f61407e);
                return;
            }
            AbstractC18840d abstractC18840d = AbstractC18840d.this;
            abstractC18840d.setHeaderTopBottomOffset(this.f61406d, this.f61407e, abstractC18840d.scroller.getCurrY());
            C46023c1.m145005f0(this.f61407e, this);
        }
    }

    public AbstractC18840d() {
        this.activePointerId = -1;
        this.touchSlop = -1;
    }

    private void ensureVelocityTracker() {
        if (this.velocityTracker == null) {
            this.velocityTracker = VelocityTracker.obtain();
        }
    }

    public boolean canDragView(V v14) {
        return false;
    }

    public final boolean fling(CoordinatorLayout coordinatorLayout, @NonNull V v14, int i14, int i15, float f14) {
        Runnable runnable = this.flingRunnable;
        if (runnable != null) {
            v14.removeCallbacks(runnable);
            this.flingRunnable = null;
        }
        if (this.scroller == null) {
            this.scroller = new OverScroller(v14.getContext());
        }
        this.scroller.fling(0, getTopAndBottomOffset(), 0, Math.round(f14), 0, 0, i14, i15);
        if (!this.scroller.computeScrollOffset()) {
            onFlingFinished(coordinatorLayout, v14);
            return false;
        }
        a aVar = new a(coordinatorLayout, v14);
        this.flingRunnable = aVar;
        C46023c1.m145005f0(v14, aVar);
        return true;
    }

    public int getMaxDragOffset(@NonNull V v14) {
        return -v14.getHeight();
    }

    public int getScrollRangeForDragFling(@NonNull V v14) {
        return v14.getHeight();
    }

    public int getTopBottomOffsetForScrollingSibling() {
        return getTopAndBottomOffset();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3722c
    public boolean onInterceptTouchEvent(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v14, @NonNull MotionEvent motionEvent) {
        int iFindPointerIndex;
        if (this.touchSlop < 0) {
            this.touchSlop = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.isBeingDragged) {
            int i14 = this.activePointerId;
            if (i14 == -1 || (iFindPointerIndex = motionEvent.findPointerIndex(i14)) == -1) {
                return false;
            }
            int y14 = (int) motionEvent.getY(iFindPointerIndex);
            if (Math.abs(y14 - this.lastMotionY) > this.touchSlop) {
                this.lastMotionY = y14;
                return true;
            }
        }
        if (motionEvent.getActionMasked() == 0) {
            this.activePointerId = -1;
            int x14 = (int) motionEvent.getX();
            int y15 = (int) motionEvent.getY();
            boolean z14 = canDragView(v14) && coordinatorLayout.m16172v(v14, x14, y15);
            this.isBeingDragged = z14;
            if (z14) {
                this.lastMotionY = y15;
                this.activePointerId = motionEvent.getPointerId(0);
                ensureVelocityTracker();
                OverScroller overScroller = this.scroller;
                if (overScroller != null && !overScroller.isFinished()) {
                    this.scroller.abortAnimation();
                    return true;
                }
            }
        }
        VelocityTracker velocityTracker = this.velocityTracker;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008b A[ADDED_TO_REGION] */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3722c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(@androidx.annotation.NonNull androidx.coordinatorlayout.widget.CoordinatorLayout r10, @androidx.annotation.NonNull V r11, @androidx.annotation.NonNull android.view.MotionEvent r12) {
        /*
            r9 = this;
            int r1 = r12.getActionMasked()
            r6 = -1
            r7 = 0
            r8 = 1
            if (r1 == r8) goto L4d
            r3 = 2
            if (r1 == r3) goto L2d
            r2 = 3
            if (r1 == r2) goto L71
            r2 = 6
            if (r1 == r2) goto L13
            goto L4b
        L13:
            int r1 = r12.getActionIndex()
            if (r1 != 0) goto L1b
            r1 = r8
            goto L1c
        L1b:
            r1 = r7
        L1c:
            int r2 = r12.getPointerId(r1)
            r9.activePointerId = r2
            float r1 = r12.getY(r1)
            r2 = 1056964608(0x3f000000, float:0.5)
            float r1 = r1 + r2
            int r1 = (int) r1
            r9.lastMotionY = r1
            goto L4b
        L2d:
            int r1 = r9.activePointerId
            int r1 = r12.findPointerIndex(r1)
            if (r1 != r6) goto L36
            return r7
        L36:
            float r1 = r12.getY(r1)
            int r1 = (int) r1
            int r3 = r9.lastMotionY
            int r3 = r3 - r1
            r9.lastMotionY = r1
            int r4 = r9.getMaxDragOffset(r11)
            r5 = 0
            r0 = r9
            r1 = r10
            r2 = r11
            r0.scroll(r1, r2, r3, r4, r5)
        L4b:
            r1 = r7
            goto L80
        L4d:
            android.view.VelocityTracker r1 = r9.velocityTracker
            if (r1 == 0) goto L71
            r1.addMovement(r12)
            android.view.VelocityTracker r1 = r9.velocityTracker
            r3 = 1000(0x3e8, float:1.401E-42)
            r1.computeCurrentVelocity(r3)
            android.view.VelocityTracker r1 = r9.velocityTracker
            int r3 = r9.activePointerId
            float r5 = r1.getYVelocity(r3)
            int r1 = r9.getScrollRangeForDragFling(r11)
            int r3 = -r1
            r4 = 0
            r0 = r9
            r1 = r10
            r2 = r11
            r0.fling(r1, r2, r3, r4, r5)
            r1 = r8
            goto L72
        L71:
            r1 = r7
        L72:
            r9.isBeingDragged = r7
            r9.activePointerId = r6
            android.view.VelocityTracker r2 = r9.velocityTracker
            if (r2 == 0) goto L80
            r2.recycle()
            r2 = 0
            r9.velocityTracker = r2
        L80:
            android.view.VelocityTracker r2 = r9.velocityTracker
            if (r2 == 0) goto L87
            r2.addMovement(r12)
        L87:
            boolean r0 = r9.isBeingDragged
            if (r0 != 0) goto L8f
            if (r1 == 0) goto L8e
            goto L8f
        L8e:
            return r7
        L8f:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.AbstractC18840d.onTouchEvent(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.MotionEvent):boolean");
    }

    public final int scroll(CoordinatorLayout coordinatorLayout, V v14, int i14, int i15, int i16) {
        return setHeaderTopBottomOffset(coordinatorLayout, v14, getTopBottomOffsetForScrollingSibling() - i14, i15, i16);
    }

    public int setHeaderTopBottomOffset(CoordinatorLayout coordinatorLayout, V v14, int i14) {
        return setHeaderTopBottomOffset(coordinatorLayout, v14, i14, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    public int setHeaderTopBottomOffset(CoordinatorLayout coordinatorLayout, V v14, int i14, int i15, int i16) {
        int iM85883b;
        int topAndBottomOffset = getTopAndBottomOffset();
        if (i15 == 0 || topAndBottomOffset < i15 || topAndBottomOffset > i16 || topAndBottomOffset == (iM85883b = C28834a.m85883b(i14, i15, i16))) {
            return 0;
        }
        setTopAndBottomOffset(iM85883b);
        return topAndBottomOffset - iM85883b;
    }

    public AbstractC18840d(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.activePointerId = -1;
        this.touchSlop = -1;
    }

    public void onFlingFinished(CoordinatorLayout coordinatorLayout, V v14) {
    }
}
