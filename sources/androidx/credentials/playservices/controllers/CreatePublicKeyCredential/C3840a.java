package androidx.credentials.playservices.controllers.CreatePublicKeyCredential;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.util.Base64;
import android.util.Log;
import androidx.credentials.exceptions.CreateCredentialCancellationException;
import androidx.credentials.exceptions.CreateCredentialException;
import androidx.credentials.exceptions.GetCredentialCancellationException;
import androidx.credentials.exceptions.GetCredentialException;
import androidx.credentials.exceptions.GetCredentialUnknownException;
import androidx.credentials.exceptions.publickeycredential.CreatePublicKeyCredentialDomException;
import androidx.credentials.exceptions.publickeycredential.GetPublicKeyCredentialDomException;
import com.appsflyer.AppsFlyerProperties;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.universallogin.UniversalLoginWebViewClientViewModel;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.profile.utils.RewardsTrackingProviderFactoryKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TabElement;
import com.google.android.gms.auth.api.identity.BeginSignInRequest;
import com.google.android.gms.auth.api.identity.SignInCredential;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.fido.common.Transport;
import com.google.android.gms.fido.fido2.api.common.Attachment;
import com.google.android.gms.fido.fido2.api.common.AttestationConveyancePreference;
import com.google.android.gms.fido.fido2.api.common.AuthenticationExtensions;
import com.google.android.gms.fido.fido2.api.common.AuthenticatorAssertionResponse;
import com.google.android.gms.fido.fido2.api.common.AuthenticatorErrorResponse;
import com.google.android.gms.fido.fido2.api.common.AuthenticatorResponse;
import com.google.android.gms.fido.fido2.api.common.AuthenticatorSelectionCriteria;
import com.google.android.gms.fido.fido2.api.common.COSEAlgorithmIdentifier;
import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import com.google.android.gms.fido.fido2.api.common.ErrorCode;
import com.google.android.gms.fido.fido2.api.common.FidoAppIdExtension;
import com.google.android.gms.fido.fido2.api.common.GoogleThirdPartyPaymentExtension;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredential;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialCreationOptions;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialDescriptor;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialParameters;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialRpEntity;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialUserEntity;
import com.google.android.gms.fido.fido2.api.common.ResidentKeyRequirement;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethodExtension;
import com.google.android.gms.fido.u2f.api.common.ClientData;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p594s3.C67134f;
import p594s3.C67161s0;
import p609t3.AbstractC71404e;
import p609t3.C71396a;
import p609t3.C71398b;
import p609t3.C71399b0;
import p609t3.C71402d;
import p609t3.C71405f;
import p609t3.C71411l;
import p609t3.C71413n;
import p609t3.C71415p;
import p609t3.C71417r;
import p609t3.C71418s;
import p609t3.C71423x;
import p609t3.C71425z;

