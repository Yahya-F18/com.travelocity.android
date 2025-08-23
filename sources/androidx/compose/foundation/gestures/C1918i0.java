package androidx.compose.foundation.gestures;

import androidx.compose.p019ui.Modifier;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import p501p1.InterfaceC59283l1;

/* compiled from: Scrollable.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\r\b\u0000\u0018\u0000 \u00142\u00020\u00012\u00020\u0002:\u0001\u0015B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\u0006R\u001a\u0010\u000e\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR$\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00038\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, m122960d2 = {"Landroidx/compose/foundation/gestures/i0;", "Landroidx/compose/ui/Modifier$a;", "Lp1/l1;", "", "enabled", "<init>", "(Z)V", "", "I1", "", "d", "Ljava/lang/Object;", "B0", "()Ljava/lang/Object;", "traverseKey", "<set-?>", "e", "Z", "H1", "()Z", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.gestures.i0 */
/* loaded from: classes.dex */
public final class C1918i0 extends Modifier.AbstractC3066a implements InterfaceC59283l1 {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: g */
    public static final int f9331g = 8;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Object traverseKey = INSTANCE;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean enabled;

    /* compiled from: Scrollable.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Landroidx/compose/foundation/gestures/i0$a;", "", "<init>", "()V", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.gestures.i0$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }
    }

    public C1918i0(boolean z14) {
        this.enabled = z14;
    }

    @Override // p501p1.InterfaceC59283l1
    @NotNull
    /* renamed from: B0, reason: from getter */
    public Object getTraverseKey() {
        return this.traverseKey;
    }

    /* renamed from: H1, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* renamed from: I1 */
    public final void m6892I1(boolean enabled) {
        this.enabled = enabled;
    }
}
