package p761y1;

import android.text.Layout;
import android.text.Spanned;
import android.text.TextPaint;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.text.BreakIterator;
import java.util.Comparator;
import java.util.PriorityQueue;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p004a2.C0119e;
import p004a2.C0120f;

/* compiled from: LayoutIntrinsics.android.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"", TextNodeElement.JSON_PROPERTY_TEXT, "Landroid/text/TextPaint;", "paint", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/CharSequence;Landroid/text/TextPaint;)F", "desiredWidth", "charSequence", "textPaint", "", "e", "(FLjava/lang/CharSequence;Landroid/text/TextPaint;)Z", "ui-text_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: y1.e0 */
/* loaded from: classes.dex */
public final class C84544e0 {
    /* renamed from: c */
    public static final float m266085c(@NotNull CharSequence charSequence, @NotNull TextPaint textPaint) {
        BreakIterator lineInstance = BreakIterator.getLineInstance(textPaint.getTextLocale());
        int i14 = 0;
        lineInstance.setText(new C84581x(charSequence, 0, charSequence.length()));
        PriorityQueue<Pair> priorityQueue = new PriorityQueue(10, new Comparator() { // from class: y1.d0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C84544e0.m266086d((Pair) obj, (Pair) obj2);
            }
        });
        int next = lineInstance.next();
        while (true) {
            int i15 = i14;
            i14 = next;
            if (i14 == -1) {
                break;
            }
            if (priorityQueue.size() < 10) {
                priorityQueue.add(new Pair(Integer.valueOf(i15), Integer.valueOf(i14)));
            } else {
                Pair pair = (Pair) priorityQueue.peek();
                if (pair != null && ((Number) pair.m122971f()).intValue() - ((Number) pair.m122970e()).intValue() < i14 - i15) {
                    priorityQueue.poll();
                    priorityQueue.add(new Pair(Integer.valueOf(i15), Integer.valueOf(i14)));
                }
            }
            next = lineInstance.next();
        }
        float fMax = 0.0f;
        for (Pair pair2 : priorityQueue) {
            fMax = Math.max(fMax, Layout.getDesiredWidth(charSequence, ((Number) pair2.m122967a()).intValue(), ((Number) pair2.m122968b()).intValue(), textPaint));
        }
        return fMax;
    }

    /* renamed from: d */
    public static final int m266086d(Pair pair, Pair pair2) {
        return (((Number) pair.m122971f()).intValue() - ((Number) pair.m122970e()).intValue()) - (((Number) pair2.m122971f()).intValue() - ((Number) pair2.m122970e()).intValue());
    }

    /* renamed from: e */
    public static final boolean m266087e(float f14, CharSequence charSequence, TextPaint textPaint) {
        if (f14 == 0.0f) {
            return false;
        }
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            if (C84550h0.m266098a(spanned, C0120f.class) || C84550h0.m266098a(spanned, C0119e.class)) {
                return true;
            }
        }
        return textPaint.getLetterSpacing() != 0.0f;
    }
}
