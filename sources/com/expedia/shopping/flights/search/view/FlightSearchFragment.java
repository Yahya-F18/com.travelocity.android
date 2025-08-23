package com.expedia.shopping.flights.search.view;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.C2003e2;
import androidx.compose.foundation.layout.C2007f2;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2064y1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.view.AbstractC1524s;
import androidx.view.AbstractC4126q;
import androidx.view.C1525t;
import androidx.view.C1527v;
import androidx.view.C4095g1;
import androidx.view.C4105k;
import androidx.view.C4151y;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4149x;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.data.C10185Db;
import com.expedia.bookings.androidcommon.navigation.DeepLinkIntentFactory;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import com.expedia.bookings.data.Codes;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.utils.navigation.PackageNavUtils;
import com.expedia.flights.search.hydration.presentation.viewmodel.FlightSearchCacheHydrationViewModel;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.flights.shared.navigation.FlightsNavigationSourceKt;
import com.expedia.flights.shared.viewModel.FlightViewModelFactory;
import com.expedia.legacy.data.FlightResultsMapperImpl;
import com.expedia.search.utils.SearchToolsLogger;
import com.expedia.shopping.flights.fragments.NavHost;
import com.expedia.shopping.flights.search.FlightSearchFragmentDependencySource;
import com.expedia.shopping.flights.search.p146vm.FlightSearchEffect;
import com.expedia.shopping.flights.search.p146vm.FlightSearchFragmentViewModel;
import com.expedia.shopping.flights.search.p146vm.FlightSearchViewModel;
import com.expediagroup.egds.tokens.C18515R;
import com.p063eg.shareduicomponents.destination.C9142R;
import com.p063eg.shareduicomponents.searchtools.forms.flights.model.FullScreenMode;
import du3.C23268a;
import kotlin.C33747p;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import md0.FlightSearchCriteriaInput;
import nd3.EnumC54971t;
import org.jetbrains.annotations.NotNull;
import p607t1.C71323b;
import p658v0.C76975c;
import p727x4.C81550a;
import qo2.AbstractC62778b;
import qo2.C62786d1;
import vt3.C78333c;
import xs3.InterfaceC83962c;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import zs3.InterfaceC88517g;

