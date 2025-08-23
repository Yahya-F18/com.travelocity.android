package androidx.recyclerview.widget;

import android.R;
import android.animation.LayoutTransition;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Observable;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import androidx.annotation.NonNull;
import androidx.core.widget.C3773d;
import androidx.customview.view.AbsSavedState;
import androidx.recyclerview.C4649R;
import androidx.recyclerview.widget.C4695a;
import androidx.recyclerview.widget.C4700f;
import androidx.recyclerview.widget.C4713s;
import androidx.recyclerview.widget.C4717w;
import androidx.recyclerview.widget.C4718x;
import androidx.recyclerview.widget.RunnableC4705k;
import com.expedia.bookings.utils.Constants;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import okio.Segment;
import p053c4.C7481a;
import p308i3.C33558p;
import p397l3.C42826i;
import p423m3.C46013a;
import p423m3.C46023c1;
import p423m3.C46026d0;
import p423m3.C46034f0;
import p423m3.C46039g1;
import p423m3.InterfaceC46030e0;
import p423m3.InterfaceC46070o0;
import p438n3.C53637b;
import p438n3.C53645j;

/* loaded from: classes12.dex */
public class RecyclerView extends ViewGroup implements InterfaceC46070o0, InterfaceC46030e0 {
    static final int DEFAULT_ORIENTATION = 1;
    static final boolean DISPATCH_TEMP_DETACH = false;
    private static final float FLING_DESTRETCH_FACTOR = 4.0f;
    static final long FOREVER_NS = Long.MAX_VALUE;
    public static final int HORIZONTAL = 0;
    private static final float INFLEXION = 0.35f;
    private static final int INVALID_POINTER = -1;
    public static final int INVALID_TYPE = -1;
    private static final Class<?>[] LAYOUT_MANAGER_CONSTRUCTOR_SIGNATURE;
    static final int MAX_SCROLL_DURATION = 2000;
    public static final long NO_ID = -1;
    public static final int NO_POSITION = -1;
    private static final float SCROLL_FRICTION = 0.015f;
    public static final int SCROLL_STATE_DRAGGING = 1;
    public static final int SCROLL_STATE_IDLE = 0;
    public static final int SCROLL_STATE_SETTLING = 2;
    static final String TAG = "RecyclerView";
    public static final int TOUCH_SLOP_DEFAULT = 0;
    public static final int TOUCH_SLOP_PAGING = 1;
    static final String TRACE_BIND_VIEW_TAG = "RV OnBindView";
    static final String TRACE_CREATE_VIEW_TAG = "RV CreateView";
    private static final String TRACE_HANDLE_ADAPTER_UPDATES_TAG = "RV PartialInvalidate";
    static final String TRACE_NESTED_PREFETCH_TAG = "RV Nested Prefetch";
    private static final String TRACE_ON_DATA_SET_CHANGE_LAYOUT_TAG = "RV FullInvalidate";
    private static final String TRACE_ON_LAYOUT_TAG = "RV OnLayout";
    static final String TRACE_PREFETCH_TAG = "RV Prefetch";
    static final String TRACE_SCROLL_TAG = "RV Scroll";
    public static final int UNDEFINED_DURATION = Integer.MIN_VALUE;
    static final boolean VERBOSE_TRACING = false;
    public static final int VERTICAL = 1;
    static boolean sDebugAssertionsEnabled = false;
    static final C4661b0 sDefaultEdgeEffectFactory;
    static final Interpolator sQuinticInterpolator;
    static boolean sVerboseLoggingEnabled = false;
    C4713s mAccessibilityDelegate;
    private final AccessibilityManager mAccessibilityManager;
    AbstractC4670h mAdapter;
    C4695a mAdapterHelper;
    boolean mAdapterUpdateDuringMeasure;
    private EdgeEffect mBottomGlow;
    private InterfaceC4673k mChildDrawingOrderCallback;
    C4700f mChildHelper;
    boolean mClipToPadding;
    boolean mDataSetHasChangedAfterLayout;
    boolean mDispatchItemsChangedEvent;
    private int mDispatchScrollCounter;
    private int mEatenAccessibilityChangeFlags;

    @NonNull
    private C4674l mEdgeEffectFactory;
    boolean mEnableFastScroller;
    boolean mFirstLayoutComplete;
    RunnableC4705k mGapWorker;
    boolean mHasFixedSize;
    private boolean mIgnoreMotionEventTillDown;
    private int mInitialTouchX;
    private int mInitialTouchY;
    private int mInterceptRequestLayoutDepth;
    private InterfaceC4682t mInterceptingOnItemTouchListener;
    boolean mIsAttached;
    AbstractC4675m mItemAnimator;
    private AbstractC4675m.b mItemAnimatorListener;
    private Runnable mItemAnimatorRunner;
    final ArrayList<AbstractC4677o> mItemDecorations;
    boolean mItemsAddedOrRemoved;
    boolean mItemsChanged;
    private int mLastAutoMeasureNonExactMeasuredHeight;
    private int mLastAutoMeasureNonExactMeasuredWidth;
    private boolean mLastAutoMeasureSkippedDueToExact;
    private int mLastTouchX;
    private int mLastTouchY;
    AbstractC4678p mLayout;
    private int mLayoutOrScrollCounter;
    boolean mLayoutSuppressed;
    boolean mLayoutWasDefered;
    private EdgeEffect mLeftGlow;
    private final int mMaxFlingVelocity;
    private final int mMinFlingVelocity;
    private final int[] mMinMaxLayoutPositions;
    private final int[] mNestedOffsets;
    private final C4687y mObserver;
    private List<InterfaceC4680r> mOnChildAttachStateListeners;
    private AbstractC4681s mOnFlingListener;
    private final ArrayList<InterfaceC4682t> mOnItemTouchListeners;
    final List<AbstractC4667e0> mPendingAccessibilityImportanceChange;
    SavedState mPendingSavedState;
    private final float mPhysicalCoef;
    boolean mPostedAnimatorRunner;
    RunnableC4705k.b mPrefetchRegistry;
    private boolean mPreserveFocusAfterLayout;
    final C4685w mRecycler;
    InterfaceC4686x mRecyclerListener;
    final List<InterfaceC4686x> mRecyclerListeners;
    final int[] mReusableIntPair;
    private EdgeEffect mRightGlow;
    private float mScaledHorizontalScrollFactor;
    private float mScaledVerticalScrollFactor;
    private AbstractC4683u mScrollListener;
    private List<AbstractC4683u> mScrollListeners;
    private final int[] mScrollOffset;
    private int mScrollPointerId;
    private int mScrollState;
    private C46034f0 mScrollingChildHelper;
    final C4659a0 mState;
    final Rect mTempRect;
    private final Rect mTempRect2;
    final RectF mTempRectF;
    private EdgeEffect mTopGlow;
    private int mTouchSlop;
    final Runnable mUpdateChildViewsRunnable;
    private VelocityTracker mVelocityTracker;
    final RunnableC4665d0 mViewFlinger;
    private final C4718x.b mViewInfoProcessCallback;
    final C4718x mViewInfoStore;
    private static final int[] NESTED_SCROLLING_ATTRS = {R.attr.nestedScrollingEnabled};
    private static final float DECELERATION_RATE = (float) (Math.log(0.78d) / Math.log(0.9d));
    static final boolean FORCE_INVALIDATE_DISPLAY_LIST = false;
    static final boolean ALLOW_SIZE_IN_UNSPECIFIED_SPEC = true;
    static final boolean POST_UPDATES_ON_ANIMATION = true;
    static final boolean ALLOW_THREAD_GAP_WORK = true;
    private static final boolean FORCE_ABS_FOCUS_SEARCH_DIRECTION = false;
    private static final boolean IGNORE_DETACHED_FOCUSED_CHILD = false;

    /* renamed from: androidx.recyclerview.widget.RecyclerView$a */
    public class RunnableC4658a implements Runnable {
        public RunnableC4658a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RecyclerView recyclerView = RecyclerView.this;
            if (!recyclerView.mFirstLayoutComplete || recyclerView.isLayoutRequested()) {
                return;
            }
            RecyclerView recyclerView2 = RecyclerView.this;
            if (!recyclerView2.mIsAttached) {
                recyclerView2.requestLayout();
            } else if (recyclerView2.mLayoutSuppressed) {
                recyclerView2.mLayoutWasDefered = true;
            } else {
                recyclerView2.consumePendingUpdateOperations();
            }
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$a0 */
    public static class C4659a0 {

        /* renamed from: b */
        public SparseArray<Object> f25717b;

        /* renamed from: m */
        public int f25728m;

        /* renamed from: n */
        public long f25729n;

        /* renamed from: o */
        public int f25730o;

        /* renamed from: p */
        public int f25731p;

        /* renamed from: q */
        public int f25732q;

        /* renamed from: a */
        public int f25716a = -1;

        /* renamed from: c */
        public int f25718c = 0;

        /* renamed from: d */
        public int f25719d = 0;

        /* renamed from: e */
        public int f25720e = 1;

        /* renamed from: f */
        public int f25721f = 0;

        /* renamed from: g */
        public boolean f25722g = false;

        /* renamed from: h */
        public boolean f25723h = false;

        /* renamed from: i */
        public boolean f25724i = false;

        /* renamed from: j */
        public boolean f25725j = false;

        /* renamed from: k */
        public boolean f25726k = false;

        /* renamed from: l */
        public boolean f25727l = false;

        /* renamed from: a */
        public void m22198a(int i14) {
            if ((this.f25720e & i14) != 0) {
                return;
            }
            throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i14) + " but it is " + Integer.toBinaryString(this.f25720e));
        }

        /* renamed from: b */
        public int m22199b() {
            return this.f25723h ? this.f25718c - this.f25719d : this.f25721f;
        }

        /* renamed from: c */
        public int m22200c() {
            return this.f25716a;
        }

        /* renamed from: d */
        public boolean m22201d() {
            return this.f25716a != -1;
        }

        /* renamed from: e */
        public boolean m22202e() {
            return this.f25723h;
        }

        /* renamed from: f */
        public void m22203f(AbstractC4670h abstractC4670h) {
            this.f25720e = 1;
            this.f25721f = abstractC4670h.getItemCount();
            this.f25723h = false;
            this.f25724i = false;
            this.f25725j = false;
        }

        /* renamed from: g */
        public boolean m22204g() {
            return this.f25727l;
        }

