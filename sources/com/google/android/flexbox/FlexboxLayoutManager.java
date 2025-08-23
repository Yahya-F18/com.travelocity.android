package com.google.android.flexbox;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.AbstractC4711q;
import androidx.recyclerview.widget.C4707m;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.flexbox.C18787c;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class FlexboxLayoutManager extends RecyclerView.AbstractC4678p implements InterfaceC18785a, RecyclerView.AbstractC4688z.b {

    /* renamed from: D */
    public static final Rect f61179D = new Rect();

    /* renamed from: A */
    public View f61180A;

    /* renamed from: d */
    public int f61183d;

    /* renamed from: e */
    public int f61184e;

    /* renamed from: f */
    public int f61185f;

    /* renamed from: g */
    public int f61186g;

    /* renamed from: i */
    public boolean f61188i;

    /* renamed from: j */
    public boolean f61189j;

    /* renamed from: m */
    public RecyclerView.C4685w f61192m;

    /* renamed from: n */
    public RecyclerView.C4659a0 f61193n;

    /* renamed from: o */
    public C18783c f61194o;

    /* renamed from: q */
    public AbstractC4711q f61196q;

    /* renamed from: r */
    public AbstractC4711q f61197r;

    /* renamed from: s */
    public SavedState f61198s;

    /* renamed from: x */
    public boolean f61203x;

    /* renamed from: z */
    public final Context f61205z;

    /* renamed from: h */
    public int f61187h = -1;

    /* renamed from: k */
    public List<C18786b> f61190k = new ArrayList();

    /* renamed from: l */
    public final C18787c f61191l = new C18787c(this);

    /* renamed from: p */
    public C18782b f61195p = new C18782b();

    /* renamed from: t */
    public int f61199t = -1;

    /* renamed from: u */
    public int f61200u = Integer.MIN_VALUE;

    /* renamed from: v */
    public int f61201v = Integer.MIN_VALUE;

    /* renamed from: w */
    public int f61202w = Integer.MIN_VALUE;

    /* renamed from: y */
    public SparseArray<View> f61204y = new SparseArray<>();

    /* renamed from: B */
    public int f61181B = -1;

    /* renamed from: C */
    public C18787c.b f61182C = new C18787c.b();

    /* renamed from: com.google.android.flexbox.FlexboxLayoutManager$b */
    public class C18782b {

        /* renamed from: a */
        public int f61217a;

        /* renamed from: b */
        public int f61218b;

        /* renamed from: c */
        public int f61219c;

        /* renamed from: d */
        public int f61220d;

        /* renamed from: e */
        public boolean f61221e;

        /* renamed from: f */
        public boolean f61222f;

        /* renamed from: g */
        public boolean f61223g;

        public C18782b() {
            this.f61220d = 0;
        }

        /* renamed from: l */
        public static /* synthetic */ int m49645l(C18782b c18782b, int i14) {
            int i15 = c18782b.f61220d + i14;
            c18782b.f61220d = i15;
            return i15;
        }

        /* renamed from: r */
        public final void m49651r() {
            if (FlexboxLayoutManager.this.mo49555k() || !FlexboxLayoutManager.this.f61188i) {
                this.f61219c = this.f61221e ? FlexboxLayoutManager.this.f61196q.mo22578i() : FlexboxLayoutManager.this.f61196q.mo22582m();
            } else {
                this.f61219c = this.f61221e ? FlexboxLayoutManager.this.f61196q.mo22578i() : FlexboxLayoutManager.this.getWidth() - FlexboxLayoutManager.this.f61196q.mo22582m();
            }
        }

        /* renamed from: s */
        public final void m49652s(View view) {
            AbstractC4711q abstractC4711q = FlexboxLayoutManager.this.f61184e == 0 ? FlexboxLayoutManager.this.f61197r : FlexboxLayoutManager.this.f61196q;
            if (FlexboxLayoutManager.this.mo49555k() || !FlexboxLayoutManager.this.f61188i) {
                if (this.f61221e) {
                    this.f61219c = abstractC4711q.mo22573d(view) + abstractC4711q.m22584o();
                } else {
                    this.f61219c = abstractC4711q.mo22576g(view);
                }
            } else if (this.f61221e) {
                this.f61219c = abstractC4711q.mo22576g(view) + abstractC4711q.m22584o();
            } else {
                this.f61219c = abstractC4711q.mo22573d(view);
            }
            this.f61217a = FlexboxLayoutManager.this.getPosition(view);
            this.f61223g = false;
            int[] iArr = FlexboxLayoutManager.this.f61191l.f61255c;
            int i14 = this.f61217a;
            if (i14 == -1) {
                i14 = 0;
            }
            int i15 = iArr[i14];
            this.f61218b = i15 != -1 ? i15 : 0;
            if (FlexboxLayoutManager.this.f61190k.size() > this.f61218b) {
                this.f61217a = ((C18786b) FlexboxLayoutManager.this.f61190k.get(this.f61218b)).f61249o;
            }
        }

        /* renamed from: t */
        public final void m49653t() {
            this.f61217a = -1;
            this.f61218b = -1;
            this.f61219c = Integer.MIN_VALUE;
            this.f61222f = false;
            this.f61223g = false;
            if (FlexboxLayoutManager.this.mo49555k()) {
                if (FlexboxLayoutManager.this.f61184e == 0) {
                    this.f61221e = FlexboxLayoutManager.this.f61183d == 1;
                    return;
                } else {
                    this.f61221e = FlexboxLayoutManager.this.f61184e == 2;
                    return;
                }
            }
            if (FlexboxLayoutManager.this.f61184e == 0) {
                this.f61221e = FlexboxLayoutManager.this.f61183d == 3;
            } else {
                this.f61221e = FlexboxLayoutManager.this.f61184e == 2;
            }
        }

        @NonNull
        public String toString() {
            return "AnchorInfo{mPosition=" + this.f61217a + ", mFlexLinePosition=" + this.f61218b + ", mCoordinate=" + this.f61219c + ", mPerpendicularCoordinate=" + this.f61220d + ", mLayoutFromEnd=" + this.f61221e + ", mValid=" + this.f61222f + ", mAssignedFromSavedState=" + this.f61223g + '}';
        }
    }

    /* renamed from: com.google.android.flexbox.FlexboxLayoutManager$c */
    public static class C18783c {

        /* renamed from: a */
        public int f61225a;

        /* renamed from: b */
        public boolean f61226b;

        /* renamed from: c */
        public int f61227c;

        /* renamed from: d */
        public int f61228d;

        /* renamed from: e */
        public int f61229e;

        /* renamed from: f */
        public int f61230f;

        /* renamed from: g */
        public int f61231g;

        /* renamed from: h */
        public int f61232h;

        /* renamed from: i */
        public int f61233i;

        /* renamed from: j */
        public boolean f61234j;

        public C18783c() {
            this.f61232h = 1;
            this.f61233i = 1;
        }

        /* renamed from: c */
        public static /* synthetic */ int m49659c(C18783c c18783c, int i14) {
            int i15 = c18783c.f61229e + i14;
            c18783c.f61229e = i15;
            return i15;
        }

        /* renamed from: d */
        public static /* synthetic */ int m49660d(C18783c c18783c, int i14) {
            int i15 = c18783c.f61229e - i14;
            c18783c.f61229e = i15;
            return i15;
        }

        /* renamed from: i */
        public static /* synthetic */ int m49665i(C18783c c18783c, int i14) {
            int i15 = c18783c.f61225a - i14;
            c18783c.f61225a = i15;
            return i15;
        }

        /* renamed from: l */
        public static /* synthetic */ int m49668l(C18783c c18783c) {
            int i14 = c18783c.f61227c;
            c18783c.f61227c = i14 + 1;
            return i14;
        }

        /* renamed from: m */
        public static /* synthetic */ int m49669m(C18783c c18783c) {
            int i14 = c18783c.f61227c;
            c18783c.f61227c = i14 - 1;
            return i14;
        }

        /* renamed from: n */
        public static /* synthetic */ int m49670n(C18783c c18783c, int i14) {
            int i15 = c18783c.f61227c + i14;
            c18783c.f61227c = i15;
            return i15;
        }

        /* renamed from: q */
        public static /* synthetic */ int m49673q(C18783c c18783c, int i14) {
            int i15 = c18783c.f61230f + i14;
            c18783c.f61230f = i15;
            return i15;
        }

        /* renamed from: u */
        public static /* synthetic */ int m49677u(C18783c c18783c, int i14) {
            int i15 = c18783c.f61228d + i14;
            c18783c.f61228d = i15;
            return i15;
        }

        /* renamed from: v */
        public static /* synthetic */ int m49678v(C18783c c18783c, int i14) {
            int i15 = c18783c.f61228d - i14;
            c18783c.f61228d = i15;
            return i15;
        }

        /* renamed from: D */
        public final boolean m49683D(RecyclerView.C4659a0 c4659a0, List<C18786b> list) {
            int i14;
            int i15 = this.f61228d;
            return i15 >= 0 && i15 < c4659a0.m22199b() && (i14 = this.f61227c) >= 0 && i14 < list.size();
        }

        @NonNull
        public String toString() {
            return "LayoutState{mAvailable=" + this.f61225a + ", mFlexLinePosition=" + this.f61227c + ", mPosition=" + this.f61228d + ", mOffset=" + this.f61229e + ", mScrollingOffset=" + this.f61230f + ", mLastScrollDelta=" + this.f61231g + ", mItemDirection=" + this.f61232h + ", mLayoutDirection=" + this.f61233i + '}';
        }
    }

    public FlexboxLayoutManager(Context context, int i14, int i15) {
        m49602W(i14);
        m49603X(i15);
        m49601V(4);
        this.f61205z = context;
    }

    private int computeScrollExtent(RecyclerView.C4659a0 c4659a0) {
        if (getChildCount() == 0) {
            return 0;
        }
        int iM22199b = c4659a0.m22199b();
        m49616v();
        View viewM49618x = m49618x(iM22199b);
        View viewM49620z = m49620z(iM22199b);
        if (c4659a0.m22199b() == 0 || viewM49618x == null || viewM49620z == null) {
            return 0;
        }
        return Math.min(this.f61196q.mo22583n(), this.f61196q.mo22573d(viewM49620z) - this.f61196q.mo22576g(viewM49618x));
    }

    private int computeScrollOffset(RecyclerView.C4659a0 c4659a0) {
        if (getChildCount() == 0) {
            return 0;
        }
        int iM22199b = c4659a0.m22199b();
        View viewM49618x = m49618x(iM22199b);
        View viewM49620z = m49620z(iM22199b);
        if (c4659a0.m22199b() != 0 && viewM49618x != null && viewM49620z != null) {
            int position = getPosition(viewM49618x);
            int position2 = getPosition(viewM49620z);
            int iAbs = Math.abs(this.f61196q.mo22573d(viewM49620z) - this.f61196q.mo22576g(viewM49618x));
            int i14 = this.f61191l.f61255c[position];
            if (i14 != 0 && i14 != -1) {
                return Math.round((i14 * (iAbs / ((r4[position2] - i14) + 1))) + (this.f61196q.mo22582m() - this.f61196q.mo22576g(viewM49618x)));
            }
        }
        return 0;
    }

    private int computeScrollRange(RecyclerView.C4659a0 c4659a0) {
        if (getChildCount() == 0) {
            return 0;
        }
        int iM22199b = c4659a0.m22199b();
        View viewM49618x = m49618x(iM22199b);
        View viewM49620z = m49620z(iM22199b);
        if (c4659a0.m22199b() == 0 || viewM49618x == null || viewM49620z == null) {
            return 0;
        }
        int iFindFirstVisibleItemPosition = findFirstVisibleItemPosition();
        return (int) ((Math.abs(this.f61196q.mo22573d(viewM49620z) - this.f61196q.mo22576g(viewM49618x)) / ((findLastVisibleItemPosition() - iFindFirstVisibleItemPosition) + 1)) * c4659a0.m22199b());
    }

    private void ensureLayoutState() {
        if (this.f61194o == null) {
            this.f61194o = new C18783c();
        }
    }

    public static boolean isMeasurementUpToDate(int i14, int i15, int i16) {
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

    private boolean shouldMeasureChild(View view, int i14, int i15, RecyclerView.C4679q c4679q) {
        return (!view.isLayoutRequested() && isMeasurementCacheEnabled() && isMeasurementUpToDate(view.getWidth(), i14, ((ViewGroup.MarginLayoutParams) c4679q).width) && isMeasurementUpToDate(view.getHeight(), i15, ((ViewGroup.MarginLayoutParams) c4679q).height)) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0047  */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View m49580A(android.view.View r6, com.google.android.flexbox.C18786b r7) {
        /*
            r5 = this;
            boolean r0 = r5.mo49555k()
            int r1 = r5.getChildCount()
            int r1 = r1 + (-2)
            int r2 = r5.getChildCount()
            int r7 = r7.f61242h
            int r2 = r2 - r7
            int r2 = r2 + (-1)
        L13:
            if (r1 <= r2) goto L4b
            android.view.View r7 = r5.getChildAt(r1)
            if (r7 == 0) goto L48
            int r3 = r7.getVisibility()
            r4 = 8
            if (r3 != r4) goto L24
            goto L48
        L24:
            boolean r3 = r5.f61188i
            if (r3 == 0) goto L39
            if (r0 != 0) goto L39
            androidx.recyclerview.widget.q r3 = r5.f61196q
            int r3 = r3.mo22576g(r6)
            androidx.recyclerview.widget.q r4 = r5.f61196q
            int r4 = r4.mo22576g(r7)
            if (r3 <= r4) goto L48
            goto L47
        L39:
            androidx.recyclerview.widget.q r3 = r5.f61196q
            int r3 = r3.mo22573d(r6)
            androidx.recyclerview.widget.q r4 = r5.f61196q
            int r4 = r4.mo22573d(r7)
            if (r3 >= r4) goto L48
        L47:
            r6 = r7
        L48:
            int r1 = r1 + (-1)
            goto L13
        L4b:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.m49580A(android.view.View, com.google.android.flexbox.b):android.view.View");
    }

    /* renamed from: B */
    public final View m49581B(int i14, int i15, boolean z14) {
        int i16 = i15 > i14 ? 1 : -1;
        while (i14 != i15) {
            View childAt = getChildAt(i14);
            if (m49592M(childAt, z14)) {
                return childAt;
            }
            i14 += i16;
        }
        return null;
    }

    /* renamed from: C */
    public final View m49582C(int i14, int i15, int i16) {
        int position;
        m49616v();
        ensureLayoutState();
        int iMo22582m = this.f61196q.mo22582m();
        int iMo22578i = this.f61196q.mo22578i();
        int i17 = i15 > i14 ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i14 != i15) {
            View childAt = getChildAt(i14);
            if (childAt != null && (position = getPosition(childAt)) >= 0 && position < i16) {
                if (((RecyclerView.C4679q) childAt.getLayoutParams()).m22263c()) {
                    if (view2 == null) {
                        view2 = childAt;
                    }
                } else {
                    if (this.f61196q.mo22576g(childAt) >= iMo22582m && this.f61196q.mo22573d(childAt) <= iMo22578i) {
                        return childAt;
                    }
                    if (view == null) {
                        view = childAt;
                    }
                }
            }
            i14 += i17;
        }
        return view != null ? view : view2;
    }

    /* renamed from: D */
    public final int m49583D(View view) {
        return getDecoratedBottom(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.C4679q) view.getLayoutParams())).bottomMargin;
    }

    /* renamed from: E */
    public final int m49584E(View view) {
        return getDecoratedLeft(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.C4679q) view.getLayoutParams())).leftMargin;
    }

    /* renamed from: F */
    public final int m49585F(View view) {
        return getDecoratedRight(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.C4679q) view.getLayoutParams())).rightMargin;
    }

    /* renamed from: G */
    public final int m49586G(View view) {
        return getDecoratedTop(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.C4679q) view.getLayoutParams())).topMargin;
    }

    @NonNull
    /* renamed from: H */
    public List<C18786b> m49587H() {
        ArrayList arrayList = new ArrayList(this.f61190k.size());
        int size = this.f61190k.size();
        for (int i14 = 0; i14 < size; i14++) {
            C18786b c18786b = this.f61190k.get(i14);
            if (c18786b.m49685b() != 0) {
                arrayList.add(c18786b);
            }
        }
        return arrayList;
    }

    /* renamed from: I */
    public int m49588I(int i14) {
        return this.f61191l.f61255c[i14];
    }

    /* renamed from: J */
    public final int m49589J(int i14, RecyclerView.C4685w c4685w, RecyclerView.C4659a0 c4659a0) {
        if (getChildCount() == 0 || i14 == 0) {
            return 0;
        }
        m49616v();
        int i15 = 1;
        this.f61194o.f61234j = true;
        boolean z14 = !mo49555k() && this.f61188i;
        if (!z14 ? i14 <= 0 : i14 >= 0) {
            i15 = -1;
        }
        int iAbs = Math.abs(i14);
        m49610e0(i15, iAbs);
        int iM49617w = this.f61194o.f61230f + m49617w(c4685w, c4659a0, this.f61194o);
        if (iM49617w < 0) {
            return 0;
        }
        if (z14) {
            if (iAbs > iM49617w) {
                i14 = (-i15) * iM49617w;
            }
        } else if (iAbs > iM49617w) {
            i14 = i15 * iM49617w;
        }
        this.f61196q.mo22587r(-i14);
        this.f61194o.f61231g = i14;
        return i14;
    }

    /* renamed from: K */
    public final int m49590K(int i14) {
        if (getChildCount() == 0 || i14 == 0) {
            return 0;
        }
        m49616v();
        boolean zMo49555k = mo49555k();
        View view = this.f61180A;
        int width = zMo49555k ? view.getWidth() : view.getHeight();
        int width2 = zMo49555k ? getWidth() : getHeight();
        if (getLayoutDirection() == 1) {
            int iAbs = Math.abs(i14);
            if (i14 < 0) {
                return -Math.min((width2 + this.f61195p.f61220d) - width, iAbs);
            }
            if (this.f61195p.f61220d + i14 > 0) {
                return -this.f61195p.f61220d;
            }
        } else {
            if (i14 > 0) {
                return Math.min((width2 - this.f61195p.f61220d) - width, i14);
            }
            if (this.f61195p.f61220d + i14 < 0) {
                return -this.f61195p.f61220d;
            }
        }
        return i14;
    }

    /* renamed from: L */
    public boolean m49591L() {
        return this.f61188i;
    }

    /* renamed from: M */
    public final boolean m49592M(View view, boolean z14) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = getWidth() - getPaddingRight();
        int height = getHeight() - getPaddingBottom();
        int iM49584E = m49584E(view);
        int iM49586G = m49586G(view);
        int iM49585F = m49585F(view);
        int iM49583D = m49583D(view);
        return z14 ? (paddingLeft <= iM49584E && width >= iM49585F) && (paddingTop <= iM49586G && height >= iM49583D) : (iM49584E >= width || iM49585F >= paddingLeft) && (iM49586G >= height || iM49583D >= paddingTop);
    }

    /* renamed from: N */
    public final int m49593N(C18786b c18786b, C18783c c18783c) {
        return mo49555k() ? m49594O(c18786b, c18783c) : m49595P(c18786b, c18783c);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00cc  */
    /* renamed from: O */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int m49594O(com.google.android.flexbox.C18786b r19, com.google.android.flexbox.FlexboxLayoutManager.C18783c r20) {
        /*
            Method dump skipped, instructions count: 412
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.m49594O(com.google.android.flexbox.b, com.google.android.flexbox.FlexboxLayoutManager$c):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00d2  */
    /* renamed from: P */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int m49595P(com.google.android.flexbox.C18786b r21, com.google.android.flexbox.FlexboxLayoutManager.C18783c r22) {
        /*
            Method dump skipped, instructions count: 505
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.m49595P(com.google.android.flexbox.b, com.google.android.flexbox.FlexboxLayoutManager$c):int");
    }

    /* renamed from: Q */
    public final void m49596Q(RecyclerView.C4685w c4685w, C18783c c18783c) {
        if (c18783c.f61234j) {
            if (c18783c.f61233i == -1) {
                m49597R(c4685w, c18783c);
            } else {
                m49598S(c4685w, c18783c);
            }
        }
    }

    /* renamed from: R */
    public final void m49597R(RecyclerView.C4685w c4685w, C18783c c18783c) {
        int childCount;
        int i14;
        View childAt;
        int i15;
        if (c18783c.f61230f < 0 || (childCount = getChildCount()) == 0 || (childAt = getChildAt(childCount - 1)) == null || (i15 = this.f61191l.f61255c[getPosition(childAt)]) == -1) {
            return;
        }
        C18786b c18786b = this.f61190k.get(i15);
        int i16 = i14;
        while (true) {
            if (i16 < 0) {
                break;
            }
            View childAt2 = getChildAt(i16);
            if (childAt2 != null) {
                if (!m49613s(childAt2, c18783c.f61230f)) {
                    break;
                }
                if (c18786b.f61249o != getPosition(childAt2)) {
                    continue;
                } else if (i15 <= 0) {
                    childCount = i16;
                    break;
                } else {
                    i15 += c18783c.f61233i;
                    c18786b = this.f61190k.get(i15);
                    childCount = i16;
                }
            }
            i16--;
        }
        recycleChildren(c4685w, childCount, i14);
    }

    /* renamed from: S */
    public final void m49598S(RecyclerView.C4685w c4685w, C18783c c18783c) {
        int childCount;
        View childAt;
        if (c18783c.f61230f < 0 || (childCount = getChildCount()) == 0 || (childAt = getChildAt(0)) == null) {
            return;
        }
        int i14 = this.f61191l.f61255c[getPosition(childAt)];
        int i15 = -1;
        if (i14 == -1) {
            return;
        }
        C18786b c18786b = this.f61190k.get(i14);
        int i16 = 0;
        while (true) {
            if (i16 >= childCount) {
                break;
            }
            View childAt2 = getChildAt(i16);
            if (childAt2 != null) {
                if (!m49614t(childAt2, c18783c.f61230f)) {
                    break;
                }
                if (c18786b.f61250p != getPosition(childAt2)) {
                    continue;
                } else if (i14 >= this.f61190k.size() - 1) {
                    i15 = i16;
                    break;
                } else {
                    i14 += c18783c.f61233i;
                    c18786b = this.f61190k.get(i14);
                    i15 = i16;
                }
            }
            i16++;
        }
        recycleChildren(c4685w, 0, i15);
    }

    /* renamed from: T */
    public final void m49599T() {
        int heightMode = mo49555k() ? getHeightMode() : getWidthMode();
        this.f61194o.f61226b = heightMode == 0 || heightMode == Integer.MIN_VALUE;
    }

    /* renamed from: U */
    public final void m49600U() {
        int layoutDirection = getLayoutDirection();
        int i14 = this.f61183d;
        if (i14 == 0) {
            this.f61188i = layoutDirection == 1;
            this.f61189j = this.f61184e == 2;
            return;
        }
        if (i14 == 1) {
            this.f61188i = layoutDirection != 1;
            this.f61189j = this.f61184e == 2;
            return;
        }
        if (i14 == 2) {
            boolean z14 = layoutDirection == 1;
            this.f61188i = z14;
            if (this.f61184e == 2) {
                this.f61188i = !z14;
            }
            this.f61189j = false;
            return;
        }
        if (i14 != 3) {
            this.f61188i = false;
            this.f61189j = false;
            return;
        }
        boolean z15 = layoutDirection == 1;
        this.f61188i = z15;
        if (this.f61184e == 2) {
            this.f61188i = !z15;
        }
        this.f61189j = true;
    }

    /* renamed from: V */
    public void m49601V(int i14) {
        int i15 = this.f61186g;
        if (i15 != i14) {
            if (i15 == 4 || i14 == 4) {
                removeAllViews();
                m49615u();
            }
            this.f61186g = i14;
            requestLayout();
        }
    }

    /* renamed from: W */
    public void m49602W(int i14) {
        if (this.f61183d != i14) {
            removeAllViews();
            this.f61183d = i14;
            this.f61196q = null;
            this.f61197r = null;
            m49615u();
            requestLayout();
        }
    }

    /* renamed from: X */
    public void m49603X(int i14) {
        if (i14 == 2) {
            throw new UnsupportedOperationException("wrap_reverse is not supported in FlexboxLayoutManager");
        }
        int i15 = this.f61184e;
        if (i15 != i14) {
            if (i15 == 0 || i14 == 0) {
                removeAllViews();
                m49615u();
            }
            this.f61184e = i14;
            this.f61196q = null;
            this.f61197r = null;
            requestLayout();
        }
    }

    /* renamed from: Y */
    public void m49604Y(int i14) {
        if (this.f61185f != i14) {
            this.f61185f = i14;
            requestLayout();
        }
    }

    /* renamed from: Z */
    public final boolean m49605Z(RecyclerView.C4659a0 c4659a0, C18782b c18782b) {
        if (getChildCount() == 0) {
            return false;
        }
        View viewM49620z = c18782b.f61221e ? m49620z(c4659a0.m22199b()) : m49618x(c4659a0.m22199b());
        if (viewM49620z == null) {
            return false;
        }
        c18782b.m49652s(viewM49620z);
        if (c4659a0.m22202e() || !supportsPredictiveItemAnimations()) {
            return true;
        }
        if (this.f61196q.mo22576g(viewM49620z) < this.f61196q.mo22578i() && this.f61196q.mo22573d(viewM49620z) >= this.f61196q.mo22582m()) {
            return true;
        }
        c18782b.f61219c = c18782b.f61221e ? this.f61196q.mo22578i() : this.f61196q.mo22582m();
        return true;
    }

    @Override // com.google.android.flexbox.InterfaceC18785a
    /* renamed from: a */
    public void mo49545a(View view, int i14, int i15, C18786b c18786b) {
        calculateItemDecorationsForChild(view, f61179D);
        if (mo49555k()) {
            int leftDecorationWidth = getLeftDecorationWidth(view) + getRightDecorationWidth(view);
            c18786b.f61239e += leftDecorationWidth;
            c18786b.f61240f += leftDecorationWidth;
        } else {
            int topDecorationHeight = getTopDecorationHeight(view) + getBottomDecorationHeight(view);
            c18786b.f61239e += topDecorationHeight;
            c18786b.f61240f += topDecorationHeight;
        }
    }

    /* renamed from: a0 */
    public final boolean m49606a0(RecyclerView.C4659a0 c4659a0, C18782b c18782b, SavedState savedState) {
        int i14;
        View childAt;
        if (!c4659a0.m22202e() && (i14 = this.f61199t) != -1) {
            if (i14 >= 0 && i14 < c4659a0.m22199b()) {
                c18782b.f61217a = this.f61199t;
                c18782b.f61218b = this.f61191l.f61255c[c18782b.f61217a];
                SavedState savedState2 = this.f61198s;
                if (savedState2 != null && savedState2.m49630g(c4659a0.m22199b())) {
                    c18782b.f61219c = this.f61196q.mo22582m() + savedState.f61216e;
                    c18782b.f61223g = true;
                    c18782b.f61218b = -1;
                    return true;
                }
                if (this.f61200u != Integer.MIN_VALUE) {
                    if (mo49555k() || !this.f61188i) {
                        c18782b.f61219c = this.f61196q.mo22582m() + this.f61200u;
                    } else {
                        c18782b.f61219c = this.f61200u - this.f61196q.mo22579j();
                    }
                    return true;
                }
                View viewFindViewByPosition = findViewByPosition(this.f61199t);
                if (viewFindViewByPosition == null) {
                    if (getChildCount() > 0 && (childAt = getChildAt(0)) != null) {
                        c18782b.f61221e = this.f61199t < getPosition(childAt);
                    }
                    c18782b.m49651r();
                } else {
                    if (this.f61196q.mo22574e(viewFindViewByPosition) > this.f61196q.mo22583n()) {
                        c18782b.m49651r();
                        return true;
                    }
                    if (this.f61196q.mo22576g(viewFindViewByPosition) - this.f61196q.mo22582m() < 0) {
                        c18782b.f61219c = this.f61196q.mo22582m();
                        c18782b.f61221e = false;
                        return true;
                    }
                    if (this.f61196q.mo22578i() - this.f61196q.mo22573d(viewFindViewByPosition) < 0) {
                        c18782b.f61219c = this.f61196q.mo22578i();
                        c18782b.f61221e = true;
                        return true;
                    }
                    c18782b.f61219c = c18782b.f61221e ? this.f61196q.mo22573d(viewFindViewByPosition) + this.f61196q.m22584o() : this.f61196q.mo22576g(viewFindViewByPosition);
                }
                return true;
            }
            this.f61199t = -1;
            this.f61200u = Integer.MIN_VALUE;
        }
        return false;
    }

    @Override // com.google.android.flexbox.InterfaceC18785a
    /* renamed from: b */
    public View mo49546b(int i14) {
        View view = this.f61204y.get(i14);
        return view != null ? view : this.f61192m.m22313o(i14);
    }

    /* renamed from: b0 */
    public final void m49607b0(RecyclerView.C4659a0 c4659a0, C18782b c18782b) {
        if (m49606a0(c4659a0, c18782b, this.f61198s) || m49605Z(c4659a0, c18782b)) {
            return;
        }
        c18782b.m49651r();
        c18782b.f61217a = 0;
        c18782b.f61218b = 0;
    }

    @Override // com.google.android.flexbox.InterfaceC18785a
    /* renamed from: c */
    public int mo49547c(int i14, int i15, int i16) {
        return RecyclerView.AbstractC4678p.getChildMeasureSpec(getHeight(), getHeightMode(), i15, i16, canScrollVertically());
    }

    /* renamed from: c0 */
    public final void m49608c0(int i14) {
        if (i14 >= findLastVisibleItemPosition()) {
            return;
        }
        int childCount = getChildCount();
        this.f61191l.m49733t(childCount);
        this.f61191l.m49734u(childCount);
        this.f61191l.m49732s(childCount);
        if (i14 >= this.f61191l.f61255c.length) {
            return;
        }
        this.f61181B = i14;
        View childClosestToStart = getChildClosestToStart();
        if (childClosestToStart == null) {
            return;
        }
        this.f61199t = getPosition(childClosestToStart);
        if (mo49555k() || !this.f61188i) {
            this.f61200u = this.f61196q.mo22576g(childClosestToStart) - this.f61196q.mo22582m();
        } else {
            this.f61200u = this.f61196q.mo22573d(childClosestToStart) + this.f61196q.mo22579j();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public boolean canScrollHorizontally() {
        if (this.f61184e == 0) {
            return mo49555k();
        }
        if (!mo49555k()) {
            return true;
        }
        int width = getWidth();
        View view = this.f61180A;
        return width > (view != null ? view.getWidth() : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public boolean canScrollVertically() {
        if (this.f61184e == 0) {
            return !mo49555k();
        }
        if (!mo49555k()) {
            int height = getHeight();
            View view = this.f61180A;
            if (height <= (view != null ? view.getHeight() : 0)) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public boolean checkLayoutParams(RecyclerView.C4679q c4679q) {
        return c4679q instanceof LayoutParams;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public int computeHorizontalScrollExtent(@NonNull RecyclerView.C4659a0 c4659a0) {
        return computeScrollExtent(c4659a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public int computeHorizontalScrollOffset(@NonNull RecyclerView.C4659a0 c4659a0) {
        return computeScrollOffset(c4659a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public int computeHorizontalScrollRange(@NonNull RecyclerView.C4659a0 c4659a0) {
        return computeScrollRange(c4659a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4688z.b
    public PointF computeScrollVectorForPosition(int i14) {
        View childAt;
        if (getChildCount() == 0 || (childAt = getChildAt(0)) == null) {
            return null;
        }
        int i15 = i14 < getPosition(childAt) ? -1 : 1;
        return mo49555k() ? new PointF(0.0f, i15) : new PointF(i15, 0.0f);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public int computeVerticalScrollExtent(@NonNull RecyclerView.C4659a0 c4659a0) {
        return computeScrollExtent(c4659a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public int computeVerticalScrollOffset(@NonNull RecyclerView.C4659a0 c4659a0) {
        return computeScrollOffset(c4659a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public int computeVerticalScrollRange(@NonNull RecyclerView.C4659a0 c4659a0) {
        return computeScrollRange(c4659a0);
    }

    @Override // com.google.android.flexbox.InterfaceC18785a
    /* renamed from: d */
    public int mo49548d(View view) {
        int leftDecorationWidth;
        int rightDecorationWidth;
        if (mo49555k()) {
            leftDecorationWidth = getTopDecorationHeight(view);
            rightDecorationWidth = getBottomDecorationHeight(view);
        } else {
            leftDecorationWidth = getLeftDecorationWidth(view);
            rightDecorationWidth = getRightDecorationWidth(view);
        }
        return leftDecorationWidth + rightDecorationWidth;
    }

    /* renamed from: d0 */
    public final void m49609d0(int i14) {
        int i15;
        int i16;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getWidth(), getWidthMode());
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getHeight(), getHeightMode());
        int width = getWidth();
        int height = getHeight();
        boolean z14 = false;
        if (mo49555k()) {
            int i17 = this.f61201v;
            if (i17 != Integer.MIN_VALUE && i17 != width) {
                z14 = true;
            }
            i15 = this.f61194o.f61226b ? this.f61205z.getResources().getDisplayMetrics().heightPixels : this.f61194o.f61225a;
        } else {
            int i18 = this.f61202w;
            if (i18 != Integer.MIN_VALUE && i18 != height) {
                z14 = true;
            }
            i15 = this.f61194o.f61226b ? this.f61205z.getResources().getDisplayMetrics().widthPixels : this.f61194o.f61225a;
        }
        int i19 = i15;
        this.f61201v = width;
        this.f61202w = height;
        int i24 = this.f61181B;
        if (i24 == -1 && (this.f61199t != -1 || z14)) {
            if (this.f61195p.f61221e) {
                return;
            }
            this.f61190k.clear();
            this.f61182C.m49740a();
            if (mo49555k()) {
                this.f61191l.m49718e(this.f61182C, iMakeMeasureSpec, iMakeMeasureSpec2, i19, this.f61195p.f61217a, this.f61190k);
            } else {
                this.f61191l.m49721h(this.f61182C, iMakeMeasureSpec, iMakeMeasureSpec2, i19, this.f61195p.f61217a, this.f61190k);
            }
            this.f61190k = this.f61182C.f61258a;
            this.f61191l.m49729p(iMakeMeasureSpec, iMakeMeasureSpec2);
            this.f61191l.m49711X();
            C18782b c18782b = this.f61195p;
            c18782b.f61218b = this.f61191l.f61255c[c18782b.f61217a];
            this.f61194o.f61227c = this.f61195p.f61218b;
            return;
        }
        int iMin = i24 != -1 ? Math.min(i24, this.f61195p.f61217a) : this.f61195p.f61217a;
        this.f61182C.m49740a();
        if (!mo49555k()) {
            i16 = iMin;
            if (this.f61190k.size() > 0) {
                this.f61191l.m49723j(this.f61190k, i16);
                iMin = i16;
                this.f61191l.m49715b(this.f61182C, iMakeMeasureSpec2, iMakeMeasureSpec, i19, iMin, this.f61195p.f61217a, this.f61190k);
                iMakeMeasureSpec2 = iMakeMeasureSpec2;
                iMakeMeasureSpec = iMakeMeasureSpec;
                i16 = iMin;
            } else {
                this.f61191l.m49732s(i14);
                this.f61191l.m49720g(this.f61182C, iMakeMeasureSpec, iMakeMeasureSpec2, i19, 0, this.f61190k);
            }
        } else if (this.f61190k.size() > 0) {
            this.f61191l.m49723j(this.f61190k, iMin);
            this.f61191l.m49715b(this.f61182C, iMakeMeasureSpec, iMakeMeasureSpec2, i19, iMin, this.f61195p.f61217a, this.f61190k);
            i16 = iMin;
        } else {
            i16 = iMin;
            this.f61191l.m49732s(i14);
            this.f61191l.m49717d(this.f61182C, iMakeMeasureSpec, iMakeMeasureSpec2, i19, 0, this.f61190k);
        }
        this.f61190k = this.f61182C.f61258a;
        this.f61191l.m49730q(iMakeMeasureSpec, iMakeMeasureSpec2, i16);
        this.f61191l.m49712Y(i16);
    }

    @Override // com.google.android.flexbox.InterfaceC18785a
    /* renamed from: e */
    public View mo49549e(int i14) {
        return mo49546b(i14);
    }

    /* renamed from: e0 */
    public final void m49610e0(int i14, int i15) {
        this.f61194o.f61233i = i14;
        boolean zMo49555k = mo49555k();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getWidth(), getWidthMode());
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getHeight(), getHeightMode());
        boolean z14 = !zMo49555k && this.f61188i;
        if (i14 == 1) {
            View childAt = getChildAt(getChildCount() - 1);
            if (childAt == null) {
                return;
            }
            this.f61194o.f61229e = this.f61196q.mo22573d(childAt);
            int position = getPosition(childAt);
            View viewM49580A = m49580A(childAt, this.f61190k.get(this.f61191l.f61255c[position]));
            this.f61194o.f61232h = 1;
            C18783c c18783c = this.f61194o;
            c18783c.f61228d = position + c18783c.f61232h;
            if (this.f61191l.f61255c.length <= this.f61194o.f61228d) {
                this.f61194o.f61227c = -1;
            } else {
                C18783c c18783c2 = this.f61194o;
                c18783c2.f61227c = this.f61191l.f61255c[c18783c2.f61228d];
            }
            if (z14) {
                this.f61194o.f61229e = this.f61196q.mo22576g(viewM49580A);
                this.f61194o.f61230f = (-this.f61196q.mo22576g(viewM49580A)) + this.f61196q.mo22582m();
                C18783c c18783c3 = this.f61194o;
                c18783c3.f61230f = Math.max(c18783c3.f61230f, 0);
            } else {
                this.f61194o.f61229e = this.f61196q.mo22573d(viewM49580A);
                this.f61194o.f61230f = this.f61196q.mo22573d(viewM49580A) - this.f61196q.mo22578i();
            }
            if ((this.f61194o.f61227c == -1 || this.f61194o.f61227c > this.f61190k.size() - 1) && this.f61194o.f61228d <= getFlexItemCount()) {
                int i16 = i15 - this.f61194o.f61230f;
                this.f61182C.m49740a();
                if (i16 > 0) {
                    if (zMo49555k) {
                        this.f61191l.m49717d(this.f61182C, iMakeMeasureSpec, iMakeMeasureSpec2, i16, this.f61194o.f61228d, this.f61190k);
                    } else {
                        this.f61191l.m49720g(this.f61182C, iMakeMeasureSpec, iMakeMeasureSpec2, i16, this.f61194o.f61228d, this.f61190k);
                    }
                    this.f61191l.m49730q(iMakeMeasureSpec, iMakeMeasureSpec2, this.f61194o.f61228d);
                    this.f61191l.m49712Y(this.f61194o.f61228d);
                }
            }
        } else {
            View childAt2 = getChildAt(0);
            if (childAt2 == null) {
                return;
            }
            this.f61194o.f61229e = this.f61196q.mo22576g(childAt2);
            int position2 = getPosition(childAt2);
            View viewM49619y = m49619y(childAt2, this.f61190k.get(this.f61191l.f61255c[position2]));
            this.f61194o.f61232h = 1;
            int i17 = this.f61191l.f61255c[position2];
            if (i17 == -1) {
                i17 = 0;
            }
            if (i17 > 0) {
                this.f61194o.f61228d = position2 - this.f61190k.get(i17 - 1).m49685b();
            } else {
                this.f61194o.f61228d = -1;
            }
            this.f61194o.f61227c = i17 > 0 ? i17 - 1 : 0;
            if (z14) {
                this.f61194o.f61229e = this.f61196q.mo22573d(viewM49619y);
                this.f61194o.f61230f = this.f61196q.mo22573d(viewM49619y) - this.f61196q.mo22578i();
                C18783c c18783c4 = this.f61194o;
                c18783c4.f61230f = Math.max(c18783c4.f61230f, 0);
            } else {
                this.f61194o.f61229e = this.f61196q.mo22576g(viewM49619y);
                this.f61194o.f61230f = (-this.f61196q.mo22576g(viewM49619y)) + this.f61196q.mo22582m();
            }
        }
        C18783c c18783c5 = this.f61194o;
        c18783c5.f61225a = i15 - c18783c5.f61230f;
    }

    @Override // com.google.android.flexbox.InterfaceC18785a
    /* renamed from: f */
    public int mo49550f(View view, int i14, int i15) {
        int topDecorationHeight;
        int bottomDecorationHeight;
        if (mo49555k()) {
            topDecorationHeight = getLeftDecorationWidth(view);
            bottomDecorationHeight = getRightDecorationWidth(view);
        } else {
            topDecorationHeight = getTopDecorationHeight(view);
            bottomDecorationHeight = getBottomDecorationHeight(view);
        }
        return topDecorationHeight + bottomDecorationHeight;
    }

    /* renamed from: f0 */
    public final void m49611f0(C18782b c18782b, boolean z14, boolean z15) {
        if (z15) {
            m49599T();
        } else {
            this.f61194o.f61226b = false;
        }
        if (mo49555k() || !this.f61188i) {
            this.f61194o.f61225a = this.f61196q.mo22578i() - c18782b.f61219c;
        } else {
            this.f61194o.f61225a = c18782b.f61219c - getPaddingRight();
        }
        this.f61194o.f61228d = c18782b.f61217a;
        this.f61194o.f61232h = 1;
        this.f61194o.f61233i = 1;
        this.f61194o.f61229e = c18782b.f61219c;
        this.f61194o.f61230f = Integer.MIN_VALUE;
        this.f61194o.f61227c = c18782b.f61218b;
        if (!z14 || this.f61190k.size() <= 1 || c18782b.f61218b < 0 || c18782b.f61218b >= this.f61190k.size() - 1) {
            return;
        }
        C18786b c18786b = this.f61190k.get(c18782b.f61218b);
        C18783c.m49668l(this.f61194o);
        C18783c.m49677u(this.f61194o, c18786b.m49685b());
    }

    public int findFirstVisibleItemPosition() {
        View viewM49581B = m49581B(0, getChildCount(), false);
        if (viewM49581B == null) {
            return -1;
        }
        return getPosition(viewM49581B);
    }

    public int findLastVisibleItemPosition() {
        View viewM49581B = m49581B(getChildCount() - 1, -1, false);
        if (viewM49581B == null) {
            return -1;
        }
        return getPosition(viewM49581B);
    }

    public final int fixLayoutEndGap(int i14, RecyclerView.C4685w c4685w, RecyclerView.C4659a0 c4659a0, boolean z14) {
        int iM49589J;
        int iMo22578i;
        if (mo49555k() || !this.f61188i) {
            int iMo22578i2 = this.f61196q.mo22578i() - i14;
            if (iMo22578i2 <= 0) {
                return 0;
            }
            iM49589J = -m49589J(-iMo22578i2, c4685w, c4659a0);
        } else {
            int iMo22582m = i14 - this.f61196q.mo22582m();
            if (iMo22582m <= 0) {
                return 0;
            }
            iM49589J = m49589J(iMo22582m, c4685w, c4659a0);
        }
        int i15 = i14 + iM49589J;
        if (!z14 || (iMo22578i = this.f61196q.mo22578i() - i15) <= 0) {
            return iM49589J;
        }
        this.f61196q.mo22587r(iMo22578i);
        return iMo22578i + iM49589J;
    }

    public final int fixLayoutStartGap(int i14, RecyclerView.C4685w c4685w, RecyclerView.C4659a0 c4659a0, boolean z14) {
        int iM49589J;
        int iMo22582m;
        if (mo49555k() || !this.f61188i) {
            int iMo22582m2 = i14 - this.f61196q.mo22582m();
            if (iMo22582m2 <= 0) {
                return 0;
            }
            iM49589J = -m49589J(iMo22582m2, c4685w, c4659a0);
        } else {
            int iMo22578i = this.f61196q.mo22578i() - i14;
            if (iMo22578i <= 0) {
                return 0;
            }
            iM49589J = m49589J(-iMo22578i, c4685w, c4659a0);
        }
        int i15 = i14 + iM49589J;
        if (!z14 || (iMo22582m = i15 - this.f61196q.mo22582m()) <= 0) {
            return iM49589J;
        }
        this.f61196q.mo22587r(-iMo22582m);
        return iM49589J - iMo22582m;
    }

    /* renamed from: g0 */
    public final void m49612g0(C18782b c18782b, boolean z14, boolean z15) {
        if (z15) {
            m49599T();
        } else {
            this.f61194o.f61226b = false;
        }
        if (mo49555k() || !this.f61188i) {
            this.f61194o.f61225a = c18782b.f61219c - this.f61196q.mo22582m();
        } else {
            this.f61194o.f61225a = (this.f61180A.getWidth() - c18782b.f61219c) - this.f61196q.mo22582m();
        }
        this.f61194o.f61228d = c18782b.f61217a;
        this.f61194o.f61232h = 1;
        this.f61194o.f61233i = -1;
        this.f61194o.f61229e = c18782b.f61219c;
        this.f61194o.f61230f = Integer.MIN_VALUE;
        this.f61194o.f61227c = c18782b.f61218b;
        if (!z14 || c18782b.f61218b <= 0 || this.f61190k.size() <= c18782b.f61218b) {
            return;
        }
        C18786b c18786b = this.f61190k.get(c18782b.f61218b);
        C18783c.m49669m(this.f61194o);
        C18783c.m49678v(this.f61194o, c18786b.m49685b());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public RecyclerView.C4679q generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public RecyclerView.C4679q generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new LayoutParams(context, attributeSet);
    }

    @Override // com.google.android.flexbox.InterfaceC18785a
    public int getAlignContent() {
        return 5;
    }

    @Override // com.google.android.flexbox.InterfaceC18785a
    public int getAlignItems() {
        return this.f61186g;
    }

    public final View getChildClosestToStart() {
        return getChildAt(0);
    }

    @Override // com.google.android.flexbox.InterfaceC18785a
    public int getFlexDirection() {
        return this.f61183d;
    }

    @Override // com.google.android.flexbox.InterfaceC18785a
    public int getFlexItemCount() {
        return this.f61193n.m22199b();
    }

    @Override // com.google.android.flexbox.InterfaceC18785a
    public List<C18786b> getFlexLinesInternal() {
        return this.f61190k;
    }

    @Override // com.google.android.flexbox.InterfaceC18785a
    public int getFlexWrap() {
        return this.f61184e;
    }

    @Override // com.google.android.flexbox.InterfaceC18785a
    public int getLargestMainSize() {
        if (this.f61190k.size() == 0) {
            return 0;
        }
        int size = this.f61190k.size();
        int iMax = Integer.MIN_VALUE;
        for (int i14 = 0; i14 < size; i14++) {
            iMax = Math.max(iMax, this.f61190k.get(i14).f61239e);
        }
        return iMax;
    }

    @Override // com.google.android.flexbox.InterfaceC18785a
    public int getMaxLine() {
        return this.f61187h;
    }

    @Override // com.google.android.flexbox.InterfaceC18785a
    public int getSumOfCrossSize() {
        int size = this.f61190k.size();
        int i14 = 0;
        for (int i15 = 0; i15 < size; i15++) {
            i14 += this.f61190k.get(i15).f61241g;
        }
        return i14;
    }

    @Override // com.google.android.flexbox.InterfaceC18785a
    /* renamed from: h */
    public int mo49552h(int i14, int i15, int i16) {
        return RecyclerView.AbstractC4678p.getChildMeasureSpec(getWidth(), getWidthMode(), i15, i16, canScrollHorizontally());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public boolean isAutoMeasureEnabled() {
        return true;
    }

    @Override // com.google.android.flexbox.InterfaceC18785a
    /* renamed from: j */
    public void mo49554j(int i14, View view) {
        this.f61204y.put(i14, view);
    }

    @Override // com.google.android.flexbox.InterfaceC18785a
    /* renamed from: k */
    public boolean mo49555k() {
        int i14 = this.f61183d;
        return i14 == 0 || i14 == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public void onAdapterChanged(RecyclerView.AbstractC4670h abstractC4670h, RecyclerView.AbstractC4670h abstractC4670h2) {
        removeAllViews();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        this.f61180A = (View) recyclerView.getParent();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.C4685w c4685w) {
        super.onDetachedFromWindow(recyclerView, c4685w);
        if (this.f61203x) {
            removeAndRecycleAllViews(c4685w);
            c4685w.m22301c();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public void onItemsAdded(@NonNull RecyclerView recyclerView, int i14, int i15) {
        super.onItemsAdded(recyclerView, i14, i15);
        m49608c0(i14);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public void onItemsMoved(@NonNull RecyclerView recyclerView, int i14, int i15, int i16) {
        super.onItemsMoved(recyclerView, i14, i15, i16);
        m49608c0(Math.min(i14, i15));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public void onItemsRemoved(@NonNull RecyclerView recyclerView, int i14, int i15) {
        super.onItemsRemoved(recyclerView, i14, i15);
        m49608c0(i14);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public void onItemsUpdated(@NonNull RecyclerView recyclerView, int i14, int i15, Object obj) {
        super.onItemsUpdated(recyclerView, i14, i15, obj);
        m49608c0(i14);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public void onLayoutChildren(RecyclerView.C4685w c4685w, RecyclerView.C4659a0 c4659a0) {
        int i14;
        int i15;
        this.f61192m = c4685w;
        this.f61193n = c4659a0;
        int iM22199b = c4659a0.m22199b();
        if (iM22199b == 0 && c4659a0.m22202e()) {
            return;
        }
        m49600U();
        m49616v();
        ensureLayoutState();
        this.f61191l.m49733t(iM22199b);
        this.f61191l.m49734u(iM22199b);
        this.f61191l.m49732s(iM22199b);
        this.f61194o.f61234j = false;
        SavedState savedState = this.f61198s;
        if (savedState != null && savedState.m49630g(iM22199b)) {
            this.f61199t = this.f61198s.f61215d;
        }
        if (!this.f61195p.f61222f || this.f61199t != -1 || this.f61198s != null) {
            this.f61195p.m49653t();
            m49607b0(c4659a0, this.f61195p);
            this.f61195p.f61222f = true;
        }
        detachAndScrapAttachedViews(c4685w);
        if (this.f61195p.f61221e) {
            m49612g0(this.f61195p, false, true);
        } else {
            m49611f0(this.f61195p, false, true);
        }
        m49609d0(iM22199b);
        m49617w(c4685w, c4659a0, this.f61194o);
        if (this.f61195p.f61221e) {
            i15 = this.f61194o.f61229e;
            m49611f0(this.f61195p, true, false);
            m49617w(c4685w, c4659a0, this.f61194o);
            i14 = this.f61194o.f61229e;
        } else {
            i14 = this.f61194o.f61229e;
            m49612g0(this.f61195p, true, false);
            m49617w(c4685w, c4659a0, this.f61194o);
            i15 = this.f61194o.f61229e;
        }
        if (getChildCount() > 0) {
            if (this.f61195p.f61221e) {
                fixLayoutStartGap(i15 + fixLayoutEndGap(i14, c4685w, c4659a0, true), c4685w, c4659a0, false);
            } else {
                fixLayoutEndGap(i14 + fixLayoutStartGap(i15, c4685w, c4659a0, true), c4685w, c4659a0, false);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public void onLayoutCompleted(RecyclerView.C4659a0 c4659a0) {
        super.onLayoutCompleted(c4659a0);
        this.f61198s = null;
        this.f61199t = -1;
        this.f61200u = Integer.MIN_VALUE;
        this.f61181B = -1;
        this.f61195p.m49653t();
        this.f61204y.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            this.f61198s = (SavedState) parcelable;
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public Parcelable onSaveInstanceState() {
        if (this.f61198s != null) {
            return new SavedState(this.f61198s);
        }
        SavedState savedState = new SavedState();
        if (getChildCount() <= 0) {
            savedState.m49631h();
            return savedState;
        }
        View childClosestToStart = getChildClosestToStart();
        savedState.f61215d = getPosition(childClosestToStart);
        savedState.f61216e = this.f61196q.mo22576g(childClosestToStart) - this.f61196q.mo22582m();
        return savedState;
    }

    public final void recycleChildren(RecyclerView.C4685w c4685w, int i14, int i15) {
        while (i15 >= i14) {
            removeAndRecycleViewAt(i15, c4685w);
            i15--;
        }
    }

    /* renamed from: s */
    public final boolean m49613s(View view, int i14) {
        return (mo49555k() || !this.f61188i) ? this.f61196q.mo22576g(view) >= this.f61196q.mo22577h() - i14 : this.f61196q.mo22573d(view) <= i14;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public int scrollHorizontallyBy(int i14, RecyclerView.C4685w c4685w, RecyclerView.C4659a0 c4659a0) {
        if (!mo49555k() || this.f61184e == 0) {
            int iM49589J = m49589J(i14, c4685w, c4659a0);
            this.f61204y.clear();
            return iM49589J;
        }
        int iM49590K = m49590K(i14);
        C18782b.m49645l(this.f61195p, iM49590K);
        this.f61197r.mo22587r(-iM49590K);
        return iM49590K;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public void scrollToPosition(int i14) {
        this.f61199t = i14;
        this.f61200u = Integer.MIN_VALUE;
        SavedState savedState = this.f61198s;
        if (savedState != null) {
            savedState.m49631h();
        }
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public int scrollVerticallyBy(int i14, RecyclerView.C4685w c4685w, RecyclerView.C4659a0 c4659a0) {
        if (mo49555k() || (this.f61184e == 0 && !mo49555k())) {
            int iM49589J = m49589J(i14, c4685w, c4659a0);
            this.f61204y.clear();
            return iM49589J;
        }
        int iM49590K = m49590K(i14);
        C18782b.m49645l(this.f61195p, iM49590K);
        this.f61197r.mo22587r(-iM49590K);
        return iM49590K;
    }

    @Override // com.google.android.flexbox.InterfaceC18785a
    public void setFlexLines(List<C18786b> list) {
        this.f61190k = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.C4659a0 c4659a0, int i14) {
        C4707m c4707m = new C4707m(recyclerView.getContext());
        c4707m.setTargetPosition(i14);
        startSmoothScroll(c4707m);
    }

    /* renamed from: t */
    public final boolean m49614t(View view, int i14) {
        return (mo49555k() || !this.f61188i) ? this.f61196q.mo22573d(view) <= i14 : this.f61196q.mo22577h() - this.f61196q.mo22576g(view) <= i14;
    }

    /* renamed from: u */
    public final void m49615u() {
        this.f61190k.clear();
        this.f61195p.m49653t();
        this.f61195p.f61220d = 0;
    }

    /* renamed from: v */
    public final void m49616v() {
        if (this.f61196q != null) {
            return;
        }
        if (mo49555k()) {
            if (this.f61184e == 0) {
                this.f61196q = AbstractC4711q.m22570a(this);
                this.f61197r = AbstractC4711q.m22572c(this);
                return;
            } else {
                this.f61196q = AbstractC4711q.m22572c(this);
                this.f61197r = AbstractC4711q.m22570a(this);
                return;
            }
        }
        if (this.f61184e == 0) {
            this.f61196q = AbstractC4711q.m22572c(this);
            this.f61197r = AbstractC4711q.m22570a(this);
        } else {
            this.f61196q = AbstractC4711q.m22570a(this);
            this.f61197r = AbstractC4711q.m22572c(this);
        }
    }

    /* renamed from: w */
    public final int m49617w(RecyclerView.C4685w c4685w, RecyclerView.C4659a0 c4659a0, C18783c c18783c) {
        if (c18783c.f61230f != Integer.MIN_VALUE) {
            if (c18783c.f61225a < 0) {
                C18783c.m49673q(c18783c, c18783c.f61225a);
            }
            m49596Q(c4685w, c18783c);
        }
        int i14 = c18783c.f61225a;
        int iM49684a = c18783c.f61225a;
        boolean zMo49555k = mo49555k();
        int iM49593N = 0;
        while (true) {
            if ((iM49684a <= 0 && !this.f61194o.f61226b) || !c18783c.m49683D(c4659a0, this.f61190k)) {
                break;
            }
            C18786b c18786b = this.f61190k.get(c18783c.f61227c);
            c18783c.f61228d = c18786b.f61249o;
            iM49593N += m49593N(c18786b, c18783c);
            if (zMo49555k || !this.f61188i) {
                C18783c.m49659c(c18783c, c18786b.m49684a() * c18783c.f61233i);
            } else {
                C18783c.m49660d(c18783c, c18786b.m49684a() * c18783c.f61233i);
            }
            iM49684a -= c18786b.m49684a();
        }
        C18783c.m49665i(c18783c, iM49593N);
        if (c18783c.f61230f != Integer.MIN_VALUE) {
            C18783c.m49673q(c18783c, iM49593N);
            if (c18783c.f61225a < 0) {
                C18783c.m49673q(c18783c, c18783c.f61225a);
            }
            m49596Q(c4685w, c18783c);
        }
        return i14 - c18783c.f61225a;
    }

    /* renamed from: x */
    public final View m49618x(int i14) {
        View viewM49582C = m49582C(0, getChildCount(), i14);
        if (viewM49582C == null) {
            return null;
        }
        int i15 = this.f61191l.f61255c[getPosition(viewM49582C)];
        if (i15 == -1) {
            return null;
        }
        return m49619y(viewM49582C, this.f61190k.get(i15));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003b  */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View m49619y(android.view.View r6, com.google.android.flexbox.C18786b r7) {
        /*
            r5 = this;
            boolean r0 = r5.mo49555k()
            int r7 = r7.f61242h
            r1 = 1
        L7:
            if (r1 >= r7) goto L3f
            android.view.View r2 = r5.getChildAt(r1)
            if (r2 == 0) goto L3c
            int r3 = r2.getVisibility()
            r4 = 8
            if (r3 != r4) goto L18
            goto L3c
        L18:
            boolean r3 = r5.f61188i
            if (r3 == 0) goto L2d
            if (r0 != 0) goto L2d
            androidx.recyclerview.widget.q r3 = r5.f61196q
            int r3 = r3.mo22573d(r6)
            androidx.recyclerview.widget.q r4 = r5.f61196q
            int r4 = r4.mo22573d(r2)
            if (r3 >= r4) goto L3c
            goto L3b
        L2d:
            androidx.recyclerview.widget.q r3 = r5.f61196q
            int r3 = r3.mo22576g(r6)
            androidx.recyclerview.widget.q r4 = r5.f61196q
            int r4 = r4.mo22576g(r2)
            if (r3 <= r4) goto L3c
        L3b:
            r6 = r2
        L3c:
            int r1 = r1 + 1
            goto L7
        L3f:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayoutManager.m49619y(android.view.View, com.google.android.flexbox.b):android.view.View");
    }

    /* renamed from: z */
    public final View m49620z(int i14) {
        View viewM49582C = m49582C(getChildCount() - 1, -1, i14);
        if (viewM49582C == null) {
            return null;
        }
        return m49580A(viewM49582C, this.f61190k.get(this.f61191l.f61255c[getPosition(viewM49582C)]));
    }

    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new C18780a();

        /* renamed from: d */
        public int f61215d;

        /* renamed from: e */
        public int f61216e;

        /* renamed from: com.google.android.flexbox.FlexboxLayoutManager$SavedState$a */
        public class C18780a implements Parcelable.Creator<SavedState> {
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

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        /* renamed from: g */
        public final boolean m49630g(int i14) {
            int i15 = this.f61215d;
            return i15 >= 0 && i15 < i14;
        }

        /* renamed from: h */
        public final void m49631h() {
            this.f61215d = -1;
        }

        @NonNull
        public String toString() {
            return "SavedState{mAnchorPosition=" + this.f61215d + ", mAnchorOffset=" + this.f61216e + '}';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i14) {
            parcel.writeInt(this.f61215d);
            parcel.writeInt(this.f61216e);
        }

        public SavedState() {
        }

        public SavedState(Parcel parcel) {
            this.f61215d = parcel.readInt();
            this.f61216e = parcel.readInt();
        }

        public SavedState(SavedState savedState) {
            this.f61215d = savedState.f61215d;
            this.f61216e = savedState.f61216e;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public void onItemsUpdated(@NonNull RecyclerView recyclerView, int i14, int i15) {
        super.onItemsUpdated(recyclerView, i14, i15);
        m49608c0(i14);
    }

    public static class LayoutParams extends RecyclerView.C4679q implements FlexItem {
        public static final Parcelable.Creator<LayoutParams> CREATOR = new C18779a();

        /* renamed from: h */
        public float f61206h;

        /* renamed from: i */
        public float f61207i;

        /* renamed from: j */
        public int f61208j;

        /* renamed from: k */
        public float f61209k;

        /* renamed from: l */
        public int f61210l;

        /* renamed from: m */
        public int f61211m;

        /* renamed from: n */
        public int f61212n;

        /* renamed from: o */
        public int f61213o;

        /* renamed from: p */
        public boolean f61214p;

        /* renamed from: com.google.android.flexbox.FlexboxLayoutManager$LayoutParams$a */
        public class C18779a implements Parcelable.Creator<LayoutParams> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public LayoutParams createFromParcel(Parcel parcel) {
                return new LayoutParams(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public LayoutParams[] newArray(int i14) {
                return new LayoutParams[i14];
            }
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f61206h = 0.0f;
            this.f61207i = 1.0f;
            this.f61208j = -1;
            this.f61209k = -1.0f;
            this.f61212n = 16777215;
            this.f61213o = 16777215;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: J0 */
        public void mo49530J0(int i14) {
            this.f61210l = i14;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: K0 */
        public int mo49531K0() {
            return ((ViewGroup.MarginLayoutParams) this).leftMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: Q */
        public int mo49532Q() {
            return this.f61208j;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: W0 */
        public int mo49533W0() {
            return ((ViewGroup.MarginLayoutParams) this).rightMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: Y */
        public float mo49534Y() {
            return this.f61207i;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: Z0 */
        public int mo49535Z0() {
            return this.f61213o;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        /* renamed from: e */
        public void m49621e(float f14) {
            this.f61206h = f14;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getHeight() {
            return ((ViewGroup.MarginLayoutParams) this).height;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMinHeight() {
            return this.f61211m;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getOrder() {
            return 1;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getWidth() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: k0 */
        public void mo49536k0(int i14) {
            this.f61211m = i14;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: m */
        public int mo49537m() {
            return this.f61210l;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: m0 */
        public float mo49538m0() {
            return this.f61206h;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: n0 */
        public float mo49539n0() {
            return this.f61209k;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: q0 */
        public boolean mo49540q0() {
            return this.f61214p;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: v */
        public int mo49541v() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: w0 */
        public int mo49542w0() {
            return this.f61212n;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i14) {
            parcel.writeFloat(this.f61206h);
            parcel.writeFloat(this.f61207i);
            parcel.writeInt(this.f61208j);
            parcel.writeFloat(this.f61209k);
            parcel.writeInt(this.f61210l);
            parcel.writeInt(this.f61211m);
            parcel.writeInt(this.f61212n);
            parcel.writeInt(this.f61213o);
            parcel.writeByte(this.f61214p ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: y */
        public int mo49543y() {
            return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
        }

        public LayoutParams(int i14, int i15) {
            super(i14, i15);
            this.f61206h = 0.0f;
            this.f61207i = 1.0f;
            this.f61208j = -1;
            this.f61209k = -1.0f;
            this.f61212n = 16777215;
            this.f61213o = 16777215;
        }

        public LayoutParams(Parcel parcel) {
            super(-2, -2);
            this.f61206h = 0.0f;
            this.f61207i = 1.0f;
            this.f61208j = -1;
            this.f61209k = -1.0f;
            this.f61212n = 16777215;
            this.f61213o = 16777215;
            this.f61206h = parcel.readFloat();
            this.f61207i = parcel.readFloat();
            this.f61208j = parcel.readInt();
            this.f61209k = parcel.readFloat();
            this.f61210l = parcel.readInt();
            this.f61211m = parcel.readInt();
            this.f61212n = parcel.readInt();
            this.f61213o = parcel.readInt();
            this.f61214p = parcel.readByte() != 0;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).leftMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).rightMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).topMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).height = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).width = parcel.readInt();
        }
    }

    public FlexboxLayoutManager(Context context, AttributeSet attributeSet, int i14, int i15) {
        RecyclerView.AbstractC4678p.d properties = RecyclerView.AbstractC4678p.getProperties(context, attributeSet, i14, i15);
        int i16 = properties.f25756a;
        if (i16 != 0) {
            if (i16 == 1) {
                if (properties.f25758c) {
                    m49602W(3);
                } else {
                    m49602W(2);
                }
            }
        } else if (properties.f25758c) {
            m49602W(1);
        } else {
            m49602W(0);
        }
        m49603X(1);
        m49601V(4);
        this.f61205z = context;
    }

    @Override // com.google.android.flexbox.InterfaceC18785a
    /* renamed from: i */
    public void mo49553i(C18786b c18786b) {
    }
}
