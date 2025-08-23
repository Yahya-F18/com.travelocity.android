package ma2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PostPurchaseSignals.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lma2/s;", "", "", "headingTitle", "", "showToolbar", "<init>", "(Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Z", "getShowToolbar", "()Z", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ma2.s, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class PostPurchaseScrollUISignalData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String headingTitle;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean showToolbar;

    public PostPurchaseScrollUISignalData(String str, boolean z14) {
        this.headingTitle = str;
        this.showToolbar = z14;
    }

    /* renamed from: a, reason: from getter */
    public final String getHeadingTitle() {
        return this.headingTitle;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PostPurchaseScrollUISignalData)) {
            return false;
        }
        PostPurchaseScrollUISignalData postPurchaseScrollUISignalData = (PostPurchaseScrollUISignalData) other;
        return Intrinsics.m123810e(this.headingTitle, postPurchaseScrollUISignalData.headingTitle) && this.showToolbar == postPurchaseScrollUISignalData.showToolbar;
    }

    public int hashCode() {
        String str = this.headingTitle;
        return ((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.showToolbar);
    }

    @NotNull
    public String toString() {
        return "PostPurchaseScrollUISignalData(headingTitle=" + this.headingTitle + ", showToolbar=" + this.showToolbar + ")";
    }

    public /* synthetic */ PostPurchaseScrollUISignalData(String str, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? true : z14);
    }
}
