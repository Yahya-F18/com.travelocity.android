package p762y2;

import android.content.Context;
import android.util.Log;
import android.util.Xml;
import androidx.constraintlayout.widget.C3712a;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: KeyFrames.java */
/* renamed from: y2.g */
/* loaded from: classes.dex */
public class C84674g {

    /* renamed from: b */
    public static HashMap<String, Constructor<? extends AbstractC84671d>> f348694b;

    /* renamed from: a */
    public HashMap<Integer, ArrayList<AbstractC84671d>> f348695a = new HashMap<>();

    static {
        HashMap<String, Constructor<? extends AbstractC84671d>> map = new HashMap<>();
        f348694b = map;
        try {
            map.put("KeyAttribute", C84672e.class.getConstructor(null));
            f348694b.put("KeyPosition", C84675h.class.getConstructor(null));
            f348694b.put("KeyCycle", C84673f.class.getConstructor(null));
            f348694b.put("KeyTimeCycle", C84677j.class.getConstructor(null));
            f348694b.put("KeyTrigger", C84678k.class.getConstructor(null));
        } catch (NoSuchMethodException e14) {
            Log.e("KeyFrames", "unable to load", e14);
        }
    }

    public C84674g() {
    }

    /* renamed from: a */
    public void m266551a(C84680m c84680m) {
        ArrayList<AbstractC84671d> arrayList = this.f348695a.get(-1);
        if (arrayList != null) {
            c84680m.m266616a(arrayList);
        }
    }

    /* renamed from: b */
    public void m266552b(AbstractC84671d abstractC84671d) {
        if (!this.f348695a.containsKey(Integer.valueOf(abstractC84671d.f348651b))) {
            this.f348695a.put(Integer.valueOf(abstractC84671d.f348651b), new ArrayList<>());
        }
        ArrayList<AbstractC84671d> arrayList = this.f348695a.get(Integer.valueOf(abstractC84671d.f348651b));
        if (arrayList != null) {
            arrayList.add(abstractC84671d);
        }
    }

    /* renamed from: c */
    public ArrayList<AbstractC84671d> m266553c(int i14) {
        return this.f348695a.get(Integer.valueOf(i14));
    }

    public C84674g(Context context, XmlPullParser xmlPullParser) throws XmlPullParserException, IllegalAccessException, InstantiationException, IOException, IllegalArgumentException, InvocationTargetException {
        Exception e14;
        AbstractC84671d abstractC84671dNewInstance;
        Constructor<? extends AbstractC84671d> constructor;
        HashMap<String, C3712a> map;
        HashMap<String, C3712a> map2;
        try {
            int eventType = xmlPullParser.getEventType();
            AbstractC84671d abstractC84671d = null;
            while (eventType != 1) {
                if (eventType != 2) {
                    if (eventType == 3 && "KeyFrameSet".equals(xmlPullParser.getName())) {
                        return;
                    }
                } else {
                    String name = xmlPullParser.getName();
                    if (f348694b.containsKey(name)) {
                        try {
                            constructor = f348694b.get(name);
                        } catch (Exception e15) {
                            AbstractC84671d abstractC84671d2 = abstractC84671d;
                            e14 = e15;
                            abstractC84671dNewInstance = abstractC84671d2;
                        }
                        if (constructor != null) {
                            abstractC84671dNewInstance = constructor.newInstance(null);
                            try {
                                abstractC84671dNewInstance.mo266474e(context, Xml.asAttributeSet(xmlPullParser));
                                m266552b(abstractC84671dNewInstance);
                            } catch (Exception e16) {
                                e14 = e16;
                                Log.e("KeyFrames", "unable to create ", e14);
                                abstractC84671d = abstractC84671dNewInstance;
                                eventType = xmlPullParser.next();
                            }
                            abstractC84671d = abstractC84671dNewInstance;
                        } else {
                            throw new NullPointerException("Keymaker for " + name + " not found");
                        }
                    } else if (name.equalsIgnoreCase("CustomAttribute")) {
                        if (abstractC84671d != null && (map2 = abstractC84671d.f348654e) != null) {
                            C3712a.m16043h(context, xmlPullParser, map2);
                        }
                    } else if (name.equalsIgnoreCase("CustomMethod") && abstractC84671d != null && (map = abstractC84671d.f348654e) != null) {
                        C3712a.m16043h(context, xmlPullParser, map);
                    }
                }
                eventType = xmlPullParser.next();
            }
        } catch (IOException e17) {
            e17.printStackTrace();
        } catch (XmlPullParserException e18) {
            e18.printStackTrace();
        }
    }
}
