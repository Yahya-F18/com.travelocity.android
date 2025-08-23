package gr1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProximityState.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b!\b\u0087\b\u0018\u00002\u00020\u0001Bß\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0004\u0012\u0006\u0010\u0013\u001a\u00020\u0004\u0012\u0006\u0010\u0014\u001a\u00020\u000e\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0010\u0012\u0006\u0010\u0016\u001a\u00020\u0004\u0012\u0006\u0010\u0017\u001a\u00020\u0004\u0012\u0006\u0010\u0018\u001a\u00020\u0004\u0012\u0006\u0010\u0019\u001a\u00020\u0004\u0012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u0010\u0012\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0010\u0012\u0006\u0010\u001c\u001a\u00020\u0004\u0012\u0006\u0010\u001d\u001a\u00020\u0004¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b,\u0010!R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b.\u0010-\u001a\u0004\b(\u0010!R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b*\u0010-\u001a\u0004\b/\u0010!R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b0\u0010-\u001a\u0004\b1\u0010!R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b2\u0010-\u001a\u0004\b3\u0010!R\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b4\u0010-\u001a\u0004\b5\u0010!R\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b6\u0010-\u001a\u0004\b7\u0010!R\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b8\u0010-\u001a\u0004\b9\u0010!R\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b1\u0010-\u001a\u0004\b:\u0010!R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b/\u0010;\u001a\u0004\b0\u0010#R\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u00108\u0006¢\u0006\f\n\u0004\b3\u0010<\u001a\u0004\b=\u0010>R\u0017\u0010\u0012\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b?\u0010-\u001a\u0004\b@\u0010!R\u0017\u0010\u0013\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bA\u0010-\u001a\u0004\bB\u0010!R\u0017\u0010\u0014\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b7\u0010;\u001a\u0004\b.\u0010#R\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u00108\u0006¢\u0006\f\n\u0004\b5\u0010<\u001a\u0004\b8\u0010>R\u0017\u0010\u0016\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bC\u0010-\u001a\u0004\b4\u0010!R\u0017\u0010\u0017\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bD\u0010-\u001a\u0004\b2\u0010!R\u0017\u0010\u0018\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b:\u0010-\u001a\u0004\bD\u0010!R\u0017\u0010\u0019\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b9\u0010-\u001a\u0004\bC\u0010!R\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u00108\u0006¢\u0006\f\n\u0004\bB\u0010<\u001a\u0004\bE\u0010>R\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00108\u0006¢\u0006\f\n\u0004\b@\u0010<\u001a\u0004\b6\u0010>R\u0017\u0010\u001c\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bE\u0010-\u001a\u0004\b?\u0010!R\u0017\u0010\u001d\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b=\u0010-\u001a\u0004\bA\u0010!¨\u0006F"}, m122960d2 = {"Lgr1/p;", "", "Lgr1/v;", "defaultTravelType", "", "collapsedWalkTimeLabel", "collapsedDriveTimeLabel", "editButtonText", "editButtonContentDescription", "offLabel", "toggleTitle", "toggleDescription", "travelTimeEnabledToggleContentDescription", "travelTimeDisabledToggleContentDescription", "", "defaultWalkTimeOption", "", "walkTimeOptions", "walkButtonTitle", "walkButtonContentDescription", "defaultDriveTimeOption", "driveTimeOptions", "driveButtonTitle", "driveButtonContentDescription", "transitTimeLabel", "transitTimeContentDescription", "walkPolygons", "drivePolygons", "polygonUpdatedAnnouncementMode0", "polygonUpdatedAnnouncementMode1", "<init>", "(Lgr1/v;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lgr1/v;", "d", "()Lgr1/v;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "k", "e", "j", PhoneLaunchActivity.TAG, "l", "g", "p", "h", "o", "i", "t", "s", "I", "Ljava/util/List;", "x", "()Ljava/util/List;", "m", Defaults.ABLY_VERSION_PARAM, "n", "u", "q", "r", "w", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gr1.p, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class ProximityData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC30611v defaultTravelType;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String collapsedWalkTimeLabel;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String collapsedDriveTimeLabel;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String editButtonText;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String editButtonContentDescription;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String offLabel;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String toggleTitle;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final String toggleDescription;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final String travelTimeEnabledToggleContentDescription;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final String travelTimeDisabledToggleContentDescription;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final int defaultWalkTimeOption;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> walkTimeOptions;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @NotNull
    public final String walkButtonTitle;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    @NotNull
    public final String walkButtonContentDescription;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final int defaultDriveTimeOption;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> driveTimeOptions;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    @NotNull
    public final String driveButtonTitle;

    /* renamed from: r, reason: from kotlin metadata and from toString */
    @NotNull
    public final String driveButtonContentDescription;

    /* renamed from: s, reason: from kotlin metadata and from toString */
    @NotNull
    public final String transitTimeLabel;

    /* renamed from: t, reason: from kotlin metadata and from toString */
    @NotNull
    public final String transitTimeContentDescription;

    /* renamed from: u, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> walkPolygons;

    /* renamed from: v, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> drivePolygons;

    /* renamed from: w, reason: from kotlin metadata and from toString */
    @NotNull
    public final String polygonUpdatedAnnouncementMode0;

    /* renamed from: x, reason: from kotlin metadata and from toString */
    @NotNull
    public final String polygonUpdatedAnnouncementMode1;

    public ProximityData(@NotNull EnumC30611v defaultTravelType, @NotNull String collapsedWalkTimeLabel, @NotNull String collapsedDriveTimeLabel, @NotNull String editButtonText, @NotNull String editButtonContentDescription, @NotNull String offLabel, @NotNull String toggleTitle, @NotNull String toggleDescription, @NotNull String travelTimeEnabledToggleContentDescription, @NotNull String travelTimeDisabledToggleContentDescription, int i14, @NotNull List<String> walkTimeOptions, @NotNull String walkButtonTitle, @NotNull String walkButtonContentDescription, int i15, @NotNull List<String> driveTimeOptions, @NotNull String driveButtonTitle, @NotNull String driveButtonContentDescription, @NotNull String transitTimeLabel, @NotNull String transitTimeContentDescription, @NotNull List<String> walkPolygons, @NotNull List<String> drivePolygons, @NotNull String polygonUpdatedAnnouncementMode0, @NotNull String polygonUpdatedAnnouncementMode1) {
        Intrinsics.checkNotNullParameter(defaultTravelType, "defaultTravelType");
        Intrinsics.checkNotNullParameter(collapsedWalkTimeLabel, "collapsedWalkTimeLabel");
        Intrinsics.checkNotNullParameter(collapsedDriveTimeLabel, "collapsedDriveTimeLabel");
        Intrinsics.checkNotNullParameter(editButtonText, "editButtonText");
        Intrinsics.checkNotNullParameter(editButtonContentDescription, "editButtonContentDescription");
        Intrinsics.checkNotNullParameter(offLabel, "offLabel");
        Intrinsics.checkNotNullParameter(toggleTitle, "toggleTitle");
        Intrinsics.checkNotNullParameter(toggleDescription, "toggleDescription");
        Intrinsics.checkNotNullParameter(travelTimeEnabledToggleContentDescription, "travelTimeEnabledToggleContentDescription");
        Intrinsics.checkNotNullParameter(travelTimeDisabledToggleContentDescription, "travelTimeDisabledToggleContentDescription");
        Intrinsics.checkNotNullParameter(walkTimeOptions, "walkTimeOptions");
        Intrinsics.checkNotNullParameter(walkButtonTitle, "walkButtonTitle");
        Intrinsics.checkNotNullParameter(walkButtonContentDescription, "walkButtonContentDescription");
        Intrinsics.checkNotNullParameter(driveTimeOptions, "driveTimeOptions");
        Intrinsics.checkNotNullParameter(driveButtonTitle, "driveButtonTitle");
        Intrinsics.checkNotNullParameter(driveButtonContentDescription, "driveButtonContentDescription");
        Intrinsics.checkNotNullParameter(transitTimeLabel, "transitTimeLabel");
        Intrinsics.checkNotNullParameter(transitTimeContentDescription, "transitTimeContentDescription");
        Intrinsics.checkNotNullParameter(walkPolygons, "walkPolygons");
        Intrinsics.checkNotNullParameter(drivePolygons, "drivePolygons");
        Intrinsics.checkNotNullParameter(polygonUpdatedAnnouncementMode0, "polygonUpdatedAnnouncementMode0");
        Intrinsics.checkNotNullParameter(polygonUpdatedAnnouncementMode1, "polygonUpdatedAnnouncementMode1");
        this.defaultTravelType = defaultTravelType;
        this.collapsedWalkTimeLabel = collapsedWalkTimeLabel;
        this.collapsedDriveTimeLabel = collapsedDriveTimeLabel;
        this.editButtonText = editButtonText;
        this.editButtonContentDescription = editButtonContentDescription;
        this.offLabel = offLabel;
        this.toggleTitle = toggleTitle;
        this.toggleDescription = toggleDescription;
        this.travelTimeEnabledToggleContentDescription = travelTimeEnabledToggleContentDescription;
        this.travelTimeDisabledToggleContentDescription = travelTimeDisabledToggleContentDescription;
        this.defaultWalkTimeOption = i14;
        this.walkTimeOptions = walkTimeOptions;
        this.walkButtonTitle = walkButtonTitle;
        this.walkButtonContentDescription = walkButtonContentDescription;
        this.defaultDriveTimeOption = i15;
        this.driveTimeOptions = driveTimeOptions;
        this.driveButtonTitle = driveButtonTitle;
        this.driveButtonContentDescription = driveButtonContentDescription;
        this.transitTimeLabel = transitTimeLabel;
        this.transitTimeContentDescription = transitTimeContentDescription;
        this.walkPolygons = walkPolygons;
        this.drivePolygons = drivePolygons;
        this.polygonUpdatedAnnouncementMode0 = polygonUpdatedAnnouncementMode0;
        this.polygonUpdatedAnnouncementMode1 = polygonUpdatedAnnouncementMode1;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getCollapsedDriveTimeLabel() {
        return this.collapsedDriveTimeLabel;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getCollapsedWalkTimeLabel() {
        return this.collapsedWalkTimeLabel;
    }

    /* renamed from: c, reason: from getter */
    public final int getDefaultDriveTimeOption() {
        return this.defaultDriveTimeOption;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final EnumC30611v getDefaultTravelType() {
        return this.defaultTravelType;
    }

    /* renamed from: e, reason: from getter */
    public final int getDefaultWalkTimeOption() {
        return this.defaultWalkTimeOption;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProximityData)) {
            return false;
        }
        ProximityData proximityData = (ProximityData) other;
        return this.defaultTravelType == proximityData.defaultTravelType && Intrinsics.m123810e(this.collapsedWalkTimeLabel, proximityData.collapsedWalkTimeLabel) && Intrinsics.m123810e(this.collapsedDriveTimeLabel, proximityData.collapsedDriveTimeLabel) && Intrinsics.m123810e(this.editButtonText, proximityData.editButtonText) && Intrinsics.m123810e(this.editButtonContentDescription, proximityData.editButtonContentDescription) && Intrinsics.m123810e(this.offLabel, proximityData.offLabel) && Intrinsics.m123810e(this.toggleTitle, proximityData.toggleTitle) && Intrinsics.m123810e(this.toggleDescription, proximityData.toggleDescription) && Intrinsics.m123810e(this.travelTimeEnabledToggleContentDescription, proximityData.travelTimeEnabledToggleContentDescription) && Intrinsics.m123810e(this.travelTimeDisabledToggleContentDescription, proximityData.travelTimeDisabledToggleContentDescription) && this.defaultWalkTimeOption == proximityData.defaultWalkTimeOption && Intrinsics.m123810e(this.walkTimeOptions, proximityData.walkTimeOptions) && Intrinsics.m123810e(this.walkButtonTitle, proximityData.walkButtonTitle) && Intrinsics.m123810e(this.walkButtonContentDescription, proximityData.walkButtonContentDescription) && this.defaultDriveTimeOption == proximityData.defaultDriveTimeOption && Intrinsics.m123810e(this.driveTimeOptions, proximityData.driveTimeOptions) && Intrinsics.m123810e(this.driveButtonTitle, proximityData.driveButtonTitle) && Intrinsics.m123810e(this.driveButtonContentDescription, proximityData.driveButtonContentDescription) && Intrinsics.m123810e(this.transitTimeLabel, proximityData.transitTimeLabel) && Intrinsics.m123810e(this.transitTimeContentDescription, proximityData.transitTimeContentDescription) && Intrinsics.m123810e(this.walkPolygons, proximityData.walkPolygons) && Intrinsics.m123810e(this.drivePolygons, proximityData.drivePolygons) && Intrinsics.m123810e(this.polygonUpdatedAnnouncementMode0, proximityData.polygonUpdatedAnnouncementMode0) && Intrinsics.m123810e(this.polygonUpdatedAnnouncementMode1, proximityData.polygonUpdatedAnnouncementMode1);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getDriveButtonContentDescription() {
        return this.driveButtonContentDescription;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getDriveButtonTitle() {
        return this.driveButtonTitle;
    }

    @NotNull
    /* renamed from: h */
    public final List<String> m91350h() {
        return this.drivePolygons;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((((((this.defaultTravelType.hashCode() * 31) + this.collapsedWalkTimeLabel.hashCode()) * 31) + this.collapsedDriveTimeLabel.hashCode()) * 31) + this.editButtonText.hashCode()) * 31) + this.editButtonContentDescription.hashCode()) * 31) + this.offLabel.hashCode()) * 31) + this.toggleTitle.hashCode()) * 31) + this.toggleDescription.hashCode()) * 31) + this.travelTimeEnabledToggleContentDescription.hashCode()) * 31) + this.travelTimeDisabledToggleContentDescription.hashCode()) * 31) + Integer.hashCode(this.defaultWalkTimeOption)) * 31) + this.walkTimeOptions.hashCode()) * 31) + this.walkButtonTitle.hashCode()) * 31) + this.walkButtonContentDescription.hashCode()) * 31) + Integer.hashCode(this.defaultDriveTimeOption)) * 31) + this.driveTimeOptions.hashCode()) * 31) + this.driveButtonTitle.hashCode()) * 31) + this.driveButtonContentDescription.hashCode()) * 31) + this.transitTimeLabel.hashCode()) * 31) + this.transitTimeContentDescription.hashCode()) * 31) + this.walkPolygons.hashCode()) * 31) + this.drivePolygons.hashCode()) * 31) + this.polygonUpdatedAnnouncementMode0.hashCode()) * 31) + this.polygonUpdatedAnnouncementMode1.hashCode();
    }

    @NotNull
    /* renamed from: i */
    public final List<String> m91351i() {
        return this.driveTimeOptions;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final String getEditButtonContentDescription() {
        return this.editButtonContentDescription;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final String getEditButtonText() {
        return this.editButtonText;
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getOffLabel() {
        return this.offLabel;
    }

    @NotNull
    /* renamed from: m, reason: from getter */
    public final String getPolygonUpdatedAnnouncementMode0() {
        return this.polygonUpdatedAnnouncementMode0;
    }

    @NotNull
    /* renamed from: n, reason: from getter */
    public final String getPolygonUpdatedAnnouncementMode1() {
        return this.polygonUpdatedAnnouncementMode1;
    }

    @NotNull
    /* renamed from: o, reason: from getter */
    public final String getToggleDescription() {
        return this.toggleDescription;
    }

    @NotNull
    /* renamed from: p, reason: from getter */
    public final String getToggleTitle() {
        return this.toggleTitle;
    }

    @NotNull
    /* renamed from: q, reason: from getter */
    public final String getTransitTimeContentDescription() {
        return this.transitTimeContentDescription;
    }

    @NotNull
    /* renamed from: r, reason: from getter */
    public final String getTransitTimeLabel() {
        return this.transitTimeLabel;
    }

    @NotNull
    /* renamed from: s, reason: from getter */
    public final String getTravelTimeDisabledToggleContentDescription() {
        return this.travelTimeDisabledToggleContentDescription;
    }

    @NotNull
    /* renamed from: t, reason: from getter */
    public final String getTravelTimeEnabledToggleContentDescription() {
        return this.travelTimeEnabledToggleContentDescription;
    }

    @NotNull
    public String toString() {
        return "ProximityData(defaultTravelType=" + this.defaultTravelType + ", collapsedWalkTimeLabel=" + this.collapsedWalkTimeLabel + ", collapsedDriveTimeLabel=" + this.collapsedDriveTimeLabel + ", editButtonText=" + this.editButtonText + ", editButtonContentDescription=" + this.editButtonContentDescription + ", offLabel=" + this.offLabel + ", toggleTitle=" + this.toggleTitle + ", toggleDescription=" + this.toggleDescription + ", travelTimeEnabledToggleContentDescription=" + this.travelTimeEnabledToggleContentDescription + ", travelTimeDisabledToggleContentDescription=" + this.travelTimeDisabledToggleContentDescription + ", defaultWalkTimeOption=" + this.defaultWalkTimeOption + ", walkTimeOptions=" + this.walkTimeOptions + ", walkButtonTitle=" + this.walkButtonTitle + ", walkButtonContentDescription=" + this.walkButtonContentDescription + ", defaultDriveTimeOption=" + this.defaultDriveTimeOption + ", driveTimeOptions=" + this.driveTimeOptions + ", driveButtonTitle=" + this.driveButtonTitle + ", driveButtonContentDescription=" + this.driveButtonContentDescription + ", transitTimeLabel=" + this.transitTimeLabel + ", transitTimeContentDescription=" + this.transitTimeContentDescription + ", walkPolygons=" + this.walkPolygons + ", drivePolygons=" + this.drivePolygons + ", polygonUpdatedAnnouncementMode0=" + this.polygonUpdatedAnnouncementMode0 + ", polygonUpdatedAnnouncementMode1=" + this.polygonUpdatedAnnouncementMode1 + ")";
    }

    @NotNull
    /* renamed from: u, reason: from getter */
    public final String getWalkButtonContentDescription() {
        return this.walkButtonContentDescription;
    }

    @NotNull
    /* renamed from: v, reason: from getter */
    public final String getWalkButtonTitle() {
        return this.walkButtonTitle;
    }

    @NotNull
    /* renamed from: w */
    public final List<String> m91365w() {
        return this.walkPolygons;
    }

    @NotNull
    /* renamed from: x */
    public final List<String> m91366x() {
        return this.walkTimeOptions;
    }
}
