package androidx.core.app;

import android.os.Bundle;
import androidx.core.app.C3743m;
import androidx.core.graphics.drawable.IconCompat;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* compiled from: NotificationCompatJellybean.java */
/* renamed from: androidx.core.app.p */
/* loaded from: classes.dex */
public class C3746p {

    /* renamed from: a */
    public static final Object f21150a = new Object();

    /* renamed from: b */
    public static final Object f21151b = new Object();

    /* renamed from: a */
    public static Bundle m16415a(C3743m.a aVar) {
        Bundle bundle = new Bundle();
        IconCompat iconCompatM16287d = aVar.m16287d();
        bundle.putInt(IconElement.JSON_PROPERTY_ICON, iconCompatM16287d != null ? iconCompatM16287d.m16517k() : 0);
        bundle.putCharSequence("title", aVar.m16291h());
        bundle.putParcelable("actionIntent", aVar.m16284a());
        Bundle bundle2 = aVar.m16286c() != null ? new Bundle(aVar.m16286c()) : new Bundle();
        bundle2.putBoolean("android.support.allowGeneratedReplies", aVar.m16285b());
        bundle.putBundle("extras", bundle2);
        bundle.putParcelableArray("remoteInputs", m16417c(aVar.m16288e()));
        bundle.putBoolean("showsUserInterface", aVar.m16290g());
        bundle.putInt("semanticAction", aVar.m16289f());
        return bundle;
    }

    /* renamed from: b */
    public static Bundle m16416b(C3753w c3753w) {
        Bundle bundle = new Bundle();
        bundle.putString("resultKey", c3753w.m16465i());
        bundle.putCharSequence(PillElement.JSON_PROPERTY_LABEL, c3753w.m16464h());
        bundle.putCharSequenceArray("choices", c3753w.m16461e());
        bundle.putBoolean("allowFreeFormInput", c3753w.m16459c());
        bundle.putBundle("extras", c3753w.m16463g());
        Set<String> setM16460d = c3753w.m16460d();
        if (setM16460d != null && !setM16460d.isEmpty()) {
            ArrayList<String> arrayList = new ArrayList<>(setM16460d.size());
            Iterator<String> it = setM16460d.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
            bundle.putStringArrayList("allowedDataTypes", arrayList);
        }
        return bundle;
    }

    /* renamed from: c */
    public static Bundle[] m16417c(C3753w[] c3753wArr) {
        if (c3753wArr == null) {
            return null;
        }
        Bundle[] bundleArr = new Bundle[c3753wArr.length];
        for (int i14 = 0; i14 < c3753wArr.length; i14++) {
            bundleArr[i14] = m16416b(c3753wArr[i14]);
        }
        return bundleArr;
    }
}
