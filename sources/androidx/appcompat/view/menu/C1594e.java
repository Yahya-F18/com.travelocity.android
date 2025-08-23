package androidx.appcompat.view.menu;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import okhttp3.internal.http2.Settings;
import p005a3.C0149a;
import p228f3.InterfaceMenuC26305a;
import p423m3.AbstractC46017b;

/* compiled from: MenuBuilder.java */
/* renamed from: androidx.appcompat.view.menu.e */
/* loaded from: classes.dex */
public class C1594e implements InterfaceMenuC26305a {

    /* renamed from: A */
    public static final int[] f7763A = {1, 4, 5, 3, 2, 0};

    /* renamed from: a */
    public final Context f7764a;

    /* renamed from: b */
    public final Resources f7765b;

    /* renamed from: c */
    public boolean f7766c;

    /* renamed from: d */
    public boolean f7767d;

    /* renamed from: e */
    public a f7768e;

    /* renamed from: m */
    public ContextMenu.ContextMenuInfo f7776m;

    /* renamed from: n */
    public CharSequence f7777n;

    /* renamed from: o */
    public Drawable f7778o;

    /* renamed from: p */
    public View f7779p;

    /* renamed from: x */
    public C1596g f7787x;

    /* renamed from: z */
    public boolean f7789z;

    /* renamed from: l */
    public int f7775l = 0;

    /* renamed from: q */
    public boolean f7780q = false;

    /* renamed from: r */
    public boolean f7781r = false;

    /* renamed from: s */
    public boolean f7782s = false;

    /* renamed from: t */
    public boolean f7783t = false;

    /* renamed from: u */
    public boolean f7784u = false;

    /* renamed from: v */
    public ArrayList<C1596g> f7785v = new ArrayList<>();

    /* renamed from: w */
    public CopyOnWriteArrayList<WeakReference<InterfaceC1598i>> f7786w = new CopyOnWriteArrayList<>();

    /* renamed from: y */
    public boolean f7788y = false;

    /* renamed from: f */
    public ArrayList<C1596g> f7769f = new ArrayList<>();

    /* renamed from: g */
    public ArrayList<C1596g> f7770g = new ArrayList<>();

    /* renamed from: h */
    public boolean f7771h = true;

    /* renamed from: i */
    public ArrayList<C1596g> f7772i = new ArrayList<>();

    /* renamed from: j */
    public ArrayList<C1596g> f7773j = new ArrayList<>();

    /* renamed from: k */
    public boolean f7774k = true;

    /* compiled from: MenuBuilder.java */
    /* renamed from: androidx.appcompat.view.menu.e$a */
    public interface a {
        /* renamed from: a */
        boolean mo4912a(@NonNull C1594e c1594e, @NonNull MenuItem menuItem);

        /* renamed from: b */
        void mo4915b(@NonNull C1594e c1594e);
    }

    /* compiled from: MenuBuilder.java */
    /* renamed from: androidx.appcompat.view.menu.e$b */
    public interface b {
        /* renamed from: b */
        boolean mo5159b(C1596g c1596g);
    }

    public C1594e(Context context) {
        this.f7764a = context;
        this.f7765b = context.getResources();
        m5256c0(true);
    }

    /* renamed from: B */
    public static int m5224B(int i14) {
        int i15 = ((-65536) & i14) >> 16;
        if (i15 >= 0) {
            int[] iArr = f7763A;
            if (i15 < iArr.length) {
                return (i14 & Settings.DEFAULT_INITIAL_WINDOW_SIZE) | (iArr[i15] << 16);
            }
        }
        throw new IllegalArgumentException("order does not contain a valid category.");
    }

