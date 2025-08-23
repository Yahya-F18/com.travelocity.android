package com.expedia.packages.common.udp.handler.flight;

import android.content.Context;
import com.expedia.packages.common.udp.handler.flight.FlightCardInterInteractionHandler;
import hk2.AbstractC32327f;
import kotlin.C20520z;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74590v;

/* compiled from: FlightCardInteractionHandler.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001JE\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH&¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/packages/common/udp/handler/flight/FlightCardInterInteractionHandler;", "", "Lhk2/f;", "interaction", "Landroid/content/Context;", "context", "Ltz2/v;", "tracking", "Lcq1/z;", "dialogHelper", "Lkotlin/Function1;", "Lcom/expedia/packages/common/udp/handler/flight/FlightCardCallbackEvents;", "", "actionCallback", "handleFlightCardInteraction", "(Lhk2/f;Landroid/content/Context;Ltz2/v;Lcq1/z;Lkotlin/jvm/functions/Function1;)V", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface FlightCardInterInteractionHandler {

    /* compiled from: FlightCardInteractionHandler.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void handleFlightCardInteraction$default(FlightCardInterInteractionHandler flightCardInterInteractionHandler, AbstractC32327f abstractC32327f, Context context, InterfaceC74590v interfaceC74590v, C20520z c20520z, Function1 function1, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: handleFlightCardInteraction");
            }
            if ((i14 & 16) != 0) {
                function1 = new Function1() { // from class: com.expedia.packages.common.udp.handler.flight.f
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return FlightCardInterInteractionHandler.DefaultImpls.handleFlightCardInteraction$lambda$0((FlightCardCallbackEvents) obj2);
                    }
                };
            }
            flightCardInterInteractionHandler.handleFlightCardInteraction(abstractC32327f, context, interfaceC74590v, c20520z, function1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static Unit handleFlightCardInteraction$lambda$0(FlightCardCallbackEvents it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Unit.f159932a;
        }
    }

    void handleFlightCardInteraction(@NotNull AbstractC32327f interaction, @NotNull Context context, @NotNull InterfaceC74590v tracking, @NotNull C20520z dialogHelper, @NotNull Function1<? super FlightCardCallbackEvents, Unit> actionCallback);
}
