package com.expedia.bookings.notification.notificationtest;

import com.google.android.gms.maps.model.PinConfig;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import xv3.InterfaceC84131v0;

/* compiled from: NotificationMockTriggerUtil.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)Z"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.bookings.notification.notificationtest.NotificationMockTriggerUtil$triggerSalesforceMockNotification$1$status$1", m123675f = "NotificationMockTriggerUtil.kt", m123676l = {PinConfig.BITMAP_WIDTH_DP, 31}, m123677m = "invokeSuspend")
/* renamed from: com.expedia.bookings.notification.notificationtest.NotificationMockTriggerUtil$triggerSalesforceMockNotification$1$status$1 */
/* loaded from: classes4.dex */
public final class C12059x18e63ca9 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Boolean>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ NotificationMockTriggerUtil this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12059x18e63ca9(NotificationMockTriggerUtil notificationMockTriggerUtil, Continuation<? super C12059x18e63ca9> continuation) {
        super(2, continuation);
        this.this$0 = notificationMockTriggerUtil;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C12059x18e63ca9 c12059x18e63ca9 = new C12059x18e63ca9(this.this$0, continuation);
        c12059x18e63ca9.L$0 = obj;
        return c12059x18e63ca9;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objMo264749l;
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            InterfaceC84131v0 interfaceC84131v0M264623b = C84086k.m264623b((InterfaceC84103o0) this.L$0, null, null, new C12060x678fd0c3(this.this$0, null), 3, null);
            this.label = 1;
            objMo264749l = interfaceC84131v0M264623b.mo264749l(this);
            if (objMo264749l != objM68194g) {
            }
        }
        if (i14 != 1) {
            if (i14 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            return obj;
        }
        ResultKt.m122984b(obj);
        objMo264749l = obj;
        TestNotificationSalesForceRequest testNotificationSalesForceRequest = new TestNotificationSalesForceRequest(C41063f.m123521h("egaid:bex:" + this.this$0.getUserStateManager().getExpediaUserId(), "egaid:bex:432571619"), null, null, null, null, null, null, null, null, null, null, 2046, null);
        String str = "Bearer " + ((TestNotificationSalesforceBearResponse) objMo264749l).getAccessToken();
        MockNotificationSFService serviceSF = this.this$0.getServiceSF();
        this.label = 2;
        Object objTriggerNotificationSF = serviceSF.triggerNotificationSF(testNotificationSalesForceRequest, str, this);
        return objTriggerNotificationSF == objM68194g ? objM68194g : objTriggerNotificationSF;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Boolean> continuation) {
        return ((C12059x18e63ca9) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
