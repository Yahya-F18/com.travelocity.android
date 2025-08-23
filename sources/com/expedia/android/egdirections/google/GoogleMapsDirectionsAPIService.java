package com.expedia.android.egdirections.google;

import com.expedia.android.egdirections.NavigationResponse;
import com.expedia.android.egdirections.NavigationRoute;
import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.api.EGLatLng;
import com.google.android.gms.maps.model.LatLng;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import io.ably.lib.http.HttpConstants;
import java.util.ArrayList;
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
import vp3.C78203a;

/* compiled from: GoogleMapsDirectionsAPIService.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u0000  2\u00020\u0001:\u0001 B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000f\u001a\u00020\u0002*\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J9\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u000e2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001f\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006!"}, m122960d2 = {"Lcom/expedia/android/egdirections/google/GoogleMapsDirectionsAPIService;", "", "", "googleMapsAccessToken", "<init>", "(Ljava/lang/String;)V", "Lkotlin/Function1;", "Lcom/expedia/android/egdirections/NavigationResponse;", "", "onResponse", "Lretrofit2/Callback;", "Lcom/expedia/android/egdirections/google/GoogleMapsDirectionsAPIResponse;", "getMappedCallback", "(Lkotlin/jvm/functions/Function1;)Lretrofit2/Callback;", "Lcom/expedia/android/maps/api/EGLatLng;", "toParam", "(Lcom/expedia/android/maps/api/EGLatLng;)Ljava/lang/String;", "modeOfTravel", "origin", "destination", "getRoute", "(Ljava/lang/String;Lcom/expedia/android/maps/api/EGLatLng;Lcom/expedia/android/maps/api/EGLatLng;Lkotlin/jvm/functions/Function1;)V", "Ljava/lang/String;", "Lsw3/b;", TypeaheadConstants.RESPONSE_FORMAT, "Lsw3/b;", "Lcom/expedia/android/egdirections/google/GoogleMapsDirectionsAPI;", "googleMapsDirectionsAPI$delegate", "Lkotlin/Lazy;", "getGoogleMapsDirectionsAPI", "()Lcom/expedia/android/egdirections/google/GoogleMapsDirectionsAPI;", "googleMapsDirectionsAPI", "Companion", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class GoogleMapsDirectionsAPIService {

    @NotNull
    private static final String BASE_URL = "https://maps.googleapis.com/";

    @NotNull
    private final String googleMapsAccessToken;

    /* renamed from: googleMapsDirectionsAPI$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy googleMapsDirectionsAPI;

    @NotNull
    private final AbstractC70099b json;
    public static final int $stable = 8;

    public GoogleMapsDirectionsAPIService(@NotNull String googleMapsAccessToken) {
        Intrinsics.checkNotNullParameter(googleMapsAccessToken, "googleMapsAccessToken");
        this.googleMapsAccessToken = googleMapsAccessToken;
        this.json = C70127v.m218836b(null, new Function1() { // from class: com.expedia.android.egdirections.google.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GoogleMapsDirectionsAPIService.json$lambda$0((C70105e) obj);
            }
        }, 1, null);
        this.googleMapsDirectionsAPI = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.android.egdirections.google.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return GoogleMapsDirectionsAPIService.googleMapsDirectionsAPI_delegate$lambda$1(this.f46732d);
            }
        });
    }

    private final GoogleMapsDirectionsAPI getGoogleMapsDirectionsAPI() {
        Object value = this.googleMapsDirectionsAPI.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (GoogleMapsDirectionsAPI) value;
    }

    private final Callback<GoogleMapsDirectionsAPIResponse> getMappedCallback(final Function1<? super NavigationResponse, Unit> onResponse) {
        return new Callback<GoogleMapsDirectionsAPIResponse>() { // from class: com.expedia.android.egdirections.google.GoogleMapsDirectionsAPIService.getMappedCallback.1
            @Override // retrofit2.Callback
            public void onFailure(Call<GoogleMapsDirectionsAPIResponse> call, Throwable throwable) {
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                onResponse.invoke(new NavigationResponse.Error(throwable));
            }

            @Override // retrofit2.Callback
            public void onResponse(Call<GoogleMapsDirectionsAPIResponse> call, Response<GoogleMapsDirectionsAPIResponse> response) {
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(response, "response");
                try {
                    GoogleMapsDirectionsAPIResponse googleMapsDirectionsAPIResponseBody = response.body();
                    Intrinsics.m123813h(googleMapsDirectionsAPIResponseBody, "null cannot be cast to non-null type com.expedia.android.egdirections.google.GoogleMapsDirectionsAPIResponse");
                    GoogleMapsDirectionsAPIResponse googleMapsDirectionsAPIResponse = googleMapsDirectionsAPIResponseBody;
                    List<LatLng> listM245628a = C78203a.m245628a(googleMapsDirectionsAPIResponse.getRoutes().get(0).getOverviewPolyline().getPoints());
                    Intrinsics.checkNotNullExpressionValue(listM245628a, "decode(...)");
                    List<LatLng> list = listM245628a;
                    ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
                    for (LatLng latLng : list) {
                        arrayList.add(new EGLatLng(latLng.latitude, latLng.longitude));
                    }
                    onResponse.invoke(new NavigationResponse.Success(new NavigationRoute(arrayList, googleMapsDirectionsAPIResponse.getRoutes().get(0).getLegs().get(0).getDuration().getValue())));
                } catch (Exception e14) {
                    onResponse.invoke(new NavigationResponse.Error(e14));
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GoogleMapsDirectionsAPI googleMapsDirectionsAPI_delegate$lambda$1(GoogleMapsDirectionsAPIService googleMapsDirectionsAPIService) {
        return (GoogleMapsDirectionsAPI) new Retrofit.Builder().addConverterFactory(C76244c.m238852a(googleMapsDirectionsAPIService.json, MediaType.INSTANCE.get(HttpConstants.ContentTypes.JSON))).baseUrl(BASE_URL).build().create(GoogleMapsDirectionsAPI.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(C70105e Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.m218767e(true);
        Json.m218766d(true);
        Json.m218765c(true);
        return Unit.f159932a;
    }

    private final String toParam(EGLatLng eGLatLng) {
        return eGLatLng.getLatitude() + "," + eGLatLng.getLongitude();
    }

    public final void getRoute(@NotNull String modeOfTravel, @NotNull EGLatLng origin, @NotNull EGLatLng destination, @NotNull Function1<? super NavigationResponse, Unit> onResponse) {
        Intrinsics.checkNotNullParameter(modeOfTravel, "modeOfTravel");
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(onResponse, "onResponse");
        getGoogleMapsDirectionsAPI().getRoute(modeOfTravel, toParam(origin), toParam(destination), this.googleMapsAccessToken).enqueue(getMappedCallback(onResponse));
    }
}
