package com.google.android.play.core.install;

import android.content.Intent;
import androidx.annotation.NonNull;
import com.google.android.play.core.appupdate.internal.C19146q;
import dm3.C22483a;

/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* loaded from: classes10.dex */
public abstract class InstallState {
    /* renamed from: f */
    public static InstallState m52202f(@NonNull Intent intent, @NonNull C19146q c19146q) {
        c19146q.m52180a("List of extras in received intent needed by fromUpdateIntent:", new Object[0]);
        c19146q.m52180a("Key: %s; value: %s", "install.status", Integer.valueOf(intent.getIntExtra("install.status", 0)));
        c19146q.m52180a("Key: %s; value: %s", "error.code", Integer.valueOf(intent.getIntExtra("error.code", 0)));
        return new C22483a(intent.getIntExtra("install.status", 0), intent.getLongExtra("bytes.downloaded", 0L), intent.getLongExtra("total.bytes.to.download", 0L), intent.getIntExtra("error.code", 0), intent.getStringExtra("package.name"));
    }

    /* renamed from: a */
    public abstract long mo52203a();

    /* renamed from: b */
    public abstract int mo52204b();

    /* renamed from: c */
    public abstract int mo52205c();

    /* renamed from: d */
    public abstract String mo52206d();

    /* renamed from: e */
    public abstract long mo52207e();
}
