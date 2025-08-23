package p499p;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.LocaleList;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.core.app.C3736f;
import java.util.ArrayList;
import p005a3.C0149a;
import p499p.C59130a;

/* compiled from: CustomTabsIntent.java */
/* renamed from: p.d */
/* loaded from: classes.dex */
public final class C59133d {

    /* renamed from: a */
    @NonNull
    public final Intent f235130a;

    /* renamed from: b */
    public final Bundle f235131b;

    /* compiled from: CustomTabsIntent.java */
    /* renamed from: p.d$a */
    public static class a {
        /* renamed from: a */
        public static String m185041a() {
            LocaleList adjustedDefault = LocaleList.getAdjustedDefault();
            if (adjustedDefault.size() > 0) {
                return adjustedDefault.get(0).toLanguageTag();
            }
            return null;
        }
    }

    public C59133d(@NonNull Intent intent, Bundle bundle) {
        this.f235130a = intent;
        this.f235131b = bundle;
    }

    /* renamed from: a */
    public void m185040a(@NonNull Context context, @NonNull Uri uri) {
        this.f235130a.setData(uri);
        C0149a.startActivity(context, this.f235130a, this.f235131b);
    }

    /* compiled from: CustomTabsIntent.java */
    /* renamed from: p.d$b */
    public static final class b {

        /* renamed from: c */
        public ArrayList<Bundle> f235134c;

        /* renamed from: d */
        public Bundle f235135d;

        /* renamed from: e */
        public ArrayList<Bundle> f235136e;

        /* renamed from: f */
        public SparseArray<Bundle> f235137f;

        /* renamed from: g */
        public Bundle f235138g;

        /* renamed from: a */
        public final Intent f235132a = new Intent("android.intent.action.VIEW");

        /* renamed from: b */
        public final C59130a.a f235133b = new C59130a.a();

        /* renamed from: h */
        public int f235139h = 0;

        /* renamed from: i */
        public boolean f235140i = true;

        public b() {
        }

        @NonNull
        @Deprecated
        /* renamed from: a */
        public b m185042a() {
            m185047f(1);
            return this;
        }

        @NonNull
        /* renamed from: b */
        public C59133d m185043b() {
            if (!this.f235132a.hasExtra("android.support.customtabs.extra.SESSION")) {
                m185046e(null, null);
            }
            ArrayList<Bundle> arrayList = this.f235134c;
            if (arrayList != null) {
                this.f235132a.putParcelableArrayListExtra("android.support.customtabs.extra.MENU_ITEMS", arrayList);
            }
            ArrayList<Bundle> arrayList2 = this.f235136e;
            if (arrayList2 != null) {
                this.f235132a.putParcelableArrayListExtra("android.support.customtabs.extra.TOOLBAR_ITEMS", arrayList2);
            }
            this.f235132a.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", this.f235140i);
            this.f235132a.putExtras(this.f235133b.m185033a().m185032a());
            Bundle bundle = this.f235138g;
            if (bundle != null) {
                this.f235132a.putExtras(bundle);
            }
            if (this.f235137f != null) {
                Bundle bundle2 = new Bundle();
                bundle2.putSparseParcelableArray("androidx.browser.customtabs.extra.COLOR_SCHEME_PARAMS", this.f235137f);
                this.f235132a.putExtras(bundle2);
            }
            this.f235132a.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", this.f235139h);
            m185044c();
            return new C59133d(this.f235132a, this.f235135d);
        }

        /* renamed from: c */
        public final void m185044c() {
            String strM185041a = a.m185041a();
            if (TextUtils.isEmpty(strM185041a)) {
                return;
            }
            Bundle bundleExtra = this.f235132a.hasExtra("com.android.browser.headers") ? this.f235132a.getBundleExtra("com.android.browser.headers") : new Bundle();
            if (bundleExtra.containsKey("Accept-Language")) {
                return;
            }
            bundleExtra.putString("Accept-Language", strM185041a);
            this.f235132a.putExtra("com.android.browser.headers", bundleExtra);
        }

        @NonNull
        /* renamed from: d */
        public b m185045d(@NonNull C59135f c59135f) {
            this.f235132a.setPackage(c59135f.m185053d().getPackageName());
            m185046e(c59135f.m185052c(), c59135f.m185054e());
            return this;
        }

        /* renamed from: e */
        public final void m185046e(IBinder iBinder, PendingIntent pendingIntent) {
            Bundle bundle = new Bundle();
            C3736f.m16246b(bundle, "android.support.customtabs.extra.SESSION", iBinder);
            if (pendingIntent != null) {
                bundle.putParcelable("android.support.customtabs.extra.SESSION_ID", pendingIntent);
            }
            this.f235132a.putExtras(bundle);
        }

        @NonNull
        /* renamed from: f */
        public b m185047f(int i14) {
            if (i14 < 0 || i14 > 2) {
                throw new IllegalArgumentException("Invalid value for the shareState argument");
            }
            this.f235139h = i14;
            if (i14 == 1) {
                this.f235132a.putExtra("android.support.customtabs.extra.SHARE_MENU_ITEM", true);
                return this;
            }
            if (i14 == 2) {
                this.f235132a.putExtra("android.support.customtabs.extra.SHARE_MENU_ITEM", false);
                return this;
            }
            this.f235132a.removeExtra("android.support.customtabs.extra.SHARE_MENU_ITEM");
            return this;
        }

        @NonNull
        /* renamed from: g */
        public b m185048g(boolean z14) {
            this.f235132a.putExtra("android.support.customtabs.extra.TITLE_VISIBILITY", z14 ? 1 : 0);
            return this;
        }

        public b(C59135f c59135f) {
            if (c59135f != null) {
                m185045d(c59135f);
            }
        }
    }
}
