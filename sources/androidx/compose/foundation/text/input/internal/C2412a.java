package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.text.handwriting.C2393f;
import androidx.compose.foundation.text.input.internal.AbstractC2485o2;
import androidx.compose.p019ui.graphics.C3171f1;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.platform.InterfaceC3464f2;
import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5606j;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21063i;
import p166d2.C21173r;
import p166d2.ImeOptions;
import p166d2.InterfaceC21154h0;
import p166d2.InterfaceC21155i;
import p166d2.TextFieldValue;
import p724x1.TextLayoutResult;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;
import zv3.EnumC88742a;

/* compiled from: LegacyPlatformTextInputServiceAdapter.android.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JM\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0018\u0010\f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0004\u0012\u00020\u000b0\b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000b0\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0003J!\u0010\u0015\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0014\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJK\u0010$\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u000b0\b2\u0006\u0010\"\u001a\u00020\u00172\u0006\u0010#\u001a\u00020\u0017H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u000bH\u0016¢\u0006\u0004\b&\u0010\u0003J%\u0010)\u001a\u00020\u000b2\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u000b\u0018\u00010\bH\u0002¢\u0006\u0004\b)\u0010*R\u0018\u0010-\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010,R\u0018\u0010/\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010.R\u001e\u00102\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u00101R\u001c\u00105\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b3\u00104¨\u00066"}, m122960d2 = {"Landroidx/compose/foundation/text/input/internal/a;", "Landroidx/compose/foundation/text/input/internal/o2;", "<init>", "()V", "Ld2/q0;", "value", "Ld2/s;", "imeOptions", "Lkotlin/Function1;", "", "Ld2/i;", "", "onEditCommand", "Ld2/r;", "onImeActionPerformed", "g", "(Ld2/q0;Ld2/s;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "oldValue", "newValue", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ld2/q0;Ld2/q0;)V", "Ld1/i;", "rect", PhoneLaunchActivity.TAG, "(Ld1/i;)V", "textFieldValue", "Ld2/h0;", "offsetMapping", "Lx1/o0;", "textLayoutResult", "Landroidx/compose/ui/graphics/f1;", "textFieldToRootTransform", "innerTextFieldBounds", "decorationBoxBounds", "b", "(Ld2/q0;Ld2/h0;Lx1/o0;Lkotlin/jvm/functions/Function1;Ld1/i;Ld1/i;)V", "k", "Landroidx/compose/foundation/text/input/internal/q2;", "initializeRequest", "q", "(Lkotlin/jvm/functions/Function1;)V", "Lxv3/b2;", "Lxv3/b2;", "job", "Landroidx/compose/foundation/text/input/internal/q2;", "currentRequest", "Law3/d0;", "Law3/d0;", "backingStylusHandwritingTrigger", "p", "()Law3/d0;", "stylusHandwritingTrigger", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.text.input.internal.a */
/* loaded from: classes.dex */
public final class C2412a extends AbstractC2485o2 {

    /* renamed from: b, reason: from kotlin metadata */
    public InterfaceC84046b2 job;

    /* renamed from: c, reason: from kotlin metadata */
    public C2494q2 currentRequest;

    /* renamed from: d, reason: from kotlin metadata */
    public InterfaceC5595d0<Unit> backingStylusHandwritingTrigger;

    /* compiled from: LegacyPlatformTextInputServiceAdapter.android.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/foundation/text/input/internal/q2;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/text/input/internal/q2;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.input.internal.a$a */
    public static final class a extends Lambda implements Function1<C2494q2, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TextFieldValue f12492d;

        /* renamed from: e */
        public final /* synthetic */ C2412a f12493e;

        /* renamed from: f */
        public final /* synthetic */ ImeOptions f12494f;

        /* renamed from: g */
        public final /* synthetic */ Function1<List<? extends InterfaceC21155i>, Unit> f12495g;

        /* renamed from: h */
        public final /* synthetic */ Function1<C21173r, Unit> f12496h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(TextFieldValue textFieldValue, C2412a c2412a, ImeOptions imeOptions, Function1<? super List<? extends InterfaceC21155i>, Unit> function1, Function1<? super C21173r, Unit> function12) {
            super(1);
            this.f12492d = textFieldValue;
            this.f12493e = c2412a;
            this.f12494f = imeOptions;
            this.f12495g = function1;
            this.f12496h = function12;
        }

