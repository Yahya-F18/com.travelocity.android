package androidx.viewpager.widget;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import androidx.annotation.NonNull;
import androidx.customview.view.AbsSavedState;
import com.expedia.bookings.data.SuggestionResultType;
import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import okio.Segment;
import p005a3.C0149a;
import p423m3.C46013a;
import p423m3.C46023c1;
import p423m3.C46032e2;
import p423m3.InterfaceC46050j0;
import p438n3.C53645j;

/* loaded from: classes12.dex */
public class ViewPager extends ViewGroup {
    private static final int CLOSE_ENOUGH = 2;
    private static final boolean DEBUG = false;
    private static final int DEFAULT_GUTTER_SIZE = 16;
    private static final int DEFAULT_OFFSCREEN_PAGES = 1;
    private static final int DRAW_ORDER_DEFAULT = 0;
    private static final int DRAW_ORDER_FORWARD = 1;
    private static final int DRAW_ORDER_REVERSE = 2;
    private static final int INVALID_POINTER = -1;
    private static final int MAX_SETTLE_DURATION = 600;
    private static final int MIN_DISTANCE_FOR_FLING = 25;
    private static final int MIN_FLING_VELOCITY = 400;
    public static final int SCROLL_STATE_DRAGGING = 1;
    public static final int SCROLL_STATE_IDLE = 0;
    public static final int SCROLL_STATE_SETTLING = 2;
    private static final String TAG = "ViewPager";
    private static final boolean USE_CACHE = false;
    private int mActivePointerId;
    AbstractC4845a mAdapter;
    private List<InterfaceC4840i> mAdapterChangeListeners;
    private int mBottomPageBounds;
    private boolean mCalledSuper;
    private int mChildHeightMeasureSpec;
    private int mChildWidthMeasureSpec;
    private int mCloseEnough;
    int mCurItem;
    private int mDecorChildCount;
    private int mDefaultGutterSize;
    private int mDrawingOrder;
    private ArrayList<View> mDrawingOrderedChildren;
    private final Runnable mEndScrollRunnable;
    private int mExpectedAdapterCount;
    private long mFakeDragBeginTime;
    private boolean mFakeDragging;
    private boolean mFirstLayout;
    private float mFirstOffset;
    private int mFlingDistance;
    private int mGutterSize;
    private boolean mInLayout;
    private float mInitialMotionX;
    private float mInitialMotionY;
    private InterfaceC4841j mInternalPageChangeListener;
    private boolean mIsBeingDragged;
    private boolean mIsScrollStarted;
    private boolean mIsUnableToDrag;
    private final ArrayList<C4837f> mItems;
    private float mLastMotionX;
    private float mLastMotionY;
    private float mLastOffset;
    private EdgeEffect mLeftEdge;
    private Drawable mMarginDrawable;
    private int mMaximumVelocity;
    private int mMinimumVelocity;
    private boolean mNeedCalculatePageOffsets;
    private C4843l mObserver;
    private int mOffscreenPageLimit;
    private InterfaceC4841j mOnPageChangeListener;
    private List<InterfaceC4841j> mOnPageChangeListeners;
    private int mPageMargin;
    private InterfaceC4842k mPageTransformer;
    private int mPageTransformerLayerType;
    private boolean mPopulatePending;
    private Parcelable mRestoredAdapterState;
    private ClassLoader mRestoredClassLoader;
    private int mRestoredCurItem;
    private EdgeEffect mRightEdge;
    private int mScrollState;
    private Scroller mScroller;
    private boolean mScrollingCacheEnabled;
    private final C4837f mTempItem;
    private final Rect mTempRect;
    private int mTopPageBounds;
    private int mTouchSlop;
    private VelocityTracker mVelocityTracker;
    static final int[] LAYOUT_ATTRS = {R.attr.layout_gravity};
    private static final Comparator<C4837f> COMPARATOR = new C4832a();
    private static final Interpolator sInterpolator = new InterpolatorC4833b();
    private static final C4844m sPositionComparator = new C4844m();

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C4831a();

        /* renamed from: f */
        public int f26636f;

        /* renamed from: g */
        public Parcelable f26637g;

        /* renamed from: h */
        public ClassLoader f26638h;

        /* renamed from: androidx.viewpager.widget.ViewPager$SavedState$a */
        public static class C4831a implements Parcelable.ClassLoaderCreator<SavedState> {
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

        public SavedState(@NonNull Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "FragmentPager.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " position=" + this.f26636f + "}";
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i14) {
            super.writeToParcel(parcel, i14);
            parcel.writeInt(this.f26636f);
            parcel.writeParcelable(this.f26637g, i14);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            classLoader = classLoader == null ? getClass().getClassLoader() : classLoader;
            this.f26636f = parcel.readInt();
            this.f26637g = parcel.readParcelable(classLoader);
            this.f26638h = classLoader;
        }
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$a */
    public static class C4832a implements Comparator<C4837f> {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(C4837f c4837f, C4837f c4837f2) {
            return c4837f.f26643b - c4837f2.f26643b;
        }
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$b */
    public static class InterpolatorC4833b implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f14) {
            float f15 = f14 - 1.0f;
            return (f15 * f15 * f15 * f15 * f15) + 1.0f;
        }
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$c */
    public class RunnableC4834c implements Runnable {
        public RunnableC4834c() {
        }

        @Override // java.lang.Runnable
        public void run() throws Resources.NotFoundException {
            ViewPager.this.setScrollState(0);
            ViewPager.this.populate();
        }
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$d */
    public class C4835d implements InterfaceC46050j0 {

        /* renamed from: d */
        public final Rect f26640d = new Rect();

        public C4835d() {
        }

        @Override // p423m3.InterfaceC46050j0
        public C46032e2 onApplyWindowInsets(View view, C46032e2 c46032e2) {
            C46032e2 c46032e2M144993Z = C46023c1.m144993Z(view, c46032e2);
            if (c46032e2M144993Z.m145188q()) {
                return c46032e2M144993Z;
            }
            Rect rect = this.f26640d;
            rect.left = c46032e2M144993Z.m145183k();
            rect.top = c46032e2M144993Z.m145185m();
            rect.right = c46032e2M144993Z.m145184l();
            rect.bottom = c46032e2M144993Z.m145182j();
            int childCount = ViewPager.this.getChildCount();
            for (int i14 = 0; i14 < childCount; i14++) {
                C46032e2 c46032e2M145006g = C46023c1.m145006g(ViewPager.this.getChildAt(i14), c46032e2M144993Z);
                rect.left = Math.min(c46032e2M145006g.m145183k(), rect.left);
                rect.top = Math.min(c46032e2M145006g.m145185m(), rect.top);
                rect.right = Math.min(c46032e2M145006g.m145184l(), rect.right);
                rect.bottom = Math.min(c46032e2M145006g.m145182j(), rect.bottom);
            }
            return c46032e2M144993Z.m145190s(rect.left, rect.top, rect.right, rect.bottom);
        }
    }

    @Target({ElementType.TYPE})
    @Inherited
    @Retention(RetentionPolicy.RUNTIME)
    /* renamed from: androidx.viewpager.widget.ViewPager$e */
    public @interface InterfaceC4836e {
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$f */
    public static class C4837f {

        /* renamed from: a */
        public Object f26642a;

        /* renamed from: b */
        public int f26643b;

        /* renamed from: c */
        public boolean f26644c;

        /* renamed from: d */
        public float f26645d;

        /* renamed from: e */
        public float f26646e;
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$h */
    public class C4839h extends C46013a {
        public C4839h() {
        }

        /* renamed from: a */
        public final boolean m23159a() {
            AbstractC4845a abstractC4845a = ViewPager.this.mAdapter;
            return abstractC4845a != null && abstractC4845a.getCount() > 1;
        }

        @Override // p423m3.C46013a
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            AbstractC4845a abstractC4845a;
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            accessibilityEvent.setClassName(ViewPager.class.getName());
            accessibilityEvent.setScrollable(m23159a());
            if (accessibilityEvent.getEventType() != 4096 || (abstractC4845a = ViewPager.this.mAdapter) == null) {
                return;
            }
            accessibilityEvent.setItemCount(abstractC4845a.getCount());
            accessibilityEvent.setFromIndex(ViewPager.this.mCurItem);
            accessibilityEvent.setToIndex(ViewPager.this.mCurItem);
        }

