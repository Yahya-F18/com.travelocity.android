package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.AbstractC76942q;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* compiled from: VectorConverters.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004B/\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\b\u0010\tR&\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR&\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00000\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000b\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, m122960d2 = {"Lv/a2;", "T", "Lv/q;", "V", "Lv/z1;", "Lkotlin/Function1;", "convertToVector", "convertFromVector", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "b", "animation-core_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: v.a2 */
/* loaded from: classes.dex */
public final class C76881a2<T, V extends AbstractC76942q> implements InterfaceC76972z1<T, V> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function1<T, V> convertToVector;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function1<V, T> convertFromVector;

    /* JADX WARN: Multi-variable type inference failed */
    public C76881a2(@NotNull Function1<? super T, ? extends V> function1, @NotNull Function1<? super V, ? extends T> function12) {
        this.convertToVector = function1;
        this.convertFromVector = function12;
    }

    @Override // kotlin.InterfaceC76972z1
    @NotNull
    /* renamed from: a */
    public Function1<T, V> mo240839a() {
        return this.convertToVector;
    }

    @Override // kotlin.InterfaceC76972z1
    @NotNull
    /* renamed from: b */
    public Function1<V, T> mo240840b() {
        return this.convertFromVector;
    }
}
