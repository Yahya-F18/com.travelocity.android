package an2;

import an2.C1424y;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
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
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18435i0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import ge.EgdsInlineLink;
import ge.EgdsParagraph;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.BottomSheetDialogData;
import kotlin.C20475j;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p793yz.ProductReviewDetailsQuery;
import p825zx.PopUpMessage;
import p825zx.ProductTextInfoSection;
import qq1.C62940u;
import re.EgdsStylizedTextFragment;
import rz2.C66903q;
import s72.C68042r;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import tz2.AbstractC74583o;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vb3.AbstractC77610d;
import vb3.EnumC77608b;
import vb3.EnumC77615i;
import wc3.AbstractC79166b;
import xc3.EnumC82459c;
import yl2.C85702b;
import za3.C87004d;

/* compiled from: RatingSummaryHeader.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a<\u0010\t\u001a\u00020\u00072\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u0002H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u0019\u0010\r\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a`\u0010\u001b\u001a\u00020\u00072\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u00022\u0006\u0010\u0018\u001a\u00020\u00172\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00070\u0019H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001aJ\u0010\u001d\u001a\u00020\u00072\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u0002H\u0001¢\u0006\u0004\b\u001d\u0010\u001e\u001a<\u0010 \u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152!\u0010\u001f\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u0002H\u0007¢\u0006\u0004\b \u0010!\u001a\u0019\u0010\"\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u0003¢\u0006\u0004\b\"\u0010\u0011\u001a#\u0010&\u001a\u0004\u0018\u00010\u0003*\b\u0012\u0004\u0012\u00020$0#2\u0006\u0010%\u001a\u00020\u0003H\u0002¢\u0006\u0004\b&\u0010'¨\u0006*²\u0006\u000e\u0010)\u001a\u00020(8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lyz/a$c;", "data", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "url", "", "launchUrl", "A", "(Lyz/a$c;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lyz/a$j;", OTUXParamsKeys.OT_UX_SUMMARY, "K", "(Lyz/a$j;Landroidx/compose/runtime/a;I)V", TextNodeElement.JSON_PROPERTY_TEXT, "N", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "", "Lge/i6;", "list", "Lge/y4;", "link", "Landroidx/compose/material/f2;", "state", "Lkotlin/Function0;", "onDismiss", "q", "(Ljava/util/List;Lge/y4;Lkotlin/jvm/functions/Function1;Landroidx/compose/material/f2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", Defaults.ABLY_VERSION_PARAM, "(Ljava/util/List;Lge/y4;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "onClick", "s", "(Lge/y4;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "x", "", "Lyz/a$k;", Element.JSON_PROPERTY_KEY, "Q", "(Ljava/util/List;Ljava/lang/String;)Ljava/lang/String;", "", "isExpanded", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: an2.y */
/* loaded from: classes2.dex */
public final class C1424y {

    /* compiled from: RatingSummaryHeader.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: an2.y$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<EgdsParagraph> f7056d;

        /* renamed from: e */
        public final /* synthetic */ EgdsInlineLink f7057e;

        /* renamed from: f */
        public final /* synthetic */ Function1<String, Unit> f7058f;

        /* JADX WARN: Multi-variable type inference failed */
        public a(List<EgdsParagraph> list, EgdsInlineLink egdsInlineLink, Function1<? super String, Unit> function1) {
            this.f7056d = list;
            this.f7057e = egdsInlineLink;
            this.f7058f = function1;
        }

