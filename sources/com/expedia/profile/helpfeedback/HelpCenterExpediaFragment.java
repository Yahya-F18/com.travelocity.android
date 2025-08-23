package com.expedia.profile.helpfeedback;

import android.content.Intent;
import android.os.Bundle;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.profile.fragment.SharedUIFragment;
import com.expedia.profile.helpfeedback.actionhandler.HelpCenterExpediaActionHandler;
import g72.C29068m;
import kotlin.C33736j;
import kotlin.C33747p;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p373k7.C38792d;
import p658v0.C76975c;

/* compiled from: HelpCenterExpediaFragment.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0005\u0010\u0006R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001a\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/profile/helpfeedback/HelpCenterExpediaFragment;", "Lcom/expedia/profile/fragment/SharedUIFragment;", "<init>", "()V", "", "View", "(Landroidx/compose/runtime/a;I)V", "Lcom/expedia/profile/helpfeedback/actionhandler/HelpCenterExpediaActionHandler;", "actionHandler", "Lcom/expedia/profile/helpfeedback/actionhandler/HelpCenterExpediaActionHandler;", "getActionHandler", "()Lcom/expedia/profile/helpfeedback/actionhandler/HelpCenterExpediaActionHandler;", "setActionHandler", "(Lcom/expedia/profile/helpfeedback/actionhandler/HelpCenterExpediaActionHandler;)V", "Li7/p;", "navController", "Li7/p;", "getNavController", "()Li7/p;", "setNavController", "(Li7/p;)V", "Lcom/expedia/profile/helpfeedback/HelpCenterExpediaFragmentArgs;", "args$delegate", "Li7/j;", "getArgs", "()Lcom/expedia/profile/helpfeedback/HelpCenterExpediaFragmentArgs;", "args", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class HelpCenterExpediaFragment extends SharedUIFragment {
    public static final int $stable = 8;
    public HelpCenterExpediaActionHandler actionHandler;

    /* renamed from: args$delegate, reason: from kotlin metadata */
    @NotNull
    private final C33736j args = new C33736j(Reflection.m123839c(HelpCenterExpediaFragmentArgs.class), new Function0<Bundle>() { // from class: com.expedia.profile.helpfeedback.HelpCenterExpediaFragment$special$$inlined$navArgs$1
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Bundle invoke() {
            Bundle arguments = this.getArguments();
            if (arguments != null) {
                return arguments;
            }
            throw new IllegalStateException("Fragment " + this + " has null arguments");
        }
    });
    public C33747p navController;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit View$lambda$4$lambda$1$lambda$0(C33747p c33747p) {
        c33747p.m100283f0();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit View$lambda$4$lambda$3$lambda$2(C33747p c33747p, Intent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c33747p.getContext().startActivity(it);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final HelpCenterExpediaFragmentArgs getArgs() {
        return (HelpCenterExpediaFragmentArgs) this.args.getValue();
    }

    @Override // com.expedia.profile.fragment.SharedUIFragment
    public void View(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1465373867);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1465373867, i14, -1, "com.expedia.profile.helpfeedback.HelpCenterExpediaFragment.View (HelpCenterExpediaFragment.kt:21)");
        }
        setNavController(C38792d.m115975a(this));
        getActionHandler().setNavController(getNavController());
        interfaceC3048a.mo12271u(-2005232791);
        final C33747p navController = getNavController();
        HelpCenterExpediaActionHandler actionHandler = getActionHandler();
        interfaceC3048a.mo12271u(-1334959826);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(navController);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function0() { // from class: com.expedia.profile.helpfeedback.b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return HelpCenterExpediaFragment.View$lambda$4$lambda$1$lambda$0(navController);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        actionHandler.setBackCallback((Function0) objMo12199O);
        HelpCenterExpediaActionHandler actionHandler2 = getActionHandler();
        interfaceC3048a.mo12271u(-1334957063);
        boolean zMo12203Q2 = interfaceC3048a.mo12203Q(navController);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new Function1() { // from class: com.expedia.profile.helpfeedback.c
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HelpCenterExpediaFragment.View$lambda$4$lambda$3$lambda$2(navController, (Intent) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        actionHandler2.setOpenIntent((Function1) objMo12199O2);
        interfaceC3048a.mo12262r();
        getUiWrapper().Display(C76975c.m241308e(2016713474, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.profile.helpfeedback.HelpCenterExpediaFragment.View.2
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
                    C3049b.m12472S(2016713474, i15, -1, "com.expedia.profile.helpfeedback.HelpCenterExpediaFragment.View.<anonymous> (HelpCenterExpediaFragment.kt:34)");
                }
                C29068m.m86551b(null, null, null, null, false, null, null, null, HelpCenterExpediaFragment.this.getActionHandler(), HelpCenterExpediaFragment.this.getArgs().getUrl(), interfaceC3048a2, 0, SuggestionResultType.REGION);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }, interfaceC3048a, 54), interfaceC3048a, 6);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @NotNull
    public final HelpCenterExpediaActionHandler getActionHandler() {
        HelpCenterExpediaActionHandler helpCenterExpediaActionHandler = this.actionHandler;
        if (helpCenterExpediaActionHandler != null) {
            return helpCenterExpediaActionHandler;
        }
        Intrinsics.m123828w("actionHandler");
        return null;
    }

    @NotNull
    public final C33747p getNavController() {
        C33747p c33747p = this.navController;
        if (c33747p != null) {
            return c33747p;
        }
        Intrinsics.m123828w("navController");
        return null;
    }

    public final void setActionHandler(@NotNull HelpCenterExpediaActionHandler helpCenterExpediaActionHandler) {
        Intrinsics.checkNotNullParameter(helpCenterExpediaActionHandler, "<set-?>");
        this.actionHandler = helpCenterExpediaActionHandler;
    }

    public final void setNavController(@NotNull C33747p c33747p) {
        Intrinsics.checkNotNullParameter(c33747p, "<set-?>");
        this.navController = c33747p;
    }
}
