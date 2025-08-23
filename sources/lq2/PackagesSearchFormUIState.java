package lq2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import l10.EGDSSearchFormButtonFragment;
import md0.zl2;
import mq2.EnumC53046f1;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesSearchFormUIState.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b/\b\u0081\b\u0018\u00002\u00020\u0001B³\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001b\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J¼\u0001\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u00022\b\b\u0002\u0010\u0017\u001a\u00020\u00062\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u00022\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001dHÆ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010&\u001a\u00020%HÖ\u0001¢\u0006\u0004\b&\u0010'J\u001a\u0010)\u001a\u00020\u00022\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b)\u0010*R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u0010$R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b5\u0010+\u001a\u0004\b6\u0010-R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b2\u0010=R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b6\u0010+\u001a\u0004\b>\u0010-R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\b?\u0010AR\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b9\u0010B\u001a\u0004\b5\u0010CR\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR\u0017\u0010\u0016\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b0\u0010+\u001a\u0004\bL\u0010-R\u0017\u0010\u0017\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bJ\u00103\u001a\u0004\b7\u0010$R\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b,\u0010M\u001a\u0004\bH\u0010NR\u0017\u0010\u001a\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bL\u0010+\u001a\u0004\bO\u0010-R\u0017\u0010\u001c\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b4\u0010P\u001a\u0004\bD\u0010QR\u0017\u0010\u001e\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\bF\u0010R\u001a\u0004\b;\u0010S¨\u0006T"}, m122960d2 = {"Llq2/n;", "", "", "shouldLoadForm", "Lmq2/f1;", "screenMode", "", "title", "fullScreenMode", "Llq2/g;", "packageTypesSection", "Llq2/a;", "cabinClass", "showNoSelectionMessage", "Llq2/d;", "location", "Llq2/c;", "datePicker", "Llq2/t;", "travelerSelector", "Ll10/c0;", "searchButton", "showError", "errorMessage", "Llq2/s;", "partialStay", "useSearchLocationBFF", "Lmd0/zl2;", "pageLocation", "Llq2/f;", "formPaddings", "<init>", "(ZLmq2/f1;Ljava/lang/String;ZLlq2/g;Llq2/a;ZLlq2/d;Llq2/c;Llq2/t;Ll10/c0;ZLjava/lang/String;Llq2/s;ZLmd0/zl2;Llq2/f;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZLmq2/f1;Ljava/lang/String;ZLlq2/g;Llq2/a;ZLlq2/d;Llq2/c;Llq2/t;Ll10/c0;ZLjava/lang/String;Llq2/s;ZLmd0/zl2;Llq2/f;)Llq2/n;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "n", "()Z", "b", "Lmq2/f1;", "l", "()Lmq2/f1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "p", "d", "g", "e", "Llq2/g;", "i", "()Llq2/g;", PhoneLaunchActivity.TAG, "Llq2/a;", "()Llq2/a;", "getShowNoSelectionMessage", "h", "Llq2/d;", "()Llq2/d;", "Llq2/c;", "()Llq2/c;", "j", "Llq2/t;", "q", "()Llq2/t;", "k", "Ll10/c0;", "m", "()Ll10/c0;", "o", "Llq2/s;", "()Llq2/s;", "r", "Lmd0/zl2;", "()Lmd0/zl2;", "Llq2/f;", "()Llq2/f;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lq2.n, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class PackagesSearchFormUIState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean shouldLoadForm;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC53046f1 screenMode;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String title;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean fullScreenMode;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final PackageTypeSectionState packageTypesSection;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final CabinClassState cabinClass;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final boolean showNoSelectionMessage;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final LocationState location;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final DatePickerState datePicker;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final TravelerSelectorState travelerSelector;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final EGDSSearchFormButtonFragment searchButton;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final boolean showError;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @NotNull
    public final String errorMessage;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    @NotNull
    public final PartialStayState partialStay;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final boolean useSearchLocationBFF;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    @NotNull
    public final zl2 pageLocation;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    @NotNull
    public final PackageSearchFormPaddings formPaddings;

    public PackagesSearchFormUIState() {
        this(false, null, null, false, null, null, false, null, null, null, null, false, null, null, false, null, null, 131071, null);
    }

    /* renamed from: b */
    public static /* synthetic */ PackagesSearchFormUIState m142249b(PackagesSearchFormUIState packagesSearchFormUIState, boolean z14, EnumC53046f1 enumC53046f1, String str, boolean z15, PackageTypeSectionState packageTypeSectionState, CabinClassState cabinClassState, boolean z16, LocationState locationState, DatePickerState datePickerState, TravelerSelectorState travelerSelectorState, EGDSSearchFormButtonFragment eGDSSearchFormButtonFragment, boolean z17, String str2, PartialStayState partialStayState, boolean z18, zl2 zl2Var, PackageSearchFormPaddings packageSearchFormPaddings, int i14, Object obj) {
        PackageSearchFormPaddings packageSearchFormPaddings2;
        zl2 zl2Var2;
        boolean z19;
        PackagesSearchFormUIState packagesSearchFormUIState2;
        boolean z24;
        EnumC53046f1 enumC53046f12;
        String str3;
        boolean z25;
        PackageTypeSectionState packageTypeSectionState2;
        CabinClassState cabinClassState2;
        boolean z26;
        LocationState locationState2;
        DatePickerState datePickerState2;
        TravelerSelectorState travelerSelectorState2;
        EGDSSearchFormButtonFragment eGDSSearchFormButtonFragment2;
        boolean z27;
        String str4;
        PartialStayState partialStayState2;
        boolean z28 = (i14 & 1) != 0 ? packagesSearchFormUIState.shouldLoadForm : z14;
        EnumC53046f1 enumC53046f13 = (i14 & 2) != 0 ? packagesSearchFormUIState.screenMode : enumC53046f1;
        String str5 = (i14 & 4) != 0 ? packagesSearchFormUIState.title : str;
        boolean z29 = (i14 & 8) != 0 ? packagesSearchFormUIState.fullScreenMode : z15;
        PackageTypeSectionState packageTypeSectionState3 = (i14 & 16) != 0 ? packagesSearchFormUIState.packageTypesSection : packageTypeSectionState;
        CabinClassState cabinClassState3 = (i14 & 32) != 0 ? packagesSearchFormUIState.cabinClass : cabinClassState;
        boolean z34 = (i14 & 64) != 0 ? packagesSearchFormUIState.showNoSelectionMessage : z16;
        LocationState locationState3 = (i14 & 128) != 0 ? packagesSearchFormUIState.location : locationState;
        DatePickerState datePickerState3 = (i14 & 256) != 0 ? packagesSearchFormUIState.datePicker : datePickerState;
        TravelerSelectorState travelerSelectorState3 = (i14 & 512) != 0 ? packagesSearchFormUIState.travelerSelector : travelerSelectorState;
        EGDSSearchFormButtonFragment eGDSSearchFormButtonFragment3 = (i14 & 1024) != 0 ? packagesSearchFormUIState.searchButton : eGDSSearchFormButtonFragment;
        boolean z35 = (i14 & 2048) != 0 ? packagesSearchFormUIState.showError : z17;
        String str6 = (i14 & 4096) != 0 ? packagesSearchFormUIState.errorMessage : str2;
        PartialStayState partialStayState3 = (i14 & Segment.SIZE) != 0 ? packagesSearchFormUIState.partialStay : partialStayState;
        boolean z36 = z28;
        boolean z37 = (i14 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? packagesSearchFormUIState.useSearchLocationBFF : z18;
        zl2 zl2Var3 = (i14 & 32768) != 0 ? packagesSearchFormUIState.pageLocation : zl2Var;
        if ((i14 & 65536) != 0) {
            zl2Var2 = zl2Var3;
            packageSearchFormPaddings2 = packagesSearchFormUIState.formPaddings;
            z24 = z37;
            enumC53046f12 = enumC53046f13;
            str3 = str5;
            z25 = z29;
            packageTypeSectionState2 = packageTypeSectionState3;
            cabinClassState2 = cabinClassState3;
            z26 = z34;
            locationState2 = locationState3;
            datePickerState2 = datePickerState3;
            travelerSelectorState2 = travelerSelectorState3;
            eGDSSearchFormButtonFragment2 = eGDSSearchFormButtonFragment3;
            z27 = z35;
            str4 = str6;
            partialStayState2 = partialStayState3;
            z19 = z36;
            packagesSearchFormUIState2 = packagesSearchFormUIState;
        } else {
            packageSearchFormPaddings2 = packageSearchFormPaddings;
            zl2Var2 = zl2Var3;
            z19 = z36;
            packagesSearchFormUIState2 = packagesSearchFormUIState;
            z24 = z37;
            enumC53046f12 = enumC53046f13;
            str3 = str5;
            z25 = z29;
            packageTypeSectionState2 = packageTypeSectionState3;
            cabinClassState2 = cabinClassState3;
            z26 = z34;
            locationState2 = locationState3;
            datePickerState2 = datePickerState3;
            travelerSelectorState2 = travelerSelectorState3;
            eGDSSearchFormButtonFragment2 = eGDSSearchFormButtonFragment3;
            z27 = z35;
            str4 = str6;
            partialStayState2 = partialStayState3;
        }
        return packagesSearchFormUIState2.m142250a(z19, enumC53046f12, str3, z25, packageTypeSectionState2, cabinClassState2, z26, locationState2, datePickerState2, travelerSelectorState2, eGDSSearchFormButtonFragment2, z27, str4, partialStayState2, z24, zl2Var2, packageSearchFormPaddings2);
    }

    @NotNull
    /* renamed from: a */
    public final PackagesSearchFormUIState m142250a(boolean shouldLoadForm, @NotNull EnumC53046f1 screenMode, @NotNull String title, boolean fullScreenMode, @NotNull PackageTypeSectionState packageTypesSection, @NotNull CabinClassState cabinClass, boolean showNoSelectionMessage, @NotNull LocationState location, @NotNull DatePickerState datePicker, @NotNull TravelerSelectorState travelerSelector, EGDSSearchFormButtonFragment searchButton, boolean showError, @NotNull String errorMessage, @NotNull PartialStayState partialStay, boolean useSearchLocationBFF, @NotNull zl2 pageLocation, @NotNull PackageSearchFormPaddings formPaddings) {
        Intrinsics.checkNotNullParameter(screenMode, "screenMode");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(packageTypesSection, "packageTypesSection");
        Intrinsics.checkNotNullParameter(cabinClass, "cabinClass");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(datePicker, "datePicker");
        Intrinsics.checkNotNullParameter(travelerSelector, "travelerSelector");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Intrinsics.checkNotNullParameter(partialStay, "partialStay");
        Intrinsics.checkNotNullParameter(pageLocation, "pageLocation");
        Intrinsics.checkNotNullParameter(formPaddings, "formPaddings");
        return new PackagesSearchFormUIState(shouldLoadForm, screenMode, title, fullScreenMode, packageTypesSection, cabinClass, showNoSelectionMessage, location, datePicker, travelerSelector, searchButton, showError, errorMessage, partialStay, useSearchLocationBFF, pageLocation, formPaddings);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final CabinClassState getCabinClass() {
        return this.cabinClass;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final DatePickerState getDatePicker() {
        return this.datePicker;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackagesSearchFormUIState)) {
            return false;
        }
        PackagesSearchFormUIState packagesSearchFormUIState = (PackagesSearchFormUIState) other;
        return this.shouldLoadForm == packagesSearchFormUIState.shouldLoadForm && this.screenMode == packagesSearchFormUIState.screenMode && Intrinsics.m123810e(this.title, packagesSearchFormUIState.title) && this.fullScreenMode == packagesSearchFormUIState.fullScreenMode && Intrinsics.m123810e(this.packageTypesSection, packagesSearchFormUIState.packageTypesSection) && Intrinsics.m123810e(this.cabinClass, packagesSearchFormUIState.cabinClass) && this.showNoSelectionMessage == packagesSearchFormUIState.showNoSelectionMessage && Intrinsics.m123810e(this.location, packagesSearchFormUIState.location) && Intrinsics.m123810e(this.datePicker, packagesSearchFormUIState.datePicker) && Intrinsics.m123810e(this.travelerSelector, packagesSearchFormUIState.travelerSelector) && Intrinsics.m123810e(this.searchButton, packagesSearchFormUIState.searchButton) && this.showError == packagesSearchFormUIState.showError && Intrinsics.m123810e(this.errorMessage, packagesSearchFormUIState.errorMessage) && Intrinsics.m123810e(this.partialStay, packagesSearchFormUIState.partialStay) && this.useSearchLocationBFF == packagesSearchFormUIState.useSearchLocationBFF && this.pageLocation == packagesSearchFormUIState.pageLocation && Intrinsics.m123810e(this.formPaddings, packagesSearchFormUIState.formPaddings);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final PackageSearchFormPaddings getFormPaddings() {
        return this.formPaddings;
    }

    /* renamed from: g, reason: from getter */
    public final boolean getFullScreenMode() {
        return this.fullScreenMode;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final LocationState getLocation() {
        return this.location;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((Boolean.hashCode(this.shouldLoadForm) * 31) + this.screenMode.hashCode()) * 31) + this.title.hashCode()) * 31) + Boolean.hashCode(this.fullScreenMode)) * 31) + this.packageTypesSection.hashCode()) * 31) + this.cabinClass.hashCode()) * 31) + Boolean.hashCode(this.showNoSelectionMessage)) * 31) + this.location.hashCode()) * 31) + this.datePicker.hashCode()) * 31) + this.travelerSelector.hashCode()) * 31;
        EGDSSearchFormButtonFragment eGDSSearchFormButtonFragment = this.searchButton;
        return ((((((((((((iHashCode + (eGDSSearchFormButtonFragment == null ? 0 : eGDSSearchFormButtonFragment.hashCode())) * 31) + Boolean.hashCode(this.showError)) * 31) + this.errorMessage.hashCode()) * 31) + this.partialStay.hashCode()) * 31) + Boolean.hashCode(this.useSearchLocationBFF)) * 31) + this.pageLocation.hashCode()) * 31) + this.formPaddings.hashCode();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final PackageTypeSectionState getPackageTypesSection() {
        return this.packageTypesSection;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final zl2 getPageLocation() {
        return this.pageLocation;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final PartialStayState getPartialStay() {
        return this.partialStay;
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final EnumC53046f1 getScreenMode() {
        return this.screenMode;
    }

    /* renamed from: m, reason: from getter */
    public final EGDSSearchFormButtonFragment getSearchButton() {
        return this.searchButton;
    }

    /* renamed from: n, reason: from getter */
    public final boolean getShouldLoadForm() {
        return this.shouldLoadForm;
    }

    /* renamed from: o, reason: from getter */
    public final boolean getShowError() {
        return this.showError;
    }

    @NotNull
    /* renamed from: p, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* renamed from: q, reason: from getter */
    public final TravelerSelectorState getTravelerSelector() {
        return this.travelerSelector;
    }

    /* renamed from: r, reason: from getter */
    public final boolean getUseSearchLocationBFF() {
        return this.useSearchLocationBFF;
    }

    @NotNull
    public String toString() {
        return "PackagesSearchFormUIState(shouldLoadForm=" + this.shouldLoadForm + ", screenMode=" + this.screenMode + ", title=" + this.title + ", fullScreenMode=" + this.fullScreenMode + ", packageTypesSection=" + this.packageTypesSection + ", cabinClass=" + this.cabinClass + ", showNoSelectionMessage=" + this.showNoSelectionMessage + ", location=" + this.location + ", datePicker=" + this.datePicker + ", travelerSelector=" + this.travelerSelector + ", searchButton=" + this.searchButton + ", showError=" + this.showError + ", errorMessage=" + this.errorMessage + ", partialStay=" + this.partialStay + ", useSearchLocationBFF=" + this.useSearchLocationBFF + ", pageLocation=" + this.pageLocation + ", formPaddings=" + this.formPaddings + ")";
    }

    public PackagesSearchFormUIState(boolean z14, @NotNull EnumC53046f1 screenMode, @NotNull String title, boolean z15, @NotNull PackageTypeSectionState packageTypesSection, @NotNull CabinClassState cabinClass, boolean z16, @NotNull LocationState location, @NotNull DatePickerState datePicker, @NotNull TravelerSelectorState travelerSelector, EGDSSearchFormButtonFragment eGDSSearchFormButtonFragment, boolean z17, @NotNull String errorMessage, @NotNull PartialStayState partialStay, boolean z18, @NotNull zl2 pageLocation, @NotNull PackageSearchFormPaddings formPaddings) {
        Intrinsics.checkNotNullParameter(screenMode, "screenMode");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(packageTypesSection, "packageTypesSection");
        Intrinsics.checkNotNullParameter(cabinClass, "cabinClass");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(datePicker, "datePicker");
        Intrinsics.checkNotNullParameter(travelerSelector, "travelerSelector");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Intrinsics.checkNotNullParameter(partialStay, "partialStay");
        Intrinsics.checkNotNullParameter(pageLocation, "pageLocation");
        Intrinsics.checkNotNullParameter(formPaddings, "formPaddings");
        this.shouldLoadForm = z14;
        this.screenMode = screenMode;
        this.title = title;
        this.fullScreenMode = z15;
        this.packageTypesSection = packageTypesSection;
        this.cabinClass = cabinClass;
        this.showNoSelectionMessage = z16;
        this.location = location;
        this.datePicker = datePicker;
        this.travelerSelector = travelerSelector;
        this.searchButton = eGDSSearchFormButtonFragment;
        this.showError = z17;
        this.errorMessage = errorMessage;
        this.partialStay = partialStay;
        this.useSearchLocationBFF = z18;
        this.pageLocation = pageLocation;
        this.formPaddings = formPaddings;
    }

    public /* synthetic */ PackagesSearchFormUIState(boolean z14, EnumC53046f1 enumC53046f1, String str, boolean z15, PackageTypeSectionState packageTypeSectionState, CabinClassState cabinClassState, boolean z16, LocationState locationState, DatePickerState datePickerState, TravelerSelectorState travelerSelectorState, EGDSSearchFormButtonFragment eGDSSearchFormButtonFragment, boolean z17, String str2, PartialStayState partialStayState, boolean z18, zl2 zl2Var, PackageSearchFormPaddings packageSearchFormPaddings, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? true : z14, (i14 & 2) != 0 ? EnumC53046f1.f212769d : enumC53046f1, (i14 & 4) != 0 ? "" : str, (i14 & 8) != 0 ? false : z15, (i14 & 16) != 0 ? new PackageTypeSectionState(false, null, 3, null) : packageTypeSectionState, (i14 & 32) != 0 ? new CabinClassState(false, null, null, 7, null) : cabinClassState, (i14 & 64) != 0 ? false : z16, (i14 & 128) != 0 ? new LocationState(null, null, null, false, null, null, null, null, null, null, 1023, null) : locationState, (i14 & 256) != 0 ? new DatePickerState(null, false, null, 7, null) : datePickerState, (i14 & 512) != 0 ? new TravelerSelectorState(null, 1, null) : travelerSelectorState, (i14 & 1024) == 0 ? eGDSSearchFormButtonFragment : null, (i14 & 2048) != 0 ? false : z17, (i14 & 4096) == 0 ? str2 : "", (i14 & Segment.SIZE) != 0 ? new PartialStayState(null, null, null, null, false, null, 63, null) : partialStayState, (i14 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? false : z18, (i14 & 32768) != 0 ? zl2.f207716l : zl2Var, (i14 & 65536) != 0 ? new PackageSearchFormPaddings(null, null, null, null, 0.0f, 31, null) : packageSearchFormPaddings);
    }
}
