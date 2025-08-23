package fd2;

import ad2.C0671d;
import af2.C0801u0;
import af2.GuestRatingSection;
import af2.SummarySection;
import android.content.res.Resources;
import android.net.Uri;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd2.AbstractC7918j1;
import cd2.AbstractC7937n1;
import cd2.C7888d1;
import cd2.C7951r;
import cd2.CardLinkData;
import cd2.FlexDateData;
import cd2.LodgingCardData;
import cd2.Resource;
import com.expedia.flights.shared.FlightsConstants;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.p063eg.shareduicomponents.lodging.C9324R;
import com.p063eg.shareduicomponents.pricesummary.AbstractC9428u1;
import com.p063eg.shareduicomponents.pricesummary.C9373h3;
import com.p063eg.shareduicomponents.pricesummary.EnumC9432v1;
import com.p063eg.shareduicomponents.pricesummary.EnumC9444y1;
import com.p063eg.shareduicomponents.pricesummary.PriceSummaryData;
import com.p063eg.shareduicomponents.pricesummary.PriceSummaryV2Config;
import du3.C23268a;
import ed2.C24598f;
import fe2.LodgingPriceSectionData;
import ge.EgdsStandardBadge;
import ie2.C34177b;
import java.util.Iterator;
import java.util.List;
import ke.ClickStreamEventFragment;
import ke.UisPrimeClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53473n2;
import kotlin.C53512x1;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ld3.C43635d;
import ld3.EnumC43634c;
import md0.xa3;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p307i2.C33529t;
import p396l2.C42759h;
import p396l2.C42769r;
import p497oy.LodgingCard;
import p497oy.LodgingPriceSection;
import p607t1.C71330i;
import p654uv.ShoppingListingContainer;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62201c;
import qd2.ImageMediaItem;
import ql2.C62638s;
import qr1.C62959d;
import qr1.C62963h;
import rz2.C66903q;
import tc2.C72095a;
import tc2.C72096b;
import te2.ShoppingButtonData;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import ue2.C75571p;
import ue2.ContainerHeadingData;
import vj0.InterfaceC77835d;
import vq1.C78233p;
import vq1.ComposableSize;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;
import xv3.InterfaceC84103o0;
import zl2.C87986d;

