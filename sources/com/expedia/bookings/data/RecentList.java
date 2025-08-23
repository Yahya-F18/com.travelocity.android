package com.expedia.bookings.data;

import android.content.Context;
import com.expedia.bookings.androidcommon.utils.IoUtils;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.bookings.platformfeatures.json.JSONUtils;
import com.expedia.bookings.platformfeatures.json.JSONable;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class RecentList<E extends JSONable> {
    private Class<E> mClass;
    private List<E> mList;
    private int mMaxItems;

    public RecentList(Class<E> cls) {
        this.mClass = cls;
        this.mList = new ArrayList(5);
        this.mMaxItems = 5;
    }

    public void addItem(E e14) {
        int i14 = 0;
        while (true) {
            if (i14 >= this.mList.size()) {
                i14 = -1;
                break;
            } else if (e14.equals(this.mList.get(i14))) {
                break;
            } else {
                i14++;
            }
        }
        if (i14 != -1) {
            this.mList.remove(i14);
        }
        this.mList.add(0, e14);
        if (this.mList.size() > this.mMaxItems) {
            this.mList.remove(r4.size() - 1);
        }
    }

    public void clear() {
        this.mList.clear();
    }

    public List<E> getList() {
        return this.mList;
    }

    public boolean isEmpty() {
        return this.mList.size() == 0;
    }

    public void loadList(Context context, String str, boolean z14) {
        this.mList.clear();
        File fileStreamPath = context.getFileStreamPath(str);
        if (!fileStreamPath.exists() || !fileStreamPath.canRead()) {
            Log.m40559i("Could not find usable search list file at " + str + ", creating new one.");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(IoUtils.readStringFromFile(str, context));
            if (!z14) {
                this.mMaxItems = jSONObject.optInt("maxItems");
            }
            List<E> jSONableList = JSONUtils.getJSONableList(jSONObject, "list", this.mClass);
            this.mList = jSONableList;
            int size = jSONableList.size();
            int i14 = this.mMaxItems;
            if (size > i14) {
                this.mList = this.mList.subList(0, i14);
            }
        } catch (Exception e14) {
            Log.m40555e("Could not save recent search list: " + e14);
        }
    }

    public void saveList(Context context, String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("maxItems", Integer.valueOf(this.mMaxItems));
            com.expedia.bookings.androidcommon.json.JSONUtils.putJSONableList(jSONObject, "list", this.mList);
            IoUtils.writeStringToFile(str, jSONObject.toString(), context);
        } catch (Exception e14) {
            Log.m40555e("Could not save recent search list: " + e14);
        }
    }

    public void setMaxItems(int i14) {
        this.mMaxItems = i14;
    }

    public RecentList(Class<E> cls, Context context, String str, int i14) {
        this(cls);
        this.mMaxItems = i14;
        loadList(context, str, true);
    }
}
