package com.expedia.profile.fragment;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5605i0;
import com.expedia.bookings.androidcommon.snackbar.SnackbarEventProducer;
import com.expedia.bookings.androidcommon.snackbar.SnackbarSubject;
import com.expedia.bookings.data.sdui.element.SDUIElement;
import com.expedia.bookings.data.sdui.transformer.SDUIElementConsumer;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookingservicing.common.tracking.TrackingConstantsKt;
import com.expedia.profile.personalinfo.EGCItemsFlowProvider;
import com.expedia.profile.personalinfo.EventSubscriber;
import com.expedia.profile.personalinfo.GQLFragmentCollector;
import com.expedia.profile.utils.ActivityEvent;
import com.expedia.profile.utils.ActivityFlowProvider;
import com.expedia.profile.utils.AnchoredViewsFlowProvider;
import com.expedia.profile.utils.ComposableCreator;
import com.expedia.profile.utils.NetworkDialogFlowProvider;
import com.expedia.profile.utils.NetworkDialogState;
import com.expedia.profile.utils.ProfileNavigation;
import com.expedia.profile.utils.SDUIComposableCreator;
import com.expedia.profile.utils.SDUiDialogFlowProvider;
import com.expedia.profile.utils.ScreenLoaderFlowProvider;
import com.expedia.profile.utils.ToolbarOptions;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import du3.C23268a;
import j23.AbstractC36062d;
import j23.C36070l;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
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
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: ProfileFragmentViewModel.kt */
@Metadata(m122959d1 = {"\u0000â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0097\u0001\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0001\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0001\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J\u0017\u0010+\u001a\u00020*2\b\u0010)\u001a\u0004\u0018\u00010(¢\u0006\u0004\b+\u0010,J7\u00104\u001a\u00020*2(\u00103\u001a$\b\u0001\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u000201000/0.\u0012\u0006\u0012\u0004\u0018\u0001020-¢\u0006\u0004\b4\u00105J\u0018\u00106\u001a\u00020*2\u0006\u0010)\u001a\u00020(H\u0097\u0001¢\u0006\u0004\b6\u00107R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u00108\u001a\u0004\b9\u0010:R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010;\u001a\u0004\b<\u0010=R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010>R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010?R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010@R\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010A\u001a\u0004\bB\u0010CR\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010D\u001a\u0004\bE\u0010FR\u0014\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010GR\u001d\u0010I\u001a\b\u0012\u0004\u0012\u00020H0/8\u0006¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR)\u0010O\u001a\u0014\u0012\u0010\u0012\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030N\u0018\u00010M0/8\u0006¢\u0006\f\n\u0004\bO\u0010J\u001a\u0004\bP\u0010LR\u001d\u0010R\u001a\b\u0012\u0004\u0012\u00020Q0/8\u0006¢\u0006\f\n\u0004\bR\u0010J\u001a\u0004\bS\u0010LR\u001d\u0010V\u001a\b\u0012\u0004\u0012\u00020U0T8\u0006¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010YR#\u0010Z\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0M0/8\u0006¢\u0006\f\n\u0004\bZ\u0010J\u001a\u0004\b[\u0010LR\u001d\u0010\\\u001a\b\u0012\u0004\u0012\u00020(0/8\u0006¢\u0006\f\n\u0004\b\\\u0010J\u001a\u0004\b]\u0010LR\u001d\u0010_\u001a\b\u0012\u0004\u0012\u00020^0/8\u0006¢\u0006\f\n\u0004\b_\u0010J\u001a\u0004\b`\u0010LR\u0018\u0010b\u001a\u0004\u0018\u00010a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u001a\u0010g\u001a\b\u0012\u0004\u0012\u00020\u00140d8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\be\u0010f¨\u0006h"}, m122960d2 = {"Lcom/expedia/profile/fragment/ProfileFragmentViewModel;", "Lcom/expedia/bookings/androidcommon/snackbar/SnackbarEventProducer;", "Lcom/expedia/profile/utils/ComposableCreator;", "Landroidx/lifecycle/d1;", "Lj23/l;", "egcAdapter", "", "recyclerViewSpacing", "Lcom/expedia/profile/personalinfo/EGCItemsFlowProvider;", "flowProvider", "Lcom/expedia/profile/personalinfo/EventSubscriber;", "eventSubscriber", "Lcom/expedia/profile/utils/ScreenLoaderFlowProvider;", "screenLoadFlowProvider", "Lcom/expedia/bookings/androidcommon/snackbar/SnackbarSubject;", "snackbarSubject", "Lcom/expedia/bookings/data/sdui/transformer/SDUIElementConsumer;", "contentConsumer", "Lxv3/k0;", "mainCoroutineDispatcher", "", "toolbarTitle", "Lcom/expedia/profile/fragment/NavigationFlowProvider;", "navigationProvider", "Lcom/expedia/profile/utils/ToolbarOptions;", "toolbarOptions", "Lcom/expedia/profile/utils/SDUIComposableCreator;", "sduiCreator", "Lcom/expedia/profile/utils/AnchoredViewsFlowProvider;", "anchoredViewsFlowProvider", "Lcom/expedia/profile/utils/NetworkDialogFlowProvider;", "networkDialogFlowProvider", "Lcom/expedia/profile/utils/SDUiDialogFlowProvider;", "sdUiDialogFlowProvider", "Lcom/expedia/profile/personalinfo/GQLFragmentCollector;", "collector", "Lcom/expedia/profile/utils/ActivityFlowProvider;", "activityFlowProvider", "<init>", "(Lj23/l;ILcom/expedia/profile/personalinfo/EGCItemsFlowProvider;Lcom/expedia/profile/personalinfo/EventSubscriber;Lcom/expedia/profile/utils/ScreenLoaderFlowProvider;Lcom/expedia/bookings/androidcommon/snackbar/SnackbarSubject;Lcom/expedia/bookings/data/sdui/transformer/SDUIElementConsumer;Lxv3/k0;Ljava/lang/String;Lcom/expedia/profile/fragment/NavigationFlowProvider;Lcom/expedia/profile/utils/ToolbarOptions;Lcom/expedia/profile/utils/SDUIComposableCreator;Lcom/expedia/profile/utils/AnchoredViewsFlowProvider;Lcom/expedia/profile/utils/NetworkDialogFlowProvider;Lcom/expedia/profile/utils/SDUiDialogFlowProvider;Lcom/expedia/profile/personalinfo/GQLFragmentCollector;Lcom/expedia/profile/utils/ActivityFlowProvider;)V", "Lcom/expedia/bookings/data/sdui/element/SDUIElement;", ModuleResponse.JSON_PROPERTY_ELEMENT, "", "setupContent", "(Lcom/expedia/bookings/data/sdui/element/SDUIElement;)V", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Law3/i;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lma/m0;", "", "call", "load", "(Lkotlin/jvm/functions/Function1;)V", "create", "(Lcom/expedia/bookings/data/sdui/element/SDUIElement;Landroidx/compose/runtime/a;I)V", "Lj23/l;", "getEgcAdapter", "()Lj23/l;", "I", "getRecyclerViewSpacing", "()I", "Lcom/expedia/profile/personalinfo/EventSubscriber;", "Lcom/expedia/bookings/data/sdui/transformer/SDUIElementConsumer;", "Lxv3/k0;", "Ljava/lang/String;", "getToolbarTitle", "()Ljava/lang/String;", "Lcom/expedia/profile/utils/ToolbarOptions;", "getToolbarOptions", "()Lcom/expedia/profile/utils/ToolbarOptions;", "Lcom/expedia/profile/personalinfo/GQLFragmentCollector;", "Lcom/expedia/profile/utils/ProfileNavigation;", "navigationFlow", "Law3/i;", "getNavigationFlow", "()Law3/i;", "", "Lj23/d;", "egcItems", "getEgcItems", "", "loadingFlow", "getLoadingFlow", "Law3/d0;", "Lcom/expedia/profile/utils/NetworkDialogState;", "showDialog", "Law3/d0;", "getShowDialog", "()Law3/d0;", "anchoredViewsFlow", "getAnchoredViewsFlow", "sdUiDialogFlow", "getSdUiDialogFlow", "Lcom/expedia/profile/utils/ActivityEvent;", "activityFlow", "getActivityFlow", "Lxv3/b2;", "job", "Lxv3/b2;", "Law3/i0;", "getShowSnackbar", "()Law3/i0;", "showSnackbar", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ProfileFragmentViewModel extends AbstractC4086d1 implements SnackbarEventProducer, ComposableCreator {
    public static final int $stable = 8;
    private final /* synthetic */ SnackbarSubject $$delegate_0;
    private final /* synthetic */ SDUIComposableCreator $$delegate_1;

    @NotNull
    private final InterfaceC5604i<ActivityEvent> activityFlow;

    @NotNull
    private final InterfaceC5604i<List<SDUIElement>> anchoredViewsFlow;

    @NotNull
    private final GQLFragmentCollector collector;

    @NotNull
    private final SDUIElementConsumer contentConsumer;

    @NotNull
    private final C36070l egcAdapter;

    @NotNull
    private final InterfaceC5604i<List<AbstractC36062d<?>>> egcItems;

    @NotNull
    private final EventSubscriber eventSubscriber;
    private InterfaceC84046b2 job;

    @NotNull
    private final InterfaceC5604i<Boolean> loadingFlow;

    @NotNull
    private final AbstractC84087k0 mainCoroutineDispatcher;

    @NotNull
    private final InterfaceC5604i<ProfileNavigation> navigationFlow;
    private final int recyclerViewSpacing;

    @NotNull
    private final InterfaceC5604i<SDUIElement> sdUiDialogFlow;

    @NotNull
    private final InterfaceC5595d0<NetworkDialogState> showDialog;

    @NotNull
    private final ToolbarOptions toolbarOptions;

    @NotNull
    private final String toolbarTitle;

    /* compiled from: ProfileFragmentViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.profile.fragment.ProfileFragmentViewModel$setupContent$1", m123675f = "ProfileFragmentViewModel.kt", m123676l = {TrackingConstantsKt.BOOKING_SERVICING_CANCEL_SCREEN_CONFIRM_FUNNEL_LOC_FLIGHT}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.profile.fragment.ProfileFragmentViewModel$setupContent$1 */
    public static final class C175981 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ SDUIElement $element;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C175981(SDUIElement sDUIElement, Continuation<? super C175981> continuation) {
            super(2, continuation);
            this.$element = sDUIElement;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProfileFragmentViewModel.this.new C175981(this.$element, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                SDUIElementConsumer sDUIElementConsumer = ProfileFragmentViewModel.this.contentConsumer;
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
            return ((C175981) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public ProfileFragmentViewModel(@NotNull C36070l egcAdapter, int i14, @NotNull EGCItemsFlowProvider flowProvider, @NotNull EventSubscriber eventSubscriber, @NotNull ScreenLoaderFlowProvider screenLoadFlowProvider, @NotNull SnackbarSubject snackbarSubject, @NotNull SDUIElementConsumer contentConsumer, @NotNull AbstractC84087k0 mainCoroutineDispatcher, @NotNull String toolbarTitle, @NotNull NavigationFlowProvider navigationProvider, @NotNull ToolbarOptions toolbarOptions, @NotNull SDUIComposableCreator sduiCreator, @NotNull AnchoredViewsFlowProvider anchoredViewsFlowProvider, @NotNull NetworkDialogFlowProvider networkDialogFlowProvider, @NotNull SDUiDialogFlowProvider sdUiDialogFlowProvider, @NotNull GQLFragmentCollector collector, @NotNull ActivityFlowProvider activityFlowProvider) {
        Intrinsics.checkNotNullParameter(egcAdapter, "egcAdapter");
        Intrinsics.checkNotNullParameter(flowProvider, "flowProvider");
        Intrinsics.checkNotNullParameter(eventSubscriber, "eventSubscriber");
        Intrinsics.checkNotNullParameter(screenLoadFlowProvider, "screenLoadFlowProvider");
        Intrinsics.checkNotNullParameter(snackbarSubject, "snackbarSubject");
        Intrinsics.checkNotNullParameter(contentConsumer, "contentConsumer");
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(toolbarTitle, "toolbarTitle");
        Intrinsics.checkNotNullParameter(navigationProvider, "navigationProvider");
        Intrinsics.checkNotNullParameter(toolbarOptions, "toolbarOptions");
        Intrinsics.checkNotNullParameter(sduiCreator, "sduiCreator");
        Intrinsics.checkNotNullParameter(anchoredViewsFlowProvider, "anchoredViewsFlowProvider");
        Intrinsics.checkNotNullParameter(networkDialogFlowProvider, "networkDialogFlowProvider");
        Intrinsics.checkNotNullParameter(sdUiDialogFlowProvider, "sdUiDialogFlowProvider");
        Intrinsics.checkNotNullParameter(collector, "collector");
        Intrinsics.checkNotNullParameter(activityFlowProvider, "activityFlowProvider");
        this.$$delegate_0 = snackbarSubject;
        this.$$delegate_1 = sduiCreator;
        this.egcAdapter = egcAdapter;
        this.recyclerViewSpacing = i14;
        this.eventSubscriber = eventSubscriber;
        this.contentConsumer = contentConsumer;
        this.mainCoroutineDispatcher = mainCoroutineDispatcher;
        this.toolbarTitle = toolbarTitle;
        this.toolbarOptions = toolbarOptions;
        this.collector = collector;
        this.navigationFlow = navigationProvider.getFlow();
        this.egcItems = flowProvider.getFlow();
        this.loadingFlow = screenLoadFlowProvider.getFlow();
        this.showDialog = networkDialogFlowProvider.getFlow();
        this.anchoredViewsFlow = anchoredViewsFlowProvider.getFlow();
        this.sdUiDialogFlow = sdUiDialogFlowProvider.getFlow();
        this.activityFlow = activityFlowProvider.getFlow();
    }

    @Override // com.expedia.profile.utils.ComposableCreator
    public void create(@NotNull SDUIElement element, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(element, "element");
        interfaceC3048a.mo12271u(-1883602791);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1883602791, i14, -1, "com.expedia.profile.fragment.ProfileFragmentViewModel.create (ProfileFragmentViewModel.kt:0)");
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

    public final int getRecyclerViewSpacing() {
        return this.recyclerViewSpacing;
    }

    @NotNull
    public final InterfaceC5604i<SDUIElement> getSdUiDialogFlow() {
        return this.sdUiDialogFlow;
    }

    @NotNull
    public final InterfaceC5595d0<NetworkDialogState> getShowDialog() {
        return this.showDialog;
    }

    @Override // com.expedia.bookings.androidcommon.snackbar.SnackbarEventProducer
    @NotNull
    public InterfaceC5605i0<String> getShowSnackbar() {
        return this.$$delegate_0.getShowSnackbar();
    }

    @NotNull
    public final ToolbarOptions getToolbarOptions() {
        return this.toolbarOptions;
    }

    @NotNull
    public final String getToolbarTitle() {
        return this.toolbarTitle;
    }

    public final void load(@NotNull Function1<? super Continuation<? super InterfaceC5604i<? extends EGResult<? extends InterfaceC46486m0>>>, ? extends Object> call) {
        Intrinsics.checkNotNullParameter(call, "call");
        this.collector.collect(call);
    }

    public final void setupContent(SDUIElement element) {
        this.eventSubscriber.subscribeToEvents();
        if (element != null) {
            InterfaceC84046b2 interfaceC84046b2 = this.job;
            if (interfaceC84046b2 != null) {
                InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
            }
            this.job = C84086k.m264625d(C4089e1.m18680a(this), this.mainCoroutineDispatcher, null, new C175981(element, null), 2, null);
        }
    }
}
