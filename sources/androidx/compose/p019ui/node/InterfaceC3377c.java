package androidx.compose.p019ui.node;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.platform.InterfaceC3450c3;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;

/* compiled from: ComposeUiNode.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\ba\u0018\u0000 .2\u00020\u0001:\u0001\u000bR\u001c\u0010\u0007\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006R\u001c\u0010\r\u001a\u00020\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0013\u001a\u00020\u000e8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0019\u001a\u00020\u00148&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u001f\u001a\u00020\u001a8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001c\u0010%\u001a\u00020 8&@&X¦\u000e¢\u0006\f\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010-\u001a\u00020&8&@&X§\u000e¢\u0006\u0012\u0012\u0004\b+\u0010,\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006/À\u0006\u0001"}, m122960d2 = {"Landroidx/compose/ui/node/c;", "", "Landroidx/compose/ui/layout/k0;", "getMeasurePolicy", "()Landroidx/compose/ui/layout/k0;", "g", "(Landroidx/compose/ui/layout/k0;)V", "measurePolicy", "Ll2/t;", "getLayoutDirection", "()Ll2/t;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ll2/t;)V", "layoutDirection", "Ll2/d;", "getDensity", "()Ll2/d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ll2/d;)V", "density", "Landroidx/compose/ui/Modifier;", "getModifier", "()Landroidx/compose/ui/Modifier;", "h", "(Landroidx/compose/ui/Modifier;)V", "modifier", "Landroidx/compose/ui/platform/c3;", "getViewConfiguration", "()Landroidx/compose/ui/platform/c3;", "j", "(Landroidx/compose/ui/platform/c3;)V", "viewConfiguration", "Ln0/r;", "getCompositionLocalMap", "()Ln0/r;", "i", "(Ln0/r;)V", "compositionLocalMap", "", "getCompositeKeyHash", "()I", "d", "(I)V", "getCompositeKeyHash$annotations", "()V", "compositeKeyHash", "c0", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@PublishedApi
/* renamed from: androidx.compose.ui.node.c */
/* loaded from: classes.dex */
public interface InterfaceC3377c {

    /* renamed from: c0, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f19002a;

    /* compiled from: ComposeUiNode.kt */
    @Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\tR.\u0010\u0016\u001a\u0019\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0002\b\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R.\u0010\u0019\u001a\u0019\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0002\b\u00118\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u000b\u0010\u0015R.\u0010\u001c\u001a\u0019\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0002\b\u00118\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u001b\u0010\u0015R.\u0010\u001e\u001a\u0019\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0002\b\u00118\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015R.\u0010!\u001a\u0019\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0002\b\u00118\u0006¢\u0006\f\n\u0004\b \u0010\u0013\u001a\u0004\b\u0012\u0010\u0015R.\u0010#\u001a\u0019\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0002\b\u00118\u0006¢\u0006\f\n\u0004\b\f\u0010\u0013\u001a\u0004\b \u0010\u0015R7\u0010'\u001a\u0019\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0002\b\u00118GX\u0087\u0004¢\u0006\u0012\n\u0004\b%\u0010\u0013\u0012\u0004\b&\u0010\u0003\u001a\u0004\b\u0006\u0010\u0015¨\u0006("}, m122960d2 = {"Landroidx/compose/ui/node/c$a;", "", "<init>", "()V", "Lkotlin/Function0;", "Landroidx/compose/ui/node/c;", "b", "Lkotlin/jvm/functions/Function0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lkotlin/jvm/functions/Function0;", "Constructor", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "i", "VirtualConstructor", "Lkotlin/Function2;", "Landroidx/compose/ui/Modifier;", "", "Lkotlin/ExtensionFunctionType;", "d", "Lkotlin/jvm/functions/Function2;", PhoneLaunchActivity.TAG, "()Lkotlin/jvm/functions/Function2;", "SetModifier", "Ll2/d;", "e", "SetDensity", "Ln0/r;", "g", "SetResolvedCompositionLocals", "Landroidx/compose/ui/layout/k0;", "SetMeasurePolicy", "Ll2/t;", "h", "SetLayoutDirection", "Landroidx/compose/ui/platform/c3;", "SetViewConfiguration", "", "j", "getSetCompositeKeyHash$annotations", "SetCompositeKeyHash", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.node.c$a, reason: from kotlin metadata */
    public static final class Companion {

        /* renamed from: a */
        public static final /* synthetic */ Companion f19002a = new Companion();

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final Function0<InterfaceC3377c> Constructor = LayoutNode.INSTANCE.m14335a();

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public static final Function0<InterfaceC3377c> VirtualConstructor = h.f19019d;

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public static final Function2<InterfaceC3377c, Modifier, Unit> SetModifier = e.f19016d;

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public static final Function2<InterfaceC3377c, InterfaceC42755d, Unit> SetDensity = b.f19013d;

