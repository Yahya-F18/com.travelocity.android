package com.expedia.communications.activity;

import android.content.Intent;
import android.os.Bundle;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.C4092f1;
import androidx.view.C4095g1;
import androidx.view.C4098h1;
import com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity;
import com.expedia.bookings.notification.CommunicationCenterConversastionDetailKt;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.utils.navigation.DeepLinkActionHandler;
import com.expedia.communications.p109vm.FullTakeoverConversationDetailViewModel;
import com.expedia.communications.util.GenericUtilKt;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import ls1.C45138b;
import ms1.MarkConversationAsSeenPayload;
import org.jetbrains.annotations.NotNull;
import p163d.C21021e;
import p658v0.C76975c;
import p692w4.AbstractC78835a;
import ur1.CommunicationCenterAppContext;
import vj0.InterfaceC77835d;

/* compiled from: ConversationActivity.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fR(\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b\u0011\u0010\u0012\u0012\u0004\b\u0017\u0010\u0003\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001d\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\"\u0010\u001f\u001a\u00020\u001e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006&²\u0006\u0014\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0%8\nX\u008a\u0084\u0002"}, m122960d2 = {"Lcom/expedia/communications/activity/ConversationActivity;", "Lcom/expedia/bookings/androidcommon/ui/AbstractAppCompatActivity;", "<init>", "()V", "", "triggerFetch", "ErrorState", "(Landroidx/compose/runtime/a;I)V", "Lcom/expedia/communications/activity/ConversationGenericScreenUiState;", "uiState", "SuccessState", "(Lcom/expedia/communications/activity/ConversationGenericScreenUiState;Landroidx/compose/runtime/a;I)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroidx/lifecycle/g1$c;", "viewModelFactory", "Landroidx/lifecycle/g1$c;", "getViewModelFactory", "()Landroidx/lifecycle/g1$c;", "setViewModelFactory", "(Landroidx/lifecycle/g1$c;)V", "getViewModelFactory$annotations", "Lcom/expedia/communications/vm/FullTakeoverConversationDetailViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/expedia/communications/vm/FullTakeoverConversationDetailViewModel;", "viewModel", "Lcom/expedia/bookings/utils/navigation/DeepLinkActionHandler;", "deepLinkActionHandler", "Lcom/expedia/bookings/utils/navigation/DeepLinkActionHandler;", "getDeepLinkActionHandler", "()Lcom/expedia/bookings/utils/navigation/DeepLinkActionHandler;", "setDeepLinkActionHandler", "(Lcom/expedia/bookings/utils/navigation/DeepLinkActionHandler;)V", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class ConversationActivity extends AbstractAppCompatActivity {
    public static final int $stable = 8;
    public DeepLinkActionHandler deepLinkActionHandler;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;
    public C4095g1.c viewModelFactory;

    public ConversationActivity() {
        final Function0 function0 = null;
        this.viewModel = new C4092f1(Reflection.m123839c(FullTakeoverConversationDetailViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.communications.activity.ConversationActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4098h1 invoke() {
                return this.getViewModelStore();
            }
        }, new Function0() { // from class: com.expedia.communications.activity.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f51424d.getViewModelFactory();
            }
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.communications.activity.ConversationActivity$special$$inlined$viewModels$default$3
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

    /* JADX INFO: Access modifiers changed from: private */
    public final void ErrorState(InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1272337312);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(this) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1272337312, i15, -1, "com.expedia.communications.activity.ConversationActivity.ErrorState (ConversationActivity.kt:79)");
            }
            CommunicationCenterAppContext appContext = getViewModel().getAppContext();
            interfaceC3048aMo12172C.mo12271u(-986218101);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(this);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.communications.activity.e
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ConversationActivity.ErrorState$lambda$3$lambda$2(this.f51421d);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function0 function0 = (Function0) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-986214274);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(this);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new ConversationActivity$ErrorState$2$1(this);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            CommunicationCenterConversastionDetailKt.CommunicationCenterConversationErrorScreen(null, appContext, function0, (Function0) ((KFunction) objMo12199O2), true, interfaceC3048aMo12172C, (CommunicationCenterAppContext.f309379c << 3) | 24576, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.communications.activity.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ConversationActivity.ErrorState$lambda$5(this.f51422d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ErrorState$lambda$3$lambda$2(ConversationActivity conversationActivity) {
        conversationActivity.getViewModel().trackCloseConversation();
        conversationActivity.finish();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ErrorState$lambda$5(ConversationActivity conversationActivity, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        conversationActivity.ErrorState(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void SuccessState(final com.expedia.communications.activity.ConversationGenericScreenUiState r17, androidx.compose.runtime.InterfaceC3048a r18, final int r19) {
        /*
            Method dump skipped, instructions count: 304
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.communications.activity.ConversationActivity.SuccessState(com.expedia.communications.activity.ConversationGenericScreenUiState, androidx.compose.runtime.a, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SuccessState$lambda$10$lambda$9(ConversationActivity conversationActivity, final InterfaceC77835d interfaceC77835d) {
        conversationActivity.getViewModel().markAsSeen(new Function1() { // from class: com.expedia.communications.activity.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConversationActivity.SuccessState$lambda$10$lambda$9$lambda$8(interfaceC77835d, (String) obj);
            }
        });
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SuccessState$lambda$10$lambda$9$lambda$8(InterfaceC77835d interfaceC77835d, String cardId) {
        Intrinsics.checkNotNullParameter(cardId, "cardId");
        interfaceC77835d.publish(new C45138b(new MarkConversationAsSeenPayload(cardId)));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SuccessState$lambda$11(ConversationActivity conversationActivity, ConversationGenericScreenUiState conversationGenericScreenUiState, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        conversationActivity.SuccessState(conversationGenericScreenUiState, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SuccessState$lambda$7$lambda$6(ConversationActivity conversationActivity) {
        conversationActivity.getViewModel().trackCloseConversation();
        conversationActivity.finish();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FullTakeoverConversationDetailViewModel getViewModel() {
        return (FullTakeoverConversationDetailViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void triggerFetch() {
        Intent intent = getIntent();
        String stringExtra = intent.getStringExtra(ConversationActivityKt.CONVERSATION_ID_ARG);
        if (stringExtra != null && stringExtra.length() != 0) {
            getViewModel().fetchConversation(stringExtra);
            return;
        }
        FullTakeoverConversationDetailViewModel viewModel = getViewModel();
        String stringExtra2 = intent.getStringExtra(ConversationActivityKt.ITINERARY_ID_ARG);
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        viewModel.fetchConversation(stringExtra2, intent.getStringExtra(ConversationActivityKt.ORDER_NUMBER_ARG), intent.getStringExtra(ConversationActivityKt.ORDER_LINE_ID_ARG));
    }

    @NotNull
    public final DeepLinkActionHandler getDeepLinkActionHandler() {
        DeepLinkActionHandler deepLinkActionHandler = this.deepLinkActionHandler;
        if (deepLinkActionHandler != null) {
            return deepLinkActionHandler;
        }
        Intrinsics.m123828w("deepLinkActionHandler");
        return null;
    }

    @NotNull
    public final C4095g1.c getViewModelFactory() {
        C4095g1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.m123828w("viewModelFactory");
        return null;
    }

    @Override // com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        triggerFetch();
        C21021e.m61612b(this, null, C76975c.m241306c(-733074133, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.communications.activity.ConversationActivity.onCreate.1
            /* JADX INFO: Access modifiers changed from: private */
            public static final EGResult<ConversationGenericScreenUiState> invoke$lambda$0(InterfaceC53426d3<? extends EGResult<ConversationGenericScreenUiState>> interfaceC53426d3) {
                return interfaceC53426d3.getValue();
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
                    C3049b.m12472S(-733074133, i14, -1, "com.expedia.communications.activity.ConversationActivity.onCreate.<anonymous> (ConversationActivity.kt:46)");
                }
                final InterfaceC53426d3 interfaceC53426d3M167615b = C53493s2.m167615b(ConversationActivity.this.getViewModel().getUiState(), null, interfaceC3048a, 0, 1);
                final ConversationActivity conversationActivity = ConversationActivity.this;
                kotlin.Function0.m31516e(C76975c.m241308e(-70541103, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.communications.activity.ConversationActivity.onCreate.1.1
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
                            C3049b.m12472S(-70541103, i15, -1, "com.expedia.communications.activity.ConversationActivity.onCreate.<anonymous>.<anonymous> (ConversationActivity.kt:48)");
                        }
                        EGResult eGResultInvoke$lambda$0 = C140961.invoke$lambda$0(interfaceC53426d3M167615b);
                        if (eGResultInvoke$lambda$0 instanceof EGResult.Error) {
                            interfaceC3048a2.mo12271u(553956972);
                            conversationActivity.ErrorState(interfaceC3048a2, 0);
                            interfaceC3048a2.mo12262r();
                        } else if (eGResultInvoke$lambda$0 instanceof EGResult.Loading) {
                            interfaceC3048a2.mo12271u(553958773);
                            GenericUtilKt.GenericLoadingState(interfaceC3048a2, 0);
                            interfaceC3048a2.mo12262r();
                        } else {
                            if (!(eGResultInvoke$lambda$0 instanceof EGResult.Success)) {
                                interfaceC3048a2.mo12271u(553955543);
                                interfaceC3048a2.mo12262r();
                                throw new NoWhenBranchMatchedException();
                            }
                            interfaceC3048a2.mo12271u(-7075888);
                            if (C140961.invoke$lambda$0(interfaceC53426d3M167615b).getData() != null) {
                                interfaceC3048a2.mo12271u(-7028892);
                                ConversationActivity conversationActivity2 = conversationActivity;
                                Object data = C140961.invoke$lambda$0(interfaceC53426d3M167615b).getData();
                                Intrinsics.m123812g(data);
                                conversationActivity2.SuccessState((ConversationGenericScreenUiState) data, interfaceC3048a2, 0);
                                interfaceC3048a2.mo12262r();
                            } else {
                                interfaceC3048a2.mo12271u(-6930498);
                                conversationActivity.ErrorState(interfaceC3048a2, 0);
                                interfaceC3048a2.mo12262r();
                            }
                            interfaceC3048a2.mo12262r();
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }, interfaceC3048a, 54), interfaceC3048a, 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 1, null);
    }

    public final void setDeepLinkActionHandler(@NotNull DeepLinkActionHandler deepLinkActionHandler) {
        Intrinsics.checkNotNullParameter(deepLinkActionHandler, "<set-?>");
        this.deepLinkActionHandler = deepLinkActionHandler;
    }

    public final void setViewModelFactory(@NotNull C4095g1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }

    public static /* synthetic */ void getViewModelFactory$annotations() {
    }
}
