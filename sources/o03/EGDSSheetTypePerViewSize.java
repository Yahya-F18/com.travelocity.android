package o03;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import x03.EnumC81265a0;
import x03.EnumC81275c0;

/* compiled from: EGDSSheetTypePerViewSize.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lo03/h0;", "Lma/m0;", "Lx03/a0;", "sheetType", "Lx03/c0;", "viewSize", "<init>", "(Lx03/a0;Lx03/c0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lx03/a0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lx03/a0;", "e", "Lx03/c0;", "b", "()Lx03/c0;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: o03.h0, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class EGDSSheetTypePerViewSize implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final EnumC81265a0 sheetType;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final EnumC81275c0 viewSize;

    public EGDSSheetTypePerViewSize(EnumC81265a0 enumC81265a0, EnumC81275c0 enumC81275c0) {
        this.sheetType = enumC81265a0;
        this.viewSize = enumC81275c0;
    }

    /* renamed from: a, reason: from getter */
    public final EnumC81265a0 getSheetType() {
        return this.sheetType;
    }

    /* renamed from: b, reason: from getter */
    public final EnumC81275c0 getViewSize() {
        return this.viewSize;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSSheetTypePerViewSize)) {
            return false;
        }
        EGDSSheetTypePerViewSize eGDSSheetTypePerViewSize = (EGDSSheetTypePerViewSize) other;
        return this.sheetType == eGDSSheetTypePerViewSize.sheetType && this.viewSize == eGDSSheetTypePerViewSize.viewSize;
    }

    public int hashCode() {
        EnumC81265a0 enumC81265a0 = this.sheetType;
        int iHashCode = (enumC81265a0 == null ? 0 : enumC81265a0.hashCode()) * 31;
        EnumC81275c0 enumC81275c0 = this.viewSize;
        return iHashCode + (enumC81275c0 != null ? enumC81275c0.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EGDSSheetTypePerViewSize(sheetType=" + this.sheetType + ", viewSize=" + this.viewSize + ")";
    }
}
