package kotlin;

import com.expedia.analytics.platformentry.PlatformEntrySystemEvent;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.AffiliatesPropertyContextInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: AffiliatesCreateLinkRequestInputProvider.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\n¨\u0006\u0017"}, m122960d2 = {"Ljj1/d4;", "", "Lma/w0;", "Lmd0/ze;", "propertyContext", "", PlatformEntrySystemEvent.DATA_TARGET_URL, "<init>", "(Lma/w0;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", "Ljava/lang/String;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jj1.d4, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class AffiliatesCreateLinkRequestInputConfig {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<AffiliatesPropertyContextInput> propertyContext;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String targetUrl;

    /* JADX WARN: Multi-variable type inference failed */
    public AffiliatesCreateLinkRequestInputConfig() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<AffiliatesPropertyContextInput> m110073a() {
        return this.propertyContext;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getTargetUrl() {
        return this.targetUrl;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AffiliatesCreateLinkRequestInputConfig)) {
            return false;
        }
        AffiliatesCreateLinkRequestInputConfig affiliatesCreateLinkRequestInputConfig = (AffiliatesCreateLinkRequestInputConfig) other;
        return Intrinsics.m123810e(this.propertyContext, affiliatesCreateLinkRequestInputConfig.propertyContext) && Intrinsics.m123810e(this.targetUrl, affiliatesCreateLinkRequestInputConfig.targetUrl);
    }

    public int hashCode() {
        return (this.propertyContext.hashCode() * 31) + this.targetUrl.hashCode();
    }

    @NotNull
    public String toString() {
        return "AffiliatesCreateLinkRequestInputConfig(propertyContext=" + this.propertyContext + ", targetUrl=" + this.targetUrl + ")";
    }

    public AffiliatesCreateLinkRequestInputConfig(@NotNull AbstractC46506w0<AffiliatesPropertyContextInput> propertyContext, @NotNull String targetUrl) {
        Intrinsics.checkNotNullParameter(propertyContext, "propertyContext");
        Intrinsics.checkNotNullParameter(targetUrl, "targetUrl");
        this.propertyContext = propertyContext;
        this.targetUrl = targetUrl;
    }

    public /* synthetic */ AffiliatesCreateLinkRequestInputConfig(AbstractC46506w0 abstractC46506w0, String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? "" : str);
    }
}
