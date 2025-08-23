package com.expedia.bookings.androidcommon.composer;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C2258n;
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
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.material.C2711a4;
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
import androidx.media3.datasource.InterfaceC4223a;
import androidx.media3.exoplayer.InterfaceC4371k;
import androidx.view.AbstractC4126q;
import androidx.view.InterfaceC4139u;
import androidx.view.InterfaceC4149x;
import bd3.AbstractC6422c;
import com.expedia.bookings.androidcommon.action.StoriesCarouselAction;
import com.expedia.bookings.androidcommon.stories.StoriesCarouselViewModel;
import com.expedia.bookings.stories.Story;
import com.expedia.bookings.stories.WatchAll;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.C53423d0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.EnumC77065h;
import kotlin.FontWeight;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p658v0.C76975c;
import pc3.EnumC59867a;
import qr1.C62963h;
import xa3.C81911b;
import xt3.InterfaceC83974a;

/* compiled from: StoriesCarouselComposer.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aI\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a?\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\u0013\u001a\u00020\u0011H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001f\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001aI\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u000f\u0010\u001d\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006!²\u0006\f\u0010 \u001a\u00020\u001f8\nX\u008a\u0084\u0002"}, m122960d2 = {"Lcom/expedia/bookings/stories/Story;", "videoContent", "", "itemIndex", "Landroidx/media3/datasource/a$a;", "factory", "Lxt3/a;", "Lcom/expedia/bookings/androidcommon/stories/StoriesCarouselViewModel;", "viewModelProvider", "Lkotlin/Function1;", "Lcom/expedia/bookings/androidcommon/action/StoriesCarouselAction;", "", "onclick", "CarouselVideoPlayer", "(Lcom/expedia/bookings/stories/Story;ILandroidx/media3/datasource/a$a;Lxt3/a;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", "url", "", "shouldPlay", "handleError", "VideoPlayer", "(Ljava/lang/String;ZLandroidx/media3/datasource/a$a;Lxt3/a;ZLandroidx/compose/runtime/a;II)V", "caption", "viewCount", "VideoFooter", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/bookings/stories/WatchAll;", "WatchAllCarouselCell", "(Lcom/expedia/bookings/stories/WatchAll;Landroidx/media3/datasource/a$a;ILxt3/a;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "WatchAllPlayButton", "(Landroidx/compose/runtime/a;I)V", "Landroidx/lifecycle/x;", "lifecycleOwner", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class StoriesCarouselComposerKt {
    public static final void CarouselVideoPlayer(@NotNull final Story videoContent, final int i14, @NotNull final InterfaceC4223a.a factory, @NotNull final InterfaceC83974a<StoriesCarouselViewModel> viewModelProvider, @NotNull final Function1<? super StoriesCarouselAction, Unit> onclick, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(videoContent, "videoContent");
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(viewModelProvider, "viewModelProvider");
        Intrinsics.checkNotNullParameter(onclick, "onclick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(334107094);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(videoContent) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(factory) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(viewModelProvider) ? 2048 : 1024;
        }
        if ((i15 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onclick) ? 16384 : Segment.SIZE;
        }
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(334107094, i16, -1, "com.expedia.bookings.androidcommon.composer.CarouselVideoPlayer (StoriesCarouselComposer.kt:129)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7571f = C2043r1.m7571f(companion, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C3080h.m12843a(modifierM7571f, C2329e.m8720d(c18518c.m48112A5(interfaceC3048aMo12172C, i17))), "carouselVideoPlayer");
            interfaceC3048aMo12172C.mo12271u(101402966);
            boolean zMo12203Q = ((57344 & i16) == 16384) | interfaceC3048aMo12172C.mo12203Q(videoContent) | ((i16 & 112) == 32);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.bookings.androidcommon.composer.t0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return StoriesCarouselComposerKt.CarouselVideoPlayer$lambda$1$lambda$0(onclick, videoContent, i14);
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
            VideoPlayer(videoContent.getThumbnailURL(), true, factory, viewModelProvider, false, interfaceC3048aMo12172C, (i16 & 896) | 48 | (i16 & 7168), 16);
            Modifier modifierM7352o = C1998d1.m7352o(c2024l.mo7508d(companion, companion2.m12801d()), c18518c.m48112A5(interfaceC3048aMo12172C, i17), 0.0f, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i17), 6, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7420a(), companion2.m12808k(), interfaceC3048aMo12172C, 54);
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
            VideoFooter(videoContent.getCaption(), videoContent.getViewCount(), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.androidcommon.composer.u0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return StoriesCarouselComposerKt.CarouselVideoPlayer$lambda$4(videoContent, i14, factory, viewModelProvider, onclick, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarouselVideoPlayer$lambda$1$lambda$0(Function1 function1, Story story, int i14) {
        function1.invoke(new StoriesCarouselAction(story.getVideoId(), i14, EnumC77065h.f313058d));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CarouselVideoPlayer$lambda$4(Story story, int i14, InterfaceC4223a.a aVar, InterfaceC83974a interfaceC83974a, Function1 function1, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        CarouselVideoPlayer(story, i14, aVar, interfaceC83974a, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    public static final void VideoFooter(@NotNull final String caption, @NotNull String viewCount, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        final String str;
        Intrinsics.checkNotNullParameter(caption, "caption");
        Intrinsics.checkNotNullParameter(viewCount, "viewCount");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(781922008);
        if ((i14 & 6) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12268t(caption) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(viewCount) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str = viewCount;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(781922008, i15, -1, "com.expedia.bookings.androidcommon.composer.VideoFooter (StoriesCarouselComposer.kt:213)");
            }
            Color.Companion companion = Color.INSTANCE;
            int i16 = i15;
            long jM13139i = companion.m13139i();
            FontWeight.Companion companion2 = FontWeight.INSTANCE;
            C2711a4.m10603b(caption, null, jM13139i, 0L, null, companion2.m31077c(), null, 0L, null, null, 0L, 0, true, 0, 0, null, null, interfaceC3048aMo12172C, (i16 & 14) | 196992, 384, 126938);
            C2008g.e eVarM7426g = C2008g.f10113a.m7426g();
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            Modifier.Companion companion3 = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, cVarM12806i, interfaceC3048aMo12172C, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion3);
            InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            Integer numM195972m = C62963h.m195972m("icon__play_arrow", null, interfaceC3048aMo12172C, 6, 1);
            interfaceC3048aMo12172C.mo12271u(103786166);
            if (numM195972m != null) {
                C18470y.m46503d(numM195972m.intValue(), EnumC59867a.f237976g, null, null, companion.m13139i(), interfaceC3048aMo12172C, 24624, 12);
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            interfaceC3048a2.mo12262r();
            str = viewCount;
            C2711a4.m10603b(str, null, companion.m13139i(), 0L, null, companion2.m31076b(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC3048a2, ((i16 >> 3) & 14) | 196992, 0, 131034);
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.androidcommon.composer.r0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return StoriesCarouselComposerKt.VideoFooter$lambda$19(caption, str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VideoFooter$lambda$19(String str, String str2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        VideoFooter(str, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void VideoPlayer(final java.lang.String r24, final boolean r25, final androidx.media3.datasource.InterfaceC4223a.a r26, final xt3.InterfaceC83974a<com.expedia.bookings.androidcommon.stories.StoriesCarouselViewModel> r27, boolean r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) {
        /*
            Method dump skipped, instructions count: 648
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.androidcommon.composer.StoriesCarouselComposerKt.VideoPlayer(java.lang.String, boolean, androidx.media3.datasource.a$a, xt3.a, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC53418c0 VideoPlayer$lambda$12$lambda$11(InterfaceC53426d3 interfaceC53426d3, final InterfaceC4371k interfaceC4371k, final boolean z14, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        final AbstractC4126q lifecycle = VideoPlayer$lambda$8(interfaceC53426d3).getLifecycle();
        final InterfaceC4139u interfaceC4139u = new InterfaceC4139u() { // from class: com.expedia.bookings.androidcommon.composer.s0
            @Override // androidx.view.InterfaceC4139u
            public final void onStateChanged(InterfaceC4149x interfaceC4149x, AbstractC4126q.a aVar) {
                StoriesCarouselComposerKt.VideoPlayer$lambda$12$lambda$11$lambda$9(interfaceC4371k, z14, interfaceC4149x, aVar);
            }
        };
        lifecycle.mo18743a(interfaceC4139u);
        return new InterfaceC53418c0() { // from class: com.expedia.bookings.androidcommon.composer.StoriesCarouselComposerKt$VideoPlayer$lambda$12$lambda$11$$inlined$onDispose$1
            @Override // kotlin.InterfaceC53418c0
            public void dispose() {
                lifecycle.mo18746d(interfaceC4139u);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void VideoPlayer$lambda$12$lambda$11$lambda$9(InterfaceC4371k interfaceC4371k, boolean z14, InterfaceC4149x interfaceC4149x, AbstractC4126q.a event) {
        Intrinsics.checkNotNullParameter(interfaceC4149x, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == AbstractC4126q.a.ON_START) {
            interfaceC4371k.mo20946Q(z14);
        } else if (event == AbstractC4126q.a.ON_STOP) {
            interfaceC4371k.mo20946Q(false);
        } else if (event == AbstractC4126q.a.ON_DESTROY) {
            interfaceC4371k.release();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VideoPlayer$lambda$15$lambda$14$lambda$13(StoriesCarouselViewModel storiesCarouselViewModel, InterfaceC4371k interfaceC4371k) {
        storiesCarouselViewModel.retryOnClick(interfaceC4371k);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VideoPlayer$lambda$16(String str, boolean z14, InterfaceC4223a.a aVar, InterfaceC83974a interfaceC83974a, boolean z15, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        VideoPlayer(str, z14, aVar, interfaceC83974a, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    private static final InterfaceC4149x VideoPlayer$lambda$8(InterfaceC53426d3<? extends InterfaceC4149x> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    public static final void WatchAllCarouselCell(@NotNull final WatchAll videoContent, @NotNull final InterfaceC4223a.a factory, final int i14, @NotNull final InterfaceC83974a<StoriesCarouselViewModel> viewModelProvider, @NotNull final Function1<? super StoriesCarouselAction, Unit> onclick, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(videoContent, "videoContent");
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(viewModelProvider, "viewModelProvider");
        Intrinsics.checkNotNullParameter(onclick, "onclick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2062815053);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(videoContent) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(factory) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(viewModelProvider) ? 2048 : 1024;
        }
        if ((i15 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onclick) ? 16384 : Segment.SIZE;
        }
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2062815053, i16, -1, "com.expedia.bookings.androidcommon.composer.WatchAllCarouselCell (StoriesCarouselComposer.kt:231)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(C3080h.m12843a(C2043r1.m7571f(companion, 0.0f, 1, null), C2329e.m8720d(C42759h.m134762p(8))), "watchAllCell");
            interfaceC3048aMo12172C.mo12271u(-303560347);
            boolean zMo12203Q = ((i16 & 896) == 256) | ((57344 & i16) == 16384) | interfaceC3048aMo12172C.mo12203Q(videoContent);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.bookings.androidcommon.composer.v0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return StoriesCarouselComposerKt.WatchAllCarouselCell$lambda$21$lambda$20(onclick, videoContent, i14);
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
            C81911b.m259384a(AbstractC6422c.c.f33429a, null, C76975c.m241308e(491129601, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.androidcommon.composer.StoriesCarouselComposerKt$WatchAllCarouselCell$2$1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a2, int i17) {
                    if ((i17 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(491129601, i17, -1, "com.expedia.bookings.androidcommon.composer.WatchAllCarouselCell.<anonymous>.<anonymous> (StoriesCarouselComposer.kt:242)");
                    }
                    StoriesCarouselComposerKt.VideoPlayer(videoContent.getThumbnailURL(), false, factory, viewModelProvider, false, interfaceC3048a2, 24624, 0);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, AbstractC6422c.c.f33430b | 384, 2);
            Modifier modifierMo7508d = c2024l.mo7508d(companion, companion2.m12802e());
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifierMo7508d, c18518c.m48112A5(interfaceC3048aMo12172C, i17), 0.0f, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i17), 6, null);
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
            WatchAllPlayButton(interfaceC3048aMo12172C, 0);
            C2049t1.m7612a(C2043r1.m7587v(companion, C42759h.m134762p(4)), interfaceC3048aMo12172C, 6);
            C2711a4.m10603b(videoContent.getWatchAllTitle(), null, Color.INSTANCE.m13139i(), 0L, null, FontWeight.INSTANCE.m31077c(), null, 0L, null, null, 0L, 0, true, 0, 0, null, null, interfaceC3048aMo12172C, 196992, 384, 126938);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.androidcommon.composer.w0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return StoriesCarouselComposerKt.WatchAllCarouselCell$lambda$24(videoContent, factory, i14, viewModelProvider, onclick, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WatchAllCarouselCell$lambda$21$lambda$20(Function1 function1, WatchAll watchAll, int i14) {
        function1.invoke(new StoriesCarouselAction(watchAll.getVideoId(), i14, EnumC77065h.f313059e));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WatchAllCarouselCell$lambda$24(WatchAll watchAll, InterfaceC4223a.a aVar, int i14, InterfaceC83974a interfaceC83974a, Function1 function1, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        WatchAllCarouselCell(watchAll, aVar, i14, interfaceC83974a, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    public static final void WatchAllPlayButton(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-981457470);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-981457470, i14, -1, "com.expedia.bookings.androidcommon.composer.WatchAllPlayButton (StoriesCarouselComposer.kt:270)");
            }
            Modifier modifierM7587v = C2043r1.m7587v(C3080h.m12843a(Modifier.INSTANCE, C2329e.m8723g()), C18518c.f60317a.m48309Z4(interfaceC3048aMo12172C, C18518c.f60318b));
            Color.Companion companion = Color.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(C1882e.m6778d(modifierM7587v, companion.m13131a(), null, 2, null), "watchAllPlayButton");
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2024l c2024l = C2024l.f10204a;
            Integer numM195972m = C62963h.m195972m("icon__play_arrow", null, interfaceC3048aMo12172C, 6, 1);
            interfaceC3048aMo12172C.mo12271u(903482994);
            if (numM195972m != null) {
                C18470y.m46503d(numM195972m.intValue(), EnumC59867a.f237979j, null, null, companion.m13139i(), interfaceC3048aMo12172C, 24624, 12);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.androidcommon.composer.n0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return StoriesCarouselComposerKt.WatchAllPlayButton$lambda$27(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WatchAllPlayButton$lambda$27(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        WatchAllPlayButton(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
