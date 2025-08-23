package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.Coordinates;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import ef3.EGDSTeamTypeaheadCustomList;
import io.ably.lib.transport.Defaults;
import java.util.List;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.ak2;
import n10.EgdsSearchFormLocationField;
import n10.EgdsSearchFormSelectedLocation;
import n10.SearchLocationFragment;
import n10.TypeaheadInfoFragment;
import org.jetbrains.annotations.NotNull;

/* compiled from: TypeaheadData.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b>\b\u0087\b\u0018\u00002\u00020\u0001BÍ\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\u0014\b\u0002\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0016\u0012\b\b\u0002\u0010 \u001a\u00020\u0016\u0012\b\b\u0002\u0010!\u001a\u00020\u0002\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"\u0012\u0010\b\u0002\u0010%\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010\u000b\u0012\b\b\u0002\u0010&\u001a\u00020\u0016\u0012\b\b\u0002\u0010'\u001a\u00020\u0016\u0012\b\b\u0002\u0010(\u001a\u00020\u0016\u0012\b\b\u0002\u0010)\u001a\u00020\u0016\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*¢\u0006\u0004\b,\u0010-J\u0010\u0010.\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b.\u0010/J\u0010\u00100\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b0\u00101J\u001a\u00103\u001a\u00020\u00162\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b3\u00104R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u0010/R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b8\u00106\u001a\u0004\b9\u0010/R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u00101R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b=\u00106\u001a\u0004\b>\u0010/R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b?\u00106\u001a\u0004\b@\u0010/R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b7\u00106\u001a\u0004\bA\u0010/R#\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n8\u0006¢\u0006\f\n\u0004\b9\u0010B\u001a\u0004\bC\u0010DR\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006¢\u0006\f\n\u0004\bA\u0010E\u001a\u0004\bF\u0010GR\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b>\u00106\u001a\u0004\bH\u0010/R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bI\u0010SR\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u0010WR\u0017\u0010\u0018\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bO\u00106\u001a\u0004\bQ\u0010/R\u0017\u0010\u0019\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\bX\u0010U\u001a\u0004\bY\u0010WR\u0017\u0010\u001a\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\bZ\u0010U\u001a\u0004\bZ\u0010WR\u0017\u0010\u001b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bY\u00106\u001a\u0004\bX\u0010/R\u0017\u0010\u001c\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b<\u00106\u001a\u0004\b:\u0010/R\u0017\u0010\u001d\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bC\u00106\u001a\u0004\b=\u0010/R\u0017\u0010\u001e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b@\u00106\u001a\u0004\b?\u0010/R\u0017\u0010\u001f\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\bK\u0010U\u001a\u0004\b[\u0010WR\u0017\u0010 \u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\\\u0010U\u001a\u0004\b]\u0010WR\u0017\u0010!\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b]\u00106\u001a\u0004\b5\u0010/R\u0019\u0010#\u001a\u0004\u0018\u00010\"8\u0006¢\u0006\f\n\u0004\b[\u0010^\u001a\u0004\b8\u0010_R\u001f\u0010%\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b`\u0010E\u001a\u0004\bM\u0010GR\u0017\u0010&\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\ba\u0010U\u001a\u0004\b\\\u0010WR\u0017\u0010'\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\bb\u0010U\u001a\u0004\bb\u0010WR\u0017\u0010(\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\bc\u0010U\u001a\u0004\b`\u0010WR\u0017\u0010)\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\bd\u0010U\u001a\u0004\ba\u0010WR\u0019\u0010+\u001a\u0004\u0018\u00010*8\u0006¢\u0006\f\n\u0004\be\u0010f\u001a\u0004\bT\u0010g¨\u0006h"}, m122960d2 = {"Lfp2/m2;", "", "", "expUserId", "guid", "", "siteId", C20314k.a.f69542n, "textFieldPlaceHolder", "inputValue", "Ln0/i1;", "", "Lef3/d;", "suggestions", "defaultItems", "closeAccessibilityText", "Ln10/e0;", "typeaheadInfoFragment", "Ln10/a0;", "searchLocation", "Ln10/a;", "locationField", "", "multiSelect", "myLocationText", "showMyLocation", "showLinkItems", "selectedItemsTitle", "emptyResultsPlaceholder", "emptyResultsPrimary", "emptyResultsSecondary", "isDestination", "isCurrentLocation", "dateFormat", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/Coordinates;", "destinationCoordinates", "Ln10/l;", "multiLocations", "isBasicTravelerSelector", "isSearchFormCalledFromHome", "isPopularDestinationsOn", "isRecentSearchesWithNights", "Lmd0/ak2;", "packageType", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ln0/i1;Ljava/util/List;Ljava/lang/String;Ln10/e0;Ln10/a0;Ln10/a;ZLjava/lang/String;ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/Coordinates;Ljava/util/List;ZZZZLmd0/ak2;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PhoneLaunchActivity.TAG, "b", "g", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "I", "r", "d", "i", "e", "t", "h", "Ln0/i1;", "s", "()Ln0/i1;", "Ljava/util/List;", "getDefaultItems", "()Ljava/util/List;", "getCloseAccessibilityText", "j", "Ln10/e0;", "u", "()Ln10/e0;", "k", "Ln10/a0;", "n", "()Ln10/a0;", "l", "Ln10/a;", "()Ln10/a;", "m", "Z", "getMultiSelect", "()Z", "o", "q", "p", "x", Defaults.ABLY_VERSION_PARAM, "w", "Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/Coordinates;", "()Lcom/eg/shareduicomponents/searchtools/forms/internal/typeaheadservice/Coordinates;", "y", "z", "A", "B", "C", "D", "Lmd0/ak2;", "()Lmd0/ak2;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fp2.m2, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class TypeaheadData {

    /* renamed from: E */
    public static final int f102669E = 8;

    /* renamed from: A, reason: from kotlin metadata and from toString */
    public final boolean isSearchFormCalledFromHome;

    /* renamed from: B, reason: from kotlin metadata and from toString */
    public final boolean isPopularDestinationsOn;

    /* renamed from: C, reason: from kotlin metadata and from toString */
    public final boolean isRecentSearchesWithNights;

    /* renamed from: D, reason: from kotlin metadata and from toString */
    public final ak2 packageType;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String expUserId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String guid;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int siteId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String locale;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String textFieldPlaceHolder;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String inputValue;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC53449i1<List<EGDSTeamTypeaheadCustomList>> suggestions;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<EGDSTeamTypeaheadCustomList> defaultItems;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final String closeAccessibilityText;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final TypeaheadInfoFragment typeaheadInfoFragment;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final SearchLocationFragment searchLocation;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final EgdsSearchFormLocationField locationField;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final boolean multiSelect;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    @NotNull
    public final String myLocationText;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final boolean showMyLocation;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    public final boolean showLinkItems;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    @NotNull
    public final String selectedItemsTitle;

    /* renamed from: r, reason: from kotlin metadata and from toString */
    @NotNull
    public final String emptyResultsPlaceholder;

    /* renamed from: s, reason: from kotlin metadata and from toString */
    @NotNull
    public final String emptyResultsPrimary;

    /* renamed from: t, reason: from kotlin metadata and from toString */
    @NotNull
    public final String emptyResultsSecondary;

    /* renamed from: u, reason: from kotlin metadata and from toString */
    public final boolean isDestination;

    /* renamed from: v, reason: from kotlin metadata and from toString */
    public final boolean isCurrentLocation;

    /* renamed from: w, reason: from kotlin metadata and from toString */
    @NotNull
    public final String dateFormat;

    /* renamed from: x, reason: from kotlin metadata and from toString */
    public final Coordinates destinationCoordinates;

    /* renamed from: y, reason: from kotlin metadata and from toString */
    public final List<EgdsSearchFormSelectedLocation> multiLocations;

    /* renamed from: z, reason: from kotlin metadata and from toString */
    public final boolean isBasicTravelerSelector;

    public TypeaheadData(@NotNull String expUserId, @NotNull String guid, int i14, @NotNull String locale, @NotNull String textFieldPlaceHolder, @NotNull String inputValue, @NotNull InterfaceC53449i1<List<EGDSTeamTypeaheadCustomList>> suggestions, @NotNull List<EGDSTeamTypeaheadCustomList> defaultItems, @NotNull String closeAccessibilityText, TypeaheadInfoFragment typeaheadInfoFragment, SearchLocationFragment searchLocationFragment, EgdsSearchFormLocationField egdsSearchFormLocationField, boolean z14, @NotNull String myLocationText, boolean z15, boolean z16, @NotNull String selectedItemsTitle, @NotNull String emptyResultsPlaceholder, @NotNull String emptyResultsPrimary, @NotNull String emptyResultsSecondary, boolean z17, boolean z18, @NotNull String dateFormat, Coordinates coordinates, List<EgdsSearchFormSelectedLocation> list, boolean z19, boolean z24, boolean z25, boolean z26, ak2 ak2Var) {
        Intrinsics.checkNotNullParameter(expUserId, "expUserId");
        Intrinsics.checkNotNullParameter(guid, "guid");
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(textFieldPlaceHolder, "textFieldPlaceHolder");
        Intrinsics.checkNotNullParameter(inputValue, "inputValue");
        Intrinsics.checkNotNullParameter(suggestions, "suggestions");
        Intrinsics.checkNotNullParameter(defaultItems, "defaultItems");
        Intrinsics.checkNotNullParameter(closeAccessibilityText, "closeAccessibilityText");
        Intrinsics.checkNotNullParameter(myLocationText, "myLocationText");
        Intrinsics.checkNotNullParameter(selectedItemsTitle, "selectedItemsTitle");
        Intrinsics.checkNotNullParameter(emptyResultsPlaceholder, "emptyResultsPlaceholder");
        Intrinsics.checkNotNullParameter(emptyResultsPrimary, "emptyResultsPrimary");
        Intrinsics.checkNotNullParameter(emptyResultsSecondary, "emptyResultsSecondary");
        Intrinsics.checkNotNullParameter(dateFormat, "dateFormat");
        this.expUserId = expUserId;
        this.guid = guid;
        this.siteId = i14;
        this.locale = locale;
        this.textFieldPlaceHolder = textFieldPlaceHolder;
        this.inputValue = inputValue;
        this.suggestions = suggestions;
        this.defaultItems = defaultItems;
        this.closeAccessibilityText = closeAccessibilityText;
        this.typeaheadInfoFragment = typeaheadInfoFragment;
        this.searchLocation = searchLocationFragment;
        this.locationField = egdsSearchFormLocationField;
        this.multiSelect = z14;
        this.myLocationText = myLocationText;
        this.showMyLocation = z15;
        this.showLinkItems = z16;
        this.selectedItemsTitle = selectedItemsTitle;
        this.emptyResultsPlaceholder = emptyResultsPlaceholder;
        this.emptyResultsPrimary = emptyResultsPrimary;
        this.emptyResultsSecondary = emptyResultsSecondary;
        this.isDestination = z17;
        this.isCurrentLocation = z18;
        this.dateFormat = dateFormat;
        this.destinationCoordinates = coordinates;
        this.multiLocations = list;
        this.isBasicTravelerSelector = z19;
        this.isSearchFormCalledFromHome = z24;
        this.isPopularDestinationsOn = z25;
        this.isRecentSearchesWithNights = z26;
        this.packageType = ak2Var;
    }

    /* renamed from: A, reason: from getter */
    public final boolean getIsSearchFormCalledFromHome() {
        return this.isSearchFormCalledFromHome;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getDateFormat() {
        return this.dateFormat;
    }

    /* renamed from: b, reason: from getter */
    public final Coordinates getDestinationCoordinates() {
        return this.destinationCoordinates;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getEmptyResultsPlaceholder() {
        return this.emptyResultsPlaceholder;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getEmptyResultsPrimary() {
        return this.emptyResultsPrimary;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getEmptyResultsSecondary() {
        return this.emptyResultsSecondary;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TypeaheadData)) {
            return false;
        }
        TypeaheadData typeaheadData = (TypeaheadData) other;
        return Intrinsics.m123810e(this.expUserId, typeaheadData.expUserId) && Intrinsics.m123810e(this.guid, typeaheadData.guid) && this.siteId == typeaheadData.siteId && Intrinsics.m123810e(this.locale, typeaheadData.locale) && Intrinsics.m123810e(this.textFieldPlaceHolder, typeaheadData.textFieldPlaceHolder) && Intrinsics.m123810e(this.inputValue, typeaheadData.inputValue) && Intrinsics.m123810e(this.suggestions, typeaheadData.suggestions) && Intrinsics.m123810e(this.defaultItems, typeaheadData.defaultItems) && Intrinsics.m123810e(this.closeAccessibilityText, typeaheadData.closeAccessibilityText) && Intrinsics.m123810e(this.typeaheadInfoFragment, typeaheadData.typeaheadInfoFragment) && Intrinsics.m123810e(this.searchLocation, typeaheadData.searchLocation) && Intrinsics.m123810e(this.locationField, typeaheadData.locationField) && this.multiSelect == typeaheadData.multiSelect && Intrinsics.m123810e(this.myLocationText, typeaheadData.myLocationText) && this.showMyLocation == typeaheadData.showMyLocation && this.showLinkItems == typeaheadData.showLinkItems && Intrinsics.m123810e(this.selectedItemsTitle, typeaheadData.selectedItemsTitle) && Intrinsics.m123810e(this.emptyResultsPlaceholder, typeaheadData.emptyResultsPlaceholder) && Intrinsics.m123810e(this.emptyResultsPrimary, typeaheadData.emptyResultsPrimary) && Intrinsics.m123810e(this.emptyResultsSecondary, typeaheadData.emptyResultsSecondary) && this.isDestination == typeaheadData.isDestination && this.isCurrentLocation == typeaheadData.isCurrentLocation && Intrinsics.m123810e(this.dateFormat, typeaheadData.dateFormat) && Intrinsics.m123810e(this.destinationCoordinates, typeaheadData.destinationCoordinates) && Intrinsics.m123810e(this.multiLocations, typeaheadData.multiLocations) && this.isBasicTravelerSelector == typeaheadData.isBasicTravelerSelector && this.isSearchFormCalledFromHome == typeaheadData.isSearchFormCalledFromHome && this.isPopularDestinationsOn == typeaheadData.isPopularDestinationsOn && this.isRecentSearchesWithNights == typeaheadData.isRecentSearchesWithNights && this.packageType == typeaheadData.packageType;
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getExpUserId() {
        return this.expUserId;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getGuid() {
        return this.guid;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final String getInputValue() {
        return this.inputValue;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((this.expUserId.hashCode() * 31) + this.guid.hashCode()) * 31) + Integer.hashCode(this.siteId)) * 31) + this.locale.hashCode()) * 31) + this.textFieldPlaceHolder.hashCode()) * 31) + this.inputValue.hashCode()) * 31) + this.suggestions.hashCode()) * 31) + this.defaultItems.hashCode()) * 31) + this.closeAccessibilityText.hashCode()) * 31;
        TypeaheadInfoFragment typeaheadInfoFragment = this.typeaheadInfoFragment;
        int iHashCode2 = (iHashCode + (typeaheadInfoFragment == null ? 0 : typeaheadInfoFragment.hashCode())) * 31;
        SearchLocationFragment searchLocationFragment = this.searchLocation;
        int iHashCode3 = (iHashCode2 + (searchLocationFragment == null ? 0 : searchLocationFragment.hashCode())) * 31;
        EgdsSearchFormLocationField egdsSearchFormLocationField = this.locationField;
        int iHashCode4 = (((((((((((((((((((((((iHashCode3 + (egdsSearchFormLocationField == null ? 0 : egdsSearchFormLocationField.hashCode())) * 31) + Boolean.hashCode(this.multiSelect)) * 31) + this.myLocationText.hashCode()) * 31) + Boolean.hashCode(this.showMyLocation)) * 31) + Boolean.hashCode(this.showLinkItems)) * 31) + this.selectedItemsTitle.hashCode()) * 31) + this.emptyResultsPlaceholder.hashCode()) * 31) + this.emptyResultsPrimary.hashCode()) * 31) + this.emptyResultsSecondary.hashCode()) * 31) + Boolean.hashCode(this.isDestination)) * 31) + Boolean.hashCode(this.isCurrentLocation)) * 31) + this.dateFormat.hashCode()) * 31;
        Coordinates coordinates = this.destinationCoordinates;
        int iHashCode5 = (iHashCode4 + (coordinates == null ? 0 : coordinates.hashCode())) * 31;
        List<EgdsSearchFormSelectedLocation> list = this.multiLocations;
        int iHashCode6 = (((((((((iHashCode5 + (list == null ? 0 : list.hashCode())) * 31) + Boolean.hashCode(this.isBasicTravelerSelector)) * 31) + Boolean.hashCode(this.isSearchFormCalledFromHome)) * 31) + Boolean.hashCode(this.isPopularDestinationsOn)) * 31) + Boolean.hashCode(this.isRecentSearchesWithNights)) * 31;
        ak2 ak2Var = this.packageType;
        return iHashCode6 + (ak2Var != null ? ak2Var.hashCode() : 0);
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getLocale() {
        return this.locale;
    }

    /* renamed from: j, reason: from getter */
    public final EgdsSearchFormLocationField getLocationField() {
        return this.locationField;
    }

    /* renamed from: k */
    public final List<EgdsSearchFormSelectedLocation> m82730k() {
        return this.multiLocations;
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getMyLocationText() {
        return this.myLocationText;
    }

    /* renamed from: m, reason: from getter */
    public final ak2 getPackageType() {
        return this.packageType;
    }

    /* renamed from: n, reason: from getter */
    public final SearchLocationFragment getSearchLocation() {
        return this.searchLocation;
    }

    @NotNull
    /* renamed from: o, reason: from getter */
    public final String getSelectedItemsTitle() {
        return this.selectedItemsTitle;
    }

    /* renamed from: p, reason: from getter */
    public final boolean getShowLinkItems() {
        return this.showLinkItems;
    }

    /* renamed from: q, reason: from getter */
    public final boolean getShowMyLocation() {
        return this.showMyLocation;
    }

    /* renamed from: r, reason: from getter */
    public final int getSiteId() {
        return this.siteId;
    }

    @NotNull
    /* renamed from: s */
    public final InterfaceC53449i1<List<EGDSTeamTypeaheadCustomList>> m82738s() {
        return this.suggestions;
    }

    @NotNull
    /* renamed from: t, reason: from getter */
    public final String getTextFieldPlaceHolder() {
        return this.textFieldPlaceHolder;
    }

    @NotNull
    public String toString() {
        return "TypeaheadData(expUserId=" + this.expUserId + ", guid=" + this.guid + ", siteId=" + this.siteId + ", locale=" + this.locale + ", textFieldPlaceHolder=" + this.textFieldPlaceHolder + ", inputValue=" + this.inputValue + ", suggestions=" + this.suggestions + ", defaultItems=" + this.defaultItems + ", closeAccessibilityText=" + this.closeAccessibilityText + ", typeaheadInfoFragment=" + this.typeaheadInfoFragment + ", searchLocation=" + this.searchLocation + ", locationField=" + this.locationField + ", multiSelect=" + this.multiSelect + ", myLocationText=" + this.myLocationText + ", showMyLocation=" + this.showMyLocation + ", showLinkItems=" + this.showLinkItems + ", selectedItemsTitle=" + this.selectedItemsTitle + ", emptyResultsPlaceholder=" + this.emptyResultsPlaceholder + ", emptyResultsPrimary=" + this.emptyResultsPrimary + ", emptyResultsSecondary=" + this.emptyResultsSecondary + ", isDestination=" + this.isDestination + ", isCurrentLocation=" + this.isCurrentLocation + ", dateFormat=" + this.dateFormat + ", destinationCoordinates=" + this.destinationCoordinates + ", multiLocations=" + this.multiLocations + ", isBasicTravelerSelector=" + this.isBasicTravelerSelector + ", isSearchFormCalledFromHome=" + this.isSearchFormCalledFromHome + ", isPopularDestinationsOn=" + this.isPopularDestinationsOn + ", isRecentSearchesWithNights=" + this.isRecentSearchesWithNights + ", packageType=" + this.packageType + ")";
    }

    /* renamed from: u, reason: from getter */
    public final TypeaheadInfoFragment getTypeaheadInfoFragment() {
        return this.typeaheadInfoFragment;
    }

    /* renamed from: v, reason: from getter */
    public final boolean getIsBasicTravelerSelector() {
        return this.isBasicTravelerSelector;
    }

    /* renamed from: w, reason: from getter */
    public final boolean getIsCurrentLocation() {
        return this.isCurrentLocation;
    }

    /* renamed from: x, reason: from getter */
    public final boolean getIsDestination() {
        return this.isDestination;
    }

    /* renamed from: y, reason: from getter */
    public final boolean getIsPopularDestinationsOn() {
        return this.isPopularDestinationsOn;
    }

    /* renamed from: z, reason: from getter */
    public final boolean getIsRecentSearchesWithNights() {
        return this.isRecentSearchesWithNights;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ TypeaheadData(java.lang.String r35, java.lang.String r36, int r37, java.lang.String r38, java.lang.String r39, java.lang.String r40, kotlin.InterfaceC53449i1 r41, java.util.List r42, java.lang.String r43, n10.TypeaheadInfoFragment r44, n10.SearchLocationFragment r45, n10.EgdsSearchFormLocationField r46, boolean r47, java.lang.String r48, boolean r49, boolean r50, java.lang.String r51, java.lang.String r52, java.lang.String r53, java.lang.String r54, boolean r55, boolean r56, java.lang.String r57, com.p063eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.Coordinates r58, java.util.List r59, boolean r60, boolean r61, boolean r62, boolean r63, md0.ak2 r64, int r65, kotlin.jvm.internal.DefaultConstructorMarker r66) {
        /*
            Method dump skipped, instructions count: 318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.TypeaheadData.<init>(java.lang.String, java.lang.String, int, java.lang.String, java.lang.String, java.lang.String, n0.i1, java.util.List, java.lang.String, n10.e0, n10.a0, n10.a, boolean, java.lang.String, boolean, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, java.lang.String, com.eg.shareduicomponents.searchtools.forms.internal.typeaheadservice.Coordinates, java.util.List, boolean, boolean, boolean, boolean, md0.ak2, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
