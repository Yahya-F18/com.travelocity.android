package rr1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.vh1;
import org.jetbrains.annotations.NotNull;

/* compiled from: IconVO.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0010R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0016\u0010\u000eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001d\u0010\u001cR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001e\u0010\u001cR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!¨\u0006\""}, m122960d2 = {"Lrr1/c;", "Lrr1/b;", "", "id", "", "contentDescription", "background", "fillColor", "size", "Lmd0/vh1;", IconElement.JSON_PROPERTY_SPOTLIGHT, "<init>", "(ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lmd0/vh1;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "d", "e", PhoneLaunchActivity.TAG, "Lmd0/vh1;", "()Lmd0/vh1;", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rr1.c, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class IconVO extends AbstractC65899b {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int id;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String contentDescription;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final Integer background;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Integer fillColor;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Integer size;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final vh1 spotlight;

    public /* synthetic */ IconVO(int i14, String str, Integer num, Integer num2, Integer num3, vh1 vh1Var, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14, (i15 & 2) != 0 ? null : str, (i15 & 4) != 0 ? null : num, (i15 & 8) != 0 ? null : num2, (i15 & 16) != 0 ? null : num3, (i15 & 32) != 0 ? null : vh1Var);
    }

    @Override // rr1.AbstractC65899b
    /* renamed from: a, reason: from getter */
    public String getContentDescription() {
        return this.contentDescription;
    }

    @Override // rr1.AbstractC65899b
    /* renamed from: b, reason: from getter */
    public int getId() {
        return this.id;
    }

    /* renamed from: c, reason: from getter */
    public final Integer getBackground() {
        return this.background;
    }

    /* renamed from: d, reason: from getter */
    public final Integer getFillColor() {
        return this.fillColor;
    }

    /* renamed from: e, reason: from getter */
    public final Integer getSize() {
        return this.size;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IconVO)) {
            return false;
        }
        IconVO iconVO = (IconVO) other;
        return this.id == iconVO.id && Intrinsics.m123810e(this.contentDescription, iconVO.contentDescription) && Intrinsics.m123810e(this.background, iconVO.background) && Intrinsics.m123810e(this.fillColor, iconVO.fillColor) && Intrinsics.m123810e(this.size, iconVO.size) && this.spotlight == iconVO.spotlight;
    }

    /* renamed from: f, reason: from getter */
    public final vh1 getSpotlight() {
        return this.spotlight;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.id) * 31;
        String str = this.contentDescription;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.background;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.fillColor;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.size;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        vh1 vh1Var = this.spotlight;
        return iHashCode5 + (vh1Var != null ? vh1Var.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "IconVO(id=" + this.id + ", contentDescription=" + this.contentDescription + ", background=" + this.background + ", fillColor=" + this.fillColor + ", size=" + this.size + ", spotlight=" + this.spotlight + ")";
    }

    public IconVO(int i14, String str, Integer num, Integer num2, Integer num3, vh1 vh1Var) {
        super(null);
        this.id = i14;
        this.contentDescription = str;
        this.background = num;
        this.fillColor = num2;
        this.size = num3;
        this.spotlight = vh1Var;
    }
}
