package rh2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expediagroup.egds.components.core.composables.C18450q;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.HeadingElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41068k;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import mc3.EGDSDialogButtonAttributes;
import mc3.EnumC46643c;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import ni2.C55186f;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingEnrichedMessage;
import p587rx.DisplayPriceWithTrigger;
import p587rx.PriceDisplayMessageWithTrigger;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import re.EgdsButtonFragment;
import re.UiTertiaryButtonFragment;
import s72.C68042r;
import sy.PropertyPriceOnPropertyOffers;
import sy.TripSummaryContent;
import tz2.InterfaceC74590v;

/* compiled from: TripSummaryCardComponent.kt */
@Metadata(m122959d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a7\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a!\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0017\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a1\u0010\u0016\u001a\u00020\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00022\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001aI\u0010 \u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001c\u001a\u00020\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001a2\b\b\u0002\u0010\u001f\u001a\u00020\u001eH\u0003¢\u0006\u0004\b \u0010!\u001a=\u0010&\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\u00122\u0006\u0010#\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020\u00122\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0012H\u0003¢\u0006\u0004\b&\u0010'\u001a!\u0010*\u001a\u00020\t2\b\u0010)\u001a\u0004\u0018\u00010(2\u0006\u0010#\u001a\u00020\u001aH\u0003¢\u0006\u0004\b*\u0010+\u001a;\u0010/\u001a\u00020\t2\b\u0010-\u001a\u0004\u0018\u00010,2\b\u0010.\u001a\u0004\u0018\u00010,2\u0006\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u001eH\u0003¢\u0006\u0004\b/\u00100\u001a/\u00104\u001a\u00020\t2\b\u00102\u001a\u0004\u0018\u0001012\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001f\u001a\u00020\u001eH\u0003¢\u0006\u0004\b4\u00105\u001a'\u0010:\u001a\u00020\t2\b\u00107\u001a\u0004\u0018\u0001062\f\u00109\u001a\b\u0012\u0004\u0012\u00020\t08H\u0003¢\u0006\u0004\b:\u0010;\u001a\u0013\u0010<\u001a\u00020\u0012*\u000206H\u0000¢\u0006\u0004\b<\u0010=\u001a9\u0010@\u001a\u00020\t2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020(0\u00022\u0006\u0010#\u001a\u00020\u001a2\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010?\u001a\u00020\u0012H\u0003¢\u0006\u0004\b@\u0010A\u001a-\u0010B\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\bB\u0010C¨\u0006F²\u0006\u000e\u0010E\u001a\u00020D8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lsy/sz$a;", "header", "", "Lsy/sz$d;", OTUXParamsKeys.OT_UX_SUMMARY, "Lsy/sz$c;", AppsFlyerConstants.PRICE, "Landroidx/compose/ui/Modifier;", "modifier", "", "U", "(Lsy/sz$a;Ljava/util/List;Lsy/sz$c;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lrh2/x;", "cardData", "S", "(Lrh2/x;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "X", "(Lrh2/x;Landroidx/compose/runtime/a;I)V", "", "headerText", "Lni2/e;", "summaryMessages", "Z", "(Ljava/lang/String;Ljava/util/List;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lrh2/a;", "priceData", "Lmd3/a;", "enrichedEGDSTextStyle", "strikeOutPriceStyle", "leadPriceStyle", "Lmd3/c;", "theme", "b0", "(Lrh2/a;Landroidx/compose/ui/Modifier;Lmd3/a;Lmd3/a;Lmd3/a;Lmd3/c;Landroidx/compose/runtime/a;II)V", TextNodeElement.JSON_PROPERTY_TEXT, HeadingElement.JSON_PROPERTY_TEXT_STYLE, "testTag", ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, Defaults.ABLY_VERSION_PARAM, "(Ljava/lang/String;Lmd3/a;Ljava/lang/String;Landroidx/compose/ui/Modifier;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "Loy/n7;", GrowthMobileProviderImpl.MESSAGE, "y", "(Loy/n7;Lmd3/a;Landroidx/compose/runtime/a;I)V", "Lrx/ka$a;", "strikePrice", "leadPrice", "E", "(Lrx/ka$a;Lrx/ka$a;Lmd3/a;Lmd3/a;Lmd3/c;Landroidx/compose/runtime/a;I)V", "Lrx/g8;", "strikeOutPrice", "priceStyle", "K", "(Lrx/g8;Lmd3/a;Lmd3/c;Landroidx/compose/runtime/a;II)V", "Lrx/g8$a;", "disclaimer", "Lkotlin/Function0;", "onDismiss", "B", "(Lrx/g8$a;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "e0", "(Lrx/g8$a;)Ljava/lang/String;", C20312i.f69494e, "separator", "G", "(Ljava/util/List;Lmd3/a;Landroidx/compose/ui/Modifier;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "f0", "(Lsy/sz$a;Ljava/util/List;Lsy/sz$c;)Lrh2/x;", "", "showDialog", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: rh2.w */
/* loaded from: classes19.dex */
public final class C65465w {

    /* compiled from: TripSummaryCardComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rh2.w$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TripSummaryCardData f262381d;

        public a(TripSummaryCardData tripSummaryCardData) {
            this.f262381d = tripSummaryCardData;
        }

        /* renamed from: a */
        public final void m204790a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2045662655, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.tripSummaryContent.TripSummaryCard.<anonymous> (TripSummaryCardComponent.kt:81)");
            }
            C65465w.m204755X(this.f262381d, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m204790a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m204732A(LodgingEnrichedMessage lodgingEnrichedMessage, AbstractC52073a abstractC52073a, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m204788y(lodgingEnrichedMessage, abstractC52073a, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final void m204733B(final DisplayPriceWithTrigger.Disclaimer disclaimer, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        List<String> listM208261a;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1480461322);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(disclaimer) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1480461322, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.tripSummaryContent.PriceDisclaimerDialog (TripSummaryCardComponent.kt:309)");
            }
            if (disclaimer != null && (listM208261a = disclaimer.m208261a()) != null) {
                if (!listM208261a.isEmpty()) {
                    String str = (String) CollectionsKt.m123361v0(disclaimer.m208261a());
                    EnumC46643c enumC46643c = EnumC46643c.f187443d;
                    EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr = {new EGDSDialogButtonAttributes(m204767e0(disclaimer), false, function0)};
                    interfaceC3048aMo12172C.mo12271u(1119999958);
                    boolean z14 = (i15 & 112) == 32;
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function0() { // from class: rh2.t
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C65465w.m204734C(function0);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C18450q.m46268e(str, enumC46643c, eGDSDialogButtonAttributesArr, (Function0) objMo12199O, interfaceC3048aMo12172C, (EGDSDialogButtonAttributes.f187439d << 6) | 48);
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rh2.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C65465w.m204735D(disclaimer, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: C */
    public static final Unit m204734C(Function0 function0) {
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m204735D(DisplayPriceWithTrigger.Disclaimer disclaimer, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m204733B(disclaimer, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final void m204736E(final PriceDisplayMessageWithTrigger.LineItem lineItem, final PriceDisplayMessageWithTrigger.LineItem lineItem2, final AbstractC52073a abstractC52073a, final AbstractC52073a abstractC52073a2, final EnumC52075c enumC52075c, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        EnumC52075c enumC52075c2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(898752077);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(lineItem) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(lineItem2) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(abstractC52073a) : interfaceC3048aMo12172C.mo12203Q(abstractC52073a) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= (i14 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(abstractC52073a2) : interfaceC3048aMo12172C.mo12203Q(abstractC52073a2) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            enumC52075c2 = enumC52075c;
            i15 |= interfaceC3048aMo12172C.mo12268t(enumC52075c2) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            enumC52075c2 = enumC52075c;
        }
        int i16 = i15;
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(898752077, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.tripSummaryContent.PriceDisplayColumn (TripSummaryCardComponent.kt:219)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "priceDisplayRow");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12807j(), interfaceC3048aMo12172C, 48);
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
            DisplayPriceWithTrigger displayPriceWithTrigger = lineItem != null ? lineItem.getDisplayPriceWithTrigger() : null;
            interfaceC3048aMo12172C.mo12271u(-643174817);
            if (displayPriceWithTrigger != null) {
                int i17 = i16 >> 6;
                m204742K(displayPriceWithTrigger, abstractC52073a2, enumC52075c2, interfaceC3048aMo12172C, (AbstractC52073a.f208120e << 3) | (i17 & 112) | (i17 & 896), 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            DisplayPriceWithTrigger displayPriceWithTrigger2 = lineItem2 != null ? lineItem2.getDisplayPriceWithTrigger() : null;
            interfaceC3048aMo12172C.mo12271u(-643167640);
            if (displayPriceWithTrigger2 != null) {
                m204785v(displayPriceWithTrigger2.getPrice().getFormatted(), abstractC52073a, "leadPriceDisplay", null, displayPriceWithTrigger2.getPrice().getAccessibilityLabel(), interfaceC3048aMo12172C, (AbstractC52073a.f208120e << 3) | 384 | ((i16 >> 3) & 112), 8);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rh2.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C65465w.m204737F(lineItem, lineItem2, abstractC52073a, abstractC52073a2, enumC52075c, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: F */
    public static final Unit m204737F(PriceDisplayMessageWithTrigger.LineItem lineItem, PriceDisplayMessageWithTrigger.LineItem lineItem2, AbstractC52073a abstractC52073a, AbstractC52073a abstractC52073a2, EnumC52075c enumC52075c, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m204736E(lineItem, lineItem2, abstractC52073a, abstractC52073a2, enumC52075c, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f1  */
    /* renamed from: G */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m204738G(final java.util.List<p497oy.LodgingEnrichedMessage> r18, final md3.AbstractC52073a r19, androidx.compose.p019ui.Modifier r20, java.lang.String r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 446
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: rh2.C65465w.m204738G(java.util.List, md3.a, androidx.compose.ui.Modifier, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: H */
    public static final Unit m204739H(List list, AbstractC52073a abstractC52073a, Modifier modifier, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m204738G(list, abstractC52073a, modifier, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final CharSequence m204740I(LodgingEnrichedMessage it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getValue();
    }

    /* renamed from: J */
    public static final Unit m204741J(List list, AbstractC52073a abstractC52073a, Modifier modifier, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m204738G(list, abstractC52073a, modifier, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:150:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b9  */
    /* JADX WARN: Type inference failed for: r0v22, types: [androidx.compose.ui.Modifier] */
    /* renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m204742K(final p587rx.DisplayPriceWithTrigger r21, md3.AbstractC52073a r22, md3.EnumC52075c r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 762
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: rh2.C65465w.m204742K(rx.g8, md3.a, md3.c, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: L */
    public static final Unit m204743L(DisplayPriceWithTrigger displayPriceWithTrigger, AbstractC52073a abstractC52073a, EnumC52075c enumC52075c, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m204742K(displayPriceWithTrigger, abstractC52073a, enumC52075c, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m204744M(DisplayPriceWithTrigger displayPriceWithTrigger, AbstractC52073a abstractC52073a, EnumC52075c enumC52075c, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m204742K(displayPriceWithTrigger, abstractC52073a, enumC52075c, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final boolean m204745N(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: O */
    public static final void m204746O(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: P */
    public static final Unit m204747P(InterfaceC53449i1 interfaceC53449i1) {
        m204746O(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final Unit m204748Q(InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics, InterfaceC53449i1 interfaceC53449i1) {
        C68042r.m213549l(interfaceC74590v, clientSideAnalytics);
        m204746O(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final Unit m204749R(DisplayPriceWithTrigger displayPriceWithTrigger, AbstractC52073a abstractC52073a, EnumC52075c enumC52075c, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m204742K(displayPriceWithTrigger, abstractC52073a, enumC52075c, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /* renamed from: S */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m204750S(final rh2.TripSummaryCardData r23, androidx.compose.p019ui.Modifier r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 215
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: rh2.C65465w.m204750S(rh2.x, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: T */
    public static final Unit m204751T(TripSummaryCardData tripSummaryCardData, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m204750S(tripSummaryCardData, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final void m204752U(@NotNull final TripSummaryContent.Header header, @NotNull final List<TripSummaryContent.Summary> summary, @NotNull final TripSummaryContent.Price price, Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(summary, "summary");
        Intrinsics.checkNotNullParameter(price, "price");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1329464708);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(header) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(summary) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(price) ? 256 : 128;
        }
        int i17 = i15 & 8;
        if (i17 != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            modifier2 = modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1329464708, i16, -1, "com.eg.shareduicomponents.lodging.propertydetails.tripSummaryContent.TripSummaryCardComponent (TripSummaryCardComponent.kt:59)");
            }
            List<PropertyPriceOnPropertyOffers.DisplayMessage> listM222375a = price.getPropertyPriceOnPropertyOffers().m222375a();
            if (listM222375a == null || listM222375a.isEmpty()) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rh2.v
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C65465w.m204753V(header, summary, price, modifier2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            m204750S(m204769f0(header, summary, price), modifier2, interfaceC3048aMo12172C, (i16 >> 6) & 112, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: rh2.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C65465w.m204754W(header, summary, price, modifier2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: V */
    public static final Unit m204753V(TripSummaryContent.Header header, List list, TripSummaryContent.Price price, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m204752U(header, list, price, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: W */
    public static final Unit m204754W(TripSummaryContent.Header header, List list, TripSummaryContent.Price price, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m204752U(header, list, price, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: X */
    public static final void m204755X(final TripSummaryCardData tripSummaryCardData, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(564239394);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripSummaryCardData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(564239394, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.tripSummaryContent.TripSummaryContent (TripSummaryCardComponent.kt:88)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7350m(C2043r1.m7573h(companion, 0.0f, 1, null), C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 2, null), "tripSummaryContent");
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7424e(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 6);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            m204757Z(tripSummaryCardData.getHeaderText(), tripSummaryCardData.m204793c(), C2043r1.m7572g(C3519q2.m15206a(companion, "tripSummaryInfoSection"), 0.4f), interfaceC3048aMo12172C, 384, 0);
            m204761b0(tripSummaryCardData.getPriceData(), C3519q2.m15206a(companion, "tripSummaryPriceSection"), null, null, null, null, interfaceC3048aMo12172C, 48, 60);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rh2.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C65465w.m204756Y(tripSummaryCardData, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: Y */
    public static final Unit m204756Y(TripSummaryCardData tripSummaryCardData, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m204755X(tripSummaryCardData, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:91:? A[RETURN, SYNTHETIC] */
    /* renamed from: Z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m204757Z(final java.lang.String r20, final java.util.List<ni2.LodgingEnrichedMessageData> r21, androidx.compose.p019ui.Modifier r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 558
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: rh2.C65465w.m204757Z(java.lang.String, java.util.List, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: a0 */
    public static final Unit m204759a0(String str, List list, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m204757Z(str, list, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:137:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0122  */
    /* renamed from: b0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m204761b0(final rh2.PriceData r23, androidx.compose.p019ui.Modifier r24, md3.AbstractC52073a r25, md3.AbstractC52073a r26, md3.AbstractC52073a r27, md3.EnumC52075c r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) {
        /*
            Method dump skipped, instructions count: 618
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: rh2.C65465w.m204761b0(rh2.a, androidx.compose.ui.Modifier, md3.a, md3.a, md3.a, md3.c, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: c0 */
    public static final Unit m204763c0(PriceData priceData, Modifier modifier, AbstractC52073a abstractC52073a, AbstractC52073a abstractC52073a2, AbstractC52073a abstractC52073a3, EnumC52075c enumC52075c, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m204761b0(priceData, modifier, abstractC52073a, abstractC52073a2, abstractC52073a3, enumC52075c, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: e0 */
    public static final String m204767e0(@NotNull DisplayPriceWithTrigger.Disclaimer disclaimer) {
        UiTertiaryButtonFragment uiTertiaryButtonFragment;
        UiTertiaryButtonFragment.OnEGDSButton onEGDSButton;
        EgdsButtonFragment egdsButtonFragment;
        Intrinsics.checkNotNullParameter(disclaimer, "<this>");
        DisplayPriceWithTrigger.TertiaryUIButton tertiaryUIButton = disclaimer.getTertiaryUIButton();
        String primary = (tertiaryUIButton == null || (uiTertiaryButtonFragment = tertiaryUIButton.getUiTertiaryButtonFragment()) == null || (onEGDSButton = uiTertiaryButtonFragment.getOnEGDSButton()) == null || (egdsButtonFragment = onEGDSButton.getEgdsButtonFragment()) == null) ? null : egdsButtonFragment.getPrimary();
        return primary == null ? "" : primary;
    }

    /* renamed from: f0 */
    public static final TripSummaryCardData m204769f0(TripSummaryContent.Header header, List<TripSummaryContent.Summary> list, TripSummaryContent.Price price) {
        Collection collectionM123527n;
        Object obj;
        Object next;
        Object next2;
        List listM123527n;
        List<PropertyPriceOnPropertyOffers.DisplayMessage> listM222375a = price.getPropertyPriceOnPropertyOffers().m222375a();
        if (listM222375a != null) {
            collectionM123527n = new ArrayList();
            Iterator<T> it = listM222375a.iterator();
            while (it.hasNext()) {
                C41068k.m123544E(collectionM123527n, ((PropertyPriceOnPropertyOffers.DisplayMessage) it.next()).getPriceDisplayMessageWithTrigger().m208503a());
            }
        } else {
            collectionM123527n = C41063f.m123527n();
        }
        String text = header.getLodgingHeader().getText();
        List<TripSummaryContent.Summary> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it4 = list2.iterator();
        while (it4.hasNext()) {
            arrayList.add(C55186f.m171760d(((TripSummaryContent.Summary) it4.next()).getLodgingEnrichedMessage(), null, null, 0, null, 15, null));
        }
        Collection collection = collectionM123527n;
        Iterator it5 = collection.iterator();
        while (true) {
            obj = null;
            if (!it5.hasNext()) {
                next = null;
                break;
            }
            next = it5.next();
            DisplayPriceWithTrigger displayPriceWithTrigger = ((PriceDisplayMessageWithTrigger.LineItem) next).getDisplayPriceWithTrigger();
            if (Intrinsics.m123810e(displayPriceWithTrigger != null ? displayPriceWithTrigger.getRole() : null, "LEAD")) {
                break;
            }
        }
        PriceDisplayMessageWithTrigger.LineItem lineItem = (PriceDisplayMessageWithTrigger.LineItem) next;
        Iterator it6 = collection.iterator();
        while (true) {
            if (!it6.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it6.next();
            DisplayPriceWithTrigger displayPriceWithTrigger2 = ((PriceDisplayMessageWithTrigger.LineItem) next2).getDisplayPriceWithTrigger();
            if (Intrinsics.m123810e(displayPriceWithTrigger2 != null ? displayPriceWithTrigger2.getRole() : null, "STRIKEOUT")) {
                break;
            }
        }
        PriceDisplayMessageWithTrigger.LineItem lineItem2 = (PriceDisplayMessageWithTrigger.LineItem) next2;
        Iterator it7 = collection.iterator();
        while (true) {
            if (!it7.hasNext()) {
                break;
            }
            Object next3 = it7.next();
            DisplayPriceWithTrigger displayPriceWithTrigger3 = ((PriceDisplayMessageWithTrigger.LineItem) next3).getDisplayPriceWithTrigger();
            if (Intrinsics.m123810e(displayPriceWithTrigger3 != null ? displayPriceWithTrigger3.getRole() : null, "INFORMATIVE")) {
                obj = next3;
                break;
            }
        }
        PriceDisplayMessageWithTrigger.LineItem lineItem3 = (PriceDisplayMessageWithTrigger.LineItem) obj;
        List<PropertyPriceOnPropertyOffers.PriceMessaging> listM222379e = price.getPropertyPriceOnPropertyOffers().m222379e();
        if (listM222379e != null) {
            List<PropertyPriceOnPropertyOffers.PriceMessaging> list3 = listM222379e;
            listM123527n = new ArrayList(C41064g.m123540y(list3, 10));
            Iterator<T> it8 = list3.iterator();
            while (it8.hasNext()) {
                listM123527n.add(((PropertyPriceOnPropertyOffers.PriceMessaging) it8.next()).getLodgingEnrichedMessage());
            }
        } else {
            listM123527n = C41063f.m123527n();
        }
        return new TripSummaryCardData(text, arrayList, new PriceData(lineItem, lineItem2, lineItem3, listM123527n));
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:91:? A[RETURN, SYNTHETIC] */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m204785v(final java.lang.String r14, final md3.AbstractC52073a r15, final java.lang.String r16, androidx.compose.p019ui.Modifier r17, java.lang.String r18, androidx.compose.runtime.InterfaceC3048a r19, final int r20, final int r21) {
        /*
            Method dump skipped, instructions count: 296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: rh2.C65465w.m204785v(java.lang.String, md3.a, java.lang.String, androidx.compose.ui.Modifier, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: w */
    public static final Unit m204786w(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        if (str == null) {
            str = "";
        }
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m204787x(String str, AbstractC52073a abstractC52073a, String str2, Modifier modifier, String str3, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m204785v(str, abstractC52073a, str2, modifier, str3, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final void m204788y(final LodgingEnrichedMessage lodgingEnrichedMessage, final AbstractC52073a abstractC52073a, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final AbstractC52073a abstractC52073a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1914529505);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(lodgingEnrichedMessage) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(abstractC52073a) : interfaceC3048aMo12172C.mo12203Q(abstractC52073a) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            abstractC52073a2 = abstractC52073a;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1914529505, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.tripSummaryContent.InformationPriceSection (TripSummaryCardComponent.kt:201)");
            }
            if (lodgingEnrichedMessage == null || StringsKt.m130339n0(lodgingEnrichedMessage.getValue())) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rh2.h
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C65465w.m204789z(lodgingEnrichedMessage, abstractC52073a, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            abstractC52073a2 = abstractC52073a;
            m204785v(lodgingEnrichedMessage.getValue(), abstractC52073a2, "informativePriceMessage", null, lodgingEnrichedMessage.getAccessibilityLabel(), interfaceC3048aMo12172C, (AbstractC52073a.f208120e << 3) | 384 | (i15 & 112), 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: rh2.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C65465w.m204732A(lodgingEnrichedMessage, abstractC52073a2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: z */
    public static final Unit m204789z(LodgingEnrichedMessage lodgingEnrichedMessage, AbstractC52073a abstractC52073a, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m204788y(lodgingEnrichedMessage, abstractC52073a, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
