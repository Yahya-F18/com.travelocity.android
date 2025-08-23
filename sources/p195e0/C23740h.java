package p195e0;

import androidx.compose.foundation.text.InterfaceC2395i0;
import androidx.compose.foundation.text.selection.C2619n0;
import androidx.compose.foundation.text.selection.C2639z;
import androidx.compose.foundation.text.selection.InterfaceC2610j;
import androidx.compose.foundation.text.selection.InterfaceC2613k0;
import androidx.compose.foundation.text.selection.InterfaceC2636w;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;

/* compiled from: SelectionController.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a+\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Landroidx/compose/foundation/text/selection/k0;", "", "selectableId", "Lkotlin/Function0;", "Landroidx/compose/ui/layout/w;", "layoutCoordinates", "Landroidx/compose/ui/Modifier;", "b", "(Landroidx/compose/foundation/text/selection/k0;JLkotlin/jvm/functions/Function0;)Landroidx/compose/ui/Modifier;", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: e0.h */
/* loaded from: classes.dex */
public final class C23740h {

    /* compiled from: SelectionController.kt */
    @Metadata(m122959d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\t*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0002H\u0016ø\u0001\u0000¢\u0006\u0004\b\b\u0010\u0006J\"\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ\"\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016ø\u0001\u0000¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R(\u0010\u0016\u001a\u00020\u00028\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\r\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0017"}, m122960d2 = {"e0/h$b", "Landroidx/compose/foundation/text/selection/j;", "Ld1/g;", "downPosition", "", "e", "(J)Z", "dragPosition", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroidx/compose/foundation/text/selection/w;", "adjustment", "d", "(JLandroidx/compose/foundation/text/selection/w;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "", "b", "()V", "J", "getLastPosition", "()J", "setLastPosition", "(J)V", "lastPosition", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: e0.h$b */
    public static final class b implements InterfaceC2610j {

        /* renamed from: a, reason: from kotlin metadata */
        public long lastPosition = C21061g.INSTANCE.m61908c();

        /* renamed from: b */
        public final /* synthetic */ Function0<InterfaceC3348w> f83208b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC2613k0 f83209c;

        /* renamed from: d */
        public final /* synthetic */ long f83210d;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Function0<? extends InterfaceC3348w> function0, InterfaceC2613k0 interfaceC2613k0, long j14) {
            this.f83208b = function0;
            this.f83209c = interfaceC2613k0;
            this.f83210d = j14;
        }

        @Override // androidx.compose.foundation.text.selection.InterfaceC2610j
        /* renamed from: a */
        public boolean mo9720a(long dragPosition, @NotNull InterfaceC2636w adjustment) {
            InterfaceC3348w interfaceC3348wInvoke = this.f83208b.invoke();
            if (interfaceC3348wInvoke == null) {
                return true;
            }
            InterfaceC2613k0 interfaceC2613k0 = this.f83209c;
            long j14 = this.f83210d;
            if (!interfaceC3348wInvoke.isAttached() || !C2619n0.m10206b(interfaceC2613k0, j14)) {
                return false;
            }
            if (!interfaceC2613k0.mo10159c(interfaceC3348wInvoke, dragPosition, this.lastPosition, false, adjustment, false)) {
                return true;
            }
            this.lastPosition = dragPosition;
            return true;
        }

        @Override // androidx.compose.foundation.text.selection.InterfaceC2610j
        /* renamed from: b */
        public void mo9721b() {
            this.f83209c.mo10160d();
        }

        @Override // androidx.compose.foundation.text.selection.InterfaceC2610j
        /* renamed from: c */
        public boolean mo9722c(long dragPosition) {
            InterfaceC3348w interfaceC3348wInvoke = this.f83208b.invoke();
            if (interfaceC3348wInvoke == null) {
                return true;
            }
            InterfaceC2613k0 interfaceC2613k0 = this.f83209c;
            long j14 = this.f83210d;
            if (!interfaceC3348wInvoke.isAttached() || !C2619n0.m10206b(interfaceC2613k0, j14)) {
                return false;
            }
            if (!interfaceC2613k0.mo10159c(interfaceC3348wInvoke, dragPosition, this.lastPosition, false, InterfaceC2636w.INSTANCE.m10343m(), false)) {
                return true;
            }
            this.lastPosition = dragPosition;
            return true;
        }

        @Override // androidx.compose.foundation.text.selection.InterfaceC2610j
        /* renamed from: d */
        public boolean mo9723d(long downPosition, @NotNull InterfaceC2636w adjustment) {
            InterfaceC3348w interfaceC3348wInvoke = this.f83208b.invoke();
            if (interfaceC3348wInvoke == null) {
                return false;
            }
            InterfaceC2613k0 interfaceC2613k0 = this.f83209c;
            long j14 = this.f83210d;
            if (!interfaceC3348wInvoke.isAttached()) {
                return false;
            }
            interfaceC2613k0.mo10165i(interfaceC3348wInvoke, downPosition, adjustment, false);
            this.lastPosition = downPosition;
            return C2619n0.m10206b(interfaceC2613k0, j14);
        }

        @Override // androidx.compose.foundation.text.selection.InterfaceC2610j
        /* renamed from: e */
        public boolean mo9724e(long downPosition) {
            InterfaceC3348w interfaceC3348wInvoke = this.f83208b.invoke();
            if (interfaceC3348wInvoke == null) {
                return false;
            }
            InterfaceC2613k0 interfaceC2613k0 = this.f83209c;
            long j14 = this.f83210d;
            if (!interfaceC3348wInvoke.isAttached()) {
                return false;
            }
            if (interfaceC2613k0.mo10159c(interfaceC3348wInvoke, downPosition, this.lastPosition, false, InterfaceC2636w.INSTANCE.m10343m(), false)) {
                this.lastPosition = downPosition;
            }
            return C2619n0.m10206b(interfaceC2613k0, j14);
        }
    }

    /* renamed from: b */
    public static final Modifier m69782b(InterfaceC2613k0 interfaceC2613k0, long j14, Function0<? extends InterfaceC3348w> function0) {
        a aVar = new a(function0, interfaceC2613k0, j14);
        return C2639z.m10384m(Modifier.INSTANCE, new b(function0, interfaceC2613k0, j14), aVar);
    }

    /* compiled from: SelectionController.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0013*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0002H\u0016ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u0006J\u001a\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0002H\u0016ø\u0001\u0000¢\u0006\u0004\b\f\u0010\u0006J\u000f\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\bJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\bR(\u0010\u0013\u001a\u00020\u00028\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0006R(\u0010\u0016\u001a\u00020\u00028\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\f\u0010\u000f\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0017"}, m122960d2 = {"e0/h$a", "Landroidx/compose/foundation/text/i0;", "Ld1/g;", "point", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V", "d", "()V", "startPoint", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "delta", "b", "onStop", "onCancel", "J", "getLastPosition", "()J", "setLastPosition", "lastPosition", "getDragTotalDistance", "setDragTotalDistance", "dragTotalDistance", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: e0.h$a */
    public static final class a implements InterfaceC2395i0 {

        /* renamed from: a, reason: from kotlin metadata */
        public long lastPosition;

        /* renamed from: b, reason: from kotlin metadata */
        public long dragTotalDistance;

        /* renamed from: c */
        public final /* synthetic */ Function0<InterfaceC3348w> f83204c;

        /* renamed from: d */
        public final /* synthetic */ InterfaceC2613k0 f83205d;

        /* renamed from: e */
        public final /* synthetic */ long f83206e;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Function0<? extends InterfaceC3348w> function0, InterfaceC2613k0 interfaceC2613k0, long j14) {
            this.f83204c = function0;
            this.f83205d = interfaceC2613k0;
            this.f83206e = j14;
            C21061g.Companion companion = C21061g.INSTANCE;
            this.lastPosition = companion.m61908c();
            this.dragTotalDistance = companion.m61908c();
        }

        @Override // androidx.compose.foundation.text.InterfaceC2395i0
        /* renamed from: b */
        public void mo9035b(long delta) {
            InterfaceC3348w interfaceC3348wInvoke = this.f83204c.invoke();
            if (interfaceC3348wInvoke != null) {
                InterfaceC2613k0 interfaceC2613k0 = this.f83205d;
                long j14 = this.f83206e;
                if (interfaceC3348wInvoke.isAttached() && C2619n0.m10206b(interfaceC2613k0, j14)) {
                    long jM61901r = C21061g.m61901r(this.dragTotalDistance, delta);
                    this.dragTotalDistance = jM61901r;
                    long jM61901r2 = C21061g.m61901r(this.lastPosition, jM61901r);
                    if (interfaceC2613k0.mo10159c(interfaceC3348wInvoke, jM61901r2, this.lastPosition, false, InterfaceC2636w.INSTANCE.m10345o(), true)) {
                        this.lastPosition = jM61901r2;
                        this.dragTotalDistance = C21061g.INSTANCE.m61908c();
                    }
                }
            }
        }

        @Override // androidx.compose.foundation.text.InterfaceC2395i0
        /* renamed from: c */
        public void mo9036c(long startPoint) {
            InterfaceC3348w interfaceC3348wInvoke = this.f83204c.invoke();
            if (interfaceC3348wInvoke != null) {
                InterfaceC2613k0 interfaceC2613k0 = this.f83205d;
                if (!interfaceC3348wInvoke.isAttached()) {
                    return;
                }
                interfaceC2613k0.mo10165i(interfaceC3348wInvoke, startPoint, InterfaceC2636w.INSTANCE.m10345o(), true);
                this.lastPosition = startPoint;
            }
            if (C2619n0.m10206b(this.f83205d, this.f83206e)) {
                this.dragTotalDistance = C21061g.INSTANCE.m61908c();
            }
        }

        @Override // androidx.compose.foundation.text.InterfaceC2395i0
        public void onCancel() {
            if (C2619n0.m10206b(this.f83205d, this.f83206e)) {
                this.f83205d.mo10160d();
            }
        }

        @Override // androidx.compose.foundation.text.InterfaceC2395i0
        public void onStop() {
            if (C2619n0.m10206b(this.f83205d, this.f83206e)) {
                this.f83205d.mo10160d();
            }
        }

        @Override // androidx.compose.foundation.text.InterfaceC2395i0
        /* renamed from: d */
        public void mo9037d() {
        }

        @Override // androidx.compose.foundation.text.InterfaceC2395i0
        /* renamed from: a */
        public void mo9034a(long point) {
        }
    }
}
