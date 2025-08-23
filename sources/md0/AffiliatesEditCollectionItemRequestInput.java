package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: AffiliatesEditCollectionItemRequestInput.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u001f\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0017\u0010\n¨\u0006\u0018"}, m122960d2 = {"Lmd0/pb;", "", "", "collectionId", "Lma/w0;", "description", "itemId", "<init>", "(Ljava/lang/String;Lma/w0;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lma/w0;", "()Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.pb, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class AffiliatesEditCollectionItemRequestInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String collectionId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> description;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String itemId;

    public AffiliatesEditCollectionItemRequestInput(@NotNull String collectionId, @NotNull AbstractC46506w0<String> description, @NotNull String itemId) {
        Intrinsics.checkNotNullParameter(collectionId, "collectionId");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        this.collectionId = collectionId;
        this.description = description;
        this.itemId = itemId;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getCollectionId() {
        return this.collectionId;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<String> m155506b() {
        return this.description;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getItemId() {
        return this.itemId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AffiliatesEditCollectionItemRequestInput)) {
            return false;
        }
        AffiliatesEditCollectionItemRequestInput affiliatesEditCollectionItemRequestInput = (AffiliatesEditCollectionItemRequestInput) other;
        return Intrinsics.m123810e(this.collectionId, affiliatesEditCollectionItemRequestInput.collectionId) && Intrinsics.m123810e(this.description, affiliatesEditCollectionItemRequestInput.description) && Intrinsics.m123810e(this.itemId, affiliatesEditCollectionItemRequestInput.itemId);
    }

    public int hashCode() {
        return (((this.collectionId.hashCode() * 31) + this.description.hashCode()) * 31) + this.itemId.hashCode();
    }

    @NotNull
    public String toString() {
        return "AffiliatesEditCollectionItemRequestInput(collectionId=" + this.collectionId + ", description=" + this.description + ", itemId=" + this.itemId + ")";
    }
}
