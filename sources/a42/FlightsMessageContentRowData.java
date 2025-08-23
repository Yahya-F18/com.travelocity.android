package a42;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import qr1.C62959d;

/* compiled from: BagsSizeAndWeightRowData.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0014\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0019\u001a\u0004\b\u001a\u0010\fR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b\u0018\u0010\fR\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001b\u0010\f¨\u0006\u001c"}, m122960d2 = {"La42/e;", "", "Lqr1/d;", IconElement.JSON_PROPERTY_ICON, "", "heading", "secondaryText", "headingAccessibility", "secondaryTextAccessibility", "<init>", "(Lqr1/d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lqr1/d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lqr1/d;", "b", "Ljava/lang/String;", "d", "e", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: a42.e, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FlightsMessageContentRowData {

    /* renamed from: f */
    public static final int f1112f = C62959d.f251130g;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final C62959d icon;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String heading;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String secondaryText;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String headingAccessibility;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String secondaryTextAccessibility;

    public FlightsMessageContentRowData(C62959d c62959d, @NotNull String heading, @NotNull String secondaryText, @NotNull String headingAccessibility, @NotNull String secondaryTextAccessibility) {
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(secondaryText, "secondaryText");
        Intrinsics.checkNotNullParameter(headingAccessibility, "headingAccessibility");
        Intrinsics.checkNotNullParameter(secondaryTextAccessibility, "secondaryTextAccessibility");
        this.icon = c62959d;
        this.heading = heading;
        this.secondaryText = secondaryText;
        this.headingAccessibility = headingAccessibility;
        this.secondaryTextAccessibility = secondaryTextAccessibility;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getHeadingAccessibility() {
        return this.headingAccessibility;
    }

    /* renamed from: c, reason: from getter */
    public final C62959d getIcon() {
        return this.icon;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getSecondaryText() {
        return this.secondaryText;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getSecondaryTextAccessibility() {
        return this.secondaryTextAccessibility;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsMessageContentRowData)) {
            return false;
        }
        FlightsMessageContentRowData flightsMessageContentRowData = (FlightsMessageContentRowData) other;
        return Intrinsics.m123810e(this.icon, flightsMessageContentRowData.icon) && Intrinsics.m123810e(this.heading, flightsMessageContentRowData.heading) && Intrinsics.m123810e(this.secondaryText, flightsMessageContentRowData.secondaryText) && Intrinsics.m123810e(this.headingAccessibility, flightsMessageContentRowData.headingAccessibility) && Intrinsics.m123810e(this.secondaryTextAccessibility, flightsMessageContentRowData.secondaryTextAccessibility);
    }

    public int hashCode() {
        C62959d c62959d = this.icon;
        return ((((((((c62959d == null ? 0 : c62959d.hashCode()) * 31) + this.heading.hashCode()) * 31) + this.secondaryText.hashCode()) * 31) + this.headingAccessibility.hashCode()) * 31) + this.secondaryTextAccessibility.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsMessageContentRowData(icon=" + this.icon + ", heading=" + this.heading + ", secondaryText=" + this.secondaryText + ", headingAccessibility=" + this.headingAccessibility + ", secondaryTextAccessibility=" + this.secondaryTextAccessibility + ")";
    }
}
