package androidx.compose.p019ui.layout;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutFlexElement;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: BeyondBoundsLayout.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001:\u0002\f\rJ=\u0010\u000b\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0019\u0010\b\u001a\u0015\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0005¢\u0006\u0002\b\u0007H&ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, m122960d2 = {"Landroidx/compose/ui/layout/i;", "", "T", "Landroidx/compose/ui/layout/i$b;", LayoutFlexElement.JSON_PROPERTY_DIRECTION, "Lkotlin/Function1;", "Landroidx/compose/ui/layout/i$a;", "Lkotlin/ExtensionFunctionType;", "block", "layout-o7g1Pn8", "(ILkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "layout", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.layout.i */
/* loaded from: classes.dex */
public interface InterfaceC3314i {

    /* compiled from: BeyondBoundsLayout.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, m122960d2 = {"Landroidx/compose/ui/layout/i$a;", "", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Z", "hasMoreContent", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.layout.i$a */
    public interface a {
        /* renamed from: a */
        boolean mo7973a();
    }

    /* renamed from: layout-o7g1Pn8 */
    <T> T mo279741layouto7g1Pn8(int direction, @NotNull Function1<? super a, ? extends T> block);

    /* compiled from: BeyondBoundsLayout.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0087@\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0007"}, m122960d2 = {"Landroidx/compose/ui/layout/i$b;", "", "", "value", "g", "(I)I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @JvmInline
    /* renamed from: androidx.compose.ui.layout.i$b */
    public static final class b {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: b */
        public static final int f18828b = m14075g(1);

        /* renamed from: c */
        public static final int f18829c = m14075g(2);

        /* renamed from: d */
        public static final int f18830d = m14075g(3);

        /* renamed from: e */
        public static final int f18831e = m14075g(4);

        /* renamed from: f */
        public static final int f18832f = m14075g(5);

        /* renamed from: g */
        public static final int f18833g = m14075g(6);

        /* compiled from: BeyondBoundsLayout.kt */
        @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\t\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001d\u0010\u000b\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u001d\u0010\r\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u001d\u0010\u000f\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u001d\u0010\u0011\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0013"}, m122960d2 = {"Landroidx/compose/ui/layout/i$b$a;", "", "<init>", "()V", "Landroidx/compose/ui/layout/i$b;", "Before", "I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()I", "After", "b", "Left", "e", "Right", PhoneLaunchActivity.TAG, "Above", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Below", "d", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.ui.layout.i$b$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: a */
            public final int m14077a() {
                return b.f18832f;
            }

            /* renamed from: b */
            public final int m14078b() {
                return b.f18829c;
            }

            /* renamed from: c */
            public final int m14079c() {
                return b.f18828b;
            }

            /* renamed from: d */
            public final int m14080d() {
                return b.f18833g;
            }

            /* renamed from: e */
            public final int m14081e() {
                return b.f18830d;
            }

            /* renamed from: f */
            public final int m14082f() {
                return b.f18831e;
            }

            public Companion() {
            }
        }

        /* renamed from: h */
        public static final boolean m14076h(int i14, int i15) {
            return i14 == i15;
        }

        /* renamed from: g */
        public static int m14075g(int i14) {
            return i14;
        }
    }
}
