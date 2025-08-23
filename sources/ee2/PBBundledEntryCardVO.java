package ee2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PBBundledEntryCardVO.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0011R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001e\u001a\u0004\b\u001a\u0010 R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b\u001d\u0010+¨\u0006,"}, m122960d2 = {"Lee2/f;", "Ljava/io/Serializable;", "", "heading", "", "subHeadings", "Lee2/e;", "images", "Lee2/d;", "button", "Lee2/b;", "action", "Lee2/c;", "impressionAnalytics", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lee2/d;Lee2/b;Lee2/c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "Ljava/util/List;", PhoneLaunchActivity.TAG, "()Ljava/util/List;", "g", "Lee2/d;", "b", "()Lee2/d;", "h", "Lee2/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lee2/b;", "i", "Lee2/c;", "()Lee2/c;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ee2.f, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class PBBundledEntryCardVO implements Serializable {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String heading;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> subHeadings;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<PBBundledEntryCardImages> images;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final PBBundledEntryCardButton button;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final PBBundledEntryCardAction action;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final PBBundledEntryCardAnalytics impressionAnalytics;

    public PBBundledEntryCardVO(@NotNull String heading, @NotNull List<String> subHeadings, @NotNull List<PBBundledEntryCardImages> images, PBBundledEntryCardButton pBBundledEntryCardButton, PBBundledEntryCardAction pBBundledEntryCardAction, PBBundledEntryCardAnalytics pBBundledEntryCardAnalytics) {
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(subHeadings, "subHeadings");
        Intrinsics.checkNotNullParameter(images, "images");
        this.heading = heading;
        this.subHeadings = subHeadings;
        this.images = images;
        this.button = pBBundledEntryCardButton;
        this.action = pBBundledEntryCardAction;
        this.impressionAnalytics = pBBundledEntryCardAnalytics;
    }

    /* renamed from: a, reason: from getter */
    public final PBBundledEntryCardAction getAction() {
        return this.action;
    }

    /* renamed from: b, reason: from getter */
    public final PBBundledEntryCardButton getButton() {
        return this.button;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    @NotNull
    /* renamed from: d */
    public final List<PBBundledEntryCardImages> m72871d() {
        return this.images;
    }

    /* renamed from: e, reason: from getter */
    public final PBBundledEntryCardAnalytics getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PBBundledEntryCardVO)) {
            return false;
        }
        PBBundledEntryCardVO pBBundledEntryCardVO = (PBBundledEntryCardVO) other;
        return Intrinsics.m123810e(this.heading, pBBundledEntryCardVO.heading) && Intrinsics.m123810e(this.subHeadings, pBBundledEntryCardVO.subHeadings) && Intrinsics.m123810e(this.images, pBBundledEntryCardVO.images) && Intrinsics.m123810e(this.button, pBBundledEntryCardVO.button) && Intrinsics.m123810e(this.action, pBBundledEntryCardVO.action) && Intrinsics.m123810e(this.impressionAnalytics, pBBundledEntryCardVO.impressionAnalytics);
    }

    @NotNull
    /* renamed from: f */
    public final List<String> m72873f() {
        return this.subHeadings;
    }

    public int hashCode() {
        int iHashCode = ((((this.heading.hashCode() * 31) + this.subHeadings.hashCode()) * 31) + this.images.hashCode()) * 31;
        PBBundledEntryCardButton pBBundledEntryCardButton = this.button;
        int iHashCode2 = (iHashCode + (pBBundledEntryCardButton == null ? 0 : pBBundledEntryCardButton.hashCode())) * 31;
        PBBundledEntryCardAction pBBundledEntryCardAction = this.action;
        int iHashCode3 = (iHashCode2 + (pBBundledEntryCardAction == null ? 0 : pBBundledEntryCardAction.hashCode())) * 31;
        PBBundledEntryCardAnalytics pBBundledEntryCardAnalytics = this.impressionAnalytics;
        return iHashCode3 + (pBBundledEntryCardAnalytics != null ? pBBundledEntryCardAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PBBundledEntryCardVO(heading=" + this.heading + ", subHeadings=" + this.subHeadings + ", images=" + this.images + ", button=" + this.button + ", action=" + this.action + ", impressionAnalytics=" + this.impressionAnalytics + ")";
    }
}
