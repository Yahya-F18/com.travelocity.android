package bq2;

import androidx.compose.foundation.layout.InterfaceC2006f1;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import qc3.AbstractC62205g;

/* compiled from: TabAttributes.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0013\u0010\u0016R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lbq2/n;", "", "Landroidx/compose/foundation/layout/f1;", "textPadding", "imagePadding", "Lqc3/g;", "imageSize", "<init>", "(Landroidx/compose/foundation/layout/f1;Landroidx/compose/foundation/layout/f1;Lqc3/g;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/foundation/layout/f1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Landroidx/compose/foundation/layout/f1;", "b", "Lqc3/g;", "()Lqc3/g;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bq2.n, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class TabAttributes {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final InterfaceC2006f1 textPadding;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final InterfaceC2006f1 imagePadding;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final AbstractC62205g imageSize;

    public TabAttributes() {
        this(null, null, null, 7, null);
    }

    /* renamed from: a, reason: from getter */
    public final InterfaceC2006f1 getImagePadding() {
        return this.imagePadding;
    }

    /* renamed from: b, reason: from getter */
    public final AbstractC62205g getImageSize() {
        return this.imageSize;
    }

    /* renamed from: c, reason: from getter */
    public final InterfaceC2006f1 getTextPadding() {
        return this.textPadding;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TabAttributes)) {
            return false;
        }
        TabAttributes tabAttributes = (TabAttributes) other;
        return Intrinsics.m123810e(this.textPadding, tabAttributes.textPadding) && Intrinsics.m123810e(this.imagePadding, tabAttributes.imagePadding) && Intrinsics.m123810e(this.imageSize, tabAttributes.imageSize);
    }

    public int hashCode() {
        InterfaceC2006f1 interfaceC2006f1 = this.textPadding;
        int iHashCode = (interfaceC2006f1 == null ? 0 : interfaceC2006f1.hashCode()) * 31;
        InterfaceC2006f1 interfaceC2006f12 = this.imagePadding;
        int iHashCode2 = (iHashCode + (interfaceC2006f12 == null ? 0 : interfaceC2006f12.hashCode())) * 31;
        AbstractC62205g abstractC62205g = this.imageSize;
        return iHashCode2 + (abstractC62205g != null ? abstractC62205g.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TabAttributes(textPadding=" + this.textPadding + ", imagePadding=" + this.imagePadding + ", imageSize=" + this.imageSize + ")";
    }

    public TabAttributes(InterfaceC2006f1 interfaceC2006f1, InterfaceC2006f1 interfaceC2006f12, AbstractC62205g abstractC62205g) {
        this.textPadding = interfaceC2006f1;
        this.imagePadding = interfaceC2006f12;
        this.imageSize = abstractC62205g;
    }

    public /* synthetic */ TabAttributes(InterfaceC2006f1 interfaceC2006f1, InterfaceC2006f1 interfaceC2006f12, AbstractC62205g abstractC62205g, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : interfaceC2006f1, (i14 & 2) != 0 ? null : interfaceC2006f12, (i14 & 4) != 0 ? null : abstractC62205g);
    }
}
