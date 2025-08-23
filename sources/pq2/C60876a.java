package pq2;

import com.expedia.bookings.growth.utils.ShareLogConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.ChildInput;
import md0.RoomInput;
import md0.UserSelectedFiltersInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: SocialShareExtensions.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\t\u001a%\u0010\u0006\u001a\u00020\u0005*\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001aI\u0010\f\u001a\u00020\u0005*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u001a\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u0002\u0018\u00010\b¢\u0006\u0004\b\f\u0010\r\u001aO\u0010\u0010\u001a\u00020\u0005*\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u000e2\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u001a\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u0002\u0018\u00010\b¢\u0006\u0004\b\u0010\u0010\u0011\u001aA\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002*\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\b2\u001a\b\u0002\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00020\bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a#\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a'\u0010\u0017\u001a\u00020\u0005*\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0002H\u0002¢\u0006\u0004\b\u0017\u0010\u0007¨\u0006\u0018"}, m122960d2 = {"", "Lmd0/uz4;", "", "Lmd0/y63;", ShareLogConstants.ROOMS, "", "b", "(Ljava/util/List;Ljava/util/List;)V", "", "", "multiRoomAdults", "multiRoomChildren", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/List;Ljava/util/Map;Ljava/util/Map;)V", "", "", "d", "(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)V", "e", "(Ljava/util/Map;Ljava/util/Map;)Ljava/util/List;", PhoneLaunchActivity.TAG, "(Ljava/util/List;)Ljava/util/List;", "roomsList", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pq2.a */
/* loaded from: classes2.dex */
public final class C60876a {
    /* renamed from: a */
    public static final void m190249a(List<UserSelectedFiltersInput> list, List<String> list2) {
        int i14 = 0;
        for (String str : list2) {
            i14++;
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            list.add(new UserSelectedFiltersInput(companion.m146518b(PackageUnrealDealsConstantsKt.CARD_LINK_ROOM_PREFIX + i14), companion.m146518b(str)));
        }
    }

    /* renamed from: b */
    public static final void m190250b(@NotNull List<UserSelectedFiltersInput> list, @NotNull List<RoomInput> rooms) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(rooms, "rooms");
        m190249a(list, m190254f(rooms));
    }

    /* renamed from: c */
    public static final void m190251c(@NotNull List<UserSelectedFiltersInput> list, Map<Integer, Integer> map, Map<Integer, ? extends List<Integer>> map2) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (map != null) {
            if (map2 == null) {
                map2 = C41077t.m123590j();
            }
            m190249a(list, m190254f(m190253e(map, map2)));
        }
    }

    /* renamed from: d */
    public static final void m190252d(@NotNull Map<String, String> map, Map<Integer, Integer> map2, Map<Integer, ? extends List<Integer>> map3) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        if (map2 != null) {
            if (map3 == null) {
                map3 = C41077t.m123590j();
            }
            Iterator<T> it = m190254f(m190253e(map2, map3)).iterator();
            int i14 = 0;
            while (it.hasNext()) {
                i14++;
                map.put(PackageUnrealDealsConstantsKt.CARD_LINK_ROOM_PREFIX + i14, (String) it.next());
            }
        }
    }

    /* renamed from: e */
    public static final List<RoomInput> m190253e(Map<Integer, Integer> map, Map<Integer, ? extends List<Integer>> map2) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            int iIntValue2 = entry.getValue().intValue();
            List<Integer> listM123527n = map2.get(Integer.valueOf(iIntValue));
            if (listM123527n == null) {
                listM123527n = C41063f.m123527n();
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator<Integer> it = listM123527n.iterator();
            while (it.hasNext()) {
                arrayList2.add(new ChildInput(it.next().intValue()));
            }
            arrayList.add(new RoomInput(iIntValue2, !arrayList2.isEmpty() ? AbstractC46506w0.INSTANCE.m146518b(arrayList2) : AbstractC46506w0.INSTANCE.m146517a()));
        }
        return arrayList;
    }

    /* renamed from: f */
    public static final List<String> m190254f(List<RoomInput> list) {
        ArrayList arrayList = new ArrayList();
        for (RoomInput roomInput : list) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append(PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX + roomInput.getAdults());
            List<ChildInput> listM146515a = roomInput.m162682b().m146515a();
            if (listM146515a != null) {
                Iterator<ChildInput> it = listM146515a.iterator();
                while (it.hasNext()) {
                    sb4.append(":c" + it.next().getAge());
                }
            }
            String string = sb4.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            arrayList.add(string);
        }
        return arrayList;
    }
}
