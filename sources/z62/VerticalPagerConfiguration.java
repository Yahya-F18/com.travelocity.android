package z62;

import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.graphics.Color;
import b72.EnumC6126a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: VerticalPagerConfiguration.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001e\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001f\u001a\u0004\b\u001d\u0010 R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u0016\u0010#¨\u0006$"}, m122960d2 = {"Lz62/a;", "", "Landroidx/compose/foundation/layout/f1;", "verticalPadding", "Landroidx/compose/ui/graphics/Color;", "indicatorColor", "disabledColor", "Lb72/a;", "pagerScrollMethod", "", "animatePageChange", "<init>", "(Landroidx/compose/foundation/layout/f1;JJLb72/a;ZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/foundation/layout/f1;", "d", "()Landroidx/compose/foundation/layout/f1;", "b", "J", "()J", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getDisabledColor-0d7_KjU", "Lb72/a;", "()Lb72/a;", "e", "Z", "()Z", "global-navigation_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: z62.a, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class VerticalPagerConfiguration {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC2006f1 verticalPadding;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final long indicatorColor;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final long disabledColor;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC6126a pagerScrollMethod;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean animatePageChange;

    public /* synthetic */ VerticalPagerConfiguration(InterfaceC2006f1 interfaceC2006f1, long j14, long j15, EnumC6126a enumC6126a, boolean z14, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC2006f1, j14, j15, enumC6126a, z14);
    }

    /* renamed from: a, reason: from getter */
    public final boolean getAnimatePageChange() {
        return this.animatePageChange;
    }

    /* renamed from: b, reason: from getter */
    public final long getIndicatorColor() {
        return this.indicatorColor;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final EnumC6126a getPagerScrollMethod() {
        return this.pagerScrollMethod;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final InterfaceC2006f1 getVerticalPadding() {
        return this.verticalPadding;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VerticalPagerConfiguration)) {
            return false;
        }
        VerticalPagerConfiguration verticalPagerConfiguration = (VerticalPagerConfiguration) other;
        return Intrinsics.m123810e(this.verticalPadding, verticalPagerConfiguration.verticalPadding) && Color.m13122p(this.indicatorColor, verticalPagerConfiguration.indicatorColor) && Color.m13122p(this.disabledColor, verticalPagerConfiguration.disabledColor) && this.pagerScrollMethod == verticalPagerConfiguration.pagerScrollMethod && this.animatePageChange == verticalPagerConfiguration.animatePageChange;
    }

    public int hashCode() {
        return (((((((this.verticalPadding.hashCode() * 31) + Color.m13128v(this.indicatorColor)) * 31) + Color.m13128v(this.disabledColor)) * 31) + this.pagerScrollMethod.hashCode()) * 31) + Boolean.hashCode(this.animatePageChange);
    }

    @NotNull
    public String toString() {
        return "VerticalPagerConfiguration(verticalPadding=" + this.verticalPadding + ", indicatorColor=" + Color.m13129w(this.indicatorColor) + ", disabledColor=" + Color.m13129w(this.disabledColor) + ", pagerScrollMethod=" + this.pagerScrollMethod + ", animatePageChange=" + this.animatePageChange + ")";
    }

    public VerticalPagerConfiguration(InterfaceC2006f1 verticalPadding, long j14, long j15, EnumC6126a pagerScrollMethod, boolean z14) {
        Intrinsics.checkNotNullParameter(verticalPadding, "verticalPadding");
        Intrinsics.checkNotNullParameter(pagerScrollMethod, "pagerScrollMethod");
        this.verticalPadding = verticalPadding;
        this.indicatorColor = j14;
        this.disabledColor = j15;
        this.pagerScrollMethod = pagerScrollMethod;
        this.animatePageChange = z14;
    }
}
