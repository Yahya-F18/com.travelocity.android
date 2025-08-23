package lw2;

import a03.C0083j;
import android.content.res.Resources;
import androidx.view.AbstractC4086d1;
import com.expedia.cars.utils.ReqResponseLog;
import com.p063eg.shareduicomponents.trips.C9483R;
import e80.PropertyPrepareCheckoutMutation;
import g80.PrepareCheckoutResponse;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.PropertyNaturalKeyInput;
import org.jetbrains.annotations.NotNull;
import tv2.C74244j;
import tv2.C74247k0;
import tv2.C74273y;
import tv2.InterfaceC74271w0;
import tv2.TripsToastSignalPayload;
import tz2.InterfaceC74589u;
import uz2.AbstractC76863d;
import vj0.InterfaceC77835d;
import zz2.C89027h;

/* compiled from: ItemEnrichedPriceViewModel.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J5\u0010\u0017\u001a\u00020\u00102\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0017\u0010\u0018J1\u0010\u001b\u001a\u00020\u00102\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Llw2/i0;", "Landroidx/lifecycle/d1;", "<init>", "()V", "La03/j;", "viewModel", "Lmd0/u40;", "contextInput", "Lmd0/t13;", "propertyNaturalKeyInput", "Lvj0/d;", "egSignalProvider", "Ltz2/u;", "telemetryProvider", "Landroid/content/res/Resources;", "resources", "", "s3", "(La03/j;Lmd0/u40;Lmd0/t13;Lvj0/d;Ltz2/u;Landroid/content/res/Resources;)V", "Luz2/d$a;", "Le80/a$b;", "result", "signalProvider", "q3", "(Luz2/d$a;Ltz2/u;Lvj0/d;Landroid/content/res/Resources;)V", "Lg80/a;", ReqResponseLog.KEY_RESPONSE, "r3", "(Lg80/a;Lvj0/d;Ltz2/u;Landroid/content/res/Resources;)V", "", "errorMessage", "p3", "(Lvj0/d;Ljava/lang/String;)V", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lw2.i0 */
/* loaded from: classes2.dex */
public final class C45541i0 extends AbstractC4086d1 {
    /* renamed from: t3 */
    public static final Unit m143496t3(C45541i0 c45541i0, InterfaceC74589u interfaceC74589u, InterfaceC77835d interfaceC77835d, Resources resources, AbstractC76863d result) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result instanceof AbstractC76863d.Error) {
            c45541i0.m143498q3((AbstractC76863d.Error) result, interfaceC74589u, interfaceC77835d, resources);
        } else if (result instanceof AbstractC76863d.Success) {
            c45541i0.m143499r3(((PropertyPrepareCheckoutMutation.Data) ((AbstractC76863d.Success) result).mo240752a()).getPrepareCheckout().getPrepareCheckoutResponse(), interfaceC77835d, interfaceC74589u, resources);
        } else {
            if (!(result instanceof AbstractC76863d.Loading)) {
                throw new NoWhenBranchMatchedException();
            }
            interfaceC77835d.publish(new C74273y(InterfaceC74271w0.c.f300125a, null, 2, null));
        }
        return Unit.f159932a;
    }

    /* renamed from: p3 */
    public final void m143497p3(InterfaceC77835d signalProvider, String errorMessage) {
        signalProvider.publish(new C74247k0(new TripsToastSignalPayload(errorMessage, null, null, null, null, null, false, null, 254, null)));
    }

    /* renamed from: q3 */
    public final void m143498q3(@NotNull AbstractC76863d.Error<PropertyPrepareCheckoutMutation.Data> result, @NotNull InterfaceC74589u telemetryProvider, @NotNull InterfaceC77835d signalProvider, @NotNull Resources resources) throws Resources.NotFoundException {
        String string;
        PropertyPrepareCheckoutMutation.PrepareCheckout prepareCheckout;
        PrepareCheckoutResponse prepareCheckoutResponse;
        PrepareCheckoutResponse.FailureReason failureReason;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(telemetryProvider, "telemetryProvider");
        Intrinsics.checkNotNullParameter(signalProvider, "signalProvider");
        Intrinsics.checkNotNullParameter(resources, "resources");
        C89027h.m279700g(telemetryProvider, "TO_MUTATION_PREPARE_CHECKOUT_FAILURE", result, null, 4, null);
        PropertyPrepareCheckoutMutation.Data dataMo240752a = result.mo240752a();
        if (dataMo240752a == null || (prepareCheckout = dataMo240752a.getPrepareCheckout()) == null || (prepareCheckoutResponse = prepareCheckout.getPrepareCheckoutResponse()) == null || (failureReason = prepareCheckoutResponse.getFailureReason()) == null || (string = failureReason.getMessage()) == null) {
            string = resources.getString(C9483R.string.error_message);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        m143497p3(signalProvider, string);
    }

    /* renamed from: r3 */
    public final void m143499r3(PrepareCheckoutResponse response, @NotNull InterfaceC77835d egSignalProvider, @NotNull InterfaceC74589u telemetryProvider, @NotNull Resources resources) throws Resources.NotFoundException {
        String string;
        PrepareCheckoutResponse.FailureReason failureReason;
        Intrinsics.checkNotNullParameter(egSignalProvider, "egSignalProvider");
        Intrinsics.checkNotNullParameter(telemetryProvider, "telemetryProvider");
        Intrinsics.checkNotNullParameter(resources, "resources");
        String checkoutUrl = response != null ? response.getCheckoutUrl() : null;
        if (checkoutUrl != null && !StringsKt.m130339n0(checkoutUrl)) {
            C89027h.m279704k(telemetryProvider, "TO_MUTATION_PREPARE_CHECKOUT_SUCCESS", null, 2, null);
            egSignalProvider.publish(new C74244j(checkoutUrl));
            egSignalProvider.publish(new C74273y(InterfaceC74271w0.a.f300123a, null, 2, null));
            return;
        }
        if (response == null || (failureReason = response.getFailureReason()) == null || (string = failureReason.getMessage()) == null) {
            string = resources.getString(C9483R.string.error_message);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        String str = string;
        C89027h.m279699f(telemetryProvider, "TO_MUTATION_PREPARE_CHECKOUT_FAILURE", str, null, 4, null);
        m143497p3(egSignalProvider, str);
    }

    /* renamed from: s3 */
    public final void m143500s3(@NotNull C0083j viewModel, @NotNull ContextInput contextInput, @NotNull PropertyNaturalKeyInput propertyNaturalKeyInput, @NotNull final InterfaceC77835d egSignalProvider, @NotNull final InterfaceC74589u telemetryProvider, @NotNull final Resources resources) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(propertyNaturalKeyInput, "propertyNaturalKeyInput");
        Intrinsics.checkNotNullParameter(egSignalProvider, "egSignalProvider");
        Intrinsics.checkNotNullParameter(telemetryProvider, "telemetryProvider");
        Intrinsics.checkNotNullParameter(resources, "resources");
        C0083j.m233s3(viewModel, new PropertyPrepareCheckoutMutation(contextInput, null, AbstractC46506w0.INSTANCE.m146518b(C41062e.m123518e(propertyNaturalKeyInput)), null, null, null, 58, null), null, new Function1() { // from class: lw2.h0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C45541i0.m143496t3(this.f182933d, telemetryProvider, egSignalProvider, resources, (AbstractC76863d) obj);
            }
        }, 2, null);
    }
}
