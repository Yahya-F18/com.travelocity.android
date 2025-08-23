package fh3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MerchandisingExtras.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0014\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0011\u0010\t¨\u0006\u0015"}, m122960d2 = {"Lfh3/c;", "", "", "pageName", "templateId", "egPlatformUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "merchandising_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fh3.c, reason: from toString */
/* loaded from: classes6.dex */
public final /* data */ class PageMetaData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String pageName;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String templateId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String egPlatformUrl;

    public PageMetaData() {
        this(null, null, null, 7, null);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getEgPlatformUrl() {
        return this.egPlatformUrl;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getPageName() {
        return this.pageName;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getTemplateId() {
        return this.templateId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PageMetaData)) {
            return false;
        }
        PageMetaData pageMetaData = (PageMetaData) other;
        return Intrinsics.m123810e(this.pageName, pageMetaData.pageName) && Intrinsics.m123810e(this.templateId, pageMetaData.templateId) && Intrinsics.m123810e(this.egPlatformUrl, pageMetaData.egPlatformUrl);
    }

    public int hashCode() {
        return (((this.pageName.hashCode() * 31) + this.templateId.hashCode()) * 31) + this.egPlatformUrl.hashCode();
    }

    @NotNull
    public String toString() {
        return "PageMetaData(pageName=" + this.pageName + ", templateId=" + this.templateId + ", egPlatformUrl=" + this.egPlatformUrl + ")";
    }

    public PageMetaData(@NotNull String pageName, @NotNull String templateId, @NotNull String egPlatformUrl) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        Intrinsics.checkNotNullParameter(egPlatformUrl, "egPlatformUrl");
        this.pageName = pageName;
        this.templateId = templateId;
        this.egPlatformUrl = egPlatformUrl;
    }

    public /* synthetic */ PageMetaData(String str, String str2, String str3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? "" : str, (i14 & 2) != 0 ? "" : str2, (i14 & 4) != 0 ? "" : str3);
    }
}
