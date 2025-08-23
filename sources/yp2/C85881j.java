package yp2;

import android.content.Context;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import hq2.LodgingLocationState;
import hq2.SoftPackagesState;
import j10.EGDSDateRangePickerFragment;
import ke.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import md0.kl0;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import q10.EGDSBasicCheckBoxFragment;
import x00.EGDSCheckBoxFragment;
import z10.SoftPackagesFragment;

/* compiled from: SoftPackagesUtils.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0015\u0010\u0006\u001a\u00020\u0005*\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u000f\u0010\t\u001a\u00020\bH\u0001¢\u0006\u0004\b\t\u0010\n\u001a\u000f\u0010\u000b\u001a\u00020\bH\u0001¢\u0006\u0004\b\u000b\u0010\n\"\u001c\u0010\u0010\u001a\u0004\u0018\u00010\r*\u0004\u0018\u00010\f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f\"\u001c\u0010\u0012\u001a\u0004\u0018\u00010\r*\u0004\u0018\u00010\f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000f\"\u001c\u0010\u0014\u001a\u0004\u0018\u00010\r*\u0004\u0018\u00010\f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000f\"\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0015*\u0004\u0018\u00010\f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Lz10/p0$f;", "Lj10/a$n;", "g", "(Lz10/p0$f;)Lj10/a$n;", "Lhq2/v;", "", "h", "(Lhq2/v;)Z", "Ll2/h;", "e", "(Landroidx/compose/runtime/a;I)F", PhoneLaunchActivity.TAG, "Lz10/p0;", "Lq10/a;", "b", "(Lz10/p0;)Lq10/a;", "flightCheckbox", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "carCheckbox", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "hotelCheckbox", "Lhq2/h;", "d", "(Lz10/p0;)Lhq2/h;", "lodgingLocationState", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: yp2.j */
/* loaded from: classes2.dex */
public final class C85881j {
    /* renamed from: a */
    public static final EGDSBasicCheckBoxFragment m269679a(SoftPackagesFragment softPackagesFragment) {
        SoftPackagesFragment.AddCar addCar;
        EGDSCheckBoxFragment eGDSCheckBoxFragment;
        if (softPackagesFragment == null || (addCar = softPackagesFragment.getAddCar()) == null || (eGDSCheckBoxFragment = addCar.getEGDSCheckBoxFragment()) == null) {
            return null;
        }
        return eGDSCheckBoxFragment.getEGDSBasicCheckBoxFragment();
    }

    /* renamed from: b */
    public static final EGDSBasicCheckBoxFragment m269680b(SoftPackagesFragment softPackagesFragment) {
        SoftPackagesFragment.AddFlight addFlight;
        EGDSCheckBoxFragment eGDSCheckBoxFragment;
        if (softPackagesFragment == null || (addFlight = softPackagesFragment.getAddFlight()) == null || (eGDSCheckBoxFragment = addFlight.getEGDSCheckBoxFragment()) == null) {
            return null;
        }
        return eGDSCheckBoxFragment.getEGDSBasicCheckBoxFragment();
    }

    /* renamed from: c */
    public static final EGDSBasicCheckBoxFragment m269681c(SoftPackagesFragment softPackagesFragment) {
        SoftPackagesFragment.AddHotel addHotel;
        EGDSCheckBoxFragment eGDSCheckBoxFragment;
        if (softPackagesFragment == null || (addHotel = softPackagesFragment.getAddHotel()) == null || (eGDSCheckBoxFragment = addHotel.getEGDSCheckBoxFragment()) == null) {
            return null;
        }
        return eGDSCheckBoxFragment.getEGDSBasicCheckBoxFragment();
    }

    /* renamed from: d */
    public static final LodgingLocationState m269682d(SoftPackagesFragment softPackagesFragment) {
        SoftPackagesFragment.Origin origin;
        if (softPackagesFragment == null || (origin = softPackagesFragment.getOrigin()) == null) {
            return null;
        }
        return new LodgingLocationState(origin.getEgdsSearchFormLocationField(), false, null, C85872a.m269601i(origin.getEgdsSearchFormLocationField()), null, 22, null);
    }

    /* renamed from: e */
    public static final float m269683e(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-29126602);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-29126602, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.utils.getSoftPackagesHeight (SoftPackagesUtils.kt:46)");
        }
        float f14 = ((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getResources().getConfiguration().fontScale;
        C18518c c18518c = C18518c.f60317a;
        int i15 = C18518c.f60318b;
        float fM134762p = C42759h.m134762p(C42759h.m134762p(c18518c.m48298Y0(interfaceC3048a, i15) * C41123b.m123968f(f14, 1.0f)) + c18518c.m48215N4(interfaceC3048a, i15));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM134762p;
    }

    /* renamed from: f */
    public static final float m269684f(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1734314199);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1734314199, i14, -1, "com.eg.shareduicomponents.searchtools.forms.internal.utils.getValuePropHeight (SoftPackagesUtils.kt:54)");
        }
        float f14 = ((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getResources().getConfiguration().fontScale;
        C18518c c18518c = C18518c.f60317a;
        int i15 = C18518c.f60318b;
        float fM134762p = C42759h.m134762p(C42759h.m134762p(C42759h.m134762p(c18518c.m48354f2(interfaceC3048a, i15) + c18518c.m48143E4(interfaceC3048a, i15)) * C41123b.m123968f(f14, 1.0f)) + c18518c.m48215N4(interfaceC3048a, i15));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM134762p;
    }

    @NotNull
    /* renamed from: g */
    public static final EGDSDateRangePickerFragment.ValidDaysUpperBoundInclusive m269685g(@NotNull SoftPackagesFragment.ValidDaysUpperBoundInclusive validDaysUpperBoundInclusive) {
        Intrinsics.checkNotNullParameter(validDaysUpperBoundInclusive, "<this>");
        int year = validDaysUpperBoundInclusive.getYear();
        return new EGDSDateRangePickerFragment.ValidDaysUpperBoundInclusive("Date", new Date(validDaysUpperBoundInclusive.getDay(), validDaysUpperBoundInclusive.getMonth(), year));
    }

    /* renamed from: h */
    public static final boolean m269686h(SoftPackagesState softPackagesState) {
        EGDSBasicCheckBoxFragment addHotel;
        EGDSBasicCheckBoxFragment addCar;
        EGDSBasicCheckBoxFragment addFlight;
        kl0 state = null;
        if (C85879h.m269647S((softPackagesState == null || (addFlight = softPackagesState.getAddFlight()) == null) ? null : addFlight.getState())) {
            return true;
        }
        if (C85879h.m269647S((softPackagesState == null || (addCar = softPackagesState.getAddCar()) == null) ? null : addCar.getState())) {
            return true;
        }
        if (softPackagesState != null && (addHotel = softPackagesState.getAddHotel()) != null) {
            state = addHotel.getState();
        }
        return C85879h.m269647S(state);
    }
}
