package r02;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsBadge;
import ge.EgdsGalleryCarousel;
import ge.EgdsSpannableList;
import ge.IncentivesMediaItemFragment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jo.DiscoveryCard;
import jo.DiscoveryCardBadges;
import jo.DiscoveryCardMedia;
import jo.DiscoveryClientSideAnalytics;
import jo.DiscoveryDetailsList;
import jo.DiscoveryHeading;
import jo.DiscoveryMediaItem;
import jo.DiscoveryUILinkAction;
import ke.Image;
import ke.Uri;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.rq0;
import md0.uq4;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import p189du.CollectionMediaOfferTile;
import sy.PropertyPrice;
import us.IncentivesMediaFragment;
import us.IncentivesMediaTilePriceFragment;

/* compiled from: CollectionPackageToDiscoveryResponseMapper.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\bH\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\u000e\u001a\u00020\r*\u00020\fH\u0000¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Ldu/k;", "Ljo/b2;", "b", "(Ldu/k;)Ljo/b2;", "Lge/h7;", "Ljo/s3$j;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lge/h7;)Ljo/s3$j;", "Lus/d1$a;", "Ljo/c2$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lus/d1$a;)Ljo/c2$b;", "Lus/h1$a;", "Ljo/c2$c;", "d", "(Lus/h1$a;)Ljo/c2$c;", "discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: r02.f */
/* loaded from: classes19.dex */
public final class C63525f {
    /* renamed from: a */
    public static final DiscoveryDetailsList.OnEGDSSpannableList m197782a(EgdsSpannableList egdsSpannableList) {
        rq0 listType = egdsSpannableList.getListType();
        List<EgdsSpannableList.Item> listM87670a = egdsSpannableList.m87670a();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM87670a, 10));
        for (EgdsSpannableList.Item item : listM87670a) {
            arrayList.add(new EgdsSpannableList.Item(item.get__typename(), item.getEgdsSpannableListItem()));
        }
        return new DiscoveryDetailsList.OnEGDSSpannableList("", new EgdsSpannableList("", arrayList, listType));
    }

    @NotNull
    /* renamed from: b */
    public static final DiscoveryCard m197783b(@NotNull CollectionMediaOfferTile collectionMediaOfferTile) {
        DiscoveryCard.CardAction cardAction;
        DiscoveryCard.Heading heading;
        DiscoveryCard.Badges badges;
        DiscoveryCard.Media media;
        IncentivesMediaItemFragment incentivesMediaItemFragment;
        IncentivesMediaItemFragment.Media media2;
        PropertyPrice propertyPrice;
        EgdsSpannableList egdsSpannableList;
        Intrinsics.checkNotNullParameter(collectionMediaOfferTile, "<this>");
        List<IncentivesMediaFragment.Badge> listM239122a = collectionMediaOfferTile.getMedia().getIncentivesMediaFragment().m239122a();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM239122a, 10));
        Iterator<T> it = listM239122a.iterator();
        while (it.hasNext()) {
            arrayList.add(m197784c((IncentivesMediaFragment.Badge) it.next()));
        }
        IncentivesMediaTilePriceFragment.Badge badge = collectionMediaOfferTile.getPrice().getIncentivesMediaTilePriceFragment().getBadge();
        DiscoveryCard.Badges badges2 = new DiscoveryCard.Badges("", new DiscoveryCardBadges(arrayList, badge != null ? m197785d(badge) : null, null));
        DiscoveryCard.CardAction cardAction2 = new DiscoveryCard.CardAction("", new DiscoveryUILinkAction(null, new DiscoveryUILinkAction.Analytics("", new DiscoveryClientSideAnalytics(vr0.f205000g, collectionMediaOfferTile.getCardLink().getIncentivesActionLinkFragment().getClickAnalytics().getIncentivesAnalytics().getLinkName(), collectionMediaOfferTile.getCardLink().getIncentivesActionLinkFragment().getClickAnalytics().getIncentivesAnalytics().getReferrerId(), C41063f.m123527n(), C41063f.m123527n())), new DiscoveryUILinkAction.Resource(collectionMediaOfferTile.getCardLink().get__typename(), new Uri("HttpURI", collectionMediaOfferTile.getCardLink().getIncentivesActionLinkFragment().getResource().getValue(), null, null, null, null)), uq4.f202408i, false));
        CollectionMediaOfferTile.Details details = collectionMediaOfferTile.getDetails();
        DiscoveryCard.DetailsList detailsList = (details == null || (egdsSpannableList = details.getEgdsSpannableList()) == null) ? null : new DiscoveryCard.DetailsList("", new DiscoveryDetailsList("", null, null, null, null, m197782a(egdsSpannableList)));
        DiscoveryCard.Heading heading2 = new DiscoveryCard.Heading("", new DiscoveryHeading(collectionMediaOfferTile.getContent().getTitle(), collectionMediaOfferTile.getContent().getTitle(), collectionMediaOfferTile.getContent().getSubTitle(), collectionMediaOfferTile.getContent().getSubTitle(), null, null));
        DiscoveryCard.Impression impression = new DiscoveryCard.Impression("", new DiscoveryClientSideAnalytics(vr0.f205001h, collectionMediaOfferTile.getCardLink().getIncentivesActionLinkFragment().getImpressionAnalytics().getIncentivesAnalytics().getLinkName(), collectionMediaOfferTile.getCardLink().getIncentivesActionLinkFragment().getImpressionAnalytics().getIncentivesAnalytics().getReferrerId(), C41063f.m123527n(), C41063f.m123527n()));
        IncentivesMediaTilePriceFragment.PropertyPrice propertyPrice2 = collectionMediaOfferTile.getPrice().getIncentivesMediaTilePriceFragment().getPropertyPrice();
        DiscoveryCard.LegacyPrice legacyPrice = (propertyPrice2 == null || (propertyPrice = propertyPrice2.getPropertyPrice()) == null) ? null : new DiscoveryCard.LegacyPrice("", propertyPrice);
        EgdsGalleryCarousel.Medium medium = (EgdsGalleryCarousel.Medium) CollectionsKt.firstOrNull(collectionMediaOfferTile.getMedia().getIncentivesMediaFragment().getGallery().getEgdsGalleryCarousel().m88563b());
        if (medium == null || (incentivesMediaItemFragment = medium.getIncentivesMediaItemFragment()) == null || (media2 = incentivesMediaItemFragment.getMedia()) == null) {
            cardAction = cardAction2;
            heading = heading2;
            badges = badges2;
            media = null;
        } else {
            cardAction = cardAction2;
            heading = heading2;
            badges = badges2;
            media = new DiscoveryCard.Media(collectionMediaOfferTile.getMedia().get__typename(), new DiscoveryCardMedia("", new DiscoveryCardMedia.OnDiscoveryMediaItem("", new DiscoveryMediaItem(null, new DiscoveryMediaItem.Media("", new DiscoveryMediaItem.OnImage(media2.get__typename(), new Image(null, media2.getImage().m120541e(), media2.getImage().m120543g(), null))))), null));
        }
        return new DiscoveryCard("", new DiscoveryCard.OnGenericDiscoveryCard("", "", heading, media, badges, detailsList, null, legacyPrice, null, impression, null, cardAction, null, null), null, null, null);
    }

    @NotNull
    /* renamed from: c */
    public static final DiscoveryCardBadges.Heading m197784c(@NotNull IncentivesMediaFragment.Badge badge) {
        Intrinsics.checkNotNullParameter(badge, "<this>");
        return new DiscoveryCardBadges.Heading("", new EgdsBadge("", badge.getEgdsStandardBadge(), badge.getEgdsLoyaltyBadge()));
    }

    @NotNull
    /* renamed from: d */
    public static final DiscoveryCardBadges.Price m197785d(@NotNull IncentivesMediaTilePriceFragment.Badge badge) {
        Intrinsics.checkNotNullParameter(badge, "<this>");
        return new DiscoveryCardBadges.Price("", new EgdsBadge("", badge.getEgdsStandardBadge(), badge.getEgdsLoyaltyBadge()));
    }
}
