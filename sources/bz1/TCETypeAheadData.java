package bz1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import n10.TypeaheadInfoFragment;
import org.jetbrains.annotations.NotNull;

/* compiled from: TCEModels.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0019\u001a\u0004\b\u0015\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lbz1/h0;", "", "", "analyticsPayload", "Ln10/e0;", "typeAheadFieldData", "Lbz1/f0;", "textInput", "<init>", "(Ljava/lang/String;Ln10/e0;Lbz1/f0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ln10/e0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ln10/e0;", "Lbz1/f0;", "()Lbz1/f0;", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bz1.h0, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class TCETypeAheadData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String analyticsPayload;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final TypeaheadInfoFragment typeAheadFieldData;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final TCETextInputData textInput;

    public TCETypeAheadData(@NotNull String analyticsPayload, @NotNull TypeaheadInfoFragment typeAheadFieldData, TCETextInputData tCETextInputData) {
        Intrinsics.checkNotNullParameter(analyticsPayload, "analyticsPayload");
        Intrinsics.checkNotNullParameter(typeAheadFieldData, "typeAheadFieldData");
        this.analyticsPayload = analyticsPayload;
        this.typeAheadFieldData = typeAheadFieldData;
        this.textInput = tCETextInputData;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getAnalyticsPayload() {
        return this.analyticsPayload;
    }

    /* renamed from: b, reason: from getter */
    public final TCETextInputData getTextInput() {
        return this.textInput;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final TypeaheadInfoFragment getTypeAheadFieldData() {
        return this.typeAheadFieldData;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TCETypeAheadData)) {
            return false;
        }
        TCETypeAheadData tCETypeAheadData = (TCETypeAheadData) other;
        return Intrinsics.m123810e(this.analyticsPayload, tCETypeAheadData.analyticsPayload) && Intrinsics.m123810e(this.typeAheadFieldData, tCETypeAheadData.typeAheadFieldData) && Intrinsics.m123810e(this.textInput, tCETypeAheadData.textInput);
    }

    public int hashCode() {
        int iHashCode = ((this.analyticsPayload.hashCode() * 31) + this.typeAheadFieldData.hashCode()) * 31;
        TCETextInputData tCETextInputData = this.textInput;
        return iHashCode + (tCETextInputData == null ? 0 : tCETextInputData.hashCode());
    }

    @NotNull
    public String toString() {
        return "TCETypeAheadData(analyticsPayload=" + this.analyticsPayload + ", typeAheadFieldData=" + this.typeAheadFieldData + ", textInput=" + this.textInput + ")";
    }
}
