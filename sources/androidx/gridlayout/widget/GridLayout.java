package androidx.gridlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.LogPrinter;
import android.util.Pair;
import android.util.Printer;
import android.view.View;
import android.view.ViewGroup;
import androidx.gridlayout.C4049R;
import androidx.legacy.widget.Space;
import com.expedia.bookings.androidcommon.mojo.LayoutFlexConstants;
import com.expedia.flights.shared.FlightsConstants;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p423m3.C46023c1;
import p423m3.C46043h1;

/* loaded from: classes.dex */
public class GridLayout extends ViewGroup {
    public static final int ALIGN_BOUNDS = 0;
    public static final int ALIGN_MARGINS = 1;
    public static final AbstractC4058i BASELINE;
    public static final AbstractC4058i BOTTOM;
    static final int CAN_STRETCH = 2;
    public static final AbstractC4058i CENTER;
    private static final int DEFAULT_ALIGNMENT_MODE = 1;
    static final int DEFAULT_CONTAINER_MARGIN = 0;
    private static final int DEFAULT_COUNT = Integer.MIN_VALUE;
    static final boolean DEFAULT_ORDER_PRESERVED = true;
    private static final int DEFAULT_ORIENTATION = 0;
    private static final boolean DEFAULT_USE_DEFAULT_MARGINS = false;
    public static final AbstractC4058i END;
    public static final AbstractC4058i FILL;
    public static final int HORIZONTAL = 0;
    static final int INFLEXIBLE = 0;
    private static final AbstractC4058i LEADING;
    public static final AbstractC4058i LEFT;
    static final int MAX_SIZE = 100000;
    public static final AbstractC4058i RIGHT;
    public static final AbstractC4058i START;
    public static final AbstractC4058i TOP;
    private static final AbstractC4058i TRAILING;
    public static final int UNDEFINED = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH = 0;
    public static final int VERTICAL = 1;
    int mAlignmentMode;
    int mDefaultGap;
    final C4061l mHorizontalAxis;
    int mLastLayoutParamsHashCode;
    int mOrientation;
    Printer mPrinter;
    boolean mUseDefaultMargins;
    final C4061l mVerticalAxis;
    static final Printer LOG_PRINTER = new LogPrinter(3, GridLayout.class.getName());
    static final Printer NO_PRINTER = new C4050a();
    private static final int ORIENTATION = C4049R.styleable.GridLayout_orientation;
    private static final int ROW_COUNT = C4049R.styleable.GridLayout_rowCount;
    private static final int COLUMN_COUNT = C4049R.styleable.GridLayout_columnCount;
    private static final int USE_DEFAULT_MARGINS = C4049R.styleable.GridLayout_useDefaultMargins;
    private static final int ALIGNMENT_MODE = C4049R.styleable.GridLayout_alignmentMode;
    private static final int ROW_ORDER_PRESERVED = C4049R.styleable.GridLayout_rowOrderPreserved;
    private static final int COLUMN_ORDER_PRESERVED = C4049R.styleable.GridLayout_columnOrderPreserved;
    static final AbstractC4058i UNDEFINED_ALIGNMENT = new C4051b();

