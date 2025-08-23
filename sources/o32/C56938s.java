package o32;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.flights.C9223R;
import com.p063eg.shareduicomponents.flights.flightDetails.mapper.Toolbar;
import d52.C21273d;
import io.ably.lib.transport.Defaults;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.vr0;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p32.ActionButtonData;
import p32.CTAButtonData;
import p32.ErrorData;
import p32.FlightsSelectedJourneySection;
import pq1.C60875j;
import r32.AbstractC63616a;
import rz2.C66903q;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import xb3.AbstractC82441k;

/* compiled from: DetailSideSheet.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u001ac\u0010\r\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a;\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a1\u0010\u0016\u001a\u00020\t2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a%\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u00182\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u000f\u0010\u001c\u001a\u00020\tH\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a=\u0010\u001f\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0003¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Lr32/a;", "state", "Lcom/eg/shareduicomponents/flights/flightDetails/mapper/Toolbar;", "toolbar", "", "tripType", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "", "onActionButtonClick", "onNavigationItemClick", "onErrorAction", "q", "(Lr32/a;Lcom/eg/shareduicomponents/flights/flightDetails/mapper/Toolbar;Ljava/lang/String;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lp32/q;", "flightsSelectedJourneySection", "A", "(Lp32/q;Landroidx/compose/ui/Modifier;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "", "Lp32/y;", "journeySection", "y", "(Ljava/util/List;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lp32/b;", "actionButtonData", "n", "(Lp32/b;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "E", "(Landroidx/compose/runtime/a;I)V", "content", Defaults.ABLY_VERSION_PARAM, "(Lcom/eg/shareduicomponents/flights/flightDetails/mapper/Toolbar;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: o32.s */
/* loaded from: classes19.dex */
public final class C56938s {

    /* compiled from: DetailSideSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: o32.s$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC63616a f225563d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f225564e;

        /* renamed from: f */
        public final /* synthetic */ String f225565f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f225566g;

        public a(AbstractC63616a abstractC63616a, Function0<Unit> function0, String str, Function0<Unit> function02) {
            this.f225563d = abstractC63616a;
            this.f225564e = function0;
            this.f225565f = str;
            this.f225566g = function02;
        }

