package androidx.compose.foundation.text.selection;

import androidx.collection.C1754g0;
import androidx.collection.C1779t;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import p724x1.TextLayoutResult;

/* compiled from: SelectionLayout.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0016\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\r¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013JU\u0010!\u001a\u00020 2\u0006\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b!\u0010\"J'\u0010&\u001a\u00020\u00152\u0006\u0010#\u001a\u00020\u00152\u0006\u0010$\u001a\u00020\u00172\u0006\u0010%\u001a\u00020\u0017H\u0002¢\u0006\u0004\b&\u0010'R\u001d\u0010\u0003\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b!\u0010(\u001a\u0004\b)\u0010*R\u001d\u0010\u0004\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0012\u0010(\u001a\u0004\b+\u0010*R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b,\u0010.R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b)\u0010/\u001a\u0004\b0\u00101R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b+\u00102\u001a\u0004\b3\u00104R'\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\r8\u0006¢\u0006\f\n\u0004\b3\u00105\u001a\u0004\b6\u00107R\u0014\u0010:\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00109R\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020 0;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010<R\u0016\u0010?\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010>R\u0016\u0010A\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010>R\u0016\u0010C\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010>\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006D"}, m122960d2 = {"Landroidx/compose/foundation/text/selection/e0;", "", "Ld1/g;", "currentPosition", "previousHandlePosition", "Landroidx/compose/ui/layout/w;", "containerCoordinates", "", "isStartHandle", "Landroidx/compose/foundation/text/selection/q;", "previousSelection", "Ljava/util/Comparator;", "", "Lkotlin/Comparator;", "selectableIdOrderingComparator", "<init>", "(JJLandroidx/compose/ui/layout/w;ZLandroidx/compose/foundation/text/selection/q;Ljava/util/Comparator;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/foundation/text/selection/d0;", "b", "()Landroidx/compose/foundation/text/selection/d0;", "selectableId", "", "rawStartHandleOffset", "Landroidx/compose/foundation/text/selection/f;", "startXHandleDirection", "startYHandleDirection", "rawEndHandleOffset", "endXHandleDirection", "endYHandleDirection", "rawPreviousHandleOffset", "Lx1/o0;", "textLayoutResult", "Landroidx/compose/foundation/text/selection/p;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(JILandroidx/compose/foundation/text/selection/f;Landroidx/compose/foundation/text/selection/f;ILandroidx/compose/foundation/text/selection/f;Landroidx/compose/foundation/text/selection/f;ILx1/o0;)Landroidx/compose/foundation/text/selection/p;", "slot", "xPositionDirection", "yPositionDirection", "i", "(ILandroidx/compose/foundation/text/selection/f;Landroidx/compose/foundation/text/selection/f;)I", "J", "d", "()J", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroidx/compose/ui/layout/w;", "()Landroidx/compose/ui/layout/w;", "Z", "h", "()Z", "Landroidx/compose/foundation/text/selection/q;", PhoneLaunchActivity.TAG, "()Landroidx/compose/foundation/text/selection/q;", "Ljava/util/Comparator;", "g", "()Ljava/util/Comparator;", "Landroidx/collection/g0;", "Landroidx/collection/g0;", "selectableIdToInfoListIndex", "", "Ljava/util/List;", "infoList", "I", "startSlot", "j", "endSlot", "k", "currentSlot", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.text.selection.e0 */
/* loaded from: classes.dex */
public final class C2601e0 {

    /* renamed from: a, reason: from kotlin metadata */
    public final long currentPosition;

    /* renamed from: b, reason: from kotlin metadata */
    public final long previousHandlePosition;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3348w containerCoordinates;

    /* renamed from: d, reason: from kotlin metadata */
    public final boolean isStartHandle;

    /* renamed from: e, reason: from kotlin metadata */
    public final Selection previousSelection;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Comparator<Long> selectableIdOrderingComparator;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C1754g0 selectableIdToInfoListIndex;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final List<C2622p> infoList;

    /* renamed from: i, reason: from kotlin metadata */
    public int startSlot;

    /* renamed from: j, reason: from kotlin metadata */
    public int endSlot;

    /* renamed from: k, reason: from kotlin metadata */
    public int currentSlot;

