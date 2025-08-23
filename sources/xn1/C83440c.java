package xn1;

import android.content.res.Resources;
import androidx.compose.foundation.relocation.InterfaceC2306b;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.checkout.C9031R;
import du3.C23268a;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.m82;
import p165d1.C21063i;
import p607t1.C71330i;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: FallbackErrorComponent.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0007\u001aQ\u0010\f\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\u001c\b\u0002\u0010\u000b\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0007H\u0001¢\u0006\u0004\b\f\u0010\r\u001a\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0010\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lmd0/m82;", "mmLocation", "Ll2/h;", "bottomSpacing", "topSpacing", "Lkotlin/Function2;", "", "", "", "onButtonClick", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Lmd0/m82;FFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "g", "(Lmd0/m82;Landroidx/compose/runtime/a;I)Ljava/lang/String;", PhoneLaunchActivity.TAG, "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xn1.c */
/* loaded from: classes18.dex */
public final class C83440c {

    /* compiled from: FallbackErrorComponent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.messageModule.newMessageModule.components.FallbackErrorComponentKt$FallbackErrorComponent$2$1$1", m123675f = "FallbackErrorComponent.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: xn1.c$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f344011d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC84103o0 f344012e;

        /* renamed from: f */
        public final /* synthetic */ Function1<Continuation<? super Unit>, Object> f344013f;

        /* compiled from: FallbackErrorComponent.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.messageModule.newMessageModule.components.FallbackErrorComponentKt$FallbackErrorComponent$2$1$1$1", m123675f = "FallbackErrorComponent.kt", m123676l = {78}, m123677m = "invokeSuspend")
        /* renamed from: xn1.c$a$a, reason: collision with other inner class name */
        public static final class C90309a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f344014d;

            /* renamed from: e */
            public final /* synthetic */ Function1<Continuation<? super Unit>, Object> f344015e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C90309a(Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super C90309a> continuation) {
                super(2, continuation);
                this.f344015e = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C90309a(this.f344015e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f344014d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    Function1<Continuation<? super Unit>, Object> function1 = this.f344015e;
                    this.f344014d = 1;
                    if (function1.invoke(this) == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((C90309a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC84103o0 interfaceC84103o0, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f344012e = interfaceC84103o0;
            this.f344013f = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f344012e, this.f344013f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f344011d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C84086k.m264625d(this.f344012e, null, null, new C90309a(this.f344013f, null), 3, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FallbackErrorComponent.kt */
    @Metadata(m122959d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m122960d2 = {"<anonymous>", ""}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.messageModule.newMessageModule.components.FallbackErrorComponentKt$FallbackErrorComponent$scrollToErrorMsg$1$1", m123675f = "FallbackErrorComponent.kt", m123676l = {47}, m123677m = "invokeSuspend")
    /* renamed from: xn1.c$b */
    public static final class b extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f344016d;

        /* renamed from: e */
        public final /* synthetic */ float f344017e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC2306b f344018f;

        /* renamed from: g */
        public final /* synthetic */ C3143y f344019g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(float f14, InterfaceC2306b interfaceC2306b, C3143y c3143y, Continuation<? super b> continuation) {
            super(1, continuation);
            this.f344017e = f14;
            this.f344018f = interfaceC2306b;
            this.f344019g = c3143y;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new b(this.f344017e, this.f344018f, this.f344019g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f344016d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C21063i c21063i = new C21063i(0.0f, 0.0f, 0.0f, this.f344017e * 1.5f);
                InterfaceC2306b interfaceC2306b = this.f344018f;
                this.f344016d = 1;
                if (interfaceC2306b.mo8647a(c21063i, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            this.f344019g.m13095g();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((b) create(continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FallbackErrorComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xn1.c$c */
    public /* synthetic */ class c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f344020a;

        static {
            int[] iArr = new int[m82.values().length];
            try {
                iArr[m82.f195604y.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[m82.f195602w.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[m82.f195605z.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[m82.f195601v.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f344020a = iArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:129:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0196  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m263029c(@org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r21, @org.jetbrains.annotations.NotNull final md0.m82 r22, float r23, float r24, kotlin.jvm.functions.Function2<? super java.lang.String, ? super java.lang.Boolean, kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 768
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xn1.C83440c.m263029c(androidx.compose.ui.Modifier, md0.m82, float, float, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final Unit m263030d(String str, boolean z14) {
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m263031e(Modifier modifier, m82 m82Var, float f14, float f15, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m263029c(modifier, m82Var, f14, f15, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final String m263032f(m82 m82Var, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        String strM223057b;
        interfaceC3048a.mo12271u(-1130675233);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1130675233, i14, -1, "com.eg.shareduicomponents.checkout.messageModule.newMessageModule.components.getErrorHeading (FallbackErrorComponent.kt:95)");
        }
        int i15 = c.f344020a[m82Var.ordinal()];
        if (i15 == 2) {
            interfaceC3048a.mo12271u(-2057895219);
            strM223057b = C71330i.m223057b(C9031R.string.cpm_in_module_error_fallback_heading, interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
        } else if (i15 == 3 || i15 == 4) {
            interfaceC3048a.mo12271u(-2057891011);
            strM223057b = C71330i.m223057b(C9031R.string.something_went_wrong, interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-2057889027);
            strM223057b = C71330i.m223057b(C9031R.string.error_fallback_title, interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return strM223057b;
    }

    /* renamed from: g */
    public static final String m263033g(m82 m82Var, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        String strM223057b;
        interfaceC3048a.mo12271u(-269154140);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-269154140, i14, -1, "com.eg.shareduicomponents.checkout.messageModule.newMessageModule.components.getErrorMessage (FallbackErrorComponent.kt:86)");
        }
        int i15 = c.f344020a[m82Var.ordinal()];
        if (i15 == 2) {
            interfaceC3048a.mo12271u(1006757490);
            strM223057b = C71330i.m223057b(C9031R.string.cpm_in_module_error_fallback_message, interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
        } else if (i15 == 3 || i15 == 4) {
            interfaceC3048a.mo12271u(1006761694);
            strM223057b = C71330i.m223057b(C9031R.string.please_try_again, interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(1006763561);
            strM223057b = C71330i.m223057b(C9031R.string.error_fallback_button_label, interfaceC3048a, 0);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return strM223057b;
    }
}
