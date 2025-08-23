package p423m3;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.util.Log;
import android.view.MenuItem;
import androidx.annotation.NonNull;
import p228f3.InterfaceMenuItemC26306b;

/* compiled from: MenuItemCompat.java */
/* renamed from: m3.b0 */
/* loaded from: classes.dex */
public final class C46018b0 {

    /* compiled from: MenuItemCompat.java */
    /* renamed from: m3.b0$a */
    public static class a {
        /* renamed from: a */
        public static int m144940a(MenuItem menuItem) {
            return menuItem.getAlphabeticModifiers();
        }

        /* renamed from: b */
        public static CharSequence m144941b(MenuItem menuItem) {
            return menuItem.getContentDescription();
        }

        /* renamed from: c */
        public static ColorStateList m144942c(MenuItem menuItem) {
            return menuItem.getIconTintList();
        }

        /* renamed from: d */
        public static PorterDuff.Mode m144943d(MenuItem menuItem) {
            return menuItem.getIconTintMode();
        }

        /* renamed from: e */
        public static int m144944e(MenuItem menuItem) {
            return menuItem.getNumericModifiers();
        }

        /* renamed from: f */
        public static CharSequence m144945f(MenuItem menuItem) {
            return menuItem.getTooltipText();
        }

        /* renamed from: g */
        public static MenuItem m144946g(MenuItem menuItem, char c14, int i14) {
            return menuItem.setAlphabeticShortcut(c14, i14);
        }

        /* renamed from: h */
        public static MenuItem m144947h(MenuItem menuItem, CharSequence charSequence) {
            return menuItem.setContentDescription(charSequence);
        }

        /* renamed from: i */
        public static MenuItem m144948i(MenuItem menuItem, ColorStateList colorStateList) {
            return menuItem.setIconTintList(colorStateList);
        }

        /* renamed from: j */
        public static MenuItem m144949j(MenuItem menuItem, PorterDuff.Mode mode) {
            return menuItem.setIconTintMode(mode);
        }

        /* renamed from: k */
        public static MenuItem m144950k(MenuItem menuItem, char c14, int i14) {
            return menuItem.setNumericShortcut(c14, i14);
        }

        /* renamed from: l */
        public static MenuItem m144951l(MenuItem menuItem, char c14, char c15, int i14, int i15) {
            return menuItem.setShortcut(c14, c15, i14, i15);
        }

        /* renamed from: m */
        public static MenuItem m144952m(MenuItem menuItem, CharSequence charSequence) {
            return menuItem.setTooltipText(charSequence);
        }
    }

    /* renamed from: a */
    public static MenuItem m144933a(@NonNull MenuItem menuItem, AbstractC46017b abstractC46017b) {
        if (menuItem instanceof InterfaceMenuItemC26306b) {
            return ((InterfaceMenuItemC26306b) menuItem).mo5286a(abstractC46017b);
        }
        Log.w("MenuItemCompat", "setActionProvider: item does not implement SupportMenuItem; ignoring");
        return menuItem;
    }

    /* renamed from: b */
    public static void m144934b(@NonNull MenuItem menuItem, char c14, int i14) {
        if (menuItem instanceof InterfaceMenuItemC26306b) {
            ((InterfaceMenuItemC26306b) menuItem).setAlphabeticShortcut(c14, i14);
        } else {
            a.m144946g(menuItem, c14, i14);
        }
    }

    /* renamed from: c */
    public static void m144935c(@NonNull MenuItem menuItem, CharSequence charSequence) {
        if (menuItem instanceof InterfaceMenuItemC26306b) {
            ((InterfaceMenuItemC26306b) menuItem).setContentDescription(charSequence);
        } else {
            a.m144947h(menuItem, charSequence);
        }
    }

    /* renamed from: d */
    public static void m144936d(@NonNull MenuItem menuItem, ColorStateList colorStateList) {
        if (menuItem instanceof InterfaceMenuItemC26306b) {
            ((InterfaceMenuItemC26306b) menuItem).setIconTintList(colorStateList);
        } else {
            a.m144948i(menuItem, colorStateList);
        }
    }

    /* renamed from: e */
    public static void m144937e(@NonNull MenuItem menuItem, PorterDuff.Mode mode) {
        if (menuItem instanceof InterfaceMenuItemC26306b) {
            ((InterfaceMenuItemC26306b) menuItem).setIconTintMode(mode);
        } else {
            a.m144949j(menuItem, mode);
        }
    }

    /* renamed from: f */
    public static void m144938f(@NonNull MenuItem menuItem, char c14, int i14) {
        if (menuItem instanceof InterfaceMenuItemC26306b) {
            ((InterfaceMenuItemC26306b) menuItem).setNumericShortcut(c14, i14);
        } else {
            a.m144950k(menuItem, c14, i14);
        }
    }

    /* renamed from: g */
    public static void m144939g(@NonNull MenuItem menuItem, CharSequence charSequence) {
        if (menuItem instanceof InterfaceMenuItemC26306b) {
            ((InterfaceMenuItemC26306b) menuItem).setTooltipText(charSequence);
        } else {
            a.m144952m(menuItem, charSequence);
        }
    }
}
