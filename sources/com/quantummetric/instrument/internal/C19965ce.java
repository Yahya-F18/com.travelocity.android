package com.quantummetric.instrument.internal;

import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.NinePatchDrawable;
import android.graphics.drawable.StateListDrawable;
import android.graphics.drawable.VectorDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import android.widget.AbsListView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.quantummetric.instrument.internal.C19908ad;
import java.lang.ref.WeakReference;

/* renamed from: com.quantummetric.instrument.internal.ce */
/* loaded from: classes11.dex */
public class C19965ce extends AbstractC19923as {

    /* renamed from: E */
    public WeakReference<View> f67128E;

    public C19965ce() {
    }

    /* renamed from: a */
    public static C19965ce m56601a(C19963cc c19963cc) {
        if (c19963cc == null || c19963cc.f67122E.get() == null) {
            return null;
        }
        View view = c19963cc.f67122E.get();
        C19965ce c19926av = c19963cc.f66804g ? new C19926av(view) : view instanceof TextView ? new C19946bn(view) : view instanceof ImageView ? new C19936bd(view) : C19941bi.m56493a(view) ? new C19941bi(view) : C20029j.m57338c(view) ? new C19944bl(view) : C19934bb.m56473a(view) ? new C19934bb(view) : view instanceof WebView ? new C19968ch(view) : view instanceof ProgressBar ? new C19938bf(view) : (view == null || !(C20029j.m57360p(view) || view.getClass().getName().contains("internal.widget.AlertDialogLayout"))) ? C20029j.m57356l(view) ? new C19940bh(view) : C20029j.m57355k(view) ? new C19939bg(view) : C20029j.m57357m(view) ? new C19930az(view) : C20029j.m57361q(view) ? new C19935bc(view) : new C19965ce(view) : new C19925au(view);
        c19926av.f66776e = c19963cc;
        c19926av.mo56335j();
        c19926av.mo56338m();
        c19926av.f66775d = c19963cc.f66811n;
        if (c19926av instanceof C19946bn) {
            C19946bn c19946bn = (C19946bn) c19926av;
            C19962cb c19962cb = (C19962cb) c19963cc;
            c19946bn.f66979A = c19962cb.f67115w;
            c19946bn.f66980B = c19962cb.f67116x;
            c19946bn.f66981C = c19962cb.f67117y;
        }
        return c19926av;
    }

    /* renamed from: b */
    private void m56604b(View view) {
        int i14;
        int i15;
        int i16;
        int i17;
        Drawable background = view.getBackground();
        if (background instanceof InsetDrawable) {
            Rect rectM57224b = C20020ed.m57224b(background);
            if (!C20020ed.m57211a(rectM57224b) || (i14 = this.f66780i) < (i15 = rectM57224b.left) || (i16 = this.f66779h) < (i17 = rectM57224b.top)) {
                return;
            }
            this.f66779h = i16 - i17;
            this.f66780i = i14 - i15;
        }
    }

