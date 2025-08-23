package si2;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import com.expedia.bookings.fragment.PendingPointsDialogFragment;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import si2.C68779c;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import zv3.C88759r;
import zv3.InterfaceC88761t;

/* compiled from: NetworkStateMonitor.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u000b*\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0018\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Lsi2/c;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Law3/i;", "Lsi2/a;", PhoneLaunchActivity.TAG, "()Law3/i;", "Landroid/net/NetworkCapabilities;", "", "d", "(Landroid/net/NetworkCapabilities;)Z", "Landroid/net/ConnectivityManager;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroid/net/ConnectivityManager;", "connectivityManager", "Landroid/net/ConnectivityManager$NetworkCallback;", "b", "Landroid/net/ConnectivityManager$NetworkCallback;", "networkCallback", "e", "()Z", "isNetworkConnected", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: si2.c */
/* loaded from: classes.dex */
public final class C68779c {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ConnectivityManager connectivityManager;

    /* renamed from: b, reason: from kotlin metadata */
    public ConnectivityManager.NetworkCallback networkCallback;

    /* compiled from: NetworkStateMonitor.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lzv3/t;", "Lsi2/a;", "", "<anonymous>", "(Lzv3/t;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.networkmonitor.NetworkStateMonitor$networkStatus$1", m123675f = "NetworkStateMonitor.kt", m123676l = {67}, m123677m = "invokeSuspend")
    /* renamed from: si2.c$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC88761t<? super EnumC68777a>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f275673d;

        /* renamed from: e */
        public /* synthetic */ Object f275674e;

