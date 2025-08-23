package d52;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.Metadata;
import ld3.C43635d;
import ld3.EnumC43634c;

/* compiled from: ScreenSizeExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u000f\u0010\u0004\u001a\u00020\u0003H\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Ll2/h;", "b", "(Landroidx/compose/runtime/a;I)F", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/runtime/a;I)Z", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: d52.b */
/* loaded from: classes19.dex */
public final class C21271b {

    /* compiled from: ScreenSizeExtensions.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: d52.b$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f73323a;

        static {
            int[] iArr = new int[EnumC43634c.values().length];
            try {
                iArr[EnumC43634c.f174738d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC43634c.f174739e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f73323a = iArr;
        }
    }

    /* renamed from: a */
    public static final boolean m62460a(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-172054092);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-172054092, i14, -1, "com.eg.shareduicomponents.flights.helper.isTablet (ScreenSizeExtensions.kt:21)");
        }
        boolean z14 = false;
        EnumC43634c enumC43634cM137068a = C43635d.m137068a(interfaceC3048a, 0);
        if (enumC43634cM137068a != EnumC43634c.f174739e && enumC43634cM137068a != EnumC43634c.f174738d) {
            z14 = true;
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return z14;
    }

    /* renamed from: b */
    public static final float m62461b(InterfaceC3048a interfaceC3048a, int i14) {
        float fM48412m4;
        interfaceC3048a.mo12271u(774757417);
        if (C3049b.m12463J()) {
            C3049b.m12472S(774757417, i14, -1, "com.eg.shareduicomponents.flights.helper.timelineMaxWidth (ScreenSizeExtensions.kt:11)");
        }
        int i15 = a.f73323a[C43635d.m137068a(interfaceC3048a, 0).ordinal()];
        if (i15 == 1) {
            interfaceC3048a.mo12271u(801944833);
            fM48412m4 = C18518c.f60317a.m48412m4(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        } else if (i15 != 2) {
            interfaceC3048a.mo12271u(801947713);
            fM48412m4 = C18518c.f60317a.m48135D4(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(801946529);
            fM48412m4 = C18518c.f60317a.m48460s4(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM48412m4;
    }
}
