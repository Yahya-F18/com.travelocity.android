package av2;

import a03.C0083j;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import av2.C5461b;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import e80.SharedUIAndroid_CreateTripItineraryTemplateMutation;
import java.util.List;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.TripsUIItineraryPreferencesInput;
import org.jetbrains.annotations.NotNull;
import rz2.C66892f0;
import rz2.C66903q;
import t50.TripsUIToast;
import tv2.AbstractC74249l0;
import tv2.C74247k0;
import tv2.C74265t0;
import tv2.C74270w;
import tz2.InterfaceC74589u;
import uz2.AbstractC76863d;
import vu2.InterfaceC78415a;
import vv2.C78441a;

/* compiled from: CreateTripItineraryTemplateMutation.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001az\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u00002\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2+\u0010\u0012\u001a'\u0012\u001d\u0012\u001b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e0\r¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\n0\fH\u0007¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"", "tripId", "", "pollingInterval", "Lt50/r4;", "errorToast", "telemetryComponentName", "Lmd0/se4;", "preferences", "Lkotlin/Function0;", "", "onMutationStart", "Lkotlin/Function1;", "", "Ltv2/l0;", "Lkotlin/ParameterName;", "name", "signals", "onResult", "Lvu2/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/Integer;Lt50/r4;Ljava/lang/String;Lmd0/se4;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)Lvu2/a;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: av2.b */
/* loaded from: classes2.dex */
public final class C5461b {