        public String toString() {
            return "State{mTargetPosition=" + this.f25716a + ", mData=" + this.f25717b + ", mItemCount=" + this.f25721f + ", mIsMeasuring=" + this.f25725j + ", mPreviousLayoutItemCount=" + this.f25718c + ", mDeletedInvisibleItemCountSincePreviousLayout=" + this.f25719d + ", mStructureChanged=" + this.f25722g + ", mInPreLayout=" + this.f25723h + ", mRunSimpleAnimations=" + this.f25726k + ", mRunPredictiveAnimations=" + this.f25727l + '}';
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$b */
    public class RunnableC4660b implements Runnable {
        public RunnableC4660b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC4675m abstractC4675m = RecyclerView.this.mItemAnimator;
            if (abstractC4675m != null) {
                abstractC4675m.runPendingAnimations();
            }
            RecyclerView.this.mPostedAnimatorRunner = false;
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$b0 */
    public static class C4661b0 extends C4674l {
        @Override // androidx.recyclerview.widget.RecyclerView.C4674l
        @NonNull
        /* renamed from: a */
        public EdgeEffect mo22205a(@NonNull RecyclerView recyclerView, int i14) {
            return new EdgeEffect(recyclerView.getContext());
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$c */
    public class InterpolatorC4662c implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f14) {
            float f15 = f14 - 1.0f;
            return (f15 * f15 * f15 * f15 * f15) + 1.0f;
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$c0 */
    public static abstract class AbstractC4663c0 {
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$d */
    public class C4664d implements C4718x.b {
        public C4664d() {
        }

        @Override // androidx.recyclerview.widget.C4718x.b
        /* renamed from: a */
        public void mo22206a(AbstractC4667e0 abstractC4667e0, AbstractC4675m.c cVar, AbstractC4675m.c cVar2) {
            RecyclerView.this.animateAppearance(abstractC4667e0, cVar, cVar2);
        }

        @Override // androidx.recyclerview.widget.C4718x.b
        /* renamed from: b */
        public void mo22207b(AbstractC4667e0 abstractC4667e0) {
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.mLayout.removeAndRecycleView(abstractC4667e0.itemView, recyclerView.mRecycler);
        }

        @Override // androidx.recyclerview.widget.C4718x.b
        /* renamed from: c */
        public void mo22208c(AbstractC4667e0 abstractC4667e0, @NonNull AbstractC4675m.c cVar, AbstractC4675m.c cVar2) {
            RecyclerView.this.mRecycler.m22295O(abstractC4667e0);
            RecyclerView.this.animateDisappearance(abstractC4667e0, cVar, cVar2);
        }

        @Override // androidx.recyclerview.widget.C4718x.b
        /* renamed from: d */
        public void mo22209d(AbstractC4667e0 abstractC4667e0, @NonNull AbstractC4675m.c cVar, @NonNull AbstractC4675m.c cVar2) {
            abstractC4667e0.setIsRecyclable(false);
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.mDataSetHasChangedAfterLayout) {
                if (recyclerView.mItemAnimator.animateChange(abstractC4667e0, abstractC4667e0, cVar, cVar2)) {
                    RecyclerView.this.postAnimationRunner();
                }
            } else if (recyclerView.mItemAnimator.animatePersistence(abstractC4667e0, cVar, cVar2)) {
                RecyclerView.this.postAnimationRunner();
            }
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$d0 */
    public class RunnableC4665d0 implements Runnable {

        /* renamed from: d */
        public int f25735d;

        /* renamed from: e */
        public int f25736e;

        /* renamed from: f */
        public OverScroller f25737f;

        /* renamed from: g */
        public Interpolator f25738g;

        /* renamed from: h */
        public boolean f25739h;

        /* renamed from: i */
        public boolean f25740i;

        public RunnableC4665d0() {
            Interpolator interpolator = RecyclerView.sQuinticInterpolator;
            this.f25738g = interpolator;
            this.f25739h = false;
            this.f25740i = false;
            this.f25737f = new OverScroller(RecyclerView.this.getContext(), interpolator);
        }

        /* renamed from: a */
        public final int m22210a(int i14, int i15) {
            int iAbs = Math.abs(i14);
            int iAbs2 = Math.abs(i15);
            boolean z14 = iAbs > iAbs2;
            RecyclerView recyclerView = RecyclerView.this;
            int width = z14 ? recyclerView.getWidth() : recyclerView.getHeight();
            if (!z14) {
                iAbs = iAbs2;
            }
            return Math.min((int) (((iAbs / width) + 1.0f) * 300.0f), RecyclerView.MAX_SCROLL_DURATION);
        }

        /* renamed from: b */
        public void m22211b(int i14, int i15) {
            RecyclerView.this.setScrollState(2);
            this.f25736e = 0;
            this.f25735d = 0;
            Interpolator interpolator = this.f25738g;
            Interpolator interpolator2 = RecyclerView.sQuinticInterpolator;
            if (interpolator != interpolator2) {
                this.f25738g = interpolator2;
                this.f25737f = new OverScroller(RecyclerView.this.getContext(), interpolator2);
            }
            this.f25737f.fling(0, 0, i14, i15, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
            m22213d();
        }

        /* renamed from: c */
        public final void m22212c() {
            RecyclerView.this.removeCallbacks(this);
            C46023c1.m145005f0(RecyclerView.this, this);
        }

        /* renamed from: d */
        public void m22213d() {
            if (this.f25739h) {
                this.f25740i = true;
            } else {
                m22212c();
            }
        }

        /* renamed from: e */
        public void m22214e(int i14, int i15, int i16, Interpolator interpolator) {
            if (i16 == Integer.MIN_VALUE) {
                i16 = m22210a(i14, i15);
            }
            int i17 = i16;
            if (interpolator == null) {
                interpolator = RecyclerView.sQuinticInterpolator;
            }
            if (this.f25738g != interpolator) {
                this.f25738g = interpolator;
                this.f25737f = new OverScroller(RecyclerView.this.getContext(), interpolator);
            }
            this.f25736e = 0;
            this.f25735d = 0;
            RecyclerView.this.setScrollState(2);
            this.f25737f.startScroll(0, 0, i14, i15, i17);
            m22213d();
        }

        /* renamed from: f */
        public void m22215f() {
            RecyclerView.this.removeCallbacks(this);
            this.f25737f.abortAnimation();
        }

        @Override // java.lang.Runnable
        public void run() {
            int i14;
            int i15;
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.mLayout == null) {
                m22215f();
                return;
            }
            this.f25740i = false;
            this.f25739h = true;
            recyclerView.consumePendingUpdateOperations();
            OverScroller overScroller = this.f25737f;
            if (overScroller.computeScrollOffset()) {
                int currX = overScroller.getCurrX();
                int currY = overScroller.getCurrY();
                int i16 = currX - this.f25735d;
                int i17 = currY - this.f25736e;
                this.f25735d = currX;
                this.f25736e = currY;
                int iConsumeFlingInHorizontalStretch = RecyclerView.this.consumeFlingInHorizontalStretch(i16);
                int iConsumeFlingInVerticalStretch = RecyclerView.this.consumeFlingInVerticalStretch(i17);
                RecyclerView recyclerView2 = RecyclerView.this;
                int[] iArr = recyclerView2.mReusableIntPair;
                iArr[0] = 0;
                iArr[1] = 0;
                if (recyclerView2.dispatchNestedPreScroll(iConsumeFlingInHorizontalStretch, iConsumeFlingInVerticalStretch, iArr, null, 1)) {
                    int[] iArr2 = RecyclerView.this.mReusableIntPair;
                    iConsumeFlingInHorizontalStretch -= iArr2[0];
                    iConsumeFlingInVerticalStretch -= iArr2[1];
                }
                if (RecyclerView.this.getOverScrollMode() != 2) {
                    RecyclerView.this.considerReleasingGlowsOnScroll(iConsumeFlingInHorizontalStretch, iConsumeFlingInVerticalStretch);
                }
                RecyclerView recyclerView3 = RecyclerView.this;
                if (recyclerView3.mAdapter != null) {
                    int[] iArr3 = recyclerView3.mReusableIntPair;
                    iArr3[0] = 0;
                    iArr3[1] = 0;
                    recyclerView3.scrollStep(iConsumeFlingInHorizontalStretch, iConsumeFlingInVerticalStretch, iArr3);
                    RecyclerView recyclerView4 = RecyclerView.this;
                    int[] iArr4 = recyclerView4.mReusableIntPair;
                    int i18 = iArr4[0];
                    int i19 = iArr4[1];
                    iConsumeFlingInHorizontalStretch -= i18;
                    iConsumeFlingInVerticalStretch -= i19;
                    AbstractC4688z abstractC4688z = recyclerView4.mLayout.mSmoothScroller;
                    if (abstractC4688z != null && !abstractC4688z.isPendingInitialRun() && abstractC4688z.isRunning()) {
                        int iM22199b = RecyclerView.this.mState.m22199b();
                        if (iM22199b == 0) {
                            abstractC4688z.stop();
                        } else if (abstractC4688z.getTargetPosition() >= iM22199b) {
                            abstractC4688z.setTargetPosition(iM22199b - 1);
                            abstractC4688z.onAnimation(i18, i19);
                        } else {
                            abstractC4688z.onAnimation(i18, i19);
                        }
                    }
                    i15 = i19;
                    i14 = i18;
                } else {
                    i14 = 0;
                    i15 = 0;
                }
                int i24 = iConsumeFlingInHorizontalStretch;
                int i25 = iConsumeFlingInVerticalStretch;
                if (!RecyclerView.this.mItemDecorations.isEmpty()) {
                    RecyclerView.this.invalidate();
                }
                RecyclerView recyclerView5 = RecyclerView.this;
                int[] iArr5 = recyclerView5.mReusableIntPair;
                iArr5[0] = 0;
                iArr5[1] = 0;
                recyclerView5.dispatchNestedScroll(i14, i15, i24, i25, null, 1, iArr5);
                RecyclerView recyclerView6 = RecyclerView.this;
                int[] iArr6 = recyclerView6.mReusableIntPair;
                int i26 = i24 - iArr6[0];
                int i27 = i25 - iArr6[1];
                if (i14 != 0 || i15 != 0) {
                    recyclerView6.dispatchOnScrolled(i14, i15);
                }
                if (!RecyclerView.this.awakenScrollBars()) {
                    RecyclerView.this.invalidate();
                }
                boolean z14 = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i26 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i27 != 0));
                AbstractC4688z abstractC4688z2 = RecyclerView.this.mLayout.mSmoothScroller;
                if ((abstractC4688z2 == null || !abstractC4688z2.isPendingInitialRun()) && z14) {
                    if (RecyclerView.this.getOverScrollMode() != 2) {
                        int currVelocity = (int) overScroller.getCurrVelocity();
                        int i28 = i26 < 0 ? -currVelocity : i26 > 0 ? currVelocity : 0;
                        if (i27 < 0) {
                            currVelocity = -currVelocity;
                        } else if (i27 <= 0) {
                            currVelocity = 0;
                        }
                        RecyclerView.this.absorbGlows(i28, currVelocity);
                    }
                    if (RecyclerView.ALLOW_THREAD_GAP_WORK) {
                        RecyclerView.this.mPrefetchRegistry.m22557b();
                    }
                } else {
                    m22213d();
                    RecyclerView recyclerView7 = RecyclerView.this;
                    RunnableC4705k runnableC4705k = recyclerView7.mGapWorker;
                    if (runnableC4705k != null) {
                        runnableC4705k.m22551f(recyclerView7, i14, i15);
                    }
                }
            }
            AbstractC4688z abstractC4688z3 = RecyclerView.this.mLayout.mSmoothScroller;
            if (abstractC4688z3 != null && abstractC4688z3.isPendingInitialRun()) {
                abstractC4688z3.onAnimation(0, 0);
            }
            this.f25739h = false;
            if (this.f25740i) {
                m22212c();
            } else {
                RecyclerView.this.setScrollState(0);
                RecyclerView.this.stopNestedScroll(1);
            }
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$e */
    public class C4666e implements C4700f.b {
        public C4666e() {
        }

        @Override // androidx.recyclerview.widget.C4700f.b
        /* renamed from: a */
        public View mo22216a(int i14) {
            return RecyclerView.this.getChildAt(i14);
        }

        @Override // androidx.recyclerview.widget.C4700f.b
        /* renamed from: b */
        public void mo22217b(View view) {
            AbstractC4667e0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (childViewHolderInt != null) {
                childViewHolderInt.onEnteredHiddenState(RecyclerView.this);
            }
        }

        @Override // androidx.recyclerview.widget.C4700f.b
        /* renamed from: c */
        public int mo22218c() {
            return RecyclerView.this.getChildCount();
        }

        @Override // androidx.recyclerview.widget.C4700f.b
        /* renamed from: d */
        public AbstractC4667e0 mo22219d(View view) {
            return RecyclerView.getChildViewHolderInt(view);
        }

        @Override // androidx.recyclerview.widget.C4700f.b
        /* renamed from: e */
        public void mo22220e(View view, int i14) {
            RecyclerView.this.addView(view, i14);
            RecyclerView.this.dispatchChildAttached(view);
        }

        @Override // androidx.recyclerview.widget.C4700f.b
        /* renamed from: f */
        public void mo22221f() {
            int iMo22218c = mo22218c();
            for (int i14 = 0; i14 < iMo22218c; i14++) {
                View viewMo22216a = mo22216a(i14);
                RecyclerView.this.dispatchChildDetached(viewMo22216a);
                viewMo22216a.clearAnimation();
            }
            RecyclerView.this.removeAllViews();
        }

        @Override // androidx.recyclerview.widget.C4700f.b
        /* renamed from: g */
        public void mo22222g(View view, int i14, ViewGroup.LayoutParams layoutParams) {
            AbstractC4667e0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (childViewHolderInt != null) {
                if (!childViewHolderInt.isTmpDetached() && !childViewHolderInt.shouldIgnore()) {
                    throw new IllegalArgumentException("Called attach on a child which is not detached: " + childViewHolderInt + RecyclerView.this.exceptionLabel());
                }
                if (RecyclerView.sVerboseLoggingEnabled) {
                    Log.d(RecyclerView.TAG, "reAttach " + childViewHolderInt);
                }
                childViewHolderInt.clearTmpDetachFlag();
            } else if (RecyclerView.sDebugAssertionsEnabled) {
                throw new IllegalArgumentException("No ViewHolder found for child: " + view + ", index: " + i14 + RecyclerView.this.exceptionLabel());
            }
            RecyclerView.this.attachViewToParent(view, i14, layoutParams);
        }

        @Override // androidx.recyclerview.widget.C4700f.b
        /* renamed from: h */
        public void mo22223h(int i14) {
            View viewMo22216a = mo22216a(i14);
            if (viewMo22216a != null) {
                AbstractC4667e0 childViewHolderInt = RecyclerView.getChildViewHolderInt(viewMo22216a);
                if (childViewHolderInt != null) {
                    if (childViewHolderInt.isTmpDetached() && !childViewHolderInt.shouldIgnore()) {
                        throw new IllegalArgumentException("called detach on an already detached child " + childViewHolderInt + RecyclerView.this.exceptionLabel());
                    }
                    if (RecyclerView.sVerboseLoggingEnabled) {
                        Log.d(RecyclerView.TAG, "tmpDetach " + childViewHolderInt);
                    }
                    childViewHolderInt.addFlags(256);
                }
            } else if (RecyclerView.sDebugAssertionsEnabled) {
                throw new IllegalArgumentException("No view at offset " + i14 + RecyclerView.this.exceptionLabel());
            }
            RecyclerView.this.detachViewFromParent(i14);
        }

        @Override // androidx.recyclerview.widget.C4700f.b
        /* renamed from: i */
        public int mo22224i(View view) {
            return RecyclerView.this.indexOfChild(view);
        }

        @Override // androidx.recyclerview.widget.C4700f.b
        /* renamed from: j */
        public void mo22225j(View view) {
            AbstractC4667e0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (childViewHolderInt != null) {
                childViewHolderInt.onLeftHiddenState(RecyclerView.this);
            }
        }

        @Override // androidx.recyclerview.widget.C4700f.b
        /* renamed from: k */
        public void mo22226k(int i14) {
            View childAt = RecyclerView.this.getChildAt(i14);
            if (childAt != null) {
                RecyclerView.this.dispatchChildDetached(childAt);
                childAt.clearAnimation();
            }
            RecyclerView.this.removeViewAt(i14);
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$e0 */
    public static abstract class AbstractC4667e0 {
        static final int FLAG_ADAPTER_FULLUPDATE = 1024;
        static final int FLAG_ADAPTER_POSITION_UNKNOWN = 512;
        static final int FLAG_APPEARED_IN_PRE_LAYOUT = 4096;
        static final int FLAG_BOUNCED_FROM_HIDDEN_LIST = 8192;
        static final int FLAG_BOUND = 1;
        static final int FLAG_IGNORE = 128;
        static final int FLAG_INVALID = 4;
        static final int FLAG_MOVED = 2048;
        static final int FLAG_NOT_RECYCLABLE = 16;
        static final int FLAG_REMOVED = 8;
        static final int FLAG_RETURNED_FROM_SCRAP = 32;
        static final int FLAG_TMP_DETACHED = 256;
        static final int FLAG_UPDATE = 2;
        private static final List<Object> FULLUPDATE_PAYLOADS = Collections.EMPTY_LIST;
        static final int PENDING_ACCESSIBILITY_STATE_NOT_SET = -1;

        @NonNull
        public final View itemView;
        AbstractC4670h<? extends AbstractC4667e0> mBindingAdapter;
        int mFlags;
        WeakReference<RecyclerView> mNestedRecyclerView;
        RecyclerView mOwnerRecyclerView;
        int mPosition = -1;
        int mOldPosition = -1;
        long mItemId = -1;
        int mItemViewType = -1;
        int mPreLayoutPosition = -1;
        AbstractC4667e0 mShadowedHolder = null;
        AbstractC4667e0 mShadowingHolder = null;
        List<Object> mPayloads = null;
        List<Object> mUnmodifiedPayloads = null;
        private int mIsRecyclableCount = 0;
        C4685w mScrapContainer = null;
        boolean mInChangeScrap = false;
        private int mWasImportantForAccessibilityBeforeHidden = 0;
        int mPendingAccessibilityState = -1;

        public AbstractC4667e0(@NonNull View view) {
            if (view == null) {
                throw new IllegalArgumentException("itemView may not be null");
            }
            this.itemView = view;
        }

        private void createPayloadsIfNeeded() {
            if (this.mPayloads == null) {
                ArrayList arrayList = new ArrayList();
                this.mPayloads = arrayList;
                this.mUnmodifiedPayloads = Collections.unmodifiableList(arrayList);
            }
        }

        public void addChangePayload(Object obj) {
            if (obj == null) {
                addFlags(1024);
            } else if ((1024 & this.mFlags) == 0) {
                createPayloadsIfNeeded();
                this.mPayloads.add(obj);
            }
        }

        public void addFlags(int i14) {
            this.mFlags = i14 | this.mFlags;
        }

        public void clearOldPosition() {
            this.mOldPosition = -1;
            this.mPreLayoutPosition = -1;
        }

        public void clearPayload() {
            List<Object> list = this.mPayloads;
            if (list != null) {
                list.clear();
            }
            this.mFlags &= -1025;
        }

        public void clearReturnedFromScrapFlag() {
            this.mFlags &= -33;
        }

        public void clearTmpDetachFlag() {
            this.mFlags &= -257;
        }

        public boolean doesTransientStatePreventRecycling() {
            return (this.mFlags & 16) == 0 && C46023c1.m144983P(this.itemView);
        }

        public void flagRemovedAndOffsetPosition(int i14, int i15, boolean z14) {
            addFlags(8);
            offsetPosition(i15, z14);
            this.mPosition = i14;
        }

        public final int getAbsoluteAdapterPosition() {
            RecyclerView recyclerView = this.mOwnerRecyclerView;
            if (recyclerView == null) {
                return -1;
            }
            return recyclerView.getAdapterPositionInRecyclerView(this);
        }

        @Deprecated
        public final int getAdapterPosition() {
            return getBindingAdapterPosition();
        }

        public final AbstractC4670h<? extends AbstractC4667e0> getBindingAdapter() {
            return this.mBindingAdapter;
        }

        public final int getBindingAdapterPosition() {
            RecyclerView recyclerView;
            AbstractC4670h adapter;
            int adapterPositionInRecyclerView;
            if (this.mBindingAdapter == null || (recyclerView = this.mOwnerRecyclerView) == null || (adapter = recyclerView.getAdapter()) == null || (adapterPositionInRecyclerView = this.mOwnerRecyclerView.getAdapterPositionInRecyclerView(this)) == -1) {
                return -1;
            }
            return adapter.findRelativeAdapterPositionIn(this.mBindingAdapter, this, adapterPositionInRecyclerView);
        }

        public final long getItemId() {
            return this.mItemId;
        }

        public final int getItemViewType() {
            return this.mItemViewType;
        }

        public final int getLayoutPosition() {
            int i14 = this.mPreLayoutPosition;
            return i14 == -1 ? this.mPosition : i14;
        }

        public final int getOldPosition() {
            return this.mOldPosition;
        }

        @Deprecated
        public final int getPosition() {
            int i14 = this.mPreLayoutPosition;
            return i14 == -1 ? this.mPosition : i14;
        }

        public List<Object> getUnmodifiedPayloads() {
            if ((this.mFlags & 1024) != 0) {
                return FULLUPDATE_PAYLOADS;
            }
            List<Object> list = this.mPayloads;
            return (list == null || list.size() == 0) ? FULLUPDATE_PAYLOADS : this.mUnmodifiedPayloads;
        }

        public boolean hasAnyOfTheFlags(int i14) {
            return (this.mFlags & i14) != 0;
        }

        public boolean isAdapterPositionUnknown() {
            return (this.mFlags & 512) != 0 || isInvalid();
        }

        public boolean isAttachedToTransitionOverlay() {
            return (this.itemView.getParent() == null || this.itemView.getParent() == this.mOwnerRecyclerView) ? false : true;
        }

        public boolean isBound() {
            return (this.mFlags & 1) != 0;
        }

        public boolean isInvalid() {
            return (this.mFlags & 4) != 0;
        }

        public final boolean isRecyclable() {
            return (this.mFlags & 16) == 0 && !C46023c1.m144983P(this.itemView);
        }

        public boolean isRemoved() {
            return (this.mFlags & 8) != 0;
        }

        public boolean isScrap() {
            return this.mScrapContainer != null;
        }

        public boolean isTmpDetached() {
            return (this.mFlags & 256) != 0;
        }

        public boolean isUpdated() {
            return (this.mFlags & 2) != 0;
        }

        public boolean needsUpdate() {
            return (this.mFlags & 2) != 0;
        }

        public void offsetPosition(int i14, boolean z14) {
            if (this.mOldPosition == -1) {
                this.mOldPosition = this.mPosition;
            }
            if (this.mPreLayoutPosition == -1) {
                this.mPreLayoutPosition = this.mPosition;
            }
            if (z14) {
                this.mPreLayoutPosition += i14;
            }
            this.mPosition += i14;
            if (this.itemView.getLayoutParams() != null) {
                ((C4679q) this.itemView.getLayoutParams()).f25762f = true;
            }
        }

        public void onEnteredHiddenState(RecyclerView recyclerView) {
            int i14 = this.mPendingAccessibilityState;
            if (i14 != -1) {
                this.mWasImportantForAccessibilityBeforeHidden = i14;
            } else {
                this.mWasImportantForAccessibilityBeforeHidden = C46023c1.m145040x(this.itemView);
            }
            recyclerView.setChildImportantForAccessibilityInternal(this, 4);
        }

        public void onLeftHiddenState(RecyclerView recyclerView) {
            recyclerView.setChildImportantForAccessibilityInternal(this, this.mWasImportantForAccessibilityBeforeHidden);
            this.mWasImportantForAccessibilityBeforeHidden = 0;
        }

        public void resetInternal() {
            if (RecyclerView.sDebugAssertionsEnabled && isTmpDetached()) {
                throw new IllegalStateException("Attempting to reset temp-detached ViewHolder: " + this + ". ViewHolders should be fully detached before resetting.");
            }
            this.mFlags = 0;
            this.mPosition = -1;
            this.mOldPosition = -1;
            this.mItemId = -1L;
            this.mPreLayoutPosition = -1;
            this.mIsRecyclableCount = 0;
            this.mShadowedHolder = null;
            this.mShadowingHolder = null;
            clearPayload();
            this.mWasImportantForAccessibilityBeforeHidden = 0;
            this.mPendingAccessibilityState = -1;
            RecyclerView.clearNestedRecyclerViewIfNotNested(this);
        }

        public void saveOldPosition() {
            if (this.mOldPosition == -1) {
                this.mOldPosition = this.mPosition;
            }
        }

        public void setFlags(int i14, int i15) {
            this.mFlags = (i14 & i15) | (this.mFlags & (~i15));
        }

        public final void setIsRecyclable(boolean z14) {
            int i14 = this.mIsRecyclableCount;
            int i15 = z14 ? i14 - 1 : i14 + 1;
            this.mIsRecyclableCount = i15;
            if (i15 < 0) {
                this.mIsRecyclableCount = 0;
                if (RecyclerView.sDebugAssertionsEnabled) {
                    throw new RuntimeException("isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
                }
                Log.e("View", "isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
            } else if (!z14 && i15 == 1) {
                this.mFlags |= 16;
            } else if (z14 && i15 == 0) {
                this.mFlags &= -17;
            }
            if (RecyclerView.sVerboseLoggingEnabled) {
                Log.d(RecyclerView.TAG, "setIsRecyclable val:" + z14 + ":" + this);
            }
        }

        public void setScrapContainer(C4685w c4685w, boolean z14) {
            this.mScrapContainer = c4685w;
            this.mInChangeScrap = z14;
        }

        public boolean shouldBeKeptAsChild() {
            return (this.mFlags & 16) != 0;
        }

        public boolean shouldIgnore() {
            return (this.mFlags & 128) != 0;
        }

        public void stopIgnoring() {
            this.mFlags &= -129;
        }

        public String toString() {
            StringBuilder sb4 = new StringBuilder((getClass().isAnonymousClass() ? "ViewHolder" : getClass().getSimpleName()) + "{" + Integer.toHexString(hashCode()) + " position=" + this.mPosition + " id=" + this.mItemId + ", oldPos=" + this.mOldPosition + ", pLpos:" + this.mPreLayoutPosition);
            if (isScrap()) {
                sb4.append(" scrap ");
                sb4.append(this.mInChangeScrap ? "[changeScrap]" : "[attachedScrap]");
            }
            if (isInvalid()) {
                sb4.append(" invalid");
            }
            if (!isBound()) {
                sb4.append(" unbound");
            }
            if (needsUpdate()) {
                sb4.append(" update");
            }
            if (isRemoved()) {
                sb4.append(" removed");
            }
            if (shouldIgnore()) {
                sb4.append(" ignored");
            }
            if (isTmpDetached()) {
                sb4.append(" tmpDetached");
            }
            if (!isRecyclable()) {
                sb4.append(" not recyclable(" + this.mIsRecyclableCount + ")");
            }
            if (isAdapterPositionUnknown()) {
                sb4.append(" undefined adapter position");
            }
            if (this.itemView.getParent() == null) {
                sb4.append(" no parent");
            }
            sb4.append("}");
            return sb4.toString();
        }

        public void unScrap() {
            this.mScrapContainer.m22295O(this);
        }

        public boolean wasReturnedFromScrap() {
            return (this.mFlags & 32) != 0;
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$f */
    public class C4668f implements C4695a.a {
        public C4668f() {
        }

        @Override // androidx.recyclerview.widget.C4695a.a
        /* renamed from: a */
        public void mo22227a(int i14, int i15) {
            RecyclerView.this.offsetPositionRecordsForMove(i14, i15);
            RecyclerView.this.mItemsAddedOrRemoved = true;
        }

        @Override // androidx.recyclerview.widget.C4695a.a
        /* renamed from: b */
        public void mo22228b(C4695a.b bVar) {
            m22235i(bVar);
        }

        @Override // androidx.recyclerview.widget.C4695a.a
        /* renamed from: c */
        public void mo22229c(C4695a.b bVar) {
            m22235i(bVar);
        }

        @Override // androidx.recyclerview.widget.C4695a.a
        /* renamed from: d */
        public AbstractC4667e0 mo22230d(int i14) {
            AbstractC4667e0 abstractC4667e0FindViewHolderForPosition = RecyclerView.this.findViewHolderForPosition(i14, true);
            if (abstractC4667e0FindViewHolderForPosition == null) {
                return null;
            }
            if (!RecyclerView.this.mChildHelper.m22487n(abstractC4667e0FindViewHolderForPosition.itemView)) {
                return abstractC4667e0FindViewHolderForPosition;
            }
            if (RecyclerView.sVerboseLoggingEnabled) {
                Log.d(RecyclerView.TAG, "assuming view holder cannot be find because it is hidden");
            }
            return null;
        }

        @Override // androidx.recyclerview.widget.C4695a.a
        /* renamed from: e */
        public void mo22231e(int i14, int i15) {
            RecyclerView.this.offsetPositionRecordsForInsert(i14, i15);
            RecyclerView.this.mItemsAddedOrRemoved = true;
        }

        @Override // androidx.recyclerview.widget.C4695a.a
        /* renamed from: f */
        public void mo22232f(int i14, int i15) {
            RecyclerView.this.offsetPositionRecordsForRemove(i14, i15, true);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.mItemsAddedOrRemoved = true;
            recyclerView.mState.f25719d += i15;
        }

        @Override // androidx.recyclerview.widget.C4695a.a
        /* renamed from: g */
        public void mo22233g(int i14, int i15) {
            RecyclerView.this.offsetPositionRecordsForRemove(i14, i15, false);
            RecyclerView.this.mItemsAddedOrRemoved = true;
        }

        @Override // androidx.recyclerview.widget.C4695a.a
        /* renamed from: h */
        public void mo22234h(int i14, int i15, Object obj) {
            RecyclerView.this.viewRangeUpdate(i14, i15, obj);
            RecyclerView.this.mItemsChanged = true;
        }

        /* renamed from: i */
        public void m22235i(C4695a.b bVar) {
            int i14 = bVar.f25851a;
            if (i14 == 1) {
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.mLayout.onItemsAdded(recyclerView, bVar.f25852b, bVar.f25854d);
                return;
            }
            if (i14 == 2) {
                RecyclerView recyclerView2 = RecyclerView.this;
                recyclerView2.mLayout.onItemsRemoved(recyclerView2, bVar.f25852b, bVar.f25854d);
            } else if (i14 == 4) {
                RecyclerView recyclerView3 = RecyclerView.this;
                recyclerView3.mLayout.onItemsUpdated(recyclerView3, bVar.f25852b, bVar.f25854d, bVar.f25853c);
            } else {
                if (i14 != 8) {
                    return;
                }
                RecyclerView recyclerView4 = RecyclerView.this;
                recyclerView4.mLayout.onItemsMoved(recyclerView4, bVar.f25852b, bVar.f25854d, 1);
            }
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$g */
    public static /* synthetic */ class C4669g {

        /* renamed from: a */
        public static final /* synthetic */ int[] f25744a;

        static {
            int[] iArr = new int[AbstractC4670h.a.values().length];
            f25744a = iArr;
            try {
                iArr[AbstractC4670h.a.PREVENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f25744a[AbstractC4670h.a.PREVENT_WHEN_EMPTY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$h */
    public static abstract class AbstractC4670h<VH extends AbstractC4667e0> {
        private final C4671i mObservable = new C4671i();
        private boolean mHasStableIds = false;
        private a mStateRestorationPolicy = a.ALLOW;

        /* renamed from: androidx.recyclerview.widget.RecyclerView$h$a */
        public enum a {
            ALLOW,
            PREVENT_WHEN_EMPTY,
            PREVENT
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void bindViewHolder(@NonNull VH vh4, int i14) {
            boolean z14 = vh4.mBindingAdapter == null;
            if (z14) {
                vh4.mPosition = i14;
                if (hasStableIds()) {
                    vh4.mItemId = getItemId(i14);
                }
                vh4.setFlags(1, 519);
                C33558p.m99682a(RecyclerView.TRACE_BIND_VIEW_TAG);
            }
            vh4.mBindingAdapter = this;
            if (RecyclerView.sDebugAssertionsEnabled) {
                if (vh4.itemView.getParent() == null && C46023c1.m144985R(vh4.itemView) != vh4.isTmpDetached()) {
                    throw new IllegalStateException("Temp-detached state out of sync with reality. holder.isTmpDetached(): " + vh4.isTmpDetached() + ", attached to window: " + C46023c1.m144985R(vh4.itemView) + ", holder: " + vh4);
                }
                if (vh4.itemView.getParent() == null && C46023c1.m144985R(vh4.itemView)) {
                    throw new IllegalStateException("Attempting to bind attached holder with no parent (AKA temp detached): " + vh4);
                }
            }
            onBindViewHolder(vh4, i14, vh4.getUnmodifiedPayloads());
            if (z14) {
                vh4.clearPayload();
                ViewGroup.LayoutParams layoutParams = vh4.itemView.getLayoutParams();
                if (layoutParams instanceof C4679q) {
                    ((C4679q) layoutParams).f25762f = true;
                }
                C33558p.m99683b();
            }
        }

        public boolean canRestoreState() {
            int i14 = C4669g.f25744a[this.mStateRestorationPolicy.ordinal()];
            return i14 != 1 && (i14 != 2 || getItemCount() > 0);
        }

        @NonNull
        public final VH createViewHolder(@NonNull ViewGroup viewGroup, int i14) {
            try {
                C33558p.m99682a(RecyclerView.TRACE_CREATE_VIEW_TAG);
                VH vh4 = (VH) onCreateViewHolder(viewGroup, i14);
                if (vh4.itemView.getParent() != null) {
                    throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
                }
                vh4.mItemViewType = i14;
                return vh4;
            } finally {
                C33558p.m99683b();
            }
        }

        public int findRelativeAdapterPositionIn(@NonNull AbstractC4670h<? extends AbstractC4667e0> abstractC4670h, @NonNull AbstractC4667e0 abstractC4667e0, int i14) {
            if (abstractC4670h == this) {
                return i14;
            }
            return -1;
        }

        public abstract int getItemCount();

        public long getItemId(int i14) {
            return -1L;
        }

        public int getItemViewType(int i14) {
            return 0;
        }

        @NonNull
        public final a getStateRestorationPolicy() {
            return this.mStateRestorationPolicy;
        }

        public final boolean hasObservers() {
            return this.mObservable.m22236a();
        }

        public final boolean hasStableIds() {
            return this.mHasStableIds;
        }

        public final void notifyDataSetChanged() {
            this.mObservable.m22237b();
        }

        public final void notifyItemChanged(int i14) {
            this.mObservable.m22239d(i14, 1);
        }

        public final void notifyItemInserted(int i14) {
            this.mObservable.m22241f(i14, 1);
        }

        public final void notifyItemMoved(int i14, int i15) {
            this.mObservable.m22238c(i14, i15);
        }

        public final void notifyItemRangeChanged(int i14, int i15) {
            this.mObservable.m22239d(i14, i15);
        }

        public final void notifyItemRangeInserted(int i14, int i15) {
            this.mObservable.m22241f(i14, i15);
        }

        public final void notifyItemRangeRemoved(int i14, int i15) {
            this.mObservable.m22242g(i14, i15);
        }

        public final void notifyItemRemoved(int i14) {
            this.mObservable.m22242g(i14, 1);
        }

        public abstract void onBindViewHolder(@NonNull VH vh4, int i14);

        public void onBindViewHolder(@NonNull VH vh4, int i14, @NonNull List<Object> list) {
            onBindViewHolder(vh4, i14);
        }

        @NonNull
        public abstract VH onCreateViewHolder(@NonNull ViewGroup viewGroup, int i14);

        public boolean onFailedToRecycleView(@NonNull VH vh4) {
            return false;
        }

        public void registerAdapterDataObserver(@NonNull AbstractC4672j abstractC4672j) {
            this.mObservable.registerObserver(abstractC4672j);
        }

        public void setHasStableIds(boolean z14) {
            if (hasObservers()) {
                throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
            }
            this.mHasStableIds = z14;
        }

        public void setStateRestorationPolicy(@NonNull a aVar) {
            this.mStateRestorationPolicy = aVar;
            this.mObservable.m22243h();
        }

        public void unregisterAdapterDataObserver(@NonNull AbstractC4672j abstractC4672j) {
            this.mObservable.unregisterObserver(abstractC4672j);
        }

        public final void notifyItemChanged(int i14, Object obj) {
            this.mObservable.m22240e(i14, 1, obj);
        }

        public final void notifyItemRangeChanged(int i14, int i15, Object obj) {
            this.mObservable.m22240e(i14, i15, obj);
        }

        public void onAttachedToRecyclerView(@NonNull RecyclerView recyclerView) {
        }

        public void onDetachedFromRecyclerView(@NonNull RecyclerView recyclerView) {
        }

        public void onViewAttachedToWindow(@NonNull VH vh4) {
        }

        public void onViewDetachedFromWindow(@NonNull VH vh4) {
        }

        public void onViewRecycled(@NonNull VH vh4) {
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$i */
    public static class C4671i extends Observable<AbstractC4672j> {
        /* renamed from: a */
        public boolean m22236a() {
            return !((Observable) this).mObservers.isEmpty();
        }

        /* renamed from: b */
        public void m22237b() {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC4672j) ((Observable) this).mObservers.get(size)).mo22244a();
            }
        }

        /* renamed from: c */
        public void m22238c(int i14, int i15) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC4672j) ((Observable) this).mObservers.get(size)).mo22248e(i14, i15, 1);
            }
        }

        /* renamed from: d */
        public void m22239d(int i14, int i15) {
            m22240e(i14, i15, null);
        }

        /* renamed from: e */
        public void m22240e(int i14, int i15, Object obj) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC4672j) ((Observable) this).mObservers.get(size)).mo22246c(i14, i15, obj);
            }
        }

        /* renamed from: f */
        public void m22241f(int i14, int i15) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC4672j) ((Observable) this).mObservers.get(size)).mo22247d(i14, i15);
            }
        }

        /* renamed from: g */
        public void m22242g(int i14, int i15) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC4672j) ((Observable) this).mObservers.get(size)).mo22249f(i14, i15);
            }
        }

        /* renamed from: h */
        public void m22243h() {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC4672j) ((Observable) this).mObservers.get(size)).mo22250g();
            }
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$k */
    public interface InterfaceC4673k {
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$l */
    public static class C4674l {
        @NonNull
        /* renamed from: a */
        public EdgeEffect mo22205a(@NonNull RecyclerView recyclerView, int i14) {
            throw null;
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$m */
    public static abstract class AbstractC4675m {
        public static final int FLAG_APPEARED_IN_PRE_LAYOUT = 4096;
        public static final int FLAG_CHANGED = 2;
        public static final int FLAG_INVALIDATED = 4;
        public static final int FLAG_MOVED = 2048;
        public static final int FLAG_REMOVED = 8;
        private b mListener = null;
        private ArrayList<a> mFinishedListeners = new ArrayList<>();
        private long mAddDuration = 120;
        private long mRemoveDuration = 120;
        private long mMoveDuration = 250;
        private long mChangeDuration = 250;

        /* renamed from: androidx.recyclerview.widget.RecyclerView$m$a */
        public interface a {
            /* renamed from: a */
            void m22251a();
        }

        /* renamed from: androidx.recyclerview.widget.RecyclerView$m$b */
        public interface b {
            /* renamed from: a */
            void mo22252a(@NonNull AbstractC4667e0 abstractC4667e0);
        }

        /* renamed from: androidx.recyclerview.widget.RecyclerView$m$c */
        public static class c {

            /* renamed from: a */
            public int f25749a;

            /* renamed from: b */
            public int f25750b;

            /* renamed from: c */
            public int f25751c;

            /* renamed from: d */
            public int f25752d;

            @NonNull
            /* renamed from: a */
            public c m22253a(@NonNull AbstractC4667e0 abstractC4667e0) {
                return m22254b(abstractC4667e0, 0);
            }

            @NonNull
            /* renamed from: b */
            public c m22254b(@NonNull AbstractC4667e0 abstractC4667e0, int i14) {
                View view = abstractC4667e0.itemView;
                this.f25749a = view.getLeft();
                this.f25750b = view.getTop();
                this.f25751c = view.getRight();
                this.f25752d = view.getBottom();
                return this;
            }
        }

        public static int buildAdapterChangeFlagsForAnimations(AbstractC4667e0 abstractC4667e0) {
            int i14 = abstractC4667e0.mFlags;
            int i15 = i14 & 14;
            if (abstractC4667e0.isInvalid()) {
                return 4;
            }
            if ((i14 & 4) == 0) {
                int oldPosition = abstractC4667e0.getOldPosition();
                int absoluteAdapterPosition = abstractC4667e0.getAbsoluteAdapterPosition();
                if (oldPosition != -1 && absoluteAdapterPosition != -1 && oldPosition != absoluteAdapterPosition) {
                    return i15 | 2048;
                }
            }
            return i15;
        }

        public abstract boolean animateAppearance(@NonNull AbstractC4667e0 abstractC4667e0, c cVar, @NonNull c cVar2);

        public abstract boolean animateChange(@NonNull AbstractC4667e0 abstractC4667e0, @NonNull AbstractC4667e0 abstractC4667e02, @NonNull c cVar, @NonNull c cVar2);

        public abstract boolean animateDisappearance(@NonNull AbstractC4667e0 abstractC4667e0, @NonNull c cVar, c cVar2);

        public abstract boolean animatePersistence(@NonNull AbstractC4667e0 abstractC4667e0, @NonNull c cVar, @NonNull c cVar2);

        public boolean canReuseUpdatedViewHolder(@NonNull AbstractC4667e0 abstractC4667e0) {
            return true;
        }

        public final void dispatchAnimationFinished(@NonNull AbstractC4667e0 abstractC4667e0) {
            onAnimationFinished(abstractC4667e0);
            b bVar = this.mListener;
            if (bVar != null) {
                bVar.mo22252a(abstractC4667e0);
            }
        }

        public final void dispatchAnimationStarted(@NonNull AbstractC4667e0 abstractC4667e0) {
            onAnimationStarted(abstractC4667e0);
        }

        public final void dispatchAnimationsFinished() {
            int size = this.mFinishedListeners.size();
            for (int i14 = 0; i14 < size; i14++) {
                this.mFinishedListeners.get(i14).m22251a();
            }
            this.mFinishedListeners.clear();
        }

        public abstract void endAnimation(@NonNull AbstractC4667e0 abstractC4667e0);

        public abstract void endAnimations();

        public long getAddDuration() {
            return this.mAddDuration;
        }

        public long getChangeDuration() {
            return this.mChangeDuration;
        }

        public long getMoveDuration() {
            return this.mMoveDuration;
        }

        public long getRemoveDuration() {
            return this.mRemoveDuration;
        }

        public abstract boolean isRunning();

        public final boolean isRunning(a aVar) {
            boolean zIsRunning = isRunning();
            if (aVar != null) {
                if (!zIsRunning) {
                    aVar.m22251a();
                    return zIsRunning;
                }
                this.mFinishedListeners.add(aVar);
            }
            return zIsRunning;
        }

        @NonNull
        public c obtainHolderInfo() {
            return new c();
        }

        @NonNull
        public c recordPostLayoutInformation(@NonNull C4659a0 c4659a0, @NonNull AbstractC4667e0 abstractC4667e0) {
            return obtainHolderInfo().m22253a(abstractC4667e0);
        }

        @NonNull
        public c recordPreLayoutInformation(@NonNull C4659a0 c4659a0, @NonNull AbstractC4667e0 abstractC4667e0, int i14, @NonNull List<Object> list) {
            return obtainHolderInfo().m22253a(abstractC4667e0);
        }

        public abstract void runPendingAnimations();

        public void setAddDuration(long j14) {
            this.mAddDuration = j14;
        }

        public void setChangeDuration(long j14) {
            this.mChangeDuration = j14;
        }

        public void setListener(b bVar) {
            this.mListener = bVar;
        }

        public void setMoveDuration(long j14) {
            this.mMoveDuration = j14;
        }

        public void setRemoveDuration(long j14) {
            this.mRemoveDuration = j14;
        }

        public boolean canReuseUpdatedViewHolder(@NonNull AbstractC4667e0 abstractC4667e0, @NonNull List<Object> list) {
            return canReuseUpdatedViewHolder(abstractC4667e0);
        }

        public void onAnimationFinished(@NonNull AbstractC4667e0 abstractC4667e0) {
        }

        public void onAnimationStarted(@NonNull AbstractC4667e0 abstractC4667e0) {
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$n */
    public class C4676n implements AbstractC4675m.b {
        public C4676n() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4675m.b
        /* renamed from: a */
        public void mo22252a(AbstractC4667e0 abstractC4667e0) {
            abstractC4667e0.setIsRecyclable(true);
            if (abstractC4667e0.mShadowedHolder != null && abstractC4667e0.mShadowingHolder == null) {
                abstractC4667e0.mShadowedHolder = null;
            }
            abstractC4667e0.mShadowingHolder = null;
            if (abstractC4667e0.shouldBeKeptAsChild() || RecyclerView.this.removeAnimatingView(abstractC4667e0.itemView) || !abstractC4667e0.isTmpDetached()) {
                return;
            }
            RecyclerView.this.removeDetachedView(abstractC4667e0.itemView, false);
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$o */
    public static abstract class AbstractC4677o {
        @Deprecated
        public void getItemOffsets(@NonNull Rect rect, int i14, @NonNull RecyclerView recyclerView) {
            rect.set(0, 0, 0, 0);
        }

        @Deprecated
        public void onDraw(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView) {
        }

        @Deprecated
        public void onDrawOver(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView) {
        }

        public void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull C4659a0 c4659a0) {
            getItemOffsets(rect, ((C4679q) view.getLayoutParams()).m22261a(), recyclerView);
        }

        public void onDraw(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, @NonNull C4659a0 c4659a0) {
            onDraw(canvas, recyclerView);
        }

        public void onDrawOver(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, @NonNull C4659a0 c4659a0) {
            onDrawOver(canvas, recyclerView);
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$p */
    public static abstract class AbstractC4678p {
        boolean mAutoMeasure;
        C4700f mChildHelper;
        private int mHeight;
        private int mHeightMode;
        C4717w mHorizontalBoundCheck;
        private final C4717w.b mHorizontalBoundCheckCallback;
        boolean mIsAttachedToWindow;
        private boolean mItemPrefetchEnabled;
        private boolean mMeasurementCacheEnabled;
        int mPrefetchMaxCountObserved;
        boolean mPrefetchMaxObservedInInitialPrefetch;
        RecyclerView mRecyclerView;
        boolean mRequestedSimpleAnimations;
        AbstractC4688z mSmoothScroller;
        C4717w mVerticalBoundCheck;
        private final C4717w.b mVerticalBoundCheckCallback;
        private int mWidth;
        private int mWidthMode;

        /* renamed from: androidx.recyclerview.widget.RecyclerView$p$a */
        public class a implements C4717w.b {
            public a() {
            }

            @Override // androidx.recyclerview.widget.C4717w.b
            /* renamed from: a */
            public View mo22255a(int i14) {
                return AbstractC4678p.this.getChildAt(i14);
            }

            @Override // androidx.recyclerview.widget.C4717w.b
            /* renamed from: b */
            public int mo22256b() {
                return AbstractC4678p.this.getPaddingLeft();
            }

            @Override // androidx.recyclerview.widget.C4717w.b
            /* renamed from: c */
            public int mo22257c() {
                return AbstractC4678p.this.getWidth() - AbstractC4678p.this.getPaddingRight();
            }

            @Override // androidx.recyclerview.widget.C4717w.b
            /* renamed from: d */
            public int mo22258d(View view) {
                return AbstractC4678p.this.getDecoratedLeft(view) - ((ViewGroup.MarginLayoutParams) ((C4679q) view.getLayoutParams())).leftMargin;
            }

            @Override // androidx.recyclerview.widget.C4717w.b
            /* renamed from: e */
            public int mo22259e(View view) {
                return AbstractC4678p.this.getDecoratedRight(view) + ((ViewGroup.MarginLayoutParams) ((C4679q) view.getLayoutParams())).rightMargin;
            }
        }

        /* renamed from: androidx.recyclerview.widget.RecyclerView$p$b */
        public class b implements C4717w.b {
            public b() {
            }

            @Override // androidx.recyclerview.widget.C4717w.b
            /* renamed from: a */
            public View mo22255a(int i14) {
                return AbstractC4678p.this.getChildAt(i14);
            }

            @Override // androidx.recyclerview.widget.C4717w.b
            /* renamed from: b */
            public int mo22256b() {
                return AbstractC4678p.this.getPaddingTop();
            }

            @Override // androidx.recyclerview.widget.C4717w.b
            /* renamed from: c */
            public int mo22257c() {
                return AbstractC4678p.this.getHeight() - AbstractC4678p.this.getPaddingBottom();
            }

            @Override // androidx.recyclerview.widget.C4717w.b
            /* renamed from: d */
            public int mo22258d(View view) {
                return AbstractC4678p.this.getDecoratedTop(view) - ((ViewGroup.MarginLayoutParams) ((C4679q) view.getLayoutParams())).topMargin;
            }

            @Override // androidx.recyclerview.widget.C4717w.b
            /* renamed from: e */
            public int mo22259e(View view) {
                return AbstractC4678p.this.getDecoratedBottom(view) + ((ViewGroup.MarginLayoutParams) ((C4679q) view.getLayoutParams())).bottomMargin;
            }
        }

        /* renamed from: androidx.recyclerview.widget.RecyclerView$p$c */
        public interface c {
            /* renamed from: a */
            void mo22260a(int i14, int i15);
        }

        /* renamed from: androidx.recyclerview.widget.RecyclerView$p$d */
        public static class d {

            /* renamed from: a */
            public int f25756a;

            /* renamed from: b */
            public int f25757b;

            /* renamed from: c */
            public boolean f25758c;

            /* renamed from: d */
            public boolean f25759d;
        }

        public AbstractC4678p() {
            a aVar = new a();
            this.mHorizontalBoundCheckCallback = aVar;
            b bVar = new b();
            this.mVerticalBoundCheckCallback = bVar;
            this.mHorizontalBoundCheck = new C4717w(aVar);
            this.mVerticalBoundCheck = new C4717w(bVar);
            this.mRequestedSimpleAnimations = false;
            this.mIsAttachedToWindow = false;
            this.mAutoMeasure = false;
            this.mMeasurementCacheEnabled = true;
            this.mItemPrefetchEnabled = true;
        }

        private void addViewInt(View view, int i14, boolean z14) {
            AbstractC4667e0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (z14 || childViewHolderInt.isRemoved()) {
                this.mRecyclerView.mViewInfoStore.m22620b(childViewHolderInt);
            } else {
                this.mRecyclerView.mViewInfoStore.m22634p(childViewHolderInt);
            }
            C4679q c4679q = (C4679q) view.getLayoutParams();
            if (childViewHolderInt.wasReturnedFromScrap() || childViewHolderInt.isScrap()) {
                if (childViewHolderInt.isScrap()) {
                    childViewHolderInt.unScrap();
                } else {
                    childViewHolderInt.clearReturnedFromScrapFlag();
                }
                this.mChildHelper.m22476c(view, i14, view.getLayoutParams(), false);
            } else if (view.getParent() == this.mRecyclerView) {
                int iM22486m = this.mChildHelper.m22486m(view);
                if (i14 == -1) {
                    i14 = this.mChildHelper.m22480g();
                }
                if (iM22486m == -1) {
                    throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.mRecyclerView.indexOfChild(view) + this.mRecyclerView.exceptionLabel());
                }
                if (iM22486m != i14) {
                    this.mRecyclerView.mLayout.moveView(iM22486m, i14);
                }
            } else {
                this.mChildHelper.m22474a(view, i14, false);
                c4679q.f25762f = true;
                AbstractC4688z abstractC4688z = this.mSmoothScroller;
                if (abstractC4688z != null && abstractC4688z.isRunning()) {
                    this.mSmoothScroller.onChildAttachedToWindow(view);
                }
            }
            if (c4679q.f25763g) {
                if (RecyclerView.sVerboseLoggingEnabled) {
                    Log.d(RecyclerView.TAG, "consuming pending invalidate on child " + c4679q.f25760d);
                }
                childViewHolderInt.itemView.invalidate();
                c4679q.f25763g = false;
            }
        }

        public static int chooseSize(int i14, int i15, int i16) {
            int mode = View.MeasureSpec.getMode(i14);
            int size = View.MeasureSpec.getSize(i14);
            return mode != Integer.MIN_VALUE ? mode != 1073741824 ? Math.max(i15, i16) : size : Math.min(size, Math.max(i15, i16));
        }

        private void detachViewInternal(int i14, @NonNull View view) {
            this.mChildHelper.m22477d(i14);
        }

        /* JADX WARN: Removed duplicated region for block: B:5:0x000c A[PHI: r3
  0x000c: PHI (r3v5 int) = (r3v0 int), (r3v2 int), (r3v0 int) binds: [B:7:0x0010, B:11:0x0016, B:4:0x000a] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:6:0x000e  */
        @java.lang.Deprecated
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static int getChildMeasureSpec(int r1, int r2, int r3, boolean r4) {
            /*
                int r1 = r1 - r2
                r2 = 0
                int r1 = java.lang.Math.max(r2, r1)
                r0 = 1073741824(0x40000000, float:2.0)
                if (r4 == 0) goto L10
                if (r3 < 0) goto Le
            Lc:
                r2 = r0
                goto L1e
            Le:
                r3 = r2
                goto L1e
            L10:
                if (r3 < 0) goto L13
                goto Lc
            L13:
                r4 = -1
                if (r3 != r4) goto L18
                r3 = r1
                goto Lc
            L18:
                r4 = -2
                if (r3 != r4) goto Le
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1
            L1e:
                int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r3, r2)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.AbstractC4678p.getChildMeasureSpec(int, int, int, boolean):int");
        }

        private int[] getChildRectangleOnScreenScrollAmount(View view, Rect rect) {
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int width = getWidth() - getPaddingRight();
            int height = getHeight() - getPaddingBottom();
            int left = (view.getLeft() + rect.left) - view.getScrollX();
            int top = (view.getTop() + rect.top) - view.getScrollY();
            int iWidth = rect.width() + left;
            int iHeight = rect.height() + top;
            int i14 = left - paddingLeft;
            int iMin = Math.min(0, i14);
            int i15 = top - paddingTop;
            int iMin2 = Math.min(0, i15);
            int i16 = iWidth - width;
            int iMax = Math.max(0, i16);
            int iMax2 = Math.max(0, iHeight - height);
            if (getLayoutDirection() != 1) {
                if (iMin == 0) {
                    iMin = Math.min(i14, iMax);
                }
                iMax = iMin;
            } else if (iMax == 0) {
                iMax = Math.max(iMin, i16);
            }
            if (iMin2 == 0) {
                iMin2 = Math.min(i15, iMax2);
            }
            return new int[]{iMax, iMin2};
        }

        public static d getProperties(@NonNull Context context, AttributeSet attributeSet, int i14, int i15) {
            d dVar = new d();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4649R.styleable.RecyclerView, i14, i15);
            dVar.f25756a = typedArrayObtainStyledAttributes.getInt(C4649R.styleable.RecyclerView_android_orientation, 1);
            dVar.f25757b = typedArrayObtainStyledAttributes.getInt(C4649R.styleable.RecyclerView_spanCount, 1);
            dVar.f25758c = typedArrayObtainStyledAttributes.getBoolean(C4649R.styleable.RecyclerView_reverseLayout, false);
            dVar.f25759d = typedArrayObtainStyledAttributes.getBoolean(C4649R.styleable.RecyclerView_stackFromEnd, false);
            typedArrayObtainStyledAttributes.recycle();
            return dVar;
        }

        private boolean isFocusedChildVisibleAfterScrolling(RecyclerView recyclerView, int i14, int i15) {
            View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild == null) {
                return false;
            }
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int width = getWidth() - getPaddingRight();
            int height = getHeight() - getPaddingBottom();
            Rect rect = this.mRecyclerView.mTempRect;
            getDecoratedBoundsWithMargins(focusedChild, rect);
            return rect.left - i14 < width && rect.right - i14 > paddingLeft && rect.top - i15 < height && rect.bottom - i15 > paddingTop;
        }

        private static boolean isMeasurementUpToDate(int i14, int i15, int i16) {
            int mode = View.MeasureSpec.getMode(i15);
            int size = View.MeasureSpec.getSize(i15);
            if (i16 > 0 && i14 != i16) {
                return false;
            }
            if (mode == Integer.MIN_VALUE) {
                return size >= i14;
            }
            if (mode != 0) {
                return mode == 1073741824 && size == i14;
            }
            return true;
        }

        private void scrapOrRecycleView(C4685w c4685w, int i14, View view) {
            AbstractC4667e0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (childViewHolderInt.shouldIgnore()) {
                if (RecyclerView.sVerboseLoggingEnabled) {
                    Log.d(RecyclerView.TAG, "ignoring view " + childViewHolderInt);
                    return;
                }
                return;
            }
            if (childViewHolderInt.isInvalid() && !childViewHolderInt.isRemoved() && !this.mRecyclerView.mAdapter.hasStableIds()) {
                removeViewAt(i14);
                c4685w.m22288H(childViewHolderInt);
            } else {
                detachViewAt(i14);
                c4685w.m22289I(view);
                this.mRecyclerView.mViewInfoStore.m22629k(childViewHolderInt);
            }
        }

        @SuppressLint({"UnknownNullness"})
        public void addDisappearingView(View view) {
            addDisappearingView(view, -1);
        }

        @SuppressLint({"UnknownNullness"})
        public void addView(View view) {
            addView(view, -1);
        }

        public void assertInLayoutOrScroll(String str) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                recyclerView.assertInLayoutOrScroll(str);
            }
        }

        @SuppressLint({"UnknownNullness"})
        public void assertNotInLayoutOrScroll(String str) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                recyclerView.assertNotInLayoutOrScroll(str);
            }
        }

        public void attachView(@NonNull View view, int i14, C4679q c4679q) {
            AbstractC4667e0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (childViewHolderInt.isRemoved()) {
                this.mRecyclerView.mViewInfoStore.m22620b(childViewHolderInt);
            } else {
                this.mRecyclerView.mViewInfoStore.m22634p(childViewHolderInt);
            }
            this.mChildHelper.m22476c(view, i14, c4679q, childViewHolderInt.isRemoved());
        }

        public void calculateItemDecorationsForChild(@NonNull View view, @NonNull Rect rect) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView == null) {
                rect.set(0, 0, 0, 0);
            } else {
                rect.set(recyclerView.getItemDecorInsetsForChild(view));
            }
        }

        public boolean canScrollHorizontally() {
            return false;
        }

        public boolean canScrollVertically() {
            return false;
        }

        public boolean checkLayoutParams(C4679q c4679q) {
            return c4679q != null;
        }

        public int computeHorizontalScrollExtent(@NonNull C4659a0 c4659a0) {
            return 0;
        }

        public int computeHorizontalScrollOffset(@NonNull C4659a0 c4659a0) {
            return 0;
        }

        public int computeHorizontalScrollRange(@NonNull C4659a0 c4659a0) {
            return 0;
        }

        public int computeVerticalScrollExtent(@NonNull C4659a0 c4659a0) {
            return 0;
        }

        public int computeVerticalScrollOffset(@NonNull C4659a0 c4659a0) {
            return 0;
        }

        public int computeVerticalScrollRange(@NonNull C4659a0 c4659a0) {
            return 0;
        }

        public void detachAndScrapAttachedViews(@NonNull C4685w c4685w) {
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                scrapOrRecycleView(c4685w, childCount, getChildAt(childCount));
            }
        }

        public void detachAndScrapView(@NonNull View view, @NonNull C4685w c4685w) {
            scrapOrRecycleView(c4685w, this.mChildHelper.m22486m(view), view);
        }

        public void detachAndScrapViewAt(int i14, @NonNull C4685w c4685w) {
            scrapOrRecycleView(c4685w, i14, getChildAt(i14));
        }

        public void detachView(@NonNull View view) {
            int iM22486m = this.mChildHelper.m22486m(view);
            if (iM22486m >= 0) {
                detachViewInternal(iM22486m, view);
            }
        }

        public void detachViewAt(int i14) {
            detachViewInternal(i14, getChildAt(i14));
        }

        public void dispatchAttachedToWindow(RecyclerView recyclerView) {
            this.mIsAttachedToWindow = true;
            onAttachedToWindow(recyclerView);
        }

        public void dispatchDetachedFromWindow(RecyclerView recyclerView, C4685w c4685w) {
            this.mIsAttachedToWindow = false;
            onDetachedFromWindow(recyclerView, c4685w);
        }

        @SuppressLint({"UnknownNullness"})
        public void endAnimation(View view) {
            AbstractC4675m abstractC4675m = this.mRecyclerView.mItemAnimator;
            if (abstractC4675m != null) {
                abstractC4675m.endAnimation(RecyclerView.getChildViewHolderInt(view));
            }
        }

        public View findContainingItemView(@NonNull View view) {
            View viewFindContainingItemView;
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView == null || (viewFindContainingItemView = recyclerView.findContainingItemView(view)) == null || this.mChildHelper.m22487n(viewFindContainingItemView)) {
                return null;
            }
            return viewFindContainingItemView;
        }

        public View findViewByPosition(int i14) {
            int childCount = getChildCount();
            for (int i15 = 0; i15 < childCount; i15++) {
                View childAt = getChildAt(i15);
                AbstractC4667e0 childViewHolderInt = RecyclerView.getChildViewHolderInt(childAt);
                if (childViewHolderInt != null && childViewHolderInt.getLayoutPosition() == i14 && !childViewHolderInt.shouldIgnore() && (this.mRecyclerView.mState.m22202e() || !childViewHolderInt.isRemoved())) {
                    return childAt;
                }
            }
            return null;
        }

        @SuppressLint({"UnknownNullness"})
        public abstract C4679q generateDefaultLayoutParams();

        @SuppressLint({"UnknownNullness"})
        public C4679q generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
            return layoutParams instanceof C4679q ? new C4679q((C4679q) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new C4679q((ViewGroup.MarginLayoutParams) layoutParams) : new C4679q(layoutParams);
        }

        public int getBaseline() {
            return -1;
        }

        public int getBottomDecorationHeight(@NonNull View view) {
            return ((C4679q) view.getLayoutParams()).f25761e.bottom;
        }

        public View getChildAt(int i14) {
            C4700f c4700f = this.mChildHelper;
            if (c4700f != null) {
                return c4700f.m22479f(i14);
            }
            return null;
        }

        public int getChildCount() {
            C4700f c4700f = this.mChildHelper;
            if (c4700f != null) {
                return c4700f.m22480g();
            }
            return 0;
        }

        public boolean getClipToPadding() {
            RecyclerView recyclerView = this.mRecyclerView;
            return recyclerView != null && recyclerView.mClipToPadding;
        }

        public int getColumnCountForAccessibility(@NonNull C4685w c4685w, @NonNull C4659a0 c4659a0) {
            return -1;
        }

        public int getDecoratedBottom(@NonNull View view) {
            return view.getBottom() + getBottomDecorationHeight(view);
        }

        public void getDecoratedBoundsWithMargins(@NonNull View view, @NonNull Rect rect) {
            RecyclerView.getDecoratedBoundsWithMarginsInt(view, rect);
        }

        public int getDecoratedLeft(@NonNull View view) {
            return view.getLeft() - getLeftDecorationWidth(view);
        }

        public int getDecoratedMeasuredHeight(@NonNull View view) {
            Rect rect = ((C4679q) view.getLayoutParams()).f25761e;
            return view.getMeasuredHeight() + rect.top + rect.bottom;
        }

        public int getDecoratedMeasuredWidth(@NonNull View view) {
            Rect rect = ((C4679q) view.getLayoutParams()).f25761e;
            return view.getMeasuredWidth() + rect.left + rect.right;
        }

        public int getDecoratedRight(@NonNull View view) {
            return view.getRight() + getRightDecorationWidth(view);
        }

        public int getDecoratedTop(@NonNull View view) {
            return view.getTop() - getTopDecorationHeight(view);
        }

        public View getFocusedChild() {
            View focusedChild;
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView == null || (focusedChild = recyclerView.getFocusedChild()) == null || this.mChildHelper.m22487n(focusedChild)) {
                return null;
            }
            return focusedChild;
        }

        public int getHeight() {
            return this.mHeight;
        }

        public int getHeightMode() {
            return this.mHeightMode;
        }

        public int getItemCount() {
            RecyclerView recyclerView = this.mRecyclerView;
            AbstractC4670h adapter = recyclerView != null ? recyclerView.getAdapter() : null;
            if (adapter != null) {
                return adapter.getItemCount();
            }
            return 0;
        }

        public int getItemViewType(@NonNull View view) {
            return RecyclerView.getChildViewHolderInt(view).getItemViewType();
        }

        public int getLayoutDirection() {
            return C46023c1.m145044z(this.mRecyclerView);
        }

        public int getLeftDecorationWidth(@NonNull View view) {
            return ((C4679q) view.getLayoutParams()).f25761e.left;
        }

        public int getMinimumHeight() {
            return C46023c1.m144955A(this.mRecyclerView);
        }

        public int getMinimumWidth() {
            return C46023c1.m144957B(this.mRecyclerView);
        }

        public int getPaddingBottom() {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                return recyclerView.getPaddingBottom();
            }
            return 0;
        }

        public int getPaddingEnd() {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                return C46023c1.m144961D(recyclerView);
            }
            return 0;
        }

        public int getPaddingLeft() {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                return recyclerView.getPaddingLeft();
            }
            return 0;
        }

        public int getPaddingRight() {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                return recyclerView.getPaddingRight();
            }
            return 0;
        }

        public int getPaddingStart() {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                return C46023c1.m144963E(recyclerView);
            }
            return 0;
        }

        public int getPaddingTop() {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                return recyclerView.getPaddingTop();
            }
            return 0;
        }

        public int getPosition(@NonNull View view) {
            return ((C4679q) view.getLayoutParams()).m22261a();
        }

        public int getRightDecorationWidth(@NonNull View view) {
            return ((C4679q) view.getLayoutParams()).f25761e.right;
        }

        public int getRowCountForAccessibility(@NonNull C4685w c4685w, @NonNull C4659a0 c4659a0) {
            return -1;
        }

        public int getSelectionModeForAccessibility(@NonNull C4685w c4685w, @NonNull C4659a0 c4659a0) {
            return 0;
        }

        public int getTopDecorationHeight(@NonNull View view) {
            return ((C4679q) view.getLayoutParams()).f25761e.top;
        }

        public void getTransformedBoundingBox(@NonNull View view, boolean z14, @NonNull Rect rect) {
            Matrix matrix;
            if (z14) {
                Rect rect2 = ((C4679q) view.getLayoutParams()).f25761e;
                rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
            } else {
                rect.set(0, 0, view.getWidth(), view.getHeight());
            }
            if (this.mRecyclerView != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
                RectF rectF = this.mRecyclerView.mTempRectF;
                rectF.set(rect);
                matrix.mapRect(rectF);
                rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
            }
            rect.offset(view.getLeft(), view.getTop());
        }

        public int getWidth() {
            return this.mWidth;
        }

        public int getWidthMode() {
            return this.mWidthMode;
        }

        public boolean hasFlexibleChildInBothOrientations() {
            int childCount = getChildCount();
            for (int i14 = 0; i14 < childCount; i14++) {
                ViewGroup.LayoutParams layoutParams = getChildAt(i14).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
            return false;
        }

        public boolean hasFocus() {
            RecyclerView recyclerView = this.mRecyclerView;
            return recyclerView != null && recyclerView.hasFocus();
        }

        public void ignoreView(@NonNull View view) {
            ViewParent parent = view.getParent();
            RecyclerView recyclerView = this.mRecyclerView;
            if (parent != recyclerView || recyclerView.indexOfChild(view) == -1) {
                throw new IllegalArgumentException("View should be fully attached to be ignored" + this.mRecyclerView.exceptionLabel());
            }
            AbstractC4667e0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            childViewHolderInt.addFlags(128);
            this.mRecyclerView.mViewInfoStore.m22635q(childViewHolderInt);
        }

        public boolean isAttachedToWindow() {
            return this.mIsAttachedToWindow;
        }

        public boolean isAutoMeasureEnabled() {
            return this.mAutoMeasure;
        }

        public boolean isFocused() {
            RecyclerView recyclerView = this.mRecyclerView;
            return recyclerView != null && recyclerView.isFocused();
        }

        public final boolean isItemPrefetchEnabled() {
            return this.mItemPrefetchEnabled;
        }

        public boolean isLayoutHierarchical(@NonNull C4685w c4685w, @NonNull C4659a0 c4659a0) {
            return false;
        }

        public boolean isMeasurementCacheEnabled() {
            return this.mMeasurementCacheEnabled;
        }

        public boolean isSmoothScrolling() {
            AbstractC4688z abstractC4688z = this.mSmoothScroller;
            return abstractC4688z != null && abstractC4688z.isRunning();
        }

        public boolean isViewPartiallyVisible(@NonNull View view, boolean z14, boolean z15) {
            boolean z16 = this.mHorizontalBoundCheck.m22613b(view, 24579) && this.mVerticalBoundCheck.m22613b(view, 24579);
            return z14 ? z16 : !z16;
        }

        public void layoutDecorated(@NonNull View view, int i14, int i15, int i16, int i17) {
            Rect rect = ((C4679q) view.getLayoutParams()).f25761e;
            view.layout(i14 + rect.left, i15 + rect.top, i16 - rect.right, i17 - rect.bottom);
        }

        public void layoutDecoratedWithMargins(@NonNull View view, int i14, int i15, int i16, int i17) {
            C4679q c4679q = (C4679q) view.getLayoutParams();
            Rect rect = c4679q.f25761e;
            view.layout(i14 + rect.left + ((ViewGroup.MarginLayoutParams) c4679q).leftMargin, i15 + rect.top + ((ViewGroup.MarginLayoutParams) c4679q).topMargin, (i16 - rect.right) - ((ViewGroup.MarginLayoutParams) c4679q).rightMargin, (i17 - rect.bottom) - ((ViewGroup.MarginLayoutParams) c4679q).bottomMargin);
        }

        public void measureChild(@NonNull View view, int i14, int i15) {
            C4679q c4679q = (C4679q) view.getLayoutParams();
            Rect itemDecorInsetsForChild = this.mRecyclerView.getItemDecorInsetsForChild(view);
            int i16 = i14 + itemDecorInsetsForChild.left + itemDecorInsetsForChild.right;
            int i17 = i15 + itemDecorInsetsForChild.top + itemDecorInsetsForChild.bottom;
            int childMeasureSpec = getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight() + i16, ((ViewGroup.MarginLayoutParams) c4679q).width, canScrollHorizontally());
            int childMeasureSpec2 = getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingTop() + getPaddingBottom() + i17, ((ViewGroup.MarginLayoutParams) c4679q).height, canScrollVertically());
            if (shouldMeasureChild(view, childMeasureSpec, childMeasureSpec2, c4679q)) {
                view.measure(childMeasureSpec, childMeasureSpec2);
            }
        }

        public void measureChildWithMargins(@NonNull View view, int i14, int i15) {
            C4679q c4679q = (C4679q) view.getLayoutParams();
            Rect itemDecorInsetsForChild = this.mRecyclerView.getItemDecorInsetsForChild(view);
            int i16 = i14 + itemDecorInsetsForChild.left + itemDecorInsetsForChild.right;
            int i17 = i15 + itemDecorInsetsForChild.top + itemDecorInsetsForChild.bottom;
            int childMeasureSpec = getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight() + ((ViewGroup.MarginLayoutParams) c4679q).leftMargin + ((ViewGroup.MarginLayoutParams) c4679q).rightMargin + i16, ((ViewGroup.MarginLayoutParams) c4679q).width, canScrollHorizontally());
            int childMeasureSpec2 = getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingTop() + getPaddingBottom() + ((ViewGroup.MarginLayoutParams) c4679q).topMargin + ((ViewGroup.MarginLayoutParams) c4679q).bottomMargin + i17, ((ViewGroup.MarginLayoutParams) c4679q).height, canScrollVertically());
            if (shouldMeasureChild(view, childMeasureSpec, childMeasureSpec2, c4679q)) {
                view.measure(childMeasureSpec, childMeasureSpec2);
            }
        }

        public void moveView(int i14, int i15) {
            View childAt = getChildAt(i14);
            if (childAt != null) {
                detachViewAt(i14);
                attachView(childAt, i15);
            } else {
                throw new IllegalArgumentException("Cannot move a child from non-existing index:" + i14 + this.mRecyclerView.toString());
            }
        }

        public void offsetChildrenHorizontal(int i14) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                recyclerView.offsetChildrenHorizontal(i14);
            }
        }

        public void offsetChildrenVertical(int i14) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                recyclerView.offsetChildrenVertical(i14);
            }
        }

        public boolean onAddFocusables(@NonNull RecyclerView recyclerView, @NonNull ArrayList<View> arrayList, int i14, int i15) {
            return false;
        }

        @Deprecated
        public void onDetachedFromWindow(RecyclerView recyclerView) {
        }

        public View onFocusSearchFailed(@NonNull View view, int i14, @NonNull C4685w c4685w, @NonNull C4659a0 c4659a0) {
            return null;
        }

        public void onInitializeAccessibilityEvent(@NonNull AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.mRecyclerView;
            onInitializeAccessibilityEvent(recyclerView.mRecycler, recyclerView.mState, accessibilityEvent);
        }

        public void onInitializeAccessibilityNodeInfo(C53645j c53645j) {
            RecyclerView recyclerView = this.mRecyclerView;
            onInitializeAccessibilityNodeInfo(recyclerView.mRecycler, recyclerView.mState, c53645j);
        }

        public void onInitializeAccessibilityNodeInfoForItem(View view, C53645j c53645j) {
            AbstractC4667e0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (childViewHolderInt == null || childViewHolderInt.isRemoved() || this.mChildHelper.m22487n(childViewHolderInt.itemView)) {
                return;
            }
            RecyclerView recyclerView = this.mRecyclerView;
            onInitializeAccessibilityNodeInfoForItem(recyclerView.mRecycler, recyclerView.mState, view, c53645j);
        }

        public View onInterceptFocusSearch(@NonNull View view, int i14) {
            return null;
        }

        public void onItemsUpdated(@NonNull RecyclerView recyclerView, int i14, int i15) {
        }

        @SuppressLint({"UnknownNullness"})
        public void onLayoutChildren(C4685w c4685w, C4659a0 c4659a0) {
            Log.e(RecyclerView.TAG, "You must override onLayoutChildren(Recycler recycler, State state) ");
        }

        public void onMeasure(@NonNull C4685w c4685w, @NonNull C4659a0 c4659a0, int i14, int i15) {
            this.mRecyclerView.defaultOnMeasure(i14, i15);
        }

        @Deprecated
        public boolean onRequestChildFocus(@NonNull RecyclerView recyclerView, @NonNull View view, View view2) {
            return isSmoothScrolling() || recyclerView.isComputingLayout();
        }

        public Parcelable onSaveInstanceState() {
            return null;
        }

        public void onSmoothScrollerStopped(AbstractC4688z abstractC4688z) {
            if (this.mSmoothScroller == abstractC4688z) {
                this.mSmoothScroller = null;
            }
        }

        public boolean performAccessibilityAction(int i14, Bundle bundle) {
            RecyclerView recyclerView = this.mRecyclerView;
            return performAccessibilityAction(recyclerView.mRecycler, recyclerView.mState, i14, bundle);
        }

        public boolean performAccessibilityActionForItem(@NonNull C4685w c4685w, @NonNull C4659a0 c4659a0, @NonNull View view, int i14, Bundle bundle) {
            return false;
        }

        public void postOnAnimation(Runnable runnable) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                C46023c1.m145005f0(recyclerView, runnable);
            }
        }

        public void removeAllViews() {
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                this.mChildHelper.m22490q(childCount);
            }
        }

        public void removeAndRecycleAllViews(@NonNull C4685w c4685w) {
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                if (!RecyclerView.getChildViewHolderInt(getChildAt(childCount)).shouldIgnore()) {
                    removeAndRecycleViewAt(childCount, c4685w);
                }
            }
        }

        public void removeAndRecycleScrapInt(C4685w c4685w) {
            int iM22308j = c4685w.m22308j();
            for (int i14 = iM22308j - 1; i14 >= 0; i14--) {
                View viewM22312n = c4685w.m22312n(i14);
                AbstractC4667e0 childViewHolderInt = RecyclerView.getChildViewHolderInt(viewM22312n);
                if (!childViewHolderInt.shouldIgnore()) {
                    childViewHolderInt.setIsRecyclable(false);
                    if (childViewHolderInt.isTmpDetached()) {
                        this.mRecyclerView.removeDetachedView(viewM22312n, false);
                    }
                    AbstractC4675m abstractC4675m = this.mRecyclerView.mItemAnimator;
                    if (abstractC4675m != null) {
                        abstractC4675m.endAnimation(childViewHolderInt);
                    }
                    childViewHolderInt.setIsRecyclable(true);
                    c4685w.m22284D(viewM22312n);
                }
            }
            c4685w.m22303e();
            if (iM22308j > 0) {
                this.mRecyclerView.invalidate();
            }
        }

        public void removeAndRecycleView(@NonNull View view, @NonNull C4685w c4685w) {
            removeView(view);
            c4685w.m22287G(view);
        }

        public void removeAndRecycleViewAt(int i14, @NonNull C4685w c4685w) {
            View childAt = getChildAt(i14);
            removeViewAt(i14);
            c4685w.m22287G(childAt);
        }

        public boolean removeCallbacks(Runnable runnable) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                return recyclerView.removeCallbacks(runnable);
            }
            return false;
        }

        public void removeDetachedView(@NonNull View view) {
            this.mRecyclerView.removeDetachedView(view, false);
        }

        @SuppressLint({"UnknownNullness"})
        public void removeView(View view) {
            this.mChildHelper.m22489p(view);
        }

        public void removeViewAt(int i14) {
            if (getChildAt(i14) != null) {
                this.mChildHelper.m22490q(i14);
            }
        }

        public boolean requestChildRectangleOnScreen(@NonNull RecyclerView recyclerView, @NonNull View view, @NonNull Rect rect, boolean z14) {
            return requestChildRectangleOnScreen(recyclerView, view, rect, z14, false);
        }

        public void requestLayout() {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                recyclerView.requestLayout();
            }
        }

        public void requestSimpleAnimationsInNextLayout() {
            this.mRequestedSimpleAnimations = true;
        }

        @SuppressLint({"UnknownNullness"})
        public int scrollHorizontallyBy(int i14, C4685w c4685w, C4659a0 c4659a0) {
            return 0;
        }

        public void scrollToPosition(int i14) {
            if (RecyclerView.sVerboseLoggingEnabled) {
                Log.e(RecyclerView.TAG, "You MUST implement scrollToPosition. It will soon become abstract");
            }
        }

        @SuppressLint({"UnknownNullness"})
        public int scrollVerticallyBy(int i14, C4685w c4685w, C4659a0 c4659a0) {
            return 0;
        }

        @Deprecated
        public void setAutoMeasureEnabled(boolean z14) {
            this.mAutoMeasure = z14;
        }

        public void setExactMeasureSpecsFrom(RecyclerView recyclerView) {
            setMeasureSpecs(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
        }

        public final void setItemPrefetchEnabled(boolean z14) {
            if (z14 != this.mItemPrefetchEnabled) {
                this.mItemPrefetchEnabled = z14;
                this.mPrefetchMaxCountObserved = 0;
                RecyclerView recyclerView = this.mRecyclerView;
                if (recyclerView != null) {
                    recyclerView.mRecycler.m22296P();
                }
            }
        }

        public void setMeasureSpecs(int i14, int i15) {
            this.mWidth = View.MeasureSpec.getSize(i14);
            int mode = View.MeasureSpec.getMode(i14);
            this.mWidthMode = mode;
            if (mode == 0 && !RecyclerView.ALLOW_SIZE_IN_UNSPECIFIED_SPEC) {
                this.mWidth = 0;
            }
            this.mHeight = View.MeasureSpec.getSize(i15);
            int mode2 = View.MeasureSpec.getMode(i15);
            this.mHeightMode = mode2;
            if (mode2 != 0 || RecyclerView.ALLOW_SIZE_IN_UNSPECIFIED_SPEC) {
                return;
            }
            this.mHeight = 0;
        }

        public void setMeasuredDimension(Rect rect, int i14, int i15) {
            setMeasuredDimension(chooseSize(i14, rect.width() + getPaddingLeft() + getPaddingRight(), getMinimumWidth()), chooseSize(i15, rect.height() + getPaddingTop() + getPaddingBottom(), getMinimumHeight()));
        }

        public void setMeasuredDimensionFromChildren(int i14, int i15) {
            int childCount = getChildCount();
            if (childCount == 0) {
                this.mRecyclerView.defaultOnMeasure(i14, i15);
                return;
            }
            int i16 = Integer.MIN_VALUE;
            int i17 = Integer.MAX_VALUE;
            int i18 = Integer.MIN_VALUE;
            int i19 = Integer.MAX_VALUE;
            for (int i24 = 0; i24 < childCount; i24++) {
                View childAt = getChildAt(i24);
                Rect rect = this.mRecyclerView.mTempRect;
                getDecoratedBoundsWithMargins(childAt, rect);
                int i25 = rect.left;
                if (i25 < i19) {
                    i19 = i25;
                }
                int i26 = rect.right;
                if (i26 > i16) {
                    i16 = i26;
                }
                int i27 = rect.top;
                if (i27 < i17) {
                    i17 = i27;
                }
                int i28 = rect.bottom;
                if (i28 > i18) {
                    i18 = i28;
                }
            }
            this.mRecyclerView.mTempRect.set(i19, i17, i16, i18);
            setMeasuredDimension(this.mRecyclerView.mTempRect, i14, i15);
        }

        public void setMeasurementCacheEnabled(boolean z14) {
            this.mMeasurementCacheEnabled = z14;
        }

        public void setRecyclerView(RecyclerView recyclerView) {
            if (recyclerView == null) {
                this.mRecyclerView = null;
                this.mChildHelper = null;
                this.mWidth = 0;
                this.mHeight = 0;
            } else {
                this.mRecyclerView = recyclerView;
                this.mChildHelper = recyclerView.mChildHelper;
                this.mWidth = recyclerView.getWidth();
                this.mHeight = recyclerView.getHeight();
            }
            this.mWidthMode = 1073741824;
            this.mHeightMode = 1073741824;
        }

        public boolean shouldMeasureChild(View view, int i14, int i15, C4679q c4679q) {
            return (!view.isLayoutRequested() && this.mMeasurementCacheEnabled && isMeasurementUpToDate(view.getWidth(), i14, ((ViewGroup.MarginLayoutParams) c4679q).width) && isMeasurementUpToDate(view.getHeight(), i15, ((ViewGroup.MarginLayoutParams) c4679q).height)) ? false : true;
        }

        public boolean shouldMeasureTwice() {
            return false;
        }

        public boolean shouldReMeasureChild(View view, int i14, int i15, C4679q c4679q) {
            return (this.mMeasurementCacheEnabled && isMeasurementUpToDate(view.getMeasuredWidth(), i14, ((ViewGroup.MarginLayoutParams) c4679q).width) && isMeasurementUpToDate(view.getMeasuredHeight(), i15, ((ViewGroup.MarginLayoutParams) c4679q).height)) ? false : true;
        }

        @SuppressLint({"UnknownNullness"})
        public void smoothScrollToPosition(RecyclerView recyclerView, C4659a0 c4659a0, int i14) {
            Log.e(RecyclerView.TAG, "You must override smoothScrollToPosition to support smooth scrolling");
        }

        @SuppressLint({"UnknownNullness"})
        public void startSmoothScroll(AbstractC4688z abstractC4688z) {
            AbstractC4688z abstractC4688z2 = this.mSmoothScroller;
            if (abstractC4688z2 != null && abstractC4688z != abstractC4688z2 && abstractC4688z2.isRunning()) {
                this.mSmoothScroller.stop();
            }
            this.mSmoothScroller = abstractC4688z;
            abstractC4688z.start(this.mRecyclerView, this);
        }

        public void stopIgnoringView(@NonNull View view) {
            AbstractC4667e0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            childViewHolderInt.stopIgnoring();
            childViewHolderInt.resetInternal();
            childViewHolderInt.addFlags(4);
        }

        public void stopSmoothScroller() {
            AbstractC4688z abstractC4688z = this.mSmoothScroller;
            if (abstractC4688z != null) {
                abstractC4688z.stop();
            }
        }

        public boolean supportsPredictiveItemAnimations() {
            return false;
        }

        @SuppressLint({"UnknownNullness"})
        public void addDisappearingView(View view, int i14) {
            addViewInt(view, i14, true);
        }

        @SuppressLint({"UnknownNullness"})
        public void addView(View view, int i14) {
            addViewInt(view, i14, false);
        }

        @SuppressLint({"UnknownNullness"})
        public void onDetachedFromWindow(RecyclerView recyclerView, C4685w c4685w) {
            onDetachedFromWindow(recyclerView);
        }

        public void onInitializeAccessibilityEvent(@NonNull C4685w c4685w, @NonNull C4659a0 c4659a0, @NonNull AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView == null || accessibilityEvent == null) {
                return;
            }
            boolean z14 = true;
            if (!recyclerView.canScrollVertically(1) && !this.mRecyclerView.canScrollVertically(-1) && !this.mRecyclerView.canScrollHorizontally(-1) && !this.mRecyclerView.canScrollHorizontally(1)) {
                z14 = false;
            }
            accessibilityEvent.setScrollable(z14);
            AbstractC4670h abstractC4670h = this.mRecyclerView.mAdapter;
            if (abstractC4670h != null) {
                accessibilityEvent.setItemCount(abstractC4670h.getItemCount());
            }
        }

        public void onInitializeAccessibilityNodeInfo(@NonNull C4685w c4685w, @NonNull C4659a0 c4659a0, @NonNull C53645j c53645j) {
            if (this.mRecyclerView.canScrollVertically(-1) || this.mRecyclerView.canScrollHorizontally(-1)) {
                c53645j.m168173a(Segment.SIZE);
                c53645j.m168145I0(true);
            }
            if (this.mRecyclerView.canScrollVertically(1) || this.mRecyclerView.canScrollHorizontally(1)) {
                c53645j.m168173a(4096);
                c53645j.m168145I0(true);
            }
            c53645j.m168189i0(C53645j.e.m168252a(getRowCountForAccessibility(c4685w, c4659a0), getColumnCountForAccessibility(c4685w, c4659a0), isLayoutHierarchical(c4685w, c4659a0), getSelectionModeForAccessibility(c4685w, c4659a0)));
        }

        public void onItemsUpdated(@NonNull RecyclerView recyclerView, int i14, int i15, Object obj) {
            onItemsUpdated(recyclerView, i14, i15);
        }

        public boolean onRequestChildFocus(@NonNull RecyclerView recyclerView, @NonNull C4659a0 c4659a0, @NonNull View view, View view2) {
            return onRequestChildFocus(recyclerView, view, view2);
        }

        public boolean performAccessibilityAction(@NonNull C4685w c4685w, @NonNull C4659a0 c4659a0, int i14, Bundle bundle) {
            int paddingTop;
            int paddingLeft;
            int i15;
            int i16;
            if (this.mRecyclerView == null) {
                return false;
            }
            int height = getHeight();
            int width = getWidth();
            Rect rect = new Rect();
            if (this.mRecyclerView.getMatrix().isIdentity() && this.mRecyclerView.getGlobalVisibleRect(rect)) {
                height = rect.height();
                width = rect.width();
            }
            if (i14 == 4096) {
                paddingTop = this.mRecyclerView.canScrollVertically(1) ? (height - getPaddingTop()) - getPaddingBottom() : 0;
                if (this.mRecyclerView.canScrollHorizontally(1)) {
                    paddingLeft = (width - getPaddingLeft()) - getPaddingRight();
                    i15 = paddingTop;
                    i16 = paddingLeft;
                }
                i15 = paddingTop;
                i16 = 0;
            } else if (i14 != 8192) {
                i16 = 0;
                i15 = 0;
            } else {
                paddingTop = this.mRecyclerView.canScrollVertically(-1) ? -((height - getPaddingTop()) - getPaddingBottom()) : 0;
                if (this.mRecyclerView.canScrollHorizontally(-1)) {
                    paddingLeft = -((width - getPaddingLeft()) - getPaddingRight());
                    i15 = paddingTop;
                    i16 = paddingLeft;
                }
                i15 = paddingTop;
                i16 = 0;
            }
            if (i15 == 0 && i16 == 0) {
                return false;
            }
            this.mRecyclerView.smoothScrollBy(i16, i15, null, Integer.MIN_VALUE, true);
            return true;
        }

        public boolean performAccessibilityActionForItem(@NonNull View view, int i14, Bundle bundle) {
            RecyclerView recyclerView = this.mRecyclerView;
            return performAccessibilityActionForItem(recyclerView.mRecycler, recyclerView.mState, view, i14, bundle);
        }

        public boolean requestChildRectangleOnScreen(@NonNull RecyclerView recyclerView, @NonNull View view, @NonNull Rect rect, boolean z14, boolean z15) {
            int[] childRectangleOnScreenScrollAmount = getChildRectangleOnScreenScrollAmount(view, rect);
            int i14 = childRectangleOnScreenScrollAmount[0];
            int i15 = childRectangleOnScreenScrollAmount[1];
            if ((z15 && !isFocusedChildVisibleAfterScrolling(recyclerView, i14, i15)) || (i14 == 0 && i15 == 0)) {
                return false;
            }
            if (z14) {
                recyclerView.scrollBy(i14, i15);
            } else {
                recyclerView.smoothScrollBy(i14, i15);
            }
            return true;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x001a  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0022  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static int getChildMeasureSpec(int r4, int r5, int r6, int r7, boolean r8) {
            /*
                int r4 = r4 - r6
                r6 = 0
                int r4 = java.lang.Math.max(r6, r4)
                r0 = -2
                r1 = -1
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = 1073741824(0x40000000, float:2.0)
                if (r8 == 0) goto L1d
                if (r7 < 0) goto L12
            L10:
                r5 = r3
                goto L30
            L12:
                if (r7 != r1) goto L1a
                if (r5 == r2) goto L22
                if (r5 == 0) goto L1a
                if (r5 == r3) goto L22
            L1a:
                r5 = r6
                r7 = r5
                goto L30
            L1d:
                if (r7 < 0) goto L20
                goto L10
            L20:
                if (r7 != r1) goto L24
            L22:
                r7 = r4
                goto L30
            L24:
                if (r7 != r0) goto L1a
                if (r5 == r2) goto L2e
                if (r5 != r3) goto L2b
                goto L2e
            L2b:
                r7 = r4
                r5 = r6
                goto L30
            L2e:
                r7 = r4
                r5 = r2
            L30:
                int r4 = android.view.View.MeasureSpec.makeMeasureSpec(r7, r5)
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.AbstractC4678p.getChildMeasureSpec(int, int, int, int, boolean):int");
        }

        public void onInitializeAccessibilityNodeInfoForItem(@NonNull C4685w c4685w, @NonNull C4659a0 c4659a0, @NonNull View view, @NonNull C53645j c53645j) {
        }

        public void attachView(@NonNull View view, int i14) {
            attachView(view, i14, (C4679q) view.getLayoutParams());
        }

        @SuppressLint({"UnknownNullness"})
        public C4679q generateLayoutParams(Context context, AttributeSet attributeSet) {
            return new C4679q(context, attributeSet);
        }

        public void setMeasuredDimension(int i14, int i15) {
            this.mRecyclerView.setMeasuredDimension(i14, i15);
        }

        public void attachView(@NonNull View view) {
            attachView(view, -1);
        }

        public void onAttachedToWindow(RecyclerView recyclerView) {
        }

        public void onItemsChanged(@NonNull RecyclerView recyclerView) {
        }

        @SuppressLint({"UnknownNullness"})
        public void onLayoutCompleted(C4659a0 c4659a0) {
        }

        @SuppressLint({"UnknownNullness"})
        public void onRestoreInstanceState(Parcelable parcelable) {
        }

        public void onScrollStateChanged(int i14) {
        }

        @SuppressLint({"UnknownNullness"})
        public void collectInitialPrefetchPositions(int i14, c cVar) {
        }

        public void onAdapterChanged(AbstractC4670h abstractC4670h, AbstractC4670h abstractC4670h2) {
        }

        public void onItemsAdded(@NonNull RecyclerView recyclerView, int i14, int i15) {
        }

        public void onItemsRemoved(@NonNull RecyclerView recyclerView, int i14, int i15) {
        }

        @SuppressLint({"UnknownNullness"})
        public void collectAdjacentPrefetchPositions(int i14, int i15, C4659a0 c4659a0, c cVar) {
        }

        public void onItemsMoved(@NonNull RecyclerView recyclerView, int i14, int i15, int i16) {
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$r */
    public interface InterfaceC4680r {
        void onChildViewAttachedToWindow(@NonNull View view);

        void onChildViewDetachedFromWindow(@NonNull View view);
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$s */
    public static abstract class AbstractC4681s {
        /* renamed from: a */
        public abstract boolean mo22265a(int i14, int i15);
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$t */
    public interface InterfaceC4682t {
        boolean onInterceptTouchEvent(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent);

        void onRequestDisallowInterceptTouchEvent(boolean z14);

        void onTouchEvent(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent);
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$v */
    public static class C4684v {

        /* renamed from: a */
        public SparseArray<a> f25764a = new SparseArray<>();

        /* renamed from: b */
        public int f25765b = 0;

        /* renamed from: c */
        public Set<AbstractC4670h<?>> f25766c = Collections.newSetFromMap(new IdentityHashMap());

        /* renamed from: androidx.recyclerview.widget.RecyclerView$v$a */
        public static class a {

            /* renamed from: a */
            public final ArrayList<AbstractC4667e0> f25767a = new ArrayList<>();

            /* renamed from: b */
            public int f25768b = 5;

            /* renamed from: c */
            public long f25769c = 0;

            /* renamed from: d */
            public long f25770d = 0;
        }

        /* renamed from: a */
        public void m22266a() {
            this.f25765b++;
        }

        /* renamed from: b */
        public void m22267b(@NonNull AbstractC4670h<?> abstractC4670h) {
            this.f25766c.add(abstractC4670h);
        }

        /* renamed from: c */
        public void m22268c() {
            for (int i14 = 0; i14 < this.f25764a.size(); i14++) {
                a aVarValueAt = this.f25764a.valueAt(i14);
                Iterator<AbstractC4667e0> it = aVarValueAt.f25767a.iterator();
                while (it.hasNext()) {
                    C7481a.m31362b(it.next().itemView);
                }
                aVarValueAt.f25767a.clear();
            }
        }

        /* renamed from: d */
        public void m22269d() {
            this.f25765b--;
        }

        /* renamed from: e */
        public void m22270e(@NonNull AbstractC4670h<?> abstractC4670h, boolean z14) {
            this.f25766c.remove(abstractC4670h);
            if (this.f25766c.size() != 0 || z14) {
                return;
            }
            for (int i14 = 0; i14 < this.f25764a.size(); i14++) {
                SparseArray<a> sparseArray = this.f25764a;
                ArrayList<AbstractC4667e0> arrayList = sparseArray.get(sparseArray.keyAt(i14)).f25767a;
                for (int i15 = 0; i15 < arrayList.size(); i15++) {
                    C7481a.m31362b(arrayList.get(i15).itemView);
                }
            }
        }

        /* renamed from: f */
        public void m22271f(int i14, long j14) {
            a aVarM22274i = m22274i(i14);
            aVarM22274i.f25770d = m22277l(aVarM22274i.f25770d, j14);
        }

        /* renamed from: g */
        public void m22272g(int i14, long j14) {
            a aVarM22274i = m22274i(i14);
            aVarM22274i.f25769c = m22277l(aVarM22274i.f25769c, j14);
        }

        /* renamed from: h */
        public AbstractC4667e0 m22273h(int i14) {
            a aVar = this.f25764a.get(i14);
            if (aVar == null || aVar.f25767a.isEmpty()) {
                return null;
            }
            ArrayList<AbstractC4667e0> arrayList = aVar.f25767a;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (!arrayList.get(size).isAttachedToTransitionOverlay()) {
                    return arrayList.remove(size);
                }
            }
            return null;
        }

        /* renamed from: i */
        public final a m22274i(int i14) {
            a aVar = this.f25764a.get(i14);
            if (aVar != null) {
                return aVar;
            }
            a aVar2 = new a();
            this.f25764a.put(i14, aVar2);
            return aVar2;
        }

        /* renamed from: j */
        public void m22275j(AbstractC4670h<?> abstractC4670h, AbstractC4670h<?> abstractC4670h2, boolean z14) {
            if (abstractC4670h != null) {
                m22269d();
            }
            if (!z14 && this.f25765b == 0) {
                m22268c();
            }
            if (abstractC4670h2 != null) {
                m22266a();
            }
        }

        /* renamed from: k */
        public void m22276k(AbstractC4667e0 abstractC4667e0) {
            int itemViewType = abstractC4667e0.getItemViewType();
            ArrayList<AbstractC4667e0> arrayList = m22274i(itemViewType).f25767a;
            if (this.f25764a.get(itemViewType).f25768b <= arrayList.size()) {
                C7481a.m31362b(abstractC4667e0.itemView);
            } else {
                if (RecyclerView.sDebugAssertionsEnabled && arrayList.contains(abstractC4667e0)) {
                    throw new IllegalArgumentException("this scrap item already exists");
                }
                abstractC4667e0.resetInternal();
                arrayList.add(abstractC4667e0);
            }
        }

        /* renamed from: l */
        public long m22277l(long j14, long j15) {
            return j14 == 0 ? j15 : ((j14 / 4) * 3) + (j15 / 4);
        }

        /* renamed from: m */
        public void m22278m(int i14, int i15) {
            a aVarM22274i = m22274i(i14);
            aVarM22274i.f25768b = i15;
            ArrayList<AbstractC4667e0> arrayList = aVarM22274i.f25767a;
            while (arrayList.size() > i15) {
                arrayList.remove(arrayList.size() - 1);
            }
        }

        /* renamed from: n */
        public boolean m22279n(int i14, long j14, long j15) {
            long j16 = m22274i(i14).f25770d;
            return j16 == 0 || j14 + j16 < j15;
        }

        /* renamed from: o */
        public boolean m22280o(int i14, long j14, long j15) {
            long j16 = m22274i(i14).f25769c;
            return j16 == 0 || j14 + j16 < j15;
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$x */
    public interface InterfaceC4686x {
        /* renamed from: a */
        void m22325a(@NonNull AbstractC4667e0 abstractC4667e0);
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$y */
    public class C4687y extends AbstractC4672j {
        public C4687y() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4672j
        /* renamed from: a */
        public void mo22244a() {
            RecyclerView.this.assertNotInLayoutOrScroll(null);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.mState.f25722g = true;
            recyclerView.processDataSetCompletelyChanged(true);
            if (RecyclerView.this.mAdapterHelper.m22445p()) {
                return;
            }
            RecyclerView.this.requestLayout();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4672j
        /* renamed from: c */
        public void mo22246c(int i14, int i15, Object obj) {
            RecyclerView.this.assertNotInLayoutOrScroll(null);
            if (RecyclerView.this.mAdapterHelper.m22447r(i14, i15, obj)) {
                m22326h();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4672j
        /* renamed from: d */
        public void mo22247d(int i14, int i15) {
            RecyclerView.this.assertNotInLayoutOrScroll(null);
            if (RecyclerView.this.mAdapterHelper.m22448s(i14, i15)) {
                m22326h();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4672j
        /* renamed from: e */
        public void mo22248e(int i14, int i15, int i16) {
            RecyclerView.this.assertNotInLayoutOrScroll(null);
            if (RecyclerView.this.mAdapterHelper.m22449t(i14, i15, i16)) {
                m22326h();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4672j
        /* renamed from: f */
        public void mo22249f(int i14, int i15) {
            RecyclerView.this.assertNotInLayoutOrScroll(null);
            if (RecyclerView.this.mAdapterHelper.m22450u(i14, i15)) {
                m22326h();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4672j
        /* renamed from: g */
        public void mo22250g() {
            AbstractC4670h abstractC4670h;
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.mPendingSavedState == null || (abstractC4670h = recyclerView.mAdapter) == null || !abstractC4670h.canRestoreState()) {
                return;
            }
            RecyclerView.this.requestLayout();
        }

        /* renamed from: h */
        public void m22326h() {
            if (RecyclerView.POST_UPDATES_ON_ANIMATION) {
                RecyclerView recyclerView = RecyclerView.this;
                if (recyclerView.mHasFixedSize && recyclerView.mIsAttached) {
                    C46023c1.m145005f0(recyclerView, recyclerView.mUpdateChildViewsRunnable);
                    return;
                }
            }
            RecyclerView recyclerView2 = RecyclerView.this;
            recyclerView2.mAdapterUpdateDuringMeasure = true;
            recyclerView2.requestLayout();
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$z */
    public static abstract class AbstractC4688z {
        private AbstractC4678p mLayoutManager;
        private boolean mPendingInitialRun;
        private RecyclerView mRecyclerView;
        private boolean mRunning;
        private boolean mStarted;
        private View mTargetView;
        private int mTargetPosition = -1;
        private final a mRecyclingAction = new a(0, 0);

        /* renamed from: androidx.recyclerview.widget.RecyclerView$z$a */
        public static class a {

            /* renamed from: a */
            public int f25780a;

            /* renamed from: b */
            public int f25781b;

            /* renamed from: c */
            public int f25782c;

            /* renamed from: d */
            public int f25783d;

            /* renamed from: e */
            public Interpolator f25784e;

            /* renamed from: f */
            public boolean f25785f;

            /* renamed from: g */
            public int f25786g;

            public a(int i14, int i15) {
                this(i14, i15, Integer.MIN_VALUE, null);
            }

            /* renamed from: a */
            public boolean m22327a() {
                return this.f25783d >= 0;
            }

            /* renamed from: b */
            public void m22328b(int i14) {
                this.f25783d = i14;
            }

            /* renamed from: c */
            public void m22329c(RecyclerView recyclerView) {
                int i14 = this.f25783d;
                if (i14 >= 0) {
                    this.f25783d = -1;
                    recyclerView.jumpToPositionForSmoothScroller(i14);
                    this.f25785f = false;
                } else {
                    if (!this.f25785f) {
                        this.f25786g = 0;
                        return;
                    }
                    m22331e();
                    recyclerView.mViewFlinger.m22214e(this.f25780a, this.f25781b, this.f25782c, this.f25784e);
                    int i15 = this.f25786g + 1;
                    this.f25786g = i15;
                    if (i15 > 10) {
                        Log.e(RecyclerView.TAG, "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
                    }
                    this.f25785f = false;
                }
            }

            /* renamed from: d */
            public void m22330d(int i14, int i15, int i16, Interpolator interpolator) {
                this.f25780a = i14;
                this.f25781b = i15;
                this.f25782c = i16;
                this.f25784e = interpolator;
                this.f25785f = true;
            }

            /* renamed from: e */
            public final void m22331e() {
                if (this.f25784e != null && this.f25782c < 1) {
                    throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
                }
                if (this.f25782c < 1) {
                    throw new IllegalStateException("Scroll duration must be a positive number");
                }
            }

            public a(int i14, int i15, int i16, Interpolator interpolator) {
                this.f25783d = -1;
                this.f25785f = false;
                this.f25786g = 0;
                this.f25780a = i14;
                this.f25781b = i15;
                this.f25782c = i16;
                this.f25784e = interpolator;
            }
        }

        /* renamed from: androidx.recyclerview.widget.RecyclerView$z$b */
        public interface b {
            PointF computeScrollVectorForPosition(int i14);
        }

        public PointF computeScrollVectorForPosition(int i14) {
            Object layoutManager = getLayoutManager();
            if (layoutManager instanceof b) {
                return ((b) layoutManager).computeScrollVectorForPosition(i14);
            }
            Log.w(RecyclerView.TAG, "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + b.class.getCanonicalName());
            return null;
        }

        public View findViewByPosition(int i14) {
            return this.mRecyclerView.mLayout.findViewByPosition(i14);
        }

        public int getChildCount() {
            return this.mRecyclerView.mLayout.getChildCount();
        }

        public int getChildPosition(View view) {
            return this.mRecyclerView.getChildLayoutPosition(view);
        }

        public AbstractC4678p getLayoutManager() {
            return this.mLayoutManager;
        }

        public int getTargetPosition() {
            return this.mTargetPosition;
        }

        @Deprecated
        public void instantScrollToPosition(int i14) {
            this.mRecyclerView.scrollToPosition(i14);
        }

        public boolean isPendingInitialRun() {
            return this.mPendingInitialRun;
        }

        public boolean isRunning() {
            return this.mRunning;
        }

        public void normalize(@NonNull PointF pointF) {
            float f14 = pointF.x;
            float f15 = pointF.y;
            float fSqrt = (float) Math.sqrt((f14 * f14) + (f15 * f15));
            pointF.x /= fSqrt;
            pointF.y /= fSqrt;
        }

        public void onAnimation(int i14, int i15) {
            PointF pointFComputeScrollVectorForPosition;
            RecyclerView recyclerView = this.mRecyclerView;
            if (this.mTargetPosition == -1 || recyclerView == null) {
                stop();
            }
            if (this.mPendingInitialRun && this.mTargetView == null && this.mLayoutManager != null && (pointFComputeScrollVectorForPosition = computeScrollVectorForPosition(this.mTargetPosition)) != null) {
                float f14 = pointFComputeScrollVectorForPosition.x;
                if (f14 != 0.0f || pointFComputeScrollVectorForPosition.y != 0.0f) {
                    recyclerView.scrollStep((int) Math.signum(f14), (int) Math.signum(pointFComputeScrollVectorForPosition.y), null);
                }
            }
            this.mPendingInitialRun = false;
            View view = this.mTargetView;
            if (view != null) {
                if (getChildPosition(view) == this.mTargetPosition) {
                    onTargetFound(this.mTargetView, recyclerView.mState, this.mRecyclingAction);
                    this.mRecyclingAction.m22329c(recyclerView);
                    stop();
                } else {
                    Log.e(RecyclerView.TAG, "Passed over target position while smooth scrolling.");
                    this.mTargetView = null;
                }
            }
            if (this.mRunning) {
                onSeekTargetStep(i14, i15, recyclerView.mState, this.mRecyclingAction);
                boolean zM22327a = this.mRecyclingAction.m22327a();
                this.mRecyclingAction.m22329c(recyclerView);
                if (zM22327a && this.mRunning) {
                    this.mPendingInitialRun = true;
                    recyclerView.mViewFlinger.m22213d();
                }
            }
        }

        public void onChildAttachedToWindow(View view) {
            if (getChildPosition(view) == getTargetPosition()) {
                this.mTargetView = view;
                if (RecyclerView.sVerboseLoggingEnabled) {
                    Log.d(RecyclerView.TAG, "smooth scroll target view has been attached");
                }
            }
        }

        public abstract void onSeekTargetStep(int i14, int i15, @NonNull C4659a0 c4659a0, @NonNull a aVar);

        public abstract void onStart();

        public abstract void onStop();

        public abstract void onTargetFound(@NonNull View view, @NonNull C4659a0 c4659a0, @NonNull a aVar);

        public void setTargetPosition(int i14) {
            this.mTargetPosition = i14;
        }

        public void start(RecyclerView recyclerView, AbstractC4678p abstractC4678p) {
            recyclerView.mViewFlinger.m22215f();
            if (this.mStarted) {
                Log.w(RecyclerView.TAG, "An instance of " + getClass().getSimpleName() + " was started more than once. Each instance of" + getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
            }
            this.mRecyclerView = recyclerView;
            this.mLayoutManager = abstractC4678p;
            int i14 = this.mTargetPosition;
            if (i14 == -1) {
                throw new IllegalArgumentException("Invalid target position");
            }
            recyclerView.mState.f25716a = i14;
            this.mRunning = true;
            this.mPendingInitialRun = true;
            this.mTargetView = findViewByPosition(getTargetPosition());
            onStart();
            this.mRecyclerView.mViewFlinger.m22213d();
            this.mStarted = true;
        }

        public final void stop() {
            if (this.mRunning) {
                this.mRunning = false;
                onStop();
                this.mRecyclerView.mState.f25716a = -1;
                this.mTargetView = null;
                this.mTargetPosition = -1;
                this.mPendingInitialRun = false;
                this.mLayoutManager.onSmoothScrollerStopped(this);
                this.mLayoutManager = null;
                this.mRecyclerView = null;
            }
        }
    }

    static {
        Class cls = Integer.TYPE;
        LAYOUT_MANAGER_CONSTRUCTOR_SIGNATURE = new Class[]{Context.class, AttributeSet.class, cls, cls};
        sQuinticInterpolator = new InterpolatorC4662c();
        sDefaultEdgeEffectFactory = new C4661b0();
    }

    public RecyclerView(@NonNull Context context) {
        this(context, null);
    }

    private void addAnimatingView(AbstractC4667e0 abstractC4667e0) {
        View view = abstractC4667e0.itemView;
        boolean z14 = view.getParent() == this;
        this.mRecycler.m22295O(getChildViewHolder(view));
        if (abstractC4667e0.isTmpDetached()) {
            this.mChildHelper.m22476c(view, -1, view.getLayoutParams(), true);
        } else if (z14) {
            this.mChildHelper.m22484k(view);
        } else {
            this.mChildHelper.m22475b(view, true);
        }
    }

    private void animateChange(@NonNull AbstractC4667e0 abstractC4667e0, @NonNull AbstractC4667e0 abstractC4667e02, @NonNull AbstractC4675m.c cVar, @NonNull AbstractC4675m.c cVar2, boolean z14, boolean z15) {
        abstractC4667e0.setIsRecyclable(false);
        if (z14) {
            addAnimatingView(abstractC4667e0);
        }
        if (abstractC4667e0 != abstractC4667e02) {
            if (z15) {
                addAnimatingView(abstractC4667e02);
            }
            abstractC4667e0.mShadowedHolder = abstractC4667e02;
            addAnimatingView(abstractC4667e0);
            this.mRecycler.m22295O(abstractC4667e0);
            abstractC4667e02.setIsRecyclable(false);
            abstractC4667e02.mShadowingHolder = abstractC4667e0;
        }
        if (this.mItemAnimator.animateChange(abstractC4667e0, abstractC4667e02, cVar, cVar2)) {
            postAnimationRunner();
        }
    }

    private void cancelScroll() {
        resetScroll();
        setScrollState(0);
    }

    public static void clearNestedRecyclerViewIfNotNested(@NonNull AbstractC4667e0 abstractC4667e0) {
        WeakReference<RecyclerView> weakReference = abstractC4667e0.mNestedRecyclerView;
        if (weakReference != null) {
            RecyclerView recyclerView = weakReference.get();
            while (recyclerView != null) {
                if (recyclerView == abstractC4667e0.itemView) {
                    return;
                }
                Object parent = recyclerView.getParent();
                recyclerView = parent instanceof View ? (View) parent : null;
            }
            abstractC4667e0.mNestedRecyclerView = null;
        }
    }

    private int consumeFlingInStretch(int i14, EdgeEffect edgeEffect, EdgeEffect edgeEffect2, int i15) {
        if (i14 > 0 && edgeEffect != null && C3773d.m16602b(edgeEffect) != 0.0f) {
            int iRound = Math.round(((-i15) / 4.0f) * C3773d.m16604d(edgeEffect, ((-i14) * 4.0f) / i15, 0.5f));
            if (iRound != i14) {
                edgeEffect.finish();
            }
            return i14 - iRound;
        }
        if (i14 >= 0 || edgeEffect2 == null || C3773d.m16602b(edgeEffect2) == 0.0f) {
            return i14;
        }
        float f14 = i15;
        int iRound2 = Math.round((f14 / 4.0f) * C3773d.m16604d(edgeEffect2, (i14 * 4.0f) / f14, 0.5f));
        if (iRound2 != i14) {
            edgeEffect2.finish();
        }
        return i14 - iRound2;
    }

    private void createLayoutManager(Context context, String str, AttributeSet attributeSet, int i14, int i15) throws NoSuchMethodException, SecurityException {
        Object[] objArr;
        Constructor constructor;
        if (str != null) {
            String strTrim = str.trim();
            if (strTrim.isEmpty()) {
                return;
            }
            String fullClassName = getFullClassName(context, strTrim);
            try {
                Class<? extends U> clsAsSubclass = Class.forName(fullClassName, false, isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).asSubclass(AbstractC4678p.class);
                try {
                    constructor = clsAsSubclass.getConstructor(LAYOUT_MANAGER_CONSTRUCTOR_SIGNATURE);
                    objArr = new Object[]{context, attributeSet, Integer.valueOf(i14), Integer.valueOf(i15)};
                } catch (NoSuchMethodException e14) {
                    objArr = null;
                    try {
                        constructor = clsAsSubclass.getConstructor(null);
                    } catch (NoSuchMethodException e15) {
                        e15.initCause(e14);
                        throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + fullClassName, e15);
                    }
                }
                constructor.setAccessible(true);
                setLayoutManager((AbstractC4678p) constructor.newInstance(objArr));
            } catch (ClassCastException e16) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + fullClassName, e16);
            } catch (ClassNotFoundException e17) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + fullClassName, e17);
            } catch (IllegalAccessException e18) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + fullClassName, e18);
            } catch (InstantiationException e19) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + fullClassName, e19);
            } catch (InvocationTargetException e24) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + fullClassName, e24);
            }
        }
    }

    private boolean didChildRangeChange(int i14, int i15) {
        findMinMaxChildLayoutPositions(this.mMinMaxLayoutPositions);
        int[] iArr = this.mMinMaxLayoutPositions;
        return (iArr[0] == i14 && iArr[1] == i15) ? false : true;
    }

    private void dispatchContentChangedIfNecessary() {
        int i14 = this.mEatenAccessibilityChangeFlags;
        this.mEatenAccessibilityChangeFlags = 0;
        if (i14 == 0 || !isAccessibilityEnabled()) {
            return;
        }
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
        accessibilityEventObtain.setEventType(2048);
        C53637b.m168112b(accessibilityEventObtain, i14);
        sendAccessibilityEventUnchecked(accessibilityEventObtain);
    }

    private void dispatchLayoutStep1() {
        this.mState.m22198a(1);
        fillRemainingScrollValues(this.mState);
        this.mState.f25725j = false;
        startInterceptRequestLayout();
        this.mViewInfoStore.m22624f();
        onEnterLayoutOrScroll();
        processAdapterUpdatesAndSetAnimationFlags();
        saveFocusInfo();
        C4659a0 c4659a0 = this.mState;
        c4659a0.f25724i = c4659a0.f25726k && this.mItemsChanged;
        this.mItemsChanged = false;
        this.mItemsAddedOrRemoved = false;
        c4659a0.f25723h = c4659a0.f25727l;
        c4659a0.f25721f = this.mAdapter.getItemCount();
        findMinMaxChildLayoutPositions(this.mMinMaxLayoutPositions);
        if (this.mState.f25726k) {
            int iM22480g = this.mChildHelper.m22480g();
            for (int i14 = 0; i14 < iM22480g; i14++) {
                AbstractC4667e0 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m22479f(i14));
                if (!childViewHolderInt.shouldIgnore() && (!childViewHolderInt.isInvalid() || this.mAdapter.hasStableIds())) {
                    this.mViewInfoStore.m22623e(childViewHolderInt, this.mItemAnimator.recordPreLayoutInformation(this.mState, childViewHolderInt, AbstractC4675m.buildAdapterChangeFlagsForAnimations(childViewHolderInt), childViewHolderInt.getUnmodifiedPayloads()));
                    if (this.mState.f25724i && childViewHolderInt.isUpdated() && !childViewHolderInt.isRemoved() && !childViewHolderInt.shouldIgnore() && !childViewHolderInt.isInvalid()) {
                        this.mViewInfoStore.m22621c(getChangedHolderKey(childViewHolderInt), childViewHolderInt);
                    }
                }
            }
        }
        if (this.mState.f25727l) {
            saveOldPositions();
            C4659a0 c4659a02 = this.mState;
            boolean z14 = c4659a02.f25722g;
            c4659a02.f25722g = false;
            this.mLayout.onLayoutChildren(this.mRecycler, c4659a02);
            this.mState.f25722g = z14;
            for (int i15 = 0; i15 < this.mChildHelper.m22480g(); i15++) {
                AbstractC4667e0 childViewHolderInt2 = getChildViewHolderInt(this.mChildHelper.m22479f(i15));
                if (!childViewHolderInt2.shouldIgnore() && !this.mViewInfoStore.m22627i(childViewHolderInt2)) {
                    int iBuildAdapterChangeFlagsForAnimations = AbstractC4675m.buildAdapterChangeFlagsForAnimations(childViewHolderInt2);
                    boolean zHasAnyOfTheFlags = childViewHolderInt2.hasAnyOfTheFlags(Segment.SIZE);
                    if (!zHasAnyOfTheFlags) {
                        iBuildAdapterChangeFlagsForAnimations |= 4096;
                    }
                    AbstractC4675m.c cVarRecordPreLayoutInformation = this.mItemAnimator.recordPreLayoutInformation(this.mState, childViewHolderInt2, iBuildAdapterChangeFlagsForAnimations, childViewHolderInt2.getUnmodifiedPayloads());
                    if (zHasAnyOfTheFlags) {
                        recordAnimationInfoIfBouncedHiddenView(childViewHolderInt2, cVarRecordPreLayoutInformation);
                    } else {
                        this.mViewInfoStore.m22619a(childViewHolderInt2, cVarRecordPreLayoutInformation);
                    }
                }
            }
            clearOldPositions();
        } else {
            clearOldPositions();
        }
        onExitLayoutOrScroll();
        stopInterceptRequestLayout(false);
        this.mState.f25720e = 2;
    }

    private void dispatchLayoutStep2() {
        startInterceptRequestLayout();
        onEnterLayoutOrScroll();
        this.mState.m22198a(6);
        this.mAdapterHelper.m22439j();
        this.mState.f25721f = this.mAdapter.getItemCount();
        this.mState.f25719d = 0;
        if (this.mPendingSavedState != null && this.mAdapter.canRestoreState()) {
            Parcelable parcelable = this.mPendingSavedState.f25714f;
            if (parcelable != null) {
                this.mLayout.onRestoreInstanceState(parcelable);
            }
            this.mPendingSavedState = null;
        }
        C4659a0 c4659a0 = this.mState;
        c4659a0.f25723h = false;
        this.mLayout.onLayoutChildren(this.mRecycler, c4659a0);
        C4659a0 c4659a02 = this.mState;
        c4659a02.f25722g = false;
        c4659a02.f25726k = c4659a02.f25726k && this.mItemAnimator != null;
        c4659a02.f25720e = 4;
        onExitLayoutOrScroll();
        stopInterceptRequestLayout(false);
    }

    private void dispatchLayoutStep3() {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        this.mState.m22198a(4);
        startInterceptRequestLayout();
        onEnterLayoutOrScroll();
        C4659a0 c4659a0 = this.mState;
        c4659a0.f25720e = 1;
        if (c4659a0.f25726k) {
            int iM22480g = this.mChildHelper.m22480g() - 1;
            while (iM22480g >= 0) {
                AbstractC4667e0 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m22479f(iM22480g));
                if (childViewHolderInt.shouldIgnore()) {
                    recyclerView2 = this;
                } else {
                    long changedHolderKey = this.getChangedHolderKey(childViewHolderInt);
                    AbstractC4675m.c cVarRecordPostLayoutInformation = this.mItemAnimator.recordPostLayoutInformation(this.mState, childViewHolderInt);
                    AbstractC4667e0 abstractC4667e0M22625g = this.mViewInfoStore.m22625g(changedHolderKey);
                    if (abstractC4667e0M22625g == null || abstractC4667e0M22625g.shouldIgnore()) {
                        recyclerView2 = this;
                        recyclerView2.mViewInfoStore.m22622d(childViewHolderInt, cVarRecordPostLayoutInformation);
                    } else {
                        boolean zM22626h = this.mViewInfoStore.m22626h(abstractC4667e0M22625g);
                        boolean zM22626h2 = this.mViewInfoStore.m22626h(childViewHolderInt);
                        if (zM22626h && abstractC4667e0M22625g == childViewHolderInt) {
                            this.mViewInfoStore.m22622d(childViewHolderInt, cVarRecordPostLayoutInformation);
                        } else {
                            AbstractC4675m.c cVarM22632n = this.mViewInfoStore.m22632n(abstractC4667e0M22625g);
                            this.mViewInfoStore.m22622d(childViewHolderInt, cVarRecordPostLayoutInformation);
                            AbstractC4675m.c cVarM22631m = this.mViewInfoStore.m22631m(childViewHolderInt);
                            if (cVarM22632n == null) {
                                this.handleMissingPreInfoForChangeError(changedHolderKey, childViewHolderInt, abstractC4667e0M22625g);
                            } else {
                                recyclerView2 = this;
                                recyclerView2.animateChange(abstractC4667e0M22625g, childViewHolderInt, cVarM22632n, cVarM22631m, zM22626h, zM22626h2);
                            }
                        }
                        recyclerView2 = this;
                    }
                }
                iM22480g--;
                this = recyclerView2;
            }
            recyclerView = this;
            recyclerView.mViewInfoStore.m22633o(recyclerView.mViewInfoProcessCallback);
        } else {
            recyclerView = this;
        }
        recyclerView.mLayout.removeAndRecycleScrapInt(recyclerView.mRecycler);
        C4659a0 c4659a02 = recyclerView.mState;
        c4659a02.f25718c = c4659a02.f25721f;
        recyclerView.mDataSetHasChangedAfterLayout = false;
        recyclerView.mDispatchItemsChangedEvent = false;
        c4659a02.f25726k = false;
        c4659a02.f25727l = false;
        recyclerView.mLayout.mRequestedSimpleAnimations = false;
        ArrayList<AbstractC4667e0> arrayList = recyclerView.mRecycler.f25772b;
        if (arrayList != null) {
            arrayList.clear();
        }
        AbstractC4678p abstractC4678p = recyclerView.mLayout;
        if (abstractC4678p.mPrefetchMaxObservedInInitialPrefetch) {
            abstractC4678p.mPrefetchMaxCountObserved = 0;
            abstractC4678p.mPrefetchMaxObservedInInitialPrefetch = false;
            recyclerView.mRecycler.m22296P();
        }
        recyclerView.mLayout.onLayoutCompleted(recyclerView.mState);
        recyclerView.onExitLayoutOrScroll();
        recyclerView.stopInterceptRequestLayout(false);
        recyclerView.mViewInfoStore.m22624f();
        int[] iArr = recyclerView.mMinMaxLayoutPositions;
        if (recyclerView.didChildRangeChange(iArr[0], iArr[1])) {
            recyclerView.dispatchOnScrolled(0, 0);
        }
        recyclerView.recoverFocusFromState();
        recyclerView.resetFocusInfo();
    }

    private boolean dispatchToOnItemTouchListeners(MotionEvent motionEvent) {
        InterfaceC4682t interfaceC4682t = this.mInterceptingOnItemTouchListener;
        if (interfaceC4682t == null) {
            if (motionEvent.getAction() == 0) {
                return false;
            }
            return findInterceptingOnItemTouchListener(motionEvent);
        }
        interfaceC4682t.onTouchEvent(this, motionEvent);
        int action = motionEvent.getAction();
        if (action == 3 || action == 1) {
            this.mInterceptingOnItemTouchListener = null;
        }
        return true;
    }

    private boolean findInterceptingOnItemTouchListener(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        int size = this.mOnItemTouchListeners.size();
        for (int i14 = 0; i14 < size; i14++) {
            InterfaceC4682t interfaceC4682t = this.mOnItemTouchListeners.get(i14);
            if (interfaceC4682t.onInterceptTouchEvent(this, motionEvent) && action != 3) {
                this.mInterceptingOnItemTouchListener = interfaceC4682t;
                return true;
            }
        }
        return false;
    }

    private void findMinMaxChildLayoutPositions(int[] iArr) {
        int iM22480g = this.mChildHelper.m22480g();
        if (iM22480g == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i14 = Integer.MAX_VALUE;
        int i15 = Integer.MIN_VALUE;
        for (int i16 = 0; i16 < iM22480g; i16++) {
            AbstractC4667e0 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m22479f(i16));
            if (!childViewHolderInt.shouldIgnore()) {
                int layoutPosition = childViewHolderInt.getLayoutPosition();
                if (layoutPosition < i14) {
                    i14 = layoutPosition;
                }
                if (layoutPosition > i15) {
                    i15 = layoutPosition;
                }
            }
        }
        iArr[0] = i14;
        iArr[1] = i15;
    }

    public static RecyclerView findNestedRecyclerView(@NonNull View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i14 = 0; i14 < childCount; i14++) {
            RecyclerView recyclerViewFindNestedRecyclerView = findNestedRecyclerView(viewGroup.getChildAt(i14));
            if (recyclerViewFindNestedRecyclerView != null) {
                return recyclerViewFindNestedRecyclerView;
            }
        }
        return null;
    }

    private View findNextViewToFocus() {
        AbstractC4667e0 abstractC4667e0FindViewHolderForAdapterPosition;
        C4659a0 c4659a0 = this.mState;
        int i14 = c4659a0.f25728m;
        if (i14 == -1) {
            i14 = 0;
        }
        int iM22199b = c4659a0.m22199b();
        for (int i15 = i14; i15 < iM22199b; i15++) {
            AbstractC4667e0 abstractC4667e0FindViewHolderForAdapterPosition2 = findViewHolderForAdapterPosition(i15);
            if (abstractC4667e0FindViewHolderForAdapterPosition2 == null) {
                break;
            }
            if (abstractC4667e0FindViewHolderForAdapterPosition2.itemView.hasFocusable()) {
                return abstractC4667e0FindViewHolderForAdapterPosition2.itemView;
            }
        }
        int iMin = Math.min(iM22199b, i14);
        do {
            iMin--;
            if (iMin < 0 || (abstractC4667e0FindViewHolderForAdapterPosition = findViewHolderForAdapterPosition(iMin)) == null) {
                return null;
            }
        } while (!abstractC4667e0FindViewHolderForAdapterPosition.itemView.hasFocusable());
        return abstractC4667e0FindViewHolderForAdapterPosition.itemView;
    }

    public static AbstractC4667e0 getChildViewHolderInt(View view) {
        if (view == null) {
            return null;
        }
        return ((C4679q) view.getLayoutParams()).f25760d;
    }

    public static void getDecoratedBoundsWithMarginsInt(View view, Rect rect) {
        C4679q c4679q = (C4679q) view.getLayoutParams();
        Rect rect2 = c4679q.f25761e;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) c4679q).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) c4679q).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) c4679q).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) c4679q).bottomMargin);
    }

    private int getDeepestFocusedViewWithId(View view) {
        int id4 = view.getId();
        while (!view.isFocused() && (view instanceof ViewGroup) && view.hasFocus()) {
            view = ((ViewGroup) view).getFocusedChild();
            if (view.getId() != -1) {
                id4 = view.getId();
            }
        }
        return id4;
    }

    private String getFullClassName(Context context, String str) {
        if (str.charAt(0) == '.') {
            return context.getPackageName() + str;
        }
        if (str.contains(TypeaheadConstants.DOT_VALUE)) {
            return str;
        }
        return RecyclerView.class.getPackage().getName() + '.' + str;
    }

    private C46034f0 getScrollingChildHelper() {
        if (this.mScrollingChildHelper == null) {
            this.mScrollingChildHelper = new C46034f0(this);
        }
        return this.mScrollingChildHelper;
    }

    private float getSplineFlingDistance(int i14) {
        double dLog = Math.log((Math.abs(i14) * INFLEXION) / (this.mPhysicalCoef * SCROLL_FRICTION));
        float f14 = DECELERATION_RATE;
        return (float) (this.mPhysicalCoef * SCROLL_FRICTION * Math.exp((f14 / (f14 - 1.0d)) * dLog));
    }

    private void handleMissingPreInfoForChangeError(long j14, AbstractC4667e0 abstractC4667e0, AbstractC4667e0 abstractC4667e02) {
        int iM22480g = this.mChildHelper.m22480g();
        for (int i14 = 0; i14 < iM22480g; i14++) {
            AbstractC4667e0 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m22479f(i14));
            if (childViewHolderInt != abstractC4667e0 && getChangedHolderKey(childViewHolderInt) == j14) {
                AbstractC4670h abstractC4670h = this.mAdapter;
                if (abstractC4670h == null || !abstractC4670h.hasStableIds()) {
                    throw new IllegalStateException("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:" + childViewHolderInt + " \n View Holder 2:" + abstractC4667e0 + exceptionLabel());
                }
                throw new IllegalStateException("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:" + childViewHolderInt + " \n View Holder 2:" + abstractC4667e0 + exceptionLabel());
            }
        }
        Log.e(TAG, "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + abstractC4667e02 + " cannot be found but it is necessary for " + abstractC4667e0 + exceptionLabel());
    }

    private boolean hasUpdatedView() {
        int iM22480g = this.mChildHelper.m22480g();
        for (int i14 = 0; i14 < iM22480g; i14++) {
            AbstractC4667e0 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m22479f(i14));
            if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore() && childViewHolderInt.isUpdated()) {
                return true;
            }
        }
        return false;
    }

    @SuppressLint({"InlinedApi"})
    private void initAutofill() {
        if (C46023c1.m145042y(this) == 0) {
            C46023c1.m144956A0(this, 8);
        }
    }

    private void initChildrenHelper() {
        this.mChildHelper = new C4700f(new C4666e());
    }

    private boolean isPreferredNextFocus(View view, View view2, int i14) {
        int i15;
        if (view2 == null || view2 == this || view2 == view || findContainingItemView(view2) == null) {
            return false;
        }
        if (view == null || findContainingItemView(view) == null) {
            return true;
        }
        this.mTempRect.set(0, 0, view.getWidth(), view.getHeight());
        this.mTempRect2.set(0, 0, view2.getWidth(), view2.getHeight());
        offsetDescendantRectToMyCoords(view, this.mTempRect);
        offsetDescendantRectToMyCoords(view2, this.mTempRect2);
        char c14 = 65535;
        int i16 = this.mLayout.getLayoutDirection() == 1 ? -1 : 1;
        Rect rect = this.mTempRect;
        int i17 = rect.left;
        Rect rect2 = this.mTempRect2;
        int i18 = rect2.left;
        if ((i17 < i18 || rect.right <= i18) && rect.right < rect2.right) {
            i15 = 1;
        } else {
            int i19 = rect.right;
            int i24 = rect2.right;
            i15 = ((i19 > i24 || i17 >= i24) && i17 > i18) ? -1 : 0;
        }
        int i25 = rect.top;
        int i26 = rect2.top;
        if ((i25 < i26 || rect.bottom <= i26) && rect.bottom < rect2.bottom) {
            c14 = 1;
        } else {
            int i27 = rect.bottom;
            int i28 = rect2.bottom;
            if ((i27 <= i28 && i25 < i28) || i25 <= i26) {
                c14 = 0;
            }
        }
        if (i14 == 1) {
            return c14 < 0 || (c14 == 0 && i15 * i16 < 0);
        }
        if (i14 == 2) {
            return c14 > 0 || (c14 == 0 && i15 * i16 > 0);
        }
        if (i14 == 17) {
            return i15 < 0;
        }
        if (i14 == 33) {
            return c14 < 0;
        }
        if (i14 == 66) {
            return i15 > 0;
        }
        if (i14 == 130) {
            return c14 > 0;
        }
        throw new IllegalArgumentException("Invalid direction: " + i14 + exceptionLabel());
    }

    private void nestedScrollByInternal(int i14, int i15, MotionEvent motionEvent, int i16) {
        AbstractC4678p abstractC4678p = this.mLayout;
        if (abstractC4678p == null) {
            Log.e(TAG, "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.mLayoutSuppressed) {
            return;
        }
        int[] iArr = this.mReusableIntPair;
        iArr[0] = 0;
        iArr[1] = 0;
        boolean zCanScrollHorizontally = abstractC4678p.canScrollHorizontally();
        boolean zCanScrollVertically = this.mLayout.canScrollVertically();
        int i17 = zCanScrollVertically ? (zCanScrollHorizontally ? 1 : 0) | 2 : zCanScrollHorizontally ? 1 : 0;
        float height = motionEvent == null ? getHeight() / 2.0f : motionEvent.getY();
        float width = motionEvent == null ? getWidth() / 2.0f : motionEvent.getX();
        int iReleaseHorizontalGlow = i14 - releaseHorizontalGlow(i14, height);
        int iReleaseVerticalGlow = i15 - releaseVerticalGlow(i15, width);
        startNestedScroll(i17, i16);
        if (dispatchNestedPreScroll(zCanScrollHorizontally ? iReleaseHorizontalGlow : 0, zCanScrollVertically ? iReleaseVerticalGlow : 0, this.mReusableIntPair, this.mScrollOffset, i16)) {
            int[] iArr2 = this.mReusableIntPair;
            iReleaseHorizontalGlow -= iArr2[0];
            iReleaseVerticalGlow -= iArr2[1];
        }
        scrollByInternal(zCanScrollHorizontally ? iReleaseHorizontalGlow : 0, zCanScrollVertically ? iReleaseVerticalGlow : 0, motionEvent, i16);
        RunnableC4705k runnableC4705k = this.mGapWorker;
        if (runnableC4705k != null && (iReleaseHorizontalGlow != 0 || iReleaseVerticalGlow != 0)) {
            runnableC4705k.m22551f(this, iReleaseHorizontalGlow, iReleaseVerticalGlow);
        }
        stopNestedScroll(i16);
    }

    private void onPointerUp(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.mScrollPointerId) {
            int i14 = actionIndex == 0 ? 1 : 0;
            this.mScrollPointerId = motionEvent.getPointerId(i14);
            int x14 = (int) (motionEvent.getX(i14) + 0.5f);
            this.mLastTouchX = x14;
            this.mInitialTouchX = x14;
            int y14 = (int) (motionEvent.getY(i14) + 0.5f);
            this.mLastTouchY = y14;
            this.mInitialTouchY = y14;
        }
    }

    private boolean predictiveItemAnimationsEnabled() {
        return this.mItemAnimator != null && this.mLayout.supportsPredictiveItemAnimations();
    }

    private void processAdapterUpdatesAndSetAnimationFlags() {
        boolean z14;
        if (this.mDataSetHasChangedAfterLayout) {
            this.mAdapterHelper.m22454y();
            if (this.mDispatchItemsChangedEvent) {
                this.mLayout.onItemsChanged(this);
            }
        }
        if (predictiveItemAnimationsEnabled()) {
            this.mAdapterHelper.m22452w();
        } else {
            this.mAdapterHelper.m22439j();
        }
        boolean z15 = this.mItemsAddedOrRemoved || this.mItemsChanged;
        this.mState.f25726k = this.mFirstLayoutComplete && this.mItemAnimator != null && ((z14 = this.mDataSetHasChangedAfterLayout) || z15 || this.mLayout.mRequestedSimpleAnimations) && (!z14 || this.mAdapter.hasStableIds());
        C4659a0 c4659a0 = this.mState;
        c4659a0.f25727l = c4659a0.f25726k && z15 && !this.mDataSetHasChangedAfterLayout && predictiveItemAnimationsEnabled();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void pullGlows(float r7, float r8, float r9, float r10) {
        /*
            r6 = this;
            r0 = 0
            int r1 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            r2 = 1065353216(0x3f800000, float:1.0)
            r3 = 1
            if (r1 >= 0) goto L21
            r6.ensureLeftGlow()
            android.widget.EdgeEffect r1 = r6.mLeftGlow
            float r4 = -r8
            int r5 = r6.getWidth()
            float r5 = (float) r5
            float r4 = r4 / r5
            int r5 = r6.getHeight()
            float r5 = (float) r5
            float r9 = r9 / r5
            float r9 = r2 - r9
            androidx.core.widget.C3773d.m16604d(r1, r4, r9)
        L1f:
            r9 = r3
            goto L3c
        L21:
            int r1 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r1 <= 0) goto L3b
            r6.ensureRightGlow()
            android.widget.EdgeEffect r1 = r6.mRightGlow
            int r4 = r6.getWidth()
            float r4 = (float) r4
            float r4 = r8 / r4
            int r5 = r6.getHeight()
            float r5 = (float) r5
            float r9 = r9 / r5
            androidx.core.widget.C3773d.m16604d(r1, r4, r9)
            goto L1f
        L3b:
            r9 = 0
        L3c:
            int r1 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r1 >= 0) goto L56
            r6.ensureTopGlow()
            android.widget.EdgeEffect r9 = r6.mTopGlow
            float r1 = -r10
            int r2 = r6.getHeight()
            float r2 = (float) r2
            float r1 = r1 / r2
            int r2 = r6.getWidth()
            float r2 = (float) r2
            float r7 = r7 / r2
            androidx.core.widget.C3773d.m16604d(r9, r1, r7)
            goto L72
        L56:
            int r1 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r1 <= 0) goto L71
            r6.ensureBottomGlow()
            android.widget.EdgeEffect r9 = r6.mBottomGlow
            int r1 = r6.getHeight()
            float r1 = (float) r1
            float r1 = r10 / r1
            int r4 = r6.getWidth()
            float r4 = (float) r4
            float r7 = r7 / r4
            float r2 = r2 - r7
            androidx.core.widget.C3773d.m16604d(r9, r1, r2)
            goto L72
        L71:
            r3 = r9
        L72:
            if (r3 != 0) goto L7e
            int r7 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r7 != 0) goto L7e
            int r7 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r7 == 0) goto L7d
            goto L7e
        L7d:
            return
        L7e:
            p423m3.C46023c1.m145003e0(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.pullGlows(float, float, float, float):void");
    }

    private void recoverFocusFromState() {
        View viewFindViewById;
        if (!this.mPreserveFocusAfterLayout || this.mAdapter == null || !hasFocus() || getDescendantFocusability() == 393216) {
            return;
        }
        if (getDescendantFocusability() == 131072 && isFocused()) {
            return;
        }
        if (!isFocused()) {
            View focusedChild = getFocusedChild();
            if (!IGNORE_DETACHED_FOCUSED_CHILD || (focusedChild.getParent() != null && focusedChild.hasFocus())) {
                if (!this.mChildHelper.m22487n(focusedChild)) {
                    return;
                }
            } else if (this.mChildHelper.m22480g() == 0) {
                requestFocus();
                return;
            }
        }
        View viewFindNextViewToFocus = null;
        AbstractC4667e0 abstractC4667e0FindViewHolderForItemId = (this.mState.f25729n == -1 || !this.mAdapter.hasStableIds()) ? null : findViewHolderForItemId(this.mState.f25729n);
        if (abstractC4667e0FindViewHolderForItemId != null && !this.mChildHelper.m22487n(abstractC4667e0FindViewHolderForItemId.itemView) && abstractC4667e0FindViewHolderForItemId.itemView.hasFocusable()) {
            viewFindNextViewToFocus = abstractC4667e0FindViewHolderForItemId.itemView;
        } else if (this.mChildHelper.m22480g() > 0) {
            viewFindNextViewToFocus = findNextViewToFocus();
        }
        if (viewFindNextViewToFocus != null) {
            int i14 = this.mState.f25730o;
            if (i14 != -1 && (viewFindViewById = viewFindNextViewToFocus.findViewById(i14)) != null && viewFindViewById.isFocusable()) {
                viewFindNextViewToFocus = viewFindViewById;
            }
            viewFindNextViewToFocus.requestFocus();
        }
    }

    private void releaseGlows() {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.mLeftGlow;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = this.mLeftGlow.isFinished();
        } else {
            zIsFinished = false;
        }
        EdgeEffect edgeEffect2 = this.mTopGlow;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished |= this.mTopGlow.isFinished();
        }
        EdgeEffect edgeEffect3 = this.mRightGlow;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished |= this.mRightGlow.isFinished();
        }
        EdgeEffect edgeEffect4 = this.mBottomGlow;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished |= this.mBottomGlow.isFinished();
        }
        if (zIsFinished) {
            C46023c1.m145003e0(this);
        }
    }

    private int releaseHorizontalGlow(int i14, float f14) {
        float height = f14 / getHeight();
        float width = i14 / getWidth();
        EdgeEffect edgeEffect = this.mLeftGlow;
        float f15 = 0.0f;
        if (edgeEffect == null || C3773d.m16602b(edgeEffect) == 0.0f) {
            EdgeEffect edgeEffect2 = this.mRightGlow;
            if (edgeEffect2 != null && C3773d.m16602b(edgeEffect2) != 0.0f) {
                if (canScrollHorizontally(1)) {
                    this.mRightGlow.onRelease();
                } else {
                    float fM16604d = C3773d.m16604d(this.mRightGlow, width, height);
                    if (C3773d.m16602b(this.mRightGlow) == 0.0f) {
                        this.mRightGlow.onRelease();
                    }
                    f15 = fM16604d;
                }
                invalidate();
            }
        } else {
            if (canScrollHorizontally(-1)) {
                this.mLeftGlow.onRelease();
            } else {
                float f16 = -C3773d.m16604d(this.mLeftGlow, -width, 1.0f - height);
                if (C3773d.m16602b(this.mLeftGlow) == 0.0f) {
                    this.mLeftGlow.onRelease();
                }
                f15 = f16;
            }
            invalidate();
        }
        return Math.round(f15 * getWidth());
    }

    private int releaseVerticalGlow(int i14, float f14) {
        float width = f14 / getWidth();
        float height = i14 / getHeight();
        EdgeEffect edgeEffect = this.mTopGlow;
        float f15 = 0.0f;
        if (edgeEffect == null || C3773d.m16602b(edgeEffect) == 0.0f) {
            EdgeEffect edgeEffect2 = this.mBottomGlow;
            if (edgeEffect2 != null && C3773d.m16602b(edgeEffect2) != 0.0f) {
                if (canScrollVertically(1)) {
                    this.mBottomGlow.onRelease();
                } else {
                    float fM16604d = C3773d.m16604d(this.mBottomGlow, height, 1.0f - width);
                    if (C3773d.m16602b(this.mBottomGlow) == 0.0f) {
                        this.mBottomGlow.onRelease();
                    }
                    f15 = fM16604d;
                }
                invalidate();
            }
        } else {
            if (canScrollVertically(-1)) {
                this.mTopGlow.onRelease();
            } else {
                float f16 = -C3773d.m16604d(this.mTopGlow, -height, width);
                if (C3773d.m16602b(this.mTopGlow) == 0.0f) {
                    this.mTopGlow.onRelease();
                }
                f15 = f16;
            }
            invalidate();
        }
        return Math.round(f15 * getHeight());
    }

    private void requestChildOnScreen(@NonNull View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        this.mTempRect.set(0, 0, view3.getWidth(), view3.getHeight());
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof C4679q) {
            C4679q c4679q = (C4679q) layoutParams;
            if (!c4679q.f25762f) {
                Rect rect = c4679q.f25761e;
                Rect rect2 = this.mTempRect;
                rect2.left -= rect.left;
                rect2.right += rect.right;
                rect2.top -= rect.top;
                rect2.bottom += rect.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, this.mTempRect);
            offsetRectIntoDescendantCoords(view, this.mTempRect);
        }
        this.mLayout.requestChildRectangleOnScreen(this, view, this.mTempRect, !this.mFirstLayoutComplete, view2 == null);
    }

    private void resetFocusInfo() {
        C4659a0 c4659a0 = this.mState;
        c4659a0.f25729n = -1L;
        c4659a0.f25728m = -1;
        c4659a0.f25730o = -1;
    }

    private void resetScroll() {
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        stopNestedScroll(0);
        releaseGlows();
    }

    private void saveFocusInfo() {
        View focusedChild = (this.mPreserveFocusAfterLayout && hasFocus() && this.mAdapter != null) ? getFocusedChild() : null;
        AbstractC4667e0 abstractC4667e0FindContainingViewHolder = focusedChild != null ? findContainingViewHolder(focusedChild) : null;
        if (abstractC4667e0FindContainingViewHolder == null) {
            resetFocusInfo();
            return;
        }
        this.mState.f25729n = this.mAdapter.hasStableIds() ? abstractC4667e0FindContainingViewHolder.getItemId() : -1L;
        this.mState.f25728m = this.mDataSetHasChangedAfterLayout ? -1 : abstractC4667e0FindContainingViewHolder.isRemoved() ? abstractC4667e0FindContainingViewHolder.mOldPosition : abstractC4667e0FindContainingViewHolder.getAbsoluteAdapterPosition();
        this.mState.f25730o = getDeepestFocusedViewWithId(abstractC4667e0FindContainingViewHolder.itemView);
    }

    private void setAdapterInternal(AbstractC4670h<?> abstractC4670h, boolean z14, boolean z15) {
        AbstractC4670h abstractC4670h2 = this.mAdapter;
        if (abstractC4670h2 != null) {
            abstractC4670h2.unregisterAdapterDataObserver(this.mObserver);
            this.mAdapter.onDetachedFromRecyclerView(this);
        }
        if (!z14 || z15) {
            removeAndRecycleViews();
        }
        this.mAdapterHelper.m22454y();
        AbstractC4670h<?> abstractC4670h3 = this.mAdapter;
        this.mAdapter = abstractC4670h;
        if (abstractC4670h != null) {
            abstractC4670h.registerAdapterDataObserver(this.mObserver);
            abstractC4670h.onAttachedToRecyclerView(this);
        }
        AbstractC4678p abstractC4678p = this.mLayout;
        if (abstractC4678p != null) {
            abstractC4678p.onAdapterChanged(abstractC4670h3, this.mAdapter);
        }
        this.mRecycler.m22323y(abstractC4670h3, this.mAdapter, z14);
        this.mState.f25722g = true;
    }

    public static void setDebugAssertionsEnabled(boolean z14) {
        sDebugAssertionsEnabled = z14;
    }

    public static void setVerboseLoggingEnabled(boolean z14) {
        sVerboseLoggingEnabled = z14;
    }

    private boolean shouldAbsorb(@NonNull EdgeEffect edgeEffect, int i14, int i15) {
        if (i14 > 0) {
            return true;
        }
        return getSplineFlingDistance(-i14) < C3773d.m16602b(edgeEffect) * ((float) i15);
    }

    private boolean stopGlowAnimations(MotionEvent motionEvent) {
        boolean z14;
        EdgeEffect edgeEffect = this.mLeftGlow;
        if (edgeEffect == null || C3773d.m16602b(edgeEffect) == 0.0f || canScrollHorizontally(-1)) {
            z14 = false;
        } else {
            C3773d.m16604d(this.mLeftGlow, 0.0f, 1.0f - (motionEvent.getY() / getHeight()));
            z14 = true;
        }
        EdgeEffect edgeEffect2 = this.mRightGlow;
        if (edgeEffect2 != null && C3773d.m16602b(edgeEffect2) != 0.0f && !canScrollHorizontally(1)) {
            C3773d.m16604d(this.mRightGlow, 0.0f, motionEvent.getY() / getHeight());
            z14 = true;
        }
        EdgeEffect edgeEffect3 = this.mTopGlow;
        if (edgeEffect3 != null && C3773d.m16602b(edgeEffect3) != 0.0f && !canScrollVertically(-1)) {
            C3773d.m16604d(this.mTopGlow, 0.0f, motionEvent.getX() / getWidth());
            z14 = true;
        }
        EdgeEffect edgeEffect4 = this.mBottomGlow;
        if (edgeEffect4 == null || C3773d.m16602b(edgeEffect4) == 0.0f || canScrollVertically(1)) {
            return z14;
        }
        C3773d.m16604d(this.mBottomGlow, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
        return true;
    }

    private void stopScrollersInternal() {
        this.mViewFlinger.m22215f();
        AbstractC4678p abstractC4678p = this.mLayout;
        if (abstractC4678p != null) {
            abstractC4678p.stopSmoothScroller();
        }
    }

    public void absorbGlows(int i14, int i15) {
        if (i14 < 0) {
            ensureLeftGlow();
            if (this.mLeftGlow.isFinished()) {
                this.mLeftGlow.onAbsorb(-i14);
            }
        } else if (i14 > 0) {
            ensureRightGlow();
            if (this.mRightGlow.isFinished()) {
                this.mRightGlow.onAbsorb(i14);
            }
        }
        if (i15 < 0) {
            ensureTopGlow();
            if (this.mTopGlow.isFinished()) {
                this.mTopGlow.onAbsorb(-i15);
            }
        } else if (i15 > 0) {
            ensureBottomGlow();
            if (this.mBottomGlow.isFinished()) {
                this.mBottomGlow.onAbsorb(i15);
            }
        }
        if (i14 == 0 && i15 == 0) {
            return;
        }
        C46023c1.m145003e0(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i14, int i15) {
        AbstractC4678p abstractC4678p = this.mLayout;
        if (abstractC4678p == null || !abstractC4678p.onAddFocusables(this, arrayList, i14, i15)) {
            super.addFocusables(arrayList, i14, i15);
        }
    }

    public void addItemDecoration(@NonNull AbstractC4677o abstractC4677o, int i14) {
        AbstractC4678p abstractC4678p = this.mLayout;
        if (abstractC4678p != null) {
            abstractC4678p.assertNotInLayoutOrScroll("Cannot add item decoration during a scroll  or layout");
        }
        if (this.mItemDecorations.isEmpty()) {
            setWillNotDraw(false);
        }
        if (i14 < 0) {
            this.mItemDecorations.add(abstractC4677o);
        } else {
            this.mItemDecorations.add(i14, abstractC4677o);
        }
        markItemDecorInsetsDirty();
        requestLayout();
    }

    public void addOnChildAttachStateChangeListener(@NonNull InterfaceC4680r interfaceC4680r) {
        if (this.mOnChildAttachStateListeners == null) {
            this.mOnChildAttachStateListeners = new ArrayList();
        }
        this.mOnChildAttachStateListeners.add(interfaceC4680r);
    }

    public void addOnItemTouchListener(@NonNull InterfaceC4682t interfaceC4682t) {
        this.mOnItemTouchListeners.add(interfaceC4682t);
    }

    public void addOnScrollListener(@NonNull AbstractC4683u abstractC4683u) {
        if (this.mScrollListeners == null) {
            this.mScrollListeners = new ArrayList();
        }
        this.mScrollListeners.add(abstractC4683u);
    }

    public void addRecyclerListener(@NonNull InterfaceC4686x interfaceC4686x) {
        C42826i.m135055b(interfaceC4686x != null, "'listener' arg cannot be null.");
        this.mRecyclerListeners.add(interfaceC4686x);
    }

    public void animateAppearance(@NonNull AbstractC4667e0 abstractC4667e0, AbstractC4675m.c cVar, @NonNull AbstractC4675m.c cVar2) {
        abstractC4667e0.setIsRecyclable(false);
        if (this.mItemAnimator.animateAppearance(abstractC4667e0, cVar, cVar2)) {
            postAnimationRunner();
        }
    }

    public void animateDisappearance(@NonNull AbstractC4667e0 abstractC4667e0, @NonNull AbstractC4675m.c cVar, AbstractC4675m.c cVar2) {
        addAnimatingView(abstractC4667e0);
        abstractC4667e0.setIsRecyclable(false);
        if (this.mItemAnimator.animateDisappearance(abstractC4667e0, cVar, cVar2)) {
            postAnimationRunner();
        }
    }

    public void assertInLayoutOrScroll(String str) {
        if (isComputingLayout()) {
            return;
        }
        if (str == null) {
            throw new IllegalStateException("Cannot call this method unless RecyclerView is computing a layout or scrolling" + exceptionLabel());
        }
        throw new IllegalStateException(str + exceptionLabel());
    }

    public void assertNotInLayoutOrScroll(String str) {
        if (isComputingLayout()) {
            if (str != null) {
                throw new IllegalStateException(str);
            }
            throw new IllegalStateException("Cannot call this method while RecyclerView is computing a layout or scrolling" + exceptionLabel());
        }
        if (this.mDispatchScrollCounter > 0) {
            Log.w(TAG, "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException("" + exceptionLabel()));
        }
    }

    public boolean canReuseUpdatedViewHolder(AbstractC4667e0 abstractC4667e0) {
        AbstractC4675m abstractC4675m = this.mItemAnimator;
        return abstractC4675m == null || abstractC4675m.canReuseUpdatedViewHolder(abstractC4667e0, abstractC4667e0.getUnmodifiedPayloads());
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C4679q) && this.mLayout.checkLayoutParams((C4679q) layoutParams);
    }

    public void clearOldPositions() {
        int iM22483j = this.mChildHelper.m22483j();
        for (int i14 = 0; i14 < iM22483j; i14++) {
            AbstractC4667e0 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m22482i(i14));
            if (!childViewHolderInt.shouldIgnore()) {
                childViewHolderInt.clearOldPosition();
            }
        }
        this.mRecycler.m22302d();
    }

    public void clearOnChildAttachStateChangeListeners() {
        List<InterfaceC4680r> list = this.mOnChildAttachStateListeners;
        if (list != null) {
            list.clear();
        }
    }

    public void clearOnScrollListeners() {
        List<AbstractC4683u> list = this.mScrollListeners;
        if (list != null) {
            list.clear();
        }
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        AbstractC4678p abstractC4678p = this.mLayout;
        if (abstractC4678p != null && abstractC4678p.canScrollHorizontally()) {
            return this.mLayout.computeHorizontalScrollExtent(this.mState);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        AbstractC4678p abstractC4678p = this.mLayout;
        if (abstractC4678p != null && abstractC4678p.canScrollHorizontally()) {
            return this.mLayout.computeHorizontalScrollOffset(this.mState);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        AbstractC4678p abstractC4678p = this.mLayout;
        if (abstractC4678p != null && abstractC4678p.canScrollHorizontally()) {
            return this.mLayout.computeHorizontalScrollRange(this.mState);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        AbstractC4678p abstractC4678p = this.mLayout;
        if (abstractC4678p != null && abstractC4678p.canScrollVertically()) {
            return this.mLayout.computeVerticalScrollExtent(this.mState);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        AbstractC4678p abstractC4678p = this.mLayout;
        if (abstractC4678p != null && abstractC4678p.canScrollVertically()) {
            return this.mLayout.computeVerticalScrollOffset(this.mState);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        AbstractC4678p abstractC4678p = this.mLayout;
        if (abstractC4678p != null && abstractC4678p.canScrollVertically()) {
            return this.mLayout.computeVerticalScrollRange(this.mState);
        }
        return 0;
    }

    public void considerReleasingGlowsOnScroll(int i14, int i15) {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.mLeftGlow;
        if (edgeEffect == null || edgeEffect.isFinished() || i14 <= 0) {
            zIsFinished = false;
        } else {
            this.mLeftGlow.onRelease();
            zIsFinished = this.mLeftGlow.isFinished();
        }
        EdgeEffect edgeEffect2 = this.mRightGlow;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i14 < 0) {
            this.mRightGlow.onRelease();
            zIsFinished |= this.mRightGlow.isFinished();
        }
        EdgeEffect edgeEffect3 = this.mTopGlow;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i15 > 0) {
            this.mTopGlow.onRelease();
            zIsFinished |= this.mTopGlow.isFinished();
        }
        EdgeEffect edgeEffect4 = this.mBottomGlow;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i15 < 0) {
            this.mBottomGlow.onRelease();
            zIsFinished |= this.mBottomGlow.isFinished();
        }
        if (zIsFinished) {
            C46023c1.m145003e0(this);
        }
    }

    public int consumeFlingInHorizontalStretch(int i14) {
        return consumeFlingInStretch(i14, this.mLeftGlow, this.mRightGlow, getWidth());
    }

    public int consumeFlingInVerticalStretch(int i14) {
        return consumeFlingInStretch(i14, this.mTopGlow, this.mBottomGlow, getHeight());
    }

    public void consumePendingUpdateOperations() {
        if (!this.mFirstLayoutComplete || this.mDataSetHasChangedAfterLayout) {
            C33558p.m99682a(TRACE_ON_DATA_SET_CHANGE_LAYOUT_TAG);
            dispatchLayout();
            C33558p.m99683b();
            return;
        }
        if (this.mAdapterHelper.m22445p()) {
            if (!this.mAdapterHelper.m22444o(4) || this.mAdapterHelper.m22444o(11)) {
                if (this.mAdapterHelper.m22445p()) {
                    C33558p.m99682a(TRACE_ON_DATA_SET_CHANGE_LAYOUT_TAG);
                    dispatchLayout();
                    C33558p.m99683b();
                    return;
                }
                return;
            }
            C33558p.m99682a(TRACE_HANDLE_ADAPTER_UPDATES_TAG);
            startInterceptRequestLayout();
            onEnterLayoutOrScroll();
            this.mAdapterHelper.m22452w();
            if (!this.mLayoutWasDefered) {
                if (hasUpdatedView()) {
                    dispatchLayout();
                } else {
                    this.mAdapterHelper.m22438i();
                }
            }
            stopInterceptRequestLayout(true);
            onExitLayoutOrScroll();
            C33558p.m99683b();
        }
    }

    public void defaultOnMeasure(int i14, int i15) {
        setMeasuredDimension(AbstractC4678p.chooseSize(i14, getPaddingLeft() + getPaddingRight(), C46023c1.m144957B(this)), AbstractC4678p.chooseSize(i15, getPaddingTop() + getPaddingBottom(), C46023c1.m144955A(this)));
    }

    public void dispatchChildAttached(View view) {
        AbstractC4667e0 childViewHolderInt = getChildViewHolderInt(view);
        onChildAttachedToWindow(view);
        AbstractC4670h abstractC4670h = this.mAdapter;
        if (abstractC4670h != null && childViewHolderInt != null) {
            abstractC4670h.onViewAttachedToWindow(childViewHolderInt);
        }
        List<InterfaceC4680r> list = this.mOnChildAttachStateListeners;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.mOnChildAttachStateListeners.get(size).onChildViewAttachedToWindow(view);
            }
        }
    }

    public void dispatchChildDetached(View view) {
        AbstractC4667e0 childViewHolderInt = getChildViewHolderInt(view);
        onChildDetachedFromWindow(view);
        AbstractC4670h abstractC4670h = this.mAdapter;
        if (abstractC4670h != null && childViewHolderInt != null) {
            abstractC4670h.onViewDetachedFromWindow(childViewHolderInt);
        }
        List<InterfaceC4680r> list = this.mOnChildAttachStateListeners;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.mOnChildAttachStateListeners.get(size).onChildViewDetachedFromWindow(view);
            }
        }
    }

    public void dispatchLayout() {
        if (this.mAdapter == null) {
            Log.w(TAG, "No adapter attached; skipping layout");
            return;
        }
        if (this.mLayout == null) {
            Log.e(TAG, "No layout manager attached; skipping layout");
            return;
        }
        this.mState.f25725j = false;
        boolean z14 = this.mLastAutoMeasureSkippedDueToExact && !(this.mLastAutoMeasureNonExactMeasuredWidth == getWidth() && this.mLastAutoMeasureNonExactMeasuredHeight == getHeight());
        this.mLastAutoMeasureNonExactMeasuredWidth = 0;
        this.mLastAutoMeasureNonExactMeasuredHeight = 0;
        this.mLastAutoMeasureSkippedDueToExact = false;
        if (this.mState.f25720e == 1) {
            dispatchLayoutStep1();
            this.mLayout.setExactMeasureSpecsFrom(this);
            dispatchLayoutStep2();
        } else if (this.mAdapterHelper.m22446q() || z14 || this.mLayout.getWidth() != getWidth() || this.mLayout.getHeight() != getHeight()) {
            this.mLayout.setExactMeasureSpecsFrom(this);
            dispatchLayoutStep2();
        } else {
            this.mLayout.setExactMeasureSpecsFrom(this);
        }
        dispatchLayoutStep3();
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f14, float f15, boolean z14) {
        return getScrollingChildHelper().m145247a(f14, f15, z14);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f14, float f15) {
        return getScrollingChildHelper().m145248b(f14, f15);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i14, int i15, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().m145249c(i14, i15, iArr, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i14, int i15, int i16, int i17, int[] iArr) {
        return getScrollingChildHelper().m145252f(i14, i15, i16, i17, iArr);
    }

    public void dispatchOnScrollStateChanged(int i14) {
        AbstractC4678p abstractC4678p = this.mLayout;
        if (abstractC4678p != null) {
            abstractC4678p.onScrollStateChanged(i14);
        }
        onScrollStateChanged(i14);
        AbstractC4683u abstractC4683u = this.mScrollListener;
        if (abstractC4683u != null) {
            abstractC4683u.onScrollStateChanged(this, i14);
        }
        List<AbstractC4683u> list = this.mScrollListeners;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.mScrollListeners.get(size).onScrollStateChanged(this, i14);
            }
        }
    }

    public void dispatchOnScrolled(int i14, int i15) {
        this.mDispatchScrollCounter++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i14, scrollY - i15);
        onScrolled(i14, i15);
        AbstractC4683u abstractC4683u = this.mScrollListener;
        if (abstractC4683u != null) {
            abstractC4683u.onScrolled(this, i14, i15);
        }
        List<AbstractC4683u> list = this.mScrollListeners;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.mScrollListeners.get(size).onScrolled(this, i14, i15);
            }
        }
        this.mDispatchScrollCounter--;
    }

    public void dispatchPendingImportantForAccessibilityChanges() {
        int i14;
        for (int size = this.mPendingAccessibilityImportanceChange.size() - 1; size >= 0; size--) {
            AbstractC4667e0 abstractC4667e0 = this.mPendingAccessibilityImportanceChange.get(size);
            if (abstractC4667e0.itemView.getParent() == this && !abstractC4667e0.shouldIgnore() && (i14 = abstractC4667e0.mPendingAccessibilityState) != -1) {
                C46023c1.m145043y0(abstractC4667e0.itemView, i14);
                abstractC4667e0.mPendingAccessibilityState = -1;
            }
        }
        this.mPendingAccessibilityImportanceChange.clear();
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchSaveInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        boolean z14;
        super.draw(canvas);
        int size = this.mItemDecorations.size();
        boolean z15 = false;
        for (int i14 = 0; i14 < size; i14++) {
            this.mItemDecorations.get(i14).onDrawOver(canvas, this, this.mState);
        }
        EdgeEffect edgeEffect = this.mLeftGlow;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z14 = false;
        } else {
            int iSave = canvas.save();
            int paddingBottom = this.mClipToPadding ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.mLeftGlow;
            z14 = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect3 = this.mTopGlow;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int iSave2 = canvas.save();
            if (this.mClipToPadding) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.mTopGlow;
            z14 |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(iSave2);
        }
        EdgeEffect edgeEffect5 = this.mRightGlow;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int iSave3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.mClipToPadding ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(paddingTop, -width);
            EdgeEffect edgeEffect6 = this.mRightGlow;
            z14 |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(iSave3);
        }
        EdgeEffect edgeEffect7 = this.mBottomGlow;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int iSave4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.mClipToPadding) {
                canvas.translate((-getWidth()) + getPaddingRight(), (-getHeight()) + getPaddingBottom());
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.mBottomGlow;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z15 = true;
            }
            z14 |= z15;
            canvas.restoreToCount(iSave4);
        }
        if ((z14 || this.mItemAnimator == null || this.mItemDecorations.size() <= 0 || !this.mItemAnimator.isRunning()) ? z14 : true) {
            C46023c1.m145003e0(this);
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j14) {
        return super.drawChild(canvas, view, j14);
    }

    public void ensureBottomGlow() {
        if (this.mBottomGlow != null) {
            return;
        }
        EdgeEffect edgeEffectMo22205a = this.mEdgeEffectFactory.mo22205a(this, 3);
        this.mBottomGlow = edgeEffectMo22205a;
        if (this.mClipToPadding) {
            edgeEffectMo22205a.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffectMo22205a.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void ensureLeftGlow() {
        if (this.mLeftGlow != null) {
            return;
        }
        EdgeEffect edgeEffectMo22205a = this.mEdgeEffectFactory.mo22205a(this, 0);
        this.mLeftGlow = edgeEffectMo22205a;
        if (this.mClipToPadding) {
            edgeEffectMo22205a.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffectMo22205a.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public void ensureRightGlow() {
        if (this.mRightGlow != null) {
            return;
        }
        EdgeEffect edgeEffectMo22205a = this.mEdgeEffectFactory.mo22205a(this, 2);
        this.mRightGlow = edgeEffectMo22205a;
        if (this.mClipToPadding) {
            edgeEffectMo22205a.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffectMo22205a.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public void ensureTopGlow() {
        if (this.mTopGlow != null) {
            return;
        }
        EdgeEffect edgeEffectMo22205a = this.mEdgeEffectFactory.mo22205a(this, 1);
        this.mTopGlow = edgeEffectMo22205a;
        if (this.mClipToPadding) {
            edgeEffectMo22205a.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffectMo22205a.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public String exceptionLabel() {
        return " " + super.toString() + ", adapter:" + this.mAdapter + ", layout:" + this.mLayout + ", context:" + getContext();
    }

    public final void fillRemainingScrollValues(C4659a0 c4659a0) {
        if (getScrollState() != 2) {
            c4659a0.f25731p = 0;
            c4659a0.f25732q = 0;
        } else {
            OverScroller overScroller = this.mViewFlinger.f25737f;
            c4659a0.f25731p = overScroller.getFinalX() - overScroller.getCurrX();
            c4659a0.f25732q = overScroller.getFinalY() - overScroller.getCurrY();
        }
    }

    public View findChildViewUnder(float f14, float f15) {
        for (int iM22480g = this.mChildHelper.m22480g() - 1; iM22480g >= 0; iM22480g--) {
            View viewM22479f = this.mChildHelper.m22479f(iM22480g);
            float translationX = viewM22479f.getTranslationX();
            float translationY = viewM22479f.getTranslationY();
            if (f14 >= viewM22479f.getLeft() + translationX && f14 <= viewM22479f.getRight() + translationX && f15 >= viewM22479f.getTop() + translationY && f15 <= viewM22479f.getBottom() + translationY) {
                return viewM22479f;
            }
        }
        return null;
    }

    public View findContainingItemView(@NonNull View view) {
        ViewParent parent = view.getParent();
        while (parent != null && parent != this && (parent instanceof View)) {
            view = parent;
            parent = view.getParent();
        }
        if (parent == this) {
            return view;
        }
        return null;
    }

    public AbstractC4667e0 findContainingViewHolder(@NonNull View view) {
        View viewFindContainingItemView = findContainingItemView(view);
        if (viewFindContainingItemView == null) {
            return null;
        }
        return getChildViewHolder(viewFindContainingItemView);
    }

    public AbstractC4667e0 findViewHolderForAdapterPosition(int i14) {
        AbstractC4667e0 abstractC4667e0 = null;
        if (this.mDataSetHasChangedAfterLayout) {
            return null;
        }
        int iM22483j = this.mChildHelper.m22483j();
        for (int i15 = 0; i15 < iM22483j; i15++) {
            AbstractC4667e0 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m22482i(i15));
            if (childViewHolderInt != null && !childViewHolderInt.isRemoved() && getAdapterPositionInRecyclerView(childViewHolderInt) == i14) {
                if (!this.mChildHelper.m22487n(childViewHolderInt.itemView)) {
                    return childViewHolderInt;
                }
                abstractC4667e0 = childViewHolderInt;
            }
        }
        return abstractC4667e0;
    }

    public AbstractC4667e0 findViewHolderForItemId(long j14) {
        AbstractC4670h abstractC4670h = this.mAdapter;
        AbstractC4667e0 abstractC4667e0 = null;
        if (abstractC4670h != null && abstractC4670h.hasStableIds()) {
            int iM22483j = this.mChildHelper.m22483j();
            for (int i14 = 0; i14 < iM22483j; i14++) {
                AbstractC4667e0 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m22482i(i14));
                if (childViewHolderInt != null && !childViewHolderInt.isRemoved() && childViewHolderInt.getItemId() == j14) {
                    if (!this.mChildHelper.m22487n(childViewHolderInt.itemView)) {
                        return childViewHolderInt;
                    }
                    abstractC4667e0 = childViewHolderInt;
                }
            }
        }
        return abstractC4667e0;
    }

    public AbstractC4667e0 findViewHolderForLayoutPosition(int i14) {
        return findViewHolderForPosition(i14, false);
    }

    @Deprecated
    public AbstractC4667e0 findViewHolderForPosition(int i14) {
        return findViewHolderForPosition(i14, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v5 */
    public boolean fling(int i14, int i15) {
        int iMax;
        int i16;
        AbstractC4678p abstractC4678p = this.mLayout;
        if (abstractC4678p == null) {
            Log.e(TAG, "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return false;
        }
        if (this.mLayoutSuppressed) {
            return false;
        }
        int iCanScrollHorizontally = abstractC4678p.canScrollHorizontally();
        boolean zCanScrollVertically = this.mLayout.canScrollVertically();
        if (iCanScrollHorizontally == 0 || Math.abs(i14) < this.mMinFlingVelocity) {
            i14 = 0;
        }
        if (!zCanScrollVertically || Math.abs(i15) < this.mMinFlingVelocity) {
            i15 = 0;
        }
        if (i14 == 0 && i15 == 0) {
            return false;
        }
        if (i14 == 0) {
            iMax = 0;
        } else {
            EdgeEffect edgeEffect = this.mLeftGlow;
            if (edgeEffect == null || C3773d.m16602b(edgeEffect) == 0.0f) {
                EdgeEffect edgeEffect2 = this.mRightGlow;
                if (edgeEffect2 != null && C3773d.m16602b(edgeEffect2) != 0.0f) {
                    if (shouldAbsorb(this.mRightGlow, i14, getWidth())) {
                        this.mRightGlow.onAbsorb(i14);
                        i14 = 0;
                    }
                    iMax = i14;
                    i14 = 0;
                }
                iMax = 0;
            } else {
                int i17 = -i14;
                if (shouldAbsorb(this.mLeftGlow, i17, getWidth())) {
                    this.mLeftGlow.onAbsorb(i17);
                    i14 = 0;
                }
                iMax = i14;
                i14 = 0;
            }
        }
        if (i15 == 0) {
            i16 = i15;
            i15 = 0;
        } else {
            EdgeEffect edgeEffect3 = this.mTopGlow;
            if (edgeEffect3 == null || C3773d.m16602b(edgeEffect3) == 0.0f) {
                EdgeEffect edgeEffect4 = this.mBottomGlow;
                if (edgeEffect4 != null && C3773d.m16602b(edgeEffect4) != 0.0f) {
                    if (shouldAbsorb(this.mBottomGlow, i15, getHeight())) {
                        this.mBottomGlow.onAbsorb(i15);
                        i15 = 0;
                    }
                    i16 = 0;
                }
                i16 = i15;
                i15 = 0;
            } else {
                int i18 = -i15;
                if (shouldAbsorb(this.mTopGlow, i18, getHeight())) {
                    this.mTopGlow.onAbsorb(i18);
                    i15 = 0;
                }
                i16 = 0;
            }
        }
        if (iMax != 0 || i15 != 0) {
            int i19 = this.mMaxFlingVelocity;
            iMax = Math.max(-i19, Math.min(iMax, i19));
            int i24 = this.mMaxFlingVelocity;
            i15 = Math.max(-i24, Math.min(i15, i24));
            this.mViewFlinger.m22211b(iMax, i15);
        }
        if (i14 == 0 && i16 == 0) {
            return (iMax == 0 && i15 == 0) ? false : true;
        }
        float f14 = i14;
        float f15 = i16;
        if (!dispatchNestedPreFling(f14, f15)) {
            boolean z14 = iCanScrollHorizontally != 0 || zCanScrollVertically;
            dispatchNestedFling(f14, f15, z14);
            AbstractC4681s abstractC4681s = this.mOnFlingListener;
            if (abstractC4681s != null && abstractC4681s.mo22265a(i14, i16)) {
                return true;
            }
            if (z14) {
                if (zCanScrollVertically) {
                    iCanScrollHorizontally = (iCanScrollHorizontally == true ? 1 : 0) | 2;
                }
                startNestedScroll(iCanScrollHorizontally, 1);
                int i25 = this.mMaxFlingVelocity;
                int iMax2 = Math.max(-i25, Math.min(i14, i25));
                int i26 = this.mMaxFlingVelocity;
                this.mViewFlinger.m22211b(iMax2, Math.max(-i26, Math.min(i16, i26)));
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public View focusSearch(View view, int i14) {
        View viewOnFocusSearchFailed;
        boolean z14;
        View viewOnInterceptFocusSearch = this.mLayout.onInterceptFocusSearch(view, i14);
        if (viewOnInterceptFocusSearch != null) {
            return viewOnInterceptFocusSearch;
        }
        boolean z15 = (this.mAdapter == null || this.mLayout == null || isComputingLayout() || this.mLayoutSuppressed) ? false : true;
        FocusFinder focusFinder = FocusFinder.getInstance();
        if (z15 && (i14 == 2 || i14 == 1)) {
            if (this.mLayout.canScrollVertically()) {
                int i15 = i14 == 2 ? 130 : 33;
                z14 = focusFinder.findNextFocus(this, view, i15) == null;
                if (FORCE_ABS_FOCUS_SEARCH_DIRECTION) {
                    i14 = i15;
                }
            } else {
                z14 = false;
            }
            if (!z14 && this.mLayout.canScrollHorizontally()) {
                int i16 = (this.mLayout.getLayoutDirection() == 1) ^ (i14 == 2) ? 66 : 17;
                boolean z16 = focusFinder.findNextFocus(this, view, i16) == null;
                if (FORCE_ABS_FOCUS_SEARCH_DIRECTION) {
                    i14 = i16;
                }
                z14 = z16;
            }
            if (z14) {
                consumePendingUpdateOperations();
                if (findContainingItemView(view) == null) {
                    return null;
                }
                startInterceptRequestLayout();
                this.mLayout.onFocusSearchFailed(view, i14, this.mRecycler, this.mState);
                stopInterceptRequestLayout(false);
            }
            viewOnFocusSearchFailed = focusFinder.findNextFocus(this, view, i14);
        } else {
            View viewFindNextFocus = focusFinder.findNextFocus(this, view, i14);
            if (viewFindNextFocus == null && z15) {
                consumePendingUpdateOperations();
                if (findContainingItemView(view) == null) {
                    return null;
                }
                startInterceptRequestLayout();
                viewOnFocusSearchFailed = this.mLayout.onFocusSearchFailed(view, i14, this.mRecycler, this.mState);
                stopInterceptRequestLayout(false);
            } else {
                viewOnFocusSearchFailed = viewFindNextFocus;
            }
        }
        if (viewOnFocusSearchFailed == null || viewOnFocusSearchFailed.hasFocusable()) {
            return isPreferredNextFocus(view, viewOnFocusSearchFailed, i14) ? viewOnFocusSearchFailed : super.focusSearch(view, i14);
        }
        if (getFocusedChild() == null) {
            return super.focusSearch(view, i14);
        }
        requestChildOnScreen(viewOnFocusSearchFailed, null);
        return view;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        AbstractC4678p abstractC4678p = this.mLayout;
        if (abstractC4678p != null) {
            return abstractC4678p.generateDefaultLayoutParams();
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + exceptionLabel());
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        AbstractC4678p abstractC4678p = this.mLayout;
        if (abstractC4678p != null) {
            return abstractC4678p.generateLayoutParams(getContext(), attributeSet);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + exceptionLabel());
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public AbstractC4670h getAdapter() {
        return this.mAdapter;
    }

    public int getAdapterPositionInRecyclerView(AbstractC4667e0 abstractC4667e0) {
        if (abstractC4667e0.hasAnyOfTheFlags(524) || !abstractC4667e0.isBound()) {
            return -1;
        }
        return this.mAdapterHelper.m22434e(abstractC4667e0.mPosition);
    }

    @Override // android.view.View
    public int getBaseline() {
        AbstractC4678p abstractC4678p = this.mLayout;
        return abstractC4678p != null ? abstractC4678p.getBaseline() : super.getBaseline();
    }

    public long getChangedHolderKey(AbstractC4667e0 abstractC4667e0) {
        return this.mAdapter.hasStableIds() ? abstractC4667e0.getItemId() : abstractC4667e0.mPosition;
    }

    public int getChildAdapterPosition(@NonNull View view) {
        AbstractC4667e0 childViewHolderInt = getChildViewHolderInt(view);
        if (childViewHolderInt != null) {
            return childViewHolderInt.getAbsoluteAdapterPosition();
        }
        return -1;
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i14, int i15) {
        return super.getChildDrawingOrder(i14, i15);
    }

    public long getChildItemId(@NonNull View view) {
        AbstractC4667e0 childViewHolderInt;
        AbstractC4670h abstractC4670h = this.mAdapter;
        if (abstractC4670h == null || !abstractC4670h.hasStableIds() || (childViewHolderInt = getChildViewHolderInt(view)) == null) {
            return -1L;
        }
        return childViewHolderInt.getItemId();
    }

    public int getChildLayoutPosition(@NonNull View view) {
        AbstractC4667e0 childViewHolderInt = getChildViewHolderInt(view);
        if (childViewHolderInt != null) {
            return childViewHolderInt.getLayoutPosition();
        }
        return -1;
    }

    @Deprecated
    public int getChildPosition(@NonNull View view) {
        return getChildAdapterPosition(view);
    }

    public AbstractC4667e0 getChildViewHolder(@NonNull View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return getChildViewHolderInt(view);
        }
        throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.mClipToPadding;
    }

    public C4713s getCompatAccessibilityDelegate() {
        return this.mAccessibilityDelegate;
    }

    public void getDecoratedBoundsWithMargins(@NonNull View view, @NonNull Rect rect) {
        getDecoratedBoundsWithMarginsInt(view, rect);
    }

    @NonNull
    public C4674l getEdgeEffectFactory() {
        return this.mEdgeEffectFactory;
    }

    public AbstractC4675m getItemAnimator() {
        return this.mItemAnimator;
    }

    public Rect getItemDecorInsetsForChild(View view) {
        C4679q c4679q = (C4679q) view.getLayoutParams();
        if (!c4679q.f25762f) {
            return c4679q.f25761e;
        }
        if (this.mState.m22202e() && (c4679q.m22262b() || c4679q.m22264d())) {
            return c4679q.f25761e;
        }
        Rect rect = c4679q.f25761e;
        rect.set(0, 0, 0, 0);
        int size = this.mItemDecorations.size();
        for (int i14 = 0; i14 < size; i14++) {
            this.mTempRect.set(0, 0, 0, 0);
            this.mItemDecorations.get(i14).getItemOffsets(this.mTempRect, view, this, this.mState);
            int i15 = rect.left;
            Rect rect2 = this.mTempRect;
            rect.left = i15 + rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        c4679q.f25762f = false;
        return rect;
    }

    @NonNull
    public AbstractC4677o getItemDecorationAt(int i14) {
        int itemDecorationCount = getItemDecorationCount();
        if (i14 >= 0 && i14 < itemDecorationCount) {
            return this.mItemDecorations.get(i14);
        }
        throw new IndexOutOfBoundsException(i14 + " is an invalid index for size " + itemDecorationCount);
    }

    public int getItemDecorationCount() {
        return this.mItemDecorations.size();
    }

    public AbstractC4678p getLayoutManager() {
        return this.mLayout;
    }

    public int getMaxFlingVelocity() {
        return this.mMaxFlingVelocity;
    }

    public int getMinFlingVelocity() {
        return this.mMinFlingVelocity;
    }

    public long getNanoTime() {
        if (ALLOW_THREAD_GAP_WORK) {
            return System.nanoTime();
        }
        return 0L;
    }

    public AbstractC4681s getOnFlingListener() {
        return this.mOnFlingListener;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.mPreserveFocusAfterLayout;
    }

    @NonNull
    public C4684v getRecycledViewPool() {
        return this.mRecycler.m22307i();
    }

    public int getScrollState() {
        return this.mScrollState;
    }

    public boolean hasFixedSize() {
        return this.mHasFixedSize;
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().m145257k();
    }

    public boolean hasPendingAdapterUpdates() {
        return !this.mFirstLayoutComplete || this.mDataSetHasChangedAfterLayout || this.mAdapterHelper.m22445p();
    }

    public void initAdapterManager() {
        this.mAdapterHelper = new C4695a(new C4668f());
    }

    public void initFastScroller(StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2) {
        if (stateListDrawable != null && drawable != null && stateListDrawable2 != null && drawable2 != null) {
            Resources resources = getContext().getResources();
            new C4704j(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(C4649R.dimen.fastscroll_default_thickness), resources.getDimensionPixelSize(C4649R.dimen.fastscroll_minimum_range), resources.getDimensionPixelOffset(C4649R.dimen.fastscroll_margin));
        } else {
            throw new IllegalArgumentException("Trying to set fast scroller without both required drawables." + exceptionLabel());
        }
    }

    public void invalidateGlows() {
        this.mBottomGlow = null;
        this.mTopGlow = null;
        this.mRightGlow = null;
        this.mLeftGlow = null;
    }

    public void invalidateItemDecorations() {
        if (this.mItemDecorations.size() == 0) {
            return;
        }
        AbstractC4678p abstractC4678p = this.mLayout;
        if (abstractC4678p != null) {
            abstractC4678p.assertNotInLayoutOrScroll("Cannot invalidate item decorations during a scroll or layout");
        }
        markItemDecorInsetsDirty();
        requestLayout();
    }

    public boolean isAccessibilityEnabled() {
        AccessibilityManager accessibilityManager = this.mAccessibilityManager;
        return accessibilityManager != null && accessibilityManager.isEnabled();
    }

    public boolean isAnimating() {
        AbstractC4675m abstractC4675m = this.mItemAnimator;
        return abstractC4675m != null && abstractC4675m.isRunning();
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return this.mIsAttached;
    }

    public boolean isComputingLayout() {
        return this.mLayoutOrScrollCounter > 0;
    }

    @Deprecated
    public boolean isLayoutFrozen() {
        return isLayoutSuppressed();
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.mLayoutSuppressed;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().m145259m();
    }

    public void jumpToPositionForSmoothScroller(int i14) {
        if (this.mLayout == null) {
            return;
        }
        setScrollState(2);
        this.mLayout.scrollToPosition(i14);
        awakenScrollBars();
    }

    public void markItemDecorInsetsDirty() {
        int iM22483j = this.mChildHelper.m22483j();
        for (int i14 = 0; i14 < iM22483j; i14++) {
            ((C4679q) this.mChildHelper.m22482i(i14).getLayoutParams()).f25762f = true;
        }
        this.mRecycler.m22317s();
    }

    public void markKnownViewsInvalid() {
        int iM22483j = this.mChildHelper.m22483j();
        for (int i14 = 0; i14 < iM22483j; i14++) {
            AbstractC4667e0 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m22482i(i14));
            if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore()) {
                childViewHolderInt.addFlags(6);
            }
        }
        markItemDecorInsetsDirty();
        this.mRecycler.m22318t();
    }

    public void nestedScrollBy(int i14, int i15) {
        nestedScrollByInternal(i14, i15, null, 1);
    }

    public void offsetChildrenHorizontal(int i14) {
        int iM22480g = this.mChildHelper.m22480g();
        for (int i15 = 0; i15 < iM22480g; i15++) {
            this.mChildHelper.m22479f(i15).offsetLeftAndRight(i14);
        }
    }

    public void offsetChildrenVertical(int i14) {
        int iM22480g = this.mChildHelper.m22480g();
        for (int i15 = 0; i15 < iM22480g; i15++) {
            this.mChildHelper.m22479f(i15).offsetTopAndBottom(i14);
        }
    }

    public void offsetPositionRecordsForInsert(int i14, int i15) {
        int iM22483j = this.mChildHelper.m22483j();
        for (int i16 = 0; i16 < iM22483j; i16++) {
            AbstractC4667e0 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m22482i(i16));
            if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore() && childViewHolderInt.mPosition >= i14) {
                if (sVerboseLoggingEnabled) {
                    Log.d(TAG, "offsetPositionRecordsForInsert attached child " + i16 + " holder " + childViewHolderInt + " now at position " + (childViewHolderInt.mPosition + i15));
                }
                childViewHolderInt.offsetPosition(i15, false);
                this.mState.f25722g = true;
            }
        }
        this.mRecycler.m22320v(i14, i15);
        requestLayout();
    }

    public void offsetPositionRecordsForMove(int i14, int i15) {
        int i16;
        int i17;
        int i18;
        int i19;
        int iM22483j = this.mChildHelper.m22483j();
        if (i14 < i15) {
            i18 = -1;
            i17 = i14;
            i16 = i15;
        } else {
            i16 = i14;
            i17 = i15;
            i18 = 1;
        }
        for (int i24 = 0; i24 < iM22483j; i24++) {
            AbstractC4667e0 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m22482i(i24));
            if (childViewHolderInt != null && (i19 = childViewHolderInt.mPosition) >= i17 && i19 <= i16) {
                if (sVerboseLoggingEnabled) {
                    Log.d(TAG, "offsetPositionRecordsForMove attached child " + i24 + " holder " + childViewHolderInt);
                }
                if (childViewHolderInt.mPosition == i14) {
                    childViewHolderInt.offsetPosition(i15 - i14, false);
                } else {
                    childViewHolderInt.offsetPosition(i18, false);
                }
                this.mState.f25722g = true;
            }
        }
        this.mRecycler.m22321w(i14, i15);
        requestLayout();
    }

    public void offsetPositionRecordsForRemove(int i14, int i15, boolean z14) {
        int i16 = i14 + i15;
        int iM22483j = this.mChildHelper.m22483j();
        for (int i17 = 0; i17 < iM22483j; i17++) {
            AbstractC4667e0 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m22482i(i17));
            if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore()) {
                int i18 = childViewHolderInt.mPosition;
                if (i18 >= i16) {
                    if (sVerboseLoggingEnabled) {
                        Log.d(TAG, "offsetPositionRecordsForRemove attached child " + i17 + " holder " + childViewHolderInt + " now at position " + (childViewHolderInt.mPosition - i15));
                    }
                    childViewHolderInt.offsetPosition(-i15, z14);
                    this.mState.f25722g = true;
                } else if (i18 >= i14) {
                    if (sVerboseLoggingEnabled) {
                        Log.d(TAG, "offsetPositionRecordsForRemove attached child " + i17 + " holder " + childViewHolderInt + " now REMOVED");
                    }
                    childViewHolderInt.flagRemovedAndOffsetPosition(i14 - 1, -i15, z14);
                    this.mState.f25722g = true;
                }
            }
        }
        this.mRecycler.m22322x(i14, i15, z14);
        requestLayout();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0053  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onAttachedToWindow() {
        /*
            r5 = this;
            super.onAttachedToWindow()
            r0 = 0
            r5.mLayoutOrScrollCounter = r0
            r1 = 1
            r5.mIsAttached = r1
            boolean r2 = r5.mFirstLayoutComplete
            if (r2 == 0) goto L14
            boolean r2 = r5.isLayoutRequested()
            if (r2 != 0) goto L14
            goto L15
        L14:
            r1 = r0
        L15:
            r5.mFirstLayoutComplete = r1
            androidx.recyclerview.widget.RecyclerView$w r1 = r5.mRecycler
            r1.m22324z()
            androidx.recyclerview.widget.RecyclerView$p r1 = r5.mLayout
            if (r1 == 0) goto L23
            r1.dispatchAttachedToWindow(r5)
        L23:
            r5.mPostedAnimatorRunner = r0
            boolean r0 = androidx.recyclerview.widget.RecyclerView.ALLOW_THREAD_GAP_WORK
            if (r0 == 0) goto L66
            java.lang.ThreadLocal<androidx.recyclerview.widget.k> r0 = androidx.recyclerview.widget.RunnableC4705k.f25993h
            java.lang.Object r1 = r0.get()
            androidx.recyclerview.widget.k r1 = (androidx.recyclerview.widget.RunnableC4705k) r1
            r5.mGapWorker = r1
            if (r1 != 0) goto L61
            androidx.recyclerview.widget.k r1 = new androidx.recyclerview.widget.k
            r1.<init>()
            r5.mGapWorker = r1
            android.view.Display r1 = p423m3.C46023c1.m145032t(r5)
            boolean r2 = r5.isInEditMode()
            if (r2 != 0) goto L53
            if (r1 == 0) goto L53
            float r1 = r1.getRefreshRate()
            r2 = 1106247680(0x41f00000, float:30.0)
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 < 0) goto L53
            goto L55
        L53:
            r1 = 1114636288(0x42700000, float:60.0)
        L55:
            androidx.recyclerview.widget.k r2 = r5.mGapWorker
            r3 = 1315859240(0x4e6e6b28, float:1.0E9)
            float r3 = r3 / r1
            long r3 = (long) r3
            r2.f25997f = r3
            r0.set(r2)
        L61:
            androidx.recyclerview.widget.k r0 = r5.mGapWorker
            r0.m22547a(r5)
        L66:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onAttachedToWindow():void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        RunnableC4705k runnableC4705k;
        super.onDetachedFromWindow();
        AbstractC4675m abstractC4675m = this.mItemAnimator;
        if (abstractC4675m != null) {
            abstractC4675m.endAnimations();
        }
        stopScroll();
        this.mIsAttached = false;
        AbstractC4678p abstractC4678p = this.mLayout;
        if (abstractC4678p != null) {
            abstractC4678p.dispatchDetachedFromWindow(this, this.mRecycler);
        }
        this.mPendingAccessibilityImportanceChange.clear();
        removeCallbacks(this.mItemAnimatorRunner);
        this.mViewInfoStore.m22628j();
        this.mRecycler.m22281A();
        C7481a.m31363c(this);
        if (!ALLOW_THREAD_GAP_WORK || (runnableC4705k = this.mGapWorker) == null) {
            return;
        }
        runnableC4705k.m22555j(this);
        this.mGapWorker = null;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int size = this.mItemDecorations.size();
        for (int i14 = 0; i14 < size; i14++) {
            this.mItemDecorations.get(i14).onDraw(canvas, this, this.mState);
        }
    }

    public void onEnterLayoutOrScroll() {
        this.mLayoutOrScrollCounter++;
    }

    public void onExitLayoutOrScroll() {
        onExitLayoutOrScroll(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006c  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onGenericMotionEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            androidx.recyclerview.widget.RecyclerView$p r0 = r5.mLayout
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            boolean r0 = r5.mLayoutSuppressed
            if (r0 == 0) goto Lb
            return r1
        Lb:
            int r0 = r6.getAction()
            r2 = 8
            if (r0 != r2) goto L78
            int r0 = r6.getSource()
            r0 = r0 & 2
            r2 = 0
            if (r0 == 0) goto L3e
            androidx.recyclerview.widget.RecyclerView$p r0 = r5.mLayout
            boolean r0 = r0.canScrollVertically()
            if (r0 == 0) goto L2c
            r0 = 9
            float r0 = r6.getAxisValue(r0)
            float r0 = -r0
            goto L2d
        L2c:
            r0 = r2
        L2d:
            androidx.recyclerview.widget.RecyclerView$p r3 = r5.mLayout
            boolean r3 = r3.canScrollHorizontally()
            if (r3 == 0) goto L3c
            r3 = 10
            float r3 = r6.getAxisValue(r3)
            goto L64
        L3c:
            r3 = r2
            goto L64
        L3e:
            int r0 = r6.getSource()
            r3 = 4194304(0x400000, float:5.877472E-39)
            r0 = r0 & r3
            if (r0 == 0) goto L62
            r0 = 26
            float r0 = r6.getAxisValue(r0)
            androidx.recyclerview.widget.RecyclerView$p r3 = r5.mLayout
            boolean r3 = r3.canScrollVertically()
            if (r3 == 0) goto L57
            float r0 = -r0
            goto L3c
        L57:
            androidx.recyclerview.widget.RecyclerView$p r3 = r5.mLayout
            boolean r3 = r3.canScrollHorizontally()
            if (r3 == 0) goto L62
            r3 = r0
            r0 = r2
            goto L64
        L62:
            r0 = r2
            r3 = r0
        L64:
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto L6c
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r2 == 0) goto L78
        L6c:
            float r2 = r5.mScaledHorizontalScrollFactor
            float r3 = r3 * r2
            int r2 = (int) r3
            float r3 = r5.mScaledVerticalScrollFactor
            float r0 = r0 * r3
            int r0 = (int) r0
            r3 = 1
            r5.nestedScrollByInternal(r2, r0, r6, r3)
        L78:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onGenericMotionEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z14;
        if (this.mLayoutSuppressed) {
            return false;
        }
        this.mInterceptingOnItemTouchListener = null;
        if (findInterceptingOnItemTouchListener(motionEvent)) {
            cancelScroll();
            return true;
        }
        AbstractC4678p abstractC4678p = this.mLayout;
        if (abstractC4678p == null) {
            return false;
        }
        boolean zCanScrollHorizontally = abstractC4678p.canScrollHorizontally();
        boolean zCanScrollVertically = this.mLayout.canScrollVertically();
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        this.mVelocityTracker.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            if (this.mIgnoreMotionEventTillDown) {
                this.mIgnoreMotionEventTillDown = false;
            }
            this.mScrollPointerId = motionEvent.getPointerId(0);
            int x14 = (int) (motionEvent.getX() + 0.5f);
            this.mLastTouchX = x14;
            this.mInitialTouchX = x14;
            int y14 = (int) (motionEvent.getY() + 0.5f);
            this.mLastTouchY = y14;
            this.mInitialTouchY = y14;
            if (stopGlowAnimations(motionEvent) || this.mScrollState == 2) {
                getParent().requestDisallowInterceptTouchEvent(true);
                setScrollState(1);
                stopNestedScroll(1);
            }
            int[] iArr = this.mNestedOffsets;
            iArr[1] = 0;
            iArr[0] = 0;
            int i14 = zCanScrollHorizontally;
            if (zCanScrollVertically) {
                i14 = (zCanScrollHorizontally ? 1 : 0) | 2;
            }
            startNestedScroll(i14, 0);
        } else if (actionMasked == 1) {
            this.mVelocityTracker.clear();
            stopNestedScroll(0);
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.mScrollPointerId);
            if (iFindPointerIndex < 0) {
                Log.e(TAG, "Error processing scroll; pointer index for id " + this.mScrollPointerId + " not found. Did any MotionEvents get skipped?");
                return false;
            }
            int x15 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
            int y15 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
            if (this.mScrollState != 1) {
                int i15 = x15 - this.mInitialTouchX;
                int i16 = y15 - this.mInitialTouchY;
                if (zCanScrollHorizontally == 0 || Math.abs(i15) <= this.mTouchSlop) {
                    z14 = false;
                } else {
                    this.mLastTouchX = x15;
                    z14 = true;
                }
                if (zCanScrollVertically && Math.abs(i16) > this.mTouchSlop) {
                    this.mLastTouchY = y15;
                    z14 = true;
                }
                if (z14) {
                    setScrollState(1);
                }
            }
        } else if (actionMasked == 3) {
            cancelScroll();
        } else if (actionMasked == 5) {
            this.mScrollPointerId = motionEvent.getPointerId(actionIndex);
            int x16 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.mLastTouchX = x16;
            this.mInitialTouchX = x16;
            int y16 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.mLastTouchY = y16;
            this.mInitialTouchY = y16;
        } else if (actionMasked == 6) {
            onPointerUp(motionEvent);
        }
        return this.mScrollState == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z14, int i14, int i15, int i16, int i17) {
        C33558p.m99682a(TRACE_ON_LAYOUT_TAG);
        dispatchLayout();
        C33558p.m99683b();
        this.mFirstLayoutComplete = true;
    }

    @Override // android.view.View
    public void onMeasure(int i14, int i15) {
        AbstractC4678p abstractC4678p = this.mLayout;
        if (abstractC4678p == null) {
            defaultOnMeasure(i14, i15);
            return;
        }
        boolean z14 = false;
        if (abstractC4678p.isAutoMeasureEnabled()) {
            int mode = View.MeasureSpec.getMode(i14);
            int mode2 = View.MeasureSpec.getMode(i15);
            this.mLayout.onMeasure(this.mRecycler, this.mState, i14, i15);
            if (mode == 1073741824 && mode2 == 1073741824) {
                z14 = true;
            }
            this.mLastAutoMeasureSkippedDueToExact = z14;
            if (z14 || this.mAdapter == null) {
                return;
            }
            if (this.mState.f25720e == 1) {
                dispatchLayoutStep1();
            }
            this.mLayout.setMeasureSpecs(i14, i15);
            this.mState.f25725j = true;
            dispatchLayoutStep2();
            this.mLayout.setMeasuredDimensionFromChildren(i14, i15);
            if (this.mLayout.shouldMeasureTwice()) {
                this.mLayout.setMeasureSpecs(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                this.mState.f25725j = true;
                dispatchLayoutStep2();
                this.mLayout.setMeasuredDimensionFromChildren(i14, i15);
            }
            this.mLastAutoMeasureNonExactMeasuredWidth = getMeasuredWidth();
            this.mLastAutoMeasureNonExactMeasuredHeight = getMeasuredHeight();
            return;
        }
        if (this.mHasFixedSize) {
            this.mLayout.onMeasure(this.mRecycler, this.mState, i14, i15);
            return;
        }
        if (this.mAdapterUpdateDuringMeasure) {
            startInterceptRequestLayout();
            onEnterLayoutOrScroll();
            processAdapterUpdatesAndSetAnimationFlags();
            onExitLayoutOrScroll();
            C4659a0 c4659a0 = this.mState;
            if (c4659a0.f25727l) {
                c4659a0.f25723h = true;
            } else {
                this.mAdapterHelper.m22439j();
                this.mState.f25723h = false;
            }
            this.mAdapterUpdateDuringMeasure = false;
            stopInterceptRequestLayout(false);
        } else if (this.mState.f25727l) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        AbstractC4670h abstractC4670h = this.mAdapter;
        if (abstractC4670h != null) {
            this.mState.f25721f = abstractC4670h.getItemCount();
        } else {
            this.mState.f25721f = 0;
        }
        startInterceptRequestLayout();
        this.mLayout.onMeasure(this.mRecycler, this.mState, i14, i15);
        stopInterceptRequestLayout(false);
        this.mState.f25723h = false;
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i14, Rect rect) {
        if (isComputingLayout()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i14, rect);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        this.mPendingSavedState = savedState;
        super.onRestoreInstanceState(savedState.m16870a());
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        SavedState savedState2 = this.mPendingSavedState;
        if (savedState2 != null) {
            savedState.m22194b(savedState2);
            return savedState;
        }
        AbstractC4678p abstractC4678p = this.mLayout;
        if (abstractC4678p != null) {
            savedState.f25714f = abstractC4678p.onSaveInstanceState();
            return savedState;
        }
        savedState.f25714f = null;
        return savedState;
    }

    @Override // android.view.View
    public void onSizeChanged(int i14, int i15, int i16, int i17) {
        super.onSizeChanged(i14, i15, i16, i17);
        if (i14 == i16 && i15 == i17) {
            return;
        }
        invalidateGlows();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00df A[PHI: r1
  0x00df: PHI (r1v45 int) = (r1v25 int), (r1v49 int) binds: [B:41:0x00c8, B:45:0x00db] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f8  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r17) {
        /*
            Method dump skipped, instructions count: 490
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void postAnimationRunner() {
        if (this.mPostedAnimatorRunner || !this.mIsAttached) {
            return;
        }
        C46023c1.m145005f0(this, this.mItemAnimatorRunner);
        this.mPostedAnimatorRunner = true;
    }

    public void processDataSetCompletelyChanged(boolean z14) {
        this.mDispatchItemsChangedEvent = z14 | this.mDispatchItemsChangedEvent;
        this.mDataSetHasChangedAfterLayout = true;
        markKnownViewsInvalid();
    }

    public void recordAnimationInfoIfBouncedHiddenView(AbstractC4667e0 abstractC4667e0, AbstractC4675m.c cVar) {
        abstractC4667e0.setFlags(0, Segment.SIZE);
        if (this.mState.f25724i && abstractC4667e0.isUpdated() && !abstractC4667e0.isRemoved() && !abstractC4667e0.shouldIgnore()) {
            this.mViewInfoStore.m22621c(getChangedHolderKey(abstractC4667e0), abstractC4667e0);
        }
        this.mViewInfoStore.m22623e(abstractC4667e0, cVar);
    }

    public void removeAndRecycleViews() {
        AbstractC4675m abstractC4675m = this.mItemAnimator;
        if (abstractC4675m != null) {
            abstractC4675m.endAnimations();
        }
        AbstractC4678p abstractC4678p = this.mLayout;
        if (abstractC4678p != null) {
            abstractC4678p.removeAndRecycleAllViews(this.mRecycler);
            this.mLayout.removeAndRecycleScrapInt(this.mRecycler);
        }
        this.mRecycler.m22301c();
    }

    public boolean removeAnimatingView(View view) {
        startInterceptRequestLayout();
        boolean zM22491r = this.mChildHelper.m22491r(view);
        if (zM22491r) {
            AbstractC4667e0 childViewHolderInt = getChildViewHolderInt(view);
            this.mRecycler.m22295O(childViewHolderInt);
            this.mRecycler.m22288H(childViewHolderInt);
            if (sVerboseLoggingEnabled) {
                Log.d(TAG, "after removing animated view: " + view + ", " + this);
            }
        }
        stopInterceptRequestLayout(!zM22491r);
        return zM22491r;
    }

    @Override // android.view.ViewGroup
    public void removeDetachedView(View view, boolean z14) {
        AbstractC4667e0 childViewHolderInt = getChildViewHolderInt(view);
        if (childViewHolderInt != null) {
            if (childViewHolderInt.isTmpDetached()) {
                childViewHolderInt.clearTmpDetachFlag();
            } else if (!childViewHolderInt.shouldIgnore()) {
                throw new IllegalArgumentException("Called removeDetachedView with a view which is not flagged as tmp detached." + childViewHolderInt + exceptionLabel());
            }
        } else if (sDebugAssertionsEnabled) {
            throw new IllegalArgumentException("No ViewHolder found for child: " + view + exceptionLabel());
        }
        view.clearAnimation();
        dispatchChildDetached(view);
        super.removeDetachedView(view, z14);
    }

    public void removeItemDecoration(@NonNull AbstractC4677o abstractC4677o) {
        AbstractC4678p abstractC4678p = this.mLayout;
        if (abstractC4678p != null) {
            abstractC4678p.assertNotInLayoutOrScroll("Cannot remove item decoration during a scroll  or layout");
        }
        this.mItemDecorations.remove(abstractC4677o);
        if (this.mItemDecorations.isEmpty()) {
            setWillNotDraw(getOverScrollMode() == 2);
        }
        markItemDecorInsetsDirty();
        requestLayout();
    }

    public void removeItemDecorationAt(int i14) {
        int itemDecorationCount = getItemDecorationCount();
        if (i14 >= 0 && i14 < itemDecorationCount) {
            removeItemDecoration(getItemDecorationAt(i14));
            return;
        }
        throw new IndexOutOfBoundsException(i14 + " is an invalid index for size " + itemDecorationCount);
    }

    public void removeOnChildAttachStateChangeListener(@NonNull InterfaceC4680r interfaceC4680r) {
        List<InterfaceC4680r> list = this.mOnChildAttachStateListeners;
        if (list == null) {
            return;
        }
        list.remove(interfaceC4680r);
    }

    public void removeOnItemTouchListener(@NonNull InterfaceC4682t interfaceC4682t) {
        this.mOnItemTouchListeners.remove(interfaceC4682t);
        if (this.mInterceptingOnItemTouchListener == interfaceC4682t) {
            this.mInterceptingOnItemTouchListener = null;
        }
    }

    public void removeOnScrollListener(@NonNull AbstractC4683u abstractC4683u) {
        List<AbstractC4683u> list = this.mScrollListeners;
        if (list != null) {
            list.remove(abstractC4683u);
        }
    }

    public void removeRecyclerListener(@NonNull InterfaceC4686x interfaceC4686x) {
        this.mRecyclerListeners.remove(interfaceC4686x);
    }

    public void repositionShadowingViews() {
        AbstractC4667e0 abstractC4667e0;
        int iM22480g = this.mChildHelper.m22480g();
        for (int i14 = 0; i14 < iM22480g; i14++) {
            View viewM22479f = this.mChildHelper.m22479f(i14);
            AbstractC4667e0 childViewHolder = getChildViewHolder(viewM22479f);
            if (childViewHolder != null && (abstractC4667e0 = childViewHolder.mShadowingHolder) != null) {
                View view = abstractC4667e0.itemView;
                int left = viewM22479f.getLeft();
                int top = viewM22479f.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (!this.mLayout.onRequestChildFocus(this, this.mState, view, view2) && view2 != null) {
            requestChildOnScreen(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z14) {
        return this.mLayout.requestChildRectangleOnScreen(this, view, rect, z14);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z14) {
        int size = this.mOnItemTouchListeners.size();
        for (int i14 = 0; i14 < size; i14++) {
            this.mOnItemTouchListeners.get(i14).onRequestDisallowInterceptTouchEvent(z14);
        }
        super.requestDisallowInterceptTouchEvent(z14);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.mInterceptRequestLayoutDepth != 0 || this.mLayoutSuppressed) {
            this.mLayoutWasDefered = true;
        } else {
            super.requestLayout();
        }
    }

    public void saveOldPositions() {
        int iM22483j = this.mChildHelper.m22483j();
        for (int i14 = 0; i14 < iM22483j; i14++) {
            AbstractC4667e0 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m22482i(i14));
            if (sDebugAssertionsEnabled && childViewHolderInt.mPosition == -1 && !childViewHolderInt.isRemoved()) {
                throw new IllegalStateException("view holder cannot have position -1 unless it is removed" + exceptionLabel());
            }
            if (!childViewHolderInt.shouldIgnore()) {
                childViewHolderInt.saveOldPosition();
            }
        }
    }

    @Override // android.view.View
    public void scrollBy(int i14, int i15) {
        AbstractC4678p abstractC4678p = this.mLayout;
        if (abstractC4678p == null) {
            Log.e(TAG, "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.mLayoutSuppressed) {
            return;
        }
        boolean zCanScrollHorizontally = abstractC4678p.canScrollHorizontally();
        boolean zCanScrollVertically = this.mLayout.canScrollVertically();
        if (zCanScrollHorizontally || zCanScrollVertically) {
            if (!zCanScrollHorizontally) {
                i14 = 0;
            }
            if (!zCanScrollVertically) {
                i15 = 0;
            }
            scrollByInternal(i14, i15, null, 0);
        }
    }

    public boolean scrollByInternal(int i14, int i15, MotionEvent motionEvent, int i16) {
        int i17;
        int i18;
        int i19;
        int i24;
        consumePendingUpdateOperations();
        if (this.mAdapter != null) {
            int[] iArr = this.mReusableIntPair;
            iArr[0] = 0;
            iArr[1] = 0;
            scrollStep(i14, i15, iArr);
            int[] iArr2 = this.mReusableIntPair;
            int i25 = iArr2[0];
            int i26 = iArr2[1];
            i19 = i14 - i25;
            i24 = i15 - i26;
            i18 = i26;
            i17 = i25;
        } else {
            i17 = 0;
            i18 = 0;
            i19 = 0;
            i24 = 0;
        }
        if (!this.mItemDecorations.isEmpty()) {
            invalidate();
        }
        int[] iArr3 = this.mReusableIntPair;
        iArr3[0] = 0;
        iArr3[1] = 0;
        dispatchNestedScroll(i17, i18, i19, i24, this.mScrollOffset, i16, iArr3);
        int[] iArr4 = this.mReusableIntPair;
        int i27 = iArr4[0];
        int i28 = i19 - i27;
        int i29 = iArr4[1];
        int i34 = i24 - i29;
        boolean z14 = (i27 == 0 && i29 == 0) ? false : true;
        int i35 = this.mLastTouchX;
        int[] iArr5 = this.mScrollOffset;
        int i36 = iArr5[0];
        this.mLastTouchX = i35 - i36;
        int i37 = this.mLastTouchY;
        int i38 = iArr5[1];
        this.mLastTouchY = i37 - i38;
        int[] iArr6 = this.mNestedOffsets;
        iArr6[0] = iArr6[0] + i36;
        iArr6[1] = iArr6[1] + i38;
        if (getOverScrollMode() != 2) {
            if (motionEvent != null && !C46026d0.m145167a(motionEvent, 8194)) {
                pullGlows(motionEvent.getX(), i28, motionEvent.getY(), i34);
            }
            considerReleasingGlowsOnScroll(i14, i15);
        }
        if (i17 != 0 || i18 != 0) {
            dispatchOnScrolled(i17, i18);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (!z14 && i17 == 0 && i18 == 0) ? false : true;
    }

    public void scrollStep(int i14, int i15, int[] iArr) {
        startInterceptRequestLayout();
        onEnterLayoutOrScroll();
        C33558p.m99682a(TRACE_SCROLL_TAG);
        fillRemainingScrollValues(this.mState);
        int iScrollHorizontallyBy = i14 != 0 ? this.mLayout.scrollHorizontallyBy(i14, this.mRecycler, this.mState) : 0;
        int iScrollVerticallyBy = i15 != 0 ? this.mLayout.scrollVerticallyBy(i15, this.mRecycler, this.mState) : 0;
        C33558p.m99683b();
        repositionShadowingViews();
        onExitLayoutOrScroll();
        stopInterceptRequestLayout(false);
        if (iArr != null) {
            iArr[0] = iScrollHorizontallyBy;
            iArr[1] = iScrollVerticallyBy;
        }
    }

    @Override // android.view.View
    public void scrollTo(int i14, int i15) {
        Log.w(TAG, "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    public void scrollToPosition(int i14) {
        if (this.mLayoutSuppressed) {
            return;
        }
        stopScroll();
        AbstractC4678p abstractC4678p = this.mLayout;
        if (abstractC4678p == null) {
            Log.e(TAG, "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            abstractC4678p.scrollToPosition(i14);
            awakenScrollBars();
        }
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (shouldDeferAccessibilityEvent(accessibilityEvent)) {
            return;
        }
        super.sendAccessibilityEventUnchecked(accessibilityEvent);
    }

    public void setAccessibilityDelegateCompat(C4713s c4713s) {
        this.mAccessibilityDelegate = c4713s;
        C46023c1.m145021n0(this, c4713s);
    }

    public void setAdapter(AbstractC4670h abstractC4670h) {
        setLayoutFrozen(false);
        setAdapterInternal(abstractC4670h, false, true);
        processDataSetCompletelyChanged(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(InterfaceC4673k interfaceC4673k) {
        if (interfaceC4673k == null) {
            return;
        }
        setChildrenDrawingOrderEnabled(false);
    }

    public boolean setChildImportantForAccessibilityInternal(AbstractC4667e0 abstractC4667e0, int i14) {
        if (!isComputingLayout()) {
            C46023c1.m145043y0(abstractC4667e0.itemView, i14);
            return true;
        }
        abstractC4667e0.mPendingAccessibilityState = i14;
        this.mPendingAccessibilityImportanceChange.add(abstractC4667e0);
        return false;
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z14) {
        if (z14 != this.mClipToPadding) {
            invalidateGlows();
        }
        this.mClipToPadding = z14;
        super.setClipToPadding(z14);
        if (this.mFirstLayoutComplete) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(@NonNull C4674l c4674l) {
        C42826i.m135060g(c4674l);
        this.mEdgeEffectFactory = c4674l;
        invalidateGlows();
    }

    public void setHasFixedSize(boolean z14) {
        this.mHasFixedSize = z14;
    }

    public void setItemAnimator(AbstractC4675m abstractC4675m) {
        AbstractC4675m abstractC4675m2 = this.mItemAnimator;
        if (abstractC4675m2 != null) {
            abstractC4675m2.endAnimations();
            this.mItemAnimator.setListener(null);
        }
        this.mItemAnimator = abstractC4675m;
        if (abstractC4675m != null) {
            abstractC4675m.setListener(this.mItemAnimatorListener);
        }
    }

    public void setItemViewCacheSize(int i14) {
        this.mRecycler.m22292L(i14);
    }

    @Deprecated
    public void setLayoutFrozen(boolean z14) {
        suppressLayout(z14);
    }

    public void setLayoutManager(AbstractC4678p abstractC4678p) {
        if (abstractC4678p == this.mLayout) {
            return;
        }
        stopScroll();
        if (this.mLayout != null) {
            AbstractC4675m abstractC4675m = this.mItemAnimator;
            if (abstractC4675m != null) {
                abstractC4675m.endAnimations();
            }
            this.mLayout.removeAndRecycleAllViews(this.mRecycler);
            this.mLayout.removeAndRecycleScrapInt(this.mRecycler);
            this.mRecycler.m22301c();
            if (this.mIsAttached) {
                this.mLayout.dispatchDetachedFromWindow(this, this.mRecycler);
            }
            this.mLayout.setRecyclerView(null);
            this.mLayout = null;
        } else {
            this.mRecycler.m22301c();
        }
        this.mChildHelper.m22488o();
        this.mLayout = abstractC4678p;
        if (abstractC4678p != null) {
            if (abstractC4678p.mRecyclerView != null) {
                throw new IllegalArgumentException("LayoutManager " + abstractC4678p + " is already attached to a RecyclerView:" + abstractC4678p.mRecyclerView.exceptionLabel());
            }
            abstractC4678p.setRecyclerView(this);
            if (this.mIsAttached) {
                this.mLayout.dispatchAttachedToWindow(this);
            }
        }
        this.mRecycler.m22296P();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition != null) {
            throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
        super.setLayoutTransition(null);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z14) {
        getScrollingChildHelper().m145260n(z14);
    }

    public void setOnFlingListener(AbstractC4681s abstractC4681s) {
        this.mOnFlingListener = abstractC4681s;
    }

    @Deprecated
    public void setOnScrollListener(AbstractC4683u abstractC4683u) {
        this.mScrollListener = abstractC4683u;
    }

    public void setPreserveFocusAfterLayout(boolean z14) {
        this.mPreserveFocusAfterLayout = z14;
    }

    public void setRecycledViewPool(C4684v c4684v) {
        this.mRecycler.m22290J(c4684v);
    }

    @Deprecated
    public void setRecyclerListener(InterfaceC4686x interfaceC4686x) {
        this.mRecyclerListener = interfaceC4686x;
    }

    public void setScrollState(int i14) {
        if (i14 == this.mScrollState) {
            return;
        }
        if (sVerboseLoggingEnabled) {
            Log.d(TAG, "setting scroll state to " + i14 + " from " + this.mScrollState, new Exception());
        }
        this.mScrollState = i14;
        if (i14 != 2) {
            stopScrollersInternal();
        }
        dispatchOnScrollStateChanged(i14);
    }

    public void setScrollingTouchSlop(int i14) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i14 != 0) {
            if (i14 == 1) {
                this.mTouchSlop = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
            Log.w(TAG, "setScrollingTouchSlop(): bad argument constant " + i14 + "; using default value");
        }
        this.mTouchSlop = viewConfiguration.getScaledTouchSlop();
    }

    public void setViewCacheExtension(AbstractC4663c0 abstractC4663c0) {
        this.mRecycler.m22291K(abstractC4663c0);
    }

    public boolean shouldDeferAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        if (!isComputingLayout()) {
            return false;
        }
        int iM168111a = accessibilityEvent != null ? C53637b.m168111a(accessibilityEvent) : 0;
        this.mEatenAccessibilityChangeFlags |= iM168111a != 0 ? iM168111a : 0;
        return true;
    }

    public void smoothScrollBy(int i14, int i15) {
        smoothScrollBy(i14, i15, null);
    }

    public void smoothScrollToPosition(int i14) {
        if (this.mLayoutSuppressed) {
            return;
        }
        AbstractC4678p abstractC4678p = this.mLayout;
        if (abstractC4678p == null) {
            Log.e(TAG, "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            abstractC4678p.smoothScrollToPosition(this, this.mState, i14);
        }
    }

    public void startInterceptRequestLayout() {
        int i14 = this.mInterceptRequestLayoutDepth + 1;
        this.mInterceptRequestLayoutDepth = i14;
        if (i14 != 1 || this.mLayoutSuppressed) {
            return;
        }
        this.mLayoutWasDefered = false;
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i14) {
        return getScrollingChildHelper().m145262p(i14);
    }

    public void stopInterceptRequestLayout(boolean z14) {
        if (this.mInterceptRequestLayoutDepth < 1) {
            if (sDebugAssertionsEnabled) {
                throw new IllegalStateException("stopInterceptRequestLayout was called more times than startInterceptRequestLayout." + exceptionLabel());
            }
            this.mInterceptRequestLayoutDepth = 1;
        }
        if (!z14 && !this.mLayoutSuppressed) {
            this.mLayoutWasDefered = false;
        }
        if (this.mInterceptRequestLayoutDepth == 1) {
            if (z14 && this.mLayoutWasDefered && !this.mLayoutSuppressed && this.mLayout != null && this.mAdapter != null) {
                dispatchLayout();
            }
            if (!this.mLayoutSuppressed) {
                this.mLayoutWasDefered = false;
            }
        }
        this.mInterceptRequestLayoutDepth--;
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        getScrollingChildHelper().m145264r();
    }

    public void stopScroll() {
        setScrollState(0);
        stopScrollersInternal();
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z14) {
        if (z14 != this.mLayoutSuppressed) {
            assertNotInLayoutOrScroll("Do not suppressLayout in layout or scroll");
            if (z14) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0));
                this.mLayoutSuppressed = true;
                this.mIgnoreMotionEventTillDown = true;
                stopScroll();
                return;
            }
            this.mLayoutSuppressed = false;
            if (this.mLayoutWasDefered && this.mLayout != null && this.mAdapter != null) {
                requestLayout();
            }
            this.mLayoutWasDefered = false;
        }
    }

    public void swapAdapter(AbstractC4670h abstractC4670h, boolean z14) {
        setLayoutFrozen(false);
        setAdapterInternal(abstractC4670h, true, z14);
        processDataSetCompletelyChanged(true);
        requestLayout();
    }

    public void viewRangeUpdate(int i14, int i15, Object obj) {
        int i16;
        int iM22483j = this.mChildHelper.m22483j();
        int i17 = i14 + i15;
        for (int i18 = 0; i18 < iM22483j; i18++) {
            View viewM22482i = this.mChildHelper.m22482i(i18);
            AbstractC4667e0 childViewHolderInt = getChildViewHolderInt(viewM22482i);
            if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore() && (i16 = childViewHolderInt.mPosition) >= i14 && i16 < i17) {
                childViewHolderInt.addFlags(2);
                childViewHolderInt.addChangePayload(obj);
                ((C4679q) viewM22482i.getLayoutParams()).f25762f = true;
            }
        }
        this.mRecycler.m22298R(i14, i15);
    }

    public RecyclerView(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C4649R.attr.recyclerViewStyle);
    }

    public boolean dispatchNestedPreScroll(int i14, int i15, int[] iArr, int[] iArr2, int i16) {
        return getScrollingChildHelper().m145250d(i14, i15, iArr, iArr2, i16);
    }

    public boolean dispatchNestedScroll(int i14, int i15, int i16, int i17, int[] iArr, int i18) {
        return getScrollingChildHelper().m145253g(i14, i15, i16, i17, iArr, i18);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public androidx.recyclerview.widget.RecyclerView.AbstractC4667e0 findViewHolderForPosition(int r6, boolean r7) {
        /*
            r5 = this;
            androidx.recyclerview.widget.f r0 = r5.mChildHelper
            int r0 = r0.m22483j()
            r1 = 0
            r2 = 0
        L8:
            if (r2 >= r0) goto L3a
            androidx.recyclerview.widget.f r3 = r5.mChildHelper
            android.view.View r3 = r3.m22482i(r2)
            androidx.recyclerview.widget.RecyclerView$e0 r3 = getChildViewHolderInt(r3)
            if (r3 == 0) goto L37
            boolean r4 = r3.isRemoved()
            if (r4 != 0) goto L37
            if (r7 == 0) goto L23
            int r4 = r3.mPosition
            if (r4 == r6) goto L2a
            goto L37
        L23:
            int r4 = r3.getLayoutPosition()
            if (r4 == r6) goto L2a
            goto L37
        L2a:
            androidx.recyclerview.widget.f r1 = r5.mChildHelper
            android.view.View r4 = r3.itemView
            boolean r1 = r1.m22487n(r4)
            if (r1 == 0) goto L36
            r1 = r3
            goto L37
        L36:
            return r3
        L37:
            int r2 = r2 + 1
            goto L8
        L3a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.findViewHolderForPosition(int, boolean):androidx.recyclerview.widget.RecyclerView$e0");
    }

    public boolean hasNestedScrollingParent(int i14) {
        return getScrollingChildHelper().m145258l(i14);
    }

    public void onExitLayoutOrScroll(boolean z14) {
        int i14 = this.mLayoutOrScrollCounter - 1;
        this.mLayoutOrScrollCounter = i14;
        if (i14 < 1) {
            if (sDebugAssertionsEnabled && i14 < 0) {
                throw new IllegalStateException("layout or scroll counter cannot go below zero.Some calls are not matching" + exceptionLabel());
            }
            this.mLayoutOrScrollCounter = 0;
            if (z14) {
                dispatchContentChangedIfNecessary();
                dispatchPendingImportantForAccessibilityChanges();
            }
        }
    }

    public void smoothScrollBy(int i14, int i15, Interpolator interpolator) {
        smoothScrollBy(i14, i15, interpolator, Integer.MIN_VALUE);
    }

    public boolean startNestedScroll(int i14, int i15) {
        return getScrollingChildHelper().m145263q(i14, i15);
    }

    public void stopNestedScroll(int i14) {
        getScrollingChildHelper().m145265s(i14);
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C4657a();

        /* renamed from: f */
        public Parcelable f25714f;

        /* renamed from: androidx.recyclerview.widget.RecyclerView$SavedState$a */
        public class C4657a implements Parcelable.ClassLoaderCreator<SavedState> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i14) {
                return new SavedState[i14];
            }
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f25714f = parcel.readParcelable(classLoader == null ? AbstractC4678p.class.getClassLoader() : classLoader);
        }

        /* renamed from: b */
        public void m22194b(SavedState savedState) {
            this.f25714f = savedState.f25714f;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i14) {
            super.writeToParcel(parcel, i14);
            parcel.writeParcelable(this.f25714f, 0);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public RecyclerView(@NonNull Context context, AttributeSet attributeSet, int i14) throws NoSuchMethodException, SecurityException {
        super(context, attributeSet, i14);
        this.mObserver = new C4687y();
        this.mRecycler = new C4685w();
        this.mViewInfoStore = new C4718x();
        this.mUpdateChildViewsRunnable = new RunnableC4658a();
        this.mTempRect = new Rect();
        this.mTempRect2 = new Rect();
        this.mTempRectF = new RectF();
        this.mRecyclerListeners = new ArrayList();
        this.mItemDecorations = new ArrayList<>();
        this.mOnItemTouchListeners = new ArrayList<>();
        this.mInterceptRequestLayoutDepth = 0;
        this.mDataSetHasChangedAfterLayout = false;
        this.mDispatchItemsChangedEvent = false;
        this.mLayoutOrScrollCounter = 0;
        this.mDispatchScrollCounter = 0;
        this.mEdgeEffectFactory = sDefaultEdgeEffectFactory;
        this.mItemAnimator = new C4701g();
        this.mScrollState = 0;
        this.mScrollPointerId = -1;
        this.mScaledHorizontalScrollFactor = Float.MIN_VALUE;
        this.mScaledVerticalScrollFactor = Float.MIN_VALUE;
        this.mPreserveFocusAfterLayout = true;
        this.mViewFlinger = new RunnableC4665d0();
        this.mPrefetchRegistry = ALLOW_THREAD_GAP_WORK ? new RunnableC4705k.b() : null;
        this.mState = new C4659a0();
        this.mItemsAddedOrRemoved = false;
        this.mItemsChanged = false;
        this.mItemAnimatorListener = new C4676n();
        this.mPostedAnimatorRunner = false;
        this.mMinMaxLayoutPositions = new int[2];
        this.mScrollOffset = new int[2];
        this.mNestedOffsets = new int[2];
        this.mReusableIntPair = new int[2];
        this.mPendingAccessibilityImportanceChange = new ArrayList();
        this.mItemAnimatorRunner = new RunnableC4660b();
        this.mLastAutoMeasureNonExactMeasuredWidth = 0;
        this.mLastAutoMeasureNonExactMeasuredHeight = 0;
        this.mViewInfoProcessCallback = new C4664d();
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.mTouchSlop = viewConfiguration.getScaledTouchSlop();
        this.mScaledHorizontalScrollFactor = C46039g1.m145272e(viewConfiguration, context);
        this.mScaledVerticalScrollFactor = C46039g1.m145275h(viewConfiguration, context);
        this.mMinFlingVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
        this.mMaxFlingVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
        this.mPhysicalCoef = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        setWillNotDraw(getOverScrollMode() == 2);
        this.mItemAnimator.setListener(this.mItemAnimatorListener);
        initAdapterManager();
        initChildrenHelper();
        initAutofill();
        if (C46023c1.m145040x(this) == 0) {
            C46023c1.m145043y0(this, 1);
        }
        this.mAccessibilityManager = (AccessibilityManager) getContext().getSystemService(Constants.HOTEL_FILTER_ACCESSIBILITY);
        setAccessibilityDelegateCompat(new C4713s(this));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4649R.styleable.RecyclerView, i14, 0);
        C46023c1.m145017l0(this, context, C4649R.styleable.RecyclerView, attributeSet, typedArrayObtainStyledAttributes, i14, 0);
        String string = typedArrayObtainStyledAttributes.getString(C4649R.styleable.RecyclerView_layoutManager);
        if (typedArrayObtainStyledAttributes.getInt(C4649R.styleable.RecyclerView_android_descendantFocusability, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.mClipToPadding = typedArrayObtainStyledAttributes.getBoolean(C4649R.styleable.RecyclerView_android_clipToPadding, true);
        boolean z14 = typedArrayObtainStyledAttributes.getBoolean(C4649R.styleable.RecyclerView_fastScrollEnabled, false);
        this.mEnableFastScroller = z14;
        if (z14) {
            initFastScroller((StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(C4649R.styleable.RecyclerView_fastScrollVerticalThumbDrawable), typedArrayObtainStyledAttributes.getDrawable(C4649R.styleable.RecyclerView_fastScrollVerticalTrackDrawable), (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(C4649R.styleable.RecyclerView_fastScrollHorizontalThumbDrawable), typedArrayObtainStyledAttributes.getDrawable(C4649R.styleable.RecyclerView_fastScrollHorizontalTrackDrawable));
        }
        typedArrayObtainStyledAttributes.recycle();
        createLayoutManager(context, string, attributeSet, i14, 0);
        int[] iArr = NESTED_SCROLLING_ATTRS;
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr, i14, 0);
        C46023c1.m145017l0(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes2, i14, 0);
        boolean z15 = typedArrayObtainStyledAttributes2.getBoolean(0, true);
        typedArrayObtainStyledAttributes2.recycle();
        setNestedScrollingEnabled(z15);
        C7481a.m31368h(this, true);
    }

    public final void dispatchNestedScroll(int i14, int i15, int i16, int i17, int[] iArr, int i18, @NonNull int[] iArr2) {
        getScrollingChildHelper().m145251e(i14, i15, i16, i17, iArr, i18, iArr2);
    }

    public void smoothScrollBy(int i14, int i15, Interpolator interpolator, int i16) {
        smoothScrollBy(i14, i15, interpolator, i16, false);
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$q */
    public static class C4679q extends ViewGroup.MarginLayoutParams {

        /* renamed from: d */
        public AbstractC4667e0 f25760d;

        /* renamed from: e */
        public final Rect f25761e;

        /* renamed from: f */
        public boolean f25762f;

        /* renamed from: g */
        public boolean f25763g;

        public C4679q(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f25761e = new Rect();
            this.f25762f = true;
            this.f25763g = false;
        }

        /* renamed from: a */
        public int m22261a() {
            return this.f25760d.getLayoutPosition();
        }

        /* renamed from: b */
        public boolean m22262b() {
            return this.f25760d.isUpdated();
        }

        /* renamed from: c */
        public boolean m22263c() {
            return this.f25760d.isRemoved();
        }

        /* renamed from: d */
        public boolean m22264d() {
            return this.f25760d.isInvalid();
        }

        public C4679q(int i14, int i15) {
            super(i14, i15);
            this.f25761e = new Rect();
            this.f25762f = true;
            this.f25763g = false;
        }

        public C4679q(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f25761e = new Rect();
            this.f25762f = true;
            this.f25763g = false;
        }

        public C4679q(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f25761e = new Rect();
            this.f25762f = true;
            this.f25763g = false;
        }

        public C4679q(C4679q c4679q) {
            super((ViewGroup.LayoutParams) c4679q);
            this.f25761e = new Rect();
            this.f25762f = true;
            this.f25763g = false;
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        AbstractC4678p abstractC4678p = this.mLayout;
        if (abstractC4678p != null) {
            return abstractC4678p.generateLayoutParams(layoutParams);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + exceptionLabel());
    }

    public void smoothScrollBy(int i14, int i15, Interpolator interpolator, int i16, boolean z14) {
        AbstractC4678p abstractC4678p = this.mLayout;
        if (abstractC4678p == null) {
            Log.e(TAG, "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.mLayoutSuppressed) {
            return;
        }
        if (!abstractC4678p.canScrollHorizontally()) {
            i14 = 0;
        }
        if (!this.mLayout.canScrollVertically()) {
            i15 = 0;
        }
        if (i14 == 0 && i15 == 0) {
            return;
        }
        if (i16 != Integer.MIN_VALUE && i16 <= 0) {
            scrollBy(i14, i15);
            return;
        }
        if (z14) {
            int i17 = i14 != 0 ? 1 : 0;
            if (i15 != 0) {
                i17 |= 2;
            }
            startNestedScroll(i17, 1);
        }
        this.mViewFlinger.m22214e(i14, i15, i16, interpolator);
    }

    public void addItemDecoration(@NonNull AbstractC4677o abstractC4677o) {
        addItemDecoration(abstractC4677o, -1);
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$j */
    public static abstract class AbstractC4672j {
        /* renamed from: c */
        public void mo22246c(int i14, int i15, Object obj) {
            mo22245b(i14, i15);
        }

        /* renamed from: a */
        public void mo22244a() {
        }

        /* renamed from: g */
        public void mo22250g() {
        }

        /* renamed from: b */
        public void mo22245b(int i14, int i15) {
        }

        /* renamed from: d */
        public void mo22247d(int i14, int i15) {
        }

        /* renamed from: f */
        public void mo22249f(int i14, int i15) {
        }

        /* renamed from: e */
        public void mo22248e(int i14, int i15, int i16) {
        }
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$w */
    public final class C4685w {

        /* renamed from: a */
        public final ArrayList<AbstractC4667e0> f25771a;

        /* renamed from: b */
        public ArrayList<AbstractC4667e0> f25772b;

        /* renamed from: c */
        public final ArrayList<AbstractC4667e0> f25773c;

        /* renamed from: d */
        public final List<AbstractC4667e0> f25774d;

        /* renamed from: e */
        public int f25775e;

        /* renamed from: f */
        public int f25776f;

        /* renamed from: g */
        public C4684v f25777g;

        public C4685w() {
            ArrayList<AbstractC4667e0> arrayList = new ArrayList<>();
            this.f25771a = arrayList;
            this.f25772b = null;
            this.f25773c = new ArrayList<>();
            this.f25774d = Collections.unmodifiableList(arrayList);
            this.f25775e = 2;
            this.f25776f = 2;
        }

        /* renamed from: A */
        public void m22281A() {
            for (int i14 = 0; i14 < this.f25773c.size(); i14++) {
                C7481a.m31362b(this.f25773c.get(i14).itemView);
            }
            m22282B(RecyclerView.this.mAdapter);
        }

        /* renamed from: B */
        public final void m22282B(AbstractC4670h<?> abstractC4670h) {
            m22283C(abstractC4670h, false);
        }

        /* renamed from: C */
        public final void m22283C(AbstractC4670h<?> abstractC4670h, boolean z14) {
            C4684v c4684v = this.f25777g;
            if (c4684v != null) {
                c4684v.m22270e(abstractC4670h, z14);
            }
        }

        /* renamed from: D */
        public void m22284D(View view) {
            AbstractC4667e0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            childViewHolderInt.mScrapContainer = null;
            childViewHolderInt.mInChangeScrap = false;
            childViewHolderInt.clearReturnedFromScrapFlag();
            m22288H(childViewHolderInt);
        }

        /* renamed from: E */
        public void m22285E() {
            for (int size = this.f25773c.size() - 1; size >= 0; size--) {
                m22286F(size);
            }
            this.f25773c.clear();
            if (RecyclerView.ALLOW_THREAD_GAP_WORK) {
                RecyclerView.this.mPrefetchRegistry.m22557b();
            }
        }

        /* renamed from: F */
        public void m22286F(int i14) {
            if (RecyclerView.sVerboseLoggingEnabled) {
                Log.d(RecyclerView.TAG, "Recycling cached view at index " + i14);
            }
            AbstractC4667e0 abstractC4667e0 = this.f25773c.get(i14);
            if (RecyclerView.sVerboseLoggingEnabled) {
                Log.d(RecyclerView.TAG, "CachedViewHolder to be recycled: " + abstractC4667e0);
            }
            m22299a(abstractC4667e0, true);
            this.f25773c.remove(i14);
        }

        /* renamed from: G */
        public void m22287G(@NonNull View view) {
            AbstractC4667e0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (childViewHolderInt.isTmpDetached()) {
                RecyclerView.this.removeDetachedView(view, false);
            }
            if (childViewHolderInt.isScrap()) {
                childViewHolderInt.unScrap();
            } else if (childViewHolderInt.wasReturnedFromScrap()) {
                childViewHolderInt.clearReturnedFromScrapFlag();
            }
            m22288H(childViewHolderInt);
            if (RecyclerView.this.mItemAnimator == null || childViewHolderInt.isRecyclable()) {
                return;
            }
            RecyclerView.this.mItemAnimator.endAnimation(childViewHolderInt);
        }

        /* renamed from: H */
        public void m22288H(AbstractC4667e0 abstractC4667e0) {
            boolean z14;
            boolean z15 = true;
            if (abstractC4667e0.isScrap() || abstractC4667e0.itemView.getParent() != null) {
                StringBuilder sb4 = new StringBuilder();
                sb4.append("Scrapped or attached views may not be recycled. isScrap:");
                sb4.append(abstractC4667e0.isScrap());
                sb4.append(" isAttached:");
                sb4.append(abstractC4667e0.itemView.getParent() != null);
                sb4.append(RecyclerView.this.exceptionLabel());
                throw new IllegalArgumentException(sb4.toString());
            }
            if (abstractC4667e0.isTmpDetached()) {
                throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + abstractC4667e0 + RecyclerView.this.exceptionLabel());
            }
            if (abstractC4667e0.shouldIgnore()) {
                throw new IllegalArgumentException("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle." + RecyclerView.this.exceptionLabel());
            }
            boolean zDoesTransientStatePreventRecycling = abstractC4667e0.doesTransientStatePreventRecycling();
            AbstractC4670h abstractC4670h = RecyclerView.this.mAdapter;
            boolean z16 = abstractC4670h != null && zDoesTransientStatePreventRecycling && abstractC4670h.onFailedToRecycleView(abstractC4667e0);
            if (RecyclerView.sDebugAssertionsEnabled && this.f25773c.contains(abstractC4667e0)) {
                throw new IllegalArgumentException("cached view received recycle internal? " + abstractC4667e0 + RecyclerView.this.exceptionLabel());
            }
            if (z16 || abstractC4667e0.isRecyclable()) {
                if (this.f25776f <= 0 || abstractC4667e0.hasAnyOfTheFlags(526)) {
                    z14 = false;
                } else {
                    int size = this.f25773c.size();
                    if (size >= this.f25776f && size > 0) {
                        m22286F(0);
                        size--;
                    }
                    if (RecyclerView.ALLOW_THREAD_GAP_WORK && size > 0 && !RecyclerView.this.mPrefetchRegistry.m22559d(abstractC4667e0.mPosition)) {
                        int i14 = size - 1;
                        while (i14 >= 0) {
                            if (!RecyclerView.this.mPrefetchRegistry.m22559d(this.f25773c.get(i14).mPosition)) {
                                break;
                            } else {
                                i14--;
                            }
                        }
                        size = i14 + 1;
                    }
                    this.f25773c.add(size, abstractC4667e0);
                    z14 = true;
                }
                if (z14) {
                    z15 = false;
                } else {
                    m22299a(abstractC4667e0, true);
                }
                z = z14;
            } else {
                if (RecyclerView.sVerboseLoggingEnabled) {
                    Log.d(RecyclerView.TAG, "trying to recycle a non-recycleable holder. Hopefully, it will re-visit here. We are still removing it from animation lists" + RecyclerView.this.exceptionLabel());
                }
                z15 = false;
            }
            RecyclerView.this.mViewInfoStore.m22635q(abstractC4667e0);
            if (z || z15 || !zDoesTransientStatePreventRecycling) {
                return;
            }
            C7481a.m31362b(abstractC4667e0.itemView);
            abstractC4667e0.mBindingAdapter = null;
            abstractC4667e0.mOwnerRecyclerView = null;
        }

        /* renamed from: I */
        public void m22289I(View view) {
            AbstractC4667e0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (!childViewHolderInt.hasAnyOfTheFlags(12) && childViewHolderInt.isUpdated() && !RecyclerView.this.canReuseUpdatedViewHolder(childViewHolderInt)) {
                if (this.f25772b == null) {
                    this.f25772b = new ArrayList<>();
                }
                childViewHolderInt.setScrapContainer(this, true);
                this.f25772b.add(childViewHolderInt);
                return;
            }
            if (!childViewHolderInt.isInvalid() || childViewHolderInt.isRemoved() || RecyclerView.this.mAdapter.hasStableIds()) {
                childViewHolderInt.setScrapContainer(this, false);
                this.f25771a.add(childViewHolderInt);
            } else {
                throw new IllegalArgumentException("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool." + RecyclerView.this.exceptionLabel());
            }
        }

        /* renamed from: J */
        public void m22290J(C4684v c4684v) {
            m22282B(RecyclerView.this.mAdapter);
            C4684v c4684v2 = this.f25777g;
            if (c4684v2 != null) {
                c4684v2.m22269d();
            }
            this.f25777g = c4684v;
            if (c4684v != null && RecyclerView.this.getAdapter() != null) {
                this.f25777g.m22266a();
            }
            m22319u();
        }

        /* renamed from: L */
        public void m22292L(int i14) {
            this.f25775e = i14;
            m22296P();
        }

        /* renamed from: M */
        public final boolean m22293M(@NonNull AbstractC4667e0 abstractC4667e0, int i14, int i15, long j14) {
            abstractC4667e0.mBindingAdapter = null;
            abstractC4667e0.mOwnerRecyclerView = RecyclerView.this;
            int itemViewType = abstractC4667e0.getItemViewType();
            long nanoTime = RecyclerView.this.getNanoTime();
            boolean z14 = false;
            if (j14 != RecyclerView.FOREVER_NS && !this.f25777g.m22279n(itemViewType, nanoTime, j14)) {
                return false;
            }
            if (abstractC4667e0.isTmpDetached()) {
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.attachViewToParent(abstractC4667e0.itemView, recyclerView.getChildCount(), abstractC4667e0.itemView.getLayoutParams());
                z14 = true;
            }
            RecyclerView.this.mAdapter.bindViewHolder(abstractC4667e0, i14);
            if (z14) {
                RecyclerView.this.detachViewFromParent(abstractC4667e0.itemView);
            }
            this.f25777g.m22271f(abstractC4667e0.getItemViewType(), RecyclerView.this.getNanoTime() - nanoTime);
            m22300b(abstractC4667e0);
            if (RecyclerView.this.mState.m22202e()) {
                abstractC4667e0.mPreLayoutPosition = i15;
            }
            return true;
        }

        /* JADX WARN: Removed duplicated region for block: B:103:0x021e A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:105:0x0221  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0037  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x005c  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x005f  */
        /* JADX WARN: Removed duplicated region for block: B:72:0x0171  */
        /* JADX WARN: Removed duplicated region for block: B:78:0x019d  */
        /* JADX WARN: Removed duplicated region for block: B:96:0x01f3  */
        /* JADX WARN: Removed duplicated region for block: B:97:0x0201  */
        /* renamed from: N */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public androidx.recyclerview.widget.RecyclerView.AbstractC4667e0 m22294N(int r17, boolean r18, long r19) {
            /*
                Method dump skipped, instructions count: 605
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.C4685w.m22294N(int, boolean, long):androidx.recyclerview.widget.RecyclerView$e0");
        }

        /* renamed from: O */
        public void m22295O(AbstractC4667e0 abstractC4667e0) {
            if (abstractC4667e0.mInChangeScrap) {
                this.f25772b.remove(abstractC4667e0);
            } else {
                this.f25771a.remove(abstractC4667e0);
            }
            abstractC4667e0.mScrapContainer = null;
            abstractC4667e0.mInChangeScrap = false;
            abstractC4667e0.clearReturnedFromScrapFlag();
        }

        /* renamed from: P */
        public void m22296P() {
            AbstractC4678p abstractC4678p = RecyclerView.this.mLayout;
            this.f25776f = this.f25775e + (abstractC4678p != null ? abstractC4678p.mPrefetchMaxCountObserved : 0);
            for (int size = this.f25773c.size() - 1; size >= 0 && this.f25773c.size() > this.f25776f; size--) {
                m22286F(size);
            }
        }

        /* renamed from: Q */
        public boolean m22297Q(AbstractC4667e0 abstractC4667e0) {
            if (abstractC4667e0.isRemoved()) {
                if (!RecyclerView.sDebugAssertionsEnabled || RecyclerView.this.mState.m22202e()) {
                    return RecyclerView.this.mState.m22202e();
                }
                throw new IllegalStateException("should not receive a removed view unless it is pre layout" + RecyclerView.this.exceptionLabel());
            }
            int i14 = abstractC4667e0.mPosition;
            if (i14 >= 0 && i14 < RecyclerView.this.mAdapter.getItemCount()) {
                if (RecyclerView.this.mState.m22202e() || RecyclerView.this.mAdapter.getItemViewType(abstractC4667e0.mPosition) == abstractC4667e0.getItemViewType()) {
                    return !RecyclerView.this.mAdapter.hasStableIds() || abstractC4667e0.getItemId() == RecyclerView.this.mAdapter.getItemId(abstractC4667e0.mPosition);
                }
                return false;
            }
            throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + abstractC4667e0 + RecyclerView.this.exceptionLabel());
        }

        /* renamed from: R */
        public void m22298R(int i14, int i15) {
            int i16;
            int i17 = i15 + i14;
            for (int size = this.f25773c.size() - 1; size >= 0; size--) {
                AbstractC4667e0 abstractC4667e0 = this.f25773c.get(size);
                if (abstractC4667e0 != null && (i16 = abstractC4667e0.mPosition) >= i14 && i16 < i17) {
                    abstractC4667e0.addFlags(2);
                    m22286F(size);
                }
            }
        }

        /* renamed from: a */
        public void m22299a(@NonNull AbstractC4667e0 abstractC4667e0, boolean z14) {
            RecyclerView.clearNestedRecyclerViewIfNotNested(abstractC4667e0);
            View view = abstractC4667e0.itemView;
            C4713s c4713s = RecyclerView.this.mAccessibilityDelegate;
            if (c4713s != null) {
                C46013a c46013aM22600a = c4713s.m22600a();
                C46023c1.m145021n0(view, c46013aM22600a instanceof C4713s.a ? ((C4713s.a) c46013aM22600a).m22602a(view) : null);
            }
            if (z14) {
                m22305g(abstractC4667e0);
            }
            abstractC4667e0.mBindingAdapter = null;
            abstractC4667e0.mOwnerRecyclerView = null;
            m22307i().m22276k(abstractC4667e0);
        }

        /* renamed from: b */
        public final void m22300b(AbstractC4667e0 abstractC4667e0) {
            if (RecyclerView.this.isAccessibilityEnabled()) {
                View view = abstractC4667e0.itemView;
                if (C46023c1.m145040x(view) == 0) {
                    C46023c1.m145043y0(view, 1);
                }
                C4713s c4713s = RecyclerView.this.mAccessibilityDelegate;
                if (c4713s == null) {
                    return;
                }
                C46013a c46013aM22600a = c4713s.m22600a();
                if (c46013aM22600a instanceof C4713s.a) {
                    ((C4713s.a) c46013aM22600a).m22603b(view);
                }
                C46023c1.m145021n0(view, c46013aM22600a);
            }
        }

        /* renamed from: c */
        public void m22301c() {
            this.f25771a.clear();
            m22285E();
        }

        /* renamed from: d */
        public void m22302d() {
            int size = this.f25773c.size();
            for (int i14 = 0; i14 < size; i14++) {
                this.f25773c.get(i14).clearOldPosition();
            }
            int size2 = this.f25771a.size();
            for (int i15 = 0; i15 < size2; i15++) {
                this.f25771a.get(i15).clearOldPosition();
            }
            ArrayList<AbstractC4667e0> arrayList = this.f25772b;
            if (arrayList != null) {
                int size3 = arrayList.size();
                for (int i16 = 0; i16 < size3; i16++) {
                    this.f25772b.get(i16).clearOldPosition();
                }
            }
        }

        /* renamed from: e */
        public void m22303e() {
            this.f25771a.clear();
            ArrayList<AbstractC4667e0> arrayList = this.f25772b;
            if (arrayList != null) {
                arrayList.clear();
            }
        }

        /* renamed from: f */
        public int m22304f(int i14) {
            if (i14 >= 0 && i14 < RecyclerView.this.mState.m22199b()) {
                return !RecyclerView.this.mState.m22202e() ? i14 : RecyclerView.this.mAdapterHelper.m22442m(i14);
            }
            throw new IndexOutOfBoundsException("invalid position " + i14 + ". State item count is " + RecyclerView.this.mState.m22199b() + RecyclerView.this.exceptionLabel());
        }

        /* renamed from: g */
        public void m22305g(@NonNull AbstractC4667e0 abstractC4667e0) {
            InterfaceC4686x interfaceC4686x = RecyclerView.this.mRecyclerListener;
            if (interfaceC4686x != null) {
                interfaceC4686x.m22325a(abstractC4667e0);
            }
            int size = RecyclerView.this.mRecyclerListeners.size();
            for (int i14 = 0; i14 < size; i14++) {
                RecyclerView.this.mRecyclerListeners.get(i14).m22325a(abstractC4667e0);
            }
            AbstractC4670h abstractC4670h = RecyclerView.this.mAdapter;
            if (abstractC4670h != null) {
                abstractC4670h.onViewRecycled(abstractC4667e0);
            }
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.mState != null) {
                recyclerView.mViewInfoStore.m22635q(abstractC4667e0);
            }
            if (RecyclerView.sVerboseLoggingEnabled) {
                Log.d(RecyclerView.TAG, "dispatchViewRecycled: " + abstractC4667e0);
            }
        }

        /* renamed from: h */
        public AbstractC4667e0 m22306h(int i14) {
            int size;
            int iM22442m;
            ArrayList<AbstractC4667e0> arrayList = this.f25772b;
            if (arrayList != null && (size = arrayList.size()) != 0) {
                for (int i15 = 0; i15 < size; i15++) {
                    AbstractC4667e0 abstractC4667e0 = this.f25772b.get(i15);
                    if (!abstractC4667e0.wasReturnedFromScrap() && abstractC4667e0.getLayoutPosition() == i14) {
                        abstractC4667e0.addFlags(32);
                        return abstractC4667e0;
                    }
                }
                if (RecyclerView.this.mAdapter.hasStableIds() && (iM22442m = RecyclerView.this.mAdapterHelper.m22442m(i14)) > 0 && iM22442m < RecyclerView.this.mAdapter.getItemCount()) {
                    long itemId = RecyclerView.this.mAdapter.getItemId(iM22442m);
                    for (int i16 = 0; i16 < size; i16++) {
                        AbstractC4667e0 abstractC4667e02 = this.f25772b.get(i16);
                        if (!abstractC4667e02.wasReturnedFromScrap() && abstractC4667e02.getItemId() == itemId) {
                            abstractC4667e02.addFlags(32);
                            return abstractC4667e02;
                        }
                    }
                }
            }
            return null;
        }

        /* renamed from: i */
        public C4684v m22307i() {
            if (this.f25777g == null) {
                this.f25777g = new C4684v();
                m22319u();
            }
            return this.f25777g;
        }

        /* renamed from: j */
        public int m22308j() {
            return this.f25771a.size();
        }

        @NonNull
        /* renamed from: k */
        public List<AbstractC4667e0> m22309k() {
            return this.f25774d;
        }

        /* renamed from: l */
        public AbstractC4667e0 m22310l(long j14, int i14, boolean z14) {
            for (int size = this.f25771a.size() - 1; size >= 0; size--) {
                AbstractC4667e0 abstractC4667e0 = this.f25771a.get(size);
                if (abstractC4667e0.getItemId() == j14 && !abstractC4667e0.wasReturnedFromScrap()) {
                    if (i14 == abstractC4667e0.getItemViewType()) {
                        abstractC4667e0.addFlags(32);
                        if (abstractC4667e0.isRemoved() && !RecyclerView.this.mState.m22202e()) {
                            abstractC4667e0.setFlags(2, 14);
                        }
                        return abstractC4667e0;
                    }
                    if (!z14) {
                        this.f25771a.remove(size);
                        RecyclerView.this.removeDetachedView(abstractC4667e0.itemView, false);
                        m22284D(abstractC4667e0.itemView);
                    }
                }
            }
            int size2 = this.f25773c.size();
            while (true) {
                size2--;
                if (size2 < 0) {
                    return null;
                }
                AbstractC4667e0 abstractC4667e02 = this.f25773c.get(size2);
                if (abstractC4667e02.getItemId() == j14 && !abstractC4667e02.isAttachedToTransitionOverlay()) {
                    if (i14 == abstractC4667e02.getItemViewType()) {
                        if (!z14) {
                            this.f25773c.remove(size2);
                        }
                        return abstractC4667e02;
                    }
                    if (!z14) {
                        m22286F(size2);
                        return null;
                    }
                }
            }
        }

        /* renamed from: m */
        public AbstractC4667e0 m22311m(int i14, boolean z14) {
            View viewM22478e;
            int size = this.f25771a.size();
            for (int i15 = 0; i15 < size; i15++) {
                AbstractC4667e0 abstractC4667e0 = this.f25771a.get(i15);
                if (!abstractC4667e0.wasReturnedFromScrap() && abstractC4667e0.getLayoutPosition() == i14 && !abstractC4667e0.isInvalid() && (RecyclerView.this.mState.f25723h || !abstractC4667e0.isRemoved())) {
                    abstractC4667e0.addFlags(32);
                    return abstractC4667e0;
                }
            }
            if (!z14 && (viewM22478e = RecyclerView.this.mChildHelper.m22478e(i14)) != null) {
                AbstractC4667e0 childViewHolderInt = RecyclerView.getChildViewHolderInt(viewM22478e);
                RecyclerView.this.mChildHelper.m22492s(viewM22478e);
                int iM22486m = RecyclerView.this.mChildHelper.m22486m(viewM22478e);
                if (iM22486m != -1) {
                    RecyclerView.this.mChildHelper.m22477d(iM22486m);
                    m22289I(viewM22478e);
                    childViewHolderInt.addFlags(8224);
                    return childViewHolderInt;
                }
                throw new IllegalStateException("layout index should not be -1 after unhiding a view:" + childViewHolderInt + RecyclerView.this.exceptionLabel());
            }
            int size2 = this.f25773c.size();
            for (int i16 = 0; i16 < size2; i16++) {
                AbstractC4667e0 abstractC4667e02 = this.f25773c.get(i16);
                if (!abstractC4667e02.isInvalid() && abstractC4667e02.getLayoutPosition() == i14 && !abstractC4667e02.isAttachedToTransitionOverlay()) {
                    if (!z14) {
                        this.f25773c.remove(i16);
                    }
                    if (RecyclerView.sVerboseLoggingEnabled) {
                        Log.d(RecyclerView.TAG, "getScrapOrHiddenOrCachedHolderForPosition(" + i14 + ") found match in cache: " + abstractC4667e02);
                    }
                    return abstractC4667e02;
                }
            }
            return null;
        }

        /* renamed from: n */
        public View m22312n(int i14) {
            return this.f25771a.get(i14).itemView;
        }

        @NonNull
        /* renamed from: o */
        public View m22313o(int i14) {
            return m22314p(i14, false);
        }

        /* renamed from: p */
        public View m22314p(int i14, boolean z14) {
            return m22294N(i14, z14, RecyclerView.FOREVER_NS).itemView;
        }

        /* renamed from: q */
        public final void m22315q(ViewGroup viewGroup, boolean z14) {
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                if (childAt instanceof ViewGroup) {
                    m22315q((ViewGroup) childAt, true);
                }
            }
            if (z14) {
                if (viewGroup.getVisibility() == 4) {
                    viewGroup.setVisibility(0);
                    viewGroup.setVisibility(4);
                } else {
                    int visibility = viewGroup.getVisibility();
                    viewGroup.setVisibility(4);
                    viewGroup.setVisibility(visibility);
                }
            }
        }

        /* renamed from: r */
        public final void m22316r(AbstractC4667e0 abstractC4667e0) {
            View view = abstractC4667e0.itemView;
            if (view instanceof ViewGroup) {
                m22315q((ViewGroup) view, false);
            }
        }

        /* renamed from: s */
        public void m22317s() {
            int size = this.f25773c.size();
            for (int i14 = 0; i14 < size; i14++) {
                C4679q c4679q = (C4679q) this.f25773c.get(i14).itemView.getLayoutParams();
                if (c4679q != null) {
                    c4679q.f25762f = true;
                }
            }
        }

        /* renamed from: t */
        public void m22318t() {
            int size = this.f25773c.size();
            for (int i14 = 0; i14 < size; i14++) {
                AbstractC4667e0 abstractC4667e0 = this.f25773c.get(i14);
                if (abstractC4667e0 != null) {
                    abstractC4667e0.addFlags(6);
                    abstractC4667e0.addChangePayload(null);
                }
            }
            AbstractC4670h abstractC4670h = RecyclerView.this.mAdapter;
            if (abstractC4670h == null || !abstractC4670h.hasStableIds()) {
                m22285E();
            }
        }

        /* renamed from: u */
        public final void m22319u() {
            if (this.f25777g != null) {
                RecyclerView recyclerView = RecyclerView.this;
                if (recyclerView.mAdapter == null || !recyclerView.isAttachedToWindow()) {
                    return;
                }
                this.f25777g.m22267b(RecyclerView.this.mAdapter);
            }
        }

        /* renamed from: v */
        public void m22320v(int i14, int i15) {
            int size = this.f25773c.size();
            for (int i16 = 0; i16 < size; i16++) {
                AbstractC4667e0 abstractC4667e0 = this.f25773c.get(i16);
                if (abstractC4667e0 != null && abstractC4667e0.mPosition >= i14) {
                    if (RecyclerView.sVerboseLoggingEnabled) {
                        Log.d(RecyclerView.TAG, "offsetPositionRecordsForInsert cached " + i16 + " holder " + abstractC4667e0 + " now at position " + (abstractC4667e0.mPosition + i15));
                    }
                    abstractC4667e0.offsetPosition(i15, false);
                }
            }
        }

        /* renamed from: w */
        public void m22321w(int i14, int i15) {
            int i16;
            int i17;
            int i18;
            int i19;
            if (i14 < i15) {
                i16 = -1;
                i18 = i14;
                i17 = i15;
            } else {
                i16 = 1;
                i17 = i14;
                i18 = i15;
            }
            int size = this.f25773c.size();
            for (int i24 = 0; i24 < size; i24++) {
                AbstractC4667e0 abstractC4667e0 = this.f25773c.get(i24);
                if (abstractC4667e0 != null && (i19 = abstractC4667e0.mPosition) >= i18 && i19 <= i17) {
                    if (i19 == i14) {
                        abstractC4667e0.offsetPosition(i15 - i14, false);
                    } else {
                        abstractC4667e0.offsetPosition(i16, false);
                    }
                    if (RecyclerView.sVerboseLoggingEnabled) {
                        Log.d(RecyclerView.TAG, "offsetPositionRecordsForMove cached child " + i24 + " holder " + abstractC4667e0);
                    }
                }
            }
        }

        /* renamed from: x */
        public void m22322x(int i14, int i15, boolean z14) {
            int i16 = i14 + i15;
            for (int size = this.f25773c.size() - 1; size >= 0; size--) {
                AbstractC4667e0 abstractC4667e0 = this.f25773c.get(size);
                if (abstractC4667e0 != null) {
                    int i17 = abstractC4667e0.mPosition;
                    if (i17 >= i16) {
                        if (RecyclerView.sVerboseLoggingEnabled) {
                            Log.d(RecyclerView.TAG, "offsetPositionRecordsForRemove cached " + size + " holder " + abstractC4667e0 + " now at position " + (abstractC4667e0.mPosition - i15));
                        }
                        abstractC4667e0.offsetPosition(-i15, z14);
                    } else if (i17 >= i14) {
                        abstractC4667e0.addFlags(8);
                        m22286F(size);
                    }
                }
            }
        }

        /* renamed from: y */
        public void m22323y(AbstractC4670h<?> abstractC4670h, AbstractC4670h<?> abstractC4670h2, boolean z14) {
            m22301c();
            m22283C(abstractC4670h, true);
            m22307i().m22275j(abstractC4670h, abstractC4670h2, z14);
            m22319u();
        }

        /* renamed from: z */
        public void m22324z() {
            m22319u();
        }

        /* renamed from: K */
        public void m22291K(AbstractC4663c0 abstractC4663c0) {
        }
    }

    public void onChildAttachedToWindow(@NonNull View view) {
    }

    public void onChildDetachedFromWindow(@NonNull View view) {
    }

    public void onScrollStateChanged(int i14) {
    }

    /* renamed from: androidx.recyclerview.widget.RecyclerView$u */
    public static abstract class AbstractC4683u {
        public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i14) {
        }

        public void onScrolled(@NonNull RecyclerView recyclerView, int i14, int i15) {
        }
    }

    public void onScrolled(int i14, int i15) {
    }
}
