package uc3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSListAttributes.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Luc3/a;", "", "Luc3/i;", "listSize", "Luc3/j;", "listStyle", "<init>", "(Luc3/i;Luc3/j;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Luc3/i;", "()Luc3/i;", "b", "Luc3/j;", "()Luc3/j;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: uc3.a, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSListAttributes {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC75457i listSize;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC75458j listStyle;

    public EGDSListAttributes(@NotNull AbstractC75457i listSize, @NotNull AbstractC75458j listStyle) {
        Intrinsics.checkNotNullParameter(listSize, "listSize");
        Intrinsics.checkNotNullParameter(listStyle, "listStyle");
        this.listSize = listSize;
        this.listStyle = listStyle;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final AbstractC75457i getListSize() {
        return this.listSize;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final AbstractC75458j getListStyle() {
        return this.listStyle;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSListAttributes)) {
            return false;
        }
        EGDSListAttributes eGDSListAttributes = (EGDSListAttributes) other;
        return Intrinsics.m123810e(this.listSize, eGDSListAttributes.listSize) && Intrinsics.m123810e(this.listStyle, eGDSListAttributes.listStyle);
    }

    public int hashCode() {
        return (this.listSize.hashCode() * 31) + this.listStyle.hashCode();
    }

    @NotNull
    public String toString() {
        return "EGDSListAttributes(listSize=" + this.listSize + ", listStyle=" + this.listStyle + ")";
    }
}
