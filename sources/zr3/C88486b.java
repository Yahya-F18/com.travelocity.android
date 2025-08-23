package zr3;

import androidx.compose.foundation.lazy.InterfaceC2135l;
import androidx.compose.foundation.lazy.InterfaceC2204q;
import androidx.compose.foundation.lazy.LazyListState;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.Iterator;
import ju3.C38171b;
import kotlin.C53493s2;
import kotlin.C76883b0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC76970z;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.C41123b;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: LazyList.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00126\u0010\u000b\u001a2\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0004¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0013J-\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00152\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u00172\u0006\u0010\u0019\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010 RD\u0010\u000b\u001a2\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010!R\u001a\u0010$\u001a\u00020\n8\u0016X\u0096D¢\u0006\f\n\u0004\b\u001a\u0010\"\u001a\u0004\b#\u0010\u001dR\u001d\u0010(\u001a\u0004\u0018\u00010\b8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010%\u001a\u0004\b&\u0010'R\u0014\u0010*\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010\u001dR\u0014\u0010,\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010\u001dR\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\b0-8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/R\u0014\u00102\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b1\u0010\u001d¨\u00063"}, m122960d2 = {"Lzr3/b;", "Lzr3/h;", "Landroidx/compose/foundation/lazy/LazyListState;", "lazyListState", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "layoutInfo", "Lzr3/i;", "item", "", "snapOffsetForItem", "<init>", "(Landroidx/compose/foundation/lazy/LazyListState;Lkotlin/jvm/functions/Function2;)V", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "d", "(I)I", "", "b", "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "", "velocity", "Lv/z;", "decayAnimationSpec", "maximumFlingDistance", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(FLv/z;F)I", "j", "()I", "k", "()F", "Landroidx/compose/foundation/lazy/LazyListState;", "Lkotlin/jvm/functions/Function2;", "I", "g", "startScrollOffset", "Ln0/d3;", "e", "()Lzr3/i;", "currentItem", PhoneLaunchActivity.TAG, "endScrollOffset", "h", "totalItemsCount", "Lkotlin/sequences/Sequence;", "m", "()Lkotlin/sequences/Sequence;", "visibleItems", "l", "itemCount", "lib_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: zr3.b */
/* loaded from: classes11.dex */
public final class C88486b extends AbstractC88492h {

    /* renamed from: e */
    public static final int f366282e = 0;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final LazyListState lazyListState;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function2<AbstractC88492h, SnapperLayoutItemInfo, Integer> snapOffsetForItem;

    /* renamed from: c, reason: from kotlin metadata */
    public final int startScrollOffset;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53426d3 currentItem;

    /* compiled from: LazyList.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Lzr3/i;", "g", "()Lzr3/i;"}, m122961k = 3, m122962mv = {1, 6, 0})
    /* renamed from: zr3.b$a */
    public static final class a extends Lambda implements Function0<SnapperLayoutItemInfo> {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final SnapperLayoutItemInfo invoke() {
            Sequence<SnapperLayoutItemInfo> sequenceM278333m = C88486b.this.m278333m();
            C88486b c88486b = C88486b.this;
            SnapperLayoutItemInfo snapperLayoutItemInfo = null;
            for (SnapperLayoutItemInfo snapperLayoutItemInfo2 : sequenceM278333m) {
                SnapperLayoutItemInfo snapperLayoutItemInfo3 = snapperLayoutItemInfo2;
                if (snapperLayoutItemInfo3.mo278337b() <= ((Number) c88486b.snapOffsetForItem.invoke(c88486b, snapperLayoutItemInfo3)).intValue()) {
                    snapperLayoutItemInfo = snapperLayoutItemInfo2;
                }
            }
            return snapperLayoutItemInfo;
        }
    }

    /* compiled from: LazyList.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 6, 0}, m122964xi = 48)
    /* renamed from: zr3.b$b */
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<InterfaceC2135l, C88487c> {

        /* renamed from: d */
        public static final b f366288d = new b();

        public b() {
            super(1, C88487c.class, "<init>", "<init>(Landroidx/compose/foundation/lazy/LazyListItemInfo;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public final C88487c invoke(@NotNull InterfaceC2135l p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            return new C88487c(p04);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C88486b(@NotNull LazyListState lazyListState, @NotNull Function2<? super AbstractC88492h, ? super SnapperLayoutItemInfo, Integer> snapOffsetForItem) {
        Intrinsics.checkNotNullParameter(lazyListState, "lazyListState");
        Intrinsics.checkNotNullParameter(snapOffsetForItem, "snapOffsetForItem");
        this.lazyListState = lazyListState;
        this.snapOffsetForItem = snapOffsetForItem;
        this.currentItem = C53493s2.m167617d(new a());
    }

    @Override // zr3.AbstractC88492h
    /* renamed from: a */
    public boolean mo278322a() {
        InterfaceC2135l interfaceC2135l = (InterfaceC2135l) CollectionsKt.m123306I0(this.lazyListState.m7718t().mo7673h());
        if (interfaceC2135l != null) {
            return interfaceC2135l.getIndex() < m278332l() - 1 || interfaceC2135l.getOffset() + interfaceC2135l.getSize() > mo278327f();
        }
        return false;
    }

    @Override // zr3.AbstractC88492h
    /* renamed from: b */
    public boolean mo278323b() {
        InterfaceC2135l interfaceC2135l = (InterfaceC2135l) CollectionsKt.firstOrNull(this.lazyListState.m7718t().mo7673h());
        if (interfaceC2135l != null) {
            return interfaceC2135l.getIndex() > 0 || interfaceC2135l.getOffset() < getStartScrollOffset();
        }
        return false;
    }

    @Override // zr3.AbstractC88492h
    /* renamed from: c */
    public int mo278324c(float velocity, @NotNull InterfaceC76970z<Float> decayAnimationSpec, float maximumFlingDistance) {
        Intrinsics.checkNotNullParameter(decayAnimationSpec, "decayAnimationSpec");
        SnapperLayoutItemInfo snapperLayoutItemInfoMo278326e = mo278326e();
        if (snapperLayoutItemInfoMo278326e == null) {
            return -1;
        }
        float fM278331k = m278331k();
        if (fM278331k <= 0.0f) {
            return snapperLayoutItemInfoMo278326e.mo278336a();
        }
        int iMo278325d = mo278325d(snapperLayoutItemInfoMo278326e.mo278336a());
        int iMo278325d2 = mo278325d(snapperLayoutItemInfoMo278326e.mo278336a() + 1);
        if (Math.abs(velocity) < 0.5f) {
            return C41123b.m123979q(Math.abs(iMo278325d) < Math.abs(iMo278325d2) ? snapperLayoutItemInfoMo278326e.mo278336a() : snapperLayoutItemInfoMo278326e.mo278336a() + 1, 0, m278332l() - 1);
        }
        float fM123978p = C41123b.m123978p(C76883b0.m240851a(decayAnimationSpec, 0.0f, velocity), -maximumFlingDistance, maximumFlingDistance);
        double d14 = fM278331k;
        int iM123979q = C41123b.m123979q(snapperLayoutItemInfoMo278326e.mo278336a() + C38171b.m114354c(((velocity < 0.0f ? C41123b.m123973k(fM123978p + iMo278325d2, 0.0f) : C41123b.m123968f(fM123978p + iMo278325d, 0.0f)) / d14) - (iMo278325d / d14)), 0, m278332l() - 1);
        C88494j c88494j = C88494j.f366338a;
        return iM123979q;
    }

    @Override // zr3.AbstractC88492h
    /* renamed from: d */
    public int mo278325d(int index) {
        SnapperLayoutItemInfo next;
        int iM114355d;
        int iIntValue;
        Iterator<SnapperLayoutItemInfo> it = m278333m().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (next.mo278336a() == index) {
                break;
            }
        }
        SnapperLayoutItemInfo snapperLayoutItemInfo = next;
        if (snapperLayoutItemInfo != null) {
            iM114355d = snapperLayoutItemInfo.mo278337b();
            iIntValue = this.snapOffsetForItem.invoke(this, snapperLayoutItemInfo).intValue();
        } else {
            SnapperLayoutItemInfo snapperLayoutItemInfoMo278326e = mo278326e();
            if (snapperLayoutItemInfoMo278326e == null) {
                return 0;
            }
            iM114355d = C38171b.m114355d((index - snapperLayoutItemInfoMo278326e.mo278336a()) * m278331k()) + snapperLayoutItemInfoMo278326e.mo278337b();
            iIntValue = this.snapOffsetForItem.invoke(this, snapperLayoutItemInfoMo278326e).intValue();
        }
        return iM114355d - iIntValue;
    }

    @Override // zr3.AbstractC88492h
    /* renamed from: e */
    public SnapperLayoutItemInfo mo278326e() {
        return (SnapperLayoutItemInfo) this.currentItem.getValue();
    }

    @Override // zr3.AbstractC88492h
    /* renamed from: f */
    public int mo278327f() {
        InterfaceC2204q interfaceC2204qM7718t = this.lazyListState.m7718t();
        return interfaceC2204qM7718t.getViewportEndOffset() - interfaceC2204qM7718t.getAfterContentPadding();
    }

    @Override // zr3.AbstractC88492h
    /* renamed from: g, reason: from getter */
    public int getStartScrollOffset() {
        return this.startScrollOffset;
    }

    @Override // zr3.AbstractC88492h
    /* renamed from: h */
    public int mo278329h() {
        return this.lazyListState.m7718t().getTotalItemsCount();
    }

    /* renamed from: j */
    public final int m278330j() {
        InterfaceC2204q interfaceC2204qM7718t = this.lazyListState.m7718t();
        if (interfaceC2204qM7718t.mo7673h().size() < 2) {
            return 0;
        }
        InterfaceC2135l interfaceC2135l = interfaceC2204qM7718t.mo7673h().get(0);
        return interfaceC2204qM7718t.mo7673h().get(1).getOffset() - (interfaceC2135l.getSize() + interfaceC2135l.getOffset());
    }

    /* renamed from: k */
    public final float m278331k() {
        Object next;
        InterfaceC2204q interfaceC2204qM7718t = this.lazyListState.m7718t();
        if (interfaceC2204qM7718t.mo7673h().isEmpty()) {
            return -1.0f;
        }
        Iterator<T> it = interfaceC2204qM7718t.mo7673h().iterator();
        Object next2 = null;
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int offset = ((InterfaceC2135l) next).getOffset();
                do {
                    Object next3 = it.next();
                    int offset2 = ((InterfaceC2135l) next3).getOffset();
                    if (offset > offset2) {
                        next = next3;
                        offset = offset2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        InterfaceC2135l interfaceC2135l = (InterfaceC2135l) next;
        if (interfaceC2135l == null) {
            return -1.0f;
        }
        Iterator<T> it4 = interfaceC2204qM7718t.mo7673h().iterator();
        if (it4.hasNext()) {
            next2 = it4.next();
            if (it4.hasNext()) {
                InterfaceC2135l interfaceC2135l2 = (InterfaceC2135l) next2;
                int offset3 = interfaceC2135l2.getOffset() + interfaceC2135l2.getSize();
                do {
                    Object next4 = it4.next();
                    InterfaceC2135l interfaceC2135l3 = (InterfaceC2135l) next4;
                    int offset4 = interfaceC2135l3.getOffset() + interfaceC2135l3.getSize();
                    if (offset3 < offset4) {
                        next2 = next4;
                        offset3 = offset4;
                    }
                } while (it4.hasNext());
            }
        }
        InterfaceC2135l interfaceC2135l4 = (InterfaceC2135l) next2;
        if (interfaceC2135l4 == null) {
            return -1.0f;
        }
        if (Math.max(interfaceC2135l.getOffset() + interfaceC2135l.getSize(), interfaceC2135l4.getOffset() + interfaceC2135l4.getSize()) - Math.min(interfaceC2135l.getOffset(), interfaceC2135l4.getOffset()) == 0) {
            return -1.0f;
        }
        return (r3 + m278330j()) / interfaceC2204qM7718t.mo7673h().size();
    }

    /* renamed from: l */
    public final int m278332l() {
        return this.lazyListState.m7718t().getTotalItemsCount();
    }

    @NotNull
    /* renamed from: m */
    public Sequence<SnapperLayoutItemInfo> m278333m() {
        return SequencesKt___SequencesKt.m130121A(CollectionsKt.m123333h0(this.lazyListState.m7718t().mo7673h()), b.f366288d);
    }
}
