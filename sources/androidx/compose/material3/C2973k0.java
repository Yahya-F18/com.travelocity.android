package androidx.compose.material3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import kotlin.C53473n2;
import kotlin.C53480p1;
import kotlin.C53513x2;
import kotlin.InterfaceC53429e1;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.ranges.ClosedFloatingPointRange;
import lu3.C45420c;
import org.jetbrains.annotations.NotNull;

/* compiled from: Slider.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0014\n\u0002\b.\b\u0007\u0018\u00002\u00020\u0001BG\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\n¢\u0006\u0004\b\f\u0010\rJ*\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\bH\u0000¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R*\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b\u001e\u0010%R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\n8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R+\u00100\u001a\u00020\u00022\u0006\u0010*\u001a\u00020\u00028B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b+\u0010-\"\u0004\b.\u0010/R+\u00103\u001a\u00020\u00022\u0006\u0010*\u001a\u00020\u00028B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b1\u0010,\u001a\u0004\b!\u0010-\"\u0004\b2\u0010/R0\u0010;\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\b\u0018\u0001048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u001a\u0010A\u001a\u00020<8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R+\u0010E\u001a\u00020\u00022\u0006\u0010*\u001a\u00020\u00028@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bB\u0010,\u001a\u0004\bC\u0010-\"\u0004\bD\u0010/R+\u0010I\u001a\u00020\u00022\u0006\u0010*\u001a\u00020\u00028@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bF\u0010,\u001a\u0004\bG\u0010-\"\u0004\bH\u0010/R+\u0010L\u001a\u00020\u00022\u0006\u0010*\u001a\u00020\u00028@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bJ\u0010,\u001a\u0004\bB\u0010-\"\u0004\bK\u0010/R+\u0010R\u001a\u00020\u00052\u0006\u0010*\u001a\u00020\u00058@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010 \"\u0004\bP\u0010QR+\u0010U\u001a\u00020\u00022\u0006\u0010*\u001a\u00020\u00028@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b7\u0010,\u001a\u0004\bS\u0010-\"\u0004\bT\u0010/R+\u0010X\u001a\u00020\u00022\u0006\u0010*\u001a\u00020\u00028@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b#\u0010,\u001a\u0004\bV\u0010-\"\u0004\bW\u0010/R+\u0010^\u001a\u00020\u00172\u0006\u0010*\u001a\u00020\u00178@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bV\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R&\u0010_\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\b048\u0000X\u0080\u0004¢\u0006\f\n\u0004\bS\u00106\u001a\u0004\bF\u00108R+\u0010\u000f\u001a\u00020\u00022\u0006\u0010*\u001a\u00020\u00028B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b`\u0010,\u001a\u0004\bJ\u0010-\"\u0004\ba\u0010/R+\u0010\u000e\u001a\u00020\u00022\u0006\u0010*\u001a\u00020\u00028B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bG\u0010,\u001a\u0004\bM\u0010-\"\u0004\bb\u0010/R$\u0010\u0003\u001a\u00020\u00022\u0006\u0010c\u001a\u00020\u00028F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b&\u0010-\"\u0004\bd\u0010/R$\u0010\u0004\u001a\u00020\u00022\u0006\u0010c\u001a\u00020\u00028F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010-\"\u0004\be\u0010/R\u0014\u0010f\u001a\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b5\u0010-R\u0014\u0010g\u001a\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b1\u0010-R\u0014\u0010h\u001a\u00020\u00058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b`\u0010 R\u0014\u0010i\u001a\u00020\u00058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b=\u0010 \u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006j"}, m122960d2 = {"Landroidx/compose/material3/k0;", "", "", "activeRangeStart", "activeRangeEnd", "", "steps", "Lkotlin/Function0;", "", "onValueChangeFinished", "Lkotlin/ranges/ClosedFloatingPointRange;", "valueRange", "<init>", "(FFILkotlin/jvm/functions/Function0;Lkotlin/ranges/ClosedFloatingPointRange;)V", "minPx", "maxPx", "Landroidx/compose/material3/e1;", "offset", "z", "(FFJ)J", "userValue", "y", "(FFF)F", "", "isStart", "x", "(ZF)V", "P", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "r", "()I", "b", "Lkotlin/jvm/functions/Function0;", "m", "()Lkotlin/jvm/functions/Function0;", "(Lkotlin/jvm/functions/Function0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lkotlin/ranges/ClosedFloatingPointRange;", Defaults.ABLY_VERSION_PARAM, "()Lkotlin/ranges/ClosedFloatingPointRange;", "<set-?>", "d", "Ln0/e1;", "()F", "D", "(F)V", "activeRangeStartState", "e", "B", "activeRangeEndState", "Lkotlin/Function1;", PhoneLaunchActivity.TAG, "Lkotlin/jvm/functions/Function1;", "l", "()Lkotlin/jvm/functions/Function1;", "H", "(Lkotlin/jvm/functions/Function1;)V", "onValueChange", "", "g", "[F", "s", "()[F", "tickFractions", "h", "u", "O", "trackHeight", "i", "q", "M", "startThumbWidth", "j", "E", "endThumbWidth", "k", "Ln0/f1;", "t", "N", "(I)V", "totalWidth", "o", "K", "rawOffsetStart", "n", "J", "rawOffsetEnd", "Ln0/i1;", "w", "()Z", "L", "(Z)V", "isRtl", "gestureEndAction", "p", "F", "G", "newVal", "C", "A", "coercedActiveRangeStartAsFraction", "coercedActiveRangeEndAsFraction", "startSteps", "endSteps", "material3_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material3.k0 */
/* loaded from: classes.dex */
public final class C2973k0 {

