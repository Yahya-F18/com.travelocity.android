package kg2;

import androidx.compose.foundation.layout.C1997d0;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2022k0;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.material.C2711a4;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3518q1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ld3.C43635d;
import ld3.EnumC43634c;
import md0.oq0;
import p658v0.C76975c;
import qr1.C62959d;
import qr1.C62963h;
import sy.LodgingCategorizedUnit;
import sy.PropertyUnitDetailsDialog;

/* compiled from: BaseFeatures.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a)\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a)\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0002H\u0001¢\u0006\u0004\b\t\u0010\u0007\u001aM\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2,\u0010\u0012\u001a(\u0012\u0004\u0012\u00020\r\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00050\f¢\u0006\u0002\b\u0011H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a3\u0010\u001b\u001a\u00020\u0005*\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001b\u0010\u001e\u001a\u00020\u0005*\u00020\r2\u0006\u0010\u001d\u001a\u00020\nH\u0003¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "Lsy/i4$a;", "features", "", "m", "(Landroidx/compose/ui/Modifier;Ljava/util/List;Landroidx/compose/runtime/a;II)V", "Lsy/rr$k;", "i", "", "featureSize", "Lkotlin/Function2;", "Landroidx/compose/foundation/layout/k0;", "Lkotlin/ParameterName;", "name", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Lkotlin/ExtensionFunctionType;", "featureContent", "l", "(Landroidx/compose/ui/Modifier;ILkotlin/jvm/functions/Function4;Landroidx/compose/runtime/a;I)V", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lqr1/d;", IconElement.JSON_PROPERTY_ICON, "Lmd0/oq0;", "style", "q", "(Landroidx/compose/foundation/layout/k0;Ljava/lang/String;Lqr1/d;Lmd0/oq0;Landroidx/compose/runtime/a;II)V", "maxItemsInRow", "t", "(Landroidx/compose/foundation/layout/k0;ILandroidx/compose/runtime/a;I)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kg2.i */
/* loaded from: classes19.dex */
public final class C40466i {

    /* compiled from: BaseFeatures.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kg2.i$a */
    public static final class a implements Function4<InterfaceC2022k0, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<PropertyUnitDetailsDialog.ListItem> f157396d;

        public a(List<PropertyUnitDetailsDialog.ListItem> list) {
            this.f157396d = list;
        }

