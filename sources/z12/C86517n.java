package z12;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import defpackage.C0004a0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mo.RandomAccessOneQuery;
import org.jetbrains.annotations.NotNull;
import p485oo.ExperimentalComponentWrapper;
import p485oo.RandomAccessOneContentResponse;
import y12.Element;
import y12.RandomAccessAPIData;
import y12.RandomAccessOne;
import y12.TemplateComponent;

/* compiled from: RandomAccessOneMapper.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\u000e\u001a\u00020\r*\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lmo/a$b;", "Ly12/m0;", "b", "(Lmo/a$b;)Ly12/m0;", "Lmo/a$c;", "Ly12/n0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lmo/a$c;)Ly12/n0;", "Loo/j4$a;", "Ly12/u0;", "d", "(Loo/j4$a;)Ly12/u0;", "Loo/l0$a;", "Ly12/l;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Loo/l0$a;)Ly12/l;", "fast-track_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: z12.n */
/* loaded from: classes19.dex */
public final class C86517n {
    /* renamed from: a */
    public static final Element m271519a(ExperimentalComponentWrapper.Element element) {
        return new Element(element.getExperimentalComponent().getType(), C0004a0.m3a(element.getExperimentalComponent().getMetadata()), C86510g.m271476a(element.getExperimentalComponent().getConfig()));
    }

    @NotNull
    /* renamed from: b */
    public static final RandomAccessAPIData m271520b(@NotNull RandomAccessOneQuery.Data data) {
        Intrinsics.checkNotNullParameter(data, "<this>");
        return new RandomAccessAPIData(m271521c(data.getRandomAccessOne()));
    }

    /* renamed from: c */
    public static final RandomAccessOne m271521c(RandomAccessOneQuery.RandomAccessOne randomAccessOne) {
        String id4 = randomAccessOne.getRandomAccessOneContentResponse().getId();
        List<RandomAccessOneContentResponse.Mapping> listM181547b = randomAccessOne.getRandomAccessOneContentResponse().m181547b();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM181547b, 10));
        Iterator<T> it = listM181547b.iterator();
        while (it.hasNext()) {
            arrayList.add(m271522d((RandomAccessOneContentResponse.Mapping) it.next()));
        }
        RandomAccessOneContentResponse.Metadata metadata = randomAccessOne.getRandomAccessOneContentResponse().getMetadata();
        return new RandomAccessOne(id4, arrayList, metadata != null ? C0004a0.m4b(metadata) : null);
    }

    /* renamed from: d */
    public static final TemplateComponent m271522d(RandomAccessOneContentResponse.Mapping mapping) {
        return new TemplateComponent(mapping.getExperimentalComponentWrapper().getId(), mapping.getExperimentalComponentWrapper().m181580a(), m271519a(mapping.getExperimentalComponentWrapper().getElement()));
    }
}
