package eb2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import fb2.InterfaceC26722a;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import za2.ClientSideAnalytics;

/* compiled from: CreateTripFromItemAction.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u001c\u001a\u0004\b\u0017\u0010\u001d¨\u0006\""}, m122960d2 = {"Leb2/b;", "Leb2/p;", "Lza2/a;", "analytics", "", "", "inputs", "Leb2/l0;", "saveItemInput", "Lfb2/a;", "inputAnalytics", "<init>", "(Lza2/a;Ljava/util/List;Leb2/l0;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lza2/a;", "b", "()Lza2/a;", "d", "Ljava/util/List;", "()Ljava/util/List;", "e", "Leb2/l0;", "()Leb2/l0;", PhoneLaunchActivity.TAG, "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: eb2.b, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class CreateTripFromItemAction extends AbstractC24458p {

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final ClientSideAnalytics analytics;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> inputs;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final TripsPlan saveItemInput;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final List<InterfaceC26722a> inputAnalytics;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CreateTripFromItemAction(@NotNull ClientSideAnalytics analytics, @NotNull List<String> inputs, TripsPlan tripsPlan, List<? extends InterfaceC26722a> list) {
        super(analytics, null, 2, null);
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(inputs, "inputs");
        this.analytics = analytics;
        this.inputs = inputs;
        this.saveItemInput = tripsPlan;
        this.inputAnalytics = list;
    }

    @Override // eb2.AbstractC24458p
    @NotNull
    /* renamed from: b, reason: from getter */
    public ClientSideAnalytics getAnalytics() {
        return this.analytics;
    }

    /* renamed from: c */
    public final List<InterfaceC26722a> m72166c() {
        return this.inputAnalytics;
    }

    @NotNull
    /* renamed from: d */
    public final List<String> m72167d() {
        return this.inputs;
    }

    /* renamed from: e, reason: from getter */
    public final TripsPlan getSaveItemInput() {
        return this.saveItemInput;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreateTripFromItemAction)) {
            return false;
        }
        CreateTripFromItemAction createTripFromItemAction = (CreateTripFromItemAction) other;
        return Intrinsics.m123810e(this.analytics, createTripFromItemAction.analytics) && Intrinsics.m123810e(this.inputs, createTripFromItemAction.inputs) && Intrinsics.m123810e(this.saveItemInput, createTripFromItemAction.saveItemInput) && Intrinsics.m123810e(this.inputAnalytics, createTripFromItemAction.inputAnalytics);
    }

    public int hashCode() {
        int iHashCode = ((this.analytics.hashCode() * 31) + this.inputs.hashCode()) * 31;
        TripsPlan tripsPlan = this.saveItemInput;
        int iHashCode2 = (iHashCode + (tripsPlan == null ? 0 : tripsPlan.hashCode())) * 31;
        List<InterfaceC26722a> list = this.inputAnalytics;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CreateTripFromItemAction(analytics=" + this.analytics + ", inputs=" + this.inputs + ", saveItemInput=" + this.saveItemInput + ", inputAnalytics=" + this.inputAnalytics + ")";
    }
}
