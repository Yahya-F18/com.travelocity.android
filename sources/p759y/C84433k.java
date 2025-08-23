package p759y;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.ColorKt;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.window.C3640n;
import androidx.compose.p019ui.window.InterfaceC3639m;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: ContextMenuUi.android.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\u001aH\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0002\b\tH\u0001¢\u0006\u0004\b\u000b\u0010\f\u001aP\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0002\b\tH\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a:\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0017\u0010\u0012\u001a\u0013\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0002\b\tH\u0001¢\u0006\u0004\b\u0013\u0010\u0014\u001af\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0006\u001a\u00020\u00052%\b\u0002\u0010\u001d\u001a\u001f\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00072\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u001f\u0010 \u001a#\u0010$\u001a\u00020\r2\b\b\u0003\u0010\"\u001a\u00020!2\b\b\u0003\u0010#\u001a\u00020!H\u0001¢\u0006\u0004\b$\u0010%\u001a2\u0010*\u001a\u00020\u0019*\u00020&2\b\b\u0001\u0010'\u001a\u00020!2\b\b\u0001\u0010(\u001a\u00020!2\u0006\u0010)\u001a\u00020\u0019H\u0002ø\u0001\u0000¢\u0006\u0004\b*\u0010+\u001a)\u0010-\u001a\u0004\u0018\u00010,*\u00020&2\b\b\u0001\u0010'\u001a\u00020!2\b\b\u0001\u0010(\u001a\u00020!H\u0002¢\u0006\u0004\b-\u0010.\u001a \u0010/\u001a\u00020\u0019*\u0004\u0018\u00010,2\u0006\u0010)\u001a\u00020\u0019H\u0002ø\u0001\u0000¢\u0006\u0004\b/\u00100\u001a \u00101\u001a\u00020\u0019*\u0004\u0018\u00010,2\u0006\u0010)\u001a\u00020\u0019H\u0002ø\u0001\u0000¢\u0006\u0004\b1\u00100\"\u0014\u00104\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u00103\" \u0010:\u001a\u00020\r8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u001f\u00105\u0012\u0004\b8\u00109\u001a\u0004\b6\u00107\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006;"}, m122960d2 = {"Landroidx/compose/ui/window/m;", "popupPositionProvider", "Lkotlin/Function0;", "", "onDismiss", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Ly/g;", "Lkotlin/ExtensionFunctionType;", "contextMenuBuilderBlock", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/window/m;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Ly/b;", "colors", "d", "(Landroidx/compose/ui/window/m;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Ly/b;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/foundation/layout/q;", "content", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ly/b;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "", PillElement.JSON_PROPERTY_LABEL, "", "enabled", "Landroidx/compose/ui/graphics/Color;", "Lkotlin/ParameterName;", "name", OTUXParamsKeys.OT_UX_ICON_COLOR, "leadingIcon", "onClick", "b", "(Ljava/lang/String;ZLy/b;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "", "backgroundStyleId", "foregroundStyleId", "e", "(IILandroidx/compose/runtime/a;II)Ly/b;", "Landroid/content/Context;", "resId", "attrId", "defaultColor", "h", "(Landroid/content/Context;IIJ)J", "Landroid/content/res/ColorStateList;", "i", "(Landroid/content/Context;II)Landroid/content/res/ColorStateList;", "g", "(Landroid/content/res/ColorStateList;J)J", PhoneLaunchActivity.TAG, "Landroidx/compose/ui/window/n;", "Landroidx/compose/ui/window/n;", "DefaultPopupProperties", "Ly/b;", "getDefaultContextMenuColors", "()Ly/b;", "getDefaultContextMenuColors$annotations", "()V", "DefaultContextMenuColors", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: y.k */
/* loaded from: classes.dex */
public final class C84433k {

    /* renamed from: a */
    @NotNull
    public static final C3640n f347938a = new C3640n(true, false, false, false, 14, (DefaultConstructorMarker) null);

    /* renamed from: b */
    @NotNull
    public static final ContextMenuColors f347939b;

    /* compiled from: ContextMenuUi.android.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: y.k$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ContextMenuColors f347940d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f347941e;

        /* renamed from: f */
        public final /* synthetic */ Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> f347942f;

        /* renamed from: g */
        public final /* synthetic */ int f347943g;

