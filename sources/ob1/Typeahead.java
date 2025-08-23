package ob1;

import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: Typeahead.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u0000 #2\u00020\u0001:\u0001\u0012B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u000b\"\u0004\b\u0015\u0010\u0016R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0013\u001a\u0004\b\u001e\u0010\u000b\"\u0004\b\u001f\u0010\u0016R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010\u0013\u001a\u0004\b!\u0010\u000b\"\u0004\b\"\u0010\u0016¨\u0006$"}, m122960d2 = {"Lob1/f;", "", "", "searchField", "", "selectionDepth", "suggestionType", CarConstants.KEY_LINE_OF_BUSINESS, "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getSearchField", "setSearchField", "(Ljava/lang/String;)V", "b", "Ljava/lang/Integer;", "getSelectionDepth", "()Ljava/lang/Integer;", "setSelectionDepth", "(Ljava/lang/Integer;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getSuggestionType", "setSuggestionType", "d", "getLineOfBusiness", "setLineOfBusiness", "e", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ob1.f, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class Typeahead {

    /* renamed from: f */
    public static final int f227236f = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("search_field")
    public String searchField;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("selection_depth")
    public Integer selectionDepth;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("suggestion_type")
    public String suggestionType;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("line_of_business")
    public String lineOfBusiness;

    public Typeahead() {
        this(null, null, null, null, 15, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Typeahead)) {
            return false;
        }
        Typeahead typeahead = (Typeahead) other;
        return Intrinsics.m123810e(this.searchField, typeahead.searchField) && Intrinsics.m123810e(this.selectionDepth, typeahead.selectionDepth) && Intrinsics.m123810e(this.suggestionType, typeahead.suggestionType) && Intrinsics.m123810e(this.lineOfBusiness, typeahead.lineOfBusiness);
    }

    public int hashCode() {
        String str = this.searchField;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.selectionDepth;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.suggestionType;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.lineOfBusiness;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Typeahead(searchField=" + this.searchField + ", selectionDepth=" + this.selectionDepth + ", suggestionType=" + this.suggestionType + ", lineOfBusiness=" + this.lineOfBusiness + ")";
    }

    public Typeahead(String str, Integer num, String str2, String str3) {
        this.searchField = str;
        this.selectionDepth = num;
        this.suggestionType = str2;
        this.lineOfBusiness = str3;
    }

    public /* synthetic */ Typeahead(String str, Integer num, String str2, String str3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : num, (i14 & 4) != 0 ? null : str2, (i14 & 8) != 0 ? null : str3);
    }
}
