package com.expedia.bookings.utils;

import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SingleScrollDirectionEnforcer.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001b\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001d\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001cR\u0016\u0010\u001e\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001cR\u0016\u0010 \u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001cR\u0016\u0010!\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\u001c¨\u0006\""}, m122960d2 = {"Lcom/expedia/bookings/utils/SingleScrollDirectionEnforcer;", "Landroidx/recyclerview/widget/RecyclerView$u;", "Landroidx/recyclerview/widget/RecyclerView$t;", "<init>", "()V", "", "canScrollHorizontally", "canScrollVertically", "gestureIsNotInScrollDirection", "(ZZ)Z", "Landroidx/recyclerview/widget/RecyclerView;", "rv", "Landroid/view/MotionEvent;", "e", "onInterceptTouchEvent", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)Z", "", "onTouchEvent", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)V", "disallowIntercept", "onRequestDisallowInterceptTouchEvent", "(Z)V", "recyclerView", "", "newState", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", "scrollState", "I", "scrollPointerId", "initialTouchX", "initialTouchY", "dx", "dy", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class SingleScrollDirectionEnforcer extends RecyclerView.AbstractC4683u implements RecyclerView.InterfaceC4682t {
    public static final int $stable = 8;
    private int dx;
    private int dy;
    private int initialTouchX;
    private int initialTouchY;
    private int scrollPointerId = -1;
    private int scrollState;

    private final boolean gestureIsNotInScrollDirection(boolean canScrollHorizontally, boolean canScrollVertically) {
        if (!canScrollHorizontally || Math.abs(this.dy) <= Math.abs(this.dx)) {
            return canScrollVertically && Math.abs(this.dx) > Math.abs(this.dy);
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC4682t
    public boolean onInterceptTouchEvent(@NotNull RecyclerView rv4, @NotNull MotionEvent e14) {
        Intrinsics.checkNotNullParameter(rv4, "rv");
        Intrinsics.checkNotNullParameter(e14, "e");
        int actionMasked = e14.getActionMasked();
        if (actionMasked == 0) {
            this.scrollPointerId = e14.getPointerId(0);
            this.initialTouchX = (int) (e14.getX() + 0.5f);
            this.initialTouchY = (int) (e14.getY() + 0.5f);
        } else if (actionMasked == 2) {
            int iFindPointerIndex = e14.findPointerIndex(this.scrollPointerId);
            if (iFindPointerIndex >= 0 && this.scrollState != 1) {
                int x14 = (int) (e14.getX(iFindPointerIndex) + 0.5f);
                int y14 = (int) (e14.getY(iFindPointerIndex) + 0.5f);
                this.dx = x14 - this.initialTouchX;
                this.dy = y14 - this.initialTouchY;
            }
        } else if (actionMasked == 5) {
            int actionIndex = e14.getActionIndex();
            this.scrollPointerId = e14.getPointerId(actionIndex);
            this.initialTouchX = (int) (e14.getX(actionIndex) + 0.5f);
            this.initialTouchY = (int) (e14.getY(actionIndex) + 0.5f);
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4683u
    public void onScrollStateChanged(@NotNull RecyclerView recyclerView, int newState) {
        RecyclerView.AbstractC4678p layoutManager;
        boolean zCanScrollHorizontally;
        boolean zCanScrollVertically;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        int i14 = this.scrollState;
        this.scrollState = newState;
        if (i14 == 0 && newState == 1 && (layoutManager = recyclerView.getLayoutManager()) != null && (zCanScrollHorizontally = layoutManager.canScrollHorizontally()) != (zCanScrollVertically = layoutManager.canScrollVertically()) && gestureIsNotInScrollDirection(zCanScrollHorizontally, zCanScrollVertically)) {
            recyclerView.stopScroll();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC4682t
    public void onTouchEvent(@NotNull RecyclerView rv4, @NotNull MotionEvent e14) {
        Intrinsics.checkNotNullParameter(rv4, "rv");
        Intrinsics.checkNotNullParameter(e14, "e");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC4682t
    public void onRequestDisallowInterceptTouchEvent(boolean disallowIntercept) {
    }
}
