package androidx.compose.foundation.layout;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.modifier.C3365j;
import androidx.compose.p019ui.modifier.InterfaceC3364i;
import androidx.compose.p019ui.modifier.ModifierLocalConsumer;
import androidx.compose.p019ui.modifier.ModifierLocalProvider;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: WindowInsetsPadding.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b3\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\t\b\u0004¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rR+\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00038B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0012\u0082\u0001\u0002\u001c\u001d¨\u0006\u001e"}, m122960d2 = {"Landroidx/compose/foundation/layout/InsetsConsumingModifier;", "Landroidx/compose/ui/modifier/ModifierLocalConsumer;", "Landroidx/compose/ui/modifier/ModifierLocalProvider;", "Landroidx/compose/foundation/layout/y1;", "<init>", "()V", "modifierLocalInsets", "calculateInsets", "(Landroidx/compose/foundation/layout/y1;)Landroidx/compose/foundation/layout/y1;", "Landroidx/compose/ui/modifier/i;", "scope", "", "onModifierLocalsUpdated", "(Landroidx/compose/ui/modifier/i;)V", "<set-?>", "consumedInsets$delegate", "Ln0/i1;", "getConsumedInsets", "()Landroidx/compose/foundation/layout/y1;", "setConsumedInsets", "(Landroidx/compose/foundation/layout/y1;)V", "consumedInsets", "Landroidx/compose/ui/modifier/j;", "getKey", "()Landroidx/compose/ui/modifier/j;", Element.JSON_PROPERTY_KEY, "getValue", "value", "Landroidx/compose/foundation/layout/PaddingValuesConsumingModifier;", "Landroidx/compose/foundation/layout/UnionInsetsConsumingModifier;", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes.dex */
abstract class InsetsConsumingModifier implements ModifierLocalConsumer, ModifierLocalProvider<InterfaceC2064y1> {

    /* renamed from: consumedInsets$delegate, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC53449i1 consumedInsets;

    public /* synthetic */ InsetsConsumingModifier(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private final InterfaceC2064y1 getConsumedInsets() {
        return (InterfaceC2064y1) this.consumedInsets.getValue();
    }

    private final void setConsumedInsets(InterfaceC2064y1 interfaceC2064y1) {
        this.consumedInsets.setValue(interfaceC2064y1);
    }

    @NotNull
    public abstract InterfaceC2064y1 calculateInsets(@NotNull InterfaceC2064y1 modifierLocalInsets);

    @Override // androidx.compose.p019ui.modifier.ModifierLocalProvider
    @NotNull
    public C3365j<InterfaceC2064y1> getKey() {
        return C1991b2.m7285b();
    }

    @Override // androidx.compose.p019ui.modifier.ModifierLocalConsumer
    public void onModifierLocalsUpdated(@NotNull InterfaceC3364i scope) {
        setConsumedInsets(calculateInsets((InterfaceC2064y1) scope.mo14181a(C1991b2.m7285b())));
    }

    @Override // androidx.compose.p019ui.modifier.ModifierLocalConsumer, androidx.compose.ui.Modifier.Element, androidx.compose.p019ui.Modifier
    @NotNull
    public /* bridge */ /* synthetic */ Modifier then(@NotNull Modifier modifier) {
        return super.then(modifier);
    }

    private InsetsConsumingModifier() {
        this.consumedInsets = C53513x2.m167685f(C1987a2.m7252a(0, 0, 0, 0), null, 2, null);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.p019ui.modifier.ModifierLocalProvider
    @NotNull
    public InterfaceC2064y1 getValue() {
        return getConsumedInsets();
    }
}
