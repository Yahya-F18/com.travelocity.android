package com.expedia.productdetails.presentation;

import ah1.C0874q;
import ah1.ChoreographyConfig;
import ah1.InterfaceC0862e;
import android.content.res.Resources;
import android.view.View;
import android.view.Window;
import androidx.compose.animation.C1811f;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1995c2;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.material.C2821u2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.C3274k;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.ColorKt;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.ComponentActivity;
import bh1.C6542b;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.lodging.LodgingPriceAlertsDataPersistence;
import com.expedia.bookings.utils.Constants;
import com.expedia.data.UniversalDetailParams;
import com.expedia.data.UniversalFilterParams;
import com.expedia.data.UniversalSearchParams;
import com.expedia.data.UniversalStateError;
import com.expedia.data.lodging.LodgingSearchParams;
import com.expedia.navigation.ShoppingNavAction;
import com.expedia.productdetails.data.ComponentPositionProvider;
import com.expedia.productdetails.data.ComponentPositionProviderKt;
import com.expedia.productdetails.data.UniversalDetailsInputState;
import com.expedia.productdetails.data.UniversalDetailsState;
import com.expedia.productdetails.presentation.ProductDetailsAction;
import com.expedia.productdetails.presentation.shareBanner.ShareBannerKt;
import com.expedia.productdetails.template.ProductDetailsComponent;
import com.expedia.productdetails.template.ProductDetailsComponentIdKt;
import com.expedia.template.ShoppingComponentManager;
import com.expedia.template.ShoppingScreenTemplateState;
import com.expediagroup.egds.components.core.composables.C18422e0;
import com.expediagroup.egds.components.core.composables.C18450q;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.android.core.template.models.TemplateComponent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53423d0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.C90455b;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.InterfaceC53489r2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mc3.EGDSDialogButtonAttributes;
import mc3.EnumC46643c;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p163d.C21020d;
import p396l2.C42759h;
import p423m3.C46079q1;
import p423m3.C46084r2;
import p607t1.C71330i;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import rz2.C66903q;
import sb3.AbstractC68185j;
import vb2.C77552e1;
import vj0.InterfaceC77835d;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import zg2.C87307s;
import zg2.C87315u;

