package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;
import p438n3.C53645j;

/* loaded from: classes12.dex */
public class GridLayoutManager extends LinearLayoutManager {

    /* renamed from: d */
    public boolean f25678d;

    /* renamed from: e */
    public int f25679e;

    /* renamed from: f */
    public int[] f25680f;

    /* renamed from: g */
    public View[] f25681g;

    /* renamed from: h */
    public final SparseIntArray f25682h;

    /* renamed from: i */
    public final SparseIntArray f25683i;

    /* renamed from: j */
    public AbstractC4652c f25684j;

    /* renamed from: k */
    public final Rect f25685k;

    /* renamed from: l */
    public boolean f25686l;

    /* renamed from: androidx.recyclerview.widget.GridLayoutManager$a */
    public static final class C4650a extends AbstractC4652c {
        @Override // androidx.recyclerview.widget.GridLayoutManager.AbstractC4652c
        public int getSpanIndex(int i14, int i15) {
            return i14 % i15;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.AbstractC4652c
        public int getSpanSize(int i14) {
            return 1;
        }
    }

    /* renamed from: androidx.recyclerview.widget.GridLayoutManager$c */
    public static abstract class AbstractC4652c {
        final SparseIntArray mSpanIndexCache = new SparseIntArray();
        final SparseIntArray mSpanGroupIndexCache = new SparseIntArray();
        private boolean mCacheSpanIndices = false;
        private boolean mCacheSpanGroupIndices = false;

        public static int findFirstKeyLessThan(SparseIntArray sparseIntArray, int i14) {
            int size = sparseIntArray.size() - 1;
            int i15 = 0;
            while (i15 <= size) {
                int i16 = (i15 + size) >>> 1;
                if (sparseIntArray.keyAt(i16) < i14) {
                    i15 = i16 + 1;
                } else {
                    size = i16 - 1;
                }
            }
            int i17 = i15 - 1;
            if (i17 < 0 || i17 >= sparseIntArray.size()) {
                return -1;
            }
            return sparseIntArray.keyAt(i17);
        }

        public int getCachedSpanGroupIndex(int i14, int i15) {
            if (!this.mCacheSpanGroupIndices) {
                return getSpanGroupIndex(i14, i15);
            }
            int i16 = this.mSpanGroupIndexCache.get(i14, -1);
            if (i16 != -1) {
                return i16;
            }
            int spanGroupIndex = getSpanGroupIndex(i14, i15);
            this.mSpanGroupIndexCache.put(i14, spanGroupIndex);
            return spanGroupIndex;
        }

        public int getCachedSpanIndex(int i14, int i15) {
            if (!this.mCacheSpanIndices) {
                return getSpanIndex(i14, i15);
            }
            int i16 = this.mSpanIndexCache.get(i14, -1);
            if (i16 != -1) {
                return i16;
            }
            int spanIndex = getSpanIndex(i14, i15);
            this.mSpanIndexCache.put(i14, spanIndex);
            return spanIndex;
        }

