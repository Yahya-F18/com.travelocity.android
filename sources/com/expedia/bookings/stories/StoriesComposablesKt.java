package com.expedia.bookings.stories;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.animation.C1811f;
import androidx.compose.animation.C1836s;
import androidx.compose.animation.InterfaceC1813g;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.media3.exoplayer.InterfaceC4371k;
import androidx.view.AbstractC4126q;
import androidx.view.InterfaceC4139u;
import androidx.view.InterfaceC4149x;
import aw3.InterfaceC5597e0;
import com.airbnb.lottie.C8619h;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.stories.StoriesConstants;
import com.expedia.bookings.androidcommon.videoplayer.Media3VideoPlayerKt;
import com.expedia.bookings.androidcommon.videoplayer.VideoState;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.utils.HotelDetailConstants;
import com.expediagroup.egds.components.core.composables.C18432h;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.AbstractC53500u1;
import kotlin.C53423d0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53482q;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C76914j;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p200e5.InterfaceC24027x;
import p396l2.C42759h;
import p607t1.C71327f;
import p607t1.C71330i;
import p658v0.C76975c;
import p804z9.C86936e;
import p804z9.C86946o;
import p804z9.InterfaceC86940i;
import p804z9.InterfaceC86942k;
import wb3.AbstractC79142e;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;

