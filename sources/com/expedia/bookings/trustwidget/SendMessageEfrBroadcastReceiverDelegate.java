package com.expedia.bookings.trustwidget;

import android.content.Intent;
import android.os.Build;
import com.expedia.bookings.androidcommon.trustwidget.EFRPayloadConfiguration;
import com.expedia.bookings.androidcommon.trustwidget.EFRService;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: EfrBroadcastReceiver.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/trustwidget/SendMessageEfrBroadcastReceiverDelegate;", "", "sendMessageEFRService", "Lcom/expedia/bookings/androidcommon/trustwidget/EFRService;", "<init>", "(Lcom/expedia/bookings/androidcommon/trustwidget/EFRService;)V", "onReceive", "", CancelUrlParams.intent, "Landroid/content/Intent;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class SendMessageEfrBroadcastReceiverDelegate {
    public static final int $stable = 8;

    @NotNull
    private final EFRService sendMessageEFRService;

    public SendMessageEfrBroadcastReceiverDelegate(@NotNull EFRService sendMessageEFRService) {
        Intrinsics.checkNotNullParameter(sendMessageEFRService, "sendMessageEFRService");
        this.sendMessageEFRService = sendMessageEFRService;
    }

    public final void onReceive(@NotNull Intent intent) {
        Object serializableExtra;
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (Build.VERSION.SDK_INT >= 33) {
            serializableExtra = intent.getSerializableExtra(EfrBroadcastReceiver.TRIGGER_REQUEST_ID, EFRPayloadConfiguration.class);
        } else {
            Object serializableExtra2 = intent.getSerializableExtra(EfrBroadcastReceiver.TRIGGER_REQUEST_ID);
            if (!(serializableExtra2 instanceof EFRPayloadConfiguration)) {
                serializableExtra2 = null;
            }
            serializableExtra = (EFRPayloadConfiguration) serializableExtra2;
        }
        EFRPayloadConfiguration eFRPayloadConfiguration = (EFRPayloadConfiguration) serializableExtra;
        if (eFRPayloadConfiguration == null) {
            return;
        }
        this.sendMessageEFRService.postEfr(eFRPayloadConfiguration);
    }
}
