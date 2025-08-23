package zv2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.compose.C3660f;
import androidx.constraintlayout.compose.C3662g;
import androidx.constraintlayout.compose.C3672l;
import androidx.constraintlayout.compose.C3673l0;
import androidx.constraintlayout.compose.C3679o0;
import androidx.constraintlayout.compose.C3685s;
import androidx.constraintlayout.compose.ConstraintLayoutKt;
import androidx.constraintlayout.compose.InterfaceC3661f0;
import androidx.constraintlayout.compose.InterfaceC3676n;
import androidx.constraintlayout.compose.InterfaceC3681p0;
import androidx.constraintlayout.compose.InterfaceC3691y;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.components.core.composables.C18472z;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import f90.TripAssistGoalMessagingCard;
import gd3.EGDSIconSpotlightAttributes;
import io.ably.lib.transport.Defaults;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.vh1;
import md0.vr0;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p307i2.C33529t;
import p659v1.C77024i;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import pc3.EnumC59868b;
import qr1.C62963h;
import re.IconFragment;
import s72.C68032h;
import tz2.InterfaceC74590v;
import wt2.InterfaceC80868c;
import xv2.C84037a;
import xv3.InterfaceC84103o0;
import y40.TripsUITextLinkAction;

/* compiled from: TripAssistGoalMessagingCardComponent.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a-\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a!\u0010\n\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\f\u0010\r\u001a\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lf90/e;", "tripAssistGoalMessagingCard", "Lkotlin/Function1;", "Lwt2/c;", "", "navAction", "o", "(Lf90/e;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/ui/Modifier;", "modifier", "m", "(Lf90/e;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "k", "(Lf90/e;Landroidx/compose/runtime/a;I)V", "Landroidx/constraintlayout/compose/n;", Defaults.ABLY_VERSION_PARAM, "()Landroidx/constraintlayout/compose/n;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zv2.z */
/* loaded from: classes2.dex */
public final class C88741z {

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zv2.z$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f366991d;

        /* renamed from: e */
        public final /* synthetic */ C3673l0 f366992e;

