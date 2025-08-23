package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/* loaded from: classes12.dex */
public class LinearLayoutManager extends RecyclerView.AbstractC4678p implements RecyclerView.AbstractC4688z.b {
    static final boolean DEBUG = false;
    public static final int HORIZONTAL = 0;
    public static final int INVALID_OFFSET = Integer.MIN_VALUE;
    private static final float MAX_SCROLL_FACTOR = 0.33333334f;
    private static final String TAG = "LinearLayoutManager";
    public static final int VERTICAL = 1;
    final C4654a mAnchorInfo;
    private int mInitialPrefetchItemCount;
    private boolean mLastStackFromEnd;
    private final C4655b mLayoutChunkResult;
    private C4656c mLayoutState;
    int mOrientation;
    AbstractC4711q mOrientationHelper;
    SavedState mPendingSavedState;
    int mPendingScrollPosition;
    int mPendingScrollPositionOffset;
    private boolean mRecycleChildrenOnDetach;
    private int[] mReusableIntPair;
    private boolean mReverseLayout;
    boolean mShouldReverseLayout;
    private boolean mSmoothScrollbarEnabled;
    private boolean mStackFromEnd;

    @SuppressLint({"BanParcelableUsage"})
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new C4653a();

        /* renamed from: d */
        public int f25689d;

        /* renamed from: e */
        public int f25690e;

        /* renamed from: f */
        public boolean f25691f;

