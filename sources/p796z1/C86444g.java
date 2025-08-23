package p796z1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.text.BreakIterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import p761y1.C84581x;

/* compiled from: WordIterator.android.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u000f2\u00020\u0001:\u0001!B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\rJ\u0015\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\rJ\u0015\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\rJ\u0015\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001b\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001c\u0010\u0015J\u0017\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u0015J\u0017\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001e\u0010\u0015J\u0017\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001f\u0010\u0015J\u0017\u0010!\u001a\u00020 2\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010$R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010$R\u0014\u0010'\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010&¨\u0006("}, m122960d2 = {"Lz1/g;", "", "", "charSequence", "", "start", "end", "Ljava/util/Locale;", C20314k.a.f69542n, "<init>", "(Ljava/lang/CharSequence;IILjava/util/Locale;)V", "offset", "n", "(I)I", "o", "e", "d", PhoneLaunchActivity.TAG, "g", "", "i", "(I)Z", "k", "getPrevWordBeginningOnTwoWordsBoundary", "b", "(IZ)I", "getNextWordEndOnTwoWordBoundary", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "m", "l", "h", "j", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)V", "Ljava/lang/CharSequence;", "I", "Ljava/text/BreakIterator;", "Ljava/text/BreakIterator;", "iterator", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: z1.g */
/* loaded from: classes.dex */
public final class C86444g {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    public static final int f356729f = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final CharSequence charSequence;

    /* renamed from: b, reason: from kotlin metadata */
    public final int start;

    /* renamed from: c, reason: from kotlin metadata */
    public final int end;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final BreakIterator iterator;

    /* compiled from: WordIterator.android.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lz1/g$a;", "", "<init>", "()V", "", "cp", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)Z", "WINDOW_WIDTH", "I", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: z1.g$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final boolean m271250a(int cp4) {
            int type = Character.getType(cp4);
            return type == 23 || type == 20 || type == 22 || type == 30 || type == 29 || type == 24 || type == 21;
        }

        public Companion() {
        }
    }

    public C86444g(@NotNull CharSequence charSequence, int i14, int i15, Locale locale) {
        this.charSequence = charSequence;
        if (i14 < 0 || i14 > charSequence.length()) {
            throw new IllegalArgumentException("input start index is outside the CharSequence");
        }
        if (i15 < 0 || i15 > charSequence.length()) {
            throw new IllegalArgumentException("input end index is outside the CharSequence");
        }
        BreakIterator wordInstance = BreakIterator.getWordInstance(locale);
        this.iterator = wordInstance;
        this.start = Math.max(0, i14 - 50);
        this.end = Math.min(charSequence.length(), i15 + 50);
        wordInstance.setText(new C84581x(charSequence, i14, i15));
    }

    /* renamed from: a */
    public final void m271235a(int offset) {
        int i14 = this.start;
        if (offset > this.end || i14 > offset) {
            throw new IllegalArgumentException(("Invalid offset: " + offset + ". Valid range is [" + this.start + " , " + this.end + ']').toString());
        }
    }

    /* renamed from: b */
    public final int m271236b(int offset, boolean getPrevWordBeginningOnTwoWordsBoundary) {
        m271235a(offset);
        if (m271244j(offset)) {
            return (!this.iterator.isBoundary(offset) || (m271242h(offset) && getPrevWordBeginningOnTwoWordsBoundary)) ? this.iterator.preceding(offset) : offset;
        }
        if (m271242h(offset)) {
            return this.iterator.preceding(offset);
        }
        return -1;
    }

    /* renamed from: c */
    public final int m271237c(int offset, boolean getNextWordEndOnTwoWordBoundary) {
        m271235a(offset);
        if (m271242h(offset)) {
            return (!this.iterator.isBoundary(offset) || (m271244j(offset) && getNextWordEndOnTwoWordBoundary)) ? this.iterator.following(offset) : offset;
        }
        if (m271244j(offset)) {
            return this.iterator.following(offset);
        }
        return -1;
    }

    /* renamed from: d */
    public final int m271238d(int offset) {
        return m271237c(offset, true);
    }

    /* renamed from: e */
    public final int m271239e(int offset) {
        return m271236b(offset, true);
    }

    /* renamed from: f */
    public final int m271240f(int offset) {
        m271235a(offset);
        while (offset != -1 && !m271247m(offset)) {
            offset = m271249o(offset);
        }
        return offset;
    }

    /* renamed from: g */
    public final int m271241g(int offset) {
        m271235a(offset);
        while (offset != -1 && !m271246l(offset)) {
            offset = m271248n(offset);
        }
        return offset;
    }

    /* renamed from: h */
    public final boolean m271242h(int offset) {
        return offset <= this.end && this.start + 1 <= offset && Character.isLetterOrDigit(Character.codePointBefore(this.charSequence, offset));
    }

    /* renamed from: i */
    public final boolean m271243i(int offset) {
        int i14 = this.start + 1;
        if (offset > this.end || i14 > offset) {
            return false;
        }
        return INSTANCE.m271250a(Character.codePointBefore(this.charSequence, offset));
    }

    /* renamed from: j */
    public final boolean m271244j(int offset) {
        return offset < this.end && this.start <= offset && Character.isLetterOrDigit(Character.codePointAt(this.charSequence, offset));
    }

    /* renamed from: k */
    public final boolean m271245k(int offset) {
        int i14 = this.start;
        if (offset >= this.end || i14 > offset) {
            return false;
        }
        return INSTANCE.m271250a(Character.codePointAt(this.charSequence, offset));
    }

    /* renamed from: l */
    public final boolean m271246l(int offset) {
        return !m271245k(offset) && m271243i(offset);
    }

    /* renamed from: m */
    public final boolean m271247m(int offset) {
        return m271245k(offset) && !m271243i(offset);
    }

    /* renamed from: n */
    public final int m271248n(int offset) {
        m271235a(offset);
        return this.iterator.following(offset);
    }

    /* renamed from: o */
    public final int m271249o(int offset) {
        m271235a(offset);
        return this.iterator.preceding(offset);
    }
}
