package com.expedia.productdetails.keyComponents;

import com.expedia.bookings.androidcommon.data.lodging.PdpNTTIComponentListTypes;
import com.expedia.bookings.androidcommon.performance.ScreenIdentifier;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.cars.utils.CarConstants;
import com.expedia.keyComponents.KeyComponentsProvider;
import com.expedia.keyComponents.ScreenData;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductDetailsKeyComponentsProvider.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\"\b\u0007\u0012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\t\u0012\u00070\u0005¢\u0006\u0002\b\u00060\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\rH\u0016J\u000e\u0010\u000e\u001a\u0004\u0018\u00010\u000f*\u00020\u0004H\u0002J\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011*\u00020\u00042\u0006\u0010\f\u001a\u00020\rH\u0002R\u001f\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\t\u0012\u00070\u0005¢\u0006\u0002\b\u00060\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/productdetails/keyComponents/ProductDetailsKeyComponentsProvider;", "Lcom/expedia/keyComponents/KeyComponentsProvider;", "lobProductDetailsKeyComponentsMap", "", "Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", "Lcom/expedia/productdetails/keyComponents/ProductDetailLoBKeyComponents;", "Lkotlin/jvm/JvmSuppressWildcards;", "<init>", "(Ljava/util/Map;)V", "provideKeyComponents", "Lcom/expedia/keyComponents/ScreenData;", CarConstants.KEY_LINE_OF_BUSINESS, "nttiComponentListTypes", "Lcom/expedia/bookings/androidcommon/data/lodging/PdpNTTIComponentListTypes;", "provideScreenId", "Lcom/expedia/bookings/androidcommon/performance/ScreenIdentifier;", "provideKeyComponentIds", "", "", "Companion", "product-details_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ProductDetailsKeyComponentsProvider implements KeyComponentsProvider {

    @NotNull
    public static final String NAME = "ProductDetailsKeyComponentsProvider";

    @NotNull
    private final Map<LineOfBusiness, ProductDetailLoBKeyComponents> lobProductDetailsKeyComponentsMap;
    public static final int $stable = 8;

    public ProductDetailsKeyComponentsProvider(@NotNull Map<LineOfBusiness, ProductDetailLoBKeyComponents> lobProductDetailsKeyComponentsMap) {
        Intrinsics.checkNotNullParameter(lobProductDetailsKeyComponentsMap, "lobProductDetailsKeyComponentsMap");
        this.lobProductDetailsKeyComponentsMap = lobProductDetailsKeyComponentsMap;
    }

    private final List<String> provideKeyComponentIds(LineOfBusiness lineOfBusiness, PdpNTTIComponentListTypes pdpNTTIComponentListTypes) {
        List<String> componentsIds;
        ProductDetailLoBKeyComponents productDetailLoBKeyComponents = this.lobProductDetailsKeyComponentsMap.get(lineOfBusiness);
        return (productDetailLoBKeyComponents == null || (componentsIds = productDetailLoBKeyComponents.getComponentsIds(pdpNTTIComponentListTypes)) == null) ? C41063f.m123527n() : componentsIds;
    }

    private final ScreenIdentifier provideScreenId(LineOfBusiness lineOfBusiness) {
        ProductDetailLoBKeyComponents productDetailLoBKeyComponents = this.lobProductDetailsKeyComponentsMap.get(lineOfBusiness);
        if (productDetailLoBKeyComponents != null) {
            return productDetailLoBKeyComponents.getScreenId();
        }
        return null;
    }

    @Override // com.expedia.keyComponents.KeyComponentsProvider
    public ScreenData provideKeyComponents(@NotNull LineOfBusiness lineOfBusiness, @NotNull PdpNTTIComponentListTypes nttiComponentListTypes) {
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(nttiComponentListTypes, "nttiComponentListTypes");
        ScreenIdentifier screenIdentifierProvideScreenId = provideScreenId(lineOfBusiness);
        if (screenIdentifierProvideScreenId == null) {
            return null;
        }
        return new ScreenData(screenIdentifierProvideScreenId, provideKeyComponentIds(lineOfBusiness, nttiComponentListTypes));
    }
}
