package androidx.compose.foundation.text.modifiers;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.AbstractC3154b0;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.InterfaceC3162d0;
import androidx.compose.p019ui.graphics.InterfaceC3202n0;
import androidx.compose.p019ui.graphics.Shadow;
import androidx.compose.p019ui.layout.AbstractC3290a;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.C3293b;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.p019ui.layout.InterfaceC3338r;
import androidx.compose.p019ui.layout.InterfaceC3340s;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.deeplink.cars.CarResultsDeepLinkParserKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.HeadingElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.AbstractC7402n;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21063i;
import p165d1.C21064j;
import p165d1.C21068n;
import p195e0.C23737e;
import p195e0.C23739g;
import p195e0.C23742j;
import p226f1.AbstractC26245g;
import p226f1.C26248j;
import p226f1.InterfaceC26241c;
import p226f1.InterfaceC26244f;
import p307i2.C33520k;
import p307i2.C33529t;
import p396l2.C42753b;
import p396l2.C42769r;
import p396l2.InterfaceC42755d;
import p501p1.C59271h1;
import p501p1.C59292p;
import p501p1.C59312z;
import p501p1.InterfaceC59268g1;
import p501p1.InterfaceC59290o;
import p501p1.InterfaceC59308x;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p724x1.C81400d;
import p724x1.C81414k;
import p724x1.Placeholder;
import p724x1.TextLayoutResult;
import p724x1.TextStyle;