        /* compiled from: NetworkStateMonitor.kt */
        @Metadata(m122959d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\u0006J\u000f\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"si2/c$a$a", "Landroid/net/ConnectivityManager$NetworkCallback;", "Landroid/net/Network;", "network", "", "onAvailable", "(Landroid/net/Network;)V", "", "maxMsToLive", "onLosing", "(Landroid/net/Network;I)V", "onLost", "onUnavailable", "()V", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: si2.c$a$a, reason: collision with other inner class name */
        public static final class C90131a extends ConnectivityManager.NetworkCallback {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC88761t<EnumC68777a> f275676a;

            /* compiled from: NetworkStateMonitor.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
            @DebugMetadata(m123674c = "com.eg.shareduicomponents.networkmonitor.NetworkStateMonitor$networkStatus$1$1$onAvailable$1", m123675f = "NetworkStateMonitor.kt", m123676l = {PendingPointsDialogFragment.CRUISE_DAYS}, m123677m = "invokeSuspend")
            /* renamed from: si2.c$a$a$a, reason: collision with other inner class name */
            public static final class C90132a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f275677d;

                /* renamed from: e */
                public final /* synthetic */ InterfaceC88761t<EnumC68777a> f275678e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C90132a(InterfaceC88761t<? super EnumC68777a> interfaceC88761t, Continuation<? super C90132a> continuation) {
                    super(2, continuation);
                    this.f275678e = interfaceC88761t;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C90132a(this.f275678e, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f275677d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        InterfaceC88761t<EnumC68777a> interfaceC88761t = this.f275678e;
                        EnumC68777a enumC68777a = EnumC68777a.f275664d;
                        this.f275677d = 1;
                        if (interfaceC88761t.mo136340t(enumC68777a, this) == objM68194g) {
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
                    return ((C90132a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* compiled from: NetworkStateMonitor.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
            @DebugMetadata(m123674c = "com.eg.shareduicomponents.networkmonitor.NetworkStateMonitor$networkStatus$1$1$onLosing$1", m123675f = "NetworkStateMonitor.kt", m123676l = {50}, m123677m = "invokeSuspend")
            /* renamed from: si2.c$a$a$b */
            public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f275679d;

                /* renamed from: e */
                public final /* synthetic */ InterfaceC88761t<EnumC68777a> f275680e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public b(InterfaceC88761t<? super EnumC68777a> interfaceC88761t, Continuation<? super b> continuation) {
                    super(2, continuation);
                    this.f275680e = interfaceC88761t;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new b(this.f275680e, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f275679d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        InterfaceC88761t<EnumC68777a> interfaceC88761t = this.f275680e;
                        EnumC68777a enumC68777a = EnumC68777a.f275666f;
                        this.f275679d = 1;
                        if (interfaceC88761t.mo136340t(enumC68777a, this) == objM68194g) {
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
                    return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* compiled from: NetworkStateMonitor.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
            @DebugMetadata(m123674c = "com.eg.shareduicomponents.networkmonitor.NetworkStateMonitor$networkStatus$1$1$onLost$1", m123675f = "NetworkStateMonitor.kt", m123676l = {55}, m123677m = "invokeSuspend")
            /* renamed from: si2.c$a$a$c */
            public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f275681d;

                /* renamed from: e */
                public final /* synthetic */ InterfaceC88761t<EnumC68777a> f275682e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public c(InterfaceC88761t<? super EnumC68777a> interfaceC88761t, Continuation<? super c> continuation) {
                    super(2, continuation);
                    this.f275682e = interfaceC88761t;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new c(this.f275682e, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f275681d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        InterfaceC88761t<EnumC68777a> interfaceC88761t = this.f275682e;
                        EnumC68777a enumC68777a = EnumC68777a.f275667g;
                        this.f275681d = 1;
                        if (interfaceC88761t.mo136340t(enumC68777a, this) == objM68194g) {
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
                    return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* compiled from: NetworkStateMonitor.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
            @DebugMetadata(m123674c = "com.eg.shareduicomponents.networkmonitor.NetworkStateMonitor$networkStatus$1$1$onUnavailable$1", m123675f = "NetworkStateMonitor.kt", m123676l = {60}, m123677m = "invokeSuspend")
            /* renamed from: si2.c$a$a$d */
            public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f275683d;

                /* renamed from: e */
                public final /* synthetic */ InterfaceC88761t<EnumC68777a> f275684e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public d(InterfaceC88761t<? super EnumC68777a> interfaceC88761t, Continuation<? super d> continuation) {
                    super(2, continuation);
                    this.f275684e = interfaceC88761t;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new d(this.f275684e, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f275683d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        InterfaceC88761t<EnumC68777a> interfaceC88761t = this.f275684e;
                        EnumC68777a enumC68777a = EnumC68777a.f275665e;
                        this.f275683d = 1;
                        if (interfaceC88761t.mo136340t(enumC68777a, this) == objM68194g) {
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
                    return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public C90131a(InterfaceC88761t<? super EnumC68777a> interfaceC88761t) {
                this.f275676a = interfaceC88761t;
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onAvailable(Network network) {
                Intrinsics.checkNotNullParameter(network, "network");
                super.onAvailable(network);
                InterfaceC88761t<EnumC68777a> interfaceC88761t = this.f275676a;
                C84086k.m264625d(interfaceC88761t, null, null, new C90132a(interfaceC88761t, null), 3, null);
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLosing(Network network, int maxMsToLive) {
                Intrinsics.checkNotNullParameter(network, "network");
                super.onLosing(network, maxMsToLive);
                InterfaceC88761t<EnumC68777a> interfaceC88761t = this.f275676a;
                C84086k.m264625d(interfaceC88761t, null, null, new b(interfaceC88761t, null), 3, null);
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLost(Network network) {
                Intrinsics.checkNotNullParameter(network, "network");
                super.onLost(network);
                InterfaceC88761t<EnumC68777a> interfaceC88761t = this.f275676a;
                C84086k.m264625d(interfaceC88761t, null, null, new c(interfaceC88761t, null), 3, null);
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onUnavailable() {
                super.onUnavailable();
                InterfaceC88761t<EnumC68777a> interfaceC88761t = this.f275676a;
                C84086k.m264625d(interfaceC88761t, null, null, new d(interfaceC88761t, null), 3, null);
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        /* renamed from: n */
        public static final Unit m214979n(C68779c c68779c) {
            ConnectivityManager connectivityManager = c68779c.connectivityManager;
            ConnectivityManager.NetworkCallback networkCallback = c68779c.networkCallback;
            if (networkCallback == null) {
                Intrinsics.m123828w("networkCallback");
                networkCallback = null;
            }
            connectivityManager.unregisterNetworkCallback(networkCallback);
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = C68779c.this.new a(continuation);
            aVar.f275674e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f275673d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC88761t interfaceC88761t = (InterfaceC88761t) this.f275674e;
                C68779c.this.networkCallback = new C90131a(interfaceC88761t);
                ConnectivityManager connectivityManager = C68779c.this.connectivityManager;
                ConnectivityManager.NetworkCallback networkCallback = C68779c.this.networkCallback;
                if (networkCallback == null) {
                    Intrinsics.m123828w("networkCallback");
                    networkCallback = null;
                }
                connectivityManager.registerDefaultNetworkCallback(networkCallback);
                final C68779c c68779c = C68779c.this;
                Function0 function0 = new Function0() { // from class: si2.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C68779c.a.m214979n(c68779c);
                    }
                };
                this.f275673d = 1;
                if (C88759r.m278961a(interfaceC88761t, function0, this) == objM68194g) {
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
        public final Object invoke(InterfaceC88761t<? super EnumC68777a> interfaceC88761t, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC88761t, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C68779c(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("connectivity");
        Intrinsics.m123813h(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        this.connectivityManager = (ConnectivityManager) systemService;
    }

    /* renamed from: d */
    public final boolean m214975d(NetworkCapabilities networkCapabilities) {
        return networkCapabilities != null && networkCapabilities.hasCapability(12) && networkCapabilities.hasCapability(16) && (networkCapabilities.hasTransport(1) || networkCapabilities.hasTransport(4) || networkCapabilities.hasTransport(0) || networkCapabilities.hasTransport(3));
    }

    /* renamed from: e */
    public final boolean m214976e() {
        ConnectivityManager connectivityManager = this.connectivityManager;
        return m214975d(connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork()));
    }

    @NotNull
    /* renamed from: f */
    public InterfaceC5604i<EnumC68777a> m214977f() {
        return C5608k.m25707t(C5608k.m25684e(new a(null)));
    }
}
