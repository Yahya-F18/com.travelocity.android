package ck1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.AffiliatesCollectionItemIdentifierInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: AffiliatesAddRemoveInputData.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001c\u001a\u0004\b\u0015\u0010\u001dR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u0018\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lck1/a;", "", "", "name", "Lma/w0;", "description", "", "collectionIdsForAdd", "Lmd0/j8;", "collectionItemsForRemove", "<init>", "(Ljava/lang/String;Lma/w0;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lma/w0;", "Ljava/util/List;", "()Ljava/util/List;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ck1.a, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class AffiliatesAddRemoveInputData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String name;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> description;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> collectionIdsForAdd;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<AffiliatesCollectionItemIdentifierInput> collectionItemsForRemove;

    public AffiliatesAddRemoveInputData(@NotNull String name, @NotNull AbstractC46506w0<String> description, @NotNull List<String> collectionIdsForAdd, @NotNull List<AffiliatesCollectionItemIdentifierInput> collectionItemsForRemove) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(collectionIdsForAdd, "collectionIdsForAdd");
        Intrinsics.checkNotNullParameter(collectionItemsForRemove, "collectionItemsForRemove");
        this.name = name;
        this.description = description;
        this.collectionIdsForAdd = collectionIdsForAdd;
        this.collectionItemsForRemove = collectionItemsForRemove;
    }

    @NotNull
    /* renamed from: a */
    public final List<String> m34126a() {
        return this.collectionIdsForAdd;
    }

    @NotNull
    /* renamed from: b */
    public final List<AffiliatesCollectionItemIdentifierInput> m34127b() {
        return this.collectionItemsForRemove;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<String> m34128c() {
        return this.description;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AffiliatesAddRemoveInputData)) {
            return false;
        }
        AffiliatesAddRemoveInputData affiliatesAddRemoveInputData = (AffiliatesAddRemoveInputData) other;
        return Intrinsics.m123810e(this.name, affiliatesAddRemoveInputData.name) && Intrinsics.m123810e(this.description, affiliatesAddRemoveInputData.description) && Intrinsics.m123810e(this.collectionIdsForAdd, affiliatesAddRemoveInputData.collectionIdsForAdd) && Intrinsics.m123810e(this.collectionItemsForRemove, affiliatesAddRemoveInputData.collectionItemsForRemove);
    }

    public int hashCode() {
        return (((((this.name.hashCode() * 31) + this.description.hashCode()) * 31) + this.collectionIdsForAdd.hashCode()) * 31) + this.collectionItemsForRemove.hashCode();
    }

    @NotNull
    public String toString() {
        return "AffiliatesAddRemoveInputData(name=" + this.name + ", description=" + this.description + ", collectionIdsForAdd=" + this.collectionIdsForAdd + ", collectionItemsForRemove=" + this.collectionItemsForRemove + ")";
    }
}
