package androidx.constraintlayout.compose;

import androidx.constraintlayout.compose.AbstractC3668j;
import androidx.constraintlayout.compose.InterfaceC3691y;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p396l2.EnumC42771t;
import p608t2.C71362a;
import p608t2.C71366e;

/* compiled from: ConstrainScope.kt */
@Metadata(m122959d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b,\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\b\u0010\tJU\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\r2\b\b\u0003\u0010\u0013\u001a\u00020\u0012ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0014\u0010\u0015JU\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\r2\b\b\u0002\u0010\u001a\u001a\u00020\r2\b\b\u0002\u0010\u001b\u001a\u00020\r2\b\b\u0002\u0010\u001c\u001a\u00020\r2\b\b\u0003\u0010\u0013\u001a\u00020\u0012ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0097\u0001\u0010!\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00162\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0019\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u001a\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u001b\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\r2\b\b\u0002\u0010\u001c\u001a\u00020\r2\b\b\u0003\u0010\u001f\u001a\u00020\u00122\b\b\u0003\u0010 \u001a\u00020\u0012ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b!\u0010\"J\u001f\u0010%\u001a\u00020\u00072\u0006\u0010$\u001a\u00020#2\b\b\u0003\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b%\u0010&J\u001f\u0010'\u001a\u00020\u00072\u0006\u0010$\u001a\u00020#2\b\b\u0003\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b'\u0010&R\u001a\u0010\u0002\u001a\u00020\u00018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\b\u0010(\u001a\u0004\b)\u0010*R,\u00100\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00070,0+8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b%\u0010-\u001a\u0004\b.\u0010/R\u0017\u00105\u001a\u00020#8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0017\u0010\u000b\u001a\u0002068\u0006¢\u0006\f\n\u0004\b'\u00107\u001a\u0004\b8\u00109R\u0017\u0010<\u001a\u0002068\u0006¢\u0006\f\n\u0004\b:\u00107\u001a\u0004\b;\u00109R\u0017\u0010\u0017\u001a\u00020=8\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u0017\u0010\f\u001a\u0002068\u0006¢\u0006\f\n\u0004\bB\u00107\u001a\u0004\bB\u00109R\u0017\u0010D\u001a\u0002068\u0006¢\u0006\f\n\u0004\b)\u00107\u001a\u0004\bC\u00109R\u0017\u0010\u0018\u001a\u00020=8\u0006¢\u0006\f\n\u0004\b3\u0010?\u001a\u0004\b>\u0010AR\u0017\u0010I\u001a\u00020E8\u0006¢\u0006\f\n\u0004\b8\u0010F\u001a\u0004\bG\u0010HR*\u0010Q\u001a\u00020J2\u0006\u0010K\u001a\u00020J8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR*\u0010T\u001a\u00020J2\u0006\u0010K\u001a\u00020J8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010L\u001a\u0004\bR\u0010N\"\u0004\bS\u0010PR*\u0010[\u001a\u00020U2\u0006\u0010K\u001a\u00020U8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR*\u0010a\u001a\u00020\u00122\u0006\u0010K\u001a\u00020\u00128\u0006@FX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R*\u0010e\u001a\u00020\u00122\u0006\u0010K\u001a\u00020\u00128\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bb\u0010\\\u001a\u0004\bc\u0010^\"\u0004\bd\u0010`R*\u0010i\u001a\u00020\u00122\u0006\u0010K\u001a\u00020\u00128\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bf\u0010\\\u001a\u0004\bg\u0010^\"\u0004\bh\u0010`R3\u0010l\u001a\u00020\r2\u0006\u0010K\u001a\u00020\r8\u0006@FX\u0086\u000eø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0012\n\u0004\b!\u0010\\\u001a\u0004\bj\u0010^\"\u0004\bk\u0010`R3\u0010p\u001a\u00020\r2\u0006\u0010K\u001a\u00020\r8\u0006@FX\u0086\u000eø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0012\n\u0004\bm\u0010\\\u001a\u0004\bn\u0010^\"\u0004\bo\u0010`R3\u0010s\u001a\u00020\r2\u0006\u0010K\u001a\u00020\r8\u0006@FX\u0086\u000eø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0012\n\u0004\bS\u0010\\\u001a\u0004\bq\u0010^\"\u0004\br\u0010`R*\u0010w\u001a\u00020\u00122\u0006\u0010K\u001a\u00020\u00128\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bt\u0010\\\u001a\u0004\bu\u0010^\"\u0004\bv\u0010`R*\u0010z\u001a\u00020\u00122\u0006\u0010K\u001a\u00020\u00128\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bY\u0010\\\u001a\u0004\bx\u0010^\"\u0004\by\u0010`R*\u0010|\u001a\u00020\u00122\u0006\u0010K\u001a\u00020\u00128\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bO\u0010\\\u001a\u0004\b{\u0010^\"\u0004\bt\u0010`R+\u0010\u0080\u0001\u001a\u00020\u00122\u0006\u0010K\u001a\u00020\u00128\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b}\u0010\\\u001a\u0004\b~\u0010^\"\u0004\b\u007f\u0010`\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0081\u0001"}, m122960d2 = {"Landroidx/constraintlayout/compose/f;", "", "id", "<init>", "(Ljava/lang/Object;)V", "Landroidx/constraintlayout/compose/n0;", "state", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/n0;)V", "Landroidx/constraintlayout/compose/j$c;", "start", "end", "Ll2/h;", "startMargin", "endMargin", "startGoneMargin", "endGoneMargin", "", "bias", "n", "(Landroidx/constraintlayout/compose/j$c;Landroidx/constraintlayout/compose/j$c;FFFFF)V", "Landroidx/constraintlayout/compose/j$b;", "top", "bottom", "topMargin", "bottomMargin", "topGoneMargin", "bottomGoneMargin", "m", "(Landroidx/constraintlayout/compose/j$b;Landroidx/constraintlayout/compose/j$b;FFFFF)V", "horizontalBias", "verticalBias", "q", "(Landroidx/constraintlayout/compose/j$c;Landroidx/constraintlayout/compose/j$b;Landroidx/constraintlayout/compose/j$c;Landroidx/constraintlayout/compose/j$b;FFFFFFFFFF)V", "Landroidx/constraintlayout/compose/g;", "other", "b", "(Landroidx/constraintlayout/compose/g;F)V", "d", "Ljava/lang/Object;", "h", "()Ljava/lang/Object;", "", "Lkotlin/Function1;", "Ljava/util/List;", "k", "()Ljava/util/List;", "tasks", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroidx/constraintlayout/compose/g;", "i", "()Landroidx/constraintlayout/compose/g;", LocalState.JSON_PROPERTY_PARENT, "Landroidx/constraintlayout/compose/p0;", "Landroidx/constraintlayout/compose/p0;", "j", "()Landroidx/constraintlayout/compose/p0;", "e", "getAbsoluteLeft", "absoluteLeft", "Landroidx/constraintlayout/compose/f0;", PhoneLaunchActivity.TAG, "Landroidx/constraintlayout/compose/f0;", "l", "()Landroidx/constraintlayout/compose/f0;", "g", "getAbsoluteRight", "absoluteRight", "Landroidx/constraintlayout/compose/d;", "Landroidx/constraintlayout/compose/d;", "getBaseline", "()Landroidx/constraintlayout/compose/d;", "baseline", "Landroidx/constraintlayout/compose/y;", "value", "Landroidx/constraintlayout/compose/y;", "getWidth", "()Landroidx/constraintlayout/compose/y;", Defaults.ABLY_VERSION_PARAM, "(Landroidx/constraintlayout/compose/y;)V", OTUXParamsKeys.OT_UX_WIDTH, "getHeight", "s", OTUXParamsKeys.OT_UX_HEIGHT, "Landroidx/constraintlayout/compose/r0;", "Landroidx/constraintlayout/compose/r0;", "getVisibility", "()Landroidx/constraintlayout/compose/r0;", "u", "(Landroidx/constraintlayout/compose/r0;)V", "visibility", "F", "getAlpha", "()F", "setAlpha", "(F)V", "alpha", "o", "getScaleX", "setScaleX", "scaleX", "p", "getScaleY", "setScaleY", "scaleY", "getTranslationX-D9Ej5fM", "setTranslationX-0680j_4", "translationX", "r", "getTranslationY-D9Ej5fM", "setTranslationY-0680j_4", "translationY", "getTranslationZ-D9Ej5fM", "setTranslationZ-0680j_4", "translationZ", "t", "getPivotX", "setPivotX", "pivotX", "getPivotY", "setPivotY", "pivotY", "getHorizontalChainWeight", "horizontalChainWeight", "w", "getVerticalChainWeight", "setVerticalChainWeight", "verticalChainWeight", "compose_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: androidx.constraintlayout.compose.f */
/* loaded from: classes.dex */
public final class C3660f {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Object id;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final List<Function1<C3677n0, Unit>> tasks;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C3662g parent;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3681p0 start;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3681p0 absoluteLeft;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3661f0 top;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3681p0 end;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3681p0 absoluteRight;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3661f0 bottom;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3656d baseline;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public InterfaceC3691y width;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public InterfaceC3691y height;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public C3684r0 visibility;

