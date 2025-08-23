package androidx.compose.foundation.text.input;

import androidx.compose.foundation.text.input.internal.C2472m;
import androidx.compose.foundation.text.input.internal.C2541t2;
import androidx.compose.foundation.text.input.internal.C2549v2;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p031b0.C5808d;
import p724x1.C81433t0;
import p724x1.C81435u0;

/* compiled from: TextFieldBuffer.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\b\n\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0001,B3\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ;\u0010!\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001f\u001a\u00020\f2\b\b\u0002\u0010 \u001a\u00020\fH\u0000¢\u0006\u0004\b!\u0010\"J\u001d\u0010#\u001a\u00060\u0001j\u0002`\u00022\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b#\u0010$J-\u0010#\u001a\u00060\u0001j\u0002`\u00022\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0019\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\fH\u0016¢\u0006\u0004\b#\u0010%J\u001b\u0010#\u001a\u00060\u0001j\u0002`\u00022\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b#\u0010(J\u000f\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020\u001b¢\u0006\u0004\b,\u0010-J\u0015\u0010.\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\f¢\u0006\u0004\b.\u0010/J(\u00103\u001a\u00020\u00032\b\b\u0002\u00101\u001a\u0002002\n\b\u0002\u00102\u001a\u0004\u0018\u000100H\u0000ø\u0001\u0000¢\u0006\u0004\b3\u00104R\u001a\u0010\u0007\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010=\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010<R\u0018\u0010?\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010>R\u001c\u0010A\u001a\u0002008\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u001d\u0010@R\u0014\u0010D\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bB\u0010CR\u0011\u0010F\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b5\u0010ER\u001a\u0010L\u001a\u00020G8FX\u0087\u0004¢\u0006\f\u0012\u0004\bJ\u0010K\u001a\u0004\bH\u0010IR*\u00101\u001a\u0002002\u0006\u0010M\u001a\u0002008F@FX\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b9\u0010N\"\u0004\bO\u0010P\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006Q"}, m122960d2 = {"Landroidx/compose/foundation/text/input/a;", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "Lb0/d;", "initialValue", "Landroidx/compose/foundation/text/input/internal/m;", "initialChanges", "originalValue", "Landroidx/compose/foundation/text/input/internal/t2;", "offsetMappingCalculator", "<init>", "(Lb0/d;Landroidx/compose/foundation/text/input/internal/m;Lb0/d;Landroidx/compose/foundation/text/input/internal/t2;)V", "", "replaceStart", "replaceEnd", "newLength", "", PhoneLaunchActivity.TAG, "(III)V", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "startExclusive", "endExclusive", "j", "(IZZ)V", "start", "end", "", TextNodeElement.JSON_PROPERTY_TEXT, "h", "(IILjava/lang/CharSequence;)V", "textStart", "textEnd", "i", "(IILjava/lang/CharSequence;II)V", "append", "(Ljava/lang/CharSequence;)Ljava/lang/Appendable;", "(Ljava/lang/CharSequence;II)Ljava/lang/Appendable;", "", "char", "(C)Ljava/lang/Appendable;", "", "toString", "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/CharSequence;", "g", "(I)V", "Lx1/t0;", "selection", "composition", "k", "(JLx1/t0;)Lb0/d;", "d", "Lb0/d;", "getOriginalValue$foundation_release", "()Lb0/d;", "e", "Landroidx/compose/foundation/text/input/internal/t2;", "Landroidx/compose/foundation/text/input/internal/v2;", "Landroidx/compose/foundation/text/input/internal/v2;", "buffer", "Landroidx/compose/foundation/text/input/internal/m;", "backingChangeTracker", "J", "selectionInChars", "b", "()Landroidx/compose/foundation/text/input/internal/m;", "changeTracker", "()I", "length", "Landroidx/compose/foundation/text/input/a$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Landroidx/compose/foundation/text/input/a$a;", "getChanges$annotations", "()V", "changes", "value", "()J", "setSelection-5zc-tL8", "(J)V", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.text.input.a */
/* loaded from: classes.dex */
public final class C2400a implements Appendable {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C5808d originalValue;

    /* renamed from: e, reason: from kotlin metadata */
    public final C2541t2 offsetMappingCalculator;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C2549v2 buffer;

    /* renamed from: g, reason: from kotlin metadata */
    public C2472m backingChangeTracker;

    /* renamed from: h, reason: from kotlin metadata */
    public long selectionInChars;

    /* compiled from: TextFieldBuffer.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bg\u0018\u00002\u00020\u0001J\u001d\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0007\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tø\u0001\u0002\u0082\u0002\u0011\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, m122960d2 = {"Landroidx/compose/foundation/text/input/a$a;", "", "", "changeIndex", "Lx1/t0;", "b", "(I)J", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()I", "changeCount", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.text.input.a$a */
    public interface a {
        /* renamed from: a */
        long mo9076a(int changeIndex);

        /* renamed from: b */
        long mo9077b(int changeIndex);

        /* renamed from: c */
        int mo9078c();
    }

    public C2400a(@NotNull C5808d c5808d, C2472m c2472m, @NotNull C5808d c5808d2, C2541t2 c2541t2) {
        this.originalValue = c5808d2;
        this.offsetMappingCalculator = c2541t2;
        this.buffer = new C2549v2(c5808d);
        this.backingChangeTracker = c2472m != null ? new C2472m(c2472m) : null;
        this.selectionInChars = c5808d.getSelection();
    }