    /* renamed from: r */
    public static final int f17092r = 8;

    /* renamed from: a, reason: from kotlin metadata */
    public final int steps;

    /* renamed from: b, reason: from kotlin metadata */
    public Function0<Unit> onValueChangeFinished;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final ClosedFloatingPointRange<Float> valueRange;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53429e1 activeRangeStartState;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53429e1 activeRangeEndState;

    /* renamed from: f, reason: from kotlin metadata */
    public Function1<? super C2936e1, Unit> onValueChange;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final float[] tickFractions;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53429e1 trackHeight;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53429e1 startThumbWidth;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53429e1 endThumbWidth;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53434f1 totalWidth;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53429e1 rawOffsetStart;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53429e1 rawOffsetEnd;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 isRtl;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final Function1<Boolean, Unit> gestureEndAction;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53429e1 maxPx;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53429e1 minPx;

    /* compiled from: Slider.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Z)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material3.k0$a */
    public static final class a extends Lambda implements Function1<Boolean, Unit> {
        public a() {
            super(1);
        }

        /* renamed from: a */
        public final void m11943a(boolean z14) {
            Function0<Unit> function0M11929m = C2973k0.this.m11929m();
            if (function0M11929m != null) {
                function0M11929m.invoke();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m11943a(bool.booleanValue());
            return Unit.f159932a;
        }
    }

    public C2973k0() {
        this(0.0f, 0.0f, 0, null, null, 31, null);
    }

    /* renamed from: A */
    public final void m11901A(float f14) {
        m11902B(SliderKt.m11438D(C41123b.m123978p(f14, m11919c(), this.valueRange.mo123923k().floatValue()), this.tickFractions, this.valueRange.getStart().floatValue(), this.valueRange.mo123923k().floatValue()));
    }

    /* renamed from: B */
    public final void m11902B(float f14) {
        this.activeRangeEndState.mo12772k(f14);
    }

    /* renamed from: C */
    public final void m11903C(float f14) {
        m11904D(SliderKt.m11438D(C41123b.m123978p(f14, this.valueRange.getStart().floatValue(), m11917a()), this.tickFractions, this.valueRange.getStart().floatValue(), this.valueRange.mo123923k().floatValue()));
    }

    /* renamed from: D */
    public final void m11904D(float f14) {
        this.activeRangeStartState.mo12772k(f14);
    }

