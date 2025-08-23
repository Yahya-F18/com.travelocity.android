package md0;

import com.expedia.bookings.apollographql.PropertySearchQuery;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: PageContextInput.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0017\u0010\u0016R\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0018\u0010\u0016¨\u0006\u0019"}, m122960d2 = {"Lmd0/wl2;", "", "Lma/w0;", "Lmd0/t10;", "collectionItemClickthrough", "", "componentName", "Lmd0/w23;", PropertySearchQuery.OPERATION_NAME, "<init>", "(Lma/w0;Lma/w0;Lma/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.wl2, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class PageContextInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<t10> collectionItemClickthrough;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> componentName;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<PropertySearchCriteriaInput> propertySearch;

    public PageContextInput() {
        this(null, null, null, 7, null);
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<t10> m161792a() {
        return this.collectionItemClickthrough;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<String> m161793b() {
        return this.componentName;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<PropertySearchCriteriaInput> m161794c() {
        return this.propertySearch;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PageContextInput)) {
            return false;
        }
        PageContextInput pageContextInput = (PageContextInput) other;
        return Intrinsics.m123810e(this.collectionItemClickthrough, pageContextInput.collectionItemClickthrough) && Intrinsics.m123810e(this.componentName, pageContextInput.componentName) && Intrinsics.m123810e(this.propertySearch, pageContextInput.propertySearch);
    }

    public int hashCode() {
        return (((this.collectionItemClickthrough.hashCode() * 31) + this.componentName.hashCode()) * 31) + this.propertySearch.hashCode();
    }

    @NotNull
    public String toString() {
        return "PageContextInput(collectionItemClickthrough=" + this.collectionItemClickthrough + ", componentName=" + this.componentName + ", propertySearch=" + this.propertySearch + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PageContextInput(@NotNull AbstractC46506w0<? extends t10> collectionItemClickthrough, @NotNull AbstractC46506w0<String> componentName, @NotNull AbstractC46506w0<PropertySearchCriteriaInput> propertySearch) {
        Intrinsics.checkNotNullParameter(collectionItemClickthrough, "collectionItemClickthrough");
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        Intrinsics.checkNotNullParameter(propertySearch, "propertySearch");
        this.collectionItemClickthrough = collectionItemClickthrough;
        this.componentName = componentName;
        this.propertySearch = propertySearch;
    }

    public /* synthetic */ PageContextInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03);
    }
}
