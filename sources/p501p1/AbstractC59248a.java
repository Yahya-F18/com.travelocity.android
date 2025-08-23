package p501p1;

import androidx.compose.p019ui.layout.AbstractC3290a;
import androidx.compose.p019ui.layout.C3293b;
import androidx.compose.p019ui.layout.C3336q;
import androidx.compose.p019ui.node.AbstractC3386l;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21062h;

/* compiled from: LayoutNodeAlignmentLines.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0010%\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0010\u001a\u00020\u000b*\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\nH$¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\bJ\u000f\u0010\u0013\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0013\u0010\bJ\r\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\bJ\u001e\u0010\u0017\u001a\u00020\u0015*\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0015H$ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\"\u0010(\u001a\u00020!8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010+\u001a\u00020!8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010#\u001a\u0004\b)\u0010%\"\u0004\b*\u0010'R\"\u0010.\u001a\u00020!8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010#\u001a\u0004\b,\u0010%\"\u0004\b-\u0010'R\"\u00102\u001a\u00020!8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b/\u0010#\u001a\u0004\b0\u0010%\"\u0004\b1\u0010'R\"\u00105\u001a\u00020!8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010#\u001a\u0004\b3\u0010%\"\u0004\b4\u0010'R\"\u00108\u001a\u00020!8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b$\u0010#\u001a\u0004\b6\u0010%\"\u0004\b7\u0010'R\u0018\u00109\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u001eR \u0010<\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010;R\u0014\u0010>\u001a\u00020!8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b=\u0010%R\u0014\u0010@\u001a\u00020!8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b?\u0010%R$\u0010B\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t*\u00020\u000e8$X¤\u0004¢\u0006\u0006\u001a\u0004\b/\u0010A\u0082\u0001\u0002CD\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006E"}, m122960d2 = {"Lp1/a;", "", "Lp1/b;", "alignmentLinesOwner", "<init>", "(Lp1/b;)V", "", "o", "()V", "", "Landroidx/compose/ui/layout/a;", "", "h", "()Ljava/util/Map;", "Landroidx/compose/ui/node/l;", "alignmentLine", "i", "(Landroidx/compose/ui/node/l;Landroidx/compose/ui/layout/a;)I", "n", "p", "m", "Ld1/g;", "position", "d", "(Landroidx/compose/ui/node/l;J)J", "initialPosition", "initialCoordinator", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/layout/a;ILandroidx/compose/ui/node/l;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lp1/b;", PhoneLaunchActivity.TAG, "()Lp1/b;", "", "b", "Z", "g", "()Z", "setDirty$ui_release", "(Z)V", "dirty", "getUsedDuringParentMeasurement$ui_release", "u", "usedDuringParentMeasurement", "l", "t", "usedDuringParentLayout", "e", "getPreviousUsedDuringParentLayout$ui_release", "q", "previousUsedDuringParentLayout", "getUsedByModifierMeasurement$ui_release", "s", "usedByModifierMeasurement", "getUsedByModifierLayout$ui_release", "r", "usedByModifierLayout", "queryOwner", "", "Ljava/util/Map;", "alignmentLineMap", "j", "queried", "k", "required", "(Landroidx/compose/ui/node/l;)Ljava/util/Map;", "alignmentLinesMap", "Lp1/b0;", "Lp1/g0;", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: p1.a */
/* loaded from: classes.dex */
public abstract class AbstractC59248a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC59251b alignmentLinesOwner;

    /* renamed from: b, reason: from kotlin metadata */
    public boolean dirty;

    /* renamed from: c, reason: from kotlin metadata */
    public boolean usedDuringParentMeasurement;

    /* renamed from: d, reason: from kotlin metadata */
    public boolean usedDuringParentLayout;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean previousUsedDuringParentLayout;

    /* renamed from: f, reason: from kotlin metadata */
    public boolean usedByModifierMeasurement;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean usedByModifierLayout;

    /* renamed from: h, reason: from kotlin metadata */
    public InterfaceC59251b queryOwner;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Map<AbstractC3290a, Integer> alignmentLineMap;

    /* compiled from: LayoutNodeAlignmentLines.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lp1/b;", "childOwner", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lp1/b;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: p1.a$a */
    public static final class a extends Lambda implements Function1<InterfaceC59251b, Unit> {
        public a() {
            super(1);
        }

        /* renamed from: a */
        public final void m185237a(@NotNull InterfaceC59251b interfaceC59251b) {
            if (interfaceC59251b.mo14451G()) {
                if (interfaceC59251b.mo14482v().getDirty()) {
                    interfaceC59251b.mo14450D0();
                }
                Map map = interfaceC59251b.mo14482v().alignmentLineMap;
                AbstractC59248a abstractC59248a = AbstractC59248a.this;
                for (Map.Entry entry : map.entrySet()) {
                    abstractC59248a.m185218c((AbstractC3290a) entry.getKey(), ((Number) entry.getValue()).intValue(), interfaceC59251b.mo14457L0());
                }
                AbstractC3386l wrappedBy = interfaceC59251b.mo14457L0().getWrappedBy();
                Intrinsics.m123812g(wrappedBy);
                while (!Intrinsics.m123810e(wrappedBy, AbstractC59248a.this.getAlignmentLinesOwner().mo14457L0())) {
                    Set<AbstractC3290a> setKeySet = AbstractC59248a.this.mo185220e(wrappedBy).keySet();
                    AbstractC59248a abstractC59248a2 = AbstractC59248a.this;
                    for (AbstractC3290a abstractC3290a : setKeySet) {
                        abstractC59248a2.m185218c(abstractC3290a, abstractC59248a2.mo185224i(wrappedBy, abstractC3290a), wrappedBy);
                    }
                    wrappedBy = wrappedBy.getWrappedBy();
                    Intrinsics.m123812g(wrappedBy);
                }
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC59251b interfaceC59251b) {
            m185237a(interfaceC59251b);
            return Unit.f159932a;
        }
    }

    public /* synthetic */ AbstractC59248a(InterfaceC59251b interfaceC59251b, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC59251b);
    }

    /* renamed from: c */
    public final void m185218c(AbstractC3290a alignmentLine, int initialPosition, AbstractC3386l initialCoordinator) {
        float f14 = initialPosition;
        long jM61909a = C21062h.m61909a(f14, f14);
        while (true) {
            jM61909a = mo185219d(initialCoordinator, jM61909a);
            initialCoordinator = initialCoordinator.getWrappedBy();
            Intrinsics.m123812g(initialCoordinator);
            if (Intrinsics.m123810e(initialCoordinator, this.alignmentLinesOwner.mo14457L0())) {
                break;
            } else if (mo185220e(initialCoordinator).containsKey(alignmentLine)) {
                float fMo185224i = mo185224i(initialCoordinator, alignmentLine);
                jM61909a = C21062h.m61909a(fMo185224i, fMo185224i);
            }
        }
        int iRound = Math.round(alignmentLine instanceof C3336q ? C21061g.m61897n(jM61909a) : C21061g.m61896m(jM61909a));
        Map<AbstractC3290a, Integer> map = this.alignmentLineMap;
        if (map.containsKey(alignmentLine)) {
            iRound = C3293b.m13971c(alignmentLine, ((Number) C41077t.m123591k(this.alignmentLineMap, alignmentLine)).intValue(), iRound);
        }
        map.put(alignmentLine, Integer.valueOf(iRound));
    }

    /* renamed from: d */
    public abstract long mo185219d(@NotNull AbstractC3386l abstractC3386l, long j14);

    @NotNull
    /* renamed from: e */
    public abstract Map<AbstractC3290a, Integer> mo185220e(@NotNull AbstractC3386l abstractC3386l);

    @NotNull
    /* renamed from: f, reason: from getter */
    public final InterfaceC59251b getAlignmentLinesOwner() {
        return this.alignmentLinesOwner;
    }

    /* renamed from: g, reason: from getter */
    public final boolean getDirty() {
        return this.dirty;
    }

    @NotNull
    /* renamed from: h */
    public final Map<AbstractC3290a, Integer> m185223h() {
        return this.alignmentLineMap;
    }

    /* renamed from: i */
    public abstract int mo185224i(@NotNull AbstractC3386l abstractC3386l, @NotNull AbstractC3290a abstractC3290a);

    /* renamed from: j */
    public final boolean m185225j() {
        return this.usedDuringParentMeasurement || this.previousUsedDuringParentLayout || this.usedByModifierMeasurement || this.usedByModifierLayout;
    }

    /* renamed from: k */
    public final boolean m185226k() {
        m185230o();
        return this.queryOwner != null;
    }

    /* renamed from: l, reason: from getter */
    public final boolean getUsedDuringParentLayout() {
        return this.usedDuringParentLayout;
    }

    /* renamed from: m */
    public final void m185228m() {
        this.dirty = true;
        InterfaceC59251b interfaceC59251bMo14483y0 = this.alignmentLinesOwner.mo14483y0();
        if (interfaceC59251bMo14483y0 == null) {
            return;
        }
        if (this.usedDuringParentMeasurement) {
            interfaceC59251bMo14483y0.mo14481m0();
        } else if (this.previousUsedDuringParentLayout || this.usedDuringParentLayout) {
            interfaceC59251bMo14483y0.requestLayout();
        }
        if (this.usedByModifierMeasurement) {
            this.alignmentLinesOwner.mo14481m0();
        }
        if (this.usedByModifierLayout) {
            this.alignmentLinesOwner.requestLayout();
        }
        interfaceC59251bMo14483y0.mo14482v().m185228m();
    }

    /* renamed from: n */
    public final void m185229n() {
        this.alignmentLineMap.clear();
        this.alignmentLinesOwner.mo14474c1(new a());
        this.alignmentLineMap.putAll(mo185220e(this.alignmentLinesOwner.mo14457L0()));
        this.dirty = false;
    }

    /* renamed from: o */
    public final void m185230o() {
        InterfaceC59251b interfaceC59251b;
        AbstractC59248a abstractC59248aMo14482v;
        AbstractC59248a abstractC59248aMo14482v2;
        if (m185225j()) {
            interfaceC59251b = this.alignmentLinesOwner;
        } else {
            InterfaceC59251b interfaceC59251bMo14483y0 = this.alignmentLinesOwner.mo14483y0();
            if (interfaceC59251bMo14483y0 == null) {
                return;
            }
            interfaceC59251b = interfaceC59251bMo14483y0.mo14482v().queryOwner;
            if (interfaceC59251b == null || !interfaceC59251b.mo14482v().m185225j()) {
                InterfaceC59251b interfaceC59251b2 = this.queryOwner;
                if (interfaceC59251b2 == null || interfaceC59251b2.mo14482v().m185225j()) {
                    return;
                }
                InterfaceC59251b interfaceC59251bMo14483y02 = interfaceC59251b2.mo14483y0();
                if (interfaceC59251bMo14483y02 != null && (abstractC59248aMo14482v2 = interfaceC59251bMo14483y02.mo14482v()) != null) {
                    abstractC59248aMo14482v2.m185230o();
                }
                InterfaceC59251b interfaceC59251bMo14483y03 = interfaceC59251b2.mo14483y0();
                interfaceC59251b = (interfaceC59251bMo14483y03 == null || (abstractC59248aMo14482v = interfaceC59251bMo14483y03.mo14482v()) == null) ? null : abstractC59248aMo14482v.queryOwner;
            }
        }
        this.queryOwner = interfaceC59251b;
    }

    /* renamed from: p */
    public final void m185231p() {
        this.dirty = true;
        this.usedDuringParentMeasurement = false;
        this.previousUsedDuringParentLayout = false;
        this.usedDuringParentLayout = false;
        this.usedByModifierMeasurement = false;
        this.usedByModifierLayout = false;
        this.queryOwner = null;
    }

    /* renamed from: q */
    public final void m185232q(boolean z14) {
        this.previousUsedDuringParentLayout = z14;
    }

    /* renamed from: r */
    public final void m185233r(boolean z14) {
        this.usedByModifierLayout = z14;
    }

    /* renamed from: s */
    public final void m185234s(boolean z14) {
        this.usedByModifierMeasurement = z14;
    }

    /* renamed from: t */
    public final void m185235t(boolean z14) {
        this.usedDuringParentLayout = z14;
    }

    /* renamed from: u */
    public final void m185236u(boolean z14) {
        this.usedDuringParentMeasurement = z14;
    }

    public AbstractC59248a(InterfaceC59251b interfaceC59251b) {
        this.alignmentLinesOwner = interfaceC59251b;
        this.dirty = true;
        this.alignmentLineMap = new HashMap();
    }
}