    /* renamed from: n, reason: from kotlin metadata */
    public float alpha;

    /* renamed from: o, reason: from kotlin metadata */
    public float scaleX;

    /* renamed from: p, reason: from kotlin metadata */
    public float scaleY;

    /* renamed from: q, reason: from kotlin metadata */
    public float translationX;

    /* renamed from: r, reason: from kotlin metadata */
    public float translationY;

    /* renamed from: s, reason: from kotlin metadata */
    public float translationZ;

    /* renamed from: t, reason: from kotlin metadata */
    public float pivotX;

    /* renamed from: u, reason: from kotlin metadata */
    public float pivotY;

    /* renamed from: v, reason: from kotlin metadata */
    public float horizontalChainWeight;

    /* renamed from: w, reason: from kotlin metadata */
    public float verticalChainWeight;

    /* compiled from: ConstrainScope.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/constraintlayout/compose/n0;", "state", "", "<anonymous>", "(Landroidx/constraintlayout/compose/n0;)V"}, m122961k = 3, m122962mv = {1, 5, 1})
    /* renamed from: androidx.constraintlayout.compose.f$a */
    public static final class a extends Lambda implements Function1<C3677n0, Unit> {

        /* renamed from: e */
        public final /* synthetic */ InterfaceC3691y f20275e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC3691y interfaceC3691y) {
            super(1);
            this.f20275e = interfaceC3691y;
        }

