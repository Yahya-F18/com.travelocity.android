package p92;

import androidx.view.AbstractC4086d1;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: InsurtechQueryDialogViewModel.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0003R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Lp92/a;", "Landroidx/lifecycle/d1;", "<init>", "()V", "", "q3", "o3", "Law3/e0;", "", "d", "Law3/e0;", "_showDialog", "Law3/s0;", "e", "Law3/s0;", "p3", "()Law3/s0;", "showDialog", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: p92.a */
/* loaded from: classes19.dex */
public final class C59779a extends AbstractC4086d1 {

    /* renamed from: f */
    public static final int f237485f = 8;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> _showDialog;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Boolean> showDialog;

    public C59779a() {
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a = C5629u0.m25784a(Boolean.FALSE);
        this._showDialog = interfaceC5597e0M25784a;
        this.showDialog = C5608k.m25678b(interfaceC5597e0M25784a);
    }

    /* renamed from: o3 */
    public final void m186882o3() {
        this._showDialog.mo25601h(Boolean.FALSE);
    }

    @NotNull
    /* renamed from: p3 */
    public final InterfaceC5625s0<Boolean> m186883p3() {
        return this.showDialog;
    }

    /* renamed from: q3 */
    public final void m186884q3() {
        this._showDialog.mo25601h(Boolean.TRUE);
    }
}
