package tw3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;

/* compiled from: JsonToStringWriter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u0019\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010 \u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u0015H\u0002¢\u0006\u0004\b \u0010!R\u0016\u0010$\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010#R\u0016\u0010&\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010%¨\u0006'"}, m122960d2 = {"Ltw3/a0;", "Ltw3/q;", "<init>", "()V", "", "value", "", "writeLong", "(J)V", "", "char", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(C)V", "", TextNodeElement.JSON_PROPERTY_TEXT, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;)V", "b", "g", "toString", "()Ljava/lang/String;", "", "firstEscapedChar", "currentSize", "string", "d", "(IILjava/lang/String;)V", "expected", "e", "(I)V", "oldSize", "additional", PhoneLaunchActivity.TAG, "(II)I", "", "[C", "array", "I", "size", "kotlinx-serialization-json"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tw3.a0 */
/* loaded from: classes11.dex */
public final class C74320a0 implements InterfaceC74351q {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public char[] array = C74331g.f300294c.m234210d();

    /* renamed from: b, reason: from kotlin metadata */
    public int size;

    @Override // tw3.InterfaceC74351q
    /* renamed from: a */
    public void mo234154a(char c14) {
        m234158e(1);
        char[] cArr = this.array;
        int i14 = this.size;
        this.size = i14 + 1;
        cArr[i14] = c14;
    }

    @Override // tw3.InterfaceC74351q
    /* renamed from: b */
    public void mo234155b(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        m234158e(text.length() + 2);
        char[] cArr = this.array;
        int i14 = this.size;
        int i15 = i14 + 1;
        cArr[i14] = '\"';
        int length = text.length();
        text.getChars(0, length, cArr, i15);
        int i16 = length + i15;
        for (int i17 = i15; i17 < i16; i17++) {
            char c14 = cArr[i17];
            if (c14 < C74352q0.m234277a().length && C74352q0.m234277a()[c14] != 0) {
                m234157d(i17 - i15, i17, text);
                return;
            }
        }
        cArr[i16] = '\"';
        this.size = i16 + 1;
    }

    @Override // tw3.InterfaceC74351q
    /* renamed from: c */
    public void mo234156c(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        int length = text.length();
        if (length == 0) {
            return;
        }
        m234158e(length);
        text.getChars(0, text.length(), this.array, this.size);
        this.size += length;
    }

    /* renamed from: d */
    public final void m234157d(int firstEscapedChar, int currentSize, String string) {
        byte b14;
        int length = string.length();
        while (firstEscapedChar < length) {
            int iM234159f = m234159f(currentSize, 2);
            char cCharAt = string.charAt(firstEscapedChar);
            if (cCharAt >= C74352q0.m234277a().length || (b14 = C74352q0.m234277a()[cCharAt]) == 0) {
                int i14 = iM234159f + 1;
                this.array[iM234159f] = cCharAt;
                currentSize = i14;
                firstEscapedChar++;
            } else {
                if (b14 == 1) {
                    String str = C74352q0.m234278b()[cCharAt];
                    Intrinsics.m123812g(str);
                    int iM234159f2 = m234159f(iM234159f, str.length());
                    str.getChars(0, str.length(), this.array, iM234159f2);
                    currentSize = iM234159f2 + str.length();
                    this.size = currentSize;
                } else {
                    char[] cArr = this.array;
                    cArr[iM234159f] = '\\';
                    cArr[iM234159f + 1] = (char) b14;
                    currentSize = iM234159f + 2;
                    this.size = currentSize;
                }
                firstEscapedChar++;
            }
        }
        int iM234159f3 = m234159f(currentSize, 1);
        this.array[iM234159f3] = '\"';
        this.size = iM234159f3 + 1;
    }

    /* renamed from: e */
    public final void m234158e(int expected) {
        m234159f(this.size, expected);
    }

    /* renamed from: f */
    public final int m234159f(int oldSize, int additional) {
        int i14 = additional + oldSize;
        char[] cArr = this.array;
        if (cArr.length <= i14) {
            char[] cArrCopyOf = Arrays.copyOf(cArr, C41123b.m123969g(i14, oldSize * 2));
            Intrinsics.checkNotNullExpressionValue(cArrCopyOf, "copyOf(...)");
            this.array = cArrCopyOf;
        }
        return oldSize;
    }

    /* renamed from: g */
    public void m234160g() {
        C74331g.f300294c.m234209c(this.array);
    }

    @NotNull
    public String toString() {
        return new String(this.array, 0, this.size);
    }

    @Override // tw3.InterfaceC74351q
    public void writeLong(long value) {
        mo234156c(String.valueOf(value));
    }
}
