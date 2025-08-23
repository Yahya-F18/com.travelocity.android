package androidx.media3.p022ui;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.media3.common.util.C4197k0;
import p200e5.InterfaceC24027x;

/* loaded from: classes12.dex */
public class PlayerNotificationManager {

    public class NotificationBroadcastReceiver extends BroadcastReceiver {
        final /* synthetic */ PlayerNotificationManager this$0;

        private NotificationBroadcastReceiver(PlayerNotificationManager playerNotificationManager) {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            InterfaceC24027x interfaceC24027xM21810a = PlayerNotificationManager.m21810a(null);
            if (interfaceC24027xM21810a != null && PlayerNotificationManager.m21811b(null) && intent.getIntExtra("INSTANCE_ID", PlayerNotificationManager.m21812c(null)) == PlayerNotificationManager.m21812c(null)) {
                String action = intent.getAction();
                if ("androidx.media3.ui.notification.play".equals(action)) {
                    C4197k0.m19309y0(interfaceC24027xM21810a);
                    return;
                }
                if ("androidx.media3.ui.notification.pause".equals(action)) {
                    C4197k0.m19306x0(interfaceC24027xM21810a);
                    return;
                }
                if ("androidx.media3.ui.notification.prev".equals(action)) {
                    if (interfaceC24027xM21810a.mo70634s(7)) {
                        interfaceC24027xM21810a.mo70620O();
                        return;
                    }
                    return;
                }
                if ("androidx.media3.ui.notification.rewind".equals(action)) {
                    if (interfaceC24027xM21810a.mo70634s(11)) {
                        interfaceC24027xM21810a.mo70628l0();
                        return;
                    }
                    return;
                }
                if ("androidx.media3.ui.notification.ffwd".equals(action)) {
                    if (interfaceC24027xM21810a.mo70634s(12)) {
                        interfaceC24027xM21810a.mo70616I();
                        return;
                    }
                    return;
                }
                if ("androidx.media3.ui.notification.next".equals(action)) {
                    if (interfaceC24027xM21810a.mo70634s(9)) {
                        interfaceC24027xM21810a.mo70622W();
                    }
                } else {
                    if ("androidx.media3.ui.notification.stop".equals(action)) {
                        if (interfaceC24027xM21810a.mo70634s(3)) {
                            interfaceC24027xM21810a.stop();
                        }
                        if (interfaceC24027xM21810a.mo70634s(20)) {
                            interfaceC24027xM21810a.mo70618L();
                            return;
                        }
                        return;
                    }
                    if ("androidx.media3.ui.notification.dismiss".equals(action)) {
                        PlayerNotificationManager.m21813d(null, true);
                    } else if (action != null) {
                        PlayerNotificationManager.m21814e(null);
                    }
                }
            }
        }
    }

    /* renamed from: androidx.media3.ui.PlayerNotificationManager$b */
    public interface InterfaceC4543b {
    }

    /* renamed from: a */
    public static /* synthetic */ InterfaceC24027x m21810a(PlayerNotificationManager playerNotificationManager) {
        throw null;
    }

    /* renamed from: b */
    public static /* synthetic */ boolean m21811b(PlayerNotificationManager playerNotificationManager) {
        throw null;
    }

    /* renamed from: c */
    public static /* synthetic */ int m21812c(PlayerNotificationManager playerNotificationManager) {
        throw null;
    }

    /* renamed from: d */
    public static /* synthetic */ void m21813d(PlayerNotificationManager playerNotificationManager, boolean z14) {
        throw null;
    }

    /* renamed from: e */
    public static /* synthetic */ InterfaceC4543b m21814e(PlayerNotificationManager playerNotificationManager) {
        throw null;
    }
}
