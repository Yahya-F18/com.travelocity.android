package com.google.android.material.badge;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.expedia.flights.shared.FlightsConstants;
import com.google.android.material.C18818R;
import com.google.android.material.badge.BadgeState;
import com.google.android.material.internal.C18973k;
import com.google.android.material.internal.C18975m;
import com.google.android.material.shape.C19006a;
import com.google.android.material.shape.MaterialShapeDrawable;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;
import p423m3.C46023c1;
import vl3.C78029d;

/* loaded from: classes10.dex */
public class BadgeDrawable extends Drawable implements C18973k.b {

    /* renamed from: q */
    public static final int f61421q = C18818R.style.Widget_MaterialComponents_Badge;

    /* renamed from: r */
    public static final int f61422r = C18818R.attr.badgeStyle;

    /* renamed from: d */
    @NonNull
    public final WeakReference<Context> f61423d;

    /* renamed from: e */
    @NonNull
    public final MaterialShapeDrawable f61424e;

    /* renamed from: f */
    @NonNull
    public final C18973k f61425f;

    /* renamed from: g */
    @NonNull
    public final Rect f61426g;

    /* renamed from: h */
    @NonNull
    public final BadgeState f61427h;

    /* renamed from: i */
    public float f61428i;

    /* renamed from: j */
    public float f61429j;

    /* renamed from: k */
    public int f61430k;

    /* renamed from: l */
    public float f61431l;

    /* renamed from: m */
    public float f61432m;

    /* renamed from: n */
    public float f61433n;

    /* renamed from: o */
    public WeakReference<View> f61434o;

    /* renamed from: p */
    public WeakReference<FrameLayout> f61435p;

    /* renamed from: com.google.android.material.badge.BadgeDrawable$a */
    public class RunnableC18845a implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ View f61436d;

        /* renamed from: e */
        public final /* synthetic */ FrameLayout f61437e;

        public RunnableC18845a(View view, FrameLayout frameLayout) {
            this.f61436d = view;
            this.f61437e = frameLayout;
        }

