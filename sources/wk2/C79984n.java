package wk2;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.common.C9064R;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.List;
import kotlin.C53512x1;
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
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import p659v1.C77036u;
import p659v1.InterfaceC77038w;
import rz2.C66903q;
import s72.C68042r;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import wk2.C79984n;
import xk2.Footer;
import xk2.FooterLineItem;
import xk2.Icon;
import xk2.InformationPopover;
import xk2.PriceDetailsData;
import xk2.PriceDetailsLineItem;
import xk2.SubText;

/* compiled from: PackagePriceDetails.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aQ\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001ae\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\t\u0018\u00010\rH\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0019\u0010\u0014\u001a\u00020\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a5\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0003\u001a\u00020\u00022\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\t\u0018\u00010\rH\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a7\u0010\u001c\u001a\u00020\t2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u001a2\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\t\u0018\u00010\rH\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0017\u0010 \u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u001eH\u0007¢\u0006\u0004\b \u0010!¨\u0006%²\u0006\u000e\u0010\"\u001a\u00020\u000e8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010#\u001a\u00020\u00028\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010$\u001a\u00020\u00028\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lxk2/g;", "section", "", "isLoyaltyActive", "hideHeader", "Ll2/h;", "contentStartPadding", "contentEndPadding", "Lkotlin/Function0;", "", "showReserveButton", Defaults.ABLY_VERSION_PARAM, "(Lxk2/g;ZZFFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Lkotlin/Function1;", "Lxk2/f;", "onClick", "l", "(Lxk2/g;ZZFFLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "", "header", "q", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Lxk2/i;", "lineItem", "s", "(Lxk2/i;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", "totalItems", "F", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lxk2/c;", "footer", "o", "(Lxk2/c;Landroidx/compose/runtime/a;I)V", "currentBottomSheet", "shouldHaveDialog", "showDialog", "packages_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: wk2.n */
/* loaded from: classes2.dex */
public final class C79984n {

