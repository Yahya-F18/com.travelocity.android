package com.facebook.login;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import android.util.Log;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.universallogin.UniversalLoginWebViewClientViewModel;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.facebook.AccessToken;
import com.facebook.AuthenticationToken;
import com.facebook.C18593b0;
import com.facebook.C18749v;
import com.facebook.EnumC18606g;
import com.facebook.FacebookException;
import com.facebook.FacebookRequestError;
import com.facebook.FacebookServiceException;
import com.facebook.GraphRequest;
import com.facebook.login.LoginClient;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import oi3.C57569k0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;
import yh3.C85456c0;

/* compiled from: LoginMethodHandler.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010%\n\u0002\b\r\b'\u0018\u0000 @2\u00020\u0001:\u0001'B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0014\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\f\u0010\rJ)\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0014¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\u001eH\u0014¢\u0006\u0004\b\"\u0010#J#\u0010'\u001a\u00020\u00172\b\u0010$\u001a\u0004\u0018\u00010\u001e2\b\u0010&\u001a\u0004\u0018\u00010%H\u0014¢\u0006\u0004\b'\u0010(J\u0019\u0010*\u001a\u00020\u00172\b\u0010)\u001a\u0004\u0018\u00010\u001eH\u0014¢\u0006\u0004\b*\u0010+J\u001f\u0010.\u001a\u00020,2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010-\u001a\u00020,H\u0014¢\u0006\u0004\b.\u0010/J\u001f\u00102\u001a\u00020\u00172\u0006\u00100\u001a\u00020\u00062\u0006\u00101\u001a\u00020\u000bH\u0016¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0012H\u0016¢\u0006\u0004\b4\u0010\u0016R4\u0010<\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u001e\u0018\u0001058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b8\u0010=\u001a\u0004\b6\u0010>\"\u0004\b?\u0010\u0005R\u0014\u0010A\u001a\u00020\u001e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b@\u0010 ¨\u0006B"}, m122960d2 = {"Lcom/facebook/login/LoginMethodHandler;", "Landroid/os/Parcelable;", "Lcom/facebook/login/LoginClient;", "loginClient", "<init>", "(Lcom/facebook/login/LoginClient;)V", "Landroid/os/Parcel;", "source", "(Landroid/os/Parcel;)V", "Lcom/facebook/login/LoginClient$Request;", ReqResponseLog.KEY_REQUEST, "", "q", "(Lcom/facebook/login/LoginClient$Request;)I", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "", "j", "(IILandroid/content/Intent;)Z", "i", "()Z", "", "b", "()V", "Lorg/json/JSONObject;", "param", "n", "(Lorg/json/JSONObject;)V", "", "g", "()Ljava/lang/String;", "authId", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;)Ljava/lang/String;", Element.JSON_PROPERTY_KEY, "", "value", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/Object;)V", "e2e", "h", "(Ljava/lang/String;)V", "Landroid/os/Bundle;", "values", "k", "(Lcom/facebook/login/LoginClient$Request;Landroid/os/Bundle;)Landroid/os/Bundle;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "p", "", "d", "Ljava/util/Map;", "e", "()Ljava/util/Map;", "setMethodLoggingExtras", "(Ljava/util/Map;)V", "methodLoggingExtras", "Lcom/facebook/login/LoginClient;", "()Lcom/facebook/login/LoginClient;", "o", PhoneLaunchActivity.TAG, "nameForLogging", "facebook-common_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* loaded from: classes9.dex */
public abstract class LoginMethodHandler implements Parcelable {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d, reason: from kotlin metadata */
    public Map<String, String> methodLoggingExtras;

    /* renamed from: e, reason: from kotlin metadata */
    public LoginClient loginClient;

