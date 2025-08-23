package com.expedia.bookings.engagement.google;

import com.expedia.bookings.androidcommon.utils.UriProvider;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.engagement.google.images.GoogleEngageImageInformationRetriever;
import com.expedia.bookings.engagement.google.telemetry.GoogleEngageComponent;
import com.expedia.bookings.engagement.google.telemetry.GoogleEngageEventType;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.services.destination.DestinationTravelGuideQueryParams;
import com.expedia.bookings.services.destination.DestinationTravelGuideRemoteDataSource;
import com.expedia.bookings.utils.Constants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.TravelGuidePageContextInput;
import md0.bm2;
import md0.uf0;
import org.jetbrains.annotations.NotNull;

/* compiled from: GoogleEngageRepository.kt */
@Metadata(m122959d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 12\u00020\u0001:\u00011BA\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0082@¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aH\u0086@¢\u0006\u0004\b\u001b\u0010\u0014J\u001a\u0010\u001f\u001a\f\u0012\u0004\u0012\u00020\u001d0\u001cj\u0002`\u001eH\u0086@¢\u0006\u0004\b\u001f\u0010\u0014J\u0016\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001cH\u0086@¢\u0006\u0004\b!\u0010\u0014J(\u0010#\u001a\b\u0012\u0004\u0012\u00020 0\u001c2\u0010\u0010\"\u001a\f\u0012\u0004\u0012\u00020\u001d0\u001cj\u0002`\u001eH\u0086@¢\u0006\u0004\b#\u0010$J(\u0010&\u001a\b\u0012\u0004\u0012\u00020%0\u001c2\u0010\u0010\"\u001a\f\u0012\u0004\u0012\u00020\u001d0\u001cj\u0002`\u001eH\u0086@¢\u0006\u0004\b&\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010'R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010(R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010)R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010*R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010+R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010,R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010-R\u0014\u0010/\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100¨\u00062"}, m122960d2 = {"Lcom/expedia/bookings/engagement/google/GoogleEngageRepository;", "", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "endPointProvider", "Lcom/expedia/bookings/engagement/google/GoogleEngageMapper;", "googleEngageMapper", "Lcom/expedia/bookings/services/destination/DestinationTravelGuideRemoteDataSource;", "destinationTravelGuideRemoteDataSource", "Lcom/expedia/bookings/androidcommon/utils/UriProvider;", "uriProvider", "Lcom/expedia/bookings/engagement/google/images/GoogleEngageImageInformationRetriever;", "imageInformationRetriever", "Lcom/expedia/bookings/engagement/google/GoogleEngageSourceAttacher;", "sourceAttacher", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/server/EndpointProviderInterface;Lcom/expedia/bookings/engagement/google/GoogleEngageMapper;Lcom/expedia/bookings/services/destination/DestinationTravelGuideRemoteDataSource;Lcom/expedia/bookings/androidcommon/utils/UriProvider;Lcom/expedia/bookings/engagement/google/images/GoogleEngageImageInformationRetriever;Lcom/expedia/bookings/engagement/google/GoogleEngageSourceAttacher;)V", "Lbl3/j;", "buildSignInCardImage", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/bookings/engagement/google/telemetry/GoogleEngageEventType;", "errorEvent", "Lcom/expedia/bookings/engagement/google/GoogleEngageException;", "buildException", "(Lcom/expedia/bookings/engagement/google/telemetry/GoogleEngageEventType;)Lcom/expedia/bookings/engagement/google/GoogleEngageException;", "Lbl3/l;", "getSignInCardEntity", "", "Lwm/i$h;", "Lcom/expedia/bookings/engagement/google/RecommendationCards;", "getRecommendationCards", "Lbl3/i;", "getGenericFeaturedEntities", "recommendationCards", "mapToFeaturedEntities", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbl3/b;", "mapToArticleEntities", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "Lcom/expedia/bookings/engagement/google/GoogleEngageMapper;", "Lcom/expedia/bookings/services/destination/DestinationTravelGuideRemoteDataSource;", "Lcom/expedia/bookings/androidcommon/utils/UriProvider;", "Lcom/expedia/bookings/engagement/google/images/GoogleEngageImageInformationRetriever;", "Lcom/expedia/bookings/engagement/google/GoogleEngageSourceAttacher;", "Lcom/expedia/bookings/services/destination/DestinationTravelGuideQueryParams;", "travelGuidePersonalizedQueryParams", "Lcom/expedia/bookings/services/destination/DestinationTravelGuideQueryParams;", "Companion", "engagement_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class GoogleEngageRepository {

    @Deprecated
    @NotNull
    public static final String BRAND_SCHEME = "brand_scheme";

    @NotNull
    private final DestinationTravelGuideRemoteDataSource destinationTravelGuideRemoteDataSource;

    @NotNull
    private final EndpointProviderInterface endPointProvider;

    @NotNull
    private final GoogleEngageMapper googleEngageMapper;

    @NotNull
    private final GoogleEngageImageInformationRetriever imageInformationRetriever;

    @NotNull
    private final GoogleEngageSourceAttacher sourceAttacher;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final DestinationTravelGuideQueryParams travelGuidePersonalizedQueryParams;

    @NotNull
    private final UriProvider uriProvider;

    @NotNull
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: GoogleEngageRepository.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/engagement/google/GoogleEngageRepository$Companion;", "", "<init>", "()V", "BRAND_SCHEME", "", "engagement_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* compiled from: GoogleEngageRepository.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.bookings.engagement.google.GoogleEngageRepository", m123675f = "GoogleEngageRepository.kt", m123676l = {Constants.ITIN_WEBVIEW_REFRESH_ON_EXIT_CODE}, m123677m = "buildSignInCardImage")
    /* renamed from: com.expedia.bookings.engagement.google.GoogleEngageRepository$buildSignInCardImage$1 */
    public static final class C111911 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C111911(Continuation<? super C111911> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GoogleEngageRepository.this.buildSignInCardImage(this);
        }
    }

    /* compiled from: GoogleEngageRepository.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.bookings.engagement.google.GoogleEngageRepository", m123675f = "GoogleEngageRepository.kt", m123676l = {79, 80}, m123677m = "getGenericFeaturedEntities")
    /* renamed from: com.expedia.bookings.engagement.google.GoogleEngageRepository$getGenericFeaturedEntities$1 */
    public static final class C111921 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C111921(Continuation<? super C111921> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GoogleEngageRepository.this.getGenericFeaturedEntities(this);
        }
    }

    /* compiled from: GoogleEngageRepository.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.bookings.engagement.google.GoogleEngageRepository", m123675f = "GoogleEngageRepository.kt", m123676l = {73}, m123677m = "getRecommendationCards")
    /* renamed from: com.expedia.bookings.engagement.google.GoogleEngageRepository$getRecommendationCards$1 */
    public static final class C111931 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C111931(Continuation<? super C111931> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GoogleEngageRepository.this.getRecommendationCards(this);
        }
    }

    /* compiled from: GoogleEngageRepository.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.bookings.engagement.google.GoogleEngageRepository", m123675f = "GoogleEngageRepository.kt", m123676l = {52}, m123677m = "getSignInCardEntity")
    /* renamed from: com.expedia.bookings.engagement.google.GoogleEngageRepository$getSignInCardEntity$1 */
    public static final class C111941 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C111941(Continuation<? super C111941> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GoogleEngageRepository.this.getSignInCardEntity(this);
        }
    }

    /* compiled from: GoogleEngageRepository.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.bookings.engagement.google.GoogleEngageRepository", m123675f = "GoogleEngageRepository.kt", m123676l = {98}, m123677m = "mapToArticleEntities")
    /* renamed from: com.expedia.bookings.engagement.google.GoogleEngageRepository$mapToArticleEntities$1 */
    public static final class C111951 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C111951(Continuation<? super C111951> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GoogleEngageRepository.this.mapToArticleEntities(null, this);
        }
    }

    /* compiled from: GoogleEngageRepository.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.bookings.engagement.google.GoogleEngageRepository", m123675f = "GoogleEngageRepository.kt", m123676l = {87}, m123677m = "mapToFeaturedEntities")
    /* renamed from: com.expedia.bookings.engagement.google.GoogleEngageRepository$mapToFeaturedEntities$1 */
    public static final class C111961 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C111961(Continuation<? super C111961> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GoogleEngageRepository.this.mapToFeaturedEntities(null, this);
        }
    }

    public GoogleEngageRepository(@NotNull StringSource stringSource, @NotNull EndpointProviderInterface endPointProvider, @NotNull GoogleEngageMapper googleEngageMapper, @NotNull DestinationTravelGuideRemoteDataSource destinationTravelGuideRemoteDataSource, @NotNull UriProvider uriProvider, @NotNull GoogleEngageImageInformationRetriever imageInformationRetriever, @NotNull GoogleEngageSourceAttacher sourceAttacher) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(endPointProvider, "endPointProvider");
        Intrinsics.checkNotNullParameter(googleEngageMapper, "googleEngageMapper");
        Intrinsics.checkNotNullParameter(destinationTravelGuideRemoteDataSource, "destinationTravelGuideRemoteDataSource");
        Intrinsics.checkNotNullParameter(uriProvider, "uriProvider");
        Intrinsics.checkNotNullParameter(imageInformationRetriever, "imageInformationRetriever");
        Intrinsics.checkNotNullParameter(sourceAttacher, "sourceAttacher");
        this.stringSource = stringSource;
        this.endPointProvider = endPointProvider;
        this.googleEngageMapper = googleEngageMapper;
        this.destinationTravelGuideRemoteDataSource = destinationTravelGuideRemoteDataSource;
        this.uriProvider = uriProvider;
        this.imageInformationRetriever = imageInformationRetriever;
        this.sourceAttacher = sourceAttacher;
        this.travelGuidePersonalizedQueryParams = new DestinationTravelGuideQueryParams(uf0.f202204g, new TravelGuidePageContextInput(bm2.f188624j, null, 2, null));
    }

    private final GoogleEngageException buildException(GoogleEngageEventType errorEvent) {
        return new GoogleEngageException(errorEvent, GoogleEngageComponent.GoogleEngageRepository);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object buildSignInCardImage(kotlin.coroutines.Continuation<? super bl3.C6714j> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.expedia.bookings.engagement.google.GoogleEngageRepository.C111911
            if (r0 == 0) goto L13
            r0 = r6
            com.expedia.bookings.engagement.google.GoogleEngageRepository$buildSignInCardImage$1 r0 = (com.expedia.bookings.engagement.google.GoogleEngageRepository.C111911) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.bookings.engagement.google.GoogleEngageRepository$buildSignInCardImage$1 r0 = new com.expedia.bookings.engagement.google.GoogleEngageRepository$buildSignInCardImage$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3d
            if (r2 != r3) goto L35
            java.lang.Object r5 = r0.L$1
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r0 = r0.L$0
            com.expedia.bookings.engagement.google.GoogleEngageRepository r0 = (com.expedia.bookings.engagement.google.GoogleEngageRepository) r0
            kotlin.ResultKt.m122984b(r6)
            r4 = r6
            r6 = r5
            r5 = r0
            r0 = r4
            goto L55
        L35:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3d:
            kotlin.ResultKt.m122984b(r6)
            com.expedia.bookings.server.EndpointProviderInterface r6 = r5.endPointProvider
            java.lang.String r6 = r6.getSignInImageUrl()
            com.expedia.bookings.engagement.google.images.GoogleEngageImageInformationRetriever r2 = r5.imageInformationRetriever
            r0.L$0 = r5
            r0.L$1 = r6
            r0.label = r3
            java.lang.Object r0 = r2.getImageInformation(r6, r0)
            if (r0 != r1) goto L55
            return r1
        L55:
            com.expedia.bookings.engagement.google.images.GoogleEngageImageInformation r0 = (com.expedia.bookings.engagement.google.images.GoogleEngageImageInformation) r0
            if (r0 == 0) goto L7d
            bl3.j$a r1 = new bl3.j$a
            r1.<init>()
            com.expedia.bookings.androidcommon.utils.UriProvider r5 = r5.uriProvider
            android.net.Uri r5 = r5.parse(r6)
            bl3.j$a r5 = r1.m29098c(r5)
            int r6 = r0.getWidth()
            bl3.j$a r5 = r5.m29099d(r6)
            int r6 = r0.getHeight()
            bl3.j$a r5 = r5.m29097b(r6)
            bl3.j r5 = r5.m29096a()
            return r5
        L7d:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.engagement.google.GoogleEngageRepository.buildSignInCardImage(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getGenericFeaturedEntities(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.util.List<bl3.C6713i>> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.expedia.bookings.engagement.google.GoogleEngageRepository.C111921
            if (r0 == 0) goto L13
            r0 = r6
            com.expedia.bookings.engagement.google.GoogleEngageRepository$getGenericFeaturedEntities$1 r0 = (com.expedia.bookings.engagement.google.GoogleEngageRepository.C111921) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.bookings.engagement.google.GoogleEngageRepository$getGenericFeaturedEntities$1 r0 = new com.expedia.bookings.engagement.google.GoogleEngageRepository$getGenericFeaturedEntities$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.m122984b(r6)
            return r6
        L2c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L34:
            java.lang.Object r5 = r0.L$0
            com.expedia.bookings.engagement.google.GoogleEngageRepository r5 = (com.expedia.bookings.engagement.google.GoogleEngageRepository) r5
            kotlin.ResultKt.m122984b(r6)
            goto L4a
        L3c:
            kotlin.ResultKt.m122984b(r6)
            r0.L$0 = r5
            r0.label = r4
            java.lang.Object r6 = r5.getRecommendationCards(r0)
            if (r6 != r1) goto L4a
            goto L57
        L4a:
            java.util.List r6 = (java.util.List) r6
            r2 = 0
            r0.L$0 = r2
            r0.label = r3
            java.lang.Object r5 = r5.mapToFeaturedEntities(r6, r0)
            if (r5 != r1) goto L58
        L57:
            return r1
        L58:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.engagement.google.GoogleEngageRepository.getGenericFeaturedEntities(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getRecommendationCards(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.util.List<p709wm.DestinationTravelGuideRecommendationQuery.Card>> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.expedia.bookings.engagement.google.GoogleEngageRepository.C111931
            if (r0 == 0) goto L13
            r0 = r5
            com.expedia.bookings.engagement.google.GoogleEngageRepository$getRecommendationCards$1 r0 = (com.expedia.bookings.engagement.google.GoogleEngageRepository.C111931) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.bookings.engagement.google.GoogleEngageRepository$getRecommendationCards$1 r0 = new com.expedia.bookings.engagement.google.GoogleEngageRepository$getRecommendationCards$1
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r4 = r0.L$0
            com.expedia.bookings.engagement.google.GoogleEngageRepository r4 = (com.expedia.bookings.engagement.google.GoogleEngageRepository) r4
            kotlin.ResultKt.m122984b(r5)
            goto L47
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            kotlin.ResultKt.m122984b(r5)
            com.expedia.bookings.services.destination.DestinationTravelGuideRemoteDataSource r5 = r4.destinationTravelGuideRemoteDataSource
            com.expedia.bookings.services.destination.DestinationTravelGuideQueryParams r2 = r4.travelGuidePersonalizedQueryParams
            r0.L$0 = r4
            r0.label = r3
            java.lang.Object r5 = r5.fetch(r2, r0)
            if (r5 != r1) goto L47
            return r1
        L47:
            ma.e r5 = (ma.C46469e) r5
            D extends ma.u0$a r5 = r5.data
            wm.i$j r5 = (p709wm.DestinationTravelGuideRecommendationQuery.Data) r5
            if (r5 == 0) goto L6d
            wm.i$p r5 = r5.getTravelGuideRecommendation()
            if (r5 == 0) goto L6d
            java.util.List r5 = r5.m252586e()
            if (r5 == 0) goto L6d
            java.util.Collection r5 = (java.util.Collection) r5
            boolean r0 = r5.isEmpty()
            if (r0 != 0) goto L66
            java.util.List r5 = (java.util.List) r5
            return r5
        L66:
            com.expedia.bookings.engagement.google.telemetry.GoogleEngageEventType r5 = com.expedia.bookings.engagement.google.telemetry.GoogleEngageEventType.DX_API_EMPTY_RESPONSE
            com.expedia.bookings.engagement.google.GoogleEngageException r4 = r4.buildException(r5)
            throw r4
        L6d:
            com.expedia.bookings.engagement.google.telemetry.GoogleEngageEventType r5 = com.expedia.bookings.engagement.google.telemetry.GoogleEngageEventType.DX_API_NULL_RESPONSE
            com.expedia.bookings.engagement.google.GoogleEngageException r4 = r4.buildException(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.engagement.google.GoogleEngageRepository.getRecommendationCards(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getSignInCardEntity(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super bl3.C6716l> r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.expedia.bookings.engagement.google.GoogleEngageRepository.C111941
            if (r0 == 0) goto L13
            r0 = r8
            com.expedia.bookings.engagement.google.GoogleEngageRepository$getSignInCardEntity$1 r0 = (com.expedia.bookings.engagement.google.GoogleEngageRepository.C111941) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.bookings.engagement.google.GoogleEngageRepository$getSignInCardEntity$1 r0 = new com.expedia.bookings.engagement.google.GoogleEngageRepository$getSignInCardEntity$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r7 = r0.L$0
            bl3.l$a r7 = (bl3.C6716l.a) r7
            kotlin.ResultKt.m122984b(r8)
            goto L86
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L35:
            kotlin.ResultKt.m122984b(r8)
            com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource r8 = r7.stringSource
            int r2 = com.expedia.bookings.androidcommon.C10001R.string.deeplink_all_brand_sign_in_TEMPLATE
            com.expedia.bookings.androidcommon.utils.stringFetcher.StringTemplate r8 = r8.template(r2)
            com.expedia.bookings.server.EndpointProviderInterface r2 = r7.endPointProvider
            java.lang.String r2 = r2.getDeepLinkScheme()
            java.lang.String r4 = "brand_scheme"
            com.expedia.bookings.androidcommon.utils.stringFetcher.StringTemplate r8 = r8.put(r4, r2)
            java.lang.CharSequence r8 = r8.format()
            java.lang.String r8 = r8.toString()
            com.expedia.bookings.engagement.google.GoogleEngageSourceAttacher r2 = r7.sourceAttacher
            java.lang.String r8 = r2.attachCollectionsSourceParameter(r8)
            bl3.l$a r2 = new bl3.l$a
            r2.<init>()
            com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource r4 = r7.stringSource
            int r5 = com.expedia.bookings.androidcommon.C10001R.string.sign_in
            java.lang.String r4 = r4.fetch(r5)
            bl3.l$a r2 = r2.m29113d(r4)
            android.net.Uri r8 = android.net.Uri.parse(r8)
            bl3.l$a r8 = r2.m29112c(r8)
            java.lang.String r2 = "setActionUri(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r2)
            r0.L$0 = r8
            r0.label = r3
            java.lang.Object r7 = r7.buildSignInCardImage(r0)
            if (r7 != r1) goto L83
            return r1
        L83:
            r6 = r8
            r8 = r7
            r7 = r6
        L86:
            bl3.j r8 = (bl3.C6714j) r8
            if (r8 == 0) goto L8d
            r7.m29110a(r8)
        L8d:
            bl3.l r7 = r7.m29111b()
            java.lang.String r8 = "build(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r8)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.engagement.google.GoogleEngageRepository.getSignInCardEntity(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object mapToArticleEntities(@org.jetbrains.annotations.NotNull java.util.List<p709wm.DestinationTravelGuideRecommendationQuery.Card> r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.util.List<bl3.C6705b>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.expedia.bookings.engagement.google.GoogleEngageRepository.C111951
            if (r0 == 0) goto L13
            r0 = r6
            com.expedia.bookings.engagement.google.GoogleEngageRepository$mapToArticleEntities$1 r0 = (com.expedia.bookings.engagement.google.GoogleEngageRepository.C111951) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.bookings.engagement.google.GoogleEngageRepository$mapToArticleEntities$1 r0 = new com.expedia.bookings.engagement.google.GoogleEngageRepository$mapToArticleEntities$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r4 = r0.L$0
            com.expedia.bookings.engagement.google.GoogleEngageRepository r4 = (com.expedia.bookings.engagement.google.GoogleEngageRepository) r4
            kotlin.ResultKt.m122984b(r6)
            goto L45
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            kotlin.ResultKt.m122984b(r6)
            com.expedia.bookings.engagement.google.GoogleEngageMapper r6 = r4.googleEngageMapper
            r0.L$0 = r4
            r0.label = r3
            java.lang.Object r6 = r6.toArticleEntities(r5, r0)
            if (r6 != r1) goto L45
            return r1
        L45:
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            r5 = 25
            java.util.List r5 = kotlin.collections.CollectionsKt.m123336i1(r6, r5)
            java.util.Collection r5 = (java.util.Collection) r5
            boolean r6 = r5.isEmpty()
            if (r6 != 0) goto L58
            java.util.List r5 = (java.util.List) r5
            return r5
        L58:
            com.expedia.bookings.engagement.google.telemetry.GoogleEngageEventType r5 = com.expedia.bookings.engagement.google.telemetry.GoogleEngageEventType.DX_API_INVALID_RESPONSE
            com.expedia.bookings.engagement.google.GoogleEngageException r4 = r4.buildException(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.engagement.google.GoogleEngageRepository.mapToArticleEntities(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object mapToFeaturedEntities(@org.jetbrains.annotations.NotNull java.util.List<p709wm.DestinationTravelGuideRecommendationQuery.Card> r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.util.List<bl3.C6713i>> r6) throws com.expedia.bookings.engagement.google.GoogleEngageException {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.expedia.bookings.engagement.google.GoogleEngageRepository.C111961
            if (r0 == 0) goto L13
            r0 = r6
            com.expedia.bookings.engagement.google.GoogleEngageRepository$mapToFeaturedEntities$1 r0 = (com.expedia.bookings.engagement.google.GoogleEngageRepository.C111961) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.bookings.engagement.google.GoogleEngageRepository$mapToFeaturedEntities$1 r0 = new com.expedia.bookings.engagement.google.GoogleEngageRepository$mapToFeaturedEntities$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r4 = r0.L$0
            com.expedia.bookings.engagement.google.GoogleEngageRepository r4 = (com.expedia.bookings.engagement.google.GoogleEngageRepository) r4
            kotlin.ResultKt.m122984b(r6)
            goto L45
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            kotlin.ResultKt.m122984b(r6)
            com.expedia.bookings.engagement.google.GoogleEngageMapper r6 = r4.googleEngageMapper
            r0.L$0 = r4
            r0.label = r3
            java.lang.Object r6 = r6.toGenericFeaturedEntities(r5, r0)
            if (r6 != r1) goto L45
            return r1
        L45:
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            r5 = 10
            java.util.List r5 = kotlin.collections.CollectionsKt.m123336i1(r6, r5)
            java.util.Collection r5 = (java.util.Collection) r5
            boolean r6 = r5.isEmpty()
            if (r6 != 0) goto L58
            java.util.List r5 = (java.util.List) r5
            return r5
        L58:
            com.expedia.bookings.engagement.google.telemetry.GoogleEngageEventType r5 = com.expedia.bookings.engagement.google.telemetry.GoogleEngageEventType.DX_API_INVALID_RESPONSE
            com.expedia.bookings.engagement.google.GoogleEngageException r4 = r4.buildException(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.engagement.google.GoogleEngageRepository.mapToFeaturedEntities(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
