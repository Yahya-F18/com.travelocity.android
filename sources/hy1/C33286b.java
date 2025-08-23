package hy1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p412ln.TravelShopCollectionsQuery;

/* compiled from: TravelShopExtension.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lln/a$o;", "Lhy1/c;", "b", "(Lln/a$o;)Lhy1/c;", "Lln/a$m;", "Lhy1/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lln/a$m;)Lhy1/a;", "destination_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hy1.b */
/* loaded from: classes18.dex */
public final class C33286b {
    @NotNull
    /* renamed from: a */
    public static final TravelShopCollectionCard m98617a(@NotNull TravelShopCollectionsQuery.OnTravelShopCard onTravelShopCard) {
        TravelShopCollectionsQuery.Action action;
        TravelShopCollectionsQuery.Analytics analytics;
        TravelShopCollectionsQuery.Action action2;
        TravelShopCollectionsQuery.Resource resource;
        TravelShopCollectionsQuery.Image image;
        Intrinsics.checkNotNullParameter(onTravelShopCard, "<this>");
        String title = onTravelShopCard.getTitle();
        String subTitle = onTravelShopCard.getSubTitle();
        String str = subTitle == null ? "" : subTitle;
        String description = onTravelShopCard.getDescription();
        String str2 = description == null ? "" : description;
        TravelShopCollectionsQuery.Image1 image2 = onTravelShopCard.getAvatar().getImage();
        ClientSideAnalytics clientSideAnalytics = null;
        String url = image2 != null ? image2.getUrl() : null;
        String str3 = url == null ? "" : url;
        TravelShopCollectionsQuery.Background background = onTravelShopCard.getBackground();
        String url2 = (background == null || (image = background.getImage()) == null) ? null : image.getUrl();
        if (url2 == null) {
            url2 = "";
        }
        TravelShopCollectionsQuery.Impression1 impression = onTravelShopCard.getImpression();
        ClientSideAnalytics clientSideAnalytics2 = impression != null ? impression.getClientSideAnalytics() : null;
        TravelShopCollectionsQuery.Background background2 = onTravelShopCard.getBackground();
        String value = (background2 == null || (action2 = background2.getAction()) == null || (resource = action2.getResource()) == null) ? null : resource.getValue();
        if (value == null) {
            value = "";
        }
        TravelShopCollectionsQuery.Background background3 = onTravelShopCard.getBackground();
        if (background3 != null && (action = background3.getAction()) != null && (analytics = action.getAnalytics()) != null) {
            clientSideAnalytics = analytics.getClientSideAnalytics();
        }
        return new TravelShopCollectionCard(title, str, str2, url2, str3, clientSideAnalytics2, value, clientSideAnalytics);
    }

    /* renamed from: b */
    public static final TravelShopResponse m98618b(@NotNull TravelShopCollectionsQuery.TravelShopCollections travelShopCollections) {
        Intrinsics.checkNotNullParameter(travelShopCollections, "<this>");
        List<TravelShopCollectionsQuery.Card> listM139778b = travelShopCollections.m139778b();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listM139778b.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            TravelShopCollectionsQuery.OnTravelShopCard onTravelShopCard = ((TravelShopCollectionsQuery.Card) it.next()).getOnTravelShopCard();
            TravelShopCollectionCard travelShopCollectionCardM98617a = onTravelShopCard != null ? m98617a(onTravelShopCard) : null;
            if (travelShopCollectionCardM98617a != null) {
                arrayList.add(travelShopCollectionCardM98617a);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new TravelShopResponse(travelShopCollections.getHeader(), travelShopCollections.getDescription(), arrayList, travelShopCollections.getImpression().getClientSideAnalytics(), travelShopCollections.getBottomLink().getEgdsStandardLink());
    }
}
