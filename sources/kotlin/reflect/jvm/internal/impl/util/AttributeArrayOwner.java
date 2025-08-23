package kotlin.reflect.jvm.internal.impl.util;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AttributeArrayOwner.kt */
/* loaded from: classes11.dex */
public abstract class AttributeArrayOwner<K, T> extends AbstractArrayMapOwner<K, T> {

    /* renamed from: d */
    @NotNull
    public ArrayMap<T> f164069d;

    public AttributeArrayOwner(@NotNull ArrayMap<T> arrayMap) {
        Intrinsics.checkNotNullParameter(arrayMap, "arrayMap");
        this.f164069d = arrayMap;
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.AbstractArrayMapOwner
    @NotNull
    /* renamed from: b */
    public final ArrayMap<T> mo129969b() {
        return this.f164069d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.reflect.jvm.internal.impl.util.AbstractArrayMapOwner
    /* renamed from: k */
    public final void mo129970k(@NotNull String keyQualifiedName, @NotNull T value) {
        Intrinsics.checkNotNullParameter(keyQualifiedName, "keyQualifiedName");
        Intrinsics.checkNotNullParameter(value, "value");
        int iM130012d = mo129609j().m130012d(keyQualifiedName);
        int iMo129975b = this.f164069d.mo129975b();
        if (iMo129975b == 0) {
            this.f164069d = new OneElementArrayMap(value, iM130012d);
            return;
        }
        if (iMo129975b == 1) {
            ArrayMap<T> arrayMap = this.f164069d;
            Intrinsics.m123813h(arrayMap, "null cannot be cast to non-null type org.jetbrains.kotlin.util.OneElementArrayMap<T of org.jetbrains.kotlin.util.AttributeArrayOwner>");
            OneElementArrayMap oneElementArrayMap = (OneElementArrayMap) arrayMap;
            if (oneElementArrayMap.m129993k() == iM130012d) {
                this.f164069d = new OneElementArrayMap(value, iM130012d);
                return;
            } else {
                ArrayMapImpl arrayMapImpl = new ArrayMapImpl();
                this.f164069d = arrayMapImpl;
                arrayMapImpl.mo129976j(oneElementArrayMap.m129993k(), oneElementArrayMap.m129994n());
            }
        }
        this.f164069d.mo129976j(iM130012d, value);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AttributeArrayOwner() {
        EmptyArrayMap emptyArrayMap = EmptyArrayMap.f164082d;
        Intrinsics.m123813h(emptyArrayMap, "null cannot be cast to non-null type org.jetbrains.kotlin.util.ArrayMap<T of org.jetbrains.kotlin.util.AttributeArrayOwner>");
        this(emptyArrayMap);
    }
}
