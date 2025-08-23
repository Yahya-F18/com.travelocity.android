package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.ActionProvider;
import android.view.CollapsibleActionView;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p228f3.InterfaceMenuItemC26306b;
import p330j.InterfaceC35846c;
import p365k.AbstractC38509b;
import p423m3.AbstractC46017b;

/* loaded from: classes.dex */
public class MenuItemWrapperICS extends AbstractC38509b implements MenuItem {

    /* renamed from: d */
    public final InterfaceMenuItemC26306b f7689d;

    /* renamed from: e */
    public Method f7690e;

    public static class CollapsibleActionViewWrapper extends FrameLayout implements InterfaceC35846c {

        /* renamed from: d */
        public final CollapsibleActionView f7691d;

        /* JADX WARN: Multi-variable type inference failed */
        public CollapsibleActionViewWrapper(View view) {
            super(view.getContext());
            this.f7691d = (CollapsibleActionView) view;
            addView(view);
        }

        /* renamed from: a */
        public View m5167a() {
            return (View) this.f7691d;
        }

        @Override // p330j.InterfaceC35846c
        public void onActionViewCollapsed() {
            this.f7691d.onActionViewCollapsed();
        }

        @Override // p330j.InterfaceC35846c
        public void onActionViewExpanded() {
            this.f7691d.onActionViewExpanded();
        }
    }

    /* renamed from: androidx.appcompat.view.menu.MenuItemWrapperICS$a */
    public class ActionProviderVisibilityListenerC1587a extends AbstractC46017b implements ActionProvider.VisibilityListener {

        /* renamed from: d */
        public AbstractC46017b.b f7692d;

        /* renamed from: e */
        public final ActionProvider f7693e;

        public ActionProviderVisibilityListenerC1587a(Context context, ActionProvider actionProvider) {
            super(context);
            this.f7693e = actionProvider;
        }

        @Override // p423m3.AbstractC46017b
        /* renamed from: a */
        public boolean mo5169a() {
            return this.f7693e.hasSubMenu();
        }

        @Override // p423m3.AbstractC46017b
        /* renamed from: b */
        public boolean mo5170b() {
            return this.f7693e.isVisible();
        }

        @Override // p423m3.AbstractC46017b
        @NonNull
        /* renamed from: c */
        public View mo5171c() {
            return this.f7693e.onCreateActionView();
        }

        @Override // p423m3.AbstractC46017b
        /* renamed from: d */
        public View mo5172d(MenuItem menuItem) {
            return this.f7693e.onCreateActionView(menuItem);
        }

        @Override // p423m3.AbstractC46017b
        /* renamed from: e */
        public boolean mo5173e() {
            return this.f7693e.onPerformDefaultAction();
        }

        @Override // p423m3.AbstractC46017b
        /* renamed from: f */
        public void mo5174f(SubMenu subMenu) {
            this.f7693e.onPrepareSubMenu(MenuItemWrapperICS.this.m115193d(subMenu));
        }

        @Override // p423m3.AbstractC46017b
        /* renamed from: g */
        public boolean mo5175g() {
            return this.f7693e.overridesItemVisibility();
        }

        @Override // p423m3.AbstractC46017b
        /* renamed from: j */
        public void mo5176j(AbstractC46017b.b bVar) {
            this.f7692d = bVar;
            ActionProvider actionProvider = this.f7693e;
            if (bVar == null) {
                this = null;
            }
            actionProvider.setVisibilityListener(this);
        }

        @Override // android.view.ActionProvider.VisibilityListener
        public void onActionProviderVisibilityChanged(boolean z14) {
            AbstractC46017b.b bVar = this.f7692d;
            if (bVar != null) {
                bVar.onActionProviderVisibilityChanged(z14);
            }
        }
    }

    /* renamed from: androidx.appcompat.view.menu.MenuItemWrapperICS$b */
    public class MenuItemOnActionExpandListenerC1588b implements MenuItem.OnActionExpandListener {

        /* renamed from: a */
        public final MenuItem.OnActionExpandListener f7695a;

        public MenuItemOnActionExpandListenerC1588b(MenuItem.OnActionExpandListener onActionExpandListener) {
            this.f7695a = onActionExpandListener;
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionCollapse(MenuItem menuItem) {
            return this.f7695a.onMenuItemActionCollapse(MenuItemWrapperICS.this.m115192c(menuItem));
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionExpand(MenuItem menuItem) {
            return this.f7695a.onMenuItemActionExpand(MenuItemWrapperICS.this.m115192c(menuItem));
        }
    }

    /* renamed from: androidx.appcompat.view.menu.MenuItemWrapperICS$c */
    public class MenuItemOnMenuItemClickListenerC1589c implements MenuItem.OnMenuItemClickListener {

        /* renamed from: a */
        public final MenuItem.OnMenuItemClickListener f7697a;

        public MenuItemOnMenuItemClickListenerC1589c(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
            this.f7697a = onMenuItemClickListener;
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            return this.f7697a.onMenuItemClick(MenuItemWrapperICS.this.m115192c(menuItem));
        }
    }

    public MenuItemWrapperICS(Context context, InterfaceMenuItemC26306b interfaceMenuItemC26306b) {
        super(context);
        if (interfaceMenuItemC26306b == null) {
            throw new IllegalArgumentException("Wrapped Object can not be null.");
        }
        this.f7689d = interfaceMenuItemC26306b;
    }

    @Override // android.view.MenuItem
    public boolean collapseActionView() {
        return this.f7689d.collapseActionView();
    }

    @Override // android.view.MenuItem
    public boolean expandActionView() {
        return this.f7689d.expandActionView();
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        AbstractC46017b abstractC46017bMo5287b = this.f7689d.mo5287b();
        if (abstractC46017bMo5287b instanceof ActionProviderVisibilityListenerC1587a) {
            return ((ActionProviderVisibilityListenerC1587a) abstractC46017bMo5287b).f7693e;
        }
        return null;
    }

    @Override // android.view.MenuItem
    public View getActionView() {
        View actionView = this.f7689d.getActionView();
        return actionView instanceof CollapsibleActionViewWrapper ? ((CollapsibleActionViewWrapper) actionView).m5167a() : actionView;
    }

    @Override // android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f7689d.getAlphabeticModifiers();
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f7689d.getAlphabeticShortcut();
    }

