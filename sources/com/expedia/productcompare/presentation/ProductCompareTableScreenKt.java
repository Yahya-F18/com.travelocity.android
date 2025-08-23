package com.expedia.productcompare.presentation;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bk0.C6676g;
import bk0.ViewMetadata;
import cd3.AbstractC7990d;
import com.expedia.data.compare.ProductCompareTableParams;
import com.expedia.data.compare.SheetToolbar;
import com.expedia.navigation.ShoppingNavAction;
import com.expedia.productcompare.presentation.ProductCompareTableScreenKt;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.TripItemsToCompareInput;
import nz2.C56437c;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p662v4.C77246a;
import rz2.C66903q;
import s72.C68042r;
import tq2.C73982j1;
import tz2.AbstractC74583o;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import yq2.AbstractC85947a;
import yq2.C85950d;
import za3.C87006f;

/* compiled from: ProductCompareTableScreen.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a-\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a7\u0010\n\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\b2\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0001¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/productcompare/presentation/ProductCompareTableViewModel;", "viewModel", "Lkotlin/Function1;", "Lcom/expedia/navigation/ShoppingNavAction;", "", "onNavAction", "ProductCompareTableRoute", "(Lcom/expedia/productcompare/presentation/ProductCompareTableViewModel;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Ltz2/v;", "tracking", "ProductCompareTableScreen", "(Lcom/expedia/productcompare/presentation/ProductCompareTableViewModel;Ltz2/v;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "product-compare_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class ProductCompareTableScreenKt {

    /* compiled from: ProductCompareTableScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.productcompare.presentation.ProductCompareTableScreenKt$ProductCompareTableScreen$2 */
    public static final class C171862 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ Function1<ShoppingNavAction, Unit> $onNavAction;
        final /* synthetic */ InterfaceC74590v $tracking;
        final /* synthetic */ ProductCompareTableViewModel $viewModel;

        /* compiled from: ProductCompareTableScreen.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: com.expedia.productcompare.presentation.ProductCompareTableScreenKt$ProductCompareTableScreen$2$2, reason: invalid class name */
        public static final class AnonymousClass2 implements Function2<InterfaceC3048a, Integer, Unit> {
            final /* synthetic */ InterfaceC53426d3<ProductCompareTableParams> $params;

            public AnonymousClass2(InterfaceC53426d3<ProductCompareTableParams> interfaceC53426d3) {
                this.$params = interfaceC53426d3;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(AbstractC85947a it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                TripItemsToCompareInput tripItemsToCompareInput;
                AbstractC46506w0<List<String>> abstractC46506w0M152870b;
                List<String> listM146515a;
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-2063292659, i14, -1, "com.expedia.productcompare.presentation.ProductCompareTableScreen.<anonymous>.<anonymous> (ProductCompareTableScreen.kt:63)");
                }
                ProductCompareTableParams value = this.$params.getValue();
                int size = (value == null || (tripItemsToCompareInput = value.getTripItemsToCompareInput()) == null || (abstractC46506w0M152870b = tripItemsToCompareInput.m152870b()) == null || (listM146515a = abstractC46506w0M152870b.m146515a()) == null) ? 0 : listM146515a.size();
                interfaceC3048a.mo12271u(1617462946);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: com.expedia.productcompare.presentation.g
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ProductCompareTableScreenKt.C171862.AnonymousClass2.invoke$lambda$1$lambda$0((AbstractC85947a) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C85950d c85950d = new C85950d((Function1) objMo12199O, C74592x.m234673a((InterfaceC74591w) interfaceC3048a.mo12231e(C66903q.m209722U())), (AbstractC74583o) interfaceC3048a.mo12231e(C66903q.m209714M()), false, 8, null);
                ProductCompareTableParams value2 = this.$params.getValue();
                C73982j1.m233215p(size, c85950d, false, false, null, null, null, value2 != null ? value2.getTripItemsToCompareInput() : null, null, interfaceC3048a, (C85950d.f354454v << 3) | 1597824, 296);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public C171862(ProductCompareTableViewModel productCompareTableViewModel, InterfaceC74590v interfaceC74590v, Function1<? super ShoppingNavAction, Unit> function1) {
            this.$viewModel = productCompareTableViewModel;
            this.$tracking = interfaceC74590v;
            this.$onNavAction = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(InterfaceC74590v interfaceC74590v, InterfaceC53426d3 interfaceC53426d3, Function1 function1) {
            SheetToolbar toolbar;
            ProductCompareTableParams productCompareTableParams = (ProductCompareTableParams) interfaceC53426d3.getValue();
            C68042r.m213549l(interfaceC74590v, (productCompareTableParams == null || (toolbar = productCompareTableParams.getToolbar()) == null) ? null : toolbar.getCloseAnalytics());
            function1.invoke(ShoppingNavAction.NavigateBack.INSTANCE);
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(InterfaceC74590v interfaceC74590v, InterfaceC53426d3 interfaceC53426d3, Function1 function1) {
            SheetToolbar toolbar;
            ProductCompareTableParams productCompareTableParams = (ProductCompareTableParams) interfaceC53426d3.getValue();
            C68042r.m213549l(interfaceC74590v, (productCompareTableParams == null || (toolbar = productCompareTableParams.getToolbar()) == null) ? null : toolbar.getCloseAnalytics());
            function1.invoke(ShoppingNavAction.NavigateBack.INSTANCE);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            SheetToolbar toolbar;
            String closeAccessibility;
            SheetToolbar toolbar2;
            String title;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1675846329, i14, -1, "com.expedia.productcompare.presentation.ProductCompareTableScreen.<anonymous> (ProductCompareTableScreen.kt:45)");
            }
            final InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(this.$viewModel.getProductCompareTableParams(), null, null, null, interfaceC3048a, 0, 7);
            ProductCompareTableParams productCompareTableParams = (ProductCompareTableParams) interfaceC53426d3M242495c.getValue();
            String str = (productCompareTableParams == null || (toolbar2 = productCompareTableParams.getToolbar()) == null || (title = toolbar2.getTitle()) == null) ? "" : title;
            ProductCompareTableParams productCompareTableParams2 = (ProductCompareTableParams) interfaceC53426d3M242495c.getValue();
            String str2 = (productCompareTableParams2 == null || (toolbar = productCompareTableParams2.getToolbar()) == null || (closeAccessibility = toolbar.getCloseAccessibility()) == null) ? "" : closeAccessibility;
            interfaceC3048a.mo12271u(132966653);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.$tracking) | interfaceC3048a.mo12268t(interfaceC53426d3M242495c) | interfaceC3048a.mo12268t(this.$onNavAction);
            final InterfaceC74590v interfaceC74590v = this.$tracking;
            final Function1<ShoppingNavAction, Unit> function1 = this.$onNavAction;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.productcompare.presentation.e
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ProductCompareTableScreenKt.C171862.invoke$lambda$1$lambda$0(interfaceC74590v, interfaceC53426d3M242495c, function1);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            AbstractC7990d.e eVar = new AbstractC7990d.e(str, (Function0) objMo12199O, str2, null, null, null, false, C76975c.m241308e(-2063292659, true, new AnonymousClass2(interfaceC53426d3M242495c), interfaceC3048a, 54), 56, null);
            interfaceC3048a.mo12271u(132957233);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.$tracking) | interfaceC3048a.mo12268t(interfaceC53426d3M242495c) | interfaceC3048a.mo12268t(this.$onNavAction);
            final InterfaceC74590v interfaceC74590v2 = this.$tracking;
            final Function1<ShoppingNavAction, Unit> function12 = this.$onNavAction;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: com.expedia.productcompare.presentation.f
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ProductCompareTableScreenKt.C171862.invoke$lambda$3$lambda$2(interfaceC74590v2, interfaceC53426d3M242495c, function12);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C87006f.m273044b(null, null, (Function0) objMo12199O2, eVar, true, false, interfaceC3048a, (AbstractC7990d.e.f41035o << 9) | 221184, 3);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    public static final void ProductCompareTableRoute(@NotNull ProductCompareTableViewModel viewModel, final Function1<? super ShoppingNavAction, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final ProductCompareTableViewModel productCompareTableViewModel;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1127983813);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(viewModel) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            productCompareTableViewModel = viewModel;
        } else {
            if (i17 != 0) {
                interfaceC3048aMo12172C.mo12271u(-927900298);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: com.expedia.productcompare.presentation.a
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ProductCompareTableScreenKt.ProductCompareTableRoute$lambda$1$lambda$0((ShoppingNavAction) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function1 = (Function1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            }
            Function1<? super ShoppingNavAction, Unit> function12 = function1;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1127983813, i16, -1, "com.expedia.productcompare.presentation.ProductCompareTableRoute (ProductCompareTableScreen.kt:25)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, ProductCompareTableIdentifiers.TEST_TAG_PRODUCT_COMPARE_TABLE);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            productCompareTableViewModel = viewModel;
            ProductCompareTableScreen(productCompareTableViewModel, null, function12, interfaceC3048aMo12172C, (i16 & 14) | ((i16 << 3) & 896), 2);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            function1 = function12;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.productcompare.presentation.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ProductCompareTableScreenKt.ProductCompareTableRoute$lambda$3(productCompareTableViewModel, function1, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductCompareTableRoute$lambda$1$lambda$0(ShoppingNavAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductCompareTableRoute$lambda$3(ProductCompareTableViewModel productCompareTableViewModel, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        ProductCompareTableRoute(productCompareTableViewModel, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    public static final void ProductCompareTableScreen(@NotNull final ProductCompareTableViewModel viewModel, InterfaceC74590v interfaceC74590v, Function1<? super ShoppingNavAction, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(596773259);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(viewModel) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i14 & 48) == 0) {
            i16 |= ((i15 & 2) == 0 && interfaceC3048aMo12172C.mo12203Q(interfaceC74590v)) ? 32 : 16;
        }
        int i17 = i15 & 4;
        if (i17 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            interfaceC3048aMo12172C.mo12207S();
            if ((i14 & 1) == 0 || interfaceC3048aMo12172C.mo12259q()) {
                if ((i15 & 2) != 0) {
                    interfaceC74590v = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
                    i16 &= -113;
                }
                if (i17 != 0) {
                    interfaceC3048aMo12172C.mo12271u(881691651);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: com.expedia.productcompare.presentation.c
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ProductCompareTableScreenKt.ProductCompareTableScreen$lambda$5$lambda$4((ShoppingNavAction) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    function1 = (Function1) objMo12199O;
                    interfaceC3048aMo12172C.mo12262r();
                }
            } else {
                interfaceC3048aMo12172C.mo12256p();
                if ((i15 & 2) != 0) {
                    i16 &= -113;
                }
            }
            interfaceC3048aMo12172C.mo12189J();
            if (C3049b.m12463J()) {
                C3049b.m12472S(596773259, i16, -1, "com.expedia.productcompare.presentation.ProductCompareTableScreen (ProductCompareTableScreen.kt:41)");
            }
            C56437c.m175771c(C6676g.m28999f(interfaceC3048aMo12172C, 0), C76975c.m241308e(1675846329, true, new C171862(viewModel, interfaceC74590v, function1), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, ViewMetadata.f35027d | 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final InterfaceC74590v interfaceC74590v2 = interfaceC74590v;
        final Function1<? super ShoppingNavAction, Unit> function12 = function1;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.productcompare.presentation.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ProductCompareTableScreenKt.ProductCompareTableScreen$lambda$6(viewModel, interfaceC74590v2, function12, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductCompareTableScreen$lambda$5$lambda$4(ShoppingNavAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductCompareTableScreen$lambda$6(ProductCompareTableViewModel productCompareTableViewModel, InterfaceC74590v interfaceC74590v, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        ProductCompareTableScreen(productCompareTableViewModel, interfaceC74590v, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
