package androidx.compose.foundation.text.input.internal;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: GapBuffer.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0019\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\f\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u000b\u0010\fJ9\u0010\u0014\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u00042\b\b\u0002\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0019\u001a\u00020\u00132\n\u0010\u0018\u001a\u00060\u0016j\u0002`\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0004¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0004H\u0002¢\u0006\u0004\b \u0010\u001cJ\u0017\u0010\"\u001a\u00020\u00132\u0006\u0010!\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\"\u0010#J\u001f\u0010$\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b$\u0010%R\u0016\u0010'\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010&R\u0016\u0010)\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010(R\u0016\u0010*\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010&R\u0016\u0010+\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010&¨\u0006,"}, m122960d2 = {"Landroidx/compose/foundation/text/input/internal/w0;", "", "", "initBuffer", "", "initGapStart", "initGapEnd", "<init>", "([CII)V", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "d", "(I)C", "start", "end", "", TextNodeElement.JSON_PROPERTY_TEXT, "textStart", "textEnd", "", "g", "(IILjava/lang/CharSequence;II)V", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "builder", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/StringBuilder;)V", "e", "()I", "", "toString", "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "requestSize", PhoneLaunchActivity.TAG, "(I)V", "b", "(II)V", "I", "capacity", "[C", "buffer", "gapStart", "gapEnd", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.text.input.internal.w0 */
/* loaded from: classes.dex */
public final class C2551w0 {

    /* renamed from: a, reason: from kotlin metadata */
    public int capacity;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public char[] buffer;

    /* renamed from: c, reason: from kotlin metadata */
    public int gapStart;

    /* renamed from: d, reason: from kotlin metadata */
    public int gapEnd;

    public C2551w0(@NotNull char[] cArr, int i14, int i15) {
        this.capacity = cArr.length;
        this.buffer = cArr;
        this.gapStart = i14;
        this.gapEnd = i15;
    }

    /* renamed from: a */
    public final void m9763a(@NotNull StringBuilder builder) {
        builder.append(this.buffer, 0, this.gapStart);
        Intrinsics.checkNotNullExpressionValue(builder, "this.append(value, start…x, endIndex - startIndex)");
        char[] cArr = this.buffer;
        int i14 = this.gapEnd;
        builder.append(cArr, i14, this.capacity - i14);
        Intrinsics.checkNotNullExpressionValue(builder, "this.append(value, start…x, endIndex - startIndex)");
    }

    /* renamed from: b */
    public final void m9764b(int start, int end) {
        int i14 = this.gapStart;
        if (start < i14 && end <= i14) {
            int i15 = i14 - end;
            char[] cArr = this.buffer;
            ArraysKt___ArraysJvmKt.m123150h(cArr, cArr, this.gapEnd - i15, end, i14);
            this.gapStart = start;
            this.gapEnd -= i15;
            return;
        }
        if (start < i14 && end >= i14) {
            this.gapEnd = end + m9765c();
            this.gapStart = start;
            return;
        }
        int iM9765c = start + m9765c();
        int iM9765c2 = end + m9765c();
        int i16 = this.gapEnd;
        char[] cArr2 = this.buffer;
        ArraysKt___ArraysJvmKt.m123150h(cArr2, cArr2, this.gapStart, i16, iM9765c);
        this.gapStart += iM9765c - i16;
        this.gapEnd = iM9765c2;
    }

    /* renamed from: c */
    public final int m9765c() {
        return this.gapEnd - this.gapStart;
    }

    /* renamed from: d */
    public final char m9766d(int index) {
        int i14 = this.gapStart;
        return index < i14 ? this.buffer[index] : this.buffer[(index - i14) + this.gapEnd];
    }

    /* renamed from: e */
    public final int m9767e() {
        return this.capacity - m9765c();
    }

    /* renamed from: f */
    public final void m9768f(int requestSize) {
        if (requestSize <= m9765c()) {
            return;
        }
        int iM9765c = requestSize - m9765c();
        int i14 = this.capacity;
        do {
            i14 *= 2;
        } while (i14 - this.capacity < iM9765c);
        char[] cArr = new char[i14];
        ArraysKt___ArraysJvmKt.m123150h(this.buffer, cArr, 0, 0, this.gapStart);
        int i15 = this.capacity;
        int i16 = this.gapEnd;
        int i17 = i15 - i16;
        int i18 = i14 - i17;
        ArraysKt___ArraysJvmKt.m123150h(this.buffer, cArr, i18, i16, i17 + i16);
        this.buffer = cArr;
        this.capacity = i14;
        this.gapEnd = i18;
    }

    /* renamed from: g */
    public final void m9769g(int start, int end, @NotNull CharSequence text, int textStart, int textEnd) {
        int i14 = textEnd - textStart;
        m9768f(i14 - (end - start));
        m9764b(start, end);
        C2481n3.m9566a(text, this.buffer, this.gapStart, textStart, textEnd);
        this.gapStart += i14;
    }

    @NotNull
    public String toString() {
        StringBuilder sb4 = new StringBuilder();
        sb4.append((CharSequence) sb4);
        return sb4.toString();
    }
}
