package m23;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.p019ui.platform.InterfaceC3552y2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import et2.C25642l0;
import j23.AbstractC36073o;
import kotlin.C53512x1;
import kotlin.Function0;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import ma.AbstractC46506w0;
import md0.BabyQuipCarouselRequestInput;
import md0.z04;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import uz2.EnumC76865f;
import wt2.C80871f;
import wt2.InterfaceC80867b;
import wt2.InterfaceC80868c;
import wz2.EnumC81214a;

/* compiled from: EGBabyQuipRecommendationViewHolder.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\r\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lm23/b;", "Lj23/o;", "Lm23/d;", "Landroidx/compose/ui/platform/ComposeView;", "composeView", "<init>", "(Landroidx/compose/ui/platform/ComposeView;)V", "viewModel", "", PhoneLaunchActivity.TAG, "(Lm23/d;)V", "onViewRecycled", "()V", "d", "(Lm23/d;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/platform/ComposeView;", "getComposeView", "()Landroidx/compose/ui/platform/ComposeView;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: m23.b */
/* loaded from: classes3.dex */
public final class C46010b extends AbstractC36073o<InterfaceC46012d> {

    /* renamed from: e */
    public static final int f184924e = ComposeView.f19384f;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final ComposeView composeView;

    /* compiled from: EGBabyQuipRecommendationViewHolder.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: m23.b$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC46506w0<String> f184926d;

        /* renamed from: e */
        public final /* synthetic */ String f184927e;

        /* renamed from: f */
        public final /* synthetic */ z04 f184928f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC80867b f184929g;

        /* compiled from: EGBabyQuipRecommendationViewHolder.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: m23.b$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C89953a extends FunctionReferenceImpl implements Function1<InterfaceC80868c, Unit> {
            public C89953a(Object obj) {
                super(1, obj, InterfaceC80867b.class, "navigate", "navigate(Lcom/eg/shareduicomponents/trips/common/navigation/TripsNavigationAction;)V", 0);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC80868c interfaceC80868c) {
                invoke2(interfaceC80868c);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(InterfaceC80868c p04) {
                Intrinsics.checkNotNullParameter(p04, "p0");
                ((InterfaceC80867b) this.receiver).navigate(p04);
            }
        }

        public a(AbstractC46506w0<String> abstractC46506w0, String str, z04 z04Var, InterfaceC80867b interfaceC80867b) {
            this.f184926d = abstractC46506w0;
            this.f184927e = str;
            this.f184928f = z04Var;
            this.f184929g = interfaceC80867b;
        }

        /* renamed from: a */
        public final void m144910a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2053551375, i14, -1, "com.egcomponents.babyquipRecommendation.EGBabyQuipRecommendationViewHolder.BabyQuipRecommendation.<anonymous>.<anonymous> (EGBabyQuipRecommendationViewHolder.kt:46)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            BabyQuipCarouselRequestInput babyQuipCarouselRequestInput = new BabyQuipCarouselRequestInput(this.f184926d, this.f184927e, this.f184928f);
            InterfaceC80867b interfaceC80867b = this.f184929g;
            interfaceC3048a.mo12271u(50804033);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC80867b);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new C89953a(interfaceC80867b);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C25642l0.m76227b(babyQuipCarouselRequestInput, null, EnumC81214a.f335356f, EnumC76865f.f311916h, null, false, null, null, null, companion, (Function1) ((KFunction) objMo12199O), interfaceC3048a, 805309824, 0, 498);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m144910a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGBabyQuipRecommendationViewHolder.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: m23.b$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: e */
        public final /* synthetic */ InterfaceC46012d f184931e;

        public b(InterfaceC46012d interfaceC46012d) {
            this.f184931e = interfaceC46012d;
        }

        /* renamed from: a */
        public final void m144911a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-245882988, i14, -1, "com.egcomponents.babyquipRecommendation.EGBabyQuipRecommendationViewHolder.bindViewModel.<anonymous> (EGBabyQuipRecommendationViewHolder.kt:28)");
            }
            C46010b.this.m144908d(this.f184931e, interfaceC3048a, ComposeView.f19384f << 3);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m144911a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C46010b(@NotNull ComposeView composeView) {
        super(composeView);
        Intrinsics.checkNotNullParameter(composeView, "composeView");
        this.composeView = composeView;
        composeView.setViewCompositionStrategy(InterfaceC3552y2.d.f19893b);
    }

    /* renamed from: e */
    public static final Unit m144907e(C46010b c46010b, InterfaceC46012d interfaceC46012d, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        c46010b.m144908d(interfaceC46012d, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: d */
    public final void m144908d(@NotNull final InterfaceC46012d viewModel, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1947434953);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(viewModel) : interfaceC3048aMo12172C.mo12203Q(viewModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1947434953, i15, -1, "com.egcomponents.babyquipRecommendation.EGBabyQuipRecommendationViewHolder.BabyQuipRecommendation (EGBabyQuipRecommendationViewHolder.kt:39)");
            }
            String tripEncodedItemId = viewModel.getTripEncodedItemId();
            AbstractC46506w0 present = tripEncodedItemId != null ? new AbstractC46506w0.Present(tripEncodedItemId) : AbstractC46506w0.a.f186573b;
            z04 tripsScreen = viewModel.getTripsScreen();
            InterfaceC80867b interfaceC80867b = (InterfaceC80867b) interfaceC3048aMo12172C.mo12231e(C80871f.m255875f());
            String tripViewId = viewModel.getTripViewId();
            if (tripViewId != null) {
                Function0.m31516e(C76975c.m241308e(-2053551375, true, new a(present, tripViewId, tripsScreen, interfaceC80867b), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 6);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: m23.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C46010b.m144907e(this.f184921d, viewModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @Override // j23.AbstractC36073o
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public void mo616b(@NotNull InterfaceC46012d viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.composeView.setContent(C76975c.m241306c(-245882988, true, new b(viewModel)));
    }

    @Override // j23.AbstractC36073o
    public void onViewRecycled() {
        super.onViewRecycled();
        this.composeView.disposeComposition();
    }
}