    /* compiled from: LoginMethodHandler.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ+\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0011\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u0011\u0010\nJ=\u0010\u0014\u001a\u0004\u0018\u00010\u000e2\u0010\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00122\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u00068\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u00068\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u00068\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u001c\u0010\u001a¨\u0006\u001d"}, m122960d2 = {"Lcom/facebook/login/LoginMethodHandler$a;", "", "<init>", "()V", "Landroid/os/Bundle;", "bundle", "", "expectedNonce", "Lcom/facebook/AuthenticationToken;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/os/Bundle;Ljava/lang/String;)Lcom/facebook/AuthenticationToken;", "Lcom/facebook/g;", "source", "applicationId", "Lcom/facebook/AccessToken;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/os/Bundle;Lcom/facebook/g;Ljava/lang/String;)Lcom/facebook/AccessToken;", "d", "", "requestedPermissions", "b", "(Ljava/util/Collection;Landroid/os/Bundle;Lcom/facebook/g;Ljava/lang/String;)Lcom/facebook/AccessToken;", "signedRequest", "e", "(Ljava/lang/String;)Ljava/lang/String;", "NO_SIGNED_REQUEST_ERROR_MESSAGE", "Ljava/lang/String;", "NO_USER_ID_ERROR_MESSAGE", "USER_CANCELED_LOG_IN_ERROR_MESSAGE", "facebook-common_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.facebook.login.LoginMethodHandler$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        /* renamed from: a */
        public final AccessToken m49168a(@NotNull Bundle bundle, EnumC18606g source, @NotNull String applicationId) throws NumberFormatException {
            String string;
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            Intrinsics.checkNotNullParameter(applicationId, "applicationId");
            C57569k0 c57569k0 = C57569k0.f228819a;
            Date dateM179954w = C57569k0.m179954w(bundle, "com.facebook.platform.extra.EXPIRES_SECONDS_SINCE_EPOCH", new Date(0L));
            ArrayList<String> stringArrayList = bundle.getStringArrayList("com.facebook.platform.extra.PERMISSIONS");
            String string2 = bundle.getString("com.facebook.platform.extra.ACCESS_TOKEN");
            Date dateM179954w2 = C57569k0.m179954w(bundle, "com.facebook.platform.extra.EXTRA_DATA_ACCESS_EXPIRATION_TIME", new Date(0L));
            if (string2 == null || string2.length() == 0 || (string = bundle.getString("com.facebook.platform.extra.USER_ID")) == null || string.length() == 0) {
                return null;
            }
            return new AccessToken(string2, applicationId, string, stringArrayList, null, null, source, dateM179954w, new Date(), dateM179954w2, bundle.getString("graph_domain"));
        }

