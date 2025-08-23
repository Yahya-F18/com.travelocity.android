package p501p1;

import androidx.compose.p019ui.graphics.C3204n2;
import androidx.compose.p019ui.graphics.InterfaceC3247z0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: NodeCoordinator.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0000¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0011\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0010R\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0010R\u0016\u0010\u0013\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0010R\u0016\u0010\u0015\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0010R\u0016\u0010\u0017\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0010R\u0016\u0010\u0019\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0010R\u0016\u0010\u001b\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0010R\u0016\u0010\u001d\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u0010R\u001c\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u001f\u0010 \u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\""}, m122960d2 = {"Lp1/v;", "", "<init>", "()V", "other", "", "b", "(Lp1/v;)V", "Landroidx/compose/ui/graphics/z0;", "scope", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/graphics/z0;)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lp1/v;)Z", "", "F", "scaleX", "scaleY", "translationX", "d", "translationY", "e", "rotationX", PhoneLaunchActivity.TAG, "rotationY", "g", "rotationZ", "h", "cameraDistance", "Landroidx/compose/ui/graphics/n2;", "i", "J", "transformOrigin", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: p1.v */
/* loaded from: classes.dex */
public final class C59304v {

    /* renamed from: c, reason: from kotlin metadata */
    public float translationX;

    /* renamed from: d, reason: from kotlin metadata */
    public float translationY;

    /* renamed from: e, reason: from kotlin metadata */
    public float rotationX;

    /* renamed from: f, reason: from kotlin metadata */
    public float rotationY;

    /* renamed from: g, reason: from kotlin metadata */
    public float rotationZ;

    /* renamed from: a, reason: from kotlin metadata */
    public float scaleX = 1.0f;

    /* renamed from: b, reason: from kotlin metadata */
    public float scaleY = 1.0f;

    /* renamed from: h, reason: from kotlin metadata */
    public float cameraDistance = 8.0f;

    /* renamed from: i, reason: from kotlin metadata */
    public long transformOrigin = C3204n2.INSTANCE.m13515a();

    /* renamed from: a */
    public final void m185463a(@NotNull InterfaceC3247z0 scope) {
        this.scaleX = scope.mo13152H();
        this.scaleY = scope.mo13154J();
        this.translationX = scope.mo13190z();
        this.translationY = scope.mo13188y();
        this.rotationX = scope.mo13153I();
        this.rotationY = scope.mo13147C();
        this.rotationZ = scope.mo13148D();
        this.cameraDistance = scope.mo13183s();
        this.transformOrigin = scope.mo13158Q0();
    }

    /* renamed from: b */
    public final void m185464b(@NotNull C59304v other) {
        this.scaleX = other.scaleX;
        this.scaleY = other.scaleY;
        this.translationX = other.translationX;
        this.translationY = other.translationY;
        this.rotationX = other.rotationX;
        this.rotationY = other.rotationY;
        this.rotationZ = other.rotationZ;
        this.cameraDistance = other.cameraDistance;
        this.transformOrigin = other.transformOrigin;
    }

    /* renamed from: c */
    public final boolean m185465c(@NotNull C59304v other) {
        return this.scaleX == other.scaleX && this.scaleY == other.scaleY && this.translationX == other.translationX && this.translationY == other.translationY && this.rotationX == other.rotationX && this.rotationY == other.rotationY && this.rotationZ == other.rotationZ && this.cameraDistance == other.cameraDistance && C3204n2.m13509e(this.transformOrigin, other.transformOrigin);
    }
}
