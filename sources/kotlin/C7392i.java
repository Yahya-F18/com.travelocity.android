package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import java.util.List;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC7421w0;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.InterfaceC84103o0;

/* compiled from: FontListFontFamilyTypefaceAdapter.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\b\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BI\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\rH\u0086@¢\u0006\u0004\b\u0013\u0010\u0014J\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u0002*\u00020\u0004H\u0080@¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR \u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R+\u0010(\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u00028V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u00100\u001a\u00020)8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u00061"}, m122960d2 = {"Lc2/i;", "Ln0/d3;", "", "", "Lc2/m;", "fontList", "initialType", "Lc2/u0;", "typefaceRequest", "Lc2/j;", "asyncTypefaceCache", "Lkotlin/Function1;", "Lc2/w0$b;", "", "onCompletion", "Lc2/k0;", "platformFontLoader", "<init>", "(Ljava/util/List;Ljava/lang/Object;Lc2/u0;Lc2/j;Lkotlin/jvm/functions/Function1;Lc2/k0;)V", "s", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", Defaults.ABLY_VERSION_PARAM, "(Lc2/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "Ljava/util/List;", "e", "Lc2/u0;", PhoneLaunchActivity.TAG, "Lc2/j;", "g", "Lkotlin/jvm/functions/Function1;", "h", "Lc2/k0;", "<set-?>", "i", "Ln0/i1;", "getValue", "()Ljava/lang/Object;", "setValue", "(Ljava/lang/Object;)V", "value", "", "j", "Z", "m", "()Z", "setCacheable$ui_text_release", "(Z)V", "cacheable", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: c2.i */
/* loaded from: classes.dex */
public final class C7392i implements InterfaceC53426d3<Object> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final List<InterfaceC7400m> fontList;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final TypefaceRequest typefaceRequest;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C7394j asyncTypefaceCache;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Function1<InterfaceC7421w0.b, Unit> onCompletion;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC7397k0 platformFontLoader;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 value;

    /* renamed from: j, reason: from kotlin metadata */
    public boolean cacheable = true;

    /* compiled from: FontListFontFamilyTypefaceAdapter.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.ui.text.font.AsyncFontListLoader", m123675f = "FontListFontFamilyTypefaceAdapter.kt", m123676l = {272, 285}, m123677m = "load")
    /* renamed from: c2.i$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public Object f38271d;

        /* renamed from: e */
        public Object f38272e;

        /* renamed from: f */
        public Object f38273f;

        /* renamed from: g */
        public int f38274g;

        /* renamed from: h */
        public int f38275h;

        /* renamed from: i */
        public /* synthetic */ Object f38276i;

        /* renamed from: k */
        public int f38278k;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f38276i = obj;
            this.f38278k |= Integer.MIN_VALUE;
            return C7392i.this.m31096s(this);
        }
    }

    /* compiled from: FontListFontFamilyTypefaceAdapter.kt */
    @Metadata(m122959d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\u008a@"}, m122960d2 = {"<anonymous>", ""}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.ui.text.font.AsyncFontListLoader$load$2$typeface$1", m123675f = "FontListFontFamilyTypefaceAdapter.kt", m123676l = {273}, m123677m = "invokeSuspend")
    /* renamed from: c2.i$b */
    public static final class b extends SuspendLambda implements Function1<Continuation<? super Object>, Object> {

        /* renamed from: d */
        public int f38279d;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC7400m f38281f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC7400m interfaceC7400m, Continuation<? super b> continuation) {
            super(1, continuation);
            this.f38281f = interfaceC7400m;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return C7392i.this.new b(this.f38281f, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super Object> continuation) {
            return invoke2((Continuation<Object>) continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f38279d;
            if (i14 != 0) {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                return obj;
            }
            ResultKt.m122984b(obj);
            C7392i c7392i = C7392i.this;
            InterfaceC7400m interfaceC7400m = this.f38281f;
            this.f38279d = 1;
            Object objM31097v = c7392i.m31097v(interfaceC7400m, this);
            return objM31097v == objM68194g ? objM68194g : objM31097v;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Continuation<Object> continuation) {
            return ((b) create(continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FontListFontFamilyTypefaceAdapter.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.ui.text.font.AsyncFontListLoader", m123675f = "FontListFontFamilyTypefaceAdapter.kt", m123676l = {304}, m123677m = "loadWithTimeoutOrNull$ui_text_release")
    /* renamed from: c2.i$c */
    public static final class c extends ContinuationImpl {

        /* renamed from: d */
        public Object f38282d;

        /* renamed from: e */
        public /* synthetic */ Object f38283e;

        /* renamed from: g */
        public int f38285g;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f38283e = obj;
            this.f38285g |= Integer.MIN_VALUE;
            return C7392i.this.m31097v(null, this);
        }
    }

    /* compiled from: FontListFontFamilyTypefaceAdapter.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.ui.text.font.AsyncFontListLoader$loadWithTimeoutOrNull$2", m123675f = "FontListFontFamilyTypefaceAdapter.kt", m123676l = {305}, m123677m = "invokeSuspend")
    /* renamed from: c2.i$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Object>, Object> {

        /* renamed from: d */
        public int f38286d;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC7400m f38288f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC7400m interfaceC7400m, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f38288f = interfaceC7400m;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return C7392i.this.new d(this.f38288f, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Object> continuation) {
            return invoke2(interfaceC84103o0, (Continuation<Object>) continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f38286d;
            if (i14 != 0) {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                return obj;
            }
            ResultKt.m122984b(obj);
            InterfaceC7397k0 interfaceC7397k0 = C7392i.this.platformFontLoader;
            InterfaceC7400m interfaceC7400m = this.f38288f;
            this.f38286d = 1;
            Object objMo31058c = interfaceC7397k0.mo31058c(interfaceC7400m, this);
            return objMo31058c == objM68194g ? objM68194g : objMo31058c;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<Object> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C7392i(@NotNull List<? extends InterfaceC7400m> list, @NotNull Object obj, @NotNull TypefaceRequest typefaceRequest, @NotNull C7394j c7394j, @NotNull Function1<? super InterfaceC7421w0.b, Unit> function1, @NotNull InterfaceC7397k0 interfaceC7397k0) {
        this.fontList = list;
        this.typefaceRequest = typefaceRequest;
        this.asyncTypefaceCache = c7394j;
        this.onCompletion = function1;
        this.platformFontLoader = interfaceC7397k0;
        this.value = C53513x2.m167685f(obj, null, 2, null);
    }

    private void setValue(Object obj) {
        this.value.setValue(obj);
    }

    @Override // kotlin.InterfaceC53426d3
    @NotNull
    public Object getValue() {
        return this.value.getValue();
    }

    /* renamed from: m, reason: from getter */
    public final boolean getCacheable() {
        return this.cacheable;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00af A[Catch: all -> 0x00e3, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x00e3, blocks: (B:36:0x00af, B:41:0x00e7, B:26:0x006a), top: B:55:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e7 A[Catch: all -> 0x00e3, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x00e3, blocks: (B:36:0x00af, B:41:0x00e7, B:26:0x006a), top: B:55:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0074 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0089 -> B:48:0x010b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00fa -> B:45:0x00ff). Please report as a decompilation issue!!! */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m31096s(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C7392i.m31096s(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m31097v(@org.jetbrains.annotations.NotNull kotlin.InterfaceC7400m r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<java.lang.Object> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof kotlin.C7392i.c
            if (r0 == 0) goto L13
            r0 = r7
            c2.i$c r0 = (kotlin.C7392i.c) r0
            int r1 = r0.f38285g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f38285g = r1
            goto L18
        L13:
            c2.i$c r0 = new c2.i$c
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f38283e
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f38285g
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r5 = r0.f38282d
            r6 = r5
            c2.m r6 = (kotlin.InterfaceC7400m) r6
            kotlin.ResultKt.m122984b(r7)     // Catch: java.lang.Exception -> L2f java.util.concurrent.CancellationException -> L31
            return r7
        L2f:
            r5 = move-exception
            goto L51
        L31:
            r5 = move-exception
            goto L7d
        L33:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3b:
            kotlin.ResultKt.m122984b(r7)
            c2.i$d r7 = new c2.i$d     // Catch: java.lang.Exception -> L2f java.util.concurrent.CancellationException -> L31
            r7.<init>(r6, r4)     // Catch: java.lang.Exception -> L2f java.util.concurrent.CancellationException -> L31
            r0.f38282d = r6     // Catch: java.lang.Exception -> L2f java.util.concurrent.CancellationException -> L31
            r0.f38285g = r3     // Catch: java.lang.Exception -> L2f java.util.concurrent.CancellationException -> L31
            r2 = 15000(0x3a98, double:7.411E-320)
            java.lang.Object r5 = xv3.C84047b3.m264448e(r2, r7, r0)     // Catch: java.lang.Exception -> L2f java.util.concurrent.CancellationException -> L31
            if (r5 != r1) goto L50
            return r1
        L50:
            return r5
        L51:
            kotlin.coroutines.CoroutineContext r7 = r0.getF160152d()
            xv3.l0$b r1 = xv3.InterfaceC84091l0.INSTANCE
            kotlin.coroutines.CoroutineContext$Element r7 = r7.get(r1)
            xv3.l0 r7 = (xv3.InterfaceC84091l0) r7
            if (r7 == 0) goto L87
            kotlin.coroutines.CoroutineContext r0 = r0.getF160152d()
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Unable to load font "
            r2.append(r3)
            r2.append(r6)
            java.lang.String r6 = r2.toString()
            r1.<init>(r6, r5)
            r7.handleException(r0, r1)
            goto L87
        L7d:
            kotlin.coroutines.CoroutineContext r6 = r0.getF160152d()
            boolean r6 = xv3.C84056d2.m264479p(r6)
            if (r6 == 0) goto L88
        L87:
            return r4
        L88:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C7392i.m31097v(c2.m, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
