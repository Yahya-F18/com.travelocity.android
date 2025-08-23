package androidx.compose.foundation.text;

import androidx.compose.foundation.gestures.EnumC1906c0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ListElement;
import java.util.List;
import kotlin.C53480p1;
import kotlin.C53493s2;
import kotlin.InterfaceC53429e1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p165d1.C21063i;
import p723x0.C81223a;
import p723x0.InterfaceC81233k;
import p723x0.InterfaceC81235m;
import p724x1.C81433t0;

/* compiled from: TextFieldScroll.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001c\b\u0001\u0018\u0000 .2\u00020\u0001:\u0001\"B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\t\b\u0016¢\u0006\u0004\b\u0006\u0010\bJ-\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0016ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019R+\u0010!\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R+\u0010$\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00048F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0014\u0010\u001c\u001a\u0004\b\"\u0010\u001e\"\u0004\b#\u0010 R\u0016\u0010&\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010%R(\u0010,\u001a\u00020\u00168\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u001d\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R+\u0010\t\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00028F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00062"}, m122960d2 = {"Landroidx/compose/foundation/text/t0;", "", "Landroidx/compose/foundation/gestures/c0;", "initialOrientation", "", "initial", "<init>", "(Landroidx/compose/foundation/gestures/c0;F)V", "()V", ListElement.JSON_PROPERTY_ORIENTATION, "Ld1/i;", "cursorRect", "", "containerSize", "textFieldSize", "", "j", "(Landroidx/compose/foundation/gestures/c0;Ld1/i;II)V", "cursorStart", "cursorEnd", "b", "(FFI)V", "Lx1/t0;", "selection", "e", "(J)I", "<set-?>", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ln0/e1;", "d", "()F", "h", "(F)V", "offset", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "maximum", "Ld1/i;", "previousCursorRect", "J", "getPreviousSelection-d9O1mEE", "()J", "i", "(J)V", "previousSelection", "Ln0/i1;", PhoneLaunchActivity.TAG, "()Landroidx/compose/foundation/gestures/c0;", "setOrientation", "(Landroidx/compose/foundation/gestures/c0;)V", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.text.t0 */
/* loaded from: classes.dex */
public final class C2641t0 {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: g */
    @NotNull
    public static final InterfaceC81233k<C2641t0, Object> f13687g = C81223a.m256787a(a.f13693d, b.f13694d);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53429e1 offset;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53429e1 maximum;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public C21063i previousCursorRect;

    /* renamed from: d, reason: from kotlin metadata */
    public long previousSelection;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 orientation;

    /* compiled from: TextFieldScroll.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lx0/m;", "Landroidx/compose/foundation/text/t0;", "it", "", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx0/m;Landroidx/compose/foundation/text/t0;)Ljava/util/List;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.t0$a */
    public static final class a extends Lambda implements Function2<InterfaceC81235m, C2641t0, List<? extends Object>> {

        /* renamed from: d */
        public static final a f13693d = new a();

        public a() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<Object> invoke(@NotNull InterfaceC81235m interfaceC81235m, @NotNull C2641t0 c2641t0) {
            return C41063f.m123530q(Float.valueOf(c2641t0.m10407d()), Boolean.valueOf(c2641t0.m10409f() == EnumC1906c0.Vertical));
        }
    }

    /* compiled from: TextFieldScroll.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"", "", "restored", "Landroidx/compose/foundation/text/t0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;)Landroidx/compose/foundation/text/t0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.t0$b */
    public static final class b extends Lambda implements Function1<List<? extends Object>, C2641t0> {

        /* renamed from: d */
        public static final b f13694d = new b();

        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C2641t0 invoke(@NotNull List<? extends Object> list) {
            Object obj = list.get(1);
            Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.Boolean");
            EnumC1906c0 enumC1906c0 = ((Boolean) obj).booleanValue() ? EnumC1906c0.Vertical : EnumC1906c0.Horizontal;
            Object obj2 = list.get(0);
            Intrinsics.m123813h(obj2, "null cannot be cast to non-null type kotlin.Float");
            return new C2641t0(enumC1906c0, ((Float) obj2).floatValue());
        }
    }

    /* compiled from: TextFieldScroll.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R#\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Landroidx/compose/foundation/text/t0$c;", "", "<init>", "()V", "Lx0/k;", "Landroidx/compose/foundation/text/t0;", "Saver", "Lx0/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lx0/k;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.t0$c, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final InterfaceC81233k<C2641t0, Object> m10416a() {
            return C2641t0.f13687g;
        }

        public Companion() {
        }
    }

    public C2641t0(@NotNull EnumC1906c0 enumC1906c0, float f14) {
        this.offset = C53480p1.m167583a(f14);
        this.maximum = C53480p1.m167583a(0.0f);
        this.previousCursorRect = C21063i.INSTANCE.m61942a();
        this.previousSelection = C81433t0.INSTANCE.m257772a();
        this.orientation = C53493s2.m167623j(enumC1906c0, C53493s2.m167633t());
    }

    /* renamed from: b */
    public final void m10405b(float cursorStart, float cursorEnd, int containerSize) {
        float fM10407d = m10407d();
        float f14 = containerSize;
        float f15 = fM10407d + f14;
        m10411h(m10407d() + ((cursorEnd <= f15 && (cursorStart >= fM10407d || cursorEnd - cursorStart <= f14)) ? (cursorStart >= fM10407d || cursorEnd - cursorStart > f14) ? 0.0f : cursorStart - fM10407d : cursorEnd - f15));
    }

    /* renamed from: c */
    public final float m10406c() {
        return this.maximum.mo12771a();
    }

    /* renamed from: d */
    public final float m10407d() {
        return this.offset.mo12771a();
    }

    /* renamed from: e */
    public final int m10408e(long selection) {
        return C81433t0.m257767n(selection) != C81433t0.m257767n(this.previousSelection) ? C81433t0.m257767n(selection) : C81433t0.m257762i(selection) != C81433t0.m257762i(this.previousSelection) ? C81433t0.m257762i(selection) : C81433t0.m257765l(selection);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: f */
    public final EnumC1906c0 m10409f() {
        return (EnumC1906c0) this.orientation.getValue();
    }

    /* renamed from: g */
    public final void m10410g(float f14) {
        this.maximum.mo12772k(f14);
    }

    /* renamed from: h */
    public final void m10411h(float f14) {
        this.offset.mo12772k(f14);
    }

    /* renamed from: i */
    public final void m10412i(long j14) {
        this.previousSelection = j14;
    }

    /* renamed from: j */
    public final void m10413j(@NotNull EnumC1906c0 orientation, @NotNull C21063i cursorRect, int containerSize, int textFieldSize) {
        float f14 = textFieldSize - containerSize;
        m10410g(f14);
        if (cursorRect.m61930o() != this.previousCursorRect.m61930o() || cursorRect.m61933r() != this.previousCursorRect.m61933r()) {
            boolean z14 = orientation == EnumC1906c0.Vertical;
            m10405b(z14 ? cursorRect.m61933r() : cursorRect.m61930o(), z14 ? cursorRect.m61924i() : cursorRect.m61931p(), containerSize);
            this.previousCursorRect = cursorRect;
        }
        m10411h(C41123b.m123978p(m10407d(), 0.0f, f14));
    }

    public /* synthetic */ C2641t0(EnumC1906c0 enumC1906c0, float f14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(enumC1906c0, (i14 & 2) != 0 ? 0.0f : f14);
    }

    public C2641t0() {
        this(EnumC1906c0.Vertical, 0.0f, 2, null);
    }
}
