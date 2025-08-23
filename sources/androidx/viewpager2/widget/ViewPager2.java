package androidx.viewpager2.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.C4712r;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.C4846R;
import androidx.viewpager2.adapter.InterfaceC4849c;
import com.google.android.material.card.MaterialCardView;
import okio.Segment;
import p423m3.C46023c1;
import p438n3.C53645j;
import p438n3.InterfaceC53648m;

/* loaded from: classes12.dex */
public final class ViewPager2 extends ViewGroup {

    /* renamed from: x */
    public static boolean f26675x = true;

    /* renamed from: d */
    public final Rect f26676d;

    /* renamed from: e */
    public final Rect f26677e;

    /* renamed from: f */
    public C4865b f26678f;

    /* renamed from: g */
    public int f26679g;

    /* renamed from: h */
    public boolean f26680h;

    /* renamed from: i */
    public RecyclerView.AbstractC4672j f26681i;

    /* renamed from: j */
    public LinearLayoutManager f26682j;

    /* renamed from: k */
    public int f26683k;

    /* renamed from: l */
    public Parcelable f26684l;

    /* renamed from: m */
    public RecyclerView f26685m;

    /* renamed from: n */
    public C4712r f26686n;

    /* renamed from: o */
    public C4868e f26687o;

    /* renamed from: p */
    public C4865b f26688p;

    /* renamed from: q */
    public C4866c f26689q;

    /* renamed from: r */
    public C4867d f26690r;

    /* renamed from: s */
    public RecyclerView.AbstractC4675m f26691s;

    /* renamed from: t */
    public boolean f26692t;

    /* renamed from: u */
    public boolean f26693u;

    /* renamed from: v */
    public int f26694v;

    /* renamed from: w */
    public AbstractC4855e f26695w;

