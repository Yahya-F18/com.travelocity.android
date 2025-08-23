package bh3;

import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import yg3.InterfaceC85419a;

/* compiled from: MerchandisingScreenState.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004¢\u0006\u0004\b\b\u0010\tJ0\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R#\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lbh3/a;", "", "", "isOnline", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "", "Lyg3/a;", "componentsResult", "<init>", "(ZLcom/expedia/bookings/platformfeatures/result/EGResult;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZLcom/expedia/bookings/platformfeatures/result/EGResult;)Lbh3/a;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "d", "()Z", "b", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lcom/expedia/bookings/platformfeatures/result/EGResult;", "merchandising_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bh3.a, reason: from toString */
/* loaded from: classes6.dex */
public final /* data */ class MerchandisingScreenState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean isOnline;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final EGResult<List<InterfaceC85419a>> componentsResult;

    /* JADX WARN: Multi-variable type inference failed */
    public MerchandisingScreenState() {
        this(false, null, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static /* synthetic */ MerchandisingScreenState m28563b(MerchandisingScreenState merchandisingScreenState, boolean z14, EGResult eGResult, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = merchandisingScreenState.isOnline;
        }
        if ((i14 & 2) != 0) {
            eGResult = merchandisingScreenState.componentsResult;
        }
        return merchandisingScreenState.m28564a(z14, eGResult);
    }

    @NotNull
    /* renamed from: a */
    public final MerchandisingScreenState m28564a(boolean isOnline, @NotNull EGResult<? extends List<? extends InterfaceC85419a>> componentsResult) {
        Intrinsics.checkNotNullParameter(componentsResult, "componentsResult");
        return new MerchandisingScreenState(isOnline, componentsResult);
    }

    @NotNull
    /* renamed from: c */
    public final EGResult<List<InterfaceC85419a>> m28565c() {
        return this.componentsResult;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getIsOnline() {
        return this.isOnline;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MerchandisingScreenState)) {
            return false;
        }
        MerchandisingScreenState merchandisingScreenState = (MerchandisingScreenState) other;
        return this.isOnline == merchandisingScreenState.isOnline && Intrinsics.m123810e(this.componentsResult, merchandisingScreenState.componentsResult);
    }

    public int hashCode() {
        return (Boolean.hashCode(this.isOnline) * 31) + this.componentsResult.hashCode();
    }

    @NotNull
    public String toString() {
        return "MerchandisingScreenState(isOnline=" + this.isOnline + ", componentsResult=" + this.componentsResult + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MerchandisingScreenState(boolean z14, @NotNull EGResult<? extends List<? extends InterfaceC85419a>> componentsResult) {
        Intrinsics.checkNotNullParameter(componentsResult, "componentsResult");
        this.isOnline = z14;
        this.componentsResult = componentsResult;
    }

    public /* synthetic */ MerchandisingScreenState(boolean z14, EGResult eGResult, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? true : z14, (i14 & 2) != 0 ? new EGResult.Loading(null) : eGResult);
    }
}
