package p365k;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.annotation.NonNull;
import p005a3.C0149a;
import p167d3.C21209a;
import p228f3.InterfaceMenuItemC26306b;
import p423m3.AbstractC46017b;

/* compiled from: ActionMenuItem.java */
/* renamed from: k.a */
/* loaded from: classes.dex */
public class C38508a implements InterfaceMenuItemC26306b {

    /* renamed from: a */
    public final int f148826a;

    /* renamed from: b */
    public final int f148827b;

    /* renamed from: c */
    public final int f148828c;

    /* renamed from: d */
    public CharSequence f148829d;

    /* renamed from: e */
    public CharSequence f148830e;

    /* renamed from: f */
    public Intent f148831f;

    /* renamed from: g */
    public char f148832g;

    /* renamed from: i */
    public char f148834i;

    /* renamed from: k */
    public Drawable f148836k;

    /* renamed from: l */
    public Context f148837l;

    /* renamed from: m */
    public MenuItem.OnMenuItemClickListener f148838m;

    /* renamed from: n */
    public CharSequence f148839n;

    /* renamed from: o */
    public CharSequence f148840o;

    /* renamed from: h */
    public int f148833h = 4096;

    /* renamed from: j */
    public int f148835j = 4096;

    /* renamed from: p */
    public ColorStateList f148841p = null;

    /* renamed from: q */
    public PorterDuff.Mode f148842q = null;

    /* renamed from: r */
    public boolean f148843r = false;

    /* renamed from: s */
    public boolean f148844s = false;

    /* renamed from: t */
    public int f148845t = 16;

    public C38508a(Context context, int i14, int i15, int i16, int i17, CharSequence charSequence) {
        this.f148837l = context;
        this.f148826a = i15;
        this.f148827b = i14;
        this.f148828c = i17;
        this.f148829d = charSequence;
    }

    @Override // p228f3.InterfaceMenuItemC26306b
    @NonNull
    /* renamed from: a */
    public InterfaceMenuItemC26306b mo5286a(AbstractC46017b abstractC46017b) {
        throw new UnsupportedOperationException();
    }

    @Override // p228f3.InterfaceMenuItemC26306b
    /* renamed from: b */
    public AbstractC46017b mo5287b() {
        return null;
    }

    /* renamed from: c */
    public final void m115188c() {
        Drawable drawable = this.f148836k;
        if (drawable != null) {
            if (this.f148843r || this.f148844s) {
                Drawable drawableM62335r = C21209a.m62335r(drawable);
                this.f148836k = drawableM62335r;
                Drawable drawableMutate = drawableM62335r.mutate();
                this.f148836k = drawableMutate;
                if (this.f148843r) {
                    C21209a.m62332o(drawableMutate, this.f148841p);
                }
                if (this.f148844s) {
                    C21209a.m62333p(this.f148836k, this.f148842q);
                }
            }
        }
    }

    @Override // p228f3.InterfaceMenuItemC26306b, android.view.MenuItem
    public boolean collapseActionView() {
        return false;
    }

    @Override // p228f3.InterfaceMenuItemC26306b, android.view.MenuItem
    @NonNull
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public InterfaceMenuItemC26306b setActionView(int i14) {
        throw new UnsupportedOperationException();
    }

    @Override // p228f3.InterfaceMenuItemC26306b, android.view.MenuItem
    @NonNull
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public InterfaceMenuItemC26306b setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // p228f3.InterfaceMenuItemC26306b, android.view.MenuItem
    public boolean expandActionView() {
        return false;
    }

    @Override // p228f3.InterfaceMenuItemC26306b, android.view.MenuItem
    @NonNull
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public InterfaceMenuItemC26306b setShowAsActionFlags(int i14) {
        setShowAsAction(i14);
        return this;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // p228f3.InterfaceMenuItemC26306b, android.view.MenuItem
    public View getActionView() {
        return null;
    }

    @Override // p228f3.InterfaceMenuItemC26306b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f148835j;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f148834i;
    }

    @Override // p228f3.InterfaceMenuItemC26306b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f148839n;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f148827b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.f148836k;
    }

    @Override // p228f3.InterfaceMenuItemC26306b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f148841p;
    }

    @Override // p228f3.InterfaceMenuItemC26306b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f148842q;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f148831f;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f148826a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // p228f3.InterfaceMenuItemC26306b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f148833h;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f148832g;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f148828c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f148829d;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f148830e;
        return charSequence != null ? charSequence : this.f148829d;
    }

    @Override // p228f3.InterfaceMenuItemC26306b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f148840o;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return false;
    }

    @Override // p228f3.InterfaceMenuItemC26306b, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f148845t & 1) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f148845t & 2) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f148845t & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return (this.f148845t & 8) == 0;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c14) {
        this.f148834i = Character.toLowerCase(c14);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z14) {
        this.f148845t = (z14 ? 1 : 0) | (this.f148845t & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z14) {
        this.f148845t = (z14 ? 2 : 0) | (this.f148845t & (-3));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z14) {
        this.f148845t = (z14 ? 16 : 0) | (this.f148845t & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f148836k = drawable;
        m115188c();
        return this;
    }

    @Override // p228f3.InterfaceMenuItemC26306b, android.view.MenuItem
    @NonNull
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f148841p = colorStateList;
        this.f148843r = true;
        m115188c();
        return this;
    }

    @Override // p228f3.InterfaceMenuItemC26306b, android.view.MenuItem
    @NonNull
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f148842q = mode;
        this.f148844s = true;
        m115188c();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f148831f = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c14) {
        this.f148832g = c14;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f148838m = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c14, char c15) {
        this.f148832g = c14;
        this.f148834i = Character.toLowerCase(c15);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f148829d = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f148830e = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z14) {
        this.f148845t = (this.f148845t & 8) | (z14 ? 0 : 8);
        return this;
    }

    @Override // p228f3.InterfaceMenuItemC26306b, android.view.MenuItem
    @NonNull
    public MenuItem setAlphabeticShortcut(char c14, int i14) {
        this.f148834i = Character.toLowerCase(c14);
        this.f148835j = KeyEvent.normalizeMetaState(i14);
        return this;
    }

    @Override // p228f3.InterfaceMenuItemC26306b, android.view.MenuItem
    @NonNull
    public InterfaceMenuItemC26306b setContentDescription(CharSequence charSequence) {
        this.f148839n = charSequence;
        return this;
    }

    @Override // p228f3.InterfaceMenuItemC26306b, android.view.MenuItem
    @NonNull
    public MenuItem setNumericShortcut(char c14, int i14) {
        this.f148832g = c14;
        this.f148833h = KeyEvent.normalizeMetaState(i14);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i14) {
        this.f148829d = this.f148837l.getResources().getString(i14);
        return this;
    }

    @Override // p228f3.InterfaceMenuItemC26306b, android.view.MenuItem
    @NonNull
    public InterfaceMenuItemC26306b setTooltipText(CharSequence charSequence) {
        this.f148840o = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i14) {
        this.f148836k = C0149a.getDrawable(this.f148837l, i14);
        m115188c();
        return this;
    }

    @Override // p228f3.InterfaceMenuItemC26306b, android.view.MenuItem
    @NonNull
    public MenuItem setShortcut(char c14, char c15, int i14, int i15) {
        this.f148832g = c14;
        this.f148833h = KeyEvent.normalizeMetaState(i14);
        this.f148834i = Character.toLowerCase(c15);
        this.f148835j = KeyEvent.normalizeMetaState(i15);
        return this;
    }

    @Override // p228f3.InterfaceMenuItemC26306b, android.view.MenuItem
    public void setShowAsAction(int i14) {
    }
}
