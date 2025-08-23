package tk2;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p699wb.PrebundlePlacardNotificationQuery;
import re.MishopUIBannerFragment;
import re.MishopUIPlacardFragment;
import uk2.C75881a;
import uz2.AbstractC76863d;

/* compiled from: PriceChangeBanner.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a'\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Luz2/d;", "Lwb/a1$b;", "result", "", "b", "(Landroidx/compose/ui/Modifier;Luz2/d;Landroidx/compose/runtime/a;II)V", "packages_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tk2.c */
/* loaded from: classes2.dex */
public final class C72899c {
    /* renamed from: b */
    public static final void m229569b(final Modifier modifier, @NotNull final AbstractC76863d<PrebundlePlacardNotificationQuery.Data> result, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        MishopUIPlacardFragment mishopUIPlacardFragment;
        MishopUIPlacardFragment.OnMishopUIBanner onMishopUIBanner;
        MishopUIBannerFragment mishopUIBannerFragment;
        Intrinsics.checkNotNullParameter(result, "result");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-834631299);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(result) : interfaceC3048aMo12172C.mo12203Q(result) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-834631299, i16, -1, "com.eg.shareduicomponents.packages.udp.priceChange.banner.PriceChangeBanner (PriceChangeBanner.kt:23)");
            }
            if (result instanceof AbstractC76863d.Success) {
                PrebundlePlacardNotificationQuery.Placard placard = ((PrebundlePlacardNotificationQuery.Data) ((AbstractC76863d.Success) result).mo240752a()).getPackageDetails().getPlacard();
                MishopUIBannerFragment.Banner banner = (placard == null || (mishopUIPlacardFragment = placard.getMishopUIPlacardFragment()) == null || (onMishopUIBanner = mishopUIPlacardFragment.getOnMishopUIBanner()) == null || (mishopUIBannerFragment = onMishopUIBanner.getMishopUIBannerFragment()) == null) ? null : mishopUIBannerFragment.getBanner();
                if (banner != null) {
                    C72901e.m229572b(modifier, C75881a.m237872a(banner), interfaceC3048aMo12172C, i16 & 14, 0);
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tk2.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C72899c.m229570c(modifier, result, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m229570c(Modifier modifier, AbstractC76863d abstractC76863d, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m229569b(modifier, abstractC76863d, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
