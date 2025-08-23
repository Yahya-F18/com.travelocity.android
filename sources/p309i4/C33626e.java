package p309i4;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.util.Log;

/* compiled from: DocumentsContractApi19.java */
/* renamed from: i4.e */
/* loaded from: classes.dex */
public class C33626e {
    /* renamed from: a */
    public static void m99795a(AutoCloseable autoCloseable) {
        if (autoCloseable != null) {
            try {
                C33623b.m99792a(autoCloseable);
            } catch (RuntimeException e14) {
                throw e14;
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: b */
    public static String m99796b(Context context, Uri uri) {
        return m99798d(context, uri, "mime_type", null);
    }

    /* renamed from: c */
    public static String m99797c(Context context, Uri uri) {
        String strM99796b = m99796b(context, uri);
        if ("vnd.android.document/directory".equals(strM99796b)) {
            return null;
        }
        return strM99796b;
    }

    /* renamed from: d */
    public static String m99798d(Context context, Uri uri, String str, String str2) {
        ContentResolver contentResolver = context.getContentResolver();
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = contentResolver.query(uri, new String[]{str}, null, null, null);
                if (!cursorQuery.moveToFirst() || cursorQuery.isNull(0)) {
                    m99795a(cursorQuery);
                    return str2;
                }
                String string = cursorQuery.getString(0);
                m99795a(cursorQuery);
                return string;
            } catch (Exception e14) {
                Log.w("DocumentFile", "Failed query: " + e14);
                m99795a(cursorQuery);
                return str2;
            }
        } catch (Throwable th4) {
            m99795a(cursorQuery);
            throw th4;
        }
    }
}