        /* renamed from: a */
        public final void m4506a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1501601231, i14, -1, "com.eg.shareduicomponents.product.reviewDetails.DisclaimerBottomSheet.<anonymous> (RatingSummaryHeader.kt:204)");
            }
            C1424y.m4501v(this.f7056d, this.f7057e, this.f7058f, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m4506a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: RatingSummaryHeader.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: an2.y$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<EgdsParagraph> f7059d;

        /* renamed from: e */
        public final /* synthetic */ Ref.ObjectRef<EgdsInlineLink> f7060e;

        /* renamed from: f */
        public final /* synthetic */ Function1<String, Unit> f7061f;

        /* renamed from: g */
        public final /* synthetic */ C20475j f7062g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f7063h;

        /* JADX WARN: Multi-variable type inference failed */
        public b(List<EgdsParagraph> list, Ref.ObjectRef<EgdsInlineLink> objectRef, Function1<? super String, Unit> function1, C20475j c20475j, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f7059d = list;
            this.f7060e = objectRef;
            this.f7061f = function1;
            this.f7062g = c20475j;
            this.f7063h = interfaceC53449i1;
        }

        /* renamed from: h */
        public static final Unit m4508h(C20475j c20475j, InterfaceC53449i1 interfaceC53449i1) {
            c20475j.m59708g();
            C1424y.m4471I(interfaceC53449i1, false);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m4509g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1247148917, i14, -1, "com.eg.shareduicomponents.product.reviewDetails.RatingSummaryHeader.<anonymous>.<anonymous>.<anonymous> (RatingSummaryHeader.kt:115)");
            }
            List<EgdsParagraph> list = this.f7059d;
            EgdsInlineLink egdsInlineLink = this.f7060e.f160328d;
            Function1<String, Unit> function1 = this.f7061f;
            C2738f2 c2738f2M10779j = C2733e2.m10779j(EnumC2743g2.Expanded, null, null, false, interfaceC3048a, 6, 14);
            interfaceC3048a.mo12271u(-293645791);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f7062g);
            final C20475j c20475j = this.f7062g;
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f7063h;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: an2.z
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C1424y.b.m4508h(c20475j, interfaceC53449i1);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C1424y.m4496q(list, egdsInlineLink, function1, c2738f2M10779j, (Function0) objMo12199O, interfaceC3048a, C2738f2.f14586e << 9);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m4509g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Type inference failed for: r5v21, types: [T, ge.y4] */
    /* renamed from: A */
    public static final void m4463A(final ProductReviewDetailsQuery.Data data, @NotNull final Function1<? super String, Unit> launchUrl, InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048a2;
        ProductTextInfoSection.Title title;
        ProductTextInfoSection.Message message;
        PopUpMessage popUpMessage;
        List<PopUpMessage.Content> listM279226b;
        ProductReviewDetailsQuery.Disclaimer disclaimer;
        ProductReviewDetailsQuery.Summary summary;
        List<ProductReviewDetailsQuery.TnlField> listM271107e;
        Intrinsics.checkNotNullParameter(launchUrl, "launchUrl");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(991842644);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(launchUrl) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(991842644, i15, -1, "com.eg.shareduicomponents.product.reviewDetails.RatingSummaryHeader (RatingSummaryHeader.kt:70)");
            }
            if (data == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: an2.q
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C1424y.m4464B(data, launchUrl, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "reviewsHeader");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            ProductReviewDetailsQuery.ProductReviewDetails productReviewDetails = data.getProductReviewDetails();
            m4503x((productReviewDetails == null || (listM271107e = productReviewDetails.m271107e()) == null) ? null : m4479Q(listM271107e, "egtnl59480_badgeText"), interfaceC3048aMo12172C, 0);
            ProductReviewDetailsQuery.ProductReviewDetails productReviewDetails2 = data.getProductReviewDetails();
            m4473K(productReviewDetails2 != null ? productReviewDetails2.getSummary() : null, interfaceC3048aMo12172C, 0);
            ProductReviewDetailsQuery.ProductReviewDetails productReviewDetails3 = data.getProductReviewDetails();
            String secondary = (productReviewDetails3 == null || (summary = productReviewDetails3.getSummary()) == null) ? null : summary.getSecondary();
            interfaceC3048aMo12172C.mo12271u(1382876302);
            if (secondary != null) {
                m4476N(secondary, interfaceC3048aMo12172C, 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            ProductReviewDetailsQuery.ProductReviewDetails productReviewDetails4 = data.getProductReviewDetails();
            ProductTextInfoSection productTextInfoSection = (productReviewDetails4 == null || (disclaimer = productReviewDetails4.getDisclaimer()) == null) ? null : disclaimer.getProductTextInfoSection();
            final ArrayList arrayList = new ArrayList();
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            if (productTextInfoSection != null && (message = productTextInfoSection.getMessage()) != null && (popUpMessage = message.getPopUpMessage()) != null && (listM279226b = popUpMessage.m279226b()) != null) {
                for (PopUpMessage.Content content : listM279226b) {
                    EgdsParagraph egdsParagraph = content.getEgdsParagraph();
                    if (egdsParagraph != null) {
                        arrayList.add(egdsParagraph);
                    }
                    ?? egdsInlineLink = content.getEgdsInlineLink();
                    if (egdsInlineLink != 0) {
                        objectRef.f160328d = egdsInlineLink;
                        Unit unit2 = Unit.f159932a;
                    }
                }
                Unit unit3 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12271u(1382895576);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = new C20475j();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final C20475j c20475j = (C20475j) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1382897828);
            c20475j.m59707d(interfaceC3048aMo12172C, C20475j.f70343e);
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1382899284);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            final String strM223057b = C71330i.m223057b(m4470H(interfaceC53449i1) ? C18376R.string.accessibility_cont_desc_expanded : C18376R.string.accessibility_cont_desc_collapsed, interfaceC3048aMo12172C, 0);
            final ProductTextInfoSection productTextInfoSection2 = productTextInfoSection;
            final Function0 function0 = new Function0() { // from class: an2.r
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C1424y.m4465C(tracking, productTextInfoSection2, c20475j, interfaceC53449i1, arrayList, objectRef, launchUrl);
                }
            };
            Modifier.Companion companion3 = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion3);
            InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a2);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            final EgdsStylizedTextFragment egdsStylizedTextFragment = (productTextInfoSection2 == null || (title = productTextInfoSection2.getTitle()) == null) ? null : title.getEgdsStylizedTextFragment();
            interfaceC3048aMo12172C.mo12271u(1036094747);
            if (egdsStylizedTextFragment == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                Modifier modifierM15206a2 = C3519q2.m15206a(companion3, "reviewsDisclaimerLabel");
                interfaceC3048aMo12172C.mo12271u(-293625439);
                boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(function0);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t || objMo12199O3 == companion2.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: an2.s
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C1424y.m4467E(function0);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM8471d = C2258n.m8471d(modifierM15206a2, false, null, null, (Function0) objMo12199O3, 7, null);
                interfaceC3048aMo12172C.mo12271u(-293623245);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(egdsStylizedTextFragment) | interfaceC3048aMo12172C.mo12268t(strM223057b);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O4 == companion2.m12453a()) {
                    objMo12199O4 = new Function1() { // from class: an2.t
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C1424y.m4468F(egdsStylizedTextFragment, strM223057b, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM241495c = C77028m.m241495c(modifierM8471d, (Function1) objMo12199O4);
                String text = egdsStylizedTextFragment.getText();
                EnumC82459c enumC82459c = EnumC82459c.f340385f;
                interfaceC3048aMo12172C.mo12271u(-293614367);
                boolean zMo12268t2 = interfaceC3048aMo12172C.mo12268t(function0);
                Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t2 || objMo12199O5 == companion2.m12453a()) {
                    objMo12199O5 = new Function0() { // from class: an2.u
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C1424y.m4469G(function0);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O5);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C18435i0.m46004a(modifierM241495c, text, null, null, enumC82459c, false, (Function0) objMo12199O5, interfaceC3048a2, 24576, 44);
                Unit unit4 = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: an2.v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C1424y.m4472J(data, launchUrl, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: B */
    public static final Unit m4464B(ProductReviewDetailsQuery.Data data, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m4463A(data, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m4465C(InterfaceC74590v interfaceC74590v, ProductTextInfoSection productTextInfoSection, final C20475j c20475j, final InterfaceC53449i1 interfaceC53449i1, List list, Ref.ObjectRef objectRef, Function1 function1) {
        ProductTextInfoSection.Message message;
        PopUpMessage popUpMessage;
        PopUpMessage.OpenAnalytics openAnalytics;
        C68042r.m213549l(interfaceC74590v, (productTextInfoSection == null || (message = productTextInfoSection.getMessage()) == null || (popUpMessage = message.getPopUpMessage()) == null || (openAnalytics = popUpMessage.getOpenAnalytics()) == null) ? null : openAnalytics.getClientSideAnalytics());
        m4471I(interfaceC53449i1, true);
        C20475j.m59705i(c20475j, new BottomSheetDialogData(new Function0() { // from class: an2.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C1424y.m4466D(c20475j, interfaceC53449i1);
            }
        }, C76975c.m241306c(1247148917, true, new b(list, objectRef, function1, c20475j, interfaceC53449i1)), 0, 4, null), false, false, 6, null);
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m4466D(C20475j c20475j, InterfaceC53449i1 interfaceC53449i1) {
        c20475j.m59708g();
        m4471I(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m4467E(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m4468F(EgdsStylizedTextFragment egdsStylizedTextFragment, String str, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        String accessibility = egdsStylizedTextFragment.getAccessibility();
        if (accessibility == null) {
            accessibility = "";
        }
        C77035t.m241632d0(clearAndSetSemantics, accessibility + ", " + str);
        C77035t.m241654o0(clearAndSetSemantics, C77024i.INSTANCE.m241445a());
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m4469G(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final boolean m4470H(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: I */
    public static final void m4471I(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: J */
    public static final Unit m4472J(ProductReviewDetailsQuery.Data data, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m4463A(data, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final void m4473K(final ProductReviewDetailsQuery.Summary summary, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(955503901);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(summary) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(955503901, i15, -1, "com.eg.shareduicomponents.product.reviewDetails.RatingSummaryHeaderTitle (RatingSummaryHeader.kt:153)");
            }
            boolean zM29132b = C6738a.m29132b((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M()));
            boolean zM29135e = C6738a.m29135e((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M()));
            interfaceC3048aMo12172C.mo12271u(-9518483);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = (zM29132b || zM29135e) ? AbstractC52077e.g.f208213b : AbstractC52077e.e.f208193b;
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            AbstractC52077e abstractC52077e = (AbstractC52077e) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            String primary = summary != null ? summary.getPrimary() : null;
            if (primary == null || StringsKt.m130339n0(primary)) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: an2.w
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C1424y.m4474L(summary, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            String primary2 = summary != null ? summary.getPrimary() : null;
            if (primary2 == null) {
                primary2 = "";
            }
            C18400a1.m45685a(C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), "reviewsScore"), new EGDSTypographyAttributes(primary2, summary != null ? summary.getAccessibilityLabel() : null, true, null, null, 0, 56, null), abstractC52077e, interfaceC3048aMo12172C, (AbstractC52077e.f208154a << 6) | (EGDSTypographyAttributes.f58720g << 3), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: an2.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C1424y.m4475M(summary, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: L */
    public static final Unit m4474L(ProductReviewDetailsQuery.Summary summary, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m4473K(summary, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m4475M(ProductReviewDetailsQuery.Summary summary, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m4473K(summary, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final void m4476N(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1209002105);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1209002105, i15, -1, "com.eg.shareduicomponents.product.reviewDetails.ReviewFullDescription (RatingSummaryHeader.kt:180)");
            }
            AbstractC52073a.c cVar = new AbstractC52073a.c(null, null, 0, null, 15, null);
            Modifier.Companion companion = Modifier.INSTANCE;
            C18465v0.m46468a(str, cVar, C3519q2.m15206a(companion, "reviewsVerifiedCount"), 0, 0, null, interfaceC3048aMo12172C, (i15 & 14) | 384 | (AbstractC52073a.c.f208127f << 3), 56);
            C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: an2.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C1424y.m4477O(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: O */
    public static final Unit m4477O(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m4476N(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final String m4479Q(List<ProductReviewDetailsQuery.TnlField> list, String str) {
        Object next;
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.m123810e(((ProductReviewDetailsQuery.TnlField) next).getKey(), str)) {
                break;
            }
        }
        ProductReviewDetailsQuery.TnlField tnlField = (ProductReviewDetailsQuery.TnlField) next;
        if (tnlField != null) {
            return tnlField.getValue();
        }
        return null;
    }

    /* renamed from: q */
    public static final void m4496q(@NotNull final List<EgdsParagraph> list, final EgdsInlineLink egdsInlineLink, @NotNull final Function1<? super String, Unit> launchUrl, @NotNull C2738f2 state, @NotNull final Function0<Unit> onDismiss, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        C2738f2 c2738f2;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(launchUrl, "launchUrl");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(110570795);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(egdsInlineLink) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(launchUrl) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= (i14 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(state) : interfaceC3048aMo12172C.mo12203Q(state) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            c2738f2 = state;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(110570795, i15, -1, "com.eg.shareduicomponents.product.reviewDetails.DisclaimerBottomSheet (RatingSummaryHeader.kt:197)");
            }
            if (state.m10805e() == EnumC2743g2.Expanded) {
                c2738f2 = state;
                C87004d.m273023d(new AbstractC7990d.c(true, C76975c.m241308e(-1501601231, true, new a(list, egdsInlineLink, launchUrl), interfaceC3048aMo12172C, 54)), C3519q2.m15206a(Modifier.INSTANCE, "disclaimerPopUpBottomSheet"), c2738f2, true, null, interfaceC3048aMo12172C, AbstractC7990d.c.f41033d | 3120 | (C2738f2.f14586e << 6) | ((i15 >> 3) & 896), 16);
            } else {
                c2738f2 = state;
                onDismiss.invoke();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final C2738f2 c2738f22 = c2738f2;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: an2.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C1424y.m4497r(list, egdsInlineLink, launchUrl, c2738f22, onDismiss, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m4497r(List list, EgdsInlineLink egdsInlineLink, Function1 function1, C2738f2 c2738f2, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m4496q(list, egdsInlineLink, function1, c2738f2, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m4498s(final EgdsInlineLink egdsInlineLink, @NotNull final Function1<? super String, Unit> onClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1958493525);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(egdsInlineLink) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1958493525, i15, -1, "com.eg.shareduicomponents.product.reviewDetails.DisclaimerLink (RatingSummaryHeader.kt:238)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            final EgdsInlineLink egdsInlineLink2 = (egdsInlineLink == null || egdsInlineLink.getText().length() <= 0 || egdsInlineLink.getLinkAction().getUiLinkAction().getResource().getUri().getValue().length() <= 0) ? null : egdsInlineLink;
            if (egdsInlineLink2 != null) {
                AbstractC72106j.c cVar = new AbstractC72106j.c(egdsInlineLink2.getText(), EnumC72105i.f289076g, false, false, 0.0f, 0, C85702b.m269157a(egdsInlineLink2.getLinkAction().getUiLinkAction().getAccessibility(), egdsInlineLink2.getText()), 60, null);
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "disclaimerUrl");
                interfaceC3048aMo12172C.mo12271u(-1660570542);
                boolean zMo12203Q = ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(egdsInlineLink2);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: an2.i
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C1424y.m4499t(tracking, egdsInlineLink2, onClick);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18409b0.m45711a(cVar, modifierM15206a, (Function0) objMo12199O, false, interfaceC3048aMo12172C, AbstractC72106j.c.f289105k | 48, 8);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: an2.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C1424y.m4500u(egdsInlineLink, onClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m4499t(InterfaceC74590v interfaceC74590v, EgdsInlineLink egdsInlineLink, Function1 function1) {
        C68042r.m213549l(interfaceC74590v, egdsInlineLink.getLinkAction().getUiLinkAction().getAnalytics().getClientSideAnalytics());
        function1.invoke(egdsInlineLink.getLinkAction().getUiLinkAction().getResource().getUri().getValue());
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m4500u(EgdsInlineLink egdsInlineLink, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m4498s(egdsInlineLink, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m4501v(@NotNull final List<EgdsParagraph> list, final EgdsInlineLink egdsInlineLink, @NotNull final Function1<? super String, Unit> launchUrl, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(launchUrl, "launchUrl");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1618688432);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(egdsInlineLink) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(launchUrl) ? 256 : 128;
        }
        int i16 = i15;
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1618688432, i16, -1, "com.eg.shareduicomponents.product.reviewDetails.DisclaimerPopupCardContent (RatingSummaryHeader.kt:220)");
            }
            Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(-226781001);
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                C62940u.m195924b(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), null, false, null, null, 0, (EgdsParagraph) it.next(), interfaceC3048aMo12172C, 0, 62);
            }
            interfaceC3048aMo12172C.mo12262r();
            m4498s(egdsInlineLink, launchUrl, interfaceC3048aMo12172C, (i16 >> 3) & WebSocketProtocol.PAYLOAD_SHORT);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: an2.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C1424y.m4502w(list, egdsInlineLink, launchUrl, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m4502w(List list, EgdsInlineLink egdsInlineLink, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m4501v(list, egdsInlineLink, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final void m4503x(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1136610390);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1136610390, i15, -1, "com.eg.shareduicomponents.product.reviewDetails.GuestChoiceBadge (RatingSummaryHeader.kt:260)");
            }
            if (str == null || StringsKt.m130339n0(str)) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: an2.l
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C1424y.m4504y(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            int i16 = i15;
            C7810a.m32195a(new AbstractC77610d.Standard(EnumC77615i.f316546g, EnumC77608b.f316457k), C3519q2.m15206a(C2043r1.m7563G(companion, null, false, 3, null), "guestChoice"), str, new AbstractC79166b.a(C18376R.drawable.icon__trophy, null, null, 6, null), str, interfaceC3048aMo12172C, AbstractC77610d.Standard.f316509e | 48 | ((i16 << 6) & 896) | (AbstractC79166b.a.f326108e << 9) | ((i16 << 12) & 57344), 0);
            C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: an2.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C1424y.m4505z(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final Unit m4504y(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m4503x(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m4505z(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m4503x(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
