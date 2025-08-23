package ew2;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18515R;
import ke.ClientSideImpressionEventAnalytics;
import ke.UisPrimeClientSideAnalytics;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.SourceDebugExtension;
import qr1.C62963h;
import t50.TripsUIButton;
import t50.TripsUISecondaryButton;
import tz2.InterfaceC74571c;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import ub0.TripsUICompareItemsButton;
import ub0.TripsUICompareItemsSheet;
import wt2.InterfaceC80867b;
import wt2.InterfaceC80868c;
import xb3.AbstractC82436f;
import xv2.C84037a;

/* compiled from: TripsUICompareItemsButton.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u001aI\u0010\r\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a/\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0019\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u000fH\u0003¢\u0006\u0004\b\u0017\u0010\u0018\"\u0018\u0010\u001c\u001a\u00020\u0019*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b\"\u0018\u0010 \u001a\u00020\u001d*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f\"\u001a\u0010#\u001a\u0004\u0018\u00010\u000f*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"\"\u0018\u0010&\u001a\u00020\u0011*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006'"}, m122960d2 = {"Lub0/v;", "button", "Landroidx/compose/ui/Modifier;", "modifier", "Lwt2/b;", "navigator", "Ltz2/v;", "tracking", "Ltz2/u;", "telemetryProvider", "Ltz2/c;", "clientInfoProvider", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lub0/v;Landroidx/compose/ui/Modifier;Lwt2/b;Ltz2/v;Ltz2/u;Ltz2/c;Landroidx/compose/runtime/a;II)V", "", "baseUrl", "Lub0/c0;", "sheet", "k", "(Lwt2/b;Ljava/lang/String;Lub0/c0;Ltz2/u;)V", "token", "Lxb3/f;", PhoneLaunchActivity.TAG, "(Ljava/lang/String;Landroidx/compose/runtime/a;I)Lxb3/f;", "Lke/n;", "j", "(Lub0/v;)Lke/n;", "impression", "Lt50/e4;", "g", "(Lub0/v;)Lt50/e4;", "compareButton", "i", "(Lub0/v;)Ljava/lang/String;", "iconToken", "h", "(Lub0/v;)Lub0/c0;", "compareItemsSheet", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ew2.e */
/* loaded from: classes2.dex */
public final class C25871e {
    /* JADX WARN: Removed duplicated region for block: B:100:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:138:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0108  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m76677c(@org.jetbrains.annotations.NotNull final ub0.TripsUICompareItemsButton r17, androidx.compose.p019ui.Modifier r18, wt2.InterfaceC80867b r19, tz2.InterfaceC74590v r20, tz2.InterfaceC74589u r21, tz2.InterfaceC74571c r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 541
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ew2.C25871e.m76677c(ub0.v, androidx.compose.ui.Modifier, wt2.b, tz2.v, tz2.u, tz2.c, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final Unit m76678d(InterfaceC74590v interfaceC74590v, InterfaceC80867b interfaceC80867b, String str, TripsUICompareItemsButton tripsUICompareItemsButton, InterfaceC74589u interfaceC74589u, UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics) {
        C84037a.m264407d(interfaceC74590v, uisPrimeClientSideAnalytics, null, null, 6, null);
        m76685k(interfaceC80867b, str, m76682h(tripsUICompareItemsButton), interfaceC74589u);
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m76679e(TripsUICompareItemsButton tripsUICompareItemsButton, Modifier modifier, InterfaceC80867b interfaceC80867b, InterfaceC74590v interfaceC74590v, InterfaceC74589u interfaceC74589u, InterfaceC74571c interfaceC74571c, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m76677c(tripsUICompareItemsButton, modifier, interfaceC80867b, interfaceC74590v, interfaceC74589u, interfaceC74571c, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final AbstractC82436f m76680f(String str, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048a2;
        Integer numValueOf;
        interfaceC3048a.mo12271u(-1110767468);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1110767468, i14, -1, "com.eg.shareduicomponents.trips.tripItems.compareitems.createEGDSIconType (TripsUICompareItemsButton.kt:69)");
        }
        if (str == null) {
            interfaceC3048a2 = interfaceC3048a;
            numValueOf = null;
        } else {
            interfaceC3048a2 = interfaceC3048a;
            numValueOf = Integer.valueOf(C62963h.m195970k(str, null, C18515R.drawable.icon__compare, interfaceC3048a2, i14 & 14, 1));
        }
        AbstractC82436f leading = numValueOf != null ? new AbstractC82436f.Leading(numValueOf.intValue(), null, 2, null) : AbstractC82436f.d.f340245d;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a2.mo12262r();
        return leading;
    }

    /* renamed from: g */
    public static final TripsUISecondaryButton m76681g(TripsUICompareItemsButton tripsUICompareItemsButton) {
        return tripsUICompareItemsButton.getButton().getTripsUISecondaryButton();
    }

    /* renamed from: h */
    public static final TripsUICompareItemsSheet m76682h(TripsUICompareItemsButton tripsUICompareItemsButton) {
        return tripsUICompareItemsButton.getSheet().getTripsUICompareItemsSheet();
    }

    /* renamed from: i */
    public static final String m76683i(TripsUICompareItemsButton tripsUICompareItemsButton) {
        Icon icon;
        TripsUIButton.Icon icon2 = m76681g(tripsUICompareItemsButton).getTripsUIButton().getIcon();
        if (icon2 == null || (icon = icon2.getIcon()) == null) {
            return null;
        }
        return icon.getToken();
    }

    /* renamed from: j */
    public static final ClientSideImpressionEventAnalytics m76684j(TripsUICompareItemsButton tripsUICompareItemsButton) {
        return tripsUICompareItemsButton.getImpressionAnalytics().getClientSideImpressionEventAnalytics();
    }

    /* renamed from: k */
    public static final void m76685k(InterfaceC80867b interfaceC80867b, String str, TripsUICompareItemsSheet tripsUICompareItemsSheet, InterfaceC74589u interfaceC74589u) {
        String strM76672a = C25868b.m76672a(tripsUICompareItemsSheet, str, interfaceC74589u);
        if (strM76672a != null) {
            interfaceC80867b.navigate(new InterfaceC80868c.e(strM76672a, false, false, false, false, 30, null));
        }
    }
}
