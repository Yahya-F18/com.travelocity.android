package androidx.compose.foundation;

import androidx.compose.foundation.gestures.InterfaceC1951z;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.semantics.ScrollAxisRange;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p501p1.InterfaceC59268g1;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;

/* compiled from: Scroll.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0019\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B1\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000f\u001a\u00020\u000e*\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010\t\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0018\u001a\u0004\b\t\u0010\u001a\"\u0004\b$\u0010\u001cR\"\u0010\n\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010\u0018\u001a\u0004\b\n\u0010\u001a\"\u0004\b&\u0010\u001c¨\u0006'"}, m122960d2 = {"Landroidx/compose/foundation/m1;", "Landroidx/compose/ui/Modifier$a;", "Lp1/g1;", "Landroidx/compose/foundation/ScrollState;", "state", "", "reverseScrolling", "Landroidx/compose/foundation/gestures/z;", "flingBehavior", "isScrollable", "isVertical", "<init>", "(Landroidx/compose/foundation/ScrollState;ZLandroidx/compose/foundation/gestures/z;ZZ)V", "Lv1/w;", "", "applySemantics", "(Lv1/w;)V", "d", "Landroidx/compose/foundation/ScrollState;", "H1", "()Landroidx/compose/foundation/ScrollState;", "L1", "(Landroidx/compose/foundation/ScrollState;)V", "e", "Z", "getReverseScrolling", "()Z", "J1", "(Z)V", PhoneLaunchActivity.TAG, "Landroidx/compose/foundation/gestures/z;", "getFlingBehavior", "()Landroidx/compose/foundation/gestures/z;", "I1", "(Landroidx/compose/foundation/gestures/z;)V", "g", "K1", "h", "M1", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.m1 */
/* loaded from: classes.dex */
public final class C2257m1 extends Modifier.AbstractC3066a implements InterfaceC59268g1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public ScrollState state;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean reverseScrolling;

    /* renamed from: f, reason: from kotlin metadata */
    public InterfaceC1951z flingBehavior;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean isScrollable;

    /* renamed from: h, reason: from kotlin metadata */
    public boolean isVertical;

    /* compiled from: Scroll.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Float;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.m1$a */
    public static final class a extends Lambda implements Function0<Float> {
        public a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Float invoke() {
            return Float.valueOf(C2257m1.this.getState().m6678j());
        }
    }

    /* compiled from: Scroll.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Float;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.m1$b */
    public static final class b extends Lambda implements Function0<Float> {
        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Float invoke() {
            return Float.valueOf(C2257m1.this.getState().m6677i());
        }
    }

    public C2257m1(@NotNull ScrollState scrollState, boolean z14, InterfaceC1951z interfaceC1951z, boolean z15, boolean z16) {
        this.state = scrollState;
        this.reverseScrolling = z14;
        this.flingBehavior = interfaceC1951z;
        this.isScrollable = z15;
        this.isVertical = z16;
    }

    @NotNull
    /* renamed from: H1, reason: from getter */
    public final ScrollState getState() {
        return this.state;
    }

    /* renamed from: I1 */
    public final void m8463I1(InterfaceC1951z interfaceC1951z) {
        this.flingBehavior = interfaceC1951z;
    }

    /* renamed from: J1 */
    public final void m8464J1(boolean z14) {
        this.reverseScrolling = z14;
    }

    /* renamed from: K1 */
    public final void m8465K1(boolean z14) {
        this.isScrollable = z14;
    }

    /* renamed from: L1 */
    public final void m8466L1(@NotNull ScrollState scrollState) {
        this.state = scrollState;
    }

    /* renamed from: M1 */
    public final void m8467M1(boolean z14) {
        this.isVertical = z14;
    }

    @Override // p501p1.InterfaceC59268g1
    public void applySemantics(@NotNull InterfaceC77038w interfaceC77038w) {
        C77035t.m241598D0(interfaceC77038w, true);
        ScrollAxisRange scrollAxisRange = new ScrollAxisRange(new a(), new b(), this.reverseScrolling);
        if (this.isVertical) {
            C77035t.m241602F0(interfaceC77038w, scrollAxisRange);
        } else {
            C77035t.m241642i0(interfaceC77038w, scrollAxisRange);
        }
    }
}
