package c02;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md3.AbstractC52073a;
import org.jetbrains.annotations.NotNull;

/* compiled from: CommonCardContentSizeConfig.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0013\u0010\u0016R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016¨\u0006\u0019"}, m122960d2 = {"Lc02/h;", "", "Lmd3/a;", "titleStyle", "ratingStyle", "leadPriceStyle", "sharedUiLeadPriceStyle", "<init>", "(Lmd3/a;Lmd3/a;Lmd3/a;Lmd3/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd3/a;", "d", "()Lmd3/a;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: c02.h, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class ContentSizeStyle {

    /* renamed from: e */
    public static final int f37928e = AbstractC52073a.f208120e;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC52073a titleStyle;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC52073a ratingStyle;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC52073a leadPriceStyle;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final AbstractC52073a sharedUiLeadPriceStyle;

    public ContentSizeStyle(@NotNull AbstractC52073a titleStyle, @NotNull AbstractC52073a ratingStyle, @NotNull AbstractC52073a leadPriceStyle, AbstractC52073a abstractC52073a) {
        Intrinsics.checkNotNullParameter(titleStyle, "titleStyle");
        Intrinsics.checkNotNullParameter(ratingStyle, "ratingStyle");
        Intrinsics.checkNotNullParameter(leadPriceStyle, "leadPriceStyle");
        this.titleStyle = titleStyle;
        this.ratingStyle = ratingStyle;
        this.leadPriceStyle = leadPriceStyle;
        this.sharedUiLeadPriceStyle = abstractC52073a;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final AbstractC52073a getLeadPriceStyle() {
        return this.leadPriceStyle;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final AbstractC52073a getRatingStyle() {
        return this.ratingStyle;
    }

    /* renamed from: c, reason: from getter */
    public final AbstractC52073a getSharedUiLeadPriceStyle() {
        return this.sharedUiLeadPriceStyle;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final AbstractC52073a getTitleStyle() {
        return this.titleStyle;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContentSizeStyle)) {
            return false;
        }
        ContentSizeStyle contentSizeStyle = (ContentSizeStyle) other;
        return Intrinsics.m123810e(this.titleStyle, contentSizeStyle.titleStyle) && Intrinsics.m123810e(this.ratingStyle, contentSizeStyle.ratingStyle) && Intrinsics.m123810e(this.leadPriceStyle, contentSizeStyle.leadPriceStyle) && Intrinsics.m123810e(this.sharedUiLeadPriceStyle, contentSizeStyle.sharedUiLeadPriceStyle);
    }

    public int hashCode() {
        int iHashCode = ((((this.titleStyle.hashCode() * 31) + this.ratingStyle.hashCode()) * 31) + this.leadPriceStyle.hashCode()) * 31;
        AbstractC52073a abstractC52073a = this.sharedUiLeadPriceStyle;
        return iHashCode + (abstractC52073a == null ? 0 : abstractC52073a.hashCode());
    }

    @NotNull
    public String toString() {
        return "ContentSizeStyle(titleStyle=" + this.titleStyle + ", ratingStyle=" + this.ratingStyle + ", leadPriceStyle=" + this.leadPriceStyle + ", sharedUiLeadPriceStyle=" + this.sharedUiLeadPriceStyle + ")";
    }
}
