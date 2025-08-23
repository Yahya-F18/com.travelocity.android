package com.expedia.p125lx.infosite.view;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ci1.LXOfferInputDataHelper;
import ci1.OfferTripAction;
import com.expedia.p125lx.infosite.data.LXInfositeParcelableParams;
import com.expedia.p125lx.infosite.view.NewLXInfositeActivity;
import com.expedia.p125lx.infosite.viewmodel.NewLXInfositeActivityViewModel;
import com.expedia.p125lx.main.LXActivity;
import com.expediagroup.egds.tokens.C18518c;
import db3.C21575f;
import di1.C21906g;
import gi1.C30152b;
import hz2.C33416e;
import java.util.ArrayList;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.Delegates;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import li1.LXOverviewDataHelper;
import md0.ActivityDateRangeInput;
import md0.DateInput;
import md0.EnumC47699f1;
import mi1.C52281i;
import mi1.C52283k;
import org.jetbrains.annotations.NotNull;
import p163d.C21021e;
import p658v0.C76975c;
import yh1.LXGalleryDataHelper;
import yi1.LXStaticDetailsDataHelper;
import zh1.C87354l;
import zh1.C87361s;
import zi1.C87472t;
import zi1.C87473u;

/* compiled from: NewLXInfositeActivity.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\u000b\u0010\fR+\u0010\u0015\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0017\u001a\u00020\u00168\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u001e\u001a\u00020\u001d8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010%\u001a\u00020$8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010,\u001a\u00020+8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101¨\u00062"}, m122960d2 = {"Lcom/expedia/lx/infosite/view/NewLXInfositeActivity;", "Landroidx/activity/ComponentActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/expedia/lx/infosite/data/LXInfositeParcelableParams;", "lxParams", "ScreenContent", "(Lcom/expedia/lx/infosite/data/LXInfositeParcelableParams;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/lx/infosite/viewmodel/NewLXInfositeActivityViewModel;", "<set-?>", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "getViewModel", "()Lcom/expedia/lx/infosite/viewmodel/NewLXInfositeActivityViewModel;", "setViewModel", "(Lcom/expedia/lx/infosite/viewmodel/NewLXInfositeActivityViewModel;)V", "viewModel", "Lgi1/b;", "viewModelFactory", "Lgi1/b;", "getViewModelFactory", "()Lgi1/b;", "setViewModelFactory", "(Lgi1/b;)V", "Lzh1/s;", "galleryViewModelFactory", "Lzh1/s;", "getGalleryViewModelFactory", "()Lzh1/s;", "setGalleryViewModelFactory", "(Lzh1/s;)V", "Lmi1/k;", "overviewViewModelFactory", "Lmi1/k;", "getOverviewViewModelFactory", "()Lmi1/k;", "setOverviewViewModelFactory", "(Lmi1/k;)V", "Lzi1/u;", "staticViewModelFactory", "Lzi1/u;", "getStaticViewModelFactory", "()Lzi1/u;", "setStaticViewModelFactory", "(Lzi1/u;)V", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class NewLXInfositeActivity extends Hilt_NewLXInfositeActivity {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123844h(new MutablePropertyReference1Impl(NewLXInfositeActivity.class, "viewModel", "getViewModel()Lcom/expedia/lx/infosite/viewmodel/NewLXInfositeActivityViewModel;", 0))};
    public static final int $stable = 8;
    public C87361s galleryViewModelFactory;
    public C52283k overviewViewModelFactory;
    public C87473u staticViewModelFactory;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel = Delegates.f160366a.m123904a();
    public C30152b viewModelFactory;

    /* compiled from: NewLXInfositeActivity.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.lx.infosite.view.NewLXInfositeActivity$ScreenContent$1 */
    public static final class C161371 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ LXInfositeParcelableParams $lxParams;
        final /* synthetic */ NewLXInfositeActivity this$0;

        public C161371(LXInfositeParcelableParams lXInfositeParcelableParams, NewLXInfositeActivity newLXInfositeActivity) {
            this.$lxParams = lXInfositeParcelableParams;
            this.this$0 = newLXInfositeActivity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$8$lambda$7$lambda$1$lambda$0(NewLXInfositeActivity newLXInfositeActivity, LXInfositeParcelableParams lXInfositeParcelableParams) {
            newLXInfositeActivity.getViewModel().getLxDependencySource().getNavigator().goToReviewsActivity(newLXInfositeActivity, lXInfositeParcelableParams.getActivityId(), "0");
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$8$lambda$7$lambda$6$lambda$3$lambda$2(NewLXInfositeActivity newLXInfositeActivity, String result) {
            Intrinsics.checkNotNullParameter(result, "result");
            newLXInfositeActivity.getViewModel().getPrepareCreateTripResponseStream().onNext(result);
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4(OfferTripAction offerTripAction) {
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
                C3049b.m12472S(-772151477, i14, -1, "com.expedia.lx.infosite.view.NewLXInfositeActivity.ScreenContent.<anonymous> (NewLXInfositeActivity.kt:63)");
            }
            final LXInfositeParcelableParams lXInfositeParcelableParams = this.$lxParams;
            if (lXInfositeParcelableParams != null) {
                final NewLXInfositeActivity newLXInfositeActivity = this.this$0;
                ArrayList arrayList = new ArrayList();
                if (lXInfositeParcelableParams.getShopWithPoints()) {
                    arrayList.add(EnumC47699f1.f190765h);
                }
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierM15206a = C3519q2.m15206a(ScrollKt.m6667f(C2043r1.m7571f(companion, 0.0f, 1, null), ScrollKt.m6664c(0, interfaceC3048a, 0, 1), false, null, false, 14, null), "sharedUIMigration");
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15206a);
                InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                if (interfaceC3048aM167455a.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                C2044s c2044s = C2044s.f10280a;
                C87354l.m274367v(new LXGalleryDataHelper(lXInfositeParcelableParams.getActivityId(), lXInfositeParcelableParams.getSearchParams().getActivityDateRangeInput()), null, newLXInfositeActivity.getGalleryViewModelFactory(), interfaceC3048a, (C87361s.f361694c << 6) | LXGalleryDataHelper.f352674c, 2);
                C52283k overviewViewModelFactory = newLXInfositeActivity.getOverviewViewModelFactory();
                String activityId = lXInfositeParcelableParams.getActivityId();
                interfaceC3048a.mo12271u(-1451322759);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(newLXInfositeActivity) | interfaceC3048a.mo12203Q(lXInfositeParcelableParams);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: com.expedia.lx.infosite.view.p
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return NewLXInfositeActivity.C161371.invoke$lambda$8$lambda$7$lambda$1$lambda$0(newLXInfositeActivity, lXInfositeParcelableParams);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C52281i.m164399q(null, new LXOverviewDataHelper(activityId, (Function0) objMo12199O, null, 4, null), null, overviewViewModelFactory, false, null, null, interfaceC3048a, (LXOverviewDataHelper.f176629d << 3) | (C52283k.f209299c << 9), 117);
                C87472t.m274786d(null, new LXStaticDetailsDataHelper(lXInfositeParcelableParams.getActivityId(), lXInfositeParcelableParams.getSearchParams().getActivityDateRangeInput()), newLXInfositeActivity.getStaticViewModelFactory(), interfaceC3048a, (LXStaticDetailsDataHelper.f352859c << 3) | (C87473u.f362153c << 6), 1);
                ActivityDateRangeInput activityDateRangeInput = lXInfositeParcelableParams.getSearchParams().getActivityDateRangeInput();
                DateInput startDate = activityDateRangeInput != null ? activityDateRangeInput.getStartDate() : null;
                interfaceC3048a.mo12271u(-1451296294);
                if (startDate != null) {
                    Modifier modifierM7348k = C1998d1.m7348k(companion, C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b));
                    LXOfferInputDataHelper lXOfferInputDataHelper = new LXOfferInputDataHelper(lXInfositeParcelableParams.getActivityId(), arrayList, null, null, null, 28, null);
                    C30152b viewModelFactory = newLXInfositeActivity.getViewModelFactory();
                    interfaceC3048a.mo12271u(-2057429662);
                    boolean zMo12203Q2 = interfaceC3048a.mo12203Q(newLXInfositeActivity);
                    Object objMo12199O2 = interfaceC3048a.mo12199O();
                    if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function1() { // from class: com.expedia.lx.infosite.view.q
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return NewLXInfositeActivity.C161371.invoke$lambda$8$lambda$7$lambda$6$lambda$3$lambda$2(newLXInfositeActivity, (String) obj);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O2);
                    }
                    Function1 function1 = (Function1) objMo12199O2;
                    interfaceC3048a.mo12262r();
                    interfaceC3048a.mo12271u(-2057424053);
                    Object objMo12199O3 = interfaceC3048a.mo12199O();
                    if (objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O3 = new Function1() { // from class: com.expedia.lx.infosite.view.r
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return NewLXInfositeActivity.C161371.invoke$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4((OfferTripAction) obj);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O3);
                    }
                    interfaceC3048a.mo12262r();
                    C21906g.m64309m(modifierM7348k, lXOfferInputDataHelper, viewModelFactory, null, function1, (Function1) objMo12199O3, interfaceC3048a, (LXOfferInputDataHelper.f42177f << 3) | 196608 | (C30152b.f112648c << 6), 8);
                }
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScreenContent$lambda$0(NewLXInfositeActivity newLXInfositeActivity, LXInfositeParcelableParams lXInfositeParcelableParams, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        newLXInfositeActivity.ScreenContent(lXInfositeParcelableParams, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public final void ScreenContent(final LXInfositeParcelableParams lXInfositeParcelableParams, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(418836662);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(lXInfositeParcelableParams) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(this) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(418836662, i15, -1, "com.expedia.lx.infosite.view.NewLXInfositeActivity.ScreenContent (NewLXInfositeActivity.kt:61)");
            }
            C21575f.m63402a(0, 0, C76975c.m241308e(-772151477, true, new C161371(lXInfositeParcelableParams, this), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 384, 3);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.lx.infosite.view.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NewLXInfositeActivity.ScreenContent$lambda$0(this.f53243d, lXInfositeParcelableParams, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @NotNull
    public final C87361s getGalleryViewModelFactory() {
        C87361s c87361s = this.galleryViewModelFactory;
        if (c87361s != null) {
            return c87361s;
        }
        Intrinsics.m123828w("galleryViewModelFactory");
        return null;
    }

    @NotNull
    public final C52283k getOverviewViewModelFactory() {
        C52283k c52283k = this.overviewViewModelFactory;
        if (c52283k != null) {
            return c52283k;
        }
        Intrinsics.m123828w("overviewViewModelFactory");
        return null;
    }

    @NotNull
    public final C87473u getStaticViewModelFactory() {
        C87473u c87473u = this.staticViewModelFactory;
        if (c87473u != null) {
            return c87473u;
        }
        Intrinsics.m123828w("staticViewModelFactory");
        return null;
    }

    @NotNull
    public final NewLXInfositeActivityViewModel getViewModel() {
        return (NewLXInfositeActivityViewModel) this.viewModel.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final C30152b getViewModelFactory() {
        C30152b c30152b = this.viewModelFactory;
        if (c30152b != null) {
            return c30152b;
        }
        Intrinsics.m123828w("viewModelFactory");
        return null;
    }

    @Override // com.expedia.p125lx.infosite.view.Hilt_NewLXInfositeActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        Parcelable parcelable;
        super.onCreate(savedInstanceState);
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        String arg_search_params = LXActivity.INSTANCE.getARG_SEARCH_PARAMS();
        if (Build.VERSION.SDK_INT >= 33) {
            parcelable = (Parcelable) intent.getParcelableExtra(arg_search_params, LXInfositeParcelableParams.class);
        } else {
            Parcelable parcelableExtra = intent.getParcelableExtra(arg_search_params);
            if (!(parcelableExtra instanceof LXInfositeParcelableParams)) {
                parcelableExtra = null;
            }
            parcelable = (LXInfositeParcelableParams) parcelableExtra;
        }
        final LXInfositeParcelableParams lXInfositeParcelableParams = (LXInfositeParcelableParams) parcelable;
        C21021e.m61612b(this, null, C76975c.m241306c(1263700329, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.lx.infosite.view.NewLXInfositeActivity.onCreate.1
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
                    C3049b.m12472S(1263700329, i14, -1, "com.expedia.lx.infosite.view.NewLXInfositeActivity.onCreate.<anonymous> (NewLXInfositeActivity.kt:54)");
                }
                C33416e c33416e = C33416e.f126056a;
                final NewLXInfositeActivity newLXInfositeActivity = NewLXInfositeActivity.this;
                final LXInfositeParcelableParams lXInfositeParcelableParams2 = lXInfositeParcelableParams;
                c33416e.m99020b(C76975c.m241308e(-1212685119, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.lx.infosite.view.NewLXInfositeActivity.onCreate.1.1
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
                            C3049b.m12472S(-1212685119, i15, -1, "com.expedia.lx.infosite.view.NewLXInfositeActivity.onCreate.<anonymous>.<anonymous> (NewLXInfositeActivity.kt:55)");
                        }
                        newLXInfositeActivity.ScreenContent(lXInfositeParcelableParams2, interfaceC3048a2, 0);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }, interfaceC3048a, 54), interfaceC3048a, (C33416e.f126058c << 3) | 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 1, null);
    }

    public final void setGalleryViewModelFactory(@NotNull C87361s c87361s) {
        Intrinsics.checkNotNullParameter(c87361s, "<set-?>");
        this.galleryViewModelFactory = c87361s;
    }

    public final void setOverviewViewModelFactory(@NotNull C52283k c52283k) {
        Intrinsics.checkNotNullParameter(c52283k, "<set-?>");
        this.overviewViewModelFactory = c52283k;
    }

    public final void setStaticViewModelFactory(@NotNull C87473u c87473u) {
        Intrinsics.checkNotNullParameter(c87473u, "<set-?>");
        this.staticViewModelFactory = c87473u;
    }

    public final void setViewModel(@NotNull NewLXInfositeActivityViewModel newLXInfositeActivityViewModel) {
        Intrinsics.checkNotNullParameter(newLXInfositeActivityViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[0], newLXInfositeActivityViewModel);
    }

    public final void setViewModelFactory(@NotNull C30152b c30152b) {
        Intrinsics.checkNotNullParameter(c30152b, "<set-?>");
        this.viewModelFactory = c30152b;
    }
}
