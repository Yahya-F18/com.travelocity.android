package aw1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import jm.CommunicationPreferencesAction;
import jm.CommunicationPreferencesBrandComponent;
import jm.CommunicationPreferencesMainComponent;
import jm.CommunicationPreferencesMessagingCard;
import jm.CommunicationPreferencesOptionsComponent;
import jm.UniversalProfileBrandComponentResponse;
import jm.UniversalProfileResponse;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tm.UniversalProfileImpressionAnalyticEvent;
import tm.UniversalProfileInteractionAnalyticEvent;
import tm.UniversalProfilePageViewAnalyticEvent;

/* compiled from: GetEventExtension.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\n\u001a\u0004\u0018\u00010\t*\u00020\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Ljm/y$b;", "Ltm/o9;", "b", "(Ljm/y$b;)Ltm/o9;", "Ljm/d2$a;", "Ltm/n8;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljm/d2$a;)Ltm/n8;", "Ljm/m0;", "Ltm/za;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljm/m0;)Ltm/za;", "customer-profile_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: aw1.c */
/* loaded from: classes18.dex */
public final class C5475c {
    /* renamed from: a */
    public static final UniversalProfileImpressionAnalyticEvent m25238a(@NotNull UniversalProfileResponse.CommunicationCommonPreferences communicationCommonPreferences) {
        Intrinsics.checkNotNullParameter(communicationCommonPreferences, "<this>");
        CommunicationPreferencesMainComponent.Analytic analytic = (CommunicationPreferencesMainComponent.Analytic) CollectionsKt.firstOrNull(communicationCommonPreferences.getCommunicationPreferencesMainComponent().m111209a());
        if (analytic != null) {
            return analytic.getUniversalProfileImpressionAnalyticEvent();
        }
        return null;
    }

    /* renamed from: b */
    public static final UniversalProfileInteractionAnalyticEvent m25239b(@NotNull CommunicationPreferencesOptionsComponent.Option option) {
        CommunicationPreferencesAction communicationPreferencesAction;
        List<CommunicationPreferencesAction.Analytic> listM111034a;
        CommunicationPreferencesAction.Analytic analytic;
        Intrinsics.checkNotNullParameter(option, "<this>");
        CommunicationPreferencesMessagingCard.Action action = option.getCommunicationPreferencesMessagingCard().getAction();
        if (action == null || (communicationPreferencesAction = action.getCommunicationPreferencesAction()) == null || (listM111034a = communicationPreferencesAction.m111034a()) == null || (analytic = (CommunicationPreferencesAction.Analytic) CollectionsKt.firstOrNull(listM111034a)) == null) {
            return null;
        }
        return analytic.getUniversalProfileInteractionAnalyticEvent();
    }

    /* renamed from: c */
    public static final UniversalProfilePageViewAnalyticEvent m25240c(@NotNull UniversalProfileBrandComponentResponse universalProfileBrandComponentResponse) {
        Intrinsics.checkNotNullParameter(universalProfileBrandComponentResponse, "<this>");
        CommunicationPreferencesBrandComponent.Analytic analytic = (CommunicationPreferencesBrandComponent.Analytic) CollectionsKt.firstOrNull(universalProfileBrandComponentResponse.getCommunicationBrandPreferences().getCommunicationPreferencesBrandComponent().m111070a());
        if (analytic != null) {
            return analytic.getUniversalProfilePageViewAnalyticEvent();
        }
        return null;
    }
}
