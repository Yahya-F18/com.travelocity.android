package ob2;

import com.expedia.analytics.clickstream.ClickstreamConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.List;
import ke.ClickStreamEventFragment;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p654uv.ShoppingListingContainer;
import p654uv.ShoppingListingContentListAttributes;
import zy0.AdditionalContext;
import zy0.AlgorithmListItem;
import zy0.DestinationListItem;
import zy0.DestinationListSelected;
import zy0.Event;
import zy0.Experience;
import zy0.Module;
import zy0.SearchRequest;
import zy0.UserInterface;

/* compiled from: ClickstreamDestinationListSelected.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lob2/b;", "", "<init>", "()V", "Luv/g$c;", "fragment", "Lzy0/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Luv/g$c;)Lzy0/d;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ob2.b */
/* loaded from: classes19.dex */
public final class C57252b {

    /* renamed from: a */
    @NotNull
    public static final C57252b f227242a = new C57252b();

    @NotNull
    /* renamed from: a */
    public final DestinationListSelected m178504a(@NotNull ShoppingListingContainer.ClickstreamAnalytics fragment) {
        ClickStreamEventFragment clickStreamEventFragment;
        ClickStreamEventFragment clickStreamEventFragment2;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        ShoppingListingContainer.Selected selected = fragment.getSelected();
        String eventName = (selected == null || (clickStreamEventFragment2 = selected.getClickStreamEventFragment()) == null) ? null : clickStreamEventFragment2.getEventName();
        String str = eventName == null ? "" : eventName;
        ShoppingListingContainer.Selected selected2 = fragment.getSelected();
        Event event = new Event("Interaction", (selected2 == null || (clickStreamEventFragment = selected2.getClickStreamEventFragment()) == null) ? null : clickStreamEventFragment.getEventCategory(), str, null, null, null, null, null, 248, null);
        UserInterface userInterface = new UserInterface(fragment.getAdditionalContext().getComponentName(), fragment.getAdditionalContext().getComponentId(), fragment.getAdditionalContext().getComponentPosition(), fragment.getAdditionalContext().getContentId(), fragment.getAdditionalContext().getComponentPlacement());
        List<ShoppingListingContainer.EventContext> listM239735c = fragment.m239735c();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM239735c, 10));
        for (ShoppingListingContainer.EventContext eventContext : listM239735c) {
            arrayList.add(new AlgorithmListItem(eventContext.getShoppingListingContainerContextValue().getId(), eventContext.getShoppingListingContainerContextValue().getType()));
        }
        int i14 = 0;
        AdditionalContext additionalContext = new AdditionalContext(userInterface, (AlgorithmListItem[]) arrayList.toArray(new AlgorithmListItem[0]));
        int size = fragment.m239734b().size();
        DestinationListItem[] destinationListItemArr = new DestinationListItem[size];
        while (i14 < size) {
            int i15 = i14 + 1;
            ShoppingListingContentListAttributes.OnDestinationListContentEventAttributes onDestinationListContentEventAttributes = fragment.m239734b().get(i14).getShoppingListingContentListAttributes().getOnDestinationListContentEventAttributes();
            String destinationGeoId = onDestinationListContentEventAttributes != null ? onDestinationListContentEventAttributes.getDestinationGeoId() : null;
            if (destinationGeoId == null) {
                destinationGeoId = "";
            }
            destinationListItemArr[i14] = new DestinationListItem(destinationGeoId, Integer.valueOf(i15));
            i14 = i15;
        }
        return new DestinationListSelected(event, new Experience(ClickstreamConstants.SEARCH_RESULTS_PAGE), null, additionalContext, destinationListItemArr, new SearchRequest(fragment.getSearchId()), new Module("Lodging"), 4, null);
    }
}
