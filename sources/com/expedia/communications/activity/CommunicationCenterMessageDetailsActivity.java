package com.expedia.communications.activity;

import a03.C0083j;
import android.content.Intent;
import android.os.Bundle;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.material.C2749h3;
import androidx.compose.material.C2821u2;
import androidx.compose.material.C2831w2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.fragment.app.FragmentActivity;
import androidx.view.C1525t;
import androidx.view.C4092f1;
import androidx.view.C4095g1;
import androidx.view.C4098h1;
import androidx.view.C4151y;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import com.expedia.communications.p109vm.CommCenterConversationDetailsViewModel;
import com.expedia.communications.p109vm.ConversationDetailsActions;
import du3.C23268a;
import hz2.C33416e;
import js1.C37946p;
import kotlin.C53482q;
import kotlin.C53493s2;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.C83800n4;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import ls1.C45139c;
import ls1.C45142f;
import ns1.C55990j;
import org.jetbrains.annotations.NotNull;
import p163d.C21021e;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import p692w4.AbstractC78835a;
import rz2.C66892f0;
import rz2.C66903q;
import tz2.InterfaceC74591w;
import ur1.C76257d;
import vj0.InterfaceC77835d;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: CommunicationCenterMessageDetailsActivity.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 62\u00020\u0001:\u00016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012R(\u0010\u0014\u001a\u00020\u00138\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b\u0014\u0010\u0015\u0012\u0004\b\u001a\u0010\u0003\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\u001c\u001a\u00020\u001b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001b\u0010'\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0016\u0010)\u001a\u00020(8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010*R\"\u0010,\u001a\u00020+8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u0014\u00105\u001a\u0002028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b3\u00104¨\u00068²\u0006\f\u00107\u001a\u00020\u00078\nX\u008a\u0084\u0002"}, m122960d2 = {"Lcom/expedia/communications/activity/CommunicationCenterMessageDetailsActivity;", "Lcom/expedia/bookings/androidcommon/ui/AbstractAppCompatActivity;", "<init>", "()V", "", "observeConversationDetailScreenEvents", "forceRefreshConversationDetailsScreen", "", CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, "ConversationScreen", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Intent;", CancelUrlParams.intent, "onNewIntent", "(Landroid/content/Intent;)V", "Landroidx/lifecycle/g1$c;", "viewModelFactory", "Landroidx/lifecycle/g1$c;", "getViewModelFactory", "()Landroidx/lifecycle/g1$c;", "setViewModelFactory", "(Landroidx/lifecycle/g1$c;)V", "getViewModelFactory$annotations", "Lns1/j;", "attachmentViewModelFactory", "Lns1/j;", "getAttachmentViewModelFactory", "()Lns1/j;", "setAttachmentViewModelFactory", "(Lns1/j;)V", "Lcom/expedia/communications/vm/CommCenterConversationDetailsViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/expedia/communications/vm/CommCenterConversationDetailsViewModel;", "viewModel", "Lvj0/d;", "signalProvider", "Lvj0/d;", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "userState", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "getUserState", "()Lcom/expedia/bookings/platformfeatures/user/UserState;", "setUserState", "(Lcom/expedia/bookings/platformfeatures/user/UserState;)V", "Landroidx/fragment/app/FragmentActivity;", "getActivity", "()Landroidx/fragment/app/FragmentActivity;", "activity", "Companion", "conversationIdState", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class CommunicationCenterMessageDetailsActivity extends AbstractAppCompatActivity {

    @NotNull
    public static final String EXTRA_CONVERSATION_ID = "extra_conversation_id";
    public C55990j attachmentViewModelFactory;
    private InterfaceC77835d signalProvider;
    public UserState userState;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;
    public C4095g1.c viewModelFactory;
    public static final int $stable = 8;

    /* compiled from: CommunicationCenterMessageDetailsActivity.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.communications.activity.CommunicationCenterMessageDetailsActivity$observeConversationDetailScreenEvents$1", m123675f = "CommunicationCenterMessageDetailsActivity.kt", m123676l = {77}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.communications.activity.CommunicationCenterMessageDetailsActivity$observeConversationDetailScreenEvents$1 */
    public static final class C140941 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C140941(Continuation<? super C140941> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CommunicationCenterMessageDetailsActivity.this.new C140941(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0<ConversationDetailsActions> conversationDetailsState = CommunicationCenterMessageDetailsActivity.this.getViewModel().getConversationDetailsState();
                final CommunicationCenterMessageDetailsActivity communicationCenterMessageDetailsActivity = CommunicationCenterMessageDetailsActivity.this;
                InterfaceC5606j<? super ConversationDetailsActions> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.communications.activity.CommunicationCenterMessageDetailsActivity.observeConversationDetailScreenEvents.1.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((ConversationDetailsActions) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(ConversationDetailsActions conversationDetailsActions, Continuation<? super Unit> continuation) {
                        if (!(conversationDetailsActions instanceof ConversationDetailsActions.RefreshScreenOnLoginChange)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        communicationCenterMessageDetailsActivity.forceRefreshConversationDetailsScreen();
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (conversationDetailsState.collect(interfaceC5606j, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C140941) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public CommunicationCenterMessageDetailsActivity() {
        final FragmentActivity activity = getActivity();
        final Function0 function0 = null;
        this.viewModel = new C4092f1(Reflection.m123839c(CommCenterConversationDetailsViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.communications.activity.CommunicationCenterMessageDetailsActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4098h1 invoke() {
                return activity.getViewModelStore();
            }
        }, new Function0() { // from class: com.expedia.communications.activity.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f51419d.getViewModelFactory();
            }
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.communications.activity.CommunicationCenterMessageDetailsActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC78835a invoke() {
                AbstractC78835a abstractC78835a;
                Function0 function02 = function0;
                return (function02 == null || (abstractC78835a = (AbstractC78835a) function02.invoke()) == null) ? activity.getDefaultViewModelCreationExtras() : abstractC78835a;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ConversationScreen(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(284348847);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(this) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(284348847, i15, -1, "com.expedia.communications.activity.CommunicationCenterMessageDetailsActivity.ConversationScreen (CommunicationCenterMessageDetailsActivity.kt:102)");
            }
            kotlin.Function0.m31514c(C76975c.m241308e(1434578970, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.communications.activity.CommunicationCenterMessageDetailsActivity.ConversationScreen.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a2, int i16) {
                    if ((i16 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(1434578970, i16, -1, "com.expedia.communications.activity.CommunicationCenterMessageDetailsActivity.ConversationScreen.<anonymous> (CommunicationCenterMessageDetailsActivity.kt:104)");
                    }
                    C33416e c33416e = C33416e.f126056a;
                    final CommunicationCenterMessageDetailsActivity communicationCenterMessageDetailsActivity = CommunicationCenterMessageDetailsActivity.this;
                    final String str2 = str;
                    c33416e.m99020b(C76975c.m241308e(-711020094, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.communications.activity.CommunicationCenterMessageDetailsActivity.ConversationScreen.1.1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a3, Integer num) {
                            invoke(interfaceC3048a3, num.intValue());
                            return Unit.f159932a;
                        }

                        public final void invoke(InterfaceC3048a interfaceC3048a3, int i17) {
                            if ((i17 & 3) == 2 && interfaceC3048a3.mo12229d()) {
                                interfaceC3048a3.mo12256p();
                                return;
                            }
                            if (C3049b.m12463J()) {
                                C3049b.m12472S(-711020094, i17, -1, "com.expedia.communications.activity.CommunicationCenterMessageDetailsActivity.ConversationScreen.<anonymous>.<anonymous> (CommunicationCenterMessageDetailsActivity.kt:105)");
                            }
                            C53504v1<InterfaceC74591w> c53504v1M167645d = C66903q.m209722U().m167645d(communicationCenterMessageDetailsActivity.getViewModel().getLocalTracking());
                            final CommunicationCenterMessageDetailsActivity communicationCenterMessageDetailsActivity2 = communicationCenterMessageDetailsActivity;
                            final String str3 = str2;
                            C53482q.m167585a(c53504v1M167645d, C76975c.m241308e(-385145598, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.communications.activity.CommunicationCenterMessageDetailsActivity.ConversationScreen.1.1.1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a4, Integer num) {
                                    invoke(interfaceC3048a4, num.intValue());
                                    return Unit.f159932a;
                                }

                                public final void invoke(InterfaceC3048a interfaceC3048a4, int i18) {
                                    if ((i18 & 3) == 2 && interfaceC3048a4.mo12229d()) {
                                        interfaceC3048a4.mo12256p();
                                        return;
                                    }
                                    if (C3049b.m12463J()) {
                                        C3049b.m12472S(-385145598, i18, -1, "com.expedia.communications.activity.CommunicationCenterMessageDetailsActivity.ConversationScreen.<anonymous>.<anonymous>.<anonymous> (CommunicationCenterMessageDetailsActivity.kt:106)");
                                    }
                                    communicationCenterMessageDetailsActivity2.signalProvider = (InterfaceC77835d) interfaceC3048a4.mo12231e(C66903q.m209713L());
                                    final C2831w2 c2831w2M11213g = C2821u2.m11213g(null, null, interfaceC3048a4, 0, 3);
                                    final CommunicationCenterMessageDetailsActivity communicationCenterMessageDetailsActivity3 = communicationCenterMessageDetailsActivity2;
                                    final String str4 = str3;
                                    InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(-717341475, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.communications.activity.CommunicationCenterMessageDetailsActivity.ConversationScreen.1.1.1.1
                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a5, Integer num) {
                                            invoke(interfaceC3048a5, num.intValue());
                                            return Unit.f159932a;
                                        }

                                        public final void invoke(InterfaceC3048a interfaceC3048a5, int i19) {
                                            if ((i19 & 3) == 2 && interfaceC3048a5.mo12229d()) {
                                                interfaceC3048a5.mo12256p();
                                                return;
                                            }
                                            if (C3049b.m12463J()) {
                                                C3049b.m12472S(-717341475, i19, -1, "com.expedia.communications.activity.CommunicationCenterMessageDetailsActivity.ConversationScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CommunicationCenterMessageDetailsActivity.kt:111)");
                                            }
                                            C1525t onBackPressedDispatcher = communicationCenterMessageDetailsActivity3.getActivity().getOnBackPressedDispatcher();
                                            interfaceC3048a5.mo12271u(-581339704);
                                            boolean zMo12203Q = interfaceC3048a5.mo12203Q(onBackPressedDispatcher);
                                            Object objMo12199O = interfaceC3048a5.mo12199O();
                                            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                                objMo12199O = new C14093xa733178c(onBackPressedDispatcher);
                                                interfaceC3048a5.mo12187I(objMo12199O);
                                            }
                                            interfaceC3048a5.mo12262r();
                                            C83800n4.m263839b(null, str4, null, null, null, false, null, null, null, communicationCenterMessageDetailsActivity3.getViewModel().getCommCenterClickProvider(), (Function0) ((KFunction) objMo12199O), interfaceC3048a5, C76257d.f309377b << 27, 0, 509);
                                            if (C3049b.m12463J()) {
                                                C3049b.m12471R();
                                            }
                                        }
                                    }, interfaceC3048a4, 54);
                                    Function3<C2749h3, InterfaceC3048a, Integer, Unit> function3M279965getLambda1$communications_release = ComposableSingletons$CommunicationCenterMessageDetailsActivityKt.INSTANCE.m279965getLambda1$communications_release();
                                    final String str5 = str3;
                                    final CommunicationCenterMessageDetailsActivity communicationCenterMessageDetailsActivity4 = communicationCenterMessageDetailsActivity2;
                                    C2821u2.m11207a(null, c2831w2M11213g, interfaceC76973aM241308e, null, function3M279965getLambda1$communications_release, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, C76975c.m241308e(372290564, true, new Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.communications.activity.CommunicationCenterMessageDetailsActivity.ConversationScreen.1.1.1.2
                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a5, Integer num) {
                                            invoke(interfaceC2006f1, interfaceC3048a5, num.intValue());
                                            return Unit.f159932a;
                                        }

                                        public final void invoke(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a5, int i19) {
                                            Intrinsics.checkNotNullParameter(it, "it");
                                            if ((i19 & 17) == 16 && interfaceC3048a5.mo12229d()) {
                                                interfaceC3048a5.mo12256p();
                                                return;
                                            }
                                            if (C3049b.m12463J()) {
                                                C3049b.m12472S(372290564, i19, -1, "com.expedia.communications.activity.CommunicationCenterMessageDetailsActivity.ConversationScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CommunicationCenterMessageDetailsActivity.kt:127)");
                                            }
                                            C37946p.m113746b(null, str5, null, null, null, false, null, null, null, C66892f0.m209696u(interfaceC3048a5, 0), communicationCenterMessageDetailsActivity4.getAttachmentViewModelFactory(), c2831w2M11213g.getSnackbarHostState(), communicationCenterMessageDetailsActivity4.getViewModel().getCommCenterClickProvider(), interfaceC3048a5, C0083j.f360e << 27, C55990j.f222241d | (C76257d.f309377b << 6), 509);
                                            if (C3049b.m12463J()) {
                                                C3049b.m12471R();
                                            }
                                        }
                                    }, interfaceC3048a4, 54), interfaceC3048a4, 24960, 12582912, 131049);
                                    if (C3049b.m12463J()) {
                                        C3049b.m12471R();
                                    }
                                }
                            }, interfaceC3048a3, 54), interfaceC3048a3, C53504v1.f214261i | 48);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }, interfaceC3048a2, 54), interfaceC3048a2, (C33416e.f126058c << 3) | 6);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.communications.activity.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CommunicationCenterMessageDetailsActivity.ConversationScreen$lambda$4(this.f51416d, str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConversationScreen$lambda$4(CommunicationCenterMessageDetailsActivity communicationCenterMessageDetailsActivity, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        communicationCenterMessageDetailsActivity.ConversationScreen(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void forceRefreshConversationDetailsScreen() {
        InterfaceC77835d interfaceC77835d = this.signalProvider;
        if (interfaceC77835d != null) {
            InterfaceC77835d interfaceC77835d2 = null;
            if (interfaceC77835d == null) {
                Intrinsics.m123828w("signalProvider");
                interfaceC77835d = null;
            }
            interfaceC77835d.publish(new C45139c());
            InterfaceC77835d interfaceC77835d3 = this.signalProvider;
            if (interfaceC77835d3 == null) {
                Intrinsics.m123828w("signalProvider");
            } else {
                interfaceC77835d2 = interfaceC77835d3;
            }
            interfaceC77835d2.publish(new C45142f());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FragmentActivity getActivity() {
        Intrinsics.m123813h(this, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CommCenterConversationDetailsViewModel getViewModel() {
        return (CommCenterConversationDetailsViewModel) this.viewModel.getValue();
    }

    private final void observeConversationDetailScreenEvents() {
        C84086k.m264625d(C4151y.m18797a(this), null, null, new C140941(null), 3, null);
    }

    @NotNull
    public final C55990j getAttachmentViewModelFactory() {
        C55990j c55990j = this.attachmentViewModelFactory;
        if (c55990j != null) {
            return c55990j;
        }
        Intrinsics.m123828w("attachmentViewModelFactory");
        return null;
    }

    @NotNull
    public final UserState getUserState() {
        UserState userState = this.userState;
        if (userState != null) {
            return userState;
        }
        Intrinsics.m123828w("userState");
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
        final String string;
        super.onCreate(savedInstanceState);
        observeConversationDetailScreenEvents();
        Bundle extras = getIntent().getExtras();
        if (extras == null || (string = extras.getString(EXTRA_CONVERSATION_ID)) == null) {
            finish();
        } else {
            C21021e.m61612b(getActivity(), null, C76975c.m241306c(-1201954627, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.communications.activity.CommunicationCenterMessageDetailsActivity$onCreate$1$1
                private static final String invoke$lambda$0(InterfaceC53426d3<String> interfaceC53426d3) {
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
                        C3049b.m12472S(-1201954627, i14, -1, "com.expedia.communications.activity.CommunicationCenterMessageDetailsActivity.onCreate.<anonymous>.<anonymous> (CommunicationCenterMessageDetailsActivity.kt:66)");
                    }
                    this.this$0.ConversationScreen(invoke$lambda$0(C53493s2.m167614a(this.this$0.getViewModel().getConversationIdState(), string, null, interfaceC3048a, 0, 2)), interfaceC3048a, 0);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }), 1, null);
        }
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        Bundle extras;
        String string;
        super.onNewIntent(intent);
        if (intent == null || (extras = intent.getExtras()) == null || (string = extras.getString(EXTRA_CONVERSATION_ID)) == null) {
            return;
        }
        getViewModel().refreshConversationDetailsScreen(string);
    }

    public final void setAttachmentViewModelFactory(@NotNull C55990j c55990j) {
        Intrinsics.checkNotNullParameter(c55990j, "<set-?>");
        this.attachmentViewModelFactory = c55990j;
    }

    public final void setUserState(@NotNull UserState userState) {
        Intrinsics.checkNotNullParameter(userState, "<set-?>");
        this.userState = userState;
    }

    public final void setViewModelFactory(@NotNull C4095g1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }

    public static /* synthetic */ void getViewModelFactory$annotations() {
    }
}
