package ie3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSTeamSegmentedControlsOptions.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001e\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJD\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0015\u001a\u0004\b\u0016\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0015\u001a\u0004\b\u001b\u0010\u000fR \u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0019\u0010\u0015\u0012\u0004\b\"\u0010#\u001a\u0004\b!\u0010\u000f¨\u0006$"}, m122960d2 = {"Lie3/a;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "", IconElement.JSON_PROPERTY_ICON, "", "enabled", Constants.HOTEL_FILTER_ACCESSIBILITY, "contentDescription", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;ZLjava/lang/String;Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/Integer;ZLjava/lang/String;Ljava/lang/String;)Lie3/a;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", PhoneLaunchActivity.TAG, "b", "Ljava/lang/Integer;", "e", "()Ljava/lang/Integer;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "d", "()Z", "setEnabled", "(Z)V", "getContentDescription", "getContentDescription$annotations", "()V", "lodging_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ie3.a, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class EGDSTeamSegmentedControlsOptions {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String text;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final Integer icon;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public boolean enabled;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String accessibility;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String contentDescription;

    public EGDSTeamSegmentedControlsOptions(@NotNull String text, Integer num, boolean z14, @NotNull String accessibility, @NotNull String contentDescription) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(accessibility, "accessibility");
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        this.text = text;
        this.icon = num;
        this.enabled = z14;
        this.accessibility = accessibility;
        this.contentDescription = contentDescription;
    }

    /* renamed from: b */
    public static /* synthetic */ EGDSTeamSegmentedControlsOptions m101848b(EGDSTeamSegmentedControlsOptions eGDSTeamSegmentedControlsOptions, String str, Integer num, boolean z14, String str2, String str3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = eGDSTeamSegmentedControlsOptions.text;
        }
        if ((i14 & 2) != 0) {
            num = eGDSTeamSegmentedControlsOptions.icon;
        }
        if ((i14 & 4) != 0) {
            z14 = eGDSTeamSegmentedControlsOptions.enabled;
        }
        if ((i14 & 8) != 0) {
            str2 = eGDSTeamSegmentedControlsOptions.accessibility;
        }
        if ((i14 & 16) != 0) {
            str3 = eGDSTeamSegmentedControlsOptions.contentDescription;
        }
        String str4 = str3;
        boolean z15 = z14;
        return eGDSTeamSegmentedControlsOptions.m101849a(str, num, z15, str2, str4);
    }

    @NotNull
    /* renamed from: a */
    public final EGDSTeamSegmentedControlsOptions m101849a(@NotNull String text, Integer icon, boolean enabled, @NotNull String accessibility, @NotNull String contentDescription) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(accessibility, "accessibility");
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        return new EGDSTeamSegmentedControlsOptions(text, icon, enabled, accessibility, contentDescription);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* renamed from: e, reason: from getter */
    public final Integer getIcon() {
        return this.icon;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSTeamSegmentedControlsOptions)) {
            return false;
        }
        EGDSTeamSegmentedControlsOptions eGDSTeamSegmentedControlsOptions = (EGDSTeamSegmentedControlsOptions) other;
        return Intrinsics.m123810e(this.text, eGDSTeamSegmentedControlsOptions.text) && Intrinsics.m123810e(this.icon, eGDSTeamSegmentedControlsOptions.icon) && this.enabled == eGDSTeamSegmentedControlsOptions.enabled && Intrinsics.m123810e(this.accessibility, eGDSTeamSegmentedControlsOptions.accessibility) && Intrinsics.m123810e(this.contentDescription, eGDSTeamSegmentedControlsOptions.contentDescription);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        Integer num = this.icon;
        return ((((((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + Boolean.hashCode(this.enabled)) * 31) + this.accessibility.hashCode()) * 31) + this.contentDescription.hashCode();
    }

    @NotNull
    public String toString() {
        return "EGDSTeamSegmentedControlsOptions(text=" + this.text + ", icon=" + this.icon + ", enabled=" + this.enabled + ", accessibility=" + this.accessibility + ", contentDescription=" + this.contentDescription + ")";
    }

    public /* synthetic */ EGDSTeamSegmentedControlsOptions(String str, Integer num, boolean z14, String str2, String str3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, num, (i14 & 4) != 0 ? true : z14, str2, (i14 & 16) != 0 ? "" : str3);
    }
}
