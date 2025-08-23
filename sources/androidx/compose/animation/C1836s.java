package androidx.compose.animation;

import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.C3204n2;
import androidx.compose.p019ui.graphics.C3208o2;
import androidx.compose.p019ui.graphics.C3244y0;
import androidx.compose.p019ui.graphics.InterfaceC3247z0;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import io.ably.lib.transport.Defaults;
import kotlin.C53513x2;
import kotlin.C76885b2;
import kotlin.C76914j;
import kotlin.C76930n;
import kotlin.C76936o1;
import kotlin.C76945q2;
import kotlin.C76960v1;
import kotlin.C76963w1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC76931n0;
import kotlin.InterfaceC76972z1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p396l2.C42765n;
import p396l2.C42766o;
import p396l2.C42769r;
import p396l2.C42770s;

/* compiled from: EnterExitTransition.kt */
@Metadata(m122959d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u001a)\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a)\u0010\t\u001a\u00020\b2\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\t\u0010\n\u001aB\u0010\u0012\u001a\u00020\u00042\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00002!\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u000b0\fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001aB\u0010\u0015\u001a\u00020\b2\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00002!\u0010\u0014\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u000b0\fH\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a6\u0010\u001a\u001a\u00020\u00042\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0017\u001a\u00020\u00012\b\b\u0002\u0010\u0019\u001a\u00020\u0018H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a6\u0010\u001d\u001a\u00020\b2\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u001c\u001a\u00020\u00012\b\b\u0002\u0010\u0019\u001a\u00020\u0018H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001aX\u0010$\u001a\u00020\u00042\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\r0\u00002\b\b\u0002\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010\"\u001a\u00020!2#\b\u0002\u0010#\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\r0\fH\u0007¢\u0006\u0004\b$\u0010%\u001aX\u0010(\u001a\u00020\b2\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\r0\u00002\b\b\u0002\u0010&\u001a\u00020\u001f2\b\b\u0002\u0010\"\u001a\u00020!2#\b\u0002\u0010'\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\r0\fH\u0007¢\u0006\u0004\b(\u0010)\u001aX\u0010.\u001a\u00020\u00042\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\r0\u00002\b\b\u0002\u0010 \u001a\u00020*2\b\b\u0002\u0010\"\u001a\u00020!2#\b\u0002\u0010-\u001a\u001d\u0012\u0013\u0012\u00110+¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(,\u0012\u0004\u0012\u00020+0\fH\u0007¢\u0006\u0004\b.\u0010/\u001aX\u00103\u001a\u00020\u00042\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\r0\u00002\b\b\u0002\u0010 \u001a\u0002002\b\b\u0002\u0010\"\u001a\u00020!2#\b\u0002\u00102\u001a\u001d\u0012\u0013\u0012\u00110+¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(1\u0012\u0004\u0012\u00020+0\fH\u0007¢\u0006\u0004\b3\u00104\u001aX\u00106\u001a\u00020\b2\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\r0\u00002\b\b\u0002\u0010&\u001a\u00020*2\b\b\u0002\u0010\"\u001a\u00020!2#\b\u0002\u00105\u001a\u001d\u0012\u0013\u0012\u00110+¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(,\u0012\u0004\u0012\u00020+0\fH\u0007¢\u0006\u0004\b6\u00107\u001aX\u00109\u001a\u00020\b2\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\r0\u00002\b\b\u0002\u0010&\u001a\u0002002\b\b\u0002\u0010\"\u001a\u00020!2#\b\u0002\u00108\u001a\u001d\u0012\u0013\u0012\u00110+¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(1\u0012\u0004\u0012\u00020+0\fH\u0007¢\u0006\u0004\b9\u0010:\u001aD\u0010<\u001a\u00020\u00042\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00002#\b\u0002\u0010;\u001a\u001d\u0012\u0013\u0012\u00110+¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(,\u0012\u0004\u0012\u00020+0\fH\u0007¢\u0006\u0004\b<\u0010\u0013\u001aD\u0010>\u001a\u00020\u00042\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00002#\b\u0002\u0010=\u001a\u001d\u0012\u0013\u0012\u00110+¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(1\u0012\u0004\u0012\u00020+0\fH\u0007¢\u0006\u0004\b>\u0010\u0013\u001aD\u0010@\u001a\u00020\b2\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00002#\b\u0002\u0010?\u001a\u001d\u0012\u0013\u0012\u00110+¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(,\u0012\u0004\u0012\u00020+0\fH\u0007¢\u0006\u0004\b@\u0010\u0016\u001aD\u0010B\u001a\u00020\b2\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00002#\b\u0002\u0010A\u001a\u001d\u0012\u0013\u0012\u00110+¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(1\u0012\u0004\u0012\u00020+0\fH\u0007¢\u0006\u0004\bB\u0010\u0016\u001a\u0013\u0010C\u001a\u00020\u001f*\u00020*H\u0002¢\u0006\u0004\bC\u0010D\u001a\u0013\u0010E\u001a\u00020\u001f*\u000200H\u0002¢\u0006\u0004\bE\u0010F\u001aA\u0010P\u001a\u00020O*\b\u0012\u0004\u0012\u00020H0G2\u0006\u0010I\u001a\u00020\u00042\u0006\u0010J\u001a\u00020\b2\u000e\b\u0002\u0010L\u001a\b\u0012\u0004\u0012\u00020!0K2\u0006\u0010N\u001a\u00020MH\u0001¢\u0006\u0004\bP\u0010Q\u001a!\u0010R\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020H0G2\u0006\u0010I\u001a\u00020\u0004H\u0001¢\u0006\u0004\bR\u0010S\u001a!\u0010T\u001a\u00020\b*\b\u0012\u0004\u0012\u00020H0G2\u0006\u0010J\u001a\u00020\bH\u0001¢\u0006\u0004\bT\u0010U\u001a1\u0010W\u001a\u00020V*\b\u0012\u0004\u0012\u00020H0G2\u0006\u0010I\u001a\u00020\u00042\u0006\u0010J\u001a\u00020\b2\u0006\u0010N\u001a\u00020MH\u0003¢\u0006\u0004\bW\u0010X\" \u0010]\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020Z0Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\\"\u001a\u0010a\u001a\b\u0012\u0004\u0012\u00020\u00010^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`\"\u001a\u0010c\u001a\b\u0012\u0004\u0012\u00020\u000b0^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010`\"\u001a\u0010e\u001a\b\u0012\u0004\u0012\u00020\r0^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010`\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006h²\u0006\u000e\u0010f\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010g\u001a\u00020\b8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lv/n0;", "", "animationSpec", "initialAlpha", "Landroidx/compose/animation/u;", "n", "(Lv/n0;F)Landroidx/compose/animation/u;", "targetAlpha", "Landroidx/compose/animation/w;", "p", "(Lv/n0;F)Landroidx/compose/animation/w;", "Ll2/n;", "Lkotlin/Function1;", "Ll2/r;", "Lkotlin/ParameterName;", "name", "fullSize", "initialOffset", "B", "(Lv/n0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/animation/u;", "targetOffset", "H", "(Lv/n0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/animation/w;", "initialScale", "Landroidx/compose/ui/graphics/n2;", "transformOrigin", "r", "(Lv/n0;FJ)Landroidx/compose/animation/u;", "targetScale", "t", "(Lv/n0;FJ)Landroidx/compose/animation/w;", "Landroidx/compose/ui/c;", "expandFrom", "", "clip", "initialSize", "j", "(Lv/n0;Landroidx/compose/ui/c;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/animation/u;", "shrinkTowards", "targetSize", "x", "(Lv/n0;Landroidx/compose/ui/c;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/animation/w;", "Landroidx/compose/ui/c$b;", "", "fullWidth", "initialWidth", "h", "(Lv/n0;Landroidx/compose/ui/c$b;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/animation/u;", "Landroidx/compose/ui/c$c;", "fullHeight", "initialHeight", "l", "(Lv/n0;Landroidx/compose/ui/c$c;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/animation/u;", "targetWidth", Defaults.ABLY_VERSION_PARAM, "(Lv/n0;Landroidx/compose/ui/c$b;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/animation/w;", "targetHeight", "z", "(Lv/n0;Landroidx/compose/ui/c$c;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/animation/w;", "initialOffsetX", "D", "initialOffsetY", "F", "targetOffsetX", "J", "targetOffsetY", "L", "N", "(Landroidx/compose/ui/c$b;)Landroidx/compose/ui/c;", "O", "(Landroidx/compose/ui/c$c;)Landroidx/compose/ui/c;", "Lv/v1;", "Landroidx/compose/animation/p;", "enter", "exit", "Lkotlin/Function0;", "isEnabled", "", PillElement.JSON_PROPERTY_LABEL, "Landroidx/compose/ui/Modifier;", "g", "(Lv/v1;Landroidx/compose/animation/u;Landroidx/compose/animation/w;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/runtime/a;II)Landroidx/compose/ui/Modifier;", "P", "(Lv/v1;Landroidx/compose/animation/u;Landroidx/compose/runtime/a;I)Landroidx/compose/animation/u;", "S", "(Lv/v1;Landroidx/compose/animation/w;Landroidx/compose/runtime/a;I)Landroidx/compose/animation/w;", "Landroidx/compose/animation/b0;", "e", "(Lv/v1;Landroidx/compose/animation/u;Landroidx/compose/animation/w;Ljava/lang/String;Landroidx/compose/runtime/a;I)Landroidx/compose/animation/b0;", "Lv/z1;", "Lv/n;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lv/z1;", "TransformOriginVectorConverter", "Lv/o1;", "b", "Lv/o1;", "DefaultAlphaAndScaleSpring", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "DefaultOffsetAnimationSpec", "d", "DefaultSizeAnimationSpec", "activeEnter", "activeExit", "animation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.animation.s */
/* loaded from: classes.dex */
public final class C1836s {

