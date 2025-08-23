package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76977e;
import p658v0.C76978f;

/* compiled from: CompositionLocalMap.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a'\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a'\u0010\u0007\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a5\u0010\u000e\u001a\u00020\u00012\u0012\u0010\u000b\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\n0\t2\u0006\u0010\f\u001a\u00020\u00012\b\b\u0002\u0010\r\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"T", "Ln0/n1;", "Ln0/o;", Element.JSON_PROPERTY_KEY, "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ln0/n1;Ln0/o;)Z", "b", "(Ln0/n1;Ln0/o;)Ljava/lang/Object;", "", "Ln0/v1;", "values", "parentScope", "previous", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "([Ln0/v1;Ln0/n1;Ln0/n1;)Ln0/n1;", "runtime_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: n0.s */
/* loaded from: classes.dex */
public final class C53490s {
    /* renamed from: a */
    public static final <T> boolean m167610a(@NotNull InterfaceC53472n1 interfaceC53472n1, @NotNull AbstractC53474o<T> abstractC53474o) {
        Intrinsics.m123813h(abstractC53474o, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
        return interfaceC53472n1.containsKey(abstractC53474o);
    }

    /* renamed from: b */
    public static final <T> T m167611b(@NotNull InterfaceC53472n1 interfaceC53472n1, @NotNull AbstractC53474o<T> abstractC53474o) {
        Intrinsics.m123813h(abstractC53474o, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
        InterfaceC53456j3<T> interfaceC53456j3Mo167576a = (InterfaceC53456j3<T>) interfaceC53472n1.get(abstractC53474o);
        if (interfaceC53456j3Mo167576a == null) {
            interfaceC53456j3Mo167576a = abstractC53474o.mo167576a();
        }
        return (T) interfaceC53456j3Mo167576a.mo167407a(interfaceC53472n1);
    }

    /* JADX WARN: Type inference failed for: r7v1, types: [n0.n1] */
    @NotNull
    /* renamed from: c */
    public static final InterfaceC53472n1 m167612c(@NotNull C53504v1<?>[] c53504v1Arr, @NotNull InterfaceC53472n1 interfaceC53472n1, @NotNull InterfaceC53472n1 interfaceC53472n12) {
        C76977e.a aVarM241317x = C76978f.m241326a().builder();
        for (C53504v1<?> c53504v1 : c53504v1Arr) {
            AbstractC53474o<?> abstractC53474oM167653b = c53504v1.m167653b();
            Intrinsics.m123813h(abstractC53474oM167653b, "null cannot be cast to non-null type androidx.compose.runtime.ProvidableCompositionLocal<kotlin.Any?>");
            AbstractC53500u1 abstractC53500u1 = (AbstractC53500u1) abstractC53474oM167653b;
            if (c53504v1.getCanOverride() || !m167610a(interfaceC53472n1, abstractC53500u1)) {
                InterfaceC53456j3 interfaceC53456j3 = (InterfaceC53456j3) interfaceC53472n12.get(abstractC53500u1);
                Intrinsics.m123813h(c53504v1, "null cannot be cast to non-null type androidx.compose.runtime.ProvidedValue<kotlin.Any?>");
                aVarM241317x.put(abstractC53500u1, abstractC53500u1.mo167577b(c53504v1, interfaceC53456j3));
            }
        }
        return aVarM241317x.build2();
    }

    /* renamed from: d */
    public static /* synthetic */ InterfaceC53472n1 m167613d(C53504v1[] c53504v1Arr, InterfaceC53472n1 interfaceC53472n1, InterfaceC53472n1 interfaceC53472n12, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            interfaceC53472n12 = C76978f.m241326a();
        }
        return m167612c(c53504v1Arr, interfaceC53472n1, interfaceC53472n12);
    }
}
