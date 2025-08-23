package t13;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18441l0;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import o03.PasswordStrengthInput;
import o03.ProgressBarField;
import o03.StateField;
import org.jetbrains.annotations.NotNull;
import sb3.EnumC68186k;

/* compiled from: IdentityProgressBar.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0011\u0010\u0006\u001a\u00020\u0000*\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\t\u001a\u00020\b*\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lt13/b;", "viewModel", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lt13/b;Landroidx/compose/runtime/a;I)V", "Lo03/y7$d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lo03/y7$d;)Lt13/b;", "", "b", "(Lo03/y7$d;)Ljava/lang/String;", "ui_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: t13.a */
/* loaded from: classes3.dex */
public final class C71360a {

    /* compiled from: IdentityProgressBar.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: t13.a$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ProgressBarViewModel f285869d;

        /* renamed from: e */
        public final /* synthetic */ int f285870e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ProgressBarViewModel progressBarViewModel, int i14) {
            super(2);
            this.f285869d = progressBarViewModel;
            this.f285870e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C71360a.m223133a(this.f285869d, interfaceC3048a, C53512x1.m167679a(this.f285870e | 1));
        }
    }

    /* renamed from: a */
    public static final void m223133a(@NotNull ProgressBarViewModel viewModel, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-245864025);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-245864025, i14, -1, "com.eg.universal_login.ui.common.component.creation.password_strength.progress_bar.IdentityProgressBar (IdentityProgressBar.kt:27)");
        }
        C18441l0.m46064a(C3519q2.m15206a(Modifier.INSTANCE, "PROGRESS_BAR"), viewModel.m223140e().getValue(), viewModel.m223137b().getValue(), viewModel.m223138c().getValue().floatValue(), viewModel.m223141f().getValue(), viewModel.m223136a().getValue(), interfaceC3048aMo12172C, 0, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new a(viewModel, i14));
        }
    }

    /* renamed from: b */
    public static final String m223134b(PasswordStrengthInput.ProgressBar progressBar) {
        StateField stateField;
        ProgressBarField.State state = (ProgressBarField.State) CollectionsKt.firstOrNull(progressBar.getProgressBarField().m176569a());
        String strengthIndicator = (state == null || (stateField = state.getStateField()) == null) ? null : stateField.getStrengthIndicator();
        return strengthIndicator == null ? "" : strengthIndicator;
    }

    @NotNull
    /* renamed from: c */
    public static final ProgressBarViewModel m223135c(@NotNull PasswordStrengthInput.ProgressBar progressBar) {
        StateField stateField;
        Intrinsics.checkNotNullParameter(progressBar, "<this>");
        InterfaceC53449i1 interfaceC53449i1M167685f = C53513x2.m167685f(progressBar.getProgressBarField().getTitle(), null, 2, null);
        InterfaceC53449i1 interfaceC53449i1M167685f2 = C53513x2.m167685f(m223134b(progressBar), null, 2, null);
        String strM223134b = m223134b(progressBar);
        ProgressBarField.State state = (ProgressBarField.State) CollectionsKt.firstOrNull(progressBar.getProgressBarField().m176569a());
        String stateAccessibilityMessage = (state == null || (stateField = state.getStateField()) == null) ? null : stateField.getStateAccessibilityMessage();
        if (stateAccessibilityMessage == null) {
            stateAccessibilityMessage = "";
        }
        return new ProgressBarViewModel(interfaceC53449i1M167685f, interfaceC53449i1M167685f2, C53513x2.m167685f(strM223134b + stateAccessibilityMessage, null, 2, null), C53513x2.m167685f(Float.valueOf(0.0f), null, 2, null), progressBar.getProgressBarField().m176569a(), C53513x2.m167685f(EnumC68186k.f272787g, null, 2, null));
    }
}
