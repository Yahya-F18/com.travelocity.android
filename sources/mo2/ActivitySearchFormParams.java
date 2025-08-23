package mo2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.zl2;
import org.jetbrains.annotations.NotNull;

/* compiled from: ActivitySearchFormParams.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0011\b\u0081\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0014\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001d\u001a\u0004\b\u0017\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lmo2/g;", "", "", "title", "", "fullScreenMode", "Lmd0/zl2;", "pageLocation", "Lmo2/f;", "paddings", "<init>", "(Ljava/lang/String;ZLmd0/zl2;Lmo2/f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Z", "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/zl2;", "()Lmd0/zl2;", "Lmo2/f;", "()Lmo2/f;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mo2.g, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class ActivitySearchFormParams {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String title;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean fullScreenMode;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final zl2 pageLocation;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final ActivitySearchFormPaddings paddings;

    public ActivitySearchFormParams() {
        this(null, false, null, null, 15, null);
    }

    /* renamed from: a, reason: from getter */
    public final boolean getFullScreenMode() {
        return this.fullScreenMode;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ActivitySearchFormPaddings getPaddings() {
        return this.paddings;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final zl2 getPageLocation() {
        return this.pageLocation;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActivitySearchFormParams)) {
            return false;
        }
        ActivitySearchFormParams activitySearchFormParams = (ActivitySearchFormParams) other;
        return Intrinsics.m123810e(this.title, activitySearchFormParams.title) && this.fullScreenMode == activitySearchFormParams.fullScreenMode && this.pageLocation == activitySearchFormParams.pageLocation && Intrinsics.m123810e(this.paddings, activitySearchFormParams.paddings);
    }

    public int hashCode() {
        return (((((this.title.hashCode() * 31) + Boolean.hashCode(this.fullScreenMode)) * 31) + this.pageLocation.hashCode()) * 31) + this.paddings.hashCode();
    }

    @NotNull
    public String toString() {
        return "ActivitySearchFormParams(title=" + this.title + ", fullScreenMode=" + this.fullScreenMode + ", pageLocation=" + this.pageLocation + ", paddings=" + this.paddings + ")";
    }

    public ActivitySearchFormParams(@NotNull String title, boolean z14, @NotNull zl2 pageLocation, @NotNull ActivitySearchFormPaddings paddings) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(pageLocation, "pageLocation");
        Intrinsics.checkNotNullParameter(paddings, "paddings");
        this.title = title;
        this.fullScreenMode = z14;
        this.pageLocation = pageLocation;
        this.paddings = paddings;
    }

    public /* synthetic */ ActivitySearchFormParams(String str, boolean z14, zl2 zl2Var, ActivitySearchFormPaddings activitySearchFormPaddings, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? "" : str, (i14 & 2) != 0 ? false : z14, (i14 & 4) != 0 ? zl2.f207716l : zl2Var, (i14 & 8) != 0 ? new ActivitySearchFormPaddings(null, null, null, 7, null) : activitySearchFormPaddings);
    }
}
