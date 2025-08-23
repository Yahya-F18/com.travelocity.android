package androidx.appcompat.app;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AbstractC1559a;
import androidx.appcompat.app.AppCompatDelegateImpl;
import androidx.appcompat.view.menu.C1594e;
import androidx.appcompat.view.menu.InterfaceC1598i;
import androidx.appcompat.widget.C1697j0;
import androidx.appcompat.widget.InterfaceC1708q;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
import p397l3.C42826i;
import p423m3.C46023c1;

/* compiled from: ToolbarActionBar.java */
/* renamed from: androidx.appcompat.app.v */
/* loaded from: classes.dex */
public class C1580v extends AbstractC1559a {

    /* renamed from: a */
    public final InterfaceC1708q f7578a;

    /* renamed from: b */
    public final Window.Callback f7579b;

    /* renamed from: c */
    public final AppCompatDelegateImpl.InterfaceC1548g f7580c;

    /* renamed from: d */
    public boolean f7581d;

    /* renamed from: e */
    public boolean f7582e;

    /* renamed from: f */
    public boolean f7583f;

    /* renamed from: g */
    public ArrayList<AbstractC1559a.b> f7584g = new ArrayList<>();

    /* renamed from: h */
    public final Runnable f7585h = new a();

    /* renamed from: i */
    public final Toolbar.InterfaceC1676h f7586i;

    /* compiled from: ToolbarActionBar.java */
    /* renamed from: androidx.appcompat.app.v$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C1580v.this.m5098E();
        }
    }

    /* compiled from: ToolbarActionBar.java */
    /* renamed from: androidx.appcompat.app.v$b */
    public class b implements Toolbar.InterfaceC1676h {
        public b() {
        }

        @Override // androidx.appcompat.widget.Toolbar.InterfaceC1676h
        public boolean onMenuItemClick(MenuItem menuItem) {
            return C1580v.this.f7579b.onMenuItemSelected(0, menuItem);
        }
    }

    /* compiled from: ToolbarActionBar.java */
    /* renamed from: androidx.appcompat.app.v$c */
    public final class c implements InterfaceC1598i.a {

        /* renamed from: d */
        public boolean f7589d;

        public c() {
        }

        @Override // androidx.appcompat.view.menu.InterfaceC1598i.a
        /* renamed from: b */
        public void mo4981b(@NonNull C1594e c1594e, boolean z14) {
            if (this.f7589d) {
                return;
            }
            this.f7589d = true;
            C1580v.this.f7578a.mo5724n();
            C1580v.this.f7579b.onPanelClosed(108, c1594e);
            this.f7589d = false;
        }

        @Override // androidx.appcompat.view.menu.InterfaceC1598i.a
        /* renamed from: c */
        public boolean mo4982c(@NonNull C1594e c1594e) {
            C1580v.this.f7579b.onMenuOpened(108, c1594e);
            return true;
        }
    }

    /* compiled from: ToolbarActionBar.java */
    /* renamed from: androidx.appcompat.app.v$d */
    public final class d implements C1594e.a {
        public d() {
        }

        @Override // androidx.appcompat.view.menu.C1594e.a
        /* renamed from: a */
        public boolean mo4912a(@NonNull C1594e c1594e, @NonNull MenuItem menuItem) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.C1594e.a
        /* renamed from: b */
        public void mo4915b(@NonNull C1594e c1594e) {
            if (C1580v.this.f7578a.mo5714d()) {
                C1580v.this.f7579b.onPanelClosed(108, c1594e);
            } else if (C1580v.this.f7579b.onPreparePanel(0, null, c1594e)) {
                C1580v.this.f7579b.onMenuOpened(108, c1594e);
            }
        }
    }

    /* compiled from: ToolbarActionBar.java */
    /* renamed from: androidx.appcompat.app.v$e */
    public class e implements AppCompatDelegateImpl.InterfaceC1548g {
        public e() {
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.InterfaceC1548g
        /* renamed from: a */
        public boolean mo4980a(int i14) {
            if (i14 != 0) {
                return false;
            }
            C1580v c1580v = C1580v.this;
            if (c1580v.f7581d) {
                return false;
            }
            c1580v.f7578a.mo5717g();
            C1580v.this.f7581d = true;
            return false;
        }

        @Override // androidx.appcompat.app.AppCompatDelegateImpl.InterfaceC1548g
        public View onCreatePanelView(int i14) {
            if (i14 == 0) {
                return new View(C1580v.this.f7578a.getContext());
            }
            return null;
        }
    }

    public C1580v(@NonNull Toolbar toolbar, CharSequence charSequence, @NonNull Window.Callback callback) {
        b bVar = new b();
        this.f7586i = bVar;
        C42826i.m135060g(toolbar);
        C1697j0 c1697j0 = new C1697j0(toolbar, false);
        this.f7578a = c1697j0;
        this.f7579b = (Window.Callback) C42826i.m135060g(callback);
        c1697j0.setWindowCallback(callback);
        toolbar.setOnMenuItemClickListener(bVar);
        c1697j0.setWindowTitle(charSequence);
        this.f7580c = new e();
    }

    @Override // androidx.appcompat.app.AbstractC1559a
    /* renamed from: A */
    public void mo5002A(CharSequence charSequence) {
        this.f7578a.setWindowTitle(charSequence);
    }

    @Override // androidx.appcompat.app.AbstractC1559a
    /* renamed from: B */
    public void mo5003B() {
        this.f7578a.mo5725o(0);
    }

