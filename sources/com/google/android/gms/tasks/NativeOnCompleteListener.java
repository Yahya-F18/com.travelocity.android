package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;

/* compiled from: com.google.android.gms:play-services-tasks@@18.1.0 */
@KeepForSdk
/* loaded from: classes10.dex */
public class NativeOnCompleteListener implements OnCompleteListener<Object> {
    private final long zza;

    @KeepForSdk
    public NativeOnCompleteListener(long j14) {
        this.zza = j14;
    }

    @KeepForSdk
    public static void createAndAddCallback(@NonNull Task<Object> task, long j14) {
        task.addOnCompleteListener(new NativeOnCompleteListener(j14));
    }

    @KeepForSdk
    public native void nativeOnComplete(long j14, Object obj, boolean z14, boolean z15, String str);

    @Override // com.google.android.gms.tasks.OnCompleteListener
    @KeepForSdk
    public void onComplete(@NonNull Task<Object> task) {
        Object result;
        String message;
        Exception exception;
        if (task.isSuccessful()) {
            result = task.getResult();
            message = null;
        } else if (task.isCanceled() || (exception = task.getException()) == null) {
            result = null;
            message = null;
        } else {
            message = exception.getMessage();
            result = null;
        }
        nativeOnComplete(this.zza, result, task.isSuccessful(), task.isCanceled(), message);
    }
}
