package com.expedia.profile.fragment;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5605i0;
import com.expedia.android.design.C9671R;
import com.expedia.bookings.androidcommon.snackbar.SnackbarEventProducer;
import com.expedia.bookings.androidcommon.snackbar.SnackbarSubject;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.sdui.element.SDUIElement;
import com.expedia.bookings.data.sdui.transformer.SDUIElementConsumer;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.profile.personalinfo.EGCItemsFlowProvider;
import com.expedia.profile.personalinfo.Event;
import com.expedia.profile.personalinfo.EventHandler;
import com.expedia.profile.personalinfo.EventSubscriber;
import com.expedia.profile.personalinfo.GQLFragmentCollector;
import com.expedia.profile.personalinfo.LoadAction;
import com.expedia.profile.personalinfo.PositionAction;
import com.expedia.profile.utils.ActivityEvent;
import com.expedia.profile.utils.ActivityFlowProvider;
import com.expedia.profile.utils.AnchoredViewsFlowProvider;
import com.expedia.profile.utils.ComposableCreator;
import com.expedia.profile.utils.NetworkDialogFlowProvider;
import com.expedia.profile.utils.NetworkDialogState;
import com.expedia.profile.utils.PositionObserver;
import com.expedia.profile.utils.PositionProvider;
import com.expedia.profile.utils.ProfileNavigation;
import com.expedia.profile.utils.SDUIComposableCreator;
import com.expedia.profile.utils.ScreenLoaderFlowProvider;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import du3.C23268a;
import j23.AbstractC36062d;
import j23.C36070l;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import xv3.AbstractC84087k0;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: ProfileRootFragmentViewModel.kt */
@Metadata(m122959d1 = {"\u0000æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B§\u0001\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\b\b\u0001\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010%\u001a\u00020$\u0012\u0006\u0010'\u001a\u00020&\u0012\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J7\u00104\u001a\u0002032(\u00102\u001a$\b\u0001\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002000/0.0-\u0012\u0006\u0012\u0004\u0018\u0001010,¢\u0006\u0004\b4\u00105J\u0017\u00108\u001a\u0002032\b\u00107\u001a\u0004\u0018\u000106¢\u0006\u0004\b8\u00109J!\u0010=\u001a\u0002032\u0012\u0010<\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030;\u0018\u00010:¢\u0006\u0004\b=\u0010>J\u0018\u0010?\u001a\u0002032\u0006\u00107\u001a\u000206H\u0097\u0001¢\u0006\u0004\b?\u0010@R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010A\u001a\u0004\bB\u0010CR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010D\u001a\u0004\bE\u0010FR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010G\u001a\u0004\bH\u0010IR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010JR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010KR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010LR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010MR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010NR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010OR\u0014\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010PR)\u0010Q\u001a\u0014\u0012\u0010\u0012\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030;\u0018\u00010:0.8\u0006¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010TR\u001d\u0010V\u001a\b\u0012\u0004\u0012\u00020U0.8\u0006¢\u0006\f\n\u0004\bV\u0010R\u001a\u0004\bW\u0010TR\u001d\u0010Z\u001a\b\u0012\u0004\u0012\u00020Y0X8\u0006¢\u0006\f\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]R#\u0010^\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002060:0.8\u0006¢\u0006\f\n\u0004\b^\u0010R\u001a\u0004\b_\u0010TR\u001d\u0010a\u001a\b\u0012\u0004\u0012\u00020`0.8\u0006¢\u0006\f\n\u0004\ba\u0010R\u001a\u0004\bb\u0010TR\u001d\u0010c\u001a\b\u0012\u0004\u0012\u00020\b0.8\u0006¢\u0006\f\n\u0004\bc\u0010R\u001a\u0004\bd\u0010TR\u0017\u0010e\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\be\u0010D\u001a\u0004\bf\u0010FR\u001d\u0010h\u001a\b\u0012\u0004\u0012\u00020g0.8\u0006¢\u0006\f\n\u0004\bh\u0010R\u001a\u0004\bi\u0010TR\u001a\u0010m\u001a\b\u0012\u0004\u0012\u00020\u00060j8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bk\u0010l¨\u0006n"}, m122960d2 = {"Lcom/expedia/profile/fragment/ProfileRootFragmentViewModel;", "Landroidx/lifecycle/d1;", "Lcom/expedia/bookings/androidcommon/snackbar/SnackbarEventProducer;", "Lcom/expedia/profile/utils/ComposableCreator;", "Lj23/l;", "egcAdapter", "", "toolbarTitle", "", "recyclerViewSpacing", "Lcom/expedia/profile/personalinfo/EGCItemsFlowProvider;", "flowProvider", "Lcom/expedia/profile/personalinfo/EventSubscriber;", "eventSubscriber", "Lcom/expedia/bookings/data/sdui/transformer/SDUIElementConsumer;", "elementConsumer", "Lcom/expedia/profile/utils/ScreenLoaderFlowProvider;", "screenLoadFlowProvider", "Lcom/expedia/profile/personalinfo/EventHandler;", "eventHandler", "Lcom/expedia/bookings/androidcommon/snackbar/SnackbarSubject;", "snackbarSubject", "Lcom/expedia/profile/utils/PositionObserver;", "positionObserver", "Lcom/expedia/profile/utils/PositionProvider;", "positionProvider", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/profile/fragment/NavigationFlowProvider;", "navigationProvider", "Lxv3/k0;", "mainCoroutineDispatcher", "Lcom/expedia/profile/utils/SDUIComposableCreator;", "sduiCreator", "Lcom/expedia/profile/utils/AnchoredViewsFlowProvider;", "anchoredViewsFlowProvider", "Lcom/expedia/profile/utils/ActivityFlowProvider;", "activityFlowProvider", "Lcom/expedia/profile/utils/NetworkDialogFlowProvider;", "networkDialogFlowProvider", "Lcom/expedia/profile/personalinfo/GQLFragmentCollector;", "collector", "<init>", "(Lj23/l;Ljava/lang/String;ILcom/expedia/profile/personalinfo/EGCItemsFlowProvider;Lcom/expedia/profile/personalinfo/EventSubscriber;Lcom/expedia/bookings/data/sdui/transformer/SDUIElementConsumer;Lcom/expedia/profile/utils/ScreenLoaderFlowProvider;Lcom/expedia/profile/personalinfo/EventHandler;Lcom/expedia/bookings/androidcommon/snackbar/SnackbarSubject;Lcom/expedia/profile/utils/PositionObserver;Lcom/expedia/profile/utils/PositionProvider;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/profile/fragment/NavigationFlowProvider;Lxv3/k0;Lcom/expedia/profile/utils/SDUIComposableCreator;Lcom/expedia/profile/utils/AnchoredViewsFlowProvider;Lcom/expedia/profile/utils/ActivityFlowProvider;Lcom/expedia/profile/utils/NetworkDialogFlowProvider;Lcom/expedia/profile/personalinfo/GQLFragmentCollector;)V", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Law3/i;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lma/m0;", "", "call", "", "load", "(Lkotlin/jvm/functions/Function1;)V", "Lcom/expedia/bookings/data/sdui/element/SDUIElement;", ModuleResponse.JSON_PROPERTY_ELEMENT, "getData", "(Lcom/expedia/bookings/data/sdui/element/SDUIElement;)V", "", "Lj23/d;", "items", "setPosition", "(Ljava/util/List;)V", "create", "(Lcom/expedia/bookings/data/sdui/element/SDUIElement;Landroidx/compose/runtime/a;I)V", "Lj23/l;", "getEgcAdapter", "()Lj23/l;", "Ljava/lang/String;", "getToolbarTitle", "()Ljava/lang/String;", "I", "getRecyclerViewSpacing", "()I", "Lcom/expedia/profile/personalinfo/EventSubscriber;", "Lcom/expedia/bookings/data/sdui/transformer/SDUIElementConsumer;", "Lcom/expedia/profile/personalinfo/EventHandler;", "Lcom/expedia/bookings/androidcommon/snackbar/SnackbarSubject;", "Lcom/expedia/profile/utils/PositionProvider;", "Lxv3/k0;", "Lcom/expedia/profile/personalinfo/GQLFragmentCollector;", "egcItems", "Law3/i;", "getEgcItems", "()Law3/i;", "", "loadingFlow", "getLoadingFlow", "Law3/d0;", "Lcom/expedia/profile/utils/NetworkDialogState;", "showDialog", "Law3/d0;", "getShowDialog", "()Law3/d0;", "anchoredViewsFlow", "getAnchoredViewsFlow", "Lcom/expedia/profile/utils/ActivityEvent;", "activityFlow", "getActivityFlow", "positionFlow", "getPositionFlow", "toolbarIconContDesc", "getToolbarIconContDesc", "Lcom/expedia/profile/utils/ProfileNavigation;", "navigationFlow", "getNavigationFlow", "Law3/i0;", "getShowSnackbar", "()Law3/i0;", "showSnackbar", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ProfileRootFragmentViewModel extends AbstractC4086d1 implements SnackbarEventProducer, ComposableCreator {
    public static final int $stable = 8;
    private final /* synthetic */ SDUIComposableCreator $$delegate_1;

    @NotNull
    private final InterfaceC5604i<ActivityEvent> activityFlow;

    @NotNull
    private final InterfaceC5604i<List<SDUIElement>> anchoredViewsFlow;

    @NotNull
    private final GQLFragmentCollector collector;

    @NotNull
    private final C36070l egcAdapter;

    @NotNull
    private final InterfaceC5604i<List<AbstractC36062d<?>>> egcItems;

    @NotNull
    private final SDUIElementConsumer elementConsumer;

    @NotNull
    private final EventHandler eventHandler;

    @NotNull
    private final EventSubscriber eventSubscriber;

    @NotNull
    private final InterfaceC5604i<Boolean> loadingFlow;

    @NotNull
    private final AbstractC84087k0 mainCoroutineDispatcher;

    @NotNull
    private final InterfaceC5604i<ProfileNavigation> navigationFlow;

    @NotNull
    private final InterfaceC5604i<Integer> positionFlow;

    @NotNull
    private final PositionProvider positionProvider;
    private final int recyclerViewSpacing;

    @NotNull
    private final InterfaceC5595d0<NetworkDialogState> showDialog;

    @NotNull
    private final SnackbarSubject snackbarSubject;

    @NotNull
    private final String toolbarIconContDesc;

    @NotNull
    private final String toolbarTitle;

    /* compiled from: ProfileRootFragmentViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.profile.fragment.ProfileRootFragmentViewModel$getData$1", m123675f = "ProfileRootFragmentViewModel.kt", m123676l = {87}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.profile.fragment.ProfileRootFragmentViewModel$getData$1 */
    public static final class C176151 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ SDUIElement $element;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C176151(SDUIElement sDUIElement, Continuation<? super C176151> continuation) {
            super(2, continuation);
            this.$element = sDUIElement;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProfileRootFragmentViewModel.this.new C176151(this.$element, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                SDUIElementConsumer sDUIElementConsumer = ProfileRootFragmentViewModel.this.elementConsumer;
                SDUIElement sDUIElement = this.$element;
                this.label = 1;
                if (sDUIElementConsumer.handle(sDUIElement, this) == objM68194g) {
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
            return ((C176151) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public ProfileRootFragmentViewModel(@NotNull C36070l egcAdapter, @NotNull String toolbarTitle, int i14, @NotNull EGCItemsFlowProvider flowProvider, @NotNull EventSubscriber eventSubscriber, @NotNull SDUIElementConsumer elementConsumer, @NotNull ScreenLoaderFlowProvider screenLoadFlowProvider, @NotNull EventHandler eventHandler, @NotNull SnackbarSubject snackbarSubject, @NotNull PositionObserver positionObserver, @NotNull PositionProvider positionProvider, @NotNull StringSource stringSource, @NotNull NavigationFlowProvider navigationProvider, @NotNull AbstractC84087k0 mainCoroutineDispatcher, @NotNull SDUIComposableCreator sduiCreator, @NotNull AnchoredViewsFlowProvider anchoredViewsFlowProvider, @NotNull ActivityFlowProvider activityFlowProvider, @NotNull NetworkDialogFlowProvider networkDialogFlowProvider, @NotNull GQLFragmentCollector collector) {
        Intrinsics.checkNotNullParameter(egcAdapter, "egcAdapter");
        Intrinsics.checkNotNullParameter(toolbarTitle, "toolbarTitle");
        Intrinsics.checkNotNullParameter(flowProvider, "flowProvider");
        Intrinsics.checkNotNullParameter(eventSubscriber, "eventSubscriber");
        Intrinsics.checkNotNullParameter(elementConsumer, "elementConsumer");
        Intrinsics.checkNotNullParameter(screenLoadFlowProvider, "screenLoadFlowProvider");
        Intrinsics.checkNotNullParameter(eventHandler, "eventHandler");
        Intrinsics.checkNotNullParameter(snackbarSubject, "snackbarSubject");
        Intrinsics.checkNotNullParameter(positionObserver, "positionObserver");
        Intrinsics.checkNotNullParameter(positionProvider, "positionProvider");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(navigationProvider, "navigationProvider");
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(sduiCreator, "sduiCreator");
        Intrinsics.checkNotNullParameter(anchoredViewsFlowProvider, "anchoredViewsFlowProvider");
        Intrinsics.checkNotNullParameter(activityFlowProvider, "activityFlowProvider");
        Intrinsics.checkNotNullParameter(networkDialogFlowProvider, "networkDialogFlowProvider");
        Intrinsics.checkNotNullParameter(collector, "collector");
        this.$$delegate_1 = sduiCreator;
        this.egcAdapter = egcAdapter;
        this.toolbarTitle = toolbarTitle;
        this.recyclerViewSpacing = i14;
        this.eventSubscriber = eventSubscriber;
        this.elementConsumer = elementConsumer;
        this.eventHandler = eventHandler;
        this.snackbarSubject = snackbarSubject;
        this.positionProvider = positionProvider;
        this.mainCoroutineDispatcher = mainCoroutineDispatcher;
        this.collector = collector;
        this.egcItems = flowProvider.getFlow();
        this.loadingFlow = screenLoadFlowProvider.getFlow();
        this.showDialog = networkDialogFlowProvider.getFlow();
        this.anchoredViewsFlow = anchoredViewsFlowProvider.getFlow();
        this.activityFlow = activityFlowProvider.getFlow();
        this.positionFlow = positionObserver.get();
        this.toolbarIconContDesc = stringSource.fetchWithPhrase(C9671R.string.toolbar_nav_icon_close_cont_desc_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a("toolbar_title", toolbarTitle)));
        this.navigationFlow = navigationProvider.getFlow();
    }

    @Override // com.expedia.profile.utils.ComposableCreator
    public void create(@NotNull SDUIElement element, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(element, "element");
        interfaceC3048a.mo12271u(1001632473);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1001632473, i14, -1, "com.expedia.profile.fragment.ProfileRootFragmentViewModel.create (ProfileRootFragmentViewModel.kt:0)");
        }
        this.$$delegate_1.create(element, interfaceC3048a, i14 & 14);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @NotNull
    public final InterfaceC5604i<ActivityEvent> getActivityFlow() {
        return this.activityFlow;
    }

    @NotNull
    public final InterfaceC5604i<List<SDUIElement>> getAnchoredViewsFlow() {
        return this.anchoredViewsFlow;
    }

    public final void getData(SDUIElement element) {
        this.eventSubscriber.subscribeToEvents();
        if (element != null) {
            C84086k.m264625d(C4089e1.m18680a(this), this.mainCoroutineDispatcher, null, new C176151(element, null), 2, null);
        } else {
            this.eventHandler.takeEvent(new Event.Native(LoadAction.INSTANCE));
        }
    }

    @NotNull
    public final C36070l getEgcAdapter() {
        return this.egcAdapter;
    }

    @NotNull
    public final InterfaceC5604i<List<AbstractC36062d<?>>> getEgcItems() {
        return this.egcItems;
    }

    @NotNull
    public final InterfaceC5604i<Boolean> getLoadingFlow() {
        return this.loadingFlow;
    }

    @NotNull
    public final InterfaceC5604i<ProfileNavigation> getNavigationFlow() {
        return this.navigationFlow;
    }

    @NotNull
    public final InterfaceC5604i<Integer> getPositionFlow() {
        return this.positionFlow;
    }

    public final int getRecyclerViewSpacing() {
        return this.recyclerViewSpacing;
    }

    @NotNull
    public final InterfaceC5595d0<NetworkDialogState> getShowDialog() {
        return this.showDialog;
    }

    @Override // com.expedia.bookings.androidcommon.snackbar.SnackbarEventProducer
    @NotNull
    public InterfaceC5605i0<String> getShowSnackbar() {
        return this.snackbarSubject.getShowSnackbar();
    }

    @NotNull
    public final String getToolbarIconContDesc() {
        return this.toolbarIconContDesc;
    }

    @NotNull
    public final String getToolbarTitle() {
        return this.toolbarTitle;
    }

    public final void load(@NotNull Function1<? super Continuation<? super InterfaceC5604i<? extends EGResult<? extends InterfaceC46486m0>>>, ? extends Object> call) {
        Intrinsics.checkNotNullParameter(call, "call");
        this.collector.collect(call);
    }

    public final void setPosition(List<? extends AbstractC36062d<?>> items) {
        int position;
        if (items == null || (position = this.positionProvider.getPosition(items)) == -1) {
            return;
        }
        this.eventHandler.takeEvent(new Event.Native(new PositionAction(position)));
    }
}
