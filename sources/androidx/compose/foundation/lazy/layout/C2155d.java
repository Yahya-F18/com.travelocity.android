package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.lazy.layout.InterfaceC2153c;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import p500p0.C59138b;

/* compiled from: IntervalList.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u001a-\u0010\u0005\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"T", "Lp0/b;", "Landroidx/compose/foundation/lazy/layout/c$a;", "", "itemIndex", "b", "(Lp0/b;I)I", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.lazy.layout.d */
/* loaded from: classes.dex */
public final class C2155d {
    /* renamed from: b */
    public static final <T> int m8033b(C59138b<InterfaceC2153c.a<T>> c59138b, int i14) {
        int size = c59138b.getSize() - 1;
        int i15 = 0;
        while (i15 < size) {
            int i16 = ((size - i15) / 2) + i15;
            int startIndex = c59138b.m185078p()[i16].getStartIndex();
            if (startIndex != i14) {
                if (startIndex < i14) {
                    i15 = i16 + 1;
                    if (i14 < c59138b.m185078p()[i15].getStartIndex()) {
                    }
                } else {
                    size = i16 - 1;
                }
            }
            return i16;
        }
        return i15;
    }
}
