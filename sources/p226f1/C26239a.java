package p226f1;

import androidx.compose.p019ui.graphics.AbstractC3154b0;
import androidx.compose.p019ui.graphics.C3180h2;
import androidx.compose.p019ui.graphics.C3184i2;
import androidx.compose.p019ui.graphics.C3186j0;
import androidx.compose.p019ui.graphics.C3189k;
import androidx.compose.p019ui.graphics.C3191k1;
import androidx.compose.p019ui.graphics.C3225u0;
import androidx.compose.p019ui.graphics.C3237w;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.InterfaceC3155b1;
import androidx.compose.p019ui.graphics.InterfaceC3162d0;
import androidx.compose.p019ui.graphics.InterfaceC3187j1;
import androidx.compose.p019ui.graphics.InterfaceC3195l1;
import androidx.compose.p019ui.graphics.InterfaceC3199m1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import io.ably.lib.transport.Defaults;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.PublishedApi;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21055a;
import p165d1.C21061g;
import p165d1.C21067m;
import p257g1.C28691c;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;

/* compiled from: CanvasDrawScope.kt */
@Metadata(m122959d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJJ\u0010\u0017\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\b2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0015H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018JH\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\b2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0015H\u0002ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cJj\u0010%\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\b\u0010$\u001a\u0004\u0018\u00010#2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0015H\u0002ø\u0001\u0000¢\u0006\u0004\b%\u0010&Jl\u0010'\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\b\u0010$\u001a\u0004\u0018\u00010#2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0015H\u0002ø\u0001\u0000¢\u0006\u0004\b'\u0010(J\u001e\u0010)\u001a\u00020\u0019*\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u000fH\u0002ø\u0001\u0000¢\u0006\u0004\b)\u0010*J`\u0010/\u001a\u00020.2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020+2\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u001f2\b\u0010$\u001a\u0004\u0018\u00010#2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016ø\u0001\u0000¢\u0006\u0004\b/\u00100J`\u00101\u001a\u00020.2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020+2\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u001f2\b\u0010$\u001a\u0004\u0018\u00010#2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016ø\u0001\u0000¢\u0006\u0004\b1\u00102JN\u00106\u001a\u00020.2\u0006\u0010\r\u001a\u00020\f2\u0006\u00103\u001a\u00020+2\u0006\u00105\u001a\u0002042\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016ø\u0001\u0000¢\u0006\u0004\b6\u00107JN\u00108\u001a\u00020.2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u00103\u001a\u00020+2\u0006\u00105\u001a\u0002042\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016ø\u0001\u0000¢\u0006\u0004\b8\u00109JF\u0010<\u001a\u00020.2\u0006\u0010;\u001a\u00020:2\u0006\u00103\u001a\u00020+2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016ø\u0001\u0000¢\u0006\u0004\b<\u0010=Jf\u0010D\u001a\u00020.2\u0006\u0010;\u001a\u00020:2\u0006\u0010?\u001a\u00020>2\u0006\u0010A\u001a\u00020@2\u0006\u0010B\u001a\u00020>2\u0006\u0010C\u001a\u00020@2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016ø\u0001\u0000¢\u0006\u0004\bD\u0010EJV\u0010H\u001a\u00020.2\u0006\u0010\r\u001a\u00020\f2\u0006\u00103\u001a\u00020+2\u0006\u00105\u001a\u0002042\u0006\u0010G\u001a\u00020F2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016ø\u0001\u0000¢\u0006\u0004\bH\u0010IJV\u0010J\u001a\u00020.2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u00103\u001a\u00020+2\u0006\u00105\u001a\u0002042\u0006\u0010G\u001a\u00020F2\u0006\u0010\u000e\u001a\u00020\b2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016ø\u0001\u0000¢\u0006\u0004\bJ\u0010KJN\u0010N\u001a\u00020.2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010L\u001a\u00020\u000f2\u0006\u0010M\u001a\u00020+2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016ø\u0001\u0000¢\u0006\u0004\bN\u0010OJN\u0010P\u001a\u00020.2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010L\u001a\u00020\u000f2\u0006\u0010M\u001a\u00020+2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016ø\u0001\u0000¢\u0006\u0004\bP\u0010QJf\u0010V\u001a\u00020.2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010R\u001a\u00020\u000f2\u0006\u0010S\u001a\u00020\u000f2\u0006\u0010U\u001a\u00020T2\u0006\u00103\u001a\u00020+2\u0006\u00105\u001a\u0002042\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016ø\u0001\u0000¢\u0006\u0004\bV\u0010WJF\u0010Z\u001a\u00020.2\u0006\u0010Y\u001a\u00020X2\u0006\u0010\u001a\u001a\u00020\u00192\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016ø\u0001\u0000¢\u0006\u0004\bZ\u0010[JF\u0010\\\u001a\u00020.2\u0006\u0010Y\u001a\u00020X2\u0006\u0010\r\u001a\u00020\f2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016ø\u0001\u0000¢\u0006\u0004\b\\\u0010]Jf\u0010b\u001a\u00020.2\f\u0010_\u001a\b\u0012\u0004\u0012\u00020+0^2\u0006\u0010a\u001a\u00020`2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u001f2\b\u0010$\u001a\u0004\u0018\u00010#2\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016ø\u0001\u0000¢\u0006\u0004\bb\u0010cR \u0010j\u001a\u00020d8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\be\u0010f\u0012\u0004\bi\u0010\u0003\u001a\u0004\bg\u0010hR\u001a\u0010p\u001a\u00020k8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bl\u0010m\u001a\u0004\bn\u0010oR\u0018\u0010s\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010rR\u0018\u0010u\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010rR\u0014\u0010y\u001a\u00020v8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bw\u0010xR\u0014\u0010|\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bz\u0010{R\u0014\u0010~\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b}\u0010{\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u007f"}, m122960d2 = {"Lf1/a;", "Lf1/f;", "<init>", "()V", "Landroidx/compose/ui/graphics/j1;", "k0", "()Landroidx/compose/ui/graphics/j1;", "l0", "Lf1/g;", "drawStyle", "m0", "(Lf1/g;)Landroidx/compose/ui/graphics/j1;", "Landroidx/compose/ui/graphics/b0;", "brush", "style", "", "alpha", "Landroidx/compose/ui/graphics/j0;", "colorFilter", "Landroidx/compose/ui/graphics/w;", "blendMode", "Landroidx/compose/ui/graphics/u0;", "filterQuality", Defaults.ABLY_VERSION_PARAM, "(Landroidx/compose/ui/graphics/b0;Lf1/g;FLandroidx/compose/ui/graphics/j0;II)Landroidx/compose/ui/graphics/j1;", "Landroidx/compose/ui/graphics/Color;", "color", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(JLf1/g;FLandroidx/compose/ui/graphics/j0;II)Landroidx/compose/ui/graphics/j1;", "strokeWidth", "miter", "Landroidx/compose/ui/graphics/h2;", "cap", "Landroidx/compose/ui/graphics/i2;", "join", "Landroidx/compose/ui/graphics/m1;", "pathEffect", "L", "(JFFIILandroidx/compose/ui/graphics/m1;FLandroidx/compose/ui/graphics/j0;II)Landroidx/compose/ui/graphics/j1;", "O", "(Landroidx/compose/ui/graphics/b0;FFIILandroidx/compose/ui/graphics/m1;FLandroidx/compose/ui/graphics/j0;II)Landroidx/compose/ui/graphics/j1;", "i0", "(JF)J", "Ld1/g;", "start", "end", "", "A1", "(Landroidx/compose/ui/graphics/b0;JJFILandroidx/compose/ui/graphics/m1;FLandroidx/compose/ui/graphics/j0;I)V", "h0", "(JJJFILandroidx/compose/ui/graphics/m1;FLandroidx/compose/ui/graphics/j0;I)V", "topLeft", "Ld1/m;", "size", "f0", "(Landroidx/compose/ui/graphics/b0;JJFLf1/g;Landroidx/compose/ui/graphics/j0;I)V", "g1", "(JJJFLf1/g;Landroidx/compose/ui/graphics/j0;I)V", "Landroidx/compose/ui/graphics/b1;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "x0", "(Landroidx/compose/ui/graphics/b1;JFLf1/g;Landroidx/compose/ui/graphics/j0;I)V", "Ll2/n;", "srcOffset", "Ll2/r;", "srcSize", "dstOffset", "dstSize", "K", "(Landroidx/compose/ui/graphics/b1;JJJJFLf1/g;Landroidx/compose/ui/graphics/j0;II)V", "Ld1/a;", "cornerRadius", "u1", "(Landroidx/compose/ui/graphics/b0;JJJFLf1/g;Landroidx/compose/ui/graphics/j0;I)V", "e0", "(JJJJLf1/g;FLandroidx/compose/ui/graphics/j0;I)V", "radius", "center", "H0", "(Landroidx/compose/ui/graphics/b0;FJFLf1/g;Landroidx/compose/ui/graphics/j0;I)V", "g0", "(JFJFLf1/g;Landroidx/compose/ui/graphics/j0;I)V", "startAngle", "sweepAngle", "", "useCenter", "Y", "(JFFZJJFLf1/g;Landroidx/compose/ui/graphics/j0;I)V", "Landroidx/compose/ui/graphics/l1;", "path", "j0", "(Landroidx/compose/ui/graphics/l1;JFLf1/g;Landroidx/compose/ui/graphics/j0;I)V", "T", "(Landroidx/compose/ui/graphics/l1;Landroidx/compose/ui/graphics/b0;FLf1/g;Landroidx/compose/ui/graphics/j0;I)V", "", "points", "Landroidx/compose/ui/graphics/q1;", "pointMode", "y1", "(Ljava/util/List;IJFILandroidx/compose/ui/graphics/m1;FLandroidx/compose/ui/graphics/j0;I)V", "Lf1/a$a;", "d", "Lf1/a$a;", "d0", "()Lf1/a$a;", "getDrawParams$annotations", "drawParams", "Lf1/d;", "e", "Lf1/d;", "t0", "()Lf1/d;", "drawContext", PhoneLaunchActivity.TAG, "Landroidx/compose/ui/graphics/j1;", "fillPaint", "g", "strokePaint", "Ll2/t;", "getLayoutDirection", "()Ll2/t;", "layoutDirection", "getDensity", "()F", "density", "t1", "fontScale", "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: f1.a */
/* loaded from: classes.dex */
public final class C26239a implements InterfaceC26244f {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final DrawParams drawParams = new DrawParams(null, null, null, 0, 15, null);

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC26242d drawContext = new b();

    /* renamed from: f, reason: from kotlin metadata */
    public InterfaceC3187j1 fillPaint;

    /* renamed from: g, reason: from kotlin metadata */
    public InterfaceC3187j1 strokePaint;

    /* compiled from: CanvasDrawScope.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0081\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0016\u0010\u0012\u001a\u00020\bHÆ\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u001e\u001a\u0004\b\u001f\u0010\r\"\u0004\b \u0010!R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\"\u001a\u0004\b#\u0010\u000f\"\u0004\b$\u0010%R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010&\u001a\u0004\b'\u0010\u0011\"\u0004\b(\u0010)R(\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000eø\u0001\u0001ø\u0001\u0000¢\u0006\u0012\n\u0004\b\u0012\u0010*\u001a\u0004\b+\u0010\u0013\"\u0004\b,\u0010-\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006."}, m122960d2 = {"Lf1/a$a;", "", "Ll2/d;", "density", "Ll2/t;", "layoutDirection", "Landroidx/compose/ui/graphics/d0;", "canvas", "Ld1/m;", "size", "<init>", "(Ll2/d;Ll2/t;Landroidx/compose/ui/graphics/d0;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ll2/d;", "b", "()Ll2/t;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Landroidx/compose/ui/graphics/d0;", "d", "()J", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ll2/d;", PhoneLaunchActivity.TAG, "j", "(Ll2/d;)V", "Ll2/t;", "g", "k", "(Ll2/t;)V", "Landroidx/compose/ui/graphics/d0;", "e", "i", "(Landroidx/compose/ui/graphics/d0;)V", "J", "h", "l", "(J)V", "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @PublishedApi
    /* renamed from: f1.a$a, reason: from toString */
    public static final /* data */ class DrawParams {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public InterfaceC42755d density;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public EnumC42771t layoutDirection;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public InterfaceC3162d0 canvas;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public long size;

        public /* synthetic */ DrawParams(InterfaceC42755d interfaceC42755d, EnumC42771t enumC42771t, InterfaceC3162d0 interfaceC3162d0, long j14, DefaultConstructorMarker defaultConstructorMarker) {
            this(interfaceC42755d, enumC42771t, interfaceC3162d0, j14);
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InterfaceC42755d getDensity() {
            return this.density;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final EnumC42771t getLayoutDirection() {
            return this.layoutDirection;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final InterfaceC3162d0 getCanvas() {
            return this.canvas;
        }

        /* renamed from: d, reason: from getter */
        public final long getSize() {
            return this.size;
        }

        @NotNull
        /* renamed from: e */
        public final InterfaceC3162d0 m77848e() {
            return this.canvas;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DrawParams)) {
                return false;
            }
            DrawParams drawParams = (DrawParams) other;
            return Intrinsics.m123810e(this.density, drawParams.density) && this.layoutDirection == drawParams.layoutDirection && Intrinsics.m123810e(this.canvas, drawParams.canvas) && C21067m.m61965f(this.size, drawParams.size);
        }

        @NotNull
        /* renamed from: f */
        public final InterfaceC42755d m77849f() {
            return this.density;
        }

        @NotNull
        /* renamed from: g */
        public final EnumC42771t m77850g() {
            return this.layoutDirection;
        }

        /* renamed from: h */
        public final long m77851h() {
            return this.size;
        }

        public int hashCode() {
            return (((((this.density.hashCode() * 31) + this.layoutDirection.hashCode()) * 31) + this.canvas.hashCode()) * 31) + C21067m.m61969j(this.size);
        }

        /* renamed from: i */
        public final void m77852i(@NotNull InterfaceC3162d0 interfaceC3162d0) {
            this.canvas = interfaceC3162d0;
        }

        /* renamed from: j */
        public final void m77853j(@NotNull InterfaceC42755d interfaceC42755d) {
            this.density = interfaceC42755d;
        }

        /* renamed from: k */
        public final void m77854k(@NotNull EnumC42771t enumC42771t) {
            this.layoutDirection = enumC42771t;
        }

        /* renamed from: l */
        public final void m77855l(long j14) {
            this.size = j14;
        }

        @NotNull
        public String toString() {
            return "DrawParams(density=" + this.density + ", layoutDirection=" + this.layoutDirection + ", canvas=" + this.canvas + ", size=" + ((Object) C21067m.m61972m(this.size)) + ')';
        }

        public DrawParams(InterfaceC42755d interfaceC42755d, EnumC42771t enumC42771t, InterfaceC3162d0 interfaceC3162d0, long j14) {
            this.density = interfaceC42755d;
            this.layoutDirection = enumC42771t;
            this.canvas = interfaceC3162d0;
            this.size = j14;
        }

        public /* synthetic */ DrawParams(InterfaceC42755d interfaceC42755d, EnumC42771t enumC42771t, InterfaceC3162d0 interfaceC3162d0, long j14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? C26243e.m77876a() : interfaceC42755d, (i14 & 2) != 0 ? EnumC42771t.Ltr : enumC42771t, (i14 & 4) != 0 ? new C26247i() : interfaceC3162d0, (i14 & 8) != 0 ? C21067m.INSTANCE.m61975b() : j14, null);
        }
    }

    /* compiled from: CanvasDrawScope.kt */
    @Metadata(m122959d1 = {"\u00009\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R$\u0010\u000f\u001a\u0004\u0018\u00010\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00108V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\t\u0010\u0012\"\u0004\b\u0013\u0010\u0014R*\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00168V@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010 \u001a\u00020\u001c2\u0006\u0010\u0011\u001a\u00020\u001c8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u0003\u0010\u001fR$\u0010&\u001a\u00020!2\u0006\u0010\u0011\u001a\u00020!8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006'"}, m122960d2 = {"f1/a$b", "Lf1/d;", "Lf1/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lf1/h;", "g", "()Lf1/h;", "transform", "Lg1/c;", "b", "Lg1/c;", PhoneLaunchActivity.TAG, "()Lg1/c;", "h", "(Lg1/c;)V", "graphicsLayer", "Landroidx/compose/ui/graphics/d0;", "value", "()Landroidx/compose/ui/graphics/d0;", "i", "(Landroidx/compose/ui/graphics/d0;)V", "canvas", "Ld1/m;", "d", "()J", "e", "(J)V", "size", "Ll2/t;", "getLayoutDirection", "()Ll2/t;", "(Ll2/t;)V", "layoutDirection", "Ll2/d;", "getDensity", "()Ll2/d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ll2/d;)V", "density", "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: f1.a$b */
    public static final class b implements InterfaceC26242d {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC26246h transform = C26240b.m77866b(this);

        /* renamed from: b, reason: from kotlin metadata */
        public C28691c graphicsLayer;

        public b() {
        }

        @Override // p226f1.InterfaceC26242d
        /* renamed from: a */
        public void mo77856a(@NotNull EnumC42771t enumC42771t) {
            C26239a.this.getDrawParams().m77854k(enumC42771t);
        }

        @Override // p226f1.InterfaceC26242d
        @NotNull
        /* renamed from: b */
        public InterfaceC3162d0 mo77857b() {
            return C26239a.this.getDrawParams().m77848e();
        }

        @Override // p226f1.InterfaceC26242d
        /* renamed from: c */
        public void mo77858c(@NotNull InterfaceC42755d interfaceC42755d) {
            C26239a.this.getDrawParams().m77853j(interfaceC42755d);
        }

        @Override // p226f1.InterfaceC26242d
        /* renamed from: d */
        public long mo77859d() {
            return C26239a.this.getDrawParams().m77851h();
        }

        @Override // p226f1.InterfaceC26242d
        /* renamed from: e */
        public void mo77860e(long j14) {
            C26239a.this.getDrawParams().m77855l(j14);
        }

        @Override // p226f1.InterfaceC26242d
        /* renamed from: f, reason: from getter */
        public C28691c getGraphicsLayer() {
            return this.graphicsLayer;
        }

        @Override // p226f1.InterfaceC26242d
        @NotNull
        /* renamed from: g, reason: from getter */
        public InterfaceC26246h getTransform() {
            return this.transform;
        }

        @Override // p226f1.InterfaceC26242d
        @NotNull
        public InterfaceC42755d getDensity() {
            return C26239a.this.getDrawParams().m77849f();
        }

        @Override // p226f1.InterfaceC26242d
        @NotNull
        public EnumC42771t getLayoutDirection() {
            return C26239a.this.getDrawParams().m77850g();
        }

        @Override // p226f1.InterfaceC26242d
        /* renamed from: h */
        public void mo77863h(C28691c c28691c) {
            this.graphicsLayer = c28691c;
        }

        @Override // p226f1.InterfaceC26242d
        /* renamed from: i */
        public void mo77864i(@NotNull InterfaceC3162d0 interfaceC3162d0) {
            C26239a.this.getDrawParams().m77852i(interfaceC3162d0);
        }
    }

    /* renamed from: G */
    public static /* synthetic */ InterfaceC3187j1 m77816G(C26239a c26239a, AbstractC3154b0 abstractC3154b0, AbstractC26245g abstractC26245g, float f14, C3186j0 c3186j0, int i14, int i15, int i16, Object obj) {
        if ((i16 & 32) != 0) {
            i15 = InterfaceC26244f.INSTANCE.m77897b();
        }
        return c26239a.m77841v(abstractC3154b0, abstractC26245g, f14, c3186j0, i14, i15);
    }

    /* renamed from: M */
    public static /* synthetic */ InterfaceC3187j1 m77817M(C26239a c26239a, long j14, float f14, float f15, int i14, int i15, InterfaceC3199m1 interfaceC3199m1, float f16, C3186j0 c3186j0, int i16, int i17, int i18, Object obj) {
        return c26239a.m77823L(j14, f14, f15, i14, i15, interfaceC3199m1, f16, c3186j0, i16, (i18 & 512) != 0 ? InterfaceC26244f.INSTANCE.m77897b() : i17);
    }

    /* renamed from: Z */
    public static /* synthetic */ InterfaceC3187j1 m77818Z(C26239a c26239a, AbstractC3154b0 abstractC3154b0, float f14, float f15, int i14, int i15, InterfaceC3199m1 interfaceC3199m1, float f16, C3186j0 c3186j0, int i16, int i17, int i18, Object obj) {
        return c26239a.m77824O(abstractC3154b0, f14, f15, i14, i15, interfaceC3199m1, f16, c3186j0, i16, (i18 & 512) != 0 ? InterfaceC26244f.INSTANCE.m77897b() : i17);
    }

    /* renamed from: r */
    public static /* synthetic */ InterfaceC3187j1 m77819r(C26239a c26239a, long j14, AbstractC26245g abstractC26245g, float f14, C3186j0 c3186j0, int i14, int i15, int i16, Object obj) {
        return c26239a.m77827a(j14, abstractC26245g, f14, c3186j0, i14, (i16 & 32) != 0 ? InterfaceC26244f.INSTANCE.m77897b() : i15);
    }

    @Override // p226f1.InterfaceC26244f
    /* renamed from: A1 */
    public void mo77820A1(@NotNull AbstractC3154b0 brush, long start, long end, float strokeWidth, int cap, InterfaceC3199m1 pathEffect, float alpha, C3186j0 colorFilter, int blendMode) {
        this.drawParams.m77848e().mo13209t(start, end, m77818Z(this, brush, strokeWidth, 4.0f, cap, C3184i2.INSTANCE.m13388b(), pathEffect, alpha, colorFilter, blendMode, 0, 512, null));
    }

    @Override // p226f1.InterfaceC26244f
    /* renamed from: H0 */
    public void mo77821H0(@NotNull AbstractC3154b0 brush, float radius, long center, float alpha, @NotNull AbstractC26245g style, C3186j0 colorFilter, int blendMode) {
        this.drawParams.m77848e().mo13214y(center, radius, m77816G(this, brush, style, alpha, colorFilter, blendMode, 0, 32, null));
    }

    @Override // p226f1.InterfaceC26244f
    /* renamed from: K */
    public void mo77822K(@NotNull InterfaceC3155b1 image, long srcOffset, long srcSize, long dstOffset, long dstSize, float alpha, @NotNull AbstractC26245g style, C3186j0 colorFilter, int blendMode, int filterQuality) {
        this.drawParams.m77848e().mo13200f(image, srcOffset, srcSize, dstOffset, dstSize, m77841v(null, style, alpha, colorFilter, blendMode, filterQuality));
    }

    /* renamed from: L */
    public final InterfaceC3187j1 m77823L(long color, float strokeWidth, float miter, int cap, int join, InterfaceC3199m1 pathEffect, float alpha, C3186j0 colorFilter, int blendMode, int filterQuality) {
        InterfaceC3187j1 interfaceC3187j1M77837l0 = m77837l0();
        long jM77834i0 = m77834i0(color, alpha);
        if (!Color.m13122p(interfaceC3187j1M77837l0.mo13400d(), jM77834i0)) {
            interfaceC3187j1M77837l0.mo13406s(jM77834i0);
        }
        if (interfaceC3187j1M77837l0.getInternalShader() != null) {
            interfaceC3187j1M77837l0.mo13394E(null);
        }
        if (!Intrinsics.m123810e(interfaceC3187j1M77837l0.getInternalColorFilter(), colorFilter)) {
            interfaceC3187j1M77837l0.mo13395F(colorFilter);
        }
        if (!C3237w.m13694E(interfaceC3187j1M77837l0.get_blendMode(), blendMode)) {
            interfaceC3187j1M77837l0.mo13391B(blendMode);
        }
        if (interfaceC3187j1M77837l0.mo13390A() != strokeWidth) {
            interfaceC3187j1M77837l0.mo13413z(strokeWidth);
        }
        if (interfaceC3187j1M77837l0.mo13408u() != miter) {
            interfaceC3187j1M77837l0.mo13411x(miter);
        }
        if (!C3180h2.m13356e(interfaceC3187j1M77837l0.mo13404q(), cap)) {
            interfaceC3187j1M77837l0.mo13402o(cap);
        }
        if (!C3184i2.m13384e(interfaceC3187j1M77837l0.mo13407t(), join)) {
            interfaceC3187j1M77837l0.mo13405r(join);
        }
        if (!Intrinsics.m123810e(interfaceC3187j1M77837l0.getPathEffect(), pathEffect)) {
            interfaceC3187j1M77837l0.mo13392C(pathEffect);
        }
        if (!C3225u0.m13596d(interfaceC3187j1M77837l0.mo13396G(), filterQuality)) {
            interfaceC3187j1M77837l0.mo13403p(filterQuality);
        }
        return interfaceC3187j1M77837l0;
    }

    /* renamed from: O */
    public final InterfaceC3187j1 m77824O(AbstractC3154b0 brush, float strokeWidth, float miter, int cap, int join, InterfaceC3199m1 pathEffect, float alpha, C3186j0 colorFilter, int blendMode, int filterQuality) {
        InterfaceC3187j1 interfaceC3187j1M77837l0 = m77837l0();
        if (brush != null) {
            brush.mo13141a(mo77893d(), interfaceC3187j1M77837l0, alpha);
        } else if (interfaceC3187j1M77837l0.mo13397a() != alpha) {
            interfaceC3187j1M77837l0.mo13399c(alpha);
        }
        if (!Intrinsics.m123810e(interfaceC3187j1M77837l0.getInternalColorFilter(), colorFilter)) {
            interfaceC3187j1M77837l0.mo13395F(colorFilter);
        }
        if (!C3237w.m13694E(interfaceC3187j1M77837l0.get_blendMode(), blendMode)) {
            interfaceC3187j1M77837l0.mo13391B(blendMode);
        }
        if (interfaceC3187j1M77837l0.mo13390A() != strokeWidth) {
            interfaceC3187j1M77837l0.mo13413z(strokeWidth);
        }
        if (interfaceC3187j1M77837l0.mo13408u() != miter) {
            interfaceC3187j1M77837l0.mo13411x(miter);
        }
        if (!C3180h2.m13356e(interfaceC3187j1M77837l0.mo13404q(), cap)) {
            interfaceC3187j1M77837l0.mo13402o(cap);
        }
        if (!C3184i2.m13384e(interfaceC3187j1M77837l0.mo13407t(), join)) {
            interfaceC3187j1M77837l0.mo13405r(join);
        }
        if (!Intrinsics.m123810e(interfaceC3187j1M77837l0.getPathEffect(), pathEffect)) {
            interfaceC3187j1M77837l0.mo13392C(pathEffect);
        }
        if (!C3225u0.m13596d(interfaceC3187j1M77837l0.mo13396G(), filterQuality)) {
            interfaceC3187j1M77837l0.mo13403p(filterQuality);
        }
        return interfaceC3187j1M77837l0;
    }

    @Override // p226f1.InterfaceC26244f
    /* renamed from: T */
    public void mo77825T(@NotNull InterfaceC3195l1 path, @NotNull AbstractC3154b0 brush, float alpha, @NotNull AbstractC26245g style, C3186j0 colorFilter, int blendMode) {
        this.drawParams.m77848e().mo13213x(path, m77816G(this, brush, style, alpha, colorFilter, blendMode, 0, 32, null));
    }

    @Override // p226f1.InterfaceC26244f
    /* renamed from: Y */
    public void mo77826Y(long color, float startAngle, float sweepAngle, boolean useCenter, long topLeft, long size, float alpha, @NotNull AbstractC26245g style, C3186j0 colorFilter, int blendMode) {
        this.drawParams.m77848e().mo13201g(C21061g.m61896m(topLeft), C21061g.m61897n(topLeft), C21061g.m61896m(topLeft) + C21067m.m61968i(size), C21061g.m61897n(topLeft) + C21067m.m61966g(size), startAngle, sweepAngle, useCenter, m77819r(this, color, style, alpha, colorFilter, blendMode, 0, 32, null));
    }

    /* renamed from: a */
    public final InterfaceC3187j1 m77827a(long color, AbstractC26245g style, float alpha, C3186j0 colorFilter, int blendMode, int filterQuality) {
        InterfaceC3187j1 interfaceC3187j1M77838m0 = m77838m0(style);
        long jM77834i0 = m77834i0(color, alpha);
        if (!Color.m13122p(interfaceC3187j1M77838m0.mo13400d(), jM77834i0)) {
            interfaceC3187j1M77838m0.mo13406s(jM77834i0);
        }
        if (interfaceC3187j1M77838m0.getInternalShader() != null) {
            interfaceC3187j1M77838m0.mo13394E(null);
        }
        if (!Intrinsics.m123810e(interfaceC3187j1M77838m0.getInternalColorFilter(), colorFilter)) {
            interfaceC3187j1M77838m0.mo13395F(colorFilter);
        }
        if (!C3237w.m13694E(interfaceC3187j1M77838m0.get_blendMode(), blendMode)) {
            interfaceC3187j1M77838m0.mo13391B(blendMode);
        }
        if (!C3225u0.m13596d(interfaceC3187j1M77838m0.mo13396G(), filterQuality)) {
            interfaceC3187j1M77838m0.mo13403p(filterQuality);
        }
        return interfaceC3187j1M77838m0;
    }

    @NotNull
    /* renamed from: d0, reason: from getter */
    public final DrawParams getDrawParams() {
        return this.drawParams;
    }

    @Override // p226f1.InterfaceC26244f
    /* renamed from: e0 */
    public void mo77829e0(long color, long topLeft, long size, long cornerRadius, @NotNull AbstractC26245g style, float alpha, C3186j0 colorFilter, int blendMode) {
        this.drawParams.m77848e().mo13215z(C21061g.m61896m(topLeft), C21061g.m61897n(topLeft), C21061g.m61896m(topLeft) + C21067m.m61968i(size), C21061g.m61897n(topLeft) + C21067m.m61966g(size), C21055a.m61862f(cornerRadius), C21055a.m61863g(cornerRadius), m77819r(this, color, style, alpha, colorFilter, blendMode, 0, 32, null));
    }

    @Override // p226f1.InterfaceC26244f
    /* renamed from: f0 */
    public void mo77830f0(@NotNull AbstractC3154b0 brush, long topLeft, long size, float alpha, @NotNull AbstractC26245g style, C3186j0 colorFilter, int blendMode) {
        this.drawParams.m77848e().mo13205l(C21061g.m61896m(topLeft), C21061g.m61897n(topLeft), C21061g.m61896m(topLeft) + C21067m.m61968i(size), C21061g.m61897n(topLeft) + C21067m.m61966g(size), m77816G(this, brush, style, alpha, colorFilter, blendMode, 0, 32, null));
    }

    @Override // p226f1.InterfaceC26244f
    /* renamed from: g0 */
    public void mo77831g0(long color, float radius, long center, float alpha, @NotNull AbstractC26245g style, C3186j0 colorFilter, int blendMode) {
        this.drawParams.m77848e().mo13214y(center, radius, m77819r(this, color, style, alpha, colorFilter, blendMode, 0, 32, null));
    }

    @Override // p226f1.InterfaceC26244f
    /* renamed from: g1 */
    public void mo77832g1(long color, long topLeft, long size, float alpha, @NotNull AbstractC26245g style, C3186j0 colorFilter, int blendMode) {
        this.drawParams.m77848e().mo13205l(C21061g.m61896m(topLeft), C21061g.m61897n(topLeft), C21061g.m61896m(topLeft) + C21067m.m61968i(size), C21061g.m61897n(topLeft) + C21067m.m61966g(size), m77819r(this, color, style, alpha, colorFilter, blendMode, 0, 32, null));
    }

    @Override // p396l2.InterfaceC42755d
    public float getDensity() {
        return this.drawParams.m77849f().getDensity();
    }

    @Override // p226f1.InterfaceC26244f
    @NotNull
    public EnumC42771t getLayoutDirection() {
        return this.drawParams.m77850g();
    }

    @Override // p226f1.InterfaceC26244f
    /* renamed from: h0 */
    public void mo77833h0(long color, long start, long end, float strokeWidth, int cap, InterfaceC3199m1 pathEffect, float alpha, C3186j0 colorFilter, int blendMode) {
        this.drawParams.m77848e().mo13209t(start, end, m77817M(this, color, strokeWidth, 4.0f, cap, C3184i2.INSTANCE.m13388b(), pathEffect, alpha, colorFilter, blendMode, 0, 512, null));
    }

    /* renamed from: i0 */
    public final long m77834i0(long j14, float f14) {
        return f14 == 1.0f ? j14 : Color.m13120n(j14, Color.m13123q(j14) * f14, 0.0f, 0.0f, 0.0f, 14, null);
    }

    @Override // p226f1.InterfaceC26244f
    /* renamed from: j0 */
    public void mo77835j0(@NotNull InterfaceC3195l1 path, long color, float alpha, @NotNull AbstractC26245g style, C3186j0 colorFilter, int blendMode) {
        this.drawParams.m77848e().mo13213x(path, m77819r(this, color, style, alpha, colorFilter, blendMode, 0, 32, null));
    }

    /* renamed from: k0 */
    public final InterfaceC3187j1 m77836k0() {
        InterfaceC3187j1 interfaceC3187j1 = this.fillPaint;
        if (interfaceC3187j1 != null) {
            return interfaceC3187j1;
        }
        InterfaceC3187j1 interfaceC3187j1M13418a = C3189k.m13418a();
        interfaceC3187j1M13418a.mo13412y(C3191k1.INSTANCE.m13450a());
        this.fillPaint = interfaceC3187j1M13418a;
        return interfaceC3187j1M13418a;
    }

    /* renamed from: l0 */
    public final InterfaceC3187j1 m77837l0() {
        InterfaceC3187j1 interfaceC3187j1 = this.strokePaint;
        if (interfaceC3187j1 != null) {
            return interfaceC3187j1;
        }
        InterfaceC3187j1 interfaceC3187j1M13418a = C3189k.m13418a();
        interfaceC3187j1M13418a.mo13412y(C3191k1.INSTANCE.m13451b());
        this.strokePaint = interfaceC3187j1M13418a;
        return interfaceC3187j1M13418a;
    }

    /* renamed from: m0 */
    public final InterfaceC3187j1 m77838m0(AbstractC26245g drawStyle) {
        if (Intrinsics.m123810e(drawStyle, C26248j.f95199a)) {
            return m77836k0();
        }
        if (!(drawStyle instanceof Stroke)) {
            throw new NoWhenBranchMatchedException();
        }
        InterfaceC3187j1 interfaceC3187j1M77837l0 = m77837l0();
        Stroke c26249k = (Stroke) drawStyle;
        if (interfaceC3187j1M77837l0.mo13390A() != c26249k.getWidth()) {
            interfaceC3187j1M77837l0.mo13413z(c26249k.getWidth());
        }
        if (!C3180h2.m13356e(interfaceC3187j1M77837l0.mo13404q(), c26249k.getCap())) {
            interfaceC3187j1M77837l0.mo13402o(c26249k.getCap());
        }
        if (interfaceC3187j1M77837l0.mo13408u() != c26249k.getMiter()) {
            interfaceC3187j1M77837l0.mo13411x(c26249k.getMiter());
        }
        if (!C3184i2.m13384e(interfaceC3187j1M77837l0.mo13407t(), c26249k.getJoin())) {
            interfaceC3187j1M77837l0.mo13405r(c26249k.getJoin());
        }
        if (!Intrinsics.m123810e(interfaceC3187j1M77837l0.getPathEffect(), c26249k.getPathEffect())) {
            interfaceC3187j1M77837l0.mo13392C(c26249k.getPathEffect());
        }
        return interfaceC3187j1M77837l0;
    }

    @Override // p226f1.InterfaceC26244f
    @NotNull
    /* renamed from: t0, reason: from getter */
    public InterfaceC26242d getDrawContext() {
        return this.drawContext;
    }

    @Override // p396l2.InterfaceC42763l
    /* renamed from: t1 */
    public float getFontScale() {
        return this.drawParams.m77849f().getFontScale();
    }

    @Override // p226f1.InterfaceC26244f
    /* renamed from: u1 */
    public void mo77840u1(@NotNull AbstractC3154b0 brush, long topLeft, long size, long cornerRadius, float alpha, @NotNull AbstractC26245g style, C3186j0 colorFilter, int blendMode) {
        this.drawParams.m77848e().mo13215z(C21061g.m61896m(topLeft), C21061g.m61897n(topLeft), C21061g.m61896m(topLeft) + C21067m.m61968i(size), C21061g.m61897n(topLeft) + C21067m.m61966g(size), C21055a.m61862f(cornerRadius), C21055a.m61863g(cornerRadius), m77816G(this, brush, style, alpha, colorFilter, blendMode, 0, 32, null));
    }

    /* renamed from: v */
    public final InterfaceC3187j1 m77841v(AbstractC3154b0 brush, AbstractC26245g style, float alpha, C3186j0 colorFilter, int blendMode, int filterQuality) {
        InterfaceC3187j1 interfaceC3187j1M77838m0 = m77838m0(style);
        if (brush != null) {
            brush.mo13141a(mo77893d(), interfaceC3187j1M77838m0, alpha);
        } else {
            if (interfaceC3187j1M77838m0.getInternalShader() != null) {
                interfaceC3187j1M77838m0.mo13394E(null);
            }
            long jMo13400d = interfaceC3187j1M77838m0.mo13400d();
            Color.Companion companion = Color.INSTANCE;
            if (!Color.m13122p(jMo13400d, companion.m13131a())) {
                interfaceC3187j1M77838m0.mo13406s(companion.m13131a());
            }
            if (interfaceC3187j1M77838m0.mo13397a() != alpha) {
                interfaceC3187j1M77838m0.mo13399c(alpha);
            }
        }
        if (!Intrinsics.m123810e(interfaceC3187j1M77838m0.getInternalColorFilter(), colorFilter)) {
            interfaceC3187j1M77838m0.mo13395F(colorFilter);
        }
        if (!C3237w.m13694E(interfaceC3187j1M77838m0.get_blendMode(), blendMode)) {
            interfaceC3187j1M77838m0.mo13391B(blendMode);
        }
        if (!C3225u0.m13596d(interfaceC3187j1M77838m0.mo13396G(), filterQuality)) {
            interfaceC3187j1M77838m0.mo13403p(filterQuality);
        }
        return interfaceC3187j1M77838m0;
    }

    @Override // p226f1.InterfaceC26244f
    /* renamed from: x0 */
    public void mo77842x0(@NotNull InterfaceC3155b1 image, long topLeft, float alpha, @NotNull AbstractC26245g style, C3186j0 colorFilter, int blendMode) {
        this.drawParams.m77848e().mo13206m(image, topLeft, m77816G(this, null, style, alpha, colorFilter, blendMode, 0, 32, null));
    }

    @Override // p226f1.InterfaceC26244f
    /* renamed from: y1 */
    public void mo77843y1(@NotNull List<C21061g> points, int pointMode, long color, float strokeWidth, int cap, InterfaceC3199m1 pathEffect, float alpha, C3186j0 colorFilter, int blendMode) {
        this.drawParams.m77848e().mo13199e(pointMode, points, m77817M(this, color, strokeWidth, 4.0f, cap, C3184i2.INSTANCE.m13388b(), pathEffect, alpha, colorFilter, blendMode, 0, 512, null));
    }
}
