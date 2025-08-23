package androidx.compose.p019ui;

import androidx.compose.p019ui.BiasAlignment;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutFlexElement;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p396l2.EnumC42771t;

/* compiled from: Alignment.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bç\u0080\u0001\u0018\u0000 \b2\u00020\u0001:\u0003\b\n\u000bJ*\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, m122960d2 = {"Landroidx/compose/ui/c;", "", "Ll2/r;", "size", LayoutFlexElement.JSON_PROPERTY_SPACE, "Ll2/t;", "layoutDirection", "Ll2/n;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(JJLl2/t;)J", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.c */
/* loaded from: classes.dex */
public interface InterfaceC3070c {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f17861a;

    /* compiled from: Alignment.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\n\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\bR \u0010\u000e\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u0012\u0004\b\r\u0010\u0003\u001a\u0004\b\f\u0010\bR \u0010\u0012\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000f\u0010\u0006\u0012\u0004\b\u0011\u0010\u0003\u001a\u0004\b\u0010\u0010\bR \u0010\u0016\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010\u0006\u0012\u0004\b\u0015\u0010\u0003\u001a\u0004\b\u0014\u0010\bR \u0010\u0019\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0017\u0010\u0006\u0012\u0004\b\u0018\u0010\u0003\u001a\u0004\b\u0013\u0010\bR \u0010\u001c\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001a\u0010\u0006\u0012\u0004\b\u001b\u0010\u0003\u001a\u0004\b\u0017\u0010\bR \u0010\u001e\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0014\u0010\u0006\u0012\u0004\b\u001d\u0010\u0003\u001a\u0004\b\u000f\u0010\bR \u0010!\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001f\u0010\u0006\u0012\u0004\b \u0010\u0003\u001a\u0004\b\u0005\u0010\bR \u0010$\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\"\u0010\u0006\u0012\u0004\b#\u0010\u0003\u001a\u0004\b\u000b\u0010\bR \u0010+\u001a\u00020%8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b&\u0010'\u0012\u0004\b*\u0010\u0003\u001a\u0004\b(\u0010)R \u0010-\u001a\u00020%8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b(\u0010'\u0012\u0004\b,\u0010\u0003\u001a\u0004\b\u001f\u0010)R \u00100\u001a\u00020%8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\f\u0010'\u0012\u0004\b/\u0010\u0003\u001a\u0004\b.\u0010)R \u00105\u001a\u0002018\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0010\u00102\u0012\u0004\b4\u0010\u0003\u001a\u0004\b&\u00103R \u00107\u001a\u0002018\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u00102\u0012\u0004\b6\u0010\u0003\u001a\u0004\b\u001a\u00103R \u0010:\u001a\u0002018\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b8\u00102\u0012\u0004\b9\u0010\u0003\u001a\u0004\b\"\u00103¨\u0006;"}, m122960d2 = {"Landroidx/compose/ui/c$a;", "", "<init>", "()V", "Landroidx/compose/ui/c;", "b", "Landroidx/compose/ui/c;", "o", "()Landroidx/compose/ui/c;", "getTopStart$annotations", "TopStart", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "m", "getTopCenter$annotations", "TopCenter", "d", "n", "getTopEnd$annotations", "TopEnd", "e", "h", "getCenterStart$annotations", "CenterStart", PhoneLaunchActivity.TAG, "getCenter$annotations", "Center", "g", "getCenterEnd$annotations", "CenterEnd", "getBottomStart$annotations", "BottomStart", "i", "getBottomCenter$annotations", "BottomCenter", "j", "getBottomEnd$annotations", "BottomEnd", "Landroidx/compose/ui/c$c;", "k", "Landroidx/compose/ui/c$c;", "l", "()Landroidx/compose/ui/c$c;", "getTop$annotations", "Top", "getCenterVertically$annotations", "CenterVertically", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "getBottom$annotations", "Bottom", "Landroidx/compose/ui/c$b;", "Landroidx/compose/ui/c$b;", "()Landroidx/compose/ui/c$b;", "getStart$annotations", "Start", "getCenterHorizontally$annotations", "CenterHorizontally", "p", "getEnd$annotations", "End", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.c$a, reason: from kotlin metadata */
    public static final class Companion {

        /* renamed from: a */
        public static final /* synthetic */ Companion f17861a = new Companion();

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final InterfaceC3070c TopStart = new BiasAlignment(-1.0f, -1.0f);

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public static final InterfaceC3070c TopCenter = new BiasAlignment(0.0f, -1.0f);

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public static final InterfaceC3070c TopEnd = new BiasAlignment(1.0f, -1.0f);

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public static final InterfaceC3070c CenterStart = new BiasAlignment(-1.0f, 0.0f);

