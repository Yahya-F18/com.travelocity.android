package androidx.constraintlayout.compose;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p608t2.C71363b;

/* compiled from: ConstraintLayout.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\bf\u0018\u0000 \u00022\u00020\u0001:\u0004\u0002\u0003\u0004\u0005¨\u0006\u0006"}, m122960d2 = {"Landroidx/constraintlayout/compose/y;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "compose_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: androidx.constraintlayout.compose.y */
/* loaded from: classes.dex */
public interface InterfaceC3691y {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f20407a;

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m122960d2 = {"Landroidx/constraintlayout/compose/y$a;", "Landroidx/constraintlayout/compose/y;", "compose_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: androidx.constraintlayout.compose.y$a */
    public interface a extends InterfaceC3691y {
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\bR\u0011\u0010\u000f\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0012\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0014\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0016\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u000e\u0082\u0002\u000b\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001¨\u0006\u0017"}, m122960d2 = {"Landroidx/constraintlayout/compose/y$b;", "", "<init>", "()V", "Ll2/h;", "dp", "Landroidx/constraintlayout/compose/y;", PhoneLaunchActivity.TAG, "(F)Landroidx/constraintlayout/compose/y;", "", "percent", "e", "Landroidx/constraintlayout/compose/y$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Landroidx/constraintlayout/compose/y$a;", "preferredWrapContent", "d", "()Landroidx/constraintlayout/compose/y;", "wrapContent", "b", "matchParent", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "fillToConstraints", "compose_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: androidx.constraintlayout.compose.y$b, reason: from kotlin metadata */
    public static final class Companion {

        /* renamed from: a */
        public static final /* synthetic */ Companion f20407a = new Companion();

        /* compiled from: ConstraintLayout.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00060\u0002j\u0002`\u00032\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/constraintlayout/compose/n0;", "it", "Lt2/b;", "Landroidx/constraintlayout/compose/SolverDimension;", "<anonymous>", "(Landroidx/constraintlayout/compose/n0;)Lt2/b;"}, m122961k = 3, m122962mv = {1, 5, 1})
        /* renamed from: androidx.constraintlayout.compose.y$b$a */
        public static final class a extends Lambda implements Function1<C3677n0, C71363b> {

            /* renamed from: d */
            public static final a f20408d = new a();

            public a() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final C71363b invoke(@NotNull C3677n0 it) {
                Intrinsics.checkNotNullParameter(it, "it");
                C71363b c71363bM223215f = C71363b.m223215f(C71363b.f285941k);
                Intrinsics.checkNotNullExpressionValue(c71363bM223215f, "Suggested(SPREAD_DIMENSION)");
                return c71363bM223215f;
            }
        }

        /* compiled from: ConstraintLayout.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00060\u0002j\u0002`\u00032\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/constraintlayout/compose/n0;", "it", "Lt2/b;", "Landroidx/constraintlayout/compose/SolverDimension;", "<anonymous>", "(Landroidx/constraintlayout/compose/n0;)Lt2/b;"}, m122961k = 3, m122962mv = {1, 5, 1})
        /* renamed from: androidx.constraintlayout.compose.y$b$b, reason: collision with other inner class name */
        public static final class C89240b extends Lambda implements Function1<C3677n0, C71363b> {

            /* renamed from: d */
            public static final C89240b f20409d = new C89240b();

            public C89240b() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final C71363b invoke(@NotNull C3677n0 it) {
                Intrinsics.checkNotNullParameter(it, "it");
                C71363b c71363bM223212c = C71363b.m223212c();
                Intrinsics.checkNotNullExpressionValue(c71363bM223212c, "Parent()");
                return c71363bM223212c;
            }
        }

        /* compiled from: ConstraintLayout.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00060\u0002j\u0002`\u00032\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/constraintlayout/compose/n0;", "it", "Lt2/b;", "Landroidx/constraintlayout/compose/SolverDimension;", "<anonymous>", "(Landroidx/constraintlayout/compose/n0;)Lt2/b;"}, m122961k = 3, m122962mv = {1, 5, 1})
        /* renamed from: androidx.constraintlayout.compose.y$b$c */
        public static final class c extends Lambda implements Function1<C3677n0, C71363b> {

            /* renamed from: d */
            public final /* synthetic */ float f20410d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(float f14) {
                super(1);
                this.f20410d = f14;
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final C71363b invoke(@NotNull C3677n0 it) {
                Intrinsics.checkNotNullParameter(it, "it");
                C71363b c71363bM223227r = C71363b.m223213d(0, this.f20410d).m223227r(0);
                Intrinsics.checkNotNullExpressionValue(c71363bM223227r, "Percent(0, percent).suggested(0)");
                return c71363bM223227r;
            }
        }

        /* compiled from: ConstraintLayout.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00060\u0002j\u0002`\u00032\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/constraintlayout/compose/n0;", "it", "Lt2/b;", "Landroidx/constraintlayout/compose/SolverDimension;", "<anonymous>", "(Landroidx/constraintlayout/compose/n0;)Lt2/b;"}, m122961k = 3, m122962mv = {1, 5, 1})
        /* renamed from: androidx.constraintlayout.compose.y$b$d */
        public static final class d extends Lambda implements Function1<C3677n0, C71363b> {

            /* renamed from: d */
            public static final d f20411d = new d();

            public d() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final C71363b invoke(@NotNull C3677n0 it) {
                Intrinsics.checkNotNullParameter(it, "it");
                C71363b c71363bM223215f = C71363b.m223215f(C71363b.f285940j);
                Intrinsics.checkNotNullExpressionValue(c71363bM223215f, "Suggested(WRAP_DIMENSION)");
                return c71363bM223215f;
            }
        }

        /* compiled from: ConstraintLayout.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00060\u0002j\u0002`\u00032\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/constraintlayout/compose/n0;", "state", "Lt2/b;", "Landroidx/constraintlayout/compose/SolverDimension;", "<anonymous>", "(Landroidx/constraintlayout/compose/n0;)Lt2/b;"}, m122961k = 3, m122962mv = {1, 5, 1})
        /* renamed from: androidx.constraintlayout.compose.y$b$e */
        public static final class e extends Lambda implements Function1<C3677n0, C71363b> {

            /* renamed from: d */
            public final /* synthetic */ float f20412d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(float f14) {
                super(1);
                this.f20412d = f14;
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final C71363b invoke(@NotNull C3677n0 state) {
                Intrinsics.checkNotNullParameter(state, "state");
                C71363b c71363bM223210a = C71363b.m223210a(state.mo15737d(C42759h.m134760k(this.f20412d)));
                Intrinsics.checkNotNullExpressionValue(c71363bM223210a, "Fixed(state.convertDimension(dp))");
                return c71363bM223210a;
            }
        }

        /* compiled from: ConstraintLayout.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00060\u0002j\u0002`\u00032\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/constraintlayout/compose/n0;", "it", "Lt2/b;", "Landroidx/constraintlayout/compose/SolverDimension;", "<anonymous>", "(Landroidx/constraintlayout/compose/n0;)Lt2/b;"}, m122961k = 3, m122962mv = {1, 5, 1})
        /* renamed from: androidx.constraintlayout.compose.y$b$f */
        public static final class f extends Lambda implements Function1<C3677n0, C71363b> {

            /* renamed from: d */
            public static final f f20413d = new f();

            public f() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final C71363b invoke(@NotNull C3677n0 it) {
                Intrinsics.checkNotNullParameter(it, "it");
                C71363b c71363bM223211b = C71363b.m223211b(C71363b.f285940j);
                Intrinsics.checkNotNullExpressionValue(c71363bM223211b, "Fixed(WRAP_DIMENSION)");
                return c71363bM223211b;
            }
        }

        @NotNull
        /* renamed from: a */
        public final a m15785a() {
            return new C3692z(a.f20408d);
        }

        @NotNull
        /* renamed from: b */
        public final InterfaceC3691y m15786b() {
            return new C3692z(C89240b.f20409d);
        }

        @NotNull
        /* renamed from: c */
        public final a m15787c() {
            return new C3692z(d.f20411d);
        }

        @NotNull
        /* renamed from: d */
        public final InterfaceC3691y m15788d() {
            return new C3692z(f.f20413d);
        }

        @NotNull
        /* renamed from: e */
        public final InterfaceC3691y m15789e(float percent) {
            return new C3692z(new c(percent));
        }

        @NotNull
        /* renamed from: f */
        public final InterfaceC3691y m15790f(float dp4) {
            return new C3692z(new e(dp4));
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m122960d2 = {"Landroidx/constraintlayout/compose/y$c;", "Landroidx/constraintlayout/compose/y;", "compose_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: androidx.constraintlayout.compose.y$c */
    public interface c extends InterfaceC3691y {
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m122960d2 = {"Landroidx/constraintlayout/compose/y$d;", "Landroidx/constraintlayout/compose/y;", "compose_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: androidx.constraintlayout.compose.y$d */
    public interface d extends InterfaceC3691y {
    }
}
