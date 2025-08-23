package we2;

import cd2.AbstractC7937n1;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsButton;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p519pv.PropertySearchListingsSoldOutCard;

/* compiled from: SoldOutResultData.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lpv/t1;", "Lcd2/n1$m;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lpv/t1;)Lcd2/n1$m;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: we2.f */
/* loaded from: classes19.dex */
public final class C79361f {
    @NotNull
    /* renamed from: a */
    public static final AbstractC7937n1.m m250126a(@NotNull PropertySearchListingsSoldOutCard propertySearchListingsSoldOutCard) {
        Intrinsics.checkNotNullParameter(propertySearchListingsSoldOutCard, "<this>");
        PropertySearchListingsSoldOutCard.ActionButton actionButton = propertySearchListingsSoldOutCard.getActionButton();
        EgdsButton egdsButton = actionButton != null ? actionButton.getEgdsButton() : null;
        PropertySearchListingsSoldOutCard.Analytics analytics = propertySearchListingsSoldOutCard.getAnalytics();
        ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics = analytics != null ? analytics.getClientSideImpressionEventAnalytics() : null;
        PropertySearchListingsSoldOutCard.Content content = propertySearchListingsSoldOutCard.getContent();
        return new AbstractC7937n1.m(new SoldOutData(egdsButton, clientSideImpressionEventAnalytics, content != null ? content.getEgdsStandardMessagingCard() : null));
    }
}
