package de0;

import android.content.ContentResolver;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.bumptech.glide.load.C8792a;
import com.bumptech.glide.load.ImageHeaderParser;
import fe0.InterfaceC27039b;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/* compiled from: ThumbnailStreamOpener.java */
/* renamed from: de0.e */
/* loaded from: classes17.dex */
public class C21682e {

    /* renamed from: f */
    public static final C21678a f75020f = new C21678a();

    /* renamed from: a */
    public final C21678a f75021a;

    /* renamed from: b */
    public final InterfaceC21681d f75022b;

    /* renamed from: c */
    public final InterfaceC27039b f75023c;

    /* renamed from: d */
    public final ContentResolver f75024d;

    /* renamed from: e */
    public final List<ImageHeaderParser> f75025e;

    public C21682e(List<ImageHeaderParser> list, InterfaceC21681d interfaceC21681d, InterfaceC27039b interfaceC27039b, ContentResolver contentResolver) {
        this(list, f75020f, interfaceC21681d, interfaceC27039b, contentResolver);
    }

    /* renamed from: a */
    public int m63717a(Uri uri) throws IOException {
        InputStream inputStreamOpenInputStream = null;
        try {
            try {
                inputStreamOpenInputStream = this.f75024d.openInputStream(uri);
                int iM35244b = C8792a.m35244b(this.f75025e, inputStreamOpenInputStream, this.f75023c);
                if (inputStreamOpenInputStream != null) {
                    try {
                        inputStreamOpenInputStream.close();
                    } catch (IOException unused) {
                    }
                }
                return iM35244b;
            } catch (Throwable th4) {
                if (inputStreamOpenInputStream != null) {
                    try {
                        inputStreamOpenInputStream.close();
                    } catch (IOException unused2) {
                    }
                }
                throw th4;
            }
        } catch (IOException | NullPointerException e14) {
            if (Log.isLoggable("ThumbStreamOpener", 3)) {
                Log.d("ThumbStreamOpener", "Failed to open uri: " + uri, e14);
            }
            if (inputStreamOpenInputStream == null) {
                return -1;
            }
            try {
                inputStreamOpenInputStream.close();
                return -1;
            } catch (IOException unused3) {
                return -1;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004c  */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String m63718b(@androidx.annotation.NonNull android.net.Uri r6) throws java.lang.Throwable {
        /*
            r5 = this;
            java.lang.String r0 = "ThumbStreamOpener"
            r1 = 0
            de0.d r5 = r5.f75022b     // Catch: java.lang.Throwable -> L25 java.lang.SecurityException -> L27
            android.database.Cursor r5 = r5.mo63716a(r6)     // Catch: java.lang.Throwable -> L25 java.lang.SecurityException -> L27
            if (r5 == 0) goto L1f
            boolean r2 = r5.moveToFirst()     // Catch: java.lang.Throwable -> L1a java.lang.SecurityException -> L1d
            if (r2 == 0) goto L1f
            r2 = 0
            java.lang.String r6 = r5.getString(r2)     // Catch: java.lang.Throwable -> L1a java.lang.SecurityException -> L1d
            r5.close()
            return r6
        L1a:
            r6 = move-exception
            r1 = r5
            goto L4a
        L1d:
            r2 = move-exception
            goto L29
        L1f:
            if (r5 == 0) goto L24
            r5.close()
        L24:
            return r1
        L25:
            r6 = move-exception
            goto L4a
        L27:
            r2 = move-exception
            r5 = r1
        L29:
            r3 = 3
            boolean r3 = android.util.Log.isLoggable(r0, r3)     // Catch: java.lang.Throwable -> L1a
            if (r3 == 0) goto L44
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L1a
            r3.<init>()     // Catch: java.lang.Throwable -> L1a
            java.lang.String r4 = "Failed to query for thumbnail for Uri: "
            r3.append(r4)     // Catch: java.lang.Throwable -> L1a
            r3.append(r6)     // Catch: java.lang.Throwable -> L1a
            java.lang.String r6 = r3.toString()     // Catch: java.lang.Throwable -> L1a
            android.util.Log.d(r0, r6, r2)     // Catch: java.lang.Throwable -> L1a
        L44:
            if (r5 == 0) goto L49
            r5.close()
        L49:
            return r1
        L4a:
            if (r1 == 0) goto L4f
            r1.close()
        L4f:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: de0.C21682e.m63718b(android.net.Uri):java.lang.String");
    }

    /* renamed from: c */
    public final boolean m63719c(File file) {
        return this.f75021a.m63704a(file) && 0 < this.f75021a.m63706c(file);
    }

    /* renamed from: d */
    public InputStream m63720d(Uri uri) throws Throwable {
        String strM63718b = m63718b(uri);
        if (TextUtils.isEmpty(strM63718b)) {
            return null;
        }
        File fileM63705b = this.f75021a.m63705b(strM63718b);
        if (!m63719c(fileM63705b)) {
            return null;
        }
        Uri uriFromFile = Uri.fromFile(fileM63705b);
        try {
            return this.f75024d.openInputStream(uriFromFile);
        } catch (NullPointerException e14) {
            throw ((FileNotFoundException) new FileNotFoundException("NPE opening uri: " + uri + " -> " + uriFromFile).initCause(e14));
        }
    }

    public C21682e(List<ImageHeaderParser> list, C21678a c21678a, InterfaceC21681d interfaceC21681d, InterfaceC27039b interfaceC27039b, ContentResolver contentResolver) {
        this.f75021a = c21678a;
        this.f75022b = interfaceC21681d;
        this.f75023c = interfaceC27039b;
        this.f75024d = contentResolver;
        this.f75025e = list;
    }
}
