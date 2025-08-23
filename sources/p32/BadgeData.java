package p32;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: JourneyDetailsBadge.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u0017\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0019\u0010\fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u0014\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lp32/h;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "theme", "contentDescription", "size", "Lp32/j;", "clientSideImpressionEventAnalytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lp32/j;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lp32/j;", "()Lp32/j;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: p32.h, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class BadgeData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String text;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String theme;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String contentDescription;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String size;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics;

    public BadgeData(@NotNull String text, @NotNull String theme, String str, @NotNull String size, @NotNull ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(theme, "theme");
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(clientSideImpressionEventAnalytics, "clientSideImpressionEventAnalytics");
        this.text = text;
        this.theme = theme;
        this.contentDescription = str;
        this.size = size;
        this.clientSideImpressionEventAnalytics = clientSideImpressionEventAnalytics;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ClientSideImpressionEventAnalytics getClientSideImpressionEventAnalytics() {
        return this.clientSideImpressionEventAnalytics;
    }

    /* renamed from: b, reason: from getter */
    public final String getContentDescription() {
        return this.contentDescription;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getSize() {
        return this.size;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getTheme() {
        return this.theme;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BadgeData)) {
            return false;
        }
        BadgeData badgeData = (BadgeData) other;
        return Intrinsics.m123810e(this.text, badgeData.text) && Intrinsics.m123810e(this.theme, badgeData.theme) && Intrinsics.m123810e(this.contentDescription, badgeData.contentDescription) && Intrinsics.m123810e(this.size, badgeData.size) && Intrinsics.m123810e(this.clientSideImpressionEventAnalytics, badgeData.clientSideImpressionEventAnalytics);
    }

    public int hashCode() {
        int iHashCode = ((this.text.hashCode() * 31) + this.theme.hashCode()) * 31;
        String str = this.contentDescription;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.size.hashCode()) * 31) + this.clientSideImpressionEventAnalytics.hashCode();
    }

    @NotNull
    public String toString() {
        return "BadgeData(text=" + this.text + ", theme=" + this.theme + ", contentDescription=" + this.contentDescription + ", size=" + this.size + ", clientSideImpressionEventAnalytics=" + this.clientSideImpressionEventAnalytics + ")";
    }
}
