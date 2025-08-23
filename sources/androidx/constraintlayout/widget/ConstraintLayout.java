package androidx.constraintlayout.widget;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.account.presenter.Presenter;
import com.expedia.bookings.fragment.PendingPointsDialogFragment;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.webview.WebViewConstants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import com.google.android.gms.maps.model.PinConfig;
import io.ably.lib.util.AgentHeaderCreator;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import okhttp3.internal.http2.Http2Connection;
import p502p2.C59328e;
import p660v2.C77130d;
import p660v2.C77131e;
import p660v2.C77132f;
import p660v2.C77134h;
import p660v2.C77137k;
import p660v2.C77138l;
import p690w2.C78682b;

/* loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {
    private static final boolean DEBUG = false;
    private static final boolean DEBUG_DRAW_CONSTRAINTS = false;
    public static final int DESIGN_INFO_ID = 0;
    private static final boolean MEASURE = false;
    private static final boolean OPTIMIZE_HEIGHT_CHANGE = false;
    private static final String TAG = "ConstraintLayout";
    private static final boolean USE_CONSTRAINTS_HELPER = true;
    public static final String VERSION = "ConstraintLayout-2.1.4";
    private static C3716e sSharedValues;
    SparseArray<View> mChildrenByIds;
    private ArrayList<ConstraintHelper> mConstraintHelpers;
    protected C3713b mConstraintLayoutSpec;
    private C3714c mConstraintSet;
    private int mConstraintSetId;
    private AbstractC3715d mConstraintsChangedListener;
    private HashMap<String, Integer> mDesignIds;
    protected boolean mDirtyHierarchy;
    private int mLastMeasureHeight;
    int mLastMeasureHeightMode;
    int mLastMeasureHeightSize;
    private int mLastMeasureWidth;
    int mLastMeasureWidthMode;
    int mLastMeasureWidthSize;
    protected C77132f mLayoutWidget;
    private int mMaxHeight;
    private int mMaxWidth;
    C3709c mMeasurer;
    private C59328e mMetrics;
    private int mMinHeight;
    private int mMinWidth;
    private int mOnMeasureHeightMeasureSpec;
    private int mOnMeasureWidthMeasureSpec;
    private int mOptimizationLevel;
    private SparseArray<C77131e> mTempMapIdToWidget;

    /* renamed from: androidx.constraintlayout.widget.ConstraintLayout$a */
    public static /* synthetic */ class C3707a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f20676a;

        static {
            int[] iArr = new int[C77131e.b.values().length];
            f20676a = iArr;
            try {
                iArr[C77131e.b.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20676a[C77131e.b.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20676a[C77131e.b.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f20676a[C77131e.b.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: androidx.constraintlayout.widget.ConstraintLayout$c */
    public class C3709c implements C78682b.b {

        /* renamed from: a */
        public ConstraintLayout f20753a;

        /* renamed from: b */
        public int f20754b;

        /* renamed from: c */
        public int f20755c;

        /* renamed from: d */
        public int f20756d;

        /* renamed from: e */
        public int f20757e;

        /* renamed from: f */
        public int f20758f;

        /* renamed from: g */
        public int f20759g;

        public C3709c(ConstraintLayout constraintLayout) {
            this.f20753a = constraintLayout;
        }

        @Override // p690w2.C78682b.b
        /* renamed from: a */
        public final void mo15709a() {
            int childCount = this.f20753a.getChildCount();
            for (int i14 = 0; i14 < childCount; i14++) {
                View childAt = this.f20753a.getChildAt(i14);
                if (childAt instanceof Placeholder) {
                    ((Placeholder) childAt).m16040a(this.f20753a);
                }
            }
            int size = this.f20753a.mConstraintHelpers.size();
            if (size > 0) {
                for (int i15 = 0; i15 < size; i15++) {
                    ((ConstraintHelper) this.f20753a.mConstraintHelpers.get(i15)).m16030q(this.f20753a);
                }
            }
        }

        @Override // p690w2.C78682b.b
        @SuppressLint({"WrongCall"})
        /* renamed from: b */
        public final void mo15710b(C77131e c77131e, C78682b.a aVar) {
            int iMakeMeasureSpec;
            int iMakeMeasureSpec2;
            int baseline;
            int iMax;
            int iMax2;
            int i14;
            if (c77131e == null) {
                return;
            }
            if (c77131e.m241989X() == 8 && !c77131e.m242024l0()) {
                aVar.f322616e = 0;
                aVar.f322617f = 0;
                aVar.f322618g = 0;
                return;
            }
            if (c77131e.m241965L() == null) {
                return;
            }
            C77131e.b bVar = aVar.f322612a;
            C77131e.b bVar2 = aVar.f322613b;
            int i15 = aVar.f322614c;
            int i16 = aVar.f322615d;
            int i17 = this.f20754b + this.f20755c;
            int i18 = this.f20756d;
            View view = (View) c77131e.m242042s();
            int[] iArr = C3707a.f20676a;
            int i19 = iArr[bVar.ordinal()];
            if (i19 == 1) {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i15, 1073741824);
            } else if (i19 == 2) {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f20758f, i18, -2);
            } else if (i19 == 3) {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f20758f, i18 + c77131e.m241945B(), -1);
            } else if (i19 != 4) {
                iMakeMeasureSpec = 0;
            } else {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f20758f, i18, -2);
                boolean z14 = c77131e.f313365w == 1;
                int i24 = aVar.f322621j;
                if (i24 == C78682b.a.f322610l || i24 == C78682b.a.f322611m) {
                    boolean z15 = view.getMeasuredHeight() == c77131e.m242053x();
                    if (aVar.f322621j == C78682b.a.f322611m || !z14 || ((z14 && z15) || (view instanceof Placeholder) || c77131e.mo241910p0())) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(c77131e.m241991Y(), 1073741824);
                    }
                }
            }
            int i25 = iArr[bVar2.ordinal()];
            if (i25 == 1) {
                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
            } else if (i25 == 2) {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f20759g, i17, -2);
            } else if (i25 == 3) {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f20759g, i17 + c77131e.m241987W(), -1);
            } else if (i25 != 4) {
                iMakeMeasureSpec2 = 0;
            } else {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f20759g, i17, -2);
                boolean z16 = c77131e.f313367x == 1;
                int i26 = aVar.f322621j;
                if (i26 == C78682b.a.f322610l || i26 == C78682b.a.f322611m) {
                    boolean z17 = view.getMeasuredWidth() == c77131e.m241991Y();
                    if (aVar.f322621j == C78682b.a.f322611m || !z16 || ((z16 && z17) || (view instanceof Placeholder) || c77131e.mo241911q0())) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(c77131e.m242053x(), 1073741824);
                    }
                }
            }
            C77132f c77132f = (C77132f) c77131e.m241965L();
            if (c77132f != null && C77137k.m242166b(ConstraintLayout.this.mOptimizationLevel, 256) && view.getMeasuredWidth() == c77131e.m241991Y() && view.getMeasuredWidth() < c77132f.m241991Y() && view.getMeasuredHeight() == c77131e.m242053x() && view.getMeasuredHeight() < c77132f.m242053x() && view.getBaseline() == c77131e.m242035p() && !c77131e.m242033o0() && m16037d(c77131e.m241947C(), iMakeMeasureSpec, c77131e.m241991Y()) && m16037d(c77131e.m241949D(), iMakeMeasureSpec2, c77131e.m242053x())) {
                aVar.f322616e = c77131e.m241991Y();
                aVar.f322617f = c77131e.m242053x();
                aVar.f322618g = c77131e.m242035p();
                return;
            }
            C77131e.b bVar3 = C77131e.b.MATCH_CONSTRAINT;
            boolean z18 = bVar == bVar3;
            boolean z19 = bVar2 == bVar3;
            C77131e.b bVar4 = C77131e.b.MATCH_PARENT;
            boolean z24 = bVar2 == bVar4 || bVar2 == C77131e.b.FIXED;
            boolean z25 = bVar == bVar4 || bVar == C77131e.b.FIXED;
            boolean z26 = z18 && c77131e.f313328d0 > 0.0f;
            boolean z27 = z19 && c77131e.f313328d0 > 0.0f;
            if (view == null) {
                return;
            }
            C3708b c3708b = (C3708b) view.getLayoutParams();
            int i27 = aVar.f322621j;
            if (i27 != C78682b.a.f322610l && i27 != C78682b.a.f322611m && z18 && c77131e.f313365w == 0 && z19 && c77131e.f313367x == 0) {
                i14 = -1;
                iMax2 = 0;
                baseline = 0;
                iMax = 0;
            } else {
                if ((view instanceof VirtualLayout) && (c77131e instanceof C77138l)) {
                    ((VirtualLayout) view).mo15807u((C77138l) c77131e, iMakeMeasureSpec, iMakeMeasureSpec2);
                } else {
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                }
                c77131e.m241990X0(iMakeMeasureSpec, iMakeMeasureSpec2);
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                baseline = view.getBaseline();
                int i28 = c77131e.f313371z;
                iMax = i28 > 0 ? Math.max(i28, measuredWidth) : measuredWidth;
                int i29 = c77131e.f313285A;
                if (i29 > 0) {
                    iMax = Math.min(i29, iMax);
                }
                int i34 = c77131e.f313289C;
                iMax2 = i34 > 0 ? Math.max(i34, measuredHeight) : measuredHeight;
                boolean z28 = z25;
                int i35 = c77131e.f313291D;
                if (i35 > 0) {
                    iMax2 = Math.min(i35, iMax2);
                }
                if (!C77137k.m242166b(ConstraintLayout.this.mOptimizationLevel, 1)) {
                    if (z26 && z24) {
                        iMax = (int) ((iMax2 * c77131e.f313328d0) + 0.5f);
                    } else if (z27 && z28) {
                        iMax2 = (int) ((iMax / c77131e.f313328d0) + 0.5f);
                    }
                }
                if (measuredWidth != iMax || measuredHeight != iMax2) {
                    if (measuredWidth != iMax) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMax, 1073741824);
                    }
                    if (measuredHeight != iMax2) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMax2, 1073741824);
                    }
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    c77131e.m241990X0(iMakeMeasureSpec, iMakeMeasureSpec2);
                    iMax = view.getMeasuredWidth();
                    iMax2 = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                }
                i14 = -1;
            }
            boolean z29 = baseline != i14;
            aVar.f322620i = (iMax == aVar.f322614c && iMax2 == aVar.f322615d) ? false : true;
            if (c3708b.f20716g0) {
                z29 = true;
            }
            if (z29 && baseline != -1 && c77131e.m242035p() != baseline) {
                aVar.f322620i = true;
            }
            aVar.f322616e = iMax;
            aVar.f322617f = iMax2;
            aVar.f322619h = z29;
            aVar.f322618g = baseline;
        }

        /* renamed from: c */
        public void m16036c(int i14, int i15, int i16, int i17, int i18, int i19) {
            this.f20754b = i16;
            this.f20755c = i17;
            this.f20756d = i18;
            this.f20757e = i19;
            this.f20758f = i14;
            this.f20759g = i15;
        }

        /* renamed from: d */
        public final boolean m16037d(int i14, int i15, int i16) {
            if (i14 == i15) {
                return true;
            }
            int mode = View.MeasureSpec.getMode(i14);
            View.MeasureSpec.getSize(i14);
            int mode2 = View.MeasureSpec.getMode(i15);
            int size = View.MeasureSpec.getSize(i15);
            if (mode2 == 1073741824) {
                return (mode == Integer.MIN_VALUE || mode == 0) && i16 == size;
            }
            return false;
        }
    }

    public ConstraintLayout(@NonNull Context context) {
        super(context);
        this.mChildrenByIds = new SparseArray<>();
        this.mConstraintHelpers = new ArrayList<>(4);
        this.mLayoutWidget = new C77132f();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = Integer.MAX_VALUE;
        this.mMaxHeight = Integer.MAX_VALUE;
        this.mDirtyHierarchy = true;
        this.mOptimizationLevel = 257;
        this.mConstraintSet = null;
        this.mConstraintLayoutSpec = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap<>();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        this.mTempMapIdToWidget = new SparseArray<>();
        this.mMeasurer = new C3709c(this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        init(null, 0, 0);
    }

    private int getPaddingWidth() {
        int iMax = Math.max(0, getPaddingLeft()) + Math.max(0, getPaddingRight());
        int iMax2 = Math.max(0, getPaddingStart()) + Math.max(0, getPaddingEnd());
        return iMax2 > 0 ? iMax2 : iMax;
    }

    public static C3716e getSharedValues() {
        if (sSharedValues == null) {
            sSharedValues = new C3716e();
        }
        return sSharedValues;
    }

    private final C77131e getTargetWidget(int i14) {
        if (i14 == 0) {
            return this.mLayoutWidget;
        }
        View viewFindViewById = this.mChildrenByIds.get(i14);
        if (viewFindViewById == null && (viewFindViewById = findViewById(i14)) != null && viewFindViewById != this && viewFindViewById.getParent() == this) {
            onViewAdded(viewFindViewById);
        }
        if (viewFindViewById == this) {
            return this.mLayoutWidget;
        }
        if (viewFindViewById == null) {
            return null;
        }
        return ((C3708b) viewFindViewById.getLayoutParams()).f20746v0;
    }

    private void init(AttributeSet attributeSet, int i14, int i15) {
        this.mLayoutWidget.m241950D0(this);
        this.mLayoutWidget.m242083Y1(this.mMeasurer);
        this.mChildrenByIds.put(getId(), this);
        this.mConstraintSet = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C3711R.styleable.ConstraintLayout_Layout, i14, i15);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i16 = 0; i16 < indexCount; i16++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i16);
                if (index == C3711R.styleable.ConstraintLayout_Layout_android_minWidth) {
                    this.mMinWidth = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.mMinWidth);
                } else if (index == C3711R.styleable.ConstraintLayout_Layout_android_minHeight) {
                    this.mMinHeight = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.mMinHeight);
                } else if (index == C3711R.styleable.ConstraintLayout_Layout_android_maxWidth) {
                    this.mMaxWidth = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.mMaxWidth);
                } else if (index == C3711R.styleable.ConstraintLayout_Layout_android_maxHeight) {
                    this.mMaxHeight = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.mMaxHeight);
                } else if (index == C3711R.styleable.ConstraintLayout_Layout_layout_optimizationLevel) {
                    this.mOptimizationLevel = typedArrayObtainStyledAttributes.getInt(index, this.mOptimizationLevel);
                } else if (index == C3711R.styleable.ConstraintLayout_Layout_layoutDescription) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            parseLayoutDescription(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.mConstraintLayoutSpec = null;
                        }
                    }
                } else if (index == C3711R.styleable.ConstraintLayout_Layout_constraintSet) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    try {
                        C3714c c3714c = new C3714c();
                        this.mConstraintSet = c3714c;
                        c3714c.m16101y(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.mConstraintSet = null;
                    }
                    this.mConstraintSetId = resourceId2;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.mLayoutWidget.m242084Z1(this.mOptimizationLevel);
    }

    private void markHierarchyDirty() {
        this.mDirtyHierarchy = true;
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
    }

    private void setChildrenConstraints() throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        ConstraintLayout constraintLayout;
        boolean zIsInEditMode = isInEditMode();
        int childCount = getChildCount();
        for (int i14 = 0; i14 < childCount; i14++) {
            C77131e viewWidget = getViewWidget(getChildAt(i14));
            if (viewWidget != null) {
                viewWidget.mo242050v0();
            }
        }
        if (zIsInEditMode) {
            for (int i15 = 0; i15 < childCount; i15++) {
                View childAt = getChildAt(i15);
                try {
                    String resourceName = getResources().getResourceName(childAt.getId());
                    setDesignInformation(0, resourceName, Integer.valueOf(childAt.getId()));
                    int iIndexOf = resourceName.indexOf(47);
                    if (iIndexOf != -1) {
                        resourceName = resourceName.substring(iIndexOf + 1);
                    }
                    getTargetWidget(childAt.getId()).m241952E0(resourceName);
                } catch (Resources.NotFoundException unused) {
                }
            }
        }
        if (this.mConstraintSetId != -1) {
            for (int i16 = 0; i16 < childCount; i16++) {
                View childAt2 = getChildAt(i16);
                if (childAt2.getId() == this.mConstraintSetId && (childAt2 instanceof Constraints)) {
                    this.mConstraintSet = ((Constraints) childAt2).getConstraintSet();
                }
            }
        }
        C3714c c3714c = this.mConstraintSet;
        if (c3714c != null) {
            c3714c.m16087j(this, true);
        }
        this.mLayoutWidget.m242191w1();
        int size = this.mConstraintHelpers.size();
        if (size > 0) {
            for (int i17 = 0; i17 < size; i17++) {
                this.mConstraintHelpers.get(i17).m16032s(this);
            }
        }
        for (int i18 = 0; i18 < childCount; i18++) {
            View childAt3 = getChildAt(i18);
            if (childAt3 instanceof Placeholder) {
                ((Placeholder) childAt3).m16041b(this);
            }
        }
        this.mTempMapIdToWidget.clear();
        this.mTempMapIdToWidget.put(0, this.mLayoutWidget);
        this.mTempMapIdToWidget.put(getId(), this.mLayoutWidget);
        for (int i19 = 0; i19 < childCount; i19++) {
            View childAt4 = getChildAt(i19);
            this.mTempMapIdToWidget.put(childAt4.getId(), getViewWidget(childAt4));
        }
        int i24 = 0;
        while (i24 < childCount) {
            View childAt5 = this.getChildAt(i24);
            C77131e viewWidget2 = this.getViewWidget(childAt5);
            if (viewWidget2 == null) {
                constraintLayout = this;
            } else {
                C3708b c3708b = (C3708b) childAt5.getLayoutParams();
                this.mLayoutWidget.m242188b(viewWidget2);
                constraintLayout = this;
                constraintLayout.applyConstraintsFromLayoutParams(zIsInEditMode, childAt5, viewWidget2, c3708b, this.mTempMapIdToWidget);
            }
            i24++;
            this = constraintLayout;
        }
    }

    private void setWidgetBaseline(C77131e c77131e, C3708b c3708b, SparseArray<C77131e> sparseArray, int i14, C77130d.b bVar) {
        View view = this.mChildrenByIds.get(i14);
        C77131e c77131e2 = sparseArray.get(i14);
        if (c77131e2 == null || view == null || !(view.getLayoutParams() instanceof C3708b)) {
            return;
        }
        c3708b.f20716g0 = true;
        C77130d.b bVar2 = C77130d.b.BASELINE;
        if (bVar == bVar2) {
            C3708b c3708b2 = (C3708b) view.getLayoutParams();
            c3708b2.f20716g0 = true;
            c3708b2.f20746v0.m241968M0(true);
        }
        c77131e.mo242032o(bVar2).m241923b(c77131e2.mo242032o(bVar), c3708b.f20680D, c3708b.f20679C, true);
        c77131e.m241968M0(true);
        c77131e.mo242032o(C77130d.b.TOP).m241938q();
        c77131e.mo242032o(C77130d.b.BOTTOM).m241938q();
    }

    private boolean updateHierarchy() throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        int childCount = getChildCount();
        boolean z14 = false;
        int i14 = 0;
        while (true) {
            if (i14 >= childCount) {
                break;
            }
            if (getChildAt(i14).isLayoutRequested()) {
                z14 = true;
                break;
            }
            i14++;
        }
        if (z14) {
            setChildrenConstraints();
        }
        return z14;
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x017d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void applyConstraintsFromLayoutParams(boolean r15, android.view.View r16, p660v2.C77131e r17, androidx.constraintlayout.widget.ConstraintLayout.C3708b r18, android.util.SparseArray<p660v2.C77131e> r19) {
        /*
            Method dump skipped, instructions count: 597
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.applyConstraintsFromLayoutParams(boolean, android.view.View, v2.e, androidx.constraintlayout.widget.ConstraintLayout$b, android.util.SparseArray):void");
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C3708b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList<ConstraintHelper> arrayList = this.mConstraintHelpers;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i14 = 0; i14 < size; i14++) {
                this.mConstraintHelpers.get(i14).m16031r(this);
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            float width = getWidth();
            float height = getHeight();
            int childCount = getChildCount();
            for (int i15 = 0; i15 < childCount; i15++) {
                View childAt = getChildAt(i15);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] strArrSplit = ((String) tag).split(",");
                    if (strArrSplit.length == 4) {
                        int i16 = Integer.parseInt(strArrSplit[0]);
                        int i17 = Integer.parseInt(strArrSplit[1]);
                        int i18 = Integer.parseInt(strArrSplit[2]);
                        int i19 = (int) ((i16 / 1080.0f) * width);
                        int i24 = (int) ((i17 / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f14 = i19;
                        float f15 = i24;
                        float f16 = i19 + ((int) ((i18 / 1080.0f) * width));
                        canvas.drawLine(f14, f15, f16, f15, paint);
                        float f17 = i24 + ((int) ((Integer.parseInt(strArrSplit[3]) / 1920.0f) * height));
                        canvas.drawLine(f16, f15, f16, f17, paint);
                        canvas.drawLine(f16, f17, f14, f17, paint);
                        canvas.drawLine(f14, f17, f14, f15, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f14, f15, f16, f17, paint);
                        canvas.drawLine(f14, f17, f16, f15, paint);
                    }
                }
            }
        }
    }

    public void fillMetrics(C59328e c59328e) {
        this.mLayoutWidget.m242070K1(c59328e);
    }

    @Override // android.view.View
    public void forceLayout() {
        markHierarchyDirty();
        super.forceLayout();
    }

    public Object getDesignInformation(int i14, Object obj) {
        if (i14 != 0 || !(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        HashMap<String, Integer> map = this.mDesignIds;
        if (map == null || !map.containsKey(str)) {
            return null;
        }
        return this.mDesignIds.get(str);
    }

    public int getMaxHeight() {
        return this.mMaxHeight;
    }

    public int getMaxWidth() {
        return this.mMaxWidth;
    }

    public int getMinHeight() {
        return this.mMinHeight;
    }

    public int getMinWidth() {
        return this.mMinWidth;
    }

    public int getOptimizationLevel() {
        return this.mLayoutWidget.m242072M1();
    }

    public String getSceneString() {
        int id4;
        StringBuilder sb4 = new StringBuilder();
        if (this.mLayoutWidget.f313349o == null) {
            int id5 = getId();
            if (id5 != -1) {
                this.mLayoutWidget.f313349o = getContext().getResources().getResourceEntryName(id5);
            } else {
                this.mLayoutWidget.f313349o = LocalState.JSON_PROPERTY_PARENT;
            }
        }
        if (this.mLayoutWidget.m242045t() == null) {
            C77132f c77132f = this.mLayoutWidget;
            c77132f.m241952E0(c77132f.f313349o);
            Log.v(TAG, " setDebugName " + this.mLayoutWidget.m242045t());
        }
        Iterator<C77131e> it = this.mLayoutWidget.m242189t1().iterator();
        while (it.hasNext()) {
            C77131e next = it.next();
            View view = (View) next.m242042s();
            if (view != null) {
                if (next.f313349o == null && (id4 = view.getId()) != -1) {
                    next.f313349o = getContext().getResources().getResourceEntryName(id4);
                }
                if (next.m242045t() == null) {
                    next.m241952E0(next.f313349o);
                    Log.v(TAG, " setDebugName " + next.m242045t());
                }
            }
        }
        this.mLayoutWidget.mo241973P(sb4);
        return sb4.toString();
    }

    public View getViewById(int i14) {
        return this.mChildrenByIds.get(i14);
    }

    public final C77131e getViewWidget(View view) {
        if (view == this) {
            return this.mLayoutWidget;
        }
        if (view == null) {
            return null;
        }
        if (view.getLayoutParams() instanceof C3708b) {
            return ((C3708b) view.getLayoutParams()).f20746v0;
        }
        view.setLayoutParams(generateLayoutParams(view.getLayoutParams()));
        if (view.getLayoutParams() instanceof C3708b) {
            return ((C3708b) view.getLayoutParams()).f20746v0;
        }
        return null;
    }

    public boolean isRtl() {
        return (getContext().getApplicationInfo().flags & 4194304) != 0 && 1 == getLayoutDirection();
    }

    public void loadLayoutDescription(int i14) {
        if (i14 == 0) {
            this.mConstraintLayoutSpec = null;
            return;
        }
        try {
            this.mConstraintLayoutSpec = new C3713b(getContext(), this, i14);
        } catch (Resources.NotFoundException unused) {
            this.mConstraintLayoutSpec = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z14, int i14, int i15, int i16, int i17) {
        View content;
        int childCount = getChildCount();
        boolean zIsInEditMode = isInEditMode();
        for (int i18 = 0; i18 < childCount; i18++) {
            View childAt = getChildAt(i18);
            C3708b c3708b = (C3708b) childAt.getLayoutParams();
            C77131e c77131e = c3708b.f20746v0;
            if ((childAt.getVisibility() != 8 || c3708b.f20718h0 || c3708b.f20720i0 || c3708b.f20724k0 || zIsInEditMode) && !c3708b.f20722j0) {
                int iM241993Z = c77131e.m241993Z();
                int iM241995a0 = c77131e.m241995a0();
                int iM241991Y = c77131e.m241991Y() + iM241993Z;
                int iM242053x = c77131e.m242053x() + iM241995a0;
                childAt.layout(iM241993Z, iM241995a0, iM241991Y, iM242053x);
                if ((childAt instanceof Placeholder) && (content = ((Placeholder) childAt).getContent()) != null) {
                    content.setVisibility(0);
                    content.layout(iM241993Z, iM241995a0, iM241991Y, iM242053x);
                }
            }
        }
        int size = this.mConstraintHelpers.size();
        if (size > 0) {
            for (int i19 = 0; i19 < size; i19++) {
                this.mConstraintHelpers.get(i19).mo16029p(this);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i14, int i15) {
        if (this.mOnMeasureWidthMeasureSpec == i14) {
            int i16 = this.mOnMeasureHeightMeasureSpec;
        }
        if (!this.mDirtyHierarchy) {
            int childCount = getChildCount();
            int i17 = 0;
            while (true) {
                if (i17 >= childCount) {
                    break;
                }
                if (getChildAt(i17).isLayoutRequested()) {
                    this.mDirtyHierarchy = true;
                    break;
                }
                i17++;
            }
        }
        this.mOnMeasureWidthMeasureSpec = i14;
        this.mOnMeasureHeightMeasureSpec = i15;
        this.mLayoutWidget.m242086b2(isRtl());
        if (this.mDirtyHierarchy) {
            this.mDirtyHierarchy = false;
            if (updateHierarchy()) {
                this.mLayoutWidget.m242088d2();
            }
        }
        resolveSystem(this.mLayoutWidget, this.mOptimizationLevel, i14, i15);
        resolveMeasuredDimension(i14, i15, this.mLayoutWidget.m241991Y(), this.mLayoutWidget.m242053x(), this.mLayoutWidget.m242079T1(), this.mLayoutWidget.m242077R1());
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        C77131e viewWidget = getViewWidget(view);
        if ((view instanceof Guideline) && !(viewWidget instanceof C77134h)) {
            C3708b c3708b = (C3708b) view.getLayoutParams();
            C77134h c77134h = new C77134h();
            c3708b.f20746v0 = c77134h;
            c3708b.f20718h0 = true;
            c77134h.m242152C1(c3708b.f20702Z);
        }
        if (view instanceof ConstraintHelper) {
            ConstraintHelper constraintHelper = (ConstraintHelper) view;
            constraintHelper.m16033t();
            ((C3708b) view.getLayoutParams()).f20720i0 = true;
            if (!this.mConstraintHelpers.contains(constraintHelper)) {
                this.mConstraintHelpers.add(constraintHelper);
            }
        }
        this.mChildrenByIds.put(view.getId(), view);
        this.mDirtyHierarchy = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.mChildrenByIds.remove(view.getId());
        this.mLayoutWidget.m242190v1(getViewWidget(view));
        this.mConstraintHelpers.remove(view);
        this.mDirtyHierarchy = true;
    }

    public void parseLayoutDescription(int i14) {
        this.mConstraintLayoutSpec = new C3713b(getContext(), this, i14);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        markHierarchyDirty();
        super.requestLayout();
    }

    public void resolveMeasuredDimension(int i14, int i15, int i16, int i17, boolean z14, boolean z15) {
        C3709c c3709c = this.mMeasurer;
        int i18 = c3709c.f20757e;
        int iResolveSizeAndState = View.resolveSizeAndState(i16 + c3709c.f20756d, i14, 0);
        int iResolveSizeAndState2 = View.resolveSizeAndState(i17 + i18, i15, 0) & 16777215;
        int iMin = Math.min(this.mMaxWidth, iResolveSizeAndState & 16777215);
        int iMin2 = Math.min(this.mMaxHeight, iResolveSizeAndState2);
        if (z14) {
            iMin |= Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE;
        }
        if (z15) {
            iMin2 |= Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE;
        }
        setMeasuredDimension(iMin, iMin2);
        this.mLastMeasureWidth = iMin;
        this.mLastMeasureHeight = iMin2;
    }

    public void resolveSystem(C77132f c77132f, int i14, int i15, int i16) {
        int i17;
        int mode = View.MeasureSpec.getMode(i15);
        int size = View.MeasureSpec.getSize(i15);
        int mode2 = View.MeasureSpec.getMode(i16);
        int size2 = View.MeasureSpec.getSize(i16);
        int iMax = Math.max(0, getPaddingTop());
        int iMax2 = Math.max(0, getPaddingBottom());
        int i18 = iMax + iMax2;
        int paddingWidth = getPaddingWidth();
        this.mMeasurer.m16036c(i15, i16, iMax, iMax2, paddingWidth, i18);
        int iMax3 = Math.max(0, getPaddingStart());
        int iMax4 = Math.max(0, getPaddingEnd());
        if (iMax3 > 0 || iMax4 > 0) {
            if (isRtl()) {
                i17 = iMax4;
            }
            int i19 = size - paddingWidth;
            int i24 = size2 - i18;
            setSelfDimensionBehaviour(c77132f, mode, i19, mode2, i24);
            c77132f.m242080U1(i14, mode, i19, mode2, i24, this.mLastMeasureWidth, this.mLastMeasureHeight, i17, iMax);
        }
        iMax3 = Math.max(0, getPaddingLeft());
        i17 = iMax3;
        int i192 = size - paddingWidth;
        int i242 = size2 - i18;
        setSelfDimensionBehaviour(c77132f, mode, i192, mode2, i242);
        c77132f.m242080U1(i14, mode, i192, mode2, i242, this.mLastMeasureWidth, this.mLastMeasureHeight, i17, iMax);
    }

    public void setConstraintSet(C3714c c3714c) {
        this.mConstraintSet = c3714c;
    }

    public void setDesignInformation(int i14, Object obj, Object obj2) {
        if (i14 == 0 && (obj instanceof String) && (obj2 instanceof Integer)) {
            if (this.mDesignIds == null) {
                this.mDesignIds = new HashMap<>();
            }
            String strSubstring = (String) obj;
            int iIndexOf = strSubstring.indexOf(AgentHeaderCreator.AGENT_DIVIDER);
            if (iIndexOf != -1) {
                strSubstring = strSubstring.substring(iIndexOf + 1);
            }
            Integer num = (Integer) obj2;
            num.intValue();
            this.mDesignIds.put(strSubstring, num);
        }
    }

    @Override // android.view.View
    public void setId(int i14) {
        this.mChildrenByIds.remove(getId());
        super.setId(i14);
        this.mChildrenByIds.put(getId(), this);
    }

    public void setMaxHeight(int i14) {
        if (i14 == this.mMaxHeight) {
            return;
        }
        this.mMaxHeight = i14;
        requestLayout();
    }

    public void setMaxWidth(int i14) {
        if (i14 == this.mMaxWidth) {
            return;
        }
        this.mMaxWidth = i14;
        requestLayout();
    }

    public void setMinHeight(int i14) {
        if (i14 == this.mMinHeight) {
            return;
        }
        this.mMinHeight = i14;
        requestLayout();
    }

    public void setMinWidth(int i14) {
        if (i14 == this.mMinWidth) {
            return;
        }
        this.mMinWidth = i14;
        requestLayout();
    }

    public void setOnConstraintsChanged(AbstractC3715d abstractC3715d) {
        C3713b c3713b = this.mConstraintLayoutSpec;
        if (c3713b != null) {
            c3713b.m16055c(abstractC3715d);
        }
    }

    public void setOptimizationLevel(int i14) {
        this.mOptimizationLevel = i14;
        this.mLayoutWidget.m242084Z1(i14);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003e A[PHI: r2
  0x003e: PHI (r2v4 v2.e$b) = (r2v3 v2.e$b), (r2v0 v2.e$b) binds: [B:21:0x004a, B:17:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setSelfDimensionBehaviour(p660v2.C77132f r8, int r9, int r10, int r11, int r12) {
        /*
            r7 = this;
            androidx.constraintlayout.widget.ConstraintLayout$c r0 = r7.mMeasurer
            int r1 = r0.f20757e
            int r0 = r0.f20756d
            v2.e$b r2 = p660v2.C77131e.b.FIXED
            int r3 = r7.getChildCount()
            r4 = 1073741824(0x40000000, float:2.0)
            r5 = 0
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r9 == r6) goto L2e
            if (r9 == 0) goto L23
            if (r9 == r4) goto L1a
            r9 = r2
        L18:
            r10 = r5
            goto L38
        L1a:
            int r9 = r7.mMaxWidth
            int r9 = r9 - r0
            int r10 = java.lang.Math.min(r9, r10)
            r9 = r2
            goto L38
        L23:
            v2.e$b r9 = p660v2.C77131e.b.WRAP_CONTENT
            if (r3 != 0) goto L18
            int r10 = r7.mMinWidth
            int r10 = java.lang.Math.max(r5, r10)
            goto L38
        L2e:
            v2.e$b r9 = p660v2.C77131e.b.WRAP_CONTENT
            if (r3 != 0) goto L38
            int r10 = r7.mMinWidth
            int r10 = java.lang.Math.max(r5, r10)
        L38:
            if (r11 == r6) goto L53
            if (r11 == 0) goto L48
            if (r11 == r4) goto L40
        L3e:
            r12 = r5
            goto L5d
        L40:
            int r11 = r7.mMaxHeight
            int r11 = r11 - r1
            int r12 = java.lang.Math.min(r11, r12)
            goto L5d
        L48:
            v2.e$b r2 = p660v2.C77131e.b.WRAP_CONTENT
            if (r3 != 0) goto L3e
            int r11 = r7.mMinHeight
            int r12 = java.lang.Math.max(r5, r11)
            goto L5d
        L53:
            v2.e$b r2 = p660v2.C77131e.b.WRAP_CONTENT
            if (r3 != 0) goto L5d
            int r11 = r7.mMinHeight
            int r12 = java.lang.Math.max(r5, r11)
        L5d:
            int r11 = r8.m241991Y()
            if (r10 != r11) goto L69
            int r11 = r8.m242053x()
            if (r12 == r11) goto L6c
        L69:
            r8.m242076Q1()
        L6c:
            r8.m242034o1(r5)
            r8.m242036p1(r5)
            int r11 = r7.mMaxWidth
            int r11 = r11 - r0
            r8.m241994Z0(r11)
            int r11 = r7.mMaxHeight
            int r11 = r11 - r1
            r8.m241992Y0(r11)
            r8.m242000c1(r5)
            r8.m241998b1(r5)
            r8.m241978R0(r9)
            r8.m242028m1(r10)
            r8.m242016i1(r2)
            r8.m241970N0(r12)
            int r9 = r7.mMinWidth
            int r9 = r9 - r0
            r8.m242000c1(r9)
            int r7 = r7.mMinHeight
            int r7 = r7 - r1
            r8.m241998b1(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.setSelfDimensionBehaviour(v2.f, int, int, int, int):void");
    }

    public void setState(int i14, int i15, int i16) {
        C3713b c3713b = this.mConstraintLayoutSpec;
        if (c3713b != null) {
            c3713b.m16056d(i14, i15, i16);
        }
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public C3708b generateDefaultLayoutParams() {
        return new C3708b(-2, -2);
    }

    @Override // android.view.ViewGroup
    public C3708b generateLayoutParams(AttributeSet attributeSet) {
        return new C3708b(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C3708b(layoutParams);
    }

    public ConstraintLayout(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mChildrenByIds = new SparseArray<>();
        this.mConstraintHelpers = new ArrayList<>(4);
        this.mLayoutWidget = new C77132f();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = Integer.MAX_VALUE;
        this.mMaxHeight = Integer.MAX_VALUE;
        this.mDirtyHierarchy = true;
        this.mOptimizationLevel = 257;
        this.mConstraintSet = null;
        this.mConstraintLayoutSpec = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap<>();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        this.mTempMapIdToWidget = new SparseArray<>();
        this.mMeasurer = new C3709c(this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        init(attributeSet, 0, 0);
    }

    public ConstraintLayout(@NonNull Context context, AttributeSet attributeSet, int i14) {
        super(context, attributeSet, i14);
        this.mChildrenByIds = new SparseArray<>();
        this.mConstraintHelpers = new ArrayList<>(4);
        this.mLayoutWidget = new C77132f();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = Integer.MAX_VALUE;
        this.mMaxHeight = Integer.MAX_VALUE;
        this.mDirtyHierarchy = true;
        this.mOptimizationLevel = 257;
        this.mConstraintSet = null;
        this.mConstraintLayoutSpec = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap<>();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        this.mTempMapIdToWidget = new SparseArray<>();
        this.mMeasurer = new C3709c(this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        init(attributeSet, i14, 0);
    }

    @TargetApi(21)
    public ConstraintLayout(@NonNull Context context, AttributeSet attributeSet, int i14, int i15) {
        super(context, attributeSet, i14, i15);
        this.mChildrenByIds = new SparseArray<>();
        this.mConstraintHelpers = new ArrayList<>(4);
        this.mLayoutWidget = new C77132f();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = Integer.MAX_VALUE;
        this.mMaxHeight = Integer.MAX_VALUE;
        this.mDirtyHierarchy = true;
        this.mOptimizationLevel = 257;
        this.mConstraintSet = null;
        this.mConstraintLayoutSpec = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap<>();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        this.mTempMapIdToWidget = new SparseArray<>();
        this.mMeasurer = new C3709c(this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        init(attributeSet, i14, i15);
    }

    /* renamed from: androidx.constraintlayout.widget.ConstraintLayout$b */
    public static class C3708b extends ViewGroup.MarginLayoutParams {

        /* renamed from: A */
        public int f20677A;

        /* renamed from: B */
        public int f20678B;

        /* renamed from: C */
        public int f20679C;

        /* renamed from: D */
        public int f20680D;

        /* renamed from: E */
        public boolean f20681E;

        /* renamed from: F */
        public boolean f20682F;

        /* renamed from: G */
        public float f20683G;

        /* renamed from: H */
        public float f20684H;

        /* renamed from: I */
        public String f20685I;

        /* renamed from: J */
        public float f20686J;

        /* renamed from: K */
        public int f20687K;

        /* renamed from: L */
        public float f20688L;

        /* renamed from: M */
        public float f20689M;

        /* renamed from: N */
        public int f20690N;

        /* renamed from: O */
        public int f20691O;

        /* renamed from: P */
        public int f20692P;

        /* renamed from: Q */
        public int f20693Q;

        /* renamed from: R */
        public int f20694R;

        /* renamed from: S */
        public int f20695S;

        /* renamed from: T */
        public int f20696T;

        /* renamed from: U */
        public int f20697U;

        /* renamed from: V */
        public float f20698V;

        /* renamed from: W */
        public float f20699W;

        /* renamed from: X */
        public int f20700X;

        /* renamed from: Y */
        public int f20701Y;

        /* renamed from: Z */
        public int f20702Z;

        /* renamed from: a */
        public int f20703a;

        /* renamed from: a0 */
        public boolean f20704a0;

        /* renamed from: b */
        public int f20705b;

        /* renamed from: b0 */
        public boolean f20706b0;

        /* renamed from: c */
        public float f20707c;

        /* renamed from: c0 */
        public String f20708c0;

        /* renamed from: d */
        public boolean f20709d;

        /* renamed from: d0 */
        public int f20710d0;

        /* renamed from: e */
        public int f20711e;

        /* renamed from: e0 */
        public boolean f20712e0;

        /* renamed from: f */
        public int f20713f;

        /* renamed from: f0 */
        public boolean f20714f0;

        /* renamed from: g */
        public int f20715g;

        /* renamed from: g0 */
        public boolean f20716g0;

        /* renamed from: h */
        public int f20717h;

        /* renamed from: h0 */
        public boolean f20718h0;

        /* renamed from: i */
        public int f20719i;

        /* renamed from: i0 */
        public boolean f20720i0;

        /* renamed from: j */
        public int f20721j;

        /* renamed from: j0 */
        public boolean f20722j0;

        /* renamed from: k */
        public int f20723k;

        /* renamed from: k0 */
        public boolean f20724k0;

        /* renamed from: l */
        public int f20725l;

        /* renamed from: l0 */
        public int f20726l0;

        /* renamed from: m */
        public int f20727m;

        /* renamed from: m0 */
        public int f20728m0;

        /* renamed from: n */
        public int f20729n;

        /* renamed from: n0 */
        public int f20730n0;

        /* renamed from: o */
        public int f20731o;

        /* renamed from: o0 */
        public int f20732o0;

        /* renamed from: p */
        public int f20733p;

        /* renamed from: p0 */
        public int f20734p0;

        /* renamed from: q */
        public int f20735q;

        /* renamed from: q0 */
        public int f20736q0;

        /* renamed from: r */
        public float f20737r;

        /* renamed from: r0 */
        public float f20738r0;

        /* renamed from: s */
        public int f20739s;

        /* renamed from: s0 */
        public int f20740s0;

        /* renamed from: t */
        public int f20741t;

        /* renamed from: t0 */
        public int f20742t0;

        /* renamed from: u */
        public int f20743u;

        /* renamed from: u0 */
        public float f20744u0;

        /* renamed from: v */
        public int f20745v;

        /* renamed from: v0 */
        public C77131e f20746v0;

        /* renamed from: w */
        public int f20747w;

        /* renamed from: w0 */
        public boolean f20748w0;

        /* renamed from: x */
        public int f20749x;

        /* renamed from: y */
        public int f20750y;

        /* renamed from: z */
        public int f20751z;

        /* renamed from: androidx.constraintlayout.widget.ConstraintLayout$b$a */
        public static class a {

            /* renamed from: a */
            public static final SparseIntArray f20752a;

            static {
                SparseIntArray sparseIntArray = new SparseIntArray();
                f20752a = sparseIntArray;
                sparseIntArray.append(C3711R.styleable.ConstraintLayout_Layout_layout_constraintWidth, 64);
                sparseIntArray.append(C3711R.styleable.ConstraintLayout_Layout_layout_constraintHeight, 65);
                sparseIntArray.append(C3711R.styleable.ConstraintLayout_Layout_layout_constraintLeft_toLeftOf, 8);
                sparseIntArray.append(C3711R.styleable.ConstraintLayout_Layout_layout_constraintLeft_toRightOf, 9);
                sparseIntArray.append(C3711R.styleable.ConstraintLayout_Layout_layout_constraintRight_toLeftOf, 10);
                sparseIntArray.append(C3711R.styleable.ConstraintLayout_Layout_layout_constraintRight_toRightOf, 11);
                sparseIntArray.append(C3711R.styleable.ConstraintLayout_Layout_layout_constraintTop_toTopOf, 12);
                sparseIntArray.append(C3711R.styleable.ConstraintLayout_Layout_layout_constraintTop_toBottomOf, 13);
                sparseIntArray.append(C3711R.styleable.ConstraintLayout_Layout_layout_constraintBottom_toTopOf, 14);
                sparseIntArray.append(C3711R.styleable.ConstraintLayout_Layout_layout_constraintBottom_toBottomOf, 15);
                sparseIntArray.append(C3711R.styleable.ConstraintLayout_Layout_layout_constraintBaseline_toBaselineOf, 16);
                sparseIntArray.append(C3711R.styleable.ConstraintLayout_Layout_layout_constraintBaseline_toTopOf, 52);
                sparseIntArray.append(C3711R.styleable.ConstraintLayout_Layout_layout_constraintBaseline_toBottomOf, 53);
                sparseIntArray.append(C3711R.styleable.ConstraintLayout_Layout_layout_constraintCircle, 2);
                sparseIntArray.append(C3711R.styleable.ConstraintLayout_Layout_layout_constraintCircleRadius, 3);
                sparseIntArray.append(C3711R.styleable.ConstraintLayout_Layout_layout_constraintCircleAngle, 4);
                sparseIntArray.append(C3711R.styleable.ConstraintLayout_Layout_layout_editor_absoluteX, 49);
                sparseIntArray.append(C3711R.styleable.ConstraintLayout_Layout_layout_editor_absoluteY, 50);
                sparseIntArray.append(C3711R.styleable.ConstraintLayout_Layout_layout_constraintGuide_begin, 5);
                sparseIntArray.append(C3711R.styleable.ConstraintLayout_Layout_layout_constraintGuide_end, 6);
                sparseIntArray.append(C3711R.styleable.ConstraintLayout_Layout_layout_constraintGuide_percent, 7);
                sparseIntArray.append(C3711R.styleable.ConstraintLayout_Layout_guidelineUseRtl, 67);
                sparseIntArray.append(C3711R.styleable.ConstraintLayout_Layout_android_orientation, 1);
                sparseIntArray.append(C3711R.styleable.ConstraintLayout_Layout_layout_constraintStart_toEndOf, 17);
                sparseIntArray.append(C3711R.styleable.ConstraintLayout_Layout_layout_constraintStart_toStartOf, 18);
                sparseIntArray.append(C3711R.styleable.ConstraintLayout_Layout_layout_constraintEnd_toStartOf, 19);
                sparseIntArray.append(C3711R.styleable.ConstraintLayout_Layout_layout_constraintEnd_toEndOf, 20);
                sparseIntArray.append(C3711R.styleable.ConstraintLayout_Layout_layout_goneMarginLeft, 21);
                sparseIntArray.append(C3711R.styleable.ConstraintLayout_Layout_layout_goneMarginTop, 22);
                sparseIntArray.append(C3711R.styleable.ConstraintLayout_Layout_layout_goneMarginRight, 23);
                sparseIntArray.append(C3711R.styleable.ConstraintLayout_Layout_layout_goneMarginBottom, 24);
                sparseIntArray.append(C3711R.styleable.ConstraintLayout_Layout_layout_goneMarginStart, 25);
                sparseIntArray.append(C3711R.styleable.ConstraintLayout_Layout_layout_goneMarginEnd, 26);
                sparseIntArray.append(C3711R.styleable.ConstraintLayout_Layout_layout_goneMarginBaseline, 55);
                sparseIntArray.append(C3711R.styleable.ConstraintLayout_Layout_layout_marginBaseline, 54);
                sparseIntArray.append(C3711R.styleable.ConstraintLayout_Layout_layout_constraintHorizontal_bias, 29);
                sparseIntArray.append(C3711R.styleable.ConstraintLayout_Layout_layout_constraintVertical_bias, 30);
                sparseIntArray.append(C3711R.styleable.ConstraintLayout_Layout_layout_constraintDimensionRatio, 44);
                sparseIntArray.append(C3711R.styleable.ConstraintLayout_Layout_layout_constraintHorizontal_weight, 45);
                sparseIntArray.append(C3711R.styleable.ConstraintLayout_Layout_layout_constraintVertical_weight, 46);
                sparseIntArray.append(C3711R.styleable.ConstraintLayout_Layout_layout_constraintHorizontal_chainStyle, 47);
                sparseIntArray.append(C3711R.styleable.ConstraintLayout_Layout_layout_constraintVertical_chainStyle, 48);
                sparseIntArray.append(C3711R.styleable.ConstraintLayout_Layout_layout_constrainedWidth, 27);
                sparseIntArray.append(C3711R.styleable.ConstraintLayout_Layout_layout_constrainedHeight, 28);
                sparseIntArray.append(C3711R.styleable.ConstraintLayout_Layout_layout_constraintWidth_default, 31);
                sparseIntArray.append(C3711R.styleable.ConstraintLayout_Layout_layout_constraintHeight_default, 32);
                sparseIntArray.append(C3711R.styleable.ConstraintLayout_Layout_layout_constraintWidth_min, 33);
                sparseIntArray.append(C3711R.styleable.ConstraintLayout_Layout_layout_constraintWidth_max, 34);
                sparseIntArray.append(C3711R.styleable.ConstraintLayout_Layout_layout_constraintWidth_percent, 35);
                sparseIntArray.append(C3711R.styleable.ConstraintLayout_Layout_layout_constraintHeight_min, 36);
                sparseIntArray.append(C3711R.styleable.ConstraintLayout_Layout_layout_constraintHeight_max, 37);
                sparseIntArray.append(C3711R.styleable.ConstraintLayout_Layout_layout_constraintHeight_percent, 38);
                sparseIntArray.append(C3711R.styleable.ConstraintLayout_Layout_layout_constraintLeft_creator, 39);
                sparseIntArray.append(C3711R.styleable.ConstraintLayout_Layout_layout_constraintTop_creator, 40);
                sparseIntArray.append(C3711R.styleable.ConstraintLayout_Layout_layout_constraintRight_creator, 41);
                sparseIntArray.append(C3711R.styleable.ConstraintLayout_Layout_layout_constraintBottom_creator, 42);
                sparseIntArray.append(C3711R.styleable.ConstraintLayout_Layout_layout_constraintBaseline_creator, 43);
                sparseIntArray.append(C3711R.styleable.ConstraintLayout_Layout_layout_constraintTag, 51);
                sparseIntArray.append(C3711R.styleable.ConstraintLayout_Layout_layout_wrapBehaviorInParent, 66);
            }
        }

        public C3708b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f20703a = -1;
            this.f20705b = -1;
            this.f20707c = -1.0f;
            this.f20709d = true;
            this.f20711e = -1;
            this.f20713f = -1;
            this.f20715g = -1;
            this.f20717h = -1;
            this.f20719i = -1;
            this.f20721j = -1;
            this.f20723k = -1;
            this.f20725l = -1;
            this.f20727m = -1;
            this.f20729n = -1;
            this.f20731o = -1;
            this.f20733p = -1;
            this.f20735q = 0;
            this.f20737r = 0.0f;
            this.f20739s = -1;
            this.f20741t = -1;
            this.f20743u = -1;
            this.f20745v = -1;
            this.f20747w = Integer.MIN_VALUE;
            this.f20749x = Integer.MIN_VALUE;
            this.f20750y = Integer.MIN_VALUE;
            this.f20751z = Integer.MIN_VALUE;
            this.f20677A = Integer.MIN_VALUE;
            this.f20678B = Integer.MIN_VALUE;
            this.f20679C = Integer.MIN_VALUE;
            this.f20680D = 0;
            this.f20681E = true;
            this.f20682F = true;
            this.f20683G = 0.5f;
            this.f20684H = 0.5f;
            this.f20685I = null;
            this.f20686J = 0.0f;
            this.f20687K = 1;
            this.f20688L = -1.0f;
            this.f20689M = -1.0f;
            this.f20690N = 0;
            this.f20691O = 0;
            this.f20692P = 0;
            this.f20693Q = 0;
            this.f20694R = 0;
            this.f20695S = 0;
            this.f20696T = 0;
            this.f20697U = 0;
            this.f20698V = 1.0f;
            this.f20699W = 1.0f;
            this.f20700X = -1;
            this.f20701Y = -1;
            this.f20702Z = -1;
            this.f20704a0 = false;
            this.f20706b0 = false;
            this.f20708c0 = null;
            this.f20710d0 = 0;
            this.f20712e0 = true;
            this.f20714f0 = true;
            this.f20716g0 = false;
            this.f20718h0 = false;
            this.f20720i0 = false;
            this.f20722j0 = false;
            this.f20724k0 = false;
            this.f20726l0 = -1;
            this.f20728m0 = -1;
            this.f20730n0 = -1;
            this.f20732o0 = -1;
            this.f20734p0 = Integer.MIN_VALUE;
            this.f20736q0 = Integer.MIN_VALUE;
            this.f20738r0 = 0.5f;
            this.f20746v0 = new C77131e();
            this.f20748w0 = false;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3711R.styleable.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i14 = 0; i14 < indexCount; i14++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i14);
                int i15 = a.f20752a.get(index);
                switch (i15) {
                    case 1:
                        this.f20702Z = typedArrayObtainStyledAttributes.getInt(index, this.f20702Z);
                        break;
                    case 2:
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f20733p);
                        this.f20733p = resourceId;
                        if (resourceId == -1) {
                            this.f20733p = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        this.f20735q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f20735q);
                        break;
                    case 4:
                        float f14 = typedArrayObtainStyledAttributes.getFloat(index, this.f20737r) % 360.0f;
                        this.f20737r = f14;
                        if (f14 < 0.0f) {
                            this.f20737r = (360.0f - f14) % 360.0f;
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        this.f20703a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f20703a);
                        break;
                    case 6:
                        this.f20705b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f20705b);
                        break;
                    case 7:
                        this.f20707c = typedArrayObtainStyledAttributes.getFloat(index, this.f20707c);
                        break;
                    case 8:
                        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, this.f20711e);
                        this.f20711e = resourceId2;
                        if (resourceId2 == -1) {
                            this.f20711e = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 9:
                        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, this.f20713f);
                        this.f20713f = resourceId3;
                        if (resourceId3 == -1) {
                            this.f20713f = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, this.f20715g);
                        this.f20715g = resourceId4;
                        if (resourceId4 == -1) {
                            this.f20715g = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, this.f20717h);
                        this.f20717h = resourceId5;
                        if (resourceId5 == -1) {
                            this.f20717h = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index, this.f20719i);
                        this.f20719i = resourceId6;
                        if (resourceId6 == -1) {
                            this.f20719i = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index, this.f20721j);
                        this.f20721j = resourceId7;
                        if (resourceId7 == -1) {
                            this.f20721j = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index, this.f20723k);
                        this.f20723k = resourceId8;
                        if (resourceId8 == -1) {
                            this.f20723k = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index, this.f20725l);
                        this.f20725l = resourceId9;
                        if (resourceId9 == -1) {
                            this.f20725l = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index, this.f20727m);
                        this.f20727m = resourceId10;
                        if (resourceId10 == -1) {
                            this.f20727m = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index, this.f20739s);
                        this.f20739s = resourceId11;
                        if (resourceId11 == -1) {
                            this.f20739s = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index, this.f20741t);
                        this.f20741t = resourceId12;
                        if (resourceId12 == -1) {
                            this.f20741t = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 19:
                        int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index, this.f20743u);
                        this.f20743u = resourceId13;
                        if (resourceId13 == -1) {
                            this.f20743u = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 20:
                        int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index, this.f20745v);
                        this.f20745v = resourceId14;
                        if (resourceId14 == -1) {
                            this.f20745v = typedArrayObtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 21:
                        this.f20747w = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f20747w);
                        break;
                    case 22:
                        this.f20749x = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f20749x);
                        break;
                    case ConnectionResult.API_DISABLED /* 23 */:
                        this.f20750y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f20750y);
                        break;
                    case 24:
                        this.f20751z = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f20751z);
                        break;
                    case 25:
                        this.f20677A = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f20677A);
                        break;
                    case PinConfig.BITMAP_WIDTH_DP /* 26 */:
                        this.f20678B = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f20678B);
                        break;
                    case 27:
                        this.f20704a0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f20704a0);
                        break;
                    case Constants.MAX_NUMBER_OF_DAYS_SELECTED /* 28 */:
                        this.f20706b0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f20706b0);
                        break;
                    case 29:
                        this.f20683G = typedArrayObtainStyledAttributes.getFloat(index, this.f20683G);
                        break;
                    case 30:
                        this.f20684H = typedArrayObtainStyledAttributes.getFloat(index, this.f20684H);
                        break;
                    case 31:
                        int i16 = typedArrayObtainStyledAttributes.getInt(index, 0);
                        this.f20692P = i16;
                        if (i16 == 1) {
                            Log.e(ConstraintLayout.TAG, "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                            break;
                        } else {
                            break;
                        }
                    case 32:
                        int i17 = typedArrayObtainStyledAttributes.getInt(index, 0);
                        this.f20693Q = i17;
                        if (i17 == 1) {
                            Log.e(ConstraintLayout.TAG, "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                            break;
                        } else {
                            break;
                        }
                    case WebViewConstants.MINIMUM_LOADER_VALUE_TO_SHOW_CHECKOUT /* 33 */:
                        try {
                            this.f20694R = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f20694R);
                            break;
                        } catch (Exception unused) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f20694R) == -2) {
                                this.f20694R = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case Presenter.FLAG_SKIP_ANIMATION_TIME /* 34 */:
                        try {
                            this.f20696T = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f20696T);
                            break;
                        } catch (Exception unused2) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f20696T) == -2) {
                                this.f20696T = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case PendingPointsDialogFragment.HOTEL_DAYS /* 35 */:
                        this.f20698V = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.f20698V));
                        this.f20692P = 2;
                        break;
                    case 36:
                        try {
                            this.f20695S = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f20695S);
                            break;
                        } catch (Exception unused3) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f20695S) == -2) {
                                this.f20695S = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case PinConfig.BITMAP_LENGTH_DP /* 37 */:
                        try {
                            this.f20697U = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f20697U);
                            break;
                        } catch (Exception unused4) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f20697U) == -2) {
                                this.f20697U = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 38:
                        this.f20699W = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.f20699W));
                        this.f20693Q = 2;
                        break;
                    default:
                        switch (i15) {
                            case 44:
                                C3714c.m16063D(this, typedArrayObtainStyledAttributes.getString(index));
                                break;
                            case PendingPointsDialogFragment.CRUISE_DAYS /* 45 */:
                                this.f20688L = typedArrayObtainStyledAttributes.getFloat(index, this.f20688L);
                                break;
                            case 46:
                                this.f20689M = typedArrayObtainStyledAttributes.getFloat(index, this.f20689M);
                                break;
                            case 47:
                                this.f20690N = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 48:
                                this.f20691O = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 49:
                                this.f20700X = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f20700X);
                                break;
                            case 50:
                                this.f20701Y = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f20701Y);
                                break;
                            case 51:
                                this.f20708c0 = typedArrayObtainStyledAttributes.getString(index);
                                break;
                            case 52:
                                int resourceId15 = typedArrayObtainStyledAttributes.getResourceId(index, this.f20729n);
                                this.f20729n = resourceId15;
                                if (resourceId15 == -1) {
                                    this.f20729n = typedArrayObtainStyledAttributes.getInt(index, -1);
                                    break;
                                } else {
                                    break;
                                }
                            case 53:
                                int resourceId16 = typedArrayObtainStyledAttributes.getResourceId(index, this.f20731o);
                                this.f20731o = resourceId16;
                                if (resourceId16 == -1) {
                                    this.f20731o = typedArrayObtainStyledAttributes.getInt(index, -1);
                                    break;
                                } else {
                                    break;
                                }
                            case 54:
                                this.f20680D = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f20680D);
                                break;
                            case 55:
                                this.f20679C = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f20679C);
                                break;
                            default:
                                switch (i15) {
                                    case 64:
                                        C3714c.m16061B(this, typedArrayObtainStyledAttributes, index, 0);
                                        this.f20681E = true;
                                        break;
                                    case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                                        C3714c.m16061B(this, typedArrayObtainStyledAttributes, index, 1);
                                        this.f20682F = true;
                                        break;
                                    case 66:
                                        this.f20710d0 = typedArrayObtainStyledAttributes.getInt(index, this.f20710d0);
                                        break;
                                    case 67:
                                        this.f20709d = typedArrayObtainStyledAttributes.getBoolean(index, this.f20709d);
                                        break;
                                }
                        }
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            m16035b();
        }

        /* renamed from: a */
        public String m16034a() {
            return this.f20708c0;
        }

        /* renamed from: b */
        public void m16035b() {
            this.f20718h0 = false;
            this.f20712e0 = true;
            this.f20714f0 = true;
            int i14 = ((ViewGroup.MarginLayoutParams) this).width;
            if (i14 == -2 && this.f20704a0) {
                this.f20712e0 = false;
                if (this.f20692P == 0) {
                    this.f20692P = 1;
                }
            }
            int i15 = ((ViewGroup.MarginLayoutParams) this).height;
            if (i15 == -2 && this.f20706b0) {
                this.f20714f0 = false;
                if (this.f20693Q == 0) {
                    this.f20693Q = 1;
                }
            }
            if (i14 == 0 || i14 == -1) {
                this.f20712e0 = false;
                if (i14 == 0 && this.f20692P == 1) {
                    ((ViewGroup.MarginLayoutParams) this).width = -2;
                    this.f20704a0 = true;
                }
            }
            if (i15 == 0 || i15 == -1) {
                this.f20714f0 = false;
                if (i15 == 0 && this.f20693Q == 1) {
                    ((ViewGroup.MarginLayoutParams) this).height = -2;
                    this.f20706b0 = true;
                }
            }
            if (this.f20707c == -1.0f && this.f20703a == -1 && this.f20705b == -1) {
                return;
            }
            this.f20718h0 = true;
            this.f20712e0 = true;
            this.f20714f0 = true;
            if (!(this.f20746v0 instanceof C77134h)) {
                this.f20746v0 = new C77134h();
            }
            ((C77134h) this.f20746v0).m242152C1(this.f20702Z);
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x004a  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0051  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0058  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x005e  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0064  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x007a  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x0082  */
        @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
        @android.annotation.TargetApi(17)
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void resolveLayoutDirection(int r11) {
            /*
                Method dump skipped, instructions count: 259
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.C3708b.resolveLayoutDirection(int):void");
        }

        public C3708b(int i14, int i15) {
            super(i14, i15);
            this.f20703a = -1;
            this.f20705b = -1;
            this.f20707c = -1.0f;
            this.f20709d = true;
            this.f20711e = -1;
            this.f20713f = -1;
            this.f20715g = -1;
            this.f20717h = -1;
            this.f20719i = -1;
            this.f20721j = -1;
            this.f20723k = -1;
            this.f20725l = -1;
            this.f20727m = -1;
            this.f20729n = -1;
            this.f20731o = -1;
            this.f20733p = -1;
            this.f20735q = 0;
            this.f20737r = 0.0f;
            this.f20739s = -1;
            this.f20741t = -1;
            this.f20743u = -1;
            this.f20745v = -1;
            this.f20747w = Integer.MIN_VALUE;
            this.f20749x = Integer.MIN_VALUE;
            this.f20750y = Integer.MIN_VALUE;
            this.f20751z = Integer.MIN_VALUE;
            this.f20677A = Integer.MIN_VALUE;
            this.f20678B = Integer.MIN_VALUE;
            this.f20679C = Integer.MIN_VALUE;
            this.f20680D = 0;
            this.f20681E = true;
            this.f20682F = true;
            this.f20683G = 0.5f;
            this.f20684H = 0.5f;
            this.f20685I = null;
            this.f20686J = 0.0f;
            this.f20687K = 1;
            this.f20688L = -1.0f;
            this.f20689M = -1.0f;
            this.f20690N = 0;
            this.f20691O = 0;
            this.f20692P = 0;
            this.f20693Q = 0;
            this.f20694R = 0;
            this.f20695S = 0;
            this.f20696T = 0;
            this.f20697U = 0;
            this.f20698V = 1.0f;
            this.f20699W = 1.0f;
            this.f20700X = -1;
            this.f20701Y = -1;
            this.f20702Z = -1;
            this.f20704a0 = false;
            this.f20706b0 = false;
            this.f20708c0 = null;
            this.f20710d0 = 0;
            this.f20712e0 = true;
            this.f20714f0 = true;
            this.f20716g0 = false;
            this.f20718h0 = false;
            this.f20720i0 = false;
            this.f20722j0 = false;
            this.f20724k0 = false;
            this.f20726l0 = -1;
            this.f20728m0 = -1;
            this.f20730n0 = -1;
            this.f20732o0 = -1;
            this.f20734p0 = Integer.MIN_VALUE;
            this.f20736q0 = Integer.MIN_VALUE;
            this.f20738r0 = 0.5f;
            this.f20746v0 = new C77131e();
            this.f20748w0 = false;
        }

        public C3708b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f20703a = -1;
            this.f20705b = -1;
            this.f20707c = -1.0f;
            this.f20709d = true;
            this.f20711e = -1;
            this.f20713f = -1;
            this.f20715g = -1;
            this.f20717h = -1;
            this.f20719i = -1;
            this.f20721j = -1;
            this.f20723k = -1;
            this.f20725l = -1;
            this.f20727m = -1;
            this.f20729n = -1;
            this.f20731o = -1;
            this.f20733p = -1;
            this.f20735q = 0;
            this.f20737r = 0.0f;
            this.f20739s = -1;
            this.f20741t = -1;
            this.f20743u = -1;
            this.f20745v = -1;
            this.f20747w = Integer.MIN_VALUE;
            this.f20749x = Integer.MIN_VALUE;
            this.f20750y = Integer.MIN_VALUE;
            this.f20751z = Integer.MIN_VALUE;
            this.f20677A = Integer.MIN_VALUE;
            this.f20678B = Integer.MIN_VALUE;
            this.f20679C = Integer.MIN_VALUE;
            this.f20680D = 0;
            this.f20681E = true;
            this.f20682F = true;
            this.f20683G = 0.5f;
            this.f20684H = 0.5f;
            this.f20685I = null;
            this.f20686J = 0.0f;
            this.f20687K = 1;
            this.f20688L = -1.0f;
            this.f20689M = -1.0f;
            this.f20690N = 0;
            this.f20691O = 0;
            this.f20692P = 0;
            this.f20693Q = 0;
            this.f20694R = 0;
            this.f20695S = 0;
            this.f20696T = 0;
            this.f20697U = 0;
            this.f20698V = 1.0f;
            this.f20699W = 1.0f;
            this.f20700X = -1;
            this.f20701Y = -1;
            this.f20702Z = -1;
            this.f20704a0 = false;
            this.f20706b0 = false;
            this.f20708c0 = null;
            this.f20710d0 = 0;
            this.f20712e0 = true;
            this.f20714f0 = true;
            this.f20716g0 = false;
            this.f20718h0 = false;
            this.f20720i0 = false;
            this.f20722j0 = false;
            this.f20724k0 = false;
            this.f20726l0 = -1;
            this.f20728m0 = -1;
            this.f20730n0 = -1;
            this.f20732o0 = -1;
            this.f20734p0 = Integer.MIN_VALUE;
            this.f20736q0 = Integer.MIN_VALUE;
            this.f20738r0 = 0.5f;
            this.f20746v0 = new C77131e();
            this.f20748w0 = false;
        }
    }
}
