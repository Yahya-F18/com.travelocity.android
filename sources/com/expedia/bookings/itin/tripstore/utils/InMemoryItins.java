package com.expedia.bookings.itin.tripstore.utils;

import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5605i0;
import com.expedia.bookings.androidcommon.itin.ItinFiltersSource;
import com.expedia.bookings.androidcommon.itin.ItinSource;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.scheduler.RxScheduler;
import com.expedia.bookings.scheduler.RxSchedulers;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.DateTimeSource;
import du3.C23268a;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80849q;
import ws3.AbstractC80857y;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84103o0;
import zs3.InterfaceC88517g;

/* compiled from: InMemoryItins.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B3\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0014\u001a\u00020\u00132\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0016\u0010\u0011J\u0013\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0017\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0019R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001aR\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00130\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00130!8F¢\u0006\u0006\u001a\u0004\b\"\u0010#¨\u0006%"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/utils/InMemoryItins;", "", "Lcom/expedia/bookings/androidcommon/itin/ItinSource;", "jsonUtils", "Lcom/expedia/bookings/itin/tripstore/utils/TripSyncStateModel;", "tripSyncStateModel", "Lcom/expedia/bookings/androidcommon/itin/ItinFiltersSource;", "itinFilters", "Lcom/expedia/bookings/utils/DateTimeSource;", "dateTimeSource", "Lws3/y;", "ioScheduler", "<init>", "(Lcom/expedia/bookings/androidcommon/itin/ItinSource;Lcom/expedia/bookings/itin/tripstore/utils/TripSyncStateModel;Lcom/expedia/bookings/androidcommon/itin/ItinFiltersSource;Lcom/expedia/bookings/utils/DateTimeSource;Lws3/y;)V", "", "Lcom/expedia/bookings/itin/tripstore/data/Itin;", "fetchList", "()Ljava/util/List;", "itinList", "", "clearThenUpdateItinList", "(Ljava/util/List;)V", "getItins", "getUpcomingOrCurrentItins", "Lcom/expedia/bookings/androidcommon/itin/ItinSource;", "Lcom/expedia/bookings/androidcommon/itin/ItinFiltersSource;", "Lcom/expedia/bookings/utils/DateTimeSource;", "Law3/d0;", "_inMemoryItinsUpdated", "Law3/d0;", "", "modifiableList", "Ljava/util/List;", "Law3/i0;", "getInMemoryItinsUpdated", "()Law3/i0;", "inMemoryItinsUpdated", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class InMemoryItins {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5595d0<Unit> _inMemoryItinsUpdated;

    @NotNull
    private final DateTimeSource dateTimeSource;

    @NotNull
    private final ItinFiltersSource itinFilters;

    @NotNull
    private final ItinSource jsonUtils;

    @NotNull
    private final List<Itin> modifiableList;

    /* compiled from: InMemoryItins.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.itin.tripstore.utils.InMemoryItins$clearThenUpdateItinList$1", m123675f = "InMemoryItins.kt", m123676l = {Constants.ITIN_WEBVIEW_REFRESH_ON_EXIT_CODE}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.itin.tripstore.utils.InMemoryItins$clearThenUpdateItinList$1 */
    public static final class C115621 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C115621(Continuation<? super C115621> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return InMemoryItins.this.new C115621(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = InMemoryItins.this._inMemoryItinsUpdated;
                Unit unit = Unit.f159932a;
                this.label = 1;
                if (interfaceC5595d0.emit(unit, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C115621) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public InMemoryItins(@NotNull ItinSource jsonUtils, @NotNull TripSyncStateModel tripSyncStateModel, @NotNull ItinFiltersSource itinFilters, @NotNull DateTimeSource dateTimeSource, @RxScheduler(RxSchedulers.f48984IO) @NotNull AbstractC80857y ioScheduler) {
        Intrinsics.checkNotNullParameter(jsonUtils, "jsonUtils");
        Intrinsics.checkNotNullParameter(tripSyncStateModel, "tripSyncStateModel");
        Intrinsics.checkNotNullParameter(itinFilters, "itinFilters");
        Intrinsics.checkNotNullParameter(dateTimeSource, "dateTimeSource");
        Intrinsics.checkNotNullParameter(ioScheduler, "ioScheduler");
        this.jsonUtils = jsonUtils;
        this.itinFilters = itinFilters;
        this.dateTimeSource = dateTimeSource;
        this._inMemoryItinsUpdated = C5609k0.m25715b(0, 0, null, 7, null);
        this.modifiableList = new ArrayList();
        tripSyncStateModel.getSyncCompletedSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.tripstore.utils.InMemoryItins.1
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                InMemoryItins inMemoryItins = InMemoryItins.this;
                inMemoryItins.clearThenUpdateItinList(inMemoryItins.fetchList());
            }
        });
        AbstractC80849q.fromCallable(new Callable() { // from class: com.expedia.bookings.itin.tripstore.utils.a
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f48578d.fetchList();
            }
        }).subscribeOn(ioScheduler).subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.tripstore.utils.InMemoryItins.3
            @Override // zs3.InterfaceC88517g
            public final void accept(List<Itin> list) {
                InMemoryItins inMemoryItins = InMemoryItins.this;
                Intrinsics.m123812g(list);
                inMemoryItins.clearThenUpdateItinList(list);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void clearThenUpdateItinList(List<Itin> itinList) {
        this.modifiableList.clear();
        this.modifiableList.addAll(itinList);
        C84086k.m264625d(C84107p0.m264714a(C84060e1.m264496c()), null, null, new C115621(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<Itin> fetchList() {
        return this.jsonUtils.getItinList();
    }

    @NotNull
    public final InterfaceC5605i0<Unit> getInMemoryItinsUpdated() {
        return this._inMemoryItinsUpdated;
    }

    @NotNull
    public final synchronized List<Itin> getItins() {
        return CollectionsKt.m123352q1(this.modifiableList);
    }

    @NotNull
    public final synchronized List<Itin> getUpcomingOrCurrentItins() {
        ArrayList arrayList;
        List<Itin> list = this.modifiableList;
        arrayList = new ArrayList();
        for (Object obj : list) {
            if (this.itinFilters.getUpcomingAndCurrent().invoke((Itin) obj, this.dateTimeSource).booleanValue()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
