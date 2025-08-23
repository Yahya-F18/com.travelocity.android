package androidx.compose.foundation.text;

import androidx.compose.foundation.text.modifiers.C2577b;
import androidx.compose.foundation.text.modifiers.SelectableTextAnnotatedStringElement;
import androidx.compose.foundation.text.modifiers.TextAnnotatedStringElement;
import androidx.compose.foundation.text.selection.C2619n0;
import androidx.compose.foundation.text.selection.InterfaceC2613k0;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.InterfaceC3202n0;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.HeadingElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.AbstractC7402n;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21063i;
import p195e0.C23739g;
import p396l2.C42753b;
import p396l2.C42765n;
import p723x0.C81234l;
import p723x0.InterfaceC81233k;
import p723x0.InterfaceC81235m;
import p724x1.C81400d;
import p724x1.Placeholder;
import p724x1.TextLayoutResult;
import p724x1.TextStyle;

/* compiled from: BasicText.kt */
@Metadata(m122959d1 = {"\u0000¢\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u001az\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00062\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0090\u0001\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00152\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00062\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00170\u00162\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001ad\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00062\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a%\u0010!\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020 0\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b!\u0010\"\u001aG\u0010+\u001a\u001e\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020)\u0012\f\u0012\n\u0012\u0004\u0012\u00020*\u0018\u00010&0(\u0018\u00010#2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\f0&H\u0002¢\u0006\u0004\b+\u0010,\u001aÂ\u0001\u00108\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00042\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020-2\u0014\u00101\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u0002000/\u0018\u00010#2\u001c\u00103\u001a\u0018\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u0001020#\u0012\u0004\u0012\u00020\b\u0018\u00010\u00062\b\u00105\u001a\u0004\u0018\u0001042\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0014\u00107\u001a\u0010\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006H\u0002ø\u0001\u0000¢\u0006\u0004\b8\u00109\u001a°\u0001\u0010;\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00152\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00062\u0006\u0010:\u001a\u00020\f2\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020-2\b\u00105\u001a\u0004\u0018\u0001042\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0014\u00107\u001a\u0010\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006H\u0003ø\u0001\u0000¢\u0006\u0004\b;\u0010<\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006>²\u0006\u000e\u0010=\u001a\u00020\u00158\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"", TextNodeElement.JSON_PROPERTY_TEXT, "Landroidx/compose/ui/Modifier;", "modifier", "Lx1/v0;", "style", "Lkotlin/Function1;", "Lx1/o0;", "", "onTextLayout", "Li2/t;", HeadingElement.JSON_PROPERTY_OVERFLOW, "", "softWrap", "", "maxLines", "minLines", "Landroidx/compose/ui/graphics/n0;", "color", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Lx1/v0;Lkotlin/jvm/functions/Function1;IZIILandroidx/compose/ui/graphics/n0;Landroidx/compose/runtime/a;II)V", "Lx1/d;", "", "Landroidx/compose/foundation/text/m;", "inlineContent", "b", "(Lx1/d;Landroidx/compose/ui/Modifier;Lx1/v0;Lkotlin/jvm/functions/Function1;IZIILjava/util/Map;Landroidx/compose/ui/graphics/n0;Landroidx/compose/runtime/a;II)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Lx1/v0;Lkotlin/jvm/functions/Function1;IZILandroidx/compose/runtime/a;II)V", "Landroidx/compose/foundation/text/selection/k0;", "selectionRegistrar", "Lx0/k;", "", "k", "(Landroidx/compose/foundation/text/selection/k0;)Lx0/k;", "", "Landroidx/compose/ui/layout/j0;", "measurables", "Lkotlin/Function0;", "shouldMeasureLinks", "Lkotlin/Pair;", "Landroidx/compose/ui/layout/c1;", "Ll2/n;", "j", "(Ljava/util/List;Lkotlin/jvm/functions/Function0;)Ljava/util/List;", "Lc2/n$b;", "fontFamilyResolver", "Lx1/d$c;", "Lx1/x;", "placeholders", "Ld1/i;", "onPlaceholderLayout", "Le0/g;", "selectionController", "Landroidx/compose/foundation/text/modifiers/b$a;", "onShowTranslation", "l", "(Landroidx/compose/ui/Modifier;Lx1/d;Lx1/v0;Lkotlin/jvm/functions/Function1;IZIILc2/n$b;Ljava/util/List;Lkotlin/jvm/functions/Function1;Le0/g;Landroidx/compose/ui/graphics/n0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/Modifier;", "hasInlineContent", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/Modifier;Lx1/d;Lkotlin/jvm/functions/Function1;ZLjava/util/Map;Lx1/v0;IZIILc2/n$b;Le0/g;Landroidx/compose/ui/graphics/n0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "displayedText", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.text.d */
/* loaded from: classes.dex */
public final class C2373d {

    /* compiled from: BasicText.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.d$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f12264d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f12265e;

        /* renamed from: f */
        public final /* synthetic */ TextStyle f12266f;

        /* renamed from: g */
        public final /* synthetic */ Function1<TextLayoutResult, Unit> f12267g;

        /* renamed from: h */
        public final /* synthetic */ int f12268h;

        /* renamed from: i */
        public final /* synthetic */ boolean f12269i;

        /* renamed from: j */
        public final /* synthetic */ int f12270j;

        /* renamed from: k */
        public final /* synthetic */ int f12271k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC3202n0 f12272l;

        /* renamed from: m */
        public final /* synthetic */ int f12273m;

        /* renamed from: n */
        public final /* synthetic */ int f12274n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(String str, Modifier modifier, TextStyle textStyle, Function1<? super TextLayoutResult, Unit> function1, int i14, boolean z14, int i15, int i16, InterfaceC3202n0 interfaceC3202n0, int i17, int i18) {
            super(2);
            this.f12264d = str;
            this.f12265e = modifier;
            this.f12266f = textStyle;
            this.f12267g = function1;
            this.f12268h = i14;
            this.f12269i = z14;
            this.f12270j = i15;
            this.f12271k = i16;
            this.f12272l = interfaceC3202n0;
            this.f12273m = i17;
            this.f12274n = i18;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2373d.m8944c(this.f12264d, this.f12265e, this.f12266f, this.f12267g, this.f12268h, this.f12269i, this.f12270j, this.f12271k, this.f12272l, interfaceC3048a, C53512x1.m167679a(this.f12273m | 1), this.f12274n);
        }
    }

    /* compiled from: BasicText.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/foundation/text/modifiers/b$a;", "substitutionValue", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/text/modifiers/b$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.d$b */
    public static final class b extends Lambda implements Function1<C2577b.TextSubstitutionValue, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<C81400d> f12275d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC53449i1<C81400d> interfaceC53449i1) {
            super(1);
            this.f12275d = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m8954a(@NotNull C2577b.TextSubstitutionValue aVar) {
            C2373d.m8946e(this.f12275d, aVar.getIsShowingSubstitution() ? aVar.getSubstitution() : aVar.getOriginal());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C2577b.TextSubstitutionValue aVar) {
            m8954a(aVar);
            return Unit.f159932a;
        }
    }

    /* compiled from: BasicText.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.d$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C81400d f12276d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f12277e;

        /* renamed from: f */
        public final /* synthetic */ TextStyle f12278f;

        /* renamed from: g */
        public final /* synthetic */ Function1<TextLayoutResult, Unit> f12279g;

        /* renamed from: h */
        public final /* synthetic */ int f12280h;

        /* renamed from: i */
        public final /* synthetic */ boolean f12281i;

        /* renamed from: j */
        public final /* synthetic */ int f12282j;

        /* renamed from: k */
        public final /* synthetic */ int f12283k;

        /* renamed from: l */
        public final /* synthetic */ Map<String, C2574m> f12284l;

        /* renamed from: m */
        public final /* synthetic */ InterfaceC3202n0 f12285m;

        /* renamed from: n */
        public final /* synthetic */ int f12286n;

        /* renamed from: o */
        public final /* synthetic */ int f12287o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(C81400d c81400d, Modifier modifier, TextStyle textStyle, Function1<? super TextLayoutResult, Unit> function1, int i14, boolean z14, int i15, int i16, Map<String, C2574m> map, InterfaceC3202n0 interfaceC3202n0, int i17, int i18) {
            super(2);
            this.f12276d = c81400d;
            this.f12277e = modifier;
            this.f12278f = textStyle;
            this.f12279g = function1;
            this.f12280h = i14;
            this.f12281i = z14;
            this.f12282j = i15;
            this.f12283k = i16;
            this.f12284l = map;
            this.f12285m = interfaceC3202n0;
            this.f12286n = i17;
            this.f12287o = i18;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2373d.m8943b(this.f12276d, this.f12277e, this.f12278f, this.f12279g, this.f12280h, this.f12281i, this.f12282j, this.f12283k, this.f12284l, this.f12285m, interfaceC3048a, C53512x1.m167679a(this.f12286n | 1), this.f12287o);
        }
    }

    /* compiled from: BasicText.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.d$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f12288d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f12289e;

        /* renamed from: f */
        public final /* synthetic */ TextStyle f12290f;

        /* renamed from: g */
        public final /* synthetic */ Function1<TextLayoutResult, Unit> f12291g;

        /* renamed from: h */
        public final /* synthetic */ int f12292h;

        /* renamed from: i */
        public final /* synthetic */ boolean f12293i;

        /* renamed from: j */
        public final /* synthetic */ int f12294j;

        /* renamed from: k */
        public final /* synthetic */ int f12295k;

        /* renamed from: l */
        public final /* synthetic */ int f12296l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(String str, Modifier modifier, TextStyle textStyle, Function1<? super TextLayoutResult, Unit> function1, int i14, boolean z14, int i15, int i16, int i17) {
            super(2);
            this.f12288d = str;
            this.f12289e = modifier;
            this.f12290f = textStyle;
            this.f12291g = function1;
            this.f12292h = i14;
            this.f12293i = z14;
            this.f12294j = i15;
            this.f12295k = i16;
            this.f12296l = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2373d.m8942a(this.f12288d, this.f12289e, this.f12290f, this.f12291g, this.f12292h, this.f12293i, this.f12294j, interfaceC3048a, C53512x1.m167679a(this.f12295k | 1), this.f12296l);
        }
    }

    /* compiled from: BasicText.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Long;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.d$e */
    public static final class e extends Lambda implements Function0<Long> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC2613k0 f12297d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC2613k0 interfaceC2613k0) {
            super(0);
            this.f12297d = interfaceC2613k0;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Long invoke() {
            return Long.valueOf(this.f12297d.mo10161e());
        }
    }

    /* compiled from: BasicText.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Long;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.d$f */
    public static final class f extends Lambda implements Function0<Long> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC2613k0 f12298d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(InterfaceC2613k0 interfaceC2613k0) {
            super(0);
            this.f12298d = interfaceC2613k0;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Long invoke() {
            return Long.valueOf(this.f12298d.mo10161e());
        }
    }

    /* compiled from: BasicText.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lx1/o0;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx1/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.d$g */
    public static final class g extends Lambda implements Function1<TextLayoutResult, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C2366a1 f12299d;

        /* renamed from: e */
        public final /* synthetic */ Function1<TextLayoutResult, Unit> f12300e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(C2366a1 c2366a1, Function1<? super TextLayoutResult, Unit> function1) {
            super(1);
            this.f12299d = c2366a1;
            this.f12300e = function1;
        }

        /* renamed from: a */
        public final void m8955a(@NotNull TextLayoutResult textLayoutResult) {
            C2366a1 c2366a1 = this.f12299d;
            if (c2366a1 != null) {
                c2366a1.m8896r(textLayoutResult);
            }
            Function1<TextLayoutResult, Unit> function1 = this.f12300e;
            if (function1 != null) {
                function1.invoke(textLayoutResult);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextLayoutResult textLayoutResult) {
            m8955a(textLayoutResult);
            return Unit.f159932a;
        }
    }

    /* compiled from: BasicText.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.text.d$h */
    public static final class h extends Lambda implements Function0<Boolean> {

        /* renamed from: d */
        public final /* synthetic */ C2366a1 f12301d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(C2366a1 c2366a1) {
            super(0);
            this.f12301d = c2366a1;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Boolean invoke() {
            C2366a1 c2366a1 = this.f12301d;
            return Boolean.valueOf(c2366a1 != null ? c2366a1.m8890l().invoke().booleanValue() : false);
        }
    }

    /* compiled from: BasicText.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.text.d$i */
    public static final class i extends Lambda implements Function0<Boolean> {

        /* renamed from: d */
        public final /* synthetic */ C2366a1 f12302d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(C2366a1 c2366a1) {
            super(0);
            this.f12302d = c2366a1;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Boolean invoke() {
            C2366a1 c2366a1 = this.f12302d;
            return Boolean.valueOf(c2366a1 != null ? c2366a1.m8890l().invoke().booleanValue() : false);
        }
    }

    /* compiled from: BasicText.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"", "Ld1/i;", "invoke", "()Ljava/util/List;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.d$j */
    public static final class j extends Lambda implements Function0<List<? extends C21063i>> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<List<C21063i>> f12303d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(InterfaceC53449i1<List<C21063i>> interfaceC53449i1) {
            super(0);
            this.f12303d = interfaceC53449i1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final List<? extends C21063i> invoke() {
            InterfaceC53449i1<List<C21063i>> interfaceC53449i1 = this.f12303d;
            if (interfaceC53449i1 != null) {
                return interfaceC53449i1.getValue();
            }
            return null;
        }
    }

    /* compiled from: BasicText.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.d$k */
    public static final class k extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f12304d;

        /* renamed from: e */
        public final /* synthetic */ C81400d f12305e;

        /* renamed from: f */
        public final /* synthetic */ Function1<TextLayoutResult, Unit> f12306f;

        /* renamed from: g */
        public final /* synthetic */ boolean f12307g;

        /* renamed from: h */
        public final /* synthetic */ Map<String, C2574m> f12308h;

        /* renamed from: i */
        public final /* synthetic */ TextStyle f12309i;

        /* renamed from: j */
        public final /* synthetic */ int f12310j;

        /* renamed from: k */
        public final /* synthetic */ boolean f12311k;

        /* renamed from: l */
        public final /* synthetic */ int f12312l;

        /* renamed from: m */
        public final /* synthetic */ int f12313m;

        /* renamed from: n */
        public final /* synthetic */ AbstractC7402n.b f12314n;

        /* renamed from: o */
        public final /* synthetic */ C23739g f12315o;

        /* renamed from: p */
        public final /* synthetic */ InterfaceC3202n0 f12316p;

        /* renamed from: q */
        public final /* synthetic */ Function1<C2577b.TextSubstitutionValue, Unit> f12317q;

        /* renamed from: r */
        public final /* synthetic */ int f12318r;

        /* renamed from: s */
        public final /* synthetic */ int f12319s;

        /* renamed from: t */
        public final /* synthetic */ int f12320t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public k(Modifier modifier, C81400d c81400d, Function1<? super TextLayoutResult, Unit> function1, boolean z14, Map<String, C2574m> map, TextStyle textStyle, int i14, boolean z15, int i15, int i16, AbstractC7402n.b bVar, C23739g c23739g, InterfaceC3202n0 interfaceC3202n0, Function1<? super C2577b.TextSubstitutionValue, Unit> function12, int i17, int i18, int i19) {
            super(2);
            this.f12304d = modifier;
            this.f12305e = c81400d;
            this.f12306f = function1;
            this.f12307g = z14;
            this.f12308h = map;
            this.f12309i = textStyle;
            this.f12310j = i14;
            this.f12311k = z15;
            this.f12312l = i15;
            this.f12313m = i16;
            this.f12314n = bVar;
            this.f12315o = c23739g;
            this.f12316p = interfaceC3202n0;
            this.f12317q = function12;
            this.f12318r = i17;
            this.f12319s = i18;
            this.f12320t = i19;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C2373d.m8947f(this.f12304d, this.f12305e, this.f12306f, this.f12307g, this.f12308h, this.f12309i, this.f12310j, this.f12311k, this.f12312l, this.f12313m, this.f12314n, this.f12315o, this.f12316p, this.f12317q, interfaceC3048a, C53512x1.m167679a(this.f12318r | 1), C53512x1.m167679a(this.f12319s), this.f12320t);
        }
    }

    /* compiled from: BasicText.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"", "Ld1/i;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.d$l */
    public static final class l extends Lambda implements Function1<List<? extends C21063i>, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<List<C21063i>> f12321d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(InterfaceC53449i1<List<C21063i>> interfaceC53449i1) {
            super(1);
            this.f12321d = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m8956a(@NotNull List<C21063i> list) {
            InterfaceC53449i1<List<C21063i>> interfaceC53449i1 = this.f12321d;
            if (interfaceC53449i1 == null) {
                return;
            }
            interfaceC53449i1.setValue(list);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends C21063i> list) {
            m8956a(list);
            return Unit.f159932a;
        }
    }

    /* compiled from: BasicText.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Lx1/d;", "g", "()Lx1/d;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.d$m */
    public static final class m extends Lambda implements Function0<C81400d> {

        /* renamed from: d */
        public final /* synthetic */ C2366a1 f12322d;

        /* renamed from: e */
        public final /* synthetic */ C81400d f12323e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(C2366a1 c2366a1, C81400d c81400d) {
            super(0);
            this.f12322d = c2366a1;
            this.f12323e = c81400d;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final C81400d invoke() {
            C81400d c81400dM8887i;
            C2366a1 c2366a1 = this.f12322d;
            return (c2366a1 == null || (c81400dM8887i = c2366a1.m8887i()) == null) ? this.f12323e : c81400dM8887i;
        }
    }

    /* compiled from: BasicText.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Lx1/d;", "g", "()Lx1/d;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.d$n */
    public static final class n extends Lambda implements Function0<C81400d> {

        /* renamed from: d */
        public final /* synthetic */ C81400d f12324d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(C81400d c81400d) {
            super(0);
            this.f12324d = c81400d;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final C81400d invoke() {
            return this.f12324d;
        }
    }

    /* compiled from: BasicText.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lx0/m;", "", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx0/m;J)Ljava/lang/Long;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.d$o */
    public static final class o extends Lambda implements Function2<InterfaceC81235m, Long, Long> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC2613k0 f12325d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(InterfaceC2613k0 interfaceC2613k0) {
            super(2);
            this.f12325d = interfaceC2613k0;
        }

        /* renamed from: a */
        public final Long m8959a(@NotNull InterfaceC81235m interfaceC81235m, long j14) {
            if (C2619n0.m10206b(this.f12325d, j14)) {
                return Long.valueOf(j14);
            }
            return null;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Long invoke(InterfaceC81235m interfaceC81235m, Long l14) {
            return m8959a(interfaceC81235m, l14.longValue());
        }
    }

    /* compiled from: BasicText.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)Ljava/lang/Long;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.d$p */
    public static final class p extends Lambda implements Function1<Long, Long> {

        /* renamed from: d */
        public static final p f12326d = new p();

        public p() {
            super(1);
        }

        /* renamed from: a */
        public final Long m8960a(long j14) {
            return Long.valueOf(j14);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Long invoke(Long l14) {
            return m8960a(l14.longValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0111  */
    @kotlin.Deprecated
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final /* synthetic */ void m8942a(java.lang.String r21, androidx.compose.p019ui.Modifier r22, p724x1.TextStyle r23, kotlin.jvm.functions.Function1 r24, int r25, boolean r26, int r27, androidx.compose.runtime.InterfaceC3048a r28, int r29, int r30) {
        /*
            Method dump skipped, instructions count: 365
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.C2373d.m8942a(java.lang.String, androidx.compose.ui.Modifier, x1.v0, kotlin.jvm.functions.Function1, int, boolean, int, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:196:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00fe  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m8943b(@org.jetbrains.annotations.NotNull p724x1.C81400d r46, androidx.compose.p019ui.Modifier r47, p724x1.TextStyle r48, kotlin.jvm.functions.Function1<? super p724x1.TextLayoutResult, kotlin.Unit> r49, int r50, boolean r51, int r52, int r53, java.util.Map<java.lang.String, androidx.compose.foundation.text.C2574m> r54, androidx.compose.p019ui.graphics.InterfaceC3202n0 r55, androidx.compose.runtime.InterfaceC3048a r56, int r57, int r58) {
        /*
            Method dump skipped, instructions count: 1039
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.C2373d.m8943b(x1.d, androidx.compose.ui.Modifier, x1.v0, kotlin.jvm.functions.Function1, int, boolean, int, int, java.util.Map, androidx.compose.ui.graphics.n0, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:170:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00fd  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m8944c(@org.jetbrains.annotations.NotNull java.lang.String r43, androidx.compose.p019ui.Modifier r44, p724x1.TextStyle r45, kotlin.jvm.functions.Function1<? super p724x1.TextLayoutResult, kotlin.Unit> r46, int r47, boolean r48, int r49, int r50, androidx.compose.p019ui.graphics.InterfaceC3202n0 r51, androidx.compose.runtime.InterfaceC3048a r52, int r53, int r54) {
        /*
            Method dump skipped, instructions count: 930
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.C2373d.m8944c(java.lang.String, androidx.compose.ui.Modifier, x1.v0, kotlin.jvm.functions.Function1, int, boolean, int, int, androidx.compose.ui.graphics.n0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final C81400d m8945d(InterfaceC53449i1<C81400d> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: e */
    public static final void m8946e(InterfaceC53449i1<C81400d> interfaceC53449i1, C81400d c81400d) {
        interfaceC53449i1.setValue(c81400d);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x040b  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x040f  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x043c  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0453  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x045d  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x046e  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0478  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0491  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x049c  */
    /* JADX WARN: Removed duplicated region for block: B:276:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0116  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m8947f(androidx.compose.p019ui.Modifier r43, p724x1.C81400d r44, kotlin.jvm.functions.Function1<? super p724x1.TextLayoutResult, kotlin.Unit> r45, boolean r46, java.util.Map<java.lang.String, androidx.compose.foundation.text.C2574m> r47, p724x1.TextStyle r48, int r49, boolean r50, int r51, int r52, kotlin.AbstractC7402n.b r53, p195e0.C23739g r54, androidx.compose.p019ui.graphics.InterfaceC3202n0 r55, kotlin.jvm.functions.Function1<? super androidx.compose.foundation.text.modifiers.C2577b.TextSubstitutionValue, kotlin.Unit> r56, androidx.compose.runtime.InterfaceC3048a r57, int r58, int r59, int r60) {
        /*
            Method dump skipped, instructions count: 1220
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.C2373d.m8947f(androidx.compose.ui.Modifier, x1.d, kotlin.jvm.functions.Function1, boolean, java.util.Map, x1.v0, int, boolean, int, int, c2.n$b, e0.g, androidx.compose.ui.graphics.n0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: j */
    public static final List<Pair<AbstractC3298c1, Function0<C42765n>>> m8951j(List<? extends InterfaceC3318j0> list, Function0<Boolean> function0) {
        if (!function0.invoke().booleanValue()) {
            return null;
        }
        C2378e1 c2378e1 = new C2378e1();
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i14 = 0; i14 < size; i14++) {
            InterfaceC3318j0 interfaceC3318j0 = list.get(i14);
            Object parentData = interfaceC3318j0.getParentData();
            Intrinsics.m123813h(parentData, "null cannot be cast to non-null type androidx.compose.foundation.text.TextRangeLayoutModifier");
            C2375d1 c2375d1Mo8980a = ((TextRangeLayoutModifier) parentData).getMeasurePolicy().mo8980a(c2378e1);
            arrayList.add(new Pair(interfaceC3318j0.mo14089Y0(C42753b.INSTANCE.m134735b(c2375d1Mo8980a.getWidth(), c2375d1Mo8980a.getWidth(), c2375d1Mo8980a.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), c2375d1Mo8980a.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String())), c2375d1Mo8980a.m8963b()));
        }
        return arrayList;
    }

    /* renamed from: k */
    public static final InterfaceC81233k<Long, Long> m8952k(InterfaceC2613k0 interfaceC2613k0) {
        return C81234l.m256829a(new o(interfaceC2613k0), p.f12326d);
    }

    /* renamed from: l */
    public static final Modifier m8953l(Modifier modifier, C81400d c81400d, TextStyle textStyle, Function1<? super TextLayoutResult, Unit> function1, int i14, boolean z14, int i15, int i16, AbstractC7402n.b bVar, List<C81400d.Range<Placeholder>> list, Function1<? super List<C21063i>, Unit> function12, C23739g c23739g, InterfaceC3202n0 interfaceC3202n0, Function1<? super C2577b.TextSubstitutionValue, Unit> function13) {
        if (c23739g == null) {
            return modifier.then(Modifier.INSTANCE).then(new TextAnnotatedStringElement(c81400d, textStyle, bVar, function1, i14, z14, i15, i16, list, function12, null, interfaceC3202n0, function13, null));
        }
        return modifier.then(c23739g.getModifier()).then(new SelectableTextAnnotatedStringElement(c81400d, textStyle, bVar, function1, i14, z14, i15, i16, list, function12, c23739g, interfaceC3202n0, null));
    }
}