        @JvmStatic
        /* renamed from: b */
        public final AccessToken m49169b(Collection<String> requestedPermissions, @NotNull Bundle bundle, EnumC18606g source, @NotNull String applicationId) throws FacebookException, NumberFormatException {
            Collection<String> collectionM123521h;
            ArrayList arrayListM123521h;
            ArrayList arrayListM123521h2;
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            Intrinsics.checkNotNullParameter(applicationId, "applicationId");
            C57569k0 c57569k0 = C57569k0.f228819a;
            Date dateM179954w = C57569k0.m179954w(bundle, "expires_in", new Date());
            String string = bundle.getString("access_token");
            if (string == null) {
                return null;
            }
            Date dateM179954w2 = C57569k0.m179954w(bundle, "data_access_expiration_time", new Date(0L));
            String string2 = bundle.getString("granted_scopes");
            if (string2 == null || string2.length() <= 0) {
                collectionM123521h = requestedPermissions;
            } else {
                Object[] array = StringsKt.split$default(string2, new String[]{","}, false, 0, 6, null).toArray(new String[0]);
                if (array == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
                String[] strArr = (String[]) array;
                collectionM123521h = C41063f.m123521h(Arrays.copyOf(strArr, strArr.length));
            }
            String string3 = bundle.getString("denied_scopes");
            if (string3 == null || string3.length() <= 0) {
                arrayListM123521h = null;
            } else {
                Object[] array2 = StringsKt.split$default(string3, new String[]{","}, false, 0, 6, null).toArray(new String[0]);
                if (array2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
                String[] strArr2 = (String[]) array2;
                arrayListM123521h = C41063f.m123521h(Arrays.copyOf(strArr2, strArr2.length));
            }
            String string4 = bundle.getString("expired_scopes");
            if (string4 == null || string4.length() <= 0) {
                arrayListM123521h2 = null;
            } else {
                Object[] array3 = StringsKt.split$default(string4, new String[]{","}, false, 0, 6, null).toArray(new String[0]);
                if (array3 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
                String[] strArr3 = (String[]) array3;
                arrayListM123521h2 = C41063f.m123521h(Arrays.copyOf(strArr3, strArr3.length));
            }
            if (C57569k0.m179918X(string)) {
                return null;
            }
            return new AccessToken(string, applicationId, m49172e(bundle.getString("signed_request")), collectionM123521h, arrayListM123521h, arrayListM123521h2, source, dateM179954w, new Date(), dateM179954w2, bundle.getString("graph_domain"));
        }

        @JvmStatic
        /* renamed from: c */
        public final AuthenticationToken m49170c(@NotNull Bundle bundle, String expectedNonce) throws FacebookException {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            String string = bundle.getString("com.facebook.platform.extra.ID_TOKEN");
            if (string == null || string.length() == 0 || expectedNonce == null || expectedNonce.length() == 0) {
                return null;
            }
            try {
                return new AuthenticationToken(string, expectedNonce);
            } catch (Exception e14) {
                throw new FacebookException(e14.getMessage());
            }
        }

        @JvmStatic
        /* renamed from: d */
        public final AuthenticationToken m49171d(@NotNull Bundle bundle, String expectedNonce) throws FacebookException {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            String string = bundle.getString("id_token");
            if (string == null || string.length() == 0 || expectedNonce == null || expectedNonce.length() == 0) {
                return null;
            }
            try {
                return new AuthenticationToken(string, expectedNonce);
            } catch (Exception e14) {
                throw new FacebookException(e14.getMessage(), e14);
            }
        }

        @JvmStatic
        @NotNull
        /* renamed from: e */
        public final String m49172e(String signedRequest) throws JSONException, FacebookException {
            Object[] array;
            if (signedRequest == null || signedRequest.length() == 0) {
                throw new FacebookException("Authorization response does not contain the signed_request");
            }
            try {
                array = StringsKt.split$default(signedRequest, new String[]{TypeaheadConstants.DOT_VALUE}, false, 0, 6, null).toArray(new String[0]);
            } catch (UnsupportedEncodingException | JSONException unused) {
            }
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            String[] strArr = (String[]) array;
            if (strArr.length == 2) {
                byte[] data = Base64.decode(strArr[1], 0);
                Intrinsics.checkNotNullExpressionValue(data, "data");
                String string = new JSONObject(new String(data, Charsets.UTF_8)).getString("user_id");
                Intrinsics.checkNotNullExpressionValue(string, "jsonObject.getString(\"user_id\")");
                return string;
            }
            throw new FacebookException("Failed to retrieve user_id from signed_request");
        }

        public Companion() {
        }
    }

    public LoginMethodHandler(@NotNull LoginClient loginClient) {
        Intrinsics.checkNotNullParameter(loginClient, "loginClient");
        m49167o(loginClient);
    }

    /* renamed from: a */
    public void m49160a(String key, Object value) {
        if (this.methodLoggingExtras == null) {
            this.methodLoggingExtras = new HashMap();
        }
        Map<String, String> map = this.methodLoggingExtras;
        if (map == null) {
            return;
        }
        map.put(key, value == null ? null : value.toString());
    }

    @NotNull
    /* renamed from: c */
    public String m49161c(@NotNull String authId) {
        Intrinsics.checkNotNullParameter(authId, "authId");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("0_auth_logger_id", authId);
            jSONObject.put("3_method", getNameForLogging());
            mo49013n(jSONObject);
        } catch (JSONException e14) {
            Log.w("LoginMethodHandler", Intrinsics.m123821p("Error creating client state json: ", e14.getMessage()));
        }
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "param.toString()");
        return string;
    }

    @NotNull
    /* renamed from: d */
    public final LoginClient m49162d() {
        LoginClient loginClient = this.loginClient;
        if (loginClient != null) {
            return loginClient;
        }
        Intrinsics.m123828w("loginClient");
        throw null;
    }

