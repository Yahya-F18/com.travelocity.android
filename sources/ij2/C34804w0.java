package ij2;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2012h;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bd3.AbstractC6420a;
import bd3.AbstractC6422c;
import ca3.C7810a;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.egds.tokens.C18522g;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import db3.C21571b;
import db3.C21575f;
import db3.C21584o;
import db3.EGDSColorTheme;
import ge.EgdsStandardBadge;
import ij2.C34804w0;
import java.util.List;
import jj2.C37002a;
import jj2.C37003b;
import jj2.C37004c;
import ke.ClientSideAnalytics;
import kotlin.C20502s;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53473n2;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lj2.C44106o;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import od0.VideoExperienceCarousalQuery;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p307i2.C33529t;
import p396l2.C42769r;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import qd0.VideoExperienceAnalyticEventV2Fragment;
import qd0.VideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment;
import qd0.VideoExperienceImmersiveInteractionAnalyticsV2VideosCarousalFragment;
import re3.C65325a;
import rz2.C66903q;
import s72.C68042r;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vb3.AbstractC77610d;
import vb3.EnumC77608b;
import ve3.EGDSTeamVideoGestureControlsParams;
import vq1.C78233p;
import vq1.ComposableSize;
import xa3.C81911b;

/* compiled from: VideoExperienceCarouselView.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001d\u001aE\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a;\u0010\r\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b\r\u0010\u000e\u001aE\u0010\u0018\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\b2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\n0\u0016H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0017\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a!\u0010\u001e\u001a\u00020\n2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001a\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u000f\u0010 \u001a\u00020\nH\u0007¢\u0006\u0004\b \u0010!\u001a\u0019\u0010\"\u001a\u00020\n2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\"\u0010#\u001a\u0017\u0010$\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u0010H\u0007¢\u0006\u0004\b$\u0010\u001c\u001a\u0017\u0010%\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u0010H\u0007¢\u0006\u0004\b%\u0010\u001c\u001a\u0017\u0010&\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u0010H\u0007¢\u0006\u0004\b&\u0010\u001c\u001a\u0017\u0010'\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u0010H\u0007¢\u0006\u0004\b'\u0010\u001c\u001a\u001f\u0010*\u001a\u00020\u00042\u0006\u0010(\u001a\u00020\u00132\u0006\u0010)\u001a\u00020\u0013H\u0002¢\u0006\u0004\b*\u0010+¨\u00063²\u0006\u000e\u0010(\u001a\u00020\u00138\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010)\u001a\u00020\u00138\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010,\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010-\u001a\u00020\b8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010.\u001a\u00020\u00138\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010/\u001a\u00020\b8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00100\u001a\u00020\u00138\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00101\u001a\u00020\u00138\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00102\u001a\u00020\u00138\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "carouselModifier", "Lod0/a$v0;", "videoExperienceCarouselData", "", "creatorHandle", "", "filteredVideoIds", "", "isFiltered", "", "P", "(Landroidx/compose/ui/Modifier;Lod0/a$v0;Ljava/lang/String;Ljava/util/List;ZLandroidx/compose/runtime/a;II)V", "p", "(Lod0/a$v0;Ljava/lang/String;Ljava/util/List;ZLandroidx/compose/runtime/a;II)V", "data", "Lod0/a$u0;", "carouselItem", "autoPlay", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "watchAllCard", "Lkotlin/Function0;", "onItemClicked", "Y", "(Lod0/a$v0;Lod0/a$u0;ZIZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "video", "E", "(Lod0/a$u0;Landroidx/compose/runtime/a;I)V", "watchAllText", "R", "(Ljava/lang/String;Lod0/a$u0;Landroidx/compose/runtime/a;I)V", "U", "(Landroidx/compose/runtime/a;I)V", "W", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "L", "H", "J", "N", "visibleIndex", "previousIndex", "l0", "(II)Ljava/lang/String;", "scrollDirection", "carouselIsInView", "indexClicked", "fullPlayerView", "videoCardWidth", "videoCardHeight", "boxHeight", "one-graph-experience_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ij2.w0 */
/* loaded from: classes2.dex */
public final class C34804w0 {

    /* compiled from: VideoExperienceCarouselView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ij2.w0$a */
    public static final class a implements Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<VideoExperienceCarousalQuery.VideoElement> f132278d;

        /* renamed from: e */
        public final /* synthetic */ VideoExperienceCarousalQuery.VideoExperienceCarousal f132279e;

        /* renamed from: f */
        public final /* synthetic */ boolean f132280f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53434f1 f132281g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f132282h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f132283i;

        public a(List<VideoExperienceCarousalQuery.VideoElement> list, VideoExperienceCarousalQuery.VideoExperienceCarousal videoExperienceCarousal, boolean z14, InterfaceC53434f1 interfaceC53434f1, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53449i1<Boolean> interfaceC53449i12) {
            this.f132278d = list;
            this.f132279e = videoExperienceCarousal;
            this.f132280f = z14;
            this.f132281g = interfaceC53434f1;
            this.f132282h = interfaceC53449i1;
            this.f132283i = interfaceC53449i12;
        }

