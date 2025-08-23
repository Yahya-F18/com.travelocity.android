package rh0;

import android.content.ComponentName;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import kotlin.C33722c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import p373k7.C38791c;
import p373k7.C38793e;

/* compiled from: ViewUtils.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0001*\u00020\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"", "", "b", "(Ljava/lang/Object;)Ljava/lang/String;", "Landroid/content/ComponentName;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/ComponentName;)Ljava/lang/String;", "dd-sdk-android-rum_release"}, m122961k = 2, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: rh0.e */
/* loaded from: classes17.dex */
public final class C65440e {
    @NotNull
    /* renamed from: a */
    public static final String m204708a(@NotNull ComponentName componentName) {
        Intrinsics.checkNotNullParameter(componentName, "<this>");
        String packageName = componentName.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
        if (packageName.length() == 0) {
            String className = componentName.getClassName();
            Intrinsics.checkNotNullExpressionValue(className, "className");
            return className;
        }
        String className2 = componentName.getClassName();
        Intrinsics.checkNotNullExpressionValue(className2, "className");
        if (C41405k.m130413P(className2, componentName.getPackageName() + TypeaheadConstants.DOT_VALUE, false, 2, null)) {
            String className3 = componentName.getClassName();
            Intrinsics.checkNotNullExpressionValue(className3, "className");
            return className3;
        }
        String className4 = componentName.getClassName();
        Intrinsics.checkNotNullExpressionValue(className4, "className");
        if (StringsKt.m130299T(className4, '.', false, 2, null)) {
            String className5 = componentName.getClassName();
            Intrinsics.checkNotNullExpressionValue(className5, "className");
            return className5;
        }
        return componentName.getPackageName() + TypeaheadConstants.DOT_VALUE + componentName.getClassName();
    }

    @NotNull
    /* renamed from: b */
    public static final String m204709b(@NotNull Object obj) {
        String strM204708a;
        Intrinsics.checkNotNullParameter(obj, "<this>");
        if (obj instanceof C38793e.b) {
            return ((C38793e.b) obj).m115979K();
        }
        if (obj instanceof C38791c.b) {
            return ((C38791c.b) obj).m115973K();
        }
        if (obj instanceof C33722c.b) {
            ComponentName componentNameM100032L = ((C33722c.b) obj).m100032L();
            return (componentNameM100032L == null || (strM204708a = m204708a(componentNameM100032L)) == null) ? "Unknown" : strM204708a;
        }
        if (obj instanceof String) {
            return (String) obj;
        }
        String canonicalName = obj.getClass().getCanonicalName();
        if (canonicalName == null) {
            canonicalName = obj.getClass().getSimpleName();
        }
        Intrinsics.checkNotNullExpressionValue(canonicalName, "javaClass.canonicalName ?: javaClass.simpleName");
        return canonicalName;
    }
}
