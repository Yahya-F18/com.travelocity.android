package com.expedia.bookings.androidcommon.aiagent;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.action.NavigateToChatGptAction;
import com.expedia.bookings.androidcommon.uilistitem.AIAgentType;
import com.expedia.bookings.androidcommon.uilistitem.TnLChatBannerData;
import hy2.C33374v1;
import hy2.C33388z1;
import hy2.EnumC33331k2;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.AiAgentEntryPointContextInput;
import md0.g50;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;

/* compiled from: AIAgentBlockComposer.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u001aA\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a9\u0010\r\u001a\u00020\t2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/uilistitem/TnLChatBannerData;", "isRomieBannerData", "Ln0/i1;", "", "selectedSuggestionState", "Lcom/expedia/bookings/androidcommon/action/NavigateToChatGptAction;", "blockAction", "Lkotlin/Function1;", "", "", "onAction", "ComposeRomieBanner", "(Lcom/expedia/bookings/androidcommon/uilistitem/TnLChatBannerData;Ln0/i1;Lcom/expedia/bookings/androidcommon/action/NavigateToChatGptAction;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "AiAgentChatBanner", "(Ln0/i1;Lcom/expedia/bookings/androidcommon/action/NavigateToChatGptAction;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class AIAgentBlockComposerKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void AiAgentChatBanner(final InterfaceC53449i1<String> interfaceC53449i1, final NavigateToChatGptAction navigateToChatGptAction, final Function1<Object, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-86274392);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(navigateToChatGptAction) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-86274392, i15, -1, "com.expedia.bookings.androidcommon.aiagent.AiAgentChatBanner (AIAgentBlockComposer.kt:123)");
            }
            AiAgentEntryPointContextInput aiAgentEntryPointContextInput = new AiAgentEntryPointContextInput(g50.f191500l, "homepage");
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(1523028289);
            boolean zMo12203Q = ((i15 & 14) == 4) | interfaceC3048aMo12172C.mo12203Q(navigateToChatGptAction) | ((i15 & 896) == 256);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.bookings.androidcommon.aiagent.e
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AIAgentBlockComposerKt.AiAgentChatBanner$lambda$5$lambda$4(navigateToChatGptAction, interfaceC53449i1, function1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C33374v1.m98837b(aiAgentEntryPointContextInput, null, null, null, null, false, null, null, null, interfaceC53449i1, companion, (Function0) objMo12199O, interfaceC3048aMo12172C, (i15 << 27) & 1879048192, 6, 510);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.androidcommon.aiagent.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AIAgentBlockComposerKt.AiAgentChatBanner$lambda$6(interfaceC53449i1, navigateToChatGptAction, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AiAgentChatBanner$lambda$5$lambda$4(NavigateToChatGptAction navigateToChatGptAction, InterfaceC53449i1 interfaceC53449i1, Function1 function1) {
        navigateToChatGptAction.setAIAgentType(AIAgentType.AI_AGENT);
        navigateToChatGptAction.setInitialPrompt((String) interfaceC53449i1.getValue());
        function1.invoke(navigateToChatGptAction);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AiAgentChatBanner$lambda$6(InterfaceC53449i1 interfaceC53449i1, NavigateToChatGptAction navigateToChatGptAction, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        AiAgentChatBanner(interfaceC53449i1, navigateToChatGptAction, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ComposeRomieBanner(final TnLChatBannerData tnLChatBannerData, final InterfaceC53449i1<String> interfaceC53449i1, final NavigateToChatGptAction navigateToChatGptAction, final Function1<Object, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-589880803);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(tnLChatBannerData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(navigateToChatGptAction) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-589880803, i15, -1, "com.expedia.bookings.androidcommon.aiagent.ComposeRomieBanner (AIAgentBlockComposer.kt:87)");
            }
            EnumC33331k2 enumC33331k2 = tnLChatBannerData.isRomieVariant1() ? EnumC33331k2.f125575e : tnLChatBannerData.isRomieVariant2() ? EnumC33331k2.f125576f : tnLChatBannerData.isRomieVariant3() ? EnumC33331k2.f125577g : null;
            if (enumC33331k2 != null) {
                InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(1353008177, true, new AIAgentBlockComposerKt$ComposeRomieBanner$1$1(enumC33331k2, interfaceC53449i1, navigateToChatGptAction, function1), interfaceC3048aMo12172C, 54);
                interfaceC3048aMo12172C.mo12271u(2062448418);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(navigateToChatGptAction) | ((i15 & 7168) == 2048);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: com.expedia.bookings.androidcommon.aiagent.c
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AIAgentBlockComposerKt.ComposeRomieBanner$lambda$2$lambda$1$lambda$0(navigateToChatGptAction, function1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C33388z1.m98902d(null, true, interfaceC76973aM241308e, (Function0) objMo12199O, interfaceC3048aMo12172C, 432, 1);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.androidcommon.aiagent.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AIAgentBlockComposerKt.ComposeRomieBanner$lambda$3(tnLChatBannerData, interfaceC53449i1, navigateToChatGptAction, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ComposeRomieBanner$lambda$2$lambda$1$lambda$0(NavigateToChatGptAction navigateToChatGptAction, Function1 function1) {
        navigateToChatGptAction.setInitialPrompt("");
        function1.invoke(navigateToChatGptAction);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ComposeRomieBanner$lambda$3(TnLChatBannerData tnLChatBannerData, InterfaceC53449i1 interfaceC53449i1, NavigateToChatGptAction navigateToChatGptAction, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        ComposeRomieBanner(tnLChatBannerData, interfaceC53449i1, navigateToChatGptAction, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
