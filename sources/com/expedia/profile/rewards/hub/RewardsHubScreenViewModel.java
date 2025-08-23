package com.expedia.profile.rewards.hub;

import android.app.Application;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.Uri;
import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.C5609k0;
import aw3.C5629u0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.android.design.extensions.ContextExtensionsKt;
import com.expedia.bookings.androidcommon.navigation.DeepLinkIntentFactory;
import com.expedia.bookings.deeplink.DeepLinkFailureEvent;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.profile.rewards.hub.RewardsHubAction;
import com.expedia.profile.rewards.hub.RewardsHubScreenViewModel;
import com.expedia.profile.rewards.hub.ViewState;
import com.expedia.profile.webview.WebviewBuilderSource;
import du3.C23268a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import ji2.AbstractC36676d;
import ji2.ComponentStateUpdate;
import ji2.EnumC36677e;
import ji2.Reload;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.collections.C41081x;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import vj0.InterfaceC77835d;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: RewardsHubScreenViewModel.kt */
@Metadata(m122959d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0016\u001a\u00020\u0015*\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0018\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001bR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001cR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001dR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001f0\"8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00110'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R \u0010-\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020,0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020+0/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0017\u00103\u001a\u0002028\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106¨\u00067"}, m122960d2 = {"Lcom/expedia/profile/rewards/hub/RewardsHubScreenViewModel;", "Landroidx/lifecycle/d1;", "Lcom/expedia/profile/webview/WebviewBuilderSource;", "webviewBuilderSource", "Lvj0/d;", "signalProvider", "Lcom/expedia/bookings/androidcommon/navigation/DeepLinkIntentFactory;", "deepLinkIntentFactory", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLogger", "Landroid/app/Application;", "application", "<init>", "(Lcom/expedia/profile/webview/WebviewBuilderSource;Lvj0/d;Lcom/expedia/bookings/androidcommon/navigation/DeepLinkIntentFactory;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;Landroid/app/Application;)V", "", "verifyIfPageLoadedSuccessfully", "()V", "Lcom/expedia/profile/rewards/hub/RewardsHubAction;", "action", "handleAction", "(Lcom/expedia/profile/rewards/hub/RewardsHubAction;)V", "", "isOnline", "(Landroid/app/Application;)Z", "onAction", "Lcom/expedia/profile/webview/WebviewBuilderSource;", "Lvj0/d;", "Lcom/expedia/bookings/androidcommon/navigation/DeepLinkIntentFactory;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "Landroid/app/Application;", "Law3/e0;", "Lcom/expedia/profile/rewards/hub/ViewState;", "_uiState", "Law3/e0;", "Law3/s0;", "uiState", "Law3/s0;", "getUiState", "()Law3/s0;", "Law3/d0;", "actionHandler", "Law3/d0;", "", "Lji2/e;", "Lji2/d;", "componentStateMap", "Ljava/util/Map;", "", "requiredComponents", "Ljava/util/Set;", "Ljava/util/UUID;", "uuid", "Ljava/util/UUID;", "getUuid", "()Ljava/util/UUID;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class RewardsHubScreenViewModel extends AbstractC4086d1 {
    public static final int $stable = 0;

    @NotNull
    private final InterfaceC5597e0<ViewState> _uiState;

    @NotNull
    private final InterfaceC5595d0<RewardsHubAction> actionHandler;

    @NotNull
    private final Application application;

    @NotNull
    private final Map<EnumC36677e, AbstractC36676d> componentStateMap;

    @NotNull
    private final DeepLinkIntentFactory deepLinkIntentFactory;

    @NotNull
    private final Set<EnumC36677e> requiredComponents;

    @NotNull
    private final InterfaceC77835d signalProvider;

    @NotNull
    private final SystemEventLogger systemEventLogger;

    @NotNull
    private final InterfaceC5625s0<ViewState> uiState;

    @NotNull
    private final UUID uuid;

    @NotNull
    private final WebviewBuilderSource webviewBuilderSource;

    /* compiled from: RewardsHubScreenViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.profile.rewards.hub.RewardsHubScreenViewModel$1", m123675f = "RewardsHubScreenViewModel.kt", m123676l = {58}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.profile.rewards.hub.RewardsHubScreenViewModel$1 */
    public static final class C177571 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C177571(Continuation<? super C177571> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RewardsHubScreenViewModel.this.new C177571(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = RewardsHubScreenViewModel.this.actionHandler;
                final RewardsHubScreenViewModel rewardsHubScreenViewModel = RewardsHubScreenViewModel.this;
                InterfaceC5606j interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.profile.rewards.hub.RewardsHubScreenViewModel.1.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((RewardsHubAction) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(RewardsHubAction rewardsHubAction, Continuation<? super Unit> continuation) {
                        rewardsHubScreenViewModel.handleAction(rewardsHubAction);
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (interfaceC5595d0.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C177571) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: RewardsHubScreenViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.profile.rewards.hub.RewardsHubScreenViewModel$2", m123675f = "RewardsHubScreenViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.profile.rewards.hub.RewardsHubScreenViewModel$2 */
    public static final class C177582 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C177582(Continuation<? super C177582> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(RewardsHubScreenViewModel rewardsHubScreenViewModel, ComponentStateUpdate c36678f) {
            AbstractC36676d abstractC36676dM109605b = c36678f.getPayload().getState();
            rewardsHubScreenViewModel.componentStateMap.put(c36678f.getPayload().getComponent(), abstractC36676dM109605b);
            if (abstractC36676dM109605b instanceof AbstractC36676d.ERROR) {
                C84086k.m264625d(C4089e1.m18680a(rewardsHubScreenViewModel), C84060e1.m264494a(), null, new RewardsHubScreenViewModel$2$1$1(abstractC36676dM109605b, rewardsHubScreenViewModel, c36678f, null), 2, null);
            }
            rewardsHubScreenViewModel.verifyIfPageLoadedSuccessfully();
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C177582 c177582 = RewardsHubScreenViewModel.this.new C177582(continuation);
            c177582.L$0 = obj;
            return c177582;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.L$0;
            InterfaceC77835d interfaceC77835d = RewardsHubScreenViewModel.this.signalProvider;
            KClass kClassM123839c = Reflection.m123839c(ComponentStateUpdate.class);
            final RewardsHubScreenViewModel rewardsHubScreenViewModel = RewardsHubScreenViewModel.this;
            InterfaceC77835d.a.m244739a(interfaceC77835d, kClassM123839c, interfaceC84103o0, null, null, new Function1() { // from class: com.expedia.profile.rewards.hub.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return RewardsHubScreenViewModel.C177582.invokeSuspend$lambda$0(rewardsHubScreenViewModel, (ComponentStateUpdate) obj2);
                }
            }, 12, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C177582) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: RewardsHubScreenViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.profile.rewards.hub.RewardsHubScreenViewModel$onAction$1", m123675f = "RewardsHubScreenViewModel.kt", m123676l = {104}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.profile.rewards.hub.RewardsHubScreenViewModel$onAction$1 */
    public static final class C177591 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ RewardsHubAction $action;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C177591(RewardsHubAction rewardsHubAction, Continuation<? super C177591> continuation) {
            super(2, continuation);
            this.$action = rewardsHubAction;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RewardsHubScreenViewModel.this.new C177591(this.$action, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0 interfaceC5595d0 = RewardsHubScreenViewModel.this.actionHandler;
                RewardsHubAction rewardsHubAction = this.$action;
                this.label = 1;
                if (interfaceC5595d0.emit(rewardsHubAction, this) == objM68194g) {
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
            return ((C177591) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public RewardsHubScreenViewModel(@NotNull WebviewBuilderSource webviewBuilderSource, @NotNull InterfaceC77835d signalProvider, @NotNull DeepLinkIntentFactory deepLinkIntentFactory, @NotNull SystemEventLogger systemEventLogger, @NotNull Application application) {
        Intrinsics.checkNotNullParameter(webviewBuilderSource, "webviewBuilderSource");
        Intrinsics.checkNotNullParameter(signalProvider, "signalProvider");
        Intrinsics.checkNotNullParameter(deepLinkIntentFactory, "deepLinkIntentFactory");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        Intrinsics.checkNotNullParameter(application, "application");
        this.webviewBuilderSource = webviewBuilderSource;
        this.signalProvider = signalProvider;
        this.deepLinkIntentFactory = deepLinkIntentFactory;
        this.systemEventLogger = systemEventLogger;
        this.application = application;
        InterfaceC5597e0<ViewState> interfaceC5597e0M25784a = C5629u0.m25784a(ViewState.Loading.INSTANCE);
        this._uiState = interfaceC5597e0M25784a;
        this.uiState = interfaceC5597e0M25784a;
        this.actionHandler = C5609k0.m25715b(0, 0, null, 7, null);
        this.componentStateMap = new LinkedHashMap();
        this.requiredComponents = C41081x.m123634j(EnumC36677e.f140861e, EnumC36677e.f140862f, EnumC36677e.f140860d, EnumC36677e.f140868l);
        UUID uuidRandomUUID = UUID.randomUUID();
        Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID(...)");
        this.uuid = uuidRandomUUID;
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C177571(null), 3, null);
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C177582(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void handleAction(RewardsHubAction action) {
        if (action instanceof RewardsHubAction.ShowError) {
            this._uiState.setValue(new ViewState.Error(((RewardsHubAction.ShowError) action).isNetworkError()));
            return;
        }
        if (action instanceof RewardsHubAction.OpenWebView) {
            RewardsHubAction.OpenWebView openWebView = (RewardsHubAction.OpenWebView) action;
            openWebView.getContext().startActivity(WebviewBuilderSource.DefaultImpls.provide$default(this.webviewBuilderSource, openWebView.getUrl(), false, true, null, null, 26, null));
            return;
        }
        if (action instanceof RewardsHubAction.OpenDeepLink) {
            try {
                Intent intentCreate$default = DeepLinkIntentFactory.DefaultImpls.create$default(this.deepLinkIntentFactory, ((RewardsHubAction.OpenDeepLink) action).getContext(), Uri.parse(((RewardsHubAction.OpenDeepLink) action).getUri()), ((RewardsHubAction.OpenDeepLink) action).getOpenExternally(), false, false, false, 56, null);
                if (intentCreate$default.resolveActivity(((RewardsHubAction.OpenDeepLink) action).getContext().getPackageManager()) != null) {
                    ((RewardsHubAction.OpenDeepLink) action).getContext().startActivity(intentCreate$default);
                    return;
                }
                return;
            } catch (ActivityNotFoundException e14) {
                this.systemEventLogger.log(new DeepLinkFailureEvent(), C41076s.m123584f(TuplesKt.m122991a("uri", ((RewardsHubAction.OpenDeepLink) action).getUri())), e14);
                return;
            }
        }
        if (!(action instanceof RewardsHubAction.Reload)) {
            if (!(action instanceof RewardsHubAction.NavigateBack)) {
                throw new NoWhenBranchMatchedException();
            }
            ContextExtensionsKt.getParentActivity(((RewardsHubAction.NavigateBack) action).getContext()).getOnBackPressedDispatcher().m4808l();
        } else {
            this.signalProvider.publish(new Reload(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0));
            this._uiState.setValue(ViewState.Loading.INSTANCE);
        }
    }

    private final boolean isOnline(Application application) {
        NetworkCapabilities networkCapabilities;
        Object systemService = application.getSystemService("connectivity");
        Intrinsics.m123813h(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
        Network activeNetwork = connectivityManager.getActiveNetwork();
        if (activeNetwork == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) {
            return false;
        }
        return networkCapabilities.hasTransport(1) || networkCapabilities.hasTransport(0) || networkCapabilities.hasTransport(3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void verifyIfPageLoadedSuccessfully() {
        boolean z14 = true;
        if (!isOnline(this.application)) {
            this._uiState.setValue(new ViewState.Error(true));
            return;
        }
        Map<EnumC36677e, AbstractC36676d> map = this.componentStateMap;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<EnumC36677e, AbstractC36676d> entry : map.entrySet()) {
            if (this.requiredComponents.contains(entry.getKey())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Collection collectionValues = linkedHashMap.values();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (obj instanceof AbstractC36676d.ERROR) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            if (arrayList.isEmpty()) {
                z14 = false;
            } else {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (((AbstractC36676d.ERROR) it.next()).getIsNetworkError()) {
                        break;
                    }
                }
                z14 = false;
            }
            this._uiState.setValue(new ViewState.Error(z14));
            return;
        }
        Collection<AbstractC36676d> collectionValues2 = this.componentStateMap.values();
        if (!(collectionValues2 instanceof Collection) || !collectionValues2.isEmpty()) {
            Iterator<T> it4 = collectionValues2.iterator();
            while (it4.hasNext()) {
                if (Intrinsics.m123810e((AbstractC36676d) it4.next(), AbstractC36676d.b.f140858a)) {
                    this._uiState.setValue(ViewState.Loading.INSTANCE);
                    return;
                }
            }
        }
        Collection<AbstractC36676d> collectionValues3 = this.componentStateMap.values();
        if (!(collectionValues3 instanceof Collection) || !collectionValues3.isEmpty()) {
            Iterator<T> it5 = collectionValues3.iterator();
            while (it5.hasNext()) {
                if (Intrinsics.m123810e((AbstractC36676d) it5.next(), AbstractC36676d.c.f140859a)) {
                    this._uiState.setValue(ViewState.Success.INSTANCE);
                    return;
                }
            }
        }
        Collection<AbstractC36676d> collectionValues4 = this.componentStateMap.values();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : collectionValues4) {
            if (obj2 instanceof AbstractC36676d.ERROR) {
                arrayList2.add(obj2);
            }
        }
        if (arrayList2.isEmpty()) {
            z14 = false;
        } else {
            Iterator it6 = arrayList2.iterator();
            while (it6.hasNext()) {
                if (((AbstractC36676d.ERROR) it6.next()).getIsNetworkError()) {
                    break;
                }
            }
            z14 = false;
        }
        this._uiState.setValue(new ViewState.Error(z14));
    }

    @NotNull
    public final InterfaceC5625s0<ViewState> getUiState() {
        return this.uiState;
    }

    @NotNull
    public final UUID getUuid() {
        return this.uuid;
    }

    public final void onAction(@NotNull RewardsHubAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C177591(action, null), 3, null);
    }
}
