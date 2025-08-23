package fq1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsStylizedText;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p20.AppGrowthSheetBody;

/* compiled from: AppGrowthSheetData.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u0014\u0010\u0019R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lfq1/b;", "", "", "type", "Lge/c9;", "title", "subTitle", "Lp20/g$b;", "textList", "<init>", "(Ljava/lang/String;Lge/c9;Lge/c9;Lp20/g$b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getType", "b", "Lge/c9;", "()Lge/c9;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Lp20/g$b;", "getTextList", "()Lp20/g$b;", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fq1.b, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class AppGrowthSheetBodyData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String type;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final EgdsStylizedText title;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final EgdsStylizedText subTitle;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final AppGrowthSheetBody.TextList textList;

    public AppGrowthSheetBodyData() {
        this(null, null, null, null, 15, null);
    }

    /* renamed from: a, reason: from getter */
    public final EgdsStylizedText getSubTitle() {
        return this.subTitle;
    }

    /* renamed from: b, reason: from getter */
    public final EgdsStylizedText getTitle() {
        return this.title;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppGrowthSheetBodyData)) {
            return false;
        }
        AppGrowthSheetBodyData appGrowthSheetBodyData = (AppGrowthSheetBodyData) other;
        return Intrinsics.m123810e(this.type, appGrowthSheetBodyData.type) && Intrinsics.m123810e(this.title, appGrowthSheetBodyData.title) && Intrinsics.m123810e(this.subTitle, appGrowthSheetBodyData.subTitle) && Intrinsics.m123810e(this.textList, appGrowthSheetBodyData.textList);
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        EgdsStylizedText egdsStylizedText = this.title;
        int iHashCode2 = (iHashCode + (egdsStylizedText == null ? 0 : egdsStylizedText.hashCode())) * 31;
        EgdsStylizedText egdsStylizedText2 = this.subTitle;
        int iHashCode3 = (iHashCode2 + (egdsStylizedText2 == null ? 0 : egdsStylizedText2.hashCode())) * 31;
        AppGrowthSheetBody.TextList textList = this.textList;
        return iHashCode3 + (textList != null ? textList.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AppGrowthSheetBodyData(type=" + this.type + ", title=" + this.title + ", subTitle=" + this.subTitle + ", textList=" + this.textList + ")";
    }

    public AppGrowthSheetBodyData(String str, EgdsStylizedText egdsStylizedText, EgdsStylizedText egdsStylizedText2, AppGrowthSheetBody.TextList textList) {
        this.type = str;
        this.title = egdsStylizedText;
        this.subTitle = egdsStylizedText2;
        this.textList = textList;
    }

    public /* synthetic */ AppGrowthSheetBodyData(String str, EgdsStylizedText egdsStylizedText, EgdsStylizedText egdsStylizedText2, AppGrowthSheetBody.TextList textList, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : egdsStylizedText, (i14 & 4) != 0 ? null : egdsStylizedText2, (i14 & 8) != 0 ? null : textList);
    }
}