/* compiled from: PublicKeyCredentialControllerUtility.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00022\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, m122960d2 = {"Landroidx/credentials/playservices/controllers/CreatePublicKeyCredential/a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "credentials-play-services-auth_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.credentials.playservices.controllers.CreatePublicKeyCredential.a */
/* loaded from: classes.dex */
public final class C3840a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: b */
    @NotNull
    public static final String f21378b = "clientDataJSON";

    /* renamed from: c */
    @NotNull
    public static final String f21379c = "attestationObject";

    /* renamed from: d */
    @NotNull
    public static final String f21380d = "authenticatorData";

    /* renamed from: e */
    @NotNull
    public static final String f21381e = "signature";

    /* renamed from: f */
    @NotNull
    public static final String f21382f = "userHandle";

    /* renamed from: g */
    @NotNull
    public static final String f21383g = ReqResponseLog.KEY_RESPONSE;

    /* renamed from: h */
    @NotNull
    public static final String f21384h = "id";

    /* renamed from: i */
    @NotNull
    public static final String f21385i = "rawId";

    /* renamed from: j */
    @NotNull
    public static final String f21386j = "type";

    /* renamed from: k */
    @NotNull
    public static final String f21387k = "rpId";

    /* renamed from: l */
    @NotNull
    public static final String f21388l = ClientData.KEY_CHALLENGE;

    /* renamed from: m */
    @NotNull
    public static final String f21389m = AppsFlyerProperties.APP_ID;

    /* renamed from: n */
    @NotNull
    public static final String f21390n = "thirdPartyPayment";

    /* renamed from: o */
    @NotNull
    public static final String f21391o = "authenticatorSelection";

    /* renamed from: p */
    @NotNull
    public static final String f21392p = "requireResidentKey";

    /* renamed from: q */
    @NotNull
    public static final String f21393q = "residentKey";

    /* renamed from: r */
    @NotNull
    public static final String f21394r = "authenticatorAttachment";

    /* renamed from: s */
    @NotNull
    public static final String f21395s = "timeout";

    /* renamed from: t */
    @NotNull
    public static final String f21396t = "excludeCredentials";

    /* renamed from: u */
    @NotNull
    public static final String f21397u = "transports";

    /* renamed from: v */
    @NotNull
    public static final String f21398v = "rp";

    /* renamed from: w */
    @NotNull
    public static final String f21399w = "name";

    /* renamed from: x */
    @NotNull
    public static final String f21400x = IconElement.JSON_PROPERTY_ICON;

    /* renamed from: y */
    @NotNull
    public static final String f21401y = "alg";

    /* renamed from: z */
    @NotNull
    public static final String f21402z = RewardsTrackingProviderFactoryKt.USER;

    /* renamed from: A */
    @NotNull
    public static final String f21366A = TabElement.JSON_PROPERTY_DISPLAY_NAME;

    /* renamed from: B */
    @NotNull
    public static final String f21367B = "userVerificationMethod";

    /* renamed from: C */
    @NotNull
    public static final String f21368C = "keyProtectionType";

    /* renamed from: D */
    @NotNull
    public static final String f21369D = "matcherProtectionType";

    /* renamed from: E */
    @NotNull
    public static final String f21370E = GraphQLAction.JSON_PROPERTY_EXTENSIONS;

    /* renamed from: F */
    @NotNull
    public static final String f21371F = "attestation";

    /* renamed from: G */
    @NotNull
    public static final String f21372G = "pubKeyCredParams";

    /* renamed from: H */
    @NotNull
    public static final String f21373H = "clientExtensionResults";

    /* renamed from: I */
    @NotNull
    public static final String f21374I = "rk";

    /* renamed from: J */
    @NotNull
    public static final String f21375J = "credProps";

    /* renamed from: K */
    @NotNull
    public static final LinkedHashMap<ErrorCode, AbstractC71404e> f21376K = C41077t.m123593m(TuplesKt.m122991a(ErrorCode.UNKNOWN_ERR, new C71399b0()), TuplesKt.m122991a(ErrorCode.ABORT_ERR, new C71396a()), TuplesKt.m122991a(ErrorCode.ATTESTATION_NOT_PRIVATE_ERR, new C71417r()), TuplesKt.m122991a(ErrorCode.CONSTRAINT_ERR, new C71398b()), TuplesKt.m122991a(ErrorCode.DATA_ERR, new C71402d()), TuplesKt.m122991a(ErrorCode.INVALID_STATE_ERR, new C71411l()), TuplesKt.m122991a(ErrorCode.ENCODING_ERR, new C71405f()), TuplesKt.m122991a(ErrorCode.NETWORK_ERR, new C71413n()), TuplesKt.m122991a(ErrorCode.NOT_ALLOWED_ERR, new C71415p()), TuplesKt.m122991a(ErrorCode.NOT_SUPPORTED_ERR, new C71418s()), TuplesKt.m122991a(ErrorCode.SECURITY_ERR, new C71423x()), TuplesKt.m122991a(ErrorCode.TIMEOUT_ERR, new C71425z()));

    /* compiled from: PublicKeyCredentialControllerUtility.kt */
    @Metadata(m122959d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b1\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020!2\u0006\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u0004\u0018\u00010%2\u0006\u0010\u0018\u001a\u00020$¢\u0006\u0004\b&\u0010'J!\u0010,\u001a\u00020+2\u0006\u0010)\u001a\u00020(2\b\u0010*\u001a\u0004\u0018\u00010\u0019H\u0000¢\u0006\u0004\b,\u0010-J\u001f\u00101\u001a\u0002002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010/\u001a\u00020.H\u0000¢\u0006\u0004\b1\u00102J\u001f\u00103\u001a\u0002002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010/\u001a\u00020.H\u0000¢\u0006\u0004\b3\u00102J\u001f\u00104\u001a\u0002002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010/\u001a\u00020.H\u0000¢\u0006\u0004\b4\u00102J\u001f\u00105\u001a\u0002002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010/\u001a\u00020.H\u0000¢\u0006\u0004\b5\u00102J\u001f\u00106\u001a\u0002002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010/\u001a\u00020.H\u0000¢\u0006\u0004\b6\u00102J\u001f\u00107\u001a\u0002002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010/\u001a\u00020.H\u0000¢\u0006\u0004\b7\u00102J\u0015\u00109\u001a\u00020\r2\u0006\u00108\u001a\u00020\u0019¢\u0006\u0004\b9\u0010:J\u0015\u0010=\u001a\u00020\b2\u0006\u0010<\u001a\u00020;¢\u0006\u0004\b=\u0010>R\u001a\u0010?\u001a\u00020\u00198\u0000X\u0080D¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u001a\u0010C\u001a\u00020\u00198\u0000X\u0080D¢\u0006\f\n\u0004\bC\u0010@\u001a\u0004\bD\u0010BR\u001a\u0010E\u001a\u00020\u00198\u0000X\u0080D¢\u0006\f\n\u0004\bE\u0010@\u001a\u0004\bF\u0010BR\u001a\u0010G\u001a\u00020\u00198\u0000X\u0080D¢\u0006\f\n\u0004\bG\u0010@\u001a\u0004\bH\u0010BR\u001a\u0010I\u001a\u00020\u00198\u0000X\u0080D¢\u0006\f\n\u0004\bI\u0010@\u001a\u0004\bJ\u0010BR\u001a\u0010K\u001a\u00020\u00198\u0000X\u0080D¢\u0006\f\n\u0004\bK\u0010@\u001a\u0004\bL\u0010BR\u001a\u0010M\u001a\u00020\u00198\u0000X\u0080D¢\u0006\f\n\u0004\bM\u0010@\u001a\u0004\bN\u0010BR\u001a\u0010O\u001a\u00020\u00198\u0000X\u0080D¢\u0006\f\n\u0004\bO\u0010@\u001a\u0004\bP\u0010BR\u001a\u0010Q\u001a\u00020\u00198\u0000X\u0080D¢\u0006\f\n\u0004\bQ\u0010@\u001a\u0004\bR\u0010BR\u001a\u0010S\u001a\u00020\u00198\u0000X\u0080D¢\u0006\f\n\u0004\bS\u0010@\u001a\u0004\bT\u0010BR\u001a\u0010U\u001a\u00020\u00198\u0000X\u0080D¢\u0006\f\n\u0004\bU\u0010@\u001a\u0004\bV\u0010BR\u001a\u0010W\u001a\u00020\u00198\u0000X\u0080D¢\u0006\f\n\u0004\bW\u0010@\u001a\u0004\bX\u0010BR\u001a\u0010Y\u001a\u00020\u00198\u0000X\u0080D¢\u0006\f\n\u0004\bY\u0010@\u001a\u0004\bZ\u0010BR\u001a\u0010[\u001a\u00020\u00198\u0000X\u0080D¢\u0006\f\n\u0004\b[\u0010@\u001a\u0004\b\\\u0010BR\u001a\u0010]\u001a\u00020\u00198\u0000X\u0080D¢\u0006\f\n\u0004\b]\u0010@\u001a\u0004\b^\u0010BR\u001a\u0010_\u001a\u00020\u00198\u0000X\u0080D¢\u0006\f\n\u0004\b_\u0010@\u001a\u0004\b`\u0010BR\u001a\u0010a\u001a\u00020\u00198\u0000X\u0080D¢\u0006\f\n\u0004\ba\u0010@\u001a\u0004\bb\u0010BR\u001a\u0010c\u001a\u00020\u00198\u0000X\u0080D¢\u0006\f\n\u0004\bc\u0010@\u001a\u0004\bd\u0010BR\u001a\u0010e\u001a\u00020\u00198\u0000X\u0080D¢\u0006\f\n\u0004\be\u0010@\u001a\u0004\bf\u0010BR\u001a\u0010g\u001a\u00020\u00198\u0000X\u0080D¢\u0006\f\n\u0004\bg\u0010@\u001a\u0004\bh\u0010BR\u001a\u0010i\u001a\u00020\u00198\u0000X\u0080D¢\u0006\f\n\u0004\bi\u0010@\u001a\u0004\bj\u0010BR\u001a\u0010k\u001a\u00020\u00198\u0000X\u0080D¢\u0006\f\n\u0004\bk\u0010@\u001a\u0004\bl\u0010BR6\u0010p\u001a\u001e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020n0mj\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020n`o8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bp\u0010q\u001a\u0004\br\u0010sR\u0014\u0010t\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\bt\u00105R\u0014\u0010u\u001a\u00020;8\u0002X\u0082T¢\u0006\u0006\n\u0004\bu\u00104R\u0014\u0010v\u001a\u00020\u00198\u0002X\u0082T¢\u0006\u0006\n\u0004\bv\u0010@¨\u0006w"}, m122960d2 = {"Landroidx/credentials/playservices/controllers/CreatePublicKeyCredential/a$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "version", "", "F", "(Landroid/content/Context;J)Z", "Lorg/json/JSONObject;", TypeaheadConstants.RESPONSE_FORMAT, "", "h", "(Lorg/json/JSONObject;)[B", "Ls3/f;", ReqResponseLog.KEY_REQUEST, "Lcom/google/android/gms/fido/fido2/api/common/PublicKeyCredentialCreationOptions;", "d", "(Ls3/f;Landroid/content/Context;)Lcom/google/android/gms/fido/fido2/api/common/PublicKeyCredentialCreationOptions;", "e", "(Lorg/json/JSONObject;)Lcom/google/android/gms/fido/fido2/api/common/PublicKeyCredentialCreationOptions;", "Lcom/google/android/gms/auth/api/identity/SignInCredential;", "cred", "", "N", "(Lcom/google/android/gms/auth/api/identity/SignInCredential;)Ljava/lang/String;", "Ls3/s0;", "option", "Lcom/google/android/gms/auth/api/identity/BeginSignInRequest$PasskeyJsonRequestOptions;", PhoneLaunchActivity.TAG, "(Ls3/s0;)Lcom/google/android/gms/auth/api/identity/BeginSignInRequest$PasskeyJsonRequestOptions;", "Lcom/google/android/gms/auth/api/identity/BeginSignInRequest$PasskeysRequestOptions;", "g", "(Ls3/s0;)Lcom/google/android/gms/auth/api/identity/BeginSignInRequest$PasskeysRequestOptions;", "Lcom/google/android/gms/fido/fido2/api/common/PublicKeyCredential;", "Landroidx/credentials/exceptions/CreateCredentialException;", "M", "(Lcom/google/android/gms/fido/fido2/api/common/PublicKeyCredential;)Landroidx/credentials/exceptions/CreateCredentialException;", "Lcom/google/android/gms/fido/fido2/api/common/ErrorCode;", UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE, "msg", "Landroidx/credentials/exceptions/GetCredentialException;", "b", "(Lcom/google/android/gms/fido/fido2/api/common/ErrorCode;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", "Lcom/google/android/gms/fido/fido2/api/common/PublicKeyCredentialCreationOptions$Builder;", "builder", "", "H", "(Lorg/json/JSONObject;Lcom/google/android/gms/fido/fido2/api/common/PublicKeyCredentialCreationOptions$Builder;)V", "G", "I", "J", "L", "K", "str", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)[B", "", "alg", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(I)Z", "JSON_KEY_ID", "Ljava/lang/String;", "s", "()Ljava/lang/String;", "JSON_KEY_TYPE", "C", "JSON_KEY_RPID", "y", "JSON_KEY_CHALLENGE", "n", "JSON_KEY_APPID", "j", "JSON_KEY_THIRD_PARTY_PAYMENT", "z", "JSON_KEY_AUTH_SELECTION", "m", "JSON_KEY_REQUIRE_RES_KEY", Defaults.ABLY_VERSION_PARAM, "JSON_KEY_RES_KEY", "w", "JSON_KEY_AUTH_ATTACHMENT", "l", "JSON_KEY_TIMEOUT", "A", "JSON_KEY_EXCLUDE_CREDENTIALS", "p", "JSON_KEY_TRANSPORTS", "B", "JSON_KEY_RP", "x", "JSON_KEY_NAME", "t", "JSON_KEY_ICON", "r", "JSON_KEY_ALG", "i", "JSON_KEY_USER", "D", "JSON_KEY_DISPLAY_NAME", "o", "JSON_KEY_EXTENSTIONS", "q", "JSON_KEY_ATTESTATION", "k", "JSON_KEY_PUB_KEY_CRED_PARAMS", "u", "Ljava/util/LinkedHashMap;", "Lt3/e;", "Lkotlin/collections/LinkedHashMap;", "orderedErrorCodeToExceptions", "Ljava/util/LinkedHashMap;", "E", "()Ljava/util/LinkedHashMap;", "AUTH_MIN_VERSION_JSON_CREATE", "FLAGS", "TAG", "credentials-play-services-auth_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.credentials.playservices.controllers.CreatePublicKeyCredential.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: A */
        public final String m16800A() {
            return C3840a.f21395s;
        }

        @NotNull
        /* renamed from: B */
        public final String m16801B() {
            return C3840a.f21397u;
        }

        @NotNull
        /* renamed from: C */
        public final String m16802C() {
            return C3840a.f21386j;
        }

        @NotNull
        /* renamed from: D */
        public final String m16803D() {
            return C3840a.f21402z;
        }

        @NotNull
        /* renamed from: E */
        public final LinkedHashMap<ErrorCode, AbstractC71404e> m16804E() {
            return C3840a.f21376K;
        }

        /* renamed from: F */
        public final boolean m16805F(Context context, long version) throws PackageManager.NameNotFoundException {
            if (GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(context) != 0) {
                return false;
            }
            PackageManager packageManager = context.getPackageManager();
            Intrinsics.checkNotNullExpressionValue(packageManager, "context.packageManager");
            PackageInfo packageInfo = packageManager.getPackageInfo("com.google.android.gms", 0);
            Intrinsics.checkNotNullExpressionValue(packageInfo, "packageManager.getPackageInfo(packageName, 0)");
            return b.m16840a(packageInfo) > version;
        }

        /* renamed from: G */
        public final void m16806G(@NotNull JSONObject json, @NotNull PublicKeyCredentialCreationOptions.Builder builder) throws JSONException {
            Intrinsics.checkNotNullParameter(json, "json");
            Intrinsics.checkNotNullParameter(builder, "builder");
            if (json.has(m16826m())) {
                JSONObject jSONObject = json.getJSONObject(m16826m());
                AuthenticatorSelectionCriteria.Builder builder2 = new AuthenticatorSelectionCriteria.Builder();
                boolean zOptBoolean = jSONObject.optBoolean(m16835v(), false);
                String residentKey = jSONObject.optString(m16836w(), "");
                Intrinsics.checkNotNullExpressionValue(residentKey, "residentKey");
                builder2.setRequireResidentKey(Boolean.valueOf(zOptBoolean)).setResidentKeyRequirement(residentKey.length() > 0 ? ResidentKeyRequirement.fromString(residentKey) : null);
                String authenticatorAttachmentString = jSONObject.optString(m16825l(), "");
                Intrinsics.checkNotNullExpressionValue(authenticatorAttachmentString, "authenticatorAttachmentString");
                if (authenticatorAttachmentString.length() > 0) {
                    builder2.setAttachment(Attachment.fromString(authenticatorAttachmentString));
                }
                builder.setAuthenticatorSelection(builder2.build());
            }
        }

        /* renamed from: H */
        public final void m16807H(@NotNull JSONObject json, @NotNull PublicKeyCredentialCreationOptions.Builder builder) throws JSONException {
            Intrinsics.checkNotNullParameter(json, "json");
            Intrinsics.checkNotNullParameter(builder, "builder");
            if (json.has(m16830q())) {
                JSONObject jSONObject = json.getJSONObject(m16830q());
                AuthenticationExtensions.Builder builder2 = new AuthenticationExtensions.Builder();
                String appIdExtension = jSONObject.optString(m16823j(), "");
                Intrinsics.checkNotNullExpressionValue(appIdExtension, "appIdExtension");
                if (appIdExtension.length() > 0) {
                    builder2.setFido2Extension(new FidoAppIdExtension(appIdExtension));
                }
                if (jSONObject.optBoolean(m16839z(), false)) {
                    builder2.setGoogleThirdPartyPaymentExtension(new GoogleThirdPartyPaymentExtension(true));
                }
                if (jSONObject.optBoolean("uvm", false)) {
                    builder2.setUserVerificationMethodExtension(new UserVerificationMethodExtension(true));
                }
                builder.setAuthenticationExtensions(builder2.build());
            }
        }

        /* renamed from: I */
        public final void m16808I(@NotNull JSONObject json, @NotNull PublicKeyCredentialCreationOptions.Builder builder) {
            Intrinsics.checkNotNullParameter(json, "json");
            Intrinsics.checkNotNullParameter(builder, "builder");
            if (json.has(m16800A())) {
                builder.setTimeoutSeconds(Double.valueOf(json.getLong(m16800A()) / 1000));
            }
        }

        /* renamed from: J */
        public final void m16809J(@NotNull JSONObject json, @NotNull PublicKeyCredentialCreationOptions.Builder builder) throws JSONException, CreatePublicKeyCredentialDomException {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(json, "json");
            Intrinsics.checkNotNullParameter(builder, "builder");
            ArrayList arrayList2 = new ArrayList();
            if (json.has(m16829p())) {
                JSONArray jSONArray = json.getJSONArray(m16829p());
                int length = jSONArray.length();
                for (int i14 = 0; i14 < length; i14++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i14);
                    String string = jSONObject.getString(m16832s());
                    Intrinsics.checkNotNullExpressionValue(string, "descriptorJSON.getString(JSON_KEY_ID)");
                    byte[] bArrM16814a = m16814a(string);
                    String descriptorType = jSONObject.getString(m16802C());
                    Intrinsics.checkNotNullExpressionValue(descriptorType, "descriptorType");
                    if (descriptorType.length() == 0) {
                        throw new JSONException("PublicKeyCredentialDescriptor type value is not found or unexpectedly empty");
                    }
                    if (bArrM16814a.length == 0) {
                        throw new JSONException("PublicKeyCredentialDescriptor id value is not found or unexpectedly empty");
                    }
                    if (jSONObject.has(m16801B())) {
                        arrayList = new ArrayList();
                        JSONArray jSONArray2 = jSONObject.getJSONArray(m16801B());
                        int length2 = jSONArray2.length();
                        for (int i15 = 0; i15 < length2; i15++) {
                            try {
                                Transport transportFromString = Transport.fromString(jSONArray2.getString(i15));
                                Intrinsics.checkNotNullExpressionValue(transportFromString, "fromString(descriptorTransports.getString(j))");
                                arrayList.add(transportFromString);
                            } catch (Transport.UnsupportedTransportException e14) {
                                throw new CreatePublicKeyCredentialDomException(new C71405f(), e14.getMessage());
                            }
                        }
                    } else {
                        arrayList = null;
                    }
                    arrayList2.add(new PublicKeyCredentialDescriptor(descriptorType, bArrM16814a, arrayList));
                }
            }
            builder.setExcludeList(arrayList2);
            String strM16824k = m16824k();
            String str = DevicePublicKeyStringDef.NONE;
            String attestationString = json.optString(strM16824k, DevicePublicKeyStringDef.NONE);
            Intrinsics.checkNotNullExpressionValue(attestationString, "attestationString");
            if (attestationString.length() != 0) {
                str = attestationString;
            }
            builder.setAttestationConveyancePreference(AttestationConveyancePreference.fromString(str));
        }

        /* renamed from: K */
        public final void m16810K(@NotNull JSONObject json, @NotNull PublicKeyCredentialCreationOptions.Builder builder) throws JSONException {
            Intrinsics.checkNotNullParameter(json, "json");
            Intrinsics.checkNotNullParameter(builder, "builder");
            builder.setChallenge(m16821h(json));
            JSONObject jSONObject = json.getJSONObject(m16803D());
            String string = jSONObject.getString(m16832s());
            Intrinsics.checkNotNullExpressionValue(string, "user.getString(JSON_KEY_ID)");
            byte[] bArrM16814a = m16814a(string);
            String userName = jSONObject.getString(m16833t());
            String displayName = jSONObject.getString(m16828o());
            String strOptString = jSONObject.optString(m16831r(), "");
            Intrinsics.checkNotNullExpressionValue(displayName, "displayName");
            if (displayName.length() == 0) {
                throw new JSONException("PublicKeyCredentialCreationOptions UserEntity missing displayName or they are unexpectedly empty");
            }
            if (bArrM16814a.length == 0) {
                throw new JSONException("PublicKeyCredentialCreationOptions UserEntity missing user id or they are unexpectedly empty");
            }
            Intrinsics.checkNotNullExpressionValue(userName, "userName");
            if (userName.length() == 0) {
                throw new JSONException("PublicKeyCredentialCreationOptions UserEntity missing user name or they are unexpectedly empty");
            }
            builder.setUser(new PublicKeyCredentialUserEntity(bArrM16814a, userName, strOptString, displayName));
        }

        /* renamed from: L */
        public final void m16811L(@NotNull JSONObject json, @NotNull PublicKeyCredentialCreationOptions.Builder builder) throws JSONException {
            Intrinsics.checkNotNullParameter(json, "json");
            Intrinsics.checkNotNullParameter(builder, "builder");
            JSONObject jSONObject = json.getJSONObject(m16837x());
            String rpId = jSONObject.getString(m16832s());
            String rpName = jSONObject.optString(m16833t(), "");
            String strOptString = jSONObject.optString(m16831r(), "");
            Intrinsics.m123812g(strOptString);
            if (strOptString.length() == 0) {
                strOptString = null;
            }
            Intrinsics.checkNotNullExpressionValue(rpName, "rpName");
            if (rpName.length() == 0) {
                throw new JSONException("PublicKeyCredentialCreationOptions rp name is missing or unexpectedly empty");
            }
            Intrinsics.checkNotNullExpressionValue(rpId, "rpId");
            if (rpId.length() == 0) {
                throw new JSONException("PublicKeyCredentialCreationOptions rp ID is missing or unexpectedly empty");
            }
            builder.setRp(new PublicKeyCredentialRpEntity(rpId, rpName, strOptString));
            JSONArray jSONArray = json.getJSONArray(m16834u());
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            for (int i14 = 0; i14 < length; i14++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i14);
                int i15 = (int) jSONObject2.getLong(m16822i());
                String typeParam = jSONObject2.optString(m16802C(), "");
                Intrinsics.checkNotNullExpressionValue(typeParam, "typeParam");
                if (typeParam.length() == 0) {
                    throw new JSONException("PublicKeyCredentialCreationOptions PublicKeyCredentialParameter type missing or unexpectedly empty");
                }
                if (m16816c(i15)) {
                    arrayList.add(new PublicKeyCredentialParameters(typeParam, i15));
                }
            }
            builder.setParameters(arrayList);
        }

        /* renamed from: M */
        public final CreateCredentialException m16812M(@NotNull PublicKeyCredential cred) {
            Intrinsics.checkNotNullParameter(cred, "cred");
            AuthenticatorResponse response = cred.getResponse();
            Intrinsics.checkNotNullExpressionValue(response, "cred.response");
            if (!(response instanceof AuthenticatorErrorResponse)) {
                return null;
            }
            AuthenticatorErrorResponse authenticatorErrorResponse = (AuthenticatorErrorResponse) response;
            ErrorCode errorCode = authenticatorErrorResponse.getErrorCode();
            Intrinsics.checkNotNullExpressionValue(errorCode, "authenticatorResponse.errorCode");
            AbstractC71404e abstractC71404e = m16804E().get(errorCode);
            String errorMessage = authenticatorErrorResponse.getErrorMessage();
            if (abstractC71404e != null) {
                return (errorCode == ErrorCode.NOT_ALLOWED_ERR && errorMessage != null && StringsKt.m130301U(errorMessage, "Unable to get sync account", false, 2, null)) ? new CreateCredentialCancellationException("Passkey registration was cancelled by the user.") : new CreatePublicKeyCredentialDomException(abstractC71404e, errorMessage);
            }
            return new CreatePublicKeyCredentialDomException(new C71399b0(), "unknown fido gms exception - " + errorMessage);
        }

        @NotNull
        /* renamed from: N */
        public final String m16813N(@NotNull SignInCredential cred) throws GetCredentialException {
            Intrinsics.checkNotNullParameter(cred, "cred");
            JSONObject jSONObject = new JSONObject();
            PublicKeyCredential publicKeyCredential = cred.getPublicKeyCredential();
            AuthenticatorResponse response = publicKeyCredential != null ? publicKeyCredential.getResponse() : null;
            Intrinsics.m123812g(response);
            if (response instanceof AuthenticatorErrorResponse) {
                AuthenticatorErrorResponse authenticatorErrorResponse = (AuthenticatorErrorResponse) response;
                ErrorCode errorCode = authenticatorErrorResponse.getErrorCode();
                Intrinsics.checkNotNullExpressionValue(errorCode, "authenticatorResponse.errorCode");
                throw m16815b(errorCode, authenticatorErrorResponse.getErrorMessage());
            }
            if (!(response instanceof AuthenticatorAssertionResponse)) {
                Log.e("PublicKeyUtility", "AuthenticatorResponse expected assertion response but got: " + response.getClass().getName());
                String string = jSONObject.toString();
                Intrinsics.checkNotNullExpressionValue(string, "json.toString()");
                return string;
            }
            try {
                String json = publicKeyCredential.toJson();
                Intrinsics.checkNotNullExpressionValue(json, "publicKeyCred.toJson()");
                return json;
            } catch (Throwable th4) {
                throw new GetCredentialUnknownException("The PublicKeyCredential response json had an unexpected exception when parsing: " + th4.getMessage());
            }
        }

        @NotNull
        /* renamed from: a */
        public final byte[] m16814a(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "str");
            byte[] bArrDecode = Base64.decode(str, 11);
            Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(str, FLAGS)");
            return bArrDecode;
        }

        @NotNull
        /* renamed from: b */
        public final GetCredentialException m16815b(@NotNull ErrorCode code, String msg) {
            Intrinsics.checkNotNullParameter(code, "code");
            AbstractC71404e abstractC71404e = m16804E().get(code);
            if (abstractC71404e != null) {
                return (code == ErrorCode.NOT_ALLOWED_ERR && msg != null && StringsKt.m130301U(msg, "Unable to get sync account", false, 2, null)) ? new GetCredentialCancellationException("Passkey retrieval was cancelled by the user.") : new GetPublicKeyCredentialDomException(abstractC71404e, msg);
            }
            return new GetPublicKeyCredentialDomException(new C71399b0(), "unknown fido gms exception - " + msg);
        }

        /* renamed from: c */
        public final boolean m16816c(int alg) {
            try {
                COSEAlgorithmIdentifier.fromCoseValue(alg);
                return true;
            } catch (Throwable unused) {
                return false;
            }
        }

        @JvmStatic
        @NotNull
        /* renamed from: d */
        public final PublicKeyCredentialCreationOptions m16817d(@NotNull C67134f request, @NotNull Context context) {
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(context, "context");
            return m16805F(context, 241217000L) ? new PublicKeyCredentialCreationOptions(request.getRequestJson()) : m16818e(new JSONObject(request.getRequestJson()));
        }

        @NotNull
        /* renamed from: e */
        public final PublicKeyCredentialCreationOptions m16818e(@NotNull JSONObject json) throws JSONException, CreatePublicKeyCredentialDomException {
            Intrinsics.checkNotNullParameter(json, "json");
            PublicKeyCredentialCreationOptions.Builder builder = new PublicKeyCredentialCreationOptions.Builder();
            m16810K(json, builder);
            m16811L(json, builder);
            m16809J(json, builder);
            m16808I(json, builder);
            m16806G(json, builder);
            m16807H(json, builder);
            PublicKeyCredentialCreationOptions publicKeyCredentialCreationOptionsBuild = builder.build();
            Intrinsics.checkNotNullExpressionValue(publicKeyCredentialCreationOptionsBuild, "builder.build()");
            return publicKeyCredentialCreationOptionsBuild;
        }

        @NotNull
        /* renamed from: f */
        public final BeginSignInRequest.PasskeyJsonRequestOptions m16819f(@NotNull C67161s0 option) {
            Intrinsics.checkNotNullParameter(option, "option");
            BeginSignInRequest.PasskeyJsonRequestOptions passkeyJsonRequestOptionsBuild = new BeginSignInRequest.PasskeyJsonRequestOptions.Builder().setSupported(true).setRequestJson(option.getRequestJson()).build();
            Intrinsics.checkNotNullExpressionValue(passkeyJsonRequestOptionsBuild, "Builder()\n              …\n                .build()");
            return passkeyJsonRequestOptionsBuild;
        }

        @Deprecated
        @NotNull
        /* renamed from: g */
        public final BeginSignInRequest.PasskeysRequestOptions m16820g(@NotNull C67161s0 option) throws JSONException {
            Intrinsics.checkNotNullParameter(option, "option");
            JSONObject jSONObject = new JSONObject(option.getRequestJson());
            String rpId = jSONObject.optString(m16838y(), "");
            Intrinsics.checkNotNullExpressionValue(rpId, "rpId");
            if (rpId.length() == 0) {
                throw new JSONException("GetPublicKeyCredentialOption - rpId not specified in the request or is unexpectedly empty");
            }
            BeginSignInRequest.PasskeysRequestOptions passkeysRequestOptionsBuild = new BeginSignInRequest.PasskeysRequestOptions.Builder().setSupported(true).setRpId(rpId).setChallenge(m16821h(jSONObject)).build();
            Intrinsics.checkNotNullExpressionValue(passkeysRequestOptionsBuild, "Builder()\n              …\n                .build()");
            return passkeysRequestOptionsBuild;
        }

        /* renamed from: h */
        public final byte[] m16821h(JSONObject json) throws JSONException {
            String challengeB64 = json.optString(m16827n(), "");
            Intrinsics.checkNotNullExpressionValue(challengeB64, "challengeB64");
            if (challengeB64.length() != 0) {
                return m16814a(challengeB64);
            }
            throw new JSONException("Challenge not found in request or is unexpectedly empty");
        }

        @NotNull
        /* renamed from: i */
        public final String m16822i() {
            return C3840a.f21401y;
        }

        @NotNull
        /* renamed from: j */
        public final String m16823j() {
            return C3840a.f21389m;
        }

        @NotNull
        /* renamed from: k */
        public final String m16824k() {
            return C3840a.f21371F;
        }

        @NotNull
        /* renamed from: l */
        public final String m16825l() {
            return C3840a.f21394r;
        }

        @NotNull
        /* renamed from: m */
        public final String m16826m() {
            return C3840a.f21391o;
        }

        @NotNull
        /* renamed from: n */
        public final String m16827n() {
            return C3840a.f21388l;
        }

        @NotNull
        /* renamed from: o */
        public final String m16828o() {
            return C3840a.f21366A;
        }

        @NotNull
        /* renamed from: p */
        public final String m16829p() {
            return C3840a.f21396t;
        }

        @NotNull
        /* renamed from: q */
        public final String m16830q() {
            return C3840a.f21370E;
        }

        @NotNull
        /* renamed from: r */
        public final String m16831r() {
            return C3840a.f21400x;
        }

        @NotNull
        /* renamed from: s */
        public final String m16832s() {
            return C3840a.f21384h;
        }

        @NotNull
        /* renamed from: t */
        public final String m16833t() {
            return C3840a.f21399w;
        }

        @NotNull
        /* renamed from: u */
        public final String m16834u() {
            return C3840a.f21372G;
        }

        @NotNull
        /* renamed from: v */
        public final String m16835v() {
            return C3840a.f21392p;
        }

        @NotNull
        /* renamed from: w */
        public final String m16836w() {
            return C3840a.f21393q;
        }

        @NotNull
        /* renamed from: x */
        public final String m16837x() {
            return C3840a.f21398v;
        }

        @NotNull
        /* renamed from: y */
        public final String m16838y() {
            return C3840a.f21387k;
        }

        @NotNull
        /* renamed from: z */
        public final String m16839z() {
            return C3840a.f21390n;
        }

        public Companion() {
        }
    }

    /* compiled from: PublicKeyCredentialControllerUtility.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Landroidx/credentials/playservices/controllers/CreatePublicKeyCredential/a$b;", "", "<init>", "()V", "Landroid/content/pm/PackageInfo;", "info", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/pm/PackageInfo;)J", "credentials-play-services-auth_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.credentials.playservices.controllers.CreatePublicKeyCredential.a$b */
    public static final class b {

        /* renamed from: a */
        @NotNull
        public static final b f21403a = new b();

        @JvmStatic
        /* renamed from: a */
        public static final long m16840a(@NotNull PackageInfo info) {
            Intrinsics.checkNotNullParameter(info, "info");
            return info.getLongVersionCode();
        }
    }
}
