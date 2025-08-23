package com.expedia.bookings.androidcommon.aiagent;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.action.NavigateToChatGptAction;
import com.expedia.bookings.androidcommon.action.StorefrontAction;
import com.expedia.bookings.androidcommon.aiagent.chatgpt.ChatGptTracking;
import com.expedia.bookings.androidcommon.template.block.Block;
import com.expedia.bookings.androidcommon.template.block.composer.AbstractBlockComposer;
import com.expedia.bookings.androidcommon.uilistitem.AIAgentEntryItem;
import com.expedia.bookings.androidcommon.uilistitem.AIAgentType;
import com.expedia.bookings.androidcommon.uilistitem.ChatGptBannerData;
import com.expedia.bookings.androidcommon.uilistitem.TnLChatBannerData;
import hz2.C33416e;
import java.util.Map;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kx2.C42353j;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import vq1.C78233p;

/* compiled from: AIAgentBlockComposer.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006JG\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000f0\u000eH\u0015¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/aiagent/AIAgentBlockComposer;", "Lcom/expedia/bookings/androidcommon/template/block/composer/AbstractBlockComposer;", "Lcom/expedia/bookings/androidcommon/uilistitem/AIAgentEntryItem;", "Lcom/expedia/bookings/androidcommon/aiagent/chatgpt/ChatGptTracking;", "chatGptTracking", "<init>", "(Lcom/expedia/bookings/androidcommon/aiagent/chatgpt/ChatGptTracking;)V", "block", "Landroidx/compose/ui/Modifier;", "modifier", "", "", "", "additionalContextArgs", "Lkotlin/Function1;", "", "onAction", "Content", "(Lcom/expedia/bookings/androidcommon/uilistitem/AIAgentEntryItem;Landroidx/compose/ui/Modifier;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/bookings/androidcommon/aiagent/chatgpt/ChatGptTracking;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class AIAgentBlockComposer extends AbstractBlockComposer<AIAgentEntryItem> {
    public static final int $stable = 0;

    @NotNull
    private final ChatGptTracking chatGptTracking;

    public AIAgentBlockComposer(@NotNull ChatGptTracking chatGptTracking) {
        Intrinsics.checkNotNullParameter(chatGptTracking, "chatGptTracking");
        this.chatGptTracking = chatGptTracking;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$4$lambda$3(AIAgentBlockComposer aIAgentBlockComposer) {
        aIAgentBlockComposer.chatGptTracking.trackChatGptHomeEntryShown();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$7$lambda$6$lambda$5(Function1 function1, AIAgentEntryItem aIAgentEntryItem) {
        function1.invoke(aIAgentEntryItem.getAction());
        return Unit.f159932a;
    }

    @Override // com.expedia.bookings.androidcommon.template.block.composer.AbstractBlockComposer
    public /* bridge */ /* synthetic */ void Content(Block block, Modifier modifier, Map map, Function1 function1, InterfaceC3048a interfaceC3048a, int i14) {
        Content((AIAgentEntryItem) block, modifier, (Map<String, ? extends Object>) map, (Function1<Object, Unit>) function1, interfaceC3048a, i14);
    }

    public void Content(@NotNull final AIAgentEntryItem block, @NotNull Modifier modifier, @NotNull Map<String, ? extends Object> additionalContextArgs, @NotNull final Function1<Object, Unit> onAction, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(additionalContextArgs, "additionalContextArgs");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        interfaceC3048a.mo12271u(448796443);
        if (C3049b.m12463J()) {
            C3049b.m12472S(448796443, i14, -1, "com.expedia.bookings.androidcommon.aiagent.AIAgentBlockComposer.Content (AIAgentBlockComposer.kt:35)");
        }
        StorefrontAction action = block.getAction();
        Intrinsics.m123813h(action, "null cannot be cast to non-null type com.expedia.bookings.androidcommon.action.NavigateToChatGptAction");
        final NavigateToChatGptAction navigateToChatGptAction = (NavigateToChatGptAction) action;
        interfaceC3048a.mo12271u(154765484);
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = C53513x2.m167685f("", null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
        interfaceC3048a.mo12262r();
        final TnLChatBannerData romieBannerTnLData = block.getRomieBannerTnLData();
        if (block.getAiAgentType() == AIAgentType.AI_AGENT) {
            interfaceC3048a.mo12271u(502915602);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifier);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.mo12169B()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C33416e.f126056a.m99020b(C76975c.m241308e(166136340, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.androidcommon.aiagent.AIAgentBlockComposer$Content$1$1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) {
                    if ((i15 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(166136340, i15, -1, "com.expedia.bookings.androidcommon.aiagent.AIAgentBlockComposer.Content.<anonymous>.<anonymous> (AIAgentBlockComposer.kt:43)");
                    }
                    AIAgentBlockComposerKt.AiAgentChatBanner(interfaceC53449i1, navigateToChatGptAction, onAction, interfaceC3048a2, 6);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048a, 54), interfaceC3048a, (C33416e.f126058c << 3) | 6);
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12262r();
        } else if (romieBannerTnLData != null && block.getAiAgentType() == AIAgentType.ROMIE) {
            interfaceC3048a.mo12271u(503315750);
            InterfaceC3321k0 interfaceC3321k0M7207h2 = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifier);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.mo12169B()) {
                interfaceC3048a.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2024l c2024l2 = C2024l.f10204a;
            C33416e.f126056a.m99020b(C76975c.m241308e(-1428799363, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.androidcommon.aiagent.AIAgentBlockComposer$Content$2$1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) {
                    if ((i15 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-1428799363, i15, -1, "com.expedia.bookings.androidcommon.aiagent.AIAgentBlockComposer.Content.<anonymous>.<anonymous> (AIAgentBlockComposer.kt:53)");
                    }
                    AIAgentBlockComposerKt.ComposeRomieBanner(romieBannerTnLData, interfaceC53449i1, navigateToChatGptAction, onAction, interfaceC3048a2, 48);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048a, 54), interfaceC3048a, (C33416e.f126058c << 3) | 6);
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12262r();
        } else if (block.getAiAgentType() == AIAgentType.CHAT_GPT) {
            interfaceC3048a.mo12271u(503737815);
            interfaceC3048a.mo12271u(154802625);
            boolean z14 = (((57344 & i14) ^ 24576) > 16384 && interfaceC3048a.mo12268t(this)) || (i14 & 24576) == 16384;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (z14 || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: com.expedia.bookings.androidcommon.aiagent.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AIAgentBlockComposer.Content$lambda$4$lambda$3(this.f47364d);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            boolean z15 = true;
            Modifier modifierM245735z = C78233p.m245735z(modifier, "ChatGptBannerIdentifier", null, true, false, false, null, (Function0) objMo12199O2, 58, null);
            InterfaceC3321k0 interfaceC3321k0M7207h3 = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a3 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a, modifierM245735z);
            InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a3 = companion4.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.mo12169B()) {
                interfaceC3048a.mo12213V(function0M14357a3);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7207h3, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion4.m14358b();
            if (interfaceC3048aM167455a3.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion4.m14362f());
            C2024l c2024l3 = C2024l.f10204a;
            ChatGptBannerData chatGptBannerData = block.getChatGptBannerData();
            boolean zIsHcom = chatGptBannerData != null ? chatGptBannerData.isHcom() : false;
            interfaceC3048a.mo12271u(2035482066);
            boolean z16 = (((i14 & 7168) ^ 3072) > 2048 && interfaceC3048a.mo12268t(onAction)) || (i14 & 3072) == 2048;
            if ((((i14 & 14) ^ 6) <= 4 || !interfaceC3048a.mo12268t(block)) && (i14 & 6) != 4) {
                z15 = false;
            }
            boolean z17 = z16 | z15;
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (z17 || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function0() { // from class: com.expedia.bookings.androidcommon.aiagent.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AIAgentBlockComposer.Content$lambda$7$lambda$6$lambda$5(onAction, block);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            C42353j.m133437m(null, zIsHcom, (Function0) objMo12199O3, interfaceC3048a, 0, 1);
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(504258677);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }
}
