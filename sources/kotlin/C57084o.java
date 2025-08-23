package kotlin;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.p063eg.shareduicomponents.common.C9064R;
import ge.EgdsHeading;
import java.util.List;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md0.um0;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qq1.C62931l;

/* compiled from: HelpCenterTripBookingActivityContent.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a9\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "product", "title", "timePeriod", "itinerary", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "help-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: o72.o */
/* loaded from: classes19.dex */
public final class C57084o {
    /* JADX WARN: Type inference failed for: r11v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* renamed from: c */
    public static final void m177963c(@NotNull final Modifier modifier, final String str, @NotNull final String title, @NotNull final String timePeriod, @NotNull final String itinerary, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        int i16;
        int i17;
        int i18;
        InterfaceC3048a interfaceC3048a3;
        String str2;
        int i19;
        Object objM122991a;
        ?? r112;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(timePeriod, "timePeriod");
        Intrinsics.checkNotNullParameter(itinerary, "itinerary");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1307660606);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(title) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(timePeriod) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(itinerary) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1307660606, i15, -1, "com.eg.shareduicomponents.helpcenter.tripview.HelpCenterTripBookingDetailsContent (HelpCenterTripBookingActivityContent.kt:23)");
            }
            if (Intrinsics.m123810e(str, "Car") || Intrinsics.m123810e(str, "Activity")) {
                interfaceC3048aMo12172C.mo12271u(-1818523102);
                int i24 = i15;
                List listSplit$default = StringsKt.split$default(title, new String[]{"::"}, false, 0, 6, null);
                interfaceC3048aMo12172C.mo12271u(-474302649);
                List list = listSplit$default;
                if (C41063f.m123528o(list).m123936u(0)) {
                    i16 = 0;
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                    i17 = i24;
                    i18 = 1;
                    C62931l.m195906b(null, new EgdsHeading((String) listSplit$default.get(0), um0.f202305l), null, null, 0, interfaceC3048a2, 0, 29);
                } else {
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                    i16 = 0;
                    i17 = i24;
                    i18 = 1;
                }
                interfaceC3048a2.mo12262r();
                if (C41063f.m123528o(list).m123936u(i18)) {
                    InterfaceC3048a interfaceC3048a4 = interfaceC3048a2;
                    C18465v0.m46468a((String) listSplit$default.get(i18), new AbstractC52073a.c(EnumC52076d.f208148e, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048a4, AbstractC52073a.c.f208127f << 3, 60);
                    interfaceC3048a3 = interfaceC3048a4;
                } else {
                    interfaceC3048a3 = interfaceC3048a2;
                }
                interfaceC3048a3.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-1818000008);
                C62931l.m195906b(null, new EgdsHeading(title, um0.f202305l), null, null, 0, interfaceC3048aMo12172C, 0, 29);
                interfaceC3048aMo12172C.mo12262r();
                i16 = 0;
                interfaceC3048a3 = interfaceC3048aMo12172C;
                i17 = i15;
                i18 = 1;
            }
            interfaceC3048a3.mo12271u(-474282974);
            int i25 = (i17 & 7168) == 2048 ? i18 : i16;
            Object objMo12199O = interfaceC3048a3.mo12199O();
            if (i25 != 0 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                int i26 = i16;
                str2 = timePeriod;
                i19 = i18;
                List listSplit$default2 = StringsKt.split$default(str2, new String[]{" - "}, false, 0, 6, null);
                objM122991a = listSplit$default2.size() == 2 ? TuplesKt.m122991a(listSplit$default2.get(i26 == true ? 1 : 0), listSplit$default2.get(i19)) : TuplesKt.m122991a("", "");
                interfaceC3048a3.mo12187I(objM122991a);
                r112 = i26;
            } else {
                objM122991a = objMo12199O;
                r112 = i16;
                str2 = timePeriod;
                i19 = i18;
            }
            Pair pair = (Pair) objM122991a;
            interfaceC3048a3.mo12262r();
            String str3 = (String) pair.m122967a();
            String str4 = (String) pair.m122968b();
            interfaceC3048a3.mo12271u(-474277235);
            final String strM223058c = (StringsKt.m130339n0(str3) || StringsKt.m130339n0(str4)) ? str2 : C71330i.m223058c(C9064R.string.search_date_ACCESSIBILITY_TEMPL, new Object[]{str3, str4}, interfaceC3048a3, r112);
            interfaceC3048a3.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(modifier, str2);
            interfaceC3048a3.mo12271u(-474265972);
            boolean zMo12268t = interfaceC3048a3.mo12268t(strM223058c);
            Object objMo12199O2 = interfaceC3048a3.mo12199O();
            if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: o72.m
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C57084o.m177964d(strM223058c, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a3.mo12187I(objMo12199O2);
            }
            interfaceC3048a3.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM15206a, r112, (Function1) objMo12199O2, i19, null);
            EnumC52076d enumC52076d = EnumC52076d.f208148e;
            AbstractC52073a.c cVar = new AbstractC52073a.c(enumC52076d, null, 0, null, 14, null);
            int i27 = AbstractC52073a.c.f208127f;
            int i28 = ((i17 >> 9) & 14) | (i27 << 3);
            int i29 = i17;
            interfaceC3048aMo12172C = interfaceC3048a3;
            C18465v0.m46468a(str2, cVar, modifierM241498f, 0, 0, null, interfaceC3048aMo12172C, i28, 56);
            C18465v0.m46468a(itinerary, new AbstractC52073a.c(enumC52076d, null, 0, null, 14, null), C3519q2.m15206a(modifier, itinerary), 0, 0, null, interfaceC3048aMo12172C, ((i29 >> 12) & 14) | (i27 << 3), 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: o72.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C57084o.m177965e(modifier, str, title, timePeriod, itinerary, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m177964d(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m177965e(Modifier modifier, String str, String str2, String str3, String str4, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m177963c(modifier, str, str2, str3, str4, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
