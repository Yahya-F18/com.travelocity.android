package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: MultiFieldValueClassRepresentation.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class MultiFieldValueClassRepresentation<Type extends SimpleTypeMarker> extends ValueClassRepresentation<Type> {

    /* renamed from: a */
    @NotNull
    public final List<Pair<Name, Type>> f161011a;

    /* renamed from: b */
    @NotNull
    public final Map<Name, Type> f161012b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MultiFieldValueClassRepresentation(@NotNull List<? extends Pair<Name, ? extends Type>> underlyingPropertyNamesToTypes) {
        super(null);
        Intrinsics.checkNotNullParameter(underlyingPropertyNamesToTypes, "underlyingPropertyNamesToTypes");
        this.f161011a = underlyingPropertyNamesToTypes;
        Map<Name, Type> mapM123602v = C41077t.m123602v(m124921c());
        if (mapM123602v.size() != m124921c().size()) {
            throw new IllegalArgumentException("Some properties have the same names");
        }
        this.f161012b = mapM123602v;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ValueClassRepresentation
    /* renamed from: a */
    public boolean mo124905a(@NotNull Name name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.f161012b.containsKey(name);
    }

    @NotNull
    /* renamed from: c */
    public List<Pair<Name, Type>> m124921c() {
        return this.f161011a;
    }

    @NotNull
    public String toString() {
        return "MultiFieldValueClassRepresentation(underlyingPropertyNamesToTypes=" + m124921c() + ')';
    }
}
