package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import androidx.annotation.NonNull;
import androidx.appcompat.C1533R;
import androidx.appcompat.view.menu.InterfaceC1598i;
import p365k.AbstractC38510c;
import p423m3.C46089t;

/* compiled from: MenuPopupHelper.java */
/* renamed from: androidx.appcompat.view.menu.h */
/* loaded from: classes.dex */
public class C1597h {

    /* renamed from: a */
    public final Context f7826a;

    /* renamed from: b */
    public final C1594e f7827b;

    /* renamed from: c */
    public final boolean f7828c;

    /* renamed from: d */
    public final int f7829d;

    /* renamed from: e */
    public final int f7830e;

    /* renamed from: f */
    public View f7831f;

    /* renamed from: g */
    public int f7832g;

    /* renamed from: h */
    public boolean f7833h;

    /* renamed from: i */
    public InterfaceC1598i.a f7834i;

    /* renamed from: j */
    public AbstractC38510c f7835j;

    /* renamed from: k */
    public PopupWindow.OnDismissListener f7836k;

    /* renamed from: l */
    public final PopupWindow.OnDismissListener f7837l;

    /* compiled from: MenuPopupHelper.java */
    /* renamed from: androidx.appcompat.view.menu.h$a */
    public class a implements PopupWindow.OnDismissListener {
        public a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            C1597h.this.mo5315e();
        }
    }

    public C1597h(@NonNull Context context, @NonNull C1594e c1594e, @NonNull View view, boolean z14, int i14) {
        this(context, c1594e, view, z14, i14, 0);
    }

    @NonNull
    /* renamed from: a */
    public final AbstractC38510c m5311a() {
        Display defaultDisplay = ((WindowManager) this.f7826a.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        AbstractC38510c viewOnKeyListenerC1591b = Math.min(point.x, point.y) >= this.f7826a.getResources().getDimensionPixelSize(C1533R.dimen.abc_cascading_menus_min_smallest_width) ? new ViewOnKeyListenerC1591b(this.f7826a, this.f7831f, this.f7829d, this.f7830e, this.f7828c) : new ViewOnKeyListenerC1600k(this.f7826a, this.f7827b, this.f7831f, this.f7829d, this.f7830e, this.f7828c);
        viewOnKeyListenerC1591b.mo5203l(this.f7827b);
        viewOnKeyListenerC1591b.mo5209u(this.f7837l);
        viewOnKeyListenerC1591b.mo5205p(this.f7831f);
        viewOnKeyListenerC1591b.mo5184i(this.f7834i);
        viewOnKeyListenerC1591b.mo5206r(this.f7833h);
        viewOnKeyListenerC1591b.mo5207s(this.f7832g);
        return viewOnKeyListenerC1591b;
    }

    /* renamed from: b */
    public void m5312b() {
        if (m5314d()) {
            this.f7835j.dismiss();
        }
    }

    @NonNull
    /* renamed from: c */
    public AbstractC38510c m5313c() {
        if (this.f7835j == null) {
            this.f7835j = m5311a();
        }
        return this.f7835j;
    }

    /* renamed from: d */
    public boolean m5314d() {
        AbstractC38510c abstractC38510c = this.f7835j;
        return abstractC38510c != null && abstractC38510c.mo5200c();
    }

    /* renamed from: e */
    public void mo5315e() {
        this.f7835j = null;
        PopupWindow.OnDismissListener onDismissListener = this.f7836k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    /* renamed from: f */
    public void m5316f(@NonNull View view) {
        this.f7831f = view;
    }

    /* renamed from: g */
    public void m5317g(boolean z14) {
        this.f7833h = z14;
        AbstractC38510c abstractC38510c = this.f7835j;
        if (abstractC38510c != null) {
            abstractC38510c.mo5206r(z14);
        }
    }

    /* renamed from: h */
    public void m5318h(int i14) {
        this.f7832g = i14;
    }

    /* renamed from: i */
    public void m5319i(PopupWindow.OnDismissListener onDismissListener) {
        this.f7836k = onDismissListener;
    }

    /* renamed from: j */
    public void m5320j(InterfaceC1598i.a aVar) {
        this.f7834i = aVar;
        AbstractC38510c abstractC38510c = this.f7835j;
        if (abstractC38510c != null) {
            abstractC38510c.mo5184i(aVar);
        }
    }

    /* renamed from: k */
    public void m5321k() {
        if (!m5323m()) {
            throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
        }
    }

    /* renamed from: l */
    public final void m5322l(int i14, int i15, boolean z14, boolean z15) {
        AbstractC38510c abstractC38510cM5313c = m5313c();
        abstractC38510cM5313c.mo5210v(z15);
        if (z14) {
            if ((C46089t.m145446b(this.f7832g, this.f7831f.getLayoutDirection()) & 7) == 5) {
                i14 -= this.f7831f.getWidth();
            }
            abstractC38510cM5313c.mo5208t(i14);
            abstractC38510cM5313c.mo5211w(i15);
            int i16 = (int) ((this.f7826a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            abstractC38510cM5313c.m115201q(new Rect(i14 - i16, i15 - i16, i14 + i16, i15 + i16));
        }
        abstractC38510cM5313c.mo5199a();
    }

    /* renamed from: m */
    public boolean m5323m() {
        if (m5314d()) {
            return true;
        }
        if (this.f7831f == null) {
            return false;
        }
        m5322l(0, 0, false, false);
        return true;
    }

    /* renamed from: n */
    public boolean m5324n(int i14, int i15) {
        if (m5314d()) {
            return true;
        }
        if (this.f7831f == null) {
            return false;
        }
        m5322l(i14, i15, true, true);
        return true;
    }

    public C1597h(@NonNull Context context, @NonNull C1594e c1594e, @NonNull View view, boolean z14, int i14, int i15) {
        this.f7832g = 8388611;
        this.f7837l = new a();
        this.f7826a = context;
        this.f7827b = c1594e;
        this.f7831f = view;
        this.f7828c = z14;
        this.f7829d = i14;
        this.f7830e = i15;
    }
}