    /* renamed from: l */
    public static /* synthetic */ C5808d m9064l(C2400a c2400a, long j14, C81433t0 c81433t0, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            j14 = c2400a.getSelectionInChars();
        }
        if ((i14 & 2) != 0) {
            c81433t0 = null;
        }
        return c2400a.m9075k(j14, c81433t0);
    }

    @NotNull
    /* renamed from: a */
    public final CharSequence m9065a() {
        return this.buffer;
    }

    @Override // java.lang.Appendable
    @NotNull
    public Appendable append(CharSequence text) {
        if (text != null) {
            m9070f(m9068d(), m9068d(), text.length());
            C2549v2 c2549v2 = this.buffer;
            C2549v2.m9759d(c2549v2, c2549v2.length(), this.buffer.length(), text, 0, 0, 24, null);
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public final C2472m m9066b() {
        C2472m c2472m = this.backingChangeTracker;
        if (c2472m != null) {
            return c2472m;
        }
        C2472m c2472m2 = new C2472m(null, 1, 0 == true ? 1 : 0);
        this.backingChangeTracker = c2472m2;
        return c2472m2;
    }

    @NotNull
    /* renamed from: c */
    public final a m9067c() {
        return m9066b();
    }

    /* renamed from: d */
    public final int m9068d() {
        return this.buffer.length();
    }

    /* renamed from: e, reason: from getter */
    public final long getSelectionInChars() {
        return this.selectionInChars;
    }

    /* renamed from: f */
    public final void m9070f(int replaceStart, int replaceEnd, int newLength) {
        int i14;
        m9066b().m9538f(replaceStart, replaceEnd, newLength);
        C2541t2 c2541t2 = this.offsetMappingCalculator;
        if (c2541t2 != null) {
            c2541t2.m9745e(replaceStart, replaceEnd, newLength);
        }
        int iMin = Math.min(replaceStart, replaceEnd);
        int iMax = Math.max(replaceStart, replaceEnd);
        int iM257765l = C81433t0.m257765l(getSelectionInChars());
        int iM257764k = C81433t0.m257764k(getSelectionInChars());
        if (iM257764k < iMin) {
            return;
        }
        if (iM257765l <= iMin && iMax <= iM257764k) {
            i14 = newLength - (iMax - iMin);
            if (iM257765l == iM257764k) {
                iM257765l += i14;
            }
            iMin = iM257764k + i14;
        } else if (iM257765l > iMin && iM257764k < iMax) {
            iMin += newLength;
            iM257765l = iMin;
        } else if (iM257765l >= iMax) {
            i14 = newLength - (iMax - iMin);
            iM257765l += i14;
            iMin = iM257764k + i14;
        } else if (iMin < iM257765l) {
            iM257765l = iMin + newLength;
            i14 = newLength - (iMax - iMin);
            iMin = iM257764k + i14;
        }
        this.selectionInChars = C81435u0.m257778b(iM257765l, iMin);
    }

    /* renamed from: g */
    public final void m9071g(int index) {
        m9074j(index, true, false);
        this.selectionInChars = C81435u0.m257777a(index);
    }

    /* renamed from: h */
    public final void m9072h(int start, int end, @NotNull CharSequence text) {
        m9073i(start, end, text, 0, text.length());
    }

    /* renamed from: i */
    public final void m9073i(int start, int end, @NotNull CharSequence text, int textStart, int textEnd) {
        if (start > end) {
            throw new IllegalArgumentException(("Expected start=" + start + " <= end=" + end).toString());
        }
        if (textStart <= textEnd) {
            m9070f(start, end, textEnd - textStart);
            this.buffer.m9762c(start, end, text, textStart, textEnd);
            return;
        }
        throw new IllegalArgumentException(("Expected textStart=" + textStart + " <= textEnd=" + textEnd).toString());
    }

    /* renamed from: j */
    public final void m9074j(int index, boolean startExclusive, boolean endExclusive) {
        int i14 = startExclusive ? 0 : -1;
        int iM9068d = m9068d();
        if (!endExclusive) {
            iM9068d++;
        }
        if (i14 > index || index >= iM9068d) {
            throw new IllegalArgumentException(("Expected " + index + " to be in [" + i14 + ", " + iM9068d + ')').toString());
        }
    }

    @NotNull
    /* renamed from: k */
    public final C5808d m9075k(long selection, C81433t0 composition) {
        return new C5808d(this.buffer.toString(), selection, composition, null, 8, null);
    }

    @NotNull
    public String toString() {
        return this.buffer.toString();
    }

    @Override // java.lang.Appendable
    @NotNull
    public Appendable append(CharSequence text, int start, int end) {
        if (text != null) {
            m9070f(m9068d(), m9068d(), end - start);
            C2549v2 c2549v2 = this.buffer;
            C2549v2.m9759d(c2549v2, c2549v2.length(), this.buffer.length(), text.subSequence(start, end), 0, 0, 24, null);
        }
        return this;
    }

    @Override // java.lang.Appendable
    @NotNull
    public Appendable append(char c14) {
        m9070f(m9068d(), m9068d(), 1);
        C2549v2 c2549v2 = this.buffer;
        C2549v2.m9759d(c2549v2, c2549v2.length(), this.buffer.length(), String.valueOf(c14), 0, 0, 24, null);
        return this;
    }

    public /* synthetic */ C2400a(C5808d c5808d, C2472m c2472m, C5808d c5808d2, C2541t2 c2541t2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(c5808d, (i14 & 2) != 0 ? null : c2472m, (i14 & 4) != 0 ? c5808d : c5808d2, (i14 & 8) != 0 ? null : c2541t2);
    }
}
