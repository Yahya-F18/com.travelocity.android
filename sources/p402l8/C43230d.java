package p402l8;

import android.graphics.Rect;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ListElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p339j8.C36227b;
import p402l8.InterfaceC43229c;

/* compiled from: HardwareFoldingFeature.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 +2\u00020\u0001:\u0002\u0015\u0017B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0014\u0010$\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010#R\u0014\u0010'\u001a\u00020%8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010&R\u0014\u0010*\u001a\u00020(8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010)¨\u0006,"}, m122960d2 = {"Ll8/d;", "Ll8/c;", "Lj8/b;", "featureBounds", "Ll8/d$b;", "type", "Ll8/c$c;", "state", "<init>", "(Lj8/b;Ll8/d$b;Ll8/c$c;)V", "", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lj8/b;", "b", "Ll8/d$b;", "getType$window_release", "()Ll8/d$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ll8/c$c;", "getState", "()Ll8/c$c;", "Landroid/graphics/Rect;", "getBounds", "()Landroid/graphics/Rect;", "bounds", "()Z", "isSeparating", "Ll8/c$a;", "()Ll8/c$a;", "occlusionType", "Ll8/c$b;", "()Ll8/c$b;", ListElement.JSON_PROPERTY_ORIENTATION, "d", "window_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: l8.d */
/* loaded from: classes12.dex */
public final class C43230d implements InterfaceC43229c {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C36227b featureBounds;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final b type;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC43229c.c state;

    /* compiled from: HardwareFoldingFeature.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Ll8/d$a;", "", "<init>", "()V", "Lj8/b;", "bounds", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lj8/b;)V", "window_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: l8.d$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final void m136418a(@NotNull C36227b bounds) {
            Intrinsics.checkNotNullParameter(bounds, "bounds");
            if (bounds.m108350d() == 0 && bounds.m108347a() == 0) {
                throw new IllegalArgumentException("Bounds must be non zero");
            }
            if (bounds.getLeft() != 0 && bounds.getTop() != 0) {
                throw new IllegalArgumentException("Bounding rectangle must start at the top or left window edge for folding features");
            }
        }

        public Companion() {
        }
    }

    /* compiled from: HardwareFoldingFeature.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0000\u0018\u0000 \n2\u00020\u0001:\u0001\bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, m122960d2 = {"Ll8/d$b;", "", "", "description", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "window_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: l8.d$b */
    public static final class b {

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: c */
        @NotNull
        public static final b f172830c = new b("FOLD");

        /* renamed from: d */
        @NotNull
        public static final b f172831d = new b("HINGE");

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String description;

        /* compiled from: HardwareFoldingFeature.kt */
        @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\b¨\u0006\u000b"}, m122960d2 = {"Ll8/d$b$a;", "", "<init>", "()V", "Ll8/d$b;", "FOLD", "Ll8/d$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ll8/d$b;", "HINGE", "b", "window_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: l8.d$b$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            /* renamed from: a */
            public final b m136421a() {
                return b.f172830c;
            }

            @NotNull
            /* renamed from: b */
            public final b m136422b() {
                return b.f172831d;
            }

            public Companion() {
            }
        }

        public b(String str) {
            this.description = str;
        }

        @NotNull
        /* renamed from: toString, reason: from getter */
        public String getDescription() {
            return this.description;
        }
    }

    public C43230d(@NotNull C36227b featureBounds, @NotNull b type, @NotNull InterfaceC43229c.c state) {
        Intrinsics.checkNotNullParameter(featureBounds, "featureBounds");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(state, "state");
        this.featureBounds = featureBounds;
        this.type = type;
        this.state = state;
        INSTANCE.m136418a(featureBounds);
    }

    @Override // p402l8.InterfaceC43229c
    @NotNull
    /* renamed from: a */
    public InterfaceC43229c.b mo136415a() {
        return this.featureBounds.m108350d() > this.featureBounds.m108347a() ? InterfaceC43229c.b.f172819d : InterfaceC43229c.b.f172818c;
    }

    @Override // p402l8.InterfaceC43229c
    /* renamed from: b */
    public boolean mo136416b() {
        b bVar = this.type;
        b.Companion companion = b.INSTANCE;
        if (Intrinsics.m123810e(bVar, companion.m136422b())) {
            return true;
        }
        return Intrinsics.m123810e(this.type, companion.m136421a()) && Intrinsics.m123810e(getState(), InterfaceC43229c.c.f172823d);
    }

    @Override // p402l8.InterfaceC43229c
    @NotNull
    /* renamed from: c */
    public InterfaceC43229c.a mo136417c() {
        return (this.featureBounds.m108350d() == 0 || this.featureBounds.m108347a() == 0) ? InterfaceC43229c.a.f172814c : InterfaceC43229c.a.f172815d;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.m123810e(C43230d.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.m123813h(other, "null cannot be cast to non-null type androidx.window.layout.HardwareFoldingFeature");
        C43230d c43230d = (C43230d) other;
        return Intrinsics.m123810e(this.featureBounds, c43230d.featureBounds) && Intrinsics.m123810e(this.type, c43230d.type) && Intrinsics.m123810e(getState(), c43230d.getState());
    }

    @Override // p402l8.InterfaceC43227a
    @NotNull
    public Rect getBounds() {
        return this.featureBounds.m108352f();
    }

    @Override // p402l8.InterfaceC43229c
    @NotNull
    public InterfaceC43229c.c getState() {
        return this.state;
    }

    public int hashCode() {
        return (((this.featureBounds.hashCode() * 31) + this.type.hashCode()) * 31) + getState().hashCode();
    }

    @NotNull
    public String toString() {
        return C43230d.class.getSimpleName() + " { " + this.featureBounds + ", type=" + this.type + ", state=" + getState() + " }";
    }
}
