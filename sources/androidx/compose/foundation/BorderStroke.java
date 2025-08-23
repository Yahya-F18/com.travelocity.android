package androidx.compose.foundation;

import androidx.compose.p019ui.graphics.AbstractC3154b0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: BorderStroke.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0003\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0018"}, m122960d2 = {"Landroidx/compose/foundation/j;", "", "Ll2/h;", OTUXParamsKeys.OT_UX_WIDTH, "Landroidx/compose/ui/graphics/b0;", "brush", "<init>", "(FLandroidx/compose/ui/graphics/b0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "F", "b", "()F", "Landroidx/compose/ui/graphics/b0;", "()Landroidx/compose/ui/graphics/b0;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.j, reason: from toString */
/* loaded from: classes.dex */
public final class BorderStroke {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final float width;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC3154b0 brush;

    public /* synthetic */ BorderStroke(float f14, AbstractC3154b0 abstractC3154b0, DefaultConstructorMarker defaultConstructorMarker) {
        this(f14, abstractC3154b0);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final AbstractC3154b0 getBrush() {
        return this.brush;
    }

    /* renamed from: b, reason: from getter */
    public final float getWidth() {
        return this.width;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BorderStroke)) {
            return false;
        }
        BorderStroke borderStroke = (BorderStroke) other;
        return C42759h.m134764r(this.width, borderStroke.width) && Intrinsics.m123810e(this.brush, borderStroke.brush);
    }

    public int hashCode() {
        return (C42759h.m134765t(this.width) * 31) + this.brush.hashCode();
    }

    @NotNull
    public String toString() {
        return "BorderStroke(width=" + ((Object) C42759h.m134766u(this.width)) + ", brush=" + this.brush + ')';
    }

    public BorderStroke(float f14, AbstractC3154b0 abstractC3154b0) {
        this.width = f14;
        this.brush = abstractC3154b0;
    }
}
