package gv2;

import a03.C0083j;
import android.content.Context;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.trips.C9483R;
import e80.SharedUIAndroid_UpdateTripItemTripMutation;
import gv2.C30777b;
import java.util.List;
import jw2.C38397x;
import k50.TripsUIClickstreamAnalytics;
import ke.ClientSideImpressionEventAnalytics;
import ke.UiLinkAction;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lp0.SuccessMessagePresented;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.TripsUITripContextInput;
import org.jetbrains.annotations.NotNull;
import pt2.C60976f;
import rz2.C66892f0;
import rz2.C66903q;
import t50.TripsUIToast;
import tv2.AbstractC74249l0;
import tv2.C74247k0;
import tv2.C74250m;
import tv2.C74258q;
import tv2.C74273y;
import tv2.C74274z;
import tv2.TripsToastSignalPayload;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import vu2.InterfaceC78415a;
import vv2.C78441a;
import xn0.ErrorMessagePresented;
import ya0.TripsUIUpdateTripItemTripPrimer;

/* compiled from: UpdateTripItemTripMutation.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aL\u0010\r\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022+\u0010\u000b\u001a'\u0012\u001d\u0012\u001b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0004H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\u0011\u0010\u0011\u001a\u00020\u0010*\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lya0/p;", "updateTripItemTripPrimer", "", "telemetryComponentName", "Lkotlin/Function1;", "", "Ltv2/l0;", "Lkotlin/ParameterName;", "name", "signals", "", "onResult", "Lvu2/a;", "b", "(Lya0/p;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)Lvu2/a;", "Lya0/p$a;", "Lmd0/jn4;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lya0/p$a;)Lmd0/jn4;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gv2.b */
/* loaded from: classes2.dex */
public final class C30777b {

