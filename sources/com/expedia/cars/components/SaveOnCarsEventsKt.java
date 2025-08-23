package com.expedia.cars.components;

import android.content.Context;
import com.expedia.cars.common.CarsInteraction;
import com.expedia.cars.components.SaveOnCarsEvents;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SaveOnCarsEvents.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\u001a<\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u001c\u0010\u0003\u001a\u0018\u0012\u0004\u0012\u00020\u0005\u0012\b\u0012\u00060\u0006j\u0002`\u0007\u0012\u0004\u0012\u00020\u00010\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t¨\u0006\u000b"}, m122960d2 = {"handleAction", "", "Lcom/expedia/cars/components/SaveOnCarsEvents;", "navigateToTripOverview", "Lkotlin/Function2;", "Landroid/content/Context;", "Lcom/expedia/cars/common/CarsInteraction$SaveTripItemResponse;", "Lcom/expedia/cars/components/SaveTripItemResponse;", "updateLoadingState", "Lkotlin/Function1;", "", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class SaveOnCarsEventsKt {
    public static final void handleAction(@NotNull SaveOnCarsEvents saveOnCarsEvents, @NotNull Function2<? super Context, ? super CarsInteraction.SaveTripItemResponse, Unit> navigateToTripOverview, @NotNull Function1<? super Boolean, Unit> updateLoadingState) {
        Intrinsics.checkNotNullParameter(saveOnCarsEvents, "<this>");
        Intrinsics.checkNotNullParameter(navigateToTripOverview, "navigateToTripOverview");
        Intrinsics.checkNotNullParameter(updateLoadingState, "updateLoadingState");
        if (saveOnCarsEvents instanceof SaveOnCarsEvents.UpdateLoadingState) {
            updateLoadingState.invoke(Boolean.valueOf(((SaveOnCarsEvents.UpdateLoadingState) saveOnCarsEvents).isLoading()));
        } else {
            if (!(saveOnCarsEvents instanceof SaveOnCarsEvents.NavigateToTripAction)) {
                throw new NoWhenBranchMatchedException();
            }
            SaveOnCarsEvents.NavigateToTripAction navigateToTripAction = (SaveOnCarsEvents.NavigateToTripAction) saveOnCarsEvents;
            navigateToTripOverview.invoke(navigateToTripAction.getContext(), navigateToTripAction.getSaveTripItemResponse());
        }
    }
}
