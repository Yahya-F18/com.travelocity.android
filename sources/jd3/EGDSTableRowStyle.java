package jd3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import jd3.EGDSTableAttributes;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSTableModels.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Ljd3/n;", "", "Ljd3/f$b;", "rowBackground", "<init>", "(Ljd3/f$b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljd3/f$b;", "()Ljd3/f$b;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: jd3.n, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSTableRowStyle {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final EGDSTableAttributes.b rowBackground;

    /* JADX WARN: Multi-variable type inference failed */
    public EGDSTableRowStyle() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final EGDSTableAttributes.b getRowBackground() {
        return this.rowBackground;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof EGDSTableRowStyle) && this.rowBackground == ((EGDSTableRowStyle) other).rowBackground;
    }

    public int hashCode() {
        return this.rowBackground.hashCode();
    }

    @NotNull
    public String toString() {
        return "EGDSTableRowStyle(rowBackground=" + this.rowBackground + ")";
    }

    public EGDSTableRowStyle(@NotNull EGDSTableAttributes.b rowBackground) {
        Intrinsics.checkNotNullParameter(rowBackground, "rowBackground");
        this.rowBackground = rowBackground;
    }

    public /* synthetic */ EGDSTableRowStyle(EGDSTableAttributes.b bVar, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? EGDSTableAttributes.b.f140093d : bVar);
    }
}