        @Override // p423m3.C46013a
        public void onInitializeAccessibilityNodeInfo(View view, C53645j c53645j) {
            super.onInitializeAccessibilityNodeInfo(view, c53645j);
            c53645j.m168186g0(ViewPager.class.getName());
            c53645j.m168145I0(m23159a());
            if (ViewPager.this.canScrollHorizontally(1)) {
                c53645j.m168173a(4096);
            }
            if (ViewPager.this.canScrollHorizontally(-1)) {
                c53645j.m168173a(Segment.SIZE);
            }
        }

        @Override // p423m3.C46013a
        public boolean performAccessibilityAction(View view, int i14, Bundle bundle) throws Resources.NotFoundException {
            if (super.performAccessibilityAction(view, i14, bundle)) {
                return true;
            }
            if (i14 == 4096) {
                if (!ViewPager.this.canScrollHorizontally(1)) {
                    return false;
                }
                ViewPager viewPager = ViewPager.this;
                viewPager.setCurrentItem(viewPager.mCurItem + 1);
                return true;
            }
            if (i14 != 8192 || !ViewPager.this.canScrollHorizontally(-1)) {
                return false;
            }
            ViewPager viewPager2 = ViewPager.this;
            viewPager2.setCurrentItem(viewPager2.mCurItem - 1);
            return true;
        }
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$i */
    public interface InterfaceC4840i {
        /* renamed from: a */
        void mo23160a(@NonNull ViewPager viewPager, AbstractC4845a abstractC4845a, AbstractC4845a abstractC4845a2);
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$j */
    public interface InterfaceC4841j {
        /* renamed from: a */
        void mo23161a(int i14, float f14, int i15);

        /* renamed from: b */
        void mo23162b(int i14);

        /* renamed from: c */
        void mo23163c(int i14);
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$k */
    public interface InterfaceC4842k {
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$l */
    public class C4843l extends DataSetObserver {
        public C4843l() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() throws Resources.NotFoundException {
            ViewPager.this.dataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() throws Resources.NotFoundException {
            ViewPager.this.dataSetChanged();
        }
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$m */
    public static class C4844m implements Comparator<View> {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(View view, View view2) {
            C4838g c4838g = (C4838g) view.getLayoutParams();
            C4838g c4838g2 = (C4838g) view2.getLayoutParams();
            boolean z14 = c4838g.f26647a;
            return z14 != c4838g2.f26647a ? z14 ? 1 : -1 : c4838g.f26651e - c4838g2.f26651e;
        }
    }

    public ViewPager(@NonNull Context context) {
        super(context);
        this.mItems = new ArrayList<>();
        this.mTempItem = new C4837f();
        this.mTempRect = new Rect();
        this.mRestoredCurItem = -1;
        this.mRestoredAdapterState = null;
        this.mRestoredClassLoader = null;
        this.mFirstOffset = -3.4028235E38f;
        this.mLastOffset = Float.MAX_VALUE;
        this.mOffscreenPageLimit = 1;
        this.mActivePointerId = -1;
        this.mFirstLayout = true;
        this.mNeedCalculatePageOffsets = false;
        this.mEndScrollRunnable = new RunnableC4834c();
        this.mScrollState = 0;
        initViewPager();
    }

    private void calculatePageOffsets(C4837f c4837f, int i14, C4837f c4837f2) {
        int i15;
        int i16;
        C4837f c4837f3;
        C4837f c4837f4;
        int count = this.mAdapter.getCount();
        int clientWidth = getClientWidth();
        float f14 = clientWidth > 0 ? this.mPageMargin / clientWidth : 0.0f;
        if (c4837f2 != null) {
            int i17 = c4837f2.f26643b;
            int i18 = c4837f.f26643b;
            if (i17 < i18) {
                float pageWidth = c4837f2.f26646e + c4837f2.f26645d + f14;
                int i19 = i17 + 1;
                int i24 = 0;
                while (i19 <= c4837f.f26643b && i24 < this.mItems.size()) {
                    C4837f c4837f5 = this.mItems.get(i24);
                    while (true) {
                        c4837f4 = c4837f5;
                        if (i19 <= c4837f4.f26643b || i24 >= this.mItems.size() - 1) {
                            break;
                        }
                        i24++;
                        c4837f5 = this.mItems.get(i24);
                    }
                    while (i19 < c4837f4.f26643b) {
                        pageWidth += this.mAdapter.getPageWidth(i19) + f14;
                        i19++;
                    }
                    c4837f4.f26646e = pageWidth;
                    pageWidth += c4837f4.f26645d + f14;
                    i19++;
                }
            } else if (i17 > i18) {
                int size = this.mItems.size() - 1;
                float pageWidth2 = c4837f2.f26646e;
                while (true) {
                    i17--;
                    if (i17 < c4837f.f26643b || size < 0) {
                        break;
                    }
                    C4837f c4837f6 = this.mItems.get(size);
                    while (true) {
                        c4837f3 = c4837f6;
                        if (i17 >= c4837f3.f26643b || size <= 0) {
                            break;
                        }
                        size--;
                        c4837f6 = this.mItems.get(size);
                    }
                    while (i17 > c4837f3.f26643b) {
                        pageWidth2 -= this.mAdapter.getPageWidth(i17) + f14;
                        i17--;
                    }
                    pageWidth2 -= c4837f3.f26645d + f14;
                    c4837f3.f26646e = pageWidth2;
                }
            }
        }
        int size2 = this.mItems.size();
        float pageWidth3 = c4837f.f26646e;
        int i25 = c4837f.f26643b;
        int i26 = i25 - 1;
        this.mFirstOffset = i25 == 0 ? pageWidth3 : -3.4028235E38f;
        int i27 = count - 1;
        this.mLastOffset = i25 == i27 ? (c4837f.f26645d + pageWidth3) - 1.0f : Float.MAX_VALUE;
        int i28 = i14 - 1;
        while (i28 >= 0) {
            C4837f c4837f7 = this.mItems.get(i28);
            while (true) {
                i16 = c4837f7.f26643b;
                if (i26 <= i16) {
                    break;
                }
                pageWidth3 -= this.mAdapter.getPageWidth(i26) + f14;
                i26--;
            }
            pageWidth3 -= c4837f7.f26645d + f14;
            c4837f7.f26646e = pageWidth3;
            if (i16 == 0) {
                this.mFirstOffset = pageWidth3;
            }
            i28--;
            i26--;
        }
        float pageWidth4 = c4837f.f26646e + c4837f.f26645d + f14;
        int i29 = c4837f.f26643b + 1;
        int i34 = i14 + 1;
        while (i34 < size2) {
            C4837f c4837f8 = this.mItems.get(i34);
            while (true) {
                i15 = c4837f8.f26643b;
                if (i29 >= i15) {
                    break;
                }
                pageWidth4 += this.mAdapter.getPageWidth(i29) + f14;
                i29++;
            }
            if (i15 == i27) {
                this.mLastOffset = (c4837f8.f26645d + pageWidth4) - 1.0f;
            }
            c4837f8.f26646e = pageWidth4;
            pageWidth4 += c4837f8.f26645d + f14;
            i34++;
            i29++;
        }
        this.mNeedCalculatePageOffsets = false;
    }

    private void completeScroll(boolean z14) {
        boolean z15 = this.mScrollState == 2;
        if (z15) {
            setScrollingCacheEnabled(false);
            if (!this.mScroller.isFinished()) {
                this.mScroller.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.mScroller.getCurrX();
                int currY = this.mScroller.getCurrY();
                if (scrollX != currX || scrollY != currY) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        pageScrolled(currX);
                    }
                }
            }
        }
        this.mPopulatePending = false;
        for (int i14 = 0; i14 < this.mItems.size(); i14++) {
            C4837f c4837f = this.mItems.get(i14);
            if (c4837f.f26644c) {
                c4837f.f26644c = false;
                z15 = true;
            }
        }
        if (z15) {
            if (z14) {
                C46023c1.m145005f0(this, this.mEndScrollRunnable);
            } else {
                this.mEndScrollRunnable.run();
            }
        }
    }

    private int determineTargetPage(int i14, float f14, int i15, int i16) {
        if (Math.abs(i16) <= this.mFlingDistance || Math.abs(i15) <= this.mMinimumVelocity) {
            i14 += (int) (f14 + (i14 >= this.mCurItem ? 0.4f : 0.6f));
        } else if (i15 <= 0) {
            i14++;
        }
        if (this.mItems.size() <= 0) {
            return i14;
        }
        return Math.max(this.mItems.get(0).f26643b, Math.min(i14, this.mItems.get(r1.size() - 1).f26643b));
    }

