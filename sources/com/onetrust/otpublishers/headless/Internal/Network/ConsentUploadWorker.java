package com.onetrust.otpublishers.headless.Internal.Network;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19593d;

/* loaded from: classes11.dex */
public class ConsentUploadWorker extends Worker {

    /* renamed from: d */
    public Context f64874d;

    public ConsentUploadWorker(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
        this.f64874d = context;
        OTLogger.m55347g("CPWorker", "Consent logging");
    }

    /* renamed from: a */
    public static void m55355a(@NonNull String str, @NonNull C19593d c19593d) {
        c19593d.m55392a().edit().remove(str).apply();
        OTLogger.m55341a(3, "CPWorker", "payloadKeyId: " + str + ",data present in pref:" + c19593d.m55392a().contains(str));
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x010b  */
    @Override // androidx.work.Worker
    @androidx.annotation.NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public androidx.work.AbstractC4956u.a doWork() {
        /*
            Method dump skipped, instructions count: 536
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Internal.Network.ConsentUploadWorker.doWork():androidx.work.u$a");
    }
}
