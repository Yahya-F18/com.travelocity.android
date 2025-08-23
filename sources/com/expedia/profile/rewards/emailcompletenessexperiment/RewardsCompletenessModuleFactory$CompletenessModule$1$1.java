package com.expedia.profile.rewards.emailcompletenessexperiment;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import qw1.AbstractC63277x;
import qw1.C63271r;
import yv1.AbstractC86175e;

/* compiled from: RewardsCompletenessModuleFactory.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class RewardsCompletenessModuleFactory$CompletenessModule$1$1 implements Function2<InterfaceC3048a, Integer, Unit> {
    final /* synthetic */ Modifier $modifier;
    final /* synthetic */ AbstractC63277x $prompt;
    final /* synthetic */ RewardsCompletenessModuleFactory this$0;

    public RewardsCompletenessModuleFactory$CompletenessModule$1$1(AbstractC63277x abstractC63277x, Modifier modifier, RewardsCompletenessModuleFactory rewardsCompletenessModuleFactory) {
        this.$prompt = abstractC63277x;
        this.$modifier = modifier;
        this.this$0 = rewardsCompletenessModuleFactory;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(RewardsCompletenessModuleFactory rewardsCompletenessModuleFactory, AbstractC86175e event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof AbstractC86175e.ProfileCompletenessAction) {
            AbstractC86175e.ProfileCompletenessAction profileCompletenessAction = (AbstractC86175e.ProfileCompletenessAction) event;
            rewardsCompletenessModuleFactory.getProfileCompletenessViewModel$profile_release().mo196741c3(profileCompletenessAction.getAction(), profileCompletenessAction.getPromptType(), rewardsCompletenessModuleFactory.upContextProvider.getContextInput(), rewardsCompletenessModuleFactory.upContextProvider.getClientInfoInput(), rewardsCompletenessModuleFactory.contextInputProvider.getContextInput());
        }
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
            C3049b.m12472S(1534426123, i14, -1, "com.expedia.profile.rewards.emailcompletenessexperiment.RewardsCompletenessModuleFactory.CompletenessModule.<anonymous>.<anonymous> (RewardsCompletenessModuleFactory.kt:111)");
        }
        AbstractC63277x.ProfileCompletenessPrompt profileCompletenessPrompt = (AbstractC63277x.ProfileCompletenessPrompt) this.$prompt;
        Modifier modifier = this.$modifier;
        interfaceC3048a.mo12271u(645770684);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0);
        final RewardsCompletenessModuleFactory rewardsCompletenessModuleFactory = this.this$0;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function1() { // from class: com.expedia.profile.rewards.emailcompletenessexperiment.g
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RewardsCompletenessModuleFactory$CompletenessModule$1$1.invoke$lambda$1$lambda$0(rewardsCompletenessModuleFactory, (AbstractC86175e) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        C63271r.m196726k(modifier, profileCompletenessPrompt, (Function1) objMo12199O, interfaceC3048a, AbstractC63277x.ProfileCompletenessPrompt.f252363d << 3, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }
}
