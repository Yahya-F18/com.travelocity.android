package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;

/* loaded from: classes12.dex */
public class StaggeredGridLayoutManager extends RecyclerView.AbstractC4678p implements RecyclerView.AbstractC4688z.b {

    /* renamed from: e */
    public C4694d[] f25789e;

    /* renamed from: f */
    @NonNull
    public AbstractC4711q f25790f;

    /* renamed from: g */
    @NonNull
    public AbstractC4711q f25791g;

    /* renamed from: h */
    public int f25792h;

    /* renamed from: i */
    public int f25793i;

    /* renamed from: j */
    @NonNull
    public final C4706l f25794j;

    /* renamed from: m */
    public BitSet f25797m;

    /* renamed from: r */
    public boolean f25802r;

    /* renamed from: s */
    public boolean f25803s;

    /* renamed from: t */
    public SavedState f25804t;

    /* renamed from: u */
    public int f25805u;

    /* renamed from: z */
    public int[] f25810z;

    /* renamed from: d */
    public int f25788d = -1;

    /* renamed from: k */
    public boolean f25795k = false;

    /* renamed from: l */
    public boolean f25796l = false;

    /* renamed from: n */
    public int f25798n = -1;

    /* renamed from: o */
    public int f25799o = Integer.MIN_VALUE;

    /* renamed from: p */
    public LazySpanLookup f25800p = new LazySpanLookup();

    /* renamed from: q */
    public int f25801q = 2;

    /* renamed from: v */
    public final Rect f25806v = new Rect();

    /* renamed from: w */
    public final C4692b f25807w = new C4692b();

    /* renamed from: x */
    public boolean f25808x = false;

    /* renamed from: y */
    public boolean f25809y = true;

    /* renamed from: A */
    public final Runnable f25787A = new RunnableC4691a();

    @SuppressLint({"BanParcelableUsage"})
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new C4690a();

        /* renamed from: d */
        public int f25817d;

        /* renamed from: e */
        public int f25818e;

        /* renamed from: f */
        public int f25819f;

        /* renamed from: g */
        public int[] f25820g;

        /* renamed from: h */
        public int f25821h;

        /* renamed from: i */
        public int[] f25822i;

        /* renamed from: j */
        public List<LazySpanLookup.FullSpanItem> f25823j;

        /* renamed from: k */
        public boolean f25824k;

        /* renamed from: l */
        public boolean f25825l;

        /* renamed from: m */
        public boolean f25826m;

        /* renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState$a */
        public class C4690a implements Parcelable.Creator<SavedState> {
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
        public void m22399a() {
            this.f25820g = null;
            this.f25819f = 0;
            this.f25817d = -1;
            this.f25818e = -1;
        }

        /* renamed from: b */
        public void m22400b() {
            this.f25820g = null;
            this.f25819f = 0;
            this.f25821h = 0;
            this.f25822i = null;
            this.f25823j = null;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i14) {
            parcel.writeInt(this.f25817d);
            parcel.writeInt(this.f25818e);
            parcel.writeInt(this.f25819f);
            if (this.f25819f > 0) {
                parcel.writeIntArray(this.f25820g);
            }
            parcel.writeInt(this.f25821h);
            if (this.f25821h > 0) {
                parcel.writeIntArray(this.f25822i);
            }
            parcel.writeInt(this.f25824k ? 1 : 0);
            parcel.writeInt(this.f25825l ? 1 : 0);
            parcel.writeInt(this.f25826m ? 1 : 0);
            parcel.writeList(this.f25823j);
        }

        public SavedState(Parcel parcel) {
            this.f25817d = parcel.readInt();
            this.f25818e = parcel.readInt();
            int i14 = parcel.readInt();
            this.f25819f = i14;
            if (i14 > 0) {
                int[] iArr = new int[i14];
                this.f25820g = iArr;
                parcel.readIntArray(iArr);
            }
            int i15 = parcel.readInt();
            this.f25821h = i15;
            if (i15 > 0) {
                int[] iArr2 = new int[i15];
                this.f25822i = iArr2;
                parcel.readIntArray(iArr2);
            }
            this.f25824k = parcel.readInt() == 1;
            this.f25825l = parcel.readInt() == 1;
            this.f25826m = parcel.readInt() == 1;
            this.f25823j = parcel.readArrayList(LazySpanLookup.FullSpanItem.class.getClassLoader());
        }

        public SavedState(SavedState savedState) {
            this.f25819f = savedState.f25819f;
            this.f25817d = savedState.f25817d;
            this.f25818e = savedState.f25818e;
            this.f25820g = savedState.f25820g;
            this.f25821h = savedState.f25821h;
            this.f25822i = savedState.f25822i;
            this.f25824k = savedState.f25824k;
            this.f25825l = savedState.f25825l;
            this.f25826m = savedState.f25826m;
            this.f25823j = savedState.f25823j;
        }
    }

