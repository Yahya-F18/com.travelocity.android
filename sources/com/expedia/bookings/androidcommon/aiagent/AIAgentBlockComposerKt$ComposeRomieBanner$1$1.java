package com.expedia.bookings.androidcommon.aiagent;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.action.NavigateToChatGptAction;
import hy2.C33323i2;
import hy2.EnumC33331k2;
import hy2.RomieTextSuggestion;
import java.util.List;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AIAgentBlockComposer.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class AIAgentBlockComposerKt$ComposeRomieBanner$1$1 implements Function2<InterfaceC3048a, Integer, Unit> {
    final /* synthetic */ NavigateToChatGptAction $blockAction;
    final /* synthetic */ EnumC33331k2 $it;
    final /* synthetic */ Function1<Object, Unit> $onAction;
    final /* synthetic */ InterfaceC53449i1<String> $selectedSuggestionState;

    public AIAgentBlockComposerKt$ComposeRomieBanner$1$1(EnumC33331k2 enumC33331k2, InterfaceC53449i1<String> interfaceC53449i1, NavigateToChatGptAction navigateToChatGptAction, Function1<Object, Unit> function1) {
        this.$it = enumC33331k2;
        this.$selectedSuggestionState = interfaceC53449i1;
        this.$blockAction = navigateToChatGptAction;
        this.$onAction = function1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(NavigateToChatGptAction navigateToChatGptAction, InterfaceC53449i1 interfaceC53449i1, Function1 function1) {
        navigateToChatGptAction.setInitialPrompt((String) interfaceC53449i1.getValue());
        function1.invoke(navigateToChatGptAction);
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
        invoke(interfaceC3048a, num.intValue());
        return Unit.f159932a;
    }

    public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
        if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
            interfaceC3048a.mo12256p();
            return;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(1353008177, i14, -1, "com.expedia.bookings.androidcommon.aiagent.ComposeRomieBanner.<anonymous>.<anonymous> (AIAgentBlockComposer.kt:100)");
        }
        EnumC33331k2 enumC33331k2 = this.$it;
        List<RomieTextSuggestion> listM98662t = C33323i2.m98662t();
        InterfaceC53449i1<String> interfaceC53449i1 = this.$selectedSuggestionState;
        interfaceC3048a.mo12271u(-860228529);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(this.$blockAction) | interfaceC3048a.mo12268t(this.$selectedSuggestionState) | interfaceC3048a.mo12268t(this.$onAction);
        final NavigateToChatGptAction navigateToChatGptAction = this.$blockAction;
        final InterfaceC53449i1<String> interfaceC53449i12 = this.$selectedSuggestionState;
        final Function1<Object, Unit> function1 = this.$onAction;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function0() { // from class: com.expedia.bookings.androidcommon.aiagent.g
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AIAgentBlockComposerKt$ComposeRomieBanner$1$1.invoke$lambda$1$lambda$0(navigateToChatGptAction, interfaceC53449i12, function1);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        C33323i2.m98652j(enumC33331k2, listM98662t, interfaceC53449i1, (Function0) objMo12199O, interfaceC3048a, 0, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }
}