    /* renamed from: D */
    public final Menu m5097D() {
        if (!this.f7582e) {
            this.f7578a.mo5735y(new c(), new d());
            this.f7582e = true;
        }
        return this.f7578a.mo5728r();
    }

    /* renamed from: E */
    public void m5098E() {
        Menu menuM5097D = m5097D();
        C1594e c1594e = menuM5097D instanceof C1594e ? (C1594e) menuM5097D : null;
        if (c1594e != null) {
            c1594e.m5260e0();
        }
        try {
            menuM5097D.clear();
            if (!this.f7579b.onCreatePanelMenu(0, menuM5097D) || !this.f7579b.onPreparePanel(0, null, menuM5097D)) {
                menuM5097D.clear();
            }
            if (c1594e != null) {
                c1594e.m5258d0();
            }
        } catch (Throwable th4) {
            if (c1594e != null) {
                c1594e.m5258d0();
            }
            throw th4;
        }
    }

    /* renamed from: F */
    public void m5099F(int i14, int i15) {
        this.f7578a.mo5720j((i14 & i15) | ((~i15) & this.f7578a.mo5726p()));
    }

    @Override // androidx.appcompat.app.AbstractC1559a
    /* renamed from: f */
    public boolean mo5005f() {
        return this.f7578a.mo5715e();
    }

    @Override // androidx.appcompat.app.AbstractC1559a
    /* renamed from: g */
    public boolean mo5006g() {
        if (!this.f7578a.mo5719i()) {
            return false;
        }
        this.f7578a.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.AbstractC1559a
    /* renamed from: h */
    public void mo5007h(boolean z14) {
        if (z14 == this.f7583f) {
            return;
        }
        this.f7583f = z14;
        int size = this.f7584g.size();
        for (int i14 = 0; i14 < size; i14++) {
            this.f7584g.get(i14).onMenuVisibilityChanged(z14);
        }
    }

    @Override // androidx.appcompat.app.AbstractC1559a
    /* renamed from: i */
    public int mo5008i() {
        return this.f7578a.mo5726p();
    }

    @Override // androidx.appcompat.app.AbstractC1559a
    /* renamed from: j */
    public Context mo5009j() {
        return this.f7578a.getContext();
    }

    @Override // androidx.appcompat.app.AbstractC1559a
    /* renamed from: k */
    public void mo5010k() {
        this.f7578a.mo5725o(8);
    }

    @Override // androidx.appcompat.app.AbstractC1559a
    /* renamed from: l */
    public boolean mo5011l() {
        this.f7578a.mo5730t().removeCallbacks(this.f7585h);
        C46023c1.m145005f0(this.f7578a.mo5730t(), this.f7585h);
        return true;
    }

    @Override // androidx.appcompat.app.AbstractC1559a
    /* renamed from: m */
    public void mo5012m(Configuration configuration) {
        super.mo5012m(configuration);
    }

    @Override // androidx.appcompat.app.AbstractC1559a
    /* renamed from: n */
    public void mo5013n() {
        this.f7578a.mo5730t().removeCallbacks(this.f7585h);
    }

    @Override // androidx.appcompat.app.AbstractC1559a
    /* renamed from: o */
    public boolean mo5014o(int i14, KeyEvent keyEvent) {
        Menu menuM5097D = m5097D();
        if (menuM5097D == null) {
            return false;
        }
        menuM5097D.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuM5097D.performShortcut(i14, keyEvent, 0);
    }

    @Override // androidx.appcompat.app.AbstractC1559a
    /* renamed from: p */
    public boolean mo5015p(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            mo5016q();
        }
        return true;
    }

    @Override // androidx.appcompat.app.AbstractC1559a
    /* renamed from: q */
    public boolean mo5016q() {
        return this.f7578a.mo5713c();
    }

    @Override // androidx.appcompat.app.AbstractC1559a
    /* renamed from: r */
    public void mo5017r(Drawable drawable) {
        this.f7578a.mo5712b(drawable);
    }

    @Override // androidx.appcompat.app.AbstractC1559a
    /* renamed from: t */
    public void mo5019t(boolean z14) {
        m5099F(z14 ? 4 : 0, 4);
    }

    @Override // androidx.appcompat.app.AbstractC1559a
    /* renamed from: u */
    public void mo5020u(boolean z14) {
        m5099F(z14 ? 2 : 0, 2);
    }

    @Override // androidx.appcompat.app.AbstractC1559a
    /* renamed from: v */
    public void mo5021v(boolean z14) {
        m5099F(z14 ? 8 : 0, 8);
    }

    @Override // androidx.appcompat.app.AbstractC1559a
    /* renamed from: w */
    public void mo5022w(float f14) {
        C46023c1.m145037v0(this.f7578a.mo5730t(), f14);
    }

    @Override // androidx.appcompat.app.AbstractC1559a
    /* renamed from: x */
    public void mo5023x(int i14) {
        this.f7578a.mo5734x(i14);
    }

    @Override // androidx.appcompat.app.AbstractC1559a
    /* renamed from: z */
    public void mo5025z(CharSequence charSequence) {
        this.f7578a.setTitle(charSequence);
    }

    @Override // androidx.appcompat.app.AbstractC1559a
    /* renamed from: s */
    public void mo5018s(boolean z14) {
    }

    @Override // androidx.appcompat.app.AbstractC1559a
    /* renamed from: y */
    public void mo5024y(boolean z14) {
    }
}
