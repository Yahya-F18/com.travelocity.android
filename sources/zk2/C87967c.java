package zk2;

import android.content.Context;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p163d.C21019c;
import p163d.C21024h;
import p255g.C28657l;
import xv3.InterfaceC84103o0;

/* compiled from: HandleRequestPermission.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a]\u0010\r\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\nH\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"", "permission", "Lzk2/d;", "handler", "Ln0/i1;", "", "trigger", "Lkotlin/Function1;", "", "onResult", "Lkotlin/Function0;", "onPromptAvailableAction", "onPromptNotAvailableAction", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Lzk2/d;Ln0/i1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zk2.c */
/* loaded from: classes2.dex */
public final class C87967c {

    /* compiled from: HandleRequestPermission.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.permissions.HandleRequestPermissionKt$HandleRequestPermission$1$1", m123675f = "HandleRequestPermission.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: zk2.c$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f364055d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f364056e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC87968d f364057f;

        /* renamed from: g */
        public final /* synthetic */ String f364058g;

        /* renamed from: h */
        public final /* synthetic */ Context f364059h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f364060i;

        /* renamed from: j */
        public final /* synthetic */ C21024h<String, Boolean> f364061j;

        /* renamed from: k */
        public final /* synthetic */ Function0<Unit> f364062k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC87968d interfaceC87968d, String str, Context context, Function0<Unit> function0, C21024h<String, Boolean> c21024h, Function0<Unit> function02, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f364056e = interfaceC53449i1;
            this.f364057f = interfaceC87968d;
            this.f364058g = str;
            this.f364059h = context;
            this.f364060i = function0;
            this.f364061j = c21024h;
            this.f364062k = function02;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f364056e, this.f364057f, this.f364058g, this.f364059h, this.f364060i, this.f364061j, this.f364062k, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f364055d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f364056e.getValue().booleanValue()) {
                this.f364057f.onPermissionRequested(this.f364058g, this.f364059h);
                if (this.f364057f.shouldShowPermissionPrompt("android.permission.POST_NOTIFICATIONS", this.f364059h)) {
                    this.f364060i.invoke();
                    this.f364061j.m77483a(this.f364058g);
                } else {
                    this.f364062k.invoke();
                }
            }
            this.f364056e.setValue(Boxing.m123669a(false));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: c */
    public static final void m276698c(@NotNull final String permission, @NotNull final InterfaceC87968d handler, @NotNull final InterfaceC53449i1<Boolean> trigger, @NotNull final Function1<? super Boolean, Unit> onResult, @NotNull final Function0<Unit> onPromptAvailableAction, @NotNull final Function0<Unit> onPromptNotAvailableAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(permission, "permission");
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        Intrinsics.checkNotNullParameter(onPromptAvailableAction, "onPromptAvailableAction");
        Intrinsics.checkNotNullParameter(onPromptNotAvailableAction, "onPromptNotAvailableAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1943243680);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(permission) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(handler) : interfaceC3048aMo12172C.mo12203Q(handler) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(trigger) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onResult) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onPromptAvailableAction) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onPromptNotAvailableAction) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1943243680, i15, -1, "com.eg.shareduicomponents.permissions.HandleRequestPermission (HandleRequestPermission.kt:18)");
            }
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            C28657l c28657l = new C28657l();
            interfaceC3048aMo12172C.mo12271u(-1228855041);
            int i16 = i15 & 112;
            int i17 = i15 & 14;
            boolean zMo12203Q = ((i15 & 7168) == 2048) | (i16 == 32 || ((i15 & 64) != 0 && interfaceC3048aMo12172C.mo12203Q(handler))) | (i17 == 4) | interfaceC3048aMo12172C.mo12203Q(context);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: zk2.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C87967c.m276699d(onResult, handler, permission, context, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C21024h c21024hM61603a = C21019c.m61603a(c28657l, (Function1) objMo12199O, interfaceC3048aMo12172C, 0);
            Boolean value = trigger.getValue();
            interfaceC3048aMo12172C.mo12271u(-1228849915);
            boolean zMo12203Q2 = ((i15 & 896) == 256) | (i16 == 32 || ((i15 & 64) != 0 && interfaceC3048aMo12172C.mo12203Q(handler))) | (i17 == 4) | interfaceC3048aMo12172C.mo12203Q(context) | ((57344 & i15) == 16384) | interfaceC3048aMo12172C.mo12203Q(c21024hM61603a) | ((i15 & 458752) == 131072);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                a aVar = new a(trigger, handler, permission, context, onPromptAvailableAction, c21024hM61603a, onPromptNotAvailableAction, null);
                interfaceC3048aMo12172C.mo12187I(aVar);
                objMo12199O2 = aVar;
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(value, (Function2) objMo12199O2, interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zk2.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C87967c.m276700e(permission, handler, trigger, onResult, onPromptAvailableAction, onPromptNotAvailableAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m276699d(Function1 function1, InterfaceC87968d interfaceC87968d, String str, Context context, boolean z14) {
        function1.invoke(Boolean.valueOf(z14));
        interfaceC87968d.onPermissionResult(str, z14, context);
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m276700e(String str, InterfaceC87968d interfaceC87968d, InterfaceC53449i1 interfaceC53449i1, Function1 function1, Function0 function0, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m276698c(str, interfaceC87968d, interfaceC53449i1, function1, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
