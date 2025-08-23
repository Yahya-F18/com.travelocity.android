package com.expedia.productdetails.presentation.toolbar;

import ah1.ChoreographyConfig;
import androidx.compose.material.EnumC2739f3;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringProvider;
import com.expedia.bookings.utils.Constants;
import com.expedia.data.SnackbarModel;
import com.expedia.productdetails.data.UniversalDetailsInputState;
import com.expedia.productdetails.data.UniversalDetailsInputStateKt;
import com.expedia.productdetails.data.UniversalDetailsState;
import com.expedia.productdetails.presentation.ProductDetailsAction;
import com.expedia.productdetails.template.ProductDetailsComponent;
import com.expedia.productdetails.template.ProductDetailsComponentId;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import com.p063eg.shareduicomponents.trips.C9483R;
import db2.AbstractC21564u;
import db2.C21563t;
import dx2.C23654c;
import gb2.C29262r0;
import java.util.List;
import kb2.C39102p1;
import kb2.C39124x;
import kb2.TripsSaveCohesionSheetViewData;
import kb2.TripsSaveItemVM;
import kb2.TripsViewData;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.PropertySearchCriteriaInput;
import md0.TripsPlanInput;
import md0.TripsSaveItemAttributesInput;
import md0.TripsSubscriptionAttributesInput;
import md0.mt0;
import md0.xz3;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import rz2.C66903q;
import s30.TripsButton;
import s30.TripsButtonFields;
import s30.TripsInlineActionToast;
import s30.TripsSaveItem;
import s30.TripsToast;
import s30.TripsView;
import tv2.C74237f0;
import tv2.C74245j0;
import tv2.C74250m;
import vj0.InterfaceC77835d;
import xv3.AbstractC84089k2;
import xv3.C84060e1;

