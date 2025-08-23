package com.expedia.android.egdirections;

import com.expedia.android.egdirections.DirectionsAPIManager;
import com.expedia.android.egdirections.google.GoogleMapsDirectionsAPIService;
import com.expedia.android.egdirections.mapbox.MapBoxDirectionsAPIService;
import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.api.EGLatLng;
import com.expedia.android.maps.view.MapProviderConfig;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DirectionsAPIManager.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JH\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112 \u0010\u0013\u001a\u001c\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0015\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u000b0\u0014R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/android/egdirections/DirectionsAPIManager;", "", "<init>", "()V", "directionsAPIManagerImpl", "Lcom/expedia/android/egdirections/DirectionsAPIManagerImpl;", "getDirectionsAPIManagerImpl", "()Lcom/expedia/android/egdirections/DirectionsAPIManagerImpl;", "directionsAPIManagerImpl$delegate", "Lkotlin/Lazy;", "getDirections", "", "mapProviderConfig", "Lcom/expedia/android/maps/view/MapProviderConfig;", "walkDurationLimit", "", "origin", "Lcom/expedia/android/maps/api/EGLatLng;", "destination", "onResponse", "Lkotlin/Function2;", "", "Lcom/expedia/android/egdirections/ModeOfTravel;", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class DirectionsAPIManager {
    public static final int $stable = 8;

    /* renamed from: directionsAPIManagerImpl$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy directionsAPIManagerImpl = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: m53.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return DirectionsAPIManager.directionsAPIManagerImpl_delegate$lambda$0();
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final DirectionsAPIManagerImpl directionsAPIManagerImpl_delegate$lambda$0() {
        return new DirectionsAPIManagerImpl(new MapBoxDirectionsAPIService("pk.eyJ1IjoiZXhwZWRpYS1nZW8iLCJhIjoiY2tyNTU1dW5mMTUxbzJubjM4MjZ2dXBmZCJ9.fXFYGnTF8E65PKHRy4PmNA"), new GoogleMapsDirectionsAPIService("AIzaSyCWaASGH2bOH4fGkS0wzFlexBIXkXWrTQ0"));
    }

    private final DirectionsAPIManagerImpl getDirectionsAPIManagerImpl() {
        return (DirectionsAPIManagerImpl) this.directionsAPIManagerImpl.getValue();
    }

    public final void getDirections(@NotNull MapProviderConfig mapProviderConfig, int walkDurationLimit, @NotNull EGLatLng origin, @NotNull EGLatLng destination, @NotNull Function2<? super List<EGLatLng>, ? super ModeOfTravel, Unit> onResponse) {
        Intrinsics.checkNotNullParameter(mapProviderConfig, "mapProviderConfig");
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(onResponse, "onResponse");
        getDirectionsAPIManagerImpl().getDirections(mapProviderConfig, walkDurationLimit, origin, destination, onResponse);
    }
}