    public class RecyclerViewImpl extends RecyclerView {
        public RecyclerViewImpl(@NonNull Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
        public CharSequence getAccessibilityClassName() {
            return ViewPager2.this.f26695w.mo23205d() ? ViewPager2.this.f26695w.mo23216o() : super.getAccessibilityClassName();
        }

        @Override // android.view.View
        public void onInitializeAccessibilityEvent(@NonNull AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setFromIndex(ViewPager2.this.f26679g);
            accessibilityEvent.setToIndex(ViewPager2.this.f26679g);
            ViewPager2.this.f26695w.mo23217p(accessibilityEvent);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            return ViewPager2.this.m23187e() && super.onInterceptTouchEvent(motionEvent);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
        @SuppressLint({"ClickableViewAccessibility"})
        public boolean onTouchEvent(MotionEvent motionEvent) {
            return ViewPager2.this.m23187e() && super.onTouchEvent(motionEvent);
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$a */
    public class C4851a extends AbstractC4857g {
        public C4851a() {
            super(null);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC4857g, androidx.recyclerview.widget.RecyclerView.AbstractC4672j
        /* renamed from: a */
        public void mo22244a() {
            ViewPager2 viewPager2 = ViewPager2.this;
            viewPager2.f26680h = true;
            viewPager2.f26687o.m23248j();
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$b */
    public class C4852b extends AbstractC4859i {
        public C4852b() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC4859i
        public void onPageScrollStateChanged(int i14) {
            if (i14 == 0) {
                ViewPager2.this.m23197o();
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC4859i
        public void onPageSelected(int i14) {
            ViewPager2 viewPager2 = ViewPager2.this;
            if (viewPager2.f26679g != i14) {
                viewPager2.f26679g = i14;
                viewPager2.f26695w.mo23219r();
            }
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$c */
    public class C4853c extends AbstractC4859i {
        public C4853c() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC4859i
        public void onPageSelected(int i14) {
            ViewPager2.this.clearFocus();
            if (ViewPager2.this.hasFocus()) {
                ViewPager2.this.f26685m.requestFocus(2);
            }
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$e */
    public abstract class AbstractC4855e {
        public AbstractC4855e() {
        }

        /* renamed from: a */
        public boolean mo23202a() {
            return false;
        }

        /* renamed from: b */
        public boolean mo23203b(int i14) {
            return false;
        }

        /* renamed from: c */
        public boolean mo23204c(int i14, Bundle bundle) {
            return false;
        }

        /* renamed from: d */
        public boolean mo23205d() {
            return false;
        }

        /* renamed from: g */
        public String mo23208g() {
            throw new IllegalStateException("Not implemented.");
        }

        /* renamed from: l */
        public boolean mo23213l(int i14) {
            throw new IllegalStateException("Not implemented.");
        }

        /* renamed from: m */
        public boolean mo23214m(int i14, Bundle bundle) {
            throw new IllegalStateException("Not implemented.");
        }

        /* renamed from: o */
        public CharSequence mo23216o() {
            throw new IllegalStateException("Not implemented.");
        }

        public /* synthetic */ AbstractC4855e(ViewPager2 viewPager2, C4851a c4851a) {
            this();
        }

        /* renamed from: n */
        public void mo23215n() {
        }

        /* renamed from: q */
        public void mo23218q() {
        }

        /* renamed from: r */
        public void mo23219r() {
        }

        /* renamed from: s */
        public void mo23220s() {
        }

        /* renamed from: t */
        public void mo23221t() {
        }

        /* renamed from: e */
        public void mo23206e(RecyclerView.AbstractC4670h<?> abstractC4670h) {
        }

        /* renamed from: f */
        public void mo23207f(RecyclerView.AbstractC4670h<?> abstractC4670h) {
        }

        /* renamed from: i */
        public void mo23210i(AccessibilityNodeInfo accessibilityNodeInfo) {
        }

        /* renamed from: j */
        public void mo23211j(@NonNull C53645j c53645j) {
        }

        /* renamed from: p */
        public void mo23217p(@NonNull AccessibilityEvent accessibilityEvent) {
        }

        /* renamed from: h */
        public void mo23209h(@NonNull C4865b c4865b, @NonNull RecyclerView recyclerView) {
        }

        /* renamed from: k */
        public void mo23212k(@NonNull View view, @NonNull C53645j c53645j) {
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$f */
    public class C4856f extends AbstractC4855e {
        public C4856f() {
            super(ViewPager2.this, null);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC4855e
        /* renamed from: b */
        public boolean mo23203b(int i14) {
            return (i14 == 8192 || i14 == 4096) && !ViewPager2.this.m23187e();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC4855e
        /* renamed from: d */
        public boolean mo23205d() {
            return true;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC4855e
        /* renamed from: j */
        public void mo23211j(@NonNull C53645j c53645j) {
            if (ViewPager2.this.m23187e()) {
                return;
            }
            c53645j.m168172Z(C53645j.a.f214894r);
            c53645j.m168172Z(C53645j.a.f214893q);
            c53645j.m168145I0(false);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC4855e
        /* renamed from: l */
        public boolean mo23213l(int i14) {
            if (mo23203b(i14)) {
                return false;
            }
            throw new IllegalStateException();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC4855e
        /* renamed from: o */
        public CharSequence mo23216o() {
            if (mo23205d()) {
                return "androidx.viewpager.widget.ViewPager";
            }
            throw new IllegalStateException();
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$g */
    public static abstract class AbstractC4857g extends RecyclerView.AbstractC4672j {
        public AbstractC4857g() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4672j
        /* renamed from: a */
        public abstract void mo22244a();

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4672j
        /* renamed from: b */
        public final void mo22245b(int i14, int i15) {
            mo22244a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4672j
        /* renamed from: c */
        public final void mo22246c(int i14, int i15, Object obj) {
            mo22244a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4672j
        /* renamed from: d */
        public final void mo22247d(int i14, int i15) {
            mo22244a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4672j
        /* renamed from: e */
        public final void mo22248e(int i14, int i15, int i16) {
            mo22244a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4672j
        /* renamed from: f */
        public final void mo22249f(int i14, int i15) {
            mo22244a();
        }

        public /* synthetic */ AbstractC4857g(C4851a c4851a) {
            this();
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$h */
    public class C4858h extends LinearLayoutManager {
        public C4858h(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        public void calculateExtraLayoutSpace(@NonNull RecyclerView.C4659a0 c4659a0, @NonNull int[] iArr) {
            int offscreenPageLimit = ViewPager2.this.getOffscreenPageLimit();
            if (offscreenPageLimit == -1) {
                super.calculateExtraLayoutSpace(c4659a0, iArr);
                return;
            }
            int pageSize = ViewPager2.this.getPageSize() * offscreenPageLimit;
            iArr[0] = pageSize;
            iArr[1] = pageSize;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
        public void onInitializeAccessibilityNodeInfo(@NonNull RecyclerView.C4685w c4685w, @NonNull RecyclerView.C4659a0 c4659a0, @NonNull C53645j c53645j) {
            super.onInitializeAccessibilityNodeInfo(c4685w, c4659a0, c53645j);
            ViewPager2.this.f26695w.mo23211j(c53645j);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
        public void onInitializeAccessibilityNodeInfoForItem(@NonNull RecyclerView.C4685w c4685w, @NonNull RecyclerView.C4659a0 c4659a0, @NonNull View view, @NonNull C53645j c53645j) {
            ViewPager2.this.f26695w.mo23212k(view, c53645j);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
        public boolean performAccessibilityAction(@NonNull RecyclerView.C4685w c4685w, @NonNull RecyclerView.C4659a0 c4659a0, int i14, Bundle bundle) {
            return ViewPager2.this.f26695w.mo23203b(i14) ? ViewPager2.this.f26695w.mo23213l(i14) : super.performAccessibilityAction(c4685w, c4659a0, i14, bundle);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
        public boolean requestChildRectangleOnScreen(@NonNull RecyclerView recyclerView, @NonNull View view, @NonNull Rect rect, boolean z14, boolean z15) {
            return false;
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$j */
    public class C4860j extends AbstractC4855e {

        /* renamed from: b */
        public final InterfaceC53648m f26707b;

        /* renamed from: c */
        public final InterfaceC53648m f26708c;

        /* renamed from: d */
        public RecyclerView.AbstractC4672j f26709d;

        /* renamed from: androidx.viewpager2.widget.ViewPager2$j$a */
        public class a implements InterfaceC53648m {
            public a() {
            }

            @Override // p438n3.InterfaceC53648m
            /* renamed from: a */
            public boolean mo23227a(@NonNull View view, InterfaceC53648m.a aVar) {
                C4860j.this.m23225x(((ViewPager2) view).getCurrentItem() + 1);
                return true;
            }
        }

        /* renamed from: androidx.viewpager2.widget.ViewPager2$j$b */
        public class b implements InterfaceC53648m {
            public b() {
            }

            @Override // p438n3.InterfaceC53648m
            /* renamed from: a */
            public boolean mo23227a(@NonNull View view, InterfaceC53648m.a aVar) {
                C4860j.this.m23225x(((ViewPager2) view).getCurrentItem() - 1);
                return true;
            }
        }

        /* renamed from: androidx.viewpager2.widget.ViewPager2$j$c */
        public class c extends AbstractC4857g {
            public c() {
                super(null);
            }

            @Override // androidx.viewpager2.widget.ViewPager2.AbstractC4857g, androidx.recyclerview.widget.RecyclerView.AbstractC4672j
            /* renamed from: a */
            public void mo22244a() {
                C4860j.this.m23226y();
            }
        }

        public C4860j() {
            super(ViewPager2.this, null);
            this.f26707b = new a();
            this.f26708c = new b();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC4855e
        /* renamed from: a */
        public boolean mo23202a() {
            return true;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC4855e
        /* renamed from: c */
        public boolean mo23204c(int i14, Bundle bundle) {
            return i14 == 8192 || i14 == 4096;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC4855e
        /* renamed from: e */
        public void mo23206e(RecyclerView.AbstractC4670h<?> abstractC4670h) {
            m23226y();
            if (abstractC4670h != null) {
                abstractC4670h.registerAdapterDataObserver(this.f26709d);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC4855e
        /* renamed from: f */
        public void mo23207f(RecyclerView.AbstractC4670h<?> abstractC4670h) {
            if (abstractC4670h != null) {
                abstractC4670h.unregisterAdapterDataObserver(this.f26709d);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC4855e
        /* renamed from: g */
        public String mo23208g() {
            if (mo23202a()) {
                return "androidx.viewpager.widget.ViewPager";
            }
            throw new IllegalStateException();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC4855e
        /* renamed from: h */
        public void mo23209h(@NonNull C4865b c4865b, @NonNull RecyclerView recyclerView) {
            C46023c1.m145043y0(recyclerView, 2);
            this.f26709d = new c();
            if (C46023c1.m145040x(ViewPager2.this) == 0) {
                C46023c1.m145043y0(ViewPager2.this, 1);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC4855e
        /* renamed from: i */
        public void mo23210i(AccessibilityNodeInfo accessibilityNodeInfo) {
            C53645j c53645jM168124W0 = C53645j.m168124W0(accessibilityNodeInfo);
            m23222u(c53645jM168124W0);
            m23224w(c53645jM168124W0);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC4855e
        /* renamed from: k */
        public void mo23212k(@NonNull View view, @NonNull C53645j c53645j) {
            m23223v(view, c53645j);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC4855e
        /* renamed from: m */
        public boolean mo23214m(int i14, Bundle bundle) {
            if (!mo23204c(i14, bundle)) {
                throw new IllegalStateException();
            }
            m23225x(i14 == 8192 ? ViewPager2.this.getCurrentItem() - 1 : ViewPager2.this.getCurrentItem() + 1);
            return true;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC4855e
        /* renamed from: n */
        public void mo23215n() {
            m23226y();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC4855e
        /* renamed from: p */
        public void mo23217p(@NonNull AccessibilityEvent accessibilityEvent) {
            accessibilityEvent.setSource(ViewPager2.this);
            accessibilityEvent.setClassName(mo23208g());
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC4855e
        /* renamed from: q */
        public void mo23218q() {
            m23226y();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC4855e
        /* renamed from: r */
        public void mo23219r() {
            m23226y();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC4855e
        /* renamed from: s */
        public void mo23220s() {
            m23226y();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC4855e
        /* renamed from: t */
        public void mo23221t() {
            m23226y();
        }

        /* renamed from: u */
        public final void m23222u(C53645j c53645j) {
            int itemCount;
            int itemCount2;
            if (ViewPager2.this.getAdapter() != null) {
                itemCount2 = 1;
                if (ViewPager2.this.getOrientation() == 1) {
                    itemCount2 = ViewPager2.this.getAdapter().getItemCount();
                    itemCount = 1;
                } else {
                    itemCount = ViewPager2.this.getAdapter().getItemCount();
                }
            } else {
                itemCount = 0;
                itemCount2 = 0;
            }
            c53645j.m168189i0(C53645j.e.m168252a(itemCount2, itemCount, false, 0));
        }

        /* renamed from: v */
        public final void m23223v(View view, C53645j c53645j) {
            c53645j.m168191j0(C53645j.f.m168253a(ViewPager2.this.getOrientation() == 1 ? ViewPager2.this.f26682j.getPosition(view) : 0, 1, ViewPager2.this.getOrientation() == 0 ? ViewPager2.this.f26682j.getPosition(view) : 0, 1, false, false));
        }

        /* renamed from: w */
        public final void m23224w(C53645j c53645j) {
            int itemCount;
            RecyclerView.AbstractC4670h adapter = ViewPager2.this.getAdapter();
            if (adapter == null || (itemCount = adapter.getItemCount()) == 0 || !ViewPager2.this.m23187e()) {
                return;
            }
            if (ViewPager2.this.f26679g > 0) {
                c53645j.m168173a(Segment.SIZE);
            }
            if (ViewPager2.this.f26679g < itemCount - 1) {
                c53645j.m168173a(4096);
            }
            c53645j.m168145I0(true);
        }

        /* renamed from: x */
        public void m23225x(int i14) {
            if (ViewPager2.this.m23187e()) {
                ViewPager2.this.m23193k(i14, true);
            }
        }

        /* renamed from: y */
        public void m23226y() {
            int itemCount;
            ViewPager2 viewPager2 = ViewPager2.this;
            int i14 = R.id.accessibilityActionPageLeft;
            C46023c1.m145009h0(viewPager2, R.id.accessibilityActionPageLeft);
            C46023c1.m145009h0(viewPager2, R.id.accessibilityActionPageRight);
            C46023c1.m145009h0(viewPager2, R.id.accessibilityActionPageUp);
            C46023c1.m145009h0(viewPager2, R.id.accessibilityActionPageDown);
            if (ViewPager2.this.getAdapter() == null || (itemCount = ViewPager2.this.getAdapter().getItemCount()) == 0 || !ViewPager2.this.m23187e()) {
                return;
            }
            if (ViewPager2.this.getOrientation() != 0) {
                if (ViewPager2.this.f26679g < itemCount - 1) {
                    C46023c1.m145013j0(viewPager2, new C53645j.a(R.id.accessibilityActionPageDown, null), null, this.f26707b);
                }
                if (ViewPager2.this.f26679g > 0) {
                    C46023c1.m145013j0(viewPager2, new C53645j.a(R.id.accessibilityActionPageUp, null), null, this.f26708c);
                    return;
                }
                return;
            }
            boolean zM23186d = ViewPager2.this.m23186d();
            int i15 = zM23186d ? 16908360 : 16908361;
            if (zM23186d) {
                i14 = 16908361;
            }
            if (ViewPager2.this.f26679g < itemCount - 1) {
                C46023c1.m145013j0(viewPager2, new C53645j.a(i15, null), null, this.f26707b);
            }
            if (ViewPager2.this.f26679g > 0) {
                C46023c1.m145013j0(viewPager2, new C53645j.a(i14, null), null, this.f26708c);
            }
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$k */
    public interface InterfaceC4861k {
        void transformPage(@NonNull View view, float f14);
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$l */
    public class C4862l extends C4712r {
        public C4862l() {
        }

        @Override // androidx.recyclerview.widget.C4712r, androidx.recyclerview.widget.AbstractC4716v
        /* renamed from: f */
        public View mo22591f(RecyclerView.AbstractC4678p abstractC4678p) {
            if (ViewPager2.this.m23185c()) {
                return null;
            }
            return super.mo22591f(abstractC4678p);
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$m */
    public static class RunnableC4863m implements Runnable {

        /* renamed from: d */
        public final int f26715d;

        /* renamed from: e */
        public final RecyclerView f26716e;

        public RunnableC4863m(int i14, RecyclerView recyclerView) {
            this.f26715d = i14;
            this.f26716e = recyclerView;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f26716e.smoothScrollToPosition(this.f26715d);
        }
    }

    public ViewPager2(@NonNull Context context) throws IllegalStateException {
        super(context);
        this.f26676d = new Rect();
        this.f26677e = new Rect();
        this.f26678f = new C4865b(3);
        this.f26680h = false;
        this.f26681i = new C4851a();
        this.f26683k = -1;
        this.f26691s = null;
        this.f26692t = false;
        this.f26693u = true;
        this.f26694v = -1;
        m23184b(context, null);
    }

    /* renamed from: a */
    public final RecyclerView.InterfaceC4680r m23183a() {
        return new C4854d();
    }

    /* renamed from: b */
    public final void m23184b(Context context, AttributeSet attributeSet) throws IllegalStateException {
        this.f26695w = f26675x ? new C4860j() : new C4856f();
        RecyclerViewImpl recyclerViewImpl = new RecyclerViewImpl(context);
        this.f26685m = recyclerViewImpl;
        recyclerViewImpl.setId(C46023c1.m145014k());
        this.f26685m.setDescendantFocusability(131072);
        C4858h c4858h = new C4858h(context);
        this.f26682j = c4858h;
        this.f26685m.setLayoutManager(c4858h);
        this.f26685m.setScrollingTouchSlop(1);
        m23194l(context, attributeSet);
        this.f26685m.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.f26685m.addOnChildAttachStateChangeListener(m23183a());
        C4868e c4868e = new C4868e(this);
        this.f26687o = c4868e;
        this.f26689q = new C4866c(this, c4868e, this.f26685m);
        C4862l c4862l = new C4862l();
        this.f26686n = c4862l;
        c4862l.m22607b(this.f26685m);
        this.f26685m.addOnScrollListener(this.f26687o);
        C4865b c4865b = new C4865b(3);
        this.f26688p = c4865b;
        this.f26687o.m23250l(c4865b);
        C4852b c4852b = new C4852b();
        C4853c c4853c = new C4853c();
        this.f26688p.m23233a(c4852b);
        this.f26688p.m23233a(c4853c);
        this.f26695w.mo23209h(this.f26688p, this.f26685m);
        this.f26688p.m23233a(this.f26678f);
        C4867d c4867d = new C4867d(this.f26682j);
        this.f26690r = c4867d;
        this.f26688p.m23233a(c4867d);
        RecyclerView recyclerView = this.f26685m;
        attachViewToParent(recyclerView, 0, recyclerView.getLayoutParams());
    }

    /* renamed from: c */
    public boolean m23185c() {
        return this.f26689q.m23236a();
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i14) {
        return this.f26685m.canScrollHorizontally(i14);
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i14) {
        return this.f26685m.canScrollVertically(i14);
    }

    /* renamed from: d */
    public boolean m23186d() {
        return this.f26682j.getLayoutDirection() == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        Parcelable parcelable = sparseArray.get(getId());
        if (parcelable instanceof SavedState) {
            int i14 = ((SavedState) parcelable).f26697d;
            sparseArray.put(this.f26685m.getId(), sparseArray.get(i14));
            sparseArray.remove(i14);
        }
        super.dispatchRestoreInstanceState(sparseArray);
        m23191i();
    }

    /* renamed from: e */
    public boolean m23187e() {
        return this.f26693u;
    }

    /* renamed from: f */
    public final void m23188f(RecyclerView.AbstractC4670h<?> abstractC4670h) {
        if (abstractC4670h != null) {
            abstractC4670h.registerAdapterDataObserver(this.f26681i);
        }
    }

    /* renamed from: g */
    public void m23189g(@NonNull AbstractC4859i abstractC4859i) {
        this.f26678f.m23233a(abstractC4859i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return this.f26695w.mo23202a() ? this.f26695w.mo23208g() : super.getAccessibilityClassName();
    }

    public RecyclerView.AbstractC4670h getAdapter() {
        return this.f26685m.getAdapter();
    }

    public int getCurrentItem() {
        return this.f26679g;
    }

    public int getItemDecorationCount() {
        return this.f26685m.getItemDecorationCount();
    }

    public int getOffscreenPageLimit() {
        return this.f26694v;
    }

    public int getOrientation() {
        return this.f26682j.getOrientation() == 1 ? 1 : 0;
    }

    public int getPageSize() {
        int height;
        int paddingBottom;
        RecyclerView recyclerView = this.f26685m;
        if (getOrientation() == 0) {
            height = recyclerView.getWidth() - recyclerView.getPaddingLeft();
            paddingBottom = recyclerView.getPaddingRight();
        } else {
            height = recyclerView.getHeight() - recyclerView.getPaddingTop();
            paddingBottom = recyclerView.getPaddingBottom();
        }
        return height - paddingBottom;
    }

    public int getScrollState() {
        return this.f26687o.m23244f();
    }

    /* renamed from: h */
    public void m23190h() {
        if (this.f26690r.m23237a() == null) {
            return;
        }
        double dM23243e = this.f26687o.m23243e();
        int i14 = (int) dM23243e;
        float f14 = (float) (dM23243e - i14);
        this.f26690r.onPageScrolled(i14, f14, Math.round(getPageSize() * f14));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: i */
    public final void m23191i() {
        RecyclerView.AbstractC4670h adapter;
        if (this.f26683k == -1 || (adapter = getAdapter()) == 0) {
            return;
        }
        Parcelable parcelable = this.f26684l;
        if (parcelable != null) {
            if (adapter instanceof InterfaceC4849c) {
                ((InterfaceC4849c) adapter).restoreState(parcelable);
            }
            this.f26684l = null;
        }
        int iMax = Math.max(0, Math.min(this.f26683k, adapter.getItemCount() - 1));
        this.f26679g = iMax;
        this.f26683k = -1;
        this.f26685m.scrollToPosition(iMax);
        this.f26695w.mo23215n();
    }

    /* renamed from: j */
    public void m23192j(int i14, boolean z14) {
        if (m23185c()) {
            throw new IllegalStateException("Cannot change current item when ViewPager2 is fake dragging");
        }
        m23193k(i14, z14);
    }

    /* renamed from: k */
    public void m23193k(int i14, boolean z14) {
        RecyclerView.AbstractC4670h adapter = getAdapter();
        if (adapter == null) {
            if (this.f26683k != -1) {
                this.f26683k = Math.max(i14, 0);
                return;
            }
            return;
        }
        if (adapter.getItemCount() <= 0) {
            return;
        }
        int iMin = Math.min(Math.max(i14, 0), adapter.getItemCount() - 1);
        if (iMin == this.f26679g && this.f26687o.m23246h()) {
            return;
        }
        int i15 = this.f26679g;
        if (iMin == i15 && z14) {
            return;
        }
        double dM23243e = i15;
        this.f26679g = iMin;
        this.f26695w.mo23219r();
        if (!this.f26687o.m23246h()) {
            dM23243e = this.f26687o.m23243e();
        }
        this.f26687o.m23249k(iMin, z14);
        if (!z14) {
            this.f26685m.scrollToPosition(iMin);
            return;
        }
        double d14 = iMin;
        if (Math.abs(d14 - dM23243e) <= 3.0d) {
            this.f26685m.smoothScrollToPosition(iMin);
            return;
        }
        this.f26685m.scrollToPosition(d14 > dM23243e ? iMin - 3 : iMin + 3);
        RecyclerView recyclerView = this.f26685m;
        recyclerView.post(new RunnableC4863m(iMin, recyclerView));
    }

    /* renamed from: l */
    public final void m23194l(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4846R.styleable.ViewPager2);
        C46023c1.m145017l0(this, context, C4846R.styleable.ViewPager2, attributeSet, typedArrayObtainStyledAttributes, 0, 0);
        try {
            setOrientation(typedArrayObtainStyledAttributes.getInt(C4846R.styleable.ViewPager2_android_orientation, 0));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* renamed from: m */
    public final void m23195m(RecyclerView.AbstractC4670h<?> abstractC4670h) {
        if (abstractC4670h != null) {
            abstractC4670h.unregisterAdapterDataObserver(this.f26681i);
        }
    }

    /* renamed from: n */
    public void m23196n(@NonNull AbstractC4859i abstractC4859i) {
        this.f26678f.m23234b(abstractC4859i);
    }

    /* renamed from: o */
    public void m23197o() {
        C4712r c4712r = this.f26686n;
        if (c4712r == null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        View viewMo22591f = c4712r.mo22591f(this.f26682j);
        if (viewMo22591f == null) {
            return;
        }
        int position = this.f26682j.getPosition(viewMo22591f);
        if (position != this.f26679g && getScrollState() == 0) {
            this.f26688p.onPageSelected(position);
        }
        this.f26680h = false;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.f26695w.mo23210i(accessibilityNodeInfo);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z14, int i14, int i15, int i16, int i17) {
        int measuredWidth = this.f26685m.getMeasuredWidth();
        int measuredHeight = this.f26685m.getMeasuredHeight();
        this.f26676d.left = getPaddingLeft();
        this.f26676d.right = (i16 - i14) - getPaddingRight();
        this.f26676d.top = getPaddingTop();
        this.f26676d.bottom = (i17 - i15) - getPaddingBottom();
        Gravity.apply(MaterialCardView.CHECKED_ICON_GRAVITY_TOP_START, measuredWidth, measuredHeight, this.f26676d, this.f26677e);
        RecyclerView recyclerView = this.f26685m;
        Rect rect = this.f26677e;
        recyclerView.layout(rect.left, rect.top, rect.right, rect.bottom);
        if (this.f26680h) {
            m23197o();
        }
    }

    @Override // android.view.View
    public void onMeasure(int i14, int i15) {
        measureChild(this.f26685m, i14, i15);
        int measuredWidth = this.f26685m.getMeasuredWidth();
        int measuredHeight = this.f26685m.getMeasuredHeight();
        int measuredState = this.f26685m.getMeasuredState();
        int paddingLeft = measuredWidth + getPaddingLeft() + getPaddingRight();
        int paddingTop = measuredHeight + getPaddingTop() + getPaddingBottom();
        setMeasuredDimension(View.resolveSizeAndState(Math.max(paddingLeft, getSuggestedMinimumWidth()), i14, measuredState), View.resolveSizeAndState(Math.max(paddingTop, getSuggestedMinimumHeight()), i15, measuredState << 16));
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f26683k = savedState.f26698e;
        this.f26684l = savedState.f26699f;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f26697d = this.f26685m.getId();
        int i14 = this.f26683k;
        if (i14 == -1) {
            i14 = this.f26679g;
        }
        savedState.f26698e = i14;
        Parcelable parcelable = this.f26684l;
        if (parcelable != null) {
            savedState.f26699f = parcelable;
            return savedState;
        }
        Object adapter = this.f26685m.getAdapter();
        if (adapter instanceof InterfaceC4849c) {
            savedState.f26699f = ((InterfaceC4849c) adapter).saveState();
        }
        return savedState;
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        throw new IllegalStateException(ViewPager2.class.getSimpleName() + " does not support direct child views");
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int i14, Bundle bundle) {
        return this.f26695w.mo23204c(i14, bundle) ? this.f26695w.mo23214m(i14, bundle) : super.performAccessibilityAction(i14, bundle);
    }

    public void setAdapter(RecyclerView.AbstractC4670h abstractC4670h) {
        RecyclerView.AbstractC4670h adapter = this.f26685m.getAdapter();
        this.f26695w.mo23207f(adapter);
        m23195m(adapter);
        this.f26685m.setAdapter(abstractC4670h);
        this.f26679g = 0;
        m23191i();
        this.f26695w.mo23206e(abstractC4670h);
        m23188f(abstractC4670h);
    }

    public void setCurrentItem(int i14) {
        m23192j(i14, true);
    }

    @Override // android.view.View
    public void setLayoutDirection(int i14) {
        super.setLayoutDirection(i14);
        this.f26695w.mo23218q();
    }

    public void setOffscreenPageLimit(int i14) {
        if (i14 < 1 && i14 != -1) {
            throw new IllegalArgumentException("Offscreen page limit must be OFFSCREEN_PAGE_LIMIT_DEFAULT or a number > 0");
        }
        this.f26694v = i14;
        this.f26685m.requestLayout();
    }

    public void setOrientation(int i14) {
        this.f26682j.setOrientation(i14);
        this.f26695w.mo23220s();
    }

    public void setPageTransformer(InterfaceC4861k interfaceC4861k) {
        if (interfaceC4861k != null) {
            if (!this.f26692t) {
                this.f26691s = this.f26685m.getItemAnimator();
                this.f26692t = true;
            }
            this.f26685m.setItemAnimator(null);
        } else if (this.f26692t) {
            this.f26685m.setItemAnimator(this.f26691s);
            this.f26691s = null;
            this.f26692t = false;
        }
        if (interfaceC4861k == this.f26690r.m23237a()) {
            return;
        }
        this.f26690r.m23238b(interfaceC4861k);
        m23190h();
    }

    public void setUserInputEnabled(boolean z14) {
        this.f26693u = z14;
        this.f26695w.mo23221t();
    }

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C4850a();

        /* renamed from: d */
        public int f26697d;

        /* renamed from: e */
        public int f26698e;

        /* renamed from: f */
        public Parcelable f26699f;

        /* renamed from: androidx.viewpager2.widget.ViewPager2$SavedState$a */
        public class C4850a implements Parcelable.ClassLoaderCreator<SavedState> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return createFromParcel(parcel, null);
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

        @SuppressLint({"ClassVerificationFailure"})
        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            m23198a(parcel, classLoader);
        }

        /* renamed from: a */
        public final void m23198a(Parcel parcel, ClassLoader classLoader) {
            this.f26697d = parcel.readInt();
            this.f26698e = parcel.readInt();
            this.f26699f = parcel.readParcelable(classLoader);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i14) {
            super.writeToParcel(parcel, i14);
            parcel.writeInt(this.f26697d);
            parcel.writeInt(this.f26698e);
            parcel.writeParcelable(this.f26699f, i14);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public ViewPager2(@NonNull Context context, AttributeSet attributeSet) throws IllegalStateException {
        super(context, attributeSet);
        this.f26676d = new Rect();
        this.f26677e = new Rect();
        this.f26678f = new C4865b(3);
        this.f26680h = false;
        this.f26681i = new C4851a();
        this.f26683k = -1;
        this.f26691s = null;
        this.f26692t = false;
        this.f26693u = true;
        this.f26694v = -1;
        m23184b(context, attributeSet);
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$d */
    public class C4854d implements RecyclerView.InterfaceC4680r {
        public C4854d() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC4680r
        public void onChildViewAttachedToWindow(@NonNull View view) {
            RecyclerView.C4679q c4679q = (RecyclerView.C4679q) view.getLayoutParams();
            if (((ViewGroup.MarginLayoutParams) c4679q).width != -1 || ((ViewGroup.MarginLayoutParams) c4679q).height != -1) {
                throw new IllegalStateException("Pages must fill the whole ViewPager2 (use match_parent)");
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC4680r
        public void onChildViewDetachedFromWindow(@NonNull View view) {
        }
    }

    /* renamed from: androidx.viewpager2.widget.ViewPager2$i */
    public static abstract class AbstractC4859i {
        public void onPageScrollStateChanged(int i14) {
        }

        public void onPageSelected(int i14) {
        }

        public void onPageScrolled(int i14, float f14, int i15) {
        }
    }
}
