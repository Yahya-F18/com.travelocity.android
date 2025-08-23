package androidx.room;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.util.Log;
import androidx.room.InterfaceC4746m;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.realtime.Presence;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MultiInstanceInvalidationService.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\u000f\u001a\u00020\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\n\u0010\u000eR&\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00110\u00108\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R \u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006\""}, m122960d2 = {"Landroidx/room/MultiInstanceInvalidationService;", "Landroid/app/Service;", "<init>", "()V", "Landroid/content/Intent;", CancelUrlParams.intent, "Landroid/os/IBinder;", "onBind", "(Landroid/content/Intent;)Landroid/os/IBinder;", "", "d", "I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()I", "(I)V", "maxClientId", "", "", "e", "Ljava/util/Map;", "b", "()Ljava/util/Map;", "clientNames", "Landroid/os/RemoteCallbackList;", "Landroidx/room/l;", PhoneLaunchActivity.TAG, "Landroid/os/RemoteCallbackList;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Landroid/os/RemoteCallbackList;", "callbackList", "Landroidx/room/m$a;", "g", "Landroidx/room/m$a;", "binder", "room-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes12.dex */
public final class MultiInstanceInvalidationService extends Service {

    /* renamed from: d, reason: from kotlin metadata */
    public int maxClientId;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Map<Integer, String> clientNames = new LinkedHashMap();

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final RemoteCallbackList<InterfaceC4745l> callbackList = new RemoteCallbackListC4720b();

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC4746m.a binder = new BinderC4719a();

    /* compiled from: MultiInstanceInvalidationService.kt */
    @Metadata(m122959d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u000f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00062\u000e\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"androidx/room/MultiInstanceInvalidationService$a", "Landroidx/room/m$a;", "Landroidx/room/l;", "callback", "", "name", "", "I", "(Landroidx/room/l;Ljava/lang/String;)I", Presence.GET_CLIENTID, "", "Q", "(Landroidx/room/l;I)V", "", "tables", "F", "(I[Ljava/lang/String;)V", "room-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.room.MultiInstanceInvalidationService$a */
    public static final class BinderC4719a extends InterfaceC4746m.a {
        public BinderC4719a() {
        }

        @Override // androidx.room.InterfaceC4746m
        /* renamed from: F */
        public void mo22643F(int clientId, @NotNull String[] tables) {
            Intrinsics.checkNotNullParameter(tables, "tables");
            RemoteCallbackList<InterfaceC4745l> remoteCallbackListM22639a = MultiInstanceInvalidationService.this.m22639a();
            MultiInstanceInvalidationService multiInstanceInvalidationService = MultiInstanceInvalidationService.this;
            synchronized (remoteCallbackListM22639a) {
                String str = multiInstanceInvalidationService.m22640b().get(Integer.valueOf(clientId));
                if (str == null) {
                    Log.w("ROOM", "Remote invalidation client ID not registered");
                    return;
                }
                int iBeginBroadcast = multiInstanceInvalidationService.m22639a().beginBroadcast();
                for (int i14 = 0; i14 < iBeginBroadcast; i14++) {
                    try {
                        Object broadcastCookie = multiInstanceInvalidationService.m22639a().getBroadcastCookie(i14);
                        Intrinsics.m123813h(broadcastCookie, "null cannot be cast to non-null type kotlin.Int");
                        Integer num = (Integer) broadcastCookie;
                        int iIntValue = num.intValue();
                        String str2 = multiInstanceInvalidationService.m22640b().get(num);
                        if (clientId != iIntValue && Intrinsics.m123810e(str, str2)) {
                            try {
                                ((InterfaceC4745l) multiInstanceInvalidationService.m22639a().getBroadcastItem(i14)).mo22736c(tables);
                            } catch (RemoteException e14) {
                                Log.w("ROOM", "Error invoking a remote callback", e14);
                            }
                        }
                    } catch (Throwable th4) {
                        multiInstanceInvalidationService.m22639a().finishBroadcast();
                        throw th4;
                    }
                }
                multiInstanceInvalidationService.m22639a().finishBroadcast();
                Unit unit = Unit.f159932a;
            }
        }

        @Override // androidx.room.InterfaceC4746m
        /* renamed from: I */
        public int mo22644I(@NotNull InterfaceC4745l callback, String name) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            int i14 = 0;
            if (name == null) {
                return 0;
            }
            RemoteCallbackList<InterfaceC4745l> remoteCallbackListM22639a = MultiInstanceInvalidationService.this.m22639a();
            MultiInstanceInvalidationService multiInstanceInvalidationService = MultiInstanceInvalidationService.this;
            synchronized (remoteCallbackListM22639a) {
                try {
                    multiInstanceInvalidationService.m22642d(multiInstanceInvalidationService.getMaxClientId() + 1);
                    int maxClientId = multiInstanceInvalidationService.getMaxClientId();
                    if (multiInstanceInvalidationService.m22639a().register(callback, Integer.valueOf(maxClientId))) {
                        multiInstanceInvalidationService.m22640b().put(Integer.valueOf(maxClientId), name);
                        i14 = maxClientId;
                    } else {
                        multiInstanceInvalidationService.m22642d(multiInstanceInvalidationService.getMaxClientId() - 1);
                        multiInstanceInvalidationService.getMaxClientId();
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
            return i14;
        }

        @Override // androidx.room.InterfaceC4746m
        /* renamed from: Q */
        public void mo22645Q(@NotNull InterfaceC4745l callback, int clientId) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            RemoteCallbackList<InterfaceC4745l> remoteCallbackListM22639a = MultiInstanceInvalidationService.this.m22639a();
            MultiInstanceInvalidationService multiInstanceInvalidationService = MultiInstanceInvalidationService.this;
            synchronized (remoteCallbackListM22639a) {
                multiInstanceInvalidationService.m22639a().unregister(callback);
                multiInstanceInvalidationService.m22640b().remove(Integer.valueOf(clientId));
            }
        }
    }

    /* compiled from: MultiInstanceInvalidationService.kt */
    @Metadata(m122959d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"androidx/room/MultiInstanceInvalidationService$b", "Landroid/os/RemoteCallbackList;", "Landroidx/room/l;", "callback", "", "cookie", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/room/l;Ljava/lang/Object;)V", "room-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.room.MultiInstanceInvalidationService$b */
    public static final class RemoteCallbackListC4720b extends RemoteCallbackList<InterfaceC4745l> {
        public RemoteCallbackListC4720b() {
        }

        @Override // android.os.RemoteCallbackList
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onCallbackDied(@NotNull InterfaceC4745l callback, @NotNull Object cookie) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            Intrinsics.checkNotNullParameter(cookie, "cookie");
            MultiInstanceInvalidationService.this.m22640b().remove((Integer) cookie);
        }
    }

    @NotNull
    /* renamed from: a */
    public final RemoteCallbackList<InterfaceC4745l> m22639a() {
        return this.callbackList;
    }

    @NotNull
    /* renamed from: b */
    public final Map<Integer, String> m22640b() {
        return this.clientNames;
    }

    /* renamed from: c, reason: from getter */
    public final int getMaxClientId() {
        return this.maxClientId;
    }

    /* renamed from: d */
    public final void m22642d(int i14) {
        this.maxClientId = i14;
    }

    @Override // android.app.Service
    @NotNull
    public IBinder onBind(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        return this.binder;
    }
}
