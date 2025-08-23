package l12;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SweepstakesBannerData.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u0016\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001a\u0010\u000b¨\u0006\u001b"}, m122960d2 = {"Ll12/b;", "", "", "percent", "", "title", "progressDescription", ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, "<init>", "(FLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "F", "()F", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "getAccessibilityLabel", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: l12.b, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class ProgressBar {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final float percent;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String title;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String progressDescription;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String accessibilityLabel;

    public ProgressBar(float f14, @NotNull String title, @NotNull String progressDescription, @NotNull String accessibilityLabel) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(progressDescription, "progressDescription");
        Intrinsics.checkNotNullParameter(accessibilityLabel, "accessibilityLabel");
        this.percent = f14;
        this.title = title;
        this.progressDescription = progressDescription;
        this.accessibilityLabel = accessibilityLabel;
    }

    /* renamed from: a, reason: from getter */
    public final float getPercent() {
        return this.percent;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getProgressDescription() {
        return this.progressDescription;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProgressBar)) {
            return false;
        }
        ProgressBar progressBar = (ProgressBar) other;
        return Float.compare(this.percent, progressBar.percent) == 0 && Intrinsics.m123810e(this.title, progressBar.title) && Intrinsics.m123810e(this.progressDescription, progressBar.progressDescription) && Intrinsics.m123810e(this.accessibilityLabel, progressBar.accessibilityLabel);
    }

    public int hashCode() {
        return (((((Float.hashCode(this.percent) * 31) + this.title.hashCode()) * 31) + this.progressDescription.hashCode()) * 31) + this.accessibilityLabel.hashCode();
    }

    @NotNull
    public String toString() {
        return "ProgressBar(percent=" + this.percent + ", title=" + this.title + ", progressDescription=" + this.progressDescription + ", accessibilityLabel=" + this.accessibilityLabel + ")";
    }
}
