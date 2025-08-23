package androidx.compose.p019ui;

import androidx.compose.p019ui.BiasAbsoluteAlignment;
import androidx.compose.p019ui.InterfaceC3070c;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: Alignment.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u000b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\t\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\b\u0010\u0003\u001a\u0004\b\u0005\u0010\u0007R \u0010\f\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010\u0006\u0012\u0004\b\u000b\u0010\u0003\u001a\u0004\b\n\u0010\u0007R \u0010\u0010\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\r\u0010\u0006\u0012\u0004\b\u000f\u0010\u0003\u001a\u0004\b\u000e\u0010\u0007R \u0010\u0014\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0011\u0010\u0006\u0012\u0004\b\u0013\u0010\u0003\u001a\u0004\b\u0012\u0010\u0007R \u0010\u0018\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0015\u0010\u0006\u0012\u0004\b\u0017\u0010\u0003\u001a\u0004\b\u0016\u0010\u0007R \u0010\u001c\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0019\u0010\u0006\u0012\u0004\b\u001b\u0010\u0003\u001a\u0004\b\u001a\u0010\u0007R \u0010#\u001a\u00020\u001d8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u0012\u0004\b\"\u0010\u0003\u001a\u0004\b \u0010!R \u0010'\u001a\u00020\u001d8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b$\u0010\u001f\u0012\u0004\b&\u0010\u0003\u001a\u0004\b%\u0010!¨\u0006("}, m122960d2 = {"Landroidx/compose/ui/a;", "", "<init>", "()V", "Landroidx/compose/ui/c;", "b", "Landroidx/compose/ui/c;", "()Landroidx/compose/ui/c;", "getTopLeft$annotations", "TopLeft", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getTopRight$annotations", "TopRight", "d", "getCenterLeft", "getCenterLeft$annotations", "CenterLeft", "e", "getCenterRight", "getCenterRight$annotations", "CenterRight", PhoneLaunchActivity.TAG, "getBottomLeft", "getBottomLeft$annotations", "BottomLeft", "g", "getBottomRight", "getBottomRight$annotations", "BottomRight", "Landroidx/compose/ui/c$b;", "h", "Landroidx/compose/ui/c$b;", "getLeft", "()Landroidx/compose/ui/c$b;", "getLeft$annotations", "Left", "i", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "getRight$annotations", "Right", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.a */
/* loaded from: classes.dex */
public final class C3068a {

    /* renamed from: a */
    @NotNull
    public static final C3068a f17851a = new C3068a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC3070c TopLeft = new BiasAbsoluteAlignment(-1.0f, -1.0f);

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC3070c TopRight = new BiasAbsoluteAlignment(1.0f, -1.0f);

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC3070c CenterLeft = new BiasAbsoluteAlignment(-1.0f, 0.0f);

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC3070c CenterRight = new BiasAbsoluteAlignment(1.0f, 0.0f);

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC3070c BottomLeft = new BiasAbsoluteAlignment(-1.0f, 1.0f);

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC3070c BottomRight = new BiasAbsoluteAlignment(1.0f, 1.0f);

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC3070c.b Left = new BiasAbsoluteAlignment.Horizontal(-1.0f);

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC3070c.b Right = new BiasAbsoluteAlignment.Horizontal(1.0f);

    @NotNull
    /* renamed from: a */
    public final InterfaceC3070c.b m12791a() {
        return Right;
    }

    @NotNull
    /* renamed from: b */
    public final InterfaceC3070c m12792b() {
        return TopLeft;
    }

    @NotNull
    /* renamed from: c */
    public final InterfaceC3070c m12793c() {
        return TopRight;
    }
}
