package com.expedia.bookings.itin.confirmation.hotel;

import com.expedia.android.trips.C9867R;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.itin.confirmation.hotel.HotelProductTitleViewModelImpl;
import com.expedia.bookings.itin.confirmation.productdescription.ProductTitleViewModel;
import com.expedia.bookings.itin.confirmation.utils.ItinConfirmationRepository;
import com.expedia.bookings.itin.tripstore.data.HotelPropertyInfo;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.tripstore.data.ItinHotel;
import com.expedia.bookings.itin.tripstore.data.extensions.TripExtensionsKt;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelProductTitleViewModelImpl.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0016\u001a\u00020\u0011H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR&\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/hotel/HotelProductTitleViewModelImpl;", "Lcom/expedia/bookings/itin/confirmation/productdescription/ProductTitleViewModel;", "repository", "Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationRepository;", "itinIdentifier", "Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;", "fetchResources", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "<init>", "(Lcom/expedia/bookings/itin/confirmation/utils/ItinConfirmationRepository;Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;)V", "titleTextSize", "", "getTitleTextSize", "()I", "setTitle", "Lkotlin/Function1;", "", "", "getSetTitle", "()Lkotlin/jvm/functions/Function1;", "setSetTitle", "(Lkotlin/jvm/functions/Function1;)V", "bindView", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class HotelProductTitleViewModelImpl implements ProductTitleViewModel {
    public static final int $stable = 8;

    @NotNull
    private final ItinIdentifier itinIdentifier;

    @NotNull
    private final ItinConfirmationRepository repository;

    @NotNull
    private Function1<? super String, Unit> setTitle;
    private final int titleTextSize;

    public HotelProductTitleViewModelImpl(@NotNull ItinConfirmationRepository repository, @NotNull ItinIdentifier itinIdentifier, @NotNull IFetchResources fetchResources) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(itinIdentifier, "itinIdentifier");
        Intrinsics.checkNotNullParameter(fetchResources, "fetchResources");
        this.repository = repository;
        this.itinIdentifier = itinIdentifier;
        this.titleTextSize = fetchResources.dimenPixelSize(C9867R.dimen.confirmation_title_text_size);
        this.setTitle = new Function1() { // from class: q63.n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HotelProductTitleViewModelImpl.setTitle$lambda$0((String) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setTitle$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    @Override // com.expedia.bookings.itin.confirmation.productdescription.ProductTitleViewModel
    public void bindView() {
        ItinHotel hotelMatchingUniqueIdOrFirstHotelIfPresent;
        HotelPropertyInfo hotelPropertyInfo;
        String name;
        Itin itin = this.repository.getItin();
        if (itin == null || (hotelMatchingUniqueIdOrFirstHotelIfPresent = TripExtensionsKt.getHotelMatchingUniqueIdOrFirstHotelIfPresent(itin, this.itinIdentifier.getUniqueId())) == null || (hotelPropertyInfo = hotelMatchingUniqueIdOrFirstHotelIfPresent.getHotelPropertyInfo()) == null || (name = hotelPropertyInfo.getName()) == null) {
            return;
        }
        getSetTitle().invoke(name);
    }

    @Override // com.expedia.bookings.itin.confirmation.productdescription.ProductTitleViewModel
    @NotNull
    public Function1<String, Unit> getSetTitle() {
        return this.setTitle;
    }

    @Override // com.expedia.bookings.itin.confirmation.productdescription.ProductTitleViewModel
    public int getTitleTextSize() {
        return this.titleTextSize;
    }

    @Override // com.expedia.bookings.itin.confirmation.productdescription.ProductTitleViewModel
    public void setSetTitle(@NotNull Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.setTitle = function1;
    }
}
