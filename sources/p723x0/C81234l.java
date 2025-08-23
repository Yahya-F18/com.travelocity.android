package p723x0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: Saver.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u001a~\u0010\r\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\f\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00012.\u0010\t\u001a*\u0012\u0004\u0012\u00020\u0004\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u0003¢\u0006\u0002\b\b2#\u0010\u000b\u001a\u001f\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0006\u0012\u0004\u0018\u00018\u00000\n¢\u0006\u0004\b\r\u0010\u000e\u001a\u001f\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00010\f\"\u0004\b\u0000\u0010\u000f¢\u0006\u0004\b\u0010\u0010\u0011\"\"\u0010\u0013\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0012¨\u0006\u0014"}, m122960d2 = {"Original", "", "Saveable", "Lkotlin/Function2;", "Lx0/m;", "Lkotlin/ParameterName;", "name", "value", "Lkotlin/ExtensionFunctionType;", "save", "Lkotlin/Function1;", "restore", "Lx0/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)Lx0/k;", "T", "b", "()Lx0/k;", "Lx0/k;", "AutoSaver", "runtime-saveable_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: x0.l */
/* loaded from: classes.dex */
public final class C81234l {

    /* renamed from: a */
    @NotNull
    public static final InterfaceC81233k<Object, Object> f335423a = m256829a(a.f335424d, b.f335425d);

    /* JADX INFO: Add missing generic type declarations: [Saveable, Original] */
    /* compiled from: Saver.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0001J\u001d\u0010\u0004\u001a\u0004\u0018\u00018\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\u0006\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0003\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"x0/l$c", "Lx0/k;", "Lx0/m;", "value", "save", "(Lx0/m;Ljava/lang/Object;)Ljava/lang/Object;", "restore", "(Ljava/lang/Object;)Ljava/lang/Object;", "runtime-saveable_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: x0.l$c */
    public static final class c<Original, Saveable> implements InterfaceC81233k<Original, Saveable> {

        /* renamed from: a */
        public final /* synthetic */ Function2<InterfaceC81235m, Original, Saveable> f335426a;

        /* renamed from: b */
        public final /* synthetic */ Function1<Saveable, Original> f335427b;

        /* JADX WARN: Multi-variable type inference failed */
        public c(Function2<? super InterfaceC81235m, ? super Original, ? extends Saveable> function2, Function1<? super Saveable, ? extends Original> function1) {
            this.f335426a = function2;
            this.f335427b = function1;
        }

        @Override // p723x0.InterfaceC81233k
        public Original restore(@NotNull Saveable value) {
            return this.f335427b.invoke(value);
        }

        @Override // p723x0.InterfaceC81233k
        public Saveable save(@NotNull InterfaceC81235m interfaceC81235m, Original original) {
            return this.f335426a.invoke(interfaceC81235m, original);
        }
    }

    @NotNull
    /* renamed from: a */
    public static final <Original, Saveable> InterfaceC81233k<Original, Saveable> m256829a(@NotNull Function2<? super InterfaceC81235m, ? super Original, ? extends Saveable> function2, @NotNull Function1<? super Saveable, ? extends Original> function1) {
        return new c(function2, function1);
    }

    @NotNull
    /* renamed from: b */
    public static final <T> InterfaceC81233k<T, Object> m256830b() {
        InterfaceC81233k<T, Object> interfaceC81233k = (InterfaceC81233k<T, Object>) f335423a;
        Intrinsics.m123813h(interfaceC81233k, "null cannot be cast to non-null type androidx.compose.runtime.saveable.Saver<T of androidx.compose.runtime.saveable.SaverKt.autoSaver, kotlin.Any>");
        return interfaceC81233k;
    }

    /* compiled from: Saver.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m122960d2 = {"<anonymous>", "", "it", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: x0.l$b */
    public static final class b extends Lambda implements Function1<Object, Object> {

        /* renamed from: d */
        public static final b f335425d = new b();

        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(@NotNull Object obj) {
            return obj;
        }
    }

    /* compiled from: Saver.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lx0/m;", "", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx0/m;Ljava/lang/Object;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: x0.l$a */
    public static final class a extends Lambda implements Function2<InterfaceC81235m, Object, Object> {

        /* renamed from: d */
        public static final a f335424d = new a();

        public a() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull InterfaceC81235m interfaceC81235m, Object obj) {
            return obj;
        }
    }
}
