package androidx.compose.p019ui.draw;

import androidx.compose.p019ui.graphics.C3220s1;
import androidx.compose.p019ui.graphics.InterfaceC3172f2;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Blur.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087@\u0018\u0000 \u00142\u00020\u0001:\u0001\u0010B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\u0088\u0001\u0003\u0092\u0001\u0004\u0018\u00010\u0002¨\u0006\u0015"}, m122960d2 = {"Landroidx/compose/ui/draw/c;", "", "Landroidx/compose/ui/graphics/f2;", "shape", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/graphics/f2;)Landroidx/compose/ui/graphics/f2;", "", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/graphics/f2;)Ljava/lang/String;", "", "e", "(Landroidx/compose/ui/graphics/f2;)I", "other", "", "d", "(Landroidx/compose/ui/graphics/f2;Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/ui/graphics/f2;", "getShape", "()Landroidx/compose/ui/graphics/f2;", "b", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@JvmInline
/* renamed from: androidx.compose.ui.draw.c */
/* loaded from: classes.dex */
public final class C3075c {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: c */
    @NotNull
    public static final InterfaceC3172f2 f17887c = m12823c(C3220s1.m13574a());

    /* renamed from: d */
    @NotNull
    public static final InterfaceC3172f2 f17888d = m12823c(null);

    /* renamed from: a, reason: from kotlin metadata */
    public final InterfaceC3172f2 shape;

    /* compiled from: Blur.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\t"}, m122960d2 = {"Landroidx/compose/ui/draw/c$a;", "", "<init>", "()V", "Landroidx/compose/ui/draw/c;", "Rectangle", "Landroidx/compose/ui/graphics/f2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Landroidx/compose/ui/graphics/f2;", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.draw.c$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final InterfaceC3172f2 m12828a() {
            return C3075c.f17887c;
        }

        public Companion() {
        }
    }

    public /* synthetic */ C3075c(InterfaceC3172f2 interfaceC3172f2) {
        this.shape = interfaceC3172f2;
    }

    /* renamed from: b */
    public static final /* synthetic */ C3075c m12822b(InterfaceC3172f2 interfaceC3172f2) {
        return new C3075c(interfaceC3172f2);
    }

    /* renamed from: d */
    public static boolean m12824d(InterfaceC3172f2 interfaceC3172f2, Object obj) {
        return (obj instanceof C3075c) && Intrinsics.m123810e(interfaceC3172f2, ((C3075c) obj).getShape());
    }

    /* renamed from: e */
    public static int m12825e(InterfaceC3172f2 interfaceC3172f2) {
        if (interfaceC3172f2 == null) {
            return 0;
        }
        return interfaceC3172f2.hashCode();
    }

    /* renamed from: f */
    public static String m12826f(InterfaceC3172f2 interfaceC3172f2) {
        return "BlurredEdgeTreatment(shape=" + interfaceC3172f2 + ')';
    }

    public boolean equals(Object obj) {
        return m12824d(this.shape, obj);
    }

    /* renamed from: g, reason: from getter */
    public final /* synthetic */ InterfaceC3172f2 getShape() {
        return this.shape;
    }

    public int hashCode() {
        return m12825e(this.shape);
    }

    public String toString() {
        return m12826f(this.shape);
    }

    @NotNull
    /* renamed from: c */
    public static InterfaceC3172f2 m12823c(InterfaceC3172f2 interfaceC3172f2) {
        return interfaceC3172f2;
    }
}
