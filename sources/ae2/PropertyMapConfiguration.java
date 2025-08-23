package ae2;

import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.material.C2749h3;
import com.expedia.android.maps.api.configuration.EGMapConfiguration;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PropertyMapConfiguration.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001d\u0010\u001bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001a\u001a\u0004\b#\u0010\u001bR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001a\u001a\u0004\b\u001e\u0010\u001bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001d\u0010$\u001a\u0004\b\u001c\u0010%R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b&\u0010(R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u001a\u001a\u0004\b\"\u0010\u001b¨\u0006)"}, m122960d2 = {"Lae2/x0;", "", "", "checkMarkerWithListCards", "searchThisAreaEnabled", "Landroidx/compose/foundation/layout/f1;", "mapPadding", "updateCameraOnPaddingUpdate", "fromPackages", "Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;", "configuration", "Landroidx/compose/material/h3;", "snackbarHostState", "handleLoadingStateInternally", "<init>", "(ZZLandroidx/compose/foundation/layout/f1;ZZLcom/expedia/android/maps/api/configuration/EGMapConfiguration;Landroidx/compose/material/h3;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "()Z", "b", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroidx/compose/foundation/layout/f1;", "e", "()Landroidx/compose/foundation/layout/f1;", "d", "h", "Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;", "()Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;", "g", "Landroidx/compose/material/h3;", "()Landroidx/compose/material/h3;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ae2.x0, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class PropertyMapConfiguration {

    /* renamed from: i */
    public static final int f3629i = 0;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean checkMarkerWithListCards;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean searchThisAreaEnabled;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final InterfaceC2006f1 mapPadding;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean updateCameraOnPaddingUpdate;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean fromPackages;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final EGMapConfiguration configuration;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final C2749h3 snackbarHostState;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final boolean handleLoadingStateInternally;

    public PropertyMapConfiguration() {
        this(false, false, null, false, false, null, null, false, SuggestionResultType.REGION, null);
    }

    /* renamed from: a, reason: from getter */
    public final boolean getCheckMarkerWithListCards() {
        return this.checkMarkerWithListCards;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EGMapConfiguration getConfiguration() {
        return this.configuration;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getFromPackages() {
        return this.fromPackages;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getHandleLoadingStateInternally() {
        return this.handleLoadingStateInternally;
    }

    /* renamed from: e, reason: from getter */
    public final InterfaceC2006f1 getMapPadding() {
        return this.mapPadding;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PropertyMapConfiguration)) {
            return false;
        }
        PropertyMapConfiguration propertyMapConfiguration = (PropertyMapConfiguration) other;
        return this.checkMarkerWithListCards == propertyMapConfiguration.checkMarkerWithListCards && this.searchThisAreaEnabled == propertyMapConfiguration.searchThisAreaEnabled && Intrinsics.m123810e(this.mapPadding, propertyMapConfiguration.mapPadding) && this.updateCameraOnPaddingUpdate == propertyMapConfiguration.updateCameraOnPaddingUpdate && this.fromPackages == propertyMapConfiguration.fromPackages && Intrinsics.m123810e(this.configuration, propertyMapConfiguration.configuration) && Intrinsics.m123810e(this.snackbarHostState, propertyMapConfiguration.snackbarHostState) && this.handleLoadingStateInternally == propertyMapConfiguration.handleLoadingStateInternally;
    }

    /* renamed from: f, reason: from getter */
    public final boolean getSearchThisAreaEnabled() {
        return this.searchThisAreaEnabled;
    }

    /* renamed from: g, reason: from getter */
    public final C2749h3 getSnackbarHostState() {
        return this.snackbarHostState;
    }

    /* renamed from: h, reason: from getter */
    public final boolean getUpdateCameraOnPaddingUpdate() {
        return this.updateCameraOnPaddingUpdate;
    }

    public int hashCode() {
        int iHashCode = ((Boolean.hashCode(this.checkMarkerWithListCards) * 31) + Boolean.hashCode(this.searchThisAreaEnabled)) * 31;
        InterfaceC2006f1 interfaceC2006f1 = this.mapPadding;
        int iHashCode2 = (((((((iHashCode + (interfaceC2006f1 == null ? 0 : interfaceC2006f1.hashCode())) * 31) + Boolean.hashCode(this.updateCameraOnPaddingUpdate)) * 31) + Boolean.hashCode(this.fromPackages)) * 31) + this.configuration.hashCode()) * 31;
        C2749h3 c2749h3 = this.snackbarHostState;
        return ((iHashCode2 + (c2749h3 != null ? c2749h3.hashCode() : 0)) * 31) + Boolean.hashCode(this.handleLoadingStateInternally);
    }

    @NotNull
    public String toString() {
        return "PropertyMapConfiguration(checkMarkerWithListCards=" + this.checkMarkerWithListCards + ", searchThisAreaEnabled=" + this.searchThisAreaEnabled + ", mapPadding=" + this.mapPadding + ", updateCameraOnPaddingUpdate=" + this.updateCameraOnPaddingUpdate + ", fromPackages=" + this.fromPackages + ", configuration=" + this.configuration + ", snackbarHostState=" + this.snackbarHostState + ", handleLoadingStateInternally=" + this.handleLoadingStateInternally + ")";
    }

    public PropertyMapConfiguration(boolean z14, boolean z15, InterfaceC2006f1 interfaceC2006f1, boolean z16, boolean z17, @NotNull EGMapConfiguration configuration, C2749h3 c2749h3, boolean z18) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        this.checkMarkerWithListCards = z14;
        this.searchThisAreaEnabled = z15;
        this.mapPadding = interfaceC2006f1;
        this.updateCameraOnPaddingUpdate = z16;
        this.fromPackages = z17;
        this.configuration = configuration;
        this.snackbarHostState = c2749h3;
        this.handleLoadingStateInternally = z18;
    }

    public /* synthetic */ PropertyMapConfiguration(boolean z14, boolean z15, InterfaceC2006f1 interfaceC2006f1, boolean z16, boolean z17, EGMapConfiguration eGMapConfiguration, C2749h3 c2749h3, boolean z18, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? true : z14, (i14 & 2) != 0 ? true : z15, (i14 & 4) != 0 ? null : interfaceC2006f1, (i14 & 8) == 0 ? z16 : true, (i14 & 16) != 0 ? false : z17, (i14 & 32) != 0 ? new EGMapConfiguration(0.0f, null, null, false, false, 0, 0, 0, 0, 0, 0, 0.0f, 0.0f, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, 511, null) : eGMapConfiguration, (i14 & 64) == 0 ? c2749h3 : null, (i14 & 128) != 0 ? false : z18);
    }
}
