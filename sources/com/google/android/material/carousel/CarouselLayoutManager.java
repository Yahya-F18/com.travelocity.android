package com.google.android.material.carousel;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.C4707m;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.C18818R;
import com.google.android.material.carousel.C18890a;
import hl3.C32369a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import ll3.AbstractC44343b;
import ll3.InterfaceC44342a;
import ll3.InterfaceC44344c;
import p052c3.C7441b;
import p259g3.C28834a;
import p397l3.C42826i;

/* loaded from: classes10.dex */
public class CarouselLayoutManager extends RecyclerView.AbstractC4678p implements InterfaceC44342a {

    /* renamed from: d */
    public int f61748d;

    /* renamed from: e */
    public int f61749e;

    /* renamed from: f */
    public int f61750f;

    /* renamed from: i */
    @NonNull
    public AbstractC44343b f61753i;

    /* renamed from: j */
    public C18891b f61754j;

    /* renamed from: k */
    public C18890a f61755k;

    /* renamed from: g */
    public boolean f61751g = false;

    /* renamed from: h */
    public final C18888c f61752h = new C18888c();

    /* renamed from: l */
    public int f61756l = 0;

    /* renamed from: com.google.android.material.carousel.CarouselLayoutManager$a */
    public class C18886a extends C4707m {
        public C18886a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.C4707m
        public int calculateDxToMakeVisible(View view, int i14) {
            CarouselLayoutManager carouselLayoutManager = CarouselLayoutManager.this;
            return (int) (CarouselLayoutManager.this.f61748d - carouselLayoutManager.m50347H(carouselLayoutManager.f61754j.m50398f(), CarouselLayoutManager.this.getPosition(view)));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4688z
        public PointF computeScrollVectorForPosition(int i14) {
            if (CarouselLayoutManager.this.f61754j == null) {
                return null;
            }
            CarouselLayoutManager carouselLayoutManager = CarouselLayoutManager.this;
            return new PointF(carouselLayoutManager.m50347H(carouselLayoutManager.f61754j.m50398f(), i14) - CarouselLayoutManager.this.f61748d, 0.0f);
        }
    }

    /* renamed from: com.google.android.material.carousel.CarouselLayoutManager$b */
    public static final class C18887b {

        /* renamed from: a */
        public View f61758a;

        /* renamed from: b */
        public float f61759b;

        /* renamed from: c */
        public C18889d f61760c;

        public C18887b(View view, float f14, C18889d c18889d) {
            this.f61758a = view;
            this.f61759b = f14;
            this.f61760c = c18889d;
        }
    }

    /* renamed from: com.google.android.material.carousel.CarouselLayoutManager$c */
    public static class C18888c extends RecyclerView.AbstractC4677o {

        /* renamed from: a */
        public final Paint f61761a;

        /* renamed from: b */
        public List<C18890a.c> f61762b;

        public C18888c() {
            Paint paint = new Paint();
            this.f61761a = paint;
            this.f61762b = Collections.unmodifiableList(new ArrayList());
            paint.setStrokeWidth(5.0f);
            paint.setColor(-65281);
        }

        /* renamed from: a */
        public void m50368a(List<C18890a.c> list) {
            this.f61762b = Collections.unmodifiableList(list);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4677o
        public void onDrawOver(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.C4659a0 c4659a0) {
            super.onDrawOver(canvas, recyclerView, c4659a0);
            this.f61761a.setStrokeWidth(recyclerView.getResources().getDimension(C18818R.dimen.m3_carousel_debug_keyline_width));
            for (C18890a.c cVar : this.f61762b) {
                this.f61761a.setColor(C7441b.m31267e(-65281, -16776961, cVar.f61778c));
                canvas.drawLine(cVar.f61777b, ((CarouselLayoutManager) recyclerView.getLayoutManager()).m50346G(), cVar.f61777b, ((CarouselLayoutManager) recyclerView.getLayoutManager()).m50343D(), this.f61761a);
            }
        }
    }

    /* renamed from: com.google.android.material.carousel.CarouselLayoutManager$d */
    public static class C18889d {

