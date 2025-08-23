package h13;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.universallogin.UniversalLoginWebViewClientViewModel;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import d13.C21120k;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;
import t03.InterfaceC71307i;
import u03.PKCEParams;
import v03.C77013s;
import v03.InterfaceC77012r;

/* compiled from: NaverAuthURLBuilder.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u0011B;\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0011\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0016\u001a\u00020\u00152\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0018R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\n\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001d¨\u0006 "}, m122960d2 = {"Lh13/a;", "", "Lt03/i;", "clientInfoConfig", "Lv03/r;", "telemetryProvider", "Lh13/b;", "naverRedirectUriProvider", "", "naverClientId", "naverIdpId", "<init>", "(Lt03/i;Lv03/r;Lh13/b;Ljava/lang/String;Ljava/lang/String;)V", "Lu03/d;", "pkceParams", "state", "nonce", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lu03/d;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "data", "", "b", "(Ljava/util/Map;)V", "Lt03/i;", "Lv03/r;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lh13/b;", "d", "Ljava/lang/String;", "e", PhoneLaunchActivity.TAG, "social_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: h13.a */
/* loaded from: classes3.dex */
public final class C31234a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC71307i clientInfoConfig;

    /* renamed from: b, reason: from kotlin metadata */
    public final InterfaceC77012r telemetryProvider;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C31235b naverRedirectUriProvider;

    /* renamed from: d, reason: from kotlin metadata */
    public final String naverClientId;

    /* renamed from: e, reason: from kotlin metadata */
    public final String naverIdpId;

    public C31234a(@NotNull InterfaceC71307i clientInfoConfig, InterfaceC77012r interfaceC77012r, @NotNull C31235b naverRedirectUriProvider, String str, String str2) {
        Intrinsics.checkNotNullParameter(clientInfoConfig, "clientInfoConfig");
        Intrinsics.checkNotNullParameter(naverRedirectUriProvider, "naverRedirectUriProvider");
        this.clientInfoConfig = clientInfoConfig;
        this.telemetryProvider = interfaceC77012r;
        this.naverRedirectUriProvider = naverRedirectUriProvider;
        this.naverClientId = str;
        this.naverIdpId = str2;
    }

    /* renamed from: a */
    public final String m93127a(@NotNull PKCEParams pkceParams, @NotNull String state, @NotNull String nonce) {
        Intrinsics.checkNotNullParameter(pkceParams, "pkceParams");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(nonce, "nonce");
        String str = this.naverClientId;
        if (str == null || this.naverIdpId == null) {
            m93128b(C41077t.m123595o(TuplesKt.m122991a("isClientIdNull", String.valueOf(str == null)), TuplesKt.m122991a("isIdpIdNull", String.valueOf(this.naverIdpId == null))));
            return null;
        }
        HttpUrl httpUrl = HttpUrl.INSTANCE.parse(this.clientInfoConfig.getBaseEndpointURL());
        if (httpUrl != null) {
            return httpUrl.newBuilder().addPathSegments("api/v3/oauth2/authorize").addQueryParameter("response_type", UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE).addQueryParameter("state", state).addQueryParameter("code_challenge", pkceParams.getCodeChallenge()).addQueryParameter("code_challenge_method", pkceParams.getCodeChallengeMethod()).addQueryParameter("redirect_uri", this.naverRedirectUriProvider.m93129a()).addQueryParameter("client_id", this.naverClientId).addQueryParameter("idp", this.naverIdpId).addQueryParameter("nonce", nonce).build().getUrl();
        }
        m93128b(C41077t.m123595o(TuplesKt.m122991a("baseURL", this.clientInfoConfig.getBaseEndpointURL())));
        return null;
    }

    /* renamed from: b */
    public final void m93128b(Map<String, String> data) {
        InterfaceC77012r interfaceC77012r = this.telemetryProvider;
        if (interfaceC77012r != null) {
            C77013s.m241398a(interfaceC77012r, new C21120k(data));
        }
    }
}
