package bz1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TCEModels.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u0015\u0010\u001f¨\u0006 "}, m122960d2 = {"Lbz1/f;", "", "", "monthPickerTitle", "", "Lbz1/a0;", "monthList", "selectedMonth", "Lbz1/d;", "actionButtonSection", "<init>", "(Ljava/lang/String;Ljava/util/List;Lbz1/a0;Lbz1/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Ljava/util/List;", "()Ljava/util/List;", "Lbz1/a0;", "d", "()Lbz1/a0;", "Lbz1/d;", "()Lbz1/d;", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bz1.f, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class TCECalendarContentData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String monthPickerTitle;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<TCEMonth> monthList;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final TCEMonth selectedMonth;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final TCEButton actionButtonSection;

    public TCECalendarContentData(@NotNull String monthPickerTitle, @NotNull List<TCEMonth> monthList, TCEMonth tCEMonth, TCEButton tCEButton) {
        Intrinsics.checkNotNullParameter(monthPickerTitle, "monthPickerTitle");
        Intrinsics.checkNotNullParameter(monthList, "monthList");
        this.monthPickerTitle = monthPickerTitle;
        this.monthList = monthList;
        this.selectedMonth = tCEMonth;
        this.actionButtonSection = tCEButton;
    }

    /* renamed from: a, reason: from getter */
    public final TCEButton getActionButtonSection() {
        return this.actionButtonSection;
    }

    @NotNull
    /* renamed from: b */
    public final List<TCEMonth> m30599b() {
        return this.monthList;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getMonthPickerTitle() {
        return this.monthPickerTitle;
    }

    /* renamed from: d, reason: from getter */
    public final TCEMonth getSelectedMonth() {
        return this.selectedMonth;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TCECalendarContentData)) {
            return false;
        }
        TCECalendarContentData tCECalendarContentData = (TCECalendarContentData) other;
        return Intrinsics.m123810e(this.monthPickerTitle, tCECalendarContentData.monthPickerTitle) && Intrinsics.m123810e(this.monthList, tCECalendarContentData.monthList) && Intrinsics.m123810e(this.selectedMonth, tCECalendarContentData.selectedMonth) && Intrinsics.m123810e(this.actionButtonSection, tCECalendarContentData.actionButtonSection);
    }

    public int hashCode() {
        int iHashCode = ((this.monthPickerTitle.hashCode() * 31) + this.monthList.hashCode()) * 31;
        TCEMonth tCEMonth = this.selectedMonth;
        int iHashCode2 = (iHashCode + (tCEMonth == null ? 0 : tCEMonth.hashCode())) * 31;
        TCEButton tCEButton = this.actionButtonSection;
        return iHashCode2 + (tCEButton != null ? tCEButton.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TCECalendarContentData(monthPickerTitle=" + this.monthPickerTitle + ", monthList=" + this.monthList + ", selectedMonth=" + this.selectedMonth + ", actionButtonSection=" + this.actionButtonSection + ")";
    }
}
