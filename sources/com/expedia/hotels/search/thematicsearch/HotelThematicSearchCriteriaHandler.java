package com.expedia.hotels.search.thematicsearch;

import com.expedia.bookings.utils.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.SelectedValueInput;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelThematicSearchCriteriaHandler.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005*\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000b\u001a\u0004\u0018\u00010\u0006*\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u000f\u001a\u00020\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J(\u0010\u0013\u001a\u00020\u0012*\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0082\u0004¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0016\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/hotels/search/thematicsearch/HotelThematicSearchCriteriaHandler;", "Lcom/expedia/hotels/search/thematicsearch/IHotelThematicSearchCriteriaHandler;", "<init>", "()V", "Lmd0/ge3;", "", "Lmd0/t93;", "getSelections", "(Lmd0/ge3;)Ljava/util/List;", "filterNeighbourhoodInputs", "(Ljava/util/List;)Ljava/util/List;", "findThematicSearchFilterInput", "(Ljava/util/List;)Lmd0/t93;", "newSelections", "newSearchCriteria", "getFilteredSearchCriteria", "(Ljava/util/List;Lmd0/ge3;)Lmd0/ge3;", "other", "", "notEqualsIgnoreOrder", "(Ljava/util/List;Ljava/util/List;)Z", "oldSearchCriteria", "removeThematicSearchCriteriaWhenNeighborhoodIsChanged", "(Lmd0/ge3;Lmd0/ge3;)Lmd0/ge3;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class HotelThematicSearchCriteriaHandler implements IHotelThematicSearchCriteriaHandler {
    public static final int $stable = 0;

    private final List<SelectedValueInput> filterNeighbourhoodInputs(List<SelectedValueInput> list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            SelectedValueInput selectedValueInput = (SelectedValueInput) obj;
            if (Intrinsics.m123810e(selectedValueInput.getId(), "regionId") || Intrinsics.m123810e(selectedValueInput.getId(), Constants.HOTEL_FILTER_MULTI_NEIGHBORHOOD)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    private final SelectedValueInput findThematicSearchFilterInput(List<SelectedValueInput> list) {
        Object next;
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.m123810e(((SelectedValueInput) next).getId(), Constants.HOTEL_FILTER_THEMATIC_SEARCH)) {
                break;
            }
        }
        return (SelectedValueInput) next;
    }

    private final ShoppingSearchCriteriaInput getFilteredSearchCriteria(List<SelectedValueInput> newSelections, ShoppingSearchCriteriaInput newSearchCriteria) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : newSelections) {
            if (!Intrinsics.m123810e(((SelectedValueInput) obj).getId(), Constants.HOTEL_FILTER_THEMATIC_SEARCH)) {
                arrayList.add(obj);
            }
        }
        return ShoppingSearchCriteriaInput.m150476b(newSearchCriteria, null, null, null, null, AbstractC46506w0.INSTANCE.m146518b(arrayList), 15, null);
    }

    private final List<SelectedValueInput> getSelections(ShoppingSearchCriteriaInput shoppingSearchCriteriaInput) {
        return shoppingSearchCriteriaInput.m150482g().m146515a();
    }

    private final boolean notEqualsIgnoreOrder(List<SelectedValueInput> list, List<SelectedValueInput> list2) {
        return (list.size() == list2.size() && Intrinsics.m123810e(CollectionsKt.m123362v1(list), CollectionsKt.m123362v1(list2))) ? false : true;
    }

    @Override // com.expedia.hotels.search.thematicsearch.IHotelThematicSearchCriteriaHandler
    @NotNull
    public ShoppingSearchCriteriaInput removeThematicSearchCriteriaWhenNeighborhoodIsChanged(ShoppingSearchCriteriaInput oldSearchCriteria, @NotNull ShoppingSearchCriteriaInput newSearchCriteria) {
        List<SelectedValueInput> selections;
        Intrinsics.checkNotNullParameter(newSearchCriteria, "newSearchCriteria");
        List<SelectedValueInput> selections2 = getSelections(newSearchCriteria);
        if (selections2 != null && findThematicSearchFilterInput(selections2) != null) {
            List<SelectedValueInput> listFilterNeighbourhoodInputs = filterNeighbourhoodInputs(selections2);
            List<SelectedValueInput> listFilterNeighbourhoodInputs2 = (oldSearchCriteria == null || (selections = getSelections(oldSearchCriteria)) == null) ? null : filterNeighbourhoodInputs(selections);
            if (listFilterNeighbourhoodInputs2 == null) {
                listFilterNeighbourhoodInputs2 = C41063f.m123527n();
            }
            if (notEqualsIgnoreOrder(listFilterNeighbourhoodInputs2, listFilterNeighbourhoodInputs)) {
                return getFilteredSearchCriteria(selections2, newSearchCriteria);
            }
        }
        return newSearchCriteria;
    }
}
