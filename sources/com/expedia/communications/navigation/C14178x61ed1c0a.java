package com.expedia.communications.navigation;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4126q;
import com.expedia.communications.p109vm.CommunicationCenterViewModel;
import com.expedia.communications.p109vm.NormalConversationDetailViewModelImpl;
import com.expedia.communications.util.GenericUtilKt;
import gs1.ConversationTopBarDto;
import kotlin.C33721b0;
import kotlin.C33744n;
import kotlin.C53493s2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import ma.AbstractC46506w0;
import p658v0.C76975c;
import px2.InterfaceC61538a;
import sz2.InterfaceC71247a;
import ur1.C76257d;
import ur1.CommunicationCenterAppContext;
import zr1.C88457d;
import zr1.CommunicationCenterSharedData;
import zr1.InterfaceC88459f;

/* compiled from: CommunicationCenterNavigation.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.expedia.communications.navigation.CommunicationCenterNavigationKt$CommunicationCenterNavigation$1$1$1 */
/* loaded from: classes5.dex */
public final class C14178x61ed1c0a implements Function3<C33744n, InterfaceC3048a, Integer, Unit> {
    final /* synthetic */ InterfaceC61538a $cds;
    final /* synthetic */ boolean $enableMPChatInbox;
    final /* synthetic */ CommunicationCenterViewModel $mainViewModel;
    final /* synthetic */ C33721b0 $navController;
    final /* synthetic */ NormalConversationDetailViewModelImpl.Companion.Factory $normalConversationFactory;
    final /* synthetic */ Function1<String, Unit> $onVrboConversationNavigation;
    final /* synthetic */ CommunicationCenterSharedData $sharedData;
    final /* synthetic */ InterfaceC88459f $type;

