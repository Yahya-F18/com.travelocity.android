package sg1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3107c;
import androidx.compose.p019ui.focus.InterfaceC3114f0;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.C3350x;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import java.util.List;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p003a1.C0099h;
import p003a1.C0100i;
import p003a1.EnumC0101j;
import p003a1.InterfaceC0095d;
import xv3.InterfaceC84103o0;

/* compiled from: Autofill.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u001aE\u0010\n\u001a\u00020\u0000*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\bH\u0001¢\u0006\u0004\b\n\u0010\u000b¨\u0006\u000e²\u0006\u000e\u0010\r\u001a\u00020\f8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "", "La1/j;", "autofillType", "Lkotlin/Function1;", "", "", "onFill", "Lkotlin/Function0;", "onReady", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)Landroidx/compose/ui/Modifier;", "", "ready", "secure-payment-fields_productionRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sg1.a */
/* loaded from: classes17.dex */
public final class C68669a {

    /* compiled from: Autofill.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: sg1.a$a */
    public static final class a extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public static final a f275172d = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }
    }

    /* compiled from: Autofill.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.eg.securePaymentFields.components.util.AutofillKt$autofill$2", m123675f = "Autofill.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: sg1.a$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f275173d;

        /* renamed from: e */
        public final /* synthetic */ C0100i f275174e;

        /* renamed from: f */
        public final /* synthetic */ C0099h f275175f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C0100i c0100i, C0099h c0099h, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f275174e = c0100i;
            this.f275175f = c0099h;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new b(this.f275174e, this.f275175f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            if (this.f275173d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f275174e.m291c(this.f275175f);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Autofill.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/layout/w;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/w;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: sg1.a$c */
    public static final class c extends Lambda implements Function1<InterfaceC3348w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C0099h f275176d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f275177e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f275178f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C0099h c0099h, Function0<Unit> function0, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            super(1);
            this.f275176d = c0099h;
            this.f275177e = function0;
            this.f275178f = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m214672a(@NotNull InterfaceC3348w it) {
            Intrinsics.checkNotNullParameter(it, "it");
            this.f275176d.m286g(C3350x.m14158c(it));
            if (C68669a.m214670d(this.f275178f)) {
                return;
            }
            C68669a.m214671e(this.f275178f, true);
            this.f275177e.invoke();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3348w interfaceC3348w) {
            m214672a(interfaceC3348w);
            return Unit.f159932a;
        }
    }

    /* compiled from: Autofill.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/focus/f0;", "focusState", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/focus/f0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: sg1.a$d */
    public static final class d extends Lambda implements Function1<InterfaceC3114f0, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC0095d f275179d;

        /* renamed from: e */
        public final /* synthetic */ C0099h f275180e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f275181f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC0095d interfaceC0095d, C0099h c0099h, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            super(1);
            this.f275179d = interfaceC0095d;
            this.f275180e = c0099h;
            this.f275181f = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m214673a(@NotNull InterfaceC3114f0 focusState) {
            Intrinsics.checkNotNullParameter(focusState, "focusState");
            InterfaceC0095d interfaceC0095d = this.f275179d;
            if (interfaceC0095d != null) {
                C0099h c0099h = this.f275180e;
                if (C68669a.m214670d(this.f275181f)) {
                    if (focusState.mo12972a()) {
                        interfaceC0095d.mo257a(c0099h);
                    } else {
                        interfaceC0095d.mo258b(c0099h);
                    }
                }
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3114f0 interfaceC3114f0) {
            m214673a(interfaceC3114f0);
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: c */
    public static final Modifier m214669c(@NotNull Modifier modifier, @NotNull List<? extends EnumC0101j> autofillType, @NotNull Function1<? super String, Unit> onFill, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(autofillType, "autofillType");
        Intrinsics.checkNotNullParameter(onFill, "onFill");
        interfaceC3048a.mo12197N(-1585477606);
        Function0<Unit> function02 = (i15 & 4) != 0 ? a.f275172d : function0;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1585477606, i14, -1, "com.eg.securePaymentFields.components.util.autofill (Autofill.kt:24)");
        }
        InterfaceC0095d interfaceC0095d = (InterfaceC0095d) interfaceC3048a.mo12231e(C3448c1.m14923d());
        C0100i c0100i = (C0100i) interfaceC3048a.mo12231e(C3448c1.m14924e());
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
        boolean zMo12268t = interfaceC3048a.mo12268t(autofillType);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O2 == companion.m12453a()) {
            C0099h c0099h = new C0099h(autofillType, null, onFill, 2, null);
            interfaceC3048a.mo12187I(c0099h);
            objMo12199O2 = c0099h;
        }
        C0099h c0099h2 = (C0099h) objMo12199O2;
        C90423g0.m167427g(c0099h2, new b(c0100i, c0099h2, null), interfaceC3048a, C0099h.f407f | 64);
        Modifier modifierM12936a = C3107c.m12936a(C3343t0.m14150a(modifier, new c(c0099h2, function02, interfaceC53449i1)), new d(interfaceC0095d, c0099h2, interfaceC53449i1));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return modifierM12936a;
    }

    /* renamed from: d */
    public static final boolean m214670d(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: e */
    public static final void m214671e(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }
}