    private void dispatchOnPageScrolled(int i14, float f14, int i15) {
        InterfaceC4841j interfaceC4841j = this.mOnPageChangeListener;
        if (interfaceC4841j != null) {
            interfaceC4841j.mo23161a(i14, f14, i15);
        }
        List<InterfaceC4841j> list = this.mOnPageChangeListeners;
        if (list != null) {
            int size = list.size();
            for (int i16 = 0; i16 < size; i16++) {
                InterfaceC4841j interfaceC4841j2 = this.mOnPageChangeListeners.get(i16);
                if (interfaceC4841j2 != null) {
                    interfaceC4841j2.mo23161a(i14, f14, i15);
                }
            }
        }
        InterfaceC4841j interfaceC4841j3 = this.mInternalPageChangeListener;
        if (interfaceC4841j3 != null) {
            interfaceC4841j3.mo23161a(i14, f14, i15);
        }
    }

    private void dispatchOnPageSelected(int i14) {
        InterfaceC4841j interfaceC4841j = this.mOnPageChangeListener;
        if (interfaceC4841j != null) {
            interfaceC4841j.mo23163c(i14);
        }
        List<InterfaceC4841j> list = this.mOnPageChangeListeners;
        if (list != null) {
            int size = list.size();
            for (int i15 = 0; i15 < size; i15++) {
                InterfaceC4841j interfaceC4841j2 = this.mOnPageChangeListeners.get(i15);
                if (interfaceC4841j2 != null) {
                    interfaceC4841j2.mo23163c(i14);
                }
            }
        }
        InterfaceC4841j interfaceC4841j3 = this.mInternalPageChangeListener;
        if (interfaceC4841j3 != null) {
            interfaceC4841j3.mo23163c(i14);
        }
    }

    private void dispatchOnScrollStateChanged(int i14) {
        InterfaceC4841j interfaceC4841j = this.mOnPageChangeListener;
        if (interfaceC4841j != null) {
            interfaceC4841j.mo23162b(i14);
        }
        List<InterfaceC4841j> list = this.mOnPageChangeListeners;
        if (list != null) {
            int size = list.size();
            for (int i15 = 0; i15 < size; i15++) {
                InterfaceC4841j interfaceC4841j2 = this.mOnPageChangeListeners.get(i15);
                if (interfaceC4841j2 != null) {
                    interfaceC4841j2.mo23162b(i14);
                }
            }
        }
        InterfaceC4841j interfaceC4841j3 = this.mInternalPageChangeListener;
        if (interfaceC4841j3 != null) {
            interfaceC4841j3.mo23162b(i14);
        }
    }

    private void enableLayers(boolean z14) {
        int childCount = getChildCount();
        for (int i14 = 0; i14 < childCount; i14++) {
            getChildAt(i14).setLayerType(z14 ? this.mPageTransformerLayerType : 0, null);
        }
    }

    private void endDrag() {
        this.mIsBeingDragged = false;
        this.mIsUnableToDrag = false;
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.mVelocityTracker = null;
        }
    }

    private Rect getChildRectInPagerCoordinates(Rect rect, View view) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) parent;
            rect.left += viewGroup.getLeft();
            rect.right += viewGroup.getRight();
            rect.top += viewGroup.getTop();
            rect.bottom += viewGroup.getBottom();
            parent = viewGroup.getParent();
        }
        return rect;
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private C4837f infoForCurrentScrollPosition() {
        int i14;
        int clientWidth = getClientWidth();
        float f14 = 0.0f;
        float scrollX = clientWidth > 0 ? getScrollX() / clientWidth : 0.0f;
        float f15 = clientWidth > 0 ? this.mPageMargin / clientWidth : 0.0f;
        int i15 = 0;
        boolean z14 = true;
        C4837f c4837f = null;
        int i16 = -1;
        float f16 = 0.0f;
        while (i15 < this.mItems.size()) {
            C4837f c4837f2 = this.mItems.get(i15);
            if (!z14 && c4837f2.f26643b != (i14 = i16 + 1)) {
                c4837f2 = this.mTempItem;
                c4837f2.f26646e = f14 + f16 + f15;
                c4837f2.f26643b = i14;
                c4837f2.f26645d = this.mAdapter.getPageWidth(i14);
                i15--;
            }
            C4837f c4837f3 = c4837f2;
            f14 = c4837f3.f26646e;
            float f17 = c4837f3.f26645d + f14 + f15;
            if (!z14 && scrollX < f14) {
                break;
            }
            if (scrollX < f17 || i15 == this.mItems.size() - 1) {
                return c4837f3;
            }
            int i17 = c4837f3.f26643b;
            float f18 = c4837f3.f26645d;
            i15++;
            i16 = i17;
            f16 = f18;
            c4837f = c4837f3;
            z14 = false;
        }
        return c4837f;
    }

    private static boolean isDecorView(@NonNull View view) {
        return view.getClass().getAnnotation(InterfaceC4836e.class) != null;
    }

    private boolean isGutterDrag(float f14, float f15) {
        if (f14 >= this.mGutterSize || f15 <= 0.0f) {
            return f14 > ((float) (getWidth() - this.mGutterSize)) && f15 < 0.0f;
        }
        return true;
    }

    private void onSecondaryPointerUp(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.mActivePointerId) {
            int i14 = actionIndex == 0 ? 1 : 0;
            this.mLastMotionX = motionEvent.getX(i14);
            this.mActivePointerId = motionEvent.getPointerId(i14);
            VelocityTracker velocityTracker = this.mVelocityTracker;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    private boolean pageScrolled(int i14) {
        if (this.mItems.size() == 0) {
            if (this.mFirstLayout) {
                return false;
            }
            this.mCalledSuper = false;
            onPageScrolled(0, 0.0f, 0);
            if (this.mCalledSuper) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        C4837f c4837fInfoForCurrentScrollPosition = infoForCurrentScrollPosition();
        int clientWidth = getClientWidth();
        int i15 = this.mPageMargin;
        int i16 = clientWidth + i15;
        float f14 = clientWidth;
        int i17 = c4837fInfoForCurrentScrollPosition.f26643b;
        float f15 = ((i14 / f14) - c4837fInfoForCurrentScrollPosition.f26646e) / (c4837fInfoForCurrentScrollPosition.f26645d + (i15 / f14));
        this.mCalledSuper = false;
        onPageScrolled(i17, f15, (int) (i16 * f15));
        if (this.mCalledSuper) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    private boolean performDrag(float f14) {
        boolean z14;
        boolean z15;
        float f15 = this.mLastMotionX - f14;
        this.mLastMotionX = f14;
        float scrollX = getScrollX() + f15;
        float clientWidth = getClientWidth();
        float f16 = this.mFirstOffset * clientWidth;
        float f17 = this.mLastOffset * clientWidth;
        boolean z16 = false;
        C4837f c4837f = this.mItems.get(0);
        ArrayList<C4837f> arrayList = this.mItems;
        C4837f c4837f2 = arrayList.get(arrayList.size() - 1);
        if (c4837f.f26643b != 0) {
            f16 = c4837f.f26646e * clientWidth;
            z14 = false;
        } else {
            z14 = true;
        }
        if (c4837f2.f26643b != this.mAdapter.getCount() - 1) {
            f17 = c4837f2.f26646e * clientWidth;
            z15 = false;
        } else {
            z15 = true;
        }
        if (scrollX < f16) {
            if (z14) {
                this.mLeftEdge.onPull(Math.abs(f16 - scrollX) / clientWidth);
                z16 = true;
            }
            scrollX = f16;
        } else if (scrollX > f17) {
            if (z15) {
                this.mRightEdge.onPull(Math.abs(scrollX - f17) / clientWidth);
                z16 = true;
            }
            scrollX = f17;
        }
        int i14 = (int) scrollX;
        this.mLastMotionX += scrollX - i14;
        scrollTo(i14, getScrollY());
        pageScrolled(i14);
        return z16;
    }

    private void recomputeScrollPosition(int i14, int i15, int i16, int i17) {
        if (i15 > 0 && !this.mItems.isEmpty()) {
            if (!this.mScroller.isFinished()) {
                this.mScroller.setFinalX(getCurrentItem() * getClientWidth());
                return;
            } else {
                scrollTo((int) ((getScrollX() / (((i15 - getPaddingLeft()) - getPaddingRight()) + i17)) * (((i14 - getPaddingLeft()) - getPaddingRight()) + i16)), getScrollY());
                return;
            }
        }
        C4837f c4837fInfoForPosition = infoForPosition(this.mCurItem);
        int iMin = (int) ((c4837fInfoForPosition != null ? Math.min(c4837fInfoForPosition.f26646e, this.mLastOffset) : 0.0f) * ((i14 - getPaddingLeft()) - getPaddingRight()));
        if (iMin != getScrollX()) {
            completeScroll(false);
            scrollTo(iMin, getScrollY());
        }
    }

    private void removeNonDecorViews() {
        int i14 = 0;
        while (i14 < getChildCount()) {
            if (!((C4838g) getChildAt(i14).getLayoutParams()).f26647a) {
                removeViewAt(i14);
                i14--;
            }
            i14++;
        }
    }

    private void requestParentDisallowInterceptTouchEvent(boolean z14) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z14);
        }
    }

