package kl2;

import android.content.res.Resources;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.p019ui.C3067R;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import ge.EgdsHeading;
import ge.EgdsStylizedText;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kl2.C40817u;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p587rx.APIClientAccessibility;
import p587rx.APIIcon;
import p587rx.APIPriceInsightsCard;
import p587rx.APIPriceInsightsCardDisclaimerSheet;
import p587rx.APIPriceInsightsCardDisclaimerSheetSubContent;
import p587rx.APIPriceInsightsCardDisclaimerToolTip;
import p587rx.APIPriceInsightsCardDisclaimerToolTipAction;
import p607t1.C71330i;
import p658v0.C76975c;
import pc3.EnumC59867a;
import qr1.C62963h;
import s72.C68031g;
import s72.C68032h;
import s72.C68037m;
import s72.C68038n;
import za3.C87006f;

/* compiled from: PriceInsightsTimeSeriesHeader.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a+\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a%\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u000fH\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0018²\u0006\u000e\u0010\u0017\u001a\u00020\u00028\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lrx/x0$p;", "headerModel", "", "isOptimisedPriceInsights", "Landroidx/compose/ui/Modifier;", "modifier", "", "o", "(Lrx/x0$p;ZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lrx/x0$k;", "tooltip", "q", "(Lrx/x0$k;Landroidx/compose/runtime/a;I)V", "Lrx/y0;", "bottomSheet", "Lkotlin/Function0;", "onDismissPopup", "k", "(Lrx/y0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lrx/c1;", "subContent", "i", "(Lrx/c1;Landroidx/compose/runtime/a;I)V", "showDisclaimerPopup", "pricing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kl2.u */
/* loaded from: classes2.dex */
public final class C40817u {

    /* compiled from: PriceInsightsTimeSeriesHeader.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: kl2.u$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ APIPriceInsightsCardDisclaimerSheet f158729d;

        /* compiled from: LazyDsl.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "it", "", "invoke", "(Ljava/lang/Object;)Ljava/lang/Void;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
        /* renamed from: kl2.u$a$a, reason: collision with other inner class name */
        public static final class C89884a extends Lambda implements Function1 {

            /* renamed from: d */
            public static final C89884a f158730d = new C89884a();

            public C89884a() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((APIPriceInsightsCardDisclaimerSheetSubContent) obj);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(APIPriceInsightsCardDisclaimerSheetSubContent aPIPriceInsightsCardDisclaimerSheetSubContent) {
                return null;
            }
        }

        /* compiled from: LazyDsl.kt */
        @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
        /* renamed from: kl2.u$a$b */
        public static final class b extends Lambda implements Function1<Integer, Object> {

            /* renamed from: d */
            public final /* synthetic */ Function1 f158731d;

