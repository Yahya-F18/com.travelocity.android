package ym2;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.material.C2733e2;
import androidx.compose.material.C2738f2;
import androidx.compose.material.EnumC2743g2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bm2.C6738a;
import ca3.C7810a;
import cd3.AbstractC7990d;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18518c;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import d00.ProductRatingSummaryQuery;
import f00.ProductRatingSupportingMessagesFragment;
import java.util.List;
import java.util.Locale;
import ke.ClientSideAnalytics;
import kotlin.BottomSheetDialogData;
import kotlin.C20475j;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ma.AbstractC46506w0;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.ProductIdentifierInput;
import md0.PropertySearchCriteriaInput;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import mm2.C52589g;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.C77036u;
import p659v1.InterfaceC77038w;
import p724x1.C81400d;
import qr1.C62959d;
import qr1.C62963h;
import rz2.C66892f0;
import rz2.C66903q;
import s72.C68042r;
import sa1.Event;
import sa1.Experience;
import sa1.ReviewScorePresented;
import sl2.C69265n;
import tz2.AbstractC74583o;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import vb3.AbstractC77610d;
import vb3.EnumC77608b;
import vb3.EnumC77615i;
import vz2.AbstractC78634e;
import ym2.C85725c0;
import za3.C87004d;

/* compiled from: ProductRatingSummary.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\u001aS\u0010\u000e\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0018\u00010\u000b2\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a9\u0010\u0016\u001a\u00020\u00142\b\b\u0002\u0010\u0011\u001a\u00020\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a;\u0010\u0018\u001a\u00020\u00142\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013H\u0007¢\u0006\u0004\b\u0018\u0010\u0017\u001aQ\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u0006\u0010\u0019\u001a\u00020\t2 \u0010\u001c\u001a\u001c\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0012\u0004\u0012\u00020\u00140\u001aH\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001aK\u0010!\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u0019\u001a\u00020\t2 \u0010\u001c\u001a\u001c\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0012\u0004\u0012\u00020\u00140\u001aH\u0003¢\u0006\u0004\b!\u0010\"\u001a'\u0010&\u001a\u00020\u00142\b\u0010$\u001a\u0004\u0018\u00010#2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0003¢\u0006\u0004\b&\u0010'\u001a+\u0010(\u001a\u00020\u00142\b\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010\u0019\u001a\u00020\t2\b\b\u0002\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b(\u0010)\u001aM\u0010,\u001a\u00020\u00142\b\u0010+\u001a\u0004\u0018\u00010*2 \u0010\u001c\u001a\u001c\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0012\u0004\u0012\u00020\u00140\u001a2\u0006\u0010\u0019\u001a\u00020\t2\b\b\u0002\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b,\u0010-\u001a#\u0010/\u001a\u00020\u00142\b\u0010+\u001a\u0004\u0018\u00010*2\b\u0010.\u001a\u0004\u0018\u00010\u0003H\u0001¢\u0006\u0004\b/\u00100\u001a#\u00101\u001a\u00020\u00142\b\u0010+\u001a\u0004\u0018\u00010*2\b\u0010.\u001a\u0004\u0018\u00010\u0003H\u0001¢\u0006\u0004\b1\u00100\u001a\u0015\u00102\u001a\u00020\t*\u0004\u0018\u00010#H\u0002¢\u0006\u0004\b2\u00103\u001a\u0015\u00104\u001a\u00020\t*\u0004\u0018\u00010*H\u0002¢\u0006\u0004\b4\u00105\u001a\u0015\u00106\u001a\u00020\t*\u0004\u0018\u00010*H\u0002¢\u0006\u0004\b6\u00105¨\u0006;²\u0006\u000e\u00107\u001a\u00020\t8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00108\u001a\u00020\u00038\n@\nX\u008a\u008e\u0002²\u0006\u0010\u00109\u001a\u0004\u0018\u00010\u001b8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010:\u001a\u00020\u00038\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lma/w0;", "Lmd0/w23;", "searchCriteria", "", "propertyId", "Lmd0/u40;", "context", "Lvz2/e;", "batching", "", "forceRefresh", "Ln0/d3;", "Luz2/d;", "Ld00/c$d;", "r0", "(Lma/w0;Ljava/lang/String;Lmd0/u40;Lvz2/e;ZLandroidx/compose/runtime/a;II)Ln0/d3;", "Landroidx/compose/ui/Modifier;", "modifier", "productRatingSummaryResult", "Lkotlin/Function0;", "", "reviewsDetailedContent", "C", "(Landroidx/compose/ui/Modifier;Luz2/d;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "E", "isScoreValid", "Lkotlin/Function3;", "Lke/l;", "reviewsClicked", "V", "(Landroidx/compose/ui/Modifier;Luz2/d;ZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;I)V", "Ld00/c$o;", "productRatingSummaryData", "S", "(Landroidx/compose/ui/Modifier;Ld00/c$o;ZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;I)V", "Ld00/c$j;", "info", "onCloseClick", "A", "(Ld00/c$j;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "b0", "(Ld00/c$j;ZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Ld00/c$p;", OTUXParamsKeys.OT_UX_SUMMARY, "X", "(Ld00/c$p;Lkotlin/jvm/functions/Function3;ZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "accessibilityHeading", "n0", "(Ld00/c$p;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "h0", "v0", "(Ld00/c$j;)Z", "u0", "(Ld00/c$p;)Z", "t0", "shouldShowReviewsDialog", MJExtensionShareKt.SHARE_TRIP_ICON_DESCRIPTION, "closeAnalytics", "dialogTitle", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ym2.c0 */
/* loaded from: classes2.dex */
public final class C85725c0 {

