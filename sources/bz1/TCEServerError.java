package bz1;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TCEModels.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0016\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0017\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0015\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lbz1/d0;", "", "", "analytics", "title", GrowthMobileProviderImpl.MESSAGE, "Lbz1/d;", "button", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbz1/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lbz1/d;", "()Lbz1/d;", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bz1.d0, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class TCEServerError {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String analytics;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String title;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String message;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final TCEButton button;

    public TCEServerError(@NotNull String analytics, @NotNull String title, @NotNull String message, TCEButton tCEButton) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        this.analytics = analytics;
        this.title = title;
        this.message = message;
        this.button = tCEButton;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getAnalytics() {
        return this.analytics;
    }

    /* renamed from: b, reason: from getter */
    public final TCEButton getButton() {
        return this.button;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getMessage() {
        return this.message;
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
        if (!(other instanceof TCEServerError)) {
            return false;
        }
        TCEServerError tCEServerError = (TCEServerError) other;
        return Intrinsics.m123810e(this.analytics, tCEServerError.analytics) && Intrinsics.m123810e(this.title, tCEServerError.title) && Intrinsics.m123810e(this.message, tCEServerError.message) && Intrinsics.m123810e(this.button, tCEServerError.button);
    }

    public int hashCode() {
        int iHashCode = ((((this.analytics.hashCode() * 31) + this.title.hashCode()) * 31) + this.message.hashCode()) * 31;
        TCEButton tCEButton = this.button;
        return iHashCode + (tCEButton == null ? 0 : tCEButton.hashCode());
    }

    @NotNull
    public String toString() {
        return "TCEServerError(analytics=" + this.analytics + ", title=" + this.title + ", message=" + this.message + ", button=" + this.button + ")";
    }
}
