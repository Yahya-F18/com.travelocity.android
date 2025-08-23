package com.expedia.bookings.itin.confirmation.utils;

import com.expedia.bookings.platformfeatures.utils.ItinConfirmationType;
import io.reactivex.rxjava3.observers.AbstractC35179c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* compiled from: ItinFolderDetailsResponseStorageUtil.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J;\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0014\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b0\u0006H&¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u000bH&¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/utils/ItinFolderDetailsResponseStorageUtil;", "", "", "tripId", "Lcom/expedia/bookings/platformfeatures/utils/ItinConfirmationType;", "itinConfirmationType", "Lkotlin/Function1;", "Lcom/expedia/bookings/itin/confirmation/utils/BookingConsent;", "", "completion", "Lio/reactivex/rxjava3/observers/c;", "Lorg/json/JSONObject;", "getTripFolderDetailsJsonObjectObserver", "(Ljava/lang/String;Lcom/expedia/bookings/platformfeatures/utils/ItinConfirmationType;Lkotlin/jvm/functions/Function1;)Lio/reactivex/rxjava3/observers/c;", "jsonObject", "getBookingConsentDetails", "(Ljava/lang/String;Lorg/json/JSONObject;)Lcom/expedia/bookings/itin/confirmation/utils/BookingConsent;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface ItinFolderDetailsResponseStorageUtil {
    @NotNull
    BookingConsent getBookingConsentDetails(@NotNull String tripId, @NotNull JSONObject jsonObject);

    @NotNull
    AbstractC35179c<JSONObject> getTripFolderDetailsJsonObjectObserver(@NotNull String tripId, @NotNull ItinConfirmationType itinConfirmationType, @NotNull Function1<? super BookingConsent, Unit> completion);
}
