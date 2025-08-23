package le0;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import ce0.C8014f;
import ce0.C8015g;
import ce0.EnumC8011c;
import ce0.InterfaceC8018j;
import fe0.InterfaceC27039b;

/* compiled from: BitmapEncoder.java */
/* renamed from: le0.c */
/* loaded from: classes17.dex */
public class C43686c implements InterfaceC8018j<Bitmap> {

    /* renamed from: b */
    public static final C8014f<Integer> f174914b = C8014f.m33014f("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality", 90);

    /* renamed from: c */
    public static final C8014f<Bitmap.CompressFormat> f174915c = C8014f.m33013e("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat");

    /* renamed from: a */
    public final InterfaceC27039b f174916a;

    public C43686c(@NonNull InterfaceC27039b interfaceC27039b) {
        this.f174916a = interfaceC27039b;
    }

    @Override // ce0.InterfaceC8018j
    @NonNull
    /* renamed from: a */
    public EnumC8011c mo33026a(@NonNull C8015g c8015g) {
        return EnumC8011c.TRANSFORMED;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0073 A[Catch: all -> 0x00c3, TRY_LEAVE, TryCatch #2 {all -> 0x00c3, blocks: (B:3:0x0021, B:16:0x0052, B:29:0x006d, B:31:0x0073, B:35:0x00bf, B:36:0x00c2, B:26:0x0068), top: B:45:0x0021 }] */
    @Override // ce0.InterfaceC8012d
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean mo33009b(@androidx.annotation.NonNull ee0.InterfaceC24630u<android.graphics.Bitmap> r8, @androidx.annotation.NonNull java.io.File r9, @androidx.annotation.NonNull ce0.C8015g r10) {
        /*
            r7 = this;
            java.lang.String r0 = "BitmapEncoder"
            java.lang.Object r8 = r8.get()
            android.graphics.Bitmap r8 = (android.graphics.Bitmap) r8
            android.graphics.Bitmap$CompressFormat r1 = r7.m137144d(r8, r10)
            int r2 = r8.getWidth()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            int r3 = r8.getHeight()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.String r4 = "encode: [%dx%d] %s"
            ye0.C85319b.m268115d(r4, r2, r3, r1)
            long r2 = xe0.C82583g.m260862b()     // Catch: java.lang.Throwable -> Lc3
            ce0.f<java.lang.Integer> r4 = le0.C43686c.f174914b     // Catch: java.lang.Throwable -> Lc3
            java.lang.Object r4 = r10.m33020c(r4)     // Catch: java.lang.Throwable -> Lc3
            java.lang.Integer r4 = (java.lang.Integer) r4     // Catch: java.lang.Throwable -> Lc3
            int r4 = r4.intValue()     // Catch: java.lang.Throwable -> Lc3
            r5 = 0
            java.io.FileOutputStream r6 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L57 java.io.IOException -> L59
            r6.<init>(r9)     // Catch: java.lang.Throwable -> L57 java.io.IOException -> L59
            fe0.b r9 = r7.f174916a     // Catch: java.lang.Throwable -> L44 java.io.IOException -> L48
            if (r9 == 0) goto L4b
            com.bumptech.glide.load.data.c r9 = new com.bumptech.glide.load.data.c     // Catch: java.lang.Throwable -> L44 java.io.IOException -> L48
            fe0.b r7 = r7.f174916a     // Catch: java.lang.Throwable -> L44 java.io.IOException -> L48
            r9.<init>(r6, r7)     // Catch: java.lang.Throwable -> L44 java.io.IOException -> L48
            r5 = r9
            goto L4c
        L44:
            r7 = move-exception
            r5 = r6
            goto Lbd
        L48:
            r7 = move-exception
            r5 = r6
            goto L5a
        L4b:
            r5 = r6
        L4c:
            r8.compress(r1, r4, r5)     // Catch: java.lang.Throwable -> L57 java.io.IOException -> L59
            r5.close()     // Catch: java.lang.Throwable -> L57 java.io.IOException -> L59
            r5.close()     // Catch: java.io.IOException -> L55 java.lang.Throwable -> Lc3
        L55:
            r7 = 1
            goto L6c
        L57:
            r7 = move-exception
            goto Lbd
        L59:
            r7 = move-exception
        L5a:
            r9 = 3
            boolean r9 = android.util.Log.isLoggable(r0, r9)     // Catch: java.lang.Throwable -> L57
            if (r9 == 0) goto L66
            java.lang.String r9 = "Failed to encode Bitmap"
            android.util.Log.d(r0, r9, r7)     // Catch: java.lang.Throwable -> L57
        L66:
            if (r5 == 0) goto L6b
            r5.close()     // Catch: java.io.IOException -> L6b java.lang.Throwable -> Lc3
        L6b:
            r7 = 0
        L6c:
            r9 = 2
            boolean r9 = android.util.Log.isLoggable(r0, r9)     // Catch: java.lang.Throwable -> Lc3
            if (r9 == 0) goto Lb9
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lc3
            r9.<init>()     // Catch: java.lang.Throwable -> Lc3
            java.lang.String r4 = "Compressed with type: "
            r9.append(r4)     // Catch: java.lang.Throwable -> Lc3
            r9.append(r1)     // Catch: java.lang.Throwable -> Lc3
            java.lang.String r1 = " of size "
            r9.append(r1)     // Catch: java.lang.Throwable -> Lc3
            int r1 = xe0.C82588l.m260884g(r8)     // Catch: java.lang.Throwable -> Lc3
            r9.append(r1)     // Catch: java.lang.Throwable -> Lc3
            java.lang.String r1 = " in "
            r9.append(r1)     // Catch: java.lang.Throwable -> Lc3
            double r1 = xe0.C82583g.m260861a(r2)     // Catch: java.lang.Throwable -> Lc3
            r9.append(r1)     // Catch: java.lang.Throwable -> Lc3
            java.lang.String r1 = ", options format: "
            r9.append(r1)     // Catch: java.lang.Throwable -> Lc3
            ce0.f<android.graphics.Bitmap$CompressFormat> r1 = le0.C43686c.f174915c     // Catch: java.lang.Throwable -> Lc3
            java.lang.Object r10 = r10.m33020c(r1)     // Catch: java.lang.Throwable -> Lc3
            r9.append(r10)     // Catch: java.lang.Throwable -> Lc3
            java.lang.String r10 = ", hasAlpha: "
            r9.append(r10)     // Catch: java.lang.Throwable -> Lc3
            boolean r8 = r8.hasAlpha()     // Catch: java.lang.Throwable -> Lc3
            r9.append(r8)     // Catch: java.lang.Throwable -> Lc3
            java.lang.String r8 = r9.toString()     // Catch: java.lang.Throwable -> Lc3
            android.util.Log.v(r0, r8)     // Catch: java.lang.Throwable -> Lc3
        Lb9:
            ye0.C85319b.m268116e()
            return r7
        Lbd:
            if (r5 == 0) goto Lc2
            r5.close()     // Catch: java.io.IOException -> Lc2 java.lang.Throwable -> Lc3
        Lc2:
            throw r7     // Catch: java.lang.Throwable -> Lc3
        Lc3:
            r7 = move-exception
            ye0.C85319b.m268116e()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: le0.C43686c.mo33009b(ee0.u, java.io.File, ce0.g):boolean");
    }

    /* renamed from: d */
    public final Bitmap.CompressFormat m137144d(Bitmap bitmap, C8015g c8015g) {
        Bitmap.CompressFormat compressFormat = (Bitmap.CompressFormat) c8015g.m33020c(f174915c);
        return compressFormat != null ? compressFormat : bitmap.hasAlpha() ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG;
    }
}
