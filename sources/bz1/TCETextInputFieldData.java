package bz1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TCEModels.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lbz1/g0;", "", "", "analytics", "Lbz1/f0;", "textInput", "<init>", "(Ljava/lang/String;Lbz1/f0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lbz1/f0;", "()Lbz1/f0;", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bz1.g0, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class TCETextInputFieldData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String analytics;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final TCETextInputData textInput;

    public TCETextInputFieldData(@NotNull String analytics, TCETextInputData tCETextInputData) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.analytics = analytics;
        this.textInput = tCETextInputData;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getAnalytics() {
        return this.analytics;
    }

    /* renamed from: b, reason: from getter */
    public final TCETextInputData getTextInput() {
        return this.textInput;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TCETextInputFieldData)) {
            return false;
        }
        TCETextInputFieldData tCETextInputFieldData = (TCETextInputFieldData) other;
        return Intrinsics.m123810e(this.analytics, tCETextInputFieldData.analytics) && Intrinsics.m123810e(this.textInput, tCETextInputFieldData.textInput);
    }

    public int hashCode() {
        int iHashCode = this.analytics.hashCode() * 31;
        TCETextInputData tCETextInputData = this.textInput;
        return iHashCode + (tCETextInputData == null ? 0 : tCETextInputData.hashCode());
    }

    @NotNull
    public String toString() {
        return "TCETextInputFieldData(analytics=" + this.analytics + ", textInput=" + this.textInput + ")";
    }
}