        /* renamed from: f */
        public final /* synthetic */ Function2 f366993f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C3673l0 c3673l0, Function2 function2, int i14) {
            super(2);
            this.f366992e = c3673l0;
            this.f366993f = function2;
            this.f366991d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
            } else {
                this.f366992e.m15715g(interfaceC3048a, 8);
                this.f366993f.invoke(interfaceC3048a, Integer.valueOf((this.f366991d >> 18) & 14));
            }
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zv2.z$b */
    public static final class b extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f366994d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C3673l0 c3673l0) {
            super(1);
            this.f366994d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f366994d);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zv2.z$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f366995d;

        /* renamed from: e */
        public final /* synthetic */ C3673l0 f366996e;

        /* renamed from: f */
        public final /* synthetic */ Function2 f366997f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C3673l0 c3673l0, Function2 function2, int i14) {
            super(2);
            this.f366996e = c3673l0;
            this.f366997f = function2;
            this.f366995d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
            } else {
                this.f366996e.m15715g(interfaceC3048a, 8);
                this.f366997f.invoke(interfaceC3048a, Integer.valueOf((this.f366995d >> 18) & 14));
            }
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zv2.z$d */
    public static final class d extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f366998d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C3673l0 c3673l0) {
            super(1);
            this.f366998d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f366998d);
        }
    }

    /* compiled from: TripAssistGoalMessagingCardComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zv2.z$e */
    public static final class e implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TripAssistGoalMessagingCard f366999d;

        public e(TripAssistGoalMessagingCard tripAssistGoalMessagingCard) {
            this.f366999d = tripAssistGoalMessagingCard;
        }

        /* renamed from: a */
        public final void m278755a(InterfaceC3048a interfaceC3048a, int i14) {
            EnumC59868b enumC59868bM213510a;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1833082845, i14, -1, "com.eg.shareduicomponents.trips.tripAssist.TripAssistGoalMessagingCardBody.<anonymous> (TripAssistGoalMessagingCardComponent.kt:130)");
            }
            IconFragment iconFragmentM278684g = C88712a.m278684g(this.f366999d);
            interfaceC3048a.mo12271u(1764380456);
            if (iconFragmentM278684g != null) {
                Integer numM195972m = C62963h.m195972m(iconFragmentM278684g.getToken(), "icon__", interfaceC3048a, 48, 0);
                interfaceC3048a.mo12271u(1764382585);
                if (numM195972m != null) {
                    int iIntValue = numM195972m.intValue();
                    String description = iconFragmentM278684g.getDescription();
                    vh1 spotLight = iconFragmentM278684g.getSpotLight();
                    if (spotLight == null || (enumC59868bM213510a = C68032h.m213510a(spotLight)) == null) {
                        enumC59868bM213510a = EnumC59868b.f237986h;
                    }
                    C18472z.m46564b(new EGDSIconSpotlightAttributes(iIntValue, false, description, enumC59868bM213510a, 2, null), C3519q2.m15206a(C3672l.m15707d(Modifier.INSTANCE, "TripAssistGoalMessagingCardFrontIcon", null, 2, null), "TripAssistGoalMessagingCardFrontIcon"), interfaceC3048a, 0, 0);
                }
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12262r();
            C88741z.m278739k(this.f366999d, interfaceC3048a, 0);
            IconFragment iconFragmentM278685h = C88712a.m278685h(this.f366999d);
            if (iconFragmentM278685h != null) {
                Integer numM195972m2 = C62963h.m195972m(iconFragmentM278685h.getToken(), "icon__", interfaceC3048a, 48, 0);
                interfaceC3048a.mo12271u(1764407741);
                if (numM195972m2 != null) {
                    C18470y.m46500a(numM195972m2.intValue(), EnumC59867a.f237977h, C3519q2.m15206a(C3672l.m15707d(Modifier.INSTANCE, "TripAssistGoalMessagingCardTrailingIcon", null, 2, null), "TripAssistGoalMessagingCardTrailingIcon"), null, Integer.valueOf(EnumC52075c.f208134e.getColor()), interfaceC3048a, 48, 8);
                }
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m278755a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TripAssistGoalMessagingCardComponent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.tripAssist.TripAssistGoalMessagingCardComponentKt$TripAssistGoalMessagingCardComponent$2$1", m123675f = "TripAssistGoalMessagingCardComponent.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: zv2.z$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f367000d;

        /* renamed from: e */
        public final /* synthetic */ TripAssistGoalMessagingCard f367001e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f367002f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(TripAssistGoalMessagingCard tripAssistGoalMessagingCard, InterfaceC74590v interfaceC74590v, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f367001e = tripAssistGoalMessagingCard;
            this.f367002f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f367001e, this.f367002f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f367000d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C84037a.m264407d(this.f367002f, C88712a.m278688k(this.f367001e), vr0.f205001h, null, 4, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripAssistGoalMessagingCardComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zv2.z$g */
    public static final class g implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TripAssistGoalMessagingCard f367003d;

        public g(TripAssistGoalMessagingCard tripAssistGoalMessagingCard) {
            this.f367003d = tripAssistGoalMessagingCard;
        }

        /* renamed from: a */
        public final void m278756a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-615726117, i14, -1, "com.eg.shareduicomponents.trips.tripAssist.TripAssistGoalMessagingCardComponent.<anonymous> (TripAssistGoalMessagingCardComponent.kt:87)");
            }
            C88741z.m278741m(this.f367003d, null, interfaceC3048a, 0, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m278756a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: k */
    public static final void m278739k(final TripAssistGoalMessagingCard tripAssistGoalMessagingCard, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1280917767);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripAssistGoalMessagingCard) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1280917767, i15, -1, "com.eg.shareduicomponents.trips.tripAssist.AddMessageBody (TripAssistGoalMessagingCardComponent.kt:164)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C3672l.m15707d(C1998d1.m7352o(companion, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, 10, null), "TripAssistGoalMessagingBody", null, 2, null), "TripAssistGoalMessagingBody");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            String heading = C88712a.m278680c(tripAssistGoalMessagingCard).getHeading();
            AbstractC52073a.c cVar = new AbstractC52073a.c(EnumC52076d.f208149f, null, 0, null, 14, null);
            C33529t.Companion companion3 = C33529t.INSTANCE;
            C18465v0.m46468a(heading, cVar, C3519q2.m15206a(companion, "TripAssistGoalMessagingCardHeading"), companion3.m99605c(), 0, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 3) | 3456, 48);
            C18465v0.m46468a(C88712a.m278680c(tripAssistGoalMessagingCard).getMessage(), new AbstractC52073a.b(null, null, 0, null, 15, null), C3519q2.m15206a(C1998d1.m7352o(companion, 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null), "TripAssistGoalMessagingCardMessage"), companion3.m99605c(), 0, null, interfaceC3048aMo12172C, (AbstractC52073a.b.f208126f << 3) | 3072, 48);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zv2.v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C88741z.m278740l(tripAssistGoalMessagingCard, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m278740l(TripAssistGoalMessagingCard tripAssistGoalMessagingCard, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m278739k(tripAssistGoalMessagingCard, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m278741m(final f90.TripAssistGoalMessagingCard r20, androidx.compose.p019ui.Modifier r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 568
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zv2.C88741z.m278741m(f90.e, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: n */
    public static final Unit m278742n(TripAssistGoalMessagingCard tripAssistGoalMessagingCard, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m278741m(tripAssistGoalMessagingCard, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m278743o(@org.jetbrains.annotations.NotNull final f90.TripAssistGoalMessagingCard r23, kotlin.jvm.functions.Function1<? super wt2.InterfaceC80868c, kotlin.Unit> r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 422
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zv2.C88741z.m278743o(f90.e, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: p */
    public static final Unit m278744p(InterfaceC80868c it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m278745q(TripAssistGoalMessagingCard tripAssistGoalMessagingCard, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m278743o(tripAssistGoalMessagingCard, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m278746r(TripAssistGoalMessagingCard tripAssistGoalMessagingCard, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, C88712a.m278681d(tripAssistGoalMessagingCard));
        C77035t.m241640h0(clearAndSetSemantics, true);
        C77035t.m241654o0(clearAndSetSemantics, C77024i.INSTANCE.m241445a());
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m278747s(TripAssistGoalMessagingCard tripAssistGoalMessagingCard, TripsUITextLinkAction tripsUITextLinkAction, Function1 function1, InterfaceC74590v interfaceC74590v) {
        String strM278690m = C88712a.m278690m(tripAssistGoalMessagingCard);
        if (strM278690m != null) {
            function1.invoke(new InterfaceC80868c.e(strM278690m, false, false, false, false, 30, null));
        }
        C84037a.m264407d(interfaceC74590v, C88712a.m278689l(tripsUITextLinkAction), vr0.f205000g, null, 4, null);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final InterfaceC3676n m278750v() {
        return ConstraintLayoutKt.m15565a(new Function1() { // from class: zv2.u
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C88741z.m278751w((C3685s) obj);
            }
        });
    }

    /* renamed from: w */
    public static final Unit m278751w(C3685s ConstraintSet) {
        Intrinsics.checkNotNullParameter(ConstraintSet, "$this$ConstraintSet");
        final C3662g c3662gM15778p = ConstraintSet.m15778p("TripAssistGoalMessagingCardFrontIcon");
        C3662g c3662gM15778p2 = ConstraintSet.m15778p("TripAssistGoalMessagingBody");
        final C3662g c3662gM15778p3 = ConstraintSet.m15778p("TripAssistGoalMessagingCardTrailingIcon");
        ConstraintSet.m15777o(c3662gM15778p, new Function1() { // from class: zv2.w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C88741z.m278752x((C3660f) obj);
            }
        });
        ConstraintSet.m15777o(c3662gM15778p2, new Function1() { // from class: zv2.x
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C88741z.m278753y(c3662gM15778p, c3662gM15778p3, (C3660f) obj);
            }
        });
        ConstraintSet.m15777o(c3662gM15778p3, new Function1() { // from class: zv2.y
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C88741z.m278754z((C3660f) obj);
            }
        });
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m278752x(C3660f constrain) {
        Intrinsics.checkNotNullParameter(constrain, "$this$constrain");
        InterfaceC3661f0.a.m15662a(constrain.getTop(), constrain.getParent().getTop(), 0.0f, 0.0f, 6, null);
        InterfaceC3681p0.a.m15753a(constrain.getStart(), constrain.getParent().getStart(), 0.0f, 0.0f, 6, null);
        InterfaceC3661f0.a.m15662a(constrain.getBottom(), constrain.getParent().getBottom(), 0.0f, 0.0f, 6, null);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m278753y(C3662g c3662g, C3662g c3662g2, C3660f constrain) {
        Intrinsics.checkNotNullParameter(constrain, "$this$constrain");
        InterfaceC3661f0.a.m15662a(constrain.getTop(), c3662g.getTop(), 0.0f, 0.0f, 6, null);
        InterfaceC3661f0.a.m15662a(constrain.getBottom(), c3662g.getBottom(), 0.0f, 0.0f, 6, null);
        InterfaceC3681p0.a.m15753a(constrain.getStart(), c3662g.getEnd(), 0.0f, 0.0f, 6, null);
        InterfaceC3681p0.a.m15753a(constrain.getEnd(), c3662g2.getStart(), 0.0f, 0.0f, 6, null);
        constrain.m15655v(InterfaceC3691y.INSTANCE.m15785a());
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m278754z(C3660f constrain) {
        Intrinsics.checkNotNullParameter(constrain, "$this$constrain");
        InterfaceC3661f0.a.m15662a(constrain.getTop(), constrain.getParent().getTop(), 0.0f, 0.0f, 6, null);
        InterfaceC3681p0.a.m15753a(constrain.getEnd(), constrain.getParent().getEnd(), 0.0f, 0.0f, 6, null);
        InterfaceC3661f0.a.m15662a(constrain.getBottom(), constrain.getParent().getBottom(), 0.0f, 0.0f, 6, null);
        return Unit.f159932a;
    }
}
