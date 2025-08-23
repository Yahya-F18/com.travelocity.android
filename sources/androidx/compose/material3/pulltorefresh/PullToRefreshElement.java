package androidx.compose.material3.pulltorefresh;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.node.ModifierNodeElement;
import androidx.compose.p019ui.platform.C3523r1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p366k0.C38515a;
import p366k0.InterfaceC38516b;
import p396l2.C42759h;

/* compiled from: PullToRefresh.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B5\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0015\u001a\u00020\u0006*\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0018J\u0010\u0010\u001c\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0016\u0010 \u001a\u00020\u000bHÆ\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001e\u0010\u001fJK\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000bHÆ\u0001ø\u0001\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010%\u001a\u00020$HÖ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010(\u001a\u00020'HÖ\u0001¢\u0006\u0004\b(\u0010)J\u001a\u0010,\u001a\u00020\u00032\b\u0010+\u001a\u0004\u0018\u00010*HÖ\u0003¢\u0006\u0004\b,\u0010-R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010.\u001a\u0004\b\u0004\u0010\u0018R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010/\u001a\u0004\b0\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\b\u0010.\u001a\u0004\b1\u0010\u0018R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u00102\u001a\u0004\b3\u0010\u001dR\u001d\u0010\f\u001a\u00020\u000b8\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b\f\u00104\u001a\u0004\b5\u0010\u001f\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u00066"}, m122960d2 = {"Landroidx/compose/material3/pulltorefresh/PullToRefreshElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Lk0/a;", "", "isRefreshing", "Lkotlin/Function0;", "", "onRefresh", "enabled", "Lk0/b;", "state", "Ll2/h;", "threshold", "<init>", "(ZLkotlin/jvm/functions/Function0;ZLk0/b;FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "create", "()Lk0/a;", "node", "update", "(Lk0/a;)V", "Landroidx/compose/ui/platform/r1;", "inspectableProperties", "(Landroidx/compose/ui/platform/r1;)V", "component1", "()Z", "component2", "()Lkotlin/jvm/functions/Function0;", "component3", "component4", "()Lk0/b;", "component5-D9Ej5fM", "()F", "component5", "copy-M2VBTUQ", "(ZLkotlin/jvm/functions/Function0;ZLk0/b;F)Landroidx/compose/material3/pulltorefresh/PullToRefreshElement;", "copy", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "Lkotlin/jvm/functions/Function0;", "getOnRefresh", "getEnabled", "Lk0/b;", "getState", "F", "getThreshold-D9Ej5fM", "material3_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes.dex */
public final /* data */ class PullToRefreshElement extends ModifierNodeElement<C38515a> {
    public static final int $stable = 0;
    private final boolean enabled;
    private final boolean isRefreshing;

    @NotNull
    private final Function0<Unit> onRefresh;

    @NotNull
    private final InterfaceC38516b state;
    private final float threshold;

    public /* synthetic */ PullToRefreshElement(boolean z14, Function0 function0, boolean z15, InterfaceC38516b interfaceC38516b, float f14, DefaultConstructorMarker defaultConstructorMarker) {
        this(z14, function0, z15, interfaceC38516b, f14);
    }

    /* renamed from: copy-M2VBTUQ$default, reason: not valid java name */
    public static /* synthetic */ PullToRefreshElement m279767copyM2VBTUQ$default(PullToRefreshElement pullToRefreshElement, boolean z14, Function0 function0, boolean z15, InterfaceC38516b interfaceC38516b, float f14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = pullToRefreshElement.isRefreshing;
        }
        if ((i14 & 2) != 0) {
            function0 = pullToRefreshElement.onRefresh;
        }
        if ((i14 & 4) != 0) {
            z15 = pullToRefreshElement.enabled;
        }
        if ((i14 & 8) != 0) {
            pullToRefreshElement.getClass();
            interfaceC38516b = null;
        }
        if ((i14 & 16) != 0) {
            f14 = pullToRefreshElement.threshold;
        }
        float f15 = f14;
        boolean z16 = z15;
        return pullToRefreshElement.m279769copyM2VBTUQ(z14, function0, z16, interfaceC38516b, f15);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getIsRefreshing() {
        return this.isRefreshing;
    }

    @NotNull
    public final Function0<Unit> component2() {
        return this.onRefresh;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    @NotNull
    public final InterfaceC38516b component4() {
        return null;
    }

    /* renamed from: component5-D9Ej5fM, reason: not valid java name and from getter */
    public final float getThreshold() {
        return this.threshold;
    }

    @NotNull
    /* renamed from: copy-M2VBTUQ, reason: not valid java name */
    public final PullToRefreshElement m279769copyM2VBTUQ(boolean isRefreshing, @NotNull Function0<Unit> onRefresh, boolean enabled, @NotNull InterfaceC38516b state, float threshold) {
        return new PullToRefreshElement(isRefreshing, onRefresh, enabled, state, threshold, null);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PullToRefreshElement)) {
            return false;
        }
        PullToRefreshElement pullToRefreshElement = (PullToRefreshElement) other;
        return this.isRefreshing == pullToRefreshElement.isRefreshing && Intrinsics.m123810e(this.onRefresh, pullToRefreshElement.onRefresh) && this.enabled == pullToRefreshElement.enabled && Intrinsics.m123810e(null, null) && C42759h.m134764r(this.threshold, pullToRefreshElement.threshold);
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    @NotNull
    public final Function0<Unit> getOnRefresh() {
        return this.onRefresh;
    }

    @NotNull
    public final InterfaceC38516b getState() {
        return null;
    }

    /* renamed from: getThreshold-D9Ej5fM, reason: not valid java name */
    public final float m279770getThresholdD9Ej5fM() {
        return this.threshold;
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public int hashCode() {
        Boolean.hashCode(this.isRefreshing);
        this.onRefresh.hashCode();
        Boolean.hashCode(this.enabled);
        throw null;
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public void inspectableProperties(@NotNull C3523r1 c3523r1) {
        c3523r1.m15214d("PullToRefreshModifierNode");
        c3523r1.getProperties().m15356c("isRefreshing", Boolean.valueOf(this.isRefreshing));
        c3523r1.getProperties().m15356c("onRefresh", this.onRefresh);
        c3523r1.getProperties().m15356c("enabled", Boolean.valueOf(this.enabled));
        c3523r1.getProperties().m15356c("state", null);
        c3523r1.getProperties().m15356c("threshold", C42759h.m134760k(this.threshold));
    }

    public final boolean isRefreshing() {
        return this.isRefreshing;
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.p019ui.Modifier
    @NotNull
    public /* bridge */ /* synthetic */ Modifier then(@NotNull Modifier modifier) {
        return super.then(modifier);
    }

    @NotNull
    public String toString() {
        return "PullToRefreshElement(isRefreshing=" + this.isRefreshing + ", onRefresh=" + this.onRefresh + ", enabled=" + this.enabled + ", state=" + ((Object) null) + ", threshold=" + ((Object) C42759h.m134766u(this.threshold)) + ')';
    }

    private PullToRefreshElement(boolean z14, Function0<Unit> function0, boolean z15, InterfaceC38516b interfaceC38516b, float f14) {
        this.isRefreshing = z14;
        this.onRefresh = function0;
        this.enabled = z15;
        this.threshold = f14;
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    @NotNull
    /* renamed from: create */
    public C38515a getNode() {
        return new C38515a(this.isRefreshing, this.onRefresh, this.enabled, null, this.threshold, null);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public void update(@NotNull C38515a node) {
        node.m115215U1(this.onRefresh);
        node.m115214T1(this.enabled);
        node.m115217W1(null);
        node.m115218X1(this.threshold);
        boolean isRefreshing = node.getIsRefreshing();
        boolean z14 = this.isRefreshing;
        if (isRefreshing != z14) {
            node.m115216V1(z14);
            node.m115220Z1();
        }
    }
}
