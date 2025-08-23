package p760y0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: Snapshot.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0001\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\r\u001a\u00020\f2\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ;\u0010\u0010\u001a\u00020\u00012\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\b2\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\nH\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\fH\u0010¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\fH\u0010¢\u0006\u0004\b\u0018\u0010\u0017J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001c\u0010\u0013¨\u0006\u001d"}, m122960d2 = {"Ly0/a;", "Ly0/c;", "", "id", "Ly0/n;", "invalid", "<init>", "(ILy0/n;)V", "Lkotlin/Function1;", "", "", "readObserver", "Ly0/k;", "x", "(Lkotlin/jvm/functions/Function1;)Ly0/k;", "writeObserver", "Q", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ly0/c;", "o", "()V", "snapshot", "", "U", "(Ly0/k;)Ljava/lang/Void;", "T", "Ly0/l;", "C", "()Ly0/l;", "d", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: y0.a */
/* loaded from: classes.dex */
public final class C84434a extends C84438c {

    /* compiled from: Snapshot.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "state", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: y0.a$a */
    public static final class a extends Lambda implements Function1<Object, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<Function1<Object, Unit>> f347973d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(List<? extends Function1<Object, Unit>> list) {
            super(1);
            this.f347973d = list;
        }

        /* renamed from: a */
        public final void m265683a(@NotNull Object obj) {
            List<Function1<Object, Unit>> list = this.f347973d;
            int size = list.size();
            for (int i14 = 0; i14 < size; i14++) {
                list.get(i14).invoke(obj);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            m265683a(obj);
            return Unit.f159932a;
        }
    }

    /* compiled from: Snapshot.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ly0/n;", "invalid", "Ly0/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ly0/n;)Ly0/c;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: y0.a$b */
    public static final class b extends Lambda implements Function1<C84459n, C84438c> {

        /* renamed from: d */
        public final /* synthetic */ Function1<Object, Unit> f347974d;

        /* renamed from: e */
        public final /* synthetic */ Function1<Object, Unit> f347975e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Function1<Object, Unit> function1, Function1<Object, Unit> function12) {
            super(1);
            this.f347974d = function1;
            this.f347975e = function12;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C84438c invoke(@NotNull C84459n c84459n) {
            int i14;
            synchronized (C84461p.m265821I()) {
                i14 = C84461p.f348063e;
                C84461p.f348063e = i14 + 1;
            }
            return new C84438c(i14, c84459n, this.f347974d, this.f347975e);
        }
    }

    /* compiled from: Snapshot.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ly0/n;", "invalid", "Ly0/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ly0/n;)Ly0/h;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: y0.a$c */
    public static final class c extends Lambda implements Function1<C84459n, C84448h> {

        /* renamed from: d */
        public final /* synthetic */ Function1<Object, Unit> f347976d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Function1<Object, Unit> function1) {
            super(1);
            this.f347976d = function1;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C84448h invoke(@NotNull C84459n c84459n) {
            int i14;
            synchronized (C84461p.m265821I()) {
                i14 = C84461p.f348063e;
                C84461p.f348063e = i14 + 1;
            }
            return new C84448h(i14, c84459n, this.f347976d);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C84434a(int i14, @NotNull C84459n c84459n) {
        Function1 aVar;
        synchronized (C84461p.m265821I()) {
            List list = C84461p.f348067i;
            aVar = (Function1) CollectionsKt.m123326c1(list);
            aVar = aVar == null ? new a(list) : aVar;
        }
        super(i14, c84459n, null, aVar);
    }

    @Override // p760y0.C84438c
    @NotNull
    /* renamed from: C */
    public AbstractC84456l mo265674C() {
        throw new IllegalStateException("Cannot apply the global snapshot directly. Call Snapshot.advanceGlobalSnapshot");
    }

    @Override // p760y0.C84438c
    @NotNull
    /* renamed from: Q */
    public C84438c mo265675Q(Function1<Object, Unit> readObserver, Function1<Object, Unit> writeObserver) {
        return (C84438c) C84461p.m265842b0(new b(readObserver, writeObserver));
    }

    @Override // p760y0.C84438c, p760y0.AbstractC84454k
    @NotNull
    /* renamed from: T, reason: merged with bridge method [inline-methods] */
    public Void mo265679m(@NotNull AbstractC84454k snapshot) {
        C84470y.m265925b();
        throw new KotlinNothingValueException();
    }

    @Override // p760y0.C84438c, p760y0.AbstractC84454k
    @NotNull
    /* renamed from: U, reason: merged with bridge method [inline-methods] */
    public Void mo265680n(@NotNull AbstractC84454k snapshot) {
        C84470y.m265925b();
        throw new KotlinNothingValueException();
    }

    @Override // p760y0.C84438c, p760y0.AbstractC84454k
    /* renamed from: d */
    public void mo265678d() {
        synchronized (C84461p.m265821I()) {
            m265756q();
            Unit unit = Unit.f159932a;
        }
    }

    @Override // p760y0.C84438c, p760y0.AbstractC84454k
    /* renamed from: o */
    public void mo265681o() {
        C84461p.m265814B();
    }

    @Override // p760y0.C84438c, p760y0.AbstractC84454k
    @NotNull
    /* renamed from: x */
    public AbstractC84454k mo265682x(Function1<Object, Unit> readObserver) {
        return C84461p.m265842b0(new c(readObserver));
    }
}
