package androidx.appcompat.view.menu;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.C1533R;
import androidx.appcompat.view.menu.InterfaceC1599j;
import p167d3.C21209a;
import p228f3.InterfaceMenuItemC26306b;
import p273h.C31123a;
import p423m3.AbstractC46017b;

/* compiled from: MenuItemImpl.java */
/* renamed from: androidx.appcompat.view.menu.g */
/* loaded from: classes.dex */
public final class C1596g implements InterfaceMenuItemC26306b {

    /* renamed from: A */
    public View f7794A;

    /* renamed from: B */
    public AbstractC46017b f7795B;

    /* renamed from: C */
    public MenuItem.OnActionExpandListener f7796C;

    /* renamed from: E */
    public ContextMenu.ContextMenuInfo f7798E;

    /* renamed from: a */
    public final int f7799a;

    /* renamed from: b */
    public final int f7800b;

    /* renamed from: c */
    public final int f7801c;

    /* renamed from: d */
    public final int f7802d;

    /* renamed from: e */
    public CharSequence f7803e;

    /* renamed from: f */
    public CharSequence f7804f;

    /* renamed from: g */
    public Intent f7805g;

    /* renamed from: h */
    public char f7806h;

    /* renamed from: j */
    public char f7808j;

    /* renamed from: l */
    public Drawable f7810l;

    /* renamed from: n */
    public C1594e f7812n;

    /* renamed from: o */
    public SubMenuC1601l f7813o;

    /* renamed from: p */
    public Runnable f7814p;

    /* renamed from: q */
    public MenuItem.OnMenuItemClickListener f7815q;

    /* renamed from: r */
    public CharSequence f7816r;

    /* renamed from: s */
    public CharSequence f7817s;

    /* renamed from: z */
    public int f7824z;

    /* renamed from: i */
    public int f7807i = 4096;

    /* renamed from: k */
    public int f7809k = 4096;

    /* renamed from: m */
    public int f7811m = 0;

    /* renamed from: t */
    public ColorStateList f7818t = null;

    /* renamed from: u */
    public PorterDuff.Mode f7819u = null;

    /* renamed from: v */
    public boolean f7820v = false;

    /* renamed from: w */
    public boolean f7821w = false;

    /* renamed from: x */
    public boolean f7822x = false;

    /* renamed from: y */
    public int f7823y = 16;

    /* renamed from: D */
    public boolean f7797D = false;

    /* compiled from: MenuItemImpl.java */
    /* renamed from: androidx.appcompat.view.menu.g$a */
    public class a implements AbstractC46017b.b {
        public a() {
        }

        @Override // p423m3.AbstractC46017b.b
        public void onActionProviderVisibilityChanged(boolean z14) {
            C1596g c1596g = C1596g.this;
            c1596g.f7812n.m5235K(c1596g);
        }
    }

    public C1596g(C1594e c1594e, int i14, int i15, int i16, int i17, CharSequence charSequence, int i18) {
        this.f7812n = c1594e;
        this.f7799a = i15;
        this.f7800b = i14;
        this.f7801c = i16;
        this.f7802d = i17;
        this.f7803e = charSequence;
        this.f7824z = i18;
    }

    /* renamed from: d */
    public static void m5283d(StringBuilder sb4, int i14, int i15, String str) {
        if ((i14 & i15) == i15) {
            sb4.append(str);
        }
    }

    /* renamed from: A */
    public boolean m5284A() {
        return this.f7812n.mo5233I() && m5291g() != 0;
    }

    /* renamed from: B */
    public boolean m5285B() {
        return (this.f7824z & 4) == 4;
    }

    @Override // p228f3.InterfaceMenuItemC26306b
    @NonNull
    /* renamed from: a */
    public InterfaceMenuItemC26306b mo5286a(AbstractC46017b abstractC46017b) {
        AbstractC46017b abstractC46017b2 = this.f7795B;
        if (abstractC46017b2 != null) {
            abstractC46017b2.m144931h();
        }
        this.f7794A = null;
        this.f7795B = abstractC46017b;
        this.f7812n.m5236L(true);
        AbstractC46017b abstractC46017b3 = this.f7795B;
        if (abstractC46017b3 != null) {
            abstractC46017b3.mo5176j(new a());
        }
        return this;
    }

    @Override // p228f3.InterfaceMenuItemC26306b
    /* renamed from: b */
    public AbstractC46017b mo5287b() {
        return this.f7795B;
    }

    /* renamed from: c */
    public void m5288c() {
        this.f7812n.m5234J(this);
    }

