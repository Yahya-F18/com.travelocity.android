package l62;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsTextWrapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.ww0;
import org.jetbrains.annotations.NotNull;
import p603sq.FlightsOneClickFareUpgradeLoadingQuery;
import p650uq.FlightsOneClickFareUpgradeCardLoading;
import p650uq.FlightsSelectedFareSectionTitleFragment;

/* compiled from: OneClickFareUpgradeLoadingDataHelper.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lsq/b$g;", "Ll62/f1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lsq/b$g;)Ll62/f1;", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: l62.w0 */
/* loaded from: classes19.dex */
public final class C43143w0 {
    @NotNull
    /* renamed from: a */
    public static final OneClickFareUpgradeTitle m136028a(@NotNull FlightsOneClickFareUpgradeLoadingQuery.OneClickFareUpgradeCard oneClickFareUpgradeCard) {
        FlightsOneClickFareUpgradeCardLoading.Title title;
        FlightsSelectedFareSectionTitleFragment flightsSelectedFareSectionTitleFragment;
        FlightsOneClickFareUpgradeCardLoading.Title title2;
        FlightsSelectedFareSectionTitleFragment flightsSelectedFareSectionTitleFragment2;
        FlightsSelectedFareSectionTitleFragment.Icon icon;
        FlightsOneClickFareUpgradeCardLoading.Title title3;
        FlightsSelectedFareSectionTitleFragment flightsSelectedFareSectionTitleFragment3;
        FlightsSelectedFareSectionTitleFragment.Title title4;
        Intrinsics.checkNotNullParameter(oneClickFareUpgradeCard, "<this>");
        FlightsOneClickFareUpgradeCardLoading.SelectedFareSection selectedFareSection = oneClickFareUpgradeCard.getFlightsOneClickFareUpgradeCardLoading().getSelectedFareSection();
        ww0 fareNameAvailable = null;
        EgdsTextWrapper egdsTextWrapper = (selectedFareSection == null || (title3 = selectedFareSection.getTitle()) == null || (flightsSelectedFareSectionTitleFragment3 = title3.getFlightsSelectedFareSectionTitleFragment()) == null || (title4 = flightsSelectedFareSectionTitleFragment3.getTitle()) == null) ? null : title4.getEgdsTextWrapper();
        FlightsOneClickFareUpgradeCardLoading.SelectedFareSection selectedFareSection2 = oneClickFareUpgradeCard.getFlightsOneClickFareUpgradeCardLoading().getSelectedFareSection();
        Icon icon2 = (selectedFareSection2 == null || (title2 = selectedFareSection2.getTitle()) == null || (flightsSelectedFareSectionTitleFragment2 = title2.getFlightsSelectedFareSectionTitleFragment()) == null || (icon = flightsSelectedFareSectionTitleFragment2.getIcon()) == null) ? null : icon.getIcon();
        FlightsOneClickFareUpgradeCardLoading.SelectedFareSection selectedFareSection3 = oneClickFareUpgradeCard.getFlightsOneClickFareUpgradeCardLoading().getSelectedFareSection();
        if (selectedFareSection3 != null && (title = selectedFareSection3.getTitle()) != null && (flightsSelectedFareSectionTitleFragment = title.getFlightsSelectedFareSectionTitleFragment()) != null) {
            fareNameAvailable = flightsSelectedFareSectionTitleFragment.getFareNameAvailable();
        }
        return new OneClickFareUpgradeTitle(egdsTextWrapper, icon2, fareNameAvailable);
    }
}
