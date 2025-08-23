package com.expedia.bookings.launch.chatbot;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.C4030r0;
import androidx.fragment.app.Fragment;
import androidx.view.C4098h1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import com.expedia.bookings.androidcommon.chatbot.AbstractChatBotUrlDialogFragment;
import kotlin.C33736j;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p692w4.AbstractC78835a;

/* compiled from: ChatBotUrlDialogFragment.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u001b\u0010\u0010\u001a\u00020\u000b8TX\u0094\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0016\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/launch/chatbot/ChatBotUrlDialogFragment;", "Lcom/expedia/bookings/androidcommon/chatbot/AbstractChatBotUrlDialogFragment;", "<init>", "()V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/expedia/bookings/launch/chatbot/ChatBotUrlDialogFragmentViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/expedia/bookings/launch/chatbot/ChatBotUrlDialogFragmentViewModel;", "viewModel", "Lcom/expedia/bookings/launch/chatbot/ChatBotUrlDialogFragmentArgs;", "args$delegate", "Li7/j;", "getArgs", "()Lcom/expedia/bookings/launch/chatbot/ChatBotUrlDialogFragmentArgs;", "args", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class ChatBotUrlDialogFragment extends AbstractChatBotUrlDialogFragment {
    public static final int $stable = 8;

    /* renamed from: args$delegate, reason: from kotlin metadata */
    @NotNull
    private final C33736j args;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;

    public ChatBotUrlDialogFragment() {
        Function0 function0 = new Function0() { // from class: com.expedia.bookings.launch.chatbot.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f48596d.getViewModelFactory();
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.expedia.bookings.launch.chatbot.ChatBotUrlDialogFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Fragment invoke() {
                return this;
            }
        };
        final Lazy lazyM122955a = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159891f, new Function0<InterfaceC4101i1>() { // from class: com.expedia.bookings.launch.chatbot.ChatBotUrlDialogFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final InterfaceC4101i1 invoke() {
                return (InterfaceC4101i1) function02.invoke();
            }
        });
        final Function0 function03 = null;
        this.viewModel = C4030r0.m18440b(this, Reflection.m123839c(ChatBotUrlDialogFragmentViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.bookings.launch.chatbot.ChatBotUrlDialogFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4098h1 invoke() {
                return C4030r0.m18441c(lazyM122955a).getViewModelStore();
            }
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.bookings.launch.chatbot.ChatBotUrlDialogFragment$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC78835a invoke() {
                AbstractC78835a abstractC78835a;
                Function0 function04 = function03;
                if (function04 != null && (abstractC78835a = (AbstractC78835a) function04.invoke()) != null) {
                    return abstractC78835a;
                }
                InterfaceC4101i1 interfaceC4101i1M18441c = C4030r0.m18441c(lazyM122955a);
                InterfaceC4121o interfaceC4121o = interfaceC4101i1M18441c instanceof InterfaceC4121o ? (InterfaceC4121o) interfaceC4101i1M18441c : null;
                return interfaceC4121o != null ? interfaceC4121o.getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b;
            }
        }, function0);
        this.args = new C33736j(Reflection.m123839c(ChatBotUrlDialogFragmentArgs.class), new Function0<Bundle>() { // from class: com.expedia.bookings.launch.chatbot.ChatBotUrlDialogFragment$special$$inlined$navArgs$1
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
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final ChatBotUrlDialogFragmentArgs getArgs() {
        return (ChatBotUrlDialogFragmentArgs) this.args.getValue();
    }

    @Override // com.expedia.bookings.androidcommon.chatbot.AbstractChatBotUrlDialogFragment, com.expedia.bookings.androidcommon.dialog.EGDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        getViewModel().loadChatBotUrl(getArgs().getPageName(), getArgs().getTrackingPageName(), getArgs().getPageLocation(), getArgs().getFromFabClick());
    }

    @Override // com.expedia.bookings.androidcommon.chatbot.AbstractChatBotUrlDialogFragment
    @NotNull
    public ChatBotUrlDialogFragmentViewModel getViewModel() {
        return (ChatBotUrlDialogFragmentViewModel) this.viewModel.getValue();
    }
}
