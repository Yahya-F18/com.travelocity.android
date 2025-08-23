package h43;

import ad3.EGDSRadioButtonAttributes;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.p019ui.platform.InterfaceC3552y2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.C90394k1;
import com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18443m0;
import h43.C31357c;
import j23.AbstractC36073o;
import java.util.List;
import kotlin.C53473n2;
import kotlin.Function0;
import kotlin.InterfaceC53434f1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: EGRadioButtonGroupComposeViewHolder.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0011²\u0006\u000e\u0010\u0010\u001a\u00020\u000f8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lh43/c;", "Lj23/o;", "Lh43/a;", "Landroidx/compose/ui/platform/ComposeView;", "composeView", "<init>", "(Landroidx/compose/ui/platform/ComposeView;)V", "viewModel", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lh43/a;)V", "onViewRecycled", "()V", "d", "Landroidx/compose/ui/platform/ComposeView;", "", FlightDetailSideSheetViewModelImpl.FLIGHT_DETAIL_SELECTED_INDEX, "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: h43.c */
/* loaded from: classes3.dex */
public final class C31357c extends AbstractC36073o<EGDSRadioGroupComposeViewModel> {

    /* renamed from: e */
    public static final int f117446e = ComposeView.f19384f;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final ComposeView composeView;

    /* compiled from: EGRadioButtonGroupComposeViewHolder.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: h43.c$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSRadioGroupComposeViewModel f117448d;

        /* compiled from: EGRadioButtonGroupComposeViewHolder.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: h43.c$a$a, reason: collision with other inner class name */
        public static final class C89741a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ EGDSRadioGroupComposeViewModel f117449d;

            public C89741a(EGDSRadioGroupComposeViewModel eGDSRadioGroupComposeViewModel) {
                this.f117449d = eGDSRadioGroupComposeViewModel;
            }

            /* renamed from: h */
            private static final int m93426h(InterfaceC53434f1 interfaceC53434f1) {
                return interfaceC53434f1.getIntValue();
            }

            /* renamed from: i */
            private static final void m93427i(InterfaceC53434f1 interfaceC53434f1, int i14) {
                interfaceC53434f1.setIntValue(i14);
            }

            /* renamed from: k */
            public static final Unit m93428k(EGDSRadioGroupComposeViewModel eGDSRadioGroupComposeViewModel, InterfaceC53434f1 interfaceC53434f1, int i14) {
                m93427i(interfaceC53434f1, i14);
                eGDSRadioGroupComposeViewModel.m93420a().invoke(Integer.valueOf(i14));
                return Unit.f159932a;
            }

            /* renamed from: g */
            public final void m93429g(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-977717876, i14, -1, "com.egcomponents.radio.EGRadioButtonGroupComposeViewHolder.bindViewModel.<anonymous>.<anonymous> (EGRadioButtonGroupComposeViewHolder.kt:28)");
                }
                interfaceC3048a.mo12271u(-336499423);
                EGDSRadioGroupComposeViewModel eGDSRadioGroupComposeViewModel = this.f117449d;
                Object objMo12199O = interfaceC3048a.mo12199O();
                InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion.m12453a()) {
                    objMo12199O = C53473n2.m167575a(eGDSRadioGroupComposeViewModel.getSelectedIndex());
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                final InterfaceC53434f1 interfaceC53434f1 = (InterfaceC53434f1) objMo12199O;
                interfaceC3048a.mo12262r();
                List<EGDSRadioButtonAttributes> listM93421b = this.f117449d.m93421b();
                int iM93426h = m93426h(interfaceC53434f1);
                interfaceC3048a.mo12271u(-336491575);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f117449d);
                final EGDSRadioGroupComposeViewModel eGDSRadioGroupComposeViewModel2 = this.f117449d;
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: h43.b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C31357c.a.C89741a.m93428k(eGDSRadioGroupComposeViewModel2, interfaceC53434f1, ((Integer) obj).intValue());
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                C18443m0.m46089c(listM93421b, iM93426h, (Function1) objMo12199O2, null, null, interfaceC3048a, 0, 24);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m93429g(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public a(EGDSRadioGroupComposeViewModel eGDSRadioGroupComposeViewModel) {
            this.f117448d = eGDSRadioGroupComposeViewModel;
        }

        /* renamed from: a */
        public final void m93424a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(613954662, i14, -1, "com.egcomponents.radio.EGRadioButtonGroupComposeViewHolder.bindViewModel.<anonymous> (EGRadioButtonGroupComposeViewHolder.kt:27)");
            }
            Function0.m31516e(C76975c.m241308e(-977717876, true, new C89741a(this.f117448d), interfaceC3048a, 54), interfaceC3048a, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m93424a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C31357c(@NotNull ComposeView composeView) {
        super(composeView);
        Intrinsics.checkNotNullParameter(composeView, "composeView");
        this.composeView = composeView;
        composeView.setViewCompositionStrategy(InterfaceC3552y2.b.f19884b);
        C90394k1.m18713b(composeView, C90394k1.m18712a(composeView));
    }

    @Override // j23.AbstractC36073o
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void mo616b(@NotNull EGDSRadioGroupComposeViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.composeView.setContent(C76975c.m241306c(613954662, true, new a(viewModel)));
    }

    @Override // j23.AbstractC36073o
    public void onViewRecycled() {
        super.onViewRecycled();
        this.composeView.disposeComposition();
    }
}
