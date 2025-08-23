package com.expedia.packages.psr.detailsPage.compose.lodging;

import af2.DetailsDialogAction;
import af2.EGDSDialogToolbar;
import af2.MoreDetailsTrigger;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.utils.DeviceUtils;
import com.expedia.bookings.data.packages.MultiItemSessionInfo;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.C15181R;
import com.expedia.packages.psr.detailsPage.compose.lodging.LoadLodgingContainerKt;
import com.expedia.packages.psr.detailsPage.p131vm.PackageDetailsPageEvent;
import com.expedia.packages.psr.detailsPage.p131vm.PackageDetailsPageState;
import com.expedia.packages.shared.data.PropertyNaturalKey;
import com.expedia.packages.shared.data.ShoppingPathPrimers;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expedia.profile.utils.RewardsTrackingProviderFactoryKt;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import di2.C22007u0;
import gh2.C30108w3;
import ig2.AbstractC34493x6;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import ke.ClientSideAnalytics;
import ke.UisPrimeClientSideAnalytics;
import kotlin.C20520z;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.FullScreenDialogData;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.MultiItemContextInput;
import md0.PackageUIProductHeaderPrimerInput;
import md0.PackageUIPropertyHeaderPrimerInput;
import md0.PropertySearchCriteriaInput;
import md0.SearchOfferInput;
import md0.ShoppingContextInput;
import md0.ak2;
import md0.vr0;
import md0.xb2;
import n93.C53878c;
import nd3.EnumC54975x;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;
import p497oy.LodgingAdaptExAnalyticsEvent;
import p607t1.C71330i;
import p658v0.C76975c;
import rk2.C65658g;
import rz2.C66892f0;
import rz2.C66903q;
import s72.C68042r;
import sy.LodgingPrepareCheckoutAction;
import sy.Offer;
import sy.RatePlan;
import sy.SelectPackageActionInput;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import zh2.AbstractC87370i;

