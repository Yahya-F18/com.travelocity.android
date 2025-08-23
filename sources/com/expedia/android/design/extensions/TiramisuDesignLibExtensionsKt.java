package com.expedia.android.design.extensions;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TiramisuDesignLibExtensions.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a(\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0002*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0086\b¢\u0006\u0002\u0010\u0006\u001a(\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0002*\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005H\u0086\b¢\u0006\u0002\u0010\b\u001a(\u0010\t\u001a\u0004\u0018\u0001H\u0001\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\n*\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005H\u0086\b¢\u0006\u0002\u0010\u000b¨\u0006\f"}, m122960d2 = {"getSerializableWrapper", "Type", "Ljava/io/Serializable;", "Landroid/content/Intent;", Element.JSON_PROPERTY_KEY, "", "(Landroid/content/Intent;Ljava/lang/String;)Ljava/io/Serializable;", "Landroid/os/Bundle;", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/io/Serializable;", "getParcelableWrapper", "Landroid/os/Parcelable;", "(Landroid/os/Bundle;Ljava/lang/String;)Landroid/os/Parcelable;", "design_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TiramisuDesignLibExtensionsKt {
    public static final /* synthetic */ <Type extends Parcelable> Type getParcelableWrapper(Bundle bundle, String key) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (Build.VERSION.SDK_INT >= 33) {
            Intrinsics.m123818m(4, "Type");
            return (Type) bundle.getParcelable(key, Parcelable.class);
        }
        Type type = (Type) bundle.getParcelable(key);
        Intrinsics.m123818m(2, "Type");
        return type;
    }

    public static final /* synthetic */ <Type extends Serializable> Type getSerializableWrapper(Intent intent, String key) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (Build.VERSION.SDK_INT >= 33) {
            Intrinsics.m123818m(4, "Type");
            return (Type) intent.getSerializableExtra(key, Serializable.class);
        }
        Type type = (Type) intent.getSerializableExtra(key);
        Intrinsics.m123818m(2, "Type");
        return type;
    }

    public static final /* synthetic */ <Type extends Serializable> Type getSerializableWrapper(Bundle bundle, String key) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (Build.VERSION.SDK_INT >= 33) {
            Intrinsics.m123818m(4, "Type");
            return (Type) bundle.getSerializable(key, Serializable.class);
        }
        Type type = (Type) bundle.getSerializable(key);
        Intrinsics.m123818m(2, "Type");
        return type;
    }
}
