package he2;

import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: CompareTableStateManager.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0003J\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u00178\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0018\u001a\u0004\b\u0014\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u001bR\u001a\u0010!\u001a\u00020\u001d8\u0006X\u0086D¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, m122960d2 = {"Lhe2/a;", "", "<init>", "()V", "Lhe2/b;", "state", "", "e", "(Lhe2/b;)V", "", "wasTableOpen", PhoneLaunchActivity.TAG, "(Z)V", "g", "()Z", "d", "Lhe2/d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lhe2/d;", "Law3/e0;", "b", "Law3/e0;", "_compareState", "Law3/s0;", "Law3/s0;", "()Law3/s0;", "compareState", "Lhe2/d;", "compareTableState", "", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "COMPARE_TABLE_STATE_LOGGING", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: he2.a */
/* loaded from: classes19.dex */
public final class C31971a {

    /* renamed from: a */
    @NotNull
    public static final C31971a f120182a = new C31971a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC5597e0<EnumC31972b> _compareState;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC5625s0<EnumC31972b> compareState;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static CompareTableState compareTableState;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final String COMPARE_TABLE_STATE_LOGGING;

    /* renamed from: f */
    public static final int f120187f;

    static {
        InterfaceC5597e0<EnumC31972b> interfaceC5597e0M25784a = C5629u0.m25784a(EnumC31972b.f120188d);
        _compareState = interfaceC5597e0M25784a;
        compareState = C5608k.m25678b(interfaceC5597e0M25784a);
        compareTableState = new CompareTableState(false, false, 3, null);
        COMPARE_TABLE_STATE_LOGGING = "COMPARE_TABLE_STATE_LOGGING";
        f120187f = 8;
    }

    @NotNull
    /* renamed from: a */
    public final String m94668a() {
        return COMPARE_TABLE_STATE_LOGGING;
    }

    @NotNull
    /* renamed from: b */
    public final InterfaceC5625s0<EnumC31972b> m94669b() {
        return compareState;
    }

    @NotNull
    /* renamed from: c */
    public final CompareTableState m94670c() {
        return compareTableState;
    }

    /* renamed from: d */
    public final void m94671d() {
        compareTableState = new CompareTableState(false, false, 3, null);
    }

    /* renamed from: e */
    public final void m94672e(@NotNull EnumC31972b state) {
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC5597e0<EnumC31972b> interfaceC5597e0 = _compareState;
        while (!interfaceC5597e0.compareAndSet(interfaceC5597e0.getValue(), state)) {
        }
    }

    /* renamed from: f */
    public final void m94673f(boolean wasTableOpen) {
        compareTableState.m94679c(wasTableOpen);
    }

    /* renamed from: g */
    public final boolean m94674g() {
        return compareTableState.getViewModelCleanSkipped();
    }
}
