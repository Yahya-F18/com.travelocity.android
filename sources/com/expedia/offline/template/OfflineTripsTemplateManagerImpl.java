package com.expedia.offline.template;

import com.expedia.bookings.androidcommon.location.LocationProvider;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.offline.TripsOfflineDataFetchHandler;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: OfflineTripsTemplateManager.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ2\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011H\u0096@¢\u0006\u0002\u0010\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/offline/template/OfflineTripsTemplateManagerImpl;", "Lcom/expedia/offline/template/OfflineTripsTemplateManager;", "legacyDataFetchHandler", "Lcom/expedia/offline/TripsOfflineDataFetchHandler;", "buildConfigProvider", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "locationProvider", "Lcom/expedia/bookings/androidcommon/location/LocationProvider;", "<init>", "(Lcom/expedia/offline/TripsOfflineDataFetchHandler;Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;Lcom/expedia/bookings/androidcommon/location/LocationProvider;)V", "handleTemplate", "", "template", "Lcom/expedia/bookings/data/template/Template;", "state", "Lcom/expedia/trips/legacy/TripTemplateBlockState;", "blockMap", "", "Lcom/expedia/trips/template/block/TripsTemplateBlockType;", "Lcom/expedia/trips/template/block/TripsTemplateBlock;", "(Lcom/expedia/bookings/data/template/Template;Lcom/expedia/trips/legacy/TripTemplateBlockState;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class OfflineTripsTemplateManagerImpl implements OfflineTripsTemplateManager {
    public static final int $stable = 8;

    @NotNull
    private final BuildConfigProvider buildConfigProvider;

    @NotNull
    private final TripsOfflineDataFetchHandler legacyDataFetchHandler;

    @NotNull
    private final LocationProvider locationProvider;

    /* compiled from: OfflineTripsTemplateManager.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.expedia.offline.template.OfflineTripsTemplateManagerImpl", m123675f = "OfflineTripsTemplateManager.kt", m123676l = {38}, m123677m = "handleTemplate")
    /* renamed from: com.expedia.offline.template.OfflineTripsTemplateManagerImpl$handleTemplate$1 */
    public static final class C163841 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C163841(Continuation<? super C163841> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OfflineTripsTemplateManagerImpl.this.handleTemplate(null, null, null, this);
        }
    }

    public OfflineTripsTemplateManagerImpl(@NotNull TripsOfflineDataFetchHandler legacyDataFetchHandler, @NotNull BuildConfigProvider buildConfigProvider, @NotNull LocationProvider locationProvider) {
        Intrinsics.checkNotNullParameter(legacyDataFetchHandler, "legacyDataFetchHandler");
        Intrinsics.checkNotNullParameter(buildConfigProvider, "buildConfigProvider");
        Intrinsics.checkNotNullParameter(locationProvider, "locationProvider");
        this.legacyDataFetchHandler = legacyDataFetchHandler;
        this.buildConfigProvider = buildConfigProvider;
        this.locationProvider = locationProvider;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0082 -> B:25:0x0083). Please report as a decompilation issue!!! */
    @Override // com.expedia.offline.template.OfflineTripsTemplateManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object handleTemplate(@org.jetbrains.annotations.NotNull com.expedia.bookings.data.template.Template r6, @org.jetbrains.annotations.NotNull com.expedia.trips.legacy.TripTemplateBlockState r7, @org.jetbrains.annotations.NotNull java.util.Map<com.expedia.trips.template.block.TripsTemplateBlockType, ? extends com.expedia.trips.template.block.TripsTemplateBlock> r8, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r5 = this;
            boolean r0 = r9 instanceof com.expedia.offline.template.OfflineTripsTemplateManagerImpl.C163841
            if (r0 == 0) goto L13
            r0 = r9
            com.expedia.offline.template.OfflineTripsTemplateManagerImpl$handleTemplate$1 r0 = (com.expedia.offline.template.OfflineTripsTemplateManagerImpl.C163841) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.expedia.offline.template.OfflineTripsTemplateManagerImpl$handleTemplate$1 r0 = new com.expedia.offline.template.OfflineTripsTemplateManagerImpl$handleTemplate$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3d
            if (r2 != r3) goto L35
            java.lang.Object r5 = r0.L$2
            java.util.Iterator r5 = (java.util.Iterator) r5
            java.lang.Object r6 = r0.L$1
            java.util.Map r6 = (java.util.Map) r6
            java.lang.Object r7 = r0.L$0
            com.expedia.trips.legacy.TripTemplateBlockState r7 = (com.expedia.trips.legacy.TripTemplateBlockState) r7
            kotlin.ResultKt.m122984b(r9)
            goto L83
        L35:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3d:
            kotlin.ResultKt.m122984b(r9)
            com.expedia.offline.dagger.LegacyDependencyProvider r9 = com.expedia.offline.dagger.LegacyDependencyProvider.INSTANCE
            com.expedia.offline.TripsOfflineDataFetchHandler r2 = r5.legacyDataFetchHandler
            com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider r4 = r5.buildConfigProvider
            com.expedia.bookings.androidcommon.location.LocationProvider r5 = r5.locationProvider
            r9.init(r2, r4, r5)
            java.util.List r5 = r6.getComponents()
            if (r5 == 0) goto L85
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.Iterator r5 = r5.iterator()
        L57:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L85
            java.lang.Object r6 = r5.next()
            com.expedia.bookings.data.template.TemplateComponent r6 = (com.expedia.bookings.data.template.TemplateComponent) r6
            com.expedia.trips.template.block.TripsTemplateBlockType r9 = com.expedia.trips.template.block.TripsTemplateBlockTypeKt.getTripsTemplateBlockType(r6)
            java.lang.Object r9 = r8.get(r9)
            com.expedia.trips.template.block.TripsTemplateBlock r9 = (com.expedia.trips.template.block.TripsTemplateBlock) r9
            if (r9 == 0) goto L57
            com.expedia.bookings.androidcommon.navigation.TripsViewArgs r2 = r7.getTripsViewArgs()
            r0.L$0 = r7
            r0.L$1 = r8
            r0.L$2 = r5
            r0.label = r3
            java.lang.Object r6 = r9.fetch(r6, r2, r8, r0)
            if (r6 != r1) goto L82
            return r1
        L82:
            r6 = r8
        L83:
            r8 = r6
            goto L57
        L85:
            kotlin.Unit r5 = kotlin.Unit.f159932a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.offline.template.OfflineTripsTemplateManagerImpl.handleTemplate(com.expedia.bookings.data.template.Template, com.expedia.trips.legacy.TripTemplateBlockState, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