    /* renamed from: androidx.gridlayout.widget.GridLayout$b */
    public static class C4051b extends AbstractC4058i {
        @Override // androidx.gridlayout.widget.GridLayout.AbstractC4058i
        /* renamed from: a */
        public int mo18544a(View view, int i14, int i15) {
            return Integer.MIN_VALUE;
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC4058i
        /* renamed from: c */
        public String mo18545c() {
            return "UNDEFINED";
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC4058i
        /* renamed from: d */
        public int mo18546d(View view, int i14) {
            return Integer.MIN_VALUE;
        }
    }

    /* renamed from: androidx.gridlayout.widget.GridLayout$c */
    public static class C4052c extends AbstractC4058i {
        @Override // androidx.gridlayout.widget.GridLayout.AbstractC4058i
        /* renamed from: a */
        public int mo18544a(View view, int i14, int i15) {
            return 0;
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC4058i
        /* renamed from: c */
        public String mo18545c() {
            return "LEADING";
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC4058i
        /* renamed from: d */
        public int mo18546d(View view, int i14) {
            return 0;
        }
    }

    /* renamed from: androidx.gridlayout.widget.GridLayout$e */
    public static class C4054e extends AbstractC4058i {

        /* renamed from: a */
        public final /* synthetic */ AbstractC4058i f22361a;

        /* renamed from: b */
        public final /* synthetic */ AbstractC4058i f22362b;

        public C4054e(AbstractC4058i abstractC4058i, AbstractC4058i abstractC4058i2) {
            this.f22361a = abstractC4058i;
            this.f22362b = abstractC4058i2;
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC4058i
        /* renamed from: a */
        public int mo18544a(View view, int i14, int i15) {
            return (C46023c1.m145044z(view) == 1 ? this.f22362b : this.f22361a).mo18544a(view, i14, i15);
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC4058i
        /* renamed from: c */
        public String mo18545c() {
            return "SWITCHING[L:" + this.f22361a.mo18545c() + ", R:" + this.f22362b.mo18545c() + "]";
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC4058i
        /* renamed from: d */
        public int mo18546d(View view, int i14) {
            return (C46023c1.m145044z(view) == 1 ? this.f22362b : this.f22361a).mo18546d(view, i14);
        }
    }

    /* renamed from: androidx.gridlayout.widget.GridLayout$f */
    public static class C4055f extends AbstractC4058i {
        @Override // androidx.gridlayout.widget.GridLayout.AbstractC4058i
        /* renamed from: a */
        public int mo18544a(View view, int i14, int i15) {
            return i14 >> 1;
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC4058i
        /* renamed from: c */
        public String mo18545c() {
            return "CENTER";
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC4058i
        /* renamed from: d */
        public int mo18546d(View view, int i14) {
            return i14 >> 1;
        }
    }

    /* renamed from: androidx.gridlayout.widget.GridLayout$g */
    public static class C4056g extends AbstractC4058i {

        /* renamed from: androidx.gridlayout.widget.GridLayout$g$a */
        public class a extends C4062m {

            /* renamed from: d */
            public int f22363d;

            public a() {
            }

            @Override // androidx.gridlayout.widget.GridLayout.C4062m
            /* renamed from: a */
            public int mo18548a(GridLayout gridLayout, View view, AbstractC4058i abstractC4058i, int i14, boolean z14) {
                return Math.max(0, super.mo18548a(gridLayout, view, abstractC4058i, i14, z14));
            }

            @Override // androidx.gridlayout.widget.GridLayout.C4062m
            /* renamed from: b */
            public void mo18549b(int i14, int i15) {
                super.mo18549b(i14, i15);
                this.f22363d = Math.max(this.f22363d, i14 + i15);
            }

            @Override // androidx.gridlayout.widget.GridLayout.C4062m
            /* renamed from: d */
            public void mo18550d() {
                super.mo18550d();
                this.f22363d = Integer.MIN_VALUE;
            }

            @Override // androidx.gridlayout.widget.GridLayout.C4062m
            /* renamed from: e */
            public int mo18551e(boolean z14) {
                return Math.max(super.mo18551e(z14), this.f22363d);
            }
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC4058i
        /* renamed from: a */
        public int mo18544a(View view, int i14, int i15) {
            if (view.getVisibility() == 8) {
                return 0;
            }
            int baseline = view.getBaseline();
            if (baseline == -1) {
                return Integer.MIN_VALUE;
            }
            return baseline;
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC4058i
        /* renamed from: b */
        public C4062m mo18547b() {
            return new a();
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC4058i
        /* renamed from: c */
        public String mo18545c() {
            return "BASELINE";
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC4058i
        /* renamed from: d */
        public int mo18546d(View view, int i14) {
            return 0;
        }
    }

    /* renamed from: androidx.gridlayout.widget.GridLayout$j */
    public static final class C4059j {

        /* renamed from: a */
        public final C4063n f22365a;

        /* renamed from: b */
        public final C4065p f22366b;

        /* renamed from: c */
        public boolean f22367c = true;

        public C4059j(C4063n c4063n, C4065p c4065p) {
            this.f22365a = c4063n;
            this.f22366b = c4065p;
        }

        public String toString() {
            StringBuilder sb4 = new StringBuilder();
            sb4.append(this.f22365a);
            sb4.append(" ");
            sb4.append(!this.f22367c ? "+>" : "->");
            sb4.append(" ");
            sb4.append(this.f22366b);
            return sb4.toString();
        }
    }

    /* renamed from: androidx.gridlayout.widget.GridLayout$k */
    public static final class C4060k<K, V> extends ArrayList<Pair<K, V>> {

        /* renamed from: d */
        public final Class<K> f22368d;

        /* renamed from: e */
        public final Class<V> f22369e;

        public C4060k(Class<K> cls, Class<V> cls2) {
            this.f22368d = cls;
            this.f22369e = cls2;
        }

        /* renamed from: i */
        public static <K, V> C4060k<K, V> m18553i(Class<K> cls, Class<V> cls2) {
            return new C4060k<>(cls, cls2);
        }

        /* renamed from: j */
        public C4066q<K, V> m18554j() {
            int size = size();
            Object[] objArr = (Object[]) Array.newInstance((Class<?>) this.f22368d, size);
            Object[] objArr2 = (Object[]) Array.newInstance((Class<?>) this.f22369e, size);
            for (int i14 = 0; i14 < size; i14++) {
                objArr[i14] = get(i14).first;
                objArr2[i14] = get(i14).second;
            }
            return new C4066q<>(objArr, objArr2);
        }

        /* renamed from: l */
        public void m18555l(K k14, V v14) {
            add(Pair.create(k14, v14));
        }
    }

    /* renamed from: androidx.gridlayout.widget.GridLayout$l */
    public final class C4061l {

        /* renamed from: a */
        public final boolean f22370a;

        /* renamed from: d */
        public C4066q<C4067r, C4062m> f22373d;

        /* renamed from: f */
        public C4066q<C4063n, C4065p> f22375f;

        /* renamed from: h */
        public C4066q<C4063n, C4065p> f22377h;

        /* renamed from: j */
        public int[] f22379j;

        /* renamed from: l */
        public int[] f22381l;

        /* renamed from: n */
        public C4059j[] f22383n;

        /* renamed from: p */
        public int[] f22385p;

        /* renamed from: r */
        public boolean f22387r;

        /* renamed from: t */
        public int[] f22389t;

        /* renamed from: b */
        public int f22371b = Integer.MIN_VALUE;

        /* renamed from: c */
        public int f22372c = Integer.MIN_VALUE;

        /* renamed from: e */
        public boolean f22374e = false;

        /* renamed from: g */
        public boolean f22376g = false;

        /* renamed from: i */
        public boolean f22378i = false;

        /* renamed from: k */
        public boolean f22380k = false;

        /* renamed from: m */
        public boolean f22382m = false;

        /* renamed from: o */
        public boolean f22384o = false;

        /* renamed from: q */
        public boolean f22386q = false;

        /* renamed from: s */
        public boolean f22388s = false;

        /* renamed from: u */
        public boolean f22390u = true;

        /* renamed from: v */
        public C4065p f22391v = new C4065p(0);

        /* renamed from: w */
        public C4065p f22392w = new C4065p(-100000);

        /* renamed from: androidx.gridlayout.widget.GridLayout$l$a */
        public class a {

            /* renamed from: a */
            public C4059j[] f22394a;

            /* renamed from: b */
            public int f22395b;

            /* renamed from: c */
            public C4059j[][] f22396c;

            /* renamed from: d */
            public int[] f22397d;

            /* renamed from: e */
            public final /* synthetic */ C4059j[] f22398e;

            public a(C4059j[] c4059jArr) {
                this.f22398e = c4059jArr;
                this.f22394a = new C4059j[c4059jArr.length];
                this.f22395b = r0.length - 1;
                this.f22396c = C4061l.this.m18602z(c4059jArr);
                this.f22397d = new int[C4061l.this.m18592p() + 1];
            }

            /* renamed from: a */
            public C4059j[] m18603a() {
                int length = this.f22396c.length;
                for (int i14 = 0; i14 < length; i14++) {
                    m18604b(i14);
                }
                return this.f22394a;
            }

            /* renamed from: b */
            public void m18604b(int i14) {
                int[] iArr = this.f22397d;
                if (iArr[i14] != 0) {
                    return;
                }
                iArr[i14] = 1;
                for (C4059j c4059j : this.f22396c[i14]) {
                    m18604b(c4059j.f22365a.f22404b);
                    C4059j[] c4059jArr = this.f22394a;
                    int i15 = this.f22395b;
                    this.f22395b = i15 - 1;
                    c4059jArr[i15] = c4059j;
                }
                this.f22397d[i14] = 2;
            }
        }

        public C4061l(boolean z14) {
            this.f22370a = z14;
        }

        /* renamed from: A */
        public final boolean m18556A() {
            if (!this.f22388s) {
                this.f22387r = m18583g();
                this.f22388s = true;
            }
            return this.f22387r;
        }

        /* renamed from: B */
        public final void m18557B(List<C4059j> list, C4063n c4063n, C4065p c4065p) {
            m18558C(list, c4063n, c4065p, true);
        }

        /* renamed from: C */
        public final void m18558C(List<C4059j> list, C4063n c4063n, C4065p c4065p, boolean z14) {
            if (c4063n.m18607b() == 0) {
                return;
            }
            if (z14) {
                Iterator<C4059j> it = list.iterator();
                while (it.hasNext()) {
                    if (it.next().f22365a.equals(c4063n)) {
                        return;
                    }
                }
            }
            list.add(new C4059j(c4063n, c4065p));
        }

        /* renamed from: D */
        public final void m18559D(int[] iArr) {
            Arrays.fill(iArr, 0);
        }

        /* renamed from: E */
        public void m18560E() {
            this.f22372c = Integer.MIN_VALUE;
            this.f22373d = null;
            this.f22375f = null;
            this.f22377h = null;
            this.f22379j = null;
            this.f22381l = null;
            this.f22383n = null;
            this.f22385p = null;
            this.f22389t = null;
            this.f22388s = false;
            m18561F();
        }

        /* renamed from: F */
        public void m18561F() {
            this.f22374e = false;
            this.f22376g = false;
            this.f22378i = false;
            this.f22380k = false;
            this.f22382m = false;
            this.f22384o = false;
            this.f22386q = false;
        }

        /* renamed from: G */
        public boolean m18562G() {
            return this.f22390u;
        }

        /* renamed from: H */
        public void m18563H(int i14) {
            m18568M(i14, i14);
            m18597u();
        }

        /* renamed from: I */
        public final void m18564I(String str, C4059j[] c4059jArr, boolean[] zArr) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (int i14 = 0; i14 < c4059jArr.length; i14++) {
                C4059j c4059j = c4059jArr[i14];
                if (zArr[i14]) {
                    arrayList.add(c4059j);
                }
                if (!c4059j.f22367c) {
                    arrayList2.add(c4059j);
                }
            }
            GridLayout.this.mPrinter.println(str + " constraints: " + m18578b(arrayList) + " are inconsistent; permanently removing: " + m18578b(arrayList2) + ". ");
        }

        /* renamed from: J */
        public final boolean m18565J(int[] iArr, C4059j c4059j) {
            if (!c4059j.f22367c) {
                return false;
            }
            C4063n c4063n = c4059j.f22365a;
            int i14 = c4063n.f22403a;
            int i15 = c4063n.f22404b;
            int i16 = iArr[i14] + c4059j.f22366b.f22421a;
            if (i16 <= iArr[i15]) {
                return false;
            }
            iArr[i15] = i16;
            return true;
        }

        /* renamed from: K */
        public void m18566K(int i14) {
            if (i14 != Integer.MIN_VALUE && i14 < m18598v()) {
                StringBuilder sb4 = new StringBuilder();
                sb4.append(this.f22370a ? LayoutFlexConstants.DIR_VERTICAL : "row");
                sb4.append("Count must be greater than or equal to the maximum of all grid indices ");
                sb4.append("(and spans) defined in the LayoutParams of each child");
                GridLayout.handleInvalidParams(sb4.toString());
            }
            this.f22371b = i14;
        }

        /* renamed from: L */
        public void m18567L(boolean z14) {
            this.f22390u = z14;
            m18560E();
        }

        /* renamed from: M */
        public final void m18568M(int i14, int i15) {
            this.f22391v.f22421a = i14;
            this.f22392w.f22421a = -i15;
            this.f22386q = false;
        }

        /* renamed from: N */
        public final void m18569N(int i14, float f14) {
            Arrays.fill(this.f22389t, 0);
            int childCount = GridLayout.this.getChildCount();
            for (int i15 = 0; i15 < childCount; i15++) {
                View childAt = GridLayout.this.getChildAt(i15);
                if (childAt.getVisibility() != 8) {
                    C4064o layoutParams = GridLayout.this.getLayoutParams(childAt);
                    float f15 = (this.f22370a ? layoutParams.f22420b : layoutParams.f22419a).f22429d;
                    if (f15 != 0.0f) {
                        int iRound = Math.round((i14 * f15) / f14);
                        this.f22389t[i15] = iRound;
                        i14 -= iRound;
                        f14 -= f15;
                    }
                }
            }
        }

        /* renamed from: O */
        public final int m18570O(int[] iArr) {
            return iArr[m18592p()];
        }

        /* renamed from: P */
        public final boolean m18571P(int[] iArr) {
            return m18572Q(m18590n(), iArr);
        }

        /* renamed from: Q */
        public final boolean m18572Q(C4059j[] c4059jArr, int[] iArr) {
            return m18573R(c4059jArr, iArr, true);
        }

        /* renamed from: R */
        public final boolean m18573R(C4059j[] c4059jArr, int[] iArr, boolean z14) {
            String str = this.f22370a ? "horizontal" : "vertical";
            int iM18592p = m18592p() + 1;
            boolean[] zArr = null;
            for (int i14 = 0; i14 < c4059jArr.length; i14++) {
                m18559D(iArr);
                for (int i15 = 0; i15 < iM18592p; i15++) {
                    boolean zM18565J = false;
                    for (C4059j c4059j : c4059jArr) {
                        zM18565J |= m18565J(iArr, c4059j);
                    }
                    if (!zM18565J) {
                        if (zArr != null) {
                            m18564I(str, c4059jArr, zArr);
                        }
                        return true;
                    }
                }
                if (!z14) {
                    return false;
                }
                boolean[] zArr2 = new boolean[c4059jArr.length];
                for (int i16 = 0; i16 < iM18592p; i16++) {
                    int length = c4059jArr.length;
                    for (int i17 = 0; i17 < length; i17++) {
                        zArr2[i17] = zArr2[i17] | m18565J(iArr, c4059jArr[i17]);
                    }
                }
                if (i14 == 0) {
                    zArr = zArr2;
                }
                int i18 = 0;
                while (true) {
                    if (i18 >= c4059jArr.length) {
                        break;
                    }
                    if (zArr2[i18]) {
                        C4059j c4059j2 = c4059jArr[i18];
                        C4063n c4063n = c4059j2.f22365a;
                        if (c4063n.f22403a >= c4063n.f22404b) {
                            c4059j2.f22367c = false;
                            break;
                        }
                    }
                    i18++;
                }
            }
            return true;
        }

        /* renamed from: S */
        public final void m18574S(int[] iArr) {
            Arrays.fill(m18593q(), 0);
            m18571P(iArr);
            boolean z14 = true;
            int childCount = (this.f22391v.f22421a * GridLayout.this.getChildCount()) + 1;
            if (childCount < 2) {
                return;
            }
            float fM18580d = m18580d();
            int i14 = -1;
            int i15 = 0;
            while (i15 < childCount) {
                int i16 = (int) ((i15 + childCount) / 2);
                m18561F();
                m18569N(i16, fM18580d);
                boolean zM18573R = m18573R(m18590n(), iArr, false);
                if (zM18573R) {
                    i15 = i16 + 1;
                    i14 = i16;
                } else {
                    childCount = i16;
                }
                z14 = zM18573R;
            }
            if (i14 <= 0 || z14) {
                return;
            }
            m18561F();
            m18569N(i14, fM18580d);
            m18571P(iArr);
        }

        /* renamed from: T */
        public final C4059j[] m18575T(List<C4059j> list) {
            return m18576U((C4059j[]) list.toArray(new C4059j[list.size()]));
        }

        /* renamed from: U */
        public final C4059j[] m18576U(C4059j[] c4059jArr) {
            return new a(c4059jArr).m18603a();
        }

        /* renamed from: a */
        public final void m18577a(List<C4059j> list, C4066q<C4063n, C4065p> c4066q) {
            int i14 = 0;
            while (true) {
                C4063n[] c4063nArr = c4066q.f22423b;
                if (i14 >= c4063nArr.length) {
                    return;
                }
                m18558C(list, c4063nArr[i14], c4066q.f22424c[i14], false);
                i14++;
            }
        }

        /* renamed from: b */
        public final String m18578b(List<C4059j> list) {
            StringBuilder sb4;
            String str = this.f22370a ? "x" : "y";
            StringBuilder sb5 = new StringBuilder();
            boolean z14 = true;
            for (C4059j c4059j : list) {
                if (z14) {
                    z14 = false;
                } else {
                    sb5.append(", ");
                }
                C4063n c4063n = c4059j.f22365a;
                int i14 = c4063n.f22403a;
                int i15 = c4063n.f22404b;
                int i16 = c4059j.f22366b.f22421a;
                if (i14 < i15) {
                    sb4 = new StringBuilder();
                    sb4.append(str);
                    sb4.append(i15);
                    sb4.append(FlightsConstants.MINUS_OPERATOR);
                    sb4.append(str);
                    sb4.append(i14);
                    sb4.append(">=");
                } else {
                    sb4 = new StringBuilder();
                    sb4.append(str);
                    sb4.append(i14);
                    sb4.append(FlightsConstants.MINUS_OPERATOR);
                    sb4.append(str);
                    sb4.append(i15);
                    sb4.append("<=");
                    i16 = -i16;
                }
                sb4.append(i16);
                sb5.append(sb4.toString());
            }
            return sb5.toString();
        }

        /* renamed from: c */
        public final int m18579c() {
            int childCount = GridLayout.this.getChildCount();
            int iMax = -1;
            for (int i14 = 0; i14 < childCount; i14++) {
                C4064o layoutParams = GridLayout.this.getLayoutParams(GridLayout.this.getChildAt(i14));
                C4063n c4063n = (this.f22370a ? layoutParams.f22420b : layoutParams.f22419a).f22427b;
                iMax = Math.max(Math.max(Math.max(iMax, c4063n.f22403a), c4063n.f22404b), c4063n.m18607b());
            }
            if (iMax == -1) {
                return Integer.MIN_VALUE;
            }
            return iMax;
        }

        /* renamed from: d */
        public final float m18580d() {
            int childCount = GridLayout.this.getChildCount();
            float f14 = 0.0f;
            for (int i14 = 0; i14 < childCount; i14++) {
                View childAt = GridLayout.this.getChildAt(i14);
                if (childAt.getVisibility() != 8) {
                    C4064o layoutParams = GridLayout.this.getLayoutParams(childAt);
                    f14 += (this.f22370a ? layoutParams.f22420b : layoutParams.f22419a).f22429d;
                }
            }
            return f14;
        }

        /* renamed from: e */
        public final void m18581e() {
            m18594r();
            m18591o();
        }

        /* renamed from: f */
        public final void m18582f() {
            for (C4062m c4062m : this.f22373d.f22424c) {
                c4062m.mo18550d();
            }
            int childCount = GridLayout.this.getChildCount();
            for (int i14 = 0; i14 < childCount; i14++) {
                View childAt = GridLayout.this.getChildAt(i14);
                C4064o layoutParams = GridLayout.this.getLayoutParams(childAt);
                boolean z14 = this.f22370a;
                C4067r c4067r = z14 ? layoutParams.f22420b : layoutParams.f22419a;
                this.f22373d.m18615c(i14).m18605c(GridLayout.this, childAt, c4067r, this, GridLayout.this.getMeasurementIncludingMargin(childAt, z14) + (c4067r.f22429d == 0.0f ? 0 : m18593q()[i14]));
            }
        }

        /* renamed from: g */
        public final boolean m18583g() {
            int childCount = GridLayout.this.getChildCount();
            for (int i14 = 0; i14 < childCount; i14++) {
                View childAt = GridLayout.this.getChildAt(i14);
                if (childAt.getVisibility() != 8) {
                    C4064o layoutParams = GridLayout.this.getLayoutParams(childAt);
                    if ((this.f22370a ? layoutParams.f22420b : layoutParams.f22419a).f22429d != 0.0f) {
                        return true;
                    }
                }
            }
            return false;
        }

        /* renamed from: h */
        public final void m18584h(C4066q<C4063n, C4065p> c4066q, boolean z14) {
            for (C4065p c4065p : c4066q.f22424c) {
                c4065p.m18612a();
            }
            C4062m[] c4062mArr = m18595s().f22424c;
            for (int i14 = 0; i14 < c4062mArr.length; i14++) {
                int iMo18551e = c4062mArr[i14].mo18551e(z14);
                C4065p c4065pM18615c = c4066q.m18615c(i14);
                int i15 = c4065pM18615c.f22421a;
                if (!z14) {
                    iMo18551e = -iMo18551e;
                }
                c4065pM18615c.f22421a = Math.max(i15, iMo18551e);
            }
        }

        /* renamed from: i */
        public final void m18585i(int[] iArr) {
            if (m18556A()) {
                m18574S(iArr);
            } else {
                m18571P(iArr);
            }
            if (this.f22390u) {
                return;
            }
            int i14 = iArr[0];
            int length = iArr.length;
            for (int i15 = 0; i15 < length; i15++) {
                iArr[i15] = iArr[i15] - i14;
            }
        }

        /* renamed from: j */
        public final void m18586j(boolean z14) {
            int[] iArr = z14 ? this.f22379j : this.f22381l;
            int childCount = GridLayout.this.getChildCount();
            for (int i14 = 0; i14 < childCount; i14++) {
                View childAt = GridLayout.this.getChildAt(i14);
                if (childAt.getVisibility() != 8) {
                    C4064o layoutParams = GridLayout.this.getLayoutParams(childAt);
                    boolean z15 = this.f22370a;
                    C4063n c4063n = (z15 ? layoutParams.f22420b : layoutParams.f22419a).f22427b;
                    int i15 = z14 ? c4063n.f22403a : c4063n.f22404b;
                    iArr[i15] = Math.max(iArr[i15], GridLayout.this.getMargin1(childAt, z15, z14));
                }
            }
        }

        /* renamed from: k */
        public final C4059j[] m18587k() {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            m18577a(arrayList, m18594r());
            m18577a(arrayList2, m18591o());
            if (this.f22390u) {
                int i14 = 0;
                while (i14 < m18592p()) {
                    int i15 = i14 + 1;
                    m18557B(arrayList, new C4063n(i14, i15), new C4065p(0));
                    i14 = i15;
                }
            }
            int iM18592p = m18592p();
            m18558C(arrayList, new C4063n(0, iM18592p), this.f22391v, false);
            m18558C(arrayList2, new C4063n(iM18592p, 0), this.f22392w, false);
            return (C4059j[]) GridLayout.append(m18575T(arrayList), m18575T(arrayList2));
        }

        /* renamed from: l */
        public final C4066q<C4067r, C4062m> m18588l() {
            C4060k c4060kM18553i = C4060k.m18553i(C4067r.class, C4062m.class);
            int childCount = GridLayout.this.getChildCount();
            for (int i14 = 0; i14 < childCount; i14++) {
                C4064o layoutParams = GridLayout.this.getLayoutParams(GridLayout.this.getChildAt(i14));
                boolean z14 = this.f22370a;
                C4067r c4067r = z14 ? layoutParams.f22420b : layoutParams.f22419a;
                c4060kM18553i.m18555l(c4067r, c4067r.m18617b(z14).mo18547b());
            }
            return c4060kM18553i.m18554j();
        }

        /* renamed from: m */
        public final C4066q<C4063n, C4065p> m18589m(boolean z14) {
            C4060k c4060kM18553i = C4060k.m18553i(C4063n.class, C4065p.class);
            C4067r[] c4067rArr = m18595s().f22423b;
            int length = c4067rArr.length;
            for (int i14 = 0; i14 < length; i14++) {
                c4060kM18553i.m18555l(z14 ? c4067rArr[i14].f22427b : c4067rArr[i14].f22427b.m18606a(), new C4065p());
            }
            return c4060kM18553i.m18554j();
        }

        /* renamed from: n */
        public C4059j[] m18590n() {
            if (this.f22383n == null) {
                this.f22383n = m18587k();
            }
            if (!this.f22384o) {
                m18581e();
                this.f22384o = true;
            }
            return this.f22383n;
        }

        /* renamed from: o */
        public final C4066q<C4063n, C4065p> m18591o() {
            if (this.f22377h == null) {
                this.f22377h = m18589m(false);
            }
            if (!this.f22378i) {
                m18584h(this.f22377h, false);
                this.f22378i = true;
            }
            return this.f22377h;
        }

        /* renamed from: p */
        public int m18592p() {
            return Math.max(this.f22371b, m18598v());
        }

        /* renamed from: q */
        public int[] m18593q() {
            if (this.f22389t == null) {
                this.f22389t = new int[GridLayout.this.getChildCount()];
            }
            return this.f22389t;
        }

        /* renamed from: r */
        public final C4066q<C4063n, C4065p> m18594r() {
            if (this.f22375f == null) {
                this.f22375f = m18589m(true);
            }
            if (!this.f22376g) {
                m18584h(this.f22375f, true);
                this.f22376g = true;
            }
            return this.f22375f;
        }

        /* renamed from: s */
        public C4066q<C4067r, C4062m> m18595s() {
            if (this.f22373d == null) {
                this.f22373d = m18588l();
            }
            if (!this.f22374e) {
                m18582f();
                this.f22374e = true;
            }
            return this.f22373d;
        }

        /* renamed from: t */
        public int[] m18596t() {
            if (this.f22379j == null) {
                this.f22379j = new int[m18592p() + 1];
            }
            if (!this.f22380k) {
                m18586j(true);
                this.f22380k = true;
            }
            return this.f22379j;
        }

        /* renamed from: u */
        public int[] m18597u() {
            if (this.f22385p == null) {
                this.f22385p = new int[m18592p() + 1];
            }
            if (!this.f22386q) {
                m18585i(this.f22385p);
                this.f22386q = true;
            }
            return this.f22385p;
        }

        /* renamed from: v */
        public final int m18598v() {
            if (this.f22372c == Integer.MIN_VALUE) {
                this.f22372c = Math.max(0, m18579c());
            }
            return this.f22372c;
        }

        /* renamed from: w */
        public int m18599w(int i14) {
            int mode = View.MeasureSpec.getMode(i14);
            int size = View.MeasureSpec.getSize(i14);
            if (mode == Integer.MIN_VALUE) {
                return m18600x(0, size);
            }
            if (mode == 0) {
                return m18600x(0, GridLayout.MAX_SIZE);
            }
            if (mode != 1073741824) {
                return 0;
            }
            return m18600x(size, size);
        }

        /* renamed from: x */
        public final int m18600x(int i14, int i15) {
            m18568M(i14, i15);
            return m18570O(m18597u());
        }

        /* renamed from: y */
        public int[] m18601y() {
            if (this.f22381l == null) {
                this.f22381l = new int[m18592p() + 1];
            }
            if (!this.f22382m) {
                m18586j(false);
                this.f22382m = true;
            }
            return this.f22381l;
        }

        /* renamed from: z */
        public C4059j[][] m18602z(C4059j[] c4059jArr) {
            int iM18592p = m18592p() + 1;
            C4059j[][] c4059jArr2 = new C4059j[iM18592p][];
            int[] iArr = new int[iM18592p];
            for (C4059j c4059j : c4059jArr) {
                int i14 = c4059j.f22365a.f22403a;
                iArr[i14] = iArr[i14] + 1;
            }
            for (int i15 = 0; i15 < iM18592p; i15++) {
                c4059jArr2[i15] = new C4059j[iArr[i15]];
            }
            Arrays.fill(iArr, 0);
            for (C4059j c4059j2 : c4059jArr) {
                int i16 = c4059j2.f22365a.f22403a;
                C4059j[] c4059jArr3 = c4059jArr2[i16];
                int i17 = iArr[i16];
                iArr[i16] = i17 + 1;
                c4059jArr3[i17] = c4059j2;
            }
            return c4059jArr2;
        }
    }

    /* renamed from: androidx.gridlayout.widget.GridLayout$m */
    public static class C4062m {

        /* renamed from: a */
        public int f22400a;

        /* renamed from: b */
        public int f22401b;

        /* renamed from: c */
        public int f22402c;

        public C4062m() {
            mo18550d();
        }

        /* renamed from: a */
        public int mo18548a(GridLayout gridLayout, View view, AbstractC4058i abstractC4058i, int i14, boolean z14) {
            return this.f22400a - abstractC4058i.mo18544a(view, i14, C46043h1.m145286a(gridLayout));
        }

        /* renamed from: b */
        public void mo18549b(int i14, int i15) {
            this.f22400a = Math.max(this.f22400a, i14);
            this.f22401b = Math.max(this.f22401b, i15);
        }

        /* renamed from: c */
        public final void m18605c(GridLayout gridLayout, View view, C4067r c4067r, C4061l c4061l, int i14) {
            this.f22402c &= c4067r.m18618c();
            int iMo18544a = c4067r.m18617b(c4061l.f22370a).mo18544a(view, i14, C46043h1.m145286a(gridLayout));
            mo18549b(iMo18544a, i14 - iMo18544a);
        }

        /* renamed from: d */
        public void mo18550d() {
            this.f22400a = Integer.MIN_VALUE;
            this.f22401b = Integer.MIN_VALUE;
            this.f22402c = 2;
        }

        /* renamed from: e */
        public int mo18551e(boolean z14) {
            return (z14 || !GridLayout.canStretch(this.f22402c)) ? this.f22400a + this.f22401b : GridLayout.MAX_SIZE;
        }

        public String toString() {
            return "Bounds{before=" + this.f22400a + ", after=" + this.f22401b + '}';
        }
    }

    /* renamed from: androidx.gridlayout.widget.GridLayout$n */
    public static final class C4063n {

        /* renamed from: a */
        public final int f22403a;

        /* renamed from: b */
        public final int f22404b;

        public C4063n(int i14, int i15) {
            this.f22403a = i14;
            this.f22404b = i15;
        }

        /* renamed from: a */
        public C4063n m18606a() {
            return new C4063n(this.f22404b, this.f22403a);
        }

        /* renamed from: b */
        public int m18607b() {
            return this.f22404b - this.f22403a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C4063n.class != obj.getClass()) {
                return false;
            }
            C4063n c4063n = (C4063n) obj;
            return this.f22404b == c4063n.f22404b && this.f22403a == c4063n.f22403a;
        }

        public int hashCode() {
            return (this.f22403a * 31) + this.f22404b;
        }

        public String toString() {
            return "[" + this.f22403a + ", " + this.f22404b + "]";
        }
    }

    /* renamed from: androidx.gridlayout.widget.GridLayout$q */
    public static final class C4066q<K, V> {

        /* renamed from: a */
        public final int[] f22422a;

        /* renamed from: b */
        public final K[] f22423b;

        /* renamed from: c */
        public final V[] f22424c;

        public C4066q(K[] kArr, V[] vArr) {
            int[] iArrM18614b = m18614b(kArr);
            this.f22422a = iArrM18614b;
            this.f22423b = (K[]) m18613a(kArr, iArrM18614b);
            this.f22424c = (V[]) m18613a(vArr, iArrM18614b);
        }

        /* renamed from: a */
        public static <K> K[] m18613a(K[] kArr, int[] iArr) {
            int length = kArr.length;
            K[] kArr2 = (K[]) ((Object[]) Array.newInstance(kArr.getClass().getComponentType(), GridLayout.max2(iArr, -1) + 1));
            for (int i14 = 0; i14 < length; i14++) {
                kArr2[iArr[i14]] = kArr[i14];
            }
            return kArr2;
        }

        /* renamed from: b */
        public static <K> int[] m18614b(K[] kArr) {
            int length = kArr.length;
            int[] iArr = new int[length];
            HashMap map = new HashMap();
            for (int i14 = 0; i14 < length; i14++) {
                K k14 = kArr[i14];
                Integer numValueOf = (Integer) map.get(k14);
                if (numValueOf == null) {
                    numValueOf = Integer.valueOf(map.size());
                    map.put(k14, numValueOf);
                }
                iArr[i14] = numValueOf.intValue();
            }
            return iArr;
        }

        /* renamed from: c */
        public V m18615c(int i14) {
            return this.f22424c[this.f22422a[i14]];
        }
    }

    static {
        C4052c c4052c = new C4052c();
        LEADING = c4052c;
        C4053d c4053d = new C4053d();
        TRAILING = c4053d;
        TOP = c4052c;
        BOTTOM = c4053d;
        START = c4052c;
        END = c4053d;
        LEFT = createSwitchingAlignment(c4052c, c4053d);
        RIGHT = createSwitchingAlignment(c4053d, c4052c);
        CENTER = new C4055f();
        BASELINE = new C4056g();
        FILL = new C4057h();
    }

    public GridLayout(Context context, AttributeSet attributeSet, int i14) {
        super(context, attributeSet, i14);
        this.mHorizontalAxis = new C4061l(true);
        this.mVerticalAxis = new C4061l(false);
        this.mOrientation = 0;
        this.mUseDefaultMargins = false;
        this.mAlignmentMode = 1;
        this.mLastLayoutParamsHashCode = 0;
        this.mPrinter = LOG_PRINTER;
        this.mDefaultGap = context.getResources().getDimensionPixelOffset(C4049R.dimen.default_gap);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4049R.styleable.GridLayout);
        try {
            setRowCount(typedArrayObtainStyledAttributes.getInt(ROW_COUNT, Integer.MIN_VALUE));
            setColumnCount(typedArrayObtainStyledAttributes.getInt(COLUMN_COUNT, Integer.MIN_VALUE));
            setOrientation(typedArrayObtainStyledAttributes.getInt(ORIENTATION, 0));
            setUseDefaultMargins(typedArrayObtainStyledAttributes.getBoolean(USE_DEFAULT_MARGINS, false));
            setAlignmentMode(typedArrayObtainStyledAttributes.getInt(ALIGNMENT_MODE, 1));
            setRowOrderPreserved(typedArrayObtainStyledAttributes.getBoolean(ROW_ORDER_PRESERVED, true));
            setColumnOrderPreserved(typedArrayObtainStyledAttributes.getBoolean(COLUMN_ORDER_PRESERVED, true));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static int adjust(int i14, int i15) {
        return View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i15 + i14), View.MeasureSpec.getMode(i14));
    }

    public static <T> T[] append(T[] tArr, T[] tArr2) {
        T[] tArr3 = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), tArr.length + tArr2.length));
        System.arraycopy(tArr, 0, tArr3, 0, tArr.length);
        System.arraycopy(tArr2, 0, tArr3, tArr.length, tArr2.length);
        return tArr3;
    }

    public static boolean canStretch(int i14) {
        return (i14 & 2) != 0;
    }

    private void checkLayoutParams(C4064o c4064o, boolean z14) {
        String str = z14 ? LayoutFlexConstants.DIR_VERTICAL : "row";
        C4063n c4063n = (z14 ? c4064o.f22420b : c4064o.f22419a).f22427b;
        int i14 = c4063n.f22403a;
        if (i14 != Integer.MIN_VALUE && i14 < 0) {
            handleInvalidParams(str + " indices must be positive");
        }
        int i15 = (z14 ? this.mHorizontalAxis : this.mVerticalAxis).f22371b;
        if (i15 != Integer.MIN_VALUE) {
            if (c4063n.f22404b > i15) {
                handleInvalidParams(str + " indices (start + span) mustn't exceed the " + str + " count");
            }
            if (c4063n.m18607b() > i15) {
                handleInvalidParams(str + " span mustn't exceed the " + str + " count");
            }
        }
    }

    private static int clip(C4063n c4063n, boolean z14, int i14) {
        int iM18607b = c4063n.m18607b();
        if (i14 == 0) {
            return iM18607b;
        }
        return Math.min(iM18607b, i14 - (z14 ? Math.min(c4063n.f22403a, i14) : 0));
    }

    private int computeLayoutParamsHashCode() {
        int childCount = getChildCount();
        int iHashCode = 1;
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            if (childAt.getVisibility() != 8) {
                iHashCode = (iHashCode * 31) + ((C4064o) childAt.getLayoutParams()).hashCode();
            }
        }
        return iHashCode;
    }

    private void consistencyCheck() {
        int i14 = this.mLastLayoutParamsHashCode;
        if (i14 == 0) {
            validateLayoutParams();
            this.mLastLayoutParamsHashCode = computeLayoutParamsHashCode();
        } else if (i14 != computeLayoutParamsHashCode()) {
            this.mPrinter.println("The fields of some layout parameters were modified in between layout operations. Check the javadoc for GridLayout.LayoutParams#rowSpec.");
            invalidateStructure();
            consistencyCheck();
        }
    }

    private static AbstractC4058i createSwitchingAlignment(AbstractC4058i abstractC4058i, AbstractC4058i abstractC4058i2) {
        return new C4054e(abstractC4058i, abstractC4058i2);
    }

    private void drawLine(Canvas canvas, int i14, int i15, int i16, int i17, Paint paint) {
        if (!isLayoutRtlCompat()) {
            canvas.drawLine(i14, i15, i16, i17, paint);
        } else {
            int width = getWidth();
            canvas.drawLine(width - i14, i15, width - i16, i17, paint);
        }
    }

    private static boolean fits(int[] iArr, int i14, int i15, int i16) {
        if (i16 > iArr.length) {
            return false;
        }
        while (i15 < i16) {
            if (iArr[i15] > i14) {
                return false;
            }
            i15++;
        }
        return true;
    }

    public static AbstractC4058i getAlignment(int i14, boolean z14) {
        int i15 = (i14 & (z14 ? 7 : 112)) >> (z14 ? 0 : 4);
        return i15 != 1 ? i15 != 3 ? i15 != 5 ? i15 != 7 ? i15 != 8388611 ? i15 != 8388613 ? UNDEFINED_ALIGNMENT : END : START : FILL : z14 ? RIGHT : BOTTOM : z14 ? LEFT : TOP : CENTER;
    }

    private int getDefaultMargin(View view, boolean z14, boolean z15) {
        if (view.getClass() == Space.class || view.getClass() == android.widget.Space.class) {
            return 0;
        }
        return this.mDefaultGap / 2;
    }

    private int getMargin(View view, boolean z14, boolean z15) {
        if (this.mAlignmentMode == 1) {
            return getMargin1(view, z14, z15);
        }
        C4061l c4061l = z14 ? this.mHorizontalAxis : this.mVerticalAxis;
        int[] iArrM18596t = z15 ? c4061l.m18596t() : c4061l.m18601y();
        C4064o layoutParams = getLayoutParams(view);
        C4063n c4063n = (z14 ? layoutParams.f22420b : layoutParams.f22419a).f22427b;
        return iArrM18596t[z15 ? c4063n.f22403a : c4063n.f22404b];
    }

    private int getMeasurement(View view, boolean z14) {
        return z14 ? view.getMeasuredWidth() : view.getMeasuredHeight();
    }

    private int getTotalMargin(View view, boolean z14) {
        return getMargin(view, z14, true) + getMargin(view, z14, false);
    }

    public static void handleInvalidParams(String str) {
        throw new IllegalArgumentException(str + ". ");
    }

    private void invalidateStructure() {
        this.mLastLayoutParamsHashCode = 0;
        C4061l c4061l = this.mHorizontalAxis;
        if (c4061l != null) {
            c4061l.m18560E();
        }
        C4061l c4061l2 = this.mVerticalAxis;
        if (c4061l2 != null) {
            c4061l2.m18560E();
        }
        invalidateValues();
    }

    private void invalidateValues() {
        C4061l c4061l = this.mHorizontalAxis;
        if (c4061l == null || this.mVerticalAxis == null) {
            return;
        }
        c4061l.m18561F();
        this.mVerticalAxis.m18561F();
    }

    private boolean isLayoutRtlCompat() {
        return C46023c1.m145044z(this) == 1;
    }

    public static int max2(int[] iArr, int i14) {
        for (int i15 : iArr) {
            i14 = Math.max(i14, i15);
        }
        return i14;
    }

    private void measureChildWithMargins2(View view, int i14, int i15, int i16, int i17) {
        view.measure(ViewGroup.getChildMeasureSpec(i14, getTotalMargin(view, true), i16), ViewGroup.getChildMeasureSpec(i15, getTotalMargin(view, false), i17));
    }

    private void measureChildrenWithMargins(int i14, int i15, boolean z14) {
        int i16;
        int i17;
        GridLayout gridLayout;
        int childCount = getChildCount();
        int i18 = 0;
        while (i18 < childCount) {
            View childAt = this.getChildAt(i18);
            if (childAt.getVisibility() == 8) {
                gridLayout = this;
                i16 = i14;
                i17 = i15;
            } else {
                C4064o layoutParams = this.getLayoutParams(childAt);
                if (z14) {
                    int i19 = ((ViewGroup.MarginLayoutParams) layoutParams).width;
                    int i24 = ((ViewGroup.MarginLayoutParams) layoutParams).height;
                    gridLayout = this;
                    i16 = i14;
                    i17 = i15;
                    gridLayout.measureChildWithMargins2(childAt, i16, i17, i19, i24);
                } else {
                    i16 = i14;
                    i17 = i15;
                    boolean z15 = this.mOrientation == 0;
                    C4067r c4067r = z15 ? layoutParams.f22420b : layoutParams.f22419a;
                    if (c4067r.m18617b(z15) == FILL) {
                        C4063n c4063n = c4067r.f22427b;
                        int[] iArrM18597u = (z15 ? this.mHorizontalAxis : this.mVerticalAxis).m18597u();
                        int totalMargin = (iArrM18597u[c4063n.f22404b] - iArrM18597u[c4063n.f22403a]) - this.getTotalMargin(childAt, z15);
                        if (z15) {
                            int i25 = ((ViewGroup.MarginLayoutParams) layoutParams).height;
                            gridLayout = this;
                            gridLayout.measureChildWithMargins2(childAt, i16, i17, totalMargin, i25);
                        } else {
                            int i26 = ((ViewGroup.MarginLayoutParams) layoutParams).width;
                            gridLayout = this;
                            gridLayout.measureChildWithMargins2(childAt, i16, i17, i26, totalMargin);
                        }
                    } else {
                        gridLayout = this;
                    }
                }
            }
            i18++;
            this = gridLayout;
            i14 = i16;
            i15 = i17;
        }
    }

    private static void procrusteanFill(int[] iArr, int i14, int i15, int i16) {
        int length = iArr.length;
        Arrays.fill(iArr, Math.min(i14, length), Math.min(i15, length), i16);
    }

    private static void setCellGroup(C4064o c4064o, int i14, int i15, int i16, int i17) {
        c4064o.m18611d(new C4063n(i14, i15 + i14));
        c4064o.m18610c(new C4063n(i16, i17 + i16));
    }

    public static C4067r spec(int i14, int i15, AbstractC4058i abstractC4058i, float f14) {
        return new C4067r(i14 != Integer.MIN_VALUE, i14, i15, abstractC4058i, f14);
    }

    private void validateLayoutParams() {
        boolean z14 = this.mOrientation == 0;
        int i14 = (z14 ? this.mHorizontalAxis : this.mVerticalAxis).f22371b;
        if (i14 == Integer.MIN_VALUE) {
            i14 = 0;
        }
        int[] iArr = new int[i14];
        int childCount = getChildCount();
        int i15 = 0;
        int i16 = 0;
        for (int i17 = 0; i17 < childCount; i17++) {
            C4064o c4064o = (C4064o) getChildAt(i17).getLayoutParams();
            C4067r c4067r = z14 ? c4064o.f22419a : c4064o.f22420b;
            C4063n c4063n = c4067r.f22427b;
            boolean z15 = c4067r.f22426a;
            int iM18607b = c4063n.m18607b();
            if (z15) {
                i15 = c4063n.f22403a;
            }
            C4067r c4067r2 = z14 ? c4064o.f22420b : c4064o.f22419a;
            C4063n c4063n2 = c4067r2.f22427b;
            boolean z16 = c4067r2.f22426a;
            int iClip = clip(c4063n2, z16, i14);
            if (z16) {
                i16 = c4063n2.f22403a;
            }
            if (i14 != 0) {
                if (!z15 || !z16) {
                    while (true) {
                        int i18 = i16 + iClip;
                        if (fits(iArr, i15, i16, i18)) {
                            break;
                        }
                        if (z16) {
                            i15++;
                        } else if (i18 <= i14) {
                            i16++;
                        } else {
                            i15++;
                            i16 = 0;
                        }
                    }
                }
                procrusteanFill(iArr, i16, i16 + iClip, i15 + iM18607b);
            }
            if (z14) {
                setCellGroup(c4064o, i15, iM18607b, i16, iClip);
            } else {
                setCellGroup(c4064o, i16, iClip, i15, iM18607b);
            }
            i16 += iClip;
        }
    }

    public int getAlignmentMode() {
        return this.mAlignmentMode;
    }

    public int getColumnCount() {
        return this.mHorizontalAxis.m18592p();
    }

    public final C4064o getLayoutParams(View view) {
        return (C4064o) view.getLayoutParams();
    }

    public int getMargin1(View view, boolean z14, boolean z15) {
        C4064o layoutParams = getLayoutParams(view);
        int i14 = z14 ? z15 ? ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin : ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin : z15 ? ((ViewGroup.MarginLayoutParams) layoutParams).topMargin : ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        return i14 == Integer.MIN_VALUE ? getDefaultMargin(view, layoutParams, z14, z15) : i14;
    }

    public final int getMeasurementIncludingMargin(View view, boolean z14) {
        if (view.getVisibility() == 8) {
            return 0;
        }
        return getMeasurement(view, z14) + getTotalMargin(view, z14);
    }

    public int getOrientation() {
        return this.mOrientation;
    }

    public Printer getPrinter() {
        return this.mPrinter;
    }

    public int getRowCount() {
        return this.mVerticalAxis.m18592p();
    }

    public boolean getUseDefaultMargins() {
        return this.mUseDefaultMargins;
    }

    public boolean isColumnOrderPreserved() {
        return this.mHorizontalAxis.m18562G();
    }

    public boolean isRowOrderPreserved() {
        return this.mVerticalAxis.m18562G();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z14, int i14, int i15, int i16, int i17) {
        int i18;
        int i19;
        int i24;
        GridLayout gridLayout = this;
        gridLayout.consistencyCheck();
        int i25 = i16 - i14;
        int paddingLeft = gridLayout.getPaddingLeft();
        int paddingTop = gridLayout.getPaddingTop();
        int paddingRight = gridLayout.getPaddingRight();
        int paddingBottom = gridLayout.getPaddingBottom();
        gridLayout.mHorizontalAxis.m18563H((i25 - paddingLeft) - paddingRight);
        gridLayout.mVerticalAxis.m18563H(((i17 - i15) - paddingTop) - paddingBottom);
        int[] iArrM18597u = gridLayout.mHorizontalAxis.m18597u();
        int[] iArrM18597u2 = gridLayout.mVerticalAxis.m18597u();
        int childCount = gridLayout.getChildCount();
        int i26 = 0;
        while (i26 < childCount) {
            View childAt = gridLayout.getChildAt(i26);
            if (childAt.getVisibility() == 8) {
                i18 = i25;
                i19 = paddingLeft;
                i24 = paddingTop;
            } else {
                C4064o layoutParams = gridLayout.getLayoutParams(childAt);
                C4067r c4067r = layoutParams.f22420b;
                C4067r c4067r2 = layoutParams.f22419a;
                C4063n c4063n = c4067r.f22427b;
                C4063n c4063n2 = c4067r2.f22427b;
                int i27 = iArrM18597u[c4063n.f22403a];
                int i28 = iArrM18597u2[c4063n2.f22403a];
                int i29 = iArrM18597u[c4063n.f22404b] - i27;
                int i34 = iArrM18597u2[c4063n2.f22404b] - i28;
                int measurement = gridLayout.getMeasurement(childAt, true);
                i18 = i25;
                int measurement2 = gridLayout.getMeasurement(childAt, false);
                AbstractC4058i abstractC4058iM18617b = c4067r.m18617b(true);
                AbstractC4058i abstractC4058iM18617b2 = c4067r2.m18617b(false);
                C4062m c4062mM18615c = gridLayout.mHorizontalAxis.m18595s().m18615c(i26);
                C4062m c4062mM18615c2 = gridLayout.mVerticalAxis.m18595s().m18615c(i26);
                i19 = paddingLeft;
                int iMo18546d = abstractC4058iM18617b.mo18546d(childAt, i29 - c4062mM18615c.mo18551e(true));
                int iMo18546d2 = abstractC4058iM18617b2.mo18546d(childAt, i34 - c4062mM18615c2.mo18551e(true));
                int margin = gridLayout.getMargin(childAt, true, true);
                int margin2 = gridLayout.getMargin(childAt, false, true);
                int margin3 = gridLayout.getMargin(childAt, true, false);
                int i35 = margin + margin3;
                int margin4 = margin2 + gridLayout.getMargin(childAt, false, false);
                int iMo18548a = c4062mM18615c.mo18548a(gridLayout, childAt, abstractC4058iM18617b, measurement + i35, true);
                i24 = paddingTop;
                int iMo18548a2 = c4062mM18615c2.mo18548a(this, childAt, abstractC4058iM18617b2, measurement2 + margin4, false);
                int iMo18552e = abstractC4058iM18617b.mo18552e(childAt, measurement, i29 - i35);
                int iMo18552e2 = abstractC4058iM18617b2.mo18552e(childAt, measurement2, i34 - margin4);
                int i36 = i27 + iMo18546d + iMo18548a;
                int i37 = !isLayoutRtlCompat() ? i19 + margin + i36 : (((i18 - iMo18552e) - paddingRight) - margin3) - i36;
                int i38 = i24 + i28 + iMo18546d2 + iMo18548a2 + margin2;
                if (iMo18552e != childAt.getMeasuredWidth() || iMo18552e2 != childAt.getMeasuredHeight()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(iMo18552e, 1073741824), View.MeasureSpec.makeMeasureSpec(iMo18552e2, 1073741824));
                }
                childAt.layout(i37, i38, iMo18552e + i37, iMo18552e2 + i38);
            }
            i26++;
            gridLayout = this;
            paddingTop = i24;
            i25 = i18;
            paddingLeft = i19;
        }
    }

    @Override // android.view.View
    public void onMeasure(int i14, int i15) {
        int iM18599w;
        int iM18599w2;
        consistencyCheck();
        invalidateValues();
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int iAdjust = adjust(i14, -paddingLeft);
        int iAdjust2 = adjust(i15, -paddingTop);
        measureChildrenWithMargins(iAdjust, iAdjust2, true);
        if (this.mOrientation == 0) {
            iM18599w = this.mHorizontalAxis.m18599w(iAdjust);
            measureChildrenWithMargins(iAdjust, iAdjust2, false);
            iM18599w2 = this.mVerticalAxis.m18599w(iAdjust2);
        } else {
            int iM18599w3 = this.mVerticalAxis.m18599w(iAdjust2);
            measureChildrenWithMargins(iAdjust, iAdjust2, false);
            iM18599w = this.mHorizontalAxis.m18599w(iAdjust);
            iM18599w2 = iM18599w3;
        }
        setMeasuredDimension(View.resolveSizeAndState(Math.max(iM18599w + paddingLeft, getSuggestedMinimumWidth()), i14, 0), View.resolveSizeAndState(Math.max(iM18599w2 + paddingTop, getSuggestedMinimumHeight()), i15, 0));
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        super.requestLayout();
        invalidateStructure();
    }

    public void setAlignmentMode(int i14) {
        this.mAlignmentMode = i14;
        requestLayout();
    }

    public void setColumnCount(int i14) {
        this.mHorizontalAxis.m18566K(i14);
        invalidateStructure();
        requestLayout();
    }

    public void setColumnOrderPreserved(boolean z14) {
        this.mHorizontalAxis.m18567L(z14);
        invalidateStructure();
        requestLayout();
    }

    public void setOrientation(int i14) {
        if (this.mOrientation != i14) {
            this.mOrientation = i14;
            invalidateStructure();
            requestLayout();
        }
    }

    public void setPrinter(Printer printer) {
        if (printer == null) {
            printer = NO_PRINTER;
        }
        this.mPrinter = printer;
    }

    public void setRowCount(int i14) {
        this.mVerticalAxis.m18566K(i14);
        invalidateStructure();
        requestLayout();
    }

    public void setRowOrderPreserved(boolean z14) {
        this.mVerticalAxis.m18567L(z14);
        invalidateStructure();
        requestLayout();
    }

    public void setUseDefaultMargins(boolean z14) {
        this.mUseDefaultMargins = z14;
        requestLayout();
    }

    /* renamed from: androidx.gridlayout.widget.GridLayout$p */
    public static final class C4065p {

        /* renamed from: a */
        public int f22421a;

        public C4065p() {
            m18612a();
        }

        /* renamed from: a */
        public void m18612a() {
            this.f22421a = Integer.MIN_VALUE;
        }

        public String toString() {
            return Integer.toString(this.f22421a);
        }

        public C4065p(int i14) {
            this.f22421a = i14;
        }
    }

    public static C4067r spec(int i14, AbstractC4058i abstractC4058i, float f14) {
        return spec(i14, 1, abstractC4058i, f14);
    }

    @Override // android.view.ViewGroup
    public C4064o generateDefaultLayoutParams() {
        return new C4064o();
    }

    public static C4067r spec(int i14, int i15, float f14) {
        return spec(i14, i15, UNDEFINED_ALIGNMENT, f14);
    }

    @Override // android.view.ViewGroup
    public C4064o generateLayoutParams(AttributeSet attributeSet) {
        return new C4064o(getContext(), attributeSet);
    }

    private int getDefaultMargin(View view, boolean z14, boolean z15, boolean z16) {
        return getDefaultMargin(view, z15, z16);
    }

    public static C4067r spec(int i14, float f14) {
        return spec(i14, 1, f14);
    }

    @Override // android.view.ViewGroup
    public C4064o generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof C4064o) {
            return new C4064o((C4064o) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new C4064o((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new C4064o(layoutParams);
    }

    /* renamed from: androidx.gridlayout.widget.GridLayout$r */
    public static class C4067r {

        /* renamed from: e */
        public static final C4067r f22425e = GridLayout.spec(Integer.MIN_VALUE);

        /* renamed from: a */
        public final boolean f22426a;

        /* renamed from: b */
        public final C4063n f22427b;

        /* renamed from: c */
        public final AbstractC4058i f22428c;

        /* renamed from: d */
        public final float f22429d;

        public C4067r(boolean z14, C4063n c4063n, AbstractC4058i abstractC4058i, float f14) {
            this.f22426a = z14;
            this.f22427b = c4063n;
            this.f22428c = abstractC4058i;
            this.f22429d = f14;
        }

        /* renamed from: a */
        public final C4067r m18616a(C4063n c4063n) {
            return new C4067r(this.f22426a, c4063n, this.f22428c, this.f22429d);
        }

        /* renamed from: b */
        public AbstractC4058i m18617b(boolean z14) {
            AbstractC4058i abstractC4058i = this.f22428c;
            return abstractC4058i != GridLayout.UNDEFINED_ALIGNMENT ? abstractC4058i : this.f22429d == 0.0f ? z14 ? GridLayout.START : GridLayout.BASELINE : GridLayout.FILL;
        }

        /* renamed from: c */
        public final int m18618c() {
            return (this.f22428c == GridLayout.UNDEFINED_ALIGNMENT && this.f22429d == 0.0f) ? 0 : 2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C4067r c4067r = (C4067r) obj;
            return this.f22428c.equals(c4067r.f22428c) && this.f22427b.equals(c4067r.f22427b);
        }

        public int hashCode() {
            return (this.f22427b.hashCode() * 31) + this.f22428c.hashCode();
        }

        public C4067r(boolean z14, int i14, int i15, AbstractC4058i abstractC4058i, float f14) {
            this(z14, new C4063n(i14, i15 + i14), abstractC4058i, f14);
        }
    }

    private int getDefaultMargin(View view, C4064o c4064o, boolean z14, boolean z15) {
        boolean z16 = false;
        if (!this.mUseDefaultMargins) {
            return 0;
        }
        C4067r c4067r = z14 ? c4064o.f22420b : c4064o.f22419a;
        C4061l c4061l = z14 ? this.mHorizontalAxis : this.mVerticalAxis;
        C4063n c4063n = c4067r.f22427b;
        if (!((z14 && isLayoutRtlCompat()) ? !z15 : z15) ? c4063n.f22404b == c4061l.m18592p() : c4063n.f22403a == 0) {
            z16 = true;
        }
        return getDefaultMargin(view, z16, z14, z15);
    }

    public static C4067r spec(int i14, int i15, AbstractC4058i abstractC4058i) {
        return spec(i14, i15, abstractC4058i, 0.0f);
    }

    /* renamed from: androidx.gridlayout.widget.GridLayout$o */
    public static class C4064o extends ViewGroup.MarginLayoutParams {

        /* renamed from: c */
        public static final C4063n f22405c;

        /* renamed from: d */
        public static final int f22406d;

        /* renamed from: e */
        public static final int f22407e;

        /* renamed from: f */
        public static final int f22408f;

        /* renamed from: g */
        public static final int f22409g;

        /* renamed from: h */
        public static final int f22410h;

        /* renamed from: i */
        public static final int f22411i;

        /* renamed from: j */
        public static final int f22412j;

        /* renamed from: k */
        public static final int f22413k;

        /* renamed from: l */
        public static final int f22414l;

        /* renamed from: m */
        public static final int f22415m;

        /* renamed from: n */
        public static final int f22416n;

        /* renamed from: o */
        public static final int f22417o;

        /* renamed from: p */
        public static final int f22418p;

        /* renamed from: a */
        public C4067r f22419a;

        /* renamed from: b */
        public C4067r f22420b;

        static {
            C4063n c4063n = new C4063n(Integer.MIN_VALUE, -2147483647);
            f22405c = c4063n;
            f22406d = c4063n.m18607b();
            f22407e = C4049R.styleable.GridLayout_Layout_android_layout_margin;
            f22408f = C4049R.styleable.GridLayout_Layout_android_layout_marginLeft;
            f22409g = C4049R.styleable.GridLayout_Layout_android_layout_marginTop;
            f22410h = C4049R.styleable.GridLayout_Layout_android_layout_marginRight;
            f22411i = C4049R.styleable.GridLayout_Layout_android_layout_marginBottom;
            f22412j = C4049R.styleable.GridLayout_Layout_layout_column;
            f22413k = C4049R.styleable.GridLayout_Layout_layout_columnSpan;
            f22414l = C4049R.styleable.GridLayout_Layout_layout_columnWeight;
            f22415m = C4049R.styleable.GridLayout_Layout_layout_row;
            f22416n = C4049R.styleable.GridLayout_Layout_layout_rowSpan;
            f22417o = C4049R.styleable.GridLayout_Layout_layout_rowWeight;
            f22418p = C4049R.styleable.GridLayout_Layout_layout_gravity;
        }

        public C4064o(int i14, int i15, int i16, int i17, int i18, int i19, C4067r c4067r, C4067r c4067r2) {
            super(i14, i15);
            C4067r c4067r3 = C4067r.f22425e;
            this.f22419a = c4067r3;
            this.f22420b = c4067r3;
            setMargins(i16, i17, i18, i19);
            this.f22419a = c4067r;
            this.f22420b = c4067r2;
        }

        /* renamed from: a */
        public final void m18608a(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4049R.styleable.GridLayout_Layout);
            try {
                int i14 = typedArrayObtainStyledAttributes.getInt(f22418p, 0);
                int i15 = typedArrayObtainStyledAttributes.getInt(f22412j, Integer.MIN_VALUE);
                int i16 = f22413k;
                int i17 = f22406d;
                this.f22420b = GridLayout.spec(i15, typedArrayObtainStyledAttributes.getInt(i16, i17), GridLayout.getAlignment(i14, true), typedArrayObtainStyledAttributes.getFloat(f22414l, 0.0f));
                this.f22419a = GridLayout.spec(typedArrayObtainStyledAttributes.getInt(f22415m, Integer.MIN_VALUE), typedArrayObtainStyledAttributes.getInt(f22416n, i17), GridLayout.getAlignment(i14, false), typedArrayObtainStyledAttributes.getFloat(f22417o, 0.0f));
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }

        /* renamed from: b */
        public final void m18609b(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4049R.styleable.GridLayout_Layout);
            try {
                int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(f22407e, Integer.MIN_VALUE);
                ((ViewGroup.MarginLayoutParams) this).leftMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(f22408f, dimensionPixelSize);
                ((ViewGroup.MarginLayoutParams) this).topMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(f22409g, dimensionPixelSize);
                ((ViewGroup.MarginLayoutParams) this).rightMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(f22410h, dimensionPixelSize);
                ((ViewGroup.MarginLayoutParams) this).bottomMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(f22411i, dimensionPixelSize);
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }

        /* renamed from: c */
        public final void m18610c(C4063n c4063n) {
            this.f22420b = this.f22420b.m18616a(c4063n);
        }

        /* renamed from: d */
        public final void m18611d(C4063n c4063n) {
            this.f22419a = this.f22419a.m18616a(c4063n);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C4064o c4064o = (C4064o) obj;
            return this.f22420b.equals(c4064o.f22420b) && this.f22419a.equals(c4064o.f22419a);
        }

        public int hashCode() {
            return (this.f22419a.hashCode() * 31) + this.f22420b.hashCode();
        }

        @Override // android.view.ViewGroup.LayoutParams
        public void setBaseAttributes(TypedArray typedArray, int i14, int i15) {
            ((ViewGroup.MarginLayoutParams) this).width = typedArray.getLayoutDimension(i14, -2);
            ((ViewGroup.MarginLayoutParams) this).height = typedArray.getLayoutDimension(i15, -2);
        }

        public C4064o(C4067r c4067r, C4067r c4067r2) {
            this(-2, -2, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, c4067r, c4067r2);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public C4064o() {
            C4067r c4067r = C4067r.f22425e;
            this(c4067r, c4067r);
        }

        public C4064o(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            C4067r c4067r = C4067r.f22425e;
            this.f22419a = c4067r;
            this.f22420b = c4067r;
        }

        public C4064o(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            C4067r c4067r = C4067r.f22425e;
            this.f22419a = c4067r;
            this.f22420b = c4067r;
        }

        public C4064o(C4064o c4064o) {
            super((ViewGroup.MarginLayoutParams) c4064o);
            C4067r c4067r = C4067r.f22425e;
            this.f22419a = c4067r;
            this.f22420b = c4067r;
            this.f22419a = c4064o.f22419a;
            this.f22420b = c4064o.f22420b;
        }

        public C4064o(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            C4067r c4067r = C4067r.f22425e;
            this.f22419a = c4067r;
            this.f22420b = c4067r;
            m18609b(context, attributeSet);
            m18608a(context, attributeSet);
        }
    }

    public static C4067r spec(int i14, AbstractC4058i abstractC4058i) {
        return spec(i14, 1, abstractC4058i);
    }

    public static C4067r spec(int i14, int i15) {
        return spec(i14, i15, UNDEFINED_ALIGNMENT);
    }

    public static C4067r spec(int i14) {
        return spec(i14, 1);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (!(layoutParams instanceof C4064o)) {
            return false;
        }
        C4064o c4064o = (C4064o) layoutParams;
        checkLayoutParams(c4064o, true);
        checkLayoutParams(c4064o, false);
        return true;
    }

    public GridLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: androidx.gridlayout.widget.GridLayout$a */
    public static class C4050a implements Printer {
        @Override // android.util.Printer
        public void println(String str) {
        }
    }

    public GridLayout(Context context) {
        this(context, null);
    }

    /* renamed from: androidx.gridlayout.widget.GridLayout$d */
    public static class C4053d extends AbstractC4058i {
        @Override // androidx.gridlayout.widget.GridLayout.AbstractC4058i
        /* renamed from: c */
        public String mo18545c() {
            return "TRAILING";
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC4058i
        /* renamed from: d */
        public int mo18546d(View view, int i14) {
            return i14;
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC4058i
        /* renamed from: a */
        public int mo18544a(View view, int i14, int i15) {
            return i14;
        }
    }

    /* renamed from: androidx.gridlayout.widget.GridLayout$h */
    public static class C4057h extends AbstractC4058i {
        @Override // androidx.gridlayout.widget.GridLayout.AbstractC4058i
        /* renamed from: a */
        public int mo18544a(View view, int i14, int i15) {
            return Integer.MIN_VALUE;
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC4058i
        /* renamed from: c */
        public String mo18545c() {
            return "FILL";
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC4058i
        /* renamed from: d */
        public int mo18546d(View view, int i14) {
            return 0;
        }

        @Override // androidx.gridlayout.widget.GridLayout.AbstractC4058i
        /* renamed from: e */
        public int mo18552e(View view, int i14, int i15) {
            return i15;
        }
    }

    /* renamed from: androidx.gridlayout.widget.GridLayout$i */
    public static abstract class AbstractC4058i {
        /* renamed from: a */
        public abstract int mo18544a(View view, int i14, int i15);

        /* renamed from: b */
        public C4062m mo18547b() {
            return new C4062m();
        }

        /* renamed from: c */
        public abstract String mo18545c();

        /* renamed from: d */
        public abstract int mo18546d(View view, int i14);

        public String toString() {
            return "Alignment:" + mo18545c();
        }

        /* renamed from: e */
        public int mo18552e(View view, int i14, int i15) {
            return i14;
        }
    }
}
