package com.p063eg.shareduicomponents.checkout.common.composable;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.p063eg.shareduicomponents.checkout.common.NoInternetFailureEvent;
import jm1.C37246k1;
import jm1.C37256n;
import jm1.C37264p1;
import jm1.InterfaceC37222e1;
import jm1.NoInternetFailurePayload;
import jm1.PaymentConflictSignalPayload;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import md0.xx1;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74589u;
import vj0.InterfaceC77835d;

/* compiled from: ComponentHelper.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u001aK\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000e\u001a5\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0000¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"", GraphQLAction.JSON_PROPERTY_OPERATION_NAME, "moduleName", "checkoutSessionId", "Lvj0/d;", "signal", "Ljm1/e1;", "networkStatusProvider", "Ltz2/u;", "telemetryProvider", "Lkotlin/Function0;", "", "block", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lvj0/d;Ljm1/e1;Ltz2/u;Lkotlin/jvm/functions/Function0;)V", "", "isPaypalTnlEnabled", "e", "(Ljava/lang/String;Lvj0/d;ZLkotlin/jvm/functions/Function0;)V", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: com.eg.shareduicomponents.checkout.common.composable.d */
/* loaded from: classes18.dex */
public final class C9039d {
    /* renamed from: c */
    public static final void m35723c(@NotNull final String operationName, @NotNull final String moduleName, @NotNull final String checkoutSessionId, @NotNull final InterfaceC77835d signal, @NotNull final InterfaceC37222e1 networkStatusProvider, @NotNull final InterfaceC74589u telemetryProvider, @NotNull final Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(operationName, "operationName");
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(checkoutSessionId, "checkoutSessionId");
        Intrinsics.checkNotNullParameter(signal, "signal");
        Intrinsics.checkNotNullParameter(networkStatusProvider, "networkStatusProvider");
        Intrinsics.checkNotNullParameter(telemetryProvider, "telemetryProvider");
        Intrinsics.checkNotNullParameter(block, "block");
        if (networkStatusProvider.isOnline().getValue().booleanValue()) {
            block.invoke();
        } else {
            signal.publish(new C37246k1(moduleName, new NoInternetFailurePayload(new Function0() { // from class: com.eg.shareduicomponents.checkout.common.composable.c
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C9039d.m35724d(operationName, moduleName, checkoutSessionId, signal, networkStatusProvider, telemetryProvider, block);
                }
            })));
            C37256n.m111425c(C37256n.f143137a, telemetryProvider, new NoInternetFailureEvent(moduleName, null, null, checkoutSessionId, xx1.f206408l, operationName, 6, null), null, 4, null);
        }
    }

    /* renamed from: d */
    public static final Unit m35724d(String str, String str2, String str3, InterfaceC77835d interfaceC77835d, InterfaceC37222e1 interfaceC37222e1, InterfaceC74589u interfaceC74589u, Function0 function0) {
        m35723c(str, str2, str3, interfaceC77835d, interfaceC37222e1, interfaceC74589u, function0);
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final void m35725e(@NotNull String moduleName, @NotNull InterfaceC77835d signal, boolean z14, @NotNull final Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(signal, "signal");
        Intrinsics.checkNotNullParameter(block, "block");
        if (z14) {
            signal.publish(new C37264p1(moduleName, new PaymentConflictSignalPayload(new Function0() { // from class: com.eg.shareduicomponents.checkout.common.composable.b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C9039d.m35726f(block);
                }
            })));
        } else {
            block.invoke();
        }
    }

    /* renamed from: f */
    public static final Unit m35726f(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }
}
