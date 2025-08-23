package kotlin;

import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmInline;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: Composer.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087@\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006JI\u0010\u000f\u001a\u00020\f\"\u0004\b\u0001\u0010\u00072\u0006\u0010\b\u001a\u00028\u00012,\u0010\u000e\u001a(\u0012\u0004\u0012\u00028\u0000\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\f0\t¢\u0006\u0002\b\r¢\u0006\u0004\b\u000f\u0010\u0010JI\u0010\u0011\u001a\u00020\f\"\u0004\b\u0001\u0010\u00072\u0006\u0010\b\u001a\u00028\u00012,\u0010\u000e\u001a(\u0012\u0004\u0012\u00028\u0000\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\f0\t¢\u0006\u0002\b\r¢\u0006\u0004\b\u0011\u0010\u0010J&\u0010\u0013\u001a\u00020\f2\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\f0\u0012¢\u0006\u0002\b\r¢\u0006\u0004\b\u0013\u0010\u0014\u0088\u0001\u0004\u0092\u0001\u00020\u0003¨\u0006\u0015"}, m122960d2 = {"Ln0/i3;", "T", "", "Landroidx/compose/runtime/a;", "composer", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/runtime/a;)Landroidx/compose/runtime/a;", "V", "value", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "", "Lkotlin/ExtensionFunctionType;", "block", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/runtime/a;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "d", "Lkotlin/Function1;", "b", "(Landroidx/compose/runtime/a;Lkotlin/jvm/functions/Function1;)V", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@JvmInline
/* renamed from: n0.i3 */
/* loaded from: classes.dex */
public final class C53451i3<T> {

    /* compiled from: Composer.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000*\u00028\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;Lkotlin/Unit;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: n0.i3$a */
    public static final class a extends Lambda implements Function2<T, Unit, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<T, Unit> f214167d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function1<? super T, Unit> function1) {
            super(2);
            this.f214167d = function1;
        }

        /* renamed from: a */
        public final void m167459a(T t14, @NotNull Unit unit) {
            this.f214167d.invoke(t14);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Object obj, Unit unit) {
            m167459a(obj, unit);
            return Unit.f159932a;
        }
    }

    /* renamed from: b */
    public static final void m167456b(InterfaceC3048a interfaceC3048a, @NotNull Function1<? super T, Unit> function1) {
        if (interfaceC3048a.mo12169B()) {
            interfaceC3048a.mo12235g(Unit.f159932a, new a(function1));
        }
    }

    /* renamed from: c */
    public static final <V> void m167457c(InterfaceC3048a interfaceC3048a, V v14, @NotNull Function2<? super T, ? super V, Unit> function2) {
        if (interfaceC3048a.mo12169B() || !Intrinsics.m123810e(interfaceC3048a.mo12199O(), v14)) {
            interfaceC3048a.mo12187I(v14);
            interfaceC3048a.mo12235g(v14, function2);
        }
    }

    /* renamed from: d */
    public static final <V> void m167458d(InterfaceC3048a interfaceC3048a, V v14, @NotNull Function2<? super T, ? super V, Unit> function2) {
        boolean zMo12169B = interfaceC3048a.mo12169B();
        if (zMo12169B || !Intrinsics.m123810e(interfaceC3048a.mo12199O(), v14)) {
            interfaceC3048a.mo12187I(v14);
            if (zMo12169B) {
                return;
            }
            interfaceC3048a.mo12235g(v14, function2);
        }
    }

    @NotNull
    /* renamed from: a */
    public static <T> InterfaceC3048a m167455a(@NotNull InterfaceC3048a interfaceC3048a) {
        return interfaceC3048a;
    }
}
