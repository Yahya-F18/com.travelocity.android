package kb2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.List;
import ke.Image;
import ke.UisPrimeClientSideAnalytics;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.sn3;
import md0.tn3;
import org.jetbrains.annotations.NotNull;
import s30.SavedTripSummarySection;
import s30.TripsAction;
import s30.TripsActionFields;
import s30.TripsActionOrActionContainerAction;
import s30.TripsButton;
import s30.TripsSaveActionSheet;
import za2.C86984d;
import za2.ClientSideImpressionAnalytics;

/* compiled from: TripsSaveCohesionSheetViewData.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b\u001a\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\u000e\u001a\u00020\r*\u00020\fH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u0012\u001a\u00020\u0011*\u00020\u0010H\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0013\u0010\u0016\u001a\u00020\u0015*\u00020\u0014H\u0000¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Ls30/fj;", "Lkb2/m1;", "e", "(Ls30/fj;)Lkb2/m1;", "Lmd0/sn3;", "theme", "Lmd0/tn3;", "b", "(Lmd0/sn3;)Lmd0/tn3;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "Ls30/fj$c;", "Lkb2/b0;", "d", "(Ls30/fj$c;)Lkb2/b0;", "Ls30/g2$a;", "Lke/m4;", PhoneLaunchActivity.TAG, "(Ls30/g2$a;)Lke/m4;", "Ls30/fj$e;", "Lkb2/l;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ls30/fj$e;)Lkb2/l;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kb2.n1 */
/* loaded from: classes19.dex */
public final class C39096n1 {
    @NotNull
    /* renamed from: a */
    public static final String m116775a() {
        return "font__size__300";
    }

    @NotNull
    /* renamed from: b */
    public static final tn3 m116776b(sn3 sn3Var) {
        return sn3Var == sn3.f200935l ? tn3.f201664g : tn3.f201666i;
    }

    @NotNull
    /* renamed from: c */
    public static final DescriptiveSheetToolbar m116777c(@NotNull TripsSaveActionSheet.Toolbar toolbar) {
        TripsActionOrActionContainerAction tripsActionOrActionContainerAction;
        TripsAction tripsAction;
        TripsActionFields tripsActionFields;
        TripsActionFields.Analytics analytics;
        Intrinsics.checkNotNullParameter(toolbar, "<this>");
        TripsToolbarVM tripsToolbarVMM116685a = C39073h2.m116685a(toolbar.getTripsToolbar());
        TripsButton.ButtonAction buttonAction = toolbar.getTripsToolbar().getActions().getTripsToolbarActions().getPrimary().getTripsButton().getButtonAction();
        return new DescriptiveSheetToolbar(tripsToolbarVMM116685a, (buttonAction == null || (tripsActionOrActionContainerAction = buttonAction.getTripsActionOrActionContainerAction()) == null || (tripsAction = tripsActionOrActionContainerAction.getTripsAction()) == null || (tripsActionFields = tripsAction.getTripsActionFields()) == null || (analytics = tripsActionFields.getAnalytics()) == null) ? null : m116780f(analytics));
    }

    @NotNull
    /* renamed from: d */
    public static final SavedTripSummarySectionViewData m116778d(@NotNull TripsSaveActionSheet.SavedTripSummarySection savedTripSummarySection) {
        TripsActionOrActionContainerAction tripsActionOrActionContainerAction;
        TripsAction tripsAction;
        TripsActionFields tripsActionFields;
        TripsActionFields.Analytics analytics;
        Image image;
        Intrinsics.checkNotNullParameter(savedTripSummarySection, "<this>");
        List<SavedTripSummarySection.HeadingGroup> listM212006b = savedTripSummarySection.getSavedTripSummarySection().m212006b();
        SummaryAccessibility summaryAccessibility = new SummaryAccessibility(savedTripSummarySection.getSavedTripSummarySection().getAccessibility().getLabel(), savedTripSummarySection.getSavedTripSummarySection().getAccessibility().getHint());
        SavedTripSummarySection.Thumbnail thumbnail = savedTripSummarySection.getSavedTripSummarySection().getThumbnail();
        UisPrimeClientSideAnalytics uisPrimeClientSideAnalyticsM116780f = null;
        TripsImageVM tripsImageVMM116625a = (thumbnail == null || (image = thumbnail.getImage()) == null) ? null : C39056d1.m116625a(image);
        TripsButtonVM tripsButtonVMM116772a = C39095n0.m116772a(savedTripSummarySection.getSavedTripSummarySection().getPrimaryButton().getTripsButton());
        TripsButton.ButtonAction buttonAction = savedTripSummarySection.getSavedTripSummarySection().getPrimaryButton().getTripsButton().getButtonAction();
        if (buttonAction != null && (tripsActionOrActionContainerAction = buttonAction.getTripsActionOrActionContainerAction()) != null && (tripsAction = tripsActionOrActionContainerAction.getTripsAction()) != null && (tripsActionFields = tripsAction.getTripsActionFields()) != null && (analytics = tripsActionFields.getAnalytics()) != null) {
            uisPrimeClientSideAnalyticsM116780f = m116780f(analytics);
        }
        return new SavedTripSummarySectionViewData(listM212006b, new DescriptiveSheetButton(tripsButtonVMM116772a, uisPrimeClientSideAnalyticsM116780f), tripsImageVMM116625a, summaryAccessibility);
    }

