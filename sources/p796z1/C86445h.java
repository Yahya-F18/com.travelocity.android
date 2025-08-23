package p796z1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: SegmentFinder.android.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lz1/h;", "Lz1/d;", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lz1/g;", "wordIterator", "<init>", "(Ljava/lang/CharSequence;Lz1/g;)V", "", "offset", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(I)I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "d", "Ljava/lang/CharSequence;", "Lz1/g;", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: z1.h */
/* loaded from: classes.dex */
public final class C86445h implements InterfaceC86441d {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final CharSequence text;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C86444g wordIterator;

    public C86445h(@NotNull CharSequence charSequence, @NotNull C86444g c86444g) {
        this.text = charSequence;
        this.wordIterator = c86444g;
    }

    @Override // p796z1.InterfaceC86441d
    /* renamed from: a */
    public int mo271226a(int offset) {
        do {
            offset = this.wordIterator.m271249o(offset);
            if (offset == -1 || offset == 0) {
                return -1;
            }
        } while (Character.isWhitespace(this.text.charAt(offset - 1)));
        return offset;
    }

    @Override // p796z1.InterfaceC86441d
    /* renamed from: b */
    public int mo271227b(int offset) {
        do {
            offset = this.wordIterator.m271248n(offset);
            if (offset == -1 || offset == this.text.length()) {
                return -1;
            }
        } while (Character.isWhitespace(this.text.charAt(offset)));
        return offset;
    }

    @Override // p796z1.InterfaceC86441d
    /* renamed from: c */
    public int mo271228c(int offset) {
        do {
            offset = this.wordIterator.m271249o(offset);
            if (offset == -1) {
                return -1;
            }
        } while (Character.isWhitespace(this.text.charAt(offset)));
        return offset;
    }

    @Override // p796z1.InterfaceC86441d
    /* renamed from: d */
    public int mo271229d(int offset) {
        do {
            offset = this.wordIterator.m271248n(offset);
            if (offset == -1) {
                return -1;
            }
        } while (Character.isWhitespace(this.text.charAt(offset - 1)));
        return offset;
    }
}
