package p002a0;

import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import zv3.EnumC88742a;

/* compiled from: InteractionSource.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bR \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"La0/m;", "La0/l;", "<init>", "()V", "La0/i;", "interaction", "", "b", "(La0/i;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(La0/i;)Z", "Law3/d0;", "Law3/d0;", "d", "()Law3/d0;", "interactions", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: a0.m */
/* loaded from: classes.dex */
public final class C0017m implements InterfaceC0016l {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5595d0<InterfaceC0013i> interactions = C5609k0.m25715b(0, 16, EnumC88742a.f367005e, 1, null);

    @Override // p002a0.InterfaceC0016l
    /* renamed from: a */
    public boolean mo17a(@NotNull InterfaceC0013i interaction) {
        return mo15c().mo25601h(interaction);
    }

    @Override // p002a0.InterfaceC0016l
    /* renamed from: b */
    public Object mo18b(@NotNull InterfaceC0013i interfaceC0013i, @NotNull Continuation<? super Unit> continuation) {
        Object objEmit = mo15c().emit(interfaceC0013i, continuation);
        return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
    }

    @Override // p002a0.InterfaceC0014j
    @NotNull
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public InterfaceC5595d0<InterfaceC0013i> mo15c() {
        return this.interactions;
    }
}
