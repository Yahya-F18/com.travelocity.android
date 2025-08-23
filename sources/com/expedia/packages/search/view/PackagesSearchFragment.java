package com.expedia.packages.search.view;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.C1998d1;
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
import androidx.compose.p019ui.platform.InterfaceC3552y2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.fragment.app.Fragment;
import androidx.view.C4151y;
import androidx.view.InterfaceC4101i1;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.repository.Result;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import com.expedia.bookings.androidcommon.utils.FragmentBackPress;
import com.expedia.bookings.data.abacus.AbacusUtils;
import com.expedia.bookings.data.packages.PackageSearchParams;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.platformfeatures.abacus.ABTest;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.flights.shared.PkgLoadingScreen;
import com.expedia.legacy.search.p123vm.PackageSearchViewModel;
import com.expedia.legacy.search.view.PackageSearchPresenter;
import com.expedia.legacy.utils.PackageUtil;
import com.expedia.legacy.utils.PackagesSearchParamsHistoryUtil;
import com.expedia.legacy.utils.PackagesWebViewNavUtils;
import com.expedia.packages.C16389R;
import com.expedia.packages.search.viewModel.PackagesSearchFragmentViewModel;
import com.expedia.packages.shared.PackageMultiItemSessionInitializer;
import com.expedia.packages.shared.PackagesNavigationSource;
import com.expedia.packages.shared.PackagesSharedViewModel;
import com.expedia.search.utils.PackageEvent;
import com.expedia.search.utils.PackagesSearchUtilsKt;
import com.expedia.search.utils.SearchFormHelper;
import com.expedia.search.utils.SearchFormLogHelper;
import com.expedia.search.utils.SearchFormLogHelperKt;
import com.expedia.search.utils.SearchFormParamsManagerKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import java.util.UUID;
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
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.UninitializedPropertyAccessException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lq2.InterfaceC45078k;
import lq2.PackageSearchFormPaddings;
import md0.ProductShoppingCriteriaInput;
import md0.ak2;
import mq2.C53048g0;
import org.jetbrains.annotations.NotNull;
import p607t1.C71323b;
import p658v0.C76975c;
import p727x4.C81550a;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import xv3.C84086k;
import zs3.InterfaceC88517g;

