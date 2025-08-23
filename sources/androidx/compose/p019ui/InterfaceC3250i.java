package androidx.compose.p019ui;

import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* compiled from: MotionDurationScale.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bg\u0018\u0000 \n2\u00020\u0001:\u0001\u000bR\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0018\u0010\t\u001a\u0006\u0012\u0002\b\u00030\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, m122960d2 = {"Landroidx/compose/ui/i;", "Lkotlin/coroutines/CoroutineContext$Element;", "", "c0", "()F", "scaleFactor", "Lkotlin/coroutines/CoroutineContext$Key;", "getKey", "()Lkotlin/coroutines/CoroutineContext$Key;", Element.JSON_PROPERTY_KEY, "b0", "b", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.i */
/* loaded from: classes.dex */
public interface InterfaceC3250i extends CoroutineContext.Element {

    /* renamed from: b0, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f18358d;

    /* compiled from: MotionDurationScale.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.i$a */
    public static final class a {
        /* renamed from: a */
        public static <R> R m13770a(@NotNull InterfaceC3250i interfaceC3250i, R r14, @NotNull Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
            return (R) CoroutineContext.Element.DefaultImpls.m123657a(interfaceC3250i, r14, function2);
        }

        /* renamed from: b */
        public static <E extends CoroutineContext.Element> E m13771b(@NotNull InterfaceC3250i interfaceC3250i, @NotNull CoroutineContext.Key<E> key) {
            return (E) CoroutineContext.Element.DefaultImpls.m123658b(interfaceC3250i, key);
        }

        @NotNull
        /* renamed from: c */
        public static CoroutineContext m13772c(@NotNull InterfaceC3250i interfaceC3250i, @NotNull CoroutineContext.Key<?> key) {
            return CoroutineContext.Element.DefaultImpls.m123659c(interfaceC3250i, key);
        }

        @NotNull
        /* renamed from: d */
        public static CoroutineContext m13773d(@NotNull InterfaceC3250i interfaceC3250i, @NotNull CoroutineContext coroutineContext) {
            return CoroutineContext.Element.DefaultImpls.m123660d(interfaceC3250i, coroutineContext);
        }
    }

    /* compiled from: MotionDurationScale.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Landroidx/compose/ui/i$b;", "Lkotlin/coroutines/CoroutineContext$Key;", "Landroidx/compose/ui/i;", "<init>", "()V", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.i$b, reason: from kotlin metadata */
    public static final class Companion implements CoroutineContext.Key<InterfaceC3250i> {

        /* renamed from: d */
        public static final /* synthetic */ Companion f18358d = new Companion();
    }

    /* renamed from: c0 */
    float mo6711c0();

    @Override // kotlin.coroutines.CoroutineContext.Element
    @NotNull
    default CoroutineContext.Key<?> getKey() {
        return INSTANCE;
    }
}
