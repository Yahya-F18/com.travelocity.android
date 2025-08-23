package com.expedia.productsearchresults.presentation.components;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.compose.C3658e;
import androidx.constraintlayout.compose.C3660f;
import androidx.constraintlayout.compose.C3662g;
import androidx.constraintlayout.compose.C3673l0;
import androidx.constraintlayout.compose.C3679o0;
import androidx.constraintlayout.compose.ConstraintLayoutKt;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.InterfaceC3661f0;
import androidx.constraintlayout.compose.InterfaceC3681p0;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.productsearchresults.utils.ProductSearchResultsIdentifiers;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.C53512x1;
import kotlin.C53513x2;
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
import md3.AbstractC52073a;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p607t1.C71326e;
import p607t1.C71330i;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: ProductEmptySearchResults.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a\u001d\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Lkotlin/Function0;", "", "onEditSearchButtonClicked", "EmptyResultsScreen", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "product-search-results_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class ProductEmptySearchResultsKt {
    public static final void EmptyResultsScreen(@NotNull final Function0<Unit> onEditSearchButtonClicked, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(onEditSearchButtonClicked, "onEditSearchButtonClicked");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1539444193);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(onEditSearchButtonClicked) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1539444193, i15, -1, "com.expedia.productsearchresults.presentation.components.EmptyResultsScreen (ProductEmptySearchResults.kt:25)");
            }
            Modifier modifierM7348k = C1998d1.m7348k(C2043r1.m7571f(C3519q2.m15206a(Modifier.INSTANCE, ProductSearchResultsIdentifiers.TEST_TAG_EMPTY_RESULTS), 0.0f, 1, null), C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b));
            interfaceC3048aMo12172C.mo12197N(-270267587);
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C3673l0();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12221Z();
            final C3673l0 c3673l0 = (C3673l0) objMo12199O;
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new ConstraintLayoutScope();
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12221Z();
            final ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objMo12199O2;
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12221Z();
            Pair<InterfaceC3321k0, Function0<Unit>> pairM15574j = ConstraintLayoutKt.m15574j(257, constraintLayoutScope, (InterfaceC53449i1) objMo12199O3, c3673l0, interfaceC3048aMo12172C, 4544);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            InterfaceC3321k0 interfaceC3321k0M122967a = pairM15574j.m122967a();
            final Function0<Unit> function0M122968b = pairM15574j.m122968b();
            Function1<InterfaceC77038w, Unit> function1 = new Function1<InterfaceC77038w, Unit>() { // from class: com.expedia.productsearchresults.presentation.components.ProductEmptySearchResultsKt$EmptyResultsScreen$$inlined$ConstraintLayout$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                    invoke2(interfaceC77038w);
                    return Unit.f159932a;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull InterfaceC77038w semantics) {
                    Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                    C3679o0.m15752a(semantics, c3673l0);
                }
            };
            final int i16 = 0;
            C3297c0.m13978a(C77028m.m241498f(modifierM7348k, false, function1, 1, null), C76975c.m241305b(interfaceC3048aMo12172C, -819894182, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.productsearchresults.presentation.components.ProductEmptySearchResultsKt$EmptyResultsScreen$$inlined$ConstraintLayout$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a2, int i17) {
                    if (((i17 & 11) ^ 2) == 0 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    int helpersHashCode = constraintLayoutScope.getHelpersHashCode();
                    constraintLayoutScope.mo15579m();
                    ConstraintLayoutScope constraintLayoutScope2 = constraintLayoutScope;
                    interfaceC3048a2.mo12271u(551764440);
                    ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope2.m15582q();
                    final C3662g c3662gM15583a = c3648aM15582q.m15583a();
                    final C3662g c3662gM15584b = c3648aM15582q.m15584b();
                    C3662g c3662gM15585c = c3648aM15582q.m15585c();
                    constraintLayoutScope2.m15680j(new C3662g[]{c3662gM15583a, c3662gM15584b, c3662gM15585c}, C3658e.INSTANCE.m15632b());
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    interfaceC3048a2.mo12271u(-1921858312);
                    Object objMo12199O4 = interfaceC3048a2.mo12199O();
                    InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
                    if (objMo12199O4 == companion3.m12453a()) {
                        objMo12199O4 = new Function1<C3660f, Unit>() { // from class: com.expedia.productsearchresults.presentation.components.ProductEmptySearchResultsKt$EmptyResultsScreen$1$1$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                                invoke2(c3660f);
                                return Unit.f159932a;
                            }

                            /* renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(C3660f constrainAs) {
                                Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
                                InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
                                InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
                                InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
                            }
                        };
                        interfaceC3048a2.mo12187I(objMo12199O4);
                    }
                    interfaceC3048a2.mo12262r();
                    C18470y.m46501b(C71326e.m223049c(C18515R.drawable.icon__search, interfaceC3048a2, 0), EnumC59867a.f237979j, C1998d1.m7348k(constraintLayoutScope2.m15580o(companion2, c3662gM15583a, (Function1) objMo12199O4), C18518c.f60317a.m48239Q4(interfaceC3048a2, C18518c.f60318b)), null, null, interfaceC3048a2, 48, 24);
                    interfaceC3048a2.mo12271u(-1921845815);
                    boolean zMo12268t = interfaceC3048a2.mo12268t(c3662gM15583a);
                    Object objMo12199O5 = interfaceC3048a2.mo12199O();
                    if (zMo12268t || objMo12199O5 == companion3.m12453a()) {
                        objMo12199O5 = new Function1<C3660f, Unit>() { // from class: com.expedia.productsearchresults.presentation.components.ProductEmptySearchResultsKt$EmptyResultsScreen$1$2$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                                invoke2(c3660f);
                                return Unit.f159932a;
                            }

                            /* renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(C3660f constrainAs) {
                                Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
                                InterfaceC3661f0.a.m15662a(constrainAs.getTop(), c3662gM15583a.getBottom(), 0.0f, 0.0f, 6, null);
                                InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
                                InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
                            }
                        };
                        interfaceC3048a2.mo12187I(objMo12199O5);
                    }
                    interfaceC3048a2.mo12262r();
                    C18465v0.m46468a(C71330i.m223057b(C10001R.string.error_no_result_message, interfaceC3048a2, 0), new AbstractC52073a.c(null, null, C33519j.INSTANCE.m99525a(), null, 11, null), constraintLayoutScope2.m15580o(companion2, c3662gM15584b, (Function1) objMo12199O5), 0, 0, null, interfaceC3048a2, AbstractC52073a.c.f208127f << 3, 56);
                    interfaceC3048a2.mo12271u(-1921832660);
                    boolean zMo12268t2 = interfaceC3048a2.mo12268t(c3662gM15584b);
                    Object objMo12199O6 = interfaceC3048a2.mo12199O();
                    if (zMo12268t2 || objMo12199O6 == companion3.m12453a()) {
                        objMo12199O6 = new Function1<C3660f, Unit>() { // from class: com.expedia.productsearchresults.presentation.components.ProductEmptySearchResultsKt$EmptyResultsScreen$1$3$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                                invoke2(c3660f);
                                return Unit.f159932a;
                            }

                            /* renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(C3660f constrainAs) {
                                Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
                                InterfaceC3661f0.a.m15662a(constrainAs.getTop(), c3662gM15584b.getBottom(), 0.0f, 0.0f, 6, null);
                                InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
                                InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
                            }
                        };
                        interfaceC3048a2.mo12187I(objMo12199O6);
                    }
                    interfaceC3048a2.mo12262r();
                    EGDSButtonKt.m45617f(new EGDSButtonAttributes(new AbstractC82441k.Primary(EnumC82438h.f340252f), null, C71330i.m223057b(C10001R.string.edit_search, interfaceC3048a2, 0), false, false, false, null, 122, null), onEditSearchButtonClicked, constraintLayoutScope2.m15580o(companion2, c3662gM15585c, (Function1) objMo12199O6), null, interfaceC3048a2, 0, 8);
                    interfaceC3048a2.mo12262r();
                    if (constraintLayoutScope.getHelpersHashCode() != helpersHashCode) {
                        function0M122968b.invoke();
                    }
                }
            }), interfaceC3321k0M122967a, interfaceC3048aMo12172C, 48, 0);
            interfaceC3048aMo12172C.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.productsearchresults.presentation.components.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ProductEmptySearchResultsKt.EmptyResultsScreen$lambda$4(onEditSearchButtonClicked, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmptyResultsScreen$lambda$4(Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        EmptyResultsScreen(function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
