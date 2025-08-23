package p330j;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.C1533R;
import androidx.appcompat.view.menu.C1594e;
import androidx.appcompat.view.menu.C1596g;
import androidx.appcompat.view.menu.MenuItemWrapperICS;
import androidx.appcompat.widget.C1689f0;
import androidx.appcompat.widget.C1709r;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import okhttp3.internal.http2.Settings;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p228f3.InterfaceMenuC26305a;
import p423m3.AbstractC46017b;
import p423m3.C46018b0;

/* compiled from: SupportMenuInflater.java */
/* renamed from: j.g */
/* loaded from: classes.dex */
public class C35850g extends MenuInflater {

    /* renamed from: e */
    public static final Class<?>[] f137218e;

    /* renamed from: f */
    public static final Class<?>[] f137219f;

    /* renamed from: a */
    public final Object[] f137220a;

    /* renamed from: b */
    public final Object[] f137221b;

    /* renamed from: c */
    public Context f137222c;

    /* renamed from: d */
    public Object f137223d;

    /* compiled from: SupportMenuInflater.java */
    /* renamed from: j.g$a */
    public static class a implements MenuItem.OnMenuItemClickListener {

        /* renamed from: c */
        public static final Class<?>[] f137224c = {MenuItem.class};

        /* renamed from: a */
        public Object f137225a;

        /* renamed from: b */
        public Method f137226b;

