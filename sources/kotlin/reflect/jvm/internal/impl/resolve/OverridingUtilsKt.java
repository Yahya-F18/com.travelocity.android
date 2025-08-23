package kotlin.reflect.jvm.internal.impl.resolve;

import gv3.C30783f;
import java.util.Collection;
import java.util.LinkedList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.utils.SmartSet;
import org.jetbrains.annotations.NotNull;
import p002a0.C0006b;
import p002a0.InterfaceC0005a;

/* compiled from: overridingUtils.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class OverridingUtilsKt {
    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: b */
    public static final <H> Collection<H> m128784b(@NotNull Collection<? extends H> collection, @NotNull Function1<? super H, ? extends CallableDescriptor> descriptorByHandle) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        Intrinsics.checkNotNullParameter(descriptorByHandle, "descriptorByHandle");
        if (collection.size() <= 1) {
            return collection;
        }
        LinkedList linkedList = new LinkedList(collection);
        SmartSet smartSetM130066a = SmartSet.f164189f.m130066a();
        while (!linkedList.isEmpty()) {
            Object objV0 = CollectionsKt.m123361v0(linkedList);
            SmartSet smartSetM130066a2 = SmartSet.f164189f.m130066a();
            Collection<InterfaceC0005a.c> collectionM128664p = OverridingUtil.m128664p(objV0, linkedList, descriptorByHandle, new C30783f(smartSetM130066a2));
            Intrinsics.checkNotNullExpressionValue(collectionM128664p, "extractMembersOverridableInBothWays(...)");
            if (collectionM128664p.size() == 1 && smartSetM130066a2.isEmpty()) {
                Object objZ0 = CollectionsKt.m123323Z0(collectionM128664p);
                Intrinsics.checkNotNullExpressionValue(objZ0, "single(...)");
                smartSetM130066a.add(objZ0);
            } else {
                C0006b c0006b = (Object) OverridingUtil.m128650L(collectionM128664p, descriptorByHandle);
                CallableDescriptor callableDescriptorInvoke = descriptorByHandle.invoke(c0006b);
                for (InterfaceC0005a.c cVar : collectionM128664p) {
                    Intrinsics.m123812g(cVar);
                    if (!OverridingUtil.m128643B(callableDescriptorInvoke, descriptorByHandle.invoke(cVar))) {
                        smartSetM130066a2.add(cVar);
                    }
                }
                if (!smartSetM130066a2.isEmpty()) {
                    smartSetM130066a.addAll(smartSetM130066a2);
                }
                smartSetM130066a.add(c0006b);
            }
        }
        return smartSetM130066a;
    }

    /* renamed from: c */
    public static final Unit m128785c(SmartSet smartSet, Object obj) {
        Intrinsics.m123812g(obj);
        smartSet.add(obj);
        return Unit.f159932a;
    }
}
