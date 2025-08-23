package com.expedia.productdetails.presentation.toolbar;

import androidx.view.AbstractC4086d1;
import com.expedia.bookings.androidcommon.server.ServerConstants;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.utils.Constants;
import com.expedia.productdetails.data.UniversalDetailsInputState;
import com.salesforce.marketingcloud.config.C20116a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import ma.AbstractC46506w0;
import md0.UserSelectedFiltersInput;
import org.jetbrains.annotations.NotNull;
import pq2.C60876a;

/* compiled from: SocialShareToolbarActionViewModel.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJO\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000e2\u0006\u0010\n\u001a\u00020\t2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\u001a\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000e\u0018\u00010\u000b¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/productdetails/presentation/toolbar/SocialShareToolbarActionViewModel;", "Landroidx/lifecycle/d1;", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "endpointProvider", "<init>", "(Lcom/expedia/bookings/server/EndpointProviderInterface;)V", "", "shouldAddExpediaProperty", "()Z", "Lcom/expedia/productdetails/data/UniversalDetailsInputState;", "detailsParamState", "", "", "adultRoomsMap", "", "childrenRoomsMap", "Lmd0/uz4;", "getFilters", "(Lcom/expedia/productdetails/data/UniversalDetailsInputState;Ljava/util/Map;Ljava/util/Map;)Ljava/util/List;", "", C20116a.f68531i, "Ljava/lang/String;", "product-details_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class SocialShareToolbarActionViewModel extends AbstractC4086d1 {
    public static final int $stable = 0;

    @NotNull
    private final String endpoint;

    public SocialShareToolbarActionViewModel(@NotNull EndpointProviderInterface endpointProvider) {
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        this.endpoint = endpointProvider.getE3EndpointUrl();
    }

    private final boolean shouldAddExpediaProperty() {
        List<String> listM123530q = C41063f.m123530q("expedia", ServerConstants.HCOM_URL_REGEX, "vrbo", Constants.BOOKABACH_FLAVOR, Constants.ABRITEL_FLAVOR, Constants.FEWO_FLAVOR, Constants.STAYZ_FLAVOR);
        if ((listM123530q instanceof Collection) && listM123530q.isEmpty()) {
            return false;
        }
        for (String str : listM123530q) {
            if (new Regex(str).m130249b(this.endpoint)) {
                return true;
            }
        }
        return false;
    }

    public final List<UserSelectedFiltersInput> getFilters(@NotNull UniversalDetailsInputState detailsParamState, Map<Integer, Integer> adultRoomsMap, Map<Integer, ? extends List<Integer>> childrenRoomsMap) {
        Intrinsics.checkNotNullParameter(detailsParamState, "detailsParamState");
        ArrayList arrayList = new ArrayList();
        AbstractC46506w0.Companion bVar = AbstractC46506w0.INSTANCE;
        arrayList.addAll(C41063f.m123530q(new UserSelectedFiltersInput(bVar.m146518b("startDate"), bVar.m146518b(String.valueOf(detailsParamState.getSearchParams().getStartDate()))), new UserSelectedFiltersInput(bVar.m146518b("endDate"), bVar.m146518b(String.valueOf(detailsParamState.getSearchParams().getEndDate())))));
        if (shouldAddExpediaProperty()) {
            arrayList.add(new UserSelectedFiltersInput(bVar.m146518b("expediaPropertyId"), bVar.m146518b(detailsParamState.getDetailParams().getId())));
        }
        C60876a.m190251c(arrayList, adultRoomsMap, childrenRoomsMap);
        return arrayList;
    }
}
