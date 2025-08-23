package bw2;

import a03.C0083j;
import android.content.Context;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.p063eg.shareduicomponents.trips.C9483R;
import e80.SharedUIAndroid_UpdateTripItemPriceAlertStatusMutation;
import g60.TripsUIUpdateItemPriceAlertsStatePrimer;
import java.util.List;
import java.util.Map;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ContextInput;
import md0.wj4;
import org.jetbrains.annotations.NotNull;
import tv2.AbstractC74249l0;
import tv2.C74247k0;
import tv2.C74256p;
import tv2.C74273y;
import tv2.C74274z;
import tv2.TripsToastSignalPayload;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import vv2.C78448h;
import zz2.C89027h;

/* compiled from: TripsTogglePriceAlerts.kt */
@Metadata(m122959d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u009c\u0001\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u00192\u0006\u0010\u0001\u001a\u00020\u00002+\u0010\t\u001a'\u0012\u001d\u0012\u001b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\"\b\u0002\u0010\u0018\u001a\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u00170\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u008f\u0001\u0010&\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\b0\u00192\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\b0\u00022<\u0010%\u001a8\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(!\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020#0\"¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\b0 H\u0002¢\u0006\u0004\b&\u0010'\u001a%\u0010*\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020)0\u00040\u00032\u0006\u0010(\u001a\u00020\u0014H\u0002¢\u0006\u0004\b*\u0010+\u001a-\u0010.\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020)0\u00040\u00032\u0006\u0010(\u001a\u00020\u00142\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b.\u0010/\"\u0018\u00103\u001a\u000200*\u00020\u001e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b1\u00102¨\u00064"}, m122960d2 = {"Lg60/w3;", "item", "Lkotlin/Function1;", "", "Ltv2/l0;", "Lkotlin/ParameterName;", "name", "signals", "", "onResult", "Lmd0/u40;", "context", "La03/j;", "mutationViewModel", "Ltz2/v;", "tracking", "Landroid/content/Context;", "appContext", "Ltz2/u;", "telemetryProvider", "", "telemetryComponentName", "", "", "getLoadingDurationData", "Lkotlin/Function0;", PhoneLaunchActivity.TAG, "(Lg60/w3;Lkotlin/jvm/functions/Function1;Lmd0/u40;La03/j;Ltz2/v;Landroid/content/Context;Ltz2/u;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lkotlin/jvm/functions/Function0;", "contextInput", "onMutationStart", "Le80/p$e;", "onMutationComplete", "Lkotlin/Function2;", "displayMessage", "Luz2/d$a;", "Le80/p$c;", "error", "onMutationError", "n", "(Landroid/content/Context;Lg60/w3;Lmd0/u40;La03/j;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "toastMessage", "", "m", "(Ljava/lang/String;)Ljava/util/List;", "Lmd0/wj4;", "status", "l", "(Ljava/lang/String;Lmd0/wj4;)Ljava/util/List;", "Lke/n;", "k", "(Le80/p$e;)Lke/n;", "analytics", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: bw2.f */
/* loaded from: classes2.dex */
public final class C7155f {
    @NotNull
    /* renamed from: f */
    public static final Function0<Unit> m30366f(@NotNull final TripsUIUpdateItemPriceAlertsStatePrimer item, @NotNull final Function1<? super List<? extends AbstractC74249l0<?>>, Unit> onResult, @NotNull final ContextInput context, @NotNull final C0083j mutationViewModel, @NotNull final InterfaceC74590v tracking, @NotNull final Context appContext, @NotNull final InterfaceC74589u telemetryProvider, @NotNull final String telemetryComponentName, @NotNull final Function1<? super Long, ? extends Map<String, String>> getLoadingDurationData) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mutationViewModel, "mutationViewModel");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(telemetryProvider, "telemetryProvider");
        Intrinsics.checkNotNullParameter(telemetryComponentName, "telemetryComponentName");
        Intrinsics.checkNotNullParameter(getLoadingDurationData, "getLoadingDurationData");
        return new Function0() { // from class: bw2.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C7155f.m30367g(appContext, item, context, mutationViewModel, telemetryProvider, telemetryComponentName, onResult, tracking, getLoadingDurationData);
            }
        };
    }

    /* renamed from: g */
    public static final Unit m30367g(Context context, TripsUIUpdateItemPriceAlertsStatePrimer tripsUIUpdateItemPriceAlertsStatePrimer, ContextInput contextInput, C0083j c0083j, final InterfaceC74589u interfaceC74589u, final String str, final Function1 function1, final InterfaceC74590v interfaceC74590v, final Function1 function12) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        m30374n(context, tripsUIUpdateItemPriceAlertsStatePrimer, contextInput, c0083j, new Function0() { // from class: bw2.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C7155f.m30368h(objectRef, interfaceC74589u, str, function1);
            }
        }, new Function1() { // from class: bw2.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C7155f.m30369i(function1, interfaceC74590v, interfaceC74589u, str, function12, objectRef, (SharedUIAndroid_UpdateTripItemPriceAlertStatusMutation.UpdateTripItemPriceAlertStatus) obj);
            }
        }, new Function2() { // from class: bw2.d
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C7155f.m30370j(function1, interfaceC74589u, str, function12, objectRef, (String) obj, (AbstractC76863d.Error) obj2);
            }
        });
        return Unit.f159932a;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Long] */
    /* renamed from: h */
    public static final Unit m30368h(Ref.ObjectRef objectRef, InterfaceC74589u interfaceC74589u, String str, Function1 function1) {
        objectRef.f160328d = Long.valueOf(System.currentTimeMillis());
        C89027h.m279702i(interfaceC74589u, str, C78448h.m246334a());
        function1.invoke(C41062e.m123518e(C74274z.f300130a.m234048c()));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m30369i(Function1 function1, InterfaceC74590v interfaceC74590v, InterfaceC74589u interfaceC74589u, String str, Function1 function12, Ref.ObjectRef objectRef, SharedUIAndroid_UpdateTripItemPriceAlertStatusMutation.UpdateTripItemPriceAlertStatus response) {
        Intrinsics.checkNotNullParameter(response, "response");
        function1.invoke(m30372l(response.getToast().getText(), response.getStatus()));
        InterfaceC74590v.a.m234672f(interfaceC74590v, m30371k(response).getReferrerId(), m30371k(response).getLinkName(), m30371k(response).getEvent(), null, 8, null);
        if (response.getStatus() == wj4.f205464g) {
            C89027h.m279697d(interfaceC74589u, str, response.getToast().getText(), C41077t.m123597q((Map) function12.invoke(objectRef.f160328d), C78448h.m246334a()));
        } else {
            C89027h.m279703j(interfaceC74589u, str, C41077t.m123597q((Map) function12.invoke(objectRef.f160328d), C78448h.m246334a()));
        }
        objectRef.f160328d = null;
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m30370j(Function1 function1, InterfaceC74589u interfaceC74589u, String str, Function1 function12, Ref.ObjectRef objectRef, String displayMessage, AbstractC76863d.Error error) {
        Intrinsics.checkNotNullParameter(displayMessage, "displayMessage");
        Intrinsics.checkNotNullParameter(error, "error");
        function1.invoke(m30373m(displayMessage));
        C89027h.m279698e(interfaceC74589u, str, error, C41077t.m123597q((Map) function12.invoke(objectRef.f160328d), C78448h.m246334a()));
        objectRef.f160328d = null;
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final ClientSideImpressionEventAnalytics m30371k(SharedUIAndroid_UpdateTripItemPriceAlertStatusMutation.UpdateTripItemPriceAlertStatus updateTripItemPriceAlertStatus) {
        return updateTripItemPriceAlertStatus.getToast().getAnalytics().getClientSideImpressionEventAnalytics();
    }

    /* renamed from: l */
    public static final List<AbstractC74249l0<? extends Object>> m30372l(String str, wj4 wj4Var) {
        C74273y c74273yM234046a = C74274z.f300130a.m234046a();
        C74247k0 c74247k0 = new C74247k0(new TripsToastSignalPayload(str, null, null, null, null, null, false, null, 254, null));
        if (wj4Var != wj4.f205465h) {
            wj4Var = null;
        }
        return C41063f.m123532s(c74273yM234046a, c74247k0, wj4Var != null ? new C74256p() : null);
    }

    /* renamed from: m */
    public static final List<AbstractC74249l0<? extends Object>> m30373m(String str) {
        return C41063f.m123530q(C74274z.f300130a.m234046a(), new C74247k0(new TripsToastSignalPayload(str, null, null, null, null, null, false, null, 254, null)));
    }

    /* renamed from: n */
    public static final void m30374n(final Context context, TripsUIUpdateItemPriceAlertsStatePrimer tripsUIUpdateItemPriceAlertsStatePrimer, ContextInput contextInput, C0083j c0083j, final Function0<Unit> function0, final Function1<? super SharedUIAndroid_UpdateTripItemPriceAlertStatusMutation.UpdateTripItemPriceAlertStatus, Unit> function1, final Function2<? super String, ? super AbstractC76863d.Error<SharedUIAndroid_UpdateTripItemPriceAlertStatusMutation.Data>, Unit> function2) {
        C0083j.m233s3(c0083j, new SharedUIAndroid_UpdateTripItemPriceAlertStatusMutation(contextInput, tripsUIUpdateItemPriceAlertsStatePrimer.getItemId(), tripsUIUpdateItemPriceAlertsStatePrimer.getTripId(), tripsUIUpdateItemPriceAlertsStatePrimer.getAlertEnabled(), tripsUIUpdateItemPriceAlertsStatePrimer.getSubscriptionId()), null, new Function1() { // from class: bw2.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C7155f.m30375o(function2, context, function1, function0, (AbstractC76863d) obj);
            }
        }, 2, null);
    }

    /* renamed from: o */
    public static final Unit m30375o(Function2 function2, Context context, Function1 function1, Function0 function0, AbstractC76863d result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result instanceof AbstractC76863d.Error) {
            String string = context.getString(C9483R.string.error_message);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            function2.invoke(string, result);
        } else if (result instanceof AbstractC76863d.Success) {
            function1.invoke(((SharedUIAndroid_UpdateTripItemPriceAlertStatusMutation.Data) ((AbstractC76863d.Success) result).mo240752a()).getUpdateTripItemPriceAlertStatus());
        } else {
            if (!(result instanceof AbstractC76863d.Loading)) {
                throw new NoWhenBranchMatchedException();
            }
            function0.invoke();
        }
        return Unit.f159932a;
    }
}
