package rw3;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;

/* compiled from: CollectionDescriptors.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\t\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m122960d2 = {"Lrw3/c1;", "Lrw3/e1;", "Lpw3/f;", "elementDesc", "<init>", "(Lpw3/f;)V", "", "i", "()Ljava/lang/String;", "serialName", "kotlinx-serialization-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rw3.c1 */
/* loaded from: classes11.dex */
public final class C66200c1 extends AbstractC66210e1 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C66200c1(@NotNull InterfaceC61517f elementDesc) {
        super(elementDesc, null);
        Intrinsics.checkNotNullParameter(elementDesc, "elementDesc");
    }

    @Override // pw3.InterfaceC61517f
    @NotNull
    /* renamed from: i */
    public String getSerialName() {
        return "kotlin.collections.LinkedHashSet";
    }
}
