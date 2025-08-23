package com.expedia.bookings.androidcommon.search.suggestion;

import com.expedia.bookings.androidcommon.utils.stringFetcher.HtmlCompat;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.data.travelgraph.SearchInfo;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.EnumC72525i;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78331a;
import vt3.C78332b;

/* compiled from: BaseSuggestionViewModel.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H$¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H$¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\r\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001a\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u001c\u0010\u001dR%\u0010 \u001a\u0010\u0012\f\u0012\n \u001f*\u0004\u0018\u00010\u00040\u00040\u001e8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R%\u0010$\u001a\u0010\u0012\f\u0012\n \u001f*\u0004\u0018\u00010\u00070\u00070\u001e8\u0006¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b%\u0010#R%\u0010&\u001a\u0010\u0012\f\u0012\n \u001f*\u0004\u0018\u00010\u001b0\u001b0\u001e8\u0006¢\u0006\f\n\u0004\b&\u0010!\u001a\u0004\b&\u0010#R%\u0010'\u001a\u0010\u0012\f\u0012\n \u001f*\u0004\u0018\u00010\u000f0\u000f0\u001e8\u0006¢\u0006\f\n\u0004\b'\u0010!\u001a\u0004\b(\u0010#R%\u0010*\u001a\u0010\u0012\f\u0012\n \u001f*\u0004\u0018\u00010\u00070\u00070)8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R%\u0010.\u001a\u0010\u0012\f\u0012\n \u001f*\u0004\u0018\u00010\u00070\u00070)8\u0006¢\u0006\f\n\u0004\b.\u0010+\u001a\u0004\b/\u0010-R%\u00101\u001a\u0010\u0012\f\u0012\n \u001f*\u0004\u0018\u000100000\u001e8\u0006¢\u0006\f\n\u0004\b1\u0010!\u001a\u0004\b2\u0010#R%\u00103\u001a\u0010\u0012\f\u0012\n \u001f*\u0004\u0018\u00010\u00070\u00070)8\u0006¢\u0006\f\n\u0004\b3\u0010+\u001a\u0004\b4\u0010-R%\u00105\u001a\u0010\u0012\f\u0012\n \u001f*\u0004\u0018\u00010\u00070\u00070)8\u0006¢\u0006\f\n\u0004\b5\u0010+\u001a\u0004\b6\u0010-R\"\u0010\u000b\u001a\u00020\n8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b\u000b\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010\u000eR$\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010\u0014¨\u0006?"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/search/suggestion/BaseSuggestionViewModel;", "", "<init>", "()V", "", "getTitle", "()Ljava/lang/CharSequence;", "", "getSubTitle", "()Ljava/lang/String;", "Lcom/expedia/bookings/data/SuggestionV4;", "suggestion", "", "bind", "(Lcom/expedia/bookings/data/SuggestionV4;)V", "", "getIcon", "()I", "Lcom/expedia/bookings/data/travelgraph/SearchInfo;", "searchInfo", "(Lcom/expedia/bookings/data/travelgraph/SearchInfo;)V", PillElement.JSON_PROPERTY_LABEL, "bindLabel", "(Ljava/lang/String;)V", "getDisplayName", "(Lcom/expedia/bookings/data/SuggestionV4;)Ljava/lang/String;", "getShortName", "", "isChild", "(Lcom/expedia/bookings/data/SuggestionV4;)Z", "Lvt3/a;", "kotlin.jvm.PlatformType", "titleObservable", "Lvt3/a;", "getTitleObservable", "()Lvt3/a;", "subtitleObservable", "getSubtitleObservable", "isChildObservable", "iconObservable", "getIconObservable", "Lvt3/b;", "suggestionLabelTitleObservable", "Lvt3/b;", "getSuggestionLabelTitleObservable", "()Lvt3/b;", "iconContentDescriptionObservable", "getIconContentDescriptionObservable", "Ltf3/i;", "titleFontStyleObservable", "getTitleFontStyleObservable", "primaryDisplayNameObservable", "getPrimaryDisplayNameObservable", "secondaryDisplayNameObservable", "getSecondaryDisplayNameObservable", "Lcom/expedia/bookings/data/SuggestionV4;", "getSuggestion", "()Lcom/expedia/bookings/data/SuggestionV4;", "setSuggestion", "Lcom/expedia/bookings/data/travelgraph/SearchInfo;", "getSearchInfo", "()Lcom/expedia/bookings/data/travelgraph/SearchInfo;", "setSearchInfo", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public abstract class BaseSuggestionViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<String> iconContentDescriptionObservable;

    @NotNull
    private final C78331a<Integer> iconObservable;

    @NotNull
    private final C78331a<Boolean> isChildObservable;

    @NotNull
    private final C78332b<String> primaryDisplayNameObservable;
    private SearchInfo searchInfo;

    @NotNull
    private final C78332b<String> secondaryDisplayNameObservable;

    @NotNull
    private final C78331a<String> subtitleObservable;
    protected SuggestionV4 suggestion;

    @NotNull
    private final C78332b<String> suggestionLabelTitleObservable;

    @NotNull
    private final C78331a<EnumC72525i> titleFontStyleObservable;

    @NotNull
    private final C78331a<CharSequence> titleObservable;

    public BaseSuggestionViewModel() {
        C78331a<CharSequence> c78331aM246046c = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c, "create(...)");
        this.titleObservable = c78331aM246046c;
        C78331a<String> c78331aM246046c2 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c2, "create(...)");
        this.subtitleObservable = c78331aM246046c2;
        C78331a<Boolean> c78331aM246046c3 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c3, "create(...)");
        this.isChildObservable = c78331aM246046c3;
        C78331a<Integer> c78331aM246046c4 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c4, "create(...)");
        this.iconObservable = c78331aM246046c4;
        C78332b<String> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.suggestionLabelTitleObservable = c78332bM246056c;
        C78332b<String> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.iconContentDescriptionObservable = c78332bM246056c2;
        C78331a<EnumC72525i> c78331aM246046c5 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c5, "create(...)");
        this.titleFontStyleObservable = c78331aM246046c5;
        C78332b<String> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.primaryDisplayNameObservable = c78332bM246056c3;
        C78332b<String> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.secondaryDisplayNameObservable = c78332bM246056c4;
    }

    public final void bind(@NotNull SuggestionV4 suggestion) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(suggestion, "suggestion");
        setSuggestion(suggestion);
        this.titleObservable.onNext(getTitle());
        this.subtitleObservable.onNext(getSubTitle());
        this.titleFontStyleObservable.onNext(getSubTitle().length() == 0 ? EnumC72525i.f292902e : EnumC72525i.f292907j);
        this.isChildObservable.onNext(Boolean.valueOf(isChild(suggestion) && !suggestion.isHistoryItem()));
        this.iconObservable.onNext(Integer.valueOf(getIcon()));
        this.iconContentDescriptionObservable.onNext("");
        SuggestionV4.RegionNames regionNames = suggestion.regionNames;
        if (regionNames != null && (str2 = regionNames.primaryDisplayName) != null) {
            this.primaryDisplayNameObservable.onNext(str2);
        }
        SuggestionV4.RegionNames regionNames2 = suggestion.regionNames;
        if (regionNames2 == null || (str = regionNames2.secondaryDisplayName) == null) {
            return;
        }
        this.secondaryDisplayNameObservable.onNext(str);
    }

    public final void bindLabel(@NotNull String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        this.suggestionLabelTitleObservable.onNext(label);
    }

    @NotNull
    public String getDisplayName(@NotNull SuggestionV4 suggestion) {
        Intrinsics.checkNotNullParameter(suggestion, "suggestion");
        HtmlCompat htmlCompat = HtmlCompat.INSTANCE;
        String displayNameOrAnyAvailable = suggestion.regionNames.getDisplayNameOrAnyAvailable();
        Intrinsics.checkNotNullExpressionValue(displayNameOrAnyAvailable, "getDisplayNameOrAnyAvailable(...)");
        return htmlCompat.stripHtml(displayNameOrAnyAvailable);
    }

    public int getIcon() {
        return getSuggestion().isHistoryItem() ? C18515R.drawable.icon__history : getSuggestion().iconType == SuggestionV4.IconType.CURRENT_LOCATION_ICON ? C18515R.drawable.icon__my_location : C18515R.drawable.icon__place;
    }

    @NotNull
    public final C78332b<String> getIconContentDescriptionObservable() {
        return this.iconContentDescriptionObservable;
    }

    @NotNull
    public final C78331a<Integer> getIconObservable() {
        return this.iconObservable;
    }

    @NotNull
    public final C78332b<String> getPrimaryDisplayNameObservable() {
        return this.primaryDisplayNameObservable;
    }

    public final SearchInfo getSearchInfo() {
        return this.searchInfo;
    }

    @NotNull
    public final C78332b<String> getSecondaryDisplayNameObservable() {
        return this.secondaryDisplayNameObservable;
    }

    @NotNull
    public String getShortName(@NotNull SuggestionV4 suggestion) {
        Intrinsics.checkNotNullParameter(suggestion, "suggestion");
        HtmlCompat htmlCompat = HtmlCompat.INSTANCE;
        String shortName = suggestion.regionNames.shortName;
        Intrinsics.checkNotNullExpressionValue(shortName, "shortName");
        return htmlCompat.stripHtml(shortName);
    }

    @NotNull
    public abstract String getSubTitle();

    @NotNull
    public final C78331a<String> getSubtitleObservable() {
        return this.subtitleObservable;
    }

    @NotNull
    public final SuggestionV4 getSuggestion() {
        SuggestionV4 suggestionV4 = this.suggestion;
        if (suggestionV4 != null) {
            return suggestionV4;
        }
        Intrinsics.m123828w("suggestion");
        return null;
    }

    @NotNull
    public final C78332b<String> getSuggestionLabelTitleObservable() {
        return this.suggestionLabelTitleObservable;
    }

    @NotNull
    public abstract CharSequence getTitle();

    @NotNull
    public final C78331a<EnumC72525i> getTitleFontStyleObservable() {
        return this.titleFontStyleObservable;
    }

    @NotNull
    public final C78331a<CharSequence> getTitleObservable() {
        return this.titleObservable;
    }

    public final boolean isChild(@NotNull SuggestionV4 suggestion) {
        Intrinsics.checkNotNullParameter(suggestion, "suggestion");
        SuggestionV4.HierarchyInfo hierarchyInfo = suggestion.hierarchyInfo;
        if (hierarchyInfo != null) {
            return hierarchyInfo.isChild;
        }
        return false;
    }

    @NotNull
    public final C78331a<Boolean> isChildObservable() {
        return this.isChildObservable;
    }

    public final void setSearchInfo(SearchInfo searchInfo) {
        this.searchInfo = searchInfo;
    }

    public final void setSuggestion(@NotNull SuggestionV4 suggestionV4) {
        Intrinsics.checkNotNullParameter(suggestionV4, "<set-?>");
        this.suggestion = suggestionV4;
    }

    public final void bind(@NotNull SearchInfo searchInfo) {
        Intrinsics.checkNotNullParameter(searchInfo, "searchInfo");
        this.searchInfo = searchInfo;
        bind(searchInfo.getDestination());
    }
}
