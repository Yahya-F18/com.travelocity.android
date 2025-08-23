package i12;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.Image;
import ke.UiLinkAction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p410ll.EGDSPlainText;
import p714wr.EGDSHeadingFragment;
import p714wr.EGDSParagraphFragment;

/* compiled from: EgMagazineData.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b#\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010,\u001a\u0004\b(\u0010-R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b*\u0010.\u001a\u0004\b\u001d\u0010/R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b&\u00100\u001a\u0004\b!\u00101¨\u00062"}, m122960d2 = {"Li12/b;", "", "Lke/c2;", "magazineCardImage", "", "Li12/a;", "magazineCardBadges", "Lwr/z;", "magazineCardTitle", "Lll/s0;", "magazineCardSubTitle", "Lwr/e0;", "magazineCardDescription", "Lke/s3;", "magazineCardAction", "Lke/l;", "magazineCardAnalytics", "<init>", "(Lke/c2;Ljava/util/List;Lwr/z;Lll/s0;Lwr/e0;Lke/s3;Lke/l;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lke/c2;", "e", "()Lke/c2;", "b", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "Lwr/z;", "g", "()Lwr/z;", "d", "Lll/s0;", PhoneLaunchActivity.TAG, "()Lll/s0;", "Lwr/e0;", "()Lwr/e0;", "Lke/s3;", "()Lke/s3;", "Lke/l;", "()Lke/l;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: i12.b, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class EGMagazineCards {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final Image magazineCardImage;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<EGMagazineBadges> magazineCardBadges;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final EGDSHeadingFragment magazineCardTitle;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final EGDSPlainText magazineCardSubTitle;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final EGDSParagraphFragment magazineCardDescription;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final UiLinkAction magazineCardAction;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final ClientSideAnalytics magazineCardAnalytics;

    public EGMagazineCards(Image image, @NotNull List<EGMagazineBadges> magazineCardBadges, @NotNull EGDSHeadingFragment magazineCardTitle, EGDSPlainText eGDSPlainText, EGDSParagraphFragment eGDSParagraphFragment, @NotNull UiLinkAction magazineCardAction, @NotNull ClientSideAnalytics magazineCardAnalytics) {
        Intrinsics.checkNotNullParameter(magazineCardBadges, "magazineCardBadges");
        Intrinsics.checkNotNullParameter(magazineCardTitle, "magazineCardTitle");
        Intrinsics.checkNotNullParameter(magazineCardAction, "magazineCardAction");
        Intrinsics.checkNotNullParameter(magazineCardAnalytics, "magazineCardAnalytics");
        this.magazineCardImage = image;
        this.magazineCardBadges = magazineCardBadges;
        this.magazineCardTitle = magazineCardTitle;
        this.magazineCardSubTitle = eGDSPlainText;
        this.magazineCardDescription = eGDSParagraphFragment;
        this.magazineCardAction = magazineCardAction;
        this.magazineCardAnalytics = magazineCardAnalytics;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final UiLinkAction getMagazineCardAction() {
        return this.magazineCardAction;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ClientSideAnalytics getMagazineCardAnalytics() {
        return this.magazineCardAnalytics;
    }

    @NotNull
    /* renamed from: c */
    public final List<EGMagazineBadges> m99376c() {
        return this.magazineCardBadges;
    }

    /* renamed from: d, reason: from getter */
    public final EGDSParagraphFragment getMagazineCardDescription() {
        return this.magazineCardDescription;
    }

    /* renamed from: e, reason: from getter */
    public final Image getMagazineCardImage() {
        return this.magazineCardImage;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGMagazineCards)) {
            return false;
        }
        EGMagazineCards eGMagazineCards = (EGMagazineCards) other;
        return Intrinsics.m123810e(this.magazineCardImage, eGMagazineCards.magazineCardImage) && Intrinsics.m123810e(this.magazineCardBadges, eGMagazineCards.magazineCardBadges) && Intrinsics.m123810e(this.magazineCardTitle, eGMagazineCards.magazineCardTitle) && Intrinsics.m123810e(this.magazineCardSubTitle, eGMagazineCards.magazineCardSubTitle) && Intrinsics.m123810e(this.magazineCardDescription, eGMagazineCards.magazineCardDescription) && Intrinsics.m123810e(this.magazineCardAction, eGMagazineCards.magazineCardAction) && Intrinsics.m123810e(this.magazineCardAnalytics, eGMagazineCards.magazineCardAnalytics);
    }

    /* renamed from: f, reason: from getter */
    public final EGDSPlainText getMagazineCardSubTitle() {
        return this.magazineCardSubTitle;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final EGDSHeadingFragment getMagazineCardTitle() {
        return this.magazineCardTitle;
    }

    public int hashCode() {
        Image image = this.magazineCardImage;
        int iHashCode = (((((image == null ? 0 : image.hashCode()) * 31) + this.magazineCardBadges.hashCode()) * 31) + this.magazineCardTitle.hashCode()) * 31;
        EGDSPlainText eGDSPlainText = this.magazineCardSubTitle;
        int iHashCode2 = (iHashCode + (eGDSPlainText == null ? 0 : eGDSPlainText.hashCode())) * 31;
        EGDSParagraphFragment eGDSParagraphFragment = this.magazineCardDescription;
        return ((((iHashCode2 + (eGDSParagraphFragment != null ? eGDSParagraphFragment.hashCode() : 0)) * 31) + this.magazineCardAction.hashCode()) * 31) + this.magazineCardAnalytics.hashCode();
    }

    @NotNull
    public String toString() {
        return "EGMagazineCards(magazineCardImage=" + this.magazineCardImage + ", magazineCardBadges=" + this.magazineCardBadges + ", magazineCardTitle=" + this.magazineCardTitle + ", magazineCardSubTitle=" + this.magazineCardSubTitle + ", magazineCardDescription=" + this.magazineCardDescription + ", magazineCardAction=" + this.magazineCardAction + ", magazineCardAnalytics=" + this.magazineCardAnalytics + ")";
    }
}
