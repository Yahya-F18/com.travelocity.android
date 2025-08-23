package com.expediagroup.egds.components.core.composables.flexbox;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.ParentDataModifier;
import androidx.compose.p019ui.platform.AbstractC3527s1;
import androidx.compose.p019ui.platform.C3523r1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p396l2.InterfaceC42755d;
import sa3.EGDSRowColumnParentData;

/* compiled from: EGDSFlexBox.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B0\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\n¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0012\u001a\u00020\u0011*\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u000fH\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0004\u0010\u001eR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001e\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001f"}, m122960d2 = {"Lcom/expediagroup/egds/components/core/composables/flexbox/EGDSFlexBoxLayoutFlexImpl;", "Landroidx/compose/ui/layout/ParentDataModifier;", "Landroidx/compose/ui/platform/s1;", "Ll2/h;", "basis", "", "growFactor", "Lkotlin/Function1;", "Landroidx/compose/ui/platform/r1;", "", "Lkotlin/ExtensionFunctionType;", "inspectorInfo", "<init>", "(FFLkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Ll2/d;", "", "parentData", "Lsa3/h;", "modifyParentData", "(Ll2/d;Ljava/lang/Object;)Lsa3/h;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "F", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes7.dex */
public final class EGDSFlexBoxLayoutFlexImpl extends AbstractC3527s1 implements ParentDataModifier {
    public static final int $stable = 0;
    private final float basis;
    private final float growFactor;

    public /* synthetic */ EGDSFlexBoxLayoutFlexImpl(float f14, float f15, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(f14, f15, function1);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        EGDSFlexBoxLayoutFlexImpl eGDSFlexBoxLayoutFlexImpl = other instanceof EGDSFlexBoxLayoutFlexImpl ? (EGDSFlexBoxLayoutFlexImpl) other : null;
        if (eGDSFlexBoxLayoutFlexImpl != null && this.growFactor != eGDSFlexBoxLayoutFlexImpl.growFactor) {
            float f14 = this.basis;
            if (!C42759h.m134764r(f14, f14)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (C42759h.m134765t(this.basis) * 31) + Float.hashCode(this.growFactor);
    }

    @Override // androidx.compose.p019ui.layout.ParentDataModifier, androidx.compose.ui.Modifier.Element, androidx.compose.p019ui.Modifier
    @NotNull
    public /* bridge */ /* synthetic */ Modifier then(@NotNull Modifier modifier) {
        return super.then(modifier);
    }

    @NotNull
    public String toString() {
        return "EGDSFlexBoxLayoutFlexImpl(basis=" + C42759h.m134766u(this.basis) + " growFactor=" + this.growFactor + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private EGDSFlexBoxLayoutFlexImpl(float f14, float f15, Function1<? super C3523r1, Unit> inspectorInfo) {
        super(inspectorInfo);
        Intrinsics.checkNotNullParameter(inspectorInfo, "inspectorInfo");
        this.basis = f14;
        this.growFactor = f15;
    }

    @Override // androidx.compose.p019ui.layout.ParentDataModifier
    @NotNull
    public EGDSRowColumnParentData modifyParentData(@NotNull InterfaceC42755d interfaceC42755d, Object obj) {
        Intrinsics.checkNotNullParameter(interfaceC42755d, "<this>");
        EGDSRowColumnParentData eGDSRowColumnParentData = obj instanceof EGDSRowColumnParentData ? (EGDSRowColumnParentData) obj : null;
        return eGDSRowColumnParentData == null ? new EGDSRowColumnParentData(this.growFactor, this.basis, null) : eGDSRowColumnParentData;
    }
}
