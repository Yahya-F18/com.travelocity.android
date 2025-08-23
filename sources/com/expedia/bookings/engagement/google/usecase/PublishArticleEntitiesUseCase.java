package com.expedia.bookings.engagement.google.usecase;

import com.expedia.bookings.androidcommon.utils.UriProvider;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.engagement.google.GoogleEngageSourceAttacher;
import com.expedia.bookings.engagement.google.workers.GoogleEngageErrorHandler;
import com.expedia.bookings.server.EndpointProviderInterface;
import el3.C25046a;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: PublishArticleEntitiesUseCase.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u0000  2\u00020\u0001:\u0001 B9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0018\u001a\u00020\u00172\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0086@¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001bR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001cR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001dR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001eR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001f¨\u0006!"}, m122960d2 = {"Lcom/expedia/bookings/engagement/google/usecase/PublishArticleEntitiesUseCase;", "", "Lel3/a;", "engageTravelClient", "Lcom/expedia/bookings/engagement/google/workers/GoogleEngageErrorHandler;", "googleEngageErrorHandler", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "endpointProvider", "Lcom/expedia/bookings/engagement/google/GoogleEngageSourceAttacher;", "googleEngageSourceAttacher", "Lcom/expedia/bookings/androidcommon/utils/UriProvider;", "uriProvider", "<init>", "(Lel3/a;Lcom/expedia/bookings/engagement/google/workers/GoogleEngageErrorHandler;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/server/EndpointProviderInterface;Lcom/expedia/bookings/engagement/google/GoogleEngageSourceAttacher;Lcom/expedia/bookings/androidcommon/utils/UriProvider;)V", "", "Lbl3/b;", "articleEntities", "", "runAttemptCount", "", "componentName", "Landroidx/work/u$a;", "execute", "(Ljava/util/List;ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lel3/a;", "Lcom/expedia/bookings/engagement/google/workers/GoogleEngageErrorHandler;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "Lcom/expedia/bookings/engagement/google/GoogleEngageSourceAttacher;", "Lcom/expedia/bookings/androidcommon/utils/UriProvider;", "Companion", "engagement_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class PublishArticleEntitiesUseCase {

    @Deprecated
    @NotNull
    public static final String DISCOVER_DESTINATIONS_PATH = "discover-destinations";

    @NotNull
    private final EndpointProviderInterface endpointProvider;

    @NotNull
    private final C25046a engageTravelClient;

    @NotNull
    private final GoogleEngageErrorHandler googleEngageErrorHandler;

    @NotNull
    private final GoogleEngageSourceAttacher googleEngageSourceAttacher;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final UriProvider uriProvider;

    @NotNull
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: PublishArticleEntitiesUseCase.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/engagement/google/usecase/PublishArticleEntitiesUseCase$Companion;", "", "<init>", "()V", "DISCOVER_DESTINATIONS_PATH", "", "engagement_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* compiled from: PublishArticleEntitiesUseCase.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.bookings.engagement.google.usecase.PublishArticleEntitiesUseCase", m123675f = "PublishArticleEntitiesUseCase.kt", m123676l = {49}, m123677m = "execute")
    /* renamed from: com.expedia.bookings.engagement.google.usecase.PublishArticleEntitiesUseCase$execute$1 */
    public static final class C111981 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C111981(Continuation<? super C111981> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PublishArticleEntitiesUseCase.this.execute(null, 0, null, this);
        }
    }

    public PublishArticleEntitiesUseCase(@NotNull C25046a engageTravelClient, @NotNull GoogleEngageErrorHandler googleEngageErrorHandler, @NotNull StringSource stringSource, @NotNull EndpointProviderInterface endpointProvider, @NotNull GoogleEngageSourceAttacher googleEngageSourceAttacher, @NotNull UriProvider uriProvider) {
        Intrinsics.checkNotNullParameter(engageTravelClient, "engageTravelClient");
        Intrinsics.checkNotNullParameter(googleEngageErrorHandler, "googleEngageErrorHandler");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        Intrinsics.checkNotNullParameter(googleEngageSourceAttacher, "googleEngageSourceAttacher");
        Intrinsics.checkNotNullParameter(uriProvider, "uriProvider");
        this.engageTravelClient = engageTravelClient;
        this.googleEngageErrorHandler = googleEngageErrorHandler;
        this.stringSource = stringSource;
        this.endpointProvider = endpointProvider;
        this.googleEngageSourceAttacher = googleEngageSourceAttacher;
        this.uriProvider = uriProvider;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object execute(@org.jetbrains.annotations.NotNull java.util.List<bl3.C6705b> r6, int r7, @org.jetbrains.annotations.NotNull java.lang.String r8, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super androidx.work.AbstractC4956u.a> r9) {
        /*
            r5 = this;
            boolean r0 = r9 instanceof com.expedia.bookings.engagement.google.usecase.PublishArticleEntitiesUseCase.C111981
            if (r0 == 0) goto L13
            r0 = r9
            com.expedia.bookings.engagement.google.usecase.PublishArticleEntitiesUseCase$execute$1 r0 = (com.expedia.bookings.engagement.google.usecase.PublishArticleEntitiesUseCase.C111981) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.bookings.engagement.google.usecase.PublishArticleEntitiesUseCase$execute$1 r0 = new com.expedia.bookings.engagement.google.usecase.PublishArticleEntitiesUseCase$execute$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3d
            if (r2 != r3) goto L35
            int r7 = r0.I$0
            java.lang.Object r5 = r0.L$1
            r8 = r5
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r5 = r0.L$0
            com.expedia.bookings.engagement.google.usecase.PublishArticleEntitiesUseCase r5 = (com.expedia.bookings.engagement.google.usecase.PublishArticleEntitiesUseCase) r5
            kotlin.ResultKt.m122984b(r9)
            goto Lc3
        L35:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3d:
            kotlin.ResultKt.m122984b(r9)
            com.expedia.bookings.server.EndpointProviderInterface r9 = r5.endpointProvider
            java.lang.String r9 = r9.getE3EndpointUrl()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r9)
            java.lang.String r9 = "discover-destinations"
            r2.append(r9)
            java.lang.String r9 = r2.toString()
            com.expedia.bookings.engagement.google.GoogleEngageSourceAttacher r2 = r5.googleEngageSourceAttacher
            java.lang.String r9 = r2.attachCollectionsSourceParameter(r9)
            com.expedia.bookings.androidcommon.utils.UriProvider r2 = r5.uriProvider
            android.net.Uri r9 = r2.parse(r9)
            bl3.k$a r2 = new bl3.k$a
            r2.<init>()
            bl3.k$a r9 = r2.m29107c(r9)
            com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource r2 = r5.stringSource
            int r4 = com.expedia.bookings.androidcommon.C10001R.string.engage_recommendation_cluster_title
            java.lang.String r2 = r2.fetch(r4)
            bl3.k$a r9 = r9.m29108d(r2)
            java.lang.String r2 = "setTitle(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r2)
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
        L83:
            boolean r2 = r6.hasNext()
            if (r2 == 0) goto L93
            java.lang.Object r2 = r6.next()
            bl3.b r2 = (bl3.C6705b) r2
            r9.m29105a(r2)
            goto L83
        L93:
            dl3.c$a r6 = new dl3.c$a
            r6.<init>()
            bl3.k r9 = r9.m29106b()
            dl3.c$a r6 = r6.m65537a(r9)
            dl3.c r6 = r6.m65538b()
            java.lang.String r9 = "build(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r9)
            el3.a r9 = r5.engageTravelClient
            com.google.android.gms.tasks.Task r6 = r9.m74410g(r6)
            java.lang.String r9 = "publishRecommendationClusters(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r9)
            r0.L$0 = r5
            r0.L$1 = r8
            r0.I$0 = r7
            r0.label = r3
            java.lang.Object r9 = com.expedia.bookings.utils.TaskUtilKt.await(r6, r0)
            if (r9 != r1) goto Lc3
            return r1
        Lc3:
            com.google.android.gms.tasks.Task r9 = (com.google.android.gms.tasks.Task) r9
            com.expedia.bookings.engagement.google.workers.GoogleEngageErrorHandler r5 = r5.googleEngageErrorHandler
            androidx.work.u$a r5 = r5.getPublishingResult(r7, r8, r9)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.engagement.google.usecase.PublishArticleEntitiesUseCase.execute(java.util.List, int, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
