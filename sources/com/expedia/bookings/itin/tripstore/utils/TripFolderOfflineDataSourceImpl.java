package com.expedia.bookings.itin.tripstore.utils;

import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.tripstore.data.ItinDetailsResponse;
import com.expedia.bookings.itin.tripstore.data.TripFolder;
import du3.C23268a;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.AbstractC84087k0;
import xv3.C84078i;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84103o0;

/* compiled from: TripFolderOfflineDataSource.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011R \u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00130\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R \u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00130\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/utils/TripFolderOfflineDataSourceImpl;", "Lcom/expedia/bookings/itin/tripstore/utils/TripFolderOfflineDataSource;", "Lcom/expedia/bookings/itin/tripstore/utils/FolderProvider;", "folderReader", "Lxv3/k0;", "dispatcher", "<init>", "(Lcom/expedia/bookings/itin/tripstore/utils/FolderProvider;Lxv3/k0;)V", "", "reloadFromDisk", "()V", "", "itinNumber", "Lcom/expedia/bookings/itin/tripstore/data/TripFolder;", "loadTripFolderFromItinNumber", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/bookings/itin/tripstore/utils/FolderProvider;", "Lxv3/k0;", "Law3/e0;", "", "_tripFolders", "Law3/e0;", "Law3/s0;", "getTripFolders", "()Law3/s0;", "tripFolders", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class TripFolderOfflineDataSourceImpl implements TripFolderOfflineDataSource {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC5597e0<List<TripFolder>> _tripFolders;

    @NotNull
    private final AbstractC84087k0 dispatcher;

    @NotNull
    private final FolderProvider folderReader;

    /* compiled from: TripFolderOfflineDataSource.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "Lcom/expedia/bookings/itin/tripstore/data/TripFolder;", "<anonymous>", "(Lxv3/o0;)Lcom/expedia/bookings/itin/tripstore/data/TripFolder;"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.itin.tripstore.utils.TripFolderOfflineDataSourceImpl$loadTripFolderFromItinNumber$2", m123675f = "TripFolderOfflineDataSource.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.itin.tripstore.utils.TripFolderOfflineDataSourceImpl$loadTripFolderFromItinNumber$2 */
    public static final class C115732 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super TripFolder>, Object> {
        final /* synthetic */ String $itinNumber;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C115732(String str, Continuation<? super C115732> continuation) {
            super(2, continuation);
            this.$itinNumber = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TripFolderOfflineDataSourceImpl.this.new C115732(this.$itinNumber, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            List<TripFolder> tripFolders = TripFolderOfflineDataSourceImpl.this.folderReader.getTripFolders();
            String str = this.$itinNumber;
            for (Object obj2 : tripFolders) {
                List<ItinDetailsResponse> tripDetails = ((TripFolder) obj2).getTripDetails();
                if (!(tripDetails instanceof Collection) || !tripDetails.isEmpty()) {
                    Iterator<T> it = tripDetails.iterator();
                    while (it.hasNext()) {
                        Itin itin = ((ItinDetailsResponse) it.next()).getItin();
                        if (Intrinsics.m123810e(itin != null ? itin.getTripNumber() : null, str)) {
                            return obj2;
                        }
                    }
                }
            }
            return null;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super TripFolder> continuation) {
            return ((C115732) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripFolderOfflineDataSource.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.itin.tripstore.utils.TripFolderOfflineDataSourceImpl$reloadFromDisk$1", m123675f = "TripFolderOfflineDataSource.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.itin.tripstore.utils.TripFolderOfflineDataSourceImpl$reloadFromDisk$1 */
    public static final class C115741 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C115741(Continuation<? super C115741> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TripFolderOfflineDataSourceImpl.this.new C115741(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            TripFolderOfflineDataSourceImpl.this._tripFolders.setValue(TripFolderOfflineDataSourceImpl.this.folderReader.getTripFolders());
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C115741) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public TripFolderOfflineDataSourceImpl(@NotNull FolderProvider folderReader, @NotNull AbstractC84087k0 dispatcher) {
        Intrinsics.checkNotNullParameter(folderReader, "folderReader");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.folderReader = folderReader;
        this.dispatcher = dispatcher;
        this._tripFolders = C5629u0.m25784a(C41063f.m123527n());
    }

    @Override // com.expedia.bookings.itin.tripstore.utils.TripFolderOfflineDataSource
    @NotNull
    public InterfaceC5625s0<List<TripFolder>> getTripFolders() {
        return this._tripFolders;
    }

    @Override // com.expedia.bookings.itin.tripstore.utils.TripFolderOfflineDataSource
    public Object loadTripFolderFromItinNumber(@NotNull String str, @NotNull Continuation<? super TripFolder> continuation) {
        return C84078i.m264606g(this.dispatcher, new C115732(str, null), continuation);
    }

    @Override // com.expedia.bookings.itin.tripstore.utils.TripFolderOfflineDataSource
    public void reloadFromDisk() {
        C84086k.m264625d(C84107p0.m264714a(this.dispatcher), null, null, new C115741(null), 3, null);
    }
}
