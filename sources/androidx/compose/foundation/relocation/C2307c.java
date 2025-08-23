package androidx.compose.foundation.relocation;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p500p0.C59138b;

/* compiled from: BringIntoViewRequester.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0096@¢\u0006\u0004\b\u0007\u0010\bR\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Landroidx/compose/foundation/relocation/c;", "Landroidx/compose/foundation/relocation/b;", "<init>", "()V", "Ld1/i;", "rect", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ld1/i;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lp0/b;", "Landroidx/compose/foundation/relocation/g;", "Lp0/b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lp0/b;", "modifiers", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.relocation.c */
/* loaded from: classes.dex */
public final class C2307c implements InterfaceC2306b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C59138b<C2311g> modifiers = new C59138b<>(new C2311g[16], 0);

    /* compiled from: BringIntoViewRequester.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.foundation.relocation.BringIntoViewRequesterImpl", m123675f = "BringIntoViewRequester.kt", m123676l = {116}, m123677m = "bringIntoView")
    /* renamed from: androidx.compose.foundation.relocation.c$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public Object f11650d;

        /* renamed from: e */
        public Object f11651e;

        /* renamed from: f */
        public int f11652f;

        /* renamed from: g */
        public int f11653g;

        /* renamed from: h */
        public /* synthetic */ Object f11654h;

        /* renamed from: j */
        public int f11656j;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f11654h = obj;
            this.f11656j |= Integer.MIN_VALUE;
            return C2307c.this.mo8647a(null, this);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0068, code lost:
    
        if (r6 < r8) goto L17;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0064 -> B:20:0x0067). Please report as a decompilation issue!!! */
    @Override // androidx.compose.foundation.relocation.InterfaceC2306b
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo8647a(p165d1.C21063i r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof androidx.compose.foundation.relocation.C2307c.a
            if (r0 == 0) goto L13
            r0 = r8
            androidx.compose.foundation.relocation.c$a r0 = (androidx.compose.foundation.relocation.C2307c.a) r0
            int r1 = r0.f11656j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f11656j = r1
            goto L18
        L13:
            androidx.compose.foundation.relocation.c$a r0 = new androidx.compose.foundation.relocation.c$a
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f11654h
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f11656j
            r3 = 1
            if (r2 == 0) goto L3f
            if (r2 != r3) goto L37
            int r6 = r0.f11653g
            int r7 = r0.f11652f
            java.lang.Object r2 = r0.f11651e
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            java.lang.Object r4 = r0.f11650d
            d1.i r4 = (p165d1.C21063i) r4
            kotlin.ResultKt.m122984b(r8)
            r8 = r7
            r7 = r4
            goto L67
        L37:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3f:
            kotlin.ResultKt.m122984b(r8)
            p0.b<androidx.compose.foundation.relocation.g> r6 = r6.modifiers
            int r8 = r6.getSize()
            if (r8 <= 0) goto L6a
            java.lang.Object[] r6 = r6.m185078p()
            r2 = 0
            r5 = r2
            r2 = r6
            r6 = r5
        L52:
            r4 = r2[r6]
            androidx.compose.foundation.relocation.g r4 = (androidx.compose.foundation.relocation.C2311g) r4
            r0.f11650d = r7
            r0.f11651e = r2
            r0.f11652f = r8
            r0.f11653g = r6
            r0.f11656j = r3
            java.lang.Object r4 = androidx.compose.foundation.relocation.C2315k.m8668a(r4, r7, r0)
            if (r4 != r1) goto L67
            return r1
        L67:
            int r6 = r6 + r3
            if (r6 < r8) goto L52
        L6a:
            kotlin.Unit r6 = kotlin.Unit.f159932a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.relocation.C2307c.mo8647a(d1.i, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @NotNull
    /* renamed from: c */
    public final C59138b<C2311g> m8648c() {
        return this.modifiers;
    }
}
