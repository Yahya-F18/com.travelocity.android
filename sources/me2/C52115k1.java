package me2;

import af2.C0801u0;
import af2.GuestRatingSection;
import android.content.Context;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1997d0;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.foundation.layout.InterfaceC2022k0;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd2.AbstractC7918j1;
import cd2.LodgingCardData;
import com.expedia.analytics.clickstream.ClickstreamConstants;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.p063eg.shareduicomponents.lodging.C9324R;
import com.p063eg.shareduicomponents.pricesummary.C9373h3;
import com.p063eg.shareduicomponents.pricesummary.C9424t1;
import com.p063eg.shareduicomponents.pricesummary.EnumC9416r1;
import com.p063eg.shareduicomponents.pricesummary.EnumC9432v1;
import com.p063eg.shareduicomponents.pricesummary.EnumC9444y1;
import com.p063eg.shareduicomponents.pricesummary.PriceSummaryV2Config;
import du3.C23268a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kb2.TripsSaveItemVM;
import ke.ClientSideAnalytics;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.vr0;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import me2.C52115k1;
import ne2.C54989a;
import org.jetbrains.annotations.NotNull;
import p214em.ShoppingProductContent;
import p214em.ShoppingProductContentItem;
import p396l2.C42759h;
import p497oy.LodgingPriceSection;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pz2.InterfaceC61717d;
import rz2.C66903q;
import s72.C68042r;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68177b;
import sb3.EnumC68178c;
import sb3.EnumC68180e;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import xv3.InterfaceC84103o0;
import za2.C86982b;

/* compiled from: QuickPreviewStickyFooter.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aÑ\u0001\u0010\u0018\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042#\b\u0002\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u00062!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\n0\u00062!\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\n0\u00062\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u000f2#\b\u0002\u0010\u0017\u001a\u001d\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\n0\u0006H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a@\u0010\u001b\u001a\u00020\n*\u00020\u001a2\u0006\u0010\u0003\u001a\u00020\u00022#\b\u0002\u0010\u0017\u001a\u001d\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\n0\u0006H\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001aF\u0010\u001d\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022#\b\u0002\u0010\u0017\u001a\u001d\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\n0\u0006H\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001aF\u0010\u001f\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022#\b\u0002\u0010\u0017\u001a\u001d\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\n0\u0006H\u0003¢\u0006\u0004\b\u001f\u0010\u001e\u001ac\u0010!\u001a\u00020\n*\u00020\u001a2\u0006\u0010\u0003\u001a\u00020\u00022#\b\u0002\u0010\u0017\u001a\u001d\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\n0\u00062!\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110 ¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\n0\u0006H\u0003¢\u0006\u0004\b!\u0010\"\u001a)\u0010%\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\u00152\b\b\u0002\u0010$\u001a\u00020\u000fH\u0007¢\u0006\u0004\b%\u0010&\u001a<\u0010)\u001a\u00020\n2\u0006\u0010(\u001a\u00020'2#\b\u0002\u0010\u0017\u001a\u001d\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\n0\u0006H\u0007¢\u0006\u0004\b)\u0010*\u001a#\u0010-\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010,\u001a\u0004\u0018\u00010+H\u0001¢\u0006\u0004\b-\u0010.\u001a\u0017\u0010/\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0004H\u0007¢\u0006\u0004\b/\u00100\u001a!\u00102\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u000201H\u0003¢\u0006\u0004\b2\u00103¨\u00064"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lcd2/k;", "data", "Lem/x0;", "productHighlights", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "lodgingCardData", "", "onSeeFullDetailsClick", "Lcd2/j1$l0;", "interaction", "onSaveTripItem", "", "isLoading", "onSaveItemLoading", "Lpz2/d;", "ugcSentimentExperiment", "keepBottomSpace", "", "actionId", "onClick", "M", "(Landroidx/compose/ui/Modifier;Lcd2/k;Lem/x0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lpz2/d;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/foundation/layout/q;", "W", "(Landroidx/compose/foundation/layout/q;Lcd2/k;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "x", "(Landroidx/compose/ui/Modifier;Lcd2/k;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "S", "Lcd2/j1;", "a0", "(Landroidx/compose/foundation/layout/q;Lcd2/k;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", TextNodeElement.JSON_PROPERTY_TEXT, "isQuickPreviewM3", "C", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;ZLandroidx/compose/runtime/a;II)V", "Laf2/h;", "guestRatingSection", "E", "(Laf2/h;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Loy/v8$q;", "priceSummaryV2", "A", "(Landroidx/compose/ui/Modifier;Loy/v8$q;Landroidx/compose/runtime/a;II)V", "I", "(Lem/x0;Landroidx/compose/runtime/a;I)V", "Lem/i1;", "Q", "(Landroidx/compose/ui/Modifier;Lem/i1;Landroidx/compose/runtime/a;II)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: me2.k1 */
/* loaded from: classes19.dex */
public final class C52115k1 {

