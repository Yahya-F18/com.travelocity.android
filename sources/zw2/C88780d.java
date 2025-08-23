package zw2;

import androidx.view.AbstractC4086d1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import s72.C68042r;
import tz2.InterfaceC74590v;

/* compiled from: FullScreenMapDialogViewModel.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u0000 $2\u00020\u0001:\u0001%B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nJ\r\u0010\f\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00060\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001e0\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0016R\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00188\u0006¢\u0006\f\n\u0004\b!\u0010\u001a\u001a\u0004\b\"\u0010\u001c¨\u0006&"}, m122960d2 = {"Lzw2/d;", "Landroidx/lifecycle/d1;", "Ltz2/v;", "tracking", "<init>", "(Ltz2/v;)V", "Lzw2/x;", "data", "", "t3", "(Lzw2/x;)V", "r3", "q3", "()V", "Lke/l;", "analytics", "s3", "(Lke/l;)V", "d", "Ltz2/v;", "Law3/e0;", "e", "Law3/e0;", "_tripFullScreenMapData", "Law3/s0;", PhoneLaunchActivity.TAG, "Law3/s0;", "p3", "()Law3/s0;", "tripFullScreenMapData", "", "g", "_showDialog", "h", "o3", "showDialog", "i", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zw2.d */
/* loaded from: classes2.dex */
public final class C88780d extends AbstractC4086d1 {

    /* renamed from: j */
    public static final int f367155j = 8;

    /* renamed from: d, reason: from kotlin metadata */
    public final InterfaceC74590v tracking;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<TripsFullScreenMapData> _tripFullScreenMapData;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<TripsFullScreenMapData> tripFullScreenMapData;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> _showDialog;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Boolean> showDialog;

    /* JADX WARN: Multi-variable type inference failed */
    public C88780d() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @NotNull
    /* renamed from: o3 */
    public final InterfaceC5625s0<Boolean> m279010o3() {
        return this.showDialog;
    }

    @NotNull
    /* renamed from: p3 */
    public final InterfaceC5625s0<TripsFullScreenMapData> m279011p3() {
        return this.tripFullScreenMapData;
    }

    /* renamed from: q3 */
    public final void m279012q3() {
        this._showDialog.setValue(Boolean.FALSE);
    }

    /* renamed from: r3 */
    public final void m279013r3(@NotNull TripsFullScreenMapData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this._tripFullScreenMapData.setValue(data);
        this._showDialog.setValue(Boolean.TRUE);
    }

    /* renamed from: s3 */
    public final void m279014s3(@NotNull ClientSideAnalytics analytics) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        InterfaceC74590v interfaceC74590v = this.tracking;
        if (interfaceC74590v != null) {
            C68042r.m213549l(interfaceC74590v, analytics);
        }
    }

    /* renamed from: t3 */
    public final void m279015t3(@NotNull TripsFullScreenMapData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this._tripFullScreenMapData.setValue(data);
    }

    public C88780d(InterfaceC74590v interfaceC74590v) {
        this.tracking = interfaceC74590v;
        InterfaceC5597e0<TripsFullScreenMapData> interfaceC5597e0M25784a = C5629u0.m25784a(new TripsFullScreenMapData(null, null, 2, null));
        this._tripFullScreenMapData = interfaceC5597e0M25784a;
        this.tripFullScreenMapData = C5608k.m25678b(interfaceC5597e0M25784a);
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a2 = C5629u0.m25784a(Boolean.FALSE);
        this._showDialog = interfaceC5597e0M25784a2;
        this.showDialog = C5608k.m25678b(interfaceC5597e0M25784a2);
    }

    public /* synthetic */ C88780d(InterfaceC74590v interfaceC74590v, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : interfaceC74590v);
    }
}
