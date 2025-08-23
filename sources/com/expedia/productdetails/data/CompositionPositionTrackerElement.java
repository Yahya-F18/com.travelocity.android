package com.expedia.productdetails.data;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.node.ModifierNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ComponentPositionProvider.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\u0002H\u0016J\u0013\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0096\u0002J\b\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/productdetails/data/CompositionPositionTrackerElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Lcom/expedia/productdetails/data/CompositionPositionTracker;", "componentIdentifier", "", "<init>", "(Ljava/lang/String;)V", "create", "equals", "", "other", "", "hashCode", "", "update", "", "node", "product-details_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class CompositionPositionTrackerElement extends ModifierNodeElement<CompositionPositionTracker> {
    public static final int $stable = 0;

    @NotNull
    private final String componentIdentifier;

    public CompositionPositionTrackerElement(@NotNull String componentIdentifier) {
        Intrinsics.checkNotNullParameter(componentIdentifier, "componentIdentifier");
        this.componentIdentifier = componentIdentifier;
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other instanceof CompositionPositionTrackerElement) {
            return Intrinsics.m123810e(this.componentIdentifier, ((CompositionPositionTrackerElement) other).componentIdentifier);
        }
        return false;
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public int hashCode() {
        return this.componentIdentifier.hashCode();
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.p019ui.Modifier
    @NotNull
    public /* bridge */ /* synthetic */ Modifier then(@NotNull Modifier modifier) {
        return super.then(modifier);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    @NotNull
    /* renamed from: create */
    public CompositionPositionTracker getNode() {
        return new CompositionPositionTracker(this.componentIdentifier);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public void update(@NotNull CompositionPositionTracker node) {
        Intrinsics.checkNotNullParameter(node, "node");
        node.setComponentIdentifier(this.componentIdentifier);
    }
}