    /* compiled from: ProductRatingSummary.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ym2.c0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ProductRatingSummaryQuery.Info f353614d;

        public a(ProductRatingSummaryQuery.Info info) {
            this.f353614d = info;
        }

        /* renamed from: a */
        public final void m269269a(InterfaceC3048a interfaceC3048a, int i14) {
            ProductRatingSummaryQuery.Message message;
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            if ((i14 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1926862750, i14, -1, "com.eg.shareduicomponents.product.rating.ProductExternalReviewsBottomSheet.<anonymous> (ProductRatingSummary.kt:277)");
            }
            Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048a2, C18518c.f60318b), 0.0f, 0.0f, 13, null);
            ProductRatingSummaryQuery.Info info = this.f353614d;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a2, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM7352o);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            List<ProductRatingSummaryQuery.Content> listM61684a = (info == null || (message = info.getMessage()) == null) ? null : message.m61684a();
            interfaceC3048a2.mo12271u(-145163670);
            if (listM61684a != null) {
                for (ProductRatingSummaryQuery.Content content : listM61684a) {
                    Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "PRODUCT_RATING_SUMMARY_INFO_POPUP_MESSAGE");
                    C18518c c18518c = C18518c.f60317a;
                    int i15 = C18518c.f60318b;
                    Modifier modifierM7352o2 = C1998d1.m7352o(modifierM15206a, c18518c.m48144E5(interfaceC3048a2, i15), 0.0f, c18518c.m48144E5(interfaceC3048a2, i15), c18518c.m48144E5(interfaceC3048a2, i15), 2, null);
                    ProductRatingSummaryQuery.OnEGDSPlainText onEGDSPlainText = content.getOnEGDSPlainText();
                    String text = onEGDSPlainText != null ? onEGDSPlainText.getText() : null;
                    if (text == null) {
                        text = "";
                    }
                    C18465v0.m46468a(text, new AbstractC52073a.c(null, null, 0, null, 15, null), modifierM7352o2, 0, 0, null, interfaceC3048a2, AbstractC52073a.c.f208127f << 3, 56);
                    interfaceC3048a2 = interfaceC3048a;
                }
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m269269a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ProductRatingSummary.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ym2.c0$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ProductRatingSummaryQuery.Info f353615d;

        /* renamed from: e */
        public final /* synthetic */ C20475j f353616e;

        public b(ProductRatingSummaryQuery.Info info, C20475j c20475j) {
            this.f353615d = info;
            this.f353616e = c20475j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m269271h(C20475j c20475j) {
            c20475j.m59708g();
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m269272g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(912550549, i14, -1, "com.eg.shareduicomponents.product.rating.ProductTextInfoSection.<anonymous>.<anonymous>.<anonymous> (ProductRatingSummary.kt:328)");
            }
            ProductRatingSummaryQuery.Info info = this.f353615d;
            interfaceC3048a.mo12271u(1406721840);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f353616e);
            final C20475j c20475j = this.f353616e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: ym2.d0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C85725c0.b.m269271h(c20475j);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C85725c0.m269195A(info, (Function0) objMo12199O, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m269272g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final void m269195A(final ProductRatingSummaryQuery.Info info, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        final Function0<Unit> function02;
        ProductRatingSummaryQuery.Message message;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1178042337);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(info) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function02 = function0;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1178042337, i15, -1, "com.eg.shareduicomponents.product.rating.ProductExternalReviewsBottomSheet (ProductRatingSummary.kt:262)");
            }
            EnumC2743g2 enumC2743g2 = EnumC2743g2.Expanded;
            C2738f2 c2738f2M10779j = C2733e2.m10779j(enumC2743g2, null, null, false, interfaceC3048aMo12172C, 6, 14);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            if (c2738f2M10779j.m10805e() == enumC2743g2) {
                String title = null;
                Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "PRODUCT_RATING_SUMMARY_INFO_POPUP");
                if (info != null && (message = info.getMessage()) != null) {
                    title = message.getTitle();
                }
                if (title == null) {
                    title = "";
                }
                function02 = function0;
                C87004d.m273024e(new AbstractC7990d.e(title, function0, null, null, null, null, false, C76975c.m241308e(-1926862750, true, new a(info), interfaceC3048a2, 54), 60, null), modifierM15206a, c2738f2M10779j, true, false, false, null, interfaceC3048a2, AbstractC7990d.e.f41035o | 27696 | (C2738f2.f14586e << 6), 96);
            } else {
                function02 = function0;
                function02.invoke();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ym2.t
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C85725c0.m269196B(info, function02, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: B */
    public static final Unit m269196B(ProductRatingSummaryQuery.Info info, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m269195A(info, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final void m269197C(Modifier modifier, @NotNull final AbstractC76863d<ProductRatingSummaryQuery.Data> productRatingSummaryResult, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, final int i14, final int i15) throws Resources.NotFoundException {
        int i16;
        final Modifier modifier2;
        InterfaceC3048a interfaceC3048a2;
        final Function2<? super InterfaceC3048a, ? super Integer, Unit> function22;
        Intrinsics.checkNotNullParameter(productRatingSummaryResult, "productRatingSummaryResult");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1458387145);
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
            i16 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(productRatingSummaryResult) : interfaceC3048aMo12172C.mo12203Q(productRatingSummaryResult) ? 32 : 16;
        }
        int i18 = i15 & 4;
        if (i18 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            function22 = function2;
        } else {
            Modifier modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier;
            Function2<? super InterfaceC3048a, ? super Integer, Unit> function2M269188a = i18 != 0 ? C85720a.f353594a.m269188a() : function2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1458387145, i16, -1, "com.eg.shareduicomponents.product.rating.ProductRatingSummary (ProductRatingSummary.kt:115)");
            }
            Function2<? super InterfaceC3048a, ? super Integer, Unit> function23 = function2M269188a;
            Modifier modifier4 = modifier3;
            m269199E(modifier4, productRatingSummaryResult, function23, interfaceC3048aMo12172C, (i16 & 14) | (AbstractC76863d.f311893d << 3) | (i16 & 112) | (i16 & 896), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier4;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            function22 = function23;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ym2.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C85725c0.m269198D(modifier2, productRatingSummaryResult, function22, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: D */
    public static final Unit m269198D(Modifier modifier, AbstractC76863d abstractC76863d, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m269197C(modifier, abstractC76863d, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:121:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0196  */
    /* renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m269199E(androidx.compose.p019ui.Modifier r19, final uz2.AbstractC76863d<d00.ProductRatingSummaryQuery.Data> r20, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 580
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ym2.C85725c0.m269199E(androidx.compose.ui.Modifier, uz2.d, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: F */
    public static final ClientSideAnalytics m269200F(InterfaceC53449i1<ClientSideAnalytics> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: G */
    public static final void m269201G(InterfaceC53449i1<ClientSideAnalytics> interfaceC53449i1, ClientSideAnalytics clientSideAnalytics) {
        interfaceC53449i1.setValue(clientSideAnalytics);
    }

    /* renamed from: H */
    public static final String m269202H(InterfaceC53449i1<String> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: I */
    public static final void m269203I(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        interfaceC53449i1.setValue(str);
    }

    /* renamed from: J */
    public static final Unit m269204J(InterfaceC74590v interfaceC74590v, String str) {
        interfaceC74590v.track(ReviewScorePresented.INSTANCE.m213822a(new Event(null, null, null, null, 15, null), new Experience("Product Details")).m213821a(), str);
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m269205K(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC53449i1 interfaceC53449i13, InterfaceC53449i1 interfaceC53449i14, String description, String title, ClientSideAnalytics clientSideAnalytics) {
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(title, "title");
        m269210P(interfaceC53449i1, true);
        m269212R(interfaceC53449i12, description);
        m269201G(interfaceC53449i13, clientSideAnalytics);
        m269203I(interfaceC53449i14, title);
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final Unit m269206L(InterfaceC74590v interfaceC74590v, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12) {
        m269210P(interfaceC53449i1, false);
        C68042r.m213549l(interfaceC74590v, m269200F(interfaceC53449i12));
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m269207M(Modifier modifier, AbstractC76863d abstractC76863d, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m269199E(modifier, abstractC76863d, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final Unit m269208N(Modifier modifier, AbstractC76863d abstractC76863d, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m269199E(modifier, abstractC76863d, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final boolean m269209O(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: P */
    public static final void m269210P(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: Q */
    public static final String m269211Q(InterfaceC53449i1<String> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: R */
    public static final void m269212R(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        interfaceC53449i1.setValue(str);
    }

    /* renamed from: S */
    public static final void m269213S(final Modifier modifier, final ProductRatingSummaryQuery.ProductRatingSummary productRatingSummary, final boolean z14, final Function3<? super String, ? super String, ? super ClientSideAnalytics, Unit> function3, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Function3<? super String, ? super String, ? super ClientSideAnalytics, Unit> function32;
        int i16;
        String theme;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2086847751);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(productRatingSummary) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            function32 = function3;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function32) ? 2048 : 1024;
        } else {
            function32 = function3;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2086847751, i15, -1, "com.eg.shareduicomponents.product.rating.ProductRatingSummaryContent (ProductRatingSummary.kt:223)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "ProductRatingSummary");
            interfaceC3048aMo12172C.mo12271u(-1904100564);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ym2.a0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C85725c0.m269214T((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierThen = modifier.then(C2043r1.m7563G(C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null), null, false, 3, null));
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierThen);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            String sectionHeadingAccessibilityText = productRatingSummary != null ? productRatingSummary.getSectionHeadingAccessibilityText() : null;
            ProductRatingSummaryQuery.Summary summary = productRatingSummary != null ? productRatingSummary.getSummary() : null;
            if (summary == null || (theme = summary.getTheme()) == null || !(!StringsKt.m130339n0(theme))) {
                i16 = 0;
                interfaceC3048aMo12172C.mo12271u(1887683495);
                m269248n0(summary, sectionHeadingAccessibilityText, interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1887570314);
                i16 = 0;
                m269236h0(summary, sectionHeadingAccessibilityText, interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            }
            C52589g.m165200m(C2043r1.m7573h(companion, 0.0f, 1, null), productRatingSummary != null ? productRatingSummary.getExperienceScoreInfo() : null, interfaceC3048aMo12172C, 6, i16);
            m269224b0(productRatingSummary != null ? productRatingSummary.getInfo() : null, z14, null, interfaceC3048aMo12172C, (i15 >> 3) & 112, 4);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            m269218X(summary, function32, z14, null, interfaceC3048aMo12172C, ((i15 >> 6) & 112) | (i15 & 896), 8);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ym2.b0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C85725c0.m269215U(modifier, productRatingSummary, z14, function3, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: T */
    public static final Unit m269214T(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77036u.m241678a(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final Unit m269215U(Modifier modifier, ProductRatingSummaryQuery.ProductRatingSummary productRatingSummary, boolean z14, Function3 function3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m269213S(modifier, productRatingSummary, z14, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final void m269216V(Modifier modifier, final AbstractC76863d<ProductRatingSummaryQuery.Data> abstractC76863d, boolean z14, Function3<? super String, ? super String, ? super ClientSideAnalytics, Unit> function3, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Modifier modifier2;
        boolean z15;
        Function3<? super String, ? super String, ? super ClientSideAnalytics, Unit> function32;
        ProductRatingSummaryQuery.Data dataMo240752a;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1494448587);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(abstractC76863d) : interfaceC3048aMo12172C.mo12203Q(abstractC76863d) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function3) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
            z15 = z14;
            function32 = function3;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1494448587, i15, -1, "com.eg.shareduicomponents.product.rating.ProductRatingSummaryContentContainer (ProductRatingSummary.kt:196)");
            }
            ProductRatingSummaryQuery.ProductRatingSummary productRatingSummary = (abstractC76863d == null || (dataMo240752a = abstractC76863d.mo240752a()) == null) ? null : dataMo240752a.getProductRatingSummary();
            if (C6738a.m29139i((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M()))) {
                interfaceC3048aMo12172C.mo12271u(-1786043392);
                modifier2 = modifier;
                z15 = z14;
                function32 = function3;
                C85747n0.m269284l(modifier2, productRatingSummary, z15, function32, interfaceC3048aMo12172C, i15 & 8078);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                modifier2 = modifier;
                z15 = z14;
                function32 = function3;
                interfaceC3048aMo12172C.mo12271u(-1785801375);
                m269213S(modifier2, productRatingSummary, z15, function32, interfaceC3048aMo12172C, i15 & 8078);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final Modifier modifier3 = modifier2;
            final boolean z16 = z15;
            final Function3<? super String, ? super String, ? super ClientSideAnalytics, Unit> function33 = function32;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ym2.y
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C85725c0.m269217W(modifier3, abstractC76863d, z16, function33, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: W */
    public static final Unit m269217W(Modifier modifier, AbstractC76863d abstractC76863d, boolean z14, Function3 function3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m269216V(modifier, abstractC76863d, z14, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:135:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x010f  */
    /* renamed from: X */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m269218X(final d00.ProductRatingSummaryQuery.Summary r23, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function3<? super java.lang.String, ? super java.lang.String, ? super ke.ClientSideAnalytics, kotlin.Unit> r24, final boolean r25, androidx.compose.p019ui.Modifier r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 535
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ym2.C85725c0.m269218X(d00.c$p, kotlin.jvm.functions.Function3, boolean, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: Y */
    public static final Unit m269219Y(ProductRatingSupportingMessagesFragment.Link link, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        String accessibility = link.getAction().getAccessibility();
        if (accessibility == null) {
            accessibility = link.getText();
        }
        C77035t.m241632d0(clearAndSetSemantics, accessibility);
        C77035t.m241654o0(clearAndSetSemantics, C77024i.INSTANCE.m241445a());
        return Unit.f159932a;
    }

    /* renamed from: Z */
    public static final Unit m269220Z(InterfaceC74590v interfaceC74590v, ProductRatingSupportingMessagesFragment.Link link, Function3 function3, String str, String str2, ProductRatingSupportingMessagesFragment.CloseAnalytics closeAnalytics) {
        C68042r.m213549l(interfaceC74590v, link.getAction().getAnalytics().getClientSideAnalytics());
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        function3.invoke(str, str2, closeAnalytics != null ? closeAnalytics.getClientSideAnalytics() : null);
        return Unit.f159932a;
    }

    /* renamed from: a0 */
    public static final Unit m269222a0(ProductRatingSummaryQuery.Summary summary, Function3 function3, boolean z14, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m269218X(summary, function3, z14, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b3  */
    /* renamed from: b0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m269224b0(final d00.ProductRatingSummaryQuery.Info r27, final boolean r28, androidx.compose.p019ui.Modifier r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31, final int r32) {
        /*
            Method dump skipped, instructions count: 664
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ym2.C85725c0.m269224b0(d00.c$j, boolean, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: c0 */
    public static final Unit m269226c0(ProductRatingSummaryQuery.Info info, boolean z14, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m269224b0(info, z14, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: d0 */
    public static final Unit m269228d0(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: e0 */
    public static final Unit m269230e0(String str, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, str);
        C77035t.m241654o0(clearAndSetSemantics, C77024i.INSTANCE.m241445a());
        return Unit.f159932a;
    }

    /* renamed from: f0 */
    public static final Unit m269232f0(ProductRatingSummaryQuery.Info info, InterfaceC74591w interfaceC74591w, C20475j c20475j) {
        ProductRatingSummaryQuery.Message message;
        ProductRatingSummaryQuery.OpenAnalytics openAnalytics;
        C68042r.m213549l(interfaceC74591w.getTracking(), (info == null || (message = info.getMessage()) == null || (openAnalytics = message.getOpenAnalytics()) == null) ? null : openAnalytics.getClientSideAnalytics());
        C20475j.m59705i(c20475j, new BottomSheetDialogData(null, C76975c.m241306c(912550549, true, new b(info, c20475j)), 0, 5, null), false, false, 6, null);
        return Unit.f159932a;
    }

    /* renamed from: g0 */
    public static final Unit m269234g0(ProductRatingSummaryQuery.Info info, boolean z14, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m269224b0(info, z14, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: h0 */
    public static final void m269236h0(final ProductRatingSummaryQuery.Summary summary, final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        String upperCase;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(593219598);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(summary) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(593219598, i15, -1, "com.eg.shareduicomponents.product.rating.ReviewScoreWithBadge (ProductRatingSummary.kt:440)");
            }
            if (summary == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ym2.k
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C85725c0.m269238i0(summary, str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(-1470361232);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = new Function1() { // from class: ym2.l
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C85725c0.m269240j0((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7434o(C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241498f);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048aMo12172C.mo12271u(-1510337209);
            if (summary.getPrimary() == null || !(!StringsKt.m130339n0(r4))) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                String theme = summary.getTheme();
                if (theme != null) {
                    upperCase = theme.toUpperCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                } else {
                    upperCase = null;
                }
                EnumC77615i enumC77615i = Intrinsics.m123810e(upperCase, "STANDARD") ? EnumC77615i.f316544e : EnumC77615i.f316550k;
                Modifier modifierM15206a = C3519q2.m15206a(companion, "ProductRatingSummaryBadge");
                interfaceC3048aMo12172C.mo12271u(-1510323477);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(summary);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O2 == companion2.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: ym2.m
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C85725c0.m269242k0(summary, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C7810a.m32195a(new AbstractC77610d.Standard(enumC77615i, EnumC77608b.f316457k), C77028m.m241495c(modifierM15206a, (Function1) objMo12199O2), summary.getPrimary(), null, String.valueOf(str), interfaceC3048a2, AbstractC77610d.Standard.f316509e, 8);
            }
            interfaceC3048a2.mo12262r();
            String secondary = summary.getSecondary();
            String str2 = (secondary == null || StringsKt.m130339n0(secondary)) ? null : secondary;
            interfaceC3048a2.mo12271u(-1510307563);
            if (str2 != null) {
                Modifier modifierM15206a2 = C3519q2.m15206a(companion, "ProductRatingSummaryGuestRating");
                interfaceC3048a2.mo12271u(923386698);
                Object objMo12199O3 = interfaceC3048a2.mo12199O();
                if (objMo12199O3 == companion2.m12453a()) {
                    objMo12199O3 = new Function1() { // from class: ym2.o
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C85725c0.m269244l0((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O3);
                }
                interfaceC3048a2.mo12262r();
                InterfaceC3048a interfaceC3048a3 = interfaceC3048a2;
                C18400a1.m45685a(C77028m.m241498f(modifierM15206a2, false, (Function1) objMo12199O3, 1, null), new EGDSTypographyAttributes(str2, str2, true, null, null, 0, 56, null), AbstractC52077e.g.f208213b, interfaceC3048a3, (EGDSTypographyAttributes.f58720g << 3) | (AbstractC52077e.g.f208222k << 6), 0);
                interfaceC3048a2 = interfaceC3048a3;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: ym2.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C85725c0.m269246m0(summary, str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i0 */
    public static final Unit m269238i0(ProductRatingSummaryQuery.Summary summary, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m269236h0(summary, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: j0 */
    public static final Unit m269240j0(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241598D0(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: k0 */
    public static final Unit m269242k0(ProductRatingSummaryQuery.Summary summary, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        String accessibilityLabel = summary.getAccessibilityLabel();
        if (accessibilityLabel != null) {
            C77035t.m241632d0(clearAndSetSemantics, accessibilityLabel);
        }
        C77035t.m241600E0(clearAndSetSemantics, 0.0f);
        return Unit.f159932a;
    }

    /* renamed from: l0 */
    public static final Unit m269244l0(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241600E0(semantics, 1.0f);
        return Unit.f159932a;
    }

    /* renamed from: m0 */
    public static final Unit m269246m0(ProductRatingSummaryQuery.Summary summary, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m269236h0(summary, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n0 */
    public static final void m269248n0(final ProductRatingSummaryQuery.Summary summary, final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        String primary;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1320662244);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(summary) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1320662244, i15, -1, "com.eg.shareduicomponents.product.rating.ReviewScoreWithoutBadge (ProductRatingSummary.kt:403)");
            }
            final ProductRatingSummaryQuery.Summary summary2 = (summary == null || (primary = summary.getPrimary()) == null || !(StringsKt.m130339n0(primary) ^ true)) ? null : summary;
            if (summary2 != null) {
                C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b));
                InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
                Modifier.Companion companion = Modifier.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7434o, cVarM12806i, interfaceC3048aMo12172C, 48);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
                InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                C2038p1 c2038p1 = C2038p1.f10238a;
                ProductRatingSummaryQuery.Icon1 icon = summary2.getIcon();
                Icon icon2 = icon != null ? icon.getIcon() : null;
                interfaceC3048aMo12172C.mo12271u(672030548);
                if (icon2 == null) {
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                } else {
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                    C62963h.m195963d(null, C62963h.m195969j(icon2, null, null, 3, null), null, null, "ProductRatingSummaryIcon", null, interfaceC3048a2, (C62959d.f251130g << 3) | 24576, 45);
                }
                interfaceC3048a2.mo12262r();
                Modifier modifierM15206a = C3519q2.m15206a(companion, "ProductRatingSummaryGuestRating");
                interfaceC3048a2.mo12271u(672045848);
                boolean zMo12203Q = interfaceC3048a2.mo12203Q(summary2);
                Object objMo12199O = interfaceC3048a2.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: ym2.i
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C85725c0.m269250o0(summary2, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O);
                }
                interfaceC3048a2.mo12262r();
                Modifier modifierM241495c = C77028m.m241495c(modifierM15206a, (Function1) objMo12199O);
                String primary2 = summary2.getPrimary();
                if (primary2 == null) {
                    primary2 = "";
                }
                C18400a1.m45685a(modifierM241495c, new EGDSTypographyAttributes(primary2, str + ", " + summary2.getAccessibilityLabel(), true, null, null, 0, 56, null), AbstractC52077e.g.f208213b, interfaceC3048a2, (EGDSTypographyAttributes.f58720g << 3) | (AbstractC52077e.g.f208222k << 6), 0);
                interfaceC3048a2.mo12244l();
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ym2.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C85725c0.m269252p0(summary, str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o0 */
    public static final Unit m269250o0(ProductRatingSummaryQuery.Summary summary, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        String primary = summary.getPrimary();
        if (primary == null) {
            primary = "";
        }
        C77035t.m241670w0(clearAndSetSemantics, new C81400d(primary, null, null, 6, null));
        String accessibilityLabel = summary.getAccessibilityLabel();
        if (accessibilityLabel != null) {
            C77035t.m241632d0(clearAndSetSemantics, accessibilityLabel);
        }
        return Unit.f159932a;
    }

    /* renamed from: p0 */
    public static final Unit m269252p0(ProductRatingSummaryQuery.Summary summary, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m269248n0(summary, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r0 */
    public static final InterfaceC53426d3<AbstractC76863d<ProductRatingSummaryQuery.Data>> m269256r0(@NotNull AbstractC46506w0<PropertySearchCriteriaInput> searchCriteria, @NotNull String propertyId, ContextInput contextInput, AbstractC78634e abstractC78634e, boolean z14, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(searchCriteria, "searchCriteria");
        Intrinsics.checkNotNullParameter(propertyId, "propertyId");
        interfaceC3048a.mo12271u(2112039300);
        ContextInput contextInputM209675E = (i15 & 4) != 0 ? C66892f0.m209675E(interfaceC3048a, 0) : contextInput;
        AbstractC78634e abstractC78634e2 = (i15 & 8) != 0 ? AbstractC78634e.b.f322201b : abstractC78634e;
        boolean z15 = (i15 & 16) == 0 ? z14 : false;
        if (C3049b.m12463J()) {
            C3049b.m12472S(2112039300, i14, -1, "com.eg.shareduicomponents.product.rating.getProductRatingSummaryState (ProductRatingSummary.kt:86)");
        }
        interfaceC3048a.mo12271u(507824964);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function2() { // from class: ym2.z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C85725c0.m269258s0((ProductIdentifierInput) obj, (ContextInput) obj2);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        AbstractC78634e abstractC78634e3 = abstractC78634e2;
        InterfaceC53426d3<AbstractC76863d<ProductRatingSummaryQuery.Data>> interfaceC53426d3M216369a = C69265n.m216369a(searchCriteria, propertyId, contextInputM209675E, abstractC78634e3, z15, (Function2) objMo12199O, interfaceC3048a, (i14 & 57344) | (i14 & 14) | 196608 | (i14 & 112) | (i14 & 896) | (AbstractC78634e.f322198a << 9) | (i14 & 7168), 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC53426d3M216369a;
    }

    /* renamed from: s0 */
    public static final InterfaceC46510y0 m269258s0(ProductIdentifierInput productIdentifierInput, ContextInput contextInput) {
        Intrinsics.checkNotNullParameter(productIdentifierInput, "productIdentifierInput");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        return new ProductRatingSummaryQuery(contextInput, productIdentifierInput);
    }

    /* renamed from: t0 */
    public static final boolean m269260t0(ProductRatingSummaryQuery.Summary summary) {
        List<ProductRatingSummaryQuery.SupportingMessage> listM61702e;
        ProductRatingSummaryQuery.SupportingMessage supportingMessage;
        ProductRatingSupportingMessagesFragment productRatingSupportingMessagesFragment;
        ProductRatingSupportingMessagesFragment.OnProductRatingLink onProductRatingLink;
        ProductRatingSupportingMessagesFragment.Link link;
        String text;
        return (summary == null || (listM61702e = summary.m61702e()) == null || (supportingMessage = (ProductRatingSummaryQuery.SupportingMessage) CollectionsKt.firstOrNull(listM61702e)) == null || (productRatingSupportingMessagesFragment = supportingMessage.getProductRatingSupportingMessagesFragment()) == null || (onProductRatingLink = productRatingSupportingMessagesFragment.getOnProductRatingLink()) == null || (link = onProductRatingLink.getLink()) == null || (text = link.getText()) == null || !(StringsKt.m130339n0(text) ^ true)) ? false : true;
    }

    /* renamed from: u0 */
    public static final boolean m269262u0(ProductRatingSummaryQuery.Summary summary) {
        String primary;
        return (summary == null || (primary = summary.getPrimary()) == null || !(StringsKt.m130339n0(primary) ^ true)) ? false : true;
    }

    /* renamed from: v0 */
    public static final boolean m269264v0(ProductRatingSummaryQuery.Info info) {
        ProductRatingSummaryQuery.Title title;
        String text;
        return (info == null || (title = info.getTitle()) == null || (text = title.getText()) == null || text.length() <= 0) ? false : true;
    }
}
