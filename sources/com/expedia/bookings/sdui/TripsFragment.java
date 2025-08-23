package com.expedia.bookings.sdui;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.navigation.TripsAction;
import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.sdui.triplist.AbstractTripsFragment;
import com.expedia.bookings.sdui.triplist.SDUIRequestNotificationPermissionViewModel;
import com.expedia.bookings.sdui.triplist.TripsFragmentViewModel;
import hb2.C31711f;
import hz2.C33416e;
import java.util.List;
import kotlin.C33736j;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import rz2.C66903q;
import sw3.AbstractC70099b;
import vj0.InterfaceC77835d;

/* compiled from: TripsFragment.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u001b\u0010\u0010\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0016\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u0019\u001a\u00020\u00178TX\u0094\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010\u001f\u001a\u00020\u001b8TX\u0094\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0013\u001a\u0004\b\u001d\u0010\u001eR!\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001b0 8TX\u0094\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u0013\u001a\u0004\b\"\u0010#¨\u0006%"}, m122960d2 = {"Lcom/expedia/bookings/sdui/TripsFragment;", "Lcom/expedia/bookings/sdui/triplist/AbstractTripsFragment;", "<init>", "()V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/expedia/bookings/sdui/TripsFragmentArgs;", "args$delegate", "Li7/j;", "getArgs", "()Lcom/expedia/bookings/sdui/TripsFragmentArgs;", "args", "Lcom/expedia/bookings/androidcommon/navigation/TripsAction$TripsViewAction;", "action$delegate", "Lkotlin/Lazy;", "getAction", "()Lcom/expedia/bookings/androidcommon/navigation/TripsAction$TripsViewAction;", "action", "", "isInAModalActivity$delegate", "isInAModalActivity", "()Z", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "tripsViewArgs$delegate", "getTripsViewArgs", "()Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "tripsViewArgs", "", "deepLinkStack$delegate", "getDeepLinkStack", "()Ljava/util/List;", "deepLinkStack", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TripsFragment extends AbstractTripsFragment {
    public static final int $stable = 8;

    /* renamed from: args$delegate, reason: from kotlin metadata */
    @NotNull
    private final C33736j args = new C33736j(Reflection.m123839c(TripsFragmentArgs.class), new Function0<Bundle>() { // from class: com.expedia.bookings.sdui.TripsFragment$special$$inlined$navArgs$1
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

    /* renamed from: action$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy action = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.sdui.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TripsFragment.action_delegate$lambda$0(this.f48987d);
        }
    });

    /* renamed from: isInAModalActivity$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isInAModalActivity = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.sdui.b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(TripsFragment.isInAModalActivity_delegate$lambda$1(this.f48988d));
        }
    });

    /* renamed from: tripsViewArgs$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy tripsViewArgs = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.sdui.c
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TripsFragment.tripsViewArgs_delegate$lambda$2(this.f49017d);
        }
    });

    /* renamed from: deepLinkStack$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy deepLinkStack = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.sdui.d
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TripsFragment.deepLinkStack_delegate$lambda$3(this.f49019d);
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final TripsAction.TripsViewAction action_delegate$lambda$0(TripsFragment tripsFragment) {
        AbstractC70099b.Companion companion = AbstractC70099b.INSTANCE;
        String actionJson = tripsFragment.getArgs().getActionJson();
        companion.getSerializersModule();
        return (TripsAction.TripsViewAction) companion.mo175548b(TripsAction.TripsViewAction.INSTANCE.serializer(), actionJson);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List deepLinkStack_delegate$lambda$3(TripsFragment tripsFragment) {
        return tripsFragment.getAction().getDeepLinkStackBuilderArgs();
    }

    private final TripsAction.TripsViewAction getAction() {
        return (TripsAction.TripsViewAction) this.action.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final TripsFragmentArgs getArgs() {
        return (TripsFragmentArgs) this.args.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isInAModalActivity_delegate$lambda$1(TripsFragment tripsFragment) {
        return tripsFragment.getArgs().isInModalActivity();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TripsViewArgs tripsViewArgs_delegate$lambda$2(TripsFragment tripsFragment) {
        return tripsFragment.getAction().getArgs();
    }

    @Override // com.expedia.bookings.sdui.triplist.AbstractTripsFragment
    @NotNull
    public List<TripsViewArgs> getDeepLinkStack() {
        return (List) this.deepLinkStack.getValue();
    }

    @Override // com.expedia.bookings.sdui.triplist.AbstractTripsFragment
    @NotNull
    public TripsViewArgs getTripsViewArgs() {
        return (TripsViewArgs) this.tripsViewArgs.getValue();
    }

    @Override // com.expedia.bookings.sdui.triplist.AbstractTripsFragment
    public boolean isInAModalActivity() {
        return ((Boolean) this.isInAModalActivity.getValue()).booleanValue();
    }

    @Override // com.expedia.bookings.sdui.triplist.AbstractTripsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        if (getTnLEvaluator().isVariant(TnLMVTValue.TRIPS_ANDROID_SAVE_FLIGHT_SEARCH, true)) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
            composeView.setContent(C76975c.m241306c(393679730, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.sdui.TripsFragment$onViewCreated$1$1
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
                        C3049b.m12472S(393679730, i14, -1, "com.expedia.bookings.sdui.TripsFragment.onViewCreated.<anonymous>.<anonymous> (TripsFragment.kt:44)");
                    }
                    final TripsFragment tripsFragment = this.this$0;
                    kotlin.Function0.m31514c(C76975c.m241308e(1895036125, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.sdui.TripsFragment$onViewCreated$1$1.1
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
                                C3049b.m12472S(1895036125, i15, -1, "com.expedia.bookings.sdui.TripsFragment.onViewCreated.<anonymous>.<anonymous>.<anonymous> (TripsFragment.kt:45)");
                            }
                            C33416e c33416e = C33416e.f126056a;
                            final TripsFragment tripsFragment2 = tripsFragment;
                            c33416e.m99020b(C76975c.m241308e(822058629, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.sdui.TripsFragment.onViewCreated.1.1.1.1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a3, Integer num) {
                                    invoke(interfaceC3048a3, num.intValue());
                                    return Unit.f159932a;
                                }

                                public final void invoke(InterfaceC3048a interfaceC3048a3, int i16) {
                                    if ((i16 & 3) == 2 && interfaceC3048a3.mo12229d()) {
                                        interfaceC3048a3.mo12256p();
                                        return;
                                    }
                                    if (C3049b.m12463J()) {
                                        C3049b.m12472S(822058629, i16, -1, "com.expedia.bookings.sdui.TripsFragment.onViewCreated.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TripsFragment.kt:46)");
                                    }
                                    TripsFragmentViewModel viewModel = tripsFragment2.getViewModel();
                                    InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048a3.mo12231e(C66903q.m209713L());
                                    Context contextRequireContext2 = tripsFragment2.requireContext();
                                    Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                                    viewModel.setRequestPermissionVM$trips_release(new SDUIRequestNotificationPermissionViewModel(interfaceC77835d, contextRequireContext2, null, 4, null));
                                    C31711f.m94151e(interfaceC3048a3, 0);
                                    if (C3049b.m12463J()) {
                                        C3049b.m12471R();
                                    }
                                }
                            }, interfaceC3048a2, 54), interfaceC3048a2, (C33416e.f126058c << 3) | 6);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }, interfaceC3048a, 54), interfaceC3048a, 6);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }));
            ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
            if (viewGroup != null) {
                viewGroup.addView(composeView);
            }
        }
    }
}
