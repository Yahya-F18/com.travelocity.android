package r52;

import cd3.EnumC7989c;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsDialogData.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b!\u0010#\u001a\u0004\b\u0018\u0010$R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u001a\u0010%\u001a\u0004\b\u001f\u0010&¨\u0006'"}, m122960d2 = {"Lr52/d;", "", "", "shouldShowDivider", "Lr52/b;", "dialogFooterData", "Lcd3/c;", "sheetSize", "", "Lr52/e;", "contentList", "Lr52/f;", "flightsDialogAnalytics", "<init>", "(ZLr52/b;Lcd3/c;Ljava/util/List;Lr52/f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "e", "()Z", "b", "Lr52/b;", "()Lr52/b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lcd3/c;", "d", "()Lcd3/c;", "Ljava/util/List;", "()Ljava/util/List;", "Lr52/f;", "()Lr52/f;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: r52.d, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FlightsActionDialogContent {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean shouldShowDivider;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final DialogFooterData dialogFooterData;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC7989c sheetSize;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<FlightsActionDialogContentData> contentList;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final FlightsDialogAnalytics flightsDialogAnalytics;

    public FlightsActionDialogContent(boolean z14, @NotNull DialogFooterData dialogFooterData, @NotNull EnumC7989c sheetSize, @NotNull List<FlightsActionDialogContentData> contentList, @NotNull FlightsDialogAnalytics flightsDialogAnalytics) {
        Intrinsics.checkNotNullParameter(dialogFooterData, "dialogFooterData");
        Intrinsics.checkNotNullParameter(sheetSize, "sheetSize");
        Intrinsics.checkNotNullParameter(contentList, "contentList");
        Intrinsics.checkNotNullParameter(flightsDialogAnalytics, "flightsDialogAnalytics");
        this.shouldShowDivider = z14;
        this.dialogFooterData = dialogFooterData;
        this.sheetSize = sheetSize;
        this.contentList = contentList;
        this.flightsDialogAnalytics = flightsDialogAnalytics;
    }

    @NotNull
    /* renamed from: a */
    public final List<FlightsActionDialogContentData> m198262a() {
        return this.contentList;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final DialogFooterData getDialogFooterData() {
        return this.dialogFooterData;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final FlightsDialogAnalytics getFlightsDialogAnalytics() {
        return this.flightsDialogAnalytics;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final EnumC7989c getSheetSize() {
        return this.sheetSize;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getShouldShowDivider() {
        return this.shouldShowDivider;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsActionDialogContent)) {
            return false;
        }
        FlightsActionDialogContent flightsActionDialogContent = (FlightsActionDialogContent) other;
        return this.shouldShowDivider == flightsActionDialogContent.shouldShowDivider && Intrinsics.m123810e(this.dialogFooterData, flightsActionDialogContent.dialogFooterData) && this.sheetSize == flightsActionDialogContent.sheetSize && Intrinsics.m123810e(this.contentList, flightsActionDialogContent.contentList) && Intrinsics.m123810e(this.flightsDialogAnalytics, flightsActionDialogContent.flightsDialogAnalytics);
    }

    public int hashCode() {
        return (((((((Boolean.hashCode(this.shouldShowDivider) * 31) + this.dialogFooterData.hashCode()) * 31) + this.sheetSize.hashCode()) * 31) + this.contentList.hashCode()) * 31) + this.flightsDialogAnalytics.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsActionDialogContent(shouldShowDivider=" + this.shouldShowDivider + ", dialogFooterData=" + this.dialogFooterData + ", sheetSize=" + this.sheetSize + ", contentList=" + this.contentList + ", flightsDialogAnalytics=" + this.flightsDialogAnalytics + ")";
    }

    public /* synthetic */ FlightsActionDialogContent(boolean z14, DialogFooterData dialogFooterData, EnumC7989c enumC7989c, List list, FlightsDialogAnalytics flightsDialogAnalytics, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? false : z14, dialogFooterData, (i14 & 4) != 0 ? EnumC7989c.f41016f : enumC7989c, list, flightsDialogAnalytics);
    }
}
