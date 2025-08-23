package md0;

import com.expedia.analytics.platformentry.PlatformEntrySystemEvent;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: AffiliatesCollectionItemRequestInput.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\fR\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u0019\u0010\u0016R\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001a\u0010\u0016¨\u0006\u001b"}, m122960d2 = {"Lmd0/m8;", "", "Lma/w0;", "", "description", "name", "Lmd0/ze;", "propertyContext", PlatformEntrySystemEvent.DATA_TARGET_URL, "<init>", "(Lma/w0;Ljava/lang/String;Lma/w0;Lma/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.m8, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class AffiliatesCollectionItemRequestInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> description;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String name;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<AffiliatesPropertyContextInput> propertyContext;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> targetUrl;

    public AffiliatesCollectionItemRequestInput(@NotNull AbstractC46506w0<String> description, @NotNull String name, @NotNull AbstractC46506w0<AffiliatesPropertyContextInput> propertyContext, @NotNull AbstractC46506w0<String> targetUrl) {
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(propertyContext, "propertyContext");
        Intrinsics.checkNotNullParameter(targetUrl, "targetUrl");
        this.description = description;
        this.name = name;
        this.propertyContext = propertyContext;
        this.targetUrl = targetUrl;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<String> m153723a() {
        return this.description;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<AffiliatesPropertyContextInput> m153725c() {
        return this.propertyContext;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<String> m153726d() {
        return this.targetUrl;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AffiliatesCollectionItemRequestInput)) {
            return false;
        }
        AffiliatesCollectionItemRequestInput affiliatesCollectionItemRequestInput = (AffiliatesCollectionItemRequestInput) other;
        return Intrinsics.m123810e(this.description, affiliatesCollectionItemRequestInput.description) && Intrinsics.m123810e(this.name, affiliatesCollectionItemRequestInput.name) && Intrinsics.m123810e(this.propertyContext, affiliatesCollectionItemRequestInput.propertyContext) && Intrinsics.m123810e(this.targetUrl, affiliatesCollectionItemRequestInput.targetUrl);
    }

    public int hashCode() {
        return (((((this.description.hashCode() * 31) + this.name.hashCode()) * 31) + this.propertyContext.hashCode()) * 31) + this.targetUrl.hashCode();
    }

    @NotNull
    public String toString() {
        return "AffiliatesCollectionItemRequestInput(description=" + this.description + ", name=" + this.name + ", propertyContext=" + this.propertyContext + ", targetUrl=" + this.targetUrl + ")";
    }

    public /* synthetic */ AffiliatesCollectionItemRequestInput(AbstractC46506w0 abstractC46506w0, String str, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, str, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03);
    }
}
