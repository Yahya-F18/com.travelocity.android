package com.expedia.bookings.tnl;

import com.expedia.bookings.data.abacus.AbacusUtils;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.features.Features;
import com.expedia.bookings.features.NamedFeatureDelegate;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.utils.KotlinExtKt;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41064g;
import kotlin.collections.C41068k;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import pz2.EnumC61723j;
import w12.EnumC78671a;

/* compiled from: ExperimentsProvider.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u0007J\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/tnl/ExperimentsProvider;", "", "uuidProvider", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "<init>", "(Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;)V", "provideDuaidToExperimentMap", "", "", "", "", "provideExperiments", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class ExperimentsProvider {

    @NotNull
    private final DeviceUserAgentIdProvider uuidProvider;

    public ExperimentsProvider(@NotNull DeviceUserAgentIdProvider uuidProvider) {
        Intrinsics.checkNotNullParameter(uuidProvider, "uuidProvider");
        this.uuidProvider = uuidProvider;
    }

    @NotNull
    public final Map<String, List<Long>> provideDuaidToExperimentMap() throws NoSuchFieldException, SecurityException {
        List<Long> listProvideExperiments = provideExperiments();
        String guid = this.uuidProvider.getGuid();
        List<Long> list = listProvideExperiments;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((Number) obj).longValue() <= 47299) {
                arrayList.add(obj);
            }
        }
        Pair pairM122991a = TuplesKt.m122991a(guid, arrayList);
        String duaid = this.uuidProvider.getDuaid();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            if (((Number) obj2).longValue() > 47299) {
                arrayList2.add(obj2);
            }
        }
        return C41077t.m123594n(pairM122991a, TuplesKt.m122991a(duaid, arrayList2));
    }

    @NotNull
    public final List<Long> provideExperiments() throws NoSuchFieldException, SecurityException {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        EnumEntries<TnLMVTValue> entries = TnLMVTValue.getEntries();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(entries, 10));
        Iterator<TnLMVTValue> it = entries.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(it.next().getExperimentId()));
        }
        C41068k.m123544E(linkedHashSet, arrayList);
        EnumEntries<EnumC78671a> enumEntriesM247022b = EnumC78671a.m247022b();
        ArrayList arrayList2 = new ArrayList();
        Iterator<EnumC78671a> it4 = enumEntriesM247022b.iterator();
        while (it4.hasNext()) {
            Long lQ = StringsKt.m130275q(it4.next().getId());
            if (lQ != null) {
                arrayList2.add(lQ);
            }
        }
        C41068k.m123544E(linkedHashSet, arrayList2);
        EnumEntries<EnumC61723j> enumEntriesM192523b = EnumC61723j.m192523b();
        ArrayList arrayList3 = new ArrayList();
        Iterator<EnumC61723j> it5 = enumEntriesM192523b.iterator();
        while (it5.hasNext()) {
            Long lQ2 = StringsKt.m130275q(it5.next().getId());
            if (lQ2 != null) {
                arrayList3.add(lQ2);
            }
        }
        C41068k.m123544E(linkedHashSet, arrayList3);
        Field[] declaredFields = Features.INSTANCE.getAll().getClass().getDeclaredFields();
        Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
        ArrayList<Field> arrayList4 = new ArrayList();
        for (Field field : declaredFields) {
            if (Intrinsics.m123810e(field.getGenericType(), NamedFeatureDelegate.class)) {
                arrayList4.add(field);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        for (Field field2 : arrayList4) {
            Features all = Features.INSTANCE.getAll();
            String name = field2.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            Object privateProperty = KotlinExtKt.getPrivateProperty(all, name);
            if (privateProperty != null) {
                arrayList5.add(privateProperty);
            }
        }
        ArrayList arrayList6 = new ArrayList();
        Iterator it6 = arrayList5.iterator();
        while (it6.hasNext()) {
            Long lQ3 = StringsKt.m130275q(String.valueOf(KotlinExtKt.getPrivateProperty(it6.next(), "id")));
            if (lQ3 != null) {
                arrayList6.add(lQ3);
            }
        }
        C41068k.m123544E(linkedHashSet, arrayList6);
        List<Integer> activeTests = AbacusUtils.getActiveTests();
        Intrinsics.checkNotNullExpressionValue(activeTests, "getActiveTests(...)");
        List<Integer> list = activeTests;
        ArrayList arrayList7 = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it7 = list.iterator();
        while (it7.hasNext()) {
            arrayList7.add(Long.valueOf(((Integer) it7.next()).intValue()));
        }
        C41068k.m123544E(linkedHashSet, arrayList7);
        return CollectionsKt.m123352q1(linkedHashSet);
    }
}