        /* renamed from: a */
        public final void m177559a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            if ((i14 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1428951070, i14, -1, "com.eg.shareduicomponents.flights.flightDetails.composable.DetailSideSheet.<anonymous> (DetailSideSheet.kt:59)");
            }
            AbstractC63616a abstractC63616a = this.f225563d;
            if (abstractC63616a instanceof AbstractC63616a.d) {
                interfaceC3048a2.mo12271u(-437239943);
                C56938s.m177529E(interfaceC3048a2, 0);
                interfaceC3048a2.mo12262r();
            } else if (abstractC63616a instanceof AbstractC63616a.Error) {
                interfaceC3048a2.mo12271u(-437142262);
                C56944v.m177567c(C1998d1.m7350m(Modifier.INSTANCE, C18518c.f60317a.m48128C5(interfaceC3048a2, C18518c.f60318b), 0.0f, 2, null), ((AbstractC63616a.Error) this.f225563d).getErrorData(), this.f225564e, interfaceC3048a2, 0, 0);
                interfaceC3048a2.mo12262r();
            } else if (abstractC63616a instanceof AbstractC63616a.Loaded) {
                interfaceC3048a2.mo12271u(-436787312);
                if (((AbstractC63616a.Loaded) this.f225563d).getFlightsSelectedJourneySection().m185928c().isEmpty()) {
                    interfaceC3048a2.mo12271u(-436718771);
                    Resources resources = ((Context) interfaceC3048a2.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getResources();
                    Modifier modifierM7350m = C1998d1.m7350m(Modifier.INSTANCE, C18518c.f60317a.m48128C5(interfaceC3048a2, C18518c.f60318b), 0.0f, 2, null);
                    String string = resources.getString(C9223R.string.no_internet_connection);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    String string2 = resources.getString(C9223R.string.no_internet_connection_message_v1);
                    String string3 = resources.getString(C9223R.string.try_again);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    C56944v.m177567c(modifierM7350m, new ErrorData(0, string, string2, new CTAButtonData(string3, null, null, null, 14, null), 1, null), this.f225564e, interfaceC3048a2, 0, 0);
                    interfaceC3048a2.mo12262r();
                } else {
                    interfaceC3048a2.mo12271u(-435972818);
                    C56938s.m177525A(((AbstractC63616a.Loaded) this.f225563d).getFlightsSelectedJourneySection(), null, this.f225565f, this.f225566g, interfaceC3048a2, 0, 2);
                    interfaceC3048a2 = interfaceC3048a2;
                    interfaceC3048a2.mo12262r();
                }
                interfaceC3048a2.mo12262r();
            } else {
                interfaceC3048a2.mo12271u(-435668956);
                interfaceC3048a2.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m177559a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01f2  */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3, types: [boolean, int] */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m177525A(final p32.FlightsSelectedJourneySection r27, androidx.compose.p019ui.Modifier r28, final java.lang.String r29, kotlin.jvm.functions.Function0<kotlin.Unit> r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 860
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o32.C56938s.m177525A(p32.q, androidx.compose.ui.Modifier, java.lang.String, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: B */
    public static final Unit m177526B(InterfaceC53449i1 interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m177527C(FlightsSelectedJourneySection flightsSelectedJourneySection, Modifier modifier, String str, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m177525A(flightsSelectedJourneySection, modifier, str, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m177528D() {
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final void m177529E(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1129084306);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1129084306, i14, -1, "com.eg.shareduicomponents.flights.flightDetails.composable.LoadingView (DetailSideSheet.kt:218)");
            }
            C60875j.m190242r(C1998d1.m7348k(Modifier.INSTANCE, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b)), null, null, null, null, 0.0f, null, interfaceC3048aMo12172C, 0, WebSocketProtocol.PAYLOAD_SHORT);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: o32.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C56938s.m177530F(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: F */
    public static final Unit m177530F(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m177529E(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m177546n(@NotNull final ActionButtonData actionButtonData, @NotNull final Function0<Unit> onActionButtonClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(actionButtonData, "actionButtonData");
        Intrinsics.checkNotNullParameter(onActionButtonClick, "onActionButtonClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-839776444);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(actionButtonData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onActionButtonClick) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-839776444, i15, -1, "com.eg.shareduicomponents.flights.flightDetails.composable.ActionButtonView (DetailSideSheet.kt:197)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            int i16 = i15;
            AbstractC82441k.d dVar = AbstractC82441k.d.f340283b;
            String label = actionButtonData.getLabel();
            Modifier modifierM62471c = C21273d.m62471c(C3519q2.m15206a(Modifier.INSTANCE, "See fare button"), actionButtonData.getWidth());
            interfaceC3048aMo12172C.mo12271u(9213137);
            boolean zMo12203Q = ((i16 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(actionButtonData) | interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: o32.h
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C56938s.m177547o(actionButtonData, onActionButtonClick, tracking);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45618g(dVar, (Function0) objMo12199O, modifierM62471c, null, label, null, false, false, false, null, interfaceC3048aMo12172C, 6, 1000);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: o32.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C56938s.m177548p(actionButtonData, onActionButtonClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m177547o(ActionButtonData actionButtonData, Function0 function0, InterfaceC74590v interfaceC74590v) {
        ClientSideAnalytics clientSideAnalytics = actionButtonData.getClientSideAnalytics();
        if (clientSideAnalytics != null) {
            vr0 eventType = clientSideAnalytics.getEventType();
            InterfaceC74590v.a.m234672f(interfaceC74590v, clientSideAnalytics.getReferrerId(), clientSideAnalytics.getLinkName(), eventType != null ? eventType.getRawValue() : null, null, 8, null);
        }
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m177548p(ActionButtonData actionButtonData, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m177546n(actionButtonData, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0132  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m177549q(@org.jetbrains.annotations.NotNull final r32.AbstractC63616a r16, @org.jetbrains.annotations.NotNull final com.p063eg.shareduicomponents.flights.flightDetails.mapper.Toolbar r17, final java.lang.String r18, androidx.compose.p019ui.Modifier r19, kotlin.jvm.functions.Function0<kotlin.Unit> r20, kotlin.jvm.functions.Function0<kotlin.Unit> r21, kotlin.jvm.functions.Function0<kotlin.Unit> r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 425
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o32.C56938s.m177549q(r32.a, com.eg.shareduicomponents.flights.flightDetails.mapper.Toolbar, java.lang.String, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: r */
    public static final Unit m177550r() {
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m177551s() {
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m177552t() {
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m177553u(AbstractC63616a abstractC63616a, Toolbar toolbar, String str, Modifier modifier, Function0 function0, Function0 function02, Function0 function03, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m177549q(abstractC63616a, toolbar, str, modifier, function0, function02, function03, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:88:? A[RETURN, SYNTHETIC] */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m177554v(final com.p063eg.shareduicomponents.flights.flightDetails.mapper.Toolbar r25, final androidx.compose.p019ui.Modifier r26, final kotlin.jvm.functions.Function0<kotlin.Unit> r27, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) {
        /*
            Method dump skipped, instructions count: 497
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o32.C56938s.m177554v(com.eg.shareduicomponents.flights.flightDetails.mapper.Toolbar, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: w */
    public static final Unit m177555w(Toolbar toolbar, Function0 function0, InterfaceC74590v interfaceC74590v) {
        ClientSideAnalytics clientSideAnalytics = toolbar.getClientSideAnalytics();
        if (clientSideAnalytics != null) {
            vr0 eventType = clientSideAnalytics.getEventType();
            InterfaceC74590v.a.m234672f(interfaceC74590v, clientSideAnalytics.getReferrerId(), clientSideAnalytics.getLinkName(), eventType != null ? eventType.getRawValue() : null, null, 8, null);
        }
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m177556x(Toolbar toolbar, Modifier modifier, Function0 function0, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m177554v(toolbar, modifier, function0, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01ea  */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m177557y(final java.util.List<p32.JourneySections> r16, final java.lang.String r17, androidx.compose.p019ui.Modifier r18, androidx.compose.runtime.InterfaceC3048a r19, final int r20, final int r21) {
        /*
            Method dump skipped, instructions count: 503
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o32.C56938s.m177557y(java.util.List, java.lang.String, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: z */
    public static final Unit m177558z(List list, String str, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m177557y(list, str, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
