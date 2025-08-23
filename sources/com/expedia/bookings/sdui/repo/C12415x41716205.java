package com.expedia.bookings.sdui.repo;

import aw3.InterfaceC5606j;
import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import com.expedia.bookings.data.sdui.trips.SDUITripsView;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.sdui.TripsViewItems;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Merge.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0010\b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0015\u0010\u0006\u001a\u00118\u0001¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0005H\n"}, m122960d2 = {"R", "T", "Law3/j;", "Lkotlin/ParameterName;", "name", "value", "it", "", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.bookings.sdui.repo.TripsViewItemsProviderImpl$loadTripsViewItems$$inlined$flatMapLatest$1", m123675f = "TripsViewItemsProvider.kt", m123676l = {190, 189}, m123677m = "invokeSuspend")
@SourceDebugExtension
/* renamed from: com.expedia.bookings.sdui.repo.TripsViewItemsProviderImpl$loadTripsViewItems$$inlined$flatMapLatest$1 */
/* loaded from: classes3.dex */
public final class C12415x41716205 extends SuspendLambda implements Function3<InterfaceC5606j<? super EGResult<? extends TripsViewItems>>, EGResult<? extends SDUITripsView>, Continuation<? super Unit>, Object> {
    final /* synthetic */ TripsViewArgs $args$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ TripsViewItemsProviderImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12415x41716205(Continuation continuation, TripsViewItemsProviderImpl tripsViewItemsProviderImpl, TripsViewArgs tripsViewArgs) {
        super(3, continuation);
        this.this$0 = tripsViewItemsProviderImpl;
        this.$args$inlined = tripsViewArgs;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(InterfaceC5606j<? super EGResult<? extends TripsViewItems>> interfaceC5606j, EGResult<? extends SDUITripsView> eGResult, Continuation<? super Unit> continuation) {
        C12415x41716205 c12415x41716205 = new C12415x41716205(continuation, this.this$0, this.$args$inlined);
        c12415x41716205.L$0 = interfaceC5606j;
        c12415x41716205.L$1 = eGResult;
        return c12415x41716205.invokeSuspend(Unit.f159932a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0048, code lost:
    
        if (aw3.C5608k.m25712y(r1, (aw3.InterfaceC5604i) r7, r6) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = du3.C23268a.m68194g()
            int r1 = r6.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L22
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.m122984b(r7)
            goto L4b
        L12:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1a:
            java.lang.Object r1 = r6.L$0
            aw3.j r1 = (aw3.InterfaceC5606j) r1
            kotlin.ResultKt.m122984b(r7)
            goto L3d
        L22:
            kotlin.ResultKt.m122984b(r7)
            java.lang.Object r7 = r6.L$0
            r1 = r7
            aw3.j r1 = (aw3.InterfaceC5606j) r1
            java.lang.Object r7 = r6.L$1
            com.expedia.bookings.platformfeatures.result.EGResult r7 = (com.expedia.bookings.platformfeatures.result.EGResult) r7
            com.expedia.bookings.sdui.repo.TripsViewItemsProviderImpl r4 = r6.this$0
            com.expedia.bookings.androidcommon.navigation.TripsViewArgs r5 = r6.$args$inlined
            r6.L$0 = r1
            r6.label = r3
            java.lang.Object r7 = com.expedia.bookings.sdui.repo.TripsViewItemsProviderImpl.access$concatCustomerNotificationAndCustomerNotificationBanner(r4, r7, r5, r6)
            if (r7 != r0) goto L3d
            goto L4a
        L3d:
            aw3.i r7 = (aw3.InterfaceC5604i) r7
            r3 = 0
            r6.L$0 = r3
            r6.label = r2
            java.lang.Object r6 = aw3.C5608k.m25712y(r1, r7, r6)
            if (r6 != r0) goto L4b
        L4a:
            return r0
        L4b:
            kotlin.Unit r6 = kotlin.Unit.f159932a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.repo.C12415x41716205.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
