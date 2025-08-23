package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import androidx.annotation.NonNull;
import androidx.appcompat.C1533R;
import androidx.core.widget.C3777h;
import p365k.InterfaceC38512e;

/* compiled from: ListPopupWindow.java */
/* renamed from: androidx.appcompat.widget.u */
/* loaded from: classes.dex */
public class C1712u implements InterfaceC38512e {

    /* renamed from: A */
    public final h f8388A;

    /* renamed from: B */
    public final g f8389B;

    /* renamed from: C */
    public final e f8390C;

    /* renamed from: D */
    public Runnable f8391D;

    /* renamed from: E */
    public final Handler f8392E;

    /* renamed from: F */
    public final Rect f8393F;

    /* renamed from: G */
    public Rect f8394G;

    /* renamed from: H */
    public boolean f8395H;

    /* renamed from: I */
    public PopupWindow f8396I;

    /* renamed from: d */
    public Context f8397d;

    /* renamed from: e */
    public ListAdapter f8398e;

    /* renamed from: f */
    public DropDownListView f8399f;

    /* renamed from: g */
    public int f8400g;

    /* renamed from: h */
    public int f8401h;

    /* renamed from: i */
    public int f8402i;

    /* renamed from: j */
    public int f8403j;

    /* renamed from: k */
    public int f8404k;

    /* renamed from: l */
    public boolean f8405l;

    /* renamed from: m */
    public boolean f8406m;

    /* renamed from: n */
    public boolean f8407n;

    /* renamed from: o */
    public int f8408o;

    /* renamed from: p */
    public boolean f8409p;

    /* renamed from: q */
    public boolean f8410q;

    /* renamed from: r */
    public int f8411r;

    /* renamed from: s */
    public View f8412s;

    /* renamed from: t */
    public int f8413t;

    /* renamed from: u */
    public DataSetObserver f8414u;

    /* renamed from: v */
    public View f8415v;

    /* renamed from: w */
    public Drawable f8416w;

    /* renamed from: x */
    public AdapterView.OnItemClickListener f8417x;

    /* renamed from: y */
    public AdapterView.OnItemSelectedListener f8418y;

    /* renamed from: z */
    public final i f8419z;

    /* compiled from: ListPopupWindow.java */
    /* renamed from: androidx.appcompat.widget.u$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            View viewM5863t = C1712u.this.m5863t();
            if (viewM5863t == null || viewM5863t.getWindowToken() == null) {
                return;
            }
            C1712u.this.mo5199a();
        }
    }

    /* compiled from: ListPopupWindow.java */
    /* renamed from: androidx.appcompat.widget.u$c */
    public static class c {
        /* renamed from: a */
        public static int m5870a(PopupWindow popupWindow, View view, int i14, boolean z14) {
            return popupWindow.getMaxAvailableHeight(view, i14, z14);
        }
    }

    /* compiled from: ListPopupWindow.java */
    /* renamed from: androidx.appcompat.widget.u$d */
    public static class d {
        /* renamed from: a */
        public static void m5871a(PopupWindow popupWindow, Rect rect) {
            popupWindow.setEpicenterBounds(rect);
        }

        /* renamed from: b */
        public static void m5872b(PopupWindow popupWindow, boolean z14) {
            popupWindow.setIsClippedToScreen(z14);
        }
    }

