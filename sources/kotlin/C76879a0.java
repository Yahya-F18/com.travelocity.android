package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: DecayAnimationSpec.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J3\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000b\"\b\b\u0001\u0010\b*\u00020\u00072\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lv/a0;", "T", "Lv/z;", "Lv/p0;", "floatDecaySpec", "<init>", "(Lv/p0;)V", "Lv/q;", "V", "Lv/z1;", "typeConverter", "Lv/e2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv/z1;)Lv/e2;", "Lv/p0;", "animation-core_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: v.a0 */
/* loaded from: classes.dex */
public final class C76879a0<T> implements InterfaceC76970z<T> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76939p0 floatDecaySpec;

    public C76879a0(@NotNull InterfaceC76939p0 interfaceC76939p0) {
        this.floatDecaySpec = interfaceC76939p0;
    }

    @Override // kotlin.InterfaceC76970z
    @NotNull
    /* renamed from: a */
    public <V extends AbstractC76942q> InterfaceC76897e2<V> mo240833a(@NotNull InterfaceC76972z1<T, V> typeConverter) {
        return new C76913i2(this.floatDecaySpec);
    }
}
