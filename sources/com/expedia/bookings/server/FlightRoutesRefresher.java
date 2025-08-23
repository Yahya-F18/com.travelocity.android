package com.expedia.bookings.server;

import android.content.Context;
import com.expedia.bookings.androidcommon.data.C10185Db;
import com.expedia.bookings.androidcommon.flights.data.FlightRoutes;
import com.expedia.bookings.data.RoutesResponse;
import com.expedia.bookings.services.flights.FlightServicesSource;
import io.reactivex.rxjava3.observers.AbstractC35179c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* compiled from: FlightRoutesRefresher.kt */
@Metadata(m122959d1 = {"\u00009\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0004*\u0001\u0012\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ2\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u000f2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u000fJ5\u0010\u0011\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\r2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u000f2\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u000fH\u0002¢\u0006\u0002\u0010\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/server/FlightRoutesRefresher;", "", "flightServices", "Lcom/expedia/bookings/services/flights/FlightServicesSource;", "db", "Lcom/expedia/bookings/androidcommon/data/Db;", "<init>", "(Lcom/expedia/bookings/services/flights/FlightServicesSource;Lcom/expedia/bookings/androidcommon/data/Db;)V", "routeHandler", "Lcom/expedia/bookings/server/RoutesResponseHandler;", "updateFlightRoutesData", "", "context", "Landroid/content/Context;", "onSuccessCompletion", "Lkotlin/Function0;", "onErrorCompletion", "getFlightRoutesObserver", "com/expedia/bookings/server/FlightRoutesRefresher$getFlightRoutesObserver$1", "errorCompletion", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Lcom/expedia/bookings/server/FlightRoutesRefresher$getFlightRoutesObserver$1;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class FlightRoutesRefresher {
    public static final int $stable = 8;

    @NotNull
    private final C10185Db db;

    @NotNull
    private final FlightServicesSource flightServices;

    @NotNull
    private final RoutesResponseHandler routeHandler;

    public FlightRoutesRefresher(@NotNull FlightServicesSource flightServices, @NotNull C10185Db db4) {
        Intrinsics.checkNotNullParameter(flightServices, "flightServices");
        Intrinsics.checkNotNullParameter(db4, "db");
        this.flightServices = flightServices;
        this.db = db4;
        this.routeHandler = new RoutesResponseHandler();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.expedia.bookings.server.FlightRoutesRefresher$getFlightRoutesObserver$1] */
    private final C125071 getFlightRoutesObserver(final Context context, final Function0<Unit> onSuccessCompletion, final Function0<Unit> errorCompletion) {
        return new AbstractC35179c<JSONObject>() { // from class: com.expedia.bookings.server.FlightRoutesRefresher.getFlightRoutesObserver.1
            @Override // ws3.InterfaceC80856x
            public void onComplete() {
                dispose();
            }

            @Override // ws3.InterfaceC80856x
            public void onError(Throwable e14) {
                Intrinsics.checkNotNullParameter(e14, "e");
                Function0<Unit> function0 = errorCompletion;
                if (function0 != null) {
                    function0.invoke();
                }
            }

            @Override // ws3.InterfaceC80856x
            public void onNext(JSONObject t14) {
                Intrinsics.checkNotNullParameter(t14, "t");
                RoutesResponse routesResponseHandleJson = this.routeHandler.handleJson(t14);
                if (routesResponseHandleJson == null || routesResponseHandleJson.hasErrors()) {
                    Function0<Unit> function0 = errorCompletion;
                    if (function0 != null) {
                        function0.invoke();
                        return;
                    }
                    return;
                }
                this.db.setFlightRoutes(routesResponseHandleJson.getFlightRoutes());
                this.db.kickOffBackgroundFlightRouteSave(context);
                Function0<Unit> function02 = onSuccessCompletion;
                if (function02 != null) {
                    function02.invoke();
                }
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void updateFlightRoutesData$default(FlightRoutesRefresher flightRoutesRefresher, Context context, Function0 function0, Function0 function02, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            function0 = null;
        }
        if ((i14 & 4) != 0) {
            function02 = null;
        }
        flightRoutesRefresher.updateFlightRoutesData(context, function0, function02);
    }

    public final void updateFlightRoutesData(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        updateFlightRoutesData(context, null, null);
    }

    public final void updateFlightRoutesData(@NotNull Context context, Function0<Unit> onSuccessCompletion, Function0<Unit> onErrorCompletion) {
        FlightRoutes flightRoutes;
        Intrinsics.checkNotNullParameter(context, "context");
        this.db.setFlightRoutes(null);
        boolean zLoadCachedFlightRoutes = this.db.loadCachedFlightRoutes(context);
        if (!zLoadCachedFlightRoutes) {
            this.flightServices.flightRoutesSearch(getFlightRoutesObserver(context, onSuccessCompletion, onErrorCompletion));
            return;
        }
        if (zLoadCachedFlightRoutes && (flightRoutes = this.db.getFlightRoutes()) != null && flightRoutes.isExpired()) {
            this.db.deleteCachedFlightRoutes(context);
            this.flightServices.flightRoutesSearch(getFlightRoutesObserver(context, onSuccessCompletion, onErrorCompletion));
        } else if (onSuccessCompletion != null) {
            onSuccessCompletion.invoke();
        }
    }
}
