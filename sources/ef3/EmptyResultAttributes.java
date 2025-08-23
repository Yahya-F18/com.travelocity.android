package ef3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSTeamTypeaheadCustomDefaultAttributes.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0017\u0010\u000b¨\u0006\u0018"}, m122960d2 = {"Lef3/i;", "", "", "emptyResultsIcon", "", "emptyResultsPlaceholder", "emptyResultsMessage1", "emptyResultsMessage2", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", "Ljava/lang/String;", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "search-experience_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: ef3.i, reason: from toString */
/* loaded from: classes9.dex */
public final /* data */ class EmptyResultAttributes {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int emptyResultsIcon;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String emptyResultsPlaceholder;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String emptyResultsMessage1;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String emptyResultsMessage2;

    public EmptyResultAttributes(int i14, @NotNull String emptyResultsPlaceholder, @NotNull String emptyResultsMessage1, @NotNull String emptyResultsMessage2) {
        Intrinsics.checkNotNullParameter(emptyResultsPlaceholder, "emptyResultsPlaceholder");
        Intrinsics.checkNotNullParameter(emptyResultsMessage1, "emptyResultsMessage1");
        Intrinsics.checkNotNullParameter(emptyResultsMessage2, "emptyResultsMessage2");
        this.emptyResultsIcon = i14;
        this.emptyResultsPlaceholder = emptyResultsPlaceholder;
        this.emptyResultsMessage1 = emptyResultsMessage1;
        this.emptyResultsMessage2 = emptyResultsMessage2;
    }

    /* renamed from: a, reason: from getter */
    public final int getEmptyResultsIcon() {
        return this.emptyResultsIcon;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getEmptyResultsMessage1() {
        return this.emptyResultsMessage1;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getEmptyResultsMessage2() {
        return this.emptyResultsMessage2;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getEmptyResultsPlaceholder() {
        return this.emptyResultsPlaceholder;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EmptyResultAttributes)) {
            return false;
        }
        EmptyResultAttributes emptyResultAttributes = (EmptyResultAttributes) other;
        return this.emptyResultsIcon == emptyResultAttributes.emptyResultsIcon && Intrinsics.m123810e(this.emptyResultsPlaceholder, emptyResultAttributes.emptyResultsPlaceholder) && Intrinsics.m123810e(this.emptyResultsMessage1, emptyResultAttributes.emptyResultsMessage1) && Intrinsics.m123810e(this.emptyResultsMessage2, emptyResultAttributes.emptyResultsMessage2);
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.emptyResultsIcon) * 31) + this.emptyResultsPlaceholder.hashCode()) * 31) + this.emptyResultsMessage1.hashCode()) * 31) + this.emptyResultsMessage2.hashCode();
    }

    @NotNull
    public String toString() {
        return "EmptyResultAttributes(emptyResultsIcon=" + this.emptyResultsIcon + ", emptyResultsPlaceholder=" + this.emptyResultsPlaceholder + ", emptyResultsMessage1=" + this.emptyResultsMessage1 + ", emptyResultsMessage2=" + this.emptyResultsMessage2 + ")";
    }
}
