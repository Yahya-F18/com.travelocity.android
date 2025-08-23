package i23;

import c13.InterfaceC7375a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import d13.C21101a0;
import d13.C21103b0;
import d13.C21109e0;
import d13.C21111f0;
import d13.C21113g0;
import d13.C21115h0;
import f23.InterfaceC26302c;
import i13.OneTapCredentials;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o03.IdentityOneTapSelection;
import o03.IdentitySocialButton;
import o03.IdentitySocialSubmitAction;
import o03.IdentitySubmitAction;
import org.jetbrains.annotations.NotNull;
import r03.C63528a;
import r03.C63531d;
import t03.C71320v;
import x03.EnumC81287e2;
import x03.IdentitySocialInput;
import z13.C86527e;
import z13.C86528f;
import z13.C86530h;

/* compiled from: OneTapSignInHandler.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\u0013B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0012\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001b\u0010\fJ\u001f\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010!\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010$¨\u0006%"}, m122960d2 = {"Li23/d;", "Lc13/a;", "Lf23/c;", "viewModel", "Lo03/m3;", "oneTapAction", "<init>", "(Lf23/c;Lo03/m3;)V", "", "url", "", "b", "(Ljava/lang/String;)V", "", "socialSession", "onSuccess", "(Ljava/lang/Object;)V", "Lt03/v;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lt03/v;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()V", "Li13/e;", "credentials", "(Li13/e;)V", "idToken", PhoneLaunchActivity.TAG, "oneTapSelection", "g", "(Lo03/m3;Li13/e;)V", "Lo03/w4;", "identitySocialButton", "d", "(Ljava/lang/String;Lo03/w4;)V", "Lf23/c;", "Lo03/m3;", "ui_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: i23.d */
/* loaded from: classes3.dex */
public final class C33542d implements InterfaceC7375a {

    /* renamed from: d */
    public static final int f126710d = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC26302c viewModel;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final IdentityOneTapSelection oneTapAction;

    public C33542d(@NotNull InterfaceC26302c viewModel, @NotNull IdentityOneTapSelection oneTapAction) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(oneTapAction, "oneTapAction");
        this.viewModel = viewModel;
        this.oneTapAction = oneTapAction;
    }

    @Override // c13.InterfaceC7375a
    /* renamed from: a */
    public void mo31045a(@NotNull C71320v e14) {
        Intrinsics.checkNotNullParameter(e14, "e");
        if (e14 instanceof C21111f0) {
            this.viewModel.mo78087s1(new C21113g0(C63528a.m197814e(this.oneTapAction.getClientFailureAnalytics())));
        }
        this.viewModel.mo78087s1(e14);
    }

    @Override // c13.InterfaceC7375a
    /* renamed from: b */
    public void mo31046b(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
    }

    @Override // c13.InterfaceC7375a
    /* renamed from: c */
    public void mo31047c() {
        this.viewModel.mo78087s1(new C21109e0(C63528a.m197813d(this.oneTapAction.getCancelAnalytics())));
    }

    /* renamed from: d */
    public final void m99638d(String idToken, IdentitySocialButton identitySocialButton) {
        IdentitySocialSubmitAction identitySocialSubmitActionM197852a = C63531d.m197852a(identitySocialButton);
        this.viewModel.mo78073b1(identitySocialSubmitActionM197852a, new IdentitySocialInput(identitySocialSubmitActionM197852a.getNonce(), identitySocialSubmitActionM197852a.getSocialType(), idToken, EnumC81287e2.f335701i), "", C86527e.m271547c(identitySocialButton));
    }

    /* renamed from: e */
    public final void m99639e(OneTapCredentials credentials) {
        Unit unit;
        IdentityOneTapSelection identityOneTapSelection = this.oneTapAction;
        m99641g(identityOneTapSelection, credentials);
        IdentitySubmitAction identitySubmitActionM271554c = C86530h.m271554c(identityOneTapSelection.getSubmitAction());
        if (identitySubmitActionM271554c != null) {
            InterfaceC26302c.a.m78093a(this.viewModel, identitySubmitActionM271554c, null, "", C86528f.m271550b(identitySubmitActionM271554c), 2, null);
            unit = Unit.f159932a;
        } else {
            unit = null;
        }
        if (unit == null) {
            mo31045a(new C21115h0());
        }
    }

    /* renamed from: f */
    public final void m99640f(String idToken) {
        String googleSocialButtonId = this.oneTapAction.getGoogleSocialButtonId();
        Unit unit = null;
        if (googleSocialButtonId != null) {
            IdentitySocialButton identitySocialButtonMo78204x0 = this.viewModel.mo78204x0(googleSocialButtonId);
            if (identitySocialButtonMo78204x0 != null) {
                m99638d(idToken, identitySocialButtonMo78204x0);
                unit = Unit.f159932a;
            }
            if (unit == null) {
                mo31045a(new C21103b0(C41077t.m123595o(TuplesKt.m122991a("GOOGLE_SOCIAL_BUTTON_ID", googleSocialButtonId))));
            }
            unit = Unit.f159932a;
        }
        if (unit == null) {
            mo31045a(new C21101a0());
        }
    }

    /* renamed from: g */
    public final void m99641g(IdentityOneTapSelection oneTapSelection, OneTapCredentials credentials) {
        InterfaceC26302c interfaceC26302c = this.viewModel;
        String username = credentials.getUsername();
        if (username != null) {
            IdentityOneTapSelection.InputIdsMapping inputIdsMapping = oneTapSelection.getInputIdsMapping();
            String strM271553b = inputIdsMapping != null ? C86530h.m271553b(inputIdsMapping) : null;
            if (strM271553b == null) {
                strM271553b = "";
            }
            interfaceC26302c.mo78150R2(strM271553b, username);
            String emailInputId = oneTapSelection.getEmailInputId();
            String username2 = credentials.getUsername();
            Intrinsics.m123812g(username2);
            interfaceC26302c.mo78150R2(emailInputId, username2);
        }
        String password = credentials.getPassword();
        if (password != null) {
            IdentityOneTapSelection.InputIdsMapping inputIdsMapping2 = oneTapSelection.getInputIdsMapping();
            String strM271552a = inputIdsMapping2 != null ? C86530h.m271552a(inputIdsMapping2) : null;
            interfaceC26302c.mo78150R2(strM271552a != null ? strM271552a : "", password);
        }
        interfaceC26302c.mo78152S(oneTapSelection.getSubmitButtonId(), null, Boolean.FALSE, Boolean.TRUE);
    }

    @Override // c13.InterfaceC7375a
    public void onSuccess(@NotNull Object socialSession) {
        Intrinsics.checkNotNullParameter(socialSession, "socialSession");
        if (socialSession instanceof OneTapCredentials) {
            OneTapCredentials oneTapCredentials = (OneTapCredentials) socialSession;
            if (oneTapCredentials.getIdToken() == null) {
                m99639e(oneTapCredentials);
                return;
            }
            String idToken = oneTapCredentials.getIdToken();
            Intrinsics.m123812g(idToken);
            m99640f(idToken);
        }
    }
}
