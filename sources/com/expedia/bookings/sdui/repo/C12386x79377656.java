package com.expedia.bookings.sdui.repo;

import com.expedia.bookings.data.sdui.trips.SDUITripsView;
import com.expedia.bookings.sdui.p087db.datasource.TripsViewOfflineDataSource;
import du3.C23268a;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import xv3.InterfaceC84103o0;

/* compiled from: SDUITripsViewRepo.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V", "com/expedia/bookings/sdui/repo/SDUITripsViewRepoImpl$handleResponse$1"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$syncTripsOverview$lambda$39$$inlined$handleResponse$1", m123675f = "SDUITripsViewRepo.kt", m123676l = {1010}, m123677m = "invokeSuspend")
@SourceDebugExtension
/* renamed from: com.expedia.bookings.sdui.repo.SDUITripsViewRepoImpl$syncTripsOverview$lambda$39$$inlined$handleResponse$1 */
/* loaded from: classes3.dex */
public final class C12386x79377656 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ List $segments$inlined;
    final /* synthetic */ SDUITripsViewRepoImpl $this_runCatching$inlined;
    final /* synthetic */ String $tripViewId$inlined;
    final /* synthetic */ SDUITripsView $tripsView;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12386x79377656(SDUITripsView sDUITripsView, Continuation continuation, SDUITripsViewRepoImpl sDUITripsViewRepoImpl, String str, List list) {
        super(2, continuation);
        this.$tripsView = sDUITripsView;
        this.$this_runCatching$inlined = sDUITripsViewRepoImpl;
        this.$tripViewId$inlined = str;
        this.$segments$inlined = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C12386x79377656(this.$tripsView, continuation, this.$this_runCatching$inlined, this.$tripViewId$inlined, this.$segments$inlined);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            SDUITripsView sDUITripsView = this.$tripsView;
            TripsViewOfflineDataSource tripsViewOfflineDataSource = this.$this_runCatching$inlined.offlineDataSource;
            String expediaUserId = this.$this_runCatching$inlined.userState.getExpediaUserId();
            if (expediaUserId == null) {
                expediaUserId = "";
            }
            String str = this.$tripViewId$inlined;
            List<String> list = this.$segments$inlined;
            this.label = 1;
            if (tripsViewOfflineDataSource.saveTripOverview(expediaUserId, str, list, sDUITripsView, this) == objM68194g) {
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
        return ((C12386x79377656) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
