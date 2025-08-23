package ma;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46484l0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ExecutionContext.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\bf\u0018\u0000 \u00112\u00020\u0001:\u0003\u000f\u0006\u0011J*\u0010\u0006\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H¦\u0002¢\u0006\u0004\b\u0006\u0010\u0007J7\u0010\f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\b2\u0006\u0010\t\u001a\u00028\u00002\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\nH&¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0011\u001a\u00020\u00002\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H&¢\u0006\u0004\b\u0011\u0010\u0012ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0013À\u0006\u0001"}, m122960d2 = {"Lma/l0;", "", "Lma/l0$b;", "E", "Lma/l0$c;", Element.JSON_PROPERTY_KEY, "b", "(Lma/l0$c;)Lma/l0$b;", "R", "initial", "Lkotlin/Function2;", "operation", "fold", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "context", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lma/l0;)Lma/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lma/l0$c;)Lma/l0;", "apollo-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ma.l0 */
/* loaded from: classes12.dex */
public interface InterfaceC46484l0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f186508a;

    /* renamed from: b */
    @JvmField
    @NotNull
    public static final InterfaceC46484l0 f186507b = C46472f0.f186483c;

    /* compiled from: ExecutionContext.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0001¨\u0006\u0007"}, m122960d2 = {"Lma/l0$a;", "", "<init>", "()V", "Lma/l0;", "Empty", "Lma/l0;", "apollo-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ma.l0$a, reason: from kotlin metadata */
    public static final class Companion {

        /* renamed from: a */
        public static final /* synthetic */ Companion f186508a = new Companion();
    }

    /* compiled from: ExecutionContext.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J*\u0010\u0005\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0002*\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J7\u0010\u000b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00072\u0006\u0010\b\u001a\u00028\u00002\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00028\u00000\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\r\u001a\u00020\u00012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0018\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00038&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0011À\u0006\u0001"}, m122960d2 = {"Lma/l0$b;", "Lma/l0;", "E", "Lma/l0$c;", Element.JSON_PROPERTY_KEY, "b", "(Lma/l0$c;)Lma/l0$b;", "R", "initial", "Lkotlin/Function2;", "operation", "fold", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lma/l0$c;)Lma/l0;", "getKey", "()Lma/l0$c;", "apollo-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ma.l0$b */
    public interface b extends InterfaceC46484l0 {
        @Override // ma.InterfaceC46484l0
        @NotNull
        /* renamed from: a */
        default InterfaceC46484l0 mo146419a(@NotNull c<?> key) {
            Intrinsics.checkNotNullParameter(key, "key");
            return Intrinsics.m123810e(getKey(), key) ? C46472f0.f186483c : this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // ma.InterfaceC46484l0
        /* renamed from: b */
        default <E extends b> E mo146420b(@NotNull c<E> key) {
            Intrinsics.checkNotNullParameter(key, "key");
            if (!Intrinsics.m123810e(getKey(), key)) {
                return null;
            }
            Intrinsics.m123813h(this, "null cannot be cast to non-null type E of com.apollographql.apollo.api.ExecutionContext.Element.get");
            return this;
        }

        @Override // ma.InterfaceC46484l0
        default <R> R fold(R initial, @NotNull Function2<? super R, ? super b, ? extends R> operation) {
            Intrinsics.checkNotNullParameter(operation, "operation");
            return operation.invoke(initial, this);
        }

        @NotNull
        c<?> getKey();
    }

    /* compiled from: ExecutionContext.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\bf\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, m122960d2 = {"Lma/l0$c;", "Lma/l0$b;", "E", "", "apollo-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ma.l0$c */
    public interface c<E extends b> {
    }

    /* renamed from: e */
    static InterfaceC46484l0 m146442e(InterfaceC46484l0 acc, b element) {
        Intrinsics.checkNotNullParameter(acc, "acc");
        Intrinsics.checkNotNullParameter(element, "element");
        InterfaceC46484l0 interfaceC46484l0Mo146419a = acc.mo146419a(element.getKey());
        return interfaceC46484l0Mo146419a == C46472f0.f186483c ? element : new C46489o(interfaceC46484l0Mo146419a, element);
    }

    @NotNull
    /* renamed from: a */
    InterfaceC46484l0 mo146419a(@NotNull c<?> key);

    /* renamed from: b */
    <E extends b> E mo146420b(@NotNull c<E> key);

    @NotNull
    /* renamed from: c */
    default InterfaceC46484l0 mo146421c(@NotNull InterfaceC46484l0 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context == C46472f0.f186483c ? this : (InterfaceC46484l0) context.fold(this, new Function2() { // from class: ma.k0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return InterfaceC46484l0.m146442e((InterfaceC46484l0) obj, (InterfaceC46484l0.b) obj2);
            }
        });
    }

    <R> R fold(R initial, @NotNull Function2<? super R, ? super b, ? extends R> operation);
}
