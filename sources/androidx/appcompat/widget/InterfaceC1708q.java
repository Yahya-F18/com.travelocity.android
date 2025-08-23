package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.view.menu.C1594e;
import androidx.appcompat.view.menu.InterfaceC1598i;
import p423m3.C46063m1;

/* compiled from: DecorToolbar.java */
/* renamed from: androidx.appcompat.widget.q */
/* loaded from: classes.dex */
public interface InterfaceC1708q {
    /* renamed from: a */
    boolean mo5711a();

    /* renamed from: b */
    void mo5712b(Drawable drawable);

    /* renamed from: c */
    boolean mo5713c();

    void collapseActionView();

    /* renamed from: d */
    boolean mo5714d();

    /* renamed from: e */
    boolean mo5715e();

    /* renamed from: f */
    void mo5716f(Menu menu, InterfaceC1598i.a aVar);

    /* renamed from: g */
    void mo5717g();

    Context getContext();

    CharSequence getTitle();

    /* renamed from: h */
    boolean mo5718h();

    /* renamed from: i */
    boolean mo5719i();

    /* renamed from: j */
    void mo5720j(int i14);

    /* renamed from: k */
    int mo5721k();

    /* renamed from: l */
    void mo5722l();

    /* renamed from: m */
    void mo5723m(boolean z14);

    /* renamed from: n */
    void mo5724n();

    /* renamed from: o */
    void mo5725o(int i14);

    /* renamed from: p */
    int mo5726p();

    /* renamed from: q */
    void mo5727q();

    /* renamed from: r */
    Menu mo5728r();

    /* renamed from: s */
    C46063m1 mo5729s(int i14, long j14);

    void setIcon(int i14);

    void setIcon(Drawable drawable);

    void setTitle(CharSequence charSequence);

    void setWindowCallback(Window.Callback callback);

    void setWindowTitle(CharSequence charSequence);

    /* renamed from: t */
    ViewGroup mo5730t();

    /* renamed from: u */
    void mo5731u(boolean z14);

    /* renamed from: v */
    void mo5732v(ScrollingTabContainerView scrollingTabContainerView);

    /* renamed from: w */
    void mo5733w(int i14);

    /* renamed from: x */
    void mo5734x(int i14);

    /* renamed from: y */
    void mo5735y(InterfaceC1598i.a aVar, C1594e.a aVar2);
}
