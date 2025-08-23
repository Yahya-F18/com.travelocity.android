package com.p063eg.shareduicore.analytics.performance;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.node.ModifierNodeElement;
import androidx.compose.p019ui.platform.C3523r1;
import bk0.ViewMetadata;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import lz2.C45699a;
import org.jetbrains.annotations.NotNull;

/* compiled from: ComponentTrackedElement.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\t\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0012\u001a\u00020\u000e*\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J.\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0017J\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020\u00072\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010$\u001a\u0004\b%\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010&\u001a\u0004\b'\u0010\u0017R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010(\u001a\u0004\b\b\u0010\u0019¨\u0006)"}, m122960d2 = {"Lcom/eg/shareduicore/analytics/performance/ComponentTrackedElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Llz2/a;", "Lbk0/d;", "viewMetaData", "", "componentId", "", "isTracked", "<init>", "(Lbk0/d;Ljava/lang/String;Z)V", "create", "()Llz2/a;", "node", "", "update", "(Llz2/a;)V", "Landroidx/compose/ui/platform/r1;", "inspectableProperties", "(Landroidx/compose/ui/platform/r1;)V", "component1", "()Lbk0/d;", "component2", "()Ljava/lang/String;", "component3", "()Z", "copy", "(Lbk0/d;Ljava/lang/String;Z)Lcom/eg/shareduicore/analytics/performance/ComponentTrackedElement;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lbk0/d;", "getViewMetaData", "Ljava/lang/String;", "getComponentId", "Z", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class ComponentTrackedElement extends ModifierNodeElement<C45699a> {
    public static final int $stable = 0;

    @NotNull
    private final String componentId;
    private final boolean isTracked;

    @NotNull
    private final ViewMetadata viewMetaData;

    public ComponentTrackedElement(@NotNull ViewMetadata viewMetaData, @NotNull String componentId, boolean z14) {
        Intrinsics.checkNotNullParameter(viewMetaData, "viewMetaData");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        this.viewMetaData = viewMetaData;
        this.componentId = componentId;
        this.isTracked = z14;
    }

    public static /* synthetic */ ComponentTrackedElement copy$default(ComponentTrackedElement componentTrackedElement, ViewMetadata viewMetadata, String str, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            viewMetadata = componentTrackedElement.viewMetaData;
        }
        if ((i14 & 2) != 0) {
            str = componentTrackedElement.componentId;
        }
        if ((i14 & 4) != 0) {
            z14 = componentTrackedElement.isTracked;
        }
        return componentTrackedElement.copy(viewMetadata, str, z14);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final ViewMetadata getViewMetaData() {
        return this.viewMetaData;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getComponentId() {
        return this.componentId;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getIsTracked() {
        return this.isTracked;
    }

    @NotNull
    public final ComponentTrackedElement copy(@NotNull ViewMetadata viewMetaData, @NotNull String componentId, boolean isTracked) {
        Intrinsics.checkNotNullParameter(viewMetaData, "viewMetaData");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        return new ComponentTrackedElement(viewMetaData, componentId, isTracked);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ComponentTrackedElement)) {
            return false;
        }
        ComponentTrackedElement componentTrackedElement = (ComponentTrackedElement) other;
        return Intrinsics.m123810e(this.viewMetaData, componentTrackedElement.viewMetaData) && Intrinsics.m123810e(this.componentId, componentTrackedElement.componentId) && this.isTracked == componentTrackedElement.isTracked;
    }

    @NotNull
    public final String getComponentId() {
        return this.componentId;
    }

    @NotNull
    public final ViewMetadata getViewMetaData() {
        return this.viewMetaData;
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public int hashCode() {
        return (((this.viewMetaData.hashCode() * 31) + this.componentId.hashCode()) * 31) + Boolean.hashCode(this.isTracked);
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public void inspectableProperties(@NotNull C3523r1 c3523r1) {
        Intrinsics.checkNotNullParameter(c3523r1, "<this>");
        c3523r1.m15214d("trackComponent");
    }

    public final boolean isTracked() {
        return this.isTracked;
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement, androidx.compose.ui.Modifier.Element, androidx.compose.p019ui.Modifier
    @NotNull
    public /* bridge */ /* synthetic */ Modifier then(@NotNull Modifier modifier) {
        return super.then(modifier);
    }

    @NotNull
    public String toString() {
        return "ComponentTrackedElement(viewMetaData=" + this.viewMetaData + ", componentId=" + this.componentId + ", isTracked=" + this.isTracked + ")";
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    public void update(@NotNull C45699a node) {
        Intrinsics.checkNotNullParameter(node, "node");
    }

    @Override // androidx.compose.p019ui.node.ModifierNodeElement
    @NotNull
    /* renamed from: create */
    public C45699a getNode() {
        return new C45699a(this.viewMetaData, this.componentId, this.isTracked);
    }
}
