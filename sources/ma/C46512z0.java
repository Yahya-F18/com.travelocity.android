package ma;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CompiledGraphQL.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004\"\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001f\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lma/z0;", "Lma/x;", "", "name", "", "Lma/t0;", "members", "<init>", "(Ljava/lang/String;[Lma/t0;)V", "b", "[Lma/t0;", "getMembers", "()[Lma/t0;", "apollo-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ma.z0 */
/* loaded from: classes12.dex */
public final class C46512z0 extends AbstractC46507x {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C46500t0[] members;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C46512z0(@NotNull String name, @NotNull C46500t0... members) {
        super(name, null);
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(members, "members");
        this.members = members;
    }
}