    @Override // p228f3.InterfaceMenuItemC26306b, android.view.MenuItem
    public boolean collapseActionView() {
        if ((this.f7824z & 8) == 0) {
            return false;
        }
        if (this.f7794A == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f7796C;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f7812n.mo5261f(this);
        }
        return false;
    }

    /* renamed from: e */
    public final Drawable m5289e(Drawable drawable) {
        if (drawable != null && this.f7822x && (this.f7820v || this.f7821w)) {
            drawable = C21209a.m62335r(drawable).mutate();
            if (this.f7820v) {
                C21209a.m62332o(drawable, this.f7818t);
            }
            if (this.f7821w) {
                C21209a.m62333p(drawable, this.f7819u);
            }
            this.f7822x = false;
        }
        return drawable;
    }

    @Override // p228f3.InterfaceMenuItemC26306b, android.view.MenuItem
    public boolean expandActionView() {
        if (!m5294j()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f7796C;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f7812n.mo5266k(this);
        }
        return false;
    }

    /* renamed from: f */
    public int m5290f() {
        return this.f7802d;
    }

    /* renamed from: g */
    public char m5291g() {
        return this.f7812n.mo5232H() ? this.f7808j : this.f7806h;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // p228f3.InterfaceMenuItemC26306b, android.view.MenuItem
    public View getActionView() {
        View view = this.f7794A;
        if (view != null) {
            return view;
        }
        AbstractC46017b abstractC46017b = this.f7795B;
        if (abstractC46017b == null) {
            return null;
        }
        View viewMo5172d = abstractC46017b.mo5172d(this);
        this.f7794A = viewMo5172d;
        return viewMo5172d;
    }

    @Override // p228f3.InterfaceMenuItemC26306b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f7809k;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f7808j;
    }

