package qp2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.libraries.places.api.net.PlacesClient;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: GooglePlacesRemoteDataSource.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lqp2/d;", "", "Lcom/google/android/libraries/places/api/net/PlacesClient;", "client", "Lqp2/c;", "googlePlacesMapper", "<init>", "(Lcom/google/android/libraries/places/api/net/PlacesClient;Lqp2/c;)V", "", "query", "", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/SuggestionV4;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/google/android/libraries/places/api/net/PlacesClient;", "b", "Lqp2/c;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qp2.d */
/* loaded from: classes2.dex */
public final class C62890d {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final PlacesClient client;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C62889c googlePlacesMapper;

    /* compiled from: GooglePlacesRemoteDataSource.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.searchtools.forms.internal.googleplacesservice.GooglePlacesRemoteDataSource", m123675f = "GooglePlacesRemoteDataSource.kt", m123676l = {22}, m123677m = "getGooglePlacesSuggestions")
    /* renamed from: qp2.d$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public Object f250861d;

        /* renamed from: e */
        public /* synthetic */ Object f250862e;

        /* renamed from: g */
        public int f250864g;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f250862e = obj;
            this.f250864g |= Integer.MIN_VALUE;
            return C62890d.this.m195809a(null, this);
        }
    }

    public C62890d(@NotNull PlacesClient client, @NotNull C62889c googlePlacesMapper) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(googlePlacesMapper, "googlePlacesMapper");
        this.client = client;
        this.googlePlacesMapper = googlePlacesMapper;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m195809a(@org.jetbrains.annotations.NotNull java.lang.String r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.util.List<com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.SuggestionV4>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof qp2.C62890d.a
            if (r0 == 0) goto L13
            r0 = r6
            qp2.d$a r0 = (qp2.C62890d.a) r0
            int r1 = r0.f250864g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f250864g = r1
            goto L18
        L13:
            qp2.d$a r0 = new qp2.d$a
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f250862e
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f250864g
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r4 = r0.f250861d
            qp2.d r4 = (qp2.C62890d) r4
            kotlin.ResultKt.m122984b(r6)     // Catch: java.lang.Exception -> L76
            goto L64
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            kotlin.ResultKt.m122984b(r6)
            com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest$Builder r6 = com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest.builder()
            qp2.b r2 = qp2.C62888b.f250853a
            com.google.android.libraries.places.api.model.AutocompleteSessionToken r2 = r2.m195806d()
            com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest$Builder r6 = r6.setSessionToken(r2)
            com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest$Builder r5 = r6.setQuery(r5)
            com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest r5 = r5.build()
            com.google.android.libraries.places.api.net.PlacesClient r6 = r4.client     // Catch: java.lang.Exception -> L76
            com.google.android.gms.tasks.Task r5 = r6.findAutocompletePredictions(r5)     // Catch: java.lang.Exception -> L76
            java.lang.String r6 = "findAutocompletePredictions(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r6)     // Catch: java.lang.Exception -> L76
            r0.f250861d = r4     // Catch: java.lang.Exception -> L76
            r0.f250864g = r3     // Catch: java.lang.Exception -> L76
            java.lang.Object r6 = jw3.C38404b.m114892b(r5, r0)     // Catch: java.lang.Exception -> L76
            if (r6 != r1) goto L64
            return r1
        L64:
            com.google.android.libraries.places.api.net.FindAutocompletePredictionsResponse r6 = (com.google.android.libraries.places.api.net.FindAutocompletePredictionsResponse) r6     // Catch: java.lang.Exception -> L76
            java.util.List r5 = r6.getAutocompletePredictions()     // Catch: java.lang.Exception -> L76
            java.lang.String r6 = "getAutocompletePredictions(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r6)     // Catch: java.lang.Exception -> L76
            qp2.c r4 = r4.googlePlacesMapper     // Catch: java.lang.Exception -> L76
            java.util.List r4 = r4.m195808a(r5)     // Catch: java.lang.Exception -> L76
            return r4
        L76:
            java.util.List r4 = kotlin.collections.C41063f.m123527n()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: qp2.C62890d.m195809a(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
