package com.expedia.cars.common;

import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarsPageIdentityProvider.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0005H&¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/cars/common/CarsPageIdentityProvider;", "", "getResultsPageIdentity", "Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", GraphQLAction.JSON_PROPERTY_EXTENSIONS, "", "", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface CarsPageIdentityProvider {
    @NotNull
    UISPrimeData.PageIdentity getResultsPageIdentity(Map<String, ? extends Object> extensions);
}
