package com.expedia.trips.provider;

import com.expedia.bookings.data.template.Template;
import com.expedia.bookings.data.template.TemplateComponent;
import com.expedia.cars.utils.CarsTestingTags;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsTemplateLoadingStateProvider.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B£\u0001\u0012!\u0010\u0002\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0003\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n\u00126\u0010\u000b\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\b0\f\u0012!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\b0\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0004\u0012\u0006\u0010\u0013\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J$\u0010\"\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0003HÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\b0\nHÆ\u0003J9\u0010$\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\b0\fHÆ\u0003J$\u0010%\u001a\u001d\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\b0\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0004HÆ\u0003J\t\u0010'\u001a\u00020\u0014HÆ\u0003J±\u0001\u0010(\u001a\u00020\u00002#\b\u0002\u0010\u0002\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u00032\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n28\b\u0002\u0010\u000b\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\b0\f2#\b\u0002\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\b0\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00042\b\b\u0002\u0010\u0013\u001a\u00020\u0014HÆ\u0001J\u0013\u0010)\u001a\u00020\u00142\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020,HÖ\u0001J\t\u0010-\u001a\u00020\u0004HÖ\u0001R,\u0010\u0002\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aRA\u0010\u000b\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\b0\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR,\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0011\u0010\u0012\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u0006."}, m122960d2 = {"Lcom/expedia/trips/provider/TripsTemplateLoadingStateProvider;", "", "loadingStart", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "blockId", "", "resetLoadingState", "Lkotlin/Function0;", "onLoadingComplete", "Lkotlin/Function2;", "Lcom/expedia/bookings/data/template/TemplateComponent;", CarsTestingTags.CHECKBOX_COMPONENT, "trackScreenStart", "Lcom/expedia/bookings/data/template/Template;", "template", "refreshKey", "refreshing", "", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Z)V", "getLoadingStart", "()Lkotlin/jvm/functions/Function1;", "getResetLoadingState", "()Lkotlin/jvm/functions/Function0;", "getOnLoadingComplete", "()Lkotlin/jvm/functions/Function2;", "getTrackScreenStart", "getRefreshKey", "()Ljava/lang/String;", "getRefreshing", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class TripsTemplateLoadingStateProvider {
    public static final int $stable = 0;

    @NotNull
    private final Function1<String, Unit> loadingStart;

    @NotNull
    private final Function2<String, TemplateComponent, Unit> onLoadingComplete;

    @NotNull
    private final String refreshKey;
    private final boolean refreshing;

    @NotNull
    private final Function0<Unit> resetLoadingState;

    @NotNull
    private final Function1<Template, Unit> trackScreenStart;

    /* JADX WARN: Multi-variable type inference failed */
    public TripsTemplateLoadingStateProvider(@NotNull Function1<? super String, Unit> loadingStart, @NotNull Function0<Unit> resetLoadingState, @NotNull Function2<? super String, ? super TemplateComponent, Unit> onLoadingComplete, @NotNull Function1<? super Template, Unit> trackScreenStart, @NotNull String refreshKey, boolean z14) {
        Intrinsics.checkNotNullParameter(loadingStart, "loadingStart");
        Intrinsics.checkNotNullParameter(resetLoadingState, "resetLoadingState");
        Intrinsics.checkNotNullParameter(onLoadingComplete, "onLoadingComplete");
        Intrinsics.checkNotNullParameter(trackScreenStart, "trackScreenStart");
        Intrinsics.checkNotNullParameter(refreshKey, "refreshKey");
        this.loadingStart = loadingStart;
        this.resetLoadingState = resetLoadingState;
        this.onLoadingComplete = onLoadingComplete;
        this.trackScreenStart = trackScreenStart;
        this.refreshKey = refreshKey;
        this.refreshing = z14;
    }

    public static /* synthetic */ TripsTemplateLoadingStateProvider copy$default(TripsTemplateLoadingStateProvider tripsTemplateLoadingStateProvider, Function1 function1, Function0 function0, Function2 function2, Function1 function12, String str, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            function1 = tripsTemplateLoadingStateProvider.loadingStart;
        }
        if ((i14 & 2) != 0) {
            function0 = tripsTemplateLoadingStateProvider.resetLoadingState;
        }
        if ((i14 & 4) != 0) {
            function2 = tripsTemplateLoadingStateProvider.onLoadingComplete;
        }
        if ((i14 & 8) != 0) {
            function12 = tripsTemplateLoadingStateProvider.trackScreenStart;
        }
        if ((i14 & 16) != 0) {
            str = tripsTemplateLoadingStateProvider.refreshKey;
        }
        if ((i14 & 32) != 0) {
            z14 = tripsTemplateLoadingStateProvider.refreshing;
        }
        String str2 = str;
        boolean z15 = z14;
        return tripsTemplateLoadingStateProvider.copy(function1, function0, function2, function12, str2, z15);
    }

    @NotNull
    public final Function1<String, Unit> component1() {
        return this.loadingStart;
    }

    @NotNull
    public final Function0<Unit> component2() {
        return this.resetLoadingState;
    }

    @NotNull
    public final Function2<String, TemplateComponent, Unit> component3() {
        return this.onLoadingComplete;
    }

    @NotNull
    public final Function1<Template, Unit> component4() {
        return this.trackScreenStart;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getRefreshKey() {
        return this.refreshKey;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getRefreshing() {
        return this.refreshing;
    }

    @NotNull
    public final TripsTemplateLoadingStateProvider copy(@NotNull Function1<? super String, Unit> loadingStart, @NotNull Function0<Unit> resetLoadingState, @NotNull Function2<? super String, ? super TemplateComponent, Unit> onLoadingComplete, @NotNull Function1<? super Template, Unit> trackScreenStart, @NotNull String refreshKey, boolean refreshing) {
        Intrinsics.checkNotNullParameter(loadingStart, "loadingStart");
        Intrinsics.checkNotNullParameter(resetLoadingState, "resetLoadingState");
        Intrinsics.checkNotNullParameter(onLoadingComplete, "onLoadingComplete");
        Intrinsics.checkNotNullParameter(trackScreenStart, "trackScreenStart");
        Intrinsics.checkNotNullParameter(refreshKey, "refreshKey");
        return new TripsTemplateLoadingStateProvider(loadingStart, resetLoadingState, onLoadingComplete, trackScreenStart, refreshKey, refreshing);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsTemplateLoadingStateProvider)) {
            return false;
        }
        TripsTemplateLoadingStateProvider tripsTemplateLoadingStateProvider = (TripsTemplateLoadingStateProvider) other;
        return Intrinsics.m123810e(this.loadingStart, tripsTemplateLoadingStateProvider.loadingStart) && Intrinsics.m123810e(this.resetLoadingState, tripsTemplateLoadingStateProvider.resetLoadingState) && Intrinsics.m123810e(this.onLoadingComplete, tripsTemplateLoadingStateProvider.onLoadingComplete) && Intrinsics.m123810e(this.trackScreenStart, tripsTemplateLoadingStateProvider.trackScreenStart) && Intrinsics.m123810e(this.refreshKey, tripsTemplateLoadingStateProvider.refreshKey) && this.refreshing == tripsTemplateLoadingStateProvider.refreshing;
    }

    @NotNull
    public final Function1<String, Unit> getLoadingStart() {
        return this.loadingStart;
    }

    @NotNull
    public final Function2<String, TemplateComponent, Unit> getOnLoadingComplete() {
        return this.onLoadingComplete;
    }

    @NotNull
    public final String getRefreshKey() {
        return this.refreshKey;
    }

    public final boolean getRefreshing() {
        return this.refreshing;
    }

    @NotNull
    public final Function0<Unit> getResetLoadingState() {
        return this.resetLoadingState;
    }

    @NotNull
    public final Function1<Template, Unit> getTrackScreenStart() {
        return this.trackScreenStart;
    }

    public int hashCode() {
        return (((((((((this.loadingStart.hashCode() * 31) + this.resetLoadingState.hashCode()) * 31) + this.onLoadingComplete.hashCode()) * 31) + this.trackScreenStart.hashCode()) * 31) + this.refreshKey.hashCode()) * 31) + Boolean.hashCode(this.refreshing);
    }

    @NotNull
    public String toString() {
        return "TripsTemplateLoadingStateProvider(loadingStart=" + this.loadingStart + ", resetLoadingState=" + this.resetLoadingState + ", onLoadingComplete=" + this.onLoadingComplete + ", trackScreenStart=" + this.trackScreenStart + ", refreshKey=" + this.refreshKey + ", refreshing=" + this.refreshing + ")";
    }
}