    /* renamed from: a */
    @NotNull
    public static final InterfaceC76972z1<C3204n2, C76930n> f8892a = C76885b2.m240858a(a.f8896d, b.f8898d);

    /* renamed from: b */
    @NotNull
    public static final C76936o1<Float> f8893b = C76914j.m240972l(0.0f, 400.0f, null, 5, null);

    /* renamed from: c */
    @NotNull
    public static final C76936o1<C42765n> f8894c = C76914j.m240972l(0.0f, 400.0f, C42765n.m134802b(C76945q2.m241077e(C42765n.INSTANCE)), 1, null);

    /* renamed from: d */
    @NotNull
    public static final C76936o1<C42769r> f8895d = C76914j.m240972l(0.0f, 400.0f, C42769r.m134841b(C76945q2.m241078f(C42769r.INSTANCE)), 1, null);

    /* compiled from: EnterExitTransition.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/graphics/n2;", "it", "Lv/n;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)Lv/n;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.animation.s$a */
    public static final class a extends Lambda implements Function1<C3204n2, C76930n> {

        /* renamed from: d */
        public static final a f8896d = new a();

        public a() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final C76930n m6534a(long j14) {
            return new C76930n(C3204n2.m13510f(j14), C3204n2.m13511g(j14));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ C76930n invoke(C3204n2 c3204n2) {
            return m6534a(c3204n2.getPackedValue());
        }
    }

    /* compiled from: EnterExitTransition.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ll2/r;", "it", "Ll2/n;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)J"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.animation.s$a0 */
    public static final class a0 extends Lambda implements Function1<C42769r, C42765n> {

        /* renamed from: d */
        public final /* synthetic */ Function1<Integer, Integer> f8897d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a0(Function1<? super Integer, Integer> function1) {
            super(1);
            this.f8897d = function1;
        }

