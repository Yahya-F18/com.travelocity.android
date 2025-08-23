package com.expedia.productdetails.presentation;

import ah1.ChoreographyConfig;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2007f2;
import androidx.compose.foundation.layout.InterfaceC2064y1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.ColorKt;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3518q1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.ComponentActivity;
import com.expedia.data.UniversalSearchParams;
import com.expedia.data.lodging.LodgingSearchParams;
import com.expedia.productdetails.data.ComponentPositionProvider;
import com.expedia.productdetails.data.ComponentPositionProviderKt;
import com.expedia.productdetails.data.UniversalDetailsInputState;
import com.expedia.productdetails.data.UniversalDetailsState;
import com.expedia.productdetails.presentation.ProductDetailsAction;
import com.expedia.productdetails.template.ProductDetailsComponent;
import com.expedia.productdetails.template.ProductDetailsComponentId;
import com.p063eg.shareduicomponents.lodging.C9324R;
import gb3.C29279h;
import java.util.ArrayList;
import java.util.List;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nd3.AbstractC54951c;
import nd3.AbstractC54976y;
import nd3.EGDSToolBarActionElement;
import nd3.EnumC54971t;
import nd3.EnumC54973v;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p396l2.InterfaceC42755d;
import p423m3.C46079q1;
import p423m3.C46084r2;
import p607t1.C71330i;
import p658v0.C76975c;