/* compiled from: FavoriteToolbarAction.kt */
@Metadata(m122959d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J?\u0010\u0010\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\f0\nH\u0003¢\u0006\u0004\b\u0010\u0010\u0011J9\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00122\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\f0\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017JO\u0010!\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u00182\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001a2\u0006\u0010 \u001a\u00020\u001f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0017¢\u0006\u0004\b!\u0010\"JO\u0010&\u001a\u00020\f2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001a2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000e0#2\u000e\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0#H\u0007¢\u0006\u0004\b&\u0010'JC\u0010)\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\f0\u0014H\u0007¢\u0006\u0004\b)\u0010*R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010+R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010,R\u0014\u00100\u001a\u00020-8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/R\u0014\u00101\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b1\u00102¨\u00068²\u0006\u001c\u00105\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u000104038\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00107\u001a\u0004\u0018\u0001068\nX\u008a\u0084\u0002"}, m122960d2 = {"Lcom/expedia/productdetails/presentation/toolbar/FavoriteToolbarAction;", "Lcom/expedia/productdetails/template/ProductDetailsComponent;", "Lvj0/d;", "egSignalProvider", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringProvider;", "stringProvider", "<init>", "(Lvj0/d;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringProvider;)V", "Lkb2/s1;", "tripsSaveItemVM", "Lkotlin/Function1;", "Lcom/expedia/productdetails/presentation/ProductDetailsAction;", "", "onAction", "", "onDrawerVisualizationUpdate", "TripsDrawer", "(Lkb2/s1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lkb2/k2;", "tripsViewData", "Lkotlin/Function0;", "onSnackBarActionClicked", "handleResult", "(Lkb2/k2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/ui/Modifier;", "modifier", "Ln0/d3;", "Lcom/expedia/productdetails/data/UniversalDetailsState;", "detailsState", "Lcom/expedia/productdetails/data/UniversalDetailsInputState;", "detailsParamState", "Lah1/d;", "choreographyConfig", "ComponentView", "(Landroidx/compose/ui/Modifier;Ln0/d3;Ln0/d3;Lah1/d;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Ln0/i1;", "showTripsDrawer", "tripsDrawerData", "TestableComponentView", "(Ln0/d3;Lkotlin/jvm/functions/Function1;Ln0/i1;Ln0/i1;Landroidx/compose/runtime/a;I)V", "onShowDrawer", "handleMutationResult", "(Lkb2/k2;Lkb2/s1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "Lvj0/d;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringProvider;", "Lcom/expedia/productdetails/template/ProductDetailsComponentId;", "getIdentifier", "()Lcom/expedia/productdetails/template/ProductDetailsComponentId;", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "isEnabled", "()Z", "Lkotlin/Pair;", "Ltv2/f0$a;", "saveSheetData", "Lmd0/z14;", "subscriptionAttributes", "product-details_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class FavoriteToolbarAction extends ProductDetailsComponent {
    public static final int $stable = 8;

    @NotNull
    private final InterfaceC77835d egSignalProvider;

    @NotNull
    private final StringProvider stringProvider;

    public FavoriteToolbarAction(@NotNull InterfaceC77835d egSignalProvider, @NotNull StringProvider stringProvider) {
        Intrinsics.checkNotNullParameter(egSignalProvider, "egSignalProvider");
        Intrinsics.checkNotNullParameter(stringProvider, "stringProvider");
        this.egSignalProvider = egSignalProvider;
        this.stringProvider = stringProvider;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TestableComponentView$lambda$12$lambda$11$lambda$10(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TestableComponentView$lambda$14$lambda$13(InterfaceC53449i1 interfaceC53449i1, C74237f0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.m123810e(it.getPayload().getSubscriberId(), Constants.PRODUCT_DETAILS_SUBSCRIBER_ID)) {
            interfaceC53449i1.setValue(new Pair(Boolean.TRUE, it.getPayload()));
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TestableComponentView$lambda$17$lambda$16$lambda$15(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(new Pair(Boolean.FALSE, TestableComponentView$lambda$3(interfaceC53449i1).m122971f()));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TestableComponentView$lambda$18(FavoriteToolbarAction favoriteToolbarAction, InterfaceC53426d3 interfaceC53426d3, Function1 function1, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        favoriteToolbarAction.TestableComponentView(interfaceC53426d3, function1, interfaceC53449i1, interfaceC53449i12, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private static final Pair<Boolean, C74237f0.Payload> TestableComponentView$lambda$3(InterfaceC53449i1<Pair<Boolean, C74237f0.Payload>> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TestableComponentView$lambda$6$lambda$5(Function1 function1) {
        function1.invoke(new ProductDetailsAction.ShowLoading(true));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TestableComponentView$lambda$9$lambda$8(FavoriteToolbarAction favoriteToolbarAction, Function1 function1, final InterfaceC53449i1 interfaceC53449i1, final InterfaceC53449i1 interfaceC53449i12, TripsViewData tripsViewData, final TripsSaveItemVM tripsSaveItemVm) {
        Intrinsics.checkNotNullParameter(tripsViewData, "tripsViewData");
        Intrinsics.checkNotNullParameter(tripsSaveItemVm, "tripsSaveItemVm");
        favoriteToolbarAction.handleResult(tripsViewData, function1, new Function0() { // from class: com.expedia.productdetails.presentation.toolbar.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FavoriteToolbarAction.TestableComponentView$lambda$9$lambda$8$lambda$7(interfaceC53449i1, interfaceC53449i12, tripsSaveItemVm);
            }
        });
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TestableComponentView$lambda$9$lambda$8$lambda$7(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, TripsSaveItemVM tripsSaveItemVM) {
        interfaceC53449i1.setValue(Boolean.TRUE);
        interfaceC53449i12.setValue(tripsSaveItemVM);
        return Unit.f159932a;
    }

    private final void TripsDrawer(final TripsSaveItemVM tripsSaveItemVM, final Function1<? super ProductDetailsAction, Unit> function1, final Function1<? super Boolean, Unit> function12, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        String anchorPrice;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1089482389);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(tripsSaveItemVM) : interfaceC3048aMo12172C.mo12203Q(tripsSaveItemVM) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function12) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(this) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1089482389, i15, -1, "com.expedia.productdetails.presentation.toolbar.FavoriteToolbarAction.TripsDrawer (FavoriteToolbarAction.kt:131)");
            }
            interfaceC3048aMo12172C.mo12271u(1919904519);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                TripsSaveItem.SubscriptionAttributes subscriptionAttributes = tripsSaveItemVM.getSubscriptionAttributes();
                objMo12199O = C53513x2.m167685f((subscriptionAttributes == null || (anchorPrice = subscriptionAttributes.getAnchorPrice()) == null) ? null : new TripsSubscriptionAttributesInput(AbstractC46506w0.INSTANCE.m146518b(anchorPrice), null, 2, null), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            String itemId = tripsSaveItemVM.getItemId();
            AbstractC46506w0<TripsSaveItemAttributesInput> abstractC46506w0M116803a = C39102p1.m116803a(tripsSaveItemVM.getAttributes());
            AbstractC46506w0.Companion companion2 = AbstractC46506w0.INSTANCE;
            AbstractC21564u.Plan plan = new AbstractC21564u.Plan(new TripsPlanInput(abstractC46506w0M116803a, itemId, companion2.m146519c(C39124x.m116887b(tripsSaveItemVM.getSource())), null, null, companion2.m146519c(TripsDrawer$lambda$21((InterfaceC53449i1) objMo12199O)), null, 88, null), false, 2, null);
            interfaceC3048aMo12172C.mo12271u(1919927349);
            int i16 = i15 & 896;
            boolean z14 = i16 == 256;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: com.expedia.productdetails.presentation.toolbar.g
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FavoriteToolbarAction.TripsDrawer$lambda$23$lambda$22(function12);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            Function0 function0 = (Function0) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1919930665);
            boolean zMo12203Q = ((i15 & 14) == 4 || ((i15 & 8) != 0 && interfaceC3048aMo12172C.mo12203Q(tripsSaveItemVM))) | (i16 == 256) | interfaceC3048aMo12172C.mo12203Q(this);
            int i17 = i15 & 112;
            boolean z15 = zMo12203Q | (i17 == 32);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: com.expedia.productdetails.presentation.toolbar.h
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FavoriteToolbarAction.TripsDrawer$lambda$27$lambda$26(function12, this, tripsSaveItemVM, function1, (TripsViewData) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            Function1 function13 = (Function1) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1919940451);
            boolean z16 = i17 == 32;
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (z16 || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function0() { // from class: com.expedia.productdetails.presentation.toolbar.i
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FavoriteToolbarAction.TripsDrawer$lambda$29$lambda$28(function1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            C21563t.m63319l(null, null, plan, function0, function13, (Function0) objMo12199O4, interfaceC3048aMo12172C, AbstractC21564u.Plan.f74486c << 6, 3);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.productdetails.presentation.toolbar.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FavoriteToolbarAction.TripsDrawer$lambda$30(this.f54501d, tripsSaveItemVM, function1, function12, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final TripsSubscriptionAttributesInput TripsDrawer$lambda$21(InterfaceC53449i1<TripsSubscriptionAttributesInput> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TripsDrawer$lambda$23$lambda$22(Function1 function1) {
        function1.invoke(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TripsDrawer$lambda$27$lambda$26(final Function1 function1, FavoriteToolbarAction favoriteToolbarAction, TripsSaveItemVM tripsSaveItemVM, Function1 function12, TripsViewData tripsViewData) {
        function1.invoke(Boolean.FALSE);
        if (tripsViewData != null) {
            favoriteToolbarAction.handleMutationResult(tripsViewData, tripsSaveItemVM, function12, new Function0() { // from class: com.expedia.productdetails.presentation.toolbar.a
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return FavoriteToolbarAction.TripsDrawer$lambda$27$lambda$26$lambda$25$lambda$24(function1);
                }
            });
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TripsDrawer$lambda$27$lambda$26$lambda$25$lambda$24(Function1 function1) {
        function1.invoke(Boolean.TRUE);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TripsDrawer$lambda$29$lambda$28(Function1 function1) {
        function1.invoke(new ProductDetailsAction.ShowLoading(true));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TripsDrawer$lambda$30(FavoriteToolbarAction favoriteToolbarAction, TripsSaveItemVM tripsSaveItemVM, Function1 function1, Function1 function12, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        favoriteToolbarAction.TripsDrawer(tripsSaveItemVM, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleMutationResult$lambda$33$lambda$32$lambda$31(FavoriteToolbarAction favoriteToolbarAction, C74245j0 signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        favoriteToolbarAction.egSignalProvider.publish(signal);
        return Unit.f159932a;
    }

    private final void handleResult(TripsViewData tripsViewData, Function1<? super ProductDetailsAction, Unit> onAction, Function0<Unit> onSnackBarActionClicked) {
        TripsInlineActionToast.Button button;
        TripsButton tripsButton;
        TripsButtonFields tripsButtonFields;
        onAction.invoke(new ProductDetailsAction.ShowLoading(false));
        TripsToast toast = tripsViewData.getToast();
        if (toast != null) {
            String primary = tripsViewData.getStatus() == xz3.f206464h ? toast.getPrimary() : this.stringProvider.fetch(C9483R.string.error_message);
            EnumC2739f3 enumC2739f3 = EnumC2739f3.Short;
            TripsInlineActionToast tripsInlineActionToast = toast.getTripsInlineActionToast();
            onAction.invoke(new ProductDetailsAction.ShowSnackbar(new SnackbarModel(primary, enumC2739f3, (tripsInlineActionToast == null || (button = tripsInlineActionToast.getButton()) == null || (tripsButton = button.getTripsButton()) == null || (tripsButtonFields = tripsButton.getTripsButtonFields()) == null) ? null : tripsButtonFields.getPrimary(), onSnackBarActionClicked)));
        }
    }

    @Override // com.expedia.productdetails.template.ProductDetailsComponent
    public void ComponentView(@NotNull Modifier modifier, @NotNull InterfaceC53426d3<UniversalDetailsState> detailsState, @NotNull InterfaceC53426d3<UniversalDetailsInputState> detailsParamState, @NotNull ChoreographyConfig choreographyConfig, @NotNull Function1<? super ProductDetailsAction, Unit> onAction, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(detailsState, "detailsState");
        Intrinsics.checkNotNullParameter(detailsParamState, "detailsParamState");
        Intrinsics.checkNotNullParameter(choreographyConfig, "choreographyConfig");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        interfaceC3048a.mo12271u(-1454790038);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1454790038, i14, -1, "com.expedia.productdetails.presentation.toolbar.FavoriteToolbarAction.ComponentView (FavoriteToolbarAction.kt:57)");
        }
        interfaceC3048a.mo12271u(1842522296);
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        InterfaceC53449i1<Boolean> interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(1842525399);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = C53513x2.m167685f(null, null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        TestableComponentView(detailsParamState, onAction, interfaceC53449i1, (InterfaceC53449i1) objMo12199O2, interfaceC3048a, ((i14 >> 6) & 14) | 3456 | ((i14 >> 9) & 112) | ((i14 >> 3) & 57344));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    public final void TestableComponentView(@NotNull final InterfaceC53426d3<UniversalDetailsInputState> detailsParamState, @NotNull final Function1<? super ProductDetailsAction, Unit> onAction, @NotNull final InterfaceC53449i1<Boolean> showTripsDrawer, @NotNull final InterfaceC53449i1<TripsSaveItemVM> tripsDrawerData, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final InterfaceC53449i1 interfaceC53449i1;
        C74237f0.Payload payloadM122971f;
        Intrinsics.checkNotNullParameter(detailsParamState, "detailsParamState");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        Intrinsics.checkNotNullParameter(showTripsDrawer, "showTripsDrawer");
        Intrinsics.checkNotNullParameter(tripsDrawerData, "tripsDrawerData");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1228360785);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(detailsParamState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onAction) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(showTripsDrawer) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(tripsDrawerData) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(this) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1228360785, i15, -1, "com.expedia.productdetails.presentation.toolbar.FavoriteToolbarAction.TestableComponentView (FavoriteToolbarAction.kt:75)");
            }
            interfaceC3048aMo12172C.mo12271u(2125153017);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(new Pair(Boolean.FALSE, null), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            String id4 = detailsParamState.getValue().getDetailParams().getId();
            AbstractC46506w0<PropertySearchCriteriaInput> propertySearchCriteriaInput = UniversalDetailsInputStateKt.getPropertySearchCriteriaInput(detailsParamState.getValue());
            mt0 mt0Var = mt0.f195970l;
            interfaceC3048aMo12172C.mo12271u(2125166586);
            int i16 = i15 & 112;
            boolean z14 = i16 == 32;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: com.expedia.productdetails.presentation.toolbar.k
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FavoriteToolbarAction.TestableComponentView$lambda$6$lambda$5(onAction);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            Function0 function0 = (Function0) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(2125170098);
            int i17 = i15 & 896;
            boolean zMo12203Q = (i16 == 32) | interfaceC3048aMo12172C.mo12203Q(this) | (i17 == 256) | ((i15 & 7168) == 2048);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function2() { // from class: com.expedia.productdetails.presentation.toolbar.l
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FavoriteToolbarAction.TestableComponentView$lambda$9$lambda$8(this.f54507d, onAction, showTripsDrawer, tripsDrawerData, (TripsViewData) obj, (TripsSaveItemVM) obj2);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C23654c.m69569b(null, id4, propertySearchCriteriaInput, null, null, null, null, false, null, null, null, mt0Var, Constants.PRODUCT_DETAILS_SUBSCRIBER_ID, function0, (Function2) objMo12199O3, interfaceC3048aMo12172C, 0, 432, 2041);
            TripsSaveItemVM value = tripsDrawerData.getValue();
            interfaceC3048aMo12172C.mo12271u(2125178901);
            if (value == null) {
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC53449i1 = interfaceC53449i12;
            } else {
                interfaceC3048aMo12172C.mo12271u(2125179697);
                if (showTripsDrawer.getValue().booleanValue()) {
                    interfaceC3048aMo12172C.mo12271u(967134719);
                    boolean z15 = i17 == 256;
                    Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                    if (z15 || objMo12199O4 == companion.m12453a()) {
                        objMo12199O4 = new Function1() { // from class: com.expedia.productdetails.presentation.toolbar.m
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return FavoriteToolbarAction.TestableComponentView$lambda$12$lambda$11$lambda$10(showTripsDrawer, ((Boolean) obj).booleanValue());
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                    interfaceC53449i1 = interfaceC53449i12;
                    TripsDrawer(value, onAction, (Function1) objMo12199O4, interfaceC3048aMo12172C, i16 | TripsSaveItemVM.f151658p | ((i15 >> 3) & 7168));
                } else {
                    interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                    interfaceC53449i1 = interfaceC53449i12;
                }
                interfaceC3048aMo12172C.mo12262r();
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            interfaceC3048aMo12172C.mo12271u(2125190118);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new Function1() { // from class: com.expedia.productdetails.presentation.toolbar.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FavoriteToolbarAction.TestableComponentView$lambda$14$lambda$13(interfaceC53449i1, (C74237f0) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            Function1 function1 = (Function1) objMo12199O5;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12197N(-780939221);
            Unit unit2 = Unit.f159932a;
            AbstractC84089k2 abstractC84089k2M264496c = C84060e1.m264496c();
            interfaceC3048aMo12172C.mo12197N(-1623276805);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(interfaceC77835d) | interfaceC3048aMo12172C.mo12203Q(abstractC84089k2M264496c) | interfaceC3048aMo12172C.mo12268t(null);
            Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O6 == companion.m12453a()) {
                Object c17372x1738bf04 = new C17372x1738bf04(interfaceC77835d, abstractC84089k2M264496c, null, function1, null);
                interfaceC3048aMo12172C.mo12187I(c17372x1738bf04);
                objMo12199O6 = c17372x1738bf04;
            }
            interfaceC3048aMo12172C.mo12221Z();
            C90423g0.m167427g(unit2, (Function2) objMo12199O6, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12221Z();
            if (TestableComponentView$lambda$3(interfaceC53449i1).m122970e().booleanValue() && (payloadM122971f = TestableComponentView$lambda$3(interfaceC53449i1).m122971f()) != null) {
                String itemId = payloadM122971f.getItemId();
                TripsSaveCohesionSheetViewData viewData = payloadM122971f.getViewData();
                boolean zBooleanValue = TestableComponentView$lambda$3(interfaceC53449i1).m122970e().booleanValue();
                interfaceC3048aMo12172C.mo12271u(967155306);
                Object objMo12199O7 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O7 == companion.m12453a()) {
                    objMo12199O7 = new Function0() { // from class: com.expedia.productdetails.presentation.toolbar.c
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FavoriteToolbarAction.TestableComponentView$lambda$17$lambda$16$lambda$15(interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O7);
                }
                interfaceC3048aMo12172C.mo12262r();
                C29262r0.m87062r0(null, itemId, viewData, zBooleanValue, (Function0) objMo12199O7, null, null, null, null, null, interfaceC3048aMo12172C, (TripsSaveCohesionSheetViewData.f151584i << 6) | 24576, 993);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.productdetails.presentation.toolbar.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FavoriteToolbarAction.TestableComponentView$lambda$18(this.f54485d, detailsParamState, onAction, showTripsDrawer, tripsDrawerData, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @Override // com.expedia.productdetails.template.ProductDetailsComponent
    @NotNull
    public ProductDetailsComponentId getIdentifier() {
        return ProductDetailsComponentId.TOOLBAR_FAVORITE_ACTION;
    }

    public final void handleMutationResult(@NotNull TripsViewData tripsViewData, TripsSaveItemVM tripsSaveItemVM, @NotNull Function1<? super ProductDetailsAction, Unit> onAction, @NotNull Function0<Unit> onShowDrawer) {
        Intrinsics.checkNotNullParameter(tripsViewData, "tripsViewData");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        Intrinsics.checkNotNullParameter(onShowDrawer, "onShowDrawer");
        handleResult(tripsViewData, onAction, onShowDrawer);
        this.egSignalProvider.publish(new C74250m());
        List<TripsView.TripsSideEffect> listM116741d = tripsViewData.m116741d();
        if (listM116741d != null) {
            for (TripsView.TripsSideEffect tripsSideEffect : listM116741d) {
                if (tripsSideEffect.getTripsChangeSaveItemState() != null && tripsSaveItemVM != null) {
                    tripsSaveItemVM.m116850q(tripsSideEffect, new Function1() { // from class: com.expedia.productdetails.presentation.toolbar.e
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return FavoriteToolbarAction.handleMutationResult$lambda$33$lambda$32$lambda$31(this.f54491d, (C74245j0) obj);
                        }
                    });
                }
            }
        }
    }

    @Override // com.expedia.productdetails.template.ProductDetailsComponent
    /* renamed from: isEnabled */
    public boolean getIsEnabled() {
        return true;
    }
}
