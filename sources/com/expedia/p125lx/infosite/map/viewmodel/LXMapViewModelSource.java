package com.expedia.p125lx.infosite.map.viewmodel;

import com.expedia.p125lx.dependency.LXDependencySource;
import com.expedia.p125lx.infosite.price.viewmodel.LXPriceBarViewModel;
import com.google.android.gms.maps.model.LatLng;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: LXMapViewModelSource.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR,\u0010\u0012\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\n0\u000f0\u000e0\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\fR,\u0010\u0014\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\n0\u000f0\u000e0\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\fR \u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000e0\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\fR\"\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\t8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\f\"\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/lx/infosite/map/viewmodel/LXMapViewModelSource;", "", "", "trackLinkLXMapSelectTicket", "()V", "Lcom/expedia/lx/dependency/LXDependencySource;", "getLxDependencySource", "()Lcom/expedia/lx/dependency/LXDependencySource;", "lxDependencySource", "Lvt3/b;", "", "getToolbarTitleStream", "()Lvt3/b;", "toolbarTitleStream", "", "Lkotlin/Pair;", "Lcom/google/android/gms/maps/model/LatLng;", "getEventLatLngAddressStream", "eventLatLngAddressStream", "getRedemptionLatLngAddressStream", "redemptionLatLngAddressStream", "getLatLngBoundsStream", "latLngBoundsStream", "getSelectTicketClickStream", "setSelectTicketClickStream", "(Lvt3/b;)V", "selectTicketClickStream", "Lcom/expedia/lx/infosite/price/viewmodel/LXPriceBarViewModel;", "getPriceBarViewModel", "()Lcom/expedia/lx/infosite/price/viewmodel/LXPriceBarViewModel;", "priceBarViewModel", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface LXMapViewModelSource {

    /* compiled from: LXMapViewModelSource.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static void trackLinkLXMapSelectTicket(@NotNull LXMapViewModelSource lXMapViewModelSource) {
            lXMapViewModelSource.getLxDependencySource().getLxInfositeTracking().trackLinkLXMapSelectTicket();
        }
    }

    @NotNull
    C78332b<List<Pair<LatLng, String>>> getEventLatLngAddressStream();

    @NotNull
    C78332b<List<LatLng>> getLatLngBoundsStream();

    @NotNull
    LXDependencySource getLxDependencySource();

    @NotNull
    LXPriceBarViewModel getPriceBarViewModel();

    @NotNull
    C78332b<List<Pair<LatLng, String>>> getRedemptionLatLngAddressStream();

    @NotNull
    C78332b<Unit> getSelectTicketClickStream();

    @NotNull
    C78332b<String> getToolbarTitleStream();

    void setSelectTicketClickStream(@NotNull C78332b<Unit> c78332b);

    void trackLinkLXMapSelectTicket();
}
