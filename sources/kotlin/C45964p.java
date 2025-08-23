package kotlin;

import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.relocation.C2308d;
import androidx.compose.foundation.relocation.InterfaceC2306b;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3113f;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.focus.C3144z;
import androidx.compose.p019ui.focus.InterfaceC3114f0;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18472z;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.p063eg.universal_login.p068ui.C9492R;
import d23.C21199a;
import du3.C23268a;
import f23.InterfaceC26302c;
import gd3.EGDSIconSpotlightAttributes;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53460k2;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52077e;
import o03.ErrorStandardMessageCard;
import o03.Icon;
import org.jetbrains.annotations.NotNull;
import p002a0.C0015k;
import p002a0.InterfaceC0016l;
import p307i2.C33519j;
import p607t1.C71327f;
import p607t1.C71330i;
import p658v0.C76975c;
import pc3.EnumC59868b;
import r03.C63528a;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68177b;
import sb3.EnumC68178c;
import sb3.EnumC68180e;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import v03.C76996b;
import v03.InterfaceC76995a;
import v13.PartialErrorData;
import x03.EnumC81335o0;
import xv3.C84086k;
import xv3.C84143y0;
import xv3.InterfaceC84103o0;

/* compiled from: StandardErrorCard.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a%\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a1\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a'\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a!\u0010\u0013\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\n\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0011\u0010\u0016\u001a\u00020\u0015*\u00020\u0010¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0019\u0010\u0019\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u0012H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0017\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u001c\u0010\u001a\u001a)\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\n\u001a\u00020\tH\u0003¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Lo03/t0;", "Lf23/c;", "viewModel", "Landroidx/compose/ui/Modifier;", "modifier", "", PhoneLaunchActivity.TAG, "(Lo03/t0;Lf23/c;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "errorStandardMessageCard", "Lv13/n;", "errorData", "e", "(Lf23/c;Lo03/t0;Landroidx/compose/ui/Modifier;Lv13/n;Landroidx/compose/runtime/a;II)V", "Lsb3/a;", "l", "(Lf23/c;Lo03/t0;Lv13/n;)Lsb3/a;", "Lo03/b1;", IconElement.JSON_PROPERTY_ICON, "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lo03/b1;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Lpc3/b;", "m", "(Lo03/b1;)Lpc3/b;", "title", "d", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "errorMessage", "b", "Lo03/t0$a;", "dismissAction", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lf23/c;Lo03/t0$a;Lv13/n;Landroidx/compose/runtime/a;I)V", "ui_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: m13.p */
/* loaded from: classes3.dex */
public final class C45964p {

    /* compiled from: StandardErrorCard.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.p$a */
    public static final class a extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC76995a f184681d;

        /* renamed from: e */
        public final /* synthetic */ ErrorStandardMessageCard.Dismiss f184682e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC26302c f184683f;

