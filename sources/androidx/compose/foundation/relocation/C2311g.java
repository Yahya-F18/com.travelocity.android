package androidx.compose.foundation.relocation;

import androidx.compose.p019ui.Modifier;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: BringIntoViewRequester.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\u0005J\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\bR\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001a\u0010\u0013\u001a\u00020\u000e8\u0016X\u0096D¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m122960d2 = {"Landroidx/compose/foundation/relocation/g;", "Landroidx/compose/ui/Modifier$a;", "Landroidx/compose/foundation/relocation/b;", "requester", "<init>", "(Landroidx/compose/foundation/relocation/b;)V", "", "onAttach", "()V", "I1", "onDetach", "H1", "d", "Landroidx/compose/foundation/relocation/b;", "", "e", "Z", "getShouldAutoInvalidate", "()Z", "shouldAutoInvalidate", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.relocation.g */
/* loaded from: classes.dex */
public final class C2311g extends Modifier.AbstractC3066a {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public InterfaceC2306b requester;

    /* renamed from: e, reason: from kotlin metadata */
    public final boolean shouldAutoInvalidate;

    public C2311g(@NotNull InterfaceC2306b interfaceC2306b) {
        this.requester = interfaceC2306b;
    }

    /* renamed from: H1 */
    public final void m8657H1() {
        InterfaceC2306b interfaceC2306b = this.requester;
        if (interfaceC2306b instanceof C2307c) {
            Intrinsics.m123813h(interfaceC2306b, "null cannot be cast to non-null type androidx.compose.foundation.relocation.BringIntoViewRequesterImpl");
            ((C2307c) interfaceC2306b).m8648c().m185085w(this);
        }
    }

    /* renamed from: I1 */
    public final void m8658I1(@NotNull InterfaceC2306b requester) {
        m8657H1();
        if (requester instanceof C2307c) {
            ((C2307c) requester).m8648c().m185067c(this);
        }
        this.requester = requester;
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public boolean getShouldAutoInvalidate() {
        return this.shouldAutoInvalidate;
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public void onAttach() {
        m8658I1(this.requester);
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public void onDetach() {
        m8657H1();
    }
}
