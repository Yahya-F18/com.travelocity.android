package g82;

import com.expedia.universalloginv2.navigation.ULScreensKt;
import h82.MigrationIdentifiers;
import kotlin.Metadata;
import md0.ak1;
import md0.d73;
import md0.hk1;
import org.jetbrains.annotations.NotNull;
import p251fw.IdentityLoyaltyMembershipInfo;
import p251fw.IdentityProfile;

/* compiled from: SMSOTPNavigationActionHandler.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004Je\u0010\u0013\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011H&¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0002H&¢\u0006\u0004\b\u0015\u0010\u0004Jc\u0010 \u001a\u00020\u00022\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001eH&¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020\u0006H&¢\u0006\u0004\b#\u0010$¨\u0006%"}, m122960d2 = {"Lg82/d;", "", "", "onBackButtonClicked", "()V", "onNoActionReceived", "", "redirectContext", "loginScenarioType", "destinationUri", "Lfw/u4;", "otpProfile", "Lfw/x3;", "otpMembershipInfo", "toast", "Lh82/a;", "migrationIdentifiers", "Lg82/e;", "nextScreenIdentifier", "onPageCompleted", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfw/u4;Lfw/x3;Ljava/lang/String;Lh82/a;Lg82/e;)V", "onSkip", "context", "screen", "email", "phoneNumber", "Lmd0/hk1;", "loginType", "Lmd0/ak1;", "flowType", "Lmd0/d73;", ULScreensKt.SCENARIO, "onGoToScreen", "(Ljava/lang/String;Lg82/e;Ljava/lang/String;Ljava/lang/String;Lmd0/hk1;Lmd0/ak1;Lmd0/d73;)V", "url", "goToWebView", "(Ljava/lang/String;)V", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: g82.d */
/* loaded from: classes19.dex */
public interface InterfaceC29132d {

    /* compiled from: SMSOTPNavigationActionHandler.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: g82.d$a */
    public static final class a {
        /* renamed from: a */
        public static /* synthetic */ void m86710a(InterfaceC29132d interfaceC29132d, String str, EnumC29133e enumC29133e, String str2, String str3, hk1 hk1Var, ak1 ak1Var, d73 d73Var, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onGoToScreen");
            }
            if ((i14 & 1) != 0) {
                str = null;
            }
            if ((i14 & 2) != 0) {
                enumC29133e = null;
            }
            if ((i14 & 4) != 0) {
                str2 = null;
            }
            if ((i14 & 8) != 0) {
                str3 = null;
            }
            if ((i14 & 16) != 0) {
                hk1Var = null;
            }
            if ((i14 & 32) != 0) {
                ak1Var = null;
            }
            if ((i14 & 64) != 0) {
                d73Var = null;
            }
            interfaceC29132d.onGoToScreen(str, enumC29133e, str2, str3, hk1Var, ak1Var, d73Var);
        }

        /* renamed from: b */
        public static /* synthetic */ void m86711b(InterfaceC29132d interfaceC29132d, String str, String str2, String str3, IdentityProfile identityProfile, IdentityLoyaltyMembershipInfo identityLoyaltyMembershipInfo, String str4, MigrationIdentifiers migrationIdentifiers, EnumC29133e enumC29133e, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onPageCompleted");
            }
            if ((i14 & 32) != 0) {
                str4 = null;
            }
            if ((i14 & 64) != 0) {
                migrationIdentifiers = null;
            }
            if ((i14 & 128) != 0) {
                enumC29133e = null;
            }
            interfaceC29132d.onPageCompleted(str, str2, str3, identityProfile, identityLoyaltyMembershipInfo, str4, migrationIdentifiers, enumC29133e);
        }
    }

    void goToWebView(@NotNull String url);

    void onBackButtonClicked();

    void onGoToScreen(String context, EnumC29133e screen, String email, String phoneNumber, hk1 loginType, ak1 flowType, d73 scenario);

    void onNoActionReceived();

    void onPageCompleted(String redirectContext, String loginScenarioType, String destinationUri, IdentityProfile otpProfile, IdentityLoyaltyMembershipInfo otpMembershipInfo, String toast, MigrationIdentifiers migrationIdentifiers, EnumC29133e nextScreenIdentifier);

    void onSkip();
}
