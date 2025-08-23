package p166d2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p724x1.C81400d;

/* compiled from: EditCommand.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0019\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u0016R\u0011\u0010\t\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0018¨\u0006\u001f"}, m122960d2 = {"Ld2/o0;", "Ld2/i;", "Lx1/d;", "annotatedString", "", "newCursorPosition", "<init>", "(Lx1/d;I)V", "", TextNodeElement.JSON_PROPERTY_TEXT, "(Ljava/lang/String;I)V", "Ld2/l;", "buffer", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ld2/l;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "Lx1/d;", "getAnnotatedString", "()Lx1/d;", "b", "I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: d2.o0, reason: from toString */
/* loaded from: classes.dex */
public final class SetComposingTextCommand implements InterfaceC21155i {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C81400d annotatedString;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int newCursorPosition;

    public SetComposingTextCommand(@NotNull C81400d c81400d, int i14) {
        this.annotatedString = c81400d;
        this.newCursorPosition = i14;
    }

    @Override // p166d2.InterfaceC21155i
    /* renamed from: a */
    public void mo9339a(@NotNull C21161l buffer) {
        if (buffer.m62099l()) {
            int compositionStart = buffer.getCompositionStart();
            buffer.m62100m(buffer.getCompositionStart(), buffer.getCompositionEnd(), m62122c());
            if (m62122c().length() > 0) {
                buffer.m62101n(compositionStart, m62122c().length() + compositionStart);
            }
        } else {
            int selectionStart = buffer.getSelectionStart();
            buffer.m62100m(buffer.getSelectionStart(), buffer.getSelectionEnd(), m62122c());
            if (m62122c().length() > 0) {
                buffer.m62101n(selectionStart, m62122c().length() + selectionStart);
            }
        }
        int iM62094g = buffer.m62094g();
        int i14 = this.newCursorPosition;
        buffer.m62102o(C41123b.m123979q(i14 > 0 ? (iM62094g + i14) - 1 : (iM62094g + i14) - m62122c().length(), 0, buffer.m62095h()));
    }

    /* renamed from: b, reason: from getter */
    public final int getNewCursorPosition() {
        return this.newCursorPosition;
    }

    @NotNull
    /* renamed from: c */
    public final String m62122c() {
        return this.annotatedString.getCom.expediagroup.ui.platform.mojo.protocol.model.TextNodeElement.JSON_PROPERTY_TEXT java.lang.String();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SetComposingTextCommand)) {
            return false;
        }
        SetComposingTextCommand setComposingTextCommand = (SetComposingTextCommand) other;
        return Intrinsics.m123810e(m62122c(), setComposingTextCommand.m62122c()) && this.newCursorPosition == setComposingTextCommand.newCursorPosition;
    }

    public int hashCode() {
        return (m62122c().hashCode() * 31) + this.newCursorPosition;
    }

    @NotNull
    public String toString() {
        return "SetComposingTextCommand(text='" + m62122c() + "', newCursorPosition=" + this.newCursorPosition + ')';
    }

    public SetComposingTextCommand(@NotNull String str, int i14) {
        this(new C81400d(str, null, null, 6, null), i14);
    }
}
