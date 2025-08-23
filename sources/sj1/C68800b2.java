package sj1;

import ak1.C1246b;
import ak1.InterfaceC1248d;
import android.content.Context;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.material.C2749h3;
import androidx.compose.material.EnumC2739f3;
import androidx.compose.material.EnumC2754i3;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18467w0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.components.core.composables.avatar.C18407a;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import db3.C21575f;
import db3.C21584o;
import du3.C23268a;
import ge.EgdsButton;
import hb2.C31739k2;
import java.util.Iterator;
import java.util.List;
import kb2.C39129y1;
import kb2.TripsSaveItemVM;
import kb2.TripsViewData;
import ke.Image;
import kotlin.C36733c2;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md0.mt0;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p237fc.AffiliatesBadgeFragment;
import p237fc.AffiliatesCarouselFragment;
import p237fc.AffiliatesCreatorShopFragment;
import p237fc.AffiliatesExpandoTextActionFragment;
import p237fc.AffiliatesRemoveTripItemActionFragment;
import p237fc.AffiliatesSaveTripItemActionFragment;
import p237fc.AffiliatesTravelerCollectionDetailsSuccessResponseFragment;
import p237fc.AffiliatesTravelerCollectionFragment;
import p237fc.AffiliatesTravelerCollectionItemFragment;
import p237fc.AffiliatesTravelerCollectionItemLodgingInfoFragment;
import p237fc.AffiliatesTripsSaveItemFragment;
import p307i2.C33529t;
import p378kc.AffiliatesButtonAction;
import p378kc.AffiliatesCloseAction;
import p378kc.AffiliatesInteractionAnalyticEvent;
import p378kc.AffiliatesNavigateAction;
import p378kc.AffiliatesOutwardLinkAction;
import p396l2.C42759h;
import p497oy.LodgingEnrichedMessage;
import p497oy.LodgingPriceSection;
import p587rx.DisplayPrice;
import p587rx.PriceDisplayMessage;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pk1.C60483r;
import qc3.AbstractC62206h;
import rz2.C66903q;
import s30.TripsButton;
import s30.TripsButtonFields;
import s30.TripsInlineActionToast;
import s30.TripsSaveItem;
import s30.TripsToast;
import sb3.EnumC68193r;
import sj1.C68800b2;
import sy.PropertyPrice;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import ub3.AbstractC75423c;
import ub3.EnumC75422b;
import uk1.C75879b;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: AffiliatesTravelerCollectionItem.kt */
@Metadata(m122959d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a]\u0010\r\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0001¢\u0006\u0004\b\r\u0010\u000e\u001ay\u0010\u0016\u001a\u00020\t2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\t0\u00112\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\t0\u00112\u0014\b\u0002\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\t0\u0011H\u0001¢\u0006\u0004\b\u0016\u0010\u0017\u001a!\u0010\u0018\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u008d\u0001\u0010&\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001f\u001a\u00020\u001a2\b\u0010!\u001a\u0004\u0018\u00010 2\b\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010$\u001a\u0004\u0018\u00010\u001a2\b\u0010%\u001a\u0004\u0018\u00010\u001a2\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\t0\u00112\u0014\b\u0002\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\t0\u0011H\u0001¢\u0006\u0004\b&\u0010'\u001a?\u0010.\u001a\u00020\t2\b\b\u0002\u0010)\u001a\u00020(2\b\u0010+\u001a\u0004\u0018\u00010*2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b.\u0010/\u001ai\u00101\u001a\u00020\t2\u0006\u0010)\u001a\u00020(2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010!\u001a\u0004\u0018\u00010 2\b\u0010#\u001a\u0004\u0018\u00010\"2\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\t0\u00112\u0014\b\u0002\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\t0\u00112\b\b\u0002\u00100\u001a\u00020\u000fH\u0007¢\u0006\u0004\b1\u00102\u001a'\u00106\u001a\u00020\t2\u0006\u00103\u001a\u00020\u000f2\u0006\u00105\u001a\u0002042\b\u0010#\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b6\u00107\u001a)\u00109\u001a\u00020\t2\u0006\u00108\u001a\u00020\u000f2\b\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u00105\u001a\u000204H\u0002¢\u0006\u0004\b9\u0010:\u001a-\u0010?\u001a\u00020\t2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\u0010<\u001a\u0004\u0018\u00010;2\b\u0010>\u001a\u0004\u0018\u00010=H\u0007¢\u0006\u0004\b?\u0010@\u001a+\u0010D\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010B\u001a\u0004\u0018\u00010A2\b\u0010>\u001a\u0004\u0018\u00010CH\u0001¢\u0006\u0004\bD\u0010E\u001a!\u0010H\u001a\u00020\t2\b\u0010G\u001a\u0004\u0018\u00010F2\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\bH\u0010I\u001a%\u0010N\u001a\u00020\t2\b\u0010K\u001a\u0004\u0018\u00010J2\n\b\u0002\u0010M\u001a\u0004\u0018\u00010LH\u0001¢\u0006\u0004\bN\u0010O\u001a/\u0010R\u001a\u00020\t2\b\u0010>\u001a\u0004\u0018\u00010P2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010Q\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\bR\u0010S¨\u0006T²\u0006\u000e\u0010\u0010\u001a\u00020\u000f8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lfc/d2$c;", "collectionHeader", "Lfc/d2$b;", "collectionDetails", "Lfc/d2$e;", "shopDetails", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Lkotlin/Function0;", "", "onCloseSheet", "onNext", "onPrevious", "Z", "(Lfc/d2$c;Lfc/d2$b;Lfc/d2$e;ILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "", "isExpanded", "Lkotlin/Function1;", "onExpandStateChanged", "showLoading", "Lkb2/k2;", "handleSaveResult", "u0", "(ZLkotlin/jvm/functions/Function1;ILfc/d2$b;Lfc/d2$e;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "o0", "(Lfc/d2$b;Lfc/d2$e;Landroidx/compose/runtime/a;I)V", "", "propertyName", "city", "Lfc/h;", "rating", "ratingDescription", "Ls30/zj;", "tripSaveItem", "Lfc/a4;", "saveTripItemAction", "visuallyHiddenPropertyDetailsHeadingAccessibilityLabel", "visuallyHiddenPropertyControlsHeadingAccessibilityLabel", "I0", "(ILjava/lang/String;Ljava/lang/String;Lfc/h;Ljava/lang/String;Ls30/zj;Lfc/a4;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "Landroidx/compose/ui/Modifier;", "modifier", "Ls30/zn;", "tripsToast", "onDismiss", "onActionPerformed", "F0", "(Landroidx/compose/ui/Modifier;Ls30/zn;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "isCuratedTrip", "B0", "(Landroidx/compose/ui/Modifier;ILs30/zj;Lfc/a4;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/a;II)V", "value", "Ltz2/v;", "tracking", "a1", "(ZLtz2/v;Lfc/a4;)V", "isTripSaveItemChecked", "b1", "(ZLfc/a4;Ltz2/v;)V", "Loy/v8;", "lodgingPriceSection", "Lfc/r2$e;", "bookNowButton", "T0", "(ILoy/v8;Lfc/r2$e;Landroidx/compose/runtime/a;II)V", "Lfc/l3$b;", "pricingFragment", "Lfc/r2$d;", "P0", "(ILfc/l3$b;Lfc/r2$d;Landroidx/compose/runtime/a;I)V", "Loy/n7;", "affiliatesLodgingEnrichedMessage", "T", "(Loy/n7;ILandroidx/compose/runtime/a;I)V", "Lrx/b8$b;", "displayPrice", "Lmd3/a;", "priceStyle", "W", "(Lrx/b8$b;Lmd3/a;Landroidx/compose/runtime/a;II)V", "Lge/m1;", "onClick", "X0", "(Lge/m1;ILkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sj1.b2 */
/* loaded from: classes18.dex */
public final class C68800b2 {

