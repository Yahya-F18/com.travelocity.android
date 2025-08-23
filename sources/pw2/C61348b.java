package pw2;

import androidx.compose.material.InterfaceC2728d3;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18467w0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p658v0.C76975c;
import sb3.EnumC68193r;

/* compiled from: TripItinerarySheet.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pw2.b */
/* loaded from: classes2.dex */
public final class C61348b {

    /* renamed from: a */
    @NotNull
    public static final C61348b f243946a = new C61348b();

    /* renamed from: b */
    @NotNull
    public static Function3<InterfaceC2728d3, InterfaceC3048a, Integer, Unit> f243947b = C76975c.m241306c(80395957, false, a.f243948d);

    /* compiled from: TripItinerarySheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: pw2.b$a */
    public static final class a implements Function3<InterfaceC2728d3, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f243948d = new a();

        /* compiled from: TripItinerarySheet.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: pw2.b$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C90051a extends FunctionReferenceImpl implements Function0<Unit> {
            public C90051a(Object obj) {
                super(0, obj, InterfaceC2728d3.class, "performAction", "performAction()V", 0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ((InterfaceC2728d3) this.receiver).performAction();
            }
        }

        /* renamed from: a */
        public final void m191632a(InterfaceC2728d3 it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(80395957, i14, -1, "com.eg.shareduicomponents.trips.tripItinerary.ComposableSingletons$TripItinerarySheetKt.lambda-1.<anonymous> (TripItinerarySheet.kt:300)");
            }
            EnumC68193r enumC68193r = EnumC68193r.f272843e;
            float fM134762p = C42759h.m134762p(0);
            interfaceC3048a.mo12271u(-879138336);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(it);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new C90051a(it);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C18467w0.m46479a(it, enumC68193r, fM134762p, (Function0) ((KFunction) objMo12199O), interfaceC3048a, (i14 & 14) | 432);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2728d3 interfaceC2728d3, InterfaceC3048a interfaceC3048a, Integer num) {
            m191632a(interfaceC2728d3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function3<InterfaceC2728d3, InterfaceC3048a, Integer, Unit> m191631a() {
        return f243947b;
    }
}
