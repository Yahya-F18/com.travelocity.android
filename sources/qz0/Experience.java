package qz0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.performance.rum.utils.RumPerformanceTrackerConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: Experience.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0001\u0014B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u0018R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\f\"\u0004\b\u001b\u0010\u0018R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u0015\u001a\u0004\b#\u0010\f\"\u0004\b$\u0010\u0018R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b%\u0010\u0015\u001a\u0004\b&\u0010\f\"\u0004\b'\u0010\u0018¨\u0006)"}, m122960d2 = {"Lqz0/b;", "", "", "pageName", "pageNameDetailed", "Lqz0/e;", "pageProductLine", "experiencePlatform", "templateId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lqz0/e;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getPageName", "setPageName", "(Ljava/lang/String;)V", "b", "getPageNameDetailed", "setPageNameDetailed", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lqz0/e;", "getPageProductLine", "()Lqz0/e;", "setPageProductLine", "(Lqz0/e;)V", "d", "getExperiencePlatform", "setExperiencePlatform", "e", "getTemplateId", "setTemplateId", PhoneLaunchActivity.TAG, "sort-and-filter_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qz0.b, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class Experience {

    /* renamed from: g */
    public static final int f253197g = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("page_name")
    @NotNull
    public String pageName;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("page_name_detailed")
    public String pageNameDetailed;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("page_product_line")
    public EnumC63456e pageProductLine;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("experience_platform")
    public String experiencePlatform;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @InterfaceC55851c(RumPerformanceTrackerConstants.TEMPLATE_ID)
    public String templateId;

    public Experience(@NotNull String pageName, String str, EnumC63456e enumC63456e, String str2, String str3) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.pageName = pageName;
        this.pageNameDetailed = str;
        this.pageProductLine = enumC63456e;
        this.experiencePlatform = str2;
        this.templateId = str3;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Experience)) {
            return false;
        }
        Experience experience = (Experience) other;
        return Intrinsics.m123810e(this.pageName, experience.pageName) && Intrinsics.m123810e(this.pageNameDetailed, experience.pageNameDetailed) && this.pageProductLine == experience.pageProductLine && Intrinsics.m123810e(this.experiencePlatform, experience.experiencePlatform) && Intrinsics.m123810e(this.templateId, experience.templateId);
    }

    public int hashCode() {
        int iHashCode = this.pageName.hashCode() * 31;
        String str = this.pageNameDetailed;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        EnumC63456e enumC63456e = this.pageProductLine;
        int iHashCode3 = (iHashCode2 + (enumC63456e == null ? 0 : enumC63456e.hashCode())) * 31;
        String str2 = this.experiencePlatform;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.templateId;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Experience(pageName=" + this.pageName + ", pageNameDetailed=" + this.pageNameDetailed + ", pageProductLine=" + this.pageProductLine + ", experiencePlatform=" + this.experiencePlatform + ", templateId=" + this.templateId + ")";
    }

    public /* synthetic */ Experience(String str, String str2, EnumC63456e enumC63456e, String str3, String str4, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : enumC63456e, (i14 & 8) != 0 ? null : str3, (i14 & 16) != 0 ? null : str4);
    }
}
