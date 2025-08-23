package kotlin;

import android.content.res.Resources;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.C3274k;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.stories.StoriesConstants;
import com.expediagroup.egds.components.core.composables.C18422e0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.egds.tokens.C18522g;
import com.p063eg.shareduicomponents.engagement.C9221R;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import sb3.AbstractC68185j;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;

/* compiled from: TravelStoryFullScreen.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001ab\u0010\u000e\u001a\u00020\u00052\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042!\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00050\bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u000f\u0010\u0010\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001aN\u0010\u0012\u001a\u00020\u00052\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042!\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00050\bH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a/\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Luz2/d;", "", "Lv12/o0;", "itemList", "Lkotlin/Function0;", "", "close", "retry", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "deeplink", "onClickSearch", "q", "(Luz2/d;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "m", "(Landroidx/compose/runtime/a;I)V", "o", "(Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Ltz2/v;", "tracking", "Lke/l;", "analyticsCloseButtonData", "h", "(Ltz2/v;Lke/l;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "engagement_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: v12.n0 */
/* loaded from: classes19.dex */
public final class C77084n0 {
    /* renamed from: h */
    public static final void m241814h(@NotNull final InterfaceC74590v tracking, final ClientSideAnalytics clientSideAnalytics, @NotNull final Function0<Unit> close, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(close, "close");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2115239306);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tracking) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(clientSideAnalytics) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(close) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2115239306, i15, -1, "com.eg.shareduicomponents.engagement.travelstory.CloseButtonToolbar (TravelStoryFullScreen.kt:89)");
            }
            final String strM223057b = C71330i.m223057b(C9221R.string.egstories_close_videos_button_label, interfaceC3048aMo12172C, 0);
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM6657c = FocusableKt.m6657c(C3274k.m13892a(companion, 1.0f), true, null, 2, null);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6657c);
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
            Modifier modifierMo7508d = c2024l.mo7508d(companion, companion2.m12812o());
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM6657c2 = FocusableKt.m6657c(C3519q2.m15206a(C1882e.m6778d(C2043r1.m7587v(C3080h.m12843a(C1998d1.m7352o(modifierMo7508d, c18518c.m48136D5(interfaceC3048aMo12172C, i16), c18518c.m48477u5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 12, null), C2329e.m8723g()), c18518c.m48412m4(interfaceC3048aMo12172C, i16)), C18516a.f60310a.m47842q5(interfaceC3048aMo12172C, C18516a.f60311b), null, 2, null), StoriesConstants.CLOSE_BUTTON), true, null, 2, null);
            interfaceC3048aMo12172C.mo12271u(-1915904434);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(strM223057b);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: v12.j0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C77084n0.m241817k(strM223057b, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM6657c2, false, (Function1) objMo12199O, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7207h2 = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241498f);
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
            Modifier modifierMo7508d2 = c2024l.mo7508d(companion, companion2.m12802e());
            interfaceC3048aMo12172C.mo12271u(1890387988);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion4 = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion4.m12453a()) {
                objMo12199O2 = new Function1() { // from class: v12.k0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C77084n0.m241815i((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM6657c3 = FocusableKt.m6657c(C77028m.m241495c(modifierMo7508d2, (Function1) objMo12199O2), false, null, 2, null);
            interfaceC3048aMo12172C.mo12271u(1890390537);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(clientSideAnalytics) | ((i15 & 896) == 256);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion4.m12453a()) {
                objMo12199O3 = new Function0() { // from class: v12.l0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C77084n0.m241816j(tracking, clientSideAnalytics, close);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18470y.m46502c(C18522g.f60324a.m48569q(interfaceC3048aMo12172C, C18522g.f60325b), EnumC59867a.f237977h, Color.INSTANCE.m13139i(), C2258n.m8471d(modifierM6657c3, false, null, null, (Function0) objMo12199O3, 7, null), null, interfaceC3048aMo12172C, 432, 16);
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: v12.m0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77084n0.m241818l(tracking, clientSideAnalytics, close, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m241815i(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m241816j(InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics, Function0 function0) {
        C77054d0.INSTANCE.m241745b(interfaceC74590v, clientSideAnalytics);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m241817k(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m241818l(InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m241814h(interfaceC74590v, clientSideAnalytics, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m241819m(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-743359721);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-743359721, i14, -1, "com.eg.shareduicomponents.engagement.travelstory.LoadingState (TravelStoryFullScreen.kt:60)");
            }
            Modifier modifierM7571f = C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7421b(), InterfaceC3070c.INSTANCE.m12804g(), interfaceC3048aMo12172C, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7571f);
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
            C18422e0.m45866b(AbstractC68185j.c.f272777i, null, null, interfaceC3048aMo12172C, AbstractC68185j.c.f272778j, 6);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: v12.i0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77084n0.m241820n(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m241820n(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m241819m(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m241821o(@NotNull final List<TravelStoryFullScreenVideoData> itemList, @NotNull final Function0<Unit> close, @NotNull final Function1<? super String, Unit> onClickSearch, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        Intrinsics.checkNotNullParameter(close, "close");
        Intrinsics.checkNotNullParameter(onClickSearch, "onClickSearch");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1683638699);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(itemList) ? 4 : 2) | i14;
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
                C3049b.m12472S(-1683638699, i15, -1, "com.eg.shareduicomponents.engagement.travelstory.StoriesContainer (TravelStoryFullScreen.kt:76)");
            }
            C77096t0.m241833e(itemList, close, onClickSearch, interfaceC3048aMo12172C, i15 & 1022);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: v12.h0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77084n0.m241822p(itemList, close, onClickSearch, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m241822p(List list, Function0 function0, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m241821o(list, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m241823q(@NotNull final AbstractC76863d<? extends List<TravelStoryFullScreenVideoData>> itemList, @NotNull final Function0<Unit> close, @NotNull final Function0<Unit> retry, @NotNull final Function1<? super String, Unit> onClickSearch, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        Intrinsics.checkNotNullParameter(close, "close");
        Intrinsics.checkNotNullParameter(retry, "retry");
        Intrinsics.checkNotNullParameter(onClickSearch, "onClickSearch");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-258135402);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(itemList) : interfaceC3048aMo12172C.mo12203Q(itemList) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(close) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(retry) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClickSearch) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-258135402, i15, -1, "com.eg.shareduicomponents.engagement.travelstory.TravelStoryFullScreen (TravelStoryFullScreen.kt:46)");
            }
            if (itemList instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(1899133250);
                m241821o((List) ((AbstractC76863d.Success) itemList).mo240752a(), close, onClickSearch, interfaceC3048aMo12172C, ((i15 >> 3) & 896) | (i15 & 112));
                interfaceC3048aMo12172C.mo12262r();
            } else if (itemList instanceof AbstractC76863d.Loading) {
                interfaceC3048aMo12172C.mo12271u(1899137730);
                m241819m(interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (!(itemList instanceof AbstractC76863d.Error)) {
                    interfaceC3048aMo12172C.mo12271u(1899131858);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(1899139168);
                C90457e.m241747b(close, retry, interfaceC3048aMo12172C, (i15 >> 3) & WebSocketProtocol.PAYLOAD_SHORT);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: v12.g0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77084n0.m241824r(itemList, close, retry, onClickSearch, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m241824r(AbstractC76863d abstractC76863d, Function0 function0, Function0 function02, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m241823q(abstractC76863d, function0, function02, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
