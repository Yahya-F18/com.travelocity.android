package jd3;

import ab3.C0436g;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p689w1.EnumC78664a;

/* compiled from: EGDSTableModels.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0080\b\u0018\u00002\u00020\u0001B=\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0018\u0010\u001eR#\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001c\u0010!R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\"\u001a\u0004\b\u001f\u0010#¨\u0006$"}, m122960d2 = {"Ljd3/r;", "", "Ljd3/e;", "stickyTableMetaData", "Ln0/i1;", "Lw1/a;", "headerToggleState", "Lab3/g;", "sortHelper", "Lkotlin/Function1;", "", "selectionCallBack", "<init>", "(Ljd3/e;Ln0/i1;Lab3/g;Lkotlin/jvm/functions/Function1;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljd3/e;", "d", "()Ljd3/e;", "b", "Ln0/i1;", "()Ln0/i1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "Lab3/g;", "()Lab3/g;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: jd3.r, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class HeaderCellDependencySource {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final C36522e stickyTableMetaData;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC53449i1<EnumC78664a> headerToggleState;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function1<EnumC78664a, Unit> selectionCallBack;

    /* JADX WARN: Multi-variable type inference failed */
    public HeaderCellDependencySource(C36522e c36522e, @NotNull InterfaceC53449i1<EnumC78664a> headerToggleState, C0436g c0436g, @NotNull Function1<? super EnumC78664a, Unit> selectionCallBack) {
        Intrinsics.checkNotNullParameter(headerToggleState, "headerToggleState");
        Intrinsics.checkNotNullParameter(selectionCallBack, "selectionCallBack");
        this.stickyTableMetaData = c36522e;
        this.headerToggleState = headerToggleState;
        this.selectionCallBack = selectionCallBack;
    }

    @NotNull
    /* renamed from: a */
    public final InterfaceC53449i1<EnumC78664a> m109159a() {
        return this.headerToggleState;
    }

    @NotNull
    /* renamed from: b */
    public final Function1<EnumC78664a, Unit> m109160b() {
        return this.selectionCallBack;
    }

    /* renamed from: c */
    public final C0436g m109161c() {
        return null;
    }

    /* renamed from: d, reason: from getter */
    public final C36522e getStickyTableMetaData() {
        return this.stickyTableMetaData;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HeaderCellDependencySource)) {
            return false;
        }
        HeaderCellDependencySource headerCellDependencySource = (HeaderCellDependencySource) other;
        return Intrinsics.m123810e(this.stickyTableMetaData, headerCellDependencySource.stickyTableMetaData) && Intrinsics.m123810e(this.headerToggleState, headerCellDependencySource.headerToggleState) && Intrinsics.m123810e(null, null) && Intrinsics.m123810e(this.selectionCallBack, headerCellDependencySource.selectionCallBack);
    }

    public int hashCode() {
        C36522e c36522e = this.stickyTableMetaData;
        return ((((c36522e == null ? 0 : c36522e.hashCode()) * 31) + this.headerToggleState.hashCode()) * 961) + this.selectionCallBack.hashCode();
    }

    @NotNull
    public String toString() {
        return "HeaderCellDependencySource(stickyTableMetaData=" + this.stickyTableMetaData + ", headerToggleState=" + this.headerToggleState + ", sortHelper=" + ((Object) null) + ", selectionCallBack=" + this.selectionCallBack + ")";
    }
}