        /* renamed from: a */
        public final void m15656a(@NotNull C3677n0 state) {
            Intrinsics.checkNotNullParameter(state, "state");
            state.m223233c(C3660f.this.getId()).m223144C(((C3692z) this.f20275e).m15803g(state));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3677n0 c3677n0) {
            m15656a(c3677n0);
            return Unit.f159932a;
        }
    }

    /* compiled from: ConstrainScope.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/constraintlayout/compose/n0;", "state", "", "<anonymous>", "(Landroidx/constraintlayout/compose/n0;)V"}, m122961k = 3, m122962mv = {1, 5, 1})
    /* renamed from: androidx.constraintlayout.compose.f$b */
    public static final class b extends Lambda implements Function1<C3677n0, Unit> {

        /* renamed from: e */
        public final /* synthetic */ float f20277e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(float f14) {
            super(1);
            this.f20277e = f14;
        }

        /* renamed from: a */
        public final void m15657a(@NotNull C3677n0 state) {
            Intrinsics.checkNotNullParameter(state, "state");
            state.m223233c(C3660f.this.getId()).m223166Y(this.f20277e);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3677n0 c3677n0) {
            m15657a(c3677n0);
            return Unit.f159932a;
        }
    }

    /* compiled from: ConstrainScope.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/constraintlayout/compose/n0;", "state", "", "<anonymous>", "(Landroidx/constraintlayout/compose/n0;)V"}, m122961k = 3, m122962mv = {1, 5, 1})
    /* renamed from: androidx.constraintlayout.compose.f$c */
    public static final class c extends Lambda implements Function1<C3677n0, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f20278d;

        /* renamed from: e */
        public final /* synthetic */ C3660f f20279e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(float f14, C3660f c3660f) {
            super(1);
            this.f20278d = f14;
            this.f20279e = c3660f;
        }

        /* renamed from: a */
        public final void m15658a(@NotNull C3677n0 state) {
            Intrinsics.checkNotNullParameter(state, "state");
            state.m223233c(this.f20279e.getId()).m223145D(state.m15740w() == EnumC42771t.Rtl ? 1 - this.f20278d : this.f20278d);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3677n0 c3677n0) {
            m15658a(c3677n0);
            return Unit.f159932a;
        }
    }

    /* compiled from: ConstrainScope.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/constraintlayout/compose/n0;", "state", "", "<anonymous>", "(Landroidx/constraintlayout/compose/n0;)V"}, m122961k = 3, m122962mv = {1, 5, 1})
    /* renamed from: androidx.constraintlayout.compose.f$d */
    public static final class d extends Lambda implements Function1<C3677n0, Unit> {

        /* renamed from: e */
        public final /* synthetic */ float f20281e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(float f14) {
            super(1);
            this.f20281e = f14;
        }

        /* renamed from: a */
        public final void m15659a(@NotNull C3677n0 state) {
            Intrinsics.checkNotNullParameter(state, "state");
            state.m223233c(C3660f.this.getId()).m223195n0(this.f20281e);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3677n0 c3677n0) {
            m15659a(c3677n0);
            return Unit.f159932a;
        }
    }

    /* compiled from: ConstrainScope.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/constraintlayout/compose/n0;", "state", "", "<anonymous>", "(Landroidx/constraintlayout/compose/n0;)V"}, m122961k = 3, m122962mv = {1, 5, 1})
    /* renamed from: androidx.constraintlayout.compose.f$e */
    public static final class e extends Lambda implements Function1<C3677n0, Unit> {

        /* renamed from: e */
        public final /* synthetic */ C3684r0 f20283e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C3684r0 c3684r0) {
            super(1);
            this.f20283e = c3684r0;
        }

        /* renamed from: a */
        public final void m15660a(@NotNull C3677n0 state) {
            Intrinsics.checkNotNullParameter(state, "state");
            C71362a c71362aM223233c = state.m223233c(C3660f.this.getId());
            C3684r0 c3684r0 = this.f20283e;
            c71362aM223233c.m223197o0(c3684r0.getSolverValue());
            if (Intrinsics.m123810e(c3684r0, C3684r0.INSTANCE.m15775b())) {
                c71362aM223233c.m223180g(0.0f);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3677n0 c3677n0) {
            m15660a(c3677n0);
            return Unit.f159932a;
        }
    }

    /* compiled from: ConstrainScope.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/constraintlayout/compose/n0;", "state", "", "<anonymous>", "(Landroidx/constraintlayout/compose/n0;)V"}, m122961k = 3, m122962mv = {1, 5, 1})
    /* renamed from: androidx.constraintlayout.compose.f$f */
    public static final class f extends Lambda implements Function1<C3677n0, Unit> {

        /* renamed from: e */
        public final /* synthetic */ InterfaceC3691y f20285e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(InterfaceC3691y interfaceC3691y) {
            super(1);
            this.f20285e = interfaceC3691y;
        }

        /* renamed from: a */
        public final void m15661a(@NotNull C3677n0 state) {
            Intrinsics.checkNotNullParameter(state, "state");
            state.m223233c(C3660f.this.getId()).m223199p0(((C3692z) this.f20285e).m15803g(state));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3677n0 c3677n0) {
            m15661a(c3677n0);
            return Unit.f159932a;
        }
    }

    public C3660f(@NotNull Object id4) {
        Intrinsics.checkNotNullParameter(id4, "id");
        this.id = id4;
        ArrayList arrayList = new ArrayList();
        this.tasks = arrayList;
        Integer PARENT = C71366e.f285957f;
        Intrinsics.checkNotNullExpressionValue(PARENT, "PARENT");
        this.parent = new C3662g(PARENT);
        this.start = new C3686t(id4, -2, arrayList);
        this.absoluteLeft = new C3686t(id4, 0, arrayList);
        this.top = new C3666i(id4, 0, arrayList);
        this.end = new C3686t(id4, -1, arrayList);
        this.absoluteRight = new C3686t(id4, 1, arrayList);
        this.bottom = new C3666i(id4, 1, arrayList);
        this.baseline = new C3664h(id4, arrayList);
        InterfaceC3691y.Companion bVar = InterfaceC3691y.INSTANCE;
        this.width = bVar.m15788d();
        this.height = bVar.m15788d();
        this.visibility = C3684r0.INSTANCE.m15776c();
        this.alpha = 1.0f;
        this.scaleX = 1.0f;
        this.scaleY = 1.0f;
        float f14 = 0;
        this.translationX = C42759h.m134762p(f14);
        this.translationY = C42759h.m134762p(f14);
        this.translationZ = C42759h.m134762p(f14);
        this.pivotX = 0.5f;
        this.pivotY = 0.5f;
        this.horizontalChainWeight = Float.NaN;
        this.verticalChainWeight = Float.NaN;
    }

    /* renamed from: c */
    public static /* synthetic */ void m15634c(C3660f c3660f, C3662g c3662g, float f14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            f14 = 0.5f;
        }
        c3660f.m15640b(c3662g, f14);
    }

    /* renamed from: e */
    public static /* synthetic */ void m15635e(C3660f c3660f, C3662g c3662g, float f14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            f14 = 0.5f;
        }
        c3660f.m15641d(c3662g, f14);
    }

    /* renamed from: o */
    public static /* synthetic */ void m15636o(C3660f c3660f, AbstractC3668j.HorizontalAnchor bVar, AbstractC3668j.HorizontalAnchor bVar2, float f14, float f15, float f16, float f17, float f18, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            f14 = C42759h.m134762p(0);
        }
        float f19 = f14;
        if ((i14 & 8) != 0) {
            f15 = C42759h.m134762p(0);
        }
        float f24 = f15;
        if ((i14 & 16) != 0) {
            f16 = C42759h.m134762p(0);
        }
        c3660f.m15649m(bVar, bVar2, f19, f24, f16, (i14 & 32) != 0 ? C42759h.m134762p(0) : f17, (i14 & 64) != 0 ? 0.5f : f18);
    }

    /* renamed from: p */
    public static /* synthetic */ void m15637p(C3660f c3660f, AbstractC3668j.VerticalAnchor cVar, AbstractC3668j.VerticalAnchor cVar2, float f14, float f15, float f16, float f17, float f18, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            f14 = C42759h.m134762p(0);
        }
        float f19 = f14;
        if ((i14 & 8) != 0) {
            f15 = C42759h.m134762p(0);
        }
        float f24 = f15;
        if ((i14 & 16) != 0) {
            f16 = C42759h.m134762p(0);
        }
        c3660f.m15650n(cVar, cVar2, f19, f24, f16, (i14 & 32) != 0 ? C42759h.m134762p(0) : f17, (i14 & 64) != 0 ? 0.5f : f18);
    }

    /* renamed from: a */
    public final void m15639a(@NotNull C3677n0 state) {
        Intrinsics.checkNotNullParameter(state, "state");
        Iterator<T> it = this.tasks.iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(state);
        }
    }

    /* renamed from: b */
    public final void m15640b(@NotNull C3662g other, float bias) {
        Intrinsics.checkNotNullParameter(other, "other");
        m15637p(this, other.getStart(), other.getEnd(), 0.0f, 0.0f, 0.0f, 0.0f, bias, 60, null);
    }

    /* renamed from: d */
    public final void m15641d(@NotNull C3662g other, float bias) {
        Intrinsics.checkNotNullParameter(other, "other");
        m15636o(this, other.getTop(), other.getBottom(), 0.0f, 0.0f, 0.0f, 0.0f, bias, 60, null);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final InterfaceC3661f0 getBottom() {
        return this.bottom;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final InterfaceC3681p0 getEnd() {
        return this.end;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final Object getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final C3662g getParent() {
        return this.parent;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final InterfaceC3681p0 getStart() {
        return this.start;
    }

    @NotNull
    /* renamed from: k */
    public final List<Function1<C3677n0, Unit>> m15647k() {
        return this.tasks;
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final InterfaceC3661f0 getTop() {
        return this.top;
    }

    /* renamed from: m */
    public final void m15649m(@NotNull AbstractC3668j.HorizontalAnchor top, @NotNull AbstractC3668j.HorizontalAnchor bottom, float topMargin, float bottomMargin, float topGoneMargin, float bottomGoneMargin, float bias) {
        Intrinsics.checkNotNullParameter(top, "top");
        Intrinsics.checkNotNullParameter(bottom, "bottom");
        this.top.mo15613a(top, topMargin, topGoneMargin);
        this.bottom.mo15613a(bottom, bottomMargin, bottomGoneMargin);
        this.tasks.add(new d(bias));
    }

    /* renamed from: n */
    public final void m15650n(@NotNull AbstractC3668j.VerticalAnchor start, @NotNull AbstractC3668j.VerticalAnchor end, float startMargin, float endMargin, float startGoneMargin, float endGoneMargin, float bias) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(end, "end");
        this.start.mo15623a(start, startMargin, startGoneMargin);
        this.end.mo15623a(end, endMargin, endGoneMargin);
        this.tasks.add(new c(bias, this));
    }

    /* renamed from: q */
    public final void m15651q(@NotNull AbstractC3668j.VerticalAnchor start, @NotNull AbstractC3668j.HorizontalAnchor top, @NotNull AbstractC3668j.VerticalAnchor end, @NotNull AbstractC3668j.HorizontalAnchor bottom, float startMargin, float topMargin, float endMargin, float bottomMargin, float startGoneMargin, float topGoneMargin, float endGoneMargin, float bottomGoneMargin, float horizontalBias, float verticalBias) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(top, "top");
        Intrinsics.checkNotNullParameter(end, "end");
        Intrinsics.checkNotNullParameter(bottom, "bottom");
        m15650n(start, end, startMargin, endMargin, startGoneMargin, endGoneMargin, horizontalBias);
        m15649m(top, bottom, topMargin, bottomMargin, topGoneMargin, bottomGoneMargin, verticalBias);
    }

    /* renamed from: s */
    public final void m15652s(@NotNull InterfaceC3691y value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.height = value;
        this.tasks.add(new a(value));
    }

    /* renamed from: t */
    public final void m15653t(float f14) {
        this.horizontalChainWeight = f14;
        this.tasks.add(new b(f14));
    }

    /* renamed from: u */
    public final void m15654u(@NotNull C3684r0 value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.visibility = value;
        this.tasks.add(new e(value));
    }

    /* renamed from: v */
    public final void m15655v(@NotNull InterfaceC3691y value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.width = value;
        this.tasks.add(new f(value));
    }
}
