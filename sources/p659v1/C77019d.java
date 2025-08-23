package p659v1;

import androidx.compose.p019ui.Modifier;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import p501p1.InterfaceC59268g1;

/* compiled from: SemanticsModifier.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B0\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\r\u001a\u00020\b*\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0005\u0010\u0012\"\u0004\b\u0016\u0010\u0014R3\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0012R\u0014\u0010 \u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0012¨\u0006!"}, m122960d2 = {"Lv1/d;", "Landroidx/compose/ui/Modifier$a;", "Lp1/g1;", "", "mergeDescendants", "isClearingSemantics", "Lkotlin/Function1;", "Lv1/w;", "", "Lkotlin/ExtensionFunctionType;", "properties", "<init>", "(ZZLkotlin/jvm/functions/Function1;)V", "applySemantics", "(Lv1/w;)V", "d", "Z", "getMergeDescendants", "()Z", "H1", "(Z)V", "e", "setClearingSemantics", PhoneLaunchActivity.TAG, "Lkotlin/jvm/functions/Function1;", "getProperties", "()Lkotlin/jvm/functions/Function1;", "I1", "(Lkotlin/jvm/functions/Function1;)V", "getShouldClearDescendantSemantics", "shouldClearDescendantSemantics", "getShouldMergeDescendantSemantics", "shouldMergeDescendantSemantics", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: v1.d */
/* loaded from: classes.dex */
public final class C77019d extends Modifier.AbstractC3066a implements InterfaceC59268g1 {

    /* renamed from: d, reason: from kotlin metadata */
    public boolean mergeDescendants;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean isClearingSemantics;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public Function1<? super InterfaceC77038w, Unit> properties;

    public C77019d(boolean z14, boolean z15, @NotNull Function1<? super InterfaceC77038w, Unit> function1) {
        this.mergeDescendants = z14;
        this.isClearingSemantics = z15;
        this.properties = function1;
    }

    /* renamed from: H1 */
    public final void m241411H1(boolean z14) {
        this.mergeDescendants = z14;
    }

    /* renamed from: I1 */
    public final void m241412I1(@NotNull Function1<? super InterfaceC77038w, Unit> function1) {
        this.properties = function1;
    }

    @Override // p501p1.InterfaceC59268g1
    public void applySemantics(@NotNull InterfaceC77038w interfaceC77038w) {
        this.properties.invoke(interfaceC77038w);
    }

    @Override // p501p1.InterfaceC59268g1
    /* renamed from: getShouldClearDescendantSemantics, reason: from getter */
    public boolean getIsClearingSemantics() {
        return this.isClearingSemantics;
    }

    @Override // p501p1.InterfaceC59268g1
    /* renamed from: getShouldMergeDescendantSemantics, reason: from getter */
    public boolean getMergeDescendants() {
        return this.mergeDescendants;
    }
}
