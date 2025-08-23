package p587rx;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: AdditionalInformationPopoverSection.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Lrx/w7;", "Lma/m0;", "", "__typename", "Lrx/y7;", "additionalInformationPopoverTextSection", "Lrx/s7;", "additionalInformationPopoverListSection", "Lrx/r6;", "additionalInformationPopoverGridSection", "<init>", "(Ljava/lang/String;Lrx/y7;Lrx/s7;Lrx/r6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Lrx/y7;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lrx/y7;", PhoneLaunchActivity.TAG, "Lrx/s7;", "b", "()Lrx/s7;", "g", "Lrx/r6;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lrx/r6;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rx.w7, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class AdditionalInformationPopoverSection implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final AdditionalInformationPopoverTextSection additionalInformationPopoverTextSection;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final AdditionalInformationPopoverListSection additionalInformationPopoverListSection;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final AdditionalInformationPopoverGridSection additionalInformationPopoverGridSection;

    public AdditionalInformationPopoverSection(@NotNull String __typename, AdditionalInformationPopoverTextSection additionalInformationPopoverTextSection, AdditionalInformationPopoverListSection c66602s7, AdditionalInformationPopoverGridSection c66586r6) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.additionalInformationPopoverTextSection = additionalInformationPopoverTextSection;
        this.additionalInformationPopoverListSection = c66602s7;
        this.additionalInformationPopoverGridSection = c66586r6;
    }

    /* renamed from: a, reason: from getter */
    public final AdditionalInformationPopoverGridSection getAdditionalInformationPopoverGridSection() {
        return this.additionalInformationPopoverGridSection;
    }

    /* renamed from: b, reason: from getter */
    public final AdditionalInformationPopoverListSection getAdditionalInformationPopoverListSection() {
        return this.additionalInformationPopoverListSection;
    }

    /* renamed from: c, reason: from getter */
    public final AdditionalInformationPopoverTextSection getAdditionalInformationPopoverTextSection() {
        return this.additionalInformationPopoverTextSection;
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
        if (!(other instanceof AdditionalInformationPopoverSection)) {
            return false;
        }
        AdditionalInformationPopoverSection additionalInformationPopoverSection = (AdditionalInformationPopoverSection) other;
        return Intrinsics.m123810e(this.__typename, additionalInformationPopoverSection.__typename) && Intrinsics.m123810e(this.additionalInformationPopoverTextSection, additionalInformationPopoverSection.additionalInformationPopoverTextSection) && Intrinsics.m123810e(this.additionalInformationPopoverListSection, additionalInformationPopoverSection.additionalInformationPopoverListSection) && Intrinsics.m123810e(this.additionalInformationPopoverGridSection, additionalInformationPopoverSection.additionalInformationPopoverGridSection);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        AdditionalInformationPopoverTextSection additionalInformationPopoverTextSection = this.additionalInformationPopoverTextSection;
        int iHashCode2 = (iHashCode + (additionalInformationPopoverTextSection == null ? 0 : additionalInformationPopoverTextSection.hashCode())) * 31;
        AdditionalInformationPopoverListSection c66602s7 = this.additionalInformationPopoverListSection;
        int iHashCode3 = (iHashCode2 + (c66602s7 == null ? 0 : c66602s7.hashCode())) * 31;
        AdditionalInformationPopoverGridSection c66586r6 = this.additionalInformationPopoverGridSection;
        return iHashCode3 + (c66586r6 != null ? c66586r6.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AdditionalInformationPopoverSection(__typename=" + this.__typename + ", additionalInformationPopoverTextSection=" + this.additionalInformationPopoverTextSection + ", additionalInformationPopoverListSection=" + this.additionalInformationPopoverListSection + ", additionalInformationPopoverGridSection=" + this.additionalInformationPopoverGridSection + ")";
    }
}
