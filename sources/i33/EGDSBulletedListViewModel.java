package i33;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSBulletedListViewModel.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Li33/c;", "", "", "listItemContent", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: i33.c, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class EGDSBulletedListViewModel {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Object> listItemContent;

    public EGDSBulletedListViewModel(@NotNull List<Object> listItemContent) {
        Intrinsics.checkNotNullParameter(listItemContent, "listItemContent");
        this.listItemContent = listItemContent;
    }

    @NotNull
    /* renamed from: a */
    public final List<Object> m99701a() {
        return this.listItemContent;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof EGDSBulletedListViewModel) && Intrinsics.m123810e(this.listItemContent, ((EGDSBulletedListViewModel) other).listItemContent);
    }

    public int hashCode() {
        return this.listItemContent.hashCode();
    }

    @NotNull
    public String toString() {
        return "EGDSBulletedListViewModel(listItemContent=" + this.listItemContent + ")";
    }
}
