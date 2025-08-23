package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleCapability;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.NotNull;

/* compiled from: KotlinTypeRefiner.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class KotlinTypeRefinerKt {

    /* renamed from: a */
    @NotNull
    public static final ModuleCapability<Ref<TypeRefinementSupport>> f163878a = new ModuleCapability<>("KotlinTypeRefiner");

    @NotNull
    /* renamed from: a */
    public static final ModuleCapability<Ref<TypeRefinementSupport>> m129820a() {
        return f163878a;
    }

    @NotNull
    /* renamed from: b */
    public static final List<KotlinType> m129821b(@NotNull KotlinTypeRefiner kotlinTypeRefiner, @NotNull Iterable<? extends KotlinType> types) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "<this>");
        Intrinsics.checkNotNullParameter(types, "types");
        ArrayList arrayList = new ArrayList(C41064g.m123540y(types, 10));
        Iterator<? extends KotlinType> it = types.iterator();
        while (it.hasNext()) {
            arrayList.add(kotlinTypeRefiner.mo129471a(it.next()));
        }
        return arrayList;
    }
}
