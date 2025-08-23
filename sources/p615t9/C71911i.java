package p615t9;

import androidx.view.AbstractC4126q;
import androidx.view.InterfaceC4096h;
import androidx.view.InterfaceC4147w;
import androidx.view.InterfaceC4149x;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.InterfaceC84098n;

/* compiled from: Lifecycles.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0017\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0081@ø\u0001\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001b\u0010\u0006\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\b"}, m122960d2 = {"Landroidx/lifecycle/q;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/lifecycle/q;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/lifecycle/w;", "observer", "b", "(Landroidx/lifecycle/q;Landroidx/lifecycle/w;)V", "coil-base_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@JvmName
@SourceDebugExtension
/* renamed from: t9.i */
/* loaded from: classes12.dex */
public final class C71911i {

    /* compiled from: Lifecycles.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "coil.util.-Lifecycles", m123675f = "Lifecycles.kt", m123676l = {44}, m123677m = "awaitStarted")
    /* renamed from: t9.i$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public Object f288311d;

        /* renamed from: e */
        public Object f288312e;

        /* renamed from: f */
        public /* synthetic */ Object f288313f;

        /* renamed from: g */
        public int f288314g;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f288313f = obj;
            this.f288314g |= Integer.MIN_VALUE;
            return C71911i.m224449a(null, this);
        }
    }

    /* compiled from: Lifecycles.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"t9/i$b", "Landroidx/lifecycle/h;", "Landroidx/lifecycle/x;", "owner", "", "onStart", "(Landroidx/lifecycle/x;)V", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: t9.i$b */
    public static final class b implements InterfaceC4096h {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC84098n<Unit> f288315d;

        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC84098n<? super Unit> interfaceC84098n) {
            this.f288315d = interfaceC84098n;
        }

        @Override // androidx.view.InterfaceC4096h
        public void onStart(@NotNull InterfaceC4149x owner) {
            InterfaceC84098n<Unit> interfaceC84098n = this.f288315d;
            Result.Companion companion = Result.INSTANCE;
            interfaceC84098n.resumeWith(Result.m122974b(Unit.f159932a));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r3v1, types: [T, java.lang.Object, t9.i$b] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m224449a(@org.jetbrains.annotations.NotNull androidx.view.AbstractC4126q r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r7) throws java.lang.Throwable {
        /*
            boolean r0 = r7 instanceof p615t9.C71911i.a
            if (r0 == 0) goto L13
            r0 = r7
            t9.i$a r0 = (p615t9.C71911i.a) r0
            int r1 = r0.f288314g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f288314g = r1
            goto L18
        L13:
            t9.i$a r0 = new t9.i$a
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f288313f
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f288314g
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r6 = r0.f288312e
            kotlin.jvm.internal.Ref$ObjectRef r6 = (kotlin.jvm.internal.Ref.ObjectRef) r6
            java.lang.Object r0 = r0.f288311d
            androidx.lifecycle.q r0 = (androidx.view.AbstractC4126q) r0
            kotlin.ResultKt.m122984b(r7)     // Catch: java.lang.Throwable -> L31
            goto L8c
        L31:
            r7 = move-exception
            goto L98
        L33:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3b:
            kotlin.ResultKt.m122984b(r7)
            androidx.lifecycle.q$b r7 = r6.getState()
            androidx.lifecycle.q$b r2 = androidx.view.AbstractC4126q.b.STARTED
            boolean r7 = r7.m18755b(r2)
            if (r7 == 0) goto L4d
            kotlin.Unit r6 = kotlin.Unit.f159932a
            return r6
        L4d:
            kotlin.jvm.internal.Ref$ObjectRef r7 = new kotlin.jvm.internal.Ref$ObjectRef
            r7.<init>()
            r0.f288311d = r6     // Catch: java.lang.Throwable -> L81
            r0.f288312e = r7     // Catch: java.lang.Throwable -> L81
            r0.f288314g = r3     // Catch: java.lang.Throwable -> L81
            xv3.p r2 = new xv3.p     // Catch: java.lang.Throwable -> L81
            kotlin.coroutines.Continuation r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.m123666d(r0)     // Catch: java.lang.Throwable -> L81
            r2.<init>(r4, r3)     // Catch: java.lang.Throwable -> L81
            r2.m264689B()     // Catch: java.lang.Throwable -> L81
            t9.i$b r3 = new t9.i$b     // Catch: java.lang.Throwable -> L81
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L81
            r7.f160328d = r3     // Catch: java.lang.Throwable -> L81
            kotlin.jvm.internal.Intrinsics.m123812g(r3)     // Catch: java.lang.Throwable -> L81
            androidx.lifecycle.w r3 = (androidx.view.InterfaceC4147w) r3     // Catch: java.lang.Throwable -> L81
            r6.mo18743a(r3)     // Catch: java.lang.Throwable -> L81
            java.lang.Object r2 = r2.m264711u()     // Catch: java.lang.Throwable -> L81
            java.lang.Object r3 = du3.C23268a.m68194g()     // Catch: java.lang.Throwable -> L81
            if (r2 != r3) goto L87
            kotlin.coroutines.jvm.internal.DebugProbesKt.c(r0)     // Catch: java.lang.Throwable -> L81
            goto L87
        L81:
            r0 = move-exception
            r5 = r0
            r0 = r6
            r6 = r7
            r7 = r5
            goto L98
        L87:
            if (r2 != r1) goto L8a
            return r1
        L8a:
            r0 = r6
            r6 = r7
        L8c:
            T r6 = r6.f160328d
            androidx.lifecycle.w r6 = (androidx.view.InterfaceC4147w) r6
            if (r6 == 0) goto L95
            r0.mo18746d(r6)
        L95:
            kotlin.Unit r6 = kotlin.Unit.f159932a
            return r6
        L98:
            T r6 = r6.f160328d
            androidx.lifecycle.w r6 = (androidx.view.InterfaceC4147w) r6
            if (r6 == 0) goto La1
            r0.mo18746d(r6)
        La1:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p615t9.C71911i.m224449a(androidx.lifecycle.q, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: b */
    public static final void m224450b(@NotNull AbstractC4126q abstractC4126q, @NotNull InterfaceC4147w interfaceC4147w) {
        abstractC4126q.mo18746d(interfaceC4147w);
        abstractC4126q.mo18743a(interfaceC4147w);
    }
}
