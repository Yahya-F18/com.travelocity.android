package com.p063eg.shareduicomponents.dealdiscovery.searchForm.data.typeahead;

import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.List;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import n10.EgdsSearchFormLocationField;
import n10.TypeaheadInfoFragment;
import od3.EGDSTypeaheadList;
import okio.Segment;
import org.jetbrains.annotations.NotNull;

/* compiled from: DealsTypeaheadData.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b5\b\u0081\b\u0018\u00002\u00020\u0001B\u009b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\u0014\b\u0002\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u001cJ\u0010\u0010!\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u001cJ\u0010\u0010\"\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u001cJ\u001c\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\nHÆ\u0003¢\u0006\u0004\b#\u0010$J\u0012\u0010%\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b%\u0010&J\u0012\u0010'\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b)\u0010\u001cJ\u0010\u0010*\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b*\u0010\u001cJ\u0010\u0010+\u001a\u00020\u0014HÆ\u0003¢\u0006\u0004\b+\u0010,J\u0012\u0010-\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0004\b-\u0010.J\u0010\u0010/\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b/\u0010\u001cJ®\u0001\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\u0014\b\u0002\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00022\b\b\u0002\u0010\u0013\u001a\u00020\u00022\b\b\u0002\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b0\u00101J\u0010\u00102\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b2\u0010\u001cJ\u0010\u00103\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b3\u0010\u001fJ\u001a\u00105\u001a\u00020\u00142\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b5\u00106R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00107\u001a\u0004\b8\u0010\u001cR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u00107\u001a\u0004\b9\u0010\u001cR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010:\u001a\u0004\b;\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u00107\u001a\u0004\b<\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u00107\u001a\u0004\b=\u0010\u001cR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u00107\u001a\u0004\b>\u0010\u001cR#\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n8\u0006¢\u0006\f\n\u0004\b\r\u0010?\u001a\u0004\b@\u0010$R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010A\u001a\u0004\bB\u0010&R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010C\u001a\u0004\bD\u0010(R\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u00107\u001a\u0004\bE\u0010\u001cR\u0017\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u00107\u001a\u0004\bF\u0010\u001cR\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010G\u001a\u0004\b\u0015\u0010,R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010H\u001a\u0004\bI\u0010.R\u0017\u0010\u0018\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u00107\u001a\u0004\bJ\u0010\u001c¨\u0006K"}, m122960d2 = {"Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/DealsTypeaheadData;", "", "", "expUserId", "guid", "", "siteId", C20314k.a.f69542n, "textFieldPlaceHolder", "inputValue", "Ln0/i1;", "", "Lod3/d;", "suggestions", "Ln10/e0;", "typeaheadInfoFragment", "Ln10/a;", "locationField", "emptyResultsPlaceholder", "emptyResultsPrimary", "", "isDestination", "Ln10/a$b;", "changeAnalytics", "dateFormat", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ln0/i1;Ln10/e0;Ln10/a;Ljava/lang/String;Ljava/lang/String;ZLn10/a$b;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()I", "component4", "component5", "component6", "component7", "()Ln0/i1;", "component8", "()Ln10/e0;", "component9", "()Ln10/a;", "component10", "component11", "component12", "()Z", "component13", "()Ln10/a$b;", "component14", "copy", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ln0/i1;Ln10/e0;Ln10/a;Ljava/lang/String;Ljava/lang/String;ZLn10/a$b;Ljava/lang/String;)Lcom/eg/shareduicomponents/dealdiscovery/searchForm/data/typeahead/DealsTypeaheadData;", "toString", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getExpUserId", "getGuid", "I", "getSiteId", "getLocale", "getTextFieldPlaceHolder", "getInputValue", "Ln0/i1;", "getSuggestions", "Ln10/e0;", "getTypeaheadInfoFragment", "Ln10/a;", "getLocationField", "getEmptyResultsPlaceholder", "getEmptyResultsPrimary", "Z", "Ln10/a$b;", "getChangeAnalytics", "getDateFormat", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes18.dex */
public final /* data */ class DealsTypeaheadData {
    public static final int $stable = 0;
    private final EgdsSearchFormLocationField.ChangeAnalytics changeAnalytics;

    @NotNull
    private final String dateFormat;

    @NotNull
    private final String emptyResultsPlaceholder;

    @NotNull
    private final String emptyResultsPrimary;

    @NotNull
    private final String expUserId;

    @NotNull
    private final String guid;

    @NotNull
    private final String inputValue;
    private final boolean isDestination;

    @NotNull
    private final String locale;
    private final EgdsSearchFormLocationField locationField;
    private final int siteId;

    @NotNull
    private final InterfaceC53449i1<List<EGDSTypeaheadList>> suggestions;

    @NotNull
    private final String textFieldPlaceHolder;
    private final TypeaheadInfoFragment typeaheadInfoFragment;

    public DealsTypeaheadData(@NotNull String expUserId, @NotNull String guid, int i14, @NotNull String locale, @NotNull String textFieldPlaceHolder, @NotNull String inputValue, @NotNull InterfaceC53449i1<List<EGDSTypeaheadList>> suggestions, TypeaheadInfoFragment typeaheadInfoFragment, EgdsSearchFormLocationField egdsSearchFormLocationField, @NotNull String emptyResultsPlaceholder, @NotNull String emptyResultsPrimary, boolean z14, EgdsSearchFormLocationField.ChangeAnalytics changeAnalytics, @NotNull String dateFormat) {
        Intrinsics.checkNotNullParameter(expUserId, "expUserId");
        Intrinsics.checkNotNullParameter(guid, "guid");
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(textFieldPlaceHolder, "textFieldPlaceHolder");
        Intrinsics.checkNotNullParameter(inputValue, "inputValue");
        Intrinsics.checkNotNullParameter(suggestions, "suggestions");
        Intrinsics.checkNotNullParameter(emptyResultsPlaceholder, "emptyResultsPlaceholder");
        Intrinsics.checkNotNullParameter(emptyResultsPrimary, "emptyResultsPrimary");
        Intrinsics.checkNotNullParameter(dateFormat, "dateFormat");
        this.expUserId = expUserId;
        this.guid = guid;
        this.siteId = i14;
        this.locale = locale;
        this.textFieldPlaceHolder = textFieldPlaceHolder;
        this.inputValue = inputValue;
        this.suggestions = suggestions;
        this.typeaheadInfoFragment = typeaheadInfoFragment;
        this.locationField = egdsSearchFormLocationField;
        this.emptyResultsPlaceholder = emptyResultsPlaceholder;
        this.emptyResultsPrimary = emptyResultsPrimary;
        this.isDestination = z14;
        this.changeAnalytics = changeAnalytics;
        this.dateFormat = dateFormat;
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getExpUserId() {
        return this.expUserId;
    }

    @NotNull
    /* renamed from: component10, reason: from getter */
    public final String getEmptyResultsPlaceholder() {
        return this.emptyResultsPlaceholder;
    }

    @NotNull
    /* renamed from: component11, reason: from getter */
    public final String getEmptyResultsPrimary() {
        return this.emptyResultsPrimary;
    }

    /* renamed from: component12, reason: from getter */
    public final boolean getIsDestination() {
        return this.isDestination;
    }

    /* renamed from: component13, reason: from getter */
    public final EgdsSearchFormLocationField.ChangeAnalytics getChangeAnalytics() {
        return this.changeAnalytics;
    }

    @NotNull
    /* renamed from: component14, reason: from getter */
    public final String getDateFormat() {
        return this.dateFormat;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getGuid() {
        return this.guid;
    }

    /* renamed from: component3, reason: from getter */
    public final int getSiteId() {
        return this.siteId;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getLocale() {
        return this.locale;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getTextFieldPlaceHolder() {
        return this.textFieldPlaceHolder;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getInputValue() {
        return this.inputValue;
    }

    @NotNull
    public final InterfaceC53449i1<List<EGDSTypeaheadList>> component7() {
        return this.suggestions;
    }

    /* renamed from: component8, reason: from getter */
    public final TypeaheadInfoFragment getTypeaheadInfoFragment() {
        return this.typeaheadInfoFragment;
    }

    /* renamed from: component9, reason: from getter */
    public final EgdsSearchFormLocationField getLocationField() {
        return this.locationField;
    }

    @NotNull
    public final DealsTypeaheadData copy(@NotNull String expUserId, @NotNull String guid, int siteId, @NotNull String locale, @NotNull String textFieldPlaceHolder, @NotNull String inputValue, @NotNull InterfaceC53449i1<List<EGDSTypeaheadList>> suggestions, TypeaheadInfoFragment typeaheadInfoFragment, EgdsSearchFormLocationField locationField, @NotNull String emptyResultsPlaceholder, @NotNull String emptyResultsPrimary, boolean isDestination, EgdsSearchFormLocationField.ChangeAnalytics changeAnalytics, @NotNull String dateFormat) {
        Intrinsics.checkNotNullParameter(expUserId, "expUserId");
        Intrinsics.checkNotNullParameter(guid, "guid");
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(textFieldPlaceHolder, "textFieldPlaceHolder");
        Intrinsics.checkNotNullParameter(inputValue, "inputValue");
        Intrinsics.checkNotNullParameter(suggestions, "suggestions");
        Intrinsics.checkNotNullParameter(emptyResultsPlaceholder, "emptyResultsPlaceholder");
        Intrinsics.checkNotNullParameter(emptyResultsPrimary, "emptyResultsPrimary");
        Intrinsics.checkNotNullParameter(dateFormat, "dateFormat");
        return new DealsTypeaheadData(expUserId, guid, siteId, locale, textFieldPlaceHolder, inputValue, suggestions, typeaheadInfoFragment, locationField, emptyResultsPlaceholder, emptyResultsPrimary, isDestination, changeAnalytics, dateFormat);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DealsTypeaheadData)) {
            return false;
        }
        DealsTypeaheadData dealsTypeaheadData = (DealsTypeaheadData) other;
        return Intrinsics.m123810e(this.expUserId, dealsTypeaheadData.expUserId) && Intrinsics.m123810e(this.guid, dealsTypeaheadData.guid) && this.siteId == dealsTypeaheadData.siteId && Intrinsics.m123810e(this.locale, dealsTypeaheadData.locale) && Intrinsics.m123810e(this.textFieldPlaceHolder, dealsTypeaheadData.textFieldPlaceHolder) && Intrinsics.m123810e(this.inputValue, dealsTypeaheadData.inputValue) && Intrinsics.m123810e(this.suggestions, dealsTypeaheadData.suggestions) && Intrinsics.m123810e(this.typeaheadInfoFragment, dealsTypeaheadData.typeaheadInfoFragment) && Intrinsics.m123810e(this.locationField, dealsTypeaheadData.locationField) && Intrinsics.m123810e(this.emptyResultsPlaceholder, dealsTypeaheadData.emptyResultsPlaceholder) && Intrinsics.m123810e(this.emptyResultsPrimary, dealsTypeaheadData.emptyResultsPrimary) && this.isDestination == dealsTypeaheadData.isDestination && Intrinsics.m123810e(this.changeAnalytics, dealsTypeaheadData.changeAnalytics) && Intrinsics.m123810e(this.dateFormat, dealsTypeaheadData.dateFormat);
    }

    public final EgdsSearchFormLocationField.ChangeAnalytics getChangeAnalytics() {
        return this.changeAnalytics;
    }

    @NotNull
    public final String getDateFormat() {
        return this.dateFormat;
    }

    @NotNull
    public final String getEmptyResultsPlaceholder() {
        return this.emptyResultsPlaceholder;
    }

    @NotNull
    public final String getEmptyResultsPrimary() {
        return this.emptyResultsPrimary;
    }

    @NotNull
    public final String getExpUserId() {
        return this.expUserId;
    }

    @NotNull
    public final String getGuid() {
        return this.guid;
    }

    @NotNull
    public final String getInputValue() {
        return this.inputValue;
    }

    @NotNull
    public final String getLocale() {
        return this.locale;
    }

    public final EgdsSearchFormLocationField getLocationField() {
        return this.locationField;
    }

    public final int getSiteId() {
        return this.siteId;
    }

    @NotNull
    public final InterfaceC53449i1<List<EGDSTypeaheadList>> getSuggestions() {
        return this.suggestions;
    }

    @NotNull
    public final String getTextFieldPlaceHolder() {
        return this.textFieldPlaceHolder;
    }

    public final TypeaheadInfoFragment getTypeaheadInfoFragment() {
        return this.typeaheadInfoFragment;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.expUserId.hashCode() * 31) + this.guid.hashCode()) * 31) + Integer.hashCode(this.siteId)) * 31) + this.locale.hashCode()) * 31) + this.textFieldPlaceHolder.hashCode()) * 31) + this.inputValue.hashCode()) * 31) + this.suggestions.hashCode()) * 31;
        TypeaheadInfoFragment typeaheadInfoFragment = this.typeaheadInfoFragment;
        int iHashCode2 = (iHashCode + (typeaheadInfoFragment == null ? 0 : typeaheadInfoFragment.hashCode())) * 31;
        EgdsSearchFormLocationField egdsSearchFormLocationField = this.locationField;
        int iHashCode3 = (((((((iHashCode2 + (egdsSearchFormLocationField == null ? 0 : egdsSearchFormLocationField.hashCode())) * 31) + this.emptyResultsPlaceholder.hashCode()) * 31) + this.emptyResultsPrimary.hashCode()) * 31) + Boolean.hashCode(this.isDestination)) * 31;
        EgdsSearchFormLocationField.ChangeAnalytics changeAnalytics = this.changeAnalytics;
        return ((iHashCode3 + (changeAnalytics != null ? changeAnalytics.hashCode() : 0)) * 31) + this.dateFormat.hashCode();
    }

    public final boolean isDestination() {
        return this.isDestination;
    }

    @NotNull
    public String toString() {
        return "DealsTypeaheadData(expUserId=" + this.expUserId + ", guid=" + this.guid + ", siteId=" + this.siteId + ", locale=" + this.locale + ", textFieldPlaceHolder=" + this.textFieldPlaceHolder + ", inputValue=" + this.inputValue + ", suggestions=" + this.suggestions + ", typeaheadInfoFragment=" + this.typeaheadInfoFragment + ", locationField=" + this.locationField + ", emptyResultsPlaceholder=" + this.emptyResultsPlaceholder + ", emptyResultsPrimary=" + this.emptyResultsPrimary + ", isDestination=" + this.isDestination + ", changeAnalytics=" + this.changeAnalytics + ", dateFormat=" + this.dateFormat + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ DealsTypeaheadData(String str, String str2, int i14, String str3, String str4, String str5, InterfaceC53449i1 interfaceC53449i1, TypeaheadInfoFragment typeaheadInfoFragment, EgdsSearchFormLocationField egdsSearchFormLocationField, String str6, String str7, boolean z14, EgdsSearchFormLocationField.ChangeAnalytics changeAnalytics, String str8, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        String str9;
        String str10;
        boolean isDestination;
        String str11 = (i15 & 32) != 0 ? "" : str5;
        InterfaceC53449i1 interfaceC53449i1M167685f = (i15 & 64) != 0 ? C53513x2.m167685f(C41063f.m123527n(), null, 2, null) : interfaceC53449i1;
        TypeaheadInfoFragment typeaheadInfoFragment2 = (i15 & 128) != 0 ? null : typeaheadInfoFragment;
        EgdsSearchFormLocationField egdsSearchFormLocationField2 = (i15 & 256) != 0 ? null : egdsSearchFormLocationField;
        if ((i15 & 512) != 0) {
            String emptyResultsPlaceholder = typeaheadInfoFragment2 != null ? typeaheadInfoFragment2.getEmptyResultsPlaceholder() : null;
            str9 = emptyResultsPlaceholder == null ? "" : emptyResultsPlaceholder;
        } else {
            str9 = str6;
        }
        if ((i15 & 1024) != 0) {
            String emptyResultsPlaceholder2 = typeaheadInfoFragment2 != null ? typeaheadInfoFragment2.getEmptyResultsPlaceholder() : null;
            str10 = emptyResultsPlaceholder2 == null ? "" : emptyResultsPlaceholder2;
        } else {
            str10 = str7;
        }
        if ((i15 & 2048) != 0) {
            isDestination = typeaheadInfoFragment2 != null ? typeaheadInfoFragment2.getIsDestination() : true;
        } else {
            isDestination = z14;
        }
        this(str, str2, i14, str3, str4, str11, interfaceC53449i1M167685f, typeaheadInfoFragment2, egdsSearchFormLocationField2, str9, str10, isDestination, (i15 & 4096) != 0 ? null : changeAnalytics, (i15 & Segment.SIZE) != 0 ? "MMM d" : str8);
    }
}
