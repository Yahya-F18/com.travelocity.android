package sf3;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3082j;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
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
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p165d1.C21062h;
import p165d1.C21067m;
import p226f1.InterfaceC26244f;
import p226f1.Stroke;
import p396l2.C42759h;

/* compiled from: EGDSTeamTimelineNode.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001ag\u0010\u000f\u001a\u00020\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062,\u0010\u000e\u001a(\u0012\u0004\u0012\u00020\t\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0001\u0012\u0004\u0012\u00020\f0\b¢\u0006\u0002\b\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001b\u0010\u0012\u001a\u00020\f*\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a#\u0010\u0015\u001a\u00020\f*\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ll2/h;", "contentStartOffset", "Lsf3/a;", "circleParameters", "Lsf3/f;", "lineParameters", "Lkotlin/Function2;", "Landroidx/compose/foundation/layout/k;", "Lkotlin/ParameterName;", "name", "", "Lkotlin/ExtensionFunctionType;", "content", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;FLsf3/a;Lsf3/f;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/a;II)V", "Lf1/f;", PhoneLaunchActivity.TAG, "(Lf1/f;Lsf3/a;)V", "circleRadius", "g", "(Lf1/f;Lsf3/f;F)V", "lodging_travelocityRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sf3.e */
/* loaded from: classes6.dex */
public final class C68659e {
    /* renamed from: c */
    public static final void m214638c(Modifier modifier, float f14, CircleParameters circleParameters, LineParameters lineParameters, @NotNull final Function4<? super InterfaceC2021k, ? super Modifier, ? super InterfaceC3048a, ? super Integer, Unit> content, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        float f15;
        final CircleParameters circleParameters2;
        final LineParameters lineParameters2;
        final Modifier modifier3;
        float fM48112A5;
        int i17;
        CircleParameters circleParametersM214635a;
        int i18;
        final float f16;
        Intrinsics.checkNotNullParameter(content, "content");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1993155293);
        int i19 = i15 & 1;
        if (i19 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i14 & 48) == 0) {
            if ((i15 & 2) == 0) {
                f15 = f14;
                int i24 = interfaceC3048aMo12172C.mo12277w(f15) ? 32 : 16;
                i16 |= i24;
            } else {
                f15 = f14;
            }
            i16 |= i24;
        } else {
            f15 = f14;
        }
        if ((i14 & 384) == 0) {
            if ((i15 & 4) == 0) {
                circleParameters2 = circleParameters;
                int i25 = interfaceC3048aMo12172C.mo12268t(circleParameters2) ? 256 : 128;
                i16 |= i25;
            } else {
                circleParameters2 = circleParameters;
            }
            i16 |= i25;
        } else {
            circleParameters2 = circleParameters;
        }
        if ((i14 & 3072) == 0) {
            if ((i15 & 8) == 0) {
                lineParameters2 = lineParameters;
                int i26 = interfaceC3048aMo12172C.mo12268t(lineParameters2) ? 2048 : 1024;
                i16 |= i26;
            } else {
                lineParameters2 = lineParameters;
            }
            i16 |= i26;
        } else {
            lineParameters2 = lineParameters;
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(content) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
            f16 = f15;
        } else {
            interfaceC3048aMo12172C.mo12207S();
            if ((i14 & 1) == 0 || interfaceC3048aMo12172C.mo12259q()) {
                modifier3 = i19 != 0 ? Modifier.INSTANCE : modifier2;
                if ((i15 & 2) != 0) {
                    fM48112A5 = C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b);
                    i16 &= -113;
                } else {
                    fM48112A5 = f15;
                }
                if ((i15 & 4) != 0) {
                    i17 = i16 & (-897);
                    circleParametersM214635a = C68656b.f275112a.m214635a(0.0f, 0L, null, interfaceC3048aMo12172C, 3072, 7);
                } else {
                    i17 = i16;
                    circleParametersM214635a = circleParameters2;
                }
                if ((i15 & 8) != 0) {
                    int i27 = i17;
                    LineParameters lineParametersM214645a = C68661g.f275126a.m214645a(0.0f, 0L, null, 0.0f, 0.0f, interfaceC3048aMo12172C, 196608, 31);
                    interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                    i18 = i27 & (-7169);
                    circleParameters2 = circleParametersM214635a;
                    lineParameters2 = lineParametersM214645a;
                } else {
                    i18 = i17;
                    lineParameters2 = lineParameters;
                    circleParameters2 = circleParametersM214635a;
                }
                i16 = i18;
            } else {
                interfaceC3048aMo12172C.mo12256p();
                if ((i15 & 2) != 0) {
                    i16 &= -113;
                }
                if ((i15 & 4) != 0) {
                    i16 &= -897;
                }
                if ((i15 & 8) != 0) {
                    i16 &= -7169;
                }
                modifier3 = modifier2;
                fM48112A5 = f15;
            }
            interfaceC3048aMo12172C.mo12189J();
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1993155293, i16, -1, "com.expediagroup.egds.patterns.lodging.composables.timelineNode.EGDSTeamTimelineNode (EGDSTeamTimelineNode.kt:32)");
            }
            Modifier modifierM7563G = C2043r1.m7563G(modifier3, null, false, 3, null);
            interfaceC3048aMo12172C.mo12271u(1177944168);
            boolean z14 = ((((i16 & 896) ^ 384) > 256 && interfaceC3048aMo12172C.mo12268t(circleParameters2)) || (i16 & 384) == 256) | ((((i16 & 7168) ^ 3072) > 2048 && interfaceC3048aMo12172C.mo12268t(lineParameters2)) || (i16 & 3072) == 2048);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: sf3.c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C68659e.m214639d(circleParameters2, lineParameters2, (InterfaceC26244f) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM12847b = C3082j.m12847b(modifierM7563G, (Function1) objMo12199O);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM12847b);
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
            float f17 = 2;
            content.invoke(C2024l.f10204a, C1998d1.m7352o(C2043r1.m7567b(Modifier.INSTANCE, 0.0f, C42759h.m134762p(circleParameters2.getRadius() * f17), 1, null), C42759h.m134762p(C42759h.m134762p(circleParameters2.getRadius() * f17) + fM48112A5), 0.0f, 0.0f, 0.0f, 14, null), interfaceC3048aMo12172C, Integer.valueOf(((i16 >> 6) & 896) | 6));
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            f16 = fM48112A5;
        }
        final CircleParameters circleParameters3 = circleParameters2;
        final LineParameters lineParameters3 = lineParameters2;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sf3.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C68659e.m214640e(modifier3, f16, circleParameters3, lineParameters3, content, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m214639d(CircleParameters circleParameters, LineParameters lineParameters, InterfaceC26244f drawBehind) {
        Intrinsics.checkNotNullParameter(drawBehind, "$this$drawBehind");
        m214641f(drawBehind, circleParameters);
        if (lineParameters != null) {
            m214642g(drawBehind, lineParameters, circleParameters.getRadius());
        }
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m214640e(Modifier modifier, float f14, CircleParameters circleParameters, LineParameters lineParameters, Function4 function4, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m214638c(modifier, f14, circleParameters, lineParameters, function4, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final void m214641f(@NotNull InterfaceC26244f interfaceC26244f, @NotNull CircleParameters circleParameters) {
        Intrinsics.checkNotNullParameter(interfaceC26244f, "<this>");
        Intrinsics.checkNotNullParameter(circleParameters, "circleParameters");
        float fMo6765w1 = interfaceC26244f.mo6765w1(circleParameters.getRadius());
        InterfaceC26244f.m77887a1(interfaceC26244f, circleParameters.getBackgroundColor(), fMo6765w1, C21062h.m61909a(fMo6765w1, fMo6765w1), 0.0f, null, null, 0, Constants.SWIPE_MIN_DISTANCE, null);
        StrokeParameters stroke = circleParameters.getStroke();
        if (stroke != null) {
            float fMo6765w12 = interfaceC26244f.mo6765w1(stroke.getWidth());
            InterfaceC26244f.m77887a1(interfaceC26244f, stroke.getColor(), fMo6765w1 - (fMo6765w12 / 2), C21062h.m61909a(fMo6765w1, fMo6765w1), 0.0f, new Stroke(fMo6765w12, 0.0f, 0, 0, null, 30, null), null, 0, 104, null);
        }
    }

    /* renamed from: g */
    public static final void m214642g(@NotNull InterfaceC26244f drawSegment, @NotNull LineParameters lineParameters, float f14) {
        Intrinsics.checkNotNullParameter(drawSegment, "$this$drawSegment");
        Intrinsics.checkNotNullParameter(lineParameters, "lineParameters");
        float fMo6765w1 = drawSegment.mo6765w1(f14);
        InterfaceC26244f.m77883R(drawSegment, lineParameters.getBrush(), C21062h.m61909a(fMo6765w1, 2 * fMo6765w1), C21062h.m61909a(fMo6765w1, C21067m.m61966g(drawSegment.mo77893d())), drawSegment.mo6765w1(lineParameters.getStrokeWidth()), 0, null, 0.0f, null, 0, 496, null);
    }
}
