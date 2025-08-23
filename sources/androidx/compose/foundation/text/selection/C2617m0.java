package androidx.compose.foundation.text.selection;

import androidx.collection.AbstractC1781u;
import androidx.collection.C1756h0;
import androidx.collection.C1783v;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import cu3.C20691b;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41067j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p723x0.C81234l;
import p723x0.InterfaceC81233k;
import p723x0.InterfaceC81235m;

/* compiled from: SelectionRegistrarImpl.kt */
@Metadata(m122959d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u0000 o2\u00020\u0001:\u0001#B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u00122\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0005J2\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001fJB\u0010#\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u00182\u0006\u0010!\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016ø\u0001\u0000¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u000bH\u0016¢\u0006\u0004\b%\u0010\u0006J\u0017\u0010&\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\b&\u0010\u0005R\"\u0010,\u001a\u00020\u001c8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00070-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010.R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\u0007008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u00101R\u001a\u00106\u001a\u000603j\u0002`48\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u00105R0\u0010=\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b\u0018\u0001078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000e\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<RB\u0010E\u001a\"\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u000b\u0018\u00010>8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR6\u0010L\u001a\u0016\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b\u0018\u00010F8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b&\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KRN\u0010S\u001a.\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001c\u0018\u00010M8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\t\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR*\u0010Z\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010T8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR0\u0010^\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b\u0018\u0001078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b[\u00108\u001a\u0004\b\\\u0010:\"\u0004\b]\u0010<R0\u0010b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b\u0018\u0001078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b_\u00108\u001a\u0004\b`\u0010:\"\u0004\ba\u0010<R7\u0010k\u001a\b\u0012\u0004\u0012\u00020d0c2\f\u0010e\u001a\b\u0012\u0004\u0012\u00020d0c8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bf\u0010g\u001a\u0004\b?\u0010h\"\u0004\bi\u0010jR\u001a\u0010n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00128@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bl\u0010mR\u001a\u0010p\u001a\b\u0012\u0004\u0012\u00020\u00070c8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bo\u0010h\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006q"}, m122960d2 = {"Landroidx/compose/foundation/text/selection/m0;", "Landroidx/compose/foundation/text/selection/k0;", "", "initialIncrementId", "<init>", "(J)V", "()V", "Landroidx/compose/foundation/text/selection/o;", "selectable", "h", "(Landroidx/compose/foundation/text/selection/o;)Landroidx/compose/foundation/text/selection/o;", "", "b", "(Landroidx/compose/foundation/text/selection/o;)V", "e", "()J", "Landroidx/compose/ui/layout/w;", "containerLayoutCoordinates", "", "w", "(Landroidx/compose/ui/layout/w;)Ljava/util/List;", "selectableId", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "layoutCoordinates", "Ld1/g;", "startPosition", "Landroidx/compose/foundation/text/selection/w;", "adjustment", "", "isInTouchMode", "i", "(Landroidx/compose/ui/layout/w;JLandroidx/compose/foundation/text/selection/w;Z)V", "newPosition", "previousPosition", "isStartHandle", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/layout/w;JJZLandroidx/compose/foundation/text/selection/w;Z)Z", "d", "g", "Z", "getSorted$foundation_release", "()Z", "setSorted$foundation_release", "(Z)V", "sorted", "", "Ljava/util/List;", "_selectables", "Landroidx/collection/h0;", "Landroidx/collection/h0;", "_selectableMap", "Ljava/util/concurrent/atomic/AtomicLong;", "Landroidx/compose/foundation/AtomicLong;", "Ljava/util/concurrent/atomic/AtomicLong;", "incrementId", "Lkotlin/Function1;", "Lkotlin/jvm/functions/Function1;", "getOnPositionChangeCallback$foundation_release", "()Lkotlin/jvm/functions/Function1;", "p", "(Lkotlin/jvm/functions/Function1;)V", "onPositionChangeCallback", "Lkotlin/Function4;", PhoneLaunchActivity.TAG, "Lkotlin/jvm/functions/Function4;", "getOnSelectionUpdateStartCallback$foundation_release", "()Lkotlin/jvm/functions/Function4;", "u", "(Lkotlin/jvm/functions/Function4;)V", "onSelectionUpdateStartCallback", "Lkotlin/Function2;", "Lkotlin/jvm/functions/Function2;", "getOnSelectionUpdateSelectAll$foundation_release", "()Lkotlin/jvm/functions/Function2;", "t", "(Lkotlin/jvm/functions/Function2;)V", "onSelectionUpdateSelectAll", "Lkotlin/Function6;", "Lkotlin/jvm/functions/Function6;", "getOnSelectionUpdateCallback$foundation_release", "()Lkotlin/jvm/functions/Function6;", "r", "(Lkotlin/jvm/functions/Function6;)V", "onSelectionUpdateCallback", "Lkotlin/Function0;", "Lkotlin/jvm/functions/Function0;", "getOnSelectionUpdateEndCallback$foundation_release", "()Lkotlin/jvm/functions/Function0;", "s", "(Lkotlin/jvm/functions/Function0;)V", "onSelectionUpdateEndCallback", "j", "getOnSelectableChangeCallback$foundation_release", "q", "onSelectableChangeCallback", "k", "getAfterSelectableUnsubscribe$foundation_release", "o", "afterSelectableUnsubscribe", "Landroidx/collection/u;", "Landroidx/compose/foundation/text/selection/q;", "<set-?>", "l", "Ln0/i1;", "()Landroidx/collection/u;", Defaults.ABLY_VERSION_PARAM, "(Landroidx/collection/u;)V", "subselections", "n", "()Ljava/util/List;", "selectables", "m", "selectableMap", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.text.selection.m0 */
/* loaded from: classes.dex */
public final class C2617m0 implements InterfaceC2613k0 {

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: n */
    public static final int f13470n = 8;

    /* renamed from: o */
    @NotNull
    public static final InterfaceC81233k<C2617m0, Long> f13471o = C81234l.m256829a(a.f13484d, b.f13485d);

    /* renamed from: a, reason: from kotlin metadata */
    public boolean sorted;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final List<InterfaceC2620o> _selectables;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C1756h0<InterfaceC2620o> _selectableMap;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public AtomicLong incrementId;

    /* renamed from: e, reason: from kotlin metadata */
    public Function1<? super Long, Unit> onPositionChangeCallback;

    /* renamed from: f, reason: from kotlin metadata */
    public Function4<? super Boolean, ? super InterfaceC3348w, ? super C21061g, ? super InterfaceC2636w, Unit> onSelectionUpdateStartCallback;

    /* renamed from: g, reason: from kotlin metadata */
    public Function2<? super Boolean, ? super Long, Unit> onSelectionUpdateSelectAll;

    /* renamed from: h, reason: from kotlin metadata */
    public Function6<? super Boolean, ? super InterfaceC3348w, ? super C21061g, ? super C21061g, ? super Boolean, ? super InterfaceC2636w, Boolean> onSelectionUpdateCallback;

    /* renamed from: i, reason: from kotlin metadata */
    public Function0<Unit> onSelectionUpdateEndCallback;

    /* renamed from: j, reason: from kotlin metadata */
    public Function1<? super Long, Unit> onSelectableChangeCallback;

    /* renamed from: k, reason: from kotlin metadata */
    public Function1<? super Long, Unit> afterSelectableUnsubscribe;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 subselections;

    /* compiled from: SelectionRegistrarImpl.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lx0/m;", "Landroidx/compose/foundation/text/selection/m0;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx0/m;Landroidx/compose/foundation/text/selection/m0;)Ljava/lang/Long;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.selection.m0$a */
    public static final class a extends Lambda implements Function2<InterfaceC81235m, C2617m0, Long> {

        /* renamed from: d */
        public static final a f13484d = new a();

        public a() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Long invoke(@NotNull InterfaceC81235m interfaceC81235m, @NotNull C2617m0 c2617m0) {
            return Long.valueOf(c2617m0.incrementId.get());
        }
    }

    /* compiled from: SelectionRegistrarImpl.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "Landroidx/compose/foundation/text/selection/m0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)Landroidx/compose/foundation/text/selection/m0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.selection.m0$b */
    public static final class b extends Lambda implements Function1<Long, C2617m0> {

        /* renamed from: d */
        public static final b f13485d = new b();

        public b() {
            super(1);
        }

        /* renamed from: a */
        public final C2617m0 m10202a(long j14) {
            return new C2617m0(j14, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ C2617m0 invoke(Long l14) {
            return m10202a(l14.longValue());
        }
    }

    /* compiled from: SelectionRegistrarImpl.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Landroidx/compose/foundation/text/selection/m0$c;", "", "<init>", "()V", "Lx0/k;", "Landroidx/compose/foundation/text/selection/m0;", "", "Saver", "Lx0/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lx0/k;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.selection.m0$c, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final InterfaceC81233k<C2617m0, Long> m10203a() {
            return C2617m0.f13471o;
        }

        public Companion() {
        }
    }

    /* compiled from: SelectionRegistrarImpl.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0001\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0004"}, m122960d2 = {"Landroidx/compose/foundation/text/selection/o;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "", "(Landroidx/compose/foundation/text/selection/o;Landroidx/compose/foundation/text/selection/o;)Ljava/lang/Integer;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.text.selection.m0$d */
    public static final class d extends Lambda implements Function2<InterfaceC2620o, InterfaceC2620o, Integer> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC3348w f13486d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC3348w interfaceC3348w) {
            super(2);
            this.f13486d = interfaceC3348w;
        }

        @Override // kotlin.jvm.functions.Function2
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke(@NotNull InterfaceC2620o interfaceC2620o, @NotNull InterfaceC2620o interfaceC2620o2) {
            InterfaceC3348w interfaceC3348wMo10177r = interfaceC2620o.mo10177r();
            InterfaceC3348w interfaceC3348wMo10177r2 = interfaceC2620o2.mo10177r();
            long jMo14058s0 = interfaceC3348wMo10177r != null ? this.f13486d.mo14058s0(interfaceC3348wMo10177r, C21061g.INSTANCE.m61908c()) : C21061g.INSTANCE.m61908c();
            long jMo14058s02 = interfaceC3348wMo10177r2 != null ? this.f13486d.mo14058s0(interfaceC3348wMo10177r2, C21061g.INSTANCE.m61908c()) : C21061g.INSTANCE.m61908c();
            return Integer.valueOf(C21061g.m61897n(jMo14058s0) == C21061g.m61897n(jMo14058s02) ? C20691b.m60631d(Float.valueOf(C21061g.m61896m(jMo14058s0)), Float.valueOf(C21061g.m61896m(jMo14058s02))) : C20691b.m60631d(Float.valueOf(C21061g.m61897n(jMo14058s0)), Float.valueOf(C21061g.m61897n(jMo14058s02))));
        }
    }

    public /* synthetic */ C2617m0(long j14, DefaultConstructorMarker defaultConstructorMarker) {
        this(j14);
    }

    /* renamed from: x */
    public static final int m10189x(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    @Override // androidx.compose.foundation.text.selection.InterfaceC2613k0
    /* renamed from: a */
    public void mo10157a(long selectableId) {
        this.sorted = false;
        Function1<? super Long, Unit> function1 = this.onPositionChangeCallback;
        if (function1 != null) {
            function1.invoke(Long.valueOf(selectableId));
        }
    }

    @Override // androidx.compose.foundation.text.selection.InterfaceC2613k0
    /* renamed from: b */
    public void mo10158b(@NotNull InterfaceC2620o selectable) {
        if (this._selectableMap.m6246b(selectable.mo10173i())) {
            this._selectables.remove(selectable);
            this._selectableMap.m6090p(selectable.mo10173i());
            Function1<? super Long, Unit> function1 = this.afterSelectableUnsubscribe;
            if (function1 != null) {
                function1.invoke(Long.valueOf(selectable.mo10173i()));
            }
        }
    }

    @Override // androidx.compose.foundation.text.selection.InterfaceC2613k0
    /* renamed from: c */
    public boolean mo10159c(@NotNull InterfaceC3348w layoutCoordinates, long newPosition, long previousPosition, boolean isStartHandle, @NotNull InterfaceC2636w adjustment, boolean isInTouchMode) {
        Function6<? super Boolean, ? super InterfaceC3348w, ? super C21061g, ? super C21061g, ? super Boolean, ? super InterfaceC2636w, Boolean> function6 = this.onSelectionUpdateCallback;
        if (function6 != null) {
            return function6.mo10115p(Boolean.valueOf(isInTouchMode), layoutCoordinates, C21061g.m61887d(newPosition), C21061g.m61887d(previousPosition), Boolean.valueOf(isStartHandle), adjustment).booleanValue();
        }
        return true;
    }

    @Override // androidx.compose.foundation.text.selection.InterfaceC2613k0
    /* renamed from: d */
    public void mo10160d() {
        Function0<Unit> function0 = this.onSelectionUpdateEndCallback;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // androidx.compose.foundation.text.selection.InterfaceC2613k0
    /* renamed from: e */
    public long mo10161e() {
        long andIncrement = this.incrementId.getAndIncrement();
        while (andIncrement == 0) {
            andIncrement = this.incrementId.getAndIncrement();
        }
        return andIncrement;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.foundation.text.selection.InterfaceC2613k0
    @NotNull
    /* renamed from: f */
    public AbstractC1781u<Selection> mo10162f() {
        return (AbstractC1781u) this.subselections.getValue();
    }

    @Override // androidx.compose.foundation.text.selection.InterfaceC2613k0
    /* renamed from: g */
    public void mo10163g(long selectableId) {
        Function1<? super Long, Unit> function1 = this.onSelectableChangeCallback;
        if (function1 != null) {
            function1.invoke(Long.valueOf(selectableId));
        }
    }

    @Override // androidx.compose.foundation.text.selection.InterfaceC2613k0
    @NotNull
    /* renamed from: h */
    public InterfaceC2620o mo10164h(@NotNull InterfaceC2620o selectable) {
        if (selectable.mo10173i() == 0) {
            throw new IllegalArgumentException(("The selectable contains an invalid id: " + selectable.mo10173i()).toString());
        }
        if (!this._selectableMap.m6246b(selectable.mo10173i())) {
            this._selectableMap.m6093s(selectable.mo10173i(), selectable);
            this._selectables.add(selectable);
            this.sorted = false;
            return selectable;
        }
        throw new IllegalArgumentException(("Another selectable with the id: " + selectable + ".selectableId has already subscribed.").toString());
    }

    @Override // androidx.compose.foundation.text.selection.InterfaceC2613k0
    /* renamed from: i */
    public void mo10165i(@NotNull InterfaceC3348w layoutCoordinates, long startPosition, @NotNull InterfaceC2636w adjustment, boolean isInTouchMode) {
        Function4<? super Boolean, ? super InterfaceC3348w, ? super C21061g, ? super InterfaceC2636w, Unit> function4 = this.onSelectionUpdateStartCallback;
        if (function4 != null) {
            function4.invoke(Boolean.valueOf(isInTouchMode), layoutCoordinates, C21061g.m61887d(startPosition), adjustment);
        }
    }

    @NotNull
    /* renamed from: m */
    public final AbstractC1781u<InterfaceC2620o> m10190m() {
        return this._selectableMap;
    }

    @NotNull
    /* renamed from: n */
    public final List<InterfaceC2620o> m10191n() {
        return this._selectables;
    }

    /* renamed from: o */
    public final void m10192o(Function1<? super Long, Unit> function1) {
        this.afterSelectableUnsubscribe = function1;
    }

    /* renamed from: p */
    public final void m10193p(Function1<? super Long, Unit> function1) {
        this.onPositionChangeCallback = function1;
    }

    /* renamed from: q */
    public final void m10194q(Function1<? super Long, Unit> function1) {
        this.onSelectableChangeCallback = function1;
    }

    /* renamed from: r */
    public final void m10195r(Function6<? super Boolean, ? super InterfaceC3348w, ? super C21061g, ? super C21061g, ? super Boolean, ? super InterfaceC2636w, Boolean> function6) {
        this.onSelectionUpdateCallback = function6;
    }

    /* renamed from: s */
    public final void m10196s(Function0<Unit> function0) {
        this.onSelectionUpdateEndCallback = function0;
    }

    /* renamed from: t */
    public final void m10197t(Function2<? super Boolean, ? super Long, Unit> function2) {
        this.onSelectionUpdateSelectAll = function2;
    }

    /* renamed from: u */
    public final void m10198u(Function4<? super Boolean, ? super InterfaceC3348w, ? super C21061g, ? super InterfaceC2636w, Unit> function4) {
        this.onSelectionUpdateStartCallback = function4;
    }

    /* renamed from: v */
    public void m10199v(@NotNull AbstractC1781u<Selection> abstractC1781u) {
        this.subselections.setValue(abstractC1781u);
    }

    @NotNull
    /* renamed from: w */
    public final List<InterfaceC2620o> m10200w(@NotNull InterfaceC3348w containerLayoutCoordinates) {
        if (!this.sorted) {
            List<InterfaceC2620o> list = this._selectables;
            final d dVar = new d(containerLayoutCoordinates);
            C41067j.m123543D(list, new Comparator() { // from class: androidx.compose.foundation.text.selection.l0
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return C2617m0.m10189x(dVar, obj, obj2);
                }
            });
            this.sorted = true;
        }
        return m10191n();
    }

    public C2617m0(long j14) {
        this._selectables = new ArrayList();
        this._selectableMap = C1783v.m6260c();
        this.incrementId = new AtomicLong(j14);
        this.subselections = C53513x2.m167685f(C1783v.m6258a(), null, 2, null);
    }

    public C2617m0() {
        this(1L);
    }
}
