package com.expedia.dealdiscovery.util;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ma.AbstractC46506w0;
import md0.SelectedValueInput;
import md0.ShoppingSearchCriteriaInput;
import md0.TravelerDetailsInput;
import md0.fp3;
import org.jetbrains.annotations.NotNull;
import yw1.DealDiscoveryResultInput;

/* compiled from: DealSearchParams.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\u001c\b\u0002\u0010\f\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u000b\u0018\u00010\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\t¢\u0006\u0004\b\u0018\u0010\u0013J\u001d\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0005¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0005¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\"J\u0010\u0010$\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b$\u0010 J\u0016\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0003¢\u0006\u0004\b%\u0010\u0011J\u0010\u0010&\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b&\u0010\u0013J$\u0010'\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u000b\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b'\u0010\u0011Jf\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\u001c\b\u0002\u0010\f\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u000b\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b*\u0010\"J\u0010\u0010+\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b+\u0010 J\u001a\u0010.\u001a\u00020\t2\b\u0010-\u001a\u0004\u0018\u00010,HÖ\u0003¢\u0006\u0004\b.\u0010/R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00100\u001a\u0004\b1\u0010\"R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u00100\u001a\u0004\b2\u0010\"R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u00103\u001a\u0004\b4\u0010 R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00078\u0006¢\u0006\f\n\u0004\b\b\u00105\u001a\u0004\b6\u0010\u0011R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u00107\u001a\u0004\b8\u0010\u0013R+\u0010\f\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u000b\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\f\u00105\u001a\u0004\b9\u0010\u0011¨\u0006:"}, m122960d2 = {"Lcom/expedia/dealdiscovery/util/DealDestinationParams;", "Landroid/os/Parcelable;", "", "originId", "destinationId", "", "numAdults", "", "children", "", "infantSeatingInLap", "Lkotlin/Pair;", "queryParams", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/util/List;ZLjava/util/List;)V", "Lmd0/dp3;", "getTravelers", "()Ljava/util/List;", "hasValidDestination", "()Z", "hasValidOrigin", "Lyw1/d;", "convertToQueryParams", "()Lyw1/d;", "areRequiredParamsFilled", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;ILjava/util/List;ZLjava/util/List;)Lcom/expedia/dealdiscovery/util/DealDestinationParams;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getOriginId", "getDestinationId", "I", "getNumAdults", "Ljava/util/List;", "getChildren", "Z", "getInfantSeatingInLap", "getQueryParams", "deal-discovery_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final /* data */ class DealDestinationParams implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<DealDestinationParams> CREATOR = new Creator();

    @NotNull
    private final List<Integer> children;

    @NotNull
    private final String destinationId;
    private final boolean infantSeatingInLap;
    private final int numAdults;

    @NotNull
    private final String originId;
    private final List<Pair<String, String>> queryParams;

    /* compiled from: DealSearchParams.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Creator implements Parcelable.Creator<DealDestinationParams> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DealDestinationParams createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            int i14 = parcel.readInt();
            int i15 = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(i15);
            for (int i16 = 0; i16 != i15; i16++) {
                arrayList2.add(Integer.valueOf(parcel.readInt()));
            }
            boolean z14 = parcel.readInt() != 0;
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i17 = parcel.readInt();
                arrayList = new ArrayList(i17);
                for (int i18 = 0; i18 != i17; i18++) {
                    arrayList.add(parcel.readSerializable());
                }
            }
            return new DealDestinationParams(string, string2, i14, arrayList2, z14, arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DealDestinationParams[] newArray(int i14) {
            return new DealDestinationParams[i14];
        }
    }

    public DealDestinationParams(@NotNull String originId, @NotNull String destinationId, int i14, @NotNull List<Integer> children, boolean z14, List<Pair<String, String>> list) {
        Intrinsics.checkNotNullParameter(originId, "originId");
        Intrinsics.checkNotNullParameter(destinationId, "destinationId");
        Intrinsics.checkNotNullParameter(children, "children");
        this.originId = originId;
        this.destinationId = destinationId;
        this.numAdults = i14;
        this.children = children;
        this.infantSeatingInLap = z14;
        this.queryParams = list;
    }

    public static /* synthetic */ DealDestinationParams copy$default(DealDestinationParams dealDestinationParams, String str, String str2, int i14, List list, boolean z14, List list2, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            str = dealDestinationParams.originId;
        }
        if ((i15 & 2) != 0) {
            str2 = dealDestinationParams.destinationId;
        }
        if ((i15 & 4) != 0) {
            i14 = dealDestinationParams.numAdults;
        }
        if ((i15 & 8) != 0) {
            list = dealDestinationParams.children;
        }
        if ((i15 & 16) != 0) {
            z14 = dealDestinationParams.infantSeatingInLap;
        }
        if ((i15 & 32) != 0) {
            list2 = dealDestinationParams.queryParams;
        }
        boolean z15 = z14;
        List list3 = list2;
        return dealDestinationParams.copy(str, str2, i14, list, z15, list3);
    }

    private final List<TravelerDetailsInput> getTravelers() {
        int i14 = this.numAdults;
        ArrayList arrayList = new ArrayList(i14);
        for (int i15 = 0; i15 < i14; i15++) {
            arrayList.add(new TravelerDetailsInput(null, fp3.f191230g, 1, null));
        }
        List<Integer> list = this.children;
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            arrayList2.add(new TravelerDetailsInput(AbstractC46506w0.INSTANCE.m146518b(Integer.valueOf(iIntValue)), (iIntValue >= 2 || !this.infantSeatingInLap) ? iIntValue < 2 ? fp3.f191233j : fp3.f191231h : fp3.f191232i));
        }
        return CollectionsKt.m123319V0(arrayList, arrayList2);
    }

    private final boolean hasValidDestination() {
        return this.destinationId.length() > 0;
    }

    private final boolean hasValidOrigin() {
        return this.originId.length() > 0;
    }

    public final boolean areRequiredParamsFilled() {
        return hasValidDestination() && hasValidOrigin();
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getOriginId() {
        return this.originId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getDestinationId() {
        return this.destinationId;
    }

    /* renamed from: component3, reason: from getter */
    public final int getNumAdults() {
        return this.numAdults;
    }

    @NotNull
    public final List<Integer> component4() {
        return this.children;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getInfantSeatingInLap() {
        return this.infantSeatingInLap;
    }

    public final List<Pair<String, String>> component6() {
        return this.queryParams;
    }

    @NotNull
    public final DealDiscoveryResultInput convertToQueryParams() {
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0.Present presentM146518b = companion.m146518b(this.originId);
        AbstractC46506w0.Present presentM146518b2 = companion.m146518b(this.destinationId);
        List<TravelerDetailsInput> travelers = getTravelers();
        List<Pair<String, String>> list = this.queryParams;
        ArrayList arrayList = null;
        if (list != null) {
            ArrayList<Pair> arrayList2 = new ArrayList();
            for (Object obj : list) {
                if (!StringsKt.m130301U((CharSequence) ((Pair) obj).m122971f(), ",", false, 2, null)) {
                    arrayList2.add(obj);
                }
            }
            arrayList = new ArrayList(C41064g.m123540y(arrayList2, 10));
            for (Pair pair : arrayList2) {
                arrayList.add(new SelectedValueInput((String) pair.m122970e(), (String) pair.m122971f()));
            }
        }
        return new DealDiscoveryResultInput(presentM146518b, presentM146518b2, travelers, companion.m146519c(new ShoppingSearchCriteriaInput(null, null, null, null, companion.m146519c(arrayList), 15, null)));
    }

    @NotNull
    public final DealDestinationParams copy(@NotNull String originId, @NotNull String destinationId, int numAdults, @NotNull List<Integer> children, boolean infantSeatingInLap, List<Pair<String, String>> queryParams) {
        Intrinsics.checkNotNullParameter(originId, "originId");
        Intrinsics.checkNotNullParameter(destinationId, "destinationId");
        Intrinsics.checkNotNullParameter(children, "children");
        return new DealDestinationParams(originId, destinationId, numAdults, children, infantSeatingInLap, queryParams);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DealDestinationParams)) {
            return false;
        }
        DealDestinationParams dealDestinationParams = (DealDestinationParams) other;
        return Intrinsics.m123810e(this.originId, dealDestinationParams.originId) && Intrinsics.m123810e(this.destinationId, dealDestinationParams.destinationId) && this.numAdults == dealDestinationParams.numAdults && Intrinsics.m123810e(this.children, dealDestinationParams.children) && this.infantSeatingInLap == dealDestinationParams.infantSeatingInLap && Intrinsics.m123810e(this.queryParams, dealDestinationParams.queryParams);
    }

    @NotNull
    public final List<Integer> getChildren() {
        return this.children;
    }

    @NotNull
    public final String getDestinationId() {
        return this.destinationId;
    }

    public final boolean getInfantSeatingInLap() {
        return this.infantSeatingInLap;
    }

    public final int getNumAdults() {
        return this.numAdults;
    }

    @NotNull
    public final String getOriginId() {
        return this.originId;
    }

    public final List<Pair<String, String>> getQueryParams() {
        return this.queryParams;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.originId.hashCode() * 31) + this.destinationId.hashCode()) * 31) + Integer.hashCode(this.numAdults)) * 31) + this.children.hashCode()) * 31) + Boolean.hashCode(this.infantSeatingInLap)) * 31;
        List<Pair<String, String>> list = this.queryParams;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    @NotNull
    public String toString() {
        return "DealDestinationParams(originId=" + this.originId + ", destinationId=" + this.destinationId + ", numAdults=" + this.numAdults + ", children=" + this.children + ", infantSeatingInLap=" + this.infantSeatingInLap + ", queryParams=" + this.queryParams + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.originId);
        dest.writeString(this.destinationId);
        dest.writeInt(this.numAdults);
        List<Integer> list = this.children;
        dest.writeInt(list.size());
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            dest.writeInt(it.next().intValue());
        }
        dest.writeInt(this.infantSeatingInLap ? 1 : 0);
        List<Pair<String, String>> list2 = this.queryParams;
        if (list2 == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list2.size());
        Iterator<Pair<String, String>> it4 = list2.iterator();
        while (it4.hasNext()) {
            dest.writeSerializable(it4.next());
        }
    }

    public /* synthetic */ DealDestinationParams(String str, String str2, int i14, List list, boolean z14, List list2, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i15 & 4) != 0 ? 1 : i14, (i15 & 8) != 0 ? C41063f.m123527n() : list, (i15 & 16) != 0 ? false : z14, (i15 & 32) != 0 ? null : list2);
    }
}
