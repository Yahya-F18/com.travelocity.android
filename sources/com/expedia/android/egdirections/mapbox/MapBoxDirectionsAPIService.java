package com.expedia.android.egdirections.mapbox;

import com.expedia.android.egdirections.NavigationResponse;
import com.expedia.android.egdirections.NavigationRoute;
import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.api.EGLatLng;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import io.ably.lib.http.HttpConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import org.jetbrains.annotations.NotNull;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import sw3.AbstractC70099b;
import sw3.C70105e;
import sw3.C70127v;
import uq3.C76244c;

/* compiled from: MapBoxDirectionsAPIService.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJ9\u0010\u0012\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/android/egdirections/mapbox/MapBoxDirectionsAPIService;", "", "", "mapBoxAccessToken", "<init>", "(Ljava/lang/String;)V", "Lkotlin/Function1;", "Lcom/expedia/android/egdirections/NavigationResponse;", "", "onResponse", "Lretrofit2/Callback;", "Lcom/expedia/android/egdirections/mapbox/MapBoxDirectionsAPIResponse;", "getMappedCallback", "(Lkotlin/jvm/functions/Function1;)Lretrofit2/Callback;", "modeOfTravel", "Lcom/expedia/android/maps/api/EGLatLng;", "origin", "destination", "getRoute", "(Ljava/lang/String;Lcom/expedia/android/maps/api/EGLatLng;Lcom/expedia/android/maps/api/EGLatLng;Lkotlin/jvm/functions/Function1;)V", "Ljava/lang/String;", "Lsw3/b;", TypeaheadConstants.RESPONSE_FORMAT, "Lsw3/b;", "Lcom/expedia/android/egdirections/mapbox/MapBoxDirectionsAPI;", "mapBoxDirectionsAPI$delegate", "Lkotlin/Lazy;", "getMapBoxDirectionsAPI", "()Lcom/expedia/android/egdirections/mapbox/MapBoxDirectionsAPI;", "mapBoxDirectionsAPI", "Companion", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class MapBoxDirectionsAPIService {

    @NotNull
    private static final String BASE_URL = "https://api.mapbox.com/";

    @NotNull
    private final AbstractC70099b json;

    @NotNull
    private final String mapBoxAccessToken;

    /* renamed from: mapBoxDirectionsAPI$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mapBoxDirectionsAPI;
    public static final int $stable = 8;

    public MapBoxDirectionsAPIService(@NotNull String mapBoxAccessToken) {
        Intrinsics.checkNotNullParameter(mapBoxAccessToken, "mapBoxAccessToken");
        this.mapBoxAccessToken = mapBoxAccessToken;
        this.json = C70127v.m218836b(null, new Function1() { // from class: com.expedia.android.egdirections.mapbox.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MapBoxDirectionsAPIService.json$lambda$0((C70105e) obj);
            }
        }, 1, null);
        this.mapBoxDirectionsAPI = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.android.egdirections.mapbox.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MapBoxDirectionsAPIService.mapBoxDirectionsAPI_delegate$lambda$1(this.f46733d);
            }
        });
    }

    private final MapBoxDirectionsAPI getMapBoxDirectionsAPI() {
        Object value = this.mapBoxDirectionsAPI.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (MapBoxDirectionsAPI) value;
    }

    private final Callback<MapBoxDirectionsAPIResponse> getMappedCallback(final Function1<? super NavigationResponse, Unit> onResponse) {
        return new Callback<MapBoxDirectionsAPIResponse>() { // from class: com.expedia.android.egdirections.mapbox.MapBoxDirectionsAPIService.getMappedCallback.1
            @Override // retrofit2.Callback
            public void onFailure(Call<MapBoxDirectionsAPIResponse> call, Throwable throwable) {
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                onResponse.invoke(new NavigationResponse.Error(throwable));
            }

            @Override // retrofit2.Callback
            public void onResponse(Call<MapBoxDirectionsAPIResponse> call, Response<MapBoxDirectionsAPIResponse> response) {
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(response, "response");
                try {
                    MapBoxDirectionsAPIResponse mapBoxDirectionsAPIResponseBody = response.body();
                    Intrinsics.m123813h(mapBoxDirectionsAPIResponseBody, "null cannot be cast to non-null type com.expedia.android.egdirections.mapbox.MapBoxDirectionsAPIResponse");
                    MapBoxDirectionsAPIResponse mapBoxDirectionsAPIResponse = mapBoxDirectionsAPIResponseBody;
                    List<List<Double>> coordinates = mapBoxDirectionsAPIResponse.getRoutes().get(0).getGeometry().getCoordinates();
                    ArrayList arrayList = new ArrayList(C41064g.m123540y(coordinates, 10));
                    Iterator<T> it = coordinates.iterator();
                    while (it.hasNext()) {
                        List list = (List) it.next();
                        arrayList.add(new EGLatLng(((Number) list.get(1)).doubleValue(), ((Number) list.get(0)).doubleValue()));
                    }
                    onResponse.invoke(new NavigationResponse.Success(new NavigationRoute(arrayList, (int) mapBoxDirectionsAPIResponse.getRoutes().get(0).getLegs().get(0).getDuration())));
                } catch (Exception e14) {
                    onResponse.invoke(new NavigationResponse.Error(e14));
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(C70105e Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.m218767e(true);
        Json.m218766d(true);
        Json.m218765c(true);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MapBoxDirectionsAPI mapBoxDirectionsAPI_delegate$lambda$1(MapBoxDirectionsAPIService mapBoxDirectionsAPIService) {
        return (MapBoxDirectionsAPI) new Retrofit.Builder().addConverterFactory(C76244c.m238852a(mapBoxDirectionsAPIService.json, MediaType.INSTANCE.get(HttpConstants.ContentTypes.JSON))).baseUrl(BASE_URL).build().create(MapBoxDirectionsAPI.class);
    }

    public final void getRoute(@NotNull String modeOfTravel, @NotNull EGLatLng origin, @NotNull EGLatLng destination, @NotNull Function1<? super NavigationResponse, Unit> onResponse) {
        Intrinsics.checkNotNullParameter(modeOfTravel, "modeOfTravel");
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(onResponse, "onResponse");
        getMapBoxDirectionsAPI().getRoute(modeOfTravel, String.valueOf(origin.getLongitude()), String.valueOf(origin.getLatitude()), String.valueOf(destination.getLongitude()), String.valueOf(destination.getLatitude()), this.mapBoxAccessToken).enqueue(getMappedCallback(onResponse));
    }
}