        /* renamed from: h */
        public final /* synthetic */ int f347944h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(ContextMenuColors contextMenuColors, Modifier modifier, Function3<? super InterfaceC2039q, ? super InterfaceC3048a, ? super Integer, Unit> function3, int i14, int i15) {
            super(2);
            this.f347940d = contextMenuColors;
            this.f347941e = modifier;
            this.f347942f = function3;
            this.f347943g = i14;
            this.f347944h = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C84433k.m265665a(this.f347940d, this.f347941e, this.f347942f, interfaceC3048a, C53512x1.m167679a(this.f347943g | 1), this.f347944h);
        }
    }

    /* compiled from: ContextMenuUi.android.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: y.k$b */
    public static final class b extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f347945d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f347946e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z14, Function0<Unit> function0) {
            super(0);
            this.f347945d = z14;
            this.f347946e = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (this.f347945d) {
                this.f347946e.invoke();
            }
        }
    }

    /* compiled from: ContextMenuUi.android.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: y.k$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f347947d;

        /* renamed from: e */
        public final /* synthetic */ boolean f347948e;

        /* renamed from: f */
        public final /* synthetic */ ContextMenuColors f347949f;

        /* renamed from: g */
        public final /* synthetic */ Modifier f347950g;

        /* renamed from: h */
        public final /* synthetic */ Function3<Color, InterfaceC3048a, Integer, Unit> f347951h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f347952i;

        /* renamed from: j */
        public final /* synthetic */ int f347953j;

        /* renamed from: k */
        public final /* synthetic */ int f347954k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(String str, boolean z14, ContextMenuColors contextMenuColors, Modifier modifier, Function3<? super Color, ? super InterfaceC3048a, ? super Integer, Unit> function3, Function0<Unit> function0, int i14, int i15) {
            super(2);
            this.f347947d = str;
            this.f347948e = z14;
            this.f347949f = contextMenuColors;
            this.f347950g = modifier;
            this.f347951h = function3;
            this.f347952i = function0;
            this.f347953j = i14;
            this.f347954k = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C84433k.m265666b(this.f347947d, this.f347948e, this.f347949f, this.f347950g, this.f347951h, this.f347952i, interfaceC3048a, C53512x1.m167679a(this.f347953j | 1), this.f347954k);
        }
    }

    /* compiled from: ContextMenuUi.android.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: y.k$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC3639m f347955d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f347956e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f347957f;

        /* renamed from: g */
        public final /* synthetic */ Function1<C84429g, Unit> f347958g;

        /* renamed from: h */
        public final /* synthetic */ int f347959h;

        /* renamed from: i */
        public final /* synthetic */ int f347960i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(InterfaceC3639m interfaceC3639m, Function0<Unit> function0, Modifier modifier, Function1<? super C84429g, Unit> function1, int i14, int i15) {
            super(2);
            this.f347955d = interfaceC3639m;
            this.f347956e = function0;
            this.f347957f = modifier;
            this.f347958g = function1;
            this.f347959h = i14;
            this.f347960i = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C84433k.m265667c(this.f347955d, this.f347956e, this.f347957f, this.f347958g, interfaceC3048a, C53512x1.m167679a(this.f347959h | 1), this.f347960i);
        }
    }

    /* compiled from: ContextMenuUi.android.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: y.k$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ContextMenuColors f347961d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f347962e;

        /* renamed from: f */
        public final /* synthetic */ Function1<C84429g, Unit> f347963f;

        /* compiled from: ContextMenuUi.android.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/layout/q;", "", "invoke", "(Landroidx/compose/foundation/layout/q;Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: y.k$e$a */
        public static final class a extends Lambda implements Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function1<C84429g, Unit> f347964d;

            /* renamed from: e */
            public final /* synthetic */ ContextMenuColors f347965e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Function1<? super C84429g, Unit> function1, ContextMenuColors contextMenuColors) {
                super(3);
                this.f347964d = function1;
                this.f347965e = contextMenuColors;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2039q interfaceC2039q, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC2039q, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(@NotNull InterfaceC2039q interfaceC2039q, InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1156688164, i14, -1, "androidx.compose.foundation.contextmenu.ContextMenuPopup.<anonymous>.<anonymous> (ContextMenuUi.android.kt:128)");
                }
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new C84429g();
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                C84429g c84429g = (C84429g) objMo12199O;
                Function1<C84429g, Unit> function1 = this.f347964d;
                ContextMenuColors contextMenuColors = this.f347965e;
                c84429g.m265648b();
                function1.invoke(c84429g);
                c84429g.m265647a(contextMenuColors, interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(ContextMenuColors contextMenuColors, Modifier modifier, Function1<? super C84429g, Unit> function1) {
            super(2);
            this.f347961d = contextMenuColors;
            this.f347962e = modifier;
            this.f347963f = function1;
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
                C3049b.m12472S(795909757, i14, -1, "androidx.compose.foundation.contextmenu.ContextMenuPopup.<anonymous> (ContextMenuUi.android.kt:127)");
            }
            ContextMenuColors contextMenuColors = this.f347961d;
            C84433k.m265665a(contextMenuColors, this.f347962e, C76975c.m241308e(1156688164, true, new a(this.f347963f, contextMenuColors), interfaceC3048a, 54), interfaceC3048a, 384, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: ContextMenuUi.android.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: y.k$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC3639m f347966d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f347967e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f347968f;

        /* renamed from: g */
        public final /* synthetic */ ContextMenuColors f347969g;

        /* renamed from: h */
        public final /* synthetic */ Function1<C84429g, Unit> f347970h;

        /* renamed from: i */
        public final /* synthetic */ int f347971i;

        /* renamed from: j */
        public final /* synthetic */ int f347972j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(InterfaceC3639m interfaceC3639m, Function0<Unit> function0, Modifier modifier, ContextMenuColors contextMenuColors, Function1<? super C84429g, Unit> function1, int i14, int i15) {
            super(2);
            this.f347966d = interfaceC3639m;
            this.f347967e = function0;
            this.f347968f = modifier;
            this.f347969g = contextMenuColors;
            this.f347970h = function1;
            this.f347971i = i14;
            this.f347972j = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C84433k.m265668d(this.f347966d, this.f347967e, this.f347968f, this.f347969g, this.f347970h, interfaceC3048a, C53512x1.m167679a(this.f347971i | 1), this.f347972j);
        }
    }

    static {
        Color.Companion companion = Color.INSTANCE;
        f347939b = new ContextMenuColors(companion.m13139i(), companion.m13131a(), companion.m13131a(), Color.m13120n(companion.m13131a(), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), Color.m13120n(companion.m13131a(), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m265665a(@org.jetbrains.annotations.NotNull p759y.ContextMenuColors r23, androidx.compose.p019ui.Modifier r24, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2039q, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, int r27, int r28) {
        /*
            Method dump skipped, instructions count: 374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p759y.C84433k.m265665a(y.b, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:138:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x017b  */
    @android.annotation.SuppressLint({"ComposableLambdaParameterPosition"})
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m265666b(@org.jetbrains.annotations.NotNull java.lang.String r22, boolean r23, @org.jetbrains.annotations.NotNull p759y.ContextMenuColors r24, androidx.compose.p019ui.Modifier r25, kotlin.jvm.functions.Function3<? super androidx.compose.p019ui.graphics.Color, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r26, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<kotlin.Unit> r27, androidx.compose.runtime.InterfaceC3048a r28, int r29, int r30) {
        /*
            Method dump skipped, instructions count: 728
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p759y.C84433k.m265666b(java.lang.String, boolean, y.b, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: c */
    public static final void m265667c(@NotNull InterfaceC3639m interfaceC3639m, @NotNull Function0<Unit> function0, Modifier modifier, @NotNull Function1<? super C84429g, Unit> function1, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        int i16;
        InterfaceC3639m interfaceC3639m2;
        Function0<Unit> function02;
        Function1<? super C84429g, Unit> function12;
        Modifier modifier2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(712057293);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(interfaceC3639m) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        int i17 = i15 & 4;
        if (i17 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function12 = function1;
            modifier2 = modifier;
            function02 = function0;
            interfaceC3639m2 = interfaceC3639m;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier3 = modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(712057293, i16, -1, "androidx.compose.foundation.contextmenu.ContextMenuPopup (ContextMenuUi.android.kt:103)");
            }
            m265668d(interfaceC3639m, function0, modifier3, m265669e(0, 0, interfaceC3048aMo12172C, 0, 3), function1, interfaceC3048aMo12172C, (i16 & 1022) | ((i16 << 3) & 57344), 0);
            interfaceC3639m2 = interfaceC3639m;
            function02 = function0;
            function12 = function1;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new d(interfaceC3639m2, function02, modifier2, function12, i14, i15));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:74:? A[RETURN, SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m265668d(@org.jetbrains.annotations.NotNull androidx.compose.p019ui.window.InterfaceC3639m r14, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<kotlin.Unit> r15, androidx.compose.p019ui.Modifier r16, @org.jetbrains.annotations.NotNull p759y.ContextMenuColors r17, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super p759y.C84429g, kotlin.Unit> r18, androidx.compose.runtime.InterfaceC3048a r19, int r20, int r21) {
        /*
            Method dump skipped, instructions count: 229
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p759y.C84433k.m265668d(androidx.compose.ui.window.m, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, y.b, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    @NotNull
    /* renamed from: e */
    public static final ContextMenuColors m265669e(int i14, int i15, InterfaceC3048a interfaceC3048a, int i16, int i17) throws Resources.NotFoundException {
        int i18 = (i17 & 1) != 0 ? R.style.Widget.PopupMenu : i14;
        int i19 = (i17 & 2) != 0 ? R.style.TextAppearance.Widget.PopupMenu.Large : i15;
        if (C3049b.m12463J()) {
            C3049b.m12472S(1689505294, i16, -1, "androidx.compose.foundation.contextmenu.computeContextMenuColors (ContextMenuUi.android.kt:354)");
        }
        Context context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
        boolean zMo12268t = interfaceC3048a.mo12268t((Configuration) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14819f())) | interfaceC3048a.mo12268t(context);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            ContextMenuColors contextMenuColors = f347939b;
            long jM265672h = m265672h(context, i18, R.attr.colorBackground, contextMenuColors.getBackgroundColor());
            ColorStateList colorStateListM265673i = m265673i(context, i19, R.attr.textColorPrimary);
            long jM265671g = m265671g(colorStateListM265673i, contextMenuColors.getTextColor());
            long jM265670f = m265670f(colorStateListM265673i, contextMenuColors.getDisabledTextColor());
            Object contextMenuColors2 = new ContextMenuColors(jM265672h, jM265671g, jM265671g, jM265670f, jM265670f, null);
            interfaceC3048a.mo12187I(contextMenuColors2);
            objMo12199O = contextMenuColors2;
        }
        ContextMenuColors contextMenuColors3 = (ContextMenuColors) objMo12199O;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return contextMenuColors3;
    }

    /* renamed from: f */
    public static final long m265670f(ColorStateList colorStateList, long j14) {
        int iM279789toArgb8_81llA = ColorKt.m279789toArgb8_81llA(j14);
        Integer numValueOf = colorStateList != null ? Integer.valueOf(colorStateList.getColorForState(new int[]{-16842910}, iM279789toArgb8_81llA)) : null;
        return (numValueOf == null || numValueOf.intValue() == iM279789toArgb8_81llA) ? j14 : ColorKt.Color(numValueOf.intValue());
    }

    /* renamed from: g */
    public static final long m265671g(ColorStateList colorStateList, long j14) {
        int iM279789toArgb8_81llA = ColorKt.m279789toArgb8_81llA(j14);
        Integer numValueOf = colorStateList != null ? Integer.valueOf(colorStateList.getColorForState(new int[]{R.attr.state_enabled}, iM279789toArgb8_81llA)) : null;
        return (numValueOf == null || numValueOf.intValue() == iM279789toArgb8_81llA) ? j14 : ColorKt.Color(numValueOf.intValue());
    }

    /* renamed from: h */
    public static final long m265672h(Context context, int i14, int i15, long j14) throws Resources.NotFoundException {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i14, new int[]{i15});
        int iM279789toArgb8_81llA = ColorKt.m279789toArgb8_81llA(j14);
        int color = typedArrayObtainStyledAttributes.getColor(0, iM279789toArgb8_81llA);
        typedArrayObtainStyledAttributes.recycle();
        return color == iM279789toArgb8_81llA ? j14 : ColorKt.Color(color);
    }

    /* renamed from: i */
    public static final ColorStateList m265673i(Context context, int i14, int i15) throws Resources.NotFoundException {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i14, new int[]{i15});
        ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(0);
        typedArrayObtainStyledAttributes.recycle();
        return colorStateList;
    }
}
