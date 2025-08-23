package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: AnimationSpec.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J3\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000b\"\b\b\u0001\u0010\b*\u00020\u00072\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\f\u0010\u0015\u001a\u0004\b\u0016\u0010\u0014¨\u0006\u0017"}, m122960d2 = {"Lv/k1;", "T", "Lv/c0;", "", "delay", "<init>", "(I)V", "Lv/q;", "V", "Lv/z1;", "converter", "Lv/f2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv/z1;)Lv/f2;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "I", "getDelay", "animation-core_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: v.k1 */
/* loaded from: classes.dex */
public final class C76920k1<T> implements InterfaceC76887c0<T> {

    /* renamed from: a, reason: from kotlin metadata */
    public final int delay;

    public C76920k1() {
        this(0, 1, null);
    }

    public boolean equals(Object other) {
        return (other instanceof C76920k1) && ((C76920k1) other).delay == this.delay;
    }

    /* renamed from: hashCode, reason: from getter */
    public int getDelay() {
        return this.delay;
    }

    public C76920k1(int i14) {
        this.delay = i14;
    }

    @Override // kotlin.InterfaceC76910i
    @NotNull
    /* renamed from: a */
    public <V extends AbstractC76942q> InterfaceC76901f2<V> mo240896a(@NotNull InterfaceC76972z1<T, V> converter) {
        return new C76933n2(this.delay);
    }

    public /* synthetic */ C76920k1(int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? 0 : i14);
    }
}
