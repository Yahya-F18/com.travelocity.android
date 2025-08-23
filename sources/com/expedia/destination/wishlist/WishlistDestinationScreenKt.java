package com.expedia.destination.wishlist;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.material.C2749h3;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.utils.navigation.DeepLinkActionHandler;
import com.expedia.destination.model.PropertyRecommendationsQueryParams;
import com.expedia.destination.navigation.ScreenKt;
import com.expedia.destination.travelguide.BestTimeToGoComponent;
import com.expedia.destination.travelguide.HeadingComponent;
import com.expedia.destination.travelguide.PropertyRecommendationsComponent;
import com.expedia.destination.travelguide.PropertyRecsTripSaveItemKt;
import com.expedia.destination.travelguide.TravelGuideComponent;
import com.expedia.destination.travelguide.TravelGuideEntryPointComponent;
import com.expedia.destination.viewmodel.DestinationViewModel;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.destination.besttimetogo.C9189m1;
import java.util.List;
import ke.UiLinkAction;
import ke.Uri;
import kotlin.C23713k;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ly1.InterfaceC45644m0;
import ma.AbstractC46506w0;
import md0.DiscoveryRecommendationContextInput;
import md0.TravelGuidePageContextInput;
import md0.bm2;
import md0.ki0;
import md0.nh0;
import md0.si0;
import md0.t40;
import md0.ti0;
import md0.uf0;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p183dn.WishlistToast;
import p183dn.WishlistToastButton;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import p709wm.AddDestinationToWishlistMutation;
import s30.TripsSaveItem;
import wy1.C81129x0;
import xv3.InterfaceC84103o0;
import xy1.C84369h1;

