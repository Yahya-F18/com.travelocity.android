package com.expedia.account;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.expedia.account.data.AccountResponse;
import com.expedia.account.data.EscalateResponse;
import com.expedia.account.data.FacebookLinkResponse;
import com.expedia.account.data.GoogleSignInResponse;
import com.expedia.account.data.JoinRewardsResponse;
import com.expedia.account.data.MFAAccountResponse;
import com.expedia.account.data.MFAEscalate;
import com.expedia.account.data.PartialUser;
import com.expedia.account.data.ResendRequest;
import com.expedia.account.data.ResendResponse;
import com.expedia.account.data.SignInRequestBody;
import com.expedia.account.data.VerifyRequest;
import com.expedia.account.onetap.OneTapHelper;
import com.expedia.account.server.ExpediaAccountApi;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.CarSearchUrlQueryParams;
import com.facebook.AccessToken;
import com.facebook.C18749v;
import com.facebook.login.C18692x;
import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava3.RxJava3CallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;
import ws3.AbstractC80849q;
import ws3.AbstractC80857y;
import ws3.AbstractC80858z;

/* loaded from: classes3.dex */
public class AccountService {
    private static final String PROVIDER_FACEBOOK = "Facebook";
    private ExpediaAccountApi api;
    private String clientId;
    private Integer langId;
    private AbstractC80857y observeOnScheduler;
    private OneTapHelper oneTapHelper;
    private Integer siteId;
    private AbstractC80857y subscribeOnScheduler;

    public AccountService(@NonNull ExpediaAccountApi expediaAccountApi, Integer num, Integer num2, @NonNull String str, @NonNull AbstractC80857y abstractC80857y, @NonNull AbstractC80857y abstractC80857y2) {
        this.siteId = num;
        this.langId = num2;
        this.clientId = str;
        this.api = expediaAccountApi;
        this.subscribeOnScheduler = abstractC80857y;
        this.observeOnScheduler = abstractC80857y2;
    }

    private Map<String, String> getCommonParams() {
        HashMap map = new HashMap();
        map.put(CarSearchUrlQueryParams.PARAM_LANGID, Integer.toString(this.langId.intValue()));
        map.put("siteid", Integer.toString(this.siteId.intValue()));
        map.put("clientid", this.clientId);
        map.put("sourceType", Constants.API_PAYLOAD_MOBILEAPP);
        return map;
    }

    public AbstractC80849q<AccountResponse> createUser(PartialUser partialUser) {
        return this.api.createUser(partialUser.email, partialUser.password, partialUser.firstName, partialUser.lastName, partialUser.expediaEmailOptIn, true, partialUser.enrollInLoyalty, partialUser.recaptchaResponseToken, getCommonParams()).subscribeOn(this.subscribeOnScheduler).observeOn(this.observeOnScheduler);
    }

    public AbstractC80858z<Response<EscalateResponse>> escalate(MFAEscalate mFAEscalate) {
        return this.api.escalate(mFAEscalate, getCommonParams()).m255848s(this.subscribeOnScheduler).m255844n(this.observeOnScheduler);
    }

    public AbstractC80849q<FacebookLinkResponse> facebookAutoLogin(String str, String str2) {
        return this.api.facebookAutoLogin(PROVIDER_FACEBOOK, str, str2).subscribeOn(this.subscribeOnScheduler).observeOn(this.observeOnScheduler);
    }

    public AbstractC80849q<FacebookLinkResponse> facebookLinkExistingAccount(String str, String str2, String str3, String str4) {
        return this.api.facebookLinkExistingAccount(PROVIDER_FACEBOOK, str, str2, str3, str4).subscribeOn(this.subscribeOnScheduler).observeOn(this.observeOnScheduler);
    }

    public AbstractC80849q<FacebookLinkResponse> facebookLinkNewAccount(String str, String str2, String str3) {
        return this.api.facebookLinkNewAccount(PROVIDER_FACEBOOK, str, str2, str3).subscribeOn(this.subscribeOnScheduler).observeOn(this.observeOnScheduler);
    }

    public void facebookLogOut() {
        if (C18749v.m49414F()) {
            C18692x.m49270i().m49280m();
        }
    }