    /* compiled from: UpdateTripItemTripMutation.kt */
    @Metadata(m122959d1 = {"\u0000{\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0004J%\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000e\u001a\u00020\u00022\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0015\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u001a\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010 \u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001f\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"0!8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010-\u001a\u00020(8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0017\u00103\u001a\u00020.8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0017\u00109\u001a\u0002048\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u001a\u0010>\u001a\u0004\u0018\u00010;*\u00020:8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b<\u0010=R\u001e\u0010@\u001a\u00020:*\b\u0012\u0004\u0012\u00020\t0\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b5\u0010?R \u0010C\u001a\u0004\u0018\u00010A*\b\u0012\u0004\u0012\u00020\t0\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b)\u0010BR \u0010E\u001a\u0004\u0018\u00010A*\b\u0012\u0004\u0012\u00020\t0\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b/\u0010DR\u001a\u0010H\u001a\u0004\u0018\u00010F*\u00020:8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b#\u0010G¨\u0006I"}, m122960d2 = {"gv2/b$a", "Lvu2/a;", "", "execute", "()V", "j", "Landroid/content/Context;", "context", "Luz2/d$a;", "Le80/q$b;", "result", "i", "(Landroid/content/Context;Luz2/d$a;)V", "Luz2/d$c;", "k", "(Luz2/d$c;)V", "Ltz2/v;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ltz2/v;", "getTracking", "()Ltz2/v;", "tracking", "b", "Landroid/content/Context;", "getAppContext", "()Landroid/content/Context;", "appContext", "Ltz2/u;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ltz2/u;", "getTelemetryProvider", "()Ltz2/u;", "telemetryProvider", "Ln0/i1;", "", "d", "Ln0/i1;", "getStartTime", "()Ln0/i1;", "startTime", "La03/j;", "e", "La03/j;", "getSharedUIMutationsViewModel", "()La03/j;", "sharedUIMutationsViewModel", "", PhoneLaunchActivity.TAG, "Ljava/lang/String;", "getComponentName", "()Ljava/lang/String;", "componentName", "Lmd0/u40;", "g", "Lmd0/u40;", "getContextInput", "()Lmd0/u40;", "contextInput", "Lt50/r4;", "Lke/s3;", "h", "(Lt50/r4;)Lke/s3;", "uiLinkAction", "(Luz2/d$c;)Lt50/r4;", "tripsUIToast", "Lk50/c;", "(Luz2/d$a;)Lk50/c;", "errorClickStreamAnalytics", "(Luz2/d$c;)Lk50/c;", "successClickStreamAnalytics", "Lke/n;", "(Lt50/r4;)Lke/n;", "clientSideImpressionEventAnalytics", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: gv2.b$a */
    public static final class a implements InterfaceC78415a {

        /* renamed from: a, reason: from kotlin metadata */
        public final InterfaceC74590v tracking;

        /* renamed from: b, reason: from kotlin metadata */
        public final Context appContext;

        /* renamed from: c, reason: from kotlin metadata */
        public final InterfaceC74589u telemetryProvider;

        /* renamed from: d, reason: from kotlin metadata */
        public final InterfaceC53449i1<Long> startTime;

        /* renamed from: e, reason: from kotlin metadata */
        public final C0083j sharedUIMutationsViewModel;

        /* renamed from: f, reason: from kotlin metadata */
        public final String componentName;

        /* renamed from: g, reason: from kotlin metadata */
        public final ContextInput contextInput;

        /* renamed from: h */
        public final /* synthetic */ TripsUIUpdateTripItemTripPrimer f115057h;

        /* renamed from: i */
        public final /* synthetic */ Function1<List<? extends AbstractC74249l0<?>>, Unit> f115058i;

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC3048a interfaceC3048a, String str, TripsUIUpdateTripItemTripPrimer tripsUIUpdateTripItemTripPrimer, Function1<? super List<? extends AbstractC74249l0<?>>, Unit> function1) {
            this.f115057h = tripsUIUpdateTripItemTripPrimer;
            this.f115058i = function1;
            this.tracking = ((InterfaceC74591w) interfaceC3048a.mo12231e(C66903q.m209722U())).getTracking();
            this.appContext = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            this.telemetryProvider = (InterfaceC74589u) interfaceC3048a.mo12231e(C66903q.m209721T());
            interfaceC3048a.mo12271u(1214302586);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            this.startTime = (InterfaceC53449i1) objMo12199O;
            this.sharedUIMutationsViewModel = C66892f0.m209696u(interfaceC3048a, 0);
            this.componentName = str + "_UpdateTripItemTripMutation";
            this.contextInput = C66892f0.m209675E(interfaceC3048a, 0);
        }

        /* renamed from: c */
        public static final Unit m91864c(a aVar, AbstractC76863d result) {
            Intrinsics.checkNotNullParameter(result, "result");
            C78441a.m246313a(result, aVar.startTime.getValue(), aVar.componentName, aVar.telemetryProvider);
            if (result instanceof AbstractC76863d.Loading) {
                aVar.m91871j();
            } else if (result instanceof AbstractC76863d.Error) {
                aVar.m91870i(aVar.appContext, (AbstractC76863d.Error) result);
            } else {
                if (!(result instanceof AbstractC76863d.Success)) {
                    throw new NoWhenBranchMatchedException();
                }
                aVar.m91872k((AbstractC76863d.Success) result);
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        private final TripsUIToast m91865g(AbstractC76863d.Success<SharedUIAndroid_UpdateTripItemTripMutation.Data> success) {
            return success.mo240752a().getUpdateTripItemTrip().getToast().getTripsUIToast();
        }

        /* renamed from: h */
        private final UiLinkAction m91866h(TripsUIToast tripsUIToast) {
            TripsUIToast.Action action = tripsUIToast.getAction();
            if (action != null) {
                return action.getUiLinkAction();
            }
            return null;
        }

        /* renamed from: d */
        public final ClientSideImpressionEventAnalytics m91867d(TripsUIToast tripsUIToast) {
            return tripsUIToast.getAnalytics().getClientSideImpressionEventAnalytics();
        }

        /* renamed from: e */
        public final TripsUIClickstreamAnalytics m91868e(AbstractC76863d.Error<SharedUIAndroid_UpdateTripItemTripMutation.Data> error) {
            SharedUIAndroid_UpdateTripItemTripMutation.UpdateTripItemTrip updateTripItemTrip;
            SharedUIAndroid_UpdateTripItemTripMutation.Toast toast;
            TripsUIToast tripsUIToast;
            TripsUIToast.ClickstreamAnalytics clickstreamAnalytics;
            SharedUIAndroid_UpdateTripItemTripMutation.Data dataMo240752a = error.mo240752a();
            if (dataMo240752a == null || (updateTripItemTrip = dataMo240752a.getUpdateTripItemTrip()) == null || (toast = updateTripItemTrip.getToast()) == null || (tripsUIToast = toast.getTripsUIToast()) == null || (clickstreamAnalytics = tripsUIToast.getClickstreamAnalytics()) == null) {
                return null;
            }
            return clickstreamAnalytics.getTripsUIClickstreamAnalytics();
        }

        @Override // vu2.InterfaceC78415a
        public void execute() {
            C0083j.m233s3(this.sharedUIMutationsViewModel, new SharedUIAndroid_UpdateTripItemTripMutation(this.contextInput, this.f115057h.getItemId(), C30777b.m91861a(this.f115057h.getTripContext()), this.f115057h.getOperationType(), null, 16, null), null, new Function1() { // from class: gv2.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C30777b.a.m91864c(this.f115049d, (AbstractC76863d) obj);
                }
            }, 2, null);
        }

        /* renamed from: f */
        public final TripsUIClickstreamAnalytics m91869f(AbstractC76863d.Success<SharedUIAndroid_UpdateTripItemTripMutation.Data> success) {
            TripsUIToast.ClickstreamAnalytics clickstreamAnalytics = success.mo240752a().getUpdateTripItemTrip().getToast().getTripsUIToast().getClickstreamAnalytics();
            if (clickstreamAnalytics != null) {
                return clickstreamAnalytics.getTripsUIClickstreamAnalytics();
            }
            return null;
        }

        /* renamed from: i */
        public final void m91870i(Context context, AbstractC76863d.Error<SharedUIAndroid_UpdateTripItemTripMutation.Data> result) {
            ErrorMessagePresented errorMessagePresentedM114864N;
            this.startTime.setValue(null);
            TripsUIClickstreamAnalytics tripsUIClickstreamAnalyticsM91868e = m91868e(result);
            if (tripsUIClickstreamAnalyticsM91868e != null && (errorMessagePresentedM114864N = C38397x.m114864N(tripsUIClickstreamAnalyticsM91868e)) != null) {
                InterfaceC74590v.a.m234668b(this.tracking, errorMessagePresentedM114864N, null, 2, null);
            }
            Function1<List<? extends AbstractC74249l0<?>>, Unit> function1 = this.f115058i;
            C74273y c74273yM234046a = C74274z.f300130a.m234046a();
            String string = context.getString(C9483R.string.error_message);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            function1.invoke(C41063f.m123530q(c74273yM234046a, new C74247k0(new TripsToastSignalPayload(string, null, null, null, null, null, false, null, 254, null)), new C74250m()));
        }

        /* renamed from: j */
        public final void m91871j() {
            this.startTime.setValue(Long.valueOf(System.currentTimeMillis()));
            this.f115058i.invoke(C41062e.m123518e(C74274z.f300130a.m234048c()));
        }

        /* renamed from: k */
        public final void m91872k(AbstractC76863d.Success<SharedUIAndroid_UpdateTripItemTripMutation.Data> result) {
            SuccessMessagePresented successMessagePresentedM114863M;
            this.startTime.setValue(null);
            TripsUIClickstreamAnalytics tripsUIClickstreamAnalyticsM91869f = m91869f(result);
            if (tripsUIClickstreamAnalyticsM91869f != null && (successMessagePresentedM114863M = C38397x.m114863M(tripsUIClickstreamAnalyticsM91869f)) != null) {
                InterfaceC74590v.a.m234668b(this.tracking, successMessagePresentedM114863M, null, 2, null);
            }
            Function1<List<? extends AbstractC74249l0<?>>, Unit> function1 = this.f115058i;
            C74273y c74273yM234046a = C74274z.f300130a.m234046a();
            String text = m91865g(result).getText();
            String actionText = m91865g(result).getActionText();
            UiLinkAction uiLinkActionM91866h = m91866h(m91865g(result));
            C74247k0 c74247k0 = new C74247k0(new TripsToastSignalPayload(text, actionText, uiLinkActionM91866h != null ? C60976f.m190426a(uiLinkActionM91866h) : null, null, null, m91867d(m91865g(result)), false, null, 216, null));
            C74250m c74250m = new C74250m();
            String text2 = m91865g(result).getText();
            String actionText2 = m91865g(result).getActionText();
            UiLinkAction uiLinkActionM91866h2 = m91866h(m91865g(result));
            function1.invoke(C41063f.m123530q(c74273yM234046a, c74247k0, c74250m, new C74258q(new TripsToastSignalPayload(text2, actionText2, uiLinkActionM91866h2 != null ? C60976f.m190426a(uiLinkActionM91866h2) : null, null, null, m91867d(m91865g(result)), false, null, 216, null))));
        }
    }

    @NotNull
    /* renamed from: a */
    public static final TripsUITripContextInput m91861a(@NotNull TripsUIUpdateTripItemTripPrimer.TripContext tripContext) {
        Intrinsics.checkNotNullParameter(tripContext, "<this>");
        return new TripsUITripContextInput(tripContext.getTripsUITripContext().getFromTripId(), AbstractC46506w0.INSTANCE.m146519c(tripContext.getTripsUITripContext().getToTripId()));
    }

    @NotNull
    /* renamed from: b */
    public static final InterfaceC78415a m91862b(@NotNull TripsUIUpdateTripItemTripPrimer updateTripItemTripPrimer, @NotNull String telemetryComponentName, @NotNull Function1<? super List<? extends AbstractC74249l0<?>>, Unit> onResult, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(updateTripItemTripPrimer, "updateTripItemTripPrimer");
        Intrinsics.checkNotNullParameter(telemetryComponentName, "telemetryComponentName");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        interfaceC3048a.mo12271u(-140233393);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-140233393, i14, -1, "com.eg.shareduicomponents.trips.mutation.updateTripItemTrip.updateTripItemTripMutation (UpdateTripItemTripMutation.kt:36)");
        }
        a aVar = new a(interfaceC3048a, telemetryComponentName, updateTripItemTripPrimer, onResult);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return aVar;
    }
}