        /* renamed from: a */
        public final C18890a.c f61763a;

        /* renamed from: b */
        public final C18890a.c f61764b;

        public C18889d(C18890a.c cVar, C18890a.c cVar2) {
            C42826i.m135054a(cVar.f61776a <= cVar2.f61776a);
            this.f61763a = cVar;
            this.f61764b = cVar2;
        }
    }

    public CarouselLayoutManager() {
        m50354Q(new C18892c());
    }

    /* renamed from: I */
    public static C18889d m50332I(List<C18890a.c> list, float f14, boolean z14) {
        float f15 = Float.MAX_VALUE;
        int i14 = -1;
        int i15 = -1;
        int i16 = -1;
        int i17 = -1;
        float f16 = -3.4028235E38f;
        float f17 = Float.MAX_VALUE;
        float f18 = Float.MAX_VALUE;
        for (int i18 = 0; i18 < list.size(); i18++) {
            C18890a.c cVar = list.get(i18);
            float f19 = z14 ? cVar.f61777b : cVar.f61776a;
            float fAbs = Math.abs(f19 - f14);
            if (f19 <= f14 && fAbs <= f15) {
                i14 = i18;
                f15 = fAbs;
            }
            if (f19 > f14 && fAbs <= f17) {
                i16 = i18;
                f17 = fAbs;
            }
            if (f19 <= f18) {
                i15 = i18;
                f18 = f19;
            }
            if (f19 > f16) {
                i17 = i18;
                f16 = f19;
            }
        }
        if (i14 == -1) {
            i14 = i15;
        }
        if (i16 == -1) {
            i16 = i17;
        }
        return new C18889d(list.get(i14), list.get(i16));
    }

    /* renamed from: J */
    private boolean m50333J() {
        return getLayoutDirection() == 1;
    }

    private int scrollBy(int i14, RecyclerView.C4685w c4685w, RecyclerView.C4659a0 c4659a0) {
        if (getChildCount() == 0 || i14 == 0) {
            return 0;
        }
        int iM50339y = m50339y(i14, this.f61748d, this.f61749e, this.f61750f);
        this.f61748d += iM50339y;
        m50356S();
        float fM50374d = this.f61755k.m50374d() / 2.0f;
        int iM50365w = m50365w(getPosition(getChildAt(0)));
        Rect rect = new Rect();
        for (int i15 = 0; i15 < getChildCount(); i15++) {
            m50352O(getChildAt(i15), iM50365w, fM50374d, rect);
            iM50365w = m50360r(iM50365w, (int) this.f61755k.m50374d());
        }
        m50340A(c4685w, c4659a0);
        return iM50339y;
    }

    /* renamed from: y */
    public static int m50339y(int i14, int i15, int i16, int i17) {
        int i18 = i15 + i14;
        return i18 < i16 ? i16 - i15 : i18 > i17 ? i17 - i15 : i14;
    }

    /* renamed from: A */
    public final void m50340A(RecyclerView.C4685w c4685w, RecyclerView.C4659a0 c4659a0) {
        m50353P(c4685w);
        if (getChildCount() == 0) {
            m50363u(c4685w, this.f61756l - 1);
            m50362t(c4685w, c4659a0, this.f61756l);
        } else {
            int position = getPosition(getChildAt(0));
            int position2 = getPosition(getChildAt(getChildCount() - 1));
            m50363u(c4685w, position - 1);
            m50362t(c4685w, c4659a0, position2 + 1);
        }
        m50357T();
    }

    /* renamed from: B */
    public final float m50341B(View view) {
        super.getDecoratedBoundsWithMargins(view, new Rect());
        return r0.centerX();
    }

    /* renamed from: C */
    public final float m50342C(float f14, C18889d c18889d) {
        C18890a.c cVar = c18889d.f61763a;
        float f15 = cVar.f61779d;
        C18890a.c cVar2 = c18889d.f61764b;
        return C32369a.m95829b(f15, cVar2.f61779d, cVar.f61777b, cVar2.f61777b, f14);
    }

    /* renamed from: D */
    public final int m50343D() {
        return getHeight() - getPaddingBottom();
    }

