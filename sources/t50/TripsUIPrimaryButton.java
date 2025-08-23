package t50;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsUIPrimaryButton.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lt50/c4;", "Lma/m0;", "", "__typename", "Lt50/c1;", "tripsUIButton", "<init>", "(Ljava/lang/String;Lt50/c1;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lt50/c1;)Lt50/c4;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Lt50/c1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lt50/c1;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: t50.c4, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsUIPrimaryButton implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final TripsUIButton tripsUIButton;

    public TripsUIPrimaryButton(@NotNull String __typename, @NotNull TripsUIButton tripsUIButton) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(tripsUIButton, "tripsUIButton");
        this.__typename = __typename;
        this.tripsUIButton = tripsUIButton;
    }

    /* renamed from: b */
    public static /* synthetic */ TripsUIPrimaryButton m223694b(TripsUIPrimaryButton tripsUIPrimaryButton, String str, TripsUIButton tripsUIButton, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = tripsUIPrimaryButton.__typename;
        }
        if ((i14 & 2) != 0) {
            tripsUIButton = tripsUIPrimaryButton.tripsUIButton;
        }
        return tripsUIPrimaryButton.m223695a(str, tripsUIButton);
    }

    @NotNull
    /* renamed from: a */
    public final TripsUIPrimaryButton m223695a(@NotNull String __typename, @NotNull TripsUIButton tripsUIButton) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(tripsUIButton, "tripsUIButton");
        return new TripsUIPrimaryButton(__typename, tripsUIButton);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final TripsUIButton getTripsUIButton() {
        return this.tripsUIButton;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsUIPrimaryButton)) {
            return false;
        }
        TripsUIPrimaryButton tripsUIPrimaryButton = (TripsUIPrimaryButton) other;
        return Intrinsics.m123810e(this.__typename, tripsUIPrimaryButton.__typename) && Intrinsics.m123810e(this.tripsUIButton, tripsUIPrimaryButton.tripsUIButton);
    }

    public int hashCode() {
        return (this.__typename.hashCode() * 31) + this.tripsUIButton.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsUIPrimaryButton(__typename=" + this.__typename + ", tripsUIButton=" + this.tripsUIButton + ")";
    }
}
