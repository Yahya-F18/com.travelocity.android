package com.expedia.cars.components;

import android.content.Context;
import com.expedia.cars.common.CarsInteraction;
import com.expedia.cars.common.ViewEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SaveOnCarsEvents.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/cars/components/SaveOnCarsEvents;", "Lcom/expedia/cars/common/ViewEvent;", "<init>", "()V", "UpdateLoadingState", "NavigateToTripAction", "Lcom/expedia/cars/components/SaveOnCarsEvents$NavigateToTripAction;", "Lcom/expedia/cars/components/SaveOnCarsEvents$UpdateLoadingState;", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class SaveOnCarsEvents implements ViewEvent {
    public static final int $stable = 0;

    /* compiled from: SaveOnCarsEvents.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\r\u0010\u000e\u001a\u00060\u0005j\u0002`\u0006HÆ\u0003J!\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\f\b\u0002\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/cars/components/SaveOnCarsEvents$NavigateToTripAction;", "Lcom/expedia/cars/components/SaveOnCarsEvents;", "context", "Landroid/content/Context;", "saveTripItemResponse", "Lcom/expedia/cars/common/CarsInteraction$SaveTripItemResponse;", "Lcom/expedia/cars/components/SaveTripItemResponse;", "<init>", "(Landroid/content/Context;Lcom/expedia/cars/common/CarsInteraction$SaveTripItemResponse;)V", "getContext", "()Landroid/content/Context;", "getSaveTripItemResponse", "()Lcom/expedia/cars/common/CarsInteraction$SaveTripItemResponse;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class NavigateToTripAction extends SaveOnCarsEvents {
        public static final int $stable = 8;

        @NotNull
        private final Context context;

        @NotNull
        private final CarsInteraction.SaveTripItemResponse saveTripItemResponse;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NavigateToTripAction(@NotNull Context context, @NotNull CarsInteraction.SaveTripItemResponse saveTripItemResponse) {
            super(null);
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(saveTripItemResponse, "saveTripItemResponse");
            this.context = context;
            this.saveTripItemResponse = saveTripItemResponse;
        }

        public static /* synthetic */ NavigateToTripAction copy$default(NavigateToTripAction navigateToTripAction, Context context, CarsInteraction.SaveTripItemResponse saveTripItemResponse, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                context = navigateToTripAction.context;
            }
            if ((i14 & 2) != 0) {
                saveTripItemResponse = navigateToTripAction.saveTripItemResponse;
            }
            return navigateToTripAction.copy(context, saveTripItemResponse);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final Context getContext() {
            return this.context;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final CarsInteraction.SaveTripItemResponse getSaveTripItemResponse() {
            return this.saveTripItemResponse;
        }

        @NotNull
        public final NavigateToTripAction copy(@NotNull Context context, @NotNull CarsInteraction.SaveTripItemResponse saveTripItemResponse) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(saveTripItemResponse, "saveTripItemResponse");
            return new NavigateToTripAction(context, saveTripItemResponse);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NavigateToTripAction)) {
                return false;
            }
            NavigateToTripAction navigateToTripAction = (NavigateToTripAction) other;
            return Intrinsics.m123810e(this.context, navigateToTripAction.context) && Intrinsics.m123810e(this.saveTripItemResponse, navigateToTripAction.saveTripItemResponse);
        }

        @NotNull
        public final Context getContext() {
            return this.context;
        }

        @NotNull
        public final CarsInteraction.SaveTripItemResponse getSaveTripItemResponse() {
            return this.saveTripItemResponse;
        }

        public int hashCode() {
            return (this.context.hashCode() * 31) + this.saveTripItemResponse.hashCode();
        }

        @NotNull
        public String toString() {
            return "NavigateToTripAction(context=" + this.context + ", saveTripItemResponse=" + this.saveTripItemResponse + ")";
        }
    }

    /* compiled from: SaveOnCarsEvents.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/cars/components/SaveOnCarsEvents$UpdateLoadingState;", "Lcom/expedia/cars/components/SaveOnCarsEvents;", "isLoading", "", "<init>", "(Z)V", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class UpdateLoadingState extends SaveOnCarsEvents {
        public static final int $stable = 0;
        private final boolean isLoading;

        public UpdateLoadingState(boolean z14) {
            super(null);
            this.isLoading = z14;
        }

        public static /* synthetic */ UpdateLoadingState copy$default(UpdateLoadingState updateLoadingState, boolean z14, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                z14 = updateLoadingState.isLoading;
            }
            return updateLoadingState.copy(z14);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getIsLoading() {
            return this.isLoading;
        }

        @NotNull
        public final UpdateLoadingState copy(boolean isLoading) {
            return new UpdateLoadingState(isLoading);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UpdateLoadingState) && this.isLoading == ((UpdateLoadingState) other).isLoading;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isLoading);
        }

        public final boolean isLoading() {
            return this.isLoading;
        }

        @NotNull
        public String toString() {
            return "UpdateLoadingState(isLoading=" + this.isLoading + ")";
        }
    }

    public /* synthetic */ SaveOnCarsEvents(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private SaveOnCarsEvents() {
    }
}
