package com.expedia.hotels.infosite.details.viewModel;

import com.expedia.bookings.data.hotels.HotelRate;
import com.expedia.bookings.data.hotels.SectionFooter;
import dl2.PriceDetailsData;
import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: PriceDetailViewModel.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u000f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/hotels/infosite/details/viewModel/PriceDetailViewModel;", "", "Lcom/expedia/bookings/data/hotels/SectionFooter;", "sectionFooter", "", "getIconForDiscountFooter", "(Lcom/expedia/bookings/data/hotels/SectionFooter;)Ljava/lang/Integer;", "getMarkForDiscountFooter", "", "shouldShowFreeCancellationAsSeparateFooter", "()Z", "Lcom/expedia/bookings/data/hotels/HotelRate$HotelPriceBreakDown;", "getHotelPriceBreakDown", "()Lcom/expedia/bookings/data/hotels/HotelRate$HotelPriceBreakDown;", "hotelPriceBreakDown", "Ldl2/r;", "getPriceDetailsData", "()Ldl2/r;", "priceDetailsData", "Lvt3/b;", "", "getBookButtonClicked", "()Lvt3/b;", "bookButtonClicked", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface PriceDetailViewModel {
    @NotNull
    C78332b<Unit> getBookButtonClicked();

    HotelRate.HotelPriceBreakDown getHotelPriceBreakDown();

    Integer getIconForDiscountFooter(@NotNull SectionFooter sectionFooter);

    Integer getMarkForDiscountFooter(@NotNull SectionFooter sectionFooter);

    PriceDetailsData getPriceDetailsData();

    boolean shouldShowFreeCancellationAsSeparateFooter();
}