/* compiled from: StoriesComposables.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a/\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a5\u0010\u0010\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a7\u0010\u0017\u001a\u00020\u0005*\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001b\u0010\u001a\u001a\u00020\u0005*\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u000eH\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001f\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a9\u0010\"\u001a\u00020\u0005*\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\b\"\u0010#\"\u001d\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)¨\u00060²\u0006\f\u0010+\u001a\u00020*8\nX\u008a\u0084\u0002²\u0006\u000e\u0010-\u001a\u0004\u0018\u00010,8\nX\u008a\u0084\u0002²\u0006\f\u0010.\u001a\u00020\u000e8\nX\u008a\u0084\u0002²\u0006\f\u0010/\u001a\u00020\u000e8\nX\u008a\u0084\u0002"}, m122960d2 = {"Lcom/expedia/bookings/stories/StoriesActivityViewModel;", "viewModel", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "", "close", "StoriesScreen", "(Lcom/expedia/bookings/stories/StoriesActivityViewModel;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "", "pageIndex", "Landroidx/compose/foundation/pager/PagerState;", "pagerState", "Ln0/d3;", "", "sound", "Story", "(ILandroidx/compose/foundation/pager/PagerState;Ln0/d3;Lcom/expedia/bookings/stories/StoriesActivityViewModel;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/foundation/layout/k;", "", HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, "shown", "afterShown", "SwipeUp", "(Landroidx/compose/foundation/layout/k;JLn0/d3;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "show", "LottieSwipeUp", "(Landroidx/compose/foundation/layout/k;ZLandroidx/compose/runtime/a;I)V", "NoNetworkBanner", "(Lcom/expedia/bookings/stories/StoriesActivityViewModel;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "", PillElement.JSON_PROPERTY_LABEL, "position", "onClick", "AnimatedButton", "(Landroidx/compose/foundation/layout/k;Ljava/lang/String;ILandroidx/compose/foundation/pager/PagerState;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Ln0/u1;", "Lcom/expedia/bookings/stories/LottieAnimationIterations;", "LocalLottieAnimationIterations", "Ln0/u1;", "getLocalLottieAnimationIterations", "()Ln0/u1;", "Landroidx/lifecycle/x;", "lifecycleOwner", "Lcom/airbnb/lottie/h;", "composition", "online", "showButton", "project_travelocityRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class StoriesComposablesKt {

    @NotNull
    private static final AbstractC53500u1<LottieAnimationIterations> LocalLottieAnimationIterations = C53482q.m167588d(null, new Function0() { // from class: com.expedia.bookings.stories.g
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return StoriesComposablesKt.LocalLottieAnimationIterations$lambda$25();
        }
    }, 1, null);

    private static final void AnimatedButton(final InterfaceC2021k interfaceC2021k, final String str, final int i14, final PagerState pagerState, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(192787683);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(interfaceC2021k) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(pagerState) ? 2048 : 1024;
        }
        if ((i15 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function0) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(192787683, i16, -1, "com.expedia.bookings.stories.AnimatedButton (StoriesComposables.kt:237)");
            }
            interfaceC3048aMo12172C.mo12271u(333505695);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53493s2.m167617d(new Function0() { // from class: com.expedia.bookings.stories.l
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(StoriesComposablesKt.AnimatedButton$lambda$33$lambda$32(pagerState, i14));
                    }
                });
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C1811f.m6367g(AnimatedButton$lambda$34((InterfaceC53426d3) objMo12199O), interfaceC2021k.mo7508d(Modifier.INSTANCE, InterfaceC3070c.INSTANCE.m12799b()), C1836s.m6521n(C76914j.m240974n(2600, 0, null, 6, null), 0.3f), null, null, C76975c.m241308e(1180887307, true, new Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.stories.StoriesComposablesKt.AnimatedButton.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC1813g, interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC1813g AnimatedVisibility, InterfaceC3048a interfaceC3048a2, int i17) {
                    Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(1180887307, i17, -1, "com.expedia.bookings.stories.AnimatedButton.<anonymous> (StoriesComposables.kt:248)");
                    }
                    EGDSButtonKt.m45618g(new AbstractC82441k.Primary(EnumC82438h.f340254h), function0, C2043r1.m7573h(C3519q2.m15206a(C1998d1.m7348k(Modifier.INSTANCE, C71327f.m223050a(C18515R.dimen.spacing__6x, interfaceC3048a2, 0)), StoriesConstants.CTA_BUTTON), 0.0f, 1, null), null, str, null, false, false, false, null, interfaceC3048a2, 6, 1000);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 196992, 24);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.stories.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return StoriesComposablesKt.AnimatedButton$lambda$35(interfaceC2021k, str, i14, pagerState, function0, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean AnimatedButton$lambda$33$lambda$32(PagerState pagerState, int i14) {
        return pagerState.getSettledPage() == i14;
    }

    private static final boolean AnimatedButton$lambda$34(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AnimatedButton$lambda$35(InterfaceC2021k interfaceC2021k, String str, int i14, PagerState pagerState, Function0 function0, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        AnimatedButton(interfaceC2021k, str, i14, pagerState, function0, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LottieAnimationIterations LocalLottieAnimationIterations$lambda$25() {
        return LottieAnimationIterations.m279924boximpl(LottieAnimationIterations.m279925constructorimpl(Integer.MAX_VALUE));
    }

    private static final void LottieSwipeUp(final InterfaceC2021k interfaceC2021k, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1915475398);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(interfaceC2021k) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1915475398, i15, -1, "com.expedia.bookings.stories.LottieSwipeUp (StoriesComposables.kt:202)");
            }
            if (z14) {
                C86936e.m272833a(LottieSwipeUp$lambda$28(C86946o.m272911r(InterfaceC86942k.e.m272872a(InterfaceC86942k.e.m272873b(C9869R.raw.swipe_up)), null, null, null, null, null, interfaceC3048aMo12172C, 0, 62)), C3519q2.m15206a(C2043r1.m7587v(interfaceC2021k.mo7508d(Modifier.INSTANCE, InterfaceC3070c.INSTANCE.m12802e()), C42759h.m134762p(200.0f)), StoriesConstants.LOTTIE_SWIPE), false, false, null, 0.0f, ((LottieAnimationIterations) interfaceC3048aMo12172C.mo12231e(LocalLottieAnimationIterations)).m279930unboximpl(), false, false, false, null, false, false, null, null, null, false, null, interfaceC3048aMo12172C, 0, 0, 262076);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.stories.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return StoriesComposablesKt.LottieSwipeUp$lambda$29(interfaceC2021k, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final C8619h LottieSwipeUp$lambda$28(InterfaceC86940i interfaceC86940i) {
        return interfaceC86940i.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LottieSwipeUp$lambda$29(InterfaceC2021k interfaceC2021k, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        LottieSwipeUp(interfaceC2021k, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private static final void NoNetworkBanner(final StoriesActivityViewModel storiesActivityViewModel, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1987693365);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(storiesActivityViewModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1987693365, i15, -1, "com.expedia.bookings.stories.NoNetworkBanner (StoriesComposables.kt:219)");
            }
            C1811f.m6367g(!NoNetworkBanner$lambda$30(C53493s2.m167615b(storiesActivityViewModel.isOnline(), null, interfaceC3048aMo12172C, 0, 1)), null, C1836s.m6493G(null, null, 3, null), C1836s.m6499M(null, null, 3, null), null, C76975c.m241308e(1103314269, true, new Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.stories.StoriesComposablesKt.NoNetworkBanner.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a2, Integer num) throws Resources.NotFoundException {
                    invoke(interfaceC1813g, interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC1813g AnimatedVisibility, InterfaceC3048a interfaceC3048a2, int i16) throws Resources.NotFoundException {
                    Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(1103314269, i16, -1, "com.expedia.bookings.stories.NoNetworkBanner.<anonymous> (StoriesComposables.kt:225)");
                    }
                    String strM223057b = C71330i.m223057b(C9869R.string.offline_banner, interfaceC3048a2, 0);
                    C18432h.m45947j(modifier, AbstractC79142e.a.f325978b, strM223057b, null, null, null, null, interfaceC3048a2, AbstractC79142e.a.f325979c << 3, Constants.SWIPE_MIN_DISTANCE);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 200064, 18);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.stories.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return StoriesComposablesKt.NoNetworkBanner$lambda$31(storiesActivityViewModel, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean NoNetworkBanner$lambda$30(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NoNetworkBanner$lambda$31(StoriesActivityViewModel storiesActivityViewModel, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        NoNetworkBanner(storiesActivityViewModel, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02cf  */
    @android.annotation.SuppressLint({"UnsafeOptInUsageError"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void StoriesScreen(@org.jetbrains.annotations.NotNull final com.expedia.bookings.stories.StoriesActivityViewModel r30, androidx.compose.p019ui.Modifier r31, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r32, androidx.compose.runtime.InterfaceC3048a r33, final int r34, final int r35) {
        /*
            Method dump skipped, instructions count: 920
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.stories.StoriesComposablesKt.StoriesScreen(com.expedia.bookings.stories.StoriesActivityViewModel, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoriesScreen$lambda$7$lambda$6$lambda$1$lambda$0(StoriesActivityViewModel storiesActivityViewModel) {
        storiesActivityViewModel.swipeShown();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoriesScreen$lambda$7$lambda$6$lambda$5$lambda$3$lambda$2(StoriesActivityViewModel storiesActivityViewModel, Function0 function0) {
        storiesActivityViewModel.close();
        function0.invoke();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StoriesScreen$lambda$8(StoriesActivityViewModel storiesActivityViewModel, Modifier modifier, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        StoriesScreen(storiesActivityViewModel, modifier, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Story(final int i14, final PagerState pagerState, final InterfaceC53426d3<Boolean> interfaceC53426d3, final StoriesActivityViewModel storiesActivityViewModel, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048a2;
        Unit unit;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1282124804);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12283y(i14) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(pagerState) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(interfaceC53426d3) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(storiesActivityViewModel) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1282124804, i16, -1, "com.expedia.bookings.stories.Story (StoriesComposables.kt:127)");
            }
            final int index = storiesActivityViewModel.getIndex(i14);
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            interfaceC3048aMo12172C.mo12271u(143720325);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(context);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new InterfaceC4371k.b(context).m20588g();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC4371k interfaceC4371k = (InterfaceC4371k) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Intrinsics.m123812g(interfaceC4371k);
            final InterfaceC53426d3 interfaceC53426d3M167631r = C53493s2.m167631r(interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner()), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(143725211);
            boolean zMo12268t2 = interfaceC3048aMo12172C.mo12268t(storiesActivityViewModel);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = storiesActivityViewModel.createFlow();
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            InterfaceC5597e0<VideoState> interfaceC5597e0 = (InterfaceC5597e0) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            int i17 = i16;
            final InterfaceC53426d3 interfaceC53426d3M167615b = C53493s2.m167615b(interfaceC5597e0, null, interfaceC3048aMo12172C, 0, 1);
            interfaceC3048aMo12172C.mo12271u(143728872);
            boolean zMo12268t3 = interfaceC3048aMo12172C.mo12268t(storiesActivityViewModel);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = storiesActivityViewModel.createListener(interfaceC5597e0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC4371k.mo20928C((InterfaceC24027x.d) objMo12199O3);
            InterfaceC4149x interfaceC4149xStory$lambda$10 = Story$lambda$10(interfaceC53426d3M167631r);
            interfaceC3048aMo12172C.mo12271u(143733245);
            int i18 = i17 & 14;
            boolean zMo12268t4 = interfaceC3048aMo12172C.mo12268t(interfaceC53426d3M167631r) | interfaceC3048aMo12172C.mo12203Q(storiesActivityViewModel) | interfaceC3048aMo12172C.mo12203Q(interfaceC4371k) | (i18 == 4);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t4 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O4 = new Function1() { // from class: com.expedia.bookings.stories.e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return StoriesComposablesKt.Story$lambda$15$lambda$14(storiesActivityViewModel, interfaceC4371k, i14, interfaceC53426d3M167631r, (C53423d0) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167423c(interfaceC4149xStory$lambda$10, (Function1) objMo12199O4, interfaceC3048aMo12172C, 0);
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
            interfaceC3048aMo12172C.mo12271u(418561564);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(storiesActivityViewModel) | interfaceC3048aMo12172C.mo12268t(interfaceC53426d3M167615b) | interfaceC3048aMo12172C.mo12203Q(interfaceC4371k);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O5 = new Function0() { // from class: com.expedia.bookings.stories.i
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return StoriesComposablesKt.Story$lambda$23$lambda$17$lambda$16(storiesActivityViewModel, interfaceC53426d3M167615b, interfaceC4371k);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C2258n.m8471d(companion, false, null, null, (Function0) objMo12199O5, 7, null), StoriesConstants.STORY_CARD);
            InterfaceC3321k0 interfaceC3321k0M7207h2 = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            Media3VideoPlayerKt.MediaVideoPlayer(storiesActivityViewModel.getUrl(index), false, interfaceC4371k, false, storiesActivityViewModel.getGetDataSourceFactory(), interfaceC3048aMo12172C, 3120);
            BoxKt.m7200a(C1882e.m6778d(c2024l.mo7509j(companion), Color.m13120n(Color.INSTANCE.m13131a(), 0.2f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), interfaceC3048aMo12172C, 0);
            Media3VideoPlayerKt.HandleState(interfaceC53426d3M167615b, c2024l.mo7508d(companion, companion2.m12802e()), c2024l.mo7508d(companion, companion2.m12802e()), false, interfaceC3048aMo12172C, 0, 8);
            interfaceC3048aMo12172C.mo12244l();
            String text = storiesActivityViewModel.getText(index);
            interfaceC3048aMo12172C.mo12271u(418585672);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(storiesActivityViewModel) | interfaceC3048aMo12172C.mo12283y(index) | interfaceC3048aMo12172C.mo12203Q(context);
            Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O6 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O6 = new Function0() { // from class: com.expedia.bookings.stories.j
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return StoriesComposablesKt.Story$lambda$23$lambda$20$lambda$19(storiesActivityViewModel, index, context);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O6);
            }
            interfaceC3048aMo12172C.mo12262r();
            int i19 = i17 << 6;
            AnimatedButton(c2024l, text, i14, pagerState, (Function0) objMo12199O6, interfaceC3048aMo12172C, (i19 & 896) | 6 | (i19 & 7168));
            interfaceC3048a2 = interfaceC3048aMo12172C;
            Unit unit2 = Unit.f159932a;
            interfaceC3048a2.mo12271u(418588617);
            boolean zMo12203Q3 = ((i17 & 896) == 256) | interfaceC3048a2.mo12203Q(storiesActivityViewModel) | interfaceC3048a2.mo12203Q(interfaceC4371k);
            Object objMo12199O7 = interfaceC3048a2.mo12199O();
            if (zMo12203Q3 || objMo12199O7 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O7 = new StoriesComposablesKt$Story$2$4$1(interfaceC53426d3, storiesActivityViewModel, interfaceC4371k, null);
                interfaceC3048a2.mo12187I(objMo12199O7);
            }
            interfaceC3048a2.mo12262r();
            C90423g0.m167427g(unit2, (Function2) objMo12199O7, interfaceC3048a2, 6);
            interfaceC3048a2.mo12271u(418593649);
            boolean zMo12203Q4 = ((i17 & 112) == 32) | interfaceC3048a2.mo12203Q(storiesActivityViewModel) | interfaceC3048a2.mo12203Q(interfaceC4371k) | (i18 == 4);
            Object objMo12199O8 = interfaceC3048a2.mo12199O();
            if (zMo12203Q4 || objMo12199O8 == InterfaceC3048a.INSTANCE.m12453a()) {
                unit = unit2;
                Object storiesComposablesKt$Story$2$5$1 = new StoriesComposablesKt$Story$2$5$1(storiesActivityViewModel, interfaceC4371k, i14, pagerState, null);
                interfaceC3048a2.mo12187I(storiesComposablesKt$Story$2$5$1);
                objMo12199O8 = storiesComposablesKt$Story$2$5$1;
            } else {
                unit = unit2;
            }
            interfaceC3048a2.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O8, interfaceC3048a2, 6);
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.stories.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return StoriesComposablesKt.Story$lambda$24(i14, pagerState, interfaceC53426d3, storiesActivityViewModel, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final InterfaceC4149x Story$lambda$10(InterfaceC53426d3<? extends InterfaceC4149x> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC53418c0 Story$lambda$15$lambda$14(StoriesActivityViewModel storiesActivityViewModel, InterfaceC4371k interfaceC4371k, int i14, InterfaceC53426d3 interfaceC53426d3, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        final AbstractC4126q lifecycle = Story$lambda$10(interfaceC53426d3).getLifecycle();
        final InterfaceC4139u interfaceC4139uCreateObserver = storiesActivityViewModel.createObserver(interfaceC4371k, i14);
        lifecycle.mo18743a(interfaceC4139uCreateObserver);
        return new InterfaceC53418c0() { // from class: com.expedia.bookings.stories.StoriesComposablesKt$Story$lambda$15$lambda$14$$inlined$onDispose$1
            @Override // kotlin.InterfaceC53418c0
            public void dispose() {
                lifecycle.mo18746d(interfaceC4139uCreateObserver);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Story$lambda$23$lambda$17$lambda$16(StoriesActivityViewModel storiesActivityViewModel, InterfaceC53426d3 interfaceC53426d3, InterfaceC4371k interfaceC4371k) {
        storiesActivityViewModel.storyOnClick((VideoState) interfaceC53426d3.getValue(), interfaceC4371k);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Story$lambda$23$lambda$20$lambda$19(StoriesActivityViewModel storiesActivityViewModel, int i14, Context context) {
        storiesActivityViewModel.ctaClicked(i14, context);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Story$lambda$24(int i14, PagerState pagerState, InterfaceC53426d3 interfaceC53426d3, StoriesActivityViewModel storiesActivityViewModel, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        Story(i14, pagerState, interfaceC53426d3, storiesActivityViewModel, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    private static final void SwipeUp(final InterfaceC2021k interfaceC2021k, final long j14, final InterfaceC53426d3<Boolean> interfaceC53426d3, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-656388382);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(interfaceC2021k) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12286z(j14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53426d3) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-656388382, i15, -1, "com.expedia.bookings.stories.SwipeUp (StoriesComposables.kt:191)");
            }
            interfaceC3048aMo12172C.mo12271u(341679401);
            if (!interfaceC53426d3.getValue().booleanValue()) {
                Unit unit = Unit.f159932a;
                interfaceC3048aMo12172C.mo12271u(341681069);
                boolean z14 = ((i15 & 112) == 32) | ((i15 & 7168) == 2048);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new StoriesComposablesKt$SwipeUp$1$1(j14, function0, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            }
            interfaceC3048aMo12172C.mo12262r();
            LottieSwipeUp(interfaceC2021k, !interfaceC53426d3.getValue().booleanValue(), interfaceC3048aMo12172C, i15 & 14);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.stories.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return StoriesComposablesKt.SwipeUp$lambda$27(interfaceC2021k, j14, interfaceC53426d3, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SwipeUp$lambda$27(InterfaceC2021k interfaceC2021k, long j14, InterfaceC53426d3 interfaceC53426d3, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        SwipeUp(interfaceC2021k, j14, interfaceC53426d3, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NotNull
    public static final AbstractC53500u1<LottieAnimationIterations> getLocalLottieAnimationIterations() {
        return LocalLottieAnimationIterations;
    }
}
