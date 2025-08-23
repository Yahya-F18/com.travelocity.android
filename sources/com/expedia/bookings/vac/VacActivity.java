package com.expedia.bookings.vac;

import android.os.Bundle;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.C4092f1;
import androidx.view.C4095g1;
import androidx.view.C4098h1;
import androidx.view.InterfaceC4106k0;
import aw3.InterfaceC5597e0;
import com.expedia.bookings.androidcommon.extensions.BoolExtensionsKt;
import com.expedia.bookings.androidcommon.navigation.TripsAction;
import com.expedia.bookings.androidcommon.trips.TripsNavUtils;
import com.expedia.bookings.androidcommon.utils.Event;
import com.expedia.bookings.deeplink.ChatGPTDeepLink;
import com.expedia.bookings.storefront.trips.NavigateToTripsScreenHandler;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.theme.AppThemeKt;
import com.expedia.bookings.vac.VacActivity;
import hz2.C33416e;
import java.io.Serializable;
import kotlin.C53493s2;
import kotlin.InterfaceC53426d3;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p163d.C21021e;
import p658v0.C76975c;
import p692w4.AbstractC78835a;

/* compiled from: VacActivity.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0015J\u0012\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0019H\u0002J\b\u0010\u001d\u001a\u00020\u0017H\u0002J\b\u0010\u001e\u001a\u00020\u0017H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/bookings/vac/VacActivity;", "Lcom/expedia/bookings/androidcommon/ui/AbstractAppCompatActivity;", "<init>", "()V", "viewModel", "Lcom/expedia/bookings/vac/VacActivityViewModel;", "getViewModel", "()Lcom/expedia/bookings/vac/VacActivityViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "tripsActionHandler", "Lcom/expedia/bookings/storefront/trips/NavigateToTripsScreenHandler;", "getTripsActionHandler", "()Lcom/expedia/bookings/storefront/trips/NavigateToTripsScreenHandler;", "setTripsActionHandler", "(Lcom/expedia/bookings/storefront/trips/NavigateToTripsScreenHandler;)V", "tripsNavUtils", "Lcom/expedia/bookings/androidcommon/trips/TripsNavUtils;", "getTripsNavUtils", "()Lcom/expedia/bookings/androidcommon/trips/TripsNavUtils;", "setTripsNavUtils", "(Lcom/expedia/bookings/androidcommon/trips/TripsNavUtils;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "getChatGptDeepLink", "Lcom/expedia/bookings/deeplink/ChatGPTDeepLink;", "extra", "observeNavigateToTripsOverViewEvent", "observeDismissVacActivityEvent", "vac_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class VacActivity extends Hilt_VacActivity {
    public static final int $stable = 8;
    public NavigateToTripsScreenHandler tripsActionHandler;
    public TripsNavUtils tripsNavUtils;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;

    public VacActivity() {
        final Function0 function0 = null;
        this.viewModel = new C4092f1(Reflection.m123839c(VacActivityViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.bookings.vac.VacActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4098h1 invoke() {
                return this.getViewModelStore();
            }
        }, new Function0<C4095g1.c>() { // from class: com.expedia.bookings.vac.VacActivity$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4095g1.c invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.bookings.vac.VacActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC78835a invoke() {
                AbstractC78835a abstractC78835a;
                Function0 function02 = function0;
                return (function02 == null || (abstractC78835a = (AbstractC78835a) function02.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : abstractC78835a;
            }
        });
    }

    private final ChatGPTDeepLink getChatGptDeepLink(Bundle extra) {
        Serializable serializable;
        Serializable serializable2 = extra != null ? extra.getSerializable(Constants.ARG_CHAT_DEEPLINK) : null;
        ChatGPTDeepLink chatGPTDeepLink = serializable2 instanceof ChatGPTDeepLink ? (ChatGPTDeepLink) serializable2 : null;
        if (chatGPTDeepLink == null) {
            chatGPTDeepLink = new ChatGPTDeepLink(null, null, null, null, false, null, 63, null);
        }
        Serializable serializable3 = extra != null ? extra.getSerializable(Constants.INITIAL_PROMPT_FOR_CHAT) : null;
        String str = serializable3 instanceof String ? (String) serializable3 : null;
        if (extra != null && (serializable = extra.getSerializable(Constants.ARG_PAGE_NAME)) != null) {
            chatGPTDeepLink.setPageName(serializable instanceof String ? (String) serializable : null);
        }
        if (str != null) {
            chatGPTDeepLink.setInitialPrompt(str);
        }
        Serializable serializable4 = extra != null ? extra.getSerializable(Constants.ARG_AI_AGENT_TYPE) : null;
        chatGPTDeepLink.setAiAgentType(serializable4 instanceof String ? (String) serializable4 : null);
        return chatGPTDeepLink;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final VacActivityViewModel getViewModel() {
        return (VacActivityViewModel) this.viewModel.getValue();
    }

    private final void observeDismissVacActivityEvent() {
        getViewModel().getDismissVacActivity().m18669j(this, new VacActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.expedia.bookings.vac.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VacActivity.observeDismissVacActivityEvent$lambda$3(this.f49511d, (Boolean) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeDismissVacActivityEvent$lambda$3(VacActivity vacActivity, Boolean bool) {
        if (bool.booleanValue()) {
            vacActivity.finish();
        }
        return Unit.f159932a;
    }

    private final void observeNavigateToTripsOverViewEvent() {
        getViewModel().getSingletonNavigateToTrips().m18669j(this, new InterfaceC4106k0() { // from class: com.expedia.bookings.vac.VacActivity$observeNavigateToTripsOverViewEvent$$inlined$observeEvent$1
            @Override // androidx.view.InterfaceC4106k0
            public final void onChanged(Event<? extends T> event) {
                Intrinsics.checkNotNullParameter(event, "event");
                T contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    this.this$0.getTripsNavUtils().launchTripsInModalScreen(this.this$0, (TripsAction) contentIfNotHandled);
                }
            }
        });
    }

    @NotNull
    public final NavigateToTripsScreenHandler getTripsActionHandler() {
        NavigateToTripsScreenHandler navigateToTripsScreenHandler = this.tripsActionHandler;
        if (navigateToTripsScreenHandler != null) {
            return navigateToTripsScreenHandler;
        }
        Intrinsics.m123828w("tripsActionHandler");
        return null;
    }

    @NotNull
    public final TripsNavUtils getTripsNavUtils() {
        TripsNavUtils tripsNavUtils = this.tripsNavUtils;
        if (tripsNavUtils != null) {
            return tripsNavUtils;
        }
        Intrinsics.m123828w("tripsNavUtils");
        return null;
    }

    @Override // com.expedia.bookings.vac.Hilt_VacActivity, com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle extras = getIntent().getExtras();
        final boolean zOrFalse = BoolExtensionsKt.orFalse(extras != null ? Boolean.valueOf(extras.getBoolean(Constants.LAUNCHED_OUT_NAVGRAPH)) : null);
        getViewModel().setUiState(getChatGptDeepLink(extras));
        observeNavigateToTripsOverViewEvent();
        observeDismissVacActivityEvent();
        C21021e.m61612b(this, null, C76975c.m241306c(1114660675, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.vac.VacActivity.onCreate.1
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
                    C3049b.m12472S(1114660675, i14, -1, "com.expedia.bookings.vac.VacActivity.onCreate.<anonymous> (VacActivity.kt:45)");
                }
                C33416e c33416e = C33416e.f126056a;
                final VacActivity vacActivity = VacActivity.this;
                final boolean z14 = zOrFalse;
                c33416e.m99020b(C76975c.m241308e(49562267, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.vac.VacActivity.onCreate.1.1

                    /* compiled from: VacActivity.kt */
                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    @SourceDebugExtension
                    /* renamed from: com.expedia.bookings.vac.VacActivity$onCreate$1$1$1, reason: invalid class name and collision with other inner class name */
                    public static final class C894291 implements Function2<InterfaceC3048a, Integer, Unit> {
                        final /* synthetic */ boolean $launchedOutNavGraph;
                        final /* synthetic */ VacActivity this$0;

                        public C894291(VacActivity vacActivity, boolean z14) {
                            this.this$0 = vacActivity;
                            this.$launchedOutNavGraph = z14;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$1$lambda$0(VacActivity vacActivity, boolean z14, String str, boolean z15) {
                            vacActivity.getViewModel().deepLinkToTripsIfTripCreated(vacActivity.getTripsActionHandler(), vacActivity, str, z15, z14);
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
                                C3049b.m12472S(-1592942576, i14, -1, "com.expedia.bookings.vac.VacActivity.onCreate.<anonymous>.<anonymous>.<anonymous> (VacActivity.kt:47)");
                            }
                            InterfaceC5597e0<VacUiState> uiState = this.this$0.getViewModel().getUiState();
                            interfaceC3048a.mo12271u(727227698);
                            InterfaceC53426d3 interfaceC53426d3M167615b = uiState == null ? null : C53493s2.m167615b(uiState, null, interfaceC3048a, 0, 1);
                            interfaceC3048a.mo12262r();
                            VacUiState vacUiState = interfaceC53426d3M167615b != null ? (VacUiState) interfaceC53426d3M167615b.getValue() : null;
                            interfaceC3048a.mo12271u(727232321);
                            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0) | interfaceC3048a.mo12274v(this.$launchedOutNavGraph);
                            final VacActivity vacActivity = this.this$0;
                            final boolean z14 = this.$launchedOutNavGraph;
                            Object objMo12199O = interfaceC3048a.mo12199O();
                            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                objMo12199O = new Function2() { // from class: com.expedia.bookings.vac.j
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return VacActivity.C129541.AnonymousClass1.C894291.invoke$lambda$1$lambda$0(vacActivity, z14, (String) obj, ((Boolean) obj2).booleanValue());
                                    }
                                };
                                interfaceC3048a.mo12187I(objMo12199O);
                            }
                            interfaceC3048a.mo12262r();
                            VacScreenKt.VacScreen(vacUiState, (Function2) objMo12199O, interfaceC3048a, 0);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }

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
                            C3049b.m12472S(49562267, i15, -1, "com.expedia.bookings.vac.VacActivity.onCreate.<anonymous>.<anonymous> (VacActivity.kt:46)");
                        }
                        AppThemeKt.AppTheme(C76975c.m241308e(-1592942576, true, new C894291(vacActivity, z14), interfaceC3048a2, 54), interfaceC3048a2, 6);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }, interfaceC3048a, 54), interfaceC3048a, (C33416e.f126058c << 3) | 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 1, null);
    }

    public final void setTripsActionHandler(@NotNull NavigateToTripsScreenHandler navigateToTripsScreenHandler) {
        Intrinsics.checkNotNullParameter(navigateToTripsScreenHandler, "<set-?>");
        this.tripsActionHandler = navigateToTripsScreenHandler;
    }

    public final void setTripsNavUtils(@NotNull TripsNavUtils tripsNavUtils) {
        Intrinsics.checkNotNullParameter(tripsNavUtils, "<set-?>");
        this.tripsNavUtils = tripsNavUtils;
    }
}