    /* renamed from: e */
    public final Map<String, String> m49163e() {
        return this.methodLoggingExtras;
    }

    @NotNull
    /* renamed from: f */
    public abstract String getNameForLogging();

    @NotNull
    /* renamed from: g */
    public String getValidRedirectURI() {
        return "fb" + C18749v.m49443m() + "://authorize/";
    }

    /* renamed from: h */
    public void m49164h(String e2e) {
        LoginClient.Request requestM49108q = m49162d().getPendingRequest();
        String strM49120a = requestM49108q == null ? null : requestM49108q.getApplicationId();
        if (strM49120a == null) {
            strM49120a = C18749v.m49443m();
        }
        C85456c0 c85456c0 = new C85456c0(m49162d().m49102i(), strM49120a);
        Bundle bundle = new Bundle();
        bundle.putString("fb_web_login_e2e", e2e);
        bundle.putLong("fb_web_login_switchback_time", System.currentTimeMillis());
        bundle.putString("app_id", strM49120a);
        c85456c0.m268498h("fb_dialogs_web_login_dialog_complete", null, bundle);
    }

    /* renamed from: i */
    public boolean mo49165i() {
        return false;
    }

    /* renamed from: j */
    public boolean mo49012j(int requestCode, int resultCode, Intent data) {
        return false;
    }

    @NotNull
    /* renamed from: k */
    public Bundle m49166k(@NotNull LoginClient.Request request, @NotNull Bundle values) throws FacebookException {
        GraphRequest graphRequestM49214a;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(values, "values");
        String string = values.getString(UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE);
        if (C57569k0.m179918X(string)) {
            throw new FacebookException("No code param found from the request");
        }
        if (string == null) {
            graphRequestM49214a = null;
        } else {
            C18671c0 c18671c0 = C18671c0.f60789a;
            String validRedirectURI = getValidRedirectURI();
            String strM49125f = request.getCodeVerifier();
            if (strM49125f == null) {
                strM49125f = "";
            }
            graphRequestM49214a = C18671c0.m49214a(string, validRedirectURI, strM49125f);
        }
        if (graphRequestM49214a == null) {
            throw new FacebookException("Failed to create code exchange request");
        }
        C18593b0 c18593b0M48725k = graphRequestM49214a.m48725k();
        FacebookRequestError error = c18593b0M48725k.getError();
        if (error != null) {
            throw new FacebookServiceException(error, error.m48692c());
        }
        try {
            JSONObject graphObject = c18593b0M48725k.getGraphObject();
            String string2 = graphObject != null ? graphObject.getString("access_token") : null;
            if (graphObject == null || C57569k0.m179918X(string2)) {
                throw new FacebookException("No access token found from result");
            }
            values.putString("access_token", string2);
            if (graphObject.has("id_token")) {
                values.putString("id_token", graphObject.getString("id_token"));
            }
            return values;
        } catch (JSONException e14) {
            throw new FacebookException(Intrinsics.m123821p("Fail to process code exchange response: ", e14.getMessage()));
        }
    }

    /* renamed from: n */
    public void mo49013n(@NotNull JSONObject param) throws JSONException {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    /* renamed from: o */
    public final void m49167o(@NotNull LoginClient loginClient) {
        Intrinsics.checkNotNullParameter(loginClient, "<set-?>");
        this.loginClient = loginClient;
    }

    /* renamed from: p */
    public boolean mo49085p() {
        return false;
    }

    /* renamed from: q */
    public abstract int mo49014q(@NotNull LoginClient.Request request);

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        C57569k0 c57569k0 = C57569k0.f228819a;
        C57569k0.m179902C0(dest, this.methodLoggingExtras);
    }

    public LoginMethodHandler(@NotNull Parcel source) {
        Intrinsics.checkNotNullParameter(source, "source");
        Map<String, String> mapM179946o0 = C57569k0.m179946o0(source);
        this.methodLoggingExtras = mapM179946o0 == null ? null : C41077t.m123589B(mapM179946o0);
    }

    /* renamed from: b */
    public void mo49076b() {
    }
}
