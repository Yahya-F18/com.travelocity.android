package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.C1594e;

/* compiled from: SubMenuBuilder.java */
/* renamed from: androidx.appcompat.view.menu.l */
/* loaded from: classes.dex */
public class SubMenuC1601l extends C1594e implements SubMenu {

    /* renamed from: B */
    public C1594e f7862B;

    /* renamed from: C */
    public C1596g f7863C;

    public SubMenuC1601l(Context context, C1594e c1594e, C1596g c1596g) {
        super(context);
        this.f7862B = c1594e;
        this.f7863C = c1596g;
    }

    @Override // androidx.appcompat.view.menu.C1594e
    /* renamed from: D */
    public C1594e mo5228D() {
        return this.f7862B.mo5228D();
    }

    @Override // androidx.appcompat.view.menu.C1594e
    /* renamed from: G */
    public boolean mo5231G() {
        return this.f7862B.mo5231G();
    }

    @Override // androidx.appcompat.view.menu.C1594e
    /* renamed from: H */
    public boolean mo5232H() {
        return this.f7862B.mo5232H();
    }

    @Override // androidx.appcompat.view.menu.C1594e
    /* renamed from: I */
    public boolean mo5233I() {
        return this.f7862B.mo5233I();
    }

    @Override // androidx.appcompat.view.menu.C1594e
    /* renamed from: S */
    public void mo5243S(C1594e.a aVar) {
        this.f7862B.mo5243S(aVar);
    }

    @Override // androidx.appcompat.view.menu.C1594e
    /* renamed from: f */
    public boolean mo5261f(C1596g c1596g) {
        return this.f7862B.mo5261f(c1596g);
    }

    /* renamed from: f0 */
    public Menu m5326f0() {
        return this.f7862B;
    }

    @Override // android.view.SubMenu
    public MenuItem getItem() {
        return this.f7863C;
    }

    @Override // androidx.appcompat.view.menu.C1594e
    /* renamed from: h */
    public boolean mo5263h(@NonNull C1594e c1594e, @NonNull MenuItem menuItem) {
        return super.mo5263h(c1594e, menuItem) || this.f7862B.mo5263h(c1594e, menuItem);
    }

    @Override // androidx.appcompat.view.menu.C1594e
    /* renamed from: k */
    public boolean mo5266k(C1596g c1596g) {
        return this.f7862B.mo5266k(c1596g);
    }

    @Override // androidx.appcompat.view.menu.C1594e, android.view.Menu
    public void setGroupDividerEnabled(boolean z14) {
        this.f7862B.setGroupDividerEnabled(z14);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(Drawable drawable) {
        return (SubMenu) super.m5247W(drawable);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(CharSequence charSequence) {
        return (SubMenu) super.m5250Z(charSequence);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderView(View view) {
        return (SubMenu) super.m5252a0(view);
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(Drawable drawable) {
        this.f7863C.setIcon(drawable);
        return this;
    }

    @Override // androidx.appcompat.view.menu.C1594e, android.view.Menu
    public void setQwertyMode(boolean z14) {
        this.f7862B.setQwertyMode(z14);
    }

    @Override // androidx.appcompat.view.menu.C1594e
    /* renamed from: t */
    public String mo5274t() {
        C1596g c1596g = this.f7863C;
        int itemId = c1596g != null ? c1596g.getItemId() : 0;
        if (itemId == 0) {
            return null;
        }
        return super.mo5274t() + ":" + itemId;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(int i14) {
        return (SubMenu) super.m5246V(i14);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(int i14) {
        return (SubMenu) super.m5249Y(i14);
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(int i14) {
        this.f7863C.setIcon(i14);
        return this;
    }
}
