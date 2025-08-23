package cx2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import ec0.TripsUITopNavMenuItemPrint;
import ke.ClientSideAnalytics;
import ke.UiLinkAction;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import re.IconFragment;
import re.UiGraphicFragment;
import rz2.C66903q;
import s72.C68042r;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vt2.C78328g;
import wt2.C80871f;
import wt2.InterfaceC80868c;
import x50.TripsUIMenuItem;

/* compiled from: PrintTripMenuItem.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\u001a9\u0010\b\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005H\u0001¢\u0006\u0004\b\b\u0010\t\"\u0018\u0010\r\u001a\u00020\n*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f\"\u0018\u0010\u0011\u001a\u00020\u000e*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010\"\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u0012*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014\"\u0018\u0010\u0019\u001a\u00020\u0016*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018\"\u0018\u0010\u001b\u001a\u00020\u0016*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0018¨\u0006\u001c"}, m122960d2 = {"Lec0/c2;", "item", "Lkotlin/Function0;", "", "onDismiss", "Lkotlin/Function1;", "Lwt2/c;", "navAction", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lec0/c2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lke/s3;", "i", "(Lec0/c2;)Lke/s3;", "linkAction", "Lke/l;", "g", "(Lec0/c2;)Lke/l;", "clientSideAnalytics", "Lre/kx;", "h", "(Lec0/c2;)Lre/kx;", IconElement.JSON_PROPERTY_ICON, "", PhoneLaunchActivity.TAG, "(Lec0/c2;)Ljava/lang/String;", "a11yText", "j", "title", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cx2.a0 */
/* loaded from: classes2.dex */
public final class C20919a0 {
    /* renamed from: c */
    public static final void m61209c(@NotNull final TripsUITopNavMenuItemPrint item, @NotNull final Function0<Unit> onDismiss, @NotNull final Function1<? super InterfaceC80868c, Unit> navAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(navAction, "navAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(845770910);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(item) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(navAction) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(845770910, i15, -1, "com.eg.shareduicomponents.trips.tripsPageHeader.toolbar.overview.PrintTripMenuItem (PrintTripMenuItem.kt:18)");
            }
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            String strM61216j = m61216j(item);
            String strM61212f = m61212f(item);
            IconFragment iconFragmentM61214h = m61214h(item);
            interfaceC3048aMo12172C.mo12271u(-1749444504);
            boolean zMo12203Q = ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a) | interfaceC3048aMo12172C.mo12203Q(item) | ((i15 & 896) == 256);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: cx2.y
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C20919a0.m61210d(onDismiss, interfaceC74590vM234673a, item, navAction);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C78328g.m246038d(strM61216j, strM61212f, iconFragmentM61214h, (Function0) objMo12199O, interfaceC3048aMo12172C, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: cx2.z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C20919a0.m61211e(item, onDismiss, navAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m61210d(Function0 function0, InterfaceC74590v interfaceC74590v, TripsUITopNavMenuItemPrint tripsUITopNavMenuItemPrint, Function1 function1) {
        function0.invoke();
        C68042r.m213549l(interfaceC74590v, m61213g(tripsUITopNavMenuItemPrint));
        function1.invoke(C80871f.m255877h(m61215i(tripsUITopNavMenuItemPrint)));
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m61211e(TripsUITopNavMenuItemPrint tripsUITopNavMenuItemPrint, Function0 function0, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m61209c(tripsUITopNavMenuItemPrint, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final String m61212f(TripsUITopNavMenuItemPrint tripsUITopNavMenuItemPrint) {
        String accessibility = tripsUITopNavMenuItemPrint.getItem().getTripsUIMenuItem().getAccessibility();
        return accessibility == null ? "" : accessibility;
    }

    /* renamed from: g */
    public static final ClientSideAnalytics m61213g(TripsUITopNavMenuItemPrint tripsUITopNavMenuItemPrint) {
        return tripsUITopNavMenuItemPrint.getAction().getUiLinkAction().getAnalytics().getClientSideAnalytics();
    }

    /* renamed from: h */
    public static final IconFragment m61214h(TripsUITopNavMenuItemPrint tripsUITopNavMenuItemPrint) {
        UiGraphicFragment uiGraphicFragment;
        UiGraphicFragment.OnIcon onIcon;
        TripsUIMenuItem.Graphic graphic = tripsUITopNavMenuItemPrint.getItem().getTripsUIMenuItem().getGraphic();
        if (graphic == null || (uiGraphicFragment = graphic.getUiGraphicFragment()) == null || (onIcon = uiGraphicFragment.getOnIcon()) == null) {
            return null;
        }
        return onIcon.getIconFragment();
    }

    /* renamed from: i */
    public static final UiLinkAction m61215i(TripsUITopNavMenuItemPrint tripsUITopNavMenuItemPrint) {
        return tripsUITopNavMenuItemPrint.getAction().getUiLinkAction();
    }

    /* renamed from: j */
    public static final String m61216j(TripsUITopNavMenuItemPrint tripsUITopNavMenuItemPrint) {
        return tripsUITopNavMenuItemPrint.getItem().getTripsUIMenuItem().getTitle();
    }
}
