package com.p063eg.shareduicomponents.common.typeahead.googleplacesservice;

import com.expedia.android.maps.api.Bounds;
import com.expedia.destination.navigation.ScreenKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutFlexItemElement;
import com.google.android.libraries.places.api.model.AutocompletePrediction;
import com.google.android.libraries.places.api.model.AutocompleteSessionToken;
import com.google.android.libraries.places.api.model.PhotoMetadata;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.api.net.FetchResolvedPhotoUriRequest;
import com.google.android.libraries.places.api.net.PlacesClient;
import com.p063eg.shareduicomponents.common.typeahead.typeaheadservice.RegionNames;
import com.p063eg.shareduicomponents.common.typeahead.typeaheadservice.SuggestionV4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: GooglePlacesRemoteDataSource.kt */
@Metadata(m122959d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000 .2\u00020\u0001:\u0001.B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J2\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u0014H\u0086@¢\u0006\u0002\u0010\u0015J\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u0010\u0019J\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0018\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u0010\u0019J4\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u0006\u0010\u001f\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020!H\u0086@¢\u0006\u0002\u0010$J%\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020!H\u0000¢\u0006\u0002\b)J!\u0010*\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020,0\rH\u0001¢\u0006\u0002\b-R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t¨\u0006/"}, m122960d2 = {"Lcom/eg/shareduicomponents/common/typeahead/googleplacesservice/GooglePlacesRemoteDataSource;", "", "client", "Lcom/google/android/libraries/places/api/net/PlacesClient;", "<init>", "(Lcom/google/android/libraries/places/api/net/PlacesClient;)V", "token", "Lcom/google/android/libraries/places/api/model/AutocompleteSessionToken;", "getToken", "()Lcom/google/android/libraries/places/api/model/AutocompleteSessionToken;", "token$delegate", "Lkotlin/Lazy;", "getGooglePlacesSuggestions", "", "Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/SuggestionV4;", "query", "", "visibleBounds", "Lcom/expedia/android/maps/api/Bounds;", "excludeLodging", "", "(Ljava/lang/String;Lcom/expedia/android/maps/api/Bounds;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAutocompleteLocation", "Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/Coordinates;", ScreenKt.TRAVEL_GUIDE_ARGUMENT_NAME, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPlaceDetails", "Lcom/google/android/libraries/places/api/model/Place;", "getPhotosUriFromPlace", "", "Landroid/net/Uri;", "place", "maxUrisToGenerate", "", LayoutFlexItemElement.JSON_PROPERTY_MAX_WIDTH, "maxHeight", "(Lcom/google/android/libraries/places/api/model/Place;IIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "buildPhotoRequest", "Lcom/google/android/libraries/places/api/net/FetchResolvedPhotoUriRequest;", "photoMetadata", "Lcom/google/android/libraries/places/api/model/PhotoMetadata;", "buildPhotoRequest$common_productionRelease", "mapPredictionsToSuggestions", "predictions", "Lcom/google/android/libraries/places/api/model/AutocompletePrediction;", "mapPredictionsToSuggestions$common_productionRelease", "Companion", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes18.dex */
public final class GooglePlacesRemoteDataSource {
    public static final int MAX_PHOTO_URIS_TO_GENERATE = 5;

    @NotNull
    private final PlacesClient client;

    /* renamed from: token$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy token;
    public static final int $stable = 8;

    /* compiled from: GooglePlacesRemoteDataSource.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.typeahead.googleplacesservice.GooglePlacesRemoteDataSource", m123675f = "GooglePlacesRemoteDataSource.kt", m123676l = {74}, m123677m = "getAutocompleteLocation")
    /* renamed from: com.eg.shareduicomponents.common.typeahead.googleplacesservice.GooglePlacesRemoteDataSource$getAutocompleteLocation$1 */
    public static final class C91091 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C91091(Continuation<? super C91091> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GooglePlacesRemoteDataSource.this.getAutocompleteLocation(null, this);
        }
    }

    /* compiled from: GooglePlacesRemoteDataSource.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.typeahead.googleplacesservice.GooglePlacesRemoteDataSource", m123675f = "GooglePlacesRemoteDataSource.kt", m123676l = {54}, m123677m = "getGooglePlacesSuggestions")
    /* renamed from: com.eg.shareduicomponents.common.typeahead.googleplacesservice.GooglePlacesRemoteDataSource$getGooglePlacesSuggestions$1 */
    public static final class C91101 extends ContinuationImpl {
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C91101(Continuation<? super C91101> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GooglePlacesRemoteDataSource.this.getGooglePlacesSuggestions(null, null, false, this);
        }
    }

    /* compiled from: GooglePlacesRemoteDataSource.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.typeahead.googleplacesservice.GooglePlacesRemoteDataSource", m123675f = "GooglePlacesRemoteDataSource.kt", m123676l = {106}, m123677m = "getPhotosUriFromPlace")
    /* renamed from: com.eg.shareduicomponents.common.typeahead.googleplacesservice.GooglePlacesRemoteDataSource$getPhotosUriFromPlace$1 */
    public static final class C91111 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C91111(Continuation<? super C91111> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GooglePlacesRemoteDataSource.this.getPhotosUriFromPlace(null, 0, 0, 0, this);
        }
    }

    /* compiled from: GooglePlacesRemoteDataSource.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.typeahead.googleplacesservice.GooglePlacesRemoteDataSource", m123675f = "GooglePlacesRemoteDataSource.kt", m123676l = {90}, m123677m = "getPlaceDetails")
    /* renamed from: com.eg.shareduicomponents.common.typeahead.googleplacesservice.GooglePlacesRemoteDataSource$getPlaceDetails$1 */
    public static final class C91121 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C91121(Continuation<? super C91121> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GooglePlacesRemoteDataSource.this.getPlaceDetails(null, this);
        }
    }

    public GooglePlacesRemoteDataSource(@NotNull PlacesClient client) {
        Intrinsics.checkNotNullParameter(client, "client");
        this.client = client;
        this.token = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.eg.shareduicomponents.common.typeahead.googleplacesservice.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AutocompleteSessionToken.newInstance();
            }
        });
    }

    public static /* synthetic */ Object getGooglePlacesSuggestions$default(GooglePlacesRemoteDataSource googlePlacesRemoteDataSource, String str, Bounds bounds, boolean z14, Continuation continuation, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            bounds = null;
        }
        if ((i14 & 4) != 0) {
            z14 = false;
        }
        return googlePlacesRemoteDataSource.getGooglePlacesSuggestions(str, bounds, z14, continuation);
    }

    private final AutocompleteSessionToken getToken() {
        Object value = this.token.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (AutocompleteSessionToken) value;
    }

    @NotNull
    public final FetchResolvedPhotoUriRequest buildPhotoRequest$common_productionRelease(@NotNull PhotoMetadata photoMetadata, int maxWidth, int maxHeight) {
        Intrinsics.checkNotNullParameter(photoMetadata, "photoMetadata");
        FetchResolvedPhotoUriRequest fetchResolvedPhotoUriRequestBuild = FetchResolvedPhotoUriRequest.builder(photoMetadata).setMaxWidth(Integer.valueOf(maxWidth)).setMaxHeight(Integer.valueOf(maxHeight)).build();
        Intrinsics.checkNotNullExpressionValue(fetchResolvedPhotoUriRequestBuild, "build(...)");
        return fetchResolvedPhotoUriRequestBuild;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getAutocompleteLocation(@org.jetbrains.annotations.NotNull java.lang.String r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.p063eg.shareduicomponents.common.typeahead.typeaheadservice.Coordinates> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.p063eg.shareduicomponents.common.typeahead.googleplacesservice.GooglePlacesRemoteDataSource.C91091
            if (r0 == 0) goto L13
            r0 = r7
            com.eg.shareduicomponents.common.typeahead.googleplacesservice.GooglePlacesRemoteDataSource$getAutocompleteLocation$1 r0 = (com.p063eg.shareduicomponents.common.typeahead.googleplacesservice.GooglePlacesRemoteDataSource.C91091) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.eg.shareduicomponents.common.typeahead.googleplacesservice.GooglePlacesRemoteDataSource$getAutocompleteLocation$1 r0 = new com.eg.shareduicomponents.common.typeahead.googleplacesservice.GooglePlacesRemoteDataSource$getAutocompleteLocation$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L32
            if (r2 != r4) goto L2a
            kotlin.ResultKt.m122984b(r7)     // Catch: java.lang.Exception -> L7d
            goto L5f
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            kotlin.ResultKt.m122984b(r7)
            com.google.android.libraries.places.api.model.Place$Field r7 = com.google.android.libraries.places.api.model.Place.Field.LOCATION
            java.util.List r7 = kotlin.collections.C41062e.m123518e(r7)
            com.google.android.libraries.places.api.net.FetchPlaceRequest$Builder r6 = com.google.android.libraries.places.api.net.FetchPlaceRequest.builder(r6, r7)
            com.google.android.libraries.places.api.model.AutocompleteSessionToken r7 = r5.getToken()
            com.google.android.libraries.places.api.net.FetchPlaceRequest$Builder r6 = r6.setSessionToken(r7)
            com.google.android.libraries.places.api.net.FetchPlaceRequest r6 = r6.build()
            com.google.android.libraries.places.api.net.PlacesClient r5 = r5.client     // Catch: java.lang.Exception -> L7d
            com.google.android.gms.tasks.Task r5 = r5.fetchPlace(r6)     // Catch: java.lang.Exception -> L7d
            java.lang.String r6 = "fetchPlace(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r6)     // Catch: java.lang.Exception -> L7d
            r0.label = r4     // Catch: java.lang.Exception -> L7d
            java.lang.Object r7 = jw3.C38404b.m114892b(r5, r0)     // Catch: java.lang.Exception -> L7d
            if (r7 != r1) goto L5f
            return r1
        L5f:
            com.google.android.libraries.places.api.net.FetchPlaceResponse r7 = (com.google.android.libraries.places.api.net.FetchPlaceResponse) r7     // Catch: java.lang.Exception -> L7d
            com.google.android.libraries.places.api.model.Place r5 = r7.getPlace()     // Catch: java.lang.Exception -> L7d
            com.google.android.gms.maps.model.LatLng r5 = r5.getLocation()     // Catch: java.lang.Exception -> L7d
            if (r5 == 0) goto L7d
            com.eg.shareduicomponents.common.typeahead.typeaheadservice.Coordinates r6 = new com.eg.shareduicomponents.common.typeahead.typeaheadservice.Coordinates     // Catch: java.lang.Exception -> L7d
            double r0 = r5.latitude     // Catch: java.lang.Exception -> L7d
            java.lang.String r7 = java.lang.String.valueOf(r0)     // Catch: java.lang.Exception -> L7d
            double r0 = r5.longitude     // Catch: java.lang.Exception -> L7d
            java.lang.String r5 = java.lang.String.valueOf(r0)     // Catch: java.lang.Exception -> L7d
            r6.<init>(r7, r5)     // Catch: java.lang.Exception -> L7d
            return r6
        L7d:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.shareduicomponents.common.typeahead.googleplacesservice.GooglePlacesRemoteDataSource.getAutocompleteLocation(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getGooglePlacesSuggestions(@org.jetbrains.annotations.NotNull java.lang.String r9, com.expedia.android.maps.api.Bounds r10, boolean r11, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.util.List<com.p063eg.shareduicomponents.common.typeahead.typeaheadservice.SuggestionV4>> r12) {
        /*
            r8 = this;
            boolean r0 = r12 instanceof com.p063eg.shareduicomponents.common.typeahead.googleplacesservice.GooglePlacesRemoteDataSource.C91101
            if (r0 == 0) goto L13
            r0 = r12
            com.eg.shareduicomponents.common.typeahead.googleplacesservice.GooglePlacesRemoteDataSource$getGooglePlacesSuggestions$1 r0 = (com.p063eg.shareduicomponents.common.typeahead.googleplacesservice.GooglePlacesRemoteDataSource.C91101) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.eg.shareduicomponents.common.typeahead.googleplacesservice.GooglePlacesRemoteDataSource$getGooglePlacesSuggestions$1 r0 = new com.eg.shareduicomponents.common.typeahead.googleplacesservice.GooglePlacesRemoteDataSource$getGooglePlacesSuggestions$1
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            boolean r11 = r0.Z$0
            java.lang.Object r8 = r0.L$0
            com.eg.shareduicomponents.common.typeahead.googleplacesservice.GooglePlacesRemoteDataSource r8 = (com.p063eg.shareduicomponents.common.typeahead.googleplacesservice.GooglePlacesRemoteDataSource) r8
            kotlin.ResultKt.m122984b(r12)     // Catch: java.lang.Exception -> Ld7
            goto L99
        L2f:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L37:
            kotlin.ResultKt.m122984b(r12)
            com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest$Builder r12 = com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest.builder()
            com.google.android.libraries.places.api.model.AutocompleteSessionToken r2 = r8.getToken()
            com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest$Builder r12 = r12.setSessionToken(r2)
            com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest$Builder r9 = r12.setQuery(r9)
            if (r10 == 0) goto L7d
            com.google.android.gms.maps.model.LatLng r12 = new com.google.android.gms.maps.model.LatLng
            com.expedia.android.maps.api.EGLatLng r2 = r10.getSouthwest()
            double r4 = r2.getLatitude()
            com.expedia.android.maps.api.EGLatLng r2 = r10.getSouthwest()
            double r6 = r2.getLongitude()
            r12.<init>(r4, r6)
            com.google.android.gms.maps.model.LatLng r2 = new com.google.android.gms.maps.model.LatLng
            com.expedia.android.maps.api.EGLatLng r4 = r10.getNortheast()
            double r4 = r4.getLatitude()
            com.expedia.android.maps.api.EGLatLng r10 = r10.getNortheast()
            double r6 = r10.getLongitude()
            r2.<init>(r4, r6)
            com.google.android.libraries.places.api.model.RectangularBounds r10 = com.google.android.libraries.places.api.model.RectangularBounds.newInstance(r12, r2)
            r9.setLocationBias(r10)
        L7d:
            com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest r9 = r9.build()
            com.google.android.libraries.places.api.net.PlacesClient r10 = r8.client     // Catch: java.lang.Exception -> Ld7
            com.google.android.gms.tasks.Task r9 = r10.findAutocompletePredictions(r9)     // Catch: java.lang.Exception -> Ld7
            java.lang.String r10 = "findAutocompletePredictions(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r10)     // Catch: java.lang.Exception -> Ld7
            r0.L$0 = r8     // Catch: java.lang.Exception -> Ld7
            r0.Z$0 = r11     // Catch: java.lang.Exception -> Ld7
            r0.label = r3     // Catch: java.lang.Exception -> Ld7
            java.lang.Object r12 = jw3.C38404b.m114892b(r9, r0)     // Catch: java.lang.Exception -> Ld7
            if (r12 != r1) goto L99
            return r1
        L99:
            com.google.android.libraries.places.api.net.FindAutocompletePredictionsResponse r12 = (com.google.android.libraries.places.api.net.FindAutocompletePredictionsResponse) r12     // Catch: java.lang.Exception -> Ld7
            java.util.List r9 = r12.getAutocompletePredictions()     // Catch: java.lang.Exception -> Ld7
            if (r11 == 0) goto Lcd
            kotlin.jvm.internal.Intrinsics.m123812g(r9)     // Catch: java.lang.Exception -> Ld7
            java.lang.Iterable r9 = (java.lang.Iterable) r9     // Catch: java.lang.Exception -> Ld7
            java.util.ArrayList r10 = new java.util.ArrayList     // Catch: java.lang.Exception -> Ld7
            r10.<init>()     // Catch: java.lang.Exception -> Ld7
            java.util.Iterator r9 = r9.iterator()     // Catch: java.lang.Exception -> Ld7
        Laf:
            boolean r11 = r9.hasNext()     // Catch: java.lang.Exception -> Ld7
            if (r11 == 0) goto Lcc
            java.lang.Object r11 = r9.next()     // Catch: java.lang.Exception -> Ld7
            r12 = r11
            com.google.android.libraries.places.api.model.AutocompletePrediction r12 = (com.google.android.libraries.places.api.model.AutocompletePrediction) r12     // Catch: java.lang.Exception -> Ld7
            java.util.List r12 = r12.getTypes()     // Catch: java.lang.Exception -> Ld7
            java.lang.String r0 = "lodging"
            boolean r12 = r12.contains(r0)     // Catch: java.lang.Exception -> Ld7
            if (r12 != 0) goto Laf
            r10.add(r11)     // Catch: java.lang.Exception -> Ld7
            goto Laf
        Lcc:
            r9 = r10
        Lcd:
            java.lang.String r10 = "let(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r10)     // Catch: java.lang.Exception -> Ld7
            java.util.List r8 = r8.mapPredictionsToSuggestions$common_productionRelease(r9)     // Catch: java.lang.Exception -> Ld7
            return r8
        Ld7:
            java.util.List r8 = kotlin.collections.C41063f.m123527n()
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.shareduicomponents.common.typeahead.googleplacesservice.GooglePlacesRemoteDataSource.getGooglePlacesSuggestions(java.lang.String, com.expedia.android.maps.api.Bounds, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x009f A[Catch: Exception -> 0x0039, TRY_LEAVE, TryCatch #1 {Exception -> 0x0039, blocks: (B:12:0x0035, B:30:0x0097, B:32:0x009f), top: B:41:0x0035 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0094 -> B:30:0x0097). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getPhotosUriFromPlace(@org.jetbrains.annotations.NotNull com.google.android.libraries.places.api.model.Place r6, int r7, int r8, int r9, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.util.List<android.net.Uri>> r10) {
        /*
            r5 = this;
            boolean r0 = r10 instanceof com.p063eg.shareduicomponents.common.typeahead.googleplacesservice.GooglePlacesRemoteDataSource.C91111
            if (r0 == 0) goto L13
            r0 = r10
            com.eg.shareduicomponents.common.typeahead.googleplacesservice.GooglePlacesRemoteDataSource$getPhotosUriFromPlace$1 r0 = (com.p063eg.shareduicomponents.common.typeahead.googleplacesservice.GooglePlacesRemoteDataSource.C91111) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.eg.shareduicomponents.common.typeahead.googleplacesservice.GooglePlacesRemoteDataSource$getPhotosUriFromPlace$1 r0 = new com.eg.shareduicomponents.common.typeahead.googleplacesservice.GooglePlacesRemoteDataSource$getPhotosUriFromPlace$1
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L44
            if (r2 != r3) goto L3c
            int r5 = r0.I$1
            int r6 = r0.I$0
            java.lang.Object r7 = r0.L$2
            java.util.Iterator r7 = (java.util.Iterator) r7
            java.lang.Object r8 = r0.L$1
            java.util.List r8 = (java.util.List) r8
            java.lang.Object r9 = r0.L$0
            com.eg.shareduicomponents.common.typeahead.googleplacesservice.GooglePlacesRemoteDataSource r9 = (com.p063eg.shareduicomponents.common.typeahead.googleplacesservice.GooglePlacesRemoteDataSource) r9
            kotlin.ResultKt.m122984b(r10)     // Catch: java.lang.Exception -> L39
            goto L97
        L39:
            r10 = move-exception
            goto Lae
        L3c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L44:
            kotlin.ResultKt.m122984b(r10)
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.util.List r6 = r6.getPhotoMetadatas()
            if (r6 == 0) goto Lb3
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.List r6 = kotlin.collections.CollectionsKt.m123336i1(r6, r7)
            if (r6 == 0) goto Lb3
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
            r7 = r6
            r6 = r8
            r8 = r10
        L63:
            boolean r10 = r7.hasNext()
            if (r10 == 0) goto Lb2
            java.lang.Object r10 = r7.next()
            com.google.android.libraries.places.api.model.PhotoMetadata r10 = (com.google.android.libraries.places.api.model.PhotoMetadata) r10
            kotlin.jvm.internal.Intrinsics.m123812g(r10)
            com.google.android.libraries.places.api.net.FetchResolvedPhotoUriRequest r10 = r5.buildPhotoRequest$common_productionRelease(r10, r6, r9)
            com.google.android.libraries.places.api.net.PlacesClient r2 = r5.client     // Catch: java.lang.Exception -> Laa
            com.google.android.gms.tasks.Task r10 = r2.fetchResolvedPhotoUri(r10)     // Catch: java.lang.Exception -> Laa
            java.lang.String r2 = "fetchResolvedPhotoUri(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r2)     // Catch: java.lang.Exception -> Laa
            r0.L$0 = r5     // Catch: java.lang.Exception -> Laa
            r0.L$1 = r8     // Catch: java.lang.Exception -> Laa
            r0.L$2 = r7     // Catch: java.lang.Exception -> Laa
            r0.I$0 = r6     // Catch: java.lang.Exception -> Laa
            r0.I$1 = r9     // Catch: java.lang.Exception -> Laa
            r0.label = r3     // Catch: java.lang.Exception -> Laa
            java.lang.Object r10 = jw3.C38404b.m114892b(r10, r0)     // Catch: java.lang.Exception -> Laa
            if (r10 != r1) goto L94
            return r1
        L94:
            r4 = r9
            r9 = r5
            r5 = r4
        L97:
            com.google.android.libraries.places.api.net.FetchResolvedPhotoUriResponse r10 = (com.google.android.libraries.places.api.net.FetchResolvedPhotoUriResponse) r10     // Catch: java.lang.Exception -> L39
            android.net.Uri r10 = r10.getUri()     // Catch: java.lang.Exception -> L39
            if (r10 == 0) goto La6
            boolean r10 = r8.add(r10)     // Catch: java.lang.Exception -> L39
            kotlin.coroutines.jvm.internal.Boxing.m123669a(r10)     // Catch: java.lang.Exception -> L39
        La6:
            r4 = r9
            r9 = r5
            r5 = r4
            goto L63
        Laa:
            r10 = move-exception
            r4 = r9
            r9 = r5
            r5 = r4
        Lae:
            r10.printStackTrace()
            goto La6
        Lb2:
            return r8
        Lb3:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.shareduicomponents.common.typeahead.googleplacesservice.GooglePlacesRemoteDataSource.getPhotosUriFromPlace(com.google.android.libraries.places.api.model.Place, int, int, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getPlaceDetails(@org.jetbrains.annotations.NotNull java.lang.String r12, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.google.android.libraries.places.api.model.Place> r13) {
        /*
            r11 = this;
            boolean r0 = r13 instanceof com.p063eg.shareduicomponents.common.typeahead.googleplacesservice.GooglePlacesRemoteDataSource.C91121
            if (r0 == 0) goto L13
            r0 = r13
            com.eg.shareduicomponents.common.typeahead.googleplacesservice.GooglePlacesRemoteDataSource$getPlaceDetails$1 r0 = (com.p063eg.shareduicomponents.common.typeahead.googleplacesservice.GooglePlacesRemoteDataSource.C91121) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.eg.shareduicomponents.common.typeahead.googleplacesservice.GooglePlacesRemoteDataSource$getPlaceDetails$1 r0 = new com.eg.shareduicomponents.common.typeahead.googleplacesservice.GooglePlacesRemoteDataSource$getPlaceDetails$1
            r0.<init>(r13)
        L18:
            java.lang.Object r13 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.m122984b(r13)     // Catch: java.lang.Exception -> L69
            goto L62
        L29:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L31:
            kotlin.ResultKt.m122984b(r13)
            com.google.android.libraries.places.api.model.Place$Field r4 = com.google.android.libraries.places.api.model.Place.Field.DISPLAY_NAME
            com.google.android.libraries.places.api.model.Place$Field r5 = com.google.android.libraries.places.api.model.Place.Field.PRIMARY_TYPE_DISPLAY_NAME
            com.google.android.libraries.places.api.model.Place$Field r6 = com.google.android.libraries.places.api.model.Place.Field.RATING
            com.google.android.libraries.places.api.model.Place$Field r7 = com.google.android.libraries.places.api.model.Place.Field.USER_RATING_COUNT
            com.google.android.libraries.places.api.model.Place$Field r8 = com.google.android.libraries.places.api.model.Place.Field.PRICE_LEVEL
            com.google.android.libraries.places.api.model.Place$Field r9 = com.google.android.libraries.places.api.model.Place.Field.OPENING_HOURS
            com.google.android.libraries.places.api.model.Place$Field r10 = com.google.android.libraries.places.api.model.Place.Field.PHOTO_METADATAS
            com.google.android.libraries.places.api.model.Place$Field[] r13 = new com.google.android.libraries.places.api.model.Place.Field[]{r4, r5, r6, r7, r8, r9, r10}
            java.util.List r13 = kotlin.collections.C41063f.m123530q(r13)
            com.google.android.libraries.places.api.net.FetchPlaceRequest r12 = com.google.android.libraries.places.api.net.FetchPlaceRequest.newInstance(r12, r13)
            com.google.android.libraries.places.api.net.PlacesClient r11 = r11.client     // Catch: java.lang.Exception -> L69
            com.google.android.gms.tasks.Task r11 = r11.fetchPlace(r12)     // Catch: java.lang.Exception -> L69
            java.lang.String r12 = "fetchPlace(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r11, r12)     // Catch: java.lang.Exception -> L69
            r0.label = r3     // Catch: java.lang.Exception -> L69
            java.lang.Object r13 = jw3.C38404b.m114892b(r11, r0)     // Catch: java.lang.Exception -> L69
            if (r13 != r1) goto L62
            return r1
        L62:
            com.google.android.libraries.places.api.net.FetchPlaceResponse r13 = (com.google.android.libraries.places.api.net.FetchPlaceResponse) r13     // Catch: java.lang.Exception -> L69
            com.google.android.libraries.places.api.model.Place r11 = r13.getPlace()     // Catch: java.lang.Exception -> L69
            return r11
        L69:
            r11 = 0
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p063eg.shareduicomponents.common.typeahead.googleplacesservice.GooglePlacesRemoteDataSource.getPlaceDetails(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @NotNull
    public final List<SuggestionV4> mapPredictionsToSuggestions$common_productionRelease(@NotNull List<? extends AutocompletePrediction> predictions) {
        Intrinsics.checkNotNullParameter(predictions, "predictions");
        List<? extends AutocompletePrediction> list = predictions;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        for (AutocompletePrediction autocompletePrediction : list) {
            String string = autocompletePrediction.getFullText(null).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            String string2 = autocompletePrediction.getPrimaryText(null).toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            String string3 = autocompletePrediction.getSecondaryText(null).toString();
            Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
            RegionNames regionNames = new RegionNames(string, string, string2, null, string2, string3);
            Integer distanceMeters = autocompletePrediction.getDistanceMeters();
            int iIntValue = distanceMeters != null ? distanceMeters.intValue() : 0;
            String placeId = autocompletePrediction.getPlaceId();
            Intrinsics.checkNotNullExpressionValue(placeId, "getPlaceId(...)");
            String placeId2 = autocompletePrediction.getPlaceId();
            Intrinsics.checkNotNullExpressionValue(placeId2, "getPlaceId(...)");
            List<Place.Type> placeTypes = autocompletePrediction.getPlaceTypes();
            Intrinsics.checkNotNullExpressionValue(placeTypes, "getPlaceTypes(...)");
            List<Place.Type> list2 = placeTypes;
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList2.add(((Place.Type) it.next()).name());
            }
            arrayList.add(new SuggestionV4(null, null, "", null, regionNames, null, null, null, Boolean.FALSE, null, null, null, null, null, new GooglePrediction(string2, iIntValue, placeId, placeId2, arrayList2), null, 40968, null));
        }
        return arrayList;
    }
}
