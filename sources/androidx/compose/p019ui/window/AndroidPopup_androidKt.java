package androidx.compose.p019ui.window;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3073a;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.C3351x0;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.AbstractC53500u1;
import kotlin.C53423d0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53482q;
import kotlin.C53512x1;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p396l2.C42767p;
import p396l2.C42769r;
import p396l2.EnumC42771t;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import xv3.InterfaceC84103o0;

/* compiled from: AndroidPopup.android.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u001aP\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u001aA\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0013\u0010\u0019\u001a\u00020\u0010*\u00020\u0018H\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001b\u0010\u001c\u001a\u00020\u0015*\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0013\u0010 \u001a\u00020\u001f*\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!\" \u0010'\u001a\b\u0012\u0004\u0012\u00020#0\"8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010$\u001a\u0004\b%\u0010&\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006)²\u0006\u0012\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\nX\u008a\u0084\u0002"}, m122960d2 = {"Landroidx/compose/ui/c;", "alignment", "Ll2/n;", "offset", "Lkotlin/Function0;", "", "onDismissRequest", "Landroidx/compose/ui/window/n;", "properties", "content", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/c;JLkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/n;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/ui/window/m;", "popupPositionProvider", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/window/m;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/n;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "", "focusable", "Landroidx/compose/ui/window/o;", "securePolicy", "clippingEnabled", "", "h", "(ZLandroidx/compose/ui/window/o;Z)I", "Landroid/view/View;", "j", "(Landroid/view/View;)Z", "isParentFlagSecureEnabled", "i", "(Landroidx/compose/ui/window/n;Z)I", "Landroid/graphics/Rect;", "Ll2/p;", "k", "(Landroid/graphics/Rect;)Ll2/p;", "Ln0/u1;", "", "Ln0/u1;", "getLocalPopupTestTag", "()Ln0/u1;", "LocalPopupTestTag", "currentContent", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes.dex */
public final class AndroidPopup_androidKt {

    /* renamed from: a */
    @NotNull
    public static final AbstractC53500u1<String> f20056a = C53482q.m167588d(null, C3608a.f20064d, 1, null);

    /* compiled from: AndroidPopup.android.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.window.AndroidPopup_androidKt$a */
    public static final class C3608a extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final C3608a f20064d = new C3608a();

