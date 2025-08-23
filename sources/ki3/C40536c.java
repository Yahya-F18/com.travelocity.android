package ki3;

import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TimePicker;
import ci3.C8256f;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ti3.C72602a;

/* compiled from: SuggestedEventViewHierarchy.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u000e2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0010R\"\u0010\u0018\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u00160\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Lki3/c;", "", "<init>", "()V", "Landroid/view/View;", "view", "clickedView", "Lorg/json/JSONObject;", "b", "(Landroid/view/View;Landroid/view/View;)Lorg/json/JSONObject;", TypeaheadConstants.RESPONSE_FORMAT, "", "e", "(Landroid/view/View;Lorg/json/JSONObject;)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/view/View;)Ljava/util/List;", "hostView", "", "d", "(Landroid/view/View;)Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/Class;", "Ljava/util/List;", "blacklistedViews", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: ki3.c */
/* loaded from: classes7.dex */
public final class C40536c {

    /* renamed from: a */
    @NotNull
    public static final C40536c f157804a = new C40536c();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<Class<? extends View>> blacklistedViews = C41063f.m123530q(Switch.class, Spinner.class, DatePicker.class, TimePicker.class, RadioGroup.class, RatingBar.class, EditText.class, AdapterView.class);

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0033, code lost:
    
        if (r5.isClickable() == false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0035, code lost:
    
        r1.add(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0038, code lost:
    
        r5 = ci3.C8256f.m33750b(r5).iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0044, code lost:
    
        if (r5.hasNext() == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0046, code lost:
    
        r1.addAll(m121761a(r5.next()));
     */
    @kotlin.jvm.JvmStatic
    @org.jetbrains.annotations.NotNull
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.List<android.view.View> m121761a(@org.jetbrains.annotations.NotNull android.view.View r5) {
        /*
            java.lang.Class<ki3.c> r0 = ki3.C40536c.class
            boolean r1 = ti3.C72602a.m228783d(r0)
            r2 = 0
            if (r1 == 0) goto La
            return r2
        La:
            java.lang.String r1 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r1)     // Catch: java.lang.Throwable -> L2d
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L2d
            r1.<init>()     // Catch: java.lang.Throwable -> L2d
            java.util.List<java.lang.Class<? extends android.view.View>> r3 = ki3.C40536c.blacklistedViews     // Catch: java.lang.Throwable -> L2d
            java.util.Iterator r3 = r3.iterator()     // Catch: java.lang.Throwable -> L2d
        L1a:
            boolean r4 = r3.hasNext()     // Catch: java.lang.Throwable -> L2d
            if (r4 == 0) goto L2f
            java.lang.Object r4 = r3.next()     // Catch: java.lang.Throwable -> L2d
            java.lang.Class r4 = (java.lang.Class) r4     // Catch: java.lang.Throwable -> L2d
            boolean r4 = r4.isInstance(r5)     // Catch: java.lang.Throwable -> L2d
            if (r4 == 0) goto L1a
            goto L56
        L2d:
            r5 = move-exception
            goto L57
        L2f:
            boolean r3 = r5.isClickable()     // Catch: java.lang.Throwable -> L2d
            if (r3 == 0) goto L38
            r1.add(r5)     // Catch: java.lang.Throwable -> L2d
        L38:
            java.util.List r5 = ci3.C8256f.m33750b(r5)     // Catch: java.lang.Throwable -> L2d
            java.util.Iterator r5 = r5.iterator()     // Catch: java.lang.Throwable -> L2d
        L40:
            boolean r3 = r5.hasNext()     // Catch: java.lang.Throwable -> L2d
            if (r3 == 0) goto L56
            java.lang.Object r3 = r5.next()     // Catch: java.lang.Throwable -> L2d
            android.view.View r3 = (android.view.View) r3     // Catch: java.lang.Throwable -> L2d
            java.util.List r3 = m121761a(r3)     // Catch: java.lang.Throwable -> L2d
            java.util.Collection r3 = (java.util.Collection) r3     // Catch: java.lang.Throwable -> L2d
            r1.addAll(r3)     // Catch: java.lang.Throwable -> L2d
            goto L40
        L56:
            return r1
        L57:
            ti3.C72602a.m228781b(r5, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: ki3.C40536c.m121761a(android.view.View):java.util.List");
    }

    @JvmStatic
    @NotNull
    /* renamed from: b */
    public static final JSONObject m121762b(@NotNull View view, @NotNull View clickedView) {
        if (C72602a.m228783d(C40536c.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(clickedView, "clickedView");
            JSONObject jSONObject = new JSONObject();
            if (view == clickedView) {
                try {
                    jSONObject.put("is_interacted", true);
                } catch (JSONException unused) {
                }
            }
            m121764e(view, jSONObject);
            JSONArray jSONArray = new JSONArray();
            Iterator<View> it = C8256f.m33750b(view).iterator();
            while (it.hasNext()) {
                jSONArray.put(m121762b(it.next(), clickedView));
            }
            jSONObject.put("childviews", jSONArray);
            return jSONObject;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C40536c.class);
            return null;
        }
    }

    @JvmStatic
    @NotNull
    /* renamed from: d */
    public static final String m121763d(@NotNull View hostView) {
        if (C72602a.m228783d(C40536c.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(hostView, "hostView");
            String strM33757k = C8256f.m33757k(hostView);
            if (strM33757k.length() > 0) {
                return strM33757k;
            }
            String strJoin = TextUtils.join(" ", f157804a.m121765c(hostView));
            Intrinsics.checkNotNullExpressionValue(strJoin, "join(\" \", childrenText)");
            return strJoin;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C40536c.class);
            return null;
        }
    }

    @JvmStatic
    /* renamed from: e */
    public static final void m121764e(@NotNull View view, @NotNull JSONObject json) {
        if (C72602a.m228783d(C40536c.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(json, "json");
            try {
                String strM33757k = C8256f.m33757k(view);
                String strM33755i = C8256f.m33755i(view);
                json.put("classname", view.getClass().getSimpleName());
                json.put("classtypebitmask", C8256f.m33751c(view));
                if (strM33757k.length() > 0) {
                    json.put(TextNodeElement.JSON_PROPERTY_TEXT, strM33757k);
                }
                if (strM33755i.length() > 0) {
                    json.put("hint", strM33755i);
                }
                if (view instanceof EditText) {
                    json.put("inputtype", ((EditText) view).getInputType());
                }
            } catch (JSONException unused) {
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C40536c.class);
        }
    }

    /* renamed from: c */
    public final List<String> m121765c(View view) {
        if (C72602a.m228783d(this)) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            for (View view2 : C8256f.m33750b(view)) {
                String strM33757k = C8256f.m33757k(view2);
                if (strM33757k.length() > 0) {
                    arrayList.add(strM33757k);
                }
                arrayList.addAll(m121765c(view2));
            }
            return arrayList;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return null;
        }
    }
}
