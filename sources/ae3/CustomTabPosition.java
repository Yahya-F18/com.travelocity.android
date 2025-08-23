package ae3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: EGDSTeamTabsIconAndText.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001c\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R \u0010\u0003\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R \u0010\u0004\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0015\u0010\u0013R\u001a\u0010\u0016\u001a\u00020\u00028Fø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0013\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0017"}, m122960d2 = {"Lae3/b;", "", "Ll2/h;", "left", OTUXParamsKeys.OT_UX_WIDTH, "<init>", "(FFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "F", "()F", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "right", "landing-optimization_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ae3.b, reason: from toString */
/* loaded from: classes8.dex */
public final class CustomTabPosition {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final float left;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final float width;

    public /* synthetic */ CustomTabPosition(float f14, float f15, DefaultConstructorMarker defaultConstructorMarker) {
        this(f14, f15);
    }

    /* renamed from: a, reason: from getter */
    public final float getLeft() {
        return this.left;
    }

    /* renamed from: b */
    public final float m2417b() {
        return C42759h.m134762p(this.left + this.width);
    }

    /* renamed from: c, reason: from getter */
    public final float getWidth() {
        return this.width;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomTabPosition)) {
            return false;
        }
        CustomTabPosition customTabPosition = (CustomTabPosition) other;
        return C42759h.m134764r(this.left, customTabPosition.left) && C42759h.m134764r(this.width, customTabPosition.width);
    }

    public int hashCode() {
        return (C42759h.m134765t(this.left) * 31) + C42759h.m134765t(this.width);
    }

    @NotNull
    public String toString() {
        return "CustomTabPosition(left=" + C42759h.m134766u(this.left) + ", right=" + C42759h.m134766u(m2417b()) + ", width=" + C42759h.m134766u(this.width) + ")";
    }

    public CustomTabPosition(float f14, float f15) {
        this.left = f14;
        this.width = f15;
    }
}
