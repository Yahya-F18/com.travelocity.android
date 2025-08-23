package ib2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kb2.InterfaceC39110s0;
import kb2.TripsFormContainerVM;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import s30.TripsFormContainer;

/* compiled from: TripsFormContainerFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lib2/c;", "", "<init>", "()V", "Ls30/cb;", "data", "Lkb2/s0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ls30/cb;)Lkb2/s0;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ib2.c */
/* loaded from: classes19.dex */
public final class C33995c {

    /* renamed from: a */
    @NotNull
    public static final C33995c f128974a = new C33995c();

    /* renamed from: a */
    public InterfaceC39110s0 m101153a(TripsFormContainer data) {
        List<TripsFormContainer.Element> listM210766a;
        if (data == null || (listM210766a = data.m210766a()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listM210766a.iterator();
        while (it.hasNext()) {
            InterfaceC39110s0 interfaceC39110s0M101152a = C33994b.f128973a.m101152a(((TripsFormContainer.Element) it.next()).getTripsComposableElement());
            if (interfaceC39110s0M101152a != null) {
                arrayList.add(interfaceC39110s0M101152a);
            }
        }
        return new TripsFormContainerVM(arrayList);
    }
}
