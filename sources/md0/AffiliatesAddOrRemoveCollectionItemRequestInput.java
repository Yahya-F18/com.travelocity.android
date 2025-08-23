package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AffiliatesAddOrRemoveCollectionItemRequestInput.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0017\u0010\u0016R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lmd0/t6;", "", "", "", "collectionIdsForAdd", "Lmd0/j8;", "collectionItemsForRemove", "Lmd0/m8;", "itemRequest", "<init>", "(Ljava/util/List;Ljava/util/List;Lmd0/m8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/m8;", "()Lmd0/m8;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.t6, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class AffiliatesAddOrRemoveCollectionItemRequestInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> collectionIdsForAdd;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<AffiliatesCollectionItemIdentifierInput> collectionItemsForRemove;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AffiliatesCollectionItemRequestInput itemRequest;

    public AffiliatesAddOrRemoveCollectionItemRequestInput(@NotNull List<String> collectionIdsForAdd, @NotNull List<AffiliatesCollectionItemIdentifierInput> collectionItemsForRemove, @NotNull AffiliatesCollectionItemRequestInput itemRequest) {
        Intrinsics.checkNotNullParameter(collectionIdsForAdd, "collectionIdsForAdd");
        Intrinsics.checkNotNullParameter(collectionItemsForRemove, "collectionItemsForRemove");
        Intrinsics.checkNotNullParameter(itemRequest, "itemRequest");
        this.collectionIdsForAdd = collectionIdsForAdd;
        this.collectionItemsForRemove = collectionItemsForRemove;
        this.itemRequest = itemRequest;
    }

    @NotNull
    /* renamed from: a */
    public final List<String> m158414a() {
        return this.collectionIdsForAdd;
    }

    @NotNull
    /* renamed from: b */
    public final List<AffiliatesCollectionItemIdentifierInput> m158415b() {
        return this.collectionItemsForRemove;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final AffiliatesCollectionItemRequestInput getItemRequest() {
        return this.itemRequest;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AffiliatesAddOrRemoveCollectionItemRequestInput)) {
            return false;
        }
        AffiliatesAddOrRemoveCollectionItemRequestInput affiliatesAddOrRemoveCollectionItemRequestInput = (AffiliatesAddOrRemoveCollectionItemRequestInput) other;
        return Intrinsics.m123810e(this.collectionIdsForAdd, affiliatesAddOrRemoveCollectionItemRequestInput.collectionIdsForAdd) && Intrinsics.m123810e(this.collectionItemsForRemove, affiliatesAddOrRemoveCollectionItemRequestInput.collectionItemsForRemove) && Intrinsics.m123810e(this.itemRequest, affiliatesAddOrRemoveCollectionItemRequestInput.itemRequest);
    }

    public int hashCode() {
        return (((this.collectionIdsForAdd.hashCode() * 31) + this.collectionItemsForRemove.hashCode()) * 31) + this.itemRequest.hashCode();
    }

    @NotNull
    public String toString() {
        return "AffiliatesAddOrRemoveCollectionItemRequestInput(collectionIdsForAdd=" + this.collectionIdsForAdd + ", collectionItemsForRemove=" + this.collectionItemsForRemove + ", itemRequest=" + this.itemRequest + ")";
    }
}
