package rw1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tm.UniversalProfileAnalyticEvent;
import tm.UniversalProfileButton;
import tm.UniversalProfileDeletePhoneNumberButton;
import tm.UniversalProfileInteractionAnalyticEvent;
import tm.UniversalProfileRedirectAction;
import tm.UniversalProfileShowSheetAction;
import tm.UniversalProfileStandardLink;
import tm.UniversalProfileUpdatePhoneAction;

/* compiled from: UniversalProfileAnalyticEventExtentions.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0001*\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\b\u001a\u0004\u0018\u00010\u0001*\u00020\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0001*\u00020\n¢\u0006\u0004\b\u000b\u0010\f\u001a\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0001*\u00020\r¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0011*\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Ltm/tb;", "Ltm/u1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ltm/tb;)Ltm/u1;", "Ltm/yb;", "d", "(Ltm/yb;)Ltm/u1;", "Ltm/dd;", "e", "(Ltm/dd;)Ltm/u1;", "Ltm/g3;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ltm/g3;)Ltm/u1;", "Ltm/h6;", "b", "(Ltm/h6;)Ltm/u1;", "Ltm/pe;", "Ltm/o9;", PhoneLaunchActivity.TAG, "(Ltm/pe;)Ltm/o9;", "customer-profile_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rw1.y0 */
/* loaded from: classes18.dex */
public final class C66144y0 {
    /* renamed from: a */
    public static final UniversalProfileAnalyticEvent m207421a(@NotNull UniversalProfileButton universalProfileButton) {
        Intrinsics.checkNotNullParameter(universalProfileButton, "<this>");
        UniversalProfileButton.Analytic analytic = (UniversalProfileButton.Analytic) CollectionsKt.firstOrNull(universalProfileButton.getAction().m231203a());
        if (analytic != null) {
            return analytic.getUniversalProfileAnalyticEvent();
        }
        return null;
    }

    /* renamed from: b */
    public static final UniversalProfileAnalyticEvent m207422b(@NotNull UniversalProfileDeletePhoneNumberButton universalProfileDeletePhoneNumberButton) {
        Intrinsics.checkNotNullParameter(universalProfileDeletePhoneNumberButton, "<this>");
        UniversalProfileDeletePhoneNumberButton.Analytic analytic = (UniversalProfileDeletePhoneNumberButton.Analytic) CollectionsKt.firstOrNull(universalProfileDeletePhoneNumberButton.getAction().m231268a());
        if (analytic != null) {
            return analytic.getUniversalProfileAnalyticEvent();
        }
        return null;
    }

    /* renamed from: c */
    public static final UniversalProfileAnalyticEvent m207423c(@NotNull UniversalProfileRedirectAction universalProfileRedirectAction) {
        Intrinsics.checkNotNullParameter(universalProfileRedirectAction, "<this>");
        UniversalProfileRedirectAction.Analytic analytic = (UniversalProfileRedirectAction.Analytic) CollectionsKt.firstOrNull(universalProfileRedirectAction.m231911a());
        if (analytic != null) {
            return analytic.getUniversalProfileAnalyticEvent();
        }
        return null;
    }

    /* renamed from: d */
    public static final UniversalProfileAnalyticEvent m207424d(@NotNull UniversalProfileShowSheetAction universalProfileShowSheetAction) {
        Intrinsics.checkNotNullParameter(universalProfileShowSheetAction, "<this>");
        UniversalProfileShowSheetAction.Analytic analytic = (UniversalProfileShowSheetAction.Analytic) CollectionsKt.firstOrNull(universalProfileShowSheetAction.m232136a());
        if (analytic != null) {
            return analytic.getUniversalProfileAnalyticEvent();
        }
        return null;
    }

    /* renamed from: e */
    public static final UniversalProfileAnalyticEvent m207425e(@NotNull UniversalProfileStandardLink universalProfileStandardLink) {
        List<UniversalProfileRedirectAction.Analytic> listM231911a;
        UniversalProfileRedirectAction.Analytic analytic;
        Intrinsics.checkNotNullParameter(universalProfileStandardLink, "<this>");
        UniversalProfileRedirectAction universalProfileRedirectAction = universalProfileStandardLink.getAction().getUniversalProfileRedirectAction();
        if (universalProfileRedirectAction == null || (listM231911a = universalProfileRedirectAction.m231911a()) == null || (analytic = (UniversalProfileRedirectAction.Analytic) CollectionsKt.firstOrNull(listM231911a)) == null) {
            return null;
        }
        return analytic.getUniversalProfileAnalyticEvent();
    }

    /* renamed from: f */
    public static final UniversalProfileInteractionAnalyticEvent m207426f(@NotNull UniversalProfileUpdatePhoneAction universalProfileUpdatePhoneAction) {
        Intrinsics.checkNotNullParameter(universalProfileUpdatePhoneAction, "<this>");
        UniversalProfileUpdatePhoneAction.Analytic analytic = (UniversalProfileUpdatePhoneAction.Analytic) CollectionsKt.firstOrNull(universalProfileUpdatePhoneAction.m231708a());
        if (analytic != null) {
            return analytic.getUniversalProfileInteractionAnalyticEvent();
        }
        return null;
    }
}
