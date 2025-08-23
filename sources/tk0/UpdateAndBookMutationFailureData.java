package tk0;

import com.expedia.bookings.apollographql.Checkout.UpdateAndBookMutation;
import com.expedia.bookings.apollographql.Checkout.fragment.CheckoutUISignal;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CheckoutScreenAction.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001d\u001a\u0004\b\u0018\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Ltk0/j0;", "", "", "errorToken", "", "throwable", "", "Lcom/expedia/bookings/apollographql/Checkout/fragment/CheckoutUISignal;", "signalList", "Lcom/expedia/bookings/apollographql/Checkout/UpdateAndBookMutation$ServerSignal;", "serverSideSignals", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljava/lang/Throwable;", "d", "()Ljava/lang/Throwable;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "checkout_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tk0.j0, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class UpdateAndBookMutationFailureData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String errorToken;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final Throwable throwable;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final List<CheckoutUISignal> signalList;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final List<UpdateAndBookMutation.ServerSignal> serverSideSignals;

    public UpdateAndBookMutationFailureData(String str, @NotNull Throwable throwable, List<CheckoutUISignal> list, List<UpdateAndBookMutation.ServerSignal> list2) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        this.errorToken = str;
        this.throwable = throwable;
        this.signalList = list;
        this.serverSideSignals = list2;
    }

    /* renamed from: a, reason: from getter */
    public final String getErrorToken() {
        return this.errorToken;
    }

    /* renamed from: b */
    public final List<UpdateAndBookMutation.ServerSignal> m229367b() {
        return this.serverSideSignals;
    }

    /* renamed from: c */
    public final List<CheckoutUISignal> m229368c() {
        return this.signalList;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final Throwable getThrowable() {
        return this.throwable;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdateAndBookMutationFailureData)) {
            return false;
        }
        UpdateAndBookMutationFailureData updateAndBookMutationFailureData = (UpdateAndBookMutationFailureData) other;
        return Intrinsics.m123810e(this.errorToken, updateAndBookMutationFailureData.errorToken) && Intrinsics.m123810e(this.throwable, updateAndBookMutationFailureData.throwable) && Intrinsics.m123810e(this.signalList, updateAndBookMutationFailureData.signalList) && Intrinsics.m123810e(this.serverSideSignals, updateAndBookMutationFailureData.serverSideSignals);
    }

    public int hashCode() {
        String str = this.errorToken;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.throwable.hashCode()) * 31;
        List<CheckoutUISignal> list = this.signalList;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<UpdateAndBookMutation.ServerSignal> list2 = this.serverSideSignals;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "UpdateAndBookMutationFailureData(errorToken=" + this.errorToken + ", throwable=" + this.throwable + ", signalList=" + this.signalList + ", serverSideSignals=" + this.serverSideSignals + ")";
    }
}
