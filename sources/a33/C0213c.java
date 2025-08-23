package a33;

import a33.C0213c;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.p019ui.platform.InterfaceC3552y2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.data.SuggestionResultType;
import eu2.C25711d;
import hz2.C33416e;
import j23.AbstractC36073o;
import kotlin.C53512x1;
import kotlin.Function0;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import pt2.AbstractC60971a;

/* compiled from: EGEducationCardViewHolder.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"La33/c;", "Lj23/o;", "La33/e;", "Landroidx/compose/ui/platform/ComposeView;", "composeView", "<init>", "(Landroidx/compose/ui/platform/ComposeView;)V", "viewModel", "", "g", "(La33/e;)V", "onViewRecycled", "()V", "d", "(La33/e;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/platform/ComposeView;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: a33.c */
/* loaded from: classes3.dex */
public final class C0213c extends AbstractC36073o<InterfaceC0215e> {

    /* renamed from: e */
    public static final int f973e = ComposeView.f19384f;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final ComposeView composeView;

    /* compiled from: EGEducationCardViewHolder.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a33.c$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC0215e f975d;

        /* renamed from: e */
        public final /* synthetic */ C0213c f976e;

        /* compiled from: EGEducationCardViewHolder.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: a33.c$a$a, reason: collision with other inner class name */
        public static final class C89035a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC0215e f977d;

            /* renamed from: e */
            public final /* synthetic */ C0213c f978e;

            public C89035a(InterfaceC0215e interfaceC0215e, C0213c c0213c) {
                this.f977d = interfaceC0215e;
                this.f978e = c0213c;
            }

            /* renamed from: h */
            public static final Unit m621h(InterfaceC0215e interfaceC0215e, C0213c c0213c, AbstractC60971a it) {
                Intrinsics.checkNotNullParameter(it, "it");
                interfaceC0215e.onClick(c0213c.composeView, it);
                return Unit.f159932a;
            }

            /* renamed from: g */
            public final void m622g(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1268123328, i14, -1, "com.egcomponents.educationCard.EGEducationCardViewHolder.EducationCard.<anonymous>.<anonymous> (EGEducationCardViewHolder.kt:37)");
                }
                interfaceC3048a.mo12271u(900326934);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f977d) | interfaceC3048a.mo12203Q(this.f978e);
                final InterfaceC0215e interfaceC0215e = this.f977d;
                final C0213c c0213c = this.f978e;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: a33.b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C0213c.a.C89035a.m621h(interfaceC0215e, c0213c, (AbstractC60971a) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C25711d.m76389b(null, null, null, null, false, null, null, null, (Function1) objMo12199O, interfaceC3048a, 0, SuggestionResultType.REGION);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m622g(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public a(InterfaceC0215e interfaceC0215e, C0213c c0213c) {
            this.f975d = interfaceC0215e;
            this.f976e = c0213c;
        }

        /* renamed from: a */
        public final void m619a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(356978837, i14, -1, "com.egcomponents.educationCard.EGEducationCardViewHolder.EducationCard.<anonymous> (EGEducationCardViewHolder.kt:36)");
            }
            Function0.m31514c(C76975c.m241308e(-1268123328, true, new C89035a(this.f975d, this.f976e), interfaceC3048a, 54), interfaceC3048a, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m619a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGEducationCardViewHolder.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a33.c$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0215e f980e;

        public b(InterfaceC0215e interfaceC0215e) {
            this.f980e = interfaceC0215e;
        }

        /* renamed from: a */
        public final void m623a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1546251814, i14, -1, "com.egcomponents.educationCard.EGEducationCardViewHolder.bindViewModel.<anonymous> (EGEducationCardViewHolder.kt:23)");
            }
            C0213c.this.m617d(this.f980e, interfaceC3048a, ComposeView.f19384f << 3);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m623a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0213c(@NotNull ComposeView composeView) {
        super(composeView);
        Intrinsics.checkNotNullParameter(composeView, "composeView");
        this.composeView = composeView;
        composeView.setViewCompositionStrategy(InterfaceC3552y2.d.f19893b);
    }

    /* renamed from: e */
    public static final Unit m614e(C0213c c0213c, InterfaceC0215e interfaceC0215e, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        c0213c.m617d(interfaceC0215e, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: d */
    public final void m617d(@NotNull final InterfaceC0215e viewModel, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1524942061);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(viewModel) : interfaceC3048aMo12172C.mo12203Q(viewModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(this) : interfaceC3048aMo12172C.mo12203Q(this) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1524942061, i15, -1, "com.egcomponents.educationCard.EGEducationCardViewHolder.EducationCard (EGEducationCardViewHolder.kt:34)");
            }
            C33416e.f126056a.m99020b(C76975c.m241308e(356978837, true, new a(viewModel, this), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (C33416e.f126058c << 3) | 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: a33.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C0213c.m614e(this.f968d, viewModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @Override // j23.AbstractC36073o
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public void mo616b(@NotNull InterfaceC0215e viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.composeView.setContent(C76975c.m241306c(-1546251814, true, new b(viewModel)));
    }

    @Override // j23.AbstractC36073o
    public void onViewRecycled() {
        super.onViewRecycled();
        this.composeView.disposeComposition();
    }
}
