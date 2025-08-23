package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: AffiliatesCreateCollectionRequestInput.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0017\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\fR\u0017\u0010\b\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b\u001a\u0010\f¨\u0006\u001b"}, m122960d2 = {"Lmd0/g9;", "", "Lma/w0;", "", "description", "Lmd0/m8;", "itemRequest", "name", "visibilityType", "<init>", "(Lma/w0;Lma/w0;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "d", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.g9, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class AffiliatesCreateCollectionRequestInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> description;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<AffiliatesCollectionItemRequestInput> itemRequest;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String name;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String visibilityType;

    public AffiliatesCreateCollectionRequestInput(@NotNull AbstractC46506w0<String> description, @NotNull AbstractC46506w0<AffiliatesCollectionItemRequestInput> itemRequest, @NotNull String name, @NotNull String visibilityType) {
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(itemRequest, "itemRequest");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(visibilityType, "visibilityType");
        this.description = description;
        this.itemRequest = itemRequest;
        this.name = name;
        this.visibilityType = visibilityType;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<String> m150401a() {
        return this.description;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<AffiliatesCollectionItemRequestInput> m150402b() {
        return this.itemRequest;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getVisibilityType() {
        return this.visibilityType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AffiliatesCreateCollectionRequestInput)) {
            return false;
        }
        AffiliatesCreateCollectionRequestInput affiliatesCreateCollectionRequestInput = (AffiliatesCreateCollectionRequestInput) other;
        return Intrinsics.m123810e(this.description, affiliatesCreateCollectionRequestInput.description) && Intrinsics.m123810e(this.itemRequest, affiliatesCreateCollectionRequestInput.itemRequest) && Intrinsics.m123810e(this.name, affiliatesCreateCollectionRequestInput.name) && Intrinsics.m123810e(this.visibilityType, affiliatesCreateCollectionRequestInput.visibilityType);
    }

    public int hashCode() {
        return (((((this.description.hashCode() * 31) + this.itemRequest.hashCode()) * 31) + this.name.hashCode()) * 31) + this.visibilityType.hashCode();
    }

    @NotNull
    public String toString() {
        return "AffiliatesCreateCollectionRequestInput(description=" + this.description + ", itemRequest=" + this.itemRequest + ", name=" + this.name + ", visibilityType=" + this.visibilityType + ")";
    }
}
