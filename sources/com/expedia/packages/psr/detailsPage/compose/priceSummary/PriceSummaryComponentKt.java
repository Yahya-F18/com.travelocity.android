package com.expedia.packages.psr.detailsPage.compose.priceSummary;

import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.packages.psr.detailsPage.compose.priceSummary.data.PriceSummaryInputData;
import com.expedia.packages.psr.detailsPage.p131vm.PackageDetailsPageEvent;
import com.expediagroup.egds.tokens.C18518c;
import java.util.List;
import kotlin.C20520z;
import kotlin.C53512x1;
import kotlin.FullScreenDialogData;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ShoppedProductInput;
import nd3.EnumC54975x;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p699wb.PackagePriceSummaryQuery;
import p755xw.MishopUIFullscreenDialog2;
import rz2.C66903q;
import s72.C68042r;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vk2.C77998v0;

/* compiled from: PriceSummaryComponent.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a7\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001a;\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u0012¢\u0006\u0004\b\u0014\u0010\u0015\"\u001c\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lcom/expedia/packages/psr/detailsPage/compose/priceSummary/data/PriceSummaryInputData;", "data", "Lkotlin/Function1;", "Lcom/expedia/packages/psr/detailsPage/vm/PackageDetailsPageEvent;", "", "action", "PriceSummaryComponent", "(Landroidx/compose/ui/Modifier;Lcom/expedia/packages/psr/detailsPage/compose/priceSummary/data/PriceSummaryInputData;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Ltz2/v;", "tracking", "Lcq1/z;", "dialogHelper", "Lxw/z0;", "dialogData", "", "isDarkMode", "Lkotlin/Function0;", "onDismiss", "openPriceDetailsDialog", "(Ltz2/v;Lcq1/z;Lxw/z0;ZLkotlin/jvm/functions/Function0;)V", "priceDetailsDialogLauncher", "Lkotlin/jvm/functions/Function2;", "packages_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class PriceSummaryComponentKt {

    @NotNull
    private static Function2<? super InterfaceC3048a, ? super Integer, Unit> priceDetailsDialogLauncher = ComposableSingletons$PriceSummaryComponentKt.INSTANCE.m280031getLambda1$packages_release();

    public static final void PriceSummaryComponent(Modifier modifier, final PriceSummaryInputData priceSummaryInputData, @NotNull final Function1<? super PackageDetailsPageEvent, Unit> action, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        InterfaceC3048a interfaceC3048a2;
        Modifier modifier3;
        final Modifier modifier4;
        Intrinsics.checkNotNullParameter(action, "action");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2113052704);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(priceSummaryInputData) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(action) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            modifier4 = modifier2;
        } else {
            Modifier modifier5 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2113052704, i16, -1, "com.expedia.packages.psr.detailsPage.compose.priceSummary.PriceSummaryComponent (PriceSummaryComponent.kt:25)");
            }
            if (priceSummaryInputData == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    final Modifier modifier6 = modifier5;
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.packages.psr.detailsPage.compose.priceSummary.d
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return PriceSummaryComponentKt.PriceSummaryComponent$lambda$0(modifier6, priceSummaryInputData, action, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Modifier modifier7 = modifier5;
            final boolean zM10476a = C2654u.m10476a(interfaceC3048aMo12172C, 0);
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            interfaceC3048aMo12172C.mo12271u(1243002995);
            final C20520z c20520z = new C20520z();
            c20520z.m59846d(interfaceC3048aMo12172C, C20520z.f70476c);
            interfaceC3048aMo12172C.mo12262r();
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            priceDetailsDialogLauncher = C76975c.m241308e(-1097464479, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.psr.detailsPage.compose.priceSummary.PriceSummaryComponentKt.PriceSummaryComponent.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a3, Integer num) {
                    invoke(interfaceC3048a3, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a3, int i18) {
                    if ((i18 & 3) == 2 && interfaceC3048a3.mo12229d()) {
                        interfaceC3048a3.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-1097464479, i18, -1, "com.expedia.packages.psr.detailsPage.compose.priceSummary.PriceSummaryComponent.<anonymous> (PriceSummaryComponent.kt:39)");
                    }
                    PriceDetailsDialogKt.PriceDetailsDialog(objectRef.f160328d, interfaceC3048a3, 0);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54);
            List<ShoppedProductInput> shoppedProductInputs = priceSummaryInputData.getShoppedProductInputs();
            String multiItemPriceToken = priceSummaryInputData.getMultiItemPriceToken();
            if (shoppedProductInputs == null || multiItemPriceToken == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                modifier3 = modifier7;
            } else {
                AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(priceSummaryInputData.getPriceDetailsOptionsInput());
                AbstractC46506w0 abstractC46506w0M146519c2 = companion.m146519c(priceSummaryInputData.getMultiItemSessionId());
                Modifier.Companion companion2 = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i18 = C18518c.f60318b;
                Modifier modifierThen = C1998d1.m7352o(companion2, 0.0f, c18518c.m48143E4(interfaceC3048aMo12172C, i18), 0.0f, c18518c.m48143E4(interfaceC3048aMo12172C, i18), 5, null).then(modifier7);
                Function1 function1 = new Function1() { // from class: com.expedia.packages.psr.detailsPage.compose.priceSummary.e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PriceSummaryComponentKt.PriceSummaryComponent$lambda$6$lambda$3(objectRef, tracking, c20520z, zM10476a, (MishopUIFullscreenDialog2) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12271u(1769973906);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking) | ((i16 & 896) == 256);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: com.expedia.packages.psr.detailsPage.compose.priceSummary.f
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return PriceSummaryComponentKt.PriceSummaryComponent$lambda$6$lambda$5$lambda$4(tracking, action, (PackagePriceSummaryQuery.CheckoutButtonPrimer) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048a2 = interfaceC3048aMo12172C;
                modifier3 = modifier7;
                C77998v0.m245149b(null, shoppedProductInputs, multiItemPriceToken, abstractC46506w0M146519c2, abstractC46506w0M146519c, null, null, null, false, null, null, null, modifierThen, true, function1, (Function1) objMo12199O, interfaceC3048a2, 0, 3072, 4065);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier4 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: com.expedia.packages.psr.detailsPage.compose.priceSummary.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PriceSummaryComponentKt.PriceSummaryComponent$lambda$7(modifier4, priceSummaryInputData, action, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PriceSummaryComponent$lambda$0(Modifier modifier, PriceSummaryInputData priceSummaryInputData, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        PriceSummaryComponent(modifier, priceSummaryInputData, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit PriceSummaryComponent$lambda$6$lambda$3(Ref.ObjectRef objectRef, InterfaceC74590v interfaceC74590v, final C20520z c20520z, boolean z14, MishopUIFullscreenDialog2 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        objectRef.f160328d = it;
        openPriceDetailsDialog(interfaceC74590v, c20520z, it, z14, new Function0() { // from class: com.expedia.packages.psr.detailsPage.compose.priceSummary.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PriceSummaryComponentKt.PriceSummaryComponent$lambda$6$lambda$3$lambda$2(c20520z);
            }
        });
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PriceSummaryComponent$lambda$6$lambda$3$lambda$2(C20520z c20520z) {
        c20520z.m59847g();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PriceSummaryComponent$lambda$6$lambda$5$lambda$4(InterfaceC74590v interfaceC74590v, Function1 function1, PackagePriceSummaryQuery.CheckoutButtonPrimer it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C68042r.m213549l(interfaceC74590v, it.getClickAnalytics().getClientSideAnalytics());
        function1.invoke(new PackageDetailsPageEvent.CheckoutButtonAction(it));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PriceSummaryComponent$lambda$7(Modifier modifier, PriceSummaryInputData priceSummaryInputData, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        PriceSummaryComponent(modifier, priceSummaryInputData, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    public static final void openPriceDetailsDialog(@NotNull final InterfaceC74590v tracking, @NotNull C20520z dialogHelper, @NotNull final MishopUIFullscreenDialog2 dialogData, boolean z14, @NotNull final Function0<Unit> onDismiss) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(dialogHelper, "dialogHelper");
        Intrinsics.checkNotNullParameter(dialogData, "dialogData");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        dialogHelper.m59848h(new FullScreenDialogData(null, null, null, z14 ? EnumC54975x.f217496e : EnumC54975x.f217498g, null, new Function0() { // from class: com.expedia.packages.psr.detailsPage.compose.priceSummary.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PriceSummaryComponentKt.openPriceDetailsDialog$lambda$8(tracking, dialogData, onDismiss);
            }
        }, priceDetailsDialogLauncher, 0, null, 407, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit openPriceDetailsDialog$lambda$8(InterfaceC74590v interfaceC74590v, MishopUIFullscreenDialog2 mishopUIFullscreenDialog2, Function0 function0) {
        C68042r.m213549l(interfaceC74590v, mishopUIFullscreenDialog2.getCloseAnalytics().getClientSideAnalytics());
        function0.invoke();
        return Unit.f159932a;
    }
}
