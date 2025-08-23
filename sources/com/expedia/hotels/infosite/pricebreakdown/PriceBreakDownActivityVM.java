package com.expedia.hotels.infosite.pricebreakdown;

import com.expedia.bookings.data.hotels.HotelOffersResponse;
import com.expedia.hotels.infosite.details.viewModel.PriceDetailViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: PriceBreakDownActivityVM.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\f\u0010\rR\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u00128&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u00128&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0014¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/hotels/infosite/pricebreakdown/PriceBreakDownActivityVM;", "", "Lcom/expedia/hotels/infosite/pricebreakdown/PriceDetailData;", "priceDetailData", "", "setPriceDetailData", "(Lcom/expedia/hotels/infosite/pricebreakdown/PriceDetailData;)V", "Lcom/expedia/bookings/data/hotels/HotelOffersResponse$HotelRoomResponse;", "selectedOption", "selectRoomOption", "(Lcom/expedia/bookings/data/hotels/HotelOffersResponse$HotelRoomResponse;)V", "Lcom/expedia/hotels/infosite/details/viewModel/PriceDetailViewModel;", "getPriceDetailViewModel", "()Lcom/expedia/hotels/infosite/details/viewModel/PriceDetailViewModel;", "", "getToolbarTitle", "()Ljava/lang/String;", "toolbarTitle", "Lvt3/b;", "getShowETPBottomSheetSubject", "()Lvt3/b;", "showETPBottomSheetSubject", "getClosePriceBreakDownSubject", "closePriceBreakDownSubject", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface PriceBreakDownActivityVM {
    @NotNull
    C78332b<Unit> getClosePriceBreakDownSubject();

    @NotNull
    PriceDetailViewModel getPriceDetailViewModel();

    @NotNull
    C78332b<HotelOffersResponse.HotelRoomResponse> getShowETPBottomSheetSubject();

    String getToolbarTitle();

    void selectRoomOption(@NotNull HotelOffersResponse.HotelRoomResponse selectedOption);

    void setPriceDetailData(@NotNull PriceDetailData priceDetailData);
}