    /* compiled from: SelectionLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.selection.e0$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f13354a;

        static {
            int[] iArr = new int[EnumC2602f.values().length];
            try {
                iArr[EnumC2602f.BEFORE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC2602f.ON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC2602f.AFTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f13354a = iArr;
        }
    }

    public /* synthetic */ C2601e0(long j14, long j15, InterfaceC3348w interfaceC3348w, boolean z14, Selection selection, Comparator comparator, DefaultConstructorMarker defaultConstructorMarker) {
        this(j14, j15, interfaceC3348w, z14, selection, comparator);
    }

    @NotNull
    /* renamed from: a */
    public final C2622p m10004a(long selectableId, int rawStartHandleOffset, @NotNull EnumC2602f startXHandleDirection, @NotNull EnumC2602f startYHandleDirection, int rawEndHandleOffset, @NotNull EnumC2602f endXHandleDirection, @NotNull EnumC2602f endYHandleDirection, int rawPreviousHandleOffset, @NotNull TextLayoutResult textLayoutResult) {
        this.currentSlot += 2;
        C2622p c2622p = new C2622p(selectableId, this.currentSlot, rawStartHandleOffset, rawEndHandleOffset, rawPreviousHandleOffset, textLayoutResult);
        this.startSlot = m10012i(this.startSlot, startXHandleDirection, startYHandleDirection);
        this.endSlot = m10012i(this.endSlot, endXHandleDirection, endYHandleDirection);
        this.selectableIdToInfoListIndex.m6076n(selectableId, this.infoList.size());
        this.infoList.add(c2622p);
        return c2622p;
    }

    @NotNull
    /* renamed from: b */
    public final InterfaceC2599d0 m10005b() {
        int i14 = this.currentSlot + 1;
        int size = this.infoList.size();
        if (size == 0) {
            throw new IllegalStateException("SelectionLayout must not be empty.");
        }
        if (size == 1) {
            C2622p c2622p = (C2622p) CollectionsKt.m123324a1(this.infoList);
            int i15 = this.startSlot;
            int i16 = i15 == -1 ? i14 : i15;
            int i17 = this.endSlot;
            return new SingleSelectionLayout(this.isStartHandle, i16, i17 == -1 ? i14 : i17, this.previousSelection, c2622p);
        }
        C1754g0 c1754g0 = this.selectableIdToInfoListIndex;
        List<C2622p> list = this.infoList;
        int i18 = this.startSlot;
        int i19 = i18 == -1 ? i14 : i18;
        int i24 = this.endSlot;
        return new C2612k(c1754g0, list, i19, i24 == -1 ? i14 : i24, this.isStartHandle, this.previousSelection);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final InterfaceC3348w getContainerCoordinates() {
        return this.containerCoordinates;
    }

    /* renamed from: d, reason: from getter */
    public final long getCurrentPosition() {
        return this.currentPosition;
    }

    /* renamed from: e, reason: from getter */
    public final long getPreviousHandlePosition() {
        return this.previousHandlePosition;
    }

    /* renamed from: f, reason: from getter */
    public final Selection getPreviousSelection() {
        return this.previousSelection;
    }

    @NotNull
    /* renamed from: g */
    public final Comparator<Long> m10010g() {
        return this.selectableIdOrderingComparator;
    }

    /* renamed from: h, reason: from getter */
    public final boolean getIsStartHandle() {
        return this.isStartHandle;
    }

    /* renamed from: i */
    public final int m10012i(int slot, EnumC2602f xPositionDirection, EnumC2602f yPositionDirection) {
        if (slot == -1) {
            int i14 = a.f13354a[C2603f0.m10019f(xPositionDirection, yPositionDirection).ordinal()];
            if (i14 == 1) {
                return this.currentSlot - 1;
            }
            if (i14 == 2) {
                return this.currentSlot;
            }
            if (i14 != 3) {
                throw new NoWhenBranchMatchedException();
            }
        }
        return slot;
    }

    public C2601e0(long j14, long j15, InterfaceC3348w interfaceC3348w, boolean z14, Selection selection, Comparator<Long> comparator) {
        this.currentPosition = j14;
        this.previousHandlePosition = j15;
        this.containerCoordinates = interfaceC3348w;
        this.isStartHandle = z14;
        this.previousSelection = selection;
        this.selectableIdOrderingComparator = comparator;
        this.selectableIdToInfoListIndex = C1779t.m6242a();
        this.infoList = new ArrayList();
        this.startSlot = -1;
        this.endSlot = -1;
        this.currentSlot = -1;
    }
}
