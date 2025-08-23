package p659v1;

import androidx.compose.p019ui.node.LayoutNode;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: SemanticsOwner.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0011\u0010\u000e\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\b\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lv1/p;", "", "Landroidx/compose/ui/node/LayoutNode;", "rootNode", "Lv1/f;", "outerSemanticsNode", "<init>", "(Landroidx/compose/ui/node/LayoutNode;Lv1/f;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/ui/node/LayoutNode;", "b", "Lv1/f;", "Lv1/n;", "()Lv1/n;", "unmergedRootSemanticsNode", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: v1.p */
/* loaded from: classes.dex */
public final class C77031p {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final LayoutNode rootNode;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C77021f outerSemanticsNode;

    public C77031p(@NotNull LayoutNode layoutNode, @NotNull C77021f c77021f) {
        this.rootNode = layoutNode;
        this.outerSemanticsNode = c77021f;
    }

    @NotNull
    /* renamed from: a */
    public final C77029n m241541a() {
        return new C77029n(this.outerSemanticsNode, false, this.rootNode, new C77026k());
    }
}
