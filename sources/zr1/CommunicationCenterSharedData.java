package zr1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import cs1.EnumC20611u;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: CommunicationCenterSharedData.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lzr1/e;", "", "", "initialPos", "Lcs1/u;", "swipeToTab", "<init>", "(ILcs1/u;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ILcs1/u;)Lzr1/e;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "b", "Lcs1/u;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lcs1/u;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zr1.e, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class CommunicationCenterSharedData {

    /* renamed from: c */
    public static final int f366162c = 0;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int initialPos;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final EnumC20611u swipeToTab;

    /* JADX WARN: Multi-variable type inference failed */
    public CommunicationCenterSharedData() {
        this(0, null, 3, 0 == true ? 1 : 0);
    }

    @NotNull
    /* renamed from: a */
    public final CommunicationCenterSharedData m278251a(int initialPos, EnumC20611u swipeToTab) {
        return new CommunicationCenterSharedData(initialPos, swipeToTab);
    }

    /* renamed from: b, reason: from getter */
    public final int getInitialPos() {
        return this.initialPos;
    }

    /* renamed from: c, reason: from getter */
    public final EnumC20611u getSwipeToTab() {
        return this.swipeToTab;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CommunicationCenterSharedData)) {
            return false;
        }
        CommunicationCenterSharedData communicationCenterSharedData = (CommunicationCenterSharedData) other;
        return this.initialPos == communicationCenterSharedData.initialPos && this.swipeToTab == communicationCenterSharedData.swipeToTab;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.initialPos) * 31;
        EnumC20611u enumC20611u = this.swipeToTab;
        return iHashCode + (enumC20611u == null ? 0 : enumC20611u.hashCode());
    }

    @NotNull
    public String toString() {
        return "CommunicationCenterSharedData(initialPos=" + this.initialPos + ", swipeToTab=" + this.swipeToTab + ")";
    }

    public CommunicationCenterSharedData(int i14, EnumC20611u enumC20611u) {
        this.initialPos = i14;
        this.swipeToTab = enumC20611u;
    }

    public /* synthetic */ CommunicationCenterSharedData(int i14, EnumC20611u enumC20611u, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? 0 : i14, (i15 & 2) != 0 ? null : enumC20611u);
    }
}
