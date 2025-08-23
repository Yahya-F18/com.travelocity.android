package ga2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p283h9.EnumC31553d;
import p653uu.PostPurchaseInsurtechShoppingQuery;
import uz2.AbstractC76863d;

/* compiled from: PostPurchaseUI.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lga2/c;", "", "Luz2/d;", "Luu/b$d;", "result", "Lh9/d;", "dataSource", "<init>", "(Luz2/d;Lh9/d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Luz2/d;", "()Luz2/d;", "b", "Lh9/d;", "getDataSource", "()Lh9/d;", "insurtech_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ga2.c, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class PostPurchaseUI {

    /* renamed from: c */
    public static final int f108394c = AbstractC76863d.f311893d;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC76863d<PostPurchaseInsurtechShoppingQuery.Data> result;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC31553d dataSource;

    public PostPurchaseUI(@NotNull AbstractC76863d<PostPurchaseInsurtechShoppingQuery.Data> result, @NotNull EnumC31553d dataSource) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        this.result = result;
        this.dataSource = dataSource;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC76863d<PostPurchaseInsurtechShoppingQuery.Data> m86909a() {
        return this.result;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PostPurchaseUI)) {
            return false;
        }
        PostPurchaseUI postPurchaseUI = (PostPurchaseUI) other;
        return Intrinsics.m123810e(this.result, postPurchaseUI.result) && this.dataSource == postPurchaseUI.dataSource;
    }

    public int hashCode() {
        return (this.result.hashCode() * 31) + this.dataSource.hashCode();
    }

    @NotNull
    public String toString() {
        return "PostPurchaseUI(result=" + this.result + ", dataSource=" + this.dataSource + ")";
    }

    public /* synthetic */ PostPurchaseUI(AbstractC76863d abstractC76863d, EnumC31553d enumC31553d, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC76863d, (i14 & 2) != 0 ? EnumC31553d.NETWORK : enumC31553d);
    }
}
