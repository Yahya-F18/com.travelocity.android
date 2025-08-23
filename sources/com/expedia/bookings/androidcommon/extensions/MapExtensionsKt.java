package com.expedia.bookings.androidcommon.extensions;

import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: MapExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010$\n\u0000\n\u0002\u0010\r\n\u0002\b\b\u001a:\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u001a+\u0010\b\u001a\u0004\u0018\u0001H\t\"\u0004\b\u0000\u0010\t*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u0002H\t0\u00022\u0006\u0010\n\u001a\u00020\u0001¢\u0006\u0002\u0010\u000b¨\u0006\f"}, m122960d2 = {"joinToString", "", "", "separator", "", "keyValueSeparator", "prefix", "postfix", "getCaseInsensitive", "T", Element.JSON_PROPERTY_KEY, "(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/Object;", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class MapExtensionsKt {
    public static final <T> T getCaseInsensitive(@NotNull Map<String, ? extends T> map, @NotNull String key) {
        T next;
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Iterator<T> it = map.keySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = (T) null;
                break;
            }
            next = it.next();
            Locale locale = Locale.ROOT;
            String lowerCase = ((String) next).toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            String lowerCase2 = key.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            if (Intrinsics.m123810e(lowerCase, lowerCase2)) {
                break;
            }
        }
        String str = next;
        if (str != null) {
            return map.get(str);
        }
        return null;
    }

    @NotNull
    public static final String joinToString(@NotNull Map<?, ?> map, @NotNull CharSequence separator, @NotNull CharSequence keyValueSeparator, @NotNull CharSequence prefix, @NotNull CharSequence postfix) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(separator, "separator");
        Intrinsics.checkNotNullParameter(keyValueSeparator, "keyValueSeparator");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        Intrinsics.checkNotNullParameter(postfix, "postfix");
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            StringBuilder sb4 = new StringBuilder();
            sb4.append(key);
            sb4.append((Object) keyValueSeparator);
            sb4.append(value);
            arrayList.add(sb4.toString());
        }
        return CollectionsKt.m123302E0(arrayList, separator, prefix, postfix, 0, null, null, 56, null);
    }

    public static /* synthetic */ String joinToString$default(Map map, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            charSequence = "";
        }
        if ((i14 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i14 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i14 & 8) != 0) {
            charSequence4 = "";
        }
        return joinToString(map, charSequence, charSequence2, charSequence3, charSequence4);
    }
}
