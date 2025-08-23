package com.google.android.gms.internal.p829authapiphone;

import android.app.PendingIntent;
import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.auth.api.phone.IncomingCallRetrieverClient;
import com.google.android.gms.auth.api.phone.IncomingCallRetrieverRequest;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.common.logging.Logger;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: com.google.android.gms:play-services-auth-api-phone@@18.2.0 */
/* loaded from: classes10.dex */
public final class zzp extends GoogleApi implements IncomingCallRetrieverClient {
    public static final /* synthetic */ int zza = 0;

    @NotNull
    private static final Logger zzb = new Logger("MissedCallRetriever", new String[0]);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzp(@NotNull Context context) {
        super(context, (Api<Api.ApiOptions.NoOptions>) zzr.zzc, Api.ApiOptions.NO_OPTIONS, GoogleApi.Settings.DEFAULT_SETTINGS);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.google.android.gms.auth.api.phone.IncomingCallRetrieverClient
    @NotNull
    public final Task<PendingIntent> startIncomingCallRetriever(@NotNull final IncomingCallRetrieverRequest incomingCallRetrieverRequest) {
        Intrinsics.checkNotNullParameter(incomingCallRetrieverRequest, "incomingCallRetrieverRequest");
        zzb.m49770i("InternalMissedCallRetrieverClient#startMissedCallRetriever invoked", new Object[0]);
        Task<PendingIntent> taskDoRead = doRead(TaskApiCall.builder().setFeatures(zzal.zze).run(new RemoteCall() { // from class: com.google.android.gms.internal.auth-api-phone.zzn
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.android.gms.common.api.internal.RemoteCall
            public final void accept(Object obj, Object obj2) throws RemoteException {
                zzae clientImpl = (zzae) obj;
                TaskCompletionSource completionSource = (TaskCompletionSource) obj2;
                int i14 = zzp.zza;
                Intrinsics.checkNotNullParameter(clientImpl, "clientImpl");
                Intrinsics.checkNotNullParameter(completionSource, "completionSource");
                ((zzh) clientImpl.getService()).zzc(new zzo(completionSource), incomingCallRetrieverRequest);
            }
        }).setMethodKey(1715).build());
        Intrinsics.checkNotNullExpressionValue(taskDoRead, "doRead(...)");
        return taskDoRead;
    }
}
