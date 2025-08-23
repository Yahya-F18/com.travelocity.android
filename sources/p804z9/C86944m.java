package p804z9;

import androidx.compose.runtime.InterfaceC3048a;
import ba.C6262e;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p341ja.C36309b;
import p341ja.C36310c;

/* compiled from: LottieDynamicProperties.kt */
@Metadata(m122959d1 = {"\u00001\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0004*\u0001\u0012\u001a+\u0010\u0004\u001a\u00020\u00032\u001a\u0010\u0002\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000\"\u0006\u0012\u0002\b\u00030\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a?\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u00062\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\b\u001a\u00028\u00002\u0012\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\u0000\"\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a@\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012\"\u0004\b\u0000\u0010\u0006*#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00028\u00000\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"", "Lz9/n;", "properties", "Lz9/l;", "b", "([Lz9/n;Landroidx/compose/runtime/a;I)Lz9/l;", "T", "property", "value", "", "keyPath", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/Object;Ljava/lang/Object;[Ljava/lang/String;Landroidx/compose/runtime/a;I)Lz9/n;", "Lkotlin/Function1;", "Lja/b;", "Lkotlin/ParameterName;", "name", "frameInfo", "z9/m$a", "d", "(Lkotlin/jvm/functions/Function1;)Lz9/m$a;", "lottie-compose_release"}, m122961k = 2, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: z9.m */
/* loaded from: classes12.dex */
public final class C86944m {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: LottieDynamicProperties.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001d\u0010\u0004\u001a\u00028\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"z9/m$a", "Lja/c;", "Lja/b;", "frameInfo", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lja/b;)Ljava/lang/Object;", "lottie-compose_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: z9.m$a */
    public static final class a<T> extends C36310c<T> {

        /* renamed from: d */
        public final /* synthetic */ Function1<C36309b<T>, T> f359105d;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Function1<? super C36309b<T>, ? extends T> function1) {
            this.f359105d = function1;
        }

        @Override // p341ja.C36310c
        /* renamed from: a */
        public T mo108601a(@NotNull C36309b<T> frameInfo) {
            Intrinsics.checkNotNullParameter(frameInfo, "frameInfo");
            return this.f359105d.invoke(frameInfo);
        }
    }

    @NotNull
    /* renamed from: b */
    public static final C86943l m272887b(@NotNull C86945n<?>[] properties, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(properties, "properties");
        interfaceC3048a.mo12197N(34467846);
        Integer numValueOf = Integer.valueOf(Arrays.hashCode(properties));
        interfaceC3048a.mo12197N(-3686930);
        boolean zMo12268t = interfaceC3048a.mo12268t(numValueOf);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new C86943l(ArraysKt___ArraysKt.m123250c1(properties));
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12221Z();
        C86943l c86943l = (C86943l) objMo12199O;
        interfaceC3048a.mo12221Z();
        return c86943l;
    }

    @NotNull
    /* renamed from: c */
    public static final <T> C86945n<T> m272888c(T t14, T t15, @NotNull String[] keyPath, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(keyPath, "keyPath");
        interfaceC3048a.mo12197N(1613443783);
        interfaceC3048a.mo12197N(-3686930);
        boolean zMo12268t = interfaceC3048a.mo12268t(keyPath);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new C6262e((String[]) Arrays.copyOf(keyPath, keyPath.length));
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12221Z();
        C6262e c6262e = (C6262e) objMo12199O;
        interfaceC3048a.mo12197N(-3686095);
        boolean zMo12268t2 = interfaceC3048a.mo12268t(c6262e) | interfaceC3048a.mo12268t(t14) | interfaceC3048a.mo12268t(t15);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new C86945n(t14, c6262e, t15);
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12221Z();
        C86945n<T> c86945n = (C86945n) objMo12199O2;
        interfaceC3048a.mo12221Z();
        return c86945n;
    }

    /* renamed from: d */
    public static final <T> a m272889d(Function1<? super C36309b<T>, ? extends T> function1) {
        return new a(function1);
    }
}