    /* compiled from: QuickPreviewStickyFooter.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: me2.k1$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f208493d;

        /* renamed from: e */
        public final /* synthetic */ LodgingPriceSection.PriceSummary f208494e;

        public a(Modifier modifier, LodgingPriceSection.PriceSummary priceSummary) {
            this.f208493d = modifier;
            this.f208494e = priceSummary;
        }

        /* renamed from: h */
        public static final Unit m163882h(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241598D0(semantics, true);
            C77035t.m241600E0(semantics, 1.0f);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m163883g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-659279049, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.quickpreview.QuickPreviewPriceSummary.<anonymous> (QuickPreviewStickyFooter.kt:361)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(this.f208493d, 0.0f, 1, null);
            LodgingPriceSection.PriceSummary priceSummary = this.f208494e;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7573h);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            Modifier.Companion companion2 = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(922476737);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: me2.j1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C52115k1.a.m163882h((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C9373h3.m36873r0(priceSummary, new PriceSummaryV2Config(EnumC9432v1.f46060e, EnumC9444y1.f46095e, false, null, null, false, 60, null), C3519q2.m15206a(C2043r1.m7573h(C77028m.m241498f(companion2, false, (Function1) objMo12199O, 1, null), 0.0f, 1, null), "QuickPreviewStickyFootrePriceSummary"), null, interfaceC3048a, PriceSummaryV2Config.f46072g << 3, 8);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m163883g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: QuickPreviewStickyFooter.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.quickpreview.QuickPreviewStickyFooterKt$QuickPreviewSentimentBadge$1$1", m123675f = "QuickPreviewStickyFooter.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: me2.k1$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f208495d;

        /* renamed from: e */
        public final /* synthetic */ ShoppingProductContent f208496e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f208497f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ShoppingProductContent shoppingProductContent, InterfaceC74590v interfaceC74590v, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f208496e = shoppingProductContent;
            this.f208497f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f208496e, this.f208497f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics;
            ClientSideAnalytics clientSideAnalyticsM272981b;
            C23268a.m68194g();
            if (this.f208495d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            ShoppingProductContent.ImpressionAnalytics impressionAnalytics = this.f208496e.getImpressionAnalytics();
            if (impressionAnalytics != null && (clientSideImpressionEventAnalytics = impressionAnalytics.getClientSideImpressionEventAnalytics()) != null && (clientSideAnalyticsM272981b = C86982b.m272981b(clientSideImpressionEventAnalytics, vr0.f205001h)) != null) {
                C68042r.m213549l(this.f208497f, clientSideAnalyticsM272981b);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: QuickPreviewStickyFooter.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: me2.k1$c */
    public static final class c implements Function3<InterfaceC2022k0, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<ShoppingProductContentItem> f208498d;

        public c(List<ShoppingProductContentItem> list) {
            this.f208498d = list;
        }

        /* renamed from: a */
        public final void m163884a(InterfaceC2022k0 FlowRow, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(690769775, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.quickpreview.QuickPreviewSentimentBadge.<anonymous>.<anonymous> (QuickPreviewStickyFooter.kt:419)");
            }
            Iterator it = CollectionsKt.m123336i1(this.f208498d, 6).iterator();
            while (it.hasNext()) {
                C52115k1.m163837Q(C3519q2.m15206a(Modifier.INSTANCE, "QuickPreviewIndividualSentimentBadge"), (ShoppingProductContentItem) it.next(), interfaceC3048a, (ShoppingProductContentItem.f90178i << 3) | 6, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2022k0 interfaceC2022k0, InterfaceC3048a interfaceC3048a, Integer num) {
            m163884a(interfaceC2022k0, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: QuickPreviewStickyFooter.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: me2.k1$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC61717d f208499d;

        /* renamed from: e */
        public final /* synthetic */ LodgingCardData f208500e;

        /* renamed from: f */
        public final /* synthetic */ Function1<String, Unit> f208501f;

        /* renamed from: g */
        public final /* synthetic */ Function1<AbstractC7918j1.l0, Unit> f208502g;

        /* renamed from: h */
        public final /* synthetic */ Function1<Boolean, Unit> f208503h;

        /* renamed from: i */
        public final /* synthetic */ ShoppingProductContent f208504i;

        /* renamed from: j */
        public final /* synthetic */ Function1<LodgingCardData, Unit> f208505j;

        /* renamed from: k */
        public final /* synthetic */ boolean f208506k;

        /* JADX WARN: Multi-variable type inference failed */
        public d(InterfaceC61717d interfaceC61717d, LodgingCardData lodgingCardData, Function1<? super String, Unit> function1, Function1<? super AbstractC7918j1.l0, Unit> function12, Function1<? super Boolean, Unit> function13, ShoppingProductContent shoppingProductContent, Function1<? super LodgingCardData, Unit> function14, boolean z14) {
            this.f208499d = interfaceC61717d;
            this.f208500e = lodgingCardData;
            this.f208501f = function1;
            this.f208502g = function12;
            this.f208503h = function13;
            this.f208504i = shoppingProductContent;
            this.f208505j = function14;
            this.f208506k = z14;
        }

        /* renamed from: k */
        public static final Unit m163888k(Function1 function1, Function1 function12, AbstractC7918j1 it) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (it instanceof AbstractC7918j1.l0) {
                function1.invoke(it);
            }
            if (it instanceof AbstractC7918j1.k0) {
                function12.invoke(Boolean.valueOf(((AbstractC7918j1.k0) it).getIsLoading()));
            }
            return Unit.f159932a;
        }

        /* renamed from: m */
        public static final Unit m163889m(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241600E0(semantics, 3.0f);
            return Unit.f159932a;
        }

        /* renamed from: n */
        public static final Unit m163890n(Function1 function1, LodgingCardData lodgingCardData) {
            function1.invoke(lodgingCardData);
            return Unit.f159932a;
        }

        /* renamed from: i */
        public final void m163891i(InterfaceC3048a interfaceC3048a, int i14) {
            final LodgingCardData lodgingCardData;
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            if ((i14 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-195510334, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.quickpreview.QuickPreviewStickyFooter.<anonymous> (QuickPreviewStickyFooter.kt:103)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7349l = C1998d1.m7349l(companion, c18518c.m48144E5(interfaceC3048a2, i15), c18518c.m48120B5(interfaceC3048a2, i15));
            InterfaceC61717d interfaceC61717d = this.f208499d;
            LodgingCardData lodgingCardData2 = this.f208500e;
            Function1<String, Unit> function1 = this.f208501f;
            final Function1<AbstractC7918j1.l0, Unit> function12 = this.f208502g;
            final Function1<Boolean, Unit> function13 = this.f208503h;
            ShoppingProductContent shoppingProductContent = this.f208504i;
            final Function1<LodgingCardData, Unit> function14 = this.f208505j;
            boolean z14 = this.f208506k;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a2, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM7349l);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            if (interfaceC61717d.isControl()) {
                lodgingCardData = lodgingCardData2;
                if (lodgingCardData.getMediaSection().getSaveTripItem() != null) {
                    interfaceC3048a2.mo12271u(-1089614015);
                    interfaceC3048a2.mo12271u(241948353);
                    boolean zMo12268t = interfaceC3048a2.mo12268t(function12) | interfaceC3048a2.mo12268t(function13);
                    Object objMo12199O = interfaceC3048a2.mo12199O();
                    if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: me2.l1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C52115k1.d.m163888k(function12, function13, (AbstractC7918j1) obj);
                            }
                        };
                        interfaceC3048a2.mo12187I(objMo12199O);
                    }
                    interfaceC3048a2.mo12262r();
                    C52115k1.m163848a0(c2044s, lodgingCardData, function1, (Function1) objMo12199O, interfaceC3048a2, 6, 0);
                    interfaceC3048a2 = interfaceC3048a2;
                    interfaceC3048a2.mo12262r();
                } else {
                    interfaceC3048a2.mo12271u(-1089296048);
                    C52115k1.m163839S(null, lodgingCardData, function1, interfaceC3048a2, 0, 1);
                    interfaceC3048a2.mo12262r();
                }
            } else {
                interfaceC3048a2.mo12271u(-1089811020);
                lodgingCardData = lodgingCardData2;
                C52115k1.m163843W(c2044s, lodgingCardData, function1, interfaceC3048a2, 6, 0);
                interfaceC3048a2.mo12262r();
            }
            interfaceC3048a2.mo12271u(241959250);
            if (interfaceC61717d.isVariant1() && shoppingProductContent != null) {
                C52115k1.m163829I(shoppingProductContent, interfaceC3048a2, ShoppingProductContent.f90462i);
            }
            interfaceC3048a2.mo12262r();
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48144E5(interfaceC3048a2, i15)), interfaceC3048a2, 0);
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            interfaceC3048a2.mo12271u(241970244);
            Object objMo12199O2 = interfaceC3048a2.mo12199O();
            InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion3.m12453a()) {
                objMo12199O2 = new Function1() { // from class: me2.m1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C52115k1.d.m163889m((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O2);
            }
            interfaceC3048a2.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C77028m.m241498f(modifierM7573h, false, (Function1) objMo12199O2, 1, null), "QuickPreviewStickyFooterCTA");
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Primary(EnumC82438h.f340254h), null, ((Context) interfaceC3048a2.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getResources().getString(C9324R.string.see_details), false, false, false, null, 122, null);
            interfaceC3048a2.mo12271u(241984926);
            boolean zMo12268t2 = interfaceC3048a2.mo12268t(function14) | interfaceC3048a2.mo12268t(lodgingCardData);
            Object objMo12199O3 = interfaceC3048a2.mo12199O();
            if (zMo12268t2 || objMo12199O3 == companion3.m12453a()) {
                objMo12199O3 = new Function0() { // from class: me2.n1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C52115k1.d.m163890n(function14, lodgingCardData);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O3);
            }
            interfaceC3048a2.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O3, modifierM15206a, null, interfaceC3048a, 0, 8);
            interfaceC3048a.mo12271u(241986885);
            if (z14) {
                C2049t1.m7612a(C2043r1.m7574i(companion, C42759h.m134762p(c18518c.m48509y5(interfaceC3048a, i15) + c18518c.m48509y5(interfaceC3048a, i15))), interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m163891i(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: QuickPreviewStickyFooter.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: me2.k1$e */
    public static final class e implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ShoppingProductContentItem.OnShoppingProductContentGraphicsItem f208507d;

        public e(ShoppingProductContentItem.OnShoppingProductContentGraphicsItem onShoppingProductContentGraphicsItem) {
            this.f208507d = onShoppingProductContentGraphicsItem;
        }

        /* renamed from: a */
        public final void m163892a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-998520830, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.quickpreview.SentimentBadge.<anonymous>.<anonymous> (QuickPreviewStickyFooter.kt:445)");
            }
            String text = this.f208507d.getText();
            AbstractC52073a.b bVar = new AbstractC52073a.b(EnumC52076d.f208149f, null, 0, null, 14, null);
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            C18465v0.m46468a(text, bVar, C1998d1.m7349l(companion, c18518c.m48112A5(interfaceC3048a, i15), c18518c.m48517z5(interfaceC3048a, i15)), 0, 0, null, interfaceC3048a, AbstractC52073a.b.f208126f << 3, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m163892a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: QuickPreviewStickyFooter.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: me2.k1$f */
    public static final class f implements Function4<Function0<? extends Unit>, Function2<? super InterfaceC3048a, ? super Integer, ? extends Unit>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC2021k f208508d;

        /* renamed from: e */
        public final /* synthetic */ boolean f208509e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f208510f;

        /* renamed from: g */
        public final /* synthetic */ LodgingCardData f208511g;

        /* renamed from: h */
        public final /* synthetic */ TripsSaveItemVM f208512h;

        public f(InterfaceC2021k interfaceC2021k, boolean z14, InterfaceC74590v interfaceC74590v, LodgingCardData lodgingCardData, TripsSaveItemVM tripsSaveItemVM) {
            this.f208508d = interfaceC2021k;
            this.f208509e = z14;
            this.f208510f = interfaceC74590v;
            this.f208511g = lodgingCardData;
            this.f208512h = tripsSaveItemVM;
        }

        /* renamed from: h */
        public static final Unit m163894h(Function0 function0, boolean z14, InterfaceC74590v interfaceC74590v, LodgingCardData lodgingCardData) {
            function0.invoke();
            if (z14) {
                InterfaceC74590v.a.m234668b(interfaceC74590v, C54989a.f217533a.m171152e(lodgingCardData.getId(), ClickstreamConstants.SEARCH_RESULTS_PAGE), null, 2, null);
            } else {
                InterfaceC74590v.a.m234668b(interfaceC74590v, C54989a.f217533a.m171151d(lodgingCardData.getId(), ClickstreamConstants.SEARCH_RESULTS_PAGE), null, 2, null);
            }
            return Unit.f159932a;
        }

        /* JADX WARN: Removed duplicated region for block: B:54:0x017c A[PHI: r7
  0x017c: PHI (r7v9 java.lang.String) = (r7v5 java.lang.String), (r7v10 java.lang.String) binds: [B:59:0x018a, B:52:0x0179] A[DONT_GENERATE, DONT_INLINE]] */
        /* renamed from: g */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void m163895g(final kotlin.jvm.functions.Function0<kotlin.Unit> r22, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r23, androidx.compose.runtime.InterfaceC3048a r24, int r25) {
            /*
                Method dump skipped, instructions count: 422
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: me2.C52115k1.f.m163895g(kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int):void");
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Function0<? extends Unit> function0, Function2<? super InterfaceC3048a, ? super Integer, ? extends Unit> function2, InterfaceC3048a interfaceC3048a, Integer num) {
            m163895g(function0, function2, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final void m163821A(final Modifier modifier, final LodgingPriceSection.PriceSummary priceSummary, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1311796855);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(priceSummary) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1311796855, i16, -1, "com.eg.shareduicomponents.lodging.propertyListing.quickpreview.QuickPreviewPriceSummary (QuickPreviewStickyFooter.kt:359)");
            }
            C53482q.m167585a(C9424t1.m36908c().m167645d(EnumC9416r1.f46006e), C76975c.m241308e(-659279049, true, new a(modifier, priceSummary), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, C53504v1.f214261i | 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: me2.a1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C52115k1.m163822B(modifier, priceSummary, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: B */
    public static final Unit m163822B(Modifier modifier, LodgingPriceSection.PriceSummary priceSummary, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m163821A(modifier, priceSummary, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /* renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m163823C(@org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r20, @org.jetbrains.annotations.NotNull final java.lang.String r21, boolean r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 237
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: me2.C52115k1.m163823C(androidx.compose.ui.Modifier, java.lang.String, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: D */
    public static final Unit m163824D(Modifier modifier, String str, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m163823C(modifier, str, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final void m163825E(@NotNull GuestRatingSection guestRatingSection, final Function1<? super String, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final GuestRatingSection guestRatingSection2;
        Intrinsics.checkNotNullParameter(guestRatingSection, "guestRatingSection");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(6807976);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(guestRatingSection) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            guestRatingSection2 = guestRatingSection;
        } else {
            if (i17 != 0) {
                interfaceC3048aMo12172C.mo12271u(-352902692);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: me2.w0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C52115k1.m163826F((String) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function1 = (Function1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            }
            Function1<? super String, Unit> function12 = function1;
            if (C3049b.m12463J()) {
                C3049b.m12472S(6807976, i16, -1, "com.eg.shareduicomponents.lodging.propertyListing.quickpreview.QuickPreviewRating (QuickPreviewStickyFooter.kt:334)");
            }
            Modifier modifierM7563G = C2043r1.m7563G(Modifier.INSTANCE, null, false, 3, null);
            interfaceC3048aMo12172C.mo12271u(-352899465);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: me2.y0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C52115k1.m163827G((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM7563G, false, (Function1) objMo12199O2, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241498f);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            guestRatingSection2 = guestRatingSection;
            C0801u0.m2594s(guestRatingSection2, null, C0801u0.m2575N(false, interfaceC3048aMo12172C, 6, 0), true, true, function12, interfaceC3048aMo12172C, (i16 & 14) | 27648 | ((i16 << 12) & 458752), 2);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            function1 = function12;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: me2.z0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C52115k1.m163828H(guestRatingSection2, function1, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: F */
    public static final Unit m163826F(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m163827G(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241598D0(semantics, true);
        C77035t.m241600E0(semantics, 0.0f);
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m163828H(GuestRatingSection guestRatingSection, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m163825E(guestRatingSection, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final void m163829I(@NotNull final ShoppingProductContent data, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        C18518c c18518c;
        int i16;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1332050282);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(data) : interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1332050282, i15, -1, "com.eg.shareduicomponents.lodging.propertyListing.quickpreview.QuickPreviewSentimentBadge (QuickPreviewStickyFooter.kt:385)");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            ShoppingProductContent.ImpressionAnalytics impressionAnalytics = data.getImpressionAnalytics();
            interfaceC3048aMo12172C.mo12271u(466380467);
            boolean zMo12203Q = ((i15 & 14) == 4 || ((i15 & 8) != 0 && interfaceC3048aMo12172C.mo12203Q(data))) | interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new b(data, tracking, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(impressionAnalytics, (Function2) objMo12199O, interfaceC3048aMo12172C, ShoppingProductContent.ImpressionAnalytics.f90470c);
            List<ShoppingProductContent.Item> listM74776d = data.m74776d();
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listM74776d, 10));
            Iterator<T> it = listM74776d.iterator();
            while (it.hasNext()) {
                arrayList.add(((ShoppingProductContent.Item) it.next()).getShoppingProductContentItem());
            }
            if (arrayList.isEmpty()) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: me2.c1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C52115k1.m163830J(data, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7563G = C2043r1.m7563G(companion, null, false, 3, null);
            interfaceC3048aMo12172C.mo12271u(466393710);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: me2.d1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C52115k1.m163831K((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C77028m.m241498f(modifierM7563G, false, (Function1) objMo12199O2, 1, null), "QuickPreviewUGCSentimentBadges");
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C18518c c18518c2 = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c2.m48517z5(interfaceC3048aMo12172C, i17)), interfaceC3048aMo12172C, 0);
            ShoppingProductContent.Header header = data.getHeader();
            interfaceC3048aMo12172C.mo12271u(-1140815040);
            if (header == null) {
                c18518c = c18518c2;
                i16 = i17;
            } else {
                c18518c = c18518c2;
                i16 = i17;
                C18465v0.m46468a(header.getShoppingProductHeader().getText(), new AbstractC52073a.b(EnumC52076d.f208150g, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 3, 60);
                C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48112A5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            C1997d0.m7318a(null, c2008g.m7434o(c18518c.m48112A5(interfaceC3048aMo12172C, i16)), c2008g.m7434o(c18518c.m48112A5(interfaceC3048aMo12172C, i16)), 0, 0, null, C76975c.m241308e(690769775, true, new c(arrayList), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1572864, 57);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: me2.e1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C52115k1.m163832L(data, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: J */
    public static final Unit m163830J(ShoppingProductContent shoppingProductContent, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m163829I(shoppingProductContent, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m163831K(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241598D0(semantics, true);
        C77035t.m241600E0(semantics, 2.0f);
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final Unit m163832L(ShoppingProductContent shoppingProductContent, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m163829I(shoppingProductContent, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:148:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x010c  */
    /* renamed from: M */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m163833M(androidx.compose.p019ui.Modifier r24, @org.jetbrains.annotations.NotNull final cd2.LodgingCardData r25, p214em.ShoppingProductContent r26, kotlin.jvm.functions.Function1<? super cd2.LodgingCardData, kotlin.Unit> r27, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super cd2.AbstractC7918j1.l0, kotlin.Unit> r28, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r29, pz2.InterfaceC61717d r30, boolean r31, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r32, androidx.compose.runtime.InterfaceC3048a r33, final int r34, final int r35) {
        /*
            Method dump skipped, instructions count: 639
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: me2.C52115k1.m163833M(androidx.compose.ui.Modifier, cd2.k, em.x0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, pz2.d, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: N */
    public static final Unit m163834N(LodgingCardData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final Unit m163835O(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m163836P(Modifier modifier, LodgingCardData lodgingCardData, ShoppingProductContent shoppingProductContent, Function1 function1, Function1 function12, Function1 function13, InterfaceC61717d interfaceC61717d, boolean z14, Function1 function14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m163833M(modifier, lodgingCardData, shoppingProductContent, function1, function12, function13, interfaceC61717d, z14, function14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final void m163837Q(Modifier modifier, final ShoppingProductContentItem shoppingProductContentItem, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        final Modifier modifier2;
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(786707251);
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
            i16 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(shoppingProductContentItem) : interfaceC3048aMo12172C.mo12203Q(shoppingProductContentItem) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            Modifier modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(786707251, i16, -1, "com.eg.shareduicomponents.lodging.propertyListing.quickpreview.SentimentBadge (QuickPreviewStickyFooter.kt:430)");
            }
            ShoppingProductContentItem.OnShoppingProductContentGraphicsItem onShoppingProductContentGraphicsItem = shoppingProductContentItem.getOnShoppingProductContentGraphicsItem();
            if (onShoppingProductContentGraphicsItem != null) {
                EnumC68177b enumC68177b = EnumC68177b.f272714f;
                C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(false, EnumC68180e.f272738d, C76975c.m241308e(-998520830, true, new e(onShoppingProductContentGraphicsItem), interfaceC3048aMo12172C, 54)), enumC68177b, null, null, EnumC68178c.f272727d, false, false, 108, null), C1882e.m6777c(modifier3, enumC68177b.m213910b(interfaceC3048aMo12172C, 6), C2329e.m8720d(C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b))), null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i, 4);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: me2.t0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C52115k1.m163838R(modifier2, shoppingProductContentItem, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: R */
    public static final Unit m163838R(Modifier modifier, ShoppingProductContentItem shoppingProductContentItem, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m163837Q(modifier, shoppingProductContentItem, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0249  */
    /* renamed from: S */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m163839S(androidx.compose.p019ui.Modifier r21, cd2.LodgingCardData r22, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 597
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: me2.C52115k1.m163839S(androidx.compose.ui.Modifier, cd2.k, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: T */
    public static final Unit m163840T(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final Unit m163841U(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241675z(semantics);
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final Unit m163842V(Modifier modifier, LodgingCardData lodgingCardData, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m163839S(modifier, lodgingCardData, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: W */
    public static final void m163843W(final InterfaceC2039q interfaceC2039q, final LodgingCardData lodgingCardData, Function1<? super String, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final Function1<? super String, Unit> function12;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1391485457);
        if ((i15 & 1) != 0) {
            i16 = i14 | 48;
        } else if ((i14 & 48) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(lodgingCardData) ? 32 : 16) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i16 & 145) == 144 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function12 = function1;
        } else {
            if (i17 != 0) {
                interfaceC3048aMo12172C.mo12271u(1809891739);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: me2.p0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C52115k1.m163844X((String) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function1 = (Function1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1391485457, i16, -1, "com.eg.shareduicomponents.lodging.propertyListing.quickpreview.StickyFooterContentM3 (QuickPreviewStickyFooter.kt:157)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(1809894602);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: me2.q0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C52115k1.m163845Y((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(companion, false, (Function1) objMo12199O2, 1, null);
            String propertyName = lodgingCardData.getPropertyName();
            if (propertyName == null) {
                propertyName = "";
            }
            m163823C(modifierM241498f, propertyName, true, interfaceC3048aMo12172C, 384, 0);
            C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            Function1<? super String, Unit> function13 = function1;
            m163878x(null, lodgingCardData, function13, interfaceC3048aMo12172C, i16 & 1008, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            function12 = function13;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: me2.r0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C52115k1.m163846Z(interfaceC2039q, lodgingCardData, function12, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: X */
    public static final Unit m163844X(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: Y */
    public static final Unit m163845Y(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241675z(semantics);
        return Unit.f159932a;
    }

    /* renamed from: Z */
    public static final Unit m163846Z(InterfaceC2039q interfaceC2039q, LodgingCardData lodgingCardData, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m163843W(interfaceC2039q, lodgingCardData, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
    /* renamed from: a0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m163848a0(final androidx.compose.foundation.layout.InterfaceC2039q r23, final cd2.LodgingCardData r24, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r25, final kotlin.jvm.functions.Function1<? super cd2.AbstractC7918j1, kotlin.Unit> r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 680
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: me2.C52115k1.m163848a0(androidx.compose.foundation.layout.q, cd2.k, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: b0 */
    public static final Unit m163850b0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: c0 */
    public static final Unit m163852c0(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241675z(semantics);
        return Unit.f159932a;
    }

    /* renamed from: d0 */
    public static final Unit m163854d0(InterfaceC2039q interfaceC2039q, LodgingCardData lodgingCardData, Function1 function1, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m163848a0(interfaceC2039q, lodgingCardData, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:99:? A[RETURN, SYNTHETIC] */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m163878x(androidx.compose.p019ui.Modifier r22, cd2.LodgingCardData r23, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 560
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: me2.C52115k1.m163878x(androidx.compose.ui.Modifier, cd2.k, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: y */
    public static final Unit m163879y(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m163880z(Modifier modifier, LodgingCardData lodgingCardData, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m163878x(modifier, lodgingCardData, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
