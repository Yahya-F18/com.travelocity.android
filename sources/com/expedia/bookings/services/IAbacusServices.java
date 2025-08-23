package com.expedia.bookings.services;

import com.expedia.bookings.data.abacus.AbacusAndFeatureConfigResponse;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: IAbacusServices.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J?\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH&¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\nH&¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/services/IAbacusServices;", "", "", "timeout", "Ljava/util/concurrent/TimeUnit;", "timeUnit", "Lws3/x;", "Lcom/expedia/bookings/data/abacus/AbacusAndFeatureConfigResponse;", "observer", "Lkotlin/Function0;", "", "timeoutHandler", "Lxs3/c;", "evaluateAbTestAndFeatureConfig", "(JLjava/util/concurrent/TimeUnit;Lws3/x;Lkotlin/jvm/functions/Function0;)Lxs3/c;", "disposeObservable", "()V", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface IAbacusServices {

    /* compiled from: IAbacusServices.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ InterfaceC83962c evaluateAbTestAndFeatureConfig$default(IAbacusServices iAbacusServices, long j14, TimeUnit timeUnit, InterfaceC80856x interfaceC80856x, Function0 function0, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: evaluateAbTestAndFeatureConfig");
            }
            if ((i14 & 8) != 0) {
                function0 = null;
            }
            return iAbacusServices.evaluateAbTestAndFeatureConfig(j14, timeUnit, interfaceC80856x, function0);
        }
    }

    void disposeObservable();

    @NotNull
    InterfaceC83962c evaluateAbTestAndFeatureConfig(long timeout, @NotNull TimeUnit timeUnit, @NotNull InterfaceC80856x<AbacusAndFeatureConfigResponse> observer, Function0<Unit> timeoutHandler);
}
