package com.expedia.hotels.infosite.details.viewModel;

import com.expedia.bookings.androidcommon.utils.NamedDrawableFinder;
import com.expedia.bookings.data.hotels.HotelRate;
import com.expedia.bookings.data.hotels.Icon;
import com.expedia.bookings.data.hotels.SectionFooter;
import dl2.PriceDetailsData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: PriceDetailViewModelImpl.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0011R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0019R(\u0010\u001d\u001a\u0010\u0012\f\u0012\n \u001c*\u0004\u0018\u00010\u001b0\u001b0\u001a8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Lcom/expedia/hotels/infosite/details/viewModel/PriceDetailViewModelImpl;", "Lcom/expedia/hotels/infosite/details/viewModel/PriceDetailViewModel;", "Lcom/expedia/bookings/data/hotels/HotelRate$HotelPriceBreakDown;", "hotelPriceBreakDown", "Ldl2/r;", "priceDetailsData", "Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;", "namedDrawableFinder", "<init>", "(Lcom/expedia/bookings/data/hotels/HotelRate$HotelPriceBreakDown;Ldl2/r;Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;)V", "", "shouldShowFreeCancellationAsSeparateFooter", "()Z", "Lcom/expedia/bookings/data/hotels/SectionFooter;", "sectionFooter", "", "getIconForDiscountFooter", "(Lcom/expedia/bookings/data/hotels/SectionFooter;)Ljava/lang/Integer;", "getMarkForDiscountFooter", "Lcom/expedia/bookings/data/hotels/HotelRate$HotelPriceBreakDown;", "getHotelPriceBreakDown", "()Lcom/expedia/bookings/data/hotels/HotelRate$HotelPriceBreakDown;", "Ldl2/r;", "getPriceDetailsData", "()Ldl2/r;", "Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;", "Lvt3/b;", "", "kotlin.jvm.PlatformType", "bookButtonClicked", "Lvt3/b;", "getBookButtonClicked", "()Lvt3/b;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class PriceDetailViewModelImpl implements PriceDetailViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<Unit> bookButtonClicked;
    private final HotelRate.HotelPriceBreakDown hotelPriceBreakDown;

    @NotNull
    private final NamedDrawableFinder namedDrawableFinder;
    private final PriceDetailsData priceDetailsData;

    public PriceDetailViewModelImpl(HotelRate.HotelPriceBreakDown hotelPriceBreakDown, PriceDetailsData priceDetailsData, @NotNull NamedDrawableFinder namedDrawableFinder) {
        Intrinsics.checkNotNullParameter(namedDrawableFinder, "namedDrawableFinder");
        this.hotelPriceBreakDown = hotelPriceBreakDown;
        this.priceDetailsData = priceDetailsData;
        this.namedDrawableFinder = namedDrawableFinder;
        C78332b<Unit> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.bookButtonClicked = c78332bM246056c;
    }

    @Override // com.expedia.hotels.infosite.details.viewModel.PriceDetailViewModel
    @NotNull
    public C78332b<Unit> getBookButtonClicked() {
        return this.bookButtonClicked;
    }

    @Override // com.expedia.hotels.infosite.details.viewModel.PriceDetailViewModel
    public HotelRate.HotelPriceBreakDown getHotelPriceBreakDown() {
        return this.hotelPriceBreakDown;
    }

    @Override // com.expedia.hotels.infosite.details.viewModel.PriceDetailViewModel
    public Integer getIconForDiscountFooter(@NotNull SectionFooter sectionFooter) {
        Intrinsics.checkNotNullParameter(sectionFooter, "sectionFooter");
        NamedDrawableFinder namedDrawableFinder = this.namedDrawableFinder;
        Icon mark = sectionFooter.getMark();
        return namedDrawableFinder.getIconDrawableIdFromName(mark != null ? mark.getId() : null);
    }

    @Override // com.expedia.hotels.infosite.details.viewModel.PriceDetailViewModel
    public Integer getMarkForDiscountFooter(@NotNull SectionFooter sectionFooter) {
        Intrinsics.checkNotNullParameter(sectionFooter, "sectionFooter");
        NamedDrawableFinder namedDrawableFinder = this.namedDrawableFinder;
        Icon mark = sectionFooter.getMark();
        return namedDrawableFinder.getMarkDrawableIdFromName(mark != null ? mark.getId() : null);
    }

    @Override // com.expedia.hotels.infosite.details.viewModel.PriceDetailViewModel
    public PriceDetailsData getPriceDetailsData() {
        return this.priceDetailsData;
    }

    @Override // com.expedia.hotels.infosite.details.viewModel.PriceDetailViewModel
    public boolean shouldShowFreeCancellationAsSeparateFooter() {
        return true;
    }
}
