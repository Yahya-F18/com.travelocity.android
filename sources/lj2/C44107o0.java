package lj2;

import android.content.Context;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import cj2.C8290c;
import jj2.C37003b;
import jj2.C37004c;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import od0.VideoExperienceCarousalQuery;
import p659v1.InterfaceC77038w;
import s72.C68042r;
import tz2.InterfaceC74590v;

/* compiled from: VideoExperienceProgressionBar.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a+\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lod0/a$p0;", "progressionBarData", "Landroidx/compose/ui/Modifier;", "modifier", "Lcj2/c;", "intentLauncher", "", "d", "(Lod0/a$p0;Landroidx/compose/ui/Modifier;Lcj2/c;Landroidx/compose/runtime/a;II)V", "one-graph-experience_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: lj2.o0 */
/* loaded from: classes2.dex */
public final class C44107o0 {
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m138616d(@org.jetbrains.annotations.NotNull final od0.VideoExperienceCarousalQuery.ProgressionBar r25, androidx.compose.p019ui.Modifier r26, cj2.C8290c r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 417
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lj2.C44107o0.m138616d(od0.a$p0, androidx.compose.ui.Modifier, cj2.c, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final Unit m138617e(VideoExperienceCarousalQuery.ProgressionBar progressionBar, InterfaceC74590v interfaceC74590v, C37004c c37004c, C8290c c8290c, Context context) {
        VideoExperienceCarousalQuery.Analytics analytics = progressionBar.getButton().getAnalytics();
        if (analytics != null) {
            C68042r.m213549l(interfaceC74590v, C37003b.m110543c(analytics));
        }
        if (progressionBar.getInteractionAnalytics() != null) {
            c37004c.m110550b("Travel Video", progressionBar.getInteractionAnalytics().getVideoExperienceAnalyticEvent().getPayload());
        }
        if (progressionBar.getDeeplink() != null) {
            C8290c.m33987b(c8290c, context, progressionBar.getDeeplink().getValue(), false, false, false, false, false, 124, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m138618f(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m138619g(VideoExperienceCarousalQuery.ProgressionBar progressionBar, Modifier modifier, C8290c c8290c, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m138616d(progressionBar, modifier, c8290c, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
