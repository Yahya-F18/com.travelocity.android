package p396l2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p422m2.InterfaceC45971a;

/* compiled from: AndroidDensity.android.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\u000b\u001a\u00020\n*\u00020\tH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\r\u001a\u00020\t*\u00020\nH\u0016ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001f\u0010\u001dR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\""}, m122960d2 = {"Ll2/g;", "Ll2/d;", "", "density", "fontScale", "Lm2/a;", "converter", "<init>", "(FFLm2/a;)V", "Ll2/h;", "Ll2/v;", "B", "(F)J", "o", "(J)F", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "F", "getDensity", "()F", "e", "t1", PhoneLaunchActivity.TAG, "Lm2/a;", "ui-unit_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: l2.g, reason: from toString */
/* loaded from: classes.dex */
public final /* data */ class DensityWithConverter implements InterfaceC42755d {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final float density;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final float fontScale;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC45971a converter;

    public DensityWithConverter(float f14, float f15, @NotNull InterfaceC45971a interfaceC45971a) {
        this.density = f14;
        this.fontScale = f15;
        this.converter = interfaceC45971a;
    }

    @Override // p396l2.InterfaceC42763l
    /* renamed from: B */
    public long mo6754B(float f14) {
        return C42774w.m134875e(this.converter.mo134857a(f14));
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DensityWithConverter)) {
            return false;
        }
        DensityWithConverter densityWithConverter = (DensityWithConverter) other;
        return Float.compare(this.density, densityWithConverter.density) == 0 && Float.compare(this.fontScale, densityWithConverter.fontScale) == 0 && Intrinsics.m123810e(this.converter, densityWithConverter.converter);
    }

    @Override // p396l2.InterfaceC42755d
    public float getDensity() {
        return this.density;
    }

    public int hashCode() {
        return (((Float.hashCode(this.density) * 31) + Float.hashCode(this.fontScale)) * 31) + this.converter.hashCode();
    }

    @Override // p396l2.InterfaceC42763l
    /* renamed from: o */
    public float mo6761o(long j14) {
        if (C42775x.m134886g(C42773v.m134865g(j14), C42775x.INSTANCE.m134891b())) {
            return C42759h.m134762p(this.converter.mo134858b(C42773v.m134866h(j14)));
        }
        throw new IllegalStateException("Only Sp can convert to Px");
    }

    @Override // p396l2.InterfaceC42763l
    /* renamed from: t1, reason: from getter */
    public float getFontScale() {
        return this.fontScale;
    }

    @NotNull
    public String toString() {
        return "DensityWithConverter(density=" + this.density + ", fontScale=" + this.fontScale + ", converter=" + this.converter + ')';
    }
}
