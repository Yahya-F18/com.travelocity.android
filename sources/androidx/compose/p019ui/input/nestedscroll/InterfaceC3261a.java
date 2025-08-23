package androidx.compose.p019ui.input.nestedscroll;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p396l2.C42776y;

/* compiled from: NestedScrollModifier.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\"\u0010\b\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007J*\u0010\f\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\rH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0013\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\rH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012ø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001¨\u0006\u0014À\u0006\u0003"}, m122960d2 = {"Landroidx/compose/ui/input/nestedscroll/a;", "", "Ld1/g;", "available", "Landroidx/compose/ui/input/nestedscroll/f;", "source", "onPreScroll-OzD1aCk", "(JI)J", "onPreScroll", "consumed", "onPostScroll-DzOQY0M", "(JJI)J", "onPostScroll", "Ll2/y;", "onPreFling-QWom1Mo", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onPreFling", "onPostFling-RZ2iAVY", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onPostFling", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.input.nestedscroll.a */
/* loaded from: classes.dex */
public interface InterfaceC3261a {
    /* renamed from: D0 */
    static /* synthetic */ Object m13835D0(InterfaceC3261a interfaceC3261a, long j14, long j15, Continuation<? super C42776y> continuation) {
        return C42776y.m134894b(C42776y.INSTANCE.m134908a());
    }

    /* renamed from: z1 */
    static /* synthetic */ Object m13836z1(InterfaceC3261a interfaceC3261a, long j14, Continuation<? super C42776y> continuation) {
        return C42776y.m134894b(C42776y.INSTANCE.m134908a());
    }

    /* renamed from: onPostFling-RZ2iAVY */
    default Object mo279717onPostFlingRZ2iAVY(long j14, long j15, @NotNull Continuation<? super C42776y> continuation) {
        return m13835D0(this, j14, j15, continuation);
    }

    /* renamed from: onPostScroll-DzOQY0M */
    default long mo279718onPostScrollDzOQY0M(long consumed, long available, int source) {
        return C21061g.INSTANCE.m61908c();
    }

    /* renamed from: onPreFling-QWom1Mo */
    default Object mo279761onPreFlingQWom1Mo(long j14, @NotNull Continuation<? super C42776y> continuation) {
        return m13836z1(this, j14, continuation);
    }

    /* renamed from: onPreScroll-OzD1aCk */
    default long mo279749onPreScrollOzD1aCk(long available, int source) {
        return C21061g.INSTANCE.m61908c();
    }
}
