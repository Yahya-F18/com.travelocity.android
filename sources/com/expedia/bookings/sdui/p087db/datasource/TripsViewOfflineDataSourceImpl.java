package com.expedia.bookings.sdui.p087db.datasource;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.data.sdui.trips.SDUITripsDrawer;
import com.expedia.bookings.data.sdui.trips.SDUITripsView;
import com.expedia.bookings.sdui.p087db.dao.TripsViewDao;
import com.expedia.bookings.sdui.p087db.dbo.FilteredTrips;
import com.expedia.bookings.sdui.p087db.dbo.ItemEmailItinerary;
import com.expedia.bookings.sdui.p087db.dbo.TripDetails;
import com.expedia.bookings.sdui.p087db.dbo.TripOverview;
import com.expedia.bookings.sdui.p087db.dbo.Trips;
import com.quantummetric.instrument.BuildConfig;
import du3.C23268a;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: TripsViewOfflineDataSourceImpl.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0017\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f2\u0006\u0010\t\u001a\u00020\b2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J7\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\b2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J/\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f2\u0006\u0010\u0016\u001a\u00020\b2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0017\u0010\u000fJ/\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f2\u0006\u0010\u0016\u001a\u00020\b2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0018\u0010\u000fJ/\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f2\u0006\u0010\u0016\u001a\u00020\b2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0019\u0010\u000fJ/\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f2\u0006\u0010\u0016\u001a\u00020\b2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\nH\u0016¢\u0006\u0004\b\u001a\u0010\u000fJ/\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f2\u0006\u0010\u001b\u001a\u00020\b2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\nH\u0016¢\u0006\u0004\b\u001c\u0010\u000fJ/\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f2\u0006\u0010\u0013\u001a\u00020\b2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\nH\u0016¢\u0006\u0004\b\u001d\u0010\u000fJ/\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\f2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001f\u0010 J0\u0010#\u001a\u00020\"2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010!\u001a\u00020\r2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\nH\u0096@¢\u0006\u0004\b#\u0010$J(\u0010%\u001a\u00020\"2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010!\u001a\u00020\rH\u0096@¢\u0006\u0004\b%\u0010&J8\u0010'\u001a\u00020\"2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\b2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\n2\u0006\u0010!\u001a\u00020\rH\u0096@¢\u0006\u0004\b'\u0010(J0\u0010)\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\b2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\n2\u0006\u0010!\u001a\u00020\rH\u0096@¢\u0006\u0004\b)\u0010*J \u0010+\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010!\u001a\u00020\rH\u0096@¢\u0006\u0004\b+\u0010,J \u0010-\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010!\u001a\u00020\rH\u0096@¢\u0006\u0004\b-\u0010,J \u0010.\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010!\u001a\u00020\rH\u0096@¢\u0006\u0004\b.\u0010,J \u0010/\u001a\u00020\"2\u0006\u0010\u001b\u001a\u00020\b2\u0006\u0010!\u001a\u00020\rH\u0096@¢\u0006\u0004\b/\u0010,J \u00100\u001a\u00020\"2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010!\u001a\u00020\rH\u0096@¢\u0006\u0004\b0\u0010,J \u00102\u001a\u00020\"2\u0006\u00101\u001a\u00020\b2\u0006\u0010!\u001a\u00020\rH\u0096@¢\u0006\u0004\b2\u0010,J0\u00103\u001a\u00020\"2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010!\u001a\u00020\u001eH\u0096@¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\"H\u0016¢\u0006\u0004\b5\u00106R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00107R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00108¨\u00069"}, m122960d2 = {"Lcom/expedia/bookings/sdui/db/datasource/TripsViewOfflineDataSourceImpl;", "Lcom/expedia/bookings/sdui/db/datasource/TripsViewOfflineDataSource;", "Lcom/expedia/bookings/sdui/db/dao/TripsViewDao;", "dao", "Lxv3/o0;", "scope", "<init>", "(Lcom/expedia/bookings/sdui/db/dao/TripsViewDao;Lxv3/o0;)V", "", "userId", "", "segments", "Law3/i;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsView;", "trips", "(Ljava/lang/String;Ljava/util/List;)Law3/i;", "filter", "filteredTrips", "(Ljava/lang/String;Ljava/lang/String;)Law3/i;", "tripViewId", "tripOverview", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Law3/i;", "tripItemId", "tripItemDetails", "pricingAndRewards", "manageBooking", "itemVoucher", "essentialInfoItemId", "itemEssentialInfo", "itemManageGuests", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsDrawer;", "itemEmailItinerary", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Law3/i;", "tripsView", "", "saveTrips", "(Ljava/lang/String;Lcom/expedia/bookings/data/sdui/trips/SDUITripsView;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveFilteredTrips", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/sdui/trips/SDUITripsView;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveTripOverview", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/expedia/bookings/data/sdui/trips/SDUITripsView;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveTripItemDetails", "(Ljava/lang/String;Ljava/util/List;Lcom/expedia/bookings/data/sdui/trips/SDUITripsView;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "savePricingAndRewards", "(Ljava/lang/String;Lcom/expedia/bookings/data/sdui/trips/SDUITripsView;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveManageBooking", "saveItemVoucher", "saveItemEssentialInfo", "saveItemManageGuests", "inviteId", "savePendingInviteInfo", "saveItemEmailItinerary", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/sdui/trips/SDUITripsDrawer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clear", "()V", "Lcom/expedia/bookings/sdui/db/dao/TripsViewDao;", "Lxv3/o0;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TripsViewOfflineDataSourceImpl implements TripsViewOfflineDataSource {
    public static final int $stable = 8;

    @NotNull
    private final TripsViewDao dao;

    @NotNull
    private final InterfaceC84103o0 scope;

    /* compiled from: TripsViewOfflineDataSourceImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$clear$1", m123675f = "TripsViewOfflineDataSourceImpl.kt", m123676l = {133, 134, BuildConfig.VERSION_CODE, 137, 138}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$clear$1 */
    public static final class C122801 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C122801(Continuation<? super C122801> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TripsViewOfflineDataSourceImpl.this.new C122801(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:29:0x0088, code lost:
        
            if (r8.clearTripCreation(r7) != r0) goto L31;
         */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0064  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x007c  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r7.label
                r2 = 5
                r3 = 4
                r4 = 3
                r5 = 2
                r6 = 1
                if (r1 == 0) goto L34
                if (r1 == r6) goto L30
                if (r1 == r5) goto L2c
                if (r1 == r4) goto L28
                if (r1 == r3) goto L24
                if (r1 != r2) goto L1c
                kotlin.ResultKt.m122984b(r8)
                goto L8b
            L1c:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L24:
                kotlin.ResultKt.m122984b(r8)
                goto L7c
            L28:
                kotlin.ResultKt.m122984b(r8)
                goto L64
            L2c:
                kotlin.ResultKt.m122984b(r8)
                goto L55
            L30:
                kotlin.ResultKt.m122984b(r8)
                goto L46
            L34:
                kotlin.ResultKt.m122984b(r8)
                com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl r8 = com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSourceImpl.this
                com.expedia.bookings.sdui.db.dao.TripsViewDao r8 = com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSourceImpl.access$getDao$p(r8)
                r7.label = r6
                java.lang.Object r8 = r8.clearTrips(r7)
                if (r8 != r0) goto L46
                goto L8a
            L46:
                com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl r8 = com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSourceImpl.this
                com.expedia.bookings.sdui.db.dao.TripsViewDao r8 = com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSourceImpl.access$getDao$p(r8)
                r7.label = r5
                java.lang.Object r8 = r8.clearFilteredTrips(r7)
                if (r8 != r0) goto L55
                goto L8a
            L55:
                com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl r8 = com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSourceImpl.this
                com.expedia.bookings.sdui.db.dao.TripsViewDao r8 = com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSourceImpl.access$getDao$p(r8)
                r7.label = r4
                java.lang.Object r8 = r8.clearTripOverview(r7)
                if (r8 != r0) goto L64
                goto L8a
            L64:
                com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl r8 = com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSourceImpl.this
                com.expedia.bookings.sdui.db.dao.TripsViewDao r8 = com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSourceImpl.access$getDao$p(r8)
                r8.clearTripItemDetails()
                com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl r8 = com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSourceImpl.this
                com.expedia.bookings.sdui.db.dao.TripsViewDao r8 = com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSourceImpl.access$getDao$p(r8)
                r7.label = r3
                java.lang.Object r8 = r8.clearItemEmailItinerary(r7)
                if (r8 != r0) goto L7c
                goto L8a
            L7c:
                com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl r8 = com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSourceImpl.this
                com.expedia.bookings.sdui.db.dao.TripsViewDao r8 = com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSourceImpl.access$getDao$p(r8)
                r7.label = r2
                java.lang.Object r7 = r8.clearTripCreation(r7)
                if (r7 != r0) goto L8b
            L8a:
                return r0
            L8b:
                kotlin.Unit r7 = kotlin.Unit.f159932a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSourceImpl.C122801.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C122801) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public TripsViewOfflineDataSourceImpl(@NotNull TripsViewDao dao, @NotNull InterfaceC84103o0 scope) {
        Intrinsics.checkNotNullParameter(dao, "dao");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.dao = dao;
        this.scope = scope;
    }

    @Override // com.expedia.bookings.androidcommon.Clearable
    public void clear() {
        C84086k.m264625d(this.scope, null, null, new C122801(null), 3, null);
    }

    @Override // com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSource
    @NotNull
    public InterfaceC5604i<SDUITripsView> filteredTrips(@NotNull String userId, @NotNull String filter) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(filter, "filter");
        final InterfaceC5604i<FilteredTrips> interfaceC5604iFilteredTrips = this.dao.filteredTrips(userId, filter);
        return C5608k.m25707t(new InterfaceC5604i<SDUITripsView>() { // from class: com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$filteredTrips$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$filteredTrips$$inlined$map$1$2 */
            public static final class C122702<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$filteredTrips$$inlined$map$1$2", m123675f = "TripsViewOfflineDataSourceImpl.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$filteredTrips$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C122702.this.emit(null, this);
                    }
                }

                public C122702(InterfaceC5606j interfaceC5606j) {
                    this.$this_unsafeFlow = interfaceC5606j;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSourceImpl$filteredTrips$$inlined$map$1.C122702.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$filteredTrips$$inlined$map$1$2$1 r0 = (com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSourceImpl$filteredTrips$$inlined$map$1.C122702.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$filteredTrips$$inlined$map$1$2$1 r0 = new com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$filteredTrips$$inlined$map$1$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r6)
                        goto L49
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.m122984b(r6)
                        aw3.j r4 = r4.$this_unsafeFlow
                        com.expedia.bookings.sdui.db.dbo.FilteredTrips r5 = (com.expedia.bookings.sdui.p087db.dbo.FilteredTrips) r5
                        if (r5 == 0) goto L3f
                        com.expedia.bookings.data.sdui.trips.SDUITripsView r5 = r5.getTripsView()
                        goto L40
                    L3f:
                        r5 = 0
                    L40:
                        r0.label = r3
                        java.lang.Object r4 = r4.emit(r5, r0)
                        if (r4 != r1) goto L49
                        return r1
                    L49:
                        kotlin.Unit r4 = kotlin.Unit.f159932a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSourceImpl$filteredTrips$$inlined$map$1.C122702.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super SDUITripsView> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iFilteredTrips.collect(new C122702(interfaceC5606j), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        });
    }

    @Override // com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSource
    @NotNull
    public InterfaceC5604i<SDUITripsDrawer> itemEmailItinerary(@NotNull String tripViewId, @NotNull String tripItemId, @NotNull String userId) {
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        Intrinsics.checkNotNullParameter(tripItemId, "tripItemId");
        Intrinsics.checkNotNullParameter(userId, "userId");
        final InterfaceC5604i<ItemEmailItinerary> interfaceC5604iItemEmailItinerary = this.dao.itemEmailItinerary(tripViewId, tripItemId, userId);
        return C5608k.m25707t(new InterfaceC5604i<SDUITripsDrawer>() { // from class: com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$itemEmailItinerary$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$itemEmailItinerary$$inlined$map$1$2 */
            public static final class C122712<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$itemEmailItinerary$$inlined$map$1$2", m123675f = "TripsViewOfflineDataSourceImpl.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$itemEmailItinerary$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C122712.this.emit(null, this);
                    }
                }

                public C122712(InterfaceC5606j interfaceC5606j) {
                    this.$this_unsafeFlow = interfaceC5606j;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSourceImpl$itemEmailItinerary$$inlined$map$1.C122712.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$itemEmailItinerary$$inlined$map$1$2$1 r0 = (com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSourceImpl$itemEmailItinerary$$inlined$map$1.C122712.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$itemEmailItinerary$$inlined$map$1$2$1 r0 = new com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$itemEmailItinerary$$inlined$map$1$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r6)
                        goto L49
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.m122984b(r6)
                        aw3.j r4 = r4.$this_unsafeFlow
                        com.expedia.bookings.sdui.db.dbo.ItemEmailItinerary r5 = (com.expedia.bookings.sdui.p087db.dbo.ItemEmailItinerary) r5
                        if (r5 == 0) goto L3f
                        com.expedia.bookings.data.sdui.trips.SDUITripsDrawer r5 = r5.getTripsView()
                        goto L40
                    L3f:
                        r5 = 0
                    L40:
                        r0.label = r3
                        java.lang.Object r4 = r4.emit(r5, r0)
                        if (r4 != r1) goto L49
                        return r1
                    L49:
                        kotlin.Unit r4 = kotlin.Unit.f159932a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSourceImpl$itemEmailItinerary$$inlined$map$1.C122712.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super SDUITripsDrawer> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iItemEmailItinerary.collect(new C122712(interfaceC5606j), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        });
    }

    @Override // com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSource
    @NotNull
    public InterfaceC5604i<SDUITripsView> itemEssentialInfo(@NotNull String essentialInfoItemId, List<String> segments) {
        Intrinsics.checkNotNullParameter(essentialInfoItemId, "essentialInfoItemId");
        TripsViewDao tripsViewDao = this.dao;
        if (segments == null) {
            segments = C41063f.m123527n();
        }
        final InterfaceC5604i<TripDetails> interfaceC5604iTripItemDetails = tripsViewDao.tripItemDetails(essentialInfoItemId, 5, segments);
        return C5608k.m25707t(new InterfaceC5604i<SDUITripsView>() { // from class: com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$itemEssentialInfo$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$itemEssentialInfo$$inlined$map$1$2 */
            public static final class C122722<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$itemEssentialInfo$$inlined$map$1$2", m123675f = "TripsViewOfflineDataSourceImpl.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$itemEssentialInfo$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C122722.this.emit(null, this);
                    }
                }

                public C122722(InterfaceC5606j interfaceC5606j) {
                    this.$this_unsafeFlow = interfaceC5606j;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSourceImpl$itemEssentialInfo$$inlined$map$1.C122722.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$itemEssentialInfo$$inlined$map$1$2$1 r0 = (com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSourceImpl$itemEssentialInfo$$inlined$map$1.C122722.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$itemEssentialInfo$$inlined$map$1$2$1 r0 = new com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$itemEssentialInfo$$inlined$map$1$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r6)
                        goto L49
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.m122984b(r6)
                        aw3.j r4 = r4.$this_unsafeFlow
                        com.expedia.bookings.sdui.db.dbo.TripDetails r5 = (com.expedia.bookings.sdui.p087db.dbo.TripDetails) r5
                        if (r5 == 0) goto L3f
                        com.expedia.bookings.data.sdui.trips.SDUITripsView r5 = r5.getTripsView()
                        goto L40
                    L3f:
                        r5 = 0
                    L40:
                        r0.label = r3
                        java.lang.Object r4 = r4.emit(r5, r0)
                        if (r4 != r1) goto L49
                        return r1
                    L49:
                        kotlin.Unit r4 = kotlin.Unit.f159932a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSourceImpl$itemEssentialInfo$$inlined$map$1.C122722.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super SDUITripsView> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iTripItemDetails.collect(new C122722(interfaceC5606j), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        });
    }

    @Override // com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSource
    @NotNull
    public InterfaceC5604i<SDUITripsView> itemManageGuests(@NotNull String tripViewId, List<String> segments) {
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        TripsViewDao tripsViewDao = this.dao;
        if (segments == null) {
            segments = C41063f.m123527n();
        }
        final InterfaceC5604i<TripDetails> interfaceC5604iTripItemDetails = tripsViewDao.tripItemDetails(tripViewId, 6, segments);
        return C5608k.m25707t(new InterfaceC5604i<SDUITripsView>() { // from class: com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$itemManageGuests$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$itemManageGuests$$inlined$map$1$2 */
            public static final class C122732<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$itemManageGuests$$inlined$map$1$2", m123675f = "TripsViewOfflineDataSourceImpl.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$itemManageGuests$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C122732.this.emit(null, this);
                    }
                }

                public C122732(InterfaceC5606j interfaceC5606j) {
                    this.$this_unsafeFlow = interfaceC5606j;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSourceImpl$itemManageGuests$$inlined$map$1.C122732.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$itemManageGuests$$inlined$map$1$2$1 r0 = (com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSourceImpl$itemManageGuests$$inlined$map$1.C122732.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$itemManageGuests$$inlined$map$1$2$1 r0 = new com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$itemManageGuests$$inlined$map$1$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r6)
                        goto L49
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.m122984b(r6)
                        aw3.j r4 = r4.$this_unsafeFlow
                        com.expedia.bookings.sdui.db.dbo.TripDetails r5 = (com.expedia.bookings.sdui.p087db.dbo.TripDetails) r5
                        if (r5 == 0) goto L3f
                        com.expedia.bookings.data.sdui.trips.SDUITripsView r5 = r5.getTripsView()
                        goto L40
                    L3f:
                        r5 = 0
                    L40:
                        r0.label = r3
                        java.lang.Object r4 = r4.emit(r5, r0)
                        if (r4 != r1) goto L49
                        return r1
                    L49:
                        kotlin.Unit r4 = kotlin.Unit.f159932a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSourceImpl$itemManageGuests$$inlined$map$1.C122732.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super SDUITripsView> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iTripItemDetails.collect(new C122732(interfaceC5606j), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        });
    }

    @Override // com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSource
    @NotNull
    public InterfaceC5604i<SDUITripsView> itemVoucher(@NotNull String tripItemId, List<String> segments) {
        Intrinsics.checkNotNullParameter(tripItemId, "tripItemId");
        TripsViewDao tripsViewDao = this.dao;
        if (segments == null) {
            segments = C41063f.m123527n();
        }
        final InterfaceC5604i<TripDetails> interfaceC5604iTripItemDetails = tripsViewDao.tripItemDetails(tripItemId, 4, segments);
        return C5608k.m25707t(new InterfaceC5604i<SDUITripsView>() { // from class: com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$itemVoucher$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$itemVoucher$$inlined$map$1$2 */
            public static final class C122742<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$itemVoucher$$inlined$map$1$2", m123675f = "TripsViewOfflineDataSourceImpl.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$itemVoucher$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C122742.this.emit(null, this);
                    }
                }

                public C122742(InterfaceC5606j interfaceC5606j) {
                    this.$this_unsafeFlow = interfaceC5606j;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSourceImpl$itemVoucher$$inlined$map$1.C122742.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$itemVoucher$$inlined$map$1$2$1 r0 = (com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSourceImpl$itemVoucher$$inlined$map$1.C122742.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$itemVoucher$$inlined$map$1$2$1 r0 = new com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$itemVoucher$$inlined$map$1$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r6)
                        goto L49
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.m122984b(r6)
                        aw3.j r4 = r4.$this_unsafeFlow
                        com.expedia.bookings.sdui.db.dbo.TripDetails r5 = (com.expedia.bookings.sdui.p087db.dbo.TripDetails) r5
                        if (r5 == 0) goto L3f
                        com.expedia.bookings.data.sdui.trips.SDUITripsView r5 = r5.getTripsView()
                        goto L40
                    L3f:
                        r5 = 0
                    L40:
                        r0.label = r3
                        java.lang.Object r4 = r4.emit(r5, r0)
                        if (r4 != r1) goto L49
                        return r1
                    L49:
                        kotlin.Unit r4 = kotlin.Unit.f159932a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSourceImpl$itemVoucher$$inlined$map$1.C122742.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super SDUITripsView> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iTripItemDetails.collect(new C122742(interfaceC5606j), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        });
    }

    @Override // com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSource
    @NotNull
    public InterfaceC5604i<SDUITripsView> manageBooking(@NotNull String tripItemId, List<String> segments) {
        Intrinsics.checkNotNullParameter(tripItemId, "tripItemId");
        TripsViewDao tripsViewDao = this.dao;
        if (segments == null) {
            segments = C41063f.m123527n();
        }
        final InterfaceC5604i<TripDetails> interfaceC5604iTripItemDetails = tripsViewDao.tripItemDetails(tripItemId, 2, segments);
        return C5608k.m25707t(new InterfaceC5604i<SDUITripsView>() { // from class: com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$manageBooking$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$manageBooking$$inlined$map$1$2 */
            public static final class C122752<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$manageBooking$$inlined$map$1$2", m123675f = "TripsViewOfflineDataSourceImpl.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$manageBooking$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C122752.this.emit(null, this);
                    }
                }

                public C122752(InterfaceC5606j interfaceC5606j) {
                    this.$this_unsafeFlow = interfaceC5606j;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSourceImpl$manageBooking$$inlined$map$1.C122752.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$manageBooking$$inlined$map$1$2$1 r0 = (com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSourceImpl$manageBooking$$inlined$map$1.C122752.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$manageBooking$$inlined$map$1$2$1 r0 = new com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$manageBooking$$inlined$map$1$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r6)
                        goto L49
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.m122984b(r6)
                        aw3.j r4 = r4.$this_unsafeFlow
                        com.expedia.bookings.sdui.db.dbo.TripDetails r5 = (com.expedia.bookings.sdui.p087db.dbo.TripDetails) r5
                        if (r5 == 0) goto L3f
                        com.expedia.bookings.data.sdui.trips.SDUITripsView r5 = r5.getTripsView()
                        goto L40
                    L3f:
                        r5 = 0
                    L40:
                        r0.label = r3
                        java.lang.Object r4 = r4.emit(r5, r0)
                        if (r4 != r1) goto L49
                        return r1
                    L49:
                        kotlin.Unit r4 = kotlin.Unit.f159932a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSourceImpl$manageBooking$$inlined$map$1.C122752.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super SDUITripsView> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iTripItemDetails.collect(new C122752(interfaceC5606j), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        });
    }

    @Override // com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSource
    @NotNull
    public InterfaceC5604i<SDUITripsView> pricingAndRewards(@NotNull String tripItemId, List<String> segments) {
        Intrinsics.checkNotNullParameter(tripItemId, "tripItemId");
        TripsViewDao tripsViewDao = this.dao;
        if (segments == null) {
            segments = C41063f.m123527n();
        }
        final InterfaceC5604i<TripDetails> interfaceC5604iTripItemDetails = tripsViewDao.tripItemDetails(tripItemId, 3, segments);
        return C5608k.m25707t(new InterfaceC5604i<SDUITripsView>() { // from class: com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$pricingAndRewards$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$pricingAndRewards$$inlined$map$1$2 */
            public static final class C122762<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$pricingAndRewards$$inlined$map$1$2", m123675f = "TripsViewOfflineDataSourceImpl.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$pricingAndRewards$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C122762.this.emit(null, this);
                    }
                }

                public C122762(InterfaceC5606j interfaceC5606j) {
                    this.$this_unsafeFlow = interfaceC5606j;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSourceImpl$pricingAndRewards$$inlined$map$1.C122762.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$pricingAndRewards$$inlined$map$1$2$1 r0 = (com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSourceImpl$pricingAndRewards$$inlined$map$1.C122762.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$pricingAndRewards$$inlined$map$1$2$1 r0 = new com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$pricingAndRewards$$inlined$map$1$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r6)
                        goto L49
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.m122984b(r6)
                        aw3.j r4 = r4.$this_unsafeFlow
                        com.expedia.bookings.sdui.db.dbo.TripDetails r5 = (com.expedia.bookings.sdui.p087db.dbo.TripDetails) r5
                        if (r5 == 0) goto L3f
                        com.expedia.bookings.data.sdui.trips.SDUITripsView r5 = r5.getTripsView()
                        goto L40
                    L3f:
                        r5 = 0
                    L40:
                        r0.label = r3
                        java.lang.Object r4 = r4.emit(r5, r0)
                        if (r4 != r1) goto L49
                        return r1
                    L49:
                        kotlin.Unit r4 = kotlin.Unit.f159932a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSourceImpl$pricingAndRewards$$inlined$map$1.C122762.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super SDUITripsView> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iTripItemDetails.collect(new C122762(interfaceC5606j), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        });
    }

    @Override // com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSource
    public Object saveFilteredTrips(@NotNull String str, @NotNull String str2, @NotNull SDUITripsView sDUITripsView, @NotNull Continuation<? super Unit> continuation) {
        Object objSaveFilteredTrips = this.dao.saveFilteredTrips(new FilteredTrips(str, str2, sDUITripsView), continuation);
        return objSaveFilteredTrips == C23268a.m68194g() ? objSaveFilteredTrips : Unit.f159932a;
    }

    @Override // com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSource
    public Object saveItemEmailItinerary(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull SDUITripsDrawer sDUITripsDrawer, @NotNull Continuation<? super Unit> continuation) {
        Object objSaveItemEmailItinerary = this.dao.saveItemEmailItinerary(new ItemEmailItinerary(str, str2, str3, sDUITripsDrawer), continuation);
        return objSaveItemEmailItinerary == C23268a.m68194g() ? objSaveItemEmailItinerary : Unit.f159932a;
    }

    @Override // com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSource
    public Object saveItemEssentialInfo(@NotNull String str, @NotNull SDUITripsView sDUITripsView, @NotNull Continuation<? super Unit> continuation) {
        Object objSaveTripItemDetails = this.dao.saveTripItemDetails(new TripDetails(str, sDUITripsView, 5, null, 8, null), continuation);
        return objSaveTripItemDetails == C23268a.m68194g() ? objSaveTripItemDetails : Unit.f159932a;
    }

    @Override // com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSource
    public Object saveItemManageGuests(@NotNull String str, @NotNull SDUITripsView sDUITripsView, @NotNull Continuation<? super Unit> continuation) {
        Object objSaveTripItemDetails = this.dao.saveTripItemDetails(new TripDetails(str, sDUITripsView, 6, null, 8, null), continuation);
        return objSaveTripItemDetails == C23268a.m68194g() ? objSaveTripItemDetails : Unit.f159932a;
    }

    @Override // com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSource
    public Object saveItemVoucher(@NotNull String str, @NotNull SDUITripsView sDUITripsView, @NotNull Continuation<? super Unit> continuation) {
        Object objSaveTripItemDetails = this.dao.saveTripItemDetails(new TripDetails(str, sDUITripsView, 4, null, 8, null), continuation);
        return objSaveTripItemDetails == C23268a.m68194g() ? objSaveTripItemDetails : Unit.f159932a;
    }

    @Override // com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSource
    public Object saveManageBooking(@NotNull String str, @NotNull SDUITripsView sDUITripsView, @NotNull Continuation<? super Unit> continuation) {
        Object objSaveTripItemDetails = this.dao.saveTripItemDetails(new TripDetails(str, sDUITripsView, 2, null, 8, null), continuation);
        return objSaveTripItemDetails == C23268a.m68194g() ? objSaveTripItemDetails : Unit.f159932a;
    }

    @Override // com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSource
    public Object savePendingInviteInfo(@NotNull String str, @NotNull SDUITripsView sDUITripsView, @NotNull Continuation<? super Unit> continuation) {
        Object objSavePendingInviteInfo = this.dao.savePendingInviteInfo(new TripDetails(str, sDUITripsView, 7, null, 8, null), continuation);
        return objSavePendingInviteInfo == C23268a.m68194g() ? objSavePendingInviteInfo : Unit.f159932a;
    }

    @Override // com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSource
    public Object savePricingAndRewards(@NotNull String str, @NotNull SDUITripsView sDUITripsView, @NotNull Continuation<? super Unit> continuation) {
        Object objSaveTripItemDetails = this.dao.saveTripItemDetails(new TripDetails(str, sDUITripsView, 3, null, 8, null), continuation);
        return objSaveTripItemDetails == C23268a.m68194g() ? objSaveTripItemDetails : Unit.f159932a;
    }

    @Override // com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSource
    public Object saveTripItemDetails(@NotNull String str, List<String> list, @NotNull SDUITripsView sDUITripsView, @NotNull Continuation<? super Unit> continuation) {
        TripsViewDao tripsViewDao = this.dao;
        if (list == null) {
            list = C41063f.m123527n();
        }
        Object objSaveTripItemDetails = tripsViewDao.saveTripItemDetails(new TripDetails(str, sDUITripsView, 1, list), continuation);
        return objSaveTripItemDetails == C23268a.m68194g() ? objSaveTripItemDetails : Unit.f159932a;
    }

    @Override // com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSource
    public Object saveTripOverview(@NotNull String str, @NotNull String str2, List<String> list, @NotNull SDUITripsView sDUITripsView, @NotNull Continuation<? super Unit> continuation) {
        TripsViewDao tripsViewDao = this.dao;
        if (list == null) {
            list = C41063f.m123527n();
        }
        Object objSaveTripOverview = tripsViewDao.saveTripOverview(new TripOverview(str, str2, list, sDUITripsView), continuation);
        return objSaveTripOverview == C23268a.m68194g() ? objSaveTripOverview : Unit.f159932a;
    }

    @Override // com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSource
    public Object saveTrips(@NotNull String str, @NotNull SDUITripsView sDUITripsView, List<String> list, @NotNull Continuation<? super Unit> continuation) {
        TripsViewDao tripsViewDao = this.dao;
        if (list == null) {
            list = C41063f.m123527n();
        }
        Object objSaveTrips = tripsViewDao.saveTrips(new Trips(str, sDUITripsView, list), continuation);
        return objSaveTrips == C23268a.m68194g() ? objSaveTrips : Unit.f159932a;
    }

    @Override // com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSource
    @NotNull
    public InterfaceC5604i<SDUITripsView> tripItemDetails(@NotNull String tripItemId, List<String> segments) {
        Intrinsics.checkNotNullParameter(tripItemId, "tripItemId");
        TripsViewDao tripsViewDao = this.dao;
        if (segments == null) {
            segments = C41063f.m123527n();
        }
        final InterfaceC5604i<TripDetails> interfaceC5604iTripItemDetails = tripsViewDao.tripItemDetails(tripItemId, 1, segments);
        return C5608k.m25707t(new InterfaceC5604i<SDUITripsView>() { // from class: com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$tripItemDetails$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$tripItemDetails$$inlined$map$1$2 */
            public static final class C122772<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$tripItemDetails$$inlined$map$1$2", m123675f = "TripsViewOfflineDataSourceImpl.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$tripItemDetails$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C122772.this.emit(null, this);
                    }
                }

                public C122772(InterfaceC5606j interfaceC5606j) {
                    this.$this_unsafeFlow = interfaceC5606j;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSourceImpl$tripItemDetails$$inlined$map$1.C122772.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$tripItemDetails$$inlined$map$1$2$1 r0 = (com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSourceImpl$tripItemDetails$$inlined$map$1.C122772.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$tripItemDetails$$inlined$map$1$2$1 r0 = new com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$tripItemDetails$$inlined$map$1$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r6)
                        goto L49
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.m122984b(r6)
                        aw3.j r4 = r4.$this_unsafeFlow
                        com.expedia.bookings.sdui.db.dbo.TripDetails r5 = (com.expedia.bookings.sdui.p087db.dbo.TripDetails) r5
                        if (r5 == 0) goto L3f
                        com.expedia.bookings.data.sdui.trips.SDUITripsView r5 = r5.getTripsView()
                        goto L40
                    L3f:
                        r5 = 0
                    L40:
                        r0.label = r3
                        java.lang.Object r4 = r4.emit(r5, r0)
                        if (r4 != r1) goto L49
                        return r1
                    L49:
                        kotlin.Unit r4 = kotlin.Unit.f159932a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSourceImpl$tripItemDetails$$inlined$map$1.C122772.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super SDUITripsView> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iTripItemDetails.collect(new C122772(interfaceC5606j), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        });
    }

    @Override // com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSource
    @NotNull
    public InterfaceC5604i<SDUITripsView> tripOverview(@NotNull String userId, @NotNull String tripViewId, List<String> segments) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        TripsViewDao tripsViewDao = this.dao;
        if (segments == null) {
            segments = C41063f.m123527n();
        }
        final InterfaceC5604i<TripOverview> interfaceC5604iTripOverview = tripsViewDao.tripOverview(userId, tripViewId, segments);
        return C5608k.m25707t(new InterfaceC5604i<SDUITripsView>() { // from class: com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$tripOverview$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$tripOverview$$inlined$map$1$2 */
            public static final class C122782<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$tripOverview$$inlined$map$1$2", m123675f = "TripsViewOfflineDataSourceImpl.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$tripOverview$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C122782.this.emit(null, this);
                    }
                }

                public C122782(InterfaceC5606j interfaceC5606j) {
                    this.$this_unsafeFlow = interfaceC5606j;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSourceImpl$tripOverview$$inlined$map$1.C122782.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$tripOverview$$inlined$map$1$2$1 r0 = (com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSourceImpl$tripOverview$$inlined$map$1.C122782.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$tripOverview$$inlined$map$1$2$1 r0 = new com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$tripOverview$$inlined$map$1$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r6)
                        goto L49
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.m122984b(r6)
                        aw3.j r4 = r4.$this_unsafeFlow
                        com.expedia.bookings.sdui.db.dbo.TripOverview r5 = (com.expedia.bookings.sdui.p087db.dbo.TripOverview) r5
                        if (r5 == 0) goto L3f
                        com.expedia.bookings.data.sdui.trips.SDUITripsView r5 = r5.getTripsView()
                        goto L40
                    L3f:
                        r5 = 0
                    L40:
                        r0.label = r3
                        java.lang.Object r4 = r4.emit(r5, r0)
                        if (r4 != r1) goto L49
                        return r1
                    L49:
                        kotlin.Unit r4 = kotlin.Unit.f159932a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSourceImpl$tripOverview$$inlined$map$1.C122782.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super SDUITripsView> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iTripOverview.collect(new C122782(interfaceC5606j), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        });
    }

    @Override // com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSource
    @NotNull
    public InterfaceC5604i<SDUITripsView> trips(@NotNull String userId, List<String> segments) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        TripsViewDao tripsViewDao = this.dao;
        if (segments == null) {
            segments = C41063f.m123527n();
        }
        final InterfaceC5604i<Trips> interfaceC5604iTripsView = tripsViewDao.tripsView(userId, segments);
        return C5608k.m25707t(new InterfaceC5604i<SDUITripsView>() { // from class: com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$trips$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$trips$$inlined$map$1$2 */
            public static final class C122792<T> implements InterfaceC5606j {
                final /* synthetic */ InterfaceC5606j $this_unsafeFlow;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$trips$$inlined$map$1$2", m123675f = "TripsViewOfflineDataSourceImpl.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$trips$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C122792.this.emit(null, this);
                    }
                }

                public C122792(InterfaceC5606j interfaceC5606j) {
                    this.$this_unsafeFlow = interfaceC5606j;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSourceImpl$trips$$inlined$map$1.C122792.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$trips$$inlined$map$1$2$1 r0 = (com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSourceImpl$trips$$inlined$map$1.C122792.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$trips$$inlined$map$1$2$1 r0 = new com.expedia.bookings.sdui.db.datasource.TripsViewOfflineDataSourceImpl$trips$$inlined$map$1$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r6)
                        goto L49
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.m122984b(r6)
                        aw3.j r4 = r4.$this_unsafeFlow
                        com.expedia.bookings.sdui.db.dbo.Trips r5 = (com.expedia.bookings.sdui.p087db.dbo.Trips) r5
                        if (r5 == 0) goto L3f
                        com.expedia.bookings.data.sdui.trips.SDUITripsView r5 = r5.getTripsView()
                        goto L40
                    L3f:
                        r5 = 0
                    L40:
                        r0.label = r3
                        java.lang.Object r4 = r4.emit(r5, r0)
                        if (r4 != r1) goto L49
                        return r1
                    L49:
                        kotlin.Unit r4 = kotlin.Unit.f159932a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSourceImpl$trips$$inlined$map$1.C122792.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super SDUITripsView> interfaceC5606j, Continuation continuation) {
                Object objCollect = interfaceC5604iTripsView.collect(new C122792(interfaceC5606j), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        });
    }
}
