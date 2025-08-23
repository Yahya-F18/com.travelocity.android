package p365k;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import p228f3.InterfaceSubMenuC26307c;

/* compiled from: SubMenuWrapperICS.java */
/* renamed from: k.f */
/* loaded from: classes.dex */
public class SubMenuC38513f extends MenuC38511d implements SubMenu {

    /* renamed from: e */
    public final InterfaceSubMenuC26307c f148851e;

    public SubMenuC38513f(Context context, InterfaceSubMenuC26307c interfaceSubMenuC26307c) {
        super(context, interfaceSubMenuC26307c);
        this.f148851e = interfaceSubMenuC26307c;
    }

    @Override // android.view.SubMenu
    public void clearHeader() {
        this.f148851e.clearHeader();
    }

    @Override // android.view.SubMenu
    public MenuItem getItem() {
        return m115192c(this.f148851e.getItem());
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(int i14) {
        this.f148851e.setHeaderIcon(i14);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(int i14) {
        this.f148851e.setHeaderTitle(i14);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderView(View view) {
        this.f148851e.setHeaderView(view);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(int i14) {
        this.f148851e.setIcon(i14);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(Drawable drawable) {
        this.f148851e.setHeaderIcon(drawable);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(CharSequence charSequence) {
        this.f148851e.setHeaderTitle(charSequence);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(Drawable drawable) {
        this.f148851e.setIcon(drawable);
        return this;
    }
}
