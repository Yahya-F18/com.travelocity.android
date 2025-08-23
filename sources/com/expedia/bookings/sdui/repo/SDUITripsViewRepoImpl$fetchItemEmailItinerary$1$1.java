package com.expedia.bookings.sdui.repo;

import com.expedia.bookings.data.sdui.trips.SDUITripsDrawer;
import com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSource;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import xv3.InterfaceC84103o0;

/* compiled from: SDUITripsViewRepo.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$fetchItemEmailItinerary$1$1", m123675f = "SDUITripsViewRepo.kt", m123676l = {904}, m123677m = "invokeSuspend")
/* loaded from: classes3.dex */
public final class SDUITripsViewRepoImpl$fetchItemEmailItinerary$1$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $tripItemId;
    final /* synthetic */ String $tripViewId;
    final /* synthetic */ SDUITripsDrawer $tripsDrawer;
    int label;
    final /* synthetic */ SDUITripsViewRepoImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SDUITripsViewRepoImpl$fetchItemEmailItinerary$1$1(SDUITripsViewRepoImpl sDUITripsViewRepoImpl, String str, String str2, SDUITripsDrawer sDUITripsDrawer, Continuation<? super SDUITripsViewRepoImpl$fetchItemEmailItinerary$1$1> continuation) {
        super(2, continuation);
        this.this$0 = sDUITripsViewRepoImpl;
        this.$tripViewId = str;
        this.$tripItemId = str2;
        this.$tripsDrawer = sDUITripsDrawer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SDUITripsViewRepoImpl$fetchItemEmailItinerary$1$1(this.this$0, this.$tripViewId, this.$tripItemId, this.$tripsDrawer, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            TripsViewOfflineDataSource tripsViewOfflineDataSource = this.this$0.offlineDataSource;
            String str = this.$tripViewId;
            String str2 = this.$tripItemId;
            String strUserId = this.this$0.userId();
            SDUITripsDrawer sDUITripsDrawer = this.$tripsDrawer;
            this.label = 1;
            if (tripsViewOfflineDataSource.saveItemEmailItinerary(str, str2, strUserId, sDUITripsDrawer, this) == objM68194g) {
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
        return ((SDUITripsViewRepoImpl$fetchItemEmailItinerary$1$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
