package kotlin;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18449p0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import dd3.AbstractC21638a;
import dd3.EnumC21639b;
import dd3.EnumC21643f;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53473n2;
import kotlin.C53512x1;
import kotlin.C77054d0;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma3.C46540c;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import na3.AbstractC53901a;
import na3.CarouselFreeScrollVisibleItemStyle;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p353jl.TravelStoryCarouselQuery;
import p396l2.C42769r;
import p396l2.EnumC42771t;
import p410ll.EGDSStandardLink;
import p658v0.C76975c;
import qr1.C62963h;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import vq1.C78233p;
import vq1.ComposableSize;

/* compiled from: TravelStoryCarouselComponent.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0082\u0001\u0010\u0013\u001a\u00020\r2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u000326\u0010\u000e\u001a2\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u00062!\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\r0\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a|\u0010\u0019\u001a\u00020\r2\b\b\u0002\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u001726\u0010\u000e\u001a2\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u00062!\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\r0\u000fH\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001f\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0017\u0010\u001e\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u001e\u0010\u0016\u001a\u001f\u0010 \u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0000H\u0003¢\u0006\u0004\b \u0010!\u001a\u0017\u0010\"\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\"\u0010\u0016\u001a\u0098\u0001\u0010,\u001a\u00020\r2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#2\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*26\u0010\u000e\u001a2\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u00062!\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\r0\u000f2\u0006\u0010\u0012\u001a\u00020\u0000H\u0003¢\u0006\u0004\b,\u0010-\u001a\u0017\u0010.\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0000H\u0003¢\u0006\u0004\b.\u0010\u0016\u001a\u000f\u0010/\u001a\u00020\rH\u0003¢\u0006\u0004\b/\u00100\u001aJ\u00103\u001a\u00020\r2\u0006\u00102\u001a\u0002012!\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\r0\u000f2\u0006\u0010+\u001a\u00020*2\u0006\u0010\u0012\u001a\u00020\u0000H\u0003¢\u0006\u0004\b3\u00104\u001a\u0017\u00105\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0000H\u0003¢\u0006\u0004\b5\u0010\u0016\u001a_\u00108\u001a\u00020\r2\u0006\u00107\u001a\u0002062\u0006\u0010+\u001a\u00020*2\u0006\u0010\f\u001a\u00020\u000b26\u0010\u000e\u001a2\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u0006H\u0003¢\u0006\u0004\b8\u00109\u001aB\u0010:\u001a\u00020\r2\u0006\u0010'\u001a\u00020&2\u0006\u0010+\u001a\u00020*2!\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\r0\u000fH\u0003¢\u0006\u0004\b:\u0010;¨\u0006<"}, m122960d2 = {"Landroidx/compose/foundation/layout/f1;", "a0", "(Landroidx/compose/runtime/a;I)Landroidx/compose/foundation/layout/f1;", "Luz2/d;", "Ljl/f$d;", "result", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "videoId", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "onVideoClick", "Lkotlin/Function1;", "deepLink", "onWatchAllClick", "paddingValues", "L", "(Luz2/d;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/layout/f1;Landroidx/compose/runtime/a;II)V", "J", "(Landroidx/compose/foundation/layout/f1;Landroidx/compose/runtime/a;I)V", "Ljl/f$e;", "carousel", "N", "(Landroidx/compose/foundation/layout/f1;Ljl/f$e;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "title", "F", "(Landroidx/compose/foundation/layout/f1;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "H", NotificationMessage.NOTIF_KEY_SUB_TITLE, "B", "(Ljava/lang/String;Landroidx/compose/foundation/layout/f1;Landroidx/compose/runtime/a;I)V", "D", "", "Ljl/f$a;", "stories", "Ljl/f$g;", "watchAllItem", "Lke/l;", "impressionAnalytics", "Ltz2/v;", "tracking", "P", "(Ljava/util/List;Ljl/f$g;Lke/l;Ltz2/v;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/layout/f1;Landroidx/compose/runtime/a;I)V", "u", "s", "(Landroidx/compose/runtime/a;I)V", "Ljl/f$h;", "watchMoreVideosLink", "T", "(Ljl/f$h;Lkotlin/jvm/functions/Function1;Ltz2/v;Landroidx/compose/foundation/layout/f1;Landroidx/compose/runtime/a;I)V", "W", "Lv12/y0;", "video", "w", "(Lv12/y0;Ltz2/v;ILkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "z", "(Ljl/f$g;Ltz2/v;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "engagement_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: v12.c0 */
/* loaded from: classes19.dex */
public final class C77051c0 {

