package mo3;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import do3.InterfaceC22839c;
import p005a3.C0149a;

/* compiled from: DataCollectionConfigStorage.java */
/* renamed from: mo3.a */
/* loaded from: classes10.dex */
public class C52682a {

    /* renamed from: a */
    public final Context f210895a;

    /* renamed from: b */
    public final SharedPreferences f210896b;

    /* renamed from: c */
    public final InterfaceC22839c f210897c;

    /* renamed from: d */
    public boolean f210898d;

    public C52682a(Context context, String str, InterfaceC22839c interfaceC22839c) {
        Context contextM165528a = m165528a(context);
        this.f210895a = contextM165528a;
        this.f210896b = contextM165528a.getSharedPreferences("com.google.firebase.common.prefs:" + str, 0);
        this.f210897c = interfaceC22839c;
        this.f210898d = m165530c();
    }

    /* renamed from: a */
    public static Context m165528a(Context context) {
        return C0149a.createDeviceProtectedStorageContext(context);
    }

    /* renamed from: b */
    public synchronized boolean m165529b() {
        return this.f210898d;
    }

    /* renamed from: c */
    public final boolean m165530c() {
        return this.f210896b.contains("firebase_data_collection_default_enabled") ? this.f210896b.getBoolean("firebase_data_collection_default_enabled", true) : m165531d();
    }

    /* renamed from: d */
    public final boolean m165531d() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            PackageManager packageManager = this.f210895a.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(this.f210895a.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_data_collection_default_enabled")) {
                return true;
            }
            return applicationInfo.metaData.getBoolean("firebase_data_collection_default_enabled");
        } catch (PackageManager.NameNotFoundException unused) {
            return true;
        }
    }
}
