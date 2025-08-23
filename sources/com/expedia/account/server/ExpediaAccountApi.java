package com.expedia.account.server;

import com.expedia.account.data.AccountResponse;
import com.expedia.account.data.EscalateResponse;
import com.expedia.account.data.FacebookLinkResponse;
import com.expedia.account.data.GoogleSignInResponse;
import com.expedia.account.data.JoinRewardsResponse;
import com.expedia.account.data.MFAAccountResponse;
import com.expedia.account.data.MFAEscalate;
import com.expedia.account.data.ResendRequest;
import com.expedia.account.data.ResendResponse;
import com.expedia.account.data.SignInRequestBody;
import com.expedia.account.data.VerifyRequest;
import java.util.Map;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.Field;
import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.QueryMap;
import ws3.AbstractC80849q;
import ws3.AbstractC80858z;

/* loaded from: classes3.dex */
public interface ExpediaAccountApi {
    @FormUrlEncoded
    @POST("api/user/create")
    AbstractC80849q<AccountResponse> createUser(@Field("email") String str, @Field("password") String str2, @Field("firstName") String str3, @Field("lastName") String str4, @Field("expediaEmailOptIn") boolean z14, @Field("staySignedIn") boolean z15, @Field("enrollInLoyalty") boolean z16, @Field("recaptchaResponseToken") String str5, @FieldMap Map<String, String> map);

    @Headers({"Content-Type: application/json"})
    @POST("/m/api/v1/user/sign-in/escalate")
    AbstractC80858z<Response<EscalateResponse>> escalate(@Body MFAEscalate mFAEscalate, @QueryMap Map<String, String> map);

    @FormUrlEncoded
    @POST("api/auth/autologin")
    AbstractC80849q<FacebookLinkResponse> facebookAutoLogin(@Field("provider") String str, @Field("userId") String str2, @Field("accessToken") String str3);

    @FormUrlEncoded
    @POST("api/auth/linkExistingAccount")
    AbstractC80849q<FacebookLinkResponse> facebookLinkExistingAccount(@Field("provider") String str, @Field("userId") String str2, @Field("accessToken") String str3, @Field("email") String str4, @Field("password") String str5);

    @FormUrlEncoded
    @POST("api/auth/linkNewAccount")
    AbstractC80849q<FacebookLinkResponse> facebookLinkNewAccount(@Field("provider") String str, @Field("userId") String str2, @Field("accessToken") String str3, @Field("fbemail") String str4);

    @FormUrlEncoded
    @POST("user/mobile/connect/google")
    AbstractC80849q<GoogleSignInResponse> googleSignIn(@Field("id_token") String str, @Field("clientid") String str2);

    @POST("m/api/user/rewards/join")
    AbstractC80849q<JoinRewardsResponse> joinRewards();

    @Headers({"Content-Type: application/json"})
    @POST("/m/api/v1/user/sign-in/mfa/resend")
    AbstractC80858z<ResendResponse> resend(@Body ResendRequest resendRequest, @QueryMap Map<String, String> map);

    @Headers({"Content-Type: application/json"})
    @POST("m/api/v1/user/sign-in")
    AbstractC80858z<Response<MFAAccountResponse>> signIn(@Body SignInRequestBody signInRequestBody, @QueryMap Map<String, String> map);

    @FormUrlEncoded
    @POST("api/user/sign-in")
    AbstractC80849q<AccountResponse> signInProfileOnly(@Field("profileOnly") boolean z14, @FieldMap Map<String, String> map);

    @Headers({"Content-Type: application/json"})
    @POST("/m/api/v1/user/sign-in/mfa/verify")
    AbstractC80858z<Response<MFAAccountResponse>> verify(@Body VerifyRequest verifyRequest, @QueryMap Map<String, String> map);
}
