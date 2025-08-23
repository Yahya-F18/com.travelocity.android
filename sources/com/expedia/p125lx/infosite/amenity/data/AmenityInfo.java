package com.expedia.p125lx.infosite.amenity.data;

import com.expediagroup.egds.tokens.AbstractC18527l;
import com.expediagroup.egds.tokens.C18515R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AmenityInfo.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\rJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\rJ\u0010\u0010\u0012\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013JB\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u00022\b\b\u0003\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u000fJ\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\rJ\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b \u0010\rR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b!\u0010\rR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\"\u001a\u0004\b#\u0010\u0013¨\u0006$"}, m122960d2 = {"Lcom/expedia/lx/infosite/amenity/data/AmenityInfo;", "", "", "drawableResId", "", "amenityName", "iconTintColor", OTUXParamsKeys.OT_UX_TEXT_COLOR, "Lcom/expediagroup/egds/tokens/l;", "textTypeface", "<init>", "(ILjava/lang/String;IILcom/expediagroup/egds/tokens/l;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "()Lcom/expediagroup/egds/tokens/l;", "copy", "(ILjava/lang/String;IILcom/expediagroup/egds/tokens/l;)Lcom/expedia/lx/infosite/amenity/data/AmenityInfo;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getDrawableResId", "Ljava/lang/String;", "getAmenityName", "getIconTintColor", "getTextColor", "Lcom/expediagroup/egds/tokens/l;", "getTextTypeface", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class AmenityInfo {
    public static final int $stable = AbstractC18527l.f60334b;

    @NotNull
    private final String amenityName;
    private final int drawableResId;
    private final int iconTintColor;
    private final int textColor;

    @NotNull
    private final AbstractC18527l textTypeface;

    public AmenityInfo(int i14, @NotNull String amenityName, int i15, int i16, @NotNull AbstractC18527l textTypeface) {
        Intrinsics.checkNotNullParameter(amenityName, "amenityName");
        Intrinsics.checkNotNullParameter(textTypeface, "textTypeface");
        this.drawableResId = i14;
        this.amenityName = amenityName;
        this.iconTintColor = i15;
        this.textColor = i16;
        this.textTypeface = textTypeface;
    }

    public static /* synthetic */ AmenityInfo copy$default(AmenityInfo amenityInfo, int i14, String str, int i15, int i16, AbstractC18527l abstractC18527l, int i17, Object obj) {
        if ((i17 & 1) != 0) {
            i14 = amenityInfo.drawableResId;
        }
        if ((i17 & 2) != 0) {
            str = amenityInfo.amenityName;
        }
        if ((i17 & 4) != 0) {
            i15 = amenityInfo.iconTintColor;
        }
        if ((i17 & 8) != 0) {
            i16 = amenityInfo.textColor;
        }
        if ((i17 & 16) != 0) {
            abstractC18527l = amenityInfo.textTypeface;
        }
        AbstractC18527l abstractC18527l2 = abstractC18527l;
        int i18 = i15;
        return amenityInfo.copy(i14, str, i18, i16, abstractC18527l2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getDrawableResId() {
        return this.drawableResId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getAmenityName() {
        return this.amenityName;
    }

    /* renamed from: component3, reason: from getter */
    public final int getIconTintColor() {
        return this.iconTintColor;
    }

    /* renamed from: component4, reason: from getter */
    public final int getTextColor() {
        return this.textColor;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final AbstractC18527l getTextTypeface() {
        return this.textTypeface;
    }

    @NotNull
    public final AmenityInfo copy(int drawableResId, @NotNull String amenityName, int iconTintColor, int textColor, @NotNull AbstractC18527l textTypeface) {
        Intrinsics.checkNotNullParameter(amenityName, "amenityName");
        Intrinsics.checkNotNullParameter(textTypeface, "textTypeface");
        return new AmenityInfo(drawableResId, amenityName, iconTintColor, textColor, textTypeface);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AmenityInfo)) {
            return false;
        }
        AmenityInfo amenityInfo = (AmenityInfo) other;
        return this.drawableResId == amenityInfo.drawableResId && Intrinsics.m123810e(this.amenityName, amenityInfo.amenityName) && this.iconTintColor == amenityInfo.iconTintColor && this.textColor == amenityInfo.textColor && Intrinsics.m123810e(this.textTypeface, amenityInfo.textTypeface);
    }

    @NotNull
    public final String getAmenityName() {
        return this.amenityName;
    }

    public final int getDrawableResId() {
        return this.drawableResId;
    }

    public final int getIconTintColor() {
        return this.iconTintColor;
    }

    public final int getTextColor() {
        return this.textColor;
    }

    @NotNull
    public final AbstractC18527l getTextTypeface() {
        return this.textTypeface;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.drawableResId) * 31) + this.amenityName.hashCode()) * 31) + Integer.hashCode(this.iconTintColor)) * 31) + Integer.hashCode(this.textColor)) * 31) + this.textTypeface.hashCode();
    }

    @NotNull
    public String toString() {
        return "AmenityInfo(drawableResId=" + this.drawableResId + ", amenityName=" + this.amenityName + ", iconTintColor=" + this.iconTintColor + ", textColor=" + this.textColor + ", textTypeface=" + this.textTypeface + ")";
    }

    public /* synthetic */ AmenityInfo(int i14, String str, int i15, int i16, AbstractC18527l abstractC18527l, int i17, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14, str, (i17 & 4) != 0 ? C18515R.color.text_default : i15, (i17 & 8) != 0 ? C18515R.color.text_default : i16, abstractC18527l);
    }
}
