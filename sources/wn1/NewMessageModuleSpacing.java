package wn1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: NewMessageModule.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lwn1/o;", "", "Ll2/h;", "bottomSpacing", "topSpacing", "<init>", "(FFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "F", "()F", "b", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wn1.o, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class NewMessageModuleSpacing {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final float bottomSpacing;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final float topSpacing;

    public /* synthetic */ NewMessageModuleSpacing(float f14, float f15, DefaultConstructorMarker defaultConstructorMarker) {
        this(f14, f15);
    }

    /* renamed from: a, reason: from getter */
    public final float getBottomSpacing() {
        return this.bottomSpacing;
    }

    /* renamed from: b, reason: from getter */
    public final float getTopSpacing() {
        return this.topSpacing;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NewMessageModuleSpacing)) {
            return false;
        }
        NewMessageModuleSpacing newMessageModuleSpacing = (NewMessageModuleSpacing) other;
        return C42759h.m134764r(this.bottomSpacing, newMessageModuleSpacing.bottomSpacing) && C42759h.m134764r(this.topSpacing, newMessageModuleSpacing.topSpacing);
    }

    public int hashCode() {
        return (C42759h.m134765t(this.bottomSpacing) * 31) + C42759h.m134765t(this.topSpacing);
    }

    @NotNull
    public String toString() {
        return "NewMessageModuleSpacing(bottomSpacing=" + C42759h.m134766u(this.bottomSpacing) + ", topSpacing=" + C42759h.m134766u(this.topSpacing) + ")";
    }

    public NewMessageModuleSpacing(float f14, float f15) {
        this.bottomSpacing = f14;
        this.topSpacing = f15;
    }
}
