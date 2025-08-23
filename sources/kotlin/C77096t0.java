package kotlin;

import android.content.res.Resources;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.p063eg.shareduicomponents.engagement.C9221R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C77054d0;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import p658v0.C76975c;
import qe3.C62285a;
import rz2.C66903q;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import ve3.EGDSTeamVideoGestureAccessibilityData;
import ve3.MoreOptionControls;
import ve3.PagingControls;
import ve3.VideoControls;

/* compiled from: TravelStoryImmersiveView.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aN\u0010\f\u001a\u00020\u00042\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032!\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00040\u0006H\u0007¢\u0006\u0004\b\f\u0010\r\u001az\u0010\u0010\u001a<\u00128\u00126\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00040\u000e0\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002!\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00040\u0006H\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001at\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00012\b\b\u0002\u0010\u0013\u001a\u00020\u000f2\b\b\u0002\u0010\u0014\u001a\u00020\u000f2\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00062!\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00040\u0006H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001ag\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00072\b\b\u0002\u0010\u001a\u001a\u00020\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\u000f2\b\b\u0002\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u000f2\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a5\u0010#\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001e2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$\u001a\u000f\u0010&\u001a\u00020%H\u0003¢\u0006\u0004\b&\u0010'¨\u0006("}, m122960d2 = {"", "Lv12/o0;", "videoItems", "Lkotlin/Function0;", "", "close", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "deeplink", "onClickSearch", "e", "(Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lkotlin/Function4;", "", "n", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)Ljava/util/List;", "videoData", "isVideoPlaying", "isVideoMuted", "onToggleMute", "onTogglePlay", "h", "(Lv12/o0;ZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "videoUrl", "autoPlayVideo", "isImmersiveView", "j", "(Ljava/lang/String;ZZZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "", "prev", "current", "Ltz2/v;", "tracking", "m", "(IILjava/util/List;Ltz2/v;)V", "Lve3/a;", "l", "(Landroidx/compose/runtime/a;I)Lve3/a;", "engagement_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: v12.t0 */
/* loaded from: classes19.dex */
public final class C77096t0 {

    /* compiled from: TravelStoryImmersiveView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: v12.t0$a */
    public static final class a implements Function6<Boolean, Boolean, Function0<? extends Unit>, Function1<? super Boolean, ? extends Unit>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TravelStoryFullScreenVideoData f313152d;

        /* renamed from: e */
        public final /* synthetic */ Function1<String, Unit> f313153e;

        /* JADX WARN: Multi-variable type inference failed */
        public a(TravelStoryFullScreenVideoData travelStoryFullScreenVideoData, Function1<? super String, Unit> function1) {
            this.f313152d = travelStoryFullScreenVideoData;
            this.f313153e = function1;
        }

