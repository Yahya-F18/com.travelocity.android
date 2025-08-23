package androidx.compose.p019ui.focus;

import androidx.collection.C1768n0;
import androidx.collection.C1788x0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p461o1.C56809a;
import p500p0.C59138b;

/* compiled from: FocusTransactionManager.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003R \u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR \u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R,\u0010\u001c\u001a\u0004\u0018\u00010\n*\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\n8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Landroidx/compose/ui/focus/k0;", "", "<init>", "()V", "", PhoneLaunchActivity.TAG, "h", "g", "Landroidx/collection/n0;", "Landroidx/compose/ui/focus/FocusTargetNode;", "Landroidx/compose/ui/focus/g0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/collection/n0;", "states", "Lp0/b;", "Lkotlin/Function0;", "b", "Lp0/b;", "cancellationListener", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "ongoingTransaction", "value", "i", "(Landroidx/compose/ui/focus/FocusTargetNode;)Landroidx/compose/ui/focus/g0;", "j", "(Landroidx/compose/ui/focus/FocusTargetNode;Landroidx/compose/ui/focus/g0;)V", "uncommittedFocusState", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.focus.k0 */
/* loaded from: classes.dex */
public final class C3124k0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C1768n0<FocusTargetNode, EnumC3116g0> states = C1788x0.m6277d();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C59138b<Function0<Unit>> cancellationListener = new C59138b<>(new Function0[16], 0);

    /* renamed from: c, reason: from kotlin metadata */
    public boolean ongoingTransaction;

    /* renamed from: f */
    public final void m12996f() {
        this.ongoingTransaction = true;
    }

    /* renamed from: g */
    public final void m12997g() {
        this.states.m6167i();
        int i14 = 0;
        this.ongoingTransaction = false;
        C59138b<Function0<Unit>> c59138b = this.cancellationListener;
        int size = c59138b.getSize();
        if (size > 0) {
            Function0<Unit>[] function0ArrM185078p = c59138b.m185078p();
            do {
                function0ArrM185078p[i14].invoke();
                i14++;
            } while (i14 < size);
        }
        this.cancellationListener.m185073k();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0042  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m12998h() {
        /*
            r14 = this;
            androidx.collection.n0<androidx.compose.ui.focus.FocusTargetNode, androidx.compose.ui.focus.g0> r0 = r14.states
            java.lang.Object[] r1 = r0.com.salesforce.marketingcloud.storage.db.i.a.n java.lang.String
            long[] r0 = r0.metadata
            int r2 = r0.length
            int r2 = r2 + (-2)
            r3 = 0
            if (r2 < 0) goto L47
            r4 = r3
        Ld:
            r5 = r0[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L42
            int r7 = r4 - r2
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r3
        L27:
            if (r9 >= r7) goto L40
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.32E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L3c
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r1[r10]
            androidx.compose.ui.focus.FocusTargetNode r10 = (androidx.compose.p019ui.focus.FocusTargetNode) r10
            r10.m12919L1()
        L3c:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L27
        L40:
            if (r7 != r8) goto L47
        L42:
            if (r4 == r2) goto L47
            int r4 = r4 + 1
            goto Ld
        L47:
            androidx.collection.n0<androidx.compose.ui.focus.FocusTargetNode, androidx.compose.ui.focus.g0> r0 = r14.states
            r0.m6167i()
            r14.ongoingTransaction = r3
            p0.b<kotlin.jvm.functions.Function0<kotlin.Unit>> r14 = r14.cancellationListener
            r14.m185073k()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p019ui.focus.C3124k0.m12998h():void");
    }

    /* renamed from: i */
    public final EnumC3116g0 m12999i(@NotNull FocusTargetNode focusTargetNode) {
        return this.states.m6268c(focusTargetNode);
    }

    /* renamed from: j */
    public final void m13000j(@NotNull FocusTargetNode focusTargetNode, EnumC3116g0 enumC3116g0) {
        C1768n0<FocusTargetNode, EnumC3116g0> c1768n0 = this.states;
        if (enumC3116g0 != null) {
            c1768n0.m6177s(focusTargetNode, enumC3116g0);
        } else {
            C56809a.m177184c("requires a non-null focus state");
            throw new KotlinNothingValueException();
        }
    }
}
