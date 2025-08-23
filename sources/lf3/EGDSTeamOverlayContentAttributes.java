package lf3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSTeamOverlayContentAttributes.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0014\u0010\u001aR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u0018\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Llf3/f;", "", "Llf3/h;", "overlayHeaderContentAttributes", "Llf3/i;", "overlayMidSectionContentAttributes", "Llf3/g;", "overlayFooterContentAttributes", "<init>", "(Llf3/h;Llf3/i;Llf3/g;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Llf3/i;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Llf3/i;", "b", "Llf3/g;", "()Llf3/g;", "Llf3/h;", "()Llf3/h;", "sponsored-content_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lf3.f, reason: from toString */
/* loaded from: classes6.dex */
public final /* data */ class EGDSTeamOverlayContentAttributes {

    /* renamed from: c */
    public static final int f175733c = 0;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final EGDSTeamOverlayMidSectionContentAttributes overlayMidSectionContentAttributes;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final EGDSTeamOverlayFooterContentAttributes overlayFooterContentAttributes;

    public EGDSTeamOverlayContentAttributes() {
        this(null, null, null, 7, null);
    }

    /* renamed from: a, reason: from getter */
    public final EGDSTeamOverlayFooterContentAttributes getOverlayFooterContentAttributes() {
        return this.overlayFooterContentAttributes;
    }

    /* renamed from: b */
    public final C43831h m137687b() {
        return null;
    }

    /* renamed from: c, reason: from getter */
    public final EGDSTeamOverlayMidSectionContentAttributes getOverlayMidSectionContentAttributes() {
        return this.overlayMidSectionContentAttributes;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSTeamOverlayContentAttributes)) {
            return false;
        }
        EGDSTeamOverlayContentAttributes eGDSTeamOverlayContentAttributes = (EGDSTeamOverlayContentAttributes) other;
        eGDSTeamOverlayContentAttributes.getClass();
        return Intrinsics.m123810e(null, null) && Intrinsics.m123810e(this.overlayMidSectionContentAttributes, eGDSTeamOverlayContentAttributes.overlayMidSectionContentAttributes) && Intrinsics.m123810e(this.overlayFooterContentAttributes, eGDSTeamOverlayContentAttributes.overlayFooterContentAttributes);
    }

    public int hashCode() {
        EGDSTeamOverlayMidSectionContentAttributes eGDSTeamOverlayMidSectionContentAttributes = this.overlayMidSectionContentAttributes;
        int iHashCode = (eGDSTeamOverlayMidSectionContentAttributes == null ? 0 : eGDSTeamOverlayMidSectionContentAttributes.hashCode()) * 31;
        EGDSTeamOverlayFooterContentAttributes eGDSTeamOverlayFooterContentAttributes = this.overlayFooterContentAttributes;
        return iHashCode + (eGDSTeamOverlayFooterContentAttributes != null ? eGDSTeamOverlayFooterContentAttributes.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EGDSTeamOverlayContentAttributes(overlayHeaderContentAttributes=" + ((Object) null) + ", overlayMidSectionContentAttributes=" + this.overlayMidSectionContentAttributes + ", overlayFooterContentAttributes=" + this.overlayFooterContentAttributes + ")";
    }

    public EGDSTeamOverlayContentAttributes(C43831h c43831h, EGDSTeamOverlayMidSectionContentAttributes eGDSTeamOverlayMidSectionContentAttributes, EGDSTeamOverlayFooterContentAttributes eGDSTeamOverlayFooterContentAttributes) {
        this.overlayMidSectionContentAttributes = eGDSTeamOverlayMidSectionContentAttributes;
        this.overlayFooterContentAttributes = eGDSTeamOverlayFooterContentAttributes;
    }

    public /* synthetic */ EGDSTeamOverlayContentAttributes(C43831h c43831h, EGDSTeamOverlayMidSectionContentAttributes eGDSTeamOverlayMidSectionContentAttributes, EGDSTeamOverlayFooterContentAttributes eGDSTeamOverlayFooterContentAttributes, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : c43831h, (i14 & 2) != 0 ? null : eGDSTeamOverlayMidSectionContentAttributes, (i14 & 4) != 0 ? null : eGDSTeamOverlayFooterContentAttributes);
    }
}
