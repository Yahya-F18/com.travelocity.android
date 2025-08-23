package rw3;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;

/* compiled from: CollectionDescriptors.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lrw3/o0;", "Lrw3/k1;", "Lpw3/f;", "keyDesc", "valueDesc", "<init>", "(Lpw3/f;Lpw3/f;)V", "kotlinx-serialization-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rw3.o0 */
/* loaded from: classes11.dex */
public final class C66259o0 extends AbstractC66240k1 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C66259o0(@NotNull InterfaceC61517f keyDesc, @NotNull InterfaceC61517f valueDesc) {
        super("kotlin.collections.HashMap", keyDesc, valueDesc, null);
        Intrinsics.checkNotNullParameter(keyDesc, "keyDesc");
        Intrinsics.checkNotNullParameter(valueDesc, "valueDesc");
    }
}