        /* renamed from: androidx.recyclerview.widget.LinearLayoutManager$SavedState$a */
        public class C4653a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i14) {
                return new SavedState[i14];
            }
        }

        public SavedState() {
        }

        /* renamed from: a */
        public boolean m22178a() {
            return this.f25689d >= 0;
        }

        /* renamed from: b */
        public void m22179b() {
            this.f25689d = -1;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i14) {
            parcel.writeInt(this.f25689d);
            parcel.writeInt(this.f25690e);
            parcel.writeInt(this.f25691f ? 1 : 0);
        }

        public SavedState(Parcel parcel) {
            this.f25689d = parcel.readInt();
            this.f25690e = parcel.readInt();
            this.f25691f = parcel.readInt() == 1;
        }

        @SuppressLint({"UnknownNullness"})
        public SavedState(SavedState savedState) {
            this.f25689d = savedState.f25689d;
            this.f25690e = savedState.f25690e;
            this.f25691f = savedState.f25691f;
        }
    }

    /* renamed from: androidx.recyclerview.widget.LinearLayoutManager$a */
    public static class C4654a {

        /* renamed from: a */
        public AbstractC4711q f25692a;

        /* renamed from: b */
        public int f25693b;

        /* renamed from: c */
        public int f25694c;

        /* renamed from: d */
        public boolean f25695d;

        /* renamed from: e */
        public boolean f25696e;

        public C4654a() {
            m22186e();
        }

        /* renamed from: a */
        public void m22182a() {
            this.f25694c = this.f25695d ? this.f25692a.mo22578i() : this.f25692a.mo22582m();
        }

        /* renamed from: b */
        public void m22183b(View view, int i14) {
            if (this.f25695d) {
                this.f25694c = this.f25692a.mo22573d(view) + this.f25692a.m22584o();
            } else {
                this.f25694c = this.f25692a.mo22576g(view);
            }
            this.f25693b = i14;
        }

        /* renamed from: c */
        public void m22184c(View view, int i14) {
            int iM22584o = this.f25692a.m22584o();
            if (iM22584o >= 0) {
                m22183b(view, i14);
                return;
            }
            this.f25693b = i14;
            if (this.f25695d) {
                int iMo22578i = (this.f25692a.mo22578i() - iM22584o) - this.f25692a.mo22573d(view);
                this.f25694c = this.f25692a.mo22578i() - iMo22578i;
                if (iMo22578i > 0) {
                    int iMo22574e = this.f25694c - this.f25692a.mo22574e(view);
                    int iMo22582m = this.f25692a.mo22582m();
                    int iMin = iMo22574e - (iMo22582m + Math.min(this.f25692a.mo22576g(view) - iMo22582m, 0));
                    if (iMin < 0) {
                        this.f25694c += Math.min(iMo22578i, -iMin);
                        return;
                    }
                    return;
                }
                return;
            }
            int iMo22576g = this.f25692a.mo22576g(view);
            int iMo22582m2 = iMo22576g - this.f25692a.mo22582m();
            this.f25694c = iMo22576g;
            if (iMo22582m2 > 0) {
                int iMo22578i2 = (this.f25692a.mo22578i() - Math.min(0, (this.f25692a.mo22578i() - iM22584o) - this.f25692a.mo22573d(view))) - (iMo22576g + this.f25692a.mo22574e(view));
                if (iMo22578i2 < 0) {
                    this.f25694c -= Math.min(iMo22582m2, -iMo22578i2);
                }
            }
        }

        /* renamed from: d */
        public boolean m22185d(View view, RecyclerView.C4659a0 c4659a0) {
            RecyclerView.C4679q c4679q = (RecyclerView.C4679q) view.getLayoutParams();
            return !c4679q.m22263c() && c4679q.m22261a() >= 0 && c4679q.m22261a() < c4659a0.m22199b();
        }

        /* renamed from: e */
        public void m22186e() {
            this.f25693b = -1;
            this.f25694c = Integer.MIN_VALUE;
            this.f25695d = false;
            this.f25696e = false;
        }

        public String toString() {
            return "AnchorInfo{mPosition=" + this.f25693b + ", mCoordinate=" + this.f25694c + ", mLayoutFromEnd=" + this.f25695d + ", mValid=" + this.f25696e + '}';
        }
    }

    /* renamed from: androidx.recyclerview.widget.LinearLayoutManager$b */
    public static class C4655b {

        /* renamed from: a */
        public int f25697a;

        /* renamed from: b */
        public boolean f25698b;

        /* renamed from: c */
        public boolean f25699c;

        /* renamed from: d */
        public boolean f25700d;

        /* renamed from: a */
        public void m22187a() {
            this.f25697a = 0;
            this.f25698b = false;
            this.f25699c = false;
            this.f25700d = false;
        }
    }

    /* renamed from: androidx.recyclerview.widget.LinearLayoutManager$c */
    public static class C4656c {

        /* renamed from: b */
        public int f25702b;

        /* renamed from: c */
        public int f25703c;

        /* renamed from: d */
        public int f25704d;

        /* renamed from: e */
        public int f25705e;

        /* renamed from: f */
        public int f25706f;

        /* renamed from: g */
        public int f25707g;

        /* renamed from: k */
        public int f25711k;

        /* renamed from: m */
        public boolean f25713m;

        /* renamed from: a */
        public boolean f25701a = true;

        /* renamed from: h */
        public int f25708h = 0;

        /* renamed from: i */
        public int f25709i = 0;

        /* renamed from: j */
        public boolean f25710j = false;

        /* renamed from: l */
        public List<RecyclerView.AbstractC4667e0> f25712l = null;

        /* renamed from: a */
        public void m22188a() {
            m22189b(null);
        }

        /* renamed from: b */
        public void m22189b(View view) {
            View viewM22193f = m22193f(view);
            if (viewM22193f == null) {
                this.f25704d = -1;
            } else {
                this.f25704d = ((RecyclerView.C4679q) viewM22193f.getLayoutParams()).m22261a();
            }
        }

        /* renamed from: c */
        public boolean m22190c(RecyclerView.C4659a0 c4659a0) {
            int i14 = this.f25704d;
            return i14 >= 0 && i14 < c4659a0.m22199b();
        }

        /* renamed from: d */
        public View m22191d(RecyclerView.C4685w c4685w) {
            if (this.f25712l != null) {
                return m22192e();
            }
            View viewM22313o = c4685w.m22313o(this.f25704d);
            this.f25704d += this.f25705e;
            return viewM22313o;
        }

        /* renamed from: e */
        public final View m22192e() {
            int size = this.f25712l.size();
            for (int i14 = 0; i14 < size; i14++) {
                View view = this.f25712l.get(i14).itemView;
                RecyclerView.C4679q c4679q = (RecyclerView.C4679q) view.getLayoutParams();
                if (!c4679q.m22263c() && this.f25704d == c4679q.m22261a()) {
                    m22189b(view);
                    return view;
                }
            }
            return null;
        }

        /* renamed from: f */
        public View m22193f(View view) {
            int iM22261a;
            int size = this.f25712l.size();
            View view2 = null;
            int i14 = Integer.MAX_VALUE;
            for (int i15 = 0; i15 < size; i15++) {
                View view3 = this.f25712l.get(i15).itemView;
                RecyclerView.C4679q c4679q = (RecyclerView.C4679q) view3.getLayoutParams();
                if (view3 != view && !c4679q.m22263c() && (iM22261a = (c4679q.m22261a() - this.f25704d) * this.f25705e) >= 0 && iM22261a < i14) {
                    if (iM22261a == 0) {
                        return view3;
                    }
                    view2 = view3;
                    i14 = iM22261a;
                }
            }
            return view2;
        }
    }

    public LinearLayoutManager(@SuppressLint({"UnknownNullness"}) Context context) {
        this(context, 1, false);
    }

    private int computeScrollExtent(RecyclerView.C4659a0 c4659a0) {
        if (getChildCount() == 0) {
            return 0;
        }
        ensureLayoutState();
        return C4714t.m22604a(c4659a0, this.mOrientationHelper, findFirstVisibleChildClosestToStart(!this.mSmoothScrollbarEnabled, true), findFirstVisibleChildClosestToEnd(!this.mSmoothScrollbarEnabled, true), this, this.mSmoothScrollbarEnabled);
    }

    private int computeScrollOffset(RecyclerView.C4659a0 c4659a0) {
        if (getChildCount() == 0) {
            return 0;
        }
        ensureLayoutState();
        return C4714t.m22605b(c4659a0, this.mOrientationHelper, findFirstVisibleChildClosestToStart(!this.mSmoothScrollbarEnabled, true), findFirstVisibleChildClosestToEnd(!this.mSmoothScrollbarEnabled, true), this, this.mSmoothScrollbarEnabled, this.mShouldReverseLayout);
    }

    private int computeScrollRange(RecyclerView.C4659a0 c4659a0) {
        if (getChildCount() == 0) {
            return 0;
        }
        ensureLayoutState();
        return C4714t.m22606c(c4659a0, this.mOrientationHelper, findFirstVisibleChildClosestToStart(!this.mSmoothScrollbarEnabled, true), findFirstVisibleChildClosestToEnd(!this.mSmoothScrollbarEnabled, true), this, this.mSmoothScrollbarEnabled);
    }

    private View findFirstPartiallyOrCompletelyInvisibleChild() {
        return findOnePartiallyOrCompletelyInvisibleChild(0, getChildCount());
    }

    private View findLastPartiallyOrCompletelyInvisibleChild() {
        return findOnePartiallyOrCompletelyInvisibleChild(getChildCount() - 1, -1);
    }

    private View findPartiallyOrCompletelyInvisibleChildClosestToEnd() {
        return this.mShouldReverseLayout ? findFirstPartiallyOrCompletelyInvisibleChild() : findLastPartiallyOrCompletelyInvisibleChild();
    }

    private View findPartiallyOrCompletelyInvisibleChildClosestToStart() {
        return this.mShouldReverseLayout ? findLastPartiallyOrCompletelyInvisibleChild() : findFirstPartiallyOrCompletelyInvisibleChild();
    }

    private int fixLayoutEndGap(int i14, RecyclerView.C4685w c4685w, RecyclerView.C4659a0 c4659a0, boolean z14) {
        int iMo22578i;
        int iMo22578i2 = this.mOrientationHelper.mo22578i() - i14;
        if (iMo22578i2 <= 0) {
            return 0;
        }
        int i15 = -scrollBy(-iMo22578i2, c4685w, c4659a0);
        int i16 = i14 + i15;
        if (!z14 || (iMo22578i = this.mOrientationHelper.mo22578i() - i16) <= 0) {
            return i15;
        }
        this.mOrientationHelper.mo22587r(iMo22578i);
        return iMo22578i + i15;
    }

    private int fixLayoutStartGap(int i14, RecyclerView.C4685w c4685w, RecyclerView.C4659a0 c4659a0, boolean z14) {
        int iMo22582m;
        int iMo22582m2 = i14 - this.mOrientationHelper.mo22582m();
        if (iMo22582m2 <= 0) {
            return 0;
        }
        int i15 = -scrollBy(iMo22582m2, c4685w, c4659a0);
        int i16 = i14 + i15;
        if (!z14 || (iMo22582m = i16 - this.mOrientationHelper.mo22582m()) <= 0) {
            return i15;
        }
        this.mOrientationHelper.mo22587r(-iMo22582m);
        return i15 - iMo22582m;
    }

    private View getChildClosestToEnd() {
        return getChildAt(this.mShouldReverseLayout ? 0 : getChildCount() - 1);
    }

    private View getChildClosestToStart() {
        return getChildAt(this.mShouldReverseLayout ? getChildCount() - 1 : 0);
    }

    private void layoutForPredictiveAnimations(RecyclerView.C4685w c4685w, RecyclerView.C4659a0 c4659a0, int i14, int i15) {
        if (!c4659a0.m22204g() || getChildCount() == 0 || c4659a0.m22202e() || !supportsPredictiveItemAnimations()) {
            return;
        }
        List<RecyclerView.AbstractC4667e0> listM22309k = c4685w.m22309k();
        int size = listM22309k.size();
        int position = getPosition(getChildAt(0));
        int iMo22574e = 0;
        int iMo22574e2 = 0;
        for (int i16 = 0; i16 < size; i16++) {
            RecyclerView.AbstractC4667e0 abstractC4667e0 = listM22309k.get(i16);
            if (!abstractC4667e0.isRemoved()) {
                if ((abstractC4667e0.getLayoutPosition() < position) != this.mShouldReverseLayout) {
                    iMo22574e += this.mOrientationHelper.mo22574e(abstractC4667e0.itemView);
                } else {
                    iMo22574e2 += this.mOrientationHelper.mo22574e(abstractC4667e0.itemView);
                }
            }
        }
        this.mLayoutState.f25712l = listM22309k;
        if (iMo22574e > 0) {
            updateLayoutStateToFillStart(getPosition(getChildClosestToStart()), i14);
            C4656c c4656c = this.mLayoutState;
            c4656c.f25708h = iMo22574e;
            c4656c.f25703c = 0;
            c4656c.m22188a();
            fill(c4685w, this.mLayoutState, c4659a0, false);
        }
        if (iMo22574e2 > 0) {
            updateLayoutStateToFillEnd(getPosition(getChildClosestToEnd()), i15);
            C4656c c4656c2 = this.mLayoutState;
            c4656c2.f25708h = iMo22574e2;
            c4656c2.f25703c = 0;
            c4656c2.m22188a();
            fill(c4685w, this.mLayoutState, c4659a0, false);
        }
        this.mLayoutState.f25712l = null;
    }

    private void logChildren() {
        Log.d(TAG, "internal representation of views on the screen");
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            View childAt = getChildAt(i14);
            Log.d(TAG, "item " + getPosition(childAt) + ", coord:" + this.mOrientationHelper.mo22576g(childAt));
        }
        Log.d(TAG, "==============");
    }

    private void recycleByLayoutState(RecyclerView.C4685w c4685w, C4656c c4656c) {
        if (!c4656c.f25701a || c4656c.f25713m) {
            return;
        }
        int i14 = c4656c.f25707g;
        int i15 = c4656c.f25709i;
        if (c4656c.f25706f == -1) {
            recycleViewsFromEnd(c4685w, i14, i15);
        } else {
            recycleViewsFromStart(c4685w, i14, i15);
        }
    }

    private void recycleChildren(RecyclerView.C4685w c4685w, int i14, int i15) {
        if (i14 == i15) {
            return;
        }
        if (i15 <= i14) {
            while (i14 > i15) {
                removeAndRecycleViewAt(i14, c4685w);
                i14--;
            }
        } else {
            for (int i16 = i15 - 1; i16 >= i14; i16--) {
                removeAndRecycleViewAt(i16, c4685w);
            }
        }
    }

    private void recycleViewsFromEnd(RecyclerView.C4685w c4685w, int i14, int i15) {
        int childCount = getChildCount();
        if (i14 < 0) {
            return;
        }
        int iMo22577h = (this.mOrientationHelper.mo22577h() - i14) + i15;
        if (this.mShouldReverseLayout) {
            for (int i16 = 0; i16 < childCount; i16++) {
                View childAt = getChildAt(i16);
                if (this.mOrientationHelper.mo22576g(childAt) < iMo22577h || this.mOrientationHelper.mo22586q(childAt) < iMo22577h) {
                    recycleChildren(c4685w, 0, i16);
                    return;
                }
            }
            return;
        }
        int i17 = childCount - 1;
        for (int i18 = i17; i18 >= 0; i18--) {
            View childAt2 = getChildAt(i18);
            if (this.mOrientationHelper.mo22576g(childAt2) < iMo22577h || this.mOrientationHelper.mo22586q(childAt2) < iMo22577h) {
                recycleChildren(c4685w, i17, i18);
                return;
            }
        }
    }

    private void recycleViewsFromStart(RecyclerView.C4685w c4685w, int i14, int i15) {
        if (i14 < 0) {
            return;
        }
        int i16 = i14 - i15;
        int childCount = getChildCount();
        if (!this.mShouldReverseLayout) {
            for (int i17 = 0; i17 < childCount; i17++) {
                View childAt = getChildAt(i17);
                if (this.mOrientationHelper.mo22573d(childAt) > i16 || this.mOrientationHelper.mo22585p(childAt) > i16) {
                    recycleChildren(c4685w, 0, i17);
                    return;
                }
            }
            return;
        }
        int i18 = childCount - 1;
        for (int i19 = i18; i19 >= 0; i19--) {
            View childAt2 = getChildAt(i19);
            if (this.mOrientationHelper.mo22573d(childAt2) > i16 || this.mOrientationHelper.mo22585p(childAt2) > i16) {
                recycleChildren(c4685w, i18, i19);
                return;
            }
        }
    }

    private void resolveShouldLayoutReverse() {
        if (this.mOrientation == 1 || !isLayoutRTL()) {
            this.mShouldReverseLayout = this.mReverseLayout;
        } else {
            this.mShouldReverseLayout = !this.mReverseLayout;
        }
    }

    private boolean updateAnchorFromChildren(RecyclerView.C4685w c4685w, RecyclerView.C4659a0 c4659a0, C4654a c4654a) {
        View viewFindReferenceChild;
        boolean z14 = false;
        if (getChildCount() == 0) {
            return false;
        }
        View focusedChild = getFocusedChild();
        if (focusedChild != null && c4654a.m22185d(focusedChild, c4659a0)) {
            c4654a.m22184c(focusedChild, getPosition(focusedChild));
            return true;
        }
        boolean z15 = this.mLastStackFromEnd;
        boolean z16 = this.mStackFromEnd;
        if (z15 != z16 || (viewFindReferenceChild = findReferenceChild(c4685w, c4659a0, c4654a.f25695d, z16)) == null) {
            return false;
        }
        c4654a.m22183b(viewFindReferenceChild, getPosition(viewFindReferenceChild));
        if (!c4659a0.m22202e() && supportsPredictiveItemAnimations()) {
            int iMo22576g = this.mOrientationHelper.mo22576g(viewFindReferenceChild);
            int iMo22573d = this.mOrientationHelper.mo22573d(viewFindReferenceChild);
            int iMo22582m = this.mOrientationHelper.mo22582m();
            int iMo22578i = this.mOrientationHelper.mo22578i();
            boolean z17 = iMo22573d <= iMo22582m && iMo22576g < iMo22582m;
            if (iMo22576g >= iMo22578i && iMo22573d > iMo22578i) {
                z14 = true;
            }
            if (z17 || z14) {
                if (c4654a.f25695d) {
                    iMo22582m = iMo22578i;
                }
                c4654a.f25694c = iMo22582m;
            }
        }
        return true;
    }

    private boolean updateAnchorFromPendingData(RecyclerView.C4659a0 c4659a0, C4654a c4654a) {
        int i14;
        if (!c4659a0.m22202e() && (i14 = this.mPendingScrollPosition) != -1) {
            if (i14 >= 0 && i14 < c4659a0.m22199b()) {
                c4654a.f25693b = this.mPendingScrollPosition;
                SavedState savedState = this.mPendingSavedState;
                if (savedState != null && savedState.m22178a()) {
                    boolean z14 = this.mPendingSavedState.f25691f;
                    c4654a.f25695d = z14;
                    if (z14) {
                        c4654a.f25694c = this.mOrientationHelper.mo22578i() - this.mPendingSavedState.f25690e;
                    } else {
                        c4654a.f25694c = this.mOrientationHelper.mo22582m() + this.mPendingSavedState.f25690e;
                    }
                    return true;
                }
                if (this.mPendingScrollPositionOffset != Integer.MIN_VALUE) {
                    boolean z15 = this.mShouldReverseLayout;
                    c4654a.f25695d = z15;
                    if (z15) {
                        c4654a.f25694c = this.mOrientationHelper.mo22578i() - this.mPendingScrollPositionOffset;
                    } else {
                        c4654a.f25694c = this.mOrientationHelper.mo22582m() + this.mPendingScrollPositionOffset;
                    }
                    return true;
                }
                View viewFindViewByPosition = findViewByPosition(this.mPendingScrollPosition);
                if (viewFindViewByPosition == null) {
                    if (getChildCount() > 0) {
                        c4654a.f25695d = (this.mPendingScrollPosition < getPosition(getChildAt(0))) == this.mShouldReverseLayout;
                    }
                    c4654a.m22182a();
                } else {
                    if (this.mOrientationHelper.mo22574e(viewFindViewByPosition) > this.mOrientationHelper.mo22583n()) {
                        c4654a.m22182a();
                        return true;
                    }
                    if (this.mOrientationHelper.mo22576g(viewFindViewByPosition) - this.mOrientationHelper.mo22582m() < 0) {
                        c4654a.f25694c = this.mOrientationHelper.mo22582m();
                        c4654a.f25695d = false;
                        return true;
                    }
                    if (this.mOrientationHelper.mo22578i() - this.mOrientationHelper.mo22573d(viewFindViewByPosition) < 0) {
                        c4654a.f25694c = this.mOrientationHelper.mo22578i();
                        c4654a.f25695d = true;
                        return true;
                    }
                    c4654a.f25694c = c4654a.f25695d ? this.mOrientationHelper.mo22573d(viewFindViewByPosition) + this.mOrientationHelper.m22584o() : this.mOrientationHelper.mo22576g(viewFindViewByPosition);
                }
                return true;
            }
            this.mPendingScrollPosition = -1;
            this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        }
        return false;
    }

    private void updateAnchorInfoForLayout(RecyclerView.C4685w c4685w, RecyclerView.C4659a0 c4659a0, C4654a c4654a) {
        if (updateAnchorFromPendingData(c4659a0, c4654a) || updateAnchorFromChildren(c4685w, c4659a0, c4654a)) {
            return;
        }
        c4654a.m22182a();
        c4654a.f25693b = this.mStackFromEnd ? c4659a0.m22199b() - 1 : 0;
    }

    private void updateLayoutState(int i14, int i15, boolean z14, RecyclerView.C4659a0 c4659a0) {
        int iMo22582m;
        this.mLayoutState.f25713m = resolveIsInfinite();
        this.mLayoutState.f25706f = i14;
        int[] iArr = this.mReusableIntPair;
        iArr[0] = 0;
        iArr[1] = 0;
        calculateExtraLayoutSpace(c4659a0, iArr);
        int iMax = Math.max(0, this.mReusableIntPair[0]);
        int iMax2 = Math.max(0, this.mReusableIntPair[1]);
        boolean z15 = i14 == 1;
        C4656c c4656c = this.mLayoutState;
        int i16 = z15 ? iMax2 : iMax;
        c4656c.f25708h = i16;
        if (!z15) {
            iMax = iMax2;
        }
        c4656c.f25709i = iMax;
        if (z15) {
            c4656c.f25708h = i16 + this.mOrientationHelper.mo22579j();
            View childClosestToEnd = getChildClosestToEnd();
            C4656c c4656c2 = this.mLayoutState;
            c4656c2.f25705e = this.mShouldReverseLayout ? -1 : 1;
            int position = getPosition(childClosestToEnd);
            C4656c c4656c3 = this.mLayoutState;
            c4656c2.f25704d = position + c4656c3.f25705e;
            c4656c3.f25702b = this.mOrientationHelper.mo22573d(childClosestToEnd);
            iMo22582m = this.mOrientationHelper.mo22573d(childClosestToEnd) - this.mOrientationHelper.mo22578i();
        } else {
            View childClosestToStart = getChildClosestToStart();
            this.mLayoutState.f25708h += this.mOrientationHelper.mo22582m();
            C4656c c4656c4 = this.mLayoutState;
            c4656c4.f25705e = this.mShouldReverseLayout ? 1 : -1;
            int position2 = getPosition(childClosestToStart);
            C4656c c4656c5 = this.mLayoutState;
            c4656c4.f25704d = position2 + c4656c5.f25705e;
            c4656c5.f25702b = this.mOrientationHelper.mo22576g(childClosestToStart);
            iMo22582m = (-this.mOrientationHelper.mo22576g(childClosestToStart)) + this.mOrientationHelper.mo22582m();
        }
        C4656c c4656c6 = this.mLayoutState;
        c4656c6.f25703c = i15;
        if (z14) {
            c4656c6.f25703c = i15 - iMo22582m;
        }
        c4656c6.f25707g = iMo22582m;
    }

    private void updateLayoutStateToFillEnd(C4654a c4654a) {
        updateLayoutStateToFillEnd(c4654a.f25693b, c4654a.f25694c);
    }

    private void updateLayoutStateToFillStart(C4654a c4654a) {
        updateLayoutStateToFillStart(c4654a.f25693b, c4654a.f25694c);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    @SuppressLint({"UnknownNullness"})
    public void assertNotInLayoutOrScroll(String str) {
        if (this.mPendingSavedState == null) {
            super.assertNotInLayoutOrScroll(str);
        }
    }

    public void calculateExtraLayoutSpace(@NonNull RecyclerView.C4659a0 c4659a0, @NonNull int[] iArr) {
        int i14;
        int extraLayoutSpace = getExtraLayoutSpace(c4659a0);
        if (this.mLayoutState.f25706f == -1) {
            i14 = 0;
        } else {
            i14 = extraLayoutSpace;
            extraLayoutSpace = 0;
        }
        iArr[0] = extraLayoutSpace;
        iArr[1] = i14;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public boolean canScrollHorizontally() {
        return this.mOrientation == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public boolean canScrollVertically() {
        return this.mOrientation == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    @SuppressLint({"UnknownNullness"})
    public void collectAdjacentPrefetchPositions(int i14, int i15, RecyclerView.C4659a0 c4659a0, RecyclerView.AbstractC4678p.c cVar) {
        if (this.mOrientation != 0) {
            i14 = i15;
        }
        if (getChildCount() == 0 || i14 == 0) {
            return;
        }
        ensureLayoutState();
        updateLayoutState(i14 > 0 ? 1 : -1, Math.abs(i14), true, c4659a0);
        collectPrefetchPositionsForLayoutState(c4659a0, this.mLayoutState, cVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    @SuppressLint({"UnknownNullness"})
    public void collectInitialPrefetchPositions(int i14, RecyclerView.AbstractC4678p.c cVar) {
        boolean z14;
        int i15;
        SavedState savedState = this.mPendingSavedState;
        if (savedState == null || !savedState.m22178a()) {
            resolveShouldLayoutReverse();
            z14 = this.mShouldReverseLayout;
            i15 = this.mPendingScrollPosition;
            if (i15 == -1) {
                i15 = z14 ? i14 - 1 : 0;
            }
        } else {
            SavedState savedState2 = this.mPendingSavedState;
            z14 = savedState2.f25691f;
            i15 = savedState2.f25689d;
        }
        int i16 = z14 ? -1 : 1;
        for (int i17 = 0; i17 < this.mInitialPrefetchItemCount && i15 >= 0 && i15 < i14; i17++) {
            cVar.mo22260a(i15, 0);
            i15 += i16;
        }
    }

    public void collectPrefetchPositionsForLayoutState(RecyclerView.C4659a0 c4659a0, C4656c c4656c, RecyclerView.AbstractC4678p.c cVar) {
        int i14 = c4656c.f25704d;
        if (i14 < 0 || i14 >= c4659a0.m22199b()) {
            return;
        }
        cVar.mo22260a(i14, Math.max(0, c4656c.f25707g));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    @SuppressLint({"UnknownNullness"})
    public int computeHorizontalScrollExtent(RecyclerView.C4659a0 c4659a0) {
        return computeScrollExtent(c4659a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    @SuppressLint({"UnknownNullness"})
    public int computeHorizontalScrollOffset(RecyclerView.C4659a0 c4659a0) {
        return computeScrollOffset(c4659a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    @SuppressLint({"UnknownNullness"})
    public int computeHorizontalScrollRange(RecyclerView.C4659a0 c4659a0) {
        return computeScrollRange(c4659a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4688z.b
    @SuppressLint({"UnknownNullness"})
    public PointF computeScrollVectorForPosition(int i14) {
        if (getChildCount() == 0) {
            return null;
        }
        int i15 = (i14 < getPosition(getChildAt(0))) != this.mShouldReverseLayout ? -1 : 1;
        return this.mOrientation == 0 ? new PointF(i15, 0.0f) : new PointF(0.0f, i15);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    @SuppressLint({"UnknownNullness"})
    public int computeVerticalScrollExtent(RecyclerView.C4659a0 c4659a0) {
        return computeScrollExtent(c4659a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    @SuppressLint({"UnknownNullness"})
    public int computeVerticalScrollOffset(RecyclerView.C4659a0 c4659a0) {
        return computeScrollOffset(c4659a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    @SuppressLint({"UnknownNullness"})
    public int computeVerticalScrollRange(RecyclerView.C4659a0 c4659a0) {
        return computeScrollRange(c4659a0);
    }

    public int convertFocusDirectionToLayoutDirection(int i14) {
        return i14 != 1 ? i14 != 2 ? i14 != 17 ? i14 != 33 ? i14 != 66 ? (i14 == 130 && this.mOrientation == 1) ? 1 : Integer.MIN_VALUE : this.mOrientation == 0 ? 1 : Integer.MIN_VALUE : this.mOrientation == 1 ? -1 : Integer.MIN_VALUE : this.mOrientation == 0 ? -1 : Integer.MIN_VALUE : (this.mOrientation != 1 && isLayoutRTL()) ? -1 : 1 : (this.mOrientation != 1 && isLayoutRTL()) ? 1 : -1;
    }

    public C4656c createLayoutState() {
        return new C4656c();
    }

    public void ensureLayoutState() {
        if (this.mLayoutState == null) {
            this.mLayoutState = createLayoutState();
        }
    }

    public int fill(RecyclerView.C4685w c4685w, C4656c c4656c, RecyclerView.C4659a0 c4659a0, boolean z14) {
        int i14 = c4656c.f25703c;
        int i15 = c4656c.f25707g;
        if (i15 != Integer.MIN_VALUE) {
            if (i14 < 0) {
                c4656c.f25707g = i15 + i14;
            }
            recycleByLayoutState(c4685w, c4656c);
        }
        int i16 = c4656c.f25703c + c4656c.f25708h;
        C4655b c4655b = this.mLayoutChunkResult;
        while (true) {
            if ((!c4656c.f25713m && i16 <= 0) || !c4656c.m22190c(c4659a0)) {
                break;
            }
            c4655b.m22187a();
            layoutChunk(c4685w, c4659a0, c4656c, c4655b);
            if (!c4655b.f25698b) {
                c4656c.f25702b += c4655b.f25697a * c4656c.f25706f;
                if (!c4655b.f25699c || c4656c.f25712l != null || !c4659a0.m22202e()) {
                    int i17 = c4656c.f25703c;
                    int i18 = c4655b.f25697a;
                    c4656c.f25703c = i17 - i18;
                    i16 -= i18;
                }
                int i19 = c4656c.f25707g;
                if (i19 != Integer.MIN_VALUE) {
                    int i24 = i19 + c4655b.f25697a;
                    c4656c.f25707g = i24;
                    int i25 = c4656c.f25703c;
                    if (i25 < 0) {
                        c4656c.f25707g = i24 + i25;
                    }
                    recycleByLayoutState(c4685w, c4656c);
                }
                if (z14 && c4655b.f25700d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i14 - c4656c.f25703c;
    }

    public int findFirstCompletelyVisibleItemPosition() {
        View viewFindOneVisibleChild = findOneVisibleChild(0, getChildCount(), true, false);
        if (viewFindOneVisibleChild == null) {
            return -1;
        }
        return getPosition(viewFindOneVisibleChild);
    }

    public View findFirstVisibleChildClosestToEnd(boolean z14, boolean z15) {
        return this.mShouldReverseLayout ? findOneVisibleChild(0, getChildCount(), z14, z15) : findOneVisibleChild(getChildCount() - 1, -1, z14, z15);
    }

    public View findFirstVisibleChildClosestToStart(boolean z14, boolean z15) {
        return this.mShouldReverseLayout ? findOneVisibleChild(getChildCount() - 1, -1, z14, z15) : findOneVisibleChild(0, getChildCount(), z14, z15);
    }

    public int findFirstVisibleItemPosition() {
        View viewFindOneVisibleChild = findOneVisibleChild(0, getChildCount(), false, true);
        if (viewFindOneVisibleChild == null) {
            return -1;
        }
        return getPosition(viewFindOneVisibleChild);
    }

    public int findLastCompletelyVisibleItemPosition() {
        View viewFindOneVisibleChild = findOneVisibleChild(getChildCount() - 1, -1, true, false);
        if (viewFindOneVisibleChild == null) {
            return -1;
        }
        return getPosition(viewFindOneVisibleChild);
    }

    public int findLastVisibleItemPosition() {
        View viewFindOneVisibleChild = findOneVisibleChild(getChildCount() - 1, -1, false, true);
        if (viewFindOneVisibleChild == null) {
            return -1;
        }
        return getPosition(viewFindOneVisibleChild);
    }

    public View findOnePartiallyOrCompletelyInvisibleChild(int i14, int i15) {
        int i16;
        int i17;
        ensureLayoutState();
        if (i15 <= i14 && i15 >= i14) {
            return getChildAt(i14);
        }
        if (this.mOrientationHelper.mo22576g(getChildAt(i14)) < this.mOrientationHelper.mo22582m()) {
            i16 = 16644;
            i17 = 16388;
        } else {
            i16 = 4161;
            i17 = 4097;
        }
        return this.mOrientation == 0 ? this.mHorizontalBoundCheck.m22612a(i14, i15, i16, i17) : this.mVerticalBoundCheck.m22612a(i14, i15, i16, i17);
    }

    public View findOneVisibleChild(int i14, int i15, boolean z14, boolean z15) {
        ensureLayoutState();
        int i16 = z14 ? 24579 : 320;
        int i17 = z15 ? 320 : 0;
        return this.mOrientation == 0 ? this.mHorizontalBoundCheck.m22612a(i14, i15, i16, i17) : this.mVerticalBoundCheck.m22612a(i14, i15, i16, i17);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View findReferenceChild(androidx.recyclerview.widget.RecyclerView.C4685w r17, androidx.recyclerview.widget.RecyclerView.C4659a0 r18, boolean r19, boolean r20) {
        /*
            r16 = this;
            r0 = r16
            r0.ensureLayoutState()
            int r1 = r0.getChildCount()
            r2 = 0
            r3 = 1
            if (r20 == 0) goto L15
            int r1 = r0.getChildCount()
            int r1 = r1 - r3
            r4 = -1
            r5 = r4
            goto L18
        L15:
            r4 = r1
            r1 = r2
            r5 = r3
        L18:
            int r6 = r18.m22199b()
            androidx.recyclerview.widget.q r7 = r0.mOrientationHelper
            int r7 = r7.mo22582m()
            androidx.recyclerview.widget.q r8 = r0.mOrientationHelper
            int r8 = r8.mo22578i()
            r9 = 0
            r10 = r9
            r11 = r10
        L2b:
            if (r1 == r4) goto L7a
            android.view.View r12 = r0.getChildAt(r1)
            int r13 = r0.getPosition(r12)
            androidx.recyclerview.widget.q r14 = r0.mOrientationHelper
            int r14 = r14.mo22576g(r12)
            androidx.recyclerview.widget.q r15 = r0.mOrientationHelper
            int r15 = r15.mo22573d(r12)
            if (r13 < 0) goto L78
            if (r13 >= r6) goto L78
            android.view.ViewGroup$LayoutParams r13 = r12.getLayoutParams()
            androidx.recyclerview.widget.RecyclerView$q r13 = (androidx.recyclerview.widget.RecyclerView.C4679q) r13
            boolean r13 = r13.m22263c()
            if (r13 == 0) goto L55
            if (r11 != 0) goto L78
            r11 = r12
            goto L78
        L55:
            if (r15 > r7) goto L5b
            if (r14 >= r7) goto L5b
            r13 = r3
            goto L5c
        L5b:
            r13 = r2
        L5c:
            if (r14 < r8) goto L62
            if (r15 <= r8) goto L62
            r14 = r3
            goto L63
        L62:
            r14 = r2
        L63:
            if (r13 != 0) goto L69
            if (r14 == 0) goto L68
            goto L69
        L68:
            return r12
        L69:
            if (r19 == 0) goto L71
            if (r14 == 0) goto L6e
            goto L73
        L6e:
            if (r9 != 0) goto L78
            goto L77
        L71:
            if (r13 == 0) goto L75
        L73:
            r10 = r12
            goto L78
        L75:
            if (r9 != 0) goto L78
        L77:
            r9 = r12
        L78:
            int r1 = r1 + r5
            goto L2b
        L7a:
            if (r9 == 0) goto L7d
            return r9
        L7d:
            if (r10 == 0) goto L80
            return r10
        L80:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.LinearLayoutManager.findReferenceChild(androidx.recyclerview.widget.RecyclerView$w, androidx.recyclerview.widget.RecyclerView$a0, boolean, boolean):android.view.View");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    @SuppressLint({"UnknownNullness"})
    public View findViewByPosition(int i14) {
        int childCount = getChildCount();
        if (childCount == 0) {
            return null;
        }
        int position = i14 - getPosition(getChildAt(0));
        if (position >= 0 && position < childCount) {
            View childAt = getChildAt(position);
            if (getPosition(childAt) == i14) {
                return childAt;
            }
        }
        return super.findViewByPosition(i14);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    @SuppressLint({"UnknownNullness"})
    public RecyclerView.C4679q generateDefaultLayoutParams() {
        return new RecyclerView.C4679q(-2, -2);
    }

    @Deprecated
    public int getExtraLayoutSpace(RecyclerView.C4659a0 c4659a0) {
        if (c4659a0.m22201d()) {
            return this.mOrientationHelper.mo22583n();
        }
        return 0;
    }

    public int getInitialPrefetchItemCount() {
        return this.mInitialPrefetchItemCount;
    }

    public int getOrientation() {
        return this.mOrientation;
    }

    public boolean getRecycleChildrenOnDetach() {
        return this.mRecycleChildrenOnDetach;
    }

    public boolean getReverseLayout() {
        return this.mReverseLayout;
    }

    public boolean getStackFromEnd() {
        return this.mStackFromEnd;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public boolean isAutoMeasureEnabled() {
        return true;
    }

    public boolean isLayoutRTL() {
        return getLayoutDirection() == 1;
    }

    public boolean isSmoothScrollbarEnabled() {
        return this.mSmoothScrollbarEnabled;
    }

    public void layoutChunk(RecyclerView.C4685w c4685w, RecyclerView.C4659a0 c4659a0, C4656c c4656c, C4655b c4655b) {
        int i14;
        int i15;
        int i16;
        int i17;
        int paddingLeft;
        int iMo22575f;
        int i18;
        int i19;
        View viewM22191d = c4656c.m22191d(c4685w);
        if (viewM22191d == null) {
            c4655b.f25698b = true;
            return;
        }
        RecyclerView.C4679q c4679q = (RecyclerView.C4679q) viewM22191d.getLayoutParams();
        if (c4656c.f25712l == null) {
            if (this.mShouldReverseLayout == (c4656c.f25706f == -1)) {
                addView(viewM22191d);
            } else {
                addView(viewM22191d, 0);
            }
        } else {
            if (this.mShouldReverseLayout == (c4656c.f25706f == -1)) {
                addDisappearingView(viewM22191d);
            } else {
                addDisappearingView(viewM22191d, 0);
            }
        }
        measureChildWithMargins(viewM22191d, 0, 0);
        c4655b.f25697a = this.mOrientationHelper.mo22574e(viewM22191d);
        if (this.mOrientation == 1) {
            if (isLayoutRTL()) {
                iMo22575f = getWidth() - getPaddingRight();
                paddingLeft = iMo22575f - this.mOrientationHelper.mo22575f(viewM22191d);
            } else {
                paddingLeft = getPaddingLeft();
                iMo22575f = this.mOrientationHelper.mo22575f(viewM22191d) + paddingLeft;
            }
            if (c4656c.f25706f == -1) {
                i19 = c4656c.f25702b;
                i18 = i19 - c4655b.f25697a;
            } else {
                i18 = c4656c.f25702b;
                i19 = c4655b.f25697a + i18;
            }
            int i24 = paddingLeft;
            i17 = i18;
            i16 = i24;
            i15 = i19;
            i14 = iMo22575f;
        } else {
            int paddingTop = getPaddingTop();
            int iMo22575f2 = this.mOrientationHelper.mo22575f(viewM22191d) + paddingTop;
            if (c4656c.f25706f == -1) {
                int i25 = c4656c.f25702b;
                i16 = i25 - c4655b.f25697a;
                i14 = i25;
                i15 = iMo22575f2;
            } else {
                int i26 = c4656c.f25702b;
                i14 = c4655b.f25697a + i26;
                i15 = iMo22575f2;
                i16 = i26;
            }
            i17 = paddingTop;
        }
        layoutDecoratedWithMargins(viewM22191d, i16, i17, i14, i15);
        if (c4679q.m22263c() || c4679q.m22262b()) {
            c4655b.f25699c = true;
        }
        c4655b.f25700d = viewM22191d.hasFocusable();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    @SuppressLint({"UnknownNullness"})
    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.C4685w c4685w) {
        super.onDetachedFromWindow(recyclerView, c4685w);
        if (this.mRecycleChildrenOnDetach) {
            removeAndRecycleAllViews(c4685w);
            c4685w.m22301c();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    @SuppressLint({"UnknownNullness"})
    public View onFocusSearchFailed(View view, int i14, RecyclerView.C4685w c4685w, RecyclerView.C4659a0 c4659a0) {
        int iConvertFocusDirectionToLayoutDirection;
        resolveShouldLayoutReverse();
        if (getChildCount() == 0 || (iConvertFocusDirectionToLayoutDirection = convertFocusDirectionToLayoutDirection(i14)) == Integer.MIN_VALUE) {
            return null;
        }
        ensureLayoutState();
        updateLayoutState(iConvertFocusDirectionToLayoutDirection, (int) (this.mOrientationHelper.mo22583n() * MAX_SCROLL_FACTOR), false, c4659a0);
        C4656c c4656c = this.mLayoutState;
        c4656c.f25707g = Integer.MIN_VALUE;
        c4656c.f25701a = false;
        fill(c4685w, c4656c, c4659a0, true);
        View viewFindPartiallyOrCompletelyInvisibleChildClosestToStart = iConvertFocusDirectionToLayoutDirection == -1 ? findPartiallyOrCompletelyInvisibleChildClosestToStart() : findPartiallyOrCompletelyInvisibleChildClosestToEnd();
        View childClosestToStart = iConvertFocusDirectionToLayoutDirection == -1 ? getChildClosestToStart() : getChildClosestToEnd();
        if (!childClosestToStart.hasFocusable()) {
            return viewFindPartiallyOrCompletelyInvisibleChildClosestToStart;
        }
        if (viewFindPartiallyOrCompletelyInvisibleChildClosestToStart == null) {
            return null;
        }
        return childClosestToStart;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    @SuppressLint({"UnknownNullness"})
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            accessibilityEvent.setFromIndex(findFirstVisibleItemPosition());
            accessibilityEvent.setToIndex(findLastVisibleItemPosition());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    @SuppressLint({"UnknownNullness"})
    public void onLayoutChildren(RecyclerView.C4685w c4685w, RecyclerView.C4659a0 c4659a0) {
        int i14;
        int i15;
        int i16;
        int i17;
        int iFixLayoutEndGap;
        int i18;
        View viewFindViewByPosition;
        int iMo22576g;
        int iMo22578i;
        int i19 = -1;
        if (!(this.mPendingSavedState == null && this.mPendingScrollPosition == -1) && c4659a0.m22199b() == 0) {
            removeAndRecycleAllViews(c4685w);
            return;
        }
        SavedState savedState = this.mPendingSavedState;
        if (savedState != null && savedState.m22178a()) {
            this.mPendingScrollPosition = this.mPendingSavedState.f25689d;
        }
        ensureLayoutState();
        this.mLayoutState.f25701a = false;
        resolveShouldLayoutReverse();
        View focusedChild = getFocusedChild();
        C4654a c4654a = this.mAnchorInfo;
        if (!c4654a.f25696e || this.mPendingScrollPosition != -1 || this.mPendingSavedState != null) {
            c4654a.m22186e();
            C4654a c4654a2 = this.mAnchorInfo;
            c4654a2.f25695d = this.mShouldReverseLayout ^ this.mStackFromEnd;
            updateAnchorInfoForLayout(c4685w, c4659a0, c4654a2);
            this.mAnchorInfo.f25696e = true;
        } else if (focusedChild != null && (this.mOrientationHelper.mo22576g(focusedChild) >= this.mOrientationHelper.mo22578i() || this.mOrientationHelper.mo22573d(focusedChild) <= this.mOrientationHelper.mo22582m())) {
            this.mAnchorInfo.m22184c(focusedChild, getPosition(focusedChild));
        }
        C4656c c4656c = this.mLayoutState;
        c4656c.f25706f = c4656c.f25711k >= 0 ? 1 : -1;
        int[] iArr = this.mReusableIntPair;
        iArr[0] = 0;
        iArr[1] = 0;
        calculateExtraLayoutSpace(c4659a0, iArr);
        int iMax = Math.max(0, this.mReusableIntPair[0]) + this.mOrientationHelper.mo22582m();
        int iMax2 = Math.max(0, this.mReusableIntPair[1]) + this.mOrientationHelper.mo22579j();
        if (c4659a0.m22202e() && (i18 = this.mPendingScrollPosition) != -1 && this.mPendingScrollPositionOffset != Integer.MIN_VALUE && (viewFindViewByPosition = findViewByPosition(i18)) != null) {
            if (this.mShouldReverseLayout) {
                iMo22578i = this.mOrientationHelper.mo22578i() - this.mOrientationHelper.mo22573d(viewFindViewByPosition);
                iMo22576g = this.mPendingScrollPositionOffset;
            } else {
                iMo22576g = this.mOrientationHelper.mo22576g(viewFindViewByPosition) - this.mOrientationHelper.mo22582m();
                iMo22578i = this.mPendingScrollPositionOffset;
            }
            int i24 = iMo22578i - iMo22576g;
            if (i24 > 0) {
                iMax += i24;
            } else {
                iMax2 -= i24;
            }
        }
        C4654a c4654a3 = this.mAnchorInfo;
        if (!c4654a3.f25695d ? !this.mShouldReverseLayout : this.mShouldReverseLayout) {
            i19 = 1;
        }
        onAnchorReady(c4685w, c4659a0, c4654a3, i19);
        detachAndScrapAttachedViews(c4685w);
        this.mLayoutState.f25713m = resolveIsInfinite();
        this.mLayoutState.f25710j = c4659a0.m22202e();
        this.mLayoutState.f25709i = 0;
        C4654a c4654a4 = this.mAnchorInfo;
        if (c4654a4.f25695d) {
            updateLayoutStateToFillStart(c4654a4);
            C4656c c4656c2 = this.mLayoutState;
            c4656c2.f25708h = iMax;
            fill(c4685w, c4656c2, c4659a0, false);
            C4656c c4656c3 = this.mLayoutState;
            i15 = c4656c3.f25702b;
            int i25 = c4656c3.f25704d;
            int i26 = c4656c3.f25703c;
            if (i26 > 0) {
                iMax2 += i26;
            }
            updateLayoutStateToFillEnd(this.mAnchorInfo);
            C4656c c4656c4 = this.mLayoutState;
            c4656c4.f25708h = iMax2;
            c4656c4.f25704d += c4656c4.f25705e;
            fill(c4685w, c4656c4, c4659a0, false);
            C4656c c4656c5 = this.mLayoutState;
            i14 = c4656c5.f25702b;
            int i27 = c4656c5.f25703c;
            if (i27 > 0) {
                updateLayoutStateToFillStart(i25, i15);
                C4656c c4656c6 = this.mLayoutState;
                c4656c6.f25708h = i27;
                fill(c4685w, c4656c6, c4659a0, false);
                i15 = this.mLayoutState.f25702b;
            }
        } else {
            updateLayoutStateToFillEnd(c4654a4);
            C4656c c4656c7 = this.mLayoutState;
            c4656c7.f25708h = iMax2;
            fill(c4685w, c4656c7, c4659a0, false);
            C4656c c4656c8 = this.mLayoutState;
            i14 = c4656c8.f25702b;
            int i28 = c4656c8.f25704d;
            int i29 = c4656c8.f25703c;
            if (i29 > 0) {
                iMax += i29;
            }
            updateLayoutStateToFillStart(this.mAnchorInfo);
            C4656c c4656c9 = this.mLayoutState;
            c4656c9.f25708h = iMax;
            c4656c9.f25704d += c4656c9.f25705e;
            fill(c4685w, c4656c9, c4659a0, false);
            C4656c c4656c10 = this.mLayoutState;
            i15 = c4656c10.f25702b;
            int i34 = c4656c10.f25703c;
            if (i34 > 0) {
                updateLayoutStateToFillEnd(i28, i14);
                C4656c c4656c11 = this.mLayoutState;
                c4656c11.f25708h = i34;
                fill(c4685w, c4656c11, c4659a0, false);
                i14 = this.mLayoutState.f25702b;
            }
        }
        if (getChildCount() > 0) {
            if (this.mShouldReverseLayout ^ this.mStackFromEnd) {
                int iFixLayoutEndGap2 = fixLayoutEndGap(i14, c4685w, c4659a0, true);
                i16 = i15 + iFixLayoutEndGap2;
                i17 = i14 + iFixLayoutEndGap2;
                iFixLayoutEndGap = fixLayoutStartGap(i16, c4685w, c4659a0, false);
            } else {
                int iFixLayoutStartGap = fixLayoutStartGap(i15, c4685w, c4659a0, true);
                i16 = i15 + iFixLayoutStartGap;
                i17 = i14 + iFixLayoutStartGap;
                iFixLayoutEndGap = fixLayoutEndGap(i17, c4685w, c4659a0, false);
            }
            i15 = i16 + iFixLayoutEndGap;
            i14 = i17 + iFixLayoutEndGap;
        }
        layoutForPredictiveAnimations(c4685w, c4659a0, i15, i14);
        if (c4659a0.m22202e()) {
            this.mAnchorInfo.m22186e();
        } else {
            this.mOrientationHelper.m22588s();
        }
        this.mLastStackFromEnd = this.mStackFromEnd;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    @SuppressLint({"UnknownNullness"})
    public void onLayoutCompleted(RecyclerView.C4659a0 c4659a0) {
        super.onLayoutCompleted(c4659a0);
        this.mPendingSavedState = null;
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        this.mAnchorInfo.m22186e();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    @SuppressLint({"UnknownNullness"})
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.mPendingSavedState = savedState;
            if (this.mPendingScrollPosition != -1) {
                savedState.m22179b();
            }
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    @SuppressLint({"UnknownNullness"})
    public Parcelable onSaveInstanceState() {
        if (this.mPendingSavedState != null) {
            return new SavedState(this.mPendingSavedState);
        }
        SavedState savedState = new SavedState();
        if (getChildCount() <= 0) {
            savedState.m22179b();
            return savedState;
        }
        ensureLayoutState();
        boolean z14 = this.mLastStackFromEnd ^ this.mShouldReverseLayout;
        savedState.f25691f = z14;
        if (z14) {
            View childClosestToEnd = getChildClosestToEnd();
            savedState.f25690e = this.mOrientationHelper.mo22578i() - this.mOrientationHelper.mo22573d(childClosestToEnd);
            savedState.f25689d = getPosition(childClosestToEnd);
            return savedState;
        }
        View childClosestToStart = getChildClosestToStart();
        savedState.f25689d = getPosition(childClosestToStart);
        savedState.f25690e = this.mOrientationHelper.mo22576g(childClosestToStart) - this.mOrientationHelper.mo22582m();
        return savedState;
    }

    public void prepareForDrop(@NonNull View view, @NonNull View view2, int i14, int i15) {
        assertNotInLayoutOrScroll("Cannot drop a view during a scroll or layout calculation");
        ensureLayoutState();
        resolveShouldLayoutReverse();
        int position = getPosition(view);
        int position2 = getPosition(view2);
        char c14 = position < position2 ? (char) 1 : (char) 65535;
        if (this.mShouldReverseLayout) {
            if (c14 == 1) {
                scrollToPositionWithOffset(position2, this.mOrientationHelper.mo22578i() - (this.mOrientationHelper.mo22576g(view2) + this.mOrientationHelper.mo22574e(view)));
                return;
            } else {
                scrollToPositionWithOffset(position2, this.mOrientationHelper.mo22578i() - this.mOrientationHelper.mo22573d(view2));
                return;
            }
        }
        if (c14 == 65535) {
            scrollToPositionWithOffset(position2, this.mOrientationHelper.mo22576g(view2));
        } else {
            scrollToPositionWithOffset(position2, this.mOrientationHelper.mo22573d(view2) - this.mOrientationHelper.mo22574e(view));
        }
    }

    public boolean resolveIsInfinite() {
        return this.mOrientationHelper.mo22580k() == 0 && this.mOrientationHelper.mo22577h() == 0;
    }

    public int scrollBy(int i14, RecyclerView.C4685w c4685w, RecyclerView.C4659a0 c4659a0) {
        if (getChildCount() == 0 || i14 == 0) {
            return 0;
        }
        ensureLayoutState();
        this.mLayoutState.f25701a = true;
        int i15 = i14 > 0 ? 1 : -1;
        int iAbs = Math.abs(i14);
        updateLayoutState(i15, iAbs, true, c4659a0);
        C4656c c4656c = this.mLayoutState;
        int iFill = c4656c.f25707g + fill(c4685w, c4656c, c4659a0, false);
        if (iFill < 0) {
            return 0;
        }
        if (iAbs > iFill) {
            i14 = i15 * iFill;
        }
        this.mOrientationHelper.mo22587r(-i14);
        this.mLayoutState.f25711k = i14;
        return i14;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    @SuppressLint({"UnknownNullness"})
    public int scrollHorizontallyBy(int i14, RecyclerView.C4685w c4685w, RecyclerView.C4659a0 c4659a0) {
        if (this.mOrientation == 1) {
            return 0;
        }
        return scrollBy(i14, c4685w, c4659a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public void scrollToPosition(int i14) {
        this.mPendingScrollPosition = i14;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        SavedState savedState = this.mPendingSavedState;
        if (savedState != null) {
            savedState.m22179b();
        }
        requestLayout();
    }

    public void scrollToPositionWithOffset(int i14, int i15) {
        this.mPendingScrollPosition = i14;
        this.mPendingScrollPositionOffset = i15;
        SavedState savedState = this.mPendingSavedState;
        if (savedState != null) {
            savedState.m22179b();
        }
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    @SuppressLint({"UnknownNullness"})
    public int scrollVerticallyBy(int i14, RecyclerView.C4685w c4685w, RecyclerView.C4659a0 c4659a0) {
        if (this.mOrientation == 0) {
            return 0;
        }
        return scrollBy(i14, c4685w, c4659a0);
    }

    public void setInitialPrefetchItemCount(int i14) {
        this.mInitialPrefetchItemCount = i14;
    }

    public void setOrientation(int i14) {
        if (i14 != 0 && i14 != 1) {
            throw new IllegalArgumentException("invalid orientation:" + i14);
        }
        assertNotInLayoutOrScroll(null);
        if (i14 != this.mOrientation || this.mOrientationHelper == null) {
            AbstractC4711q abstractC4711qM22571b = AbstractC4711q.m22571b(this, i14);
            this.mOrientationHelper = abstractC4711qM22571b;
            this.mAnchorInfo.f25692a = abstractC4711qM22571b;
            this.mOrientation = i14;
            requestLayout();
        }
    }

    public void setRecycleChildrenOnDetach(boolean z14) {
        this.mRecycleChildrenOnDetach = z14;
    }

    public void setReverseLayout(boolean z14) {
        assertNotInLayoutOrScroll(null);
        if (z14 == this.mReverseLayout) {
            return;
        }
        this.mReverseLayout = z14;
        requestLayout();
    }

    public void setSmoothScrollbarEnabled(boolean z14) {
        this.mSmoothScrollbarEnabled = z14;
    }

    public void setStackFromEnd(boolean z14) {
        assertNotInLayoutOrScroll(null);
        if (this.mStackFromEnd == z14) {
            return;
        }
        this.mStackFromEnd = z14;
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public boolean shouldMeasureTwice() {
        return (getHeightMode() == 1073741824 || getWidthMode() == 1073741824 || !hasFlexibleChildInBothOrientations()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    @SuppressLint({"UnknownNullness"})
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.C4659a0 c4659a0, int i14) {
        C4707m c4707m = new C4707m(recyclerView.getContext());
        c4707m.setTargetPosition(i14);
        startSmoothScroll(c4707m);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public boolean supportsPredictiveItemAnimations() {
        return this.mPendingSavedState == null && this.mLastStackFromEnd == this.mStackFromEnd;
    }

    public void validateChildOrder() {
        Log.d(TAG, "validating child count " + getChildCount());
        if (getChildCount() < 1) {
            return;
        }
        int position = getPosition(getChildAt(0));
        int iMo22576g = this.mOrientationHelper.mo22576g(getChildAt(0));
        if (this.mShouldReverseLayout) {
            for (int i14 = 1; i14 < getChildCount(); i14++) {
                View childAt = getChildAt(i14);
                int position2 = getPosition(childAt);
                int iMo22576g2 = this.mOrientationHelper.mo22576g(childAt);
                if (position2 < position) {
                    logChildren();
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append("detected invalid position. loc invalid? ");
                    sb4.append(iMo22576g2 < iMo22576g);
                    throw new RuntimeException(sb4.toString());
                }
                if (iMo22576g2 > iMo22576g) {
                    logChildren();
                    throw new RuntimeException("detected invalid location");
                }
            }
            return;
        }
        for (int i15 = 1; i15 < getChildCount(); i15++) {
            View childAt2 = getChildAt(i15);
            int position3 = getPosition(childAt2);
            int iMo22576g3 = this.mOrientationHelper.mo22576g(childAt2);
            if (position3 < position) {
                logChildren();
                StringBuilder sb5 = new StringBuilder();
                sb5.append("detected invalid position. loc invalid? ");
                sb5.append(iMo22576g3 < iMo22576g);
                throw new RuntimeException(sb5.toString());
            }
            if (iMo22576g3 < iMo22576g) {
                logChildren();
                throw new RuntimeException("detected invalid location");
            }
        }
    }

    public LinearLayoutManager(@SuppressLint({"UnknownNullness"}) Context context, int i14, boolean z14) {
        this.mOrientation = 1;
        this.mReverseLayout = false;
        this.mShouldReverseLayout = false;
        this.mStackFromEnd = false;
        this.mSmoothScrollbarEnabled = true;
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        this.mPendingSavedState = null;
        this.mAnchorInfo = new C4654a();
        this.mLayoutChunkResult = new C4655b();
        this.mInitialPrefetchItemCount = 2;
        this.mReusableIntPair = new int[2];
        setOrientation(i14);
        setReverseLayout(z14);
    }

    private void updateLayoutStateToFillEnd(int i14, int i15) {
        this.mLayoutState.f25703c = this.mOrientationHelper.mo22578i() - i15;
        C4656c c4656c = this.mLayoutState;
        c4656c.f25705e = this.mShouldReverseLayout ? -1 : 1;
        c4656c.f25704d = i14;
        c4656c.f25706f = 1;
        c4656c.f25702b = i15;
        c4656c.f25707g = Integer.MIN_VALUE;
    }

    private void updateLayoutStateToFillStart(int i14, int i15) {
        this.mLayoutState.f25703c = i15 - this.mOrientationHelper.mo22582m();
        C4656c c4656c = this.mLayoutState;
        c4656c.f25704d = i14;
        c4656c.f25705e = this.mShouldReverseLayout ? 1 : -1;
        c4656c.f25706f = -1;
        c4656c.f25702b = i15;
        c4656c.f25707g = Integer.MIN_VALUE;
    }

    @SuppressLint({"UnknownNullness"})
    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i14, int i15) {
        this.mOrientation = 1;
        this.mReverseLayout = false;
        this.mShouldReverseLayout = false;
        this.mStackFromEnd = false;
        this.mSmoothScrollbarEnabled = true;
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        this.mPendingSavedState = null;
        this.mAnchorInfo = new C4654a();
        this.mLayoutChunkResult = new C4655b();
        this.mInitialPrefetchItemCount = 2;
        this.mReusableIntPair = new int[2];
        RecyclerView.AbstractC4678p.d properties = RecyclerView.AbstractC4678p.getProperties(context, attributeSet, i14, i15);
        setOrientation(properties.f25756a);
        setReverseLayout(properties.f25758c);
        setStackFromEnd(properties.f25759d);
    }

    public void onAnchorReady(RecyclerView.C4685w c4685w, RecyclerView.C4659a0 c4659a0, C4654a c4654a, int i14) {
    }
}