    private boolean resetTouch() {
        this.mActivePointerId = -1;
        endDrag();
        this.mLeftEdge.onRelease();
        this.mRightEdge.onRelease();
        return this.mLeftEdge.isFinished() || this.mRightEdge.isFinished();
    }

    private void scrollToItem(int i14, boolean z14, int i15, boolean z15) throws Resources.NotFoundException {
        C4837f c4837fInfoForPosition = infoForPosition(i14);
        int clientWidth = c4837fInfoForPosition != null ? (int) (getClientWidth() * Math.max(this.mFirstOffset, Math.min(c4837fInfoForPosition.f26646e, this.mLastOffset))) : 0;
        if (z14) {
            smoothScrollTo(clientWidth, 0, i15);
            if (z15) {
                dispatchOnPageSelected(i14);
                return;
            }
            return;
        }
        if (z15) {
            dispatchOnPageSelected(i14);
        }
        completeScroll(false);
        scrollTo(clientWidth, 0);
        pageScrolled(clientWidth);
    }

    private void setScrollingCacheEnabled(boolean z14) {
        if (this.mScrollingCacheEnabled != z14) {
            this.mScrollingCacheEnabled = z14;
        }
    }

    private void sortChildDrawingOrder() {
        if (this.mDrawingOrder != 0) {
            ArrayList<View> arrayList = this.mDrawingOrderedChildren;
            if (arrayList == null) {
                this.mDrawingOrderedChildren = new ArrayList<>();
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int i14 = 0; i14 < childCount; i14++) {
                this.mDrawingOrderedChildren.add(getChildAt(i14));
            }
            Collections.sort(this.mDrawingOrderedChildren, sPositionComparator);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i14, int i15) {
        C4837f c4837fInfoForChild;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i16 = 0; i16 < getChildCount(); i16++) {
                View childAt = getChildAt(i16);
                if (childAt.getVisibility() == 0 && (c4837fInfoForChild = infoForChild(childAt)) != null && c4837fInfoForChild.f26643b == this.mCurItem) {
                    childAt.addFocusables(arrayList, i14, i15);
                }
            }
        }
        if ((descendantFocusability != 262144 || size == arrayList.size()) && isFocusable()) {
            if ((i15 & 1) == 1 && isInTouchMode() && !isFocusableInTouchMode()) {
                return;
            }
            arrayList.add(this);
        }
    }

    public C4837f addNewItem(int i14, int i15) {
        C4837f c4837f = new C4837f();
        c4837f.f26643b = i14;
        c4837f.f26642a = this.mAdapter.instantiateItem((ViewGroup) this, i14);
        c4837f.f26645d = this.mAdapter.getPageWidth(i14);
        if (i15 < 0 || i15 >= this.mItems.size()) {
            this.mItems.add(c4837f);
            return c4837f;
        }
        this.mItems.add(i15, c4837f);
        return c4837f;
    }

    public void addOnAdapterChangeListener(@NonNull InterfaceC4840i interfaceC4840i) {
        if (this.mAdapterChangeListeners == null) {
            this.mAdapterChangeListeners = new ArrayList();
        }
        this.mAdapterChangeListeners.add(interfaceC4840i);
    }

