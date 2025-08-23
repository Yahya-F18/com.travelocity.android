package com.expedia.legacy.search.p123vm;

import com.expedia.flights.search.params.FlightServiceClassType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78331a;
import vt3.C78332b;

/* compiled from: FlightCabinClassManager.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R%\u0010\u0007\u001a\u0010\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR%\u0010\r\u001a\u0010\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\f0\f0\u000b8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/legacy/search/vm/FlightCabinClassManager;", "", "<init>", "()V", "Lvt3/a;", "Lcom/expedia/flights/search/params/FlightServiceClassType$CabinCode;", "kotlin.jvm.PlatformType", "flightCabinClassObservable", "Lvt3/a;", "getFlightCabinClassObservable", "()Lvt3/a;", "Lvt3/b;", "", "flightSelectedCabinClassIdObservable", "Lvt3/b;", "getFlightSelectedCabinClassIdObservable", "()Lvt3/b;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightCabinClassManager {
    public static final int $stable = 8;

    @NotNull
    private final C78331a<FlightServiceClassType.CabinCode> flightCabinClassObservable;

    @NotNull
    private final C78332b<Integer> flightSelectedCabinClassIdObservable;

    public FlightCabinClassManager() {
        C78331a<FlightServiceClassType.CabinCode> c78331aM246046c = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c, "create(...)");
        this.flightCabinClassObservable = c78331aM246046c;
        C78332b<Integer> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.flightSelectedCabinClassIdObservable = c78332bM246056c;
        c78331aM246046c.onNext(FlightServiceClassType.CabinCode.COACH);
    }

    @NotNull
    public final C78331a<FlightServiceClassType.CabinCode> getFlightCabinClassObservable() {
        return this.flightCabinClassObservable;
    }

    @NotNull
    public final C78332b<Integer> getFlightSelectedCabinClassIdObservable() {
        return this.flightSelectedCabinClassIdObservable;
    }
}
