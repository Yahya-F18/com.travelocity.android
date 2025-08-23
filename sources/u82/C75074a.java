package u82;

import android.content.Context;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import b82.SocialAuthStateInputs;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.serde.Key;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.hk1;
import org.jetbrains.annotations.NotNull;
import t82.AbstractC71895l;
import t82.EnumC71894k;
import t82.SocialError;
import t82.WebViewResult;
import u82.AbstractC75075b;
import v82.C77409b;
import v82.C77411d;
import v82.PKCEParams;

/* compiled from: NaverAuthProvider.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u001b2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0017B1\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0096@¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0019\u0010\u0015J\u0017\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0011H\u0002¢\u0006\u0004\b!\u0010\u0015J'\u0010$\u001a\u00020\u00112\u0016\b\u0002\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\"H\u0002¢\u0006\u0004\b$\u0010%R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010&R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010'R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010(R\u0016\u0010\n\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010)R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010*R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010,R*\u00105\u001a\u0004\u0018\u00010.8\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b\u0014\u0010/\u0012\u0004\b4\u0010\u0015\u001a\u0004\b0\u00101\"\u0004\b2\u00103¨\u00066"}, m122960d2 = {"Lu82/a;", "Lt82/l;", "Lu82/b;", "Lu82/c;", "urlBuilder", "Lv82/d;", "pkce", "Lv82/b;", "nonceGenerator", "", "naverClientId", "Lu82/d;", "naverRedirectUriProvider", "<init>", "(Lu82/c;Lv82/d;Lv82/b;Ljava/lang/String;Lu82/d;)V", "Landroid/content/Context;", "applicationContext", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "g", "()V", "Law3/s0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Law3/s0;", PhoneLaunchActivity.TAG, "newState", "h", "(Lu82/b;)V", "Lt82/o;", "webViewResult", "e", "(Lt82/o;)V", "b", "", "errorData", "d", "(Ljava/util/Map;)V", "Lu82/c;", "Lv82/d;", "Lv82/b;", "Ljava/lang/String;", "Lu82/d;", "Law3/e0;", "Law3/e0;", "naverAuthState", "Lb82/p0;", "Lb82/p0;", "getSocialAuthStateInputs$identity_productionRelease", "()Lb82/p0;", "setSocialAuthStateInputs$identity_productionRelease", "(Lb82/p0;)V", "getSocialAuthStateInputs$identity_productionRelease$annotations", "socialAuthStateInputs", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: u82.a */
/* loaded from: classes19.dex */
public final class C75074a extends AbstractC71895l<AbstractC75075b> {

    /* renamed from: i */
    public static final int f303114i = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C75076c urlBuilder;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C77411d pkce;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C77409b nonceGenerator;

    /* renamed from: d, reason: from kotlin metadata */
    public final String naverClientId;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C75077d naverRedirectUriProvider;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AbstractC75075b> naverAuthState;

    /* renamed from: g, reason: from kotlin metadata */
    public SocialAuthStateInputs socialAuthStateInputs;

    public C75074a(@NotNull C75076c urlBuilder, @NotNull C77411d pkce, @NotNull C77409b nonceGenerator, String str, @NotNull C75077d naverRedirectUriProvider) {
        Intrinsics.checkNotNullParameter(urlBuilder, "urlBuilder");
        Intrinsics.checkNotNullParameter(pkce, "pkce");
        Intrinsics.checkNotNullParameter(nonceGenerator, "nonceGenerator");
        Intrinsics.checkNotNullParameter(naverRedirectUriProvider, "naverRedirectUriProvider");
        this.urlBuilder = urlBuilder;
        this.pkce = pkce;
        this.nonceGenerator = nonceGenerator;
        this.naverClientId = str;
        this.naverRedirectUriProvider = naverRedirectUriProvider;
        this.naverAuthState = C5629u0.m25784a(AbstractC75075b.b.f303123a);
    }

    @NotNull
    /* renamed from: a */
    public InterfaceC5625s0<AbstractC75075b> m235325a() {
        return this.naverAuthState;
    }

    /* renamed from: b */
    public final void m235326b() {
        this.socialAuthStateInputs = null;
    }

    /* renamed from: c */
    public Object m235327c(@NotNull Context context, @NotNull Continuation<? super Unit> continuation) {
        return Unit.f159932a;
    }

