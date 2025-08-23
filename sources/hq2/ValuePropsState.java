package hq2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import cp2.LegalTextState;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import z10.SearchFormMessagingFragment;

/* compiled from: ValuePropsState.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J(\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lhq2/w;", "", "Lz10/l0;", "valuePropsMessage", "Lcp2/h;", "valuePropsLegalTextState", "<init>", "(Lz10/l0;Lcp2/h;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lz10/l0;Lcp2/h;)Lhq2/w;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lz10/l0;", "d", "()Lz10/l0;", "b", "Lcp2/h;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lcp2/h;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hq2.w, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class ValuePropsState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final SearchFormMessagingFragment valuePropsMessage;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final LegalTextState valuePropsLegalTextState;

    /* JADX WARN: Multi-variable type inference failed */
    public ValuePropsState() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* renamed from: b */
    public static /* synthetic */ ValuePropsState m97130b(ValuePropsState valuePropsState, SearchFormMessagingFragment searchFormMessagingFragment, LegalTextState legalTextState, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            searchFormMessagingFragment = valuePropsState.valuePropsMessage;
        }
        if ((i14 & 2) != 0) {
            legalTextState = valuePropsState.valuePropsLegalTextState;
        }
        return valuePropsState.m97131a(searchFormMessagingFragment, legalTextState);
    }

    @NotNull
    /* renamed from: a */
    public final ValuePropsState m97131a(SearchFormMessagingFragment valuePropsMessage, LegalTextState valuePropsLegalTextState) {
        return new ValuePropsState(valuePropsMessage, valuePropsLegalTextState);
    }

    /* renamed from: c, reason: from getter */
    public final LegalTextState getValuePropsLegalTextState() {
        return this.valuePropsLegalTextState;
    }

    /* renamed from: d, reason: from getter */
    public final SearchFormMessagingFragment getValuePropsMessage() {
        return this.valuePropsMessage;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ValuePropsState)) {
            return false;
        }
        ValuePropsState valuePropsState = (ValuePropsState) other;
        return Intrinsics.m123810e(this.valuePropsMessage, valuePropsState.valuePropsMessage) && Intrinsics.m123810e(this.valuePropsLegalTextState, valuePropsState.valuePropsLegalTextState);
    }

    public int hashCode() {
        SearchFormMessagingFragment searchFormMessagingFragment = this.valuePropsMessage;
        int iHashCode = (searchFormMessagingFragment == null ? 0 : searchFormMessagingFragment.hashCode()) * 31;
        LegalTextState legalTextState = this.valuePropsLegalTextState;
        return iHashCode + (legalTextState != null ? legalTextState.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ValuePropsState(valuePropsMessage=" + this.valuePropsMessage + ", valuePropsLegalTextState=" + this.valuePropsLegalTextState + ")";
    }

    public ValuePropsState(SearchFormMessagingFragment searchFormMessagingFragment, LegalTextState legalTextState) {
        this.valuePropsMessage = searchFormMessagingFragment;
        this.valuePropsLegalTextState = legalTextState;
    }

    public /* synthetic */ ValuePropsState(SearchFormMessagingFragment searchFormMessagingFragment, LegalTextState legalTextState, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : searchFormMessagingFragment, (i14 & 2) != 0 ? null : legalTextState);
    }
}
