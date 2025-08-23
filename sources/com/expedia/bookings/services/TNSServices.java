package com.expedia.bookings.services;

import com.expedia.bookings.data.Courier;
import com.expedia.bookings.data.TNSFlight;
import com.expedia.bookings.data.TNSUser;
import com.expedia.profile.utils.RewardsTrackingProviderFactoryKt;
import io.reactivex.rxjava3.observers.AbstractC35179c;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xs3.InterfaceC83962c;

/* compiled from: TNSServices.kt */
@Metadata(m122959d1 = {"\u0000A\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\b\u0004*\u0001\u0019\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/services/TNSServices;", "Lcom/expedia/bookings/services/ITNSServices;", "<init>", "()V", "Lcom/expedia/bookings/data/TNSUser;", RewardsTrackingProviderFactoryKt.USER, "Lcom/expedia/bookings/data/Courier;", "courier", "", "Lcom/expedia/bookings/data/TNSFlight;", "flights", "Lxs3/c;", "registerForFlights", "(Lcom/expedia/bookings/data/TNSUser;Lcom/expedia/bookings/data/Courier;Ljava/util/List;)Lxs3/c;", "", "deregisterForFlights", "(Lcom/expedia/bookings/data/TNSUser;Lcom/expedia/bookings/data/Courier;)V", "registerForUserDevice", "(Lcom/expedia/bookings/data/TNSUser;Lcom/expedia/bookings/data/Courier;)Lxs3/c;", "deregisterDevice", "(Lcom/expedia/bookings/data/Courier;)Lxs3/c;", "", "notificationId", "notificationReceivedConfirmation", "(Ljava/lang/String;)Lxs3/c;", "com/expedia/bookings/services/TNSServices$emptyDisposableObserver$1", "emptyDisposableObserver", "Lcom/expedia/bookings/services/TNSServices$emptyDisposableObserver$1;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class TNSServices implements ITNSServices {

    @NotNull
    private final TNSServices$emptyDisposableObserver$1 emptyDisposableObserver = new AbstractC35179c<Object>() { // from class: com.expedia.bookings.services.TNSServices$emptyDisposableObserver$1
        @Override // ws3.InterfaceC80856x
        public void onError(Throwable e14) {
            Intrinsics.checkNotNullParameter(e14, "e");
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(Object t14) {
            Intrinsics.checkNotNullParameter(t14, "t");
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
        }
    };

    @Override // com.expedia.bookings.services.ITNSServices
    @NotNull
    public InterfaceC83962c deregisterDevice(@NotNull Courier courier) {
        Intrinsics.checkNotNullParameter(courier, "courier");
        return this.emptyDisposableObserver;
    }

    @Override // com.expedia.bookings.services.ITNSServices
    public void deregisterForFlights(@NotNull TNSUser user, @NotNull Courier courier) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(courier, "courier");
        registerForFlights(user, courier, C41063f.m123527n());
    }

    @Override // com.expedia.bookings.services.ITNSServices
    @NotNull
    public InterfaceC83962c notificationReceivedConfirmation(@NotNull String notificationId) {
        Intrinsics.checkNotNullParameter(notificationId, "notificationId");
        return this.emptyDisposableObserver;
    }

    @Override // com.expedia.bookings.services.ITNSServices
    @NotNull
    public InterfaceC83962c registerForFlights(@NotNull TNSUser user, @NotNull Courier courier, @NotNull List<TNSFlight> flights) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(courier, "courier");
        Intrinsics.checkNotNullParameter(flights, "flights");
        return this.emptyDisposableObserver;
    }

    @Override // com.expedia.bookings.services.ITNSServices
    @NotNull
    public InterfaceC83962c registerForUserDevice(@NotNull TNSUser user, @NotNull Courier courier) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(courier, "courier");
        return this.emptyDisposableObserver;
    }
}
