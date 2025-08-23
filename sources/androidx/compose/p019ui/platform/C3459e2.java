package androidx.compose.p019ui.platform;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.AbstractC53500u1;
import kotlin.C53482q;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: PlatformTextInputModifierNode.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a=\u0010\b\u001a\u00020\u0004*\u00020\u00002'\u0010\u0007\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0001¢\u0006\u0002\b\u0006H\u0086@¢\u0006\u0004\b\b\u0010\t\u001aG\u0010\u000e\u001a\u00020\u0004*\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2'\u0010\r\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0001¢\u0006\u0002\b\u0006H\u0082@¢\u0006\u0004\b\u000e\u0010\u000f\"\u001c\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m122960d2 = {"Landroidx/compose/ui/platform/d2;", "Lkotlin/Function2;", "Landroidx/compose/ui/platform/g2;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "block", "b", "(Landroidx/compose/ui/platform/d2;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/node/m;", "Landroidx/compose/ui/platform/x0;", "chainedInterceptor", "session", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/node/m;Landroidx/compose/ui/platform/x0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ln0/u1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ln0/u1;", "LocalChainedPlatformTextInputInterceptor", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.platform.e2 */
/* loaded from: classes.dex */
public final class C3459e2 {

    /* renamed from: a */
    @NotNull
    public static final AbstractC53500u1<C3546x0> f19526a = C53482q.m167590f(a.f19527d);

    /* compiled from: PlatformTextInputModifierNode.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/platform/x0;", "g", "()Landroidx/compose/ui/platform/x0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.platform.e2$a */
    public static final class a extends Lambda implements Function0<C3546x0> {

        /* renamed from: d */
        public static final a f19527d = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final C3546x0 invoke() {
            return null;
        }
    }

    /* compiled from: PlatformTextInputModifierNode.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.ui.platform.PlatformTextInputModifierNodeKt", m123675f = "PlatformTextInputModifierNode.kt", m123676l = {143}, m123677m = "establishTextInputSession")
    /* renamed from: androidx.compose.ui.platform.e2$b */
    public static final class b extends ContinuationImpl {

        /* renamed from: d */
        public /* synthetic */ Object f19528d;

        /* renamed from: e */
        public int f19529e;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f19528d = obj;
            this.f19529e |= Integer.MIN_VALUE;
            return C3459e2.m14997b(null, null, this);
        }
    }

    /* compiled from: PlatformTextInputModifierNode.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.ui.platform.PlatformTextInputModifierNodeKt", m123675f = "PlatformTextInputModifierNode.kt", m123676l = {194, 196}, m123677m = "interceptedTextInputSession")
    /* renamed from: androidx.compose.ui.platform.e2$c */
    public static final class c extends ContinuationImpl {

        /* renamed from: d */
        public /* synthetic */ Object f19530d;

        /* renamed from: e */
        public int f19531e;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f19530d = obj;
            this.f19531e |= Integer.MIN_VALUE;
            return C3459e2.m14998c(null, null, null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m14997b(@org.jetbrains.annotations.NotNull androidx.compose.p019ui.platform.InterfaceC3454d2 r4, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super androidx.compose.p019ui.platform.InterfaceC3469g2, ? super kotlin.coroutines.Continuation<?>, ? extends java.lang.Object> r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<?> r6) {
        /*
            boolean r0 = r6 instanceof androidx.compose.p019ui.platform.C3459e2.b
            if (r0 == 0) goto L13
            r0 = r6
            androidx.compose.ui.platform.e2$b r0 = (androidx.compose.p019ui.platform.C3459e2.b) r0
            int r1 = r0.f19529e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f19529e = r1
            goto L18
        L13:
            androidx.compose.ui.platform.e2$b r0 = new androidx.compose.ui.platform.e2$b
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f19528d
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f19529e
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 == r3) goto L2d
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2d:
            kotlin.ResultKt.m122984b(r6)
            goto L5b
        L31:
            kotlin.ResultKt.m122984b(r6)
            androidx.compose.ui.Modifier$a r6 = r4.getNode()
            boolean r6 = r6.getIsAttached()
            if (r6 == 0) goto L61
            androidx.compose.ui.node.m r6 = p501p1.C59269h.m185272n(r4)
            androidx.compose.ui.node.LayoutNode r4 = p501p1.C59269h.m185271m(r4)
            n0.r r4 = r4.getCompositionLocalMap()
            n0.u1<androidx.compose.ui.platform.x0> r2 = androidx.compose.p019ui.platform.C3459e2.f19526a
            java.lang.Object r4 = r4.mo167597a(r2)
            androidx.compose.ui.platform.x0 r4 = (androidx.compose.p019ui.platform.C3546x0) r4
            r0.f19529e = r3
            java.lang.Object r4 = m14998c(r6, r4, r5, r0)
            if (r4 != r1) goto L5b
            return r1
        L5b:
            kotlin.KotlinNothingValueException r4 = new kotlin.KotlinNothingValueException
            r4.<init>()
            throw r4
        L61:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "establishTextInputSession called from an unattached node"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p019ui.platform.C3459e2.m14997b(androidx.compose.ui.platform.d2, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0043, code lost:
    
        if (r5.mo14711u(r7, r0) == r1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0052, code lost:
    
        if (r6.m15350c(r5, r7, r0) == r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m14998c(androidx.compose.p019ui.node.InterfaceC3387m r5, androidx.compose.p019ui.platform.C3546x0 r6, kotlin.jvm.functions.Function2<? super androidx.compose.p019ui.platform.InterfaceC3469g2, ? super kotlin.coroutines.Continuation<?>, ? extends java.lang.Object> r7, kotlin.coroutines.Continuation<?> r8) {
        /*
            boolean r0 = r8 instanceof androidx.compose.p019ui.platform.C3459e2.c
            if (r0 == 0) goto L13
            r0 = r8
            androidx.compose.ui.platform.e2$c r0 = (androidx.compose.p019ui.platform.C3459e2.c) r0
            int r1 = r0.f19531e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f19531e = r1
            goto L18
        L13:
            androidx.compose.ui.platform.e2$c r0 = new androidx.compose.ui.platform.e2$c
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f19530d
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f19531e
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 == r4) goto L34
            if (r2 == r3) goto L30
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L30:
            kotlin.ResultKt.m122984b(r8)
            goto L55
        L34:
            kotlin.ResultKt.m122984b(r8)
            goto L46
        L38:
            kotlin.ResultKt.m122984b(r8)
            if (r6 != 0) goto L4c
            r0.f19531e = r4
            java.lang.Object r5 = r5.mo14711u(r7, r0)
            if (r5 != r1) goto L46
            goto L54
        L46:
            kotlin.KotlinNothingValueException r5 = new kotlin.KotlinNothingValueException
            r5.<init>()
            throw r5
        L4c:
            r0.f19531e = r3
            java.lang.Object r5 = r6.m15350c(r5, r7, r0)
            if (r5 != r1) goto L55
        L54:
            return r1
        L55:
            kotlin.KotlinNothingValueException r5 = new kotlin.KotlinNothingValueException
            r5.<init>()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p019ui.platform.C3459e2.m14998c(androidx.compose.ui.node.m, androidx.compose.ui.platform.x0, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
