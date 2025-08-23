package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TriviaSubmitRequestInput.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u000bR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0018\u0010\u000b¨\u0006\u0019"}, m122960d2 = {"Lmd0/gq4;", "", "", "campaignId", "", "Lmd0/aq4;", "results", "triviaId", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljava/util/List;", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.gq4, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class TriviaSubmitRequestInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String campaignId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<TriviaAnswerSubmitInput> results;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String triviaId;

    public TriviaSubmitRequestInput(@NotNull String campaignId, @NotNull List<TriviaAnswerSubmitInput> results, @NotNull String triviaId) {
        Intrinsics.checkNotNullParameter(campaignId, "campaignId");
        Intrinsics.checkNotNullParameter(results, "results");
        Intrinsics.checkNotNullParameter(triviaId, "triviaId");
        this.campaignId = campaignId;
        this.results = results;
        this.triviaId = triviaId;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getCampaignId() {
        return this.campaignId;
    }

    @NotNull
    /* renamed from: b */
    public final List<TriviaAnswerSubmitInput> m150666b() {
        return this.results;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getTriviaId() {
        return this.triviaId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TriviaSubmitRequestInput)) {
            return false;
        }
        TriviaSubmitRequestInput triviaSubmitRequestInput = (TriviaSubmitRequestInput) other;
        return Intrinsics.m123810e(this.campaignId, triviaSubmitRequestInput.campaignId) && Intrinsics.m123810e(this.results, triviaSubmitRequestInput.results) && Intrinsics.m123810e(this.triviaId, triviaSubmitRequestInput.triviaId);
    }

    public int hashCode() {
        return (((this.campaignId.hashCode() * 31) + this.results.hashCode()) * 31) + this.triviaId.hashCode();
    }

    @NotNull
    public String toString() {
        return "TriviaSubmitRequestInput(campaignId=" + this.campaignId + ", results=" + this.results + ", triviaId=" + this.triviaId + ")";
    }
}
