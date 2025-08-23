package xk2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceDetailsData.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000b\"\u0004\b\u0016\u0010\u0017R*\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a\"\u0004\b\u001b\u0010\u001cR*\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a\"\u0004\b\u001d\u0010\u001c¨\u0006\u001e"}, m122960d2 = {"Lxk2/f;", "", "", "disclaimerText", "", "disclaimerList", "Lxk2/a;", "disclaimerGrid", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "setDisclaimerText", "(Ljava/lang/String;)V", "b", "Ljava/util/List;", "()Ljava/util/List;", "setDisclaimerList", "(Ljava/util/List;)V", "setDisclaimerGrid", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xk2.f, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class InformationPopover {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public String disclaimerText;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public List<String> disclaimerList;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public List<DisclaimerGrid> disclaimerGrid;

    public InformationPopover() {
        this(null, null, null, 7, null);
    }

    /* renamed from: a */
    public final List<DisclaimerGrid> m262380a() {
        return this.disclaimerGrid;
    }

    /* renamed from: b */
    public final List<String> m262381b() {
        return this.disclaimerList;
    }

    /* renamed from: c, reason: from getter */
    public final String getDisclaimerText() {
        return this.disclaimerText;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InformationPopover)) {
            return false;
        }
        InformationPopover informationPopover = (InformationPopover) other;
        return Intrinsics.m123810e(this.disclaimerText, informationPopover.disclaimerText) && Intrinsics.m123810e(this.disclaimerList, informationPopover.disclaimerList) && Intrinsics.m123810e(this.disclaimerGrid, informationPopover.disclaimerGrid);
    }

    public int hashCode() {
        String str = this.disclaimerText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.disclaimerList;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<DisclaimerGrid> list2 = this.disclaimerGrid;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "InformationPopover(disclaimerText=" + this.disclaimerText + ", disclaimerList=" + this.disclaimerList + ", disclaimerGrid=" + this.disclaimerGrid + ")";
    }

    public InformationPopover(String str, List<String> list, List<DisclaimerGrid> list2) {
        this.disclaimerText = str;
        this.disclaimerList = list;
        this.disclaimerGrid = list2;
    }

    public /* synthetic */ InformationPopover(String str, List list, List list2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : list, (i14 & 4) != 0 ? null : list2);
    }
}
