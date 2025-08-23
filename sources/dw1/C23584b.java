package dw1;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsStandardMessagingCard;
import kotlin.Metadata;

/* compiled from: CommunicationPreferencesMessagingCardData.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lge/b8;", "Ldw1/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lge/b8;)Ldw1/a;", "customer-profile_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dw1.b */
/* loaded from: classes18.dex */
public final class C23584b {
    /* renamed from: a */
    public static final CommunicationPreferencesMessagingCardData m69329a(EgdsStandardMessagingCard egdsStandardMessagingCard) {
        Icon icon;
        EgdsStandardMessagingCard.OnMark onMark;
        EgdsStandardMessagingCard.OnMark onMark2;
        String token = null;
        if (egdsStandardMessagingCard == null) {
            return null;
        }
        String heading = egdsStandardMessagingCard.getHeading();
        String message = egdsStandardMessagingCard.getMessage();
        EgdsStandardMessagingCard.Graphic graphic = egdsStandardMessagingCard.getGraphic();
        String token2 = (graphic == null || (onMark2 = graphic.getOnMark()) == null) ? null : onMark2.getToken();
        EgdsStandardMessagingCard.Graphic graphic2 = egdsStandardMessagingCard.getGraphic();
        String description = (graphic2 == null || (onMark = graphic2.getOnMark()) == null) ? null : onMark.getDescription();
        EgdsStandardMessagingCard.RightIcon rightIcon = egdsStandardMessagingCard.getRightIcon();
        if (rightIcon != null && (icon = rightIcon.getIcon()) != null) {
            token = icon.getToken();
        }
        return new CommunicationPreferencesMessagingCardData(heading, message, token2, description, token);
    }
}
