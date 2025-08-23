package p166d2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: EditCommand.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u0017\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\u0012¨\u0006\u001a"}, m122960d2 = {"Ld2/h;", "Ld2/i;", "", "lengthBeforeCursor", "lengthAfterCursor", "<init>", "(II)V", "Ld2/l;", "buffer", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ld2/l;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "I", "getLengthBeforeCursor", "b", "getLengthAfterCursor", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: d2.h, reason: from toString */
/* loaded from: classes.dex */
public final class DeleteSurroundingTextInCodePointsCommand implements InterfaceC21155i {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int lengthBeforeCursor;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int lengthAfterCursor;

    public DeleteSurroundingTextInCodePointsCommand(int i14, int i15) {
        this.lengthBeforeCursor = i14;
        this.lengthAfterCursor = i15;
        if (i14 < 0 || i15 < 0) {
            throw new IllegalArgumentException(("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i14 + " and " + i15 + " respectively.").toString());
        }
    }

    @Override // p166d2.InterfaceC21155i
    /* renamed from: a */
    public void mo9339a(@NotNull C21161l buffer) {
        int i14 = this.lengthBeforeCursor;
        int i15 = 0;
        int i16 = 0;
        int selectionStart = 0;
        while (true) {
            if (i16 < i14) {
                int i17 = selectionStart + 1;
                if (buffer.getSelectionStart() <= i17) {
                    selectionStart = buffer.getSelectionStart();
                    break;
                } else {
                    selectionStart = C21157j.m62080b(buffer.m62090c((buffer.getSelectionStart() - i17) + (-1)), buffer.m62090c(buffer.getSelectionStart() - i17)) ? selectionStart + 2 : i17;
                    i16++;
                }
            } else {
                break;
            }
        }
        int i18 = this.lengthAfterCursor;
        int iM62095h = 0;
        while (true) {
            if (i15 >= i18) {
                break;
            }
            int i19 = iM62095h + 1;
            if (buffer.getSelectionEnd() + i19 >= buffer.m62095h()) {
                iM62095h = buffer.m62095h() - buffer.getSelectionEnd();
                break;
            } else {
                iM62095h = C21157j.m62080b(buffer.m62090c((buffer.getSelectionEnd() + i19) + (-1)), buffer.m62090c(buffer.getSelectionEnd() + i19)) ? iM62095h + 2 : i19;
                i15++;
            }
        }
        buffer.m62089b(buffer.getSelectionEnd(), buffer.getSelectionEnd() + iM62095h);
        buffer.m62089b(buffer.getSelectionStart() - selectionStart, buffer.getSelectionStart());
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeleteSurroundingTextInCodePointsCommand)) {
            return false;
        }
        DeleteSurroundingTextInCodePointsCommand deleteSurroundingTextInCodePointsCommand = (DeleteSurroundingTextInCodePointsCommand) other;
        return this.lengthBeforeCursor == deleteSurroundingTextInCodePointsCommand.lengthBeforeCursor && this.lengthAfterCursor == deleteSurroundingTextInCodePointsCommand.lengthAfterCursor;
    }

    public int hashCode() {
        return (this.lengthBeforeCursor * 31) + this.lengthAfterCursor;
    }

    @NotNull
    public String toString() {
        return "DeleteSurroundingTextInCodePointsCommand(lengthBeforeCursor=" + this.lengthBeforeCursor + ", lengthAfterCursor=" + this.lengthAfterCursor + ')';
    }
}
