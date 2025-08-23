package com.expedia.bookings.mia.activity;

import android.os.Bundle;
import android.view.View;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.C4092f1;
import androidx.view.C4095g1;
import androidx.view.C4098h1;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity;
import com.expedia.bookings.mia.CampaignDetails;
import com.expedia.bookings.mia.MerchandisingDataItem;
import com.expedia.bookings.mia.MerchandisingOfferListAdapter;
import com.expedia.bookings.mia.MerchandisingScreenTracking;
import com.expedia.bookings.mia.MerchandisingToolBarOnScrollListener;
import com.expedia.bookings.mia.activity.MerchandisingOffersActivity;
import com.expedia.bookings.mia.arch.MerchandisingArchViewModel;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.bookings.utils.theme.AppThemeKt;
import com.expediagroup.egds.components.core.composables.C18450q;
import java.util.List;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import mc3.EGDSDialogButtonAttributes;
import mc3.EnumC46643c;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p692w4.AbstractC78835a;
import zs3.InterfaceC88517g;

/* compiled from: MerchandisingOffersActivity.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\u0019\u0010\f\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0018\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR(\u0010\u001f\u001a\u00020\u001e8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b\u001f\u0010 \u0012\u0004\b%\u0010\u0003\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001b\u0010+\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001b\u00100\u001a\u00020,8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010(\u001a\u0004\b.\u0010/R\u001b\u00106\u001a\u0002018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u001b\u0010;\u001a\u0002078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b8\u00103\u001a\u0004\b9\u0010:R\u001b\u0010@\u001a\u00020<8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b=\u00103\u001a\u0004\b>\u0010?¨\u0006A"}, m122960d2 = {"Lcom/expedia/bookings/mia/activity/MerchandisingOffersActivity;", "Lcom/expedia/bookings/androidcommon/ui/AbstractAppCompatActivity;", "<init>", "()V", "Lcom/expedia/bookings/mia/CampaignDetails;", "campaignDetails", "", "trackPageLoad", "(Lcom/expedia/bookings/mia/CampaignDetails;)V", "setToolbarTitle", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "NoOffersDialog", "(Landroidx/compose/runtime/a;I)V", "Lcom/expedia/bookings/mia/MerchandisingScreenTracking;", "tracking", "Lcom/expedia/bookings/mia/MerchandisingScreenTracking;", "getTracking", "()Lcom/expedia/bookings/mia/MerchandisingScreenTracking;", "setTracking", "(Lcom/expedia/bookings/mia/MerchandisingScreenTracking;)V", "Lcom/expedia/bookings/mia/MerchandisingOfferListAdapter;", "adapter", "Lcom/expedia/bookings/mia/MerchandisingOfferListAdapter;", "getAdapter", "()Lcom/expedia/bookings/mia/MerchandisingOfferListAdapter;", "setAdapter", "(Lcom/expedia/bookings/mia/MerchandisingOfferListAdapter;)V", "Landroidx/lifecycle/g1$c;", "viewModelFactory", "Landroidx/lifecycle/g1$c;", "getViewModelFactory", "()Landroidx/lifecycle/g1$c;", "setViewModelFactory", "(Landroidx/lifecycle/g1$c;)V", "getViewModelFactory$annotations", "Lcom/expedia/bookings/mia/arch/MerchandisingArchViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/expedia/bookings/mia/arch/MerchandisingArchViewModel;", "viewModel", "", "campaignId$delegate", "getCampaignId", "()Ljava/lang/String;", "campaignId", "Lcom/expedia/android/design/component/UDSToolbar;", "toolbar$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getToolbar", "()Lcom/expedia/android/design/component/UDSToolbar;", "toolbar", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView$delegate", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Landroidx/compose/ui/platform/ComposeView;", "composeView$delegate", "getComposeView", "()Landroidx/compose/ui/platform/ComposeView;", "composeView", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class MerchandisingOffersActivity extends AbstractAppCompatActivity {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(MerchandisingOffersActivity.class, "toolbar", "getToolbar()Lcom/expedia/android/design/component/UDSToolbar;", 0)), Reflection.m123848l(new PropertyReference1Impl(MerchandisingOffersActivity.class, "recyclerView", "getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;", 0)), Reflection.m123848l(new PropertyReference1Impl(MerchandisingOffersActivity.class, "composeView", "getComposeView()Landroidx/compose/ui/platform/ComposeView;", 0))};
    public static final int $stable = 8;
    public MerchandisingOfferListAdapter adapter;
    public MerchandisingScreenTracking tracking;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;
    public C4095g1.c viewModelFactory;

    /* renamed from: campaignId$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy campaignId = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.mia.activity.c
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MerchandisingOffersActivity.campaignId_delegate$lambda$1(this.f48870d);
        }
    });

    /* renamed from: toolbar$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty toolbar = KotterKnifeKt.bindView(this, C9869R.id.merchandising_toolbar);

    /* renamed from: recyclerView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty recyclerView = KotterKnifeKt.bindView(this, C9869R.id.merchandising_recyclerview);

    /* renamed from: composeView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty composeView = KotterKnifeKt.bindView(this, C9869R.id.merchandising_compose_view);

    /* compiled from: MerchandisingOffersActivity.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.mia.activity.MerchandisingOffersActivity$NoOffersDialog$1 */
    public static final class C120041 implements Function2<InterfaceC3048a, Integer, Unit> {
        public C120041() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MerchandisingOffersActivity merchandisingOffersActivity) {
            merchandisingOffersActivity.getOnBackPressedDispatcher().m4808l();
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(MerchandisingOffersActivity merchandisingOffersActivity) {
            merchandisingOffersActivity.getOnBackPressedDispatcher().m4808l();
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
                C3049b.m12472S(-1310544216, i14, -1, "com.expedia.bookings.mia.activity.MerchandisingOffersActivity.NoOffersDialog.<anonymous> (MerchandisingOffersActivity.kt:75)");
            }
            String string = MerchandisingOffersActivity.this.getString(C10001R.string.no_merch_offers_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = MerchandisingOffersActivity.this.getString(C10001R.string.no_merch_offers_body);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            EnumC46643c enumC46643c = EnumC46643c.f187444e;
            String string3 = MerchandisingOffersActivity.this.getString(C10001R.string.button_text_ok);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            interfaceC3048a.mo12271u(1718693767);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(MerchandisingOffersActivity.this);
            final MerchandisingOffersActivity merchandisingOffersActivity = MerchandisingOffersActivity.this;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.bookings.mia.activity.e
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MerchandisingOffersActivity.C120041.invoke$lambda$1$lambda$0(merchandisingOffersActivity);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr = {new EGDSDialogButtonAttributes(string3, true, (Function0) objMo12199O)};
            interfaceC3048a.mo12271u(1718697563);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(MerchandisingOffersActivity.this);
            final MerchandisingOffersActivity merchandisingOffersActivity2 = MerchandisingOffersActivity.this;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: com.expedia.bookings.mia.activity.f
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MerchandisingOffersActivity.C120041.invoke$lambda$3$lambda$2(merchandisingOffersActivity2);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C18450q.m46267d(string, string2, enumC46643c, eGDSDialogButtonAttributesArr, (Function0) objMo12199O2, interfaceC3048a, (EGDSDialogButtonAttributes.f187439d << 9) | 384);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: MerchandisingOffersActivity.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.expedia.bookings.mia.activity.MerchandisingOffersActivity$onCreate$2 */
    public /* synthetic */ class C120052 extends FunctionReferenceImpl implements Function1<List<MerchandisingDataItem>, Unit> {
        public C120052(Object obj) {
            super(1, obj, MerchandisingOfferListAdapter.class, "submitList", "submitList(Ljava/util/List;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<MerchandisingDataItem> list) {
            invoke2(list);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(List<MerchandisingDataItem> list) {
            ((MerchandisingOfferListAdapter) this.receiver).submitList(list);
        }
    }

    public MerchandisingOffersActivity() {
        final Function0 function0 = null;
        this.viewModel = new C4092f1(Reflection.m123839c(MerchandisingArchViewModel.class), new Function0<C4098h1>() { // from class: com.expedia.bookings.mia.activity.MerchandisingOffersActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C4098h1 invoke() {
                return this.getViewModelStore();
            }
        }, new Function0() { // from class: com.expedia.bookings.mia.activity.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f48869d.getViewModelFactory();
            }
        }, new Function0<AbstractC78835a>() { // from class: com.expedia.bookings.mia.activity.MerchandisingOffersActivity$special$$inlined$viewModels$default$3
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
    public static final Unit NoOffersDialog$lambda$3(MerchandisingOffersActivity merchandisingOffersActivity, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        merchandisingOffersActivity.NoOffersDialog(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String campaignId_delegate$lambda$1(MerchandisingOffersActivity merchandisingOffersActivity) {
        String stringExtra = merchandisingOffersActivity.getIntent().getStringExtra("campaignId");
        return stringExtra == null ? "" : stringExtra;
    }

    private final String getCampaignId() {
        return (String) this.campaignId.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ComposeView getComposeView() {
        return (ComposeView) this.composeView.getValue(this, $$delegatedProperties[2]);
    }

    private final RecyclerView getRecyclerView() {
        return (RecyclerView) this.recyclerView.getValue(this, $$delegatedProperties[1]);
    }

    private final UDSToolbar getToolbar() {
        return (UDSToolbar) this.toolbar.getValue(this, $$delegatedProperties[0]);
    }

    private final MerchandisingArchViewModel getViewModel() {
        return (MerchandisingArchViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setToolbarTitle(CampaignDetails campaignDetails) {
        getToolbar().setToolbarTitle(campaignDetails.getTitle().length() > 0 ? campaignDetails.getTitle() : campaignDetails.getSubtitle());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void trackPageLoad(CampaignDetails campaignDetails) {
        getTracking().trackListingPageLoad(campaignDetails.getRecommendedType(), campaignDetails.getMcicid());
    }

    public final void NoOffersDialog(InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2088536381);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(this) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2088536381, i15, -1, "com.expedia.bookings.mia.activity.MerchandisingOffersActivity.NoOffersDialog (MerchandisingOffersActivity.kt:73)");
            }
            AppThemeKt.AppTheme(C76975c.m241308e(-1310544216, true, new C120041(), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.mia.activity.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MerchandisingOffersActivity.NoOffersDialog$lambda$3(this.f48867d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @NotNull
    public final MerchandisingOfferListAdapter getAdapter() {
        MerchandisingOfferListAdapter merchandisingOfferListAdapter = this.adapter;
        if (merchandisingOfferListAdapter != null) {
            return merchandisingOfferListAdapter;
        }
        Intrinsics.m123828w("adapter");
        return null;
    }

    @NotNull
    public final MerchandisingScreenTracking getTracking() {
        MerchandisingScreenTracking merchandisingScreenTracking = this.tracking;
        if (merchandisingScreenTracking != null) {
            return merchandisingScreenTracking;
        }
        Intrinsics.m123828w("tracking");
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

    @Override // com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(C9869R.layout.activity_merchandising);
        getToolbar().setNavigationOnClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.mia.activity.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f48871d.onBackPressed();
            }
        });
        getToolbar().updateElevationOnScroll(true);
        getRecyclerView().setLayoutManager(new LinearLayoutManager(this));
        getRecyclerView().addOnScrollListener(new MerchandisingToolBarOnScrollListener(getToolbar(), getResources().getDimensionPixelOffset(C9869R.dimen.merchandising_scroll_offset_bound)));
        getRecyclerView().setAdapter(getAdapter());
        getViewModel().getCampaignDetailsWithOffersResponseLiveData().m18669j(this, new MerchandisingOffersActivity$sam$androidx_lifecycle_Observer$0(new C120052(getAdapter())));
        getViewModel().getCampaignDetailsResponseSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.mia.activity.MerchandisingOffersActivity.onCreate.3
            @Override // zs3.InterfaceC88517g
            public final void accept(CampaignDetails campaignDetails) {
                MerchandisingOffersActivity merchandisingOffersActivity = MerchandisingOffersActivity.this;
                Intrinsics.m123812g(campaignDetails);
                merchandisingOffersActivity.setToolbarTitle(campaignDetails);
                MerchandisingOffersActivity.this.trackPageLoad(campaignDetails);
            }
        });
        getViewModel().showLoadingDataItems();
        getViewModel().fetchCampaignWithOffersByCampaignId(getCampaignId());
        getViewModel().getShowNoResultsDialog().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.mia.activity.MerchandisingOffersActivity.onCreate.4
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                ComposeView composeView = MerchandisingOffersActivity.this.getComposeView();
                final MerchandisingOffersActivity merchandisingOffersActivity = MerchandisingOffersActivity.this;
                composeView.setContent(C76975c.m241306c(41228192, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.mia.activity.MerchandisingOffersActivity.onCreate.4.1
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
                            C3049b.m12472S(41228192, i14, -1, "com.expedia.bookings.mia.activity.MerchandisingOffersActivity.onCreate.<anonymous>.<anonymous> (MerchandisingOffersActivity.kt:69)");
                        }
                        merchandisingOffersActivity.NoOffersDialog(interfaceC3048a, 0);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }));
            }
        });
    }

    public final void setAdapter(@NotNull MerchandisingOfferListAdapter merchandisingOfferListAdapter) {
        Intrinsics.checkNotNullParameter(merchandisingOfferListAdapter, "<set-?>");
        this.adapter = merchandisingOfferListAdapter;
    }

    public final void setTracking(@NotNull MerchandisingScreenTracking merchandisingScreenTracking) {
        Intrinsics.checkNotNullParameter(merchandisingScreenTracking, "<set-?>");
        this.tracking = merchandisingScreenTracking;
    }

    public final void setViewModelFactory(@NotNull C4095g1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }

    public static /* synthetic */ void getViewModelFactory$annotations() {
    }
}
