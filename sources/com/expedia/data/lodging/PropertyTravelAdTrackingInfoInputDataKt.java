package com.expedia.data.lodging;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.PropertyTravelAdTrackingInfoInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: PropertyTravelAdTrackingInfoInputData.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0000*\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lmd0/m33;", "Lcom/expedia/data/lodging/PropertyTravelAdTrackingInfoInputData;", "toPropertyTravelAdTrackingInfoInputData", "(Lmd0/m33;)Lcom/expedia/data/lodging/PropertyTravelAdTrackingInfoInputData;", "toPropertyTravelAdTrackingInfoInput", "(Lcom/expedia/data/lodging/PropertyTravelAdTrackingInfoInputData;)Lmd0/m33;", "shopping-store_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class PropertyTravelAdTrackingInfoInputDataKt {
    @NotNull
    public static final PropertyTravelAdTrackingInfoInput toPropertyTravelAdTrackingInfoInput(@NotNull PropertyTravelAdTrackingInfoInputData propertyTravelAdTrackingInfoInputData) {
        Intrinsics.checkNotNullParameter(propertyTravelAdTrackingInfoInputData, "<this>");
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return new PropertyTravelAdTrackingInfoInput(companion.m146518b(propertyTravelAdTrackingInfoInputData.getBeaconIssued()), companion.m146518b(propertyTravelAdTrackingInfoInputData.getCandidateHmGuid()), companion.m146518b(propertyTravelAdTrackingInfoInputData.getPosition()), companion.m146518b(propertyTravelAdTrackingInfoInputData.getRank()), companion.m146518b(propertyTravelAdTrackingInfoInputData.getSlots()), companion.m146518b(propertyTravelAdTrackingInfoInputData.getTestVersionOverride()), propertyTravelAdTrackingInfoInputData.getTrackingData());
    }

    @NotNull
    public static final PropertyTravelAdTrackingInfoInputData toPropertyTravelAdTrackingInfoInputData(@NotNull PropertyTravelAdTrackingInfoInput propertyTravelAdTrackingInfoInput) {
        Intrinsics.checkNotNullParameter(propertyTravelAdTrackingInfoInput, "<this>");
        return new PropertyTravelAdTrackingInfoInputData(propertyTravelAdTrackingInfoInput.m153646a().m146515a(), propertyTravelAdTrackingInfoInput.m153647b().m146515a(), propertyTravelAdTrackingInfoInput.m153648c().m146515a(), propertyTravelAdTrackingInfoInput.m153649d().m146515a(), propertyTravelAdTrackingInfoInput.m153650e().m146515a(), propertyTravelAdTrackingInfoInput.m153651f().m146515a(), propertyTravelAdTrackingInfoInput.getTrackingData());
    }
}
