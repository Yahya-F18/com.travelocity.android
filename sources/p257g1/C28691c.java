package p257g1;

import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.RectF;
import android.os.Build;
import androidx.compose.p019ui.graphics.AbstractC3179h1;
import androidx.compose.p019ui.graphics.AbstractC3223t1;
import androidx.compose.p019ui.graphics.C3157c;
import androidx.compose.p019ui.graphics.C3182i0;
import androidx.compose.p019ui.graphics.C3186j0;
import androidx.compose.p019ui.graphics.C3189k;
import androidx.compose.p019ui.graphics.C3193l;
import androidx.compose.p019ui.graphics.C3213q;
import androidx.compose.p019ui.graphics.C3237w;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.InterfaceC3162d0;
import androidx.compose.p019ui.graphics.InterfaceC3187j1;
import androidx.compose.p019ui.graphics.InterfaceC3195l1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21056b;
import p165d1.C21061g;
import p165d1.C21063i;
import p165d1.C21066l;
import p165d1.C21067m;
import p226f1.C26243e;
import p226f1.InterfaceC26242d;
import p226f1.InterfaceC26244f;
import p396l2.C42765n;
import p396l2.C42769r;
import p396l2.C42770s;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;

/* compiled from: AndroidGraphicsLayer.android.kt */
@Metadata(m122959d1 = {"\u0000Ì\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u0099\u00012\u00020\u0001:\u0001BB\u001b\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\"\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0018\u0010\u0010J\u000f\u0010\u0019\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0019\u0010\u0010J\u000f\u0010\u001a\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001a\u0010\u0010J\u000f\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001e\u0010\u0010J\u0019\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020!H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\fH\u0002¢\u0006\u0004\b&\u0010\u0010J\u000f\u0010'\u001a\u00020\fH\u0002¢\u0006\u0004\b'\u0010\u0010JA\u00100\u001a\u00020\f2\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*2\u0006\u0010\u000b\u001a\u00020\n2\u0017\u0010/\u001a\u0013\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\f0,¢\u0006\u0002\b.ø\u0001\u0000¢\u0006\u0004\b0\u00101J!\u00105\u001a\u00020\f2\u0006\u00103\u001a\u0002022\b\u00104\u001a\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\fH\u0000¢\u0006\u0004\b7\u0010\u0010J\u000f\u00108\u001a\u00020\fH\u0000¢\u0006\u0004\b8\u0010\u0010J\u0015\u00109\u001a\u00020\f2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b9\u0010:J.\u0010?\u001a\u00020\f2\b\b\u0002\u0010\t\u001a\u00020;2\b\b\u0002\u0010\u000b\u001a\u00020<2\b\b\u0002\u0010>\u001a\u00020=ø\u0001\u0000¢\u0006\u0004\b?\u0010@J$\u0010A\u001a\u00020\f2\b\b\u0002\u0010\t\u001a\u00020;2\b\b\u0002\u0010\u000b\u001a\u00020<ø\u0001\u0000¢\u0006\u0004\bA\u0010\u000eR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER\u0016\u0010)\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010+\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR'\u0010K\u001a\u0013\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\f0,¢\u0006\u0002\b.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010JR%\u0010L\u001a\u0013\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\f0,¢\u0006\u0002\b.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010JR\u0018\u0010N\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010MR\u0016\u0010Q\u001a\u00020O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010PR\u001c\u0010S\u001a\u00020;8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b5\u0010RR\u001c\u0010U\u001a\u00020<8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\bT\u0010RR\u0016\u0010W\u001a\u00020=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010\u000fR\u0018\u0010[\u001a\u0004\u0018\u00010X8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0018\u0010^\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0018\u0010`\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010]R\u0016\u0010b\u001a\u00020O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010PR\u0018\u0010f\u001a\u0004\u0018\u00010c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0016\u0010i\u001a\u00020g8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010'R\u0014\u0010m\u001a\u00020j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010lR$\u0010r\u001a\u00020O2\u0006\u0010n\u001a\u00020O8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bo\u0010P\u001a\u0004\bp\u0010qR0\u0010\t\u001a\u00020\b2\u0006\u0010s\u001a\u00020\b8\u0006@FX\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\bt\u0010R\u001a\u0004\bu\u0010v\"\u0004\bw\u0010xR0\u0010\u000b\u001a\u00020\n2\u0006\u0010s\u001a\u00020\n8\u0006@BX\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\by\u0010R\u001a\u0004\bz\u0010v\"\u0004\b{\u0010xR0\u0010~\u001a\u00020;2\u0006\u0010s\u001a\u00020;8\u0006@FX\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b|\u0010R\u001a\u0004\bd\u0010v\"\u0004\b}\u0010xR3\u0010\u0082\u0001\u001a\u00020O2\u0006\u0010s\u001a\u00020O8F@FX\u0086\u000e¢\u0006\u001a\n\u0004\bz\u0010P\u0012\u0005\b\u0081\u0001\u0010\u0010\u001a\u0004\bY\u0010q\"\u0005\b\u007f\u0010\u0080\u0001R\u001a\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bu\u0010\u0083\u0001R0\u0010\u0089\u0001\u001a\u00030\u0085\u00012\u0007\u0010s\u001a\u00030\u0085\u00018F@FX\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u000f\u001a\u0005\b_\u0010\u0086\u0001\"\u0006\b\u0087\u0001\u0010\u0088\u0001R'\u0010\u008c\u0001\u001a\u00020=2\u0006\u0010s\u001a\u00020=8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bT\u0010\u008a\u0001\"\u0005\bR\u0010\u008b\u0001R0\u0010\u008f\u0001\u001a\u00030\u008d\u00012\u0007\u0010s\u001a\u00030\u008d\u00018F@FX\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u000f\u001a\u0005\bV\u0010\u0086\u0001\"\u0006\b\u008e\u0001\u0010\u0088\u0001R.\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u0090\u00012\t\u0010s\u001a\u0005\u0018\u00010\u0090\u00018F@FX\u0086\u000e¢\u0006\u000f\u001a\u0005\b\\\u0010\u0091\u0001\"\u0006\b\u0092\u0001\u0010\u0093\u0001R(\u0010\u0096\u0001\u001a\u00020=2\u0006\u0010s\u001a\u00020=8F@FX\u0086\u000e¢\u0006\u000f\u001a\u0005\bt\u0010\u008a\u0001\"\u0006\b\u0095\u0001\u0010\u008b\u0001R(\u0010\u0098\u0001\u001a\u00020=2\u0006\u0010s\u001a\u00020=8F@FX\u0086\u000e¢\u0006\u000f\u001a\u0005\by\u0010\u008a\u0001\"\u0006\b\u0097\u0001\u0010\u008b\u0001R)\u0010\u009b\u0001\u001a\u00020=2\u0006\u0010s\u001a\u00020=8F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u0099\u0001\u0010\u008a\u0001\"\u0006\b\u009a\u0001\u0010\u008b\u0001R)\u0010\u009e\u0001\u001a\u00020=2\u0006\u0010s\u001a\u00020=8F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u009c\u0001\u0010\u008a\u0001\"\u0006\b\u009d\u0001\u0010\u008b\u0001R'\u0010\u009f\u0001\u001a\u00020=2\u0006\u0010s\u001a\u00020=8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b|\u0010\u008a\u0001\"\u0005\bP\u0010\u008b\u0001R(\u0010¡\u0001\u001a\u00020=2\u0006\u0010s\u001a\u00020=8F@FX\u0086\u000e¢\u0006\u000f\u001a\u0005\bh\u0010\u008a\u0001\"\u0006\b \u0001\u0010\u008b\u0001R(\u0010£\u0001\u001a\u00020=2\u0006\u0010s\u001a\u00020=8F@FX\u0086\u000e¢\u0006\u000f\u001a\u0005\bk\u0010\u008a\u0001\"\u0006\b¢\u0001\u0010\u008b\u0001R(\u0010¥\u0001\u001a\u00020=2\u0006\u0010s\u001a\u00020=8F@FX\u0086\u000e¢\u0006\u000f\u001a\u0005\bo\u0010\u008a\u0001\"\u0006\b¤\u0001\u0010\u008b\u0001R)\u0010¨\u0001\u001a\u00020=2\u0006\u0010s\u001a\u00020=8F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b¦\u0001\u0010\u008a\u0001\"\u0006\b§\u0001\u0010\u008b\u0001R/\u0010®\u0001\u001a\u0005\u0018\u00010©\u00012\t\u0010s\u001a\u0005\u0018\u00010©\u00018F@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\bª\u0001\u0010«\u0001\"\u0006\b¬\u0001\u0010\u00ad\u0001R\u0013\u0010°\u0001\u001a\u00020X8F¢\u0006\u0007\u001a\u0005\ba\u0010¯\u0001R/\u0010´\u0001\u001a\u00030±\u00012\u0007\u0010s\u001a\u00030±\u00018F@FX\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\u001a\u0005\b²\u0001\u0010v\"\u0005\b³\u0001\u0010xR/\u0010·\u0001\u001a\u00030±\u00012\u0007\u0010s\u001a\u00030±\u00018F@FX\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\u001a\u0005\bµ\u0001\u0010v\"\u0005\b¶\u0001\u0010x\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006¸\u0001"}, m122960d2 = {"Lg1/c;", "", "Lg1/d;", "impl", "Lg1/g;", "layerManager", "<init>", "(Lg1/d;Lg1/g;)V", "Ll2/n;", "topLeft", "Ll2/r;", "size", "", "Q", "(JJ)V", "F", "()V", "graphicsLayer", "d", "(Lg1/c;)V", "Landroid/graphics/Canvas;", "androidCanvas", "f0", "(Landroid/graphics/Canvas;)V", "G", "C", "D", "Landroid/graphics/RectF;", "B", "()Landroid/graphics/RectF;", "e", "Landroidx/compose/ui/graphics/l1;", "path", "Landroid/graphics/Outline;", "g0", "(Landroidx/compose/ui/graphics/l1;)Landroid/graphics/Outline;", "A", "()Landroid/graphics/Outline;", PhoneLaunchActivity.TAG, "I", "Ll2/d;", "density", "Ll2/t;", "layoutDirection", "Lkotlin/Function1;", "Lf1/f;", "Lkotlin/ExtensionFunctionType;", "block", "E", "(Ll2/d;Ll2/t;JLkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/graphics/d0;", "canvas", "parentLayer", "h", "(Landroidx/compose/ui/graphics/d0;Lg1/c;)V", "H", "g", "O", "(Landroidx/compose/ui/graphics/l1;)V", "Ld1/g;", "Ld1/m;", "", "cornerRadius", "W", "(JJF)V", "R", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lg1/d;", "getImpl$ui_graphics_release", "()Lg1/d;", "b", "Ll2/d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ll2/t;", "Lkotlin/jvm/functions/Function1;", "drawBlock", "clipDrawBlock", "Landroid/graphics/Outline;", "androidOutline", "", "Z", "outlineDirty", "J", "roundRectOutlineTopLeft", "i", "roundRectOutlineSize", "j", "roundRectCornerRadius", "Landroidx/compose/ui/graphics/h1;", "k", "Landroidx/compose/ui/graphics/h1;", "internalOutline", "l", "Landroidx/compose/ui/graphics/l1;", "outlinePath", "m", "roundRectClipPath", "n", "usePathForClip", "Landroidx/compose/ui/graphics/j1;", "o", "Landroidx/compose/ui/graphics/j1;", "softwareLayerPaint", "", "p", "parentLayerUsages", "Lg1/a;", "q", "Lg1/a;", "childDependenciesTracker", "<set-?>", "r", "z", "()Z", "isReleased", "value", "s", "w", "()J", "c0", "(J)V", "t", Defaults.ABLY_VERSION_PARAM, "a0", "u", "P", "pivotOffset", "M", "(Z)V", "getClip$annotations", "clip", "Landroid/graphics/RectF;", "pathBounds", "Lg1/b;", "()I", "N", "(I)V", "compositingStrategy", "()F", "(F)V", "alpha", "Landroidx/compose/ui/graphics/w;", "setBlendMode-s9anfk8", "blendMode", "Landroidx/compose/ui/graphics/j0;", "()Landroidx/compose/ui/graphics/j0;", "setColorFilter", "(Landroidx/compose/ui/graphics/j0;)V", "colorFilter", "X", "scaleX", "Y", "scaleY", "x", "d0", "translationX", "y", "e0", "translationY", "shadowElevation", "T", "rotationX", "U", "rotationY", "V", "rotationZ", "getCameraDistance", "L", "cameraDistance", "Landroidx/compose/ui/graphics/t1;", "getRenderEffect", "()Landroidx/compose/ui/graphics/t1;", "S", "(Landroidx/compose/ui/graphics/t1;)V", "renderEffect", "()Landroidx/compose/ui/graphics/h1;", "outline", "Landroidx/compose/ui/graphics/Color;", "getAmbientShadowColor-0d7_KjU", "K", "ambientShadowColor", "getSpotShadowColor-0d7_KjU", "b0", "spotShadowColor", "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: g1.c */
/* loaded from: classes.dex */
public final class C28691c {

    /* renamed from: y */
    @NotNull
    public static final InterfaceC28696h f106464y;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC28692d impl;

    /* renamed from: f, reason: from kotlin metadata */
    public Outline androidOutline;

    /* renamed from: h, reason: from kotlin metadata */
    public long roundRectOutlineTopLeft;

    /* renamed from: i, reason: from kotlin metadata */
    public long roundRectOutlineSize;

    /* renamed from: j, reason: from kotlin metadata */
    public float roundRectCornerRadius;

    /* renamed from: k, reason: from kotlin metadata */
    public AbstractC3179h1 internalOutline;

    /* renamed from: l, reason: from kotlin metadata */
    public InterfaceC3195l1 outlinePath;

    /* renamed from: m, reason: from kotlin metadata */
    public InterfaceC3195l1 roundRectClipPath;

    /* renamed from: n, reason: from kotlin metadata */
    public boolean usePathForClip;

    /* renamed from: o, reason: from kotlin metadata */
    public InterfaceC3187j1 softwareLayerPaint;

    /* renamed from: p, reason: from kotlin metadata */
    public int parentLayerUsages;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final C28689a childDependenciesTracker;

    /* renamed from: r, reason: from kotlin metadata */
    public boolean isReleased;

    /* renamed from: s, reason: from kotlin metadata */
    public long topLeft;

    /* renamed from: t, reason: from kotlin metadata */
    public long size;

    /* renamed from: u, reason: from kotlin metadata */
    public long pivotOffset;

    /* renamed from: v, reason: from kotlin metadata */
    public boolean clip;

    /* renamed from: w, reason: from kotlin metadata */
    public RectF pathBounds;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public InterfaceC42755d density = C26243e.m77876a();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public EnumC42771t layoutDirection = EnumC42771t.Ltr;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public Function1<? super InterfaceC26244f, Unit> drawBlock = c.f106489d;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Function1<InterfaceC26244f, Unit> clipDrawBlock = new b();

    /* renamed from: g, reason: from kotlin metadata */
    public boolean outlineDirty = true;

    /* compiled from: AndroidGraphicsLayer.android.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lf1/f;", "", "invoke", "(Lf1/f;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: g1.c$b */
    public static final class b extends Lambda implements Function1<InterfaceC26244f, Unit> {
        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC26244f interfaceC26244f) {
            invoke2(interfaceC26244f);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC26244f interfaceC26244f) {
            InterfaceC3195l1 interfaceC3195l1 = C28691c.this.outlinePath;
            if (!C28691c.this.usePathForClip || !C28691c.this.getClip() || interfaceC3195l1 == null) {
                C28691c.this.drawBlock.invoke(interfaceC26244f);
                return;
            }
            Function1 function1 = C28691c.this.drawBlock;
            int iM13369b = C3182i0.INSTANCE.m13369b();
            InterfaceC26242d drawContext = interfaceC26244f.getDrawContext();
            long jMo77859d = drawContext.mo77859d();
            drawContext.mo77857b().mo13211v();
            try {
                drawContext.getTransform().mo77870d(interfaceC3195l1, iM13369b);
                function1.invoke(interfaceC26244f);
            } finally {
                drawContext.mo77857b().mo13207n();
                drawContext.mo77860e(jMo77859d);
            }
        }
    }

    /* compiled from: AndroidGraphicsLayer.android.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lf1/f;", "", "invoke", "(Lf1/f;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: g1.c$c */
    public static final class c extends Lambda implements Function1<InterfaceC26244f, Unit> {

        /* renamed from: d */
        public static final c f106489d = new c();

        public c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC26244f interfaceC26244f) {
            invoke2(interfaceC26244f);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC26244f interfaceC26244f) {
        }
    }

    static {
        f106464y = C28695g.INSTANCE.m85571a() ? C28697i.f106525a : C28698j.f106526a;
    }

    public C28691c(@NotNull InterfaceC28692d interfaceC28692d, C28695g c28695g) {
        this.impl = interfaceC28692d;
        C21061g.Companion companion = C21061g.INSTANCE;
        this.roundRectOutlineTopLeft = companion.m61908c();
        this.roundRectOutlineSize = C21067m.INSTANCE.m61974a();
        this.childDependenciesTracker = new C28689a();
        interfaceC28692d.mo85555t(false);
        this.topLeft = C42765n.INSTANCE.m134818a();
        this.size = C42769r.INSTANCE.m134850a();
        this.pivotOffset = companion.m61907b();
    }

    /* renamed from: A */
    public final Outline m85466A() {
        Outline outline = this.androidOutline;
        if (outline != null) {
            return outline;
        }
        Outline outline2 = new Outline();
        this.androidOutline = outline2;
        return outline2;
    }

    /* renamed from: B */
    public final RectF m85467B() {
        RectF rectF = this.pathBounds;
        if (rectF != null) {
            return rectF;
        }
        RectF rectF2 = new RectF();
        this.pathBounds = rectF2;
        return rectF2;
    }

    /* renamed from: C */
    public final void m85468C() {
        this.parentLayerUsages++;
    }

    /* renamed from: D */
    public final void m85469D() {
        this.parentLayerUsages--;
        m85499f();
    }

    /* renamed from: E */
    public final void m85470E(@NotNull InterfaceC42755d density, @NotNull EnumC42771t layoutDirection, long size, @NotNull Function1<? super InterfaceC26244f, Unit> block) {
        m85492a0(size);
        this.density = density;
        this.layoutDirection = layoutDirection;
        this.drawBlock = block;
        this.impl.mo85533L(true);
        m85471F();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x008f  */
    /* renamed from: F */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m85471F() {
        /*
            r14 = this;
            g1.a r0 = r14.childDependenciesTracker
            g1.c r1 = p257g1.C28689a.m85447b(r0)
            p257g1.C28689a.m85452g(r0, r1)
            androidx.collection.o0 r1 = p257g1.C28689a.m85446a(r0)
            if (r1 == 0) goto L28
            boolean r2 = r1.m6298e()
            if (r2 == 0) goto L28
            androidx.collection.o0 r2 = p257g1.C28689a.m85448c(r0)
            if (r2 != 0) goto L22
            androidx.collection.o0 r2 = androidx.collection.C1792z0.m6303a()
            p257g1.C28689a.m85451f(r0, r2)
        L22:
            r2.m6186i(r1)
            r1.m6190m()
        L28:
            r1 = 1
            p257g1.C28689a.m85453h(r0, r1)
            g1.d r1 = r14.impl
            l2.d r2 = r14.density
            l2.t r3 = r14.layoutDirection
            kotlin.jvm.functions.Function1<f1.f, kotlin.Unit> r4 = r14.clipDrawBlock
            r1.mo85551p(r2, r3, r14, r4)
            r14 = 0
            p257g1.C28689a.m85453h(r0, r14)
            g1.c r1 = p257g1.C28689a.m85449d(r0)
            if (r1 == 0) goto L44
            r1.m85469D()
        L44:
            androidx.collection.o0 r0 = p257g1.C28689a.m85448c(r0)
            if (r0 == 0) goto L97
            boolean r1 = r0.m6298e()
            if (r1 == 0) goto L97
            java.lang.Object[] r1 = r0.elements
            long[] r2 = r0.metadata
            int r3 = r2.length
            int r3 = r3 + (-2)
            if (r3 < 0) goto L94
            r4 = r14
        L5a:
            r5 = r2[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L8f
            int r7 = r4 - r3
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r14
        L74:
            if (r9 >= r7) goto L8d
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.32E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L89
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r1[r10]
            g1.c r10 = (p257g1.C28691c) r10
            r10.m85469D()
        L89:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L74
        L8d:
            if (r7 != r8) goto L94
        L8f:
            if (r4 == r3) goto L94
            int r4 = r4 + 1
            goto L5a
        L94:
            r0.m6190m()
        L97:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p257g1.C28691c.m85471F():void");
    }

    /* renamed from: G */
    public final void m85472G() {
        if (this.impl.mo85539d()) {
            return;
        }
        try {
            m85471F();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: H */
    public final void m85473H() {
        if (this.isReleased) {
            return;
        }
        this.isReleased = true;
        m85499f();
    }

    /* renamed from: I */
    public final void m85474I() {
        this.internalOutline = null;
        this.outlinePath = null;
        this.roundRectOutlineSize = C21067m.INSTANCE.m61974a();
        this.roundRectOutlineTopLeft = C21061g.INSTANCE.m61908c();
        this.roundRectCornerRadius = 0.0f;
        this.outlineDirty = true;
        this.usePathForClip = false;
    }

    /* renamed from: J */
    public final void m85475J(float f14) {
        if (this.impl.getAlpha() == f14) {
            return;
        }
        this.impl.mo85538c(f14);
    }

    /* renamed from: K */
    public final void m85476K(long j14) {
        if (Color.m13122p(j14, this.impl.getAmbientShadowColor())) {
            return;
        }
        this.impl.mo85526E(j14);
    }

    /* renamed from: L */
    public final void m85477L(float f14) {
        if (this.impl.getCameraDistance() == f14) {
            return;
        }
        this.impl.mo85541f(f14);
    }

    /* renamed from: M */
    public final void m85478M(boolean z14) {
        if (this.clip != z14) {
            this.clip = z14;
            this.outlineDirty = true;
            m85497e();
        }
    }

    /* renamed from: N */
    public final void m85479N(int i14) {
        if (C28690b.m85459e(this.impl.getCompositingStrategy(), i14)) {
            return;
        }
        this.impl.mo85535N(i14);
    }

    /* renamed from: O */
    public final void m85480O(@NotNull InterfaceC3195l1 path) {
        m85474I();
        this.outlinePath = path;
        m85497e();
    }

    /* renamed from: P */
    public final void m85481P(long j14) {
        if (C21061g.m61893j(this.pivotOffset, j14)) {
            return;
        }
        this.pivotOffset = j14;
        this.impl.mo85534M(j14);
    }

    /* renamed from: Q */
    public final void m85482Q(long topLeft, long size) {
        this.impl.mo85528G(C42765n.m134810j(topLeft), C42765n.m134811k(topLeft), size);
    }

    /* renamed from: R */
    public final void m85483R(long topLeft, long size) {
        m85488W(topLeft, size, 0.0f);
    }

    /* renamed from: S */
    public final void m85484S(AbstractC3223t1 abstractC3223t1) {
        if (Intrinsics.m123810e(this.impl.getRenderEffect(), abstractC3223t1)) {
            return;
        }
        this.impl.mo85546k(abstractC3223t1);
    }

    /* renamed from: T */
    public final void m85485T(float f14) {
        if (this.impl.getRotationX() == f14) {
            return;
        }
        this.impl.mo85542g(f14);
    }

    /* renamed from: U */
    public final void m85486U(float f14) {
        if (this.impl.getRotationY() == f14) {
            return;
        }
        this.impl.mo85543h(f14);
    }

    /* renamed from: V */
    public final void m85487V(float f14) {
        if (this.impl.getRotationZ() == f14) {
            return;
        }
        this.impl.mo85544i(f14);
    }

    /* renamed from: W */
    public final void m85488W(long topLeft, long size, float cornerRadius) {
        if (C21061g.m61893j(this.roundRectOutlineTopLeft, topLeft) && C21067m.m61965f(this.roundRectOutlineSize, size) && this.roundRectCornerRadius == cornerRadius && this.outlinePath == null) {
            return;
        }
        m85474I();
        this.roundRectOutlineTopLeft = topLeft;
        this.roundRectOutlineSize = size;
        this.roundRectCornerRadius = cornerRadius;
        m85497e();
    }

    /* renamed from: X */
    public final void m85489X(float f14) {
        if (this.impl.getScaleX() == f14) {
            return;
        }
        this.impl.mo85545j(f14);
    }

    /* renamed from: Y */
    public final void m85490Y(float f14) {
        if (this.impl.getScaleY() == f14) {
            return;
        }
        this.impl.mo85547l(f14);
    }

    /* renamed from: Z */
    public final void m85491Z(float f14) {
        if (this.impl.getShadowElevation() == f14) {
            return;
        }
        this.impl.mo85556u(f14);
        this.outlineDirty = true;
        m85497e();
    }

    /* renamed from: a0 */
    public final void m85492a0(long j14) {
        if (C42769r.m134844e(this.size, j14)) {
            return;
        }
        this.size = j14;
        m85482Q(this.topLeft, j14);
        if (this.roundRectOutlineSize == 9205357640488583168L) {
            this.outlineDirty = true;
            m85497e();
        }
    }

    /* renamed from: b0 */
    public final void m85493b0(long j14) {
        if (Color.m13122p(j14, this.impl.getSpotShadowColor())) {
            return;
        }
        this.impl.mo85527F(j14);
    }

    /* renamed from: c0 */
    public final void m85494c0(long j14) {
        if (C42765n.m134809i(this.topLeft, j14)) {
            return;
        }
        this.topLeft = j14;
        m85482Q(j14, this.size);
    }

    /* renamed from: d */
    public final void m85495d(C28691c graphicsLayer) {
        if (this.childDependenciesTracker.m85454i(graphicsLayer)) {
            graphicsLayer.m85468C();
        }
    }

    /* renamed from: d0 */
    public final void m85496d0(float f14) {
        if (this.impl.getTranslationX() == f14) {
            return;
        }
        this.impl.mo85548m(f14);
    }

    /* renamed from: e */
    public final void m85497e() {
        if (this.outlineDirty) {
            Outline outline = null;
            if (this.clip || m85516u() > 0.0f) {
                InterfaceC3195l1 interfaceC3195l1 = this.outlinePath;
                if (interfaceC3195l1 != null) {
                    RectF rectFM85467B = m85467B();
                    if (!(interfaceC3195l1 instanceof C3193l)) {
                        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
                    }
                    ((C3193l) interfaceC3195l1).getInternalPath().computeBounds(rectFM85467B, false);
                    Outline outlineM85502g0 = m85502g0(interfaceC3195l1);
                    if (outlineM85502g0 != null) {
                        outlineM85502g0.setAlpha(m85504i());
                        outline = outlineM85502g0;
                    }
                    this.impl.mo85558w(outline, C42770s.m134851a(Math.round(rectFM85467B.width()), Math.round(rectFM85467B.height())));
                    if (this.usePathForClip && this.clip) {
                        this.impl.mo85555t(false);
                        this.impl.mo85550o();
                    } else {
                        this.impl.mo85555t(this.clip);
                    }
                } else {
                    this.impl.mo85555t(this.clip);
                    C21067m.INSTANCE.m61975b();
                    Outline outlineM85466A = m85466A();
                    long jM134855e = C42770s.m134855e(this.size);
                    long j14 = this.roundRectOutlineTopLeft;
                    long j15 = this.roundRectOutlineSize;
                    long j16 = j15 == 9205357640488583168L ? jM134855e : j15;
                    outlineM85466A.setRoundRect(Math.round(C21061g.m61896m(j14)), Math.round(C21061g.m61897n(j14)), Math.round(C21061g.m61896m(j14) + C21067m.m61968i(j16)), Math.round(C21061g.m61897n(j14) + C21067m.m61966g(j16)), this.roundRectCornerRadius);
                    outlineM85466A.setAlpha(m85504i());
                    this.impl.mo85558w(outlineM85466A, C42770s.m134853c(j16));
                }
            } else {
                this.impl.mo85555t(false);
                this.impl.mo85558w(null, C42769r.INSTANCE.m134850a());
            }
        }
        this.outlineDirty = false;
    }

    /* renamed from: e0 */
    public final void m85498e0(float f14) {
        if (this.impl.getTranslationY() == f14) {
            return;
        }
        this.impl.mo85540e(f14);
    }

    /* renamed from: f */
    public final void m85499f() {
        if (this.isReleased && this.parentLayerUsages == 0) {
            m85501g();
        }
    }

    /* renamed from: f0 */
    public final void m85500f0(Canvas androidCanvas) {
        Canvas canvas;
        float fM134810j = C42765n.m134810j(this.topLeft);
        float fM134811k = C42765n.m134811k(this.topLeft);
        float fM134810j2 = C42765n.m134810j(this.topLeft) + C42769r.m134846g(this.size);
        float fM134811k2 = C42765n.m134811k(this.topLeft) + C42769r.m134845f(this.size);
        float fM85504i = m85504i();
        C3186j0 c3186j0M85507l = m85507l();
        int iM85505j = m85505j();
        if (fM85504i < 1.0f || !C3237w.m13694E(iM85505j, C3237w.INSTANCE.m13724B()) || c3186j0M85507l != null || C28690b.m85459e(m85508m(), C28690b.INSTANCE.m85462c())) {
            InterfaceC3187j1 interfaceC3187j1M13418a = this.softwareLayerPaint;
            if (interfaceC3187j1M13418a == null) {
                interfaceC3187j1M13418a = C3189k.m13418a();
                this.softwareLayerPaint = interfaceC3187j1M13418a;
            }
            interfaceC3187j1M13418a.mo13399c(fM85504i);
            interfaceC3187j1M13418a.mo13391B(iM85505j);
            interfaceC3187j1M13418a.mo13395F(c3186j0M85507l);
            canvas = androidCanvas;
            canvas.saveLayer(fM134810j, fM134811k, fM134810j2, fM134811k2, interfaceC3187j1M13418a.getInternalPaint());
        } else {
            androidCanvas.save();
            canvas = androidCanvas;
        }
        canvas.translate(fM134810j, fM134811k);
        canvas.concat(this.impl.mo85557v());
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0055  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m85501g() {
        /*
            r15 = this;
            g1.a r0 = r15.childDependenciesTracker
            g1.c r1 = p257g1.C28689a.m85447b(r0)
            if (r1 == 0) goto Lf
            r1.m85469D()
            r1 = 0
            p257g1.C28689a.m85450e(r0, r1)
        Lf:
            androidx.collection.o0 r0 = p257g1.C28689a.m85446a(r0)
            if (r0 == 0) goto L5d
            java.lang.Object[] r1 = r0.elements
            long[] r2 = r0.metadata
            int r3 = r2.length
            int r3 = r3 + (-2)
            if (r3 < 0) goto L5a
            r4 = 0
            r5 = r4
        L20:
            r6 = r2[r5]
            long r8 = ~r6
            r10 = 7
            long r8 = r8 << r10
            long r8 = r8 & r6
            r10 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r8 = r8 & r10
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 == 0) goto L55
            int r8 = r5 - r3
            int r8 = ~r8
            int r8 = r8 >>> 31
            r9 = 8
            int r8 = 8 - r8
            r10 = r4
        L3a:
            if (r10 >= r8) goto L53
            r11 = 255(0xff, double:1.26E-321)
            long r11 = r11 & r6
            r13 = 128(0x80, double:6.32E-322)
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 >= 0) goto L4f
            int r11 = r5 << 3
            int r11 = r11 + r10
            r11 = r1[r11]
            g1.c r11 = (p257g1.C28691c) r11
            r11.m85469D()
        L4f:
            long r6 = r6 >> r9
            int r10 = r10 + 1
            goto L3a
        L53:
            if (r8 != r9) goto L5a
        L55:
            if (r5 == r3) goto L5a
            int r5 = r5 + 1
            goto L20
        L5a:
            r0.m6190m()
        L5d:
            g1.d r15 = r15.impl
            r15.mo85550o()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p257g1.C28691c.m85501g():void");
    }

    /* renamed from: g0 */
    public final Outline m85502g0(InterfaceC3195l1 path) {
        int i14 = Build.VERSION.SDK_INT;
        Outline outlineM85466A = m85466A();
        if (i14 >= 30) {
            C28700l.f106527a.m85573a(outlineM85466A, path);
        } else {
            if (!(path instanceof C3193l)) {
                throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
            }
            outlineM85466A.setConvexPath(((C3193l) path).getInternalPath());
        }
        this.usePathForClip = !outlineM85466A.canClip();
        this.outlinePath = path;
        return outlineM85466A;
    }

    /* renamed from: h */
    public final void m85503h(@NotNull InterfaceC3162d0 canvas, C28691c parentLayer) {
        if (this.isReleased) {
            return;
        }
        m85497e();
        m85472G();
        boolean z14 = m85516u() > 0.0f;
        if (z14) {
            canvas.mo13208q();
        }
        Canvas canvasM13233d = C3157c.m13233d(canvas);
        boolean zIsHardwareAccelerated = canvasM13233d.isHardwareAccelerated();
        if (!zIsHardwareAccelerated) {
            canvasM13233d.save();
            m85500f0(canvasM13233d);
        }
        boolean z15 = !zIsHardwareAccelerated && this.clip;
        if (z15) {
            canvas.mo13211v();
            AbstractC3179h1 abstractC3179h1M85509n = m85509n();
            if (abstractC3179h1M85509n instanceof AbstractC3179h1.b) {
                InterfaceC3162d0.m13261p(canvas, abstractC3179h1M85509n.getRect(), 0, 2, null);
            } else if (abstractC3179h1M85509n instanceof AbstractC3179h1.c) {
                InterfaceC3195l1 interfaceC3195l1M13537a = this.roundRectClipPath;
                if (interfaceC3195l1M13537a != null) {
                    interfaceC3195l1M13537a.rewind();
                } else {
                    interfaceC3195l1M13537a = C3213q.m13537a();
                    this.roundRectClipPath = interfaceC3195l1M13537a;
                }
                InterfaceC3195l1.m13487r(interfaceC3195l1M13537a, ((AbstractC3179h1.c) abstractC3179h1M85509n).getRoundRect(), null, 2, null);
                InterfaceC3162d0.m13260o(canvas, interfaceC3195l1M13537a, 0, 2, null);
            } else if (abstractC3179h1M85509n instanceof AbstractC3179h1.a) {
                InterfaceC3162d0.m13260o(canvas, ((AbstractC3179h1.a) abstractC3179h1M85509n).getPath(), 0, 2, null);
            }
        }
        if (parentLayer != null) {
            parentLayer.m85495d(this);
        }
        this.impl.mo85522A(canvas);
        if (z15) {
            canvas.mo13207n();
        }
        if (z14) {
            canvas.mo13203i();
        }
        if (zIsHardwareAccelerated) {
            return;
        }
        canvasM13233d.restore();
    }

    /* renamed from: i */
    public final float m85504i() {
        return this.impl.getAlpha();
    }

    /* renamed from: j */
    public final int m85505j() {
        return this.impl.getBlendMode();
    }

    /* renamed from: k, reason: from getter */
    public final boolean getClip() {
        return this.clip;
    }

    /* renamed from: l */
    public final C3186j0 m85507l() {
        return this.impl.getColorFilter();
    }

    /* renamed from: m */
    public final int m85508m() {
        return this.impl.getCompositingStrategy();
    }

    @NotNull
    /* renamed from: n */
    public final AbstractC3179h1 m85509n() {
        AbstractC3179h1 abstractC3179h1 = this.internalOutline;
        InterfaceC3195l1 interfaceC3195l1 = this.outlinePath;
        if (abstractC3179h1 != null) {
            return abstractC3179h1;
        }
        if (interfaceC3195l1 != null) {
            AbstractC3179h1.a aVar = new AbstractC3179h1.a(interfaceC3195l1);
            this.internalOutline = aVar;
            return aVar;
        }
        long jM134855e = C42770s.m134855e(this.size);
        long j14 = this.roundRectOutlineTopLeft;
        long j15 = this.roundRectOutlineSize;
        if (j15 != 9205357640488583168L) {
            jM134855e = j15;
        }
        float fM61896m = C21061g.m61896m(j14);
        float fM61897n = C21061g.m61897n(j14);
        float fM61968i = fM61896m + C21067m.m61968i(jM134855e);
        float fM61966g = fM61897n + C21067m.m61966g(jM134855e);
        float f14 = this.roundRectCornerRadius;
        AbstractC3179h1 cVar = f14 > 0.0f ? new AbstractC3179h1.c(C21066l.m61957c(fM61896m, fM61897n, fM61968i, fM61966g, C21056b.m61869b(f14, 0.0f, 2, null))) : new AbstractC3179h1.b(new C21063i(fM61896m, fM61897n, fM61968i, fM61966g));
        this.internalOutline = cVar;
        return cVar;
    }

    /* renamed from: o, reason: from getter */
    public final long getPivotOffset() {
        return this.pivotOffset;
    }

    /* renamed from: p */
    public final float m85511p() {
        return this.impl.getRotationX();
    }

    /* renamed from: q */
    public final float m85512q() {
        return this.impl.getRotationY();
    }

    /* renamed from: r */
    public final float m85513r() {
        return this.impl.getRotationZ();
    }

    /* renamed from: s */
    public final float m85514s() {
        return this.impl.getScaleX();
    }

    /* renamed from: t */
    public final float m85515t() {
        return this.impl.getScaleY();
    }

    /* renamed from: u */
    public final float m85516u() {
        return this.impl.getShadowElevation();
    }

    /* renamed from: v, reason: from getter */
    public final long getSize() {
        return this.size;
    }

    /* renamed from: w, reason: from getter */
    public final long getTopLeft() {
        return this.topLeft;
    }

    /* renamed from: x */
    public final float m85519x() {
        return this.impl.getTranslationX();
    }

    /* renamed from: y */
    public final float m85520y() {
        return this.impl.getTranslationY();
    }

    /* renamed from: z, reason: from getter */
    public final boolean getIsReleased() {
        return this.isReleased;
    }
}
