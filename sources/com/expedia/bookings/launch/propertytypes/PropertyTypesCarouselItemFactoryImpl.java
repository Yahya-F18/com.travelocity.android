package com.expedia.bookings.launch.propertytypes;

import com.expedia.bookings.androidcommon.uilistitem.PropertyTypesCarouselItem;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.launch.template.TemplateOrderingUseCase;
import com.expedia.bookings.tnl.TnLEvaluator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PropertyTypesCarouselItemFactory.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/launch/propertytypes/PropertyTypesCarouselItemFactoryImpl;", "Lcom/expedia/bookings/launch/propertytypes/PropertyTypesCarouselItemFactory;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "createPropertyTypesCarouselItem", "Lcom/expedia/bookings/androidcommon/uilistitem/PropertyTypesCarouselItem;", "templateComponentId", "", TemplateOrderingUseCase.CONFIG_PAYLOAD_ID, "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class PropertyTypesCarouselItemFactoryImpl implements PropertyTypesCarouselItemFactory {
    public static final int $stable = 8;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    public PropertyTypesCarouselItemFactoryImpl(@NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.tnLEvaluator = tnLEvaluator;
    }

    @Override // com.expedia.bookings.launch.propertytypes.PropertyTypesCarouselItemFactory
    public PropertyTypesCarouselItem createPropertyTypesCarouselItem(String templateComponentId, String payloadId) {
        if (TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.PROPERTY_TYPES_CAROUSEL_FEATURE_FLAG, false, 2, null)) {
            return new PropertyTypesCarouselItem(null, templateComponentId, payloadId, false, 9, null);
        }
        return null;
    }
}