    /* renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$a */
    public class RunnableC4691a implements Runnable {
        public RunnableC4691a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            StaggeredGridLayoutManager.this.m22372r();
        }
    }

    /* renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$b */
    public class C4692b {

        /* renamed from: a */
        public int f25828a;

        /* renamed from: b */
        public int f25829b;

        /* renamed from: c */
        public boolean f25830c;

        /* renamed from: d */
        public boolean f25831d;

        /* renamed from: e */
        public boolean f25832e;

        /* renamed from: f */
        public int[] f25833f;

        public C4692b() {
            m22405c();
        }

        /* renamed from: a */
        public void m22403a() {
            this.f25829b = this.f25830c ? StaggeredGridLayoutManager.this.f25790f.mo22578i() : StaggeredGridLayoutManager.this.f25790f.mo22582m();
        }

        /* renamed from: b */
        public void m22404b(int i14) {
            if (this.f25830c) {
                this.f25829b = StaggeredGridLayoutManager.this.f25790f.mo22578i() - i14;
            } else {
                this.f25829b = StaggeredGridLayoutManager.this.f25790f.mo22582m() + i14;
            }
        }

        /* renamed from: c */
        public void m22405c() {
            this.f25828a = -1;
            this.f25829b = Integer.MIN_VALUE;
            this.f25830c = false;
            this.f25831d = false;
            this.f25832e = false;
            int[] iArr = this.f25833f;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
        }

        /* renamed from: d */
        public void m22406d(C4694d[] c4694dArr) {
            int length = c4694dArr.length;
            int[] iArr = this.f25833f;
            if (iArr == null || iArr.length < length) {
                this.f25833f = new int[StaggeredGridLayoutManager.this.f25789e.length];
            }
            for (int i14 = 0; i14 < length; i14++) {
                this.f25833f[i14] = c4694dArr[i14].m22423p(Integer.MIN_VALUE);
            }
        }
    }

    /* renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$c */
    public static class C4693c extends RecyclerView.C4679q {

        /* renamed from: h */
        public C4694d f25835h;

        /* renamed from: i */
        public boolean f25836i;

        public C4693c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        /* renamed from: e */
        public boolean m22407e() {
            return this.f25836i;
        }

        public C4693c(int i14, int i15) {
            super(i14, i15);
        }

        public C4693c(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public C4693c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    /* renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$d */
    public class C4694d {

        /* renamed from: a */
        public ArrayList<View> f25837a = new ArrayList<>();

        /* renamed from: b */
        public int f25838b = Integer.MIN_VALUE;

        /* renamed from: c */
        public int f25839c = Integer.MIN_VALUE;

        /* renamed from: d */
        public int f25840d = 0;

        /* renamed from: e */
        public final int f25841e;

        public C4694d(int i14) {
            this.f25841e = i14;
        }

        /* renamed from: a */
        public void m22408a(View view) {
            C4693c c4693cM22421n = m22421n(view);
            c4693cM22421n.f25835h = this;
            this.f25837a.add(view);
            this.f25839c = Integer.MIN_VALUE;
            if (this.f25837a.size() == 1) {
                this.f25838b = Integer.MIN_VALUE;
            }
            if (c4693cM22421n.m22263c() || c4693cM22421n.m22262b()) {
                this.f25840d += StaggeredGridLayoutManager.this.f25790f.mo22574e(view);
            }
        }

        /* renamed from: b */
        public void m22409b(boolean z14, int i14) {
            int iM22419l = z14 ? m22419l(Integer.MIN_VALUE) : m22423p(Integer.MIN_VALUE);
            m22412e();
            if (iM22419l == Integer.MIN_VALUE) {
                return;
            }
            if (!z14 || iM22419l >= StaggeredGridLayoutManager.this.f25790f.mo22578i()) {
                if (z14 || iM22419l <= StaggeredGridLayoutManager.this.f25790f.mo22582m()) {
                    if (i14 != Integer.MIN_VALUE) {
                        iM22419l += i14;
                    }
                    this.f25839c = iM22419l;
                    this.f25838b = iM22419l;
                }
            }
        }

        /* renamed from: c */
        public void m22410c() {
            LazySpanLookup.FullSpanItem fullSpanItemM22386f;
            ArrayList<View> arrayList = this.f25837a;
            View view = arrayList.get(arrayList.size() - 1);
            C4693c c4693cM22421n = m22421n(view);
            this.f25839c = StaggeredGridLayoutManager.this.f25790f.mo22573d(view);
            if (c4693cM22421n.f25836i && (fullSpanItemM22386f = StaggeredGridLayoutManager.this.f25800p.m22386f(c4693cM22421n.m22261a())) != null && fullSpanItemM22386f.f25814e == 1) {
                this.f25839c += fullSpanItemM22386f.m22396a(this.f25841e);
            }
        }

        /* renamed from: d */
        public void m22411d() {
            LazySpanLookup.FullSpanItem fullSpanItemM22386f;
            View view = this.f25837a.get(0);
            C4693c c4693cM22421n = m22421n(view);
            this.f25838b = StaggeredGridLayoutManager.this.f25790f.mo22576g(view);
            if (c4693cM22421n.f25836i && (fullSpanItemM22386f = StaggeredGridLayoutManager.this.f25800p.m22386f(c4693cM22421n.m22261a())) != null && fullSpanItemM22386f.f25814e == -1) {
                this.f25838b -= fullSpanItemM22386f.m22396a(this.f25841e);
            }
        }

        /* renamed from: e */
        public void m22412e() {
            this.f25837a.clear();
            m22424q();
            this.f25840d = 0;
        }

        /* renamed from: f */
        public int m22413f() {
            return StaggeredGridLayoutManager.this.f25795k ? m22416i(this.f25837a.size() - 1, -1, true) : m22416i(0, this.f25837a.size(), true);
        }

        /* renamed from: g */
        public int m22414g() {
            return StaggeredGridLayoutManager.this.f25795k ? m22416i(0, this.f25837a.size(), true) : m22416i(this.f25837a.size() - 1, -1, true);
        }

        /* renamed from: h */
        public int m22415h(int i14, int i15, boolean z14, boolean z15, boolean z16) {
            int iMo22582m = StaggeredGridLayoutManager.this.f25790f.mo22582m();
            int iMo22578i = StaggeredGridLayoutManager.this.f25790f.mo22578i();
            int i16 = i15 > i14 ? 1 : -1;
            while (i14 != i15) {
                View view = this.f25837a.get(i14);
                int iMo22576g = StaggeredGridLayoutManager.this.f25790f.mo22576g(view);
                int iMo22573d = StaggeredGridLayoutManager.this.f25790f.mo22573d(view);
                boolean z17 = false;
                boolean z18 = !z16 ? iMo22576g >= iMo22578i : iMo22576g > iMo22578i;
                if (!z16 ? iMo22573d > iMo22582m : iMo22573d >= iMo22582m) {
                    z17 = true;
                }
                if (z18 && z17) {
                    if (z14 && z15) {
                        if (iMo22576g >= iMo22582m && iMo22573d <= iMo22578i) {
                            return StaggeredGridLayoutManager.this.getPosition(view);
                        }
                    } else {
                        if (z15) {
                            return StaggeredGridLayoutManager.this.getPosition(view);
                        }
                        if (iMo22576g < iMo22582m || iMo22573d > iMo22578i) {
                            return StaggeredGridLayoutManager.this.getPosition(view);
                        }
                    }
                }
                i14 += i16;
            }
            return -1;
        }

        /* renamed from: i */
        public int m22416i(int i14, int i15, boolean z14) {
            return m22415h(i14, i15, false, false, z14);
        }

        /* renamed from: j */
        public int m22417j() {
            return this.f25840d;
        }

        /* renamed from: k */
        public int m22418k() {
            int i14 = this.f25839c;
            if (i14 != Integer.MIN_VALUE) {
                return i14;
            }
            m22410c();
            return this.f25839c;
        }

        /* renamed from: l */
        public int m22419l(int i14) {
            int i15 = this.f25839c;
            if (i15 != Integer.MIN_VALUE) {
                return i15;
            }
            if (this.f25837a.size() == 0) {
                return i14;
            }
            m22410c();
            return this.f25839c;
        }

        /* renamed from: m */
        public View m22420m(int i14, int i15) {
            View view = null;
            if (i15 != -1) {
                int size = this.f25837a.size() - 1;
                while (size >= 0) {
                    View view2 = this.f25837a.get(size);
                    StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager.f25795k && staggeredGridLayoutManager.getPosition(view2) >= i14) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager2 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager2.f25795k && staggeredGridLayoutManager2.getPosition(view2) <= i14) || !view2.hasFocusable()) {
                        break;
                    }
                    size--;
                    view = view2;
                }
                return view;
            }
            int size2 = this.f25837a.size();
            int i16 = 0;
            while (i16 < size2) {
                View view3 = this.f25837a.get(i16);
                StaggeredGridLayoutManager staggeredGridLayoutManager3 = StaggeredGridLayoutManager.this;
                if (staggeredGridLayoutManager3.f25795k && staggeredGridLayoutManager3.getPosition(view3) <= i14) {
                    break;
                }
                StaggeredGridLayoutManager staggeredGridLayoutManager4 = StaggeredGridLayoutManager.this;
                if ((!staggeredGridLayoutManager4.f25795k && staggeredGridLayoutManager4.getPosition(view3) >= i14) || !view3.hasFocusable()) {
                    break;
                }
                i16++;
                view = view3;
            }
            return view;
        }

        /* renamed from: n */
        public C4693c m22421n(View view) {
            return (C4693c) view.getLayoutParams();
        }

        /* renamed from: o */
        public int m22422o() {
            int i14 = this.f25838b;
            if (i14 != Integer.MIN_VALUE) {
                return i14;
            }
            m22411d();
            return this.f25838b;
        }

        /* renamed from: p */
        public int m22423p(int i14) {
            int i15 = this.f25838b;
            if (i15 != Integer.MIN_VALUE) {
                return i15;
            }
            if (this.f25837a.size() == 0) {
                return i14;
            }
            m22411d();
            return this.f25838b;
        }

        /* renamed from: q */
        public void m22424q() {
            this.f25838b = Integer.MIN_VALUE;
            this.f25839c = Integer.MIN_VALUE;
        }

        /* renamed from: r */
        public void m22425r(int i14) {
            int i15 = this.f25838b;
            if (i15 != Integer.MIN_VALUE) {
                this.f25838b = i15 + i14;
            }
            int i16 = this.f25839c;
            if (i16 != Integer.MIN_VALUE) {
                this.f25839c = i16 + i14;
            }
        }

        /* renamed from: s */
        public void m22426s() {
            int size = this.f25837a.size();
            View viewRemove = this.f25837a.remove(size - 1);
            C4693c c4693cM22421n = m22421n(viewRemove);
            c4693cM22421n.f25835h = null;
            if (c4693cM22421n.m22263c() || c4693cM22421n.m22262b()) {
                this.f25840d -= StaggeredGridLayoutManager.this.f25790f.mo22574e(viewRemove);
            }
            if (size == 1) {
                this.f25838b = Integer.MIN_VALUE;
            }
            this.f25839c = Integer.MIN_VALUE;
        }

        /* renamed from: t */
        public void m22427t() {
            View viewRemove = this.f25837a.remove(0);
            C4693c c4693cM22421n = m22421n(viewRemove);
            c4693cM22421n.f25835h = null;
            if (this.f25837a.size() == 0) {
                this.f25839c = Integer.MIN_VALUE;
            }
            if (c4693cM22421n.m22263c() || c4693cM22421n.m22262b()) {
                this.f25840d -= StaggeredGridLayoutManager.this.f25790f.mo22574e(viewRemove);
            }
            this.f25838b = Integer.MIN_VALUE;
        }

        /* renamed from: u */
        public void m22428u(View view) {
            C4693c c4693cM22421n = m22421n(view);
            c4693cM22421n.f25835h = this;
            this.f25837a.add(0, view);
            this.f25838b = Integer.MIN_VALUE;
            if (this.f25837a.size() == 1) {
                this.f25839c = Integer.MIN_VALUE;
            }
            if (c4693cM22421n.m22263c() || c4693cM22421n.m22262b()) {
                this.f25840d += StaggeredGridLayoutManager.this.f25790f.mo22574e(view);
            }
        }

        /* renamed from: v */
        public void m22429v(int i14) {
            this.f25838b = i14;
            this.f25839c = i14;
        }
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i14, int i15) {
        RecyclerView.AbstractC4678p.d properties = RecyclerView.AbstractC4678p.getProperties(context, attributeSet, i14, i15);
        setOrientation(properties.f25756a);
        m22357Z(properties.f25757b);
        setReverseLayout(properties.f25758c);
        this.f25794j = new C4706l();
        m22376v();
    }

    /* renamed from: O */
    private void m22332O(View view, int i14, int i15, boolean z14) {
        calculateItemDecorationsForChild(view, this.f25806v);
        C4693c c4693c = (C4693c) view.getLayoutParams();
        int i16 = ((ViewGroup.MarginLayoutParams) c4693c).leftMargin;
        Rect rect = this.f25806v;
        int iM22365h0 = m22365h0(i14, i16 + rect.left, ((ViewGroup.MarginLayoutParams) c4693c).rightMargin + rect.right);
        int i17 = ((ViewGroup.MarginLayoutParams) c4693c).topMargin;
        Rect rect2 = this.f25806v;
        int iM22365h02 = m22365h0(i15, i17 + rect2.top, ((ViewGroup.MarginLayoutParams) c4693c).bottomMargin + rect2.bottom);
        if (z14 ? shouldReMeasureChild(view, iM22365h0, iM22365h02, c4693c) : shouldMeasureChild(view, iM22365h0, iM22365h02, c4693c)) {
            view.measure(iM22365h0, iM22365h02);
        }
    }

    private int convertFocusDirectionToLayoutDirection(int i14) {
        return i14 != 1 ? i14 != 2 ? i14 != 17 ? i14 != 33 ? i14 != 66 ? (i14 == 130 && this.f25792h == 1) ? 1 : Integer.MIN_VALUE : this.f25792h == 0 ? 1 : Integer.MIN_VALUE : this.f25792h == 1 ? -1 : Integer.MIN_VALUE : this.f25792h == 0 ? -1 : Integer.MIN_VALUE : (this.f25792h != 1 && isLayoutRTL()) ? -1 : 1 : (this.f25792h != 1 && isLayoutRTL()) ? 1 : -1;
    }

    /* renamed from: A */
    public int m22333A() {
        View viewM22379y = this.f25796l ? m22379y(true) : m22380z(true);
        if (viewM22379y == null) {
            return -1;
        }
        return getPosition(viewM22379y);
    }

    /* renamed from: B */
    public final int m22334B(int i14) {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            int position = getPosition(getChildAt(childCount));
            if (position >= 0 && position < i14) {
                return position;
            }
        }
        return 0;
    }

    /* renamed from: C */
    public final void m22335C(RecyclerView.C4685w c4685w, RecyclerView.C4659a0 c4659a0, boolean z14) {
        int iMo22578i;
        int iM22339G = m22339G(Integer.MIN_VALUE);
        if (iM22339G != Integer.MIN_VALUE && (iMo22578i = this.f25790f.mo22578i() - iM22339G) > 0) {
            int i14 = iMo22578i - (-scrollBy(-iMo22578i, c4685w, c4659a0));
            if (!z14 || i14 <= 0) {
                return;
            }
            this.f25790f.mo22587r(i14);
        }
    }

    /* renamed from: D */
    public final void m22336D(RecyclerView.C4685w c4685w, RecyclerView.C4659a0 c4659a0, boolean z14) {
        int iMo22582m;
        int iM22342J = m22342J(Integer.MAX_VALUE);
        if (iM22342J != Integer.MAX_VALUE && (iMo22582m = iM22342J - this.f25790f.mo22582m()) > 0) {
            int iScrollBy = iMo22582m - scrollBy(iMo22582m, c4685w, c4659a0);
            if (!z14 || iScrollBy <= 0) {
                return;
            }
            this.f25790f.mo22587r(-iScrollBy);
        }
    }

    /* renamed from: E */
    public int m22337E() {
        if (getChildCount() == 0) {
            return 0;
        }
        return getPosition(getChildAt(0));
    }

    /* renamed from: F */
    public int m22338F() {
        int childCount = getChildCount();
        if (childCount == 0) {
            return 0;
        }
        return getPosition(getChildAt(childCount - 1));
    }

    /* renamed from: G */
    public final int m22339G(int i14) {
        int iM22419l = this.f25789e[0].m22419l(i14);
        for (int i15 = 1; i15 < this.f25788d; i15++) {
            int iM22419l2 = this.f25789e[i15].m22419l(i14);
            if (iM22419l2 > iM22419l) {
                iM22419l = iM22419l2;
            }
        }
        return iM22419l;
    }

    /* renamed from: H */
    public final int m22340H(int i14) {
        int iM22423p = this.f25789e[0].m22423p(i14);
        for (int i15 = 1; i15 < this.f25788d; i15++) {
            int iM22423p2 = this.f25789e[i15].m22423p(i14);
            if (iM22423p2 > iM22423p) {
                iM22423p = iM22423p2;
            }
        }
        return iM22423p;
    }

    /* renamed from: I */
    public final int m22341I(int i14) {
        int iM22419l = this.f25789e[0].m22419l(i14);
        for (int i15 = 1; i15 < this.f25788d; i15++) {
            int iM22419l2 = this.f25789e[i15].m22419l(i14);
            if (iM22419l2 < iM22419l) {
                iM22419l = iM22419l2;
            }
        }
        return iM22419l;
    }

    /* renamed from: J */
    public final int m22342J(int i14) {
        int iM22423p = this.f25789e[0].m22423p(i14);
        for (int i15 = 1; i15 < this.f25788d; i15++) {
            int iM22423p2 = this.f25789e[i15].m22423p(i14);
            if (iM22423p2 < iM22423p) {
                iM22423p = iM22423p2;
            }
        }
        return iM22423p;
    }

    /* renamed from: K */
    public final C4694d m22343K(C4706l c4706l) {
        int i14;
        int i15;
        int i16;
        if (m22349R(c4706l.f26012e)) {
            i15 = this.f25788d - 1;
            i14 = -1;
            i16 = -1;
        } else {
            i14 = this.f25788d;
            i15 = 0;
            i16 = 1;
        }
        C4694d c4694d = null;
        if (c4706l.f26012e == 1) {
            int iMo22582m = this.f25790f.mo22582m();
            int i17 = Integer.MAX_VALUE;
            while (i15 != i14) {
                C4694d c4694d2 = this.f25789e[i15];
                int iM22419l = c4694d2.m22419l(iMo22582m);
                if (iM22419l < i17) {
                    c4694d = c4694d2;
                    i17 = iM22419l;
                }
                i15 += i16;
            }
            return c4694d;
        }
        int iMo22578i = this.f25790f.mo22578i();
        int i18 = Integer.MIN_VALUE;
        while (i15 != i14) {
            C4694d c4694d3 = this.f25789e[i15];
            int iM22423p = c4694d3.m22423p(iMo22578i);
            if (iM22423p > i18) {
                c4694d = c4694d3;
                i18 = iM22423p;
            }
            i15 += i16;
        }
        return c4694d;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /* renamed from: L */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m22344L(int r7, int r8, int r9) {
        /*
            r6 = this;
            boolean r0 = r6.f25796l
            if (r0 == 0) goto L9
            int r0 = r6.m22338F()
            goto Ld
        L9:
            int r0 = r6.m22337E()
        Ld:
            r1 = 8
            if (r9 != r1) goto L1b
            if (r7 >= r8) goto L17
            int r2 = r8 + 1
        L15:
            r3 = r7
            goto L1e
        L17:
            int r2 = r7 + 1
            r3 = r8
            goto L1e
        L1b:
            int r2 = r7 + r8
            goto L15
        L1e:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r4 = r6.f25800p
            r4.m22388h(r3)
            r4 = 1
            if (r9 == r4) goto L3d
            r5 = 2
            if (r9 == r5) goto L37
            if (r9 == r1) goto L2c
            goto L42
        L2c:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r9 = r6.f25800p
            r9.m22391k(r7, r4)
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r7 = r6.f25800p
            r7.m22390j(r8, r4)
            goto L42
        L37:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r9 = r6.f25800p
            r9.m22391k(r7, r8)
            goto L42
        L3d:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r9 = r6.f25800p
            r9.m22390j(r7, r8)
        L42:
            if (r2 > r0) goto L45
            goto L57
        L45:
            boolean r7 = r6.f25796l
            if (r7 == 0) goto L4e
            int r7 = r6.m22337E()
            goto L52
        L4e:
            int r7 = r6.m22338F()
        L52:
            if (r3 > r7) goto L57
            r6.requestLayout()
        L57:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.m22344L(int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0086  */
    /* renamed from: M */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View m22345M() {
        /*
            r12 = this;
            int r0 = r12.getChildCount()
            int r1 = r0 + (-1)
            java.util.BitSet r2 = new java.util.BitSet
            int r3 = r12.f25788d
            r2.<init>(r3)
            int r3 = r12.f25788d
            r4 = 0
            r5 = 1
            r2.set(r4, r3, r5)
            int r3 = r12.f25792h
            r6 = -1
            if (r3 != r5) goto L21
            boolean r3 = r12.isLayoutRTL()
            if (r3 == 0) goto L21
            r3 = r5
            goto L22
        L21:
            r3 = r6
        L22:
            boolean r7 = r12.f25796l
            if (r7 == 0) goto L28
            r0 = r6
            goto L29
        L28:
            r1 = r4
        L29:
            if (r1 >= r0) goto L2c
            r6 = r5
        L2c:
            if (r1 == r0) goto La4
            android.view.View r7 = r12.getChildAt(r1)
            android.view.ViewGroup$LayoutParams r8 = r7.getLayoutParams()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$c r8 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.C4693c) r8
            androidx.recyclerview.widget.StaggeredGridLayoutManager$d r9 = r8.f25835h
            int r9 = r9.f25841e
            boolean r9 = r2.get(r9)
            if (r9 == 0) goto L52
            androidx.recyclerview.widget.StaggeredGridLayoutManager$d r9 = r8.f25835h
            boolean r9 = r12.m22373s(r9)
            if (r9 == 0) goto L4b
            goto La1
        L4b:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$d r9 = r8.f25835h
            int r9 = r9.f25841e
            r2.clear(r9)
        L52:
            boolean r9 = r8.f25836i
            if (r9 == 0) goto L57
            goto La2
        L57:
            int r9 = r1 + r6
            if (r9 == r0) goto La2
            android.view.View r9 = r12.getChildAt(r9)
            boolean r10 = r12.f25796l
            if (r10 == 0) goto L75
            androidx.recyclerview.widget.q r10 = r12.f25790f
            int r10 = r10.mo22573d(r7)
            androidx.recyclerview.widget.q r11 = r12.f25790f
            int r11 = r11.mo22573d(r9)
            if (r10 >= r11) goto L72
            goto La1
        L72:
            if (r10 != r11) goto La2
            goto L86
        L75:
            androidx.recyclerview.widget.q r10 = r12.f25790f
            int r10 = r10.mo22576g(r7)
            androidx.recyclerview.widget.q r11 = r12.f25790f
            int r11 = r11.mo22576g(r9)
            if (r10 <= r11) goto L84
            goto La1
        L84:
            if (r10 != r11) goto La2
        L86:
            android.view.ViewGroup$LayoutParams r9 = r9.getLayoutParams()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$c r9 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.C4693c) r9
            androidx.recyclerview.widget.StaggeredGridLayoutManager$d r8 = r8.f25835h
            int r8 = r8.f25841e
            androidx.recyclerview.widget.StaggeredGridLayoutManager$d r9 = r9.f25835h
            int r9 = r9.f25841e
            int r8 = r8 - r9
            if (r8 >= 0) goto L99
            r8 = r5
            goto L9a
        L99:
            r8 = r4
        L9a:
            if (r3 >= 0) goto L9e
            r9 = r5
            goto L9f
        L9e:
            r9 = r4
        L9f:
            if (r8 == r9) goto La2
        La1:
            return r7
        La2:
            int r1 = r1 + r6
            goto L2c
        La4:
            r12 = 0
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.m22345M():android.view.View");
    }

    /* renamed from: N */
    public void m22346N() {
        this.f25800p.m22382b();
        requestLayout();
    }

    /* renamed from: P */
    public final void m22347P(View view, C4693c c4693c, boolean z14) {
        if (c4693c.f25836i) {
            if (this.f25792h == 1) {
                m22332O(view, this.f25805u, RecyclerView.AbstractC4678p.getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingTop() + getPaddingBottom(), ((ViewGroup.MarginLayoutParams) c4693c).height, true), z14);
                return;
            } else {
                m22332O(view, RecyclerView.AbstractC4678p.getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight(), ((ViewGroup.MarginLayoutParams) c4693c).width, true), this.f25805u, z14);
                return;
            }
        }
        if (this.f25792h == 1) {
            m22332O(view, RecyclerView.AbstractC4678p.getChildMeasureSpec(this.f25793i, getWidthMode(), 0, ((ViewGroup.MarginLayoutParams) c4693c).width, false), RecyclerView.AbstractC4678p.getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingTop() + getPaddingBottom(), ((ViewGroup.MarginLayoutParams) c4693c).height, true), z14);
        } else {
            m22332O(view, RecyclerView.AbstractC4678p.getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight(), ((ViewGroup.MarginLayoutParams) c4693c).width, true), RecyclerView.AbstractC4678p.getChildMeasureSpec(this.f25793i, getHeightMode(), 0, ((ViewGroup.MarginLayoutParams) c4693c).height, false), z14);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x0155  */
    /* renamed from: Q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m22348Q(androidx.recyclerview.widget.RecyclerView.C4685w r9, androidx.recyclerview.widget.RecyclerView.C4659a0 r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.m22348Q(androidx.recyclerview.widget.RecyclerView$w, androidx.recyclerview.widget.RecyclerView$a0, boolean):void");
    }

    /* renamed from: R */
    public final boolean m22349R(int i14) {
        if (this.f25792h == 0) {
            return (i14 == -1) != this.f25796l;
        }
        return ((i14 == -1) == this.f25796l) == isLayoutRTL();
    }

    /* renamed from: S */
    public void m22350S(int i14, RecyclerView.C4659a0 c4659a0) {
        int iM22337E;
        int i15;
        if (i14 > 0) {
            iM22337E = m22338F();
            i15 = 1;
        } else {
            iM22337E = m22337E();
            i15 = -1;
        }
        this.f25794j.f26008a = true;
        m22362e0(iM22337E, c4659a0);
        m22356Y(i15);
        C4706l c4706l = this.f25794j;
        c4706l.f26010c = iM22337E + c4706l.f26011d;
        c4706l.f26009b = Math.abs(i14);
    }

    /* renamed from: T */
    public final void m22351T(View view) {
        for (int i14 = this.f25788d - 1; i14 >= 0; i14--) {
            this.f25789e[i14].m22428u(view);
        }
    }

    /* renamed from: U */
    public final void m22352U(RecyclerView.C4685w c4685w, C4706l c4706l) {
        if (!c4706l.f26008a || c4706l.f26016i) {
            return;
        }
        if (c4706l.f26009b == 0) {
            if (c4706l.f26012e == -1) {
                m22353V(c4685w, c4706l.f26014g);
                return;
            } else {
                m22354W(c4685w, c4706l.f26013f);
                return;
            }
        }
        if (c4706l.f26012e != -1) {
            int iM22341I = m22341I(c4706l.f26014g) - c4706l.f26014g;
            m22354W(c4685w, iM22341I < 0 ? c4706l.f26013f : Math.min(iM22341I, c4706l.f26009b) + c4706l.f26013f);
        } else {
            int i14 = c4706l.f26013f;
            int iM22340H = i14 - m22340H(i14);
            m22353V(c4685w, iM22340H < 0 ? c4706l.f26014g : c4706l.f26014g - Math.min(iM22340H, c4706l.f26009b));
        }
    }

    /* renamed from: V */
    public final void m22353V(RecyclerView.C4685w c4685w, int i14) {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (this.f25790f.mo22576g(childAt) < i14 || this.f25790f.mo22586q(childAt) < i14) {
                return;
            }
            C4693c c4693c = (C4693c) childAt.getLayoutParams();
            if (c4693c.f25836i) {
                for (int i15 = 0; i15 < this.f25788d; i15++) {
                    if (this.f25789e[i15].f25837a.size() == 1) {
                        return;
                    }
                }
                for (int i16 = 0; i16 < this.f25788d; i16++) {
                    this.f25789e[i16].m22426s();
                }
            } else if (c4693c.f25835h.f25837a.size() == 1) {
                return;
            } else {
                c4693c.f25835h.m22426s();
            }
            removeAndRecycleView(childAt, c4685w);
        }
    }

    /* renamed from: W */
    public final void m22354W(RecyclerView.C4685w c4685w, int i14) {
        while (getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (this.f25790f.mo22573d(childAt) > i14 || this.f25790f.mo22585p(childAt) > i14) {
                return;
            }
            C4693c c4693c = (C4693c) childAt.getLayoutParams();
            if (c4693c.f25836i) {
                for (int i15 = 0; i15 < this.f25788d; i15++) {
                    if (this.f25789e[i15].f25837a.size() == 1) {
                        return;
                    }
                }
                for (int i16 = 0; i16 < this.f25788d; i16++) {
                    this.f25789e[i16].m22427t();
                }
            } else if (c4693c.f25835h.f25837a.size() == 1) {
                return;
            } else {
                c4693c.f25835h.m22427t();
            }
            removeAndRecycleView(childAt, c4685w);
        }
    }

    /* renamed from: X */
    public final void m22355X() {
        if (this.f25791g.mo22580k() == 1073741824) {
            return;
        }
        int childCount = getChildCount();
        float fMax = 0.0f;
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            float fMo22574e = this.f25791g.mo22574e(childAt);
            if (fMo22574e >= fMax) {
                if (((C4693c) childAt.getLayoutParams()).m22407e()) {
                    fMo22574e = (fMo22574e * 1.0f) / this.f25788d;
                }
                fMax = Math.max(fMax, fMo22574e);
            }
        }
        int i15 = this.f25793i;
        int iRound = Math.round(fMax * this.f25788d);
        if (this.f25791g.mo22580k() == Integer.MIN_VALUE) {
            iRound = Math.min(iRound, this.f25791g.mo22583n());
        }
        m22363f0(iRound);
        if (this.f25793i == i15) {
            return;
        }
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt2 = getChildAt(i16);
            C4693c c4693c = (C4693c) childAt2.getLayoutParams();
            if (!c4693c.f25836i) {
                if (isLayoutRTL() && this.f25792h == 1) {
                    int i17 = this.f25788d;
                    int i18 = c4693c.f25835h.f25841e;
                    childAt2.offsetLeftAndRight(((-((i17 - 1) - i18)) * this.f25793i) - ((-((i17 - 1) - i18)) * i15));
                } else {
                    int i19 = c4693c.f25835h.f25841e;
                    int i24 = this.f25793i * i19;
                    int i25 = i19 * i15;
                    if (this.f25792h == 1) {
                        childAt2.offsetLeftAndRight(i24 - i25);
                    } else {
                        childAt2.offsetTopAndBottom(i24 - i25);
                    }
                }
            }
        }
    }

    /* renamed from: Y */
    public final void m22356Y(int i14) {
        C4706l c4706l = this.f25794j;
        c4706l.f26012e = i14;
        c4706l.f26011d = this.f25796l != (i14 == -1) ? -1 : 1;
    }

    /* renamed from: Z */
    public void m22357Z(int i14) {
        assertNotInLayoutOrScroll(null);
        if (i14 != this.f25788d) {
            m22346N();
            this.f25788d = i14;
            this.f25797m = new BitSet(this.f25788d);
            this.f25789e = new C4694d[this.f25788d];
            for (int i15 = 0; i15 < this.f25788d; i15++) {
                this.f25789e[i15] = new C4694d(i15);
            }
            requestLayout();
        }
    }

    /* renamed from: a0 */
    public final void m22358a0(int i14, int i15) {
        for (int i16 = 0; i16 < this.f25788d; i16++) {
            if (!this.f25789e[i16].f25837a.isEmpty()) {
                m22364g0(this.f25789e[i16], i14, i15);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public void assertNotInLayoutOrScroll(String str) {
        if (this.f25804t == null) {
            super.assertNotInLayoutOrScroll(str);
        }
    }

    /* renamed from: b0 */
    public final boolean m22359b0(RecyclerView.C4659a0 c4659a0, C4692b c4692b) {
        c4692b.f25828a = this.f25802r ? m22334B(c4659a0.m22199b()) : m22378x(c4659a0.m22199b());
        c4692b.f25829b = Integer.MIN_VALUE;
        return true;
    }

    /* renamed from: c0 */
    public boolean m22360c0(RecyclerView.C4659a0 c4659a0, C4692b c4692b) {
        int i14;
        if (!c4659a0.m22202e() && (i14 = this.f25798n) != -1) {
            if (i14 >= 0 && i14 < c4659a0.m22199b()) {
                SavedState savedState = this.f25804t;
                if (savedState == null || savedState.f25817d == -1 || savedState.f25819f < 1) {
                    View viewFindViewByPosition = findViewByPosition(this.f25798n);
                    if (viewFindViewByPosition != null) {
                        c4692b.f25828a = this.f25796l ? m22338F() : m22337E();
                        if (this.f25799o != Integer.MIN_VALUE) {
                            if (c4692b.f25830c) {
                                c4692b.f25829b = (this.f25790f.mo22578i() - this.f25799o) - this.f25790f.mo22573d(viewFindViewByPosition);
                            } else {
                                c4692b.f25829b = (this.f25790f.mo22582m() + this.f25799o) - this.f25790f.mo22576g(viewFindViewByPosition);
                            }
                            return true;
                        }
                        if (this.f25790f.mo22574e(viewFindViewByPosition) > this.f25790f.mo22583n()) {
                            c4692b.f25829b = c4692b.f25830c ? this.f25790f.mo22578i() : this.f25790f.mo22582m();
                            return true;
                        }
                        int iMo22576g = this.f25790f.mo22576g(viewFindViewByPosition) - this.f25790f.mo22582m();
                        if (iMo22576g < 0) {
                            c4692b.f25829b = -iMo22576g;
                            return true;
                        }
                        int iMo22578i = this.f25790f.mo22578i() - this.f25790f.mo22573d(viewFindViewByPosition);
                        if (iMo22578i < 0) {
                            c4692b.f25829b = iMo22578i;
                            return true;
                        }
                        c4692b.f25829b = Integer.MIN_VALUE;
                    } else {
                        int i15 = this.f25798n;
                        c4692b.f25828a = i15;
                        int i16 = this.f25799o;
                        if (i16 == Integer.MIN_VALUE) {
                            c4692b.f25830c = m22371q(i15) == 1;
                            c4692b.m22403a();
                        } else {
                            c4692b.m22404b(i16);
                        }
                        c4692b.f25831d = true;
                    }
                } else {
                    c4692b.f25829b = Integer.MIN_VALUE;
                    c4692b.f25828a = this.f25798n;
                }
                return true;
            }
            this.f25798n = -1;
            this.f25799o = Integer.MIN_VALUE;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public boolean canScrollHorizontally() {
        return this.f25792h == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public boolean canScrollVertically() {
        return this.f25792h == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public boolean checkLayoutParams(RecyclerView.C4679q c4679q) {
        return c4679q instanceof C4693c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public void collectAdjacentPrefetchPositions(int i14, int i15, RecyclerView.C4659a0 c4659a0, RecyclerView.AbstractC4678p.c cVar) {
        int iM22419l;
        int iM22423p;
        if (this.f25792h != 0) {
            i14 = i15;
        }
        if (getChildCount() == 0 || i14 == 0) {
            return;
        }
        m22350S(i14, c4659a0);
        int[] iArr = this.f25810z;
        if (iArr == null || iArr.length < this.f25788d) {
            this.f25810z = new int[this.f25788d];
        }
        int i16 = 0;
        for (int i17 = 0; i17 < this.f25788d; i17++) {
            C4706l c4706l = this.f25794j;
            if (c4706l.f26011d == -1) {
                iM22419l = c4706l.f26013f;
                iM22423p = this.f25789e[i17].m22423p(iM22419l);
            } else {
                iM22419l = this.f25789e[i17].m22419l(c4706l.f26014g);
                iM22423p = this.f25794j.f26014g;
            }
            int i18 = iM22419l - iM22423p;
            if (i18 >= 0) {
                this.f25810z[i16] = i18;
                i16++;
            }
        }
        Arrays.sort(this.f25810z, 0, i16);
        for (int i19 = 0; i19 < i16 && this.f25794j.m22562a(c4659a0); i19++) {
            cVar.mo22260a(this.f25794j.f26010c, this.f25810z[i19]);
            C4706l c4706l2 = this.f25794j;
            c4706l2.f26010c += c4706l2.f26011d;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public int computeHorizontalScrollExtent(RecyclerView.C4659a0 c4659a0) {
        return computeScrollExtent(c4659a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public int computeHorizontalScrollOffset(RecyclerView.C4659a0 c4659a0) {
        return computeScrollOffset(c4659a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public int computeHorizontalScrollRange(RecyclerView.C4659a0 c4659a0) {
        return computeScrollRange(c4659a0);
    }

    public final int computeScrollExtent(RecyclerView.C4659a0 c4659a0) {
        if (getChildCount() == 0) {
            return 0;
        }
        return C4714t.m22604a(c4659a0, this.f25790f, m22380z(!this.f25809y), m22379y(!this.f25809y), this, this.f25809y);
    }

    public final int computeScrollOffset(RecyclerView.C4659a0 c4659a0) {
        if (getChildCount() == 0) {
            return 0;
        }
        return C4714t.m22605b(c4659a0, this.f25790f, m22380z(!this.f25809y), m22379y(!this.f25809y), this, this.f25809y, this.f25796l);
    }

    public final int computeScrollRange(RecyclerView.C4659a0 c4659a0) {
        if (getChildCount() == 0) {
            return 0;
        }
        return C4714t.m22606c(c4659a0, this.f25790f, m22380z(!this.f25809y), m22379y(!this.f25809y), this, this.f25809y);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4688z.b
    public PointF computeScrollVectorForPosition(int i14) {
        int iM22371q = m22371q(i14);
        PointF pointF = new PointF();
        if (iM22371q == 0) {
            return null;
        }
        if (this.f25792h == 0) {
            pointF.x = iM22371q;
            pointF.y = 0.0f;
            return pointF;
        }
        pointF.x = 0.0f;
        pointF.y = iM22371q;
        return pointF;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public int computeVerticalScrollExtent(RecyclerView.C4659a0 c4659a0) {
        return computeScrollExtent(c4659a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public int computeVerticalScrollOffset(RecyclerView.C4659a0 c4659a0) {
        return computeScrollOffset(c4659a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public int computeVerticalScrollRange(RecyclerView.C4659a0 c4659a0) {
        return computeScrollRange(c4659a0);
    }

    /* renamed from: d0 */
    public void m22361d0(RecyclerView.C4659a0 c4659a0, C4692b c4692b) {
        if (m22360c0(c4659a0, c4692b) || m22359b0(c4659a0, c4692b)) {
            return;
        }
        c4692b.m22403a();
        c4692b.f25828a = 0;
    }

    /* renamed from: e0 */
    public final void m22362e0(int i14, RecyclerView.C4659a0 c4659a0) {
        int iMo22583n;
        int iMo22583n2;
        int iM22200c;
        C4706l c4706l = this.f25794j;
        boolean z14 = false;
        c4706l.f26009b = 0;
        c4706l.f26010c = i14;
        if (!isSmoothScrolling() || (iM22200c = c4659a0.m22200c()) == -1) {
            iMo22583n = 0;
            iMo22583n2 = 0;
        } else {
            if (this.f25796l == (iM22200c < i14)) {
                iMo22583n = this.f25790f.mo22583n();
                iMo22583n2 = 0;
            } else {
                iMo22583n2 = this.f25790f.mo22583n();
                iMo22583n = 0;
            }
        }
        if (getClipToPadding()) {
            this.f25794j.f26013f = this.f25790f.mo22582m() - iMo22583n2;
            this.f25794j.f26014g = this.f25790f.mo22578i() + iMo22583n;
        } else {
            this.f25794j.f26014g = this.f25790f.mo22577h() + iMo22583n;
            this.f25794j.f26013f = -iMo22583n2;
        }
        C4706l c4706l2 = this.f25794j;
        c4706l2.f26015h = false;
        c4706l2.f26008a = true;
        if (this.f25790f.mo22580k() == 0 && this.f25790f.mo22577h() == 0) {
            z14 = true;
        }
        c4706l2.f26016i = z14;
    }

    /* renamed from: f0 */
    public void m22363f0(int i14) {
        this.f25793i = i14 / this.f25788d;
        this.f25805u = View.MeasureSpec.makeMeasureSpec(i14, this.f25791g.mo22580k());
    }

    /* renamed from: g0 */
    public final void m22364g0(C4694d c4694d, int i14, int i15) {
        int iM22417j = c4694d.m22417j();
        if (i14 == -1) {
            if (c4694d.m22422o() + iM22417j <= i15) {
                this.f25797m.set(c4694d.f25841e, false);
            }
        } else if (c4694d.m22418k() - iM22417j >= i15) {
            this.f25797m.set(c4694d.f25841e, false);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public RecyclerView.C4679q generateDefaultLayoutParams() {
        return this.f25792h == 0 ? new C4693c(-2, -1) : new C4693c(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public RecyclerView.C4679q generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new C4693c(context, attributeSet);
    }

    /* renamed from: h0 */
    public final int m22365h0(int i14, int i15, int i16) {
        int mode;
        return (!(i15 == 0 && i16 == 0) && ((mode = View.MeasureSpec.getMode(i14)) == Integer.MIN_VALUE || mode == 1073741824)) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i14) - i15) - i16), mode) : i14;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public boolean isAutoMeasureEnabled() {
        return this.f25801q != 0;
    }

    public boolean isLayoutRTL() {
        return getLayoutDirection() == 1;
    }

    /* renamed from: l */
    public final void m22366l(View view) {
        for (int i14 = this.f25788d - 1; i14 >= 0; i14--) {
            this.f25789e[i14].m22408a(view);
        }
    }

    /* renamed from: m */
    public final void m22367m(C4692b c4692b) {
        SavedState savedState = this.f25804t;
        int i14 = savedState.f25819f;
        if (i14 > 0) {
            if (i14 == this.f25788d) {
                for (int i15 = 0; i15 < this.f25788d; i15++) {
                    this.f25789e[i15].m22412e();
                    SavedState savedState2 = this.f25804t;
                    int iMo22578i = savedState2.f25820g[i15];
                    if (iMo22578i != Integer.MIN_VALUE) {
                        iMo22578i += savedState2.f25825l ? this.f25790f.mo22578i() : this.f25790f.mo22582m();
                    }
                    this.f25789e[i15].m22429v(iMo22578i);
                }
            } else {
                savedState.m22400b();
                SavedState savedState3 = this.f25804t;
                savedState3.f25817d = savedState3.f25818e;
            }
        }
        SavedState savedState4 = this.f25804t;
        this.f25803s = savedState4.f25826m;
        setReverseLayout(savedState4.f25824k);
        resolveShouldLayoutReverse();
        SavedState savedState5 = this.f25804t;
        int i16 = savedState5.f25817d;
        if (i16 != -1) {
            this.f25798n = i16;
            c4692b.f25830c = savedState5.f25825l;
        } else {
            c4692b.f25830c = this.f25796l;
        }
        if (savedState5.f25821h > 1) {
            LazySpanLookup lazySpanLookup = this.f25800p;
            lazySpanLookup.f25811a = savedState5.f25822i;
            lazySpanLookup.f25812b = savedState5.f25823j;
        }
    }

    /* renamed from: n */
    public boolean m22368n() {
        int iM22419l = this.f25789e[0].m22419l(Integer.MIN_VALUE);
        for (int i14 = 1; i14 < this.f25788d; i14++) {
            if (this.f25789e[i14].m22419l(Integer.MIN_VALUE) != iM22419l) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: o */
    public boolean m22369o() {
        int iM22423p = this.f25789e[0].m22423p(Integer.MIN_VALUE);
        for (int i14 = 1; i14 < this.f25788d; i14++) {
            if (this.f25789e[i14].m22423p(Integer.MIN_VALUE) != iM22423p) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public void offsetChildrenHorizontal(int i14) {
        super.offsetChildrenHorizontal(i14);
        for (int i15 = 0; i15 < this.f25788d; i15++) {
            this.f25789e[i15].m22425r(i14);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public void offsetChildrenVertical(int i14) {
        super.offsetChildrenVertical(i14);
        for (int i15 = 0; i15 < this.f25788d; i15++) {
            this.f25789e[i15].m22425r(i14);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public void onAdapterChanged(RecyclerView.AbstractC4670h abstractC4670h, RecyclerView.AbstractC4670h abstractC4670h2) {
        this.f25800p.m22382b();
        for (int i14 = 0; i14 < this.f25788d; i14++) {
            this.f25789e[i14].m22412e();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.C4685w c4685w) {
        super.onDetachedFromWindow(recyclerView, c4685w);
        removeCallbacks(this.f25787A);
        for (int i14 = 0; i14 < this.f25788d; i14++) {
            this.f25789e[i14].m22412e();
        }
        recyclerView.requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public View onFocusSearchFailed(View view, int i14, RecyclerView.C4685w c4685w, RecyclerView.C4659a0 c4659a0) {
        View viewFindContainingItemView;
        View viewM22420m;
        if (getChildCount() == 0 || (viewFindContainingItemView = findContainingItemView(view)) == null) {
            return null;
        }
        resolveShouldLayoutReverse();
        int iConvertFocusDirectionToLayoutDirection = convertFocusDirectionToLayoutDirection(i14);
        if (iConvertFocusDirectionToLayoutDirection == Integer.MIN_VALUE) {
            return null;
        }
        C4693c c4693c = (C4693c) viewFindContainingItemView.getLayoutParams();
        boolean z14 = c4693c.f25836i;
        C4694d c4694d = c4693c.f25835h;
        int iM22338F = iConvertFocusDirectionToLayoutDirection == 1 ? m22338F() : m22337E();
        m22362e0(iM22338F, c4659a0);
        m22356Y(iConvertFocusDirectionToLayoutDirection);
        C4706l c4706l = this.f25794j;
        c4706l.f26010c = c4706l.f26011d + iM22338F;
        c4706l.f26009b = (int) (this.f25790f.mo22583n() * 0.33333334f);
        C4706l c4706l2 = this.f25794j;
        c4706l2.f26015h = true;
        c4706l2.f26008a = false;
        m22377w(c4685w, c4706l2, c4659a0);
        this.f25802r = this.f25796l;
        if (!z14 && (viewM22420m = c4694d.m22420m(iM22338F, iConvertFocusDirectionToLayoutDirection)) != null && viewM22420m != viewFindContainingItemView) {
            return viewM22420m;
        }
        if (m22349R(iConvertFocusDirectionToLayoutDirection)) {
            for (int i15 = this.f25788d - 1; i15 >= 0; i15--) {
                View viewM22420m2 = this.f25789e[i15].m22420m(iM22338F, iConvertFocusDirectionToLayoutDirection);
                if (viewM22420m2 != null && viewM22420m2 != viewFindContainingItemView) {
                    return viewM22420m2;
                }
            }
        } else {
            for (int i16 = 0; i16 < this.f25788d; i16++) {
                View viewM22420m3 = this.f25789e[i16].m22420m(iM22338F, iConvertFocusDirectionToLayoutDirection);
                if (viewM22420m3 != null && viewM22420m3 != viewFindContainingItemView) {
                    return viewM22420m3;
                }
            }
        }
        boolean z15 = (this.f25795k ^ true) == (iConvertFocusDirectionToLayoutDirection == -1);
        if (!z14) {
            View viewFindViewByPosition = findViewByPosition(z15 ? c4694d.m22413f() : c4694d.m22414g());
            if (viewFindViewByPosition != null && viewFindViewByPosition != viewFindContainingItemView) {
                return viewFindViewByPosition;
            }
        }
        if (m22349R(iConvertFocusDirectionToLayoutDirection)) {
            for (int i17 = this.f25788d - 1; i17 >= 0; i17--) {
                if (i17 != c4694d.f25841e) {
                    View viewFindViewByPosition2 = findViewByPosition(z15 ? this.f25789e[i17].m22413f() : this.f25789e[i17].m22414g());
                    if (viewFindViewByPosition2 != null && viewFindViewByPosition2 != viewFindContainingItemView) {
                        return viewFindViewByPosition2;
                    }
                }
            }
        } else {
            for (int i18 = 0; i18 < this.f25788d; i18++) {
                View viewFindViewByPosition3 = findViewByPosition(z15 ? this.f25789e[i18].m22413f() : this.f25789e[i18].m22414g());
                if (viewFindViewByPosition3 != null && viewFindViewByPosition3 != viewFindContainingItemView) {
                    return viewFindViewByPosition3;
                }
            }
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            View viewM22380z = m22380z(false);
            View viewM22379y = m22379y(false);
            if (viewM22380z == null || viewM22379y == null) {
                return;
            }
            int position = getPosition(viewM22380z);
            int position2 = getPosition(viewM22379y);
            if (position < position2) {
                accessibilityEvent.setFromIndex(position);
                accessibilityEvent.setToIndex(position2);
            } else {
                accessibilityEvent.setFromIndex(position2);
                accessibilityEvent.setToIndex(position);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public void onItemsAdded(RecyclerView recyclerView, int i14, int i15) {
        m22344L(i14, i15, 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public void onItemsChanged(RecyclerView recyclerView) {
        this.f25800p.m22382b();
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public void onItemsMoved(RecyclerView recyclerView, int i14, int i15, int i16) {
        m22344L(i14, i15, 8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public void onItemsRemoved(RecyclerView recyclerView, int i14, int i15) {
        m22344L(i14, i15, 2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public void onItemsUpdated(RecyclerView recyclerView, int i14, int i15, Object obj) {
        m22344L(i14, i15, 4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public void onLayoutChildren(RecyclerView.C4685w c4685w, RecyclerView.C4659a0 c4659a0) {
        m22348Q(c4685w, c4659a0, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public void onLayoutCompleted(RecyclerView.C4659a0 c4659a0) {
        super.onLayoutCompleted(c4659a0);
        this.f25798n = -1;
        this.f25799o = Integer.MIN_VALUE;
        this.f25804t = null;
        this.f25807w.m22405c();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.f25804t = savedState;
            if (this.f25798n != -1) {
                savedState.m22399a();
                this.f25804t.m22400b();
            }
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public Parcelable onSaveInstanceState() {
        int iM22423p;
        int iMo22582m;
        int[] iArr;
        if (this.f25804t != null) {
            return new SavedState(this.f25804t);
        }
        SavedState savedState = new SavedState();
        savedState.f25824k = this.f25795k;
        savedState.f25825l = this.f25802r;
        savedState.f25826m = this.f25803s;
        LazySpanLookup lazySpanLookup = this.f25800p;
        if (lazySpanLookup == null || (iArr = lazySpanLookup.f25811a) == null) {
            savedState.f25821h = 0;
        } else {
            savedState.f25822i = iArr;
            savedState.f25821h = iArr.length;
            savedState.f25823j = lazySpanLookup.f25812b;
        }
        if (getChildCount() <= 0) {
            savedState.f25817d = -1;
            savedState.f25818e = -1;
            savedState.f25819f = 0;
            return savedState;
        }
        savedState.f25817d = this.f25802r ? m22338F() : m22337E();
        savedState.f25818e = m22333A();
        int i14 = this.f25788d;
        savedState.f25819f = i14;
        savedState.f25820g = new int[i14];
        for (int i15 = 0; i15 < this.f25788d; i15++) {
            if (this.f25802r) {
                iM22423p = this.f25789e[i15].m22419l(Integer.MIN_VALUE);
                if (iM22423p != Integer.MIN_VALUE) {
                    iMo22582m = this.f25790f.mo22578i();
                    iM22423p -= iMo22582m;
                }
            } else {
                iM22423p = this.f25789e[i15].m22423p(Integer.MIN_VALUE);
                if (iM22423p != Integer.MIN_VALUE) {
                    iMo22582m = this.f25790f.mo22582m();
                    iM22423p -= iMo22582m;
                }
            }
            savedState.f25820g[i15] = iM22423p;
        }
        return savedState;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public void onScrollStateChanged(int i14) {
        if (i14 == 0) {
            m22372r();
        }
    }

    /* renamed from: p */
    public final void m22370p(View view, C4693c c4693c, C4706l c4706l) {
        if (c4706l.f26012e == 1) {
            if (c4693c.f25836i) {
                m22366l(view);
                return;
            } else {
                c4693c.f25835h.m22408a(view);
                return;
            }
        }
        if (c4693c.f25836i) {
            m22351T(view);
        } else {
            c4693c.f25835h.m22428u(view);
        }
    }

    /* renamed from: q */
    public final int m22371q(int i14) {
        if (getChildCount() == 0) {
            return this.f25796l ? 1 : -1;
        }
        return (i14 < m22337E()) != this.f25796l ? -1 : 1;
    }

    /* renamed from: r */
    public boolean m22372r() {
        int iM22337E;
        int iM22338F;
        if (getChildCount() == 0 || this.f25801q == 0 || !isAttachedToWindow()) {
            return false;
        }
        if (this.f25796l) {
            iM22337E = m22338F();
            iM22338F = m22337E();
        } else {
            iM22337E = m22337E();
            iM22338F = m22338F();
        }
        if (iM22337E == 0 && m22345M() != null) {
            this.f25800p.m22382b();
            requestSimpleAnimationsInNextLayout();
            requestLayout();
            return true;
        }
        if (!this.f25808x) {
            return false;
        }
        int i14 = this.f25796l ? -1 : 1;
        int i15 = iM22338F + 1;
        LazySpanLookup.FullSpanItem fullSpanItemM22385e = this.f25800p.m22385e(iM22337E, i15, i14, true);
        if (fullSpanItemM22385e == null) {
            this.f25808x = false;
            this.f25800p.m22384d(i15);
            return false;
        }
        LazySpanLookup.FullSpanItem fullSpanItemM22385e2 = this.f25800p.m22385e(iM22337E, fullSpanItemM22385e.f25813d, i14 * (-1), true);
        if (fullSpanItemM22385e2 == null) {
            this.f25800p.m22384d(fullSpanItemM22385e.f25813d);
        } else {
            this.f25800p.m22384d(fullSpanItemM22385e2.f25813d + 1);
        }
        requestSimpleAnimationsInNextLayout();
        requestLayout();
        return true;
    }

    public final void resolveShouldLayoutReverse() {
        if (this.f25792h == 1 || !isLayoutRTL()) {
            this.f25796l = this.f25795k;
        } else {
            this.f25796l = !this.f25795k;
        }
    }

    /* renamed from: s */
    public final boolean m22373s(C4694d c4694d) {
        boolean z14;
        if (!this.f25796l) {
            if (c4694d.m22422o() > this.f25790f.mo22582m()) {
                z14 = c4694d.m22421n(c4694d.f25837a.get(0)).f25836i;
                return !z14;
            }
            return false;
        }
        if (c4694d.m22418k() < this.f25790f.mo22578i()) {
            z14 = c4694d.m22421n(c4694d.f25837a.get(r2.size() - 1)).f25836i;
            return !z14;
        }
        return false;
    }

    public int scrollBy(int i14, RecyclerView.C4685w c4685w, RecyclerView.C4659a0 c4659a0) {
        if (getChildCount() == 0 || i14 == 0) {
            return 0;
        }
        m22350S(i14, c4659a0);
        int iM22377w = m22377w(c4685w, this.f25794j, c4659a0);
        if (this.f25794j.f26009b >= iM22377w) {
            i14 = i14 < 0 ? -iM22377w : iM22377w;
        }
        this.f25790f.mo22587r(-i14);
        this.f25802r = this.f25796l;
        C4706l c4706l = this.f25794j;
        c4706l.f26009b = 0;
        m22352U(c4685w, c4706l);
        return i14;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public int scrollHorizontallyBy(int i14, RecyclerView.C4685w c4685w, RecyclerView.C4659a0 c4659a0) {
        return scrollBy(i14, c4685w, c4659a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public void scrollToPosition(int i14) {
        SavedState savedState = this.f25804t;
        if (savedState != null && savedState.f25817d != i14) {
            savedState.m22399a();
        }
        this.f25798n = i14;
        this.f25799o = Integer.MIN_VALUE;
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public int scrollVerticallyBy(int i14, RecyclerView.C4685w c4685w, RecyclerView.C4659a0 c4659a0) {
        return scrollBy(i14, c4685w, c4659a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public void setMeasuredDimension(Rect rect, int i14, int i15) {
        int iChooseSize;
        int iChooseSize2;
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        if (this.f25792h == 1) {
            iChooseSize2 = RecyclerView.AbstractC4678p.chooseSize(i15, rect.height() + paddingTop, getMinimumHeight());
            iChooseSize = RecyclerView.AbstractC4678p.chooseSize(i14, (this.f25793i * this.f25788d) + paddingLeft, getMinimumWidth());
        } else {
            iChooseSize = RecyclerView.AbstractC4678p.chooseSize(i14, rect.width() + paddingLeft, getMinimumWidth());
            iChooseSize2 = RecyclerView.AbstractC4678p.chooseSize(i15, (this.f25793i * this.f25788d) + paddingTop, getMinimumHeight());
        }
        setMeasuredDimension(iChooseSize, iChooseSize2);
    }

    public void setOrientation(int i14) {
        if (i14 != 0 && i14 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        assertNotInLayoutOrScroll(null);
        if (i14 == this.f25792h) {
            return;
        }
        this.f25792h = i14;
        AbstractC4711q abstractC4711q = this.f25790f;
        this.f25790f = this.f25791g;
        this.f25791g = abstractC4711q;
        requestLayout();
    }

    public void setReverseLayout(boolean z14) {
        assertNotInLayoutOrScroll(null);
        SavedState savedState = this.f25804t;
        if (savedState != null && savedState.f25824k != z14) {
            savedState.f25824k = z14;
        }
        this.f25795k = z14;
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.C4659a0 c4659a0, int i14) {
        C4707m c4707m = new C4707m(recyclerView.getContext());
        c4707m.setTargetPosition(i14);
        startSmoothScroll(c4707m);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public boolean supportsPredictiveItemAnimations() {
        return this.f25804t == null;
    }

    /* renamed from: t */
    public final LazySpanLookup.FullSpanItem m22374t(int i14) {
        LazySpanLookup.FullSpanItem fullSpanItem = new LazySpanLookup.FullSpanItem();
        fullSpanItem.f25815f = new int[this.f25788d];
        for (int i15 = 0; i15 < this.f25788d; i15++) {
            fullSpanItem.f25815f[i15] = i14 - this.f25789e[i15].m22419l(i14);
        }
        return fullSpanItem;
    }

    /* renamed from: u */
    public final LazySpanLookup.FullSpanItem m22375u(int i14) {
        LazySpanLookup.FullSpanItem fullSpanItem = new LazySpanLookup.FullSpanItem();
        fullSpanItem.f25815f = new int[this.f25788d];
        for (int i15 = 0; i15 < this.f25788d; i15++) {
            fullSpanItem.f25815f[i15] = this.f25789e[i15].m22423p(i14) - i14;
        }
        return fullSpanItem;
    }

    /* renamed from: v */
    public final void m22376v() {
        this.f25790f = AbstractC4711q.m22571b(this, this.f25792h);
        this.f25791g = AbstractC4711q.m22571b(this, 1 - this.f25792h);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* renamed from: w */
    public final int m22377w(RecyclerView.C4685w c4685w, C4706l c4706l, RecyclerView.C4659a0 c4659a0) {
        C4694d c4694dM22343K;
        int iM22342J;
        int iMo22574e;
        int iMo22582m;
        int iMo22574e2;
        StaggeredGridLayoutManager staggeredGridLayoutManager;
        StaggeredGridLayoutManager staggeredGridLayoutManager2 = this;
        ?? r84 = 0;
        staggeredGridLayoutManager2.f25797m.set(0, staggeredGridLayoutManager2.f25788d, true);
        int i14 = staggeredGridLayoutManager2.f25794j.f26016i ? c4706l.f26012e == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE : c4706l.f26012e == 1 ? c4706l.f26014g + c4706l.f26009b : c4706l.f26013f - c4706l.f26009b;
        staggeredGridLayoutManager2.m22358a0(c4706l.f26012e, i14);
        int iMo22578i = staggeredGridLayoutManager2.f25796l ? staggeredGridLayoutManager2.f25790f.mo22578i() : staggeredGridLayoutManager2.f25790f.mo22582m();
        boolean z14 = false;
        StaggeredGridLayoutManager staggeredGridLayoutManager3 = staggeredGridLayoutManager2;
        while (c4706l.m22562a(c4659a0) && (staggeredGridLayoutManager3.f25794j.f26016i || !staggeredGridLayoutManager3.f25797m.isEmpty())) {
            View viewM22563b = c4706l.m22563b(c4685w);
            C4693c c4693c = (C4693c) viewM22563b.getLayoutParams();
            int iM22261a = c4693c.m22261a();
            int iM22387g = staggeredGridLayoutManager3.f25800p.m22387g(iM22261a);
            boolean z15 = iM22387g == -1 ? true : r84;
            if (z15) {
                c4694dM22343K = c4693c.f25836i ? staggeredGridLayoutManager3.f25789e[r84] : staggeredGridLayoutManager3.m22343K(c4706l);
                staggeredGridLayoutManager3.f25800p.m22394n(iM22261a, c4694dM22343K);
            } else {
                c4694dM22343K = staggeredGridLayoutManager3.f25789e[iM22387g];
            }
            C4694d c4694d = c4694dM22343K;
            c4693c.f25835h = c4694d;
            if (c4706l.f26012e == 1) {
                staggeredGridLayoutManager3.addView(viewM22563b);
            } else {
                staggeredGridLayoutManager3.addView(viewM22563b, r84);
            }
            staggeredGridLayoutManager3.m22347P(viewM22563b, c4693c, r84);
            if (c4706l.f26012e == 1) {
                iMo22574e = c4693c.f25836i ? staggeredGridLayoutManager3.m22339G(iMo22578i) : c4694d.m22419l(iMo22578i);
                iM22342J = staggeredGridLayoutManager3.f25790f.mo22574e(viewM22563b) + iMo22574e;
                if (z15 && c4693c.f25836i) {
                    LazySpanLookup.FullSpanItem fullSpanItemM22374t = staggeredGridLayoutManager3.m22374t(iMo22574e);
                    fullSpanItemM22374t.f25814e = -1;
                    fullSpanItemM22374t.f25813d = iM22261a;
                    staggeredGridLayoutManager3.f25800p.m22381a(fullSpanItemM22374t);
                }
            } else {
                iM22342J = c4693c.f25836i ? staggeredGridLayoutManager3.m22342J(iMo22578i) : c4694d.m22423p(iMo22578i);
                iMo22574e = iM22342J - staggeredGridLayoutManager3.f25790f.mo22574e(viewM22563b);
                if (z15 && c4693c.f25836i) {
                    LazySpanLookup.FullSpanItem fullSpanItemM22375u = staggeredGridLayoutManager3.m22375u(iM22342J);
                    fullSpanItemM22375u.f25814e = 1;
                    fullSpanItemM22375u.f25813d = iM22261a;
                    staggeredGridLayoutManager3.f25800p.m22381a(fullSpanItemM22375u);
                }
            }
            if (c4693c.f25836i && c4706l.f26011d == -1) {
                if (z15) {
                    staggeredGridLayoutManager3.f25808x = true;
                } else {
                    if (!(c4706l.f26012e == 1 ? staggeredGridLayoutManager3.m22368n() : staggeredGridLayoutManager3.m22369o())) {
                        LazySpanLookup.FullSpanItem fullSpanItemM22386f = staggeredGridLayoutManager3.f25800p.m22386f(iM22261a);
                        if (fullSpanItemM22386f != null) {
                            fullSpanItemM22386f.f25816g = true;
                        }
                        staggeredGridLayoutManager3.f25808x = true;
                    }
                }
            }
            staggeredGridLayoutManager3.m22370p(viewM22563b, c4693c, c4706l);
            if (staggeredGridLayoutManager3.isLayoutRTL() && staggeredGridLayoutManager3.f25792h == 1) {
                iMo22574e2 = c4693c.f25836i ? staggeredGridLayoutManager3.f25791g.mo22578i() : staggeredGridLayoutManager3.f25791g.mo22578i() - (((staggeredGridLayoutManager3.f25788d - 1) - c4694d.f25841e) * staggeredGridLayoutManager3.f25793i);
                iMo22582m = iMo22574e2 - staggeredGridLayoutManager3.f25791g.mo22574e(viewM22563b);
            } else {
                iMo22582m = c4693c.f25836i ? staggeredGridLayoutManager3.f25791g.mo22582m() : (c4694d.f25841e * staggeredGridLayoutManager3.f25793i) + staggeredGridLayoutManager3.f25791g.mo22582m();
                iMo22574e2 = staggeredGridLayoutManager3.f25791g.mo22574e(viewM22563b) + iMo22582m;
            }
            int i15 = iMo22574e2;
            int i16 = iMo22582m;
            if (staggeredGridLayoutManager3.f25792h == 1) {
                staggeredGridLayoutManager3.layoutDecoratedWithMargins(viewM22563b, i16, iMo22574e, i15, iM22342J);
                staggeredGridLayoutManager = this;
            } else {
                staggeredGridLayoutManager3.layoutDecoratedWithMargins(viewM22563b, iMo22574e, i16, iM22342J, i15);
                staggeredGridLayoutManager = staggeredGridLayoutManager3;
            }
            if (c4693c.f25836i) {
                staggeredGridLayoutManager.m22358a0(staggeredGridLayoutManager.f25794j.f26012e, i14);
            } else {
                staggeredGridLayoutManager.m22364g0(c4694d, staggeredGridLayoutManager.f25794j.f26012e, i14);
            }
            staggeredGridLayoutManager.m22352U(c4685w, staggeredGridLayoutManager.f25794j);
            if (staggeredGridLayoutManager.f25794j.f26015h && viewM22563b.hasFocusable()) {
                if (c4693c.f25836i) {
                    staggeredGridLayoutManager.f25797m.clear();
                } else {
                    staggeredGridLayoutManager.f25797m.set(c4694d.f25841e, false);
                }
            }
            z14 = true;
            r84 = 0;
            staggeredGridLayoutManager3 = staggeredGridLayoutManager;
        }
        if (!z14) {
            staggeredGridLayoutManager3.m22352U(c4685w, staggeredGridLayoutManager3.f25794j);
        }
        int iMo22582m2 = staggeredGridLayoutManager3.f25794j.f26012e == -1 ? staggeredGridLayoutManager3.f25790f.mo22582m() - staggeredGridLayoutManager3.m22342J(staggeredGridLayoutManager3.f25790f.mo22582m()) : staggeredGridLayoutManager3.m22339G(staggeredGridLayoutManager3.f25790f.mo22578i()) - staggeredGridLayoutManager3.f25790f.mo22578i();
        if (iMo22582m2 > 0) {
            return Math.min(c4706l.f26009b, iMo22582m2);
        }
        return 0;
    }

    /* renamed from: x */
    public final int m22378x(int i14) {
        int childCount = getChildCount();
        for (int i15 = 0; i15 < childCount; i15++) {
            int position = getPosition(getChildAt(i15));
            if (position >= 0 && position < i14) {
                return position;
            }
        }
        return 0;
    }

    /* renamed from: y */
    public View m22379y(boolean z14) {
        int iMo22582m = this.f25790f.mo22582m();
        int iMo22578i = this.f25790f.mo22578i();
        View view = null;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            int iMo22576g = this.f25790f.mo22576g(childAt);
            int iMo22573d = this.f25790f.mo22573d(childAt);
            if (iMo22573d > iMo22582m && iMo22576g < iMo22578i) {
                if (iMo22573d <= iMo22578i || !z14) {
                    return childAt;
                }
                if (view == null) {
                    view = childAt;
                }
            }
        }
        return view;
    }

    /* renamed from: z */
    public View m22380z(boolean z14) {
        int iMo22582m = this.f25790f.mo22582m();
        int iMo22578i = this.f25790f.mo22578i();
        int childCount = getChildCount();
        View view = null;
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            int iMo22576g = this.f25790f.mo22576g(childAt);
            if (this.f25790f.mo22573d(childAt) > iMo22582m && iMo22576g < iMo22578i) {
                if (iMo22576g >= iMo22582m || !z14) {
                    return childAt;
                }
                if (view == null) {
                    view = childAt;
                }
            }
        }
        return view;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public RecyclerView.C4679q generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C4693c((ViewGroup.MarginLayoutParams) layoutParams) : new C4693c(layoutParams);
    }

    public static class LazySpanLookup {

        /* renamed from: a */
        public int[] f25811a;

        /* renamed from: b */
        public List<FullSpanItem> f25812b;

        /* renamed from: a */
        public void m22381a(FullSpanItem fullSpanItem) {
            if (this.f25812b == null) {
                this.f25812b = new ArrayList();
            }
            int size = this.f25812b.size();
            for (int i14 = 0; i14 < size; i14++) {
                FullSpanItem fullSpanItem2 = this.f25812b.get(i14);
                if (fullSpanItem2.f25813d == fullSpanItem.f25813d) {
                    this.f25812b.remove(i14);
                }
                if (fullSpanItem2.f25813d >= fullSpanItem.f25813d) {
                    this.f25812b.add(i14, fullSpanItem);
                    return;
                }
            }
            this.f25812b.add(fullSpanItem);
        }

        /* renamed from: b */
        public void m22382b() {
            int[] iArr = this.f25811a;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f25812b = null;
        }

        /* renamed from: c */
        public void m22383c(int i14) {
            int[] iArr = this.f25811a;
            if (iArr == null) {
                int[] iArr2 = new int[Math.max(i14, 10) + 1];
                this.f25811a = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i14 >= iArr.length) {
                int[] iArr3 = new int[m22395o(i14)];
                this.f25811a = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                int[] iArr4 = this.f25811a;
                Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
            }
        }

        /* renamed from: d */
        public int m22384d(int i14) {
            List<FullSpanItem> list = this.f25812b;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    if (this.f25812b.get(size).f25813d >= i14) {
                        this.f25812b.remove(size);
                    }
                }
            }
            return m22388h(i14);
        }

        /* renamed from: e */
        public FullSpanItem m22385e(int i14, int i15, int i16, boolean z14) {
            List<FullSpanItem> list = this.f25812b;
            if (list == null) {
                return null;
            }
            int size = list.size();
            for (int i17 = 0; i17 < size; i17++) {
                FullSpanItem fullSpanItem = this.f25812b.get(i17);
                int i18 = fullSpanItem.f25813d;
                if (i18 >= i15) {
                    return null;
                }
                if (i18 >= i14 && (i16 == 0 || fullSpanItem.f25814e == i16 || (z14 && fullSpanItem.f25816g))) {
                    return fullSpanItem;
                }
            }
            return null;
        }

        /* renamed from: f */
        public FullSpanItem m22386f(int i14) {
            List<FullSpanItem> list = this.f25812b;
            if (list == null) {
                return null;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                FullSpanItem fullSpanItem = this.f25812b.get(size);
                if (fullSpanItem.f25813d == i14) {
                    return fullSpanItem;
                }
            }
            return null;
        }

        /* renamed from: g */
        public int m22387g(int i14) {
            int[] iArr = this.f25811a;
            if (iArr == null || i14 >= iArr.length) {
                return -1;
            }
            return iArr[i14];
        }

        /* renamed from: h */
        public int m22388h(int i14) {
            int[] iArr = this.f25811a;
            if (iArr == null || i14 >= iArr.length) {
                return -1;
            }
            int iM22389i = m22389i(i14);
            if (iM22389i == -1) {
                int[] iArr2 = this.f25811a;
                Arrays.fill(iArr2, i14, iArr2.length, -1);
                return this.f25811a.length;
            }
            int iMin = Math.min(iM22389i + 1, this.f25811a.length);
            Arrays.fill(this.f25811a, i14, iMin, -1);
            return iMin;
        }

        /* renamed from: i */
        public final int m22389i(int i14) {
            if (this.f25812b == null) {
                return -1;
            }
            FullSpanItem fullSpanItemM22386f = m22386f(i14);
            if (fullSpanItemM22386f != null) {
                this.f25812b.remove(fullSpanItemM22386f);
            }
            int size = this.f25812b.size();
            int i15 = 0;
            while (true) {
                if (i15 >= size) {
                    i15 = -1;
                    break;
                }
                if (this.f25812b.get(i15).f25813d >= i14) {
                    break;
                }
                i15++;
            }
            if (i15 == -1) {
                return -1;
            }
            FullSpanItem fullSpanItem = this.f25812b.get(i15);
            this.f25812b.remove(i15);
            return fullSpanItem.f25813d;
        }

        /* renamed from: j */
        public void m22390j(int i14, int i15) {
            int[] iArr = this.f25811a;
            if (iArr == null || i14 >= iArr.length) {
                return;
            }
            int i16 = i14 + i15;
            m22383c(i16);
            int[] iArr2 = this.f25811a;
            System.arraycopy(iArr2, i14, iArr2, i16, (iArr2.length - i14) - i15);
            Arrays.fill(this.f25811a, i14, i16, -1);
            m22392l(i14, i15);
        }

        /* renamed from: k */
        public void m22391k(int i14, int i15) {
            int[] iArr = this.f25811a;
            if (iArr == null || i14 >= iArr.length) {
                return;
            }
            int i16 = i14 + i15;
            m22383c(i16);
            int[] iArr2 = this.f25811a;
            System.arraycopy(iArr2, i16, iArr2, i14, (iArr2.length - i14) - i15);
            int[] iArr3 = this.f25811a;
            Arrays.fill(iArr3, iArr3.length - i15, iArr3.length, -1);
            m22393m(i14, i15);
        }

        /* renamed from: l */
        public final void m22392l(int i14, int i15) {
            List<FullSpanItem> list = this.f25812b;
            if (list == null) {
                return;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                FullSpanItem fullSpanItem = this.f25812b.get(size);
                int i16 = fullSpanItem.f25813d;
                if (i16 >= i14) {
                    fullSpanItem.f25813d = i16 + i15;
                }
            }
        }

        /* renamed from: m */
        public final void m22393m(int i14, int i15) {
            List<FullSpanItem> list = this.f25812b;
            if (list == null) {
                return;
            }
            int i16 = i14 + i15;
            for (int size = list.size() - 1; size >= 0; size--) {
                FullSpanItem fullSpanItem = this.f25812b.get(size);
                int i17 = fullSpanItem.f25813d;
                if (i17 >= i14) {
                    if (i17 < i16) {
                        this.f25812b.remove(size);
                    } else {
                        fullSpanItem.f25813d = i17 - i15;
                    }
                }
            }
        }

        /* renamed from: n */
        public void m22394n(int i14, C4694d c4694d) {
            m22383c(i14);
            this.f25811a[i14] = c4694d.f25841e;
        }

        /* renamed from: o */
        public int m22395o(int i14) {
            int length = this.f25811a.length;
            while (length <= i14) {
                length *= 2;
            }
            return length;
        }

        @SuppressLint({"BanParcelableUsage"})
        public static class FullSpanItem implements Parcelable {
            public static final Parcelable.Creator<FullSpanItem> CREATOR = new C4689a();

            /* renamed from: d */
            public int f25813d;

            /* renamed from: e */
            public int f25814e;

            /* renamed from: f */
            public int[] f25815f;

            /* renamed from: g */
            public boolean f25816g;

            /* renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem$a */
            public class C4689a implements Parcelable.Creator<FullSpanItem> {
                @Override // android.os.Parcelable.Creator
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public FullSpanItem createFromParcel(Parcel parcel) {
                    return new FullSpanItem(parcel);
                }

                @Override // android.os.Parcelable.Creator
                /* renamed from: b, reason: merged with bridge method [inline-methods] */
                public FullSpanItem[] newArray(int i14) {
                    return new FullSpanItem[i14];
                }
            }

            public FullSpanItem(Parcel parcel) {
                this.f25813d = parcel.readInt();
                this.f25814e = parcel.readInt();
                this.f25816g = parcel.readInt() == 1;
                int i14 = parcel.readInt();
                if (i14 > 0) {
                    int[] iArr = new int[i14];
                    this.f25815f = iArr;
                    parcel.readIntArray(iArr);
                }
            }

            /* renamed from: a */
            public int m22396a(int i14) {
                int[] iArr = this.f25815f;
                if (iArr == null) {
                    return 0;
                }
                return iArr[i14];
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public String toString() {
                return "FullSpanItem{mPosition=" + this.f25813d + ", mGapDir=" + this.f25814e + ", mHasUnwantedGapAfter=" + this.f25816g + ", mGapPerSpan=" + Arrays.toString(this.f25815f) + '}';
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i14) {
                parcel.writeInt(this.f25813d);
                parcel.writeInt(this.f25814e);
                parcel.writeInt(this.f25816g ? 1 : 0);
                int[] iArr = this.f25815f;
                if (iArr == null || iArr.length <= 0) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(iArr.length);
                    parcel.writeIntArray(this.f25815f);
                }
            }

            public FullSpanItem() {
            }
        }
    }
}
