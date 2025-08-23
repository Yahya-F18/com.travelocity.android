package com.expedia.bookings.androidcommon.receiver;

import android.content.Context;
import android.content.Intent;
import com.expedia.bookings.androidcommon.gdpr.tcf.GdprConsentManager;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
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
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: TcfBroadcastReceiver.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\"\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0013\u001a\u00020\u00128\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/receiver/TcfBroadcastReceiver;", "Lcom/expedia/bookings/androidcommon/receiver/BaseReceiver;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", CancelUrlParams.intent, "", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "Lcom/expedia/bookings/androidcommon/gdpr/tcf/GdprConsentManager;", "gdprConsentManager", "Lcom/expedia/bookings/androidcommon/gdpr/tcf/GdprConsentManager;", "getGdprConsentManager", "()Lcom/expedia/bookings/androidcommon/gdpr/tcf/GdprConsentManager;", "setGdprConsentManager", "(Lcom/expedia/bookings/androidcommon/gdpr/tcf/GdprConsentManager;)V", "Lxv3/o0;", "coroutineScope", "Lxv3/o0;", "getCoroutineScope", "()Lxv3/o0;", "setCoroutineScope", "(Lxv3/o0;)V", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TcfBroadcastReceiver extends BaseReceiver {
    public static final int $stable = 8;
    public InterfaceC84103o0 coroutineScope;
    public GdprConsentManager gdprConsentManager;

    /* compiled from: TcfBroadcastReceiver.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.androidcommon.receiver.TcfBroadcastReceiver$onReceive$1", m123675f = "TcfBroadcastReceiver.kt", m123676l = {18}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.androidcommon.receiver.TcfBroadcastReceiver$onReceive$1 */
    public static final class C104681 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C104681(Continuation<? super C104681> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TcfBroadcastReceiver.this.new C104681(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                GdprConsentManager gdprConsentManager = TcfBroadcastReceiver.this.getGdprConsentManager();
                this.label = 1;
                if (gdprConsentManager.update(this) == objM68194g) {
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
            return ((C104681) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    @NotNull
    public final InterfaceC84103o0 getCoroutineScope() {
        InterfaceC84103o0 interfaceC84103o0 = this.coroutineScope;
        if (interfaceC84103o0 != null) {
            return interfaceC84103o0;
        }
        Intrinsics.m123828w("coroutineScope");
        return null;
    }

    @NotNull
    public final GdprConsentManager getGdprConsentManager() {
        GdprConsentManager gdprConsentManager = this.gdprConsentManager;
        if (gdprConsentManager != null) {
            return gdprConsentManager;
        }
        Intrinsics.m123828w("gdprConsentManager");
        return null;
    }

    @Override // com.expedia.bookings.androidcommon.receiver.BaseReceiver, android.content.BroadcastReceiver
    public void onReceive(@NotNull Context context, @NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onReceive(context, intent);
        C84086k.m264625d(getCoroutineScope(), null, null, new C104681(null), 3, null);
    }

    public final void setCoroutineScope(@NotNull InterfaceC84103o0 interfaceC84103o0) {
        Intrinsics.checkNotNullParameter(interfaceC84103o0, "<set-?>");
        this.coroutineScope = interfaceC84103o0;
    }

    public final void setGdprConsentManager(@NotNull GdprConsentManager gdprConsentManager) {
        Intrinsics.checkNotNullParameter(gdprConsentManager, "<set-?>");
        this.gdprConsentManager = gdprConsentManager;
    }
}
