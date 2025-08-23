package nw2;

import android.net.Uri;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18515R;
import ke.UiLinkAction;
import ke.UisPrimeClientSideAnalytics;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import qr1.C62963h;
import qt2.C63078c;
import rz2.C66903q;
import t50.TripsUIButton;
import t50.TripsUISecondaryButton;
import tv2.C74232d;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import ub0.TripsUINavigateToTabButton;
import vj0.InterfaceC77835d;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import xv2.C84037a;

/* compiled from: TripsUINavigateToTabButton.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\"\u001c\u0010\t\u001a\u0004\u0018\u00010\u0006*\u0004\u0018\u00010\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b\"\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0006*\u0004\u0018\u00010\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\b\"\u001c\u0010\u000f\u001a\u0004\u0018\u00010\f*\u0004\u0018\u00010\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e\"\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0006*\u0004\u0018\u00010\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m122960d2 = {"Lub0/j0;", "tripsUINavigateToTabButton", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lub0/j0;Landroidx/compose/runtime/a;I)V", "Lub0/j0$b;", "", "g", "(Lub0/j0$b;)Ljava/lang/String;", "primary", "h", "token", "Lke/m4;", PhoneLaunchActivity.TAG, "(Lub0/j0$b;)Lke/m4;", "clickAnalytics", "Lub0/j0$a;", "i", "(Lub0/j0$a;)Ljava/lang/String;", "url", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: nw2.g */
/* loaded from: classes2.dex */
public final class C56336g {
    /* renamed from: c */
    public static final void m175527c(@NotNull final TripsUINavigateToTabButton tripsUINavigateToTabButton, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(tripsUINavigateToTabButton, "tripsUINavigateToTabButton");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1849700038);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUINavigateToTabButton) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1849700038, i15, -1, "com.eg.shareduicomponents.trips.tripItems.sectionarea.TripsUINavigateToTabButton (TripsUINavigateToTabButton.kt:24)");
            }
            final InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            C63078c.m196321b(tripsUINavigateToTabButton.getImpressionAnalytics().getClientSideImpressionEventAnalytics(), null, null, interfaceC3048aMo12172C, 0, 6);
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Secondary(EnumC82438h.f340252f), new AbstractC82436f.Leading(C62963h.m195970k(m175532h(tripsUINavigateToTabButton.getButton()), null, C18515R.drawable.icon__romie, interfaceC3048aMo12172C, 0, 1), null, 2, null), m175531g(tripsUINavigateToTabButton.getButton()), false, false, false, null, Constants.SWIPE_MIN_DISTANCE, null);
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "navigateToTab");
            interfaceC3048aMo12172C.mo12271u(2127326679);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tripsUINavigateToTabButton) | interfaceC3048aMo12172C.mo12203Q(interfaceC77835d) | interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: nw2.e
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C56336g.m175528d(tripsUINavigateToTabButton, interfaceC77835d, tracking);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, modifierM15206a, null, interfaceC3048aMo12172C, 384, 8);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nw2.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C56336g.m175529e(tripsUINavigateToTabButton, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m175528d(TripsUINavigateToTabButton tripsUINavigateToTabButton, InterfaceC77835d interfaceC77835d, InterfaceC74590v interfaceC74590v) {
        interfaceC77835d.publish(new C74232d(Uri.parse(m175533i(tripsUINavigateToTabButton.getAction())).getQueryParameter("defaultTabId")));
        C84037a.m264407d(interfaceC74590v, m175530f(tripsUINavigateToTabButton.getButton()), null, null, 6, null);
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m175529e(TripsUINavigateToTabButton tripsUINavigateToTabButton, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m175527c(tripsUINavigateToTabButton, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final UisPrimeClientSideAnalytics m175530f(TripsUINavigateToTabButton.Button button) {
        TripsUISecondaryButton tripsUISecondaryButton;
        TripsUIButton tripsUIButton;
        TripsUIButton.ClickAnalytics clickAnalytics;
        if (button == null || (tripsUISecondaryButton = button.getTripsUISecondaryButton()) == null || (tripsUIButton = tripsUISecondaryButton.getTripsUIButton()) == null || (clickAnalytics = tripsUIButton.getClickAnalytics()) == null) {
            return null;
        }
        return clickAnalytics.getUisPrimeClientSideAnalytics();
    }

    /* renamed from: g */
    public static final String m175531g(TripsUINavigateToTabButton.Button button) {
        TripsUISecondaryButton tripsUISecondaryButton;
        TripsUIButton tripsUIButton;
        if (button == null || (tripsUISecondaryButton = button.getTripsUISecondaryButton()) == null || (tripsUIButton = tripsUISecondaryButton.getTripsUIButton()) == null) {
            return null;
        }
        return tripsUIButton.getPrimary();
    }

    /* renamed from: h */
    public static final String m175532h(TripsUINavigateToTabButton.Button button) {
        TripsUISecondaryButton tripsUISecondaryButton;
        TripsUIButton tripsUIButton;
        TripsUIButton.Icon icon;
        Icon icon2;
        if (button == null || (tripsUISecondaryButton = button.getTripsUISecondaryButton()) == null || (tripsUIButton = tripsUISecondaryButton.getTripsUIButton()) == null || (icon = tripsUIButton.getIcon()) == null || (icon2 = icon.getIcon()) == null) {
            return null;
        }
        return icon2.getToken();
    }

    /* renamed from: i */
    public static final String m175533i(TripsUINavigateToTabButton.Action action) {
        UiLinkAction uiLinkAction;
        UiLinkAction.Resource resource;
        ke.Uri uri;
        if (action == null || (uiLinkAction = action.getUiLinkAction()) == null || (resource = uiLinkAction.getResource()) == null || (uri = resource.getUri()) == null) {
            return null;
        }
        return uri.getValue();
    }
}
