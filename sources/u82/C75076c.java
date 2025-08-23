package u82;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.universallogin.UniversalLoginWebViewClientViewModel;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74589u;
import v82.PKCEParams;
import yz2.EnumC86408b;
import yz2.SystemEvent;

/* compiled from: NaverAuthURLBuilder.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0001\u0010B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0015\u001a\u00020\u00142\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0018R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0017R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m122960d2 = {"Lu82/c;", "", "", "baseEndpointUrl", "Lu82/d;", "naverRedirectUriProvider", "naverClientId", "naverIdpId", "Ltz2/u;", "telemetryProvider", "<init>", "(Ljava/lang/String;Lu82/d;Ljava/lang/String;Ljava/lang/String;Ltz2/u;)V", "Lv82/e;", "pkceParams", "state", "nonce", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv82/e;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "data", "", "b", "(Ljava/util/Map;)V", "Ljava/lang/String;", "Lu82/d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", "Ltz2/u;", PhoneLaunchActivity.TAG, "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: u82.c */
/* loaded from: classes19.dex */
public final class C75076c {

    /* renamed from: g */
    public static final int f303129g = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String baseEndpointUrl;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C75077d naverRedirectUriProvider;

    /* renamed from: c, reason: from kotlin metadata */
    public final String naverClientId;

    /* renamed from: d, reason: from kotlin metadata */
    public final String naverIdpId;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74589u telemetryProvider;

    public C75076c(@NotNull String baseEndpointUrl, @NotNull C75077d naverRedirectUriProvider, String str, String str2, @NotNull InterfaceC74589u telemetryProvider) {
        Intrinsics.checkNotNullParameter(baseEndpointUrl, "baseEndpointUrl");
        Intrinsics.checkNotNullParameter(naverRedirectUriProvider, "naverRedirectUriProvider");
        Intrinsics.checkNotNullParameter(telemetryProvider, "telemetryProvider");
        this.baseEndpointUrl = baseEndpointUrl;
        this.naverRedirectUriProvider = naverRedirectUriProvider;
        this.naverClientId = str;
        this.naverIdpId = str2;
        this.telemetryProvider = telemetryProvider;
    }

    /* renamed from: a */
    public final String m235336a(@NotNull PKCEParams pkceParams, @NotNull String state, @NotNull String nonce) {
        Intrinsics.checkNotNullParameter(pkceParams, "pkceParams");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(nonce, "nonce");
        String str = this.naverClientId;
        if (str == null || this.naverIdpId == null) {
            m235337b(C41077t.m123595o(TuplesKt.m122991a("isClientIdNull", String.valueOf(str == null)), TuplesKt.m122991a("isIdpIdNull", String.valueOf(this.naverIdpId == null))));
            return null;
        }
        HttpUrl httpUrl = HttpUrl.INSTANCE.parse(this.baseEndpointUrl);
        if (httpUrl != null) {
            return httpUrl.newBuilder().addPathSegments("api/v3/oauth2/authorize").addQueryParameter("response_type", UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE).addQueryParameter("state", state).addQueryParameter("code_challenge", pkceParams.getCodeChallenge()).addQueryParameter("code_challenge_method", pkceParams.getCodeChallengeMethod()).addQueryParameter("redirect_uri", this.naverRedirectUriProvider.m235338a()).addQueryParameter("client_id", this.naverClientId).addQueryParameter("idp", this.naverIdpId).addQueryParameter("nonce", nonce).build().getUrl();
        }
        m235337b(C41077t.m123595o(TuplesKt.m122991a("baseURL", this.baseEndpointUrl)));
        return null;
    }

    /* renamed from: b */
    public final void m235337b(Map<String, String> data) {
        InterfaceC74589u.a.m234666c(this.telemetryProvider, new SystemEvent("Naver-NaverInvalidURLError", EnumC86408b.f356602g), data, null, null, 12, null);
    }
}