/* compiled from: PackagesSearchFragment.kt */
@Metadata(m122959d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0016\u0010\u0004J\u0019\u0010\u0019\u001a\u00020\t2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ+\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010!\u001a\u0004\u0018\u00010\u001e2\b\b\u0002\u0010\u001d\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u001f\u0010 J-\u0010'\u001a\u00020\t2\u0006\u0010#\u001a\u00020\"2\u0014\u0010&\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010%\u0012\u0004\u0012\u00020\t0$H\u0007¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\tH\u0016¢\u0006\u0004\b)\u0010\u0004J\u000f\u0010*\u001a\u00020\u0012H\u0016¢\u0006\u0004\b*\u0010\u0014J\u000f\u0010+\u001a\u00020\tH\u0016¢\u0006\u0004\b+\u0010\u0004R\"\u0010-\u001a\u00020,8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u00104\u001a\u0002038\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010;\u001a\u00020:8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\"\u0010B\u001a\u00020A8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\"\u0010I\u001a\u00020H8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\"\u0010P\u001a\u00020O8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\"\u0010W\u001a\u00020V8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R\"\u0010^\u001a\u00020]8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR\u0014\u0010e\u001a\u00020d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010fR(\u0010h\u001a\u00020g8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\bh\u0010i\u0012\u0004\bn\u0010\u0004\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR\u0016\u0010o\u001a\u00020\r8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bo\u0010pR \u0010q\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\t0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010r¨\u0006u²\u0006\u0010\u0010s\u001a\u0004\u0018\u00010\u001e8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010t\u001a\u00020%8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lcom/expedia/packages/search/view/PackagesSearchFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/expedia/bookings/androidcommon/utils/FragmentBackPress;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "", "initializeSearchPresenter", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)V", "initSubscriptions", "Landroid/view/View;", "createSharedUiPackagesSearchForm", "()Landroid/view/View;", "SharedUiPackagesSearchForm", "(Landroidx/compose/runtime/a;I)V", "", "isSharedUiSearchForm", "()Z", "isSearchLocationBFFPackages", "handleSearchFormHelperInput", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "isSoftPackages", "Lcom/expedia/bookings/data/packages/PackageSearchParams;", "tryGetPackageSearchParams$packages_release", "(Z)Lcom/expedia/bookings/data/packages/PackageSearchParams;", "tryGetPackageSearchParams", "Llq2/k;", "action", "Lkotlin/Function1;", "Lmd0/ak2;", "onPackageType", "onPackagesSearchFormAction", "(Llq2/k;Lkotlin/jvm/functions/Function1;)V", "onResume", "onBackPressed", "onDestroy", "Lcom/expedia/packages/search/viewModel/PackagesSearchFragmentViewModel;", "packagesSearchFragmentViewModel", "Lcom/expedia/packages/search/viewModel/PackagesSearchFragmentViewModel;", "getPackagesSearchFragmentViewModel", "()Lcom/expedia/packages/search/viewModel/PackagesSearchFragmentViewModel;", "setPackagesSearchFragmentViewModel", "(Lcom/expedia/packages/search/viewModel/PackagesSearchFragmentViewModel;)V", "Lcom/expedia/packages/shared/PackagesNavigationSource;", "packagesNavSource", "Lcom/expedia/packages/shared/PackagesNavigationSource;", "getPackagesNavSource", "()Lcom/expedia/packages/shared/PackagesNavigationSource;", "setPackagesNavSource", "(Lcom/expedia/packages/shared/PackagesNavigationSource;)V", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "abTestEvaluator", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "getAbTestEvaluator", "()Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "setAbTestEvaluator", "(Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;)V", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "getTnLEvaluator", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "setTnLEvaluator", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "Lcom/expedia/packages/shared/PackagesSharedViewModel;", "pkgSharedViewModel", "Lcom/expedia/packages/shared/PackagesSharedViewModel;", "getPkgSharedViewModel", "()Lcom/expedia/packages/shared/PackagesSharedViewModel;", "setPkgSharedViewModel", "(Lcom/expedia/packages/shared/PackagesSharedViewModel;)V", "Lcom/expedia/search/utils/SearchFormHelper;", "searchFormHelper", "Lcom/expedia/search/utils/SearchFormHelper;", "getSearchFormHelper", "()Lcom/expedia/search/utils/SearchFormHelper;", "setSearchFormHelper", "(Lcom/expedia/search/utils/SearchFormHelper;)V", "Lcom/expedia/search/utils/SearchFormLogHelper;", "searchFormLogHelper", "Lcom/expedia/search/utils/SearchFormLogHelper;", "getSearchFormLogHelper", "()Lcom/expedia/search/utils/SearchFormLogHelper;", "setSearchFormLogHelper", "(Lcom/expedia/search/utils/SearchFormLogHelper;)V", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "pointOfSaleSource", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "getPointOfSaleSource", "()Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "setPointOfSaleSource", "(Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;)V", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "Lcom/expedia/legacy/search/view/PackageSearchPresenter;", "packageSearchPresenter", "Lcom/expedia/legacy/search/view/PackageSearchPresenter;", "getPackageSearchPresenter", "()Lcom/expedia/legacy/search/view/PackageSearchPresenter;", "setPackageSearchPresenter", "(Lcom/expedia/legacy/search/view/PackageSearchPresenter;)V", "getPackageSearchPresenter$annotations", "searchView", "Landroid/view/View;", "loadSuccess", "Lkotlin/jvm/functions/Function1;", "searchParams", "fallbackPackageType", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class PackagesSearchFragment extends Fragment implements FragmentBackPress {
    public static final int $stable = 8;
    public ABTestEvaluator abTestEvaluator;

    @NotNull
    private final C83961b compositeDisposable = new C83961b();

    @NotNull
    private final Function1<PackageSearchParams, Unit> loadSuccess = new Function1() { // from class: com.expedia.packages.search.view.f
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return PackagesSearchFragment.loadSuccess$lambda$20(this.f53886d, (PackageSearchParams) obj);
        }
    };
    public PackageSearchPresenter packageSearchPresenter;
    public PackagesNavigationSource packagesNavSource;
    public PackagesSearchFragmentViewModel packagesSearchFragmentViewModel;
    public PackagesSharedViewModel pkgSharedViewModel;
    public PointOfSaleSource pointOfSaleSource;
    public SearchFormHelper searchFormHelper;
    public SearchFormLogHelper searchFormLogHelper;
    private View searchView;
    public TnLEvaluator tnLEvaluator;

    /* JADX INFO: Access modifiers changed from: private */
    public final void SharedUiPackagesSearchForm(InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        ak2 ak2VarSharedUiPackagesSearchForm$lambda$11;
        PackageSearchParams.PackageType packageType;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-627650445);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(this) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-627650445, i15, -1, "com.expedia.packages.search.view.PackagesSearchFragment.SharedUiPackagesSearchForm (PackagesSearchFragment.kt:197)");
            }
            interfaceC3048aMo12172C.mo12271u(-210321270);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(tryGetPackageSearchParams$packages_release$default(this, false, 1, null), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-210314225);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(Boolean.valueOf(SharedUiPackagesSearchForm$lambda$5(interfaceC53449i1) == null), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-210311930);
            if (((Boolean) interfaceC53449i12.getValue()).booleanValue()) {
                Unit unit = Unit.f159932a;
                interfaceC3048aMo12172C.mo12271u(-210309696);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(this);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new PackagesSearchFragment$SharedUiPackagesSearchForm$1$1(this, interfaceC53449i12, interfaceC53449i1, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167427g(unit, (Function2) objMo12199O3, interfaceC3048aMo12172C, 6);
                interfaceC3048aMo12172C.mo12262r();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.packages.search.view.a
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return PackagesSearchFragment.SharedUiPackagesSearchForm$lambda$9(this.f53874d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-210289901);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = C53513x2.m167685f(ak2.f187879h, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            final InterfaceC53449i1 interfaceC53449i13 = (InterfaceC53449i1) objMo12199O4;
            interfaceC3048aMo12172C.mo12262r();
            PackageSearchParams packageSearchParamsSharedUiPackagesSearchForm$lambda$5 = SharedUiPackagesSearchForm$lambda$5(interfaceC53449i1);
            ProductShoppingCriteriaInput productShoppingCriteriaInput = packageSearchParamsSharedUiPackagesSearchForm$lambda$5 != null ? SearchFormParamsManagerKt.toProductShoppingCriteriaInput(packageSearchParamsSharedUiPackagesSearchForm$lambda$5) : null;
            getSearchFormLogHelper().logPackageInput(PackageEvent.RENDER_FORM, productShoppingCriteriaInput != null ? SearchFormLogHelperKt.toJson(productShoppingCriteriaInput) : null);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM6778d = C1882e.m6778d(companion2, C71323b.m223039a(C18515R.color.canvas__neutral__background_color, interfaceC3048aMo12172C, 0), null, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6778d);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C2049t1.m7612a(C2003e2.m7387b(companion2, C2007f2.m7417e(InterfaceC2064y1.INSTANCE, interfaceC3048aMo12172C, 6)), interfaceC3048aMo12172C, 0);
            PackageSearchFormPaddings packageSearchFormPaddingsM142208a = PackageSearchFormPaddings.INSTANCE.m142208a(true, interfaceC3048aMo12172C, 54, 0);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            PackageSearchFormPaddings packageSearchFormPaddingsM142201b = PackageSearchFormPaddings.m142201b(packageSearchFormPaddingsM142208a, null, null, null, C1998d1.m7342e(c18518c.m48461s5(interfaceC3048aMo12172C, i16), c18518c.m48144E5(interfaceC3048aMo12172C, i16), c18518c.m48461s5(interfaceC3048aMo12172C, i16), 0.0f, 8, null), 0.0f, 23, null);
            PackageSearchParams packageSearchParamsSharedUiPackagesSearchForm$lambda$52 = SharedUiPackagesSearchForm$lambda$5(interfaceC53449i1);
            if (packageSearchParamsSharedUiPackagesSearchForm$lambda$52 == null || (packageType = packageSearchParamsSharedUiPackagesSearchForm$lambda$52.getPackageType()) == null || (ak2VarSharedUiPackagesSearchForm$lambda$11 = PackagesSearchUtilsKt.toGraphQlPackageType(packageType)) == null) {
                ak2VarSharedUiPackagesSearchForm$lambda$11 = SharedUiPackagesSearchForm$lambda$11(interfaceC53449i13);
            }
            String string = getResources().getString(PackageUtil.INSTANCE.packageTitle(getPointOfSaleSource(), getTnLEvaluator()));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            boolean zIsSearchLocationBFFPackages = isSearchLocationBFFPackages();
            interfaceC3048aMo12172C.mo12271u(-1106290451);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(this);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new Function1() { // from class: com.expedia.packages.search.view.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PackagesSearchFragment.SharedUiPackagesSearchForm$lambda$17$lambda$16$lambda$15(this.f53876d, interfaceC53449i1, interfaceC53449i13, (InterfaceC45078k) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            interfaceC3048aMo12172C.mo12262r();
            C53048g0.m166591i(null, productShoppingCriteriaInput, ak2VarSharedUiPackagesSearchForm$lambda$11, false, false, string, false, zIsSearchLocationBFFPackages, null, packageSearchFormPaddingsM142201b, (Function1) objMo12199O5, interfaceC3048aMo12172C, PackageSearchFormPaddings.f181041g << 27, 0, 345);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: com.expedia.packages.search.view.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PackagesSearchFragment.SharedUiPackagesSearchForm$lambda$18(this.f53879d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final ak2 SharedUiPackagesSearchForm$lambda$11(InterfaceC53449i1<ak2> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SharedUiPackagesSearchForm$lambda$17$lambda$16$lambda$15(final PackagesSearchFragment packagesSearchFragment, final InterfaceC53449i1 interfaceC53449i1, final InterfaceC53449i1 interfaceC53449i12, InterfaceC45078k it) {
        Intrinsics.checkNotNullParameter(it, "it");
        packagesSearchFragment.onPackagesSearchFormAction(it, new Function1() { // from class: com.expedia.packages.search.view.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PackagesSearchFragment.m44545x391961a8(this.f53883d, interfaceC53449i1, interfaceC53449i12, (ak2) obj);
            }
        });
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: SharedUiPackagesSearchForm$lambda$17$lambda$16$lambda$15$lambda$14 */
    public static final Unit m44545x391961a8(PackagesSearchFragment packagesSearchFragment, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, ak2 ak2Var) {
        if (ak2Var != null) {
            PackageSearchParams.PackageType packageTypeConvertPackageType = packagesSearchFragment.getSearchFormHelper().convertPackageType(ak2Var);
            PackageSearchParams packageSearchParamsSharedUiPackagesSearchForm$lambda$5 = SharedUiPackagesSearchForm$lambda$5(interfaceC53449i1);
            if ((packageSearchParamsSharedUiPackagesSearchForm$lambda$5 != null ? packageSearchParamsSharedUiPackagesSearchForm$lambda$5.getPackageType() : null) != packageTypeConvertPackageType) {
                PackageSearchParams packageSearchParamsSharedUiPackagesSearchForm$lambda$52 = SharedUiPackagesSearchForm$lambda$5(interfaceC53449i1);
                interfaceC53449i1.setValue(packageSearchParamsSharedUiPackagesSearchForm$lambda$52 != null ? PackageSearchParams.copy$default(packageSearchParamsSharedUiPackagesSearchForm$lambda$52, null, null, null, null, 0, null, false, false, false, null, null, null, null, null, false, packageTypeConvertPackageType, null, null, false, false, null, null, null, null, null, null, 67076095, null) : null);
                interfaceC53449i12.setValue(ak2Var);
            }
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SharedUiPackagesSearchForm$lambda$18(PackagesSearchFragment packagesSearchFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        packagesSearchFragment.SharedUiPackagesSearchForm(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PackageSearchParams SharedUiPackagesSearchForm$lambda$5(InterfaceC53449i1<PackageSearchParams> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SharedUiPackagesSearchForm$lambda$9(PackagesSearchFragment packagesSearchFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        packagesSearchFragment.SharedUiPackagesSearchForm(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private final View createSharedUiPackagesSearchForm() {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        composeView.setTag("SharedUiPackagesSearchForm");
        composeView.setViewCompositionStrategy(InterfaceC3552y2.d.f19893b);
        composeView.setContent(C76975c.m241306c(-51501748, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.search.view.PackagesSearchFragment$createSharedUiPackagesSearchForm$1$1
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
                    C3049b.m12472S(-51501748, i14, -1, "com.expedia.packages.search.view.PackagesSearchFragment.createSharedUiPackagesSearchForm.<anonymous>.<anonymous> (PackagesSearchFragment.kt:185)");
                }
                final PackagesSearchFragment packagesSearchFragment = this.this$0;
                kotlin.Function0.m31516e(C76975c.m241308e(1518834802, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.search.view.PackagesSearchFragment$createSharedUiPackagesSearchForm$1$1.1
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
                            C3049b.m12472S(1518834802, i15, -1, "com.expedia.packages.search.view.PackagesSearchFragment.createSharedUiPackagesSearchForm.<anonymous>.<anonymous>.<anonymous> (PackagesSearchFragment.kt:186)");
                        }
                        C81550a c81550a = C81550a.f337110a;
                        InterfaceC4101i1 activity = packagesSearchFragment.getActivity();
                        if (activity == null) {
                            activity = packagesSearchFragment;
                        }
                        C53504v1<InterfaceC4101i1> c53504v1M258236b = c81550a.m258236b(activity);
                        final PackagesSearchFragment packagesSearchFragment2 = packagesSearchFragment;
                        C53482q.m167585a(c53504v1M258236b, C76975c.m241308e(-1456334926, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.search.view.PackagesSearchFragment.createSharedUiPackagesSearchForm.1.1.1.1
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
                                    C3049b.m12472S(-1456334926, i16, -1, "com.expedia.packages.search.view.PackagesSearchFragment.createSharedUiPackagesSearchForm.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PackagesSearchFragment.kt:189)");
                                }
                                packagesSearchFragment2.SharedUiPackagesSearchForm(interfaceC3048a3, 0);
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
        return composeView;
    }

    private final void handleSearchFormHelperInput() {
        if (getSearchFormHelper().getLodgingSoftPackagesSearch()) {
            getSearchFormHelper().setLodgingSoftPackagesSearch(false);
            PackageSearchParams packageSearchParamsTryGetPackageSearchParams$packages_release = tryGetPackageSearchParams$packages_release(true);
            if (packageSearchParamsTryGetPackageSearchParams$packages_release != null) {
                PackageSearchViewModel packageSearchViewModel = getPackagesSearchFragmentViewModel().getPackageSearchViewModel();
                packageSearchViewModel.setPackageType(packageSearchParamsTryGetPackageSearchParams$packages_release.getPackageType());
                packageSearchViewModel.getPerformSearchObserver().onNext(PackageSearchParams.copy$default(packageSearchParamsTryGetPackageSearchParams$packages_release, null, null, null, null, 0, null, false, false, false, null, null, null, null, null, false, null, null, null, false, false, null, null, null, null, null, null, 67108735, null));
            }
        }
    }

    private final void initSubscriptions() {
        final PackageSearchViewModel packageSearchViewModel = getPackagesSearchFragmentViewModel().getPackageSearchViewModel();
        InterfaceC83962c interfaceC83962cSubscribe = packageSearchViewModel.getSearchParamsObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.packages.search.view.PackagesSearchFragment$initSubscriptions$1$1
            @Override // zs3.InterfaceC88517g
            public final void accept(PackageSearchParams packageSearchParams) {
                if (this.this$0.getPkgSharedViewModel().getIsPackageUDPBackButtonEnabled()) {
                    this.this$0.getPkgSharedViewModel().getSearchHandler().getSearchResponseSubject().onNext(new Pair<>(0, Result.Loading.INSTANCE));
                }
                PackageMultiItemSessionInitializer multiItemSessionInitializer = this.this$0.getPkgSharedViewModel().getMultiItemSessionInitializer();
                Intrinsics.m123812g(packageSearchParams);
                PackageMultiItemSessionInitializer.initiateSearchSession$default(multiItemSessionInitializer, packageSearchParams, false, 2, null);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
        InterfaceC83962c interfaceC83962cSubscribe2 = packageSearchViewModel.getPackageFCWebViewObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.packages.search.view.PackagesSearchFragment$initSubscriptions$1$2
            @Override // zs3.InterfaceC88517g
            public final void accept(PackageSearchParams packageSearchParams) {
                Intrinsics.checkNotNullParameter(packageSearchParams, "packageSearchParams");
                PackagesWebViewNavUtils packagesWebViewNavUtils = packageSearchViewModel.getPackagesWebViewNavUtils();
                Context contextRequireContext = this.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                packagesWebViewNavUtils.goToPackagesFCWebView(contextRequireContext, packageSearchViewModel.getFCPackageWebViewUrlByParams(packageSearchParams), packageSearchViewModel.webViewTitleForFC());
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, this.compositeDisposable);
        InterfaceC83962c interfaceC83962cSubscribe3 = packageSearchViewModel.getPackageHCWebViewObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.packages.search.view.PackagesSearchFragment$initSubscriptions$1$3
            @Override // zs3.InterfaceC88517g
            public final void accept(PackageSearchParams packageSearchParams) {
                Intrinsics.checkNotNullParameter(packageSearchParams, "packageSearchParams");
                PackagesWebViewNavUtils packagesWebViewNavUtils = packageSearchViewModel.getPackagesWebViewNavUtils();
                Context contextRequireContext = this.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                packagesWebViewNavUtils.goToPackagesHCWebView(contextRequireContext, packageSearchViewModel.getHCPackageWebViewUrlByParams(packageSearchParams), packageSearchViewModel.webViewTitleForFC());
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe3, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe3, this.compositeDisposable);
        InterfaceC83962c interfaceC83962cSubscribe4 = packageSearchViewModel.getPackageFHCWebViewObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.packages.search.view.PackagesSearchFragment$initSubscriptions$1$4
            @Override // zs3.InterfaceC88517g
            public final void accept(PackageSearchParams packageSearchParams) {
                Intrinsics.checkNotNullParameter(packageSearchParams, "packageSearchParams");
                PackagesWebViewNavUtils packagesWebViewNavUtils = packageSearchViewModel.getPackagesWebViewNavUtils();
                Context contextRequireContext = this.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                packagesWebViewNavUtils.goToPackagesFHCWebView(contextRequireContext, packageSearchViewModel.getFHCPackageWebViewUrlByParams(packageSearchParams), packageSearchViewModel.webViewTitleForFC());
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe4, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe4, this.compositeDisposable);
    }

    private final void initializeSearchPresenter(LayoutInflater inflater, ViewGroup container) {
        if (this.packageSearchPresenter == null) {
            View viewInflate = inflater.inflate(C16389R.layout.package_search_fragment, container, false);
            this.searchView = viewInflate;
            if (viewInflate == null) {
                Intrinsics.m123828w("searchView");
                viewInflate = null;
            }
            View viewFindViewById = viewInflate.findViewById(C16389R.id.widget_package_search_presenter);
            Intrinsics.m123813h(viewFindViewById, "null cannot be cast to non-null type android.view.ViewStub");
            View viewInflate2 = ((ViewStub) viewFindViewById).inflate();
            Intrinsics.m123813h(viewInflate2, "null cannot be cast to non-null type com.expedia.legacy.search.view.PackageSearchPresenter");
            setPackageSearchPresenter((PackageSearchPresenter) viewInflate2);
            getPackageSearchPresenter().setSearchViewModel(getPackagesSearchFragmentViewModel().getPackageSearchViewModel());
        }
    }

    private final boolean isSearchLocationBFFPackages() {
        return getSearchFormHelper().isSearchLocationPackagesBFFEnabled();
    }

    private final boolean isSharedUiSearchForm() {
        return getTnLEvaluator().isVariant(TnLMVTValue.SHARED_UI_PACKAGES_SEARCH_FORM, true) || getTnLEvaluator().isVariant(TnLMVTValue.SHARED_UI_PACKAGES_SEARCH_FORM_ROW, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit loadSuccess$lambda$20(final PackagesSearchFragment packagesSearchFragment, final PackageSearchParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Context context = packagesSearchFragment.getContext();
        Intrinsics.m123813h(context, "null cannot be cast to non-null type android.app.Activity");
        ((Activity) context).runOnUiThread(new Runnable() { // from class: com.expedia.packages.search.view.d
            @Override // java.lang.Runnable
            public final void run() {
                PackagesSearchFragment.loadSuccess$lambda$20$lambda$19(this.f53881d, params);
            }
        });
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadSuccess$lambda$20$lambda$19(PackagesSearchFragment packagesSearchFragment, PackageSearchParams packageSearchParams) {
        ABTestEvaluator abTestEvaluator = packagesSearchFragment.getPackageSearchPresenter().getSearchViewModel().getAbTestEvaluator();
        ABTest PackagesRecentSearches = AbacusUtils.PackagesRecentSearches;
        Intrinsics.checkNotNullExpressionValue(PackagesRecentSearches, "PackagesRecentSearches");
        if (abTestEvaluator.isVariant2(PackagesRecentSearches)) {
            return;
        }
        packagesSearchFragment.getPackageSearchPresenter().getSearchViewModel().getPreviousSearchParamsObservable().onNext(packageSearchParams);
    }

    public static /* synthetic */ PackageSearchParams tryGetPackageSearchParams$packages_release$default(PackagesSearchFragment packagesSearchFragment, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        return packagesSearchFragment.tryGetPackageSearchParams$packages_release(z14);
    }

    @NotNull
    public final ABTestEvaluator getAbTestEvaluator() {
        ABTestEvaluator aBTestEvaluator = this.abTestEvaluator;
        if (aBTestEvaluator != null) {
            return aBTestEvaluator;
        }
        Intrinsics.m123828w("abTestEvaluator");
        return null;
    }

    @NotNull
    public final PackageSearchPresenter getPackageSearchPresenter() {
        PackageSearchPresenter packageSearchPresenter = this.packageSearchPresenter;
        if (packageSearchPresenter != null) {
            return packageSearchPresenter;
        }
        Intrinsics.m123828w("packageSearchPresenter");
        return null;
    }

    @NotNull
    public final PackagesNavigationSource getPackagesNavSource() {
        PackagesNavigationSource packagesNavigationSource = this.packagesNavSource;
        if (packagesNavigationSource != null) {
            return packagesNavigationSource;
        }
        Intrinsics.m123828w("packagesNavSource");
        return null;
    }

    @NotNull
    public final PackagesSearchFragmentViewModel getPackagesSearchFragmentViewModel() {
        PackagesSearchFragmentViewModel packagesSearchFragmentViewModel = this.packagesSearchFragmentViewModel;
        if (packagesSearchFragmentViewModel != null) {
            return packagesSearchFragmentViewModel;
        }
        Intrinsics.m123828w("packagesSearchFragmentViewModel");
        return null;
    }

    @NotNull
    public final PackagesSharedViewModel getPkgSharedViewModel() {
        PackagesSharedViewModel packagesSharedViewModel = this.pkgSharedViewModel;
        if (packagesSharedViewModel != null) {
            return packagesSharedViewModel;
        }
        Intrinsics.m123828w("pkgSharedViewModel");
        return null;
    }

    @NotNull
    public final PointOfSaleSource getPointOfSaleSource() {
        PointOfSaleSource pointOfSaleSource = this.pointOfSaleSource;
        if (pointOfSaleSource != null) {
            return pointOfSaleSource;
        }
        Intrinsics.m123828w("pointOfSaleSource");
        return null;
    }

    @NotNull
    public final SearchFormHelper getSearchFormHelper() {
        SearchFormHelper searchFormHelper = this.searchFormHelper;
        if (searchFormHelper != null) {
            return searchFormHelper;
        }
        Intrinsics.m123828w("searchFormHelper");
        return null;
    }

    @NotNull
    public final SearchFormLogHelper getSearchFormLogHelper() {
        SearchFormLogHelper searchFormLogHelper = this.searchFormLogHelper;
        if (searchFormLogHelper != null) {
            return searchFormLogHelper;
        }
        Intrinsics.m123828w("searchFormLogHelper");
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

    @Override // com.expedia.bookings.androidcommon.utils.FragmentBackPress
    public boolean onBackPressed() {
        return this.packageSearchPresenter == null || !getPackageSearchPresenter().back();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        initSubscriptions();
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        getPkgSharedViewModel().setPackageLoadingScreenTracker(PkgLoadingScreen.SEARCH);
        if (isSharedUiSearchForm()) {
            this.searchView = createSharedUiPackagesSearchForm();
        } else {
            initializeSearchPresenter(inflater, container);
            getPackageSearchPresenter().setVisibility(0);
            PackageSearchParams packageSearchParamsTryGetPackageSearchParams$packages_release$default = tryGetPackageSearchParams$packages_release$default(this, false, 1, null);
            if (packageSearchParamsTryGetPackageSearchParams$packages_release$default != null) {
                getPackageSearchPresenter().getSearchViewModel().getPreviousSearchParamsObservable().onNext(packageSearchParamsTryGetPackageSearchParams$packages_release$default);
            } else {
                PackagesSearchParamsHistoryUtil packagesSearchParamsHistoryUtil = getPackageSearchPresenter().getSearchViewModel().getPackagesSearchParamsHistoryUtil();
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                packagesSearchParamsHistoryUtil.loadPreviousPackageSearchParams(contextRequireContext, this.loadSuccess);
            }
        }
        View view = this.searchView;
        if (view != null) {
            return view;
        }
        Intrinsics.m123828w("searchView");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        this.compositeDisposable.m264282e();
        if (this.packageSearchPresenter != null) {
            getPackageSearchPresenter().onDestroy();
        }
        super.onDestroy();
    }

    public final void onPackagesSearchFormAction(@NotNull InterfaceC45078k action, @NotNull Function1<? super ak2, Unit> onPackageType) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(onPackageType, "onPackageType");
        if (action instanceof InterfaceC45078k.c) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            InterfaceC45078k.c cVar = (InterfaceC45078k.c) action;
            getSearchFormLogHelper().logPackageOutput(PackageEvent.NEW_SEARCH_PARAMS_SHARED_UI, SearchFormLogHelperKt.toJson(cVar.getSearchParams()), string);
            PackageSearchParams packageSearchParamsConvertPackagesSearchParams = getSearchFormHelper().convertPackagesSearchParams(cVar.getSearchParams());
            PackageSearchViewModel packageSearchViewModel = getPackagesSearchFragmentViewModel().getPackageSearchViewModel();
            packageSearchViewModel.setPackageType(packageSearchParamsConvertPackagesSearchParams.getPackageType());
            packageSearchParamsConvertPackagesSearchParams.setHotelPartialDatesEnabled(Boolean.valueOf((packageSearchParamsConvertPackagesSearchParams.getHotelCheckInDate() == null || packageSearchParamsConvertPackagesSearchParams.getHotelCheckOutDate() == null) ? false : true));
            getSearchFormLogHelper().logPackageOutput(PackageEvent.NEW_SEARCH_PARAMS_EWE, SearchFormLogHelperKt.toJson(packageSearchParamsConvertPackagesSearchParams), string);
            getSearchFormLogHelper().logRumPackageOutputId(string);
            packageSearchViewModel.getPerformSearchObserver().onNext(packageSearchParamsConvertPackagesSearchParams);
            C84086k.m264625d(C4151y.m18797a(this), null, null, new PackagesSearchFragment$onPackagesSearchFormAction$1$1(this, packageSearchParamsConvertPackagesSearchParams, null), 3, null);
            return;
        }
        if (Intrinsics.m123810e(action, InterfaceC45078k.a.f181070a)) {
            getSearchFormLogHelper().logPackageEvent(PackageEvent.FALLBACK_LOADED);
            return;
        }
        if (Intrinsics.m123810e(action, InterfaceC45078k.b.f181071a)) {
            getSearchFormLogHelper().logPackageEvent(PackageEvent.NAVIGATION_ITEM_CLICK);
            requireActivity().getOnBackPressedDispatcher().m4808l();
        } else {
            if (!(action instanceof InterfaceC45078k.OnPackageTypeChanged)) {
                throw new NoWhenBranchMatchedException();
            }
            SearchFormLogHelper searchFormLogHelper = getSearchFormLogHelper();
            InterfaceC45078k.OnPackageTypeChanged onPackageTypeChanged = (InterfaceC45078k.OnPackageTypeChanged) action;
            ak2 packageType = onPackageTypeChanged.getPackageType();
            searchFormLogHelper.logPackageEventWithData(PackageEvent.PACKAGE_TYPE_CHANGED, packageType != null ? packageType.name() : null);
            onPackageType.invoke(onPackageTypeChanged.getPackageType());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        C10637Ui.setFullScreen(getContext(), true);
        super.onResume();
        handleSearchFormHelperInput();
    }

    public final void setAbTestEvaluator(@NotNull ABTestEvaluator aBTestEvaluator) {
        Intrinsics.checkNotNullParameter(aBTestEvaluator, "<set-?>");
        this.abTestEvaluator = aBTestEvaluator;
    }

    public final void setPackageSearchPresenter(@NotNull PackageSearchPresenter packageSearchPresenter) {
        Intrinsics.checkNotNullParameter(packageSearchPresenter, "<set-?>");
        this.packageSearchPresenter = packageSearchPresenter;
    }

    public final void setPackagesNavSource(@NotNull PackagesNavigationSource packagesNavigationSource) {
        Intrinsics.checkNotNullParameter(packagesNavigationSource, "<set-?>");
        this.packagesNavSource = packagesNavigationSource;
    }

    public final void setPackagesSearchFragmentViewModel(@NotNull PackagesSearchFragmentViewModel packagesSearchFragmentViewModel) {
        Intrinsics.checkNotNullParameter(packagesSearchFragmentViewModel, "<set-?>");
        this.packagesSearchFragmentViewModel = packagesSearchFragmentViewModel;
    }

    public final void setPkgSharedViewModel(@NotNull PackagesSharedViewModel packagesSharedViewModel) {
        Intrinsics.checkNotNullParameter(packagesSharedViewModel, "<set-?>");
        this.pkgSharedViewModel = packagesSharedViewModel;
    }

    public final void setPointOfSaleSource(@NotNull PointOfSaleSource pointOfSaleSource) {
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "<set-?>");
        this.pointOfSaleSource = pointOfSaleSource;
    }

    public final void setSearchFormHelper(@NotNull SearchFormHelper searchFormHelper) {
        Intrinsics.checkNotNullParameter(searchFormHelper, "<set-?>");
        this.searchFormHelper = searchFormHelper;
    }

    public final void setSearchFormLogHelper(@NotNull SearchFormLogHelper searchFormLogHelper) {
        Intrinsics.checkNotNullParameter(searchFormLogHelper, "<set-?>");
        this.searchFormLogHelper = searchFormLogHelper;
    }

    public final void setTnLEvaluator(@NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "<set-?>");
        this.tnLEvaluator = tnLEvaluator;
    }

    public final PackageSearchParams tryGetPackageSearchParams$packages_release(boolean isSoftPackages) {
        try {
            PackageSearchParams packageSearchParams = getPkgSharedViewModel().getPackageSearchParams();
            getSearchFormLogHelper().logPackageTryGetParamFromDeeplink(isSoftPackages, SearchFormLogHelperKt.toJson(packageSearchParams));
            return packageSearchParams;
        } catch (UninitializedPropertyAccessException unused) {
            return null;
        }
    }

    public static /* synthetic */ void getPackageSearchPresenter$annotations() {
    }
}
