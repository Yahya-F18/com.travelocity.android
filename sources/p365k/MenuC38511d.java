package p365k;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import p228f3.InterfaceMenuC26305a;

/* compiled from: MenuWrapperICS.java */
/* renamed from: k.d */
/* loaded from: classes.dex */
public class MenuC38511d extends AbstractC38509b implements Menu {

    /* renamed from: d */
    public final InterfaceMenuC26305a f148850d;

    public MenuC38511d(Context context, InterfaceMenuC26305a interfaceMenuC26305a) {
        super(context);
        if (interfaceMenuC26305a == null) {
            throw new IllegalArgumentException("Wrapped Object can not be null.");
        }
        this.f148850d = interfaceMenuC26305a;
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return m115192c(this.f148850d.add(charSequence));
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i14, int i15, int i16, ComponentName componentName, Intent[] intentArr, Intent intent, int i17, MenuItem[] menuItemArr) {
        MenuItem[] menuItemArr2 = menuItemArr != null ? new MenuItem[menuItemArr.length] : null;
        int iAddIntentOptions = this.f148850d.addIntentOptions(i14, i15, i16, componentName, intentArr, intent, i17, menuItemArr2);
        if (menuItemArr2 != null) {
            int length = menuItemArr2.length;
            for (int i18 = 0; i18 < length; i18++) {
                menuItemArr[i18] = m115192c(menuItemArr2[i18]);
            }
        }
        return iAddIntentOptions;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return m115193d(this.f148850d.addSubMenu(charSequence));
    }

    @Override // android.view.Menu
    public void clear() {
        m115194e();
        this.f148850d.clear();
    }

    @Override // android.view.Menu
    public void close() {
        this.f148850d.close();
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i14) {
        return m115192c(this.f148850d.findItem(i14));
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i14) {
        return m115192c(this.f148850d.getItem(i14));
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        return this.f148850d.hasVisibleItems();
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i14, KeyEvent keyEvent) {
        return this.f148850d.isShortcutKey(i14, keyEvent);
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i14, int i15) {
        return this.f148850d.performIdentifierAction(i14, i15);
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i14, KeyEvent keyEvent, int i15) {
        return this.f148850d.performShortcut(i14, keyEvent, i15);
    }

    @Override // android.view.Menu
    public void removeGroup(int i14) {
        m115195f(i14);
        this.f148850d.removeGroup(i14);
    }

    @Override // android.view.Menu
    public void removeItem(int i14) {
        m115196g(i14);
        this.f148850d.removeItem(i14);
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i14, boolean z14, boolean z15) {
        this.f148850d.setGroupCheckable(i14, z14, z15);
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i14, boolean z14) {
        this.f148850d.setGroupEnabled(i14, z14);
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i14, boolean z14) {
        this.f148850d.setGroupVisible(i14, z14);
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z14) {
        this.f148850d.setQwertyMode(z14);
    }

    @Override // android.view.Menu
    public int size() {
        return this.f148850d.size();
    }

    @Override // android.view.Menu
    public MenuItem add(int i14) {
        return m115192c(this.f148850d.add(i14));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i14) {
        return m115193d(this.f148850d.addSubMenu(i14));
    }

    @Override // android.view.Menu
    public MenuItem add(int i14, int i15, int i16, CharSequence charSequence) {
        return m115192c(this.f148850d.add(i14, i15, i16, charSequence));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i14, int i15, int i16, CharSequence charSequence) {
        return m115193d(this.f148850d.addSubMenu(i14, i15, i16, charSequence));
    }

    @Override // android.view.Menu
    public MenuItem add(int i14, int i15, int i16, int i17) {
        return m115192c(this.f148850d.add(i14, i15, i16, i17));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i14, int i15, int i16, int i17) {
        return m115193d(this.f148850d.addSubMenu(i14, i15, i16, i17));
    }
}
