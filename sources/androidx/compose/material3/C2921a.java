package androidx.compose.material3;

import androidx.compose.foundation.C2659w0;
import androidx.compose.foundation.EnumC2657v0;
import androidx.compose.material3.C3003u1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.p125lx.common.MapConstants;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import kotlin.AnimationResult;
import kotlin.C76878a;
import kotlin.C76882b;
import kotlin.C76914j;
import kotlin.C76926m;
import kotlin.C76936o1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p760y0.AbstractC84454k;

/* compiled from: TimePicker.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\f\u001a\u00020\u0005*\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\bJ\u0013\u0010\u000e\u001a\u00020\r*\u00020\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\r*\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0012\u0010\bJ\u0010\u0010\u0013\u001a\u00020\tH\u0086@¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\tH\u0086@¢\u0006\u0004\b\u0015\u0010\u0014J\"\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0016\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u001d\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010 \u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010\"\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\u001fR\"\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020$0#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010+\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u001c\u0010/\u001a\u00020\u00028\u0016@\u0016X\u0096\u000f¢\u0006\f\u001a\u0004\b,\u0010\u0004\"\u0004\b-\u0010.R\u001c\u00100\u001a\u00020\u00028\u0016@\u0016X\u0096\u000f¢\u0006\f\u001a\u0004\b\u0019\u0010\u0004\"\u0004\b\u001e\u0010.R\"\u00104\u001a\u0002018\u0016@\u0016X\u0096\u000fø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b%\u00102\"\u0004\b!\u00103R$\u00108\u001a\u00020\r2\u0006\u00105\u001a\u00020\r8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b6\u00102\"\u0004\b7\u00103R$\u0010:\u001a\u00020\r2\u0006\u00105\u001a\u00020\r8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b9\u00102\"\u0004\b)\u00103\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006;"}, m122960d2 = {"Landroidx/compose/material3/a;", "Landroidx/compose/material3/v1;", "", "u", "()Z", "", "new", "s", "(F)F", "", "C", "()V", Defaults.ABLY_VERSION_PARAM, "", "A", "(F)I", "B", "angle", "w", "r", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "x", "animate", "y", "(FZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/material3/v1;", "t", "()Landroidx/compose/material3/v1;", "state", "b", "F", "hourAngle", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "minuteAngle", "Lv/a;", "Lv/m;", "d", "Lv/a;", "anim", "Landroidx/compose/foundation/w0;", "e", "Landroidx/compose/foundation/w0;", "mutex", "h", "set24hour", "(Z)V", "is24hour", "isAfternoon", "Landroidx/compose/material3/u1;", "()I", "(I)V", "selection", "value", "g", PhoneLaunchActivity.TAG, "minute", "getHour", "hour", "material3_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material3.a */
/* loaded from: classes.dex */
public final class C2921a implements InterfaceC3006v1 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3006v1 state;

    /* renamed from: b, reason: from kotlin metadata */
    public float hourAngle;

    /* renamed from: c, reason: from kotlin metadata */
    public float minuteAngle;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public C76878a<Float, C76926m> anim;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C2659w0 mutex;

    /* compiled from: TimePicker.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lv/g;", "", "Lv/m;", "<anonymous>", "()Lv/g;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.material3.AnalogTimePickerState$animateToCurrent$2", m123675f = "TimePicker.kt", m123676l = {738}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.material3.a$a */
    public static final class a extends SuspendLambda implements Function1<Continuation<? super AnimationResult<Float, C76926m>>, Object> {

        /* renamed from: d */
        public int f16420d;

        /* renamed from: f */
        public final /* synthetic */ float f16422f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(float f14, Continuation<? super a> continuation) {
            super(1, continuation);
            this.f16422f = f14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return C2921a.this.new a(this.f16422f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f16420d;
            if (i14 != 0) {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                return obj;
            }
            ResultKt.m122984b(obj);
            C76878a c76878a = C2921a.this.anim;
            Float fM123671c = Boxing.m123671c(this.f16422f);
            C76936o1 c76936o1M240972l = C76914j.m240972l(1.0f, 700.0f, null, 4, null);
            this.f16420d = 1;
            Object objM240813g = C76878a.m240813g(c76878a, fM123671c, c76936o1M240972l, null, null, this, 12, null);
            return objM240813g == objM68194g ? objM68194g : objM240813g;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super AnimationResult<Float, C76926m>> continuation) {
            return ((a) create(continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TimePicker.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lv/g;", "", "Lv/m;", "<anonymous>", "()Lv/g;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.material3.AnalogTimePickerState$onGestureEnd$2", m123675f = "TimePicker.kt", m123676l = {789}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.material3.a$b */
    public static final class b extends SuspendLambda implements Function1<Continuation<? super AnimationResult<Float, C76926m>>, Object> {

        /* renamed from: d */
        public int f16423d;

        /* renamed from: f */
        public final /* synthetic */ float f16425f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(float f14, Continuation<? super b> continuation) {
            super(1, continuation);
            this.f16425f = f14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return C2921a.this.new b(this.f16425f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f16423d;
            if (i14 != 0) {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                return obj;
            }
            ResultKt.m122984b(obj);
            C76878a c76878a = C2921a.this.anim;
            Float fM123671c = Boxing.m123671c(this.f16425f);
            C76936o1 c76936o1M240972l = C76914j.m240972l(0.0f, 0.0f, null, 7, null);
            this.f16423d = 1;
            Object objM240813g = C76878a.m240813g(c76878a, fM123671c, c76936o1M240972l, null, null, this, 12, null);
            return objM240813g == objM68194g ? objM68194g : objM240813g;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super AnimationResult<Float, C76926m>> continuation) {
            return ((b) create(continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TimePicker.kt */
    @Metadata(m122959d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0000\u0010\u0000\u001a\u00020\u0001H\u008a@"}, m122960d2 = {"<anonymous>", ""}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.material3.AnalogTimePickerState$rotateTo$2", m123675f = "TimePicker.kt", m123676l = {803, 806}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.material3.a$c */
    public static final class c extends SuspendLambda implements Function1<Continuation<? super Object>, Object> {

        /* renamed from: d */
        public int f16426d;

        /* renamed from: f */
        public final /* synthetic */ float f16428f;

        /* renamed from: g */
        public final /* synthetic */ boolean f16429g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(float f14, boolean z14, Continuation<? super c> continuation) {
            super(1, continuation);
            this.f16428f = f14;
            this.f16429g = z14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return C2921a.this.new c(this.f16428f, this.f16429g, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super Object> continuation) {
            return invoke2((Continuation<Object>) continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x00a6, code lost:
        
            if (r12.m240829u(r1, r11) == r0) goto L28;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r11.f16426d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1f
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r12)
                return r12
            L12:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L1a:
                kotlin.ResultKt.m122984b(r12)
                goto La9
            L1f:
                kotlin.ResultKt.m122984b(r12)
                androidx.compose.material3.a r12 = androidx.compose.material3.C2921a.this
                int r12 = r12.mo11537d()
                androidx.compose.material3.u1$a r1 = androidx.compose.material3.C3003u1.INSTANCE
                int r1 = r1.m12075a()
                boolean r12 = androidx.compose.material3.C3003u1.m12072d(r12, r1)
                if (r12 == 0) goto L67
                androidx.compose.material3.a r12 = androidx.compose.material3.C2921a.this
                float r1 = r11.f16428f
                int r1 = androidx.compose.material3.C2921a.m11528p(r12, r1)
                r4 = 12
                int r1 = r1 % r4
                float r1 = (float) r1
                r5 = 1057360530(0x3f060a92, float:0.5235988)
                float r1 = r1 * r5
                androidx.compose.material3.C2921a.m11526n(r12, r1)
                androidx.compose.material3.a r12 = androidx.compose.material3.C2921a.this
                androidx.compose.material3.v1 r12 = r12.getState()
                androidx.compose.material3.a r1 = androidx.compose.material3.C2921a.this
                float r5 = androidx.compose.material3.C2921a.m11523k(r1)
                int r1 = androidx.compose.material3.C2921a.m11528p(r1, r5)
                int r1 = r1 % r4
                androidx.compose.material3.a r5 = androidx.compose.material3.C2921a.this
                boolean r5 = r5.mo11534a()
                if (r5 == 0) goto L61
                goto L62
            L61:
                r4 = 0
            L62:
                int r1 = r1 + r4
                r12.mo11538e(r1)
                goto L8a
            L67:
                androidx.compose.material3.a r12 = androidx.compose.material3.C2921a.this
                float r1 = r11.f16428f
                int r1 = androidx.compose.material3.C2921a.m11529q(r12, r1)
                float r1 = (float) r1
                r4 = 1037465424(0x3dd67750, float:0.10471976)
                float r1 = r1 * r4
                androidx.compose.material3.C2921a.m11527o(r12, r1)
                androidx.compose.material3.a r12 = androidx.compose.material3.C2921a.this
                androidx.compose.material3.v1 r12 = r12.getState()
                androidx.compose.material3.a r1 = androidx.compose.material3.C2921a.this
                float r4 = androidx.compose.material3.C2921a.m11524l(r1)
                int r1 = androidx.compose.material3.C2921a.m11529q(r1, r4)
                r12.mo11539f(r1)
            L8a:
                boolean r12 = r11.f16429g
                if (r12 != 0) goto Lac
                androidx.compose.material3.a r12 = androidx.compose.material3.C2921a.this
                v.a r12 = androidx.compose.material3.C2921a.m11522j(r12)
                androidx.compose.material3.a r1 = androidx.compose.material3.C2921a.this
                float r2 = r11.f16428f
                float r1 = androidx.compose.material3.C2921a.m11525m(r1, r2)
                java.lang.Float r1 = kotlin.coroutines.jvm.internal.Boxing.m123671c(r1)
                r11.f16426d = r3
                java.lang.Object r11 = r12.m240829u(r1, r11)
                if (r11 != r0) goto La9
                goto Ld9
            La9:
                kotlin.Unit r11 = kotlin.Unit.f159932a
                return r11
            Lac:
                androidx.compose.material3.a r12 = androidx.compose.material3.C2921a.this
                float r1 = r11.f16428f
                float r1 = androidx.compose.material3.C2921a.m11525m(r12, r1)
                float r12 = androidx.compose.material3.C2921a.m11521i(r12, r1)
                androidx.compose.material3.a r1 = androidx.compose.material3.C2921a.this
                v.a r3 = androidx.compose.material3.C2921a.m11522j(r1)
                java.lang.Float r4 = kotlin.coroutines.jvm.internal.Boxing.m123671c(r12)
                r12 = 1143930880(0x442f0000, float:700.0)
                r1 = 4
                r5 = 1065353216(0x3f800000, float:1.0)
                r6 = 0
                v.o1 r5 = kotlin.C76914j.m240972l(r5, r12, r6, r1, r6)
                r11.f16426d = r2
                r7 = 0
                r9 = 12
                r10 = 0
                r8 = r11
                java.lang.Object r11 = kotlin.C76878a.m240813g(r3, r4, r5, r6, r7, r8, r9, r10)
                if (r11 != r0) goto Lda
            Ld9:
                return r0
            Lda:
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.C2921a.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Continuation<Object> continuation) {
            return ((c) create(continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: z */
    public static /* synthetic */ Object m11530z(C2921a c2921a, float f14, boolean z14, Continuation continuation, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        return c2921a.m11549y(f14, z14, continuation);
    }

    /* renamed from: A */
    public final int m11531A(float f14) {
        return ((int) ((f14 + (0.2617994f + 1.5707963267948966d)) / 0.5235988f)) % 12;
    }

    /* renamed from: B */
    public final int m11532B(float f14) {
        return ((int) ((f14 + (0.05235988f + 1.5707963267948966d)) / 0.10471976f)) % 60;
    }

    /* renamed from: C */
    public final void m11533C() {
        AbstractC84454k.Companion companion = AbstractC84454k.INSTANCE;
        AbstractC84454k abstractC84454kM265768d = companion.m265768d();
        Function1<Object, Unit> function1Mo265717h = abstractC84454kM265768d != null ? abstractC84454kM265768d.mo265717h() : null;
        AbstractC84454k abstractC84454kM265770f = companion.m265770f(abstractC84454kM265768d);
        try {
            this.state.mo11539f(mo11540g());
            Unit unit = Unit.f159932a;
        } finally {
            companion.m265775m(abstractC84454kM265768d, abstractC84454kM265770f, function1Mo265717h);
        }
    }

    @Override // androidx.compose.material3.InterfaceC3006v1
    /* renamed from: a */
    public boolean mo11534a() {
        return this.state.mo11534a();
    }

    @Override // androidx.compose.material3.InterfaceC3006v1
    /* renamed from: b */
    public void mo11535b(boolean z14) {
        this.state.mo11535b(z14);
    }

    @Override // androidx.compose.material3.InterfaceC3006v1
    /* renamed from: c */
    public void mo11536c(int i14) {
        this.state.mo11536c(i14);
    }

    @Override // androidx.compose.material3.InterfaceC3006v1
    /* renamed from: d */
    public int mo11537d() {
        return this.state.mo11537d();
    }

    @Override // androidx.compose.material3.InterfaceC3006v1
    /* renamed from: e */
    public void mo11538e(int i14) {
        this.hourAngle = ((i14 % 12) * 0.5235988f) - 1.5707964f;
        this.state.mo11538e(i14);
        if (C3003u1.m12072d(mo11537d(), C3003u1.INSTANCE.m12075a())) {
            this.anim = C76882b.m240842b(this.hourAngle, 0.0f, 2, null);
        }
    }

    @Override // androidx.compose.material3.InterfaceC3006v1
    /* renamed from: f */
    public void mo11539f(int i14) {
        this.minuteAngle = (i14 * 0.10471976f) - 1.5707964f;
        this.state.mo11539f(i14);
        if (C3003u1.m12072d(mo11537d(), C3003u1.INSTANCE.m12076b())) {
            this.anim = C76882b.m240842b(this.minuteAngle, 0.0f, 2, null);
        }
        m11533C();
    }

    @Override // androidx.compose.material3.InterfaceC3006v1
    /* renamed from: g */
    public int mo11540g() {
        return this.state.mo11540g();
    }

    @Override // androidx.compose.material3.InterfaceC3006v1
    /* renamed from: h */
    public boolean mo11541h() {
        return this.state.mo11541h();
    }

    /* renamed from: r */
    public final Object m11542r(@NotNull Continuation<? super Unit> continuation) {
        if (!m11545u()) {
            return Unit.f159932a;
        }
        Object objM10491d = this.mutex.m10491d(EnumC2657v0.PreventUserInput, new a(C3003u1.m12072d(mo11537d(), C3003u1.INSTANCE.m12075a()) ? m11543s(this.hourAngle) : m11543s(this.minuteAngle), null), continuation);
        return objM10491d == C23268a.m68194g() ? objM10491d : Unit.f159932a;
    }

    /* renamed from: s */
    public final float m11543s(float f14) {
        float fFloatValue = this.anim.m240822n().floatValue() - f14;
        while (fFloatValue > 3.1415927f) {
            fFloatValue -= 6.2831855f;
        }
        while (fFloatValue <= -3.1415927f) {
            fFloatValue += 6.2831855f;
        }
        return this.anim.m240822n().floatValue() - fFloatValue;
    }

    @NotNull
    /* renamed from: t, reason: from getter */
    public final InterfaceC3006v1 getState() {
        return this.state;
    }

    /* renamed from: u */
    public final boolean m11545u() {
        int iMo11537d = mo11537d();
        C3003u1.Companion companion = C3003u1.INSTANCE;
        if (C3003u1.m12072d(iMo11537d, companion.m12075a()) && m11546v(this.anim.m240820l().floatValue()) == m11546v(this.hourAngle)) {
            return false;
        }
        return (C3003u1.m12072d(mo11537d(), companion.m12076b()) && m11546v(this.anim.m240820l().floatValue()) == m11546v(this.minuteAngle)) ? false : true;
    }

    /* renamed from: v */
    public final float m11546v(float f14) {
        double d14 = f14 % 6.283185307179586d;
        if (d14 < MapConstants.DEFAULT_COORDINATE) {
            d14 += 6.283185307179586d;
        }
        return (float) d14;
    }

    /* renamed from: w */
    public final float m11547w(float angle) {
        float f14 = angle + 1.5707964f;
        return f14 < 0.0f ? f14 + 6.2831855f : f14;
    }

    /* renamed from: x */
    public final Object m11548x(@NotNull Continuation<? super Unit> continuation) {
        Object objM10491d = this.mutex.m10491d(EnumC2657v0.PreventUserInput, new b(m11543s(C3003u1.m12072d(mo11537d(), C3003u1.INSTANCE.m12075a()) ? this.hourAngle : this.minuteAngle), null), continuation);
        return objM10491d == C23268a.m68194g() ? objM10491d : Unit.f159932a;
    }

    /* renamed from: y */
    public final Object m11549y(float f14, boolean z14, @NotNull Continuation<? super Unit> continuation) {
        Object objM10491d = this.mutex.m10491d(EnumC2657v0.UserInput, new c(f14, z14, null), continuation);
        return objM10491d == C23268a.m68194g() ? objM10491d : Unit.f159932a;
    }
}
