package p659v1;

import androidx.compose.p019ui.semantics.ScrollAxisRange;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p003a1.C0102k;
import p003a1.C0103l;
import p166d2.C21173r;
import p689w1.EnumC78664a;
import p724x1.C81400d;
import p724x1.C81433t0;

/* compiled from: SemanticsProperties.kt */
@Metadata(m122959d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R#\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\b\u001a\u0004\b\r\u0010\nR\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\b\u001a\u0004\b\u0010\u0010\nR\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\b\u001a\u0004\b\u0013\u0010\nR\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\b\u001a\u0004\b\u0017\u0010\nR\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00190\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\b\u001a\u0004\b\u001b\u0010\nR\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\b\u001a\u0004\b\u0007\u0010\nR\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048\u0006¢\u0006\f\n\u0004\b \u0010\b\u001a\u0004\b!\u0010\nR\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\b\u001a\u0004\b\u0016\u0010\nR\u001d\u0010'\u001a\b\u0012\u0004\u0012\u00020$0\u00048\u0006¢\u0006\f\n\u0004\b%\u0010\b\u001a\u0004\b&\u0010\nR\u001d\u0010*\u001a\b\u0012\u0004\u0012\u00020(0\u00048\u0006¢\u0006\f\n\u0004\b)\u0010\b\u001a\u0004\b \u0010\nR\u001d\u0010-\u001a\b\u0012\u0004\u0012\u00020(0\u00048\u0006¢\u0006\f\n\u0004\b+\u0010\b\u001a\u0004\b,\u0010\nR\u001d\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048\u0006¢\u0006\f\n\u0004\b.\u0010\b\u001a\u0004\b.\u0010\nR \u00102\u001a\b\u0012\u0004\u0012\u0002000\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b1\u0010\b\u001a\u0004\b\u0012\u0010\nR \u00105\u001a\b\u0012\u0004\u0012\u0002030\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b4\u0010\b\u001a\u0004\b\f\u0010\nR\u001d\u00109\u001a\b\u0012\u0004\u0012\u0002060\u00048\u0006¢\u0006\f\n\u0004\b7\u0010\b\u001a\u0004\b8\u0010\nR\u001d\u0010<\u001a\b\u0012\u0004\u0012\u00020:0\u00048\u0006¢\u0006\f\n\u0004\b;\u0010\b\u001a\u0004\b%\u0010\nR\u001d\u0010>\u001a\b\u0012\u0004\u0012\u00020:0\u00048\u0006¢\u0006\f\n\u0004\b,\u0010\b\u001a\u0004\b=\u0010\nR\u001d\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048\u0006¢\u0006\f\n\u0004\b&\u0010\b\u001a\u0004\b7\u0010\nR\u001d\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048\u0006¢\u0006\f\n\u0004\b@\u0010\b\u001a\u0004\b1\u0010\nR\u001d\u0010D\u001a\b\u0012\u0004\u0012\u00020B0\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\b\u001a\u0004\bC\u0010\nR\u001d\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\bE\u0010\b\u001a\u0004\bF\u0010\nR#\u0010J\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020H0\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\b\u001a\u0004\bI\u0010\nR\u001d\u0010L\u001a\b\u0012\u0004\u0012\u00020H0\u00048\u0006¢\u0006\f\n\u0004\bC\u0010\b\u001a\u0004\bK\u0010\nR\u001d\u0010M\u001a\b\u0012\u0004\u0012\u00020(0\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\b\u001a\u0004\b;\u0010\nR\u001d\u0010O\u001a\b\u0012\u0004\u0012\u00020H0\u00048\u0006¢\u0006\f\n\u0004\bN\u0010\b\u001a\u0004\b\u001a\u0010\nR\u001d\u0010R\u001a\b\u0012\u0004\u0012\u00020P0\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\bQ\u0010\nR\u001d\u0010T\u001a\b\u0012\u0004\u0012\u00020S0\u00048\u0006¢\u0006\f\n\u0004\bF\u0010\b\u001a\u0004\b)\u0010\nR\u001d\u0010U\u001a\b\u0012\u0004\u0012\u00020(0\u00048\u0006¢\u0006\f\n\u0004\bI\u0010\b\u001a\u0004\bN\u0010\nR\u001d\u0010X\u001a\b\u0012\u0004\u0012\u00020V0\u00048\u0006¢\u0006\f\n\u0004\bQ\u0010\b\u001a\u0004\bW\u0010\nR\u001d\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048\u0006¢\u0006\f\n\u0004\bK\u0010\b\u001a\u0004\bE\u0010\nR\u001d\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\bW\u0010\b\u001a\u0004\b\u001e\u0010\nR)\u0010]\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\\0[0\u00048\u0006¢\u0006\f\n\u0004\b8\u0010\b\u001a\u0004\b+\u0010\nR\u001d\u0010^\u001a\b\u0012\u0004\u0012\u00020(0\u00048\u0006¢\u0006\f\n\u0004\b=\u0010\b\u001a\u0004\b4\u0010\nR\u001d\u0010`\u001a\b\u0012\u0004\u0012\u00020\\0\u00048\u0006¢\u0006\f\n\u0004\b_\u0010\b\u001a\u0004\b@\u0010\n¨\u0006a"}, m122960d2 = {"Lv1/q;", "", "<init>", "()V", "Lv1/v;", "", "", "b", "Lv1/v;", "d", "()Lv1/v;", "ContentDescription", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "B", "StateDescription", "Lv1/h;", "x", "ProgressBarRangeInfo", "e", Defaults.ABLY_VERSION_PARAM, "PaneTitle", "", PhoneLaunchActivity.TAG, "z", "SelectableGroup", "Lv1/b;", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "CollectionInfo", "Lv1/c;", "h", "CollectionItemInfo", "i", "j", "Heading", "Disabled", "Lv1/g;", "k", "t", "LiveRegion", "", "l", "Focused", "m", "s", "IsTraversalGroup", "n", "InvisibleToUser", "La1/l;", "o", "ContentType", "La1/k;", "p", "ContentDataType", "", "q", "H", "TraversalIndex", "Landroidx/compose/ui/semantics/ScrollAxisRange;", "r", "HorizontalScrollAxisRange", "I", "VerticalScrollAxisRange", "IsPopup", "u", "IsDialog", "Lv1/i;", "y", "Role", "w", "C", "TestTag", "Lx1/d;", "D", "Text", "F", "TextSubstitution", "IsShowingTextSubstitution", "A", "EditableText", "Lx1/t0;", "E", "TextSelectionRange", "Ld2/r;", "ImeAction", "Selected", "Lw1/a;", "G", "ToggleableState", "Password", "Error", "Lkotlin/Function1;", "", "IndexForKey", "IsEditable", "J", "MaxTextLength", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: v1.q */
/* loaded from: classes.dex */
public final class C77032q {

    /* renamed from: a */
    @NotNull
    public static final C77032q f312889a = new C77032q();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<List<String>> ContentDescription = C77035t.m241627b("ContentDescription", b.f312916d);

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<String> StateDescription = C77035t.m241625a("StateDescription");

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<ProgressBarRangeInfo> ProgressBarRangeInfo = C77035t.m241625a("ProgressBarRangeInfo");

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<String> PaneTitle = C77035t.m241627b("PaneTitle", g.f312921d);

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<Unit> SelectableGroup = C77035t.m241625a("SelectableGroup");

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<C77017b> CollectionInfo = C77035t.m241625a("CollectionInfo");

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<C77018c> CollectionItemInfo = C77035t.m241625a("CollectionItemInfo");

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<Unit> Heading = C77035t.m241625a("Heading");

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<Unit> Disabled = C77035t.m241625a("Disabled");

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<C77022g> LiveRegion = C77035t.m241625a("LiveRegion");

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<Boolean> Focused = C77035t.m241625a("Focused");

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<Boolean> IsTraversalGroup = C77035t.m241625a("IsTraversalGroup");

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<Unit> InvisibleToUser = new C77037v<>("InvisibleToUser", d.f312918d);

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<C0103l> ContentType = new C77037v<>("ContentType", c.f312917d);

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<C0102k> ContentDataType = new C77037v<>("ContentDataType", a.f312915d);

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<Float> TraversalIndex = C77035t.m241627b("TraversalIndex", k.f312925d);

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<ScrollAxisRange> HorizontalScrollAxisRange = C77035t.m241625a("HorizontalScrollAxisRange");

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<ScrollAxisRange> VerticalScrollAxisRange = C77035t.m241625a("VerticalScrollAxisRange");

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<Unit> IsPopup = C77035t.m241627b("IsPopup", f.f312920d);

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<Unit> IsDialog = C77035t.m241627b("IsDialog", e.f312919d);

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<C77024i> Role = C77035t.m241627b("Role", h.f312922d);

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<String> TestTag = new C77037v<>("TestTag", false, i.f312923d);

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<List<C81400d>> Text = C77035t.m241627b("Text", j.f312924d);

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<C81400d> TextSubstitution = new C77037v<>("TextSubstitution", null, 2, null);

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<Boolean> IsShowingTextSubstitution = new C77037v<>("IsShowingTextSubstitution", null, 2, null);

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<C81400d> EditableText = C77035t.m241625a("EditableText");

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<C81433t0> TextSelectionRange = C77035t.m241625a("TextSelectionRange");

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<C21173r> ImeAction = C77035t.m241625a("ImeAction");

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<Boolean> Selected = C77035t.m241625a("Selected");

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<EnumC78664a> ToggleableState = C77035t.m241625a("ToggleableState");

    /* renamed from: F, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<Unit> Password = C77035t.m241625a("Password");

    /* renamed from: G, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<String> Error = C77035t.m241625a("Error");

    /* renamed from: H, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<Function1<Object, Integer>> IndexForKey = new C77037v<>("IndexForKey", null, 2, null);

    /* renamed from: I, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<Boolean> IsEditable = new C77037v<>("IsEditable", null, 2, null);

    /* renamed from: J, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<Integer> MaxTextLength = new C77037v<>("MaxTextLength", null, 2, null);

    /* renamed from: K */
    public static final int f312888K = 8;

    /* compiled from: SemanticsProperties.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"", "", "parentValue", "childValue", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;Ljava/util/List;)Ljava/util/List;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: v1.q$b */
    public static final class b extends Lambda implements Function2<List<? extends String>, List<? extends String>, List<? extends String>> {

        /* renamed from: d */
        public static final b f312916d = new b();

        public b() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<String> invoke(List<String> list, @NotNull List<String> list2) {
            List<String> listT1;
            if (list == null || (listT1 = CollectionsKt.m123358t1(list)) == null) {
                return list2;
            }
            listT1.addAll(list2);
            return listT1;
        }
    }

    /* compiled from: SemanticsProperties.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0004\u0010\u0003\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "<anonymous parameter 0>", "<anonymous parameter 1>", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/Unit;Lkotlin/Unit;)Lkotlin/Unit;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: v1.q$e */
    public static final class e extends Lambda implements Function2<Unit, Unit, Unit> {

        /* renamed from: d */
        public static final e f312919d = new e();

        public e() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Unit invoke(Unit unit, @NotNull Unit unit2) {
            throw new IllegalStateException("merge function called on unmergeable property IsDialog. A dialog should not be a child of a clickable/focusable node.");
        }
    }

    /* compiled from: SemanticsProperties.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0004\u0010\u0003\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "<anonymous parameter 0>", "<anonymous parameter 1>", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/Unit;Lkotlin/Unit;)Lkotlin/Unit;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: v1.q$f */
    public static final class f extends Lambda implements Function2<Unit, Unit, Unit> {

        /* renamed from: d */
        public static final f f312920d = new f();

        public f() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Unit invoke(Unit unit, @NotNull Unit unit2) {
            throw new IllegalStateException("merge function called on unmergeable property IsPopup. A popup should not be a child of a clickable/focusable node.");
        }
    }

    /* compiled from: SemanticsProperties.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0004\u0010\u0003\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "<anonymous parameter 0>", "<anonymous parameter 1>", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: v1.q$g */
    public static final class g extends Lambda implements Function2<String, String, String> {

        /* renamed from: d */
        public static final g f312921d = new g();

        public g() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(String str, @NotNull String str2) {
            throw new IllegalStateException("merge function called on unmergeable property PaneTitle.");
        }
    }

    /* compiled from: SemanticsProperties.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"", "Lx1/d;", "parentValue", "childValue", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;Ljava/util/List;)Ljava/util/List;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: v1.q$j */
    public static final class j extends Lambda implements Function2<List<? extends C81400d>, List<? extends C81400d>, List<? extends C81400d>> {

        /* renamed from: d */
        public static final j f312924d = new j();

        public j() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<C81400d> invoke(List<C81400d> list, @NotNull List<C81400d> list2) {
            List<C81400d> listT1;
            if (list == null || (listT1 = CollectionsKt.m123358t1(list)) == null) {
                return list2;
            }
            listT1.addAll(list2);
            return listT1;
        }
    }

    @NotNull
    /* renamed from: A */
    public final C77037v<Boolean> m241542A() {
        return Selected;
    }

    @NotNull
    /* renamed from: B */
    public final C77037v<String> m241543B() {
        return StateDescription;
    }

    @NotNull
    /* renamed from: C */
    public final C77037v<String> m241544C() {
        return TestTag;
    }

    @NotNull
    /* renamed from: D */
    public final C77037v<List<C81400d>> m241545D() {
        return Text;
    }

    @NotNull
    /* renamed from: E */
    public final C77037v<C81433t0> m241546E() {
        return TextSelectionRange;
    }

    @NotNull
    /* renamed from: F */
    public final C77037v<C81400d> m241547F() {
        return TextSubstitution;
    }

    @NotNull
    /* renamed from: G */
    public final C77037v<EnumC78664a> m241548G() {
        return ToggleableState;
    }

    @NotNull
    /* renamed from: H */
    public final C77037v<Float> m241549H() {
        return TraversalIndex;
    }

    @NotNull
    /* renamed from: I */
    public final C77037v<ScrollAxisRange> m241550I() {
        return VerticalScrollAxisRange;
    }

    @NotNull
    /* renamed from: a */
    public final C77037v<C77017b> m241551a() {
        return CollectionInfo;
    }

    @NotNull
    /* renamed from: b */
    public final C77037v<C77018c> m241552b() {
        return CollectionItemInfo;
    }

    @NotNull
    /* renamed from: c */
    public final C77037v<C0102k> m241553c() {
        return ContentDataType;
    }

    @NotNull
    /* renamed from: d */
    public final C77037v<List<String>> m241554d() {
        return ContentDescription;
    }

    @NotNull
    /* renamed from: e */
    public final C77037v<C0103l> m241555e() {
        return ContentType;
    }

    @NotNull
    /* renamed from: f */
    public final C77037v<Unit> m241556f() {
        return Disabled;
    }

    @NotNull
    /* renamed from: g */
    public final C77037v<C81400d> m241557g() {
        return EditableText;
    }

    @NotNull
    /* renamed from: h */
    public final C77037v<String> m241558h() {
        return Error;
    }

    @NotNull
    /* renamed from: i */
    public final C77037v<Boolean> m241559i() {
        return Focused;
    }

    @NotNull
    /* renamed from: j */
    public final C77037v<Unit> m241560j() {
        return Heading;
    }

    @NotNull
    /* renamed from: k */
    public final C77037v<ScrollAxisRange> m241561k() {
        return HorizontalScrollAxisRange;
    }

    @NotNull
    /* renamed from: l */
    public final C77037v<C21173r> m241562l() {
        return ImeAction;
    }

    @NotNull
    /* renamed from: m */
    public final C77037v<Function1<Object, Integer>> m241563m() {
        return IndexForKey;
    }

    @NotNull
    /* renamed from: n */
    public final C77037v<Unit> m241564n() {
        return InvisibleToUser;
    }

    @NotNull
    /* renamed from: o */
    public final C77037v<Unit> m241565o() {
        return IsDialog;
    }

    @NotNull
    /* renamed from: p */
    public final C77037v<Boolean> m241566p() {
        return IsEditable;
    }

    @NotNull
    /* renamed from: q */
    public final C77037v<Unit> m241567q() {
        return IsPopup;
    }

    @NotNull
    /* renamed from: r */
    public final C77037v<Boolean> m241568r() {
        return IsShowingTextSubstitution;
    }

    @NotNull
    /* renamed from: s */
    public final C77037v<Boolean> m241569s() {
        return IsTraversalGroup;
    }

    @NotNull
    /* renamed from: t */
    public final C77037v<C77022g> m241570t() {
        return LiveRegion;
    }

    @NotNull
    /* renamed from: u */
    public final C77037v<Integer> m241571u() {
        return MaxTextLength;
    }

    @NotNull
    /* renamed from: v */
    public final C77037v<String> m241572v() {
        return PaneTitle;
    }

    @NotNull
    /* renamed from: w */
    public final C77037v<Unit> m241573w() {
        return Password;
    }

    @NotNull
    /* renamed from: x */
    public final C77037v<ProgressBarRangeInfo> m241574x() {
        return ProgressBarRangeInfo;
    }

    @NotNull
    /* renamed from: y */
    public final C77037v<C77024i> m241575y() {
        return Role;
    }

    @NotNull
    /* renamed from: z */
    public final C77037v<Unit> m241576z() {
        return SelectableGroup;
    }

    /* compiled from: SemanticsProperties.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0003\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"La1/k;", "parentValue", "<anonymous parameter 1>", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(La1/k;I)La1/k;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: v1.q$a */
    public static final class a extends Lambda implements Function2<C0102k, C0102k, C0102k> {

        /* renamed from: d */
        public static final a f312915d = new a();

        public a() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ C0102k invoke(C0102k c0102k, C0102k c0102k2) {
            return m241577a(c0102k, c0102k2.getDataType());
        }

        /* renamed from: a */
        public final C0102k m241577a(C0102k c0102k, int i14) {
            return c0102k;
        }
    }

    /* compiled from: SemanticsProperties.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0003\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"La1/l;", "parentValue", "<anonymous parameter 1>", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(La1/l;La1/l;)La1/l;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: v1.q$c */
    public static final class c extends Lambda implements Function2<C0103l, C0103l, C0103l> {

        /* renamed from: d */
        public static final c f312917d = new c();

        public c() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C0103l invoke(C0103l c0103l, @NotNull C0103l c0103l2) {
            return c0103l;
        }
    }

    /* compiled from: SemanticsProperties.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0004\u0010\u0003\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "parentValue", "<anonymous parameter 1>", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/Unit;Lkotlin/Unit;)Lkotlin/Unit;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: v1.q$d */
    public static final class d extends Lambda implements Function2<Unit, Unit, Unit> {

        /* renamed from: d */
        public static final d f312918d = new d();

        public d() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Unit invoke(Unit unit, @NotNull Unit unit2) {
            return unit;
        }
    }

    /* compiled from: SemanticsProperties.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0003\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lv1/i;", "parentValue", "<anonymous parameter 1>", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv1/i;I)Lv1/i;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: v1.q$h */
    public static final class h extends Lambda implements Function2<C77024i, C77024i, C77024i> {

        /* renamed from: d */
        public static final h f312922d = new h();

        public h() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ C77024i invoke(C77024i c77024i, C77024i c77024i2) {
            return m241584a(c77024i, c77024i2.getValue());
        }

        /* renamed from: a */
        public final C77024i m241584a(C77024i c77024i, int i14) {
            return c77024i;
        }
    }

    /* compiled from: SemanticsProperties.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0004\u0010\u0003\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "parentValue", "<anonymous parameter 1>", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: v1.q$i */
    public static final class i extends Lambda implements Function2<String, String, String> {

        /* renamed from: d */
        public static final i f312923d = new i();

        public i() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(String str, @NotNull String str2) {
            return str;
        }
    }

    /* compiled from: SemanticsProperties.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0007\n\u0002\b\u0004\u0010\u0003\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "parentValue", "<anonymous parameter 1>", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Float;F)Ljava/lang/Float;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: v1.q$k */
    public static final class k extends Lambda implements Function2<Float, Float, Float> {

        /* renamed from: d */
        public static final k f312925d = new k();

        public k() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Float invoke(Float f14, Float f15) {
            return m241587a(f14, f15.floatValue());
        }

        /* renamed from: a */
        public final Float m241587a(Float f14, float f15) {
            return f14;
        }
    }
}
