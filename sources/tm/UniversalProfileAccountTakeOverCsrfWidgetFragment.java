package tm;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: UniversalProfileAccountTakeOverCsrfWidgetFragment.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0015\u0010\b¨\u0006\u0016"}, m122960d2 = {"Ltm/m0;", "Lma/m0;", "", "content", "__typename", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "b", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tm.m0, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class UniversalProfileAccountTakeOverCsrfWidgetFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String content;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    public UniversalProfileAccountTakeOverCsrfWidgetFragment(@NotNull String content, @NotNull String __typename) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.content = content;
        this.__typename = __typename;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getContent() {
        return this.content;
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
        if (!(other instanceof UniversalProfileAccountTakeOverCsrfWidgetFragment)) {
            return false;
        }
        UniversalProfileAccountTakeOverCsrfWidgetFragment universalProfileAccountTakeOverCsrfWidgetFragment = (UniversalProfileAccountTakeOverCsrfWidgetFragment) other;
        return Intrinsics.m123810e(this.content, universalProfileAccountTakeOverCsrfWidgetFragment.content) && Intrinsics.m123810e(this.__typename, universalProfileAccountTakeOverCsrfWidgetFragment.__typename);
    }

    public int hashCode() {
        return (this.content.hashCode() * 31) + this.__typename.hashCode();
    }

    @NotNull
    public String toString() {
        return "UniversalProfileAccountTakeOverCsrfWidgetFragment(content=" + this.content + ", __typename=" + this.__typename + ")";
    }
}
