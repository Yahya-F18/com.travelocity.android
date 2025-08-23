package com.expedia.bookings.sdui.fullscreendialog;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.fragment.app.C4030r0;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.C4095g1;
import androidx.view.C4098h1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.analytics.AnalyticsLogger;
import com.expedia.bookings.androidcommon.dialog.FullScreenDialogFragment;
import com.expedia.bookings.androidcommon.extensions.FragmentExtensionsKt;
import com.expedia.bookings.androidcommon.util.ScreenDimensionProvider;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.data.sdui.trips.SDUITripsAction;
import com.expedia.bookings.sdui.TripsEGCItemSpacer;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.theme.AppThemeKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import j23.AbstractC36062d;
import j23.C36063e;
import j23.C36070l;
import j23.EnumC36065g;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.C33736j;
import kotlin.InterfaceC53426d3;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import nd3.EnumC54971t;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p692w4.AbstractC78835a;
import r93.AbstractC63904f;
import r93.EnumC63903e;

/* compiled from: TripsFullScreenDialogFragment.kt */
@Metadata(m122959d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ-\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0017\u0010\u0003R(\u0010\u0019\u001a\u00020\u00188\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b\u0019\u0010\u001a\u0012\u0004\b\u001f\u0010\u0003\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010!\u001a\u00020 8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010(\u001a\u00020'8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u0010/\u001a\u00020.8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001b\u0010:\u001a\u0002058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u001b\u0010@\u001a\u00020;8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?¨\u0006C²\u0006\f\u0010B\u001a\u00020A8\nX\u008a\u0084\u0002"}, m122960d2 = {"Lcom/expedia/bookings/sdui/fullscreendialog/TripsFullScreenDialogFragment;", "Lcom/expedia/bookings/androidcommon/dialog/FullScreenDialogFragment;", "<init>", "()V", "Landroidx/compose/ui/platform/ComposeView;", "composableToolbarContainer", "Lcom/expedia/bookings/sdui/fullscreendialog/TripsFullScreenDialogButton;", "dialogButton", "", "setUpComposableToolbar", "(Landroidx/compose/ui/platform/ComposeView;Lcom/expedia/bookings/sdui/fullscreendialog/TripsFullScreenDialogButton;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "Landroidx/lifecycle/g1$c;", "viewModelFactory", "Landroidx/lifecycle/g1$c;", "getViewModelFactory", "()Landroidx/lifecycle/g1$c;", "setViewModelFactory", "(Landroidx/lifecycle/g1$c;)V", "getViewModelFactory$annotations", "Lcom/expedia/bookings/analytics/AnalyticsLogger;", "analyticsLogger", "Lcom/expedia/bookings/analytics/AnalyticsLogger;", "getAnalyticsLogger", "()Lcom/expedia/bookings/analytics/AnalyticsLogger;", "setAnalyticsLogger", "(Lcom/expedia/bookings/analytics/AnalyticsLogger;)V", "Lcom/expedia/bookings/androidcommon/util/ScreenDimensionProvider;", "screenDimensionProvider", "Lcom/expedia/bookings/androidcommon/util/ScreenDimensionProvider;", "getScreenDimensionProvider", "()Lcom/expedia/bookings/androidcommon/util/ScreenDimensionProvider;", "setScreenDimensionProvider", "(Lcom/expedia/bookings/androidcommon/util/ScreenDimensionProvider;)V", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "getTnLEvaluator", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "setTnLEvaluator", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "Lcom/expedia/bookings/sdui/fullscreendialog/TripsFullScreenDialogFragmentViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/expedia/bookings/sdui/fullscreendialog/TripsFullScreenDialogFragmentViewModel;", "viewModel", "Lcom/expedia/bookings/sdui/fullscreendialog/TripsFullScreenDialogFragmentArgs;", "args$delegate", "Li7/j;", "getArgs", "()Lcom/expedia/bookings/sdui/fullscreendialog/TripsFullScreenDialogFragmentArgs;", "args", "", "showToolbar", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TripsFullScreenDialogFragment extends FullScreenDialogFragment {
    public static final int $stable = 8;
    public AnalyticsLogger analyticsLogger;

    /* renamed from: args$delegate, reason: from kotlin metadata */
    @NotNull
    private final C33736j args;
    public ScreenDimensionProvider screenDimensionProvider;
    public TnLEvaluator tnLEvaluator;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;
    public C4095g1.c viewModelFactory;

    /* compiled from: TripsFullScreenDialogFragment.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.bookings.sdui.fullscreendialog.TripsFullScreenDialogFragment$onViewCreated$3 */
    public /* synthetic */ class C123123 extends FunctionReferenceImpl implements Function1<List<AbstractC36062d<?>>, Unit> {
        public C123123(Object obj) {
            super(1, obj, C36070l.class, "submitList", "submitList(Ljava/util/List;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC36062d<?>> list) {
            invoke2(list);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(List<AbstractC36062d<?>> list) {
            ((C36070l) this.receiver).submitList(list);
        }
    }

    public TripsFullScreenDialogFragment() {
        Function0 function0 = new Function0() { // from class: com.expedia.bookings.sdui.fullscreendialog.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f49043d.getViewModelFactory();
            }
        };
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.expedia.bookings.sdui.fullscreendialog.TripsFullScreenDialogFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Fragment invoke() {
                return this;
            }
        };
        final Lazy lazyM122955a = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159891f, new Function0<InterfaceC4101i1>() { // from class: com.expedia.bookings.sdui.fullscreendialog.TripsFullScreenDialogFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final InterfaceC4101i1 invoke() {
                return (InterfaceC4101i1) function02.invoke();
            }
        });
        final Function0 function03 = null;
        this.viewModel = C4030r0.m18440b(this, Reflection.m123839c(TripsFullScreenDialogFragmentViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.bookings.sdui.fullscreendialog.TripsFullScreenDialogFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4098h1 invoke() {
                C4098h1 viewModelStore = C4030r0.m18441c(lazyM122955a).getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "owner.viewModelStore");
                return viewModelStore;
            }
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.bookings.sdui.fullscreendialog.TripsFullScreenDialogFragment$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC78835a invoke() {
                AbstractC78835a abstractC78835a;
                Function0 function04 = function03;
                if (function04 != null && (abstractC78835a = (AbstractC78835a) function04.invoke()) != null) {
                    return abstractC78835a;
                }
                InterfaceC4101i1 interfaceC4101i1M18441c = C4030r0.m18441c(lazyM122955a);
                InterfaceC4121o interfaceC4121o = interfaceC4101i1M18441c instanceof InterfaceC4121o ? (InterfaceC4121o) interfaceC4101i1M18441c : null;
                AbstractC78835a defaultViewModelCreationExtras = interfaceC4121o != null ? interfaceC4121o.getDefaultViewModelCreationExtras() : null;
                return defaultViewModelCreationExtras == null ? AbstractC78835a.a.f323498b : defaultViewModelCreationExtras;
            }
        }, function0);
        this.args = new C33736j(Reflection.m123839c(TripsFullScreenDialogFragmentArgs.class), new Function0<Bundle>() { // from class: com.expedia.bookings.sdui.fullscreendialog.TripsFullScreenDialogFragment$special$$inlined$navArgs$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Bundle invoke() {
                Bundle arguments = this.getArguments();
                if (arguments != null) {
                    return arguments;
                }
                throw new IllegalStateException("Fragment " + this + " has null arguments");
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final TripsFullScreenDialogFragmentArgs getArgs() {
        return (TripsFullScreenDialogFragmentArgs) this.args.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TripsFullScreenDialogFragmentViewModel getViewModel() {
        return (TripsFullScreenDialogFragmentViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$2(View view, TripsFullScreenDialogFragment tripsFullScreenDialogFragment, TripsFullScreenDialogButton tripsFullScreenDialogButton) {
        ComposeView composeView = (ComposeView) view.findViewById(C9867R.id.compose_toolbar_container);
        Intrinsics.m123812g(composeView);
        Intrinsics.m123812g(tripsFullScreenDialogButton);
        tripsFullScreenDialogFragment.setUpComposableToolbar(composeView, tripsFullScreenDialogButton);
        return Unit.f159932a;
    }

    private final void setUpComposableToolbar(ComposeView composableToolbarContainer, final TripsFullScreenDialogButton dialogButton) {
        composableToolbarContainer.setVisibility(0);
        composableToolbarContainer.setContent(C76975c.m241306c(1247607308, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.sdui.fullscreendialog.TripsFullScreenDialogFragment$setUpComposableToolbar$1$1

            /* compiled from: TripsFullScreenDialogFragment.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.sdui.fullscreendialog.TripsFullScreenDialogFragment$setUpComposableToolbar$1$1$1 */
            public static final class C123131 implements Function2<InterfaceC3048a, Integer, Unit> {
                final /* synthetic */ TripsFullScreenDialogButton $dialogButton;
                final /* synthetic */ TripsFullScreenDialogFragment this$0;

                public C123131(TripsFullScreenDialogButton tripsFullScreenDialogButton, TripsFullScreenDialogFragment tripsFullScreenDialogFragment) {
                    this.$dialogButton = tripsFullScreenDialogButton;
                    this.this$0 = tripsFullScreenDialogFragment;
                }

                private static final boolean invoke$lambda$1(InterfaceC53426d3<Boolean> interfaceC53426d3) {
                    return interfaceC53426d3.getValue().booleanValue();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$5$lambda$4(TripsFullScreenDialogButton tripsFullScreenDialogButton, TripsFullScreenDialogFragment tripsFullScreenDialogFragment) {
                    SDUITripsAction action = tripsFullScreenDialogButton.getAction();
                    if (action != null && (action instanceof SDUITripsAction.CloseDialogAction)) {
                        AnalyticsLogger.DefaultImpls.logEvent$default(tripsFullScreenDialogFragment.getAnalyticsLogger(), ((SDUITripsAction.CloseDialogAction) action).getAnalytics(), null, 2, null);
                        tripsFullScreenDialogFragment.dismiss();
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
                        C3049b.m12472S(-1397392959, i14, -1, "com.expedia.bookings.sdui.fullscreendialog.TripsFullScreenDialogFragment.setUpComposableToolbar.<anonymous>.<anonymous>.<anonymous> (TripsFullScreenDialogFragment.kt:100)");
                    }
                    interfaceC3048a.mo12271u(911042449);
                    TripsFullScreenDialogFragment tripsFullScreenDialogFragment = this.this$0;
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                    if (objMo12199O == companion.m12453a()) {
                        objMo12199O = tripsFullScreenDialogFragment.getViewModel().getShowToolbarTitle();
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    InterfaceC53426d3 interfaceC53426d3 = (InterfaceC53426d3) objMo12199O;
                    interfaceC3048a.mo12262r();
                    AbstractC63904f.a aVar = new AbstractC63904f.a(EnumC63903e.f254813e);
                    DrawableResource.ResIdHolder icon = this.$dialogButton.getIcon();
                    EnumC54971t enumC54971t = (icon == null || icon.getId() != C18515R.drawable.icon__arrow_back) ? EnumC54971t.f217476f : EnumC54971t.f217475e;
                    DrawableResource.ResIdHolder icon2 = this.$dialogButton.getIcon();
                    String contentDescription = icon2 != null ? icon2.getContentDescription() : null;
                    String pageTitle = invoke$lambda$1(interfaceC53426d3) ? this.this$0.getViewModel().getPageTitle() : null;
                    Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48469t5(interfaceC3048a, C18518c.f60318b), 7, null);
                    interfaceC3048a.mo12271u(911058678);
                    boolean zMo12203Q = interfaceC3048a.mo12203Q(this.$dialogButton) | interfaceC3048a.mo12203Q(this.this$0);
                    final TripsFullScreenDialogButton tripsFullScreenDialogButton = this.$dialogButton;
                    final TripsFullScreenDialogFragment tripsFullScreenDialogFragment2 = this.this$0;
                    Object objMo12199O2 = interfaceC3048a.mo12199O();
                    if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                        objMo12199O2 = 
                        /*  JADX ERROR: Method code generation error
                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x00c2: CONSTRUCTOR (r9v1 'objMo12199O2' java.lang.Object) = 
                              (r7v2 'tripsFullScreenDialogButton' com.expedia.bookings.sdui.fullscreendialog.TripsFullScreenDialogButton A[DONT_INLINE])
                              (r0v1 'tripsFullScreenDialogFragment2' com.expedia.bookings.sdui.fullscreendialog.TripsFullScreenDialogFragment A[DONT_INLINE])
                             A[MD:(com.expedia.bookings.sdui.fullscreendialog.TripsFullScreenDialogButton, com.expedia.bookings.sdui.fullscreendialog.TripsFullScreenDialogFragment):void (m)] (LINE:20) call: com.expedia.bookings.sdui.fullscreendialog.c.<init>(com.expedia.bookings.sdui.fullscreendialog.TripsFullScreenDialogButton, com.expedia.bookings.sdui.fullscreendialog.TripsFullScreenDialogFragment):void type: CONSTRUCTOR in method: com.expedia.bookings.sdui.fullscreendialog.TripsFullScreenDialogFragment$setUpComposableToolbar$1$1.1.invoke(androidx.compose.runtime.a, int):void, file: classes3.dex
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:298)
                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:277)
                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:410)
                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.expedia.bookings.sdui.fullscreendialog.c, state: NOT_LOADED
                            	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:304)
                            	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                            	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                            	... 25 more
                            */
                        /*
                            Method dump skipped, instructions count: 234
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.sdui.fullscreendialog.TripsFullScreenDialogFragment$setUpComposableToolbar$1$1.C123131.invoke(androidx.compose.runtime.a, int):void");
                    }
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
                        C3049b.m12472S(1247607308, i14, -1, "com.expedia.bookings.sdui.fullscreendialog.TripsFullScreenDialogFragment.setUpComposableToolbar.<anonymous>.<anonymous> (TripsFullScreenDialogFragment.kt:99)");
                    }
                    AppThemeKt.AppTheme(C76975c.m241308e(-1397392959, true, new C123131(dialogButton, this), interfaceC3048a, 54), interfaceC3048a, 6);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }));
        }

        @NotNull
        public final AnalyticsLogger getAnalyticsLogger() {
            AnalyticsLogger analyticsLogger = this.analyticsLogger;
            if (analyticsLogger != null) {
                return analyticsLogger;
            }
            Intrinsics.m123828w("analyticsLogger");
            return null;
        }

        @NotNull
        public final ScreenDimensionProvider getScreenDimensionProvider() {
            ScreenDimensionProvider screenDimensionProvider = this.screenDimensionProvider;
            if (screenDimensionProvider != null) {
                return screenDimensionProvider;
            }
            Intrinsics.m123828w("screenDimensionProvider");
            return null;
        }

        @NotNull
        public final TnLEvaluator getTnLEvaluator() {
            TnLEvaluator tnLEvaluator = this.tnLEvaluator;
            if (tnLEvaluator != null) {
                return tnLEvaluator;
            }
            Intrinsics.m123828w("tnLEvaluator");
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
            return inflater.inflate(C9867R.layout.trips_full_screen_dialog_fragment, container, false);
        }

        @Override // androidx.fragment.app.Fragment
        public void onResume() {
            super.onResume();
            FragmentExtensionsKt.addNavigateUpOnBackPressedCallback(this);
        }

        @Override // androidx.fragment.app.Fragment
        public void onViewCreated(@NotNull final View view, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(view, "view");
            getViewModel().setDialogJson(getArgs().getJson());
            final LinearLayoutManager linearLayoutManager = new LinearLayoutManager(requireContext());
            final C36070l c36070l = new C36070l(null, null, 3, null);
            RecyclerView recyclerView = (RecyclerView) view.findViewById(C9867R.id.full_screen_dialog_recyclerview);
            recyclerView.setLayoutManager(linearLayoutManager);
            recyclerView.setAdapter(c36070l);
            Resources resources = recyclerView.getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            recyclerView.addItemDecoration(new C36063e(new TripsEGCItemSpacer(resources, getScreenDimensionProvider(), null, null, null, false, 60, null)));
            recyclerView.addOnScrollListener(new RecyclerView.AbstractC4683u() { // from class: com.expedia.bookings.sdui.fullscreendialog.TripsFullScreenDialogFragment$onViewCreated$1$1
                @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4683u
                public void onScrollStateChanged(RecyclerView recyclerView2, int newState) {
                    Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                    if (linearLayoutManager.getItemCount() > 0) {
                        int iOrdinal = EnumC36065g.f138290N0.ordinal();
                        Iterable intRange = new IntRange(linearLayoutManager.findFirstVisibleItemPosition(), linearLayoutManager.findLastVisibleItemPosition());
                        C36070l c36070l2 = c36070l;
                        boolean z14 = false;
                        if (!(intRange instanceof Collection) || !((Collection) intRange).isEmpty()) {
                            Iterator it = intRange.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                } else if (c36070l2.getItemViewType(((IntIterator) it).nextInt()) == iOrdinal) {
                                    z14 = true;
                                    break;
                                }
                            }
                        }
                        this.getViewModel().setToolbarTitleVisibility(!z14);
                    }
                }
            });
            getViewModel().getTopNavButton().m18669j(getViewLifecycleOwner(), new TripsFullScreenDialogFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.expedia.bookings.sdui.fullscreendialog.b
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return TripsFullScreenDialogFragment.onViewCreated$lambda$2(view, this, (TripsFullScreenDialogButton) obj);
                }
            }));
            getViewModel().getListItems().m18669j(getViewLifecycleOwner(), new TripsFullScreenDialogFragment$sam$androidx_lifecycle_Observer$0(new C123123(c36070l)));
        }

        public final void setAnalyticsLogger(@NotNull AnalyticsLogger analyticsLogger) {
            Intrinsics.checkNotNullParameter(analyticsLogger, "<set-?>");
            this.analyticsLogger = analyticsLogger;
        }

        public final void setScreenDimensionProvider(@NotNull ScreenDimensionProvider screenDimensionProvider) {
            Intrinsics.checkNotNullParameter(screenDimensionProvider, "<set-?>");
            this.screenDimensionProvider = screenDimensionProvider;
        }

        public final void setTnLEvaluator(@NotNull TnLEvaluator tnLEvaluator) {
            Intrinsics.checkNotNullParameter(tnLEvaluator, "<set-?>");
            this.tnLEvaluator = tnLEvaluator;
        }

        public final void setViewModelFactory(@NotNull C4095g1.c cVar) {
            Intrinsics.checkNotNullParameter(cVar, "<set-?>");
            this.viewModelFactory = cVar;
        }

        public static /* synthetic */ void getViewModelFactory$annotations() {
        }
    }
