package com.google.android.libraries.places.internal;

import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.common.util.concurrent.C19202j;
import com.google.common.util.concurrent.C19208p;
import com.google.common.util.concurrent.InterfaceFutureC19207o;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzdr {
    public static Task zza(InterfaceFutureC19207o interfaceFutureC19207o) {
        CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource(cancellationTokenSource.getToken());
        C19202j.m52270a(interfaceFutureC19207o, new zzdq(taskCompletionSource, interfaceFutureC19207o, cancellationTokenSource), C19208p.m52277a());
        return taskCompletionSource.getTask();
    }
}