        /* renamed from: g */
        public final /* synthetic */ PartialErrorData f184684g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC76995a interfaceC76995a, ErrorStandardMessageCard.Dismiss dismiss, InterfaceC26302c interfaceC26302c, PartialErrorData partialErrorData) {
            super(0);
            this.f184681d = interfaceC76995a;
            this.f184682e = dismiss;
            this.f184683f = interfaceC26302c;
            this.f184684g = partialErrorData;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            InterfaceC76995a interfaceC76995a = this.f184681d;
            if (interfaceC76995a != null) {
                C76996b.m241365b(interfaceC76995a, C63528a.m197812c(this.f184682e));
            }
            InterfaceC53449i1<PartialErrorData> interfaceC53449i1 = this.f184683f.getPageState().m241890b().get(this.f184684g.getElementId());
            if (interfaceC53449i1 != null) {
                interfaceC53449i1.setValue(null);
            }
            this.f184683f.getPageState().m241895g().setValue(Boolean.FALSE);
        }
    }

    /* compiled from: StandardErrorCard.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.p$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC26302c f184685d;

        /* renamed from: e */
        public final /* synthetic */ ErrorStandardMessageCard.Dismiss f184686e;

        /* renamed from: f */
        public final /* synthetic */ PartialErrorData f184687f;

        /* renamed from: g */
        public final /* synthetic */ int f184688g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC26302c interfaceC26302c, ErrorStandardMessageCard.Dismiss dismiss, PartialErrorData partialErrorData, int i14) {
            super(2);
            this.f184685d = interfaceC26302c;
            this.f184686e = dismiss;
            this.f184687f = partialErrorData;
            this.f184688g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C45964p.m144785a(this.f184685d, this.f184686e, this.f184687f, interfaceC3048a, C53512x1.m167679a(this.f184688g | 1));
        }
    }

    /* compiled from: StandardErrorCard.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.p$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f184689d;

        /* renamed from: e */
        public final /* synthetic */ int f184690e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, int i14) {
            super(2);
            this.f184689d = str;
            this.f184690e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C45964p.m144786b(this.f184689d, interfaceC3048a, C53512x1.m167679a(this.f184690e | 1));
        }
    }

    /* compiled from: StandardErrorCard.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.p$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Icon f184691d;

        /* renamed from: e */
        public final /* synthetic */ String f184692e;

        /* renamed from: f */
        public final /* synthetic */ int f184693f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Icon icon, String str, int i14) {
            super(2);
            this.f184691d = icon;
            this.f184692e = str;
            this.f184693f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C45964p.m144787c(this.f184691d, this.f184692e, interfaceC3048a, C53512x1.m167679a(this.f184693f | 1));
        }
    }

    /* compiled from: StandardErrorCard.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.p$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f184694d;

        /* renamed from: e */
        public final /* synthetic */ int f184695e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, int i14) {
            super(2);
            this.f184694d = str;
            this.f184695e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C45964p.m144788d(this.f184694d, interfaceC3048a, C53512x1.m167679a(this.f184695e | 1));
        }
    }

    /* compiled from: StandardErrorCard.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/focus/f0;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/focus/f0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: m13.p$f */
    public static final class f extends Lambda implements Function1<InterfaceC3114f0, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC26302c f184696d;

        /* renamed from: e */
        public final /* synthetic */ PartialErrorData f184697e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC84103o0 f184698f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC2306b f184699g;

        /* compiled from: StandardErrorCard.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        @DebugMetadata(m123674c = "com.eg.universal_login.ui.common.component.creation.StandardErrorCardKt$StandardErrorCard$1$1", m123675f = "StandardErrorCard.kt", m123676l = {100, 101}, m123677m = "invokeSuspend")
        /* renamed from: m13.p$f$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f184700d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC2306b f184701e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC2306b interfaceC2306b, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f184701e = interfaceC2306b;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new a(this.f184701e, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x0035, code lost:
            
                if (androidx.compose.foundation.relocation.InterfaceC2306b.m8646b(r7, null, r6, 1, null) == r0) goto L15;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
                /*
                    r6 = this;
                    java.lang.Object r0 = du3.C23268a.m68194g()
                    int r1 = r6.f184700d
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L1e
                    if (r1 == r3) goto L1a
                    if (r1 != r2) goto L12
                    kotlin.ResultKt.m122984b(r7)
                    goto L38
                L12:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L1a:
                    kotlin.ResultKt.m122984b(r7)
                    goto L2c
                L1e:
                    kotlin.ResultKt.m122984b(r7)
                    r6.f184700d = r3
                    r4 = 300(0x12c, double:1.48E-321)
                    java.lang.Object r7 = xv3.C84143y0.m264760b(r4, r6)
                    if (r7 != r0) goto L2c
                    goto L37
                L2c:
                    androidx.compose.foundation.relocation.b r7 = r6.f184701e
                    r6.f184700d = r2
                    r1 = 0
                    java.lang.Object r6 = androidx.compose.foundation.relocation.InterfaceC2306b.m8646b(r7, r1, r6, r3, r1)
                    if (r6 != r0) goto L38
                L37:
                    return r0
                L38:
                    kotlin.Unit r6 = kotlin.Unit.f159932a
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.C45964p.f.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(InterfaceC26302c interfaceC26302c, PartialErrorData partialErrorData, InterfaceC84103o0 interfaceC84103o0, InterfaceC2306b interfaceC2306b) {
            super(1);
            this.f184696d = interfaceC26302c;
            this.f184697e = partialErrorData;
            this.f184698f = interfaceC84103o0;
            this.f184699g = interfaceC2306b;
        }

        /* renamed from: a */
        public final void m144798a(@NotNull InterfaceC3114f0 it) {
            Intrinsics.checkNotNullParameter(it, "it");
            InterfaceC53449i1<PartialErrorData> interfaceC53449i1 = this.f184696d.getPageState().m241890b().get(this.f184697e.getElementId());
            if ((interfaceC53449i1 != null ? interfaceC53449i1.getValue() : null) != null) {
                C84086k.m264625d(this.f184698f, null, null, new a(this.f184699g, null), 3, null);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3114f0 interfaceC3114f0) {
            m144798a(interfaceC3114f0);
            return Unit.f159932a;
        }
    }

    /* compiled from: StandardErrorCard.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.eg.universal_login.ui.common.component.creation.StandardErrorCardKt$StandardErrorCard$2$1", m123675f = "StandardErrorCard.kt", m123676l = {107}, m123677m = "invokeSuspend")
    /* renamed from: m13.p$g */
    public static final class g extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f184702d;

        /* renamed from: e */
        public final /* synthetic */ C3143y f184703e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(C3143y c3143y, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f184703e = c3143y;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new g(this.f184703e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f184702d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                this.f184702d = 1;
                if (C84143y0.m264760b(400L, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            this.f184703e.m13095g();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((g) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: StandardErrorCard.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.p$h */
    public static final class h extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC26302c f184704d;

        /* renamed from: e */
        public final /* synthetic */ ErrorStandardMessageCard f184705e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f184706f;

        /* renamed from: g */
        public final /* synthetic */ PartialErrorData f184707g;

        /* renamed from: h */
        public final /* synthetic */ int f184708h;

        /* renamed from: i */
        public final /* synthetic */ int f184709i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(InterfaceC26302c interfaceC26302c, ErrorStandardMessageCard errorStandardMessageCard, Modifier modifier, PartialErrorData partialErrorData, int i14, int i15) {
            super(2);
            this.f184704d = interfaceC26302c;
            this.f184705e = errorStandardMessageCard;
            this.f184706f = modifier;
            this.f184707g = partialErrorData;
            this.f184708h = i14;
            this.f184709i = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C45964p.m144789e(this.f184704d, this.f184705e, this.f184706f, this.f184707g, interfaceC3048a, C53512x1.m167679a(this.f184708h | 1), this.f184709i);
        }
    }

    /* compiled from: StandardErrorCard.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.p$i */
    public static final class i extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ErrorStandardMessageCard f184710d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC26302c f184711e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f184712f;

        /* renamed from: g */
        public final /* synthetic */ int f184713g;

        /* renamed from: h */
        public final /* synthetic */ int f184714h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(ErrorStandardMessageCard errorStandardMessageCard, InterfaceC26302c interfaceC26302c, Modifier modifier, int i14, int i15) {
            super(2);
            this.f184710d = errorStandardMessageCard;
            this.f184711e = interfaceC26302c;
            this.f184712f = modifier;
            this.f184713g = i14;
            this.f184714h = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C45964p.m144790f(this.f184710d, this.f184711e, this.f184712f, interfaceC3048a, C53512x1.m167679a(this.f184713g | 1), this.f184714h);
        }
    }

    /* compiled from: StandardErrorCard.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.p$j */
    public /* synthetic */ class j {

        /* renamed from: a */
        public static final /* synthetic */ int[] f184715a;

        static {
            int[] iArr = new int[EnumC81335o0.values().length];
            try {
                iArr[EnumC81335o0.f335965h.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC81335o0.f335968k.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC81335o0.f335967j.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f184715a = iArr;
        }
    }

    /* compiled from: StandardErrorCard.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: m13.p$k */
    public static final class k extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ErrorStandardMessageCard f184716d;

        /* renamed from: e */
        public final /* synthetic */ PartialErrorData f184717e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC26302c f184718f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(ErrorStandardMessageCard errorStandardMessageCard, PartialErrorData partialErrorData, InterfaceC26302c interfaceC26302c) {
            super(2);
            this.f184716d = errorStandardMessageCard;
            this.f184717e = partialErrorData;
            this.f184718f = interfaceC26302c;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(142455120, i14, -1, "com.eg.universal_login.ui.common.component.creation.getEGDSCardAttributes.<anonymous> (StandardErrorCard.kt:123)");
            }
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12806i = companion.m12806i();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM7561E = C2043r1.m7561E(companion2, null, false, 3, null);
            ErrorStandardMessageCard errorStandardMessageCard = this.f184716d;
            PartialErrorData partialErrorData = this.f184717e;
            InterfaceC26302c interfaceC26302c = this.f184718f;
            interfaceC3048a.mo12197N(693286680);
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), cVarM12806i, interfaceC3048a, 48);
            interfaceC3048a.mo12197N(-1323940314);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13981d = C3297c0.m13981d(modifierM7561E);
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            function3M13981d.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048a)), interfaceC3048a, 0);
            interfaceC3048a.mo12197N(2058660585);
            C2038p1 c2038p1 = C2038p1.f10238a;
            InterfaceC3070c interfaceC3070cM12802e = companion.m12802e();
            Modifier modifierMo7513c = c2038p1.mo7513c(C1998d1.m7352o(companion2, 0.0f, 0.0f, C18518c.f60317a.m48163H0(interfaceC3048a, C18518c.f60318b), 0.0f, 11, null), companion.m12806i());
            interfaceC3048a.mo12197N(733328855);
            InterfaceC3321k0 interfaceC3321k0M7209j = BoxKt.m7209j(interfaceC3070cM12802e, false, interfaceC3048a, 6);
            interfaceC3048a.mo12197N(-1323940314);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13981d2 = C3297c0.m13981d(modifierMo7513c);
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7209j, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            function3M13981d2.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048a)), interfaceC3048a, 0);
            interfaceC3048a.mo12197N(2058660585);
            C2024l c2024l = C2024l.f10204a;
            ErrorStandardMessageCard.Graphic graphic = errorStandardMessageCard.getGraphic();
            C45964p.m144787c(graphic != null ? graphic.getIcon() : null, C71330i.m223057b(C9492R.string.ul_error_card_image_icon_description, interfaceC3048a, 0), interfaceC3048a, 8);
            interfaceC3048a.mo12221Z();
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12221Z();
            interfaceC3048a.mo12221Z();
            Modifier modifierM7573h = C2043r1.m7573h(companion2, 0.0f, 1, null);
            interfaceC3048a.mo12197N(-483455358);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion.m12808k(), interfaceC3048a, 0);
            interfaceC3048a.mo12197N(-1323940314);
            int iM167445a3 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a.mo12239i();
            Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
            Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13981d3 = C3297c0.m13981d(modifierM7573h);
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a3);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            function3M13981d3.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048a)), interfaceC3048a, 0);
            interfaceC3048a.mo12197N(2058660585);
            C2044s c2044s = C2044s.f10280a;
            C45964p.m144788d(partialErrorData.getErrorHeading(), interfaceC3048a, 0);
            C45964p.m144786b(partialErrorData.getErrorMessage(), interfaceC3048a, 0);
            C45964p.m144785a(interfaceC26302c, errorStandardMessageCard.getDismiss(), partialErrorData, interfaceC3048a, 64);
            interfaceC3048a.mo12221Z();
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12221Z();
            interfaceC3048a.mo12221Z();
            interfaceC3048a.mo12221Z();
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12221Z();
            interfaceC3048a.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* renamed from: a */
    public static final void m144785a(InterfaceC26302c interfaceC26302c, ErrorStandardMessageCard.Dismiss dismiss, PartialErrorData partialErrorData, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-438064261);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-438064261, i14, -1, "com.eg.universal_login.ui.common.component.creation.ErrorAction (StandardErrorCard.kt:210)");
        }
        if (dismiss != null) {
            InterfaceC76995a interfaceC76995a = (InterfaceC76995a) interfaceC3048aMo12172C.mo12231e(C21199a.m62288a());
            String label = dismiss.getDismissAction().getLabel();
            if (label == null) {
                label = "";
            }
            C18409b0.m45711a(new AbstractC72106j.c(label, EnumC72105i.f289077h, false, false, 0.0f, 0, null, 124, null), C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C71327f.m223050a(C9492R.dimen.sizing__2x, interfaceC3048aMo12172C, 0), 0.0f, 0.0f, 13, null), "STANDARD_ERROR_CARD_ACTION"), new a(interfaceC76995a, dismiss, interfaceC26302c, partialErrorData), false, interfaceC3048aMo12172C, AbstractC72106j.c.f289105k, 8);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new b(interfaceC26302c, dismiss, partialErrorData, i14));
        }
    }

    /* renamed from: b */
    public static final void m144786b(String str, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        String str2;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1528976501);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 11) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str2 = str;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1528976501, i15, -1, "com.eg.universal_login.ui.common.component.creation.ErrorDescription (StandardErrorCard.kt:192)");
            }
            EGDSTypographyAttributes eGDSTypographyAttributes = new EGDSTypographyAttributes(str, null, true, null, null, 0, 58, null);
            str2 = str;
            AbstractC52077e.p pVar = AbstractC52077e.p.f208300b;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18400a1.m45685a(C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C71327f.m223050a(C9492R.dimen.sizing__0x__half, interfaceC3048aMo12172C, 0), 0.0f, 0.0f, 13, null), "STANDARD_ERROR_CARD_MESSAGE"), eGDSTypographyAttributes, pVar, interfaceC3048a2, (AbstractC52077e.p.f208309k << 6) | (EGDSTypographyAttributes.f58720g << 3), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new c(str2, i14));
        }
    }

    /* renamed from: c */
    public static final void m144787c(Icon icon, String str, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1284056925);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1284056925, i14, -1, "com.eg.universal_login.ui.common.component.creation.ErrorIcon (StandardErrorCard.kt:155)");
        }
        if (icon != null) {
            int i15 = C9492R.drawable.icon__error;
            EnumC59868b enumC59868bM144797m = m144797m(icon);
            Boolean withBackground = icon.getWithBackground();
            C18472z.m46564b(new EGDSIconSpotlightAttributes(i15, withBackground != null ? withBackground.booleanValue() : false, str, enumC59868bM144797m), C3519q2.m15206a(Modifier.INSTANCE, "STANDARD_ERROR_CARD_ICON"), interfaceC3048aMo12172C, 0, 0);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new d(icon, str, i14));
        }
    }

    /* renamed from: d */
    public static final void m144788d(String str, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1625864623);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 11) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1625864623, i15, -1, "com.eg.universal_login.ui.common.component.creation.ErrorTitle (StandardErrorCard.kt:177)");
            }
            if (str == null || str.length() == 0) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                EGDSTypographyAttributes eGDSTypographyAttributes = new EGDSTypographyAttributes(str, null, true, null, C33519j.m99518h(C33519j.INSTANCE.m99530f()), 0, 42, null);
                AbstractC52077e.i iVar = AbstractC52077e.i.f208233b;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C18400a1.m45685a(C3519q2.m15206a(Modifier.INSTANCE, "STANDARD_ERROR_CARD_TITLE"), eGDSTypographyAttributes, iVar, interfaceC3048a2, (AbstractC52077e.i.f208242k << 6) | (EGDSTypographyAttributes.f58720g << 3), 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new e(str, i14));
        }
    }

    /* renamed from: e */
    public static final void m144789e(InterfaceC26302c interfaceC26302c, ErrorStandardMessageCard errorStandardMessageCard, Modifier modifier, PartialErrorData partialErrorData, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1774695713);
        Modifier modifier2 = (i15 & 4) != 0 ? Modifier.INSTANCE : modifier;
        if (C3049b.m12463J()) {
            i16 = i14;
            C3049b.m12472S(-1774695713, i16, -1, "com.eg.universal_login.ui.common.component.creation.StandardErrorCard (StandardErrorCard.kt:84)");
        } else {
            i16 = i14;
        }
        interfaceC3048aMo12172C.mo12197N(-2066321318);
        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = C2308d.m8649a();
            interfaceC3048aMo12172C.mo12187I(objMo12199O);
        }
        InterfaceC2306b interfaceC2306b = (InterfaceC2306b) objMo12199O;
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12197N(773894976);
        interfaceC3048aMo12172C.mo12197N(-492369756);
        Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
        if (objMo12199O2 == companion.m12453a()) {
            C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
            interfaceC3048aMo12172C.mo12187I(c53498u);
            objMo12199O2 = c53498u;
        }
        interfaceC3048aMo12172C.mo12221Z();
        InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O2).getCoroutineScope();
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12197N(-2066321205);
        Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
        if (objMo12199O3 == companion.m12453a()) {
            objMo12199O3 = new C3143y();
            interfaceC3048aMo12172C.mo12187I(objMo12199O3);
        }
        C3143y c3143y = (C3143y) objMo12199O3;
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12197N(-2066321147);
        Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
        if (objMo12199O4 == companion.m12453a()) {
            objMo12199O4 = C0015k.m16a();
            interfaceC3048aMo12172C.mo12187I(objMo12199O4);
        }
        interfaceC3048aMo12172C.mo12221Z();
        C18436j.m46018h(m144796l(interfaceC26302c, errorStandardMessageCard, partialErrorData), C3113f.m12971a(C3144z.m13102a(FocusableKt.m6657c(C2308d.m8650b(C2043r1.m7573h(modifier2, 0.0f, 1, null), interfaceC2306b), false, (InterfaceC0016l) objMo12199O4, 1, null), c3143y), new f(interfaceC26302c, partialErrorData, coroutineScope, interfaceC2306b)), null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i, 4);
        Unit unit = Unit.f159932a;
        interfaceC3048aMo12172C.mo12197N(-2066320449);
        Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
        if (objMo12199O5 == companion.m12453a()) {
            objMo12199O5 = new g(c3143y, null);
            interfaceC3048aMo12172C.mo12187I(objMo12199O5);
        }
        interfaceC3048aMo12172C.mo12221Z();
        C90423g0.m167427g(unit, (Function2) objMo12199O5, interfaceC3048aMo12172C, 70);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new h(interfaceC26302c, errorStandardMessageCard, modifier2, partialErrorData, i16, i15));
        }
    }

    /* renamed from: f */
    public static final void m144790f(@NotNull ErrorStandardMessageCard errorStandardMessageCard, @NotNull InterfaceC26302c viewModel, Modifier modifier, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        String egdsElementId;
        Intrinsics.checkNotNullParameter(errorStandardMessageCard, "<this>");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1947388423);
        if ((i15 & 2) != 0) {
            modifier = Modifier.INSTANCE;
        }
        Modifier modifier2 = modifier;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1947388423, i14, -1, "com.eg.universal_login.ui.common.component.creation.ToStandardErrorCard (StandardErrorCard.kt:60)");
        }
        if (!viewModel.getPageState().m241890b().containsKey(errorStandardMessageCard.getEgdsElementId()) && (egdsElementId = errorStandardMessageCard.getEgdsElementId()) != null) {
            viewModel.getPageState().m241890b().put(egdsElementId, C53513x2.m167685f(null, null, 2, null));
        }
        InterfaceC53449i1<PartialErrorData> interfaceC53449i1 = viewModel.getPageState().m241890b().get(errorStandardMessageCard.getEgdsElementId());
        PartialErrorData value = interfaceC53449i1 != null ? interfaceC53449i1.getValue() : null;
        if (value != null) {
            m144789e(viewModel, errorStandardMessageCard, C3519q2.m15206a(modifier2, "STANDARD_ERROR_CARD"), value, interfaceC3048aMo12172C, ((i14 >> 3) & 14) | 64, 0);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new i(errorStandardMessageCard, viewModel, modifier2, i14, i15));
        }
    }

    /* renamed from: l */
    public static final EGDSCardAttributes m144796l(InterfaceC26302c interfaceC26302c, ErrorStandardMessageCard errorStandardMessageCard, PartialErrorData partialErrorData) {
        EnumC68178c enumC68178c = EnumC68178c.f272728e;
        return new EGDSCardAttributes(new EGDSCardContent(true, EnumC68180e.f272738d, C76975c.m241306c(142455120, true, new k(errorStandardMessageCard, partialErrorData, interfaceC26302c))), EnumC68177b.f272713e, null, null, enumC68178c, false, false, 108, null);
    }

    @NotNull
    /* renamed from: m */
    public static final EnumC59868b m144797m(@NotNull Icon icon) {
        Intrinsics.checkNotNullParameter(icon, "<this>");
        EnumC81335o0 theme = icon.getTheme();
        int i14 = theme == null ? -1 : j.f184715a[theme.ordinal()];
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? EnumC59868b.f237987i : EnumC59868b.f237986h : EnumC59868b.f237985g : EnumC59868b.f237984f;
    }
}
