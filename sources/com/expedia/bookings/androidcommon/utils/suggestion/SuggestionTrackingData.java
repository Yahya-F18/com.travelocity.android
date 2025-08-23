package com.expedia.bookings.androidcommon.utils.suggestion;

import com.expedia.bookings.androidcommon.utils.stringFetcher.HtmlCompat;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.utils.Strings;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TabElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SuggestionTrackingData.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u00104\u001a\u0002052\u0006\u00106\u001a\u00020/J\u0006\u00107\u001a\u00020\u000eJ\u0006\u00108\u001a\u00020\u000eR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0007\"\u0004\b\u001a\u0010\tR\u001a\u0010\u001b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0007\"\u0004\b\u001d\u0010\tR\u001a\u0010\u001e\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0016\"\u0004\b \u0010\u0018R\u001c\u0010!\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0010\"\u0004\b#\u0010\u0012R\u001c\u0010$\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0010\"\u0004\b&\u0010\u0012R\u001c\u0010'\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0010\"\u0004\b)\u0010\u0012R\u001a\u0010*\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0010\"\u0004\b,\u0010\u0012R\"\u0010-\u001a\n\u0012\u0004\u0012\u00020/\u0018\u00010.X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103¨\u00069"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/suggestion/SuggestionTrackingData;", "", "<init>", "()V", "userSelectedEssQueryResponse", "", "getUserSelectedEssQueryResponse", "()Z", "setUserSelectedEssQueryResponse", "(Z)V", "userHadEditedQuery", "getUserHadEditedQuery", "setUserHadEditedQuery", "queryString", "", "getQueryString", "()Ljava/lang/String;", "setQueryString", "(Ljava/lang/String;)V", "selectedSuggestionPosition", "", "getSelectedSuggestionPosition", "()I", "setSelectedSuggestionPosition", "(I)V", "isChild", "setChild", "hasChildren", "getHasChildren", "setHasChildren", "suggestionsShownCount", "getSuggestionsShownCount", "setSuggestionsShownCount", "suggestionGaiaId", "getSuggestionGaiaId", "setSuggestionGaiaId", "suggestionType", "getSuggestionType", "setSuggestionType", TabElement.JSON_PROPERTY_DISPLAY_NAME, "getDisplayName", "setDisplayName", "requestId", "getRequestId", "setRequestId", "suggestions", "", "Lcom/expedia/bookings/data/SuggestionV4;", "getSuggestions", "()Ljava/util/List;", "setSuggestions", "(Ljava/util/List;)V", "updateData", "", "suggestion", "getQueryAndRequestId", "getSuggestionDisplayName", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class SuggestionTrackingData {
    public static final int $stable = 8;
    private String displayName;
    private boolean hasChildren;
    private boolean isChild;

    @NotNull
    private String queryString = "";

    @NotNull
    private String requestId = "";
    private int selectedSuggestionPosition;
    private String suggestionGaiaId;
    private String suggestionType;
    private List<? extends SuggestionV4> suggestions;
    private int suggestionsShownCount;
    private boolean userHadEditedQuery;
    private boolean userSelectedEssQueryResponse;

    public final String getDisplayName() {
        return this.displayName;
    }

    public final boolean getHasChildren() {
        return this.hasChildren;
    }

    @NotNull
    public final String getQueryAndRequestId() {
        String str = "\"" + this.queryString + "\"";
        if (!Strings.isNotEmpty(this.requestId)) {
            return str;
        }
        return str + "|" + this.requestId;
    }

    @NotNull
    public final String getQueryString() {
        return this.queryString;
    }

    @NotNull
    public final String getRequestId() {
        return this.requestId;
    }

    public final int getSelectedSuggestionPosition() {
        return this.selectedSuggestionPosition;
    }

    @NotNull
    public final String getSuggestionDisplayName() {
        if (!Strings.isNotEmpty(this.displayName)) {
            return this.queryString;
        }
        String str = this.displayName;
        Intrinsics.m123812g(str);
        return str;
    }

    public final String getSuggestionGaiaId() {
        return this.suggestionGaiaId;
    }

    public final String getSuggestionType() {
        return this.suggestionType;
    }

    public final List<SuggestionV4> getSuggestions() {
        return this.suggestions;
    }

    public final int getSuggestionsShownCount() {
        return this.suggestionsShownCount;
    }

    public final boolean getUserHadEditedQuery() {
        return this.userHadEditedQuery;
    }

    public final boolean getUserSelectedEssQueryResponse() {
        return this.userSelectedEssQueryResponse;
    }

    /* renamed from: isChild, reason: from getter */
    public final boolean getIsChild() {
        return this.isChild;
    }

    public final void setChild(boolean z14) {
        this.isChild = z14;
    }

    public final void setDisplayName(String str) {
        this.displayName = str;
    }

    public final void setHasChildren(boolean z14) {
        this.hasChildren = z14;
    }

    public final void setQueryString(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.queryString = str;
    }

    public final void setRequestId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.requestId = str;
    }

    public final void setSelectedSuggestionPosition(int i14) {
        this.selectedSuggestionPosition = i14;
    }

    public final void setSuggestionGaiaId(String str) {
        this.suggestionGaiaId = str;
    }

    public final void setSuggestionType(String str) {
        this.suggestionType = str;
    }

    public final void setSuggestions(List<? extends SuggestionV4> list) {
        this.suggestions = list;
    }

    public final void setSuggestionsShownCount(int i14) {
        this.suggestionsShownCount = i14;
    }

    public final void setUserHadEditedQuery(boolean z14) {
        this.userHadEditedQuery = z14;
    }

    public final void setUserSelectedEssQueryResponse(boolean z14) {
        this.userSelectedEssQueryResponse = z14;
    }

    public final void updateData(@NotNull SuggestionV4 suggestion) {
        String str;
        Intrinsics.checkNotNullParameter(suggestion, "suggestion");
        this.suggestionGaiaId = suggestion.gaiaId;
        this.suggestionType = suggestion.type;
        HtmlCompat htmlCompat = HtmlCompat.INSTANCE;
        SuggestionV4.RegionNames regionNames = suggestion.regionNames;
        if (regionNames == null || (str = regionNames.displayName) == null) {
            str = "";
        }
        this.displayName = htmlCompat.stripHtml(str);
    }
}
