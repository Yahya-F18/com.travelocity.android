package vb2;

import android.content.Context;
import android.os.Build;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.core.app.C3747q;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18461t0;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsStylizedText;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ly.LodgingPriceInsightTrackingView;
import md0.p32;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p723x0.C81225c;
import pz2.C61719f;
import qq1.C62919e0;
import vq1.C78233p;
import w12.EnumC78671a;
import zk2.InterfaceC87968d;

/* compiled from: LodgingPriceAlertsInsightsView.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aG\u0010\n\u001a\u00020\u00072\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a5\u0010\u0010\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a?\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0003¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lly/g;", "view", "Lvb2/k1;", "state", "Lzk2/d;", "permissionHandler", "Lkotlin/Function0;", "", "onAppeared", "onToggled", "h", "(Lly/g;Lvb2/k1;Lzk2/d;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "", "description", "", "isToggleOn", "j", "(Ljava/lang/String;Lzk2/d;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/Modifier;", "modifier", "Lge/c9;", "Lmd0/p32;", "subscriptionStatusType", "onBellClick", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/Modifier;Lge/c9;Lzk2/d;Lmd0/p32;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vb2.k0 */
/* loaded from: classes19.dex */
public final class C77569k0 {
    /* renamed from: f */
    public static final void m243382f(final Modifier modifier, final EgdsStylizedText egdsStylizedText, final InterfaceC87968d interfaceC87968d, final p32 p32Var, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC87968d interfaceC87968d2;
        p32 p32Var2;
        Function0<Unit> function02;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-160170647);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(egdsStylizedText) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            interfaceC87968d2 = interfaceC87968d;
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC87968d2) ? 256 : 128;
        } else {
            interfaceC87968d2 = interfaceC87968d;
        }
        if ((i14 & 3072) == 0) {
            p32Var2 = p32Var;
            i15 |= interfaceC3048aMo12172C.mo12268t(p32Var2) ? 2048 : 1024;
        } else {
            p32Var2 = p32Var;
        }
        if ((i14 & 24576) == 0) {
            function02 = function0;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function02) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            function02 = function0;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-160170647, i15, -1, "com.eg.shareduicomponents.lodging.common.priceAlerts.LodgingPriceAlertsBellToggle (LodgingPriceAlertsInsightsView.kt:100)");
            }
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C62919e0.m195855b(C3519q2.m15206a(InterfaceC2035o1.m7538e(C2038p1.f10238a, Modifier.INSTANCE, 1.0f, false, 2, null), "PRICE_ALERT_MESSAGE"), egdsStylizedText, 0, 0, 0, interfaceC3048aMo12172C, i15 & 112, 28);
            C77603y.m243452n(null, false, p32Var2, interfaceC87968d2, function02, interfaceC3048aMo12172C, ((i15 >> 3) & 896) | 48 | ((i15 << 3) & 7168) | (i15 & 57344), 1);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vb2.g0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77569k0.m243383g(modifier, egdsStylizedText, interfaceC87968d, p32Var, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m243383g(Modifier modifier, EgdsStylizedText egdsStylizedText, InterfaceC87968d interfaceC87968d, p32 p32Var, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m243382f(modifier, egdsStylizedText, interfaceC87968d, p32Var, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final void m243384h(final LodgingPriceInsightTrackingView lodgingPriceInsightTrackingView, final LodgingPriceAlertsState lodgingPriceAlertsState, @NotNull final InterfaceC87968d permissionHandler, @NotNull final Function0<Unit> onAppeared, @NotNull final Function0<Unit> onToggled, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(permissionHandler, "permissionHandler");
        Intrinsics.checkNotNullParameter(onAppeared, "onAppeared");
        Intrinsics.checkNotNullParameter(onToggled, "onToggled");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(402064752);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(lodgingPriceInsightTrackingView) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(lodgingPriceAlertsState) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(permissionHandler) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onAppeared) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onToggled) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        int i16 = i15;
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(402064752, i16, -1, "com.eg.shareduicomponents.lodging.common.priceAlerts.LodgingPriceAlertsInsightsView (LodgingPriceAlertsInsightsView.kt:33)");
            }
            EgdsStylizedText egdsStylizedTextM243395f = lodgingPriceAlertsState != null ? lodgingPriceAlertsState.m243395f(lodgingPriceInsightTrackingView) : null;
            if (egdsStylizedTextM243395f == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else if (C61719f.m192516a(EnumC78671a.f322513f1, true, interfaceC3048aMo12172C, 54, 0)) {
                interfaceC3048aMo12172C.mo12271u(819869179);
                m243386j(egdsStylizedTextM243395f.getText(), permissionHandler, lodgingPriceAlertsState.m243399j(), onToggled, interfaceC3048aMo12172C, (i16 >> 3) & 7280);
                interfaceC3048a2 = interfaceC3048aMo12172C;
                interfaceC3048a2.mo12262r();
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                interfaceC3048a2.mo12271u(820143932);
                m243382f(C78233p.m245735z(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "PriceAlertsBellAndDescriptionContent", null, false, false, false, null, onAppeared, 58, null), egdsStylizedTextM243395f, permissionHandler, lodgingPriceAlertsState.getSubscriptionStatusType(), onToggled, interfaceC3048a2, i16 & 58240);
                interfaceC3048a2.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vb2.f0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77569k0.m243385i(lodgingPriceInsightTrackingView, lodgingPriceAlertsState, permissionHandler, onAppeared, onToggled, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m243385i(LodgingPriceInsightTrackingView lodgingPriceInsightTrackingView, LodgingPriceAlertsState lodgingPriceAlertsState, InterfaceC87968d interfaceC87968d, Function0 function0, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m243384h(lodgingPriceInsightTrackingView, lodgingPriceAlertsState, interfaceC87968d, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m243386j(final String str, final InterfaceC87968d interfaceC87968d, final boolean z14, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        String str2;
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1244571635);
        if ((i14 & 6) == 0) {
            str2 = str;
            i15 = (interfaceC3048aMo12172C.mo12268t(str2) ? 4 : 2) | i14;
        } else {
            str2 = str;
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC87968d) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1244571635, i15, -1, "com.eg.shareduicomponents.lodging.common.priceAlerts.LodgingPriceAlertsSwitchToggle (LodgingPriceAlertsInsightsView.kt:66)");
            }
            Object[] objArr = new Object[0];
            interfaceC3048aMo12172C.mo12271u(287264292);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new Function0() { // from class: vb2.h0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C77569k0.m243387k();
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) C81225c.m256795d(objArr, null, null, (Function0) objMo12199O, interfaceC3048aMo12172C, 3072, 6);
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            C77603y.m243447i(interfaceC87968d, interfaceC53449i1, function0, interfaceC3048aMo12172C, (i15 >> 3) & 910);
            interfaceC3048aMo12172C.mo12271u(287272757);
            boolean zMo12203Q = ((i15 & 7168) == 2048) | interfaceC3048aMo12172C.mo12203Q(context) | interfaceC3048aMo12172C.mo12268t(interfaceC53449i1);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: vb2.i0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C77569k0.m243388l(context, interfaceC53449i1, function0, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18461t0.m46410a(str2, (Function1) objMo12199O2, C2043r1.m7573h(C1998d1.m7350m(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 1, null), 0.0f, 1, null), z14, null, false, null, interfaceC3048aMo12172C, (i15 & 14) | ((i15 << 3) & 7168), 112);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vb2.j0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77569k0.m243389m(str, interfaceC87968d, z14, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final InterfaceC53449i1 m243387k() {
        return C53513x2.m167685f(Boolean.FALSE, null, 2, null);
    }

    /* renamed from: l */
    public static final Unit m243388l(Context context, InterfaceC53449i1 interfaceC53449i1, Function0 function0, boolean z14) {
        if (!z14 || C3747q.m16418c(context).m16421a() || Build.VERSION.SDK_INT < 33) {
            function0.invoke();
        } else {
            interfaceC53449i1.setValue(Boolean.TRUE);
        }
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m243389m(String str, InterfaceC87968d interfaceC87968d, boolean z14, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m243386j(str, interfaceC87968d, z14, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
