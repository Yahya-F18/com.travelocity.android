package com.expedia.bookings.androidcommon.filters.viewmodel;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TextInputFilterViewModel.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010\u001e\u001a\u00020\nHÆ\u0003J\t\u0010\u001f\u001a\u00020\fHÆ\u0003JQ\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010!\u001a\u00020\f2\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0018¨\u0006'"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/filters/viewmodel/TextInputFilterOptions;", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterOptions;", "id", "", "title", "placeholder", "value", "action", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterAction;", "analytics", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterAnalytics;", "isDestination", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterAction;Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterAnalytics;Z)V", "getId", "()Ljava/lang/String;", "getTitle", "getPlaceholder", "getValue", "getAction", "()Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterAction;", "getAnalytics", "()Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterAnalytics;", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "", "hashCode", "", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TextInputFilterOptions extends FilterOptions {
    public static final int $stable = 0;
    private final FilterAction action;

    @NotNull
    private final FilterAnalytics analytics;

    @NotNull
    private final String id;
    private final boolean isDestination;

    @NotNull
    private final String placeholder;

    @NotNull
    private final String title;

    @NotNull
    private final String value;

    public /* synthetic */ TextInputFilterOptions(String str, String str2, String str3, String str4, FilterAction filterAction, FilterAnalytics filterAnalytics, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, filterAction, filterAnalytics, (i14 & 64) != 0 ? false : z14);
    }

    public static /* synthetic */ TextInputFilterOptions copy$default(TextInputFilterOptions textInputFilterOptions, String str, String str2, String str3, String str4, FilterAction filterAction, FilterAnalytics filterAnalytics, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = textInputFilterOptions.id;
        }
        if ((i14 & 2) != 0) {
            str2 = textInputFilterOptions.title;
        }
        if ((i14 & 4) != 0) {
            str3 = textInputFilterOptions.placeholder;
        }
        if ((i14 & 8) != 0) {
            str4 = textInputFilterOptions.value;
        }
        if ((i14 & 16) != 0) {
            filterAction = textInputFilterOptions.action;
        }
        if ((i14 & 32) != 0) {
            filterAnalytics = textInputFilterOptions.analytics;
        }
        if ((i14 & 64) != 0) {
            z14 = textInputFilterOptions.isDestination;
        }
        FilterAnalytics filterAnalytics2 = filterAnalytics;
        boolean z15 = z14;
        FilterAction filterAction2 = filterAction;
        String str5 = str3;
        return textInputFilterOptions.copy(str, str2, str5, str4, filterAction2, filterAnalytics2, z15);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getPlaceholder() {
        return this.placeholder;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    /* renamed from: component5, reason: from getter */
    public final FilterAction getAction() {
        return this.action;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final FilterAnalytics getAnalytics() {
        return this.analytics;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getIsDestination() {
        return this.isDestination;
    }

    @NotNull
    public final TextInputFilterOptions copy(@NotNull String id4, @NotNull String title, @NotNull String placeholder, @NotNull String value, FilterAction action, @NotNull FilterAnalytics analytics, boolean isDestination) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(placeholder, "placeholder");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        return new TextInputFilterOptions(id4, title, placeholder, value, action, analytics, isDestination);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextInputFilterOptions)) {
            return false;
        }
        TextInputFilterOptions textInputFilterOptions = (TextInputFilterOptions) other;
        return Intrinsics.m123810e(this.id, textInputFilterOptions.id) && Intrinsics.m123810e(this.title, textInputFilterOptions.title) && Intrinsics.m123810e(this.placeholder, textInputFilterOptions.placeholder) && Intrinsics.m123810e(this.value, textInputFilterOptions.value) && this.action == textInputFilterOptions.action && Intrinsics.m123810e(this.analytics, textInputFilterOptions.analytics) && this.isDestination == textInputFilterOptions.isDestination;
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.FilterOptions
    public FilterAction getAction() {
        return this.action;
    }

    @NotNull
    public final FilterAnalytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getPlaceholder() {
        return this.placeholder;
    }

    @Override // com.expedia.bookings.androidcommon.filters.viewmodel.FilterOptions
    @NotNull
    public String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        int iHashCode = ((((((this.id.hashCode() * 31) + this.title.hashCode()) * 31) + this.placeholder.hashCode()) * 31) + this.value.hashCode()) * 31;
        FilterAction filterAction = this.action;
        return ((((iHashCode + (filterAction == null ? 0 : filterAction.hashCode())) * 31) + this.analytics.hashCode()) * 31) + Boolean.hashCode(this.isDestination);
    }

    public final boolean isDestination() {
        return this.isDestination;
    }

    @NotNull
    public String toString() {
        return "TextInputFilterOptions(id=" + this.id + ", title=" + this.title + ", placeholder=" + this.placeholder + ", value=" + this.value + ", action=" + this.action + ", analytics=" + this.analytics + ", isDestination=" + this.isDestination + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextInputFilterOptions(@NotNull String id4, @NotNull String title, @NotNull String placeholder, @NotNull String value, FilterAction filterAction, @NotNull FilterAnalytics analytics, boolean z14) {
        super(FilterType.INPUT_TEXT, title, null, 4, null);
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(placeholder, "placeholder");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.id = id4;
        this.title = title;
        this.placeholder = placeholder;
        this.value = value;
        this.action = filterAction;
        this.analytics = analytics;
        this.isDestination = z14;
    }
}