    /* compiled from: AffiliatesTravelerCollectionItem.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: sj1.b2$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TripsSaveItem f275716d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f275717e;

        /* renamed from: f */
        public final /* synthetic */ int f275718f;

        /* renamed from: g */
        public final /* synthetic */ Function1<Boolean, Unit> f275719g;

        /* renamed from: h */
        public final /* synthetic */ Function1<TripsViewData, Unit> f275720h;

        /* renamed from: i */
        public final /* synthetic */ boolean f275721i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC74590v f275722j;

        /* renamed from: k */
        public final /* synthetic */ AffiliatesTripsSaveItemFragment f275723k;

        /* JADX WARN: Multi-variable type inference failed */
        public a(TripsSaveItem tripsSaveItem, Modifier modifier, int i14, Function1<? super Boolean, Unit> function1, Function1<? super TripsViewData, Unit> function12, boolean z14, InterfaceC74590v interfaceC74590v, AffiliatesTripsSaveItemFragment affiliatesTripsSaveItemFragment) {
            this.f275716d = tripsSaveItem;
            this.f275717e = modifier;
            this.f275718f = i14;
            this.f275719g = function1;
            this.f275720h = function12;
            this.f275721i = z14;
            this.f275722j = interfaceC74590v;
            this.f275723k = affiliatesTripsSaveItemFragment;
        }

