package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: AffiliatesCreateAffiliateTagRequestInput.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\n¨\u0006\u0017"}, m122960d2 = {"Lmd0/c9;", "", "Lma/w0;", "Lmd0/md;", "journeyContext", "", "userText", "<init>", "(Lma/w0;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", "Ljava/lang/String;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.c9, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class AffiliatesCreateAffiliateTagRequestInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<AffiliatesJourneyContextInput> journeyContext;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String userText;

    public AffiliatesCreateAffiliateTagRequestInput(@NotNull AbstractC46506w0<AffiliatesJourneyContextInput> journeyContext, @NotNull String userText) {
        Intrinsics.checkNotNullParameter(journeyContext, "journeyContext");
        Intrinsics.checkNotNullParameter(userText, "userText");
        this.journeyContext = journeyContext;
        this.userText = userText;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<AffiliatesJourneyContextInput> m148185a() {
        return this.journeyContext;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getUserText() {
        return this.userText;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AffiliatesCreateAffiliateTagRequestInput)) {
            return false;
        }
        AffiliatesCreateAffiliateTagRequestInput affiliatesCreateAffiliateTagRequestInput = (AffiliatesCreateAffiliateTagRequestInput) other;
        return Intrinsics.m123810e(this.journeyContext, affiliatesCreateAffiliateTagRequestInput.journeyContext) && Intrinsics.m123810e(this.userText, affiliatesCreateAffiliateTagRequestInput.userText);
    }

    public int hashCode() {
        return (this.journeyContext.hashCode() * 31) + this.userText.hashCode();
    }

    @NotNull
    public String toString() {
        return "AffiliatesCreateAffiliateTagRequestInput(journeyContext=" + this.journeyContext + ", userText=" + this.userText + ")";
    }
}