    /* compiled from: ListPopupWindow.java */
    /* renamed from: androidx.appcompat.widget.u$e */
    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C1712u.this.m5862r();
        }
    }

    /* compiled from: ListPopupWindow.java */
    /* renamed from: androidx.appcompat.widget.u$f */
    public class f extends DataSetObserver {
        public f() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            if (C1712u.this.mo5200c()) {
                C1712u.this.mo5199a();
            }
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            C1712u.this.dismiss();
        }
    }

    /* compiled from: ListPopupWindow.java */
    /* renamed from: androidx.appcompat.widget.u$h */
    public class h implements View.OnTouchListener {
        public h() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            PopupWindow popupWindow;
            int action = motionEvent.getAction();
            int x14 = (int) motionEvent.getX();
            int y14 = (int) motionEvent.getY();
            if (action == 0 && (popupWindow = C1712u.this.f8396I) != null && popupWindow.isShowing() && x14 >= 0 && x14 < C1712u.this.f8396I.getWidth() && y14 >= 0 && y14 < C1712u.this.f8396I.getHeight()) {
                C1712u c1712u = C1712u.this;
                c1712u.f8392E.postDelayed(c1712u.f8419z, 250L);
                return false;
            }
            if (action != 1) {
                return false;
            }
            C1712u c1712u2 = C1712u.this;
            c1712u2.f8392E.removeCallbacks(c1712u2.f8419z);
            return false;
        }
    }

    /* compiled from: ListPopupWindow.java */
    /* renamed from: androidx.appcompat.widget.u$i */
    public class i implements Runnable {
        public i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            DropDownListView dropDownListView = C1712u.this.f8399f;
            if (dropDownListView == null || !dropDownListView.isAttachedToWindow() || C1712u.this.f8399f.getCount() <= C1712u.this.f8399f.getChildCount()) {
                return;
            }
            int childCount = C1712u.this.f8399f.getChildCount();
            C1712u c1712u = C1712u.this;
            if (childCount <= c1712u.f8411r) {
                c1712u.f8396I.setInputMethodMode(2);
                C1712u.this.mo5199a();
            }
        }
    }

    public C1712u(@NonNull Context context) {
        this(context, null, C1533R.attr.listPopupWindowStyle);
    }

    /* renamed from: A */
    public boolean m5837A() {
        return this.f8396I.getInputMethodMode() == 2;
    }

    /* renamed from: B */
    public boolean m5838B() {
        return this.f8395H;
    }

    /* renamed from: C */
    public final void m5839C() {
        View view = this.f8412s;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f8412s);
            }
        }
    }

    /* renamed from: D */
    public void m5840D(View view) {
        this.f8415v = view;
    }

    /* renamed from: E */
    public void m5841E(int i14) {
        this.f8396I.setAnimationStyle(i14);
    }

    /* renamed from: F */
    public void m5842F(int i14) {
        Drawable background = this.f8396I.getBackground();
        if (background == null) {
            m5854R(i14);
            return;
        }
        background.getPadding(this.f8393F);
        Rect rect = this.f8393F;
        this.f8401h = rect.left + rect.right + i14;
    }

    /* renamed from: G */
    public void m5843G(int i14) {
        this.f8408o = i14;
    }

    /* renamed from: H */
    public void m5844H(Rect rect) {
        this.f8394G = rect != null ? new Rect(rect) : null;
    }

    /* renamed from: I */
    public void m5845I(int i14) {
        this.f8396I.setInputMethodMode(i14);
    }

    /* renamed from: J */
    public void m5846J(boolean z14) {
        this.f8395H = z14;
        this.f8396I.setFocusable(z14);
    }

    /* renamed from: K */
    public void m5847K(PopupWindow.OnDismissListener onDismissListener) {
        this.f8396I.setOnDismissListener(onDismissListener);
    }

    /* renamed from: L */
    public void m5848L(AdapterView.OnItemClickListener onItemClickListener) {
        this.f8417x = onItemClickListener;
    }

    /* renamed from: M */
    public void m5849M(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        this.f8418y = onItemSelectedListener;
    }

    /* renamed from: N */
    public void m5850N(boolean z14) {
        this.f8407n = true;
        this.f8406m = z14;
    }

    /* renamed from: O */
    public final void m5851O(boolean z14) {
        d.m5872b(this.f8396I, z14);
    }

    /* renamed from: P */
    public void m5852P(int i14) {
        this.f8413t = i14;
    }

    /* renamed from: Q */
    public void m5853Q(int i14) {
        DropDownListView dropDownListView = this.f8399f;
        if (!mo5200c() || dropDownListView == null) {
            return;
        }
        dropDownListView.setListSelectionHidden(false);
        dropDownListView.setSelection(i14);
        if (dropDownListView.getChoiceMode() != 0) {
            dropDownListView.setItemChecked(i14, true);
        }
    }

    /* renamed from: R */
    public void m5854R(int i14) {
        this.f8401h = i14;
    }

    @Override // p365k.InterfaceC38512e
    /* renamed from: a */
    public void mo5199a() {
        int iM5861q = m5861q();
        boolean zM5837A = m5837A();
        C3777h.m16619b(this.f8396I, this.f8404k);
        if (this.f8396I.isShowing()) {
            if (m5863t().isAttachedToWindow()) {
                int width = this.f8401h;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = m5863t().getWidth();
                }
                int i14 = this.f8400g;
                if (i14 == -1) {
                    if (!zM5837A) {
                        iM5861q = -1;
                    }
                    if (zM5837A) {
                        this.f8396I.setWidth(this.f8401h == -1 ? -1 : 0);
                        this.f8396I.setHeight(0);
                    } else {
                        this.f8396I.setWidth(this.f8401h == -1 ? -1 : 0);
                        this.f8396I.setHeight(-1);
                    }
                } else if (i14 != -2) {
                    iM5861q = i14;
                }
                this.f8396I.setOutsideTouchable((this.f8410q || this.f8409p) ? false : true);
                this.f8396I.update(m5863t(), this.f8402i, this.f8403j, width < 0 ? -1 : width, iM5861q < 0 ? -1 : iM5861q);
                return;
            }
            return;
        }
        int width2 = this.f8401h;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = m5863t().getWidth();
        }
        int i15 = this.f8400g;
        if (i15 == -1) {
            iM5861q = -1;
        } else if (i15 != -2) {
            iM5861q = i15;
        }
        this.f8396I.setWidth(width2);
        this.f8396I.setHeight(iM5861q);
        m5851O(true);
        this.f8396I.setOutsideTouchable((this.f8410q || this.f8409p) ? false : true);
        this.f8396I.setTouchInterceptor(this.f8388A);
        if (this.f8407n) {
            C3777h.m16618a(this.f8396I, this.f8406m);
        }
        d.m5871a(this.f8396I, this.f8394G);
        C3777h.m16620c(this.f8396I, m5863t(), this.f8402i, this.f8403j, this.f8408o);
        this.f8399f.setSelection(-1);
        if (!this.f8395H || this.f8399f.isInTouchMode()) {
            m5862r();
        }
        if (this.f8395H) {
            return;
        }
        this.f8392E.post(this.f8390C);
    }

    /* renamed from: b */
    public void m5855b(Drawable drawable) {
        this.f8396I.setBackgroundDrawable(drawable);
    }

    @Override // p365k.InterfaceC38512e
    /* renamed from: c */
    public boolean mo5200c() {
        return this.f8396I.isShowing();
    }

    @Override // p365k.InterfaceC38512e
    public void dismiss() {
        this.f8396I.dismiss();
        m5839C();
        this.f8396I.setContentView(null);
        this.f8399f = null;
        this.f8392E.removeCallbacks(this.f8419z);
    }

    /* renamed from: e */
    public Drawable m5856e() {
        return this.f8396I.getBackground();
    }

    /* renamed from: f */
    public void m5857f(int i14) {
        this.f8403j = i14;
        this.f8405l = true;
    }

    /* renamed from: i */
    public int m5858i() {
        if (this.f8405l) {
            return this.f8403j;
        }
        return 0;
    }

    @Override // p365k.InterfaceC38512e
    /* renamed from: k */
    public ListView mo5202k() {
        return this.f8399f;
    }

    /* renamed from: l */
    public int m5859l() {
        return this.f8402i;
    }

    /* renamed from: m */
    public void m5860m(int i14) {
        this.f8402i = i14;
    }

    /* renamed from: p */
    public void mo5431p(ListAdapter listAdapter) {
        DataSetObserver dataSetObserver = this.f8414u;
        if (dataSetObserver == null) {
            this.f8414u = new f();
        } else {
            ListAdapter listAdapter2 = this.f8398e;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f8398e = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f8414u);
        }
        DropDownListView dropDownListView = this.f8399f;
        if (dropDownListView != null) {
            dropDownListView.setAdapter(this.f8398e);
        }
    }

    /* renamed from: q */
    public final int m5861q() {
        int measuredHeight;
        int i14;
        int iMakeMeasureSpec;
        int i15;
        if (this.f8399f == null) {
            Context context = this.f8397d;
            this.f8391D = new a();
            DropDownListView dropDownListViewMo5497s = mo5497s(context, !this.f8395H);
            this.f8399f = dropDownListViewMo5497s;
            Drawable drawable = this.f8416w;
            if (drawable != null) {
                dropDownListViewMo5497s.setSelector(drawable);
            }
            this.f8399f.setAdapter(this.f8398e);
            this.f8399f.setOnItemClickListener(this.f8417x);
            this.f8399f.setFocusable(true);
            this.f8399f.setFocusableInTouchMode(true);
            this.f8399f.setOnItemSelectedListener(new b());
            this.f8399f.setOnScrollListener(this.f8389B);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.f8418y;
            if (onItemSelectedListener != null) {
                this.f8399f.setOnItemSelectedListener(onItemSelectedListener);
            }
            View view = this.f8399f;
            View view2 = this.f8412s;
            if (view2 != null) {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0, 1.0f);
                int i16 = this.f8413t;
                if (i16 == 0) {
                    linearLayout.addView(view2);
                    linearLayout.addView(view, layoutParams);
                } else if (i16 != 1) {
                    Log.e("ListPopupWindow", "Invalid hint position " + this.f8413t);
                } else {
                    linearLayout.addView(view, layoutParams);
                    linearLayout.addView(view2);
                }
                int i17 = this.f8401h;
                if (i17 >= 0) {
                    i15 = Integer.MIN_VALUE;
                } else {
                    i17 = 0;
                    i15 = 0;
                }
                view2.measure(View.MeasureSpec.makeMeasureSpec(i17, i15), 0);
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) view2.getLayoutParams();
                measuredHeight = view2.getMeasuredHeight() + layoutParams2.topMargin + layoutParams2.bottomMargin;
                view = linearLayout;
            } else {
                measuredHeight = 0;
            }
            this.f8396I.setContentView(view);
        } else {
            View view3 = this.f8412s;
            if (view3 != null) {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) view3.getLayoutParams();
                measuredHeight = view3.getMeasuredHeight() + layoutParams3.topMargin + layoutParams3.bottomMargin;
            } else {
                measuredHeight = 0;
            }
        }
        Drawable background = this.f8396I.getBackground();
        if (background != null) {
            background.getPadding(this.f8393F);
            Rect rect = this.f8393F;
            int i18 = rect.top;
            i14 = rect.bottom + i18;
            if (!this.f8405l) {
                this.f8403j = -i18;
            }
        } else {
            this.f8393F.setEmpty();
            i14 = 0;
        }
        int iM5864u = m5864u(m5863t(), this.f8403j, this.f8396I.getInputMethodMode() == 2);
        if (this.f8409p || this.f8400g == -1) {
            return iM5864u + i14;
        }
        int i19 = this.f8401h;
        if (i19 == -2) {
            int i24 = this.f8397d.getResources().getDisplayMetrics().widthPixels;
            Rect rect2 = this.f8393F;
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i24 - (rect2.left + rect2.right), Integer.MIN_VALUE);
        } else if (i19 != -1) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i19, 1073741824);
        } else {
            int i25 = this.f8397d.getResources().getDisplayMetrics().widthPixels;
            Rect rect3 = this.f8393F;
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i25 - (rect3.left + rect3.right), 1073741824);
        }
        int iMo5455d = this.f8399f.mo5455d(iMakeMeasureSpec, 0, -1, iM5864u - measuredHeight, -1);
        if (iMo5455d > 0) {
            measuredHeight += i14 + this.f8399f.getPaddingTop() + this.f8399f.getPaddingBottom();
        }
        return iMo5455d + measuredHeight;
    }

    /* renamed from: r */
    public void m5862r() {
        DropDownListView dropDownListView = this.f8399f;
        if (dropDownListView != null) {
            dropDownListView.setListSelectionHidden(true);
            dropDownListView.requestLayout();
        }
    }

    @NonNull
    /* renamed from: s */
    public DropDownListView mo5497s(Context context, boolean z14) {
        return new DropDownListView(context, z14);
    }

    /* renamed from: t */
    public View m5863t() {
        return this.f8415v;
    }

    /* renamed from: u */
    public final int m5864u(View view, int i14, boolean z14) {
        return c.m5870a(this.f8396I, view, i14, z14);
    }

    /* renamed from: v */
    public Object m5865v() {
        if (mo5200c()) {
            return this.f8399f.getSelectedItem();
        }
        return null;
    }

    /* renamed from: w */
    public long m5866w() {
        if (mo5200c()) {
            return this.f8399f.getSelectedItemId();
        }
        return Long.MIN_VALUE;
    }

    /* renamed from: x */
    public int m5867x() {
        if (mo5200c()) {
            return this.f8399f.getSelectedItemPosition();
        }
        return -1;
    }

    /* renamed from: y */
    public View m5868y() {
        if (mo5200c()) {
            return this.f8399f.getSelectedView();
        }
        return null;
    }

    /* renamed from: z */
    public int m5869z() {
        return this.f8401h;
    }

    public C1712u(@NonNull Context context, AttributeSet attributeSet, int i14) {
        this(context, attributeSet, i14, 0);
    }

    public C1712u(@NonNull Context context, AttributeSet attributeSet, int i14, int i15) {
        this.f8400g = -2;
        this.f8401h = -2;
        this.f8404k = 1002;
        this.f8408o = 0;
        this.f8409p = false;
        this.f8410q = false;
        this.f8411r = Integer.MAX_VALUE;
        this.f8413t = 0;
        this.f8419z = new i();
        this.f8388A = new h();
        this.f8389B = new g();
        this.f8390C = new e();
        this.f8393F = new Rect();
        this.f8397d = context;
        this.f8392E = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1533R.styleable.ListPopupWindow, i14, i15);
        this.f8402i = typedArrayObtainStyledAttributes.getDimensionPixelOffset(C1533R.styleable.ListPopupWindow_android_dropDownHorizontalOffset, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(C1533R.styleable.ListPopupWindow_android_dropDownVerticalOffset, 0);
        this.f8403j = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f8405l = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        C1694i c1694i = new C1694i(context, attributeSet, i14, i15);
        this.f8396I = c1694i;
        c1694i.setInputMethodMode(1);
    }

    /* compiled from: ListPopupWindow.java */
    /* renamed from: androidx.appcompat.widget.u$b */
    public class b implements AdapterView.OnItemSelectedListener {
        public b() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i14, long j14) {
            DropDownListView dropDownListView;
            if (i14 == -1 || (dropDownListView = C1712u.this.f8399f) == null) {
                return;
            }
            dropDownListView.setListSelectionHidden(false);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    /* compiled from: ListPopupWindow.java */
    /* renamed from: androidx.appcompat.widget.u$g */
    public class g implements AbsListView.OnScrollListener {
        public g() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i14) {
            if (i14 != 1 || C1712u.this.m5837A() || C1712u.this.f8396I.getContentView() == null) {
                return;
            }
            C1712u c1712u = C1712u.this;
            c1712u.f8392E.removeCallbacks(c1712u.f8419z);
            C1712u.this.f8419z.run();
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i14, int i15, int i16) {
        }
    }
}
