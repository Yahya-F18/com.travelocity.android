package androidx.profileinstaller;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import androidx.annotation.NonNull;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Objects;
import p462o2.C56830d;

/* compiled from: ProfileVerifier.java */
/* renamed from: androidx.profileinstaller.d */
/* loaded from: classes12.dex */
public final class C4648d {

    /* renamed from: a */
    public static final C56830d<c> f25667a = C56830d.m177256B();

    /* renamed from: b */
    public static final Object f25668b = new Object();

    /* renamed from: c */
    public static c f25669c = null;

    /* compiled from: ProfileVerifier.java */
    /* renamed from: androidx.profileinstaller.d$a */
    public static class a {
        /* renamed from: a */
        public static PackageInfo m22153a(PackageManager packageManager, Context context) throws PackageManager.NameNotFoundException {
            return packageManager.getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(0L));
        }
    }

    /* compiled from: ProfileVerifier.java */
    /* renamed from: androidx.profileinstaller.d$b */
    public static class b {

        /* renamed from: a */
        public final int f25670a;

        /* renamed from: b */
        public final int f25671b;

        /* renamed from: c */
        public final long f25672c;

        /* renamed from: d */
        public final long f25673d;

        public b(int i14, int i15, long j14, long j15) {
            this.f25670a = i14;
            this.f25671b = i15;
            this.f25672c = j14;
            this.f25673d = j15;
        }

        /* renamed from: a */
        public static b m22154a(@NonNull File file) throws IOException {
            DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
            try {
                b bVar = new b(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong(), dataInputStream.readLong());
                dataInputStream.close();
                return bVar;
            } finally {
            }
        }

        /* renamed from: b */
        public void m22155b(@NonNull File file) throws IOException {
            file.delete();
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));
            try {
                dataOutputStream.writeInt(this.f25670a);
                dataOutputStream.writeInt(this.f25671b);
                dataOutputStream.writeLong(this.f25672c);
                dataOutputStream.writeLong(this.f25673d);
                dataOutputStream.close();
            } catch (Throwable th4) {
                try {
                    dataOutputStream.close();
                } catch (Throwable th5) {
                    th4.addSuppressed(th5);
                }
                throw th4;
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && (obj instanceof b)) {
                b bVar = (b) obj;
                if (this.f25671b == bVar.f25671b && this.f25672c == bVar.f25672c && this.f25670a == bVar.f25670a && this.f25673d == bVar.f25673d) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(Integer.valueOf(this.f25671b), Long.valueOf(this.f25672c), Integer.valueOf(this.f25670a), Long.valueOf(this.f25673d));
        }
    }

    /* compiled from: ProfileVerifier.java */
    /* renamed from: androidx.profileinstaller.d$c */
    public static class c {

        /* renamed from: a */
        public final int f25674a;

        /* renamed from: b */
        public final boolean f25675b;

        /* renamed from: c */
        public final boolean f25676c;

        /* renamed from: d */
        public final boolean f25677d;

        public c(int i14, boolean z14, boolean z15, boolean z16) {
            this.f25674a = i14;
            this.f25676c = z15;
            this.f25675b = z14;
            this.f25677d = z16;
        }
    }

    /* renamed from: a */
    public static long m22150a(Context context) throws PackageManager.NameNotFoundException {
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        return Build.VERSION.SDK_INT >= 33 ? a.m22153a(packageManager, context).lastUpdateTime : packageManager.getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
    }

    /* renamed from: b */
    public static c m22151b(int i14, boolean z14, boolean z15, boolean z16) {
        c cVar = new c(i14, z14, z15, z16);
        f25669c = cVar;
        f25667a.mo177236x(cVar);
        return f25669c;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0046 A[Catch: all -> 0x0012, TryCatch #1 {, blocks: (B:9:0x000c, B:11:0x0010, B:16:0x0019, B:22:0x002e, B:33:0x0040, B:35:0x0046, B:36:0x004c, B:38:0x004e, B:44:0x0071, B:50:0x0094, B:51:0x0098, B:53:0x00a9, B:62:0x00ba, B:64:0x00c0, B:79:0x00dc, B:82:0x00e2, B:85:0x00e9, B:87:0x00f2, B:92:0x00fe, B:93:0x0102, B:89:0x00f8, B:56:0x00b0, B:57:0x00b4, B:95:0x0104, B:96:0x010a, B:31:0x003e, B:30:0x003b), top: B:102:0x000c, inners: #2, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x004e A[Catch: all -> 0x0012, TryCatch #1 {, blocks: (B:9:0x000c, B:11:0x0010, B:16:0x0019, B:22:0x002e, B:33:0x0040, B:35:0x0046, B:36:0x004c, B:38:0x004e, B:44:0x0071, B:50:0x0094, B:51:0x0098, B:53:0x00a9, B:62:0x00ba, B:64:0x00c0, B:79:0x00dc, B:82:0x00e2, B:85:0x00e9, B:87:0x00f2, B:92:0x00fe, B:93:0x0102, B:89:0x00f8, B:56:0x00b0, B:57:0x00b4, B:95:0x0104, B:96:0x010a, B:31:0x003e, B:30:0x003b), top: B:102:0x000c, inners: #2, #5 }] */
    @androidx.annotation.NonNull
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static androidx.profileinstaller.C4648d.c m22152c(@androidx.annotation.NonNull android.content.Context r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.profileinstaller.C4648d.m22152c(android.content.Context, boolean):androidx.profileinstaller.d$c");
    }
}
