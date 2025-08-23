package androidx.constraintlayout.compose;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p396l2.EnumC42771t;
import p608t2.C71362a;

/* compiled from: ConstraintScopeCommon.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\f\u001a\u00020\u000b*\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000e\u001a\u00020\u000b*\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\rR@\u0010\u0016\u001a+\u0012'\u0012%\u0012!\u0012\u001f\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\u0010¢\u0006\u0002\b\u00110\u000f0\u000f8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R:\u0010\u001b\u001a%\u0012!\u0012\u001f\u0012\u001b\u0012\u0019\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\n0\u0017¢\u0006\u0002\b\u00110\u000f0\u000f8\u0006¢\u0006\f\n\u0004\b\f\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR.\u0010\u001f\u001a\u0019\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\n0\u0017¢\u0006\u0002\b\u00118\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, m122960d2 = {"Landroidx/constraintlayout/compose/a;", "", "<init>", "()V", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Ll2/t;", "layoutDirection", "g", "(ILl2/t;)I", "Lt2/a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lt2/a;Ll2/t;)V", "d", "", "Lkotlin/Function3;", "Lkotlin/ExtensionFunctionType;", "b", "[[Lkotlin/jvm/functions/Function3;", PhoneLaunchActivity.TAG, "()[[Lkotlin/jvm/functions/Function3;", "verticalAnchorFunctions", "Lkotlin/Function2;", "[[Lkotlin/jvm/functions/Function2;", "e", "()[[Lkotlin/jvm/functions/Function2;", "horizontalAnchorFunctions", "Lkotlin/jvm/functions/Function2;", "getBaselineAnchorFunction", "()Lkotlin/jvm/functions/Function2;", "baselineAnchorFunction", "compose_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: androidx.constraintlayout.compose.a */
/* loaded from: classes.dex */
public final class C3650a {

    /* renamed from: a */
    @NotNull
    public static final C3650a f20200a = new C3650a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Function3<C71362a, Object, EnumC42771t, C71362a>[][] verticalAnchorFunctions = {new Function3[]{g.f20210d, h.f20211d}, new Function3[]{i.f20212d, j.f20213d}};

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Function2<C71362a, Object, C71362a>[][] horizontalAnchorFunctions = {new Function2[]{c.f20206d, d.f20207d}, new Function2[]{e.f20208d, f.f20209d}};

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Function2<C71362a, Object, C71362a> baselineAnchorFunction = b.f20205d;

    /* compiled from: ConstraintScopeCommon.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: androidx.constraintlayout.compose.a$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f20204a;

        static {
            int[] iArr = new int[EnumC42771t.values().length];
            iArr[EnumC42771t.Ltr.ordinal()] = 1;
            iArr[EnumC42771t.Rtl.ordinal()] = 2;
            f20204a = iArr;
        }
    }

    /* compiled from: ConstraintScopeCommon.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00000\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lt2/a;", "", "other", "kotlin.jvm.PlatformType", "<anonymous>", "(Lt2/a;Ljava/lang/Object;)Lt2/a;"}, m122961k = 3, m122962mv = {1, 5, 1})
    /* renamed from: androidx.constraintlayout.compose.a$b */
    public static final class b extends Lambda implements Function2<C71362a, Object, C71362a> {

        /* renamed from: d */
        public static final b f20205d = new b();

        public b() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C71362a invoke(@NotNull C71362a c71362a, @NotNull Object other) {
            Intrinsics.checkNotNullParameter(c71362a, "$this$null");
            Intrinsics.checkNotNullParameter(other, "other");
            c71362a.m223187j0(null);
            c71362a.m223185i0(null);
            c71362a.m223196o(null);
            c71362a.m223194n(null);
            C71362a c71362aM223186j = c71362a.m223186j(other);
            Intrinsics.checkNotNullExpressionValue(c71362aM223186j, "baselineToBaseline(other)");
            return c71362aM223186j;
        }
    }

    /* compiled from: ConstraintScopeCommon.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00000\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lt2/a;", "", "other", "kotlin.jvm.PlatformType", "<anonymous>", "(Lt2/a;Ljava/lang/Object;)Lt2/a;"}, m122961k = 3, m122962mv = {1, 5, 1})
    /* renamed from: androidx.constraintlayout.compose.a$c */
    public static final class c extends Lambda implements Function2<C71362a, Object, C71362a> {

        /* renamed from: d */
        public static final c f20206d = new c();

        public c() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C71362a invoke(@NotNull C71362a arrayOf, @NotNull Object other) {
            Intrinsics.checkNotNullParameter(arrayOf, "$this$arrayOf");
            Intrinsics.checkNotNullParameter(other, "other");
            arrayOf.m223185i0(null);
            arrayOf.m223186j(null);
            C71362a c71362aM223187j0 = arrayOf.m223187j0(other);
            Intrinsics.checkNotNullExpressionValue(c71362aM223187j0, "topToTop(other)");
            return c71362aM223187j0;
        }
    }

