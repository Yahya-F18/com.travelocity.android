package i33;

import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.p019ui.platform.InterfaceC3552y2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import i33.C33602p;
import j23.AbstractC36073o;
import java.util.List;
import kotlin.C53513x2;
import kotlin.C75354a;
import kotlin.Function0;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import sb3.Option;

/* compiled from: EGDSSelectComposeViewHolder.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Li33/p;", "Lj23/o;", "Li33/p0;", "Landroidx/compose/ui/platform/ComposeView;", "composeView", "<init>", "(Landroidx/compose/ui/platform/ComposeView;)V", "viewModel", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Li33/p0;)V", "onViewRecycled", "()V", "d", "Landroidx/compose/ui/platform/ComposeView;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: i33.p */
/* loaded from: classes3.dex */
public final class C33602p extends AbstractC36073o<SelectViewModel> {

    /* renamed from: e */
    public static final int f126848e = ComposeView.f19384f;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final ComposeView composeView;

    /* compiled from: EGDSSelectComposeViewHolder.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: i33.p$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ SelectViewModel f126850d;

        /* compiled from: EGDSSelectComposeViewHolder.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: i33.p$a$a, reason: collision with other inner class name */
        public static final class C89781a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ SelectViewModel f126851d;

            public C89781a(SelectViewModel selectViewModel) {
                this.f126851d = selectViewModel;
            }

            /* renamed from: h */
            public static final Unit m99743h(InterfaceC53449i1 interfaceC53449i1, SelectViewModel selectViewModel, Option it) {
                Intrinsics.checkNotNullParameter(it, "it");
                interfaceC53449i1.setValue(it);
                selectViewModel.m99748d().invoke(it);
                return Unit.f159932a;
            }

            /* renamed from: g */
            public final void m99744g(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(774584083, i14, -1, "com.egcomponents.formfield.EGDSSelectComposeViewHolder.bindViewModel.<anonymous>.<anonymous> (EGDSSelectComposeViewHolder.kt:22)");
                }
                interfaceC3048a.mo12271u(1010633861);
                SelectViewModel selectViewModel = this.f126851d;
                Object objMo12199O = interfaceC3048a.mo12199O();
                InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion.m12453a()) {
                    objMo12199O = C53513x2.m167685f(selectViewModel.getSelectedOption(), null, 2, null);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
                interfaceC3048a.mo12262r();
                List<Option> listM99749e = this.f126851d.m99749e();
                interfaceC3048a.mo12271u(1010644602);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
                interfaceC3048a.mo12262r();
                boolean enabled = this.f126851d.getEnabled();
                String label = this.f126851d.getLabel();
                if (label == null) {
                    label = "";
                }
                String errorMessage = this.f126851d.getErrorMessage();
                String str = errorMessage == null ? "" : errorMessage;
                boolean required = this.f126851d.getRequired();
                boolean readOnly = this.f126851d.getReadOnly();
                Option option = (Option) interfaceC53449i1.getValue();
                interfaceC3048a.mo12271u(1010640337);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f126851d);
                final SelectViewModel selectViewModel2 = this.f126851d;
                Object objMo12199O3 = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new Function1() { // from class: i33.o
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C33602p.a.C89781a.m99743h(interfaceC53449i1, selectViewModel2, (Option) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O3);
                }
                interfaceC3048a.mo12262r();
                C75354a.m236218b(listM99749e, option, (Function1) objMo12199O3, interfaceC53449i12, null, null, label, null, null, required, str, readOnly, enabled, null, interfaceC3048a, 3072, 0, 8624);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m99744g(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public a(SelectViewModel selectViewModel) {
            this.f126850d = selectViewModel;
        }

        /* renamed from: a */
        public final void m99741a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1988561314, i14, -1, "com.egcomponents.formfield.EGDSSelectComposeViewHolder.bindViewModel.<anonymous> (EGDSSelectComposeViewHolder.kt:21)");
            }
            Function0.m31514c(C76975c.m241308e(774584083, true, new C89781a(this.f126850d), interfaceC3048a, 54), interfaceC3048a, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m99741a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C33602p(@NotNull ComposeView composeView) {
        super(composeView);
        Intrinsics.checkNotNullParameter(composeView, "composeView");
        this.composeView = composeView;
        composeView.setViewCompositionStrategy(InterfaceC3552y2.d.f19893b);
    }

    @Override // j23.AbstractC36073o
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void mo616b(@NotNull SelectViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.composeView.setContent(C76975c.m241306c(-1988561314, true, new a(viewModel)));
    }

    @Override // j23.AbstractC36073o
    public void onViewRecycled() {
        super.onViewRecycled();
        this.composeView.disposeComposition();
    }
}