/* compiled from: LodgingPropertiesCarousel.kt */
@Metadata(m122959d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001ar\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2!\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00130\u000eH\u0001¢\u0006\u0004\b\u0014\u0010\u0015\u001a/\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0001¢\u0006\u0004\b\u001a\u0010\u001b\u001a!\u0010\u001e\u001a\u00020\u00132\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0019\u001a\u00020\u0018H\u0001¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u001d\u0010$\u001a\u0004\u0018\u00010#*\u00020 2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b$\u0010%\u001at\u0010-\u001a\u00020\u00132\f\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010*\u001a\u0004\u0018\u00010)2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010,\u001a\u00020+2\u0006\u0010\u000b\u001a\u00020\n2!\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00130\u000eH\u0001¢\u0006\u0004\b-\u0010.\u001an\u00104\u001a\u00020\u00132\u0006\u00100\u001a\u00020/2\u0006\u00101\u001a\u00020\u00062\u0006\u00102\u001a\u00020\u00062\n\b\u0002\u0010*\u001a\u0004\u0018\u00010)2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u00103\u001a\u00020+2\u0006\u0010\u0005\u001a\u00020\u00042!\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00130\u000eH\u0001¢\u0006\u0004\b4\u00105\u001a'\u00106\u001a\u00020\u00132\u0006\u00100\u001a\u00020/2\u0006\u00103\u001a\u00020+2\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b6\u00107\u001a\u001f\u00109\u001a\u0002082\u0006\u00101\u001a\u00020\u00062\u0006\u00102\u001a\u00020\u0006H\u0003¢\u0006\u0004\b9\u0010:\u001a1\u0010<\u001a\u00020\u00002\u0006\u00100\u001a\u00020/2\u0006\u0010;\u001a\u0002082\b\u0010*\u001a\u0004\u0018\u00010)2\u0006\u00101\u001a\u00020\u0006H\u0003¢\u0006\u0004\b<\u0010=\u001a/\u0010?\u001a\u00020\u00132\u0006\u00100\u001a\u00020/2\u0006\u00103\u001a\u00020+2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010>\u001a\u00020\u0006H\u0001¢\u0006\u0004\b?\u0010@\u001ab\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00130D2\u0006\u00100\u001a\u00020/2\b\u0010A\u001a\u0004\u0018\u00010)2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u00101\u001a\u00020\u00062!\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00130\u000e2\u0006\u0010C\u001a\u00020BH\u0003¢\u0006\u0004\bE\u0010F\u001a'\u0010G\u001a\u00020\u000f2\u0006\u0010C\u001a\u00020B2\u0006\u00100\u001a\u00020/2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\bG\u0010H\u001a\u001f\u0010I\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010,\u001a\u00020+H\u0007¢\u0006\u0004\bI\u0010J\u001a)\u0010K\u001a\u0002082\u0006\u00100\u001a\u00020/2\b\u0010*\u001a\u0004\u0018\u00010)2\u0006\u00101\u001a\u00020\u0006H\u0002¢\u0006\u0004\bK\u0010L\u001a\u0019\u0010N\u001a\u0004\u0018\u00010M2\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\bN\u0010O\u001a\u001d\u0010S\u001a\u0004\u0018\u00010R*\u00020\u00022\u0006\u0010Q\u001a\u00020PH\u0002¢\u0006\u0004\bS\u0010T¨\u0006W²\u0006\u000e\u0010U\u001a\u00020\u00068\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010V\u001a\u00020\u00068\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lfd2/f;", "carouselData", "Lfd2/b0;", "config", "", "listItemIndex", "Landroidx/compose/foundation/lazy/LazyListState;", "lazyListState", "", "setCarouselToScreenWidth", "Landroidx/compose/foundation/layout/f1;", "paddingValues", "Lkotlin/Function1;", "Lcd2/j1;", "Lkotlin/ParameterName;", "name", "interaction", "", "I", "(Landroidx/compose/ui/Modifier;Lfd2/f;Lfd2/b0;ILandroidx/compose/foundation/lazy/LazyListState;ZLandroidx/compose/foundation/layout/f1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lmd3/a;", "titleTextStyle", "Lvj0/d;", "signalProvider", "G", "(Landroidx/compose/ui/Modifier;Lfd2/f;Lmd3/a;Lvj0/d;Landroidx/compose/runtime/a;I)V", "Lte2/b;", "button", "L", "(Lte2/b;Lvj0/d;Landroidx/compose/runtime/a;I)V", "Lmd0/xa3;", "Lxb3/h;", "size", "Lxb3/k;", "h0", "(Lmd0/xa3;Lxb3/h;)Lxb3/k;", "", "Lcd2/n1$a;", "properties", "Luv/g$c;", "clickstreamAnalytics", "Ll2/h;", "carouselHorizontalPadding", "A", "(Ljava/util/List;Lfd2/b0;Luv/g$c;ILandroidx/compose/foundation/lazy/LazyListState;FZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lcd2/k;", "card", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "itemCount", "extraSpace", "B", "(Lcd2/k;IILuv/g$c;IFLfd2/b0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "y", "(Lcd2/k;FLfd2/b0;Landroidx/compose/runtime/a;I)V", "", "U", "(IILandroidx/compose/runtime/a;I)Ljava/lang/String;", "cardContentDesc", "W", "(Lcd2/k;Ljava/lang/String;Luv/g$c;ILandroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;", "headingMaxLines", "t", "(Lcd2/k;FLandroidx/compose/ui/Modifier;ILandroidx/compose/runtime/a;I)V", "destinationClickStreamAnalytic", "Lfd2/b;", "cardClickDestination", "Lkotlin/Function0;", "Q", "(Lcd2/k;Luv/g$c;IILkotlin/jvm/functions/Function1;Lfd2/b;Landroidx/compose/runtime/a;I)Lkotlin/jvm/functions/Function0;", "V", "(Lfd2/b;Lcd2/k;I)Lcd2/j1;", "f0", "(ZFLandroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;", "S", "(Lcd2/k;Luv/g$c;I)Ljava/lang/String;", "Landroid/net/Uri;", "g0", "(Lcd2/k;)Landroid/net/Uri;", "Lfd2/d0;", "location", "Lfd2/c0;", "T", "(Lfd2/f;Lfd2/d0;)Lfd2/c0;", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fd2.a0 */
/* loaded from: classes19.dex */
public final class C27001a0 {

    /* compiled from: LodgingPropertiesCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fd2.a0$a */
    public static final class a implements Function5<InterfaceC2021k, Integer, C42759h, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<AbstractC7937n1.a> f98971d;

        /* renamed from: e */
        public final /* synthetic */ ShoppingListingContainer.ClickstreamAnalytics f98972e;

        /* renamed from: f */
        public final /* synthetic */ int f98973f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC27003b0 f98974g;

        /* renamed from: h */
        public final /* synthetic */ Function1<AbstractC7918j1, Unit> f98975h;

        /* JADX WARN: Multi-variable type inference failed */
        public a(List<AbstractC7937n1.a> list, ShoppingListingContainer.ClickstreamAnalytics clickstreamAnalytics, int i14, AbstractC27003b0 abstractC27003b0, Function1<? super AbstractC7918j1, Unit> function1) {
            this.f98971d = list;
            this.f98972e = clickstreamAnalytics;
            this.f98973f = i14;
            this.f98974g = abstractC27003b0;
            this.f98975h = function1;
        }

        /* renamed from: a */
        public final void m80182a(InterfaceC2021k AdaptiveHeightScrollable, int i14, float f14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
            int i16;
            Intrinsics.checkNotNullParameter(AdaptiveHeightScrollable, "$this$AdaptiveHeightScrollable");
            if ((i15 & 48) == 0) {
                i16 = (interfaceC3048a.mo12283y(i14) ? 32 : 16) | i15;
            } else {
                i16 = i15;
            }
            if ((i15 & 384) == 0) {
                i16 |= interfaceC3048a.mo12277w(f14) ? 256 : 128;
            }
            if ((i16 & 1169) == 1168 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1744718781, i16, -1, "com.eg.shareduicomponents.lodging.propertyListing.carousel.LodgingCarousel.<anonymous> (LodgingPropertiesCarousel.kt:268)");
            }
            AbstractC7937n1.a aVar = (AbstractC7937n1.a) CollectionsKt.m123365x0(this.f98971d, i14);
            if (aVar != null) {
                C27001a0.m80123B(aVar.getData(), i14, this.f98971d.size(), this.f98972e, this.f98973f, f14, this.f98974g, this.f98975h, interfaceC3048a, (i16 & 112) | ((i16 << 9) & 458752) | (AbstractC52073a.f208120e << 18), 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function5
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, Integer num, C42759h c42759h, InterfaceC3048a interfaceC3048a, Integer num2) throws Resources.NotFoundException {
            m80182a(interfaceC2021k, num.intValue(), c42759h.m134769v(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LodgingPropertiesCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fd2.a0$b */
    public static final class b implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LodgingCardData f98976d;

        /* renamed from: e */
        public final /* synthetic */ float f98977e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC27003b0 f98978f;

        public b(LodgingCardData lodgingCardData, float f14, AbstractC27003b0 abstractC27003b0) {
            this.f98976d = lodgingCardData;
            this.f98977e = f14;
            this.f98978f = abstractC27003b0;
        }

        /* renamed from: a */
        public final void m80183a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-406370039, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.carousel.LodgingCarouselCard.<anonymous> (LodgingPropertiesCarousel.kt:318)");
            }
            C27001a0.m80180y(this.f98976d, this.f98977e, this.f98978f, interfaceC3048a, AbstractC52073a.f208120e << 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m80183a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LodgingPropertiesCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fd2.a0$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LodgingPropertiesCarouselData f98979d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC77835d f98980e;

        public c(LodgingPropertiesCarouselData lodgingPropertiesCarouselData, InterfaceC77835d interfaceC77835d) {
            this.f98979d = lodgingPropertiesCarouselData;
            this.f98980e = interfaceC77835d;
        }

        /* renamed from: a */
        public final void m80184a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1671350104, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.carousel.LodgingHeaderRow.<anonymous>.<anonymous> (LodgingPropertiesCarousel.kt:180)");
            }
            TriggerAction triggerActionM80141T = C27001a0.m80141T(this.f98979d, EnumC27007d0.f99012d);
            if (triggerActionM80141T != null) {
                C27001a0.m80133L(triggerActionM80141T.getButton(), this.f98980e, interfaceC3048a, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m80184a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ShoppingActionHandler.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fd2.a0$d */
    public static final class d implements Function1<C87986d, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C62638s f98981d;

        public d(C62638s c62638s) {
            this.f98981d = c62638s;
        }

        /* renamed from: a */
        public final void m80185a(C87986d signal) {
            Intrinsics.checkNotNullParameter(signal, "signal");
            this.f98981d.m194942a(signal.getActionId());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C87986d c87986d) {
            m80185a(c87986d);
            return Unit.f159932a;
        }
    }

    /* compiled from: SignalExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.android.core.signals.SignalExtensionsKt$subscribeComposable$1$1", m123675f = "SignalExtensions.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: fd2.a0$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f98982d;

        /* renamed from: e */
        public /* synthetic */ Object f98983e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f98984f;

        /* renamed from: g */
        public final /* synthetic */ CoroutineContext f98985g;

        /* renamed from: h */
        public final /* synthetic */ Function1 f98986h;

        /* renamed from: i */
        public final /* synthetic */ Function1 f98987i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC77835d interfaceC77835d, CoroutineContext coroutineContext, Function1 function1, Function1 function12, Continuation continuation) {
            super(2, continuation);
            this.f98984f = interfaceC77835d;
            this.f98985g = coroutineContext;
            this.f98986h = function1;
            this.f98987i = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = new e(this.f98984f, this.f98985g, this.f98986h, this.f98987i, continuation);
            eVar.f98983e = obj;
            return eVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f98982d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f98983e;
            this.f98984f.subscribe(Reflection.m123839c(C87986d.class), interfaceC84103o0, this.f98985g, this.f98986h, this.f98987i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LodgingPropertiesCarousel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.carousel.LodgingPropertiesCarouselKt$LodgingPropertiesCarousel$1$1", m123675f = "LodgingPropertiesCarousel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: fd2.a0$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f98988d;

        /* renamed from: e */
        public final /* synthetic */ LodgingPropertiesCarouselData f98989e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f98990f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(LodgingPropertiesCarouselData lodgingPropertiesCarouselData, InterfaceC74590v interfaceC74590v, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f98989e = lodgingPropertiesCarouselData;
            this.f98990f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f98989e, this.f98990f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f98988d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            ShoppingListingContainer.ClickstreamAnalytics clickstreamAnalytics = this.f98989e.getClickstreamAnalytics();
            if (clickstreamAnalytics != null) {
                C27006d.f99011a.m80206f(this.f98990f, clickstreamAnalytics);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LodgingPropertiesCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fd2.a0$g */
    public /* synthetic */ class g {

        /* renamed from: a */
        public static final /* synthetic */ int[] f98991a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f98992b;

        static {
            int[] iArr = new int[xa3.values().length];
            try {
                iArr[xa3.f206000g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[xa3.f206001h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[xa3.f206002i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[xa3.f206003j.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f98991a = iArr;
            int[] iArr2 = new int[EnumC27002b.values().length];
            try {
                iArr2[EnumC27002b.f98993d.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[EnumC27002b.f98994e.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            f98992b = iArr2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x011d  */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m80122A(@org.jetbrains.annotations.NotNull final java.util.List<cd2.AbstractC7937n1.a> r23, @org.jetbrains.annotations.NotNull final fd2.AbstractC27003b0 r24, p654uv.ShoppingListingContainer.ClickstreamAnalytics r25, final int r26, @org.jetbrains.annotations.NotNull final androidx.compose.foundation.lazy.LazyListState r27, final float r28, final boolean r29, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super cd2.AbstractC7918j1, kotlin.Unit> r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 537
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fd2.C27001a0.m80122A(java.util.List, fd2.b0, uv.g$c, int, androidx.compose.foundation.lazy.LazyListState, float, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:135:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0111  */
    /* renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m80123B(@org.jetbrains.annotations.NotNull final cd2.LodgingCardData r31, final int r32, final int r33, p654uv.ShoppingListingContainer.ClickstreamAnalytics r34, final int r35, final float r36, @org.jetbrains.annotations.NotNull final fd2.AbstractC27003b0 r37, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super cd2.AbstractC7918j1, kotlin.Unit> r38, androidx.compose.runtime.InterfaceC3048a r39, final int r40, final int r41) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 736
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fd2.C27001a0.m80123B(cd2.k, int, int, uv.g$c, int, float, fd2.b0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: C */
    public static final Unit m80124C(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m80125D(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m80126E(LodgingCardData lodgingCardData, int i14, int i15, ShoppingListingContainer.ClickstreamAnalytics clickstreamAnalytics, int i16, float f14, AbstractC27003b0 abstractC27003b0, Function1 function1, int i17, int i18, InterfaceC3048a interfaceC3048a, int i19) throws Resources.NotFoundException {
        m80123B(lodgingCardData, i14, i15, clickstreamAnalytics, i16, f14, abstractC27003b0, function1, interfaceC3048a, C53512x1.m167679a(i17 | 1), i18);
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m80127F(List list, AbstractC27003b0 abstractC27003b0, ShoppingListingContainer.ClickstreamAnalytics clickstreamAnalytics, int i14, LazyListState lazyListState, float f14, boolean z14, Function1 function1, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m80122A(list, abstractC27003b0, clickstreamAnalytics, i14, lazyListState, f14, z14, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final void m80128G(@NotNull final Modifier modifier, @NotNull final LodgingPropertiesCarouselData carouselData, @NotNull final AbstractC52073a titleTextStyle, @NotNull final InterfaceC77835d signalProvider, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(carouselData, "carouselData");
        Intrinsics.checkNotNullParameter(titleTextStyle, "titleTextStyle");
        Intrinsics.checkNotNullParameter(signalProvider, "signalProvider");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-749296337);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(carouselData) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(titleTextStyle) : interfaceC3048aMo12172C.mo12203Q(titleTextStyle) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(signalProvider) ? 2048 : 1024;
        }
        int i16 = i15;
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-749296337, i16, -1, "com.eg.shareduicomponents.lodging.propertyListing.carousel.LodgingHeaderRow (LodgingPropertiesCarousel.kt:171)");
            }
            ContainerHeadingData headingData = carouselData.getHeadingData();
            if (headingData == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C75571p.m236822v(C3519q2.m15206a(C1998d1.m7352o(modifier, 0.0f, 0.0f, 0.0f, C7888d1.m32373i(interfaceC3048aMo12172C, 0), 7, null), "LodgingPropertiesCarouselHeading"), headingData, titleTextStyle, C76975c.m241308e(1671350104, true, new c(carouselData, signalProvider), interfaceC3048aMo12172C, 54), interfaceC3048a2, (AbstractC52073a.f208120e << 6) | 3072 | (i16 & 896), 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fd2.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27001a0.m80129H(modifier, carouselData, titleTextStyle, signalProvider, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: H */
    public static final Unit m80129H(Modifier modifier, LodgingPropertiesCarouselData lodgingPropertiesCarouselData, AbstractC52073a abstractC52073a, InterfaceC77835d interfaceC77835d, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m80128G(modifier, lodgingPropertiesCarouselData, abstractC52073a, interfaceC77835d, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:185:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0117  */
    /* renamed from: I */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m80130I(androidx.compose.p019ui.Modifier r28, @org.jetbrains.annotations.NotNull final fd2.LodgingPropertiesCarouselData r29, @org.jetbrains.annotations.NotNull final fd2.AbstractC27003b0 r30, final int r31, androidx.compose.foundation.lazy.LazyListState r32, boolean r33, androidx.compose.foundation.layout.InterfaceC2006f1 r34, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super cd2.AbstractC7918j1, kotlin.Unit> r35, androidx.compose.runtime.InterfaceC3048a r36, final int r37, final int r38) {
        /*
            Method dump skipped, instructions count: 1002
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fd2.C27001a0.m80130I(androidx.compose.ui.Modifier, fd2.f, fd2.b0, int, androidx.compose.foundation.lazy.LazyListState, boolean, androidx.compose.foundation.layout.f1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: J */
    public static final Unit m80131J(Function1 function1, InterfaceC74590v interfaceC74590v, LodgingPropertiesCarouselData lodgingPropertiesCarouselData, String str, ClickStreamEventFragment clickStreamEventFragment) {
        function1.invoke(new AbstractC7918j1.i0(str != null ? Uri.parse(str) : null));
        C27006d.f99011a.m80208h(interfaceC74590v, lodgingPropertiesCarouselData.getClickstreamAnalytics(), clickStreamEventFragment);
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m80132K(Modifier modifier, LodgingPropertiesCarouselData lodgingPropertiesCarouselData, AbstractC27003b0 abstractC27003b0, int i14, LazyListState lazyListState, boolean z14, InterfaceC2006f1 interfaceC2006f1, Function1 function1, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m80130I(modifier, lodgingPropertiesCarouselData, abstractC27003b0, i14, lazyListState, z14, interfaceC2006f1, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final void m80133L(final ShoppingButtonData shoppingButtonData, @NotNull final InterfaceC77835d signalProvider, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        AbstractC82436f iconOnly;
        AbstractC82441k secondary;
        xa3 buttonType;
        C62959d icon;
        Intrinsics.checkNotNullParameter(signalProvider, "signalProvider");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(569234675);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(shoppingButtonData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(signalProvider) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(569234675, i15, -1, "com.eg.shareduicomponents.lodging.propertyListing.carousel.LodgingTriggerButton (LodgingPropertiesCarousel.kt:196)");
            }
            boolean z14 = C43635d.m137068a(interfaceC3048aMo12172C, 0).compareTo(EnumC43634c.f174740f) < 0;
            String token = (shoppingButtonData == null || (icon = shoppingButtonData.getIcon()) == null) ? null : icon.getToken();
            interfaceC3048aMo12172C.mo12271u(-663284508);
            Integer numM195972m = token == null ? null : C62963h.m195972m(token, "icon__", interfaceC3048aMo12172C, 48, 0);
            interfaceC3048aMo12172C.mo12262r();
            if (numM195972m != null) {
                int iIntValue = numM195972m.intValue();
                iconOnly = z14 ? new AbstractC82436f.IconOnly(iIntValue, shoppingButtonData.getIcon().getContentDescription()) : new AbstractC82436f.Trailing(iIntValue, shoppingButtonData.getIcon().getContentDescription());
            } else {
                iconOnly = AbstractC82436f.d.f340245d;
            }
            AbstractC82436f abstractC82436f = iconOnly;
            EnumC82438h enumC82438h = z14 ? EnumC82438h.f340255i : EnumC82438h.f340252f;
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "LodgingPropertiesCarouselShoppingButton");
            String primary = shoppingButtonData != null ? shoppingButtonData.getPrimary() : null;
            if (shoppingButtonData == null || (buttonType = shoppingButtonData.getButtonType()) == null || (secondary = m80163h0(buttonType, enumC82438h)) == null) {
                secondary = new AbstractC82441k.Secondary(enumC82438h);
            }
            interfaceC3048aMo12172C.mo12271u(-663262412);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(shoppingButtonData) | interfaceC3048aMo12172C.mo12203Q(signalProvider);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: fd2.j
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C27001a0.m80134M(shoppingButtonData, signalProvider);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45618g(secondary, (Function0) objMo12199O, modifierM15206a, abstractC82436f, primary, null, false, false, false, null, interfaceC3048aMo12172C, 384, 992);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fd2.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27001a0.m80135N(shoppingButtonData, signalProvider, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: M */
    public static final Unit m80134M(ShoppingButtonData shoppingButtonData, InterfaceC77835d interfaceC77835d) {
        String actionId;
        if (shoppingButtonData != null && (actionId = shoppingButtonData.getActionId()) != null) {
            interfaceC77835d.publish(new C87986d(actionId));
        }
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final Unit m80135N(ShoppingButtonData shoppingButtonData, InterfaceC77835d interfaceC77835d, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m80133L(shoppingButtonData, interfaceC77835d, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x007b A[PHI: r5
  0x007b: PHI (r5v12 kotlin.jvm.functions.Function1<? super cd2.j1, kotlin.Unit>) = 
  (r5v9 kotlin.jvm.functions.Function1<? super cd2.j1, kotlin.Unit>)
  (r5v13 kotlin.jvm.functions.Function1<? super cd2.j1, kotlin.Unit>)
 binds: [B:30:0x0079, B:26:0x0072] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0097 A[PHI: r8
  0x0097: PHI (r8v11 fd2.b) = (r8v8 fd2.b), (r8v12 fd2.b) binds: [B:40:0x0095, B:36:0x008f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d8  */
    /* renamed from: Q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.jvm.functions.Function0<kotlin.Unit> m80138Q(final cd2.LodgingCardData r12, final p654uv.ShoppingListingContainer.ClickstreamAnalytics r13, final int r14, final int r15, kotlin.jvm.functions.Function1<? super cd2.AbstractC7918j1, kotlin.Unit> r16, fd2.EnumC27002b r17, androidx.compose.runtime.InterfaceC3048a r18, int r19) {
        /*
            Method dump skipped, instructions count: 231
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fd2.C27001a0.m80138Q(cd2.k, uv.g$c, int, int, kotlin.jvm.functions.Function1, fd2.b, androidx.compose.runtime.a, int):kotlin.jvm.functions.Function0");
    }

    /* renamed from: R */
    public static final Unit m80139R(InterfaceC74590v interfaceC74590v, LodgingCardData lodgingCardData, int i14, ShoppingListingContainer.ClickstreamAnalytics clickstreamAnalytics, Function1 function1, EnumC27002b enumC27002b, int i15) {
        C27006d.f99011a.m80204d(interfaceC74590v, lodgingCardData, i14, clickstreamAnalytics);
        function1.invoke(m80143V(enumC27002b, lodgingCardData, i15));
        function1.invoke(new AbstractC7918j1.o(lodgingCardData.getMediaSection().getGallery().m193927c()));
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final String m80140S(LodgingCardData lodgingCardData, ShoppingListingContainer.ClickstreamAnalytics clickstreamAnalytics, int i14) {
        String referrerId;
        ShoppingListingContainer.AdditionalContext additionalContext;
        ShoppingListingContainer.AdditionalContext additionalContext2;
        String componentId;
        StringBuilder sb4 = new StringBuilder();
        UisPrimeClientSideAnalytics intersectionAnalytics = lodgingCardData.getMediaSection().getGallery().getIntersectionAnalytics();
        String str = "";
        if (intersectionAnalytics == null || (referrerId = intersectionAnalytics.getReferrerId()) == null) {
            referrerId = "";
        }
        sb4.append(referrerId);
        sb4.append(FlightsConstants.MINUS_OPERATOR);
        if (clickstreamAnalytics != null && (additionalContext2 = clickstreamAnalytics.getAdditionalContext()) != null && (componentId = additionalContext2.getComponentId()) != null) {
            str = componentId;
        }
        sb4.append(str);
        sb4.append(FlightsConstants.MINUS_OPERATOR);
        sb4.append((clickstreamAnalytics == null || (additionalContext = clickstreamAnalytics.getAdditionalContext()) == null) ? 1 : additionalContext.getComponentPosition());
        sb4.append(FlightsConstants.MINUS_OPERATOR);
        sb4.append(i14 + 1);
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* renamed from: T */
    public static final TriggerAction m80141T(LodgingPropertiesCarouselData lodgingPropertiesCarouselData, EnumC27007d0 enumC27007d0) {
        List<TriggerAction> listM80216e = lodgingPropertiesCarouselData.m80216e();
        Object obj = null;
        if (listM80216e == null) {
            return null;
        }
        Iterator<T> it = listM80216e.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((TriggerAction) next).getLocation() == enumC27007d0) {
                obj = next;
                break;
            }
        }
        return (TriggerAction) obj;
    }

    /* renamed from: U */
    public static final String m80142U(int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        interfaceC3048a.mo12271u(456749942);
        if (C3049b.m12463J()) {
            C3049b.m12472S(456749942, i16, -1, "com.eg.shareduicomponents.lodging.propertyListing.carousel.getCardContentDescription (LodgingPropertiesCarousel.kt:353)");
        }
        String strM223058c = C71330i.m223058c(C9324R.string.egds_card_content_description, new Object[]{Integer.valueOf(i14 + 1), Integer.valueOf(i15)}, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return strM223058c;
    }

    /* renamed from: V */
    public static final AbstractC7918j1 m80143V(EnumC27002b enumC27002b, LodgingCardData lodgingCardData, int i14) {
        String eventName;
        String linkName;
        int i15 = g.f98992b[enumC27002b.ordinal()];
        if (i15 == 1) {
            return new AbstractC7918j1.i0(m80161g0(lodgingCardData));
        }
        if (i15 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        C72096b c72096bM224950a = C72095a.f289039a.m224950a(i14);
        C27000a c27000aM80201a = C27006d.f99011a.m80201a(lodgingCardData);
        if (c27000aM80201a == null || (eventName = c27000aM80201a.getReferrerId()) == null) {
            eventName = c72096bM224950a.getEventName();
        }
        if (c27000aM80201a == null || (linkName = c27000aM80201a.getCom.expediagroup.ui.platform.mojo.protocol.model.UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME java.lang.String()) == null) {
            linkName = c72096bM224950a.getCom.expediagroup.ui.platform.mojo.protocol.model.UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME java.lang.String();
        }
        return new AbstractC7918j1.e(lodgingCardData, null, null, i14, new C72096b(eventName, linkName, null, 4, null), 0, false, 102, null);
    }

    /* renamed from: W */
    public static final Modifier m80144W(final LodgingCardData lodgingCardData, final String str, final ShoppingListingContainer.ClickstreamAnalytics clickstreamAnalytics, final int i14, InterfaceC3048a interfaceC3048a, int i15) {
        interfaceC3048a.mo12271u(351943128);
        if (C3049b.m12463J()) {
            C3049b.m12472S(351943128, i15, -1, "com.eg.shareduicomponents.lodging.propertyListing.carousel.getCardModifier (LodgingPropertiesCarousel.kt:363)");
        }
        final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048a.mo12231e(C66903q.m209722U())).getTracking();
        interfaceC3048a.mo12271u(1646240481);
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = C53473n2.m167575a(0);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        final InterfaceC53434f1 interfaceC53434f1 = (InterfaceC53434f1) objMo12199O;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(1646242145);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = C53473n2.m167575a(0);
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        final InterfaceC53434f1 interfaceC53434f12 = (InterfaceC53434f1) objMo12199O2;
        interfaceC3048a.mo12262r();
        String strM80140S = m80140S(lodgingCardData, clickstreamAnalytics, i14);
        Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "LodgingPropertiesCarouselCard");
        interfaceC3048a.mo12271u(1646248636);
        boolean z14 = (((i15 & 112) ^ 48) > 32 && interfaceC3048a.mo12268t(str)) || (i15 & 48) == 32;
        Object objMo12199O3 = interfaceC3048a.mo12199O();
        if (z14 || objMo12199O3 == companion.m12453a()) {
            objMo12199O3 = new Function1() { // from class: fd2.l
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C27001a0.m80151b0(str, (InterfaceC77038w) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O3);
        }
        interfaceC3048a.mo12262r();
        Modifier modifierM241498f = C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O3, 1, null);
        interfaceC3048a.mo12271u(1646251569);
        Object objMo12199O4 = interfaceC3048a.mo12199O();
        if (objMo12199O4 == companion.m12453a()) {
            objMo12199O4 = new Function1() { // from class: fd2.m
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C27001a0.m80153c0(interfaceC53434f1, interfaceC53434f12, (InterfaceC3348w) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O4);
        }
        interfaceC3048a.mo12262r();
        Modifier modifierM14150a = C3343t0.m14150a(modifierM241498f, (Function1) objMo12199O4);
        ComposableSize composableSize = new ComposableSize(m80147Z(interfaceC53434f12), m80145X(interfaceC53434f1));
        interfaceC3048a.mo12271u(1646260536);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(tracking) | ((((i15 & 14) ^ 6) > 4 && interfaceC3048a.mo12268t(lodgingCardData)) || (i15 & 6) == 4) | ((((i15 & 7168) ^ 3072) > 2048 && interfaceC3048a.mo12283y(i14)) || (i15 & 3072) == 2048) | interfaceC3048a.mo12203Q(clickstreamAnalytics);
        Object objMo12199O5 = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O5 == companion.m12453a()) {
            objMo12199O5 = new Function0() { // from class: fd2.n
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C27001a0.m80155d0(tracking, lodgingCardData, i14, clickstreamAnalytics);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O5);
        }
        interfaceC3048a.mo12262r();
        Modifier modifierM245735z = C78233p.m245735z(modifierM14150a, strM80140S, composableSize, false, false, false, null, (Function0) objMo12199O5, 60, null);
        interfaceC3048a.mo12271u(1646268866);
        Object objMo12199O6 = interfaceC3048a.mo12199O();
        if (objMo12199O6 == companion.m12453a()) {
            objMo12199O6 = new Function0() { // from class: fd2.o
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C27001a0.m80157e0();
                }
            };
            interfaceC3048a.mo12187I(objMo12199O6);
        }
        interfaceC3048a.mo12262r();
        Modifier modifierM8471d = C2258n.m8471d(modifierM245735z, false, null, null, (Function0) objMo12199O6, 7, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return modifierM8471d;
    }

    /* renamed from: X */
    public static final int m80145X(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: Y */
    public static final void m80146Y(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: Z */
    public static final int m80147Z(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: a0 */
    public static final void m80149a0(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: b0 */
    public static final Unit m80151b0(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: c0 */
    public static final Unit m80153c0(InterfaceC53434f1 interfaceC53434f1, InterfaceC53434f1 interfaceC53434f12, InterfaceC3348w it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m80146Y(interfaceC53434f1, C42769r.m134846g(it.mo14052b()));
        m80149a0(interfaceC53434f12, C42769r.m134845f(it.mo14052b()));
        return Unit.f159932a;
    }

    /* renamed from: d0 */
    public static final Unit m80155d0(InterfaceC74590v interfaceC74590v, LodgingCardData lodgingCardData, int i14, ShoppingListingContainer.ClickstreamAnalytics clickstreamAnalytics) {
        C27006d.f99011a.m80207g(interfaceC74590v, lodgingCardData, i14, clickstreamAnalytics);
        return Unit.f159932a;
    }

    /* renamed from: e0 */
    public static final Unit m80157e0() {
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: f0 */
    public static final Modifier m80159f0(boolean z14, float f14, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(563884836);
        if (C3049b.m12463J()) {
            C3049b.m12472S(563884836, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.carousel.getCarouselModifier (LodgingPropertiesCarousel.kt:528)");
        }
        Modifier modifierM32384t = z14 ? C7888d1.m32384t(Modifier.INSTANCE, interfaceC3048a, 6) : C7888d1.m32381q(Modifier.INSTANCE, f14);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return modifierM32384t;
    }

    /* renamed from: g0 */
    public static final Uri m80161g0(LodgingCardData lodgingCardData) {
        Resource resource;
        String value;
        LodgingCard.Resource1 resource2;
        String value2;
        Uri uri;
        LodgingCard.OnShoppingNavigateToURI onShoppingNavigateToURIM32684a = C7951r.m32684a(lodgingCardData);
        if (onShoppingNavigateToURIM32684a != null && (resource2 = onShoppingNavigateToURIM32684a.getResource()) != null && (value2 = resource2.getValue()) != null && (uri = Uri.parse(value2)) != null) {
            return uri;
        }
        CardLinkData cardLink = lodgingCardData.getCardLink();
        if (cardLink == null || (resource = cardLink.getResource()) == null || (value = resource.getValue()) == null) {
            return null;
        }
        return Uri.parse(value);
    }

    /* renamed from: h0 */
    public static final AbstractC82441k m80163h0(xa3 xa3Var, EnumC82438h enumC82438h) {
        int i14 = g.f98991a[xa3Var.ordinal()];
        if (i14 == 1) {
            return new AbstractC82441k.Primary(enumC82438h);
        }
        if (i14 == 2) {
            return new AbstractC82441k.Secondary(enumC82438h);
        }
        if (i14 == 3) {
            return new AbstractC82441k.Tertiary(enumC82438h, null, 2, null);
        }
        if (i14 == 4) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* renamed from: t */
    public static final void m80175t(@NotNull final LodgingCardData card, final float f14, @NotNull final Modifier modifier, final int i14, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        boolean z14;
        boolean z15;
        ?? r04;
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(799040085);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(card) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12277w(f14) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(799040085, i16, -1, "com.eg.shareduicomponents.lodging.propertyListing.carousel.CarouselCardContent (LodgingPropertiesCarousel.kt:404)");
            }
            Modifier modifierM7347j = C1998d1.m7347j(modifier, C7888d1.m32372h(((Boolean) interfaceC3048aMo12172C.mo12231e(C66903q.m209716O())).booleanValue(), interfaceC3048aMo12172C, 0));
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7347j);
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
            LodgingCard.HeadingSection headingSection = card.getHeadingSection();
            final String heading = headingSection != null ? headingSection.getHeading() : null;
            interfaceC3048aMo12172C.mo12271u(-391463937);
            if (heading == null) {
                r04 = 0;
                z15 = true;
            } else {
                interfaceC3048aMo12172C.mo12271u(-391463389);
                if (StringsKt.m130339n0(heading)) {
                    z14 = false;
                    z15 = true;
                } else {
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    interfaceC3048aMo12172C.mo12271u(347058801);
                    boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(heading);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: fd2.h
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C27001a0.m80176u(heading, (InterfaceC77038w) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    Modifier modifierM241498f = C77028m.m241498f(companion2, false, (Function1) objMo12199O, 1, null);
                    AbstractC52073a.d dVar = new AbstractC52073a.d(EnumC52076d.f208149f, null, 0, null, 14, null);
                    int iM99604b = C33529t.INSTANCE.m99604b();
                    int i17 = (AbstractC52073a.d.f208128f << 3) | 3072 | ((i16 << 3) & 57344);
                    z15 = true;
                    String str = heading;
                    z14 = false;
                    C18465v0.m46468a(str, dVar, modifierM241498f, iM99604b, i14, null, interfaceC3048aMo12172C, i17, 32);
                }
                interfaceC3048aMo12172C.mo12262r();
                r04 = z14;
            }
            interfaceC3048aMo12172C.mo12262r();
            LodgingCard.HeadingSection headingSection2 = card.getHeadingSection();
            List<LodgingCard.Message> listM183139f = headingSection2 != null ? headingSection2.m183139f() : null;
            interfaceC3048aMo12172C.mo12271u(-391447071);
            if (listM183139f != null) {
                C34177b.m101834b(listM183139f, r04, interfaceC3048aMo12172C, r04, 2);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-391444028);
            Iterator<T> it = card.m32542H().iterator();
            while (it.hasNext()) {
                GuestRatingSection guestRatingSection = ((SummarySection) it.next()).getGuestRatingSection();
                interfaceC3048aMo12172C.mo12271u(-391442643);
                if (guestRatingSection != null) {
                    Modifier modifierM2575N = C0801u0.m2575N(z15, interfaceC3048aMo12172C, 6, r04);
                    interfaceC3048aMo12172C.mo12271u(-291520341);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function1() { // from class: fd2.r
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C27001a0.m80177v((String) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C0801u0.m2594s(guestRatingSection, null, modifierM2575N, false, false, (Function1) objMo12199O2, interfaceC3048aMo12172C, 199680, 18);
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion3 = Modifier.INSTANCE;
            C2049t1.m7612a(C2043r1.m7574i(companion3, f14), interfaceC3048aMo12172C, r04);
            LodgingPriceSectionData priceSectionData = card.getPriceSectionData();
            interfaceC3048aMo12172C.mo12271u(-391428785);
            if (priceSectionData != null) {
                EgdsStandardBadge standardBadge = priceSectionData.getStandardBadge();
                interfaceC3048aMo12172C.mo12271u(-391427681);
                if (standardBadge != null) {
                    C24598f.m72670d(standardBadge, null, interfaceC3048aMo12172C, r04, 2);
                }
                interfaceC3048aMo12172C.mo12262r();
                PriceSummaryData priceSummary = priceSectionData.getPriceSummary();
                interfaceC3048aMo12172C.mo12271u(-391423308);
                if (priceSummary != null) {
                    LodgingPriceSection.PriceSummary priceSummaryV2 = card.getPriceSectionData().getPriceSummaryV2();
                    PriceSummaryV2Config priceSummaryV2Config = new PriceSummaryV2Config(EnumC9432v1.f46060e, EnumC9444y1.f46094d, false, new AbstractC52073a.e(EnumC52076d.f208149f, null, 0, null, 14, null), null, false, 52, null);
                    interfaceC3048aMo12172C.mo12271u(-291493460);
                    Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                    if (objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O3 = new Function1() { // from class: fd2.s
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C27001a0.m80178w((AbstractC9428u1) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C9373h3.m36873r0(priceSummaryV2, priceSummaryV2Config, null, (Function1) objMo12199O3, interfaceC3048aMo12172C, (PriceSummaryV2Config.f46072g << 3) | 3072, 4);
                    interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12262r();
            FlexDateData flexDateData = card.getFlexDateData();
            interfaceC3048aMo12172C.mo12271u(-391403832);
            if (flexDateData != null) {
                C0671d.m2092g(companion3, flexDateData, interfaceC3048aMo12172C, 6);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fd2.t
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27001a0.m80179x(card, f14, modifier, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final Unit m80176u(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m80177v(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m80178w(AbstractC9428u1 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m80179x(LodgingCardData lodgingCardData, float f14, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m80175t(lodgingCardData, f14, modifier, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final void m80180y(final LodgingCardData lodgingCardData, final float f14, final AbstractC27003b0 abstractC27003b0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        float fM48461s5;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1503983536);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(lodgingCardData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12277w(f14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(abstractC27003b0) : interfaceC3048aMo12172C.mo12203Q(abstractC27003b0) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1503983536, i15, -1, "com.eg.shareduicomponents.lodging.propertyListing.carousel.LodgingCardContent (LodgingPropertiesCarousel.kt:333)");
            }
            if (((Boolean) interfaceC3048aMo12172C.mo12231e(C66903q.m209716O())).booleanValue()) {
                interfaceC3048aMo12172C.mo12271u(-578724013);
                fM48461s5 = C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b);
            } else {
                interfaceC3048aMo12172C.mo12271u(-578723181);
                fM48461s5 = C18518c.f60317a.m48461s5(interfaceC3048aMo12172C, C18518c.f60318b);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            ImageMediaItem imageMediaItem = (ImageMediaItem) CollectionsKt.firstOrNull(lodgingCardData.getMediaSection().getGallery().m193929e());
            String url = imageMediaItem != null ? imageMediaItem.getUrl() : null;
            if (url == null) {
                url = "";
            }
            C18399a0.m45666b(new AbstractC62206h.Remote(url, false, null, false, 14, null), C3519q2.m15206a(C3080h.m12843a(companion, C2329e.m8720d(fM48461s5)), "LodgingPropertiesCarouselImage"), null, new AbstractC62205g.FillMaxWidth(0.0f, 1, null), abstractC27003b0.getImageAspectRatio(), null, EnumC62201c.f247587e, 0, false, null, null, null, null, interfaceC3048aMo12172C, 1572864, 0, 8100);
            int i16 = i15;
            m80175t(lodgingCardData, f14, companion, abstractC27003b0.getHeadingMaxLines(), interfaceC3048aMo12172C, (i16 & 112) | (i16 & 14) | 384);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fd2.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27001a0.m80181z(lodgingCardData, f14, abstractC27003b0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: z */
    public static final Unit m80181z(LodgingCardData lodgingCardData, float f14, AbstractC27003b0 abstractC27003b0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m80180y(lodgingCardData, f14, abstractC27003b0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
