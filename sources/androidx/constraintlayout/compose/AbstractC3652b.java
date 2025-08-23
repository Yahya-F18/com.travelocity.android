package androidx.constraintlayout.compose;

import androidx.constraintlayout.compose.AbstractC3668j;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.SpacingElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p608t2.C71362a;

/* compiled from: ConstraintScopeCommon.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b \u0018\u00002\u00020\u0001B)\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0004H&¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0014\u0010\u0015R&\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0016R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018\u0082\u0002\u000b\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001¨\u0006\u0019"}, m122960d2 = {"Landroidx/constraintlayout/compose/b;", "Landroidx/constraintlayout/compose/f0;", "", "Lkotlin/Function1;", "Landroidx/constraintlayout/compose/n0;", "", "tasks", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "<init>", "(Ljava/util/List;I)V", "state", "Lt2/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/constraintlayout/compose/n0;)Lt2/a;", "Landroidx/constraintlayout/compose/j$b;", "anchor", "Ll2/h;", SpacingElement.JSON_PROPERTY_MARGIN, "goneMargin", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/constraintlayout/compose/j$b;FF)V", "Ljava/util/List;", "b", "I", "compose_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: androidx.constraintlayout.compose.b */
/* loaded from: classes.dex */
public abstract class AbstractC3652b implements InterfaceC3661f0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final List<Function1<C3677n0, Unit>> tasks;

    /* renamed from: b, reason: from kotlin metadata */
    public final int index;

    /* compiled from: ConstraintScopeCommon.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/constraintlayout/compose/n0;", "state", "", "<anonymous>", "(Landroidx/constraintlayout/compose/n0;)V"}, m122961k = 3, m122962mv = {1, 5, 1})
    /* renamed from: androidx.constraintlayout.compose.b$a */
    public static final class a extends Lambda implements Function1<C3677n0, Unit> {

        /* renamed from: e */
        public final /* synthetic */ AbstractC3668j.HorizontalAnchor f20219e;

        /* renamed from: f */
        public final /* synthetic */ float f20220f;

        /* renamed from: g */
        public final /* synthetic */ float f20221g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC3668j.HorizontalAnchor horizontalAnchor, float f14, float f15) {
            super(1);
            this.f20219e = horizontalAnchor;
            this.f20220f = f14;
            this.f20221g = f15;
        }

        /* renamed from: a */
        public final void m15615a(@NotNull C3677n0 state) {
            Intrinsics.checkNotNullParameter(state, "state");
            C71362a c71362aMo15614c = AbstractC3652b.this.mo15614c(state);
            AbstractC3652b abstractC3652b = AbstractC3652b.this;
            AbstractC3668j.HorizontalAnchor horizontalAnchor = this.f20219e;
            C3650a.f20200a.m15596e()[abstractC3652b.index][horizontalAnchor.getIndex()].invoke(c71362aMo15614c, horizontalAnchor.getId()).mo223150I(C42759h.m134760k(this.f20220f)).m223152K(C42759h.m134760k(this.f20221g));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3677n0 c3677n0) {
            m15615a(c3677n0);
            return Unit.f159932a;
        }
    }

    public AbstractC3652b(@NotNull List<Function1<C3677n0, Unit>> tasks, int i14) {
        Intrinsics.checkNotNullParameter(tasks, "tasks");
        this.tasks = tasks;
        this.index = i14;
    }

    @Override // androidx.constraintlayout.compose.InterfaceC3661f0
    /* renamed from: a */
    public final void mo15613a(@NotNull AbstractC3668j.HorizontalAnchor anchor, float margin, float goneMargin) {
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        this.tasks.add(new a(anchor, margin, goneMargin));
    }

    @NotNull
    /* renamed from: c */
    public abstract C71362a mo15614c(@NotNull C3677n0 state);
}
