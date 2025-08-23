package di2;

import af2.DetailsDialogAction;
import af2.MoreDetailsTrigger;
import af2.PropertyDialogAction;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p659v1.C77024i;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import zh2.AbstractC87370i;

/* compiled from: LodgingProductSummaryDetailsActionSection.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a:\u0010\t\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u0002H\u0001¢\u0006\u0004\b\t\u0010\n\u001a/\u0010\u0011\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u000fH\u0003¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Laf2/z;", "detailsActionSection", "Lkotlin/Function1;", "Lzh2/i;", "Lkotlin/ParameterName;", "name", "interaction", "", "lodgingProductCardInteractions", "g", "(Laf2/z;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Laf2/x;", "it", "", "testingTag", "Lkotlin/Function0;", "onClick", "k", "(Laf2/x;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: di2.l */
/* loaded from: classes19.dex */
public final class C21988l {
    /* renamed from: g */
    public static final void m64514g(@NotNull final PropertyDialogAction detailsActionSection, @NotNull final Function1<? super AbstractC87370i, Unit> lodgingProductCardInteractions, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final DetailsDialogAction unitDetailsDialogAction;
        Intrinsics.checkNotNullParameter(detailsActionSection, "detailsActionSection");
        Intrinsics.checkNotNullParameter(lodgingProductCardInteractions, "lodgingProductCardInteractions");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(605229700);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(detailsActionSection) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(lodgingProductCardInteractions) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(605229700, i15, -1, "com.eg.shareduicomponents.lodgingProductCard.summary.DetailsActionSection (LodgingProductSummaryDetailsActionSection.kt:29)");
            }
            DetailsDialogAction propertyDetailsDialogAction = detailsActionSection.getPropertyDetailsDialogAction();
            Unit unit = null;
            MoreDetailsTrigger moreDetailsTrigger = propertyDetailsDialogAction != null ? propertyDetailsDialogAction.getMoreDetailsTrigger() : null;
            interfaceC3048aMo12172C.mo12271u(-1201167119);
            if (moreDetailsTrigger != null) {
                interfaceC3048aMo12172C.mo12271u(-1677830147);
                boolean z14 = (i15 & 112) == 32;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: di2.i
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C21988l.m64515h(lodgingProductCardInteractions);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                m64518k(moreDetailsTrigger, "LodgingProductCardSummaryStayDetailsAction", (Function0) objMo12199O, interfaceC3048aMo12172C, 48, 0);
                unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            if (unit == null && (unitDetailsDialogAction = detailsActionSection.getUnitDetailsDialogAction()) != null) {
                MoreDetailsTrigger moreDetailsTrigger2 = unitDetailsDialogAction.getMoreDetailsTrigger();
                interfaceC3048aMo12172C.mo12271u(-1201153645);
                if (moreDetailsTrigger2 != null) {
                    interfaceC3048aMo12172C.mo12271u(-902878710);
                    boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(unitDetailsDialogAction) | ((i15 & 112) == 32);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function0() { // from class: di2.j
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C21988l.m64516i(lodgingProductCardInteractions, unitDetailsDialogAction);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    m64518k(moreDetailsTrigger2, "LodgingProductCardSummaryRoomDetailsAction", (Function0) objMo12199O2, interfaceC3048aMo12172C, 48, 0);
                    Unit unit2 = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: di2.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C21988l.m64517j(detailsActionSection, lodgingProductCardInteractions, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m64515h(Function1 function1) {
        function1.invoke(AbstractC87370i.d.f361722a);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m64516i(Function1 function1, DetailsDialogAction detailsDialogAction) {
        function1.invoke(new AbstractC87370i.e(detailsDialogAction));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m64517j(PropertyDialogAction propertyDialogAction, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m64514g(propertyDialogAction, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:91:? A[RETURN, SYNTHETIC] */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m64518k(final af2.MoreDetailsTrigger r20, final java.lang.String r21, kotlin.jvm.functions.Function0<kotlin.Unit> r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 453
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: di2.C21988l.m64518k(af2.x, java.lang.String, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: l */
    public static final Unit m64519l(MoreDetailsTrigger moreDetailsTrigger, String str, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, moreDetailsTrigger.getAccesibilityLabel());
        C77035t.m241640h0(clearAndSetSemantics, true);
        C77035t.m241654o0(clearAndSetSemantics, C77024i.INSTANCE.m241445a());
        C77035t.m241666u0(clearAndSetSemantics, str);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m64520m(MoreDetailsTrigger moreDetailsTrigger, String str, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m64518k(moreDetailsTrigger, str, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m64521n() {
        return Unit.f159932a;
    }
}
