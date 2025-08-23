package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.C41068k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.NotNull;

/* compiled from: MemberScope.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class MemberScopeKt {
    /* renamed from: a */
    public static final Set<Name> m128977a(@NotNull Iterable<? extends MemberScope> iterable) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        HashSet hashSet = new HashSet();
        Iterator<? extends MemberScope> it = iterable.iterator();
        while (it.hasNext()) {
            Set<Name> setMo125097e = it.next().mo125097e();
            if (setMo125097e == null) {
                return null;
            }
            C41068k.m123544E(hashSet, setMo125097e);
        }
        return hashSet;
    }
}
