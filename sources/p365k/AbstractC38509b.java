package p365k;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import androidx.appcompat.view.menu.MenuItemWrapperICS;
import androidx.collection.C1739a1;
import p228f3.InterfaceMenuItemC26306b;
import p228f3.InterfaceSubMenuC26307c;

/* compiled from: BaseMenuWrapper.java */
/* renamed from: k.b */
/* loaded from: classes.dex */
public abstract class AbstractC38509b {

    /* renamed from: a */
    public final Context f148846a;

    /* renamed from: b */
    public C1739a1<InterfaceMenuItemC26306b, MenuItem> f148847b;

    /* renamed from: c */
    public C1739a1<InterfaceSubMenuC26307c, SubMenu> f148848c;

    public AbstractC38509b(Context context) {
        this.f148846a = context;
    }

    /* renamed from: c */
    public final MenuItem m115192c(MenuItem menuItem) {
        if (!(menuItem instanceof InterfaceMenuItemC26306b)) {
            return menuItem;
        }
        InterfaceMenuItemC26306b interfaceMenuItemC26306b = (InterfaceMenuItemC26306b) menuItem;
        if (this.f148847b == null) {
            this.f148847b = new C1739a1<>();
        }
        MenuItem menuItem2 = this.f148847b.get(interfaceMenuItemC26306b);
        if (menuItem2 != null) {
            return menuItem2;
        }
        MenuItemWrapperICS menuItemWrapperICS = new MenuItemWrapperICS(this.f148846a, interfaceMenuItemC26306b);
        this.f148847b.put(interfaceMenuItemC26306b, menuItemWrapperICS);
        return menuItemWrapperICS;
    }

    /* renamed from: d */
    public final SubMenu m115193d(SubMenu subMenu) {
        if (!(subMenu instanceof InterfaceSubMenuC26307c)) {
            return subMenu;
        }
        InterfaceSubMenuC26307c interfaceSubMenuC26307c = (InterfaceSubMenuC26307c) subMenu;
        if (this.f148848c == null) {
            this.f148848c = new C1739a1<>();
        }
        SubMenu subMenu2 = this.f148848c.get(interfaceSubMenuC26307c);
        if (subMenu2 != null) {
            return subMenu2;
        }
        SubMenuC38513f subMenuC38513f = new SubMenuC38513f(this.f148846a, interfaceSubMenuC26307c);
        this.f148848c.put(interfaceSubMenuC26307c, subMenuC38513f);
        return subMenuC38513f;
    }

    /* renamed from: e */
    public final void m115194e() {
        C1739a1<InterfaceMenuItemC26306b, MenuItem> c1739a1 = this.f148847b;
        if (c1739a1 != null) {
            c1739a1.clear();
        }
        C1739a1<InterfaceSubMenuC26307c, SubMenu> c1739a12 = this.f148848c;
        if (c1739a12 != null) {
            c1739a12.clear();
        }
    }

    /* renamed from: f */
    public final void m115195f(int i14) {
        if (this.f148847b == null) {
            return;
        }
        int i15 = 0;
        while (i15 < this.f148847b.getSize()) {
            if (this.f148847b.keyAt(i15).getGroupId() == i14) {
                this.f148847b.removeAt(i15);
                i15--;
            }
            i15++;
        }
    }

    /* renamed from: g */
    public final void m115196g(int i14) {
        if (this.f148847b == null) {
            return;
        }
        for (int i15 = 0; i15 < this.f148847b.getSize(); i15++) {
            if (this.f148847b.keyAt(i15).getItemId() == i14) {
                this.f148847b.removeAt(i15);
                return;
            }
        }
    }
}
