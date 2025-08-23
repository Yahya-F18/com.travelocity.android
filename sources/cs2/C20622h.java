package cs2;

import androidx.compose.foundation.layout.C1997d0;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.InterfaceC2022k0;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import jo.FooterTitleSpannableText;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.sn3;
import md3.AbstractC52073a;
import org.jetbrains.annotations.NotNull;
import p307i2.C33529t;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p724x1.C81400d;
import s72.C68037m;

/* compiled from: MultiListingAdFooterTitle.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a!\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Ljo/j9;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "", "d", "(Ljo/j9;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lcs2/a;", "footerTitleData", PhoneLaunchActivity.TAG, "(Lcs2/a;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "sponsored-content_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cs2.h */
/* loaded from: classes2.dex */
public final class C20622h {

    /* compiled from: MultiListingAdFooterTitle.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cs2.h$a */
    public static final class a implements Function3<InterfaceC2022k0, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ FooterTitleSpannableText f71160d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f71161e;

        public a(FooterTitleSpannableText footerTitleSpannableText, Modifier modifier) {
            this.f71160d = footerTitleSpannableText;
            this.f71161e = modifier;
        }

        /* renamed from: a */
        public final void m60481a(InterfaceC2022k0 FlowRow, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-475950429, i14, -1, "com.eg.shareduicomponents.sponsoredcontent.multiListing.footer.MultiListingAdFooterTitleRow.<anonymous> (MultiListingAdFooterTitle.kt:31)");
            }
            C20622h.m60478f(C20618d.m60471d(this.f71160d), C1998d1.m7352o(this.f71161e, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048a, C18518c.f60318b), 0.0f, 0.0f, 13, null), interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2022k0 interfaceC2022k0, InterfaceC3048a interfaceC3048a, Integer num) {
            m60481a(interfaceC2022k0, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: d */
    public static final void m60476d(@NotNull final FooterTitleSpannableText data, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1844457763);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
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
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1844457763, i16, -1, "com.eg.shareduicomponents.sponsoredcontent.multiListing.footer.MultiListingAdFooterTitleRow (MultiListingAdFooterTitle.kt:24)");
            }
            if (!data.m112031a().isEmpty()) {
                C2008g c2008g = C2008g.f10113a;
                C1997d0.m7318a(C3519q2.m15206a(modifier, "MultiListingAdFooterTitleRow"), c2008g.m7426g(), c2008g.m7421b(), 0, 0, null, C76975c.m241308e(-475950429, true, new a(data, modifier), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1573296, 56);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: cs2.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C20622h.m60477e(data, modifier, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m60477e(FooterTitleSpannableText footerTitleSpannableText, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m60476d(footerTitleSpannableText, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final void m60478f(@NotNull final MultiListingAdFooterData footerTitleData, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        sn3 theme;
        Intrinsics.checkNotNullParameter(footerTitleData, "footerTitleData");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1352446543);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(footerTitleData) ? 4 : 2) | i14;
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
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1352446543, i16, -1, "com.eg.shareduicomponents.sponsoredcontent.multiListing.footer.MultiListingAdFooterTitleRowItem (MultiListingAdFooterTitle.kt:43)");
            }
            MultiListingAdFooterDataItem multiListingAdFooterDataItem = (MultiListingAdFooterDataItem) CollectionsKt.firstOrNull(footerTitleData.m60463a());
            if (multiListingAdFooterDataItem == null || (theme = multiListingAdFooterDataItem.getTheme()) == null) {
                theme = sn3.f200935l;
            }
            AbstractC52073a.d dVar = new AbstractC52073a.d(null, C68037m.m213518a(theme), 0, null, 13, null);
            C81400d c81400dM60472e = C20618d.m60472e(footerTitleData);
            int iM99604b = C33529t.INSTANCE.m99604b();
            Modifier modifierM15206a = C3519q2.m15206a(modifier, "MultiListingAdFooterTitleRowItem");
            interfaceC3048aMo12172C.mo12271u(-2129671977);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(footerTitleData);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: cs2.f
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C20622h.m60479g(footerTitleData, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46469b(c81400dM60472e, dVar, C77028m.m241495c(modifierM15206a, (Function1) objMo12199O), iM99604b, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.d.f208128f << 3) | 3072, 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: cs2.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C20622h.m60480h(footerTitleData, modifier, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m60479g(MultiListingAdFooterData multiListingAdFooterData, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, C20618d.m60469b(multiListingAdFooterData));
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m60480h(MultiListingAdFooterData multiListingAdFooterData, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m60478f(multiListingAdFooterData, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
