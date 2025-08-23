package ue3;

import androidx.view.AbstractC4086d1;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSTeamCarouselVerticalNavigationViewModel.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\bR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lue3/a;", "Landroidx/lifecycle/d1;", "<init>", "()V", "", "isAccessibilityEnabled", "", "o3", "(Z)V", "value", "q3", "Law3/e0;", "d", "Law3/e0;", "_isAccessibilityEnabled", "Law3/s0;", "e", "Law3/s0;", "p3", "()Law3/s0;", "one-graph_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: ue3.a */
/* loaded from: classes9.dex */
public final class C75572a extends AbstractC4086d1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<Boolean> _isAccessibilityEnabled;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Boolean> isAccessibilityEnabled;

    public C75572a() {
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a = C5629u0.m25784a(Boolean.FALSE);
        this._isAccessibilityEnabled = interfaceC5597e0M25784a;
        this.isAccessibilityEnabled = interfaceC5597e0M25784a;
    }

    /* renamed from: o3 */
    public final void m236829o3(boolean isAccessibilityEnabled) {
        m236831q3(isAccessibilityEnabled);
    }

    @NotNull
    /* renamed from: p3 */
    public final InterfaceC5625s0<Boolean> m236830p3() {
        return this.isAccessibilityEnabled;
    }

    /* renamed from: q3 */
    public final void m236831q3(boolean value) {
        this._isAccessibilityEnabled.setValue(Boolean.valueOf(value));
    }
}
