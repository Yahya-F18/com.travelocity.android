package nn3;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import java.util.List;
import kn3.C40947f;

/* compiled from: AppData.java */
/* renamed from: nn3.a */
/* loaded from: classes10.dex */
public class C55679a {

    /* renamed from: a */
    public final String f220711a;

    /* renamed from: b */
    public final String f220712b;

    /* renamed from: c */
    public final List<C55692f> f220713c;

    /* renamed from: d */
    public final String f220714d;

    /* renamed from: e */
    public final String f220715e;

    /* renamed from: f */
    public final String f220716f;

    /* renamed from: g */
    public final String f220717g;

    /* renamed from: h */
    public final C40947f f220718h;

    public C55679a(String str, String str2, List<C55692f> list, String str3, String str4, String str5, String str6, C40947f c40947f) {
        this.f220711a = str;
        this.f220712b = str2;
        this.f220713c = list;
        this.f220714d = str3;
        this.f220715e = str4;
        this.f220716f = str5;
        this.f220717g = str6;
        this.f220718h = c40947f;
    }

    /* renamed from: a */
    public static C55679a m173645a(Context context, C55703k0 c55703k0, String str, String str2, List<C55692f> list, C40947f c40947f) throws PackageManager.NameNotFoundException {
        String packageName = context.getPackageName();
        String strM173770g = c55703k0.m173770g();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        String strM173646b = m173646b(packageInfo);
        String str3 = packageInfo.versionName;
        if (str3 == null) {
            str3 = "0.0";
        }
        return new C55679a(str, str2, list, strM173770g, packageName, strM173646b, str3, c40947f);
    }

    /* renamed from: b */
    public static String m173646b(PackageInfo packageInfo) {
        return Long.toString(packageInfo.getLongVersionCode());
    }
}
