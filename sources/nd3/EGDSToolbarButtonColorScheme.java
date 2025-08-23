package nd3;

import androidx.compose.p019ui.graphics.Color;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSToolbarButtonV2.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0003\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\u0014\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0015"}, m122960d2 = {"Lnd3/z;", "", "Landroidx/compose/ui/graphics/Color;", "default", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, "<init>", "(JJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "J", "b", "()J", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: nd3.z, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSToolbarButtonColorScheme {

    /* renamed from: a, reason: from kotlin metadata */
    public final long default;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final long active;

    public /* synthetic */ EGDSToolbarButtonColorScheme(long j14, long j15, DefaultConstructorMarker defaultConstructorMarker) {
        this(j14, j15);
    }

    /* renamed from: a, reason: from getter */
    public final long getActive() {
        return this.active;
    }

    /* renamed from: b, reason: from getter */
    public final long getDefault() {
        return this.default;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSToolbarButtonColorScheme)) {
            return false;
        }
        EGDSToolbarButtonColorScheme eGDSToolbarButtonColorScheme = (EGDSToolbarButtonColorScheme) other;
        return Color.m13122p(this.default, eGDSToolbarButtonColorScheme.default) && Color.m13122p(this.active, eGDSToolbarButtonColorScheme.active);
    }

    public int hashCode() {
        return (Color.m13128v(this.default) * 31) + Color.m13128v(this.active);
    }

    @NotNull
    public String toString() {
        return "EGDSToolbarButtonColorScheme(default=" + Color.m13129w(this.default) + ", active=" + Color.m13129w(this.active) + ")";
    }

    public EGDSToolbarButtonColorScheme(long j14, long j15) {
        this.default = j14;
        this.active = j15;
    }
}
