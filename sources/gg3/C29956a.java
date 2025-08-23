package gg3;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.experiences.discover.C18533R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p396l2.EnumC42771t;

/* compiled from: DiscoverTabHeadingListItem.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0017¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0013\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\"\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, m122960d2 = {"Lgg3/a;", "Lgg3/b;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/foundation/layout/f1;", "paddingValues", "", "enableChoreography", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/f1;ZLandroidx/compose/runtime/a;I)V", "Lgg3/c;", "Lgg3/c;", "getId", "()Lgg3/c;", "id", "Law3/i;", "", "b", "Law3/i;", "getFlow", "()Law3/i;", CancelUrlParams.flow, "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "heading", "discover_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: gg3.a */
/* loaded from: classes6.dex */
public final class C29956a implements InterfaceC29957b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final EnumC29958c id;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5604i<Object> flow;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final String heading;

    public C29956a(@NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        this.id = EnumC29958c.f111772e;
        this.flow = C5608k.m25661L(Boolean.TRUE);
        this.heading = stringSource.fetch(C18533R.string.discover_tab_header);
    }

    @Override // gg3.InterfaceC29957b
    /* renamed from: a */
    public void mo89374a(@NotNull Modifier modifier, @NotNull InterfaceC2006f1 paddingValues, boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(paddingValues, "paddingValues");
        interfaceC3048a.mo12271u(-327760269);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-327760269, i14, -1, "com.experiences.discover.item.DiscoverTabHeadingListItem.Composable (DiscoverTabHeadingListItem.kt:30)");
        }
        C18465v0.m46468a(this.heading, new AbstractC52073a.f(EnumC52076d.f208149f, null, 0, null, 14, null), C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, C1998d1.m7346i(paddingValues, (EnumC42771t) interfaceC3048a.mo12231e(C3448c1.m14932m())), 0.0f, 0.0f, 0.0f, 14, null), "DiscoverTabHeadingItem"), 0, 0, null, interfaceC3048a, AbstractC52073a.f.f208130f << 3, 56);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @Override // gg3.InterfaceC29957b
    @NotNull
    public InterfaceC5604i<Object> getFlow() {
        return this.flow;
    }
}