    public void addOnPageChangeListener(@NonNull InterfaceC4841j interfaceC4841j) {
        if (this.mOnPageChangeListeners == null) {
            this.mOnPageChangeListeners = new ArrayList();
        }
        this.mOnPageChangeListeners.add(interfaceC4841j);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addTouchables(ArrayList<View> arrayList) {
        C4837f c4837fInfoForChild;
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            View childAt = getChildAt(i14);
            if (childAt.getVisibility() == 0 && (c4837fInfoForChild = infoForChild(childAt)) != null && c4837fInfoForChild.f26643b == this.mCurItem) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i14, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        C4838g c4838g = (C4838g) layoutParams;
        boolean zIsDecorView = c4838g.f26647a | isDecorView(view);
        c4838g.f26647a = zIsDecorView;
        if (!this.mInLayout) {
            super.addView(view, i14, layoutParams);
        } else {
            if (zIsDecorView) {
                throw new IllegalStateException("Cannot add pager decor view during layout");
            }
            c4838g.f26650d = true;
            addViewInLayout(view, i14, layoutParams);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean arrowScroll(int r5) {
        /*
            r4 = this;
            android.view.View r0 = r4.findFocus()
            r1 = 0
            if (r0 != r4) goto L9
        L7:
            r0 = r1
            goto L63
        L9:
            if (r0 == 0) goto L63
            android.view.ViewParent r2 = r0.getParent()
        Lf:
            boolean r3 = r2 instanceof android.view.ViewGroup
            if (r3 == 0) goto L1b
            if (r2 != r4) goto L16
            goto L63
        L16:
            android.view.ViewParent r2 = r2.getParent()
            goto Lf
        L1b:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.Class r3 = r0.getClass()
            java.lang.String r3 = r3.getSimpleName()
            r2.append(r3)
            android.view.ViewParent r0 = r0.getParent()
        L2f:
            boolean r3 = r0 instanceof android.view.ViewGroup
            if (r3 == 0) goto L48
            java.lang.String r3 = " => "
            r2.append(r3)
            java.lang.Class r3 = r0.getClass()
            java.lang.String r3 = r3.getSimpleName()
            r2.append(r3)
            android.view.ViewParent r0 = r0.getParent()
            goto L2f
        L48:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r3 = "arrowScroll tried to find focus based on non-child current focused view "
            r0.append(r3)
            java.lang.String r2 = r2.toString()
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.String r2 = "ViewPager"
            android.util.Log.e(r2, r0)
            goto L7
        L63:
            android.view.FocusFinder r1 = android.view.FocusFinder.getInstance()
            android.view.View r1 = r1.findNextFocus(r4, r0, r5)
            r2 = 66
            r3 = 17
            if (r1 == 0) goto Lb3
            if (r1 == r0) goto Lb3
            if (r5 != r3) goto L93
            android.graphics.Rect r2 = r4.mTempRect
            android.graphics.Rect r2 = r4.getChildRectInPagerCoordinates(r2, r1)
            int r2 = r2.left
            android.graphics.Rect r3 = r4.mTempRect
            android.graphics.Rect r3 = r4.getChildRectInPagerCoordinates(r3, r0)
            int r3 = r3.left
            if (r0 == 0) goto L8e
            if (r2 < r3) goto L8e
            boolean r0 = r4.pageLeft()
            goto Lca
        L8e:
            boolean r0 = r1.requestFocus()
            goto Lca
        L93:
            if (r5 != r2) goto Lbf
            android.graphics.Rect r2 = r4.mTempRect
            android.graphics.Rect r2 = r4.getChildRectInPagerCoordinates(r2, r1)
            int r2 = r2.left
            android.graphics.Rect r3 = r4.mTempRect
            android.graphics.Rect r3 = r4.getChildRectInPagerCoordinates(r3, r0)
            int r3 = r3.left
            if (r0 == 0) goto Lae
            if (r2 > r3) goto Lae
            boolean r0 = r4.pageRight()
            goto Lca
        Lae:
            boolean r0 = r1.requestFocus()
            goto Lca
        Lb3:
            if (r5 == r3) goto Lc6
            r0 = 1
            if (r5 != r0) goto Lb9
            goto Lc6
        Lb9:
            if (r5 == r2) goto Lc1
            r0 = 2
            if (r5 != r0) goto Lbf
            goto Lc1
        Lbf:
            r0 = 0
            goto Lca
        Lc1:
            boolean r0 = r4.pageRight()
            goto Lca
        Lc6:
            boolean r0 = r4.pageLeft()
        Lca:
            if (r0 == 0) goto Ld3
            int r5 = android.view.SoundEffectConstants.getContantForFocusDirection(r5)
            r4.playSoundEffect(r5)
        Ld3:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.arrowScroll(int):boolean");
    }

    public boolean beginFakeDrag() {
        if (this.mIsBeingDragged) {
            return false;
        }
        this.mFakeDragging = true;
        setScrollState(1);
        this.mLastMotionX = 0.0f;
        this.mInitialMotionX = 0.0f;
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, 0.0f, 0.0f, 0);
        this.mVelocityTracker.addMovement(motionEventObtain);
        motionEventObtain.recycle();
        this.mFakeDragBeginTime = jUptimeMillis;
        return true;
    }

    public boolean canScroll(View view, boolean z14, int i14, int i15, int i16) {
        int i17;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i18 = i15 + scrollX;
                if (i18 >= childAt.getLeft() && i18 < childAt.getRight() && (i17 = i16 + scrollY) >= childAt.getTop() && i17 < childAt.getBottom() && canScroll(childAt, true, i14, i18 - childAt.getLeft(), i17 - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z14 && view.canScrollHorizontally(-i14);
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i14) {
        if (this.mAdapter == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        return i14 < 0 ? scrollX > ((int) (((float) clientWidth) * this.mFirstOffset)) : i14 > 0 && scrollX < ((int) (((float) clientWidth) * this.mLastOffset));
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C4838g) && super.checkLayoutParams(layoutParams);
    }

    public void clearOnPageChangeListeners() {
        List<InterfaceC4841j> list = this.mOnPageChangeListeners;
        if (list != null) {
            list.clear();
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        this.mIsScrollStarted = true;
        if (this.mScroller.isFinished() || !this.mScroller.computeScrollOffset()) {
            completeScroll(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.mScroller.getCurrX();
        int currY = this.mScroller.getCurrY();
        if (scrollX != currX || scrollY != currY) {
            scrollTo(currX, currY);
            if (!pageScrolled(currX)) {
                this.mScroller.abortAnimation();
                scrollTo(0, currY);
            }
        }
        C46023c1.m145003e0(this);
    }

    public void dataSetChanged() throws Resources.NotFoundException {
        int count = this.mAdapter.getCount();
        this.mExpectedAdapterCount = count;
        boolean z14 = this.mItems.size() < (this.mOffscreenPageLimit * 2) + 1 && this.mItems.size() < count;
        int iMax = this.mCurItem;
        int i14 = 0;
        boolean z15 = false;
        while (i14 < this.mItems.size()) {
            C4837f c4837f = this.mItems.get(i14);
            int itemPosition = this.mAdapter.getItemPosition(c4837f.f26642a);
            if (itemPosition != -1) {
                if (itemPosition == -2) {
                    this.mItems.remove(i14);
                    i14--;
                    if (!z15) {
                        this.mAdapter.startUpdate((ViewGroup) this);
                        z15 = true;
                    }
                    this.mAdapter.destroyItem((ViewGroup) this, c4837f.f26643b, c4837f.f26642a);
                    int i15 = this.mCurItem;
                    if (i15 == c4837f.f26643b) {
                        iMax = Math.max(0, Math.min(i15, count - 1));
                    }
                } else {
                    int i16 = c4837f.f26643b;
                    if (i16 != itemPosition) {
                        if (i16 == this.mCurItem) {
                            iMax = itemPosition;
                        }
                        c4837f.f26643b = itemPosition;
                    }
                }
                z14 = true;
            }
            i14++;
        }
        if (z15) {
            this.mAdapter.finishUpdate((ViewGroup) this);
        }
        Collections.sort(this.mItems, COMPARATOR);
        if (z14) {
            int childCount = getChildCount();
            for (int i17 = 0; i17 < childCount; i17++) {
                C4838g c4838g = (C4838g) getChildAt(i17).getLayoutParams();
                if (!c4838g.f26647a) {
                    c4838g.f26649c = 0.0f;
                }
            }
            setCurrentItemInternal(iMax, false, true);
            requestLayout();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || executeKeyEvent(keyEvent);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        C4837f c4837fInfoForChild;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            if (childAt.getVisibility() == 0 && (c4837fInfoForChild = infoForChild(childAt)) != null && c4837fInfoForChild.f26643b == this.mCurItem && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    public float distanceInfluenceForSnapDuration(float f14) {
        return (float) Math.sin((f14 - 0.5f) * 0.47123894f);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        AbstractC4845a abstractC4845a;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        boolean zDraw = false;
        if (overScrollMode == 0 || (overScrollMode == 1 && (abstractC4845a = this.mAdapter) != null && abstractC4845a.getCount() > 1)) {
            if (!this.mLeftEdge.isFinished()) {
                int iSave = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate((-height) + getPaddingTop(), this.mFirstOffset * width);
                this.mLeftEdge.setSize(height, width);
                zDraw = this.mLeftEdge.draw(canvas);
                canvas.restoreToCount(iSave);
            }
            if (!this.mRightEdge.isFinished()) {
                int iSave2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.mLastOffset + 1.0f)) * width2);
                this.mRightEdge.setSize(height2, width2);
                zDraw |= this.mRightEdge.draw(canvas);
                canvas.restoreToCount(iSave2);
            }
        } else {
            this.mLeftEdge.finish();
            this.mRightEdge.finish();
        }
        if (zDraw) {
            C46023c1.m145003e0(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.mMarginDrawable;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        drawable.setState(getDrawableState());
    }

    public void endFakeDrag() throws Resources.NotFoundException {
        if (!this.mFakeDragging) {
            throw new IllegalStateException("No fake drag in progress. Call beginFakeDrag first.");
        }
        if (this.mAdapter != null) {
            VelocityTracker velocityTracker = this.mVelocityTracker;
            velocityTracker.computeCurrentVelocity(1000, this.mMaximumVelocity);
            int xVelocity = (int) velocityTracker.getXVelocity(this.mActivePointerId);
            this.mPopulatePending = true;
            int clientWidth = getClientWidth();
            int scrollX = getScrollX();
            C4837f c4837fInfoForCurrentScrollPosition = infoForCurrentScrollPosition();
            setCurrentItemInternal(determineTargetPage(c4837fInfoForCurrentScrollPosition.f26643b, ((scrollX / clientWidth) - c4837fInfoForCurrentScrollPosition.f26646e) / c4837fInfoForCurrentScrollPosition.f26645d, xVelocity, (int) (this.mLastMotionX - this.mInitialMotionX)), true, true, xVelocity);
        }
        endDrag();
        this.mFakeDragging = false;
    }

    public boolean executeKeyEvent(@NonNull KeyEvent keyEvent) {
        if (keyEvent.getAction() != 0) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 21) {
            return keyEvent.hasModifiers(2) ? pageLeft() : arrowScroll(17);
        }
        if (keyCode == 22) {
            return keyEvent.hasModifiers(2) ? pageRight() : arrowScroll(66);
        }
        if (keyCode != 61) {
            return false;
        }
        if (keyEvent.hasNoModifiers()) {
            return arrowScroll(2);
        }
        if (keyEvent.hasModifiers(1)) {
            return arrowScroll(1);
        }
        return false;
    }

    public void fakeDragBy(float f14) {
        if (!this.mFakeDragging) {
            throw new IllegalStateException("No fake drag in progress. Call beginFakeDrag first.");
        }
        if (this.mAdapter == null) {
            return;
        }
        this.mLastMotionX += f14;
        float scrollX = getScrollX() - f14;
        float clientWidth = getClientWidth();
        float f15 = this.mFirstOffset * clientWidth;
        float f16 = this.mLastOffset * clientWidth;
        C4837f c4837f = this.mItems.get(0);
        C4837f c4837f2 = this.mItems.get(r4.size() - 1);
        if (c4837f.f26643b != 0) {
            f15 = c4837f.f26646e * clientWidth;
        }
        if (c4837f2.f26643b != this.mAdapter.getCount() - 1) {
            f16 = c4837f2.f26646e * clientWidth;
        }
        if (scrollX < f15) {
            scrollX = f15;
        } else if (scrollX > f16) {
            scrollX = f16;
        }
        int i14 = (int) scrollX;
        this.mLastMotionX += scrollX - i14;
        scrollTo(i14, getScrollY());
        pageScrolled(i14);
        MotionEvent motionEventObtain = MotionEvent.obtain(this.mFakeDragBeginTime, SystemClock.uptimeMillis(), 2, this.mLastMotionX, 0.0f, 0);
        this.mVelocityTracker.addMovement(motionEventObtain);
        motionEventObtain.recycle();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C4838g();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    public AbstractC4845a getAdapter() {
        return this.mAdapter;
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i14, int i15) {
        if (this.mDrawingOrder == 2) {
            i15 = (i14 - 1) - i15;
        }
        return ((C4838g) this.mDrawingOrderedChildren.get(i15).getLayoutParams()).f26652f;
    }

    public int getCurrentItem() {
        return this.mCurItem;
    }

    public int getOffscreenPageLimit() {
        return this.mOffscreenPageLimit;
    }

    public int getPageMargin() {
        return this.mPageMargin;
    }

    public C4837f infoForAnyChild(View view) {
        while (true) {
            Object parent = view.getParent();
            if (parent == this) {
                return infoForChild(view);
            }
            if (parent == null || !(parent instanceof View)) {
                return null;
            }
            view = (View) parent;
        }
    }

    public C4837f infoForChild(View view) {
        for (int i14 = 0; i14 < this.mItems.size(); i14++) {
            C4837f c4837f = this.mItems.get(i14);
            if (this.mAdapter.isViewFromObject(view, c4837f.f26642a)) {
                return c4837f;
            }
        }
        return null;
    }

    public C4837f infoForPosition(int i14) {
        for (int i15 = 0; i15 < this.mItems.size(); i15++) {
            C4837f c4837f = this.mItems.get(i15);
            if (c4837f.f26643b == i14) {
                return c4837f;
            }
        }
        return null;
    }

    public void initViewPager() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.mScroller = new Scroller(context, sInterpolator);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f14 = context.getResources().getDisplayMetrics().density;
        this.mTouchSlop = viewConfiguration.getScaledPagingTouchSlop();
        this.mMinimumVelocity = (int) (400.0f * f14);
        this.mMaximumVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
        this.mLeftEdge = new EdgeEffect(context);
        this.mRightEdge = new EdgeEffect(context);
        this.mFlingDistance = (int) (25.0f * f14);
        this.mCloseEnough = (int) (2.0f * f14);
        this.mDefaultGutterSize = (int) (f14 * 16.0f);
        C46023c1.m145021n0(this, new C4839h());
        if (C46023c1.m145040x(this) == 0) {
            C46023c1.m145043y0(this, 1);
        }
        C46023c1.m144960C0(this, new C4835d());
    }

    public boolean isFakeDragging() {
        return this.mFakeDragging;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mFirstLayout = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        removeCallbacks(this.mEndScrollRunnable);
        Scroller scroller = this.mScroller;
        if (scroller != null && !scroller.isFinished()) {
            this.mScroller.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i14;
        float f14;
        int i15;
        super.onDraw(canvas);
        if (this.mPageMargin <= 0 || this.mMarginDrawable == null || this.mItems.size() <= 0 || this.mAdapter == null) {
            return;
        }
        int scrollX = getScrollX();
        float width = getWidth();
        float f15 = this.mPageMargin / width;
        int i16 = 0;
        C4837f c4837f = this.mItems.get(0);
        float f16 = c4837f.f26646e;
        int size = this.mItems.size();
        int i17 = c4837f.f26643b;
        int i18 = this.mItems.get(size - 1).f26643b;
        while (i17 < i18) {
            while (true) {
                i14 = c4837f.f26643b;
                if (i17 <= i14 || i16 >= size) {
                    break;
                }
                i16++;
                c4837f = this.mItems.get(i16);
            }
            if (i17 == i14) {
                float f17 = c4837f.f26646e;
                float f18 = c4837f.f26645d;
                f14 = (f17 + f18) * width;
                f16 = f17 + f18 + f15;
            } else {
                float pageWidth = this.mAdapter.getPageWidth(i17);
                f14 = (f16 + pageWidth) * width;
                f16 += pageWidth + f15;
            }
            if (this.mPageMargin + f14 > scrollX) {
                i15 = scrollX;
                this.mMarginDrawable.setBounds(Math.round(f14), this.mTopPageBounds, Math.round(this.mPageMargin + f14), this.mBottomPageBounds);
                this.mMarginDrawable.draw(canvas);
            } else {
                i15 = scrollX;
            }
            if (f14 > i15 + r2) {
                return;
            }
            i17++;
            scrollX = i15;
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) throws Resources.NotFoundException {
        int action = motionEvent.getAction() & SuggestionResultType.REGION;
        if (action == 3 || action == 1) {
            resetTouch();
            return false;
        }
        if (action != 0) {
            if (this.mIsBeingDragged) {
                return true;
            }
            if (this.mIsUnableToDrag) {
                return false;
            }
        }
        if (action == 0) {
            float x14 = motionEvent.getX();
            this.mInitialMotionX = x14;
            this.mLastMotionX = x14;
            float y14 = motionEvent.getY();
            this.mInitialMotionY = y14;
            this.mLastMotionY = y14;
            this.mActivePointerId = motionEvent.getPointerId(0);
            this.mIsUnableToDrag = false;
            this.mIsScrollStarted = true;
            this.mScroller.computeScrollOffset();
            if (this.mScrollState != 2 || Math.abs(this.mScroller.getFinalX() - this.mScroller.getCurrX()) <= this.mCloseEnough) {
                completeScroll(false);
                this.mIsBeingDragged = false;
            } else {
                this.mScroller.abortAnimation();
                this.mPopulatePending = false;
                populate();
                this.mIsBeingDragged = true;
                requestParentDisallowInterceptTouchEvent(true);
                setScrollState(1);
            }
        } else if (action == 2) {
            int i14 = this.mActivePointerId;
            if (i14 != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i14);
                float x15 = motionEvent.getX(iFindPointerIndex);
                float f14 = x15 - this.mLastMotionX;
                float fAbs = Math.abs(f14);
                float y15 = motionEvent.getY(iFindPointerIndex);
                float fAbs2 = Math.abs(y15 - this.mInitialMotionY);
                if (f14 != 0.0f && !isGutterDrag(this.mLastMotionX, f14) && canScroll(this, false, (int) f14, (int) x15, (int) y15)) {
                    this.mLastMotionX = x15;
                    this.mLastMotionY = y15;
                    this.mIsUnableToDrag = true;
                    return false;
                }
                int i15 = this.mTouchSlop;
                if (fAbs > i15 && fAbs * 0.5f > fAbs2) {
                    this.mIsBeingDragged = true;
                    requestParentDisallowInterceptTouchEvent(true);
                    setScrollState(1);
                    float f15 = this.mInitialMotionX;
                    float f16 = this.mTouchSlop;
                    this.mLastMotionX = f14 > 0.0f ? f15 + f16 : f15 - f16;
                    this.mLastMotionY = y15;
                    setScrollingCacheEnabled(true);
                } else if (fAbs2 > i15) {
                    this.mIsUnableToDrag = true;
                }
                if (this.mIsBeingDragged && performDrag(x15)) {
                    C46023c1.m145003e0(this);
                }
            }
        } else if (action == 6) {
            onSecondaryPointerUp(motionEvent);
        }
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        this.mVelocityTracker.addMovement(motionEvent);
        return this.mIsBeingDragged;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0094  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onLayout(boolean r19, int r20, int r21, int r22, int r23) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.onLayout(boolean, int, int, int, int):void");
    }

    @Override // android.view.View
    public void onMeasure(int i14, int i15) throws Resources.NotFoundException {
        C4838g c4838g;
        C4838g c4838g2;
        int i16;
        setMeasuredDimension(View.getDefaultSize(0, i14), View.getDefaultSize(0, i15));
        int measuredWidth = getMeasuredWidth();
        this.mGutterSize = Math.min(measuredWidth / 10, this.mDefaultGutterSize);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i17 = 0;
        while (true) {
            boolean z14 = true;
            int i18 = 1073741824;
            if (i17 >= childCount) {
                break;
            }
            View childAt = getChildAt(i17);
            if (childAt.getVisibility() != 8 && (c4838g2 = (C4838g) childAt.getLayoutParams()) != null && c4838g2.f26647a) {
                int i19 = c4838g2.f26648b;
                int i24 = i19 & 7;
                int i25 = i19 & 112;
                boolean z15 = i25 == 48 || i25 == 80;
                if (i24 != 3 && i24 != 5) {
                    z14 = false;
                }
                int i26 = Integer.MIN_VALUE;
                if (z15) {
                    i16 = Integer.MIN_VALUE;
                    i26 = 1073741824;
                } else {
                    i16 = z14 ? 1073741824 : Integer.MIN_VALUE;
                }
                int i27 = ((ViewGroup.LayoutParams) c4838g2).width;
                if (i27 != -2) {
                    if (i27 == -1) {
                        i27 = paddingLeft;
                    }
                    i26 = 1073741824;
                } else {
                    i27 = paddingLeft;
                }
                int i28 = ((ViewGroup.LayoutParams) c4838g2).height;
                if (i28 == -2) {
                    i28 = measuredHeight;
                    i18 = i16;
                } else if (i28 == -1) {
                    i28 = measuredHeight;
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i27, i26), View.MeasureSpec.makeMeasureSpec(i28, i18));
                if (z15) {
                    measuredHeight -= childAt.getMeasuredHeight();
                } else if (z14) {
                    paddingLeft -= childAt.getMeasuredWidth();
                }
            }
            i17++;
        }
        this.mChildWidthMeasureSpec = View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
        this.mChildHeightMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        this.mInLayout = true;
        populate();
        this.mInLayout = false;
        int childCount2 = getChildCount();
        for (int i29 = 0; i29 < childCount2; i29++) {
            View childAt2 = getChildAt(i29);
            if (childAt2.getVisibility() != 8 && ((c4838g = (C4838g) childAt2.getLayoutParams()) == null || !c4838g.f26647a)) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (paddingLeft * c4838g.f26649c), 1073741824), this.mChildHeightMeasureSpec);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onPageScrolled(int r12, float r13, int r14) {
        /*
            r11 = this;
            int r0 = r11.mDecorChildCount
            r1 = 1
            if (r0 <= 0) goto L6b
            int r0 = r11.getScrollX()
            int r2 = r11.getPaddingLeft()
            int r3 = r11.getPaddingRight()
            int r4 = r11.getWidth()
            int r5 = r11.getChildCount()
            r6 = 0
        L1a:
            if (r6 >= r5) goto L6b
            android.view.View r7 = r11.getChildAt(r6)
            android.view.ViewGroup$LayoutParams r8 = r7.getLayoutParams()
            androidx.viewpager.widget.ViewPager$g r8 = (androidx.viewpager.widget.ViewPager.C4838g) r8
            boolean r9 = r8.f26647a
            if (r9 != 0) goto L2b
            goto L68
        L2b:
            int r8 = r8.f26648b
            r8 = r8 & 7
            if (r8 == r1) goto L4f
            r9 = 3
            if (r8 == r9) goto L49
            r9 = 5
            if (r8 == r9) goto L39
            r8 = r2
            goto L5c
        L39:
            int r8 = r4 - r3
            int r9 = r7.getMeasuredWidth()
            int r8 = r8 - r9
            int r9 = r7.getMeasuredWidth()
            int r3 = r3 + r9
        L45:
            r10 = r8
            r8 = r2
            r2 = r10
            goto L5c
        L49:
            int r8 = r7.getWidth()
            int r8 = r8 + r2
            goto L5c
        L4f:
            int r8 = r7.getMeasuredWidth()
            int r8 = r4 - r8
            int r8 = r8 / 2
            int r8 = java.lang.Math.max(r8, r2)
            goto L45
        L5c:
            int r2 = r2 + r0
            int r9 = r7.getLeft()
            int r2 = r2 - r9
            if (r2 == 0) goto L67
            r7.offsetLeftAndRight(r2)
        L67:
            r2 = r8
        L68:
            int r6 = r6 + 1
            goto L1a
        L6b:
            r11.dispatchOnPageScrolled(r12, r13, r14)
            r11.mCalledSuper = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.onPageScrolled(int, float, int):void");
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i14, Rect rect) {
        int i15;
        int i16;
        int i17;
        C4837f c4837fInfoForChild;
        int childCount = getChildCount();
        if ((i14 & 2) != 0) {
            i16 = childCount;
            i15 = 0;
            i17 = 1;
        } else {
            i15 = childCount - 1;
            i16 = -1;
            i17 = -1;
        }
        while (i15 != i16) {
            View childAt = getChildAt(i15);
            if (childAt.getVisibility() == 0 && (c4837fInfoForChild = infoForChild(childAt)) != null && c4837fInfoForChild.f26643b == this.mCurItem && childAt.requestFocus(i14, rect)) {
                return true;
            }
            i15 += i17;
        }
        return false;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) throws Resources.NotFoundException {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.m16870a());
        AbstractC4845a abstractC4845a = this.mAdapter;
        if (abstractC4845a != null) {
            abstractC4845a.restoreState(savedState.f26637g, savedState.f26638h);
            setCurrentItemInternal(savedState.f26636f, false, true);
        } else {
            this.mRestoredCurItem = savedState.f26636f;
            this.mRestoredAdapterState = savedState.f26637g;
            this.mRestoredClassLoader = savedState.f26638h;
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f26636f = this.mCurItem;
        AbstractC4845a abstractC4845a = this.mAdapter;
        if (abstractC4845a != null) {
            savedState.f26637g = abstractC4845a.saveState();
        }
        return savedState;
    }

    @Override // android.view.View
    public void onSizeChanged(int i14, int i15, int i16, int i17) {
        super.onSizeChanged(i14, i15, i16, i17);
        if (i14 != i16) {
            int i18 = this.mPageMargin;
            recomputeScrollPosition(i14, i16, i18, i18);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00dc  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r8) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 351
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public boolean pageLeft() throws Resources.NotFoundException {
        int i14 = this.mCurItem;
        if (i14 <= 0) {
            return false;
        }
        setCurrentItem(i14 - 1, true);
        return true;
    }

    public boolean pageRight() throws Resources.NotFoundException {
        AbstractC4845a abstractC4845a = this.mAdapter;
        if (abstractC4845a == null || this.mCurItem >= abstractC4845a.getCount() - 1) {
            return false;
        }
        setCurrentItem(this.mCurItem + 1, true);
        return true;
    }

    public void populate() throws Resources.NotFoundException {
        populate(this.mCurItem);
    }

    public void removeOnAdapterChangeListener(@NonNull InterfaceC4840i interfaceC4840i) {
        List<InterfaceC4840i> list = this.mAdapterChangeListeners;
        if (list != null) {
            list.remove(interfaceC4840i);
        }
    }

    public void removeOnPageChangeListener(@NonNull InterfaceC4841j interfaceC4841j) {
        List<InterfaceC4841j> list = this.mOnPageChangeListeners;
        if (list != null) {
            list.remove(interfaceC4841j);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.mInLayout) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    public void setAdapter(AbstractC4845a abstractC4845a) throws Resources.NotFoundException {
        AbstractC4845a abstractC4845a2 = this.mAdapter;
        if (abstractC4845a2 != null) {
            abstractC4845a2.setViewPagerObserver(null);
            this.mAdapter.startUpdate((ViewGroup) this);
            for (int i14 = 0; i14 < this.mItems.size(); i14++) {
                C4837f c4837f = this.mItems.get(i14);
                this.mAdapter.destroyItem((ViewGroup) this, c4837f.f26643b, c4837f.f26642a);
            }
            this.mAdapter.finishUpdate((ViewGroup) this);
            this.mItems.clear();
            removeNonDecorViews();
            this.mCurItem = 0;
            scrollTo(0, 0);
        }
        AbstractC4845a abstractC4845a3 = this.mAdapter;
        this.mAdapter = abstractC4845a;
        this.mExpectedAdapterCount = 0;
        if (abstractC4845a != null) {
            if (this.mObserver == null) {
                this.mObserver = new C4843l();
            }
            this.mAdapter.setViewPagerObserver(this.mObserver);
            this.mPopulatePending = false;
            boolean z14 = this.mFirstLayout;
            this.mFirstLayout = true;
            this.mExpectedAdapterCount = this.mAdapter.getCount();
            if (this.mRestoredCurItem >= 0) {
                this.mAdapter.restoreState(this.mRestoredAdapterState, this.mRestoredClassLoader);
                setCurrentItemInternal(this.mRestoredCurItem, false, true);
                this.mRestoredCurItem = -1;
                this.mRestoredAdapterState = null;
                this.mRestoredClassLoader = null;
            } else if (z14) {
                requestLayout();
            } else {
                populate();
            }
        }
        List<InterfaceC4840i> list = this.mAdapterChangeListeners;
        if (list == null || list.isEmpty()) {
            return;
        }
        int size = this.mAdapterChangeListeners.size();
        for (int i15 = 0; i15 < size; i15++) {
            this.mAdapterChangeListeners.get(i15).mo23160a(this, abstractC4845a3, abstractC4845a);
        }
    }

    public void setCurrentItem(int i14) throws Resources.NotFoundException {
        this.mPopulatePending = false;
        setCurrentItemInternal(i14, !this.mFirstLayout, false);
    }

    public void setCurrentItemInternal(int i14, boolean z14, boolean z15) throws Resources.NotFoundException {
        setCurrentItemInternal(i14, z14, z15, 0);
    }

    public InterfaceC4841j setInternalPageChangeListener(InterfaceC4841j interfaceC4841j) {
        InterfaceC4841j interfaceC4841j2 = this.mInternalPageChangeListener;
        this.mInternalPageChangeListener = interfaceC4841j;
        return interfaceC4841j2;
    }

    public void setOffscreenPageLimit(int i14) throws Resources.NotFoundException {
        if (i14 < 1) {
            Log.w(TAG, "Requested offscreen page limit " + i14 + " too small; defaulting to 1");
            i14 = 1;
        }
        if (i14 != this.mOffscreenPageLimit) {
            this.mOffscreenPageLimit = i14;
            populate();
        }
    }

    @Deprecated
    public void setOnPageChangeListener(InterfaceC4841j interfaceC4841j) {
        this.mOnPageChangeListener = interfaceC4841j;
    }

    public void setPageMargin(int i14) {
        int i15 = this.mPageMargin;
        this.mPageMargin = i14;
        int width = getWidth();
        recomputeScrollPosition(width, width, i14, i15);
        requestLayout();
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.mMarginDrawable = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    public void setPageTransformer(boolean z14, InterfaceC4842k interfaceC4842k) throws Resources.NotFoundException {
        setPageTransformer(z14, interfaceC4842k, 2);
    }

    public void setScrollState(int i14) {
        if (this.mScrollState == i14) {
            return;
        }
        this.mScrollState = i14;
        dispatchOnScrollStateChanged(i14);
    }

    public void smoothScrollTo(int i14, int i15) throws Resources.NotFoundException {
        smoothScrollTo(i14, i15, 0);
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.mMarginDrawable;
    }

    /* renamed from: androidx.viewpager.widget.ViewPager$g */
    public static class C4838g extends ViewGroup.LayoutParams {

        /* renamed from: a */
        public boolean f26647a;

        /* renamed from: b */
        public int f26648b;

        /* renamed from: c */
        public float f26649c;

        /* renamed from: d */
        public boolean f26650d;

        /* renamed from: e */
        public int f26651e;

        /* renamed from: f */
        public int f26652f;

        public C4838g() {
            super(-1, -1);
            this.f26649c = 0.0f;
        }

        public C4838g(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f26649c = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ViewPager.LAYOUT_ATTRS);
            this.f26648b = typedArrayObtainStyledAttributes.getInteger(0, 48);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C4838g(getContext(), attributeSet);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0067, code lost:
    
        r8 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00cc A[PHI: r7 r10 r15
  0x00cc: PHI (r7v6 int) = (r7v5 int), (r7v4 int), (r7v9 int) binds: [B:64:0x00f0, B:61:0x00da, B:53:0x00c1] A[DONT_GENERATE, DONT_INLINE]
  0x00cc: PHI (r10v9 int) = (r10v1 int), (r10v8 int), (r10v12 int) binds: [B:64:0x00f0, B:61:0x00da, B:53:0x00c1] A[DONT_GENERATE, DONT_INLINE]
  0x00cc: PHI (r15v7 float) = (r15v5 float), (r15v6 float), (r15v4 float) binds: [B:64:0x00f0, B:61:0x00da, B:53:0x00c1] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void populate(int r18) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 616
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.populate(int):void");
    }

    public void setCurrentItemInternal(int i14, boolean z14, boolean z15, int i15) throws Resources.NotFoundException {
        AbstractC4845a abstractC4845a = this.mAdapter;
        if (abstractC4845a == null || abstractC4845a.getCount() <= 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (!z15 && this.mCurItem == i14 && this.mItems.size() != 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (i14 < 0) {
            i14 = 0;
        } else if (i14 >= this.mAdapter.getCount()) {
            i14 = this.mAdapter.getCount() - 1;
        }
        int i16 = this.mOffscreenPageLimit;
        int i17 = this.mCurItem;
        if (i14 > i17 + i16 || i14 < i17 - i16) {
            for (int i18 = 0; i18 < this.mItems.size(); i18++) {
                this.mItems.get(i18).f26644c = true;
            }
        }
        boolean z16 = this.mCurItem != i14;
        if (!this.mFirstLayout) {
            populate(i14);
            scrollToItem(i14, z14, i15, z16);
        } else {
            this.mCurItem = i14;
            if (z16) {
                dispatchOnPageSelected(i14);
            }
            requestLayout();
        }
    }

    public void setPageTransformer(boolean z14, InterfaceC4842k interfaceC4842k, int i14) throws Resources.NotFoundException {
        boolean z15 = interfaceC4842k != null;
        setChildrenDrawingOrderEnabled(z15);
        if (z15) {
            this.mDrawingOrder = z14 ? 2 : 1;
            this.mPageTransformerLayerType = i14;
        } else {
            this.mDrawingOrder = 0;
        }
        if (z15) {
            populate();
        }
    }

    public void smoothScrollTo(int i14, int i15, int i16) throws Resources.NotFoundException {
        int scrollX;
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        Scroller scroller = this.mScroller;
        if (scroller == null || scroller.isFinished()) {
            scrollX = getScrollX();
        } else {
            scrollX = this.mIsScrollStarted ? this.mScroller.getCurrX() : this.mScroller.getStartX();
            this.mScroller.abortAnimation();
            setScrollingCacheEnabled(false);
        }
        int i17 = scrollX;
        int scrollY = getScrollY();
        int i18 = i14 - i17;
        int i19 = i15 - scrollY;
        if (i18 == 0 && i19 == 0) {
            completeScroll(false);
            populate();
            setScrollState(0);
            return;
        }
        setScrollingCacheEnabled(true);
        setScrollState(2);
        int clientWidth = getClientWidth();
        int i24 = clientWidth / 2;
        float f14 = clientWidth;
        float f15 = i24;
        float fDistanceInfluenceForSnapDuration = f15 + (distanceInfluenceForSnapDuration(Math.min(1.0f, (Math.abs(i18) * 1.0f) / f14)) * f15);
        int iAbs = Math.abs(i16);
        int iMin = Math.min(iAbs > 0 ? Math.round(Math.abs(fDistanceInfluenceForSnapDuration / iAbs) * 1000.0f) * 4 : (int) (((Math.abs(i18) / ((f14 * this.mAdapter.getPageWidth(this.mCurItem)) + this.mPageMargin)) + 1.0f) * 100.0f), 600);
        this.mIsScrollStarted = false;
        this.mScroller.startScroll(i17, scrollY, i18, i19, iMin);
        C46023c1.m145003e0(this);
    }

    public void setCurrentItem(int i14, boolean z14) throws Resources.NotFoundException {
        this.mPopulatePending = false;
        setCurrentItemInternal(i14, z14, false);
    }

    public void setPageMarginDrawable(int i14) {
        setPageMarginDrawable(C0149a.getDrawable(getContext(), i14));
    }

    public ViewPager(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mItems = new ArrayList<>();
        this.mTempItem = new C4837f();
        this.mTempRect = new Rect();
        this.mRestoredCurItem = -1;
        this.mRestoredAdapterState = null;
        this.mRestoredClassLoader = null;
        this.mFirstOffset = -3.4028235E38f;
        this.mLastOffset = Float.MAX_VALUE;
        this.mOffscreenPageLimit = 1;
        this.mActivePointerId = -1;
        this.mFirstLayout = true;
        this.mNeedCalculatePageOffsets = false;
        this.mEndScrollRunnable = new RunnableC4834c();
        this.mScrollState = 0;
        initViewPager();
    }
}
