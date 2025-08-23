package coil.compose;

import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.C3186j0;
import androidx.compose.p019ui.layout.InterfaceC3323l;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.libraries.places.api.model.PlaceTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SubcomposeAsyncImage.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0082\b\u0018\u00002\u00020\u00012\u00020\u0002BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001c\u0010\u0013\u001a\u00020\u0012*\u00020\u00122\u0006\u0010\t\u001a\u00020\bH\u0097\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0014\u0010\u0015\u001a\u00020\u0012*\u00020\u0012H\u0097\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010\u0018R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010*\u001a\u0004\b+\u0010,R\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b'\u0010/R\u001a\u0010\r\u001a\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b!\u00102R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b#\u00105¨\u00066"}, m122960d2 = {"Lcoil/compose/f;", "Lcoil/compose/k;", "Landroidx/compose/foundation/layout/k;", "parentScope", "Lcoil/compose/AsyncImagePainter;", PlaceTypes.PAINTER, "", "contentDescription", "Landroidx/compose/ui/c;", "alignment", "Landroidx/compose/ui/layout/l;", "contentScale", "", "alpha", "Landroidx/compose/ui/graphics/j0;", "colorFilter", "<init>", "(Landroidx/compose/foundation/layout/k;Lcoil/compose/AsyncImagePainter;Ljava/lang/String;Landroidx/compose/ui/c;Landroidx/compose/ui/layout/l;FLandroidx/compose/ui/graphics/j0;)V", "Landroidx/compose/ui/Modifier;", "d", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/c;)Landroidx/compose/ui/Modifier;", "j", "(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/foundation/layout/k;", "b", "Lcoil/compose/AsyncImagePainter;", "i", "()Lcoil/compose/AsyncImagePainter;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "getContentDescription", "Landroidx/compose/ui/c;", "h", "()Landroidx/compose/ui/c;", "e", "Landroidx/compose/ui/layout/l;", "()Landroidx/compose/ui/layout/l;", PhoneLaunchActivity.TAG, "F", "()F", "g", "Landroidx/compose/ui/graphics/j0;", "()Landroidx/compose/ui/graphics/j0;", "coil-compose-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: coil.compose.f, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class RealSubcomposeAsyncImageScope implements InterfaceC8512k, InterfaceC2021k {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC2021k parentScope;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AsyncImagePainter painter;

    /* renamed from: c, reason: from kotlin metadata */
    public final String contentDescription;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3070c alignment;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3323l contentScale;

    /* renamed from: f, reason: from kotlin metadata */
    public final float alpha;

    /* renamed from: g, reason: from kotlin metadata */
    public final C3186j0 colorFilter;

    public RealSubcomposeAsyncImageScope(@NotNull InterfaceC2021k interfaceC2021k, @NotNull AsyncImagePainter asyncImagePainter, String str, @NotNull InterfaceC3070c interfaceC3070c, @NotNull InterfaceC3323l interfaceC3323l, float f14, C3186j0 c3186j0) {
        this.parentScope = interfaceC2021k;
        this.painter = asyncImagePainter;
        this.contentDescription = str;
        this.alignment = interfaceC3070c;
        this.contentScale = interfaceC3323l;
        this.alpha = f14;
        this.colorFilter = c3186j0;
    }

    @Override // coil.compose.InterfaceC8512k
    /* renamed from: a, reason: from getter */
    public float getAlpha() {
        return this.alpha;
    }

    @Override // coil.compose.InterfaceC8512k
    /* renamed from: b, reason: from getter */
    public C3186j0 getColorFilter() {
        return this.colorFilter;
    }

    @Override // coil.compose.InterfaceC8512k
    @NotNull
    /* renamed from: c, reason: from getter */
    public InterfaceC3323l getContentScale() {
        return this.contentScale;
    }

    @Override // androidx.compose.foundation.layout.InterfaceC2021k
    @NotNull
    /* renamed from: d */
    public Modifier mo7508d(@NotNull Modifier modifier, @NotNull InterfaceC3070c interfaceC3070c) {
        return this.parentScope.mo7508d(modifier, interfaceC3070c);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RealSubcomposeAsyncImageScope)) {
            return false;
        }
        RealSubcomposeAsyncImageScope realSubcomposeAsyncImageScope = (RealSubcomposeAsyncImageScope) other;
        return Intrinsics.m123810e(this.parentScope, realSubcomposeAsyncImageScope.parentScope) && Intrinsics.m123810e(getPainter(), realSubcomposeAsyncImageScope.getPainter()) && Intrinsics.m123810e(getContentDescription(), realSubcomposeAsyncImageScope.getContentDescription()) && Intrinsics.m123810e(getAlignment(), realSubcomposeAsyncImageScope.getAlignment()) && Intrinsics.m123810e(getContentScale(), realSubcomposeAsyncImageScope.getContentScale()) && Float.compare(getAlpha(), realSubcomposeAsyncImageScope.getAlpha()) == 0 && Intrinsics.m123810e(getColorFilter(), realSubcomposeAsyncImageScope.getColorFilter());
    }

    @Override // coil.compose.InterfaceC8512k
    public String getContentDescription() {
        return this.contentDescription;
    }

    @Override // coil.compose.InterfaceC8512k
    @NotNull
    /* renamed from: h, reason: from getter */
    public InterfaceC3070c getAlignment() {
        return this.alignment;
    }

    public int hashCode() {
        return (((((((((((this.parentScope.hashCode() * 31) + getPainter().hashCode()) * 31) + (getContentDescription() == null ? 0 : getContentDescription().hashCode())) * 31) + getAlignment().hashCode()) * 31) + getContentScale().hashCode()) * 31) + Float.hashCode(getAlpha())) * 31) + (getColorFilter() != null ? getColorFilter().hashCode() : 0);
    }

    @Override // coil.compose.InterfaceC8512k
    @NotNull
    /* renamed from: i, reason: from getter */
    public AsyncImagePainter getPainter() {
        return this.painter;
    }

    @Override // androidx.compose.foundation.layout.InterfaceC2021k
    @NotNull
    /* renamed from: j */
    public Modifier mo7509j(@NotNull Modifier modifier) {
        return this.parentScope.mo7509j(modifier);
    }

    @NotNull
    public String toString() {
        return "RealSubcomposeAsyncImageScope(parentScope=" + this.parentScope + ", painter=" + getPainter() + ", contentDescription=" + getContentDescription() + ", alignment=" + getAlignment() + ", contentScale=" + getContentScale() + ", alpha=" + getAlpha() + ", colorFilter=" + getColorFilter() + ')';
    }
}