        /* renamed from: f, reason: from kotlin metadata */
        @NotNull
        public static final InterfaceC3070c Center = new BiasAlignment(0.0f, 0.0f);

        /* renamed from: g, reason: from kotlin metadata */
        @NotNull
        public static final InterfaceC3070c CenterEnd = new BiasAlignment(1.0f, 0.0f);

        /* renamed from: h, reason: from kotlin metadata */
        @NotNull
        public static final InterfaceC3070c BottomStart = new BiasAlignment(-1.0f, 1.0f);

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public static final InterfaceC3070c BottomCenter = new BiasAlignment(0.0f, 1.0f);

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public static final InterfaceC3070c BottomEnd = new BiasAlignment(1.0f, 1.0f);

        /* renamed from: k, reason: from kotlin metadata */
        @NotNull
        public static final c Top = new BiasAlignment.Vertical(-1.0f);

        /* renamed from: l, reason: from kotlin metadata */
        @NotNull
        public static final c CenterVertically = new BiasAlignment.Vertical(0.0f);

        /* renamed from: m, reason: from kotlin metadata */
        @NotNull
        public static final c Bottom = new BiasAlignment.Vertical(1.0f);

        /* renamed from: n, reason: from kotlin metadata */
        @NotNull
        public static final b Start = new BiasAlignment.Horizontal(-1.0f);

        /* renamed from: o, reason: from kotlin metadata */
        @NotNull
        public static final b CenterHorizontally = new BiasAlignment.Horizontal(0.0f);

        /* renamed from: p, reason: from kotlin metadata */
        @NotNull
        public static final b End = new BiasAlignment.Horizontal(1.0f);

        @NotNull
        /* renamed from: a */
        public final c m12798a() {
            return Bottom;
        }

        @NotNull
        /* renamed from: b */
        public final InterfaceC3070c m12799b() {
            return BottomCenter;
        }

        @NotNull
        /* renamed from: c */
        public final InterfaceC3070c m12800c() {
            return BottomEnd;
        }

        @NotNull
        /* renamed from: d */
        public final InterfaceC3070c m12801d() {
            return BottomStart;
        }

        @NotNull
        /* renamed from: e */
        public final InterfaceC3070c m12802e() {
            return Center;
        }

        @NotNull
        /* renamed from: f */
        public final InterfaceC3070c m12803f() {
            return CenterEnd;
        }

        @NotNull
        /* renamed from: g */
        public final b m12804g() {
            return CenterHorizontally;
        }

        @NotNull
        /* renamed from: h */
        public final InterfaceC3070c m12805h() {
            return CenterStart;
        }

        @NotNull
        /* renamed from: i */
        public final c m12806i() {
            return CenterVertically;
        }

        @NotNull
        /* renamed from: j */
        public final b m12807j() {
            return End;
        }

        @NotNull
        /* renamed from: k */
        public final b m12808k() {
            return Start;
        }

        @NotNull
        /* renamed from: l */
        public final c m12809l() {
            return Top;
        }

        @NotNull
        /* renamed from: m */
        public final InterfaceC3070c m12810m() {
            return TopCenter;
        }

        @NotNull
        /* renamed from: n */
        public final InterfaceC3070c m12811n() {
            return TopEnd;
        }

        @NotNull
        /* renamed from: o */
        public final InterfaceC3070c m12812o() {
            return TopStart;
        }
    }

    /* compiled from: Alignment.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bç\u0080\u0001\u0018\u00002\u00020\u0001J'\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0007\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, m122960d2 = {"Landroidx/compose/ui/c$b;", "", "", "size", LayoutFlexElement.JSON_PROPERTY_SPACE, "Ll2/t;", "layoutDirection", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(IILl2/t;)I", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.c$b */
    public interface b {
        /* renamed from: a */
        int mo12813a(int size, int space, @NotNull EnumC42771t layoutDirection);
    }

    /* compiled from: Alignment.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\bç\u0080\u0001\u0018\u00002\u00020\u0001J\u001f\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, m122960d2 = {"Landroidx/compose/ui/c$c;", "", "", "size", LayoutFlexElement.JSON_PROPERTY_SPACE, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(II)I", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.c$c */
    public interface c {
        /* renamed from: a */
        int mo12814a(int size, int space);
    }

    /* renamed from: a */
    long mo12797a(long size, long space, @NotNull EnumC42771t layoutDirection);
}
