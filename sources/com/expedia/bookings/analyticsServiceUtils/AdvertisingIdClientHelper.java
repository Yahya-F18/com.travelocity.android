package com.expedia.bookings.analyticsServiceUtils;

import android.content.Context;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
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
import xv3.InterfaceC84103o0;

/* compiled from: AdvertisingIdClientHelper.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\t\u001a\u0004\u0018\u00010\bH\u0086@¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/analyticsServiceUtils/AdvertisingIdClientHelper;", "", "Landroid/content/Context;", "context", "Lxv3/k0;", "dispatcher", "<init>", "(Landroid/content/Context;Lxv3/k0;)V", "Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;", "getAdId", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "Lxv3/k0;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class AdvertisingIdClientHelper {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    @NotNull
    private final AbstractC84087k0 dispatcher;

    /* compiled from: AdvertisingIdClientHelper.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;", "<anonymous>", "(Lxv3/o0;)Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.analyticsServiceUtils.AdvertisingIdClientHelper$getAdId$2", m123675f = "AdvertisingIdClientHelper.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.analyticsServiceUtils.AdvertisingIdClientHelper$getAdId$2 */
    public static final class C99962 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super AdvertisingIdClient.Info>, Object> {
        int label;

        public C99962(Continuation<? super C99962> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AdvertisingIdClientHelper.this.new C99962(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            try {
                return AdvertisingIdClient.getAdvertisingIdInfo(AdvertisingIdClientHelper.this.context);
            } catch (Exception unused) {
                return null;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super AdvertisingIdClient.Info> continuation) {
            return ((C99962) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public AdvertisingIdClientHelper(@NotNull Context context, @NotNull AbstractC84087k0 dispatcher) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.context = context;
        this.dispatcher = dispatcher;
    }

    public final Object getAdId(@NotNull Continuation<? super AdvertisingIdClient.Info> continuation) {
        return C84078i.m264606g(this.dispatcher, new C99962(null), continuation);
    }
}
