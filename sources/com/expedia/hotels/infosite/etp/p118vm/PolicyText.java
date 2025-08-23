package com.expedia.hotels.infosite.etp.p118vm;

import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ETPPriceOptionViewModel.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0003\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0003\u0010\b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/hotels/infosite/etp/vm/PolicyText;", "", TextNodeElement.JSON_PROPERTY_TEXT, "", OTUXParamsKeys.OT_UX_TEXT_COLOR, "", IconElement.JSON_PROPERTY_ICON, MJExtensionShareKt.SHARE_TRIP_ICON_DESCRIPTION, "style", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;I)V", "getText", "()Ljava/lang/String;", "getTextColor", "()I", "getIcon", "getIconDescription", "getStyle", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class PolicyText {
    public static final int $stable = 0;

    @NotNull
    private final String icon;

    @NotNull
    private final String iconDescription;
    private final int style;

    @NotNull
    private final String text;
    private final int textColor;

    public PolicyText(@NotNull String text, int i14, @NotNull String icon, @NotNull String iconDescription, int i15) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(iconDescription, "iconDescription");
        this.text = text;
        this.textColor = i14;
        this.icon = icon;
        this.iconDescription = iconDescription;
        this.style = i15;
    }

    public static /* synthetic */ PolicyText copy$default(PolicyText policyText, String str, int i14, String str2, String str3, int i15, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            str = policyText.text;
        }
        if ((i16 & 2) != 0) {
            i14 = policyText.textColor;
        }
        if ((i16 & 4) != 0) {
            str2 = policyText.icon;
        }
        if ((i16 & 8) != 0) {
            str3 = policyText.iconDescription;
        }
        if ((i16 & 16) != 0) {
            i15 = policyText.style;
        }
        int i17 = i15;
        String str4 = str2;
        return policyText.copy(str, i14, str4, str3, i17);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: component2, reason: from getter */
    public final int getTextColor() {
        return this.textColor;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getIconDescription() {
        return this.iconDescription;
    }

    /* renamed from: component5, reason: from getter */
    public final int getStyle() {
        return this.style;
    }

    @NotNull
    public final PolicyText copy(@NotNull String text, int textColor, @NotNull String icon, @NotNull String iconDescription, int style) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(iconDescription, "iconDescription");
        return new PolicyText(text, textColor, icon, iconDescription, style);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PolicyText)) {
            return false;
        }
        PolicyText policyText = (PolicyText) other;
        return Intrinsics.m123810e(this.text, policyText.text) && this.textColor == policyText.textColor && Intrinsics.m123810e(this.icon, policyText.icon) && Intrinsics.m123810e(this.iconDescription, policyText.iconDescription) && this.style == policyText.style;
    }

    @NotNull
    public final String getIcon() {
        return this.icon;
    }

    @NotNull
    public final String getIconDescription() {
        return this.iconDescription;
    }

    public final int getStyle() {
        return this.style;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public final int getTextColor() {
        return this.textColor;
    }

    public int hashCode() {
        return (((((((this.text.hashCode() * 31) + Integer.hashCode(this.textColor)) * 31) + this.icon.hashCode()) * 31) + this.iconDescription.hashCode()) * 31) + Integer.hashCode(this.style);
    }

    @NotNull
    public String toString() {
        return "PolicyText(text=" + this.text + ", textColor=" + this.textColor + ", icon=" + this.icon + ", iconDescription=" + this.iconDescription + ", style=" + this.style + ")";
    }

    public /* synthetic */ PolicyText(String str, int i14, String str2, String str3, int i15, int i16, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i16 & 2) != 0 ? C18515R.color.text__secondary__text_color : i14, (i16 & 4) != 0 ? "" : str2, (i16 & 8) != 0 ? "" : str3, (i16 & 16) != 0 ? C10001R.style.Core_Text_200_LightColor : i15);
    }
}
