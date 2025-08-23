package xz1;

import android.content.Context;
import android.content.SharedPreferences;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import xz1.AbstractC84418b;

/* compiled from: GenericDismissibleCardPrefsHelper.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u00112\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lxz1/a;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lxz1/b;", ModuleResponse.JSON_PROPERTY_ELEMENT, "", "tripId", "", "b", "(Lxz1/b;Ljava/lang/String;)Z", "value", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lxz1/b;Ljava/lang/String;Ljava/lang/String;)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Ljava/util/List;", "Landroid/content/SharedPreferences;", "Landroid/content/SharedPreferences;", "sharedPrefs", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xz1.a */
/* loaded from: classes19.dex */
public final class C84417a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final SharedPreferences sharedPrefs;

    public C84417a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("generic_dismissible_card_shared_pref", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this.sharedPrefs = sharedPreferences;
    }

    @NotNull
    /* renamed from: a */
    public final List<String> m265618a(String tripId) {
        ArrayList arrayList = new ArrayList();
        String strM265621a = AbstractC84418b.c.f347870c.m265621a(tripId);
        String string = strM265621a != null ? this.sharedPrefs.getString(strM265621a, null) : null;
        if (string != null) {
            arrayList.add("demand-surge-card");
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long lQ = StringsKt.m130275q(string);
            if (lQ != null && jCurrentTimeMillis > lQ.longValue()) {
                this.sharedPrefs.edit().remove(strM265621a).apply();
            }
        }
        String strM265621a2 = AbstractC84418b.a.f347869c.m265621a(tripId);
        if ((strM265621a2 != null ? this.sharedPrefs.getString(strM265621a2, null) : null) != null) {
            arrayList.add("bundle-and-save-card");
        }
        return arrayList;
    }

    /* renamed from: b */
    public final boolean m265619b(@NotNull AbstractC84418b element, String tripId) {
        Intrinsics.checkNotNullParameter(element, "element");
        String strM265621a = element.m265621a(tripId);
        if (strM265621a == null) {
            return false;
        }
        return this.sharedPrefs.contains(strM265621a);
    }

    /* renamed from: c */
    public final void m265620c(@NotNull AbstractC84418b element, String tripId, @NotNull String value) {
        Intrinsics.checkNotNullParameter(element, "element");
        Intrinsics.checkNotNullParameter(value, "value");
        String strM265621a = element.m265621a(tripId);
        if (strM265621a != null) {
            this.sharedPrefs.edit().putString(strM265621a, value).apply();
        }
    }
}
