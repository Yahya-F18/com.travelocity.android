package p195e0;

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
import com.expedia.bookings.utils.Constants;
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
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p226f1.AbstractC26245g;
import p226f1.C26248j;
import p226f1.InterfaceC26241c;
import p307i2.C33514e;
import p307i2.C33515f;
import p307i2.C33519j;
import p307i2.C33520k;
import p307i2.C33521l;
import p307i2.C33529t;
import p396l2.C42753b;
import p396l2.C42769r;
import p396l2.C42773v;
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
import p724x1.InterfaceC81424p;
import p724x1.TextLayoutResult;
import p724x1.TextStyle;

/* compiled from: TextStringSimpleNode.kt */
@Metadata(m122959d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001iBS\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\r2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00122\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u001c\u0010\u001dJ@\u0010\u001e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ%\u0010#\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\r2\u0006\u0010!\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\r¢\u0006\u0004\b#\u0010$J\u0013\u0010&\u001a\u00020\u0016*\u00020%H\u0016¢\u0006\u0004\b&\u0010'J&\u00100\u001a\u00020-*\u00020(2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+H\u0016ø\u0001\u0000¢\u0006\u0004\b.\u0010/J#\u00104\u001a\u00020\u000f*\u0002012\u0006\u0010*\u001a\u0002022\u0006\u00103\u001a\u00020\u000fH\u0016¢\u0006\u0004\b4\u00105J#\u00107\u001a\u00020\u000f*\u0002012\u0006\u0010*\u001a\u0002022\u0006\u00106\u001a\u00020\u000fH\u0016¢\u0006\u0004\b7\u00105J#\u00108\u001a\u00020\u000f*\u0002012\u0006\u0010*\u001a\u0002022\u0006\u00103\u001a\u00020\u000fH\u0016¢\u0006\u0004\b8\u00105J#\u00109\u001a\u00020\u000f*\u0002012\u0006\u0010*\u001a\u0002022\u0006\u00106\u001a\u00020\u000fH\u0016¢\u0006\u0004\b9\u00105J\u0013\u0010;\u001a\u00020\u0016*\u00020:H\u0016¢\u0006\u0004\b;\u0010<J\u0017\u0010@\u001a\u00020?2\u0006\u0010>\u001a\u00020=H\u0002¢\u0006\u0004\b@\u0010AJ\u0017\u0010C\u001a\u00020\r2\u0006\u0010B\u001a\u00020\u0005H\u0002¢\u0006\u0004\bC\u0010\u001dJ\u000f\u0010D\u001a\u00020\u0016H\u0002¢\u0006\u0004\bD\u0010\u0018R\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u001c\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\bK\u0010LR\u0016\u0010\u000e\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010LR\u0016\u0010\u0011\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010LR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR*\u0010X\u001a\u0010\u0012\u0004\u0012\u00020T\u0012\u0004\u0012\u00020\u000f\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\bU\u0010V\u0012\u0004\bW\u0010\u0018R\u0018\u0010[\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR*\u0010a\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020^0]\u0012\u0004\u0012\u00020\r\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0018\u0010e\u001a\u0004\u0018\u00010b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0014\u0010h\u001a\u00020?8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bf\u0010g\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006j"}, m122960d2 = {"Le0/k;", "Landroidx/compose/ui/Modifier$a;", "Lp1/x;", "Lp1/o;", "Lp1/g1;", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lx1/v0;", "style", "Lc2/n$b;", "fontFamilyResolver", "Li2/t;", HeadingElement.JSON_PROPERTY_OVERFLOW, "", "softWrap", "", "maxLines", "minLines", "Landroidx/compose/ui/graphics/n0;", "overrideColor", "<init>", "(Ljava/lang/String;Lx1/v0;Lc2/n$b;IZIILandroidx/compose/ui/graphics/n0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "S1", "()V", "color", "U1", "(Landroidx/compose/ui/graphics/n0;Lx1/v0;)Z", "W1", "(Ljava/lang/String;)Z", "V1", "(Lx1/v0;IIZLc2/n$b;I)Z", "drawChanged", "textChanged", "layoutChanged", "P1", "(ZZZ)V", "Lv1/w;", "applySemantics", "(Lv1/w;)V", "Landroidx/compose/ui/layout/m0;", "Landroidx/compose/ui/layout/j0;", "measurable", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m0;Landroidx/compose/ui/layout/j0;J)Landroidx/compose/ui/layout/l0;", "measure", "Landroidx/compose/ui/layout/s;", "Landroidx/compose/ui/layout/r;", OTUXParamsKeys.OT_UX_HEIGHT, "minIntrinsicWidth", "(Landroidx/compose/ui/layout/s;Landroidx/compose/ui/layout/r;I)I", OTUXParamsKeys.OT_UX_WIDTH, "minIntrinsicHeight", "maxIntrinsicWidth", "maxIntrinsicHeight", "Lf1/c;", "draw", "(Lf1/c;)V", "Ll2/d;", "density", "Le0/f;", "R1", "(Ll2/d;)Le0/f;", "updatedText", "T1", "O1", "d", "Ljava/lang/String;", "e", "Lx1/v0;", PhoneLaunchActivity.TAG, "Lc2/n$b;", "g", "I", "h", "Z", "i", "j", "k", "Landroidx/compose/ui/graphics/n0;", "", "Landroidx/compose/ui/layout/a;", "l", "Ljava/util/Map;", "getBaselineCache$annotations", "baselineCache", "m", "Le0/f;", "_layoutCache", "Lkotlin/Function1;", "", "Lx1/o0;", "n", "Lkotlin/jvm/functions/Function1;", "semanticsTextLayoutResult", "Le0/k$a;", "o", "Le0/k$a;", "textSubstitution", "Q1", "()Le0/f;", "layoutCache", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: e0.k */
/* loaded from: classes.dex */
public final class C23743k extends Modifier.AbstractC3066a implements InterfaceC59308x, InterfaceC59290o, InterfaceC59268g1 {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public String text;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public TextStyle style;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public AbstractC7402n.b fontFamilyResolver;

    /* renamed from: g, reason: from kotlin metadata */
    public int overflow;

    /* renamed from: h, reason: from kotlin metadata */
    public boolean softWrap;

    /* renamed from: i, reason: from kotlin metadata */
    public int maxLines;

    /* renamed from: j, reason: from kotlin metadata */
    public int minLines;

    /* renamed from: k, reason: from kotlin metadata */
    public InterfaceC3202n0 overrideColor;

    /* renamed from: l, reason: from kotlin metadata */
    public Map<AbstractC3290a, Integer> baselineCache;

    /* renamed from: m, reason: from kotlin metadata */
    public C23738f _layoutCache;

    /* renamed from: n, reason: from kotlin metadata */
    public Function1<? super List<TextLayoutResult>, Boolean> semanticsTextLayoutResult;

    /* renamed from: o, reason: from kotlin metadata */
    public TextSubstitution textSubstitution;

    /* compiled from: TextStringSimpleNode.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"", "Lx1/o0;", "textLayoutResult", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: e0.k$b */
    public static final class b extends Lambda implements Function1<List<TextLayoutResult>, Boolean> {
        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@NotNull List<TextLayoutResult> list) {
            C23738f c23738fM69802Q1 = C23743k.this.m69802Q1();
            TextStyle textStyle = C23743k.this.style;
            InterfaceC3202n0 interfaceC3202n0 = C23743k.this.overrideColor;
            TextLayoutResult textLayoutResultM69771o = c23738fM69802Q1.m69771o(textStyle.m257808L((16609105 & 1) != 0 ? Color.INSTANCE.m13138h() : interfaceC3202n0 != null ? interfaceC3202n0.mo10608a() : Color.INSTANCE.m13138h(), (16609105 & 2) != 0 ? C42773v.INSTANCE.m134870a() : 0L, (16609105 & 4) != 0 ? null : null, (16609105 & 8) != 0 ? null : null, (16609105 & 16) != 0 ? null : null, (16609105 & 32) != 0 ? null : null, (16609105 & 64) != 0 ? null : null, (16609105 & 128) != 0 ? C42773v.INSTANCE.m134870a() : 0L, (16609105 & 256) != 0 ? null : null, (16609105 & 512) != 0 ? null : null, (16609105 & 1024) != 0 ? null : null, (16609105 & 2048) != 0 ? Color.INSTANCE.m13138h() : 0L, (16609105 & 4096) != 0 ? null : null, (16609105 & Segment.SIZE) != 0 ? null : null, (16609105 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? null : null, (16609105 & 32768) != 0 ? C33519j.INSTANCE.m99531g() : 0, (16609105 & 65536) != 0 ? C33521l.INSTANCE.m99560f() : 0, (16609105 & 131072) != 0 ? C42773v.INSTANCE.m134870a() : 0L, (16609105 & 262144) != 0 ? null : null, (16609105 & 524288) != 0 ? null : null, (16609105 & Constants.DEFAULT_MAX_CACHE_SIZE) != 0 ? C33515f.INSTANCE.m99452b() : 0, (16609105 & 2097152) != 0 ? C33514e.INSTANCE.m99438c() : 0, (16609105 & 4194304) != 0 ? null : null, (16609105 & 8388608) != 0 ? null : null));
            if (textLayoutResultM69771o != null) {
                list.add(textLayoutResultM69771o);
            } else {
                textLayoutResultM69771o = null;
            }
            return Boolean.valueOf(textLayoutResultM69771o != null);
        }
    }

    /* compiled from: TextStringSimpleNode.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lx1/d;", "updatedText", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx1/d;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: e0.k$c */
    public static final class c extends Lambda implements Function1<C81400d, Boolean> {
        public c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@NotNull C81400d c81400d) {
            C23743k.this.m69804T1(c81400d.getCom.expediagroup.ui.platform.mojo.protocol.model.TextNodeElement.JSON_PROPERTY_TEXT java.lang.String());
            C23743k.this.m69799S1();
            return Boolean.TRUE;
        }
    }

    /* compiled from: TextStringSimpleNode.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Z)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: e0.k$d */
    public static final class d extends Lambda implements Function1<Boolean, Boolean> {
        public d() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final Boolean m69816a(boolean z14) {
            if (C23743k.this.textSubstitution == null) {
                return Boolean.FALSE;
            }
            TextSubstitution textSubstitution = C23743k.this.textSubstitution;
            if (textSubstitution != null) {
                textSubstitution.m69812e(z14);
            }
            C23743k.this.m69799S1();
            return Boolean.TRUE;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(Boolean bool) {
            return m69816a(bool.booleanValue());
        }
    }

    /* compiled from: TextStringSimpleNode.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: e0.k$e */
    public static final class e extends Lambda implements Function0<Boolean> {
        public e() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Boolean invoke() {
            C23743k.this.m69800O1();
            C23743k.this.m69799S1();
            return Boolean.TRUE;
        }
    }

    /* compiled from: TextStringSimpleNode.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: e0.k$f */
    public static final class f extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC3298c1 f83236d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(AbstractC3298c1 abstractC3298c1) {
            super(1);
            this.f83236d = abstractC3298c1;
        }

        /* renamed from: a */
        public final void m69817a(@NotNull AbstractC3298c1.a aVar) {
            AbstractC3298c1.a.m14004i(aVar, this.f83236d, 0, 0, 0.0f, 4, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m69817a(aVar);
            return Unit.f159932a;
        }
    }

    public /* synthetic */ C23743k(String str, TextStyle textStyle, AbstractC7402n.b bVar, int i14, boolean z14, int i15, int i16, InterfaceC3202n0 interfaceC3202n0, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, textStyle, bVar, i14, z14, i15, i16, interfaceC3202n0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: S1 */
    public final void m69799S1() {
        C59271h1.m185274b(this);
        C59312z.m185495b(this);
        C59292p.m185386a(this);
    }

    /* renamed from: O1 */
    public final void m69800O1() {
        this.textSubstitution = null;
    }

    /* renamed from: P1 */
    public final void m69801P1(boolean drawChanged, boolean textChanged, boolean layoutChanged) {
        if (textChanged || layoutChanged) {
            m69802Q1().m69772p(this.text, this.style, this.fontFamilyResolver, this.overflow, this.softWrap, this.maxLines, this.minLines);
        }
        if (getIsAttached()) {
            if (textChanged || (drawChanged && this.semanticsTextLayoutResult != null)) {
                C59271h1.m185274b(this);
            }
            if (textChanged || layoutChanged) {
                C59312z.m185495b(this);
                C59292p.m185386a(this);
            }
            if (drawChanged) {
                C59292p.m185386a(this);
            }
        }
    }

    /* renamed from: Q1 */
    public final C23738f m69802Q1() {
        if (this._layoutCache == null) {
            this._layoutCache = new C23738f(this.text, this.style, this.fontFamilyResolver, this.overflow, this.softWrap, this.maxLines, this.minLines, null);
        }
        C23738f c23738f = this._layoutCache;
        Intrinsics.m123812g(c23738f);
        return c23738f;
    }

    /* renamed from: R1 */
    public final C23738f m69803R1(InterfaceC42755d density) {
        C23738f layoutCache;
        TextSubstitution textSubstitution = this.textSubstitution;
        if (textSubstitution != null && textSubstitution.getIsShowingSubstitution() && (layoutCache = textSubstitution.getLayoutCache()) != null) {
            layoutCache.m69769m(density);
            return layoutCache;
        }
        C23738f c23738fM69802Q1 = m69802Q1();
        c23738fM69802Q1.m69769m(density);
        return c23738fM69802Q1;
    }

    /* renamed from: T1 */
    public final boolean m69804T1(String updatedText) {
        Unit unit;
        TextSubstitution textSubstitution = this.textSubstitution;
        if (textSubstitution == null) {
            TextSubstitution textSubstitution2 = new TextSubstitution(this.text, updatedText, false, null, 12, null);
            C23738f c23738f = new C23738f(updatedText, this.style, this.fontFamilyResolver, this.overflow, this.softWrap, this.maxLines, this.minLines, null);
            c23738f.m69769m(m69802Q1().getDensity());
            textSubstitution2.m69811d(c23738f);
            this.textSubstitution = textSubstitution2;
            return true;
        }
        if (Intrinsics.m123810e(updatedText, textSubstitution.getSubstitution())) {
            return false;
        }
        textSubstitution.m69813f(updatedText);
        C23738f layoutCache = textSubstitution.getLayoutCache();
        if (layoutCache != null) {
            layoutCache.m69772p(updatedText, this.style, this.fontFamilyResolver, this.overflow, this.softWrap, this.maxLines, this.minLines);
            unit = Unit.f159932a;
        } else {
            unit = null;
        }
        return unit != null;
    }

    /* renamed from: U1 */
    public final boolean m69805U1(InterfaceC3202n0 color, @NotNull TextStyle style) {
        boolean zM123810e = Intrinsics.m123810e(color, this.overrideColor);
        this.overrideColor = color;
        return (zM123810e && style.m257803G(this.style)) ? false : true;
    }

    /* renamed from: V1 */
    public final boolean m69806V1(@NotNull TextStyle style, int minLines, int maxLines, boolean softWrap, @NotNull AbstractC7402n.b fontFamilyResolver, int overflow) {
        boolean z14 = !this.style.m257804H(style);
        this.style = style;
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

    /* renamed from: W1 */
    public final boolean m69807W1(@NotNull String text) {
        if (Intrinsics.m123810e(this.text, text)) {
            return false;
        }
        this.text = text;
        m69800O1();
        return true;
    }

    @Override // p501p1.InterfaceC59268g1
    public void applySemantics(@NotNull InterfaceC77038w interfaceC77038w) {
        Function1 bVar = this.semanticsTextLayoutResult;
        if (bVar == null) {
            bVar = new b();
            this.semanticsTextLayoutResult = bVar;
        }
        C77035t.m241670w0(interfaceC77038w, new C81400d(this.text, null, null, 6, null));
        TextSubstitution textSubstitution = this.textSubstitution;
        if (textSubstitution != null) {
            C77035t.m241662s0(interfaceC77038w, textSubstitution.getIsShowingSubstitution());
            C77035t.m241592A0(interfaceC77038w, new C81400d(textSubstitution.getSubstitution(), null, null, 6, null));
        }
        C77035t.m241594B0(interfaceC77038w, null, new c(), 1, null);
        C77035t.m241606H0(interfaceC77038w, null, new d(), 1, null);
        C77035t.m241631d(interfaceC77038w, null, new e(), 1, null);
        C77035t.m241665u(interfaceC77038w, null, bVar, 1, null);
    }

    @Override // p501p1.InterfaceC59290o
    public void draw(@NotNull InterfaceC26241c interfaceC26241c) {
        if (!getIsAttached()) {
            return;
        }
        C23738f c23738fM69803R1 = m69803R1(interfaceC26241c);
        InterfaceC81424p paragraph = c23738fM69803R1.getParagraph();
        if (paragraph == null) {
            throw new IllegalArgumentException(("no paragraph (layoutCache=" + this._layoutCache + ", textSubstitution=" + this.textSubstitution + ')').toString());
        }
        InterfaceC3162d0 interfaceC3162d0Mo77857b = interfaceC26241c.getDrawContext().mo77857b();
        boolean didOverflow = c23738fM69803R1.getDidOverflow();
        if (didOverflow) {
            float fM134846g = C42769r.m134846g(c23738fM69803R1.getLayoutSize());
            float fM134845f = C42769r.m134845f(c23738fM69803R1.getLayoutSize());
            interfaceC3162d0Mo77857b.mo13211v();
            InterfaceC3162d0.m13262s(interfaceC3162d0Mo77857b, 0.0f, 0.0f, fM134846g, fM134845f, 0, 16, null);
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
                InterfaceC81424p.m257715o(paragraph, interfaceC3162d0Mo77857b, abstractC3154b0M257815g, this.style.m257812d(), shadow, c33520k, abstractC26245g, 0, 64, null);
            } else {
                InterfaceC3202n0 interfaceC3202n0 = this.overrideColor;
                long jMo10608a = interfaceC3202n0 != null ? interfaceC3202n0.mo10608a() : Color.INSTANCE.m13138h();
                if (jMo10608a == 16) {
                    jMo10608a = this.style.m257816h() != 16 ? this.style.m257816h() : Color.INSTANCE.m13131a();
                }
                InterfaceC81424p.m257716r(paragraph, interfaceC3162d0Mo77857b, jMo10608a, shadow, c33520k, abstractC26245g, 0, 32, null);
            }
            if (didOverflow) {
                interfaceC3162d0Mo77857b.mo13207n();
            }
        } finally {
        }
    }

    @Override // p501p1.InterfaceC59308x
    public int maxIntrinsicHeight(@NotNull InterfaceC3340s interfaceC3340s, @NotNull InterfaceC3338r interfaceC3338r, int i14) {
        return m69803R1(interfaceC3340s).m69762f(i14, interfaceC3340s.getLayoutDirection());
    }

    @Override // p501p1.InterfaceC59308x
    public int maxIntrinsicWidth(@NotNull InterfaceC3340s interfaceC3340s, @NotNull InterfaceC3338r interfaceC3338r, int i14) {
        return m69803R1(interfaceC3340s).m69766j(interfaceC3340s.getLayoutDirection());
    }

    @Override // p501p1.InterfaceC59308x
    @NotNull
    /* renamed from: measure-3p2s80s */
    public InterfaceC3324l0 mo279706measure3p2s80s(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull InterfaceC3318j0 interfaceC3318j0, long j14) {
        C23738f c23738fM69803R1 = m69803R1(interfaceC3327m0);
        boolean zM69764h = c23738fM69803R1.m69764h(j14, interfaceC3327m0.getLayoutDirection());
        c23738fM69803R1.m69760d();
        InterfaceC81424p paragraph = c23738fM69803R1.getParagraph();
        Intrinsics.m123812g(paragraph);
        long layoutSize = c23738fM69803R1.getLayoutSize();
        if (zM69764h) {
            C59312z.m185494a(this);
            Map<AbstractC3290a, Integer> linkedHashMap = this.baselineCache;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap<>(2);
            }
            linkedHashMap.put(C3293b.m13969a(), Integer.valueOf(Math.round(paragraph.mo257380i())));
            linkedHashMap.put(C3293b.m13970b(), Integer.valueOf(Math.round(paragraph.mo257362A())));
            this.baselineCache = linkedHashMap;
        }
        AbstractC3298c1 abstractC3298c1Mo14089Y0 = interfaceC3318j0.mo14089Y0(C42753b.INSTANCE.m134735b(C42769r.m134846g(layoutSize), C42769r.m134846g(layoutSize), C42769r.m134845f(layoutSize), C42769r.m134845f(layoutSize)));
        int iM134846g = C42769r.m134846g(layoutSize);
        int iM134845f = C42769r.m134845f(layoutSize);
        Map<AbstractC3290a, Integer> map = this.baselineCache;
        Intrinsics.m123812g(map);
        return interfaceC3327m0.mo8221e1(iM134846g, iM134845f, map, new f(abstractC3298c1Mo14089Y0));
    }

    @Override // p501p1.InterfaceC59308x
    public int minIntrinsicHeight(@NotNull InterfaceC3340s interfaceC3340s, @NotNull InterfaceC3338r interfaceC3338r, int i14) {
        return m69803R1(interfaceC3340s).m69762f(i14, interfaceC3340s.getLayoutDirection());
    }

    @Override // p501p1.InterfaceC59308x
    public int minIntrinsicWidth(@NotNull InterfaceC3340s interfaceC3340s, @NotNull InterfaceC3338r interfaceC3338r, int i14) {
        return m69803R1(interfaceC3340s).m69767k(interfaceC3340s.getLayoutDirection());
    }

    public C23743k(String str, TextStyle textStyle, AbstractC7402n.b bVar, int i14, boolean z14, int i15, int i16, InterfaceC3202n0 interfaceC3202n0) {
        this.text = str;
        this.style = textStyle;
        this.fontFamilyResolver = bVar;
        this.overflow = i14;
        this.softWrap = z14;
        this.maxLines = i15;
        this.minLines = i16;
        this.overrideColor = interfaceC3202n0;
    }

    /* compiled from: TextStringSimpleNode.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\fR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u0013\u0010 \"\u0004\b\u001e\u0010!¨\u0006\""}, m122960d2 = {"Le0/k$a;", "", "", "original", "substitution", "", "isShowingSubstitution", "Le0/f;", "layoutCache", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLe0/f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getOriginal", "b", PhoneLaunchActivity.TAG, "(Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "()Z", "e", "(Z)V", "d", "Le0/f;", "()Le0/f;", "(Le0/f;)V", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: e0.k$a, reason: from toString */
    public static final /* data */ class TextSubstitution {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String original;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public String substitution;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public boolean isShowingSubstitution;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public C23738f layoutCache;

        public TextSubstitution(@NotNull String str, @NotNull String str2, boolean z14, C23738f c23738f) {
            this.original = str;
            this.substitution = str2;
            this.isShowingSubstitution = z14;
            this.layoutCache = c23738f;
        }

        /* renamed from: a, reason: from getter */
        public final C23738f getLayoutCache() {
            return this.layoutCache;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getSubstitution() {
            return this.substitution;
        }

        /* renamed from: c, reason: from getter */
        public final boolean getIsShowingSubstitution() {
            return this.isShowingSubstitution;
        }

        /* renamed from: d */
        public final void m69811d(C23738f c23738f) {
            this.layoutCache = c23738f;
        }

        /* renamed from: e */
        public final void m69812e(boolean z14) {
            this.isShowingSubstitution = z14;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TextSubstitution)) {
                return false;
            }
            TextSubstitution textSubstitution = (TextSubstitution) other;
            return Intrinsics.m123810e(this.original, textSubstitution.original) && Intrinsics.m123810e(this.substitution, textSubstitution.substitution) && this.isShowingSubstitution == textSubstitution.isShowingSubstitution && Intrinsics.m123810e(this.layoutCache, textSubstitution.layoutCache);
        }

        /* renamed from: f */
        public final void m69813f(@NotNull String str) {
            this.substitution = str;
        }

        public int hashCode() {
            int iHashCode = ((((this.original.hashCode() * 31) + this.substitution.hashCode()) * 31) + Boolean.hashCode(this.isShowingSubstitution)) * 31;
            C23738f c23738f = this.layoutCache;
            return iHashCode + (c23738f == null ? 0 : c23738f.hashCode());
        }

        @NotNull
        public String toString() {
            return "TextSubstitution(layoutCache=" + this.layoutCache + ", isShowingSubstitution=" + this.isShowingSubstitution + ')';
        }

        public /* synthetic */ TextSubstitution(String str, String str2, boolean z14, C23738f c23738f, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i14 & 4) != 0 ? false : z14, (i14 & 8) != 0 ? null : c23738f);
        }
    }
}
