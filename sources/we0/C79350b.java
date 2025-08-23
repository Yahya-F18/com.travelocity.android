package we0;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import androidx.annotation.NonNull;
import ce0.InterfaceC8013e;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* compiled from: ApplicationVersionSignature.java */
/* renamed from: we0.b */
/* loaded from: classes17.dex */
public final class C79350b {

    /* renamed from: a */
    public static final ConcurrentMap<String, InterfaceC8013e> f327130a = new ConcurrentHashMap();

    /* renamed from: a */
    public static PackageInfo m250105a(@NonNull Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException e14) {
            Log.e("AppVersionSignature", "Cannot resolve info for" + context.getPackageName(), e14);
            return null;
        }
    }

    @NonNull
    /* renamed from: b */
    public static String m250106b(PackageInfo packageInfo) {
        return packageInfo != null ? String.valueOf(packageInfo.versionCode) : UUID.randomUUID().toString();
    }

    @NonNull
    /* renamed from: c */
    public static InterfaceC8013e m250107c(@NonNull Context context) {
        String packageName = context.getPackageName();
        ConcurrentMap<String, InterfaceC8013e> concurrentMap = f327130a;
        InterfaceC8013e interfaceC8013e = concurrentMap.get(packageName);
        if (interfaceC8013e != null) {
            return interfaceC8013e;
        }
        InterfaceC8013e interfaceC8013eM250108d = m250108d(context);
        InterfaceC8013e interfaceC8013ePutIfAbsent = concurrentMap.putIfAbsent(packageName, interfaceC8013eM250108d);
        return interfaceC8013ePutIfAbsent == null ? interfaceC8013eM250108d : interfaceC8013ePutIfAbsent;
    }

    @NonNull
    /* renamed from: d */
    public static InterfaceC8013e m250108d(@NonNull Context context) {
        return new C79352d(m250106b(m250105a(context)));
    }
}
