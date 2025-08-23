package com.expedia.bookings.itin.tripstore.schedule;

import android.content.Context;
import androidx.work.AbstractC4956u;
import androidx.work.C4902g;
import androidx.work.WorkerParameters;
import androidx.work.rxjava3.RxWorker;
import com.expedia.bookings.dagger.TripsDependencyInjector;
import com.expedia.bookings.itin.tripstore.data.TripFolderDetailsSyncResult;
import com.expedia.bookings.itin.tripstore.utils.ITripSyncManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80858z;
import zs3.InterfaceC88525o;

/* compiled from: TripFolderSyncWork.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001b\u0010\u0011\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/schedule/TripFolderSyncWork;", "Landroidx/work/rxjava3/RxWorker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "parameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Lws3/z;", "Landroidx/work/u$a;", "createWork", "()Lws3/z;", "Lcom/expedia/bookings/itin/tripstore/utils/ITripSyncManager;", "tripSyncManager$delegate", "Lkotlin/Lazy;", "getTripSyncManager", "()Lcom/expedia/bookings/itin/tripstore/utils/ITripSyncManager;", "tripSyncManager", "DataMapper", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class TripFolderSyncWork extends RxWorker {

    @NotNull
    private static final String TRIP_FOLDER_ID_KEY = "TRIP_FOLDER_ID_KEY";

    /* renamed from: tripSyncManager$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy tripSyncManager;

    /* renamed from: DataMapper, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: TripFolderSyncWork.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/schedule/TripFolderSyncWork$DataMapper;", "", "<init>", "()V", "", "tripFolderId", "Landroidx/work/g;", "toInputData", "(Ljava/lang/String;)Landroidx/work/g;", "data", "fromInputData", "(Landroidx/work/g;)Ljava/lang/String;", TripFolderSyncWork.TRIP_FOLDER_ID_KEY, "Ljava/lang/String;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.bookings.itin.tripstore.schedule.TripFolderSyncWork$DataMapper, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String fromInputData(@NotNull C4902g data) {
            Intrinsics.checkNotNullParameter(data, "data");
            String strM23394j = data.m23394j(TripFolderSyncWork.TRIP_FOLDER_ID_KEY);
            if (strM23394j != null) {
                return strM23394j;
            }
            throw new IllegalStateException("TRIP_FOLDER_ID_KEY not found in " + data);
        }

        @NotNull
        public final C4902g toInputData(@NotNull String tripFolderId) throws Throwable {
            Intrinsics.checkNotNullParameter(tripFolderId, "tripFolderId");
            C4902g c4902gM23396a = new C4902g.a().m23400e(TripFolderSyncWork.TRIP_FOLDER_ID_KEY, tripFolderId).m23396a();
            Intrinsics.checkNotNullExpressionValue(c4902gM23396a, "build(...)");
            return c4902gM23396a;
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TripFolderSyncWork(@NotNull Context context, @NotNull WorkerParameters parameters) {
        super(context, parameters);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        this.tripSyncManager = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.itin.tripstore.schedule.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TripFolderSyncWork.tripSyncManager_delegate$lambda$0();
            }
        });
    }

    private final ITripSyncManager getTripSyncManager() {
        return (ITripSyncManager) this.tripSyncManager.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ITripSyncManager tripSyncManager_delegate$lambda$0() {
        return TripsDependencyInjector.INSTANCE.getTripsDependencies().tripSyncManager();
    }

    @Override // androidx.work.rxjava3.RxWorker
    @NotNull
    public AbstractC80858z<AbstractC4956u.a> createWork() {
        if (getRunAttemptCount() >= 3) {
            AbstractC80858z<AbstractC4956u.a> abstractC80858zM255835l = AbstractC80858z.m255835l(AbstractC4956u.a.m23592a());
            Intrinsics.checkNotNullExpressionValue(abstractC80858zM255835l, "just(...)");
            return abstractC80858zM255835l;
        }
        Companion companion = INSTANCE;
        C4902g inputData = getInputData();
        Intrinsics.checkNotNullExpressionValue(inputData, "getInputData(...)");
        AbstractC80858z abstractC80858zM255843m = getTripSyncManager().fetchTripFolderDetailsFromApi(companion.fromInputData(inputData), true).m255843m(new InterfaceC88525o() { // from class: com.expedia.bookings.itin.tripstore.schedule.TripFolderSyncWork.createWork.1
            @Override // zs3.InterfaceC88525o
            public final AbstractC4956u.a apply(TripFolderDetailsSyncResult it) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (it instanceof TripFolderDetailsSyncResult.Success) {
                    return AbstractC4956u.a.m23594c();
                }
                if (it instanceof TripFolderDetailsSyncResult.Error) {
                    return AbstractC4956u.a.m23593b();
                }
                throw new NoWhenBranchMatchedException();
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC80858zM255843m, "map(...)");
        return abstractC80858zM255843m;
    }
}
