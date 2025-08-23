package com.expedia.data;

import android.os.Bundle;
import com.expedia.utils.GsonExtensionsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.google.gson.C19427e;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import tp3.C73923a;

/* compiled from: ShoppingStore.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a$\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\u0006\b\u0000\u0010\u0001\u0018\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0087\b¢\u0006\u0002\u0010\u0005\u001a6\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0007\"\u0004\b\u0000\u0010\b\"\u0006\b\u0001\u0010\t\u0018\u0001*\u0002H\b2\u0006\u0010\u0003\u001a\u00020\u0004H\u0087\b¢\u0006\u0002\u0010\n¨\u0006\u000b"}, m122960d2 = {"deserialize", "T", "Landroid/os/Bundle;", Element.JSON_PROPERTY_KEY, "", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/Object;", "serialize", "Lkotlin/Pair;", "A", "B", "(Ljava/lang/Object;Ljava/lang/String;)Lkotlin/Pair;", "shopping-store_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class ShoppingStoreKt {
    public static final /* synthetic */ <T> T deserialize(Bundle bundle, String key) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        String string = bundle.getString(key);
        if (string == null) {
            return null;
        }
        C19427e gson = GsonExtensionsKt.getGson();
        Intrinsics.m123817l();
        return (T) gson.m53907m(string, new C73923a<T>() { // from class: com.expedia.data.ShoppingStoreKt$deserialize$$inlined$toDataClass$1
        }.getType());
    }

    public static final /* synthetic */ <A, B> Pair<String, String> serialize(A a14, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.m123818m(3, "B");
        return a14 != null ? new Pair<>(key, GsonExtensionsKt.toJsonString(a14)) : new Pair<>(key, null);
    }
}
