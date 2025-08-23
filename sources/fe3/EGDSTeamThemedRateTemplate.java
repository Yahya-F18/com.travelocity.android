package fe3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSTeamThemedRateTemplate.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001d\u001a\u0004\b\u0019\u0010\u001eR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001f\u001a\u0004\b\u0015\u0010\r¨\u0006 "}, m122960d2 = {"Lfe3/e;", "", "Lfe3/b;", "contentType", "Lfe3/c;", "priceTheme", "Lfe3/a;", "backgroundShape", "", ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, "<init>", "(Lfe3/b;Lfe3/c;Lfe3/a;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lfe3/b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lfe3/b;", "b", "Lfe3/c;", "d", "()Lfe3/c;", "Lfe3/a;", "()Lfe3/a;", "Ljava/lang/String;", "lodging_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fe3.e, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class EGDSTeamThemedRateTemplate {

    /* renamed from: e */
    public static final int f99210e = 0;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC27056b contentType;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC27057c priceTheme;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC27055a backgroundShape;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String accessibilityLabel;

    public EGDSTeamThemedRateTemplate(@NotNull EnumC27056b contentType, @NotNull EnumC27057c priceTheme, @NotNull EnumC27055a backgroundShape, String str) {
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(priceTheme, "priceTheme");
        Intrinsics.checkNotNullParameter(backgroundShape, "backgroundShape");
        this.contentType = contentType;
        this.priceTheme = priceTheme;
        this.backgroundShape = backgroundShape;
        this.accessibilityLabel = str;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibilityLabel() {
        return this.accessibilityLabel;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EnumC27055a getBackgroundShape() {
        return this.backgroundShape;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final EnumC27056b getContentType() {
        return this.contentType;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final EnumC27057c getPriceTheme() {
        return this.priceTheme;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSTeamThemedRateTemplate)) {
            return false;
        }
        EGDSTeamThemedRateTemplate eGDSTeamThemedRateTemplate = (EGDSTeamThemedRateTemplate) other;
        return this.contentType == eGDSTeamThemedRateTemplate.contentType && this.priceTheme == eGDSTeamThemedRateTemplate.priceTheme && this.backgroundShape == eGDSTeamThemedRateTemplate.backgroundShape && Intrinsics.m123810e(this.accessibilityLabel, eGDSTeamThemedRateTemplate.accessibilityLabel);
    }

    public int hashCode() {
        int iHashCode = ((((this.contentType.hashCode() * 31) + this.priceTheme.hashCode()) * 31) + this.backgroundShape.hashCode()) * 31;
        String str = this.accessibilityLabel;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "EGDSTeamThemedRateTemplate(contentType=" + this.contentType + ", priceTheme=" + this.priceTheme + ", backgroundShape=" + this.backgroundShape + ", accessibilityLabel=" + this.accessibilityLabel + ")";
    }
}