        /* renamed from: f, reason: from kotlin metadata */
        @NotNull
        public static final Function2<InterfaceC3377c, InterfaceC53486r, Unit> SetResolvedCompositionLocals = f.f19017d;

        /* renamed from: g, reason: from kotlin metadata */
        @NotNull
        public static final Function2<InterfaceC3377c, InterfaceC3321k0, Unit> SetMeasurePolicy = d.f19015d;

        /* renamed from: h, reason: from kotlin metadata */
        @NotNull
        public static final Function2<InterfaceC3377c, EnumC42771t, Unit> SetLayoutDirection = c.f19014d;

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public static final Function2<InterfaceC3377c, InterfaceC3450c3, Unit> SetViewConfiguration = g.f19018d;

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public static final Function2<InterfaceC3377c, Integer, Unit> SetCompositeKeyHash = C89224a.f19012d;

        /* compiled from: ComposeUiNode.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/ui/node/c;", "", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/node/c;I)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.ui.node.c$a$a, reason: collision with other inner class name */
        public static final class C89224a extends Lambda implements Function2<InterfaceC3377c, Integer, Unit> {

            /* renamed from: d */
            public static final C89224a f19012d = new C89224a();

            public C89224a() {
                super(2);
            }

            /* renamed from: a */
            public final void m14366a(@NotNull InterfaceC3377c interfaceC3377c, int i14) {
                interfaceC3377c.mo14270d(i14);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3377c interfaceC3377c, Integer num) {
                m14366a(interfaceC3377c, num.intValue());
                return Unit.f159932a;
            }
        }

        /* compiled from: ComposeUiNode.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/ui/node/c;", "Ll2/d;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/node/c;Ll2/d;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.ui.node.c$a$b */
        public static final class b extends Lambda implements Function2<InterfaceC3377c, InterfaceC42755d, Unit> {

            /* renamed from: d */
            public static final b f19013d = new b();

            public b() {
                super(2);
            }

            /* renamed from: a */
            public final void m14367a(@NotNull InterfaceC3377c interfaceC3377c, @NotNull InterfaceC42755d interfaceC42755d) {
                interfaceC3377c.mo14267c(interfaceC42755d);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3377c interfaceC3377c, InterfaceC42755d interfaceC42755d) {
                m14367a(interfaceC3377c, interfaceC42755d);
                return Unit.f159932a;
            }
        }

        /* compiled from: ComposeUiNode.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/ui/node/c;", "Ll2/t;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/node/c;Ll2/t;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.ui.node.c$a$c */
        public static final class c extends Lambda implements Function2<InterfaceC3377c, EnumC42771t, Unit> {

            /* renamed from: d */
            public static final c f19014d = new c();

            public c() {
                super(2);
            }

            /* renamed from: a */
            public final void m14368a(@NotNull InterfaceC3377c interfaceC3377c, @NotNull EnumC42771t enumC42771t) {
                interfaceC3377c.mo14262a(enumC42771t);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3377c interfaceC3377c, EnumC42771t enumC42771t) {
                m14368a(interfaceC3377c, enumC42771t);
                return Unit.f159932a;
            }
        }

        /* compiled from: ComposeUiNode.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/ui/node/c;", "Landroidx/compose/ui/layout/k0;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/node/c;Landroidx/compose/ui/layout/k0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.ui.node.c$a$d */
        public static final class d extends Lambda implements Function2<InterfaceC3377c, InterfaceC3321k0, Unit> {

            /* renamed from: d */
            public static final d f19015d = new d();

            public d() {
                super(2);
            }

            /* renamed from: a */
            public final void m14369a(@NotNull InterfaceC3377c interfaceC3377c, @NotNull InterfaceC3321k0 interfaceC3321k0) {
                interfaceC3377c.mo14277g(interfaceC3321k0);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3377c interfaceC3377c, InterfaceC3321k0 interfaceC3321k0) {
                m14369a(interfaceC3377c, interfaceC3321k0);
                return Unit.f159932a;
            }
        }

        /* compiled from: ComposeUiNode.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/ui/node/c;", "Landroidx/compose/ui/Modifier;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/node/c;Landroidx/compose/ui/Modifier;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.ui.node.c$a$e */
        public static final class e extends Lambda implements Function2<InterfaceC3377c, Modifier, Unit> {

            /* renamed from: d */
            public static final e f19016d = new e();

            public e() {
                super(2);
            }

