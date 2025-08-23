package com.expedia.bookings.services;

import com.expedia.bookings.data.Courier;
import com.expedia.bookings.data.TNSFlight;
import com.expedia.bookings.data.TNSUser;
import com.expedia.profile.utils.RewardsTrackingProviderFactoryKt;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import xs3.InterfaceC83962c;

/* compiled from: ITNSServices.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J-\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/services/ITNSServices;", "", "Lcom/expedia/bookings/data/TNSUser;", RewardsTrackingProviderFactoryKt.USER, "Lcom/expedia/bookings/data/Courier;", "courier", "", "Lcom/expedia/bookings/data/TNSFlight;", "flights", "Lxs3/c;", "registerForFlights", "(Lcom/expedia/bookings/data/TNSUser;Lcom/expedia/bookings/data/Courier;Ljava/util/List;)Lxs3/c;", "", "deregisterForFlights", "(Lcom/expedia/bookings/data/TNSUser;Lcom/expedia/bookings/data/Courier;)V", "registerForUserDevice", "(Lcom/expedia/bookings/data/TNSUser;Lcom/expedia/bookings/data/Courier;)Lxs3/c;", "deregisterDevice", "(Lcom/expedia/bookings/data/Courier;)Lxs3/c;", "", "notificationId", "notificationReceivedConfirmation", "(Ljava/lang/String;)Lxs3/c;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface ITNSServices {
    @NotNull
    InterfaceC83962c deregisterDevice(@NotNull Courier courier);

    void deregisterForFlights(@NotNull TNSUser user, @NotNull Courier courier);

    @NotNull
    InterfaceC83962c notificationReceivedConfirmation(@NotNull String notificationId);

    @NotNull
    InterfaceC83962c registerForFlights(@NotNull TNSUser user, @NotNull Courier courier, @NotNull List<TNSFlight> flights);

    @NotNull
    InterfaceC83962c registerForUserDevice(@NotNull TNSUser user, @NotNull Courier courier);
}
