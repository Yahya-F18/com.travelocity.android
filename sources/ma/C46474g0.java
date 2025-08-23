package ma;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CompiledGraphQL.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lma/g0;", "Lma/x;", "", "name", "", "values", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "b", "Ljava/util/List;", "getValues", "()Ljava/util/List;", "apollo-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ma.g0 */
/* loaded from: classes12.dex */
public final class C46474g0 extends AbstractC46507x {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final List<String> values;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C46474g0(@NotNull String name, @NotNull List<String> values) {
        super(name, null);
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(values, "values");
        this.values = values;
    }
}