    /* renamed from: E */
    public final int m50344E() {
        if (m50333J()) {
            return 0;
        }
        return getWidth();
    }

    /* renamed from: F */
    public final int m50345F() {
        if (m50333J()) {
            return getWidth();
        }
        return 0;
    }

    /* renamed from: G */
    public final int m50346G() {
        return getPaddingTop();
    }

    /* renamed from: H */
    public final int m50347H(C18890a c18890a, int i14) {
        return (int) (m50333J() ? ((mo50358g() - c18890a.m50376f().f61776a) - (i14 * c18890a.m50374d())) - (c18890a.m50374d() / 2.0f) : ((i14 * c18890a.m50374d()) - c18890a.m50371a().f61776a) + (c18890a.m50374d() / 2.0f));
    }

    /* renamed from: K */
    public final boolean m50348K(float f14, C18889d c18889d) {
        int iM50361s = m50361s((int) f14, (int) (m50342C(f14, c18889d) / 2.0f));
        return m50333J() ? iM50361s < 0 : iM50361s > mo50358g();
    }

    /* renamed from: L */
    public final boolean m50349L(float f14, C18889d c18889d) {
        int iM50360r = m50360r((int) f14, (int) (m50342C(f14, c18889d) / 2.0f));
        return m50333J() ? iM50360r > mo50358g() : iM50360r < 0;
    }

    /* renamed from: M */
    public final void m50350M() {
        if (this.f61751g && Log.isLoggable("CarouselLayoutManager", 3)) {
            Log.d("CarouselLayoutManager", "internal representation of views on the screen");
            for (int i14 = 0; i14 < getChildCount(); i14++) {
                View childAt = getChildAt(i14);
                Log.d("CarouselLayoutManager", "item position " + getPosition(childAt) + ", center:" + m50341B(childAt) + ", child index:" + i14);
            }
            Log.d("CarouselLayoutManager", "==============");
        }
    }

    /* renamed from: N */
    public final C18887b m50351N(RecyclerView.C4685w c4685w, float f14, int i14) {
        float fM50374d = this.f61755k.m50374d() / 2.0f;
        View viewM22313o = c4685w.m22313o(i14);
        measureChildWithMargins(viewM22313o, 0, 0);
        float fM50360r = m50360r((int) f14, (int) fM50374d);
        C18889d c18889dM50332I = m50332I(this.f61755k.m50375e(), fM50360r, false);
        float fM50364v = m50364v(viewM22313o, fM50360r, c18889dM50332I);
        m50355R(viewM22313o, fM50360r, c18889dM50332I);
        return new C18887b(viewM22313o, fM50364v, c18889dM50332I);
    }

    /* renamed from: O */
    public final void m50352O(View view, float f14, float f15, Rect rect) {
        float fM50360r = m50360r((int) f14, (int) f15);
        C18889d c18889dM50332I = m50332I(this.f61755k.m50375e(), fM50360r, false);
        float fM50364v = m50364v(view, fM50360r, c18889dM50332I);
        m50355R(view, fM50360r, c18889dM50332I);
        super.getDecoratedBoundsWithMargins(view, rect);
        view.offsetLeftAndRight((int) (fM50364v - (rect.left + f15)));
    }

    /* renamed from: P */
    public final void m50353P(RecyclerView.C4685w c4685w) {
        while (getChildCount() > 0) {
            View childAt = getChildAt(0);
            float fM50341B = m50341B(childAt);
            if (!m50349L(fM50341B, m50332I(this.f61755k.m50375e(), fM50341B, true))) {
                break;
            } else {
                removeAndRecycleView(childAt, c4685w);
            }
        }
        while (getChildCount() - 1 >= 0) {
            View childAt2 = getChildAt(getChildCount() - 1);
            float fM50341B2 = m50341B(childAt2);
            if (!m50348K(fM50341B2, m50332I(this.f61755k.m50375e(), fM50341B2, true))) {
                return;
            } else {
                removeAndRecycleView(childAt2, c4685w);
            }
        }
    }

