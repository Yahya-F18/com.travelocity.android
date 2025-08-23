package com.expedia.hotels.infosite.pricebreakdown;

import androidx.view.AbstractC4086d1;
import com.expedia.bookings.androidcommon.utils.NamedDrawableFinder;
import com.expedia.bookings.data.hotels.HotelOffersResponse;
import com.expedia.bookings.data.hotels.HotelRate;
import com.expedia.bookings.data.hotels.PriceDetails;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.hotels.extensions.PriceDataModelsToSharedUIConvertExtensionsKt;
import com.expedia.hotels.infosite.details.viewModel.PriceDetailViewModel;
import com.expedia.hotels.infosite.details.viewModel.PriceDetailViewModelImpl;
import com.expedia.hotels.reviews.tracking.IHotelTracking;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: PriceBreakDownActivityVMImpl.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B)\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0001\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0011\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010$R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010%R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010&R(\u0010(\u001a\u0010\u0012\f\u0012\n '*\u0004\u0018\u00010\u00180\u00180\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u0010%\u001a\u0004\b)\u0010*R(\u0010+\u001a\u0010\u0012\f\u0012\n '*\u0004\u0018\u00010\u000e0\u000e0\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b+\u0010%\u001a\u0004\b,\u0010*R\u0014\u0010.\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u0010\u001f\u001a\u00020\u00068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u00100R\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u00101R\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b2\u0010\u0017¨\u00063"}, m122960d2 = {"Lcom/expedia/hotels/infosite/pricebreakdown/PriceBreakDownActivityVMImpl;", "Lcom/expedia/hotels/infosite/pricebreakdown/PriceBreakDownActivityVM;", "Landroidx/lifecycle/d1;", "Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;", "namedDrawableFinder", "Lvt3/b;", "Lcom/expedia/hotels/infosite/pricebreakdown/PriceDetailData;", "roomOptionSelectedSubject", "Lcom/expedia/hotels/reviews/tracking/IHotelTracking;", "hotelTracking", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;Lvt3/b;Lcom/expedia/hotels/reviews/tracking/IHotelTracking;)V", "Lcom/expedia/bookings/data/hotels/HotelRate$HotelPriceBreakDown;", "priceBreakDownResponse", "", "setPriceBreakDownData", "(Lcom/expedia/bookings/data/hotels/HotelRate$HotelPriceBreakDown;)V", "Lcom/expedia/hotels/infosite/details/viewModel/PriceDetailViewModelImpl;", "priceDetailViewModel", "setupListeners", "(Lcom/expedia/hotels/infosite/details/viewModel/PriceDetailViewModelImpl;)V", "", "toolbarTitle", "()Ljava/lang/String;", "Lcom/expedia/bookings/data/hotels/HotelOffersResponse$HotelRoomResponse;", "selectedOption", "selectRoomOption", "(Lcom/expedia/bookings/data/hotels/HotelOffersResponse$HotelRoomResponse;)V", "Lcom/expedia/hotels/infosite/details/viewModel/PriceDetailViewModel;", "getPriceDetailViewModel", "()Lcom/expedia/hotels/infosite/details/viewModel/PriceDetailViewModel;", "priceDetailData", "setPriceDetailData", "(Lcom/expedia/hotels/infosite/pricebreakdown/PriceDetailData;)V", "onCleared", "()V", "Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;", "Lvt3/b;", "Lcom/expedia/hotels/reviews/tracking/IHotelTracking;", "kotlin.jvm.PlatformType", "showETPBottomSheetSubject", "getShowETPBottomSheetSubject", "()Lvt3/b;", "closePriceBreakDownSubject", "getClosePriceBreakDownSubject", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "Lcom/expedia/hotels/infosite/pricebreakdown/PriceDetailData;", "Lcom/expedia/bookings/data/hotels/HotelRate$HotelPriceBreakDown;", "getToolbarTitle", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class PriceBreakDownActivityVMImpl extends AbstractC4086d1 implements PriceBreakDownActivityVM {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<Unit> closePriceBreakDownSubject;

    @NotNull
    private final C83961b compositeDisposable;

    @NotNull
    private final IHotelTracking hotelTracking;

    @NotNull
    private final NamedDrawableFinder namedDrawableFinder;
    private HotelRate.HotelPriceBreakDown priceBreakDownResponse;
    private PriceDetailData priceDetailData;

    @NotNull
    private final C78332b<PriceDetailData> roomOptionSelectedSubject;

    @NotNull
    private final C78332b<HotelOffersResponse.HotelRoomResponse> showETPBottomSheetSubject;

    public PriceBreakDownActivityVMImpl(@NotNull NamedDrawableFinder namedDrawableFinder, @NotNull C78332b<PriceDetailData> roomOptionSelectedSubject, @NotNull IHotelTracking hotelTracking) {
        Intrinsics.checkNotNullParameter(namedDrawableFinder, "namedDrawableFinder");
        Intrinsics.checkNotNullParameter(roomOptionSelectedSubject, "roomOptionSelectedSubject");
        Intrinsics.checkNotNullParameter(hotelTracking, "hotelTracking");
        this.namedDrawableFinder = namedDrawableFinder;
        this.roomOptionSelectedSubject = roomOptionSelectedSubject;
        this.hotelTracking = hotelTracking;
        C78332b<HotelOffersResponse.HotelRoomResponse> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.showETPBottomSheetSubject = c78332bM246056c;
        C78332b<Unit> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.closePriceBreakDownSubject = c78332bM246056c2;
        this.compositeDisposable = new C83961b();
    }

    private final void setPriceBreakDownData(HotelRate.HotelPriceBreakDown priceBreakDownResponse) {
        this.priceBreakDownResponse = priceBreakDownResponse;
    }

    private final void setupListeners(PriceDetailViewModelImpl priceDetailViewModel) {
        InterfaceC83962c interfaceC83962cSubscribe = priceDetailViewModel.getBookButtonClicked().subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.infosite.pricebreakdown.PriceBreakDownActivityVMImpl.setupListeners.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                PriceBreakDownActivityVMImpl.this.hotelTracking.trackPriceBreakDownBookNowClicked();
                PriceDetailData priceDetailData = PriceBreakDownActivityVMImpl.this.priceDetailData;
                PriceDetailData priceDetailData2 = null;
                if (priceDetailData == null) {
                    Intrinsics.m123828w("priceDetailData");
                    priceDetailData = null;
                }
                HotelRate hotelRate = priceDetailData.getHotelRoomResponse().rateInfo.chargeableRateInfo;
                if (hotelRate != null && hotelRate.airAttached) {
                    IHotelTracking iHotelTracking = PriceBreakDownActivityVMImpl.this.hotelTracking;
                    PriceDetailData priceDetailData3 = PriceBreakDownActivityVMImpl.this.priceDetailData;
                    if (priceDetailData3 == null) {
                        Intrinsics.m123828w("priceDetailData");
                        priceDetailData3 = null;
                    }
                    HotelOffersResponse.HotelRoomResponse hotelRoomResponse = priceDetailData3.getHotelRoomResponse();
                    PriceDetailData priceDetailData4 = PriceBreakDownActivityVMImpl.this.priceDetailData;
                    if (priceDetailData4 == null) {
                        Intrinsics.m123828w("priceDetailData");
                        priceDetailData4 = null;
                    }
                    iHotelTracking.trackLinkHotelAirAttachEligible(hotelRoomResponse, priceDetailData4.getHotelId());
                }
                PriceDetailData priceDetailData5 = PriceBreakDownActivityVMImpl.this.priceDetailData;
                if (priceDetailData5 == null) {
                    Intrinsics.m123828w("priceDetailData");
                    priceDetailData5 = null;
                }
                if (priceDetailData5.getHotelRoomResponse().payLaterOffer == null) {
                    PriceBreakDownActivityVMImpl priceBreakDownActivityVMImpl = PriceBreakDownActivityVMImpl.this;
                    PriceDetailData priceDetailData6 = priceBreakDownActivityVMImpl.priceDetailData;
                    if (priceDetailData6 == null) {
                        Intrinsics.m123828w("priceDetailData");
                    } else {
                        priceDetailData2 = priceDetailData6;
                    }
                    priceBreakDownActivityVMImpl.selectRoomOption(priceDetailData2.getHotelRoomResponse());
                    PriceBreakDownActivityVMImpl.this.getClosePriceBreakDownSubject().onNext(Unit.f159932a);
                    return;
                }
                PriceBreakDownActivityVMImpl.this.hotelTracking.trackLinkHotelRoomSelected();
                PriceBreakDownActivityVMImpl.this.hotelTracking.trackHotelEtp();
                C78332b<HotelOffersResponse.HotelRoomResponse> showETPBottomSheetSubject = PriceBreakDownActivityVMImpl.this.getShowETPBottomSheetSubject();
                PriceDetailData priceDetailData7 = PriceBreakDownActivityVMImpl.this.priceDetailData;
                if (priceDetailData7 == null) {
                    Intrinsics.m123828w("priceDetailData");
                } else {
                    priceDetailData2 = priceDetailData7;
                }
                showETPBottomSheetSubject.onNext(priceDetailData2.getHotelRoomResponse());
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
    }

    private final String toolbarTitle() {
        HotelRate.HotelPriceBreakDown hotelPriceBreakDown = this.priceBreakDownResponse;
        if (hotelPriceBreakDown != null) {
            Intrinsics.m123812g(hotelPriceBreakDown);
            return hotelPriceBreakDown.newHeader.value;
        }
        PriceDetailData priceDetailData = this.priceDetailData;
        PriceDetailData priceDetailData2 = null;
        if (priceDetailData == null) {
            Intrinsics.m123828w("priceDetailData");
            priceDetailData = null;
        }
        if (priceDetailData.getHotelRoomResponse().priceDetails == null) {
            return "";
        }
        PriceDetailData priceDetailData3 = this.priceDetailData;
        if (priceDetailData3 == null) {
            Intrinsics.m123828w("priceDetailData");
        } else {
            priceDetailData2 = priceDetailData3;
        }
        return priceDetailData2.getHotelRoomResponse().priceDetails.getPriceLinkTitle();
    }

    @Override // com.expedia.hotels.infosite.pricebreakdown.PriceBreakDownActivityVM
    @NotNull
    public C78332b<Unit> getClosePriceBreakDownSubject() {
        return this.closePriceBreakDownSubject;
    }

    @Override // com.expedia.hotels.infosite.pricebreakdown.PriceBreakDownActivityVM
    @NotNull
    public PriceDetailViewModel getPriceDetailViewModel() {
        HotelRate.HotelPriceBreakDown hotelPriceBreakDown = this.priceBreakDownResponse;
        PriceDetailData priceDetailData = this.priceDetailData;
        if (priceDetailData == null) {
            Intrinsics.m123828w("priceDetailData");
            priceDetailData = null;
        }
        PriceDetails priceDetails = priceDetailData.getHotelRoomResponse().priceDetails;
        PriceDetailViewModelImpl priceDetailViewModelImpl = new PriceDetailViewModelImpl(hotelPriceBreakDown, priceDetails != null ? PriceDataModelsToSharedUIConvertExtensionsKt.toPriceDetailsData(priceDetails) : null, this.namedDrawableFinder);
        setupListeners(priceDetailViewModelImpl);
        return priceDetailViewModelImpl;
    }

    @Override // com.expedia.hotels.infosite.pricebreakdown.PriceBreakDownActivityVM
    @NotNull
    public C78332b<HotelOffersResponse.HotelRoomResponse> getShowETPBottomSheetSubject() {
        return this.showETPBottomSheetSubject;
    }

    @Override // com.expedia.hotels.infosite.pricebreakdown.PriceBreakDownActivityVM
    public String getToolbarTitle() {
        return toolbarTitle();
    }

    @Override // androidx.view.AbstractC4086d1
    public void onCleared() {
        super.onCleared();
        this.compositeDisposable.m264282e();
    }

    @Override // com.expedia.hotels.infosite.pricebreakdown.PriceBreakDownActivityVM
    public void selectRoomOption(@NotNull HotelOffersResponse.HotelRoomResponse selectedOption) {
        Intrinsics.checkNotNullParameter(selectedOption, "selectedOption");
        C78332b<PriceDetailData> c78332b = this.roomOptionSelectedSubject;
        PriceDetailData priceDetailData = this.priceDetailData;
        PriceDetailData priceDetailData2 = null;
        if (priceDetailData == null) {
            Intrinsics.m123828w("priceDetailData");
            priceDetailData = null;
        }
        int roomIndex = priceDetailData.getRoomIndex();
        PriceDetailData priceDetailData3 = this.priceDetailData;
        if (priceDetailData3 == null) {
            Intrinsics.m123828w("priceDetailData");
        } else {
            priceDetailData2 = priceDetailData3;
        }
        c78332b.onNext(new PriceDetailData(selectedOption, roomIndex, priceDetailData2.getHotelId()));
    }

    @Override // com.expedia.hotels.infosite.pricebreakdown.PriceBreakDownActivityVM
    public void setPriceDetailData(@NotNull PriceDetailData priceDetailData) {
        Intrinsics.checkNotNullParameter(priceDetailData, "priceDetailData");
        this.priceDetailData = priceDetailData;
        HotelRate.HotelPriceBreakDown hotelPriceBreakDown = priceDetailData.getHotelRoomResponse().rateInfo.chargeableRateInfo.hotelPriceBreakDown;
        if (hotelPriceBreakDown != null) {
            setPriceBreakDownData(hotelPriceBreakDown);
        }
    }
}