    /* renamed from: n */
    public static int m5225n(ArrayList<C1596g> arrayList, int i14) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size).m5290f() <= i14) {
                return size + 1;
            }
        }
        return 0;
    }

    /* renamed from: A */
    public boolean m5226A() {
        return this.f7783t;
    }

    /* renamed from: C */
    public Resources m5227C() {
        return this.f7765b;
    }

    @NonNull
    /* renamed from: E */
    public ArrayList<C1596g> m5229E() {
        if (!this.f7771h) {
            return this.f7770g;
        }
        this.f7770g.clear();
        int size = this.f7769f.size();
        for (int i14 = 0; i14 < size; i14++) {
            C1596g c1596g = this.f7769f.get(i14);
            if (c1596g.isVisible()) {
                this.f7770g.add(c1596g);
            }
        }
        this.f7771h = false;
        this.f7774k = true;
        return this.f7770g;
    }

    /* renamed from: F */
    public boolean m5230F() {
        return !this.f7780q;
    }

    /* renamed from: G */
    public boolean mo5231G() {
        return this.f7788y;
    }

    /* renamed from: H */
    public boolean mo5232H() {
        return this.f7766c;
    }

    /* renamed from: I */
    public boolean mo5233I() {
        return this.f7767d;
    }

    /* renamed from: J */
    public void m5234J(C1596g c1596g) {
        this.f7774k = true;
        m5236L(true);
    }

    /* renamed from: K */
    public void m5235K(C1596g c1596g) {
        this.f7771h = true;
        m5236L(true);
    }

    /* renamed from: L */
    public void m5236L(boolean z14) {
        if (this.f7780q) {
            this.f7781r = true;
            if (z14) {
                this.f7782s = true;
                return;
            }
            return;
        }
        if (z14) {
            this.f7771h = true;
            this.f7774k = true;
        }
        m5264i(z14);
    }

    /* renamed from: M */
    public boolean m5237M(MenuItem menuItem, int i14) {
        return m5238N(menuItem, null, i14);
    }

    /* renamed from: N */
    public boolean m5238N(MenuItem menuItem, InterfaceC1598i interfaceC1598i, int i14) {
        C1596g c1596g = (C1596g) menuItem;
        if (c1596g == null || !c1596g.isEnabled()) {
            return false;
        }
        boolean zM5295k = c1596g.m5295k();
        AbstractC46017b abstractC46017bMo5287b = c1596g.mo5287b();
        boolean z14 = abstractC46017bMo5287b != null && abstractC46017bMo5287b.mo5169a();
        if (c1596g.m5294j()) {
            boolean zExpandActionView = c1596g.expandActionView() | zM5295k;
            if (zExpandActionView) {
                m5259e(true);
            }
            return zExpandActionView;
        }
        if (!c1596g.hasSubMenu() && !z14) {
            if ((i14 & 1) == 0) {
                m5259e(true);
            }
            return zM5295k;
        }
        if ((i14 & 4) == 0) {
            m5259e(false);
        }
        if (!c1596g.hasSubMenu()) {
            c1596g.m5308x(new SubMenuC1601l(m5275u(), this, c1596g));
        }
        SubMenuC1601l subMenuC1601l = (SubMenuC1601l) c1596g.getSubMenu();
        if (z14) {
            abstractC46017bMo5287b.mo5174f(subMenuC1601l);
        }
        boolean zM5265j = m5265j(subMenuC1601l, interfaceC1598i) | zM5295k;
        if (!zM5265j) {
            m5259e(true);
        }
        return zM5265j;
    }

    /* renamed from: O */
    public final void m5239O(int i14, boolean z14) {
        if (i14 < 0 || i14 >= this.f7769f.size()) {
            return;
        }
        this.f7769f.remove(i14);
        if (z14) {
            m5236L(true);
        }
    }

    /* renamed from: P */
    public void m5240P(InterfaceC1598i interfaceC1598i) {
        Iterator<WeakReference<InterfaceC1598i>> it = this.f7786w.iterator();
        while (it.hasNext()) {
            WeakReference<InterfaceC1598i> next = it.next();
            InterfaceC1598i interfaceC1598i2 = next.get();
            if (interfaceC1598i2 == null || interfaceC1598i2 == interfaceC1598i) {
                this.f7786w.remove(next);
            }
        }
    }

    /* renamed from: Q */
    public void m5241Q(Bundle bundle) {
        MenuItem menuItemFindItem;
        if (bundle == null) {
            return;
        }
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(mo5274t());
        int size = size();
        for (int i14 = 0; i14 < size; i14++) {
            MenuItem item = getItem(i14);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                actionView.restoreHierarchyState(sparseParcelableArray);
            }
            if (item.hasSubMenu()) {
                ((SubMenuC1601l) item.getSubMenu()).m5241Q(bundle);
            }
        }
        int i15 = bundle.getInt("android:menu:expandedactionview");
        if (i15 <= 0 || (menuItemFindItem = findItem(i15)) == null) {
            return;
        }
        menuItemFindItem.expandActionView();
    }

    /* renamed from: R */
    public void m5242R(Bundle bundle) {
        int size = size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i14 = 0; i14 < size; i14++) {
            MenuItem item = getItem(i14);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt("android:menu:expandedactionview", item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((SubMenuC1601l) item.getSubMenu()).m5242R(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(mo5274t(), sparseArray);
        }
    }

    /* renamed from: S */
    public void mo5243S(a aVar) {
        this.f7768e = aVar;
    }

    /* renamed from: T */
    public C1594e m5244T(int i14) {
        this.f7775l = i14;
        return this;
    }

    /* renamed from: U */
    public void m5245U(MenuItem menuItem) {
        int groupId = menuItem.getGroupId();
        int size = this.f7769f.size();
        m5260e0();
        for (int i14 = 0; i14 < size; i14++) {
            C1596g c1596g = this.f7769f.get(i14);
            if (c1596g.getGroupId() == groupId && c1596g.m5297m() && c1596g.isCheckable()) {
                c1596g.m5303s(c1596g == menuItem);
            }
        }
        m5258d0();
    }

    /* renamed from: V */
    public C1594e m5246V(int i14) {
        m5248X(0, null, i14, null, null);
        return this;
    }

    /* renamed from: W */
    public C1594e m5247W(Drawable drawable) {
        m5248X(0, null, 0, drawable, null);
        return this;
    }

    /* renamed from: X */
    public final void m5248X(int i14, CharSequence charSequence, int i15, Drawable drawable, View view) {
        Resources resourcesM5227C = m5227C();
        if (view != null) {
            this.f7779p = view;
            this.f7777n = null;
            this.f7778o = null;
        } else {
            if (i14 > 0) {
                this.f7777n = resourcesM5227C.getText(i14);
            } else if (charSequence != null) {
                this.f7777n = charSequence;
            }
            if (i15 > 0) {
                this.f7778o = C0149a.getDrawable(m5275u(), i15);
            } else if (drawable != null) {
                this.f7778o = drawable;
            }
            this.f7779p = null;
        }
        m5236L(false);
    }

    /* renamed from: Y */
    public C1594e m5249Y(int i14) {
        m5248X(i14, null, 0, null, null);
        return this;
    }

    /* renamed from: Z */
    public C1594e m5250Z(CharSequence charSequence) {
        m5248X(0, charSequence, 0, null, null);
        return this;
    }

    /* renamed from: a */
    public MenuItem m5251a(int i14, int i15, int i16, CharSequence charSequence) {
        int iM5224B = m5224B(i16);
        C1596g c1596gM5262g = m5262g(i14, i15, i16, iM5224B, charSequence, this.f7775l);
        ContextMenu.ContextMenuInfo contextMenuInfo = this.f7776m;
        if (contextMenuInfo != null) {
            c1596gM5262g.m5306v(contextMenuInfo);
        }
        ArrayList<C1596g> arrayList = this.f7769f;
        arrayList.add(m5225n(arrayList, iM5224B), c1596gM5262g);
        m5236L(true);
        return c1596gM5262g;
    }

    /* renamed from: a0 */
    public C1594e m5252a0(View view) {
        m5248X(0, null, 0, null, view);
        return this;
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return m5251a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i14, int i15, int i16, ComponentName componentName, Intent[] intentArr, Intent intent, int i17, MenuItem[] menuItemArr) {
        int i18;
        PackageManager packageManager = this.f7764a.getPackageManager();
        List<ResolveInfo> listQueryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = listQueryIntentActivityOptions != null ? listQueryIntentActivityOptions.size() : 0;
        if ((i17 & 1) == 0) {
            removeGroup(i14);
        }
        for (int i19 = 0; i19 < size; i19++) {
            ResolveInfo resolveInfo = listQueryIntentActivityOptions.get(i19);
            int i24 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i24 < 0 ? intent : intentArr[i24]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            MenuItem intent3 = add(i14, i15, i16, resolveInfo.loadLabel(packageManager)).setIcon(resolveInfo.loadIcon(packageManager)).setIntent(intent2);
            if (menuItemArr != null && (i18 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i18] = intent3;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    /* renamed from: b */
    public void m5253b(InterfaceC1598i interfaceC1598i) {
        m5255c(interfaceC1598i, this.f7764a);
    }

    /* renamed from: b0 */
    public void m5254b0(boolean z14) {
        this.f7789z = z14;
    }

    /* renamed from: c */
    public void m5255c(InterfaceC1598i interfaceC1598i, Context context) {
        this.f7786w.add(new WeakReference<>(interfaceC1598i));
        interfaceC1598i.mo5183h(context, this);
        this.f7774k = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* renamed from: c0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m5256c0(boolean r3) {
        /*
            r2 = this;
            if (r3 == 0) goto L1c
            android.content.res.Resources r3 = r2.f7765b
            android.content.res.Configuration r3 = r3.getConfiguration()
            int r3 = r3.keyboard
            r0 = 1
            if (r3 == r0) goto L1c
            android.content.Context r3 = r2.f7764a
            android.view.ViewConfiguration r3 = android.view.ViewConfiguration.get(r3)
            android.content.Context r1 = r2.f7764a
            boolean r3 = p423m3.C46039g1.m145277j(r3, r1)
            if (r3 == 0) goto L1c
            goto L1d
        L1c:
            r0 = 0
        L1d:
            r2.f7767d = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.menu.C1594e.m5256c0(boolean):void");
    }

    @Override // android.view.Menu
    public void clear() {
        C1596g c1596g = this.f7787x;
        if (c1596g != null) {
            mo5261f(c1596g);
        }
        this.f7769f.clear();
        m5236L(true);
    }

    public void clearHeader() {
        this.f7778o = null;
        this.f7777n = null;
        this.f7779p = null;
        m5236L(false);
    }

    @Override // android.view.Menu
    public void close() {
        m5259e(true);
    }

    /* renamed from: d */
    public void m5257d() {
        a aVar = this.f7768e;
        if (aVar != null) {
            aVar.mo4915b(this);
        }
    }

    /* renamed from: d0 */
    public void m5258d0() {
        this.f7780q = false;
        if (this.f7781r) {
            this.f7781r = false;
            m5236L(this.f7782s);
        }
    }

    /* renamed from: e */
    public final void m5259e(boolean z14) {
        if (this.f7784u) {
            return;
        }
        this.f7784u = true;
        Iterator<WeakReference<InterfaceC1598i>> it = this.f7786w.iterator();
        while (it.hasNext()) {
            WeakReference<InterfaceC1598i> next = it.next();
            InterfaceC1598i interfaceC1598i = next.get();
            if (interfaceC1598i == null) {
                this.f7786w.remove(next);
            } else {
                interfaceC1598i.mo5178b(this, z14);
            }
        }
        this.f7784u = false;
    }

    /* renamed from: e0 */
    public void m5260e0() {
        if (this.f7780q) {
            return;
        }
        this.f7780q = true;
        this.f7781r = false;
        this.f7782s = false;
    }

    /* renamed from: f */
    public boolean mo5261f(C1596g c1596g) {
        boolean zMo5182g = false;
        if (!this.f7786w.isEmpty() && this.f7787x == c1596g) {
            m5260e0();
            Iterator<WeakReference<InterfaceC1598i>> it = this.f7786w.iterator();
            while (it.hasNext()) {
                WeakReference<InterfaceC1598i> next = it.next();
                InterfaceC1598i interfaceC1598i = next.get();
                if (interfaceC1598i == null) {
                    this.f7786w.remove(next);
                } else {
                    zMo5182g = interfaceC1598i.mo5182g(this, c1596g);
                    if (zMo5182g) {
                        break;
                    }
                }
            }
            m5258d0();
            if (zMo5182g) {
                this.f7787x = null;
            }
        }
        return zMo5182g;
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i14) {
        MenuItem menuItemFindItem;
        int size = size();
        for (int i15 = 0; i15 < size; i15++) {
            C1596g c1596g = this.f7769f.get(i15);
            if (c1596g.getItemId() == i14) {
                return c1596g;
            }
            if (c1596g.hasSubMenu() && (menuItemFindItem = c1596g.getSubMenu().findItem(i14)) != null) {
                return menuItemFindItem;
            }
        }
        return null;
    }

    /* renamed from: g */
    public final C1596g m5262g(int i14, int i15, int i16, int i17, CharSequence charSequence, int i18) {
        return new C1596g(this, i14, i15, i16, i17, charSequence, i18);
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i14) {
        return this.f7769f.get(i14);
    }

    /* renamed from: h */
    public boolean mo5263h(@NonNull C1594e c1594e, @NonNull MenuItem menuItem) {
        a aVar = this.f7768e;
        return aVar != null && aVar.mo4912a(c1594e, menuItem);
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        if (this.f7789z) {
            return true;
        }
        int size = size();
        for (int i14 = 0; i14 < size; i14++) {
            if (this.f7769f.get(i14).isVisible()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: i */
    public final void m5264i(boolean z14) {
        if (this.f7786w.isEmpty()) {
            return;
        }
        m5260e0();
        Iterator<WeakReference<InterfaceC1598i>> it = this.f7786w.iterator();
        while (it.hasNext()) {
            WeakReference<InterfaceC1598i> next = it.next();
            InterfaceC1598i interfaceC1598i = next.get();
            if (interfaceC1598i == null) {
                this.f7786w.remove(next);
            } else {
                interfaceC1598i.mo5181e(z14);
            }
        }
        m5258d0();
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i14, KeyEvent keyEvent) {
        return m5270p(i14, keyEvent) != null;
    }

    /* renamed from: j */
    public final boolean m5265j(SubMenuC1601l subMenuC1601l, InterfaceC1598i interfaceC1598i) {
        if (this.f7786w.isEmpty()) {
            return false;
        }
        boolean zMo5185j = interfaceC1598i != null ? interfaceC1598i.mo5185j(subMenuC1601l) : false;
        Iterator<WeakReference<InterfaceC1598i>> it = this.f7786w.iterator();
        while (it.hasNext()) {
            WeakReference<InterfaceC1598i> next = it.next();
            InterfaceC1598i interfaceC1598i2 = next.get();
            if (interfaceC1598i2 == null) {
                this.f7786w.remove(next);
            } else if (!zMo5185j) {
                zMo5185j = interfaceC1598i2.mo5185j(subMenuC1601l);
            }
        }
        return zMo5185j;
    }

    /* renamed from: k */
    public boolean mo5266k(C1596g c1596g) {
        boolean zMo5180d = false;
        if (this.f7786w.isEmpty()) {
            return false;
        }
        m5260e0();
        Iterator<WeakReference<InterfaceC1598i>> it = this.f7786w.iterator();
        while (it.hasNext()) {
            WeakReference<InterfaceC1598i> next = it.next();
            InterfaceC1598i interfaceC1598i = next.get();
            if (interfaceC1598i == null) {
                this.f7786w.remove(next);
            } else {
                zMo5180d = interfaceC1598i.mo5180d(this, c1596g);
                if (zMo5180d) {
                    break;
                }
            }
        }
        m5258d0();
        if (zMo5180d) {
            this.f7787x = c1596g;
        }
        return zMo5180d;
    }

    /* renamed from: l */
    public int m5267l(int i14) {
        return m5268m(i14, 0);
    }

    /* renamed from: m */
    public int m5268m(int i14, int i15) {
        int size = size();
        if (i15 < 0) {
            i15 = 0;
        }
        while (i15 < size) {
            if (this.f7769f.get(i15).getGroupId() == i14) {
                return i15;
            }
            i15++;
        }
        return -1;
    }

    /* renamed from: o */
    public int m5269o(int i14) {
        int size = size();
        for (int i15 = 0; i15 < size; i15++) {
            if (this.f7769f.get(i15).getItemId() == i14) {
                return i15;
            }
        }
        return -1;
    }

    /* renamed from: p */
    public C1596g m5270p(int i14, KeyEvent keyEvent) {
        ArrayList<C1596g> arrayList = this.f7785v;
        arrayList.clear();
        m5271q(arrayList, i14, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return arrayList.get(0);
        }
        boolean zMo5232H = mo5232H();
        for (int i15 = 0; i15 < size; i15++) {
            C1596g c1596g = arrayList.get(i15);
            char alphabeticShortcut = zMo5232H ? c1596g.getAlphabeticShortcut() : c1596g.getNumericShortcut();
            char[] cArr = keyData.meta;
            if ((alphabeticShortcut == cArr[0] && (metaState & 2) == 0) || ((alphabeticShortcut == cArr[2] && (metaState & 2) != 0) || (zMo5232H && alphabeticShortcut == '\b' && i14 == 67))) {
                return c1596g;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i14, int i15) {
        return m5237M(findItem(i14), i15);
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i14, KeyEvent keyEvent, int i15) {
        C1596g c1596gM5270p = m5270p(i14, keyEvent);
        boolean zM5237M = c1596gM5270p != null ? m5237M(c1596gM5270p, i15) : false;
        if ((i15 & 2) != 0) {
            m5259e(true);
        }
        return zM5237M;
    }

    /* renamed from: q */
    public void m5271q(List<C1596g> list, int i14, KeyEvent keyEvent) {
        boolean zMo5232H = mo5232H();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i14 == 67) {
            int size = this.f7769f.size();
            for (int i15 = 0; i15 < size; i15++) {
                C1596g c1596g = this.f7769f.get(i15);
                if (c1596g.hasSubMenu()) {
                    ((C1594e) c1596g.getSubMenu()).m5271q(list, i14, keyEvent);
                }
                char alphabeticShortcut = zMo5232H ? c1596g.getAlphabeticShortcut() : c1596g.getNumericShortcut();
                if ((modifiers & 69647) == ((zMo5232H ? c1596g.getAlphabeticModifiers() : c1596g.getNumericModifiers()) & 69647) && alphabeticShortcut != 0) {
                    char[] cArr = keyData.meta;
                    if ((alphabeticShortcut == cArr[0] || alphabeticShortcut == cArr[2] || (zMo5232H && alphabeticShortcut == '\b' && i14 == 67)) && c1596g.isEnabled()) {
                        list.add(c1596g);
                    }
                }
            }
        }
    }

    /* renamed from: r */
    public void m5272r() {
        ArrayList<C1596g> arrayListM5229E = m5229E();
        if (this.f7774k) {
            Iterator<WeakReference<InterfaceC1598i>> it = this.f7786w.iterator();
            boolean zMo5201f = false;
            while (it.hasNext()) {
                WeakReference<InterfaceC1598i> next = it.next();
                InterfaceC1598i interfaceC1598i = next.get();
                if (interfaceC1598i == null) {
                    this.f7786w.remove(next);
                } else {
                    zMo5201f |= interfaceC1598i.mo5201f();
                }
            }
            if (zMo5201f) {
                this.f7772i.clear();
                this.f7773j.clear();
                int size = arrayListM5229E.size();
                for (int i14 = 0; i14 < size; i14++) {
                    C1596g c1596g = arrayListM5229E.get(i14);
                    if (c1596g.m5296l()) {
                        this.f7772i.add(c1596g);
                    } else {
                        this.f7773j.add(c1596g);
                    }
                }
            } else {
                this.f7772i.clear();
                this.f7773j.clear();
                this.f7773j.addAll(m5229E());
            }
            this.f7774k = false;
        }
    }

    @Override // android.view.Menu
    public void removeGroup(int i14) {
        int iM5267l = m5267l(i14);
        if (iM5267l >= 0) {
            int size = this.f7769f.size() - iM5267l;
            int i15 = 0;
            while (true) {
                int i16 = i15 + 1;
                if (i15 >= size || this.f7769f.get(iM5267l).getGroupId() != i14) {
                    break;
                }
                m5239O(iM5267l, false);
                i15 = i16;
            }
            m5236L(true);
        }
    }

    @Override // android.view.Menu
    public void removeItem(int i14) {
        m5239O(m5269o(i14), true);
    }

    /* renamed from: s */
    public ArrayList<C1596g> m5273s() {
        m5272r();
        return this.f7772i;
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i14, boolean z14, boolean z15) {
        int size = this.f7769f.size();
        for (int i15 = 0; i15 < size; i15++) {
            C1596g c1596g = this.f7769f.get(i15);
            if (c1596g.getGroupId() == i14) {
                c1596g.m5304t(z15);
                c1596g.setCheckable(z14);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z14) {
        this.f7788y = z14;
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i14, boolean z14) {
        int size = this.f7769f.size();
        for (int i15 = 0; i15 < size; i15++) {
            C1596g c1596g = this.f7769f.get(i15);
            if (c1596g.getGroupId() == i14) {
                c1596g.setEnabled(z14);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i14, boolean z14) {
        int size = this.f7769f.size();
        boolean z15 = false;
        for (int i15 = 0; i15 < size; i15++) {
            C1596g c1596g = this.f7769f.get(i15);
            if (c1596g.getGroupId() == i14 && c1596g.m5309y(z14)) {
                z15 = true;
            }
        }
        if (z15) {
            m5236L(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z14) {
        this.f7766c = z14;
        m5236L(false);
    }

    @Override // android.view.Menu
    public int size() {
        return this.f7769f.size();
    }

    /* renamed from: t */
    public String mo5274t() {
        return "android:menu:actionviewstates";
    }

    /* renamed from: u */
    public Context m5275u() {
        return this.f7764a;
    }

    /* renamed from: v */
    public C1596g m5276v() {
        return this.f7787x;
    }

    /* renamed from: w */
    public Drawable m5277w() {
        return this.f7778o;
    }

    /* renamed from: x */
    public CharSequence m5278x() {
        return this.f7777n;
    }

    /* renamed from: y */
    public View m5279y() {
        return this.f7779p;
    }

    /* renamed from: z */
    public ArrayList<C1596g> m5280z() {
        m5272r();
        return this.f7773j;
    }

    @Override // android.view.Menu
    public MenuItem add(int i14) {
        return m5251a(0, 0, 0, this.f7765b.getString(i14));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i14) {
        return addSubMenu(0, 0, 0, this.f7765b.getString(i14));
    }

    @Override // android.view.Menu
    public MenuItem add(int i14, int i15, int i16, CharSequence charSequence) {
        return m5251a(i14, i15, i16, charSequence);
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i14, int i15, int i16, CharSequence charSequence) {
        C1596g c1596g = (C1596g) m5251a(i14, i15, i16, charSequence);
        SubMenuC1601l subMenuC1601l = new SubMenuC1601l(this.f7764a, this, c1596g);
        c1596g.m5308x(subMenuC1601l);
        return subMenuC1601l;
    }

    @Override // android.view.Menu
    public MenuItem add(int i14, int i15, int i16, int i17) {
        return m5251a(i14, i15, i16, this.f7765b.getString(i17));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i14, int i15, int i16, int i17) {
        return addSubMenu(i14, i15, i16, this.f7765b.getString(i17));
    }

    /* renamed from: D */
    public C1594e mo5228D() {
        return this;
    }
}
