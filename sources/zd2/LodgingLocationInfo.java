package zd2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p497oy.LocationInfo;

/* compiled from: LodgingLocationInfo.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lzd2/a;", "", "Loy/q0$a;", "primaryText", "", "", "subtext", "<init>", "(Loy/q0$a;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Loy/q0$a;", "()Loy/q0$a;", "b", "Ljava/util/List;", "()Ljava/util/List;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zd2.a, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class LodgingLocationInfo {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final LocationInfo.PrimaryText primaryText;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final List<String> subtext;

    public LodgingLocationInfo(LocationInfo.PrimaryText primaryText, List<String> list) {
        this.primaryText = primaryText;
        this.subtext = list;
    }

    /* renamed from: a, reason: from getter */
    public final LocationInfo.PrimaryText getPrimaryText() {
        return this.primaryText;
    }

    /* renamed from: b */
    public final List<String> m273452b() {
        return this.subtext;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LodgingLocationInfo)) {
            return false;
        }
        LodgingLocationInfo lodgingLocationInfo = (LodgingLocationInfo) other;
        return Intrinsics.m123810e(this.primaryText, lodgingLocationInfo.primaryText) && Intrinsics.m123810e(this.subtext, lodgingLocationInfo.subtext);
    }

    public int hashCode() {
        LocationInfo.PrimaryText primaryText = this.primaryText;
        int iHashCode = (primaryText == null ? 0 : primaryText.hashCode()) * 31;
        List<String> list = this.subtext;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LodgingLocationInfo(primaryText=" + this.primaryText + ", subtext=" + this.subtext + ")";
    }
}
