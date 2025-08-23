package md0;

import com.expedia.analytics.platformentry.PlatformEntrySystemEvent;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: AffiliatesCreateCustomLinkRequestInput.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0018\u0010\u0017R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\rR\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001b\u0010\u0017¨\u0006\u001c"}, m122960d2 = {"Lmd0/m9;", "", "Lma/w0;", "Lmd0/md;", "journeyContext", "Lmd0/ze;", "propertyContext", "", PlatformEntrySystemEvent.DATA_TARGET_URL, "userText", "<init>", "(Lma/w0;Lma/w0;Ljava/lang/String;Lma/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "d", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.m9, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class AffiliatesCreateCustomLinkRequestInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<AffiliatesJourneyContextInput> journeyContext;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<AffiliatesPropertyContextInput> propertyContext;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String targetUrl;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> userText;

    public AffiliatesCreateCustomLinkRequestInput(@NotNull AbstractC46506w0<AffiliatesJourneyContextInput> journeyContext, @NotNull AbstractC46506w0<AffiliatesPropertyContextInput> propertyContext, @NotNull String targetUrl, @NotNull AbstractC46506w0<String> userText) {
        Intrinsics.checkNotNullParameter(journeyContext, "journeyContext");
        Intrinsics.checkNotNullParameter(propertyContext, "propertyContext");
        Intrinsics.checkNotNullParameter(targetUrl, "targetUrl");
        Intrinsics.checkNotNullParameter(userText, "userText");
        this.journeyContext = journeyContext;
        this.propertyContext = propertyContext;
        this.targetUrl = targetUrl;
        this.userText = userText;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<AffiliatesJourneyContextInput> m153739a() {
        return this.journeyContext;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<AffiliatesPropertyContextInput> m153740b() {
        return this.propertyContext;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getTargetUrl() {
        return this.targetUrl;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<String> m153742d() {
        return this.userText;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AffiliatesCreateCustomLinkRequestInput)) {
            return false;
        }
        AffiliatesCreateCustomLinkRequestInput affiliatesCreateCustomLinkRequestInput = (AffiliatesCreateCustomLinkRequestInput) other;
        return Intrinsics.m123810e(this.journeyContext, affiliatesCreateCustomLinkRequestInput.journeyContext) && Intrinsics.m123810e(this.propertyContext, affiliatesCreateCustomLinkRequestInput.propertyContext) && Intrinsics.m123810e(this.targetUrl, affiliatesCreateCustomLinkRequestInput.targetUrl) && Intrinsics.m123810e(this.userText, affiliatesCreateCustomLinkRequestInput.userText);
    }

    public int hashCode() {
        return (((((this.journeyContext.hashCode() * 31) + this.propertyContext.hashCode()) * 31) + this.targetUrl.hashCode()) * 31) + this.userText.hashCode();
    }

    @NotNull
    public String toString() {
        return "AffiliatesCreateCustomLinkRequestInput(journeyContext=" + this.journeyContext + ", propertyContext=" + this.propertyContext + ", targetUrl=" + this.targetUrl + ", userText=" + this.userText + ")";
    }
}
