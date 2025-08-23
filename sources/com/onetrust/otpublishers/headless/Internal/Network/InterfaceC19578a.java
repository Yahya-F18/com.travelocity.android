package com.onetrust.otpublishers.headless.Internal.Network;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Url;

/* renamed from: com.onetrust.otpublishers.headless.Internal.Network.a */
/* loaded from: classes11.dex */
public interface InterfaceC19578a {
    @Headers({"Content-Type: application/json"})
    @GET
    /* renamed from: a */
    Call<String> m55356a(@Url String str);

    @Headers({"Content-Type: application/json"})
    @POST
    /* renamed from: a */
    Call<String> m55357a(@Url String str, @Body String str2);

    @Headers({"Content-Type: application/json"})
    @POST
    /* renamed from: b */
    Call<String> m55358b(@Url String str);
}
