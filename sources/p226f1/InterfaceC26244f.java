package p226f1;

import androidx.compose.p019ui.graphics.AbstractC3154b0;
import androidx.compose.p019ui.graphics.C3180h2;
import androidx.compose.p019ui.graphics.C3186j0;
import androidx.compose.p019ui.graphics.C3225u0;
import androidx.compose.p019ui.graphics.C3237w;
import androidx.compose.p019ui.graphics.InterfaceC3155b1;
import androidx.compose.p019ui.graphics.InterfaceC3162d0;
import androidx.compose.p019ui.graphics.InterfaceC3195l1;
import androidx.compose.p019ui.graphics.InterfaceC3199m1;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21055a;
import p165d1.C21061g;
import p165d1.C21067m;
import p165d1.C21068n;
import p257g1.C28691c;
import p396l2.C42765n;
import p396l2.C42770s;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;

/* compiled from: DrawScope.kt */
@Metadata(m122959d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\bg\u0018\u0000 b2\u00020\u0001:\u0001cJ\u001e\u0010\u0005\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006Jj\u0010\u0017\u001a\u00020\u00162\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0003\u0010\u0011\u001a\u00020\u000b2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014H&ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018Jj\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0003\u0010\u0011\u001a\u00020\u000b2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014H&ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cJX\u0010!\u001a\u00020\u00162\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u001d\u001a\u00020\u00032\b\b\u0002\u0010\u001e\u001a\u00020\u00022\b\b\u0003\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010 \u001a\u00020\u001f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014H&ø\u0001\u0000¢\u0006\u0004\b!\u0010\"JX\u0010#\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001d\u001a\u00020\u00032\b\b\u0002\u0010\u001e\u001a\u00020\u00022\b\b\u0003\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010 \u001a\u00020\u001f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014H&ø\u0001\u0000¢\u0006\u0004\b#\u0010$JN\u0010'\u001a\u00020\u00162\u0006\u0010&\u001a\u00020%2\b\b\u0002\u0010\u001d\u001a\u00020\u00032\b\b\u0003\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010 \u001a\u00020\u001f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014H&ø\u0001\u0000¢\u0006\u0004\b'\u0010(Jv\u00101\u001a\u00020\u00162\u0006\u0010&\u001a\u00020%2\b\b\u0002\u0010*\u001a\u00020)2\b\b\u0002\u0010,\u001a\u00020+2\b\b\u0002\u0010-\u001a\u00020)2\b\b\u0002\u0010.\u001a\u00020+2\b\b\u0003\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010 \u001a\u00020\u001f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u00100\u001a\u00020/H\u0016ø\u0001\u0000¢\u0006\u0004\b1\u00102Jb\u00105\u001a\u00020\u00162\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u001d\u001a\u00020\u00032\b\b\u0002\u0010\u001e\u001a\u00020\u00022\b\b\u0002\u00104\u001a\u0002032\b\b\u0003\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010 \u001a\u00020\u001f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014H&ø\u0001\u0000¢\u0006\u0004\b5\u00106Jb\u00107\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001d\u001a\u00020\u00032\b\b\u0002\u0010\u001e\u001a\u00020\u00022\b\b\u0002\u00104\u001a\u0002032\b\b\u0002\u0010 \u001a\u00020\u001f2\b\b\u0003\u0010\u0011\u001a\u00020\u000b2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014H&ø\u0001\u0000¢\u0006\u0004\b7\u00108JX\u0010;\u001a\u00020\u00162\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u00109\u001a\u00020\u000b2\b\b\u0002\u0010:\u001a\u00020\u00032\b\b\u0003\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010 \u001a\u00020\u001f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014H&ø\u0001\u0000¢\u0006\u0004\b;\u0010<JX\u0010=\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u00109\u001a\u00020\u000b2\b\b\u0002\u0010:\u001a\u00020\u00032\b\b\u0003\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010 \u001a\u00020\u001f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014H&ø\u0001\u0000¢\u0006\u0004\b=\u0010>Jp\u0010C\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010?\u001a\u00020\u000b2\u0006\u0010@\u001a\u00020\u000b2\u0006\u0010B\u001a\u00020A2\b\b\u0002\u0010\u001d\u001a\u00020\u00032\b\b\u0002\u0010\u001e\u001a\u00020\u00022\b\b\u0003\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010 \u001a\u00020\u001f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014H&ø\u0001\u0000¢\u0006\u0004\bC\u0010DJL\u0010G\u001a\u00020\u00162\u0006\u0010F\u001a\u00020E2\u0006\u0010\u001a\u001a\u00020\u00192\b\b\u0003\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010 \u001a\u00020\u001f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014H&ø\u0001\u0000¢\u0006\u0004\bG\u0010HJL\u0010I\u001a\u00020\u00162\u0006\u0010F\u001a\u00020E2\u0006\u0010\b\u001a\u00020\u00072\b\b\u0003\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010 \u001a\u00020\u001f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014H&ø\u0001\u0000¢\u0006\u0004\bI\u0010JJp\u0010O\u001a\u00020\u00162\f\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00030K2\u0006\u0010N\u001a\u00020M2\u0006\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0003\u0010\u0011\u001a\u00020\u000b2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014H&ø\u0001\u0000¢\u0006\u0004\bO\u0010PJ9\u0010U\u001a\u00020\u0016*\u00020Q2\b\b\u0002\u0010\u001e\u001a\u00020+2\u0017\u0010T\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00160R¢\u0006\u0002\bSH\u0016ø\u0001\u0000¢\u0006\u0004\bU\u0010VR\u0014\u0010Z\u001a\u00020W8&X¦\u0004¢\u0006\u0006\u001a\u0004\bX\u0010YR\u001a\u0010:\u001a\u00020\u00038VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b[\u0010\\R\u001a\u0010\u001e\u001a\u00020\u00028VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b]\u0010\\R\u0014\u0010a\u001a\u00020^8&X¦\u0004¢\u0006\u0006\u001a\u0004\b_\u0010`ø\u0001\u0002\u0082\u0002\u0011\n\u0005\b¡\u001e0\u0001\n\u0002\b!\n\u0004\b!0\u0001¨\u0006dÀ\u0006\u0003"}, m122960d2 = {"Lf1/f;", "Ll2/d;", "Ld1/m;", "Ld1/g;", "offset", "q1", "(JJ)J", "Landroidx/compose/ui/graphics/b0;", "brush", "start", "end", "", "strokeWidth", "Landroidx/compose/ui/graphics/h2;", "cap", "Landroidx/compose/ui/graphics/m1;", "pathEffect", "alpha", "Landroidx/compose/ui/graphics/j0;", "colorFilter", "Landroidx/compose/ui/graphics/w;", "blendMode", "", "A1", "(Landroidx/compose/ui/graphics/b0;JJFILandroidx/compose/ui/graphics/m1;FLandroidx/compose/ui/graphics/j0;I)V", "Landroidx/compose/ui/graphics/Color;", "color", "h0", "(JJJFILandroidx/compose/ui/graphics/m1;FLandroidx/compose/ui/graphics/j0;I)V", "topLeft", "size", "Lf1/g;", "style", "f0", "(Landroidx/compose/ui/graphics/b0;JJFLf1/g;Landroidx/compose/ui/graphics/j0;I)V", "g1", "(JJJFLf1/g;Landroidx/compose/ui/graphics/j0;I)V", "Landroidx/compose/ui/graphics/b1;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "x0", "(Landroidx/compose/ui/graphics/b1;JFLf1/g;Landroidx/compose/ui/graphics/j0;I)V", "Ll2/n;", "srcOffset", "Ll2/r;", "srcSize", "dstOffset", "dstSize", "Landroidx/compose/ui/graphics/u0;", "filterQuality", "K", "(Landroidx/compose/ui/graphics/b1;JJJJFLf1/g;Landroidx/compose/ui/graphics/j0;II)V", "Ld1/a;", "cornerRadius", "u1", "(Landroidx/compose/ui/graphics/b0;JJJFLf1/g;Landroidx/compose/ui/graphics/j0;I)V", "e0", "(JJJJLf1/g;FLandroidx/compose/ui/graphics/j0;I)V", "radius", "center", "H0", "(Landroidx/compose/ui/graphics/b0;FJFLf1/g;Landroidx/compose/ui/graphics/j0;I)V", "g0", "(JFJFLf1/g;Landroidx/compose/ui/graphics/j0;I)V", "startAngle", "sweepAngle", "", "useCenter", "Y", "(JFFZJJFLf1/g;Landroidx/compose/ui/graphics/j0;I)V", "Landroidx/compose/ui/graphics/l1;", "path", "j0", "(Landroidx/compose/ui/graphics/l1;JFLf1/g;Landroidx/compose/ui/graphics/j0;I)V", "T", "(Landroidx/compose/ui/graphics/l1;Landroidx/compose/ui/graphics/b0;FLf1/g;Landroidx/compose/ui/graphics/j0;I)V", "", "points", "Landroidx/compose/ui/graphics/q1;", "pointMode", "y1", "(Ljava/util/List;IJFILandroidx/compose/ui/graphics/m1;FLandroidx/compose/ui/graphics/j0;I)V", "Lg1/c;", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "block", "a0", "(Lg1/c;JLkotlin/jvm/functions/Function1;)V", "Lf1/d;", "t0", "()Lf1/d;", "drawContext", "v0", "()J", "d", "Ll2/t;", "getLayoutDirection", "()Ll2/t;", "layoutDirection", "k0", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: f1.f */
/* loaded from: classes.dex */
public interface InterfaceC26244f extends InterfaceC42755d {

    /* renamed from: k0, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f95194a;

    /* compiled from: DrawScope.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\t\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\f\u001a\u00020\n8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\u0005\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\r"}, m122960d2 = {"Lf1/f$a;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/w;", "b", "I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()I", "DefaultBlendMode", "Landroidx/compose/ui/graphics/u0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "DefaultFilterQuality", "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: f1.f$a, reason: from kotlin metadata */
    public static final class Companion {

        /* renamed from: a */
        public static final /* synthetic */ Companion f95194a = new Companion();

        /* renamed from: b, reason: from kotlin metadata */
        public static final int DefaultBlendMode = C3237w.INSTANCE.m13724B();

        /* renamed from: c, reason: from kotlin metadata */
        public static final int DefaultFilterQuality = C3225u0.INSTANCE.m13599a();

        /* renamed from: a */
        public final int m77896a() {
            return DefaultBlendMode;
        }

        /* renamed from: b */
        public final int m77897b() {
            return DefaultFilterQuality;
        }
    }

    /* compiled from: DrawScope.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: f1.f$b */
    public static final class b {
    }

    /* compiled from: DrawScope.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lf1/f;", "", "invoke", "(Lf1/f;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: f1.f$c */
    public static final class c extends Lambda implements Function1<InterfaceC26244f, Unit> {

        /* renamed from: e */
        public final /* synthetic */ Function1<InterfaceC26244f, Unit> f95198e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(Function1<? super InterfaceC26244f, Unit> function1) {
            super(1);
            this.f95198e = function1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC26244f interfaceC26244f) {
            invoke2(interfaceC26244f);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC26244f interfaceC26244f) {
            InterfaceC26244f interfaceC26244f2 = InterfaceC26244f.this;
            InterfaceC42755d density = interfaceC26244f.getDrawContext().getDensity();
            EnumC42771t layoutDirection = interfaceC26244f.getDrawContext().getLayoutDirection();
            InterfaceC3162d0 interfaceC3162d0Mo77857b = interfaceC26244f.getDrawContext().mo77857b();
            long jMo77859d = interfaceC26244f.getDrawContext().mo77859d();
            C28691c c28691cMo77861f = interfaceC26244f.getDrawContext().getGraphicsLayer();
            Function1<InterfaceC26244f, Unit> function1 = this.f95198e;
            InterfaceC42755d density2 = interfaceC26244f2.getDrawContext().getDensity();
            EnumC42771t layoutDirection2 = interfaceC26244f2.getDrawContext().getLayoutDirection();
            InterfaceC3162d0 interfaceC3162d0Mo77857b2 = interfaceC26244f2.getDrawContext().mo77857b();
            long jMo77859d2 = interfaceC26244f2.getDrawContext().mo77859d();
            C28691c c28691cMo77861f2 = interfaceC26244f2.getDrawContext().getGraphicsLayer();
            InterfaceC26242d interfaceC26242dMo77839t0 = interfaceC26244f2.getDrawContext();
            interfaceC26242dMo77839t0.mo77858c(density);
            interfaceC26242dMo77839t0.mo77856a(layoutDirection);
            interfaceC26242dMo77839t0.mo77864i(interfaceC3162d0Mo77857b);
            interfaceC26242dMo77839t0.mo77860e(jMo77859d);
            interfaceC26242dMo77839t0.mo77863h(c28691cMo77861f);
            interfaceC3162d0Mo77857b.mo13211v();
            try {
                function1.invoke(interfaceC26244f2);
            } finally {
                interfaceC3162d0Mo77857b.mo13207n();
                InterfaceC26242d interfaceC26242dMo77839t02 = interfaceC26244f2.getDrawContext();
                interfaceC26242dMo77839t02.mo77858c(density2);
                interfaceC26242dMo77839t02.mo77856a(layoutDirection2);
                interfaceC26242dMo77839t02.mo77864i(interfaceC3162d0Mo77857b2);
                interfaceC26242dMo77839t02.mo77860e(jMo77859d2);
                interfaceC26242dMo77839t02.mo77863h(c28691cMo77861f2);
            }
        }
    }

    /* renamed from: E0 */
    static /* synthetic */ void m77877E0(InterfaceC26244f interfaceC26244f, InterfaceC3155b1 interfaceC3155b1, long j14, float f14, AbstractC26245g abstractC26245g, C3186j0 c3186j0, int i14, int i15, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawImage-gbVJVH8");
        }
        interfaceC26244f.mo77842x0(interfaceC3155b1, (i15 & 2) != 0 ? C21061g.INSTANCE.m61908c() : j14, (i15 & 4) != 0 ? 1.0f : f14, (i15 & 8) != 0 ? C26248j.f95199a : abstractC26245g, (i15 & 16) != 0 ? null : c3186j0, (i15 & 32) != 0 ? INSTANCE.m77896a() : i14);
    }

    /* renamed from: K0 */
    static /* synthetic */ void m77878K0(InterfaceC26244f interfaceC26244f, AbstractC3154b0 abstractC3154b0, long j14, long j15, float f14, AbstractC26245g abstractC26245g, C3186j0 c3186j0, int i14, int i15, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawRect-AsUm42w");
        }
        long jM61908c = (i15 & 2) != 0 ? C21061g.INSTANCE.m61908c() : j14;
        interfaceC26244f.mo77830f0(abstractC3154b0, jM61908c, (i15 & 4) != 0 ? interfaceC26244f.m77894q1(interfaceC26244f.mo77893d(), jM61908c) : j15, (i15 & 8) != 0 ? 1.0f : f14, (i15 & 16) != 0 ? C26248j.f95199a : abstractC26245g, (i15 & 32) != 0 ? null : c3186j0, (i15 & 64) != 0 ? INSTANCE.m77896a() : i14);
    }

    /* renamed from: M0 */
    static /* synthetic */ void m77879M0(InterfaceC26244f interfaceC26244f, AbstractC3154b0 abstractC3154b0, long j14, long j15, long j16, float f14, AbstractC26245g abstractC26245g, C3186j0 c3186j0, int i14, int i15, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawRoundRect-ZuiqVtQ");
        }
        long jM61908c = (i15 & 2) != 0 ? C21061g.INSTANCE.m61908c() : j14;
        interfaceC26244f.mo77840u1(abstractC3154b0, jM61908c, (i15 & 4) != 0 ? interfaceC26244f.m77894q1(interfaceC26244f.mo77893d(), jM61908c) : j15, (i15 & 8) != 0 ? C21055a.INSTANCE.m61867a() : j16, (i15 & 16) != 0 ? 1.0f : f14, (i15 & 32) != 0 ? C26248j.f95199a : abstractC26245g, (i15 & 64) != 0 ? null : c3186j0, (i15 & 128) != 0 ? INSTANCE.m77896a() : i14);
    }

    /* renamed from: N */
    static /* synthetic */ void m77880N(InterfaceC26244f interfaceC26244f, InterfaceC3195l1 interfaceC3195l1, AbstractC3154b0 abstractC3154b0, float f14, AbstractC26245g abstractC26245g, C3186j0 c3186j0, int i14, int i15, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawPath-GBMwjPU");
        }
        if ((i15 & 4) != 0) {
            f14 = 1.0f;
        }
        float f15 = f14;
        if ((i15 & 8) != 0) {
            abstractC26245g = C26248j.f95199a;
        }
        AbstractC26245g abstractC26245g2 = abstractC26245g;
        if ((i15 & 16) != 0) {
            c3186j0 = null;
        }
        C3186j0 c3186j02 = c3186j0;
        if ((i15 & 32) != 0) {
            i14 = INSTANCE.m77896a();
        }
        interfaceC26244f.mo77825T(interfaceC3195l1, abstractC3154b0, f15, abstractC26245g2, c3186j02, i14);
    }

    /* renamed from: P */
    static /* synthetic */ void m77881P(InterfaceC26244f interfaceC26244f, long j14, long j15, long j16, long j17, AbstractC26245g abstractC26245g, float f14, C3186j0 c3186j0, int i14, int i15, Object obj) {
        InterfaceC26244f interfaceC26244f2;
        long jM77894q1;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawRoundRect-u-Aw5IA");
        }
        long jM61908c = (i15 & 2) != 0 ? C21061g.INSTANCE.m61908c() : j15;
        if ((i15 & 4) != 0) {
            interfaceC26244f2 = interfaceC26244f;
            jM77894q1 = interfaceC26244f2.m77894q1(interfaceC26244f.mo77893d(), jM61908c);
        } else {
            interfaceC26244f2 = interfaceC26244f;
            jM77894q1 = j16;
        }
        interfaceC26244f2.mo77829e0(j14, jM61908c, jM77894q1, (i15 & 8) != 0 ? C21055a.INSTANCE.m61867a() : j17, (i15 & 16) != 0 ? C26248j.f95199a : abstractC26245g, (i15 & 32) != 0 ? 1.0f : f14, (i15 & 64) != 0 ? null : c3186j0, (i15 & 128) != 0 ? INSTANCE.m77896a() : i14);
    }

    /* renamed from: Q */
    static /* synthetic */ void m77882Q(InterfaceC26244f interfaceC26244f, AbstractC3154b0 abstractC3154b0, float f14, long j14, float f15, AbstractC26245g abstractC26245g, C3186j0 c3186j0, int i14, int i15, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawCircle-V9BoPsw");
        }
        interfaceC26244f.mo77821H0(abstractC3154b0, (i15 & 2) != 0 ? C21067m.m61967h(interfaceC26244f.mo77893d()) / 2.0f : f14, (i15 & 4) != 0 ? interfaceC26244f.mo77895v0() : j14, (i15 & 8) != 0 ? 1.0f : f15, (i15 & 16) != 0 ? C26248j.f95199a : abstractC26245g, (i15 & 32) != 0 ? null : c3186j0, (i15 & 64) != 0 ? INSTANCE.m77896a() : i14);
    }

    /* renamed from: R */
    static /* synthetic */ void m77883R(InterfaceC26244f interfaceC26244f, AbstractC3154b0 abstractC3154b0, long j14, long j15, float f14, int i14, InterfaceC3199m1 interfaceC3199m1, float f15, C3186j0 c3186j0, int i15, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawLine-1RTmtNc");
        }
        interfaceC26244f.mo77820A1(abstractC3154b0, j14, j15, (i16 & 8) != 0 ? 0.0f : f14, (i16 & 16) != 0 ? Stroke.INSTANCE.m77907a() : i14, (i16 & 32) != 0 ? null : interfaceC3199m1, (i16 & 64) != 0 ? 1.0f : f15, (i16 & 128) != 0 ? null : c3186j0, (i16 & 256) != 0 ? INSTANCE.m77896a() : i15);
    }

    /* renamed from: U */
    static /* synthetic */ void m77884U(InterfaceC26244f interfaceC26244f, C28691c c28691c, long j14, Function1 function1, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: record-JVtK1S4");
        }
        if ((i14 & 1) != 0) {
            j14 = C42770s.m134854d(interfaceC26244f.mo77893d());
        }
        interfaceC26244f.mo77892a0(c28691c, j14, function1);
    }

    /* renamed from: V */
    static /* synthetic */ void m77885V(InterfaceC26244f interfaceC26244f, InterfaceC3155b1 interfaceC3155b1, long j14, long j15, long j16, long j17, float f14, AbstractC26245g abstractC26245g, C3186j0 c3186j0, int i14, int i15, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawImage-AZ2fEMs");
        }
        long jM134818a = (i16 & 2) != 0 ? C42765n.INSTANCE.m134818a() : j14;
        long jM134851a = (i16 & 4) != 0 ? C42770s.m134851a(interfaceC3155b1.getWidth(), interfaceC3155b1.getHeight()) : j15;
        interfaceC26244f.mo77822K(interfaceC3155b1, jM134818a, jM134851a, (i16 & 8) != 0 ? C42765n.INSTANCE.m134818a() : j16, (i16 & 16) != 0 ? jM134851a : j17, (i16 & 32) != 0 ? 1.0f : f14, (i16 & 64) != 0 ? C26248j.f95199a : abstractC26245g, (i16 & 128) != 0 ? null : c3186j0, (i16 & 256) != 0 ? INSTANCE.m77896a() : i14, (i16 & 512) != 0 ? INSTANCE.m77897b() : i15);
    }

    /* renamed from: V0 */
    static /* synthetic */ void m77886V0(InterfaceC26244f interfaceC26244f, List list, int i14, long j14, float f14, int i15, InterfaceC3199m1 interfaceC3199m1, float f15, C3186j0 c3186j0, int i16, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawPoints-F8ZwMP8");
        }
        interfaceC26244f.mo77843y1(list, i14, j14, (i17 & 8) != 0 ? 0.0f : f14, (i17 & 16) != 0 ? C3180h2.INSTANCE.m13359a() : i15, (i17 & 32) != 0 ? null : interfaceC3199m1, (i17 & 64) != 0 ? 1.0f : f15, (i17 & 128) != 0 ? null : c3186j0, (i17 & 256) != 0 ? INSTANCE.m77896a() : i16);
    }

    /* renamed from: a1 */
    static /* synthetic */ void m77887a1(InterfaceC26244f interfaceC26244f, long j14, float f14, long j15, float f15, AbstractC26245g abstractC26245g, C3186j0 c3186j0, int i14, int i15, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawCircle-VaOC9Bg");
        }
        if ((i15 & 2) != 0) {
            f14 = C21067m.m61967h(interfaceC26244f.mo77893d()) / 2.0f;
        }
        interfaceC26244f.mo77831g0(j14, f14, (i15 & 4) != 0 ? interfaceC26244f.mo77895v0() : j15, (i15 & 8) != 0 ? 1.0f : f15, (i15 & 16) != 0 ? C26248j.f95199a : abstractC26245g, (i15 & 32) != 0 ? null : c3186j0, (i15 & 64) != 0 ? INSTANCE.m77896a() : i14);
    }

    /* renamed from: i1 */
    static /* synthetic */ void m77888i1(InterfaceC26244f interfaceC26244f, long j14, long j15, long j16, float f14, AbstractC26245g abstractC26245g, C3186j0 c3186j0, int i14, int i15, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawRect-n-J9OG0");
        }
        long jM61908c = (i15 & 2) != 0 ? C21061g.INSTANCE.m61908c() : j15;
        interfaceC26244f.mo77832g1(j14, jM61908c, (i15 & 4) != 0 ? interfaceC26244f.m77894q1(interfaceC26244f.mo77893d(), jM61908c) : j16, (i15 & 8) != 0 ? 1.0f : f14, (i15 & 16) != 0 ? C26248j.f95199a : abstractC26245g, (i15 & 32) != 0 ? null : c3186j0, (i15 & 64) != 0 ? INSTANCE.m77896a() : i14);
    }

    /* renamed from: n0 */
    static /* synthetic */ void m77889n0(InterfaceC26244f interfaceC26244f, long j14, float f14, float f15, boolean z14, long j15, long j16, float f16, AbstractC26245g abstractC26245g, C3186j0 c3186j0, int i14, int i15, Object obj) {
        InterfaceC26244f interfaceC26244f2;
        long jM77894q1;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawArc-yD3GUKo");
        }
        long jM61908c = (i15 & 16) != 0 ? C21061g.INSTANCE.m61908c() : j15;
        if ((i15 & 32) != 0) {
            interfaceC26244f2 = interfaceC26244f;
            jM77894q1 = interfaceC26244f2.m77894q1(interfaceC26244f.mo77893d(), jM61908c);
        } else {
            interfaceC26244f2 = interfaceC26244f;
            jM77894q1 = j16;
        }
        interfaceC26244f2.mo77826Y(j14, f14, f15, z14, jM61908c, jM77894q1, (i15 & 64) != 0 ? 1.0f : f16, (i15 & 128) != 0 ? C26248j.f95199a : abstractC26245g, (i15 & 256) != 0 ? null : c3186j0, (i15 & 512) != 0 ? INSTANCE.m77896a() : i14);
    }

    /* renamed from: q0 */
    static /* synthetic */ void m77890q0(InterfaceC26244f interfaceC26244f, long j14, long j15, long j16, float f14, int i14, InterfaceC3199m1 interfaceC3199m1, float f15, C3186j0 c3186j0, int i15, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawLine-NGM6Ib0");
        }
        interfaceC26244f.mo77833h0(j14, j15, j16, (i16 & 8) != 0 ? 0.0f : f14, (i16 & 16) != 0 ? Stroke.INSTANCE.m77907a() : i14, (i16 & 32) != 0 ? null : interfaceC3199m1, (i16 & 64) != 0 ? 1.0f : f15, (i16 & 128) != 0 ? null : c3186j0, (i16 & 256) != 0 ? INSTANCE.m77896a() : i15);
    }

    /* renamed from: r1 */
    static /* synthetic */ void m77891r1(InterfaceC26244f interfaceC26244f, InterfaceC3195l1 interfaceC3195l1, long j14, float f14, AbstractC26245g abstractC26245g, C3186j0 c3186j0, int i14, int i15, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawPath-LG529CI");
        }
        if ((i15 & 4) != 0) {
            f14 = 1.0f;
        }
        float f15 = f14;
        if ((i15 & 8) != 0) {
            abstractC26245g = C26248j.f95199a;
        }
        AbstractC26245g abstractC26245g2 = abstractC26245g;
        if ((i15 & 16) != 0) {
            c3186j0 = null;
        }
        interfaceC26244f.mo77835j0(interfaceC3195l1, j14, f15, abstractC26245g2, c3186j0, (i15 & 32) != 0 ? INSTANCE.m77896a() : i14);
    }

    /* renamed from: A1 */
    void mo77820A1(@NotNull AbstractC3154b0 brush, long start, long end, float strokeWidth, int cap, InterfaceC3199m1 pathEffect, float alpha, C3186j0 colorFilter, int blendMode);

    /* renamed from: H0 */
    void mo77821H0(@NotNull AbstractC3154b0 brush, float radius, long center, float alpha, @NotNull AbstractC26245g style, C3186j0 colorFilter, int blendMode);

    /* renamed from: K */
    default void mo77822K(@NotNull InterfaceC3155b1 image, long srcOffset, long srcSize, long dstOffset, long dstSize, float alpha, @NotNull AbstractC26245g style, C3186j0 colorFilter, int blendMode, int filterQuality) {
        m77885V(this, image, srcOffset, srcSize, dstOffset, dstSize, alpha, style, colorFilter, blendMode, 0, 512, null);
    }

    /* renamed from: T */
    void mo77825T(@NotNull InterfaceC3195l1 path, @NotNull AbstractC3154b0 brush, float alpha, @NotNull AbstractC26245g style, C3186j0 colorFilter, int blendMode);

    /* renamed from: Y */
    void mo77826Y(long color, float startAngle, float sweepAngle, boolean useCenter, long topLeft, long size, float alpha, @NotNull AbstractC26245g style, C3186j0 colorFilter, int blendMode);

    /* renamed from: a0 */
    default void mo77892a0(@NotNull C28691c c28691c, long j14, @NotNull Function1<? super InterfaceC26244f, Unit> function1) {
        c28691c.m85470E(this, getLayoutDirection(), j14, new c(function1));
    }

    /* renamed from: d */
    default long mo77893d() {
        return getDrawContext().mo77859d();
    }

    /* renamed from: e0 */
    void mo77829e0(long color, long topLeft, long size, long cornerRadius, @NotNull AbstractC26245g style, float alpha, C3186j0 colorFilter, int blendMode);

    /* renamed from: f0 */
    void mo77830f0(@NotNull AbstractC3154b0 brush, long topLeft, long size, float alpha, @NotNull AbstractC26245g style, C3186j0 colorFilter, int blendMode);

    /* renamed from: g0 */
    void mo77831g0(long color, float radius, long center, float alpha, @NotNull AbstractC26245g style, C3186j0 colorFilter, int blendMode);

    /* renamed from: g1 */
    void mo77832g1(long color, long topLeft, long size, float alpha, @NotNull AbstractC26245g style, C3186j0 colorFilter, int blendMode);

    @NotNull
    EnumC42771t getLayoutDirection();

    /* renamed from: h0 */
    void mo77833h0(long color, long start, long end, float strokeWidth, int cap, InterfaceC3199m1 pathEffect, float alpha, C3186j0 colorFilter, int blendMode);

    /* renamed from: j0 */
    void mo77835j0(@NotNull InterfaceC3195l1 path, long color, float alpha, @NotNull AbstractC26245g style, C3186j0 colorFilter, int blendMode);

    /* renamed from: q1 */
    default long m77894q1(long j14, long j15) {
        return C21068n.m61976a(C21067m.m61968i(j14) - C21061g.m61896m(j15), C21067m.m61966g(j14) - C21061g.m61897n(j15));
    }

    @NotNull
    /* renamed from: t0 */
    InterfaceC26242d getDrawContext();

    /* renamed from: u1 */
    void mo77840u1(@NotNull AbstractC3154b0 brush, long topLeft, long size, long cornerRadius, float alpha, @NotNull AbstractC26245g style, C3186j0 colorFilter, int blendMode);

    /* renamed from: v0 */
    default long mo77895v0() {
        return C21068n.m61977b(getDrawContext().mo77859d());
    }

    /* renamed from: x0 */
    void mo77842x0(@NotNull InterfaceC3155b1 image, long topLeft, float alpha, @NotNull AbstractC26245g style, C3186j0 colorFilter, int blendMode);

    /* renamed from: y1 */
    void mo77843y1(@NotNull List<C21061g> points, int pointMode, long color, float strokeWidth, int cap, InterfaceC3199m1 pathEffect, float alpha, C3186j0 colorFilter, int blendMode);
}