/* compiled from: ProductDetailsToolbar.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aU\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00022\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a/\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u001c\u0010\u001d\u001aO\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0007*\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0001¢\u0006\u0004\b\u001f\u0010 ¨\u0006#²\u0006\f\u0010\"\u001a\u00020!8\nX\u008a\u0084\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ln0/d3;", "Lcom/expedia/productdetails/data/UniversalDetailsInputState;", "detailParamsState", "Lcom/expedia/productdetails/data/UniversalDetailsState;", "detailsState", "", "Lcom/expedia/productdetails/template/ProductDetailsComponent;", "toolbarActions", "Lkotlin/Function1;", "Lcom/expedia/productdetails/presentation/ProductDetailsAction;", "", "onAction", "ProductDetailsToolbar", "(Landroidx/compose/ui/Modifier;Ln0/d3;Ln0/d3;Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Landroidx/activity/ComponentActivity;", "componentActivityContext", "Landroidx/compose/ui/graphics/Color;", "statusBarColor", "", "isDarkMode", "isCarouselVisible", "setStatusBarColor-RPmYEkk", "(Landroidx/activity/ComponentActivity;JZZ)V", "setStatusBarColor", "carouselVisible", "Lnd3/y;", "getToolbarType", "(Z)Lnd3/y;", "Lnd3/a;", "getActionElementForToolbar", "(Ljava/util/List;Ln0/d3;Ln0/d3;Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "Ll2/h;", "statusBarHeightDp", "product-details_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class ProductDetailsToolbarKt {
    public static final void ProductDetailsToolbar(@NotNull final Modifier modifier, @NotNull final InterfaceC53426d3<UniversalDetailsInputState> detailParamsState, @NotNull final InterfaceC53426d3<UniversalDetailsState> detailsState, @NotNull final List<? extends ProductDetailsComponent> toolbarActions, @NotNull final Function1<? super ProductDetailsAction, Unit> onAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC53426d3 interfaceC53426d3;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(detailParamsState, "detailParamsState");
        Intrinsics.checkNotNullParameter(detailsState, "detailsState");
        Intrinsics.checkNotNullParameter(toolbarActions, "toolbarActions");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1910312756);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(detailParamsState) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(detailsState) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(toolbarActions) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onAction) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1910312756, i15, -1, "com.expedia.productdetails.presentation.ProductDetailsToolbar (ProductDetailsToolbar.kt:52)");
            }
            final InterfaceC2064y1 interfaceC2064y1M7417e = C2007f2.m7417e(InterfaceC2064y1.INSTANCE, interfaceC3048aMo12172C, 6);
            final InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g());
            interfaceC3048aMo12172C.mo12271u(1684940501);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(interfaceC2064y1M7417e) | interfaceC3048aMo12172C.mo12268t(interfaceC42755d);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53493s2.m167617d(new Function0() { // from class: com.expedia.productdetails.presentation.y
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ProductDetailsToolbarKt.ProductDetailsToolbar$lambda$2$lambda$1(interfaceC42755d, interfaceC2064y1M7417e);
                    }
                });
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53426d3 interfaceC53426d32 = (InterfaceC53426d3) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            final ComponentPositionProvider componentPositionProvider = (ComponentPositionProvider) interfaceC3048aMo12172C.mo12231e(ComponentPositionProviderKt.getLocalComponentPositionProvider());
            boolean zM10476a = C2654u.m10476a(interfaceC3048aMo12172C, 0);
            Object objMo12231e = interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            Intrinsics.m123813h(objMo12231e, "null cannot be cast to non-null type androidx.activity.ComponentActivity");
            ComponentActivity componentActivity = (ComponentActivity) objMo12231e;
            interfaceC3048aMo12172C.mo12271u(1684952227);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53493s2.m167617d(new Function0() { // from class: com.expedia.productdetails.presentation.z
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(ProductDetailsToolbarKt.ProductDetailsToolbar$lambda$5$lambda$4(componentPositionProvider));
                    }
                });
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            InterfaceC53426d3 interfaceC53426d33 = (InterfaceC53426d3) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1684960982);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(new AbstractC54976y.c(EnumC54973v.f217488e), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1684975308);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(componentActivity) | interfaceC3048aMo12172C.mo12274v(zM10476a);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new ProductDetailsToolbarKt$ProductDetailsToolbar$1$1(interfaceC53426d33, interfaceC53449i1, componentActivity, zM10476a, null);
                interfaceC53426d3 = interfaceC53426d33;
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            } else {
                interfaceC53426d3 = interfaceC53426d33;
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(interfaceC53426d3, (Function2) objMo12199O4, interfaceC3048aMo12172C, 6);
            if (!((Boolean) interfaceC3048aMo12172C.mo12231e(C3518q1.m15205a())).booleanValue() && C42759h.m134761m(ProductDetailsToolbar$lambda$3(interfaceC53426d32), C42759h.m134762p(0)) <= 0) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.productdetails.presentation.a0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ProductDetailsToolbarKt.ProductDetailsToolbar$lambda$8(modifier, detailParamsState, detailsState, toolbarActions, onAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(modifier, 0.0f, ProductDetailsToolbar$lambda$3(interfaceC53426d32), 0.0f, 0.0f, 13, null), ProductDetailsIdentifiers.TEST_TAG_TOOLBAR);
            AbstractC54976y abstractC54976y = (AbstractC54976y) interfaceC53449i1.getValue();
            EnumC54971t enumC54971t = EnumC54971t.f217475e;
            String strM223057b = C71330i.m223057b(C9324R.string.back_accessibility, interfaceC3048aMo12172C, 0);
            String productDetailsTitle = detailsState.getValue().getProductDetailsTitle();
            List<EGDSToolBarActionElement> actionElementForToolbar = getActionElementForToolbar(toolbarActions, detailsState, detailParamsState, onAction);
            interfaceC3048aMo12172C.mo12271u(1685018791);
            boolean z14 = ((57344 & i15) == 16384) | ((i15 & 112) == 32);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new Function0() { // from class: com.expedia.productdetails.presentation.b0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ProductDetailsToolbarKt.ProductDetailsToolbar$lambda$10$lambda$9(onAction, detailParamsState);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            interfaceC3048aMo12172C.mo12262r();
            C29279h.m87161b(abstractC54976y, enumC54971t, (Function0) objMo12199O5, modifierM15206a, productDetailsTitle, null, null, false, strM223057b, null, actionElementForToolbar, null, null, interfaceC3048aMo12172C, AbstractC54976y.f217504c | 48, 0, 6880);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: com.expedia.productdetails.presentation.c0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ProductDetailsToolbarKt.ProductDetailsToolbar$lambda$11(modifier, detailParamsState, detailsState, toolbarActions, onAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductDetailsToolbar$lambda$10$lambda$9(Function1 function1, InterfaceC53426d3 interfaceC53426d3) {
        UniversalSearchParams searchParams = ((UniversalDetailsInputState) interfaceC53426d3.getValue()).getSearchParams();
        function1.invoke(new ProductDetailsAction.NavigateBack(searchParams instanceof LodgingSearchParams ? (LodgingSearchParams) searchParams : null, ((UniversalDetailsInputState) interfaceC53426d3.getValue()).getFilterParams()));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductDetailsToolbar$lambda$11(Modifier modifier, InterfaceC53426d3 interfaceC53426d3, InterfaceC53426d3 interfaceC53426d32, List list, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        ProductDetailsToolbar(modifier, interfaceC53426d3, interfaceC53426d32, list, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C42759h ProductDetailsToolbar$lambda$2$lambda$1(InterfaceC42755d interfaceC42755d, InterfaceC2064y1 interfaceC2064y1) {
        return C42759h.m134760k(interfaceC42755d.mo6764w(interfaceC2064y1.mo7244d(interfaceC42755d)));
    }

    private static final float ProductDetailsToolbar$lambda$3(InterfaceC53426d3<C42759h> interfaceC53426d3) {
        return interfaceC53426d3.getValue().m134769v();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ProductDetailsToolbar$lambda$5$lambda$4(ComponentPositionProvider componentPositionProvider) {
        return componentPositionProvider.getVisibleComponents().getValue().contains(ProductDetailsComponentId.PRODUCT_DETAILS_CAROUSEL.getIdentifier());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductDetailsToolbar$lambda$8(Modifier modifier, InterfaceC53426d3 interfaceC53426d3, InterfaceC53426d3 interfaceC53426d32, List list, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        ProductDetailsToolbar(modifier, interfaceC53426d3, interfaceC53426d32, list, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NotNull
    public static final List<EGDSToolBarActionElement> getActionElementForToolbar(@NotNull List<? extends ProductDetailsComponent> list, @NotNull final InterfaceC53426d3<UniversalDetailsState> detailsState, @NotNull final InterfaceC53426d3<UniversalDetailsInputState> detailParamsState, @NotNull final Function1<? super ProductDetailsAction, Unit> onAction) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(detailsState, "detailsState");
        Intrinsics.checkNotNullParameter(detailParamsState, "detailParamsState");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        List<? extends ProductDetailsComponent> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        for (final ProductDetailsComponent productDetailsComponent : list2) {
            arrayList.add(new EGDSToolBarActionElement(productDetailsComponent.getIdentifier().getIdentifier(), new AbstractC54951c.a(C76975c.m241306c(-1587220238, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.productdetails.presentation.ProductDetailsToolbarKt$getActionElementForToolbar$1$1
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
                        C3049b.m12472S(-1587220238, i14, -1, "com.expedia.productdetails.presentation.getActionElementForToolbar.<anonymous>.<anonymous> (ProductDetailsToolbar.kt:167)");
                    }
                    ProductDetailsComponent productDetailsComponent2 = productDetailsComponent;
                    productDetailsComponent2.ComponentView(C3519q2.m15206a(Modifier.INSTANCE, productDetailsComponent2.getIdentifier().getIdentifier()), detailsState, detailParamsState, new ChoreographyConfig(false, false, null, null, 14, null), onAction, interfaceC3048a, ChoreographyConfig.f4220e << 9);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            })), null, null, null, false, null, 124, null));
        }
        return arrayList;
    }

    @NotNull
    public static final AbstractC54976y getToolbarType(boolean z14) {
        return z14 ? new AbstractC54976y.c(EnumC54973v.f217488e) : new AbstractC54976y.a(EnumC54973v.f217488e);
    }

    /* renamed from: setStatusBarColor-RPmYEkk, reason: not valid java name */
    public static final void m280050setStatusBarColorRPmYEkk(@NotNull ComponentActivity componentActivityContext, long j14, boolean z14, boolean z15) {
        Intrinsics.checkNotNullParameter(componentActivityContext, "componentActivityContext");
        componentActivityContext.getWindow().setStatusBarColor(ColorKt.m279789toArgb8_81llA(j14));
        C46084r2 c46084r2M145379a = C46079q1.m145379a(componentActivityContext.getWindow(), componentActivityContext.getWindow().getDecorView());
        Intrinsics.checkNotNullExpressionValue(c46084r2M145379a, "getInsetsController(...)");
        c46084r2M145379a.m145425e((z14 || z15) ? false : true);
        c46084r2M145379a.m145424d((z14 || z15) ? false : true);
    }
}
