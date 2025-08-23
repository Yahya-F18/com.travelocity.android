package com.expedia.profile.settings.language;

import ad3.EGDSRadioButtonAttributes;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.profile.settings.RadioButtonDialogKt;
import com.expedia.profile.settings.SettingsTestTags;
import java.util.List;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: LanguageSelectDialog.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0007²\u0006\f\u0010\u0006\u001a\u00020\u00058\nX\u008a\u0084\u0002"}, m122960d2 = {"Lcom/expedia/profile/settings/language/LanguageSelectDialogViewModel;", "viewModel", "", "LanguageSelectDialog", "(Lcom/expedia/profile/settings/language/LanguageSelectDialogViewModel;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/profile/settings/language/LanguageSelectDialogState;", "state", "profile_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class LanguageSelectDialogKt {
    public static final void LanguageSelectDialog(@NotNull final LanguageSelectDialogViewModel viewModel, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1309202417);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(viewModel) : interfaceC3048aMo12172C.mo12203Q(viewModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1309202417, i15, -1, "com.expedia.profile.settings.language.LanguageSelectDialog (LanguageSelectDialog.kt:13)");
            }
            boolean z14 = false;
            InterfaceC53426d3 interfaceC53426d3M167615b = C53493s2.m167615b(viewModel.getLanguageSelectDialogState(), null, interfaceC3048aMo12172C, 0, 1);
            if (LanguageSelectDialog$lambda$0(interfaceC53426d3M167615b).isVisible()) {
                List<EGDSRadioButtonAttributes> languageOptions = LanguageSelectDialog$lambda$0(interfaceC53426d3M167615b).getLanguageOptions();
                int indexOfSelectedLanguage = LanguageSelectDialog$lambda$0(interfaceC53426d3M167615b).getIndexOfSelectedLanguage();
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, SettingsTestTags.LANGUAGE_SELECT_DIALOG);
                interfaceC3048aMo12172C.mo12271u(-466717093);
                int i16 = i15 & 14;
                boolean z15 = i16 == 4 || ((i15 & 8) != 0 && interfaceC3048aMo12172C.mo12203Q(viewModel));
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: com.expedia.profile.settings.language.a
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LanguageSelectDialogKt.LanguageSelectDialog$lambda$2$lambda$1(viewModel, ((Integer) obj).intValue());
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                Function1 function1 = (Function1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(-466713810);
                if (i16 == 4 || ((i15 & 8) != 0 && interfaceC3048aMo12172C.mo12203Q(viewModel))) {
                    z14 = true;
                }
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: com.expedia.profile.settings.language.b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LanguageSelectDialogKt.LanguageSelectDialog$lambda$4$lambda$3(viewModel, ((Boolean) obj).booleanValue());
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                RadioButtonDialogKt.RadioButtonDialog(languageOptions, function1, indexOfSelectedLanguage, (Function1) objMo12199O2, modifierM15206a, interfaceC3048aMo12172C, 24576, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.profile.settings.language.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LanguageSelectDialogKt.LanguageSelectDialog$lambda$5(viewModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final LanguageSelectDialogState LanguageSelectDialog$lambda$0(InterfaceC53426d3<LanguageSelectDialogState> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LanguageSelectDialog$lambda$2$lambda$1(LanguageSelectDialogViewModel languageSelectDialogViewModel, int i14) {
        languageSelectDialogViewModel.selectLanguage(i14);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LanguageSelectDialog$lambda$4$lambda$3(LanguageSelectDialogViewModel languageSelectDialogViewModel, boolean z14) {
        if (z14) {
            languageSelectDialogViewModel.confirmSelectedLanguage();
        } else {
            languageSelectDialogViewModel.hideLanguageSelectDialog();
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LanguageSelectDialog$lambda$5(LanguageSelectDialogViewModel languageSelectDialogViewModel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        LanguageSelectDialog(languageSelectDialogViewModel, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
