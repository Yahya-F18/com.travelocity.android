package com.expedia.bookings.car.activity;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.C4092f1;
import androidx.view.C4095g1;
import androidx.view.C4098h1;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.car.activity.CarSearchActivity;
import com.expedia.bookings.car.p072vm.CarSearchViewModel;
import com.expedia.search.utils.CarSearchFormUtilsKt;
import com.expedia.search.utils.Key;
import com.expedia.search.utils.SearchFormHelper;
import com.expedia.search.utils.SearchFormLogHelper;
import com.expediagroup.egds.tokens.C18515R;
import java.text.ParseException;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.CarSearchCriteriaInput;
import oo2.AbstractC58143i;
import oo2.C58144i0;
import oo2.CarSearchParams;
import org.jetbrains.annotations.NotNull;
import p163d.C21021e;
import p607t1.C71323b;
import p658v0.C76975c;
import p692w4.AbstractC78835a;
import p723x0.C81225c;

/* compiled from: CarSearchActivity.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u0000 42\u00020\u0001:\u00014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0011\u0010\u0003R(\u0010\u0013\u001a\u00020\u00128\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b\u0013\u0010\u0014\u0012\u0004\b\u0019\u0010\u0003\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001f\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\"\u0010!\u001a\u00020 8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010(\u001a\u00020'8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001e\u00100\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010/0.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u001c\u00103\u001a\b\u0012\u0004\u0012\u0002020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00101¨\u00065"}, m122960d2 = {"Lcom/expedia/bookings/car/activity/CarSearchActivity;", "Lcom/expedia/bookings/androidcommon/ui/AbstractAppCompatActivity;", "<init>", "()V", "Loo2/a;", "carSearchParams", "Landroid/content/Context;", "context", "", "onSharedUISearchButtonClicked", "(Loo2/a;Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "ShowCarsSearchForm", "(Landroidx/compose/runtime/a;I)V", "onResume", "Landroidx/lifecycle/g1$c;", "viewModelFactory", "Landroidx/lifecycle/g1$c;", "getViewModelFactory", "()Landroidx/lifecycle/g1$c;", "setViewModelFactory", "(Landroidx/lifecycle/g1$c;)V", "getViewModelFactory$annotations", "Lcom/expedia/bookings/car/vm/CarSearchViewModel;", "carSearchViewModel$delegate", "Lkotlin/Lazy;", "getCarSearchViewModel", "()Lcom/expedia/bookings/car/vm/CarSearchViewModel;", "carSearchViewModel", "Lcom/expedia/search/utils/SearchFormHelper;", "searchFormHelper", "Lcom/expedia/search/utils/SearchFormHelper;", "getSearchFormHelper", "()Lcom/expedia/search/utils/SearchFormHelper;", "setSearchFormHelper", "(Lcom/expedia/search/utils/SearchFormHelper;)V", "Lcom/expedia/search/utils/SearchFormLogHelper;", "searchFormLogHelper", "Lcom/expedia/search/utils/SearchFormLogHelper;", "getSearchFormLogHelper", "()Lcom/expedia/search/utils/SearchFormLogHelper;", "setSearchFormLogHelper", "(Lcom/expedia/search/utils/SearchFormLogHelper;)V", "Ln0/i1;", "Lmd0/fy;", Key.SEARCH_INPUT, "Ln0/i1;", "", "resetForm", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class CarSearchActivity extends Hilt_CarSearchActivity {

    @NotNull
    private static final String CAR_FAIR_FINDER_URL = "carFairFinderPageUrl";

    /* renamed from: carSearchViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy carSearchViewModel;
    public SearchFormHelper searchFormHelper;
    public SearchFormLogHelper searchFormLogHelper;
    public C4095g1.c viewModelFactory;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @NotNull
    private InterfaceC53449i1<CarSearchCriteriaInput> searchInput = C53513x2.m167685f(null, null, 2, null);

    @NotNull
    private InterfaceC53449i1<Boolean> resetForm = C53513x2.m167685f(Boolean.FALSE, null, 2, null);

    /* compiled from: CarSearchActivity.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/car/activity/CarSearchActivity$Companion;", "", "<init>", "()V", "CAR_FAIR_FINDER_URL", "", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "url", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Intent createIntent(@NotNull Context context, String url) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) CarSearchActivity.class);
            intent.putExtra(CarSearchActivity.CAR_FAIR_FINDER_URL, url);
            return intent;
        }

        private Companion() {
        }
    }

    /* compiled from: CarSearchActivity.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.car.activity.CarSearchActivity$ShowCarsSearchForm$1 */
    public static final class C106781 implements Function2<InterfaceC3048a, Integer, Unit> {
        public C106781() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$7$lambda$4$lambda$3(CarSearchActivity carSearchActivity) {
            carSearchActivity.getOnBackPressedDispatcher().m4808l();
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$7$lambda$6$lambda$5(CarSearchActivity carSearchActivity, Context context, AbstractC58143i it) throws ParseException {
            Intrinsics.checkNotNullParameter(it, "it");
            if (it instanceof AbstractC58143i.a) {
                carSearchActivity.onSharedUISearchButtonClicked(((AbstractC58143i.a) it).getCarsSearchParams(), context);
            }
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
                C3049b.m12472S(2076838108, i14, -1, "com.expedia.bookings.car.activity.CarSearchActivity.ShowCarsSearchForm.<anonymous> (CarSearchActivity.kt:76)");
            }
            Object[] objArr = new Object[0];
            interfaceC3048a.mo12271u(-585442961);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(CarSearchActivity.this);
            final CarSearchActivity carSearchActivity = CarSearchActivity.this;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.bookings.car.activity.c
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CarSearchActivity.access$getResetForm$p(carSearchActivity);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) C81225c.m256795d(objArr, null, null, (Function0) objMo12199O, interfaceC3048a, 0, 6);
            interfaceC3048a.mo12271u(-585441734);
            CarSearchActivity carSearchActivity2 = CarSearchActivity.this;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = carSearchActivity2.searchInput;
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048a.mo12262r();
            final Context context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM6778d = C1882e.m6778d(companion2, C71323b.m223039a(C18515R.color.canvas__neutral__background_color, interfaceC3048a, 0), null, 2, null);
            final CarSearchActivity carSearchActivity3 = CarSearchActivity.this;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM6778d);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.mo12169B()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            CarSearchCriteriaInput carSearchCriteriaInput = (CarSearchCriteriaInput) interfaceC53449i12.getValue();
            Modifier modifierM7571f = C2043r1.m7571f(companion2, 0.0f, 1, null);
            String string = carSearchActivity3.getResources().getString(C9869R.string.cars);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            interfaceC3048a.mo12271u(2108971884);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(carSearchActivity3);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function0() { // from class: com.expedia.bookings.car.activity.d
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CarSearchActivity.C106781.invoke$lambda$7$lambda$4$lambda$3(carSearchActivity3);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            Function0 function0 = (Function0) objMo12199O3;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(2108974058);
            boolean zMo12203Q3 = interfaceC3048a.mo12203Q(carSearchActivity3) | interfaceC3048a.mo12203Q(context);
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (zMo12203Q3 || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function1() { // from class: com.expedia.bookings.car.activity.e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CarSearchActivity.C106781.invoke$lambda$7$lambda$6$lambda$5(carSearchActivity3, context, (AbstractC58143i) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O4);
            }
            interfaceC3048a.mo12262r();
            C58144i0.m181940z(modifierM7571f, carSearchCriteriaInput, interfaceC53449i1, string, true, false, null, null, null, function0, (Function1) objMo12199O4, interfaceC3048a, 221190, 0, 448);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    public CarSearchActivity() {
        final Function0 function0 = null;
        this.carSearchViewModel = new C4092f1(Reflection.m123839c(CarSearchViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.bookings.car.activity.CarSearchActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4098h1 invoke() {
                return this.getViewModelStore();
            }
        }, new Function0() { // from class: com.expedia.bookings.car.activity.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f48198d.getViewModelFactory();
            }
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.bookings.car.activity.CarSearchActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC78835a invoke() {
                AbstractC78835a abstractC78835a;
                Function0 function02 = function0;
                return (function02 == null || (abstractC78835a = (AbstractC78835a) function02.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : abstractC78835a;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShowCarsSearchForm$lambda$1(CarSearchActivity carSearchActivity, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        carSearchActivity.ShowCarsSearchForm(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final /* synthetic */ InterfaceC53449i1 access$getResetForm$p(CarSearchActivity carSearchActivity) {
        return carSearchActivity.resetForm;
    }

    private final CarSearchViewModel getCarSearchViewModel() {
        return (CarSearchViewModel) this.carSearchViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onSharedUISearchButtonClicked(CarSearchParams carSearchParams, Context context) throws ParseException {
        getCarSearchViewModel().updateCarSearchParams(carSearchParams);
        getCarSearchViewModel().onSearchButtonClick(context);
    }

    public final void ShowCarsSearchForm(InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1017351882);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(this) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1017351882, i15, -1, "com.expedia.bookings.car.activity.CarSearchActivity.ShowCarsSearchForm (CarSearchActivity.kt:74)");
            }
            kotlin.Function0.m31516e(C76975c.m241308e(2076838108, true, new C106781(), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.car.activity.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CarSearchActivity.ShowCarsSearchForm$lambda$1(this.f48196d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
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
    public final C4095g1.c getViewModelFactory() {
        C4095g1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.m123828w("viewModelFactory");
        return null;
    }

    @Override // com.expedia.bookings.car.activity.Hilt_CarSearchActivity, com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        C21021e.m61612b(this, null, C76975c.m241306c(-1912626174, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.car.activity.CarSearchActivity.onCreate.1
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
                    C3049b.m12472S(-1912626174, i14, -1, "com.expedia.bookings.car.activity.CarSearchActivity.onCreate.<anonymous> (CarSearchActivity.kt:67)");
                }
                CarSearchActivity.this.ShowCarsSearchForm(interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 1, null);
        getCarSearchViewModel().startCarPerformanceTracker();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        com.expedia.bookings.data.cars.CarSearchParams carSearchParams = getSearchFormHelper().getCarSearchParams();
        String timeFormat = getCarSearchViewModel().getTimeFormat();
        Intrinsics.checkNotNullExpressionValue(timeFormat, "<get-timeFormat>(...)");
        CarSearchCriteriaInput searchCriteriaInput = CarSearchFormUtilsKt.toSearchCriteriaInput(carSearchParams, timeFormat, getSearchFormLogHelper().getFirebaseCrashlyticsLogger());
        if (Intrinsics.m123810e(this.searchInput.getValue(), searchCriteriaInput)) {
            return;
        }
        this.searchInput.setValue(searchCriteriaInput);
        this.resetForm.setValue(Boolean.TRUE);
    }

    public final void setSearchFormHelper(@NotNull SearchFormHelper searchFormHelper) {
        Intrinsics.checkNotNullParameter(searchFormHelper, "<set-?>");
        this.searchFormHelper = searchFormHelper;
    }

    public final void setSearchFormLogHelper(@NotNull SearchFormLogHelper searchFormLogHelper) {
        Intrinsics.checkNotNullParameter(searchFormLogHelper, "<set-?>");
        this.searchFormLogHelper = searchFormLogHelper;
    }

    public final void setViewModelFactory(@NotNull C4095g1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }

    public static /* synthetic */ void getViewModelFactory$annotations() {
    }
}