    @Override // android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f7689d.getContentDescription();
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f7689d.getGroupId();
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.f7689d.getIcon();
    }

    @Override // android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f7689d.getIconTintList();
    }

    @Override // android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f7689d.getIconTintMode();
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f7689d.getIntent();
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f7689d.getItemId();
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.f7689d.getMenuInfo();
    }

    @Override // android.view.MenuItem
    public int getNumericModifiers() {
        return this.f7689d.getNumericModifiers();
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f7689d.getNumericShortcut();
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f7689d.getOrder();
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return m115193d(this.f7689d.getSubMenu());
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f7689d.getTitle();
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        return this.f7689d.getTitleCondensed();
    }

    @Override // android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f7689d.getTooltipText();
    }

    /* renamed from: h */
    public void m5166h(boolean z14) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            if (this.f7690e == null) {
                this.f7690e = this.f7689d.getClass().getDeclaredMethod("setExclusiveCheckable", Boolean.TYPE);
            }
            this.f7690e.invoke(this.f7689d, Boolean.valueOf(z14));
        } catch (Exception e14) {
            Log.w("MenuItemWrapper", "Error while calling setExclusiveCheckable", e14);
        }
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.f7689d.hasSubMenu();
    }

    @Override // android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.f7689d.isActionViewExpanded();
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return this.f7689d.isCheckable();
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return this.f7689d.isChecked();
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return this.f7689d.isEnabled();
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return this.f7689d.isVisible();
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        ActionProviderVisibilityListenerC1587a actionProviderVisibilityListenerC1587a = new ActionProviderVisibilityListenerC1587a(this.f148846a, actionProvider);
        InterfaceMenuItemC26306b interfaceMenuItemC26306b = this.f7689d;
        if (actionProvider == null) {
            actionProviderVisibilityListenerC1587a = null;
        }
        interfaceMenuItemC26306b.mo5286a(actionProviderVisibilityListenerC1587a);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionView(View view) {
        if (view instanceof CollapsibleActionView) {
            view = new CollapsibleActionViewWrapper(view);
        }
        this.f7689d.setActionView(view);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c14) {
        this.f7689d.setAlphabeticShortcut(c14);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z14) {
        this.f7689d.setCheckable(z14);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z14) {
        this.f7689d.setChecked(z14);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setContentDescription(CharSequence charSequence) {
        this.f7689d.setContentDescription(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z14) {
        this.f7689d.setEnabled(z14);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f7689d.setIcon(drawable);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f7689d.setIconTintList(colorStateList);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f7689d.setIconTintMode(mode);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f7689d.setIntent(intent);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c14) {
        this.f7689d.setNumericShortcut(c14);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f7689d.setOnActionExpandListener(onActionExpandListener != null ? new MenuItemOnActionExpandListenerC1588b(onActionExpandListener) : null);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f7689d.setOnMenuItemClickListener(onMenuItemClickListener != null ? new MenuItemOnMenuItemClickListenerC1589c(onMenuItemClickListener) : null);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c14, char c15) {
        this.f7689d.setShortcut(c14, c15);
        return this;
    }

    @Override // android.view.MenuItem
    public void setShowAsAction(int i14) {
        this.f7689d.setShowAsAction(i14);
    }

    @Override // android.view.MenuItem
    public MenuItem setShowAsActionFlags(int i14) {
        this.f7689d.setShowAsActionFlags(i14);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f7689d.setTitle(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f7689d.setTitleCondensed(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTooltipText(CharSequence charSequence) {
        this.f7689d.setTooltipText(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z14) {
        return this.f7689d.setVisible(z14);
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c14, int i14) {
        this.f7689d.setAlphabeticShortcut(c14, i14);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i14) {
        this.f7689d.setIcon(i14);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c14, int i14) {
        this.f7689d.setNumericShortcut(c14, i14);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c14, char c15, int i14, int i15) {
        this.f7689d.setShortcut(c14, c15, i14, i15);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i14) {
        this.f7689d.setTitle(i14);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionView(int i14) {
        this.f7689d.setActionView(i14);
        View actionView = this.f7689d.getActionView();
        if (actionView instanceof CollapsibleActionView) {
            this.f7689d.setActionView(new CollapsibleActionViewWrapper(actionView));
        }
        return this;
    }
}
