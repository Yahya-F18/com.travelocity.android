package p665v7;

import android.database.Cursor;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.C41080w;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p385io.CloseableKt;
import org.jetbrains.annotations.NotNull;
import p665v7.C77329e;
import p767y7.InterfaceC84911g;

/* compiled from: TableInfo.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\n\u001a\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a+\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a'\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0016\u0010\n\u001a)\u0010\u001a\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Ly7/g;", "database", "", "tableName", "Lv7/e;", PhoneLaunchActivity.TAG, "(Ly7/g;Ljava/lang/String;)Lv7/e;", "", "Lv7/e$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ly7/g;Ljava/lang/String;)Ljava/util/Set;", "Landroid/database/Cursor;", "cursor", "", "Lv7/e$d;", "b", "(Landroid/database/Cursor;)Ljava/util/List;", "", "Lv7/e$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ly7/g;Ljava/lang/String;)Ljava/util/Map;", "Lv7/e$e;", "e", "name", "", "unique", "d", "(Ly7/g;Ljava/lang/String;Z)Lv7/e$e;", "room-runtime_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: v7.f */
/* loaded from: classes12.dex */
public final class C77330f {
    /* renamed from: a */
    public static final Map<String, C77329e.a> m242649a(InterfaceC84911g interfaceC84911g, String str) {
        Cursor cursorMo22677M0 = interfaceC84911g.mo22677M0("PRAGMA table_info(`" + str + "`)");
        try {
            if (cursorMo22677M0.getColumnCount() <= 0) {
                Map<String, C77329e.a> mapM123590j = C41077t.m123590j();
                CloseableKt.m123703a(cursorMo22677M0, null);
                return mapM123590j;
            }
            int columnIndex = cursorMo22677M0.getColumnIndex("name");
            int columnIndex2 = cursorMo22677M0.getColumnIndex("type");
            int columnIndex3 = cursorMo22677M0.getColumnIndex("notnull");
            int columnIndex4 = cursorMo22677M0.getColumnIndex("pk");
            int columnIndex5 = cursorMo22677M0.getColumnIndex("dflt_value");
            Map mapM123581c = C41076s.m123581c();
            while (cursorMo22677M0.moveToNext()) {
                String name = cursorMo22677M0.getString(columnIndex);
                String type = cursorMo22677M0.getString(columnIndex2);
                boolean z14 = cursorMo22677M0.getInt(columnIndex3) != 0;
                int i14 = cursorMo22677M0.getInt(columnIndex4);
                String string = cursorMo22677M0.getString(columnIndex5);
                Intrinsics.checkNotNullExpressionValue(name, "name");
                Intrinsics.checkNotNullExpressionValue(type, "type");
                mapM123581c.put(name, new C77329e.a(name, type, z14, i14, string, 2));
            }
            Map<String, C77329e.a> mapM123580b = C41076s.m123580b(mapM123581c);
            CloseableKt.m123703a(cursorMo22677M0, null);
            return mapM123580b;
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                CloseableKt.m123703a(cursorMo22677M0, th4);
                throw th5;
            }
        }
    }

    /* renamed from: b */
    public static final List<C77329e.d> m242650b(Cursor cursor) {
        int columnIndex = cursor.getColumnIndex("id");
        int columnIndex2 = cursor.getColumnIndex("seq");
        int columnIndex3 = cursor.getColumnIndex(UrlParamsAndKeys.originKey);
        int columnIndex4 = cursor.getColumnIndex(UrlParamsAndKeys.destinationKey);
        List listM123516c = C41062e.m123516c();
        while (cursor.moveToNext()) {
            int i14 = cursor.getInt(columnIndex);
            int i15 = cursor.getInt(columnIndex2);
            String string = cursor.getString(columnIndex3);
            Intrinsics.checkNotNullExpressionValue(string, "cursor.getString(fromColumnIndex)");
            String string2 = cursor.getString(columnIndex4);
            Intrinsics.checkNotNullExpressionValue(string2, "cursor.getString(toColumnIndex)");
            listM123516c.add(new C77329e.d(i14, i15, string, string2));
        }
        return CollectionsKt.m123328e1(C41062e.m123514a(listM123516c));
    }

    /* renamed from: c */
    public static final Set<C77329e.c> m242651c(InterfaceC84911g interfaceC84911g, String str) {
        Cursor cursorMo22677M0 = interfaceC84911g.mo22677M0("PRAGMA foreign_key_list(`" + str + "`)");
        try {
            int columnIndex = cursorMo22677M0.getColumnIndex("id");
            int columnIndex2 = cursorMo22677M0.getColumnIndex("seq");
            int columnIndex3 = cursorMo22677M0.getColumnIndex("table");
            int columnIndex4 = cursorMo22677M0.getColumnIndex("on_delete");
            int columnIndex5 = cursorMo22677M0.getColumnIndex("on_update");
            List<C77329e.d> listM242650b = m242650b(cursorMo22677M0);
            cursorMo22677M0.moveToPosition(-1);
            Set setM123626b = C41080w.m123626b();
            while (cursorMo22677M0.moveToNext()) {
                if (cursorMo22677M0.getInt(columnIndex2) == 0) {
                    int i14 = cursorMo22677M0.getInt(columnIndex);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList<C77329e.d> arrayList3 = new ArrayList();
                    for (Object obj : listM242650b) {
                        if (((C77329e.d) obj).getId() == i14) {
                            arrayList3.add(obj);
                        }
                    }
                    for (C77329e.d dVar : arrayList3) {
                        arrayList.add(dVar.getFrom());
                        arrayList2.add(dVar.getTo());
                    }
                    String string = cursorMo22677M0.getString(columnIndex3);
                    Intrinsics.checkNotNullExpressionValue(string, "cursor.getString(tableColumnIndex)");
                    String string2 = cursorMo22677M0.getString(columnIndex4);
                    Intrinsics.checkNotNullExpressionValue(string2, "cursor.getString(onDeleteColumnIndex)");
                    String string3 = cursorMo22677M0.getString(columnIndex5);
                    Intrinsics.checkNotNullExpressionValue(string3, "cursor.getString(onUpdateColumnIndex)");
                    setM123626b.add(new C77329e.c(string, string2, string3, arrayList, arrayList2));
                }
            }
            Set<C77329e.c> setM123625a = C41080w.m123625a(setM123626b);
            CloseableKt.m123703a(cursorMo22677M0, null);
            return setM123625a;
        } finally {
        }
    }

    /* renamed from: d */
    public static final C77329e.e m242652d(InterfaceC84911g interfaceC84911g, String str, boolean z14) {
        Cursor cursorMo22677M0 = interfaceC84911g.mo22677M0("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int columnIndex = cursorMo22677M0.getColumnIndex("seqno");
            int columnIndex2 = cursorMo22677M0.getColumnIndex("cid");
            int columnIndex3 = cursorMo22677M0.getColumnIndex("name");
            int columnIndex4 = cursorMo22677M0.getColumnIndex("desc");
            if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1 && columnIndex4 != -1) {
                TreeMap treeMap = new TreeMap();
                TreeMap treeMap2 = new TreeMap();
                while (cursorMo22677M0.moveToNext()) {
                    if (cursorMo22677M0.getInt(columnIndex2) >= 0) {
                        int i14 = cursorMo22677M0.getInt(columnIndex);
                        String columnName = cursorMo22677M0.getString(columnIndex3);
                        String str2 = cursorMo22677M0.getInt(columnIndex4) > 0 ? "DESC" : "ASC";
                        Integer numValueOf = Integer.valueOf(i14);
                        Intrinsics.checkNotNullExpressionValue(columnName, "columnName");
                        treeMap.put(numValueOf, columnName);
                        treeMap2.put(Integer.valueOf(i14), str2);
                    }
                }
                Collection collectionValues = treeMap.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "columnsMap.values");
                List listQ1 = CollectionsKt.m123352q1(collectionValues);
                Collection collectionValues2 = treeMap2.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues2, "ordersMap.values");
                C77329e.e eVar = new C77329e.e(str, z14, listQ1, CollectionsKt.m123352q1(collectionValues2));
                CloseableKt.m123703a(cursorMo22677M0, null);
                return eVar;
            }
            CloseableKt.m123703a(cursorMo22677M0, null);
            return null;
        } finally {
        }
    }

    /* renamed from: e */
    public static final Set<C77329e.e> m242653e(InterfaceC84911g interfaceC84911g, String str) {
        Cursor cursorMo22677M0 = interfaceC84911g.mo22677M0("PRAGMA index_list(`" + str + "`)");
        try {
            int columnIndex = cursorMo22677M0.getColumnIndex("name");
            int columnIndex2 = cursorMo22677M0.getColumnIndex("origin");
            int columnIndex3 = cursorMo22677M0.getColumnIndex("unique");
            if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1) {
                Set setM123626b = C41080w.m123626b();
                while (cursorMo22677M0.moveToNext()) {
                    if (Intrinsics.m123810e(PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, cursorMo22677M0.getString(columnIndex2))) {
                        String name = cursorMo22677M0.getString(columnIndex);
                        boolean z14 = true;
                        if (cursorMo22677M0.getInt(columnIndex3) != 1) {
                            z14 = false;
                        }
                        Intrinsics.checkNotNullExpressionValue(name, "name");
                        C77329e.e eVarM242652d = m242652d(interfaceC84911g, name, z14);
                        if (eVarM242652d == null) {
                            CloseableKt.m123703a(cursorMo22677M0, null);
                            return null;
                        }
                        setM123626b.add(eVarM242652d);
                    }
                }
                Set<C77329e.e> setM123625a = C41080w.m123625a(setM123626b);
                CloseableKt.m123703a(cursorMo22677M0, null);
                return setM123625a;
            }
            CloseableKt.m123703a(cursorMo22677M0, null);
            return null;
        } finally {
        }
    }

    @NotNull
    /* renamed from: f */
    public static final C77329e m242654f(@NotNull InterfaceC84911g database, @NotNull String tableName) {
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(tableName, "tableName");
        return new C77329e(tableName, m242649a(database, tableName), m242651c(database, tableName), m242653e(database, tableName));
    }
}
