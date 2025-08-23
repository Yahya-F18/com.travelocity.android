package ex2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.common.typeahead.typeaheadservice.Coordinates;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import v80.TripsUISearchLocationAnalytics;

/* compiled from: TypeaheadData.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u001e\b\u0087\b\u0018\u00002\u00020\u0001B\u0099\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0002¢\u0006\u0004\b\u0015\u0010\u0016J¨\u0001\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u000e\u001a\u00020\u00042\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u00022\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010\u001f\u001a\u00020\u00022\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b'\u0010%\u001a\u0004\b(\u0010\u001aR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b)\u0010+R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b,\u0010%\u001a\u0004\b-\u0010\u001aR\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b.\u0010!\u001a\u0004\b/\u0010#R\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b0\u0010%\u001a\u0004\b1\u0010\u001aR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b(\u0010%\u001a\u0004\b,\u0010\u001aR\u0019\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b-\u0010%\u001a\u0004\b.\u0010\u001aR\u0017\u0010\u000e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b1\u0010%\u001a\u0004\b0\u0010\u001aR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b/\u0010!\u001a\u0004\b2\u0010#R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b'\u00108R\u0017\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010!\u001a\u0004\b6\u0010#¨\u00069"}, m122960d2 = {"Lex2/l;", "", "", "isDestination", "", "textFieldPlaceHolder", "inputValue", "", "debounceRate", "myLocationText", "showMyLocation", "selectedItemsTitle", "emptyResultsPlaceholder", "emptyResultsPrimary", "emptyResultsSecondary", "Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/Coordinates;", "destinationCoordinates", "showLoadingSkeleton", "Lv80/q;", "analytics", "showSearchInputTextItem", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/Coordinates;ZLv80/q;Z)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/Coordinates;ZLv80/q;Z)Lex2/l;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "o", "()Z", "b", "Ljava/lang/String;", "n", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "h", "d", "Ljava/lang/Long;", "()Ljava/lang/Long;", "e", "i", PhoneLaunchActivity.TAG, "l", "g", "j", "k", "Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/Coordinates;", "getDestinationCoordinates", "()Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/Coordinates;", "m", "Lv80/q;", "()Lv80/q;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ex2.l, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class TypeaheadData {

    /* renamed from: o */
    public static final int f93972o = Coordinates.$stable;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean isDestination;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String textFieldPlaceHolder;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String inputValue;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Long debounceRate;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String myLocationText;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean showMyLocation;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String selectedItemsTitle;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String emptyResultsPlaceholder;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final String emptyResultsPrimary;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final String emptyResultsSecondary;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final Coordinates destinationCoordinates;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final boolean showLoadingSkeleton;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final TripsUISearchLocationAnalytics analytics;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final boolean showSearchInputTextItem;

    public TypeaheadData(boolean z14, String str, @NotNull String inputValue, Long l14, @NotNull String myLocationText, boolean z15, @NotNull String selectedItemsTitle, String str2, String str3, @NotNull String emptyResultsSecondary, Coordinates coordinates, boolean z16, TripsUISearchLocationAnalytics tripsUISearchLocationAnalytics, boolean z17) {
        Intrinsics.checkNotNullParameter(inputValue, "inputValue");
        Intrinsics.checkNotNullParameter(myLocationText, "myLocationText");
        Intrinsics.checkNotNullParameter(selectedItemsTitle, "selectedItemsTitle");
        Intrinsics.checkNotNullParameter(emptyResultsSecondary, "emptyResultsSecondary");
        this.isDestination = z14;
        this.textFieldPlaceHolder = str;
        this.inputValue = inputValue;
        this.debounceRate = l14;
        this.myLocationText = myLocationText;
        this.showMyLocation = z15;
        this.selectedItemsTitle = selectedItemsTitle;
        this.emptyResultsPlaceholder = str2;
        this.emptyResultsPrimary = str3;
        this.emptyResultsSecondary = emptyResultsSecondary;
        this.destinationCoordinates = coordinates;
        this.showLoadingSkeleton = z16;
        this.analytics = tripsUISearchLocationAnalytics;
        this.showSearchInputTextItem = z17;
    }

    @NotNull
    /* renamed from: a */
    public final TypeaheadData m76890a(boolean isDestination, String textFieldPlaceHolder, @NotNull String inputValue, Long debounceRate, @NotNull String myLocationText, boolean showMyLocation, @NotNull String selectedItemsTitle, String emptyResultsPlaceholder, String emptyResultsPrimary, @NotNull String emptyResultsSecondary, Coordinates destinationCoordinates, boolean showLoadingSkeleton, TripsUISearchLocationAnalytics analytics, boolean showSearchInputTextItem) {
        Intrinsics.checkNotNullParameter(inputValue, "inputValue");
        Intrinsics.checkNotNullParameter(myLocationText, "myLocationText");
        Intrinsics.checkNotNullParameter(selectedItemsTitle, "selectedItemsTitle");
        Intrinsics.checkNotNullParameter(emptyResultsSecondary, "emptyResultsSecondary");
        return new TypeaheadData(isDestination, textFieldPlaceHolder, inputValue, debounceRate, myLocationText, showMyLocation, selectedItemsTitle, emptyResultsPlaceholder, emptyResultsPrimary, emptyResultsSecondary, destinationCoordinates, showLoadingSkeleton, analytics, showSearchInputTextItem);
    }

    /* renamed from: c, reason: from getter */
    public final TripsUISearchLocationAnalytics getAnalytics() {
        return this.analytics;
    }

    /* renamed from: d, reason: from getter */
    public final Long getDebounceRate() {
        return this.debounceRate;
    }

    /* renamed from: e, reason: from getter */
    public final String getEmptyResultsPlaceholder() {
        return this.emptyResultsPlaceholder;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TypeaheadData)) {
            return false;
        }
        TypeaheadData typeaheadData = (TypeaheadData) other;
        return this.isDestination == typeaheadData.isDestination && Intrinsics.m123810e(this.textFieldPlaceHolder, typeaheadData.textFieldPlaceHolder) && Intrinsics.m123810e(this.inputValue, typeaheadData.inputValue) && Intrinsics.m123810e(this.debounceRate, typeaheadData.debounceRate) && Intrinsics.m123810e(this.myLocationText, typeaheadData.myLocationText) && this.showMyLocation == typeaheadData.showMyLocation && Intrinsics.m123810e(this.selectedItemsTitle, typeaheadData.selectedItemsTitle) && Intrinsics.m123810e(this.emptyResultsPlaceholder, typeaheadData.emptyResultsPlaceholder) && Intrinsics.m123810e(this.emptyResultsPrimary, typeaheadData.emptyResultsPrimary) && Intrinsics.m123810e(this.emptyResultsSecondary, typeaheadData.emptyResultsSecondary) && Intrinsics.m123810e(this.destinationCoordinates, typeaheadData.destinationCoordinates) && this.showLoadingSkeleton == typeaheadData.showLoadingSkeleton && Intrinsics.m123810e(this.analytics, typeaheadData.analytics) && this.showSearchInputTextItem == typeaheadData.showSearchInputTextItem;
    }

    /* renamed from: f, reason: from getter */
    public final String getEmptyResultsPrimary() {
        return this.emptyResultsPrimary;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getEmptyResultsSecondary() {
        return this.emptyResultsSecondary;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final String getInputValue() {
        return this.inputValue;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isDestination) * 31;
        String str = this.textFieldPlaceHolder;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.inputValue.hashCode()) * 31;
        Long l14 = this.debounceRate;
        int iHashCode3 = (((((((iHashCode2 + (l14 == null ? 0 : l14.hashCode())) * 31) + this.myLocationText.hashCode()) * 31) + Boolean.hashCode(this.showMyLocation)) * 31) + this.selectedItemsTitle.hashCode()) * 31;
        String str2 = this.emptyResultsPlaceholder;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.emptyResultsPrimary;
        int iHashCode5 = (((iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.emptyResultsSecondary.hashCode()) * 31;
        Coordinates coordinates = this.destinationCoordinates;
        int iHashCode6 = (((iHashCode5 + (coordinates == null ? 0 : coordinates.hashCode())) * 31) + Boolean.hashCode(this.showLoadingSkeleton)) * 31;
        TripsUISearchLocationAnalytics tripsUISearchLocationAnalytics = this.analytics;
        return ((iHashCode6 + (tripsUISearchLocationAnalytics != null ? tripsUISearchLocationAnalytics.hashCode() : 0)) * 31) + Boolean.hashCode(this.showSearchInputTextItem);
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getMyLocationText() {
        return this.myLocationText;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final String getSelectedItemsTitle() {
        return this.selectedItemsTitle;
    }

    /* renamed from: k, reason: from getter */
    public final boolean getShowLoadingSkeleton() {
        return this.showLoadingSkeleton;
    }

    /* renamed from: l, reason: from getter */
    public final boolean getShowMyLocation() {
        return this.showMyLocation;
    }

    /* renamed from: m, reason: from getter */
    public final boolean getShowSearchInputTextItem() {
        return this.showSearchInputTextItem;
    }

    /* renamed from: n, reason: from getter */
    public final String getTextFieldPlaceHolder() {
        return this.textFieldPlaceHolder;
    }

    /* renamed from: o, reason: from getter */
    public final boolean getIsDestination() {
        return this.isDestination;
    }

    @NotNull
    public String toString() {
        return "TypeaheadData(isDestination=" + this.isDestination + ", textFieldPlaceHolder=" + this.textFieldPlaceHolder + ", inputValue=" + this.inputValue + ", debounceRate=" + this.debounceRate + ", myLocationText=" + this.myLocationText + ", showMyLocation=" + this.showMyLocation + ", selectedItemsTitle=" + this.selectedItemsTitle + ", emptyResultsPlaceholder=" + this.emptyResultsPlaceholder + ", emptyResultsPrimary=" + this.emptyResultsPrimary + ", emptyResultsSecondary=" + this.emptyResultsSecondary + ", destinationCoordinates=" + this.destinationCoordinates + ", showLoadingSkeleton=" + this.showLoadingSkeleton + ", analytics=" + this.analytics + ", showSearchInputTextItem=" + this.showSearchInputTextItem + ")";
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ TypeaheadData(boolean r19, java.lang.String r20, java.lang.String r21, java.lang.Long r22, java.lang.String r23, boolean r24, java.lang.String r25, java.lang.String r26, java.lang.String r27, java.lang.String r28, com.p063eg.shareduicomponents.common.typeahead.typeaheadservice.Coordinates r29, boolean r30, v80.TripsUISearchLocationAnalytics r31, boolean r32, int r33, kotlin.jvm.internal.DefaultConstructorMarker r34) {
        /*
            r18 = this;
            r0 = r33
            r1 = r0 & 4
            java.lang.String r2 = ""
            if (r1 == 0) goto La
            r6 = r2
            goto Lc
        La:
            r6 = r21
        Lc:
            r1 = r0 & 8
            if (r1 == 0) goto L18
            r3 = 0
            java.lang.Long r1 = java.lang.Long.valueOf(r3)
            r7 = r1
            goto L1a
        L18:
            r7 = r22
        L1a:
            r1 = r0 & 16
            if (r1 == 0) goto L22
            java.lang.String r1 = "My Location"
            r8 = r1
            goto L24
        L22:
            r8 = r23
        L24:
            r1 = r0 & 32
            r3 = 0
            if (r1 == 0) goto L2b
            r9 = r3
            goto L2d
        L2b:
            r9 = r24
        L2d:
            r1 = r0 & 64
            if (r1 == 0) goto L35
            java.lang.String r1 = "Selected Destination"
            r10 = r1
            goto L37
        L35:
            r10 = r25
        L37:
            r1 = r0 & 256(0x100, float:3.59E-43)
            r4 = 0
            if (r1 == 0) goto L3e
            r12 = r4
            goto L40
        L3e:
            r12 = r27
        L40:
            r1 = r0 & 512(0x200, float:7.175E-43)
            if (r1 == 0) goto L46
            r13 = r2
            goto L48
        L46:
            r13 = r28
        L48:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L4e
            r14 = r4
            goto L50
        L4e:
            r14 = r29
        L50:
            r1 = r0 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L56
            r15 = r3
            goto L58
        L56:
            r15 = r30
        L58:
            r1 = r0 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto L5f
            r16 = r4
            goto L61
        L5f:
            r16 = r31
        L61:
            r0 = r0 & 8192(0x2000, float:1.14794E-41)
            if (r0 == 0) goto L70
            r17 = r3
            r4 = r19
            r5 = r20
            r11 = r26
            r3 = r18
            goto L7a
        L70:
            r17 = r32
            r3 = r18
            r4 = r19
            r5 = r20
            r11 = r26
        L7a:
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ex2.TypeaheadData.<init>(boolean, java.lang.String, java.lang.String, java.lang.Long, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, com.eg.shareduicomponents.common.typeahead.typeaheadservice.Coordinates, boolean, v80.q, boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
