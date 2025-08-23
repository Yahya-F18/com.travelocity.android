package androidx.room;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import androidx.room.C4750q;
import androidx.room.C4755u;
import androidx.room.InterfaceC4745l;
import androidx.room.InterfaceC4746m;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.realtime.Presence;
import java.util.Arrays;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: MultiInstanceInvalidationClient.kt */
@Metadata(m122959d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\u001f\u001a\n \u001d*\u0004\u0018\u00010\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001eR\"\u0010%\u001a\u00020 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010!\u001a\u0004\b\u0019\u0010\"\"\u0004\b#\u0010$R\"\u0010,\u001a\u00020&8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)\"\u0004\b*\u0010+R$\u00104\u001a\u0004\u0018\u00010-8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u0017\u00109\u001a\u0002058\u0006¢\u0006\f\n\u0004\b0\u00106\u001a\u0004\b7\u00108R\u0017\u0010?\u001a\u00020:8\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u0017\u0010D\u001a\u00020@8\u0006¢\u0006\f\n\u0004\b=\u0010A\u001a\u0004\bB\u0010CR\u0017\u0010I\u001a\u00020E8\u0006¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\b;\u0010HR\u0017\u0010J\u001a\u00020E8\u0006¢\u0006\f\n\u0004\b*\u0010G\u001a\u0004\b.\u0010H¨\u0006K"}, m122960d2 = {"Landroidx/room/u;", "", "Landroid/content/Context;", "context", "", "name", "Landroid/content/Intent;", "serviceIntent", "Landroidx/room/q;", "invalidationTracker", "Ljava/util/concurrent/Executor;", "executor", "<init>", "(Landroid/content/Context;Ljava/lang/String;Landroid/content/Intent;Landroidx/room/q;Ljava/util/concurrent/Executor;)V", "", "o", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "b", "Landroidx/room/q;", "e", "()Landroidx/room/q;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/concurrent/Executor;", "d", "()Ljava/util/concurrent/Executor;", "kotlin.jvm.PlatformType", "Landroid/content/Context;", "appContext", "", "I", "()I", "setClientId", "(I)V", Presence.GET_CLIENTID, "Landroidx/room/q$c;", PhoneLaunchActivity.TAG, "Landroidx/room/q$c;", "()Landroidx/room/q$c;", "l", "(Landroidx/room/q$c;)V", "observer", "Landroidx/room/m;", "g", "Landroidx/room/m;", "h", "()Landroidx/room/m;", "m", "(Landroidx/room/m;)V", "service", "Landroidx/room/l;", "Landroidx/room/l;", "getCallback", "()Landroidx/room/l;", "callback", "Ljava/util/concurrent/atomic/AtomicBoolean;", "i", "Ljava/util/concurrent/atomic/AtomicBoolean;", "j", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "stopped", "Landroid/content/ServiceConnection;", "Landroid/content/ServiceConnection;", "getServiceConnection", "()Landroid/content/ServiceConnection;", "serviceConnection", "Ljava/lang/Runnable;", "k", "Ljava/lang/Runnable;", "()Ljava/lang/Runnable;", "setUpRunnable", "removeObserverRunnable", "room-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.room.u */
/* loaded from: classes12.dex */
public final class C4755u {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String name;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C4750q invalidationTracker;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Executor executor;

    /* renamed from: d, reason: from kotlin metadata */
    public final Context appContext;

    /* renamed from: e, reason: from kotlin metadata */
    public int clientId;

    /* renamed from: f, reason: from kotlin metadata */
    public C4750q.c observer;

    /* renamed from: g, reason: from kotlin metadata */
    public InterfaceC4746m service;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC4745l callback;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final AtomicBoolean stopped;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final ServiceConnection serviceConnection;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Runnable setUpRunnable;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Runnable removeObserverRunnable;

    /* compiled from: MultiInstanceInvalidationClient.kt */
    @Metadata(m122959d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\b8PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\f"}, m122960d2 = {"androidx/room/u$a", "Landroidx/room/q$c;", "", "", "tables", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/Set;)V", "", "b", "()Z", "isRemote", "room-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.room.u$a */
    public static final class a extends C4750q.c {
        public a(String[] strArr) {
            super(strArr);
        }

        @Override // androidx.room.C4750q.c
        /* renamed from: b */
        public boolean mo22775b() {
            return true;
        }

        @Override // androidx.room.C4750q.c
        /* renamed from: c */
        public void mo22713c(@NotNull Set<String> tables) {
            Intrinsics.checkNotNullParameter(tables, "tables");
            if (C4755u.this.getStopped().get()) {
                return;
            }
            try {
                InterfaceC4746m service = C4755u.this.getService();
                if (service != null) {
                    service.mo22643F(C4755u.this.getClientId(), (String[]) tables.toArray(new String[0]));
                }
            } catch (RemoteException e14) {
                Log.w("ROOM", "Cannot broadcast invalidation", e14);
            }
        }
    }

    /* compiled from: MultiInstanceInvalidationClient.kt */
    @Metadata(m122959d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"androidx/room/u$b", "Landroidx/room/l$a;", "", "", "tables", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "([Ljava/lang/String;)V", "room-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.room.u$b */
    public static final class b extends InterfaceC4745l.a {
        public b() {
        }

        /* renamed from: U */
        public static final void m22796U(C4755u this$0, String[] tables) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(tables, "$tables");
            this$0.getInvalidationTracker().m22755m((String[]) Arrays.copyOf(tables, tables.length));
        }

        @Override // androidx.room.InterfaceC4745l
        /* renamed from: c */
        public void mo22736c(@NotNull final String[] tables) {
            Intrinsics.checkNotNullParameter(tables, "tables");
            Executor executor = C4755u.this.getExecutor();
            final C4755u c4755u = C4755u.this;
            executor.execute(new Runnable() { // from class: androidx.room.v
                @Override // java.lang.Runnable
                public final void run() {
                    C4755u.b.m22796U(c4755u, tables);
                }
            });
        }
    }

    /* compiled from: MultiInstanceInvalidationClient.kt */
    @Metadata(m122959d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"androidx/room/u$c", "Landroid/content/ServiceConnection;", "Landroid/content/ComponentName;", "name", "Landroid/os/IBinder;", "service", "", "onServiceConnected", "(Landroid/content/ComponentName;Landroid/os/IBinder;)V", "onServiceDisconnected", "(Landroid/content/ComponentName;)V", "room-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.room.u$c */
    public static final class c implements ServiceConnection {
        public c() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(@NotNull ComponentName name, @NotNull IBinder service) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(service, "service");
            C4755u.this.m22793m(InterfaceC4746m.a.m22738S(service));
            C4755u.this.getExecutor().execute(C4755u.this.getSetUpRunnable());
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(@NotNull ComponentName name) {
            Intrinsics.checkNotNullParameter(name, "name");
            C4755u.this.getExecutor().execute(C4755u.this.getRemoveObserverRunnable());
            C4755u.this.m22793m(null);
        }
    }

    public C4755u(@NotNull Context context, @NotNull String name, @NotNull Intent serviceIntent, @NotNull C4750q invalidationTracker, @NotNull Executor executor) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(serviceIntent, "serviceIntent");
        Intrinsics.checkNotNullParameter(invalidationTracker, "invalidationTracker");
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.name = name;
        this.invalidationTracker = invalidationTracker;
        this.executor = executor;
        Context applicationContext = context.getApplicationContext();
        this.appContext = applicationContext;
        this.callback = new b();
        this.stopped = new AtomicBoolean(false);
        c cVar = new c();
        this.serviceConnection = cVar;
        this.setUpRunnable = new Runnable() { // from class: androidx.room.s
            @Override // java.lang.Runnable
            public final void run() {
                C4755u.m22783n(this.f26231d);
            }
        };
        this.removeObserverRunnable = new Runnable() { // from class: androidx.room.t
            @Override // java.lang.Runnable
            public final void run() {
                C4755u.m22782k(this.f26232d);
            }
        };
        m22792l(new a((String[]) invalidationTracker.m22753k().keySet().toArray(new String[0])));
        applicationContext.bindService(serviceIntent, cVar, 1);
    }

    /* renamed from: k */
    public static final void m22782k(C4755u this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.invalidationTracker.m22758p(this$0.m22787f());
    }

    /* renamed from: n */
    public static final void m22783n(C4755u this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            InterfaceC4746m interfaceC4746m = this$0.service;
            if (interfaceC4746m != null) {
                this$0.clientId = interfaceC4746m.mo22644I(this$0.callback, this$0.name);
                this$0.invalidationTracker.m22745c(this$0.m22787f());
            }
        } catch (RemoteException e14) {
            Log.w("ROOM", "Cannot register multi-instance invalidation callback", e14);
        }
    }

    /* renamed from: c, reason: from getter */
    public final int getClientId() {
        return this.clientId;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final Executor getExecutor() {
        return this.executor;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final C4750q getInvalidationTracker() {
        return this.invalidationTracker;
    }

    @NotNull
    /* renamed from: f */
    public final C4750q.c m22787f() {
        C4750q.c cVar = this.observer;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.m123828w("observer");
        return null;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final Runnable getRemoveObserverRunnable() {
        return this.removeObserverRunnable;
    }

    /* renamed from: h, reason: from getter */
    public final InterfaceC4746m getService() {
        return this.service;
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final Runnable getSetUpRunnable() {
        return this.setUpRunnable;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final AtomicBoolean getStopped() {
        return this.stopped;
    }

    /* renamed from: l */
    public final void m22792l(@NotNull C4750q.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.observer = cVar;
    }

    /* renamed from: m */
    public final void m22793m(InterfaceC4746m interfaceC4746m) {
        this.service = interfaceC4746m;
    }

    /* renamed from: o */
    public final void m22794o() {
        if (this.stopped.compareAndSet(false, true)) {
            this.invalidationTracker.m22758p(m22787f());
            try {
                InterfaceC4746m interfaceC4746m = this.service;
                if (interfaceC4746m != null) {
                    interfaceC4746m.mo22645Q(this.callback, this.clientId);
                }
            } catch (RemoteException e14) {
                Log.w("ROOM", "Cannot unregister multi-instance invalidation callback", e14);
            }
            this.appContext.unbindService(this.serviceConnection);
        }
    }
}
