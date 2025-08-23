package p594s3;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.CancellationSignal;
import androidx.credentials.exceptions.ClearCredentialException;
import androidx.credentials.exceptions.GetCredentialException;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.C84106p;
import xv3.InterfaceC84098n;

/* compiled from: CredentialManager.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aJ \u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH\u0096@¢\u0006\u0004\b\u000b\u0010\fJE\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00120\u0011H&¢\u0006\u0004\b\u0014\u0010\u0015J?\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0014\u0010\u0013\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0012\u0004\u0012\u00020\u00170\u0011H&¢\u0006\u0004\b\u0018\u0010\u0019ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001bÀ\u0006\u0001"}, m122960d2 = {"Ls3/j;", "", "Landroid/content/Context;", "context", "Ls3/o0;", ReqResponseLog.KEY_REQUEST, "Ls3/p0;", "d", "(Landroid/content/Context;Ls3/o0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ls3/a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ls3/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/os/CancellationSignal;", "cancellationSignal", "Ljava/util/concurrent/Executor;", "executor", "Ls3/k;", "Landroidx/credentials/exceptions/GetCredentialException;", "callback", PhoneLaunchActivity.TAG, "(Landroid/content/Context;Ls3/o0;Landroid/os/CancellationSignal;Ljava/util/concurrent/Executor;Ls3/k;)V", "Ljava/lang/Void;", "Landroidx/credentials/exceptions/ClearCredentialException;", "e", "(Ls3/a;Landroid/os/CancellationSignal;Ljava/util/concurrent/Executor;Ls3/k;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "credentials_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SuppressLint({"ObsoleteSdkInt"})
@SourceDebugExtension
/* renamed from: s3.j */
/* loaded from: classes.dex */
public interface InterfaceC67142j {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f268789a;

    /* compiled from: CredentialManager.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Ls3/j$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Ls3/j;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;)Ls3/j;", "credentials_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: s3.j$a, reason: from kotlin metadata */
    public static final class Companion {

        /* renamed from: a */
        public static final /* synthetic */ Companion f268789a = new Companion();

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final InterfaceC67142j m210488a(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new C67146l(context);
        }
    }

