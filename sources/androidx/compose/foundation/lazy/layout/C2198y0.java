package androidx.compose.foundation.lazy.layout;

import androidx.compose.p019ui.Modifier;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p501p1.InterfaceC59283l1;

/* compiled from: LazyLayoutPrefetchState.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\u0006R\u001a\u0010\u0011\u001a\u00020\f8\u0016X\u0096D¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Landroidx/compose/foundation/lazy/layout/y0;", "Landroidx/compose/ui/Modifier$a;", "Lp1/l1;", "Landroidx/compose/foundation/lazy/layout/f0;", "prefetchState", "<init>", "(Landroidx/compose/foundation/lazy/layout/f0;)V", "d", "Landroidx/compose/foundation/lazy/layout/f0;", "H1", "()Landroidx/compose/foundation/lazy/layout/f0;", "J1", "", "e", "Ljava/lang/String;", "I1", "()Ljava/lang/String;", "traverseKey", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.lazy.layout.y0 */
/* loaded from: classes.dex */
public final class C2198y0 extends Modifier.AbstractC3066a implements InterfaceC59283l1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public C2160f0 prefetchState;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final String traverseKey = "androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode";

    public C2198y0(@NotNull C2160f0 c2160f0) {
        this.prefetchState = c2160f0;
    }

    @NotNull
    /* renamed from: H1, reason: from getter */
    public final C2160f0 getPrefetchState() {
        return this.prefetchState;
    }

    @Override // p501p1.InterfaceC59283l1
    @NotNull
    /* renamed from: I1, reason: from getter */
    public String getTraverseKey() {
        return this.traverseKey;
    }

    /* renamed from: J1 */
    public final void m8224J1(@NotNull C2160f0 c2160f0) {
        this.prefetchState = c2160f0;
    }
}
