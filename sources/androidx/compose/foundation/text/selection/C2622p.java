package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.selection.Selection;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p307i2.EnumC33518i;
import p724x1.TextLayoutResult;

/* compiled from: SelectionLayout.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b%\u0010#R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b&\u0010!\u001a\u0004\b'\u0010#R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b'\u0010!\u001a\u0004\b(\u0010#R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0011\u0010,\u001a\u00020\u001a8F¢\u0006\u0006\u001a\u0004\b$\u0010\u001cR\u0011\u0010.\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b-\u0010#R\u0011\u00101\u001a\u00020/8F¢\u0006\u0006\u001a\u0004\b&\u00100R\u0014\u00105\u001a\u0002028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b3\u00104R\u0014\u00106\u001a\u0002028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b \u00104¨\u00067"}, m122960d2 = {"Landroidx/compose/foundation/text/selection/p;", "", "", "selectableId", "", "slot", "rawStartHandleOffset", "rawEndHandleOffset", "rawPreviousHandleOffset", "Lx1/o0;", "textLayoutResult", "<init>", "(JIIIILx1/o0;)V", "other", "", "n", "(Landroidx/compose/foundation/text/selection/p;)Z", "offset", "Landroidx/compose/foundation/text/selection/q$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)Landroidx/compose/foundation/text/selection/q$a;", "start", "end", "Landroidx/compose/foundation/text/selection/q;", "m", "(II)Landroidx/compose/foundation/text/selection/q;", "", "toString", "()Ljava/lang/String;", "J", "h", "()J", "b", "I", "i", "()I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "d", "e", PhoneLaunchActivity.TAG, "Lx1/o0;", "k", "()Lx1/o0;", "inputText", "l", "textLength", "Landroidx/compose/foundation/text/selection/e;", "()Landroidx/compose/foundation/text/selection/e;", "rawCrossStatus", "Li2/i;", "j", "()Li2/i;", "startRunDirection", "endRunDirection", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.text.selection.p */
/* loaded from: classes.dex */
public final class C2622p {

    /* renamed from: g */
    public static final int f13495g = TextLayoutResult.f336518g;

    /* renamed from: a, reason: from kotlin metadata */
    public final long selectableId;

    /* renamed from: b, reason: from kotlin metadata */
    public final int slot;

    /* renamed from: c, reason: from kotlin metadata */
    public final int rawStartHandleOffset;

    /* renamed from: d, reason: from kotlin metadata */
    public final int rawEndHandleOffset;

    /* renamed from: e, reason: from kotlin metadata */
    public final int rawPreviousHandleOffset;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final TextLayoutResult textLayoutResult;

    public C2622p(long j14, int i14, int i15, int i16, int i17, @NotNull TextLayoutResult textLayoutResult) {
        this.selectableId = j14;
        this.slot = i14;
        this.rawStartHandleOffset = i15;
        this.rawEndHandleOffset = i16;
        this.rawPreviousHandleOffset = i17;
        this.textLayoutResult = textLayoutResult;
    }

    @NotNull
    /* renamed from: a */
    public final Selection.AnchorInfo m10208a(int offset) {
        return new Selection.AnchorInfo(C2603f0.m10015b(this.textLayoutResult, offset), offset, this.selectableId);
    }

    /* renamed from: b */
    public final EnumC33518i m10209b() {
        return C2603f0.m10015b(this.textLayoutResult, this.rawEndHandleOffset);
    }

    @NotNull
    /* renamed from: c */
    public final String m10210c() {
        return this.textLayoutResult.getLayoutInput().getText().getText();
    }

    @NotNull
    /* renamed from: d */
    public final EnumC2600e m10211d() {
        int i14 = this.rawStartHandleOffset;
        int i15 = this.rawEndHandleOffset;
        return i14 < i15 ? EnumC2600e.NOT_CROSSED : i14 > i15 ? EnumC2600e.CROSSED : EnumC2600e.COLLAPSED;
    }

    /* renamed from: e, reason: from getter */
    public final int getRawEndHandleOffset() {
        return this.rawEndHandleOffset;
    }

    /* renamed from: f, reason: from getter */
    public final int getRawPreviousHandleOffset() {
        return this.rawPreviousHandleOffset;
    }

    /* renamed from: g, reason: from getter */
    public final int getRawStartHandleOffset() {
        return this.rawStartHandleOffset;
    }

    /* renamed from: h, reason: from getter */
    public final long getSelectableId() {
        return this.selectableId;
    }

    /* renamed from: i, reason: from getter */
    public final int getSlot() {
        return this.slot;
    }

    /* renamed from: j */
    public final EnumC33518i m10217j() {
        return C2603f0.m10015b(this.textLayoutResult, this.rawStartHandleOffset);
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final TextLayoutResult getTextLayoutResult() {
        return this.textLayoutResult;
    }

    /* renamed from: l */
    public final int m10219l() {
        return m10210c().length();
    }

    @NotNull
    /* renamed from: m */
    public final Selection m10220m(int start, int end) {
        return new Selection(m10208a(start), m10208a(end), start > end);
    }

    /* renamed from: n */
    public final boolean m10221n(@NotNull C2622p other) {
        return (this.selectableId == other.selectableId && this.rawStartHandleOffset == other.rawStartHandleOffset && this.rawEndHandleOffset == other.rawEndHandleOffset) ? false : true;
    }

    @NotNull
    public String toString() {
        return "SelectionInfo(id=" + this.selectableId + ", range=(" + this.rawStartHandleOffset + '-' + m10217j() + ',' + this.rawEndHandleOffset + '-' + m10209b() + "), prevOffset=" + this.rawPreviousHandleOffset + ')';
    }
}
