package androidx.compose.foundation;

import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3513p1;
import androidx.compose.p019ui.platform.C3523r1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.AbstractC53500u1;
import kotlin.C53482q;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0014j;

/* compiled from: Indication.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a#\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006\"\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n¨\u0006\f"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "La0/j;", "interactionSource", "Landroidx/compose/foundation/l0;", "indication", "b", "(Landroidx/compose/ui/Modifier;La0/j;Landroidx/compose/foundation/l0;)Landroidx/compose/ui/Modifier;", "Ln0/u1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ln0/u1;", "()Ln0/u1;", "LocalIndication", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.n0 */
/* loaded from: classes.dex */
public final class C2259n0 {

    /* renamed from: a */
    @NotNull
    public static final AbstractC53500u1<InterfaceC1966l0> f11339a = C53482q.m167590f(a.f11340d);

    /* compiled from: Indication.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/foundation/l0;", "g", "()Landroidx/compose/foundation/l0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.n0$a */
    public static final class a extends Lambda implements Function0<InterfaceC1966l0> {

        /* renamed from: d */
        public static final a f11340d = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final InterfaceC1966l0 invoke() {
            return C2658w.f13754a;
        }
    }

    /* compiled from: InspectableValue.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/platform/r1;", "", "invoke", "(Landroidx/compose/ui/platform/r1;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.n0$b */
    public static final class b extends Lambda implements Function1<C3523r1, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC0014j f11341d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC1966l0 f11342e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC0014j interfaceC0014j, InterfaceC1966l0 interfaceC1966l0) {
            super(1);
            this.f11341d = interfaceC0014j;
            this.f11342e = interfaceC1966l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3523r1 c3523r1) {
            invoke2(c3523r1);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull C3523r1 c3523r1) {
            c3523r1.m15214d("indication");
            c3523r1.getProperties().m15356c("interactionSource", this.f11341d);
            c3523r1.getProperties().m15356c("indication", this.f11342e);
        }
    }

    /* compiled from: Indication.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.n0$c */
    public static final class c extends Lambda implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC1966l0 f11343d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0014j f11344e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC1966l0 interfaceC1966l0, InterfaceC0014j interfaceC0014j) {
            super(3);
            this.f11343d = interfaceC1966l0;
            this.f11344e = interfaceC0014j;
        }

        @NotNull
        /* renamed from: a */
        public final Modifier m8485a(@NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(-353972293);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-353972293, i14, -1, "androidx.compose.foundation.indication.<anonymous> (Indication.kt:182)");
            }
            InterfaceC2256m0 interfaceC2256m0Mo7194a = this.f11343d.mo7194a(this.f11344e, interfaceC3048a, 0);
            boolean zMo12268t = interfaceC3048a.mo12268t(interfaceC2256m0Mo7194a);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new IndicationModifier(interfaceC2256m0Mo7194a);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            IndicationModifier indicationModifier = (IndicationModifier) objMo12199O;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return indicationModifier;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m8485a(modifier, interfaceC3048a, num.intValue());
        }
    }

    @NotNull
    /* renamed from: a */
    public static final AbstractC53500u1<InterfaceC1966l0> m8482a() {
        return f11339a;
    }

    @NotNull
    /* renamed from: b */
    public static final Modifier m8483b(@NotNull Modifier modifier, @NotNull InterfaceC0014j interfaceC0014j, InterfaceC1966l0 interfaceC1966l0) {
        if (interfaceC1966l0 == null) {
            return modifier;
        }
        if (interfaceC1966l0 instanceof InterfaceC2265p0) {
            return modifier.then(new IndicationModifierElement(interfaceC0014j, (InterfaceC2265p0) interfaceC1966l0));
        }
        return C3093f.m12879b(modifier, C3513p1.m15203b() ? new b(interfaceC0014j, interfaceC1966l0) : C3513p1.m15202a(), new c(interfaceC1966l0, interfaceC0014j));
    }
}
