package com.activeandroid.content;

import android.content.ContentValues;
import android.content.UriMatcher;
import android.database.Cursor;
import android.net.Uri;
import android.util.SparseArray;
import com.activeandroid.ActiveAndroid;
import com.activeandroid.Cache;
import com.activeandroid.Configuration;
import com.activeandroid.Model;
import com.activeandroid.TableInfo;
import com.expediagroup.p150ui.platform.mojo.protocol.model.StackElement;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import io.ably.lib.util.AgentHeaderCreator;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public class ContentProvider extends android.content.ContentProvider {
    private static String sAuthority;
    private static final UriMatcher URI_MATCHER = new UriMatcher(-1);
    private static final SparseArray<Class<? extends Model>> TYPE_CODES = new SparseArray<>();
    private static SparseArray<String> sMimeTypeCache = new SparseArray<>();

    public static Uri createUri(Class<? extends Model> cls, Long l14) {
        StringBuilder sb4 = new StringBuilder();
        sb4.append("content://");
        sb4.append(sAuthority);
        sb4.append(AgentHeaderCreator.AGENT_DIVIDER);
        sb4.append(Cache.getTableName(cls).toLowerCase());
        if (l14 != null) {
            sb4.append(AgentHeaderCreator.AGENT_DIVIDER);
            sb4.append(l14.toString());
        }
        return Uri.parse(sb4.toString());
    }

    private Class<? extends Model> getModelType(Uri uri) {
        int iMatch = URI_MATCHER.match(uri);
        if (iMatch != -1) {
            return TYPE_CODES.get(iMatch);
        }
        return null;
    }

    private void notifyChange(Uri uri) {
        getContext().getContentResolver().notifyChange(uri, null);
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        int iDelete = Cache.openDatabase().delete(Cache.getTableName(getModelType(uri)), str, strArr);
        notifyChange(uri);
        return iDelete;
    }

    public String getAuthority() {
        return getContext().getPackageName();
    }

    public Configuration getConfiguration() {
        return new Configuration.Builder(getContext()).create();
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        int iMatch = URI_MATCHER.match(uri);
        String str = sMimeTypeCache.get(iMatch);
        if (str != null) {
            return str;
        }
        Class<? extends Model> modelType = getModelType(uri);
        boolean z14 = iMatch % 2 == 0;
        StringBuilder sb4 = new StringBuilder();
        sb4.append("vnd");
        sb4.append(TypeaheadConstants.DOT_VALUE);
        sb4.append(sAuthority);
        sb4.append(TypeaheadConstants.DOT_VALUE);
        sb4.append(z14 ? "item" : StackElement.JSON_PROPERTY_DIR);
        sb4.append(AgentHeaderCreator.AGENT_DIVIDER);
        sb4.append("vnd");
        sb4.append(TypeaheadConstants.DOT_VALUE);
        sb4.append(sAuthority);
        sb4.append(TypeaheadConstants.DOT_VALUE);
        sb4.append(Cache.getTableName(modelType));
        sMimeTypeCache.append(iMatch, sb4.toString());
        return sb4.toString();
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        Class<? extends Model> modelType = getModelType(uri);
        long jInsert = Cache.openDatabase().insert(Cache.getTableName(modelType), null, contentValues);
        Long lValueOf = Long.valueOf(jInsert);
        if (jInsert <= 0) {
            return null;
        }
        Uri uriCreateUri = createUri(modelType, lValueOf);
        notifyChange(uriCreateUri);
        return uriCreateUri;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        ActiveAndroid.initialize(getConfiguration());
        sAuthority = getAuthority();
        ArrayList arrayList = new ArrayList(Cache.getTableInfos());
        int size = arrayList.size();
        for (int i14 = 0; i14 < size; i14++) {
            TableInfo tableInfo = (TableInfo) arrayList.get(i14);
            int i15 = i14 * 2;
            int i16 = i15 + 1;
            int i17 = i15 + 2;
            UriMatcher uriMatcher = URI_MATCHER;
            uriMatcher.addURI(sAuthority, tableInfo.getTableName().toLowerCase(), i16);
            SparseArray<Class<? extends Model>> sparseArray = TYPE_CODES;
            sparseArray.put(i16, tableInfo.getType());
            uriMatcher.addURI(sAuthority, tableInfo.getTableName().toLowerCase() + "/#", i17);
            sparseArray.put(i17, tableInfo.getType());
        }
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        Cursor cursorQuery = Cache.openDatabase().query(Cache.getTableName(getModelType(uri)), strArr, str, strArr2, null, null, str2);
        cursorQuery.setNotificationUri(getContext().getContentResolver(), uri);
        return cursorQuery;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        int iUpdate = Cache.openDatabase().update(Cache.getTableName(getModelType(uri)), contentValues, str, strArr);
        notifyChange(uri);
        return iUpdate;
    }
}