/* compiled from: FlightSearchFragment.kt */
@Metadata(m122959d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J5\u0010\u0018\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00040\u00132\u0006\u0010\u0017\u001a\u00020\u0016H\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001a\u0010\u0003J+\u0010!\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0004H\u0016¢\u0006\u0004\b#\u0010\u0003J\u0017\u0010&\u001a\u00020\u00042\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0004H\u0016¢\u0006\u0004\b(\u0010\u0003R\"\u0010*\u001a\u00020)8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00101\u001a\u0002008\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u00108\u001a\u0002078\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\"\u0010?\u001a\u00020>8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\"\u0010F\u001a\u00020E8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u0016\u0010L\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR&\u0010O\u001a\b\u0012\u0004\u0012\u00020\u00060N8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bO\u0010P\u0012\u0004\bS\u0010\u0003\u001a\u0004\bQ\u0010RR!\u0010Z\u001a\u00020T8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\bU\u0010V\u0012\u0004\bY\u0010\u0003\u001a\u0004\bW\u0010XR!\u0010`\u001a\u00020[8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\\\u0010V\u0012\u0004\b_\u0010\u0003\u001a\u0004\b]\u0010^R\u0018\u0010b\u001a\u0004\u0018\u00010a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\"\u0010d\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bd\u0010M\u001a\u0004\be\u0010f\"\u0004\bg\u0010\tR\"\u0010h\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bh\u0010M\u001a\u0004\bi\u0010f\"\u0004\bj\u0010\t¨\u0006k"}, m122960d2 = {"Lcom/expedia/shopping/flights/search/view/FlightSearchFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "", "initObservers", "", "shouldNavigateToOverview", "observeShouldNavigateToOverview", "(Z)V", "", GrowthMobileProviderImpl.MESSAGE, "showDebugToast", "(Ljava/lang/String;)V", "Landroid/view/View;", "createComposeFlightSearchForm", "()Landroid/view/View;", "Lmd0/uy0;", "searchCriteria", "Lkotlin/Function1;", "Lqo2/b;", "formAction", "Lcom/expedia/search/utils/SearchToolsLogger;", "logger", "SharedUiFlightSearchForm", "(Lmd0/uy0;Lkotlin/jvm/functions/Function1;Lcom/expedia/search/utils/SearchToolsLogger;Landroidx/compose/runtime/a;I)V", "onResume", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onDestroyView", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "onDestroy", "Lcom/expedia/flights/shared/viewModel/FlightViewModelFactory;", "viewModelFactory", "Lcom/expedia/flights/shared/viewModel/FlightViewModelFactory;", "getViewModelFactory", "()Lcom/expedia/flights/shared/viewModel/FlightViewModelFactory;", "setViewModelFactory", "(Lcom/expedia/flights/shared/viewModel/FlightViewModelFactory;)V", "Lcom/expedia/shopping/flights/search/FlightSearchFragmentDependencySource;", "flightSearchFragmentDependencySource", "Lcom/expedia/shopping/flights/search/FlightSearchFragmentDependencySource;", "getFlightSearchFragmentDependencySource", "()Lcom/expedia/shopping/flights/search/FlightSearchFragmentDependencySource;", "setFlightSearchFragmentDependencySource", "(Lcom/expedia/shopping/flights/search/FlightSearchFragmentDependencySource;)V", "Lcom/expedia/bookings/androidcommon/navigation/DeepLinkIntentFactory;", "deepLinkIntentFactory", "Lcom/expedia/bookings/androidcommon/navigation/DeepLinkIntentFactory;", "getDeepLinkIntentFactory", "()Lcom/expedia/bookings/androidcommon/navigation/DeepLinkIntentFactory;", "setDeepLinkIntentFactory", "(Lcom/expedia/bookings/androidcommon/navigation/DeepLinkIntentFactory;)V", "Lcom/expedia/bookings/utils/navigation/PackageNavUtils;", "packageNavUtils", "Lcom/expedia/bookings/utils/navigation/PackageNavUtils;", "getPackageNavUtils", "()Lcom/expedia/bookings/utils/navigation/PackageNavUtils;", "setPackageNavUtils", "(Lcom/expedia/bookings/utils/navigation/PackageNavUtils;)V", "Lcom/expedia/shopping/flights/fragments/NavHost;", "navHostFragment", "Lcom/expedia/shopping/flights/fragments/NavHost;", "getNavHostFragment", "()Lcom/expedia/shopping/flights/fragments/NavHost;", "setNavHostFragment", "(Lcom/expedia/shopping/flights/fragments/NavHost;)V", "searchParamsHandled", "Z", "Ln0/i1;", "updateSearchCriteria", "Ln0/i1;", "getUpdateSearchCriteria", "()Ln0/i1;", "getUpdateSearchCriteria$annotations", "Lcom/expedia/flights/search/hydration/presentation/viewmodel/FlightSearchCacheHydrationViewModel;", "cacheHydrationViewModel$delegate", "Lkotlin/Lazy;", "getCacheHydrationViewModel", "()Lcom/expedia/flights/search/hydration/presentation/viewmodel/FlightSearchCacheHydrationViewModel;", "getCacheHydrationViewModel$annotations", "cacheHydrationViewModel", "Lcom/expedia/shopping/flights/search/vm/FlightSearchFragmentViewModel;", "flightSearchFragmentViewModel$delegate", "getFlightSearchFragmentViewModel", "()Lcom/expedia/shopping/flights/search/vm/FlightSearchFragmentViewModel;", "getFlightSearchFragmentViewModel$annotations", "flightSearchFragmentViewModel", "Lxs3/c;", "toastDisposable", "Lxs3/c;", FlightsConstants.SHOW_CLOSE_BUTTON, "getShowCloseButton", "()Z", "setShowCloseButton", FlightsConstants.SKIP_SEARCHFORM_BACK, "getSkipSearchFormBack", "setSkipSearchFormBack", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class FlightSearchFragment extends Fragment {
    public static final int $stable = 8;
    public DeepLinkIntentFactory deepLinkIntentFactory;
    public FlightSearchFragmentDependencySource flightSearchFragmentDependencySource;
    public PackageNavUtils packageNavUtils;
    private boolean searchParamsHandled;
    private boolean showCloseButton;
    private boolean skipSearchFormBack;
    private InterfaceC83962c toastDisposable;
    public FlightViewModelFactory viewModelFactory;

    @NotNull
    private NavHost navHostFragment = new NavHost();

    @NotNull
    private final InterfaceC53449i1<Boolean> updateSearchCriteria = C53513x2.m167685f(Boolean.FALSE, null, 2, null);

    /* renamed from: cacheHydrationViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy cacheHydrationViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.shopping.flights.search.view.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FlightSearchFragment.cacheHydrationViewModel_delegate$lambda$0(this.f55024d);
        }
    });

    /* renamed from: flightSearchFragmentViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy flightSearchFragmentViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.shopping.flights.search.view.b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FlightSearchFragment.flightSearchFragmentViewModel_delegate$lambda$1(this.f55025d);
        }
    });

    /* compiled from: FlightSearchFragment.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.shopping.flights.search.view.FlightSearchFragment$initObservers$1", m123675f = "FlightSearchFragment.kt", m123676l = {132}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.shopping.flights.search.view.FlightSearchFragment$initObservers$1 */
    public static final class C179371 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C179371(Continuation<? super C179371> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FlightSearchFragment.this.new C179371(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5595d0<FlightSearchEffect> effect = FlightSearchFragment.this.getFlightSearchFragmentViewModel().getSearchViewModel().getEffect();
                AbstractC4126q lifecycle = FlightSearchFragment.this.getLifecycle();
                Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
                InterfaceC5604i interfaceC5604iM18711a = C4105k.m18711a(effect, lifecycle, AbstractC4126q.b.CREATED);
                final FlightSearchFragment flightSearchFragment = FlightSearchFragment.this;
                InterfaceC5606j interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.shopping.flights.search.view.FlightSearchFragment.initObservers.1.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((FlightSearchEffect) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(FlightSearchEffect flightSearchEffect, Continuation<? super Unit> continuation) {
                        if (Intrinsics.m123810e(flightSearchEffect, FlightSearchEffect.BackPress.INSTANCE)) {
                            flightSearchFragment.requireActivity().getOnBackPressedDispatcher().m4808l();
                        } else if (flightSearchEffect instanceof FlightSearchEffect.NavigateToResultsFragment) {
                            flightSearchFragment.observeShouldNavigateToOverview(((FlightSearchEffect.NavigateToResultsFragment) flightSearchEffect).getShouldNavigateToOverview());
                        } else if (flightSearchEffect instanceof FlightSearchEffect.OpenDeepLink) {
                            Context context = flightSearchFragment.getContext();
                            if (context != null) {
                                DeepLinkIntentFactory deepLinkIntentFactory = flightSearchFragment.getDeepLinkIntentFactory();
                                Uri uri = Uri.parse(((FlightSearchEffect.OpenDeepLink) flightSearchEffect).getDeepLink().getValue());
                                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                                context.startActivity(DeepLinkIntentFactory.DefaultImpls.create$default(deepLinkIntentFactory, context, uri, false, false, false, false, 56, null));
                            }
                        } else {
                            if (!(flightSearchEffect instanceof FlightSearchEffect.NavigateToPackages)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            Context context2 = flightSearchFragment.getContext();
                            if (context2 != null) {
                                flightSearchFragment.getPackageNavUtils().goToPackages(context2, ((FlightSearchEffect.NavigateToPackages) flightSearchEffect).getBundle(), null, 16);
                            }
                        }
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (interfaceC5604iM18711a.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C179371) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void SharedUiFlightSearchForm(final FlightSearchCriteriaInput flightSearchCriteriaInput, final Function1<? super AbstractC62778b, Unit> function1, final SearchToolsLogger searchToolsLogger, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        FlightSearchCriteriaInput flightSearchCriteriaInput2;
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(712279277);
        if ((i14 & 6) == 0) {
            flightSearchCriteriaInput2 = flightSearchCriteriaInput;
            i15 = (interfaceC3048aMo12172C.mo12203Q(flightSearchCriteriaInput2) ? 4 : 2) | i14;
        } else {
            flightSearchCriteriaInput2 = flightSearchCriteriaInput;
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(searchToolsLogger) : interfaceC3048aMo12172C.mo12203Q(searchToolsLogger) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(this) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(712279277, i15, -1, "com.expedia.shopping.flights.search.view.FlightSearchFragment.SharedUiFlightSearchForm (FlightSearchFragment.kt:261)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM6778d = C1882e.m6778d(companion, C71323b.m223039a(C18515R.color.canvas__neutral__background_color, interfaceC3048aMo12172C, 0), null, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6778d);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.mo12169B()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C2049t1.m7612a(C2003e2.m7387b(companion, C2007f2.m7417e(InterfaceC2064y1.INSTANCE, interfaceC3048aMo12172C, 6)), interfaceC3048aMo12172C, 0);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            String string = getResources().getString(C9869R.string.flights_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            EnumC54971t enumC54971t = this.showCloseButton ? EnumC54971t.f217476f : EnumC54971t.f217475e;
            String string2 = getResources().getString(C9142R.string.back_accessibility);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            int i16 = i15 << 6;
            C62786d1.m195643j0(null, new FullScreenMode.Toolbar(string, enumC54971t, string2), flightSearchCriteriaInput2, false, false, false, null, false, null, null, searchToolsLogger, null, getFlightSearchFragmentViewModel().getSearchViewModel().getSearchFormHelper().getHomeWarmState(), function1, interfaceC3048a2, (FullScreenMode.Toolbar.f46123g << 3) | (i16 & 896), SearchToolsLogger.$stable | ((i15 >> 6) & 14) | (i16 & 7168), 3065);
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.shopping.flights.search.view.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FlightSearchFragment.SharedUiFlightSearchForm$lambda$7(this.f55026d, flightSearchCriteriaInput, function1, searchToolsLogger, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SharedUiFlightSearchForm$lambda$7(FlightSearchFragment flightSearchFragment, FlightSearchCriteriaInput flightSearchCriteriaInput, Function1 function1, SearchToolsLogger searchToolsLogger, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        flightSearchFragment.SharedUiFlightSearchForm(flightSearchCriteriaInput, function1, searchToolsLogger, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FlightSearchCacheHydrationViewModel cacheHydrationViewModel_delegate$lambda$0(FlightSearchFragment flightSearchFragment) {
        return (FlightSearchCacheHydrationViewModel) new C4095g1(flightSearchFragment, flightSearchFragment.getViewModelFactory()).m18687a(FlightSearchCacheHydrationViewModel.class);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [T, md0.uy0] */
    private final View createComposeFlightSearchForm() {
        final FlightSearchViewModel searchViewModel = getFlightSearchFragmentViewModel().getSearchViewModel();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.f160328d = searchViewModel.generateFlightSearchCriteriaFromExistingParams();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        composeView.setContent(C76975c.m241306c(2099450120, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.shopping.flights.search.view.FlightSearchFragment$createComposeFlightSearchForm$1$1

            /* compiled from: FlightSearchFragment.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
            @DebugMetadata(m123674c = "com.expedia.shopping.flights.search.view.FlightSearchFragment$createComposeFlightSearchForm$1$1$1", m123675f = "FlightSearchFragment.kt", m123676l = {}, m123677m = "invokeSuspend")
            /* renamed from: com.expedia.shopping.flights.search.view.FlightSearchFragment$createComposeFlightSearchForm$1$1$1 */
            public static final class C179351 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
                final /* synthetic */ Ref.ObjectRef<FlightSearchCriteriaInput> $searchCriteria;
                final /* synthetic */ FlightSearchViewModel $searchViewModel;
                int label;
                final /* synthetic */ FlightSearchFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C179351(FlightSearchFragment flightSearchFragment, Ref.ObjectRef<FlightSearchCriteriaInput> objectRef, FlightSearchViewModel flightSearchViewModel, Continuation<? super C179351> continuation) {
                    super(2, continuation);
                    this.this$0 = flightSearchFragment;
                    this.$searchCriteria = objectRef;
                    this.$searchViewModel = flightSearchViewModel;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C179351(this.this$0, this.$searchCriteria, this.$searchViewModel, continuation);
                }

                /* JADX WARN: Type inference failed for: r0v2, types: [T, md0.uy0] */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    C23268a.m68194g();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                    if (this.this$0.getUpdateSearchCriteria().getValue().booleanValue()) {
                        this.$searchCriteria.f160328d = this.$searchViewModel.generateFlightSearchCriteriaFromExistingParams();
                        this.this$0.getUpdateSearchCriteria().setValue(Boxing.m123669a(false));
                    }
                    return Unit.f159932a;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                    return ((C179351) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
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
                    C3049b.m12472S(2099450120, i14, -1, "com.expedia.shopping.flights.search.view.FlightSearchFragment.createComposeFlightSearchForm.<anonymous>.<anonymous> (FlightSearchFragment.kt:230)");
                }
                C90423g0.m167427g(this.this$0.getUpdateSearchCriteria().getValue(), new C179351(this.this$0, objectRef, searchViewModel, null), interfaceC3048a, 0);
                final FlightSearchFragment flightSearchFragment = this.this$0;
                final Ref.ObjectRef<FlightSearchCriteriaInput> objectRef2 = objectRef;
                final FlightSearchViewModel flightSearchViewModel = searchViewModel;
                kotlin.Function0.m31516e(C76975c.m241308e(-759724382, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.shopping.flights.search.view.FlightSearchFragment$createComposeFlightSearchForm$1$1.2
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
                            C3049b.m12472S(-759724382, i15, -1, "com.expedia.shopping.flights.search.view.FlightSearchFragment.createComposeFlightSearchForm.<anonymous>.<anonymous>.<anonymous> (FlightSearchFragment.kt:237)");
                        }
                        InterfaceC4101i1 activity = flightSearchFragment.getActivity();
                        if (activity == null) {
                            activity = flightSearchFragment;
                        }
                        C53504v1<InterfaceC4101i1> c53504v1M258236b = C81550a.f337110a.m258236b(activity);
                        final FlightSearchFragment flightSearchFragment2 = flightSearchFragment;
                        final Ref.ObjectRef<FlightSearchCriteriaInput> objectRef3 = objectRef2;
                        final FlightSearchViewModel flightSearchViewModel2 = flightSearchViewModel;
                        C53482q.m167585a(c53504v1M258236b, C76975c.m241308e(1499294562, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.shopping.flights.search.view.FlightSearchFragment.createComposeFlightSearchForm.1.1.2.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a3, Integer num) throws Resources.NotFoundException {
                                invoke(interfaceC3048a3, num.intValue());
                                return Unit.f159932a;
                            }

                            public final void invoke(InterfaceC3048a interfaceC3048a3, int i16) throws Resources.NotFoundException {
                                if ((i16 & 3) == 2 && interfaceC3048a3.mo12229d()) {
                                    interfaceC3048a3.mo12256p();
                                    return;
                                }
                                if (C3049b.m12463J()) {
                                    C3049b.m12472S(1499294562, i16, -1, "com.expedia.shopping.flights.search.view.FlightSearchFragment.createComposeFlightSearchForm.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FlightSearchFragment.kt:241)");
                                }
                                FlightSearchFragment flightSearchFragment3 = flightSearchFragment2;
                                FlightSearchCriteriaInput flightSearchCriteriaInput = objectRef3.f160328d;
                                FlightSearchViewModel flightSearchViewModel3 = flightSearchViewModel2;
                                interfaceC3048a3.mo12271u(-629140484);
                                boolean zMo12203Q = interfaceC3048a3.mo12203Q(flightSearchViewModel3);
                                Object objMo12199O = interfaceC3048a3.mo12199O();
                                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                    objMo12199O = new FlightSearchFragment$createComposeFlightSearchForm$1$1$2$1$1$1(flightSearchViewModel3);
                                    interfaceC3048a3.mo12187I(objMo12199O);
                                }
                                interfaceC3048a3.mo12262r();
                                flightSearchFragment3.SharedUiFlightSearchForm(flightSearchCriteriaInput, (Function1) ((KFunction) objMo12199O), flightSearchViewModel2.getSearchFormLogHelper().getLogger(), interfaceC3048a3, SearchToolsLogger.$stable << 6);
                                if (C3049b.m12463J()) {
                                    C3049b.m12471R();
                                }
                            }
                        }, interfaceC3048a2, 54), interfaceC3048a2, C53504v1.f214261i | 48);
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
        composeView.setTag("ComposeFlightSearchFormTag");
        this.showCloseButton = false;
        this.skipSearchFormBack = false;
        return composeView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FlightSearchFragmentViewModel flightSearchFragmentViewModel_delegate$lambda$1(FlightSearchFragment flightSearchFragment) {
        return (FlightSearchFragmentViewModel) new C4095g1(flightSearchFragment, flightSearchFragment.getViewModelFactory()).m18687a(FlightSearchFragmentViewModel.class);
    }

    private final void initObservers() {
        InterfaceC4149x viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C84086k.m264625d(C4151y.m18797a(viewLifecycleOwner), null, null, new C179371(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void observeShouldNavigateToOverview(boolean shouldNavigateToOverview) {
        C33747p c33747pFindNavController = this.navHostFragment.findNavController(this);
        C10185Db.setFlightSearchParams(getFlightSearchFragmentDependencySource().getFlightMapper().getFlightResultsMapper().getFlightSearchMapper().getFlightSearchParams());
        if (shouldNavigateToOverview) {
            if (getFlightSearchFragmentViewModel().getSearchViewModel().isFISDeeplinkDirectLaunchEnabled()) {
                this.updateSearchCriteria.setValue(Boolean.TRUE);
                return;
            }
            if (getFlightSearchFragmentViewModel().shouldShowFlightsInfoSiteExperience()) {
                Uri uri = Uri.parse(FlightsConstants.FLIGHTS_INFO_SITE_DEEPLINK_URL);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                c33747pFindNavController.m100271S(uri);
                return;
            } else {
                Uri uri2 = Uri.parse(FlightsConstants.FIS_DEEPLINK_URL);
                Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
                c33747pFindNavController.m100271S(uri2);
                return;
            }
        }
        if (!getFlightSearchFragmentViewModel().getShouldSkipSearchForm() && !this.skipSearchFormBack) {
            int i14 = C9869R.id.action_flightSearchFragment_to_flights_module_navigation;
            Bundle bundle = new Bundle();
            bundle.putInt(FlightsConstants.LEG_NUMBER, 0);
            Unit unit = Unit.f159932a;
            FlightsNavigationSourceKt.safeNavigate(c33747pFindNavController, i14, bundle);
            return;
        }
        int i15 = C9869R.id.f46944x74a7fae1;
        Bundle bundle2 = new Bundle();
        bundle2.putInt(FlightsConstants.LEG_NUMBER, 0);
        bundle2.putBoolean(FlightsConstants.SHOW_CLOSE_BUTTON, this.showCloseButton);
        Unit unit2 = Unit.f159932a;
        c33747pFindNavController.m100268P(i15, bundle2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$2(FlightSearchFragment flightSearchFragment, AbstractC1524s addCallback) {
        C1525t onBackPressedDispatcher;
        Intrinsics.checkNotNullParameter(addCallback, "$this$addCallback");
        flightSearchFragment.getFlightSearchFragmentViewModel().getSearchViewModel().logSearchFormDismissed();
        addCallback.setEnabled(false);
        FragmentActivity activity = flightSearchFragment.getActivity();
        if (activity != null && (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) != null) {
            onBackPressedDispatcher.m4808l();
        }
        return Unit.f159932a;
    }

    @NotNull
    public final FlightSearchCacheHydrationViewModel getCacheHydrationViewModel() {
        return (FlightSearchCacheHydrationViewModel) this.cacheHydrationViewModel.getValue();
    }

    @NotNull
    public final DeepLinkIntentFactory getDeepLinkIntentFactory() {
        DeepLinkIntentFactory deepLinkIntentFactory = this.deepLinkIntentFactory;
        if (deepLinkIntentFactory != null) {
            return deepLinkIntentFactory;
        }
        Intrinsics.m123828w("deepLinkIntentFactory");
        return null;
    }

    @NotNull
    public final FlightSearchFragmentDependencySource getFlightSearchFragmentDependencySource() {
        FlightSearchFragmentDependencySource flightSearchFragmentDependencySource = this.flightSearchFragmentDependencySource;
        if (flightSearchFragmentDependencySource != null) {
            return flightSearchFragmentDependencySource;
        }
        Intrinsics.m123828w("flightSearchFragmentDependencySource");
        return null;
    }

    @NotNull
    public final FlightSearchFragmentViewModel getFlightSearchFragmentViewModel() {
        return (FlightSearchFragmentViewModel) this.flightSearchFragmentViewModel.getValue();
    }

    @NotNull
    public final NavHost getNavHostFragment() {
        return this.navHostFragment;
    }

    @NotNull
    public final PackageNavUtils getPackageNavUtils() {
        PackageNavUtils packageNavUtils = this.packageNavUtils;
        if (packageNavUtils != null) {
            return packageNavUtils;
        }
        Intrinsics.m123828w("packageNavUtils");
        return null;
    }

    public final boolean getShowCloseButton() {
        return this.showCloseButton;
    }

    public final boolean getSkipSearchFormBack() {
        return this.skipSearchFormBack;
    }

    @NotNull
    public final InterfaceC53449i1<Boolean> getUpdateSearchCriteria() {
        return this.updateSearchCriteria;
    }

    @NotNull
    public final FlightViewModelFactory getViewModelFactory() {
        FlightViewModelFactory flightViewModelFactory = this.viewModelFactory;
        if (flightViewModelFactory != null) {
            return flightViewModelFactory;
        }
        Intrinsics.m123828w("viewModelFactory");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        Bundle arguments = getArguments();
        this.showCloseButton = arguments != null ? arguments.getBoolean(FlightsConstants.SHOW_CLOSE_BUTTON) : false;
        Bundle arguments2 = getArguments();
        this.skipSearchFormBack = arguments2 != null ? arguments2.getBoolean(FlightsConstants.SKIP_SEARCHFORM_BACK) : false;
        getFlightSearchFragmentDependencySource().getMultiDestSearchMapper().setUpdateCard(C78333c.m246063c());
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) throws Throwable {
        C1525t onBackPressedDispatcher;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (savedInstanceState == null) {
            getCacheHydrationViewModel().makeHydrationCall();
        }
        getFlightSearchFragmentViewModel().startFlightPerformanceTracker();
        getFlightSearchFragmentViewModel().getSearchViewModel().setTriggerSearchCall(true);
        this.toastDisposable = getFlightSearchFragmentViewModel().getSearchViewModel().getShowDebugToast().subscribe(new InterfaceC88517g() { // from class: com.expedia.shopping.flights.search.view.FlightSearchFragment.onCreateView.1
            @Override // zs3.InterfaceC88517g
            public final void accept(String str) {
                FlightSearchFragment flightSearchFragment = FlightSearchFragment.this;
                Intrinsics.m123812g(str);
                flightSearchFragment.showDebugToast(str);
            }
        });
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString(Codes.SEARCH_PARAMS) : null;
        Bundle arguments2 = getArguments();
        String string2 = arguments2 != null ? arguments2.getString(Codes.RATE_DETAIL_META_PARAMS) : null;
        Bundle arguments3 = getArguments();
        String string3 = arguments3 != null ? arguments3.getString(Codes.SEARCH_META_PARAMS) : null;
        initObservers();
        if (!this.searchParamsHandled && string != null) {
            this.searchParamsHandled = true;
            getFlightSearchFragmentViewModel().setSearchParams(string, string2, string3);
        }
        Bundle arguments4 = getArguments();
        getFlightSearchFragmentViewModel().getSearchViewModel().setSTChangeSearchClick(arguments4 != null ? arguments4.getBoolean(FlightsConstants.IS_ST_CHANGE_SEARCH_CLICK) : false);
        FragmentActivity activity = getActivity();
        if (activity != null && (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) != null) {
            C1527v.m4823b(onBackPressedDispatcher, getViewLifecycleOwner(), false, new Function1() { // from class: com.expedia.shopping.flights.search.view.d
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return FlightSearchFragment.onCreateView$lambda$2(this.f55031d, (AbstractC1524s) obj);
                }
            }, 2, null);
        }
        return createComposeFlightSearchForm();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        getFlightSearchFragmentViewModel().onDestroy();
        FlightResultsMapperImpl.INSTANCE.reset();
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        InterfaceC83962c interfaceC83962c = this.toastDisposable;
        if (interfaceC83962c != null) {
            interfaceC83962c.dispose();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        C10637Ui.setFullScreen(getContext(), true);
    }

    public final void setDeepLinkIntentFactory(@NotNull DeepLinkIntentFactory deepLinkIntentFactory) {
        Intrinsics.checkNotNullParameter(deepLinkIntentFactory, "<set-?>");
        this.deepLinkIntentFactory = deepLinkIntentFactory;
    }

    public final void setFlightSearchFragmentDependencySource(@NotNull FlightSearchFragmentDependencySource flightSearchFragmentDependencySource) {
        Intrinsics.checkNotNullParameter(flightSearchFragmentDependencySource, "<set-?>");
        this.flightSearchFragmentDependencySource = flightSearchFragmentDependencySource;
    }

    public final void setNavHostFragment(@NotNull NavHost navHost) {
        Intrinsics.checkNotNullParameter(navHost, "<set-?>");
        this.navHostFragment = navHost;
    }

    public final void setPackageNavUtils(@NotNull PackageNavUtils packageNavUtils) {
        Intrinsics.checkNotNullParameter(packageNavUtils, "<set-?>");
        this.packageNavUtils = packageNavUtils;
    }

    public final void setShowCloseButton(boolean z14) {
        this.showCloseButton = z14;
    }

    public final void setSkipSearchFormBack(boolean z14) {
        this.skipSearchFormBack = z14;
    }

    public final void setViewModelFactory(@NotNull FlightViewModelFactory flightViewModelFactory) {
        Intrinsics.checkNotNullParameter(flightViewModelFactory, "<set-?>");
        this.viewModelFactory = flightViewModelFactory;
    }

    public static /* synthetic */ void getCacheHydrationViewModel$annotations() {
    }

    public static /* synthetic */ void getFlightSearchFragmentViewModel$annotations() {
    }

    public static /* synthetic */ void getUpdateSearchCriteria$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showDebugToast(String message) {
    }
}
