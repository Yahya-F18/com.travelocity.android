package ma;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.InterfaceC46484l0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ExecutionContext.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J*\u0010\n\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0007*\u00020\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ7\u0010\u0010\u001a\u00028\u0000\"\u0004\b\u0000\u0010\f2\u0006\u0010\r\u001a\u00028\u00002\u0018\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00028\u00000\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0012\u001a\u00020\u00012\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lma/o;", "Lma/l0;", "left", "Lma/l0$b;", ModuleResponse.JSON_PROPERTY_ELEMENT, "<init>", "(Lma/l0;Lma/l0$b;)V", "E", "Lma/l0$c;", Element.JSON_PROPERTY_KEY, "b", "(Lma/l0$c;)Lma/l0$b;", "R", "initial", "Lkotlin/Function2;", "operation", "fold", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lma/l0$c;)Lma/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lma/l0;", "d", "Lma/l0$b;", "apollo-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ma.o */
/* loaded from: classes12.dex */
public final class C46489o implements InterfaceC46484l0 {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC46484l0 left;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC46484l0.b element;

    public C46489o(@NotNull InterfaceC46484l0 left, @NotNull InterfaceC46484l0.b element) {
        Intrinsics.checkNotNullParameter(left, "left");
        Intrinsics.checkNotNullParameter(element, "element");
        this.left = left;
        this.element = element;
    }

    @Override // ma.InterfaceC46484l0
    @NotNull
    /* renamed from: a */
    public InterfaceC46484l0 mo146419a(@NotNull InterfaceC46484l0.c<?> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (this.element.mo146420b(key) != null) {
            return this.left;
        }
        InterfaceC46484l0 interfaceC46484l0Mo146419a = this.left.mo146419a(key);
        return interfaceC46484l0Mo146419a == this.left ? this : interfaceC46484l0Mo146419a == C46472f0.f186483c ? this.element : new C46489o(interfaceC46484l0Mo146419a, this.element);
    }

    @Override // ma.InterfaceC46484l0
    /* renamed from: b */
    public <E extends InterfaceC46484l0.b> E mo146420b(@NotNull InterfaceC46484l0.c<E> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        while (true) {
            E e14 = (E) this.element.mo146420b(key);
            if (e14 != null) {
                return e14;
            }
            InterfaceC46484l0 interfaceC46484l0 = this.left;
            if (!(interfaceC46484l0 instanceof C46489o)) {
                return (E) interfaceC46484l0.mo146420b(key);
            }
            this = (C46489o) interfaceC46484l0;
        }
    }

    @Override // ma.InterfaceC46484l0
    public <R> R fold(R initial, @NotNull Function2<? super R, ? super InterfaceC46484l0.b, ? extends R> operation) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        return operation.invoke((Object) this.left.fold(initial, operation), this.element);
    }
}