        /* renamed from: a */
        public final long m6535a(long j14) {
            return C42766o.m134819a(this.f8897d.invoke(Integer.valueOf(C42769r.m134846g(j14))).intValue(), 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ C42765n invoke(C42769r c42769r) {
            return C42765n.m134802b(m6535a(c42769r.getPackedValue()));
        }
    }

    /* compiled from: EnterExitTransition.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lv/n;", "it", "Landroidx/compose/ui/graphics/n2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv/n;)J"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.animation.s$b */
    public static final class b extends Lambda implements Function1<C76930n, C3204n2> {

        /* renamed from: d */
        public static final b f8898d = new b();

        public b() {
            super(1);
        }

        /* renamed from: a */
        public final long m6536a(@NotNull C76930n c76930n) {
            return C3208o2.m13518a(c76930n.getV1(), c76930n.getV2());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ C3204n2 invoke(C76930n c76930n) {
            return C3204n2.m13506b(m6536a(c76930n));
        }
    }

    /* compiled from: EnterExitTransition.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.animation.s$b0 */
    public static final class b0 extends Lambda implements Function1<Integer, Integer> {

        /* renamed from: d */
        public static final b0 f8899d = new b0();

        public b0() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final Integer m6537a(int i14) {
            return Integer.valueOf((-i14) / 2);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return m6537a(num.intValue());
        }
    }

    /* compiled from: EnterExitTransition.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lv/v1$b;", "Landroidx/compose/animation/p;", "Lv/n0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv/v1$b;)Lv/n0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.animation.s$c */
    public static final class c extends Lambda implements Function1<C76960v1.b<EnumC1831p>, InterfaceC76931n0<Float>> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC1840u f8900d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC1844w f8901e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(AbstractC1840u abstractC1840u, AbstractC1844w abstractC1844w) {
            super(1);
            this.f8900d = abstractC1840u;
            this.f8901e = abstractC1844w;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC76931n0<Float> invoke(@NotNull C76960v1.b<EnumC1831p> bVar) {
            InterfaceC76931n0<Float> interfaceC76931n0M6623b;
            InterfaceC76931n0<Float> interfaceC76931n0M6623b2;
            EnumC1831p enumC1831p = EnumC1831p.PreEnter;
            EnumC1831p enumC1831p2 = EnumC1831p.Visible;
            if (bVar.m241227a(enumC1831p, enumC1831p2)) {
                Fade fade = this.f8900d.getData().getFade();
                return (fade == null || (interfaceC76931n0M6623b2 = fade.m6623b()) == null) ? C1836s.f8893b : interfaceC76931n0M6623b2;
            }
            if (!bVar.m241227a(enumC1831p2, EnumC1831p.PostExit)) {
                return C1836s.f8893b;
            }
            Fade fade2 = this.f8901e.getData().getFade();
            return (fade2 == null || (interfaceC76931n0M6623b = fade2.m6623b()) == null) ? C1836s.f8893b : interfaceC76931n0M6623b;
        }
    }

    /* compiled from: EnterExitTransition.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ll2/r;", "it", "Ll2/n;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)J"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.animation.s$c0 */
    public static final class c0 extends Lambda implements Function1<C42769r, C42765n> {

        /* renamed from: d */
        public final /* synthetic */ Function1<Integer, Integer> f8902d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c0(Function1<? super Integer, Integer> function1) {
            super(1);
            this.f8902d = function1;
        }

        /* renamed from: a */
        public final long m6539a(long j14) {
            return C42766o.m134819a(0, this.f8902d.invoke(Integer.valueOf(C42769r.m134845f(j14))).intValue());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ C42765n invoke(C42769r c42769r) {
            return C42765n.m134802b(m6539a(c42769r.getPackedValue()));
        }
    }

    /* compiled from: EnterExitTransition.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/animation/p;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/animation/p;)Ljava/lang/Float;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.animation.s$d */
    public static final class d extends Lambda implements Function1<EnumC1831p, Float> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC1840u f8903d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC1844w f8904e;

        /* compiled from: EnterExitTransition.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.animation.s$d$a */
        public /* synthetic */ class a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f8905a;

            static {
                int[] iArr = new int[EnumC1831p.values().length];
                try {
                    iArr[EnumC1831p.Visible.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC1831p.PreEnter.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC1831p.PostExit.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f8905a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(AbstractC1840u abstractC1840u, AbstractC1844w abstractC1844w) {
            super(1);
            this.f8903d = abstractC1840u;
            this.f8904e = abstractC1844w;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Float invoke(@NotNull EnumC1831p enumC1831p) {
            int i14 = a.f8905a[enumC1831p.ordinal()];
            float alpha = 1.0f;
            if (i14 != 1) {
                if (i14 == 2) {
                    Fade fade = this.f8903d.getData().getFade();
                    if (fade != null) {
                        alpha = fade.getAlpha();
                    }
                } else {
                    if (i14 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    Fade fade2 = this.f8904e.getData().getFade();
                    if (fade2 != null) {
                        alpha = fade2.getAlpha();
                    }
                }
            }
            return Float.valueOf(alpha);
        }
    }

    /* compiled from: EnterExitTransition.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/graphics/z0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/graphics/z0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.animation.s$e */
    public static final class e extends Lambda implements Function1<InterfaceC3247z0, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<Float> f8906d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53426d3<Float> f8907e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53426d3<C3204n2> f8908f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC53426d3<Float> interfaceC53426d3, InterfaceC53426d3<Float> interfaceC53426d32, InterfaceC53426d3<C3204n2> interfaceC53426d33) {
            super(1);
            this.f8906d = interfaceC53426d3;
            this.f8907e = interfaceC53426d32;
            this.f8908f = interfaceC53426d33;
        }

        /* renamed from: a */
        public final void m6541a(@NotNull InterfaceC3247z0 interfaceC3247z0) {
            InterfaceC53426d3<Float> interfaceC53426d3 = this.f8906d;
            interfaceC3247z0.mo13162c(interfaceC53426d3 != null ? interfaceC53426d3.getValue().floatValue() : 1.0f);
            InterfaceC53426d3<Float> interfaceC53426d32 = this.f8907e;
            interfaceC3247z0.mo13171j(interfaceC53426d32 != null ? interfaceC53426d32.getValue().floatValue() : 1.0f);
            InterfaceC53426d3<Float> interfaceC53426d33 = this.f8907e;
            interfaceC3247z0.mo13174l(interfaceC53426d33 != null ? interfaceC53426d33.getValue().floatValue() : 1.0f);
            InterfaceC53426d3<C3204n2> interfaceC53426d34 = this.f8908f;
            interfaceC3247z0.mo13159W(interfaceC53426d34 != null ? interfaceC53426d34.getValue().getPackedValue() : C3204n2.INSTANCE.m13515a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3247z0 interfaceC3247z0) {
            m6541a(interfaceC3247z0);
            return Unit.f159932a;
        }
    }

    /* compiled from: EnterExitTransition.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lv/v1$b;", "Landroidx/compose/animation/p;", "Lv/n0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv/v1$b;)Lv/n0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.animation.s$f */
    public static final class f extends Lambda implements Function1<C76960v1.b<EnumC1831p>, InterfaceC76931n0<Float>> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC1840u f8909d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC1844w f8910e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(AbstractC1840u abstractC1840u, AbstractC1844w abstractC1844w) {
            super(1);
            this.f8909d = abstractC1840u;
            this.f8910e = abstractC1844w;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC76931n0<Float> invoke(@NotNull C76960v1.b<EnumC1831p> bVar) {
            InterfaceC76931n0<Float> interfaceC76931n0M6383a;
            InterfaceC76931n0<Float> interfaceC76931n0M6383a2;
            EnumC1831p enumC1831p = EnumC1831p.PreEnter;
            EnumC1831p enumC1831p2 = EnumC1831p.Visible;
            if (bVar.m241227a(enumC1831p, enumC1831p2)) {
                Scale scale = this.f8909d.getData().getScale();
                return (scale == null || (interfaceC76931n0M6383a2 = scale.m6383a()) == null) ? C1836s.f8893b : interfaceC76931n0M6383a2;
            }
            if (!bVar.m241227a(enumC1831p2, EnumC1831p.PostExit)) {
                return C1836s.f8893b;
            }
            Scale scale2 = this.f8910e.getData().getScale();
            return (scale2 == null || (interfaceC76931n0M6383a = scale2.m6383a()) == null) ? C1836s.f8893b : interfaceC76931n0M6383a;
        }
    }

    /* compiled from: EnterExitTransition.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/animation/p;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/animation/p;)Ljava/lang/Float;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.animation.s$g */
    public static final class g extends Lambda implements Function1<EnumC1831p, Float> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC1840u f8911d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC1844w f8912e;

        /* compiled from: EnterExitTransition.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.animation.s$g$a */
        public /* synthetic */ class a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f8913a;

            static {
                int[] iArr = new int[EnumC1831p.values().length];
                try {
                    iArr[EnumC1831p.Visible.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC1831p.PreEnter.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC1831p.PostExit.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f8913a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(AbstractC1840u abstractC1840u, AbstractC1844w abstractC1844w) {
            super(1);
            this.f8911d = abstractC1840u;
            this.f8912e = abstractC1844w;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Float invoke(@NotNull EnumC1831p enumC1831p) {
            int i14 = a.f8913a[enumC1831p.ordinal()];
            float scale = 1.0f;
            if (i14 != 1) {
                if (i14 == 2) {
                    Scale scale2 = this.f8911d.getData().getScale();
                    if (scale2 != null) {
                        scale = scale2.getScale();
                    }
                } else {
                    if (i14 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    Scale scale3 = this.f8912e.getData().getScale();
                    if (scale3 != null) {
                        scale = scale3.getScale();
                    }
                }
            }
            return Float.valueOf(scale);
        }
    }

    /* compiled from: EnterExitTransition.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lv/v1$b;", "Landroidx/compose/animation/p;", "Lv/n0;", "Landroidx/compose/ui/graphics/n2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv/v1$b;)Lv/n0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.animation.s$h */
    public static final class h extends Lambda implements Function1<C76960v1.b<EnumC1831p>, InterfaceC76931n0<C3204n2>> {

        /* renamed from: d */
        public static final h f8914d = new h();

        public h() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC76931n0<C3204n2> invoke(@NotNull C76960v1.b<EnumC1831p> bVar) {
            return C76914j.m240972l(0.0f, 0.0f, null, 7, null);
        }
    }

    /* compiled from: EnterExitTransition.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/animation/p;", "it", "Landroidx/compose/ui/graphics/n2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/animation/p;)J"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.animation.s$i */
    public static final class i extends Lambda implements Function1<EnumC1831p, C3204n2> {

        /* renamed from: d */
        public final /* synthetic */ C3204n2 f8915d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC1840u f8916e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC1844w f8917f;

        /* compiled from: EnterExitTransition.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.animation.s$i$a */
        public /* synthetic */ class a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f8918a;

            static {
                int[] iArr = new int[EnumC1831p.values().length];
                try {
                    iArr[EnumC1831p.Visible.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC1831p.PreEnter.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC1831p.PostExit.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f8918a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(C3204n2 c3204n2, AbstractC1840u abstractC1840u, AbstractC1844w abstractC1844w) {
            super(1);
            this.f8915d = c3204n2;
            this.f8916e = abstractC1840u;
            this.f8917f = abstractC1844w;
        }

        /* renamed from: a */
        public final long m6545a(@NotNull EnumC1831p enumC1831p) {
            C3204n2 c3204n2M13506b;
            long transformOrigin;
            long transformOrigin2;
            int i14 = a.f8918a[enumC1831p.ordinal()];
            if (i14 != 1) {
                c3204n2M13506b = null;
                if (i14 == 2) {
                    Scale scale = this.f8916e.getData().getScale();
                    if (scale != null) {
                        transformOrigin = scale.getTransformOrigin();
                    } else {
                        Scale scale2 = this.f8917f.getData().getScale();
                        if (scale2 != null) {
                            transformOrigin = scale2.getTransformOrigin();
                        }
                    }
                    c3204n2M13506b = C3204n2.m13506b(transformOrigin);
                } else {
                    if (i14 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    Scale scale3 = this.f8917f.getData().getScale();
                    if (scale3 != null) {
                        transformOrigin2 = scale3.getTransformOrigin();
                    } else {
                        Scale scale4 = this.f8916e.getData().getScale();
                        if (scale4 != null) {
                            transformOrigin2 = scale4.getTransformOrigin();
                        }
                    }
                    c3204n2M13506b = C3204n2.m13506b(transformOrigin2);
                }
            } else {
                c3204n2M13506b = this.f8915d;
            }
            return c3204n2M13506b != null ? c3204n2M13506b.getPackedValue() : C3204n2.INSTANCE.m13515a();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ C3204n2 invoke(EnumC1831p enumC1831p) {
            return C3204n2.m13506b(m6545a(enumC1831p));
        }
    }

    /* compiled from: EnterExitTransition.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.animation.s$j */
    public static final class j extends Lambda implements Function0<Boolean> {

        /* renamed from: d */
        public static final j f8919d = new j();

        public j() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Boolean invoke() {
            return Boolean.TRUE;
        }
    }

    /* compiled from: EnterExitTransition.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/graphics/z0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/graphics/z0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.animation.s$k */
    public static final class k extends Lambda implements Function1<InterfaceC3247z0, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f8920d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Boolean> f8921e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(boolean z14, Function0<Boolean> function0) {
            super(1);
            this.f8920d = z14;
            this.f8921e = function0;
        }

        /* renamed from: a */
        public final void m6546a(@NotNull InterfaceC3247z0 interfaceC3247z0) {
            interfaceC3247z0.mo13185t(!this.f8920d && this.f8921e.invoke().booleanValue());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3247z0 interfaceC3247z0) {
            m6546a(interfaceC3247z0);
            return Unit.f159932a;
        }
    }

    /* compiled from: EnterExitTransition.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.animation.s$l */
    public static final class l extends Lambda implements Function1<Integer, Integer> {

        /* renamed from: d */
        public static final l f8922d = new l();

        public l() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final Integer m6547a(int i14) {
            return 0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return m6547a(num.intValue());
        }
    }

    /* compiled from: EnterExitTransition.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ll2/r;", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)J"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.animation.s$m */
    public static final class m extends Lambda implements Function1<C42769r, C42769r> {

        /* renamed from: d */
        public final /* synthetic */ Function1<Integer, Integer> f8923d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public m(Function1<? super Integer, Integer> function1) {
            super(1);
            this.f8923d = function1;
        }

        /* renamed from: a */
        public final long m6548a(long j14) {
            return C42770s.m134851a(this.f8923d.invoke(Integer.valueOf(C42769r.m134846g(j14))).intValue(), C42769r.m134845f(j14));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ C42769r invoke(C42769r c42769r) {
            return C42769r.m134841b(m6548a(c42769r.getPackedValue()));
        }
    }

    /* compiled from: EnterExitTransition.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ll2/r;", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)J"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.animation.s$n */
    public static final class n extends Lambda implements Function1<C42769r, C42769r> {

        /* renamed from: d */
        public static final n f8924d = new n();

        public n() {
            super(1);
        }

        /* renamed from: a */
        public final long m6549a(long j14) {
            return C42770s.m134851a(0, 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ C42769r invoke(C42769r c42769r) {
            return C42769r.m134841b(m6549a(c42769r.getPackedValue()));
        }
    }

    /* compiled from: EnterExitTransition.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.animation.s$o */
    public static final class o extends Lambda implements Function1<Integer, Integer> {

        /* renamed from: d */
        public static final o f8925d = new o();

        public o() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final Integer m6550a(int i14) {
            return 0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return m6550a(num.intValue());
        }
    }

    /* compiled from: EnterExitTransition.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ll2/r;", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)J"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.animation.s$p */
    public static final class p extends Lambda implements Function1<C42769r, C42769r> {

        /* renamed from: d */
        public final /* synthetic */ Function1<Integer, Integer> f8926d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public p(Function1<? super Integer, Integer> function1) {
            super(1);
            this.f8926d = function1;
        }

        /* renamed from: a */
        public final long m6551a(long j14) {
            return C42770s.m134851a(C42769r.m134846g(j14), this.f8926d.invoke(Integer.valueOf(C42769r.m134845f(j14))).intValue());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ C42769r invoke(C42769r c42769r) {
            return C42769r.m134841b(m6551a(c42769r.getPackedValue()));
        }
    }

    /* compiled from: EnterExitTransition.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.animation.s$q */
    public static final class q extends Lambda implements Function1<Integer, Integer> {

        /* renamed from: d */
        public static final q f8927d = new q();

        public q() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final Integer m6552a(int i14) {
            return 0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return m6552a(num.intValue());
        }
    }

    /* compiled from: EnterExitTransition.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ll2/r;", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)J"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.animation.s$r */
    public static final class r extends Lambda implements Function1<C42769r, C42769r> {

        /* renamed from: d */
        public final /* synthetic */ Function1<Integer, Integer> f8928d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public r(Function1<? super Integer, Integer> function1) {
            super(1);
            this.f8928d = function1;
        }

        /* renamed from: a */
        public final long m6553a(long j14) {
            return C42770s.m134851a(this.f8928d.invoke(Integer.valueOf(C42769r.m134846g(j14))).intValue(), C42769r.m134845f(j14));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ C42769r invoke(C42769r c42769r) {
            return C42769r.m134841b(m6553a(c42769r.getPackedValue()));
        }
    }

    /* compiled from: EnterExitTransition.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ll2/r;", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)J"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.animation.s$s */
    public static final class s extends Lambda implements Function1<C42769r, C42769r> {

        /* renamed from: d */
        public static final s f8929d = new s();

        public s() {
            super(1);
        }

        /* renamed from: a */
        public final long m6554a(long j14) {
            return C42770s.m134851a(0, 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ C42769r invoke(C42769r c42769r) {
            return C42769r.m134841b(m6554a(c42769r.getPackedValue()));
        }
    }

    /* compiled from: EnterExitTransition.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.animation.s$t */
    public static final class t extends Lambda implements Function1<Integer, Integer> {

        /* renamed from: d */
        public static final t f8930d = new t();

        public t() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final Integer m6555a(int i14) {
            return 0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return m6555a(num.intValue());
        }
    }

    /* compiled from: EnterExitTransition.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ll2/r;", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)J"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.animation.s$u */
    public static final class u extends Lambda implements Function1<C42769r, C42769r> {

        /* renamed from: d */
        public final /* synthetic */ Function1<Integer, Integer> f8931d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public u(Function1<? super Integer, Integer> function1) {
            super(1);
            this.f8931d = function1;
        }

        /* renamed from: a */
        public final long m6556a(long j14) {
            return C42770s.m134851a(C42769r.m134846g(j14), this.f8931d.invoke(Integer.valueOf(C42769r.m134845f(j14))).intValue());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ C42769r invoke(C42769r c42769r) {
            return C42769r.m134841b(m6556a(c42769r.getPackedValue()));
        }
    }

    /* compiled from: EnterExitTransition.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.animation.s$v */
    public static final class v extends Lambda implements Function1<Integer, Integer> {

        /* renamed from: d */
        public static final v f8932d = new v();

        public v() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final Integer m6557a(int i14) {
            return Integer.valueOf((-i14) / 2);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return m6557a(num.intValue());
        }
    }

    /* compiled from: EnterExitTransition.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ll2/r;", "it", "Ll2/n;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)J"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.animation.s$w */
    public static final class w extends Lambda implements Function1<C42769r, C42765n> {

        /* renamed from: d */
        public final /* synthetic */ Function1<Integer, Integer> f8933d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public w(Function1<? super Integer, Integer> function1) {
            super(1);
            this.f8933d = function1;
        }

        /* renamed from: a */
        public final long m6558a(long j14) {
            return C42766o.m134819a(this.f8933d.invoke(Integer.valueOf(C42769r.m134846g(j14))).intValue(), 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ C42765n invoke(C42769r c42769r) {
            return C42765n.m134802b(m6558a(c42769r.getPackedValue()));
        }
    }

    /* compiled from: EnterExitTransition.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.animation.s$x */
    public static final class x extends Lambda implements Function1<Integer, Integer> {

        /* renamed from: d */
        public static final x f8934d = new x();

        public x() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final Integer m6559a(int i14) {
            return Integer.valueOf((-i14) / 2);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return m6559a(num.intValue());
        }
    }

    /* compiled from: EnterExitTransition.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ll2/r;", "it", "Ll2/n;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)J"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.animation.s$y */
    public static final class y extends Lambda implements Function1<C42769r, C42765n> {

        /* renamed from: d */
        public final /* synthetic */ Function1<Integer, Integer> f8935d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public y(Function1<? super Integer, Integer> function1) {
            super(1);
            this.f8935d = function1;
        }

        /* renamed from: a */
        public final long m6560a(long j14) {
            return C42766o.m134819a(0, this.f8935d.invoke(Integer.valueOf(C42769r.m134845f(j14))).intValue());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ C42765n invoke(C42769r c42769r) {
            return C42765n.m134802b(m6560a(c42769r.getPackedValue()));
        }
    }

    /* compiled from: EnterExitTransition.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.animation.s$z */
    public static final class z extends Lambda implements Function1<Integer, Integer> {

        /* renamed from: d */
        public static final z f8936d = new z();

        public z() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final Integer m6561a(int i14) {
            return Integer.valueOf((-i14) / 2);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return m6561a(num.intValue());
        }
    }

    /* renamed from: A */
    public static /* synthetic */ AbstractC1844w m6487A(InterfaceC76931n0 interfaceC76931n0, InterfaceC3070c.c cVar, boolean z14, Function1 function1, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            interfaceC76931n0 = C76914j.m240972l(0.0f, 400.0f, C42769r.m134841b(C76945q2.m241078f(C42769r.INSTANCE)), 1, null);
        }
        if ((i14 & 2) != 0) {
            cVar = InterfaceC3070c.INSTANCE.m12798a();
        }
        if ((i14 & 4) != 0) {
            z14 = true;
        }
        if ((i14 & 8) != 0) {
            function1 = t.f8930d;
        }
        return m6533z(interfaceC76931n0, cVar, z14, function1);
    }

    @NotNull
    /* renamed from: B */
    public static final AbstractC1840u m6488B(@NotNull InterfaceC76931n0<C42765n> interfaceC76931n0, @NotNull Function1<? super C42769r, C42765n> function1) {
        return new C1842v(new TransitionData(null, new Slide(function1, interfaceC76931n0), null, null, false, null, 61, null));
    }

    /* renamed from: C */
    public static /* synthetic */ AbstractC1840u m6489C(InterfaceC76931n0 interfaceC76931n0, Function1 function1, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            interfaceC76931n0 = C76914j.m240972l(0.0f, 400.0f, C42765n.m134802b(C76945q2.m241077e(C42765n.INSTANCE)), 1, null);
        }
        return m6488B(interfaceC76931n0, function1);
    }

    @NotNull
    /* renamed from: D */
    public static final AbstractC1840u m6490D(@NotNull InterfaceC76931n0<C42765n> interfaceC76931n0, @NotNull Function1<? super Integer, Integer> function1) {
        return m6488B(interfaceC76931n0, new w(function1));
    }

    /* renamed from: E */
    public static /* synthetic */ AbstractC1840u m6491E(InterfaceC76931n0 interfaceC76931n0, Function1 function1, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            interfaceC76931n0 = C76914j.m240972l(0.0f, 400.0f, C42765n.m134802b(C76945q2.m241077e(C42765n.INSTANCE)), 1, null);
        }
        if ((i14 & 2) != 0) {
            function1 = v.f8932d;
        }
        return m6490D(interfaceC76931n0, function1);
    }

    @NotNull
    /* renamed from: F */
    public static final AbstractC1840u m6492F(@NotNull InterfaceC76931n0<C42765n> interfaceC76931n0, @NotNull Function1<? super Integer, Integer> function1) {
        return m6488B(interfaceC76931n0, new y(function1));
    }

    /* renamed from: G */
    public static /* synthetic */ AbstractC1840u m6493G(InterfaceC76931n0 interfaceC76931n0, Function1 function1, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            interfaceC76931n0 = C76914j.m240972l(0.0f, 400.0f, C42765n.m134802b(C76945q2.m241077e(C42765n.INSTANCE)), 1, null);
        }
        if ((i14 & 2) != 0) {
            function1 = x.f8934d;
        }
        return m6492F(interfaceC76931n0, function1);
    }

    @NotNull
    /* renamed from: H */
    public static final AbstractC1844w m6494H(@NotNull InterfaceC76931n0<C42765n> interfaceC76931n0, @NotNull Function1<? super C42769r, C42765n> function1) {
        return new C1846x(new TransitionData(null, new Slide(function1, interfaceC76931n0), null, null, false, null, 61, null));
    }

    /* renamed from: I */
    public static /* synthetic */ AbstractC1844w m6495I(InterfaceC76931n0 interfaceC76931n0, Function1 function1, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            interfaceC76931n0 = C76914j.m240972l(0.0f, 400.0f, C42765n.m134802b(C76945q2.m241077e(C42765n.INSTANCE)), 1, null);
        }
        return m6494H(interfaceC76931n0, function1);
    }

    @NotNull
    /* renamed from: J */
    public static final AbstractC1844w m6496J(@NotNull InterfaceC76931n0<C42765n> interfaceC76931n0, @NotNull Function1<? super Integer, Integer> function1) {
        return m6494H(interfaceC76931n0, new a0(function1));
    }

    /* renamed from: K */
    public static /* synthetic */ AbstractC1844w m6497K(InterfaceC76931n0 interfaceC76931n0, Function1 function1, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            interfaceC76931n0 = C76914j.m240972l(0.0f, 400.0f, C42765n.m134802b(C76945q2.m241077e(C42765n.INSTANCE)), 1, null);
        }
        if ((i14 & 2) != 0) {
            function1 = z.f8936d;
        }
        return m6496J(interfaceC76931n0, function1);
    }

    @NotNull
    /* renamed from: L */
    public static final AbstractC1844w m6498L(@NotNull InterfaceC76931n0<C42765n> interfaceC76931n0, @NotNull Function1<? super Integer, Integer> function1) {
        return m6494H(interfaceC76931n0, new c0(function1));
    }

    /* renamed from: M */
    public static /* synthetic */ AbstractC1844w m6499M(InterfaceC76931n0 interfaceC76931n0, Function1 function1, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            interfaceC76931n0 = C76914j.m240972l(0.0f, 400.0f, C42765n.m134802b(C76945q2.m241077e(C42765n.INSTANCE)), 1, null);
        }
        if ((i14 & 2) != 0) {
            function1 = b0.f8899d;
        }
        return m6498L(interfaceC76931n0, function1);
    }

    /* renamed from: N */
    public static final InterfaceC3070c m6500N(InterfaceC3070c.b bVar) {
        InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
        return Intrinsics.m123810e(bVar, companion.m12808k()) ? companion.m12805h() : Intrinsics.m123810e(bVar, companion.m12807j()) ? companion.m12803f() : companion.m12802e();
    }

    /* renamed from: O */
    public static final InterfaceC3070c m6501O(InterfaceC3070c.c cVar) {
        InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
        return Intrinsics.m123810e(cVar, companion.m12809l()) ? companion.m12810m() : Intrinsics.m123810e(cVar, companion.m12798a()) ? companion.m12799b() : companion.m12802e();
    }

    @NotNull
    /* renamed from: P */
    public static final AbstractC1840u m6502P(@NotNull C76960v1<EnumC1831p> c76960v1, @NotNull AbstractC1840u abstractC1840u, InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(21614502, i14, -1, "androidx.compose.animation.trackActiveEnter (EnterExitTransition.kt:910)");
        }
        boolean z14 = (((i14 & 14) ^ 6) > 4 && interfaceC3048a.mo12268t(c76960v1)) || (i14 & 6) == 4;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = C53513x2.m167685f(abstractC1840u, null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
        if (c76960v1.m241198h() == c76960v1.m241205o() && c76960v1.m241198h() == EnumC1831p.Visible) {
            if (c76960v1.m241210t()) {
                m6504R(interfaceC53449i1, abstractC1840u);
            } else {
                m6504R(interfaceC53449i1, AbstractC1840u.INSTANCE.m6606a());
            }
        } else if (c76960v1.m241205o() == EnumC1831p.Visible) {
            m6504R(interfaceC53449i1, m6503Q(interfaceC53449i1).m6605c(abstractC1840u));
        }
        AbstractC1840u abstractC1840uM6503Q = m6503Q(interfaceC53449i1);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return abstractC1840uM6503Q;
    }

    /* renamed from: Q */
    public static final AbstractC1840u m6503Q(InterfaceC53449i1<AbstractC1840u> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: R */
    public static final void m6504R(InterfaceC53449i1<AbstractC1840u> interfaceC53449i1, AbstractC1840u abstractC1840u) {
        interfaceC53449i1.setValue(abstractC1840u);
    }

    @NotNull
    /* renamed from: S */
    public static final AbstractC1844w m6505S(@NotNull C76960v1<EnumC1831p> c76960v1, @NotNull AbstractC1844w abstractC1844w, InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1363864804, i14, -1, "androidx.compose.animation.trackActiveExit (EnterExitTransition.kt:930)");
        }
        boolean z14 = (((i14 & 14) ^ 6) > 4 && interfaceC3048a.mo12268t(c76960v1)) || (i14 & 6) == 4;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = C53513x2.m167685f(abstractC1844w, null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
        if (c76960v1.m241198h() == c76960v1.m241205o() && c76960v1.m241198h() == EnumC1831p.Visible) {
            if (c76960v1.m241210t()) {
                m6507U(interfaceC53449i1, abstractC1844w);
            } else {
                m6507U(interfaceC53449i1, AbstractC1844w.INSTANCE.m6616a());
            }
        } else if (c76960v1.m241205o() != EnumC1831p.Visible) {
            m6507U(interfaceC53449i1, m6506T(interfaceC53449i1).m6615c(abstractC1844w));
        }
        AbstractC1844w abstractC1844wM6506T = m6506T(interfaceC53449i1);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return abstractC1844wM6506T;
    }

    /* renamed from: T */
    public static final AbstractC1844w m6506T(InterfaceC53449i1<AbstractC1844w> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: U */
    public static final void m6507U(InterfaceC53449i1<AbstractC1844w> interfaceC53449i1, AbstractC1844w abstractC1844w) {
        interfaceC53449i1.setValue(abstractC1844w);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x011e A[PHI: r1
  0x011e: PHI (r1v11 androidx.compose.animation.u) = (r1v9 androidx.compose.animation.u), (r1v12 androidx.compose.animation.u) binds: [B:42:0x011c, B:38:0x0115] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0139 A[PHI: r2
  0x0139: PHI (r2v10 androidx.compose.animation.w) = (r2v8 androidx.compose.animation.w), (r2v11 androidx.compose.animation.w) binds: [B:52:0x0137, B:48:0x0130] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0182  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.compose.animation.InterfaceC1803b0 m6512e(final kotlin.C76960v1<androidx.compose.animation.EnumC1831p> r19, androidx.compose.animation.AbstractC1840u r20, androidx.compose.animation.AbstractC1844w r21, java.lang.String r22, androidx.compose.runtime.InterfaceC3048a r23, int r24) {
        /*
            Method dump skipped, instructions count: 390
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.C1836s.m6512e(v.v1, androidx.compose.animation.u, androidx.compose.animation.w, java.lang.String, androidx.compose.runtime.a, int):androidx.compose.animation.b0");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004b  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.jvm.functions.Function1 m6513f(kotlin.C76960v1.a r3, kotlin.C76960v1.a r4, kotlin.C76960v1 r5, androidx.compose.animation.AbstractC1840u r6, androidx.compose.animation.AbstractC1844w r7, kotlin.C76960v1.a r8) {
        /*
            r0 = 0
            if (r3 == 0) goto L12
            androidx.compose.animation.s$c r1 = new androidx.compose.animation.s$c
            r1.<init>(r6, r7)
            androidx.compose.animation.s$d r2 = new androidx.compose.animation.s$d
            r2.<init>(r6, r7)
            n0.d3 r3 = r3.m241217a(r1, r2)
            goto L13
        L12:
            r3 = r0
        L13:
            if (r4 == 0) goto L24
            androidx.compose.animation.s$f r1 = new androidx.compose.animation.s$f
            r1.<init>(r6, r7)
            androidx.compose.animation.s$g r2 = new androidx.compose.animation.s$g
            r2.<init>(r6, r7)
            n0.d3 r4 = r4.m241217a(r1, r2)
            goto L25
        L24:
            r4 = r0
        L25:
            java.lang.Object r5 = r5.m241198h()
            androidx.compose.animation.p r1 = androidx.compose.animation.EnumC1831p.PreEnter
            if (r5 != r1) goto L4d
            androidx.compose.animation.a1 r5 = r6.getData()
            androidx.compose.animation.f0 r5 = r5.getScale()
            if (r5 == 0) goto L40
        L37:
            long r1 = r5.getTransformOrigin()
            androidx.compose.ui.graphics.n2 r5 = androidx.compose.p019ui.graphics.C3204n2.m13506b(r1)
            goto L6b
        L40:
            androidx.compose.animation.a1 r5 = r7.getData()
            androidx.compose.animation.f0 r5 = r5.getScale()
            if (r5 == 0) goto L4b
            goto L37
        L4b:
            r5 = r0
            goto L6b
        L4d:
            androidx.compose.animation.a1 r5 = r7.getData()
            androidx.compose.animation.f0 r5 = r5.getScale()
            if (r5 == 0) goto L60
        L57:
            long r1 = r5.getTransformOrigin()
            androidx.compose.ui.graphics.n2 r5 = androidx.compose.p019ui.graphics.C3204n2.m13506b(r1)
            goto L6b
        L60:
            androidx.compose.animation.a1 r5 = r6.getData()
            androidx.compose.animation.f0 r5 = r5.getScale()
            if (r5 == 0) goto L4b
            goto L57
        L6b:
            if (r8 == 0) goto L78
            androidx.compose.animation.s$h r0 = androidx.compose.animation.C1836s.h.f8914d
            androidx.compose.animation.s$i r1 = new androidx.compose.animation.s$i
            r1.<init>(r5, r6, r7)
            n0.d3 r0 = r8.m241217a(r0, r1)
        L78:
            androidx.compose.animation.s$e r5 = new androidx.compose.animation.s$e
            r5.<init>(r3, r4, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.C1836s.m6513f(v.v1$a, v.v1$a, v.v1, androidx.compose.animation.u, androidx.compose.animation.w, v.v1$a):kotlin.jvm.functions.Function1");
    }

    @NotNull
    /* renamed from: g */
    public static final Modifier m6514g(@NotNull C76960v1<EnumC1831p> c76960v1, @NotNull AbstractC1840u abstractC1840u, @NotNull AbstractC1844w abstractC1844w, Function0<Boolean> function0, @NotNull String str, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        C76960v1.a aVar;
        C76960v1.a aVar2;
        ChangeSize changeSize;
        Function0<Boolean> function02 = (i15 & 4) != 0 ? j.f8919d : function0;
        if (C3049b.m12463J()) {
            C3049b.m12472S(28261782, i14, -1, "androidx.compose.animation.createModifier (EnterExitTransition.kt:869)");
        }
        int i16 = i14 & 14;
        AbstractC1840u abstractC1840uM6502P = m6502P(c76960v1, abstractC1840u, interfaceC3048a, i14 & WebSocketProtocol.PAYLOAD_SHORT);
        int i17 = i14 >> 3;
        AbstractC1844w abstractC1844wM6505S = m6505S(c76960v1, abstractC1844w, interfaceC3048a, (i17 & 112) | i16);
        boolean z14 = true;
        boolean z15 = (abstractC1840uM6502P.getData().getSlide() == null && abstractC1844wM6505S.getData().getSlide() == null) ? false : true;
        boolean z16 = (abstractC1840uM6502P.getData().getChangeSize() == null && abstractC1844wM6505S.getData().getChangeSize() == null) ? false : true;
        C76960v1.a aVarM241258c = null;
        if (z15) {
            interfaceC3048a.mo12271u(-821375963);
            InterfaceC76972z1<C42765n, C76930n> interfaceC76972z1M240866i = C76885b2.m240866i(C42765n.INSTANCE);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = str + " slide";
                interfaceC3048a.mo12187I(objMo12199O);
            }
            C76960v1.a aVarM241258c2 = C76963w1.m241258c(c76960v1, interfaceC76972z1M240866i, (String) objMo12199O, interfaceC3048a, i16 | 384, 0);
            interfaceC3048a.mo12262r();
            aVar = aVarM241258c2;
        } else {
            interfaceC3048a.mo12271u(-821278096);
            interfaceC3048a.mo12262r();
            aVar = null;
        }
        if (z16) {
            interfaceC3048a.mo12271u(-821202177);
            InterfaceC76972z1<C42769r, C76930n> interfaceC76972z1M240867j = C76885b2.m240867j(C42769r.INSTANCE);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = str + " shrink/expand";
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            C76960v1.a aVarM241258c3 = C76963w1.m241258c(c76960v1, interfaceC76972z1M240867j, (String) objMo12199O2, interfaceC3048a, i16 | 384, 0);
            interfaceC3048a.mo12262r();
            aVar2 = aVarM241258c3;
        } else {
            interfaceC3048a.mo12271u(-821099041);
            interfaceC3048a.mo12262r();
            aVar2 = null;
        }
        if (z16) {
            interfaceC3048a.mo12271u(-821034002);
            InterfaceC76972z1<C42765n, C76930n> interfaceC76972z1M240866i2 = C76885b2.m240866i(C42765n.INSTANCE);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = str + " InterruptionHandlingOffset";
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            aVarM241258c = C76963w1.m241258c(c76960v1, interfaceC76972z1M240866i2, (String) objMo12199O3, interfaceC3048a, i16 | 384, 0);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-820883777);
            interfaceC3048a.mo12262r();
        }
        ChangeSize changeSize2 = abstractC1840uM6502P.getData().getChangeSize();
        boolean z17 = ((changeSize2 == null || changeSize2.getClip()) && ((changeSize = abstractC1844wM6505S.getData().getChangeSize()) == null || changeSize.getClip()) && z16) ? false : true;
        InterfaceC1803b0 interfaceC1803b0M6512e = m6512e(c76960v1, abstractC1840uM6502P, abstractC1844wM6505S, str, interfaceC3048a, i16 | (i17 & 7168));
        Modifier.Companion companion = Modifier.INSTANCE;
        boolean zMo12274v = interfaceC3048a.mo12274v(z17);
        if ((((i14 & 7168) ^ 3072) <= 2048 || !interfaceC3048a.mo12268t(function02)) && (i14 & 3072) != 2048) {
            z14 = false;
        }
        boolean z18 = zMo12274v | z14;
        Object objMo12199O4 = interfaceC3048a.mo12199O();
        if (z18 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O4 = new k(z17, function02);
            interfaceC3048a.mo12187I(objMo12199O4);
        }
        Modifier modifierThen = C3244y0.m13758a(companion, (Function1) objMo12199O4).then(new EnterExitTransitionElement(c76960v1, aVar2, aVarM241258c, aVar, abstractC1840uM6502P, abstractC1844wM6505S, function02, interfaceC1803b0M6512e));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return modifierThen;
    }

    @NotNull
    /* renamed from: h */
    public static final AbstractC1840u m6515h(@NotNull InterfaceC76931n0<C42769r> interfaceC76931n0, @NotNull InterfaceC3070c.b bVar, boolean z14, @NotNull Function1<? super Integer, Integer> function1) {
        return m6517j(interfaceC76931n0, m6500N(bVar), z14, new m(function1));
    }

    /* renamed from: i */
    public static /* synthetic */ AbstractC1840u m6516i(InterfaceC76931n0 interfaceC76931n0, InterfaceC3070c.b bVar, boolean z14, Function1 function1, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            interfaceC76931n0 = C76914j.m240972l(0.0f, 400.0f, C42769r.m134841b(C76945q2.m241078f(C42769r.INSTANCE)), 1, null);
        }
        if ((i14 & 2) != 0) {
            bVar = InterfaceC3070c.INSTANCE.m12807j();
        }
        if ((i14 & 4) != 0) {
            z14 = true;
        }
        if ((i14 & 8) != 0) {
            function1 = l.f8922d;
        }
        return m6515h(interfaceC76931n0, bVar, z14, function1);
    }

    @NotNull
    /* renamed from: j */
    public static final AbstractC1840u m6517j(@NotNull InterfaceC76931n0<C42769r> interfaceC76931n0, @NotNull InterfaceC3070c interfaceC3070c, boolean z14, @NotNull Function1<? super C42769r, C42769r> function1) {
        return new C1842v(new TransitionData(null, null, new ChangeSize(interfaceC3070c, function1, interfaceC76931n0, z14), null, false, null, 59, null));
    }

    /* renamed from: k */
    public static /* synthetic */ AbstractC1840u m6518k(InterfaceC76931n0 interfaceC76931n0, InterfaceC3070c interfaceC3070c, boolean z14, Function1 function1, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            interfaceC76931n0 = C76914j.m240972l(0.0f, 400.0f, C42769r.m134841b(C76945q2.m241078f(C42769r.INSTANCE)), 1, null);
        }
        if ((i14 & 2) != 0) {
            interfaceC3070c = InterfaceC3070c.INSTANCE.m12800c();
        }
        if ((i14 & 4) != 0) {
            z14 = true;
        }
        if ((i14 & 8) != 0) {
            function1 = n.f8924d;
        }
        return m6517j(interfaceC76931n0, interfaceC3070c, z14, function1);
    }

    @NotNull
    /* renamed from: l */
    public static final AbstractC1840u m6519l(@NotNull InterfaceC76931n0<C42769r> interfaceC76931n0, @NotNull InterfaceC3070c.c cVar, boolean z14, @NotNull Function1<? super Integer, Integer> function1) {
        return m6517j(interfaceC76931n0, m6501O(cVar), z14, new p(function1));
    }

    /* renamed from: m */
    public static /* synthetic */ AbstractC1840u m6520m(InterfaceC76931n0 interfaceC76931n0, InterfaceC3070c.c cVar, boolean z14, Function1 function1, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            interfaceC76931n0 = C76914j.m240972l(0.0f, 400.0f, C42769r.m134841b(C76945q2.m241078f(C42769r.INSTANCE)), 1, null);
        }
        if ((i14 & 2) != 0) {
            cVar = InterfaceC3070c.INSTANCE.m12798a();
        }
        if ((i14 & 4) != 0) {
            z14 = true;
        }
        if ((i14 & 8) != 0) {
            function1 = o.f8925d;
        }
        return m6519l(interfaceC76931n0, cVar, z14, function1);
    }

    @NotNull
    /* renamed from: n */
    public static final AbstractC1840u m6521n(@NotNull InterfaceC76931n0<Float> interfaceC76931n0, float f14) {
        return new C1842v(new TransitionData(new Fade(f14, interfaceC76931n0), null, null, null, false, null, 62, null));
    }

    /* renamed from: o */
    public static /* synthetic */ AbstractC1840u m6522o(InterfaceC76931n0 interfaceC76931n0, float f14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            interfaceC76931n0 = C76914j.m240972l(0.0f, 400.0f, null, 5, null);
        }
        if ((i14 & 2) != 0) {
            f14 = 0.0f;
        }
        return m6521n(interfaceC76931n0, f14);
    }

    @NotNull
    /* renamed from: p */
    public static final AbstractC1844w m6523p(@NotNull InterfaceC76931n0<Float> interfaceC76931n0, float f14) {
        return new C1846x(new TransitionData(new Fade(f14, interfaceC76931n0), null, null, null, false, null, 62, null));
    }

    /* renamed from: q */
    public static /* synthetic */ AbstractC1844w m6524q(InterfaceC76931n0 interfaceC76931n0, float f14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            interfaceC76931n0 = C76914j.m240972l(0.0f, 400.0f, null, 5, null);
        }
        if ((i14 & 2) != 0) {
            f14 = 0.0f;
        }
        return m6523p(interfaceC76931n0, f14);
    }

    @NotNull
    /* renamed from: r */
    public static final AbstractC1840u m6525r(@NotNull InterfaceC76931n0<Float> interfaceC76931n0, float f14, long j14) {
        return new C1842v(new TransitionData(null, null, null, new Scale(f14, j14, interfaceC76931n0, null), false, null, 55, null));
    }

    /* renamed from: s */
    public static /* synthetic */ AbstractC1840u m6526s(InterfaceC76931n0 interfaceC76931n0, float f14, long j14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            interfaceC76931n0 = C76914j.m240972l(0.0f, 400.0f, null, 5, null);
        }
        if ((i14 & 2) != 0) {
            f14 = 0.0f;
        }
        if ((i14 & 4) != 0) {
            j14 = C3204n2.INSTANCE.m13515a();
        }
        return m6525r(interfaceC76931n0, f14, j14);
    }

    @NotNull
    /* renamed from: t */
    public static final AbstractC1844w m6527t(@NotNull InterfaceC76931n0<Float> interfaceC76931n0, float f14, long j14) {
        return new C1846x(new TransitionData(null, null, null, new Scale(f14, j14, interfaceC76931n0, null), false, null, 55, null));
    }

    /* renamed from: u */
    public static /* synthetic */ AbstractC1844w m6528u(InterfaceC76931n0 interfaceC76931n0, float f14, long j14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            interfaceC76931n0 = C76914j.m240972l(0.0f, 400.0f, null, 5, null);
        }
        if ((i14 & 2) != 0) {
            f14 = 0.0f;
        }
        if ((i14 & 4) != 0) {
            j14 = C3204n2.INSTANCE.m13515a();
        }
        return m6527t(interfaceC76931n0, f14, j14);
    }

    @NotNull
    /* renamed from: v */
    public static final AbstractC1844w m6529v(@NotNull InterfaceC76931n0<C42769r> interfaceC76931n0, @NotNull InterfaceC3070c.b bVar, boolean z14, @NotNull Function1<? super Integer, Integer> function1) {
        return m6531x(interfaceC76931n0, m6500N(bVar), z14, new r(function1));
    }

    /* renamed from: w */
    public static /* synthetic */ AbstractC1844w m6530w(InterfaceC76931n0 interfaceC76931n0, InterfaceC3070c.b bVar, boolean z14, Function1 function1, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            interfaceC76931n0 = C76914j.m240972l(0.0f, 400.0f, C42769r.m134841b(C76945q2.m241078f(C42769r.INSTANCE)), 1, null);
        }
        if ((i14 & 2) != 0) {
            bVar = InterfaceC3070c.INSTANCE.m12807j();
        }
        if ((i14 & 4) != 0) {
            z14 = true;
        }
        if ((i14 & 8) != 0) {
            function1 = q.f8927d;
        }
        return m6529v(interfaceC76931n0, bVar, z14, function1);
    }

    @NotNull
    /* renamed from: x */
    public static final AbstractC1844w m6531x(@NotNull InterfaceC76931n0<C42769r> interfaceC76931n0, @NotNull InterfaceC3070c interfaceC3070c, boolean z14, @NotNull Function1<? super C42769r, C42769r> function1) {
        return new C1846x(new TransitionData(null, null, new ChangeSize(interfaceC3070c, function1, interfaceC76931n0, z14), null, false, null, 59, null));
    }

    /* renamed from: y */
    public static /* synthetic */ AbstractC1844w m6532y(InterfaceC76931n0 interfaceC76931n0, InterfaceC3070c interfaceC3070c, boolean z14, Function1 function1, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            interfaceC76931n0 = C76914j.m240972l(0.0f, 400.0f, C42769r.m134841b(C76945q2.m241078f(C42769r.INSTANCE)), 1, null);
        }
        if ((i14 & 2) != 0) {
            interfaceC3070c = InterfaceC3070c.INSTANCE.m12800c();
        }
        if ((i14 & 4) != 0) {
            z14 = true;
        }
        if ((i14 & 8) != 0) {
            function1 = s.f8929d;
        }
        return m6531x(interfaceC76931n0, interfaceC3070c, z14, function1);
    }

    @NotNull
    /* renamed from: z */
    public static final AbstractC1844w m6533z(@NotNull InterfaceC76931n0<C42769r> interfaceC76931n0, @NotNull InterfaceC3070c.c cVar, boolean z14, @NotNull Function1<? super Integer, Integer> function1) {
        return m6531x(interfaceC76931n0, m6501O(cVar), z14, new u(function1));
    }
}
