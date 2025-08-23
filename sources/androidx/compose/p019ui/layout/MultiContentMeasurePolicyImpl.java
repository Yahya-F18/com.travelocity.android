package androidx.compose.p019ui.layout;

import androidx.compose.p019ui.node.C3385k;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MultiContentMeasurePolicy.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0080\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J,\u0010\r\u001a\u00020\f*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0013\u001a\u00020\u0011*\u00020\u000f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0016\u001a\u00020\u0011*\u00020\u000f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\u0006\u0010\u0015\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0014J)\u0010\u0017\u001a\u00020\u0011*\u00020\u000f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0014J)\u0010\u0018\u001a\u00020\u0011*\u00020\u000f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\u0006\u0010\u0015\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\u0014J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006'"}, m122960d2 = {"Landroidx/compose/ui/layout/MultiContentMeasurePolicyImpl;", "Landroidx/compose/ui/layout/k0;", "Landroidx/compose/ui/layout/q0;", "measurePolicy", "<init>", "(Landroidx/compose/ui/layout/q0;)V", "Landroidx/compose/ui/layout/m0;", "", "Landroidx/compose/ui/layout/j0;", "measurables", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/layout/m0;Ljava/util/List;J)Landroidx/compose/ui/layout/l0;", "Landroidx/compose/ui/layout/s;", "Landroidx/compose/ui/layout/r;", "", OTUXParamsKeys.OT_UX_HEIGHT, "e", "(Landroidx/compose/ui/layout/s;Ljava/util/List;I)I", OTUXParamsKeys.OT_UX_WIDTH, "d", "h", PhoneLaunchActivity.TAG, "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/ui/layout/q0;", "getMeasurePolicy", "()Landroidx/compose/ui/layout/q0;", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes.dex */
public final /* data */ class MultiContentMeasurePolicyImpl implements InterfaceC3321k0 {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC3337q0 measurePolicy;

    public MultiContentMeasurePolicyImpl(@NotNull InterfaceC3337q0 interfaceC3337q0) {
        this.measurePolicy = interfaceC3337q0;
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
    @NotNull
    /* renamed from: c */
    public InterfaceC3324l0 mo6306c(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull List<? extends InterfaceC3318j0> list, long j14) {
        return this.measurePolicy.mo7474c(interfaceC3327m0, C3385k.m14605a(interfaceC3327m0), j14);
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
    /* renamed from: d */
    public int mo6307d(@NotNull InterfaceC3340s interfaceC3340s, @NotNull List<? extends InterfaceC3338r> list, int i14) {
        return this.measurePolicy.mo7475d(interfaceC3340s, C3385k.m14605a(interfaceC3340s), i14);
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
    /* renamed from: e */
    public int mo6308e(@NotNull InterfaceC3340s interfaceC3340s, @NotNull List<? extends InterfaceC3338r> list, int i14) {
        return this.measurePolicy.mo7476e(interfaceC3340s, C3385k.m14605a(interfaceC3340s), i14);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof MultiContentMeasurePolicyImpl) && Intrinsics.m123810e(this.measurePolicy, ((MultiContentMeasurePolicyImpl) other).measurePolicy);
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
    /* renamed from: f */
    public int mo6309f(@NotNull InterfaceC3340s interfaceC3340s, @NotNull List<? extends InterfaceC3338r> list, int i14) {
        return this.measurePolicy.mo7477f(interfaceC3340s, C3385k.m14605a(interfaceC3340s), i14);
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
    /* renamed from: h */
    public int mo6310h(@NotNull InterfaceC3340s interfaceC3340s, @NotNull List<? extends InterfaceC3338r> list, int i14) {
        return this.measurePolicy.mo7478h(interfaceC3340s, C3385k.m14605a(interfaceC3340s), i14);
    }

    public int hashCode() {
        return this.measurePolicy.hashCode();
    }

    @NotNull
    public String toString() {
        return "MultiContentMeasurePolicyImpl(measurePolicy=" + this.measurePolicy + ')';
    }
}
