package com.expedia.communications.navigation;

import com.expedia.communications.p109vm.CommunicationCenterViewModel;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import vj0.InterfaceC77835d;
import xv3.InterfaceC84103o0;

/* compiled from: CommunicationCenterNavigation.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.communications.navigation.CommunicationCenterNavigationKt$CommunicationCenterNavigation$2$1", m123675f = "CommunicationCenterNavigation.kt", m123676l = {}, m123677m = "invokeSuspend")
/* renamed from: com.expedia.communications.navigation.CommunicationCenterNavigationKt$CommunicationCenterNavigation$2$1 */
/* loaded from: classes5.dex */
public final class C14183x1c56d67e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $conversationIdRequested;
    final /* synthetic */ boolean $isExpandedView;
    final /* synthetic */ boolean $isTabletAppShellSignalReady;
    final /* synthetic */ CommunicationCenterViewModel $mainViewModel;
    final /* synthetic */ Function1<String, Unit> $onAppShellNavigation;
    final /* synthetic */ Function1<String, Unit> $onVrboConversationNavigation;
    final /* synthetic */ InterfaceC77835d $signalProvider;
    int label;

    /* compiled from: CommunicationCenterNavigation.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.communications.navigation.CommunicationCenterNavigationKt$CommunicationCenterNavigation$2$1$WhenMappings */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DeeplinkNavigationType.values().length];
            try {
                iArr[DeeplinkNavigationType.VRBO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DeeplinkNavigationType.APP_SHELL_NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DeeplinkNavigationType.APP_SHELL_DOUBLE_COLUMN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C14183x1c56d67e(String str, CommunicationCenterViewModel communicationCenterViewModel, boolean z14, Function1<? super String, Unit> function1, Function1<? super String, Unit> function12, boolean z15, InterfaceC77835d interfaceC77835d, Continuation<? super C14183x1c56d67e> continuation) {
        super(2, continuation);
        this.$conversationIdRequested = str;
        this.$mainViewModel = communicationCenterViewModel;
        this.$isExpandedView = z14;
        this.$onVrboConversationNavigation = function1;
        this.$onAppShellNavigation = function12;
        this.$isTabletAppShellSignalReady = z15;
        this.$signalProvider = interfaceC77835d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(Function1 function1, Function1 function12, boolean z14, InterfaceC77835d interfaceC77835d, CommunicationCenterViewModel communicationCenterViewModel, String str, DeeplinkNavigationType deeplinkNavigationType) {
        int i14 = WhenMappings.$EnumSwitchMapping$0[deeplinkNavigationType.ordinal()];
        if (i14 == 1) {
            function1.invoke(str);
        } else if (i14 == 2) {
            function12.invoke(str);
        } else {
            if (i14 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            CommunicationCenterNavigationKt.executeDoubleColumnDeeplinkNavigation(str, z14, interfaceC77835d, communicationCenterViewModel);
        }
        return Unit.f159932a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C14183x1c56d67e(this.$conversationIdRequested, this.$mainViewModel, this.$isExpandedView, this.$onVrboConversationNavigation, this.$onAppShellNavigation, this.$isTabletAppShellSignalReady, this.$signalProvider, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C23268a.m68194g();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m122984b(obj);
        String str = this.$conversationIdRequested;
        final CommunicationCenterViewModel communicationCenterViewModel = this.$mainViewModel;
        boolean z14 = this.$isExpandedView;
        final Function1<String, Unit> function1 = this.$onVrboConversationNavigation;
        final Function1<String, Unit> function12 = this.$onAppShellNavigation;
        final boolean z15 = this.$isTabletAppShellSignalReady;
        final InterfaceC77835d interfaceC77835d = this.$signalProvider;
        CommunicationCenterNavigationKt.handleConversationIdFromDeeplink(str, communicationCenterViewModel, z14, new Function2() { // from class: com.expedia.communications.navigation.s
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                return C14183x1c56d67e.invokeSuspend$lambda$0(function1, function12, z15, interfaceC77835d, communicationCenterViewModel, (String) obj2, (DeeplinkNavigationType) obj3);
            }
        });
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((C14183x1c56d67e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
