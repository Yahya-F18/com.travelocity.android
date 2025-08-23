package com.expedia.bookings.launch.valueprop;

import com.expedia.bookings.androidcommon.uilistitem.ValuePropCarouselItem;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.storefront.common.Brand;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.BrandNameProvider;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ValuePropCarouselItemFactory.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\n\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/launch/valueprop/ValuePropCarouselItemFactoryImpl;", "Lcom/expedia/bookings/launch/valueprop/ValuePropCarouselItemFactory;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "brandNameProvider", "Lcom/expedia/bookings/utils/BrandNameProvider;", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/utils/BrandNameProvider;)V", "currentBrand", "Lcom/expedia/bookings/storefront/common/Brand;", "createValuePropCarouselItem", "Lcom/expedia/bookings/androidcommon/uilistitem/ValuePropCarouselItem;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ValuePropCarouselItemFactoryImpl implements ValuePropCarouselItemFactory {
    public static final int $stable = 8;
    private final Brand currentBrand;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    public ValuePropCarouselItemFactoryImpl(@NotNull TnLEvaluator tnLEvaluator, @NotNull BrandNameProvider brandNameProvider) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(brandNameProvider, "brandNameProvider");
        this.tnLEvaluator = tnLEvaluator;
        this.currentBrand = Brand.INSTANCE.getCurrentBrandFromName(brandNameProvider.getBrandConfigFlavor());
    }

    @Override // com.expedia.bookings.launch.valueprop.ValuePropCarouselItemFactory
    public ValuePropCarouselItem createValuePropCarouselItem() {
        boolean zK0 = CollectionsKt.m123339k0(C41063f.m123530q(Brand.VRBO, Brand.HOMEAWAYBRANDS), this.currentBrand);
        if (zK0 && TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.VALUE_PROP_CAROUSEL_COMPONENT_VRBO, false, 2, null) && TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.VALUE_PROP_CAROUSEL_FEATURE_FLAG, false, 2, null)) {
            return new ValuePropCarouselItem(null, 1, null);
        }
        if (zK0 || !TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.VALUE_PROP_CAROUSEL_FEATURE_FLAG, false, 2, null)) {
            return null;
        }
        return new ValuePropCarouselItem(null, 1, null);
    }
}
