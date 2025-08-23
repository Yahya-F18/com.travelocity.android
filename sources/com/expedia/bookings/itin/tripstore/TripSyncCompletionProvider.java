package com.expedia.bookings.itin.tripstore;

import androidx.view.C4103j0;
import com.expedia.bookings.itin.tripstore.TripFoldersResult;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.tripstore.data.ItinDetailsResponse;
import com.expedia.bookings.itin.tripstore.data.TripFolderDetailsSyncResult;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifier;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: TripSyncCompletionProvider.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u000e\b\u0001\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ;\u0010\u0010\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\b0\u0012¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0017R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/TripSyncCompletionProvider;", "", "Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;", "itinIdentifier", "Landroidx/lifecycle/j0;", "Lcom/expedia/bookings/itin/tripstore/data/Itin;", "liveDataItin", "Lvt3/b;", "", "invalidDataSubject", "<init>", "(Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;Landroidx/lifecycle/j0;Lvt3/b;)V", "Lcom/expedia/bookings/itin/tripstore/data/TripFolderDetailsSyncResult;", "syncResult", "", "itinId", "handleTripFolderDetailsSyncResult", "(Lcom/expedia/bookings/itin/tripstore/data/TripFolderDetailsSyncResult;Ljava/lang/String;Lvt3/b;Landroidx/lifecycle/j0;)V", "Lkotlin/Function1;", "Lcom/expedia/bookings/itin/tripstore/TripFoldersResult;", "makeCallRefreshCompletion", "()Lkotlin/jvm/functions/Function1;", "Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;", "Landroidx/lifecycle/j0;", "Lvt3/b;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class TripSyncCompletionProvider {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<Unit> invalidDataSubject;

    @NotNull
    private final ItinIdentifier itinIdentifier;

    @NotNull
    private final C4103j0<Itin> liveDataItin;

    public TripSyncCompletionProvider(@NotNull ItinIdentifier itinIdentifier, @NotNull C4103j0<Itin> liveDataItin, @NotNull C78332b<Unit> invalidDataSubject) {
        Intrinsics.checkNotNullParameter(itinIdentifier, "itinIdentifier");
        Intrinsics.checkNotNullParameter(liveDataItin, "liveDataItin");
        Intrinsics.checkNotNullParameter(invalidDataSubject, "invalidDataSubject");
        this.itinIdentifier = itinIdentifier;
        this.liveDataItin = liveDataItin;
        this.invalidDataSubject = invalidDataSubject;
    }

    private final void handleTripFolderDetailsSyncResult(TripFolderDetailsSyncResult syncResult, String itinId, C78332b<Unit> invalidDataSubject, C4103j0<Itin> liveDataItin) {
        Object next;
        if (!(syncResult instanceof TripFolderDetailsSyncResult.Success)) {
            invalidDataSubject.onNext(Unit.f159932a);
            return;
        }
        Iterator<T> it = ((TripFolderDetailsSyncResult.Success) syncResult).getFolder().getTripDetails().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Itin itin = ((ItinDetailsResponse) next).getItin();
            if (Intrinsics.m123810e(itin != null ? itin.getTripId() : null, itinId)) {
                break;
            }
        }
        ItinDetailsResponse itinDetailsResponse = (ItinDetailsResponse) next;
        Itin itin2 = itinDetailsResponse != null ? itinDetailsResponse.getItin() : null;
        if (itin2 != null) {
            liveDataItin.mo18673n(itin2);
        } else {
            invalidDataSubject.onNext(Unit.f159932a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit makeCallRefreshCompletion$lambda$0(TripSyncCompletionProvider tripSyncCompletionProvider, TripFoldersResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result instanceof TripFoldersResult.Result) {
            tripSyncCompletionProvider.handleTripFolderDetailsSyncResult(((TripFoldersResult.Result) result).getResult(), tripSyncCompletionProvider.itinIdentifier.getItinId(), tripSyncCompletionProvider.invalidDataSubject, tripSyncCompletionProvider.liveDataItin);
        } else {
            tripSyncCompletionProvider.invalidDataSubject.onNext(Unit.f159932a);
        }
        return Unit.f159932a;
    }

    @NotNull
    public final Function1<TripFoldersResult, Unit> makeCallRefreshCompletion() {
        return new Function1() { // from class: com.expedia.bookings.itin.tripstore.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TripSyncCompletionProvider.makeCallRefreshCompletion$lambda$0(this.f48575d, (TripFoldersResult) obj);
            }
        };
    }
}
