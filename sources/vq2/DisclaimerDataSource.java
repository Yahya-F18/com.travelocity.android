package vq2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p497oy.ShoppingProductCardSheet;
import p699wb.ShoppingCompareTableQuery;

/* compiled from: DisclaimerDataSource.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0014\u0010\u0019R\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001a\u001a\u0004\b\u0017\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lvq2/h;", "", "", "title", "Loy/me$a;", "analytics", "", "Lwb/g1$c;", "body", "<init>", "(Ljava/lang/String;Loy/me$a;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Loy/me$a;", "()Loy/me$a;", "Ljava/util/List;", "()Ljava/util/List;", "shopping-compare_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vq2.h, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class DisclaimerDataSource {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String title;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final ShoppingProductCardSheet.CloseAnalytics analytics;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final List<ShoppingCompareTableQuery.Body> body;

    public DisclaimerDataSource(String str, ShoppingProductCardSheet.CloseAnalytics aVar, List<ShoppingCompareTableQuery.Body> list) {
        this.title = str;
        this.analytics = aVar;
        this.body = list;
    }

    /* renamed from: a, reason: from getter */
    public final ShoppingProductCardSheet.CloseAnalytics getAnalytics() {
        return this.analytics;
    }

    /* renamed from: b */
    public final List<ShoppingCompareTableQuery.Body> m245788b() {
        return this.body;
    }

    /* renamed from: c, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DisclaimerDataSource)) {
            return false;
        }
        DisclaimerDataSource disclaimerDataSource = (DisclaimerDataSource) other;
        return Intrinsics.m123810e(this.title, disclaimerDataSource.title) && Intrinsics.m123810e(this.analytics, disclaimerDataSource.analytics) && Intrinsics.m123810e(this.body, disclaimerDataSource.body);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ShoppingProductCardSheet.CloseAnalytics aVar = this.analytics;
        int iHashCode2 = (iHashCode + (aVar == null ? 0 : aVar.hashCode())) * 31;
        List<ShoppingCompareTableQuery.Body> list = this.body;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DisclaimerDataSource(title=" + this.title + ", analytics=" + this.analytics + ", body=" + this.body + ")";
    }
}
