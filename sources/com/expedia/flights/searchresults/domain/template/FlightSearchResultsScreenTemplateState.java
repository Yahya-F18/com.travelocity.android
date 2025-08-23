package com.expedia.flights.searchresults.domain.template;

import com.expedia.bookings.data.template.TemplateComponent;
import com.expedia.bookings.data.template.TemplateComponentMetadata;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightSearchResultsScreenTemplateState.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J9\u0010\u0010\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\n¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/flights/searchresults/domain/template/FlightSearchResultsScreenTemplateState;", "", "toolbarComponents", "", "Lcom/expedia/bookings/data/template/TemplateComponent;", "listingComponents", "overlayComponents", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getToolbarComponents", "()Ljava/util/List;", "getListingComponents", "getOverlayComponents", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class FlightSearchResultsScreenTemplateState {
    public static final int $stable = 8;

    @NotNull
    private final List<TemplateComponent> listingComponents;

    @NotNull
    private final List<TemplateComponent> overlayComponents;

    @NotNull
    private final List<TemplateComponent> toolbarComponents;

    public FlightSearchResultsScreenTemplateState() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FlightSearchResultsScreenTemplateState copy$default(FlightSearchResultsScreenTemplateState flightSearchResultsScreenTemplateState, List list, List list2, List list3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = flightSearchResultsScreenTemplateState.toolbarComponents;
        }
        if ((i14 & 2) != 0) {
            list2 = flightSearchResultsScreenTemplateState.listingComponents;
        }
        if ((i14 & 4) != 0) {
            list3 = flightSearchResultsScreenTemplateState.overlayComponents;
        }
        return flightSearchResultsScreenTemplateState.copy(list, list2, list3);
    }

    @NotNull
    public final List<TemplateComponent> component1() {
        return this.toolbarComponents;
    }

    @NotNull
    public final List<TemplateComponent> component2() {
        return this.listingComponents;
    }

    @NotNull
    public final List<TemplateComponent> component3() {
        return this.overlayComponents;
    }

    @NotNull
    public final FlightSearchResultsScreenTemplateState copy(@NotNull List<TemplateComponent> toolbarComponents, @NotNull List<TemplateComponent> listingComponents, @NotNull List<TemplateComponent> overlayComponents) {
        Intrinsics.checkNotNullParameter(toolbarComponents, "toolbarComponents");
        Intrinsics.checkNotNullParameter(listingComponents, "listingComponents");
        Intrinsics.checkNotNullParameter(overlayComponents, "overlayComponents");
        return new FlightSearchResultsScreenTemplateState(toolbarComponents, listingComponents, overlayComponents);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightSearchResultsScreenTemplateState)) {
            return false;
        }
        FlightSearchResultsScreenTemplateState flightSearchResultsScreenTemplateState = (FlightSearchResultsScreenTemplateState) other;
        return Intrinsics.m123810e(this.toolbarComponents, flightSearchResultsScreenTemplateState.toolbarComponents) && Intrinsics.m123810e(this.listingComponents, flightSearchResultsScreenTemplateState.listingComponents) && Intrinsics.m123810e(this.overlayComponents, flightSearchResultsScreenTemplateState.overlayComponents);
    }

    @NotNull
    public final List<TemplateComponent> getListingComponents() {
        return this.listingComponents;
    }

    @NotNull
    public final List<TemplateComponent> getOverlayComponents() {
        return this.overlayComponents;
    }

    @NotNull
    public final List<TemplateComponent> getToolbarComponents() {
        return this.toolbarComponents;
    }

    public int hashCode() {
        return (((this.toolbarComponents.hashCode() * 31) + this.listingComponents.hashCode()) * 31) + this.overlayComponents.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightSearchResultsScreenTemplateState(toolbarComponents=" + this.toolbarComponents + ", listingComponents=" + this.listingComponents + ", overlayComponents=" + this.overlayComponents + ")";
    }

    public FlightSearchResultsScreenTemplateState(@NotNull List<TemplateComponent> toolbarComponents, @NotNull List<TemplateComponent> listingComponents, @NotNull List<TemplateComponent> overlayComponents) {
        Intrinsics.checkNotNullParameter(toolbarComponents, "toolbarComponents");
        Intrinsics.checkNotNullParameter(listingComponents, "listingComponents");
        Intrinsics.checkNotNullParameter(overlayComponents, "overlayComponents");
        this.toolbarComponents = toolbarComponents;
        this.listingComponents = listingComponents;
        this.overlayComponents = overlayComponents;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ FlightSearchResultsScreenTemplateState(List list, List list2, List list3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        List listM123518e;
        if ((i14 & 1) != 0) {
            String str = "SEARCH_PLAYBACK_SECTION";
            TemplateComponentMetadata templateComponentMetadata = null;
            Object[] objArr = 0 == true ? 1 : 0;
            list = C41062e.m123518e(new TemplateComponent(str, templateComponentMetadata, C41062e.m123518e(new TemplateComponent("SEARCH_PLAYBACK", (TemplateComponentMetadata) null, (List) null, (Map) null, 14, (DefaultConstructorMarker) null)), (Map) objArr, 10, (DefaultConstructorMarker) null));
        }
        if ((i14 & 2) != 0) {
            String str2 = "FLEX_GRID_SECTION";
            TemplateComponentMetadata templateComponentMetadata2 = null;
            Object[] objArr2 = 0 == true ? 1 : 0;
            TemplateComponent templateComponent = new TemplateComponent(str2, templateComponentMetadata2, C41062e.m123518e(new TemplateComponent("FLEX_GRID", (TemplateComponentMetadata) null, (List) null, (Map) null, 14, (DefaultConstructorMarker) null)), (Map) objArr2, 10, (DefaultConstructorMarker) null);
            Object[] objArr3 = 0 == true ? 1 : 0;
            TemplateComponent templateComponent2 = new TemplateComponent("ONE_KEY_BANNER", (TemplateComponentMetadata) objArr3, (List) null, (Map) (0 == true ? 1 : 0), 14, (DefaultConstructorMarker) null);
            Object[] objArr4 = 0 == true ? 1 : 0;
            Object[] objArr5 = 0 == true ? 1 : 0;
            Object[] objArr6 = 0 == true ? 1 : 0;
            Object[] objArr7 = 0 == true ? 1 : 0;
            String str3 = "RESULT_CONTAINER";
            TemplateComponentMetadata templateComponentMetadata3 = null;
            Map map = null;
            list2 = C41063f.m123530q(templateComponent, new TemplateComponent(str3, templateComponentMetadata3, C41063f.m123530q(templateComponent2, new TemplateComponent("PRICE_INSIGHTS", (TemplateComponentMetadata) objArr5, (List) objArr4, (Map) null, 14, (DefaultConstructorMarker) null), new TemplateComponent("CUSTOMER_NOTIFICATION", (TemplateComponentMetadata) objArr6, (List) objArr7, (Map) null, 14, (DefaultConstructorMarker) null)), map, 10, (DefaultConstructorMarker) (0 == true ? 1 : 0)));
        }
        if ((i14 & 4) != 0) {
            String str4 = "SORT_FILTER_SECTION";
            TemplateComponentMetadata templateComponentMetadata4 = null;
            Object[] objArr8 = 0 == true ? 1 : 0;
            listM123518e = C41062e.m123518e(new TemplateComponent(str4, templateComponentMetadata4, C41062e.m123518e(new TemplateComponent("SORT_FILTER", (TemplateComponentMetadata) null, (List) null, (Map) null, 14, (DefaultConstructorMarker) null)), (Map) objArr8, 10, (DefaultConstructorMarker) null));
        } else {
            listM123518e = list3;
        }
        this(list, list2, listM123518e);
    }
}
