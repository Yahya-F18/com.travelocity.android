package com.expedia.p125lx.search;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC1524s;
import androidx.view.C1525t;
import androidx.view.C1527v;
import com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity;
import com.expedia.bookings.data.p075lx.LxSearchParams;
import com.expedia.bookings.utils.Constants;
import com.expedia.p125lx.C16007R;
import com.expedia.p125lx.common.SearchParamsInfo;
import com.expedia.p125lx.search.LXSearchActivity;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.Function0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.Delegates;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import md0.ActivitiySearchCriteriaInput;
import mo2.ActivitySearchParams;
import mo2.InterfaceC52671d;
import no2.C55756b0;
import org.jetbrains.annotations.NotNull;
import p163d.C21021e;
import p607t1.C71330i;
import p658v0.C76975c;

/* compiled from: LXSearchActivity.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013R+\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00148F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/lx/search/LXSearchActivity;", "Lcom/expedia/bookings/androidcommon/ui/AbstractAppCompatActivity;", "<init>", "()V", "", "onBackPressedClicked", "Lmo2/k;", "activitySearchParams", "onSharedUINewSearchParams", "(Lmo2/k;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "ShowActivitySearchForm", "(Landroidx/compose/runtime/a;I)V", "Lmo2/d;", "action", "onActivitySearchFormAction", "(Lmo2/d;)V", "Lcom/expedia/lx/search/LXSearchActivityViewModel;", "<set-?>", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "getViewModel", "()Lcom/expedia/lx/search/LXSearchActivityViewModel;", "setViewModel", "(Lcom/expedia/lx/search/LXSearchActivityViewModel;)V", "viewModel", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class LXSearchActivity extends AbstractAppCompatActivity {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123844h(new MutablePropertyReference1Impl(LXSearchActivity.class, "viewModel", "getViewModel()Lcom/expedia/lx/search/LXSearchActivityViewModel;", 0))};
    public static final int $stable = 8;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel = Delegates.f160366a.m123904a();

    /* compiled from: LXSearchActivity.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.lx.search.LXSearchActivity$ShowActivitySearchForm$1 */
    public static final class C162161 implements Function2<InterfaceC3048a, Integer, Unit> {
        public C162161() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(LXSearchActivity lXSearchActivity, InterfaceC52671d it) {
            Intrinsics.checkNotNullParameter(it, "it");
            lXSearchActivity.onActivitySearchFormAction(it);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1945313353, i14, -1, "com.expedia.lx.search.LXSearchActivity.ShowActivitySearchForm.<anonymous> (LXSearchActivity.kt:51)");
            }
            interfaceC3048a.mo12271u(-1740386926);
            LXSearchActivity lXSearchActivity = LXSearchActivity.this;
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(lXSearchActivity.getViewModel().getActivitySearchParams(), null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            LxSearchParams lxSearchParams = (LxSearchParams) ((InterfaceC53449i1) objMo12199O).getValue();
            ActivitiySearchCriteriaInput activitiySearchCriteriaInputConvertParamsToSearchCriteria = lxSearchParams != null ? LXSearchActivity.this.getViewModel().convertParamsToSearchCriteria(lxSearchParams) : null;
            String strM223057b = C71330i.m223057b(C16007R.string.lx_search_title, interfaceC3048a, 0);
            interfaceC3048a.mo12271u(-1740375435);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(LXSearchActivity.this);
            final LXSearchActivity lXSearchActivity2 = LXSearchActivity.this;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: com.expedia.lx.search.c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LXSearchActivity.C162161.invoke$lambda$3$lambda$2(lXSearchActivity2, (InterfaceC52671d) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C55756b0.m173951g(null, activitiySearchCriteriaInputConvertParamsToSearchCriteria, false, strM223057b, true, null, null, (Function1) objMo12199O2, interfaceC3048a, 24576, 101);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShowActivitySearchForm$lambda$2(LXSearchActivity lXSearchActivity, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        lXSearchActivity.ShowActivitySearchForm(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private final void onBackPressedClicked() {
        SearchParamsInfo defaultSearchParamsInfo;
        Intent intent = getIntent();
        LxSearchParams activitySearchParams = getViewModel().getActivitySearchParams();
        if (activitySearchParams == null || (defaultSearchParamsInfo = SearchParamsInfo.copy$default(getViewModel().prepareSearchParamsInfo(activitySearchParams), null, Constants.NOT_NULL_LOCATION, null, null, false, null, false, null, null, null, 1021, null)) == null) {
            defaultSearchParamsInfo = getViewModel().getDefaultSearchParamsInfo();
        }
        intent.putExtra(com.expedia.p125lx.common.Constants.ARG_SEARCH_PARAMS, defaultSearchParamsInfo);
        setResult(Constants.LX_BACK_RESULT_CODE, getIntent());
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0(LXSearchActivity lXSearchActivity, AbstractC1524s addCallback) {
        Intrinsics.checkNotNullParameter(addCallback, "$this$addCallback");
        lXSearchActivity.onBackPressedClicked();
        return Unit.f159932a;
    }

    private final void onSharedUINewSearchParams(ActivitySearchParams activitySearchParams) {
        LxSearchParams lxSearchParamsConvertActivitySearchParamsToLxSearchParams = getViewModel().convertActivitySearchParamsToLxSearchParams(activitySearchParams);
        getViewModel().updateSearchParams(lxSearchParamsConvertActivitySearchParamsToLxSearchParams);
        getIntent().putExtra(com.expedia.p125lx.common.Constants.ARG_SEARCH_PARAMS, getViewModel().prepareSearchParamsInfo(lxSearchParamsConvertActivitySearchParamsToLxSearchParams));
        setResult(Constants.LX_NEW_SEARCH_PARAMS_RESULT_CODE, getIntent());
        finish();
    }

    public final void ShowActivitySearchForm(InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(952193315);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(this) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(952193315, i15, -1, "com.expedia.lx.search.LXSearchActivity.ShowActivitySearchForm (LXSearchActivity.kt:49)");
            }
            Function0.m31516e(C76975c.m241308e(1945313353, true, new C162161(), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.lx.search.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LXSearchActivity.ShowActivitySearchForm$lambda$2(this.f53277d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @NotNull
    public final LXSearchActivityViewModel getViewModel() {
        return (LXSearchActivityViewModel) this.viewModel.getValue(this, $$delegatedProperties[0]);
    }

    public final void onActivitySearchFormAction(@NotNull InterfaceC52671d action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof InterfaceC52671d.OnNewSearchParams) {
            onSharedUINewSearchParams(((InterfaceC52671d.OnNewSearchParams) action).getSearchParams());
        } else {
            if (Intrinsics.m123810e(action, InterfaceC52671d.a.f210809a)) {
                return;
            }
            if (!Intrinsics.m123810e(action, InterfaceC52671d.b.f210810a)) {
                throw new NoWhenBranchMatchedException();
            }
            getOnBackPressedDispatcher().m4808l();
        }
    }

    @Override // com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        C1525t onBackPressedDispatcher = getOnBackPressedDispatcher();
        Intrinsics.checkNotNullExpressionValue(onBackPressedDispatcher, "<get-onBackPressedDispatcher>(...)");
        C1527v.m4823b(onBackPressedDispatcher, this, false, new Function1() { // from class: com.expedia.lx.search.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LXSearchActivity.onCreate$lambda$0(this.f53279d, (AbstractC1524s) obj);
            }
        }, 2, null);
        C21021e.m61612b(this, null, C76975c.m241306c(-1239487873, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.lx.search.LXSearchActivity.onCreate.2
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
                    C3049b.m12472S(-1239487873, i14, -1, "com.expedia.lx.search.LXSearchActivity.onCreate.<anonymous> (LXSearchActivity.kt:32)");
                }
                LXSearchActivity.this.ShowActivitySearchForm(interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 1, null);
    }

    public final void setViewModel(@NotNull LXSearchActivityViewModel lXSearchActivityViewModel) {
        Intrinsics.checkNotNullParameter(lXSearchActivityViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[0], lXSearchActivityViewModel);
    }
}
