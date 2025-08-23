package androidx.compose.foundation;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.DrawModifier;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p226f1.InterfaceC26241c;

/* compiled from: Indication.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Landroidx/compose/foundation/IndicationModifier;", "Landroidx/compose/ui/draw/DrawModifier;", "Landroidx/compose/foundation/m0;", "indicationInstance", "<init>", "(Landroidx/compose/foundation/m0;)V", "Lf1/c;", "", "draw", "(Lf1/c;)V", "Landroidx/compose/foundation/m0;", "getIndicationInstance", "()Landroidx/compose/foundation/m0;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes.dex */
final class IndicationModifier implements DrawModifier {

    @NotNull
    private final InterfaceC2256m0 indicationInstance;

    public IndicationModifier(@NotNull InterfaceC2256m0 interfaceC2256m0) {
        this.indicationInstance = interfaceC2256m0;
    }

    @Override // androidx.compose.p019ui.draw.DrawModifier
    public void draw(@NotNull InterfaceC26241c interfaceC26241c) {
        this.indicationInstance.mo8461a(interfaceC26241c);
    }

    @NotNull
    public final InterfaceC2256m0 getIndicationInstance() {
        return this.indicationInstance;
    }

    @Override // androidx.compose.p019ui.draw.DrawModifier, androidx.compose.ui.Modifier.Element, androidx.compose.p019ui.Modifier
    @NotNull
    public /* bridge */ /* synthetic */ Modifier then(@NotNull Modifier modifier) {
        return super.then(modifier);
    }
}
