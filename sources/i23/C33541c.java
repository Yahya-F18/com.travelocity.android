package i23;

import b23.AbstractC5920q0;
import b23.C5917p;
import b23.LaunchWebViewAction;
import c13.InterfaceC7375a;
import c23.C7437d;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import d13.C21132v;
import d13.C21134x;
import d13.C21136z;
import f23.InterfaceC26302c;
import h13.NaverSignInData;
import io.ably.lib.realtime.Presence;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;
import t03.C71320v;
import v13.AbstractC77121m;
import x03.EnumC81292f2;
import x03.OpenIdConnectInput;

/* compiled from: NaverSignInHandler.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Li23/c;", "Lc13/a;", "Lf23/c;", "viewModel", "<init>", "(Lf23/c;)V", "", "url", "", "b", "(Ljava/lang/String;)V", "", "socialSession", "onSuccess", "(Ljava/lang/Object;)V", "Lt03/v;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lt03/v;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()V", "Lf23/c;", "ui_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: i23.c */
/* loaded from: classes3.dex */
public final class C33541c implements InterfaceC7375a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC26302c viewModel;

    public C33541c(@NotNull InterfaceC26302c viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.viewModel = viewModel;
    }

    @Override // c13.InterfaceC7375a
    /* renamed from: a */
    public void mo31045a(@NotNull C71320v e14) {
        Intrinsics.checkNotNullParameter(e14, "e");
        this.viewModel.mo78091x();
        this.viewModel.mo78187j0(AbstractC77121m.a.f313229a);
        this.viewModel.mo78087s1(e14);
    }

    @Override // c13.InterfaceC7375a
    /* renamed from: b */
    public void mo31046b(@NotNull String url) {
        Function1<AbstractC5920q0, Unit> function1M31249q3;
        Intrinsics.checkNotNullParameter(url, "url");
        C7437d c7437dMo78061A = this.viewModel.mo78061A();
        if (c7437dMo78061A != null && (function1M31249q3 = c7437dMo78061A.m31249q3()) != null) {
            function1M31249q3.invoke(new LaunchWebViewAction(url));
        }
        this.viewModel.mo78087s1(new C5917p());
        this.viewModel.mo78087s1(new C21136z());
    }

    @Override // c13.InterfaceC7375a
    /* renamed from: c */
    public void mo31047c() {
        this.viewModel.mo78187j0(AbstractC77121m.a.f313229a);
        this.viewModel.mo78087s1(new C21134x());
    }

    @Override // c13.InterfaceC7375a
    public void onSuccess(@NotNull Object socialSession) {
        Intrinsics.checkNotNullParameter(socialSession, "socialSession");
        NaverSignInData naverSignInData = socialSession instanceof NaverSignInData ? (NaverSignInData) socialSession : null;
        if (naverSignInData != null) {
            InterfaceC26302c interfaceC26302c = this.viewModel;
            String authorizationCode = naverSignInData.getAuthorizationCode();
            if (authorizationCode == null) {
                authorizationCode = "";
            }
            Pair pairM122991a = TuplesKt.m122991a("authorizationCode", authorizationCode);
            String clientId = naverSignInData.getClientId();
            if (clientId == null) {
                clientId = "";
            }
            Pair pairM122991a2 = TuplesKt.m122991a(Presence.GET_CLIENTID, clientId);
            String redirectUri = naverSignInData.getRedirectUri();
            if (redirectUri == null) {
                redirectUri = "";
            }
            Pair pairM122991a3 = TuplesKt.m122991a("redirectUri", redirectUri);
            String codeVerifier = naverSignInData.getCodeVerifier();
            interfaceC26302c.mo78087s1(new C21132v(C41077t.m123595o(pairM122991a, pairM122991a2, pairM122991a3, TuplesKt.m122991a("codeVerifier", codeVerifier != null ? codeVerifier : ""))));
            this.viewModel.mo78082l3(EnumC81292f2.f335721j, new OpenIdConnectInput(new AbstractC46506w0.Present(naverSignInData.getAuthorizationCode()), new AbstractC46506w0.Present(naverSignInData.getClientId()), new AbstractC46506w0.Present(naverSignInData.getCodeVerifier()), new AbstractC46506w0.Present(naverSignInData.getRedirectUri())), naverSignInData.getNonce(), naverSignInData.getLoginType());
        }
    }
}
