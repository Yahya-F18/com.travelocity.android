package androidx.core.content.p020pm;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import androidx.annotation.NonNull;

/* compiled from: PackageInfoCompat.java */
/* renamed from: androidx.core.content.pm.a */
/* loaded from: classes.dex */
public final class C3759a {

    /* compiled from: PackageInfoCompat.java */
    /* renamed from: androidx.core.content.pm.a$a */
    public static class a {
        /* renamed from: a */
        public static Signature[] m16501a(@NonNull SigningInfo signingInfo) {
            return signingInfo.getApkContentsSigners();
        }

        /* renamed from: b */
        public static long m16502b(PackageInfo packageInfo) {
            return packageInfo.getLongVersionCode();
        }

        /* renamed from: c */
        public static Signature[] m16503c(@NonNull SigningInfo signingInfo) {
            return signingInfo.getSigningCertificateHistory();
        }

        /* renamed from: d */
        public static boolean m16504d(@NonNull SigningInfo signingInfo) {
            return signingInfo.hasMultipleSigners();
        }

        /* renamed from: e */
        public static boolean m16505e(@NonNull PackageManager packageManager, @NonNull String str, @NonNull byte[] bArr, int i14) {
            return packageManager.hasSigningCertificate(str, bArr, i14);
        }
    }

    /* renamed from: a */
    public static long m16500a(@NonNull PackageInfo packageInfo) {
        return a.m16502b(packageInfo);
    }
}