/* compiled from: LoadLodgingContainer.kt */
@Metadata(m122959d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u001a;\u0010\n\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u001d\u0010\u0010\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011\u001a/\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0001¢\u0006\u0004\b\u001a\u0010\u001b\u001a/\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u001c2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0001¢\u0006\u0004\b\u001d\u0010\u001e\u001a/\u0010 \u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u001f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0001¢\u0006\u0004\b \u0010!\u001a+\u0010$\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\"2\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0001¢\u0006\u0004\b$\u0010%\u001a3\u0010'\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020&2\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0001¢\u0006\u0004\b'\u0010(\u001aQ\u00100\u001a\u00020\b2\u0006\u0010*\u001a\u00020)2\u000e\u0010-\u001a\n\u0012\u0004\u0012\u00020,\u0018\u00010+2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u0019\u001a\u00020\u00182\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\b0.H\u0001¢\u0006\u0004\b0\u00101\u001a\u001f\u00102\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010*\u001a\u00020)H\u0001¢\u0006\u0004\b2\u00103\u001a%\u00106\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e05*\b\u0012\u0004\u0012\u0002040+H\u0000¢\u0006\u0004\b6\u00107\u001a;\u00109\u001a\u00020\b2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\b0.2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\b\u00108\u001a\u0004\u0018\u00010\u000eH\u0001¢\u0006\u0004\b9\u0010:\u001aC\u0010<\u001a\u00020\b2\b\b\u0002\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020;2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b<\u0010=\u001a)\u0010C\u001a\u00020B2\u0006\u0010>\u001a\u00020\u000e2\u0006\u0010?\u001a\u00020\u000e2\b\u0010A\u001a\u0004\u0018\u00010@H\u0002¢\u0006\u0004\bC\u0010D\"\u001c\u0010E\u001a\b\u0012\u0004\u0012\u00020\b0.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010F\"\u001c\u0010G\u001a\b\u0012\u0004\u0012\u00020\b0.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010F\"\u001c\u0010H\u001a\b\u0012\u0004\u0012\u00020\b0.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010F¨\u0006K²\u0006\f\u0010I\u001a\u00020\u00028\nX\u008a\u0084\u0002²\u0006\f\u0010J\u001a\u00020\u00048\nX\u008a\u0084\u0002"}, m122960d2 = {"Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageState;", "state", "Lmd0/w23;", "searchCriteriaInput", "Lcom/expedia/packages/shared/data/ShoppingPathPrimers;", "shoppingPathPrimers", "Lkotlin/Function1;", "Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageEvent;", "", "action", "LoadLodgingContainer", "(Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageState;Lmd0/w23;Lcom/expedia/packages/shared/data/ShoppingPathPrimers;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Landroid/content/Context;", "context", "", "url", "launchURL", "(Landroid/content/Context;Ljava/lang/String;)V", "Lzh2/i$e;", "interaction", "", "isDarkMode", "Lcq1/z;", "dialogHelper", "Ltz2/v;", "tracking", "handleSummaryDetailsActionTrigger", "(Lzh2/i$e;ZLcq1/z;Ltz2/v;)V", "Lzh2/i$c;", "handleReviewsLinkInteraction", "(Lzh2/i$c;ZLcq1/z;Ltz2/v;)V", "Lzh2/i$a;", "handleChangeRoomInteraction", "(Lzh2/i$a;ZLcq1/z;Ltz2/v;)V", "Lzh2/i$g;", "detailsPageAction", "handleSummaryFooterViewButtonAction", "(Lzh2/i$g;Lkotlin/jvm/functions/Function1;)V", "Lzh2/i$f;", "handleSummaryDetailsLinkAction", "(Lzh2/i$f;Lkotlin/jvm/functions/Function1;Ltz2/v;)V", "Lsy/qt;", "ratePlan", "", "Loy/t0;", "eventList", "Lkotlin/Function0;", "hideDialogHelper", "handleChangeRoomReserveButton", "(Lsy/qt;Ljava/util/List;Lkotlin/jvm/functions/Function1;Ltz2/v;Lkotlin/jvm/functions/Function0;)V", "handleRoomDetailsReserveAnalytics", "(Ltz2/v;Lsy/qt;)V", "Lke/m4$a;", "", "toProperties", "(Ljava/util/List;)Ljava/util/Map;", GrowthMobileProviderImpl.MESSAGE, "handleChangeRoomError", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Ljava/lang/String;)V", "Lzh2/i;", "handleCardInteractions", "(ZLzh2/i;Lcq1/z;Ltz2/v;Lkotlin/jvm/functions/Function1;)V", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, "referrerID", "Lmd0/vr0;", ProductTemplateFailureEventKeys.EVENT_TYPE, "Lke/l;", "getAnalyticsData", "(Ljava/lang/String;Ljava/lang/String;Lmd0/vr0;)Lke/l;", "roomDetailsDialogLauncher", "Lkotlin/jvm/functions/Function2;", "reviewDialogLauncher", "changeRoomDialogLauncher", "criteriaInput", "shoppingPrimersData", "packages_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class LoadLodgingContainerKt {

    @NotNull
    private static Function2<? super InterfaceC3048a, ? super Integer, Unit> changeRoomDialogLauncher;

    @NotNull
    private static Function2<? super InterfaceC3048a, ? super Integer, Unit> reviewDialogLauncher;

    @NotNull
    private static Function2<? super InterfaceC3048a, ? super Integer, Unit> roomDetailsDialogLauncher;

    /* compiled from: LoadLodgingContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.packages.psr.detailsPage.compose.lodging.LoadLodgingContainerKt$LoadLodgingContainer$1 */
    public static final class C166661 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ Context $context;
        final /* synthetic */ PropertyNaturalKey $propertyNaturalKey;
        final /* synthetic */ PropertySearchCriteriaInput $searchCriteriaInput;

        public C166661(PropertyNaturalKey propertyNaturalKey, PropertySearchCriteriaInput propertySearchCriteriaInput, Context context) {
            this.$propertyNaturalKey = propertyNaturalKey;
            this.$searchCriteriaInput = propertySearchCriteriaInput;
            this.$context = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Context context, String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            LoadLodgingContainerKt.launchURL(context, url);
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
                C3049b.m12472S(-1476002254, i14, -1, "com.expedia.packages.psr.detailsPage.compose.lodging.LoadLodgingContainer.<anonymous> (LoadLodgingContainer.kt:96)");
            }
            ContextInput contextInputM209675E = C66892f0.m209675E(interfaceC3048a, 0);
            PropertyNaturalKey propertyNaturalKey = this.$propertyNaturalKey;
            String propertyId = propertyNaturalKey != null ? propertyNaturalKey.getPropertyId() : null;
            if (propertyId == null) {
                propertyId = "";
            }
            String str = propertyId;
            PropertySearchCriteriaInput propertySearchCriteriaInput = this.$searchCriteriaInput;
            Modifier modifierM7350m = C1998d1.m7350m(Modifier.INSTANCE, C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b), 0.0f, 2, null);
            interfaceC3048a.mo12271u(1762568620);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.$context);
            final Context context = this.$context;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.packages.psr.detailsPage.compose.lodging.j
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LoadLodgingContainerKt.C166661.invoke$lambda$1$lambda$0(context, (String) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C30108w3.m89780g0(contextInputM209675E, str, propertySearchCriteriaInput, modifierM7350m, (Function1) objMo12199O, null, null, null, interfaceC3048a, 0, 224);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: LoadLodgingContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.packages.psr.detailsPage.compose.lodging.LoadLodgingContainerKt$LoadLodgingContainer$2 */
    public static final class C166672 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ Function1<PackageDetailsPageEvent, Unit> $action;
        final /* synthetic */ Context $context;
        final /* synthetic */ InterfaceC53449i1<PropertySearchCriteriaInput> $criteriaInput$delegate;
        final /* synthetic */ C20520z $dialogHelper;
        final /* synthetic */ PropertyNaturalKey $propertyNaturalKey;
        final /* synthetic */ SearchOfferInput $searchOfferInput;
        final /* synthetic */ ShoppingContextInput $shoppingContextInput;
        final /* synthetic */ InterfaceC74590v $tracking;

        /* JADX WARN: Multi-variable type inference failed */
        public C166672(PropertyNaturalKey propertyNaturalKey, Context context, SearchOfferInput searchOfferInput, ShoppingContextInput shoppingContextInput, Function1<? super PackageDetailsPageEvent, Unit> function1, InterfaceC74590v interfaceC74590v, C20520z c20520z, InterfaceC53449i1<PropertySearchCriteriaInput> interfaceC53449i1) {
            this.$propertyNaturalKey = propertyNaturalKey;
            this.$context = context;
            this.$searchOfferInput = searchOfferInput;
            this.$shoppingContextInput = shoppingContextInput;
            this.$action = function1;
            this.$tracking = interfaceC74590v;
            this.$dialogHelper = c20520z;
            this.$criteriaInput$delegate = interfaceC53449i1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(InterfaceC74590v interfaceC74590v, final Function1 function1, final C20520z c20520z, AbstractC34493x6 action) {
            Intrinsics.checkNotNullParameter(action, "action");
            if (action instanceof AbstractC34493x6.c) {
                LoadLodgingContainerKt.handleChangeRoomReserveButton(((AbstractC34493x6.c) action).getRatePlan(), C41063f.m123527n(), new Function1() { // from class: com.expedia.packages.psr.detailsPage.compose.lodging.k
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LoadLodgingContainerKt.C166672.invoke$lambda$3$lambda$2$lambda$0(function1, (PackageDetailsPageEvent) obj);
                    }
                }, interfaceC74590v, new Function0() { // from class: com.expedia.packages.psr.detailsPage.compose.lodging.l
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LoadLodgingContainerKt.C166672.invoke$lambda$3$lambda$2$lambda$1(c20520z);
                    }
                });
            }
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2$lambda$0(Function1 function1, PackageDetailsPageEvent it) {
            Intrinsics.checkNotNullParameter(it, "it");
            function1.invoke(it);
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2$lambda$1(C20520z c20520z) {
            LoadLodgingContainerKt.LoadLodgingContainer$hideDialogHelper(c20520z);
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$4(C20520z c20520z) {
            LoadLodgingContainerKt.LoadLodgingContainer$hideDialogHelper(c20520z);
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
                C3049b.m12472S(-1001576375, i14, -1, "com.expedia.packages.psr.detailsPage.compose.lodging.LoadLodgingContainer.<anonymous> (LoadLodgingContainer.kt:141)");
            }
            PropertyNaturalKey propertyNaturalKey = this.$propertyNaturalKey;
            String propertyId = propertyNaturalKey != null ? propertyNaturalKey.getPropertyId() : null;
            if (propertyId == null) {
                propertyId = "";
            }
            PropertyNaturalKey propertyNaturalKey2 = this.$propertyNaturalKey;
            String roomTypeId = propertyNaturalKey2 != null ? propertyNaturalKey2.getRoomTypeId() : null;
            String str = roomTypeId == null ? "" : roomTypeId;
            boolean zIsTablet = DeviceUtils.isTablet(this.$context);
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            AbstractC46506w0.Present presentM146518b = companion.m146518b(LoadLodgingContainerKt.LoadLodgingContainer$lambda$1(this.$criteriaInput$delegate));
            AbstractC46506w0.Present presentM146518b2 = companion.m146518b(this.$searchOfferInput);
            AbstractC46506w0.Present presentM146518b3 = companion.m146518b(this.$shoppingContextInput);
            String strM223057b = C71330i.m223057b(C15181R.string.reserve, interfaceC3048a, 0);
            interfaceC3048a.mo12271u(1762634245);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.$action) | interfaceC3048a.mo12203Q(this.$tracking) | interfaceC3048a.mo12203Q(this.$dialogHelper);
            final InterfaceC74590v interfaceC74590v = this.$tracking;
            final Function1<PackageDetailsPageEvent, Unit> function1 = this.$action;
            final C20520z c20520z = this.$dialogHelper;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.packages.psr.detailsPage.compose.lodging.m
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LoadLodgingContainerKt.C166672.invoke$lambda$3$lambda$2(interfaceC74590v, function1, c20520z, (AbstractC34493x6) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function1 function12 = (Function1) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(1762650080);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.$dialogHelper);
            final C20520z c20520z2 = this.$dialogHelper;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: com.expedia.packages.psr.detailsPage.compose.lodging.n
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LoadLodgingContainerKt.C166672.invoke$lambda$5$lambda$4(c20520z2);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C22007u0.m64589b(null, null, null, propertyId, null, presentM146518b, presentM146518b2, presentM146518b3, null, true, true, null, null, null, null, null, null, false, null, null, null, str, zIsTablet, strM223057b, function12, (Function0) objMo12199O2, interfaceC3048a, 805306368, 6, 0, 2095383);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    static {
        ComposableSingletons$LoadLodgingContainerKt composableSingletons$LoadLodgingContainerKt = ComposableSingletons$LoadLodgingContainerKt.INSTANCE;
        roomDetailsDialogLauncher = composableSingletons$LoadLodgingContainerKt.m280028getLambda1$packages_release();
        reviewDialogLauncher = composableSingletons$LoadLodgingContainerKt.m280029getLambda2$packages_release();
        changeRoomDialogLauncher = composableSingletons$LoadLodgingContainerKt.m280030getLambda3$packages_release();
    }

    public static final void LoadLodgingContainer(@NotNull final PackageDetailsPageState state, @NotNull final PropertySearchCriteriaInput searchCriteriaInput, @NotNull final ShoppingPathPrimers shoppingPathPrimers, @NotNull final Function1<? super PackageDetailsPageEvent, Unit> action, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        String rawValue;
        InterfaceC3048a interfaceC3048a2;
        MultiItemSessionInfo changeRoom;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(searchCriteriaInput, "searchCriteriaInput");
        Intrinsics.checkNotNullParameter(shoppingPathPrimers, "shoppingPathPrimers");
        Intrinsics.checkNotNullParameter(action, "action");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1947858032);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(searchCriteriaInput) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(shoppingPathPrimers) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(action) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1947858032, i15, -1, "com.expedia.packages.psr.detailsPage.compose.lodging.LoadLodgingContainer (LoadLodgingContainer.kt:64)");
            }
            interfaceC3048aMo12172C.mo12271u(818401471);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(searchCriteriaInput, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(818404031);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(shoppingPathPrimers, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            ShoppingPathPrimers.PropertyPrimers propertyPrimers = LoadLodgingContainer$lambda$3(interfaceC53449i12).getPropertyPrimers();
            PropertyNaturalKey propertyNaturalKey = propertyPrimers != null ? propertyPrimers.getPropertyNaturalKey() : null;
            interfaceC3048aMo12172C.mo12271u(818409857);
            C20520z c20520z = new C20520z();
            c20520z.m59846d(interfaceC3048aMo12172C, C20520z.f70476c);
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            boolean zM10476a = C2654u.m10476a(interfaceC3048aMo12172C, 0);
            AbstractC46506w0.Companion companion2 = AbstractC46506w0.INSTANCE;
            String sessionId = LoadLodgingContainer$lambda$3(interfaceC53449i12).getSessionId();
            String str = sessionId == null ? "" : sessionId;
            ak2.Companion companion3 = ak2.INSTANCE;
            ShoppingPathPrimers.PropertyPrimers propertyPrimers2 = LoadLodgingContainer$lambda$3(interfaceC53449i12).getPropertyPrimers();
            if (propertyPrimers2 == null || (changeRoom = propertyPrimers2.getChangeRoom()) == null || (rawValue = changeRoom.getPackageType()) == null) {
                rawValue = ak2.f187879h.getRawValue();
            }
            ShoppingContextInput shoppingContextInput = new ShoppingContextInput(companion2.m146518b(new MultiItemContextInput(str, companion3.m147297d(rawValue), null, 4, null)));
            String roomTypeId = propertyNaturalKey != null ? propertyNaturalKey.getRoomTypeId() : null;
            if (roomTypeId == null) {
                roomTypeId = "";
            }
            AbstractC46506w0.Present presentM146518b = companion2.m146518b(roomTypeId);
            String ratePlanId = propertyNaturalKey != null ? propertyNaturalKey.getRatePlanId() : null;
            SearchOfferInput searchOfferInput = new SearchOfferInput(null, null, companion2.m146518b(ratePlanId != null ? ratePlanId : ""), presentM146518b, 3, null);
            reviewDialogLauncher = C76975c.m241308e(-1476002254, true, new C166661(propertyNaturalKey, searchCriteriaInput, context), interfaceC3048aMo12172C, 54);
            PropertyNaturalKey propertyNaturalKey2 = propertyNaturalKey;
            LoadLodgingContainer$updateChangeRoomDialogLauncher(context, state, propertyNaturalKey2, searchCriteriaInput, searchOfferInput, shoppingContextInput, action, tracking, c20520z);
            roomDetailsDialogLauncher = C76975c.m241308e(-1001576375, true, new C166672(propertyNaturalKey2, context, searchOfferInput, shoppingContextInput, action, tracking, c20520z, interfaceC53449i1), interfaceC3048aMo12172C, 54);
            Modifier.Companion companion4 = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion4, "DetailsLodgingCard");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion5 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion5.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion5.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion5.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion5.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion5.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C65658g.m205321b(null, new PackageUIProductHeaderPrimerInput(null, null, null, null, companion2.m146519c(new PackageUIPropertyHeaderPrimerInput(xb2.f206021k)), 15, null), null, null, null, false, null, null, null, C3519q2.m15206a(companion4, "PrebundleLodgingHeader"), interfaceC3048a2, 805306368, 509);
            C53878c.m168816a(null, null, null, C76975c.m241308e(1395261856, true, new LoadLodgingContainerKt$LoadLodgingContainer$3$1(propertyNaturalKey2, shoppingContextInput, searchOfferInput, context, zM10476a, c20520z, tracking, action, interfaceC53449i1), interfaceC3048a2, 54), interfaceC3048a2, 3072, 7);
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.packages.psr.detailsPage.compose.lodging.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LoadLodgingContainerKt.LoadLodgingContainer$lambda$6(state, searchCriteriaInput, shoppingPathPrimers, action, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void LoadLodgingContainer$hideDialogHelper(C20520z c20520z) {
        c20520z.m59847g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PropertySearchCriteriaInput LoadLodgingContainer$lambda$1(InterfaceC53449i1<PropertySearchCriteriaInput> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    private static final ShoppingPathPrimers LoadLodgingContainer$lambda$3(InterfaceC53449i1<ShoppingPathPrimers> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LoadLodgingContainer$lambda$6(PackageDetailsPageState packageDetailsPageState, PropertySearchCriteriaInput propertySearchCriteriaInput, ShoppingPathPrimers shoppingPathPrimers, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        LoadLodgingContainer(packageDetailsPageState, propertySearchCriteriaInput, shoppingPathPrimers, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private static final void LoadLodgingContainer$updateChangeRoomDialogLauncher(Context context, PackageDetailsPageState packageDetailsPageState, PropertyNaturalKey propertyNaturalKey, PropertySearchCriteriaInput propertySearchCriteriaInput, SearchOfferInput searchOfferInput, ShoppingContextInput shoppingContextInput, Function1<? super PackageDetailsPageEvent, Unit> function1, InterfaceC74590v interfaceC74590v, C20520z c20520z) {
        changeRoomDialogLauncher = C76975c.m241306c(1997288609, true, new C16669xda9061b2(context, packageDetailsPageState, propertyNaturalKey, propertySearchCriteriaInput, searchOfferInput, shoppingContextInput, function1, interfaceC74590v, c20520z));
    }

    private static final ClientSideAnalytics getAnalyticsData(String str, String str2, vr0 vr0Var) {
        if (vr0Var == null) {
            vr0Var = vr0.f205000g;
        }
        return new ClientSideAnalytics(str, str2, vr0Var);
    }

    public static final void handleCardInteractions(boolean z14, @NotNull AbstractC87370i interaction, @NotNull C20520z dialogHelper, @NotNull InterfaceC74590v tracking, @NotNull Function1<? super PackageDetailsPageEvent, Unit> detailsPageAction) {
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        Intrinsics.checkNotNullParameter(dialogHelper, "dialogHelper");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(detailsPageAction, "detailsPageAction");
        if (interaction instanceof AbstractC87370i.e) {
            handleSummaryDetailsActionTrigger((AbstractC87370i.e) interaction, z14, dialogHelper, tracking);
            return;
        }
        if (interaction instanceof AbstractC87370i.c) {
            handleReviewsLinkInteraction((AbstractC87370i.c) interaction, z14, dialogHelper, tracking);
            return;
        }
        if (interaction instanceof AbstractC87370i.ChangeRoomInteraction) {
            handleChangeRoomInteraction((AbstractC87370i.ChangeRoomInteraction) interaction, z14, dialogHelper, tracking);
        } else if (interaction instanceof AbstractC87370i.SummaryFooterViewButtonAction) {
            handleSummaryFooterViewButtonAction((AbstractC87370i.SummaryFooterViewButtonAction) interaction, detailsPageAction);
        } else if (interaction instanceof AbstractC87370i.f) {
            handleSummaryDetailsLinkAction((AbstractC87370i.f) interaction, detailsPageAction, tracking);
        }
    }

    public static /* synthetic */ void handleCardInteractions$default(boolean z14, AbstractC87370i abstractC87370i, C20520z c20520z, InterfaceC74590v interfaceC74590v, Function1 function1, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        handleCardInteractions(z14, abstractC87370i, c20520z, interfaceC74590v, function1);
    }

    public static final void handleChangeRoomError(@NotNull Function0<Unit> hideDialogHelper, @NotNull Function1<? super PackageDetailsPageEvent, Unit> action, String str) {
        Intrinsics.checkNotNullParameter(hideDialogHelper, "hideDialogHelper");
        Intrinsics.checkNotNullParameter(action, "action");
        hideDialogHelper.invoke();
        if (str == null) {
            str = "";
        }
        action.invoke(new PackageDetailsPageEvent.ChangeRoomError(str));
    }

    public static final void handleChangeRoomInteraction(@NotNull final AbstractC87370i.ChangeRoomInteraction interaction, boolean z14, @NotNull C20520z dialogHelper, @NotNull final InterfaceC74590v tracking) {
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        Intrinsics.checkNotNullParameter(dialogHelper, "dialogHelper");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        dialogHelper.m59848h(new FullScreenDialogData(interaction.getLabel(), null, null, z14 ? EnumC54975x.f217496e : EnumC54975x.f217497f, null, new Function0() { // from class: com.expedia.packages.psr.detailsPage.compose.lodging.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LoadLodgingContainerKt.handleChangeRoomInteraction$lambda$10(tracking, interaction);
            }
        }, changeRoomDialogLauncher, 0, interaction.getCloseAccessibility(), 150, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleChangeRoomInteraction$lambda$10(InterfaceC74590v interfaceC74590v, AbstractC87370i.ChangeRoomInteraction changeRoomInteraction) {
        C68042r.m213549l(interfaceC74590v, changeRoomInteraction.getCloseAnalytics());
        return Unit.f159932a;
    }

    public static final void handleChangeRoomReserveButton(@NotNull RatePlan ratePlan, List<LodgingAdaptExAnalyticsEvent> list, @NotNull Function1<? super PackageDetailsPageEvent, Unit> action, @NotNull InterfaceC74590v tracking, @NotNull Function0<Unit> hideDialogHelper) {
        SelectPackageActionInput selectPackageActionInput;
        Offer offer;
        LodgingAdaptExAnalyticsEvent lodgingAdaptExAnalyticsEvent;
        LodgingAdaptExAnalyticsEvent.ClientSideAnalytics clientSideAnalytics;
        UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics;
        Intrinsics.checkNotNullParameter(ratePlan, "ratePlan");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(hideDialogHelper, "hideDialogHelper");
        if (list != null && (lodgingAdaptExAnalyticsEvent = (LodgingAdaptExAnalyticsEvent) CollectionsKt.m123365x0(list, 0)) != null && (clientSideAnalytics = lodgingAdaptExAnalyticsEvent.getClientSideAnalytics()) != null && (uisPrimeClientSideAnalytics = clientSideAnalytics.getUisPrimeClientSideAnalytics()) != null) {
            String linkName = uisPrimeClientSideAnalytics.getLinkName();
            if (linkName == null) {
                linkName = "";
            }
            String referrerId = uisPrimeClientSideAnalytics.getReferrerId();
            if (referrerId == null) {
                referrerId = "";
            }
            C68042r.m213549l(tracking, getAnalyticsData(linkName, referrerId, vr0.f205000g));
        }
        handleRoomDetailsReserveAnalytics(tracking, ratePlan);
        RatePlan.PriceDetail priceDetail = (RatePlan.PriceDetail) CollectionsKt.firstOrNull(ratePlan.m221648q());
        String packageOfferId = null;
        Offer.Action action2 = (priceDetail == null || (offer = priceDetail.getOffer()) == null) ? null : offer.getAction();
        if (action2 != null && (selectPackageActionInput = action2.getSelectPackageActionInput()) != null) {
            packageOfferId = selectPackageActionInput.getPackageOfferId();
        }
        action.invoke(new PackageDetailsPageEvent.RoomDetailsRoomUpdate(packageOfferId != null ? packageOfferId : ""));
        hideDialogHelper.invoke();
    }

    public static final void handleReviewsLinkInteraction(@NotNull final AbstractC87370i.c interaction, boolean z14, @NotNull C20520z dialogHelper, @NotNull final InterfaceC74590v tracking) {
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        Intrinsics.checkNotNullParameter(dialogHelper, "dialogHelper");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        dialogHelper.m59848h(new FullScreenDialogData(null, null, null, z14 ? EnumC54975x.f217496e : EnumC54975x.f217497f, null, new Function0() { // from class: com.expedia.packages.psr.detailsPage.compose.lodging.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LoadLodgingContainerKt.handleReviewsLinkInteraction$lambda$9(tracking, interaction);
            }
        }, reviewDialogLauncher, 0, interaction.getCloseAccessibility(), 150, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleReviewsLinkInteraction$lambda$9(InterfaceC74590v interfaceC74590v, AbstractC87370i.c cVar) {
        C68042r.m213549l(interfaceC74590v, cVar.getCloseAnalytics());
        return Unit.f159932a;
    }

    public static final void handleRoomDetailsReserveAnalytics(@NotNull InterfaceC74590v tracking, @NotNull RatePlan ratePlan) {
        Map<String, String> mapM123590j;
        Offer offer;
        Offer.LodgingPrepareCheckout lodgingPrepareCheckout;
        Offer.Action1 action;
        LodgingPrepareCheckoutAction lodgingPrepareCheckoutAction;
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(ratePlan, "ratePlan");
        RatePlan.PriceDetail priceDetail = (RatePlan.PriceDetail) CollectionsKt.firstOrNull(ratePlan.m221648q());
        List<LodgingPrepareCheckoutAction.MoreDetailsAnalyticsList> listM219288e = (priceDetail == null || (offer = priceDetail.getOffer()) == null || (lodgingPrepareCheckout = offer.getLodgingPrepareCheckout()) == null || (action = lodgingPrepareCheckout.getAction()) == null || (lodgingPrepareCheckoutAction = action.getLodgingPrepareCheckoutAction()) == null) ? null : lodgingPrepareCheckoutAction.m219288e();
        if (listM219288e != null) {
            Iterator<T> it = listM219288e.iterator();
            while (it.hasNext()) {
                UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics = ((LodgingPrepareCheckoutAction.MoreDetailsAnalyticsList) it.next()).getUisPrimeClientSideAnalytics();
                String referrerId = uisPrimeClientSideAnalytics.getReferrerId();
                String linkName = uisPrimeClientSideAnalytics.getLinkName();
                String rawValue = vr0.f205000g.getRawValue();
                List<UisPrimeClientSideAnalytics.UisPrimeMessage> listM120756c = uisPrimeClientSideAnalytics.m120756c();
                if (listM120756c.isEmpty()) {
                    listM120756c = null;
                }
                if (listM120756c == null || (mapM123590j = toProperties(listM120756c)) == null) {
                    mapM123590j = C41077t.m123590j();
                }
                tracking.trackEvent(referrerId, linkName, rawValue, mapM123590j);
            }
        }
    }

    public static final void handleSummaryDetailsActionTrigger(@NotNull AbstractC87370i.e interaction, boolean z14, @NotNull C20520z dialogHelper, @NotNull final InterfaceC74590v tracking) {
        af2.ClientSideAnalytics analytics;
        af2.ClientSideAnalytics analytics2;
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        Intrinsics.checkNotNullParameter(dialogHelper, "dialogHelper");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        final DetailsDialogAction dialogAction = interaction.getDialogAction();
        EGDSDialogToolbar egdsDialogToolbar = dialogAction.getEgdsDialogToolbar();
        String linkName = null;
        dialogHelper.m59848h(new FullScreenDialogData(egdsDialogToolbar != null ? egdsDialogToolbar.getTitle() : null, null, null, z14 ? EnumC54975x.f217496e : EnumC54975x.f217497f, null, new Function0() { // from class: com.expedia.packages.psr.detailsPage.compose.lodging.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LoadLodgingContainerKt.handleSummaryDetailsActionTrigger$lambda$8(tracking, dialogAction);
            }
        }, roomDetailsDialogLauncher, 0, null, 406, null));
        MoreDetailsTrigger moreDetailsTrigger = dialogAction.getMoreDetailsTrigger();
        String linkName2 = (moreDetailsTrigger == null || (analytics2 = moreDetailsTrigger.getAnalytics()) == null) ? null : analytics2.getLinkName();
        if (linkName2 == null) {
            linkName2 = "";
        }
        MoreDetailsTrigger moreDetailsTrigger2 = dialogAction.getMoreDetailsTrigger();
        if (moreDetailsTrigger2 != null && (analytics = moreDetailsTrigger2.getAnalytics()) != null) {
            linkName = analytics.getLinkName();
        }
        C68042r.m213549l(tracking, getAnalyticsData(linkName2, linkName != null ? linkName : "", vr0.f205000g));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleSummaryDetailsActionTrigger$lambda$8(InterfaceC74590v interfaceC74590v, DetailsDialogAction detailsDialogAction) {
        af2.ClientSideAnalytics closeAnalytics = detailsDialogAction.getCloseAnalytics();
        String linkName = closeAnalytics != null ? closeAnalytics.getLinkName() : null;
        if (linkName == null) {
            linkName = "";
        }
        af2.ClientSideAnalytics closeAnalytics2 = detailsDialogAction.getCloseAnalytics();
        String referrerID = closeAnalytics2 != null ? closeAnalytics2.getReferrerID() : null;
        C68042r.m213549l(interfaceC74590v, getAnalyticsData(linkName, referrerID != null ? referrerID : "", vr0.f205000g));
        return Unit.f159932a;
    }

    public static final void handleSummaryDetailsLinkAction(@NotNull AbstractC87370i.f interaction, @NotNull Function1<? super PackageDetailsPageEvent, Unit> detailsPageAction, @NotNull InterfaceC74590v tracking) {
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        Intrinsics.checkNotNullParameter(detailsPageAction, "detailsPageAction");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        C68042r.m213549l(tracking, getAnalyticsData(interaction.getLinkAction().getAnalytics().getClientSideAnalytics().getLinkName(), interaction.getLinkAction().getAnalytics().getClientSideAnalytics().getReferrerId(), vr0.f205000g));
        detailsPageAction.invoke(new PackageDetailsPageEvent.SummaryDetailsLinkAction(interaction.getLinkAction()));
    }

    public static final void handleSummaryFooterViewButtonAction(@NotNull AbstractC87370i.SummaryFooterViewButtonAction interaction, @NotNull Function1<? super PackageDetailsPageEvent, Unit> detailsPageAction) {
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        Intrinsics.checkNotNullParameter(detailsPageAction, "detailsPageAction");
        detailsPageAction.invoke(new PackageDetailsPageEvent.SummaryFooterViewButtonAction(interaction.getActionId(), interaction.getPayLoad()));
    }

    public static final void launchURL(@NotNull Context context, @NotNull String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intent intent = new Intent();
        intent.setClassName(context, "com.expedia.bookings.activity.DeepLinkWebViewActivity");
        intent.putExtra(Constants.ARG_USE_WEB_VIEW_TITLE, true);
        intent.putExtra(Constants.ARG_URL, url);
        C0149a.startActivity(context, intent, null);
    }

    @NotNull
    public static final Map<String, String> toProperties(@NotNull List<UisPrimeClientSideAnalytics.UisPrimeMessage> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<UisPrimeClientSideAnalytics.UisPrimeMessage> list2 = list;
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(list2, 10)), 16));
        for (UisPrimeClientSideAnalytics.UisPrimeMessage uisPrimeMessage : list2) {
            Pair pairM122991a = TuplesKt.m122991a(uisPrimeMessage.getSchemaName(), uisPrimeMessage.getMessageContent());
            linkedHashMap.put(pairM122991a.m122970e(), pairM122991a.m122971f());
        }
        return C41077t.m123598r(linkedHashMap, new Pair(RewardsTrackingProviderFactoryKt.EVENTS, RewardsTrackingProviderFactoryKt.ANALYTICS_MICRO_MESSAGES));
    }
}