        /* renamed from: a */
        public final void m9179a(@NotNull C2494q2 c2494q2) {
            c2494q2.m9601l(this.f12492d, this.f12493e.getTextInputModifierNode(), this.f12494f, this.f12495g, this.f12496h);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C2494q2 c2494q2) {
            m9179a(c2494q2);
            return Unit.f159932a;
        }
    }

    /* compiled from: LegacyPlatformTextInputServiceAdapter.android.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/platform/f2;", "", "<anonymous>", "(Landroidx/compose/ui/platform/f2;)Ljava/lang/Void;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2", m123675f = "LegacyPlatformTextInputServiceAdapter.android.kt", m123676l = {123}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.text.input.internal.a$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC3464f2, Continuation<?>, Object> {

        /* renamed from: d */
        public int f12497d;

        /* renamed from: e */
        public /* synthetic */ Object f12498e;

        /* renamed from: f */
        public final /* synthetic */ Function1<C2494q2, Unit> f12499f;

        /* renamed from: g */
        public final /* synthetic */ C2412a f12500g;

        /* renamed from: h */
        public final /* synthetic */ AbstractC2485o2.a f12501h;

        /* compiled from: LegacyPlatformTextInputServiceAdapter.android.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)Ljava/lang/Void;"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1", m123675f = "LegacyPlatformTextInputServiceAdapter.android.kt", m123676l = {146}, m123677m = "invokeSuspend")
        /* renamed from: androidx.compose.foundation.text.input.internal.a$b$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<?>, Object> {

            /* renamed from: d */
            public int f12502d;

            /* renamed from: e */
            public /* synthetic */ Object f12503e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC3464f2 f12504f;

            /* renamed from: g */
            public final /* synthetic */ Function1<C2494q2, Unit> f12505g;

            /* renamed from: h */
            public final /* synthetic */ C2412a f12506h;

            /* renamed from: i */
            public final /* synthetic */ AbstractC2485o2.a f12507i;

            /* compiled from: LegacyPlatformTextInputServiceAdapter.android.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            @DebugMetadata(m123674c = "androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1", m123675f = "LegacyPlatformTextInputServiceAdapter.android.kt", m123676l = {137, 138}, m123677m = "invokeSuspend")
            /* renamed from: androidx.compose.foundation.text.input.internal.a$b$a$a, reason: collision with other inner class name */
            public static final class C89116a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f12508d;

                /* renamed from: e */
                public final /* synthetic */ C2412a f12509e;

                /* renamed from: f */
                public final /* synthetic */ InterfaceC2455i2 f12510f;

                /* compiled from: LegacyPlatformTextInputServiceAdapter.android.kt */
                @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/Unit;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, m122961k = 3, m122962mv = {1, 8, 0})
                /* renamed from: androidx.compose.foundation.text.input.internal.a$b$a$a$b, reason: collision with other inner class name */
                public static final class C89118b<T> implements InterfaceC5606j {

                    /* renamed from: d */
                    public final /* synthetic */ InterfaceC2455i2 f12512d;

                    public C89118b(InterfaceC2455i2 interfaceC2455i2) {
                        this.f12512d = interfaceC2455i2;
                    }

                    @Override // aw3.InterfaceC5606j
                    /* renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object emit(@NotNull Unit unit, @NotNull Continuation<? super Unit> continuation) {
                        this.f12512d.mo9432d();
                        return Unit.f159932a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C89116a(C2412a c2412a, InterfaceC2455i2 interfaceC2455i2, Continuation<? super C89116a> continuation) {
                    super(2, continuation);
                    this.f12509e = c2412a;
                    this.f12510f = interfaceC2455i2;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                    return new C89116a(this.f12509e, this.f12510f, continuation);
                }

                /* JADX WARN: Code restructure failed: missing block: B:16:0x0041, code lost:
                
                    if (r5.collect(r1, r4) == r0) goto L17;
                 */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r5) {
                    /*
                        r4 = this;
                        java.lang.Object r0 = du3.C23268a.m68194g()
                        int r1 = r4.f12508d
                        r2 = 2
                        r3 = 1
                        if (r1 == 0) goto L1e
                        if (r1 == r3) goto L1a
                        if (r1 == r2) goto L16
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L16:
                        kotlin.ResultKt.m122984b(r5)
                        goto L44
                    L1a:
                        kotlin.ResultKt.m122984b(r5)
                        goto L2c
                    L1e:
                        kotlin.ResultKt.m122984b(r5)
                        androidx.compose.foundation.text.input.internal.a$b$a$a$a r5 = androidx.compose.foundation.text.input.internal.C2412a.b.a.C89116a.C89117a.f12511d
                        r4.f12508d = r3
                        java.lang.Object r5 = kotlin.C53515y0.m167690b(r5, r4)
                        if (r5 != r0) goto L2c
                        goto L43
                    L2c:
                        androidx.compose.foundation.text.input.internal.a r5 = r4.f12509e
                        aw3.d0 r5 = androidx.compose.foundation.text.input.internal.C2412a.m9166m(r5)
                        if (r5 == 0) goto L4a
                        androidx.compose.foundation.text.input.internal.a$b$a$a$b r1 = new androidx.compose.foundation.text.input.internal.a$b$a$a$b
                        androidx.compose.foundation.text.input.internal.i2 r3 = r4.f12510f
                        r1.<init>(r3)
                        r4.f12508d = r2
                        java.lang.Object r4 = r5.collect(r1, r4)
                        if (r4 != r0) goto L44
                    L43:
                        return r0
                    L44:
                        kotlin.KotlinNothingValueException r4 = new kotlin.KotlinNothingValueException
                        r4.<init>()
                        throw r4
                    L4a:
                        kotlin.Unit r4 = kotlin.Unit.f159932a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.input.internal.C2412a.b.a.C89116a.invokeSuspend(java.lang.Object):java.lang.Object");
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                    return ((C89116a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }

                /* compiled from: LegacyPlatformTextInputServiceAdapter.android.kt */
                @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V"}, m122961k = 3, m122962mv = {1, 8, 0})
                /* renamed from: androidx.compose.foundation.text.input.internal.a$b$a$a$a, reason: collision with other inner class name */
                public static final class C89117a extends Lambda implements Function1<Long, Unit> {

                    /* renamed from: d */
                    public static final C89117a f12511d = new C89117a();

                    public C89117a() {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Long l14) {
                        m9181a(l14.longValue());
                        return Unit.f159932a;
                    }

                    /* renamed from: a */
                    public final void m9181a(long j14) {
                    }
                }
            }

            /* compiled from: LegacyPlatformTextInputServiceAdapter.android.kt */
            @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
            /* renamed from: androidx.compose.foundation.text.input.internal.a$b$a$b, reason: collision with other inner class name */
            public /* synthetic */ class C89119b extends FunctionReferenceImpl implements Function1<C3171f1, Unit> {

                /* renamed from: d */
                public final /* synthetic */ AbstractC2485o2.a f12513d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C89119b(AbstractC2485o2.a aVar) {
                    super(1, Intrinsics.Kotlin.class, "localToScreen", "startInput$localToScreen(Landroidx/compose/foundation/text/input/internal/LegacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode;[F)V", 0);
                    this.f12513d = aVar;
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(C3171f1 c3171f1) {
                    m9183r(c3171f1.getValues());
                    return Unit.f159932a;
                }

                /* renamed from: r */
                public final void m9183r(@NotNull float[] fArr) {
                    C2412a.m9169r(this.f12513d, fArr);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(InterfaceC3464f2 interfaceC3464f2, Function1<? super C2494q2, Unit> function1, C2412a c2412a, AbstractC2485o2.a aVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f12504f = interfaceC3464f2;
                this.f12505g = function1;
                this.f12506h = c2412a;
                this.f12507i = aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                a aVar = new a(this.f12504f, this.f12505g, this.f12506h, this.f12507i, continuation);
                aVar.f12503e = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f12502d;
                try {
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f12503e;
                        InterfaceC2455i2 interfaceC2455i2Invoke = C2490p2.m9581c().invoke(this.f12504f.getView());
                        C2494q2 c2494q2 = new C2494q2(this.f12504f.getView(), new C89119b(this.f12507i), interfaceC2455i2Invoke);
                        if (C2393f.m9032a()) {
                            C84086k.m264625d(interfaceC84103o0, null, null, new C89116a(this.f12506h, interfaceC2455i2Invoke, null), 3, null);
                        }
                        Function1<C2494q2, Unit> function1 = this.f12505g;
                        if (function1 != null) {
                            function1.invoke(c2494q2);
                        }
                        this.f12506h.currentRequest = c2494q2;
                        InterfaceC3464f2 interfaceC3464f2 = this.f12504f;
                        this.f12502d = 1;
                        if (interfaceC3464f2.mo15039a(c2494q2, this) == objM68194g) {
                            return objM68194g;
                        }
                    } else {
                        if (i14 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.m122984b(obj);
                    }
                    throw new KotlinNothingValueException();
                } catch (Throwable th4) {
                    this.f12506h.currentRequest = null;
                    throw th4;
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<?> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Function1<? super C2494q2, Unit> function1, C2412a c2412a, AbstractC2485o2.a aVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f12499f = function1;
            this.f12500g = c2412a;
            this.f12501h = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            b bVar = new b(this.f12499f, this.f12500g, this.f12501h, continuation);
            bVar.f12498e = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f12497d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                a aVar = new a((InterfaceC3464f2) this.f12498e, this.f12499f, this.f12500g, this.f12501h, null);
                this.f12497d = 1;
                if (C84107p0.m264718e(aVar, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull InterfaceC3464f2 interfaceC3464f2, Continuation<?> continuation) {
            return ((b) create(interfaceC3464f2, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: r */
    public static final void m9169r(AbstractC2485o2.a aVar, float[] fArr) {
        InterfaceC3348w interfaceC3348wMo9528r = aVar.mo9528r();
        if (interfaceC3348wMo9528r != null) {
            if (!interfaceC3348wMo9528r.isAttached()) {
                interfaceC3348wMo9528r = null;
            }
            if (interfaceC3348wMo9528r == null) {
                return;
            }
            interfaceC3348wMo9528r.mo14049P0(fArr);
        }
    }

    @Override // p166d2.InterfaceC21162l0
    /* renamed from: a */
    public void mo9170a() {
        InterfaceC84046b2 interfaceC84046b2 = this.job;
        if (interfaceC84046b2 != null) {
            InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
        }
        this.job = null;
        InterfaceC5595d0<Unit> interfaceC5595d0M9177p = m9177p();
        if (interfaceC5595d0M9177p != null) {
            interfaceC5595d0M9177p.mo25600g();
        }
    }

    @Override // p166d2.InterfaceC21162l0
    /* renamed from: b */
    public void mo9171b(@NotNull TextFieldValue textFieldValue, @NotNull InterfaceC21154h0 offsetMapping, @NotNull TextLayoutResult textLayoutResult, @NotNull Function1<? super C3171f1, Unit> textFieldToRootTransform, @NotNull C21063i innerTextFieldBounds, @NotNull C21063i decorationBoxBounds) {
        C2494q2 c2494q2 = this.currentRequest;
        if (c2494q2 != null) {
            c2494q2.m9603n(textFieldValue, offsetMapping, textLayoutResult, innerTextFieldBounds, decorationBoxBounds);
        }
    }

    @Override // p166d2.InterfaceC21162l0
    /* renamed from: c */
    public void mo9172c(TextFieldValue oldValue, @NotNull TextFieldValue newValue) {
        C2494q2 c2494q2 = this.currentRequest;
        if (c2494q2 != null) {
            c2494q2.m9602m(oldValue, newValue);
        }
    }

    @Override // p166d2.InterfaceC21162l0
    /* renamed from: d */
    public void mo9173d() {
        m9178q(null);
    }

    @Override // p166d2.InterfaceC21162l0
    /* renamed from: f */
    public void mo9174f(@NotNull C21063i rect) {
        C2494q2 c2494q2 = this.currentRequest;
        if (c2494q2 != null) {
            c2494q2.m9599j(rect);
        }
    }

    @Override // p166d2.InterfaceC21162l0
    /* renamed from: g */
    public void mo9175g(@NotNull TextFieldValue value, @NotNull ImeOptions imeOptions, @NotNull Function1<? super List<? extends InterfaceC21155i>, Unit> onEditCommand, @NotNull Function1<? super C21173r, Unit> onImeActionPerformed) {
        m9178q(new a(value, this, imeOptions, onEditCommand, onImeActionPerformed));
    }

    @Override // androidx.compose.foundation.text.input.internal.AbstractC2485o2
    /* renamed from: k */
    public void mo9176k() {
        InterfaceC5595d0<Unit> interfaceC5595d0M9177p = m9177p();
        if (interfaceC5595d0M9177p != null) {
            interfaceC5595d0M9177p.mo25601h(Unit.f159932a);
        }
    }

    /* renamed from: p */
    public final InterfaceC5595d0<Unit> m9177p() {
        InterfaceC5595d0<Unit> interfaceC5595d0 = this.backingStylusHandwritingTrigger;
        if (interfaceC5595d0 != null) {
            return interfaceC5595d0;
        }
        if (!C2393f.m9032a()) {
            return null;
        }
        InterfaceC5595d0<Unit> interfaceC5595d0M25715b = C5609k0.m25715b(1, 0, EnumC88742a.f367006f, 2, null);
        this.backingStylusHandwritingTrigger = interfaceC5595d0M25715b;
        return interfaceC5595d0M25715b;
    }

    /* renamed from: q */
    public final void m9178q(Function1<? super C2494q2, Unit> initializeRequest) {
        AbstractC2485o2.a textInputModifierNode = getTextInputModifierNode();
        if (textInputModifierNode == null) {
            return;
        }
        this.job = textInputModifierNode.mo9526f1(new b(initializeRequest, this, textInputModifierNode, null));
    }
}
