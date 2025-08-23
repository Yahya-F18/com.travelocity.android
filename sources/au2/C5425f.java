package au2;

import androidx.compose.foundation.layout.InterfaceC2022k0;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import ge.EgdsGraphicText;
import ge.EgdsPlainText;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qq1.C62928j;
import qq1.C62942w;
import t50.EnrichedSecondaryGroup;
import t50.TripsTruncatedText;

/* compiled from: TripsUIEnrichedText.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a+\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\bH\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a)\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\f2\b\b\u0002\u0010\t\u001a\u00020\bH\u0001¢\u0006\u0004\b\r\u0010\u000e\"\u001e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f*\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m122960d2 = {"", TextNodeElement.JSON_PROPERTY_TEXT, "Landroidx/compose/ui/Modifier;", "modifier", "", PhoneLaunchActivity.TAG, "(Ljava/lang/Object;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lt50/e;", "", "maxLines", "h", "(Landroidx/compose/ui/Modifier;Lt50/e;ILandroidx/compose/runtime/a;II)V", "Lt50/r0;", "k", "(Landroidx/compose/ui/Modifier;Lt50/r0;ILandroidx/compose/runtime/a;II)V", "", "Lma/m0;", "o", "(Lt50/e;)Ljava/util/List;", "secondaryTextList", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: au2.f */
/* loaded from: classes2.dex */
public final class C5425f {

    /* compiled from: TripsUIEnrichedText.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: au2.f$a */
    public static final class a implements Function3<InterfaceC2022k0, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EnrichedSecondaryGroup f29242d;

        public a(EnrichedSecondaryGroup enrichedSecondaryGroup) {
            this.f29242d = enrichedSecondaryGroup;
        }

        /* renamed from: a */
        public final void m25150a(InterfaceC2022k0 FlowRow, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2114635839, i14, -1, "com.eg.shareduicomponents.trips.common.text.TripsUIEnrichedTextGroup.<anonymous> (TripsUIEnrichedText.kt:59)");
            }
            Iterator it = C5425f.m25149o(this.f29242d).iterator();
            while (it.hasNext()) {
                C5425f.m25140f((InterfaceC46486m0) it.next(), null, interfaceC3048a, 0, 2);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2022k0 interfaceC2022k0, InterfaceC3048a interfaceC3048a, Integer num) {
            m25150a(interfaceC2022k0, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: f */
    public static final void m25140f(@NotNull final Object text, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(text, "text");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2012550343);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(text) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier2 = modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2012550343, i16, -1, "com.eg.shareduicomponents.trips.common.text.TripsUIEnrichedText (TripsUIEnrichedText.kt:30)");
            }
            if (text instanceof EgdsPlainText) {
                interfaceC3048aMo12172C.mo12271u(-1230169858);
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C62942w.m195928b((EgdsPlainText) text, modifier2, 0, 0, null, interfaceC3048a2, i16 & 112, 28);
                modifier2 = modifier2;
                interfaceC3048a2.mo12262r();
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                if (text instanceof TripsTruncatedText) {
                    interfaceC3048a2.mo12271u(-1425153621);
                    m25145k(modifier2, (TripsTruncatedText) text, 0, interfaceC3048a2, (i16 >> 3) & 14, 4);
                    interfaceC3048a2 = interfaceC3048a2;
                    interfaceC3048a2.mo12262r();
                } else if (text instanceof EgdsGraphicText) {
                    interfaceC3048a2.mo12271u(-1425150895);
                    C62928j.m195884k(modifier2, 0.0f, (EgdsGraphicText) text, null, null, interfaceC3048a2, (i16 >> 3) & 14, 26);
                    interfaceC3048a2.mo12262r();
                } else if (text instanceof EnrichedSecondaryGroup) {
                    interfaceC3048a2.mo12271u(-1425147761);
                    m25142h(modifier2, (EnrichedSecondaryGroup) text, 0, interfaceC3048a2, (i16 >> 3) & 14, 4);
                    interfaceC3048a2 = interfaceC3048a2;
                    interfaceC3048a2.mo12262r();
                } else {
                    interfaceC3048a2.mo12271u(-1229845939);
                    interfaceC3048a2.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier = modifier2;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: au2.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C5425f.m25141g(text, modifier, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m25141g(Object obj, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m25140f(obj, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m25142h(androidx.compose.p019ui.Modifier r15, @org.jetbrains.annotations.NotNull final t50.EnrichedSecondaryGroup r16, int r17, androidx.compose.runtime.InterfaceC3048a r18, final int r19, final int r20) {
        /*
            Method dump skipped, instructions count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: au2.C5425f.m25142h(androidx.compose.ui.Modifier, t50.e, int, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final Unit m25143i(EnrichedSecondaryGroup enrichedSecondaryGroup, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241598D0(semantics, false);
        C77035t.m241632d0(semantics, enrichedSecondaryGroup.getGroupAccessibility());
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m25144j(Modifier modifier, EnrichedSecondaryGroup enrichedSecondaryGroup, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m25142h(modifier, enrichedSecondaryGroup, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:78:? A[RETURN, SYNTHETIC] */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m25145k(@org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r20, @org.jetbrains.annotations.NotNull final t50.TripsTruncatedText r21, int r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 425
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: au2.C5425f.m25145k(androidx.compose.ui.Modifier, t50.r0, int, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: l */
    public static final Unit m25146l(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241675z(clearAndSetSemantics);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m25147m(Modifier modifier, TripsTruncatedText tripsTruncatedText, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m25145k(modifier, tripsTruncatedText, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final List<InterfaceC46486m0> m25149o(EnrichedSecondaryGroup enrichedSecondaryGroup) {
        List<EnrichedSecondaryGroup.Secondary> listM223715b = enrichedSecondaryGroup.m223715b();
        ArrayList arrayList = new ArrayList();
        for (EnrichedSecondaryGroup.Secondary secondary : listM223715b) {
            InterfaceC46486m0 tripsTruncatedText = secondary.getEnrichedSecondaryGroupText().getTripsTruncatedText() != null ? secondary.getEnrichedSecondaryGroupText().getTripsTruncatedText() : secondary.getEnrichedSecondaryGroupText().getEgdsPlainText() != null ? secondary.getEnrichedSecondaryGroupText().getEgdsPlainText() : secondary.getEnrichedSecondaryGroupText().getEgdsGraphicText() != null ? secondary.getEnrichedSecondaryGroupText().getEgdsGraphicText() : null;
            if (tripsTruncatedText != null) {
                arrayList.add(tripsTruncatedText);
            }
        }
        return arrayList;
    }
}
