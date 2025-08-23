package pw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import pw3.AbstractC61525n;
import rw3.C66266p2;

/* compiled from: SerialDescriptors.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aD\u0010\n\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u00032\u0019\b\u0002\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b\b¢\u0006\u0004\b\n\u0010\u000b\u001a\u001d\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000f\u001aN\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u00102\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u00032\u0019\b\u0002\u0010\u0011\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b\bH\u0007¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"", "serialName", "", "Lpw3/f;", "typeParameters", "Lkotlin/Function1;", "Lpw3/a;", "", "Lkotlin/ExtensionFunctionType;", "builderAction", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;[Lpw3/f;Lkotlin/jvm/functions/Function1;)Lpw3/f;", "Lpw3/e;", "kind", "b", "(Ljava/lang/String;Lpw3/e;)Lpw3/f;", "Lpw3/m;", "builder", "d", "(Ljava/lang/String;Lpw3/m;[Lpw3/f;Lkotlin/jvm/functions/Function1;)Lpw3/f;", "kotlinx-serialization-core"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pw3.l */
/* loaded from: classes11.dex */
public final class C61523l {
    @NotNull
    /* renamed from: b */
    public static final InterfaceC61517f m192130b(@NotNull String serialName, @NotNull AbstractC61516e kind) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(kind, "kind");
        if (StringsKt.m130339n0(serialName)) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        return C66266p2.m207817a(serialName, kind);
    }

    @NotNull
    /* renamed from: c */
    public static final InterfaceC61517f m192131c(@NotNull String serialName, @NotNull InterfaceC61517f[] typeParameters, @NotNull Function1<? super C61512a, Unit> builderAction) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(typeParameters, "typeParameters");
        Intrinsics.checkNotNullParameter(builderAction, "builderAction");
        if (StringsKt.m130339n0(serialName)) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        C61512a c61512a = new C61512a(serialName);
        builderAction.invoke(c61512a);
        return new C61520i(serialName, AbstractC61525n.a.f244615a, c61512a.m192101f().size(), ArraysKt___ArraysKt.m123250c1(typeParameters), c61512a);
    }

    @NotNull
    /* renamed from: d */
    public static final InterfaceC61517f m192132d(@NotNull String serialName, @NotNull AbstractC61524m kind, @NotNull InterfaceC61517f[] typeParameters, @NotNull Function1<? super C61512a, Unit> builder) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(typeParameters, "typeParameters");
        Intrinsics.checkNotNullParameter(builder, "builder");
        if (StringsKt.m130339n0(serialName)) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        if (Intrinsics.m123810e(kind, AbstractC61525n.a.f244615a)) {
            throw new IllegalArgumentException("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
        }
        C61512a c61512a = new C61512a(serialName);
        builder.invoke(c61512a);
        return new C61520i(serialName, kind, c61512a.m192101f().size(), ArraysKt___ArraysKt.m123250c1(typeParameters), c61512a);
    }

    /* renamed from: e */
    public static /* synthetic */ InterfaceC61517f m192133e(String str, AbstractC61524m abstractC61524m, InterfaceC61517f[] interfaceC61517fArr, Function1 function1, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            function1 = new Function1() { // from class: pw3.k
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C61523l.m192134f((C61512a) obj2);
                }
            };
        }
        return m192132d(str, abstractC61524m, interfaceC61517fArr, function1);
    }

    /* renamed from: f */
    public static final Unit m192134f(C61512a c61512a) {
        Intrinsics.checkNotNullParameter(c61512a, "<this>");
        return Unit.f159932a;
    }
}
