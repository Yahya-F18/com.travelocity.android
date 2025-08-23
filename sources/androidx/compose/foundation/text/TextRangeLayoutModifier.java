package androidx.compose.foundation.text;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.ParentDataModifier;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p396l2.InterfaceC42755d;

/* compiled from: TextLinkScope.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\u0000*\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Landroidx/compose/foundation/text/TextRangeLayoutModifier;", "Landroidx/compose/ui/layout/ParentDataModifier;", "Landroidx/compose/foundation/text/f1;", "measurePolicy", "<init>", "(Landroidx/compose/foundation/text/f1;)V", "Ll2/d;", "", "parentData", "modifyParentData", "(Ll2/d;Ljava/lang/Object;)Landroidx/compose/foundation/text/TextRangeLayoutModifier;", "Landroidx/compose/foundation/text/f1;", "getMeasurePolicy", "()Landroidx/compose/foundation/text/f1;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes.dex */
public final class TextRangeLayoutModifier implements ParentDataModifier {
    public static final int $stable = 0;

    @NotNull
    private final InterfaceC2381f1 measurePolicy;

    public TextRangeLayoutModifier(@NotNull InterfaceC2381f1 interfaceC2381f1) {
        this.measurePolicy = interfaceC2381f1;
    }

    @NotNull
    public final InterfaceC2381f1 getMeasurePolicy() {
        return this.measurePolicy;
    }

    @Override // androidx.compose.p019ui.layout.ParentDataModifier, androidx.compose.ui.Modifier.Element, androidx.compose.p019ui.Modifier
    @NotNull
    public /* bridge */ /* synthetic */ Modifier then(@NotNull Modifier modifier) {
        return super.then(modifier);
    }

    @Override // androidx.compose.p019ui.layout.ParentDataModifier
    @NotNull
    public TextRangeLayoutModifier modifyParentData(@NotNull InterfaceC42755d interfaceC42755d, Object obj) {
        return this;
    }
}
