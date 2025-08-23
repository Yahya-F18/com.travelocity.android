package gw2;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import androidx.view.AbstractC4086d1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ForwardEmailSheetViewModel.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\u0003R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, m122960d2 = {"Lgw2/t0;", "Landroidx/lifecycle/d1;", "<init>", "()V", "Landroid/content/Context;", "context", "", "content", "", "o3", "(Landroid/content/Context;Ljava/lang/String;)V", "q3", "Law3/e0;", "", "d", "Law3/e0;", "_showSnackBar", "Law3/s0;", "e", "Law3/s0;", "p3", "()Law3/s0;", "showSnackBar", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gw2.t0 */
/* loaded from: classes2.dex */
public final class C30960t0 extends AbstractC4086d1 {

    /* renamed from: g */
    public static final int f115844g = 8;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> _showSnackBar;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Boolean> showSnackBar;

    public C30960t0() {
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a = C5629u0.m25784a(Boolean.FALSE);
        this._showSnackBar = interfaceC5597e0M25784a;
        this.showSnackBar = C5608k.m25678b(interfaceC5597e0M25784a);
    }

    /* renamed from: o3 */
    public final void m92313o3(@NotNull Context context, @NotNull String content) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(content, "content");
        Object systemService = context.getSystemService("clipboard");
        Intrinsics.m123813h(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("copied-email", content));
        this._showSnackBar.compareAndSet(Boolean.FALSE, Boolean.TRUE);
    }

    @NotNull
    /* renamed from: p3 */
    public final InterfaceC5625s0<Boolean> m92314p3() {
        return this.showSnackBar;
    }

    /* renamed from: q3 */
    public final void m92315q3() {
        this._showSnackBar.setValue(Boolean.FALSE);
    }
}
