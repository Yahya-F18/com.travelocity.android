package com.google.android.play.core.appupdate;

import android.content.Context;
import java.io.File;

/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* renamed from: com.google.android.play.core.appupdate.v */
/* loaded from: classes10.dex */
public final class C19168v {

    /* renamed from: a */
    public final Context f63319a;

    public C19168v(Context context) {
        this.f63319a = context;
    }

    /* renamed from: b */
    public static long m52199b(File file) {
        if (!file.isDirectory()) {
            return file.length();
        }
        File[] fileArrListFiles = file.listFiles();
        long jM52199b = 0;
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                jM52199b += m52199b(file2);
            }
        }
        return jM52199b;
    }

    /* renamed from: a */
    public final long m52200a() {
        return m52199b(new File(this.f63319a.getFilesDir(), "assetpacks"));
    }
}
