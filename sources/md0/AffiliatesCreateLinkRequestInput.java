package md0;

import com.expedia.analytics.platformentry.PlatformEntrySystemEvent;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: AffiliatesCreateLinkRequestInput.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0017\u0010\u0016R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\f¨\u0006\u001a"}, m122960d2 = {"Lmd0/v9;", "", "Lma/w0;", "Lmd0/md;", "journeyContext", "Lmd0/ze;", "propertyContext", "", PlatformEntrySystemEvent.DATA_TARGET_URL, "<init>", "(Lma/w0;Lma/w0;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.v9, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class AffiliatesCreateLinkRequestInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<AffiliatesJourneyContextInput> journeyContext;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<AffiliatesPropertyContextInput> propertyContext;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String targetUrl;

    public AffiliatesCreateLinkRequestInput(@NotNull AbstractC46506w0<AffiliatesJourneyContextInput> journeyContext, @NotNull AbstractC46506w0<AffiliatesPropertyContextInput> propertyContext, @NotNull String targetUrl) {
        Intrinsics.checkNotNullParameter(journeyContext, "journeyContext");
        Intrinsics.checkNotNullParameter(propertyContext, "propertyContext");
        Intrinsics.checkNotNullParameter(targetUrl, "targetUrl");
        this.journeyContext = journeyContext;
        this.propertyContext = propertyContext;
        this.targetUrl = targetUrl;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<AffiliatesJourneyContextInput> m161056a() {
        return this.journeyContext;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<AffiliatesPropertyContextInput> m161057b() {
        return this.propertyContext;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getTargetUrl() {
        return this.targetUrl;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AffiliatesCreateLinkRequestInput)) {
            return false;
        }
        AffiliatesCreateLinkRequestInput affiliatesCreateLinkRequestInput = (AffiliatesCreateLinkRequestInput) other;
        return Intrinsics.m123810e(this.journeyContext, affiliatesCreateLinkRequestInput.journeyContext) && Intrinsics.m123810e(this.propertyContext, affiliatesCreateLinkRequestInput.propertyContext) && Intrinsics.m123810e(this.targetUrl, affiliatesCreateLinkRequestInput.targetUrl);
    }

    public int hashCode() {
        return (((this.journeyContext.hashCode() * 31) + this.propertyContext.hashCode()) * 31) + this.targetUrl.hashCode();
    }

    @NotNull
    public String toString() {
        return "AffiliatesCreateLinkRequestInput(journeyContext=" + this.journeyContext + ", propertyContext=" + this.propertyContext + ", targetUrl=" + this.targetUrl + ")";
    }

    public /* synthetic */ AffiliatesCreateLinkRequestInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, str);
    }
}