    public AbstractC80849q<FacebookLinkResponse> facebookReauth(Context context) {
        C18749v.m49420M(context);
        AccessToken accessTokenM48627d = AccessToken.m48627d();
        return (accessTokenM48627d == null || accessTokenM48627d.m48641q() || accessTokenM48627d.m48632f().contains("email")) ? AbstractC80849q.empty() : facebookAutoLogin(accessTokenM48627d.getUserId(), accessTokenM48627d.getToken());
    }

    public void googleLogOut(Context context) {
        GoogleSignIn.getClient(context, new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN).build()).signOut();
        this.oneTapHelper.signOut(context);
    }

    public AbstractC80849q<GoogleSignInResponse> googleSignIn(String str, String str2) {
        return this.api.googleSignIn(str, str2).subscribeOn(this.subscribeOnScheduler).observeOn(this.observeOnScheduler);
    }

    public boolean isFacebookSignedIn(Context context) {
        C18749v.m49420M(context);
        return AccessToken.m48627d() != null;
    }

    public boolean isGoogleSignedIn(Context context) {
        return GoogleSignIn.getLastSignedInAccount(context) != null;
    }

    public AbstractC80849q<JoinRewardsResponse> joinRewards() {
        return this.api.joinRewards().subscribeOn(this.subscribeOnScheduler).observeOn(this.observeOnScheduler);
    }

    public AbstractC80858z<ResendResponse> resend(String str, String str2) {
        return this.api.resend(new ResendRequest(str, str2), getCommonParams()).m255848s(this.subscribeOnScheduler).m255844n(this.observeOnScheduler);
    }

    public AbstractC80858z<Response<MFAAccountResponse>> signIn(String str, String str2, String str3) {
        return this.api.signIn(new SignInRequestBody(str, str2, true, str3, Integer.toString(this.langId.intValue())), getCommonParams()).m255848s(this.subscribeOnScheduler).m255844n(this.observeOnScheduler);
    }

    public AbstractC80849q<AccountResponse> signInProfileOnly() {
        return this.api.signInProfileOnly(true, getCommonParams()).subscribeOn(this.subscribeOnScheduler).observeOn(this.observeOnScheduler);
    }

    public AbstractC80858z<Response<MFAAccountResponse>> verify(String str, String str2, String str3, String str4, String str5) {
        return this.api.verify(new VerifyRequest(str, str2, true, str3, str4, str5), getCommonParams()).m255848s(this.subscribeOnScheduler).m255844n(this.observeOnScheduler);
    }

    public AccountService(OkHttpClient okHttpClient, String str, int i14, int i15, String str2, final String str3, AbstractC80857y abstractC80857y, AbstractC80857y abstractC80857y2, OneTapHelper oneTapHelper) {
        this.siteId = Integer.valueOf(i14);
        this.langId = Integer.valueOf(i15);
        this.clientId = str2;
        this.subscribeOnScheduler = abstractC80857y;
        this.observeOnScheduler = abstractC80857y2;
        this.oneTapHelper = oneTapHelper;
        if (str.startsWith(CarSearchUrlQueryParams.SCHEME_HTTPS)) {
            OkHttpClient.Builder builderNewBuilder = okHttpClient.newBuilder();
            if (!TextUtils.isEmpty(str3)) {
                builderNewBuilder.addInterceptor(new Interceptor() { // from class: com.expedia.account.AccountService.1
                    @Override // okhttp3.Interceptor
                    public okhttp3.Response intercept(Interceptor.Chain chain) throws IOException {
                        Request.Builder builderNewBuilder2 = chain.request().newBuilder();
                        builderNewBuilder2.addHeader("User-Agent", str3);
                        return chain.proceed(builderNewBuilder2.build());
                    }
                });
            }
            this.api = (ExpediaAccountApi) new Retrofit.Builder().baseUrl(str).client(builderNewBuilder.build()).addConverterFactory(GsonConverterFactory.create()).addCallAdapterFactory(RxJava3CallAdapterFactory.create()).build().create(ExpediaAccountApi.class);
            return;
        }
        throw new IllegalArgumentException("Must use an HTTPS endpoint");
    }
}
