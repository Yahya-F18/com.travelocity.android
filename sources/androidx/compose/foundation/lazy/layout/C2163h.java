package androidx.compose.foundation.lazy.layout;

import androidx.compose.p019ui.Modifier;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.InterfaceC76931n0;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p396l2.C42765n;
import p396l2.InterfaceC42755d;
import p501p1.InterfaceC59313z0;

/* compiled from: LazyLayoutItemAnimation.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0010\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B7\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000e\u001a\u00020\f*\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR*\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R*\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R*\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0011\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u0015¨\u0006\u001c"}, m122960d2 = {"Landroidx/compose/foundation/lazy/layout/h;", "Landroidx/compose/ui/Modifier$a;", "Lp1/z0;", "Lv/n0;", "", "fadeInSpec", "Ll2/n;", "placementSpec", "fadeOutSpec", "<init>", "(Lv/n0;Lv/n0;Lv/n0;)V", "Ll2/d;", "", "parentData", "modifyParentData", "(Ll2/d;Ljava/lang/Object;)Ljava/lang/Object;", "d", "Lv/n0;", "H1", "()Lv/n0;", "K1", "(Lv/n0;)V", "e", "J1", "M1", PhoneLaunchActivity.TAG, "I1", "L1", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.lazy.layout.h */
/* loaded from: classes.dex */
public final class C2163h extends Modifier.AbstractC3066a implements InterfaceC59313z0 {

    /* renamed from: d, reason: from kotlin metadata */
    public InterfaceC76931n0<Float> fadeInSpec;

    /* renamed from: e, reason: from kotlin metadata */
    public InterfaceC76931n0<C42765n> placementSpec;

    /* renamed from: f, reason: from kotlin metadata */
    public InterfaceC76931n0<Float> fadeOutSpec;

    public C2163h(InterfaceC76931n0<Float> interfaceC76931n0, InterfaceC76931n0<C42765n> interfaceC76931n02, InterfaceC76931n0<Float> interfaceC76931n03) {
        this.fadeInSpec = interfaceC76931n0;
        this.placementSpec = interfaceC76931n02;
        this.fadeOutSpec = interfaceC76931n03;
    }

    /* renamed from: H1 */
    public final InterfaceC76931n0<Float> m8066H1() {
        return this.fadeInSpec;
    }

    /* renamed from: I1 */
    public final InterfaceC76931n0<Float> m8067I1() {
        return this.fadeOutSpec;
    }

    /* renamed from: J1 */
    public final InterfaceC76931n0<C42765n> m8068J1() {
        return this.placementSpec;
    }

    /* renamed from: K1 */
    public final void m8069K1(InterfaceC76931n0<Float> interfaceC76931n0) {
        this.fadeInSpec = interfaceC76931n0;
    }

    /* renamed from: L1 */
    public final void m8070L1(InterfaceC76931n0<Float> interfaceC76931n0) {
        this.fadeOutSpec = interfaceC76931n0;
    }

    /* renamed from: M1 */
    public final void m8071M1(InterfaceC76931n0<C42765n> interfaceC76931n0) {
        this.placementSpec = interfaceC76931n0;
    }

    @Override // p501p1.InterfaceC59313z0
    @NotNull
    public Object modifyParentData(@NotNull InterfaceC42755d interfaceC42755d, Object obj) {
        return this;
    }
}