        /* renamed from: i */
        public static final Unit m215116i(Function1 function1, Function1 function12, TripsViewData tripsViewData) {
            Intrinsics.checkNotNullParameter(tripsViewData, "tripsViewData");
            function1.invoke(Boolean.FALSE);
            function12.invoke(tripsViewData);
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m215117k(Function1 function1, boolean z14, InterfaceC53426d3 interfaceC53426d3, InterfaceC74590v interfaceC74590v, AffiliatesTripsSaveItemFragment affiliatesTripsSaveItemFragment) {
            function1.invoke(Boolean.TRUE);
            if (z14) {
                C68800b2.m215062a1(((TripsSaveItemVM) interfaceC53426d3.getValue()).m116839f().getValue().booleanValue(), interfaceC74590v, affiliatesTripsSaveItemFragment);
            } else {
                C68800b2.m215065b1(((TripsSaveItemVM) interfaceC53426d3.getValue()).m116839f().getValue().booleanValue(), affiliatesTripsSaveItemFragment, interfaceC74590v);
            }
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m215118h(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1598021621, i14, -1, "com.eg.shareduicomponents.affiliate.affiliateTraveler.FavouriteView.<anonymous> (AffiliatesTravelerCollectionItem.kt:664)");
            }
            TripsSaveItem tripsSaveItem = this.f275716d;
            interfaceC3048a.mo12271u(452323810);
            final InterfaceC53426d3<TripsSaveItemVM> interfaceC53426d3M116916t = tripsSaveItem == null ? null : C39129y1.m116916t(tripsSaveItem, mt0.f195970l, interfaceC3048a, 48);
            interfaceC3048a.mo12262r();
            if (interfaceC53426d3M116916t != null) {
                Modifier modifier = this.f275717e;
                int i15 = this.f275718f;
                final Function1<Boolean, Unit> function1 = this.f275719g;
                final Function1<TripsViewData, Unit> function12 = this.f275720h;
                final boolean z14 = this.f275721i;
                final InterfaceC74590v interfaceC74590v = this.f275722j;
                final AffiliatesTripsSaveItemFragment affiliatesTripsSaveItemFragment = this.f275723k;
                Modifier modifierM7563G = C2043r1.m7563G(C3519q2.m15206a(modifier, "favorite_icon_test_tag_" + i15), InterfaceC3070c.INSTANCE.m12800c(), false, 2, null);
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                Modifier modifierM7352o = C1998d1.m7352o(C2043r1.m7580o(modifierM7563G, c18518c.m48212N1(interfaceC3048a, i16)), 0.0f, c18518c.m48516z4(interfaceC3048a, i16), 0.0f, c18518c.m48517z5(interfaceC3048a, i16), 5, null);
                TripsSaveItemVM value = interfaceC53426d3M116916t.getValue();
                interfaceC3048a.mo12271u(-1243409744);
                boolean zMo12268t = interfaceC3048a.mo12268t(function1) | interfaceC3048a.mo12268t(function12);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: sj1.z1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C68800b2.a.m215116i(function1, function12, (TripsViewData) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                Function1 function13 = (Function1) objMo12199O;
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(-1243404103);
                boolean zMo12268t2 = interfaceC3048a.mo12268t(function1) | interfaceC3048a.mo12274v(z14) | interfaceC3048a.mo12268t(interfaceC53426d3M116916t) | interfaceC3048a.mo12203Q(interfaceC74590v) | interfaceC3048a.mo12203Q(affiliatesTripsSaveItemFragment);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    Object obj = new Function0() { // from class: sj1.a2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C68800b2.a.m215117k(function1, z14, interfaceC53426d3M116916t, interfaceC74590v, affiliatesTripsSaveItemFragment);
                        }
                    };
                    interfaceC3048a.mo12187I(obj);
                    objMo12199O2 = obj;
                }
                interfaceC3048a.mo12262r();
                C31739k2.m94229R(modifierM7352o, value, false, function13, null, null, (Function0) objMo12199O2, null, interfaceC3048a, TripsSaveItemVM.f151658p << 3, 180);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m215118h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: AffiliatesTravelerCollectionItem.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.affiliate.affiliateTraveler.AffiliatesTravelerCollectionItemKt$FavouritesToast$2$1$1", m123675f = "AffiliatesTravelerCollectionItem.kt", m123676l = {639}, m123677m = "invokeSuspend")
    /* renamed from: sj1.b2$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f275724d;

        /* renamed from: e */
        public final /* synthetic */ C2749h3 f275725e;

        /* renamed from: f */
        public final /* synthetic */ TripsToast f275726f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f275727g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f275728h;

        /* compiled from: AffiliatesTravelerCollectionItem.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: sj1.b2$b$a */
        public /* synthetic */ class a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f275729a;

            static {
                int[] iArr = new int[EnumC2754i3.values().length];
                try {
                    iArr[EnumC2754i3.Dismissed.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC2754i3.ActionPerformed.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f275729a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C2749h3 c2749h3, TripsToast tripsToast, Function0<Unit> function0, Function0<Unit> function02, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f275725e = c2749h3;
            this.f275726f = tripsToast;
            this.f275727g = function0;
            this.f275728h = function02;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f275725e, this.f275726f, this.f275727g, this.f275728h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            TripsInlineActionToast.Button button;
            TripsButton tripsButton;
            TripsButtonFields tripsButtonFields;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f275724d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2749h3 c2749h3 = this.f275725e;
                String primary = this.f275726f.getPrimary();
                TripsInlineActionToast tripsInlineActionToast = this.f275726f.getTripsInlineActionToast();
                String primary2 = (tripsInlineActionToast == null || (button = tripsInlineActionToast.getButton()) == null || (tripsButton = button.getTripsButton()) == null || (tripsButtonFields = tripsButton.getTripsButtonFields()) == null) ? null : tripsButtonFields.getPrimary();
                EnumC2739f3 enumC2739f3 = EnumC2739f3.Short;
                this.f275724d = 1;
                obj = c2749h3.m10862d(primary, primary2, enumC2739f3, this);
                if (obj == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            int i15 = a.f275729a[((EnumC2754i3) obj).ordinal()];
            if (i15 == 1) {
                this.f275727g.invoke();
            } else {
                if (i15 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                this.f275728h.invoke();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: AffiliatesTravelerCollectionItem.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: sj1.b2$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Ref.ObjectRef<AbstractC82436f> f275730d;

        /* renamed from: e */
        public final /* synthetic */ EgdsButton f275731e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f275732f;

        /* renamed from: g */
        public final /* synthetic */ int f275733g;

        public c(Ref.ObjectRef<AbstractC82436f> objectRef, EgdsButton egdsButton, Function0<Unit> function0, int i14) {
            this.f275730d = objectRef;
            this.f275731e = egdsButton;
            this.f275732f = function0;
            this.f275733g = i14;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: i */
        public static final Unit m215121i(Function0 function0) {
            function0.invoke();
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m215122k(EgdsButton egdsButton, InterfaceC77038w semantics) {
            String accessibility;
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            if (egdsButton != null && (accessibility = egdsButton.getAccessibility()) != null) {
                C77035t.m241632d0(semantics, accessibility);
            }
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m215123h(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1924061736, i14, -1, "com.eg.shareduicomponents.affiliate.affiliateTraveler.SeeRoomsButton.<anonymous> (AffiliatesTravelerCollectionItem.kt:902)");
            }
            AbstractC82441k.Primary primary = new AbstractC82441k.Primary(EnumC82438h.f340254h);
            AbstractC82436f abstractC82436f = this.f275730d.f160328d;
            EgdsButton egdsButton = this.f275731e;
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(primary, abstractC82436f, egdsButton != null ? egdsButton.getPrimary() : null, false, false, false, null, Constants.SWIPE_MIN_DISTANCE, null);
            interfaceC3048a.mo12271u(-1761776710);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f275732f);
            final Function0<Unit> function0 = this.f275732f;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: sj1.c2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C68800b2.c.m215121i(function0);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function0 function02 = (Function0) objMo12199O;
            interfaceC3048a.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "see_rooms_button_" + this.f275733g);
            interfaceC3048a.mo12271u(-1761771586);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f275731e);
            final EgdsButton egdsButton2 = this.f275731e;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: sj1.d2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C68800b2.c.m215122k(egdsButton2, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, function02, C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O2, 1, null), null, interfaceC3048a, 0, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m215123h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A0 */
    public static final Unit m215009A0(boolean z14, Function1 function1, int i14, AffiliatesTravelerCollectionDetailsSuccessResponseFragment.CollectionDetails collectionDetails, AffiliatesTravelerCollectionDetailsSuccessResponseFragment.ShopDetails shopDetails, Function1 function12, Function1 function13, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) throws NoSuchFieldException {
        m215103u0(z14, function1, i14, collectionDetails, shopDetails, function12, function13, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x012c  */
    /* renamed from: B0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m215011B0(@org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r16, final int r17, final s30.TripsSaveItem r18, final p237fc.AffiliatesTripsSaveItemFragment r19, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r20, kotlin.jvm.functions.Function1<? super kb2.TripsViewData, kotlin.Unit> r21, boolean r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 397
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sj1.C68800b2.m215011B0(androidx.compose.ui.Modifier, int, s30.zj, fc.a4, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: C0 */
    public static final Unit m215013C0(boolean z14) {
        return Unit.f159932a;
    }

    /* renamed from: D0 */
    public static final Unit m215015D0(TripsViewData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: E0 */
    public static final Unit m215017E0(Modifier modifier, int i14, TripsSaveItem tripsSaveItem, AffiliatesTripsSaveItemFragment affiliatesTripsSaveItemFragment, Function1 function1, Function1 function12, boolean z14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m215011B0(modifier, i14, tripsSaveItem, affiliatesTripsSaveItemFragment, function1, function12, z14, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: F0 */
    public static final void m215019F0(Modifier modifier, final TripsToast tripsToast, @NotNull final Function0<Unit> onDismiss, @NotNull final Function0<Unit> onActionPerformed, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        Object bVar;
        Modifier modifier3;
        final Modifier modifier4;
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(onActionPerformed, "onActionPerformed");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1750907564);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(tripsToast) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onActionPerformed) ? 2048 : 1024;
        }
        int i18 = i16;
        if ((i18 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier4 = modifier2;
        } else {
            Modifier modifier5 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1750907564, i18, -1, "com.eg.shareduicomponents.affiliate.affiliateTraveler.FavouritesToast (AffiliatesTravelerCollectionItem.kt:627)");
            }
            interfaceC3048aMo12172C.mo12271u(-1615924094);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C2749h3();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            C2749h3 c2749h3 = (C2749h3) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O2 = c53498u;
            }
            InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O2).getCoroutineScope();
            interfaceC3048aMo12172C.mo12271u(-1615919784);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tripsToast);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: sj1.k1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C68800b2.m215021G0(tripsToast, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18467w0.m46480b(C77028m.m241498f(modifier5, false, (Function1) objMo12199O3, 1, null), c2749h3, EnumC68193r.f272843e, interfaceC3048aMo12172C, 432, 0);
            if (tripsToast == null) {
                modifier3 = modifier5;
            } else {
                interfaceC3048aMo12172C.mo12271u(-81617086);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(tripsToast) | ((i18 & 896) == 256) | ((i18 & 7168) == 2048);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O4 == companion.m12453a()) {
                    modifier3 = modifier5;
                    bVar = new b(c2749h3, tripsToast, onDismiss, onActionPerformed, null);
                    interfaceC3048aMo12172C.mo12187I(bVar);
                } else {
                    bVar = objMo12199O4;
                    modifier3 = modifier5;
                }
                interfaceC3048aMo12172C.mo12262r();
                C84086k.m264625d(coroutineScope, null, null, (Function2) bVar, 3, null);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier4 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sj1.l1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C68800b2.m215023H0(modifier4, tripsToast, onDismiss, onActionPerformed, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: G0 */
    public static final Unit m215021G0(TripsToast tripsToast, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String primary = tripsToast != null ? tripsToast.getPrimary() : null;
        if (primary == null) {
            primary = "";
        }
        C77035t.m241632d0(semantics, primary);
        return Unit.f159932a;
    }

    /* renamed from: H0 */
    public static final Unit m215023H0(Modifier modifier, TripsToast tripsToast, Function0 function0, Function0 function02, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m215019F0(modifier, tripsToast, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x04b5  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0537  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0543  */
    /* JADX WARN: Removed duplicated region for block: B:195:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0114  */
    /* renamed from: I0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m215025I0(final int r40, @org.jetbrains.annotations.NotNull final java.lang.String r41, @org.jetbrains.annotations.NotNull final java.lang.String r42, final p237fc.AffiliatesBadgeFragment r43, @org.jetbrains.annotations.NotNull final java.lang.String r44, final s30.TripsSaveItem r45, final p237fc.AffiliatesTripsSaveItemFragment r46, final java.lang.String r47, final java.lang.String r48, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r49, kotlin.jvm.functions.Function1<? super kb2.TripsViewData, kotlin.Unit> r50, androidx.compose.runtime.InterfaceC3048a r51, final int r52, final int r53, final int r54) {
        /*
            Method dump skipped, instructions count: 1379
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sj1.C68800b2.m215025I0(int, java.lang.String, java.lang.String, fc.h, java.lang.String, s30.zj, fc.a4, java.lang.String, java.lang.String, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: J0 */
    public static final Unit m215027J0(boolean z14) {
        return Unit.f159932a;
    }

    /* renamed from: K0 */
    public static final Unit m215029K0(TripsViewData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: L0 */
    public static final Unit m215031L0(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241675z(clearAndSetSemantics);
        return Unit.f159932a;
    }

    /* renamed from: M0 */
    public static final Unit m215033M0(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, "");
        C77035t.m241675z(clearAndSetSemantics);
        return Unit.f159932a;
    }

    /* renamed from: N0 */
    public static final Unit m215035N0(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, "");
        C77035t.m241675z(clearAndSetSemantics);
        return Unit.f159932a;
    }

    /* renamed from: O0 */
    public static final Unit m215037O0(int i14, String str, String str2, AffiliatesBadgeFragment affiliatesBadgeFragment, String str3, TripsSaveItem tripsSaveItem, AffiliatesTripsSaveItemFragment affiliatesTripsSaveItemFragment, String str4, String str5, Function1 function1, Function1 function12, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m215025I0(i14, str, str2, affiliatesBadgeFragment, str3, tripsSaveItem, affiliatesTripsSaveItemFragment, str4, str5, function1, function12, interfaceC3048a, C53512x1.m167679a(i15 | 1), C53512x1.m167679a(i16), i17);
        return Unit.f159932a;
    }

    /* renamed from: P0 */
    public static final void m215039P0(final int i14, final AffiliatesTravelerCollectionItemLodgingInfoFragment.PriceSummary priceSummary, final AffiliatesTravelerCollectionItemFragment.BookNowButton bookNowButton, InterfaceC3048a interfaceC3048a, final int i15) throws NoSuchFieldException {
        int i16;
        AffiliatesTravelerCollectionItemFragment.Button2 button;
        PropertyPrice.DisplayMessage displayMessage;
        PriceDisplayMessage priceDisplayMessage;
        List<PriceDisplayMessage.LineItem> listM208341b;
        PriceDisplayMessage.LineItem lineItem;
        AffiliatesTravelerCollectionItemFragment.Action2 action;
        AffiliatesOutwardLinkAction affiliatesOutwardLinkAction;
        PropertyPrice propertyPrice;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(214426649);
        int i17 = (i15 & 6) == 0 ? (interfaceC3048aMo12172C.mo12283y(i14) ? 4 : 2) | i15 : i15;
        if ((i15 & 48) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(priceSummary) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(bookNowButton) ? 256 : 128;
        }
        if ((i17 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(214426649, i17, -1, "com.eg.shareduicomponents.affiliate.affiliateTraveler.PropertyPricing (AffiliatesTravelerCollectionItem.kt:786)");
            }
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            List<PropertyPrice.DisplayMessage> listM221057c = (priceSummary == null || (propertyPrice = priceSummary.getPropertyPrice()) == null) ? null : propertyPrice.m221057c();
            final String strValueOf = String.valueOf((bookNowButton == null || (action = bookNowButton.getAction()) == null || (affiliatesOutwardLinkAction = action.getAffiliatesOutwardLinkAction()) == null) ? null : affiliatesOutwardLinkAction.getUrl());
            Modifier.Companion companion = Modifier.INSTANCE;
            C2008g c2008g = C2008g.f10113a;
            C2008g.e eVarM7426g = c2008g.m7426g();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, companion2.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            int i18 = i17;
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            DisplayPrice displayPrice = (listM221057c == null || (displayMessage = (PropertyPrice.DisplayMessage) CollectionsKt.firstOrNull(listM221057c)) == null || (priceDisplayMessage = displayMessage.getPriceDisplayMessage()) == null || (listM208341b = priceDisplayMessage.m208341b()) == null || (lineItem = (PriceDisplayMessage.LineItem) CollectionsKt.firstOrNull(listM208341b)) == null) ? null : lineItem.getDisplayPrice();
            interfaceC3048aMo12172C.mo12271u(-641222237);
            if (displayPrice == null) {
                i16 = 0;
            } else {
                i16 = 0;
                m215052W(displayPrice.getPrice(), null, interfaceC3048aMo12172C, 0, 2);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            InterfaceC3321k0 interfaceC3321k0M7537b2 = C2032n1.m7537b(c2008g.m7424e(), companion2.m12809l(), interfaceC3048aMo12172C, 6);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, i16);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a2);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null);
            interfaceC3048aMo12172C.mo12271u(-641212260);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: sj1.l0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C68800b2.m215041Q0((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241495c = C77028m.m241495c(modifierM7538e, (Function1) objMo12199O);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241495c);
            Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a3);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(-516567630);
            if (listM221057c != null) {
                interfaceC3048aMo12172C.mo12271u(-516566063);
                int i19 = 0;
                for (Object obj : CollectionsKt.m123343m0(listM221057c, 1)) {
                    int i24 = i19 + 1;
                    if (i19 < 0) {
                        C41063f.m123537x();
                    }
                    interfaceC3048aMo12172C.mo12271u(-516563322);
                    int i25 = 0;
                    for (Object obj2 : ((PropertyPrice.DisplayMessage) obj).getPriceDisplayMessage().m208341b()) {
                        int i26 = i25 + 1;
                        if (i25 < 0) {
                            C41063f.m123537x();
                        }
                        interfaceC3048aMo12172C.mo12271u(-516560616);
                        m215046T(((PriceDisplayMessage.LineItem) obj2).getLodgingEnrichedMessage(), i25, interfaceC3048aMo12172C, 0);
                        Unit unit2 = Unit.f159932a;
                        interfaceC3048aMo12172C.mo12262r();
                        i25 = i26;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    i19 = i24;
                }
                interfaceC3048aMo12172C.mo12262r();
                Unit unit3 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            Modifier.Companion companion4 = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a4 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i4 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f4 = C3093f.m12883f(interfaceC3048aMo12172C, companion4);
            InterfaceC3377c.Companion companion5 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a4 = companion5.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a4);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a4 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC3321k0M7539a2, companion5.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC53486rMo12239i4, companion5.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b4 = companion5.m14358b();
            if (interfaceC3048aM167455a4.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a4.mo12199O(), Integer.valueOf(iM167445a4))) {
                interfaceC3048aM167455a4.mo12187I(Integer.valueOf(iM167445a4));
                interfaceC3048aM167455a4.mo12235g(Integer.valueOf(iM167445a4), function2M14358b4);
            }
            C53451i3.m167457c(interfaceC3048aM167455a4, modifierM12883f4, companion5.m14362f());
            C2044s c2044s2 = C2044s.f10280a;
            EgdsButton egdsButton = (bookNowButton == null || (button = bookNowButton.getButton()) == null) ? null : button.getEgdsButton();
            interfaceC3048aMo12172C.mo12271u(-516545695);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(bookNowButton) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a) | interfaceC3048aMo12172C.mo12268t(strValueOf) | interfaceC3048aMo12172C.mo12203Q(context);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: sj1.m0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C68800b2.m215043R0(bookNowButton, strValueOf, context, interfaceC74590vM234673a);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            m215055X0(egdsButton, i14, (Function0) objMo12199O2, interfaceC3048aMo12172C, (i18 << 3) & 112);
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sj1.n0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return C68800b2.m215045S0(i14, priceSummary, bookNowButton, i15, (InterfaceC3048a) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    /* renamed from: Q0 */
    public static final Unit m215041Q0(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241666u0(clearAndSetSemantics, "PRICE_CONTAINER");
        C77035t.m241675z(clearAndSetSemantics);
        return Unit.f159932a;
    }

    /* renamed from: R0 */
    public static final Unit m215043R0(AffiliatesTravelerCollectionItemFragment.BookNowButton bookNowButton, String str, Context context, InterfaceC74590v interfaceC74590v) {
        AffiliatesTravelerCollectionItemFragment.Action2 action;
        AffiliatesOutwardLinkAction affiliatesOutwardLinkAction;
        if (bookNowButton != null && (action = bookNowButton.getAction()) != null && (affiliatesOutwardLinkAction = action.getAffiliatesOutwardLinkAction()) != null) {
            C75879b.m237727J1(interfaceC74590v, affiliatesOutwardLinkAction, "Collection");
        }
        C36733c2.f141118a.m109908a(str, context);
        return Unit.f159932a;
    }

    /* renamed from: S0 */
    public static final Unit m215045S0(int i14, AffiliatesTravelerCollectionItemLodgingInfoFragment.PriceSummary priceSummary, AffiliatesTravelerCollectionItemFragment.BookNowButton bookNowButton, int i15, InterfaceC3048a interfaceC3048a, int i16) throws NoSuchFieldException {
        m215039P0(i14, priceSummary, bookNowButton, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: T */
    public static final void m215046T(final LodgingEnrichedMessage lodgingEnrichedMessage, final int i14, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1010050914);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(lodgingEnrichedMessage) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1010050914, i16, -1, "com.eg.shareduicomponents.affiliate.affiliateTraveler.AffiliatesLodgingEnrichedMessage (AffiliatesTravelerCollectionItem.kt:842)");
            }
            String str = (lodgingEnrichedMessage != null ? lodgingEnrichedMessage.getState() : null) + "_" + i14;
            String value = lodgingEnrichedMessage != null ? lodgingEnrichedMessage.getValue() : null;
            if (value != null) {
                interfaceC3048aMo12172C.mo12271u(1586514956);
                if (!StringsKt.m130339n0(value)) {
                    AbstractC52073a.b bVar = new AbstractC52073a.b(EnumC52076d.f208149f, EnumC52075c.f208141l, 0, null, 12, null);
                    Modifier.Companion companion = Modifier.INSTANCE;
                    interfaceC3048aMo12172C.mo12271u(-1797183265);
                    boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(lodgingEnrichedMessage);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: sj1.v0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C68800b2.m215048U(lodgingEnrichedMessage, (InterfaceC77038w) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C18465v0.m46468a(value, bVar, C3519q2.m15206a(C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null), str), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 3, 56);
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sj1.w0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C68800b2.m215050V(lodgingEnrichedMessage, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:99:? A[RETURN, SYNTHETIC] */
    /* renamed from: T0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m215047T0(int r22, final p497oy.LodgingPriceSection r23, final p237fc.AffiliatesTravelerCollectionItemFragment.BookNowButtonV2 r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) throws java.lang.NoSuchFieldException {
        /*
            Method dump skipped, instructions count: 608
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sj1.C68800b2.m215047T0(int, oy.v8, fc.r2$e, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: U */
    public static final Unit m215048U(LodgingEnrichedMessage lodgingEnrichedMessage, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibilityLabel = lodgingEnrichedMessage.getAccessibilityLabel();
        if (accessibilityLabel != null) {
            C77035t.m241632d0(semantics, accessibilityLabel);
        }
        return Unit.f159932a;
    }

    /* renamed from: U0 */
    public static final Unit m215049U0(AffiliatesTravelerCollectionItemFragment.BookNowButtonV2 bookNowButtonV2, String str, Context context, InterfaceC74590v interfaceC74590v) {
        AffiliatesOutwardLinkAction affiliatesOutwardLinkAction = bookNowButtonV2.getAction().getAffiliatesOutwardLinkAction();
        if (affiliatesOutwardLinkAction != null) {
            C75879b.m237727J1(interfaceC74590v, affiliatesOutwardLinkAction, "Collection");
        }
        C36733c2.f141118a.m109908a(str, context);
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final Unit m215050V(LodgingEnrichedMessage lodgingEnrichedMessage, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m215046T(lodgingEnrichedMessage, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: V0 */
    public static final Unit m215051V0(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241598D0(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: W */
    public static final void m215052W(final DisplayPrice.Price price, AbstractC52073a abstractC52073a, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final AbstractC52073a abstractC52073a2 = abstractC52073a;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1160997236);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(price) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(abstractC52073a2) : interfaceC3048aMo12172C.mo12203Q(abstractC52073a2) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                abstractC52073a2 = null;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1160997236, i16, -1, "com.eg.shareduicomponents.affiliate.affiliateTraveler.AffiliatesLodgingLeadPrice (AffiliatesTravelerCollectionItem.kt:871)");
            }
            String formatted = price != null ? price.getFormatted() : null;
            if (formatted != null) {
                AbstractC52073a eVar = abstractC52073a2 == null ? new AbstractC52073a.e(EnumC52076d.f208149f, EnumC52075c.f208141l, 0, null, 12, null) : abstractC52073a2;
                Modifier.Companion companion = Modifier.INSTANCE;
                interfaceC3048aMo12172C.mo12271u(-1793257558);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: sj1.s0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C68800b2.m215054X((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18465v0.m46468a(formatted, eVar, C3519q2.m15206a(C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null), "LEAD_PRICE"), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.f208120e << 3, 56);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sj1.t0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C68800b2.m215056Y(price, abstractC52073a2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: W0 */
    public static final Unit m215053W0(int i14, LodgingPriceSection lodgingPriceSection, AffiliatesTravelerCollectionItemFragment.BookNowButtonV2 bookNowButtonV2, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) throws NoSuchFieldException {
        m215047T0(i14, lodgingPriceSection, bookNowButtonV2, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: X */
    public static final Unit m215054X(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241675z(semantics);
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [T, xb3.f$d] */
    /* renamed from: X0 */
    public static final void m215055X0(final EgdsButton egdsButton, final int i14, @NotNull final Function0<Unit> onClick, InterfaceC3048a interfaceC3048a, final int i15) throws NoSuchFieldException {
        int i16;
        EgdsButton.Icon icon;
        Icon icon2;
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-713002404);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(egdsButton) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-713002404, i16, -1, "com.eg.shareduicomponents.affiliate.affiliateTraveler.SeeRoomsButton (AffiliatesTravelerCollectionItem.kt:893)");
            }
            String token = (egdsButton == null || (icon = egdsButton.getIcon()) == null || (icon2 = icon.getIcon()) == null) ? null : icon2.getToken();
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.f160328d = AbstractC82436f.d.f340245d;
            if (token != null) {
                Integer numM188948j = C60483r.m188948j(token);
                objectRef.f160328d = numM188948j != null ? new AbstractC82436f.Trailing(numM188948j.intValue(), null, 2, null) : (AbstractC82436f) objectRef.f160328d;
            }
            C21575f.m63405d(C21584o.m63419a(interfaceC3048aMo12172C, 0), C76975c.m241308e(1924061736, true, new c(objectRef, egdsButton, onClick, i14), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 48, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sj1.u0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C68800b2.m215057Y0(egdsButton, i14, onClick, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: Y */
    public static final Unit m215056Y(DisplayPrice.Price price, AbstractC52073a abstractC52073a, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m215052W(price, abstractC52073a, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: Y0 */
    public static final Unit m215057Y0(EgdsButton egdsButton, int i14, Function0 function0, int i15, InterfaceC3048a interfaceC3048a, int i16) throws NoSuchFieldException {
        m215055X0(egdsButton, i14, function0, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x03b5  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0423  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0425  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0433  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0474  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x04aa  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x04f7  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0515  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0556  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x05c3  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x05fa  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0605  */
    /* JADX WARN: Removed duplicated region for block: B:207:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0168  */
    /* renamed from: Z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m215058Z(@org.jetbrains.annotations.NotNull final p237fc.AffiliatesTravelerCollectionDetailsSuccessResponseFragment.CollectionHeader r38, @org.jetbrains.annotations.NotNull final p237fc.AffiliatesTravelerCollectionDetailsSuccessResponseFragment.CollectionDetails r39, @org.jetbrains.annotations.NotNull final p237fc.AffiliatesTravelerCollectionDetailsSuccessResponseFragment.ShopDetails r40, final int r41, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r42, kotlin.jvm.functions.Function0<kotlin.Unit> r43, kotlin.jvm.functions.Function0<kotlin.Unit> r44, androidx.compose.runtime.InterfaceC3048a r45, final int r46, final int r47) {
        /*
            Method dump skipped, instructions count: 1566
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sj1.C68800b2.m215058Z(fc.d2$c, fc.d2$b, fc.d2$e, int, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: a0 */
    public static final Unit m215061a0() {
        return Unit.f159932a;
    }

    /* renamed from: a1 */
    public static final void m215062a1(boolean z14, @NotNull InterfaceC74590v tracking, AffiliatesTripsSaveItemFragment affiliatesTripsSaveItemFragment) {
        AffiliatesTripsSaveItemFragment.SaveTripItemAction saveTripItemAction;
        AffiliatesSaveTripItemActionFragment affiliatesSaveTripItemActionFragment;
        List<AffiliatesSaveTripItemActionFragment.Analytic> listM79679a;
        AffiliatesTripsSaveItemFragment.RemoveTripItemAction removeTripItemAction;
        AffiliatesRemoveTripItemActionFragment affiliatesRemoveTripItemActionFragment;
        List<AffiliatesRemoveTripItemActionFragment.Analytic> listM79554a;
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        if (z14) {
            if (affiliatesTripsSaveItemFragment == null || (removeTripItemAction = affiliatesTripsSaveItemFragment.getRemoveTripItemAction()) == null || (affiliatesRemoveTripItemActionFragment = removeTripItemAction.getAffiliatesRemoveTripItemActionFragment()) == null || (listM79554a = affiliatesRemoveTripItemActionFragment.m79554a()) == null) {
                return;
            }
            Iterator<T> it = listM79554a.iterator();
            while (it.hasNext()) {
                AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent = ((AffiliatesRemoveTripItemActionFragment.Analytic) it.next()).getAffiliatesInteractionAnalyticEvent();
                String payload = affiliatesInteractionAnalyticEvent != null ? affiliatesInteractionAnalyticEvent.getPayload() : null;
                if (payload == null) {
                    payload = "";
                }
                C75879b.m237837p0(tracking, null, payload, 1, null);
            }
            return;
        }
        if (affiliatesTripsSaveItemFragment == null || (saveTripItemAction = affiliatesTripsSaveItemFragment.getSaveTripItemAction()) == null || (affiliatesSaveTripItemActionFragment = saveTripItemAction.getAffiliatesSaveTripItemActionFragment()) == null || (listM79679a = affiliatesSaveTripItemActionFragment.m79679a()) == null) {
            return;
        }
        Iterator<T> it4 = listM79679a.iterator();
        while (it4.hasNext()) {
            AffiliatesInteractionAnalyticEvent affiliatesInteractionAnalyticEvent2 = ((AffiliatesSaveTripItemActionFragment.Analytic) it4.next()).getAffiliatesInteractionAnalyticEvent();
            String payload2 = affiliatesInteractionAnalyticEvent2 != null ? affiliatesInteractionAnalyticEvent2.getPayload() : null;
            if (payload2 == null) {
                payload2 = "";
            }
            C75879b.m237845r0(tracking, null, payload2, 1, null);
        }
    }

    /* renamed from: b0 */
    public static final Unit m215064b0() {
        return Unit.f159932a;
    }

    /* renamed from: b1 */
    public static final void m215065b1(boolean z14, AffiliatesTripsSaveItemFragment affiliatesTripsSaveItemFragment, InterfaceC74590v interfaceC74590v) {
        AffiliatesTripsSaveItemFragment.SaveTripItemAction saveTripItemAction;
        AffiliatesSaveTripItemActionFragment affiliatesSaveTripItemActionFragment;
        AffiliatesTripsSaveItemFragment.RemoveTripItemAction removeTripItemAction;
        AffiliatesRemoveTripItemActionFragment affiliatesRemoveTripItemActionFragment;
        if (z14) {
            if (affiliatesTripsSaveItemFragment == null || (removeTripItemAction = affiliatesTripsSaveItemFragment.getRemoveTripItemAction()) == null || (affiliatesRemoveTripItemActionFragment = removeTripItemAction.getAffiliatesRemoveTripItemActionFragment()) == null) {
                return;
            }
            C75879b.m237736M1(interfaceC74590v, affiliatesRemoveTripItemActionFragment, "Collection");
            return;
        }
        if (affiliatesTripsSaveItemFragment == null || (saveTripItemAction = affiliatesTripsSaveItemFragment.getSaveTripItemAction()) == null || (affiliatesSaveTripItemActionFragment = saveTripItemAction.getAffiliatesSaveTripItemActionFragment()) == null) {
            return;
        }
        C75879b.m237739N1(interfaceC74590v, affiliatesSaveTripItemActionFragment, "Collection");
    }

    /* renamed from: c0 */
    public static final Unit m215067c0(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* renamed from: d0 */
    public static final Unit m215069d0(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        m215087m0(interfaceC53449i1, z14);
        return Unit.f159932a;
    }

    /* renamed from: e0 */
    public static final Unit m215071e0(AffiliatesCloseAction affiliatesCloseAction, Function0 function0, InterfaceC74590v interfaceC74590v, AffiliatesButtonAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (affiliatesCloseAction != null) {
            C75879b.m237721H1(interfaceC74590v, affiliatesCloseAction, "Collection");
        }
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: f0 */
    public static final Unit m215073f0(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241600E0(semantics, -4.0f);
        return Unit.f159932a;
    }

    /* renamed from: g0 */
    public static final Unit m215075g0(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241600E0(semantics, -3.0f);
        return Unit.f159932a;
    }

    /* renamed from: h0 */
    public static final Unit m215077h0(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
        return Unit.f159932a;
    }

    /* renamed from: i0 */
    public static final Unit m215079i0(InterfaceC53449i1 interfaceC53449i1, TripsViewData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC53449i1.setValue(it);
        return Unit.f159932a;
    }

    /* renamed from: j0 */
    public static final Unit m215081j0(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(null);
        return Unit.f159932a;
    }

    /* renamed from: k0 */
    public static final Unit m215083k0(TripsViewData tripsViewData, InterfaceC53449i1 interfaceC53449i1) {
        Function0<Unit> function0M116740c = tripsViewData.m116740c();
        if (function0M116740c != null) {
            function0M116740c.invoke();
        }
        interfaceC53449i1.setValue(null);
        return Unit.f159932a;
    }

    /* renamed from: l0 */
    public static final boolean m215085l0(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: m0 */
    public static final void m215087m0(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: n0 */
    public static final Unit m215089n0(AffiliatesTravelerCollectionDetailsSuccessResponseFragment.CollectionHeader collectionHeader, AffiliatesTravelerCollectionDetailsSuccessResponseFragment.CollectionDetails collectionDetails, AffiliatesTravelerCollectionDetailsSuccessResponseFragment.ShopDetails shopDetails, int i14, Function0 function0, Function0 function02, Function0 function03, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m215058Z(collectionHeader, collectionDetails, shopDetails, i14, function0, function02, function03, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: o0 */
    public static final void m215091o0(final AffiliatesTravelerCollectionDetailsSuccessResponseFragment.CollectionDetails collectionDetails, @NotNull final AffiliatesTravelerCollectionDetailsSuccessResponseFragment.ShopDetails shopDetails, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        AffiliatesTravelerCollectionFragment affiliatesTravelerCollectionFragment;
        Intrinsics.checkNotNullParameter(shopDetails, "shopDetails");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1588181055);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(collectionDetails) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(shopDetails) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1588181055, i15, -1, "com.eg.shareduicomponents.affiliate.affiliateTraveler.AvatarAndShopDetails (AffiliatesTravelerCollectionItem.kt:432)");
            }
            String legalEngagementText = (collectionDetails == null || (affiliatesTravelerCollectionFragment = collectionDetails.getAffiliatesTravelerCollectionFragment()) == null) ? null : affiliatesTravelerCollectionFragment.getLegalEngagementText();
            AffiliatesCreatorShopFragment affiliatesCreatorShopFragment = shopDetails.getAffiliatesCreatorShopFragment();
            String shopName = affiliatesCreatorShopFragment.getShopName();
            Image image = affiliatesCreatorShopFragment.getCreator().getAffiliatesCreatorFragment().getCreatorImage().getImage();
            final AffiliatesCreatorShopFragment.ShopLinkAction shopLinkAction = shopDetails.getAffiliatesCreatorShopFragment().getShopLinkAction();
            final InterfaceC1248d<AffiliatesNavigateAction> interfaceC1248dM3806a = C1246b.m3806a(interfaceC3048aMo12172C, 0);
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifierM7573h, 0.0f, 0.0f, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i16), 7, null);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12809l = companion2.m12809l();
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), cVarM12809l, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            Modifier modifierM7352o2 = C1998d1.m7352o(c2038p1.mo7513c(companion, companion2.m12806i()), 0.0f, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, 11, null);
            interfaceC3048aMo12172C.mo12271u(-1337054376);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC1248dM3806a) | interfaceC3048aMo12172C.mo12203Q(shopLinkAction);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: sj1.y1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C68800b2.m215093p0(interfaceC1248dM3806a, shopLinkAction);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM8471d = C2258n.m8471d(modifierM7352o2, false, null, null, (Function0) objMo12199O, 7, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM8471d);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a2);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            AbstractC75423c.b bVar = new AbstractC75423c.b(new AbstractC62206h.Remote(image.m120543g(), false, null, false, 14, null), null, 2, null);
            EnumC75422b enumC75422b = EnumC75422b.f305395k;
            Modifier modifierM6645g = BorderKt.m6645g(companion, C42759h.m134762p(1), C18516a.f60310a.m47433am(interfaceC3048aMo12172C, C18516a.f60311b), C2329e.m8723g());
            interfaceC3048aMo12172C.mo12271u(1284556633);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion4 = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion4.m12453a()) {
                objMo12199O2 = new Function1() { // from class: sj1.h0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C68800b2.m215095q0((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18407a.m45697b(bVar, enumC75422b, C77028m.m241495c(modifierM6645g, (Function1) objMo12199O2), false, interfaceC3048aMo12172C, 3120, 0);
            interfaceC3048aMo12172C.mo12244l();
            Modifier modifierMo7513c = c2038p1.mo7513c(InterfaceC2035o1.m7538e(c2038p1, companion, 2.0f, false, 2, null), companion2.m12806i());
            interfaceC3048aMo12172C.mo12271u(-1337022806);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(shopDetails);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O3 == companion4.m12453a()) {
                objMo12199O3 = new Function1() { // from class: sj1.i0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C68800b2.m215097r0(shopDetails, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierMo7513c, false, (Function1) objMo12199O3, 1, null);
            interfaceC3048aMo12172C.mo12271u(-1337015752);
            boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(interfaceC1248dM3806a) | interfaceC3048aMo12172C.mo12203Q(shopLinkAction);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q3 || objMo12199O4 == companion4.m12453a()) {
                objMo12199O4 = new Function0() { // from class: sj1.j0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C68800b2.m215099s0(interfaceC1248dM3806a, shopLinkAction);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM8471d2 = C2258n.m8471d(modifierM241498f, false, null, null, (Function0) objMo12199O4, 7, null);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM8471d2);
            Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a3);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
            EnumC52075c enumC52075c = EnumC52075c.f208141l;
            C18465v0.m46468a(shopName, new AbstractC52073a.c(EnumC52076d.f208149f, enumC52075c, 0, null, 12, null), C3519q2.m15206a(companion, "header_shop_name"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 3) | 384, 56);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            interfaceC3048a2.mo12271u(1284589580);
            if (legalEngagementText != null) {
                C18465v0.m46468a(legalEngagementText, new AbstractC52073a.b(EnumC52076d.f208148e, enumC52075c, 0, null, 12, null), null, C33529t.INSTANCE.m99604b(), 1, null, interfaceC3048a2, (AbstractC52073a.b.f208126f << 3) | 27648, 36);
                interfaceC3048a2 = interfaceC3048a2;
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sj1.k0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C68800b2.m215101t0(collectionDetails, shopDetails, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p0 */
    public static final Unit m215093p0(InterfaceC1248d interfaceC1248d, AffiliatesCreatorShopFragment.ShopLinkAction shopLinkAction) {
        interfaceC1248d.mo3800a(shopLinkAction != null ? shopLinkAction.getAffiliatesNavigateAction() : null);
        return Unit.f159932a;
    }

    /* renamed from: q0 */
    public static final Unit m215095q0(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241666u0(clearAndSetSemantics, "header_creator_image");
        return Unit.f159932a;
    }

    /* renamed from: r0 */
    public static final Unit m215097r0(AffiliatesTravelerCollectionDetailsSuccessResponseFragment.ShopDetails shopDetails, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String creatorShopLinkAccessibilityLabel = shopDetails.getAffiliatesCreatorShopFragment().getCreatorShopLinkAccessibilityLabel();
        if (creatorShopLinkAccessibilityLabel == null) {
            creatorShopLinkAccessibilityLabel = "";
        }
        C77035t.m241632d0(semantics, creatorShopLinkAccessibilityLabel);
        return Unit.f159932a;
    }

    /* renamed from: s0 */
    public static final Unit m215099s0(InterfaceC1248d interfaceC1248d, AffiliatesCreatorShopFragment.ShopLinkAction shopLinkAction) {
        interfaceC1248d.mo3800a(shopLinkAction != null ? shopLinkAction.getAffiliatesNavigateAction() : null);
        return Unit.f159932a;
    }

    /* renamed from: t0 */
    public static final Unit m215101t0(AffiliatesTravelerCollectionDetailsSuccessResponseFragment.CollectionDetails collectionDetails, AffiliatesTravelerCollectionDetailsSuccessResponseFragment.ShopDetails shopDetails, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m215091o0(collectionDetails, shopDetails, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0409  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x043c  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0479  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x047c  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x049e  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x04a0  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x04ac  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x04ae  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x04bb  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x04bd  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x04d3  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0514  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0552  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x055e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x06be  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x06ca  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x06ce  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x06fb  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x072c  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0750  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x076b  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x077e  */
    /* JADX WARN: Removed duplicated region for block: B:329:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x012d  */
    /* renamed from: u0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m215103u0(boolean r55, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r56, int r57, p237fc.AffiliatesTravelerCollectionDetailsSuccessResponseFragment.CollectionDetails r58, @org.jetbrains.annotations.NotNull final p237fc.AffiliatesTravelerCollectionDetailsSuccessResponseFragment.ShopDetails r59, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r60, kotlin.jvm.functions.Function1<? super kb2.TripsViewData, kotlin.Unit> r61, androidx.compose.runtime.InterfaceC3048a r62, final int r63, final int r64) throws java.lang.NoSuchFieldException {
        /*
            Method dump skipped, instructions count: 1931
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sj1.C68800b2.m215103u0(boolean, kotlin.jvm.functions.Function1, int, fc.d2$b, fc.d2$e, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: v0 */
    public static final Unit m215105v0(boolean z14) {
        return Unit.f159932a;
    }

    /* renamed from: w0 */
    public static final Unit m215107w0(boolean z14) {
        return Unit.f159932a;
    }

    /* renamed from: x0 */
    public static final Unit m215109x0(TripsViewData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: y0 */
    public static final Unit m215111y0(boolean z14, AffiliatesCarouselFragment affiliatesCarouselFragment, int i14, Function1 function1, InterfaceC74590v interfaceC74590v) {
        List<AffiliatesCarouselFragment.Item> listM79569a;
        AffiliatesCarouselFragment.Item item;
        AffiliatesTravelerCollectionItemFragment affiliatesTravelerCollectionItemFragment;
        AffiliatesTravelerCollectionItemFragment.DescriptionContent descriptionContent;
        AffiliatesTravelerCollectionItemFragment.ExpandAction expandAction;
        AffiliatesExpandoTextActionFragment affiliatesExpandoTextActionFragment;
        List<AffiliatesCarouselFragment.Item> listM79569a2;
        AffiliatesCarouselFragment.Item item2;
        AffiliatesTravelerCollectionItemFragment affiliatesTravelerCollectionItemFragment2;
        AffiliatesTravelerCollectionItemFragment.DescriptionContent descriptionContent2;
        AffiliatesTravelerCollectionItemFragment.CollapseAction collapseAction;
        AffiliatesExpandoTextActionFragment affiliatesExpandoTextActionFragment2;
        if (z14) {
            if (affiliatesCarouselFragment != null && (listM79569a2 = affiliatesCarouselFragment.m79569a()) != null && (item2 = listM79569a2.get(i14)) != null && (affiliatesTravelerCollectionItemFragment2 = item2.getAffiliatesTravelerCollectionItemFragment()) != null && (descriptionContent2 = affiliatesTravelerCollectionItemFragment2.getDescriptionContent()) != null && (collapseAction = descriptionContent2.getCollapseAction()) != null && (affiliatesExpandoTextActionFragment2 = collapseAction.getAffiliatesExpandoTextActionFragment()) != null) {
                C75879b.m237730K1(interfaceC74590v, affiliatesExpandoTextActionFragment2, "Collection");
            }
        } else if (affiliatesCarouselFragment != null && (listM79569a = affiliatesCarouselFragment.m79569a()) != null && (item = listM79569a.get(i14)) != null && (affiliatesTravelerCollectionItemFragment = item.getAffiliatesTravelerCollectionItemFragment()) != null && (descriptionContent = affiliatesTravelerCollectionItemFragment.getDescriptionContent()) != null && (expandAction = descriptionContent.getExpandAction()) != null && (affiliatesExpandoTextActionFragment = expandAction.getAffiliatesExpandoTextActionFragment()) != null) {
            C75879b.m237733L1(interfaceC74590v, affiliatesExpandoTextActionFragment, "Collection");
        }
        function1.invoke(Boolean.valueOf(!z14));
        return Unit.f159932a;
    }

    /* renamed from: z0 */
    public static final Unit m215113z0(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }
}
