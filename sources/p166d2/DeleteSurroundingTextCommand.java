package p166d2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: EditCommand.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u0017\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\u0012¨\u0006\u001a"}, m122960d2 = {"Ld2/g;", "Ld2/i;", "", "lengthBeforeCursor", "lengthAfterCursor", "<init>", "(II)V", "Ld2/l;", "buffer", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ld2/l;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "I", "getLengthBeforeCursor", "b", "getLengthAfterCursor", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: d2.g, reason: from toString */
/* loaded from: classes.dex */
public final class DeleteSurroundingTextCommand implements InterfaceC21155i {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int lengthBeforeCursor;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int lengthAfterCursor;

    public DeleteSurroundingTextCommand(int i14, int i15) {
        this.lengthBeforeCursor = i14;
        this.lengthAfterCursor = i15;
        if (i14 < 0 || i15 < 0) {
            throw new IllegalArgumentException(("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i14 + " and " + i15 + " respectively.").toString());
        }
    }

    @Override // p166d2.InterfaceC21155i
    /* renamed from: a */
    public void mo9339a(@NotNull C21161l buffer) {
        int selectionEnd = buffer.getSelectionEnd();
        int i14 = this.lengthAfterCursor;
        int iM62095h = selectionEnd + i14;
        if (((selectionEnd ^ iM62095h) & (i14 ^ iM62095h)) < 0) {
            iM62095h = buffer.m62095h();
        }
        buffer.m62089b(buffer.getSelectionEnd(), Math.min(iM62095h, buffer.m62095h()));
        int selectionStart = buffer.getSelectionStart();
        int i15 = this.lengthBeforeCursor;
        int i16 = selectionStart - i15;
        if (((i15 ^ selectionStart) & (selectionStart ^ i16)) < 0) {
            i16 = 0;
        }
        buffer.m62089b(Math.max(0, i16), buffer.getSelectionStart());
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeleteSurroundingTextCommand)) {
            return false;
        }
        DeleteSurroundingTextCommand deleteSurroundingTextCommand = (DeleteSurroundingTextCommand) other;
        return this.lengthBeforeCursor == deleteSurroundingTextCommand.lengthBeforeCursor && this.lengthAfterCursor == deleteSurroundingTextCommand.lengthAfterCursor;
    }

    public int hashCode() {
        return (this.lengthBeforeCursor * 31) + this.lengthAfterCursor;
    }

    @NotNull
    public String toString() {
        return "DeleteSurroundingTextCommand(lengthBeforeCursor=" + this.lengthBeforeCursor + ", lengthAfterCursor=" + this.lengthAfterCursor + ')';
    }
}
