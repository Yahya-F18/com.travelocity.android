package com.expedia.bookings.notification;

import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.data.Courier;
import com.expedia.bookings.data.TNSUser;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.platformfeatures.user.IUserSource;
import com.expedia.bookings.services.ITNSServices;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: FlightRegistrationHandler.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001aR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001cR(\u0010 \u001a\u0010\u0012\f\u0012\n \u001f*\u0004\u0018\u00010\u001e0\u001e0\u001d8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Lcom/expedia/bookings/notification/FlightRegistrationHandler;", "Lcom/expedia/bookings/notification/IFlightRegistrationHandler;", "Lcom/expedia/bookings/services/ITNSServices;", "tnsServices", "Lcom/expedia/bookings/platformfeatures/user/IUserSource;", "userDetail", "Lcom/expedia/bookings/notification/FirebaseTokenKeeper;", "firebaseTokenKeeper", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "pointOfSale", "Lcom/expedia/bookings/notification/TnsCourierProvider;", "tnsCourierProvider", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "deviceUserAgentIdProvider", "<init>", "(Lcom/expedia/bookings/services/ITNSServices;Lcom/expedia/bookings/platformfeatures/user/IUserSource;Lcom/expedia/bookings/notification/FirebaseTokenKeeper;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lcom/expedia/bookings/notification/TnsCourierProvider;Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;)V", "Lcom/expedia/bookings/data/TNSUser;", "getUser", "()Lcom/expedia/bookings/data/TNSUser;", "Lcom/expedia/bookings/data/Courier;", "it", "Lxs3/c;", "registerUserDevice", "(Lcom/expedia/bookings/data/Courier;)Lxs3/c;", "Lcom/expedia/bookings/services/ITNSServices;", "Lcom/expedia/bookings/platformfeatures/user/IUserSource;", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "Lcom/expedia/bookings/notification/TnsCourierProvider;", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "Lvt3/b;", "", "kotlin.jvm.PlatformType", "userLoginStateChanged", "Lvt3/b;", "getUserLoginStateChanged", "()Lvt3/b;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class FlightRegistrationHandler implements IFlightRegistrationHandler {
    public static final int $stable = 8;

    @NotNull
    private final DeviceUserAgentIdProvider deviceUserAgentIdProvider;

    @NotNull
    private final PointOfSaleSource pointOfSale;

    @NotNull
    private final TnsCourierProvider tnsCourierProvider;

    @NotNull
    private final ITNSServices tnsServices;

    @NotNull
    private final IUserSource userDetail;

    @NotNull
    private final C78332b<Boolean> userLoginStateChanged;

    public FlightRegistrationHandler(@NotNull ITNSServices tnsServices, @NotNull IUserSource userDetail, @NotNull FirebaseTokenKeeper firebaseTokenKeeper, @NotNull PointOfSaleSource pointOfSale, @NotNull TnsCourierProvider tnsCourierProvider, @NotNull DeviceUserAgentIdProvider deviceUserAgentIdProvider) {
        Intrinsics.checkNotNullParameter(tnsServices, "tnsServices");
        Intrinsics.checkNotNullParameter(userDetail, "userDetail");
        Intrinsics.checkNotNullParameter(firebaseTokenKeeper, "firebaseTokenKeeper");
        Intrinsics.checkNotNullParameter(pointOfSale, "pointOfSale");
        Intrinsics.checkNotNullParameter(tnsCourierProvider, "tnsCourierProvider");
        Intrinsics.checkNotNullParameter(deviceUserAgentIdProvider, "deviceUserAgentIdProvider");
        this.tnsServices = tnsServices;
        this.userDetail = userDetail;
        this.pointOfSale = pointOfSale;
        this.tnsCourierProvider = tnsCourierProvider;
        this.deviceUserAgentIdProvider = deviceUserAgentIdProvider;
        C78332b<Boolean> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.userLoginStateChanged = c78332bM246056c;
        firebaseTokenKeeper.getToken().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.notification.FlightRegistrationHandler.1
            @Override // zs3.InterfaceC88517g
            public final void accept(String str) {
                Courier courier = FlightRegistrationHandler.this.tnsCourierProvider.getCourier();
                if (courier != null) {
                    FlightRegistrationHandler.this.registerUserDevice(courier);
                }
            }
        });
        getUserLoginStateChanged().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.notification.FlightRegistrationHandler.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean bool) {
                Courier courier = FlightRegistrationHandler.this.tnsCourierProvider.getCourier();
                if (courier != null) {
                    FlightRegistrationHandler flightRegistrationHandler = FlightRegistrationHandler.this;
                    if (bool.booleanValue()) {
                        flightRegistrationHandler.registerUserDevice(courier);
                    } else {
                        flightRegistrationHandler.tnsServices.deregisterDevice(courier);
                    }
                }
            }
        });
    }

    private final TNSUser getUser() {
        int siteId = this.pointOfSale.getPointOfSale().getSiteId();
        return new TNSUser(String.valueOf(siteId), String.valueOf(this.userDetail.getTuid()), String.valueOf(this.userDetail.getExpUserId()), this.deviceUserAgentIdProvider.getGuid());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC83962c registerUserDevice(Courier it) {
        return this.tnsServices.registerForUserDevice(getUser(), it);
    }

    @Override // com.expedia.bookings.notification.IFlightRegistrationHandler
    @NotNull
    public C78332b<Boolean> getUserLoginStateChanged() {
        return this.userLoginStateChanged;
    }
}