        public a(Object obj, String str) {
            this.f137225a = obj;
            Class<?> cls = obj.getClass();
            try {
                this.f137226b = cls.getMethod(str, f137224c);
            } catch (Exception e14) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str + " in class " + cls.getName());
                inflateException.initCause(e14);
                throw inflateException;
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            try {
                if (this.f137226b.getReturnType() == Boolean.TYPE) {
                    return ((Boolean) this.f137226b.invoke(this.f137225a, menuItem)).booleanValue();
                }
                this.f137226b.invoke(this.f137225a, menuItem);
                return true;
            } catch (Exception e14) {
                throw new RuntimeException(e14);
            }
        }
    }

    /* compiled from: SupportMenuInflater.java */
    /* renamed from: j.g$b */
    public class b {

        /* renamed from: A */
        public AbstractC46017b f137227A;

        /* renamed from: B */
        public CharSequence f137228B;

        /* renamed from: C */
        public CharSequence f137229C;

        /* renamed from: D */
        public ColorStateList f137230D = null;

        /* renamed from: E */
        public PorterDuff.Mode f137231E = null;

        /* renamed from: a */
        public Menu f137233a;

        /* renamed from: b */
        public int f137234b;

        /* renamed from: c */
        public int f137235c;

        /* renamed from: d */
        public int f137236d;

        /* renamed from: e */
        public int f137237e;

        /* renamed from: f */
        public boolean f137238f;

        /* renamed from: g */
        public boolean f137239g;

        /* renamed from: h */
        public boolean f137240h;

        /* renamed from: i */
        public int f137241i;

        /* renamed from: j */
        public int f137242j;

        /* renamed from: k */
        public CharSequence f137243k;

        /* renamed from: l */
        public CharSequence f137244l;

        /* renamed from: m */
        public int f137245m;

        /* renamed from: n */
        public char f137246n;

        /* renamed from: o */
        public int f137247o;

        /* renamed from: p */
        public char f137248p;

        /* renamed from: q */
        public int f137249q;

        /* renamed from: r */
        public int f137250r;

        /* renamed from: s */
        public boolean f137251s;

        /* renamed from: t */
        public boolean f137252t;

        /* renamed from: u */
        public boolean f137253u;

        /* renamed from: v */
        public int f137254v;

        /* renamed from: w */
        public int f137255w;

        /* renamed from: x */
        public String f137256x;

        /* renamed from: y */
        public String f137257y;

        /* renamed from: z */
        public String f137258z;

        public b(Menu menu) {
            this.f137233a = menu;
            m107197h();
        }

        /* renamed from: a */
        public void m107190a() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            this.f137240h = true;
            m107198i(this.f137233a.add(this.f137234b, this.f137241i, this.f137242j, this.f137243k));
        }

        /* renamed from: b */
        public SubMenu m107191b() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            this.f137240h = true;
            SubMenu subMenuAddSubMenu = this.f137233a.addSubMenu(this.f137234b, this.f137241i, this.f137242j, this.f137243k);
            m107198i(subMenuAddSubMenu.getItem());
            return subMenuAddSubMenu;
        }

        /* renamed from: c */
        public final char m107192c(String str) {
            if (str == null) {
                return (char) 0;
            }
            return str.charAt(0);
        }

        /* renamed from: d */
        public boolean m107193d() {
            return this.f137240h;
        }

        /* renamed from: e */
        public final <T> T m107194e(String str, Class<?>[] clsArr, Object[] objArr) throws NoSuchMethodException, SecurityException {
            try {
                Constructor<?> constructor = Class.forName(str, false, C35850g.this.f137222c.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return (T) constructor.newInstance(objArr);
            } catch (Exception e14) {
                Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e14);
                return null;
            }
        }

        /* renamed from: f */
        public void m107195f(AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = C35850g.this.f137222c.obtainStyledAttributes(attributeSet, C1533R.styleable.MenuGroup);
            this.f137234b = typedArrayObtainStyledAttributes.getResourceId(C1533R.styleable.MenuGroup_android_id, 0);
            this.f137235c = typedArrayObtainStyledAttributes.getInt(C1533R.styleable.MenuGroup_android_menuCategory, 0);
            this.f137236d = typedArrayObtainStyledAttributes.getInt(C1533R.styleable.MenuGroup_android_orderInCategory, 0);
            this.f137237e = typedArrayObtainStyledAttributes.getInt(C1533R.styleable.MenuGroup_android_checkableBehavior, 0);
            this.f137238f = typedArrayObtainStyledAttributes.getBoolean(C1533R.styleable.MenuGroup_android_visible, true);
            this.f137239g = typedArrayObtainStyledAttributes.getBoolean(C1533R.styleable.MenuGroup_android_enabled, true);
            typedArrayObtainStyledAttributes.recycle();
        }

        /* renamed from: g */
        public void m107196g(AttributeSet attributeSet) {
            C1689f0 c1689f0M5656u = C1689f0.m5656u(C35850g.this.f137222c, attributeSet, C1533R.styleable.MenuItem);
            this.f137241i = c1689f0M5656u.m5671n(C1533R.styleable.MenuItem_android_id, 0);
            this.f137242j = (c1689f0M5656u.m5668k(C1533R.styleable.MenuItem_android_menuCategory, this.f137235c) & (-65536)) | (c1689f0M5656u.m5668k(C1533R.styleable.MenuItem_android_orderInCategory, this.f137236d) & Settings.DEFAULT_INITIAL_WINDOW_SIZE);
            this.f137243k = c1689f0M5656u.m5673p(C1533R.styleable.MenuItem_android_title);
            this.f137244l = c1689f0M5656u.m5673p(C1533R.styleable.MenuItem_android_titleCondensed);
            this.f137245m = c1689f0M5656u.m5671n(C1533R.styleable.MenuItem_android_icon, 0);
            this.f137246n = m107192c(c1689f0M5656u.m5672o(C1533R.styleable.MenuItem_android_alphabeticShortcut));
            this.f137247o = c1689f0M5656u.m5668k(C1533R.styleable.MenuItem_alphabeticModifiers, 4096);
            this.f137248p = m107192c(c1689f0M5656u.m5672o(C1533R.styleable.MenuItem_android_numericShortcut));
            this.f137249q = c1689f0M5656u.m5668k(C1533R.styleable.MenuItem_numericModifiers, 4096);
            if (c1689f0M5656u.m5676s(C1533R.styleable.MenuItem_android_checkable)) {
                this.f137250r = c1689f0M5656u.m5658a(C1533R.styleable.MenuItem_android_checkable, false) ? 1 : 0;
            } else {
                this.f137250r = this.f137237e;
            }
            this.f137251s = c1689f0M5656u.m5658a(C1533R.styleable.MenuItem_android_checked, false);
            this.f137252t = c1689f0M5656u.m5658a(C1533R.styleable.MenuItem_android_visible, this.f137238f);
            this.f137253u = c1689f0M5656u.m5658a(C1533R.styleable.MenuItem_android_enabled, this.f137239g);
            this.f137254v = c1689f0M5656u.m5668k(C1533R.styleable.MenuItem_showAsAction, -1);
            this.f137258z = c1689f0M5656u.m5672o(C1533R.styleable.MenuItem_android_onClick);
            this.f137255w = c1689f0M5656u.m5671n(C1533R.styleable.MenuItem_actionLayout, 0);
            this.f137256x = c1689f0M5656u.m5672o(C1533R.styleable.MenuItem_actionViewClass);
            String strM5672o = c1689f0M5656u.m5672o(C1533R.styleable.MenuItem_actionProviderClass);
            this.f137257y = strM5672o;
            boolean z14 = strM5672o != null;
            if (z14 && this.f137255w == 0 && this.f137256x == null) {
                this.f137227A = (AbstractC46017b) m107194e(strM5672o, C35850g.f137219f, C35850g.this.f137221b);
            } else {
                if (z14) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                }
                this.f137227A = null;
            }
            this.f137228B = c1689f0M5656u.m5673p(C1533R.styleable.MenuItem_contentDescription);
            this.f137229C = c1689f0M5656u.m5673p(C1533R.styleable.MenuItem_tooltipText);
            if (c1689f0M5656u.m5676s(C1533R.styleable.MenuItem_iconTintMode)) {
                this.f137231E = C1709r.m5827e(c1689f0M5656u.m5668k(C1533R.styleable.MenuItem_iconTintMode, -1), this.f137231E);
            } else {
                this.f137231E = null;
            }
            if (c1689f0M5656u.m5676s(C1533R.styleable.MenuItem_iconTint)) {
                this.f137230D = c1689f0M5656u.m5660c(C1533R.styleable.MenuItem_iconTint);
            } else {
                this.f137230D = null;
            }
            c1689f0M5656u.m5678x();
            this.f137240h = false;
        }

        /* renamed from: h */
        public void m107197h() {
            this.f137234b = 0;
            this.f137235c = 0;
            this.f137236d = 0;
            this.f137237e = 0;
            this.f137238f = true;
            this.f137239g = true;
        }

        /* renamed from: i */
        public final void m107198i(MenuItem menuItem) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            boolean z14 = false;
            menuItem.setChecked(this.f137251s).setVisible(this.f137252t).setEnabled(this.f137253u).setCheckable(this.f137250r >= 1).setTitleCondensed(this.f137244l).setIcon(this.f137245m);
            int i14 = this.f137254v;
            if (i14 >= 0) {
                menuItem.setShowAsAction(i14);
            }
            if (this.f137258z != null) {
                if (C35850g.this.f137222c.isRestricted()) {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
                menuItem.setOnMenuItemClickListener(new a(C35850g.this.m107188b(), this.f137258z));
            }
            if (this.f137250r >= 2) {
                if (menuItem instanceof C1596g) {
                    ((C1596g) menuItem).m5304t(true);
                } else if (menuItem instanceof MenuItemWrapperICS) {
                    ((MenuItemWrapperICS) menuItem).m5166h(true);
                }
            }
            String str = this.f137256x;
            if (str != null) {
                menuItem.setActionView((View) m107194e(str, C35850g.f137218e, C35850g.this.f137220a));
                z14 = true;
            }
            int i15 = this.f137255w;
            if (i15 > 0) {
                if (z14) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
                } else {
                    menuItem.setActionView(i15);
                }
            }
            AbstractC46017b abstractC46017b = this.f137227A;
            if (abstractC46017b != null) {
                C46018b0.m144933a(menuItem, abstractC46017b);
            }
            C46018b0.m144935c(menuItem, this.f137228B);
            C46018b0.m144939g(menuItem, this.f137229C);
            C46018b0.m144934b(menuItem, this.f137246n, this.f137247o);
            C46018b0.m144938f(menuItem, this.f137248p, this.f137249q);
            PorterDuff.Mode mode = this.f137231E;
            if (mode != null) {
                C46018b0.m144937e(menuItem, mode);
            }
            ColorStateList colorStateList = this.f137230D;
            if (colorStateList != null) {
                C46018b0.m144936d(menuItem, colorStateList);
            }
        }
    }

    static {
        Class<?>[] clsArr = {Context.class};
        f137218e = clsArr;
        f137219f = clsArr;
    }

    public C35850g(Context context) {
        super(context);
        this.f137222c = context;
        Object[] objArr = {context};
        this.f137220a = objArr;
        this.f137221b = objArr;
    }

    /* renamed from: a */
    public final Object m107187a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? m107187a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    /* renamed from: b */
    public Object m107188b() {
        if (this.f137223d == null) {
            this.f137223d = m107187a(this.f137222c);
        }
        return this.f137223d;
    }

    /* renamed from: c */
    public final void m107189c(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        b bVar = new b(menu);
        int eventType = xmlPullParser.getEventType();
        while (true) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (!name.equals("menu")) {
                    throw new RuntimeException("Expecting menu, got " + name);
                }
                eventType = xmlPullParser.next();
            } else {
                eventType = xmlPullParser.next();
                if (eventType == 1) {
                    break;
                }
            }
        }
        boolean z14 = false;
        boolean z15 = false;
        String str = null;
        while (!z14) {
            if (eventType == 1) {
                throw new RuntimeException("Unexpected end of document");
            }
            if (eventType != 2) {
                if (eventType == 3) {
                    String name2 = xmlPullParser.getName();
                    if (z15 && name2.equals(str)) {
                        z15 = false;
                        str = null;
                    } else if (name2.equals("group")) {
                        bVar.m107197h();
                    } else if (name2.equals("item")) {
                        if (!bVar.m107193d()) {
                            AbstractC46017b abstractC46017b = bVar.f137227A;
                            if (abstractC46017b == null || !abstractC46017b.mo5169a()) {
                                bVar.m107190a();
                            } else {
                                bVar.m107191b();
                            }
                        }
                    } else if (name2.equals("menu")) {
                        z14 = true;
                    }
                }
            } else if (!z15) {
                String name3 = xmlPullParser.getName();
                if (name3.equals("group")) {
                    bVar.m107195f(attributeSet);
                } else if (name3.equals("item")) {
                    bVar.m107196g(attributeSet);
                } else if (name3.equals("menu")) {
                    m107189c(xmlPullParser, attributeSet, bVar.m107191b());
                } else {
                    str = name3;
                    z15 = true;
                }
            }
            eventType = xmlPullParser.next();
        }
    }

    @Override // android.view.MenuInflater
    public void inflate(int i14, Menu menu) {
        if (!(menu instanceof InterfaceMenuC26305a)) {
            super.inflate(i14, menu);
            return;
        }
        XmlResourceParser layout = null;
        boolean z14 = false;
        try {
            try {
                layout = this.f137222c.getResources().getLayout(i14);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(layout);
                if (menu instanceof C1594e) {
                    C1594e c1594e = (C1594e) menu;
                    if (c1594e.m5230F()) {
                        c1594e.m5260e0();
                        z14 = true;
                    }
                }
                m107189c(layout, attributeSetAsAttributeSet, menu);
                if (z14) {
                    ((C1594e) menu).m5258d0();
                }
                if (layout != null) {
                    layout.close();
                }
            } catch (IOException e14) {
                throw new InflateException("Error inflating menu XML", e14);
            } catch (XmlPullParserException e15) {
                throw new InflateException("Error inflating menu XML", e15);
            }
        } catch (Throwable th4) {
            if (z14) {
                ((C1594e) menu).m5258d0();
            }
            if (layout != null) {
                layout.close();
            }
            throw th4;
        }
    }
}