        @Override // java.lang.Runnable
        public void run() {
            BadgeDrawable.this.m49917z(this.f61436d, this.f61437e);
        }
    }

    public BadgeDrawable(@NonNull Context context, int i14, int i15, int i16, BadgeState.State state) {
        this.f61423d = new WeakReference<>(context);
        C18975m.m51102c(context);
        this.f61426g = new Rect();
        C18973k c18973k = new C18973k(this);
        this.f61425f = c18973k;
        c18973k.m51094e().setTextAlign(Paint.Align.CENTER);
        BadgeState badgeState = new BadgeState(context, i14, i15, i16, state);
        this.f61427h = badgeState;
        this.f61424e = new MaterialShapeDrawable(C19006a.m51322b(context, badgeState.m49941w() ? badgeState.m49929k() : badgeState.m49926h(), badgeState.m49941w() ? badgeState.m49928j() : badgeState.m49925g()).m51365m());
        m49915w();
    }

    @NonNull
    /* renamed from: c */
    public static BadgeDrawable m49890c(@NonNull Context context) {
        return new BadgeDrawable(context, 0, f61422r, f61421q, null);
    }

    /* renamed from: y */
    public static void m49891y(View view) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
    }

    /* renamed from: A */
    public final void m49892A() {
        Context context = this.f61423d.get();
        WeakReference<View> weakReference = this.f61434o;
        View view = weakReference != null ? weakReference.get() : null;
        if (context == null || view == null) {
            return;
        }
        Rect rect = new Rect();
        rect.set(this.f61426g);
        Rect rect2 = new Rect();
        view.getDrawingRect(rect2);
        WeakReference<FrameLayout> weakReference2 = this.f61435p;
        FrameLayout frameLayout = weakReference2 != null ? weakReference2.get() : null;
        if (frameLayout != null || C18847a.f61474a) {
            if (frameLayout == null) {
                frameLayout = (ViewGroup) view.getParent();
            }
            frameLayout.offsetDescendantRectToMyCoords(view, rect2);
        }
        m49895b(rect2, view);
        C18847a.m49995d(this.f61426g, this.f61428i, this.f61429j, this.f61432m, this.f61433n);
        float f14 = this.f61431l;
        if (f14 != -1.0f) {
            this.f61424e.m51282Y(f14);
        }
        if (rect.equals(this.f61426g)) {
            return;
        }
        this.f61424e.setBounds(this.f61426g);
    }

    /* renamed from: B */
    public final void m49893B() {
        this.f61430k = ((int) Math.pow(10.0d, m49901i() - 1.0d)) - 1;
    }

    @Override // com.google.android.material.internal.C18973k.b
    /* renamed from: a */
    public void mo49894a() {
        invalidateSelf();
    }

    /* renamed from: b */
    public final void m49895b(@NonNull Rect rect, @NonNull View view) {
        float f14 = !m49905m() ? this.f61427h.f61441c : this.f61427h.f61442d;
        this.f61431l = f14;
        if (f14 != -1.0f) {
            this.f61433n = f14;
            this.f61432m = f14;
        } else {
            this.f61433n = Math.round((!m49905m() ? this.f61427h.f61444f : this.f61427h.f61446h) / 2.0f);
            this.f61432m = Math.round((!m49905m() ? this.f61427h.f61443e : this.f61427h.f61445g) / 2.0f);
        }
        if (m49902j() > 9) {
            this.f61432m = Math.max(this.f61432m, (this.f61425f.m51095f(m49897e()) / 2.0f) + this.f61427h.f61447i);
        }
        int iM49904l = m49904l();
        int iM49924f = this.f61427h.m49924f();
        if (iM49924f == 8388691 || iM49924f == 8388693) {
            this.f61429j = rect.bottom - iM49904l;
        } else {
            this.f61429j = rect.top + iM49904l;
        }
        int iM49903k = m49903k();
        int iM49924f2 = this.f61427h.m49924f();
        if (iM49924f2 == 8388659 || iM49924f2 == 8388691) {
            this.f61428i = C46023c1.m145044z(view) == 0 ? (rect.left - this.f61432m) + iM49903k : (rect.right + this.f61432m) - iM49903k;
        } else {
            this.f61428i = C46023c1.m145044z(view) == 0 ? (rect.right + this.f61432m) - iM49903k : (rect.left - this.f61432m) + iM49903k;
        }
    }

    /* renamed from: d */
    public final void m49896d(Canvas canvas) {
        Rect rect = new Rect();
        String strM49897e = m49897e();
        this.f61425f.m51094e().getTextBounds(strM49897e, 0, strM49897e.length(), rect);
        canvas.drawText(strM49897e, this.f61428i, this.f61429j + (rect.height() / 2), this.f61425f.m51094e());
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        if (getBounds().isEmpty() || getAlpha() == 0 || !isVisible()) {
            return;
        }
        this.f61424e.draw(canvas);
        if (m49905m()) {
            m49896d(canvas);
        }
    }

    @NonNull
    /* renamed from: e */
    public final String m49897e() {
        if (m49902j() <= this.f61430k) {
            return NumberFormat.getInstance(this.f61427h.m49937s()).format(m49902j());
        }
        Context context = this.f61423d.get();
        return context == null ? "" : String.format(this.f61427h.m49937s(), context.getString(C18818R.string.mtrl_exceed_max_badge_number_suffix), Integer.valueOf(this.f61430k), FlightsConstants.PLUS_OPERATOR);
    }

    /* renamed from: f */
    public CharSequence m49898f() {
        Context context;
        if (!isVisible()) {
            return null;
        }
        if (!m49905m()) {
            return this.f61427h.m49931m();
        }
        if (this.f61427h.m49932n() == 0 || (context = this.f61423d.get()) == null) {
            return null;
        }
        return m49902j() <= this.f61430k ? context.getResources().getQuantityString(this.f61427h.m49932n(), m49902j(), Integer.valueOf(m49902j())) : context.getString(this.f61427h.m49930l(), Integer.valueOf(this.f61430k));
    }

    /* renamed from: g */
    public FrameLayout m49899g() {
        WeakReference<FrameLayout> weakReference = this.f61435p;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f61427h.m49922d();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f61426g.height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f61426g.width();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    /* renamed from: h */
    public int m49900h() {
        return this.f61427h.m49934p();
    }

    /* renamed from: i */
    public int m49901i() {
        return this.f61427h.m49935q();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return false;
    }

    /* renamed from: j */
    public int m49902j() {
        if (m49905m()) {
            return this.f61427h.m49936r();
        }
        return 0;
    }

    /* renamed from: k */
    public final int m49903k() {
        int iM49933o = m49905m() ? this.f61427h.m49933o() : this.f61427h.m49934p();
        if (this.f61427h.f61450l == 1) {
            iM49933o += m49905m() ? this.f61427h.f61449k : this.f61427h.f61448j;
        }
        return iM49933o + this.f61427h.m49920b();
    }

    /* renamed from: l */
    public final int m49904l() {
        int iM49939u = m49905m() ? this.f61427h.m49939u() : this.f61427h.m49940v();
        if (this.f61427h.f61450l == 0) {
            iM49939u -= Math.round(this.f61433n);
        }
        return iM49939u + this.f61427h.m49921c();
    }

    /* renamed from: m */
    public boolean m49905m() {
        return this.f61427h.m49941w();
    }

    /* renamed from: n */
    public final void m49906n() {
        this.f61425f.m51094e().setAlpha(getAlpha());
        invalidateSelf();
    }

    /* renamed from: o */
    public final void m49907o() {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(this.f61427h.m49923e());
        if (this.f61424e.m51315x() != colorStateListValueOf) {
            this.f61424e.m51285b0(colorStateListValueOf);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable, com.google.android.material.internal.C18973k.b
    public boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    /* renamed from: p */
    public final void m49908p() {
        WeakReference<View> weakReference = this.f61434o;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        View view = this.f61434o.get();
        WeakReference<FrameLayout> weakReference2 = this.f61435p;
        m49917z(view, weakReference2 != null ? weakReference2.get() : null);
    }

    /* renamed from: q */
    public final void m49909q() {
        Context context = this.f61423d.get();
        if (context == null) {
            return;
        }
        this.f61424e.setShapeAppearanceModel(C19006a.m51322b(context, this.f61427h.m49941w() ? this.f61427h.m49929k() : this.f61427h.m49926h(), this.f61427h.m49941w() ? this.f61427h.m49928j() : this.f61427h.m49925g()).m51365m());
        invalidateSelf();
    }

    /* renamed from: r */
    public final void m49910r() {
        C78029d c78029d;
        Context context = this.f61423d.get();
        if (context == null || this.f61425f.m51093d() == (c78029d = new C78029d(context, this.f61427h.m49938t()))) {
            return;
        }
        this.f61425f.m51097h(c78029d, context);
        m49911s();
        m49892A();
        invalidateSelf();
    }

    /* renamed from: s */
    public final void m49911s() {
        this.f61425f.m51094e().setColor(this.f61427h.m49927i());
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i14) {
        this.f61427h.m49943z(i14);
        m49906n();
    }

    /* renamed from: t */
    public final void m49912t() {
        m49893B();
        this.f61425f.m51098i(true);
        m49892A();
        invalidateSelf();
    }

    /* renamed from: u */
    public final void m49913u() {
        this.f61425f.m51098i(true);
        m49909q();
        m49892A();
        invalidateSelf();
    }

    /* renamed from: v */
    public final void m49914v() {
        boolean zM49942x = this.f61427h.m49942x();
        setVisible(zM49942x, false);
        if (!C18847a.f61474a || m49899g() == null || zM49942x) {
            return;
        }
        ((ViewGroup) m49899g().getParent()).invalidate();
    }

    /* renamed from: w */
    public final void m49915w() {
        m49909q();
        m49910r();
        m49912t();
        m49913u();
        m49906n();
        m49907o();
        m49911s();
        m49908p();
        m49892A();
        m49914v();
    }

    /* renamed from: x */
    public final void m49916x(View view) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup == null || viewGroup.getId() != C18818R.id.mtrl_anchor_parent) {
            WeakReference<FrameLayout> weakReference = this.f61435p;
            if (weakReference == null || weakReference.get() != viewGroup) {
                m49891y(view);
                FrameLayout frameLayout = new FrameLayout(view.getContext());
                frameLayout.setId(C18818R.id.mtrl_anchor_parent);
                frameLayout.setClipChildren(false);
                frameLayout.setClipToPadding(false);
                frameLayout.setLayoutParams(view.getLayoutParams());
                frameLayout.setMinimumWidth(view.getWidth());
                frameLayout.setMinimumHeight(view.getHeight());
                int iIndexOfChild = viewGroup.indexOfChild(view);
                viewGroup.removeViewAt(iIndexOfChild);
                view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                frameLayout.addView(view);
                viewGroup.addView(frameLayout, iIndexOfChild);
                this.f61435p = new WeakReference<>(frameLayout);
                frameLayout.post(new RunnableC18845a(view, frameLayout));
            }
        }
    }

    /* renamed from: z */
    public void m49917z(@NonNull View view, FrameLayout frameLayout) {
        this.f61434o = new WeakReference<>(view);
        boolean z14 = C18847a.f61474a;
        if (z14 && frameLayout == null) {
            m49916x(view);
        } else {
            this.f61435p = new WeakReference<>(frameLayout);
        }
        if (!z14) {
            m49891y(view);
        }
        m49892A();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