    /* compiled from: CreateTripItineraryTemplateMutation.kt */
    @Metadata(m122959d1 = {"\u00009\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0017\u0010\n\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR/\u0010\u0013\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0019\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u001e\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010#\u001a\u00020\u001f8\u0006¢\u0006\f\n\u0004\b\u0011\u0010 \u001a\u0004\b!\u0010\"¨\u0006$"}, m122960d2 = {"av2/b$a", "Lvu2/a;", "", "execute", "()V", "Ltz2/u;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ltz2/u;", "getTelemetryProvider", "()Ltz2/u;", "telemetryProvider", "", "<set-?>", "b", "Ln0/i1;", "d", "()Ljava/lang/Long;", "e", "(Ljava/lang/Long;)V", "startTime", "La03/j;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "La03/j;", "getSharedUIMutationsViewModel", "()La03/j;", "sharedUIMutationsViewModel", "", "Ljava/lang/String;", "getComponentName", "()Ljava/lang/String;", "componentName", "Lmd0/u40;", "Lmd0/u40;", "getContextInput", "()Lmd0/u40;", "contextInput", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: av2.b$a */
    public static final class a implements InterfaceC78415a {

        /* renamed from: a, reason: from kotlin metadata */
        public final InterfaceC74589u telemetryProvider;

        /* renamed from: b, reason: from kotlin metadata */
        public final InterfaceC53449i1 startTime;

        /* renamed from: c, reason: from kotlin metadata */
        public final C0083j sharedUIMutationsViewModel;

        /* renamed from: d, reason: from kotlin metadata */
        public final String componentName;

        /* renamed from: e, reason: from kotlin metadata */
        public final ContextInput contextInput;

        /* renamed from: f */
        public final /* synthetic */ TripsUIItineraryPreferencesInput f29360f;

        /* renamed from: g */
        public final /* synthetic */ String f29361g;

        /* renamed from: h */
        public final /* synthetic */ TripsUIToast f29362h;

        /* renamed from: i */
        public final /* synthetic */ Function1<List<? extends AbstractC74249l0<?>>, Unit> f29363i;

        /* renamed from: j */
        public final /* synthetic */ Function0<Unit> f29364j;

        /* renamed from: k */
        public final /* synthetic */ Integer f29365k;

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC3048a interfaceC3048a, String str, TripsUIItineraryPreferencesInput tripsUIItineraryPreferencesInput, String str2, TripsUIToast tripsUIToast, Function1<? super List<? extends AbstractC74249l0<?>>, Unit> function1, Function0<Unit> function0, Integer num) {
            this.f29360f = tripsUIItineraryPreferencesInput;
            this.f29361g = str2;
            this.f29362h = tripsUIToast;
            this.f29363i = function1;
            this.f29364j = function0;
            this.f29365k = num;
            this.telemetryProvider = (InterfaceC74589u) interfaceC3048a.mo12231e(C66903q.m209721T());
            interfaceC3048a.mo12271u(1262841069);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            this.startTime = (InterfaceC53449i1) objMo12199O;
            this.sharedUIMutationsViewModel = C66892f0.m209696u(interfaceC3048a, 0);
            this.componentName = str + "_CreateTripItineraryTemplateMutation";
            this.contextInput = C66892f0.m209675E(interfaceC3048a, 0);
        }

        /* renamed from: c */
        public static final Unit m25208c(a aVar, TripsUIToast tripsUIToast, Function1 function1, Function0 function0, Integer num, AbstractC76863d result) {
            Intrinsics.checkNotNullParameter(result, "result");
            C78441a.m246313a(result, aVar.m25209d(), aVar.componentName, aVar.telemetryProvider);
            if (result instanceof AbstractC76863d.Error) {
                aVar.m25210e(null);
                List listM123533t = C41063f.m123533t(C5464e.f29376a.m25218b());
                if (tripsUIToast != null) {
                    listM123533t.add(new C74247k0(C74265t0.m234031a(tripsUIToast)));
                }
                function1.invoke(listM123533t);
            } else if (result instanceof AbstractC76863d.Loading) {
                aVar.m25210e(Long.valueOf(System.currentTimeMillis()));
                function0.invoke();
                function1.invoke(C41062e.m123518e(C5464e.f29376a.m25219c()));
            } else {
                if (!(result instanceof AbstractC76863d.Success)) {
                    throw new NoWhenBranchMatchedException();
                }
                aVar.m25210e(null);
                function1.invoke(C41063f.m123530q(C5464e.f29376a.m25217a(), new C74270w(new TripsItineraryTemplateChangedPayload(num, false, 2, null))));
            }
            return Unit.f159932a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: d */
        public final Long m25209d() {
            return (Long) this.startTime.getValue();
        }

        /* renamed from: e */
        public final void m25210e(Long l14) {
            this.startTime.setValue(l14);
        }

        @Override // vu2.InterfaceC78415a
        public void execute() {
            C0083j c0083j = this.sharedUIMutationsViewModel;
            SharedUIAndroid_CreateTripItineraryTemplateMutation sharedUIAndroid_CreateTripItineraryTemplateMutation = new SharedUIAndroid_CreateTripItineraryTemplateMutation(this.contextInput, AbstractC46506w0.INSTANCE.m146519c(this.f29360f), this.f29361g);
            final TripsUIToast tripsUIToast = this.f29362h;
            final Function1<List<? extends AbstractC74249l0<?>>, Unit> function1 = this.f29363i;
            final Function0<Unit> function0 = this.f29364j;
            final Integer num = this.f29365k;
            C0083j.m233s3(c0083j, sharedUIAndroid_CreateTripItineraryTemplateMutation, null, new Function1() { // from class: av2.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C5461b.a.m25208c(this.f29350d, tripsUIToast, function1, function0, num, (AbstractC76863d) obj);
                }
            }, 2, null);
        }
    }

    @NotNull
    /* renamed from: a */
    public static final InterfaceC78415a m25206a(@NotNull String tripId, Integer num, TripsUIToast tripsUIToast, @NotNull String telemetryComponentName, TripsUIItineraryPreferencesInput tripsUIItineraryPreferencesInput, @NotNull Function0<Unit> onMutationStart, @NotNull Function1<? super List<? extends AbstractC74249l0<?>>, Unit> onResult, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(telemetryComponentName, "telemetryComponentName");
        Intrinsics.checkNotNullParameter(onMutationStart, "onMutationStart");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        interfaceC3048a.mo12271u(-336277597);
        if ((i15 & 16) != 0) {
            tripsUIItineraryPreferencesInput = null;
        }
        TripsUIItineraryPreferencesInput tripsUIItineraryPreferencesInput2 = tripsUIItineraryPreferencesInput;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-336277597, i14, -1, "com.eg.shareduicomponents.trips.mutation.itinerary.createTripItineraryTemplateMutation (CreateTripItineraryTemplateMutation.kt:50)");
        }
        a aVar = new a(interfaceC3048a, telemetryComponentName, tripsUIItineraryPreferencesInput2, tripId, tripsUIToast, onResult, onMutationStart, num);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return aVar;
    }
}