        /* renamed from: a */
        public final void m121493a(InterfaceC2022k0 BaseFeatures, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            int i16;
            Intrinsics.checkNotNullParameter(BaseFeatures, "$this$BaseFeatures");
            if ((i15 & 6) == 0) {
                i16 = (interfaceC3048a.mo12268t(BaseFeatures) ? 4 : 2) | i15;
            } else {
                i16 = i15;
            }
            if ((i15 & 48) == 0) {
                i16 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i16 & 147) == 146 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-32918763, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.features.BaseDialogFeatures.<anonymous> (BaseFeatures.kt:64)");
            }
            PropertyUnitDetailsDialog.ListItem listItem = this.f157396d.get(i14);
            C40466i.m121486q(BaseFeatures, listItem.getText(), C62963h.m195969j(listItem.getIcon().getIcon(), null, null, 3, null), listItem.getStyle(), interfaceC3048a, (i16 & 14) | (C62959d.f251130g << 6), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2022k0 interfaceC2022k0, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m121493a(interfaceC2022k0, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: BaseFeatures.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kg2.i$b */
    public static final class b implements Function4<InterfaceC2022k0, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<LodgingCategorizedUnit.BaseFeature> f157397d;

        public b(List<LodgingCategorizedUnit.BaseFeature> list) {
            this.f157397d = list;
        }

        /* renamed from: a */
        public final void m121494a(InterfaceC2022k0 BaseFeatures, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            int i16;
            LodgingCategorizedUnit.Graphic graphic;
            LodgingCategorizedUnit.OnIcon onIcon;
            Icon icon;
            Intrinsics.checkNotNullParameter(BaseFeatures, "$this$BaseFeatures");
            if ((i15 & 6) == 0) {
                i16 = (interfaceC3048a.mo12268t(BaseFeatures) ? 4 : 2) | i15;
            } else {
                i16 = i15;
            }
            if ((i15 & 48) == 0) {
                i16 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i16 & 147) == 146 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-427885459, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.features.BaseFeatures.<anonymous> (BaseFeatures.kt:44)");
            }
            LodgingCategorizedUnit.BaseFeature baseFeature = this.f157397d.get(i14);
            LodgingCategorizedUnit.Primary primary = baseFeature.getPrimary();
            C62959d c62959dM195969j = null;
            String text = primary != null ? primary.getText() : null;
            LodgingCategorizedUnit.Primary primary2 = baseFeature.getPrimary();
            if (primary2 != null && (graphic = primary2.getGraphic()) != null && (onIcon = graphic.getOnIcon()) != null && (icon = onIcon.getIcon()) != null) {
                c62959dM195969j = C62963h.m195969j(icon, null, null, 3, null);
            }
            C40466i.m121486q(BaseFeatures, text, c62959dM195969j, null, interfaceC3048a, (i16 & 14) | (C62959d.f251130g << 6), 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2022k0 interfaceC2022k0, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m121494a(interfaceC2022k0, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: BaseFeatures.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kg2.i$c */
    public static final class c implements Function3<InterfaceC2022k0, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f157398d;

        /* renamed from: e */
        public final /* synthetic */ int f157399e;

        /* renamed from: f */
        public final /* synthetic */ Function4<InterfaceC2022k0, Integer, InterfaceC3048a, Integer, Unit> f157400f;

        /* renamed from: g */
        public final /* synthetic */ boolean f157401g;

        /* JADX WARN: Multi-variable type inference failed */
        public c(int i14, int i15, Function4<? super InterfaceC2022k0, ? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> function4, boolean z14) {
            this.f157398d = i14;
            this.f157399e = i15;
            this.f157400f = function4;
            this.f157401g = z14;
        }

        /* renamed from: a */
        public final void m121495a(InterfaceC2022k0 FlowRow, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(FlowRow) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(145592288, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.features.BaseFeatures.<anonymous> (BaseFeatures.kt:104)");
            }
            int i15 = i14 & 14;
            C40466i.m121489t(FlowRow, this.f157398d, interfaceC3048a, i15);
            interfaceC3048a.mo12271u(1892238165);
            for (int i16 = 0; i16 < this.f157399e; i16++) {
                this.f157400f.invoke(FlowRow, Integer.valueOf(i16), interfaceC3048a, Integer.valueOf(i15));
            }
            interfaceC3048a.mo12262r();
            if (this.f157401g) {
                C2049t1.m7612a(C3519q2.m15206a(InterfaceC2035o1.m7538e(FlowRow, Modifier.INSTANCE, 1.0f, false, 2, null), "base feature spacer"), interfaceC3048a, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2022k0 interfaceC2022k0, InterfaceC3048a interfaceC3048a, Integer num) {
            m121495a(interfaceC2022k0, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: BaseFeatures.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kg2.i$d */
    public /* synthetic */ class d {

        /* renamed from: a */
        public static final /* synthetic */ int[] f157402a;

        static {
            int[] iArr = new int[EnumC43634c.values().length];
            try {
                iArr[EnumC43634c.f174741g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC43634c.f174742h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC43634c.f174738d.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f157402a = iArr;
        }
    }

    /* renamed from: i */
    public static final void m121478i(final Modifier modifier, final List<PropertyUnitDetailsDialog.ListItem> list, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-432435133);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(list) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-432435133, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.features.BaseDialogFeatures (BaseFeatures.kt:61)");
            }
            List<PropertyUnitDetailsDialog.ListItem> list2 = list;
            if (list2 == null || list2.isEmpty()) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kg2.c
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C40466i.m121479j(modifier, list, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            m121481l(modifier, list.size(), C76975c.m241308e(-32918763, true, new a(list), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (i16 & 14) | 384);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: kg2.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40466i.m121480k(modifier, list, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m121479j(Modifier modifier, List list, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m121478i(modifier, list, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m121480k(Modifier modifier, List list, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m121478i(modifier, list, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m121481l(final Modifier modifier, final int i14, final Function4<? super InterfaceC2022k0, ? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> function4, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1862313339);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function4) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1862313339, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.features.BaseFeatures (BaseFeatures.kt:86)");
            }
            interfaceC3048aMo12172C.mo12271u(-568047628);
            boolean z14 = (i16 & 112) == 32;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = Boolean.valueOf(i14 % 2 != 0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            boolean zBooleanValue = ((Boolean) objMo12199O).booleanValue();
            interfaceC3048aMo12172C.mo12262r();
            int i17 = d.f157402a[C43635d.m137068a(interfaceC3048aMo12172C, 0).ordinal()];
            int i18 = (i17 == 1 || i17 == 2) ? 3 : i17 != 3 ? 2 : 1;
            Modifier modifierM15206a = C3519q2.m15206a(modifier, "Base feature flow row");
            C2008g c2008g = C2008g.f10113a;
            C1997d0.m7318a(modifierM15206a, c2008g.m7426g(), c2008g.m7434o(C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), i18, 0, null, C76975c.m241308e(145592288, true, new c(i18, i14, function4, zBooleanValue), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1572912, 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kg2.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40466i.m121485p(modifier, i14, function4, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final void m121482m(final Modifier modifier, final List<LodgingCategorizedUnit.BaseFeature> list, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(846189595);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(list) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(846189595, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.features.BaseFeatures (BaseFeatures.kt:41)");
            }
            List<LodgingCategorizedUnit.BaseFeature> list2 = list;
            if (list2 == null || list2.isEmpty()) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kg2.a
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C40466i.m121483n(modifier, list, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            m121481l(modifier, list.size(), C76975c.m241308e(-427885459, true, new b(list), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (i16 & 14) | 384);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: kg2.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40466i.m121484o(modifier, list, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m121483n(Modifier modifier, List list, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m121482m(modifier, list, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m121484o(Modifier modifier, List list, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m121482m(modifier, list, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m121485p(Modifier modifier, int i14, Function4 function4, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m121481l(modifier, i14, function4, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x017e  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m121486q(final androidx.compose.foundation.layout.InterfaceC2022k0 r17, final java.lang.String r18, final qr1.C62959d r19, md0.oq0 r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 544
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kg2.C40466i.m121486q(androidx.compose.foundation.layout.k0, java.lang.String, qr1.d, md0.oq0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: r */
    public static final Unit m121487r(InterfaceC2022k0 interfaceC2022k0, String str, C62959d c62959d, oq0 oq0Var, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m121486q(interfaceC2022k0, str, c62959d, oq0Var, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m121488s(InterfaceC2022k0 interfaceC2022k0, String str, C62959d c62959d, oq0 oq0Var, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m121486q(interfaceC2022k0, str, c62959d, oq0Var, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final void m121489t(InterfaceC2022k0 interfaceC2022k0, final int i14, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        int i17;
        int i18;
        final InterfaceC2022k0 interfaceC2022k02 = interfaceC2022k0;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-13028786);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(interfaceC2022k02) ? 4 : 2) | i15;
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
                C3049b.m12472S(-13028786, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.features.InspectionModeDetails (BaseFeatures.kt:164)");
            }
            if (((Boolean) interfaceC3048aMo12172C.mo12231e(C3518q1.m15205a())).booleanValue()) {
                EnumC43634c enumC43634cM137068a = C43635d.m137068a(interfaceC3048aMo12172C, 0);
                Modifier.Companion companion = Modifier.INSTANCE;
                C2711a4.m10603b(enumC43634cM137068a.name() + " Max Items: " + i14, C3519q2.m15206a(InterfaceC2035o1.m7538e(interfaceC2022k02, companion, 1.0f, false, 2, null), "base feature inspection row"), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC3048aMo12172C, 0, 0, 131068);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12271u(1103651440);
                if (i14 > 1) {
                    i18 = 0;
                    i17 = 2;
                    C2049t1.m7612a(InterfaceC2035o1.m7538e(interfaceC2022k0, companion, 1.0f, false, 2, null), interfaceC3048aMo12172C, 0);
                } else {
                    i17 = 2;
                    i18 = 0;
                }
                interfaceC3048aMo12172C.mo12262r();
                if (i14 > i17) {
                    interfaceC2022k02 = interfaceC2022k0;
                    C2049t1.m7612a(InterfaceC2035o1.m7538e(interfaceC2022k02, companion, 1.0f, false, 2, null), interfaceC3048aMo12172C, i18);
                } else {
                    interfaceC2022k02 = interfaceC2022k0;
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kg2.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40466i.m121490u(interfaceC2022k02, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final Unit m121490u(InterfaceC2022k0 interfaceC2022k0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m121489t(interfaceC2022k0, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }
}