/* compiled from: TextAnnotatedStringNode.kt */
@Metadata(m122959d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002\u008a\u0001BÇ\u0001\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0013\u0012\u0016\b\u0002\u0010\u0019\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0018\u00010\u0016\u0012\u001e\b\u0002\u0010\u001b\u001a\u0018\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0016\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\u0016\b\u0002\u0010!\u001a\u0010\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\r\u0018\u00010\u000b¢\u0006\u0004\b\"\u0010#J\u0017\u0010'\u001a\u00020&2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\u0005H\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\rH\u0002¢\u0006\u0004\b,\u0010-J\u001f\u0010/\u001a\u00020\u00112\b\u0010.\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b1\u0010+JV\u00102\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00072\u0014\u0010\u0019\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0018\u00010\u00162\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fø\u0001\u0000¢\u0006\u0004\b2\u00103Ja\u00104\u001a\u00020\u00112\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b2\u001c\u0010\u001b\u001a\u0018\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0016\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0014\u0010!\u001a\u0010\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\r\u0018\u00010\u000b¢\u0006\u0004\b4\u00105J-\u0010:\u001a\u00020\r2\u0006\u00106\u001a\u00020\u00112\u0006\u00107\u001a\u00020\u00112\u0006\u00108\u001a\u00020\u00112\u0006\u00109\u001a\u00020\u0011¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\rH\u0000¢\u0006\u0004\b<\u0010-J\u0013\u0010>\u001a\u00020\r*\u00020=H\u0016¢\u0006\u0004\b>\u0010?J(\u0010G\u001a\u00020F2\u0006\u0010A\u001a\u00020@2\u0006\u0010C\u001a\u00020B2\u0006\u0010E\u001a\u00020Dø\u0001\u0000¢\u0006\u0004\bG\u0010HJ&\u0010J\u001a\u00020F*\u00020@2\u0006\u0010C\u001a\u00020B2\u0006\u0010E\u001a\u00020DH\u0016ø\u0001\u0000¢\u0006\u0004\bI\u0010HJ%\u0010O\u001a\u00020\u00132\u0006\u0010L\u001a\u00020K2\u0006\u0010C\u001a\u00020M2\u0006\u0010N\u001a\u00020\u0013¢\u0006\u0004\bO\u0010PJ#\u0010Q\u001a\u00020\u0013*\u00020K2\u0006\u0010C\u001a\u00020M2\u0006\u0010N\u001a\u00020\u0013H\u0016¢\u0006\u0004\bQ\u0010PJ%\u0010S\u001a\u00020\u00132\u0006\u0010L\u001a\u00020K2\u0006\u0010C\u001a\u00020M2\u0006\u0010R\u001a\u00020\u0013¢\u0006\u0004\bS\u0010PJ#\u0010T\u001a\u00020\u0013*\u00020K2\u0006\u0010C\u001a\u00020M2\u0006\u0010R\u001a\u00020\u0013H\u0016¢\u0006\u0004\bT\u0010PJ%\u0010U\u001a\u00020\u00132\u0006\u0010L\u001a\u00020K2\u0006\u0010C\u001a\u00020M2\u0006\u0010N\u001a\u00020\u0013¢\u0006\u0004\bU\u0010PJ#\u0010V\u001a\u00020\u0013*\u00020K2\u0006\u0010C\u001a\u00020M2\u0006\u0010N\u001a\u00020\u0013H\u0016¢\u0006\u0004\bV\u0010PJ%\u0010W\u001a\u00020\u00132\u0006\u0010L\u001a\u00020K2\u0006\u0010C\u001a\u00020M2\u0006\u0010R\u001a\u00020\u0013¢\u0006\u0004\bW\u0010PJ#\u0010X\u001a\u00020\u0013*\u00020K2\u0006\u0010C\u001a\u00020M2\u0006\u0010R\u001a\u00020\u0013H\u0016¢\u0006\u0004\bX\u0010PJ\u0015\u0010[\u001a\u00020\r2\u0006\u0010Z\u001a\u00020Y¢\u0006\u0004\b[\u0010\\J\u0013\u0010]\u001a\u00020\r*\u00020YH\u0016¢\u0006\u0004\b]\u0010\\R\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR$\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u001c\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\bf\u0010gR\u0016\u0010\u0012\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0016\u0010\u0014\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010gR\u0016\u0010\u0015\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010gR$\u0010\u0019\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010mR,\u0010\u001b\u001a\u0018\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0016\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010eR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010pR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010rR$\u0010!\u001a\u0010\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\r\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010eR*\u0010y\u001a\u0010\u0012\u0004\u0012\u00020u\u0012\u0004\u0012\u00020\u0013\u0018\u00010t8\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\bv\u0010w\u0012\u0004\bx\u0010-R\u0018\u0010|\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010{R*\u0010\u007f\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0}\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010eR+\u0010\u0086\u0001\u001a\u0004\u0018\u00010 8\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001\"\u0006\b\u0084\u0001\u0010\u0085\u0001R\u0017\u0010\u0089\u0001\u001a\u00020&8BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u008b\u0001"}, m122960d2 = {"Landroidx/compose/foundation/text/modifiers/b;", "Landroidx/compose/ui/Modifier$a;", "Lp1/x;", "Lp1/o;", "Lp1/g1;", "Lx1/d;", TextNodeElement.JSON_PROPERTY_TEXT, "Lx1/v0;", "style", "Lc2/n$b;", "fontFamilyResolver", "Lkotlin/Function1;", "Lx1/o0;", "", "onTextLayout", "Li2/t;", HeadingElement.JSON_PROPERTY_OVERFLOW, "", "softWrap", "", "maxLines", "minLines", "", "Lx1/d$c;", "Lx1/x;", "placeholders", "Ld1/i;", "onPlaceholderLayout", "Le0/g;", "selectionController", "Landroidx/compose/ui/graphics/n0;", "overrideColor", "Landroidx/compose/foundation/text/modifiers/b$a;", "onShowTranslation", "<init>", "(Lx1/d;Lx1/v0;Lc2/n$b;Lkotlin/jvm/functions/Function1;IZIILjava/util/List;Lkotlin/jvm/functions/Function1;Le0/g;Landroidx/compose/ui/graphics/n0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Ll2/d;", "density", "Le0/e;", "R1", "(Ll2/d;)Le0/e;", "updatedText", "Z1", "(Lx1/d;)Z", "T1", "()V", "color", "b2", "(Landroidx/compose/ui/graphics/n0;Lx1/v0;)Z", CarResultsDeepLinkParserKt.CARS_SEARCH_PARAMS_DROP_OFF_DATE_FORMAT_2, "c2", "(Lx1/v0;Ljava/util/List;IIZLc2/n$b;I)Z", "a2", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Le0/g;Lkotlin/jvm/functions/Function1;)Z", "drawChanged", "textChanged", "layoutChanged", "callbacksChanged", "O1", "(ZZZZ)V", "N1", "Lv1/w;", "applySemantics", "(Lv1/w;)V", "Landroidx/compose/ui/layout/m0;", "measureScope", "Landroidx/compose/ui/layout/j0;", "measurable", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", "W1", "(Landroidx/compose/ui/layout/m0;Landroidx/compose/ui/layout/j0;J)Landroidx/compose/ui/layout/l0;", "measure-3p2s80s", "measure", "Landroidx/compose/ui/layout/s;", "intrinsicMeasureScope", "Landroidx/compose/ui/layout/r;", OTUXParamsKeys.OT_UX_HEIGHT, "Y1", "(Landroidx/compose/ui/layout/s;Landroidx/compose/ui/layout/r;I)I", "minIntrinsicWidth", OTUXParamsKeys.OT_UX_WIDTH, "X1", "minIntrinsicHeight", "V1", "maxIntrinsicWidth", "U1", "maxIntrinsicHeight", "Lf1/c;", "contentDrawScope", "P1", "(Lf1/c;)V", "draw", "d", "Lx1/d;", "e", "Lx1/v0;", PhoneLaunchActivity.TAG, "Lc2/n$b;", "g", "Lkotlin/jvm/functions/Function1;", "h", "I", "i", "Z", "j", "k", "l", "Ljava/util/List;", "m", "n", "Le0/g;", "o", "Landroidx/compose/ui/graphics/n0;", "p", "", "Landroidx/compose/ui/layout/a;", "q", "Ljava/util/Map;", "getBaselineCache$annotations", "baselineCache", "r", "Le0/e;", "_layoutCache", "", "s", "semanticsTextLayoutResult", "t", "Landroidx/compose/foundation/text/modifiers/b$a;", "S1", "()Landroidx/compose/foundation/text/modifiers/b$a;", "setTextSubstitution$foundation_release", "(Landroidx/compose/foundation/text/modifiers/b$a;)V", "textSubstitution", "Q1", "()Le0/e;", "layoutCache", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.text.modifiers.b */
/* loaded from: classes.dex */
public final class C2577b extends Modifier.AbstractC3066a implements InterfaceC59308x, InterfaceC59290o, InterfaceC59268g1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public C81400d text;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public TextStyle style;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public AbstractC7402n.b fontFamilyResolver;

    /* renamed from: g, reason: from kotlin metadata */
    public Function1<? super TextLayoutResult, Unit> onTextLayout;

    /* renamed from: h, reason: from kotlin metadata */
    public int overflow;

    /* renamed from: i, reason: from kotlin metadata */
    public boolean softWrap;

    /* renamed from: j, reason: from kotlin metadata */
    public int maxLines;

    /* renamed from: k, reason: from kotlin metadata */
    public int minLines;

    /* renamed from: l, reason: from kotlin metadata */
    public List<C81400d.Range<Placeholder>> placeholders;

    /* renamed from: m, reason: from kotlin metadata */
    public Function1<? super List<C21063i>, Unit> onPlaceholderLayout;

    /* renamed from: n, reason: from kotlin metadata */
    public C23739g selectionController;

    /* renamed from: o, reason: from kotlin metadata */
    public InterfaceC3202n0 overrideColor;

    /* renamed from: p, reason: from kotlin metadata */
    public Function1<? super TextSubstitutionValue, Unit> onShowTranslation;

    /* renamed from: q, reason: from kotlin metadata */
    public Map<AbstractC3290a, Integer> baselineCache;

    /* renamed from: r, reason: from kotlin metadata */
    public C23737e _layoutCache;

    /* renamed from: s, reason: from kotlin metadata */
    public Function1<? super List<TextLayoutResult>, Boolean> semanticsTextLayoutResult;

    /* renamed from: t, reason: from kotlin metadata */
    public TextSubstitutionValue textSubstitution;

    /* compiled from: TextAnnotatedStringNode.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"", "Lx1/o0;", "textLayoutResult", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.modifiers.b$b */
    public static final class b extends Lambda implements Function1<List<TextLayoutResult>, Boolean> {
        public b() {
            super(1);
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x00b9  */
        @Override // kotlin.jvm.functions.Function1
        @org.jetbrains.annotations.NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Boolean invoke(@org.jetbrains.annotations.NotNull java.util.List<p724x1.TextLayoutResult> r38) {
            /*
                r37 = this;
                r0 = r37
                androidx.compose.foundation.text.modifiers.b r1 = androidx.compose.foundation.text.modifiers.C2577b.this
                e0.e r1 = androidx.compose.foundation.text.modifiers.C2577b.m9835H1(r1)
                x1.o0 r2 = r1.getLayoutCache()
                if (r2 == 0) goto Lb9
                x1.n0 r3 = new x1.n0
                x1.n0 r1 = r2.getLayoutInput()
                x1.d r4 = r1.getText()
                androidx.compose.foundation.text.modifiers.b r1 = androidx.compose.foundation.text.modifiers.C2577b.this
                x1.v0 r5 = androidx.compose.foundation.text.modifiers.C2577b.m9838K1(r1)
                androidx.compose.foundation.text.modifiers.b r0 = androidx.compose.foundation.text.modifiers.C2577b.this
                androidx.compose.ui.graphics.n0 r0 = androidx.compose.foundation.text.modifiers.C2577b.m9837J1(r0)
                if (r0 == 0) goto L2c
                long r0 = r0.mo10608a()
            L2a:
                r6 = r0
                goto L33
            L2c:
                androidx.compose.ui.graphics.Color$a r0 = androidx.compose.p019ui.graphics.Color.INSTANCE
                long r0 = r0.m13138h()
                goto L2a
            L33:
                r35 = 16777214(0xfffffe, float:2.3509884E-38)
                r36 = 0
                r8 = 0
                r10 = 0
                r11 = 0
                r12 = 0
                r13 = 0
                r14 = 0
                r15 = 0
                r17 = 0
                r18 = 0
                r19 = 0
                r20 = 0
                r22 = 0
                r23 = 0
                r24 = 0
                r25 = 0
                r26 = 0
                r27 = 0
                r29 = 0
                r30 = 0
                r31 = 0
                r32 = 0
                r33 = 0
                r34 = 0
                x1.v0 r5 = p724x1.TextStyle.m257794M(r5, r6, r8, r10, r11, r12, r13, r14, r15, r17, r18, r19, r20, r22, r23, r24, r25, r26, r27, r29, r30, r31, r32, r33, r34, r35, r36)
                x1.n0 r0 = r2.getLayoutInput()
                java.util.List r6 = r0.m257681g()
                x1.n0 r0 = r2.getLayoutInput()
                int r7 = r0.getMaxLines()
                x1.n0 r0 = r2.getLayoutInput()
                boolean r8 = r0.getSoftWrap()
                x1.n0 r0 = r2.getLayoutInput()
                int r9 = r0.getOverflow()
                x1.n0 r0 = r2.getLayoutInput()
                l2.d r10 = r0.getDensity()
                x1.n0 r0 = r2.getLayoutInput()
                l2.t r11 = r0.getLayoutDirection()
                x1.n0 r0 = r2.getLayoutInput()
                c2.n$b r12 = r0.getFontFamilyResolver()
                x1.n0 r0 = r2.getLayoutInput()
                long r13 = r0.getConstraints()
                r15 = 0
                r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r15)
                r6 = 2
                r7 = 0
                r4 = 0
                x1.o0 r0 = p724x1.TextLayoutResult.m257685b(r2, r3, r4, r6, r7)
                if (r0 == 0) goto Lb9
                r1 = r38
                r1.add(r0)
                goto Lba
            Lb9:
                r0 = 0
            Lba:
                if (r0 == 0) goto Lbe
                r0 = 1
                goto Lbf
            Lbe:
                r0 = 0
            Lbf:
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.modifiers.C2577b.b.invoke(java.util.List):java.lang.Boolean");
        }
    }

    /* compiled from: TextAnnotatedStringNode.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lx1/d;", "updatedText", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx1/d;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.modifiers.b$c */
    public static final class c extends Lambda implements Function1<C81400d, Boolean> {
        public c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@NotNull C81400d c81400d) {
            C2577b.this.m9853Z1(c81400d);
            C2577b.this.m9847T1();
            return Boolean.TRUE;
        }
    }

    /* compiled from: TextAnnotatedStringNode.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Z)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.modifiers.b$d */
    public static final class d extends Lambda implements Function1<Boolean, Boolean> {
        public d() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final Boolean m9867a(boolean z14) {
            if (C2577b.this.getTextSubstitution() == null) {
                return Boolean.FALSE;
            }
            Function1 function1 = C2577b.this.onShowTranslation;
            if (function1 != null) {
                TextSubstitutionValue textSubstitution = C2577b.this.getTextSubstitution();
                Intrinsics.m123812g(textSubstitution);
                function1.invoke(textSubstitution);
            }
            TextSubstitutionValue textSubstitution2 = C2577b.this.getTextSubstitution();
            if (textSubstitution2 != null) {
                textSubstitution2.m9863f(z14);
            }
            C2577b.this.m9847T1();
            return Boolean.TRUE;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(Boolean bool) {
            return m9867a(bool.booleanValue());
        }
    }

    /* compiled from: TextAnnotatedStringNode.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.modifiers.b$e */
    public static final class e extends Lambda implements Function0<Boolean> {
        public e() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Boolean invoke() {
            C2577b.this.m9841N1();
            C2577b.this.m9847T1();
            return Boolean.TRUE;
        }
    }

    /* compiled from: TextAnnotatedStringNode.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.modifiers.b$f */
    public static final class f extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC3298c1 f13138d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(AbstractC3298c1 abstractC3298c1) {
            super(1);
            this.f13138d = abstractC3298c1;
        }

        /* renamed from: a */
        public final void m9868a(@NotNull AbstractC3298c1.a aVar) {
            AbstractC3298c1.a.m14004i(aVar, this.f13138d, 0, 0, 0.0f, 4, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m9868a(aVar);
            return Unit.f159932a;
        }
    }

    public /* synthetic */ C2577b(C81400d c81400d, TextStyle textStyle, AbstractC7402n.b bVar, Function1 function1, int i14, boolean z14, int i15, int i16, List list, Function1 function12, C23739g c23739g, InterfaceC3202n0 interfaceC3202n0, Function1 function13, DefaultConstructorMarker defaultConstructorMarker) {
        this(c81400d, textStyle, bVar, function1, i14, z14, i15, i16, list, function12, c23739g, interfaceC3202n0, function13);
    }

    /* renamed from: N1 */
    public final void m9841N1() {
        this.textSubstitution = null;
    }

    /* renamed from: O1 */
    public final void m9842O1(boolean drawChanged, boolean textChanged, boolean layoutChanged, boolean callbacksChanged) {
        if (textChanged || layoutChanged || callbacksChanged) {
            m9844Q1().m69756n(this.text, this.style, this.fontFamilyResolver, this.overflow, this.softWrap, this.maxLines, this.minLines, this.placeholders);
        }
        if (getIsAttached()) {
            if (textChanged || (drawChanged && this.semanticsTextLayoutResult != null)) {
                C59271h1.m185274b(this);
            }
            if (textChanged || layoutChanged || callbacksChanged) {
                C59312z.m185495b(this);
                C59292p.m185386a(this);
            }
            if (drawChanged) {
                C59292p.m185386a(this);
            }
        }
    }

    /* renamed from: P1 */
    public final void m9843P1(@NotNull InterfaceC26241c contentDrawScope) {
        draw(contentDrawScope);
    }

    /* renamed from: Q1 */
    public final C23737e m9844Q1() {
        if (this._layoutCache == null) {
            this._layoutCache = new C23737e(this.text, this.style, this.fontFamilyResolver, this.overflow, this.softWrap, this.maxLines, this.minLines, this.placeholders, null);
        }
        C23737e c23737e = this._layoutCache;
        Intrinsics.m123812g(c23737e);
        return c23737e;
    }

    /* renamed from: R1 */
    public final C23737e m9845R1(InterfaceC42755d density) {
        C23737e layoutCache;
        TextSubstitutionValue textSubstitutionValue = this.textSubstitution;
        if (textSubstitutionValue != null && textSubstitutionValue.getIsShowingSubstitution() && (layoutCache = textSubstitutionValue.getLayoutCache()) != null) {
            layoutCache.m69753k(density);
            return layoutCache;
        }
        C23737e c23737eM9844Q1 = m9844Q1();
        c23737eM9844Q1.m69753k(density);
        return c23737eM9844Q1;
    }

    /* renamed from: S1, reason: from getter */
    public final TextSubstitutionValue getTextSubstitution() {
        return this.textSubstitution;
    }

    /* renamed from: T1 */
    public final void m9847T1() {
        C59271h1.m185274b(this);
        C59312z.m185495b(this);
        C59292p.m185386a(this);
    }

    /* renamed from: U1 */
    public final int m9848U1(@NotNull InterfaceC3340s intrinsicMeasureScope, @NotNull InterfaceC3338r measurable, int width) {
        return maxIntrinsicHeight(intrinsicMeasureScope, measurable, width);
    }

    /* renamed from: V1 */
    public final int m9849V1(@NotNull InterfaceC3340s intrinsicMeasureScope, @NotNull InterfaceC3338r measurable, int height) {
        return maxIntrinsicWidth(intrinsicMeasureScope, measurable, height);
    }

    @NotNull
    /* renamed from: W1 */
    public final InterfaceC3324l0 m9850W1(@NotNull InterfaceC3327m0 measureScope, @NotNull InterfaceC3318j0 measurable, long constraints) {
        return mo279706measure3p2s80s(measureScope, measurable, constraints);
    }

    /* renamed from: X1 */
    public final int m9851X1(@NotNull InterfaceC3340s intrinsicMeasureScope, @NotNull InterfaceC3338r measurable, int width) {
        return minIntrinsicHeight(intrinsicMeasureScope, measurable, width);
    }

    /* renamed from: Y1 */
    public final int m9852Y1(@NotNull InterfaceC3340s intrinsicMeasureScope, @NotNull InterfaceC3338r measurable, int height) {
        return minIntrinsicWidth(intrinsicMeasureScope, measurable, height);
    }

    /* renamed from: Z1 */
    public final boolean m9853Z1(C81400d updatedText) {
        Unit unit;
        TextSubstitutionValue textSubstitutionValue = this.textSubstitution;
        if (textSubstitutionValue == null) {
            TextSubstitutionValue textSubstitutionValue2 = new TextSubstitutionValue(this.text, updatedText, false, null, 12, null);
            C23737e c23737e = new C23737e(updatedText, this.style, this.fontFamilyResolver, this.overflow, this.softWrap, this.maxLines, this.minLines, this.placeholders, null);
            c23737e.m69753k(m9844Q1().getDensity());
            textSubstitutionValue2.m9862e(c23737e);
            this.textSubstitution = textSubstitutionValue2;
            return true;
        }
        if (Intrinsics.m123810e(updatedText, textSubstitutionValue.getSubstitution())) {
            return false;
        }
        textSubstitutionValue.m9864g(updatedText);
        C23737e layoutCache = textSubstitutionValue.getLayoutCache();
        if (layoutCache != null) {
            layoutCache.m69756n(updatedText, this.style, this.fontFamilyResolver, this.overflow, this.softWrap, this.maxLines, this.minLines, this.placeholders);
            unit = Unit.f159932a;
        } else {
            unit = null;
        }
        return unit != null;
    }

    /* renamed from: a2 */
    public final boolean m9854a2(Function1<? super TextLayoutResult, Unit> onTextLayout, Function1<? super List<C21063i>, Unit> onPlaceholderLayout, C23739g selectionController, Function1<? super TextSubstitutionValue, Unit> onShowTranslation) {
        boolean z14;
        if (this.onTextLayout != onTextLayout) {
            this.onTextLayout = onTextLayout;
            z14 = true;
        } else {
            z14 = false;
        }
        if (this.onPlaceholderLayout != onPlaceholderLayout) {
            this.onPlaceholderLayout = onPlaceholderLayout;
            z14 = true;
        }
        if (!Intrinsics.m123810e(this.selectionController, selectionController)) {
            this.selectionController = selectionController;
            z14 = true;
        }
        if (this.onShowTranslation == onShowTranslation) {
            return z14;
        }
        this.onShowTranslation = onShowTranslation;
        return true;
    }

    @Override // p501p1.InterfaceC59268g1
    public void applySemantics(@NotNull InterfaceC77038w interfaceC77038w) {
        Function1 bVar = this.semanticsTextLayoutResult;
        if (bVar == null) {
            bVar = new b();
            this.semanticsTextLayoutResult = bVar;
        }
        C77035t.m241670w0(interfaceC77038w, this.text);
        TextSubstitutionValue textSubstitutionValue = this.textSubstitution;
        if (textSubstitutionValue != null) {
            C77035t.m241592A0(interfaceC77038w, textSubstitutionValue.getSubstitution());
            C77035t.m241662s0(interfaceC77038w, textSubstitutionValue.getIsShowingSubstitution());
        }
        C77035t.m241594B0(interfaceC77038w, null, new c(), 1, null);
        C77035t.m241606H0(interfaceC77038w, null, new d(), 1, null);
        C77035t.m241631d(interfaceC77038w, null, new e(), 1, null);
        C77035t.m241665u(interfaceC77038w, null, bVar, 1, null);
    }

    /* renamed from: b2 */
    public final boolean m9855b2(InterfaceC3202n0 color, @NotNull TextStyle style) {
        boolean zM123810e = Intrinsics.m123810e(color, this.overrideColor);
        this.overrideColor = color;
        return (zM123810e && style.m257803G(this.style)) ? false : true;
    }

    /* renamed from: c2 */
    public final boolean m9856c2(@NotNull TextStyle style, List<C81400d.Range<Placeholder>> placeholders, int minLines, int maxLines, boolean softWrap, @NotNull AbstractC7402n.b fontFamilyResolver, int overflow) {
        boolean z14 = !this.style.m257804H(style);
        this.style = style;
        if (!Intrinsics.m123810e(this.placeholders, placeholders)) {
            this.placeholders = placeholders;
            z14 = true;
        }
        if (this.minLines != minLines) {
            this.minLines = minLines;
            z14 = true;
        }
        if (this.maxLines != maxLines) {
            this.maxLines = maxLines;
            z14 = true;
        }
        if (this.softWrap != softWrap) {
            this.softWrap = softWrap;
            z14 = true;
        }
        if (!Intrinsics.m123810e(this.fontFamilyResolver, fontFamilyResolver)) {
            this.fontFamilyResolver = fontFamilyResolver;
            z14 = true;
        }
        if (C33529t.m99599g(this.overflow, overflow)) {
            return z14;
        }
        this.overflow = overflow;
        return true;
    }

    /* renamed from: d2 */
    public final boolean m9857d2(@NotNull C81400d text) {
        boolean zM123810e = Intrinsics.m123810e(this.text.getCom.expediagroup.ui.platform.mojo.protocol.model.TextNodeElement.JSON_PROPERTY_TEXT java.lang.String(), text.getCom.expediagroup.ui.platform.mojo.protocol.model.TextNodeElement.JSON_PROPERTY_TEXT java.lang.String());
        boolean z14 = (zM123810e && Intrinsics.m123810e(this.text.m257429g(), text.m257429g()) && Intrinsics.m123810e(this.text.m257427e(), text.m257427e()) && this.text.m257436n(text)) ? false : true;
        if (z14) {
            this.text = text;
        }
        if (!zM123810e) {
            m9841N1();
        }
        return z14;
    }

    @Override // p501p1.InterfaceC59290o
    public void draw(@NotNull InterfaceC26241c interfaceC26241c) {
        if (!getIsAttached()) {
            return;
        }
        C23739g c23739g = this.selectionController;
        if (c23739g != null) {
            c23739g.m69774c(interfaceC26241c);
        }
        InterfaceC3162d0 interfaceC3162d0Mo77857b = interfaceC26241c.getDrawContext().mo77857b();
        TextLayoutResult textLayoutResultM69745c = m9845R1(interfaceC26241c).m69745c();
        C81414k multiParagraph = textLayoutResultM69745c.getMultiParagraph();
        boolean z14 = true;
        boolean z15 = textLayoutResultM69745c.m257698i() && !C33529t.m99599g(this.overflow, C33529t.INSTANCE.m99605c());
        if (z15) {
            C21063i c21063iM61944b = C21064j.m61944b(C21061g.INSTANCE.m61908c(), C21068n.m61976a(C42769r.m134846g(textLayoutResultM69745c.getSize()), C42769r.m134845f(textLayoutResultM69745c.getSize())));
            interfaceC3162d0Mo77857b.mo13211v();
            InterfaceC3162d0.m13261p(interfaceC3162d0Mo77857b, c21063iM61944b, 0, 2, null);
        }
        try {
            C33520k c33520kM257798B = this.style.m257798B();
            if (c33520kM257798B == null) {
                c33520kM257798B = C33520k.INSTANCE.m99540c();
            }
            C33520k c33520k = c33520kM257798B;
            Shadow shadowM257832x = this.style.m257832x();
            if (shadowM257832x == null) {
                shadowM257832x = Shadow.INSTANCE.m13271a();
            }
            Shadow shadow = shadowM257832x;
            AbstractC26245g abstractC26245gM257817i = this.style.m257817i();
            if (abstractC26245gM257817i == null) {
                abstractC26245gM257817i = C26248j.f95199a;
            }
            AbstractC26245g abstractC26245g = abstractC26245gM257817i;
            AbstractC3154b0 abstractC3154b0M257815g = this.style.m257815g();
            if (abstractC3154b0M257815g != null) {
                C81414k.m257617G(multiParagraph, interfaceC3162d0Mo77857b, abstractC3154b0M257815g, this.style.m257812d(), shadow, c33520k, abstractC26245g, 0, 64, null);
            } else {
                InterfaceC3202n0 interfaceC3202n0 = this.overrideColor;
                long jMo10608a = interfaceC3202n0 != null ? interfaceC3202n0.mo10608a() : Color.INSTANCE.m13138h();
                if (jMo10608a == 16) {
                    jMo10608a = this.style.m257816h() != 16 ? this.style.m257816h() : Color.INSTANCE.m13131a();
                }
                multiParagraph.m257621D(interfaceC3162d0Mo77857b, (32 & 2) != 0 ? Color.INSTANCE.m13138h() : jMo10608a, (32 & 4) != 0 ? null : shadow, (32 & 8) != 0 ? null : c33520k, (32 & 16) == 0 ? abstractC26245g : null, (32 & 32) != 0 ? InterfaceC26244f.INSTANCE.m77896a() : 0);
            }
            if (z15) {
                interfaceC3162d0Mo77857b.mo13207n();
            }
            TextSubstitutionValue textSubstitutionValue = this.textSubstitution;
            if (!((textSubstitutionValue == null || !textSubstitutionValue.getIsShowingSubstitution()) ? C23742j.m69791a(this.text) : false)) {
                List<C81400d.Range<Placeholder>> list = this.placeholders;
                if (list != null && !list.isEmpty()) {
                    z14 = false;
                }
                if (z14) {
                    return;
                }
            }
            interfaceC26241c.mo77875z0();
        } finally {
        }
    }

    @Override // p501p1.InterfaceC59308x
    public int maxIntrinsicHeight(@NotNull InterfaceC3340s interfaceC3340s, @NotNull InterfaceC3338r interfaceC3338r, int i14) {
        return m9845R1(interfaceC3340s).m69746d(i14, interfaceC3340s.getLayoutDirection());
    }

    @Override // p501p1.InterfaceC59308x
    public int maxIntrinsicWidth(@NotNull InterfaceC3340s interfaceC3340s, @NotNull InterfaceC3338r interfaceC3338r, int i14) {
        return m9845R1(interfaceC3340s).m69750h(interfaceC3340s.getLayoutDirection());
    }

    @Override // p501p1.InterfaceC59308x
    @NotNull
    /* renamed from: measure-3p2s80s */
    public InterfaceC3324l0 mo279706measure3p2s80s(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull InterfaceC3318j0 interfaceC3318j0, long j14) {
        C23737e c23737eM9845R1 = m9845R1(interfaceC3327m0);
        boolean zM69748f = c23737eM9845R1.m69748f(j14, interfaceC3327m0.getLayoutDirection());
        TextLayoutResult textLayoutResultM69745c = c23737eM9845R1.m69745c();
        textLayoutResultM69745c.getMultiParagraph().getIntrinsics().mo77984a();
        if (zM69748f) {
            C59312z.m185494a(this);
            Function1<? super TextLayoutResult, Unit> function1 = this.onTextLayout;
            if (function1 != null) {
                function1.invoke(textLayoutResultM69745c);
            }
            C23739g c23739g = this.selectionController;
            if (c23739g != null) {
                c23739g.m69777h(textLayoutResultM69745c);
            }
            Map<AbstractC3290a, Integer> linkedHashMap = this.baselineCache;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap<>(2);
            }
            linkedHashMap.put(C3293b.m13969a(), Integer.valueOf(Math.round(textLayoutResultM69745c.getFirstBaseline())));
            linkedHashMap.put(C3293b.m13970b(), Integer.valueOf(Math.round(textLayoutResultM69745c.getLastBaseline())));
            this.baselineCache = linkedHashMap;
        }
        Function1<? super List<C21063i>, Unit> function12 = this.onPlaceholderLayout;
        if (function12 != null) {
            function12.invoke(textLayoutResultM69745c.m257687A());
        }
        AbstractC3298c1 abstractC3298c1Mo14089Y0 = interfaceC3318j0.mo14089Y0(C42753b.INSTANCE.m134735b(C42769r.m134846g(textLayoutResultM69745c.getSize()), C42769r.m134846g(textLayoutResultM69745c.getSize()), C42769r.m134845f(textLayoutResultM69745c.getSize()), C42769r.m134845f(textLayoutResultM69745c.getSize())));
        int iM134846g = C42769r.m134846g(textLayoutResultM69745c.getSize());
        int iM134845f = C42769r.m134845f(textLayoutResultM69745c.getSize());
        Map<AbstractC3290a, Integer> map = this.baselineCache;
        Intrinsics.m123812g(map);
        return interfaceC3327m0.mo8221e1(iM134846g, iM134845f, map, new f(abstractC3298c1Mo14089Y0));
    }

    @Override // p501p1.InterfaceC59308x
    public int minIntrinsicHeight(@NotNull InterfaceC3340s interfaceC3340s, @NotNull InterfaceC3338r interfaceC3338r, int i14) {
        return m9845R1(interfaceC3340s).m69746d(i14, interfaceC3340s.getLayoutDirection());
    }

    @Override // p501p1.InterfaceC59308x
    public int minIntrinsicWidth(@NotNull InterfaceC3340s interfaceC3340s, @NotNull InterfaceC3338r interfaceC3338r, int i14) {
        return m9845R1(interfaceC3340s).m69751i(interfaceC3340s.getLayoutDirection());
    }

    public C2577b(C81400d c81400d, TextStyle textStyle, AbstractC7402n.b bVar, Function1<? super TextLayoutResult, Unit> function1, int i14, boolean z14, int i15, int i16, List<C81400d.Range<Placeholder>> list, Function1<? super List<C21063i>, Unit> function12, C23739g c23739g, InterfaceC3202n0 interfaceC3202n0, Function1<? super TextSubstitutionValue, Unit> function13) {
        this.text = c81400d;
        this.style = textStyle;
        this.fontFamilyResolver = bVar;
        this.onTextLayout = function1;
        this.overflow = i14;
        this.softWrap = z14;
        this.maxLines = i15;
        this.minLines = i16;
        this.placeholders = list;
        this.onPlaceholderLayout = function12;
        this.selectionController = c23739g;
        this.overrideColor = interfaceC3202n0;
        this.onShowTranslation = function13;
    }

    /* compiled from: TextAnnotatedStringNode.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010 \u001a\u0004\b\u0014\u0010!\"\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Landroidx/compose/foundation/text/modifiers/b$a;", "", "Lx1/d;", "original", "substitution", "", "isShowingSubstitution", "Le0/e;", "layoutCache", "<init>", "(Lx1/d;Lx1/d;ZLe0/e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lx1/d;", "b", "()Lx1/d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "(Lx1/d;)V", "Z", "d", "()Z", PhoneLaunchActivity.TAG, "(Z)V", "Le0/e;", "()Le0/e;", "e", "(Le0/e;)V", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.modifiers.b$a, reason: from toString */
    public static final /* data */ class TextSubstitutionValue {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final C81400d original;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public C81400d substitution;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public boolean isShowingSubstitution;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public C23737e layoutCache;

        public TextSubstitutionValue(@NotNull C81400d c81400d, @NotNull C81400d c81400d2, boolean z14, C23737e c23737e) {
            this.original = c81400d;
            this.substitution = c81400d2;
            this.isShowingSubstitution = z14;
            this.layoutCache = c23737e;
        }

        /* renamed from: a, reason: from getter */
        public final C23737e getLayoutCache() {
            return this.layoutCache;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final C81400d getOriginal() {
            return this.original;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final C81400d getSubstitution() {
            return this.substitution;
        }

        /* renamed from: d, reason: from getter */
        public final boolean getIsShowingSubstitution() {
            return this.isShowingSubstitution;
        }

        /* renamed from: e */
        public final void m9862e(C23737e c23737e) {
            this.layoutCache = c23737e;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TextSubstitutionValue)) {
                return false;
            }
            TextSubstitutionValue textSubstitutionValue = (TextSubstitutionValue) other;
            return Intrinsics.m123810e(this.original, textSubstitutionValue.original) && Intrinsics.m123810e(this.substitution, textSubstitutionValue.substitution) && this.isShowingSubstitution == textSubstitutionValue.isShowingSubstitution && Intrinsics.m123810e(this.layoutCache, textSubstitutionValue.layoutCache);
        }

        /* renamed from: f */
        public final void m9863f(boolean z14) {
            this.isShowingSubstitution = z14;
        }

        /* renamed from: g */
        public final void m9864g(@NotNull C81400d c81400d) {
            this.substitution = c81400d;
        }

        public int hashCode() {
            int iHashCode = ((((this.original.hashCode() * 31) + this.substitution.hashCode()) * 31) + Boolean.hashCode(this.isShowingSubstitution)) * 31;
            C23737e c23737e = this.layoutCache;
            return iHashCode + (c23737e == null ? 0 : c23737e.hashCode());
        }

        @NotNull
        public String toString() {
            return "TextSubstitutionValue(original=" + ((Object) this.original) + ", substitution=" + ((Object) this.substitution) + ", isShowingSubstitution=" + this.isShowingSubstitution + ", layoutCache=" + this.layoutCache + ')';
        }

        public /* synthetic */ TextSubstitutionValue(C81400d c81400d, C81400d c81400d2, boolean z14, C23737e c23737e, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(c81400d, c81400d2, (i14 & 4) != 0 ? false : z14, (i14 & 8) != 0 ? null : c23737e);
        }
    }
}