/* compiled from: WishlistDestinationScreen.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aA\u0010\u000b\u001a\u00020\u00032\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a7\u0010\u0012\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"", ScreenKt.TRAVEL_GUIDE_ARGUMENT_NAME, "Lkotlin/Function0;", "", "callbackBackButton", "Lly1/m0;", "onDestinationLinkClicked", "Lcom/expedia/destination/viewmodel/DestinationViewModel;", "viewModel", "Lcom/expedia/destination/model/PropertyRecommendationsQueryParams;", "propertyRecsParams", "WishlistDestinationScreen", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lly1/m0;Lcom/expedia/destination/viewmodel/DestinationViewModel;Lcom/expedia/destination/model/PropertyRecommendationsQueryParams;Landroidx/compose/runtime/a;I)V", "Lxv3/o0;", "coroutineScope", "Landroidx/compose/material/h3;", "snackBarError", "snackBarSuccess", "MutationToast", "(Lcom/expedia/destination/viewmodel/DestinationViewModel;Lxv3/o0;Landroidx/compose/material/h3;Landroidx/compose/material/h3;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "destination_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class WishlistDestinationScreenKt {
    /* JADX WARN: Removed duplicated region for block: B:123:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0119  */
    @com.expedia.destination.jacoco.NoTestCoverageGenerated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void MutationToast(final com.expedia.destination.viewmodel.DestinationViewModel r19, final xv3.InterfaceC84103o0 r20, final androidx.compose.material.C2749h3 r21, final androidx.compose.material.C2749h3 r22, final java.lang.String r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 605
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.destination.wishlist.WishlistDestinationScreenKt.MutationToast(com.expedia.destination.viewmodel.DestinationViewModel, xv3.o0, androidx.compose.material.h3, androidx.compose.material.h3, java.lang.String, androidx.compose.runtime.a, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MutationToast$lambda$14$lambda$13(DestinationViewModel destinationViewModel, String str) {
        destinationViewModel.mutate(str);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MutationToast$lambda$16$lambda$15(DestinationViewModel destinationViewModel, EGResult eGResult, Context context) {
        AddDestinationToWishlistMutation.AddDestinationToWishlist addDestinationToWishlist;
        AddDestinationToWishlistMutation.Toast toast;
        WishlistToast wishlistToast;
        WishlistToast.Button button;
        WishlistToastButton wishlistToastButton;
        WishlistToastButton.Action action;
        UiLinkAction uiLinkAction;
        UiLinkAction.Resource resource;
        Uri uri;
        DeepLinkActionHandler deepLinkActionHandler = destinationViewModel.getDeepLinkActionHandler();
        AddDestinationToWishlistMutation.Data data = (AddDestinationToWishlistMutation.Data) ((EGResult.Success) eGResult).getData();
        DeepLinkActionHandler.DefaultImpls.handleDeepLink$default(deepLinkActionHandler, (data == null || (addDestinationToWishlist = data.getAddDestinationToWishlist()) == null || (toast = addDestinationToWishlist.getToast()) == null || (wishlistToast = toast.getWishlistToast()) == null || (button = wishlistToast.getButton()) == null || (wishlistToastButton = button.getWishlistToastButton()) == null || (action = wishlistToastButton.getAction()) == null || (uiLinkAction = action.getUiLinkAction()) == null || (resource = uiLinkAction.getResource()) == null || (uri = resource.getUri()) == null) ? null : uri.getValue(), context, false, 4, null);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MutationToast$lambda$17(DestinationViewModel destinationViewModel, InterfaceC84103o0 interfaceC84103o0, C2749h3 c2749h3, C2749h3 c2749h32, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        MutationToast(destinationViewModel, interfaceC84103o0, c2749h3, c2749h32, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void WishlistDestinationScreen(final String str, @NotNull final Function0<Unit> callbackBackButton, @NotNull final InterfaceC45644m0 onDestinationLinkClicked, @NotNull final DestinationViewModel viewModel, final PropertyRecommendationsQueryParams propertyRecommendationsQueryParams, InterfaceC3048a interfaceC3048a, final int i14) {
        final DestinationViewModel destinationViewModel;
        float f14;
        int i15;
        InterfaceC53449i1 interfaceC53449i1;
        int i16;
        float f15;
        final InterfaceC53449i1 interfaceC53449i12;
        Intrinsics.checkNotNullParameter(callbackBackButton, "callbackBackButton");
        Intrinsics.checkNotNullParameter(onDestinationLinkClicked, "onDestinationLinkClicked");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(292404839);
        int i17 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(callbackBackButton) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(onDestinationLinkClicked) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(viewModel) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(propertyRecommendationsQueryParams) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i17 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            destinationViewModel = viewModel;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(292404839, i17, -1, "com.expedia.destination.wishlist.WishlistDestinationScreen (WishlistDestinationScreen.kt:57)");
            }
            if (str == null || str.length() == 0) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.destination.wishlist.a
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return WishlistDestinationScreenKt.WishlistDestinationScreen$lambda$0(str, callbackBackButton, onDestinationLinkClicked, viewModel, propertyRecommendationsQueryParams, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            float fM48493w5 = C18518c.f60317a.m48493w5(interfaceC3048aMo12172C, C18518c.f60318b);
            interfaceC3048aMo12172C.mo12271u(723889523);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C2749h3();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            C2749h3 c2749h3 = (C2749h3) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(723891347);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new C2749h3();
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            C2749h3 c2749h32 = (C2749h3) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(723893267);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new C2749h3();
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            C2749h3 c2749h33 = (C2749h3) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(723895219);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new C2749h3();
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            C2749h3 c2749h34 = (C2749h3) objMo12199O4;
            interfaceC3048aMo12172C.mo12262r();
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O5 == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O5 = c53498u;
            }
            InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O5).getCoroutineScope();
            interfaceC3048aMo12172C.mo12271u(723898676);
            Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O6 == companion.m12453a()) {
                objMo12199O6 = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O6);
            }
            InterfaceC53449i1 interfaceC53449i13 = (InterfaceC53449i1) objMo12199O6;
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM7571f = C2043r1.m7571f(companion2, 0.0f, 1, null);
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion3.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7571f);
            InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2024l c2024l = C2024l.f10204a;
            Modifier modifierM15206a = C3519q2.m15206a(C1882e.m6778d(ScrollKt.m6667f(companion2, ScrollKt.m6664c(0, interfaceC3048aMo12172C, 0, 1), false, null, false, 14, null), C18516a.f60310a.m47991vo(interfaceC3048aMo12172C, C18516a.f60311b), null, 2, null), "WishListDestinationScreen");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), companion3.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(1377419547);
            for (TravelGuideComponent travelGuideComponent : viewModel.fetchWishListComponents()) {
                if (Intrinsics.m123810e(travelGuideComponent, BestTimeToGoComponent.INSTANCE)) {
                    interfaceC3048aMo12172C.mo12271u(-249640248);
                    float f16 = fM48493w5;
                    C9189m1.m36161b(str, null, null, null, null, false, null, null, null, onDestinationLinkClicked, null, viewModel.isHighLevelLodgingEnabled(), interfaceC3048aMo12172C, (i17 & 14) | ((i17 << 21) & 1879048192), 6, 510);
                    C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, f16), interfaceC3048aMo12172C, 0);
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC53449i13 = interfaceC53449i13;
                    fM48493w5 = f16;
                    i17 = i17;
                    c2749h33 = c2749h33;
                    c2749h34 = c2749h34;
                    c2024l = c2024l;
                } else {
                    C2024l c2024l2 = c2024l;
                    float f17 = fM48493w5;
                    int i18 = i17;
                    C2749h3 c2749h35 = c2749h33;
                    C2749h3 c2749h36 = c2749h34;
                    InterfaceC53449i1 interfaceC53449i14 = interfaceC53449i13;
                    if (Intrinsics.m123810e(travelGuideComponent, HeadingComponent.INSTANCE)) {
                        interfaceC3048aMo12172C.mo12271u(-249139753);
                        f14 = f17;
                        i15 = i18;
                        C23713k.m69671b(str, null, AbstractC46506w0.INSTANCE.m146518b(t40.f201302g), null, null, null, null, false, null, null, null, C76975c.m241308e(-833199435, true, new WishlistDestinationScreenKt$WishlistDestinationScreen$2$1$1(callbackBackButton), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, i18 & 14, 48, 2042);
                        C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                        interfaceC3048aMo12172C.mo12262r();
                        interfaceC53449i13 = interfaceC53449i14;
                    } else if (Intrinsics.m123810e(travelGuideComponent, PropertyRecommendationsComponent.INSTANCE)) {
                        interfaceC3048aMo12172C.mo12271u(-248427683);
                        if (((Boolean) interfaceC53449i14.getValue()).booleanValue()) {
                            interfaceC3048aMo12172C.mo12271u(1377462548);
                            if (propertyRecommendationsQueryParams == null) {
                                interfaceC53449i1 = interfaceC53449i14;
                                i16 = i18;
                            } else {
                                nh0 contentSize = propertyRecommendationsQueryParams.getContentSize();
                                List<si0> inputContext = propertyRecommendationsQueryParams.getInputContext();
                                ki0 offeringType = propertyRecommendationsQueryParams.getOfferingType();
                                String placementId = propertyRecommendationsQueryParams.getPlacementId();
                                DiscoveryRecommendationContextInput recommendationContext = propertyRecommendationsQueryParams.getRecommendationContext();
                                ti0 strategy = propertyRecommendationsQueryParams.getStrategy();
                                String configurationIdentifier = propertyRecommendationsQueryParams.getConfigurationIdentifier();
                                InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(111729478, true, new Function3<TripsSaveItem, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.destination.wishlist.WishlistDestinationScreenKt$WishlistDestinationScreen$2$1$2$1
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(TripsSaveItem tripsSaveItem, InterfaceC3048a interfaceC3048a2, Integer num) {
                                        invoke(tripsSaveItem, interfaceC3048a2, num.intValue());
                                        return Unit.f159932a;
                                    }

                                    public final void invoke(TripsSaveItem it, InterfaceC3048a interfaceC3048a2, int i19) {
                                        Intrinsics.checkNotNullParameter(it, "it");
                                        if (C3049b.m12463J()) {
                                            C3049b.m12472S(111729478, i19, -1, "com.expedia.destination.wishlist.WishlistDestinationScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (WishlistDestinationScreen.kt:118)");
                                        }
                                        PropertyRecsTripSaveItemKt.TripSaveItemIconHeart(it, viewModel, interfaceC3048a2, i19 & 14);
                                        if (C3049b.m12463J()) {
                                            C3049b.m12471R();
                                        }
                                    }
                                }, interfaceC3048aMo12172C, 54);
                                boolean zIsVrboArrangementEnabled = viewModel.isVrboArrangementEnabled();
                                interfaceC3048aMo12172C.mo12271u(-1110599559);
                                Object objMo12199O7 = interfaceC3048aMo12172C.mo12199O();
                                if (objMo12199O7 == InterfaceC3048a.INSTANCE.m12453a()) {
                                    interfaceC53449i12 = interfaceC53449i14;
                                    objMo12199O7 = new Function1() { // from class: com.expedia.destination.wishlist.b
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return WishlistDestinationScreenKt.m43085x7c4ce1ec(interfaceC53449i12, ((Boolean) obj).booleanValue());
                                        }
                                    };
                                    interfaceC3048aMo12172C.mo12187I(objMo12199O7);
                                } else {
                                    interfaceC53449i12 = interfaceC53449i14;
                                }
                                interfaceC3048aMo12172C.mo12262r();
                                InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                                interfaceC53449i1 = interfaceC53449i12;
                                i16 = i18;
                                C81129x0.m256549b(contentSize, null, inputContext, offeringType, placementId, recommendationContext, strategy, configurationIdentifier, null, null, null, false, null, null, null, onDestinationLinkClicked, null, interfaceC76973aM241308e, zIsVrboArrangementEnabled, (Function1) objMo12199O7, interfaceC3048a2, 0, ((i18 << 9) & 458752) | 819462144, 32514);
                                interfaceC3048aMo12172C = interfaceC3048a2;
                                Unit unit = Unit.f159932a;
                            }
                            interfaceC3048aMo12172C.mo12262r();
                            f15 = f17;
                            C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, f15), interfaceC3048aMo12172C, 0);
                        } else {
                            interfaceC53449i1 = interfaceC53449i14;
                            i16 = i18;
                            f15 = f17;
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        fM48493w5 = f15;
                        interfaceC53449i13 = interfaceC53449i1;
                        c2749h33 = c2749h35;
                        c2749h34 = c2749h36;
                        c2024l = c2024l2;
                        i17 = i16;
                    } else {
                        if (Intrinsics.m123810e(travelGuideComponent, TravelGuideEntryPointComponent.INSTANCE)) {
                            interfaceC3048aMo12172C.mo12271u(-246937730);
                            bm2 bm2Var = bm2.f188623i;
                            AbstractC46506w0.Companion companion5 = AbstractC46506w0.INSTANCE;
                            TravelGuidePageContextInput travelGuidePageContextInput = new TravelGuidePageContextInput(bm2Var, companion5.m146518b(str));
                            uf0 uf0Var = uf0.f202205h;
                            AbstractC46506w0.Present presentM146518b = companion5.m146518b(travelGuidePageContextInput);
                            Modifier.Companion companion6 = Modifier.INSTANCE;
                            C18518c c18518c = C18518c.f60317a;
                            int i19 = C18518c.f60318b;
                            i15 = i18;
                            f14 = f17;
                            InterfaceC3048a interfaceC3048a3 = interfaceC3048aMo12172C;
                            C84369h1.m265581b(uf0Var, null, presentM146518b, null, null, null, false, null, null, null, C1998d1.m7350m(companion6, c18518c.m48144E5(interfaceC3048aMo12172C, i19), 0.0f, 2, null), true, onDestinationLinkClicked, null, false, interfaceC3048a3, 6, (i18 & 896) | 27696, 1018);
                            interfaceC3048aMo12172C = interfaceC3048a3;
                            C2049t1.m7612a(C2043r1.m7574i(companion6, c18518c.m48493w5(interfaceC3048aMo12172C, i19)), interfaceC3048aMo12172C, 0);
                            interfaceC3048aMo12172C.mo12262r();
                        } else {
                            f14 = f17;
                            i15 = i18;
                            interfaceC3048aMo12172C.mo12271u(-245934508);
                            interfaceC3048aMo12172C.mo12262r();
                        }
                        interfaceC53449i13 = interfaceC53449i14;
                    }
                    c2749h33 = c2749h35;
                    c2749h34 = c2749h36;
                    c2024l = c2024l2;
                    i17 = i15;
                    fM48493w5 = f14;
                }
            }
            C2024l c2024l3 = c2024l;
            int i24 = i17;
            C2749h3 c2749h37 = c2749h33;
            C2749h3 c2749h38 = c2749h34;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            Modifier.Companion companion7 = Modifier.INSTANCE;
            InterfaceC3070c.Companion companion8 = InterfaceC3070c.INSTANCE;
            Modifier modifierMo7508d = c2024l3.mo7508d(companion7, companion8.m12799b());
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(C2008g.f10113a.m7427h(), companion8.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, modifierMo7508d);
            InterfaceC3377c.Companion companion9 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a3 = companion9.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a2, companion9.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion9.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion9.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion9.m14362f());
            C2044s c2044s2 = C2044s.f10280a;
            int i25 = (i24 >> 9) & 14;
            MutationToast(viewModel, coroutineScope, c2749h32, c2749h3, str, interfaceC3048aMo12172C, i25 | 3456 | ((i24 << 12) & 57344));
            destinationViewModel = viewModel;
            PropertyRecsTripSaveItemKt.PropertyRecsToast(destinationViewModel, c2749h37, c2749h38, interfaceC3048aMo12172C, i25 | 432);
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: com.expedia.destination.wishlist.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WishlistDestinationScreenKt.WishlistDestinationScreen$lambda$12(str, callbackBackButton, onDestinationLinkClicked, destinationViewModel, propertyRecommendationsQueryParams, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WishlistDestinationScreen$lambda$0(String str, Function0 function0, InterfaceC45644m0 interfaceC45644m0, DestinationViewModel destinationViewModel, PropertyRecommendationsQueryParams propertyRecommendationsQueryParams, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        WishlistDestinationScreen(str, function0, interfaceC45644m0, destinationViewModel, propertyRecommendationsQueryParams, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: WishlistDestinationScreen$lambda$11$lambda$9$lambda$8$lambda$7$lambda$6 */
    public static final Unit m43085x7c4ce1ec(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WishlistDestinationScreen$lambda$12(String str, Function0 function0, InterfaceC45644m0 interfaceC45644m0, DestinationViewModel destinationViewModel, PropertyRecommendationsQueryParams propertyRecommendationsQueryParams, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        WishlistDestinationScreen(str, function0, interfaceC45644m0, destinationViewModel, propertyRecommendationsQueryParams, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
