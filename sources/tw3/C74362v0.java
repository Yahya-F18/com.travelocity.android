package tw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import pw3.AbstractC61515d;
import pw3.AbstractC61516e;
import pw3.AbstractC61524m;
import pw3.AbstractC61525n;
import pw3.C61513b;
import pw3.InterfaceC61517f;
import sw3.AbstractC70099b;
import uw3.AbstractC76757e;

/* compiled from: WriteMode.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\b\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lsw3/b;", "Lpw3/f;", "desc", "Ltw3/u0;", "b", "(Lsw3/b;Lpw3/f;)Ltw3/u0;", "Luw3/e;", "module", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lpw3/f;Luw3/e;)Lpw3/f;", "kotlinx-serialization-json"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: tw3.v0 */
/* loaded from: classes11.dex */
public final class C74362v0 {
    @NotNull
    /* renamed from: a */
    public static final InterfaceC61517f m234322a(@NotNull InterfaceC61517f interfaceC61517f, @NotNull AbstractC76757e module) {
        InterfaceC61517f interfaceC61517fM234322a;
        Intrinsics.checkNotNullParameter(interfaceC61517f, "<this>");
        Intrinsics.checkNotNullParameter(module, "module");
        if (!Intrinsics.m123810e(interfaceC61517f.getKind(), AbstractC61524m.a.f244613a)) {
            return interfaceC61517f.getIsInline() ? m234322a(interfaceC61517f.mo192109d(0), module) : interfaceC61517f;
        }
        InterfaceC61517f interfaceC61517fM192105b = C61513b.m192105b(module, interfaceC61517f);
        return (interfaceC61517fM192105b == null || (interfaceC61517fM234322a = m234322a(interfaceC61517fM192105b, module)) == null) ? interfaceC61517f : interfaceC61517fM234322a;
    }

    @NotNull
    /* renamed from: b */
    public static final EnumC74360u0 m234323b(@NotNull AbstractC70099b abstractC70099b, @NotNull InterfaceC61517f desc) {
        Intrinsics.checkNotNullParameter(abstractC70099b, "<this>");
        Intrinsics.checkNotNullParameter(desc, "desc");
        AbstractC61524m kind = desc.getKind();
        if (kind instanceof AbstractC61515d) {
            return EnumC74360u0.f300360i;
        }
        if (Intrinsics.m123810e(kind, AbstractC61525n.b.f244616a)) {
            return EnumC74360u0.f300358g;
        }
        if (!Intrinsics.m123810e(kind, AbstractC61525n.c.f244617a)) {
            return EnumC74360u0.f300357f;
        }
        InterfaceC61517f interfaceC61517fM234322a = m234322a(desc.mo192109d(0), abstractC70099b.getSerializersModule());
        AbstractC61524m kind2 = interfaceC61517fM234322a.getKind();
        if ((kind2 instanceof AbstractC61516e) || Intrinsics.m123810e(kind2, AbstractC61524m.b.f244614a)) {
            return EnumC74360u0.f300359h;
        }
        if (abstractC70099b.getConfiguration().getAllowStructuredMapKeys()) {
            return EnumC74360u0.f300358g;
        }
        throw C74357t.m234292d(interfaceC61517fM234322a);
    }
}