    /* renamed from: E */
    public final void m11905E(float f14) {
        this.endThumbWidth.mo12772k(f14);
    }

    /* renamed from: F */
    public final void m11906F(float f14) {
        this.maxPx.mo12772k(f14);
    }

    /* renamed from: G */
    public final void m11907G(float f14) {
        this.minPx.mo12772k(f14);
    }

    /* renamed from: H */
    public final void m11908H(Function1<? super C2936e1, Unit> function1) {
        this.onValueChange = function1;
    }

    /* renamed from: I */
    public final void m11909I(Function0<Unit> function0) {
        this.onValueChangeFinished = function0;
    }

    /* renamed from: J */
    public final void m11910J(float f14) {
        this.rawOffsetEnd.mo12772k(f14);
    }

    /* renamed from: K */
    public final void m11911K(float f14) {
        this.rawOffsetStart.mo12772k(f14);
    }

    /* renamed from: L */
    public final void m11912L(boolean z14) {
        this.isRtl.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: M */
    public final void m11913M(float f14) {
        this.startThumbWidth.mo12772k(f14);
    }

    /* renamed from: N */
    public final void m11914N(int i14) {
        this.totalWidth.setIntValue(i14);
    }

    /* renamed from: O */
    public final void m11915O(float f14) {
        this.trackHeight.mo12772k(f14);
    }

    /* renamed from: P */
    public final void m11916P() {
        float f14 = 2;
        float fMax = Math.max(m11936t() - (m11924h() / f14), 0.0f);
        float fMin = Math.min(m11933q() / f14, fMax);
        if (m11927k() == fMin && m11926j() == fMax) {
            return;
        }
        m11907G(fMin);
        m11906F(fMax);
        m11911K(m11941y(m11927k(), m11926j(), m11919c()));
        m11910J(m11941y(m11927k(), m11926j(), m11917a()));
    }

    /* renamed from: a */
    public final float m11917a() {
        return m11918b();
    }

    /* renamed from: b */
    public final float m11918b() {
        return this.activeRangeEndState.mo12771a();
    }

    /* renamed from: c */
    public final float m11919c() {
        return m11920d();
    }

    /* renamed from: d */
    public final float m11920d() {
        return this.activeRangeStartState.mo12771a();
    }

    /* renamed from: e */
    public final float m11921e() {
        return SliderKt.m11459t(this.valueRange.getStart().floatValue(), this.valueRange.mo123923k().floatValue(), m11917a());
    }

    /* renamed from: f */
    public final float m11922f() {
        return SliderKt.m11459t(this.valueRange.getStart().floatValue(), this.valueRange.mo123923k().floatValue(), m11919c());
    }

    /* renamed from: g */
    public final int m11923g() {
        return (int) Math.floor(this.steps * (1.0f - m11922f()));
    }

    /* renamed from: h */
    public final float m11924h() {
        return this.endThumbWidth.mo12771a();
    }

    @NotNull
    /* renamed from: i */
    public final Function1<Boolean, Unit> m11925i() {
        return this.gestureEndAction;
    }

    /* renamed from: j */
    public final float m11926j() {
        return this.maxPx.mo12771a();
    }

    /* renamed from: k */
    public final float m11927k() {
        return this.minPx.mo12771a();
    }

    /* renamed from: l */
    public final Function1<C2936e1, Unit> m11928l() {
        return this.onValueChange;
    }

    /* renamed from: m */
    public final Function0<Unit> m11929m() {
        return this.onValueChangeFinished;
    }

    /* renamed from: n */
    public final float m11930n() {
        return this.rawOffsetEnd.mo12771a();
    }

    /* renamed from: o */
    public final float m11931o() {
        return this.rawOffsetStart.mo12771a();
    }

    /* renamed from: p */
    public final int m11932p() {
        return (int) Math.floor(this.steps * m11921e());
    }

    /* renamed from: q */
    public final float m11933q() {
        return this.startThumbWidth.mo12771a();
    }

    /* renamed from: r, reason: from getter */
    public final int getSteps() {
        return this.steps;
    }

    @NotNull
    /* renamed from: s, reason: from getter */
    public final float[] getTickFractions() {
        return this.tickFractions;
    }

    /* renamed from: t */
    public final int m11936t() {
        return this.totalWidth.getIntValue();
    }

    /* renamed from: u */
    public final float m11937u() {
        return this.trackHeight.mo12771a();
    }

    @NotNull
    /* renamed from: v */
    public final ClosedFloatingPointRange<Float> m11938v() {
        return this.valueRange;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: w */
    public final boolean m11939w() {
        return ((Boolean) this.isRtl.getValue()).booleanValue();
    }

    /* renamed from: x */
    public final void m11940x(boolean isStart, float offset) {
        long jM11446g;
        if (isStart) {
            m11911K(m11931o() + offset);
            m11910J(m11941y(m11927k(), m11926j(), m11917a()));
            float fM11930n = m11930n();
            jM11446g = SliderKt.m11446g(SliderKt.m11438D(C41123b.m123978p(m11931o(), m11927k(), fM11930n), this.tickFractions, m11927k(), m11926j()), fM11930n);
        } else {
            m11910J(m11930n() + offset);
            m11911K(m11941y(m11927k(), m11926j(), m11919c()));
            float fM11931o = m11931o();
            jM11446g = SliderKt.m11446g(fM11931o, SliderKt.m11438D(C41123b.m123978p(m11930n(), fM11931o, m11926j()), this.tickFractions, m11927k(), m11926j()));
        }
        long jM11942z = m11942z(m11927k(), m11926j(), jM11446g);
        if (C2936e1.m11696e(jM11942z, SliderKt.m11446g(m11919c(), m11917a()))) {
            return;
        }
        Function1<? super C2936e1, Unit> function1 = this.onValueChange;
        if (function1 == null) {
            m11903C(C2936e1.m11698g(jM11942z));
            m11901A(C2936e1.m11697f(jM11942z));
        } else if (function1 != null) {
            function1.invoke(C2936e1.m11693b(jM11942z));
        }
    }

    /* renamed from: y */
    public final float m11941y(float minPx, float maxPx, float userValue) {
        return SliderKt.m11465z(this.valueRange.getStart().floatValue(), this.valueRange.mo123923k().floatValue(), userValue, minPx, maxPx);
    }

    /* renamed from: z */
    public final long m11942z(float minPx, float maxPx, long offset) {
        return SliderKt.m11435A(minPx, maxPx, offset, this.valueRange.getStart().floatValue(), this.valueRange.mo123923k().floatValue());
    }

    public C2973k0(float f14, float f15, int i14, Function0<Unit> function0, @NotNull ClosedFloatingPointRange<Float> closedFloatingPointRange) {
        this.steps = i14;
        this.onValueChangeFinished = function0;
        this.valueRange = closedFloatingPointRange;
        this.activeRangeStartState = C53480p1.m167583a(f14);
        this.activeRangeEndState = C53480p1.m167583a(f15);
        this.tickFractions = SliderKt.m11439E(i14);
        this.trackHeight = C53480p1.m167583a(0.0f);
        this.startThumbWidth = C53480p1.m167583a(0.0f);
        this.endThumbWidth = C53480p1.m167583a(0.0f);
        this.totalWidth = C53473n2.m167575a(0);
        this.rawOffsetStart = C53480p1.m167583a(0.0f);
        this.rawOffsetEnd = C53480p1.m167583a(0.0f);
        this.isRtl = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
        this.gestureEndAction = new a();
        this.maxPx = C53480p1.m167583a(0.0f);
        this.minPx = C53480p1.m167583a(0.0f);
    }

    public /* synthetic */ C2973k0(float f14, float f15, int i14, Function0 function0, ClosedFloatingPointRange closedFloatingPointRange, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? 0.0f : f14, (i15 & 2) != 0 ? 1.0f : f15, (i15 & 4) != 0 ? 0 : i14, (i15 & 8) != 0 ? null : function0, (i15 & 16) != 0 ? C45420c.m143229b(0.0f, 1.0f) : closedFloatingPointRange);
    }
}
