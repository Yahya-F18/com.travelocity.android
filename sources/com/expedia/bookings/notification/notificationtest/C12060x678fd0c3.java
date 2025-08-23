package com.expedia.bookings.notification.notificationtest;

import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import xv3.InterfaceC84103o0;

/* compiled from: NotificationMockTriggerUtil.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "Lcom/expedia/bookings/notification/notificationtest/TestNotificationSalesforceBearResponse;", "<anonymous>", "(Lxv3/o0;)Lcom/expedia/bookings/notification/notificationtest/TestNotificationSalesforceBearResponse;"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.bookings.notification.notificationtest.NotificationMockTriggerUtil$triggerSalesforceMockNotification$1$status$1$value$1", m123675f = "NotificationMockTriggerUtil.kt", m123676l = {24}, m123677m = "invokeSuspend")
/* renamed from: com.expedia.bookings.notification.notificationtest.NotificationMockTriggerUtil$triggerSalesforceMockNotification$1$status$1$value$1 */
/* loaded from: classes4.dex */
public final class C12060x678fd0c3 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super TestNotificationSalesforceBearResponse>, Object> {
    int label;
    final /* synthetic */ NotificationMockTriggerUtil this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12060x678fd0c3(NotificationMockTriggerUtil notificationMockTriggerUtil, Continuation<? super C12060x678fd0c3> continuation) {
        super(2, continuation);
        this.this$0 = notificationMockTriggerUtil;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C12060x678fd0c3(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 != 0) {
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            return obj;
        }
        ResultKt.m122984b(obj);
        MockNotificationSFService serviceSF = this.this$0.getServiceSF();
        TestNotificationSalesforceBearRequest testNotificationSalesforceBearRequest = new TestNotificationSalesforceBearRequest(null, null, null, null, 15, null);
        this.label = 1;
        Object notificationBear = serviceSF.getNotificationBear(testNotificationSalesforceBearRequest, this);
        return notificationBear == objM68194g ? objM68194g : notificationBear;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super TestNotificationSalesforceBearResponse> continuation) {
        return ((C12060x678fd0c3) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
