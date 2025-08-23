package de2;

import cd2.AbstractC7937n1;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsButton;
import ge.EgdsStandardMessagingCard;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p325iv.PropertySearchQuery;
import p519pv.LodgingHeadingFragment;
import p519pv.PropertySearchListingsOverfilteredCard;
import p813zj.ShoppingAppliedFilter;
import rc2.FilterData;

/* compiled from: OverfilteredResultData.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\bH\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\u000e\u001a\u00020\r*\u00020\fH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001b\u0010\u0013\u001a\u0004\u0018\u00010\u0012*\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0013\u0010\u0017\u001a\u00020\u0016*\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lpv/m1;", "Lcd2/n1$g;", "e", "(Lpv/m1;)Lcd2/n1$g;", "Lpv/m1$d;", "Lrc2/a;", "b", "(Lpv/m1$d;)Lrc2/a;", "Lpv/t;", "Lcd2/n1$c;", "d", "(Lpv/t;)Lcd2/n1$c;", "Lge/m1;", "Lde2/l;", PhoneLaunchActivity.TAG, "(Lge/m1;)Lde2/l;", "", "Liv/b$f0;", "Lde2/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;)Lde2/b;", "Lpv/m1$e;", "Lde2/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lpv/m1$e;)Lde2/a;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: de2.k */
/* loaded from: classes19.dex */
public final class C21695k {
    /* renamed from: a */
    public static final C21686b m63752a(@NotNull List<PropertySearchQuery.PropertySearchListing> list) {
        EgdsStandardMessagingCard egdsStandardMessagingCard;
        PropertySearchListingsOverfilteredCard propertySearchListingsOverfilteredCard;
        PropertySearchListingsOverfilteredCard.Content content;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                egdsStandardMessagingCard = null;
                break;
            }
            PropertySearchQuery.OnPropertySearchListingsOverfilteredCard onPropertySearchListingsOverfilteredCard = ((PropertySearchQuery.PropertySearchListing) it.next()).getOnPropertySearchListingsOverfilteredCard();
            egdsStandardMessagingCard = (onPropertySearchListingsOverfilteredCard == null || (propertySearchListingsOverfilteredCard = onPropertySearchListingsOverfilteredCard.getPropertySearchListingsOverfilteredCard()) == null || (content = propertySearchListingsOverfilteredCard.getContent()) == null) ? null : content.getEgdsStandardMessagingCard();
            if (egdsStandardMessagingCard != null) {
                break;
            }
        }
        if (egdsStandardMessagingCard == null) {
            return null;
        }
        String heading = egdsStandardMessagingCard.getHeading();
        String message = egdsStandardMessagingCard.getMessage();
        if (message.length() == 0) {
            message = null;
        }
        EgdsStandardMessagingCard.ImpressionTracking impressionTracking = egdsStandardMessagingCard.getImpressionTracking();
        return new C21686b(heading, message, impressionTracking != null ? impressionTracking.getClientSideAnalytics() : null);
    }

    @NotNull
    /* renamed from: b */
    public static final FilterData m63753b(@NotNull PropertySearchListingsOverfilteredCard.FilterPill filterPill) {
        ShoppingAppliedFilter.RemoveAnalytics removeAnalytics;
        ShoppingAppliedFilter.Filter filter;
        Intrinsics.checkNotNullParameter(filterPill, "<this>");
        ShoppingAppliedFilter shoppingAppliedFilter = filterPill.getShoppingAppliedFilter();
        ClientSideAnalytics clientSideAnalytics = null;
        ShoppingAppliedFilter.OnEGDSBasicRemovablePill onEGDSBasicRemovablePill = (shoppingAppliedFilter == null || (filter = shoppingAppliedFilter.getFilter()) == null) ? null : filter.getOnEGDSBasicRemovablePill();
        String primary = onEGDSBasicRemovablePill != null ? onEGDSBasicRemovablePill.getPrimary() : null;
        String value = onEGDSBasicRemovablePill != null ? onEGDSBasicRemovablePill.getValue() : null;
        String name = onEGDSBasicRemovablePill != null ? onEGDSBasicRemovablePill.getName() : null;
        if (onEGDSBasicRemovablePill != null && (removeAnalytics = onEGDSBasicRemovablePill.getRemoveAnalytics()) != null) {
            clientSideAnalytics = removeAnalytics.getClientSideAnalytics();
        }
        return new FilterData(primary, value, name, clientSideAnalytics);
    }

    /* renamed from: c */
    public static final ImpressionEventAnalytics m63754c(PropertySearchListingsOverfilteredCard.ImpressionAnalytics impressionAnalytics) {
        ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics = impressionAnalytics.getClientSideImpressionEventAnalytics();
        return new ImpressionEventAnalytics(clientSideImpressionEventAnalytics.getEvent(), clientSideImpressionEventAnalytics.getReferrerId(), clientSideImpressionEventAnalytics.getLinkName());
    }

    @NotNull
    /* renamed from: d */
    public static final AbstractC7937n1.c m63755d(@NotNull LodgingHeadingFragment lodgingHeadingFragment) {
        Intrinsics.checkNotNullParameter(lodgingHeadingFragment, "<this>");
        return new AbstractC7937n1.c(lodgingHeadingFragment.getValue());
    }

    @NotNull
    /* renamed from: e */
    public static final AbstractC7937n1.g m63756e(@NotNull PropertySearchListingsOverfilteredCard propertySearchListingsOverfilteredCard) {
        PropertySearchListingsOverfilteredCard.Button button;
        EgdsButton egdsButton;
        EgdsStandardMessagingCard egdsStandardMessagingCard;
        EgdsStandardMessagingCard.Graphic graphic;
        EgdsStandardMessagingCard.OnIcon onIcon;
        EgdsStandardMessagingCard egdsStandardMessagingCard2;
        EgdsStandardMessagingCard egdsStandardMessagingCard3;
        Intrinsics.checkNotNullParameter(propertySearchListingsOverfilteredCard, "<this>");
        PropertySearchListingsOverfilteredCard.Content content = propertySearchListingsOverfilteredCard.getContent();
        ArrayList arrayList = null;
        String heading = (content == null || (egdsStandardMessagingCard3 = content.getEgdsStandardMessagingCard()) == null) ? null : egdsStandardMessagingCard3.getHeading();
        PropertySearchListingsOverfilteredCard.Content content2 = propertySearchListingsOverfilteredCard.getContent();
        String message = (content2 == null || (egdsStandardMessagingCard2 = content2.getEgdsStandardMessagingCard()) == null) ? null : egdsStandardMessagingCard2.getMessage();
        PropertySearchListingsOverfilteredCard.Content content3 = propertySearchListingsOverfilteredCard.getContent();
        Icon icon = (content3 == null || (egdsStandardMessagingCard = content3.getEgdsStandardMessagingCard()) == null || (graphic = egdsStandardMessagingCard.getGraphic()) == null || (onIcon = graphic.getOnIcon()) == null) ? null : onIcon.getIcon();
        PropertySearchListingsOverfilteredCard.Action action = propertySearchListingsOverfilteredCard.getAction();
        RemoveAllButton removeAllButtonM63757f = (action == null || (button = action.getButton()) == null || (egdsButton = button.getEgdsButton()) == null) ? null : m63757f(egdsButton);
        PropertySearchListingsOverfilteredCard.ImpressionAnalytics impressionAnalytics = propertySearchListingsOverfilteredCard.getImpressionAnalytics();
        ImpressionEventAnalytics impressionEventAnalyticsM63754c = impressionAnalytics != null ? m63754c(impressionAnalytics) : null;
        List<PropertySearchListingsOverfilteredCard.FilterPill> listM190920c = propertySearchListingsOverfilteredCard.m190920c();
        if (listM190920c != null) {
            List<PropertySearchListingsOverfilteredCard.FilterPill> list = listM190920c;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(m63753b((PropertySearchListingsOverfilteredCard.FilterPill) it.next()));
            }
        }
        return new AbstractC7937n1.g(new OverfilteredCardData(heading, message, icon, arrayList, removeAllButtonM63757f, impressionEventAnalyticsM63754c));
    }

    @NotNull
    /* renamed from: f */
    public static final RemoveAllButton m63757f(@NotNull EgdsButton egdsButton) {
        Intrinsics.checkNotNullParameter(egdsButton, "<this>");
        String primary = egdsButton.getPrimary();
        EgdsButton.Analytics analytics = egdsButton.getAnalytics();
        return new RemoveAllButton(primary, analytics != null ? analytics.getClientSideAnalytics() : null);
    }
}
