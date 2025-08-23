package kotlin;

import com.expedia.analytics.platformentry.PlatformEntrySystemEvent;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.AffiliatesJourneyContextInput;
import md0.AffiliatesPropertyContextInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: AffiliatesCreateCustomLinkRequestInputProvider.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\rR\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001a\u001a\u0004\b\u0018\u0010\u001bR\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0015\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Ljj1/e4;", "", "", PlatformEntrySystemEvent.DATA_TARGET_URL, "userText", "Lma/w0;", "Lmd0/ze;", "propertyContext", "Lmd0/md;", "journeyContext", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lma/w0;Lma/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "d", "Lma/w0;", "()Lma/w0;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jj1.e4, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class AffiliatesCreateVanityLinkRequestInputConfig {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String targetUrl;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String userText;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<AffiliatesPropertyContextInput> propertyContext;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<AffiliatesJourneyContextInput> journeyContext;

    public AffiliatesCreateVanityLinkRequestInputConfig() {
        this(null, null, null, null, 15, null);
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<AffiliatesJourneyContextInput> m110077a() {
        return this.journeyContext;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<AffiliatesPropertyContextInput> m110078b() {
        return this.propertyContext;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getTargetUrl() {
        return this.targetUrl;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getUserText() {
        return this.userText;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AffiliatesCreateVanityLinkRequestInputConfig)) {
            return false;
        }
        AffiliatesCreateVanityLinkRequestInputConfig affiliatesCreateVanityLinkRequestInputConfig = (AffiliatesCreateVanityLinkRequestInputConfig) other;
        return Intrinsics.m123810e(this.targetUrl, affiliatesCreateVanityLinkRequestInputConfig.targetUrl) && Intrinsics.m123810e(this.userText, affiliatesCreateVanityLinkRequestInputConfig.userText) && Intrinsics.m123810e(this.propertyContext, affiliatesCreateVanityLinkRequestInputConfig.propertyContext) && Intrinsics.m123810e(this.journeyContext, affiliatesCreateVanityLinkRequestInputConfig.journeyContext);
    }

    public int hashCode() {
        return (((((this.targetUrl.hashCode() * 31) + this.userText.hashCode()) * 31) + this.propertyContext.hashCode()) * 31) + this.journeyContext.hashCode();
    }

    @NotNull
    public String toString() {
        return "AffiliatesCreateVanityLinkRequestInputConfig(targetUrl=" + this.targetUrl + ", userText=" + this.userText + ", propertyContext=" + this.propertyContext + ", journeyContext=" + this.journeyContext + ")";
    }

    public AffiliatesCreateVanityLinkRequestInputConfig(@NotNull String targetUrl, @NotNull String userText, @NotNull AbstractC46506w0<AffiliatesPropertyContextInput> propertyContext, @NotNull AbstractC46506w0<AffiliatesJourneyContextInput> journeyContext) {
        Intrinsics.checkNotNullParameter(targetUrl, "targetUrl");
        Intrinsics.checkNotNullParameter(userText, "userText");
        Intrinsics.checkNotNullParameter(propertyContext, "propertyContext");
        Intrinsics.checkNotNullParameter(journeyContext, "journeyContext");
        this.targetUrl = targetUrl;
        this.userText = userText;
        this.propertyContext = propertyContext;
        this.journeyContext = journeyContext;
    }

    public /* synthetic */ AffiliatesCreateVanityLinkRequestInputConfig(String str, String str2, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? "" : str, (i14 & 2) != 0 ? "" : str2, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02);
    }
}
