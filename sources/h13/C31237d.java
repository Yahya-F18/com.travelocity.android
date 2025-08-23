package h13;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import c13.InterfaceC7375a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.universallogin.UniversalLoginWebViewClientViewModel;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import d13.C21129s;
import d13.C21131u;
import d13.C21133w;
import d13.C21135y;
import e13.InterfaceC23842a;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import u03.C74626b;
import u03.C74627c;
import u03.PKCEParams;
import x03.EnumC81326m1;

/* compiled from: NaverSocialProvider.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B5\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0019\u0010\u0014J!\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0010H\u0002¢\u0006\u0004\b \u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\"R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010#R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010$R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010%R$\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010\u0018R*\u00103\u001a\u0004\u0018\u00010+8\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b,\u0010-\u0012\u0004\b2\u0010\u0014\u001a\u0004\b.\u0010/\"\u0004\b0\u00101¨\u00064"}, m122960d2 = {"Lh13/d;", "Le13/a;", "Lh13/a;", "urlBuilder", "Lu03/c;", "pkce", "Lu03/b;", "nonceGenerator", "", "naverClientId", "Lh13/b;", "naverRedirectUriProvider", "<init>", "(Lh13/a;Lu03/c;Lu03/b;Ljava/lang/String;Lh13/b;)V", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "", "b", "(Landroidx/appcompat/app/AppCompatActivity;)V", "d", "()V", "Lc13/a;", "handler", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lc13/a;)V", "signOut", "", "resultCode", "Landroid/content/Intent;", "data", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(ILandroid/content/Intent;)V", "e", "Lh13/a;", "Lu03/c;", "Lu03/b;", "Ljava/lang/String;", "Lh13/b;", PhoneLaunchActivity.TAG, "Lc13/a;", "getHandler$social_release", "()Lc13/a;", "setHandler$social_release", "Lh13/c;", "g", "Lh13/c;", "getNaverSignInData$social_release", "()Lh13/c;", "setNaverSignInData$social_release", "(Lh13/c;)V", "getNaverSignInData$social_release$annotations", "naverSignInData", "social_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: h13.d */
/* loaded from: classes3.dex */
public final class C31237d implements InterfaceC23842a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C31234a urlBuilder;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C74627c pkce;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C74626b nonceGenerator;

    /* renamed from: d, reason: from kotlin metadata */
    public final String naverClientId;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C31235b naverRedirectUriProvider;

    /* renamed from: f, reason: from kotlin metadata */
    public InterfaceC7375a handler;

    /* renamed from: g, reason: from kotlin metadata */
    public NaverSignInData naverSignInData;

    public C31237d(@NotNull C31234a urlBuilder, @NotNull C74627c pkce, @NotNull C74626b nonceGenerator, String str, @NotNull C31235b naverRedirectUriProvider) {
        Intrinsics.checkNotNullParameter(urlBuilder, "urlBuilder");
        Intrinsics.checkNotNullParameter(pkce, "pkce");
        Intrinsics.checkNotNullParameter(nonceGenerator, "nonceGenerator");
        Intrinsics.checkNotNullParameter(naverRedirectUriProvider, "naverRedirectUriProvider");
        this.urlBuilder = urlBuilder;
        this.pkce = pkce;
        this.nonceGenerator = nonceGenerator;
        this.naverClientId = str;
        this.naverRedirectUriProvider = naverRedirectUriProvider;
    }

    @Override // e13.InterfaceC23842a
    /* renamed from: a */
    public void mo70110a(@NotNull InterfaceC7375a handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        PKCEParams pKCEParamsM234735a = this.pkce.m234735a();
        String strM234734a = this.nonceGenerator.m234734a();
        String strM234734a2 = this.nonceGenerator.m234734a();
        String strM93127a = this.urlBuilder.m93127a(pKCEParamsM234735a, strM234734a, strM234734a2);
        this.handler = handler;
        this.naverSignInData = new NaverSignInData(this.naverClientId, pKCEParamsM234735a.getCodeVerifier(), strM234734a2, strM234734a, this.naverRedirectUriProvider.m93129a(), null, null, 96, null);
        if (strM93127a != null) {
            handler.mo31046b(strM93127a);
        }
    }

    @Override // e13.InterfaceC23842a
    /* renamed from: b */
    public void mo70111b(@NotNull AppCompatActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // e13.InterfaceC23842a
    /* renamed from: c */
    public void mo70112c(int resultCode, Intent data) {
        if (resultCode == 0) {
            InterfaceC7375a interfaceC7375a = this.handler;
            if (interfaceC7375a != null) {
                interfaceC7375a.mo31047c();
            }
            m93139e();
            return;
        }
        String stringExtra = data != null ? data.getStringExtra(UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE) : null;
        String stringExtra2 = data != null ? data.getStringExtra("state") : null;
        String stringExtra3 = data != null ? data.getStringExtra("error") : null;
        String stringExtra4 = data != null ? data.getStringExtra(UniversalLoginWebViewClientViewModel.PARAM_KEY_LOGIN_TYPE) : null;
        String stringExtra5 = data != null ? data.getStringExtra("error_description") : null;
        if (stringExtra3 != null) {
            InterfaceC7375a interfaceC7375a2 = this.handler;
            if (interfaceC7375a2 != null) {
                Pair pairM122991a = TuplesKt.m122991a("error", stringExtra3);
                if (stringExtra5 == null) {
                    stringExtra5 = "";
                }
                interfaceC7375a2.mo31045a(new C21129s(C41077t.m123595o(pairM122991a, TuplesKt.m122991a("error_description", stringExtra5))));
            }
            m93139e();
            return;
        }
        if (stringExtra == null) {
            InterfaceC7375a interfaceC7375a3 = this.handler;
            if (interfaceC7375a3 != null) {
                interfaceC7375a3.mo31045a(new C21131u());
            }
            m93139e();
            return;
        }
        if (stringExtra2 != null) {
            NaverSignInData naverSignInData = this.naverSignInData;
            if (Intrinsics.m123810e(naverSignInData != null ? naverSignInData.getState() : null, stringExtra2)) {
                if (resultCode != -1) {
                    InterfaceC7375a interfaceC7375a4 = this.handler;
                    if (interfaceC7375a4 != null) {
                        interfaceC7375a4.mo31045a(new C21135y());
                    }
                    m93139e();
                    return;
                }
                NaverSignInData naverSignInData2 = this.naverSignInData;
                if (naverSignInData2 != null) {
                    naverSignInData2.m93137h(stringExtra);
                    if (stringExtra4 != null) {
                        EnumC81326m1.Companion companion = EnumC81326m1.INSTANCE;
                        String upperCase = stringExtra4.toUpperCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                        naverSignInData2.m93138i(companion.m257187a(upperCase));
                    }
                    InterfaceC7375a interfaceC7375a5 = this.handler;
                    if (interfaceC7375a5 != null) {
                        interfaceC7375a5.onSuccess(naverSignInData2);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        InterfaceC7375a interfaceC7375a6 = this.handler;
        if (interfaceC7375a6 != null) {
            NaverSignInData naverSignInData3 = this.naverSignInData;
            String state = naverSignInData3 != null ? naverSignInData3.getState() : null;
            if (state == null) {
                state = "";
            }
            Pair pairM122991a2 = TuplesKt.m122991a("stateOnClient", state);
            if (stringExtra2 == null) {
                stringExtra2 = "";
            }
            interfaceC7375a6.mo31045a(new C21133w(C41077t.m123595o(pairM122991a2, TuplesKt.m122991a("stateFromWebview", stringExtra2))));
        }
        m93139e();
    }

    @Override // e13.InterfaceC23842a
    /* renamed from: d */
    public void mo70113d() {
        m93139e();
    }

    /* renamed from: e */
    public final void m93139e() {
        this.handler = null;
        this.naverSignInData = null;
    }

    @Override // e13.InterfaceC23842a
    public void signOut() {
        m93139e();
    }
}
