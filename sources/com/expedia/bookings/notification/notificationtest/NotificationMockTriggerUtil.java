package com.expedia.bookings.notification.notificationtest;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.platformfeatures.user.IBaseUserStateManager;
import com.expedia.bookings.widget.UDSAlertDialogBuilder;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xv3.AbstractC84087k0;
import xv3.C84078i;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84103o0;

/* compiled from: NotificationMockTriggerUtil.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B-\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001aR\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/notification/notificationtest/NotificationMockTriggerUtil;", "", "Lcom/expedia/bookings/notification/notificationtest/MockNotificationSFService;", "serviceSF", "Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;", "userStateManager", "Lxv3/k0;", "mainCoroutineDispatcher", "ioCoroutineDispatcher", "<init>", "(Lcom/expedia/bookings/notification/notificationtest/MockNotificationSFService;Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;Lxv3/k0;Lxv3/k0;)V", "Landroid/content/Context;", "context", "", GrowthMobileProviderImpl.MESSAGE, "", "createAlertDialog", "(Landroid/content/Context;Ljava/lang/String;)V", "triggerSalesforceMockNotification", "(Landroid/content/Context;)V", "Lcom/expedia/bookings/notification/notificationtest/MockNotificationSFService;", "getServiceSF", "()Lcom/expedia/bookings/notification/notificationtest/MockNotificationSFService;", "Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;", "getUserStateManager", "()Lcom/expedia/bookings/platformfeatures/user/IBaseUserStateManager;", "Lxv3/k0;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class NotificationMockTriggerUtil {
    public static final int $stable = 8;

    @NotNull
    private final AbstractC84087k0 ioCoroutineDispatcher;

    @NotNull
    private final AbstractC84087k0 mainCoroutineDispatcher;

    @NotNull
    private final MockNotificationSFService serviceSF;

    @NotNull
    private final IBaseUserStateManager userStateManager;

    /* compiled from: NotificationMockTriggerUtil.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.notification.notificationtest.NotificationMockTriggerUtil$triggerSalesforceMockNotification$1", m123675f = "NotificationMockTriggerUtil.kt", m123676l = {22}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.notification.notificationtest.NotificationMockTriggerUtil$triggerSalesforceMockNotification$1 */
    public static final class C120581 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C120581(Context context, Continuation<? super C120581> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NotificationMockTriggerUtil.this.new C120581(this.$context, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                AbstractC84087k0 abstractC84087k0 = NotificationMockTriggerUtil.this.ioCoroutineDispatcher;
                C12059x18e63ca9 c12059x18e63ca9 = new C12059x18e63ca9(NotificationMockTriggerUtil.this, null);
                this.label = 1;
                obj = C84078i.m264606g(abstractC84087k0, c12059x18e63ca9, this);
                if (obj == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            NotificationMockTriggerUtil.this.createAlertDialog(this.$context, ((Boolean) obj).booleanValue() ? "The message has been scheduled successfully" : "Message cannot be scheduled because of some error");
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C120581) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public NotificationMockTriggerUtil(@NotNull MockNotificationSFService serviceSF, @NotNull IBaseUserStateManager userStateManager, @NotNull AbstractC84087k0 mainCoroutineDispatcher, @NotNull AbstractC84087k0 ioCoroutineDispatcher) {
        Intrinsics.checkNotNullParameter(serviceSF, "serviceSF");
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(ioCoroutineDispatcher, "ioCoroutineDispatcher");
        this.serviceSF = serviceSF;
        this.userStateManager = userStateManager;
        this.mainCoroutineDispatcher = mainCoroutineDispatcher;
        this.ioCoroutineDispatcher = ioCoroutineDispatcher;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void createAlertDialog(Context context, String message) {
        UDSAlertDialogBuilder uDSAlertDialogBuilder = new UDSAlertDialogBuilder(context, R.style.Theme.Material.Light.Dialog.Alert);
        uDSAlertDialogBuilder.setTitle((CharSequence) "Message trigger status");
        uDSAlertDialogBuilder.setMessage((CharSequence) message);
        uDSAlertDialogBuilder.setPositiveButton((CharSequence) context.getString(C10001R.string.button_text_ok), new DialogInterface.OnClickListener() { // from class: com.expedia.bookings.notification.notificationtest.b
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i14) {
                dialogInterface.dismiss();
            }
        });
        uDSAlertDialogBuilder.create().show();
    }

    @NotNull
    public final MockNotificationSFService getServiceSF() {
        return this.serviceSF;
    }

    @NotNull
    public final IBaseUserStateManager getUserStateManager() {
        return this.userStateManager;
    }

    public final void triggerSalesforceMockNotification(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C84086k.m264625d(C84107p0.m264714a(this.mainCoroutineDispatcher), null, null, new C120581(context, null), 3, null);
    }
}