    /* renamed from: Q */
    public void m50354Q(@NonNull AbstractC44343b abstractC44343b) {
        this.f61753i = abstractC44343b;
        this.f61754j = null;
        requestLayout();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: R */
    public final void m50355R(View view, float f14, C18889d c18889d) {
        if (view instanceof InterfaceC44344c) {
            C18890a.c cVar = c18889d.f61763a;
            float f15 = cVar.f61778c;
            C18890a.c cVar2 = c18889d.f61764b;
            ((InterfaceC44344c) view).m139662a(C32369a.m95829b(f15, cVar2.f61778c, cVar.f61776a, cVar2.f61776a, f14));
        }
    }

    /* renamed from: S */
    public final void m50356S() {
        int i14 = this.f61750f;
        int i15 = this.f61749e;
        if (i14 <= i15) {
            this.f61755k = m50333J() ? this.f61754j.m50400h() : this.f61754j.m50399g();
        } else {
            this.f61755k = this.f61754j.m50401i(this.f61748d, i15, i14);
        }
        this.f61752h.m50368a(this.f61755k.m50375e());
    }

    /* renamed from: T */
    public final void m50357T() {
        if (!this.f61751g || getChildCount() < 1) {
            return;
        }
        int i14 = 0;
        while (i14 < getChildCount() - 1) {
            int position = getPosition(getChildAt(i14));
            int i15 = i14 + 1;
            int position2 = getPosition(getChildAt(i15));
            if (position > position2) {
                m50350M();
                throw new IllegalStateException("Detected invalid child order. Child at index [" + i14 + "] had adapter position [" + position + "] and child at index [" + i15 + "] had adapter position [" + position2 + "].");
            }
            i14 = i15;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public boolean canScrollHorizontally() {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public int computeHorizontalScrollExtent(@NonNull RecyclerView.C4659a0 c4659a0) {
        return (int) this.f61754j.m50398f().m50374d();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public int computeHorizontalScrollOffset(@NonNull RecyclerView.C4659a0 c4659a0) {
        return this.f61748d;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public int computeHorizontalScrollRange(@NonNull RecyclerView.C4659a0 c4659a0) {
        return this.f61750f - this.f61749e;
    }

    @Override // ll3.InterfaceC44342a
    /* renamed from: g */
    public int mo50358g() {
        return getWidth();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public RecyclerView.C4679q generateDefaultLayoutParams() {
        return new RecyclerView.C4679q(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public void getDecoratedBoundsWithMargins(@NonNull View view, @NonNull Rect rect) {
        super.getDecoratedBoundsWithMargins(view, rect);
        float fCenterX = rect.centerX();
        float fWidth = (rect.width() - m50342C(fCenterX, m50332I(this.f61755k.m50375e(), fCenterX, true))) / 2.0f;
        rect.set((int) (rect.left + fWidth), rect.top, (int) (rect.right - fWidth), rect.bottom);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public void measureChildWithMargins(@NonNull View view, int i14, int i15) {
        if (!(view instanceof InterfaceC44344c)) {
            throw new IllegalStateException("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
        }
        RecyclerView.C4679q c4679q = (RecyclerView.C4679q) view.getLayoutParams();
        Rect rect = new Rect();
        calculateItemDecorationsForChild(view, rect);
        int i16 = i14 + rect.left + rect.right;
        int i17 = i15 + rect.top + rect.bottom;
        C18891b c18891b = this.f61754j;
        view.measure(RecyclerView.AbstractC4678p.getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight() + ((ViewGroup.MarginLayoutParams) c4679q).leftMargin + ((ViewGroup.MarginLayoutParams) c4679q).rightMargin + i16, (int) (c18891b != null ? c18891b.m50398f().m50374d() : ((ViewGroup.MarginLayoutParams) c4679q).width), canScrollHorizontally()), RecyclerView.AbstractC4678p.getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingTop() + getPaddingBottom() + ((ViewGroup.MarginLayoutParams) c4679q).topMargin + ((ViewGroup.MarginLayoutParams) c4679q).bottomMargin + i17, ((ViewGroup.MarginLayoutParams) c4679q).height, canScrollVertically()));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public void onInitializeAccessibilityEvent(@NonNull AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            accessibilityEvent.setFromIndex(getPosition(getChildAt(0)));
            accessibilityEvent.setToIndex(getPosition(getChildAt(getChildCount() - 1)));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public void onLayoutChildren(RecyclerView.C4685w c4685w, RecyclerView.C4659a0 c4659a0) {
        if (c4659a0.m22199b() <= 0) {
            removeAndRecycleAllViews(c4685w);
            this.f61756l = 0;
            return;
        }
        boolean zM50333J = m50333J();
        boolean z14 = this.f61754j == null;
        if (z14) {
            View viewM22313o = c4685w.m22313o(0);
            measureChildWithMargins(viewM22313o, 0, 0);
            C18890a c18890aMo50404b = this.f61753i.mo50404b(this, viewM22313o);
            if (zM50333J) {
                c18890aMo50404b = C18890a.m50370j(c18890aMo50404b);
            }
            this.f61754j = C18891b.m50390e(this, c18890aMo50404b);
        }
        int iM50367z = m50367z(this.f61754j);
        int iM50366x = m50366x(c4659a0, this.f61754j);
        int i14 = zM50333J ? iM50366x : iM50367z;
        this.f61749e = i14;
        if (zM50333J) {
            iM50366x = iM50367z;
        }
        this.f61750f = iM50366x;
        if (z14) {
            this.f61748d = iM50367z;
        } else {
            int i15 = this.f61748d;
            this.f61748d = i15 + m50339y(0, i15, i14, iM50366x);
        }
        this.f61756l = C28834a.m85883b(this.f61756l, 0, c4659a0.m22199b());
        m50356S();
        detachAndScrapAttachedViews(c4685w);
        m50340A(c4685w, c4659a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public void onLayoutCompleted(RecyclerView.C4659a0 c4659a0) {
        super.onLayoutCompleted(c4659a0);
        if (getChildCount() == 0) {
            this.f61756l = 0;
        } else {
            this.f61756l = getPosition(getChildAt(0));
        }
        m50357T();
    }

    /* renamed from: q */
    public final void m50359q(View view, int i14, float f14) {
        float fM50374d = this.f61755k.m50374d() / 2.0f;
        addView(view, i14);
        layoutDecoratedWithMargins(view, (int) (f14 - fM50374d), m50346G(), (int) (f14 + fM50374d), m50343D());
    }

    /* renamed from: r */
    public final int m50360r(int i14, int i15) {
        return m50333J() ? i14 - i15 : i14 + i15;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public boolean requestChildRectangleOnScreen(@NonNull RecyclerView recyclerView, @NonNull View view, @NonNull Rect rect, boolean z14, boolean z15) {
        C18891b c18891b = this.f61754j;
        if (c18891b == null) {
            return false;
        }
        int iM50347H = m50347H(c18891b.m50398f(), getPosition(view)) - this.f61748d;
        if (z15 || iM50347H == 0) {
            return false;
        }
        recyclerView.scrollBy(iM50347H, 0);
        return true;
    }

    /* renamed from: s */
    public final int m50361s(int i14, int i15) {
        return m50333J() ? i14 + i15 : i14 - i15;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public int scrollHorizontallyBy(int i14, RecyclerView.C4685w c4685w, RecyclerView.C4659a0 c4659a0) {
        if (canScrollHorizontally()) {
            return scrollBy(i14, c4685w, c4659a0);
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public void scrollToPosition(int i14) {
        C18891b c18891b = this.f61754j;
        if (c18891b == null) {
            return;
        }
        this.f61748d = m50347H(c18891b.m50398f(), i14);
        this.f61756l = C28834a.m85883b(i14, 0, Math.max(0, getItemCount() - 1));
        m50356S();
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4678p
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.C4659a0 c4659a0, int i14) {
        C18886a c18886a = new C18886a(recyclerView.getContext());
        c18886a.setTargetPosition(i14);
        startSmoothScroll(c18886a);
    }

    /* renamed from: t */
    public final void m50362t(RecyclerView.C4685w c4685w, RecyclerView.C4659a0 c4659a0, int i14) {
        int iM50365w = m50365w(i14);
        while (i14 < c4659a0.m22199b()) {
            C18887b c18887bM50351N = m50351N(c4685w, iM50365w, i14);
            if (m50348K(c18887bM50351N.f61759b, c18887bM50351N.f61760c)) {
                return;
            }
            iM50365w = m50360r(iM50365w, (int) this.f61755k.m50374d());
            if (!m50349L(c18887bM50351N.f61759b, c18887bM50351N.f61760c)) {
                m50359q(c18887bM50351N.f61758a, -1, c18887bM50351N.f61759b);
            }
            i14++;
        }
    }

    /* renamed from: u */
    public final void m50363u(RecyclerView.C4685w c4685w, int i14) {
        int iM50365w = m50365w(i14);
        while (i14 >= 0) {
            C18887b c18887bM50351N = m50351N(c4685w, iM50365w, i14);
            if (m50349L(c18887bM50351N.f61759b, c18887bM50351N.f61760c)) {
                return;
            }
            iM50365w = m50361s(iM50365w, (int) this.f61755k.m50374d());
            if (!m50348K(c18887bM50351N.f61759b, c18887bM50351N.f61760c)) {
                m50359q(c18887bM50351N.f61758a, 0, c18887bM50351N.f61759b);
            }
            i14--;
        }
    }

    /* renamed from: v */
    public final float m50364v(View view, float f14, C18889d c18889d) {
        C18890a.c cVar = c18889d.f61763a;
        float f15 = cVar.f61777b;
        C18890a.c cVar2 = c18889d.f61764b;
        float fM95829b = C32369a.m95829b(f15, cVar2.f61777b, cVar.f61776a, cVar2.f61776a, f14);
        if (c18889d.f61764b != this.f61755k.m50373c() && c18889d.f61763a != this.f61755k.m50378h()) {
            return fM95829b;
        }
        RecyclerView.C4679q c4679q = (RecyclerView.C4679q) view.getLayoutParams();
        float fM50374d = (((ViewGroup.MarginLayoutParams) c4679q).rightMargin + ((ViewGroup.MarginLayoutParams) c4679q).leftMargin) / this.f61755k.m50374d();
        C18890a.c cVar3 = c18889d.f61764b;
        return fM95829b + ((f14 - cVar3.f61776a) * ((1.0f - cVar3.f61778c) + fM50374d));
    }

    /* renamed from: w */
    public final int m50365w(int i14) {
        return m50360r(m50345F() - this.f61748d, (int) (this.f61755k.m50374d() * i14));
    }

    /* renamed from: x */
    public final int m50366x(RecyclerView.C4659a0 c4659a0, C18891b c18891b) {
        boolean zM50333J = m50333J();
        C18890a c18890aM50399g = zM50333J ? c18891b.m50399g() : c18891b.m50400h();
        C18890a.c cVarM50371a = zM50333J ? c18890aM50399g.m50371a() : c18890aM50399g.m50376f();
        float fM22199b = (((c4659a0.m22199b() - 1) * c18890aM50399g.m50374d()) + getPaddingEnd()) * (zM50333J ? -1.0f : 1.0f);
        float fM50345F = cVarM50371a.f61776a - m50345F();
        float fM50344E = m50344E() - cVarM50371a.f61776a;
        if (Math.abs(fM50345F) > Math.abs(fM22199b)) {
            return 0;
        }
        return (int) ((fM22199b - fM50345F) + fM50344E);
    }

    /* renamed from: z */
    public final int m50367z(C18891b c18891b) {
        boolean zM50333J = m50333J();
        C18890a c18890aM50400h = zM50333J ? c18891b.m50400h() : c18891b.m50399g();
        return (int) (((getPaddingStart() * (zM50333J ? 1 : -1)) + m50345F()) - m50361s((int) (zM50333J ? c18890aM50400h.m50376f() : c18890aM50400h.m50371a()).f61776a, (int) (c18890aM50400h.m50374d() / 2.0f)));
    }
}
