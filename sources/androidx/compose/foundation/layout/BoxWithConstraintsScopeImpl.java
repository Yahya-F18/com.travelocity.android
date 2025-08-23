package androidx.compose.foundation.layout;

import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutFlexItemElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;
import p396l2.C42759h;
import p396l2.InterfaceC42755d;

/* compiled from: BoxWithConstraints.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0082\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001c\u0010\f\u001a\u00020\t*\u00020\t2\u0006\u0010\u000b\u001a\u00020\nH\u0097\u0001¢\u0006\u0004\b\f\u0010\rJ\u0014\u0010\u000e\u001a\u00020\t*\u00020\tH\u0097\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR \u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010$\u001a\u00020!8VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u001a\u0010&\u001a\u00020!8VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b%\u0010#\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006'"}, m122960d2 = {"Landroidx/compose/foundation/layout/o;", "Landroidx/compose/foundation/layout/n;", "Landroidx/compose/foundation/layout/k;", "Ll2/d;", "density", "Ll2/b;", "constraints", "<init>", "(Ll2/d;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/c;", "alignment", "d", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/c;)Landroidx/compose/ui/Modifier;", "j", "(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ll2/d;", "b", "J", "e", "()J", "Ll2/h;", PhoneLaunchActivity.TAG, "()F", LayoutFlexItemElement.JSON_PROPERTY_MAX_WIDTH, "g", "maxHeight", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.layout.o, reason: from toString */
/* loaded from: classes.dex */
public final /* data */ class BoxWithConstraintsScopeImpl implements InterfaceC2030n, InterfaceC2021k {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC42755d density;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final long constraints;

    /* renamed from: c */
    public final /* synthetic */ C2024l f10230c;

    public /* synthetic */ BoxWithConstraintsScopeImpl(InterfaceC42755d interfaceC42755d, long j14, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC42755d, j14);
    }

    @Override // androidx.compose.foundation.layout.InterfaceC2021k
    @NotNull
    /* renamed from: d */
    public Modifier mo7508d(@NotNull Modifier modifier, @NotNull InterfaceC3070c interfaceC3070c) {
        return this.f10230c.mo7508d(modifier, interfaceC3070c);
    }

    @Override // androidx.compose.foundation.layout.InterfaceC2030n
    /* renamed from: e, reason: from getter */
    public long getConstraints() {
        return this.constraints;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BoxWithConstraintsScopeImpl)) {
            return false;
        }
        BoxWithConstraintsScopeImpl boxWithConstraintsScopeImpl = (BoxWithConstraintsScopeImpl) other;
        return Intrinsics.m123810e(this.density, boxWithConstraintsScopeImpl.density) && C42753b.m134721f(this.constraints, boxWithConstraintsScopeImpl.constraints);
    }

    @Override // androidx.compose.foundation.layout.InterfaceC2030n
    /* renamed from: f */
    public float mo7530f() {
        return C42753b.m134723h(getConstraints()) ? this.density.mo6764w(C42753b.m134727l(getConstraints())) : C42759h.INSTANCE.m134771b();
    }

    @Override // androidx.compose.foundation.layout.InterfaceC2030n
    /* renamed from: g */
    public float mo7531g() {
        return C42753b.m134722g(getConstraints()) ? this.density.mo6764w(C42753b.m134726k(getConstraints())) : C42759h.INSTANCE.m134771b();
    }

    public int hashCode() {
        return (this.density.hashCode() * 31) + C42753b.m134730o(this.constraints);
    }

    @Override // androidx.compose.foundation.layout.InterfaceC2021k
    @NotNull
    /* renamed from: j */
    public Modifier mo7509j(@NotNull Modifier modifier) {
        return this.f10230c.mo7509j(modifier);
    }

    @NotNull
    public String toString() {
        return "BoxWithConstraintsScopeImpl(density=" + this.density + ", constraints=" + ((Object) C42753b.m134732q(this.constraints)) + ')';
    }

    public BoxWithConstraintsScopeImpl(InterfaceC42755d interfaceC42755d, long j14) {
        this.density = interfaceC42755d;
        this.constraints = j14;
        this.f10230c = C2024l.f10204a;
    }
}
