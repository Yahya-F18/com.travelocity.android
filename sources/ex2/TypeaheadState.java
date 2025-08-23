package ex2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import od3.EGDSTypeaheadList;
import org.jetbrains.annotations.NotNull;

/* compiled from: TypeaheadState.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ4\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0015\u001a\u0004\b\u0016\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lex2/o;", "", "", "input", "", "isLoading", "", "Lod3/d;", "suggestions", "<init>", "(Ljava/lang/String;ZLjava/util/List;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;ZLjava/util/List;)Lex2/o;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Z", "e", "()Z", "Ljava/util/List;", "d", "()Ljava/util/List;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ex2.o, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class TypeaheadState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String input;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean isLoading;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<EGDSTypeaheadList> suggestions;

    public TypeaheadState() {
        this(null, false, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static /* synthetic */ TypeaheadState m76917b(TypeaheadState typeaheadState, String str, boolean z14, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = typeaheadState.input;
        }
        if ((i14 & 2) != 0) {
            z14 = typeaheadState.isLoading;
        }
        if ((i14 & 4) != 0) {
            list = typeaheadState.suggestions;
        }
        return typeaheadState.m76918a(str, z14, list);
    }

    @NotNull
    /* renamed from: a */
    public final TypeaheadState m76918a(@NotNull String input, boolean isLoading, @NotNull List<EGDSTypeaheadList> suggestions) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(suggestions, "suggestions");
        return new TypeaheadState(input, isLoading, suggestions);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getInput() {
        return this.input;
    }

    @NotNull
    /* renamed from: d */
    public final List<EGDSTypeaheadList> m76920d() {
        return this.suggestions;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TypeaheadState)) {
            return false;
        }
        TypeaheadState typeaheadState = (TypeaheadState) other;
        return Intrinsics.m123810e(this.input, typeaheadState.input) && this.isLoading == typeaheadState.isLoading && Intrinsics.m123810e(this.suggestions, typeaheadState.suggestions);
    }

    public int hashCode() {
        return (((this.input.hashCode() * 31) + Boolean.hashCode(this.isLoading)) * 31) + this.suggestions.hashCode();
    }

    @NotNull
    public String toString() {
        return "TypeaheadState(input=" + this.input + ", isLoading=" + this.isLoading + ", suggestions=" + this.suggestions + ")";
    }

    public TypeaheadState(@NotNull String input, boolean z14, @NotNull List<EGDSTypeaheadList> suggestions) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(suggestions, "suggestions");
        this.input = input;
        this.isLoading = z14;
        this.suggestions = suggestions;
    }

    public /* synthetic */ TypeaheadState(String str, boolean z14, List list, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? "" : str, (i14 & 2) != 0 ? false : z14, (i14 & 4) != 0 ? C41063f.m123527n() : list);
    }
}