        /* renamed from: h */
        public static final Unit m103695h(int i14, InterfaceC53434f1 interfaceC53434f1, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12) {
            C34804w0.m103688u(interfaceC53434f1, i14);
            C34804w0.m103690w(interfaceC53449i1, true);
            C34804w0.m103686s(interfaceC53449i12, false);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m103696g(InterfaceC2021k EGDSCarousel, final int i14, InterfaceC3048a interfaceC3048a, int i15) {
            Intrinsics.checkNotNullParameter(EGDSCarousel, "$this$EGDSCarousel");
            if ((i15 & 48) == 0) {
                i15 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i15 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1830950436, i15, -1, "com.eg.shareduicomponents.oneGraphExperience.videoExperience.carousel.VideoContent.<anonymous> (VideoExperienceCarouselView.kt:225)");
            }
            VideoExperienceCarousalQuery.VideoElement videoElement = this.f132278d.get(i14);
            VideoExperienceCarousalQuery.VideoExperienceCarousal videoExperienceCarousal = this.f132279e;
            boolean z14 = this.f132280f;
            interfaceC3048a.mo12271u(2029539147);
            boolean z15 = (i15 & 112) == 32;
            final InterfaceC53434f1 interfaceC53434f1 = this.f132281g;
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f132282h;
            final InterfaceC53449i1<Boolean> interfaceC53449i12 = this.f132283i;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: ij2.v0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C34804w0.a.m103695h(i14, interfaceC53434f1, interfaceC53449i1, interfaceC53449i12);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C34804w0.m103654Y(videoExperienceCarousal, videoElement, true, i14, z14, (Function0) objMo12199O, interfaceC3048a, ((i15 << 6) & 7168) | 384);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m103696g(interfaceC2021k, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: VideoExperienceCarouselView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ij2.w0$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ VideoExperienceCarousalQuery.VideoElement f132284d;

        public b(VideoExperienceCarousalQuery.VideoElement videoElement) {
            this.f132284d = videoElement;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m103698h(InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m103699g(InterfaceC3048a interfaceC3048a, int i14) {
            VideoExperienceCarousalQuery.Badge badge;
            EgdsStandardBadge egdsStandardBadge;
            VideoExperienceCarousalQuery.Badge badge2;
            EgdsStandardBadge egdsStandardBadge2;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1699816098, i14, -1, "com.eg.shareduicomponents.oneGraphExperience.videoExperience.carousel.VideoExperienceCarouselOverlayBadge.<anonymous> (VideoExperienceCarouselView.kt:487)");
            }
            VideoExperienceCarousalQuery.Rating rating = this.f132284d.getRating();
            String text = (rating == null || (badge2 = rating.getBadge()) == null || (egdsStandardBadge2 = badge2.getEgdsStandardBadge()) == null) ? null : egdsStandardBadge2.getText();
            VideoExperienceCarousalQuery.Rating rating2 = this.f132284d.getRating();
            AbstractC77610d.Standard standard = new AbstractC77610d.Standard(C37002a.m110540a((rating2 == null || (badge = rating2.getBadge()) == null || (egdsStandardBadge = badge.getEgdsStandardBadge()) == null) ? null : egdsStandardBadge.getTheme()), EnumC77608b.f316456j);
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "VideoExperienceCarouselOverlayBadge");
            interfaceC3048a.mo12271u(-1602264879);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ij2.x0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C34804w0.b.m103698h((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C7810a.m32195a(standard, FocusableKt.m6657c(C77028m.m241495c(modifierM15206a, (Function1) objMo12199O), false, null, 2, null), text, null, null, interfaceC3048a, AbstractC77610d.Standard.f316509e, 24);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m103699g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: VideoExperienceCarouselView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ij2.w0$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f132285d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f132286e;

        /* renamed from: f */
        public final /* synthetic */ boolean f132287f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74590v f132288g;

        /* renamed from: h */
        public final /* synthetic */ VideoExperienceCarousalQuery.VideoExperienceCarousal f132289h;

        /* renamed from: i */
        public final /* synthetic */ C37004c f132290i;

        /* renamed from: j */
        public final /* synthetic */ VideoExperienceCarousalQuery.VideoElement f132291j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC53434f1 f132292k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC53434f1 f132293l;

        /* renamed from: m */
        public final /* synthetic */ boolean f132294m;

        /* compiled from: VideoExperienceCarouselView.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: ij2.w0$c$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ VideoExperienceCarousalQuery.VideoElement f132295d;

            public a(VideoExperienceCarousalQuery.VideoElement videoElement) {
                this.f132295d = videoElement;
            }

            /* renamed from: a */
            public final void m103713a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1864557626, i14, -1, "com.eg.shareduicomponents.oneGraphExperience.videoExperience.carousel.VideoSurfacePhoneContainer.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (VideoExperienceCarouselView.kt:354)");
                }
                C34804w0.m103634E(this.f132295d, interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m103713a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public c(int i14, Function0<Unit> function0, boolean z14, InterfaceC74590v interfaceC74590v, VideoExperienceCarousalQuery.VideoExperienceCarousal videoExperienceCarousal, C37004c c37004c, VideoExperienceCarousalQuery.VideoElement videoElement, InterfaceC53434f1 interfaceC53434f1, InterfaceC53434f1 interfaceC53434f12, boolean z15) {
            this.f132285d = i14;
            this.f132286e = function0;
            this.f132287f = z14;
            this.f132288g = interfaceC74590v;
            this.f132289h = videoExperienceCarousal;
            this.f132290i = c37004c;
            this.f132291j = videoElement;
            this.f132292k = interfaceC53434f1;
            this.f132293l = interfaceC53434f12;
            this.f132294m = z15;
        }

        /* renamed from: C */
        public static final Unit m103700C(Function0 function0, boolean z14, int i14, InterfaceC74590v interfaceC74590v, VideoExperienceCarousalQuery.VideoExperienceCarousal videoExperienceCarousal, VideoExperienceCarousalQuery.VideoElement videoElement, C37004c c37004c) {
            VideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment videoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment;
            VideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment.CarouselItemSelected carouselItemSelected;
            VideoExperienceImmersiveInteractionAnalyticsV2VideosCarousalFragment videoExperienceImmersiveInteractionAnalyticsV2VideosCarousalFragment;
            VideoExperienceImmersiveInteractionAnalyticsV2VideosCarousalFragment.WatchAllSelected watchAllSelected;
            function0.invoke();
            VideoExperienceAnalyticEventV2Fragment videoExperienceAnalyticEventV2Fragment = null;
            if (z14 && i14 == 5) {
                C68042r.m213549l(interfaceC74590v, C37003b.m110548h(videoExperienceCarousal.getWatchAllAnalytics()));
                VideoExperienceCarousalQuery.InteractionAnalyticsV2 interactionAnalyticsV2 = videoExperienceCarousal.getInteractionAnalyticsV2();
                if (interactionAnalyticsV2 != null && (videoExperienceImmersiveInteractionAnalyticsV2VideosCarousalFragment = interactionAnalyticsV2.getVideoExperienceImmersiveInteractionAnalyticsV2VideosCarousalFragment()) != null && (watchAllSelected = videoExperienceImmersiveInteractionAnalyticsV2VideosCarousalFragment.getWatchAllSelected()) != null) {
                    videoExperienceAnalyticEventV2Fragment = watchAllSelected.getVideoExperienceAnalyticEventV2Fragment();
                }
                if (videoExperienceAnalyticEventV2Fragment != null) {
                    c37004c.m110554f("Travel Shop", videoExperienceAnalyticEventV2Fragment.getPayload());
                }
            } else {
                ClientSideAnalytics clientSideAnalyticsM110542b = C37003b.m110542b(videoElement.m179091b(), "VideoExperienceCarouselVideo");
                if (clientSideAnalyticsM110542b != null) {
                    C68042r.m213549l(interfaceC74590v, clientSideAnalyticsM110542b);
                }
                VideoExperienceCarousalQuery.InteractionAnalyticsV21 interactionAnalyticsV22 = videoExperienceCarousal.m179127m().get(i14).getInteractionAnalyticsV2();
                if (interactionAnalyticsV22 != null && (videoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment = interactionAnalyticsV22.getVideoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment()) != null && (carouselItemSelected = videoExperienceImmersiveInteractionAnalyticsV2VideoElementFragment.getCarouselItemSelected()) != null) {
                    videoExperienceAnalyticEventV2Fragment = carouselItemSelected.getVideoExperienceAnalyticEventV2Fragment();
                }
                if (videoExperienceAnalyticEventV2Fragment != null) {
                    c37004c.m110551c("Travel Shop", videoExperienceAnalyticEventV2Fragment.getPayload());
                }
            }
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: n */
        public static final Unit m103706n(InterfaceC53434f1 interfaceC53434f1, InterfaceC53434f1 interfaceC53434f12, InterfaceC3348w layoutCoordinates) {
            Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
            C34804w0.m103661c0(interfaceC53434f1, C42769r.m134845f(layoutCoordinates.mo14052b()));
            C34804w0.m103657a0(interfaceC53434f12, C42769r.m134846g(layoutCoordinates.mo14052b()));
            return Unit.f159932a;
        }

        /* renamed from: r */
        public static final int m103707r(InterfaceC53449i1<Integer> interfaceC53449i1) {
            return interfaceC53449i1.getValue().intValue();
        }

        /* renamed from: v */
        public static final void m103708v(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
            interfaceC53449i1.setValue(Integer.valueOf(i14));
        }

        /* renamed from: w */
        public static final Unit m103709w(InterfaceC53449i1 interfaceC53449i1, InterfaceC3348w it) {
            Intrinsics.checkNotNullParameter(it, "it");
            m103708v(interfaceC53449i1, C42769r.m134845f(it.mo14052b()));
            return Unit.f159932a;
        }

        /* renamed from: x */
        public static final Unit m103710x(InterfaceC53449i1 interfaceC53449i1, InterfaceC3348w it) {
            Intrinsics.checkNotNullParameter(it, "it");
            m103708v(interfaceC53449i1, C42769r.m134845f(it.mo14052b()));
            return Unit.f159932a;
        }

        /* renamed from: y */
        public static final Unit m103711y() {
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m103712m(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        /* renamed from: m */
        public final void m103712m(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(960977285, i14, -1, "com.eg.shareduicomponents.oneGraphExperience.videoExperience.carousel.VideoSurfacePhoneContainer.<anonymous> (VideoExperienceCarouselView.kt:259)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C3080h.m12843a(C2012h.m7454a(C2043r1.m7557A(companion, c18518c.m48199L4(interfaceC3048a, i15)), 0.75f, true), C2329e.m8720d(c18518c.m48377i1(interfaceC3048a, i15))), "VideoSurfacePhoneContainer");
            interfaceC3048a.mo12271u(-1502291109);
            final InterfaceC53434f1 interfaceC53434f1 = this.f132292k;
            final InterfaceC53434f1 interfaceC53434f12 = this.f132293l;
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = new Function1() { // from class: ij2.y0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C34804w0.c.m103706n(interfaceC53434f1, interfaceC53434f12, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM14150a = C3343t0.m14150a(modifierM15206a, (Function1) objMo12199O);
            String str = "CarouselCard" + this.f132285d;
            ComposableSize composableSize = new ComposableSize(C34804w0.m103659b0(this.f132292k) / 2, C34804w0.m103655Z(this.f132293l) / 2);
            interfaceC3048a.mo12271u(-1502273488);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = new Function0() { // from class: ij2.z0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C34804w0.c.m103711y();
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM245735z = C78233p.m245735z(modifierM14150a, str, composableSize, false, false, true, null, (Function0) objMo12199O2, 36, null);
            interfaceC3048a.mo12271u(-1502270729);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f132286e) | interfaceC3048a.mo12274v(this.f132287f) | interfaceC3048a.mo12283y(this.f132285d) | interfaceC3048a.mo12203Q(this.f132288g) | interfaceC3048a.mo12203Q(this.f132289h) | interfaceC3048a.mo12203Q(this.f132290i) | interfaceC3048a.mo12203Q(this.f132291j);
            final Function0<Unit> function0 = this.f132286e;
            final boolean z14 = this.f132287f;
            final int i16 = this.f132285d;
            final InterfaceC74590v interfaceC74590v = this.f132288g;
            final VideoExperienceCarousalQuery.VideoExperienceCarousal videoExperienceCarousal = this.f132289h;
            final VideoExperienceCarousalQuery.VideoElement videoElement = this.f132291j;
            final C37004c c37004c = this.f132290i;
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O3 == companion2.m12453a()) {
                objMo12199O3 = new Function0() { // from class: ij2.a1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C34804w0.c.m103700C(function0, z14, i16, interfaceC74590v, videoExperienceCarousal, videoElement, c37004c);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM8471d = C2258n.m8471d(modifierM245735z, false, null, null, (Function0) objMo12199O3, 7, null);
            VideoExperienceCarousalQuery.VideoElement videoElement2 = this.f132291j;
            boolean z15 = this.f132294m;
            boolean z16 = this.f132287f;
            int i17 = this.f132285d;
            VideoExperienceCarousalQuery.VideoExperienceCarousal videoExperienceCarousal2 = this.f132289h;
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion3.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM8471d);
            InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C65325a.m204362c(C3519q2.m15206a(companion, "EGDSTeamVideoGestureControls"), new EGDSTeamVideoGestureControlsParams(videoElement2.getShortVideoUrl(), z15, 0.0f), z15, true, false, false, null, null, null, interfaceC3048a, (EGDSTeamVideoGestureControlsParams.f317124d << 3) | 3078, 496);
            interfaceC3048a.mo12271u(-590010678);
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (objMo12199O4 == companion2.m12453a()) {
                objMo12199O4 = C53513x2.m167685f(0, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O4);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O4;
            interfaceC3048a.mo12262r();
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), companion3.m12808k(), interfaceC3048a, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, companion);
            Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
            C2044s c2044s = C2044s.f10280a;
            if (z16 && i17 == 5) {
                interfaceC3048a.mo12271u(-1604343744);
                Modifier modifierM7571f = C2043r1.m7571f(companion, 0.0f, 1, null);
                interfaceC3048a.mo12271u(-2129958487);
                Object objMo12199O5 = interfaceC3048a.mo12199O();
                if (objMo12199O5 == companion2.m12453a()) {
                    objMo12199O5 = new Function1() { // from class: ij2.b1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C34804w0.c.m103709w(interfaceC53449i1, (InterfaceC3348w) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O5);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM14150a2 = C3343t0.m14150a(modifierM7571f, (Function1) objMo12199O5);
                InterfaceC3321k0 interfaceC3321k0M7207h2 = BoxKt.m7207h(companion3.m12812o(), false);
                int iM167445a3 = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a.mo12239i();
                Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a, modifierM14150a2);
                Function0<InterfaceC3377c> function0M14357a3 = companion4.m14357a();
                if (interfaceC3048a.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a.mo12250n();
                if (interfaceC3048a.getInserting()) {
                    interfaceC3048a.mo12213V(function0M14357a3);
                } else {
                    interfaceC3048a.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048a);
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7207h2, companion4.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion4.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion4.m14358b();
                if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                    interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                    interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
                }
                C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion4.m14362f());
                C44106o.m138600o(C3519q2.m15206a(c2024l.mo7508d(C2043r1.m7574i(C2043r1.m7573h(companion, 0.0f, 1, null), C20502s.m59796c((int) (m103707r(interfaceC53449i1) * 0.4f), null, interfaceC3048a, 0, 1)), companion3.m12799b()), "VideoExperienceCarouselWatchAllScrim"), interfaceC3048a, 0, 0);
                C34804w0.m103647R(videoExperienceCarousal2.getWatchAllText(), videoElement2, interfaceC3048a, 0);
                interfaceC3048a.mo12244l();
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-1603576928);
                Modifier modifierM7571f2 = C2043r1.m7571f(companion, 0.0f, 1, null);
                interfaceC3048a.mo12271u(-2129934007);
                Object objMo12199O6 = interfaceC3048a.mo12199O();
                if (objMo12199O6 == companion2.m12453a()) {
                    objMo12199O6 = new Function1() { // from class: ij2.c1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C34804w0.c.m103710x(interfaceC53449i1, (InterfaceC3348w) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O6);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM14150a3 = C3343t0.m14150a(modifierM7571f2, (Function1) objMo12199O6);
                InterfaceC3321k0 interfaceC3321k0M7207h3 = BoxKt.m7207h(companion3.m12812o(), false);
                int iM167445a4 = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i4 = interfaceC3048a.mo12239i();
                Modifier modifierM12883f4 = C3093f.m12883f(interfaceC3048a, modifierM14150a3);
                Function0<InterfaceC3377c> function0M14357a4 = companion4.m14357a();
                if (interfaceC3048a.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a.mo12250n();
                if (interfaceC3048a.getInserting()) {
                    interfaceC3048a.mo12213V(function0M14357a4);
                } else {
                    interfaceC3048a.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a4 = C53451i3.m167455a(interfaceC3048a);
                C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC3321k0M7207h3, companion4.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC53486rMo12239i4, companion4.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b4 = companion4.m14358b();
                if (interfaceC3048aM167455a4.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a4.mo12199O(), Integer.valueOf(iM167445a4))) {
                    interfaceC3048aM167455a4.mo12187I(Integer.valueOf(iM167445a4));
                    interfaceC3048aM167455a4.mo12235g(Integer.valueOf(iM167445a4), function2M14358b4);
                }
                C53451i3.m167457c(interfaceC3048aM167455a4, modifierM12883f4, companion4.m14362f());
                C44106o.m138600o(c2024l.mo7508d(C2043r1.m7574i(C2043r1.m7573h(companion, 0.0f, 1, null), C20502s.m59796c((int) (m103707r(interfaceC53449i1) * 0.4f), null, interfaceC3048a, 0, 1)), companion3.m12799b()), interfaceC3048a, 0, 0);
                C81911b.m259384a(new AbstractC6422c.a(new AbstractC6420a.b(C76975c.m241308e(-1864557626, true, new a(videoElement2), interfaceC3048a, 54))), C3519q2.m15206a(C2043r1.m7571f(companion, 0.0f, 1, null), "VideoExperienceCarouselOverlayBottomScrim"), null, interfaceC3048a, AbstractC6422c.a.f33425b | 48, 4);
                interfaceC3048a.mo12244l();
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* renamed from: A */
    public static final int m103630A(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: B */
    public static final void m103631B(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: C */
    public static final int m103632C(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: D */
    public static final void m103633D(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: E */
    public static final void m103634E(@NotNull final VideoExperienceCarousalQuery.VideoElement video, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        VideoExperienceCarousalQuery.Badge badge;
        Intrinsics.checkNotNullParameter(video, "video");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(162592865);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(video) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(162592865, i15, -1, "com.eg.shareduicomponents.oneGraphExperience.videoExperience.carousel.VideoExperienceCarouselOverlay (VideoExperienceCarouselView.kt:366)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            EgdsStandardBadge egdsStandardBadge = null;
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7571f(companion, 0.0f, 1, null), "VideoExperienceCarouselOverlay");
            interfaceC3048aMo12172C.mo12271u(-204792470);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(video);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ij2.r0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C34804w0.m103635F(video, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            Modifier modifierMo7508d = C2024l.f10204a.mo7508d(companion, companion2.m12801d());
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierMo7508d);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            String propertyName = video.getPropertyName();
            interfaceC3048aMo12172C.mo12271u(882186319);
            if (propertyName != null) {
                m103641L(video, interfaceC3048aMo12172C, i15 & 14);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            String regionName = video.getRegionName();
            interfaceC3048aMo12172C.mo12271u(882190355);
            if (regionName != null) {
                m103643N(video, interfaceC3048aMo12172C, i15 & 14);
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), companion2.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, companion);
            Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a3);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            VideoExperienceCarousalQuery.Rating rating = video.getRating();
            if (rating != null && (badge = rating.getBadge()) != null) {
                egdsStandardBadge = badge.getEgdsStandardBadge();
            }
            interfaceC3048aMo12172C.mo12271u(37122465);
            if (egdsStandardBadge != null) {
                int i16 = i15 & 14;
                m103637H(video, interfaceC3048aMo12172C, i16);
                m103639J(video, interfaceC3048aMo12172C, i16);
                Unit unit3 = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ij2.s0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34804w0.m103636G(video, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: F */
    public static final Unit m103635F(VideoExperienceCarousalQuery.VideoElement videoElement, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibility = videoElement.getAccessibility();
        if (accessibility == null) {
            accessibility = "";
        }
        C77035t.m241632d0(semantics, accessibility);
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m103636G(VideoExperienceCarousalQuery.VideoElement videoElement, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m103634E(videoElement, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final void m103637H(@NotNull final VideoExperienceCarousalQuery.VideoElement video, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        EGDSColorTheme eGDSColorThemeM63419a;
        Intrinsics.checkNotNullParameter(video, "video");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-875146350);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(video) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-875146350, i15, -1, "com.eg.shareduicomponents.oneGraphExperience.videoExperience.carousel.VideoExperienceCarouselOverlayBadge (VideoExperienceCarouselView.kt:483)");
            }
            if (C2654u.m10476a(interfaceC3048aMo12172C, 0)) {
                interfaceC3048aMo12172C.mo12271u(1536025344);
                eGDSColorThemeM63419a = C21571b.m63344a(interfaceC3048aMo12172C, 0);
            } else {
                interfaceC3048aMo12172C.mo12271u(1536026081);
                eGDSColorThemeM63419a = C21584o.m63419a(interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            C21575f.m63405d(eGDSColorThemeM63419a, C76975c.m241308e(-1699816098, true, new b(video), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 48, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ij2.j0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34804w0.m103638I(video, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: I */
    public static final Unit m103638I(VideoExperienceCarousalQuery.VideoElement videoElement, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m103637H(videoElement, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final void m103639J(@NotNull final VideoExperienceCarousalQuery.VideoElement video, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        String description;
        Intrinsics.checkNotNullParameter(video, "video");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(207984346);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(video) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(207984346, i15, -1, "com.eg.shareduicomponents.oneGraphExperience.videoExperience.carousel.VideoExperienceCarouselOverlayBadgeDescription (VideoExperienceCarouselView.kt:502)");
            }
            VideoExperienceCarousalQuery.Rating rating = video.getRating();
            if (rating == null || (description = rating.getDescription()) == null) {
                description = "";
            }
            String str = description;
            AbstractC52073a.b bVar = new AbstractC52073a.b(EnumC52076d.f208148e, EnumC52075c.f208141l, 0, null, 12, null);
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C18465v0.m46468a(str, bVar, C3519q2.m15206a(C1998d1.m7352o(companion, c18518c.m48517z5(interfaceC3048aMo12172C, i16), c18518c.m48469t5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 12, null), "VideoExperienceCarouselOverlayBadgeDescription"), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 3, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ij2.t0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34804w0.m103640K(video, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: K */
    public static final Unit m103640K(VideoExperienceCarousalQuery.VideoElement videoElement, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m103639J(videoElement, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final void m103641L(@NotNull final VideoExperienceCarousalQuery.VideoElement video, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(video, "video");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(739506433);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(video) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(739506433, i15, -1, "com.eg.shareduicomponents.oneGraphExperience.videoExperience.carousel.VideoExperienceCarouselOverlayPropertyName (VideoExperienceCarouselView.kt:468)");
            }
            String propertyName = video.getPropertyName();
            if (propertyName == null) {
                propertyName = "";
            }
            C18465v0.m46468a(propertyName, new AbstractC52073a.d(EnumC52076d.f208150g, EnumC52075c.f208141l, 0, null, 12, null), C3519q2.m15206a(Modifier.INSTANCE, "VideoExperienceCarouselOverlayPropertyName"), C33529t.INSTANCE.m99604b(), 2, null, interfaceC3048aMo12172C, (AbstractC52073a.d.f208128f << 3) | 28032, 32);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ij2.k0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34804w0.m103642M(video, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: M */
    public static final Unit m103642M(VideoExperienceCarousalQuery.VideoElement videoElement, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m103641L(videoElement, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final void m103643N(@NotNull final VideoExperienceCarousalQuery.VideoElement video, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(video, "video");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1014955232);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(video) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1014955232, i15, -1, "com.eg.shareduicomponents.oneGraphExperience.videoExperience.carousel.VideoExperienceCarouselOverlayRegionName (VideoExperienceCarouselView.kt:518)");
            }
            String regionName = video.getRegionName();
            if (regionName == null) {
                regionName = "";
            }
            C18465v0.m46468a(regionName, new AbstractC52073a.b(EnumC52076d.f208148e, EnumC52075c.f208141l, 0, null, 12, null), C3519q2.m15206a(Modifier.INSTANCE, "VideoExperienceCarouselOverlayRegionName"), C33529t.INSTANCE.m99604b(), 1, null, interfaceC3048aMo12172C, (AbstractC52073a.b.f208126f << 3) | 28032, 32);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ij2.u0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34804w0.m103644O(video, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: O */
    public static final Unit m103644O(VideoExperienceCarousalQuery.VideoElement videoElement, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m103643N(videoElement, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:99:? A[RETURN, SYNTHETIC] */
    /* renamed from: P */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m103645P(androidx.compose.p019ui.Modifier r14, @org.jetbrains.annotations.NotNull final od0.VideoExperienceCarousalQuery.VideoExperienceCarousal r15, @org.jetbrains.annotations.NotNull final java.lang.String r16, java.util.List<java.lang.String> r17, boolean r18, androidx.compose.runtime.InterfaceC3048a r19, final int r20, final int r21) {
        /*
            Method dump skipped, instructions count: 426
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ij2.C34804w0.m103645P(androidx.compose.ui.Modifier, od0.a$v0, java.lang.String, java.util.List, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: Q */
    public static final Unit m103646Q(Modifier modifier, VideoExperienceCarousalQuery.VideoExperienceCarousal videoExperienceCarousal, String str, List list, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m103645P(modifier, videoExperienceCarousal, str, list, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final void m103647R(final String str, @NotNull final VideoExperienceCarousalQuery.VideoElement video, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(video, "video");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(948444182);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(video) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(948444182, i15, -1, "com.eg.shareduicomponents.oneGraphExperience.videoExperience.carousel.VideoExperienceCarouselWatchAllOverlay (VideoExperienceCarouselView.kt:404)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7571f = C2043r1.m7571f(companion, 0.0f, 1, null);
            interfaceC3048aMo12172C.mo12271u(-47578828);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(video);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ij2.p0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C34804w0.m103648S(video, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C77028m.m241498f(modifierM7571f, false, (Function1) objMo12199O, 1, null), "VideoExperienceCarouselWatchAllOverlay");
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            Modifier modifierMo7508d = C2024l.f10204a.mo7508d(companion, companion2.m12802e());
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierMo7508d);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            Modifier modifierMo7548c = C2044s.f10280a.mo7548c(companion, companion2.m12804g());
            InterfaceC3321k0 interfaceC3321k0M7207h2 = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, modifierMo7548c);
            Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a3);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7207h2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
            m103650U(interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12244l();
            Modifier modifierM7352o = C1998d1.m7352o(companion, 0.0f, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null);
            InterfaceC3321k0 interfaceC3321k0M7207h3 = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a4 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i4 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f4 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
            Function0<InterfaceC3377c> function0M14357a4 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a4);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a4 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC3321k0M7207h3, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC53486rMo12239i4, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b4 = companion3.m14358b();
            if (interfaceC3048aM167455a4.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a4.mo12199O(), Integer.valueOf(iM167445a4))) {
                interfaceC3048aM167455a4.mo12187I(Integer.valueOf(iM167445a4));
                interfaceC3048aM167455a4.mo12235g(Integer.valueOf(iM167445a4), function2M14358b4);
            }
            C53451i3.m167457c(interfaceC3048aM167455a4, modifierM12883f4, companion3.m14362f());
            m103652W(str, interfaceC3048aMo12172C, i15 & 14);
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ij2.q0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34804w0.m103649T(str, video, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: S */
    public static final Unit m103648S(VideoExperienceCarousalQuery.VideoElement videoElement, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibility = videoElement.getAccessibility();
        if (accessibility == null) {
            accessibility = "";
        }
        C77035t.m241632d0(semantics, accessibility);
        return Unit.f159932a;
    }

    /* renamed from: T */
    public static final Unit m103649T(String str, VideoExperienceCarousalQuery.VideoElement videoElement, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m103647R(str, videoElement, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final void m103650U(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1815893667);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1815893667, i14, -1, "com.eg.shareduicomponents.oneGraphExperience.videoExperience.carousel.VideoExperienceCarouselWatchAllOverlayPlayIcon (VideoExperienceCarouselView.kt:434)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM6778d = C1882e.m6778d(C2043r1.m7587v(C3080h.m12843a(companion, C2329e.m8723g()), C18518c.f60317a.m48309Z4(interfaceC3048aMo12172C, C18518c.f60318b)), C18516a.f60310a.m47842q5(interfaceC3048aMo12172C, C18516a.f60311b), null, 2, null);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6778d);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C18470y.m46502c(C18522g.f60324a.m48541J(interfaceC3048aMo12172C, C18522g.f60325b), EnumC59867a.f237977h, Color.INSTANCE.m13139i(), C3519q2.m15206a(C2024l.f10204a.mo7508d(companion, companion2.m12802e()), "VideoExperienceCarouselWatchAllOverlayPlayIcon"), null, interfaceC3048aMo12172C, 432, 16);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ij2.i0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34804w0.m103651V(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: V */
    public static final Unit m103651V(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m103650U(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: W */
    public static final void m103652W(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(384233324);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(384233324, i15, -1, "com.eg.shareduicomponents.oneGraphExperience.videoExperience.carousel.VideoExperienceCarouselWatchAllOverlayText (VideoExperienceCarouselView.kt:455)");
            }
            C18465v0.m46468a(str == null ? "Watch all" : str, new AbstractC52073a.b(EnumC52076d.f208149f, EnumC52075c.f208141l, 0, null, 12, null), C3519q2.m15206a(Modifier.INSTANCE, "VideoExperienceCarouselWatchAllOverlayText"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.b.f208126f << 3) | 384, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ij2.h0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34804w0.m103653X(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: X */
    public static final Unit m103653X(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m103652W(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: Y */
    public static final void m103654Y(@NotNull final VideoExperienceCarousalQuery.VideoExperienceCarousal data, @NotNull final VideoExperienceCarousalQuery.VideoElement carouselItem, final boolean z14, final int i14, final boolean z15, @NotNull final Function0<Unit> onItemClicked, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        boolean z16;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(carouselItem, "carouselItem");
        Intrinsics.checkNotNullParameter(onItemClicked, "onItemClicked");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(51406801);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(carouselItem) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 2048 : 1024;
        }
        if ((i15 & 24576) == 0) {
            z16 = z15;
            i16 |= interfaceC3048aMo12172C.mo12274v(z16) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            z16 = z15;
        }
        if ((196608 & i15) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onItemClicked) ? 131072 : 65536;
        }
        if ((74899 & i16) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(51406801, i16, -1, "com.eg.shareduicomponents.oneGraphExperience.videoExperience.carousel.VideoSurfacePhoneContainer (VideoExperienceCarouselView.kt:252)");
            }
            InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            C37004c c37004c = new C37004c(interfaceC74590vM234673a);
            interfaceC3048aMo12172C.mo12271u(1205285551);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53473n2.m167575a(0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53434f1 interfaceC53434f1 = (InterfaceC53434f1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1205287503);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53473n2.m167575a(0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C21575f.m63405d(C21584o.m63419a(interfaceC3048aMo12172C, 0), C76975c.m241308e(960977285, true, new c(i14, onItemClicked, z16, interfaceC74590vM234673a, data, c37004c, carouselItem, (InterfaceC53434f1) objMo12199O2, interfaceC53434f1, z14), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 48, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ij2.o0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34804w0.m103663d0(data, carouselItem, z14, i14, z15, onItemClicked, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: Z */
    public static final int m103655Z(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: a0 */
    public static final void m103657a0(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: b0 */
    public static final int m103659b0(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: c0 */
    public static final void m103661c0(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: d0 */
    public static final Unit m103663d0(VideoExperienceCarousalQuery.VideoExperienceCarousal videoExperienceCarousal, VideoExperienceCarousalQuery.VideoElement videoElement, boolean z14, int i14, boolean z15, Function0 function0, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m103654Y(videoExperienceCarousal, videoElement, z14, i14, z15, function0, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l0 */
    public static final String m103679l0(int i14, int i15) {
        return (i15 == -1 || i15 >= i14) ? (i15 == -1 || i15 <= i14) ? "" : "left" : "right";
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01f0  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m103683p(final od0.VideoExperienceCarousalQuery.VideoExperienceCarousal r31, final java.lang.String r32, java.util.List<java.lang.String> r33, boolean r34, androidx.compose.runtime.InterfaceC3048a r35, final int r36, final int r37) {
        /*
            Method dump skipped, instructions count: 831
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ij2.C34804w0.m103683p(od0.a$v0, java.lang.String, java.util.List, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: q */
    public static final String m103684q(InterfaceC53449i1<String> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: r */
    public static final void m103685r(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        interfaceC53449i1.setValue(str);
    }

    /* renamed from: s */
    public static final void m103686s(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: t */
    public static final int m103687t(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: u */
    public static final void m103688u(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: v */
    public static final boolean m103689v(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: w */
    public static final void m103690w(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: x */
    public static final Unit m103691x(InterfaceC53449i1 interfaceC53449i1, InterfaceC53434f1 interfaceC53434f1, InterfaceC53449i1 interfaceC53449i12) {
        m103690w(interfaceC53449i1, false);
        m103688u(interfaceC53434f1, -1);
        m103686s(interfaceC53449i12, true);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m103692y(VideoExperienceCarousalQuery.VideoExperienceCarousal videoExperienceCarousal, InterfaceC74590v interfaceC74590v, InterfaceC53434f1 interfaceC53434f1, InterfaceC53449i1 interfaceC53449i1, InterfaceC53434f1 interfaceC53434f12, C37004c c37004c, List it) {
        VideoExperienceImmersiveInteractionAnalyticsV2VideosCarousalFragment.ScrollLeft scrollLeft;
        VideoExperienceImmersiveInteractionAnalyticsV2VideosCarousalFragment.ScrollRight scrollRight;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!it.isEmpty()) {
            m103685r(interfaceC53449i1, m103679l0(((Number) it.get(0)).intValue(), m103632C(interfaceC53434f1)));
            m103631B(interfaceC53434f12, ((Number) it.get(0)).intValue());
            m103633D(interfaceC53434f1, m103630A(interfaceC53434f12));
            VideoExperienceCarousalQuery.InteractionAnalyticsV2 interactionAnalyticsV2 = videoExperienceCarousal.getInteractionAnalyticsV2();
            VideoExperienceAnalyticEventV2Fragment videoExperienceAnalyticEventV2Fragment = null;
            VideoExperienceImmersiveInteractionAnalyticsV2VideosCarousalFragment videoExperienceImmersiveInteractionAnalyticsV2VideosCarousalFragment = interactionAnalyticsV2 != null ? interactionAnalyticsV2.getVideoExperienceImmersiveInteractionAnalyticsV2VideosCarousalFragment() : null;
            if (Intrinsics.m123810e(m103684q(interfaceC53449i1), "right")) {
                C68042r.m213549l(interfaceC74590v, C37003b.m110547g(videoExperienceCarousal.getRightSwipeAnalytics()));
                if (videoExperienceImmersiveInteractionAnalyticsV2VideosCarousalFragment != null && (scrollRight = videoExperienceImmersiveInteractionAnalyticsV2VideosCarousalFragment.getScrollRight()) != null) {
                    videoExperienceAnalyticEventV2Fragment = scrollRight.getVideoExperienceAnalyticEventV2Fragment();
                }
                if (videoExperienceAnalyticEventV2Fragment != null) {
                    c37004c.m110552d("Travel Shop", videoExperienceAnalyticEventV2Fragment.getPayload());
                }
            } else if (Intrinsics.m123810e(m103684q(interfaceC53449i1), "left")) {
                C68042r.m213549l(interfaceC74590v, C37003b.m110546f(videoExperienceCarousal.getLeftSwipeAnalytics()));
                if (videoExperienceImmersiveInteractionAnalyticsV2VideosCarousalFragment != null && (scrollLeft = videoExperienceImmersiveInteractionAnalyticsV2VideosCarousalFragment.getScrollLeft()) != null) {
                    videoExperienceAnalyticEventV2Fragment = scrollLeft.getVideoExperienceAnalyticEventV2Fragment();
                }
                if (videoExperienceAnalyticEventV2Fragment != null) {
                    c37004c.m110552d("Travel Shop", videoExperienceAnalyticEventV2Fragment.getPayload());
                }
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m103693z(VideoExperienceCarousalQuery.VideoExperienceCarousal videoExperienceCarousal, String str, List list, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m103683p(videoExperienceCarousal, str, list, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
