package androidx.constraintlayout.compose;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p608t2.C71366e;

/* compiled from: ConstraintLayoutBaseScope.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\f\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0001\tB!\b\u0000\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001e\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Landroidx/constraintlayout/compose/e;", "", "Lt2/e$b;", "Landroidx/constraintlayout/compose/SolverChain;", "style", "", "bias", "<init>", "(Lt2/e$b;Ljava/lang/Float;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lt2/e$b;", "d", "()Lt2/e$b;", "b", "Ljava/lang/Float;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/Float;", "compose_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: androidx.constraintlayout.compose.e */
/* loaded from: classes.dex */
public final class C3658e {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: d */
    @NotNull
    public static final C3658e f20243d;

    /* renamed from: e */
    @NotNull
    public static final C3658e f20244e;

    /* renamed from: f */
    @NotNull
    public static final C3658e f20245f;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C71366e.b style;

    /* renamed from: b, reason: from kotlin metadata */
    public final Float bias;

    /* compiled from: ConstraintLayoutBaseScope.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR \u0010\t\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u0010\n\u0012\u0004\b\r\u0010\u0003\u001a\u0004\b\u000b\u0010\fR \u0010\u000e\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000e\u0010\n\u0012\u0004\b\u0010\u0010\u0003\u001a\u0004\b\u000f\u0010\f¨\u0006\u0011"}, m122960d2 = {"Landroidx/constraintlayout/compose/e$a;", "", "<init>", "()V", "", "bias", "Landroidx/constraintlayout/compose/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(F)Landroidx/constraintlayout/compose/e;", "SpreadInside", "Landroidx/constraintlayout/compose/e;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Landroidx/constraintlayout/compose/e;", "getSpreadInside$annotations", "Packed", "b", "getPacked$annotations", "compose_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: androidx.constraintlayout.compose.e$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C3658e m15631a(float bias) {
            return new C3658e(C71366e.b.PACKED, Float.valueOf(bias));
        }

        @NotNull
        /* renamed from: b */
        public final C3658e m15632b() {
            return C3658e.f20245f;
        }

        @NotNull
        /* renamed from: c */
        public final C3658e m15633c() {
            return C3658e.f20244e;
        }

        public Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Companion companion = new Companion(null);
        INSTANCE = companion;
        int i14 = 2;
        f20243d = new C3658e(C71366e.b.SPREAD, 0 == true ? 1 : 0, i14, 0 == true ? 1 : 0);
        f20244e = new C3658e(C71366e.b.SPREAD_INSIDE, 0 == true ? 1 : 0, i14, 0 == true ? 1 : 0);
        f20245f = companion.m15631a(0.5f);
    }

    public C3658e(@NotNull C71366e.b style, Float f14) {
        Intrinsics.checkNotNullParameter(style, "style");
        this.style = style;
        this.bias = f14;
    }

    /* renamed from: c, reason: from getter */
    public final Float getBias() {
        return this.bias;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final C71366e.b getStyle() {
        return this.style;
    }

    public /* synthetic */ C3658e(C71366e.b bVar, Float f14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar, (i14 & 2) != 0 ? null : f14);
    }
}
