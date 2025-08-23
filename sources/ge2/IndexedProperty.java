package ge2;

import cd2.LodgingCardData;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingCompareViewModel.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0012\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0017\u001a\u0004\b\u0015\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lge2/x;", "", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "cardDataId", "Lcd2/k;", "data", "<init>", "(ILjava/lang/String;Lcd2/k;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Ljava/lang/String;", "Lcd2/k;", "()Lcd2/k;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ge2.x, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class IndexedProperty {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int index;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String cardDataId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final LodgingCardData data;

    public IndexedProperty(int i14, @NotNull String cardDataId, @NotNull LodgingCardData data) {
        Intrinsics.checkNotNullParameter(cardDataId, "cardDataId");
        Intrinsics.checkNotNullParameter(data, "data");
        this.index = i14;
        this.cardDataId = cardDataId;
        this.data = data;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getCardDataId() {
        return this.cardDataId;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final LodgingCardData getData() {
        return this.data;
    }

    /* renamed from: c, reason: from getter */
    public final int getIndex() {
        return this.index;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IndexedProperty)) {
            return false;
        }
        IndexedProperty indexedProperty = (IndexedProperty) other;
        return this.index == indexedProperty.index && Intrinsics.m123810e(this.cardDataId, indexedProperty.cardDataId) && Intrinsics.m123810e(this.data, indexedProperty.data);
    }

    public int hashCode() {
        return (((Integer.hashCode(this.index) * 31) + this.cardDataId.hashCode()) * 31) + this.data.hashCode();
    }

    @NotNull
    public String toString() {
        return "IndexedProperty(index=" + this.index + ", cardDataId=" + this.cardDataId + ", data=" + this.data + ")";
    }
}
