package x72;

import bw.CreateSocialSessionUsingSDKMutation;
import bw.InitialAuthFormQuery;
import bw.InitialAuthFormSubmitMutation;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import h82.MigrationIdentifiers;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.List;
import ke.UiBanner;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ol1;
import org.jetbrains.annotations.NotNull;
import p191dw.AuthenticateUsingSocialSDKFailureResponse;
import p191dw.AuthenticateUsingSocialSDKSuccessResponse;
import p191dw.BrandLogoLockup;
import p191dw.IdentitySocialAuthButton;
import p191dw.InitialAuthFormSubmitFailureResponseFragment;
import p191dw.InitialAuthFormSubmitSuccessResponseFragment;
import p191dw.InitialAuthFormSuccessResponse;
import p191dw.MainSocialAuthBlock;
import p191dw.OnDevicePasswordStorageFailureResponse;
import p191dw.OnDevicePasswordStorageSuccessResponse;
import p191dw.OtherSocialAuthOptionsBlock;
import p191dw.RegulationsFooterBlock;
import p191dw.SocialSessionSuccessResponse;
import p251fw.IdentityAnalyticsOutcomeEvent;
import p251fw.IdentityErrorSummaryBannerFragment;
import p251fw.IdentityLoyaltyMembershipInfo;
import p251fw.IdentityProfile;
import p251fw.IdentityTextInputField;

/* compiled from: InitialAuthExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007*\u00020\u0001¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\u000b\u001a\u0004\u0018\u00010\n*\u00020\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a\u0013\u0010\r\u001a\u0004\u0018\u00010\n*\u00020\u0001¢\u0006\u0004\b\r\u0010\f\u001a\u0013\u0010\u000e\u001a\u0004\u0018\u00010\n*\u00020\u0001¢\u0006\u0004\b\u000e\u0010\f\u001a\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u000f*\u00020\u0001¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u000f*\u00020\u0001¢\u0006\u0004\b\u0012\u0010\u0011\u001a\u0019\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013*\u00020\u0001¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0017*\u00020\u0001¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u001b*\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u001e*\u00020\u001a¢\u0006\u0004\b\u001f\u0010 \u001a\u0013\u0010!\u001a\u0004\u0018\u00010\u001e*\u00020\u001a¢\u0006\u0004\b!\u0010 \u001a\u0013\u0010#\u001a\u0004\u0018\u00010\u001e*\u00020\"¢\u0006\u0004\b#\u0010$\u001a\u0013\u0010%\u001a\u0004\u0018\u00010\u001e*\u00020\"¢\u0006\u0004\b%\u0010$\u001a\u0013\u0010(\u001a\u0004\u0018\u00010'*\u00020&¢\u0006\u0004\b(\u0010)\u001a\u0013\u0010+\u001a\u0004\u0018\u00010**\u00020&¢\u0006\u0004\b+\u0010,\u001a\u0013\u0010-\u001a\u0004\u0018\u00010'*\u00020\"¢\u0006\u0004\b-\u0010.\u001a\u0013\u0010/\u001a\u0004\u0018\u00010**\u00020\"¢\u0006\u0004\b/\u00100\u001a\u0013\u00102\u001a\u0004\u0018\u000101*\u00020\"¢\u0006\u0004\b2\u00103\u001a\u0013\u00105\u001a\u0004\u0018\u00010'*\u000204¢\u0006\u0004\b5\u00106\u001a\u0013\u00107\u001a\u0004\u0018\u00010**\u000204¢\u0006\u0004\b7\u00108\u001a\u0013\u00109\u001a\u0004\u0018\u000101*\u000204¢\u0006\u0004\b9\u0010:\u001a\u0013\u0010<\u001a\u0004\u0018\u00010\u001b*\u00020;¢\u0006\u0004\b<\u0010=\u001a\u0013\u0010?\u001a\u0004\u0018\u00010\u001e*\u00020>¢\u0006\u0004\b?\u0010@\u001a\u0013\u0010A\u001a\u0004\u0018\u00010\u001e*\u000204¢\u0006\u0004\bA\u0010B\u001a\u0013\u0010C\u001a\u0004\u0018\u00010\u001b*\u00020>¢\u0006\u0004\bC\u0010D¨\u0006E"}, m122960d2 = {"Lbw/q$b;", "Ldw/k7;", "i", "(Lbw/q$b;)Ldw/k7;", "Ldw/k7$k;", "k", "(Ldw/k7;)Ldw/k7$k;", "Lfw/p6;", "j", "(Ldw/k7;)Lfw/p6;", "Ldw/i4;", "h", "(Ldw/k7;)Ldw/i4;", "d", "r", "", "w", "(Ldw/k7;)Ljava/lang/String;", "s", "", "Ldw/n$a;", "o", "(Ldw/k7;)Ljava/util/List;", "Ldw/u8;", "g", "(Ldw/k7;)Ldw/u8;", "Lbw/r$c;", "Lke/h3;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lbw/r$c;)Lke/h3;", "Lfw/u0;", "z", "(Lbw/r$c;)Lfw/u0;", "e", "Lbw/c$b;", "y", "(Lbw/c$b;)Lfw/u0;", "x", "Ldw/k9;", "Lfw/u4;", Defaults.ABLY_VERSION_PARAM, "(Ldw/k9;)Lfw/u4;", "Lfw/x3;", "m", "(Ldw/k9;)Lfw/x3;", "t", "(Lbw/c$b;)Lfw/u4;", "l", "(Lbw/c$b;)Lfw/x3;", "Lh82/a;", "p", "(Lbw/c$b;)Lh82/a;", "Ldw/k8;", "u", "(Ldw/k8;)Lfw/u4;", "n", "(Ldw/k8;)Lfw/x3;", "q", "(Ldw/k8;)Lh82/a;", "Ldw/a;", "b", "(Ldw/a;)Lke/h3;", "Ldw/a8;", PhoneLaunchActivity.TAG, "(Ldw/a8;)Lfw/u0;", "A", "(Ldw/k8;)Lfw/u0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ldw/a8;)Lke/h3;", "identity_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: x72.q */
/* loaded from: classes19.dex */
public final class C81781q {
    /* renamed from: A */
    public static final IdentityAnalyticsOutcomeEvent m259007A(@NotNull OnDevicePasswordStorageSuccessResponse onDevicePasswordStorageSuccessResponse) {
        OnDevicePasswordStorageSuccessResponse.OutcomeAnalytic outcomeAnalytic;
        Intrinsics.checkNotNullParameter(onDevicePasswordStorageSuccessResponse, "<this>");
        List<OnDevicePasswordStorageSuccessResponse.OutcomeAnalytic> listM68728c = onDevicePasswordStorageSuccessResponse.m68728c();
        if (listM68728c == null || (outcomeAnalytic = (OnDevicePasswordStorageSuccessResponse.OutcomeAnalytic) CollectionsKt.m123365x0(listM68728c, 0)) == null) {
            return null;
        }
        return outcomeAnalytic.getIdentityAnalyticsOutcomeEvent();
    }

