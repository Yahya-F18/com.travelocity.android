package pq3;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;

/* renamed from: pq3.b */
/* loaded from: classes11.dex */
public class C60878b implements InterfaceC60885i {
    @Override // pq3.InterfaceC60885i
    /* renamed from: a */
    public String mo55076a() {
        return "96fa23";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.StringBuilder] */
    @Override // pq3.InterfaceC60885i
    /* renamed from: b */
    public void mo55079b(Context context, C60886j c60886j) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        c60886j.f242406a.put("APPN", context.getPackageManager().getApplicationLabel(context.getApplicationInfo()).toString());
        c60886j.f242406a.put("APPID", applicationInfo.packageName);
        try {
            SigningInfo signingInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 134217728).signingInfo;
            apkContentsSigners = signingInfo != null ? signingInfo.hasMultipleSigners() ? signingInfo.getApkContentsSigners() : signingInfo.getSigningCertificateHistory() : null;
            ?? r24 = "";
            if (apkContentsSigners != null) {
                int length = apkContentsSigners.length;
                int i14 = 0;
                String str = "";
                r24 = r24;
                while (i14 < length) {
                    Signature signature = apkContentsSigners[i14];
                    i14++;
                    str = ", ";
                    r24 = r24 + str + signature.hashCode();
                }
            }
            apkContentsSigners = r24;
        } catch (PackageManager.NameNotFoundException unused) {
        }
        c60886j.f242406a.put("AASN", apkContentsSigners);
        c60886j.f242406a.put("EXEN", applicationInfo.sourceDir);
        c60886j.f242406a.put("DEBUG", (context.getApplicationInfo().flags & 2) != 0 ? "1" : "0");
        try {
            c60886j.f242406a.put("APPV", Long.toString(context.getPackageManager().getPackageInfo(applicationInfo.packageName, 0).getLongVersionCode()));
        } catch (PackageManager.NameNotFoundException unused2) {
        }
    }
}
