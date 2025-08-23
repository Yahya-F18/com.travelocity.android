package kotlin;

import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsHeading;
import java.util.Iterator;
import java.util.List;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l72.InterfaceC43220i;
import lt.HelpCenterTripCategoryFragment;
import md0.um0;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p358jt.HelpCenterTripViewQuery;
import qq1.C62931l;

/* compiled from: HelpCenterTripCardView.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001aO\u0010\r\u001a\u00020\f2\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\n0\tH\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"", "Ljt/l$r;", "data", "", "isPast", "Landroidx/compose/ui/Modifier;", "modifier", "Ll72/i;", "actionHandler", "Lkotlin/Function0;", "Ln0/i1;", "isVAEnabled", "", "d", "(Ljava/util/List;Ljava/lang/Boolean;Landroidx/compose/ui/Modifier;Ll72/i;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "help-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: o72.u0 */
/* loaded from: classes19.dex */
public final class C57103u0 {
    /* renamed from: d */
    public static final void m177992d(final List<HelpCenterTripViewQuery.TripInfo> list, Boolean bool, @NotNull final Modifier modifier, @NotNull final InterfaceC43220i actionHandler, @NotNull final Function0<? extends InterfaceC53449i1<Boolean>> isVAEnabled, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        Intrinsics.checkNotNullParameter(isVAEnabled, "isVAEnabled");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1197802301);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(bool) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= (i14 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(actionHandler) : interfaceC3048aMo12172C.mo12203Q(actionHandler) ? 2048 : 1024;
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(isVAEnabled) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        int i18 = i16;
        if ((i18 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                bool = Boolean.FALSE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1197802301, i18, -1, "com.eg.shareduicomponents.helpcenter.tripview.HelpCenterTripCardView (HelpCenterTripCardView.kt:21)");
            }
            if (list == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    final Boolean bool2 = bool;
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: o72.r0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C57103u0.m177993e(list, bool2, modifier, actionHandler, isVAEnabled, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            if (Intrinsics.m123810e(bool, Boolean.TRUE)) {
                interfaceC3048aMo12172C.mo12271u(-210486453);
                Iterator<T> it = list.iterator();
                String str = null;
                while (it.hasNext()) {
                    HelpCenterTripCategoryFragment helpCenterTripCategoryFragment = ((HelpCenterTripViewQuery.TripInfo) it.next()).getHelpCenterTripCategoryFragment();
                    String yearOfTrip = helpCenterTripCategoryFragment.getYearOfTrip();
                    interfaceC3048aMo12172C.mo12271u(685952282);
                    if (yearOfTrip == null) {
                        C57115y0.m178022b(helpCenterTripCategoryFragment, modifier, actionHandler, isVAEnabled, interfaceC3048aMo12172C, (i18 >> 3) & 8176);
                        interfaceC3048aMo12172C.mo12262r();
                        interfaceC3048aMo12172C.mo12262r();
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
                        if (interfaceC53450i2Mo12181F2 != null) {
                            final Boolean bool3 = bool;
                            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: o72.s0
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return C57103u0.m177994f(list, bool3, modifier, actionHandler, isVAEnabled, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048aMo12172C.mo12271u(685957797);
                    if (!Intrinsics.m123810e(str, yearOfTrip)) {
                        InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                        C62931l.m195906b(null, new EgdsHeading(yearOfTrip, um0.f202305l), null, null, 0, interfaceC3048a2, 0, 29);
                        interfaceC3048aMo12172C = interfaceC3048a2;
                        C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C57115y0.m178022b(helpCenterTripCategoryFragment, modifier, actionHandler, isVAEnabled, interfaceC3048aMo12172C, (i18 >> 3) & 8176);
                    str = yearOfTrip;
                }
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-209772120);
                Iterator<T> it4 = list.iterator();
                while (it4.hasNext()) {
                    C57115y0.m178022b(((HelpCenterTripViewQuery.TripInfo) it4.next()).getHelpCenterTripCategoryFragment(), modifier, actionHandler, isVAEnabled, interfaceC3048aMo12172C, (i18 >> 3) & 8176);
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Boolean bool4 = bool;
        InterfaceC53450i2 interfaceC53450i2Mo12181F3 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F3 != null) {
            interfaceC53450i2Mo12181F3.mo12535a(new Function2() { // from class: o72.t0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C57103u0.m177995g(list, bool4, modifier, actionHandler, isVAEnabled, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m177993e(List list, Boolean bool, Modifier modifier, InterfaceC43220i interfaceC43220i, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m177992d(list, bool, modifier, interfaceC43220i, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m177994f(List list, Boolean bool, Modifier modifier, InterfaceC43220i interfaceC43220i, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m177992d(list, bool, modifier, interfaceC43220i, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m177995g(List list, Boolean bool, Modifier modifier, InterfaceC43220i interfaceC43220i, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m177992d(list, bool, modifier, interfaceC43220i, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
