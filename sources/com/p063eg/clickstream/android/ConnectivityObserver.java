package com.p063eg.clickstream.android;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import aw3.C5608k;
import aw3.InterfaceC5604i;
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
import zv3.C88759r;
import zv3.InterfaceC88761t;

/* compiled from: ConnectivityObserver.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/eg/clickstream/android/ConnectivityObserver;", "", "Landroid/content/Context;", "context", "Landroid/net/NetworkRequest;", "networkRequest", "<init>", "(Landroid/content/Context;Landroid/net/NetworkRequest;)V", "Landroid/net/NetworkRequest;", "Landroid/net/ConnectivityManager;", "connectivityManager", "Landroid/net/ConnectivityManager;", "Law3/i;", "", "isConnected", "()Law3/i;", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes12.dex */
public final class ConnectivityObserver {

    @NotNull
    private final ConnectivityManager connectivityManager;

    @NotNull
    private final NetworkRequest networkRequest;

    /* compiled from: ConnectivityObserver.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lzv3/t;", "", "", "<anonymous>", "(Lzv3/t;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.eg.clickstream.android.ConnectivityObserver$isConnected$1", m123675f = "ConnectivityObserver.kt", m123676l = {58}, m123677m = "invokeSuspend")
    /* renamed from: com.eg.clickstream.android.ConnectivityObserver$isConnected$1 */
    public static final class C89621 extends SuspendLambda implements Function2<InterfaceC88761t<? super Boolean>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C89621(Continuation<? super C89621> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            C89621 c89621 = ConnectivityObserver.this.new C89621(continuation);
            c89621.L$0 = obj;
            return c89621;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v1, types: [android.net.ConnectivityManager$NetworkCallback, com.eg.clickstream.android.ConnectivityObserver$isConnected$1$callback$1] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                final InterfaceC88761t interfaceC88761t = (InterfaceC88761t) this.L$0;
                final ?? r14 = new ConnectivityManager.NetworkCallback() { // from class: com.eg.clickstream.android.ConnectivityObserver$isConnected$1$callback$1
                    @Override // android.net.ConnectivityManager.NetworkCallback
                    public void onAvailable(@NotNull Network network) {
                        Intrinsics.checkNotNullParameter(network, "network");
                        super.onAvailable(network);
                        interfaceC88761t.mo136338j(Boolean.TRUE);
                    }

                    @Override // android.net.ConnectivityManager.NetworkCallback
                    public void onCapabilitiesChanged(@NotNull Network network, @NotNull NetworkCapabilities networkCapabilities) {
                        Intrinsics.checkNotNullParameter(network, "network");
                        Intrinsics.checkNotNullParameter(networkCapabilities, "networkCapabilities");
                        super.onCapabilitiesChanged(network, networkCapabilities);
                        interfaceC88761t.mo136338j(Boolean.valueOf(networkCapabilities.hasCapability(16)));
                    }

                    @Override // android.net.ConnectivityManager.NetworkCallback
                    public void onLost(@NotNull Network network) {
                        Intrinsics.checkNotNullParameter(network, "network");
                        super.onLost(network);
                        interfaceC88761t.mo136338j(Boolean.FALSE);
                    }

                    @Override // android.net.ConnectivityManager.NetworkCallback
                    public void onUnavailable() {
                        super.onUnavailable();
                        interfaceC88761t.mo136338j(Boolean.FALSE);
                    }
                };
                ConnectivityObserver.this.connectivityManager.registerDefaultNetworkCallback(r14);
                final ConnectivityObserver connectivityObserver = ConnectivityObserver.this;
                Function0<Unit> function0 = new Function0<Unit>() { // from class: com.eg.clickstream.android.ConnectivityObserver.isConnected.1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.f159932a;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        connectivityObserver.connectivityManager.unregisterNetworkCallback(r14);
                    }
                };
                this.label = 1;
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
        public final Object invoke(@NotNull InterfaceC88761t<? super Boolean> interfaceC88761t, Continuation<? super Unit> continuation) {
            return ((C89621) create(interfaceC88761t, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public ConnectivityObserver(@NotNull Context context, @NotNull NetworkRequest networkRequest) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(networkRequest, "networkRequest");
        this.networkRequest = networkRequest;
        Object systemService = context.getSystemService("connectivity");
        Intrinsics.m123813h(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        this.connectivityManager = (ConnectivityManager) systemService;
    }

    @NotNull
    public final InterfaceC5604i<Boolean> isConnected() {
        return C5608k.m25684e(new C89621(null));
    }
}