        public int getSpanGroupIndex(int i14, int i15) {
            int i16;
            int i17;
            int cachedSpanIndex;
            int iFindFirstKeyLessThan;
            if (!this.mCacheSpanGroupIndices || (iFindFirstKeyLessThan = findFirstKeyLessThan(this.mSpanGroupIndexCache, i14)) == -1) {
                i16 = 0;
                i17 = 0;
                cachedSpanIndex = 0;
            } else {
                i16 = this.mSpanGroupIndexCache.get(iFindFirstKeyLessThan);
                i17 = iFindFirstKeyLessThan + 1;
                cachedSpanIndex = getCachedSpanIndex(iFindFirstKeyLessThan, i15) + getSpanSize(iFindFirstKeyLessThan);
                if (cachedSpanIndex == i15) {
                    i16++;
                    cachedSpanIndex = 0;
                }
            }
            int spanSize = getSpanSize(i14);
            while (i17 < i14) {
                int spanSize2 = getSpanSize(i17);
                cachedSpanIndex += spanSize2;
                if (cachedSpanIndex == i15) {
                    i16++;
                    cachedSpanIndex = 0;
                } else if (cachedSpanIndex > i15) {
                    i16++;
                    cachedSpanIndex = spanSize2;
                }
                i17++;
            }
            return cachedSpanIndex + spanSize > i15 ? i16 + 1 : i16;
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0024  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x002b -> B:17:0x0030). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x002d -> B:17:0x0030). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x002f -> B:17:0x0030). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public int getSpanIndex(int r6, int r7) {
            /*
                r5 = this;
                int r0 = r5.getSpanSize(r6)
                r1 = 0
                if (r0 != r7) goto L8
                return r1
            L8:
                boolean r2 = r5.mCacheSpanIndices
                if (r2 == 0) goto L20
                android.util.SparseIntArray r2 = r5.mSpanIndexCache
                int r2 = findFirstKeyLessThan(r2, r6)
                if (r2 < 0) goto L20
                android.util.SparseIntArray r3 = r5.mSpanIndexCache
                int r3 = r3.get(r2)
                int r4 = r5.getSpanSize(r2)
                int r3 = r3 + r4
                goto L30
            L20:
                r2 = r1
                r3 = r2
            L22:
                if (r2 >= r6) goto L33
                int r4 = r5.getSpanSize(r2)
                int r3 = r3 + r4
                if (r3 != r7) goto L2d
                r3 = r1
                goto L30
            L2d:
                if (r3 <= r7) goto L30
                r3 = r4
            L30:
                int r2 = r2 + 1
                goto L22
            L33:
                int r0 = r0 + r3
                if (r0 > r7) goto L37
                return r3
            L37:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.AbstractC4652c.getSpanIndex(int, int):int");
        }

        public abstract int getSpanSize(int i14);

        public void invalidateSpanGroupIndexCache() {
            this.mSpanGroupIndexCache.clear();
        }

        public void invalidateSpanIndexCache() {
            this.mSpanIndexCache.clear();
        }

        public boolean isSpanGroupIndexCacheEnabled() {
            return this.mCacheSpanGroupIndices;
        }

        public boolean isSpanIndexCacheEnabled() {
            return this.mCacheSpanIndices;
        }

        public void setSpanGroupIndexCacheEnabled(boolean z14) {
            if (!z14) {
                this.mSpanGroupIndexCache.clear();
            }
            this.mCacheSpanGroupIndices = z14;
        }

        public void setSpanIndexCacheEnabled(boolean z14) {
            if (!z14) {
                this.mSpanGroupIndexCache.clear();
            }
            this.mCacheSpanIndices = z14;
        }
    }

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i14, int i15) {
        super(context, attributeSet, i14, i15);
        this.f25678d = false;
        this.f25679e = -1;
        this.f25682h = new SparseIntArray();
        this.f25683i = new SparseIntArray();
        this.f25684j = new C4650a();
        this.f25685k = new Rect();
        m22159C(RecyclerView.AbstractC4678p.getProperties(context, attributeSet, i14, i15).f25757b);
    }

    /* renamed from: o */
    public static int[] m22156o(int[] iArr, int i14, int i15) {
        int i16;
        if (iArr == null || iArr.length != i14 + 1 || iArr[iArr.length - 1] != i15) {
            iArr = new int[i14 + 1];
        }
        int i17 = 0;
        iArr[0] = 0;
        int i18 = i15 / i14;
        int i19 = i15 % i14;
        int i24 = 0;
        for (int i25 = 1; i25 <= i14; i25++) {
            i17 += i19;
            if (i17 <= 0 || i14 - i17 >= i19) {
                i16 = i18;
            } else {
                i16 = i18 + 1;
                i17 -= i14;
            }
            i24 += i16;
            iArr[i25] = i24;
        }
        return iArr;
    }

    /* renamed from: A */
    public final void m22157A(View view, int i14, boolean z14) {
        int childMeasureSpec;
        int childMeasureSpec2;
        C4651b c4651b = (C4651b) view.getLayoutParams();
        Rect rect = c4651b.f25761e;
        int i15 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) c4651b).topMargin + ((ViewGroup.MarginLayoutParams) c4651b).bottomMargin;
        int i16 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) c4651b).leftMargin + ((ViewGroup.MarginLayoutParams) c4651b).rightMargin;
        int iM22170u = m22170u(c4651b.f25687h, c4651b.f25688i);
        if (this.mOrientation == 1) {
            childMeasureSpec2 = RecyclerView.AbstractC4678p.getChildMeasureSpec(iM22170u, i14, i16, ((ViewGroup.MarginLayoutParams) c4651b).width, false);
            childMeasureSpec = RecyclerView.AbstractC4678p.getChildMeasureSpec(this.mOrientationHelper.mo22583n(), getHeightMode(), i15, ((ViewGroup.MarginLayoutParams) c4651b).height, true);
        } else {
            int childMeasureSpec3 = RecyclerView.AbstractC4678p.getChildMeasureSpec(iM22170u, i14, i15, ((ViewGroup.MarginLayoutParams) c4651b).height, false);
            int childMeasureSpec4 = RecyclerView.AbstractC4678p.getChildMeasureSpec(this.mOrientationHelper.mo22583n(), getWidthMode(), i16, ((ViewGroup.MarginLayoutParams) c4651b).width, true);
            childMeasureSpec = childMeasureSpec3;
            childMeasureSpec2 = childMeasureSpec4;
        }
        m22158B(view, childMeasureSpec2, childMeasureSpec, z14);
    }

    /* renamed from: B */
    public final void m22158B(View view, int i14, int i15, boolean z14) {
        RecyclerView.C4679q c4679q = (RecyclerView.C4679q) view.getLayoutParams();
        if (z14 ? shouldReMeasureChild(view, i14, i15, c4679q) : shouldMeasureChild(view, i14, i15, c4679q)) {
            view.measure(i14, i15);
        }
    }

    /* renamed from: C */
    public void m22159C(int i14) {
        if (i14 == this.f25679e) {
            return;
        }
        this.f25678d = true;
        if (i14 >= 1) {
            this.f25679e = i14;
            this.f25684j.invalidateSpanIndexCache();
            requestLayout();
        } else {
            throw new IllegalArgumentException("Span count should be at least 1. Provided " + i14);
        }
    }

    /* renamed from: D */
    public void m22160D(AbstractC4652c abstractC4652c) {
        this.f25684j = abstractC4652c;
    }

    /* renamed from: E */
    public final void m22161E() {
        int height;
        int paddingTop;
        if (getOrientation() == 1) {
            height = getWidth() - getPaddingRight();
            paddingTop = getPaddingLeft();
        } else {
            height = getHeight() - getPaddingBottom();
            paddingTop = getPaddingTop();
        }
        m22164n(height - paddingTop);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public boolean checkLayoutParams(RecyclerView.C4679q c4679q) {
        return c4679q instanceof C4651b;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void collectPrefetchPositionsForLayoutState(RecyclerView.C4659a0 c4659a0, LinearLayoutManager.C4656c c4656c, RecyclerView.AbstractC4678p.c cVar) {
        int spanSize = this.f25679e;
        for (int i14 = 0; i14 < this.f25679e && c4656c.m22190c(c4659a0) && spanSize > 0; i14++) {
            int i15 = c4656c.f25704d;
            cVar.mo22260a(i15, Math.max(0, c4656c.f25707g));
            spanSize -= this.f25684j.getSpanSize(i15);
            c4656c.f25704d += c4656c.f25705e;
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public int computeHorizontalScrollOffset(RecyclerView.C4659a0 c4659a0) {
        return this.f25686l ? m22166q(c4659a0) : super.computeHorizontalScrollOffset(c4659a0);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public int computeHorizontalScrollRange(RecyclerView.C4659a0 c4659a0) {
        return this.f25686l ? m22167r(c4659a0) : super.computeHorizontalScrollRange(c4659a0);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public int computeVerticalScrollOffset(RecyclerView.C4659a0 c4659a0) {
        return this.f25686l ? m22166q(c4659a0) : super.computeVerticalScrollOffset(c4659a0);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public int computeVerticalScrollRange(RecyclerView.C4659a0 c4659a0) {
        return this.f25686l ? m22167r(c4659a0) : super.computeVerticalScrollRange(c4659a0);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public View findReferenceChild(RecyclerView.C4685w c4685w, RecyclerView.C4659a0 c4659a0, boolean z14, boolean z15) {
        int i14;
        int childCount;
        int childCount2 = getChildCount();
        int i15 = 1;
        if (z15) {
            childCount = getChildCount() - 1;
            i14 = -1;
            i15 = -1;
        } else {
            i14 = childCount2;
            childCount = 0;
        }
        int iM22199b = c4659a0.m22199b();
        ensureLayoutState();
        int iMo22582m = this.mOrientationHelper.mo22582m();
        int iMo22578i = this.mOrientationHelper.mo22578i();
        View view = null;
        View view2 = null;
        while (childCount != i14) {
            View childAt = getChildAt(childCount);
            int position = getPosition(childAt);
            if (position >= 0 && position < iM22199b && m22173x(c4685w, c4659a0, position) == 0) {
                if (((RecyclerView.C4679q) childAt.getLayoutParams()).m22263c()) {
                    if (view2 == null) {
                        view2 = childAt;
                    }
                } else {
                    if (this.mOrientationHelper.mo22576g(childAt) < iMo22578i && this.mOrientationHelper.mo22573d(childAt) >= iMo22582m) {
                        return childAt;
                    }
                    if (view == null) {
                        view = childAt;
                    }
                }
            }
            childCount += i15;
        }
        return view != null ? view : view2;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public RecyclerView.C4679q generateDefaultLayoutParams() {
        return this.mOrientation == 0 ? new C4651b(-2, -1) : new C4651b(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public RecyclerView.C4679q generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new C4651b(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public int getColumnCountForAccessibility(RecyclerView.C4685w c4685w, RecyclerView.C4659a0 c4659a0) {
        if (this.mOrientation == 1) {
            return this.f25679e;
        }
        if (c4659a0.m22199b() < 1) {
            return 0;
        }
        return m22172w(c4685w, c4659a0, c4659a0.m22199b() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public int getRowCountForAccessibility(RecyclerView.C4685w c4685w, RecyclerView.C4659a0 c4659a0) {
        if (this.mOrientation == 0) {
            return this.f25679e;
        }
        if (c4659a0.m22199b() < 1) {
            return 0;
        }
        return m22172w(c4685w, c4659a0, c4659a0.m22199b() - 1) + 1;
    }

    /* renamed from: l */
    public final void m22162l(RecyclerView.C4685w c4685w, RecyclerView.C4659a0 c4659a0, int i14, boolean z14) {
        int i15;
        int i16;
        int i17;
        int i18 = 0;
        if (z14) {
            i17 = 1;
            i16 = i14;
            i15 = 0;
        } else {
            i15 = i14 - 1;
            i16 = -1;
            i17 = -1;
        }
        while (i15 != i16) {
            View view = this.f25681g[i15];
            C4651b c4651b = (C4651b) view.getLayoutParams();
            int iM22174y = m22174y(c4685w, c4659a0, getPosition(view));
            c4651b.f25688i = iM22174y;
            c4651b.f25687h = i18;
            i18 += iM22174y;
            i15 += i17;
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void layoutChunk(RecyclerView.C4685w c4685w, RecyclerView.C4659a0 c4659a0, LinearLayoutManager.C4656c c4656c, LinearLayoutManager.C4655b c4655b) {
        int i14;
        int i15;
        int paddingLeft;
        int paddingTop;
        int iMo22575f;
        int iMo22575f2;
        int i16;
        int childMeasureSpec;
        int childMeasureSpec2;
        View viewM22191d;
        int iMo22581l = this.mOrientationHelper.mo22581l();
        boolean z14 = iMo22581l != 1073741824;
        int i17 = getChildCount() > 0 ? this.f25680f[this.f25679e] : 0;
        if (z14) {
            m22161E();
        }
        boolean z15 = c4656c.f25705e == 1;
        int iM22173x = this.f25679e;
        if (!z15) {
            iM22173x = m22173x(c4685w, c4659a0, c4656c.f25704d) + m22174y(c4685w, c4659a0, c4656c.f25704d);
        }
        int i18 = 0;
        while (i18 < this.f25679e && c4656c.m22190c(c4659a0) && iM22173x > 0) {
            int i19 = c4656c.f25704d;
            int iM22174y = m22174y(c4685w, c4659a0, i19);
            if (iM22174y > this.f25679e) {
                throw new IllegalArgumentException("Item at position " + i19 + " requires " + iM22174y + " spans but GridLayoutManager has only " + this.f25679e + " spans.");
            }
            iM22173x -= iM22174y;
            if (iM22173x < 0 || (viewM22191d = c4656c.m22191d(c4685w)) == null) {
                break;
            }
            this.f25681g[i18] = viewM22191d;
            i18++;
        }
        if (i18 == 0) {
            c4655b.f25698b = true;
            return;
        }
        m22162l(c4685w, c4659a0, i18, z15);
        float f14 = 0.0f;
        int i24 = 0;
        for (int i25 = 0; i25 < i18; i25++) {
            View view = this.f25681g[i25];
            if (c4656c.f25712l == null) {
                if (z15) {
                    addView(view);
                } else {
                    addView(view, 0);
                }
            } else if (z15) {
                addDisappearingView(view);
            } else {
                addDisappearingView(view, 0);
            }
            calculateItemDecorationsForChild(view, this.f25685k);
            m22157A(view, iMo22581l, false);
            int iMo22574e = this.mOrientationHelper.mo22574e(view);
            if (iMo22574e > i24) {
                i24 = iMo22574e;
            }
            float fMo22575f = (this.mOrientationHelper.mo22575f(view) * 1.0f) / ((C4651b) view.getLayoutParams()).f25688i;
            if (fMo22575f > f14) {
                f14 = fMo22575f;
            }
        }
        if (z14) {
            m22175z(f14, i17);
            i24 = 0;
            for (int i26 = 0; i26 < i18; i26++) {
                View view2 = this.f25681g[i26];
                m22157A(view2, 1073741824, true);
                int iMo22574e2 = this.mOrientationHelper.mo22574e(view2);
                if (iMo22574e2 > i24) {
                    i24 = iMo22574e2;
                }
            }
        }
        for (int i27 = 0; i27 < i18; i27++) {
            View view3 = this.f25681g[i27];
            if (this.mOrientationHelper.mo22574e(view3) != i24) {
                C4651b c4651b = (C4651b) view3.getLayoutParams();
                Rect rect = c4651b.f25761e;
                int i28 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) c4651b).topMargin + ((ViewGroup.MarginLayoutParams) c4651b).bottomMargin;
                int i29 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) c4651b).leftMargin + ((ViewGroup.MarginLayoutParams) c4651b).rightMargin;
                int iM22170u = m22170u(c4651b.f25687h, c4651b.f25688i);
                if (this.mOrientation == 1) {
                    childMeasureSpec2 = RecyclerView.AbstractC4678p.getChildMeasureSpec(iM22170u, 1073741824, i29, ((ViewGroup.MarginLayoutParams) c4651b).width, false);
                    childMeasureSpec = View.MeasureSpec.makeMeasureSpec(i24 - i28, 1073741824);
                } else {
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i24 - i29, 1073741824);
                    childMeasureSpec = RecyclerView.AbstractC4678p.getChildMeasureSpec(iM22170u, 1073741824, i28, ((ViewGroup.MarginLayoutParams) c4651b).height, false);
                    childMeasureSpec2 = iMakeMeasureSpec;
                }
                m22158B(view3, childMeasureSpec2, childMeasureSpec, true);
            }
        }
        c4655b.f25697a = i24;
        if (this.mOrientation == 1) {
            if (c4656c.f25706f == -1) {
                iMo22575f2 = c4656c.f25702b;
                i16 = iMo22575f2 - i24;
            } else {
                i16 = c4656c.f25702b;
                iMo22575f2 = i16 + i24;
            }
            paddingTop = i16;
            iMo22575f = 0;
            paddingLeft = 0;
        } else {
            if (c4656c.f25706f == -1) {
                i15 = c4656c.f25702b;
                i14 = i15 - i24;
            } else {
                i14 = c4656c.f25702b;
                i15 = i14 + i24;
            }
            paddingLeft = i14;
            paddingTop = 0;
            iMo22575f = i15;
            iMo22575f2 = 0;
        }
        for (int i34 = 0; i34 < i18; i34++) {
            View view4 = this.f25681g[i34];
            C4651b c4651b2 = (C4651b) view4.getLayoutParams();
            if (this.mOrientation != 1) {
                paddingTop = this.f25680f[c4651b2.f25687h] + getPaddingTop();
                iMo22575f2 = this.mOrientationHelper.mo22575f(view4) + paddingTop;
            } else if (isLayoutRTL()) {
                iMo22575f = getPaddingLeft() + this.f25680f[this.f25679e - c4651b2.f25687h];
                paddingLeft = iMo22575f - this.mOrientationHelper.mo22575f(view4);
            } else {
                paddingLeft = this.f25680f[c4651b2.f25687h] + getPaddingLeft();
                iMo22575f = this.mOrientationHelper.mo22575f(view4) + paddingLeft;
            }
            int i35 = iMo22575f2;
            int i36 = paddingTop;
            int i37 = iMo22575f;
            int i38 = paddingLeft;
            layoutDecoratedWithMargins(view4, i38, i36, i37, i35);
            iMo22575f2 = i35;
            paddingLeft = i38;
            iMo22575f = i37;
            paddingTop = i36;
            if (c4651b2.m22263c() || c4651b2.m22262b()) {
                c4655b.f25699c = true;
            }
            c4655b.f25700d = view4.hasFocusable() | c4655b.f25700d;
        }
        Arrays.fill(this.f25681g, (Object) null);
    }

    /* renamed from: m */
    public final void m22163m() {
        int childCount = getChildCount();
        for (int i14 = 0; i14 < childCount; i14++) {
            C4651b c4651b = (C4651b) getChildAt(i14).getLayoutParams();
            int iM22261a = c4651b.m22261a();
            this.f25682h.put(iM22261a, c4651b.m22177f());
            this.f25683i.put(iM22261a, c4651b.m22176e());
        }
    }

    /* renamed from: n */
    public final void m22164n(int i14) {
        this.f25680f = m22156o(this.f25680f, this.f25679e, i14);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void onAnchorReady(RecyclerView.C4685w c4685w, RecyclerView.C4659a0 c4659a0, LinearLayoutManager.C4654a c4654a, int i14) {
        super.onAnchorReady(c4685w, c4659a0, c4654a, i14);
        m22161E();
        if (c4659a0.m22199b() > 0 && !c4659a0.m22202e()) {
            m22168s(c4685w, c4659a0, c4654a, i14);
        }
        m22169t();
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x00d3, code lost:
    
        if (r13 == (r2 > r15)) goto L47;
     */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0111  */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View onFocusSearchFailed(android.view.View r24, int r25, androidx.recyclerview.widget.RecyclerView.C4685w r26, androidx.recyclerview.widget.RecyclerView.C4659a0 r27) {
        /*
            Method dump skipped, instructions count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.onFocusSearchFailed(android.view.View, int, androidx.recyclerview.widget.RecyclerView$w, androidx.recyclerview.widget.RecyclerView$a0):android.view.View");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public void onInitializeAccessibilityNodeInfo(@NonNull RecyclerView.C4685w c4685w, @NonNull RecyclerView.C4659a0 c4659a0, @NonNull C53645j c53645j) {
        super.onInitializeAccessibilityNodeInfo(c4685w, c4659a0, c53645j);
        c53645j.m168186g0(GridView.class.getName());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public void onInitializeAccessibilityNodeInfoForItem(RecyclerView.C4685w c4685w, RecyclerView.C4659a0 c4659a0, View view, C53645j c53645j) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof C4651b)) {
            super.onInitializeAccessibilityNodeInfoForItem(view, c53645j);
            return;
        }
        C4651b c4651b = (C4651b) layoutParams;
        int iM22172w = m22172w(c4685w, c4659a0, c4651b.m22261a());
        if (this.mOrientation == 0) {
            c53645j.m168191j0(C53645j.f.m168253a(c4651b.m22176e(), c4651b.m22177f(), iM22172w, 1, false, false));
        } else {
            c53645j.m168191j0(C53645j.f.m168253a(iM22172w, 1, c4651b.m22176e(), c4651b.m22177f(), false, false));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public void onItemsAdded(RecyclerView recyclerView, int i14, int i15) {
        this.f25684j.invalidateSpanIndexCache();
        this.f25684j.invalidateSpanGroupIndexCache();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public void onItemsChanged(RecyclerView recyclerView) {
        this.f25684j.invalidateSpanIndexCache();
        this.f25684j.invalidateSpanGroupIndexCache();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public void onItemsMoved(RecyclerView recyclerView, int i14, int i15, int i16) {
        this.f25684j.invalidateSpanIndexCache();
        this.f25684j.invalidateSpanGroupIndexCache();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public void onItemsRemoved(RecyclerView recyclerView, int i14, int i15) {
        this.f25684j.invalidateSpanIndexCache();
        this.f25684j.invalidateSpanGroupIndexCache();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public void onItemsUpdated(RecyclerView recyclerView, int i14, int i15, Object obj) {
        this.f25684j.invalidateSpanIndexCache();
        this.f25684j.invalidateSpanGroupIndexCache();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public void onLayoutChildren(RecyclerView.C4685w c4685w, RecyclerView.C4659a0 c4659a0) {
        if (c4659a0.m22202e()) {
            m22163m();
        }
        super.onLayoutChildren(c4685w, c4659a0);
        m22165p();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public void onLayoutCompleted(RecyclerView.C4659a0 c4659a0) {
        super.onLayoutCompleted(c4659a0);
        this.f25678d = false;
    }

    /* renamed from: p */
    public final void m22165p() {
        this.f25682h.clear();
        this.f25683i.clear();
    }

    /* renamed from: q */
    public final int m22166q(RecyclerView.C4659a0 c4659a0) {
        if (getChildCount() != 0 && c4659a0.m22199b() != 0) {
            ensureLayoutState();
            boolean zIsSmoothScrollbarEnabled = isSmoothScrollbarEnabled();
            View viewFindFirstVisibleChildClosestToStart = findFirstVisibleChildClosestToStart(!zIsSmoothScrollbarEnabled, true);
            View viewFindFirstVisibleChildClosestToEnd = findFirstVisibleChildClosestToEnd(!zIsSmoothScrollbarEnabled, true);
            if (viewFindFirstVisibleChildClosestToStart != null && viewFindFirstVisibleChildClosestToEnd != null) {
                int cachedSpanGroupIndex = this.f25684j.getCachedSpanGroupIndex(getPosition(viewFindFirstVisibleChildClosestToStart), this.f25679e);
                int cachedSpanGroupIndex2 = this.f25684j.getCachedSpanGroupIndex(getPosition(viewFindFirstVisibleChildClosestToEnd), this.f25679e);
                int iMax = this.mShouldReverseLayout ? Math.max(0, ((this.f25684j.getCachedSpanGroupIndex(c4659a0.m22199b() - 1, this.f25679e) + 1) - Math.max(cachedSpanGroupIndex, cachedSpanGroupIndex2)) - 1) : Math.max(0, Math.min(cachedSpanGroupIndex, cachedSpanGroupIndex2));
                if (zIsSmoothScrollbarEnabled) {
                    return Math.round((iMax * (Math.abs(this.mOrientationHelper.mo22573d(viewFindFirstVisibleChildClosestToEnd) - this.mOrientationHelper.mo22576g(viewFindFirstVisibleChildClosestToStart)) / ((this.f25684j.getCachedSpanGroupIndex(getPosition(viewFindFirstVisibleChildClosestToEnd), this.f25679e) - this.f25684j.getCachedSpanGroupIndex(getPosition(viewFindFirstVisibleChildClosestToStart), this.f25679e)) + 1))) + (this.mOrientationHelper.mo22582m() - this.mOrientationHelper.mo22576g(viewFindFirstVisibleChildClosestToStart)));
                }
                return iMax;
            }
        }
        return 0;
    }

    /* renamed from: r */
    public final int m22167r(RecyclerView.C4659a0 c4659a0) {
        if (getChildCount() != 0 && c4659a0.m22199b() != 0) {
            ensureLayoutState();
            View viewFindFirstVisibleChildClosestToStart = findFirstVisibleChildClosestToStart(!isSmoothScrollbarEnabled(), true);
            View viewFindFirstVisibleChildClosestToEnd = findFirstVisibleChildClosestToEnd(!isSmoothScrollbarEnabled(), true);
            if (viewFindFirstVisibleChildClosestToStart != null && viewFindFirstVisibleChildClosestToEnd != null) {
                if (!isSmoothScrollbarEnabled()) {
                    return this.f25684j.getCachedSpanGroupIndex(c4659a0.m22199b() - 1, this.f25679e) + 1;
                }
                int iMo22573d = this.mOrientationHelper.mo22573d(viewFindFirstVisibleChildClosestToEnd) - this.mOrientationHelper.mo22576g(viewFindFirstVisibleChildClosestToStart);
                int cachedSpanGroupIndex = this.f25684j.getCachedSpanGroupIndex(getPosition(viewFindFirstVisibleChildClosestToStart), this.f25679e);
                return (int) ((iMo22573d / ((this.f25684j.getCachedSpanGroupIndex(getPosition(viewFindFirstVisibleChildClosestToEnd), this.f25679e) - cachedSpanGroupIndex) + 1)) * (this.f25684j.getCachedSpanGroupIndex(c4659a0.m22199b() - 1, this.f25679e) + 1));
            }
        }
        return 0;
    }

    /* renamed from: s */
    public final void m22168s(RecyclerView.C4685w c4685w, RecyclerView.C4659a0 c4659a0, LinearLayoutManager.C4654a c4654a, int i14) {
        boolean z14 = i14 == 1;
        int iM22173x = m22173x(c4685w, c4659a0, c4654a.f25693b);
        if (z14) {
            while (iM22173x > 0) {
                int i15 = c4654a.f25693b;
                if (i15 <= 0) {
                    return;
                }
                int i16 = i15 - 1;
                c4654a.f25693b = i16;
                iM22173x = m22173x(c4685w, c4659a0, i16);
            }
            return;
        }
        int iM22199b = c4659a0.m22199b() - 1;
        int i17 = c4654a.f25693b;
        while (i17 < iM22199b) {
            int i18 = i17 + 1;
            int iM22173x2 = m22173x(c4685w, c4659a0, i18);
            if (iM22173x2 <= iM22173x) {
                break;
            }
            i17 = i18;
            iM22173x = iM22173x2;
        }
        c4654a.f25693b = i17;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public int scrollHorizontallyBy(int i14, RecyclerView.C4685w c4685w, RecyclerView.C4659a0 c4659a0) {
        m22161E();
        m22169t();
        return super.scrollHorizontallyBy(i14, c4685w, c4659a0);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public int scrollVerticallyBy(int i14, RecyclerView.C4685w c4685w, RecyclerView.C4659a0 c4659a0) {
        m22161E();
        m22169t();
        return super.scrollVerticallyBy(i14, c4685w, c4659a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public void setMeasuredDimension(Rect rect, int i14, int i15) {
        int iChooseSize;
        int iChooseSize2;
        if (this.f25680f == null) {
            super.setMeasuredDimension(rect, i14, i15);
        }
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        if (this.mOrientation == 1) {
            iChooseSize2 = RecyclerView.AbstractC4678p.chooseSize(i15, rect.height() + paddingTop, getMinimumHeight());
            int[] iArr = this.f25680f;
            iChooseSize = RecyclerView.AbstractC4678p.chooseSize(i14, iArr[iArr.length - 1] + paddingLeft, getMinimumWidth());
        } else {
            iChooseSize = RecyclerView.AbstractC4678p.chooseSize(i14, rect.width() + paddingLeft, getMinimumWidth());
            int[] iArr2 = this.f25680f;
            iChooseSize2 = RecyclerView.AbstractC4678p.chooseSize(i15, iArr2[iArr2.length - 1] + paddingTop, getMinimumHeight());
        }
        setMeasuredDimension(iChooseSize, iChooseSize2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void setStackFromEnd(boolean z14) {
        if (z14) {
            throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        super.setStackFromEnd(false);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public boolean supportsPredictiveItemAnimations() {
        return this.mPendingSavedState == null && !this.f25678d;
    }

    /* renamed from: t */
    public final void m22169t() {
        View[] viewArr = this.f25681g;
        if (viewArr == null || viewArr.length != this.f25679e) {
            this.f25681g = new View[this.f25679e];
        }
    }

    /* renamed from: u */
    public int m22170u(int i14, int i15) {
        if (this.mOrientation != 1 || !isLayoutRTL()) {
            int[] iArr = this.f25680f;
            return iArr[i15 + i14] - iArr[i14];
        }
        int[] iArr2 = this.f25680f;
        int i16 = this.f25679e;
        return iArr2[i16 - i14] - iArr2[(i16 - i14) - i15];
    }

    /* renamed from: v */
    public int m22171v() {
        return this.f25679e;
    }

    /* renamed from: w */
    public final int m22172w(RecyclerView.C4685w c4685w, RecyclerView.C4659a0 c4659a0, int i14) {
        if (!c4659a0.m22202e()) {
            return this.f25684j.getCachedSpanGroupIndex(i14, this.f25679e);
        }
        int iM22304f = c4685w.m22304f(i14);
        if (iM22304f != -1) {
            return this.f25684j.getCachedSpanGroupIndex(iM22304f, this.f25679e);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i14);
        return 0;
    }

    /* renamed from: x */
    public final int m22173x(RecyclerView.C4685w c4685w, RecyclerView.C4659a0 c4659a0, int i14) {
        if (!c4659a0.m22202e()) {
            return this.f25684j.getCachedSpanIndex(i14, this.f25679e);
        }
        int i15 = this.f25683i.get(i14, -1);
        if (i15 != -1) {
            return i15;
        }
        int iM22304f = c4685w.m22304f(i14);
        if (iM22304f != -1) {
            return this.f25684j.getCachedSpanIndex(iM22304f, this.f25679e);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i14);
        return 0;
    }

    /* renamed from: y */
    public final int m22174y(RecyclerView.C4685w c4685w, RecyclerView.C4659a0 c4659a0, int i14) {
        if (!c4659a0.m22202e()) {
            return this.f25684j.getSpanSize(i14);
        }
        int i15 = this.f25682h.get(i14, -1);
        if (i15 != -1) {
            return i15;
        }
        int iM22304f = c4685w.m22304f(i14);
        if (iM22304f != -1) {
            return this.f25684j.getSpanSize(iM22304f);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i14);
        return 1;
    }

    /* renamed from: z */
    public final void m22175z(float f14, int i14) {
        m22164n(Math.max(Math.round(f14 * this.f25679e), i14));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public RecyclerView.C4679q generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C4651b((ViewGroup.MarginLayoutParams) layoutParams) : new C4651b(layoutParams);
    }

    /* renamed from: androidx.recyclerview.widget.GridLayoutManager$b */
    public static class C4651b extends RecyclerView.C4679q {

        /* renamed from: h */
        public int f25687h;

        /* renamed from: i */
        public int f25688i;

        public C4651b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f25687h = -1;
            this.f25688i = 0;
        }

        /* renamed from: e */
        public int m22176e() {
            return this.f25687h;
        }

        /* renamed from: f */
        public int m22177f() {
            return this.f25688i;
        }

        public C4651b(int i14, int i15) {
            super(i14, i15);
            this.f25687h = -1;
            this.f25688i = 0;
        }

        public C4651b(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f25687h = -1;
            this.f25688i = 0;
        }

        public C4651b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f25687h = -1;
            this.f25688i = 0;
        }
    }

    public GridLayoutManager(Context context, int i14) {
        super(context);
        this.f25678d = false;
        this.f25679e = -1;
        this.f25682h = new SparseIntArray();
        this.f25683i = new SparseIntArray();
        this.f25684j = new C4650a();
        this.f25685k = new Rect();
        m22159C(i14);
    }

    public GridLayoutManager(Context context, int i14, int i15, boolean z14) {
        super(context, i15, z14);
        this.f25678d = false;
        this.f25679e = -1;
        this.f25682h = new SparseIntArray();
        this.f25683i = new SparseIntArray();
        this.f25684j = new C4650a();
        this.f25685k = new Rect();
        m22159C(i14);
    }
}
