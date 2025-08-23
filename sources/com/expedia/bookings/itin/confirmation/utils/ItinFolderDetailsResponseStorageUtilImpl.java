package com.expedia.bookings.itin.confirmation.utils;

import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.tripstore.data.ItinDetailsResponse;
import com.expedia.bookings.itin.tripstore.data.ItinHotel;
import com.expedia.bookings.itin.tripstore.data.TotalTripPrice;
import com.expedia.bookings.itin.tripstore.data.TripFolder;
import com.expedia.bookings.itin.tripstore.data.TripFolderDetailsResponse;
import com.expedia.bookings.itin.tripstore.utils.ITripsJsonFileUtils;
import com.expedia.bookings.platformfeatures.utils.ItinConfirmationType;
import com.expedia.bookings.utils.DateTimeSource;
import com.google.gson.C19427e;
import io.reactivex.rxjava3.observers.AbstractC35179c;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* compiled from: ItinFolderDetailsResponseStorageUtilImpl.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0013\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J;\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001a2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00152\u0014\u0010\u0019\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0012\u0004\u0012\u00020\r0\u0017H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010 R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010!R\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010!¨\u0006\""}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/utils/ItinFolderDetailsResponseStorageUtilImpl;", "Lcom/expedia/bookings/itin/confirmation/utils/ItinFolderDetailsResponseStorageUtil;", "Lcom/expedia/bookings/utils/DateTimeSource;", "dateTimeSource", "Lcom/google/gson/e;", "gson", "Lcom/expedia/bookings/itin/tripstore/utils/ITripsJsonFileUtils;", "tripDetailsFileUtil", "tripFolderFileUtils", "<init>", "(Lcom/expedia/bookings/utils/DateTimeSource;Lcom/google/gson/e;Lcom/expedia/bookings/itin/tripstore/utils/ITripsJsonFileUtils;Lcom/expedia/bookings/itin/tripstore/utils/ITripsJsonFileUtils;)V", "Lorg/json/JSONObject;", "jsonObject", "", "storeFolderAndItinDetailsToStorage", "(Lorg/json/JSONObject;)V", "", "tripId", "itinDetailsResponse", "storeItinDetailsResponseToLocalStorage", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/expedia/bookings/platformfeatures/utils/ItinConfirmationType;", "itinConfirmationType", "Lkotlin/Function1;", "Lcom/expedia/bookings/itin/confirmation/utils/BookingConsent;", "completion", "Lio/reactivex/rxjava3/observers/c;", "getTripFolderDetailsJsonObjectObserver", "(Ljava/lang/String;Lcom/expedia/bookings/platformfeatures/utils/ItinConfirmationType;Lkotlin/jvm/functions/Function1;)Lio/reactivex/rxjava3/observers/c;", "getBookingConsentDetails", "(Ljava/lang/String;Lorg/json/JSONObject;)Lcom/expedia/bookings/itin/confirmation/utils/BookingConsent;", "Lcom/expedia/bookings/utils/DateTimeSource;", "Lcom/google/gson/e;", "Lcom/expedia/bookings/itin/tripstore/utils/ITripsJsonFileUtils;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class ItinFolderDetailsResponseStorageUtilImpl implements ItinFolderDetailsResponseStorageUtil {
    public static final int $stable = 8;

    @NotNull
    private final DateTimeSource dateTimeSource;

    @NotNull
    private final C19427e gson;

    @NotNull
    private final ITripsJsonFileUtils tripDetailsFileUtil;

    @NotNull
    private final ITripsJsonFileUtils tripFolderFileUtils;

    public ItinFolderDetailsResponseStorageUtilImpl(@NotNull DateTimeSource dateTimeSource, @NotNull C19427e gson, @NotNull ITripsJsonFileUtils tripDetailsFileUtil, @NotNull ITripsJsonFileUtils tripFolderFileUtils) {
        Intrinsics.checkNotNullParameter(dateTimeSource, "dateTimeSource");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(tripDetailsFileUtil, "tripDetailsFileUtil");
        Intrinsics.checkNotNullParameter(tripFolderFileUtils, "tripFolderFileUtils");
        this.dateTimeSource = dateTimeSource;
        this.gson = gson;
        this.tripDetailsFileUtil = tripDetailsFileUtil;
        this.tripFolderFileUtils = tripFolderFileUtils;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void storeFolderAndItinDetailsToStorage(JSONObject jsonObject) {
        TripFolder data;
        TripFolderDetailsResponse tripFolderDetailsResponse = (TripFolderDetailsResponse) this.gson.m53906l(jsonObject.toString(), TripFolderDetailsResponse.class);
        if (tripFolderDetailsResponse == null || (data = tripFolderDetailsResponse.getData()) == null) {
            return;
        }
        data.setLastUpdatedTime(this.dateTimeSource.now());
        this.tripFolderFileUtils.writeToFile(data.getTripFolderId(), this.gson.m53917x(data));
        for (ItinDetailsResponse itinDetailsResponse : data.getTripDetails()) {
            Itin itin = itinDetailsResponse.getItin();
            String tripId = itin != null ? itin.getTripId() : null;
            String strM53917x = this.gson.m53917x(itinDetailsResponse);
            Intrinsics.m123812g(strM53917x);
            storeItinDetailsResponseToLocalStorage(tripId, strM53917x);
        }
    }

    private final void storeItinDetailsResponseToLocalStorage(String tripId, String itinDetailsResponse) {
        this.tripDetailsFileUtil.writeToFile(tripId, itinDetailsResponse);
    }

    @Override // com.expedia.bookings.itin.confirmation.utils.ItinFolderDetailsResponseStorageUtil
    @NotNull
    public BookingConsent getBookingConsentDetails(@NotNull String tripId, @NotNull JSONObject jsonObject) {
        TripFolder data;
        ItinDetailsResponse itinDetailsResponse;
        List<ItinHotel> hotels;
        ItinHotel itinHotel;
        Boolean boolIsPaymentModelFlipped;
        TotalTripPrice totalTripPrice;
        TotalTripPrice totalTripPrice2;
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        TripFolderDetailsResponse tripFolderDetailsResponse = (TripFolderDetailsResponse) this.gson.m53906l(jsonObject.toString(), TripFolderDetailsResponse.class);
        if (tripFolderDetailsResponse == null || (data = tripFolderDetailsResponse.getData()) == null || (itinDetailsResponse = (ItinDetailsResponse) CollectionsKt.firstOrNull(data.getTripDetails())) == null) {
            return new BookingConsent(null, false, null, 7, null);
        }
        Itin itin = itinDetailsResponse.getItin();
        String strValueOf = String.valueOf((itin == null || (totalTripPrice2 = itin.getTotalTripPrice()) == null) ? null : totalTripPrice2.getTotal());
        Itin itin2 = itinDetailsResponse.getItin();
        String currency = (itin2 == null || (totalTripPrice = itin2.getTotalTripPrice()) == null) ? null : totalTripPrice.getCurrency();
        Itin itin3 = itinDetailsResponse.getItin();
        boolean zBooleanValue = (itin3 == null || (hotels = itin3.getHotels()) == null || (itinHotel = (ItinHotel) CollectionsKt.firstOrNull(hotels)) == null || (boolIsPaymentModelFlipped = itinHotel.isPaymentModelFlipped()) == null) ? false : boolIsPaymentModelFlipped.booleanValue();
        Itin itin4 = itinDetailsResponse.getItin();
        return new BookingConsent(currency + " " + strValueOf, zBooleanValue, itin4 != null ? itin4.getOrderId() : null);
    }

    @Override // com.expedia.bookings.itin.confirmation.utils.ItinFolderDetailsResponseStorageUtil
    @NotNull
    public AbstractC35179c<JSONObject> getTripFolderDetailsJsonObjectObserver(@NotNull final String tripId, @NotNull ItinConfirmationType itinConfirmationType, @NotNull final Function1<? super BookingConsent, Unit> completion) {
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(itinConfirmationType, "itinConfirmationType");
        Intrinsics.checkNotNullParameter(completion, "completion");
        return new AbstractC35179c<JSONObject>() { // from class: com.expedia.bookings.itin.confirmation.utils.ItinFolderDetailsResponseStorageUtilImpl.getTripFolderDetailsJsonObjectObserver.1
            @Override // ws3.InterfaceC80856x
            public void onComplete() {
                dispose();
            }

            @Override // ws3.InterfaceC80856x
            public void onError(Throwable e14) {
                Intrinsics.checkNotNullParameter(e14, "e");
                completion.invoke(null);
            }

            @Override // ws3.InterfaceC80856x
            public void onNext(JSONObject jsonObject) {
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                ItinFolderDetailsResponseStorageUtilImpl.this.storeFolderAndItinDetailsToStorage(jsonObject);
                completion.invoke(ItinFolderDetailsResponseStorageUtilImpl.this.getBookingConsentDetails(tripId, jsonObject));
            }
        };
    }
}
