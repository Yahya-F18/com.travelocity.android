package p501p1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.AbstractC3154b0;
import androidx.compose.p019ui.graphics.C3186j0;
import androidx.compose.p019ui.graphics.InterfaceC3155b1;
import androidx.compose.p019ui.graphics.InterfaceC3162d0;
import androidx.compose.p019ui.graphics.InterfaceC3195l1;
import androidx.compose.p019ui.graphics.InterfaceC3199m1;
import androidx.compose.p019ui.node.AbstractC3386l;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import io.ably.lib.transport.Defaults;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p226f1.AbstractC26245g;
import p226f1.C26239a;
import p226f1.InterfaceC26241c;
import p226f1.InterfaceC26242d;
import p226f1.InterfaceC26244f;
import p257g1.C28691c;
import p396l2.C42770s;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;
import p500p0.C59138b;

/* compiled from: LayoutNodeDrawScope.kt */
@Metadata(m122959d1 = {"\u0000ø\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006Jq\u0010\u001a\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0003\u0010\u0012\u001a\u00020\t2\b\b\u0002\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bJY\u0010 \u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\t2\b\b\u0002\u0010\u001f\u001a\u00020\u000e2\b\b\u0003\u0010\u0012\u001a\u00020\t2\b\b\u0002\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b \u0010!JY\u0010\"\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u001e\u001a\u00020\t2\b\b\u0002\u0010\u001f\u001a\u00020\u000e2\b\b\u0003\u0010\u0012\u001a\u00020\t2\b\b\u0002\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b\"\u0010#JO\u0010&\u001a\u00020\u00192\u0006\u0010%\u001a\u00020$2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0003\u0010\u0012\u001a\u00020\t2\b\b\u0002\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b&\u0010'Jw\u00100\u001a\u00020\u00192\u0006\u0010%\u001a\u00020$2\b\b\u0002\u0010)\u001a\u00020(2\b\b\u0002\u0010+\u001a\u00020*2\b\b\u0002\u0010,\u001a\u00020(2\b\b\u0002\u0010-\u001a\u00020*2\b\b\u0003\u0010\u0012\u001a\u00020\t2\b\b\u0002\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010/\u001a\u00020.H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b0\u00101Jk\u00109\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u00102\u001a\u00020\u000e2\u0006\u00103\u001a\u00020\u000e2\b\b\u0002\u00104\u001a\u00020\t2\b\b\u0002\u00106\u001a\u0002052\n\b\u0002\u00108\u001a\u0004\u0018\u0001072\b\b\u0003\u0010\u0012\u001a\u00020\t2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b9\u0010:Jk\u0010;\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\u00072\u0006\u00102\u001a\u00020\u000e2\u0006\u00103\u001a\u00020\u000e2\b\b\u0002\u00104\u001a\u00020\t2\b\b\u0002\u00106\u001a\u0002052\n\b\u0002\u00108\u001a\u0004\u0018\u0001072\b\b\u0003\u0010\u0012\u001a\u00020\t2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b;\u0010<JM\u0010?\u001a\u00020\u00192\u0006\u0010>\u001a\u00020=2\u0006\u0010\u001d\u001a\u00020\u001c2\b\b\u0003\u0010\u0012\u001a\u00020\t2\b\b\u0002\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b?\u0010@JM\u0010A\u001a\u00020\u00192\u0006\u0010>\u001a\u00020=2\u0006\u0010\b\u001a\u00020\u00072\b\b\u0003\u0010\u0012\u001a\u00020\t2\b\b\u0002\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\bA\u0010BJq\u0010G\u001a\u00020\u00192\f\u0010D\u001a\b\u0012\u0004\u0012\u00020\u000e0C2\u0006\u0010F\u001a\u00020E2\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u00104\u001a\u00020\t2\b\b\u0002\u00106\u001a\u0002052\n\b\u0002\u00108\u001a\u0004\u0018\u0001072\b\b\u0003\u0010\u0012\u001a\u00020\t2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\bG\u0010HJY\u0010I\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0003\u0010\u0012\u001a\u00020\t2\b\b\u0002\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\bI\u0010JJY\u0010K\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0003\u0010\u0012\u001a\u00020\t2\b\b\u0002\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\bK\u0010LJc\u0010O\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010N\u001a\u00020M2\b\b\u0003\u0010\u0012\u001a\u00020\t2\b\b\u0002\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\bO\u0010PJc\u0010Q\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010N\u001a\u00020M2\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0003\u0010\u0012\u001a\u00020\t2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\bQ\u0010RJ:\u0010W\u001a\u00020\u0019*\u00020S2\b\b\u0002\u0010\u0011\u001a\u00020*2\u0017\u0010V\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00190T¢\u0006\u0002\bUH\u0096\u0001ø\u0001\u0000¢\u0006\u0004\bW\u0010XJ\u0017\u0010[\u001a\u00020Z*\u00020YH\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b[\u0010\\J\u0017\u0010^\u001a\u00020Z*\u00020]H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b^\u0010_J\u0017\u0010`\u001a\u00020Y*\u00020]H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b`\u0010aJ\u001a\u0010b\u001a\u00020Y*\u00020\tH\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bb\u0010cJ\u001a\u0010d\u001a\u00020Y*\u00020ZH\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bd\u0010eJ\u0017\u0010g\u001a\u00020f*\u00020\u0010H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\bg\u0010hJ\u0017\u0010i\u001a\u00020\t*\u00020YH\u0097\u0001ø\u0001\u0000¢\u0006\u0004\bi\u0010cJ\u0017\u0010j\u001a\u00020\t*\u00020]H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\bj\u0010aJ\u0017\u0010k\u001a\u00020\u0010*\u00020fH\u0097\u0001ø\u0001\u0000¢\u0006\u0004\bk\u0010hJ\u0017\u0010l\u001a\u00020]*\u00020YH\u0097\u0001ø\u0001\u0000¢\u0006\u0004\bl\u0010mJ\u001a\u0010n\u001a\u00020]*\u00020\tH\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bn\u0010mJ\u000f\u0010o\u001a\u00020\u0019H\u0016¢\u0006\u0004\bo\u0010pJ#\u0010u\u001a\u00020\u0019*\u00020q2\u0006\u0010s\u001a\u00020r2\b\u0010t\u001a\u0004\u0018\u00010S¢\u0006\u0004\bu\u0010vJ<\u0010{\u001a\u00020\u00192\u0006\u0010s\u001a\u00020r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010x\u001a\u00020w2\u0006\u0010z\u001a\u00020y2\b\u0010t\u001a\u0004\u0018\u00010SH\u0000ø\u0001\u0000¢\u0006\u0004\b{\u0010|J<\u0010}\u001a\u00020\u00192\u0006\u0010s\u001a\u00020r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010x\u001a\u00020w2\u0006\u0010z\u001a\u00020q2\b\u0010t\u001a\u0004\u0018\u00010SH\u0000ø\u0001\u0000¢\u0006\u0004\b}\u0010~R\u001a\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\u000f\n\u0005\b\u007f\u0010\u0080\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001R\u001a\u0010z\u001a\u0004\u0018\u00010q8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R\u001c\u0010\u001f\u001a\u00020\u000e8VX\u0096\u0005ø\u0001\u0000ø\u0001\u0001¢\u0006\b\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R\u0017\u0010\u0089\u0001\u001a\u00020\t8\u0016X\u0097\u0005¢\u0006\b\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0018\u0010\u008d\u0001\u001a\u00030\u008a\u00018\u0016X\u0096\u0005¢\u0006\b\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0017\u0010\u008f\u0001\u001a\u00020\t8\u0016X\u0097\u0005¢\u0006\b\u001a\u0006\b\u008e\u0001\u0010\u0088\u0001R\u0018\u0010\u0093\u0001\u001a\u00030\u0090\u00018\u0016X\u0096\u0005¢\u0006\b\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001R\u001b\u0010\u0011\u001a\u00020\u00108VX\u0096\u0005ø\u0001\u0000ø\u0001\u0001¢\u0006\u0007\u001a\u0005\b\u007f\u0010\u0086\u0001\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0094\u0001"}, m122960d2 = {"Lp1/c0;", "Lf1/f;", "Lf1/c;", "Lf1/a;", "canvasDrawScope", "<init>", "(Lf1/a;)V", "Landroidx/compose/ui/graphics/Color;", "color", "", "startAngle", "sweepAngle", "", "useCenter", "Ld1/g;", "topLeft", "Ld1/m;", "size", "alpha", "Lf1/g;", "style", "Landroidx/compose/ui/graphics/j0;", "colorFilter", "Landroidx/compose/ui/graphics/w;", "blendMode", "", "Y", "(JFFZJJFLf1/g;Landroidx/compose/ui/graphics/j0;I)V", "Landroidx/compose/ui/graphics/b0;", "brush", "radius", "center", "H0", "(Landroidx/compose/ui/graphics/b0;FJFLf1/g;Landroidx/compose/ui/graphics/j0;I)V", "g0", "(JFJFLf1/g;Landroidx/compose/ui/graphics/j0;I)V", "Landroidx/compose/ui/graphics/b1;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "x0", "(Landroidx/compose/ui/graphics/b1;JFLf1/g;Landroidx/compose/ui/graphics/j0;I)V", "Ll2/n;", "srcOffset", "Ll2/r;", "srcSize", "dstOffset", "dstSize", "Landroidx/compose/ui/graphics/u0;", "filterQuality", "K", "(Landroidx/compose/ui/graphics/b1;JJJJFLf1/g;Landroidx/compose/ui/graphics/j0;II)V", "start", "end", "strokeWidth", "Landroidx/compose/ui/graphics/h2;", "cap", "Landroidx/compose/ui/graphics/m1;", "pathEffect", "A1", "(Landroidx/compose/ui/graphics/b0;JJFILandroidx/compose/ui/graphics/m1;FLandroidx/compose/ui/graphics/j0;I)V", "h0", "(JJJFILandroidx/compose/ui/graphics/m1;FLandroidx/compose/ui/graphics/j0;I)V", "Landroidx/compose/ui/graphics/l1;", "path", "T", "(Landroidx/compose/ui/graphics/l1;Landroidx/compose/ui/graphics/b0;FLf1/g;Landroidx/compose/ui/graphics/j0;I)V", "j0", "(Landroidx/compose/ui/graphics/l1;JFLf1/g;Landroidx/compose/ui/graphics/j0;I)V", "", "points", "Landroidx/compose/ui/graphics/q1;", "pointMode", "y1", "(Ljava/util/List;IJFILandroidx/compose/ui/graphics/m1;FLandroidx/compose/ui/graphics/j0;I)V", "f0", "(Landroidx/compose/ui/graphics/b0;JJFLf1/g;Landroidx/compose/ui/graphics/j0;I)V", "g1", "(JJJFLf1/g;Landroidx/compose/ui/graphics/j0;I)V", "Ld1/a;", "cornerRadius", "u1", "(Landroidx/compose/ui/graphics/b0;JJJFLf1/g;Landroidx/compose/ui/graphics/j0;I)V", "e0", "(JJJJLf1/g;FLandroidx/compose/ui/graphics/j0;I)V", "Lg1/c;", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "block", "a0", "(Lg1/c;JLkotlin/jvm/functions/Function1;)V", "Ll2/h;", "", "S0", "(F)I", "Ll2/v;", "B1", "(J)I", "o", "(J)F", "x", "(F)F", "w", "(I)F", "Ll2/k;", "n", "(J)J", "w1", "X0", "A", "B", "(F)J", "q", "z0", "()V", "Lp1/o;", "Landroidx/compose/ui/graphics/d0;", "canvas", "layer", Defaults.ABLY_VERSION_PARAM, "(Lp1/o;Landroidx/compose/ui/graphics/d0;Lg1/c;)V", "Landroidx/compose/ui/node/l;", "coordinator", "Landroidx/compose/ui/Modifier$a;", "drawNode", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/graphics/d0;JLandroidx/compose/ui/node/l;Landroidx/compose/ui/Modifier$a;Lg1/c;)V", "r", "(Landroidx/compose/ui/graphics/d0;JLandroidx/compose/ui/node/l;Lp1/o;Lg1/c;)V", "d", "Lf1/a;", "getCanvasDrawScope", "()Lf1/a;", "e", "Lp1/o;", "v0", "()J", "getDensity", "()F", "density", "Lf1/d;", "t0", "()Lf1/d;", "drawContext", "t1", "fontScale", "Ll2/t;", "getLayoutDirection", "()Ll2/t;", "layoutDirection", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: p1.c0 */
/* loaded from: classes.dex */
public final class C59255c0 implements InterfaceC26244f, InterfaceC26241c {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C26239a canvasDrawScope;

    /* renamed from: e, reason: from kotlin metadata */
    public InterfaceC59290o drawNode;

    public C59255c0(@NotNull C26239a c26239a) {
        this.canvasDrawScope = c26239a;
    }

    @Override // p396l2.InterfaceC42755d
    /* renamed from: A */
    public long mo6753A(long j14) {
        return this.canvasDrawScope.mo6753A(j14);
    }

    @Override // p226f1.InterfaceC26244f
    /* renamed from: A1 */
    public void mo77820A1(@NotNull AbstractC3154b0 brush, long start, long end, float strokeWidth, int cap, InterfaceC3199m1 pathEffect, float alpha, C3186j0 colorFilter, int blendMode) {
        this.canvasDrawScope.mo77820A1(brush, start, end, strokeWidth, cap, pathEffect, alpha, colorFilter, blendMode);
    }

    @Override // p396l2.InterfaceC42763l
    /* renamed from: B */
    public long mo6754B(float f14) {
        return this.canvasDrawScope.mo6754B(f14);
    }

    @Override // p396l2.InterfaceC42755d
    /* renamed from: B1 */
    public int mo6755B1(long j14) {
        return this.canvasDrawScope.mo6755B1(j14);
    }

    @Override // p226f1.InterfaceC26244f
    /* renamed from: H0 */
    public void mo77821H0(@NotNull AbstractC3154b0 brush, float radius, long center, float alpha, @NotNull AbstractC26245g style, C3186j0 colorFilter, int blendMode) {
        this.canvasDrawScope.mo77821H0(brush, radius, center, alpha, style, colorFilter, blendMode);
    }

    @Override // p226f1.InterfaceC26244f
    /* renamed from: K */
    public void mo77822K(@NotNull InterfaceC3155b1 image, long srcOffset, long srcSize, long dstOffset, long dstSize, float alpha, @NotNull AbstractC26245g style, C3186j0 colorFilter, int blendMode, int filterQuality) {
        this.canvasDrawScope.mo77822K(image, srcOffset, srcSize, dstOffset, dstSize, alpha, style, colorFilter, blendMode, filterQuality);
    }

    @Override // p396l2.InterfaceC42755d
    /* renamed from: S0 */
    public int mo6757S0(float f14) {
        return this.canvasDrawScope.mo6757S0(f14);
    }

    @Override // p226f1.InterfaceC26244f
    /* renamed from: T */
    public void mo77825T(@NotNull InterfaceC3195l1 path, @NotNull AbstractC3154b0 brush, float alpha, @NotNull AbstractC26245g style, C3186j0 colorFilter, int blendMode) {
        this.canvasDrawScope.mo77825T(path, brush, alpha, style, colorFilter, blendMode);
    }

    @Override // p396l2.InterfaceC42755d
    /* renamed from: X0 */
    public float mo6758X0(long j14) {
        return this.canvasDrawScope.mo6758X0(j14);
    }

    @Override // p226f1.InterfaceC26244f
    /* renamed from: Y */
    public void mo77826Y(long color, float startAngle, float sweepAngle, boolean useCenter, long topLeft, long size, float alpha, @NotNull AbstractC26245g style, C3186j0 colorFilter, int blendMode) {
        this.canvasDrawScope.mo77826Y(color, startAngle, sweepAngle, useCenter, topLeft, size, alpha, style, colorFilter, blendMode);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* renamed from: a */
    public final void m185243a(@NotNull InterfaceC3162d0 canvas, long size, @NotNull AbstractC3386l coordinator, @NotNull Modifier.AbstractC3066a drawNode, C28691c layer) {
        int iM185387a = C59293p0.m185387a(4);
        AbstractC59275j abstractC59275jM185265g = drawNode;
        C59138b c59138b = null;
        while (abstractC59275jM185265g != 0) {
            if (abstractC59275jM185265g instanceof InterfaceC59290o) {
                m185244r(canvas, size, coordinator, abstractC59275jM185265g, layer);
            } else if ((abstractC59275jM185265g.getKindSet() & iM185387a) != 0 && (abstractC59275jM185265g instanceof AbstractC59275j)) {
                Modifier.AbstractC3066a delegate = abstractC59275jM185265g.getDelegate();
                int i14 = 0;
                abstractC59275jM185265g = abstractC59275jM185265g;
                while (delegate != null) {
                    if ((delegate.getKindSet() & iM185387a) != 0) {
                        i14++;
                        if (i14 == 1) {
                            abstractC59275jM185265g = delegate;
                        } else {
                            if (c59138b == null) {
                                c59138b = new C59138b(new Modifier.AbstractC3066a[16], 0);
                            }
                            if (abstractC59275jM185265g != 0) {
                                c59138b.m185067c(abstractC59275jM185265g);
                                abstractC59275jM185265g = 0;
                            }
                            c59138b.m185067c(delegate);
                        }
                    }
                    delegate = delegate.getChild();
                    abstractC59275jM185265g = abstractC59275jM185265g;
                }
                if (i14 == 1) {
                }
            }
            abstractC59275jM185265g = C59269h.m185265g(c59138b);
        }
    }

    @Override // p226f1.InterfaceC26244f
    /* renamed from: a0 */
    public void mo77892a0(@NotNull C28691c c28691c, long j14, @NotNull Function1<? super InterfaceC26244f, Unit> function1) {
        this.canvasDrawScope.mo77892a0(c28691c, j14, function1);
    }

    @Override // p226f1.InterfaceC26244f
    /* renamed from: d */
    public long mo77893d() {
        return this.canvasDrawScope.mo77893d();
    }

    @Override // p226f1.InterfaceC26244f
    /* renamed from: e0 */
    public void mo77829e0(long color, long topLeft, long size, long cornerRadius, @NotNull AbstractC26245g style, float alpha, C3186j0 colorFilter, int blendMode) {
        this.canvasDrawScope.mo77829e0(color, topLeft, size, cornerRadius, style, alpha, colorFilter, blendMode);
    }

    @Override // p226f1.InterfaceC26244f
    /* renamed from: f0 */
    public void mo77830f0(@NotNull AbstractC3154b0 brush, long topLeft, long size, float alpha, @NotNull AbstractC26245g style, C3186j0 colorFilter, int blendMode) {
        this.canvasDrawScope.mo77830f0(brush, topLeft, size, alpha, style, colorFilter, blendMode);
    }

    @Override // p226f1.InterfaceC26244f
    /* renamed from: g0 */
    public void mo77831g0(long color, float radius, long center, float alpha, @NotNull AbstractC26245g style, C3186j0 colorFilter, int blendMode) {
        this.canvasDrawScope.mo77831g0(color, radius, center, alpha, style, colorFilter, blendMode);
    }

    @Override // p226f1.InterfaceC26244f
    /* renamed from: g1 */
    public void mo77832g1(long color, long topLeft, long size, float alpha, @NotNull AbstractC26245g style, C3186j0 colorFilter, int blendMode) {
        this.canvasDrawScope.mo77832g1(color, topLeft, size, alpha, style, colorFilter, blendMode);
    }

    @Override // p396l2.InterfaceC42755d
    public float getDensity() {
        return this.canvasDrawScope.getDensity();
    }

    @Override // p226f1.InterfaceC26244f
    @NotNull
    public EnumC42771t getLayoutDirection() {
        return this.canvasDrawScope.getLayoutDirection();
    }

    @Override // p226f1.InterfaceC26244f
    /* renamed from: h0 */
    public void mo77833h0(long color, long start, long end, float strokeWidth, int cap, InterfaceC3199m1 pathEffect, float alpha, C3186j0 colorFilter, int blendMode) {
        this.canvasDrawScope.mo77833h0(color, start, end, strokeWidth, cap, pathEffect, alpha, colorFilter, blendMode);
    }

    @Override // p226f1.InterfaceC26244f
    /* renamed from: j0 */
    public void mo77835j0(@NotNull InterfaceC3195l1 path, long color, float alpha, @NotNull AbstractC26245g style, C3186j0 colorFilter, int blendMode) {
        this.canvasDrawScope.mo77835j0(path, color, alpha, style, colorFilter, blendMode);
    }

    @Override // p396l2.InterfaceC42755d
    /* renamed from: n */
    public long mo6760n(long j14) {
        return this.canvasDrawScope.mo6760n(j14);
    }

    @Override // p396l2.InterfaceC42763l
    /* renamed from: o */
    public float mo6761o(long j14) {
        return this.canvasDrawScope.mo6761o(j14);
    }

    @Override // p396l2.InterfaceC42755d
    /* renamed from: q */
    public long mo6762q(float f14) {
        return this.canvasDrawScope.mo6762q(f14);
    }

    /* renamed from: r */
    public final void m185244r(@NotNull InterfaceC3162d0 canvas, long size, @NotNull AbstractC3386l coordinator, @NotNull InterfaceC59290o drawNode, C28691c layer) {
        InterfaceC59290o interfaceC59290o = this.drawNode;
        this.drawNode = drawNode;
        C26239a c26239a = this.canvasDrawScope;
        EnumC42771t layoutDirection = coordinator.getLayoutDirection();
        InterfaceC42755d density = c26239a.getDrawContext().getDensity();
        EnumC42771t layoutDirection2 = c26239a.getDrawContext().getLayoutDirection();
        InterfaceC3162d0 interfaceC3162d0Mo77857b = c26239a.getDrawContext().mo77857b();
        long jMo77859d = c26239a.getDrawContext().mo77859d();
        C28691c graphicsLayer = c26239a.getDrawContext().getGraphicsLayer();
        InterfaceC26242d drawContext = c26239a.getDrawContext();
        drawContext.mo77858c(coordinator);
        drawContext.mo77856a(layoutDirection);
        drawContext.mo77864i(canvas);
        drawContext.mo77860e(size);
        drawContext.mo77863h(layer);
        canvas.mo13211v();
        try {
            drawNode.draw(this);
            canvas.mo13207n();
            InterfaceC26242d drawContext2 = c26239a.getDrawContext();
            drawContext2.mo77858c(density);
            drawContext2.mo77856a(layoutDirection2);
            drawContext2.mo77864i(interfaceC3162d0Mo77857b);
            drawContext2.mo77860e(jMo77859d);
            drawContext2.mo77863h(graphicsLayer);
            this.drawNode = interfaceC59290o;
        } catch (Throwable th4) {
            canvas.mo13207n();
            InterfaceC26242d drawContext3 = c26239a.getDrawContext();
            drawContext3.mo77858c(density);
            drawContext3.mo77856a(layoutDirection2);
            drawContext3.mo77864i(interfaceC3162d0Mo77857b);
            drawContext3.mo77860e(jMo77859d);
            drawContext3.mo77863h(graphicsLayer);
            throw th4;
        }
    }

    @Override // p226f1.InterfaceC26244f
    @NotNull
    /* renamed from: t0 */
    public InterfaceC26242d getDrawContext() {
        return this.canvasDrawScope.getDrawContext();
    }

    @Override // p396l2.InterfaceC42763l
    /* renamed from: t1 */
    public float getFontScale() {
        return this.canvasDrawScope.getFontScale();
    }

    @Override // p226f1.InterfaceC26244f
    /* renamed from: u1 */
    public void mo77840u1(@NotNull AbstractC3154b0 brush, long topLeft, long size, long cornerRadius, float alpha, @NotNull AbstractC26245g style, C3186j0 colorFilter, int blendMode) {
        this.canvasDrawScope.mo77840u1(brush, topLeft, size, cornerRadius, alpha, style, colorFilter, blendMode);
    }

    /* renamed from: v */
    public final void m185245v(@NotNull InterfaceC59290o interfaceC59290o, @NotNull InterfaceC3162d0 interfaceC3162d0, C28691c c28691c) {
        AbstractC3386l abstractC3386lM185266h = C59269h.m185266h(interfaceC59290o, C59293p0.m185387a(4));
        abstractC3386lM185266h.getLayoutNode().m14268c0().m185244r(interfaceC3162d0, C42770s.m134855e(abstractC3386lM185266h.mo14052b()), abstractC3386lM185266h, interfaceC59290o, c28691c);
    }

    @Override // p226f1.InterfaceC26244f
    /* renamed from: v0 */
    public long mo77895v0() {
        return this.canvasDrawScope.mo77895v0();
    }

    @Override // p396l2.InterfaceC42755d
    /* renamed from: w */
    public float mo6764w(int i14) {
        return this.canvasDrawScope.mo6764w(i14);
    }

    @Override // p396l2.InterfaceC42755d
    /* renamed from: w1 */
    public float mo6765w1(float f14) {
        return this.canvasDrawScope.mo6765w1(f14);
    }

    @Override // p396l2.InterfaceC42755d
    /* renamed from: x */
    public float mo6766x(float f14) {
        return this.canvasDrawScope.mo6766x(f14);
    }

    @Override // p226f1.InterfaceC26244f
    /* renamed from: x0 */
    public void mo77842x0(@NotNull InterfaceC3155b1 image, long topLeft, float alpha, @NotNull AbstractC26245g style, C3186j0 colorFilter, int blendMode) {
        this.canvasDrawScope.mo77842x0(image, topLeft, alpha, style, colorFilter, blendMode);
    }

    @Override // p226f1.InterfaceC26244f
    /* renamed from: y1 */
    public void mo77843y1(@NotNull List<C21061g> points, int pointMode, long color, float strokeWidth, int cap, InterfaceC3199m1 pathEffect, float alpha, C3186j0 colorFilter, int blendMode) {
        this.canvasDrawScope.mo77843y1(points, pointMode, color, strokeWidth, cap, pathEffect, alpha, colorFilter, blendMode);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v5, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [androidx.compose.ui.Modifier$a] */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.lang.Object] */
    @Override // p226f1.InterfaceC26241c
    /* renamed from: z0 */
    public void mo77875z0() {
        InterfaceC3162d0 interfaceC3162d0Mo77857b = getDrawContext().mo77857b();
        InterfaceC59290o interfaceC59290o = this.drawNode;
        Intrinsics.m123812g(interfaceC59290o);
        AbstractC59275j abstractC59275jM185251b = C59258d0.m185251b(interfaceC59290o);
        if (abstractC59275jM185251b == 0) {
            AbstractC3386l abstractC3386lM185266h = C59269h.m185266h(interfaceC59290o, C59293p0.m185387a(4));
            if (abstractC3386lM185266h.mo14379K2() == interfaceC59290o.getNode()) {
                abstractC3386lM185266h = abstractC3386lM185266h.getWrapped();
                Intrinsics.m123812g(abstractC3386lM185266h);
            }
            abstractC3386lM185266h.mo14381g3(interfaceC3162d0Mo77857b, getDrawContext().getGraphicsLayer());
            return;
        }
        int iM185387a = C59293p0.m185387a(4);
        C59138b c59138b = null;
        while (abstractC59275jM185251b != 0) {
            if (abstractC59275jM185251b instanceof InterfaceC59290o) {
                m185245v((InterfaceC59290o) abstractC59275jM185251b, interfaceC3162d0Mo77857b, getDrawContext().getGraphicsLayer());
            } else if ((abstractC59275jM185251b.getKindSet() & iM185387a) != 0 && (abstractC59275jM185251b instanceof AbstractC59275j)) {
                Modifier.AbstractC3066a delegate = abstractC59275jM185251b.getDelegate();
                int i14 = 0;
                abstractC59275jM185251b = abstractC59275jM185251b;
                while (delegate != null) {
                    if ((delegate.getKindSet() & iM185387a) != 0) {
                        i14++;
                        if (i14 == 1) {
                            abstractC59275jM185251b = delegate;
                        } else {
                            if (c59138b == null) {
                                c59138b = new C59138b(new Modifier.AbstractC3066a[16], 0);
                            }
                            if (abstractC59275jM185251b != 0) {
                                c59138b.m185067c(abstractC59275jM185251b);
                                abstractC59275jM185251b = 0;
                            }
                            c59138b.m185067c(delegate);
                        }
                    }
                    delegate = delegate.getChild();
                    abstractC59275jM185251b = abstractC59275jM185251b;
                }
                if (i14 == 1) {
                }
            }
            abstractC59275jM185251b = C59269h.m185265g(c59138b);
        }
    }

    public /* synthetic */ C59255c0(C26239a c26239a, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? new C26239a() : c26239a);
    }
}