        /* renamed from: a */
        public final void m241843a(boolean z14, boolean z15, Function0<Unit> function0, Function1<? super Boolean, Unit> function1, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            if ((i14 & 6) == 0) {
                i15 = (interfaceC3048a.mo12274v(z14) ? 4 : 2) | i14;
            } else {
                i15 = i14;
            }
            if ((i14 & 48) == 0) {
                i15 |= interfaceC3048a.mo12274v(z15) ? 32 : 16;
            }
            if ((i14 & 384) == 0) {
                i15 |= interfaceC3048a.mo12203Q(function0) ? 256 : 128;
            }
            if ((i14 & 3072) == 0) {
                i15 |= interfaceC3048a.mo12203Q(function1) ? 2048 : 1024;
            }
            if ((i15 & 9363) == 9362 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-723412163, i15, -1, "com.eg.shareduicomponents.engagement.travelstory.storiesPlayerWrappers.<anonymous>.<anonymous> (TravelStoryImmersiveView.kt:55)");
            }
            C77096t0.m241836h(this.f313152d, z14, z15, function0, function1, this.f313153e, interfaceC3048a, (i15 << 3) & 65520, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function6
        /* renamed from: p */
        public /* bridge */ /* synthetic */ Unit mo10115p(Boolean bool, Boolean bool2, Function0<? extends Unit> function0, Function1<? super Boolean, ? extends Unit> function1, InterfaceC3048a interfaceC3048a, Integer num) {
            m241843a(bool.booleanValue(), bool2.booleanValue(), function0, function1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: e */
    public static final void m241833e(@NotNull final List<TravelStoryFullScreenVideoData> videoItems, @NotNull final Function0<Unit> close, @NotNull final Function1<? super String, Unit> onClickSearch, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(videoItems, "videoItems");
        Intrinsics.checkNotNullParameter(close, "close");
        Intrinsics.checkNotNullParameter(onClickSearch, "onClickSearch");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1623892080);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(videoItems) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(close) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClickSearch) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1623892080, i15, -1, "com.eg.shareduicomponents.engagement.travelstory.ImmersiveStoryCarrousel (TravelStoryImmersiveView.kt:23)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            interfaceC3048aMo12172C.mo12271u(-143524533);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(videoItems) | interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function2() { // from class: v12.p0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return C77096t0.m241834f(videoItems, tracking, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function2 function2 = (Function2) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C62285a.m194036c(m241842n(videoItems, onClickSearch, interfaceC3048aMo12172C, (i15 & 14) | ((i15 >> 3) & 112)), 0, true, m241840l(interfaceC3048aMo12172C, 0), null, function2, interfaceC3048aMo12172C, (EGDSTeamVideoGestureAccessibilityData.f317120d << 9) | 432, 16);
            C77084n0.m241814h(tracking, videoItems.get(0).getCloseIcon().getAnalytics(), close, interfaceC3048aMo12172C, (i15 << 3) & 896);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: v12.q0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77096t0.m241835g(videoItems, close, onClickSearch, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m241834f(List list, InterfaceC74590v interfaceC74590v, int i14, int i15) {
        m241841m(i14, i15, list, interfaceC74590v);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m241835g(List list, Function0 function0, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m241833e(list, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x019d  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m241836h(@org.jetbrains.annotations.NotNull final kotlin.TravelStoryFullScreenVideoData r18, boolean r19, boolean r20, final kotlin.jvm.functions.Function0<kotlin.Unit> r21, final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r22, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 428
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C77096t0.m241836h(v12.o0, boolean, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final Unit m241837i(TravelStoryFullScreenVideoData travelStoryFullScreenVideoData, boolean z14, boolean z15, Function0 function0, Function1 function1, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m241836h(travelStoryFullScreenVideoData, z14, z15, function0, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00fd  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m241838j(@org.jetbrains.annotations.NotNull final java.lang.String r17, boolean r18, boolean r19, boolean r20, final boolean r21, kotlin.jvm.functions.Function0<kotlin.Unit> r22, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 382
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C77096t0.m241838j(java.lang.String, boolean, boolean, boolean, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: k */
    public static final Unit m241839k(String str, boolean z14, boolean z15, boolean z16, boolean z17, Function0 function0, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m241838j(str, z14, z15, z16, z17, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final EGDSTeamVideoGestureAccessibilityData m241840l(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        interfaceC3048a.mo12271u(1027413221);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1027413221, i14, -1, "com.eg.shareduicomponents.engagement.travelstory.accessibilityData (TravelStoryImmersiveView.kt:139)");
        }
        MoreOptionControls moreOptionControls = new MoreOptionControls(C71330i.m223057b(C9221R.string.egstories_close_menu_button_label, interfaceC3048a, 0), "", C71330i.m223057b(C9221R.string.egstories_show_accessible_controls_button_label, interfaceC3048a, 0), "", "", C71330i.m223057b(C9221R.string.egstories_hide_accessible_controls_button_label, interfaceC3048a, 0), "");
        String strM223057b = C71330i.m223057b(C9221R.string.egstories_video_controls_section_heading, interfaceC3048a, 0);
        String strM223057b2 = C71330i.m223057b(C9221R.string.egstories_more_options_button_label, interfaceC3048a, 0);
        String strM223057b3 = C71330i.m223057b(C9221R.string.egstories_mute_video_button_label, interfaceC3048a, 0);
        EGDSTeamVideoGestureAccessibilityData eGDSTeamVideoGestureAccessibilityData = new EGDSTeamVideoGestureAccessibilityData(moreOptionControls, new VideoControls(strM223057b, C71330i.m223057b(C9221R.string.egstories_play_video_button_label, interfaceC3048a, 0), C71330i.m223057b(C9221R.string.egstories_pause_video_button_label, interfaceC3048a, 0), C71330i.m223057b(C9221R.string.egstories_unmute_video_button_label, interfaceC3048a, 0), strM223057b3, strM223057b2), new PagingControls("", C71330i.m223057b(C9221R.string.egstories_prev_video_button_label, interfaceC3048a, 0), "", C71330i.m223057b(C9221R.string.egstories_next_video_button_label, interfaceC3048a, 0), ""));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return eGDSTeamVideoGestureAccessibilityData;
    }

    /* renamed from: m */
    public static final void m241841m(int i14, int i15, List<TravelStoryFullScreenVideoData> list, InterfaceC74590v interfaceC74590v) {
        ClientSideAnalytics playPauseAnalytics = list.get(i15).getTravelStoryVideo().getPlayPauseAnalytics();
        C77054d0.Companion companion = C77054d0.INSTANCE;
        companion.m241745b(interfaceC74590v, playPauseAnalytics);
        if (i14 != i15) {
            companion.m241745b(interfaceC74590v, list.get(i14).getSwipeAnalytics());
        }
    }

    /* renamed from: n */
    public static final List<Function6<Boolean, Boolean, Function0<Unit>, Function1<? super Boolean, Unit>, InterfaceC3048a, Integer, Unit>> m241842n(List<TravelStoryFullScreenVideoData> list, Function1<? super String, Unit> function1, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(645083822);
        if (C3049b.m12463J()) {
            C3049b.m12472S(645083822, i14, -1, "com.eg.shareduicomponents.engagement.travelstory.storiesPlayerWrappers (TravelStoryImmersiveView.kt:52)");
        }
        List<TravelStoryFullScreenVideoData> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(C76975c.m241308e(-723412163, true, new a((TravelStoryFullScreenVideoData) it.next(), function1), interfaceC3048a, 54));
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return arrayList;
    }
}
