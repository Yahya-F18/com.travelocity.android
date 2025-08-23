package com.expedia.cars.common;

import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.cars.utils.AnalyticsExtensionsKt;
import com.expedia.cars.utils.CarConstants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarsPageIdentityProviderImpl.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0007H\u0016J\b\u0010\n\u001a\u00020\u0005H\u0002¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/cars/common/CarsPageIdentityProviderImpl;", "Lcom/expedia/cars/common/CarsPageIdentityProvider;", "<init>", "()V", "getResultsPageIdentity", "Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", GraphQLAction.JSON_PROPERTY_EXTENSIONS, "", "", "", "defaultCarsResultPageIdentity", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public class CarsPageIdentityProviderImpl implements CarsPageIdentityProvider {
    public static final int $stable = 0;

    private final UISPrimeData.PageIdentity defaultCarsResultPageIdentity() {
        return new UISPrimeData.PageIdentity(20, "C", "App.Car-Search.native");
    }

    @Override // com.expedia.cars.common.CarsPageIdentityProvider
    @NotNull
    public UISPrimeData.PageIdentity getResultsPageIdentity(Map<String, ? extends Object> extensions) {
        UISPrimeData.PageIdentity pageIdentity;
        Object orDefault;
        Object orDefault2;
        Map map = null;
        Map map2 = (extensions == null || (orDefault2 = extensions.getOrDefault("context", null)) == null || !(orDefault2 instanceof Map)) ? null : (Map) orDefault2;
        if (map2 != null && (orDefault = map2.getOrDefault(CarConstants.KEY_PAGE_IDENTITY, null)) != null && (orDefault instanceof Map)) {
            map = (Map) orDefault;
        }
        return (map == null || (pageIdentity = AnalyticsExtensionsKt.toPageIdentity(map)) == null) ? defaultCarsResultPageIdentity() : pageIdentity;
    }
}
