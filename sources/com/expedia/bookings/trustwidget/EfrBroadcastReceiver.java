package com.expedia.bookings.trustwidget;

import android.content.Context;
import android.content.Intent;
import com.expedia.bookings.androidcommon.trustwidget.EFRPayloadConfiguration;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EfrBroadcastReceiver.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/trustwidget/EfrBroadcastReceiver;", "Lcom/expedia/bookings/androidcommon/receiver/BaseReceiver;", "<init>", "()V", "delegate", "Lcom/expedia/bookings/trustwidget/SendMessageEfrBroadcastReceiverDelegate;", "getDelegate", "()Lcom/expedia/bookings/trustwidget/SendMessageEfrBroadcastReceiverDelegate;", "setDelegate", "(Lcom/expedia/bookings/trustwidget/SendMessageEfrBroadcastReceiverDelegate;)V", "onReceive", "", "context", "Landroid/content/Context;", CancelUrlParams.intent, "Landroid/content/Intent;", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class EfrBroadcastReceiver extends Hilt_EfrBroadcastReceiver {

    @NotNull
    public static final String TRIGGER_REQUEST_ID = "SEND_MESSAGE_MUTATION_EFR";
    public SendMessageEfrBroadcastReceiverDelegate delegate;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: EfrBroadcastReceiver.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u0016\u0010\u0004\u001a\u00020\u00058\u0000X\u0081T¢\u0006\b\n\u0000\u0012\u0004\b\u0006\u0010\u0003¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/trustwidget/EfrBroadcastReceiver$Companion;", "", "<init>", "()V", "TRIGGER_REQUEST_ID", "", "getTRIGGER_REQUEST_ID$project_travelocityRelease$annotations", "triggerSendMessageBroadcast", "", "configOperation", "Lcom/expedia/bookings/androidcommon/trustwidget/EFRPayloadConfiguration;", "context", "Landroid/content/Context;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void triggerSendMessageBroadcast(@NotNull EFRPayloadConfiguration configOperation, @NotNull Context context) {
            Intrinsics.checkNotNullParameter(configOperation, "configOperation");
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) EfrBroadcastReceiver.class);
            intent.putExtra(EfrBroadcastReceiver.TRIGGER_REQUEST_ID, configOperation);
            context.sendBroadcast(intent);
        }

        private Companion() {
        }

        public static /* synthetic */ void getTRIGGER_REQUEST_ID$project_travelocityRelease$annotations() {
        }
    }

    @NotNull
    public final SendMessageEfrBroadcastReceiverDelegate getDelegate() {
        SendMessageEfrBroadcastReceiverDelegate sendMessageEfrBroadcastReceiverDelegate = this.delegate;
        if (sendMessageEfrBroadcastReceiverDelegate != null) {
            return sendMessageEfrBroadcastReceiverDelegate;
        }
        Intrinsics.m123828w("delegate");
        return null;
    }

    @Override // com.expedia.bookings.trustwidget.Hilt_EfrBroadcastReceiver, com.expedia.bookings.androidcommon.receiver.BaseReceiver, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        super.onReceive(context, intent);
        if (intent != null) {
            getDelegate().onReceive(intent);
        }
    }

    public final void setDelegate(@NotNull SendMessageEfrBroadcastReceiverDelegate sendMessageEfrBroadcastReceiverDelegate) {
        Intrinsics.checkNotNullParameter(sendMessageEfrBroadcastReceiverDelegate, "<set-?>");
        this.delegate = sendMessageEfrBroadcastReceiverDelegate;
    }
}
