package p394l0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: SheetBottomTokens.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0012\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u000e\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0005\u0010\rR\u0017\u0010\u0010\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u001d\u0010\u0015\u001a\u00020\u00118\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u000f\u0010\u0014R\u001d\u0010\u0017\u001a\u00020\u00118\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u001a\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\f\u001a\u0004\b\u0019\u0010\rR\u001d\u0010\u001c\u001a\u00020\u00118\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001b\u0010\u0013\u001a\u0004\b\u0016\u0010\u0014R\u001d\u0010\u001f\u001a\u00020\u00118\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001d\u0010\u0013\u001a\u0004\b\u001e\u0010\u0014R\u0017\u0010\"\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u0006\u001a\u0004\b!\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006#"}, m122960d2 = {"Ll0/p;", "", "<init>", "()V", "Ll0/c;", "b", "Ll0/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ll0/c;", "DockedContainerColor", "Ll0/n;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ll0/n;", "()Ll0/n;", "DockedContainerShape", "d", "DockedDragHandleColor", "Ll2/h;", "e", "F", "()F", "DockedDragHandleHeight", PhoneLaunchActivity.TAG, "DockedDragHandleWidth", "g", "getDockedMinimizedContainerShape", "DockedMinimizedContainerShape", "h", "DockedModalContainerElevation", "i", "getDockedStandardContainerElevation-D9Ej5fM", "DockedStandardContainerElevation", "j", "getFocusIndicatorColor", "FocusIndicatorColor", "material3_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: l0.p */
/* loaded from: classes.dex */
public final class C42555p {

    /* renamed from: a */
    @NotNull
    public static final C42555p f169388a = new C42555p();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c DockedContainerColor = EnumC42542c.SurfaceContainerLow;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42553n DockedContainerShape = EnumC42553n.CornerExtraLargeTop;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c DockedDragHandleColor = EnumC42542c.OnSurfaceVariant;

    /* renamed from: e, reason: from kotlin metadata */
    public static final float DockedDragHandleHeight = C42759h.m134762p((float) 4.0d);

    /* renamed from: f, reason: from kotlin metadata */
    public static final float DockedDragHandleWidth = C42759h.m134762p((float) 32.0d);

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42553n DockedMinimizedContainerShape = EnumC42553n.CornerNone;

    /* renamed from: h, reason: from kotlin metadata */
    public static final float DockedModalContainerElevation;

    /* renamed from: i, reason: from kotlin metadata */
    public static final float DockedStandardContainerElevation;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final EnumC42542c FocusIndicatorColor;

    static {
        C42544e c42544e = C42544e.f169135a;
        DockedModalContainerElevation = c42544e.m133953b();
        DockedStandardContainerElevation = c42544e.m133953b();
        FocusIndicatorColor = EnumC42542c.Secondary;
    }

    @NotNull
    /* renamed from: a */
    public final EnumC42542c m134023a() {
        return DockedContainerColor;
    }

    @NotNull
    /* renamed from: b */
    public final EnumC42553n m134024b() {
        return DockedContainerShape;
    }

    @NotNull
    /* renamed from: c */
    public final EnumC42542c m134025c() {
        return DockedDragHandleColor;
    }

    /* renamed from: d */
    public final float m134026d() {
        return DockedDragHandleHeight;
    }

    /* renamed from: e */
    public final float m134027e() {
        return DockedDragHandleWidth;
    }

    /* renamed from: f */
    public final float m134028f() {
        return DockedModalContainerElevation;
    }
}
