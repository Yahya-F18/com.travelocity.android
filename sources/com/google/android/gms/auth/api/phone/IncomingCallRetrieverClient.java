package com.google.android.gms.auth.api.phone;

import android.app.PendingIntent;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.HasApiKey;
import com.google.android.gms.tasks.Task;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: com.google.android.gms:play-services-auth-api-phone@@18.2.0 */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u0007H'ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, m122960d2 = {"Lcom/google/android/gms/auth/api/phone/IncomingCallRetrieverClient;", "Lcom/google/android/gms/common/api/HasApiKey;", "Lcom/google/android/gms/common/api/Api$ApiOptions$NoOptions;", "startIncomingCallRetriever", "Lcom/google/android/gms/tasks/Task;", "Landroid/app/PendingIntent;", "incomingCallRetrieverRequest", "Lcom/google/android/gms/auth/api/phone/IncomingCallRetrieverRequest;", "java.com.google.android.gmscore.integ.client.auth-api-phone_auth-api-phone"}, m122961k = 1, m122962mv = {2, 1, 0}, m122964xi = 48)
/* loaded from: classes10.dex */
public interface IncomingCallRetrieverClient extends HasApiKey<Api.ApiOptions.NoOptions> {
    @NotNull
    Task<PendingIntent> startIncomingCallRetriever(@NonNull IncomingCallRetrieverRequest incomingCallRetrieverRequest);
}
