package p507p7;

import com.google.common.util.concurrent.InterfaceFutureC19207o;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p462o2.C56829c;
import xv3.InterfaceC84131v0;

/* compiled from: CoroutineAdapter.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a1\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"T", "Lxv3/v0;", "", "tag", "Lcom/google/common/util/concurrent/o;", "b", "(Lxv3/v0;Ljava/lang/Object;)Lcom/google/common/util/concurrent/o;", "ads-adservices-java_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: p7.b */
/* loaded from: classes12.dex */
public final class C59668b {

    /* compiled from: CoroutineAdapter.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\n¢\u0006\u0002\b\u0005"}, m122960d2 = {"<anonymous>", "", "T", "it", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: p7.b$a */
    public static final class a extends Lambda implements Function1<Throwable, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C56829c.a<T> f237035d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC84131v0<T> f237036e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(C56829c.a<T> aVar, InterfaceC84131v0<? extends T> interfaceC84131v0) {
            super(1);
            this.f237035d = aVar;
            this.f237036e = interfaceC84131v0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th4) {
            invoke2(th4);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Throwable th4) {
            if (th4 == null) {
                this.f237035d.m177249b(this.f237036e.mo264748g());
            } else if (th4 instanceof CancellationException) {
                this.f237035d.m177250c();
            } else {
                this.f237035d.m177252e(th4);
            }
        }
    }

    @NotNull
    /* renamed from: b */
    public static final <T> InterfaceFutureC19207o<T> m186586b(@NotNull final InterfaceC84131v0<? extends T> interfaceC84131v0, final Object obj) {
        Intrinsics.checkNotNullParameter(interfaceC84131v0, "<this>");
        InterfaceFutureC19207o<T> interfaceFutureC19207oM177247a = C56829c.m177247a(new C56829c.c() { // from class: p7.a
            @Override // p462o2.C56829c.c
            /* renamed from: a */
            public final Object mo65561a(C56829c.a aVar) {
                return C59668b.m186588d(interfaceC84131v0, obj, aVar);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceFutureC19207oM177247a, "getFuture { completer ->…        }\n    }\n    tag\n}");
        return interfaceFutureC19207oM177247a;
    }

    /* renamed from: c */
    public static /* synthetic */ InterfaceFutureC19207o m186587c(InterfaceC84131v0 interfaceC84131v0, Object obj, int i14, Object obj2) {
        if ((i14 & 1) != 0) {
            obj = "Deferred.asListenableFuture";
        }
        return m186586b(interfaceC84131v0, obj);
    }

    /* renamed from: d */
    public static final Object m186588d(InterfaceC84131v0 this_asListenableFuture, Object obj, C56829c.a completer) {
        Intrinsics.checkNotNullParameter(this_asListenableFuture, "$this_asListenableFuture");
        Intrinsics.checkNotNullParameter(completer, "completer");
        this_asListenableFuture.mo264438x(new a(completer, this_asListenableFuture));
        return obj;
    }
}