    @NotNull
    /* renamed from: e */
    public static final TripsSaveCohesionSheetViewData m116779e(@NotNull TripsSaveActionSheet tripsSaveActionSheet) {
        TripsActionOrActionContainerAction tripsActionOrActionContainerAction;
        TripsAction tripsAction;
        TripsActionFields tripsActionFields;
        TripsActionFields.Analytics analytics;
        TripsActionOrActionContainerAction tripsActionOrActionContainerAction2;
        TripsAction tripsAction2;
        TripsActionFields tripsActionFields2;
        TripsActionFields.Analytics analytics2;
        Intrinsics.checkNotNullParameter(tripsSaveActionSheet, "<this>");
        List<String> listM211125a = tripsSaveActionSheet.m211125a();
        UisPrimeClientSideAnalytics uisPrimeClientSideAnalyticsM116780f = null;
        String str = listM211125a != null ? (String) CollectionsKt.firstOrNull(listM211125a) : null;
        String heading = tripsSaveActionSheet.getHeading();
        ClientSideImpressionAnalytics clientSideImpressionAnalyticsM272987a = C86984d.m272987a(tripsSaveActionSheet.getImpressionTracking().getClientSideImpressionAnalytics());
        TripsButtonVM tripsButtonVMM116772a = C39095n0.m116772a(tripsSaveActionSheet.getPrimaryCTA().getTripsButton());
        TripsButton.ButtonAction buttonAction = tripsSaveActionSheet.getPrimaryCTA().getTripsButton().getButtonAction();
        DescriptiveSheetButton descriptiveSheetButton = new DescriptiveSheetButton(tripsButtonVMM116772a, (buttonAction == null || (tripsActionOrActionContainerAction2 = buttonAction.getTripsActionOrActionContainerAction()) == null || (tripsAction2 = tripsActionOrActionContainerAction2.getTripsAction()) == null || (tripsActionFields2 = tripsAction2.getTripsActionFields()) == null || (analytics2 = tripsActionFields2.getAnalytics()) == null) ? null : m116780f(analytics2));
        SavedTripSummarySectionViewData savedTripSummarySectionViewDataM116778d = m116778d(tripsSaveActionSheet.getSavedTripSummarySection());
        TripsButtonVM tripsButtonVMM116772a2 = C39095n0.m116772a(tripsSaveActionSheet.getSecondaryCTA().getTripsButton());
        TripsButton.ButtonAction buttonAction2 = tripsSaveActionSheet.getSecondaryCTA().getTripsButton().getButtonAction();
        if (buttonAction2 != null && (tripsActionOrActionContainerAction = buttonAction2.getTripsActionOrActionContainerAction()) != null && (tripsAction = tripsActionOrActionContainerAction.getTripsAction()) != null && (tripsActionFields = tripsAction.getTripsActionFields()) != null && (analytics = tripsActionFields.getAnalytics()) != null) {
            uisPrimeClientSideAnalyticsM116780f = m116780f(analytics);
        }
        return new TripsSaveCohesionSheetViewData(str, heading, clientSideImpressionAnalyticsM272987a, descriptiveSheetButton, savedTripSummarySectionViewDataM116778d, new DescriptiveSheetButton(tripsButtonVMM116772a2, uisPrimeClientSideAnalyticsM116780f), m116777c(tripsSaveActionSheet.getToolbar()), null, 128, null);
    }

    @NotNull
    /* renamed from: f */
    public static final UisPrimeClientSideAnalytics m116780f(@NotNull TripsActionFields.Analytics analytics) {
        Intrinsics.checkNotNullParameter(analytics, "<this>");
        List<UisPrimeClientSideAnalytics.UisPrimeMessage> listM120756c = analytics.getUisPrimeClientSideAnalytics().m120756c();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM120756c, 10));
        for (UisPrimeClientSideAnalytics.UisPrimeMessage uisPrimeMessage : listM120756c) {
            arrayList.add(new UisPrimeClientSideAnalytics.UisPrimeMessage(uisPrimeMessage.getMessageContent(), uisPrimeMessage.getSchemaName()));
        }
        return new UisPrimeClientSideAnalytics(analytics.getUisPrimeClientSideAnalytics().getLinkName(), analytics.getUisPrimeClientSideAnalytics().getReferrerId(), arrayList);
    }
}
