package dl2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceDetailsData.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R*\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR*\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001b\u0010\u0018\"\u0004\b\u001c\u0010\u001aR*\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0015\u0010\u0018\"\u0004\b\u001d\u0010\u001a¨\u0006\u001e"}, m122960d2 = {"Ldl2/h;", "", "", "", "disclaimerText", "disclaimerList", "Ldl2/c;", "disclaimerGrid", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "", "d", "()Z", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "setDisclaimerText", "(Ljava/util/List;)V", "b", "setDisclaimerList", "setDisclaimerGrid", "pricing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dl2.h, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class InformationPopover {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public List<String> disclaimerText;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public List<String> disclaimerList;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public List<DisclaimerGrid> disclaimerGrid;

    public InformationPopover() {
        this(null, null, null, 7, null);
    }

    /* renamed from: a */
    public final List<DisclaimerGrid> m65274a() {
        return this.disclaimerGrid;
    }

    /* renamed from: b */
    public final List<String> m65275b() {
        return this.disclaimerList;
    }

    /* renamed from: c */
    public final List<String> m65276c() {
        return this.disclaimerText;
    }

    /* renamed from: d */
    public final boolean m65277d() {
        List<String> list = this.disclaimerText;
        if (list != null && !list.isEmpty()) {
            return true;
        }
        List<String> list2 = this.disclaimerList;
        if (list2 != null && !list2.isEmpty()) {
            return true;
        }
        List<DisclaimerGrid> list3 = this.disclaimerGrid;
        return (list3 == null || list3.isEmpty()) ? false : true;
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
        List<String> list = this.disclaimerText;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.disclaimerList;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<DisclaimerGrid> list3 = this.disclaimerGrid;
        return iHashCode2 + (list3 != null ? list3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "InformationPopover(disclaimerText=" + this.disclaimerText + ", disclaimerList=" + this.disclaimerList + ", disclaimerGrid=" + this.disclaimerGrid + ")";
    }

    public InformationPopover(List<String> list, List<String> list2, List<DisclaimerGrid> list3) {
        this.disclaimerText = list;
        this.disclaimerList = list2;
        this.disclaimerGrid = list3;
    }

    public /* synthetic */ InformationPopover(List list, List list2, List list3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : list, (i14 & 2) != 0 ? null : list2, (i14 & 4) != 0 ? null : list3);
    }
}