    /* compiled from: CredentialManager.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, m122960d2 = {"<anonymous>", "", "it", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: s3.j$b */
    public static final class b extends Lambda implements Function1<Throwable, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CancellationSignal f268790d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(CancellationSignal cancellationSignal) {
            super(1);
            this.f268790d = cancellationSignal;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th4) {
            invoke2(th4);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Throwable th4) {
            this.f268790d.cancel();
        }
    }

    /* compiled from: CredentialManager.kt */
    @Metadata(m122959d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001J\u0019\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"s3/j$c", "Ls3/k;", "Ljava/lang/Void;", "Landroidx/credentials/exceptions/ClearCredentialException;", "result", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/Void;)V", "e", "b", "(Landroidx/credentials/exceptions/ClearCredentialException;)V", "credentials_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: s3.j$c */
    public static final class c implements InterfaceC67144k<Void, ClearCredentialException> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC84098n<Unit> f268791a;

        /* JADX WARN: Multi-variable type inference failed */
        public c(InterfaceC84098n<? super Unit> interfaceC84098n) {
            this.f268791a = interfaceC84098n;
        }

        @Override // p594s3.InterfaceC67144k
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo210489a(@NotNull ClearCredentialException e14) {
            Intrinsics.checkNotNullParameter(e14, "e");
            if (this.f268791a.mo106808a()) {
                InterfaceC84098n<Unit> interfaceC84098n = this.f268791a;
                Result.Companion companion = Result.INSTANCE;
                interfaceC84098n.resumeWith(Result.m122974b(ResultKt.m122983a(e14)));
            }
        }

        @Override // p594s3.InterfaceC67144k
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onResult(Void result) {
            if (this.f268791a.mo106808a()) {
                InterfaceC84098n<Unit> interfaceC84098n = this.f268791a;
                Result.Companion companion = Result.INSTANCE;
                interfaceC84098n.resumeWith(Result.m122974b(Unit.f159932a));
            }
        }
    }

    /* compiled from: CredentialManager.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, m122960d2 = {"<anonymous>", "", "it", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: s3.j$d */
    public static final class d extends Lambda implements Function1<Throwable, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CancellationSignal f268792d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(CancellationSignal cancellationSignal) {
            super(1);
            this.f268792d = cancellationSignal;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th4) {
            invoke2(th4);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Throwable th4) {
            this.f268792d.cancel();
        }
    }

    /* compiled from: CredentialManager.kt */
    @Metadata(m122959d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"s3/j$e", "Ls3/k;", "Ls3/p0;", "Landroidx/credentials/exceptions/GetCredentialException;", "result", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ls3/p0;)V", "e", "b", "(Landroidx/credentials/exceptions/GetCredentialException;)V", "credentials_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: s3.j$e */
    public static final class e implements InterfaceC67144k<C67155p0, GetCredentialException> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC84098n<C67155p0> f268793a;

        /* JADX WARN: Multi-variable type inference failed */
        public e(InterfaceC84098n<? super C67155p0> interfaceC84098n) {
            this.f268793a = interfaceC84098n;
        }

        @Override // p594s3.InterfaceC67144k
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo210489a(@NotNull GetCredentialException e14) {
            Intrinsics.checkNotNullParameter(e14, "e");
            if (this.f268793a.mo106808a()) {
                InterfaceC84098n<C67155p0> interfaceC84098n = this.f268793a;
                Result.Companion companion = Result.INSTANCE;
                interfaceC84098n.resumeWith(Result.m122974b(ResultKt.m122983a(e14)));
            }
        }

        @Override // p594s3.InterfaceC67144k
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onResult(@NotNull C67155p0 result) {
            Intrinsics.checkNotNullParameter(result, "result");
            if (this.f268793a.mo106808a()) {
                this.f268793a.resumeWith(Result.m122974b(result));
            }
        }
    }

    /* renamed from: a */
    static /* synthetic */ Object m210482a(InterfaceC67142j interfaceC67142j, Context context, C67153o0 c67153o0, Continuation<? super C67155p0> continuation) {
        C84106p c84106p = new C84106p(IntrinsicsKt__IntrinsicsJvmKt.m123666d(continuation), 1);
        c84106p.m264689B();
        CancellationSignal cancellationSignal = new CancellationSignal();
        c84106p.mo106807O(new d(cancellationSignal));
        interfaceC67142j.mo210487f(context, c67153o0, cancellationSignal, new ExecutorC67140i(), new e(c84106p));
        Object objM264711u = c84106p.m264711u();
        if (objM264711u == C23268a.m68194g()) {
            DebugProbesKt.c(continuation);
        }
        return objM264711u;
    }

    /* renamed from: b */
    static /* synthetic */ Object m210483b(InterfaceC67142j interfaceC67142j, C67124a c67124a, Continuation<? super Unit> continuation) {
        C84106p c84106p = new C84106p(IntrinsicsKt__IntrinsicsJvmKt.m123666d(continuation), 1);
        c84106p.m264689B();
        CancellationSignal cancellationSignal = new CancellationSignal();
        c84106p.mo106807O(new b(cancellationSignal));
        interfaceC67142j.mo210486e(c67124a, cancellationSignal, new ExecutorC67140i(), new c(c84106p));
        Object objM264711u = c84106p.m264711u();
        if (objM264711u == C23268a.m68194g()) {
            DebugProbesKt.c(continuation);
        }
        return objM264711u == C23268a.m68194g() ? objM264711u : Unit.f159932a;
    }

    /* renamed from: c */
    default Object m210484c(@NotNull C67124a c67124a, @NotNull Continuation<? super Unit> continuation) {
        return m210483b(this, c67124a, continuation);
    }

    /* renamed from: d */
    default Object m210485d(@NotNull Context context, @NotNull C67153o0 c67153o0, @NotNull Continuation<? super C67155p0> continuation) {
        return m210482a(this, context, c67153o0, continuation);
    }

    /* renamed from: e */
    void mo210486e(@NotNull C67124a request, CancellationSignal cancellationSignal, @NotNull Executor executor, @NotNull InterfaceC67144k<Void, ClearCredentialException> callback);

    /* renamed from: f */
    void mo210487f(@NotNull Context context, @NotNull C67153o0 request, CancellationSignal cancellationSignal, @NotNull Executor executor, @NotNull InterfaceC67144k<C67155p0, GetCredentialException> callback);
}
