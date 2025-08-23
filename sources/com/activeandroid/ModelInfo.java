package com.activeandroid;

import android.content.Context;
import com.activeandroid.serializer.CalendarSerializer;
import com.activeandroid.serializer.FileSerializer;
import com.activeandroid.serializer.SqlDateSerializer;
import com.activeandroid.serializer.TypeSerializer;
import com.activeandroid.serializer.UtilDateSerializer;
import com.activeandroid.util.Log;
import com.activeandroid.util.ReflectionUtils;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import dalvik.system.DexFile;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.sql.Date;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes12.dex */
final class ModelInfo {
    private Map<Class<? extends Model>, TableInfo> mTableInfos = new HashMap();
    private Map<Class<?>, TypeSerializer> mTypeSerializers = new HashMap<Class<?>, TypeSerializer>() { // from class: com.activeandroid.ModelInfo.1
        {
            put(Calendar.class, new CalendarSerializer());
            put(Date.class, new SqlDateSerializer());
            put(java.util.Date.class, new UtilDateSerializer());
            put(File.class, new FileSerializer());
        }
    };

    public ModelInfo(Configuration configuration) throws ClassNotFoundException {
        if (!loadModelFromMetaData(configuration)) {
            try {
                scanForModel(configuration.getContext());
            } catch (IOException e14) {
                Log.m34671e("Couldn't open source path.", e14);
            }
        }
        Log.m34672i("ModelInfo loaded.");
    }

    private boolean loadModelFromMetaData(Configuration configuration) throws IllegalAccessException, InstantiationException {
        if (!configuration.isValid()) {
            return false;
        }
        List<Class<? extends Model>> modelClasses = configuration.getModelClasses();
        if (modelClasses != null) {
            for (Class<? extends Model> cls : modelClasses) {
                this.mTableInfos.put(cls, new TableInfo(cls));
            }
        }
        List<Class<? extends TypeSerializer>> typeSerializers = configuration.getTypeSerializers();
        if (typeSerializers == null) {
            return true;
        }
        Iterator<Class<? extends TypeSerializer>> it = typeSerializers.iterator();
        while (it.hasNext()) {
            try {
                TypeSerializer typeSerializerNewInstance = it.next().newInstance();
                this.mTypeSerializers.put(typeSerializerNewInstance.getDeserializedType(), typeSerializerNewInstance);
            } catch (IllegalAccessException e14) {
                Log.m34671e("IllegalAccessException", e14);
            } catch (InstantiationException e15) {
                Log.m34671e("Couldn't instantiate TypeSerializer.", e15);
            }
        }
        return true;
    }

    private void scanForModel(Context context) throws ClassNotFoundException, IOException {
        String packageName = context.getPackageName();
        String str = context.getApplicationInfo().sourceDir;
        ArrayList arrayList = new ArrayList();
        if (str == null || new File(str).isDirectory()) {
            Enumeration<URL> resources = Thread.currentThread().getContextClassLoader().getResources("");
            while (resources.hasMoreElements()) {
                String file = resources.nextElement().getFile();
                if (file.contains("bin") || file.contains("classes")) {
                    arrayList.add(file);
                }
            }
        } else {
            Enumeration<String> enumerationEntries = new DexFile(str).entries();
            while (enumerationEntries.hasMoreElements()) {
                arrayList.add(enumerationEntries.nextElement());
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            scanForModelClasses(new File((String) it.next()), packageName, context.getClassLoader());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void scanForModelClasses(File file, String str, ClassLoader classLoader) throws ClassNotFoundException {
        String strReplace;
        int iLastIndexOf;
        if (file.isDirectory()) {
            for (File file2 : file.listFiles()) {
                scanForModelClasses(file2, str, classLoader);
            }
            return;
        }
        String name = file.getName();
        if (!file.getPath().equals(name)) {
            String path = file.getPath();
            if (!path.endsWith(".class") || (iLastIndexOf = (strReplace = path.substring(0, path.length() - 6).replace(System.getProperty("file.separator"), TypeaheadConstants.DOT_VALUE)).lastIndexOf(str)) < 0) {
                return;
            } else {
                name = strReplace.substring(iLastIndexOf);
            }
        }
        try {
            Class<?> cls = Class.forName(name, false, classLoader);
            if (ReflectionUtils.isModel(cls)) {
                this.mTableInfos.put(cls, new TableInfo(cls));
            } else if (ReflectionUtils.isTypeSerializer(cls)) {
                TypeSerializer typeSerializer = (TypeSerializer) cls.newInstance();
                this.mTypeSerializers.put(typeSerializer.getDeserializedType(), typeSerializer);
            }
        } catch (ClassNotFoundException e14) {
            Log.m34671e("Couldn't create class.", e14);
        } catch (IllegalAccessException e15) {
            Log.m34671e("IllegalAccessException", e15);
        } catch (InstantiationException e16) {
            Log.m34671e("Couldn't instantiate TypeSerializer.", e16);
        }
    }

    public TableInfo getTableInfo(Class<? extends Model> cls) {
        return this.mTableInfos.get(cls);
    }

    public Collection<TableInfo> getTableInfos() {
        return this.mTableInfos.values();
    }

    public TypeSerializer getTypeSerializer(Class<?> cls) {
        return this.mTypeSerializers.get(cls);
    }
}