    /* compiled from: PackagePriceDetails.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: wk2.n$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<InformationPopover> f330070d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f330071e;

        public a(InterfaceC53449i1<InformationPopover> interfaceC53449i1, InterfaceC53449i1<Boolean> interfaceC53449i12) {
            this.f330070d = interfaceC53449i1;
            this.f330071e = interfaceC53449i12;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m252318h(InterfaceC53449i1 interfaceC53449i1) {
            C79984n.m252285E(interfaceC53449i1, false);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m252319g(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-533688602, i14, -1, "com.eg.shareduicomponents.packages.udp.priceSummary.pricedetails.PackagePriceDetails.<anonymous> (PackagePriceDetails.kt:75)");
            }
            InformationPopover informationPopoverM252313w = C79984n.m252313w(this.f330070d);
            String strM223057b = C71330i.m223057b(C9064R.string.close_dialog, interfaceC3048a, 0);
            interfaceC3048a.mo12271u(848648386);
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f330071e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: wk2.m
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C79984n.a.m252318h(interfaceC53449i1);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C79993w.m252328i(informationPopoverM252313w, strM223057b, (Function0) objMo12199O, interfaceC3048a, 384, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m252319g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final void m252281A(InterfaceC53449i1<InformationPopover> interfaceC53449i1, InformationPopover informationPopover) {
        interfaceC53449i1.setValue(informationPopover);
    }

    /* renamed from: B */
    public static final boolean m252282B(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: C */
    public static final void m252283C(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: D */
    public static final boolean m252284D(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: E */
    public static final void m252285E(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:74:? A[RETURN, SYNTHETIC] */
    /* renamed from: F */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m252286F(final java.util.List<xk2.PriceDetailsLineItem> r23, kotlin.jvm.functions.Function1<? super xk2.InformationPopover, kotlin.Unit> r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wk2.C79984n.m252286F(java.util.List, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: G */
    public static final Unit m252287G(PriceDetailsLineItem priceDetailsLineItem, Function1 function1, InterfaceC74590v interfaceC74590v) {
        InformationPopover informationPopover;
        if (priceDetailsLineItem.getDisclaimerIcon() != null && (informationPopover = priceDetailsLineItem.getInformationPopover()) != null) {
            if (function1 != null) {
                function1.invoke(informationPopover);
            }
            C68042r.m213549l(interfaceC74590v, priceDetailsLineItem.getDisclaimerIconAnalytics());
        }
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m252288H(List list, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m252286F(list, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:155:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0113  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m252302l(final xk2.PriceDetailsData r22, boolean r23, boolean r24, final float r25, final float r26, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r27, kotlin.jvm.functions.Function1<? super xk2.InformationPopover, kotlin.Unit> r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) {
        /*
            Method dump skipped, instructions count: 751
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wk2.C79984n.m252302l(xk2.g, boolean, boolean, float, float, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: m */
    public static final Unit m252303m(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77036u.m241678a(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m252304n(PriceDetailsData priceDetailsData, boolean z14, boolean z15, float f14, float f15, Function2 function2, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m252302l(priceDetailsData, z14, z15, f14, f15, function2, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m252305o(@NotNull final Footer footer, InterfaceC3048a interfaceC3048a, final int i14) {
        Intrinsics.checkNotNullParameter(footer, "footer");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1704362784);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(footer) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1704362784, i15, -1, "com.eg.shareduicomponents.packages.udp.priceSummary.pricedetails.FooterSection (PackagePriceDetails.kt:225)");
            }
            String title = footer.getTitle();
            interfaceC3048aMo12172C.mo12271u(576237053);
            if (title != null) {
                C79974d0.m252271g(title, null, null, interfaceC3048aMo12172C, 0, 6);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            List<FooterLineItem> listM262369a = footer.m262369a();
            if (listM262369a != null) {
                List<FooterLineItem> list = listM262369a;
                ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
                for (FooterLineItem footerLineItem : list) {
                    String title2 = footerLineItem.getTitle();
                    if (title2 == null) {
                        title2 = "";
                    }
                    C79974d0.m252271g(title2, footerLineItem.getIcon(), footerLineItem.getMark(), interfaceC3048aMo12172C, 0, 0);
                    arrayList.add(Unit.f159932a);
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wk2.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C79984n.m252306p(footer, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m252306p(Footer footer, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m252305o(footer, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m252307q(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1357687096);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1357687096, i15, -1, "com.eg.shareduicomponents.packages.udp.priceSummary.pricedetails.HeaderSection (PackagePriceDetails.kt:154)");
            }
            if (str != null) {
                C18465v0.m46468a(str, new AbstractC52073a.d(EnumC52076d.f208149f, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.d.f208128f << 3, 60);
                C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wk2.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C79984n.m252308r(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m252308r(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m252307q(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m252309s(final PriceDetailsLineItem priceDetailsLineItem, final boolean z14, final Function1<? super InformationPopover, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1397215573);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(priceDetailsLineItem) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1397215573, i15, -1, "com.eg.shareduicomponents.packages.udp.priceSummary.pricedetails.LineItem (PackagePriceDetails.kt:169)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            String title = priceDetailsLineItem.getTitle();
            if (title == null) {
                title = "";
            }
            String value = priceDetailsLineItem.getValue();
            String str = value != null ? value : "";
            List<SubText> listM262404h = priceDetailsLineItem.m262404h();
            String valueSubText = priceDetailsLineItem.getValueSubText();
            String str2 = title;
            Icon icon = priceDetailsLineItem.getIcon();
            Icon mark = priceDetailsLineItem.getMark();
            String str3 = str;
            Icon disclaimerIcon = priceDetailsLineItem.getDisclaimerIcon();
            EnumC52075c theme = priceDetailsLineItem.getTheme();
            EnumC52075c valueTheme = priceDetailsLineItem.getValueTheme();
            interfaceC3048aMo12172C.mo12271u(-1417634217);
            int i16 = i15;
            boolean zMo12203Q = ((i15 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(priceDetailsLineItem) | interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: wk2.j
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C79984n.m252310t(priceDetailsLineItem, function1, tracking);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C79974d0.m252273i(str2, str3, listM262404h, valueSubText, icon, mark, disclaimerIcon, z14, theme, valueTheme, (Function0) objMo12199O, interfaceC3048aMo12172C, (i16 << 18) & 29360128, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wk2.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C79984n.m252311u(priceDetailsLineItem, z14, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m252310t(PriceDetailsLineItem priceDetailsLineItem, Function1 function1, InterfaceC74590v interfaceC74590v) {
        InformationPopover informationPopover;
        if (priceDetailsLineItem.getDisclaimerIcon() != null && (informationPopover = priceDetailsLineItem.getInformationPopover()) != null) {
            if (function1 != null) {
                function1.invoke(informationPopover);
            }
            C68042r.m213549l(interfaceC74590v, priceDetailsLineItem.getDisclaimerIconAnalytics());
        }
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m252311u(PriceDetailsLineItem priceDetailsLineItem, boolean z14, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m252309s(priceDetailsLineItem, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:166:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0118  */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m252312v(@org.jetbrains.annotations.NotNull final xk2.PriceDetailsData r20, boolean r21, boolean r22, float r23, float r24, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 750
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wk2.C79984n.m252312v(xk2.g, boolean, boolean, float, float, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: w */
    public static final InformationPopover m252313w(InterfaceC53449i1<InformationPopover> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: x */
    public static final Unit m252314x(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InformationPopover it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m252281A(interfaceC53449i1, it);
        m252285E(interfaceC53449i12, !m252284D(interfaceC53449i12));
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m252315y(InterfaceC53449i1 interfaceC53449i1) {
        m252285E(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m252316z(PriceDetailsData priceDetailsData, boolean z14, boolean z15, float f14, float f15, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m252312v(priceDetailsData, z14, z15, f14, f15, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
