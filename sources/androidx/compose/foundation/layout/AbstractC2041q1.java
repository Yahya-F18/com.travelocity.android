package androidx.compose.foundation.layout;

import androidx.compose.foundation.layout.AbstractC2000e;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.AbstractC3290a;
import androidx.compose.p019ui.layout.InterfaceC3330n0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import p396l2.InterfaceC42755d;
import p501p1.InterfaceC59313z0;

/* compiled from: RowColumnImpl.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0001\u0002\u0007\b¨\u0006\t"}, m122960d2 = {"Landroidx/compose/foundation/layout/q1;", "Lp1/z0;", "Landroidx/compose/ui/Modifier$a;", "<init>", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "Landroidx/compose/foundation/layout/q1$a;", "Landroidx/compose/foundation/layout/q1$b;", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.layout.q1 */
/* loaded from: classes.dex */
public abstract class AbstractC2041q1 extends Modifier.AbstractC3066a implements InterfaceC59313z0 {

    /* compiled from: RowColumnImpl.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\u00020\t*\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR.\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Landroidx/compose/foundation/layout/q1$a;", "Landroidx/compose/foundation/layout/q1;", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/n0;", "", "block", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "Ll2/d;", "", "parentData", "modifyParentData", "(Ll2/d;Ljava/lang/Object;)Ljava/lang/Object;", "d", "Lkotlin/jvm/functions/Function1;", "getBlock", "()Lkotlin/jvm/functions/Function1;", "H1", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.layout.q1$a */
    public static final class a extends AbstractC2041q1 {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public Function1<? super InterfaceC3330n0, Integer> block;

        public a(@NotNull Function1<? super InterfaceC3330n0, Integer> function1) {
            super(null);
            this.block = function1;
        }

        /* renamed from: H1 */
        public final void m7553H1(@NotNull Function1<? super InterfaceC3330n0, Integer> function1) {
            this.block = function1;
        }

        @Override // p501p1.InterfaceC59313z0
        @NotNull
        public Object modifyParentData(@NotNull InterfaceC42755d interfaceC42755d, Object obj) {
            RowColumnParentData rowColumnParentData = obj instanceof RowColumnParentData ? (RowColumnParentData) obj : null;
            if (rowColumnParentData == null) {
                rowColumnParentData = new RowColumnParentData(0.0f, false, null, null, 15, null);
            }
            rowColumnParentData.m7525e(AbstractC2050u.INSTANCE.m7616a(new AbstractC2000e.Block(this.block)));
            return rowColumnParentData;
        }
    }

    /* compiled from: RowColumnImpl.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\u0007*\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0005¨\u0006\u0010"}, m122960d2 = {"Landroidx/compose/foundation/layout/q1$b;", "Landroidx/compose/foundation/layout/q1;", "Landroidx/compose/ui/layout/a;", "alignmentLine", "<init>", "(Landroidx/compose/ui/layout/a;)V", "Ll2/d;", "", "parentData", "modifyParentData", "(Ll2/d;Ljava/lang/Object;)Ljava/lang/Object;", "d", "Landroidx/compose/ui/layout/a;", "getAlignmentLine", "()Landroidx/compose/ui/layout/a;", "H1", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.layout.q1$b */
    public static final class b extends AbstractC2041q1 {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public AbstractC3290a alignmentLine;

        public b(@NotNull AbstractC3290a abstractC3290a) {
            super(null);
            this.alignmentLine = abstractC3290a;
        }

        /* renamed from: H1 */
        public final void m7554H1(@NotNull AbstractC3290a abstractC3290a) {
            this.alignmentLine = abstractC3290a;
        }

        @Override // p501p1.InterfaceC59313z0
        @NotNull
        public Object modifyParentData(@NotNull InterfaceC42755d interfaceC42755d, Object obj) {
            RowColumnParentData rowColumnParentData = obj instanceof RowColumnParentData ? (RowColumnParentData) obj : null;
            if (rowColumnParentData == null) {
                rowColumnParentData = new RowColumnParentData(0.0f, false, null, null, 15, null);
            }
            rowColumnParentData.m7525e(AbstractC2050u.INSTANCE.m7616a(new AbstractC2000e.Value(this.alignmentLine)));
            return rowColumnParentData;
        }
    }

    public /* synthetic */ AbstractC2041q1(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC2041q1() {
    }
}
