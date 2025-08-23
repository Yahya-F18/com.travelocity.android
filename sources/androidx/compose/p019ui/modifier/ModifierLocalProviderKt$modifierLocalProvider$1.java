package androidx.compose.p019ui.modifier;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AbstractC3527s1;
import androidx.compose.p019ui.platform.C3523r1;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import kotlin.C53493s2;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: ModifierLocalProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u00012\u00020\u0002R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\f\u001a\u00028\u00008VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m122960d2 = {"androidx/compose/ui/modifier/ModifierLocalProviderKt$modifierLocalProvider$1", "Landroidx/compose/ui/modifier/ModifierLocalProvider;", "Landroidx/compose/ui/platform/s1;", "Landroidx/compose/ui/modifier/j;", Element.JSON_PROPERTY_KEY, "Landroidx/compose/ui/modifier/j;", "getKey", "()Landroidx/compose/ui/modifier/j;", "value$delegate", "Ln0/d3;", "getValue", "()Ljava/lang/Object;", "value", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes.dex */
public final class ModifierLocalProviderKt$modifierLocalProvider$1 extends AbstractC3527s1 implements ModifierLocalProvider<Object> {

    @NotNull
    private final C3365j<Object> key;

    /* renamed from: value$delegate, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC53426d3 value;

    public ModifierLocalProviderKt$modifierLocalProvider$1(C3365j<Object> c3365j, Function0<Object> function0, Function1<? super C3523r1, Unit> function1) {
        super(function1);
        this.key = c3365j;
        this.value = C53493s2.m167617d(function0);
    }

    @Override // androidx.compose.p019ui.modifier.ModifierLocalProvider
    @NotNull
    public C3365j<Object> getKey() {
        return this.key;
    }

    @Override // androidx.compose.p019ui.modifier.ModifierLocalProvider
    public Object getValue() {
        return this.value.getValue();
    }

    @Override // androidx.compose.p019ui.modifier.ModifierLocalProvider, androidx.compose.ui.Modifier.Element, androidx.compose.p019ui.Modifier
    @NotNull
    public /* bridge */ /* synthetic */ Modifier then(@NotNull Modifier modifier) {
        return super.then(modifier);
    }
}
