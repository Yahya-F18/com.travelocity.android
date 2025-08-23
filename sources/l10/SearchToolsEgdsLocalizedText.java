package l10;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsBasicLocalizedText;
import ge.EgdsCardinalLocalizedText;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchToolsEgdsLocalizedText.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Ll10/f2;", "Lma/m0;", "", "__typename", "Lge/z;", "egdsBasicLocalizedText", "Lge/t1;", "egdsCardinalLocalizedText", "Ll10/c2;", "searchToolsEgdsCompositeLocalizedText", "<init>", "(Ljava/lang/String;Lge/z;Lge/t1;Ll10/c2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Lge/z;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lge/z;", PhoneLaunchActivity.TAG, "Lge/t1;", "b", "()Lge/t1;", "g", "Ll10/c2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ll10/c2;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: l10.f2, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class SearchToolsEgdsLocalizedText implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final EgdsBasicLocalizedText egdsBasicLocalizedText;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final EgdsCardinalLocalizedText egdsCardinalLocalizedText;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final SearchToolsEgdsCompositeLocalizedText searchToolsEgdsCompositeLocalizedText;

    public SearchToolsEgdsLocalizedText(@NotNull String __typename, EgdsBasicLocalizedText egdsBasicLocalizedText, EgdsCardinalLocalizedText egdsCardinalLocalizedText, SearchToolsEgdsCompositeLocalizedText c42642c2) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.egdsBasicLocalizedText = egdsBasicLocalizedText;
        this.egdsCardinalLocalizedText = egdsCardinalLocalizedText;
        this.searchToolsEgdsCompositeLocalizedText = c42642c2;
    }

    /* renamed from: a, reason: from getter */
    public final EgdsBasicLocalizedText getEgdsBasicLocalizedText() {
        return this.egdsBasicLocalizedText;
    }

    /* renamed from: b, reason: from getter */
    public final EgdsCardinalLocalizedText getEgdsCardinalLocalizedText() {
        return this.egdsCardinalLocalizedText;
    }

    /* renamed from: c, reason: from getter */
    public final SearchToolsEgdsCompositeLocalizedText getSearchToolsEgdsCompositeLocalizedText() {
        return this.searchToolsEgdsCompositeLocalizedText;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchToolsEgdsLocalizedText)) {
            return false;
        }
        SearchToolsEgdsLocalizedText searchToolsEgdsLocalizedText = (SearchToolsEgdsLocalizedText) other;
        return Intrinsics.m123810e(this.__typename, searchToolsEgdsLocalizedText.__typename) && Intrinsics.m123810e(this.egdsBasicLocalizedText, searchToolsEgdsLocalizedText.egdsBasicLocalizedText) && Intrinsics.m123810e(this.egdsCardinalLocalizedText, searchToolsEgdsLocalizedText.egdsCardinalLocalizedText) && Intrinsics.m123810e(this.searchToolsEgdsCompositeLocalizedText, searchToolsEgdsLocalizedText.searchToolsEgdsCompositeLocalizedText);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        EgdsBasicLocalizedText egdsBasicLocalizedText = this.egdsBasicLocalizedText;
        int iHashCode2 = (iHashCode + (egdsBasicLocalizedText == null ? 0 : egdsBasicLocalizedText.hashCode())) * 31;
        EgdsCardinalLocalizedText egdsCardinalLocalizedText = this.egdsCardinalLocalizedText;
        int iHashCode3 = (iHashCode2 + (egdsCardinalLocalizedText == null ? 0 : egdsCardinalLocalizedText.hashCode())) * 31;
        SearchToolsEgdsCompositeLocalizedText c42642c2 = this.searchToolsEgdsCompositeLocalizedText;
        return iHashCode3 + (c42642c2 != null ? c42642c2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SearchToolsEgdsLocalizedText(__typename=" + this.__typename + ", egdsBasicLocalizedText=" + this.egdsBasicLocalizedText + ", egdsCardinalLocalizedText=" + this.egdsCardinalLocalizedText + ", searchToolsEgdsCompositeLocalizedText=" + this.searchToolsEgdsCompositeLocalizedText + ")";
    }
}
