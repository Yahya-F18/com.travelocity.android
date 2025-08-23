package androidx.compose.material;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3073a;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.InterfaceC3172f2;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.C3352y;
import androidx.compose.p019ui.layout.InterfaceC3291a0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3338r;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p002a0.C0009e;
import p002a0.InterfaceC0014j;
import p165d1.C21067m;
import p165d1.C21068n;
import p166d2.InterfaceC21142b1;
import p166d2.TransformedText;
import p396l2.C42754c;
import p396l2.C42759h;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p724x1.C81400d;
import p724x1.C81439w0;
import p724x1.TextStyle;

/* compiled from: TextFieldImpl.kt */
@Metadata(m122959d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a½\u0001\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0001¢\u0006\u0004\b\u001a\u0010\u001b\u001a@\u0010#\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001c2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0001ø\u0001\u0000¢\u0006\u0004\b#\u0010$\u001a#\u0010'\u001a\u00020%*\u00020%2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010&\u001a\u00020\u0002H\u0000¢\u0006\u0004\b'\u0010(\u001a\u0019\u0010,\u001a\u00020+2\b\u0010*\u001a\u0004\u0018\u00010)H\u0000¢\u0006\u0004\b,\u0010-\u001a\u0019\u0010.\u001a\u00020+2\b\u0010*\u001a\u0004\u0018\u00010)H\u0000¢\u0006\u0004\b.\u0010-\"\u001a\u00103\u001a\u00020/8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001a\u00100\u001a\u0004\b1\u00102\"\u001a\u00108\u001a\u0002048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b#\u00105\u001a\u0004\b6\u00107\"\u001a\u0010:\u001a\u0002048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b'\u00105\u001a\u0004\b9\u00107\"\u001a\u0010>\u001a\u00020%8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b9\u0010;\u001a\u0004\b<\u0010=\"\u001a\u0010C\u001a\u0004\u0018\u00010@*\u00020?8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bA\u0010B\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006D"}, m122960d2 = {"Landroidx/compose/material/z3;", "type", "", "value", "Lkotlin/Function0;", "", "innerTextField", "Ld2/b1;", "visualTransformation", PillElement.JSON_PROPERTY_LABEL, "placeholder", "leadingIcon", "trailingIcon", "", "singleLine", "enabled", "isError", "La0/j;", "interactionSource", "Landroidx/compose/foundation/layout/f1;", "contentPadding", "Landroidx/compose/ui/graphics/f2;", "shape", "Landroidx/compose/material/t3;", "colors", "border", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/material/z3;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Ld2/b1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZZZLa0/j;Landroidx/compose/foundation/layout/f1;Landroidx/compose/ui/graphics/f2;Landroidx/compose/material/t3;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/ui/graphics/Color;", "contentColor", "Lx1/v0;", "typography", "", "contentAlpha", "content", "b", "(JLx1/v0;Ljava/lang/Float;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/ui/Modifier;", "defaultErrorMessage", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;ZLjava/lang/String;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/layout/c1;", "placeable", "", "j", "(Landroidx/compose/ui/layout/c1;)I", "i", "Ll2/b;", "J", "h", "()J", "ZeroConstraints", "Ll2/h;", "F", "g", "()F", "TextFieldPadding", "d", "HorizontalIconPadding", "Landroidx/compose/ui/Modifier;", "e", "()Landroidx/compose/ui/Modifier;", "IconDefaultSizeModifier", "Landroidx/compose/ui/layout/r;", "", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/layout/r;)Ljava/lang/Object;", "layoutId", "material_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material.w3 */
/* loaded from: classes.dex */
public final class C2832w3 {

    /* renamed from: a */
    public static final long f15712a = C42754c.m134739a(0, 0, 0, 0);

    /* renamed from: b */
    public static final float f15713b = C42759h.m134762p(16);

    /* renamed from: c */
    public static final float f15714c = C42759h.m134762p(12);

    /* renamed from: d */
    @NotNull
    public static final Modifier f15715d;

    /* compiled from: TextFieldImpl.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0007\u0010\b"}, m122960d2 = {"", "labelProgress", "Landroidx/compose/ui/graphics/Color;", "labelTextStyleColor", "labelContentColor", "placeholderAlphaProgress", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(FJJFLandroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.material.w3$a */
    public static final class a extends Lambda implements Function6<Float, Color, Color, Float, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15716d;

        /* renamed from: e */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15717e;

        /* renamed from: f */
        public final /* synthetic */ String f15718f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC2817t3 f15719g;

        /* renamed from: h */
        public final /* synthetic */ boolean f15720h;

        /* renamed from: i */
        public final /* synthetic */ boolean f15721i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC0014j f15722j;

        /* renamed from: k */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15723k;

        /* renamed from: l */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15724l;

        /* renamed from: m */
        public final /* synthetic */ InterfaceC3172f2 f15725m;

        /* renamed from: n */
        public final /* synthetic */ EnumC2847z3 f15726n;

        /* renamed from: o */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15727o;

        /* renamed from: p */
        public final /* synthetic */ boolean f15728p;

        /* renamed from: q */
        public final /* synthetic */ InterfaceC2006f1 f15729q;

        /* renamed from: r */
        public final /* synthetic */ boolean f15730r;

        /* renamed from: s */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15731s;

        /* compiled from: TextFieldImpl.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ld1/m;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.material.w3$a$a, reason: collision with other inner class name */
        public static final class C89192a extends Lambda implements Function1<C21067m, Unit> {

            /* renamed from: d */
            public final /* synthetic */ float f15732d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC53449i1<C21067m> f15733e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89192a(float f14, InterfaceC53449i1<C21067m> interfaceC53449i1) {
                super(1);
                this.f15732d = f14;
                this.f15733e = interfaceC53449i1;
            }

            /* renamed from: a */
            public final void m11270a(long j14) {
                float fM61968i = C21067m.m61968i(j14) * this.f15732d;
                float fM61966g = C21067m.m61966g(j14) * this.f15732d;
                if (C21067m.m61968i(this.f15733e.getValue().getPackedValue()) == fM61968i && C21067m.m61966g(this.f15733e.getValue().getPackedValue()) == fM61966g) {
                    return;
                }
                this.f15733e.setValue(C21067m.m61962c(C21068n.m61976a(fM61968i, fM61966g)));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C21067m c21067m) {
                m11270a(c21067m.getPackedValue());
                return Unit.f159932a;
            }
        }

        /* compiled from: TextFieldImpl.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.material.w3$a$b */
        public /* synthetic */ class b {

            /* renamed from: a */
            public static final /* synthetic */ int[] f15734a;

            static {
                int[] iArr = new int[EnumC2847z3.values().length];
                try {
                    iArr[EnumC2847z3.Filled.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC2847z3.Outlined.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f15734a = iArr;
            }
        }

        /* compiled from: TextFieldImpl.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.material.w3$a$c */
        public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ float f15735d;

            /* renamed from: e */
            public final /* synthetic */ long f15736e;

            /* renamed from: f */
            public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15737f;

            /* renamed from: g */
            public final /* synthetic */ boolean f15738g;

            /* renamed from: h */
            public final /* synthetic */ long f15739h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public c(float f14, long j14, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, boolean z14, long j15) {
                super(2);
                this.f15735d = f14;
                this.f15736e = j14;
                this.f15737f = function2;
                this.f15738g = z14;
                this.f15739h = j15;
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
                    C3049b.m12472S(-1865025495, i14, -1, "androidx.compose.material.CommonDecorationBox.<anonymous>.<anonymous>.<anonymous> (TextFieldImpl.kt:124)");
                }
                C2835x1 c2835x1 = C2835x1.f15803a;
                TextStyle textStyleM257843c = C81439w0.m257843c(c2835x1.m11307c(interfaceC3048a, 6).getSubtitle1(), c2835x1.m11307c(interfaceC3048a, 6).getCaption(), this.f15735d);
                boolean z14 = this.f15738g;
                long j14 = this.f15739h;
                if (z14) {
                    textStyleM257843c = TextStyle.m257796c(textStyleM257843c, j14, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null);
                }
                C2832w3.m11260b(this.f15736e, textStyleM257843c, null, this.f15737f, interfaceC3048a, 384, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* compiled from: TextFieldImpl.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.material.w3$a$d */
        public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ long f15740d;

            /* renamed from: e */
            public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15741e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public d(long j14, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
                super(2);
                this.f15740d = j14;
                this.f15741e = function2;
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
                    C3049b.m12472S(-1165144581, i14, -1, "androidx.compose.material.CommonDecorationBox.<anonymous>.<anonymous>.<anonymous> (TextFieldImpl.kt:153)");
                }
                C2832w3.m11260b(this.f15740d, null, null, this.f15741e, interfaceC3048a, 0, 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* compiled from: TextFieldImpl.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: androidx.compose.material.w3$a$e */
        public static final class e extends Lambda implements Function3<Modifier, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ float f15742d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC2817t3 f15743e;

            /* renamed from: f */
            public final /* synthetic */ boolean f15744f;

            /* renamed from: g */
            public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15745g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public e(float f14, InterfaceC2817t3 interfaceC2817t3, boolean z14, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
                super(3);
                this.f15742d = f14;
                this.f15743e = interfaceC2817t3;
                this.f15744f = z14;
                this.f15745g = function2;
            }

            /* renamed from: a */
            public final void m11271a(@NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 6) == 0) {
                    i14 |= interfaceC3048a.mo12268t(modifier) ? 4 : 2;
                }
                if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-413527723, i14, -1, "androidx.compose.material.CommonDecorationBox.<anonymous>.<anonymous> (TextFieldImpl.kt:140)");
                }
                Modifier modifierM12816a = C3073a.m12816a(modifier, this.f15742d);
                InterfaceC2817t3 interfaceC2817t3 = this.f15743e;
                boolean z14 = this.f15744f;
                Function2<InterfaceC3048a, Integer, Unit> function2 = this.f15745g;
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM12816a);
                InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                C2024l c2024l = C2024l.f10204a;
                C2832w3.m11260b(interfaceC2817t3.mo11114g(z14, interfaceC3048a, 0).getValue().getValue(), C2835x1.f15803a.m11307c(interfaceC3048a, 6).getSubtitle1(), null, function2, interfaceC3048a, 0, 4);
                interfaceC3048a.mo12244l();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
                m11271a(modifier, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* compiled from: TextFieldImpl.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.material.w3$a$f */
        public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ long f15746d;

            /* renamed from: e */
            public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15747e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public f(long j14, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
                super(2);
                this.f15746d = j14;
                this.f15747e = function2;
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
                    C3049b.m12472S(1694126319, i14, -1, "androidx.compose.material.CommonDecorationBox.<anonymous>.<anonymous>.<anonymous> (TextFieldImpl.kt:160)");
                }
                C2832w3.m11260b(this.f15746d, null, null, this.f15747e, interfaceC3048a, 0, 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* compiled from: TextFieldImpl.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: androidx.compose.material.w3$a$g */
        public static final class g extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53449i1<C21067m> f15748d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC2006f1 f15749e;

            /* renamed from: f */
            public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15750f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public g(InterfaceC53449i1<C21067m> interfaceC53449i1, InterfaceC2006f1 interfaceC2006f1, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
                super(2);
                this.f15748d = interfaceC53449i1;
                this.f15749e = interfaceC2006f1;
                this.f15750f = function2;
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
                    C3049b.m12472S(-1212965554, i14, -1, "androidx.compose.material.CommonDecorationBox.<anonymous>.<anonymous> (TextFieldImpl.kt:185)");
                }
                Modifier modifierM10905i = C2763j2.m10905i(C3352y.m14165b(Modifier.INSTANCE, "border"), this.f15748d.getValue().getPackedValue(), this.f15749e);
                Function2<InterfaceC3048a, Integer, Unit> function2 = this.f15750f;
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), true);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM10905i);
                InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                C2024l c2024l = C2024l.f10204a;
                if (function2 == null) {
                    interfaceC3048a.mo12271u(719996434);
                } else {
                    interfaceC3048a.mo12271u(-392416305);
                    function2.invoke(interfaceC3048a, 0);
                }
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12244l();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, Function2<? super InterfaceC3048a, ? super Integer, Unit> function22, String str, InterfaceC2817t3 interfaceC2817t3, boolean z14, boolean z15, InterfaceC0014j interfaceC0014j, Function2<? super InterfaceC3048a, ? super Integer, Unit> function23, Function2<? super InterfaceC3048a, ? super Integer, Unit> function24, InterfaceC3172f2 interfaceC3172f2, EnumC2847z3 enumC2847z3, Function2<? super InterfaceC3048a, ? super Integer, Unit> function25, boolean z16, InterfaceC2006f1 interfaceC2006f1, boolean z17, Function2<? super InterfaceC3048a, ? super Integer, Unit> function26) {
            super(6);
            this.f15716d = function2;
            this.f15717e = function22;
            this.f15718f = str;
            this.f15719g = interfaceC2817t3;
            this.f15720h = z14;
            this.f15721i = z15;
            this.f15722j = interfaceC0014j;
            this.f15723k = function23;
            this.f15724l = function24;
            this.f15725m = interfaceC3172f2;
            this.f15726n = enumC2847z3;
            this.f15727o = function25;
            this.f15728p = z16;
            this.f15729q = interfaceC2006f1;
            this.f15730r = z17;
            this.f15731s = function26;
        }

        /* renamed from: a */
        public final void m11269a(float f14, long j14, long j15, float f15, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            long j16;
            boolean z14;
            InterfaceC76973a interfaceC76973a;
            InterfaceC76973a interfaceC76973a2;
            InterfaceC76973a interfaceC76973a3;
            InterfaceC76973a interfaceC76973a4;
            float f16 = f14;
            if ((i14 & 6) == 0) {
                i15 = (interfaceC3048a.mo12277w(f16) ? 4 : 2) | i14;
            } else {
                i15 = i14;
            }
            if ((i14 & 48) == 0) {
                j16 = j14;
                i15 |= interfaceC3048a.mo12286z(j16) ? 32 : 16;
            } else {
                j16 = j14;
            }
            if ((i14 & 384) == 0) {
                i15 |= interfaceC3048a.mo12286z(j15) ? 256 : 128;
            }
            if ((i14 & 3072) == 0) {
                i15 |= interfaceC3048a.mo12277w(f15) ? 2048 : 1024;
            }
            int i16 = i15;
            if ((i16 & 9363) == 9362 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(225557475, i16, -1, "androidx.compose.material.CommonDecorationBox.<anonymous> (TextFieldImpl.kt:122)");
            }
            Function2<InterfaceC3048a, Integer, Unit> function2 = this.f15716d;
            if (function2 == null) {
                interfaceC3048a.mo12271u(-1572365903);
                interfaceC3048a.mo12262r();
                z14 = true;
                interfaceC76973a = null;
            } else {
                interfaceC3048a.mo12271u(-1572365902);
                z14 = true;
                c cVar = new c(f16, j15, function2, this.f15730r, j16);
                f16 = f16;
                InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(-1865025495, true, cVar, interfaceC3048a, 54);
                interfaceC3048a.mo12262r();
                interfaceC76973a = interfaceC76973aM241308e;
            }
            if (this.f15717e == null || this.f15718f.length() != 0 || f15 <= 0.0f) {
                interfaceC3048a.mo12271u(-1571160716);
                interfaceC3048a.mo12262r();
                interfaceC76973a2 = null;
            } else {
                interfaceC3048a.mo12271u(-1571586748);
                InterfaceC76973a interfaceC76973aM241308e2 = C76975c.m241308e(-413527723, z14, new e(f15, this.f15719g, this.f15720h, this.f15717e), interfaceC3048a, 54);
                interfaceC3048a.mo12262r();
                interfaceC76973a2 = interfaceC76973aM241308e2;
            }
            long value = this.f15719g.mo11116i(this.f15720h, this.f15721i, this.f15722j, interfaceC3048a, 0).getValue().getValue();
            Function2<InterfaceC3048a, Integer, Unit> function22 = this.f15723k;
            if (function22 == null) {
                interfaceC3048a.mo12271u(-1570983241);
                interfaceC3048a.mo12262r();
                interfaceC76973a3 = null;
            } else {
                interfaceC3048a.mo12271u(-1570983240);
                InterfaceC76973a interfaceC76973aM241308e3 = C76975c.m241308e(-1165144581, z14, new d(value, function22), interfaceC3048a, 54);
                interfaceC3048a.mo12262r();
                interfaceC76973a3 = interfaceC76973aM241308e3;
            }
            long value2 = this.f15719g.mo11111d(this.f15720h, this.f15721i, this.f15722j, interfaceC3048a, 0).getValue().getValue();
            Function2<InterfaceC3048a, Integer, Unit> function23 = this.f15724l;
            if (function23 == null) {
                interfaceC3048a.mo12271u(-1570681642);
                interfaceC3048a.mo12262r();
                interfaceC76973a4 = null;
            } else {
                interfaceC3048a.mo12271u(-1570681641);
                InterfaceC76973a interfaceC76973aM241308e4 = C76975c.m241308e(1694126319, z14, new f(value2, function23), interfaceC3048a, 54);
                interfaceC3048a.mo12262r();
                interfaceC76973a4 = interfaceC76973aM241308e4;
            }
            Modifier modifierM6777c = C1882e.m6777c(Modifier.INSTANCE, this.f15719g.mo11108a(this.f15720h, interfaceC3048a, 0).getValue().getValue(), this.f15725m);
            int i17 = b.f15734a[this.f15726n.ordinal()];
            if (i17 == z14) {
                interfaceC3048a.mo12271u(-1570370153);
                C2837x3.m11313c(modifierM6777c, this.f15727o, interfaceC76973a, interfaceC76973a2, interfaceC76973a3, interfaceC76973a4, this.f15728p, f14, this.f15729q, interfaceC3048a, (i16 << 21) & 29360128);
                interfaceC3048a.mo12262r();
            } else if (i17 != 2) {
                interfaceC3048a.mo12271u(-1568365383);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-1569791817);
                Object objMo12199O = interfaceC3048a.mo12199O();
                InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion.m12453a()) {
                    objMo12199O = C53513x2.m167685f(C21067m.m61962c(C21067m.INSTANCE.m61975b()), null, 2, null);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
                InterfaceC76973a interfaceC76973aM241308e5 = C76975c.m241308e(-1212965554, z14, new g(interfaceC53449i1, this.f15729q, this.f15731s), interfaceC3048a, 54);
                Function2<InterfaceC3048a, Integer, Unit> function24 = this.f15727o;
                boolean z15 = this.f15728p;
                if ((i16 & 14) != 4) {
                    z14 = false;
                }
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (z14 || objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new C89192a(f16, interfaceC53449i1);
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                C2763j2.m10897a(modifierM6777c, function24, interfaceC76973a2, interfaceC76973a, interfaceC76973a3, interfaceC76973a4, z15, f16, (Function1) objMo12199O2, interfaceC76973aM241308e5, this.f15729q, interfaceC3048a, ((i16 << 21) & 29360128) | 805306368, 0);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function6
        /* renamed from: p */
        public /* bridge */ /* synthetic */ Unit mo10115p(Float f14, Color color, Color color2, Float f15, InterfaceC3048a interfaceC3048a, Integer num) {
            m11269a(f14.floatValue(), color.getValue(), color2.getValue(), f15.floatValue(), interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TextFieldImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.w3$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EnumC2847z3 f15751d;

        /* renamed from: e */
        public final /* synthetic */ String f15752e;

        /* renamed from: f */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15753f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC21142b1 f15754g;

        /* renamed from: h */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15755h;

        /* renamed from: i */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15756i;

        /* renamed from: j */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15757j;

        /* renamed from: k */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15758k;

        /* renamed from: l */
        public final /* synthetic */ boolean f15759l;

        /* renamed from: m */
        public final /* synthetic */ boolean f15760m;

        /* renamed from: n */
        public final /* synthetic */ boolean f15761n;

        /* renamed from: o */
        public final /* synthetic */ InterfaceC0014j f15762o;

        /* renamed from: p */
        public final /* synthetic */ InterfaceC2006f1 f15763p;

        /* renamed from: q */
        public final /* synthetic */ InterfaceC3172f2 f15764q;

        /* renamed from: r */
        public final /* synthetic */ InterfaceC2817t3 f15765r;

        /* renamed from: s */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15766s;

        /* renamed from: t */
        public final /* synthetic */ int f15767t;

        /* renamed from: u */
        public final /* synthetic */ int f15768u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(EnumC2847z3 enumC2847z3, String str, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC21142b1 interfaceC21142b1, Function2<? super InterfaceC3048a, ? super Integer, Unit> function22, Function2<? super InterfaceC3048a, ? super Integer, Unit> function23, Function2<? super InterfaceC3048a, ? super Integer, Unit> function24, Function2<? super InterfaceC3048a, ? super Integer, Unit> function25, boolean z14, boolean z15, boolean z16, InterfaceC0014j interfaceC0014j, InterfaceC2006f1 interfaceC2006f1, InterfaceC3172f2 interfaceC3172f2, InterfaceC2817t3 interfaceC2817t3, Function2<? super InterfaceC3048a, ? super Integer, Unit> function26, int i14, int i15) {
            super(2);
            this.f15751d = enumC2847z3;
            this.f15752e = str;
            this.f15753f = function2;
            this.f15754g = interfaceC21142b1;
            this.f15755h = function22;
            this.f15756i = function23;
            this.f15757j = function24;
            this.f15758k = function25;
            this.f15759l = z14;
            this.f15760m = z15;
            this.f15761n = z16;
            this.f15762o = interfaceC0014j;
            this.f15763p = interfaceC2006f1;
            this.f15764q = interfaceC3172f2;
            this.f15765r = interfaceC2817t3;
            this.f15766s = function26;
            this.f15767t = i14;
            this.f15768u = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2832w3.m11259a(this.f15751d, this.f15752e, this.f15753f, this.f15754g, this.f15755h, this.f15756i, this.f15757j, this.f15758k, this.f15759l, this.f15760m, this.f15761n, this.f15762o, this.f15763p, this.f15764q, this.f15765r, this.f15766s, interfaceC3048a, C53512x1.m167679a(this.f15767t | 1), C53512x1.m167679a(this.f15768u));
        }
    }

    /* compiled from: TextFieldImpl.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/material/s1;", "it", "Landroidx/compose/ui/graphics/Color;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/material/s1;Landroidx/compose/runtime/a;I)J"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.w3$c */
    public static final class c extends Lambda implements Function3<EnumC2810s1, InterfaceC3048a, Integer, Color> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC2817t3 f15769d;

        /* renamed from: e */
        public final /* synthetic */ boolean f15770e;

        /* renamed from: f */
        public final /* synthetic */ boolean f15771f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC0014j f15772g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC2817t3 interfaceC2817t3, boolean z14, boolean z15, InterfaceC0014j interfaceC0014j) {
            super(3);
            this.f15769d = interfaceC2817t3;
            this.f15770e = z14;
            this.f15771f = z15;
            this.f15772g = interfaceC0014j;
        }

        /* renamed from: a */
        public final long m11272a(@NotNull EnumC2810s1 enumC2810s1, InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(-1272940975);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1272940975, i14, -1, "androidx.compose.material.CommonDecorationBox.<anonymous> (TextFieldImpl.kt:94)");
            }
            long value = this.f15769d.mo11112e(this.f15770e, enumC2810s1 == EnumC2810s1.UnfocusedEmpty ? false : this.f15771f, this.f15772g, interfaceC3048a, 0).getValue().getValue();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return value;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Color invoke(EnumC2810s1 enumC2810s1, InterfaceC3048a interfaceC3048a, Integer num) {
            return Color.m13116j(m11272a(enumC2810s1, interfaceC3048a, num.intValue()));
        }
    }

    /* compiled from: TextFieldImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.material.w3$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ long f15773d;

        /* renamed from: e */
        public final /* synthetic */ TextStyle f15774e;

        /* renamed from: f */
        public final /* synthetic */ Float f15775f;

        /* renamed from: g */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15776g;

        /* renamed from: h */
        public final /* synthetic */ int f15777h;

        /* renamed from: i */
        public final /* synthetic */ int f15778i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(long j14, TextStyle textStyle, Float f14, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14, int i15) {
            super(2);
            this.f15773d = j14;
            this.f15774e = textStyle;
            this.f15775f = f14;
            this.f15776g = function2;
            this.f15777h = i14;
            this.f15778i = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2832w3.m11260b(this.f15773d, this.f15774e, this.f15775f, this.f15776g, interfaceC3048a, C53512x1.m167679a(this.f15777h | 1), this.f15778i);
        }
    }

    /* compiled from: TextFieldImpl.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.w3$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ long f15779d;

        /* renamed from: e */
        public final /* synthetic */ Float f15780e;

        /* renamed from: f */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15781f;

        /* compiled from: TextFieldImpl.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.material.w3$e$a */
        public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Float f15782d;

            /* renamed from: e */
            public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f15783e;

            /* renamed from: f */
            public final /* synthetic */ long f15784f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Float f14, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, long j14) {
                super(2);
                this.f15782d = f14;
                this.f15783e = function2;
                this.f15784f = j14;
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
                    C3049b.m12472S(-1132188434, i14, -1, "androidx.compose.material.Decoration.<anonymous>.<anonymous> (TextFieldImpl.kt:232)");
                }
                if (this.f15782d != null) {
                    interfaceC3048a.mo12271u(-1178229056);
                    C53482q.m167585a(C2741g0.m10829a().m167645d(this.f15782d), this.f15783e, interfaceC3048a, C53504v1.f214261i);
                    interfaceC3048a.mo12262r();
                } else {
                    interfaceC3048a.mo12271u(-1178050310);
                    C53482q.m167585a(C2741g0.m10829a().m167645d(Float.valueOf(Color.m13123q(this.f15784f))), this.f15783e, interfaceC3048a, C53504v1.f214261i);
                    interfaceC3048a.mo12262r();
                }
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(long j14, Float f14, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            super(2);
            this.f15779d = j14;
            this.f15780e = f14;
            this.f15781f = function2;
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
                C3049b.m12472S(494684590, i14, -1, "androidx.compose.material.Decoration.<anonymous> (TextFieldImpl.kt:231)");
            }
            C53482q.m167585a(C2746h0.m10846a().m167645d(Color.m13116j(this.f15779d)), C76975c.m241308e(-1132188434, true, new a(this.f15780e, this.f15781f, this.f15779d), interfaceC3048a, 54), interfaceC3048a, C53504v1.f214261i | 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: TextFieldImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.w3$f */
    public static final class f extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f15785d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str) {
            super(1);
            this.f15785d = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w interfaceC77038w) {
            C77035t.m241653o(interfaceC77038w, this.f15785d);
        }
    }

    static {
        float f14 = 48;
        f15715d = C2043r1.m7566a(Modifier.INSTANCE, C42759h.m134762p(f14), C42759h.m134762p(f14));
    }

    /* renamed from: a */
    public static final void m11259a(@NotNull EnumC2847z3 enumC2847z3, @NotNull String str, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, @NotNull InterfaceC21142b1 interfaceC21142b1, Function2<? super InterfaceC3048a, ? super Integer, Unit> function22, Function2<? super InterfaceC3048a, ? super Integer, Unit> function23, Function2<? super InterfaceC3048a, ? super Integer, Unit> function24, Function2<? super InterfaceC3048a, ? super Integer, Unit> function25, boolean z14, boolean z15, boolean z16, @NotNull InterfaceC0014j interfaceC0014j, @NotNull InterfaceC2006f1 interfaceC2006f1, @NotNull InterfaceC3172f2 interfaceC3172f2, @NotNull InterfaceC2817t3 interfaceC2817t3, Function2<? super InterfaceC3048a, ? super Integer, Unit> function26, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        EnumC2847z3 enumC2847z32;
        int i16;
        Function2<? super InterfaceC3048a, ? super Integer, Unit> function27;
        int i17;
        int i18;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(341783750);
        if ((i14 & 6) == 0) {
            enumC2847z32 = enumC2847z3;
            i16 = (interfaceC3048aMo12172C.mo12268t(enumC2847z32) ? 4 : 2) | i14;
        } else {
            enumC2847z32 = enumC2847z3;
            i16 = i14;
        }
        if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            function27 = function2;
            i16 |= interfaceC3048aMo12172C.mo12203Q(function27) ? 256 : 128;
        } else {
            function27 = function2;
        }
        if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(interfaceC21142b1) ? 2048 : 1024;
        }
        int i19 = i14 & 24576;
        int i24 = Segment.SIZE;
        if (i19 == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function22) ? 16384 : 8192;
        }
        if ((i14 & 196608) == 0) {
            i17 = 196608;
            i16 |= interfaceC3048aMo12172C.mo12203Q(function23) ? 131072 : 65536;
        } else {
            i17 = 196608;
        }
        if ((i14 & 1572864) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function24) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((i14 & 12582912) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function25) ? 8388608 : 4194304;
        }
        if ((i14 & 100663296) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 67108864 : 33554432;
        }
        if ((i14 & 805306368) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z15) ? 536870912 : 268435456;
        }
        if ((i15 & 6) == 0) {
            i18 = i15 | (interfaceC3048aMo12172C.mo12274v(z16) ? 4 : 2);
        } else {
            i18 = i15;
        }
        if ((i15 & 48) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12268t(interfaceC0014j) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12268t(interfaceC2006f1) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12268t(interfaceC3172f2) ? 2048 : 1024;
        }
        if ((i15 & 24576) == 0) {
            if (interfaceC3048aMo12172C.mo12268t(interfaceC2817t3)) {
                i24 = 16384;
            }
            i18 |= i24;
        }
        if ((i15 & i17) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12203Q(function26) ? 131072 : 65536;
        }
        int i25 = i18;
        if ((i16 & 306783379) == 306783378 && (74899 & i25) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(341783750, i16, i25, "androidx.compose.material.CommonDecorationBox (TextFieldImpl.kt:81)");
            }
            boolean z17 = ((i16 & 112) == 32) | ((i16 & 7168) == 2048);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z17 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = interfaceC21142b1.mo28191a(new C81400d(str, null, null, 6, null));
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            String str2 = ((TransformedText) objMo12199O).getText().getCom.expediagroup.ui.platform.mojo.protocol.model.TextNodeElement.JSON_PROPERTY_TEXT java.lang.String();
            EnumC2810s1 enumC2810s1 = C0009e.m10a(interfaceC0014j, interfaceC3048aMo12172C, (i25 >> 3) & 14).getValue().booleanValue() ? EnumC2810s1.Focused : str2.length() == 0 ? EnumC2810s1.UnfocusedEmpty : EnumC2810s1.UnfocusedNotEmpty;
            c cVar = new c(interfaceC2817t3, z15, z16, interfaceC0014j);
            C2835x1 c2835x1 = C2835x1.f15803a;
            Typography typographyM11307c = c2835x1.m11307c(interfaceC3048aMo12172C, 6);
            TextStyle subtitle1 = typographyM11307c.getSubtitle1();
            TextStyle caption = typographyM11307c.getCaption();
            long jM257816h = subtitle1.m257816h();
            Color.Companion companion = Color.INSTANCE;
            boolean z18 = (Color.m13122p(jM257816h, companion.m13138h()) && !Color.m13122p(caption.m257816h(), companion.m13138h())) || (!Color.m13122p(subtitle1.m257816h(), companion.m13138h()) && Color.m13122p(caption.m257816h(), companion.m13138h()));
            C2842y3 c2842y3 = C2842y3.f15976a;
            interfaceC3048aMo12172C.mo12271u(1578865765);
            long jM257816h2 = c2835x1.m11307c(interfaceC3048aMo12172C, 6).getCaption().m257816h();
            if (z18) {
                interfaceC3048aMo12172C.mo12271u(-1572851052);
                if (jM257816h2 == 16) {
                    jM257816h2 = cVar.invoke(enumC2810s1, interfaceC3048aMo12172C, 0).getValue();
                }
            } else {
                interfaceC3048aMo12172C.mo12271u(780548205);
            }
            interfaceC3048aMo12172C.mo12262r();
            long j14 = jM257816h2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1578871879);
            long jM257816h3 = c2835x1.m11307c(interfaceC3048aMo12172C, 6).getSubtitle1().m257816h();
            if (z18) {
                interfaceC3048aMo12172C.mo12271u(-1572659596);
                if (jM257816h3 == 16) {
                    jM257816h3 = cVar.invoke(enumC2810s1, interfaceC3048aMo12172C, 0).getValue();
                }
            } else {
                interfaceC3048aMo12172C.mo12271u(780554381);
            }
            interfaceC3048aMo12172C.mo12262r();
            long j15 = jM257816h3;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            c2842y3.m11363a(enumC2810s1, j14, j15, cVar, function22 != null, C76975c.m241308e(225557475, true, new a(function22, function23, str2, interfaceC2817t3, z15, z16, interfaceC0014j, function24, function25, interfaceC3172f2, enumC2847z32, function27, z14, interfaceC2006f1, z18, function26), interfaceC3048aMo12172C, 54), interfaceC3048a2, 1769472);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new b(enumC2847z3, str, function2, interfaceC21142b1, function22, function23, function24, function25, z14, z15, z16, interfaceC0014j, interfaceC2006f1, interfaceC3172f2, interfaceC2817t3, function26, i14, i15));
        }
    }

    /* renamed from: b */
    public static final void m11260b(long j14, TextStyle textStyle, Float f14, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        int i16;
        Float f15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-399493340);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12286z(j14) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(textStyle) ? 32 : 16;
        }
        int i18 = i15 & 4;
        if (i18 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(f14) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            f15 = f14;
        } else {
            if (i17 != 0) {
                textStyle = null;
            }
            Float f16 = i18 == 0 ? f14 : null;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-399493340, i16, -1, "androidx.compose.material.Decoration (TextFieldImpl.kt:229)");
            }
            InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(494684590, true, new e(j14, f16, function2), interfaceC3048aMo12172C, 54);
            if (textStyle != null) {
                interfaceC3048aMo12172C.mo12271u(2115969060);
                C2711a4.m10602a(textStyle, interfaceC76973aM241308e, interfaceC3048aMo12172C, ((i16 >> 3) & 14) | 48);
            } else {
                interfaceC3048aMo12172C.mo12271u(2115970696);
                interfaceC76973aM241308e.invoke(interfaceC3048aMo12172C, 6);
            }
            interfaceC3048aMo12172C.mo12262r();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            f15 = f16;
        }
        TextStyle textStyle2 = textStyle;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new d(j14, textStyle2, f15, function2, i14, i15));
        }
    }

    @NotNull
    /* renamed from: c */
    public static final Modifier m11261c(@NotNull Modifier modifier, boolean z14, @NotNull String str) {
        return z14 ? C77028m.m241498f(modifier, false, new f(str), 1, null) : modifier;
    }

    /* renamed from: d */
    public static final float m11262d() {
        return f15714c;
    }

    @NotNull
    /* renamed from: e */
    public static final Modifier m11263e() {
        return f15715d;
    }

    /* renamed from: f */
    public static final Object m11264f(@NotNull InterfaceC3338r interfaceC3338r) {
        Object parentData = interfaceC3338r.getParentData();
        InterfaceC3291a0 interfaceC3291a0 = parentData instanceof InterfaceC3291a0 ? (InterfaceC3291a0) parentData : null;
        if (interfaceC3291a0 != null) {
            return interfaceC3291a0.getLayoutId();
        }
        return null;
    }

    /* renamed from: g */
    public static final float m11265g() {
        return f15713b;
    }

    /* renamed from: h */
    public static final long m11266h() {
        return f15712a;
    }

    /* renamed from: i */
    public static final int m11267i(AbstractC3298c1 abstractC3298c1) {
        if (abstractC3298c1 != null) {
            return abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
        }
        return 0;
    }

    /* renamed from: j */
    public static final int m11268j(AbstractC3298c1 abstractC3298c1) {
        if (abstractC3298c1 != null) {
            return abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
        }
        return 0;
    }
}