/* compiled from: ProductDetailsScreen.kt */
@Metadata(m122959d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0004\u001a7\u0010\b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0001¢\u0006\u0004\b\b\u0010\t\u001a=\u0010\f\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b\f\u0010\r\u001a©\u0001\u0010$\u001a\u00020\u00062\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00132\u0006\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00060\u000426\u0010#\u001a2\u0012\u0013\u0012\u00110\u001d¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b( \u0012\u0013\u0012\u00110!¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b(\"\u0012\u0004\u0012\u00020\u00060\u001cH\u0001¢\u0006\u0004\b$\u0010%\u001aw\u00101\u001a\u00020\u0006*\u00020&2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00132\u0006\u0010(\u001a\u00020'2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020*0)2\u0006\u0010-\u001a\u00020,2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010.\u001a\u00020!H\u0003¢\u0006\u0004\b/\u00100\u001a?\u00104\u001a\u00020\u0006*\u00020&2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010.\u001a\u00020!2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0015\u001a\u00020\u0014H\u0003¢\u0006\u0004\b2\u00103\u001a?\u00106\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010+\u001a\b\u0012\u0004\u0012\u00020*0)2\u0018\u00105\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0)\u0012\u0004\u0012\u00020\u00060\u0004H\u0002¢\u0006\u0004\b6\u00107\u001a_\u00109\u001a\u00020\u00062\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00132\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u000f0)2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00060\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010-\u001a\u00020,H\u0003¢\u0006\u0004\b9\u0010:\u001a\u000f\u0010;\u001a\u00020\u0006H\u0003¢\u0006\u0004\b;\u0010<\"\u0014\u0010>\u001a\u00020=8\u0002X\u0082T¢\u0006\u0006\n\u0004\b>\u0010?¨\u0006A²\u0006\u000e\u0010@\u001a\u00020\n8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\"\u001a\u00020!8\n@\nX\u008a\u008e\u0002²\u0006\u0014\u0010+\u001a\b\u0012\u0004\u0012\u00020*0)8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lcom/expedia/productdetails/presentation/ProductDetailsViewModel;", "viewModel", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Lcom/expedia/navigation/ShoppingNavAction;", "", "onNavAction", "ProductDetailsRoute", "(Lcom/expedia/productdetails/presentation/ProductDetailsViewModel;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "", "choreographyEnabled", "ProductDetailsScreenWrapper", "(Lcom/expedia/productdetails/presentation/ProductDetailsViewModel;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lcom/expedia/template/ShoppingComponentManager;", "Lcom/expedia/productdetails/template/ProductDetailsComponent;", "layoutManager", "Lcom/expedia/template/ShoppingScreenTemplateState$ProductDetailsTemplateState;", "templateState", "Ln0/d3;", "Lcom/expedia/productdetails/data/UniversalDetailsInputState;", "detailParamsState", "Lcom/expedia/productdetails/data/UniversalDetailsState;", "detailsState", "Lcom/expedia/bookings/lodging/LodgingPriceAlertsDataPersistence;", "priceAlertsDataPersistence", "Lcom/expedia/productdetails/presentation/ProductDetailsAction;", "onAction", "Lkotlin/Function2;", "Lcom/expedia/productdetails/presentation/ProductDetailsAction$ShowSnackbar;", "Lkotlin/ParameterName;", "name", "snackbar", "Ll2/h;", "bottomBarMargin", "onShowSnackbar", "ProductDetailsScreen", "(Lcom/expedia/template/ShoppingComponentManager;Lcom/expedia/template/ShoppingScreenTemplateState$ProductDetailsTemplateState;Ln0/d3;Ln0/d3;Lcom/expedia/bookings/lodging/LodgingPriceAlertsDataPersistence;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/foundation/layout/k;", "Landroidx/compose/foundation/ScrollState;", "scrollState", "", "Lcom/eg/android/core/template/models/TemplateComponent;", "visibleComponents", "Lah1/d;", "choreographyConfig", "bottomBarHeight", "ProductDetailsContent-4GbNoi8", "(Landroidx/compose/foundation/layout/k;Lcom/expedia/template/ShoppingComponentManager;Ln0/d3;Ln0/d3;Landroidx/compose/foundation/ScrollState;Ljava/util/List;Lah1/d;Lkotlin/jvm/functions/Function1;FLandroidx/compose/runtime/a;I)V", "ProductDetailsContent", "NonTemplateOverlayComponents-942rkJo", "(Landroidx/compose/foundation/layout/k;Lcom/expedia/productdetails/data/UniversalDetailsState;FLkotlin/jvm/functions/Function1;Lcom/expedia/productdetails/data/UniversalDetailsInputState;Landroidx/compose/runtime/a;I)V", "NonTemplateOverlayComponents", "updateVisibleComponents", "loadNextBatch", "(Lcom/expedia/template/ShoppingScreenTemplateState$ProductDetailsTemplateState;Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "overlayComponents", "ProductDetailsOverlay", "(Ln0/d3;Ln0/d3;Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Lah1/d;Landroidx/compose/runtime/a;II)V", "HandleEdgeToEdge", "(Landroidx/compose/runtime/a;I)V", "", "DEFAULT_COMPONENTS_BATCH_COUNT", "I", "isPriceAlertsBottomSheetVisible", "product-details_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class ProductDetailsScreenKt {
    private static final int DEFAULT_COMPONENTS_BATCH_COUNT = 15;

    private static final void HandleEdgeToEdge(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(650544488);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(650544488, i14, -1, "com.expedia.productdetails.presentation.HandleEdgeToEdge (ProductDetailsScreen.kt:557)");
            }
            final View view = (View) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14824k());
            final boolean zM10476a = C2654u.m10476a(interfaceC3048aMo12172C, 0);
            Object objMo12231e = interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            Intrinsics.m123813h(objMo12231e, "null cannot be cast to non-null type androidx.activity.ComponentActivity");
            final ComponentActivity componentActivity = (ComponentActivity) objMo12231e;
            Boolean boolValueOf = Boolean.valueOf(zM10476a);
            interfaceC3048aMo12172C.mo12271u(-1929809072);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(componentActivity) | interfaceC3048aMo12172C.mo12203Q(view) | interfaceC3048aMo12172C.mo12274v(zM10476a);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.productdetails.presentation.g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ProductDetailsScreenKt.HandleEdgeToEdge$lambda$62$lambda$61(componentActivity, view, zM10476a, (C53423d0) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167423c(boolValueOf, (Function1) objMo12199O, interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.productdetails.presentation.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ProductDetailsScreenKt.HandleEdgeToEdge$lambda$63(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC53418c0 HandleEdgeToEdge$lambda$62$lambda$61(ComponentActivity componentActivity, final View view, final boolean z14, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        final Window window = componentActivity.getWindow();
        C46079q1.m145380b(window, false);
        window.setStatusBarColor(ColorKt.m279789toArgb8_81llA(Color.INSTANCE.m13137g()));
        return new InterfaceC53418c0() { // from class: com.expedia.productdetails.presentation.ProductDetailsScreenKt$HandleEdgeToEdge$lambda$62$lambda$61$$inlined$onDispose$1
            @Override // kotlin.InterfaceC53418c0
            public void dispose() {
                C46084r2 c46084r2M145379a = C46079q1.m145379a(window, view);
                Intrinsics.checkNotNullExpressionValue(c46084r2M145379a, "getInsetsController(...)");
                c46084r2M145379a.m145425e(!z14);
                c46084r2M145379a.m145424d(!z14);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HandleEdgeToEdge$lambda$63(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        HandleEdgeToEdge(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: NonTemplateOverlayComponents-942rkJo, reason: not valid java name */
    private static final void m280047NonTemplateOverlayComponents942rkJo(final InterfaceC2021k interfaceC2021k, final UniversalDetailsState universalDetailsState, final float f14, final Function1<? super ProductDetailsAction, Unit> function1, final UniversalDetailsInputState universalDetailsInputState, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        int i16;
        String strM223057b;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1897461624);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(interfaceC2021k) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(universalDetailsState) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12277w(f14) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= (i14 & 32768) == 0 ? interfaceC3048aMo12172C.mo12268t(universalDetailsInputState) : interfaceC3048aMo12172C.mo12203Q(universalDetailsInputState) ? 16384 : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1897461624, i15, -1, "com.expedia.productdetails.presentation.NonTemplateOverlayComponents (ProductDetailsScreen.kt:451)");
            }
            interfaceC3048aMo12172C.mo12271u(614344944);
            if (universalDetailsState.getPrepareCheckoutLoading() != null || universalDetailsState.isLoading()) {
                i16 = i15;
                C18422e0.m45866b(AbstractC68185j.b.f272771i, C1998d1.m7352o(interfaceC2021k.mo7508d(C3519q2.m15206a(Modifier.INSTANCE, ProductDetailsIdentifiers.LOADING_INDICATOR), InterfaceC3070c.INSTANCE.m12799b()), 0.0f, 0.0f, 0.0f, C42759h.m134762p(C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b) + f14), 7, null), null, interfaceC3048aMo12172C, AbstractC68185j.b.f272776n, 4);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            } else {
                i16 = i15;
            }
            interfaceC3048aMo12172C.mo12262r();
            if (universalDetailsState.getPrepareCheckoutError() != null) {
                interfaceC3048aMo12172C.mo12271u(577324452);
                interfaceC3048aMo12172C.mo12271u(711361643);
                int i17 = i16 & 7168;
                boolean zMo12203Q = (i17 == 2048) | interfaceC3048aMo12172C.mo12203Q(universalDetailsState);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: com.expedia.productdetails.presentation.r
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ProductDetailsScreenKt.m44783xd8bd09c3(function1, universalDetailsState);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                Function0 function0 = (Function0) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(711369112);
                z = i17 == 2048;
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (z || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: com.expedia.productdetails.presentation.s
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ProductDetailsScreenKt.m44784x2866f47(function1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                Function0 function02 = (Function0) objMo12199O2;
                interfaceC3048aMo12172C.mo12262r();
                String strM223057b2 = C71330i.m223057b(C10001R.string.cancel_button_text, interfaceC3048aMo12172C, 0);
                String strM223057b3 = C71330i.m223057b(C10001R.string.retry, interfaceC3048aMo12172C, 0);
                UniversalStateError error = universalDetailsState.getPrepareCheckoutError().getError();
                if (Intrinsics.m123810e(error, UniversalStateError.ServerError.INSTANCE)) {
                    interfaceC3048aMo12172C.mo12271u(711382289);
                    strM223057b = C71330i.m223057b(C10001R.string.create_trip_error_fallback, interfaceC3048aMo12172C, 0);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    if (!Intrinsics.m123810e(error, UniversalStateError.NoConnectionError.INSTANCE)) {
                        interfaceC3048aMo12172C.mo12271u(711379598);
                        interfaceC3048aMo12172C.mo12262r();
                        throw new NoWhenBranchMatchedException();
                    }
                    interfaceC3048aMo12172C.mo12271u(711385904);
                    strM223057b = C71330i.m223057b(C10001R.string.network_error_dialog_text, interfaceC3048aMo12172C, 0);
                    interfaceC3048aMo12172C.mo12262r();
                }
                C90455b.m236536b(function0, function02, strM223057b2, strM223057b3, strM223057b, interfaceC3048aMo12172C, 0, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else if (universalDetailsState.getProductDetailsError() != null) {
                interfaceC3048aMo12172C.mo12271u(578273951);
                interfaceC3048aMo12172C.mo12271u(711392429);
                int i18 = i16 & 7168;
                boolean z14 = i18 == 2048;
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: com.expedia.productdetails.presentation.t
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ProductDetailsScreenKt.m44785x63127ea0(function1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                Function0 function03 = (Function0) objMo12199O3;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(711395145);
                boolean z15 = i18 == 2048;
                if ((57344 & i16) != 16384 && ((i16 & 32768) == 0 || !interfaceC3048aMo12172C.mo12203Q(universalDetailsInputState))) {
                    z = false;
                }
                boolean z16 = z15 | z;
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (z16 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O4 = new Function0() { // from class: com.expedia.productdetails.presentation.u
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ProductDetailsScreenKt.m44786x8cdbe439(function1, universalDetailsInputState);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90455b.m236536b(function03, (Function0) objMo12199O4, C71330i.m223057b(C10001R.string.cancel_button_text, interfaceC3048aMo12172C, 0), C71330i.m223057b(C10001R.string.retry, interfaceC3048aMo12172C, 0), null, interfaceC3048aMo12172C, 0, 16);
                interfaceC3048aMo12172C.mo12262r();
            } else if (universalDetailsState.getInfoDialogDialogState() != null) {
                interfaceC3048aMo12172C.mo12271u(578921417);
                interfaceC3048aMo12172C.mo12271u(711412316);
                z = (i16 & 7168) == 2048;
                Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
                if (z || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O5 = new Function0() { // from class: com.expedia.productdetails.presentation.v
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ProductDetailsScreenKt.m44787xb6a549bd(function1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O5);
                }
                Function0 function04 = (Function0) objMo12199O5;
                interfaceC3048aMo12172C.mo12262r();
                C18450q.m46267d(String.valueOf(universalDetailsState.getInfoDialogDialogState().getHeading()), universalDetailsState.getInfoDialogDialogState().getParagraph(), EnumC46643c.f187444e, new EGDSDialogButtonAttributes[]{new EGDSDialogButtonAttributes(C71330i.m223057b(C10001R.string.button_text_ok, interfaceC3048aMo12172C, 0), false, function04, 2, null)}, function04, interfaceC3048aMo12172C, (EGDSDialogButtonAttributes.f187439d << 9) | 384);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(579470148);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.productdetails.presentation.w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ProductDetailsScreenKt.NonTemplateOverlayComponents_942rkJo$lambda$56(interfaceC2021k, universalDetailsState, f14, function1, universalDetailsInputState, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: NonTemplateOverlayComponents_942rkJo$lambda$55$lambda$46$lambda$45 */
    public static final Unit m44783xd8bd09c3(Function1 function1, UniversalDetailsState universalDetailsState) {
        function1.invoke(new ProductDetailsAction.UpdatePrepareCheckoutErrorState(null));
        universalDetailsState.getPrepareCheckoutError().getOnRetry().invoke();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: NonTemplateOverlayComponents_942rkJo$lambda$55$lambda$48$lambda$47 */
    public static final Unit m44784x2866f47(Function1 function1) {
        function1.invoke(new ProductDetailsAction.UpdatePrepareCheckoutErrorState(null));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: NonTemplateOverlayComponents_942rkJo$lambda$55$lambda$50$lambda$49 */
    public static final Unit m44785x63127ea0(Function1 function1) {
        function1.invoke(ProductDetailsAction.RetryQueries.INSTANCE);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: NonTemplateOverlayComponents_942rkJo$lambda$55$lambda$52$lambda$51 */
    public static final Unit m44786x8cdbe439(Function1 function1, UniversalDetailsInputState universalDetailsInputState) {
        UniversalSearchParams searchParams = universalDetailsInputState.getSearchParams();
        function1.invoke(new ProductDetailsAction.NavigateBack(searchParams instanceof LodgingSearchParams ? (LodgingSearchParams) searchParams : null, universalDetailsInputState.getFilterParams()));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: NonTemplateOverlayComponents_942rkJo$lambda$55$lambda$54$lambda$53 */
    public static final Unit m44787xb6a549bd(Function1 function1) {
        function1.invoke(new ProductDetailsAction.UpdateInfoDialogState(null));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NonTemplateOverlayComponents_942rkJo$lambda$56(InterfaceC2021k interfaceC2021k, UniversalDetailsState universalDetailsState, float f14, Function1 function1, UniversalDetailsInputState universalDetailsInputState, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m280047NonTemplateOverlayComponents942rkJo(interfaceC2021k, universalDetailsState, f14, function1, universalDetailsInputState, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ProductDetailsContent-4GbNoi8, reason: not valid java name */
    public static final void m280048ProductDetailsContent4GbNoi8(final InterfaceC2021k interfaceC2021k, final ShoppingComponentManager<ProductDetailsComponent> shoppingComponentManager, final InterfaceC53426d3<UniversalDetailsInputState> interfaceC53426d3, final InterfaceC53426d3<UniversalDetailsState> interfaceC53426d32, final ScrollState scrollState, final List<TemplateComponent> list, final ChoreographyConfig choreographyConfig, final Function1<? super ProductDetailsAction, Unit> function1, final float f14, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        InterfaceC2021k interfaceC2021k2;
        int i15;
        ScrollState scrollState2;
        Function1<? super ProductDetailsAction, Unit> function12;
        int i16;
        Iterator it;
        ChoreographyConfig choreographyConfig2 = choreographyConfig;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1542061186);
        if ((i14 & 6) == 0) {
            interfaceC2021k2 = interfaceC2021k;
            i15 = (interfaceC3048aMo12172C.mo12268t(interfaceC2021k2) ? 4 : 2) | i14;
        } else {
            interfaceC2021k2 = interfaceC2021k;
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(shoppingComponentManager) ? 32 : 16;
        }
        InterfaceC53426d3<UniversalDetailsInputState> interfaceC53426d33 = interfaceC53426d3;
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53426d33) ? 256 : 128;
        }
        InterfaceC53426d3<UniversalDetailsState> interfaceC53426d34 = interfaceC53426d32;
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53426d34) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            scrollState2 = scrollState;
            i15 |= interfaceC3048aMo12172C.mo12268t(scrollState2) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            scrollState2 = scrollState;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(list) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= (2097152 & i14) == 0 ? interfaceC3048aMo12172C.mo12268t(choreographyConfig2) : interfaceC3048aMo12172C.mo12203Q(choreographyConfig2) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((12582912 & i14) == 0) {
            function12 = function1;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function12) ? 8388608 : 4194304;
        } else {
            function12 = function1;
        }
        if ((100663296 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12277w(f14) ? 67108864 : 33554432;
        }
        if ((38347923 & i15) == 38347922 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1542061186, i15, -1, "com.expedia.productdetails.presentation.ProductDetailsContent (ProductDetailsScreen.kt:397)");
            }
            Modifier modifierM6667f = ScrollKt.m6667f(C1998d1.m7352o(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), scrollState2, false, null, false, 14, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6667f);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(-1682407738);
            Iterator it4 = list.iterator();
            while (it4.hasNext()) {
                TemplateComponent templateComponent = (TemplateComponent) it4.next();
                interfaceC3048aMo12172C.mo12271u(-1682407066);
                if (interfaceC53426d34.getValue().getProductDetailsError() == null) {
                    ProductDetailsComponent component = shoppingComponentManager.getComponent(templateComponent);
                    int i17 = i15 >> 9;
                    it = it4;
                    InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                    ChoreographyConfig choreographyConfig3 = choreographyConfig2;
                    component.ComponentView(ComponentPositionProviderKt.trackComponentPosition(Modifier.INSTANCE, component.getIdentifier().getIdentifier()), interfaceC53426d34, interfaceC53426d33, choreographyConfig3, function12, interfaceC3048a2, (57344 & i17) | (i17 & 7168) | ((i15 >> 6) & 112) | (i15 & 896) | (ChoreographyConfig.f4220e << 9));
                    interfaceC3048aMo12172C = interfaceC3048a2;
                } else {
                    it = it4;
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC53426d33 = interfaceC53426d3;
                interfaceC53426d34 = interfaceC53426d32;
                choreographyConfig2 = choreographyConfig;
                function12 = function1;
                it4 = it;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1682389973);
            if (choreographyConfig.getEnableChoreography()) {
                InterfaceC3048a interfaceC3048a3 = interfaceC3048aMo12172C;
                i16 = 0;
                C1811f.m6364d(c2044s, interfaceC53426d32.getValue().getAreComponentsLoading(), C3274k.m13892a(c2044s.mo7548c(C1998d1.m7352o(C3519q2.m15206a(Modifier.INSTANCE, ProductDetailsIdentifiers.LOADING_INDICATOR), 0.0f, C18518c.f60317a.m48152F5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), InterfaceC3070c.INSTANCE.m12804g()), 1.0f), C0874q.m2762e(), C0874q.m2763f(), null, ComposableSingletons$ProductDetailsScreenKt.INSTANCE.m280038getLambda1$product_details_release(), interfaceC3048a3, 1572870, 16);
                interfaceC3048aMo12172C = interfaceC3048a3;
            } else {
                i16 = 0;
            }
            interfaceC3048aMo12172C.mo12262r();
            C2049t1.m7612a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, f14, 7, null), interfaceC3048aMo12172C, i16);
            interfaceC3048aMo12172C.mo12244l();
            m280047NonTemplateOverlayComponents942rkJo(interfaceC2021k2, interfaceC53426d32.getValue(), f14, function1, interfaceC53426d3.getValue(), interfaceC3048aMo12172C, (i15 & 14) | ((i15 >> 18) & 896) | ((i15 >> 12) & 7168) | (((UniversalDetailParams.$stable | UniversalSearchParams.$stable) | UniversalFilterParams.$stable) << 12));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.productdetails.presentation.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ProductDetailsScreenKt.ProductDetailsContent_4GbNoi8$lambda$44(interfaceC2021k, shoppingComponentManager, interfaceC53426d3, interfaceC53426d32, scrollState, list, choreographyConfig, function1, f14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductDetailsContent_4GbNoi8$lambda$44(InterfaceC2021k interfaceC2021k, ShoppingComponentManager shoppingComponentManager, InterfaceC53426d3 interfaceC53426d3, InterfaceC53426d3 interfaceC53426d32, ScrollState scrollState, List list, ChoreographyConfig choreographyConfig, Function1 function1, float f14, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m280048ProductDetailsContent4GbNoi8(interfaceC2021k, shoppingComponentManager, interfaceC53426d3, interfaceC53426d32, scrollState, list, choreographyConfig, function1, f14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0174 A[LOOP:0: B:92:0x016e->B:94:0x0174, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void ProductDetailsOverlay(final kotlin.InterfaceC53426d3<com.expedia.productdetails.data.UniversalDetailsInputState> r16, final kotlin.InterfaceC53426d3<com.expedia.productdetails.data.UniversalDetailsState> r17, final java.util.List<? extends com.expedia.productdetails.template.ProductDetailsComponent> r18, final kotlin.jvm.functions.Function1<? super com.expedia.productdetails.presentation.ProductDetailsAction, kotlin.Unit> r19, androidx.compose.p019ui.Modifier r20, final ah1.ChoreographyConfig r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 468
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.productdetails.presentation.ProductDetailsScreenKt.ProductDetailsOverlay(n0.d3, n0.d3, java.util.List, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, ah1.d, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductDetailsOverlay$lambda$59(InterfaceC53426d3 interfaceC53426d3, InterfaceC53426d3 interfaceC53426d32, List list, Function1 function1, Modifier modifier, ChoreographyConfig choreographyConfig, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        ProductDetailsOverlay(interfaceC53426d3, interfaceC53426d32, list, function1, modifier, choreographyConfig, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void ProductDetailsRoute(@org.jetbrains.annotations.NotNull final com.expedia.productdetails.presentation.ProductDetailsViewModel r16, androidx.compose.p019ui.Modifier r17, kotlin.jvm.functions.Function1<? super com.expedia.navigation.ShoppingNavAction, kotlin.Unit> r18, androidx.compose.runtime.InterfaceC3048a r19, final int r20, final int r21) {
        /*
            Method dump skipped, instructions count: 350
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.productdetails.presentation.ProductDetailsScreenKt.ProductDetailsRoute(com.expedia.productdetails.presentation.ProductDetailsViewModel, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductDetailsRoute$lambda$1$lambda$0(ShoppingNavAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductDetailsRoute$lambda$4(ProductDetailsViewModel productDetailsViewModel, Modifier modifier, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        ProductDetailsRoute(productDetailsViewModel, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    public static final void ProductDetailsScreen(@NotNull final ShoppingComponentManager<ProductDetailsComponent> layoutManager, @NotNull final ShoppingScreenTemplateState.ProductDetailsTemplateState templateState, @NotNull final InterfaceC53426d3<UniversalDetailsInputState> detailParamsState, @NotNull final InterfaceC53426d3<UniversalDetailsState> detailsState, @NotNull final LodgingPriceAlertsDataPersistence priceAlertsDataPersistence, Modifier modifier, boolean z14, @NotNull final Function1<? super ProductDetailsAction, Unit> onAction, @NotNull final Function2<? super ProductDetailsAction.ShowSnackbar, ? super C42759h, Unit> onShowSnackbar, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Modifier modifier2;
        boolean z15;
        final InterfaceC84103o0 interfaceC84103o0;
        Modifier modifier3;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC53449i1 interfaceC53449i1;
        int i17;
        boolean z16;
        final ScrollState scrollState;
        final ComponentPositionProvider componentPositionProvider;
        int i18;
        InterfaceC53489r2 interfaceC53489r2;
        final Function1<? super ProductDetailsAction, Unit> function1;
        Object obj;
        final InterfaceC53449i1 interfaceC53449i12;
        final InterfaceC53449i1 interfaceC53449i13;
        InterfaceC3048a interfaceC3048a3;
        final Modifier modifier4;
        final boolean z17;
        InterfaceC0862e interfaceC0862e;
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        Intrinsics.checkNotNullParameter(templateState, "templateState");
        Intrinsics.checkNotNullParameter(detailParamsState, "detailParamsState");
        Intrinsics.checkNotNullParameter(detailsState, "detailsState");
        Intrinsics.checkNotNullParameter(priceAlertsDataPersistence, "priceAlertsDataPersistence");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        Intrinsics.checkNotNullParameter(onShowSnackbar, "onShowSnackbar");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(899336651);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(layoutManager) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(templateState) : interfaceC3048aMo12172C.mo12203Q(templateState) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(detailParamsState) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(detailsState) ? 2048 : 1024;
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(priceAlertsDataPersistence) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        int i19 = i15 & 32;
        if (i19 != 0) {
            i16 |= 196608;
            modifier2 = modifier;
        } else {
            modifier2 = modifier;
            if ((i14 & 196608) == 0) {
                i16 |= interfaceC3048aMo12172C.mo12268t(modifier2) ? 131072 : 65536;
            }
        }
        int i24 = i15 & 64;
        if (i24 != 0) {
            i16 |= 1572864;
            z15 = z14;
        } else {
            z15 = z14;
            if ((i14 & 1572864) == 0) {
                i16 |= interfaceC3048aMo12172C.mo12274v(z15) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
            }
        }
        if ((i15 & 128) != 0) {
            i16 |= 12582912;
        } else if ((i14 & 12582912) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onAction) ? 8388608 : 4194304;
        }
        if ((i15 & 256) != 0) {
            i16 |= 100663296;
        } else if ((i14 & 100663296) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onShowSnackbar) ? 67108864 : 33554432;
        }
        if ((38347923 & i16) == 38347922 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a3 = interfaceC3048aMo12172C;
            modifier4 = modifier2;
            z17 = z15;
        } else {
            Modifier modifier5 = i19 != 0 ? Modifier.INSTANCE : modifier2;
            if (i24 != 0) {
                z15 = false;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(899336651, i16, -1, "com.expedia.productdetails.presentation.ProductDetailsScreen (ProductDetailsScreen.kt:215)");
            }
            interfaceC3048aMo12172C.mo12271u(-1313417939);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i14 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            boolean z18 = !ProductDetailsScreen$lambda$17(interfaceC53449i14);
            interfaceC3048aMo12172C.mo12271u(-1313414654);
            int i25 = 29360128 & i16;
            boolean z19 = (i25 == 8388608) | ((i16 & 896) == 256);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z19 || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: com.expedia.productdetails.presentation.i
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ProductDetailsScreenKt.ProductDetailsScreen$lambda$20$lambda$19(onAction, detailParamsState);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C21020d.m61607a(z18, (Function0) objMo12199O2, interfaceC3048aMo12172C, 0, 0);
            final InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O3 = c53498u;
            }
            InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O3).getCoroutineScope();
            ScrollState scrollStateM6664c = ScrollKt.m6664c(0, interfaceC3048aMo12172C, 0, 1);
            ComponentPositionProvider componentPositionProvider2 = (ComponentPositionProvider) interfaceC3048aMo12172C.mo12231e(ComponentPositionProviderKt.getLocalComponentPositionProvider());
            interfaceC3048aMo12172C.mo12271u(-1313399520);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = C53513x2.m167685f(C42759h.m134760k(C42759h.m134762p(0)), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            final InterfaceC53449i1 interfaceC53449i15 = (InterfaceC53449i1) objMo12199O4;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1313395712);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O5 == companion.m12453a()) {
                modifier3 = modifier5;
                interfaceC53449i12 = interfaceC53449i14;
                i17 = i25;
                z16 = z15;
                componentPositionProvider = componentPositionProvider2;
                i18 = 2;
                interfaceC53489r2 = null;
                scrollState = scrollStateM6664c;
                interfaceC84103o0 = coroutineScope;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                obj = new Function1() { // from class: com.expedia.productdetails.presentation.j
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return ProductDetailsScreenKt.ProductDetailsScreen$lambda$25$lambda$24(interfaceC84103o0, interfaceC77835d, onShowSnackbar, onAction, scrollState, componentPositionProvider, interfaceC53449i15, (ProductDetailsAction) obj2);
                    }
                };
                function1 = onAction;
                interfaceC53449i1 = interfaceC53449i15;
                interfaceC3048a2.mo12187I(obj);
                i16 = i16;
            } else {
                interfaceC84103o0 = coroutineScope;
                modifier3 = modifier5;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                interfaceC53449i1 = interfaceC53449i15;
                i17 = i25;
                z16 = z15;
                scrollState = scrollStateM6664c;
                componentPositionProvider = componentPositionProvider2;
                i18 = 2;
                interfaceC53489r2 = null;
                function1 = onAction;
                obj = objMo12199O5;
                interfaceC53449i12 = interfaceC53449i14;
            }
            final Function1 function12 = (Function1) obj;
            interfaceC3048a2.mo12262r();
            UniversalDetailsInputState value = detailParamsState.getValue();
            interfaceC3048a2.mo12271u(-1313365638);
            boolean zMo12268t = interfaceC3048a2.mo12268t(value);
            Object objMo12199O6 = interfaceC3048a2.mo12199O();
            if (zMo12268t || objMo12199O6 == companion.m12453a()) {
                objMo12199O6 = new ChoreographyConfig(z16, z16, detailParamsState.getValue(), ChoreographyContentTransformationKt.getContentTransformation());
                interfaceC3048a2.mo12187I(objMo12199O6);
            }
            final ChoreographyConfig choreographyConfig = (ChoreographyConfig) objMo12199O6;
            interfaceC3048a2.mo12262r();
            List<TemplateComponent> defaultScreenComponents = templateState.getDefaultScreenComponents();
            interfaceC3048a2.mo12271u(-1313355651);
            boolean zMo12268t2 = interfaceC3048a2.mo12268t(defaultScreenComponents);
            Object objMo12199O7 = interfaceC3048a2.mo12199O();
            if (zMo12268t2 || objMo12199O7 == companion.m12453a()) {
                objMo12199O7 = z16 ? CollectionsKt.m123336i1(templateState.getDefaultScreenComponents(), 15) : templateState.getDefaultScreenComponents();
                interfaceC3048a2.mo12187I(objMo12199O7);
            }
            List list = (List) objMo12199O7;
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12271u(-1313346739);
            Object objMo12199O8 = interfaceC3048a2.mo12199O();
            if (objMo12199O8 == companion.m12453a()) {
                objMo12199O8 = C53513x2.m167685f(list, interfaceC53489r2, i18, interfaceC53489r2);
                interfaceC3048a2.mo12187I(objMo12199O8);
            }
            InterfaceC53449i1 interfaceC53449i16 = (InterfaceC53449i1) objMo12199O8;
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12271u(-1313343032);
            if (z16) {
                UniversalDetailsInputState value2 = detailParamsState.getValue();
                interfaceC3048a2.mo12271u(-1313330429);
                boolean z24 = i17 == 8388608;
                Object objMo12199O9 = interfaceC3048a2.mo12199O();
                if (z24 || objMo12199O9 == companion.m12453a()) {
                    objMo12199O9 = new Function1() { // from class: com.expedia.productdetails.presentation.k
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ProductDetailsScreenKt.ProductDetailsScreen$lambda$33$lambda$32(function1, (C53423d0) obj2);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O9);
                }
                interfaceC3048a2.mo12262r();
                C90423g0.m167423c(value2, (Function1) objMo12199O9, interfaceC3048a2, UniversalDetailParams.$stable | UniversalSearchParams.$stable | UniversalFilterParams.$stable);
                InterfaceC0862e interfaceC0862e2 = (InterfaceC0862e) interfaceC3048a2.mo12231e(C6542b.m28547c());
                interfaceC3048a2.mo12271u(-1313316595);
                boolean zMo12203Q = interfaceC3048a2.mo12203Q(interfaceC0862e2) | (i17 == 8388608) | ((i16 & 112) == 32 || ((i16 & 64) != 0 && interfaceC3048a2.mo12203Q(templateState))) | ((i16 & 7168) == 2048) | interfaceC3048a2.mo12203Q(interfaceC84103o0) | interfaceC3048a2.mo12268t(scrollState) | interfaceC3048a2.mo12203Q(componentPositionProvider);
                Object objMo12199O10 = interfaceC3048a2.mo12199O();
                if (zMo12203Q || objMo12199O10 == companion.m12453a()) {
                    ScrollState scrollState2 = scrollState;
                    ComponentPositionProvider componentPositionProvider3 = componentPositionProvider;
                    InterfaceC84103o0 interfaceC84103o02 = interfaceC84103o0;
                    interfaceC0862e = interfaceC0862e2;
                    ProductDetailsScreenKt$ProductDetailsScreen$3$1 productDetailsScreenKt$ProductDetailsScreen$3$1 = new ProductDetailsScreenKt$ProductDetailsScreen$3$1(interfaceC0862e, function1, templateState, detailsState, interfaceC53449i16, interfaceC84103o02, scrollState2, componentPositionProvider3, null);
                    interfaceC53449i13 = interfaceC53449i16;
                    scrollState = scrollState2;
                    interfaceC3048a2.mo12187I(productDetailsScreenKt$ProductDetailsScreen$3$1);
                    objMo12199O10 = productDetailsScreenKt$ProductDetailsScreen$3$1;
                } else {
                    interfaceC0862e = interfaceC0862e2;
                    interfaceC53449i13 = interfaceC53449i16;
                }
                interfaceC3048a2.mo12262r();
                C90423g0.m167427g(interfaceC0862e, (Function2) objMo12199O10, interfaceC3048a2, 0);
            } else {
                interfaceC53449i13 = interfaceC53449i16;
            }
            interfaceC3048a2.mo12262r();
            String id4 = detailParamsState.getValue().getDetailParams().getId();
            interfaceC3048a2.mo12271u(-1313274115);
            Object objMo12199O11 = interfaceC3048a2.mo12199O();
            if (objMo12199O11 == companion.m12453a()) {
                objMo12199O11 = Boolean.valueOf(priceAlertsDataPersistence.isHotelPriceAlertsSheetFirstTime());
                interfaceC3048a2.mo12187I(objMo12199O11);
            }
            boolean zBooleanValue = ((Boolean) objMo12199O11).booleanValue();
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12271u(-1313270261);
            boolean zMo12203Q2 = interfaceC3048a2.mo12203Q(priceAlertsDataPersistence);
            Object objMo12199O12 = interfaceC3048a2.mo12199O();
            if (zMo12203Q2 || objMo12199O12 == companion.m12453a()) {
                objMo12199O12 = new Function0() { // from class: com.expedia.productdetails.presentation.m
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ProductDetailsScreenKt.ProductDetailsScreen$lambda$37$lambda$36(priceAlertsDataPersistence, interfaceC53449i12);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O12);
            }
            Function0 function0 = (Function0) objMo12199O12;
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12271u(-1313265026);
            Object objMo12199O13 = interfaceC3048a2.mo12199O();
            if (objMo12199O13 == companion.m12453a()) {
                objMo12199O13 = new Function0() { // from class: com.expedia.productdetails.presentation.n
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ProductDetailsScreenKt.ProductDetailsScreen$lambda$39$lambda$38(interfaceC53449i12);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O13);
            }
            interfaceC3048a2.mo12262r();
            final Modifier modifier6 = modifier3;
            boolean z25 = z16;
            final ScrollState scrollState3 = scrollState;
            final InterfaceC53449i1 interfaceC53449i17 = interfaceC53449i1;
            interfaceC3048a3 = interfaceC3048a2;
            C77552e1.m243310E(id4, zBooleanValue, function0, (Function0) objMo12199O13, C76975c.m241308e(-213142322, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.productdetails.presentation.ProductDetailsScreenKt.ProductDetailsScreen.7
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a4, Integer num) {
                    invoke(interfaceC3048a4, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a4, int i26) {
                    if ((i26 & 3) == 2 && interfaceC3048a4.mo12229d()) {
                        interfaceC3048a4.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-213142322, i26, -1, "com.expedia.productdetails.presentation.ProductDetailsScreen.<anonymous> (ProductDetailsScreen.kt:336)");
                    }
                    Modifier modifierM7304b = C1995c2.m7304b(modifier6);
                    final ShoppingScreenTemplateState.ProductDetailsTemplateState productDetailsTemplateState = templateState;
                    final InterfaceC53426d3<UniversalDetailsInputState> interfaceC53426d3 = detailParamsState;
                    final InterfaceC53426d3<UniversalDetailsState> interfaceC53426d32 = detailsState;
                    final Function1<ProductDetailsAction, Unit> function13 = function12;
                    final ChoreographyConfig choreographyConfig2 = choreographyConfig;
                    final ShoppingComponentManager<ProductDetailsComponent> shoppingComponentManager = layoutManager;
                    InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(1445634248, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.productdetails.presentation.ProductDetailsScreenKt.ProductDetailsScreen.7.1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a5, Integer num) {
                            invoke(interfaceC3048a5, num.intValue());
                            return Unit.f159932a;
                        }

                        public final void invoke(InterfaceC3048a interfaceC3048a5, int i27) {
                            if ((i27 & 3) == 2 && interfaceC3048a5.mo12229d()) {
                                interfaceC3048a5.mo12256p();
                                return;
                            }
                            if (C3049b.m12463J()) {
                                C3049b.m12472S(1445634248, i27, -1, "com.expedia.productdetails.presentation.ProductDetailsScreen.<anonymous>.<anonymous> (ProductDetailsScreen.kt:339)");
                            }
                            List<TemplateComponent> overlayComponents = productDetailsTemplateState.getOverlayComponents();
                            ShoppingComponentManager<ProductDetailsComponent> shoppingComponentManager2 = shoppingComponentManager;
                            ArrayList arrayList = new ArrayList(C41064g.m123540y(overlayComponents, 10));
                            Iterator<T> it = overlayComponents.iterator();
                            while (it.hasNext()) {
                                arrayList.add(shoppingComponentManager2.getComponent((TemplateComponent) it.next()));
                            }
                            ProductDetailsScreenKt.ProductDetailsOverlay(interfaceC53426d3, interfaceC53426d32, arrayList, function13, null, choreographyConfig2, interfaceC3048a5, (ChoreographyConfig.f4220e << 15) | 3072, 16);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }, interfaceC3048a4, 54);
                    final InterfaceC53449i1<C42759h> interfaceC53449i18 = interfaceC53449i17;
                    final ShoppingComponentManager<ProductDetailsComponent> shoppingComponentManager2 = layoutManager;
                    final InterfaceC53426d3<UniversalDetailsInputState> interfaceC53426d33 = detailParamsState;
                    final InterfaceC53426d3<UniversalDetailsState> interfaceC53426d34 = detailsState;
                    final ScrollState scrollState4 = scrollState3;
                    final ChoreographyConfig choreographyConfig3 = choreographyConfig;
                    final Function1<ProductDetailsAction, Unit> function14 = function12;
                    final ShoppingScreenTemplateState.ProductDetailsTemplateState productDetailsTemplateState2 = templateState;
                    final InterfaceC53449i1<List<TemplateComponent>> interfaceC53449i19 = interfaceC53449i13;
                    C2821u2.m11207a(modifierM7304b, null, null, interfaceC76973aM241308e, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, C76975c.m241308e(-1965175856, true, new Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.productdetails.presentation.ProductDetailsScreenKt.ProductDetailsScreen.7.2
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a5, Integer num) throws Resources.NotFoundException {
                            invoke(interfaceC2006f1, interfaceC3048a5, num.intValue());
                            return Unit.f159932a;
                        }

                        public final void invoke(InterfaceC2006f1 paddingValues, InterfaceC3048a interfaceC3048a5, int i27) throws Resources.NotFoundException {
                            int i28;
                            Intrinsics.checkNotNullParameter(paddingValues, "paddingValues");
                            if ((i27 & 6) == 0) {
                                i28 = i27 | (interfaceC3048a5.mo12268t(paddingValues) ? 4 : 2);
                            } else {
                                i28 = i27;
                            }
                            if ((i28 & 19) == 18 && interfaceC3048a5.mo12229d()) {
                                interfaceC3048a5.mo12256p();
                                return;
                            }
                            if (C3049b.m12463J()) {
                                C3049b.m12472S(-1965175856, i28, -1, "com.expedia.productdetails.presentation.ProductDetailsScreen.<anonymous>.<anonymous> (ProductDetailsScreen.kt:350)");
                            }
                            float bottom = paddingValues.getBottom();
                            ProductDetailsScreenKt.ProductDetailsScreen$lambda$23(interfaceC53449i18, bottom);
                            ShoppingComponentManager<ProductDetailsComponent> shoppingComponentManager3 = shoppingComponentManager2;
                            InterfaceC53426d3<UniversalDetailsInputState> interfaceC53426d35 = interfaceC53426d33;
                            InterfaceC53426d3<UniversalDetailsState> interfaceC53426d36 = interfaceC53426d34;
                            ScrollState scrollState5 = scrollState4;
                            ChoreographyConfig choreographyConfig4 = choreographyConfig3;
                            Function1<ProductDetailsAction, Unit> function15 = function14;
                            ShoppingScreenTemplateState.ProductDetailsTemplateState productDetailsTemplateState3 = productDetailsTemplateState2;
                            InterfaceC53449i1<List<TemplateComponent>> interfaceC53449i110 = interfaceC53449i19;
                            Modifier.Companion companion2 = Modifier.INSTANCE;
                            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
                            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion3.m12812o(), false);
                            int iM167445a = C53447i.m167445a(interfaceC3048a5, 0);
                            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a5.mo12239i();
                            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a5, companion2);
                            InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
                            Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
                            if (interfaceC3048a5.mo12178E() == null) {
                                C53447i.m167447c();
                            }
                            interfaceC3048a5.mo12250n();
                            if (interfaceC3048a5.getInserting()) {
                                interfaceC3048a5.mo12213V(function0M14357a);
                            } else {
                                interfaceC3048a5.mo12241j();
                            }
                            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a5);
                            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion4.m14361e());
                            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
                            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
                            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                            }
                            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
                            C2024l c2024l = C2024l.f10204a;
                            Modifier modifierM13892a = C3274k.m13892a(companion2, 1.0f);
                            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), companion3.m12808k(), interfaceC3048a5, 0);
                            int iM167445a2 = C53447i.m167445a(interfaceC3048a5, 0);
                            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a5.mo12239i();
                            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a5, modifierM13892a);
                            Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
                            if (interfaceC3048a5.mo12178E() == null) {
                                C53447i.m167447c();
                            }
                            interfaceC3048a5.mo12250n();
                            if (interfaceC3048a5.getInserting()) {
                                interfaceC3048a5.mo12213V(function0M14357a2);
                            } else {
                                interfaceC3048a5.mo12241j();
                            }
                            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a5);
                            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion4.m14361e());
                            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
                            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
                            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                            }
                            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
                            C2044s c2044s = C2044s.f10280a;
                            Modifier modifierTrackComponentPosition = ComponentPositionProviderKt.trackComponentPosition(companion2, ProductDetailsComponentIdKt.PRODUCT_DETAILS_NAVIGATION_BAR);
                            List<TemplateComponent> toolbarComponents = productDetailsTemplateState3.getToolbarComponents();
                            ArrayList arrayList = new ArrayList(C41064g.m123540y(toolbarComponents, 10));
                            Iterator<T> it = toolbarComponents.iterator();
                            while (it.hasNext()) {
                                arrayList.add(shoppingComponentManager3.getComponent((TemplateComponent) it.next()));
                            }
                            ProductDetailsToolbarKt.ProductDetailsToolbar(modifierTrackComponentPosition, interfaceC53426d35, interfaceC53426d36, arrayList, function15, interfaceC3048a5, 24576);
                            ShareBannerKt.ShareBanner(interfaceC53426d35, null, interfaceC3048a5, 0, 2);
                            interfaceC3048a5.mo12244l();
                            ProductDetailsScreenKt.m280048ProductDetailsContent4GbNoi8(c2024l, shoppingComponentManager3, interfaceC53426d35, interfaceC53426d36, scrollState5, ProductDetailsScreenKt.ProductDetailsScreen$lambda$29(interfaceC53449i110), choreographyConfig4, function15, bottom, interfaceC3048a5, (ChoreographyConfig.f4220e << 18) | 12582918);
                            interfaceC3048a5.mo12244l();
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }, interfaceC3048a4, 54), interfaceC3048a4, 3072, 12582912, 131062);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048a3, 54), interfaceC3048a3, 27696, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier4 = modifier6;
            z17 = z25;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a3.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.productdetails.presentation.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return ProductDetailsScreenKt.ProductDetailsScreen$lambda$40(layoutManager, templateState, detailParamsState, detailsState, priceAlertsDataPersistence, modifier4, z17, onAction, onShowSnackbar, i14, i15, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    private static final boolean ProductDetailsScreen$lambda$17(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    private static final void ProductDetailsScreen$lambda$18(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductDetailsScreen$lambda$20$lambda$19(Function1 function1, InterfaceC53426d3 interfaceC53426d3) {
        UniversalSearchParams searchParams = ((UniversalDetailsInputState) interfaceC53426d3.getValue()).getSearchParams();
        function1.invoke(new ProductDetailsAction.NavigateBack(searchParams instanceof LodgingSearchParams ? (LodgingSearchParams) searchParams : null, ((UniversalDetailsInputState) interfaceC53426d3.getValue()).getFilterParams()));
        return Unit.f159932a;
    }

    private static final float ProductDetailsScreen$lambda$22(InterfaceC53449i1<C42759h> interfaceC53449i1) {
        return interfaceC53449i1.getValue().m134769v();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProductDetailsScreen$lambda$23(InterfaceC53449i1<C42759h> interfaceC53449i1, float f14) {
        interfaceC53449i1.setValue(C42759h.m134760k(f14));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductDetailsScreen$lambda$25$lambda$24(InterfaceC84103o0 interfaceC84103o0, InterfaceC77835d interfaceC77835d, Function2 function2, Function1 function1, ScrollState scrollState, ComponentPositionProvider componentPositionProvider, InterfaceC53449i1 interfaceC53449i1, ProductDetailsAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof ProductDetailsAction.ScrollToComponent) {
            C84086k.m264625d(interfaceC84103o0, null, null, new ProductDetailsScreenKt$ProductDetailsScreen$actionHandler$1$1$1(scrollState, componentPositionProvider, it, null), 3, null);
        } else if (it instanceof ProductDetailsAction.ShowCalendar) {
            interfaceC77835d.publish(new C87307s());
        } else if (it instanceof ProductDetailsAction.ShowTravelerSelector) {
            interfaceC77835d.publish(new C87315u());
        } else if (it instanceof ProductDetailsAction.ShowSnackbar) {
            function2.invoke(it, C42759h.m134760k(ProductDetailsScreen$lambda$22(interfaceC53449i1)));
        } else {
            function1.invoke(it);
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<TemplateComponent> ProductDetailsScreen$lambda$29(InterfaceC53449i1<List<TemplateComponent>> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC53418c0 ProductDetailsScreen$lambda$33$lambda$32(final Function1 function1, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        function1.invoke(new ProductDetailsAction.ShowComponentsLoading(true));
        return new InterfaceC53418c0() { // from class: com.expedia.productdetails.presentation.ProductDetailsScreenKt$ProductDetailsScreen$lambda$33$lambda$32$$inlined$onDispose$1
            @Override // kotlin.InterfaceC53418c0
            public void dispose() {
                function1.invoke(new ProductDetailsAction.ShowComponentsLoading(false));
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductDetailsScreen$lambda$37$lambda$36(LodgingPriceAlertsDataPersistence lodgingPriceAlertsDataPersistence, InterfaceC53449i1 interfaceC53449i1) {
        ProductDetailsScreen$lambda$18(interfaceC53449i1, true);
        lodgingPriceAlertsDataPersistence.updateHotelPriceAlertsSheetFirstTime();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductDetailsScreen$lambda$39$lambda$38(InterfaceC53449i1 interfaceC53449i1) {
        ProductDetailsScreen$lambda$18(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductDetailsScreen$lambda$40(ShoppingComponentManager shoppingComponentManager, ShoppingScreenTemplateState.ProductDetailsTemplateState productDetailsTemplateState, InterfaceC53426d3 interfaceC53426d3, InterfaceC53426d3 interfaceC53426d32, LodgingPriceAlertsDataPersistence lodgingPriceAlertsDataPersistence, Modifier modifier, boolean z14, Function1 function1, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        ProductDetailsScreen(shoppingComponentManager, productDetailsTemplateState, interfaceC53426d3, interfaceC53426d32, lodgingPriceAlertsDataPersistence, modifier, z14, function1, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:118:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0146  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void ProductDetailsScreenWrapper(final com.expedia.productdetails.presentation.ProductDetailsViewModel r19, final androidx.compose.p019ui.Modifier r20, boolean r21, final kotlin.jvm.functions.Function1<? super com.expedia.navigation.ShoppingNavAction, kotlin.Unit> r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 678
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.productdetails.presentation.ProductDetailsScreenKt.ProductDetailsScreenWrapper(com.expedia.productdetails.presentation.ProductDetailsViewModel, androidx.compose.ui.Modifier, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ProductDetailsScreenWrapper$lambda$14$lambda$13$lambda$10$lambda$9 */
    public static final Unit m44788xd9aef89d(ProductDetailsViewModel productDetailsViewModel, Function1 function1, ProductDetailsAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        productDetailsViewModel.onProductDetailsAction(it, function1);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ProductDetailsScreenWrapper$lambda$14$lambda$13$lambda$12$lambda$11 */
    public static final Unit m44789x85f97fbe(Function1 function1, ProductDetailsAction.ShowSnackbar action, C42759h c42759h) {
        Intrinsics.checkNotNullParameter(action, "action");
        function1.invoke(new ShoppingNavAction.ShowSnackbar(action.getSnackbarModel(), c42759h.m134769v(), null));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ProductDetailsScreenWrapper$lambda$14$lambda$13$lambda$6$lambda$5 */
    public static final Unit m44790x41a87aaa(ProductDetailsViewModel productDetailsViewModel, Function1 function1) {
        productDetailsViewModel.onProductDetailsAction(ProductDetailsAction.ReloadTemplate.INSTANCE, function1);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ProductDetailsScreenWrapper$lambda$14$lambda$13$lambda$8$lambda$7 */
    public static final Unit m44791x2a3b5cea(ProductDetailsViewModel productDetailsViewModel, Function1 function1) {
        UniversalSearchParams searchParams = productDetailsViewModel.getInputParams().getValue().getSearchParams();
        productDetailsViewModel.onProductDetailsAction(new ProductDetailsAction.NavigateBack(searchParams instanceof LodgingSearchParams ? (LodgingSearchParams) searchParams : null, productDetailsViewModel.getInputParams().getValue().getFilterParams()), function1);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductDetailsScreenWrapper$lambda$15(ProductDetailsViewModel productDetailsViewModel, Modifier modifier, boolean z14, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        ProductDetailsScreenWrapper(productDetailsViewModel, modifier, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadNextBatch(ShoppingScreenTemplateState.ProductDetailsTemplateState productDetailsTemplateState, List<TemplateComponent> list, Function1<? super List<TemplateComponent>, Unit> function1) {
        List listM0 = CollectionsKt.m123343m0(productDetailsTemplateState.getDefaultScreenComponents(), list.size());
        if (listM0.isEmpty()) {
            return;
        }
        function1.invoke(CollectionsKt.m123319V0(list, listM0));
    }
}
