package zu2;

import a03.C0083j;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bu2.C7025a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import e80.SharedUIAndroid_EditTripMutation;
import java.util.List;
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
import ma.AbstractC46506w0;
import md0.ContextInput;
import org.jetbrains.annotations.NotNull;
import rz2.C66892f0;
import rz2.C66903q;
import t50.TripsUIToast;
import tv2.AbstractC74249l0;
import tv2.C74246k;
import tv2.C74247k0;
import tv2.C74273y;
import tv2.InterfaceC74271w0;
import tv2.TripsToastSignalPayload;
import tz2.InterfaceC74589u;
import uz2.AbstractC76863d;
import vu2.InterfaceC78415a;
import vv2.C78441a;
import zu2.C88586b;

/* compiled from: EditTripMutation.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001ah\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00052+\u0010\u000e\u001a'\u0012\u001d\u0012\u001b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0\b¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u0007H\u0007¢\u0006\u0004\b\u0010\u0010\u0011\"\u0018\u0010\u0015\u001a\u00020\u0005*\u00020\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m122960d2 = {"", "tripId", "tripName", "tripDescription", "telemetryComponentName", "Lt50/r4;", "errorToast", "Lkotlin/Function1;", "", "Ltv2/l0;", "Lkotlin/ParameterName;", "name", "signals", "", "onResult", "Lvu2/a;", "b", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lt50/r4;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)Lvu2/a;", "Le80/i$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Le80/i$b;)Lt50/r4;", "tripsUIToast", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zu2.b */
/* loaded from: classes2.dex */
public final class C88586b {