    /* renamed from: a */
    public static final UiBanner m259008a(@NotNull InitialAuthFormSubmitMutation.InitialAuthFormSubmit initialAuthFormSubmit) {
        InitialAuthFormSubmitFailureResponseFragment.Banner banner;
        IdentityErrorSummaryBannerFragment identityErrorSummaryBannerFragment;
        IdentityErrorSummaryBannerFragment.Summary summary;
        Intrinsics.checkNotNullParameter(initialAuthFormSubmit, "<this>");
        InitialAuthFormSubmitFailureResponseFragment initialAuthFormSubmitFailureResponseFragment = initialAuthFormSubmit.getInitialAuthFormSubmitResponse().getInitialAuthFormSubmitFailureResponseFragment();
        if (initialAuthFormSubmitFailureResponseFragment == null || (banner = initialAuthFormSubmitFailureResponseFragment.getBanner()) == null || (identityErrorSummaryBannerFragment = banner.getIdentityErrorSummaryBannerFragment()) == null || (summary = identityErrorSummaryBannerFragment.getSummary()) == null) {
            return null;
        }
        return summary.getUiBanner();
    }

    /* renamed from: b */
    public static final UiBanner m259009b(@NotNull AuthenticateUsingSocialSDKFailureResponse authenticateUsingSocialSDKFailureResponse) {
        IdentityErrorSummaryBannerFragment identityErrorSummaryBannerFragment;
        IdentityErrorSummaryBannerFragment.Summary summary;
        Intrinsics.checkNotNullParameter(authenticateUsingSocialSDKFailureResponse, "<this>");
        AuthenticateUsingSocialSDKFailureResponse.Banner banner = authenticateUsingSocialSDKFailureResponse.getBanner();
        if (banner == null || (identityErrorSummaryBannerFragment = banner.getIdentityErrorSummaryBannerFragment()) == null || (summary = identityErrorSummaryBannerFragment.getSummary()) == null) {
            return null;
        }
        return summary.getUiBanner();
    }

