package com.expedia.flights.results;

import android.content.Context;
import androidx.compose.material.C2749h3;
import androidx.compose.material.EnumC2739f3;
import androidx.compose.material.EnumC2754i3;
import com.expedia.flights.results.priceInsights.presentation.viewmodel.PriceInsightsViewModel;
import com.p063eg.clickstream.schema_v5.Event;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import ll2.PriceInsightsEGDSToastData;
import md0.uq4;
import p714wr.ActionFragment;
import wt2.C80866a;
import xv3.InterfaceC84103o0;

/* compiled from: FlightResultsFragment.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.flights.results.FlightResultsFragment$showSnackbar$1$1$5$1", m123675f = "FlightResultsFragment.kt", m123676l = {1606}, m123677m = "invokeSuspend")
/* loaded from: classes5.dex */
public final class FlightResultsFragment$showSnackbar$1$1$5$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ PriceInsightsEGDSToastData $data;
    final /* synthetic */ EnumC2739f3 $duration;
    final /* synthetic */ C2749h3 $snackbarHost;
    int label;
    final /* synthetic */ FlightResultsFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlightResultsFragment$showSnackbar$1$1$5$1(C2749h3 c2749h3, PriceInsightsEGDSToastData priceInsightsEGDSToastData, EnumC2739f3 enumC2739f3, FlightResultsFragment flightResultsFragment, Continuation<? super FlightResultsFragment$showSnackbar$1$1$5$1> continuation) {
        super(2, continuation);
        this.$snackbarHost = c2749h3;
        this.$data = priceInsightsEGDSToastData;
        this.$duration = enumC2739f3;
        this.this$0 = flightResultsFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FlightResultsFragment$showSnackbar$1$1$5$1(this.$snackbarHost, this.$data, this.$duration, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ActionFragment.Resource resource;
        String value;
        ActionFragment.Analytics analytics;
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            C2749h3 c2749h3 = this.$snackbarHost;
            String text = this.$data.getText();
            String buttonLabel = this.$data.getButtonLabel();
            EnumC2739f3 enumC2739f3 = this.$duration;
            this.label = 1;
            obj = c2749h3.m10862d(text, buttonLabel, enumC2739f3, this);
            if (obj == objM68194g) {
                return objM68194g;
            }
        } else {
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
        }
        if (((EnumC2754i3) obj) == EnumC2754i3.ActionPerformed) {
            Pair<Event, String> pairM139655d = this.$data.m139655d();
            if (pairM139655d != null) {
                PriceInsightsViewModel priceInsightsViewModel = this.this$0.priceInsightsViewModel;
                if (priceInsightsViewModel == null) {
                    Intrinsics.m123828w("priceInsightsViewModel");
                    priceInsightsViewModel = null;
                }
                priceInsightsViewModel.trackEvent(pairM139655d);
            }
            ActionFragment action = this.$data.getAction();
            if (action != null && (analytics = action.getAnalytics()) != null) {
                PriceInsightsViewModel priceInsightsViewModel2 = this.this$0.priceInsightsViewModel;
                if (priceInsightsViewModel2 == null) {
                    Intrinsics.m123828w("priceInsightsViewModel");
                    priceInsightsViewModel2 = null;
                }
                priceInsightsViewModel2.trackClickEvent(C41062e.m123518e(new Pair(analytics.getReferrerId(), analytics.getLinkName())));
            }
            ActionFragment action2 = this.$data.getAction();
            if (action2 != null && (resource = action2.getResource()) != null && (value = resource.getValue()) != null) {
                FlightResultsFragment flightResultsFragment = this.this$0;
                PriceInsightsEGDSToastData priceInsightsEGDSToastData = this.$data;
                C80866a c80866a = C80866a.f334067a;
                Context contextRequireContext = flightResultsFragment.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                ActionFragment action3 = priceInsightsEGDSToastData.getAction();
                C80866a.m255859d(c80866a, contextRequireContext, value, (action3 != null ? action3.getTarget() : null) == uq4.f202406g, true, false, false, 32, null);
            }
        }
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((FlightResultsFragment$showSnackbar$1$1$5$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
