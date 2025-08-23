package re0;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ManifestParser.java */
@Deprecated
/* renamed from: re0.d */
/* loaded from: classes17.dex */
public final class C65307d {

    /* renamed from: a */
    public final Context f261632a;

    public C65307d(Context context) {
        this.f261632a = context;
    }

    /* renamed from: c */
    public static InterfaceC65305b m204316c(String str) throws IllegalAccessException, InstantiationException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        try {
            Class<?> cls = Class.forName(str);
            Object objNewInstance = null;
            try {
                objNewInstance = cls.getDeclaredConstructor(null).newInstance(null);
            } catch (IllegalAccessException e14) {
                m204317d(cls, e14);
            } catch (InstantiationException e15) {
                m204317d(cls, e15);
            } catch (NoSuchMethodException e16) {
                m204317d(cls, e16);
            } catch (InvocationTargetException e17) {
                m204317d(cls, e17);
            }
            if (objNewInstance instanceof InterfaceC65305b) {
                return (InterfaceC65305b) objNewInstance;
            }
            throw new RuntimeException("Expected instanceof GlideModule, but found: " + objNewInstance);
        } catch (ClassNotFoundException e18) {
            throw new IllegalArgumentException("Unable to find GlideModule implementation", e18);
        }
    }

    /* renamed from: d */
    public static void m204317d(Class<?> cls, Exception exc) {
        throw new RuntimeException("Unable to instantiate GlideModule implementation for " + cls, exc);
    }

    /* renamed from: a */
    public final ApplicationInfo m204318a() throws PackageManager.NameNotFoundException {
        return this.f261632a.getPackageManager().getApplicationInfo(this.f261632a.getPackageName(), 128);
    }

    /* renamed from: b */
    public List<InterfaceC65305b> m204319b() {
        if (Log.isLoggable("ManifestParser", 3)) {
            Log.d("ManifestParser", "Loading Glide modules");
        }
        ArrayList arrayList = new ArrayList();
        try {
            ApplicationInfo applicationInfoM204318a = m204318a();
            if (applicationInfoM204318a != null && applicationInfoM204318a.metaData != null) {
                if (Log.isLoggable("ManifestParser", 2)) {
                    Log.v("ManifestParser", "Got app info metadata: " + applicationInfoM204318a.metaData);
                }
                for (String str : applicationInfoM204318a.metaData.keySet()) {
                    if ("GlideModule".equals(applicationInfoM204318a.metaData.get(str))) {
                        arrayList.add(m204316c(str));
                        if (Log.isLoggable("ManifestParser", 3)) {
                            Log.d("ManifestParser", "Loaded Glide module: " + str);
                        }
                    }
                }
                if (Log.isLoggable("ManifestParser", 3)) {
                    Log.d("ManifestParser", "Finished loading Glide modules");
                    return arrayList;
                }
            } else if (Log.isLoggable("ManifestParser", 3)) {
                Log.d("ManifestParser", "Got null app info metadata");
            }
            return arrayList;
        } catch (PackageManager.NameNotFoundException e14) {
            throw new RuntimeException("Unable to find metadata to parse GlideModules", e14);
        }
    }
}