    /* compiled from: ConstraintScopeCommon.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00000\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lt2/a;", "", "other", "kotlin.jvm.PlatformType", "<anonymous>", "(Lt2/a;Ljava/lang/Object;)Lt2/a;"}, m122961k = 3, m122962mv = {1, 5, 1})
    /* renamed from: androidx.constraintlayout.compose.a$d */
    public static final class d extends Lambda implements Function2<C71362a, Object, C71362a> {

        /* renamed from: d */
        public static final d f20207d = new d();

        public d() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C71362a invoke(@NotNull C71362a arrayOf, @NotNull Object other) {
            Intrinsics.checkNotNullParameter(arrayOf, "$this$arrayOf");
            Intrinsics.checkNotNullParameter(other, "other");
            arrayOf.m223187j0(null);
            arrayOf.m223186j(null);
            C71362a c71362aM223185i0 = arrayOf.m223185i0(other);
            Intrinsics.checkNotNullExpressionValue(c71362aM223185i0, "topToBottom(other)");
            return c71362aM223185i0;
        }
    }

    /* compiled from: ConstraintScopeCommon.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00000\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lt2/a;", "", "other", "kotlin.jvm.PlatformType", "<anonymous>", "(Lt2/a;Ljava/lang/Object;)Lt2/a;"}, m122961k = 3, m122962mv = {1, 5, 1})
    /* renamed from: androidx.constraintlayout.compose.a$e */
    public static final class e extends Lambda implements Function2<C71362a, Object, C71362a> {

        /* renamed from: d */
        public static final e f20208d = new e();

        public e() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C71362a invoke(@NotNull C71362a arrayOf, @NotNull Object other) {
            Intrinsics.checkNotNullParameter(arrayOf, "$this$arrayOf");
            Intrinsics.checkNotNullParameter(other, "other");
            arrayOf.m223194n(null);
            arrayOf.m223186j(null);
            C71362a c71362aM223196o = arrayOf.m223196o(other);
            Intrinsics.checkNotNullExpressionValue(c71362aM223196o, "bottomToTop(other)");
            return c71362aM223196o;
        }
    }

    /* compiled from: ConstraintScopeCommon.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00000\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lt2/a;", "", "other", "kotlin.jvm.PlatformType", "<anonymous>", "(Lt2/a;Ljava/lang/Object;)Lt2/a;"}, m122961k = 3, m122962mv = {1, 5, 1})
    /* renamed from: androidx.constraintlayout.compose.a$f */
    public static final class f extends Lambda implements Function2<C71362a, Object, C71362a> {

        /* renamed from: d */
        public static final f f20209d = new f();

        public f() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C71362a invoke(@NotNull C71362a arrayOf, @NotNull Object other) {
            Intrinsics.checkNotNullParameter(arrayOf, "$this$arrayOf");
            Intrinsics.checkNotNullParameter(other, "other");
            arrayOf.m223196o(null);
            arrayOf.m223186j(null);
            C71362a c71362aM223194n = arrayOf.m223194n(other);
            Intrinsics.checkNotNullExpressionValue(c71362aM223194n, "bottomToBottom(other)");
            return c71362aM223194n;
        }
    }

    /* compiled from: ConstraintScopeCommon.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\n \u0005*\u0004\u0018\u00010\u00000\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"Lt2/a;", "", "other", "Ll2/t;", "layoutDirection", "kotlin.jvm.PlatformType", "<anonymous>", "(Lt2/a;Ljava/lang/Object;Ll2/t;)Lt2/a;"}, m122961k = 3, m122962mv = {1, 5, 1})
    /* renamed from: androidx.constraintlayout.compose.a$g */
    public static final class g extends Lambda implements Function3<C71362a, Object, EnumC42771t, C71362a> {

        /* renamed from: d */
        public static final g f20210d = new g();

        public g() {
            super(3);
        }

        @Override // kotlin.jvm.functions.Function3
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C71362a invoke(@NotNull C71362a arrayOf, @NotNull Object other, @NotNull EnumC42771t layoutDirection) {
            Intrinsics.checkNotNullParameter(arrayOf, "$this$arrayOf");
            Intrinsics.checkNotNullParameter(other, "other");
            Intrinsics.checkNotNullParameter(layoutDirection, "layoutDirection");
            C3650a.f20200a.m15594c(arrayOf, layoutDirection);
            C71362a c71362aM223147F = arrayOf.m223147F(other);
            Intrinsics.checkNotNullExpressionValue(c71362aM223147F, "leftToLeft(other)");
            return c71362aM223147F;
        }
    }

    /* compiled from: ConstraintScopeCommon.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\n \u0005*\u0004\u0018\u00010\u00000\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"Lt2/a;", "", "other", "Ll2/t;", "layoutDirection", "kotlin.jvm.PlatformType", "<anonymous>", "(Lt2/a;Ljava/lang/Object;Ll2/t;)Lt2/a;"}, m122961k = 3, m122962mv = {1, 5, 1})
    /* renamed from: androidx.constraintlayout.compose.a$h */
    public static final class h extends Lambda implements Function3<C71362a, Object, EnumC42771t, C71362a> {

        /* renamed from: d */
        public static final h f20211d = new h();

        public h() {
            super(3);
        }

