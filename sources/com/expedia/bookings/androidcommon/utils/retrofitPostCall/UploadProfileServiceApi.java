package com.expedia.bookings.androidcommon.utils.retrofitPostCall;

import com.salesforce.marketingcloud.storage.p158db.C20314k;
import io.ably.lib.http.HttpConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Part;
import retrofit2.http.Url;

/* compiled from: UploadProfileServiceApi.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J<\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\b2\b\b\u0001\u0010\t\u001a\u00020\n2\b\b\u0001\u0010\u000b\u001a\u00020\nH§@¢\u0006\u0002\u0010\fJ<\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u000e\u001a\u00020\n2\b\b\u0001\u0010\u000f\u001a\u00020\n2\b\b\u0001\u0010\u0010\u001a\u00020\n2\b\b\u0001\u0010\u0007\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/retrofitPostCall/UploadProfileServiceApi;", "", "uploadImage", "Lretrofit2/Response;", "Ljava/lang/Void;", "category", "Lokhttp3/RequestBody;", "file", "Lokhttp3/MultipartBody$Part;", "cookie", "", C20314k.a.f69542n, "(Lokhttp3/RequestBody;Lokhttp3/MultipartBody$Part;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uploadFile", "contentType", "md5", "uploadUrl", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokhttp3/RequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface UploadProfileServiceApi {
    @PUT
    Object uploadFile(@Header(HttpConstants.Headers.CONTENT_TYPE) @NotNull String str, @Header("Content-MD5") @NotNull String str2, @Url @NotNull String str3, @Body @NotNull RequestBody requestBody, @NotNull Continuation<? super Response<Void>> continuation);

    @POST("ogcs/v1/images/upload")
    @Multipart
    Object uploadImage(@NotNull @Part("category") RequestBody requestBody, @NotNull @Part MultipartBody.Part part, @Header("cookie") @NotNull String str, @Header("Locale") @NotNull String str2, @NotNull Continuation<? super Response<Void>> continuation);
}
