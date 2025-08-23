package aw2;

import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import ke.ClientSideAnalytics;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import s72.C68042r;
import t50.TripsUIItemsEmptyState;
import tz2.InterfaceC74590v;
import wt2.C80871f;
import wt2.InterfaceC80867b;

/* compiled from: TripsUIItemsEmptyStateTabs.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\"\u001a\u0010\u000b\u001a\u0004\u0018\u00010\b*\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n\"\u0018\u0010\u0010\u001a\u00020\r*\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f\"\u001a\u0010\u0013\u001a\u0004\u0018\u00010\b*\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m122960d2 = {"Lt50/z2;", "tripsEmptyState", "Lwt2/b;", "navigator", "", PhoneLaunchActivity.TAG, "(Lt50/z2;Lwt2/b;Landroidx/compose/runtime/a;II)V", "Lt50/z2$a;", "", "n", "(Lt50/z2$a;)Ljava/lang/String;", TextNodeElement.JSON_PROPERTY_TEXT, "Lt50/z2$b;", "Lke/l;", "m", "(Lt50/z2$b;)Lke/l;", "analytics", "l", "(Lt50/z2$b;)Ljava/lang/String;", Constants.HOTEL_FILTER_ACCESSIBILITY, "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: aw2.z1 */
/* loaded from: classes2.dex */
public final class C5586z1 {
    /* JADX WARN: Removed duplicated region for block: B:121:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02df  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m25568f(@org.jetbrains.annotations.NotNull final t50.TripsUIItemsEmptyState r35, wt2.InterfaceC80867b r36, androidx.compose.runtime.InterfaceC3048a r37, final int r38, final int r39) {
        /*
            Method dump skipped, instructions count: 956
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: aw2.C5586z1.m25568f(t50.z2, wt2.b, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: g */
    public static final Unit m25569g(InterfaceC74590v interfaceC74590v, TripsUIItemsEmptyState.ButtonAction buttonAction, InterfaceC80867b interfaceC80867b) {
        C68042r.m213549l(interfaceC74590v, m25575m(buttonAction));
        interfaceC80867b.navigate(C80871f.m255877h(buttonAction.getUiLinkAction()));
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m25570h(TripsUIItemsEmptyState.ButtonAction buttonAction, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String strM25574l = m25574l(buttonAction);
        if (strM25574l == null) {
            strM25574l = "";
        }
        C77035t.m241632d0(semantics, strM25574l);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m25571i(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241675z(clearAndSetSemantics);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m25572j(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m25573k(TripsUIItemsEmptyState tripsUIItemsEmptyState, InterfaceC80867b interfaceC80867b, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m25568f(tripsUIItemsEmptyState, interfaceC80867b, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final String m25574l(TripsUIItemsEmptyState.ButtonAction buttonAction) {
        return buttonAction.getUiLinkAction().getAccessibility();
    }

    /* renamed from: m */
    public static final ClientSideAnalytics m25575m(TripsUIItemsEmptyState.ButtonAction buttonAction) {
        return buttonAction.getUiLinkAction().getAnalytics().getClientSideAnalytics();
    }

    /* renamed from: n */
    public static final String m25576n(TripsUIItemsEmptyState.Button button) {
        return button.getTripsUIButton().getPrimary();
    }
}
