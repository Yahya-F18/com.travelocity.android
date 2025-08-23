package androidx.compose.foundation.text;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p166d2.InterfaceC21154h0;

/* compiled from: ValidatingOffsetMapping.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\nR\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, m122960d2 = {"Landroidx/compose/foundation/text/j1;", "Ld2/h0;", "delegate", "", "originalLength", "transformedLength", "<init>", "(Ld2/h0;II)V", "offset", "b", "(I)I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ld2/h0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "I", "d", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.text.j1 */
/* loaded from: classes.dex */
public final class C2568j1 implements InterfaceC21154h0 {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC21154h0 delegate;

    /* renamed from: c, reason: from kotlin metadata */
    public final int originalLength;

    /* renamed from: d, reason: from kotlin metadata */
    public final int transformedLength;

    public C2568j1(@NotNull InterfaceC21154h0 interfaceC21154h0, int i14, int i15) {
        this.delegate = interfaceC21154h0;
        this.originalLength = i14;
        this.transformedLength = i15;
    }

    @Override // p166d2.InterfaceC21154h0
    /* renamed from: a */
    public int mo9797a(int offset) {
        int iMo9797a = this.delegate.mo9797a(offset);
        if (offset >= 0 && offset <= this.transformedLength) {
            C2571k1.m9820h(iMo9797a, this.originalLength, offset);
        }
        return iMo9797a;
    }

    @Override // p166d2.InterfaceC21154h0
    /* renamed from: b */
    public int mo9798b(int offset) {
        int iMo9798b = this.delegate.mo9798b(offset);
        if (offset >= 0 && offset <= this.originalLength) {
            C2571k1.m9819g(iMo9798b, this.transformedLength, offset);
        }
        return iMo9798b;
    }
}