        public C3608a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "DEFAULT_TEST_TAG";
        }
    }

    /* compiled from: AndroidPopup.android.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.window.AndroidPopup_androidKt$b */
    public static final class C3609b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC3070c f20065d;

        /* renamed from: e */
        public final /* synthetic */ long f20066e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f20067f;

        /* renamed from: g */
        public final /* synthetic */ C3640n f20068g;

        /* renamed from: h */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f20069h;

        /* renamed from: i */
        public final /* synthetic */ int f20070i;

        /* renamed from: j */
        public final /* synthetic */ int f20071j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C3609b(InterfaceC3070c interfaceC3070c, long j14, Function0<Unit> function0, C3640n c3640n, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14, int i15) {
            super(2);
            this.f20065d = interfaceC3070c;
            this.f20066e = j14;
            this.f20067f = function0;
            this.f20068g = c3640n;
            this.f20069h = function2;
            this.f20070i = i14;
            this.f20071j = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            AndroidPopup_androidKt.m15493c(this.f20065d, this.f20066e, this.f20067f, this.f20068g, this.f20069h, interfaceC3048a, C53512x1.m167679a(this.f20070i | 1), this.f20071j);
        }
    }

    /* compiled from: AndroidPopup.android.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ln0/d0;", "Ln0/c0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ln0/d0;)Ln0/c0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.ui.window.AndroidPopup_androidKt$c */
    public static final class C3610c extends Lambda implements Function1<C53423d0, InterfaceC53418c0> {

        /* renamed from: d */
        public final /* synthetic */ PopupLayout f20072d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f20073e;

        /* renamed from: f */
        public final /* synthetic */ C3640n f20074f;

        /* renamed from: g */
        public final /* synthetic */ String f20075g;

        /* renamed from: h */
        public final /* synthetic */ EnumC42771t f20076h;

        /* compiled from: Effects.kt */
        @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"androidx/compose/ui/window/AndroidPopup_androidKt$c$a", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: androidx.compose.ui.window.AndroidPopup_androidKt$c$a */
        public static final class a implements InterfaceC53418c0 {

            /* renamed from: a */
            public final /* synthetic */ PopupLayout f20077a;

            public a(PopupLayout popupLayout) {
                this.f20077a = popupLayout;
            }

            @Override // kotlin.InterfaceC53418c0
            public void dispose() {
                this.f20077a.disposeComposition();
                this.f20077a.m15517c();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3610c(PopupLayout popupLayout, Function0<Unit> function0, C3640n c3640n, String str, EnumC42771t enumC42771t) {
            super(1);
            this.f20072d = popupLayout;
            this.f20073e = function0;
            this.f20074f = c3640n;
            this.f20075g = str;
            this.f20076h = enumC42771t;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC53418c0 invoke(@NotNull C53423d0 c53423d0) {
            this.f20072d.m15522h();
            this.f20072d.m15524j(this.f20073e, this.f20074f, this.f20075g, this.f20076h);
            return new a(this.f20072d);
        }
    }

    /* compiled from: AndroidPopup.android.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.window.AndroidPopup_androidKt$d */
    public static final class C3611d extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ PopupLayout f20078d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f20079e;

        /* renamed from: f */
        public final /* synthetic */ C3640n f20080f;

        /* renamed from: g */
        public final /* synthetic */ String f20081g;

        /* renamed from: h */
        public final /* synthetic */ EnumC42771t f20082h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3611d(PopupLayout popupLayout, Function0<Unit> function0, C3640n c3640n, String str, EnumC42771t enumC42771t) {
            super(0);
            this.f20078d = popupLayout;
            this.f20079e = function0;
            this.f20080f = c3640n;
            this.f20081g = str;
            this.f20082h = enumC42771t;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f20078d.m15524j(this.f20079e, this.f20080f, this.f20081g, this.f20082h);
        }
    }

    /* compiled from: AndroidPopup.android.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.ui.window.AndroidPopup_androidKt$Popup$5$1", m123675f = "AndroidPopup.android.kt", m123676l = {377}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.ui.window.AndroidPopup_androidKt$f */
    public static final class C3613f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f20085d;

        /* renamed from: e */
        public /* synthetic */ Object f20086e;

        /* renamed from: f */
        public final /* synthetic */ PopupLayout f20087f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3613f(PopupLayout popupLayout, Continuation<? super C3613f> continuation) {
            super(2, continuation);
            this.f20087f = popupLayout;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            C3613f c3613f = new C3613f(this.f20087f, continuation);
            c3613f.f20086e = obj;
            return c3613f;
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0029  */
        /* JADX WARN: Removed duplicated region for block: B:15:0x003c  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0033 -> B:14:0x0036). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r4) {
            /*
                r3 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r3.f20085d
                r2 = 1
                if (r1 == 0) goto L1b
                if (r1 != r2) goto L13
                java.lang.Object r1 = r3.f20086e
                xv3.o0 r1 = (xv3.InterfaceC84103o0) r1
                kotlin.ResultKt.m122984b(r4)
                goto L36
            L13:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L1b:
                kotlin.ResultKt.m122984b(r4)
                java.lang.Object r4 = r3.f20086e
                xv3.o0 r4 = (xv3.InterfaceC84103o0) r4
                r1 = r4
            L23:
                boolean r4 = xv3.C84107p0.m264720g(r1)
                if (r4 == 0) goto L3c
                androidx.compose.ui.window.AndroidPopup_androidKt$f$a r4 = androidx.compose.p019ui.window.AndroidPopup_androidKt.C3613f.a.f20088d
                r3.f20086e = r1
                r3.f20085d = r2
                java.lang.Object r4 = androidx.compose.p019ui.platform.C3503n1.m15165a(r4, r3)
                if (r4 != r0) goto L36
                return r0
            L36:
                androidx.compose.ui.window.PopupLayout r4 = r3.f20087f
                r4.m15520f()
                goto L23
            L3c:
                kotlin.Unit r3 = kotlin.Unit.f159932a
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p019ui.window.AndroidPopup_androidKt.C3613f.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C3613f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* compiled from: AndroidPopup.android.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.ui.window.AndroidPopup_androidKt$f$a */
        public static final class a extends Lambda implements Function1<Long, Unit> {

            /* renamed from: d */
            public static final a f20088d = new a();

            public a() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Long l14) {
                m15508a(l14.longValue());
                return Unit.f159932a;
            }

            /* renamed from: a */
            public final void m15508a(long j14) {
            }
        }
    }

    /* compiled from: AndroidPopup.android.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/layout/w;", "childCoordinates", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/w;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.window.AndroidPopup_androidKt$g */
    public static final class C3614g extends Lambda implements Function1<InterfaceC3348w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PopupLayout f20089d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3614g(PopupLayout popupLayout) {
            super(1);
            this.f20089d = popupLayout;
        }

        /* renamed from: a */
        public final void m15509a(@NotNull InterfaceC3348w interfaceC3348w) {
            InterfaceC3348w interfaceC3348wMo14055k0 = interfaceC3348w.mo14055k0();
            Intrinsics.m123812g(interfaceC3348wMo14055k0);
            this.f20089d.m15526l(interfaceC3348wMo14055k0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3348w interfaceC3348w) {
            m15509a(interfaceC3348w);
            return Unit.f159932a;
        }
    }

    /* compiled from: AndroidPopup.android.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.window.AndroidPopup_androidKt$h */
    public static final class C3615h extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC3639m f20090d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f20091e;

        /* renamed from: f */
        public final /* synthetic */ C3640n f20092f;

        /* renamed from: g */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f20093g;

        /* renamed from: h */
        public final /* synthetic */ int f20094h;

        /* renamed from: i */
        public final /* synthetic */ int f20095i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C3615h(InterfaceC3639m interfaceC3639m, Function0<Unit> function0, C3640n c3640n, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14, int i15) {
            super(2);
            this.f20090d = interfaceC3639m;
            this.f20091e = function0;
            this.f20092f = c3640n;
            this.f20093g = function2;
            this.f20094h = i14;
            this.f20095i = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            AndroidPopup_androidKt.m15491a(this.f20090d, this.f20091e, this.f20092f, this.f20093g, interfaceC3048a, C53512x1.m167679a(this.f20094h | 1), this.f20095i);
        }
    }

    /* compiled from: AndroidPopup.android.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ljava/util/UUID;", "kotlin.jvm.PlatformType", "g", "()Ljava/util/UUID;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.window.AndroidPopup_androidKt$i */
    public static final class C3616i extends Lambda implements Function0<UUID> {

        /* renamed from: d */
        public static final C3616i f20096d = new C3616i();

        public C3616i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final UUID invoke() {
            return UUID.randomUUID();
        }
    }

    /* compiled from: AndroidPopup.android.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.ui.window.AndroidPopup_androidKt$j */
    public static final class C3617j extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PopupLayout f20097d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53426d3<Function2<InterfaceC3048a, Integer, Unit>> f20098e;

        /* compiled from: AndroidPopup.android.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.ui.window.AndroidPopup_androidKt$j$a */
        public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public static final a f20099d = new a();

            public a() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                invoke2(interfaceC77038w);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC77038w interfaceC77038w) {
                C77035t.m241616R(interfaceC77038w);
            }
        }

        /* compiled from: AndroidPopup.android.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ll2/r;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.ui.window.AndroidPopup_androidKt$j$b */
        public static final class b extends Lambda implements Function1<C42769r, Unit> {

            /* renamed from: d */
            public final /* synthetic */ PopupLayout f20100d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(PopupLayout popupLayout) {
                super(1);
                this.f20100d = popupLayout;
            }

            /* renamed from: a */
            public final void m15511a(long j14) {
                this.f20100d.m279802setPopupContentSizefhxjrPA(C42769r.m134841b(j14));
                this.f20100d.m15528n();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C42769r c42769r) {
                m15511a(c42769r.getPackedValue());
                return Unit.f159932a;
            }
        }

        /* compiled from: AndroidPopup.android.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.ui.window.AndroidPopup_androidKt$j$c */
        public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53426d3<Function2<InterfaceC3048a, Integer, Unit>> f20101d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public c(InterfaceC53426d3<? extends Function2<? super InterfaceC3048a, ? super Integer, Unit>> interfaceC53426d3) {
                super(2);
                this.f20101d = interfaceC53426d3;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(606497925, i14, -1, "androidx.compose.ui.window.Popup.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AndroidPopup.android.kt:332)");
                }
                AndroidPopup_androidKt.m15492b(this.f20101d).invoke(interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C3617j(PopupLayout popupLayout, InterfaceC53426d3<? extends Function2<? super InterfaceC3048a, ? super Integer, Unit>> interfaceC53426d3) {
            super(2);
            this.f20097d = popupLayout;
            this.f20098e = interfaceC53426d3;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1302892335, i14, -1, "androidx.compose.ui.window.Popup.<anonymous>.<anonymous>.<anonymous> (AndroidPopup.android.kt:321)");
            }
            Modifier modifierM241498f = C77028m.m241498f(Modifier.INSTANCE, false, a.f20099d, 1, null);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f20097d);
            PopupLayout popupLayout = this.f20097d;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new b(popupLayout);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Modifier modifierM12816a = C3073a.m12816a(C3351x0.m14163a(modifierM241498f, (Function1) objMo12199O), this.f20097d.getCanCalculatePosition() ? 1.0f : 0.0f);
            InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(606497925, true, new c(this.f20098e), interfaceC3048a, 54);
            AndroidPopup_androidKt$SimpleStack$1 androidPopup_androidKt$SimpleStack$1 = new InterfaceC3321k0() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$SimpleStack$1

                /* compiled from: AndroidPopup.android.kt */
                @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
                @SourceDebugExtension
                /* renamed from: androidx.compose.ui.window.AndroidPopup_androidKt$SimpleStack$1$b */
                public static final class C3606b extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

                    /* renamed from: d */
                    public final /* synthetic */ AbstractC3298c1 f20062d;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C3606b(AbstractC3298c1 abstractC3298c1) {
                        super(1);
                        this.f20062d = abstractC3298c1;
                    }

                    /* renamed from: a */
                    public final void m15504a(@NotNull AbstractC3298c1.a aVar) {
                        AbstractC3298c1.a.m14006m(aVar, this.f20062d, 0, 0, 0.0f, 4, null);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
                        m15504a(aVar);
                        return Unit.f159932a;
                    }
                }

                /* compiled from: AndroidPopup.android.kt */
                @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
                @SourceDebugExtension
                /* renamed from: androidx.compose.ui.window.AndroidPopup_androidKt$SimpleStack$1$c */
                public static final class C3607c extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

                    /* renamed from: d */
                    public final /* synthetic */ List<AbstractC3298c1> f20063d;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C3607c(List<? extends AbstractC3298c1> list) {
                        super(1);
                        this.f20063d = list;
                    }

                    /* renamed from: a */
                    public final void m15505a(@NotNull AbstractC3298c1.a aVar) {
                        int iM123529p = C41063f.m123529p(this.f20063d);
                        if (iM123529p < 0) {
                            return;
                        }
                        int i14 = 0;
                        while (true) {
                            AbstractC3298c1.a aVar2 = aVar;
                            AbstractC3298c1.a.m14006m(aVar2, this.f20063d.get(i14), 0, 0, 0.0f, 4, null);
                            if (i14 == iM123529p) {
                                return;
                            }
                            i14++;
                            aVar = aVar2;
                        }
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
                        m15505a(aVar);
                        return Unit.f159932a;
                    }
                }

                @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
                @NotNull
                /* renamed from: c */
                public final InterfaceC3324l0 mo6306c(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull List<? extends InterfaceC3318j0> list, long j14) {
                    int i15;
                    int i16;
                    int size = list.size();
                    if (size == 0) {
                        return InterfaceC3327m0.m14130T0(interfaceC3327m0, 0, 0, null, C3605a.f20061d, 4, null);
                    }
                    int i17 = 0;
                    if (size == 1) {
                        AbstractC3298c1 abstractC3298c1Mo14089Y0 = list.get(0).mo14089Y0(j14);
                        return InterfaceC3327m0.m14130T0(interfaceC3327m0, abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), null, new C3606b(abstractC3298c1Mo14089Y0), 4, null);
                    }
                    ArrayList arrayList = new ArrayList(list.size());
                    int size2 = list.size();
                    for (int i18 = 0; i18 < size2; i18++) {
                        arrayList.add(list.get(i18).mo14089Y0(j14));
                    }
                    int iM123529p = C41063f.m123529p(arrayList);
                    if (iM123529p >= 0) {
                        int iMax = 0;
                        int iMax2 = 0;
                        while (true) {
                            AbstractC3298c1 abstractC3298c1 = (AbstractC3298c1) arrayList.get(i17);
                            iMax = Math.max(iMax, abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String());
                            iMax2 = Math.max(iMax2, abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String());
                            if (i17 == iM123529p) {
                                break;
                            }
                            i17++;
                        }
                        i15 = iMax;
                        i16 = iMax2;
                    } else {
                        i15 = 0;
                        i16 = 0;
                    }
                    return InterfaceC3327m0.m14130T0(interfaceC3327m0, i15, i16, null, new C3607c(arrayList), 4, null);
                }

                /* compiled from: AndroidPopup.android.kt */
                @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
                @SourceDebugExtension
                /* renamed from: androidx.compose.ui.window.AndroidPopup_androidKt$SimpleStack$1$a */
                public static final class C3605a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

                    /* renamed from: d */
                    public static final C3605a f20061d = new C3605a();

                    public C3605a() {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
                        m15503a(aVar);
                        return Unit.f159932a;
                    }

                    /* renamed from: a */
                    public final void m15503a(@NotNull AbstractC3298c1.a aVar) {
                    }
                }
            };
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM12816a);
            InterfaceC3377c.Companion aVar = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = aVar.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, androidPopup_androidKt$SimpleStack$1, aVar.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, aVar.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = aVar.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, aVar.m14362f());
            interfaceC76973aM241308e.invoke(interfaceC3048a, 6);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:136:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01e2  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m15491a(@org.jetbrains.annotations.NotNull androidx.compose.p019ui.window.InterfaceC3639m r26, kotlin.jvm.functions.Function0<kotlin.Unit> r27, androidx.compose.p019ui.window.C3640n r28, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r29, androidx.compose.runtime.InterfaceC3048a r30, int r31, int r32) {
        /*
            Method dump skipped, instructions count: 747
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p019ui.window.AndroidPopup_androidKt.m15491a(androidx.compose.ui.window.m, kotlin.jvm.functions.Function0, androidx.compose.ui.window.n, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: b */
    public static final Function2<InterfaceC3048a, Integer, Unit> m15492b(InterfaceC53426d3<? extends Function2<? super InterfaceC3048a, ? super Integer, Unit>> interfaceC53426d3) {
        return (Function2) interfaceC53426d3.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x012d  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m15493c(androidx.compose.p019ui.InterfaceC3070c r24, long r25, kotlin.jvm.functions.Function0<kotlin.Unit> r27, androidx.compose.p019ui.window.C3640n r28, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r29, androidx.compose.runtime.InterfaceC3048a r30, int r31, int r32) {
        /*
            Method dump skipped, instructions count: 314
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p019ui.window.AndroidPopup_androidKt.m15493c(androidx.compose.ui.c, long, kotlin.jvm.functions.Function0, androidx.compose.ui.window.n, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: h */
    public static final int m15498h(boolean z14, EnumC3641o enumC3641o, boolean z15) {
        int i14 = !z14 ? 262152 : 262144;
        if (enumC3641o == EnumC3641o.SecureOn) {
            i14 |= Segment.SIZE;
        }
        return !z15 ? i14 | 512 : i14;
    }

    /* renamed from: i */
    public static final int m15499i(C3640n c3640n, boolean z14) {
        return (c3640n.getInheritSecurePolicy() && z14) ? c3640n.getFlags() | Segment.SIZE : (!c3640n.getInheritSecurePolicy() || z14) ? c3640n.getFlags() : c3640n.getFlags() & (-8193);
    }

    /* renamed from: j */
    public static final boolean m15500j(@NotNull View view) {
        ViewGroup.LayoutParams layoutParams = view.getRootView().getLayoutParams();
        WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
        return (layoutParams2 == null || (layoutParams2.flags & Segment.SIZE) == 0) ? false : true;
    }

    /* renamed from: k */
    public static final C42767p m15501k(Rect rect) {
        return new C42767p(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* compiled from: AndroidPopup.android.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ln0/d0;", "Ln0/c0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ln0/d0;)Ln0/c0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.ui.window.AndroidPopup_androidKt$e */
    public static final class C3612e extends Lambda implements Function1<C53423d0, InterfaceC53418c0> {

        /* renamed from: d */
        public final /* synthetic */ PopupLayout f20083d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC3639m f20084e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3612e(PopupLayout popupLayout, InterfaceC3639m interfaceC3639m) {
            super(1);
            this.f20083d = popupLayout;
            this.f20084e = interfaceC3639m;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC53418c0 invoke(@NotNull C53423d0 c53423d0) {
            this.f20083d.setPositionProvider(this.f20084e);
            this.f20083d.m15528n();
            return new a();
        }

        /* compiled from: Effects.kt */
        @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"androidx/compose/ui/window/AndroidPopup_androidKt$e$a", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: androidx.compose.ui.window.AndroidPopup_androidKt$e$a */
        public static final class a implements InterfaceC53418c0 {
            @Override // kotlin.InterfaceC53418c0
            public void dispose() {
            }
        }
    }
}
