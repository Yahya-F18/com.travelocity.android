package wf3;

import androidx.view.AbstractC4086d1;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.tnl.TnLEvaluator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import tj0.InterfaceC72640c0;
import vf3.AbstractC77759a;
import vf3.C77761c;
import xf3.InterfaceC82674a;

/* compiled from: ChangeYourFlightViewModel.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001b\u0010&\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010 \u001a\u0004\b%\u0010\"R\u001b\u0010(\u001a\u00020\u001e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b'\u0010 \u001a\u0004\b(\u0010\"¨\u0006)"}, m122960d2 = {"Lwf3/d;", "Landroidx/lifecycle/d1;", "Lvf3/a;", "tracking", "Lxf3/a;", "actionFactory", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Ltj0/c0;", "rumTrackerProvider", "Lvf3/c;", "bookingServicingKeyComponents", "<init>", "(Lvf3/a;Lxf3/a;Lcom/expedia/bookings/tnl/TnLEvaluator;Ltj0/c0;Lvf3/c;)V", "d", "Lvf3/a;", "getTracking", "()Lvf3/a;", "e", "Lxf3/a;", "getActionFactory", "()Lxf3/a;", PhoneLaunchActivity.TAG, "Lcom/expedia/bookings/tnl/TnLEvaluator;", "getTnLEvaluator", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "g", "Ltj0/c0;", "h", "Lvf3/c;", "", "i", "Lkotlin/Lazy;", "getAllowTelemetry", "()Z", "allowTelemetry", "j", "getAllowServicingPerformanceTracking", "allowServicingPerformanceTracking", "k", "isE2EUIFeatureEnabled", "change-your-flight_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: wf3.d */
/* loaded from: classes6.dex */
public final class C79407d extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final AbstractC77759a tracking;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC82674a actionFactory;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final TnLEvaluator tnLEvaluator;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC72640c0 rumTrackerProvider;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final C77761c bookingServicingKeyComponents;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Lazy allowTelemetry;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Lazy allowServicingPerformanceTracking;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Lazy isE2EUIFeatureEnabled;

    public C79407d(@NotNull AbstractC77759a tracking, @NotNull InterfaceC82674a actionFactory, @NotNull TnLEvaluator tnLEvaluator, @NotNull InterfaceC72640c0 rumTrackerProvider, @NotNull C77761c bookingServicingKeyComponents) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(actionFactory, "actionFactory");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(rumTrackerProvider, "rumTrackerProvider");
        Intrinsics.checkNotNullParameter(bookingServicingKeyComponents, "bookingServicingKeyComponents");
        this.tracking = tracking;
        this.actionFactory = actionFactory;
        this.tnLEvaluator = tnLEvaluator;
        this.rumTrackerProvider = rumTrackerProvider;
        this.bookingServicingKeyComponents = bookingServicingKeyComponents;
        this.allowTelemetry = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: wf3.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(C79407d.m250303s3(this.f327380d));
            }
        });
        this.allowServicingPerformanceTracking = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: wf3.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(C79407d.m250302r3(this.f327381d));
            }
        });
        this.isE2EUIFeatureEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: wf3.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(C79407d.m250304t3(this.f327382d));
            }
        });
    }

    /* renamed from: r3 */
    public static final boolean m250302r3(C79407d c79407d) {
        return TnLEvaluator.DefaultImpls.isVariant$default(c79407d.tnLEvaluator, TnLMVTValue.BOOKING_SERVICING_PERFORMANCE_TRACKING, false, 2, null);
    }

    /* renamed from: s3 */
    public static final boolean m250303s3(C79407d c79407d) {
        return TnLEvaluator.DefaultImpls.isVariant$default(c79407d.tnLEvaluator, TnLMVTValue.BOOKING_SERVICING_ALLOW_VOL_CHANGE_TELEMETRY, false, 2, null);
    }

    /* renamed from: t3 */
    public static final boolean m250304t3(C79407d c79407d) {
        return TnLEvaluator.DefaultImpls.isVariant$default(c79407d.tnLEvaluator, TnLMVTValue.RESHOP_CYF_E2EUI_FEATURE_GATE, false, 2, null);
    }
}
