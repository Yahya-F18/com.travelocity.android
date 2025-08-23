package p724x1;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import p724x1.C81400d;

/* compiled from: MultiParagraphIntrinsics.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u001a;\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"", "Lx1/d$c;", "Lx1/x;", "", "start", "end", "b", "(Ljava/util/List;II)Ljava/util/List;", "ui-text_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: x1.m */
/* loaded from: classes.dex */
public final class C81418m {
    /* renamed from: b */
    public static final List<C81400d.Range<Placeholder>> m257668b(List<C81400d.Range<Placeholder>> list, int i14, int i15) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i16 = 0; i16 < size; i16++) {
            C81400d.Range<Placeholder> range = list.get(i16);
            C81400d.Range<Placeholder> range2 = range;
            if (C81402e.m257552n(i14, i15, range2.m257468h(), range2.m257466f())) {
                arrayList.add(range);
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i17 = 0; i17 < size2; i17++) {
            C81400d.Range range3 = (C81400d.Range) arrayList.get(i17);
            if (i14 > range3.m257468h() || range3.m257466f() > i15) {
                throw new IllegalArgumentException("placeholder can not overlap with paragraph.");
            }
            arrayList2.add(new C81400d.Range(range3.m257467g(), range3.m257468h() - i14, range3.m257466f() - i14));
        }
        return arrayList2;
    }
}
