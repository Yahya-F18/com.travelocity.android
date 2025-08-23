package com.expedia.productdetails.presentation.components;

import android.content.res.Resources;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.productdetails.data.UniversalDetailsInputState;
import com.expedia.productdetails.data.UniversalDetailsInputStateKt;
import com.expedia.productdetails.presentation.ProductDetailsAction;
import db3.C21585p;
import java.util.List;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ld3.C43635d;
import ld3.GridContext;
import ma.AbstractC46506w0;
import md0.PropertySearchCriteriaInput;
import md0.SelectedValueInput;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import sl2.C69277r;

/* compiled from: LocationComponent.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001f\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001aE\u0010\u000f\u001a\u00020\u000b2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000b0\tH\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001aQ\u0010\u0012\u001a\u00020\u000b2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001a%\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0016H\u0003¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m122960d2 = {"Lmd0/w23;", "searchCriteria", "", "requestedFrom", "addFlagToSearchCriteria", "(Lmd0/w23;Ljava/lang/String;)Lmd0/w23;", "Ln0/d3;", "Lcom/expedia/productdetails/data/UniversalDetailsInputState;", "detailsParamState", "Lkotlin/Function1;", "Lcom/expedia/productdetails/presentation/ProductDetailsAction;", "", "onAction", "", "showReviewsOverlay", "ReviewsOverlay", "(Ln0/d3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "selectedReviewId", "ProductUGCReviewsOverlay", "(Ln0/d3;Lmd0/w23;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Ll2/h;", "screenHeight", "Lkotlin/Function0;", "content", "SetCompositionLocals-kHDZbjc", "(FLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "SetCompositionLocals", "product-details_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class LocationComponentKt {
    /* JADX WARN: Removed duplicated region for block: B:36:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:93:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void ProductUGCReviewsOverlay(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<com.expedia.productdetails.data.UniversalDetailsInputState> r19, @org.jetbrains.annotations.NotNull final md0.PropertySearchCriteriaInput r20, java.lang.String r21, java.lang.String r22, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super com.expedia.productdetails.presentation.ProductDetailsAction, kotlin.Unit> r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.productdetails.presentation.components.LocationComponentKt.ProductUGCReviewsOverlay(n0.d3, md0.w23, java.lang.String, java.lang.String, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductUGCReviewsOverlay$lambda$7$lambda$6(Function1 function1, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(new ProductDetailsAction.NavigateToLink(it));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductUGCReviewsOverlay$lambda$8(InterfaceC53426d3 interfaceC53426d3, PropertySearchCriteriaInput propertySearchCriteriaInput, String str, String str2, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        ProductUGCReviewsOverlay(interfaceC53426d3, propertySearchCriteriaInput, str, str2, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    public static final void ReviewsOverlay(@NotNull final InterfaceC53426d3<UniversalDetailsInputState> detailsParamState, @NotNull final Function1<? super ProductDetailsAction, Unit> onAction, @NotNull final Function1<? super Boolean, Unit> showReviewsOverlay, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        Intrinsics.checkNotNullParameter(detailsParamState, "detailsParamState");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        Intrinsics.checkNotNullParameter(showReviewsOverlay, "showReviewsOverlay");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1750828816);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(detailsParamState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onAction) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(showReviewsOverlay) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1750828816, i15, -1, "com.expedia.productdetails.presentation.components.ReviewsOverlay (LocationComponent.kt:139)");
            }
            final PropertySearchCriteriaInput propertySearchCriteriaInputM146515a = UniversalDetailsInputStateKt.getPropertySearchCriteriaInput(detailsParamState.getValue()).m146515a();
            if (propertySearchCriteriaInputM146515a != null) {
                InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(1981646046, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.productdetails.presentation.components.LocationComponentKt.ReviewsOverlay.1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                        invoke(interfaceC3048a2, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(InterfaceC3048a interfaceC3048a2, int i16) {
                        if ((i16 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                            interfaceC3048a2.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(1981646046, i16, -1, "com.expedia.productdetails.presentation.components.ReviewsOverlay.<anonymous> (LocationComponent.kt:144)");
                        }
                        LocationComponentKt.ProductUGCReviewsOverlay(detailsParamState, propertySearchCriteriaInputM146515a, null, "LocationSection", onAction, interfaceC3048a2, 3072, 4);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }, interfaceC3048aMo12172C, 54);
                interfaceC3048aMo12172C.mo12271u(-1289180534);
                boolean z14 = (i15 & 896) == 256;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: com.expedia.productdetails.presentation.components.d0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LocationComponentKt.ReviewsOverlay$lambda$3$lambda$2(showReviewsOverlay);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C69277r.m216373d(null, null, interfaceC76973aM241308e, null, (Function0) objMo12199O, interfaceC3048aMo12172C, 384, 11);
            } else {
                showReviewsOverlay.invoke(Boolean.FALSE);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.productdetails.presentation.components.e0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LocationComponentKt.ReviewsOverlay$lambda$4(detailsParamState, onAction, showReviewsOverlay, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReviewsOverlay$lambda$3$lambda$2(Function1 function1) {
        function1.invoke(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ReviewsOverlay$lambda$4(InterfaceC53426d3 interfaceC53426d3, Function1 function1, Function1 function12, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        ReviewsOverlay(interfaceC53426d3, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: SetCompositionLocals-kHDZbjc, reason: not valid java name */
    public static final void m280053SetCompositionLocalskHDZbjc(float f14, final Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final float f15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2146310657);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12277w(f14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            f15 = f14;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2146310657, i15, -1, "com.expedia.productdetails.presentation.components.SetCompositionLocals (LocationComponent.kt:188)");
            }
            f15 = f14;
            C53482q.m167586b(new C53504v1[]{C21585p.m63428i().m167645d(new GridContext(3, 0, 0.0f, f15, 6, null)), C21585p.m63427h().m167645d(C43635d.m137068a(interfaceC3048aMo12172C, 0))}, C76975c.m241308e(431602367, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.productdetails.presentation.components.LocationComponentKt$SetCompositionLocals$1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a2, int i16) {
                    if ((i16 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(431602367, i16, -1, "com.expedia.productdetails.presentation.components.SetCompositionLocals.<anonymous> (LocationComponent.kt:196)");
                    }
                    function2.invoke(interfaceC3048a2, 0);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, C53504v1.f214261i | 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.productdetails.presentation.components.h0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LocationComponentKt.SetCompositionLocals_kHDZbjc$lambda$9(f15, function2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SetCompositionLocals_kHDZbjc$lambda$9(float f14, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m280053SetCompositionLocalskHDZbjc(f14, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NotNull
    public static final PropertySearchCriteriaInput addFlagToSearchCriteria(@NotNull PropertySearchCriteriaInput searchCriteria, @NotNull String requestedFrom) {
        AbstractC46506w0<List<SelectedValueInput>> abstractC46506w0M150482g;
        List<SelectedValueInput> listM146515a;
        Intrinsics.checkNotNullParameter(searchCriteria, "searchCriteria");
        Intrinsics.checkNotNullParameter(requestedFrom, "requestedFrom");
        List listM123533t = C41063f.m123533t(new SelectedValueInput("requestFrom", requestedFrom));
        ShoppingSearchCriteriaInput shoppingSearchCriteriaInputM146515a = searchCriteria.m161537d().m146515a();
        if (shoppingSearchCriteriaInputM146515a != null && (abstractC46506w0M150482g = shoppingSearchCriteriaInputM146515a.m150482g()) != null && (listM146515a = abstractC46506w0M150482g.m146515a()) != null) {
            listM123533t.addAll(listM146515a);
        }
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        return PropertySearchCriteriaInput.m161534b(searchCriteria, null, companion.m146519c(shoppingSearchCriteriaInputM146515a != null ? ShoppingSearchCriteriaInput.m150476b(shoppingSearchCriteriaInputM146515a, null, null, null, null, companion.m146519c(listM123533t), 15, null) : null), 1, null);
    }
}
