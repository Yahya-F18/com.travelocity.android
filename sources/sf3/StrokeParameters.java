package sf3;

import androidx.compose.p019ui.graphics.Color;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: StrokeParameters.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lsf3/h;", "", "Landroidx/compose/ui/graphics/Color;", "color", "Ll2/h;", OTUXParamsKeys.OT_UX_WIDTH, "<init>", "(JFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "J", "()J", "b", "F", "()F", "lodging_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sf3.h, reason: from toString */
/* loaded from: classes6.dex */
public final /* data */ class StrokeParameters {

    /* renamed from: c */
    public static final int f275128c = 0;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final long color;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final float width;

    public /* synthetic */ StrokeParameters(long j14, float f14, DefaultConstructorMarker defaultConstructorMarker) {
        this(j14, f14);
    }

    /* renamed from: a, reason: from getter */
    public final long getColor() {
        return this.color;
    }

    /* renamed from: b, reason: from getter */
    public final float getWidth() {
        return this.width;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StrokeParameters)) {
            return false;
        }
        StrokeParameters strokeParameters = (StrokeParameters) other;
        return Color.m13122p(this.color, strokeParameters.color) && C42759h.m134764r(this.width, strokeParameters.width);
    }

    public int hashCode() {
        return (Color.m13128v(this.color) * 31) + C42759h.m134765t(this.width);
    }

    @NotNull
    public String toString() {
        return "StrokeParameters(color=" + Color.m13129w(this.color) + ", width=" + C42759h.m134766u(this.width) + ")";
    }

    public StrokeParameters(long j14, float f14) {
        this.color = j14;
        this.width = f14;
    }
}