        @Override // kotlin.jvm.functions.Function3
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C71362a invoke(@NotNull C71362a arrayOf, @NotNull Object other, @NotNull EnumC42771t layoutDirection) {
            Intrinsics.checkNotNullParameter(arrayOf, "$this$arrayOf");
            Intrinsics.checkNotNullParameter(other, "other");
            Intrinsics.checkNotNullParameter(layoutDirection, "layoutDirection");
            C3650a.f20200a.m15594c(arrayOf, layoutDirection);
            C71362a c71362aM223148G = arrayOf.m223148G(other);
            Intrinsics.checkNotNullExpressionValue(c71362aM223148G, "leftToRight(other)");
            return c71362aM223148G;
        }
    }

    /* compiled from: ConstraintScopeCommon.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\n \u0005*\u0004\u0018\u00010\u00000\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"Lt2/a;", "", "other", "Ll2/t;", "layoutDirection", "kotlin.jvm.PlatformType", "<anonymous>", "(Lt2/a;Ljava/lang/Object;Ll2/t;)Lt2/a;"}, m122961k = 3, m122962mv = {1, 5, 1})
    /* renamed from: androidx.constraintlayout.compose.a$i */
    public static final class i extends Lambda implements Function3<C71362a, Object, EnumC42771t, C71362a> {

        /* renamed from: d */
        public static final i f20212d = new i();

        public i() {
            super(3);
        }

        @Override // kotlin.jvm.functions.Function3
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C71362a invoke(@NotNull C71362a arrayOf, @NotNull Object other, @NotNull EnumC42771t layoutDirection) {
            Intrinsics.checkNotNullParameter(arrayOf, "$this$arrayOf");
            Intrinsics.checkNotNullParameter(other, "other");
            Intrinsics.checkNotNullParameter(layoutDirection, "layoutDirection");
            C3650a.f20200a.m15595d(arrayOf, layoutDirection);
            C71362a c71362aM223156O = arrayOf.m223156O(other);
            Intrinsics.checkNotNullExpressionValue(c71362aM223156O, "rightToLeft(other)");
            return c71362aM223156O;
        }
    }

    /* compiled from: ConstraintScopeCommon.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\n \u0005*\u0004\u0018\u00010\u00000\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"Lt2/a;", "", "other", "Ll2/t;", "layoutDirection", "kotlin.jvm.PlatformType", "<anonymous>", "(Lt2/a;Ljava/lang/Object;Ll2/t;)Lt2/a;"}, m122961k = 3, m122962mv = {1, 5, 1})
    /* renamed from: androidx.constraintlayout.compose.a$j */
    public static final class j extends Lambda implements Function3<C71362a, Object, EnumC42771t, C71362a> {

        /* renamed from: d */
        public static final j f20213d = new j();

        public j() {
            super(3);
        }

        @Override // kotlin.jvm.functions.Function3
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C71362a invoke(@NotNull C71362a arrayOf, @NotNull Object other, @NotNull EnumC42771t layoutDirection) {
            Intrinsics.checkNotNullParameter(arrayOf, "$this$arrayOf");
            Intrinsics.checkNotNullParameter(other, "other");
            Intrinsics.checkNotNullParameter(layoutDirection, "layoutDirection");
            C3650a.f20200a.m15595d(arrayOf, layoutDirection);
            C71362a c71362aM223157P = arrayOf.m223157P(other);
            Intrinsics.checkNotNullExpressionValue(c71362aM223157P, "rightToRight(other)");
            return c71362aM223157P;
        }
    }

    /* renamed from: c */
    public final void m15594c(C71362a c71362a, EnumC42771t enumC42771t) {
        c71362a.m223147F(null);
        c71362a.m223148G(null);
        int i14 = a.f20204a[enumC42771t.ordinal()];
        if (i14 == 1) {
            c71362a.m223181g0(null);
            c71362a.m223179f0(null);
        } else {
            if (i14 != 2) {
                return;
            }
            c71362a.m223207x(null);
            c71362a.m223206w(null);
        }
    }

    /* renamed from: d */
    public final void m15595d(C71362a c71362a, EnumC42771t enumC42771t) {
        c71362a.m223156O(null);
        c71362a.m223157P(null);
        int i14 = a.f20204a[enumC42771t.ordinal()];
        if (i14 == 1) {
            c71362a.m223207x(null);
            c71362a.m223206w(null);
        } else {
            if (i14 != 2) {
                return;
            }
            c71362a.m223181g0(null);
            c71362a.m223179f0(null);
        }
    }

    @NotNull
    /* renamed from: e */
    public final Function2<C71362a, Object, C71362a>[][] m15596e() {
        return horizontalAnchorFunctions;
    }

    @NotNull
    /* renamed from: f */
    public final Function3<C71362a, Object, EnumC42771t, C71362a>[][] m15597f() {
        return verticalAnchorFunctions;
    }

    /* renamed from: g */
    public final int m15598g(int index, @NotNull EnumC42771t layoutDirection) {
        Intrinsics.checkNotNullParameter(layoutDirection, "layoutDirection");
        return index >= 0 ? index : layoutDirection == EnumC42771t.Ltr ? index + 2 : (-index) - 1;
    }
}
