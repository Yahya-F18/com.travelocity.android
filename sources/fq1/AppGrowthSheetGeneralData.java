package fq1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import nr1.AnalyticsStreamEvent;
import org.jetbrains.annotations.NotNull;
import p20.EgdsAppGrowthSheet;

/* compiled from: AppGrowthSheetData.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u0017\u0010 R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u001e\u0010#R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b$\u0010\"\u001a\u0004\b\u001a\u0010#¨\u0006%"}, m122960d2 = {"Lfq1/f;", "", "", "type", "", "Lp20/c0$d;", "sheetTypes", "Lfq1/c;", OTUXParamsKeys.OT_UX_CLOSE_BUTTON, "Lnr1/a;", "onCloseAnalyticsWithPayload", "impressionAnalyticsWithPayload", "<init>", "(Ljava/lang/String;Ljava/util/List;Lfq1/c;Lnr1/a;Lnr1/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getType", "b", "Ljava/util/List;", "getSheetTypes", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lfq1/c;", "()Lfq1/c;", "d", "Lnr1/a;", "()Lnr1/a;", "e", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fq1.f, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class AppGrowthSheetGeneralData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String type;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final List<EgdsAppGrowthSheet.SheetType> sheetTypes;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final AppGrowthSheetButton closeButton;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final AnalyticsStreamEvent onCloseAnalyticsWithPayload;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final AnalyticsStreamEvent impressionAnalyticsWithPayload;

    public AppGrowthSheetGeneralData(String str, List<EgdsAppGrowthSheet.SheetType> list, AppGrowthSheetButton appGrowthSheetButton, AnalyticsStreamEvent analyticsStreamEvent, AnalyticsStreamEvent analyticsStreamEvent2) {
        this.type = str;
        this.sheetTypes = list;
        this.closeButton = appGrowthSheetButton;
        this.onCloseAnalyticsWithPayload = analyticsStreamEvent;
        this.impressionAnalyticsWithPayload = analyticsStreamEvent2;
    }

    /* renamed from: a, reason: from getter */
    public final AppGrowthSheetButton getCloseButton() {
        return this.closeButton;
    }

    /* renamed from: b, reason: from getter */
    public final AnalyticsStreamEvent getImpressionAnalyticsWithPayload() {
        return this.impressionAnalyticsWithPayload;
    }

    /* renamed from: c, reason: from getter */
    public final AnalyticsStreamEvent getOnCloseAnalyticsWithPayload() {
        return this.onCloseAnalyticsWithPayload;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppGrowthSheetGeneralData)) {
            return false;
        }
        AppGrowthSheetGeneralData appGrowthSheetGeneralData = (AppGrowthSheetGeneralData) other;
        return Intrinsics.m123810e(this.type, appGrowthSheetGeneralData.type) && Intrinsics.m123810e(this.sheetTypes, appGrowthSheetGeneralData.sheetTypes) && Intrinsics.m123810e(this.closeButton, appGrowthSheetGeneralData.closeButton) && Intrinsics.m123810e(this.onCloseAnalyticsWithPayload, appGrowthSheetGeneralData.onCloseAnalyticsWithPayload) && Intrinsics.m123810e(this.impressionAnalyticsWithPayload, appGrowthSheetGeneralData.impressionAnalyticsWithPayload);
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<EgdsAppGrowthSheet.SheetType> list = this.sheetTypes;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        AppGrowthSheetButton appGrowthSheetButton = this.closeButton;
        int iHashCode3 = (iHashCode2 + (appGrowthSheetButton == null ? 0 : appGrowthSheetButton.hashCode())) * 31;
        AnalyticsStreamEvent analyticsStreamEvent = this.onCloseAnalyticsWithPayload;
        int iHashCode4 = (iHashCode3 + (analyticsStreamEvent == null ? 0 : analyticsStreamEvent.hashCode())) * 31;
        AnalyticsStreamEvent analyticsStreamEvent2 = this.impressionAnalyticsWithPayload;
        return iHashCode4 + (analyticsStreamEvent2 != null ? analyticsStreamEvent2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AppGrowthSheetGeneralData(type=" + this.type + ", sheetTypes=" + this.sheetTypes + ", closeButton=" + this.closeButton + ", onCloseAnalyticsWithPayload=" + this.onCloseAnalyticsWithPayload + ", impressionAnalyticsWithPayload=" + this.impressionAnalyticsWithPayload + ")";
    }
}
