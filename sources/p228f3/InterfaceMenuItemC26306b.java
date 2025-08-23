package p228f3;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.NonNull;
import p423m3.AbstractC46017b;

/* compiled from: SupportMenuItem.java */
/* renamed from: f3.b */
/* loaded from: classes.dex */
public interface InterfaceMenuItemC26306b extends MenuItem {
    @NonNull
    /* renamed from: a */
    InterfaceMenuItemC26306b mo5286a(AbstractC46017b abstractC46017b);

    /* renamed from: b */
    AbstractC46017b mo5287b();

    @Override // android.view.MenuItem
    boolean collapseActionView();

    @Override // android.view.MenuItem
    boolean expandActionView();

    @Override // android.view.MenuItem
    View getActionView();

    @Override // android.view.MenuItem
    int getAlphabeticModifiers();

    @Override // android.view.MenuItem
    CharSequence getContentDescription();

    @Override // android.view.MenuItem
    ColorStateList getIconTintList();

    @Override // android.view.MenuItem
    PorterDuff.Mode getIconTintMode();

    @Override // android.view.MenuItem
    int getNumericModifiers();

    @Override // android.view.MenuItem
    CharSequence getTooltipText();

    @Override // android.view.MenuItem
    boolean isActionViewExpanded();

    @Override // android.view.MenuItem
    @NonNull
    MenuItem setActionView(int i14);

    @Override // android.view.MenuItem
    @NonNull
    MenuItem setActionView(View view);

    @Override // android.view.MenuItem
    @NonNull
    MenuItem setAlphabeticShortcut(char c14, int i14);

    @Override // android.view.MenuItem
    @NonNull
    InterfaceMenuItemC26306b setContentDescription(CharSequence charSequence);

    @Override // android.view.MenuItem
    @NonNull
    MenuItem setIconTintList(ColorStateList colorStateList);

    @Override // android.view.MenuItem
    @NonNull
    MenuItem setIconTintMode(PorterDuff.Mode mode);

    @Override // android.view.MenuItem
    @NonNull
    MenuItem setNumericShortcut(char c14, int i14);

    @Override // android.view.MenuItem
    @NonNull
    MenuItem setShortcut(char c14, char c15, int i14, int i15);

    @Override // android.view.MenuItem
    void setShowAsAction(int i14);

    @Override // android.view.MenuItem
    @NonNull
    MenuItem setShowAsActionFlags(int i14);

    @Override // android.view.MenuItem
    @NonNull
    InterfaceMenuItemC26306b setTooltipText(CharSequence charSequence);
}
