package hp0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: Typeahead.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u0011B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\n\"\u0004\b\u0014\u0010\u0015R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0012\u001a\u0004\b\u001d\u0010\n\"\u0004\b\u001e\u0010\u0015¨\u0006 "}, m122960d2 = {"Lhp0/e;", "", "", "searchField", "", "selectionDepth", "suggestionType", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getSearchField", "setSearchField", "(Ljava/lang/String;)V", "b", "Ljava/lang/Integer;", "getSelectionDepth", "()Ljava/lang/Integer;", "setSelectionDepth", "(Ljava/lang/Integer;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getSuggestionType", "setSuggestionType", "d", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hp0.e, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class Typeahead {

    /* renamed from: e */
    public static final int f122931e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("search_field")
    public String searchField;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("selection_depth")
    public Integer selectionDepth;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("suggestion_type")
    public String suggestionType;

    public Typeahead() {
        this(null, null, null, 7, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Typeahead)) {
            return false;
        }
        Typeahead typeahead = (Typeahead) other;
        return Intrinsics.m123810e(this.searchField, typeahead.searchField) && Intrinsics.m123810e(this.selectionDepth, typeahead.selectionDepth) && Intrinsics.m123810e(this.suggestionType, typeahead.suggestionType);
    }

    public int hashCode() {
        String str = this.searchField;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.selectionDepth;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.suggestionType;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Typeahead(searchField=" + this.searchField + ", selectionDepth=" + this.selectionDepth + ", suggestionType=" + this.suggestionType + ")";
    }

    public Typeahead(String str, Integer num, String str2) {
        this.searchField = str;
        this.selectionDepth = num;
        this.suggestionType = str2;
    }

    public /* synthetic */ Typeahead(String str, Integer num, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : num, (i14 & 4) != 0 ? null : str2);
    }
}
