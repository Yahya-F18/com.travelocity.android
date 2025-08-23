package com.expedia.communications.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.p019ui.platform.InterfaceC3552y2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.fragment.app.C4030r0;
import androidx.fragment.app.Fragment;
import androidx.view.AbstractC4126q;
import androidx.view.C4095g1;
import androidx.view.C4098h1;
import androidx.view.C4124p0;
import androidx.view.C4151y;
import androidx.view.InterfaceC4149x;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.platformfeatures.user.UserState;
import com.expedia.communications.p109vm.MessagePreviewsEvent;
import com.expedia.communications.p109vm.MessagePreviewsViewModel;
import du3.C23268a;
import hz2.C33416e;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C83788l4;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import ls1.C45143g;
import ma.AbstractC46506w0;
import md0.PaginationDetailsInput;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p692w4.AbstractC78835a;
import rz2.C66903q;
import tz2.InterfaceC74591w;
import ur1.C76257d;
import vj0.InterfaceC77835d;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: CommunicationCenterMessagePreviewsFragment.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J-\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0003J!\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0014\u001a\u00020\u00138\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R(\u0010\u001b\u001a\u00020\u001a8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b\u001b\u0010\u001c\u0012\u0004\b!\u0010\u0003\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001b\u0010'\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\"\u0010)\u001a\u00020(8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u0006/"}, m122960d2 = {"Lcom/expedia/communications/fragment/CommunicationCenterMessagePreviewsFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "", "refreshMessages", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onResume", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lvj0/d;", "signalProvider", "Lvj0/d;", "getSignalProvider", "()Lvj0/d;", "setSignalProvider", "(Lvj0/d;)V", "Landroidx/lifecycle/g1$c;", "viewModelFactory", "Landroidx/lifecycle/g1$c;", "getViewModelFactory", "()Landroidx/lifecycle/g1$c;", "setViewModelFactory", "(Landroidx/lifecycle/g1$c;)V", "getViewModelFactory$annotations", "Lcom/expedia/communications/vm/MessagePreviewsViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/expedia/communications/vm/MessagePreviewsViewModel;", "viewModel", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "userState", "Lcom/expedia/bookings/platformfeatures/user/UserState;", "getUserState", "()Lcom/expedia/bookings/platformfeatures/user/UserState;", "setUserState", "(Lcom/expedia/bookings/platformfeatures/user/UserState;)V", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class CommunicationCenterMessagePreviewsFragment extends Fragment {
    public static final int $stable = 8;
    public InterfaceC77835d signalProvider;
    public UserState userState;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;
    public C4095g1.c viewModelFactory;

    /* compiled from: CommunicationCenterMessagePreviewsFragment.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.communications.fragment.CommunicationCenterMessagePreviewsFragment$onViewCreated$2", m123675f = "CommunicationCenterMessagePreviewsFragment.kt", m123676l = {84}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.communications.fragment.CommunicationCenterMessagePreviewsFragment$onViewCreated$2 */
    public static final class C141712 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: CommunicationCenterMessagePreviewsFragment.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.expedia.communications.fragment.CommunicationCenterMessagePreviewsFragment$onViewCreated$2$1", m123675f = "CommunicationCenterMessagePreviewsFragment.kt", m123676l = {85}, m123677m = "invokeSuspend")
        /* renamed from: com.expedia.communications.fragment.CommunicationCenterMessagePreviewsFragment$onViewCreated$2$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ CommunicationCenterMessagePreviewsFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(CommunicationCenterMessagePreviewsFragment communicationCenterMessagePreviewsFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = communicationCenterMessagePreviewsFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.label;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC5605i0<MessagePreviewsEvent> refreshTrigger = this.this$0.getViewModel().getRefreshTrigger();
                    final CommunicationCenterMessagePreviewsFragment communicationCenterMessagePreviewsFragment = this.this$0;
                    InterfaceC5606j<? super MessagePreviewsEvent> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.communications.fragment.CommunicationCenterMessagePreviewsFragment.onViewCreated.2.1.1
                        @Override // aw3.InterfaceC5606j
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((MessagePreviewsEvent) obj2, (Continuation<? super Unit>) continuation);
                        }

                        public final Object emit(MessagePreviewsEvent messagePreviewsEvent, Continuation<? super Unit> continuation) {
                            if (!(messagePreviewsEvent instanceof MessagePreviewsEvent.RefreshScreen)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            communicationCenterMessagePreviewsFragment.refreshMessages();
                            return Unit.f159932a;
                        }
                    };
                    this.label = 1;
                    if (refreshTrigger.collect(interfaceC5606j, this) == objM68194g) {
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
                return ((AnonymousClass1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public C141712(Continuation<? super C141712> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CommunicationCenterMessagePreviewsFragment.this.new C141712(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                CommunicationCenterMessagePreviewsFragment communicationCenterMessagePreviewsFragment = CommunicationCenterMessagePreviewsFragment.this;
                AbstractC4126q.b bVar = AbstractC4126q.b.CREATED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(communicationCenterMessagePreviewsFragment, null);
                this.label = 1;
                if (C4124p0.m18742b(communicationCenterMessagePreviewsFragment, bVar, anonymousClass1, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C141712) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public CommunicationCenterMessagePreviewsFragment() {
        final Function0 function0 = null;
        this.viewModel = C4030r0.m18440b(this, Reflection.m123839c(MessagePreviewsViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.communications.fragment.CommunicationCenterMessagePreviewsFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4098h1 invoke() {
                C4098h1 viewModelStore = this.requireActivity().getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "requireActivity().viewModelStore");
                return viewModelStore;
            }
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.communications.fragment.CommunicationCenterMessagePreviewsFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC78835a invoke() {
                AbstractC78835a abstractC78835a;
                Function0 function02 = function0;
                if (function02 != null && (abstractC78835a = (AbstractC78835a) function02.invoke()) != null) {
                    return abstractC78835a;
                }
                AbstractC78835a defaultViewModelCreationExtras = this.requireActivity().getDefaultViewModelCreationExtras();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "requireActivity().defaultViewModelCreationExtras");
                return defaultViewModelCreationExtras;
            }
        }, new Function0() { // from class: com.expedia.communications.fragment.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f51436d.getViewModelFactory();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MessagePreviewsViewModel getViewModel() {
        return (MessagePreviewsViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void refreshMessages() {
        if (this.signalProvider != null) {
            getSignalProvider().publish(new C45143g());
        }
    }

    @NotNull
    public final InterfaceC77835d getSignalProvider() {
        InterfaceC77835d interfaceC77835d = this.signalProvider;
        if (interfaceC77835d != null) {
            return interfaceC77835d;
        }
        Intrinsics.m123828w("signalProvider");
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

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ComposeView composeView = (ComposeView) inflater.inflate(C10001R.layout.compose_view_layout, container, false);
        if (composeView != null) {
            composeView.setViewCompositionStrategy(InterfaceC3552y2.d.f19893b);
        }
        return composeView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        getViewModel().trackScreenStarted();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ComposeView composeView = view instanceof ComposeView ? (ComposeView) view : null;
        if (composeView != null) {
            composeView.setContent(C76975c.m241306c(-197169334, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.communications.fragment.CommunicationCenterMessagePreviewsFragment.onViewCreated.1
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
                        C3049b.m12472S(-197169334, i14, -1, "com.expedia.communications.fragment.CommunicationCenterMessagePreviewsFragment.onViewCreated.<anonymous> (CommunicationCenterMessagePreviewsFragment.kt:66)");
                    }
                    final CommunicationCenterMessagePreviewsFragment communicationCenterMessagePreviewsFragment = CommunicationCenterMessagePreviewsFragment.this;
                    kotlin.Function0.m31514c(C76975c.m241308e(1304187061, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.communications.fragment.CommunicationCenterMessagePreviewsFragment.onViewCreated.1.1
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
                                C3049b.m12472S(1304187061, i15, -1, "com.expedia.communications.fragment.CommunicationCenterMessagePreviewsFragment.onViewCreated.<anonymous>.<anonymous> (CommunicationCenterMessagePreviewsFragment.kt:67)");
                            }
                            C33416e c33416e = C33416e.f126056a;
                            final CommunicationCenterMessagePreviewsFragment communicationCenterMessagePreviewsFragment2 = communicationCenterMessagePreviewsFragment;
                            c33416e.m99020b(C76975c.m241308e(231209565, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.communications.fragment.CommunicationCenterMessagePreviewsFragment.onViewCreated.1.1.1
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
                                        C3049b.m12472S(231209565, i16, -1, "com.expedia.communications.fragment.CommunicationCenterMessagePreviewsFragment.onViewCreated.<anonymous>.<anonymous>.<anonymous> (CommunicationCenterMessagePreviewsFragment.kt:68)");
                                    }
                                    C53504v1<InterfaceC74591w> c53504v1M167645d = C66903q.m209722U().m167645d(communicationCenterMessagePreviewsFragment2.getViewModel().getLocalTracking());
                                    final CommunicationCenterMessagePreviewsFragment communicationCenterMessagePreviewsFragment3 = communicationCenterMessagePreviewsFragment2;
                                    C53482q.m167585a(c53504v1M167645d, C76975c.m241308e(-767447651, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.communications.fragment.CommunicationCenterMessagePreviewsFragment.onViewCreated.1.1.1.1
                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a4, Integer num) {
                                            invoke(interfaceC3048a4, num.intValue());
                                            return Unit.f159932a;
                                        }

                                        public final void invoke(InterfaceC3048a interfaceC3048a4, int i17) {
                                            if ((i17 & 3) == 2 && interfaceC3048a4.mo12229d()) {
                                                interfaceC3048a4.mo12256p();
                                                return;
                                            }
                                            if (C3049b.m12463J()) {
                                                C3049b.m12472S(-767447651, i17, -1, "com.expedia.communications.fragment.CommunicationCenterMessagePreviewsFragment.onViewCreated.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CommunicationCenterMessagePreviewsFragment.kt:69)");
                                            }
                                            communicationCenterMessagePreviewsFragment3.setSignalProvider((InterfaceC77835d) interfaceC3048a4.mo12231e(C66903q.m209713L()));
                                            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                                            C83788l4.m263832b(null, new PaginationDetailsInput(companion.m146517a(), companion.m146518b(100), companion.m146517a()), null, null, null, false, null, null, null, communicationCenterMessagePreviewsFragment3.getViewModel().getCommCenterClickProvider(), interfaceC3048a4, C76257d.f309377b << 27, 509);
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
                    }, interfaceC3048a, 54), interfaceC3048a, 6);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }));
        }
        InterfaceC4149x viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C84086k.m264625d(C4151y.m18797a(viewLifecycleOwner), null, null, new C141712(null), 3, null);
    }

    public final void setSignalProvider(@NotNull InterfaceC77835d interfaceC77835d) {
        Intrinsics.checkNotNullParameter(interfaceC77835d, "<set-?>");
        this.signalProvider = interfaceC77835d;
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