    /* renamed from: d */
    public final void m235328d(Map<String, String> errorData) {
        m235332h(new AbstractC75075b.SignInError(new SocialError(EnumC71894k.f288268h, null, errorData, false, 10, null)));
    }

    /* renamed from: e */
    public void m235329e(@NotNull WebViewResult webViewResult) {
        Intrinsics.checkNotNullParameter(webViewResult, "webViewResult");
        if (webViewResult.getResultCode() == 0) {
            m235326b();
            this.naverAuthState.setValue(AbstractC75075b.a.f303122a);
            return;
        }
        String error = webViewResult.getError();
        if (error != null) {
            Pair pairM122991a = TuplesKt.m122991a(Key.EVENT_NAME, "NAVER-ErrorFromRedirectURL");
            Pair pairM122991a2 = TuplesKt.m122991a("error", error);
            String errorDescription = webViewResult.getErrorDescription();
            m235328d(C41077t.m123594n(pairM122991a, pairM122991a2, TuplesKt.m122991a("error_description", errorDescription != null ? errorDescription : "")));
            m235326b();
            return;
        }
        if (webViewResult.getCode() == null) {
            m235328d(C41076s.m123584f(TuplesKt.m122991a(Key.EVENT_NAME, "NAVER-NaverNullAuthorizationCodeError")));
            m235326b();
            return;
        }
        if (webViewResult.getState() != null) {
            SocialAuthStateInputs socialAuthStateInputs = this.socialAuthStateInputs;
            if (Intrinsics.m123810e(socialAuthStateInputs != null ? socialAuthStateInputs.getState() : null, webViewResult.getState())) {
                if (webViewResult.getResultCode() != -1) {
                    m235328d(C41076s.m123584f(TuplesKt.m122991a(Key.EVENT_NAME, "NAVER-NaverWebViewResultInvalid")));
                    m235326b();
                    return;
                }
                SocialAuthStateInputs socialAuthStateInputs2 = this.socialAuthStateInputs;
                if (socialAuthStateInputs2 != null) {
                    socialAuthStateInputs2.m27415o(webViewResult.getCode());
                    String loginType = webViewResult.getLoginType();
                    if (loginType != null) {
                        hk1.Companion companion = hk1.INSTANCE;
                        String upperCase = loginType.toUpperCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                        socialAuthStateInputs2.m27416p(companion.m151104b(upperCase));
                    }
                    m235332h(new AbstractC75075b.SignInWithWebViewResult("naver_identifier", this.socialAuthStateInputs));
                    return;
                }
                return;
            }
        }
        Pair pairM122991a3 = TuplesKt.m122991a(Key.EVENT_NAME, "NAVER-NaverStateMismatchError");
        SocialAuthStateInputs socialAuthStateInputs3 = this.socialAuthStateInputs;
        String state = socialAuthStateInputs3 != null ? socialAuthStateInputs3.getState() : null;
        if (state == null) {
            state = "";
        }
        Pair pairM122991a4 = TuplesKt.m122991a("stateOnClient", state);
        String state2 = webViewResult.getState();
        m235328d(C41077t.m123594n(pairM122991a3, pairM122991a4, TuplesKt.m122991a("stateFromWebview", state2 != null ? state2 : "")));
        m235326b();
    }

    /* renamed from: f */
    public void m235330f() {
        this.naverAuthState.setValue(AbstractC75075b.b.f303123a);
    }

    /* renamed from: g */
    public void m235331g() {
        PKCEParams pKCEParamsM242857b = this.pkce.m242857b();
        String strM242854a = this.nonceGenerator.m242854a();
        String strM242854a2 = this.nonceGenerator.m242854a();
        String strM235336a = this.urlBuilder.m235336a(pKCEParamsM242857b, strM242854a, strM242854a2);
        this.socialAuthStateInputs = new SocialAuthStateInputs(strM242854a2, this.naverRedirectUriProvider.m235338a(), this.naverClientId, null, pKCEParamsM242857b.getCodeVerifier(), strM242854a, null, null, null, null, null, null, 4040, null);
        m235332h(new AbstractC75075b.LaunchWebView(strM235336a));
    }

    /* renamed from: h */
    public void m235332h(@NotNull AbstractC75075b newState) {
        Intrinsics.checkNotNullParameter(newState, "newState");
        this.naverAuthState.setValue(newState);
    }
}
