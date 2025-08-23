package kotlin;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bd3.AbstractC6422c;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.egds.tokens.C18522g;
import ke.ClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p353jl.TravelStoryCarouselQuery;
import p410ll.UILinkActionFragmentTravelStory;
import p410ll.UiActionFragmentTravelStory;
import p410ll.UriFragment;
import p410ll.VideoFragment;
import p658v0.C76975c;
import pc3.EnumC59867a;
import tz2.InterfaceC74590v;
import xa3.C81911b;

/* compiled from: WatchAllItemComponent.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\u001aB\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022!\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u000f\u0010\u0010\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Ljl/f$g;", "watchAllItem", "Ltz2/v;", "tracking", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "deepLink", "", "onWatchAllClick", "e", "(Ljl/f$g;Ltz2/v;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "videoUrl", "j", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "h", "(Landroidx/compose/runtime/a;I)V", "engagement_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: v12.m1 */
/* loaded from: classes19.dex */
public final class C77082m1 {

    /* compiled from: WatchAllItemComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: v12.m1$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ VideoFragment.Video f313111d;

        public a(VideoFragment.Video video) {
            this.f313111d = video;
        }

        /* renamed from: a */
        public final void m241806a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(675498795, i14, -1, "com.eg.shareduicomponents.engagement.travelstory.WatchAllItemComponent.<anonymous>.<anonymous> (WatchAllItemComponent.kt:62)");
            }
            VideoFragment.Thumbnail thumbnail = this.f313111d.getThumbnail();
            String value = thumbnail != null ? thumbnail.getValue() : null;
            if (value == null) {
                value = "";
            }
            C77082m1.m241804j(value, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m241806a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: e */
    public static final void m241799e(@NotNull final TravelStoryCarouselQuery.WatchAllItem watchAllItem, @NotNull final InterfaceC74590v tracking, @NotNull final Function1<? super String, Unit> onWatchAllClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        UiActionFragmentTravelStory uiActionFragmentTravelStory;
        UiActionFragmentTravelStory.Deeplink deeplink;
        UILinkActionFragmentTravelStory uILinkActionFragmentTravelStory;
        UILinkActionFragmentTravelStory.Resource resource;
        UriFragment uriFragment;
        Intrinsics.checkNotNullParameter(watchAllItem, "watchAllItem");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(onWatchAllClick, "onWatchAllClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1389110819);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(watchAllItem) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tracking) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onWatchAllClick) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1389110819, i15, -1, "com.eg.shareduicomponents.engagement.travelstory.WatchAllItemComponent (WatchAllItemComponent.kt:41)");
            }
            VideoFragment.Video video = watchAllItem.getVideoContentSection().getVideoFragment().getVideo();
            VideoFragment.ThumbnailClickAnalytics thumbnailClickAnalytics = video.getThumbnailClickAnalytics();
            final ClientSideAnalytics clientSideAnalytics = thumbnailClickAnalytics != null ? thumbnailClickAnalytics.getClientSideAnalytics() : null;
            VideoFragment.CarouselToFullPageLink carouselToFullPageLink = watchAllItem.getVideoContentSection().getVideoFragment().getCarouselToFullPageLink();
            final String value = (carouselToFullPageLink == null || (uiActionFragmentTravelStory = carouselToFullPageLink.getUiActionFragmentTravelStory()) == null || (deeplink = uiActionFragmentTravelStory.getDeeplink()) == null || (uILinkActionFragmentTravelStory = deeplink.getUILinkActionFragmentTravelStory()) == null || (resource = uILinkActionFragmentTravelStory.getResource()) == null || (uriFragment = resource.getUriFragment()) == null) ? null : uriFragment.getValue();
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7571f = C2043r1.m7571f(companion, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C3080h.m12843a(modifierM7571f, C2329e.m8720d(c18518c.m48143E4(interfaceC3048aMo12172C, i16))), "WATCH_ALL_ITEM");
            interfaceC3048aMo12172C.mo12271u(-474719114);
            boolean zMo12203Q = ((i15 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(clientSideAnalytics) | interfaceC3048aMo12172C.mo12268t(value);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: v12.i1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C77082m1.m241800f(tracking, clientSideAnalytics, onWatchAllClick, value);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM8471d = C2258n.m8471d(modifierM15206a, false, null, null, (Function0) objMo12199O, 7, null);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM8471d);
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
            C2024l c2024l = C2024l.f10204a;
            C81911b.m259384a(AbstractC6422c.c.f33429a, null, C76975c.m241308e(675498795, true, new a(video), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, AbstractC6422c.c.f33430b | 384, 2);
            BoxKt.m7200a(C2043r1.m7571f(C1882e.m6778d(companion, C18516a.a.f60312a.m48100e(interfaceC3048aMo12172C, C18516a.a.f60313b), null, 2, null), 0.0f, 1, null), interfaceC3048aMo12172C, 0);
            Modifier modifierM7352o = C1998d1.m7352o(c2024l.mo7508d(companion, companion2.m12802e()), c18518c.m48112A5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i16), 6, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7421b(), companion2.m12804g(), interfaceC3048aMo12172C, 54);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
            m241802h(interfaceC3048aMo12172C, 0);
            C2049t1.m7612a(C2043r1.m7587v(companion, c18518c.m48516z4(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            C18465v0.m46468a(watchAllItem.getWatchAllTitle(), new AbstractC52073a.d(EnumC52076d.f208149f, EnumC52075c.f208141l, 0, null, 12, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.d.f208128f << 3, 60);
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: v12.j1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77082m1.m241801g(watchAllItem, tracking, onWatchAllClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m241800f(InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics, Function1 function1, String str) {
        C77054d0.INSTANCE.m241745b(interfaceC74590v, clientSideAnalytics);
        if (str == null) {
            str = "";
        }
        function1.invoke(str);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m241801g(TravelStoryCarouselQuery.WatchAllItem watchAllItem, InterfaceC74590v interfaceC74590v, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m241799e(watchAllItem, interfaceC74590v, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final void m241802h(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1284532430);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1284532430, i14, -1, "com.eg.shareduicomponents.engagement.travelstory.WatchAllPlayButton (WatchAllItemComponent.kt:102)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C1882e.m6778d(C2043r1.m7587v(C3080h.m12843a(Modifier.INSTANCE, C2329e.m8723g()), C18518c.f60317a.m48309Z4(interfaceC3048aMo12172C, C18518c.f60318b)), C18516a.a.f60312a.m48100e(interfaceC3048aMo12172C, C18516a.a.f60313b), null, 2, null), "WATCH_ALL_PLAY_BUTTON");
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C18470y.m46502c(C18522g.f60324a.m48541J(interfaceC3048aMo12172C, C18522g.f60325b), EnumC59867a.f237979j, Color.INSTANCE.m13139i(), null, null, interfaceC3048aMo12172C, 432, 24);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: v12.k1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77082m1.m241803i(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m241803i(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m241802h(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m241804j(@NotNull String videoUrl, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final String str;
        Intrinsics.checkNotNullParameter(videoUrl, "videoUrl");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1989994157);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(videoUrl) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str = videoUrl;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1989994157, i15, -1, "com.eg.shareduicomponents.engagement.travelstory.WatchAllVideoPlayer (WatchAllItemComponent.kt:92)");
            }
            str = videoUrl;
            C77096t0.m241838j(str, true, true, false, false, null, null, interfaceC3048aMo12172C, (i15 & 14) | 25008, 104);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: v12.l1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77082m1.m241805k(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m241805k(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m241804j(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
