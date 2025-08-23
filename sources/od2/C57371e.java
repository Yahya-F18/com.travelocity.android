package od2;

import cd2.AbstractC7937n1;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ImpressionTrackingFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p415lq.UIGraphicFragment;
import p519pv.PropertyListingFlexibleDateSearchCardFragment;

/* compiled from: LodgingFlexibleDateSearchData.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lpv/d1;", "Lcd2/n1$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lpv/d1;)Lcd2/n1$b;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: od2.e */
/* loaded from: classes19.dex */
public final class C57371e {
    @NotNull
    /* renamed from: a */
    public static final AbstractC7937n1.b m179155a(@NotNull PropertyListingFlexibleDateSearchCardFragment propertyListingFlexibleDateSearchCardFragment) {
        PropertyListingFlexibleDateSearchCardFragment.OnEGDSStandardMessagingCard onEGDSStandardMessagingCard;
        PropertyListingFlexibleDateSearchCardFragment.ImpressionTracking impressionTracking;
        PropertyListingFlexibleDateSearchCardFragment.OnUISecondaryButton onUISecondaryButton;
        PropertyListingFlexibleDateSearchCardFragment.OnUISecondaryButton onUISecondaryButton2;
        PropertyListingFlexibleDateSearchCardFragment.OnEGDSStandardMessagingCard onEGDSStandardMessagingCard2;
        PropertyListingFlexibleDateSearchCardFragment.OnEGDSStandardMessagingCard onEGDSStandardMessagingCard3;
        PropertyListingFlexibleDateSearchCardFragment.OnEGDSStandardMessagingCard onEGDSStandardMessagingCard4;
        PropertyListingFlexibleDateSearchCardFragment.Graphic graphic;
        UIGraphicFragment uIGraphicFragment;
        UIGraphicFragment.OnIcon onIcon;
        Intrinsics.checkNotNullParameter(propertyListingFlexibleDateSearchCardFragment, "<this>");
        PropertyListingFlexibleDateSearchCardFragment.CardContent cardContent = propertyListingFlexibleDateSearchCardFragment.getCardContent();
        ImpressionTrackingFragment impressionTrackingFragment = null;
        Icon icon = (cardContent == null || (onEGDSStandardMessagingCard4 = cardContent.getOnEGDSStandardMessagingCard()) == null || (graphic = onEGDSStandardMessagingCard4.getGraphic()) == null || (uIGraphicFragment = graphic.getUIGraphicFragment()) == null || (onIcon = uIGraphicFragment.getOnIcon()) == null) ? null : onIcon.getIcon();
        PropertyListingFlexibleDateSearchCardFragment.CardContent cardContent2 = propertyListingFlexibleDateSearchCardFragment.getCardContent();
        String heading = (cardContent2 == null || (onEGDSStandardMessagingCard3 = cardContent2.getOnEGDSStandardMessagingCard()) == null) ? null : onEGDSStandardMessagingCard3.getHeading();
        PropertyListingFlexibleDateSearchCardFragment.CardContent cardContent3 = propertyListingFlexibleDateSearchCardFragment.getCardContent();
        String message = (cardContent3 == null || (onEGDSStandardMessagingCard2 = cardContent3.getOnEGDSStandardMessagingCard()) == null) ? null : onEGDSStandardMessagingCard2.getMessage();
        PropertyListingFlexibleDateSearchCardFragment.ChangeDatesButton changeDatesButton = propertyListingFlexibleDateSearchCardFragment.getChangeDatesButton();
        String primary = (changeDatesButton == null || (onUISecondaryButton2 = changeDatesButton.getOnUISecondaryButton()) == null) ? null : onUISecondaryButton2.getPrimary();
        PropertyListingFlexibleDateSearchCardFragment.ChangeDatesButton changeDatesButton2 = propertyListingFlexibleDateSearchCardFragment.getChangeDatesButton();
        PropertyListingFlexibleDateSearchCardFragment.Analytics analytics = (changeDatesButton2 == null || (onUISecondaryButton = changeDatesButton2.getOnUISecondaryButton()) == null) ? null : onUISecondaryButton.getAnalytics();
        PropertyListingFlexibleDateSearchCardFragment.CardContent cardContent4 = propertyListingFlexibleDateSearchCardFragment.getCardContent();
        if (cardContent4 != null && (onEGDSStandardMessagingCard = cardContent4.getOnEGDSStandardMessagingCard()) != null && (impressionTracking = onEGDSStandardMessagingCard.getImpressionTracking()) != null) {
            impressionTrackingFragment = impressionTracking.getImpressionTrackingFragment();
        }
        return new AbstractC7937n1.b(new LodgingFlexibleDateSearchData(icon, heading, message, primary, analytics, impressionTrackingFragment));
    }
}
