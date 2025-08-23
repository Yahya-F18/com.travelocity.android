package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.text.input.C2400a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p500p0.C59138b;
import p724x1.C81435u0;

/* compiled from: ChangeTracker.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0012B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0005H\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0005H\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J1\u0010\u001b\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u001c\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00160\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u001eR\u001c\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00160\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u001eR\u0014\u0010#\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006$"}, m122960d2 = {"Landroidx/compose/foundation/text/input/internal/m;", "Landroidx/compose/foundation/text/input/a$a;", "initialChanges", "<init>", "(Landroidx/compose/foundation/text/input/internal/m;)V", "", "preStart", "preEnd", "postLength", "", PhoneLaunchActivity.TAG, "(III)V", "e", "()V", "changeIndex", "Lx1/t0;", "b", "(I)J", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "", "toString", "()Ljava/lang/String;", "Landroidx/compose/foundation/text/input/internal/m$a;", "mergedOverlappingChange", "preMin", "preMax", "postDelta", "d", "(Landroidx/compose/foundation/text/input/internal/m$a;III)V", "Lp0/b;", "Lp0/b;", "_changes", "_changesTemp", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()I", "changeCount", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.text.input.internal.m */
/* loaded from: classes.dex */
public final class C2472m implements C2400a.a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public C59138b<Change> _changes;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public C59138b<Change> _changesTemp;

    /* compiled from: ChangeTracker.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\r\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0018\u0010\r\"\u0004\b\u0019\u0010\u0016R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u001a\u0010\u0016R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u001b\u0010\u0016¨\u0006\u001c"}, m122960d2 = {"Landroidx/compose/foundation/text/input/internal/m$a;", "", "", "preStart", "preEnd", "originalStart", "originalEnd", "<init>", "(IIII)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "d", "h", "(I)V", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", PhoneLaunchActivity.TAG, "e", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.input.internal.m$a, reason: from toString */
    public static final /* data */ class Change {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public int preStart;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public int preEnd;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public int originalStart;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public int originalEnd;

        public Change(int i14, int i15, int i16, int i17) {
            this.preStart = i14;
            this.preEnd = i15;
            this.originalStart = i16;
            this.originalEnd = i17;
        }

        /* renamed from: a, reason: from getter */
        public final int getOriginalEnd() {
            return this.originalEnd;
        }

        /* renamed from: b, reason: from getter */
        public final int getOriginalStart() {
            return this.originalStart;
        }

        /* renamed from: c, reason: from getter */
        public final int getPreEnd() {
            return this.preEnd;
        }

        /* renamed from: d, reason: from getter */
        public final int getPreStart() {
            return this.preStart;
        }

        /* renamed from: e */
        public final void m9543e(int i14) {
            this.originalEnd = i14;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Change)) {
                return false;
            }
            Change change = (Change) other;
            return this.preStart == change.preStart && this.preEnd == change.preEnd && this.originalStart == change.originalStart && this.originalEnd == change.originalEnd;
        }

        /* renamed from: f */
        public final void m9544f(int i14) {
            this.originalStart = i14;
        }

        /* renamed from: g */
        public final void m9545g(int i14) {
            this.preEnd = i14;
        }

        /* renamed from: h */
        public final void m9546h(int i14) {
            this.preStart = i14;
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.preStart) * 31) + Integer.hashCode(this.preEnd)) * 31) + Integer.hashCode(this.originalStart)) * 31) + Integer.hashCode(this.originalEnd);
        }

        @NotNull
        public String toString() {
            return "Change(preStart=" + this.preStart + ", preEnd=" + this.preEnd + ", originalStart=" + this.originalStart + ", originalEnd=" + this.originalEnd + ')';
        }
    }

    public C2472m(C2472m c2472m) {
        C59138b<Change> c59138b;
        int iM185079q;
        int i14 = 0;
        this._changes = new C59138b<>(new Change[16], 0);
        this._changesTemp = new C59138b<>(new Change[16], 0);
        if (c2472m == null || (c59138b = c2472m._changes) == null || (iM185079q = c59138b.getSize()) <= 0) {
            return;
        }
        Change[] changeArrM185078p = c59138b.m185078p();
        do {
            Change change = changeArrM185078p[i14];
            this._changes.m185067c(new Change(change.getPreStart(), change.getPreEnd(), change.getOriginalStart(), change.getOriginalEnd()));
            i14++;
        } while (i14 < iM185079q);
    }

    @Override // androidx.compose.foundation.text.input.C2400a.a
    /* renamed from: a */
    public long mo9076a(int changeIndex) {
        Change change = this._changes.m185078p()[changeIndex];
        return C81435u0.m257778b(change.getOriginalStart(), change.getOriginalEnd());
    }

    @Override // androidx.compose.foundation.text.input.C2400a.a
    /* renamed from: b */
    public long mo9077b(int changeIndex) {
        Change change = this._changes.m185078p()[changeIndex];
        return C81435u0.m257778b(change.getPreStart(), change.getPreEnd());
    }

    @Override // androidx.compose.foundation.text.input.C2400a.a
    /* renamed from: c */
    public int mo9078c() {
        return this._changes.getSize();
    }

    /* renamed from: d */
    public final void m9536d(Change mergedOverlappingChange, int preMin, int preMax, int postDelta) {
        int preEnd;
        if (this._changesTemp.m185081s()) {
            preEnd = 0;
        } else {
            Change changeM185083u = this._changesTemp.m185083u();
            preEnd = changeM185083u.getPreEnd() - changeM185083u.getOriginalEnd();
        }
        if (mergedOverlappingChange == null) {
            int i14 = preMin - preEnd;
            mergedOverlappingChange = new Change(preMin, preMax + postDelta, i14, (preMax - preMin) + i14);
        } else {
            if (mergedOverlappingChange.getPreStart() > preMin) {
                mergedOverlappingChange.m9546h(preMin);
                mergedOverlappingChange.m9544f(preMin);
            }
            if (preMax > mergedOverlappingChange.getPreEnd()) {
                int preEnd2 = mergedOverlappingChange.getPreEnd() - mergedOverlappingChange.getOriginalEnd();
                mergedOverlappingChange.m9545g(preMax);
                mergedOverlappingChange.m9543e(preMax - preEnd2);
            }
            mergedOverlappingChange.m9545g(mergedOverlappingChange.getPreEnd() + postDelta);
        }
        this._changesTemp.m185067c(mergedOverlappingChange);
    }

    /* renamed from: e */
    public final void m9537e() {
        this._changes.m185073k();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0051  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m9538f(int r7, int r8, int r9) {
        /*
            r6 = this;
            if (r7 != r8) goto L5
            if (r9 != 0) goto L5
            return
        L5:
            int r0 = java.lang.Math.min(r7, r8)
            int r7 = java.lang.Math.max(r7, r8)
            int r8 = r7 - r0
            int r9 = r9 - r8
            r8 = 0
            r1 = 0
            r2 = r1
            r1 = r8
        L14:
            p0.b<androidx.compose.foundation.text.input.internal.m$a> r3 = r6._changes
            int r3 = r3.getSize()
            if (r8 >= r3) goto L8a
            p0.b<androidx.compose.foundation.text.input.internal.m$a> r3 = r6._changes
            java.lang.Object[] r3 = r3.m185078p()
            r3 = r3[r8]
            androidx.compose.foundation.text.input.internal.m$a r3 = (androidx.compose.foundation.text.input.internal.C2472m.Change) r3
            int r4 = r3.getPreStart()
            if (r0 > r4) goto L2f
            if (r4 > r7) goto L2f
            goto L51
        L2f:
            int r4 = r3.getPreEnd()
            if (r0 > r4) goto L38
            if (r4 > r7) goto L38
            goto L51
        L38:
            int r4 = r3.getPreStart()
            int r5 = r3.getPreEnd()
            if (r0 > r5) goto L45
            if (r4 > r0) goto L45
            goto L51
        L45:
            int r4 = r3.getPreStart()
            int r5 = r3.getPreEnd()
            if (r7 > r5) goto L66
            if (r4 > r7) goto L66
        L51:
            if (r2 != 0) goto L55
            r2 = r3
            goto L63
        L55:
            int r4 = r3.getPreEnd()
            r2.m9545g(r4)
            int r3 = r3.getOriginalEnd()
            r2.m9543e(r3)
        L63:
            int r8 = r8 + 1
            goto L14
        L66:
            int r4 = r3.getPreStart()
            if (r4 <= r7) goto L72
            if (r1 != 0) goto L72
            r6.m9536d(r2, r0, r7, r9)
            r1 = 1
        L72:
            if (r1 == 0) goto L84
            int r4 = r3.getPreStart()
            int r4 = r4 + r9
            r3.m9546h(r4)
            int r4 = r3.getPreEnd()
            int r4 = r4 + r9
            r3.m9545g(r4)
        L84:
            p0.b<androidx.compose.foundation.text.input.internal.m$a> r4 = r6._changesTemp
            r4.m185067c(r3)
            goto L63
        L8a:
            if (r1 != 0) goto L8f
            r6.m9536d(r2, r0, r7, r9)
        L8f:
            p0.b<androidx.compose.foundation.text.input.internal.m$a> r7 = r6._changes
            p0.b<androidx.compose.foundation.text.input.internal.m$a> r8 = r6._changesTemp
            r6._changes = r8
            r6._changesTemp = r7
            r7.m185073k()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.input.internal.C2472m.m9538f(int, int, int):void");
    }

    @NotNull
    public String toString() {
        StringBuilder sb4 = new StringBuilder();
        sb4.append("ChangeList(changes=[");
        C59138b<Change> c59138b = this._changes;
        int iM185079q = c59138b.getSize();
        if (iM185079q > 0) {
            Change[] changeArrM185078p = c59138b.m185078p();
            int i14 = 0;
            do {
                Change change = changeArrM185078p[i14];
                sb4.append('(' + change.getOriginalStart() + ',' + change.getOriginalEnd() + ")->(" + change.getPreStart() + ',' + change.getPreEnd() + ')');
                if (i14 < mo9078c() - 1) {
                    sb4.append(", ");
                }
                i14++;
            } while (i14 < iM185079q);
        }
        sb4.append("])");
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    public /* synthetic */ C2472m(C2472m c2472m, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : c2472m);
    }
}
