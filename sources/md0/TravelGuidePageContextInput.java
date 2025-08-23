package md0;

import com.expedia.destination.navigation.ScreenKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TravelGuidePageContextInput.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lmd0/lo3;", "", "Lmd0/bm2;", "pageType", "Lma/w0;", "", ScreenKt.TRAVEL_GUIDE_ARGUMENT_NAME, "<init>", "(Lmd0/bm2;Lma/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/bm2;", "()Lmd0/bm2;", "b", "Lma/w0;", "()Lma/w0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.lo3, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class TravelGuidePageContextInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final bm2 pageType;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> placeId;

    public TravelGuidePageContextInput(@NotNull bm2 pageType, @NotNull AbstractC46506w0<String> placeId) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(placeId, "placeId");
        this.pageType = pageType;
        this.placeId = placeId;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final bm2 getPageType() {
        return this.pageType;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<String> m153380b() {
        return this.placeId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TravelGuidePageContextInput)) {
            return false;
        }
        TravelGuidePageContextInput travelGuidePageContextInput = (TravelGuidePageContextInput) other;
        return this.pageType == travelGuidePageContextInput.pageType && Intrinsics.m123810e(this.placeId, travelGuidePageContextInput.placeId);
    }

    public int hashCode() {
        return (this.pageType.hashCode() * 31) + this.placeId.hashCode();
    }

    @NotNull
    public String toString() {
        return "TravelGuidePageContextInput(pageType=" + this.pageType + ", placeId=" + this.placeId + ")";
    }

    public /* synthetic */ TravelGuidePageContextInput(bm2 bm2Var, AbstractC46506w0 abstractC46506w0, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(bm2Var, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0);
    }
}
