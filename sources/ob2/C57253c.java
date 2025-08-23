package ob2;

import az0.AdditionalContext;
import az0.AlgorithmListItem;
import az0.DestinationListItem;
import az0.DestinationPresented;
import az0.Event;
import az0.Experience;
import az0.ImageGallery;
import az0.ImageListItem;
import az0.Module;
import az0.SearchRequest;
import az0.UserInterface;
import cd2.LodgingCardData;
import com.expedia.analytics.clickstream.ClickstreamConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.hotels.utils.HotelDetailConstants;
import java.util.ArrayList;
import java.util.List;
import ke.ClickStreamEventFragment;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p654uv.ShoppingListingContainer;
import p654uv.ShoppingListingContentListAttributes;
import qd2.ImageMediaItem;

/* compiled from: ClickstreamDestinationPresented.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u0011\u001a\u00020\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lob2/c;", "", "<init>", "()V", "Luv/g$c;", "fragment", "Lcd2/k;", "lodgingCard", "", "destinationIndex", "Laz0/d;", "b", "(Luv/g$c;Lcd2/k;I)Laz0/d;", "", "Luv/g$e;", "attributeList", "Laz0/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;I)Laz0/c;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ob2.c */
/* loaded from: classes19.dex */
public final class C57253c {

    /* renamed from: a */
    @NotNull
    public static final C57253c f227243a = new C57253c();

    /* renamed from: a */
    public final DestinationListItem m178505a(List<ShoppingListingContainer.ContentListAttribute> attributeList, int destinationIndex) {
        ShoppingListingContentListAttributes.OnDestinationListContentEventAttributes onDestinationListContentEventAttributes = attributeList.get(destinationIndex).getShoppingListingContentListAttributes().getOnDestinationListContentEventAttributes();
        String destinationGeoId = onDestinationListContentEventAttributes != null ? onDestinationListContentEventAttributes.getDestinationGeoId() : null;
        if (destinationGeoId == null) {
            destinationGeoId = "";
        }
        return new DestinationListItem(destinationGeoId, destinationIndex + 1);
    }

    @NotNull
    /* renamed from: b */
    public final DestinationPresented m178506b(@NotNull ShoppingListingContainer.ClickstreamAnalytics fragment, @NotNull LodgingCardData lodgingCard, int destinationIndex) {
        ClickStreamEventFragment clickStreamEventFragment;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(lodgingCard, "lodgingCard");
        ShoppingListingContainer.Presented presented = fragment.getPresented();
        Event event = new Event("Impression", (presented == null || (clickStreamEventFragment = presented.getClickStreamEventFragment()) == null) ? null : clickStreamEventFragment.getEventCategory(), "destination.presented", null, null, null, null, null, 248, null);
        UserInterface userInterface = new UserInterface(fragment.getAdditionalContext().getComponentName(), fragment.getAdditionalContext().getComponentId(), fragment.getAdditionalContext().getComponentPosition(), fragment.getAdditionalContext().getContentId(), fragment.getAdditionalContext().getComponentPlacement());
        ImageGallery imageGallery = new ImageGallery("DESTINATION_CARD", HotelDetailConstants.PDP_ANALYTICS_GALLERY_TYPE_SINGLE_VALUE, Integer.valueOf(lodgingCard.getMediaSection().getGallery().m193929e().size()));
        List<ImageMediaItem> listM193929e = lodgingCard.getMediaSection().getGallery().m193929e();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM193929e, 10));
        int i14 = 0;
        for (Object obj : listM193929e) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            ImageMediaItem imageMediaItem = (ImageMediaItem) obj;
            arrayList.add(new ImageListItem(i15, imageMediaItem.getId(), imageMediaItem.getUrl()));
            i14 = i15;
        }
        ImageListItem[] imageListItemArr = (ImageListItem[]) arrayList.toArray(new ImageListItem[0]);
        List<ShoppingListingContainer.EventContext> listM239735c = fragment.m239735c();
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM239735c, 10));
        for (ShoppingListingContainer.EventContext eventContext : listM239735c) {
            arrayList2.add(new AlgorithmListItem(eventContext.getShoppingListingContainerContextValue().getId(), eventContext.getShoppingListingContainerContextValue().getType()));
        }
        return new DestinationPresented(event, new Experience(ClickstreamConstants.SEARCH_RESULTS_PAGE), null, new AdditionalContext(userInterface, imageListItemArr, (AlgorithmListItem[]) arrayList2.toArray(new AlgorithmListItem[0]), imageGallery), new DestinationListItem[]{m178505a(fragment.m239734b(), destinationIndex)}, new SearchRequest(fragment.getSearchId()), new Module("Lodging"), 4, null);
    }
}
