package lt;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import ke.UiPrimaryButton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.EnumC46784am;
import org.jetbrains.annotations.NotNull;
import re.EgdsTextInputField;

/* compiled from: HelpArticleSearchBarContent.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u0018\u001cB)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u0016\u0010\r¨\u0006$"}, m122960d2 = {"Llt/z1;", "Lma/m0;", "Llt/z1$a;", OTUXParamsKeys.OT_UX_SEARCH_BAR, "Llt/z1$b;", "searchButton", "Lmd0/am;", "searchType", "", "waitMessage", "<init>", "(Llt/z1$a;Llt/z1$b;Lmd0/am;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Llt/z1$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Llt/z1$a;", "e", "Llt/z1$b;", "b", "()Llt/z1$b;", PhoneLaunchActivity.TAG, "Lmd0/am;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/am;", "g", "Ljava/lang/String;", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lt.z1, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class HelpArticleSearchBarContent implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final SearchBar searchBar;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final SearchButton searchButton;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC46784am searchType;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String waitMessage;

    /* compiled from: HelpArticleSearchBarContent.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llt/z1$a;", "", "", "__typename", "Lre/tu;", "egdsTextInputField", "<init>", "(Ljava/lang/String;Lre/tu;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/tu;", "()Lre/tu;", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lt.z1$a, reason: from toString */
    public static final /* data */ class SearchBar {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsTextInputField egdsTextInputField;

        public SearchBar(@NotNull String __typename, @NotNull EgdsTextInputField egdsTextInputField) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsTextInputField, "egdsTextInputField");
            this.__typename = __typename;
            this.egdsTextInputField = egdsTextInputField;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsTextInputField getEgdsTextInputField() {
            return this.egdsTextInputField;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SearchBar)) {
                return false;
            }
            SearchBar searchBar = (SearchBar) other;
            return Intrinsics.m123810e(this.__typename, searchBar.__typename) && Intrinsics.m123810e(this.egdsTextInputField, searchBar.egdsTextInputField);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsTextInputField.hashCode();
        }

        @NotNull
        public String toString() {
            return "SearchBar(__typename=" + this.__typename + ", egdsTextInputField=" + this.egdsTextInputField + ")";
        }
    }

    /* compiled from: HelpArticleSearchBarContent.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llt/z1$b;", "", "", "__typename", "Lke/w3;", "uiPrimaryButton", "<init>", "(Ljava/lang/String;Lke/w3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/w3;", "()Lke/w3;", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lt.z1$b, reason: from toString */
    public static final /* data */ class SearchButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UiPrimaryButton uiPrimaryButton;

        public SearchButton(@NotNull String __typename, @NotNull UiPrimaryButton uiPrimaryButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uiPrimaryButton, "uiPrimaryButton");
            this.__typename = __typename;
            this.uiPrimaryButton = uiPrimaryButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UiPrimaryButton getUiPrimaryButton() {
            return this.uiPrimaryButton;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SearchButton)) {
                return false;
            }
            SearchButton searchButton = (SearchButton) other;
            return Intrinsics.m123810e(this.__typename, searchButton.__typename) && Intrinsics.m123810e(this.uiPrimaryButton, searchButton.uiPrimaryButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uiPrimaryButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "SearchButton(__typename=" + this.__typename + ", uiPrimaryButton=" + this.uiPrimaryButton + ")";
        }
    }

    public HelpArticleSearchBarContent(@NotNull SearchBar searchBar, @NotNull SearchButton searchButton, @NotNull EnumC46784am searchType, String str) {
        Intrinsics.checkNotNullParameter(searchBar, "searchBar");
        Intrinsics.checkNotNullParameter(searchButton, "searchButton");
        Intrinsics.checkNotNullParameter(searchType, "searchType");
        this.searchBar = searchBar;
        this.searchButton = searchButton;
        this.searchType = searchType;
        this.waitMessage = str;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final SearchBar getSearchBar() {
        return this.searchBar;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final SearchButton getSearchButton() {
        return this.searchButton;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final EnumC46784am getSearchType() {
        return this.searchType;
    }

    /* renamed from: d, reason: from getter */
    public final String getWaitMessage() {
        return this.waitMessage;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HelpArticleSearchBarContent)) {
            return false;
        }
        HelpArticleSearchBarContent helpArticleSearchBarContent = (HelpArticleSearchBarContent) other;
        return Intrinsics.m123810e(this.searchBar, helpArticleSearchBarContent.searchBar) && Intrinsics.m123810e(this.searchButton, helpArticleSearchBarContent.searchButton) && this.searchType == helpArticleSearchBarContent.searchType && Intrinsics.m123810e(this.waitMessage, helpArticleSearchBarContent.waitMessage);
    }

    public int hashCode() {
        int iHashCode = ((((this.searchBar.hashCode() * 31) + this.searchButton.hashCode()) * 31) + this.searchType.hashCode()) * 31;
        String str = this.waitMessage;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "HelpArticleSearchBarContent(searchBar=" + this.searchBar + ", searchButton=" + this.searchButton + ", searchType=" + this.searchType + ", waitMessage=" + this.waitMessage + ")";
    }
}