            /* renamed from: a */
            public final void m14370a(@NotNull InterfaceC3377c interfaceC3377c, @NotNull Modifier modifier) {
                interfaceC3377c.mo14280h(modifier);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3377c interfaceC3377c, Modifier modifier) {
                m14370a(interfaceC3377c, modifier);
                return Unit.f159932a;
            }
        }

        /* compiled from: ComposeUiNode.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/ui/node/c;", "Ln0/r;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/node/c;Ln0/r;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.ui.node.c$a$f */
        public static final class f extends Lambda implements Function2<InterfaceC3377c, InterfaceC53486r, Unit> {

            /* renamed from: d */
            public static final f f19017d = new f();

            public f() {
                super(2);
            }

            /* renamed from: a */
            public final void m14371a(@NotNull InterfaceC3377c interfaceC3377c, @NotNull InterfaceC53486r interfaceC53486r) {
                interfaceC3377c.mo14283i(interfaceC53486r);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3377c interfaceC3377c, InterfaceC53486r interfaceC53486r) {
                m14371a(interfaceC3377c, interfaceC53486r);
                return Unit.f159932a;
            }
        }

        /* compiled from: ComposeUiNode.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/ui/node/c;", "Landroidx/compose/ui/platform/c3;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/node/c;Landroidx/compose/ui/platform/c3;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.ui.node.c$a$g */
        public static final class g extends Lambda implements Function2<InterfaceC3377c, InterfaceC3450c3, Unit> {

            /* renamed from: d */
            public static final g f19018d = new g();

            public g() {
                super(2);
            }

            /* renamed from: a */
            public final void m14372a(@NotNull InterfaceC3377c interfaceC3377c, @NotNull InterfaceC3450c3 interfaceC3450c3) {
                interfaceC3377c.mo14286j(interfaceC3450c3);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3377c interfaceC3377c, InterfaceC3450c3 interfaceC3450c3) {
                m14372a(interfaceC3377c, interfaceC3450c3);
                return Unit.f159932a;
            }
        }

        /* compiled from: ComposeUiNode.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/node/LayoutNode;", "g", "()Landroidx/compose/ui/node/LayoutNode;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.ui.node.c$a$h */
        public static final class h extends Lambda implements Function0<LayoutNode> {

            /* renamed from: d */
            public static final h f19019d = new h();

            public h() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public final LayoutNode invoke() {
                return new LayoutNode(true, 0, 2, null);
            }
        }

        @NotNull
        /* renamed from: a */
        public final Function0<InterfaceC3377c> m14357a() {
            return Constructor;
        }

        @NotNull
        /* renamed from: b */
        public final Function2<InterfaceC3377c, Integer, Unit> m14358b() {
            return SetCompositeKeyHash;
        }

        @NotNull
        /* renamed from: c */
        public final Function2<InterfaceC3377c, InterfaceC42755d, Unit> m14359c() {
            return SetDensity;
        }

        @NotNull
        /* renamed from: d */
        public final Function2<InterfaceC3377c, EnumC42771t, Unit> m14360d() {
            return SetLayoutDirection;
        }

        @NotNull
        /* renamed from: e */
        public final Function2<InterfaceC3377c, InterfaceC3321k0, Unit> m14361e() {
            return SetMeasurePolicy;
        }

        @NotNull
        /* renamed from: f */
        public final Function2<InterfaceC3377c, Modifier, Unit> m14362f() {
            return SetModifier;
        }

        @NotNull
        /* renamed from: g */
        public final Function2<InterfaceC3377c, InterfaceC53486r, Unit> m14363g() {
            return SetResolvedCompositionLocals;
        }

        @NotNull
        /* renamed from: h */
        public final Function2<InterfaceC3377c, InterfaceC3450c3, Unit> m14364h() {
            return SetViewConfiguration;
        }

        @NotNull
        /* renamed from: i */
        public final Function0<InterfaceC3377c> m14365i() {
            return VirtualConstructor;
        }
    }

    /* renamed from: a */
    void mo14262a(@NotNull EnumC42771t enumC42771t);

    /* renamed from: c */
    void mo14267c(@NotNull InterfaceC42755d interfaceC42755d);

    /* renamed from: d */
    void mo14270d(int i14);

    /* renamed from: g */
    void mo14277g(@NotNull InterfaceC3321k0 interfaceC3321k0);

    /* renamed from: h */
    void mo14280h(@NotNull Modifier modifier);

    /* renamed from: i */
    void mo14283i(@NotNull InterfaceC53486r interfaceC53486r);

    /* renamed from: j */
    void mo14286j(@NotNull InterfaceC3450c3 interfaceC3450c3);
}