    /* compiled from: EditTripMutation.kt */
    @Metadata(m122959d1 = {"\u0000=\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0017\u0010\n\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001f\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0017\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u001d\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010#\u001a\u00020\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006$"}, m122960d2 = {"zu2/b$a", "Lvu2/a;", "", "execute", "()V", "Ltz2/u;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ltz2/u;", "getTelemetryProvider", "()Ltz2/u;", "telemetryProvider", "Ln0/i1;", "", "b", "Ln0/i1;", "getStartTime", "()Ln0/i1;", "startTime", "La03/j;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "La03/j;", "getSharedUIMutationsViewModel", "()La03/j;", "sharedUIMutationsViewModel", "", "d", "Ljava/lang/String;", "getComponentName", "()Ljava/lang/String;", "componentName", "Lmd0/u40;", "e", "Lmd0/u40;", "getContextInput", "()Lmd0/u40;", "contextInput", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: zu2.b$a */
    public static final class a implements InterfaceC78415a {

        /* renamed from: a, reason: from kotlin metadata */
        public final InterfaceC74589u telemetryProvider;

        /* renamed from: b, reason: from kotlin metadata */
        public final InterfaceC53449i1<Long> startTime;

        /* renamed from: c, reason: from kotlin metadata */
        public final C0083j sharedUIMutationsViewModel;

        /* renamed from: d, reason: from kotlin metadata */
        public final String componentName;

        /* renamed from: e, reason: from kotlin metadata */
        public final ContextInput contextInput;

        /* renamed from: f */
        public final /* synthetic */ String f366586f;

        /* renamed from: g */
        public final /* synthetic */ String f366587g;

        /* renamed from: h */
        public final /* synthetic */ String f366588h;

        /* renamed from: i */
        public final /* synthetic */ Function1<List<? extends AbstractC74249l0<?>>, Unit> f366589i;

        /* renamed from: j */
        public final /* synthetic */ TripsUIToast f366590j;

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC3048a interfaceC3048a, String str, String str2, String str3, String str4, Function1<? super List<? extends AbstractC74249l0<?>>, Unit> function1, TripsUIToast tripsUIToast) {
            this.f366586f = str2;
            this.f366587g = str3;
            this.f366588h = str4;
            this.f366589i = function1;
            this.f366590j = tripsUIToast;
            this.telemetryProvider = (InterfaceC74589u) interfaceC3048a.mo12231e(C66903q.m209721T());
            interfaceC3048a.mo12271u(88477530);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            this.startTime = (InterfaceC53449i1) objMo12199O;
            this.sharedUIMutationsViewModel = C66892f0.m209696u(interfaceC3048a, 0);
            this.componentName = str + "_EditTripMutation";
            this.contextInput = C66892f0.m209675E(interfaceC3048a, 0);
        }

        /* renamed from: c */
        public static final Unit m278503c(a aVar, Function1 function1, TripsUIToast tripsUIToast, AbstractC76863d result) {
            Intrinsics.checkNotNullParameter(result, "result");
            C78441a.m246313a(result, aVar.startTime.getValue(), aVar.componentName, aVar.telemetryProvider);
            if (result instanceof AbstractC76863d.Error) {
                aVar.startTime.setValue(null);
                function1.invoke(C41063f.m123530q(new C74273y(InterfaceC74271w0.a.f300123a, null, 2, null), new C74247k0(new TripsToastSignalPayload(tripsUIToast.getText(), null, null, null, null, C7025a.m30038a(tripsUIToast), false, null, 222, null))));
            } else if (result instanceof AbstractC76863d.Loading) {
                aVar.startTime.setValue(Long.valueOf(System.currentTimeMillis()));
                function1.invoke(C41062e.m123518e(new C74273y(InterfaceC74271w0.c.f300125a, null, 2, null)));
            } else {
                if (!(result instanceof AbstractC76863d.Success)) {
                    throw new NoWhenBranchMatchedException();
                }
                SharedUIAndroid_EditTripMutation.Data data = (SharedUIAndroid_EditTripMutation.Data) ((AbstractC76863d.Success) result).mo240752a();
                aVar.startTime.setValue(null);
                function1.invoke(C41063f.m123530q(new C74273y(InterfaceC74271w0.a.f300123a, null, 2, null), new C74247k0(new TripsToastSignalPayload(C88586b.m278501c(data).getText(), null, null, null, null, C7025a.m30038a(C88586b.m278501c(data)), false, null, 222, null)), new C74246k()));
            }
            return Unit.f159932a;
        }

        @Override // vu2.InterfaceC78415a
        public void execute() {
            C0083j c0083j = this.sharedUIMutationsViewModel;
            ContextInput contextInput = this.contextInput;
            String str = this.f366586f;
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            SharedUIAndroid_EditTripMutation sharedUIAndroid_EditTripMutation = new SharedUIAndroid_EditTripMutation(contextInput, str, companion.m146519c(this.f366587g), companion.m146519c(this.f366588h));
            final Function1<List<? extends AbstractC74249l0<?>>, Unit> function1 = this.f366589i;
            final TripsUIToast tripsUIToast = this.f366590j;
            C0083j.m233s3(c0083j, sharedUIAndroid_EditTripMutation, null, new Function1() { // from class: zu2.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C88586b.a.m278503c(this.f366578d, function1, tripsUIToast, (AbstractC76863d) obj);
                }
            }, 2, null);
        }
    }

    @NotNull
    /* renamed from: b */
    public static final InterfaceC78415a m278500b(@NotNull String tripId, String str, String str2, @NotNull String telemetryComponentName, @NotNull TripsUIToast errorToast, @NotNull Function1<? super List<? extends AbstractC74249l0<?>>, Unit> onResult, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(telemetryComponentName, "telemetryComponentName");
        Intrinsics.checkNotNullParameter(errorToast, "errorToast");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        interfaceC3048a.mo12271u(1353666935);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1353666935, i14, -1, "com.eg.shareduicomponents.trips.mutation.editTrip.editTripMutation (EditTripMutation.kt:30)");
        }
        a aVar = new a(interfaceC3048a, telemetryComponentName, tripId, str, str2, onResult, errorToast);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return aVar;
    }

    /* renamed from: c */
    public static final TripsUIToast m278501c(SharedUIAndroid_EditTripMutation.Data data) {
        return data.getEditTrip().getTripsUIEditTripResponse().getToast().getTripsUIToast();
    }
}
