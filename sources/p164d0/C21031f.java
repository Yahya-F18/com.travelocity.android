package p164d0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41068k;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import p760y0.SnapshotStateList;

/* compiled from: UndoManager.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0000\u0018\u0000 \u0011*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0013B1\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00028\u0000¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00028\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00028\u0000¢\u0006\u0004\b\u0010\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001c\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017R\u0014\u0010\u001e\u001a\u00020\u001b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010 \u001a\u00020\u001b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u001dR\u0011\u0010#\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006$"}, m122960d2 = {"Ld0/f;", "T", "", "", "initialUndoStack", "initialRedoStack", "", "capacity", "<init>", "(Ljava/util/List;Ljava/util/List;I)V", "undoableAction", "", "h", "(Ljava/lang/Object;)V", "j", "()Ljava/lang/Object;", "i", "d", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "Ly0/v;", "b", "Ly0/v;", "undoStack", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "redoStack", "", PhoneLaunchActivity.TAG, "()Z", "canUndo", "e", "canRedo", "g", "()I", "size", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: d0.f */
/* loaded from: classes.dex */
public final class C21031f<T> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final int f72556e = 8;

    /* renamed from: a, reason: from kotlin metadata */
    public final int capacity;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public SnapshotStateList<T> undoStack;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public SnapshotStateList<T> redoStack;

    /* compiled from: UndoManager.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Ld0/f$a;", "", "<init>", "()V", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: d0.f$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }
    }

    public C21031f() {
        this(null, null, 0, 7, null);
    }

    /* renamed from: d */
    public final void m61640d() {
        this.undoStack.clear();
        this.redoStack.clear();
    }

    /* renamed from: e */
    public final boolean m61641e() {
        return !this.redoStack.isEmpty();
    }

    /* renamed from: f */
    public final boolean m61642f() {
        return !this.undoStack.isEmpty();
    }

    /* renamed from: g */
    public final int m61643g() {
        return this.undoStack.size() + this.redoStack.size();
    }

    /* renamed from: h */
    public final void m61644h(T undoableAction) {
        this.redoStack.clear();
        while (m61643g() > this.capacity - 1) {
            C41068k.m123552M(this.undoStack);
        }
        this.undoStack.add(undoableAction);
    }

    /* renamed from: i */
    public final T m61645i() {
        if (!m61641e()) {
            throw new IllegalStateException("It's an error to call redo while there is nothing to redo. Please first check `canRedo` value before calling the `redo` function.");
        }
        T t14 = (T) C41068k.m123554O(this.redoStack);
        this.undoStack.add(t14);
        return t14;
    }

    /* renamed from: j */
    public final T m61646j() {
        if (!m61642f()) {
            throw new IllegalStateException("It's an error to call undo while there is nothing to undo. Please first check `canUndo` value before calling the `undo` function.");
        }
        T t14 = (T) C41068k.m123554O(this.undoStack);
        this.redoStack.add(t14);
        return t14;
    }

    public C21031f(@NotNull List<? extends T> list, @NotNull List<? extends T> list2, int i14) {
        this.capacity = i14;
        SnapshotStateList<T> snapshotStateList = new SnapshotStateList<>();
        snapshotStateList.addAll(list);
        this.undoStack = snapshotStateList;
        SnapshotStateList<T> snapshotStateList2 = new SnapshotStateList<>();
        snapshotStateList2.addAll(list2);
        this.redoStack = snapshotStateList2;
        if (i14 < 0) {
            throw new IllegalArgumentException("Capacity must be a positive integer");
        }
        if (m61643g() <= i14) {
            return;
        }
        throw new IllegalArgumentException(("Initial list of undo and redo operations have a size=(" + m61643g() + ") greater than the given capacity=(" + i14 + ").").toString());
    }

    public /* synthetic */ C21031f(List list, List list2, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? C41063f.m123527n() : list, (i15 & 2) != 0 ? C41063f.m123527n() : list2, (i15 & 4) != 0 ? 100 : i14);
    }
}