    /* compiled from: TravelStoryCarouselComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: v12.c0$a */
    public static final class a implements Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<TravelStoryCarouselQuery.Carousel> f312992d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f312993e;

        /* renamed from: f */
        public final /* synthetic */ Function2<String, Integer, Unit> f312994f;

        /* renamed from: g */
        public final /* synthetic */ TravelStoryCarouselQuery.WatchAllItem f312995g;

        /* renamed from: h */
        public final /* synthetic */ Function1<String, Unit> f312996h;

        /* JADX WARN: Multi-variable type inference failed */
        public a(List<TravelStoryCarouselQuery.Carousel> list, InterfaceC74590v interfaceC74590v, Function2<? super String, ? super Integer, Unit> function2, TravelStoryCarouselQuery.WatchAllItem watchAllItem, Function1<? super String, Unit> function1) {
            this.f312992d = list;
            this.f312993e = interfaceC74590v;
            this.f312994f = function2;
            this.f312995g = watchAllItem;
            this.f312996h = function1;
        }

        /* renamed from: a */
        public final void m241743a(InterfaceC2021k EGDSCarousel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            Intrinsics.checkNotNullParameter(EGDSCarousel, "$this$EGDSCarousel");
            if ((i15 & 48) == 0) {
                i15 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i15 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1300135233, i15, -1, "com.eg.shareduicomponents.engagement.travelstory.TravelStoryCarouselStories.<anonymous> (TravelStoryCarouselComponent.kt:253)");
            }
            if (i14 != this.f312992d.size()) {
                interfaceC3048a.mo12271u(-1880947784);
                C77051c0.m241739w(C77060f0.m241758d(this.f312992d.get(i14).getVideoFragment()), this.f312993e, i14, this.f312994f, interfaceC3048a, (i15 << 3) & 896);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-1880673961);
                C77051c0.m241742z(this.f312995g, this.f312993e, this.f312996h, interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m241743a(interfaceC2021k, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m241690A(TravelStoryCarouselQuery.WatchAllItem watchAllItem, InterfaceC74590v interfaceC74590v, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m241742z(watchAllItem, interfaceC74590v, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final void m241691B(final String str, final InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-671385462);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC2006f1) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-671385462, i15, -1, "com.eg.shareduicomponents.engagement.travelstory.Subtitle (TravelStoryCarouselComponent.kt:182)");
            }
            AbstractC52073a.c cVar = new AbstractC52073a.c(null, null, 0, null, 15, null);
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C18465v0.m46468a(str, cVar, C3519q2.m15206a(C1998d1.m7351n(companion, C1998d1.m7346i(interfaceC2006f1, (EnumC42771t) interfaceC3048aMo12172C.mo12231e(C3448c1.m14932m())), c18518c.m48461s5(interfaceC3048aMo12172C, i16), C1998d1.m7345h(interfaceC2006f1, (EnumC42771t) interfaceC3048aMo12172C.mo12231e(C3448c1.m14932m())), c18518c.m48120B5(interfaceC3048aMo12172C, i16)), "SUBTITLE_HOME_SCREEN_CAROUSEL"), 0, 0, null, interfaceC3048aMo12172C, (i15 & 14) | (AbstractC52073a.c.f208127f << 3), 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: v12.z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77051c0.m241692C(str, interfaceC2006f1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: C */
    public static final Unit m241692C(String str, InterfaceC2006f1 interfaceC2006f1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m241691B(str, interfaceC2006f1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final void m241693D(final InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2137779750);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(interfaceC2006f1) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2137779750, i15, -1, "com.eg.shareduicomponents.engagement.travelstory.SubtitleSkeleton (TravelStoryCarouselComponent.kt:198)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7351n = C1998d1.m7351n(companion, C1998d1.m7346i(interfaceC2006f1, (EnumC42771t) interfaceC3048aMo12172C.mo12231e(C3448c1.m14932m())), c18518c.m48461s5(interfaceC3048aMo12172C, i16), C1998d1.m7345h(interfaceC2006f1, (EnumC42771t) interfaceC3048aMo12172C.mo12231e(C3448c1.m14932m())), c18518c.m48120B5(interfaceC3048aMo12172C, i16));
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7351n);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C18449p0.m46231a(EnumC21643f.f74846d, null, null, interfaceC3048aMo12172C, 6, 6);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: v12.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77051c0.m241694E(interfaceC2006f1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: E */
    public static final Unit m241694E(InterfaceC2006f1 interfaceC2006f1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m241693D(interfaceC2006f1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final void m241695F(final InterfaceC2006f1 interfaceC2006f1, final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1086944924);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(interfaceC2006f1) ? 4 : 2) | i14;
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
                C3049b.m12472S(1086944924, i15, -1, "com.eg.shareduicomponents.engagement.travelstory.Title (TravelStoryCarouselComponent.kt:150)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18400a1.m45685a(C3519q2.m15206a(C1998d1.m7351n(companion, C1998d1.m7346i(interfaceC2006f1, (EnumC42771t) interfaceC3048aMo12172C.mo12231e(C3448c1.m14932m())), c18518c.m48461s5(interfaceC3048aMo12172C, i16), C1998d1.m7345h(interfaceC2006f1, (EnumC42771t) interfaceC3048aMo12172C.mo12231e(C3448c1.m14932m())), c18518c.m48112A5(interfaceC3048aMo12172C, i16)), "TITLE_HOME_SCREEN_CAROUSEL"), new EGDSTypographyAttributes(str, null, false, null, null, 0, 62, null), AbstractC52077e.g.f208213b, interfaceC3048a2, (EGDSTypographyAttributes.f58720g << 3) | (AbstractC52077e.g.f208222k << 6), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: v12.y
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77051c0.m241696G(interfaceC2006f1, str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: G */
    public static final Unit m241696G(InterfaceC2006f1 interfaceC2006f1, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m241695F(interfaceC2006f1, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final void m241697H(final InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(796981506);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(interfaceC2006f1) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(796981506, i15, -1, "com.eg.shareduicomponents.engagement.travelstory.TitleSkeleton (TravelStoryCarouselComponent.kt:170)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7351n = C1998d1.m7351n(companion, C1998d1.m7346i(interfaceC2006f1, (EnumC42771t) interfaceC3048aMo12172C.mo12231e(C3448c1.m14932m())), c18518c.m48461s5(interfaceC3048aMo12172C, i16), C1998d1.m7345h(interfaceC2006f1, (EnumC42771t) interfaceC3048aMo12172C.mo12231e(C3448c1.m14932m())), c18518c.m48112A5(interfaceC3048aMo12172C, i16));
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7351n);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C18449p0.m46231a(EnumC21643f.f74846d, null, null, interfaceC3048aMo12172C, 6, 6);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: v12.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77051c0.m241698I(interfaceC2006f1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: I */
    public static final Unit m241698I(InterfaceC2006f1 interfaceC2006f1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m241697H(interfaceC2006f1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final void m241699J(@NotNull final InterfaceC2006f1 paddingValues, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(paddingValues, "paddingValues");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1429775327);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(paddingValues) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1429775327, i15, -1, "com.eg.shareduicomponents.engagement.travelstory.TravelStoriesSkeleton (TravelStoryCarouselComponent.kt:90)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, paddingValues.getTop(), 0.0f, 0.0f, 13, null), "TRAVEL_STORY_CAROUSEL_COMPONENT_LOADING");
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
            int i16 = i15 & 14;
            m241697H(paddingValues, interfaceC3048aMo12172C, i16);
            m241693D(paddingValues, interfaceC3048aMo12172C, i16);
            m241737u(paddingValues, interfaceC3048aMo12172C, i16);
            m241712W(paddingValues, interfaceC3048aMo12172C, i16);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: v12.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77051c0.m241700K(paddingValues, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: K */
    public static final Unit m241700K(InterfaceC2006f1 interfaceC2006f1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m241699J(interfaceC2006f1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0120  */
    /* renamed from: L */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m241701L(@org.jetbrains.annotations.NotNull final uz2.AbstractC76863d<p353jl.TravelStoryCarouselQuery.Data> r8, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super java.lang.String, ? super java.lang.Integer, kotlin.Unit> r9, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r10, androidx.compose.foundation.layout.InterfaceC2006f1 r11, androidx.compose.runtime.InterfaceC3048a r12, final int r13, final int r14) {
        /*
            Method dump skipped, instructions count: 323
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C77051c0.m241701L(uz2.d, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, androidx.compose.foundation.layout.f1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: M */
    public static final Unit m241702M(AbstractC76863d abstractC76863d, Function2 function2, Function1 function1, InterfaceC2006f1 interfaceC2006f1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m241701L(abstractC76863d, function2, function1, interfaceC2006f1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01d8  */
    /* renamed from: N */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m241703N(androidx.compose.foundation.layout.InterfaceC2006f1 r20, @org.jetbrains.annotations.NotNull final p353jl.TravelStoryCarouselQuery.TravelStoryCarousel r21, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super java.lang.String, ? super java.lang.Integer, kotlin.Unit> r22, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 499
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C77051c0.m241703N(androidx.compose.foundation.layout.f1, jl.f$e, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: O */
    public static final Unit m241704O(InterfaceC2006f1 interfaceC2006f1, TravelStoryCarouselQuery.TravelStoryCarousel travelStoryCarousel, Function2 function2, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m241703N(interfaceC2006f1, travelStoryCarousel, function2, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final void m241705P(final List<TravelStoryCarouselQuery.Carousel> list, final TravelStoryCarouselQuery.WatchAllItem watchAllItem, final ClientSideAnalytics clientSideAnalytics, final InterfaceC74590v interfaceC74590v, final Function2<? super String, ? super Integer, Unit> function2, final Function1<? super String, Unit> function1, final InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, final int i14) {
        List<TravelStoryCarouselQuery.Carousel> list2;
        int i15;
        TravelStoryCarouselQuery.WatchAllItem watchAllItem2;
        Function2<? super String, ? super Integer, Unit> function22;
        Function1<? super String, Unit> function12;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(308239656);
        if ((i14 & 6) == 0) {
            list2 = list;
            i15 = (interfaceC3048aMo12172C.mo12203Q(list2) ? 4 : 2) | i14;
        } else {
            list2 = list;
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            watchAllItem2 = watchAllItem;
            i15 |= interfaceC3048aMo12172C.mo12203Q(watchAllItem2) ? 32 : 16;
        } else {
            watchAllItem2 = watchAllItem;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(clientSideAnalytics) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            function22 = function2;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function22) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            function22 = function2;
        }
        if ((196608 & i14) == 0) {
            function12 = function1;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function12) ? 131072 : 65536;
        } else {
            function12 = function1;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC2006f1) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((599187 & i15) == 599186 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(308239656, i15, -1, "com.eg.shareduicomponents.engagement.travelstory.TravelStoryCarouselStories (TravelStoryCarouselComponent.kt:218)");
            }
            interfaceC3048aMo12172C.mo12271u(1082017339);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53473n2.m167575a(0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53434f1 interfaceC53434f1 = (InterfaceC53434f1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1082018971);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53473n2.m167575a(0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53434f1 interfaceC53434f12 = (InterfaceC53434f1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            int size = list2.size() + 1;
            DefaultConstructorMarker defaultConstructorMarker = null;
            Modifier modifierM7350m = C1998d1.m7350m(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48461s5(interfaceC3048aMo12172C, C18518c.f60318b), 1, null);
            interfaceC3048aMo12172C.mo12271u(1082026075);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: v12.t
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C77051c0.m241706Q(interfaceC53434f1, interfaceC53434f12, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM14150a = C3343t0.m14150a(modifierM7350m, (Function1) objMo12199O3);
            ComposableSize composableSize = new ComposableSize(interfaceC53434f12.getIntValue(), interfaceC53434f1.getIntValue());
            interfaceC3048aMo12172C.mo12271u(1082039208);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) | interfaceC3048aMo12172C.mo12203Q(clientSideAnalytics);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function0() { // from class: v12.u
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C77051c0.m241707R(interfaceC74590v, clientSideAnalytics);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C46540c.m146582g(size, C3519q2.m15206a(C78233p.m245735z(modifierM14150a, "TRAVEL_STORY_CAROUSEL", composableSize, false, false, true, null, (Function0) objMo12199O4, 44, null), "HOME_SCREEN_CAROUSEL"), null, null, new CarouselFreeScrollVisibleItemStyle(2, 2, 3), null, new AbstractC53901a.a(C1998d1.m7346i(interfaceC2006f1, (EnumC42771t) interfaceC3048aMo12172C.mo12231e(C3448c1.m14932m())), C1998d1.m7346i(interfaceC2006f1, (EnumC42771t) interfaceC3048aMo12172C.mo12231e(C3448c1.m14932m())), C1998d1.m7346i(interfaceC2006f1, (EnumC42771t) interfaceC3048aMo12172C.mo12231e(C3448c1.m14932m())), defaultConstructorMarker), null, false, false, null, null, null, null, C76975c.m241308e(-1300135233, true, new a(list, interfaceC74590v, function22, watchAllItem2, function12), interfaceC3048aMo12172C, 54), interfaceC3048a2, (CarouselFreeScrollVisibleItemStyle.f216068d << 12) | (AbstractC53901a.a.f216054e << 18), 24576, 16300);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: v12.v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77051c0.m241708S(list, watchAllItem, clientSideAnalytics, interfaceC74590v, function2, function1, interfaceC2006f1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: Q */
    public static final Unit m241706Q(InterfaceC53434f1 interfaceC53434f1, InterfaceC53434f1 interfaceC53434f12, InterfaceC3348w layout) {
        Intrinsics.checkNotNullParameter(layout, "layout");
        interfaceC53434f1.setIntValue(C42769r.m134846g(layout.mo14052b()));
        interfaceC53434f12.setIntValue(C42769r.m134845f(layout.mo14052b()));
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final Unit m241707R(InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics) {
        C77054d0.INSTANCE.m241745b(interfaceC74590v, clientSideAnalytics);
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final Unit m241708S(List list, TravelStoryCarouselQuery.WatchAllItem watchAllItem, ClientSideAnalytics clientSideAnalytics, InterfaceC74590v interfaceC74590v, Function2 function2, Function1 function1, InterfaceC2006f1 interfaceC2006f1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m241705P(list, watchAllItem, clientSideAnalytics, interfaceC74590v, function2, function1, interfaceC2006f1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: T */
    public static final void m241709T(final TravelStoryCarouselQuery.WatchMoreVideosLink watchMoreVideosLink, final Function1<? super String, Unit> function1, final InterfaceC74590v interfaceC74590v, final InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        String text;
        AbstractC72106j cVar;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1635246877);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(watchMoreVideosLink) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC2006f1) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1635246877, i15, -1, "com.eg.shareduicomponents.engagement.travelstory.WatchMoreVideosLink (TravelStoryCarouselComponent.kt:323)");
            }
            final ClientSideAnalytics clientSideAnalytics = watchMoreVideosLink.getEGDSStandardLink().getAction().getAnalytics().getClientSideAnalytics();
            EGDSStandardLink.Icon icon = watchMoreVideosLink.getEGDSStandardLink().getIcon();
            String token = icon != null ? icon.getToken() : null;
            interfaceC3048aMo12172C.mo12271u(-756883450);
            Integer numM195972m = token == null ? null : C62963h.m195972m(token, token, interfaceC3048aMo12172C, 0, 0);
            interfaceC3048aMo12172C.mo12262r();
            if (numM195972m != null) {
                EGDSStandardLink eGDSStandardLink = watchMoreVideosLink.getEGDSStandardLink();
                text = eGDSStandardLink != null ? eGDSStandardLink.getText() : null;
                cVar = new AbstractC72106j.d(text == null ? "" : text, EnumC72105i.f289076g, false, false, numM195972m.intValue(), null, 44, null);
            } else {
                EGDSStandardLink eGDSStandardLink2 = watchMoreVideosLink.getEGDSStandardLink();
                text = eGDSStandardLink2 != null ? eGDSStandardLink2.getText() : null;
                cVar = new AbstractC72106j.c(text == null ? "" : text, EnumC72105i.f289076g, false, false, 0.0f, 0, null, 124, null);
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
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
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(companion, C1998d1.m7346i(interfaceC2006f1, (EnumC42771t) interfaceC3048aMo12172C.mo12231e(C3448c1.m14932m())), C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b), C1998d1.m7345h(interfaceC2006f1, (EnumC42771t) interfaceC3048aMo12172C.mo12231e(C3448c1.m14932m())), 0.0f, 8, null), "WATCH_MORE_VIDEOS_LINK");
            interfaceC3048aMo12172C.mo12271u(1904572949);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(watchMoreVideosLink) | ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) | interfaceC3048aMo12172C.mo12203Q(clientSideAnalytics);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: v12.w
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C77051c0.m241710U(function1, watchMoreVideosLink, interfaceC74590v, clientSideAnalytics);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18409b0.m45711a(cVar, modifierM15206a, (Function0) objMo12199O, false, interfaceC3048aMo12172C, AbstractC72106j.f289082j, 8);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: v12.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77051c0.m241711V(watchMoreVideosLink, function1, interfaceC74590v, interfaceC2006f1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: U */
    public static final Unit m241710U(Function1 function1, TravelStoryCarouselQuery.WatchMoreVideosLink watchMoreVideosLink, InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics) {
        function1.invoke(watchMoreVideosLink.getEGDSStandardLink().getAction().getResource().getValue());
        C77054d0.INSTANCE.m241745b(interfaceC74590v, clientSideAnalytics);
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final Unit m241711V(TravelStoryCarouselQuery.WatchMoreVideosLink watchMoreVideosLink, Function1 function1, InterfaceC74590v interfaceC74590v, InterfaceC2006f1 interfaceC2006f1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m241709T(watchMoreVideosLink, function1, interfaceC74590v, interfaceC2006f1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: W */
    public static final void m241712W(final InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1979934494);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(interfaceC2006f1) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1979934494, i15, -1, "com.eg.shareduicomponents.engagement.travelstory.WatchMoreVideosSkeleton (TravelStoryCarouselComponent.kt:355)");
            }
            Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, C1998d1.m7346i(interfaceC2006f1, (EnumC42771t) interfaceC3048aMo12172C.mo12231e(C3448c1.m14932m())), C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b), C1998d1.m7345h(interfaceC2006f1, (EnumC42771t) interfaceC3048aMo12172C.mo12231e(C3448c1.m14932m())), 0.0f, 8, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C18449p0.m46231a(EnumC21643f.f74846d, null, null, interfaceC3048aMo12172C, 6, 6);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: v12.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77051c0.m241713X(interfaceC2006f1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: X */
    public static final Unit m241713X(InterfaceC2006f1 interfaceC2006f1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m241712W(interfaceC2006f1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: a0 */
    public static final InterfaceC2006f1 m241717a0(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1909656011);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1909656011, i14, -1, "com.eg.shareduicomponents.engagement.travelstory.defaultPadding (TravelStoryCarouselComponent.kt:58)");
        }
        InterfaceC2006f1 interfaceC2006f1M7340c = C1998d1.m7340c(C18518c.f60317a.m48144E5(interfaceC3048a, C18518c.f60318b), 0.0f, 2, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC2006f1M7340c;
    }

    /* renamed from: s */
    public static final void m241735s(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1603487577);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1603487577, i14, -1, "com.eg.shareduicomponents.engagement.travelstory.CarouselCardSkeleton (TravelStoryCarouselComponent.kt:306)");
            }
            EnumC21643f enumC21643f = EnumC21643f.f74848f;
            EnumC21639b enumC21639b = EnumC21639b.f74831e;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            C18449p0.m46231a(enumC21643f, enumC21639b, new AbstractC21638a.SizeValue(c18518c.m48255S4(interfaceC3048aMo12172C, i15), c18518c.m48175I4(interfaceC3048aMo12172C, i15), null), interfaceC3048aMo12172C, (AbstractC21638a.SizeValue.f74827c << 6) | 54, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: v12.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77051c0.m241736t(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m241736t(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m241735s(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final void m241737u(final InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1116984798);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(interfaceC2006f1) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1116984798, i15, -1, "com.eg.shareduicomponents.engagement.travelstory.CarouselSkeleton (TravelStoryCarouselComponent.kt:275)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7351n = C1998d1.m7351n(companion, C1998d1.m7346i(interfaceC2006f1, (EnumC42771t) interfaceC3048aMo12172C.mo12231e(C3448c1.m14932m())), c18518c.m48461s5(interfaceC3048aMo12172C, i16), C1998d1.m7345h(interfaceC2006f1, (EnumC42771t) interfaceC3048aMo12172C.mo12231e(C3448c1.m14932m())), c18518c.m48120B5(interfaceC3048aMo12172C, i16));
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            Modifier modifierM7564H = C2043r1.m7564H(modifierM7351n, companion2.m12808k(), true);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), companion2.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7564H);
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
            m241735s(interfaceC3048aMo12172C, 0);
            C2049t1.m7612a(C2043r1.m7557A(companion, c18518c.m48128C5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            m241735s(interfaceC3048aMo12172C, 0);
            C2049t1.m7612a(C2043r1.m7557A(companion, c18518c.m48128C5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            m241735s(interfaceC3048aMo12172C, 0);
            C2049t1.m7612a(C2043r1.m7557A(companion, c18518c.m48128C5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            m241735s(interfaceC3048aMo12172C, 0);
            C2049t1.m7612a(C2043r1.m7557A(companion, c18518c.m48128C5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            m241735s(interfaceC3048aMo12172C, 0);
            C2049t1.m7612a(C2043r1.m7557A(companion, c18518c.m48128C5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            m241735s(interfaceC3048aMo12172C, 0);
            C2049t1.m7612a(C2043r1.m7557A(companion, c18518c.m48128C5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            m241735s(interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: v12.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77051c0.m241738v(interfaceC2006f1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final Unit m241738v(InterfaceC2006f1 interfaceC2006f1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m241737u(interfaceC2006f1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final void m241739w(TravelStoryVideoData travelStoryVideoData, final InterfaceC74590v interfaceC74590v, final int i14, final Function2<? super String, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        int i17;
        Function2<? super String, ? super Integer, Unit> function22;
        final TravelStoryVideoData travelStoryVideoData2 = travelStoryVideoData;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1723170919);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(travelStoryVideoData2) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i17 = i14;
            i16 |= interfaceC3048aMo12172C.mo12283y(i17) ? 256 : 128;
        } else {
            i17 = i14;
        }
        if ((i15 & 3072) == 0) {
            function22 = function2;
            i16 |= interfaceC3048aMo12172C.mo12203Q(function22) ? 2048 : 1024;
        } else {
            function22 = function2;
        }
        int i18 = i16;
        if ((i18 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1723170919, i18, -1, "com.eg.shareduicomponents.engagement.travelstory.ItemCustomVideoCarousel (TravelStoryCarouselComponent.kt:371)");
            }
            final ClientSideAnalytics thumbnailClickAnalytics = travelStoryVideoData2.getThumbnailClickAnalytics();
            Modifier modifierM7568c = C2043r1.m7568c(C2043r1.m7572g(Modifier.INSTANCE, 1.0f), 0.37f);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7568c);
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
            String thumbnail = travelStoryVideoData2.getThumbnail();
            interfaceC3048aMo12172C.mo12271u(-1383288570);
            if (thumbnail != null) {
                interfaceC3048aMo12172C.mo12271u(418159400);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) | interfaceC3048aMo12172C.mo12203Q(thumbnailClickAnalytics) | ((i18 & 7168) == 2048) | interfaceC3048aMo12172C.mo12203Q(travelStoryVideoData2) | ((i18 & 896) == 256);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    final int i19 = i17;
                    final Function2<? super String, ? super Integer, Unit> function23 = function22;
                    Function0 function0 = new Function0() { // from class: v12.b0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C77051c0.m241740x(interfaceC74590v, thumbnailClickAnalytics, function23, travelStoryVideoData2, i19);
                        }
                    };
                    travelStoryVideoData2 = travelStoryVideoData2;
                    interfaceC3048aMo12172C.mo12187I(function0);
                    objMo12199O = function0;
                }
                interfaceC3048aMo12172C.mo12262r();
                C77104x0.m241851c(travelStoryVideoData2, (Function0) objMo12199O, interfaceC3048aMo12172C, i18 & 14);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: v12.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77051c0.m241741y(travelStoryVideoData2, interfaceC74590v, i14, function2, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final Unit m241740x(InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics, Function2 function2, TravelStoryVideoData travelStoryVideoData, int i14) {
        C77054d0.Companion companion = C77054d0.INSTANCE;
        companion.m241745b(interfaceC74590v, clientSideAnalytics);
        String actionResource = travelStoryVideoData.getActionResource();
        if (actionResource == null) {
            actionResource = "";
        }
        function2.invoke(companion.m241744a(actionResource), Integer.valueOf(i14));
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m241741y(TravelStoryVideoData travelStoryVideoData, InterfaceC74590v interfaceC74590v, int i14, Function2 function2, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m241739w(travelStoryVideoData, interfaceC74590v, i14, function2, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final void m241742z(final TravelStoryCarouselQuery.WatchAllItem watchAllItem, final InterfaceC74590v interfaceC74590v, final Function1<? super String, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1697101902);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(watchAllItem) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1697101902, i15, -1, "com.eg.shareduicomponents.engagement.travelstory.ItemWatchAll (TravelStoryCarouselComponent.kt:397)");
            }
            Modifier modifierM7568c = C2043r1.m7568c(C2043r1.m7572g(Modifier.INSTANCE, 1.0f), 0.37f);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7568c);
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
            C77082m1.m241799e(watchAllItem, interfaceC74590v, function1, interfaceC3048aMo12172C, i15 & 1022);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: v12.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77051c0.m241690A(watchAllItem, interfaceC74590v, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