    /* renamed from: c */
    public static final UiBanner m259010c(@NotNull OnDevicePasswordStorageFailureResponse onDevicePasswordStorageFailureResponse) {
        IdentityErrorSummaryBannerFragment identityErrorSummaryBannerFragment;
        IdentityErrorSummaryBannerFragment.Summary summary;
        Intrinsics.checkNotNullParameter(onDevicePasswordStorageFailureResponse, "<this>");
        OnDevicePasswordStorageFailureResponse.Banner banner = onDevicePasswordStorageFailureResponse.getBanner();
        if (banner == null || (identityErrorSummaryBannerFragment = banner.getIdentityErrorSummaryBannerFragment()) == null || (summary = identityErrorSummaryBannerFragment.getSummary()) == null) {
            return null;
        }
        return summary.getUiBanner();
    }

    /* renamed from: d */
    public static final IdentitySocialAuthButton m259011d(@NotNull InitialAuthFormSuccessResponse initialAuthFormSuccessResponse) {
        OtherSocialAuthOptionsBlock otherSocialAuthOptionsBlock;
        List<OtherSocialAuthOptionsBlock.SocialAuthButton> listM68985b;
        Intrinsics.checkNotNullParameter(initialAuthFormSuccessResponse, "<this>");
        InitialAuthFormSuccessResponse.OtherSocialAuthOptionsBlock otherSocialAuthOptionsBlock2 = initialAuthFormSuccessResponse.getOtherSocialAuthOptionsBlock();
        if (otherSocialAuthOptionsBlock2 == null || (otherSocialAuthOptionsBlock = otherSocialAuthOptionsBlock2.getOtherSocialAuthOptionsBlock()) == null || (listM68985b = otherSocialAuthOptionsBlock.m68985b()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM68985b) {
            if (((OtherSocialAuthOptionsBlock.SocialAuthButton) obj).getIdentitySocialAuthButton().getSocialType() == ol1.f197118h) {
                arrayList.add(obj);
            }
        }
        OtherSocialAuthOptionsBlock.SocialAuthButton socialAuthButton = (OtherSocialAuthOptionsBlock.SocialAuthButton) CollectionsKt.m123365x0(arrayList, 0);
        if (socialAuthButton != null) {
            return socialAuthButton.getIdentitySocialAuthButton();
        }
        return null;
    }

    /* renamed from: e */
    public static final IdentityAnalyticsOutcomeEvent m259012e(@NotNull InitialAuthFormSubmitMutation.InitialAuthFormSubmit initialAuthFormSubmit) {
        List<InitialAuthFormSubmitFailureResponseFragment.OutcomeAnalytic> listM69311c;
        InitialAuthFormSubmitFailureResponseFragment.OutcomeAnalytic outcomeAnalytic;
        Intrinsics.checkNotNullParameter(initialAuthFormSubmit, "<this>");
        InitialAuthFormSubmitFailureResponseFragment initialAuthFormSubmitFailureResponseFragment = initialAuthFormSubmit.getInitialAuthFormSubmitResponse().getInitialAuthFormSubmitFailureResponseFragment();
        if (initialAuthFormSubmitFailureResponseFragment == null || (listM69311c = initialAuthFormSubmitFailureResponseFragment.m69311c()) == null || (outcomeAnalytic = listM69311c.get(0)) == null) {
            return null;
        }
        return outcomeAnalytic.getIdentityAnalyticsOutcomeEvent();
    }

    /* renamed from: f */
    public static final IdentityAnalyticsOutcomeEvent m259013f(@NotNull OnDevicePasswordStorageFailureResponse onDevicePasswordStorageFailureResponse) {
        OnDevicePasswordStorageFailureResponse.OutcomeAnalytic outcomeAnalytic;
        Intrinsics.checkNotNullParameter(onDevicePasswordStorageFailureResponse, "<this>");
        List<OnDevicePasswordStorageFailureResponse.OutcomeAnalytic> listM68294c = onDevicePasswordStorageFailureResponse.m68294c();
        if (listM68294c == null || (outcomeAnalytic = (OnDevicePasswordStorageFailureResponse.OutcomeAnalytic) CollectionsKt.m123365x0(listM68294c, 0)) == null) {
            return null;
        }
        return outcomeAnalytic.getIdentityAnalyticsOutcomeEvent();
    }

    /* renamed from: g */
    public static final RegulationsFooterBlock m259014g(@NotNull InitialAuthFormSuccessResponse initialAuthFormSuccessResponse) {
        Intrinsics.checkNotNullParameter(initialAuthFormSuccessResponse, "<this>");
        InitialAuthFormSuccessResponse.RegulationsFooterBlock regulationsFooterBlock = initialAuthFormSuccessResponse.getRegulationsFooterBlock();
        if (regulationsFooterBlock != null) {
            return regulationsFooterBlock.getRegulationsFooterBlock();
        }
        return null;
    }

    /* renamed from: h */
    public static final IdentitySocialAuthButton m259015h(@NotNull InitialAuthFormSuccessResponse initialAuthFormSuccessResponse) {
        MainSocialAuthBlock mainSocialAuthBlock;
        List<MainSocialAuthBlock.SocialAuthButton> listM69247b;
        Intrinsics.checkNotNullParameter(initialAuthFormSuccessResponse, "<this>");
        InitialAuthFormSuccessResponse.MainSocialAuthBlock mainSocialAuthBlock2 = initialAuthFormSuccessResponse.getMainSocialAuthBlock();
        if (mainSocialAuthBlock2 == null || (mainSocialAuthBlock = mainSocialAuthBlock2.getMainSocialAuthBlock()) == null || (listM69247b = mainSocialAuthBlock.m69247b()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM69247b) {
            if (((MainSocialAuthBlock.SocialAuthButton) obj).getIdentitySocialAuthButton().getSocialType() == ol1.f197119i) {
                arrayList.add(obj);
            }
        }
        MainSocialAuthBlock.SocialAuthButton socialAuthButton = (MainSocialAuthBlock.SocialAuthButton) CollectionsKt.m123365x0(arrayList, 0);
        if (socialAuthButton != null) {
            return socialAuthButton.getIdentitySocialAuthButton();
        }
        return null;
    }

    /* renamed from: i */
    public static final InitialAuthFormSuccessResponse m259016i(@NotNull InitialAuthFormQuery.Data data) {
        Intrinsics.checkNotNullParameter(data, "<this>");
        return data.getInitialAuthForm().getInitialAuthFormResponse().getInitialAuthFormSuccessResponse();
    }

    /* renamed from: j */
    public static final IdentityTextInputField m259017j(@NotNull InitialAuthFormSuccessResponse initialAuthFormSuccessResponse) {
        Intrinsics.checkNotNullParameter(initialAuthFormSuccessResponse, "<this>");
        InitialAuthFormSuccessResponse.EmailInputField emailInputField = initialAuthFormSuccessResponse.getEmailInputField();
        if (emailInputField != null) {
            return emailInputField.getIdentityTextInputField();
        }
        return null;
    }

    /* renamed from: k */
    public static final InitialAuthFormSuccessResponse.Toolbar m259018k(@NotNull InitialAuthFormSuccessResponse initialAuthFormSuccessResponse) {
        Intrinsics.checkNotNullParameter(initialAuthFormSuccessResponse, "<this>");
        return initialAuthFormSuccessResponse.getToolbar();
    }

    /* renamed from: l */
    public static final IdentityLoyaltyMembershipInfo m259019l(@NotNull CreateSocialSessionUsingSDKMutation.CreateSocialSessionUsingSDK createSocialSessionUsingSDK) {
        AuthenticateUsingSocialSDKSuccessResponse.LoyaltyMembershipInfo loyaltyMembershipInfo;
        Intrinsics.checkNotNullParameter(createSocialSessionUsingSDK, "<this>");
        AuthenticateUsingSocialSDKSuccessResponse authenticateUsingSocialSDKSuccessResponse = createSocialSessionUsingSDK.getAuthenticateUsingSocialSDKResponse().getAuthenticateUsingSocialSDKSuccessResponse();
        if (authenticateUsingSocialSDKSuccessResponse == null || (loyaltyMembershipInfo = authenticateUsingSocialSDKSuccessResponse.getLoyaltyMembershipInfo()) == null) {
            return null;
        }
        return loyaltyMembershipInfo.getIdentityLoyaltyMembershipInfo();
    }

    /* renamed from: m */
    public static final IdentityLoyaltyMembershipInfo m259020m(@NotNull SocialSessionSuccessResponse socialSessionSuccessResponse) {
        Intrinsics.checkNotNullParameter(socialSessionSuccessResponse, "<this>");
        SocialSessionSuccessResponse.LoyaltyMembershipInfo loyaltyMembershipInfo = socialSessionSuccessResponse.getLoyaltyMembershipInfo();
        if (loyaltyMembershipInfo != null) {
            return loyaltyMembershipInfo.getIdentityLoyaltyMembershipInfo();
        }
        return null;
    }

    /* renamed from: n */
    public static final IdentityLoyaltyMembershipInfo m259021n(@NotNull OnDevicePasswordStorageSuccessResponse onDevicePasswordStorageSuccessResponse) {
        Intrinsics.checkNotNullParameter(onDevicePasswordStorageSuccessResponse, "<this>");
        OnDevicePasswordStorageSuccessResponse.LoyaltyMembershipInfo loyaltyMembershipInfo = onDevicePasswordStorageSuccessResponse.getLoyaltyMembershipInfo();
        if (loyaltyMembershipInfo != null) {
            return loyaltyMembershipInfo.getIdentityLoyaltyMembershipInfo();
        }
        return null;
    }

    /* renamed from: o */
    public static final List<BrandLogoLockup.MarkToken> m259022o(@NotNull InitialAuthFormSuccessResponse initialAuthFormSuccessResponse) {
        BrandLogoLockup brandLogoLockup;
        Intrinsics.checkNotNullParameter(initialAuthFormSuccessResponse, "<this>");
        InitialAuthFormSuccessResponse.LogoLockupComponent logoLockupComponent = initialAuthFormSuccessResponse.getLogoLockupComponent();
        if (logoLockupComponent == null || (brandLogoLockup = logoLockupComponent.getBrandLogoLockup()) == null) {
            return null;
        }
        return brandLogoLockup.m68828a();
    }

    /* renamed from: p */
    public static final MigrationIdentifiers m259023p(@NotNull CreateSocialSessionUsingSDKMutation.CreateSocialSessionUsingSDK createSocialSessionUsingSDK) {
        Intrinsics.checkNotNullParameter(createSocialSessionUsingSDK, "<this>");
        AuthenticateUsingSocialSDKSuccessResponse authenticateUsingSocialSDKSuccessResponse = createSocialSessionUsingSDK.getAuthenticateUsingSocialSDKResponse().getAuthenticateUsingSocialSDKSuccessResponse();
        AuthenticateUsingSocialSDKSuccessResponse.RedirectionContext redirectionContext = authenticateUsingSocialSDKSuccessResponse != null ? authenticateUsingSocialSDKSuccessResponse.getRedirectionContext() : null;
        return new MigrationIdentifiers(redirectionContext != null ? redirectionContext.getAuthStepIdentifier() : null, redirectionContext != null ? redirectionContext.getAuthStepVariant() : null, redirectionContext != null ? redirectionContext.getCmsToken() : null, redirectionContext != null ? redirectionContext.getFlowScenario() : null);
    }

    /* renamed from: q */
    public static final MigrationIdentifiers m259024q(@NotNull OnDevicePasswordStorageSuccessResponse onDevicePasswordStorageSuccessResponse) {
        Intrinsics.checkNotNullParameter(onDevicePasswordStorageSuccessResponse, "<this>");
        OnDevicePasswordStorageSuccessResponse.RedirectionContext redirectionContext = onDevicePasswordStorageSuccessResponse.getRedirectionContext();
        return new MigrationIdentifiers(redirectionContext != null ? redirectionContext.getAuthStepIdentifier() : null, redirectionContext != null ? redirectionContext.getAuthStepVariant() : null, redirectionContext != null ? redirectionContext.getCmsToken() : null, redirectionContext != null ? redirectionContext.getFlowScenario() : null);
    }

    /* renamed from: r */
    public static final IdentitySocialAuthButton m259025r(@NotNull InitialAuthFormSuccessResponse initialAuthFormSuccessResponse) {
        OtherSocialAuthOptionsBlock otherSocialAuthOptionsBlock;
        List<OtherSocialAuthOptionsBlock.SocialAuthButton> listM68985b;
        Intrinsics.checkNotNullParameter(initialAuthFormSuccessResponse, "<this>");
        InitialAuthFormSuccessResponse.OtherSocialAuthOptionsBlock otherSocialAuthOptionsBlock2 = initialAuthFormSuccessResponse.getOtherSocialAuthOptionsBlock();
        if (otherSocialAuthOptionsBlock2 == null || (otherSocialAuthOptionsBlock = otherSocialAuthOptionsBlock2.getOtherSocialAuthOptionsBlock()) == null || (listM68985b = otherSocialAuthOptionsBlock.m68985b()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM68985b) {
            if (((OtherSocialAuthOptionsBlock.SocialAuthButton) obj).getIdentitySocialAuthButton().getSocialType() == ol1.f197120j) {
                arrayList.add(obj);
            }
        }
        OtherSocialAuthOptionsBlock.SocialAuthButton socialAuthButton = (OtherSocialAuthOptionsBlock.SocialAuthButton) CollectionsKt.m123365x0(arrayList, 0);
        if (socialAuthButton != null) {
            return socialAuthButton.getIdentitySocialAuthButton();
        }
        return null;
    }

    /* renamed from: s */
    public static final String m259026s(@NotNull InitialAuthFormSuccessResponse initialAuthFormSuccessResponse) {
        OtherSocialAuthOptionsBlock otherSocialAuthOptionsBlock;
        Intrinsics.checkNotNullParameter(initialAuthFormSuccessResponse, "<this>");
        InitialAuthFormSuccessResponse.OtherSocialAuthOptionsBlock otherSocialAuthOptionsBlock2 = initialAuthFormSuccessResponse.getOtherSocialAuthOptionsBlock();
        if (otherSocialAuthOptionsBlock2 == null || (otherSocialAuthOptionsBlock = otherSocialAuthOptionsBlock2.getOtherSocialAuthOptionsBlock()) == null) {
            return null;
        }
        return otherSocialAuthOptionsBlock.getOtherOptionsText();
    }

    /* renamed from: t */
    public static final IdentityProfile m259027t(@NotNull CreateSocialSessionUsingSDKMutation.CreateSocialSessionUsingSDK createSocialSessionUsingSDK) {
        AuthenticateUsingSocialSDKSuccessResponse.Profile profile;
        Intrinsics.checkNotNullParameter(createSocialSessionUsingSDK, "<this>");
        AuthenticateUsingSocialSDKSuccessResponse authenticateUsingSocialSDKSuccessResponse = createSocialSessionUsingSDK.getAuthenticateUsingSocialSDKResponse().getAuthenticateUsingSocialSDKSuccessResponse();
        if (authenticateUsingSocialSDKSuccessResponse == null || (profile = authenticateUsingSocialSDKSuccessResponse.getProfile()) == null) {
            return null;
        }
        return profile.getIdentityProfile();
    }

    /* renamed from: u */
    public static final IdentityProfile m259028u(@NotNull OnDevicePasswordStorageSuccessResponse onDevicePasswordStorageSuccessResponse) {
        Intrinsics.checkNotNullParameter(onDevicePasswordStorageSuccessResponse, "<this>");
        OnDevicePasswordStorageSuccessResponse.Profile profile = onDevicePasswordStorageSuccessResponse.getProfile();
        if (profile != null) {
            return profile.getIdentityProfile();
        }
        return null;
    }

    /* renamed from: v */
    public static final IdentityProfile m259029v(@NotNull SocialSessionSuccessResponse socialSessionSuccessResponse) {
        Intrinsics.checkNotNullParameter(socialSessionSuccessResponse, "<this>");
        SocialSessionSuccessResponse.Profile profile = socialSessionSuccessResponse.getProfile();
        if (profile != null) {
            return profile.getIdentityProfile();
        }
        return null;
    }

    /* renamed from: w */
    public static final String m259030w(@NotNull InitialAuthFormSuccessResponse initialAuthFormSuccessResponse) {
        MainSocialAuthBlock mainSocialAuthBlock;
        Intrinsics.checkNotNullParameter(initialAuthFormSuccessResponse, "<this>");
        InitialAuthFormSuccessResponse.MainSocialAuthBlock mainSocialAuthBlock2 = initialAuthFormSuccessResponse.getMainSocialAuthBlock();
        if (mainSocialAuthBlock2 == null || (mainSocialAuthBlock = mainSocialAuthBlock2.getMainSocialAuthBlock()) == null) {
            return null;
        }
        return mainSocialAuthBlock.getSeparatorText();
    }

    /* renamed from: x */
    public static final IdentityAnalyticsOutcomeEvent m259031x(@NotNull CreateSocialSessionUsingSDKMutation.CreateSocialSessionUsingSDK createSocialSessionUsingSDK) {
        List<AuthenticateUsingSocialSDKFailureResponse.OutcomeAnalytic> listM68263c;
        AuthenticateUsingSocialSDKFailureResponse.OutcomeAnalytic outcomeAnalytic;
        Intrinsics.checkNotNullParameter(createSocialSessionUsingSDK, "<this>");
        AuthenticateUsingSocialSDKFailureResponse authenticateUsingSocialSDKFailureResponse = createSocialSessionUsingSDK.getAuthenticateUsingSocialSDKResponse().getAuthenticateUsingSocialSDKFailureResponse();
        if (authenticateUsingSocialSDKFailureResponse == null || (listM68263c = authenticateUsingSocialSDKFailureResponse.m68263c()) == null || (outcomeAnalytic = (AuthenticateUsingSocialSDKFailureResponse.OutcomeAnalytic) CollectionsKt.m123365x0(listM68263c, 0)) == null) {
            return null;
        }
        return outcomeAnalytic.getIdentityAnalyticsOutcomeEvent();
    }

    /* renamed from: y */
    public static final IdentityAnalyticsOutcomeEvent m259032y(@NotNull CreateSocialSessionUsingSDKMutation.CreateSocialSessionUsingSDK createSocialSessionUsingSDK) {
        List<AuthenticateUsingSocialSDKSuccessResponse.OutcomeAnalytic> listM68560b;
        AuthenticateUsingSocialSDKSuccessResponse.OutcomeAnalytic outcomeAnalytic;
        Intrinsics.checkNotNullParameter(createSocialSessionUsingSDK, "<this>");
        AuthenticateUsingSocialSDKSuccessResponse authenticateUsingSocialSDKSuccessResponse = createSocialSessionUsingSDK.getAuthenticateUsingSocialSDKResponse().getAuthenticateUsingSocialSDKSuccessResponse();
        if (authenticateUsingSocialSDKSuccessResponse == null || (listM68560b = authenticateUsingSocialSDKSuccessResponse.m68560b()) == null || (outcomeAnalytic = (AuthenticateUsingSocialSDKSuccessResponse.OutcomeAnalytic) CollectionsKt.m123365x0(listM68560b, 0)) == null) {
            return null;
        }
        return outcomeAnalytic.getIdentityAnalyticsOutcomeEvent();
    }

    /* renamed from: z */
    public static final IdentityAnalyticsOutcomeEvent m259033z(@NotNull InitialAuthFormSubmitMutation.InitialAuthFormSubmit initialAuthFormSubmit) {
        List<InitialAuthFormSubmitSuccessResponseFragment.OutcomeAnalytic> listM68549d;
        InitialAuthFormSubmitSuccessResponseFragment.OutcomeAnalytic outcomeAnalytic;
        Intrinsics.checkNotNullParameter(initialAuthFormSubmit, "<this>");
        InitialAuthFormSubmitSuccessResponseFragment initialAuthFormSubmitSuccessResponseFragment = initialAuthFormSubmit.getInitialAuthFormSubmitResponse().getInitialAuthFormSubmitSuccessResponseFragment();
        if (initialAuthFormSubmitSuccessResponseFragment == null || (listM68549d = initialAuthFormSubmitSuccessResponseFragment.m68549d()) == null || (outcomeAnalytic = listM68549d.get(0)) == null) {
            return null;
        }
        return outcomeAnalytic.getIdentityAnalyticsOutcomeEvent();
    }
}