    @Override // com.quantummetric.instrument.internal.AbstractC19923as
    /* renamed from: j */
    public void mo56335j() {
        Drawable background;
        int childDrawingOrder;
        int i14;
        mo56336k();
        View view = this.f67128E.get();
        if (view != null) {
            background = view.getBackground();
            C19908ad.a aVarM56188a = C19985cy.m56806a().m56840z().m56188a(view);
            if (aVarM56188a != null) {
                background = aVarM56188a.m56191b(view);
            }
            if (C20029j.m57330a(this.f66778g)) {
                background = new C19918an(view);
            }
        } else {
            background = null;
        }
        if (view != null && background != null) {
            boolean zMo56476a = mo56476a(background);
            this.f66795x = zMo56476a;
            boolean z14 = zMo56476a && C20020ed.m57212a(background);
            if (this.f66795x) {
                AbstractC19924at abstractC19924at = this.f66776e;
                if (abstractC19924at instanceof C19963cc) {
                    ((C19963cc) abstractC19924at).f67123F = new WeakReference<>(background);
                }
            } else {
                this.f66783l = C20020ed.m57188a(view, this.f66794w, this);
            }
            if (z14) {
                this.f66796y = true;
                Drawable drawable = ((LayerDrawable) background).getDrawable(0);
                if (drawable != null) {
                    this.f66783l = C20020ed.m57187a(drawable, this.f66794w, this);
                }
            }
        }
        if (this.f66789r && view != null && (i14 = C19994df.f67406n) != 0 && view.getTag(i14) != null) {
            this.f66783l = C19994df.f67407o;
        }
        View view2 = this.f67128E.get();
        if (view2 != null) {
            this.f66785n = view2.getAlpha();
            this.f66786o = view2.getRotation();
            this.f66772a = view2.getVisibility() != 0;
            if (C19994df.f67410r) {
                this.f66784m = (int) (view2.getZ() > 0.0f ? view2.getZ() : view2.getElevation());
            }
            if (C19994df.f67416x && (view2.getParent() instanceof ViewGroup) && (childDrawingOrder = ((ViewGroup) view2.getParent()).getChildDrawingOrder(this.f66773b)) >= 0 && childDrawingOrder != this.f66773b) {
                this.f66784m = childDrawingOrder;
            }
            this.f66792u = m56603a(view2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.quantummetric.instrument.internal.AbstractC19923as
    /* renamed from: k */
    public final void mo56336k() {
        View view = this.f67128E.get();
        if (view != null) {
            ViewParent parent = view.getParent();
            if (this.f66789r) {
                view.getLocationOnScreen(new int[]{0, 0});
                this.f66780i = C20020ed.m57222b(r4[0]);
                this.f66779h = C20020ed.m57222b(r4[1]);
                AbstractC19924at abstractC19924at = this.f66776e;
                abstractC19924at.f66808k = r4[0];
                abstractC19924at.f66809l = r4[1];
            } else if ((parent instanceof View) && C20029j.m57328a((View) parent)) {
                try {
                    if (C19915ak.m56211a() != null) {
                        m56602a(view, parent);
                    }
                    RecyclerView.AbstractC4678p layoutManager = ((RecyclerView) parent).getLayoutManager();
                    if (layoutManager != null) {
                        ((C19963cc) this.f66776e).f67124G = layoutManager.getPosition(view);
                    }
                } catch (Throwable unused) {
                }
            } else if (parent instanceof AbsListView) {
                m56602a(view, parent);
            } else {
                this.f66779h = C20020ed.m57222b(view.getY());
                this.f66780i = C20020ed.m57222b(view.getX());
            }
            this.f66781j = C20020ed.m57222b(view.getWidth());
            this.f66782k = C20020ed.m57222b(view.getHeight());
            this.f66787p = view.getScaleX();
            this.f66788q = view.getScaleY();
            AbstractC19924at abstractC19924at2 = this.f66776e;
            if (abstractC19924at2 != null && !abstractC19924at2.f66803f && this.f66781j != 0 && this.f66782k != 0) {
                abstractC19924at2.f66803f = true;
            }
            if (parent instanceof View) {
                View view2 = (View) parent;
                if (!C19934bb.m56473a(view2) || this.f66781j <= 0 || this.f66782k <= 0) {
                    return;
                }
                m56604b(view2);
            }
        }
    }

    public C19965ce(View view) {
        WeakReference<View> weakReference = new WeakReference<>(view);
        this.f67128E = weakReference;
        this.f66773b = -1;
        View view2 = weakReference.get();
        if (view2 != null && view2.getParent() != null && view2.getParent().getParent() != null) {
            this.f66773b = ((ViewGroup) view2.getParent()).indexOfChild(view2);
        }
        this.f66777f = view.hashCode();
        this.f66778g = view.getClass().getSimpleName();
        if (view instanceof ViewGroup) {
            m56322a(true);
        }
        ViewParent parent = view.getParent();
        this.f66789r = (parent == null || parent.getParent() != null || (parent instanceof View)) ? false : true;
    }

    /* renamed from: a */
    private void m56602a(View view, ViewParent viewParent) {
        if (((C19958bz) C19915ak.m56211a().get(Integer.valueOf(viewParent.hashCode()))) != null) {
            this.f66780i = C20020ed.m57222b(view.getLeft() + r4.f67076t);
            this.f66779h = C20020ed.m57222b(view.getTop() + r4.f67077u);
        }
    }

    /* renamed from: b */
    public static boolean m56605b(Drawable drawable) {
        Drawable drawableM57191a;
        while (true) {
            if (drawable instanceof StateListDrawable) {
                drawable = drawable.getCurrent();
            } else {
                if (!(drawable instanceof LayerDrawable) || (drawableM57191a = C20020ed.m57191a((LayerDrawable) drawable)) == null) {
                    break;
                }
                drawable = drawableM57191a;
            }
        }
        return (drawable instanceof BitmapDrawable) || (drawable instanceof NinePatchDrawable) || (drawable instanceof VectorDrawable) || (drawable instanceof C19919ao);
    }

    /* renamed from: a */
    public void mo56489a(C19981cu c19981cu) {
        AbstractC19924at abstractC19924at = this.f66776e;
        if (abstractC19924at instanceof C19963cc) {
            C19963cc c19963cc = (C19963cc) abstractC19924at;
            Drawable drawable = c19963cc.f67123F.get();
            if (!this.f66795x || drawable == null) {
                return;
            }
            c19981cu.m56726a(c19963cc, drawable, this.f66775d, new InterfaceC19990db<String>() { // from class: com.quantummetric.instrument.internal.ce.1
                @Override // com.quantummetric.instrument.internal.InterfaceC19990db
                /* renamed from: a */
                public final /* bridge */ /* synthetic */ void mo56149a(String str) {
                    C19965ce.this.mo56321a(str);
                }
            });
        }
    }

    @Override // com.quantummetric.instrument.internal.AbstractC19923as
    /* renamed from: a */
    public void mo56320a(C20001dm c20001dm) {
        if (!this.f66795x || this.f67128E.get() == null) {
            return;
        }
        m56328d(c20001dm);
    }

    @Override // com.quantummetric.instrument.internal.AbstractC19923as
    /* renamed from: a */
    public final void mo56321a(String str) {
        this.f66775d = str;
        AbstractC19924at abstractC19924at = this.f66776e;
        abstractC19924at.f66811n = str;
        C19963cc c19963cc = (C19963cc) abstractC19924at;
        Drawable drawable = c19963cc.f67123F.get();
        if (C20020ed.m57232b(str) && this.f66781j == 0 && this.f66782k == 0 && !C19919ao.m56309a(drawable)) {
            c19963cc.f67123F = new WeakReference<>(null);
        }
    }

    /* renamed from: a */
    public boolean mo56476a(Drawable drawable) {
        return m56605b(drawable);
    }

    /* renamed from: a */
    private boolean m56603a(View view) {
        if (view.getParent() instanceof View) {
            z = view.isClickable() || (view instanceof Button) || !C20020ed.m57232b(C19966cf.m56624b(this.f66777f)) || (this instanceof C19944bl) || C19941bi.m56494b((View) view.getParent());
            if (!z && C19994df.f67400h) {
                boolean z14 = C20029j.f67879b;
            }
        }
        return z;
    }
}
