package p166d2;

import kotlin.Metadata;

/* compiled from: EditCommand.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u001f\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"", "high", "low", "", "b", "(CC)Z", "ui-text_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: d2.j */
/* loaded from: classes.dex */
public final class C21157j {
    /* renamed from: b */
    public static final boolean m62080b(char c14, char c15) {
        return Character.isHighSurrogate(c14) && Character.isLowSurrogate(c15);
    }
}
