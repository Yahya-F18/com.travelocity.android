package com.salesforce.marketingcloud.messages.iam;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.customview.widget.C3858c;
import com.salesforce.marketingcloud.C20059R;
import com.salesforce.marketingcloud.MCKeep;
import p259g3.C28834a;
import p423m3.C46023c1;

@MCKeep
@SuppressLint({"UnknownNullness"})
/* loaded from: classes11.dex */
public class SwipeDismissConstraintLayout extends ConstraintLayout {
    private static final float DRAG_SENSITIVITY = 1.0f;
    C3858c dragHelper;
    int draggingState;
    SwipeDismissListener listener;
    float minScaledFlingVelocity;
    View swipeTarget;
    private int swipeTargetId;

    @MCKeep
    public interface SwipeDismissListener {
        void onDismissed();

        void onSwipeStarted();

        void onViewSettled();
    }

    /* renamed from: com.salesforce.marketingcloud.messages.iam.SwipeDismissConstraintLayout$a */
    public class C20225a extends C3858c.c {

        /* renamed from: a */
        private int f69099a;

        public C20225a() {
        }

        /* renamed from: a */
        private boolean m58428a(View view, float f14) {
            if (Math.abs(f14) > SwipeDismissConstraintLayout.this.minScaledFlingVelocity) {
                int left = view.getLeft();
                int i14 = this.f69099a;
                if (left < i14 && f14 < 0.0f) {
                    return true;
                }
                if (left > i14 && f14 > 0.0f) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.customview.widget.C3858c.c
        public int clampViewPositionHorizontal(@NonNull View view, int i14, int i15) {
            return C28834a.m85883b(this.f69099a - view.getWidth(), i14, this.f69099a + view.getWidth());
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
            this.f69099a = (int) ((SwipeDismissConstraintLayout.this.getWidth() - view.getWidth()) * 0.5f);
            ViewParent parent = view.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            SwipeDismissListener swipeDismissListener = SwipeDismissConstraintLayout.this.listener;
            if (swipeDismissListener != null) {
                swipeDismissListener.onSwipeStarted();
            }
        }

        @Override // androidx.customview.widget.C3858c.c
        public void onViewDragStateChanged(int i14) {
            SwipeDismissConstraintLayout.this.draggingState = i14;
        }

        @Override // androidx.customview.widget.C3858c.c
        public void onViewReleased(@NonNull View view, float f14, float f15) {
            int i14;
            boolean z14;
            int width = view.getWidth();
            if (m58428a(view, f14)) {
                int x14 = (int) (this.f69099a - SwipeDismissConstraintLayout.this.getX());
                int left = view.getLeft();
                int i15 = this.f69099a;
                i14 = left < i15 ? (i15 - width) - x14 : i15 + width + x14;
                z14 = true;
            } else {
                i14 = this.f69099a;
                z14 = false;
            }
            if (SwipeDismissConstraintLayout.this.dragHelper.m16908L(i14, view.getTop())) {
                C46023c1.m145005f0(view, SwipeDismissConstraintLayout.this.new RunnableC20226b(view, z14));
            } else {
                SwipeDismissListener swipeDismissListener = SwipeDismissConstraintLayout.this.listener;
                if (swipeDismissListener != null) {
                    if (z14) {
                        swipeDismissListener.onDismissed();
                    } else {
                        swipeDismissListener.onViewSettled();
                    }
                }
            }
            SwipeDismissConstraintLayout.this.invalidate();
        }

        @Override // androidx.customview.widget.C3858c.c
        public boolean tryCaptureView(@NonNull View view, int i14) {
            return view == SwipeDismissConstraintLayout.this.swipeTarget;
        }
    }

    /* renamed from: com.salesforce.marketingcloud.messages.iam.SwipeDismissConstraintLayout$b */
    public class RunnableC20226b implements Runnable {

        /* renamed from: a */
        private final View f69101a;

        /* renamed from: b */
        private final boolean f69102b;

        public RunnableC20226b(View view, boolean z14) {
            this.f69101a = view;
            this.f69102b = z14;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3858c c3858c = SwipeDismissConstraintLayout.this.dragHelper;
            if (c3858c != null && c3858c.m16924m(true)) {
                C46023c1.m145005f0(this.f69101a, this);
                return;
            }
            SwipeDismissListener swipeDismissListener = SwipeDismissConstraintLayout.this.listener;
            if (swipeDismissListener != null) {
                if (this.f69102b) {
                    swipeDismissListener.onDismissed();
                } else {
                    swipeDismissListener.onViewSettled();
                }
            }
        }
    }

    public SwipeDismissConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context, attributeSet);
    }

    private void init(Context context, AttributeSet attributeSet) {
        if (isInEditMode()) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C20059R.styleable.SwipeDismissConstraintLayout, 0, 0);
        try {
            this.swipeTargetId = typedArrayObtainStyledAttributes.getResourceId(C20059R.styleable.SwipeDismissConstraintLayout_swipeTargetId, 0);
            typedArrayObtainStyledAttributes.recycle();
            this.dragHelper = C3858c.m16895n(this, 1.0f, new C20225a());
            this.minScaledFlingVelocity = ViewConfiguration.get(context).getScaledMinimumFlingVelocity();
        } catch (Throwable th4) {
            typedArrayObtainStyledAttributes.recycle();
            throw th4;
        }
    }

    private boolean isTarget(MotionEvent motionEvent) {
        int i14;
        View view = this.swipeTarget;
        if (view == null) {
            return false;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int rawX = (int) motionEvent.getRawX();
        int rawY = (int) motionEvent.getRawY();
        int i15 = iArr[0];
        return rawX > i15 && rawX < i15 + this.swipeTarget.getMeasuredWidth() && rawY > (i14 = iArr[1]) && rawY < i14 + this.swipeTarget.getMeasuredWidth();
    }

    public boolean isMoving() {
        int i14 = this.draggingState;
        return i14 == 1 || i14 == 2;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        this.swipeTarget = findViewById(this.swipeTargetId);
        super.onFinishInflate();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return isTarget(motionEvent) && this.dragHelper.m16909M(motionEvent);
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isTarget(motionEvent) && !isMoving()) {
            return super.onTouchEvent(motionEvent);
        }
        this.dragHelper.m16901E(motionEvent);
        return true;
    }

    public void setListener(SwipeDismissListener swipeDismissListener) {
        this.listener = swipeDismissListener;
    }

    public SwipeDismissConstraintLayout(Context context, AttributeSet attributeSet, int i14) {
        super(context, attributeSet, i14);
        init(context, attributeSet);
    }
}
