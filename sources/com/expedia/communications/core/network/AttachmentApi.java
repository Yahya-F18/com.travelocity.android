package com.expedia.communications.core.network;

import com.expedia.bookings.server.EndpointProviderInterface;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import ps1.AttachmentUploadResponse;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Path;

/* compiled from: AttachmentApi.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013JB\u0010\f\u001a\u00020\u000b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\b\b\u0001\u0010\b\u001a\u00020\u00072\b\b\u0001\u0010\n\u001a\u00020\tH§@¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000e\u001a\u00020\u000b2\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00102\b\b\u0001\u0010\u0003\u001a\u00020\u0004H§@¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/communications/core/network/AttachmentApi;", "", "Ljava/util/UUID;", "attachmentUuid", "", "fileName", "fileType", "", "fileSizeInBytes", "Lokhttp3/RequestBody;", "data", "Lps1/e;", "uploadAttachment", "(Ljava/util/UUID;Ljava/lang/String;Ljava/lang/String;JLokhttp3/RequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFileStatus", "(Ljava/util/UUID;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lokhttp3/ResponseBody;", "downloadFile", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface AttachmentApi {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* compiled from: AttachmentApi.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0000¢\u0006\u0002\b\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/communications/core/network/AttachmentApi$Companion;", "", "<init>", "()V", "create", "Lcom/expedia/communications/core/network/AttachmentApi;", "endpointProvider", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "okHttpClient", "Lokhttp3/OkHttpClient;", "create$communications_release", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        @NotNull
        public final AttachmentApi create$communications_release(@NotNull EndpointProviderInterface endpointProvider, @NotNull OkHttpClient okHttpClient) throws SecurityException {
            Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
            Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
            Object objCreate = new Retrofit.Builder().baseUrl(endpointProvider.getE3EndpointUrl()).addConverterFactory(GsonConverterFactory.create()).client(okHttpClient).build().create(AttachmentApi.class);
            Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
            return (AttachmentApi) objCreate;
        }
    }

    @GET("/v2/partnerAttachments/download/file/{attachmentUuid}")
    Object downloadFile(@Path("attachmentUuid") @NotNull String str, @NotNull Continuation<? super ResponseBody> continuation);

    @GET("/v2/partnerAttachments/file/{attachmentUuid}")
    Object getFileStatus(@Path("attachmentUuid") @NotNull UUID uuid, @NotNull Continuation<? super AttachmentUploadResponse> continuation);

    @Headers({"Content-Type: multipart/form-data"})
    @POST("v2/partnerAttachments/upload/unmanaged")
    Object uploadAttachment(@Header("X-HA-PX-Attachment-UUID") @NotNull UUID uuid, @Header(allowUnsafeNonAsciiValues = true, value = "X-HA-PX-Filename") @NotNull String str, @Header("X-HA-PX-FileType") @NotNull String str2, @Header("X-HA-PX-FileSize") long j14, @Body @NotNull RequestBody requestBody, @NotNull Continuation<? super AttachmentUploadResponse> continuation);
}
