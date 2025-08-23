package cw1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.m30;
import md0.wt4;
import org.jetbrains.annotations.NotNull;

/* compiled from: ChannelData.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lcw1/a;", "", "Lmd0/wt4;", "category", "", "Lmd0/m30;", "selectedChannels", "<init>", "(Lmd0/wt4;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/wt4;", "()Lmd0/wt4;", "b", "Ljava/util/List;", "()Ljava/util/List;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cw1.a, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class ChannelData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final wt4 category;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<m30> selectedChannels;

    /* JADX WARN: Multi-variable type inference failed */
    public ChannelData() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* renamed from: a, reason: from getter */
    public final wt4 getCategory() {
        return this.category;
    }

    @NotNull
    /* renamed from: b */
    public final List<m30> m60814b() {
        return this.selectedChannels;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChannelData)) {
            return false;
        }
        ChannelData channelData = (ChannelData) other;
        return this.category == channelData.category && Intrinsics.m123810e(this.selectedChannels, channelData.selectedChannels);
    }

    public int hashCode() {
        wt4 wt4Var = this.category;
        return ((wt4Var == null ? 0 : wt4Var.hashCode()) * 31) + this.selectedChannels.hashCode();
    }

    @NotNull
    public String toString() {
        return "ChannelData(category=" + this.category + ", selectedChannels=" + this.selectedChannels + ")";
    }

    public ChannelData(wt4 wt4Var, @NotNull List<m30> selectedChannels) {
        Intrinsics.checkNotNullParameter(selectedChannels, "selectedChannels");
        this.category = wt4Var;
        this.selectedChannels = selectedChannels;
    }

    public /* synthetic */ ChannelData(wt4 wt4Var, List list, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : wt4Var, (i14 & 2) != 0 ? new ArrayList() : list);
    }
}