    /* JADX WARN: Multi-variable type inference failed */
    public C14178x61ed1c0a(CommunicationCenterViewModel communicationCenterViewModel, InterfaceC88459f interfaceC88459f, Function1<? super String, Unit> function1, C33721b0 c33721b0, CommunicationCenterSharedData communicationCenterSharedData, NormalConversationDetailViewModelImpl.Companion.Factory factory, InterfaceC61538a interfaceC61538a, boolean z14) {
        this.$mainViewModel = communicationCenterViewModel;
        this.$type = interfaceC88459f;
        this.$onVrboConversationNavigation = function1;
        this.$navController = c33721b0;
        this.$sharedData = communicationCenterSharedData;
        this.$normalConversationFactory = factory;
        this.$cds = interfaceC61538a;
        this.$enableMPChatInbox = z14;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(CommunicationCenterViewModel communicationCenterViewModel, AbstractC4126q.a event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == AbstractC4126q.a.ON_RESUME) {
            communicationCenterViewModel.onResume();
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$5$lambda$4(CommunicationCenterViewModel communicationCenterViewModel, Function1 function1, C33721b0 c33721b0, ConversationTopBarDto it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (communicationCenterViewModel.shouldOpenVrboConversationDetail()) {
            function1.invoke(it.getId());
        } else {
            CommunicationCenterNavigationKt.navigateToConversationDetail(c33721b0, it);
        }
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
        invoke(c33744n, interfaceC3048a, num.intValue());
        return Unit.f159932a;
    }

    public final void invoke(C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (C3049b.m12463J()) {
            C3049b.m12472S(-616340476, i14, -1, "com.expedia.communications.navigation.CommunicationCenterNavigation.<anonymous>.<anonymous>.<anonymous> (CommunicationCenterNavigation.kt:74)");
        }
        interfaceC3048a.mo12271u(-221904899);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(this.$mainViewModel);
        final CommunicationCenterViewModel communicationCenterViewModel = this.$mainViewModel;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function1() { // from class: com.expedia.communications.navigation.q
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C14178x61ed1c0a.invoke$lambda$1$lambda$0(communicationCenterViewModel, (AbstractC4126q.a) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        GenericUtilKt.OnLifecycleEvent((Function1) objMo12199O, interfaceC3048a, 0);
        C76257d c76257dClickProvider = this.$mainViewModel.clickProvider();
        InterfaceC71247a notifPermissionHelper = this.$mainViewModel.getNotifPermissionHelper();
        CommunicationCenterAppContext value = this.$mainViewModel.getCommunicationCenterAppContext().getValue();
        AbstractC46506w0 abstractC46506w0M146519c = AbstractC46506w0.INSTANCE.m146519c(this.$mainViewModel.getOptionalContextInput().getValue());
        boolean zBooleanValue = ((Boolean) C53493s2.m167615b(this.$mainViewModel.getDisplayPushOptIn(), null, interfaceC3048a, 0, 1).getValue()).booleanValue();
        boolean zBooleanValue2 = this.$mainViewModel.getRefreshView().getValue().booleanValue();
        CommunicationCenterViewModel communicationCenterViewModel2 = this.$mainViewModel;
        interfaceC3048a.mo12271u(-221868396);
        boolean zMo12203Q2 = interfaceC3048a.mo12203Q(communicationCenterViewModel2);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new C14179x2e9d24a5(communicationCenterViewModel2);
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        KFunction kFunction = (KFunction) objMo12199O2;
        interfaceC3048a.mo12262r();
        CommunicationCenterViewModel communicationCenterViewModel3 = this.$mainViewModel;
        interfaceC3048a.mo12271u(-221866098);
        boolean zMo12203Q3 = interfaceC3048a.mo12203Q(communicationCenterViewModel3);
        Object objMo12199O3 = interfaceC3048a.mo12199O();
        if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O3 = new C14180x2e9d2866(communicationCenterViewModel3);
            interfaceC3048a.mo12187I(objMo12199O3);
        }
        KFunction kFunction2 = (KFunction) objMo12199O3;
        interfaceC3048a.mo12262r();
        InterfaceC88459f interfaceC88459f = this.$type;
        interfaceC3048a.mo12271u(-221881919);
        boolean zMo12203Q4 = interfaceC3048a.mo12203Q(this.$mainViewModel) | interfaceC3048a.mo12268t(this.$onVrboConversationNavigation) | interfaceC3048a.mo12203Q(this.$navController);
        final CommunicationCenterViewModel communicationCenterViewModel4 = this.$mainViewModel;
        final Function1<String, Unit> function1 = this.$onVrboConversationNavigation;
        final C33721b0 c33721b0 = this.$navController;
        Object objMo12199O4 = interfaceC3048a.mo12199O();
        if (zMo12203Q4 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O4 = new Function1() { // from class: com.expedia.communications.navigation.r
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C14178x61ed1c0a.invoke$lambda$5$lambda$4(communicationCenterViewModel4, function1, c33721b0, (ConversationTopBarDto) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O4);
        }
        interfaceC3048a.mo12262r();
        final NormalConversationDetailViewModelImpl.Companion.Factory factory = this.$normalConversationFactory;
        final InterfaceC61538a interfaceC61538a = this.$cds;
        final CommunicationCenterViewModel communicationCenterViewModel5 = this.$mainViewModel;
        final boolean z14 = this.$enableMPChatInbox;
        C88457d.m278246d(c76257dClickProvider, notifPermissionHelper, value, abstractC46506w0M146519c, zBooleanValue, interfaceC88459f, zBooleanValue2, (Function1) objMo12199O4, this.$sharedData, (Function0) kFunction, (Function0) kFunction2, C76975c.m241308e(-1415432205, true, new Function4<ConversationTopBarDto, Modifier, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.communications.navigation.CommunicationCenterNavigationKt$CommunicationCenterNavigation$1$1$1.5
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(ConversationTopBarDto conversationTopBarDto, Modifier modifier, InterfaceC3048a interfaceC3048a2, Integer num) {
                invoke(conversationTopBarDto, modifier, interfaceC3048a2, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(ConversationTopBarDto conversationTopBarDto, Modifier modifier, InterfaceC3048a interfaceC3048a2, int i15) {
                int i16;
                Intrinsics.checkNotNullParameter(modifier, "modifier");
                if ((i15 & 6) == 0) {
                    i16 = ((i15 & 8) == 0 ? interfaceC3048a2.mo12268t(conversationTopBarDto) : interfaceC3048a2.mo12203Q(conversationTopBarDto) ? 4 : 2) | i15;
                } else {
                    i16 = i15;
                }
                if ((i15 & 48) == 0) {
                    i16 |= interfaceC3048a2.mo12268t(modifier) ? 32 : 16;
                }
                if ((i16 & 147) == 146 && interfaceC3048a2.mo12229d()) {
                    interfaceC3048a2.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1415432205, i16, -1, "com.expedia.communications.navigation.CommunicationCenterNavigation.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CommunicationCenterNavigation.kt:98)");
                }
                CommunicationCenterNavigationKt.TabletConversationDetail(modifier, conversationTopBarDto, factory, interfaceC61538a, communicationCenterViewModel5.getConversationDetailActionHandlerImpl(), z14, interfaceC3048a2, ((i16 >> 3) & 14) | (ConversationTopBarDto.f114447j << 3) | ((i16 << 3) & 112));
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }, interfaceC3048a, 54), interfaceC3048a, (CommunicationCenterSharedData.f366162c << 24) | C76257d.f309377b | (CommunicationCenterAppContext.f309379c << 6), 48, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }
}