            /* renamed from: e */
            public final /* synthetic */ List f158732e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Function1 function1, List list) {
                super(1);
                this.f158731d = function1;
                this.f158732e = list;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i14) {
                return this.f158731d.invoke(this.f158732e.get(i14));
            }
        }

        /* compiled from: LazyDsl.kt */
        @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Landroidx/compose/foundation/lazy/c;", "", "it", "", "invoke", "(Landroidx/compose/foundation/lazy/c;ILandroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
        @SourceDebugExtension
        /* renamed from: kl2.u$a$c */
        public static final class c extends Lambda implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ List f158733d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(List list) {
                super(4);
                this.f158733d = list;
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) throws Resources.NotFoundException {
                invoke(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
                return Unit.f159932a;
            }

            public final void invoke(@NotNull InterfaceC2082c interfaceC2082c, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
                int i16;
                if ((i15 & 6) == 0) {
                    i16 = (interfaceC3048a.mo12268t(interfaceC2082c) ? 4 : 2) | i15;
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
                    C3049b.m12472S(-632812321, i16, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:152)");
                }
                APIPriceInsightsCardDisclaimerSheetSubContent aPIPriceInsightsCardDisclaimerSheetSubContent = (APIPriceInsightsCardDisclaimerSheetSubContent) this.f158733d.get(i14);
                interfaceC3048a.mo12271u(1510172169);
                C40817u.m122482i(aPIPriceInsightsCardDisclaimerSheetSubContent, interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        public a(APIPriceInsightsCardDisclaimerSheet aPIPriceInsightsCardDisclaimerSheet) {
            this.f158729d = aPIPriceInsightsCardDisclaimerSheet;
        }

        /* renamed from: h */
        public static final Unit m122497h(APIPriceInsightsCardDisclaimerSheet aPIPriceInsightsCardDisclaimerSheet, InterfaceC2252x LazyColumn) {
            Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
            List<APIPriceInsightsCardDisclaimerSheet.Content> listM209255a = aPIPriceInsightsCardDisclaimerSheet.m209255a();
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listM209255a, 10));
            Iterator<T> it = listM209255a.iterator();
            while (it.hasNext()) {
                arrayList.add(((APIPriceInsightsCardDisclaimerSheet.Content) it.next()).getAPIPriceInsightsCardDisclaimerSheetSubContent());
            }
            LazyColumn.mo7967j(arrayList.size(), null, new b(C89884a.f158730d, arrayList), C76975c.m241306c(-632812321, true, new c(arrayList)));
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m122498g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1886253520, i14, -1, "com.eg.shareduicomponents.priceinsights.PriceInsightsTimeSeriesDisclaimerPopup.<anonymous> (PriceInsightsTimeSeriesHeader.kt:151)");
            }
            interfaceC3048a.mo12271u(604779523);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f158729d);
            final APIPriceInsightsCardDisclaimerSheet aPIPriceInsightsCardDisclaimerSheet = this.f158729d;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: kl2.t
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C40817u.a.m122497h(aPIPriceInsightsCardDisclaimerSheet, (InterfaceC2252x) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C2080b.m7739a(null, null, null, false, null, null, null, false, (Function1) objMo12199O, interfaceC3048a, 0, SuggestionResultType.REGION);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m122498g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: i */
    public static final void m122482i(@NotNull final APIPriceInsightsCardDisclaimerSheetSubContent subContent, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048a3;
        Intrinsics.checkNotNullParameter(subContent, "subContent");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1259769369);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(subContent) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a3 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1259769369, i15, -1, "com.eg.shareduicomponents.priceinsights.DisclaimerContentItem (PriceInsightsTimeSeriesHeader.kt:166)");
            }
            EgdsStylizedText egdsStylizedText = subContent.getContent().getEgdsStylizedText();
            APIPriceInsightsCardDisclaimerSheetSubContent.Heading heading = subContent.getHeading();
            EgdsHeading egdsHeading = heading != null ? heading.getEgdsHeading() : null;
            interfaceC3048aMo12172C.mo12271u(-1996108492);
            if (egdsHeading == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C18400a1.m45686b(egdsHeading.getText(), AbstractC52077e.h.f208223b, null, null, true, null, null, 0, interfaceC3048a2, (AbstractC52077e.h.f208232k << 3) | 24576, 236);
                C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48112A5(interfaceC3048a2, C18518c.f60318b)), interfaceC3048a2, 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            String text = egdsStylizedText.getText();
            AbstractC52073a.c cVar = new AbstractC52073a.c(C68038n.m213519a(egdsStylizedText.getWeight()), C68037m.m213518a(egdsStylizedText.getTheme()), C33519j.INSTANCE.m99530f(), null, 8, null);
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3048a interfaceC3048a4 = interfaceC3048a2;
            C18465v0.m46468a(text, cVar, FocusableKt.m6657c(companion, false, null, 3, null), 0, 0, null, interfaceC3048a4, (AbstractC52073a.c.f208127f << 3) | 384, 56);
            interfaceC3048a3 = interfaceC3048a4;
            C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48152F5(interfaceC3048a3, C18518c.f60318b)), interfaceC3048a3, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a3.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kl2.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40817u.m122483j(subContent, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m122483j(APIPriceInsightsCardDisclaimerSheetSubContent aPIPriceInsightsCardDisclaimerSheetSubContent, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m122482i(aPIPriceInsightsCardDisclaimerSheetSubContent, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m122484k(@NotNull final APIPriceInsightsCardDisclaimerSheet bottomSheet, @NotNull final Function0<Unit> onDismissPopup, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
        Intrinsics.checkNotNullParameter(onDismissPopup, "onDismissPopup");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1181640832);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(bottomSheet) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismissPopup) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1181640832, i15, -1, "com.eg.shareduicomponents.priceinsights.PriceInsightsTimeSeriesDisclaimerPopup (PriceInsightsTimeSeriesHeader.kt:140)");
            }
            String closeText = bottomSheet.getSheet().getAPIEGDSSheet().getCloseText();
            if (closeText == null) {
                closeText = "";
            }
            String str = closeText;
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "PriceInsightsTimeSeriesDisclaimerPopup");
            interfaceC3048aMo12172C.mo12271u(-805326329);
            int i16 = i15 & 112;
            boolean z14 = i16 == 32;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: kl2.q
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C40817u.m122485l(onDismissPopup);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function0 function0 = (Function0) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            String strM223057b = C71330i.m223057b(C3067R.string.close_sheet, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(-805323481);
            boolean z15 = i16 == 32;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: kl2.r
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C40817u.m122486m(onDismissPopup);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C87006f.m273043a(modifierM15206a, null, function0, new AbstractC7990d.e(str, (Function0) objMo12199O2, strM223057b, null, null, null, false, C76975c.m241308e(-1886253520, true, new a(bottomSheet), interfaceC3048aMo12172C, 54), Constants.SWIPE_MIN_DISTANCE, null), false, interfaceC3048aMo12172C, (AbstractC7990d.e.f41035o << 9) | 24582, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kl2.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40817u.m122487n(bottomSheet, onDismissPopup, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m122485l(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m122486m(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m122487n(APIPriceInsightsCardDisclaimerSheet aPIPriceInsightsCardDisclaimerSheet, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m122484k(aPIPriceInsightsCardDisclaimerSheet, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:116:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0262  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m122488o(@org.jetbrains.annotations.NotNull final p587rx.APIPriceInsightsCard.Header r25, boolean r26, androidx.compose.p019ui.Modifier r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 745
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kl2.C40817u.m122488o(rx.x0$p, boolean, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: p */
    public static final Unit m122489p(APIPriceInsightsCard.Header header, boolean z14, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m122488o(header, z14, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m122490q(@NotNull final APIPriceInsightsCard.DisclaimerToolTip tooltip, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        String text;
        APIClientAccessibility aPIClientAccessibility;
        Intrinsics.checkNotNullParameter(tooltip, "tooltip");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1870074436);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tooltip) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1870074436, i15, -1, "com.eg.shareduicomponents.priceinsights.PriceInsightsTimeSeriesTooltip (PriceInsightsTimeSeriesHeader.kt:108)");
            }
            APIPriceInsightsCardDisclaimerToolTip aPIPriceInsightsCardDisclaimerToolTip = tooltip.getAPIPriceInsightsCardDisclaimerToolTip();
            APIIcon aPIIcon = aPIPriceInsightsCardDisclaimerToolTip.getIcon().getAPIIcon();
            int iM195970k = C62963h.m195970k(aPIIcon.getToken(), null, C18515R.drawable.icon__info_outline, interfaceC3048aMo12172C, 0, 1);
            APIPriceInsightsCardDisclaimerToolTip.Accessibility accessibility = aPIPriceInsightsCardDisclaimerToolTip.getAccessibility();
            if (accessibility == null || (aPIClientAccessibility = accessibility.getAPIClientAccessibility()) == null || (text = aPIClientAccessibility.getText()) == null) {
                text = "";
            }
            APIPriceInsightsCardDisclaimerToolTipAction aPIPriceInsightsCardDisclaimerToolTipAction = aPIPriceInsightsCardDisclaimerToolTip.getAction().getAPIPriceInsightsCardDisclaimerToolTipAction();
            interfaceC3048aMo12172C.mo12271u(-822588377);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            C2049t1.m7612a(C2043r1.m7557A(companion2, C18518c.f60317a.m48516z4(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            EnumC59867a enumC59867aM213507b = C68031g.m213507b(aPIIcon.getIconSize());
            long jM187179b = C68032h.m213511b(aPIIcon.getTheme()).m187179b(interfaceC3048aMo12172C, 0);
            Modifier modifierM15206a = C3519q2.m15206a(FocusableKt.m6657c(companion2, false, null, 3, null), "PriceInsightsTimeSeriesTooltipIcon");
            interfaceC3048aMo12172C.mo12271u(-822575105);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: kl2.n
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C40817u.m122491r(interfaceC53449i1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18470y.m46503d(iM195970k, enumC59867aM213507b, C2258n.m8471d(modifierM15206a, false, null, null, (Function0) objMo12199O2, 7, null), text, jM187179b, interfaceC3048aMo12172C, 0, 0);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            if (m122494u(interfaceC53449i1)) {
                APIPriceInsightsCardDisclaimerSheet aPIPriceInsightsCardDisclaimerSheet = aPIPriceInsightsCardDisclaimerToolTipAction.getDisclaimer().getAPIPriceInsightsCardDisclaimerSheet();
                interfaceC3048aMo12172C.mo12271u(-822568776);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: kl2.o
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C40817u.m122492s(interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                m122484k(aPIPriceInsightsCardDisclaimerSheet, (Function0) objMo12199O3, interfaceC3048aMo12172C, 48);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kl2.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40817u.m122493t(tooltip, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m122491r(InterfaceC53449i1 interfaceC53449i1) {
        m122495v(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m122492s(InterfaceC53449i1 interfaceC53449i1) {
        m122495v(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m122493t(APIPriceInsightsCard.DisclaimerToolTip disclaimerToolTip, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m122490q(disclaimerToolTip, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final boolean m122494u(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: v */
    public static final void m122495v(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }
}
