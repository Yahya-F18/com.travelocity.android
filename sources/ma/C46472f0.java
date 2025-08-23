package ma;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46484l0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ExecutionContext.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\b\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0005*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ7\u0010\u000e\u001a\u00028\u0000\"\u0004\b\u0000\u0010\n2\u0006\u0010\u000b\u001a\u00028\u00002\u0018\u0010\r\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u0001H\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0013\u001a\u00020\u00012\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lma/f0;", "Lma/l0;", "<init>", "()V", "Lma/l0$b;", "E", "Lma/l0$c;", Element.JSON_PROPERTY_KEY, "b", "(Lma/l0$c;)Lma/l0$b;", "R", "initial", "Lkotlin/Function2;", "operation", "fold", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "context", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lma/l0;)Lma/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lma/l0$c;)Lma/l0;", "apollo-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ma.f0 */
/* loaded from: classes12.dex */
public final class C46472f0 implements InterfaceC46484l0 {

    /* renamed from: c */
    @NotNull
    public static final C46472f0 f186483c = new C46472f0();

    @Override // ma.InterfaceC46484l0
    @NotNull
    /* renamed from: a */
    public InterfaceC46484l0 mo146419a(@NotNull InterfaceC46484l0.c<?> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this;
    }

    @Override // ma.InterfaceC46484l0
    /* renamed from: b */
    public <E extends InterfaceC46484l0.b> E mo146420b(@NotNull InterfaceC46484l0.c<E> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return null;
    }

    @Override // ma.InterfaceC46484l0
    @NotNull
    /* renamed from: c */
    public InterfaceC46484l0 mo146421c(@NotNull InterfaceC46484l0 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context;
    }

    @Override // ma.InterfaceC46484l0
    public <R> R fold(R initial, @NotNull Function2<? super R, ? super InterfaceC46484l0.b, ? extends R> operation) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        return initial;
    }
}
