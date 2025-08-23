package androidx.compose.p019ui.layout;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;
import p396l2.C42769r;

/* compiled from: LookaheadScope.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001c\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B}\u0012A\u0010\r\u001a=\u0012\u0004\u0012\u00020\u0004\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0003¢\u0006\u0002\b\f\u0012\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e\u0012\u001d\u0010\u0015\u001a\u0019\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00100\u0012¢\u0006\u0002\b\f¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u000fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u001b\u0010\u001c\u001a\u00020\u0010*\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ&\u0010\u001e\u001a\u00020\u000b*\u00020\u00042\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0016ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001fR]\u0010\r\u001a=\u0012\u0004\u0012\u00020\u0004\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0003¢\u0006\u0002\b\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R.\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b\u0011\u0010(\"\u0004\b)\u0010*R9\u0010\u0015\u001a\u0019\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00100\u0012¢\u0006\u0002\b\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b\u0015\u0010-\"\u0004\b.\u0010/\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00060"}, m122960d2 = {"Landroidx/compose/ui/layout/f;", "Landroidx/compose/ui/layout/e;", "Landroidx/compose/ui/Modifier$a;", "Lkotlin/Function3;", "Landroidx/compose/ui/layout/g;", "Landroidx/compose/ui/layout/j0;", "Lkotlin/ParameterName;", "name", "measurable", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", "Lkotlin/ExtensionFunctionType;", "measureBlock", "Lkotlin/Function1;", "Ll2/r;", "", "isMeasurementApproachInProgress", "Lkotlin/Function2;", "Landroidx/compose/ui/layout/c1$a;", "Landroidx/compose/ui/layout/w;", "isPlacementApproachInProgress", "<init>", "(Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "lookaheadSize", "Z0", "(J)Z", "lookaheadCoordinates", "F1", "(Landroidx/compose/ui/layout/c1$a;Landroidx/compose/ui/layout/w;)Z", "O", "(Landroidx/compose/ui/layout/g;Landroidx/compose/ui/layout/j0;J)Landroidx/compose/ui/layout/l0;", "d", "Lkotlin/jvm/functions/Function3;", "getMeasureBlock", "()Lkotlin/jvm/functions/Function3;", "H1", "(Lkotlin/jvm/functions/Function3;)V", "e", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "I1", "(Lkotlin/jvm/functions/Function1;)V", PhoneLaunchActivity.TAG, "Lkotlin/jvm/functions/Function2;", "()Lkotlin/jvm/functions/Function2;", "J1", "(Lkotlin/jvm/functions/Function2;)V", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.layout.f */
/* loaded from: classes.dex */
public final class C3305f extends Modifier.AbstractC3066a implements InterfaceC3302e {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public Function3<? super InterfaceC3308g, ? super InterfaceC3318j0, ? super C42753b, ? extends InterfaceC3324l0> measureBlock;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public Function1<? super C42769r, Boolean> isMeasurementApproachInProgress;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public Function2<? super AbstractC3298c1.a, ? super InterfaceC3348w, Boolean> isPlacementApproachInProgress;

    public C3305f(@NotNull Function3<? super InterfaceC3308g, ? super InterfaceC3318j0, ? super C42753b, ? extends InterfaceC3324l0> function3, @NotNull Function1<? super C42769r, Boolean> function1, @NotNull Function2<? super AbstractC3298c1.a, ? super InterfaceC3348w, Boolean> function2) {
        this.measureBlock = function3;
        this.isMeasurementApproachInProgress = function1;
        this.isPlacementApproachInProgress = function2;
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3302e
    /* renamed from: F1 */
    public boolean mo14034F1(@NotNull AbstractC3298c1.a aVar, @NotNull InterfaceC3348w interfaceC3348w) {
        return this.isPlacementApproachInProgress.invoke(aVar, interfaceC3348w).booleanValue();
    }

    /* renamed from: H1 */
    public final void m14043H1(@NotNull Function3<? super InterfaceC3308g, ? super InterfaceC3318j0, ? super C42753b, ? extends InterfaceC3324l0> function3) {
        this.measureBlock = function3;
    }

    /* renamed from: I1 */
    public final void m14044I1(@NotNull Function1<? super C42769r, Boolean> function1) {
        this.isMeasurementApproachInProgress = function1;
    }

    /* renamed from: J1 */
    public final void m14045J1(@NotNull Function2<? super AbstractC3298c1.a, ? super InterfaceC3348w, Boolean> function2) {
        this.isPlacementApproachInProgress = function2;
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3302e
    @NotNull
    /* renamed from: O */
    public InterfaceC3324l0 mo6399O(@NotNull InterfaceC3308g interfaceC3308g, @NotNull InterfaceC3318j0 interfaceC3318j0, long j14) {
        return this.measureBlock.invoke(interfaceC3308g, interfaceC3318j0, C42753b.m134716a(j14));
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3302e
    /* renamed from: Z0 */
    public boolean mo6407Z0(long lookaheadSize) {
        return this.isMeasurementApproachInProgress.invoke(C42769r.m134841b(lookaheadSize)).booleanValue();
    }
}