    @Override // p228f3.InterfaceMenuItemC26306b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f7816r;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f7800b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        Drawable drawable = this.f7810l;
        if (drawable != null) {
            return m5289e(drawable);
        }
        if (this.f7811m == 0) {
            return null;
        }
        Drawable drawableM92802b = C31123a.m92802b(this.f7812n.m5275u(), this.f7811m);
        this.f7811m = 0;
        this.f7810l = drawableM92802b;
        return m5289e(drawableM92802b);
    }

    @Override // p228f3.InterfaceMenuItemC26306b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f7818t;
    }

    @Override // p228f3.InterfaceMenuItemC26306b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f7819u;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f7805g;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public int getItemId() {
        return this.f7799a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.f7798E;
    }

    @Override // p228f3.InterfaceMenuItemC26306b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f7807i;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f7806h;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f7801c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return this.f7813o;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public CharSequence getTitle() {
        return this.f7803e;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f7804f;
        return charSequence != null ? charSequence : this.f7803e;
    }

    @Override // p228f3.InterfaceMenuItemC26306b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f7817s;
    }

    /* renamed from: h */
    public String m5292h() {
        char cM5291g = m5291g();
        if (cM5291g == 0) {
            return "";
        }
        Resources resources = this.f7812n.m5275u().getResources();
        StringBuilder sb4 = new StringBuilder();
        if (ViewConfiguration.get(this.f7812n.m5275u()).hasPermanentMenuKey()) {
            sb4.append(resources.getString(C1533R.string.abc_prepend_shortcut_label));
        }
        int i14 = this.f7812n.mo5232H() ? this.f7809k : this.f7807i;
        m5283d(sb4, i14, 65536, resources.getString(C1533R.string.abc_menu_meta_shortcut_label));
        m5283d(sb4, i14, 4096, resources.getString(C1533R.string.abc_menu_ctrl_shortcut_label));
        m5283d(sb4, i14, 2, resources.getString(C1533R.string.abc_menu_alt_shortcut_label));
        m5283d(sb4, i14, 1, resources.getString(C1533R.string.abc_menu_shift_shortcut_label));
        m5283d(sb4, i14, 4, resources.getString(C1533R.string.abc_menu_sym_shortcut_label));
        m5283d(sb4, i14, 8, resources.getString(C1533R.string.abc_menu_function_shortcut_label));
        if (cM5291g == '\b') {
            sb4.append(resources.getString(C1533R.string.abc_menu_delete_shortcut_label));
        } else if (cM5291g == '\n') {
            sb4.append(resources.getString(C1533R.string.abc_menu_enter_shortcut_label));
        } else if (cM5291g != ' ') {
            sb4.append(cM5291g);
        } else {
            sb4.append(resources.getString(C1533R.string.abc_menu_space_shortcut_label));
        }
        return sb4.toString();
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.f7813o != null;
    }

    /* renamed from: i */
    public CharSequence m5293i(InterfaceC1599j.a aVar) {
        return (aVar == null || !aVar.mo5150c()) ? getTitle() : getTitleCondensed();
    }

    @Override // p228f3.InterfaceMenuItemC26306b, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.f7797D;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f7823y & 1) == 1;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f7823y & 2) == 2;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f7823y & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        AbstractC46017b abstractC46017b = this.f7795B;
        return (abstractC46017b == null || !abstractC46017b.mo5175g()) ? (this.f7823y & 8) == 0 : (this.f7823y & 8) == 0 && this.f7795B.mo5170b();
    }

    /* renamed from: j */
    public boolean m5294j() {
        AbstractC46017b abstractC46017b;
        if ((this.f7824z & 8) != 0) {
            if (this.f7794A == null && (abstractC46017b = this.f7795B) != null) {
                this.f7794A = abstractC46017b.mo5172d(this);
            }
            if (this.f7794A != null) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: k */
    public boolean m5295k() {
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.f7815q;
        if (onMenuItemClickListener != null && onMenuItemClickListener.onMenuItemClick(this)) {
            return true;
        }
        C1594e c1594e = this.f7812n;
        if (c1594e.mo5263h(c1594e, this)) {
            return true;
        }
        Runnable runnable = this.f7814p;
        if (runnable != null) {
            runnable.run();
            return true;
        }
        if (this.f7805g != null) {
            try {
                this.f7812n.m5275u().startActivity(this.f7805g);
                return true;
            } catch (ActivityNotFoundException e14) {
                Log.e("MenuItemImpl", "Can't find activity to handle intent; ignoring", e14);
            }
        }
        AbstractC46017b abstractC46017b = this.f7795B;
        return abstractC46017b != null && abstractC46017b.mo5173e();
    }

    /* renamed from: l */
    public boolean m5296l() {
        return (this.f7823y & 32) == 32;
    }

    /* renamed from: m */
    public boolean m5297m() {
        return (this.f7823y & 4) != 0;
    }

    /* renamed from: n */
    public boolean m5298n() {
        return (this.f7824z & 1) == 1;
    }

    /* renamed from: o */
    public boolean m5299o() {
        return (this.f7824z & 2) == 2;
    }

    @Override // p228f3.InterfaceMenuItemC26306b, android.view.MenuItem
    @NonNull
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public InterfaceMenuItemC26306b setActionView(int i14) {
        Context contextM5275u = this.f7812n.m5275u();
        setActionView(LayoutInflater.from(contextM5275u).inflate(i14, (ViewGroup) new LinearLayout(contextM5275u), false));
        return this;
    }

    @Override // p228f3.InterfaceMenuItemC26306b, android.view.MenuItem
    @NonNull
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public InterfaceMenuItemC26306b setActionView(View view) {
        int i14;
        this.f7794A = view;
        this.f7795B = null;
        if (view != null && view.getId() == -1 && (i14 = this.f7799a) > 0) {
            view.setId(i14);
        }
        this.f7812n.m5234J(this);
        return this;
    }

    /* renamed from: r */
    public void m5302r(boolean z14) {
        this.f7797D = z14;
        this.f7812n.m5236L(false);
    }

    /* renamed from: s */
    public void m5303s(boolean z14) {
        int i14 = this.f7823y;
        int i15 = (z14 ? 2 : 0) | (i14 & (-3));
        this.f7823y = i15;
        if (i14 != i15) {
            this.f7812n.m5236L(false);
        }
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c14) {
        if (this.f7808j == c14) {
            return this;
        }
        this.f7808j = Character.toLowerCase(c14);
        this.f7812n.m5236L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z14) {
        int i14 = this.f7823y;
        int i15 = (z14 ? 1 : 0) | (i14 & (-2));
        this.f7823y = i15;
        if (i14 != i15) {
            this.f7812n.m5236L(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z14) {
        if ((this.f7823y & 4) != 0) {
            this.f7812n.m5245U(this);
            return this;
        }
        m5303s(z14);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z14) {
        if (z14) {
            this.f7823y |= 16;
        } else {
            this.f7823y &= -17;
        }
        this.f7812n.m5236L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f7811m = 0;
        this.f7810l = drawable;
        this.f7822x = true;
        this.f7812n.m5236L(false);
        return this;
    }

    @Override // p228f3.InterfaceMenuItemC26306b, android.view.MenuItem
    @NonNull
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f7818t = colorStateList;
        this.f7820v = true;
        this.f7822x = true;
        this.f7812n.m5236L(false);
        return this;
    }

    @Override // p228f3.InterfaceMenuItemC26306b, android.view.MenuItem
    @NonNull
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f7819u = mode;
        this.f7821w = true;
        this.f7822x = true;
        this.f7812n.m5236L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f7805g = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c14) {
        if (this.f7806h == c14) {
            return this;
        }
        this.f7806h = c14;
        this.f7812n.m5236L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f7796C = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f7815q = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c14, char c15) {
        this.f7806h = c14;
        this.f7808j = Character.toLowerCase(c15);
        this.f7812n.m5236L(false);
        return this;
    }

    @Override // p228f3.InterfaceMenuItemC26306b, android.view.MenuItem
    public void setShowAsAction(int i14) {
        int i15 = i14 & 3;
        if (i15 != 0 && i15 != 1 && i15 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.f7824z = i14;
        this.f7812n.m5234J(this);
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f7803e = charSequence;
        this.f7812n.m5236L(false);
        SubMenuC1601l subMenuC1601l = this.f7813o;
        if (subMenuC1601l != null) {
            subMenuC1601l.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f7804f = charSequence;
        this.f7812n.m5236L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z14) {
        if (m5309y(z14)) {
            this.f7812n.m5235K(this);
        }
        return this;
    }

    /* renamed from: t */
    public void m5304t(boolean z14) {
        this.f7823y = (z14 ? 4 : 0) | (this.f7823y & (-5));
    }

    public String toString() {
        CharSequence charSequence = this.f7803e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    /* renamed from: u */
    public void m5305u(boolean z14) {
        if (z14) {
            this.f7823y |= 32;
        } else {
            this.f7823y &= -33;
        }
    }

    /* renamed from: v */
    public void m5306v(ContextMenu.ContextMenuInfo contextMenuInfo) {
        this.f7798E = contextMenuInfo;
    }

    @Override // p228f3.InterfaceMenuItemC26306b, android.view.MenuItem
    @NonNull
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public InterfaceMenuItemC26306b setShowAsActionFlags(int i14) {
        setShowAsAction(i14);
        return this;
    }

    /* renamed from: x */
    public void m5308x(SubMenuC1601l subMenuC1601l) {
        this.f7813o = subMenuC1601l;
        subMenuC1601l.setHeaderTitle(getTitle());
    }

    /* renamed from: y */
    public boolean m5309y(boolean z14) {
        int i14 = this.f7823y;
        int i15 = (z14 ? 0 : 8) | (i14 & (-9));
        this.f7823y = i15;
        return i14 != i15;
    }

    /* renamed from: z */
    public boolean m5310z() {
        return this.f7812n.m5226A();
    }

    @Override // p228f3.InterfaceMenuItemC26306b, android.view.MenuItem
    @NonNull
    public InterfaceMenuItemC26306b setContentDescription(CharSequence charSequence) {
        this.f7816r = charSequence;
        this.f7812n.m5236L(false);
        return this;
    }

    @Override // p228f3.InterfaceMenuItemC26306b, android.view.MenuItem
    @NonNull
    public InterfaceMenuItemC26306b setTooltipText(CharSequence charSequence) {
        this.f7817s = charSequence;
        this.f7812n.m5236L(false);
        return this;
    }

    @Override // p228f3.InterfaceMenuItemC26306b, android.view.MenuItem
    @NonNull
    public MenuItem setAlphabeticShortcut(char c14, int i14) {
        if (this.f7808j == c14 && this.f7809k == i14) {
            return this;
        }
        this.f7808j = Character.toLowerCase(c14);
        this.f7809k = KeyEvent.normalizeMetaState(i14);
        this.f7812n.m5236L(false);
        return this;
    }

    @Override // p228f3.InterfaceMenuItemC26306b, android.view.MenuItem
    @NonNull
    public MenuItem setNumericShortcut(char c14, int i14) {
        if (this.f7806h == c14 && this.f7807i == i14) {
            return this;
        }
        this.f7806h = c14;
        this.f7807i = KeyEvent.normalizeMetaState(i14);
        this.f7812n.m5236L(false);
        return this;
    }

    @Override // p228f3.InterfaceMenuItemC26306b, android.view.MenuItem
    @NonNull
    public MenuItem setShortcut(char c14, char c15, int i14, int i15) {
        this.f7806h = c14;
        this.f7807i = KeyEvent.normalizeMetaState(i14);
        this.f7808j = Character.toLowerCase(c15);
        this.f7809k = KeyEvent.normalizeMetaState(i15);
        this.f7812n.m5236L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i14) {
        this.f7810l = null;
        this.f7811m = i14;
        this.f7822x = true;
        this.f7812n.m5236L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i14) {
        return setTitle(this.f7812n.m5275u().getString(i14));
    }
}
