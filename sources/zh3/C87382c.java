package zh3;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import ci3.C8256f;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import io.ably.lib.util.AgentHeaderCreator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import ti3.C72602a;

/* compiled from: MetadataMatcher.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\tJ+\u0010\u000e\u001a\u00020\r2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00072\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\t¨\u0006\u0018"}, m122960d2 = {"Lzh3/c;", "", "<init>", "()V", "Landroid/view/View;", "view", "", "", "b", "(Landroid/view/View;)Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "indicators", C20312i.a.f69511n, "", "e", "(Ljava/util/List;Ljava/util/List;)Z", TextNodeElement.JSON_PROPERTY_TEXT, "rule", PhoneLaunchActivity.TAG, "(Ljava/lang/String;Ljava/lang/String;)Z", "indicator", "d", "(Ljava/lang/String;Ljava/util/List;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: zh3.c */
/* loaded from: classes7.dex */
public final class C87382c {

    /* renamed from: a */
    @NotNull
    public static final C87382c f361795a = new C87382c();

    @JvmStatic
    @NotNull
    /* renamed from: a */
    public static final List<String> m274452a(@NotNull View view) {
        if (C72602a.m228783d(C87382c.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(view, "view");
            ArrayList arrayList = new ArrayList();
            ViewGroup viewGroupM33756j = C8256f.m33756j(view);
            if (viewGroupM33756j != null) {
                for (View view2 : C8256f.m33750b(viewGroupM33756j)) {
                    if (view != view2) {
                        arrayList.addAll(f361795a.m274456c(view2));
                    }
                }
            }
            return arrayList;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C87382c.class);
            return null;
        }
    }

    @JvmStatic
    @NotNull
    /* renamed from: b */
    public static final List<String> m274453b(@NotNull View view) {
        if (C72602a.m228783d(C87382c.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(view, "view");
            ArrayList<String> arrayList = new ArrayList();
            arrayList.add(C8256f.m33755i(view));
            Object tag = view.getTag();
            if (tag != null) {
                arrayList.add(tag.toString());
            }
            CharSequence contentDescription = view.getContentDescription();
            if (contentDescription != null) {
                arrayList.add(contentDescription.toString());
            }
            try {
                if (view.getId() != -1) {
                    String resourceName = view.getResources().getResourceName(view.getId());
                    Intrinsics.checkNotNullExpressionValue(resourceName, "resourceName");
                    Object[] array = new Regex(AgentHeaderCreator.AGENT_DIVIDER).m130255j(resourceName, 0).toArray(new String[0]);
                    if (array == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                    }
                    String[] strArr = (String[]) array;
                    if (strArr.length == 2) {
                        arrayList.add(strArr[1]);
                    }
                }
            } catch (Resources.NotFoundException unused) {
            }
            ArrayList arrayList2 = new ArrayList();
            for (String str : arrayList) {
                if (str.length() > 0 && str.length() <= 100) {
                    String lowerCase = str.toLowerCase();
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase()");
                    arrayList2.add(lowerCase);
                }
            }
            return arrayList2;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C87382c.class);
            return null;
        }
    }

    @JvmStatic
    /* renamed from: e */
    public static final boolean m274454e(@NotNull List<String> indicators, @NotNull List<String> keys) {
        if (C72602a.m228783d(C87382c.class)) {
            return false;
        }
        try {
            Intrinsics.checkNotNullParameter(indicators, "indicators");
            Intrinsics.checkNotNullParameter(keys, "keys");
            Iterator<String> it = indicators.iterator();
            while (it.hasNext()) {
                if (f361795a.m274457d(it.next(), keys)) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C87382c.class);
            return false;
        }
    }

    @JvmStatic
    /* renamed from: f */
    public static final boolean m274455f(@NotNull String text, @NotNull String rule) {
        if (C72602a.m228783d(C87382c.class)) {
            return false;
        }
        try {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(rule, "rule");
            return new Regex(rule).m130253h(text);
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C87382c.class);
            return false;
        }
    }

    /* renamed from: c */
    public final List<String> m274456c(View view) {
        if (C72602a.m228783d(this)) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            if (view instanceof EditText) {
                return arrayList;
            }
            if (view instanceof TextView) {
                String string = ((TextView) view).getText().toString();
                if (string.length() > 0 && string.length() < 100) {
                    String lowerCase = string.toLowerCase();
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase()");
                    arrayList.add(lowerCase);
                    return arrayList;
                }
            } else {
                Iterator<View> it = C8256f.m33750b(view).iterator();
                while (it.hasNext()) {
                    arrayList.addAll(m274456c(it.next()));
                }
            }
            return arrayList;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return null;
        }
    }

    /* renamed from: d */
    public final boolean m274457d(String indicator, List<String> keys) {
        if (C72602a.m228783d(this)) {
            return false;
        }
        try {
            Iterator<String> it = keys.iterator();
            while (it.hasNext()) {
                if (StringsKt.m130301U(indicator, it.next(), false, 2, null)) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return false;
        }
    }
}
