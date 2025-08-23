package du2;

import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.launch.referral.landing.IdentifiersLandingPage;
import com.expediagroup.egds.components.core.composables.C18399a0;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p701wd.TripItemContextualCardsQuery;
import p773yd.TripItemContextualCardsResponse;
import qc3.AbstractC62206h;
import qc3.EGDSImageRoundCorner;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import qc3.EnumC62202d;
import qc3.EnumC62203e;
import uz2.AbstractC76863d;
import wt2.InterfaceC80868c;

/* compiled from: TripItemContextualCards.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\u001aA\u0010\n\u001a\u00020\b2\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a?\u0010\u0010\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0019\u0010\u0013\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a#\u0010\u0017\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0015\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lwd/a$b;", "state", "", "imageUrl", "Lkotlin/Function1;", "Lwt2/c;", "", "navAction", "h", "(Ln0/d3;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lyd/e;", "tripItemContextualCardsResponseFragment", "", IdentifiersLandingPage.TEST_TAG_LOADING, "k", "(Lyd/e;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "resolvedImageUrl", PhoneLaunchActivity.TAG, "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "primerImageUrl", "componentBgImageUrl", "n", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: du2.n */
/* loaded from: classes2.dex */
public final class C23264n {
    /* renamed from: f */
    public static final void m68172f(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1639649949);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1639649949, i15, -1, "com.eg.shareduicomponents.trips.contextualcard.BackgroundImage (TripItemContextualCards.kt:99)");
            }
            boolean z14 = true;
            AbstractC62206h.Remote remote = new AbstractC62206h.Remote(str == null ? "" : str, true, null, false, 12, null);
            EnumC62199a enumC62199a = EnumC62199a.f247576m;
            Modifier modifierM7571f = C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null);
            if (str != null && str.length() != 0) {
                z14 = false;
            }
            String str2 = z14 ? null : "Trips Contextual Card Hero Image";
            if (str2 == null) {
                str2 = "Trips Contextual Card Hero PlaceHolder Image";
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18399a0.m45666b(remote, C3519q2.m15206a(modifierM7571f, str2), "", null, enumC62199a, new EGDSImageRoundCorner(EnumC62203e.f247604e, C41062e.m123518e(EnumC62202d.f247593d)), EnumC62201c.f247587e, 0, false, null, null, null, null, interfaceC3048a2, 1794432, 0, 8072);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: du2.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C23264n.m68173g(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m68173g(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m68172f(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final void m68174h(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<TripItemContextualCardsQuery.Data>> state, @NotNull String imageUrl, Function1<? super InterfaceC80868c, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        String str;
        final Function1<? super InterfaceC80868c, Unit> function12;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1352637528);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(imageUrl) ? 32 : 16;
        }
        int i17 = i15 & 4;
        if (i17 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str = imageUrl;
            function12 = function1;
        } else {
            if (i17 != 0) {
                interfaceC3048aMo12172C.mo12271u(1417671664);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: du2.i
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C23264n.m68175i((InterfaceC80868c) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function1 = (Function1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            }
            Function1<? super InterfaceC80868c, Unit> function13 = function1;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1352637528, i16, -1, "com.eg.shareduicomponents.trips.contextualcard.TripItemContextualCards (TripItemContextualCards.kt:42)");
            }
            AbstractC76863d<TripItemContextualCardsQuery.Data> value = state.getValue();
            if (value instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(998233690);
                str = imageUrl;
                m68177k(((TripItemContextualCardsQuery.Data) ((AbstractC76863d.Success) value).mo240752a()).getTripItemContextualCards().getTripItemContextualCardsResponse(), str, false, function13, interfaceC3048aMo12172C, (i16 & 112) | ((i16 << 3) & 7168), 4);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                str = imageUrl;
                if (value instanceof AbstractC76863d.Loading) {
                    interfaceC3048aMo12172C.mo12271u(998544713);
                    m68177k(null, str, true, function13, interfaceC3048aMo12172C, (i16 & 112) | 390 | ((i16 << 3) & 7168), 0);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(998791814);
                    m68172f(m68180n(str, null), interfaceC3048aMo12172C, 0);
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            function12 = function13;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final String str2 = str;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: du2.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C23264n.m68176j(state, str2, function12, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m68175i(InterfaceC80868c it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m68176j(InterfaceC53426d3 interfaceC53426d3, String str, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m68174h(interfaceC53426d3, str, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01ae  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m68177k(final p773yd.TripItemContextualCardsResponse r17, @org.jetbrains.annotations.NotNull final java.lang.String r18, boolean r19, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super wt2.InterfaceC80868c, kotlin.Unit> r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 455
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: du2.C23264n.m68177k(yd.e, java.lang.String, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: l */
    public static final Unit m68178l(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241640h0(semantics, true);
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m68179m(TripItemContextualCardsResponse tripItemContextualCardsResponse, String str, boolean z14, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m68177k(tripItemContextualCardsResponse, str, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final String m68180n(String str, String str2) {
        if (str2 != null) {
            if (!C23265o.m68181a(str2)) {
                str2 = null;
            }
            if (str2 != null) {
                return str2;
            }
        }
        if (C23265o.m68181a(str)) {
            return str;
        }
        return null;
    }
}
