package fq1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AppGrowthSheetData.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0011R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0019\u0010\u001eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001c\u0010!R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b\"\u0010(R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b\u001f\u0010+¨\u0006,"}, m122960d2 = {"Lfq1/d;", "", "", "type", "Lfq1/a;", "actions", "Lfq1/b;", "body", "Lfq1/e;", "footer", "Lfq1/g;", "header", "Lfq1/f;", "generalData", "<init>", "(Ljava/lang/String;Lfq1/a;Lfq1/b;Lfq1/e;Lfq1/g;Lfq1/f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getType", "b", "Lfq1/a;", "()Lfq1/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lfq1/b;", "()Lfq1/b;", "d", "Lfq1/e;", "getFooter", "()Lfq1/e;", "e", "Lfq1/g;", "()Lfq1/g;", PhoneLaunchActivity.TAG, "Lfq1/f;", "()Lfq1/f;", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fq1.d, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class AppGrowthSheetData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String type;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final AppGrowthSheetActionsData actions;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final AppGrowthSheetBodyData body;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final AppGrowthSheetFooterData footer;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final AppGrowthSheetHeaderData header;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final AppGrowthSheetGeneralData generalData;

    public AppGrowthSheetData() {
        this(null, null, null, null, null, null, 63, null);
    }

    /* renamed from: a, reason: from getter */
    public final AppGrowthSheetActionsData getActions() {
        return this.actions;
    }

    /* renamed from: b, reason: from getter */
    public final AppGrowthSheetBodyData getBody() {
        return this.body;
    }

    /* renamed from: c, reason: from getter */
    public final AppGrowthSheetGeneralData getGeneralData() {
        return this.generalData;
    }

    /* renamed from: d, reason: from getter */
    public final AppGrowthSheetHeaderData getHeader() {
        return this.header;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppGrowthSheetData)) {
            return false;
        }
        AppGrowthSheetData appGrowthSheetData = (AppGrowthSheetData) other;
        return Intrinsics.m123810e(this.type, appGrowthSheetData.type) && Intrinsics.m123810e(this.actions, appGrowthSheetData.actions) && Intrinsics.m123810e(this.body, appGrowthSheetData.body) && Intrinsics.m123810e(this.footer, appGrowthSheetData.footer) && Intrinsics.m123810e(this.header, appGrowthSheetData.header) && Intrinsics.m123810e(this.generalData, appGrowthSheetData.generalData);
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        AppGrowthSheetActionsData appGrowthSheetActionsData = this.actions;
        int iHashCode2 = (iHashCode + (appGrowthSheetActionsData == null ? 0 : appGrowthSheetActionsData.hashCode())) * 31;
        AppGrowthSheetBodyData appGrowthSheetBodyData = this.body;
        int iHashCode3 = (iHashCode2 + (appGrowthSheetBodyData == null ? 0 : appGrowthSheetBodyData.hashCode())) * 31;
        AppGrowthSheetFooterData appGrowthSheetFooterData = this.footer;
        int iHashCode4 = (iHashCode3 + (appGrowthSheetFooterData == null ? 0 : appGrowthSheetFooterData.hashCode())) * 31;
        AppGrowthSheetHeaderData appGrowthSheetHeaderData = this.header;
        int iHashCode5 = (iHashCode4 + (appGrowthSheetHeaderData == null ? 0 : appGrowthSheetHeaderData.hashCode())) * 31;
        AppGrowthSheetGeneralData appGrowthSheetGeneralData = this.generalData;
        return iHashCode5 + (appGrowthSheetGeneralData != null ? appGrowthSheetGeneralData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AppGrowthSheetData(type=" + this.type + ", actions=" + this.actions + ", body=" + this.body + ", footer=" + this.footer + ", header=" + this.header + ", generalData=" + this.generalData + ")";
    }

    public AppGrowthSheetData(String str, AppGrowthSheetActionsData appGrowthSheetActionsData, AppGrowthSheetBodyData appGrowthSheetBodyData, AppGrowthSheetFooterData appGrowthSheetFooterData, AppGrowthSheetHeaderData appGrowthSheetHeaderData, AppGrowthSheetGeneralData appGrowthSheetGeneralData) {
        this.type = str;
        this.actions = appGrowthSheetActionsData;
        this.body = appGrowthSheetBodyData;
        this.footer = appGrowthSheetFooterData;
        this.header = appGrowthSheetHeaderData;
        this.generalData = appGrowthSheetGeneralData;
    }

    public /* synthetic */ AppGrowthSheetData(String str, AppGrowthSheetActionsData appGrowthSheetActionsData, AppGrowthSheetBodyData appGrowthSheetBodyData, AppGrowthSheetFooterData appGrowthSheetFooterData, AppGrowthSheetHeaderData appGrowthSheetHeaderData, AppGrowthSheetGeneralData appGrowthSheetGeneralData, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : appGrowthSheetActionsData, (i14 & 4) != 0 ? null : appGrowthSheetBodyData, (i14 & 8) != 0 ? null : appGrowthSheetFooterData, (i14 & 16) != 0 ? null : appGrowthSheetHeaderData, (i14 & 32) != 0 ? null : appGrowthSheetGeneralData);
    }
}
