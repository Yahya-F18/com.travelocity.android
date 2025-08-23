package com.expedia.communications.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.p019ui.platform.InterfaceC3552y2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.fragment.app.Fragment;
import com.expedia.bookings.util.NotNullObservableProperty;
import com.expedia.bookings.utils.navigation.DeepLinkActionHandler;
import com.expedia.bookings.utils.navigation.INavUtilsWrapper;
import com.expedia.communications.data.CommunicationCenterScreenUiState;
import com.expedia.communications.fragment.CommunicationCenterFragment;
import com.expedia.communications.navigation.CommunicationCenterNavigationKt;
import com.expedia.communications.p109vm.CommunicationCenterViewModel;
import com.expedia.communications.p109vm.DeeplinkConversationDetailViewModelImpl;
import com.expedia.communications.p109vm.NormalConversationDetailViewModelImpl;
import com.expedia.communications.tracking.CommunicationCenterTracking;
import kotlin.C53482q;
import kotlin.C53493s2;
import kotlin.C53504v1;
import kotlin.Function0;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import n93.C53878c;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import rz2.C66903q;
import tz2.InterfaceC74591w;
import zr1.CommunicationCenterSharedData;
import zr1.InterfaceC88459f;

/* compiled from: CommunicationCenterFragment.kt */
@Metadata(m122959d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0003R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0014R+\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00158F@GX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR+\u0010$\u001a\u00020\u001e2\u0006\u0010\u0016\u001a\u00020\u001e8F@GX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001f\u0010\u0018\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R+\u0010+\u001a\u00020%2\u0006\u0010\u0016\u001a\u00020%8F@GX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b&\u0010\u0018\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R+\u00102\u001a\u00020,2\u0006\u0010\u0016\u001a\u00020,8F@GX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b-\u0010\u0018\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R+\u00109\u001a\u0002032\u0006\u0010\u0016\u001a\u0002038F@GX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b4\u0010\u0018\u001a\u0004\b5\u00106\"\u0004\b7\u00108R(\u0010;\u001a\u00020:8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b;\u0010<\u0012\u0004\bA\u0010\u0003\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@¨\u0006H²\u0006\f\u0010C\u001a\u00020B8\nX\u008a\u0084\u0002²\u0006\f\u0010E\u001a\u00020D8\nX\u008a\u0084\u0002²\u0006\f\u0010G\u001a\u00020F8\nX\u008a\u0084\u0002"}, m122960d2 = {"Lcom/expedia/communications/fragment/CommunicationCenterFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onDestroyView", "Landroidx/compose/ui/platform/ComposeView;", "Landroidx/compose/ui/platform/ComposeView;", "Lcom/expedia/communications/vm/CommunicationCenterViewModel;", "<set-?>", "mainViewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "getMainViewModel", "()Lcom/expedia/communications/vm/CommunicationCenterViewModel;", "setMainViewModel", "(Lcom/expedia/communications/vm/CommunicationCenterViewModel;)V", "mainViewModel", "Lcom/expedia/bookings/utils/navigation/DeepLinkActionHandler;", "deepLinkActionHandler$delegate", "getDeepLinkActionHandler", "()Lcom/expedia/bookings/utils/navigation/DeepLinkActionHandler;", "setDeepLinkActionHandler", "(Lcom/expedia/bookings/utils/navigation/DeepLinkActionHandler;)V", "deepLinkActionHandler", "Lcom/expedia/communications/tracking/CommunicationCenterTracking;", "tracking$delegate", "getTracking", "()Lcom/expedia/communications/tracking/CommunicationCenterTracking;", "setTracking", "(Lcom/expedia/communications/tracking/CommunicationCenterTracking;)V", "tracking", "Lcom/expedia/communications/vm/NormalConversationDetailViewModelImpl$Companion$Factory;", "normalConversationFactory$delegate", "getNormalConversationFactory", "()Lcom/expedia/communications/vm/NormalConversationDetailViewModelImpl$Companion$Factory;", "setNormalConversationFactory", "(Lcom/expedia/communications/vm/NormalConversationDetailViewModelImpl$Companion$Factory;)V", "normalConversationFactory", "Lcom/expedia/communications/vm/DeeplinkConversationDetailViewModelImpl$Companion$Factory;", "deeplinkConversationFactory$delegate", "getDeeplinkConversationFactory", "()Lcom/expedia/communications/vm/DeeplinkConversationDetailViewModelImpl$Companion$Factory;", "setDeeplinkConversationFactory", "(Lcom/expedia/communications/vm/DeeplinkConversationDetailViewModelImpl$Companion$Factory;)V", "deeplinkConversationFactory", "Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;", "navUtils", "Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;", "getNavUtils", "()Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;", "setNavUtils", "(Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;)V", "getNavUtils$annotations", "Lcom/expedia/communications/data/CommunicationCenterScreenUiState;", "uiState", "Lzr1/e;", "sharedData", "", "userLogged", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class CommunicationCenterFragment extends Fragment {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123844h(new MutablePropertyReference1Impl(CommunicationCenterFragment.class, "mainViewModel", "getMainViewModel()Lcom/expedia/communications/vm/CommunicationCenterViewModel;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(CommunicationCenterFragment.class, "deepLinkActionHandler", "getDeepLinkActionHandler()Lcom/expedia/bookings/utils/navigation/DeepLinkActionHandler;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(CommunicationCenterFragment.class, "tracking", "getTracking()Lcom/expedia/communications/tracking/CommunicationCenterTracking;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(CommunicationCenterFragment.class, "normalConversationFactory", "getNormalConversationFactory()Lcom/expedia/communications/vm/NormalConversationDetailViewModelImpl$Companion$Factory;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(CommunicationCenterFragment.class, "deeplinkConversationFactory", "getDeeplinkConversationFactory()Lcom/expedia/communications/vm/DeeplinkConversationDetailViewModelImpl$Companion$Factory;", 0))};
    public static final int $stable = 8;
    public INavUtilsWrapper navUtils;
    private ComposeView view;

    /* renamed from: mainViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty mainViewModel = new NotNullObservableProperty<CommunicationCenterViewModel>() { // from class: com.expedia.communications.fragment.CommunicationCenterFragment$special$$inlined$notNullAndObservable$1
        @Override // com.expedia.bookings.util.NotNullObservableProperty
        public void afterChange(CommunicationCenterViewModel newValue) {
            Intrinsics.checkNotNullParameter(newValue, "newValue");
        }
    };

    /* renamed from: deepLinkActionHandler$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty deepLinkActionHandler = new NotNullObservableProperty<DeepLinkActionHandler>() { // from class: com.expedia.communications.fragment.CommunicationCenterFragment$special$$inlined$notNullAndObservable$2
        @Override // com.expedia.bookings.util.NotNullObservableProperty
        public void afterChange(DeepLinkActionHandler newValue) {
            Intrinsics.checkNotNullParameter(newValue, "newValue");
        }
    };

    /* renamed from: tracking$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty tracking = new NotNullObservableProperty<CommunicationCenterTracking>() { // from class: com.expedia.communications.fragment.CommunicationCenterFragment$special$$inlined$notNullAndObservable$3
        @Override // com.expedia.bookings.util.NotNullObservableProperty
        public void afterChange(CommunicationCenterTracking newValue) {
            Intrinsics.checkNotNullParameter(newValue, "newValue");
        }
    };

    /* renamed from: normalConversationFactory$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty normalConversationFactory = new NotNullObservableProperty<NormalConversationDetailViewModelImpl.Companion.Factory>() { // from class: com.expedia.communications.fragment.CommunicationCenterFragment$special$$inlined$notNullAndObservable$4
        @Override // com.expedia.bookings.util.NotNullObservableProperty
        public void afterChange(NormalConversationDetailViewModelImpl.Companion.Factory newValue) {
            Intrinsics.checkNotNullParameter(newValue, "newValue");
        }
    };

    /* renamed from: deeplinkConversationFactory$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty deeplinkConversationFactory = new NotNullObservableProperty<DeeplinkConversationDetailViewModelImpl.Companion.Factory>() { // from class: com.expedia.communications.fragment.CommunicationCenterFragment$special$$inlined$notNullAndObservable$5
        @Override // com.expedia.bookings.util.NotNullObservableProperty
        public void afterChange(DeeplinkConversationDetailViewModelImpl.Companion.Factory newValue) {
            Intrinsics.checkNotNullParameter(newValue, "newValue");
        }
    };

    /* compiled from: CommunicationCenterFragment.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.communications.fragment.CommunicationCenterFragment$onViewCreated$1 */
    public static final class C141661 implements Function2<InterfaceC3048a, Integer, Unit> {
        public C141661() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CommunicationCenterScreenUiState invoke$lambda$0(InterfaceC53426d3<CommunicationCenterScreenUiState> interfaceC53426d3) {
            return interfaceC53426d3.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CommunicationCenterSharedData invoke$lambda$1(InterfaceC53426d3<CommunicationCenterSharedData> interfaceC53426d3) {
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
                C3049b.m12472S(1606031792, i14, -1, "com.expedia.communications.fragment.CommunicationCenterFragment.onViewCreated.<anonymous> (CommunicationCenterFragment.kt:60)");
            }
            final InterfaceC53426d3 interfaceC53426d3M167615b = C53493s2.m167615b(CommunicationCenterFragment.this.getMainViewModel().getUiState(), null, interfaceC3048a, 0, 1);
            final InterfaceC53426d3 interfaceC53426d3M167615b2 = C53493s2.m167615b(CommunicationCenterFragment.this.getMainViewModel().getSharedData(), null, interfaceC3048a, 0, 1);
            final InterfaceC74591w localTracking = CommunicationCenterFragment.this.getMainViewModel().getLocalTracking();
            final CommunicationCenterFragment communicationCenterFragment = CommunicationCenterFragment.this;
            Function0.m31516e(C76975c.m241308e(1990665174, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.communications.fragment.CommunicationCenterFragment.onViewCreated.1.1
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
                        C3049b.m12472S(1990665174, i15, -1, "com.expedia.communications.fragment.CommunicationCenterFragment.onViewCreated.<anonymous>.<anonymous> (CommunicationCenterFragment.kt:64)");
                    }
                    final InterfaceC74591w interfaceC74591w = localTracking;
                    final CommunicationCenterFragment communicationCenterFragment2 = communicationCenterFragment;
                    final InterfaceC53426d3<CommunicationCenterSharedData> interfaceC53426d3 = interfaceC53426d3M167615b2;
                    final InterfaceC53426d3<CommunicationCenterScreenUiState> interfaceC53426d32 = interfaceC53426d3M167615b;
                    C53878c.m168816a(null, null, null, C76975c.m241308e(1320018524, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.communications.fragment.CommunicationCenterFragment.onViewCreated.1.1.1

                        /* compiled from: CommunicationCenterFragment.kt */
                        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                        @SourceDebugExtension
                        /* renamed from: com.expedia.communications.fragment.CommunicationCenterFragment$onViewCreated$1$1$1$1, reason: invalid class name and collision with other inner class name */
                        public static final class C894371 implements Function2<InterfaceC3048a, Integer, Unit> {
                            final /* synthetic */ InterfaceC53426d3<CommunicationCenterSharedData> $sharedData$delegate;
                            final /* synthetic */ InterfaceC53426d3<CommunicationCenterScreenUiState> $uiState$delegate;
                            final /* synthetic */ CommunicationCenterFragment this$0;

                            public C894371(CommunicationCenterFragment communicationCenterFragment, InterfaceC53426d3<CommunicationCenterSharedData> interfaceC53426d3, InterfaceC53426d3<CommunicationCenterScreenUiState> interfaceC53426d32) {
                                this.this$0 = communicationCenterFragment;
                                this.$sharedData$delegate = interfaceC53426d3;
                                this.$uiState$delegate = interfaceC53426d32;
                            }

                            private static final boolean invoke$lambda$0(InterfaceC53426d3<Boolean> interfaceC53426d3) {
                                return interfaceC53426d3.getValue().booleanValue();
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$3$lambda$2(CommunicationCenterFragment communicationCenterFragment, String conversationId) {
                                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                                Context context = communicationCenterFragment.getContext();
                                if (context != null) {
                                    communicationCenterFragment.getNavUtils().goToVrboConversationDetail(context, conversationId);
                                }
                                return Unit.f159932a;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$6$lambda$5(CommunicationCenterFragment communicationCenterFragment, String conversationId) {
                                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                                Context context = communicationCenterFragment.getContext();
                                if (context != null) {
                                    communicationCenterFragment.getNavUtils().navigateToConversationActivity(context, conversationId);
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
                                    C3049b.m12472S(1355503388, i14, -1, "com.expedia.communications.fragment.CommunicationCenterFragment.onViewCreated.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CommunicationCenterFragment.kt:66)");
                                }
                                InterfaceC53426d3 interfaceC53426d3M167615b = C53493s2.m167615b(this.this$0.getMainViewModel().getUserLogged(), null, interfaceC3048a, 0, 1);
                                CommunicationCenterViewModel mainViewModel = this.this$0.getMainViewModel();
                                boolean zInvoke$lambda$0 = invoke$lambda$0(interfaceC53426d3M167615b);
                                CommunicationCenterSharedData communicationCenterSharedDataInvoke$lambda$1 = C141661.invoke$lambda$1(this.$sharedData$delegate);
                                InterfaceC88459f type = C141661.invoke$lambda$0(this.$uiState$delegate).getType();
                                boolean enableMPChatInbox = C141661.invoke$lambda$0(this.$uiState$delegate).getEnableMPChatInbox();
                                String conversationId = C141661.invoke$lambda$0(this.$uiState$delegate).getConversationId();
                                boolean zIsTabletAppShellSignalReady = C141661.invoke$lambda$0(this.$uiState$delegate).isTabletAppShellSignalReady();
                                NormalConversationDetailViewModelImpl.Companion.Factory normalConversationFactory = this.this$0.getNormalConversationFactory();
                                DeeplinkConversationDetailViewModelImpl.Companion.Factory deeplinkConversationFactory = this.this$0.getDeeplinkConversationFactory();
                                interfaceC3048a.mo12271u(518902573);
                                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0);
                                final CommunicationCenterFragment communicationCenterFragment = this.this$0;
                                Object objMo12199O = interfaceC3048a.mo12199O();
                                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                    objMo12199O = new Function1() { // from class: com.expedia.communications.fragment.b
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return CommunicationCenterFragment.C141661.AnonymousClass1.C894361.C894371.invoke$lambda$3$lambda$2(communicationCenterFragment, (String) obj);
                                        }
                                    };
                                    interfaceC3048a.mo12187I(objMo12199O);
                                }
                                Function1 function1 = (Function1) objMo12199O;
                                interfaceC3048a.mo12262r();
                                interfaceC3048a.mo12271u(518915153);
                                boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.this$0);
                                final CommunicationCenterFragment communicationCenterFragment2 = this.this$0;
                                Object objMo12199O2 = interfaceC3048a.mo12199O();
                                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                                    objMo12199O2 = new Function1() { // from class: com.expedia.communications.fragment.c
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return CommunicationCenterFragment.C141661.AnonymousClass1.C894361.C894371.invoke$lambda$6$lambda$5(communicationCenterFragment2, (String) obj);
                                        }
                                    };
                                    interfaceC3048a.mo12187I(objMo12199O2);
                                }
                                interfaceC3048a.mo12262r();
                                CommunicationCenterNavigationKt.CommunicationCenterNavigation(null, mainViewModel, zInvoke$lambda$0, communicationCenterSharedDataInvoke$lambda$1, type, conversationId, zIsTabletAppShellSignalReady, enableMPChatInbox, normalConversationFactory, deeplinkConversationFactory, function1, (Function1) objMo12199O2, interfaceC3048a, CommunicationCenterSharedData.f366162c << 9, 0, 1);
                                if (C3049b.m12463J()) {
                                    C3049b.m12471R();
                                }
                            }
                        }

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
                                C3049b.m12472S(1320018524, i16, -1, "com.expedia.communications.fragment.CommunicationCenterFragment.onViewCreated.<anonymous>.<anonymous>.<anonymous> (CommunicationCenterFragment.kt:65)");
                            }
                            C53482q.m167585a(C66903q.m209722U().m167645d(interfaceC74591w), C76975c.m241308e(1355503388, true, new C894371(communicationCenterFragment2, interfaceC53426d3, interfaceC53426d32), interfaceC3048a3, 54), interfaceC3048a3, C53504v1.f214261i | 48);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }, interfaceC3048a2, 54), interfaceC3048a2, 3072, 7);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048a, 54), interfaceC3048a, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    @NotNull
    public final DeepLinkActionHandler getDeepLinkActionHandler() {
        return (DeepLinkActionHandler) this.deepLinkActionHandler.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public final DeeplinkConversationDetailViewModelImpl.Companion.Factory getDeeplinkConversationFactory() {
        return (DeeplinkConversationDetailViewModelImpl.Companion.Factory) this.deeplinkConversationFactory.getValue(this, $$delegatedProperties[4]);
    }

    @NotNull
    public final CommunicationCenterViewModel getMainViewModel() {
        return (CommunicationCenterViewModel) this.mainViewModel.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final INavUtilsWrapper getNavUtils() {
        INavUtilsWrapper iNavUtilsWrapper = this.navUtils;
        if (iNavUtilsWrapper != null) {
            return iNavUtilsWrapper;
        }
        Intrinsics.m123828w("navUtils");
        return null;
    }

    @NotNull
    public final NormalConversationDetailViewModelImpl.Companion.Factory getNormalConversationFactory() {
        return (NormalConversationDetailViewModelImpl.Companion.Factory) this.normalConversationFactory.getValue(this, $$delegatedProperties[3]);
    }

    @NotNull
    public final CommunicationCenterTracking getTracking() {
        return (CommunicationCenterTracking) this.tracking.getValue(this, $$delegatedProperties[2]);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        this.view = composeView;
        composeView.setViewCompositionStrategy(InterfaceC3552y2.d.f19893b);
        return this.view;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        getMainViewModel().onDestroy();
        this.view = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        getMainViewModel().getArgumentsFromDeepLink();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ComposeView composeView = this.view;
        if (composeView != null) {
            composeView.setContent(C76975c.m241306c(1606031792, true, new C141661()));
        }
    }

    public final void setDeepLinkActionHandler(@NotNull DeepLinkActionHandler deepLinkActionHandler) {
        Intrinsics.checkNotNullParameter(deepLinkActionHandler, "<set-?>");
        this.deepLinkActionHandler.setValue(this, $$delegatedProperties[1], deepLinkActionHandler);
    }

    public final void setDeeplinkConversationFactory(@NotNull DeeplinkConversationDetailViewModelImpl.Companion.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "<set-?>");
        this.deeplinkConversationFactory.setValue(this, $$delegatedProperties[4], factory);
    }

    public final void setMainViewModel(@NotNull CommunicationCenterViewModel communicationCenterViewModel) {
        Intrinsics.checkNotNullParameter(communicationCenterViewModel, "<set-?>");
        this.mainViewModel.setValue(this, $$delegatedProperties[0], communicationCenterViewModel);
    }

    public final void setNavUtils(@NotNull INavUtilsWrapper iNavUtilsWrapper) {
        Intrinsics.checkNotNullParameter(iNavUtilsWrapper, "<set-?>");
        this.navUtils = iNavUtilsWrapper;
    }

    public final void setNormalConversationFactory(@NotNull NormalConversationDetailViewModelImpl.Companion.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "<set-?>");
        this.normalConversationFactory.setValue(this, $$delegatedProperties[3], factory);
    }

    public final void setTracking(@NotNull CommunicationCenterTracking communicationCenterTracking) {
        Intrinsics.checkNotNullParameter(communicationCenterTracking, "<set-?>");
        this.tracking.setValue(this, $$delegatedProperties[2], communicationCenterTracking);
    }

    public static /* synthetic */ void getNavUtils$annotations() {
    }
}
